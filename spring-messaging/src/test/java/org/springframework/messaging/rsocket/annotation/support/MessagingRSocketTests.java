/*
 * Copyright 2026 the ltsboot contributors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.messaging.rsocket.annotation.support;

import java.time.Duration;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.PooledByteBufAllocator;
import io.rsocket.ConnectionSetupPayload;
import io.rsocket.Payload;
import io.rsocket.core.DefaultConnectionSetupPayload;
import io.rsocket.frame.SetupFrameCodec;
import io.rsocket.util.ByteBufPayload;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;

import org.springframework.messaging.ReactiveMessageHandler;
import org.springframework.messaging.rsocket.DefaultMetadataExtractor;
import org.springframework.messaging.rsocket.MetadataExtractor;
import org.springframework.messaging.rsocket.RSocketRequester;
import org.springframework.messaging.rsocket.RSocketStrategies;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.MimeTypeUtils;
import org.springframework.util.SimpleRouteMatcher;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;
import static org.mockito.Mockito.mock;

/**
 * Unit tests for {@link MessagingRSocket}.
 */
public class MessagingRSocketTests {

	@Test
	public void payloadReleasedWhenCreateHeadersFails() {
		Payload payload = ByteBufPayload.create("data", "metadata");
		MessagingRSocket rsocket = createRSocket();

		assertThatIllegalStateException().isThrownBy(() -> rsocket.fireAndForget(payload))
				.withMessage("malformed metadata");
		assertThat(payload.refCnt()).isEqualTo(0);
	}

	@Test
	public void connectionSetupPayloadReleasedWhenCreateHeadersFails() {
		Payload setup = ByteBufPayload.create("data", "metadata");
		ByteBuf frame = SetupFrameCodec.encode(PooledByteBufAllocator.DEFAULT, false, 5000, 60000,
				"message/x.rsocket.composite-metadata.v0", "text/plain", setup);
		ConnectionSetupPayload payload = new DefaultConnectionSetupPayload(frame);
		MessagingRSocket rsocket = createRSocket();

		assertThatIllegalStateException().isThrownBy(() -> rsocket.handleConnectionSetupPayload(payload))
				.withMessage("malformed metadata");
		// RSocket Java releases its own reference; none must be left from the retain in the handler
		assertThat(frame.refCnt()).isEqualTo(1);
		payload.release();
		assertThat(frame.refCnt()).isEqualTo(0);
	}

	private MessagingRSocket createRSocket() {
		MetadataExtractor extractor = new DefaultMetadataExtractor() {
			@Override
			public java.util.Map<String, Object> extract(Payload payload, org.springframework.util.MimeType metadataMimeType) {
				throw new IllegalStateException("malformed metadata");
			}
		};
		ReactiveMessageHandler handler = message -> Mono.<Void>empty().delayElement(Duration.ZERO);
		return new MessagingRSocket(MimeTypeUtils.TEXT_PLAIN, MimeTypeUtils.TEXT_PLAIN, extractor,
				mock(RSocketRequester.class), handler, new SimpleRouteMatcher(new AntPathMatcher()),
				RSocketStrategies.create());
	}

}

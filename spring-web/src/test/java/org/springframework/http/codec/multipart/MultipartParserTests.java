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

package org.springframework.http.codec.multipart;

import java.nio.charset.StandardCharsets;

import io.netty.buffer.PooledByteBufAllocator;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferLimitException;
import org.springframework.core.io.buffer.NettyDataBufferFactory;
import org.springframework.core.testfixture.io.buffer.LeakAwareDataBufferFactory;

/**
 * Tests for {@link MultipartParser}.
 */
class MultipartParserTests {

	private static final byte[] BOUNDARY = "boundary".getBytes(StandardCharsets.US_ASCII);

	private final LeakAwareDataBufferFactory bufferFactory = new LeakAwareDataBufferFactory(
			new NettyDataBufferFactory(new PooledByteBufAllocator()));

	@Test
	void releasesBuffersWhenHeadersWithEndExceedLimit() {
		DataBuffer buffer = buffer("--boundary\r\nContent-Disposition: form-data; name=\"a\"\r\n\r\nbody\r\n--boundary--");

		StepVerifier.create(MultipartParser.parse(Flux.just(buffer), BOUNDARY, 10, StandardCharsets.UTF_8))
				.expectError(DataBufferLimitException.class)
				.verify();

		this.bufferFactory.checkForLeaks();
	}

	@Test
	void releasesBuffersWhenHeadersWithoutEndExceedLimit() {
		DataBuffer first = buffer("--boundary\r\nContent-Disposition: ");
		DataBuffer second = buffer("form-data; name=\"a\"; filename=\"very-long-file-name.txt\"; ");

		StepVerifier.create(MultipartParser.parse(Flux.just(first, second), BOUNDARY, 40, StandardCharsets.UTF_8))
				.expectError(DataBufferLimitException.class)
				.verify();

		this.bufferFactory.checkForLeaks();
	}

	private DataBuffer buffer(String content) {
		DataBuffer buffer = this.bufferFactory.allocateBuffer(content.length());
		buffer.write(content.getBytes(StandardCharsets.US_ASCII));
		return buffer;
	}

}

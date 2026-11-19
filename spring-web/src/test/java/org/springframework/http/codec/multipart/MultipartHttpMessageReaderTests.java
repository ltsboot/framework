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

import java.util.Collections;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import org.springframework.core.ResolvableType;
import org.springframework.http.ReactiveHttpInputMessage;
import org.springframework.http.codec.HttpMessageReader;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;

/**
 * Tests for {@link MultipartHttpMessageReader}.
 */
class MultipartHttpMessageReaderTests {

	@Test
	@SuppressWarnings("unchecked")
	void collectedPartsAreDeletedOnError() {
		AtomicInteger deleted = new AtomicInteger();
		Part part = mock(Part.class);
		given(part.name()).willReturn("file");
		given(part.delete()).willReturn(Mono.fromRunnable(deleted::incrementAndGet));

		HttpMessageReader<Part> partReader = mock(HttpMessageReader.class);
		given(partReader.read(any(), any(ReactiveHttpInputMessage.class), any()))
				.willReturn(Flux.concat(Flux.just(part), Flux.error(new IllegalStateException("boom"))));

		MultipartHttpMessageReader reader = new MultipartHttpMessageReader(partReader);
		ReactiveHttpInputMessage message = mock(ReactiveHttpInputMessage.class);

		StepVerifier.create(reader.readMono(ResolvableType.forClass(Part.class), message, Collections.emptyMap()))
				.expectError(IllegalStateException.class)
				.verify();

		assertThat(deleted).hasValue(1);
	}

}

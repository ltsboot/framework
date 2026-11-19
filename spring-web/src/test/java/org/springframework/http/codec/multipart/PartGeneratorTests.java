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
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import reactor.test.StepVerifier;
import reactor.test.publisher.TestPublisher;

import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DefaultDataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for {@link PartGenerator}.
 */
class PartGeneratorTests {

	private final DefaultDataBufferFactory bufferFactory = new DefaultDataBufferFactory();

	@Test
	void doesNotRequestTokenWhileCreatingTempFile(@TempDir Path tempDir) throws Exception {
		CountDownLatch fileCreationLatch = new CountDownLatch(1);
		Mono<Path> slowDirectory = Mono.fromCallable(() -> {
			fileCreationLatch.await(10, TimeUnit.SECONDS);
			return tempDir;
		});

		AtomicLong requested = new AtomicLong();
		TestPublisher<MultipartParser.Token> tokens = TestPublisher.create();
		Flux<MultipartParser.Token> tokenFlux = tokens.flux().doOnRequest(requested::addAndGet);

		Flux<Part> parts = PartGenerator.createParts(tokenFlux, -1, 10, -1, false,
				slowDirectory, Schedulers.boundedElastic());

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
		headers.setContentDispositionFormData("file", "file.bin");

		AtomicLong requestedWhileCreatingFile = new AtomicLong();
		try {
			StepVerifier.create(parts, 1)
					.then(() -> tokens.next(new MultipartParser.HeadersToken(headers)))
					.then(() -> tokens.next(new MultipartParser.BodyToken(body("0123456789abcdef"))))
					.then(() -> requestedWhileCreatingFile.set(requested.get()))
					.thenRequest(1)
					.then(() -> assertThat(requested.get()).isEqualTo(requestedWhileCreatingFile.get()))
					.then(fileCreationLatch::countDown)
					.then(tokens::complete)
					.expectNextCount(1)
					.verifyComplete();
		}
		finally {
			fileCreationLatch.countDown();
		}
	}

	private DataBuffer body(String content) {
		return this.bufferFactory.wrap(content.getBytes(StandardCharsets.US_ASCII));
	}

}

/*
 * Copyright 2002-present the original author or authors.
 * Modifications Copyright 2026 the ltsboot contributors.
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

package org.springframework.http.codec;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

/**
 * Tests for {@link ServerSentEvent}.
 * @author Brian Clozel
 * @author ltsboot contributors
 */
class ServerSentEventTests {

	@ParameterizedTest
	@ValueSource(strings = {"\n", "\r", "\r\n"})
	void rejectsInvalidId(String newLine) {
		assertThatIllegalArgumentException().isThrownBy(() ->
				ServerSentEvent.<String>builder().id("first" + newLine + "second").build());
	}

	@ParameterizedTest
	@ValueSource(strings = {"\n", "\r", "\r\n"})
	void rejectsInvalidEvent(String newLine) {
		assertThatIllegalArgumentException().isThrownBy(() ->
				ServerSentEvent.<String>builder().event("first" + newLine + "second").build());
	}

}

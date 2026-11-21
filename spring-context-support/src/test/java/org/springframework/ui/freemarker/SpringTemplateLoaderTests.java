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

package org.springframework.ui.freemarker;

import org.junit.jupiter.api.Test;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ResourceLoader;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

/**
 * Tests for {@link SpringTemplateLoader}.
 */
class SpringTemplateLoaderTests {

	private final ResourceLoader resourceLoader = mock(ResourceLoader.class);

	private final SpringTemplateLoader loader = new SpringTemplateLoader(this.resourceLoader, "file:/templates/");


	@Test
	void findTemplateSourceResolvesTemplateInsidePath() throws Exception {
		given(this.resourceLoader.getResource("file:/templates/hello.ftl")).willReturn(new ByteArrayResource(new byte[1]));
		assertThat(this.loader.findTemplateSource("hello.ftl")).isNotNull();
	}

	@Test
	void findTemplateSourceRejectsBackslash() throws Exception {
		given(this.resourceLoader.getResource(anyString())).willReturn(new ByteArrayResource(new byte[1]));
		assertThat(this.loader.findTemplateSource("..\\other.txt")).isNull();
		verify(this.resourceLoader, never()).getResource(anyString());
	}

}

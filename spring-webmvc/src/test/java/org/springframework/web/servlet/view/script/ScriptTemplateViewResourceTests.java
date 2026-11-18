/*
 * Copyright 2002-2026 the original author or authors.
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

package org.springframework.web.servlet.view.script;

import javax.script.Invocable;
import javax.script.ScriptEngine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.web.context.support.StaticWebApplicationContext;
import org.springframework.web.testfixture.servlet.MockServletContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

/**
 * Tests for resource lookup in {@link ScriptTemplateView}. Unlike
 * {@link ScriptTemplateViewTests}, these tests use a mock engine and also run on
 * JDK 15 and later.
 *
 * @author Sebastien Deleuze
 */
class ScriptTemplateViewResourceTests {

	private final StaticWebApplicationContext context = new StaticWebApplicationContext();

	private final ScriptTemplateView view = new ScriptTemplateView();


	@BeforeEach
	void setup() {
		this.context.setServletContext(new MockServletContext());
		this.context.refresh();
		ScriptTemplateConfigurer configurer = new ScriptTemplateConfigurer();
		configurer.setEngine(mock(InvocableScriptEngine.class));
		configurer.setRenderFunction("render");
		this.context.getBeanFactory().registerSingleton("scriptTemplateConfigurer", configurer);
	}


	@Test
	void getResourceRejectsLocationsOutsideResourceLoaderPath() {
		this.view.setResourceLoaderPath("classpath:org/springframework/web/servlet/view/script/jruby/");
		this.view.setApplicationContext(this.context);

		assertThat(this.view.getResource("render.rb")).isNotNull();
		assertThat(this.view.getResource("/render.rb")).isNotNull();
		assertThat(this.view.getResource("../empty.txt")).isNull();
		assertThat(this.view.getResource("..\\empty.txt")).isNull();
		assertThat(this.view.getResource("//../empty.txt")).isNull();
		assertThat(this.view.getResource("%2e%2e/empty.txt")).isNull();
		assertThat(this.view.getResource("%252e%252e/empty.txt")).isNull();
		assertThat(this.view.getResource("classpath:org/springframework/web/servlet/view/script/empty.txt")).isNull();
		assertThat(this.view.getResource("file:/etc/hostname")).isNull();
		assertThat(this.view.getResource("../../script/jruby/WEB-INF/render.rb")).isNull();
	}

	@Test
	void getResourceRejectsUrlFormLocations() {
		this.view.setResourceLoaderPath("classpath:org/springframework/web/servlet/view/script/jruby/");
		this.view.setApplicationContext(this.context);

		assertThat(this.view.getResource("file:render.rb")).isNull();
		assertThat(this.view.getResource("/file:render.rb")).isNull();
		assertThat(this.view.getResource("classpath:render.rb")).isNull();
		assertThat(this.view.getResource("classpath:org/springframework/web/servlet/view/script/jruby/render.rb")).isNull();
		assertThat(this.view.getResource("url:render.rb")).isNull();
	}

	@Test
	void webJarLocationsMustBeConfiguredWithResourceLoaderPath() {
		this.view.setResourceLoaderPath("classpath:/META-INF/resources/webjars/");
		this.view.setApplicationContext(this.context);
		assertThat(this.view.getResource("ltsboot-script-test/script.js")).isNotNull();

		// Locations containing META-INF are rejected, as with upstream
		assertThat(this.view.getResource("/META-INF/resources/webjars/ltsboot-script-test/script.js")).isNull();
		assertThat(this.view.getResource("META-INF/resources/webjars/ltsboot-script-test/script.js")).isNull();
	}


	private interface InvocableScriptEngine extends ScriptEngine, Invocable {
	}

}

/*
 * Copyright 2002-2024 the original author or authors.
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

package org.springframework.web.method;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;

import org.springframework.core.MethodParameter;
import org.springframework.util.ClassUtils;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for {@link HandlerMethod}, focusing on annotation lookup in type hierarchies
 * with generic interfaces and superclasses.
 */
class HandlerMethodTests {

	@Test
	void shouldFindAnnotationOnMethodInGenericInterface() {
		HandlerMethod handlerMethod = getHandlerMethod("processOneAndTwo", Long.class, Object.class);

		assertThat(handlerMethod.hasMethodAnnotation(Handler.class)).isTrue();
	}

	@Test
	void shouldFindAnnotationOnMethodParameterInGenericInterface() {
		HandlerMethod handlerMethod = getHandlerMethod("processOneAndTwo", Long.class, Object.class);
		MethodParameter[] methodParameters = handlerMethod.getMethodParameters();

		assertThat(methodParameters).hasSize(2);
		assertThat(methodParameters[0].hasParameterAnnotation(Param.class)).isFalse();
		assertThat(methodParameters[1].hasParameterAnnotation(Param.class)).isTrue();
	}


	private static HandlerMethod getHandlerMethod(String name, Class<?>... parameterTypes) {
		GenericInterfaceImpl target = new GenericInterfaceImpl();
		Method method = ClassUtils.getMethod(GenericInterfaceImpl.class, name, parameterTypes);
		return new HandlerMethod(target, method);
	}


	@Retention(RetentionPolicy.RUNTIME)
	@interface Handler {
	}

	@Retention(RetentionPolicy.RUNTIME)
	@interface Param {
	}

	interface GenericInterface<A, B> {

		@Handler
		void processOneAndTwo(A value1, @Param B value2);
	}

	abstract static class GenericAbstractSuperclass<C> implements GenericInterface<Long, C> {

		@Override
		public void processOneAndTwo(Long value1, C value2) {
		}
	}

	static class GenericInterfaceImpl extends GenericAbstractSuperclass<String> {
	}

}

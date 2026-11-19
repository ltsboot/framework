/*
 * Copyright 2002-2022 the original author or authors.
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

package org.springframework.util;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Juergen Hoeller
 * @author Johan Gorter
 */
class PatternMatchUtilsTests {

	@Test
	void trivial() {
		assertThat(PatternMatchUtils.simpleMatch((String) null, "")).isFalse();
		assertThat(PatternMatchUtils.simpleMatch("1", null)).isFalse();
		doTest("*", "123", true);
		doTest("123", "123", true);
		doTestIgnoreCase("abC", "Abc");
		assertThat(PatternMatchUtils.simpleMatchIgnoreCase(new String[] {null, "123"}, "123")).isTrue();
		assertThat(PatternMatchUtils.simpleMatchIgnoreCase(new String[] {"aBc"}, "AbC")).isTrue();
		assertThat(PatternMatchUtils.simpleMatchIgnoreCase((String) null, "")).isFalse();
	}

	@Test
	void startsWith() {
		doTest("get*", "getMe", true);
		doTest("get*", "setMe", false);
		doTestIgnoreCase("geT*", "GetMe");
	}

	@Test
	void endsWith() {
		doTest("*Test", "getMeTest", true);
		doTest("*Test", "setMe", false);
		doTestIgnoreCase("*TeSt", "getMeTesT");
	}

	@Test
	void between() {
		doTest("*stuff*", "getMeTest", false);
		doTest("*stuff*", "getstuffTest", true);
		doTest("*stuff*", "stuffTest", true);
		doTest("*stuff*", "getstuff", true);
		doTest("*stuff*", "stuff", true);
		doTestIgnoreCase("*stuff*", "getStuffTest");
		doTestIgnoreCase("*stuff*", "StuffTest");
		doTestIgnoreCase("*stuff*", "getStuff");
		doTestIgnoreCase("*stuff*", "Stuff");
	}

	@Test
	void startsEnds() {
		doTest("on*Event", "onMyEvent", true);
		doTest("on*Event", "onEvent", true);
		doTest("3*3", "3", false);
		doTest("3*3", "33", true);
		doTestIgnoreCase("on*Event", "OnMyEvenT");
		doTestIgnoreCase("on*Event", "OnEvenT");
	}

	@Test
	void startsEndsBetween() {
		doTest("12*45*78", "12345678", true);
		doTest("12*45*78", "123456789", false);
		doTest("12*45*78", "012345678", false);
		doTest("12*45*78", "124578", true);
		doTest("12*45*78", "1245457878", true);
		doTest("3*3*3", "33", false);
		doTest("3*3*3", "333", true);
	}

	@Test
	void ridiculous() {
		doTest("*1*2*3*", "0011002001010030020201030", true);
		doTest("1*2*3*4", "10300204", false);
		doTest("1*2*3*3", "10300203", false);
		doTest("*1*2*3*", "123", true);
		doTest("*1*2*3*", "132", false);
	}

	@Test
	void patternVariants() {
		doTest("*a", "*", false);
		doTest("*a", "a", true);
		doTest("*a", "b", false);
		doTest("*a", "aa", true);
		doTest("*a", "ba", true);
		doTest("*a", "ab", false);
		doTest("**a", "*", false);
		doTest("**a", "a", true);
		doTest("**a", "b", false);
		doTest("**a", "aa", true);
		doTest("**a", "ba", true);
		doTest("**a", "ab", false);
	}

	private void doTest(String pattern, String str, boolean shouldMatch) {
		assertThat(PatternMatchUtils.simpleMatch(pattern, str)).isEqualTo(shouldMatch);
		if (shouldMatch) {
			assertThat(PatternMatchUtils.simpleMatchIgnoreCase(pattern, str)).isTrue();
		}
	}

	private void doTestIgnoreCase(String pattern, String str) {
		assertThat(PatternMatchUtils.simpleMatch(pattern, str)).isFalse();
		assertThat(PatternMatchUtils.simpleMatchIgnoreCase(pattern, str)).isTrue();
	}

}

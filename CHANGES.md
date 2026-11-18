# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-web/src/main/java/org/springframework/web/util/JavaScriptUtils.java | `javaScriptEscape` now escapes the backtick as the six-character sequence `\u0060` and the dollar sign as `\u0024` (template-literal injection) | CVE-2026-41845 |
| spring-web/src/test/java/org/springframework/web/util/JavaScriptUtilsTests.java | Regression tests for backtick/`$` escaping | CVE-2026-41845 |

### Behaviour changes

- CVE-2026-41845: `JavaScriptUtils.javaScriptEscape` (and callers: JSP tags with `javaScriptEscape`, SockJS html-file transport) now emits `\u0060` for the backtick and `\u0024` for the dollar sign, preventing template-literal injection (`${...}`). Output decodes to the same characters inside JavaScript string literals; code that compares escaped output literally will see the difference.

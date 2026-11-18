# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/src/main/java/org/springframework/web/servlet/tags/form/ButtonTag.java | `writeValue` passes the value through `getDisplayString` so it is HTML-escaped per `htmlEscape` | hardening (no CVE), upstream gh-37017 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/tags/form/ButtonTagTests.java | Regression test `valueIsHtmlEscaped` | hardening (no CVE), upstream gh-37017 |

Behaviour change (HARDEN-4): the `value` attribute of `<form:button>` is now HTML-escaped (as with other form tags); previously it was written raw.

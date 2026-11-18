# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/src/main/java/org/springframework/web/servlet/tags/form/AbstractHtmlElementTag.java | cssStyle, cssClass and cssErrorClass are now HTML-escaped like other attributes (honours htmlEscape) | CVE-2026-41846 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/tags/form/FormTag.java | cssClass is now HTML-escaped | CVE-2026-41846 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/tags/form/FormTagTests.java | Regression test for escaping of cssClass/cssStyle | CVE-2026-41846 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/tags/form/InputTagTests.java | Regression test for escaping of cssClass/cssErrorClass | CVE-2026-41846 |

### Behaviour changes

- CVE-2026-41846: JSP form tags (`<form:*>`) now HTML-escape the `cssClass`, `cssErrorClass` and `cssStyle`
  attribute values (subject to the tag's `htmlEscape` setting / `defaultHtmlEscape` context param). Values that
  contained HTML special characters were previously written raw.

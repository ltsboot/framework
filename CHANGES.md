# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/src/main/java/org/springframework/web/servlet/view/xslt/XsltView.java | Normalize and validate the stylesheet location (reject URLs, "../", WEB-INF/META-INF, encoded variants) before resolving it; adds regression test in XsltViewTests | CVE-2026-47884 |

### Behaviour changes

- CVE-2026-47884 (`XsltView`): stylesheet locations that look like URLs (contain `:/`, e.g. `classpath:/x.xsl`, `file:/...`), contain `../` (also encoded) or reference `WEB-INF`/`META-INF` are now rejected at view initialization with `ApplicationContextException`, as in upstream. Use `classpath:x.xsl` or a plain path such as `/x.xsl`.

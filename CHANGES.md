# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-web/src/main/java/org/springframework/http/converter/ByteArrayHttpMessageConverter.java | `readInternal` no longer pre-allocates a buffer sized by the client-declared `Content-Length` (own fix derived from public 6.x code) | CVE-2024-38828 |
| spring-web/src/test/java/org/springframework/http/converter/ByteArrayHttpMessageConverterTests.java | Regression tests with forged huge `Content-Length` | CVE-2024-38828 |

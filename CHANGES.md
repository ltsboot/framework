# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-web/src/main/java/org/springframework/web/util/ContentCachingRequestWrapper.java | Cap initial buffer sized from client Content-Length at 64 KiB | HARDEN-1 |

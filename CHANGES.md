# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-web/src/main/java/org/springframework/http/codec/multipart/MultipartHttpMessageReader.java | readMono deletes already-collected parts (temp files) when the collected map is discarded (error/cancel) | CVE-2026-22740 |
| spring-web/src/test/java/org/springframework/http/codec/multipart/MultipartHttpMessageReaderTests.java | new regression test (added file) | CVE-2026-22740 |

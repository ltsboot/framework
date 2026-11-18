# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-web/src/main/java/org/springframework/http/codec/multipart/PartGenerator.java | `CreateFileState.canRequest()` returns false so no new token is requested while the temp file is being created | CVE-2026-41840 |
| spring-web/src/main/java/org/springframework/http/codec/multipart/MultipartParser.java | `HeadersState` moves to `DisposedState` (releasing the buffer) when the max headers size is exceeded | CVE-2026-41840 |

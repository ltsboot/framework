# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-core/src/main/java/org/springframework/core/io/FileSystemResource.java | `isReadable()` checks `File.exists()` before `canRead()` | CVE-2026-22745 |
| spring-core/src/test/java/org/springframework/core/io/ResourceTests.java | Regression tests for `isReadable()` call order | CVE-2026-22745 |

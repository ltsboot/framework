# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-core/src/main/java/org/springframework/util/MimeTypeUtils.java | `parseMimeType` no longer toggles quoted state on a backslash-escaped quote (quoted-pair) | CVE-2026-41853 |

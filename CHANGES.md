# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-core/src/main/java/org/springframework/util/StringUtils.java | `uriDecode` no longer truncates non-encoded non-ASCII chars to their low byte (only `%xy` runs are decoded) | CVE-2025-41242 |
| spring-core/src/test/java/org/springframework/util/StringUtilsTests.java | Regression tests for `uriDecode` | CVE-2025-41242 |
| spring-web/src/test/java/org/springframework/web/util/UriUtilsTests.java | Regression tests for `UriUtils.decode` with non-ASCII chars | CVE-2025-41242 |

Behaviour changes: `StringUtils.uriDecode` / `UriUtils.decode` now leave raw (non-`%`) characters unchanged instead of truncating chars above U+00FF (e.g. U+012E became `.`). Malformed `%` sequences still throw `IllegalArgumentException`.

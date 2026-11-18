# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-context/src/main/java/org/springframework/validation/DataBinder.java | `setDisallowedFields`/`isAllowed` lower-case with `Locale.ROOT` instead of the default locale (Turkish dotless-i bypass of disallowed fields) | CVE-2024-38820 |
| spring-context/src/test/java/org/springframework/validation/DataBinderTests.java | Regression test with Turkish default locale | CVE-2024-38820 |
| spring-core/src/main/java/org/springframework/util/PatternMatchUtils.java | New `simpleMatchIgnoreCase(String,String)` and `simpleMatchIgnoreCase(String[],String)` (`@since 5.3.39.1`, additive public API) | CVE-2025-22233 |
| spring-core/src/test/java/org/springframework/util/PatternMatchUtilsTests.java | Ignore-case match tests | CVE-2025-22233 |
| spring-context/src/main/java/org/springframework/validation/DataBinder.java | Disallowed field patterns are stored in canonical form only (no lower-casing); `isAllowed` uses `PatternMatchUtils.simpleMatchIgnoreCase`; supersedes the CVE-2024-38820 `Locale.ROOT` change (apply after it) | CVE-2025-22233 |
| spring-context/src/test/java/org/springframework/validation/DataBinderTests.java | Regression test for mixed-case disallowed patterns | CVE-2025-22233 |

Behaviour changes (CVE-2025-22233): `DataBinder.getDisallowedFields()` now returns patterns as given (canonical, not lower-cased); subclasses overriding `setDisallowedFields`/`isAllowed` must account for case-insensitive matching in `isAllowed`.

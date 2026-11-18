# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-context/src/main/java/org/springframework/validation/DataBinder.java | `setDisallowedFields`/`isAllowed` lower-case with `Locale.ROOT` instead of the default locale (Turkish dotless-i bypass of disallowed fields) | CVE-2024-38820 |
| spring-context/src/test/java/org/springframework/validation/DataBinderTests.java | Regression test with Turkish default locale | CVE-2024-38820 |

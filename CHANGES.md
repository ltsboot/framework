# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-expression/src/main/java/org/springframework/expression/spel/support/ReflectivePropertyAccessor.java | `findGetterForProperty` ignores `void`-returning methods (get*/is*/plain-name) so they are not treated as readable properties; reuse the suffix array | CVE-2026-41852 |

Behaviour changes (CVE-2026-41852): a property whose only matching accessor is a `void` zero-arg method (e.g. `getInvalid()`) is no longer readable via `ReflectivePropertyAccessor`; it now yields `PROPERTY_OR_FIELD_NOT_READABLE`.

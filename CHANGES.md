# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-core/src/main/java/org/springframework/core/annotation/AnnotationsScanner.java | `hasSameGenericTypeParameters` uses `ResolvableType.toClass()` instead of `resolve()` so overrides with unresolved generics are detected | CVE-2025-41249 |
| spring-core/src/test/java/org/springframework/core/annotation/MergedAnnotationsTests.java | Regression test: annotation on generic interface method found via overriding method with unresolved generic | CVE-2025-41249 |
| spring-web/src/main/java/org/springframework/web/method/HandlerMethod.java | `isOverrideFor` (5.3 equivalent of upstream `AnnotatedMethod`) uses `ResolvableType.toClass()` instead of `resolve()` | CVE-2025-41249 |
| spring-web/src/test/java/org/springframework/web/method/HandlerMethodTests.java | New regression test: parameter/method annotations on generic interface method found for `HandlerMethod` | CVE-2025-41249 |

Behaviour change (CVE-2025-41249): annotations (e.g. @Transactional, @Cacheable, @PreAuthorize, and parameter annotations on web handler methods) declared on generic interface/superclass methods are now applied to overriding methods whose parameter types are unresolved generics; previously they were silently ignored. Applications may observe newly enforced transaction, caching or security behaviour.

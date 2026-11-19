# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/src/main/java/org/springframework/web/servlet/function/PathResourceLookupFunction.java | Validate decoded request paths (backslash, duplicate slashes, leading control chars) and decode with UriUtils for non-UrlResource locations; ServletContextResource check | CVE-2024-38816 |
| spring-webflux/src/main/java/org/springframework/web/reactive/function/server/PathResourceLookupFunction.java | Same as above (no ServletContextResource branch) | CVE-2024-38816 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/function/PathResourceLookupFunctionTests.java | Regression test: encoded path traversal with FileSystemResource | CVE-2024-38816 |
| spring-webflux/src/test/java/org/springframework/web/reactive/function/server/PathResourceLookupFunctionTests.java | Regression test: encoded path traversal with FileSystemResource | CVE-2024-38816 |

Behaviour changes (CVE-2024-38816): `RouterFunctions.resources()` now rejects request paths whose URL-decoded form is
invalid after normalisation (e.g. `..%2f%2f..%2f%2f`) and decodes the path exactly once with `UriUtils` for
non-`UrlResource` locations; a new `protected processPath` method also replaces backslashes and duplicate slashes.

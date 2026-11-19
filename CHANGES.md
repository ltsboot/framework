# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/src/main/java/org/springframework/web/servlet/function/PathResourceLookupFunction.java | Validate decoded request paths (backslash, duplicate slashes, leading control chars) and decode with UriUtils for non-UrlResource locations; ServletContextResource check | CVE-2024-38816 |
| spring-webflux/src/main/java/org/springframework/web/reactive/function/server/PathResourceLookupFunction.java | Same as above (no ServletContextResource branch) | CVE-2024-38816 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/function/PathResourceLookupFunctionTests.java | Regression test: encoded path traversal with FileSystemResource | CVE-2024-38816 |
| spring-webflux/src/test/java/org/springframework/web/reactive/function/server/PathResourceLookupFunctionTests.java | Regression test: encoded path traversal with FileSystemResource | CVE-2024-38816 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/function/PathResourceLookupFunction.java | `processPath` normalizes the path early (decode up to twice with UriUtils, `cleanPath` if `../` remains); `isInvalidPath` rejects any `../` | CVE-2024-38819 |
| spring-webflux/src/main/java/org/springframework/web/reactive/function/server/PathResourceLookupFunction.java | Same as above | CVE-2024-38819 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/resource/ResourceHttpRequestHandler.java | Same early normalization in `processPath`; `isInvalidPath` rejects any `../` | CVE-2024-38819 |
| spring-webflux/src/main/java/org/springframework/web/reactive/resource/ResourceWebHandler.java | Same as above | CVE-2024-38819 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/function/PathResourceLookupFunctionTests.java | Regression test: double-encoded traversal with FileSystemResource | CVE-2024-38819 |
| spring-webflux/src/test/java/org/springframework/web/reactive/function/server/PathResourceLookupFunctionTests.java | Regression test: double-encoded traversal with FileSystemResource | CVE-2024-38819 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/resource/ResourceHttpRequestHandlerTests.java | Regression test: double-encoded traversal; removed one mock-resolver assertion superseded by early normalization | CVE-2024-38819 |
| spring-webflux/src/test/java/org/springframework/web/reactive/resource/ResourceWebHandlerTests.java | Same as above | CVE-2024-38819 |

Behaviour changes (CVE-2024-38816): `RouterFunctions.resources()` now rejects request paths whose URL-decoded form is
invalid after normalisation (e.g. `..%2f%2f..%2f%2f`) and decodes the path exactly once with `UriUtils` for
non-`UrlResource` locations; a new `protected processPath` method also replaces backslashes and duplicate slashes.


Behaviour changes (CVE-2024-38819): `processPath` now URL-decodes (twice at most) and normalizes the path before
validation, so encoded/double-encoded `../` sequences are collapsed or rejected; a path with a malformed `%` escape
is rejected (404). Request paths containing a literal `%` that is not a valid escape no longer resolve.
| spring-context/src/main/java/org/springframework/validation/DataBinder.java | `setDisallowedFields`/`isAllowed` lower-case with `Locale.ROOT` instead of the default locale (Turkish dotless-i bypass of disallowed fields) | CVE-2024-38820 |
| spring-context/src/test/java/org/springframework/validation/DataBinderTests.java | Regression test with Turkish default locale | CVE-2024-38820 |
| spring-web/src/main/java/org/springframework/http/converter/ByteArrayHttpMessageConverter.java | `readInternal` no longer pre-allocates a buffer sized by the client-declared `Content-Length` (own fix derived from public 6.x code) | CVE-2024-38828 |
| spring-web/src/test/java/org/springframework/http/converter/ByteArrayHttpMessageConverterTests.java | Regression tests with forged huge `Content-Length` | CVE-2024-38828 |
| spring-core/src/main/java/org/springframework/util/PatternMatchUtils.java | New `simpleMatchIgnoreCase(String,String)` and `simpleMatchIgnoreCase(String[],String)` (`@since 5.3.39.1`, additive public API) | CVE-2025-22233 |
| spring-core/src/test/java/org/springframework/util/PatternMatchUtilsTests.java | Ignore-case match tests | CVE-2025-22233 |
| spring-context/src/main/java/org/springframework/validation/DataBinder.java | Disallowed field patterns are stored in canonical form only (no lower-casing); `isAllowed` uses `PatternMatchUtils.simpleMatchIgnoreCase`; supersedes the CVE-2024-38820 `Locale.ROOT` change (apply after it) | CVE-2025-22233 |
| spring-context/src/test/java/org/springframework/validation/DataBinderTests.java | Regression test for mixed-case disallowed patterns | CVE-2025-22233 |

Behaviour changes (CVE-2025-22233): `DataBinder.getDisallowedFields()` now returns patterns as given (canonical, not lower-cased); subclasses overriding `setDisallowedFields`/`isAllowed` must account for case-insensitive matching in `isAllowed`.

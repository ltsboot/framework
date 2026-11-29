# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

### Changed files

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
| spring-context/src/main/java/org/springframework/validation/DataBinder.java | `setDisallowedFields`/`isAllowed` lower-case with `Locale.ROOT` instead of the default locale (Turkish dotless-i bypass of disallowed fields) | CVE-2024-38820 |
| spring-context/src/test/java/org/springframework/validation/DataBinderTests.java | Regression test with Turkish default locale | CVE-2024-38820 |
| spring-web/src/main/java/org/springframework/http/converter/ByteArrayHttpMessageConverter.java | `readInternal` no longer pre-allocates a buffer sized by the client-declared `Content-Length` (own fix derived from public 6.x code) | CVE-2024-38828 |
| spring-web/src/test/java/org/springframework/http/converter/ByteArrayHttpMessageConverterTests.java | Regression tests with forged huge `Content-Length` | CVE-2024-38828 |
| spring-core/src/main/java/org/springframework/util/PatternMatchUtils.java | New `simpleMatchIgnoreCase(String,String)` and `simpleMatchIgnoreCase(String[],String)` (`@since 5.3.39.1`, additive public API) | CVE-2025-22233 |
| spring-core/src/test/java/org/springframework/util/PatternMatchUtilsTests.java | Ignore-case match tests | CVE-2025-22233 |
| spring-context/src/main/java/org/springframework/validation/DataBinder.java | Disallowed field patterns are stored in canonical form only (no lower-casing); `isAllowed` uses `PatternMatchUtils.simpleMatchIgnoreCase`; supersedes the CVE-2024-38820 `Locale.ROOT` change (apply after it) | CVE-2025-22233 |
| spring-context/src/test/java/org/springframework/validation/DataBinderTests.java | Regression test for mixed-case disallowed patterns | CVE-2025-22233 |
| spring-core/src/main/java/org/springframework/util/StringUtils.java | `uriDecode` no longer truncates non-encoded non-ASCII chars to their low byte (only `%xy` runs are decoded) | CVE-2025-41242 |
| spring-core/src/test/java/org/springframework/util/StringUtilsTests.java | Regression tests for `uriDecode` | CVE-2025-41242 |
| spring-web/src/test/java/org/springframework/web/util/UriUtilsTests.java | Regression tests for `UriUtils.decode` with non-ASCII chars | CVE-2025-41242 |
| spring-core/src/main/java/org/springframework/core/annotation/AnnotationsScanner.java | `hasSameGenericTypeParameters` uses `ResolvableType.toClass()` instead of `resolve()` so overrides with unresolved generics are detected | CVE-2025-41249 |
| spring-core/src/test/java/org/springframework/core/annotation/MergedAnnotationsTests.java | Regression test: annotation on generic interface method found via overriding method with unresolved generic | CVE-2025-41249 |
| spring-web/src/main/java/org/springframework/web/method/HandlerMethod.java | `isOverrideFor` (5.3 equivalent of upstream `AnnotatedMethod`) uses `ResolvableType.toClass()` instead of `resolve()` | CVE-2025-41249 |
| spring-web/src/test/java/org/springframework/web/method/HandlerMethodTests.java | New regression test: parameter/method annotations on generic interface method found for `HandlerMethod` | CVE-2025-41249 |
| spring-websocket/src/main/java/org/springframework/web/socket/messaging/StompSubProtocolHandler.java | Track per-session state created on CONNECT/STOMP; reject any other client frame for a session without a successful CONNECT; remove the session when CONNECT is not sent | CVE-2025-41254 |
| spring-websocket/src/test/java/org/springframework/web/socket/messaging/StompSubProtocolHandlerTests.java | Regression tests for frames sent before (or after a failed) CONNECT | CVE-2025-41254 |
| spring-websocket/src/test/java/org/springframework/web/socket/config/annotation/WebSocketMessageBrokerConfigurationSupportTests.java, spring-websocket/src/test/java/org/springframework/web/socket/messaging/StompWebSocketIntegrationTests.java | Send CONNECT before SEND | CVE-2025-41254 |
| spring-web/src/main/java/org/springframework/http/codec/ServerSentEvent.java | `Builder.id()`/`event()` reject values containing `\n` or `\r` (`IllegalArgumentException`) | CVE-2026-22735 |
| spring-web/src/main/java/org/springframework/http/codec/ServerSentEventHttpMessageWriter.java | String data and comments: `\n`, `\r` and `\r\n` all become a new `data:`/`:` line | CVE-2026-22735 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/mvc/method/annotation/SseEmitter.java | `id()`/`name()` reject `\n`/`\r`; String data and comments escape `\n`, `\r`, `\r\n` into `data:`/`:` lines | CVE-2026-22735 |
| spring-web/src/test/java/org/springframework/http/codec/ServerSentEventTests.java | New regression tests (id/event with CR/LF) | CVE-2026-22735 |
| spring-web/src/test/java/org/springframework/http/codec/ServerSentEventHttpMessageWriterTests.java | Regression tests for CR/CRLF in data and comments | CVE-2026-22735 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/mvc/method/annotation/SseEmitterTests.java | Regression tests for CR/LF in id/name/comment/data | CVE-2026-22735 |
| src/checkstyle/header.txt | Accept `20xx-present` for the original-authors line so copied upstream test headers stay verbatim (Apache 2.0 §4c) | CVE-2026-22735 |
| spring-webmvc/.../servlet/view/script/ScriptTemplateView.java | `getResource` normalises the location, rejects invalid locations (`../`, WEB-INF/META-INF, URLs, encoded variants) and requires the resource to lie under the resource loader path (inline port of upstream 317a1f9909 and the URL-check widening of 38a35e0c4f, no shared helper) | CVE-2026-22737 |
| spring-webflux/.../reactive/result/view/script/ScriptTemplateView.java | Same as above | CVE-2026-22737 |
| ScriptTemplateViewResourceTests (webmvc, webflux, new) + webjars test resource | Regression tests for resource lookup (traversal, URL forms, META-INF/WebJar configuration); not disabled on JDK 15+ | CVE-2026-22737 |
| spring-web/src/main/java/org/springframework/http/codec/multipart/MultipartHttpMessageReader.java | readMono deletes already-collected parts (temp files) when the collected map is discarded (error/cancel) | CVE-2026-22740 |
| spring-web/src/test/java/org/springframework/http/codec/multipart/MultipartHttpMessageReaderTests.java | new regression test (added file) | CVE-2026-22740 |
| spring-webmvc/.../servlet/resource/EncodedResourceResolver.java, spring-webflux/.../reactive/resource/EncodedResourceResolver.java, and both CachingResourceResolver.java | Accept-Encoding is parsed once by a new package-private `parseAcceptEncoding(request/exchange)` and matched by exact token (previously substring match) in the encoded resolver and in the cache key | CVE-2026-22741 |
| spring-core/src/main/java/org/springframework/core/io/FileSystemResource.java | `isReadable()` checks `File.exists()` before `canRead()` | CVE-2026-22745 |
| spring-core/src/test/java/org/springframework/core/io/ResourceTests.java | Regression tests for `isReadable()` call order | CVE-2026-22745 |
| spring-websocket/.../adapter/AbstractWebSocketSession.java | `idGenerator` is now `JdkIdGenerator` (SecureRandom-based UUIDs) instead of `AlternativeJdkIdGenerator` | CVE-2026-41838 |
| spring-web/src/main/java/org/springframework/web/server/session/InMemoryWebSessionStore.java | changeSessionId() and save() synchronised with a per-session lock; save() uses putIfAbsent so a stale id is not re-registered | CVE-2026-41839 |
| spring-web/src/main/java/org/springframework/http/codec/multipart/PartGenerator.java | `CreateFileState.canRequest()` returns false so no new token is requested while the temp file is being created | CVE-2026-41840 |
| spring-web/src/main/java/org/springframework/http/codec/multipart/MultipartParser.java | `HeadersState` moves to `DisposedState` (releasing the buffer) when the max headers size is exceeded | CVE-2026-41840 |
| spring-webmvc/.../servlet/resource/CachingResourceResolver.java, spring-webflux/.../reactive/resource/CachingResourceResolver.java | Cache key for resolved resources now includes the resource locations; new protected `computeKey(request/exchange, path, locations)` (`@since 5.3.39.1`), old two-argument overload deprecated and no longer called | CVE-2026-41841 |
| spring-webmvc/.../servlet/resource/AbstractVersionStrategy.java | `FileNameVersionPathStrategy.removeVersion` removes only the last occurrence of the version string | CVE-2026-41842 |
| spring-webflux/.../reactive/resource/AbstractFileNameVersionStrategy.java | `removeVersion` removes only the last occurrence of the version string | CVE-2026-41842 |
| spring-webmvc/.../servlet/resource/VersionResourceResolver.java, ResourceHandlerUtils.java (new, package-private) | Reject (return null) a version-stripped path that is empty or fails the handler's isInvalidPath/isInvalidEncodedPath checks, before calling the resolver chain | CVE-2026-41842 |
| spring-webflux/.../reactive/resource/VersionResourceResolver.java, ResourceHandlerUtils.java (new, package-private) | Same guard (returns Mono.empty()) | CVE-2026-41842 |
| (same change) | The post-removeVersion path guard also fixes the path traversal advisory GHSA-72pg-x5f8-j25j | CVE-2026-41843 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/view/DefaultRequestToViewNameTranslator.java | `getViewName` rejects default view names starting with `redirect:` or `forward:` with a 400 `ResponseStatusException` | CVE-2026-41844 |
| spring-webflux/src/main/java/org/springframework/web/reactive/result/view/ViewResolutionResultHandler.java | Default view name derived from the request path is rejected with a 400 `ResponseStatusException` when it starts with `redirect:` | CVE-2026-41844 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/view/DefaultRequestToViewNameTranslatorTests.java | Regression tests for rejected `redirect:`/`forward:` prefixes | CVE-2026-41844 |
| spring-webflux/src/test/java/org/springframework/web/reactive/result/view/ViewResolutionResultHandlerTests.java | Regression test for rejected `redirect:` prefix | CVE-2026-41844 |
| spring-web/src/main/java/org/springframework/web/util/JavaScriptUtils.java | `javaScriptEscape` now escapes the backtick as the six-character sequence `\u0060` and the dollar sign as `\u0024` (template-literal injection) | CVE-2026-41845 |
| spring-web/src/test/java/org/springframework/web/util/JavaScriptUtilsTests.java | Regression tests for backtick/`$` escaping | CVE-2026-41845 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/tags/form/AbstractHtmlElementTag.java | cssStyle, cssClass and cssErrorClass are now HTML-escaped like other attributes (honours htmlEscape) | CVE-2026-41846 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/tags/form/FormTag.java | cssClass is now HTML-escaped | CVE-2026-41846 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/tags/form/FormTagTests.java | Regression test for escaping of cssClass/cssStyle | CVE-2026-41846 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/tags/form/InputTagTests.java | Regression test for escaping of cssClass/cssErrorClass | CVE-2026-41846 |
| spring-webflux/src/main/kotlin/org/springframework/web/reactive/function/server/RouterFunctionDsl.kt | `filter` passes the (possibly replaced) request to the next handler (`next.handle(it)`); test added in RouterFunctionDslTests.kt | CVE-2026-41847 |
| spring-core/src/main/java/org/springframework/util/AntPathMatcher.java | Wrap the input of regex-based segment matching in a `MaxAttemptsCharSequence` that throws `IllegalStateException` after 1,000,000 character accesses (ReDoS guard) | CVE-2026-41848 |
| spring-expression/src/main/java/org/springframework/expression/spel/ast/OpMultiply.java | Compute repeated-text size in `long` and reject negative/oversized results (int overflow bypassed MAX_REPEATED_TEXT_SIZE); return "" immediately for empty repeated text | CVE-2026-41849 |
| spring-expression/.../spel/ast/OperatorMatches.java | Pattern cache is now a bounded `ConcurrentLruCache` (256 entries); added `MAX_PATTERN_CACHE_SIZE` and a `ConcurrentLruCache` constructor; the `ConcurrentMap` constructor is deprecated and its map ignored; regex length check runs before cache lookup | CVE-2026-41851 |
| spring-expression/.../spel/standard/InternalSpelExpressionParser.java | Uses a bounded `ConcurrentLruCache` for the shared pattern cache | CVE-2026-41851 |
| spring-expression/.../spel/EvaluationTests.java | Regression test: pattern cache stays bounded | CVE-2026-41851 |
| spring-expression/src/main/java/org/springframework/expression/spel/support/ReflectivePropertyAccessor.java | `findGetterForProperty` ignores `void`-returning methods (get*/is*/plain-name) so they are not treated as readable properties; reuse the suffix array | CVE-2026-41852 |
| spring-core/src/main/java/org/springframework/util/MimeTypeUtils.java | `parseMimeType` no longer toggles quoted state on a backslash-escaped quote (quoted-pair) | CVE-2026-41853 |
| spring-jms/.../support/converter/MappingJackson2MessageConverter.java | Add opt-in `setTrustedPackages(String...)`; type ids outside the trusted packages (incl. array element types) are rejected with `MessageConversionException` before `ClassUtils.forName` | CVE-2026-41855 |
| spring-jms/.../support/converter/MappingJackson2MessageConverterTests.java | Regression tests for trusted/untrusted packages | CVE-2026-41855 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/view/xslt/XsltView.java | Normalize and validate the stylesheet location (reject URLs, "../", WEB-INF/META-INF, encoded variants) before resolving it; adds regression test in XsltViewTests | CVE-2026-47884 |
| spring-webflux/src/main/java/org/springframework/web/reactive/function/server/RouterFunctions.java | RouterFunctionWebHandler answers CORS pre-flight requests with 403 instead of invoking the handler (Behaviour change: apps with no CorsWebFilter/CORS handling that relied on the handler for pre-flight now get 403) | CVE-2026-47892 |
| spring-webflux/src/test/java/org/springframework/web/reactive/function/server/RouterFunctionsTests.java | Regression tests for pre-flight handling | CVE-2026-47892 |
| spring-web/src/main/java/org/springframework/web/util/ContentCachingRequestWrapper.java | Cap initial buffer sized from client Content-Length at 64 KiB | HARDEN-1 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/tags/form/ButtonTag.java | `writeValue` passes the value through `getDisplayString` so it is HTML-escaped per `htmlEscape` | hardening (no CVE), upstream gh-37017 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/tags/form/ButtonTagTests.java | Regression test `valueIsHtmlEscaped` | hardening (no CVE), upstream gh-37017 |
| spring-web/src/main/java/org/springframework/http/codec/xml/XmlEventDecoder.java | Aalto async parsing no longer enforces `maxInMemorySize` itself; it only reports received bytes to a package-private `ReceivedByteTracker` passed via a package-private hint | CVE-2026-47891 |
| spring-web/src/main/java/org/springframework/http/codec/xml/Jaxb2XmlDecoder.java | `decode`/`split` enforce `maxInMemorySize` while aggregating the XML events of the target element (counter reset only between elements); message "Exceeded limit on max bytes per XML node" | CVE-2026-47891 |
| spring-web/src/test/java/org/springframework/http/codec/xml/Jaxb2XmlDecoderTests.java | Regression test `decodeAsyncExceedsMaxInMemorySize` (root-typed decoding of many small child elements) | CVE-2026-47891 |
| spring-web/src/test/java/org/springframework/http/codec/xml/XmlEventDecoderTests.java | Removed `toXMLEventsWithLimit` (limit no longer applies at this level for Aalto), as upstream | CVE-2026-47891 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/function/SseServerResponse.java | Escape "\n", "\r" and "\r\n" in data/comment values (private helper, no new public API); `id()`/`event()` reject CR/LF | CVE-2026-59313 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/function/SseServerResponseTests.java | Regression tests: CR in data/comment, CR/LF in id/event | CVE-2026-59313 |
| spring-expression/src/main/java/org/springframework/expression/EvaluationContext.java | New default method `isCompilationSupported()` (returns `true`), `@since 5.3.39.1` | CVE-2026-59283 |
| spring-expression/src/main/java/org/springframework/expression/spel/standard/SpelExpression.java | `checkCompile` skips compilation, and all eight `getValue` variants skip an existing compiled form, when the context does not support compilation | CVE-2026-59283 |
| spring-expression/src/main/java/org/springframework/expression/spel/support/SimpleEvaluationContext.java | Compilation not supported by default; opt in via new `Builder.withCompilationSupported()` | CVE-2026-59283 |
| spring-expression/src/test/java/org/springframework/expression/spel/standard/SpelCompilerTests.java | Regression tests: SimpleEvaluationContext blocks/ignores SpEL compilation | CVE-2026-59283 |
| spring-expression/src/test/java/org/springframework/expression/spel/support/SimpleEvaluationContextTests.java | Tests for `isCompilationSupported()` default and opt-in | CVE-2026-59283 |
| spring-expression/.../spel/ast/OperatorPower.java | Reject `BigDecimal`/`BigInteger` power operations whose estimated result size (base bit length x exponent) exceeds a fixed 1,000,000 bits (unbounded `pow` allowed CPU/memory DoS) | CVE-2026-47886 |
| spring-expression/.../spel/SpelMessage.java | New `MAX_BIG_POWER_RESULT_EXCEEDED` (EL1086E) | CVE-2026-47886 |
| spring-expression/.../spel/OperatorTests.java | Regression test: oversized BigDecimal/BigInteger power is rejected | CVE-2026-47886 |
| spring-messaging/src/main/java/org/springframework/messaging/rsocket/annotation/support/MessagingRSocket.java | `createHeaders` releases the incoming Payload (SETUP and request frames) when header creation fails early (e.g. malformed metadata/route), fixing a buffer leak | CVE-2026-47888 |
| spring-messaging/src/test/java/org/springframework/messaging/rsocket/annotation/support/MessagingRSocketTests.java | New regression tests for Payload release on early error (request and SETUP) | CVE-2026-47888 |
| spring-webflux/src/main/java/org/springframework/web/reactive/socket/server/support/HandshakeWebSocketService.java | Invalid `Upgrade`/`Connection` handshake errors no longer echo the request headers in the exception reason/debug log | CVE-2026-47893 |
| spring-webflux/src/test/java/org/springframework/web/reactive/socket/server/support/HandshakeWebSocketServiceTests.java | Regression tests `invalidUpgradeHeaderDoesNotExposeRequestHeaders`, `invalidConnectionHeaderDoesNotExposeRequestHeaders` | CVE-2026-47893 |
| spring-beans/src/main/java/org/springframework/beans/AbstractNestablePropertyAccessor.java | List branch of `getPropertyValue` rejects an out-of-bounds index with `InvalidPropertyException` unless auto-grow is enabled and the index is below the limit (then `List.get` may create the element, e.g. `AutoPopulatingList`) (Behaviour change: message/cause for an out-of-range list index) | CVE-2026-59282 |
| spring-beans/src/test/java/org/springframework/beans/BeanWrapperAutoGrowingTests.java | Regression tests for self-populating (typed and raw) lists against the auto-grow limit | CVE-2026-59282 |
| spring-context/src/main/java/org/springframework/validation/DirectFieldBindingResult.java | New additive constructor with `autoGrowCollectionLimit` (`@since 5.3.39.1`); the limit is applied to the `DirectFieldAccessor` (Behaviour change: direct field binding no longer auto-grows beyond the `DataBinder` limit, default 256) | CVE-2026-59282 |
| spring-context/src/main/java/org/springframework/validation/DataBinder.java | `createDirectFieldBindingResult` passes the auto-grow collection limit; Javadoc | CVE-2026-59282 |
| spring-context/src/test/java/org/springframework/validation/DataBinderFieldAccessTests.java | Regression tests for the auto-grow limit with direct field access | CVE-2026-59282 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/mvc/UrlFilenameViewController.java | postProcessViewName rejects view names starting with `redirect:` or `forward:` with ResponseStatusException(400) (Behaviour change) | CVE-2026-47887 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/mvc/UrlFilenameViewControllerTests.java | Regression tests for redirect:/forward: view names | CVE-2026-47887 |
| spring-web/src/main/java/org/springframework/web/bind/EscapedErrors.java | `getFieldErrors()` and `getFieldError()` (no-arg) now HTML-escape default message and String rejected value like the other accessors | CVE-2026-59281 |
| spring-web/src/test/java/org/springframework/web/bind/EscapedErrorsTests.java | Regression test: no-arg field error accessors escape | CVE-2026-59281 |
| spring-context-support/src/main/java/org/springframework/ui/freemarker/SpringTemplateLoader.java | `findTemplateSource` returns null (template not found) for names containing a backslash (Behaviour change: see below) | CVE-2026-59280 |
| spring-context-support/src/test/java/org/springframework/ui/freemarker/SpringTemplateLoaderTests.java | New regression test: backslash template names are rejected | CVE-2026-59280 |
| spring-web/src/main/java/org/springframework/http/ContentDisposition.java | `toString()` strips control characters (CR, LF, 0x00-0x1F, 0x7F) from `name` and `filename`, and escapes quotes in `name` | CVE-2026-59314 |
| spring-web/src/test/java/org/springframework/http/ContentDispositionTests.java | Regression tests: CR/LF in filename, encoded filename and name; quote injection via name | CVE-2026-59314 |
| spring-web/src/main/java/org/springframework/web/util/UriComponentsBuilder.java | `checkSchemeAndHost` rejects IPv6 hosts with an internal `]` or a non-empty path not starting with `/` in `fromUriString`, `fromHttpUrl`, and `fromOriginHeader` (adapted from upstream 6.2.x `RfcUriParser` fix `ce90e4b11f`) | CVE-2026-41854 |
| spring-web/src/test/java/org/springframework/web/util/UriComponentsBuilderTests.java | Regression tests for malformed IPv6 host trailing characters in `fromUriString`, `fromHttpUrl`, and `fromOriginHeader`, plus valid IPv6 control cases | CVE-2026-41854 |
| spring-beans/src/main/java/org/springframework/beans/AbstractNestablePropertyAccessor.java | `getPropertyNameTokens` tracks `consumedIndex` across key segments and throws `InvalidPropertyException` when trailing characters follow `]` or appear between key segments (`4721da88cdbb`); `getPropertyAccessorForPropertyPath` eagerly rejects property paths with unbalanced brackets (`6f5c6130bffc`) | CVE-2026-59374 |
| spring-beans/src/main/java/org/springframework/beans/PropertyAccessorUtils.java | Add package-private `hasUnbalancedBrackets(String)` helper to detect unbalanced `[` / `]` brackets (backport of upstream 7.0.x `6f5c6130bffc`) | CVE-2026-59374 |
| spring-beans/src/test/java/org/springframework/beans/AbstractPropertyAccessorTests.java | Regression tests rejecting indexed/mapped property paths with trailing text after `]` or unbalanced brackets (`BeanWrapperTests` and `DirectFieldAccessorTests`) | CVE-2026-59374 |
| spring-beans/src/test/java/org/springframework/beans/PropertyAccessorUtilsTests.java | Unit tests for `hasUnbalancedBrackets` | CVE-2026-59374 |
| spring-context/src/test/java/org/springframework/validation/DataBinderTests.java | Regression tests verifying `disallowedFields` cannot be bypassed via trailing characters after `]` (`someMap[key1]foo`) or unbalanced brackets (`spouse.[.name`, `someMap[key1].[.name`) under both bean and direct-field access | CVE-2026-59374 |
| spring-web/src/main/java/org/springframework/http/codec/multipart/MultipartParser.java | `HeadersState.parseHeaders` rejects part headers containing bare CR/LF, missing `:`, or missing CRLF termination with `DecodingException` (disposing remaining body buffer); `PreambleState` and `BodyState` match both RFC-2046 boundary variants (`CR LF` or `--`) with 5.3 `sliceFrom` arithmetic (`sliceFromSuffix` handles split-buffer suffixes) | CVE-2026-59389 |
| spring-web/src/test/java/org/springframework/http/codec/multipart/DefaultPartHttpMessageReaderTests.java, MultipartParserTests.java, partial-boundary.multipart | Regression tests for bare LF/CR and colon-less part headers, partial boundary treated as body content, split-buffer boundary suffix handling, and leak-free disposal | CVE-2026-59389 |
| spring-web/src/main/java/org/springframework/http/codec/xml/XmlEventDecoder.java | In Aalto async parsing, check `ReceivedByteTracker.isMaxInMemorySizeExceeded()` when `EVENT_INCOMPLETE` is returned with no emitted events and throw `DataBufferLimitException` | CVE-2026-59393 |
| spring-web/src/test/java/org/springframework/http/codec/xml/Jaxb2XmlDecoderTests.java | Regression tests for unterminated XML tokens (attribute value, comment, CDATA, processing instruction) exceeding `maxInMemorySize`, plus control test for many small elements in a large buffer | CVE-2026-59393 |
| spring-expression/src/main/java/org/springframework/expression/spel/support/SimpleEvaluationContext.java | Default to a restricted `DefaultConversionService` (removing reflective `Object -> Object` converters); add additive `Builder.withConverter(...)` and `REFLECTIVE_CONVERSION_PROPERTY_NAME` (`spring.expression.reflectiveConversion`, `@since 5.3.39.1`) | CVE-2026-59430 |
| spring-expression/src/test/java/org/springframework/expression/spel/support/SimpleEvaluationContextTests.java | Regression tests for restricted default conversion, `withConverter(...)`, builder conflict check, common conversions, custom `TypeConverter`, and `spring.expression.reflectiveConversion` escape hatch | CVE-2026-59430 |
| spring-web/src/main/java/org/springframework/web/util/pattern/MaxAttemptsCharSequence.java | New package-private `CharSequence` wrapper limiting character accesses to 1,000,000 per regex match (ReDoS guard, aligned with `AntPathMatcher` in CVE-2026-41848) | CVE-2026-59429 |
| spring-web/src/main/java/org/springframework/web/util/pattern/CaptureVariablePathElement.java | Wrap `candidateCapture` in `MaxAttemptsCharSequence` before matching `constraintPattern` | CVE-2026-59429 |
| spring-web/src/main/java/org/springframework/web/util/pattern/RegexPathElement.java | Wrap `textToMatch` in `MaxAttemptsCharSequence` before matching `pattern` | CVE-2026-59429 |
| spring-web/src/test/java/org/springframework/web/util/pattern/PathPatternTests.java | Regression tests for excessive backtracking in capture-variable regex and regex path elements | CVE-2026-59429 |
| spring-websocket/src/main/java/org/springframework/web/socket/server/support/WebSocketHttpRequestHandler.java | Track whether an `OriginHandshakeInterceptor` is configured and reject cross-origin handshakes with HTTP 403 (`WebUtils.isSameOrigin`) when none is configured (Behaviour change: see below) | CVE-2026-59390 |
| spring-websocket/src/test/java/org/springframework/web/socket/server/support/WebSocketHttpRequestHandlerTests.java | Regression tests for mandatory cross-origin rejection without `OriginHandshakeInterceptor`, allowed cross-origin with `OriginHandshakeInterceptor`, same-origin pass-through, and interceptor removal reset | CVE-2026-59390 |
| spring-messaging/src/main/java/org/springframework/messaging/simp/stomp/StompEncoder.java | Always skip client-supplied `content-length` native headers regardless of STOMP command (computed `content-length` is still added when required) | CVE-2026-59391 |
| spring-messaging/src/test/java/org/springframework/messaging/simp/stomp/StompEncoderTests.java | Regression tests verifying `content-length` is dropped on non-body STOMP commands (`SUBSCRIBE`, `DISCONNECT`) and recomputed on `SEND` | CVE-2026-59391 |
| spring-messaging/src/main/java/org/springframework/messaging/simp/user/DefaultUserDestinationResolver.java | Percent-encode pattern characters (`*`, `?`, `{`, `}`) in `sessionId` before building `-user<sessionId>` target destinations | CVE-2026-59392 |
| spring-messaging/src/test/java/org/springframework/messaging/simp/user/DefaultUserDestinationResolverTests.java | Regression tests verifying `*`, `?`, `{`, `}` in `sessionId` are percent-encoded for `SUBSCRIBE`, `UNSUBSCRIBE`, and `MESSAGE` | CVE-2026-59392 |
| spring-core/src/main/java/org/springframework/core/codec/StringDecoder.java | `processDataBuffer` releases retained slices (already collected or in flight) when an error such as `DataBufferLimitException` is raised, and leaves the source buffer to `doOnDiscard` instead of also releasing it in `finally` (no double release) | CVE-2026-59418 |
| spring-core/src/test/java/org/springframework/core/codec/StringDecoderTests.java | Leak regression tests: limit exceeded after splitting frames, when joining a split frame, with a large remainder, and source buffer released once (with and without a preceding delimiter) | CVE-2026-59418 |
| spring-web/src/main/java/org/springframework/web/accept/AbstractMappingContentNegotiationStrategy.java | Stop caching media types returned by `handleNoMatch` (`MediaTypeFactory` fallback) into the base `MappingMediaTypeFileExtensionResolver` maps | CVE-2026-59398 |
| spring-webflux/src/main/java/org/springframework/web/reactive/accept/ParameterContentTypeResolver.java | Make `mediaTypes` map immutable (`Collections.unmodifiableMap(LinkedHashMap)`), stop caching `MediaTypeFactory` fallbacks, and skip `MediaTypeFactory` fallback when the key contains `.` | CVE-2026-59398 |
| spring-web/src/test/java/org/springframework/web/accept/MappingContentNegotiationStrategyTests.java | Regression tests verifying `handleNoMatch` and `MediaTypeFactory` fallbacks (including dotted keys) are not added to registered mappings or `HttpMediaTypeNotAcceptableException` supported types | CVE-2026-59398 |
| spring-webflux/src/test/java/org/springframework/web/reactive/accept/ParameterContentTypeResolverTests.java | Regression tests verifying `MediaTypeFactory` fallbacks are not added to `NotAcceptableStatusException` supported types, dotted unregistered keys are rejected, and registered dotted keys still resolve | CVE-2026-59398 |
| spring-web/src/main/java/org/springframework/web/accept/PathExtensionContentNegotiationStrategy.java | Override `resolveFileExtensions(MediaType)` with a read-only fallback to the static `mime.types` table (unless `useRegisteredExtensionsOnly`), so `ContentNegotiatingViewResolver` keeps finding `view.<ext>` candidates without fallback media types being registered (5.3-only adaptation; upstream 7.0 removed this strategy) | CVE-2026-59398 |
| spring-web/src/test/java/org/springframework/web/accept/PathExtensionContentNegotiationStrategyTests.java, spring-webmvc/src/test/java/org/springframework/web/servlet/view/ContentNegotiatingViewResolverTests.java | Regression tests verifying the read-only extension fallback leaves registered mappings unchanged and `resolveViewNameFilename` still resolves `test.html` views | CVE-2026-59398 |

### Behaviour changes

- **CVE-2026-47886**: SpEL `^` on `BigDecimal`/`BigInteger` operands now throws `SpelEvaluationException` (EL1086E) when base bit length x exponent exceeds 1,000,000 bits (about 300,000 decimal digits). The limit is fixed (upstream 7.0.x makes it configurable via `SpelParserConfiguration`/`spring.expression.maxBigPowerBits`; not ported to avoid a public API change).

- **CVE-2024-38816**: `RouterFunctions.resources()` now rejects request paths whose URL-decoded form is
  invalid after normalisation (e.g. `..%2f%2f..%2f%2f`) and decodes the path exactly once with `UriUtils` for
  non-`UrlResource` locations; a new `protected processPath` method also replaces backslashes and duplicate slashes.

- **CVE-2024-38819**: `processPath` now URL-decodes (twice at most) and normalizes the path before
  validation, so encoded/double-encoded `../` sequences are collapsed or rejected; a path with a malformed `%` escape
  is rejected (404). Request paths containing a literal `%` that is not a valid escape no longer resolve.

- **CVE-2025-22233**: `DataBinder.getDisallowedFields()` now returns patterns as given (canonical, not lower-cased); subclasses overriding `setDisallowedFields`/`isAllowed` must account for case-insensitive matching in `isAllowed`.

- **CVE-2025-41242**: `StringUtils.uriDecode` / `UriUtils.decode` now leave raw (non-`%`) characters unchanged instead of truncating chars above U+00FF (e.g. U+012E became `.`). Malformed `%` sequences still throw `IllegalArgumentException`.

- **CVE-2025-41249**: annotations (e.g. @Transactional, @Cacheable, @PreAuthorize, and parameter annotations on web handler methods) declared on generic interface/superclass methods are now applied to overriding methods whose parameter types are unresolved generics; previously they were silently ignored. Applications may observe newly enforced transaction, caching or security behaviour.

- **CVE-2025-41254**: `StompSubProtocolHandler` now answers a STOMP ERROR frame ("Unknown session") to any client frame other than CONNECT/STOMP received for a WebSocket session that has not completed CONNECT (or whose CONNECT was not sent to the channel, which also stops processing of the remaining frames in that WebSocket message). Clients that skip CONNECT (non-compliant with the STOMP protocol) will no longer work.

- **CVE-2026-47887**: `UrlFilenameViewController` (and subclasses using the default `postProcessViewName`) now throws `ResponseStatusException` (400) when the resulting view name starts with `redirect:` or `forward:` (e.g. request `/redirect:https://evil`); previously the view resolver would act on it (open redirect). Upstream behaviour; subclasses overriding `postProcessViewName` are not checked.
- **CVE-2026-22735**: `ServerSentEvent.builder().id(..)`/`.event(..)` and `SseEmitter.event().id(..)`/`.name(..)` now throw `IllegalArgumentException` if the value contains `\n` or `\r` (upstream behaviour; no escaping).

- **CVE-2026-22735**: Multi-line String data and comments are split into one `data:`/`:` line per line break, treating `\r` and `\r\n` like `\n`. In `SseEmitter` (MVC), String data with line breaks was previously sent verbatim (no `data:` prefix) and is now prefixed per line, matching WebFlux.

- **CVE-2026-22737**: `ScriptTemplateView` (MVC and WebFlux) no longer resolves script/template locations containing `../`
  (also encoded), `WEB-INF`/`META-INF`, or URL forms (any location containing `:` that is a URL or has a `classpath:`,
  `file:` or `url:` prefix, with or without a leading slash), nor resources that resolve outside the configured
  resource loader path. Leading/duplicate slashes and backslashes are normalised.

- **CVE-2026-22737**: WebJars: `scripts` configured as `/META-INF/resources/webjars/...` (the form suggested by the
  `ScriptTemplateConfigurer` javadoc) and `classpath:`/`file:` script or template locations now fail with
  `Script resource [...] not found` / `Template resource [...] not found`, identical to upstream 6.2.x. Do not rely on
  those forms; configure the resource loader path instead and use plain relative paths, e.g.
  `configurer.setResourceLoaderPath("classpath:/META-INF/resources/webjars/")` with
  `configurer.setScripts("mustache/mustache.js")` (covered by `ScriptTemplateViewResourceTests`).

- **CVE-2026-22741**: `EncodedResourceResolver` now selects an encoded variant only when the (lower-cased, q-value stripped) Accept-Encoding token equals a configured coding; headers such as `xgzip` no longer match `gzip`. Token order of the request now drives the preference order (as upstream 6.2.18), instead of the order of the configured contentCodings. Note: q=0 is still not honoured (same as upstream).

- **CVE-2026-41841**: the resolved-resource cache key format changes (`resolvedResource:<locationsHash>:<path>`), so existing cache entries are not reused after upgrade. Subclasses that only override the deprecated `computeKey(request, path)` are no longer consulted by `resolveResourceInternal`; they must override the three-argument overload (same as upstream 6.2.19).

- **CVE-2026-41842**: file-name/content version strategies remove only the last "-<version>" occurrence; versioned requests whose version-stripped path is empty or invalid now resolve to not-found without reaching the resolver chain.

- **CVE-2026-41844**: when no view name is specified, the default view name derived from the request path is no longer allowed to start with `redirect:` (MVC and WebFlux) or `forward:` (MVC only, including after a configured prefix is applied); such requests fail with HTTP 400 instead of triggering a redirect/forward (open redirect). Paths that merely contain the prefix after a directory segment are unchanged.

- **CVE-2026-41845**: `JavaScriptUtils.javaScriptEscape` (and callers: JSP tags with `javaScriptEscape`, SockJS html-file transport) now emits `\u0060` for the backtick and `\u0024` for the dollar sign, preventing template-literal injection (`${...}`). Output decodes to the same characters inside JavaScript string literals; code that compares escaped output literally will see the difference.

- **CVE-2026-41846**: JSP form tags (`<form:*>`) now HTML-escape the `cssClass`, `cssErrorClass` and `cssStyle`
  attribute values (subject to the tag's `htmlEscape` setting / `defaultHtmlEscape` context param). Values that
  contained HTML special characters were previously written raw.

- **CVE-2026-41848**: `AntPathMatcher` only changes behaviour for patterns containing a user-supplied regex in a URI template variable (`{name:regex}`) whose matching needs more than 1,000,000 `charAt` calls on a single match attempt; such calls now throw `IllegalStateException("Too many character access attempts encountered during pattern matching")` instead of running for an unbounded time. Ordinary Ant patterns (`*`, `?`, `**`, `{var}`) and normal-sized regexes are unaffected; callers that previously tolerated pathological (very slow) matches will now see the exception.

- **CVE-2026-41851**: SpEL `matches` caches at most 256 compiled patterns per parser instance (LRU eviction); the `OperatorMatches(ConcurrentMap, ...)` constructor ignores the supplied map.

- **CVE-2026-41852**: a property whose only matching accessor is a `void` zero-arg method (e.g. `getInvalid()`) is no longer readable via `ReflectivePropertyAccessor`; it now yields `PROPERTY_OR_FIELD_NOT_READABLE`.

- **CVE-2026-47884** (`XsltView`): stylesheet locations that look like URLs (contain `:/`, e.g. `classpath:/x.xsl`, `file:/...`), contain `../` (also encoded) or reference `WEB-INF`/`META-INF` are now rejected at view initialization with `ApplicationContextException`, as in upstream. Use `classpath:x.xsl` or a plain path such as `/x.xsl`.

- **HARDEN-4**: the `value` attribute of `<form:button>` is now HTML-escaped (as with other form tags); previously it was written raw.
- **CVE-2026-47893**: WebFlux `HandshakeWebSocketService` answers an invalid `Upgrade` or `Connection` header with 400 and the static reasons `Can "Upgrade" only to "WebSocket".` / `"Connection" must be "upgrade".` instead of a reason that dumped all request headers (e.g. `Authorization`); the debug log line changes the same way. Clients or tests matching the old text must be updated.

- **CVE-2026-59281**: `EscapedErrors.getFieldErrors()` and `getFieldError()` (no-arg) now return copies whose default message and String rejected value are HTML-escaped (consistent with `getFieldErrors(String)`/`getAllErrors()`); code that read the raw values through an `EscapedErrors` and escaped them itself will now double-escape.

- **CVE-2026-59280**: `SpringTemplateLoader.findTemplateSource` now treats template names containing a backslash as not found. Templates whose names legitimately contain `\` will no longer load.
- **CVE-2026-59314**: `ContentDisposition#toString()` (and thus `ContentDisposition.Builder` output) now silently drops
  control characters from `name` and `filename`, and backslash-escapes `"` in `name` (as already done for `filename`),
  preventing header/parameter injection. `parse()` is unchanged (no unescaping of `name`, as upstream 7.0.x does, was not ported).
- **CVE-2026-41854**: `UriComponentsBuilder.fromUriString`, `fromHttpUrl`, and `fromOriginHeader` now throw
  `IllegalArgumentException` ("Invalid IPV6 host in [...]") when an IPv6 literal host (`[...]`) has trailing non-`/`
  path characters (such as `https://[1abc:2abc:3abc::5ABC:6abc]resource`, `https://[::1]evil.com/path`, or
  `https://[::1]\evil.com`) or an internal `]`. Valid IPv6 URIs with empty path, `/...` path, `:port`, `?query`, or
  `#fragment` continue to parse unchanged.
- **CVE-2026-59374**: `AbstractNestablePropertyAccessor` (used by `BeanWrapperImpl`, `DirectFieldAccessor`, and
  `DataBinder`) now rejects two classes of malformed property paths that could bypass `DataBinder` `disallowedFields`:
  (1) indexed/mapped property paths with extra characters after a closing `]` or between consecutive `[...]` key
  segments (for example `map[key]foo`, `list[0]x`, `array[0]name`, `map[key1]foo[key2]`, or `map[key1]foo.name`) now
  throw `InvalidPropertyException` ("Invalid property key in path '...'"); and (2) property paths with unbalanced `[`
  or `]` brackets (for example `address.[.city`, `address.].city`, `map[key1].[.name`) are now eagerly rejected in
  `getPropertyAccessorForPropertyPath` with `NotReadablePropertyException` on read and `NotWritablePropertyException`
  on write before navigating nested properties. Valid nested and multi-key paths (e.g. `map[key].name`,
  `map[key1][key2]`, `map[key5[foo]].name`) are unaffected.
- **CVE-2026-59389**: WebFlux `MultipartParser` now rejects malformed multipart part headers (bare `\n`, bare `\r`,
  header lines without `:`, empty header names, or headers not terminated by `\r\n`) with `DecodingException` instead
  of silently ignoring or misparsing them, trims optional leading/trailing spaces and tabs on header values, and
  requires preamble/body boundaries to be followed by `\r\n` or `--` per RFC-2046 (so partial boundary prefixes such as
  `--boundaryX` are treated as preamble/body content).
- **CVE-2026-59393**: `XmlEventDecoder` (Aalto async path, used by `Jaxb2XmlDecoder`) now checks `ReceivedByteTracker` when the parser returns `EVENT_INCOMPLETE` with no emitted events and throws `DataBufferLimitException` ("Exceeded limit on max bytes per XML node: ...") once `maxInMemorySize` is exceeded, closing an unbounded-buffering gap for unterminated tokens (attribute values, comments, CDATA sections, processing instructions).
- **CVE-2026-59430**: `SimpleEvaluationContext` now defaults to a restricted `DefaultConversionService` with the reflective `Object -> Object` converters (`ObjectToObjectConverter`, `IdToEntityConverter`) removed, so conversions relying on arbitrary constructors, static `valueOf`/`of`/`from`/`find<EntityName>` factory methods, or `to<TargetType>()` methods now fail with `SpelEvaluationException` (`ConverterNotFoundException` / `METHOD_NOT_FOUND`). Common scalar/enum/UUID/collection conversions remain supported, custom `ConversionService`/`TypeConverter` instances passed to the builder are still used as-is, dedicated converters can be registered via the new additive `SimpleEvaluationContext.Builder#withConverter(Class, Class, Converter)` (`@since 5.3.39.1`), and the previous global behaviour can be restored via `spring.expression.reflectiveConversion=true` (`SimpleEvaluationContext.REFLECTIVE_CONVERSION_PROPERTY_NAME`, `@since 5.3.39.1`).
- **CVE-2026-59429**: `PathPattern` regex matching (`CaptureVariablePathElement` and `RegexPathElement`) now wraps the matched segment in a package-private `MaxAttemptsCharSequence` that throws `IllegalStateException("Too many character access attempts encountered during pattern matching")` after 1,000,000 `charAt` calls, matching the `AntPathMatcher` guard from CVE-2026-41848.
- **CVE-2026-59390**: `WebSocketHttpRequestHandler` now enforces a same-origin check (`WebUtils.isSameOrigin`) and
  rejects cross-origin WebSocket handshakes with HTTP 403 (`FORBIDDEN`) when no `OriginHandshakeInterceptor` is
  configured. Applications configuring `WebSocketHttpRequestHandler` directly that intentionally accept cross-origin
  WebSocket requests must register an `OriginHandshakeInterceptor` with the expected allowed origins.
- **CVE-2026-59398**: `AbstractMappingContentNegotiationStrategy` (Spring MVC) and `ParameterContentTypeResolver` (Spring WebFlux) no longer cache fallback media types resolved via `handleNoMatch`/`MediaTypeFactory` into their registered mappings, preventing unbounded map growth and keeping `HttpMediaTypeNotAcceptableException` / `NotAcceptableStatusException` supported media types limited to configured mappings. In WebFlux `ParameterContentTypeResolver`, unregistered `format` parameter values containing `.` (e.g. `not.json`) are no longer passed to `MediaTypeFactory` fallback and now raise `NotAcceptableStatusException` (explicitly registered dotted keys continue to resolve). With `PathExtensionContentNegotiationStrategy`, `resolveFileExtensions` for an unregistered media type now returns every extension listed for it in `mime.types` (for example `html` and `htm` for `text/html`) instead of only the extensions seen in earlier requests, so `ContentNegotiatingViewResolver` may also try `view.htm`. Extensions known only to the servlet container (`ServletContext#getMimeType`, not listed in `mime.types`) are no longer returned by `resolveFileExtensions` after a first request; register them explicitly if views depend on them.

### New configuration (additive public API)

- `MappingJackson2MessageConverter#setTrustedPackages(String...)` (CVE-2026-41855). Identical to upstream
  6.2.19 (ee4e79002b). **Opt-in:** if not called, behaviour is unchanged and any class named in the JMS type id
  property is still resolved. Applications consuming messages from untrusted brokers/producers MUST call it.
  Matching is exact on the package name (no sub-package wildcard); an empty list rejects every unmapped type id.
  Types registered via `setTypeIdMappings` are not subject to the check.

### Security notices

#### Security notice — CVE-2026-41855 (mitigated, not closed by default)

Applications that consume JMS messages from untrusted or shared brokers/producers MUST call
`MappingJackson2MessageConverter#setTrustedPackages(...)` with the exact packages of their payload types
(no sub-package wildcards), or restrict types via `setTypeIdMappings`. Default behaviour is unchanged, as in upstream 6.2.19/7.0.x.

- **CVE-2026-47891**: `Jaxb2XmlDecoder.setMaxInMemorySize` is now enforced with Aalto async parsing against the bytes
  received while buffering the events of one element of the decoded type (previously the counter was reset at every
  depth-1 element, so a root-typed or deeply nested target could buffer unbounded events). Same default (256K), same
  exception (`DataBufferLimitException`, new message). `XmlEventDecoder.setMaxInMemorySize` no longer limits Aalto async
  parsing used standalone (it releases each buffer at once); the non-Aalto joined path is unchanged. No public API added
  (upstream's public `ReceivedByteTracker`/`BYTE_TRACKER_HINT` are package-private here).
- **CVE-2026-59313**: `ServerResponse.sse(...)` builders treat a lone CR (and CRLF) in `data`/`comment` values as a line
  break (one `data:`/`:` line each, as upstream 7.0.9), and `id()`/`event()` throw `IllegalArgumentException` when the value
  contains CR or LF. A trailing line separator now yields a final empty `data:` line (`"a\n"` previously wrote only `data:a`); empty data still writes `data:`.
- **CVE-2026-59283**: `SimpleEvaluationContext` no longer permits SpEL compilation, even when
  `spring.expression.compiler.mode` or `SpelParserConfiguration` enables IMMEDIATE/MIXED mode; expressions are
  interpreted (and an already-compiled form is ignored). Trusted callers can opt back in with
  `SimpleEvaluationContext.Builder#withCompilationSupported()`. New additive API: `EvaluationContext#isCompilationSupported()`
  (default `true`) and the builder method, as upstream 7.0.x (`@since 5.3.39.1`).

### Other notes

Release note (CVE-2026-41851): the deprecated `OperatorMatches(ConcurrentMap, ...)` constructor now ignores the passed map and uses an internal bounded LRU cache (256 patterns), as upstream 6.2.19; honouring a caller-supplied unbounded map would reintroduce the vulnerability. Operation tracking from the CVE-2026-41850 fix is NOT included (doc-mitigation).

- **CVE-2026-59282**: `DataBinder` with direct field access (`initDirectFieldAccess()`, e.g. `@InitBinder` setups) now applies `autoGrowCollectionLimit` (default 256) to indexed paths such as `items[100000].x`; such paths now fail with `InvalidPropertyException` instead of growing the collection. `AbstractNestablePropertyAccessor` no longer relies on `List.get` throwing `IndexOutOfBoundsException` for indexes beyond the limit or with auto-grow disabled; within the limit, raw/self-populating lists (`AutoPopulatingList`) still work (the exception message changes to "Cannot get element with index N from List of size M").

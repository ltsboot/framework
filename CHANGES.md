# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/.../servlet/resource/CachingResourceResolver.java, spring-webflux/.../reactive/resource/CachingResourceResolver.java | Cache key for resolved resources now includes the resource locations; new protected `computeKey(request/exchange, path, locations)` (`@since 5.3.39.1`), old two-argument overload deprecated and no longer called | CVE-2026-41841 |
| spring-webmvc/.../servlet/resource/EncodedResourceResolver.java, spring-webflux/.../reactive/resource/EncodedResourceResolver.java, and both CachingResourceResolver.java | Accept-Encoding is parsed once by a new package-private `parseAcceptEncoding(request/exchange)` and matched by exact token (previously substring match) in the encoded resolver and in the cache key | CVE-2026-22741 |

Behaviour changes (CVE-2026-41841): the resolved-resource cache key format changes (`resolvedResource:<locationsHash>:<path>`), so existing cache entries are not reused after upgrade. Subclasses that only override the deprecated `computeKey(request, path)` are no longer consulted by `resolveResourceInternal`; they must override the three-argument overload (same as upstream 6.2.19).

Behaviour changes (CVE-2026-22741): `EncodedResourceResolver` now selects an encoded variant only when the (lower-cased, q-value stripped) Accept-Encoding token equals a configured coding; headers such as `xgzip` no longer match `gzip`. Token order of the request now drives the preference order (as upstream 6.2.18), instead of the order of the configured contentCodings. Note: q=0 is still not honoured (same as upstream).

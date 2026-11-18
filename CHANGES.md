# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/.../servlet/resource/CachingResourceResolver.java, spring-webflux/.../reactive/resource/CachingResourceResolver.java | Cache key for resolved resources now includes the resource locations; new protected `computeKey(request/exchange, path, locations)` (`@since 5.3.39.1`), old two-argument overload deprecated and no longer called | CVE-2026-41841 |

Behaviour changes (CVE-2026-41841): the resolved-resource cache key format changes (`resolvedResource:<locationsHash>:<path>`), so existing cache entries are not reused after upgrade. Subclasses that only override the deprecated `computeKey(request, path)` are no longer consulted by `resolveResourceInternal`; they must override the three-argument overload (same as upstream 6.2.19).

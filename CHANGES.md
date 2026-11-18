# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/.../servlet/resource/AbstractVersionStrategy.java | `FileNameVersionPathStrategy.removeVersion` removes only the last occurrence of the version string | CVE-2026-41842 |
| spring-webflux/.../reactive/resource/AbstractFileNameVersionStrategy.java | `removeVersion` removes only the last occurrence of the version string | CVE-2026-41842 |
| spring-webmvc/.../servlet/resource/VersionResourceResolver.java, ResourceHandlerUtils.java (new, package-private) | Reject (return null) a version-stripped path that is empty or fails the handler's isInvalidPath/isInvalidEncodedPath checks, before calling the resolver chain | CVE-2026-41842 |
| spring-webflux/.../reactive/resource/VersionResourceResolver.java, ResourceHandlerUtils.java (new, package-private) | Same guard (returns Mono.empty()) | CVE-2026-41842 |
| (same change) | The post-removeVersion path guard also fixes the path traversal advisory GHSA-72pg-x5f8-j25j | CVE-2026-41843 |

Behaviour changes (CVE-2026-41842): file-name/content version strategies remove only the last "-<version>" occurrence; versioned requests whose version-stripped path is empty or invalid now resolve to not-found without reaching the resolver chain.

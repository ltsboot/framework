# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webflux/src/main/kotlin/org/springframework/web/reactive/function/server/RouterFunctionDsl.kt | `filter` passes the (possibly replaced) request to the next handler (`next.handle(it)`); test added in RouterFunctionDslTests.kt | CVE-2026-41847 |

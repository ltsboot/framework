# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webflux/src/main/java/org/springframework/web/reactive/function/server/RouterFunctions.java | RouterFunctionWebHandler answers CORS pre-flight requests with 403 instead of invoking the handler (Behaviour change: apps with no CorsWebFilter/CORS handling that relied on the handler for pre-flight now get 403) | CVE-2026-47892 |
| spring-webflux/src/test/java/org/springframework/web/reactive/function/server/RouterFunctionsTests.java | Regression tests for pre-flight handling | CVE-2026-47892 |

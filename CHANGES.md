# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/src/main/java/org/springframework/web/servlet/view/DefaultRequestToViewNameTranslator.java | `getViewName` rejects default view names starting with `redirect:` or `forward:` with a 400 `ResponseStatusException` | CVE-2026-41844 |
| spring-webflux/src/main/java/org/springframework/web/reactive/result/view/ViewResolutionResultHandler.java | Default view name derived from the request path is rejected with a 400 `ResponseStatusException` when it starts with `redirect:` | CVE-2026-41844 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/view/DefaultRequestToViewNameTranslatorTests.java | Regression tests for rejected `redirect:`/`forward:` prefixes | CVE-2026-41844 |
| spring-webflux/src/test/java/org/springframework/web/reactive/result/view/ViewResolutionResultHandlerTests.java | Regression test for rejected `redirect:` prefix | CVE-2026-41844 |

### Behaviour changes

- CVE-2026-41844: when no view name is specified, the default view name derived from the request path is no longer allowed to start with `redirect:` (MVC and WebFlux) or `forward:` (MVC only, including after a configured prefix is applied); such requests fail with HTTP 400 instead of triggering a redirect/forward (open redirect). Paths that merely contain the prefix after a directory segment are unchanged.

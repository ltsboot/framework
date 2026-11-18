# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-webmvc/.../servlet/view/script/ScriptTemplateView.java | `getResource` normalises the location, rejects invalid locations (`../`, WEB-INF/META-INF, URLs, encoded variants) and requires the resource to lie under the resource loader path (inline port of upstream 317a1f9909 and the URL-check widening of 38a35e0c4f, no shared helper) | CVE-2026-22737 |
| spring-webflux/.../reactive/result/view/script/ScriptTemplateView.java | Same as above | CVE-2026-22737 |
| ScriptTemplateViewResourceTests (webmvc, webflux, new) + webjars test resource | Regression tests for resource lookup (traversal, URL forms, META-INF/WebJar configuration); not disabled on JDK 15+ | CVE-2026-22737 |

### Behaviour changes

- CVE-2026-22737: `ScriptTemplateView` (MVC and WebFlux) no longer resolves script/template locations containing `../`
  (also encoded), `WEB-INF`/`META-INF`, or URL forms (any location containing `:` that is a URL or has a `classpath:`,
  `file:` or `url:` prefix, with or without a leading slash), nor resources that resolve outside the configured
  resource loader path. Leading/duplicate slashes and backslashes are normalised.
- WebJars: `scripts` configured as `/META-INF/resources/webjars/...` (the form suggested by the
  `ScriptTemplateConfigurer` javadoc) and `classpath:`/`file:` script or template locations now fail with
  `Script resource [...] not found` / `Template resource [...] not found`, identical to upstream 6.2.x. Do not rely on
  those forms; configure the resource loader path instead and use plain relative paths, e.g.
  `configurer.setResourceLoaderPath("classpath:/META-INF/resources/webjars/")` with
  `configurer.setScripts("mustache/mustache.js")` (covered by `ScriptTemplateViewResourceTests`).

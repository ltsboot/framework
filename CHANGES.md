# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-web/src/main/java/org/springframework/http/codec/ServerSentEvent.java | `Builder.id()`/`event()` reject values containing `\n` or `\r` (`IllegalArgumentException`) | CVE-2026-22735 |
| spring-web/src/main/java/org/springframework/http/codec/ServerSentEventHttpMessageWriter.java | String data and comments: `\n`, `\r` and `\r\n` all become a new `data:`/`:` line | CVE-2026-22735 |
| spring-webmvc/src/main/java/org/springframework/web/servlet/mvc/method/annotation/SseEmitter.java | `id()`/`name()` reject `\n`/`\r`; String data and comments escape `\n`, `\r`, `\r\n` into `data:`/`:` lines | CVE-2026-22735 |
| spring-web/src/test/java/org/springframework/http/codec/ServerSentEventTests.java | New regression tests (id/event with CR/LF) | CVE-2026-22735 |
| spring-web/src/test/java/org/springframework/http/codec/ServerSentEventHttpMessageWriterTests.java | Regression tests for CR/CRLF in data and comments | CVE-2026-22735 |
| spring-webmvc/src/test/java/org/springframework/web/servlet/mvc/method/annotation/SseEmitterTests.java | Regression tests for CR/LF in id/name/comment/data | CVE-2026-22735 |
| src/checkstyle/header.txt | Accept `20xx-present` for the original-authors line so copied upstream test headers stay verbatim (Apache 2.0 §4c) | CVE-2026-22735 |

### Behaviour changes (CVE-2026-22735)
- `ServerSentEvent.builder().id(..)`/`.event(..)` and `SseEmitter.event().id(..)`/`.name(..)` now throw `IllegalArgumentException` if the value contains `\n` or `\r` (upstream behaviour; no escaping).
- Multi-line String data and comments are split into one `data:`/`:` line per line break, treating `\r` and `\r\n` like `\n`. In `SseEmitter` (MVC), String data with line breaks was previously sent verbatim (no `data:` prefix) and is now prefixed per line, matching WebFlux.

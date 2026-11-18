# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-websocket/.../adapter/AbstractWebSocketSession.java | `idGenerator` is now `JdkIdGenerator` (SecureRandom-based UUIDs) instead of `AlternativeJdkIdGenerator` | CVE-2026-41838 |

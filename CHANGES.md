# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-web/src/main/java/org/springframework/web/server/session/InMemoryWebSessionStore.java | changeSessionId() and save() synchronised with a per-session lock; save() uses putIfAbsent so a stale id is not re-registered | CVE-2026-41839 |

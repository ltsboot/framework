# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-expression/src/main/java/org/springframework/expression/spel/ast/OpMultiply.java | Compute repeated-text size in `long` and reject negative/oversized results (int overflow bypassed MAX_REPEATED_TEXT_SIZE); return "" immediately for empty repeated text | CVE-2026-41849 |

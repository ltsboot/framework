# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-expression/.../spel/ast/OperatorMatches.java | Pattern cache is now a bounded `ConcurrentLruCache` (256 entries); added `MAX_PATTERN_CACHE_SIZE` and a `ConcurrentLruCache` constructor; the `ConcurrentMap` constructor is deprecated and its map ignored; regex length check runs before cache lookup | CVE-2026-41851 |
| spring-expression/.../spel/standard/InternalSpelExpressionParser.java | Uses a bounded `ConcurrentLruCache` for the shared pattern cache | CVE-2026-41851 |
| spring-expression/.../spel/EvaluationTests.java | Regression test: pattern cache stays bounded | CVE-2026-41851 |

Behaviour changes: CVE-2026-41851 - SpEL `matches` caches at most 256 compiled patterns per parser instance (LRU eviction); the `OperatorMatches(ConcurrentMap, ...)` constructor ignores the supplied map.

Release note (CVE-2026-41851): the deprecated `OperatorMatches(ConcurrentMap, ...)` constructor now ignores the passed map and uses an internal bounded LRU cache (256 patterns), as upstream 6.2.19; honouring a caller-supplied unbounded map would reintroduce the vulnerability. Operation tracking from the CVE-2026-41850 fix is NOT included (doc-mitigation).

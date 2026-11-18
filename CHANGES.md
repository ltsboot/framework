# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-core/src/main/java/org/springframework/util/AntPathMatcher.java | Wrap the input of regex-based segment matching in a `MaxAttemptsCharSequence` that throws `IllegalStateException` after 1,000,000 character accesses (ReDoS guard) | CVE-2026-41848 |

Behaviour changes (CVE-2026-41848): `AntPathMatcher` only changes behaviour for patterns containing a user-supplied regex in a URI template variable (`{name:regex}`) whose matching needs more than 1,000,000 `charAt` calls on a single match attempt; such calls now throw `IllegalStateException("Too many character access attempts encountered during pattern matching")` instead of running for an unbounded time. Ordinary Ant patterns (`*`, `?`, `**`, `{var}`) and normal-sized regexes are unaffected; callers that previously tolerated pathological (very slow) matches will now see the exception.

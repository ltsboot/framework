# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-jms/.../support/converter/MappingJackson2MessageConverter.java | Add opt-in `setTrustedPackages(String...)`; type ids outside the trusted packages (incl. array element types) are rejected with `MessageConversionException` before `ClassUtils.forName` | CVE-2026-41855 |
| spring-jms/.../support/converter/MappingJackson2MessageConverterTests.java | Regression tests for trusted/untrusted packages | CVE-2026-41855 |

### New configuration (additive public API)

- `MappingJackson2MessageConverter#setTrustedPackages(String...)` (CVE-2026-41855). Identical to upstream
  6.2.19 (ee4e79002b). **Opt-in:** if not called, behaviour is unchanged and any class named in the JMS type id
  property is still resolved. Applications consuming messages from untrusted brokers/producers MUST call it.
  Matching is exact on the package name (no sub-package wildcard); an empty list rejects every unmapped type id.
  Types registered via `setTypeIdMappings` are not subject to the check.

### Security notice — CVE-2026-41855 (mitigated, not closed by default)

Applications that consume JMS messages from untrusted or shared brokers/producers MUST call
`MappingJackson2MessageConverter#setTrustedPackages(...)` with the exact packages of their payload types
(no sub-package wildcards), or restrict types via `setTypeIdMappings`. Default behaviour is unchanged, as in upstream 6.2.19/7.0.x.

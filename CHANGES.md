# ltsboot changes

## 5.3.39.1 (unreleased)

All files changed relative to the base tag are listed here.

| File | Change | CVE/Issue |
|---|---|---|
| spring-websocket/src/main/java/org/springframework/web/socket/messaging/StompSubProtocolHandler.java | Track per-session state created on CONNECT/STOMP; reject any other client frame for a session without a successful CONNECT; remove the session when CONNECT is not sent | CVE-2025-41254 |
| spring-websocket/src/test/java/org/springframework/web/socket/messaging/StompSubProtocolHandlerTests.java | Regression tests for frames sent before (or after a failed) CONNECT | CVE-2025-41254 |
| spring-websocket/src/test/java/org/springframework/web/socket/config/annotation/WebSocketMessageBrokerConfigurationSupportTests.java, spring-websocket/src/test/java/org/springframework/web/socket/messaging/StompWebSocketIntegrationTests.java | Send CONNECT before SEND | CVE-2025-41254 |

### Behaviour changes

- CVE-2025-41254: `StompSubProtocolHandler` now answers a STOMP ERROR frame ("Unknown session") to any client frame other than CONNECT/STOMP received for a WebSocket session that has not completed CONNECT (or whose CONNECT was not sent to the channel, which also stops processing of the remaining frames in that WebSocket message). Clients that skip CONNECT (non-compliant with the STOMP protocol) will no longer work.

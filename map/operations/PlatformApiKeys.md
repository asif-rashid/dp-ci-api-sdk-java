<!-- Generated file — do not edit; regenerated with the SDK. -->

# PlatformApiKeys — operations

Accessor: `client.platformApiKeys()` · Async: `client.async().platformApiKeys()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/PlatformApiKeys.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncPlatformApiKeys.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### requestApiKey

- **Route**: `POST /apikey/request`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `ApiKeyRequestResponse requestApiKey(RequestApiKeyRequest request)`
  - builder: `RequestApiKeyRequest.builder().body(…).build()`
- **Result**: `ApiResult<ApiKeyRequestResponse, RequestApiKeyError> requestApiKeyAsResult(RequestApiKeyRequest request)`
- **Error**: `RequestApiKeyException` holding `RequestApiKeyError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 409, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `RequestApiKeyRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/RequestApiKeyRequest.kt` |
| `ApiKeyRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/ApiKeyRequest.kt` |
| `ApiKeyRequestResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ApiKeyRequestResponse.kt` |
| `RequestApiKeyError` | `src/main/kotlin/com/chemicalinsightsapi/errors/RequestApiKeyError.kt` |
| `RequestApiKeyException` | `src/main/kotlin/com/chemicalinsightsapi/errors/RequestApiKeyError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


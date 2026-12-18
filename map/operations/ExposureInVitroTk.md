<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureInVitroTk — operations

Accessor: `client.exposureInVitroTk()` · Async: `client.async().exposureInVitroTk()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureInVitroTk.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureInVitroTk.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchInVitroTkByCichemId

- **Route**: `POST /exposure/ivive/invitrotk/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<InVitroTkFullResponse> exposureBatchSearchInVitroTkByCichemId(ExposureBatchSearchInVitroTkByCichemIdRequest request)`
  - builder: `ExposureBatchSearchInVitroTkByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<InVitroTkFullResponse>, ExposureBatchSearchInVitroTkByCichemIdError> exposureBatchSearchInVitroTkByCichemIdAsResult(ExposureBatchSearchInVitroTkByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchInVitroTkByCichemIdException` holding `ExposureBatchSearchInVitroTkByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchInVitroTkByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchInVitroTkByCichemIdRequest.kt` |
| `InVitroTkBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkBatchRequest.kt` |
| `InVitroTkFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkFullResponse.kt` |
| `ExposureBatchSearchInVitroTkByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchInVitroTkByCichemIdError.kt` |
| `ExposureBatchSearchInVitroTkByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchInVitroTkByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListInVitroTk

- **Route**: `GET /exposure/ivive/invitrotk`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `InVitroTkListResponse exposureListInVitroTk(ExposureListInVitroTkRequest request)`
  - builder: `ExposureListInVitroTkRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<InVitroTkListResponse, ExposureListInVitroTkError> exposureListInVitroTkAsResult(ExposureListInVitroTkRequest request)`
- **Error**: `ExposureListInVitroTkException` holding `ExposureListInVitroTkError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListInVitroTkRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListInVitroTkRequest.kt` |
| `InVitroTkListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkListResponse.kt` |
| `ExposureListInVitroTkError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListInVitroTkError.kt` |
| `ExposureListInVitroTkException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListInVitroTkError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchInVitroTkByCichemId

- **Route**: `GET /exposure/ivive/invitrotk/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<InVitroTkFullResponse> exposureSearchInVitroTkByCichemId(ExposureSearchInVitroTkByCichemIdRequest request)`
  - builder: `ExposureSearchInVitroTkByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<InVitroTkFullResponse>, ExposureSearchInVitroTkByCichemIdError> exposureSearchInVitroTkByCichemIdAsResult(ExposureSearchInVitroTkByCichemIdRequest request)`
- **Error**: `ExposureSearchInVitroTkByCichemIdException` holding `ExposureSearchInVitroTkByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchInVitroTkByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchInVitroTkByCichemIdRequest.kt` |
| `InVitroTkFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkFullResponse.kt` |
| `ExposureSearchInVitroTkByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchInVitroTkByCichemIdError.kt` |
| `ExposureSearchInVitroTkByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchInVitroTkByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


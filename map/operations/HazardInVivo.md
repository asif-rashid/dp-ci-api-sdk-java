<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardInVivo — operations

Accessor: `client.hazardInVivo()` · Async: `client.async().hazardInVivo()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardInVivo.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardInVivo.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardBatchSearchInVivoSummaryByCichemId

- **Route**: `POST /hazard/in-vivo/summaries/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `InVivoSummaryLookupProjectionResponse hazardBatchSearchInVivoSummaryByCichemId(HazardBatchSearchInVivoSummaryByCichemIdRequest request)`
  - builder: `HazardBatchSearchInVivoSummaryByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<InVivoSummaryLookupProjectionResponse, HazardBatchSearchInVivoSummaryByCichemIdError> hazardBatchSearchInVivoSummaryByCichemIdAsResult(HazardBatchSearchInVivoSummaryByCichemIdRequest request)`
- **Error**: `HazardBatchSearchInVivoSummaryByCichemIdException` holding `HazardBatchSearchInVivoSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchInVivoSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchInVivoSummaryByCichemIdRequest.kt` |
| `InVivoSummaryProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/InVivoSummaryProjection.kt` |
| `InVivoSummaryBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/InVivoSummaryBatchByCichemIdRequest.kt` |
| `InVivoSummaryLookupProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/InVivoSummaryLookupProjectionResponse.kt` |
| `HazardBatchSearchInVivoSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchInVivoSummaryByCichemIdError.kt` |
| `HazardBatchSearchInVivoSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchInVivoSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListInVivoSummary

- **Route**: `GET /hazard/in-vivo/summaries`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `InVivoSummaryListResponse hazardListInVivoSummary(HazardListInVivoSummaryRequest request)`
  - builder: `HazardListInVivoSummaryRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<InVivoSummaryListResponse, HazardListInVivoSummaryError> hazardListInVivoSummaryAsResult(HazardListInVivoSummaryRequest request)`
- **Error**: `HazardListInVivoSummaryException` holding `HazardListInVivoSummaryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListInVivoSummaryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListInVivoSummaryRequest.kt` |
| `InVivoSummaryListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/InVivoSummaryListResponse.kt` |
| `HazardListInVivoSummaryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListInVivoSummaryError.kt` |
| `HazardListInVivoSummaryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListInVivoSummaryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchInVivoSummaryByCichemId

- **Route**: `GET /hazard/in-vivo/summaries/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `InVivoSummaryLookupProjectionResponse hazardSearchInVivoSummaryByCichemId(HazardSearchInVivoSummaryByCichemIdRequest request)`
  - builder: `HazardSearchInVivoSummaryByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<InVivoSummaryLookupProjectionResponse, HazardSearchInVivoSummaryByCichemIdError> hazardSearchInVivoSummaryByCichemIdAsResult(HazardSearchInVivoSummaryByCichemIdRequest request)`
- **Error**: `HazardSearchInVivoSummaryByCichemIdException` holding `HazardSearchInVivoSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchInVivoSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchInVivoSummaryByCichemIdRequest.kt` |
| `InVivoSummaryProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/InVivoSummaryProjection.kt` |
| `InVivoSummaryLookupProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/InVivoSummaryLookupProjectionResponse.kt` |
| `HazardSearchInVivoSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchInVivoSummaryByCichemIdError.kt` |
| `HazardSearchInVivoSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchInVivoSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


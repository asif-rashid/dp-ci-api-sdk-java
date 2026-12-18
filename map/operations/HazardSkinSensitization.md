<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardSkinSensitization — operations

Accessor: `client.hazardSkinSensitization()` · Async: `client.async().hazardSkinSensitization()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardSkinSensitization.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardSkinSensitization.kt` · 4 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardBatchSearchSkinSensitizationByCichemId

- **Route**: `POST /hazard/skin-sensitization/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `SkinSensitizationSummarySearchResponse hazardBatchSearchSkinSensitizationByCichemId(HazardBatchSearchSkinSensitizationByCichemIdRequest request)`
  - builder: `HazardBatchSearchSkinSensitizationByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<SkinSensitizationSummarySearchResponse, HazardBatchSearchSkinSensitizationByCichemIdError> hazardBatchSearchSkinSensitizationByCichemIdAsResult(HazardBatchSearchSkinSensitizationByCichemIdRequest request)`
- **Error**: `HazardBatchSearchSkinSensitizationByCichemIdException` holding `HazardBatchSearchSkinSensitizationByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchSkinSensitizationByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchSkinSensitizationByCichemIdRequest.kt` |
| `SkinSensitizationByCichemIdBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationByCichemIdBatchRequest.kt` |
| `SkinSensitizationSummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt` |
| `HazardBatchSearchSkinSensitizationByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchSkinSensitizationByCichemIdError.kt` |
| `HazardBatchSearchSkinSensitizationByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchSkinSensitizationByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListSkinSensitization

- **Route**: `GET /hazard/skin-sensitization`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `SkinSensitizationListResponse hazardListSkinSensitization(HazardListSkinSensitizationRequest request)`
  - builder: `HazardListSkinSensitizationRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<SkinSensitizationListResponse, HazardListSkinSensitizationError> hazardListSkinSensitizationAsResult(HazardListSkinSensitizationRequest request)`
- **Error**: `HazardListSkinSensitizationException` holding `HazardListSkinSensitizationError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListSkinSensitizationRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListSkinSensitizationRequest.kt` |
| `SkinSensitizationListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationListResponse.kt` |
| `HazardListSkinSensitizationError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListSkinSensitizationError.kt` |
| `HazardListSkinSensitizationException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListSkinSensitizationError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchSkinSensitization

- **Route**: `GET /hazard/skin-sensitization/search`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `SkinSensitizationSummarySearchResponse hazardSearchSkinSensitization(HazardSearchSkinSensitizationRequest request)`
  - builder: `HazardSearchSkinSensitizationRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<SkinSensitizationSummarySearchResponse, HazardSearchSkinSensitizationError> hazardSearchSkinSensitizationAsResult(HazardSearchSkinSensitizationRequest request)`
- **Error**: `HazardSearchSkinSensitizationException` holding `HazardSearchSkinSensitizationError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchSkinSensitizationRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchSkinSensitizationRequest.kt` |
| `SkinSensitizationSummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt` |
| `HazardSearchSkinSensitizationError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationError.kt` |
| `HazardSearchSkinSensitizationException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchSkinSensitizationByCichemId

- **Route**: `GET /hazard/skin-sensitization/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `SkinSensitizationSummarySearchResponse hazardSearchSkinSensitizationByCichemId(HazardSearchSkinSensitizationByCichemIdRequest request)`
  - builder: `HazardSearchSkinSensitizationByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<SkinSensitizationSummarySearchResponse, HazardSearchSkinSensitizationByCichemIdError> hazardSearchSkinSensitizationByCichemIdAsResult(HazardSearchSkinSensitizationByCichemIdRequest request)`
- **Error**: `HazardSearchSkinSensitizationByCichemIdException` holding `HazardSearchSkinSensitizationByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchSkinSensitizationByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchSkinSensitizationByCichemIdRequest.kt` |
| `SkinSensitizationSummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt` |
| `HazardSearchSkinSensitizationByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationByCichemIdError.kt` |
| `HazardSearchSkinSensitizationByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


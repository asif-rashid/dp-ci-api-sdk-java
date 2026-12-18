<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardToxCast — operations

Accessor: `client.hazardToxCast()` · Async: `client.async().hazardToxCast()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardToxCast.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardToxCast.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardBatchSearchToxcastArPathwayModelByCichemId

- **Route**: `POST /hazard/models/toxcast/ar/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ToxcastArPathwayModelProjectionResponse> hazardBatchSearchToxcastArPathwayModelByCichemId(HazardBatchSearchToxcastArPathwayModelByCichemIdRequest request)`
  - builder: `HazardBatchSearchToxcastArPathwayModelByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<ToxcastArPathwayModelProjectionResponse>, HazardBatchSearchToxcastArPathwayModelByCichemIdError> hazardBatchSearchToxcastArPathwayModelByCichemIdAsResult(HazardBatchSearchToxcastArPathwayModelByCichemIdRequest request)`
- **Error**: `HazardBatchSearchToxcastArPathwayModelByCichemIdException` holding `HazardBatchSearchToxcastArPathwayModelByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchToxcastArPathwayModelByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchToxcastArPathwayModelByCichemIdRequest.kt` |
| `ToxcastArPathwayModelProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/ToxcastArPathwayModelProjection.kt` |
| `ToxcastArPathwayModelBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/ToxcastArPathwayModelBatchRequest.kt` |
| `ToxcastArPathwayModelProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastArPathwayModelProjectionResponse.kt` |
| `HazardBatchSearchToxcastArPathwayModelByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastArPathwayModelByCichemIdError.kt` |
| `HazardBatchSearchToxcastArPathwayModelByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastArPathwayModelByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardBatchSearchToxcastErPathwayModelByCichemId

- **Route**: `POST /hazard/models/toxcast/er/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ToxcastErPathwayModelProjectionResponse> hazardBatchSearchToxcastErPathwayModelByCichemId(HazardBatchSearchToxcastErPathwayModelByCichemIdRequest request)`
  - builder: `HazardBatchSearchToxcastErPathwayModelByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<ToxcastErPathwayModelProjectionResponse>, HazardBatchSearchToxcastErPathwayModelByCichemIdError> hazardBatchSearchToxcastErPathwayModelByCichemIdAsResult(HazardBatchSearchToxcastErPathwayModelByCichemIdRequest request)`
- **Error**: `HazardBatchSearchToxcastErPathwayModelByCichemIdException` holding `HazardBatchSearchToxcastErPathwayModelByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchToxcastErPathwayModelByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchToxcastErPathwayModelByCichemIdRequest.kt` |
| `ToxcastErPathwayModelProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/ToxcastErPathwayModelProjection.kt` |
| `ToxcastErPathwayModelBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/ToxcastErPathwayModelBatchRequest.kt` |
| `ToxcastErPathwayModelProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastErPathwayModelProjectionResponse.kt` |
| `HazardBatchSearchToxcastErPathwayModelByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastErPathwayModelByCichemIdError.kt` |
| `HazardBatchSearchToxcastErPathwayModelByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastErPathwayModelByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListToxcastArPathwayModel

- **Route**: `GET /hazard/models/toxcast/ar`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ToxcastArPathwayModelListResponse hazardListToxcastArPathwayModel(HazardListToxcastArPathwayModelRequest request)`
  - builder: `HazardListToxcastArPathwayModelRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ToxcastArPathwayModelListResponse, HazardListToxcastArPathwayModelError> hazardListToxcastArPathwayModelAsResult(HazardListToxcastArPathwayModelRequest request)`
- **Error**: `HazardListToxcastArPathwayModelException` holding `HazardListToxcastArPathwayModelError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListToxcastArPathwayModelRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListToxcastArPathwayModelRequest.kt` |
| `ToxcastArPathwayModelListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ToxcastArPathwayModelListResponse.kt` |
| `HazardListToxcastArPathwayModelError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastArPathwayModelError.kt` |
| `HazardListToxcastArPathwayModelException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastArPathwayModelError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListToxcastErPathwayModel

- **Route**: `GET /hazard/models/toxcast/er`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ToxcastErPathwayModelListResponse hazardListToxcastErPathwayModel(HazardListToxcastErPathwayModelRequest request)`
  - builder: `HazardListToxcastErPathwayModelRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ToxcastErPathwayModelListResponse, HazardListToxcastErPathwayModelError> hazardListToxcastErPathwayModelAsResult(HazardListToxcastErPathwayModelRequest request)`
- **Error**: `HazardListToxcastErPathwayModelException` holding `HazardListToxcastErPathwayModelError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListToxcastErPathwayModelRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListToxcastErPathwayModelRequest.kt` |
| `ToxcastErPathwayModelListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ToxcastErPathwayModelListResponse.kt` |
| `HazardListToxcastErPathwayModelError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastErPathwayModelError.kt` |
| `HazardListToxcastErPathwayModelException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastErPathwayModelError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchToxcastArPathwayModelByCichemId

- **Route**: `GET /hazard/models/toxcast/ar/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ToxcastArPathwayModelProjectionResponse> hazardSearchToxcastArPathwayModelByCichemId(HazardSearchToxcastArPathwayModelByCichemIdRequest request)`
  - builder: `HazardSearchToxcastArPathwayModelByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<ToxcastArPathwayModelProjectionResponse>, HazardSearchToxcastArPathwayModelByCichemIdError> hazardSearchToxcastArPathwayModelByCichemIdAsResult(HazardSearchToxcastArPathwayModelByCichemIdRequest request)`
- **Error**: `HazardSearchToxcastArPathwayModelByCichemIdException` holding `HazardSearchToxcastArPathwayModelByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchToxcastArPathwayModelByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchToxcastArPathwayModelByCichemIdRequest.kt` |
| `ToxcastArPathwayModelProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/ToxcastArPathwayModelProjection.kt` |
| `ToxcastArPathwayModelProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastArPathwayModelProjectionResponse.kt` |
| `HazardSearchToxcastArPathwayModelByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastArPathwayModelByCichemIdError.kt` |
| `HazardSearchToxcastArPathwayModelByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastArPathwayModelByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchToxcastErPathwayModelByCichemId

- **Route**: `GET /hazard/models/toxcast/er/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ToxcastErPathwayModelProjectionResponse> hazardSearchToxcastErPathwayModelByCichemId(HazardSearchToxcastErPathwayModelByCichemIdRequest request)`
  - builder: `HazardSearchToxcastErPathwayModelByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<ToxcastErPathwayModelProjectionResponse>, HazardSearchToxcastErPathwayModelByCichemIdError> hazardSearchToxcastErPathwayModelByCichemIdAsResult(HazardSearchToxcastErPathwayModelByCichemIdRequest request)`
- **Error**: `HazardSearchToxcastErPathwayModelByCichemIdException` holding `HazardSearchToxcastErPathwayModelByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchToxcastErPathwayModelByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchToxcastErPathwayModelByCichemIdRequest.kt` |
| `ToxcastErPathwayModelProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/ToxcastErPathwayModelProjection.kt` |
| `ToxcastErPathwayModelProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastErPathwayModelProjectionResponse.kt` |
| `HazardSearchToxcastErPathwayModelByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastErPathwayModelByCichemIdError.kt` |
| `HazardSearchToxcastErPathwayModelByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastErPathwayModelByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


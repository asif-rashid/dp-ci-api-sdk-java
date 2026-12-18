<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardOpera — operations

Accessor: `client.hazardOpera()` · Async: `client.async().hazardOpera()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardOpera.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardOpera.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardBatchSearchOperaCatmosEndpointByCichemId

- **Route**: `POST /hazard/models/catmos/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<OperaCatmosEndpointProjectionResponse> hazardBatchSearchOperaCatmosEndpointByCichemId(HazardBatchSearchOperaCatmosEndpointByCichemIdRequest request)`
  - builder: `HazardBatchSearchOperaCatmosEndpointByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<OperaCatmosEndpointProjectionResponse>, HazardBatchSearchOperaCatmosEndpointByCichemIdError> hazardBatchSearchOperaCatmosEndpointByCichemIdAsResult(HazardBatchSearchOperaCatmosEndpointByCichemIdRequest request)`
- **Error**: `HazardBatchSearchOperaCatmosEndpointByCichemIdException` holding `HazardBatchSearchOperaCatmosEndpointByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchOperaCatmosEndpointByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchOperaCatmosEndpointByCichemIdRequest.kt` |
| `OperaCatmosEndpointProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/OperaCatmosEndpointProjection.kt` |
| `OperaCatmosEndpointBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/OperaCatmosEndpointBatchRequest.kt` |
| `OperaCatmosEndpointProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCatmosEndpointProjectionResponse.kt` |
| `HazardBatchSearchOperaCatmosEndpointByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCatmosEndpointByCichemIdError.kt` |
| `HazardBatchSearchOperaCatmosEndpointByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCatmosEndpointByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardBatchSearchOperaCerappComparaEndpointByCichemId

- **Route**: `POST /hazard/models/compara/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<OperaCerappComparaEndpointProjectionResponse> hazardBatchSearchOperaCerappComparaEndpointByCichemId(HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest request)`
  - builder: `HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<OperaCerappComparaEndpointProjectionResponse>, HazardBatchSearchOperaCerappComparaEndpointByCichemIdError> hazardBatchSearchOperaCerappComparaEndpointByCichemIdAsResult(HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest request)`
- **Error**: `HazardBatchSearchOperaCerappComparaEndpointByCichemIdException` holding `HazardBatchSearchOperaCerappComparaEndpointByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest.kt` |
| `OperaCerappComparaEndpointProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/OperaCerappComparaEndpointProjection.kt` |
| `OperaCerappComparaEndpointBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/OperaCerappComparaEndpointBatchRequest.kt` |
| `OperaCerappComparaEndpointProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCerappComparaEndpointProjectionResponse.kt` |
| `HazardBatchSearchOperaCerappComparaEndpointByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.kt` |
| `HazardBatchSearchOperaCerappComparaEndpointByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListOperaCatmosEndpoint

- **Route**: `GET /hazard/models/catmos`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `OperaCatmosEndpointListResponse hazardListOperaCatmosEndpoint(HazardListOperaCatmosEndpointRequest request)`
  - builder: `HazardListOperaCatmosEndpointRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<OperaCatmosEndpointListResponse, HazardListOperaCatmosEndpointError> hazardListOperaCatmosEndpointAsResult(HazardListOperaCatmosEndpointRequest request)`
- **Error**: `HazardListOperaCatmosEndpointException` holding `HazardListOperaCatmosEndpointError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListOperaCatmosEndpointRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListOperaCatmosEndpointRequest.kt` |
| `OperaCatmosEndpointListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/OperaCatmosEndpointListResponse.kt` |
| `HazardListOperaCatmosEndpointError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCatmosEndpointError.kt` |
| `HazardListOperaCatmosEndpointException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCatmosEndpointError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListOperaCerappComparaEndpoint

- **Route**: `GET /hazard/models/compara`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `OperaCerappComparaEndpointListResponse hazardListOperaCerappComparaEndpoint(HazardListOperaCerappComparaEndpointRequest request)`
  - builder: `HazardListOperaCerappComparaEndpointRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<OperaCerappComparaEndpointListResponse, HazardListOperaCerappComparaEndpointError> hazardListOperaCerappComparaEndpointAsResult(HazardListOperaCerappComparaEndpointRequest request)`
- **Error**: `HazardListOperaCerappComparaEndpointException` holding `HazardListOperaCerappComparaEndpointError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListOperaCerappComparaEndpointRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListOperaCerappComparaEndpointRequest.kt` |
| `OperaCerappComparaEndpointListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/OperaCerappComparaEndpointListResponse.kt` |
| `HazardListOperaCerappComparaEndpointError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCerappComparaEndpointError.kt` |
| `HazardListOperaCerappComparaEndpointException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCerappComparaEndpointError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchOperaCatmosEndpointByCichemId

- **Route**: `GET /hazard/models/catmos/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<OperaCatmosEndpointProjectionResponse> hazardSearchOperaCatmosEndpointByCichemId(HazardSearchOperaCatmosEndpointByCichemIdRequest request)`
  - builder: `HazardSearchOperaCatmosEndpointByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<OperaCatmosEndpointProjectionResponse>, HazardSearchOperaCatmosEndpointByCichemIdError> hazardSearchOperaCatmosEndpointByCichemIdAsResult(HazardSearchOperaCatmosEndpointByCichemIdRequest request)`
- **Error**: `HazardSearchOperaCatmosEndpointByCichemIdException` holding `HazardSearchOperaCatmosEndpointByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchOperaCatmosEndpointByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchOperaCatmosEndpointByCichemIdRequest.kt` |
| `OperaCatmosEndpointProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/OperaCatmosEndpointProjection.kt` |
| `OperaCatmosEndpointProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCatmosEndpointProjectionResponse.kt` |
| `HazardSearchOperaCatmosEndpointByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCatmosEndpointByCichemIdError.kt` |
| `HazardSearchOperaCatmosEndpointByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCatmosEndpointByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchOperaCerappComparaEndpointByCichemId

- **Route**: `GET /hazard/models/compara/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<OperaCerappComparaEndpointProjectionResponse> hazardSearchOperaCerappComparaEndpointByCichemId(HazardSearchOperaCerappComparaEndpointByCichemIdRequest request)`
  - builder: `HazardSearchOperaCerappComparaEndpointByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<OperaCerappComparaEndpointProjectionResponse>, HazardSearchOperaCerappComparaEndpointByCichemIdError> hazardSearchOperaCerappComparaEndpointByCichemIdAsResult(HazardSearchOperaCerappComparaEndpointByCichemIdRequest request)`
- **Error**: `HazardSearchOperaCerappComparaEndpointByCichemIdException` holding `HazardSearchOperaCerappComparaEndpointByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchOperaCerappComparaEndpointByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchOperaCerappComparaEndpointByCichemIdRequest.kt` |
| `OperaCerappComparaEndpointProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/OperaCerappComparaEndpointProjection.kt` |
| `OperaCerappComparaEndpointProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCerappComparaEndpointProjectionResponse.kt` |
| `HazardSearchOperaCerappComparaEndpointByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCerappComparaEndpointByCichemIdError.kt` |
| `HazardSearchOperaCerappComparaEndpointByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCerappComparaEndpointByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


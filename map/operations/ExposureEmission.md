<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureEmission — operations

Accessor: `client.exposureEmission()` · Async: `client.async().exposureEmission()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureEmission.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureEmission.kt` · 9 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchEmissionByCichemId

- **Route**: `POST /exposure/emission/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<EmissionProjectionResponse> exposureBatchSearchEmissionByCichemId(ExposureBatchSearchEmissionByCichemIdRequest request)`
  - builder: `ExposureBatchSearchEmissionByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<EmissionProjectionResponse>, ExposureBatchSearchEmissionByCichemIdError> exposureBatchSearchEmissionByCichemIdAsResult(ExposureBatchSearchEmissionByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchEmissionByCichemIdException` holding `ExposureBatchSearchEmissionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchEmissionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchEmissionByCichemIdRequest.kt` |
| `EmissionProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/EmissionProjection.kt` |
| `EmissionCichemIdBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/EmissionCichemIdBatchRequest.kt` |
| `EmissionProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt` |
| `ExposureBatchSearchEmissionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchEmissionByCichemIdError.kt` |
| `ExposureBatchSearchEmissionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchEmissionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchPredictedEmissionByCichemId

- **Route**: `POST /exposure/emission/predicted/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<PredictedEmissionProjectionResponse> exposureBatchSearchPredictedEmissionByCichemId(ExposureBatchSearchPredictedEmissionByCichemIdRequest request)`
  - builder: `ExposureBatchSearchPredictedEmissionByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<PredictedEmissionProjectionResponse>, ExposureBatchSearchPredictedEmissionByCichemIdError> exposureBatchSearchPredictedEmissionByCichemIdAsResult(ExposureBatchSearchPredictedEmissionByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchPredictedEmissionByCichemIdException` holding `ExposureBatchSearchPredictedEmissionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchPredictedEmissionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchPredictedEmissionByCichemIdRequest.kt` |
| `EmissionProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/EmissionProjection.kt` |
| `EmissionCichemIdBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/EmissionCichemIdBatchRequest.kt` |
| `PredictedEmissionProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/PredictedEmissionProjectionResponse.kt` |
| `ExposureBatchSearchPredictedEmissionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedEmissionByCichemIdError.kt` |
| `ExposureBatchSearchPredictedEmissionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedEmissionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchProductionUseByCichemId

- **Route**: `POST /exposure/emission/production-use/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ProductionUseProjectionResponse> exposureBatchSearchProductionUseByCichemId(ExposureBatchSearchProductionUseByCichemIdRequest request)`
  - builder: `ExposureBatchSearchProductionUseByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<ProductionUseProjectionResponse>, ExposureBatchSearchProductionUseByCichemIdError> exposureBatchSearchProductionUseByCichemIdAsResult(ExposureBatchSearchProductionUseByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchProductionUseByCichemIdException` holding `ExposureBatchSearchProductionUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchProductionUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchProductionUseByCichemIdRequest.kt` |
| `ProductionUseProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/ProductionUseProjection.kt` |
| `EmissionCichemIdBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/EmissionCichemIdBatchRequest.kt` |
| `ProductionUseProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/ProductionUseProjectionResponse.kt` |
| `ExposureBatchSearchProductionUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductionUseByCichemIdError.kt` |
| `ExposureBatchSearchProductionUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductionUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListEmission

- **Route**: `GET /exposure/emission`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `EmissionListResponse exposureListEmission(ExposureListEmissionRequest request)`
  - builder: `ExposureListEmissionRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<EmissionListResponse, ExposureListEmissionError> exposureListEmissionAsResult(ExposureListEmissionRequest request)`
- **Error**: `ExposureListEmissionException` holding `ExposureListEmissionError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListEmissionRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListEmissionRequest.kt` |
| `EmissionListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/EmissionListResponse.kt` |
| `ExposureListEmissionError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListEmissionError.kt` |
| `ExposureListEmissionException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListEmissionError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListPredictedEmission

- **Route**: `GET /exposure/emission/predicted`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `PredictedEmissionListResponse exposureListPredictedEmission(ExposureListPredictedEmissionRequest request)`
  - builder: `ExposureListPredictedEmissionRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<PredictedEmissionListResponse, ExposureListPredictedEmissionError> exposureListPredictedEmissionAsResult(ExposureListPredictedEmissionRequest request)`
- **Error**: `ExposureListPredictedEmissionException` holding `ExposureListPredictedEmissionError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListPredictedEmissionRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListPredictedEmissionRequest.kt` |
| `PredictedEmissionListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/PredictedEmissionListResponse.kt` |
| `ExposureListPredictedEmissionError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedEmissionError.kt` |
| `ExposureListPredictedEmissionException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedEmissionError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListProductionUse

- **Route**: `GET /exposure/emission/production-use`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ProductionUseListResponse exposureListProductionUse(ExposureListProductionUseRequest request)`
  - builder: `ExposureListProductionUseRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ProductionUseListResponse, ExposureListProductionUseError> exposureListProductionUseAsResult(ExposureListProductionUseRequest request)`
- **Error**: `ExposureListProductionUseException` holding `ExposureListProductionUseError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListProductionUseRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListProductionUseRequest.kt` |
| `ProductionUseListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ProductionUseListResponse.kt` |
| `ExposureListProductionUseError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductionUseError.kt` |
| `ExposureListProductionUseException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductionUseError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchEmissionByCichemId

- **Route**: `GET /exposure/emission/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<EmissionProjectionResponse> exposureSearchEmissionByCichemId(ExposureSearchEmissionByCichemIdRequest request)`
  - builder: `ExposureSearchEmissionByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<EmissionProjectionResponse>, ExposureSearchEmissionByCichemIdError> exposureSearchEmissionByCichemIdAsResult(ExposureSearchEmissionByCichemIdRequest request)`
- **Error**: `ExposureSearchEmissionByCichemIdException` holding `ExposureSearchEmissionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchEmissionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchEmissionByCichemIdRequest.kt` |
| `EmissionProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/EmissionProjection.kt` |
| `EmissionProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt` |
| `ExposureSearchEmissionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchEmissionByCichemIdError.kt` |
| `ExposureSearchEmissionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchEmissionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchPredictedEmissionByCichemId

- **Route**: `GET /exposure/emission/predicted/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<EmissionProjectionResponse> exposureSearchPredictedEmissionByCichemId(ExposureSearchPredictedEmissionByCichemIdRequest request)`
  - builder: `ExposureSearchPredictedEmissionByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<EmissionProjectionResponse>, ExposureSearchPredictedEmissionByCichemIdError> exposureSearchPredictedEmissionByCichemIdAsResult(ExposureSearchPredictedEmissionByCichemIdRequest request)`
- **Error**: `ExposureSearchPredictedEmissionByCichemIdException` holding `ExposureSearchPredictedEmissionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchPredictedEmissionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchPredictedEmissionByCichemIdRequest.kt` |
| `EmissionProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/EmissionProjection.kt` |
| `EmissionProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt` |
| `ExposureSearchPredictedEmissionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedEmissionByCichemIdError.kt` |
| `ExposureSearchPredictedEmissionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedEmissionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchProductionUseByCichemId

- **Route**: `GET /exposure/emission/production-use/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ProductionUseProjectionResponse> exposureSearchProductionUseByCichemId(ExposureSearchProductionUseByCichemIdRequest request)`
  - builder: `ExposureSearchProductionUseByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<ProductionUseProjectionResponse>, ExposureSearchProductionUseByCichemIdError> exposureSearchProductionUseByCichemIdAsResult(ExposureSearchProductionUseByCichemIdRequest request)`
- **Error**: `ExposureSearchProductionUseByCichemIdException` holding `ExposureSearchProductionUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchProductionUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchProductionUseByCichemIdRequest.kt` |
| `ProductionUseProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/ProductionUseProjection.kt` |
| `ProductionUseProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/ProductionUseProjectionResponse.kt` |
| `ExposureSearchProductionUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductionUseByCichemIdError.kt` |
| `ExposureSearchProductionUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductionUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


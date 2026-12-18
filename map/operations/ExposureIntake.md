<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureIntake — operations

Accessor: `client.exposureIntake()` · Async: `client.async().exposureIntake()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureIntake.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureIntake.kt` · 11 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchIntakeInferenceByCichemId

- **Route**: `POST /exposure/intake/inferences/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IntakeInferenceFullResponse> exposureBatchSearchIntakeInferenceByCichemId(ExposureBatchSearchIntakeInferenceByCichemIdRequest request)`
  - builder: `ExposureBatchSearchIntakeInferenceByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<IntakeInferenceFullResponse>, ExposureBatchSearchIntakeInferenceByCichemIdError> exposureBatchSearchIntakeInferenceByCichemIdAsResult(ExposureBatchSearchIntakeInferenceByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchIntakeInferenceByCichemIdException` holding `ExposureBatchSearchIntakeInferenceByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchIntakeInferenceByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIntakeInferenceByCichemIdRequest.kt` |
| `IntakeInferenceBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceBatchRequest.kt` |
| `IntakeInferenceFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceFullResponse.kt` |
| `ExposureBatchSearchIntakeInferenceByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakeInferenceByCichemIdError.kt` |
| `ExposureBatchSearchIntakeInferenceByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakeInferenceByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchIntakePathwayByCichemId

- **Route**: `POST /exposure/intake/pathways/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `IntakePathwayFullSearchResponse exposureBatchSearchIntakePathwayByCichemId(ExposureBatchSearchIntakePathwayByCichemIdRequest request)`
  - builder: `ExposureBatchSearchIntakePathwayByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<IntakePathwayFullSearchResponse, ExposureBatchSearchIntakePathwayByCichemIdError> exposureBatchSearchIntakePathwayByCichemIdAsResult(ExposureBatchSearchIntakePathwayByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchIntakePathwayByCichemIdException` holding `ExposureBatchSearchIntakePathwayByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchIntakePathwayByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIntakePathwayByCichemIdRequest.kt` |
| `IntakePathwayBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayBatchRequest.kt` |
| `IntakePathwayFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayFullSearchResponse.kt` |
| `ExposureBatchSearchIntakePathwayByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePathwayByCichemIdError.kt` |
| `ExposureBatchSearchIntakePathwayByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePathwayByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchIntakePredictionByCichemId

- **Route**: `POST /exposure/intake/predictions/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IntakePredictionLookupProjectionResponse> exposureBatchSearchIntakePredictionByCichemId(ExposureBatchSearchIntakePredictionByCichemIdRequest request)`
  - builder: `ExposureBatchSearchIntakePredictionByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<IntakePredictionLookupProjectionResponse>, ExposureBatchSearchIntakePredictionByCichemIdError> exposureBatchSearchIntakePredictionByCichemIdAsResult(ExposureBatchSearchIntakePredictionByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchIntakePredictionByCichemIdException` holding `ExposureBatchSearchIntakePredictionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchIntakePredictionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIntakePredictionByCichemIdRequest.kt` |
| `IntakePredictionLookupProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/IntakePredictionLookupProjection.kt` |
| `IntakePredictionBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakePredictionBatchRequest.kt` |
| `IntakePredictionLookupProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/IntakePredictionLookupProjectionResponse.kt` |
| `ExposureBatchSearchIntakePredictionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePredictionByCichemIdError.kt` |
| `ExposureBatchSearchIntakePredictionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePredictionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListIntakeInference

- **Route**: `GET /exposure/intake/inferences`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `IntakeInferenceListResponse exposureListIntakeInference(ExposureListIntakeInferenceRequest request)`
  - builder: `ExposureListIntakeInferenceRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<IntakeInferenceListResponse, ExposureListIntakeInferenceError> exposureListIntakeInferenceAsResult(ExposureListIntakeInferenceRequest request)`
- **Error**: `ExposureListIntakeInferenceException` holding `ExposureListIntakeInferenceError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListIntakeInferenceRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIntakeInferenceRequest.kt` |
| `IntakeInferenceListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceListResponse.kt` |
| `ExposureListIntakeInferenceError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeInferenceError.kt` |
| `ExposureListIntakeInferenceException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeInferenceError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListIntakePathway

- **Route**: `GET /exposure/intake/pathways`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `IntakePathwayListResponse exposureListIntakePathway(ExposureListIntakePathwayRequest request)`
  - builder: `ExposureListIntakePathwayRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<IntakePathwayListResponse, ExposureListIntakePathwayError> exposureListIntakePathwayAsResult(ExposureListIntakePathwayRequest request)`
- **Error**: `ExposureListIntakePathwayException` holding `ExposureListIntakePathwayError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListIntakePathwayRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIntakePathwayRequest.kt` |
| `IntakePathwayListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayListResponse.kt` |
| `ExposureListIntakePathwayError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePathwayError.kt` |
| `ExposureListIntakePathwayException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePathwayError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListIntakePrediction

- **Route**: `GET /exposure/intake/predictions`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ExposureIntakePredictionsResponse exposureListIntakePrediction(ExposureListIntakePredictionRequest request)`
  - builder: `ExposureListIntakePredictionRequest.builder().build()`
  - optional: `.projection(…)` · `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ExposureIntakePredictionsResponse, ExposureListIntakePredictionError> exposureListIntakePredictionAsResult(ExposureListIntakePredictionRequest request)`
- **Error**: `ExposureListIntakePredictionException` holding `ExposureListIntakePredictionError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListIntakePredictionRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIntakePredictionRequest.kt` |
| `IntakePredictionListProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/IntakePredictionListProjection.kt` |
| `ExposureIntakePredictionsResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/anyof/ExposureIntakePredictionsResponse.kt` |
| `ExposureListIntakePredictionError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePredictionError.kt` |
| `ExposureListIntakePredictionException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePredictionError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListIntakeSummary

- **Route**: `GET /exposure/intake/summary`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `IntakeSummaryListResponse exposureListIntakeSummary(ExposureListIntakeSummaryRequest request)`
  - builder: `ExposureListIntakeSummaryRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<IntakeSummaryListResponse, ExposureListIntakeSummaryError> exposureListIntakeSummaryAsResult(ExposureListIntakeSummaryRequest request)`
- **Error**: `ExposureListIntakeSummaryException` holding `ExposureListIntakeSummaryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListIntakeSummaryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIntakeSummaryRequest.kt` |
| `IntakeSummaryListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakeSummaryListResponse.kt` |
| `ExposureListIntakeSummaryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeSummaryError.kt` |
| `ExposureListIntakeSummaryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeSummaryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchIntakeInferenceByCichemId

- **Route**: `GET /exposure/intake/inferences/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IntakeInferenceFullResponse> exposureSearchIntakeInferenceByCichemId(ExposureSearchIntakeInferenceByCichemIdRequest request)`
  - builder: `ExposureSearchIntakeInferenceByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<IntakeInferenceFullResponse>, ExposureSearchIntakeInferenceByCichemIdError> exposureSearchIntakeInferenceByCichemIdAsResult(ExposureSearchIntakeInferenceByCichemIdRequest request)`
- **Error**: `ExposureSearchIntakeInferenceByCichemIdException` holding `ExposureSearchIntakeInferenceByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchIntakeInferenceByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIntakeInferenceByCichemIdRequest.kt` |
| `IntakeInferenceFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceFullResponse.kt` |
| `ExposureSearchIntakeInferenceByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeInferenceByCichemIdError.kt` |
| `ExposureSearchIntakeInferenceByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeInferenceByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchIntakePathwayByCichemId

- **Route**: `GET /exposure/intake/pathways/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `IntakePathwayFullSearchResponse exposureSearchIntakePathwayByCichemId(ExposureSearchIntakePathwayByCichemIdRequest request)`
  - builder: `ExposureSearchIntakePathwayByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<IntakePathwayFullSearchResponse, ExposureSearchIntakePathwayByCichemIdError> exposureSearchIntakePathwayByCichemIdAsResult(ExposureSearchIntakePathwayByCichemIdRequest request)`
- **Error**: `ExposureSearchIntakePathwayByCichemIdException` holding `ExposureSearchIntakePathwayByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchIntakePathwayByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIntakePathwayByCichemIdRequest.kt` |
| `IntakePathwayFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayFullSearchResponse.kt` |
| `ExposureSearchIntakePathwayByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePathwayByCichemIdError.kt` |
| `ExposureSearchIntakePathwayByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePathwayByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchIntakePredictionByCichemId

- **Route**: `GET /exposure/intake/predictions/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IntakePredictionLookupProjectionResponse> exposureSearchIntakePredictionByCichemId(ExposureSearchIntakePredictionByCichemIdRequest request)`
  - builder: `ExposureSearchIntakePredictionByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<IntakePredictionLookupProjectionResponse>, ExposureSearchIntakePredictionByCichemIdError> exposureSearchIntakePredictionByCichemIdAsResult(ExposureSearchIntakePredictionByCichemIdRequest request)`
- **Error**: `ExposureSearchIntakePredictionByCichemIdException` holding `ExposureSearchIntakePredictionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchIntakePredictionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIntakePredictionByCichemIdRequest.kt` |
| `IntakePredictionLookupProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/IntakePredictionLookupProjection.kt` |
| `IntakePredictionLookupProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/IntakePredictionLookupProjectionResponse.kt` |
| `ExposureSearchIntakePredictionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePredictionByCichemIdError.kt` |
| `ExposureSearchIntakePredictionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePredictionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchIntakeSummaryByCichemId

- **Route**: `GET /exposure/intake/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IntakeSummaryResponse> exposureSearchIntakeSummaryByCichemId(ExposureSearchIntakeSummaryByCichemIdRequest request)`
  - builder: `ExposureSearchIntakeSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<IntakeSummaryResponse>, ExposureSearchIntakeSummaryByCichemIdError> exposureSearchIntakeSummaryByCichemIdAsResult(ExposureSearchIntakeSummaryByCichemIdRequest request)`
- **Error**: `ExposureSearchIntakeSummaryByCichemIdException` holding `ExposureSearchIntakeSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchIntakeSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIntakeSummaryByCichemIdRequest.kt` |
| `IntakeSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IntakeSummaryResponse.kt` |
| `ExposureSearchIntakeSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeSummaryByCichemIdError.kt` |
| `ExposureSearchIntakeSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


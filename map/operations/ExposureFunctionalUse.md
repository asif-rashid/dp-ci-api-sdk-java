<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureFunctionalUse — operations

Accessor: `client.exposureFunctionalUse()` · Async: `client.async().exposureFunctionalUse()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureFunctionalUse.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureFunctionalUse.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchCollectedFunctionalUseByCichemId

- **Route**: `POST /exposure/use/functional/collected/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `FunctionalUseFullSearchResponse exposureBatchSearchCollectedFunctionalUseByCichemId(ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest request)`
  - builder: `ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<FunctionalUseFullSearchResponse, ExposureBatchSearchCollectedFunctionalUseByCichemIdError> exposureBatchSearchCollectedFunctionalUseByCichemIdAsResult(ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchCollectedFunctionalUseByCichemIdException` holding `ExposureBatchSearchCollectedFunctionalUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest.kt` |
| `FunctionalUseBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseBatchRequest.kt` |
| `FunctionalUseFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseFullSearchResponse.kt` |
| `ExposureBatchSearchCollectedFunctionalUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCollectedFunctionalUseByCichemIdError.kt` |
| `ExposureBatchSearchCollectedFunctionalUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCollectedFunctionalUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchPredictedFunctionalUseByCichemId

- **Route**: `POST /exposure/use/functional/predicted/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `PredictedFunctionalUseFullSearchResponse exposureBatchSearchPredictedFunctionalUseByCichemId(ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest request)`
  - builder: `ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<PredictedFunctionalUseFullSearchResponse, ExposureBatchSearchPredictedFunctionalUseByCichemIdError> exposureBatchSearchPredictedFunctionalUseByCichemIdAsResult(ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchPredictedFunctionalUseByCichemIdException` holding `ExposureBatchSearchPredictedFunctionalUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest.kt` |
| `PredictedFunctionalUseBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseBatchRequest.kt` |
| `PredictedFunctionalUseFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseFullSearchResponse.kt` |
| `ExposureBatchSearchPredictedFunctionalUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedFunctionalUseByCichemIdError.kt` |
| `ExposureBatchSearchPredictedFunctionalUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedFunctionalUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListCollectedFunctionalUse

- **Route**: `GET /exposure/use/functional/collected`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `FunctionalUseListResponse exposureListCollectedFunctionalUse(ExposureListCollectedFunctionalUseRequest request)`
  - builder: `ExposureListCollectedFunctionalUseRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<FunctionalUseListResponse, ExposureListCollectedFunctionalUseError> exposureListCollectedFunctionalUseAsResult(ExposureListCollectedFunctionalUseRequest request)`
- **Error**: `ExposureListCollectedFunctionalUseException` holding `ExposureListCollectedFunctionalUseError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListCollectedFunctionalUseRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCollectedFunctionalUseRequest.kt` |
| `FunctionalUseListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseListResponse.kt` |
| `ExposureListCollectedFunctionalUseError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCollectedFunctionalUseError.kt` |
| `ExposureListCollectedFunctionalUseException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCollectedFunctionalUseError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListPredictedFunctionalUse

- **Route**: `GET /exposure/use/functional/predicted`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `PredictedFunctionalUseListResponse exposureListPredictedFunctionalUse(ExposureListPredictedFunctionalUseRequest request)`
  - builder: `ExposureListPredictedFunctionalUseRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<PredictedFunctionalUseListResponse, ExposureListPredictedFunctionalUseError> exposureListPredictedFunctionalUseAsResult(ExposureListPredictedFunctionalUseRequest request)`
- **Error**: `ExposureListPredictedFunctionalUseException` holding `ExposureListPredictedFunctionalUseError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListPredictedFunctionalUseRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListPredictedFunctionalUseRequest.kt` |
| `PredictedFunctionalUseListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseListResponse.kt` |
| `ExposureListPredictedFunctionalUseError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedFunctionalUseError.kt` |
| `ExposureListPredictedFunctionalUseException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedFunctionalUseError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchCollectedFunctionalUseByCichemId

- **Route**: `GET /exposure/use/functional/collected/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `FunctionalUseResponse exposureSearchCollectedFunctionalUseByCichemId(ExposureSearchCollectedFunctionalUseByCichemIdRequest request)`
  - builder: `ExposureSearchCollectedFunctionalUseByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<FunctionalUseResponse, ExposureSearchCollectedFunctionalUseByCichemIdError> exposureSearchCollectedFunctionalUseByCichemIdAsResult(ExposureSearchCollectedFunctionalUseByCichemIdRequest request)`
- **Error**: `ExposureSearchCollectedFunctionalUseByCichemIdException` holding `ExposureSearchCollectedFunctionalUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchCollectedFunctionalUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCollectedFunctionalUseByCichemIdRequest.kt` |
| `FunctionalUseResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseResponse.kt` |
| `ExposureSearchCollectedFunctionalUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCollectedFunctionalUseByCichemIdError.kt` |
| `ExposureSearchCollectedFunctionalUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCollectedFunctionalUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchPredictedFunctionalUseByCichemId

- **Route**: `GET /exposure/use/functional/predicted/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `PredictedFunctionalUseResponse exposureSearchPredictedFunctionalUseByCichemId(ExposureSearchPredictedFunctionalUseByCichemIdRequest request)`
  - builder: `ExposureSearchPredictedFunctionalUseByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<PredictedFunctionalUseResponse, ExposureSearchPredictedFunctionalUseByCichemIdError> exposureSearchPredictedFunctionalUseByCichemIdAsResult(ExposureSearchPredictedFunctionalUseByCichemIdRequest request)`
- **Error**: `ExposureSearchPredictedFunctionalUseByCichemIdException` holding `ExposureSearchPredictedFunctionalUseByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchPredictedFunctionalUseByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchPredictedFunctionalUseByCichemIdRequest.kt` |
| `PredictedFunctionalUseResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseResponse.kt` |
| `ExposureSearchPredictedFunctionalUseByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedFunctionalUseByCichemIdError.kt` |
| `ExposureSearchPredictedFunctionalUseByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedFunctionalUseByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


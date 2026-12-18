<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureIvive — operations

Accessor: `client.exposureIvive()` · Async: `client.async().exposureIvive()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureIvive.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureIvive.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchIviveByCichemId

- **Route**: `POST /exposure/ivive/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IviveFullResponse> exposureBatchSearchIviveByCichemId(ExposureBatchSearchIviveByCichemIdRequest request)`
  - builder: `ExposureBatchSearchIviveByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<IviveFullResponse>, ExposureBatchSearchIviveByCichemIdError> exposureBatchSearchIviveByCichemIdAsResult(ExposureBatchSearchIviveByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchIviveByCichemIdException` holding `ExposureBatchSearchIviveByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchIviveByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIviveByCichemIdRequest.kt` |
| `IviveBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveBatchRequest.kt` |
| `IviveFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveFullResponse.kt` |
| `ExposureBatchSearchIviveByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveByCichemIdError.kt` |
| `ExposureBatchSearchIviveByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchIviveChemicalByCichemId

- **Route**: `POST /exposure/ivive/chemicals/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IviveChemicalProjectionResponse> exposureBatchSearchIviveChemicalByCichemId(ExposureBatchSearchIviveChemicalByCichemIdRequest request)`
  - builder: `ExposureBatchSearchIviveChemicalByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<IviveChemicalProjectionResponse>, ExposureBatchSearchIviveChemicalByCichemIdError> exposureBatchSearchIviveChemicalByCichemIdAsResult(ExposureBatchSearchIviveChemicalByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchIviveChemicalByCichemIdException` holding `ExposureBatchSearchIviveChemicalByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchIviveChemicalByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIviveChemicalByCichemIdRequest.kt` |
| `IviveChemicalProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/IviveChemicalProjection.kt` |
| `IviveChemicalBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveChemicalBatchRequest.kt` |
| `IviveChemicalProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/IviveChemicalProjectionResponse.kt` |
| `ExposureBatchSearchIviveChemicalByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveChemicalByCichemIdError.kt` |
| `ExposureBatchSearchIviveChemicalByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveChemicalByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListIvive

- **Route**: `GET /exposure/ivive`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `IviveListResponse exposureListIvive(ExposureListIviveRequest request)`
  - builder: `ExposureListIviveRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<IviveListResponse, ExposureListIviveError> exposureListIviveAsResult(ExposureListIviveRequest request)`
- **Error**: `ExposureListIviveException` holding `ExposureListIviveError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListIviveRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIviveRequest.kt` |
| `IviveListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveListResponse.kt` |
| `ExposureListIviveError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveError.kt` |
| `ExposureListIviveException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListIviveChemical

- **Route**: `GET /exposure/ivive/chemicals`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `IviveChemicalListResponse exposureListIviveChemical(ExposureListIviveChemicalRequest request)`
  - builder: `ExposureListIviveChemicalRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<IviveChemicalListResponse, ExposureListIviveChemicalError> exposureListIviveChemicalAsResult(ExposureListIviveChemicalRequest request)`
- **Error**: `ExposureListIviveChemicalException` holding `ExposureListIviveChemicalError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListIviveChemicalRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIviveChemicalRequest.kt` |
| `IviveChemicalListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveChemicalListResponse.kt` |
| `ExposureListIviveChemicalError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveChemicalError.kt` |
| `ExposureListIviveChemicalException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveChemicalError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchIviveByCichemId

- **Route**: `GET /exposure/ivive/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IviveFullResponse> exposureSearchIviveByCichemId(ExposureSearchIviveByCichemIdRequest request)`
  - builder: `ExposureSearchIviveByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<IviveFullResponse>, ExposureSearchIviveByCichemIdError> exposureSearchIviveByCichemIdAsResult(ExposureSearchIviveByCichemIdRequest request)`
- **Error**: `ExposureSearchIviveByCichemIdException` holding `ExposureSearchIviveByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchIviveByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIviveByCichemIdRequest.kt` |
| `IviveFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveFullResponse.kt` |
| `ExposureSearchIviveByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveByCichemIdError.kt` |
| `ExposureSearchIviveByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchIviveChemicalByCichemId

- **Route**: `GET /exposure/ivive/chemicals/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IviveChemicalProjectionResponse> exposureSearchIviveChemicalByCichemId(ExposureSearchIviveChemicalByCichemIdRequest request)`
  - builder: `ExposureSearchIviveChemicalByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<IviveChemicalProjectionResponse>, ExposureSearchIviveChemicalByCichemIdError> exposureSearchIviveChemicalByCichemIdAsResult(ExposureSearchIviveChemicalByCichemIdRequest request)`
- **Error**: `ExposureSearchIviveChemicalByCichemIdException` holding `ExposureSearchIviveChemicalByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchIviveChemicalByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIviveChemicalByCichemIdRequest.kt` |
| `IviveChemicalProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/IviveChemicalProjection.kt` |
| `IviveChemicalProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/IviveChemicalProjectionResponse.kt` |
| `ExposureSearchIviveChemicalByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveChemicalByCichemIdError.kt` |
| `ExposureSearchIviveChemicalByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveChemicalByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


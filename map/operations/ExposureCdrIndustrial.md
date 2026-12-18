<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureCdrIndustrial — operations

Accessor: `client.exposureCdrIndustrial()` · Async: `client.async().exposureCdrIndustrial()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureCdrIndustrial.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureCdrIndustrial.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchCdrIndustrialDataByCichemId

- **Route**: `POST /exposure/use/cdr/industrial/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrIndustrialDataFullSearchResponse exposureBatchSearchCdrIndustrialDataByCichemId(ExposureBatchSearchCdrIndustrialDataByCichemIdRequest request)`
  - builder: `ExposureBatchSearchCdrIndustrialDataByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<CdrIndustrialDataFullSearchResponse, ExposureBatchSearchCdrIndustrialDataByCichemIdError> exposureBatchSearchCdrIndustrialDataByCichemIdAsResult(ExposureBatchSearchCdrIndustrialDataByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchCdrIndustrialDataByCichemIdException` holding `ExposureBatchSearchCdrIndustrialDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchCdrIndustrialDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCdrIndustrialDataByCichemIdRequest.kt` |
| `CdrIndustrialDataBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataBatchRequest.kt` |
| `CdrIndustrialDataFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataFullSearchResponse.kt` |
| `ExposureBatchSearchCdrIndustrialDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialDataByCichemIdError.kt` |
| `ExposureBatchSearchCdrIndustrialDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchCdrIndustrialSummaryByCichemId

- **Route**: `POST /exposure/use/cdr/industrial/summary/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrIndustrialSummaryFullSearchResponse exposureBatchSearchCdrIndustrialSummaryByCichemId(ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest request)`
  - builder: `ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<CdrIndustrialSummaryFullSearchResponse, ExposureBatchSearchCdrIndustrialSummaryByCichemIdError> exposureBatchSearchCdrIndustrialSummaryByCichemIdAsResult(ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchCdrIndustrialSummaryByCichemIdException` holding `ExposureBatchSearchCdrIndustrialSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest.kt` |
| `CdrIndustrialSummaryBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryBatchRequest.kt` |
| `CdrIndustrialSummaryFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryFullSearchResponse.kt` |
| `ExposureBatchSearchCdrIndustrialSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.kt` |
| `ExposureBatchSearchCdrIndustrialSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListCdrIndustrialData

- **Route**: `GET /exposure/use/cdr/industrial`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrIndustrialDataListResponse exposureListCdrIndustrialData(ExposureListCdrIndustrialDataRequest request)`
  - builder: `ExposureListCdrIndustrialDataRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<CdrIndustrialDataListResponse, ExposureListCdrIndustrialDataError> exposureListCdrIndustrialDataAsResult(ExposureListCdrIndustrialDataRequest request)`
- **Error**: `ExposureListCdrIndustrialDataException` holding `ExposureListCdrIndustrialDataError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListCdrIndustrialDataRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCdrIndustrialDataRequest.kt` |
| `CdrIndustrialDataListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataListResponse.kt` |
| `ExposureListCdrIndustrialDataError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialDataError.kt` |
| `ExposureListCdrIndustrialDataException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialDataError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListCdrIndustrialSummary

- **Route**: `GET /exposure/use/cdr/industrial/summary`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrIndustrialSummaryListResponse exposureListCdrIndustrialSummary(ExposureListCdrIndustrialSummaryRequest request)`
  - builder: `ExposureListCdrIndustrialSummaryRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<CdrIndustrialSummaryListResponse, ExposureListCdrIndustrialSummaryError> exposureListCdrIndustrialSummaryAsResult(ExposureListCdrIndustrialSummaryRequest request)`
- **Error**: `ExposureListCdrIndustrialSummaryException` holding `ExposureListCdrIndustrialSummaryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListCdrIndustrialSummaryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCdrIndustrialSummaryRequest.kt` |
| `CdrIndustrialSummaryListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryListResponse.kt` |
| `ExposureListCdrIndustrialSummaryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialSummaryError.kt` |
| `ExposureListCdrIndustrialSummaryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialSummaryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchCdrIndustrialDataByCichemId

- **Route**: `GET /exposure/use/cdr/industrial/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrIndustrialDataResponse exposureSearchCdrIndustrialDataByCichemId(ExposureSearchCdrIndustrialDataByCichemIdRequest request)`
  - builder: `ExposureSearchCdrIndustrialDataByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CdrIndustrialDataResponse, ExposureSearchCdrIndustrialDataByCichemIdError> exposureSearchCdrIndustrialDataByCichemIdAsResult(ExposureSearchCdrIndustrialDataByCichemIdRequest request)`
- **Error**: `ExposureSearchCdrIndustrialDataByCichemIdException` holding `ExposureSearchCdrIndustrialDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchCdrIndustrialDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCdrIndustrialDataByCichemIdRequest.kt` |
| `CdrIndustrialDataResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataResponse.kt` |
| `ExposureSearchCdrIndustrialDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialDataByCichemIdError.kt` |
| `ExposureSearchCdrIndustrialDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchCdrIndustrialSummaryByCichemId

- **Route**: `GET /exposure/use/cdr/industrial/summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrIndustrialSummaryResponse exposureSearchCdrIndustrialSummaryByCichemId(ExposureSearchCdrIndustrialSummaryByCichemIdRequest request)`
  - builder: `ExposureSearchCdrIndustrialSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CdrIndustrialSummaryResponse, ExposureSearchCdrIndustrialSummaryByCichemIdError> exposureSearchCdrIndustrialSummaryByCichemIdAsResult(ExposureSearchCdrIndustrialSummaryByCichemIdRequest request)`
- **Error**: `ExposureSearchCdrIndustrialSummaryByCichemIdException` holding `ExposureSearchCdrIndustrialSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchCdrIndustrialSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCdrIndustrialSummaryByCichemIdRequest.kt` |
| `CdrIndustrialSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryResponse.kt` |
| `ExposureSearchCdrIndustrialSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialSummaryByCichemIdError.kt` |
| `ExposureSearchCdrIndustrialSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


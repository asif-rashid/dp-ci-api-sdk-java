<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureCdrConsumer — operations

Accessor: `client.exposureCdrConsumer()` · Async: `client.async().exposureCdrConsumer()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureCdrConsumer.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureCdrConsumer.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchCdrConsumerDataByCichemId

- **Route**: `POST /exposure/use/cdr/consumer/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrConsumerDataFullSearchResponse exposureBatchSearchCdrConsumerDataByCichemId(ExposureBatchSearchCdrConsumerDataByCichemIdRequest request)`
  - builder: `ExposureBatchSearchCdrConsumerDataByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<CdrConsumerDataFullSearchResponse, ExposureBatchSearchCdrConsumerDataByCichemIdError> exposureBatchSearchCdrConsumerDataByCichemIdAsResult(ExposureBatchSearchCdrConsumerDataByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchCdrConsumerDataByCichemIdException` holding `ExposureBatchSearchCdrConsumerDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchCdrConsumerDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCdrConsumerDataByCichemIdRequest.kt` |
| `CdrConsumerDataBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataBatchRequest.kt` |
| `CdrConsumerDataFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataFullSearchResponse.kt` |
| `ExposureBatchSearchCdrConsumerDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerDataByCichemIdError.kt` |
| `ExposureBatchSearchCdrConsumerDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchCdrConsumerSummaryByCichemId

- **Route**: `POST /exposure/use/cdr/consumer/summary/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrConsumerSummaryFullSearchResponse exposureBatchSearchCdrConsumerSummaryByCichemId(ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest request)`
  - builder: `ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<CdrConsumerSummaryFullSearchResponse, ExposureBatchSearchCdrConsumerSummaryByCichemIdError> exposureBatchSearchCdrConsumerSummaryByCichemIdAsResult(ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchCdrConsumerSummaryByCichemIdException` holding `ExposureBatchSearchCdrConsumerSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest.kt` |
| `CdrConsumerSummaryBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryBatchRequest.kt` |
| `CdrConsumerSummaryFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryFullSearchResponse.kt` |
| `ExposureBatchSearchCdrConsumerSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerSummaryByCichemIdError.kt` |
| `ExposureBatchSearchCdrConsumerSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListCdrConsumerData

- **Route**: `GET /exposure/use/cdr/consumer`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrConsumerDataListResponse exposureListCdrConsumerData(ExposureListCdrConsumerDataRequest request)`
  - builder: `ExposureListCdrConsumerDataRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<CdrConsumerDataListResponse, ExposureListCdrConsumerDataError> exposureListCdrConsumerDataAsResult(ExposureListCdrConsumerDataRequest request)`
- **Error**: `ExposureListCdrConsumerDataException` holding `ExposureListCdrConsumerDataError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListCdrConsumerDataRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCdrConsumerDataRequest.kt` |
| `CdrConsumerDataListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataListResponse.kt` |
| `ExposureListCdrConsumerDataError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerDataError.kt` |
| `ExposureListCdrConsumerDataException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerDataError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListCdrConsumerSummary

- **Route**: `GET /exposure/use/cdr/consumer/summary`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrConsumerSummaryListResponse exposureListCdrConsumerSummary(ExposureListCdrConsumerSummaryRequest request)`
  - builder: `ExposureListCdrConsumerSummaryRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<CdrConsumerSummaryListResponse, ExposureListCdrConsumerSummaryError> exposureListCdrConsumerSummaryAsResult(ExposureListCdrConsumerSummaryRequest request)`
- **Error**: `ExposureListCdrConsumerSummaryException` holding `ExposureListCdrConsumerSummaryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListCdrConsumerSummaryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCdrConsumerSummaryRequest.kt` |
| `CdrConsumerSummaryListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryListResponse.kt` |
| `ExposureListCdrConsumerSummaryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerSummaryError.kt` |
| `ExposureListCdrConsumerSummaryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerSummaryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchCdrConsumerDataByCichemId

- **Route**: `GET /exposure/use/cdr/consumer/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrConsumerDataResponse exposureSearchCdrConsumerDataByCichemId(ExposureSearchCdrConsumerDataByCichemIdRequest request)`
  - builder: `ExposureSearchCdrConsumerDataByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CdrConsumerDataResponse, ExposureSearchCdrConsumerDataByCichemIdError> exposureSearchCdrConsumerDataByCichemIdAsResult(ExposureSearchCdrConsumerDataByCichemIdRequest request)`
- **Error**: `ExposureSearchCdrConsumerDataByCichemIdException` holding `ExposureSearchCdrConsumerDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchCdrConsumerDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCdrConsumerDataByCichemIdRequest.kt` |
| `CdrConsumerDataResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataResponse.kt` |
| `ExposureSearchCdrConsumerDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerDataByCichemIdError.kt` |
| `ExposureSearchCdrConsumerDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchCdrConsumerSummaryByCichemId

- **Route**: `GET /exposure/use/cdr/consumer/summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CdrConsumerSummaryResponse exposureSearchCdrConsumerSummaryByCichemId(ExposureSearchCdrConsumerSummaryByCichemIdRequest request)`
  - builder: `ExposureSearchCdrConsumerSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CdrConsumerSummaryResponse, ExposureSearchCdrConsumerSummaryByCichemIdError> exposureSearchCdrConsumerSummaryByCichemIdAsResult(ExposureSearchCdrConsumerSummaryByCichemIdRequest request)`
- **Error**: `ExposureSearchCdrConsumerSummaryByCichemIdException` holding `ExposureSearchCdrConsumerSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchCdrConsumerSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCdrConsumerSummaryByCichemIdRequest.kt` |
| `CdrConsumerSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryResponse.kt` |
| `ExposureSearchCdrConsumerSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerSummaryByCichemIdError.kt` |
| `ExposureSearchCdrConsumerSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


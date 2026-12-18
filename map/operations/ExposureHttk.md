<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureHttk — operations

Accessor: `client.exposureHttk()` · Async: `client.async().exposureHttk()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureHttk.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureHttk.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchHttkByCichemId

- **Route**: `POST /exposure/ivive/httk/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HttkFullResponse> exposureBatchSearchHttkByCichemId(ExposureBatchSearchHttkByCichemIdRequest request)`
  - builder: `ExposureBatchSearchHttkByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<HttkFullResponse>, ExposureBatchSearchHttkByCichemIdError> exposureBatchSearchHttkByCichemIdAsResult(ExposureBatchSearchHttkByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchHttkByCichemIdException` holding `ExposureBatchSearchHttkByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchHttkByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchHttkByCichemIdRequest.kt` |
| `HttkBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/HttkBatchRequest.kt` |
| `HttkFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HttkFullResponse.kt` |
| `ExposureBatchSearchHttkByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchHttkByCichemIdError.kt` |
| `ExposureBatchSearchHttkByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchHttkByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListHttk

- **Route**: `GET /exposure/ivive/httk`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `HttkListResponse exposureListHttk(ExposureListHttkRequest request)`
  - builder: `ExposureListHttkRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<HttkListResponse, ExposureListHttkError> exposureListHttkAsResult(ExposureListHttkRequest request)`
- **Error**: `ExposureListHttkException` holding `ExposureListHttkError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListHttkRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListHttkRequest.kt` |
| `HttkListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HttkListResponse.kt` |
| `ExposureListHttkError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListHttkError.kt` |
| `ExposureListHttkException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListHttkError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchHttkByCichemId

- **Route**: `GET /exposure/ivive/httk/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HttkFullResponse> exposureSearchHttkByCichemId(ExposureSearchHttkByCichemIdRequest request)`
  - builder: `ExposureSearchHttkByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<HttkFullResponse>, ExposureSearchHttkByCichemIdError> exposureSearchHttkByCichemIdAsResult(ExposureSearchHttkByCichemIdRequest request)`
- **Error**: `ExposureSearchHttkByCichemIdException` holding `ExposureSearchHttkByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchHttkByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchHttkByCichemIdRequest.kt` |
| `HttkFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HttkFullResponse.kt` |
| `ExposureSearchHttkByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchHttkByCichemIdError.kt` |
| `ExposureSearchHttkByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchHttkByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


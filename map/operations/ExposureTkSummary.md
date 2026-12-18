<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureTkSummary — operations

Accessor: `client.exposureTkSummary()` · Async: `client.async().exposureTkSummary()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureTkSummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureTkSummary.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureListTkExecSummary

- **Route**: `GET /exposure/ivive/tk/exec-summary`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HttkMetricsResponse> exposureListTkExecSummary()`
- **Result**: `ApiResult<List<HttkMetricsResponse>, ExposureListTkExecSummaryError> exposureListTkExecSummaryAsResult()`
- **Error**: `ExposureListTkExecSummaryException` holding `ExposureListTkExecSummaryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HttkMetricsResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HttkMetricsResponse.kt` |
| `ExposureListTkExecSummaryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListTkExecSummaryError.kt` |
| `ExposureListTkExecSummaryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListTkExecSummaryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchTkExecSummaryByCichemId

- **Route**: `GET /exposure/ivive/tk/exec-summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<TkExecSummaryResponse> exposureSearchTkExecSummaryByCichemId(ExposureSearchTkExecSummaryByCichemIdRequest request)`
  - builder: `ExposureSearchTkExecSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<TkExecSummaryResponse>, ExposureSearchTkExecSummaryByCichemIdError> exposureSearchTkExecSummaryByCichemIdAsResult(ExposureSearchTkExecSummaryByCichemIdRequest request)`
- **Error**: `ExposureSearchTkExecSummaryByCichemIdException` holding `ExposureSearchTkExecSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchTkExecSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchTkExecSummaryByCichemIdRequest.kt` |
| `TkExecSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/TkExecSummaryResponse.kt` |
| `ExposureSearchTkExecSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchTkExecSummaryByCichemIdError.kt` |
| `ExposureSearchTkExecSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchTkExecSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


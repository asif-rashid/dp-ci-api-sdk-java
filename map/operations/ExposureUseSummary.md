<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureUseSummary — operations

Accessor: `client.exposureUseSummary()` · Async: `client.async().exposureUseSummary()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureUseSummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureUseSummary.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureSearchUseSummaryByCichemId

- **Route**: `GET /exposure/use/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<UseSummaryResponse> exposureSearchUseSummaryByCichemId(ExposureSearchUseSummaryByCichemIdRequest request)`
  - builder: `ExposureSearchUseSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<UseSummaryResponse>, ExposureSearchUseSummaryByCichemIdError> exposureSearchUseSummaryByCichemIdAsResult(ExposureSearchUseSummaryByCichemIdRequest request)`
- **Error**: `ExposureSearchUseSummaryByCichemIdException` holding `ExposureSearchUseSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchUseSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchUseSummaryByCichemIdRequest.kt` |
| `UseSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/UseSummaryResponse.kt` |
| `ExposureSearchUseSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchUseSummaryByCichemIdError.kt` |
| `ExposureSearchUseSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchUseSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


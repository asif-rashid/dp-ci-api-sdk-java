<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardModelsSummary — operations

Accessor: `client.hazardModelsSummary()` · Async: `client.async().hazardModelsSummary()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardModelsSummary.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardModelsSummary.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardSearchModelsExecSummaryByCichemId

- **Route**: `GET /hazard/models/exec-summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ModelsExecSummaryResponse> hazardSearchModelsExecSummaryByCichemId(HazardSearchModelsExecSummaryByCichemIdRequest request)`
  - builder: `HazardSearchModelsExecSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<ModelsExecSummaryResponse>, HazardSearchModelsExecSummaryByCichemIdError> hazardSearchModelsExecSummaryByCichemIdAsResult(HazardSearchModelsExecSummaryByCichemIdRequest request)`
- **Error**: `HazardSearchModelsExecSummaryByCichemIdException` holding `HazardSearchModelsExecSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchModelsExecSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchModelsExecSummaryByCichemIdRequest.kt` |
| `ModelsExecSummaryResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ModelsExecSummaryResponse.kt` |
| `HazardSearchModelsExecSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchModelsExecSummaryByCichemIdError.kt` |
| `HazardSearchModelsExecSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchModelsExecSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


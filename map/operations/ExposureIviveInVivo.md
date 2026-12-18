<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureIviveInVivo — operations

Accessor: `client.exposureIviveInVivo()` · Async: `client.async().exposureIviveInVivo()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureIviveInVivo.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureIviveInVivo.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchIviveInVivoByCichemId

- **Route**: `POST /exposure/ivive/invivo/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IviveInVivoFullResponse> exposureBatchSearchIviveInVivoByCichemId(ExposureBatchSearchIviveInVivoByCichemIdRequest request)`
  - builder: `ExposureBatchSearchIviveInVivoByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<IviveInVivoFullResponse>, ExposureBatchSearchIviveInVivoByCichemIdError> exposureBatchSearchIviveInVivoByCichemIdAsResult(ExposureBatchSearchIviveInVivoByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchIviveInVivoByCichemIdException` holding `ExposureBatchSearchIviveInVivoByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchIviveInVivoByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIviveInVivoByCichemIdRequest.kt` |
| `IviveInVivoBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoBatchRequest.kt` |
| `IviveInVivoFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoFullResponse.kt` |
| `ExposureBatchSearchIviveInVivoByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveInVivoByCichemIdError.kt` |
| `ExposureBatchSearchIviveInVivoByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveInVivoByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListIviveInVivo

- **Route**: `GET /exposure/ivive/invivo`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `IviveInVivoListResponse exposureListIviveInVivo(ExposureListIviveInVivoRequest request)`
  - builder: `ExposureListIviveInVivoRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<IviveInVivoListResponse, ExposureListIviveInVivoError> exposureListIviveInVivoAsResult(ExposureListIviveInVivoRequest request)`
- **Error**: `ExposureListIviveInVivoException` holding `ExposureListIviveInVivoError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListIviveInVivoRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIviveInVivoRequest.kt` |
| `IviveInVivoListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoListResponse.kt` |
| `ExposureListIviveInVivoError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveInVivoError.kt` |
| `ExposureListIviveInVivoException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveInVivoError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchIviveInVivoByCichemId

- **Route**: `GET /exposure/ivive/invivo/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IviveInVivoFullResponse> exposureSearchIviveInVivoByCichemId(ExposureSearchIviveInVivoByCichemIdRequest request)`
  - builder: `ExposureSearchIviveInVivoByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<IviveInVivoFullResponse>, ExposureSearchIviveInVivoByCichemIdError> exposureSearchIviveInVivoByCichemIdAsResult(ExposureSearchIviveInVivoByCichemIdRequest request)`
- **Error**: `ExposureSearchIviveInVivoByCichemIdException` holding `ExposureSearchIviveInVivoByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchIviveInVivoByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIviveInVivoByCichemIdRequest.kt` |
| `IviveInVivoFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoFullResponse.kt` |
| `ExposureSearchIviveInVivoByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveInVivoByCichemIdError.kt` |
| `ExposureSearchIviveInVivoByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveInVivoByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


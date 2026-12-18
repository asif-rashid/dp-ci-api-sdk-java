<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureListPresence — operations

Accessor: `client.exposureListPresence()` · Async: `client.async().exposureListPresence()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureListPresence.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureListPresence.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchListPresenceByCichemId

- **Route**: `POST /exposure/use/list-presence/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ListPresenceFullSearchResponse exposureBatchSearchListPresenceByCichemId(ExposureBatchSearchListPresenceByCichemIdRequest request)`
  - builder: `ExposureBatchSearchListPresenceByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<ListPresenceFullSearchResponse, ExposureBatchSearchListPresenceByCichemIdError> exposureBatchSearchListPresenceByCichemIdAsResult(ExposureBatchSearchListPresenceByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchListPresenceByCichemIdException` holding `ExposureBatchSearchListPresenceByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchListPresenceByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchListPresenceByCichemIdRequest.kt` |
| `ListPresenceBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceBatchRequest.kt` |
| `ListPresenceFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceFullSearchResponse.kt` |
| `ExposureBatchSearchListPresenceByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchListPresenceByCichemIdError.kt` |
| `ExposureBatchSearchListPresenceByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchListPresenceByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListListPresence

- **Route**: `GET /exposure/use/list-presence`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ListPresenceListResponse exposureListListPresence(ExposureListListPresenceRequest request)`
  - builder: `ExposureListListPresenceRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ListPresenceListResponse, ExposureListListPresenceError> exposureListListPresenceAsResult(ExposureListListPresenceRequest request)`
- **Error**: `ExposureListListPresenceException` holding `ExposureListListPresenceError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListListPresenceRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListListPresenceRequest.kt` |
| `ListPresenceListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceListResponse.kt` |
| `ExposureListListPresenceError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceError.kt` |
| `ExposureListListPresenceException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchListPresenceByCichemId

- **Route**: `GET /exposure/use/list-presence/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ListPresenceResponse exposureSearchListPresenceByCichemId(ExposureSearchListPresenceByCichemIdRequest request)`
  - builder: `ExposureSearchListPresenceByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ListPresenceResponse, ExposureSearchListPresenceByCichemIdError> exposureSearchListPresenceByCichemIdAsResult(ExposureSearchListPresenceByCichemIdRequest request)`
- **Error**: `ExposureSearchListPresenceByCichemIdException` holding `ExposureSearchListPresenceByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchListPresenceByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchListPresenceByCichemIdRequest.kt` |
| `ListPresenceResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceResponse.kt` |
| `ExposureSearchListPresenceByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceByCichemIdError.kt` |
| `ExposureSearchListPresenceByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


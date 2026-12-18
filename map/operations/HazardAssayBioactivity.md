<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardAssayBioactivity — operations

Accessor: `client.hazardAssayBioactivity()` · Async: `client.async().hazardAssayBioactivity()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardAssayBioactivity.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssayBioactivity.kt` · 11 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardListBioactivity

- **Route**: `GET /hazard/targeted-assays/bioactivity`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `BioactivityListResponse hazardListBioactivity(HazardListBioactivityRequest request)`
  - builder: `HazardListBioactivityRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<BioactivityListResponse, HazardListBioactivityError> hazardListBioactivityAsResult(HazardListBioactivityRequest request)`
- **Error**: `HazardListBioactivityException` holding `HazardListBioactivityError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListBioactivityRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListBioactivityRequest.kt` |
| `BioactivityListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/BioactivityListResponse.kt` |
| `HazardListBioactivityError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityError.kt` |
| `HazardListBioactivityException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListBioactivityAssayList

- **Route**: `GET /hazard/targeted-assays/bioactivity/assay-list`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `BioactivityAssayListListResponse hazardListBioactivityAssayList(HazardListBioactivityAssayListRequest request)`
  - builder: `HazardListBioactivityAssayListRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<BioactivityAssayListListResponse, HazardListBioactivityAssayListError> hazardListBioactivityAssayListAsResult(HazardListBioactivityAssayListRequest request)`
- **Error**: `HazardListBioactivityAssayListException` holding `HazardListBioactivityAssayListError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListBioactivityAssayListRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListBioactivityAssayListRequest.kt` |
| `BioactivityAssayListListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/BioactivityAssayListListResponse.kt` |
| `HazardListBioactivityAssayListError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityAssayListError.kt` |
| `HazardListBioactivityAssayListException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityAssayListError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListBioactivitySummary

- **Route**: `GET /hazard/targeted-assays/bioactivity/summary`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `BioactivitySummaryListResponse hazardListBioactivitySummary(HazardListBioactivitySummaryRequest request)`
  - builder: `HazardListBioactivitySummaryRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<BioactivitySummaryListResponse, HazardListBioactivitySummaryError> hazardListBioactivitySummaryAsResult(HazardListBioactivitySummaryRequest request)`
- **Error**: `HazardListBioactivitySummaryException` holding `HazardListBioactivitySummaryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListBioactivitySummaryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListBioactivitySummaryRequest.kt` |
| `BioactivitySummaryListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySummaryListResponse.kt` |
| `HazardListBioactivitySummaryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryError.kt` |
| `HazardListBioactivitySummaryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListBioactivitySummaryAssayList

- **Route**: `GET /hazard/targeted-assays/bioactivity/summary/assay-list`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `BioactivitySummaryAssayListListResponse hazardListBioactivitySummaryAssayList(HazardListBioactivitySummaryAssayListRequest request)`
  - builder: `HazardListBioactivitySummaryAssayListRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<BioactivitySummaryAssayListListResponse, HazardListBioactivitySummaryAssayListError> hazardListBioactivitySummaryAssayListAsResult(HazardListBioactivitySummaryAssayListRequest request)`
- **Error**: `HazardListBioactivitySummaryAssayListException` holding `HazardListBioactivitySummaryAssayListError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListBioactivitySummaryAssayListRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListBioactivitySummaryAssayListRequest.kt` |
| `BioactivitySummaryAssayListListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySummaryAssayListListResponse.kt` |
| `HazardListBioactivitySummaryAssayListError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryAssayListError.kt` |
| `HazardListBioactivitySummaryAssayListException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryAssayListError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListMinimumBioactivity

- **Route**: `GET /hazard/targeted-assays/bioactivity/minimum`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `MinimumBioactivityListResponse hazardListMinimumBioactivity(HazardListMinimumBioactivityRequest request)`
  - builder: `HazardListMinimumBioactivityRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<MinimumBioactivityListResponse, HazardListMinimumBioactivityError> hazardListMinimumBioactivityAsResult(HazardListMinimumBioactivityRequest request)`
- **Error**: `HazardListMinimumBioactivityException` holding `HazardListMinimumBioactivityError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListMinimumBioactivityRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMinimumBioactivityRequest.kt` |
| `MinimumBioactivityListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/MinimumBioactivityListResponse.kt` |
| `HazardListMinimumBioactivityError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMinimumBioactivityError.kt` |
| `HazardListMinimumBioactivityException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMinimumBioactivityError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchBioactivityAssayListByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/assay-list/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `BioactivityAssayListProjectionResponse hazardSearchBioactivityAssayListByCichemId(HazardSearchBioactivityAssayListByCichemIdRequest request)`
  - builder: `HazardSearchBioactivityAssayListByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<BioactivityAssayListProjectionResponse, HazardSearchBioactivityAssayListByCichemIdError> hazardSearchBioactivityAssayListByCichemIdAsResult(HazardSearchBioactivityAssayListByCichemIdRequest request)`
- **Error**: `HazardSearchBioactivityAssayListByCichemIdException` holding `HazardSearchBioactivityAssayListByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchBioactivityAssayListByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivityAssayListByCichemIdRequest.kt` |
| `BioactivityAssayListProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/BioactivityAssayListProjection.kt` |
| `BioactivityAssayListProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivityAssayListProjectionResponse.kt` |
| `HazardSearchBioactivityAssayListByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityAssayListByCichemIdError.kt` |
| `HazardSearchBioactivityAssayListByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityAssayListByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchBioactivityByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `BioactivitySearchResponse hazardSearchBioactivityByAeid(HazardSearchBioactivityByAeidRequest request)`
  - builder: `HazardSearchBioactivityByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<BioactivitySearchResponse, HazardSearchBioactivityByAeidError> hazardSearchBioactivityByAeidAsResult(HazardSearchBioactivityByAeidRequest request)`
- **Error**: `HazardSearchBioactivityByAeidException` holding `HazardSearchBioactivityByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchBioactivityByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivityByAeidRequest.kt` |
| `BioactivitySearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySearchResponse.kt` |
| `HazardSearchBioactivityByAeidError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByAeidError.kt` |
| `HazardSearchBioactivityByAeidException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchBioactivityByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `BioactivityProjectionResponse hazardSearchBioactivityByCichemId(HazardSearchBioactivityByCichemIdRequest request)`
  - builder: `HazardSearchBioactivityByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<BioactivityProjectionResponse, HazardSearchBioactivityByCichemIdError> hazardSearchBioactivityByCichemIdAsResult(HazardSearchBioactivityByCichemIdRequest request)`
- **Error**: `HazardSearchBioactivityByCichemIdException` holding `HazardSearchBioactivityByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchBioactivityByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivityByCichemIdRequest.kt` |
| `BioactivityProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/BioactivityProjection.kt` |
| `BioactivityProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivityProjectionResponse.kt` |
| `HazardSearchBioactivityByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByCichemIdError.kt` |
| `HazardSearchBioactivityByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchBioactivitySummaryAssayListByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/summary/assay-list/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `BioactivitySummaryAssayListProjectionResponse hazardSearchBioactivitySummaryAssayListByCichemId(HazardSearchBioactivitySummaryAssayListByCichemIdRequest request)`
  - builder: `HazardSearchBioactivitySummaryAssayListByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<BioactivitySummaryAssayListProjectionResponse, HazardSearchBioactivitySummaryAssayListByCichemIdError> hazardSearchBioactivitySummaryAssayListByCichemIdAsResult(HazardSearchBioactivitySummaryAssayListByCichemIdRequest request)`
- **Error**: `HazardSearchBioactivitySummaryAssayListByCichemIdException` holding `HazardSearchBioactivitySummaryAssayListByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchBioactivitySummaryAssayListByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivitySummaryAssayListByCichemIdRequest.kt` |
| `BioactivitySummaryAssayListProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/BioactivitySummaryAssayListProjection.kt` |
| `BioactivitySummaryAssayListProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivitySummaryAssayListProjectionResponse.kt` |
| `HazardSearchBioactivitySummaryAssayListByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryAssayListByCichemIdError.kt` |
| `HazardSearchBioactivitySummaryAssayListByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryAssayListByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchBioactivitySummaryByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `BioactivitySummaryProjectionResponse hazardSearchBioactivitySummaryByCichemId(HazardSearchBioactivitySummaryByCichemIdRequest request)`
  - builder: `HazardSearchBioactivitySummaryByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<BioactivitySummaryProjectionResponse, HazardSearchBioactivitySummaryByCichemIdError> hazardSearchBioactivitySummaryByCichemIdAsResult(HazardSearchBioactivitySummaryByCichemIdRequest request)`
- **Error**: `HazardSearchBioactivitySummaryByCichemIdException` holding `HazardSearchBioactivitySummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchBioactivitySummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivitySummaryByCichemIdRequest.kt` |
| `BioactivitySummaryProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/BioactivitySummaryProjection.kt` |
| `BioactivitySummaryProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivitySummaryProjectionResponse.kt` |
| `HazardSearchBioactivitySummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryByCichemIdError.kt` |
| `HazardSearchBioactivitySummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchMinimumBioactivityByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/minimum/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `MinimumBioactivitySearchResponse hazardSearchMinimumBioactivityByCichemId(HazardSearchMinimumBioactivityByCichemIdRequest request)`
  - builder: `HazardSearchMinimumBioactivityByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<MinimumBioactivitySearchResponse, HazardSearchMinimumBioactivityByCichemIdError> hazardSearchMinimumBioactivityByCichemIdAsResult(HazardSearchMinimumBioactivityByCichemIdRequest request)`
- **Error**: `HazardSearchMinimumBioactivityByCichemIdException` holding `HazardSearchMinimumBioactivityByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchMinimumBioactivityByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMinimumBioactivityByCichemIdRequest.kt` |
| `MinimumBioactivitySearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/MinimumBioactivitySearchResponse.kt` |
| `HazardSearchMinimumBioactivityByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMinimumBioactivityByCichemIdError.kt` |
| `HazardSearchMinimumBioactivityByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMinimumBioactivityByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


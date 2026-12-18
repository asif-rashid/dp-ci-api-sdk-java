<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardAssaySc — operations

Accessor: `client.hazardAssaySc()` · Async: `client.async().hazardAssaySc()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardAssaySc.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssaySc.kt` · 12 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardListScAllData

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScAllDataListResponse hazardListScAllData(HazardListScAllDataRequest request)`
  - builder: `HazardListScAllDataRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ScAllDataListResponse, HazardListScAllDataError> hazardListScAllDataAsResult(HazardListScAllDataRequest request)`
- **Error**: `HazardListScAllDataException` holding `HazardListScAllDataError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListScAllDataRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListScAllDataRequest.kt` |
| `ScAllDataListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataListResponse.kt` |
| `HazardListScAllDataError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScAllDataError.kt` |
| `HazardListScAllDataException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScAllDataError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListScRepresentativeSample

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/representative`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScRepresentativeSampleListResponse hazardListScRepresentativeSample(HazardListScRepresentativeSampleRequest request)`
  - builder: `HazardListScRepresentativeSampleRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ScRepresentativeSampleListResponse, HazardListScRepresentativeSampleError> hazardListScRepresentativeSampleAsResult(HazardListScRepresentativeSampleRequest request)`
- **Error**: `HazardListScRepresentativeSampleException` holding `HazardListScRepresentativeSampleError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListScRepresentativeSampleRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListScRepresentativeSampleRequest.kt` |
| `ScRepresentativeSampleListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleListResponse.kt` |
| `HazardListScRepresentativeSampleError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScRepresentativeSampleError.kt` |
| `HazardListScRepresentativeSampleException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScRepresentativeSampleError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListScSummary

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScSummaryListResponse hazardListScSummary(HazardListScSummaryRequest request)`
  - builder: `HazardListScSummaryRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ScSummaryListResponse, HazardListScSummaryError> hazardListScSummaryAsResult(HazardListScSummaryRequest request)`
- **Error**: `HazardListScSummaryException` holding `HazardListScSummaryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListScSummaryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListScSummaryRequest.kt` |
| `ScSummaryListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryListResponse.kt` |
| `HazardListScSummaryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryError.kt` |
| `HazardListScSummaryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListScSummaryAssayList

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary/assay-list`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScSummaryAssayListListResponse hazardListScSummaryAssayList(HazardListScSummaryAssayListRequest request)`
  - builder: `HazardListScSummaryAssayListRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ScSummaryAssayListListResponse, HazardListScSummaryAssayListError> hazardListScSummaryAssayListAsResult(HazardListScSummaryAssayListRequest request)`
- **Error**: `HazardListScSummaryAssayListException` holding `HazardListScSummaryAssayListError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListScSummaryAssayListRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListScSummaryAssayListRequest.kt` |
| `ScSummaryAssayListListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListListResponse.kt` |
| `HazardListScSummaryAssayListError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryAssayListError.kt` |
| `HazardListScSummaryAssayListException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryAssayListError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchScAllDataByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScAllDataSearchResponse hazardSearchScAllDataByAeid(HazardSearchScAllDataByAeidRequest request)`
  - builder: `HazardSearchScAllDataByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<ScAllDataSearchResponse, HazardSearchScAllDataByAeidError> hazardSearchScAllDataByAeidAsResult(HazardSearchScAllDataByAeidRequest request)`
- **Error**: `HazardSearchScAllDataByAeidException` holding `HazardSearchScAllDataByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchScAllDataByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScAllDataByAeidRequest.kt` |
| `ScAllDataSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataSearchResponse.kt` |
| `HazardSearchScAllDataByAeidError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByAeidError.kt` |
| `HazardSearchScAllDataByAeidException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchScAllDataByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScAllDataSearchResponse hazardSearchScAllDataByCichemId(HazardSearchScAllDataByCichemIdRequest request)`
  - builder: `HazardSearchScAllDataByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ScAllDataSearchResponse, HazardSearchScAllDataByCichemIdError> hazardSearchScAllDataByCichemIdAsResult(HazardSearchScAllDataByCichemIdRequest request)`
- **Error**: `HazardSearchScAllDataByCichemIdException` holding `HazardSearchScAllDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchScAllDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScAllDataByCichemIdRequest.kt` |
| `ScAllDataSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataSearchResponse.kt` |
| `HazardSearchScAllDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByCichemIdError.kt` |
| `HazardSearchScAllDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchScRepresentativeSampleByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/representative/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScRepresentativeSampleSearchResponse hazardSearchScRepresentativeSampleByAeid(HazardSearchScRepresentativeSampleByAeidRequest request)`
  - builder: `HazardSearchScRepresentativeSampleByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<ScRepresentativeSampleSearchResponse, HazardSearchScRepresentativeSampleByAeidError> hazardSearchScRepresentativeSampleByAeidAsResult(HazardSearchScRepresentativeSampleByAeidRequest request)`
- **Error**: `HazardSearchScRepresentativeSampleByAeidException` holding `HazardSearchScRepresentativeSampleByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchScRepresentativeSampleByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScRepresentativeSampleByAeidRequest.kt` |
| `ScRepresentativeSampleSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleSearchResponse.kt` |
| `HazardSearchScRepresentativeSampleByAeidError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByAeidError.kt` |
| `HazardSearchScRepresentativeSampleByAeidException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchScRepresentativeSampleByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/representative/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScRepresentativeSampleSearchResponse hazardSearchScRepresentativeSampleByCichemId(HazardSearchScRepresentativeSampleByCichemIdRequest request)`
  - builder: `HazardSearchScRepresentativeSampleByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ScRepresentativeSampleSearchResponse, HazardSearchScRepresentativeSampleByCichemIdError> hazardSearchScRepresentativeSampleByCichemIdAsResult(HazardSearchScRepresentativeSampleByCichemIdRequest request)`
- **Error**: `HazardSearchScRepresentativeSampleByCichemIdException` holding `HazardSearchScRepresentativeSampleByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchScRepresentativeSampleByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScRepresentativeSampleByCichemIdRequest.kt` |
| `ScRepresentativeSampleSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleSearchResponse.kt` |
| `HazardSearchScRepresentativeSampleByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByCichemIdError.kt` |
| `HazardSearchScRepresentativeSampleByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchScSummaryAssayListByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScSummaryAssayListSearchResponse hazardSearchScSummaryAssayListByCichemId(HazardSearchScSummaryAssayListByCichemIdRequest request)`
  - builder: `HazardSearchScSummaryAssayListByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByCichemIdError> hazardSearchScSummaryAssayListByCichemIdAsResult(HazardSearchScSummaryAssayListByCichemIdRequest request)`
- **Error**: `HazardSearchScSummaryAssayListByCichemIdException` holding `HazardSearchScSummaryAssayListByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchScSummaryAssayListByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScSummaryAssayListByCichemIdRequest.kt` |
| `ScSummaryAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt` |
| `HazardSearchScSummaryAssayListByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByCichemIdError.kt` |
| `HazardSearchScSummaryAssayListByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchScSummaryAssayListById

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-id/{assayListId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScSummaryAssayListSearchResponse hazardSearchScSummaryAssayListById(HazardSearchScSummaryAssayListByIdRequest request)`
  - builder: `HazardSearchScSummaryAssayListByIdRequest.builder().assayListId(…).build()`
- **Result**: `ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByIdError> hazardSearchScSummaryAssayListByIdAsResult(HazardSearchScSummaryAssayListByIdRequest request)`
- **Error**: `HazardSearchScSummaryAssayListByIdException` holding `HazardSearchScSummaryAssayListByIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchScSummaryAssayListByIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScSummaryAssayListByIdRequest.kt` |
| `ScSummaryAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt` |
| `HazardSearchScSummaryAssayListByIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByIdError.kt` |
| `HazardSearchScSummaryAssayListByIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchScSummaryAssayListByName

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary/assay-list/search/by-assay-list-name/{assayListName}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScSummaryAssayListSearchResponse hazardSearchScSummaryAssayListByName(HazardSearchScSummaryAssayListByNameRequest request)`
  - builder: `HazardSearchScSummaryAssayListByNameRequest.builder().assayListName(…).build()`
- **Result**: `ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByNameError> hazardSearchScSummaryAssayListByNameAsResult(HazardSearchScSummaryAssayListByNameRequest request)`
- **Error**: `HazardSearchScSummaryAssayListByNameException` holding `HazardSearchScSummaryAssayListByNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchScSummaryAssayListByNameRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScSummaryAssayListByNameRequest.kt` |
| `ScSummaryAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt` |
| `HazardSearchScSummaryAssayListByNameError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByNameError.kt` |
| `HazardSearchScSummaryAssayListByNameException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchScSummaryByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/sc/summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ScSummarySearchResponse hazardSearchScSummaryByCichemId(HazardSearchScSummaryByCichemIdRequest request)`
  - builder: `HazardSearchScSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ScSummarySearchResponse, HazardSearchScSummaryByCichemIdError> hazardSearchScSummaryByCichemIdAsResult(HazardSearchScSummaryByCichemIdRequest request)`
- **Error**: `HazardSearchScSummaryByCichemIdException` holding `HazardSearchScSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchScSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScSummaryByCichemIdRequest.kt` |
| `ScSummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ScSummarySearchResponse.kt` |
| `HazardSearchScSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryByCichemIdError.kt` |
| `HazardSearchScSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


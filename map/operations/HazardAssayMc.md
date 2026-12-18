<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardAssayMc — operations

Accessor: `client.hazardAssayMc()` · Async: `client.async().hazardAssayMc()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardAssayMc.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssayMc.kt` · 12 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardListMcAllData

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McAllDataListResponse hazardListMcAllData(HazardListMcAllDataRequest request)`
  - builder: `HazardListMcAllDataRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<McAllDataListResponse, HazardListMcAllDataError> hazardListMcAllDataAsResult(HazardListMcAllDataRequest request)`
- **Error**: `HazardListMcAllDataException` holding `HazardListMcAllDataError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListMcAllDataRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMcAllDataRequest.kt` |
| `McAllDataListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McAllDataListResponse.kt` |
| `HazardListMcAllDataError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcAllDataError.kt` |
| `HazardListMcAllDataException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcAllDataError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListMcRepresentativeSample

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/representative`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McRepresentativeSampleListResponse hazardListMcRepresentativeSample(HazardListMcRepresentativeSampleRequest request)`
  - builder: `HazardListMcRepresentativeSampleRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<McRepresentativeSampleListResponse, HazardListMcRepresentativeSampleError> hazardListMcRepresentativeSampleAsResult(HazardListMcRepresentativeSampleRequest request)`
- **Error**: `HazardListMcRepresentativeSampleException` holding `HazardListMcRepresentativeSampleError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListMcRepresentativeSampleRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMcRepresentativeSampleRequest.kt` |
| `McRepresentativeSampleListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McRepresentativeSampleListResponse.kt` |
| `HazardListMcRepresentativeSampleError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcRepresentativeSampleError.kt` |
| `HazardListMcRepresentativeSampleException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcRepresentativeSampleError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListMcSummary

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McSummaryProjectionResponse hazardListMcSummary(HazardListMcSummaryRequest request)`
  - builder: `HazardListMcSummaryRequest.builder().build()`
  - optional: `.projection(…)` · `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<McSummaryProjectionResponse, HazardListMcSummaryError> hazardListMcSummaryAsResult(HazardListMcSummaryRequest request)`
- **Error**: `HazardListMcSummaryException` holding `HazardListMcSummaryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListMcSummaryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMcSummaryRequest.kt` |
| `McSummaryProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/McSummaryProjection.kt` |
| `McSummaryProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/McSummaryProjectionResponse.kt` |
| `HazardListMcSummaryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryError.kt` |
| `HazardListMcSummaryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListMcSummaryAssayList

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary/assay-list`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McSummaryAssayListListResponse hazardListMcSummaryAssayList(HazardListMcSummaryAssayListRequest request)`
  - builder: `HazardListMcSummaryAssayListRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<McSummaryAssayListListResponse, HazardListMcSummaryAssayListError> hazardListMcSummaryAssayListAsResult(HazardListMcSummaryAssayListRequest request)`
- **Error**: `HazardListMcSummaryAssayListException` holding `HazardListMcSummaryAssayListError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListMcSummaryAssayListRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMcSummaryAssayListRequest.kt` |
| `McSummaryAssayListListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListListResponse.kt` |
| `HazardListMcSummaryAssayListError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryAssayListError.kt` |
| `HazardListMcSummaryAssayListException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryAssayListError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchMcAllDataByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McAllDataSearchResponse hazardSearchMcAllDataByAeid(HazardSearchMcAllDataByAeidRequest request)`
  - builder: `HazardSearchMcAllDataByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<McAllDataSearchResponse, HazardSearchMcAllDataByAeidError> hazardSearchMcAllDataByAeidAsResult(HazardSearchMcAllDataByAeidRequest request)`
- **Error**: `HazardSearchMcAllDataByAeidException` holding `HazardSearchMcAllDataByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchMcAllDataByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcAllDataByAeidRequest.kt` |
| `McAllDataSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McAllDataSearchResponse.kt` |
| `HazardSearchMcAllDataByAeidError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByAeidError.kt` |
| `HazardSearchMcAllDataByAeidException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchMcAllDataByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McAllDataSearchResponse hazardSearchMcAllDataByCichemId(HazardSearchMcAllDataByCichemIdRequest request)`
  - builder: `HazardSearchMcAllDataByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<McAllDataSearchResponse, HazardSearchMcAllDataByCichemIdError> hazardSearchMcAllDataByCichemIdAsResult(HazardSearchMcAllDataByCichemIdRequest request)`
- **Error**: `HazardSearchMcAllDataByCichemIdException` holding `HazardSearchMcAllDataByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchMcAllDataByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcAllDataByCichemIdRequest.kt` |
| `McAllDataSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McAllDataSearchResponse.kt` |
| `HazardSearchMcAllDataByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByCichemIdError.kt` |
| `HazardSearchMcAllDataByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchMcRepresentativeSampleByAeid

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/representative/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McRepresentativeSampleSearchResponse hazardSearchMcRepresentativeSampleByAeid(HazardSearchMcRepresentativeSampleByAeidRequest request)`
  - builder: `HazardSearchMcRepresentativeSampleByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<McRepresentativeSampleSearchResponse, HazardSearchMcRepresentativeSampleByAeidError> hazardSearchMcRepresentativeSampleByAeidAsResult(HazardSearchMcRepresentativeSampleByAeidRequest request)`
- **Error**: `HazardSearchMcRepresentativeSampleByAeidException` holding `HazardSearchMcRepresentativeSampleByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchMcRepresentativeSampleByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcRepresentativeSampleByAeidRequest.kt` |
| `McRepresentativeSampleSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McRepresentativeSampleSearchResponse.kt` |
| `HazardSearchMcRepresentativeSampleByAeidError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByAeidError.kt` |
| `HazardSearchMcRepresentativeSampleByAeidException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchMcRepresentativeSampleByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/representative/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McRepresentativeSampleProjectionResponse hazardSearchMcRepresentativeSampleByCichemId(HazardSearchMcRepresentativeSampleByCichemIdRequest request)`
  - builder: `HazardSearchMcRepresentativeSampleByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<McRepresentativeSampleProjectionResponse, HazardSearchMcRepresentativeSampleByCichemIdError> hazardSearchMcRepresentativeSampleByCichemIdAsResult(HazardSearchMcRepresentativeSampleByCichemIdRequest request)`
- **Error**: `HazardSearchMcRepresentativeSampleByCichemIdException` holding `HazardSearchMcRepresentativeSampleByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchMcRepresentativeSampleByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcRepresentativeSampleByCichemIdRequest.kt` |
| `McRepresentativeSampleProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/McRepresentativeSampleProjection.kt` |
| `McRepresentativeSampleProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/McRepresentativeSampleProjectionResponse.kt` |
| `HazardSearchMcRepresentativeSampleByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByCichemIdError.kt` |
| `HazardSearchMcRepresentativeSampleByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchMcSummaryAssayListByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McSummaryAssayListSearchResponse hazardSearchMcSummaryAssayListByCichemId(HazardSearchMcSummaryAssayListByCichemIdRequest request)`
  - builder: `HazardSearchMcSummaryAssayListByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByCichemIdError> hazardSearchMcSummaryAssayListByCichemIdAsResult(HazardSearchMcSummaryAssayListByCichemIdRequest request)`
- **Error**: `HazardSearchMcSummaryAssayListByCichemIdException` holding `HazardSearchMcSummaryAssayListByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchMcSummaryAssayListByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcSummaryAssayListByCichemIdRequest.kt` |
| `McSummaryAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt` |
| `HazardSearchMcSummaryAssayListByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByCichemIdError.kt` |
| `HazardSearchMcSummaryAssayListByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchMcSummaryAssayListById

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-id/{assayListId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McSummaryAssayListSearchResponse hazardSearchMcSummaryAssayListById(HazardSearchMcSummaryAssayListByIdRequest request)`
  - builder: `HazardSearchMcSummaryAssayListByIdRequest.builder().assayListId(…).build()`
- **Result**: `ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByIdError> hazardSearchMcSummaryAssayListByIdAsResult(HazardSearchMcSummaryAssayListByIdRequest request)`
- **Error**: `HazardSearchMcSummaryAssayListByIdException` holding `HazardSearchMcSummaryAssayListByIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchMcSummaryAssayListByIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcSummaryAssayListByIdRequest.kt` |
| `McSummaryAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt` |
| `HazardSearchMcSummaryAssayListByIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByIdError.kt` |
| `HazardSearchMcSummaryAssayListByIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchMcSummaryAssayListByName

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary/assay-list/search/by-assay-list-name/{assayListName}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McSummaryAssayListSearchResponse hazardSearchMcSummaryAssayListByName(HazardSearchMcSummaryAssayListByNameRequest request)`
  - builder: `HazardSearchMcSummaryAssayListByNameRequest.builder().assayListName(…).build()`
- **Result**: `ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByNameError> hazardSearchMcSummaryAssayListByNameAsResult(HazardSearchMcSummaryAssayListByNameRequest request)`
- **Error**: `HazardSearchMcSummaryAssayListByNameException` holding `HazardSearchMcSummaryAssayListByNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchMcSummaryAssayListByNameRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcSummaryAssayListByNameRequest.kt` |
| `McSummaryAssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt` |
| `HazardSearchMcSummaryAssayListByNameError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByNameError.kt` |
| `HazardSearchMcSummaryAssayListByNameException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchMcSummaryByCichemId

- **Route**: `GET /hazard/targeted-assays/bioactivity/mc/summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `McSummarySearchResponse hazardSearchMcSummaryByCichemId(HazardSearchMcSummaryByCichemIdRequest request)`
  - builder: `HazardSearchMcSummaryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<McSummarySearchResponse, HazardSearchMcSummaryByCichemIdError> hazardSearchMcSummaryByCichemIdAsResult(HazardSearchMcSummaryByCichemIdRequest request)`
- **Error**: `HazardSearchMcSummaryByCichemIdException` holding `HazardSearchMcSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchMcSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcSummaryByCichemIdRequest.kt` |
| `McSummarySearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/McSummarySearchResponse.kt` |
| `HazardSearchMcSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryByCichemIdError.kt` |
| `HazardSearchMcSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


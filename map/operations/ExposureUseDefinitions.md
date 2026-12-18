<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureUseDefinitions — operations

Accessor: `client.exposureUseDefinitions()` · Async: `client.async().exposureUseDefinitions()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureUseDefinitions.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureUseDefinitions.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureListFunctionCategoryDefinition

- **Route**: `GET /exposure/use/functional/category-definitions`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `FunctionCategoryDefinitionListResponse exposureListFunctionCategoryDefinition(ExposureListFunctionCategoryDefinitionRequest request)`
  - builder: `ExposureListFunctionCategoryDefinitionRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<FunctionCategoryDefinitionListResponse, ExposureListFunctionCategoryDefinitionError> exposureListFunctionCategoryDefinitionAsResult(ExposureListFunctionCategoryDefinitionRequest request)`
- **Error**: `ExposureListFunctionCategoryDefinitionException` holding `ExposureListFunctionCategoryDefinitionError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListFunctionCategoryDefinitionRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListFunctionCategoryDefinitionRequest.kt` |
| `FunctionCategoryDefinitionListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/FunctionCategoryDefinitionListResponse.kt` |
| `ExposureListFunctionCategoryDefinitionError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListFunctionCategoryDefinitionError.kt` |
| `ExposureListFunctionCategoryDefinitionException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListFunctionCategoryDefinitionError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListListPresenceKeywordDefinition

- **Route**: `GET /exposure/use/list-presence/keyword-definitions`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ListPresenceKeywordDefinitionListResponse exposureListListPresenceKeywordDefinition(ExposureListListPresenceKeywordDefinitionRequest request)`
  - builder: `ExposureListListPresenceKeywordDefinitionRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ListPresenceKeywordDefinitionListResponse, ExposureListListPresenceKeywordDefinitionError> exposureListListPresenceKeywordDefinitionAsResult(ExposureListListPresenceKeywordDefinitionRequest request)`
- **Error**: `ExposureListListPresenceKeywordDefinitionException` holding `ExposureListListPresenceKeywordDefinitionError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListListPresenceKeywordDefinitionRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListListPresenceKeywordDefinitionRequest.kt` |
| `ListPresenceKeywordDefinitionListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceKeywordDefinitionListResponse.kt` |
| `ExposureListListPresenceKeywordDefinitionError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceKeywordDefinitionError.kt` |
| `ExposureListListPresenceKeywordDefinitionException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceKeywordDefinitionError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListPucDefinition

- **Route**: `GET /exposure/use/puc-definitions`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `PucDefinitionListResponse exposureListPucDefinition(ExposureListPucDefinitionRequest request)`
  - builder: `ExposureListPucDefinitionRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<PucDefinitionListResponse, ExposureListPucDefinitionError> exposureListPucDefinitionAsResult(ExposureListPucDefinitionRequest request)`
- **Error**: `ExposureListPucDefinitionException` holding `ExposureListPucDefinitionError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListPucDefinitionRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListPucDefinitionRequest.kt` |
| `PucDefinitionListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/PucDefinitionListResponse.kt` |
| `ExposureListPucDefinitionError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPucDefinitionError.kt` |
| `ExposureListPucDefinitionException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPucDefinitionError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchFunctionCategoryDefinitionByFunctionCategory

- **Route**: `GET /exposure/use/functional/category-definitions/search/by-function-category/{functionCategory}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `FunctionCategoryDefinitionDetailSearchResponse exposureSearchFunctionCategoryDefinitionByFunctionCategory(ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest request)`
  - builder: `ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest.builder().functionCategory(…).build()`
- **Result**: `ApiResult<FunctionCategoryDefinitionDetailSearchResponse, ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError> exposureSearchFunctionCategoryDefinitionByFunctionCategoryAsResult(ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest request)`
- **Error**: `ExposureSearchFunctionCategoryDefinitionByFunctionCategoryException` holding `ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest.kt` |
| `FunctionCategoryDefinitionDetailSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/FunctionCategoryDefinitionDetailSearchResponse.kt` |
| `ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.kt` |
| `ExposureSearchFunctionCategoryDefinitionByFunctionCategoryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchListPresenceKeywordDefinitionByKeyword

- **Route**: `GET /exposure/use/list-presence/keyword-definitions/search/by-keyword/{keyword}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ListPresenceKeywordDefinitionDetailSearchResponse exposureSearchListPresenceKeywordDefinitionByKeyword(ExposureSearchListPresenceKeywordDefinitionByKeywordRequest request)`
  - builder: `ExposureSearchListPresenceKeywordDefinitionByKeywordRequest.builder().keyword(…).build()`
- **Result**: `ApiResult<ListPresenceKeywordDefinitionDetailSearchResponse, ExposureSearchListPresenceKeywordDefinitionByKeywordError> exposureSearchListPresenceKeywordDefinitionByKeywordAsResult(ExposureSearchListPresenceKeywordDefinitionByKeywordRequest request)`
- **Error**: `ExposureSearchListPresenceKeywordDefinitionByKeywordException` holding `ExposureSearchListPresenceKeywordDefinitionByKeywordError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchListPresenceKeywordDefinitionByKeywordRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchListPresenceKeywordDefinitionByKeywordRequest.kt` |
| `ListPresenceKeywordDefinitionDetailSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceKeywordDefinitionDetailSearchResponse.kt` |
| `ExposureSearchListPresenceKeywordDefinitionByKeywordError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceKeywordDefinitionByKeywordError.kt` |
| `ExposureSearchListPresenceKeywordDefinitionByKeywordException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceKeywordDefinitionByKeywordError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchPucDefinitionByPucShort

- **Route**: `GET /exposure/use/puc-definitions/search/by-puc-short/{pucShort}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `PucDefinitionDetailSearchResponse exposureSearchPucDefinitionByPucShort(ExposureSearchPucDefinitionByPucShortRequest request)`
  - builder: `ExposureSearchPucDefinitionByPucShortRequest.builder().pucShort(…).build()`
- **Result**: `ApiResult<PucDefinitionDetailSearchResponse, ExposureSearchPucDefinitionByPucShortError> exposureSearchPucDefinitionByPucShortAsResult(ExposureSearchPucDefinitionByPucShortRequest request)`
- **Error**: `ExposureSearchPucDefinitionByPucShortException` holding `ExposureSearchPucDefinitionByPucShortError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchPucDefinitionByPucShortRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchPucDefinitionByPucShortRequest.kt` |
| `PucDefinitionDetailSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/PucDefinitionDetailSearchResponse.kt` |
| `ExposureSearchPucDefinitionByPucShortError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPucDefinitionByPucShortError.kt` |
| `ExposureSearchPucDefinitionByPucShortException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPucDefinitionByPucShortError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


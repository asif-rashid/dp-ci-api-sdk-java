<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardHtpp — operations

Accessor: `client.hazardHtpp()` · Async: `client.async().hazardHtpp()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardHtpp.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardHtpp.kt` · 9 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardBatchSearchHtppCategoryByCichemId

- **Route**: `POST /hazard/profiling/htpp/category/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HtppCategoryResponse> hazardBatchSearchHtppCategoryByCichemId(HazardBatchSearchHtppCategoryByCichemIdRequest request)`
  - builder: `HazardBatchSearchHtppCategoryByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<HtppCategoryResponse>, HazardBatchSearchHtppCategoryByCichemIdError> hazardBatchSearchHtppCategoryByCichemIdAsResult(HazardBatchSearchHtppCategoryByCichemIdRequest request)`
- **Error**: `HazardBatchSearchHtppCategoryByCichemIdException` holding `HazardBatchSearchHtppCategoryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchHtppCategoryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHtppCategoryByCichemIdRequest.kt` |
| `HtppCategoryBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryBatchRequest.kt` |
| `HtppCategoryResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryResponse.kt` |
| `HazardBatchSearchHtppCategoryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppCategoryByCichemIdError.kt` |
| `HazardBatchSearchHtppCategoryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppCategoryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardBatchSearchHtppFeatureByCichemId

- **Route**: `POST /hazard/profiling/htpp/feature/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HtppFeatureProjectionResponse> hazardBatchSearchHtppFeatureByCichemId(HazardBatchSearchHtppFeatureByCichemIdRequest request)`
  - builder: `HazardBatchSearchHtppFeatureByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<HtppFeatureProjectionResponse>, HazardBatchSearchHtppFeatureByCichemIdError> hazardBatchSearchHtppFeatureByCichemIdAsResult(HazardBatchSearchHtppFeatureByCichemIdRequest request)`
- **Error**: `HazardBatchSearchHtppFeatureByCichemIdException` holding `HazardBatchSearchHtppFeatureByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchHtppFeatureByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHtppFeatureByCichemIdRequest.kt` |
| `HtppFeatureProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/HtppFeatureProjection.kt` |
| `HtppFeatureBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/HtppFeatureBatchRequest.kt` |
| `HtppFeatureProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppFeatureProjectionResponse.kt` |
| `HazardBatchSearchHtppFeatureByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppFeatureByCichemIdError.kt` |
| `HazardBatchSearchHtppFeatureByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppFeatureByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardBatchSearchHtppPodByCichemId

- **Route**: `POST /hazard/profiling/htpp/pod/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HtppPodProjectionResponse> hazardBatchSearchHtppPodByCichemId(HazardBatchSearchHtppPodByCichemIdRequest request)`
  - builder: `HazardBatchSearchHtppPodByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<HtppPodProjectionResponse>, HazardBatchSearchHtppPodByCichemIdError> hazardBatchSearchHtppPodByCichemIdAsResult(HazardBatchSearchHtppPodByCichemIdRequest request)`
- **Error**: `HazardBatchSearchHtppPodByCichemIdException` holding `HazardBatchSearchHtppPodByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchHtppPodByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHtppPodByCichemIdRequest.kt` |
| `HtppPodProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/HtppPodProjection.kt` |
| `HtppPodBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/HtppPodBatchRequest.kt` |
| `HtppPodProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppPodProjectionResponse.kt` |
| `HazardBatchSearchHtppPodByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppPodByCichemIdError.kt` |
| `HazardBatchSearchHtppPodByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppPodByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListHtppCategory

- **Route**: `GET /hazard/profiling/htpp/category`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `HtppCategoryListResponse hazardListHtppCategory(HazardListHtppCategoryRequest request)`
  - builder: `HazardListHtppCategoryRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<HtppCategoryListResponse, HazardListHtppCategoryError> hazardListHtppCategoryAsResult(HazardListHtppCategoryRequest request)`
- **Error**: `HazardListHtppCategoryException` holding `HazardListHtppCategoryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListHtppCategoryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHtppCategoryRequest.kt` |
| `HtppCategoryListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryListResponse.kt` |
| `HazardListHtppCategoryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppCategoryError.kt` |
| `HazardListHtppCategoryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppCategoryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListHtppFeature

- **Route**: `GET /hazard/profiling/htpp/feature`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `HtppFeatureListResponse hazardListHtppFeature(HazardListHtppFeatureRequest request)`
  - builder: `HazardListHtppFeatureRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<HtppFeatureListResponse, HazardListHtppFeatureError> hazardListHtppFeatureAsResult(HazardListHtppFeatureRequest request)`
- **Error**: `HazardListHtppFeatureException` holding `HazardListHtppFeatureError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListHtppFeatureRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHtppFeatureRequest.kt` |
| `HtppFeatureListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HtppFeatureListResponse.kt` |
| `HazardListHtppFeatureError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppFeatureError.kt` |
| `HazardListHtppFeatureException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppFeatureError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListHtppPod

- **Route**: `GET /hazard/profiling/htpp/pod`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `HtppPodListResponse hazardListHtppPod(HazardListHtppPodRequest request)`
  - builder: `HazardListHtppPodRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<HtppPodListResponse, HazardListHtppPodError> hazardListHtppPodAsResult(HazardListHtppPodRequest request)`
- **Error**: `HazardListHtppPodException` holding `HazardListHtppPodError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListHtppPodRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHtppPodRequest.kt` |
| `HtppPodListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HtppPodListResponse.kt` |
| `HazardListHtppPodError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppPodError.kt` |
| `HazardListHtppPodException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppPodError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchHtppCategoryByCichemId

- **Route**: `GET /hazard/profiling/htpp/category/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HtppCategoryResponse> hazardSearchHtppCategoryByCichemId(HazardSearchHtppCategoryByCichemIdRequest request)`
  - builder: `HazardSearchHtppCategoryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<HtppCategoryResponse>, HazardSearchHtppCategoryByCichemIdError> hazardSearchHtppCategoryByCichemIdAsResult(HazardSearchHtppCategoryByCichemIdRequest request)`
- **Error**: `HazardSearchHtppCategoryByCichemIdException` holding `HazardSearchHtppCategoryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchHtppCategoryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHtppCategoryByCichemIdRequest.kt` |
| `HtppCategoryResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryResponse.kt` |
| `HazardSearchHtppCategoryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppCategoryByCichemIdError.kt` |
| `HazardSearchHtppCategoryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppCategoryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchHtppFeatureByCichemId

- **Route**: `GET /hazard/profiling/htpp/feature/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HtppFeatureProjectionResponse> hazardSearchHtppFeatureByCichemId(HazardSearchHtppFeatureByCichemIdRequest request)`
  - builder: `HazardSearchHtppFeatureByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<HtppFeatureProjectionResponse>, HazardSearchHtppFeatureByCichemIdError> hazardSearchHtppFeatureByCichemIdAsResult(HazardSearchHtppFeatureByCichemIdRequest request)`
- **Error**: `HazardSearchHtppFeatureByCichemIdException` holding `HazardSearchHtppFeatureByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchHtppFeatureByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHtppFeatureByCichemIdRequest.kt` |
| `HtppFeatureProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/HtppFeatureProjection.kt` |
| `HtppFeatureProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppFeatureProjectionResponse.kt` |
| `HazardSearchHtppFeatureByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppFeatureByCichemIdError.kt` |
| `HazardSearchHtppFeatureByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppFeatureByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchHtppPodByCichemId

- **Route**: `GET /hazard/profiling/htpp/pod/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HtppPodProjectionResponse> hazardSearchHtppPodByCichemId(HazardSearchHtppPodByCichemIdRequest request)`
  - builder: `HazardSearchHtppPodByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<HtppPodProjectionResponse>, HazardSearchHtppPodByCichemIdError> hazardSearchHtppPodByCichemIdAsResult(HazardSearchHtppPodByCichemIdRequest request)`
- **Error**: `HazardSearchHtppPodByCichemIdException` holding `HazardSearchHtppPodByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchHtppPodByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHtppPodByCichemIdRequest.kt` |
| `HtppPodProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/HtppPodProjection.kt` |
| `HtppPodProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppPodProjectionResponse.kt` |
| `HazardSearchHtppPodByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppPodByCichemIdError.kt` |
| `HazardSearchHtppPodByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppPodByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureProducts — operations

Accessor: `client.exposureProducts()` · Async: `client.async().exposureProducts()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureProducts.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureProducts.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchProductCategoryByCichemId

- **Route**: `POST /exposure/use/product/category/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ProductCategoryFullSearchResponse exposureBatchSearchProductCategoryByCichemId(ExposureBatchSearchProductCategoryByCichemIdRequest request)`
  - builder: `ExposureBatchSearchProductCategoryByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<ProductCategoryFullSearchResponse, ExposureBatchSearchProductCategoryByCichemIdError> exposureBatchSearchProductCategoryByCichemIdAsResult(ExposureBatchSearchProductCategoryByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchProductCategoryByCichemIdException` holding `ExposureBatchSearchProductCategoryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchProductCategoryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchProductCategoryByCichemIdRequest.kt` |
| `ProductCategoryBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryBatchRequest.kt` |
| `ProductCategoryFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryFullSearchResponse.kt` |
| `ExposureBatchSearchProductCategoryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCategoryByCichemIdError.kt` |
| `ExposureBatchSearchProductCategoryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCategoryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchProductCompositionByCichemId

- **Route**: `POST /exposure/use/product/composition/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ProductCompositionFullSearchResponse exposureBatchSearchProductCompositionByCichemId(ExposureBatchSearchProductCompositionByCichemIdRequest request)`
  - builder: `ExposureBatchSearchProductCompositionByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<ProductCompositionFullSearchResponse, ExposureBatchSearchProductCompositionByCichemIdError> exposureBatchSearchProductCompositionByCichemIdAsResult(ExposureBatchSearchProductCompositionByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchProductCompositionByCichemIdException` holding `ExposureBatchSearchProductCompositionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchProductCompositionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchProductCompositionByCichemIdRequest.kt` |
| `ProductCompositionBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionBatchRequest.kt` |
| `ProductCompositionFullSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionFullSearchResponse.kt` |
| `ExposureBatchSearchProductCompositionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCompositionByCichemIdError.kt` |
| `ExposureBatchSearchProductCompositionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCompositionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListProductCategory

- **Route**: `GET /exposure/use/product/category`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ProductCategoryListResponse exposureListProductCategory(ExposureListProductCategoryRequest request)`
  - builder: `ExposureListProductCategoryRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ProductCategoryListResponse, ExposureListProductCategoryError> exposureListProductCategoryAsResult(ExposureListProductCategoryRequest request)`
- **Error**: `ExposureListProductCategoryException` holding `ExposureListProductCategoryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListProductCategoryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListProductCategoryRequest.kt` |
| `ProductCategoryListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryListResponse.kt` |
| `ExposureListProductCategoryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCategoryError.kt` |
| `ExposureListProductCategoryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCategoryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListProductComposition

- **Route**: `GET /exposure/use/product/composition`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ProductCompositionListResponse exposureListProductComposition(ExposureListProductCompositionRequest request)`
  - builder: `ExposureListProductCompositionRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ProductCompositionListResponse, ExposureListProductCompositionError> exposureListProductCompositionAsResult(ExposureListProductCompositionRequest request)`
- **Error**: `ExposureListProductCompositionException` holding `ExposureListProductCompositionError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListProductCompositionRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListProductCompositionRequest.kt` |
| `ProductCompositionListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionListResponse.kt` |
| `ExposureListProductCompositionError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCompositionError.kt` |
| `ExposureListProductCompositionException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCompositionError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchProductCategoryByCichemId

- **Route**: `GET /exposure/use/product/category/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ProductCategoryResponse exposureSearchProductCategoryByCichemId(ExposureSearchProductCategoryByCichemIdRequest request)`
  - builder: `ExposureSearchProductCategoryByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ProductCategoryResponse, ExposureSearchProductCategoryByCichemIdError> exposureSearchProductCategoryByCichemIdAsResult(ExposureSearchProductCategoryByCichemIdRequest request)`
- **Error**: `ExposureSearchProductCategoryByCichemIdException` holding `ExposureSearchProductCategoryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchProductCategoryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchProductCategoryByCichemIdRequest.kt` |
| `ProductCategoryResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryResponse.kt` |
| `ExposureSearchProductCategoryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCategoryByCichemIdError.kt` |
| `ExposureSearchProductCategoryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCategoryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureSearchProductCompositionByCichemId

- **Route**: `GET /exposure/use/product/composition/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ProductCompositionResponse exposureSearchProductCompositionByCichemId(ExposureSearchProductCompositionByCichemIdRequest request)`
  - builder: `ExposureSearchProductCompositionByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ProductCompositionResponse, ExposureSearchProductCompositionByCichemIdError> exposureSearchProductCompositionByCichemIdAsResult(ExposureSearchProductCompositionByCichemIdRequest request)`
- **Error**: `ExposureSearchProductCompositionByCichemIdException` holding `ExposureSearchProductCompositionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureSearchProductCompositionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchProductCompositionByCichemIdRequest.kt` |
| `ProductCompositionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionResponse.kt` |
| `ExposureSearchProductCompositionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCompositionByCichemIdError.kt` |
| `ExposureSearchProductCompositionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCompositionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


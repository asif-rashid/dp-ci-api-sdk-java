<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalCollections — operations

Accessor: `client.chemicalCollections()` · Async: `client.async().chemicalCollections()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ChemicalCollections.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalCollections.kt` · 9 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### chemicalBatchSearchCollectionById

- **Route**: `POST /chemical/collections/search/by-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalCollectionFullResponse chemicalBatchSearchCollectionById(ChemicalBatchSearchCollectionByIdRequest request)`
  - builder: `ChemicalBatchSearchCollectionByIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<ChemicalCollectionFullResponse, ChemicalBatchSearchCollectionByIdError> chemicalBatchSearchCollectionByIdAsResult(ChemicalBatchSearchCollectionByIdRequest request)`
- **Error**: `ChemicalBatchSearchCollectionByIdException` holding `ChemicalBatchSearchCollectionByIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalBatchSearchCollectionByIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchCollectionByIdRequest.kt` |
| `ChemicalCollectionByIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionByIdRequest.kt` |
| `ChemicalCollectionFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt` |
| `ChemicalBatchSearchCollectionByIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByIdError.kt` |
| `ChemicalBatchSearchCollectionByIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalBatchSearchCollectionByName

- **Route**: `POST /chemical/collections/search/by-name`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalCollectionFullResponse chemicalBatchSearchCollectionByName(ChemicalBatchSearchCollectionByNameRequest request)`
  - builder: `ChemicalBatchSearchCollectionByNameRequest.builder().body(…).build()`
- **Result**: `ApiResult<ChemicalCollectionFullResponse, ChemicalBatchSearchCollectionByNameError> chemicalBatchSearchCollectionByNameAsResult(ChemicalBatchSearchCollectionByNameRequest request)`
- **Error**: `ChemicalBatchSearchCollectionByNameException` holding `ChemicalBatchSearchCollectionByNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalBatchSearchCollectionByNameRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchCollectionByNameRequest.kt` |
| `ChemicalCollectionByNameRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionByNameRequest.kt` |
| `ChemicalCollectionFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt` |
| `ChemicalBatchSearchCollectionByNameError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByNameError.kt` |
| `ChemicalBatchSearchCollectionByNameException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalBatchSearchCollectionChemicalByCollectionGroups

- **Route**: `POST /chemical/collection/chemicals/integrate`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<CollectionChemicalIntegrateResponse> chemicalBatchSearchCollectionChemicalByCollectionGroups(ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest request)`
  - builder: `ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<CollectionChemicalIntegrateResponse>, ChemicalBatchSearchCollectionChemicalByCollectionGroupsError> chemicalBatchSearchCollectionChemicalByCollectionGroupsAsResult(ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest request)`
- **Error**: `ChemicalBatchSearchCollectionChemicalByCollectionGroupsException` holding `ChemicalBatchSearchCollectionChemicalByCollectionGroupsError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest.kt` |
| `CollectionChemicalIntegrateRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/CollectionChemicalIntegrateRequest.kt` |
| `CollectionChemicalIntegrateResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CollectionChemicalIntegrateResponse.kt` |
| `ChemicalBatchSearchCollectionChemicalByCollectionGroupsError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.kt` |
| `ChemicalBatchSearchCollectionChemicalByCollectionGroupsException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalGetCollectionById

- **Route**: `GET /chemical/collections/search/by-id/{id}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalCollectionFullResponse chemicalGetCollectionById(ChemicalGetCollectionByIdRequest request)`
  - builder: `ChemicalGetCollectionByIdRequest.builder().id(…).build()`
- **Result**: `ApiResult<ChemicalCollectionFullResponse, ChemicalGetCollectionByIdError> chemicalGetCollectionByIdAsResult(ChemicalGetCollectionByIdRequest request)`
- **Error**: `ChemicalGetCollectionByIdException` holding `ChemicalGetCollectionByIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalGetCollectionByIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalGetCollectionByIdRequest.kt` |
| `ChemicalCollectionFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt` |
| `ChemicalGetCollectionByIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetCollectionByIdError.kt` |
| `ChemicalGetCollectionByIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetCollectionByIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalListCollection

- **Route**: `GET /chemical/collections`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalCollectionsResponse chemicalListCollection(ChemicalListCollectionRequest request)`
  - builder: `ChemicalListCollectionRequest.builder().build()`
  - optional: `.projection(…)` · `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ChemicalCollectionsResponse, ChemicalListCollectionError> chemicalListCollectionAsResult(ChemicalListCollectionRequest request)`
- **Error**: `ChemicalListCollectionException` holding `ChemicalListCollectionError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalListCollectionRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalListCollectionRequest.kt` |
| `CollectionCatalogProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/CollectionCatalogProjection.kt` |
| `ChemicalCollectionsResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/anyof/ChemicalCollectionsResponse.kt` |
| `ChemicalListCollectionError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionError.kt` |
| `ChemicalListCollectionException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalListCollectionChemical

- **Route**: `GET /chemical/collection/chemicals`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CollectionChemicalListResponse chemicalListCollectionChemical(ChemicalListCollectionChemicalRequest request)`
  - builder: `ChemicalListCollectionChemicalRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<CollectionChemicalListResponse, ChemicalListCollectionChemicalError> chemicalListCollectionChemicalAsResult(ChemicalListCollectionChemicalRequest request)`
- **Error**: `ChemicalListCollectionChemicalException` holding `ChemicalListCollectionChemicalError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalListCollectionChemicalRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalListCollectionChemicalRequest.kt` |
| `CollectionChemicalListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CollectionChemicalListResponse.kt` |
| `ChemicalListCollectionChemicalError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionChemicalError.kt` |
| `ChemicalListCollectionChemicalException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionChemicalError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalSearchCollectionByName

- **Route**: `GET /chemical/collections/search/by-name/{name}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalCollectionFullResponse chemicalSearchCollectionByName(ChemicalSearchCollectionByNameRequest request)`
  - builder: `ChemicalSearchCollectionByNameRequest.builder().name(…).build()`
- **Result**: `ApiResult<ChemicalCollectionFullResponse, ChemicalSearchCollectionByNameError> chemicalSearchCollectionByNameAsResult(ChemicalSearchCollectionByNameRequest request)`
- **Error**: `ChemicalSearchCollectionByNameException` holding `ChemicalSearchCollectionByNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalSearchCollectionByNameRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchCollectionByNameRequest.kt` |
| `ChemicalCollectionFullResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt` |
| `ChemicalSearchCollectionByNameError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionByNameError.kt` |
| `ChemicalSearchCollectionByNameException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionByNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalSearchCollectionChemicalByCichemId

- **Route**: `GET /chemical/collection/chemicals/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<CollectionChemicalByCichemResponse> chemicalSearchCollectionChemicalByCichemId(ChemicalSearchCollectionChemicalByCichemIdRequest request)`
  - builder: `ChemicalSearchCollectionChemicalByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<CollectionChemicalByCichemResponse>, ChemicalSearchCollectionChemicalByCichemIdError> chemicalSearchCollectionChemicalByCichemIdAsResult(ChemicalSearchCollectionChemicalByCichemIdRequest request)`
- **Error**: `ChemicalSearchCollectionChemicalByCichemIdException` holding `ChemicalSearchCollectionChemicalByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalSearchCollectionChemicalByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchCollectionChemicalByCichemIdRequest.kt` |
| `CollectionChemicalByCichemProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/CollectionChemicalByCichemProjection.kt` |
| `CollectionChemicalByCichemResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/CollectionChemicalByCichemResponse.kt` |
| `ChemicalSearchCollectionChemicalByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCichemIdError.kt` |
| `ChemicalSearchCollectionChemicalByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalSearchCollectionChemicalByCollectionId

- **Route**: `GET /chemical/collection/chemicals/search/by-collection-id/{collectionId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<CollectionChemicalByCollectionResponse> chemicalSearchCollectionChemicalByCollectionId(ChemicalSearchCollectionChemicalByCollectionIdRequest request)`
  - builder: `ChemicalSearchCollectionChemicalByCollectionIdRequest.builder().collectionId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<CollectionChemicalByCollectionResponse>, ChemicalSearchCollectionChemicalByCollectionIdError> chemicalSearchCollectionChemicalByCollectionIdAsResult(ChemicalSearchCollectionChemicalByCollectionIdRequest request)`
- **Error**: `ChemicalSearchCollectionChemicalByCollectionIdException` holding `ChemicalSearchCollectionChemicalByCollectionIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalSearchCollectionChemicalByCollectionIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchCollectionChemicalByCollectionIdRequest.kt` |
| `CollectionChemicalByCollectionProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/CollectionChemicalByCollectionProjection.kt` |
| `CollectionChemicalByCollectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/CollectionChemicalByCollectionResponse.kt` |
| `ChemicalSearchCollectionChemicalByCollectionIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCollectionIdError.kt` |
| `ChemicalSearchCollectionChemicalByCollectionIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCollectionIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


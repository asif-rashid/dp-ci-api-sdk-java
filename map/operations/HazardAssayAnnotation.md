<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardAssayAnnotation — operations

Accessor: `client.hazardAssayAnnotation()` · Async: `client.async().hazardAssayAnnotation()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardAssayAnnotation.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssayAnnotation.kt` · 9 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardListAssayAnnotation

- **Route**: `GET /hazard/targeted-assays/assay-annotation`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssayAnnotationListResponse hazardListAssayAnnotation(HazardListAssayAnnotationRequest request)`
  - builder: `HazardListAssayAnnotationRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<AssayAnnotationListResponse, HazardListAssayAnnotationError> hazardListAssayAnnotationAsResult(HazardListAssayAnnotationRequest request)`
- **Error**: `HazardListAssayAnnotationException` holding `HazardListAssayAnnotationError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListAssayAnnotationRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListAssayAnnotationRequest.kt` |
| `AssayAnnotationListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationListResponse.kt` |
| `HazardListAssayAnnotationError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayAnnotationError.kt` |
| `HazardListAssayAnnotationException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayAnnotationError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListAssayList

- **Route**: `GET /hazard/targeted-assays/assay-lists`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssayListListResponse hazardListAssayList(HazardListAssayListRequest request)`
  - builder: `HazardListAssayListRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<AssayListListResponse, HazardListAssayListError> hazardListAssayListAsResult(HazardListAssayListRequest request)`
- **Error**: `HazardListAssayListException` holding `HazardListAssayListError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListAssayListRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListAssayListRequest.kt` |
| `AssayListListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssayListListResponse.kt` |
| `HazardListAssayListError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayListError.kt` |
| `HazardListAssayListException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayListError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchAssayAnnotationByAeid

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssayAnnotationSearchResponse hazardSearchAssayAnnotationByAeid(HazardSearchAssayAnnotationByAeidRequest request)`
  - builder: `HazardSearchAssayAnnotationByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByAeidError> hazardSearchAssayAnnotationByAeidAsResult(HazardSearchAssayAnnotationByAeidRequest request)`
- **Error**: `HazardSearchAssayAnnotationByAeidException` holding `HazardSearchAssayAnnotationByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchAssayAnnotationByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByAeidRequest.kt` |
| `AssayAnnotationSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt` |
| `HazardSearchAssayAnnotationByAeidError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAeidError.kt` |
| `HazardSearchAssayAnnotationByAeidException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchAssayAnnotationByAssayName

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-assay-name/{assayName}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssayAnnotationSearchResponse hazardSearchAssayAnnotationByAssayName(HazardSearchAssayAnnotationByAssayNameRequest request)`
  - builder: `HazardSearchAssayAnnotationByAssayNameRequest.builder().assayName(…).build()`
- **Result**: `ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByAssayNameError> hazardSearchAssayAnnotationByAssayNameAsResult(HazardSearchAssayAnnotationByAssayNameRequest request)`
- **Error**: `HazardSearchAssayAnnotationByAssayNameException` holding `HazardSearchAssayAnnotationByAssayNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchAssayAnnotationByAssayNameRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByAssayNameRequest.kt` |
| `AssayAnnotationSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt` |
| `HazardSearchAssayAnnotationByAssayNameError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAssayNameError.kt` |
| `HazardSearchAssayAnnotationByAssayNameException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAssayNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchAssayAnnotationByNcbiTaxonId

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-ncbi-taxon-id/{ncbiTaxonId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssayAnnotationSearchResponse hazardSearchAssayAnnotationByNcbiTaxonId(HazardSearchAssayAnnotationByNcbiTaxonIdRequest request)`
  - builder: `HazardSearchAssayAnnotationByNcbiTaxonIdRequest.builder().ncbiTaxonId(…).build()`
- **Result**: `ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByNcbiTaxonIdError> hazardSearchAssayAnnotationByNcbiTaxonIdAsResult(HazardSearchAssayAnnotationByNcbiTaxonIdRequest request)`
- **Error**: `HazardSearchAssayAnnotationByNcbiTaxonIdException` holding `HazardSearchAssayAnnotationByNcbiTaxonIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchAssayAnnotationByNcbiTaxonIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByNcbiTaxonIdRequest.kt` |
| `AssayAnnotationSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt` |
| `HazardSearchAssayAnnotationByNcbiTaxonIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByNcbiTaxonIdError.kt` |
| `HazardSearchAssayAnnotationByNcbiTaxonIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByNcbiTaxonIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchAssayAnnotationByOfficialSymbol

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-official-symbol/{symbol}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssayAnnotationSearchResponse hazardSearchAssayAnnotationByOfficialSymbol(HazardSearchAssayAnnotationByOfficialSymbolRequest request)`
  - builder: `HazardSearchAssayAnnotationByOfficialSymbolRequest.builder().symbol(…).build()`
- **Result**: `ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByOfficialSymbolError> hazardSearchAssayAnnotationByOfficialSymbolAsResult(HazardSearchAssayAnnotationByOfficialSymbolRequest request)`
- **Error**: `HazardSearchAssayAnnotationByOfficialSymbolException` holding `HazardSearchAssayAnnotationByOfficialSymbolError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchAssayAnnotationByOfficialSymbolRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByOfficialSymbolRequest.kt` |
| `AssayAnnotationSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt` |
| `HazardSearchAssayAnnotationByOfficialSymbolError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByOfficialSymbolError.kt` |
| `HazardSearchAssayAnnotationByOfficialSymbolException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByOfficialSymbolError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchAssayAnnotationByTissue

- **Route**: `GET /hazard/targeted-assays/assay-annotation/search/by-tissue/{tissue}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssayAnnotationSearchResponse hazardSearchAssayAnnotationByTissue(HazardSearchAssayAnnotationByTissueRequest request)`
  - builder: `HazardSearchAssayAnnotationByTissueRequest.builder().tissue(…).build()`
- **Result**: `ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByTissueError> hazardSearchAssayAnnotationByTissueAsResult(HazardSearchAssayAnnotationByTissueRequest request)`
- **Error**: `HazardSearchAssayAnnotationByTissueException` holding `HazardSearchAssayAnnotationByTissueError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchAssayAnnotationByTissueRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByTissueRequest.kt` |
| `AssayAnnotationSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt` |
| `HazardSearchAssayAnnotationByTissueError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByTissueError.kt` |
| `HazardSearchAssayAnnotationByTissueException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByTissueError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchAssayListByAeid

- **Route**: `GET /hazard/targeted-assays/assay-lists/search/by-aeid/{aeid}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssayListSearchResponse hazardSearchAssayListByAeid(HazardSearchAssayListByAeidRequest request)`
  - builder: `HazardSearchAssayListByAeidRequest.builder().aeid(…).build()`
- **Result**: `ApiResult<AssayListSearchResponse, HazardSearchAssayListByAeidError> hazardSearchAssayListByAeidAsResult(HazardSearchAssayListByAeidRequest request)`
- **Error**: `HazardSearchAssayListByAeidException` holding `HazardSearchAssayListByAeidError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchAssayListByAeidRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayListByAeidRequest.kt` |
| `AssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssayListSearchResponse.kt` |
| `HazardSearchAssayListByAeidError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByAeidError.kt` |
| `HazardSearchAssayListByAeidException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByAeidError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchAssayListByName

- **Route**: `GET /hazard/targeted-assays/assay-lists/search/by-name/{name}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssayListSearchResponse hazardSearchAssayListByName(HazardSearchAssayListByNameRequest request)`
  - builder: `HazardSearchAssayListByNameRequest.builder().name(…).build()`
- **Result**: `ApiResult<AssayListSearchResponse, HazardSearchAssayListByNameError> hazardSearchAssayListByNameAsResult(HazardSearchAssayListByNameRequest request)`
- **Error**: `HazardSearchAssayListByNameException` holding `HazardSearchAssayListByNameError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchAssayListByNameRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayListByNameRequest.kt` |
| `AssayListSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssayListSearchResponse.kt` |
| `HazardSearchAssayListByNameError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByNameError.kt` |
| `HazardSearchAssayListByNameException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByNameError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


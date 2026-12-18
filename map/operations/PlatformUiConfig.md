<!-- Generated file — do not edit; regenerated with the SDK. -->

# PlatformUiConfig — operations

Accessor: `client.platformUiConfig()` · Async: `client.async().platformUiConfig()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/PlatformUiConfig.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncPlatformUiConfig.kt` · 5 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### createColumns

- **Route**: `POST /ui-config/grid/{gridKey}/columns`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<GridColumnCreatedResponse> createColumns(CreateColumnsRequest request)`
  - builder: `CreateColumnsRequest.builder().gridKey(…).body(…).build()`
- **Result**: `ApiResult<List<GridColumnCreatedResponse>, CreateColumnsError> createColumnsAsResult(CreateColumnsRequest request)`
- **Error**: `CreateColumnsException` holding `CreateColumnsError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 404, 409, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreateColumnsRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/CreateColumnsRequest.kt` |
| `GridColumnConfigRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/GridColumnConfigRequest.kt` |
| `GridColumnCreatedResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/GridColumnCreatedResponse.kt` |
| `CreateColumnsError` | `src/main/kotlin/com/chemicalinsightsapi/errors/CreateColumnsError.kt` |
| `CreateColumnsException` | `src/main/kotlin/com/chemicalinsightsapi/errors/CreateColumnsError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### createGrid

- **Route**: `POST /ui-config/grid`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `GridConfigResponse createGrid(CreateGridRequest request)`
  - builder: `CreateGridRequest.builder().body(…).build()`
- **Result**: `ApiResult<GridConfigResponse, CreateGridError> createGridAsResult(CreateGridRequest request)`
- **Error**: `CreateGridException` holding `CreateGridError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 409, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `CreateGridRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/CreateGridRequest.kt` |
| `GridConfigRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/GridConfigRequest.kt` |
| `GridConfigResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/GridConfigResponse.kt` |
| `CreateGridError` | `src/main/kotlin/com/chemicalinsightsapi/errors/CreateGridError.kt` |
| `CreateGridException` | `src/main/kotlin/com/chemicalinsightsapi/errors/CreateGridError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### getAllHelpContent

- **Route**: `GET /ui-config/help-content`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<HelpContentResponse> getAllHelpContent()`
- **Result**: `ApiResult<List<HelpContentResponse>, GetAllHelpContentError> getAllHelpContentAsResult()`
- **Error**: `GetAllHelpContentException` holding `GetAllHelpContentError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HelpContentResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HelpContentResponse.kt` |
| `GetAllHelpContentError` | `src/main/kotlin/com/chemicalinsightsapi/errors/GetAllHelpContentError.kt` |
| `GetAllHelpContentException` | `src/main/kotlin/com/chemicalinsightsapi/errors/GetAllHelpContentError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### getAllLinkSpecs

- **Route**: `GET /ui-config/link-specs`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `List<LinkSpecResponse> getAllLinkSpecs()`
- **Result**: `ApiResult<List<LinkSpecResponse>, GetAllLinkSpecsError> getAllLinkSpecsAsResult()`
- **Error**: `GetAllLinkSpecsException` holding `GetAllLinkSpecsError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `LinkSpecResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/LinkSpecResponse.kt` |
| `GetAllLinkSpecsError` | `src/main/kotlin/com/chemicalinsightsapi/errors/GetAllLinkSpecsError.kt` |
| `GetAllLinkSpecsException` | `src/main/kotlin/com/chemicalinsightsapi/errors/GetAllLinkSpecsError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### getByGridKey

- **Route**: `GET /ui-config/grid/search/by-grid-key/{gridKey}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `GridConfigResponse getByGridKey(GetByGridKeyRequest request)`
  - builder: `GetByGridKeyRequest.builder().gridKey(…).build()`
- **Result**: `ApiResult<GridConfigResponse, GetByGridKeyError> getByGridKeyAsResult(GetByGridKeyRequest request)`
- **Error**: `GetByGridKeyException` holding `GetByGridKeyError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `GetByGridKeyRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/GetByGridKeyRequest.kt` |
| `GridConfigResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/GridConfigResponse.kt` |
| `GetByGridKeyError` | `src/main/kotlin/com/chemicalinsightsapi/errors/GetByGridKeyError.kt` |
| `GetByGridKeyException` | `src/main/kotlin/com/chemicalinsightsapi/errors/GetByGridKeyError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


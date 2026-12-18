<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalSearch — operations

Accessor: `client.chemicalSearch()` · Async: `client.async().chemicalSearch()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ChemicalSearch.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalSearch.kt` · 4 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### chemicalBatchSearchChemicalByEqual

- **Route**: `POST /chemical/search/equal`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ChemicalBatchSearchResponse> chemicalBatchSearchChemicalByEqual(ChemicalBatchSearchChemicalByEqualRequest request)`
  - builder: `ChemicalBatchSearchChemicalByEqualRequest.builder().body(…).build()`
- **Result**: `ApiResult<List<ChemicalBatchSearchResponse>, ChemicalBatchSearchChemicalByEqualError> chemicalBatchSearchChemicalByEqualAsResult(ChemicalBatchSearchChemicalByEqualRequest request)`
- **Error**: `ChemicalBatchSearchChemicalByEqualException` holding `ChemicalBatchSearchChemicalByEqualError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalBatchSearchChemicalByEqualRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchChemicalByEqualRequest.kt` |
| `ChemicalBatchSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalBatchSearchResponse.kt` |
| `ChemicalBatchSearchChemicalByEqualError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchChemicalByEqualError.kt` |
| `ChemicalBatchSearchChemicalByEqualException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchChemicalByEqualError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalSearchChemicalByContain

- **Route**: `GET /chemical/search/contain/{word}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalSearchStandardSearchResponse chemicalSearchChemicalByContain(ChemicalSearchChemicalByContainRequest request)`
  - builder: `ChemicalSearchChemicalByContainRequest.builder().word(…).build()`
- **Result**: `ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByContainError> chemicalSearchChemicalByContainAsResult(ChemicalSearchChemicalByContainRequest request)`
- **Error**: `ChemicalSearchChemicalByContainException` holding `ChemicalSearchChemicalByContainError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalSearchChemicalByContainRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchChemicalByContainRequest.kt` |
| `ChemicalSearchStandardSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt` |
| `ChemicalSearchChemicalByContainError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByContainError.kt` |
| `ChemicalSearchChemicalByContainException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByContainError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalSearchChemicalByEqual

- **Route**: `GET /chemical/search/equal/{word}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalSearchStandardSearchResponse chemicalSearchChemicalByEqual(ChemicalSearchChemicalByEqualRequest request)`
  - builder: `ChemicalSearchChemicalByEqualRequest.builder().word(…).build()`
- **Result**: `ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByEqualError> chemicalSearchChemicalByEqualAsResult(ChemicalSearchChemicalByEqualRequest request)`
- **Error**: `ChemicalSearchChemicalByEqualException` holding `ChemicalSearchChemicalByEqualError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalSearchChemicalByEqualRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchChemicalByEqualRequest.kt` |
| `ChemicalSearchStandardSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt` |
| `ChemicalSearchChemicalByEqualError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByEqualError.kt` |
| `ChemicalSearchChemicalByEqualException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByEqualError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalSearchChemicalByStartWith

- **Route**: `GET /chemical/search/start-with/{word}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalSearchStandardSearchResponse chemicalSearchChemicalByStartWith(ChemicalSearchChemicalByStartWithRequest request)`
  - builder: `ChemicalSearchChemicalByStartWithRequest.builder().word(…).build()`
  - optional: `.top(…)`
- **Result**: `ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByStartWithError> chemicalSearchChemicalByStartWithAsResult(ChemicalSearchChemicalByStartWithRequest request)`
- **Error**: `ChemicalSearchChemicalByStartWithException` holding `ChemicalSearchChemicalByStartWithError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalSearchChemicalByStartWithRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchChemicalByStartWithRequest.kt` |
| `ChemicalSearchStandardSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt` |
| `ChemicalSearchChemicalByStartWithError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByStartWithError.kt` |
| `ChemicalSearchChemicalByStartWithException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByStartWithError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


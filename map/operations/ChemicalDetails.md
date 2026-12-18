<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalDetails — operations

Accessor: `client.chemicalDetails()` · Async: `client.async().chemicalDetails()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ChemicalDetails.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalDetails.kt` · 3 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### chemicalBatchSearchDetailByCichemId

- **Route**: `POST /chemical/details/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalDetailLookupResponse chemicalBatchSearchDetailByCichemId(ChemicalBatchSearchDetailByCichemIdRequest request)`
  - builder: `ChemicalBatchSearchDetailByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<ChemicalDetailLookupResponse, ChemicalBatchSearchDetailByCichemIdError> chemicalBatchSearchDetailByCichemIdAsResult(ChemicalBatchSearchDetailByCichemIdRequest request)`
- **Error**: `ChemicalBatchSearchDetailByCichemIdException` holding `ChemicalBatchSearchDetailByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalBatchSearchDetailByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchDetailByCichemIdRequest.kt` |
| `ChemicalDetailByCichemIdBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailByCichemIdBatchRequest.kt` |
| `ChemicalDetailLookupResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailLookupResponse.kt` |
| `ChemicalBatchSearchDetailByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchDetailByCichemIdError.kt` |
| `ChemicalBatchSearchDetailByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchDetailByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalListDetail

- **Route**: `GET /chemical/details`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalDetailListResponse chemicalListDetail(ChemicalListDetailRequest request)`
  - builder: `ChemicalListDetailRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ChemicalDetailListResponse, ChemicalListDetailError> chemicalListDetailAsResult(ChemicalListDetailRequest request)`
- **Error**: `ChemicalListDetailException` holding `ChemicalListDetailError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalListDetailRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalListDetailRequest.kt` |
| `ChemicalDetailListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailListResponse.kt` |
| `ChemicalListDetailError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListDetailError.kt` |
| `ChemicalListDetailException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListDetailError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalSearchDetailByCichemId

- **Route**: `GET /chemical/details/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalDetailLookupResponse chemicalSearchDetailByCichemId(ChemicalSearchDetailByCichemIdRequest request)`
  - builder: `ChemicalSearchDetailByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<ChemicalDetailLookupResponse, ChemicalSearchDetailByCichemIdError> chemicalSearchDetailByCichemIdAsResult(ChemicalSearchDetailByCichemIdRequest request)`
- **Error**: `ChemicalSearchDetailByCichemIdException` holding `ChemicalSearchDetailByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalSearchDetailByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchDetailByCichemIdRequest.kt` |
| `ChemicalDetailLookupResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailLookupResponse.kt` |
| `ChemicalSearchDetailByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchDetailByCichemIdError.kt` |
| `ChemicalSearchDetailByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchDetailByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


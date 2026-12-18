<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalIdentifiers — operations

Accessor: `client.chemicalIdentifiers()` · Async: `client.async().chemicalIdentifiers()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ChemicalIdentifiers.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalIdentifiers.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### chemicalSearchIdentifierByCichemId

- **Route**: `GET /chemical/identifiers/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ChemicalIdentifierResponse> chemicalSearchIdentifierByCichemId(ChemicalSearchIdentifierByCichemIdRequest request)`
  - builder: `ChemicalSearchIdentifierByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<ChemicalIdentifierResponse>, ChemicalSearchIdentifierByCichemIdError> chemicalSearchIdentifierByCichemIdAsResult(ChemicalSearchIdentifierByCichemIdRequest request)`
- **Error**: `ChemicalSearchIdentifierByCichemIdException` holding `ChemicalSearchIdentifierByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalSearchIdentifierByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchIdentifierByCichemIdRequest.kt` |
| `ChemicalIdentifierProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/ChemicalIdentifierProjection.kt` |
| `ChemicalIdentifierResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/ChemicalIdentifierResponse.kt` |
| `ChemicalSearchIdentifierByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchIdentifierByCichemIdError.kt` |
| `ChemicalSearchIdentifierByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchIdentifierByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalReferenceData — operations

Accessor: `client.chemicalReferenceData()` · Async: `client.async().chemicalReferenceData()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ChemicalReferenceData.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalReferenceData.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### chemicalListIdentifierType

- **Route**: `GET /chemical/identifier-types`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<IdentifierTypeResponse> chemicalListIdentifierType()`
- **Result**: `ApiResult<List<IdentifierTypeResponse>, ChemicalListIdentifierTypeError> chemicalListIdentifierTypeAsResult()`
- **Error**: `ChemicalListIdentifierTypeException` holding `ChemicalListIdentifierTypeError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `IdentifierTypeResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/IdentifierTypeResponse.kt` |
| `ChemicalListIdentifierTypeError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListIdentifierTypeError.kt` |
| `ChemicalListIdentifierTypeException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListIdentifierTypeError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalListQcLevel

- **Route**: `GET /chemical/qc-level`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<QcLevelResponse> chemicalListQcLevel()`
- **Result**: `ApiResult<List<QcLevelResponse>, ChemicalListQcLevelError> chemicalListQcLevelAsResult()`
- **Error**: `ChemicalListQcLevelException` holding `ChemicalListQcLevelError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `QcLevelResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/QcLevelResponse.kt` |
| `ChemicalListQcLevelError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListQcLevelError.kt` |
| `ChemicalListQcLevelException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListQcLevelError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalProperties — operations

Accessor: `client.chemicalProperties()` · Async: `client.async().chemicalProperties()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ChemicalProperties.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalProperties.kt` · 2 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### chemicalListProperty

- **Route**: `GET /chemical/properties`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `ChemicalPropertyListResponse chemicalListProperty(ChemicalListPropertyRequest request)`
  - builder: `ChemicalListPropertyRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<ChemicalPropertyListResponse, ChemicalListPropertyError> chemicalListPropertyAsResult(ChemicalListPropertyRequest request)`
- **Error**: `ChemicalListPropertyException` holding `ChemicalListPropertyError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalListPropertyRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalListPropertyRequest.kt` |
| `ChemicalPropertyListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/ChemicalPropertyListResponse.kt` |
| `ChemicalListPropertyError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListPropertyError.kt` |
| `ChemicalListPropertyException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListPropertyError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### chemicalSearchPropertyByCichemId

- **Route**: `GET /chemical/properties/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<ChemicalPropertyProjectionResponse> chemicalSearchPropertyByCichemId(ChemicalSearchPropertyByCichemIdRequest request)`
  - builder: `ChemicalSearchPropertyByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<ChemicalPropertyProjectionResponse>, ChemicalSearchPropertyByCichemIdError> chemicalSearchPropertyByCichemIdAsResult(ChemicalSearchPropertyByCichemIdRequest request)`
- **Error**: `ChemicalSearchPropertyByCichemIdException` holding `ChemicalSearchPropertyByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalSearchPropertyByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchPropertyByCichemIdRequest.kt` |
| `ChemicalPropertiesProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/ChemicalPropertiesProjection.kt` |
| `ChemicalPropertyProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/ChemicalPropertyProjectionResponse.kt` |
| `ChemicalSearchPropertyByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchPropertyByCichemIdError.kt` |
| `ChemicalSearchPropertyByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchPropertyByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


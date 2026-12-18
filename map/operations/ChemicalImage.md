<!-- Generated file — do not edit; regenerated with the SDK. -->

# ChemicalImage — operations

Accessor: `client.chemicalImage()` · Async: `client.async().chemicalImage()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ChemicalImage.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalImage.kt` · 1 operation

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### chemicalGetImageByCichemId

- **Route**: `GET /chemical/image/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Signature**: `BinaryContent chemicalGetImageByCichemId(ChemicalGetImageByCichemIdRequest request)`
  - builder: `ChemicalGetImageByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.type(…)`
- **Result**: `ApiResult<BinaryContent, ChemicalGetImageByCichemIdError> chemicalGetImageByCichemIdAsResult(ChemicalGetImageByCichemIdRequest request)`
- **Error**: `ChemicalGetImageByCichemIdException` holding `ChemicalGetImageByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 404, 422, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ChemicalGetImageByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalGetImageByCichemIdRequest.kt` |
| `ImageType` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/ImageType.kt` |
| `BinaryContent` | `src/main/kotlin/com/chemicalinsightsapi/core/models/BinaryContent.kt` |
| `ChemicalGetImageByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetImageByCichemIdError.kt` |
| `ChemicalGetImageByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetImageByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


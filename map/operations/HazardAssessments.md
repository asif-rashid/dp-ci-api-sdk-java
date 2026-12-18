<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardAssessments — operations

Accessor: `client.hazardAssessments()` · Async: `client.async().hazardAssessments()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardAssessments.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssessments.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardBatchSearchAssessmentByCichemId

- **Route**: `POST /hazard/assessments/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssessmentProjectionResponse hazardBatchSearchAssessmentByCichemId(HazardBatchSearchAssessmentByCichemIdRequest request)`
  - builder: `HazardBatchSearchAssessmentByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<AssessmentProjectionResponse, HazardBatchSearchAssessmentByCichemIdError> hazardBatchSearchAssessmentByCichemIdAsResult(HazardBatchSearchAssessmentByCichemIdRequest request)`
- **Error**: `HazardBatchSearchAssessmentByCichemIdException` holding `HazardBatchSearchAssessmentByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchAssessmentByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchAssessmentByCichemIdRequest.kt` |
| `AssessmentProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/AssessmentProjection.kt` |
| `AssessmentBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/AssessmentBatchByCichemIdRequest.kt` |
| `AssessmentProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/AssessmentProjectionResponse.kt` |
| `HazardBatchSearchAssessmentByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchAssessmentByCichemIdError.kt` |
| `HazardBatchSearchAssessmentByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchAssessmentByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardBatchSearchCarcinogenicClassificationByCichemId

- **Route**: `POST /hazard/carcinogenic-classifications/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CarcinogenicClassificationSearchResponse hazardBatchSearchCarcinogenicClassificationByCichemId(HazardBatchSearchCarcinogenicClassificationByCichemIdRequest request)`
  - builder: `HazardBatchSearchCarcinogenicClassificationByCichemIdRequest.builder().body(…).build()`
- **Result**: `ApiResult<CarcinogenicClassificationSearchResponse, HazardBatchSearchCarcinogenicClassificationByCichemIdError> hazardBatchSearchCarcinogenicClassificationByCichemIdAsResult(HazardBatchSearchCarcinogenicClassificationByCichemIdRequest request)`
- **Error**: `HazardBatchSearchCarcinogenicClassificationByCichemIdException` holding `HazardBatchSearchCarcinogenicClassificationByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchCarcinogenicClassificationByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchCarcinogenicClassificationByCichemIdRequest.kt` |
| `CarcinogenicClassificationBatchByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationBatchByCichemIdRequest.kt` |
| `CarcinogenicClassificationSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationSearchResponse.kt` |
| `HazardBatchSearchCarcinogenicClassificationByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchCarcinogenicClassificationByCichemIdError.kt` |
| `HazardBatchSearchCarcinogenicClassificationByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchCarcinogenicClassificationByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListAssessment

- **Route**: `GET /hazard/assessments`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssessmentListResponse hazardListAssessment(HazardListAssessmentRequest request)`
  - builder: `HazardListAssessmentRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<AssessmentListResponse, HazardListAssessmentError> hazardListAssessmentAsResult(HazardListAssessmentRequest request)`
- **Error**: `HazardListAssessmentException` holding `HazardListAssessmentError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListAssessmentRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListAssessmentRequest.kt` |
| `AssessmentListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/AssessmentListResponse.kt` |
| `HazardListAssessmentError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssessmentError.kt` |
| `HazardListAssessmentException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssessmentError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListCarcinogenicClassification

- **Route**: `GET /hazard/carcinogenic-classifications`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CarcinogenicClassificationListResponse hazardListCarcinogenicClassification(HazardListCarcinogenicClassificationRequest request)`
  - builder: `HazardListCarcinogenicClassificationRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<CarcinogenicClassificationListResponse, HazardListCarcinogenicClassificationError> hazardListCarcinogenicClassificationAsResult(HazardListCarcinogenicClassificationRequest request)`
- **Error**: `HazardListCarcinogenicClassificationException` holding `HazardListCarcinogenicClassificationError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListCarcinogenicClassificationRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListCarcinogenicClassificationRequest.kt` |
| `CarcinogenicClassificationListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationListResponse.kt` |
| `HazardListCarcinogenicClassificationError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListCarcinogenicClassificationError.kt` |
| `HazardListCarcinogenicClassificationException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListCarcinogenicClassificationError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchAssessmentByCichemId

- **Route**: `GET /hazard/assessments/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `AssessmentProjectionResponse hazardSearchAssessmentByCichemId(HazardSearchAssessmentByCichemIdRequest request)`
  - builder: `HazardSearchAssessmentByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<AssessmentProjectionResponse, HazardSearchAssessmentByCichemIdError> hazardSearchAssessmentByCichemIdAsResult(HazardSearchAssessmentByCichemIdRequest request)`
- **Error**: `HazardSearchAssessmentByCichemIdException` holding `HazardSearchAssessmentByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchAssessmentByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssessmentByCichemIdRequest.kt` |
| `AssessmentProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/AssessmentProjection.kt` |
| `AssessmentProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/AssessmentProjectionResponse.kt` |
| `HazardSearchAssessmentByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssessmentByCichemIdError.kt` |
| `HazardSearchAssessmentByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssessmentByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchCarcinogenicClassificationByCichemId

- **Route**: `GET /hazard/carcinogenic-classifications/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `CarcinogenicClassificationSearchResponse hazardSearchCarcinogenicClassificationByCichemId(HazardSearchCarcinogenicClassificationByCichemIdRequest request)`
  - builder: `HazardSearchCarcinogenicClassificationByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<CarcinogenicClassificationSearchResponse, HazardSearchCarcinogenicClassificationByCichemIdError> hazardSearchCarcinogenicClassificationByCichemIdAsResult(HazardSearchCarcinogenicClassificationByCichemIdRequest request)`
- **Error**: `HazardSearchCarcinogenicClassificationByCichemIdException` holding `HazardSearchCarcinogenicClassificationByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchCarcinogenicClassificationByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchCarcinogenicClassificationByCichemIdRequest.kt` |
| `CarcinogenicClassificationSearchResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationSearchResponse.kt` |
| `HazardSearchCarcinogenicClassificationByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchCarcinogenicClassificationByCichemIdError.kt` |
| `HazardSearchCarcinogenicClassificationByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchCarcinogenicClassificationByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


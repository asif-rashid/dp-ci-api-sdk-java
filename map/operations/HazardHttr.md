<!-- Generated file — do not edit; regenerated with the SDK. -->

# HazardHttr — operations

Accessor: `client.hazardHttr()` · Async: `client.async().hazardHttr()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/HazardHttr.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardHttr.kt` · 6 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### hazardBatchSearchHttrPodByCichemId

- **Route**: `POST /hazard/profiling/httr/pod/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HttrPodProjectionResponse> hazardBatchSearchHttrPodByCichemId(HazardBatchSearchHttrPodByCichemIdRequest request)`
  - builder: `HazardBatchSearchHttrPodByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<HttrPodProjectionResponse>, HazardBatchSearchHttrPodByCichemIdError> hazardBatchSearchHttrPodByCichemIdAsResult(HazardBatchSearchHttrPodByCichemIdRequest request)`
- **Error**: `HazardBatchSearchHttrPodByCichemIdException` holding `HazardBatchSearchHttrPodByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchHttrPodByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHttrPodByCichemIdRequest.kt` |
| `HttrPodProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/HttrPodProjection.kt` |
| `HttrPodBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/HttrPodBatchRequest.kt` |
| `HttrPodProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrPodProjectionResponse.kt` |
| `HazardBatchSearchHttrPodByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrPodByCichemIdError.kt` |
| `HazardBatchSearchHttrPodByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrPodByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardBatchSearchHttrSignatureByCichemId

- **Route**: `POST /hazard/profiling/httr/signature/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HttrSignatureProjectionResponse> hazardBatchSearchHttrSignatureByCichemId(HazardBatchSearchHttrSignatureByCichemIdRequest request)`
  - builder: `HazardBatchSearchHttrSignatureByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<HttrSignatureProjectionResponse>, HazardBatchSearchHttrSignatureByCichemIdError> hazardBatchSearchHttrSignatureByCichemIdAsResult(HazardBatchSearchHttrSignatureByCichemIdRequest request)`
- **Error**: `HazardBatchSearchHttrSignatureByCichemIdException` holding `HazardBatchSearchHttrSignatureByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardBatchSearchHttrSignatureByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHttrSignatureByCichemIdRequest.kt` |
| `HttrSignatureProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/HttrSignatureProjection.kt` |
| `HttrSignatureBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/HttrSignatureBatchRequest.kt` |
| `HttrSignatureProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrSignatureProjectionResponse.kt` |
| `HazardBatchSearchHttrSignatureByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrSignatureByCichemIdError.kt` |
| `HazardBatchSearchHttrSignatureByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrSignatureByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListHttrPod

- **Route**: `GET /hazard/profiling/httr/pod`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `HttrPodListResponse hazardListHttrPod(HazardListHttrPodRequest request)`
  - builder: `HazardListHttrPodRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<HttrPodListResponse, HazardListHttrPodError> hazardListHttrPodAsResult(HazardListHttrPodRequest request)`
- **Error**: `HazardListHttrPodException` holding `HazardListHttrPodError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListHttrPodRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHttrPodRequest.kt` |
| `HttrPodListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HttrPodListResponse.kt` |
| `HazardListHttrPodError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrPodError.kt` |
| `HazardListHttrPodException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrPodError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardListHttrSignature

- **Route**: `GET /hazard/profiling/httr/signature`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `HttrSignatureListResponse hazardListHttrSignature(HazardListHttrSignatureRequest request)`
  - builder: `HazardListHttrSignatureRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<HttrSignatureListResponse, HazardListHttrSignatureError> hazardListHttrSignatureAsResult(HazardListHttrSignatureRequest request)`
- **Error**: `HazardListHttrSignatureException` holding `HazardListHttrSignatureError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardListHttrSignatureRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHttrSignatureRequest.kt` |
| `HttrSignatureListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/HttrSignatureListResponse.kt` |
| `HazardListHttrSignatureError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrSignatureError.kt` |
| `HazardListHttrSignatureException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrSignatureError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchHttrPodByCichemId

- **Route**: `GET /hazard/profiling/httr/pod/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HttrPodProjectionResponse> hazardSearchHttrPodByCichemId(HazardSearchHttrPodByCichemIdRequest request)`
  - builder: `HazardSearchHttrPodByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<HttrPodProjectionResponse>, HazardSearchHttrPodByCichemIdError> hazardSearchHttrPodByCichemIdAsResult(HazardSearchHttrPodByCichemIdRequest request)`
- **Error**: `HazardSearchHttrPodByCichemIdException` holding `HazardSearchHttrPodByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchHttrPodByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHttrPodByCichemIdRequest.kt` |
| `HttrPodProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/HttrPodProjection.kt` |
| `HttrPodProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrPodProjectionResponse.kt` |
| `HazardSearchHttrPodByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrPodByCichemIdError.kt` |
| `HazardSearchHttrPodByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrPodByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### hazardSearchHttrSignatureByCichemId

- **Route**: `GET /hazard/profiling/httr/signature/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<HttrSignatureProjectionResponse> hazardSearchHttrSignatureByCichemId(HazardSearchHttrSignatureByCichemIdRequest request)`
  - builder: `HazardSearchHttrSignatureByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<HttrSignatureProjectionResponse>, HazardSearchHttrSignatureByCichemIdError> hazardSearchHttrSignatureByCichemIdAsResult(HazardSearchHttrSignatureByCichemIdRequest request)`
- **Error**: `HazardSearchHttrSignatureByCichemIdException` holding `HazardSearchHttrSignatureByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `HazardSearchHttrSignatureByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHttrSignatureByCichemIdRequest.kt` |
| `HttrSignatureProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/HttrSignatureProjection.kt` |
| `HttrSignatureProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrSignatureProjectionResponse.kt` |
| `HazardSearchHttrSignatureByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrSignatureByCichemIdError.kt` |
| `HazardSearchHttrSignatureByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrSignatureByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


<!-- Generated file — do not edit; regenerated with the SDK. -->

# ExposureMedia — operations

Accessor: `client.exposureMedia()` · Async: `client.async().exposureMedia()` · Source: `src/main/kotlin/com/chemicalinsightsapi/api/ExposureMedia.kt` · Async source: `src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureMedia.kt` · 8 operations

**Type sources**: the file declaring each type an operation names (`RawError` and `ApiResult` excluded — see sdk-map.md).

### exposureBatchSearchSampleSummaryByCichemId

- **Route**: `POST /exposure/media/sample-summary/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<SampleSummaryProjectionResponse> exposureBatchSearchSampleSummaryByCichemId(ExposureBatchSearchSampleSummaryByCichemIdRequest request)`
  - builder: `ExposureBatchSearchSampleSummaryByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<SampleSummaryProjectionResponse>, ExposureBatchSearchSampleSummaryByCichemIdError> exposureBatchSearchSampleSummaryByCichemIdAsResult(ExposureBatchSearchSampleSummaryByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchSampleSummaryByCichemIdException` holding `ExposureBatchSearchSampleSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchSampleSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchSampleSummaryByCichemIdRequest.kt` |
| `SampleSummaryProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/SampleSummaryProjection.kt` |
| `SampleSummaryBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/SampleSummaryBatchRequest.kt` |
| `SampleSummaryProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/SampleSummaryProjectionResponse.kt` |
| `ExposureBatchSearchSampleSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchSampleSummaryByCichemIdError.kt` |
| `ExposureBatchSearchSampleSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchSampleSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureBatchSearchStudyDetectionByCichemId

- **Route**: `POST /exposure/media/study-detections/search/by-cichem-id`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<StudyDetectionProjectionResponse> exposureBatchSearchStudyDetectionByCichemId(ExposureBatchSearchStudyDetectionByCichemIdRequest request)`
  - builder: `ExposureBatchSearchStudyDetectionByCichemIdRequest.builder().body(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<StudyDetectionProjectionResponse>, ExposureBatchSearchStudyDetectionByCichemIdError> exposureBatchSearchStudyDetectionByCichemIdAsResult(ExposureBatchSearchStudyDetectionByCichemIdRequest request)`
- **Error**: `ExposureBatchSearchStudyDetectionByCichemIdException` holding `ExposureBatchSearchStudyDetectionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 413, 415, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureBatchSearchStudyDetectionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchStudyDetectionByCichemIdRequest.kt` |
| `StudyDetectionProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/StudyDetectionProjection.kt` |
| `StudyDetectionBatchRequest` | `src/main/kotlin/com/chemicalinsightsapi/models/StudyDetectionBatchRequest.kt` |
| `StudyDetectionProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/StudyDetectionProjectionResponse.kt` |
| `ExposureBatchSearchStudyDetectionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchStudyDetectionByCichemIdError.kt` |
| `ExposureBatchSearchStudyDetectionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchStudyDetectionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureGetMediaByCichemId

- **Route**: `GET /exposure/media/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<MediaResponse> exposureGetMediaByCichemId(ExposureGetMediaByCichemIdRequest request)`
  - builder: `ExposureGetMediaByCichemIdRequest.builder().cichemId(…).build()`
- **Result**: `ApiResult<List<MediaResponse>, ExposureGetMediaByCichemIdError> exposureGetMediaByCichemIdAsResult(ExposureGetMediaByCichemIdRequest request)`
- **Error**: `ExposureGetMediaByCichemIdException` holding `ExposureGetMediaByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureGetMediaByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureGetMediaByCichemIdRequest.kt` |
| `MediaResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/MediaResponse.kt` |
| `ExposureGetMediaByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetMediaByCichemIdError.kt` |
| `ExposureGetMediaByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetMediaByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureGetSampleSummaryByCichemId

- **Route**: `GET /exposure/media/sample-summary/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<SampleSummaryProjectionResponse> exposureGetSampleSummaryByCichemId(ExposureGetSampleSummaryByCichemIdRequest request)`
  - builder: `ExposureGetSampleSummaryByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<SampleSummaryProjectionResponse>, ExposureGetSampleSummaryByCichemIdError> exposureGetSampleSummaryByCichemIdAsResult(ExposureGetSampleSummaryByCichemIdRequest request)`
- **Error**: `ExposureGetSampleSummaryByCichemIdException` holding `ExposureGetSampleSummaryByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureGetSampleSummaryByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureGetSampleSummaryByCichemIdRequest.kt` |
| `SampleSummaryProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/SampleSummaryProjection.kt` |
| `SampleSummaryProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/SampleSummaryProjectionResponse.kt` |
| `ExposureGetSampleSummaryByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetSampleSummaryByCichemIdError.kt` |
| `ExposureGetSampleSummaryByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetSampleSummaryByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureGetStudyDetectionByCichemId

- **Route**: `GET /exposure/media/study-detections/search/by-cichem-id/{cichemId}`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<StudyDetectionProjectionResponse> exposureGetStudyDetectionByCichemId(ExposureGetStudyDetectionByCichemIdRequest request)`
  - builder: `ExposureGetStudyDetectionByCichemIdRequest.builder().cichemId(…).build()`
  - optional: `.projection(…)`
- **Result**: `ApiResult<List<StudyDetectionProjectionResponse>, ExposureGetStudyDetectionByCichemIdError> exposureGetStudyDetectionByCichemIdAsResult(ExposureGetStudyDetectionByCichemIdRequest request)`
- **Error**: `ExposureGetStudyDetectionByCichemIdException` holding `ExposureGetStudyDetectionByCichemIdError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureGetStudyDetectionByCichemIdRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureGetStudyDetectionByCichemIdRequest.kt` |
| `StudyDetectionProjection` | `src/main/kotlin/com/chemicalinsightsapi/models/enums/StudyDetectionProjection.kt` |
| `StudyDetectionProjectionResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/StudyDetectionProjectionResponse.kt` |
| `ExposureGetStudyDetectionByCichemIdError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetStudyDetectionByCichemIdError.kt` |
| `ExposureGetStudyDetectionByCichemIdException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetStudyDetectionByCichemIdError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListMedia

- **Route**: `GET /exposure/media`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `List<MediaResponse> exposureListMedia()`
- **Result**: `ApiResult<List<MediaResponse>, ExposureListMediaError> exposureListMediaAsResult()`
- **Error**: `ExposureListMediaException` holding `ExposureListMediaError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `MediaResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/MediaResponse.kt` |
| `ExposureListMediaError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListMediaError.kt` |
| `ExposureListMediaException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListMediaError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListSampleSummary

- **Route**: `GET /exposure/media/sample-summary`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `SampleSummaryListResponse exposureListSampleSummary(ExposureListSampleSummaryRequest request)`
  - builder: `ExposureListSampleSummaryRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<SampleSummaryListResponse, ExposureListSampleSummaryError> exposureListSampleSummaryAsResult(ExposureListSampleSummaryRequest request)`
- **Error**: `ExposureListSampleSummaryException` holding `ExposureListSampleSummaryError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListSampleSummaryRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListSampleSummaryRequest.kt` |
| `SampleSummaryListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/SampleSummaryListResponse.kt` |
| `ExposureListSampleSummaryError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListSampleSummaryError.kt` |
| `ExposureListSampleSummaryException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListSampleSummaryError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |

### exposureListStudyDetection

- **Route**: `GET /exposure/media/study-detections`
- **Server**: `default_` (`DefaultServerConfiguration`)
- **Auth**: `apiKeyHeader` OR `apiKeyQuery`
- **Signature**: `StudyDetectionListResponse exposureListStudyDetection(ExposureListStudyDetectionRequest request)`
  - builder: `ExposureListStudyDetectionRequest.builder().build()`
  - optional: `.limit(…)` · `.nextCursor(…)`
- **Result**: `ApiResult<StudyDetectionListResponse, ExposureListStudyDetectionError> exposureListStudyDetectionAsResult(ExposureListStudyDetectionRequest request)`
- **Error**: `ExposureListStudyDetectionException` holding `ExposureListStudyDetectionError` — **Case A (typed)**
- **Error accessors**: `Optional<ProblemDetail> problemDetail()` [400, 500] · `Optional<RawError> rawError()` [fallback]

| Type | Source |
| --- | --- |
| `ExposureListStudyDetectionRequest` | `src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListStudyDetectionRequest.kt` |
| `StudyDetectionListResponse` | `src/main/kotlin/com/chemicalinsightsapi/models/StudyDetectionListResponse.kt` |
| `ExposureListStudyDetectionError` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListStudyDetectionError.kt` |
| `ExposureListStudyDetectionException` | `src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListStudyDetectionError.kt` |
| `ProblemDetail` | `src/main/kotlin/com/chemicalinsightsapi/models/ProblemDetail.kt` |


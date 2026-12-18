# Reference

Every operation of `ChemicalInsightsApiClient`, the synchronous client, is listed below in two forms. The method named after the operation returns the response and throws on an error status. Its `…AsResult` sibling returns `ApiResult<T, E>` instead, holding the status code, the headers and either the response or the error, and never throws for an error status. The error is the operation's error type from the spec, `RawError` (the status code and the raw body) when the spec declares none. The exception carries the same error in `getError()`: an operation with an error type throws its own exception, declared beside that type, and any other throws `RawErrorException`. Both derive from `ApiErrorException`, so one `catch` of it takes an error status of any operation. A request that produces no usable response surfaces as `SdkConnectionException` or `SdkTimeoutException`, a body that does not match the documented response type as `ResponseDeserializationException`, and a required credential that is not configured, or one that cannot be applied, as `AuthException`; all of them derive from `SdkException` and name the failed call. The asynchronous client that `client.async()` returns is covered in [async-api-reference.md](async-api-reference.md).

> Source: [ChemicalInsightsApiClient](src/main/kotlin/com/chemicalinsightsapi/ChemicalInsightsApiClient.kt)

## ChemicalCollections

> Source: [ChemicalCollections](src/main/kotlin/com/chemicalinsightsapi/api/ChemicalCollections.kt)

<details>
<summary><code>ChemicalCollectionFullResponse chemicalBatchSearchCollectionById(ChemicalBatchSearchCollectionByIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns one collection by the public collection identifier stored in collection_id from the request body. Individual collection responses expose the table primary key as id and collection_id as collectionId. Returns all columns.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalCollectionFullResponse response = client.chemicalCollections()
            .chemicalBatchSearchCollectionById(ChemicalBatchSearchCollectionByIdRequest.builder()
                    .body(ChemicalCollectionByIdRequest.builder().build())
                    .build());
    // TODO: Handle 'response' of type ChemicalCollectionFullResponse
} catch (ChemicalBatchSearchCollectionByIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionFullResponse, ChemicalBatchSearchCollectionByIdError> result =
        client.chemicalCollections().chemicalBatchSearchCollectionByIdAsResult(
                ChemicalBatchSearchCollectionByIdRequest.builder()
                        .body(ChemicalCollectionByIdRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalCollectionFullResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalBatchSearchCollectionByIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalBatchSearchCollectionByIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchCollectionByIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt)</code>

**OnError**: <code>[ChemicalBatchSearchCollectionByIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByIdError.kt)</code> holding <code>[ChemicalBatchSearchCollectionByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt), [ChemicalBatchSearchCollectionByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ChemicalCollectionFullResponse chemicalBatchSearchCollectionByName(ChemicalBatchSearchCollectionByNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns one collection by name from request body. Individual collection responses expose the table primary key as id and collection_id as collectionId. Returns all columns.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalCollectionFullResponse response = client.chemicalCollections()
            .chemicalBatchSearchCollectionByName(
                    ChemicalBatchSearchCollectionByNameRequest.builder()
                            .body(ChemicalCollectionByNameRequest.builder().build())
                            .build());
    // TODO: Handle 'response' of type ChemicalCollectionFullResponse
} catch (ChemicalBatchSearchCollectionByNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionFullResponse, ChemicalBatchSearchCollectionByNameError> result =
        client.chemicalCollections().chemicalBatchSearchCollectionByNameAsResult(
                ChemicalBatchSearchCollectionByNameRequest.builder()
                        .body(ChemicalCollectionByNameRequest.builder().build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalCollectionFullResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalBatchSearchCollectionByNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalBatchSearchCollectionByNameRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchCollectionByNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt)</code>

**OnError**: <code>[ChemicalBatchSearchCollectionByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByNameError.kt)</code> holding <code>[ChemicalBatchSearchCollectionByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt), [ChemicalBatchSearchCollectionByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;CollectionChemicalIntegrateResponse&gt; chemicalBatchSearchCollectionChemicalByCollectionGroups(ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns chemicals from the union of collection ids within each group and the intersection across groups. Supports up to three groups and five collection ids per group. Empty groups are ignored; zero effective groups and no matches return an empty array.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<CollectionChemicalIntegrateResponse> response = client.chemicalCollections()
            .chemicalBatchSearchCollectionChemicalByCollectionGroups(
                    ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest.builder()
                            .body(CollectionChemicalIntegrateRequest.builder()
                                    .collections(Arrays.asList(
                                            Arrays.asList(1L, 2L, 5L),
                                            Arrays.asList(6L, 7L, 2L),
                                            Arrays.asList(1L, 5L, 9L, 10L)))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type List<CollectionChemicalIntegrateResponse>
} catch (ChemicalBatchSearchCollectionChemicalByCollectionGroupsException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CollectionChemicalIntegrateResponse>, ChemicalBatchSearchCollectionChemicalByCollectionGroupsError> result =
        client.chemicalCollections()
                .chemicalBatchSearchCollectionChemicalByCollectionGroupsAsResult(
                        ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest.builder()
                                .body(CollectionChemicalIntegrateRequest.builder()
                                        .collections(Arrays.asList(
                                                Arrays.asList(1L, 2L, 5L),
                                                Arrays.asList(6L, 7L, 2L),
                                                Arrays.asList(1L, 5L, 9L, 10L)))
                                        .build())
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<CollectionChemicalIntegrateResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalBatchSearchCollectionChemicalByCollectionGroupsError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[CollectionChemicalIntegrateResponse](src/main/kotlin/com/chemicalinsightsapi/models/CollectionChemicalIntegrateResponse.kt)&gt;</code>

**OnError**: <code>[ChemicalBatchSearchCollectionChemicalByCollectionGroupsException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.kt)</code> holding <code>[ChemicalBatchSearchCollectionChemicalByCollectionGroupsError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[CollectionChemicalIntegrateResponse](src/main/kotlin/com/chemicalinsightsapi/models/CollectionChemicalIntegrateResponse.kt)&gt;, [ChemicalBatchSearchCollectionChemicalByCollectionGroupsError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ChemicalCollectionFullResponse chemicalGetCollectionById(ChemicalGetCollectionByIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns one collection by the public collection identifier stored in collection_id. Individual collection responses expose the table primary key as id and collection_id as collectionId. Returns all columns.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalCollectionFullResponse response = client.chemicalCollections()
            .chemicalGetCollectionById(ChemicalGetCollectionByIdRequest.builder().id(101L).build());
    // TODO: Handle 'response' of type ChemicalCollectionFullResponse
} catch (ChemicalGetCollectionByIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionFullResponse, ChemicalGetCollectionByIdError> result =
        client.chemicalCollections().chemicalGetCollectionByIdAsResult(
                ChemicalGetCollectionByIdRequest.builder().id(101L).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalCollectionFullResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalGetCollectionByIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalGetCollectionByIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalGetCollectionByIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt)</code>

**OnError**: <code>[ChemicalGetCollectionByIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetCollectionByIdError.kt)</code> holding <code>[ChemicalGetCollectionByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetCollectionByIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt), [ChemicalGetCollectionByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetCollectionByIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ChemicalCollectionsResponse chemicalListCollection(ChemicalListCollectionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Individual collection responses expose the table primary key as id and collection_id as collectionId. Without projection, returns a keyset page ordered by internal id, with total equal to the page size. This replaces the former default unpaginated array; use projection=full for the previous behavior. Traversal is not a snapshot. page, size and sort are not supported on the paginated branch. With an explicit projection, returns the existing unpaginated projection array; pagination parameters are ignored. Aggregate histogram projections are summaries and do not expose collection identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalCollectionsResponse response = client.chemicalCollections().chemicalListCollection(
            ChemicalListCollectionRequest.builder()
                    .projection(CollectionCatalogProjection.FULL)
                    .build());
    // TODO: Handle 'response' of type ChemicalCollectionsResponse
} catch (ChemicalListCollectionException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionsResponse, ChemicalListCollectionError> result =
        client.chemicalCollections().chemicalListCollectionAsResult(
                ChemicalListCollectionRequest.builder()
                        .projection(CollectionCatalogProjection.FULL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalCollectionsResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalListCollectionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalListCollectionRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalListCollectionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalCollectionsResponse](src/main/kotlin/com/chemicalinsightsapi/models/anyof/ChemicalCollectionsResponse.kt)</code>

**OnError**: <code>[ChemicalListCollectionException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionError.kt)</code> holding <code>[ChemicalListCollectionError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionsResponse](src/main/kotlin/com/chemicalinsightsapi/models/anyof/ChemicalCollectionsResponse.kt), [ChemicalListCollectionError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CollectionChemicalListResponse chemicalListCollectionChemical(ChemicalListCollectionChemicalRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns link records ordered by internal id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CollectionChemicalListResponse response = client.chemicalCollections()
            .chemicalListCollectionChemical(ChemicalListCollectionChemicalRequest.builder()
                    .build());
    // TODO: Handle 'response' of type CollectionChemicalListResponse
} catch (ChemicalListCollectionChemicalException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CollectionChemicalListResponse, ChemicalListCollectionChemicalError> result =
        client.chemicalCollections().chemicalListCollectionChemicalAsResult(
                ChemicalListCollectionChemicalRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CollectionChemicalListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalListCollectionChemicalError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalListCollectionChemicalRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalListCollectionChemicalRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CollectionChemicalListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CollectionChemicalListResponse.kt)</code>

**OnError**: <code>[ChemicalListCollectionChemicalException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionChemicalError.kt)</code> holding <code>[ChemicalListCollectionChemicalError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionChemicalError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CollectionChemicalListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CollectionChemicalListResponse.kt), [ChemicalListCollectionChemicalError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionChemicalError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ChemicalCollectionFullResponse chemicalSearchCollectionByName(ChemicalSearchCollectionByNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns one collection by name. Individual collection responses expose the table primary key as id and collection_id as collectionId. Returns all columns.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalCollectionFullResponse response = client.chemicalCollections()
            .chemicalSearchCollectionByName(ChemicalSearchCollectionByNameRequest.builder()
                    .name("Priority Pollutants")
                    .build());
    // TODO: Handle 'response' of type ChemicalCollectionFullResponse
} catch (ChemicalSearchCollectionByNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionFullResponse, ChemicalSearchCollectionByNameError> result =
        client.chemicalCollections().chemicalSearchCollectionByNameAsResult(
                ChemicalSearchCollectionByNameRequest.builder()
                        .name("Priority Pollutants")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalCollectionFullResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalSearchCollectionByNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalSearchCollectionByNameRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchCollectionByNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt)</code>

**OnError**: <code>[ChemicalSearchCollectionByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionByNameError.kt)</code> holding <code>[ChemicalSearchCollectionByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionByNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt), [ChemicalSearchCollectionByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionByNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;CollectionChemicalByCichemResponse&gt; chemicalSearchCollectionChemicalByCichemId(ChemicalSearchCollectionChemicalByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all link rows for a cichem id. Projection controls response shape: full (link row columns), chemicaldetails (link row columns plus chemical details fields), cipher-chm-cols/cipher-exp-cols/cipher-hzd-cols/cipher-tk-cols (Chemistry/Exposure/Hazard/TK-cipher collections containing the chemical with domain-type tag names aggregated into collectionTypes), or cipher-chm-cols-histo/cipher-exp-cols-histo/cipher-hzd-cols-histo/cipher-tk-cols-histo (histogram of domain tag names across the corresponding cipher collections containing the chemical, plus an Unspecified bucket for collections with no domain tag).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<CollectionChemicalByCichemResponse> response = client.chemicalCollections()
            .chemicalSearchCollectionChemicalByCichemId(
                    ChemicalSearchCollectionChemicalByCichemIdRequest.builder()
                            .cichemId("DTXCID7021")
                            .projection(CollectionChemicalByCichemProjection.CHEMICALDETAILS)
                            .build());
    // TODO: Handle 'response' of type List<CollectionChemicalByCichemResponse>
} catch (ChemicalSearchCollectionChemicalByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CollectionChemicalByCichemResponse>, ChemicalSearchCollectionChemicalByCichemIdError> result =
        client.chemicalCollections().chemicalSearchCollectionChemicalByCichemIdAsResult(
                ChemicalSearchCollectionChemicalByCichemIdRequest.builder()
                        .cichemId("DTXCID7021")
                        .projection(CollectionChemicalByCichemProjection.CHEMICALDETAILS)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<CollectionChemicalByCichemResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalSearchCollectionChemicalByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalSearchCollectionChemicalByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchCollectionChemicalByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[CollectionChemicalByCichemResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/CollectionChemicalByCichemResponse.kt)&gt;</code>

**OnError**: <code>[ChemicalSearchCollectionChemicalByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCichemIdError.kt)</code> holding <code>[ChemicalSearchCollectionChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[CollectionChemicalByCichemResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/CollectionChemicalByCichemResponse.kt)&gt;, [ChemicalSearchCollectionChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;CollectionChemicalByCollectionResponse&gt; chemicalSearchCollectionChemicalByCollectionId(ChemicalSearchCollectionChemicalByCollectionIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all link rows for a collection id. Projection controls response shape: full (link row columns) or chemicaldetails (link row columns plus chemical identifier fields).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<CollectionChemicalByCollectionResponse> response = client.chemicalCollections()
            .chemicalSearchCollectionChemicalByCollectionId(
                    ChemicalSearchCollectionChemicalByCollectionIdRequest.builder()
                            .collectionId(1L)
                            .projection(CollectionChemicalByCollectionProjection.FULL)
                            .build());
    // TODO: Handle 'response' of type List<CollectionChemicalByCollectionResponse>
} catch (ChemicalSearchCollectionChemicalByCollectionIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CollectionChemicalByCollectionResponse>, ChemicalSearchCollectionChemicalByCollectionIdError> result =
        client.chemicalCollections().chemicalSearchCollectionChemicalByCollectionIdAsResult(
                ChemicalSearchCollectionChemicalByCollectionIdRequest.builder()
                        .collectionId(1L)
                        .projection(CollectionChemicalByCollectionProjection.FULL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<CollectionChemicalByCollectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalSearchCollectionChemicalByCollectionIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalSearchCollectionChemicalByCollectionIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchCollectionChemicalByCollectionIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[CollectionChemicalByCollectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/CollectionChemicalByCollectionResponse.kt)&gt;</code>

**OnError**: <code>[ChemicalSearchCollectionChemicalByCollectionIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCollectionIdError.kt)</code> holding <code>[ChemicalSearchCollectionChemicalByCollectionIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCollectionIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[CollectionChemicalByCollectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/CollectionChemicalByCollectionResponse.kt)&gt;, [ChemicalSearchCollectionChemicalByCollectionIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCollectionIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ChemicalDetails

> Source: [ChemicalDetails](src/main/kotlin/com/chemicalinsightsapi/api/ChemicalDetails.kt)

<details>
<summary><code>ChemicalDetailLookupResponse chemicalBatchSearchDetailByCichemId(ChemicalBatchSearchDetailByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Batch search chemical details by cichem ids

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalDetailLookupResponse response = client.chemicalDetails()
            .chemicalBatchSearchDetailByCichemId(
                    ChemicalBatchSearchDetailByCichemIdRequest.builder()
                            .body(ChemicalDetailByCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type ChemicalDetailLookupResponse
} catch (ChemicalBatchSearchDetailByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalDetailLookupResponse, ChemicalBatchSearchDetailByCichemIdError> result =
        client.chemicalDetails().chemicalBatchSearchDetailByCichemIdAsResult(
                ChemicalBatchSearchDetailByCichemIdRequest.builder()
                        .body(ChemicalDetailByCichemIdBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalDetailLookupResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalBatchSearchDetailByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalBatchSearchDetailByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchDetailByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalDetailLookupResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailLookupResponse.kt)</code>

**OnError**: <code>[ChemicalBatchSearchDetailByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchDetailByCichemIdError.kt)</code> holding <code>[ChemicalBatchSearchDetailByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchDetailByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalDetailLookupResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailLookupResponse.kt), [ChemicalBatchSearchDetailByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchDetailByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ChemicalDetailListResponse chemicalListDetail(ChemicalListDetailRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalDetailListResponse response = client.chemicalDetails().chemicalListDetail(
            ChemicalListDetailRequest.builder().build());
    // TODO: Handle 'response' of type ChemicalDetailListResponse
} catch (ChemicalListDetailException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalDetailListResponse, ChemicalListDetailError> result = client.chemicalDetails()
        .chemicalListDetailAsResult(ChemicalListDetailRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalDetailListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalListDetailError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalListDetailRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalListDetailRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalDetailListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailListResponse.kt)</code>

**OnError**: <code>[ChemicalListDetailException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListDetailError.kt)</code> holding <code>[ChemicalListDetailError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListDetailError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalDetailListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailListResponse.kt), [ChemicalListDetailError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListDetailError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ChemicalDetailLookupResponse chemicalSearchDetailByCichemId(ChemicalSearchDetailByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Search chemical details by cichem id

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalDetailLookupResponse response = client.chemicalDetails().chemicalSearchDetailByCichemId(
            ChemicalSearchDetailByCichemIdRequest.builder().cichemId("CICHEM000201822").build());
    // TODO: Handle 'response' of type ChemicalDetailLookupResponse
} catch (ChemicalSearchDetailByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalDetailLookupResponse, ChemicalSearchDetailByCichemIdError> result =
        client.chemicalDetails().chemicalSearchDetailByCichemIdAsResult(
                ChemicalSearchDetailByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalDetailLookupResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalSearchDetailByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalSearchDetailByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchDetailByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalDetailLookupResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailLookupResponse.kt)</code>

**OnError**: <code>[ChemicalSearchDetailByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchDetailByCichemIdError.kt)</code> holding <code>[ChemicalSearchDetailByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchDetailByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalDetailLookupResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailLookupResponse.kt), [ChemicalSearchDetailByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchDetailByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ChemicalIdentifiers

> Source: [ChemicalIdentifiers](src/main/kotlin/com/chemicalinsightsapi/api/ChemicalIdentifiers.kt)

<details>
<summary><code>List&lt;ChemicalIdentifierResponse&gt; chemicalSearchIdentifierByCichemId(ChemicalSearchIdentifierByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns identifier rows for a cichem id. Projection values are case-insensitive: full (all columns), header (typeName, typeDescription, value, url; displayInHeaderLinks=true; sorted by typeSortOrder), synonyms (typeName, typeDescription, value, url; displayInSynonymsList=true; sorted by value).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ChemicalIdentifierResponse> response = client.chemicalIdentifiers()
            .chemicalSearchIdentifierByCichemId(ChemicalSearchIdentifierByCichemIdRequest.builder()
                    .cichemId("CICHEM-001")
                    .projection(ChemicalIdentifierProjection.FULL)
                    .build());
    // TODO: Handle 'response' of type List<ChemicalIdentifierResponse>
} catch (ChemicalSearchIdentifierByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ChemicalIdentifierResponse>, ChemicalSearchIdentifierByCichemIdError> result =
        client.chemicalIdentifiers().chemicalSearchIdentifierByCichemIdAsResult(
                ChemicalSearchIdentifierByCichemIdRequest.builder()
                        .cichemId("CICHEM-001")
                        .projection(ChemicalIdentifierProjection.FULL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ChemicalIdentifierResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalSearchIdentifierByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalSearchIdentifierByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchIdentifierByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ChemicalIdentifierResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ChemicalIdentifierResponse.kt)&gt;</code>

**OnError**: <code>[ChemicalSearchIdentifierByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchIdentifierByCichemIdError.kt)</code> holding <code>[ChemicalSearchIdentifierByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchIdentifierByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ChemicalIdentifierResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ChemicalIdentifierResponse.kt)&gt;, [ChemicalSearchIdentifierByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchIdentifierByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ChemicalImage

> Source: [ChemicalImage](src/main/kotlin/com/chemicalinsightsapi/api/ChemicalImage.kt)

<details>
<summary><code>BinaryContent chemicalGetImageByCichemId(ChemicalGetImageByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns a PNG or SVG image of the chemical structure rendered from the SMILES string for the given cichem_id.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try (BinaryContent response = client.chemicalImage().chemicalGetImageByCichemId(
        ChemicalGetImageByCichemIdRequest.builder()
                .cichemId("CICHEM000201822")
                .type(ImageType.PNG)
                .build())) {
    // TODO: Handle 'response' of type BinaryContent
} catch (ChemicalGetImageByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BinaryContent, ChemicalGetImageByCichemIdError> result = client.chemicalImage()
        .chemicalGetImageByCichemIdAsResult(ChemicalGetImageByCichemIdRequest.builder()
                .cichemId("CICHEM000201822")
                .type(ImageType.PNG)
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BinaryContent>, and close it
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalGetImageByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalGetImageByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalGetImageByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BinaryContent](src/main/kotlin/com/chemicalinsightsapi/core/models/BinaryContent.kt)</code>

**OnError**: <code>[ChemicalGetImageByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetImageByCichemIdError.kt)</code> holding <code>[ChemicalGetImageByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetImageByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BinaryContent](src/main/kotlin/com/chemicalinsightsapi/core/models/BinaryContent.kt), [ChemicalGetImageByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetImageByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ChemicalProperties

> Source: [ChemicalProperties](src/main/kotlin/com/chemicalinsightsapi/api/ChemicalProperties.kt)

<details>
<summary><code>ChemicalPropertyListResponse chemicalListProperty(ChemicalListPropertyRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns raw records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalPropertyListResponse response = client.chemicalProperties().chemicalListProperty(
            ChemicalListPropertyRequest.builder().build());
    // TODO: Handle 'response' of type ChemicalPropertyListResponse
} catch (ChemicalListPropertyException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalPropertyListResponse, ChemicalListPropertyError> result =
        client.chemicalProperties().chemicalListPropertyAsResult(
                ChemicalListPropertyRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalPropertyListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalListPropertyError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalListPropertyRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalListPropertyRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalPropertyListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalPropertyListResponse.kt)</code>

**OnError**: <code>[ChemicalListPropertyException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListPropertyError.kt)</code> holding <code>[ChemicalListPropertyError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListPropertyError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalPropertyListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalPropertyListResponse.kt), [ChemicalListPropertyError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListPropertyError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;ChemicalPropertyProjectionResponse&gt; chemicalSearchPropertyByCichemId(ChemicalSearchPropertyByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns the raw property records for the cichem_id when no projection is supplied. If projection=cipher-chem-props, returns grouped aggregate rows for each property name. Empty list when no records are found.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ChemicalPropertyProjectionResponse> response = client.chemicalProperties()
            .chemicalSearchPropertyByCichemId(ChemicalSearchPropertyByCichemIdRequest.builder()
                    .cichemId("CICHEM000201822")
                    .projection(ChemicalPropertiesProjection.CIPHER_CHEM_PROPS)
                    .build());
    // TODO: Handle 'response' of type List<ChemicalPropertyProjectionResponse>
} catch (ChemicalSearchPropertyByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ChemicalPropertyProjectionResponse>, ChemicalSearchPropertyByCichemIdError> result =
        client.chemicalProperties().chemicalSearchPropertyByCichemIdAsResult(
                ChemicalSearchPropertyByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .projection(ChemicalPropertiesProjection.CIPHER_CHEM_PROPS)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ChemicalPropertyProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalSearchPropertyByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalSearchPropertyByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchPropertyByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ChemicalPropertyProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ChemicalPropertyProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ChemicalSearchPropertyByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchPropertyByCichemIdError.kt)</code> holding <code>[ChemicalSearchPropertyByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchPropertyByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ChemicalPropertyProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ChemicalPropertyProjectionResponse.kt)&gt;, [ChemicalSearchPropertyByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchPropertyByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ChemicalReferenceData

> Source: [ChemicalReferenceData](src/main/kotlin/com/chemicalinsightsapi/api/ChemicalReferenceData.kt)

<details>
<summary><code>List&lt;IdentifierTypeResponse&gt; chemicalListIdentifierType()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all records from mv_identifier_types ordered by id ascending.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IdentifierTypeResponse> response = client.chemicalReferenceData()
            .chemicalListIdentifierType();
    // TODO: Handle 'response' of type List<IdentifierTypeResponse>
} catch (ChemicalListIdentifierTypeException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IdentifierTypeResponse>, ChemicalListIdentifierTypeError> result =
        client.chemicalReferenceData().chemicalListIdentifierTypeAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IdentifierTypeResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalListIdentifierTypeError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IdentifierTypeResponse](src/main/kotlin/com/chemicalinsightsapi/models/IdentifierTypeResponse.kt)&gt;</code>

**OnError**: <code>[ChemicalListIdentifierTypeException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListIdentifierTypeError.kt)</code> holding <code>[ChemicalListIdentifierTypeError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListIdentifierTypeError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IdentifierTypeResponse](src/main/kotlin/com/chemicalinsightsapi/models/IdentifierTypeResponse.kt)&gt;, [ChemicalListIdentifierTypeError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListIdentifierTypeError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;QcLevelResponse&gt; chemicalListQcLevel()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all records from mv_qc_levels ordered by weight ascending, then id ascending.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<QcLevelResponse> response = client.chemicalReferenceData().chemicalListQcLevel();
    // TODO: Handle 'response' of type List<QcLevelResponse>
} catch (ChemicalListQcLevelException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<QcLevelResponse>, ChemicalListQcLevelError> result = client.chemicalReferenceData()
        .chemicalListQcLevelAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<QcLevelResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalListQcLevelError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[QcLevelResponse](src/main/kotlin/com/chemicalinsightsapi/models/QcLevelResponse.kt)&gt;</code>

**OnError**: <code>[ChemicalListQcLevelException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListQcLevelError.kt)</code> holding <code>[ChemicalListQcLevelError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListQcLevelError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[QcLevelResponse](src/main/kotlin/com/chemicalinsightsapi/models/QcLevelResponse.kt)&gt;, [ChemicalListQcLevelError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListQcLevelError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ChemicalSearch

> Source: [ChemicalSearch](src/main/kotlin/com/chemicalinsightsapi/api/ChemicalSearch.kt)

<details>
<summary><code>List&lt;ChemicalBatchSearchResponse&gt; chemicalBatchSearchChemicalByEqual(ChemicalBatchSearchChemicalByEqualRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Accepts UTF-8 newline-separated terms (LF, CRLF or CR). Trims each line and ignores blank lines.
Uses the same normalization and equality lookup as GET equal, with no prefix/contains fallback.
The number of nonblank terms is limited to the shared batch maximum (see API limits), with 255 characters per
trimmed term (configurable) and 1,048,576 request-body bytes (configurable). Validates the whole batch before lookup.
Returns all exact matches, grouped by input order and ordered by rank, search value and id
within each term. Repeated inputs and duplicate chemicals are retained. isDuplicate is true
if a nonblank cichemId was already returned in this request, otherwise false.
Each unmatched term returns one row with null chemical fields, the submitted searchValue,
existing no-match messages in searchMsg and CASRN/InChIKey suggestions when available.
Matched rows have empty searchMsg and suggestions. No projection, sorting or result truncation.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ChemicalBatchSearchResponse> response = client.chemicalSearch()
            .chemicalBatchSearchChemicalByEqual(ChemicalBatchSearchChemicalByEqualRequest.builder()
                    .body("water\noxidane\n50000\nno-such-chemical")
                    .build());
    // TODO: Handle 'response' of type List<ChemicalBatchSearchResponse>
} catch (ChemicalBatchSearchChemicalByEqualException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ChemicalBatchSearchResponse>, ChemicalBatchSearchChemicalByEqualError> result =
        client.chemicalSearch().chemicalBatchSearchChemicalByEqualAsResult(
                ChemicalBatchSearchChemicalByEqualRequest.builder()
                        .body("water\noxidane\n50000\nno-such-chemical")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ChemicalBatchSearchResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalBatchSearchChemicalByEqualError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalBatchSearchChemicalByEqualRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalBatchSearchChemicalByEqualRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ChemicalBatchSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalBatchSearchResponse.kt)&gt;</code>

**OnError**: <code>[ChemicalBatchSearchChemicalByEqualException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchChemicalByEqualError.kt)</code> holding <code>[ChemicalBatchSearchChemicalByEqualError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchChemicalByEqualError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ChemicalBatchSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalBatchSearchResponse.kt)&gt;, [ChemicalBatchSearchChemicalByEqualError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchChemicalByEqualError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ChemicalSearchStandardSearchResponse chemicalSearchChemicalByContain(ChemicalSearchChemicalByContainRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Preprocesses the path word (trim + uppercase; EC, CASRN (leading zeros stripped), InChIKey and numeric values keep their dashes; unicode dashes normalized; otherwise hyphen replaced with space; LIKE wildcards escaped) and returns rows whose modified value contains the normalized word.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalSearchStandardSearchResponse response = client.chemicalSearch()
            .chemicalSearchChemicalByContain(ChemicalSearchChemicalByContainRequest.builder()
                    .word("chloride")
                    .build());
    // TODO: Handle 'response' of type ChemicalSearchStandardSearchResponse
} catch (ChemicalSearchChemicalByContainException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByContainError> result =
        client.chemicalSearch().chemicalSearchChemicalByContainAsResult(
                ChemicalSearchChemicalByContainRequest.builder().word("chloride").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalSearchStandardSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalSearchChemicalByContainError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalSearchChemicalByContainRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchChemicalByContainRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalSearchStandardSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt)</code>

**OnError**: <code>[ChemicalSearchChemicalByContainException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByContainError.kt)</code> holding <code>[ChemicalSearchChemicalByContainError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByContainError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalSearchStandardSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt), [ChemicalSearchChemicalByContainError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByContainError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ChemicalSearchStandardSearchResponse chemicalSearchChemicalByEqual(ChemicalSearchChemicalByEqualRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Preprocesses the path word (trim + uppercase; EC, CASRN (leading zeros stripped), InChIKey and numeric values keep their dashes; unicode dashes normalized; otherwise hyphen replaced with space; LIKE wildcards escaped) and returns rows whose modified value exactly matches the normalized word.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalSearchStandardSearchResponse response = client.chemicalSearch()
            .chemicalSearchChemicalByEqual(ChemicalSearchChemicalByEqualRequest.builder()
                    .word("50-00-0")
                    .build());
    // TODO: Handle 'response' of type ChemicalSearchStandardSearchResponse
} catch (ChemicalSearchChemicalByEqualException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByEqualError> result =
        client.chemicalSearch().chemicalSearchChemicalByEqualAsResult(
                ChemicalSearchChemicalByEqualRequest.builder().word("50-00-0").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalSearchStandardSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalSearchChemicalByEqualError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalSearchChemicalByEqualRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchChemicalByEqualRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalSearchStandardSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt)</code>

**OnError**: <code>[ChemicalSearchChemicalByEqualException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByEqualError.kt)</code> holding <code>[ChemicalSearchChemicalByEqualError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByEqualError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalSearchStandardSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt), [ChemicalSearchChemicalByEqualError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByEqualError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ChemicalSearchStandardSearchResponse chemicalSearchChemicalByStartWith(ChemicalSearchChemicalByStartWithRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Multi-step chemical search.

1. Pre-processing: trim + uppercase; EC numbers (NNN-NNN-N), CASRN (leading zeros stripped), InChIKeys and numeric values (e.g. partial CASRN `1912-24`) keep their dashes; unicode dashes are normalized; otherwise `-` is replaced by a space.
2. Exact step: rows whose modified value equals the word (or the word without spaces) for the configured identifier/name types.
3. Prefix step (skipped for CASRN, CI chemical/compound ids, DTXSID/DTXCID, or when the first exact hit is a CASRN): rows whose modified value starts with the word, limited to `top`. InChIKey values are included only when the word is at least 14 characters long.
4. Post-processing: exact rows first, de-duplicated by chemical (first row wins), limited to `top`.

No match returns `200` with empty `data`, explanatory `messages` and optional `suggestions` (e.g. a formatted CASRN for digits-only input, or related InChIKeys).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ChemicalSearchStandardSearchResponse response = client.chemicalSearch()
            .chemicalSearchChemicalByStartWith(ChemicalSearchChemicalByStartWithRequest.builder()
                    .word("water")
                    .top(100)
                    .build());
    // TODO: Handle 'response' of type ChemicalSearchStandardSearchResponse
} catch (ChemicalSearchChemicalByStartWithException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByStartWithError> result =
        client.chemicalSearch().chemicalSearchChemicalByStartWithAsResult(
                ChemicalSearchChemicalByStartWithRequest.builder().word("water").top(100).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ChemicalSearchStandardSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ChemicalSearchChemicalByStartWithError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ChemicalSearchChemicalByStartWithRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ChemicalSearchChemicalByStartWithRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ChemicalSearchStandardSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt)</code>

**OnError**: <code>[ChemicalSearchChemicalByStartWithException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByStartWithError.kt)</code> holding <code>[ChemicalSearchChemicalByStartWithError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByStartWithError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalSearchStandardSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt), [ChemicalSearchChemicalByStartWithError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByStartWithError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureCdrConsumer

> Source: [ExposureCdrConsumer](src/main/kotlin/com/chemicalinsightsapi/api/ExposureCdrConsumer.kt)

<details>
<summary><code>CdrConsumerDataFullSearchResponse exposureBatchSearchCdrConsumerDataByCichemId(ExposureBatchSearchCdrConsumerDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR consumer data records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrConsumerDataFullSearchResponse response = client.exposureCdrConsumer()
            .exposureBatchSearchCdrConsumerDataByCichemId(
                    ExposureBatchSearchCdrConsumerDataByCichemIdRequest.builder()
                            .body(CdrConsumerDataBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type CdrConsumerDataFullSearchResponse
} catch (ExposureBatchSearchCdrConsumerDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataFullSearchResponse, ExposureBatchSearchCdrConsumerDataByCichemIdError> result =
        client.exposureCdrConsumer().exposureBatchSearchCdrConsumerDataByCichemIdAsResult(
                ExposureBatchSearchCdrConsumerDataByCichemIdRequest.builder()
                        .body(CdrConsumerDataBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrConsumerDataFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchCdrConsumerDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchCdrConsumerDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCdrConsumerDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrConsumerDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchCdrConsumerDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerDataByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataFullSearchResponse.kt), [ExposureBatchSearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrConsumerSummaryFullSearchResponse exposureBatchSearchCdrConsumerSummaryByCichemId(ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR consumer summary records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrConsumerSummaryFullSearchResponse response = client.exposureCdrConsumer()
            .exposureBatchSearchCdrConsumerSummaryByCichemId(
                    ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest.builder()
                            .body(CdrConsumerSummaryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type CdrConsumerSummaryFullSearchResponse
} catch (ExposureBatchSearchCdrConsumerSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerSummaryFullSearchResponse, ExposureBatchSearchCdrConsumerSummaryByCichemIdError> result =
        client.exposureCdrConsumer().exposureBatchSearchCdrConsumerSummaryByCichemIdAsResult(
                ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest.builder()
                        .body(CdrConsumerSummaryBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrConsumerSummaryFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchCdrConsumerSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrConsumerSummaryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchCdrConsumerSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerSummaryByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerSummaryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryFullSearchResponse.kt), [ExposureBatchSearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrConsumerDataListResponse exposureListCdrConsumerData(ExposureListCdrConsumerDataRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full CDR consumer data records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrConsumerDataListResponse response = client.exposureCdrConsumer().exposureListCdrConsumerData(
            ExposureListCdrConsumerDataRequest.builder().build());
    // TODO: Handle 'response' of type CdrConsumerDataListResponse
} catch (ExposureListCdrConsumerDataException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataListResponse, ExposureListCdrConsumerDataError> result =
        client.exposureCdrConsumer().exposureListCdrConsumerDataAsResult(
                ExposureListCdrConsumerDataRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrConsumerDataListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListCdrConsumerDataError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListCdrConsumerDataRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCdrConsumerDataRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrConsumerDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataListResponse.kt)</code>

**OnError**: <code>[ExposureListCdrConsumerDataException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerDataError.kt)</code> holding <code>[ExposureListCdrConsumerDataError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerDataError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataListResponse.kt), [ExposureListCdrConsumerDataError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerDataError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrConsumerSummaryListResponse exposureListCdrConsumerSummary(ExposureListCdrConsumerSummaryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full CDR consumer summary records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrConsumerSummaryListResponse response = client.exposureCdrConsumer()
            .exposureListCdrConsumerSummary(ExposureListCdrConsumerSummaryRequest.builder()
                    .build());
    // TODO: Handle 'response' of type CdrConsumerSummaryListResponse
} catch (ExposureListCdrConsumerSummaryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerSummaryListResponse, ExposureListCdrConsumerSummaryError> result =
        client.exposureCdrConsumer().exposureListCdrConsumerSummaryAsResult(
                ExposureListCdrConsumerSummaryRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrConsumerSummaryListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListCdrConsumerSummaryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListCdrConsumerSummaryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCdrConsumerSummaryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrConsumerSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryListResponse.kt)</code>

**OnError**: <code>[ExposureListCdrConsumerSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerSummaryError.kt)</code> holding <code>[ExposureListCdrConsumerSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerSummaryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryListResponse.kt), [ExposureListCdrConsumerSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerSummaryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrConsumerDataResponse exposureSearchCdrConsumerDataByCichemId(ExposureSearchCdrConsumerDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR consumer and commercial use data for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrConsumerDataResponse response = client.exposureCdrConsumer()
            .exposureSearchCdrConsumerDataByCichemId(
                    ExposureSearchCdrConsumerDataByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type CdrConsumerDataResponse
} catch (ExposureSearchCdrConsumerDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataResponse, ExposureSearchCdrConsumerDataByCichemIdError> result =
        client.exposureCdrConsumer().exposureSearchCdrConsumerDataByCichemIdAsResult(
                ExposureSearchCdrConsumerDataByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrConsumerDataResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchCdrConsumerDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchCdrConsumerDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCdrConsumerDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrConsumerDataResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataResponse.kt)</code>

**OnError**: <code>[ExposureSearchCdrConsumerDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerDataByCichemIdError.kt)</code> holding <code>[ExposureSearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataResponse.kt), [ExposureSearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrConsumerSummaryResponse exposureSearchCdrConsumerSummaryByCichemId(ExposureSearchCdrConsumerSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns summary of commercial or consumer use categories for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrConsumerSummaryResponse response = client.exposureCdrConsumer()
            .exposureSearchCdrConsumerSummaryByCichemId(
                    ExposureSearchCdrConsumerSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type CdrConsumerSummaryResponse
} catch (ExposureSearchCdrConsumerSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerSummaryResponse, ExposureSearchCdrConsumerSummaryByCichemIdError> result =
        client.exposureCdrConsumer().exposureSearchCdrConsumerSummaryByCichemIdAsResult(
                ExposureSearchCdrConsumerSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrConsumerSummaryResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchCdrConsumerSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchCdrConsumerSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCdrConsumerSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrConsumerSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryResponse.kt)</code>

**OnError**: <code>[ExposureSearchCdrConsumerSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryResponse.kt), [ExposureSearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureCdrIndustrial

> Source: [ExposureCdrIndustrial](src/main/kotlin/com/chemicalinsightsapi/api/ExposureCdrIndustrial.kt)

<details>
<summary><code>CdrIndustrialDataFullSearchResponse exposureBatchSearchCdrIndustrialDataByCichemId(ExposureBatchSearchCdrIndustrialDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR industrial data records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrIndustrialDataFullSearchResponse response = client.exposureCdrIndustrial()
            .exposureBatchSearchCdrIndustrialDataByCichemId(
                    ExposureBatchSearchCdrIndustrialDataByCichemIdRequest.builder()
                            .body(CdrIndustrialDataBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type CdrIndustrialDataFullSearchResponse
} catch (ExposureBatchSearchCdrIndustrialDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataFullSearchResponse, ExposureBatchSearchCdrIndustrialDataByCichemIdError> result =
        client.exposureCdrIndustrial().exposureBatchSearchCdrIndustrialDataByCichemIdAsResult(
                ExposureBatchSearchCdrIndustrialDataByCichemIdRequest.builder()
                        .body(CdrIndustrialDataBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrIndustrialDataFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchCdrIndustrialDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchCdrIndustrialDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCdrIndustrialDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrIndustrialDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchCdrIndustrialDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialDataByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataFullSearchResponse.kt), [ExposureBatchSearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrIndustrialSummaryFullSearchResponse exposureBatchSearchCdrIndustrialSummaryByCichemId(ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR industrial summary records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrIndustrialSummaryFullSearchResponse response = client.exposureCdrIndustrial()
            .exposureBatchSearchCdrIndustrialSummaryByCichemId(
                    ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest.builder()
                            .body(CdrIndustrialSummaryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type CdrIndustrialSummaryFullSearchResponse
} catch (ExposureBatchSearchCdrIndustrialSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialSummaryFullSearchResponse, ExposureBatchSearchCdrIndustrialSummaryByCichemIdError> result =
        client.exposureCdrIndustrial().exposureBatchSearchCdrIndustrialSummaryByCichemIdAsResult(
                ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest.builder()
                        .body(CdrIndustrialSummaryBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrIndustrialSummaryFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchCdrIndustrialSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrIndustrialSummaryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchCdrIndustrialSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialSummaryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryFullSearchResponse.kt), [ExposureBatchSearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrIndustrialDataListResponse exposureListCdrIndustrialData(ExposureListCdrIndustrialDataRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full CDR industrial data records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrIndustrialDataListResponse response = client.exposureCdrIndustrial()
            .exposureListCdrIndustrialData(ExposureListCdrIndustrialDataRequest.builder().build());
    // TODO: Handle 'response' of type CdrIndustrialDataListResponse
} catch (ExposureListCdrIndustrialDataException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataListResponse, ExposureListCdrIndustrialDataError> result =
        client.exposureCdrIndustrial().exposureListCdrIndustrialDataAsResult(
                ExposureListCdrIndustrialDataRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrIndustrialDataListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListCdrIndustrialDataError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListCdrIndustrialDataRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCdrIndustrialDataRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrIndustrialDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataListResponse.kt)</code>

**OnError**: <code>[ExposureListCdrIndustrialDataException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialDataError.kt)</code> holding <code>[ExposureListCdrIndustrialDataError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialDataError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataListResponse.kt), [ExposureListCdrIndustrialDataError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialDataError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrIndustrialSummaryListResponse exposureListCdrIndustrialSummary(ExposureListCdrIndustrialSummaryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full CDR industrial summary records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrIndustrialSummaryListResponse response = client.exposureCdrIndustrial()
            .exposureListCdrIndustrialSummary(ExposureListCdrIndustrialSummaryRequest.builder()
                    .build());
    // TODO: Handle 'response' of type CdrIndustrialSummaryListResponse
} catch (ExposureListCdrIndustrialSummaryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialSummaryListResponse, ExposureListCdrIndustrialSummaryError> result =
        client.exposureCdrIndustrial().exposureListCdrIndustrialSummaryAsResult(
                ExposureListCdrIndustrialSummaryRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrIndustrialSummaryListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListCdrIndustrialSummaryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListCdrIndustrialSummaryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCdrIndustrialSummaryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrIndustrialSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryListResponse.kt)</code>

**OnError**: <code>[ExposureListCdrIndustrialSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialSummaryError.kt)</code> holding <code>[ExposureListCdrIndustrialSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialSummaryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryListResponse.kt), [ExposureListCdrIndustrialSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialSummaryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrIndustrialDataResponse exposureSearchCdrIndustrialDataByCichemId(ExposureSearchCdrIndustrialDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns CDR industrial use data for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrIndustrialDataResponse response = client.exposureCdrIndustrial()
            .exposureSearchCdrIndustrialDataByCichemId(
                    ExposureSearchCdrIndustrialDataByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type CdrIndustrialDataResponse
} catch (ExposureSearchCdrIndustrialDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataResponse, ExposureSearchCdrIndustrialDataByCichemIdError> result =
        client.exposureCdrIndustrial().exposureSearchCdrIndustrialDataByCichemIdAsResult(
                ExposureSearchCdrIndustrialDataByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrIndustrialDataResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchCdrIndustrialDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchCdrIndustrialDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCdrIndustrialDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrIndustrialDataResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataResponse.kt)</code>

**OnError**: <code>[ExposureSearchCdrIndustrialDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialDataByCichemIdError.kt)</code> holding <code>[ExposureSearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataResponse.kt), [ExposureSearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CdrIndustrialSummaryResponse exposureSearchCdrIndustrialSummaryByCichemId(ExposureSearchCdrIndustrialSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns summary of industrial use NAICS categories for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CdrIndustrialSummaryResponse response = client.exposureCdrIndustrial()
            .exposureSearchCdrIndustrialSummaryByCichemId(
                    ExposureSearchCdrIndustrialSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type CdrIndustrialSummaryResponse
} catch (ExposureSearchCdrIndustrialSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialSummaryResponse, ExposureSearchCdrIndustrialSummaryByCichemIdError> result =
        client.exposureCdrIndustrial().exposureSearchCdrIndustrialSummaryByCichemIdAsResult(
                ExposureSearchCdrIndustrialSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CdrIndustrialSummaryResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchCdrIndustrialSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchCdrIndustrialSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCdrIndustrialSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CdrIndustrialSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryResponse.kt)</code>

**OnError**: <code>[ExposureSearchCdrIndustrialSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryResponse.kt), [ExposureSearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureCache

> Source: [ExposureCache](src/main/kotlin/com/chemicalinsightsapi/api/ExposureCache.kt)

<details>
<summary><code>List&lt;CacheStatusResponse&gt; getExposureCacheStatuses()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns the list of exposure cache names, statuses, and last successful refresh timestamps.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<CacheStatusResponse> response = client.exposureCache().getExposureCacheStatuses();
    // TODO: Handle 'response' of type List<CacheStatusResponse>
} catch (GetExposureCacheStatusesException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CacheStatusResponse>, GetExposureCacheStatusesError> result = client.exposureCache()
        .getExposureCacheStatusesAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<CacheStatusResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetExposureCacheStatusesError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[CacheStatusResponse](src/main/kotlin/com/chemicalinsightsapi/models/CacheStatusResponse.kt)&gt;</code>

**OnError**: <code>[GetExposureCacheStatusesException](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCacheStatusesError.kt)</code> holding <code>[GetExposureCacheStatusesError](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCacheStatusesError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[CacheStatusResponse](src/main/kotlin/com/chemicalinsightsapi/models/CacheStatusResponse.kt)&gt;, [GetExposureCacheStatusesError](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCacheStatusesError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;ExposureCardResponse&gt; getExposureCardSnapshot()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns the current exposure card cache snapshot with per-source cichemCount and global totalCount values. During refresh the endpoint returns an empty array.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ExposureCardResponse> response = client.exposureCache().getExposureCardSnapshot();
    // TODO: Handle 'response' of type List<ExposureCardResponse>
} catch (GetExposureCardSnapshotException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureCardResponse>, GetExposureCardSnapshotError> result = client.exposureCache()
        .getExposureCardSnapshotAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ExposureCardResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetExposureCardSnapshotError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ExposureCardResponse](src/main/kotlin/com/chemicalinsightsapi/models/ExposureCardResponse.kt)&gt;</code>

**OnError**: <code>[GetExposureCardSnapshotException](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCardSnapshotError.kt)</code> holding <code>[GetExposureCardSnapshotError](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCardSnapshotError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureCardResponse](src/main/kotlin/com/chemicalinsightsapi/models/ExposureCardResponse.kt)&gt;, [GetExposureCardSnapshotError](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCardSnapshotError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureEmission

> Source: [ExposureEmission](src/main/kotlin/com/chemicalinsightsapi/api/ExposureEmission.kt)

<details>
<summary><code>List&lt;EmissionProjectionResponse&gt; exposureBatchSearchEmissionByCichemId(ExposureBatchSearchEmissionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns emission records for multiple chemical IDs. Supports projection selection through the projection query parameter (default detail).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<EmissionProjectionResponse> response = client.exposureEmission()
            .exposureBatchSearchEmissionByCichemId(
                    ExposureBatchSearchEmissionByCichemIdRequest.builder()
                            .body(EmissionCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(EmissionProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<EmissionProjectionResponse>
} catch (ExposureBatchSearchEmissionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<EmissionProjectionResponse>, ExposureBatchSearchEmissionByCichemIdError> result =
        client.exposureEmission().exposureBatchSearchEmissionByCichemIdAsResult(
                ExposureBatchSearchEmissionByCichemIdRequest.builder()
                        .body(EmissionCichemIdBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(EmissionProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<EmissionProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchEmissionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchEmissionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchEmissionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[EmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchEmissionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[EmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt)&gt;, [ExposureBatchSearchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchEmissionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;PredictedEmissionProjectionResponse&gt; exposureBatchSearchPredictedEmissionByCichemId(ExposureBatchSearchPredictedEmissionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted emission records for multiple chemical IDs. Supports projection selection through the projection query parameter (default detail).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<PredictedEmissionProjectionResponse> response = client.exposureEmission()
            .exposureBatchSearchPredictedEmissionByCichemId(
                    ExposureBatchSearchPredictedEmissionByCichemIdRequest.builder()
                            .body(EmissionCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(EmissionProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<PredictedEmissionProjectionResponse>
} catch (ExposureBatchSearchPredictedEmissionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<PredictedEmissionProjectionResponse>, ExposureBatchSearchPredictedEmissionByCichemIdError> result =
        client.exposureEmission().exposureBatchSearchPredictedEmissionByCichemIdAsResult(
                ExposureBatchSearchPredictedEmissionByCichemIdRequest.builder()
                        .body(EmissionCichemIdBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(EmissionProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<PredictedEmissionProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchPredictedEmissionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchPredictedEmissionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchPredictedEmissionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[PredictedEmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/PredictedEmissionProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchPredictedEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedEmissionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[PredictedEmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/PredictedEmissionProjectionResponse.kt)&gt;, [ExposureBatchSearchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedEmissionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;ProductionUseProjectionResponse&gt; exposureBatchSearchProductionUseByCichemId(ExposureBatchSearchProductionUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns production and use volume records for multiple chemical IDs. Supports projection selection through the projection query parameter (default detail).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ProductionUseProjectionResponse> response = client.exposureEmission()
            .exposureBatchSearchProductionUseByCichemId(
                    ExposureBatchSearchProductionUseByCichemIdRequest.builder()
                            .body(EmissionCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(ProductionUseProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<ProductionUseProjectionResponse>
} catch (ExposureBatchSearchProductionUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ProductionUseProjectionResponse>, ExposureBatchSearchProductionUseByCichemIdError> result =
        client.exposureEmission().exposureBatchSearchProductionUseByCichemIdAsResult(
                ExposureBatchSearchProductionUseByCichemIdRequest.builder()
                        .body(EmissionCichemIdBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(ProductionUseProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ProductionUseProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchProductionUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchProductionUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchProductionUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ProductionUseProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ProductionUseProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchProductionUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductionUseByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductionUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ProductionUseProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ProductionUseProjectionResponse.kt)&gt;, [ExposureBatchSearchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductionUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>EmissionListResponse exposureListEmission(ExposureListEmissionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full emission records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    EmissionListResponse response = client.exposureEmission().exposureListEmission(
            ExposureListEmissionRequest.builder().build());
    // TODO: Handle 'response' of type EmissionListResponse
} catch (ExposureListEmissionException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<EmissionListResponse, ExposureListEmissionError> result = client.exposureEmission()
        .exposureListEmissionAsResult(ExposureListEmissionRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<EmissionListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListEmissionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListEmissionRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListEmissionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[EmissionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/EmissionListResponse.kt)</code>

**OnError**: <code>[ExposureListEmissionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListEmissionError.kt)</code> holding <code>[ExposureListEmissionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListEmissionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[EmissionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/EmissionListResponse.kt), [ExposureListEmissionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListEmissionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PredictedEmissionListResponse exposureListPredictedEmission(ExposureListPredictedEmissionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full predicted emission records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PredictedEmissionListResponse response = client.exposureEmission()
            .exposureListPredictedEmission(ExposureListPredictedEmissionRequest.builder().build());
    // TODO: Handle 'response' of type PredictedEmissionListResponse
} catch (ExposureListPredictedEmissionException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedEmissionListResponse, ExposureListPredictedEmissionError> result =
        client.exposureEmission().exposureListPredictedEmissionAsResult(
                ExposureListPredictedEmissionRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PredictedEmissionListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListPredictedEmissionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListPredictedEmissionRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListPredictedEmissionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PredictedEmissionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedEmissionListResponse.kt)</code>

**OnError**: <code>[ExposureListPredictedEmissionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedEmissionError.kt)</code> holding <code>[ExposureListPredictedEmissionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedEmissionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PredictedEmissionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedEmissionListResponse.kt), [ExposureListPredictedEmissionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedEmissionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ProductionUseListResponse exposureListProductionUse(ExposureListProductionUseRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full production use records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductionUseListResponse response = client.exposureEmission().exposureListProductionUse(
            ExposureListProductionUseRequest.builder().build());
    // TODO: Handle 'response' of type ProductionUseListResponse
} catch (ExposureListProductionUseException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductionUseListResponse, ExposureListProductionUseError> result =
        client.exposureEmission().exposureListProductionUseAsResult(
                ExposureListProductionUseRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductionUseListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListProductionUseError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListProductionUseRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListProductionUseRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductionUseListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductionUseListResponse.kt)</code>

**OnError**: <code>[ExposureListProductionUseException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductionUseError.kt)</code> holding <code>[ExposureListProductionUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductionUseError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductionUseListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductionUseListResponse.kt), [ExposureListProductionUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductionUseError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;EmissionProjectionResponse&gt; exposureSearchEmissionByCichemId(ExposureSearchEmissionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns emission records for the given chemical ID. Supports optional projection parameter to control response detail level (default detail).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<EmissionProjectionResponse> response = client.exposureEmission()
            .exposureSearchEmissionByCichemId(ExposureSearchEmissionByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(EmissionProjection.DETAIL)
                    .build());
    // TODO: Handle 'response' of type List<EmissionProjectionResponse>
} catch (ExposureSearchEmissionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<EmissionProjectionResponse>, ExposureSearchEmissionByCichemIdError> result =
        client.exposureEmission().exposureSearchEmissionByCichemIdAsResult(
                ExposureSearchEmissionByCichemIdRequest.builder()
                        .cichemId("DTXCID...")
                        .projection(EmissionProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<EmissionProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchEmissionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchEmissionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchEmissionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[EmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchEmissionByCichemIdError.kt)</code> holding <code>[ExposureSearchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[EmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt)&gt;, [ExposureSearchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchEmissionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;EmissionProjectionResponse&gt; exposureSearchPredictedEmissionByCichemId(ExposureSearchPredictedEmissionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted emission records for the given chemical ID. Supports optional projection parameter to control response detail level.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<EmissionProjectionResponse> response = client.exposureEmission()
            .exposureSearchPredictedEmissionByCichemId(
                    ExposureSearchPredictedEmissionByCichemIdRequest.builder()
                            .cichemId("DTXCID...")
                            .projection(EmissionProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<EmissionProjectionResponse>
} catch (ExposureSearchPredictedEmissionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<EmissionProjectionResponse>, ExposureSearchPredictedEmissionByCichemIdError> result =
        client.exposureEmission().exposureSearchPredictedEmissionByCichemIdAsResult(
                ExposureSearchPredictedEmissionByCichemIdRequest.builder()
                        .cichemId("DTXCID...")
                        .projection(EmissionProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<EmissionProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchPredictedEmissionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchPredictedEmissionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchPredictedEmissionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[EmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchPredictedEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedEmissionByCichemIdError.kt)</code> holding <code>[ExposureSearchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[EmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt)&gt;, [ExposureSearchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedEmissionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;ProductionUseProjectionResponse&gt; exposureSearchProductionUseByCichemId(ExposureSearchProductionUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns production and use volume records for the given chemical ID. Supports optional projection parameter to control response detail level.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ProductionUseProjectionResponse> response = client.exposureEmission()
            .exposureSearchProductionUseByCichemId(
                    ExposureSearchProductionUseByCichemIdRequest.builder()
                            .cichemId("DTXCID...")
                            .projection(ProductionUseProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<ProductionUseProjectionResponse>
} catch (ExposureSearchProductionUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ProductionUseProjectionResponse>, ExposureSearchProductionUseByCichemIdError> result =
        client.exposureEmission().exposureSearchProductionUseByCichemIdAsResult(
                ExposureSearchProductionUseByCichemIdRequest.builder()
                        .cichemId("DTXCID...")
                        .projection(ProductionUseProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ProductionUseProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchProductionUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchProductionUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchProductionUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ProductionUseProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ProductionUseProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchProductionUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductionUseByCichemIdError.kt)</code> holding <code>[ExposureSearchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductionUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ProductionUseProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ProductionUseProjectionResponse.kt)&gt;, [ExposureSearchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductionUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureFunctionalUse

> Source: [ExposureFunctionalUse](src/main/kotlin/com/chemicalinsightsapi/api/ExposureFunctionalUse.kt)

<details>
<summary><code>FunctionalUseFullSearchResponse exposureBatchSearchCollectedFunctionalUseByCichemId(ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns collected functional use data records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    FunctionalUseFullSearchResponse response = client.exposureFunctionalUse()
            .exposureBatchSearchCollectedFunctionalUseByCichemId(
                    ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest.builder()
                            .body(FunctionalUseBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type FunctionalUseFullSearchResponse
} catch (ExposureBatchSearchCollectedFunctionalUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseFullSearchResponse, ExposureBatchSearchCollectedFunctionalUseByCichemIdError> result =
        client.exposureFunctionalUse().exposureBatchSearchCollectedFunctionalUseByCichemIdAsResult(
                ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest.builder()
                        .body(FunctionalUseBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<FunctionalUseFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchCollectedFunctionalUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[FunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchCollectedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCollectedFunctionalUseByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCollectedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseFullSearchResponse.kt), [ExposureBatchSearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCollectedFunctionalUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PredictedFunctionalUseFullSearchResponse exposureBatchSearchPredictedFunctionalUseByCichemId(ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted functional use for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PredictedFunctionalUseFullSearchResponse response = client.exposureFunctionalUse()
            .exposureBatchSearchPredictedFunctionalUseByCichemId(
                    ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest.builder()
                            .body(PredictedFunctionalUseBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type PredictedFunctionalUseFullSearchResponse
} catch (ExposureBatchSearchPredictedFunctionalUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseFullSearchResponse, ExposureBatchSearchPredictedFunctionalUseByCichemIdError> result =
        client.exposureFunctionalUse().exposureBatchSearchPredictedFunctionalUseByCichemIdAsResult(
                ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest.builder()
                        .body(PredictedFunctionalUseBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PredictedFunctionalUseFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchPredictedFunctionalUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PredictedFunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchPredictedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedFunctionalUseByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseFullSearchResponse.kt), [ExposureBatchSearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedFunctionalUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>FunctionalUseListResponse exposureListCollectedFunctionalUse(ExposureListCollectedFunctionalUseRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full collected functional use records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    FunctionalUseListResponse response = client.exposureFunctionalUse()
            .exposureListCollectedFunctionalUse(ExposureListCollectedFunctionalUseRequest.builder()
                    .build());
    // TODO: Handle 'response' of type FunctionalUseListResponse
} catch (ExposureListCollectedFunctionalUseException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseListResponse, ExposureListCollectedFunctionalUseError> result =
        client.exposureFunctionalUse().exposureListCollectedFunctionalUseAsResult(
                ExposureListCollectedFunctionalUseRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<FunctionalUseListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListCollectedFunctionalUseError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListCollectedFunctionalUseRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListCollectedFunctionalUseRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[FunctionalUseListResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseListResponse.kt)</code>

**OnError**: <code>[ExposureListCollectedFunctionalUseException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCollectedFunctionalUseError.kt)</code> holding <code>[ExposureListCollectedFunctionalUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCollectedFunctionalUseError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionalUseListResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseListResponse.kt), [ExposureListCollectedFunctionalUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCollectedFunctionalUseError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PredictedFunctionalUseListResponse exposureListPredictedFunctionalUse(ExposureListPredictedFunctionalUseRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full predicted functional use records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PredictedFunctionalUseListResponse response = client.exposureFunctionalUse()
            .exposureListPredictedFunctionalUse(ExposureListPredictedFunctionalUseRequest.builder()
                    .build());
    // TODO: Handle 'response' of type PredictedFunctionalUseListResponse
} catch (ExposureListPredictedFunctionalUseException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseListResponse, ExposureListPredictedFunctionalUseError> result =
        client.exposureFunctionalUse().exposureListPredictedFunctionalUseAsResult(
                ExposureListPredictedFunctionalUseRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PredictedFunctionalUseListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListPredictedFunctionalUseError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListPredictedFunctionalUseRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListPredictedFunctionalUseRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PredictedFunctionalUseListResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseListResponse.kt)</code>

**OnError**: <code>[ExposureListPredictedFunctionalUseException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedFunctionalUseError.kt)</code> holding <code>[ExposureListPredictedFunctionalUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedFunctionalUseError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseListResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseListResponse.kt), [ExposureListPredictedFunctionalUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedFunctionalUseError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>FunctionalUseResponse exposureSearchCollectedFunctionalUseByCichemId(ExposureSearchCollectedFunctionalUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns collected functional use data for a given Chemical Insights Chemical Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    FunctionalUseResponse response = client.exposureFunctionalUse()
            .exposureSearchCollectedFunctionalUseByCichemId(
                    ExposureSearchCollectedFunctionalUseByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type FunctionalUseResponse
} catch (ExposureSearchCollectedFunctionalUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseResponse, ExposureSearchCollectedFunctionalUseByCichemIdError> result =
        client.exposureFunctionalUse().exposureSearchCollectedFunctionalUseByCichemIdAsResult(
                ExposureSearchCollectedFunctionalUseByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<FunctionalUseResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchCollectedFunctionalUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchCollectedFunctionalUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchCollectedFunctionalUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[FunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseResponse.kt)</code>

**OnError**: <code>[ExposureSearchCollectedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCollectedFunctionalUseByCichemIdError.kt)</code> holding <code>[ExposureSearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCollectedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseResponse.kt), [ExposureSearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCollectedFunctionalUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PredictedFunctionalUseResponse exposureSearchPredictedFunctionalUseByCichemId(ExposureSearchPredictedFunctionalUseByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted functional use data for a given Chemical Insights Chemical Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PredictedFunctionalUseResponse response = client.exposureFunctionalUse()
            .exposureSearchPredictedFunctionalUseByCichemId(
                    ExposureSearchPredictedFunctionalUseByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type PredictedFunctionalUseResponse
} catch (ExposureSearchPredictedFunctionalUseByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseResponse, ExposureSearchPredictedFunctionalUseByCichemIdError> result =
        client.exposureFunctionalUse().exposureSearchPredictedFunctionalUseByCichemIdAsResult(
                ExposureSearchPredictedFunctionalUseByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PredictedFunctionalUseResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchPredictedFunctionalUseByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchPredictedFunctionalUseByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchPredictedFunctionalUseByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PredictedFunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseResponse.kt)</code>

**OnError**: <code>[ExposureSearchPredictedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedFunctionalUseByCichemIdError.kt)</code> holding <code>[ExposureSearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseResponse.kt), [ExposureSearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedFunctionalUseByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureHttk

> Source: [ExposureHttk](src/main/kotlin/com/chemicalinsightsapi/api/ExposureHttk.kt)

<details>
<summary><code>List&lt;HttkFullResponse&gt; exposureBatchSearchHttkByCichemId(ExposureBatchSearchHttkByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life and total clearance, for multiple Chemical Insights identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttkFullResponse> response = client.exposureHttk().exposureBatchSearchHttkByCichemId(
            ExposureBatchSearchHttkByCichemIdRequest.builder()
                    .body(HttkBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<HttkFullResponse>
} catch (ExposureBatchSearchHttkByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkFullResponse>, ExposureBatchSearchHttkByCichemIdError> result =
        client.exposureHttk().exposureBatchSearchHttkByCichemIdAsResult(
                ExposureBatchSearchHttkByCichemIdRequest.builder()
                        .body(HttkBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttkFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchHttkByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchHttkByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchHttkByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchHttkByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchHttkByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchHttkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchHttkByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkFullResponse.kt)&gt;, [ExposureBatchSearchHttkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchHttkByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>HttkListResponse exposureListHttk(ExposureListHttkRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full HTTK records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    HttkListResponse response = client.exposureHttk().exposureListHttk(
            ExposureListHttkRequest.builder().build());
    // TODO: Handle 'response' of type HttkListResponse
} catch (ExposureListHttkException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HttkListResponse, ExposureListHttkError> result = client.exposureHttk()
        .exposureListHttkAsResult(ExposureListHttkRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<HttkListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListHttkError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListHttkRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListHttkRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[HttkListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkListResponse.kt)</code>

**OnError**: <code>[ExposureListHttkException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListHttkError.kt)</code> holding <code>[ExposureListHttkError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListHttkError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HttkListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkListResponse.kt), [ExposureListHttkError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListHttkError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HttkFullResponse&gt; exposureSearchHttkByCichemId(ExposureSearchHttkByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns toxicokinetic parameters predicted using HTTK models, including chemical half-life and total clearance, for a specific Chemical Insights identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttkFullResponse> response = client.exposureHttk().exposureSearchHttkByCichemId(
            ExposureSearchHttkByCichemIdRequest.builder().cichemId("CICHEM000255695").build());
    // TODO: Handle 'response' of type List<HttkFullResponse>
} catch (ExposureSearchHttkByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkFullResponse>, ExposureSearchHttkByCichemIdError> result = client.exposureHttk()
        .exposureSearchHttkByCichemIdAsResult(ExposureSearchHttkByCichemIdRequest.builder()
                .cichemId("CICHEM000255695")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttkFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchHttkByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchHttkByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchHttkByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchHttkByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchHttkByCichemIdError.kt)</code> holding <code>[ExposureSearchHttkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchHttkByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkFullResponse.kt)&gt;, [ExposureSearchHttkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchHttkByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureIvive

> Source: [ExposureIvive](src/main/kotlin/com/chemicalinsightsapi/api/ExposureIvive.kt)

<details>
<summary><code>List&lt;IviveFullResponse&gt; exposureBatchSearchIviveByCichemId(ExposureBatchSearchIviveByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns IVIVE factors predicted with HTTK for multiple Chemical Insights identifiers. These factors convert in vitro bioactive concentrations into administered equivalent doses.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IviveFullResponse> response = client.exposureIvive().exposureBatchSearchIviveByCichemId(
            ExposureBatchSearchIviveByCichemIdRequest.builder()
                    .body(IviveBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                            .build())
                    .build());
    // TODO: Handle 'response' of type List<IviveFullResponse>
} catch (ExposureBatchSearchIviveByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveFullResponse>, ExposureBatchSearchIviveByCichemIdError> result =
        client.exposureIvive().exposureBatchSearchIviveByCichemIdAsResult(
                ExposureBatchSearchIviveByCichemIdRequest.builder()
                        .body(IviveBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IviveFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchIviveByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchIviveByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIviveByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchIviveByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIviveByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveFullResponse.kt)&gt;, [ExposureBatchSearchIviveByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;IviveChemicalProjectionResponse&gt; exposureBatchSearchIviveChemicalByCichemId(ExposureBatchSearchIviveChemicalByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns physico-chemical property records matching the provided Chemical Insights identifiers. Supports detail (default) and cipher-ivive-chemicals projections, selected by the projection query parameter. The cipher-ivive-chemicals projection uses property-specific ordering. This dataset is intended to be replaced with the ROCprop API.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IviveChemicalProjectionResponse> response = client.exposureIvive()
            .exposureBatchSearchIviveChemicalByCichemId(
                    ExposureBatchSearchIviveChemicalByCichemIdRequest.builder()
                            .body(IviveChemicalBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(IviveChemicalProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<IviveChemicalProjectionResponse>
} catch (ExposureBatchSearchIviveChemicalByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveChemicalProjectionResponse>, ExposureBatchSearchIviveChemicalByCichemIdError> result =
        client.exposureIvive().exposureBatchSearchIviveChemicalByCichemIdAsResult(
                ExposureBatchSearchIviveChemicalByCichemIdRequest.builder()
                        .body(IviveChemicalBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(IviveChemicalProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IviveChemicalProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchIviveChemicalByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchIviveChemicalByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIviveChemicalByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IviveChemicalProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IviveChemicalProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchIviveChemicalByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveChemicalByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIviveChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveChemicalByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveChemicalProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IviveChemicalProjectionResponse.kt)&gt;, [ExposureBatchSearchIviveChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveChemicalByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>IviveListResponse exposureListIvive(ExposureListIviveRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full IVIVE records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    IviveListResponse response = client.exposureIvive().exposureListIvive(
            ExposureListIviveRequest.builder().build());
    // TODO: Handle 'response' of type IviveListResponse
} catch (ExposureListIviveException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IviveListResponse, ExposureListIviveError> result = client.exposureIvive()
        .exposureListIviveAsResult(ExposureListIviveRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<IviveListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListIviveError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListIviveRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIviveRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[IviveListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveListResponse.kt)</code>

**OnError**: <code>[ExposureListIviveException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveError.kt)</code> holding <code>[ExposureListIviveError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IviveListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveListResponse.kt), [ExposureListIviveError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>IviveChemicalListResponse exposureListIviveChemical(ExposureListIviveChemicalRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full IVIVE chemical property records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    IviveChemicalListResponse response = client.exposureIvive().exposureListIviveChemical(
            ExposureListIviveChemicalRequest.builder().build());
    // TODO: Handle 'response' of type IviveChemicalListResponse
} catch (ExposureListIviveChemicalException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IviveChemicalListResponse, ExposureListIviveChemicalError> result = client.exposureIvive()
        .exposureListIviveChemicalAsResult(ExposureListIviveChemicalRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<IviveChemicalListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListIviveChemicalError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListIviveChemicalRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIviveChemicalRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[IviveChemicalListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveChemicalListResponse.kt)</code>

**OnError**: <code>[ExposureListIviveChemicalException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveChemicalError.kt)</code> holding <code>[ExposureListIviveChemicalError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveChemicalError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IviveChemicalListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveChemicalListResponse.kt), [ExposureListIviveChemicalError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveChemicalError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;IviveFullResponse&gt; exposureSearchIviveByCichemId(ExposureSearchIviveByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns IVIVE factors predicted with HTTK for a specific Chemical Insights identifier. These factors convert in vitro bioactive concentrations into administered equivalent doses.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IviveFullResponse> response = client.exposureIvive().exposureSearchIviveByCichemId(
            ExposureSearchIviveByCichemIdRequest.builder().cichemId("CICHEM000255695").build());
    // TODO: Handle 'response' of type List<IviveFullResponse>
} catch (ExposureSearchIviveByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveFullResponse>, ExposureSearchIviveByCichemIdError> result =
        client.exposureIvive().exposureSearchIviveByCichemIdAsResult(
                ExposureSearchIviveByCichemIdRequest.builder().cichemId("CICHEM000255695").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IviveFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchIviveByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchIviveByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIviveByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchIviveByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveByCichemIdError.kt)</code> holding <code>[ExposureSearchIviveByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveFullResponse.kt)&gt;, [ExposureSearchIviveByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;IviveChemicalProjectionResponse&gt; exposureSearchIviveChemicalByCichemId(ExposureSearchIviveChemicalByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns physico-chemical property records matching the specified Chemical Insights identifier. Supports detail (default) and cipher-ivive-chemicals projections. This dataset is intended to be replaced with the ROCprop API.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IviveChemicalProjectionResponse> response = client.exposureIvive()
            .exposureSearchIviveChemicalByCichemId(
                    ExposureSearchIviveChemicalByCichemIdRequest.builder()
                            .cichemId("CICHEM000255695")
                            .projection(IviveChemicalProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<IviveChemicalProjectionResponse>
} catch (ExposureSearchIviveChemicalByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveChemicalProjectionResponse>, ExposureSearchIviveChemicalByCichemIdError> result =
        client.exposureIvive().exposureSearchIviveChemicalByCichemIdAsResult(
                ExposureSearchIviveChemicalByCichemIdRequest.builder()
                        .cichemId("CICHEM000255695")
                        .projection(IviveChemicalProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IviveChemicalProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchIviveChemicalByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchIviveChemicalByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIviveChemicalByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IviveChemicalProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IviveChemicalProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchIviveChemicalByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveChemicalByCichemIdError.kt)</code> holding <code>[ExposureSearchIviveChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveChemicalByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveChemicalProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IviveChemicalProjectionResponse.kt)&gt;, [ExposureSearchIviveChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveChemicalByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureIviveInVivo

> Source: [ExposureIviveInVivo](src/main/kotlin/com/chemicalinsightsapi/api/ExposureIviveInVivo.kt)

<details>
<summary><code>List&lt;IviveInVivoFullResponse&gt; exposureBatchSearchIviveInVivoByCichemId(ExposureBatchSearchIviveInVivoByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal studies, for multiple Chemical Insights identifiers. Human data are used by default when available.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IviveInVivoFullResponse> response = client.exposureIviveInVivo()
            .exposureBatchSearchIviveInVivoByCichemId(
                    ExposureBatchSearchIviveInVivoByCichemIdRequest.builder()
                            .body(IviveInVivoBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type List<IviveInVivoFullResponse>
} catch (ExposureBatchSearchIviveInVivoByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveInVivoFullResponse>, ExposureBatchSearchIviveInVivoByCichemIdError> result =
        client.exposureIviveInVivo().exposureBatchSearchIviveInVivoByCichemIdAsResult(
                ExposureBatchSearchIviveInVivoByCichemIdRequest.builder()
                        .body(IviveInVivoBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IviveInVivoFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchIviveInVivoByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchIviveInVivoByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIviveInVivoByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IviveInVivoFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchIviveInVivoByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveInVivoByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIviveInVivoByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveInVivoByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveInVivoFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoFullResponse.kt)&gt;, [ExposureBatchSearchIviveInVivoByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveInVivoByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>IviveInVivoListResponse exposureListIviveInVivo(ExposureListIviveInVivoRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full in vivo records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    IviveInVivoListResponse response = client.exposureIviveInVivo().exposureListIviveInVivo(
            ExposureListIviveInVivoRequest.builder().build());
    // TODO: Handle 'response' of type IviveInVivoListResponse
} catch (ExposureListIviveInVivoException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IviveInVivoListResponse, ExposureListIviveInVivoError> result =
        client.exposureIviveInVivo().exposureListIviveInVivoAsResult(
                ExposureListIviveInVivoRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<IviveInVivoListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListIviveInVivoError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListIviveInVivoRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIviveInVivoRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[IviveInVivoListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoListResponse.kt)</code>

**OnError**: <code>[ExposureListIviveInVivoException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveInVivoError.kt)</code> holding <code>[ExposureListIviveInVivoError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveInVivoError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IviveInVivoListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoListResponse.kt), [ExposureListIviveInVivoError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveInVivoError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;IviveInVivoFullResponse&gt; exposureSearchIviveInVivoByCichemId(ExposureSearchIviveInVivoByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns in vivo experimental measurements of toxicokinetic properties, mostly from animal studies, for a specific Chemical Insights identifier. Human data are used by default when available.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IviveInVivoFullResponse> response = client.exposureIviveInVivo()
            .exposureSearchIviveInVivoByCichemId(
                    ExposureSearchIviveInVivoByCichemIdRequest.builder()
                            .cichemId("CICHEM000255695")
                            .build());
    // TODO: Handle 'response' of type List<IviveInVivoFullResponse>
} catch (ExposureSearchIviveInVivoByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveInVivoFullResponse>, ExposureSearchIviveInVivoByCichemIdError> result =
        client.exposureIviveInVivo().exposureSearchIviveInVivoByCichemIdAsResult(
                ExposureSearchIviveInVivoByCichemIdRequest.builder()
                        .cichemId("CICHEM000255695")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IviveInVivoFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchIviveInVivoByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchIviveInVivoByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIviveInVivoByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IviveInVivoFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchIviveInVivoByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveInVivoByCichemIdError.kt)</code> holding <code>[ExposureSearchIviveInVivoByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveInVivoByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveInVivoFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoFullResponse.kt)&gt;, [ExposureSearchIviveInVivoByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveInVivoByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureInVitroTk

> Source: [ExposureInVitroTk](src/main/kotlin/com/chemicalinsightsapi/api/ExposureInVitroTk.kt)

<details>
<summary><code>List&lt;InVitroTkFullResponse&gt; exposureBatchSearchInVitroTkByCichemId(ExposureBatchSearchInVitroTkByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns in vitro measurements of toxicokinetic properties, including chemical-specific intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for multiple Chemical Insights identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<InVitroTkFullResponse> response = client.exposureInVitroTk()
            .exposureBatchSearchInVitroTkByCichemId(
                    ExposureBatchSearchInVitroTkByCichemIdRequest.builder()
                            .body(InVitroTkBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type List<InVitroTkFullResponse>
} catch (ExposureBatchSearchInVitroTkByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InVitroTkFullResponse>, ExposureBatchSearchInVitroTkByCichemIdError> result =
        client.exposureInVitroTk().exposureBatchSearchInVitroTkByCichemIdAsResult(
                ExposureBatchSearchInVitroTkByCichemIdRequest.builder()
                        .body(InVitroTkBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<InVitroTkFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchInVitroTkByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchInVitroTkByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchInVitroTkByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[InVitroTkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchInVitroTkByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchInVitroTkByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchInVitroTkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchInVitroTkByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[InVitroTkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkFullResponse.kt)&gt;, [ExposureBatchSearchInVitroTkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchInVitroTkByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>InVitroTkListResponse exposureListInVitroTk(ExposureListInVitroTkRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full in vitro TK records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    InVitroTkListResponse response = client.exposureInVitroTk().exposureListInVitroTk(
            ExposureListInVitroTkRequest.builder().build());
    // TODO: Handle 'response' of type InVitroTkListResponse
} catch (ExposureListInVitroTkException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<InVitroTkListResponse, ExposureListInVitroTkError> result = client.exposureInVitroTk()
        .exposureListInVitroTkAsResult(ExposureListInVitroTkRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<InVitroTkListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListInVitroTkError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListInVitroTkRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListInVitroTkRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[InVitroTkListResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkListResponse.kt)</code>

**OnError**: <code>[ExposureListInVitroTkException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListInVitroTkError.kt)</code> holding <code>[ExposureListInVitroTkError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListInVitroTkError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[InVitroTkListResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkListResponse.kt), [ExposureListInVitroTkError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListInVitroTkError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;InVitroTkFullResponse&gt; exposureSearchInVitroTkByCichemId(ExposureSearchInVitroTkByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns in vitro measurements of toxicokinetic properties, including chemical-specific intrinsic hepatic clearance (Clint) and fraction unbound in plasma (fup), for a specific Chemical Insights identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<InVitroTkFullResponse> response = client.exposureInVitroTk()
            .exposureSearchInVitroTkByCichemId(ExposureSearchInVitroTkByCichemIdRequest.builder()
                    .cichemId("CICHEM000255695")
                    .build());
    // TODO: Handle 'response' of type List<InVitroTkFullResponse>
} catch (ExposureSearchInVitroTkByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InVitroTkFullResponse>, ExposureSearchInVitroTkByCichemIdError> result =
        client.exposureInVitroTk().exposureSearchInVitroTkByCichemIdAsResult(
                ExposureSearchInVitroTkByCichemIdRequest.builder()
                        .cichemId("CICHEM000255695")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<InVitroTkFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchInVitroTkByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchInVitroTkByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchInVitroTkByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[InVitroTkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchInVitroTkByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchInVitroTkByCichemIdError.kt)</code> holding <code>[ExposureSearchInVitroTkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchInVitroTkByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[InVitroTkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkFullResponse.kt)&gt;, [ExposureSearchInVitroTkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchInVitroTkByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureIntake

> Source: [ExposureIntake](src/main/kotlin/com/chemicalinsightsapi/api/ExposureIntake.kt)

<details>
<summary><code>List&lt;IntakeInferenceFullResponse&gt; exposureBatchSearchIntakeInferenceByCichemId(ExposureBatchSearchIntakeInferenceByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure inference records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IntakeInferenceFullResponse> response = client.exposureIntake()
            .exposureBatchSearchIntakeInferenceByCichemId(
                    ExposureBatchSearchIntakeInferenceByCichemIdRequest.builder()
                            .body(IntakeInferenceBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type List<IntakeInferenceFullResponse>
} catch (ExposureBatchSearchIntakeInferenceByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakeInferenceFullResponse>, ExposureBatchSearchIntakeInferenceByCichemIdError> result =
        client.exposureIntake().exposureBatchSearchIntakeInferenceByCichemIdAsResult(
                ExposureBatchSearchIntakeInferenceByCichemIdRequest.builder()
                        .body(IntakeInferenceBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IntakeInferenceFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchIntakeInferenceByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchIntakeInferenceByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIntakeInferenceByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IntakeInferenceFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchIntakeInferenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakeInferenceByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIntakeInferenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakeInferenceByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakeInferenceFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceFullResponse.kt)&gt;, [ExposureBatchSearchIntakeInferenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakeInferenceByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>IntakePathwayFullSearchResponse exposureBatchSearchIntakePathwayByCichemId(ExposureBatchSearchIntakePathwayByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure pathway records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    IntakePathwayFullSearchResponse response = client.exposureIntake()
            .exposureBatchSearchIntakePathwayByCichemId(
                    ExposureBatchSearchIntakePathwayByCichemIdRequest.builder()
                            .body(IntakePathwayBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type IntakePathwayFullSearchResponse
} catch (ExposureBatchSearchIntakePathwayByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakePathwayFullSearchResponse, ExposureBatchSearchIntakePathwayByCichemIdError> result =
        client.exposureIntake().exposureBatchSearchIntakePathwayByCichemIdAsResult(
                ExposureBatchSearchIntakePathwayByCichemIdRequest.builder()
                        .body(IntakePathwayBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<IntakePathwayFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchIntakePathwayByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchIntakePathwayByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIntakePathwayByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[IntakePathwayFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchIntakePathwayByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePathwayByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIntakePathwayByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePathwayByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakePathwayFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayFullSearchResponse.kt), [ExposureBatchSearchIntakePathwayByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePathwayByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;IntakePredictionLookupProjectionResponse&gt; exposureBatchSearchIntakePredictionByCichemId(ExposureBatchSearchIntakePredictionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure prediction records for a batch of Chemical Insights Chemical Identifiers. Supports the detail (default) and seem3-consensus-path-tiles projections.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IntakePredictionLookupProjectionResponse> response = client.exposureIntake()
            .exposureBatchSearchIntakePredictionByCichemId(
                    ExposureBatchSearchIntakePredictionByCichemIdRequest.builder()
                            .body(IntakePredictionBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type List<IntakePredictionLookupProjectionResponse>
} catch (ExposureBatchSearchIntakePredictionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakePredictionLookupProjectionResponse>, ExposureBatchSearchIntakePredictionByCichemIdError> result =
        client.exposureIntake().exposureBatchSearchIntakePredictionByCichemIdAsResult(
                ExposureBatchSearchIntakePredictionByCichemIdRequest.builder()
                        .body(IntakePredictionBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IntakePredictionLookupProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchIntakePredictionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchIntakePredictionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchIntakePredictionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IntakePredictionLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IntakePredictionLookupProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchIntakePredictionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePredictionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIntakePredictionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePredictionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakePredictionLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IntakePredictionLookupProjectionResponse.kt)&gt;, [ExposureBatchSearchIntakePredictionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePredictionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>IntakeInferenceListResponse exposureListIntakeInference(ExposureListIntakeInferenceRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full records using keyset pagination ordered by cichem_id and id ascending. total is the number of records in this page, not the dataset count. Pass the nextCursor from the preceding response; null means there are no more results. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    IntakeInferenceListResponse response = client.exposureIntake().exposureListIntakeInference(
            ExposureListIntakeInferenceRequest.builder().build());
    // TODO: Handle 'response' of type IntakeInferenceListResponse
} catch (ExposureListIntakeInferenceException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakeInferenceListResponse, ExposureListIntakeInferenceError> result =
        client.exposureIntake().exposureListIntakeInferenceAsResult(
                ExposureListIntakeInferenceRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<IntakeInferenceListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListIntakeInferenceError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListIntakeInferenceRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIntakeInferenceRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[IntakeInferenceListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceListResponse.kt)</code>

**OnError**: <code>[ExposureListIntakeInferenceException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeInferenceError.kt)</code> holding <code>[ExposureListIntakeInferenceError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeInferenceError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakeInferenceListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceListResponse.kt), [ExposureListIntakeInferenceError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeInferenceError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>IntakePathwayListResponse exposureListIntakePathway(ExposureListIntakePathwayRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full records using keyset pagination ordered by cichem_id and id ascending. total is the number of records in this page, not the dataset count. Pass the nextCursor from the preceding response; null means there are no more results. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    IntakePathwayListResponse response = client.exposureIntake().exposureListIntakePathway(
            ExposureListIntakePathwayRequest.builder().build());
    // TODO: Handle 'response' of type IntakePathwayListResponse
} catch (ExposureListIntakePathwayException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakePathwayListResponse, ExposureListIntakePathwayError> result =
        client.exposureIntake().exposureListIntakePathwayAsResult(
                ExposureListIntakePathwayRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<IntakePathwayListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListIntakePathwayError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListIntakePathwayRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIntakePathwayRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[IntakePathwayListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayListResponse.kt)</code>

**OnError**: <code>[ExposureListIntakePathwayException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePathwayError.kt)</code> holding <code>[ExposureListIntakePathwayError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePathwayError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakePathwayListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayListResponse.kt), [ExposureListIntakePathwayError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePathwayError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ExposureIntakePredictionsResponse exposureListIntakePrediction(ExposureListIntakePredictionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Without a projection, returns full exposure prediction records using keyset pagination ordered by cichem_id and id ascending. total is the number of records in this page, not the dataset count. Pass the nextCursor from the preceding response; null means there are no more results. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported. The seem3-consensus-histo projection returns all SEEM3-Consensus rows as a plain array, preserving duplicates and nulls without guaranteed ordering; limit and nextCursor are ignored.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ExposureIntakePredictionsResponse response = client.exposureIntake()
            .exposureListIntakePrediction(ExposureListIntakePredictionRequest.builder()
                    .projection(IntakePredictionListProjection.SEEM3_CONSENSUS_HISTO)
                    .build());
    // TODO: Handle 'response' of type ExposureIntakePredictionsResponse
} catch (ExposureListIntakePredictionException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ExposureIntakePredictionsResponse, ExposureListIntakePredictionError> result =
        client.exposureIntake().exposureListIntakePredictionAsResult(
                ExposureListIntakePredictionRequest.builder()
                        .projection(IntakePredictionListProjection.SEEM3_CONSENSUS_HISTO)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ExposureIntakePredictionsResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListIntakePredictionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListIntakePredictionRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIntakePredictionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ExposureIntakePredictionsResponse](src/main/kotlin/com/chemicalinsightsapi/models/anyof/ExposureIntakePredictionsResponse.kt)</code>

**OnError**: <code>[ExposureListIntakePredictionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePredictionError.kt)</code> holding <code>[ExposureListIntakePredictionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePredictionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ExposureIntakePredictionsResponse](src/main/kotlin/com/chemicalinsightsapi/models/anyof/ExposureIntakePredictionsResponse.kt), [ExposureListIntakePredictionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePredictionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>IntakeSummaryListResponse exposureListIntakeSummary(ExposureListIntakeSummaryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure-intake summary rows (SEEM3-Consensus predictions for the Total demographic joined with Total inferences) using keyset pagination ordered by cichem_id and prediction id ascending. total is the number of records in this page, not the dataset count. Pass the nextCursor from the preceding response; null means there are no more results. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    IntakeSummaryListResponse response = client.exposureIntake().exposureListIntakeSummary(
            ExposureListIntakeSummaryRequest.builder().build());
    // TODO: Handle 'response' of type IntakeSummaryListResponse
} catch (ExposureListIntakeSummaryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakeSummaryListResponse, ExposureListIntakeSummaryError> result =
        client.exposureIntake().exposureListIntakeSummaryAsResult(
                ExposureListIntakeSummaryRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<IntakeSummaryListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListIntakeSummaryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListIntakeSummaryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListIntakeSummaryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[IntakeSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeSummaryListResponse.kt)</code>

**OnError**: <code>[ExposureListIntakeSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeSummaryError.kt)</code> holding <code>[ExposureListIntakeSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeSummaryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakeSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeSummaryListResponse.kt), [ExposureListIntakeSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeSummaryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;IntakeInferenceFullResponse&gt; exposureSearchIntakeInferenceByCichemId(ExposureSearchIntakeInferenceByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure inference records for a given Chemical Insights Chemical Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IntakeInferenceFullResponse> response = client.exposureIntake()
            .exposureSearchIntakeInferenceByCichemId(
                    ExposureSearchIntakeInferenceByCichemIdRequest.builder()
                            .cichemId("CICHEM000204420")
                            .build());
    // TODO: Handle 'response' of type List<IntakeInferenceFullResponse>
} catch (ExposureSearchIntakeInferenceByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakeInferenceFullResponse>, ExposureSearchIntakeInferenceByCichemIdError> result =
        client.exposureIntake().exposureSearchIntakeInferenceByCichemIdAsResult(
                ExposureSearchIntakeInferenceByCichemIdRequest.builder()
                        .cichemId("CICHEM000204420")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IntakeInferenceFullResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchIntakeInferenceByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchIntakeInferenceByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIntakeInferenceByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IntakeInferenceFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceFullResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchIntakeInferenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeInferenceByCichemIdError.kt)</code> holding <code>[ExposureSearchIntakeInferenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeInferenceByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakeInferenceFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceFullResponse.kt)&gt;, [ExposureSearchIntakeInferenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeInferenceByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>IntakePathwayFullSearchResponse exposureSearchIntakePathwayByCichemId(ExposureSearchIntakePathwayByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns predicted exposure pathway probabilities for a given Chemical Insights Chemical Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    IntakePathwayFullSearchResponse response = client.exposureIntake()
            .exposureSearchIntakePathwayByCichemId(
                    ExposureSearchIntakePathwayByCichemIdRequest.builder()
                            .cichemId("CICHEM-001")
                            .build());
    // TODO: Handle 'response' of type IntakePathwayFullSearchResponse
} catch (ExposureSearchIntakePathwayByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakePathwayFullSearchResponse, ExposureSearchIntakePathwayByCichemIdError> result =
        client.exposureIntake().exposureSearchIntakePathwayByCichemIdAsResult(
                ExposureSearchIntakePathwayByCichemIdRequest.builder()
                        .cichemId("CICHEM-001")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<IntakePathwayFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchIntakePathwayByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchIntakePathwayByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIntakePathwayByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[IntakePathwayFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureSearchIntakePathwayByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePathwayByCichemIdError.kt)</code> holding <code>[ExposureSearchIntakePathwayByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePathwayByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakePathwayFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayFullSearchResponse.kt), [ExposureSearchIntakePathwayByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePathwayByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;IntakePredictionLookupProjectionResponse&gt; exposureSearchIntakePredictionByCichemId(ExposureSearchIntakePredictionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure prediction records for a given Chemical Insights Chemical Identifier. The seem3-consensus-path-tiles projection returns predicted exposure pathway probabilities from the SEEM framework, rounded to two decimal places, left-joined with SEEM3-Consensus predictions for inSeemAd. Pathways without a consensus prediction retain a null inSeemAd. Multiple consensus matches produce multiple rows; ordering is unspecified.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IntakePredictionLookupProjectionResponse> response = client.exposureIntake()
            .exposureSearchIntakePredictionByCichemId(
                    ExposureSearchIntakePredictionByCichemIdRequest.builder()
                            .cichemId("CICHEM003268935")
                            .projection(IntakePredictionLookupProjection.SEEM3_CONSENSUS_PATH_TILES)
                            .build());
    // TODO: Handle 'response' of type List<IntakePredictionLookupProjectionResponse>
} catch (ExposureSearchIntakePredictionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakePredictionLookupProjectionResponse>, ExposureSearchIntakePredictionByCichemIdError> result =
        client.exposureIntake().exposureSearchIntakePredictionByCichemIdAsResult(
                ExposureSearchIntakePredictionByCichemIdRequest.builder()
                        .cichemId("CICHEM003268935")
                        .projection(IntakePredictionLookupProjection.SEEM3_CONSENSUS_PATH_TILES)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IntakePredictionLookupProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchIntakePredictionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchIntakePredictionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIntakePredictionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IntakePredictionLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IntakePredictionLookupProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchIntakePredictionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePredictionByCichemIdError.kt)</code> holding <code>[ExposureSearchIntakePredictionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePredictionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakePredictionLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IntakePredictionLookupProjectionResponse.kt)&gt;, [ExposureSearchIntakePredictionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePredictionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;IntakeSummaryResponse&gt; exposureSearchIntakeSummaryByCichemId(ExposureSearchIntakeSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns exposure-intake data for a given Chemical Insights Registry of Chemicals Identifier.
The data combines exposure predictions with exposure inferences for the Total demographic
using the SEEM3-Consensus method.

The response includes:
- Percentile and rank values from both inference and prediction data
- 50th percentile (p50) exposure values from both sources
- Chemical identifier, method, and demographic information

Returns an empty list if no data is found for the given CIChem ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<IntakeSummaryResponse> response = client.exposureIntake()
            .exposureSearchIntakeSummaryByCichemId(
                    ExposureSearchIntakeSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000225292")
                            .build());
    // TODO: Handle 'response' of type List<IntakeSummaryResponse>
} catch (ExposureSearchIntakeSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakeSummaryResponse>, ExposureSearchIntakeSummaryByCichemIdError> result =
        client.exposureIntake().exposureSearchIntakeSummaryByCichemIdAsResult(
                ExposureSearchIntakeSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000225292")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<IntakeSummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchIntakeSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchIntakeSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchIntakeSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[IntakeSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeSummaryResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchIntakeSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchIntakeSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakeSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeSummaryResponse.kt)&gt;, [ExposureSearchIntakeSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureListPresence

> Source: [ExposureListPresence](src/main/kotlin/com/chemicalinsightsapi/api/ExposureListPresence.kt)

<details>
<summary><code>ListPresenceFullSearchResponse exposureBatchSearchListPresenceByCichemId(ExposureBatchSearchListPresenceByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns list presence data records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ListPresenceFullSearchResponse response = client.exposureListPresence()
            .exposureBatchSearchListPresenceByCichemId(
                    ExposureBatchSearchListPresenceByCichemIdRequest.builder()
                            .body(ListPresenceBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type ListPresenceFullSearchResponse
} catch (ExposureBatchSearchListPresenceByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceFullSearchResponse, ExposureBatchSearchListPresenceByCichemIdError> result =
        client.exposureListPresence().exposureBatchSearchListPresenceByCichemIdAsResult(
                ExposureBatchSearchListPresenceByCichemIdRequest.builder()
                        .body(ListPresenceBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ListPresenceFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchListPresenceByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchListPresenceByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchListPresenceByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ListPresenceFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchListPresenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchListPresenceByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchListPresenceByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceFullSearchResponse.kt), [ExposureBatchSearchListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchListPresenceByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ListPresenceListResponse exposureListListPresence(ExposureListListPresenceRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full list presence records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ListPresenceListResponse response = client.exposureListPresence().exposureListListPresence(
            ExposureListListPresenceRequest.builder().build());
    // TODO: Handle 'response' of type ListPresenceListResponse
} catch (ExposureListListPresenceException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceListResponse, ExposureListListPresenceError> result =
        client.exposureListPresence().exposureListListPresenceAsResult(
                ExposureListListPresenceRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ListPresenceListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListListPresenceError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListListPresenceRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListListPresenceRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ListPresenceListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceListResponse.kt)</code>

**OnError**: <code>[ExposureListListPresenceException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceError.kt)</code> holding <code>[ExposureListListPresenceError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceListResponse.kt), [ExposureListListPresenceError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ListPresenceResponse exposureSearchListPresenceByCichemId(ExposureSearchListPresenceByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns list presence data for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ListPresenceResponse response = client.exposureListPresence()
            .exposureSearchListPresenceByCichemId(
                    ExposureSearchListPresenceByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type ListPresenceResponse
} catch (ExposureSearchListPresenceByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceResponse, ExposureSearchListPresenceByCichemIdError> result =
        client.exposureListPresence().exposureSearchListPresenceByCichemIdAsResult(
                ExposureSearchListPresenceByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ListPresenceResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchListPresenceByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchListPresenceByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchListPresenceByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ListPresenceResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceResponse.kt)</code>

**OnError**: <code>[ExposureSearchListPresenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceByCichemIdError.kt)</code> holding <code>[ExposureSearchListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceResponse.kt), [ExposureSearchListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureMedia

> Source: [ExposureMedia](src/main/kotlin/com/chemicalinsightsapi/api/ExposureMedia.kt)

<details>
<summary><code>List&lt;SampleSummaryProjectionResponse&gt; exposureBatchSearchSampleSummaryByCichemId(ExposureBatchSearchSampleSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sample summaries for multiple chemical IDs. Supports projection selection via the projection query parameter.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<SampleSummaryProjectionResponse> response = client.exposureMedia()
            .exposureBatchSearchSampleSummaryByCichemId(
                    ExposureBatchSearchSampleSummaryByCichemIdRequest.builder()
                            .body(SampleSummaryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(SampleSummaryProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<SampleSummaryProjectionResponse>
} catch (ExposureBatchSearchSampleSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<SampleSummaryProjectionResponse>, ExposureBatchSearchSampleSummaryByCichemIdError> result =
        client.exposureMedia().exposureBatchSearchSampleSummaryByCichemIdAsResult(
                ExposureBatchSearchSampleSummaryByCichemIdRequest.builder()
                        .body(SampleSummaryBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(SampleSummaryProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<SampleSummaryProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchSampleSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchSampleSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchSampleSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[SampleSummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/SampleSummaryProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchSampleSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchSampleSummaryByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchSampleSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchSampleSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[SampleSummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/SampleSummaryProjectionResponse.kt)&gt;, [ExposureBatchSearchSampleSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchSampleSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;StudyDetectionProjectionResponse&gt; exposureBatchSearchStudyDetectionByCichemId(ExposureBatchSearchStudyDetectionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns study detection records for multiple chemical IDs. Supports projection selection via the projection query parameter.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<StudyDetectionProjectionResponse> response = client.exposureMedia()
            .exposureBatchSearchStudyDetectionByCichemId(
                    ExposureBatchSearchStudyDetectionByCichemIdRequest.builder()
                            .body(StudyDetectionBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(StudyDetectionProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<StudyDetectionProjectionResponse>
} catch (ExposureBatchSearchStudyDetectionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<StudyDetectionProjectionResponse>, ExposureBatchSearchStudyDetectionByCichemIdError> result =
        client.exposureMedia().exposureBatchSearchStudyDetectionByCichemIdAsResult(
                ExposureBatchSearchStudyDetectionByCichemIdRequest.builder()
                        .body(StudyDetectionBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(StudyDetectionProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<StudyDetectionProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchStudyDetectionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchStudyDetectionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchStudyDetectionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[StudyDetectionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/StudyDetectionProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureBatchSearchStudyDetectionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchStudyDetectionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchStudyDetectionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchStudyDetectionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[StudyDetectionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/StudyDetectionProjectionResponse.kt)&gt;, [ExposureBatchSearchStudyDetectionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchStudyDetectionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;MediaResponse&gt; exposureGetMediaByCichemId(ExposureGetMediaByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns distinct harmonized medium values for a specific CICHEM ID from sample summaries (with detection_count > 0) and study detections.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<MediaResponse> response = client.exposureMedia().exposureGetMediaByCichemId(
            ExposureGetMediaByCichemIdRequest.builder().cichemId("CICHEM000200063").build());
    // TODO: Handle 'response' of type List<MediaResponse>
} catch (ExposureGetMediaByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<MediaResponse>, ExposureGetMediaByCichemIdError> result = client.exposureMedia()
        .exposureGetMediaByCichemIdAsResult(ExposureGetMediaByCichemIdRequest.builder()
                .cichemId("CICHEM000200063")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<MediaResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureGetMediaByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureGetMediaByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureGetMediaByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapi/models/MediaResponse.kt)&gt;</code>

**OnError**: <code>[ExposureGetMediaByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetMediaByCichemIdError.kt)</code> holding <code>[ExposureGetMediaByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetMediaByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapi/models/MediaResponse.kt)&gt;, [ExposureGetMediaByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetMediaByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;SampleSummaryProjectionResponse&gt; exposureGetSampleSummaryByCichemId(ExposureGetSampleSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sample summaries for the given chemical ID. Supports optional projection parameter to control response detail level.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<SampleSummaryProjectionResponse> response = client.exposureMedia()
            .exposureGetSampleSummaryByCichemId(ExposureGetSampleSummaryByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(SampleSummaryProjection.DETAIL)
                    .build());
    // TODO: Handle 'response' of type List<SampleSummaryProjectionResponse>
} catch (ExposureGetSampleSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<SampleSummaryProjectionResponse>, ExposureGetSampleSummaryByCichemIdError> result =
        client.exposureMedia().exposureGetSampleSummaryByCichemIdAsResult(
                ExposureGetSampleSummaryByCichemIdRequest.builder()
                        .cichemId("DTXCID...")
                        .projection(SampleSummaryProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<SampleSummaryProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureGetSampleSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureGetSampleSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureGetSampleSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[SampleSummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/SampleSummaryProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureGetSampleSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetSampleSummaryByCichemIdError.kt)</code> holding <code>[ExposureGetSampleSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetSampleSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[SampleSummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/SampleSummaryProjectionResponse.kt)&gt;, [ExposureGetSampleSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetSampleSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;StudyDetectionProjectionResponse&gt; exposureGetStudyDetectionByCichemId(ExposureGetStudyDetectionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns study detection records for the given chemical ID. Supports optional projection parameter to control response detail level.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<StudyDetectionProjectionResponse> response = client.exposureMedia()
            .exposureGetStudyDetectionByCichemId(
                    ExposureGetStudyDetectionByCichemIdRequest.builder()
                            .cichemId("DTXCID...")
                            .projection(StudyDetectionProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<StudyDetectionProjectionResponse>
} catch (ExposureGetStudyDetectionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<StudyDetectionProjectionResponse>, ExposureGetStudyDetectionByCichemIdError> result =
        client.exposureMedia().exposureGetStudyDetectionByCichemIdAsResult(
                ExposureGetStudyDetectionByCichemIdRequest.builder()
                        .cichemId("DTXCID...")
                        .projection(StudyDetectionProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<StudyDetectionProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureGetStudyDetectionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureGetStudyDetectionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureGetStudyDetectionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[StudyDetectionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/StudyDetectionProjectionResponse.kt)&gt;</code>

**OnError**: <code>[ExposureGetStudyDetectionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetStudyDetectionByCichemIdError.kt)</code> holding <code>[ExposureGetStudyDetectionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetStudyDetectionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[StudyDetectionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/StudyDetectionProjectionResponse.kt)&gt;, [ExposureGetStudyDetectionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetStudyDetectionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;MediaResponse&gt; exposureListMedia()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all distinct harmonized medium values from sample summaries (with detection_count > 0) and study detections.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<MediaResponse> response = client.exposureMedia().exposureListMedia();
    // TODO: Handle 'response' of type List<MediaResponse>
} catch (ExposureListMediaException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<MediaResponse>, ExposureListMediaError> result = client.exposureMedia()
        .exposureListMediaAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<MediaResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListMediaError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapi/models/MediaResponse.kt)&gt;</code>

**OnError**: <code>[ExposureListMediaException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListMediaError.kt)</code> holding <code>[ExposureListMediaError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListMediaError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapi/models/MediaResponse.kt)&gt;, [ExposureListMediaError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListMediaError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SampleSummaryListResponse exposureListSampleSummary(ExposureListSampleSummaryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full sample summaries records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SampleSummaryListResponse response = client.exposureMedia().exposureListSampleSummary(
            ExposureListSampleSummaryRequest.builder().build());
    // TODO: Handle 'response' of type SampleSummaryListResponse
} catch (ExposureListSampleSummaryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SampleSummaryListResponse, ExposureListSampleSummaryError> result = client.exposureMedia()
        .exposureListSampleSummaryAsResult(ExposureListSampleSummaryRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SampleSummaryListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListSampleSummaryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListSampleSummaryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListSampleSummaryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SampleSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/SampleSummaryListResponse.kt)</code>

**OnError**: <code>[ExposureListSampleSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListSampleSummaryError.kt)</code> holding <code>[ExposureListSampleSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListSampleSummaryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SampleSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/SampleSummaryListResponse.kt), [ExposureListSampleSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListSampleSummaryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>StudyDetectionListResponse exposureListStudyDetection(ExposureListStudyDetectionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full study detections records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    StudyDetectionListResponse response = client.exposureMedia().exposureListStudyDetection(
            ExposureListStudyDetectionRequest.builder().build());
    // TODO: Handle 'response' of type StudyDetectionListResponse
} catch (ExposureListStudyDetectionException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<StudyDetectionListResponse, ExposureListStudyDetectionError> result =
        client.exposureMedia().exposureListStudyDetectionAsResult(
                ExposureListStudyDetectionRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<StudyDetectionListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListStudyDetectionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListStudyDetectionRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListStudyDetectionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[StudyDetectionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/StudyDetectionListResponse.kt)</code>

**OnError**: <code>[ExposureListStudyDetectionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListStudyDetectionError.kt)</code> holding <code>[ExposureListStudyDetectionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListStudyDetectionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[StudyDetectionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/StudyDetectionListResponse.kt), [ExposureListStudyDetectionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListStudyDetectionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureProducts

> Source: [ExposureProducts](src/main/kotlin/com/chemicalinsightsapi/api/ExposureProducts.kt)

<details>
<summary><code>ProductCategoryFullSearchResponse exposureBatchSearchProductCategoryByCichemId(ExposureBatchSearchProductCategoryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns product category records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCategoryFullSearchResponse response = client.exposureProducts()
            .exposureBatchSearchProductCategoryByCichemId(
                    ExposureBatchSearchProductCategoryByCichemIdRequest.builder()
                            .body(ProductCategoryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type ProductCategoryFullSearchResponse
} catch (ExposureBatchSearchProductCategoryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryFullSearchResponse, ExposureBatchSearchProductCategoryByCichemIdError> result =
        client.exposureProducts().exposureBatchSearchProductCategoryByCichemIdAsResult(
                ExposureBatchSearchProductCategoryByCichemIdRequest.builder()
                        .body(ProductCategoryBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCategoryFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchProductCategoryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchProductCategoryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchProductCategoryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCategoryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchProductCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCategoryByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchProductCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCategoryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryFullSearchResponse.kt), [ExposureBatchSearchProductCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCategoryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ProductCompositionFullSearchResponse exposureBatchSearchProductCompositionByCichemId(ExposureBatchSearchProductCompositionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns product composition records for a batch of Chemical Insights Chemical Identifiers.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCompositionFullSearchResponse response = client.exposureProducts()
            .exposureBatchSearchProductCompositionByCichemId(
                    ExposureBatchSearchProductCompositionByCichemIdRequest.builder()
                            .body(ProductCompositionBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type ProductCompositionFullSearchResponse
} catch (ExposureBatchSearchProductCompositionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionFullSearchResponse, ExposureBatchSearchProductCompositionByCichemIdError> result =
        client.exposureProducts().exposureBatchSearchProductCompositionByCichemIdAsResult(
                ExposureBatchSearchProductCompositionByCichemIdRequest.builder()
                        .body(ProductCompositionBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCompositionFullSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureBatchSearchProductCompositionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureBatchSearchProductCompositionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureBatchSearchProductCompositionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCompositionFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionFullSearchResponse.kt)</code>

**OnError**: <code>[ExposureBatchSearchProductCompositionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCompositionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchProductCompositionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCompositionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCompositionFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionFullSearchResponse.kt), [ExposureBatchSearchProductCompositionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCompositionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ProductCategoryListResponse exposureListProductCategory(ExposureListProductCategoryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full product category records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCategoryListResponse response = client.exposureProducts().exposureListProductCategory(
            ExposureListProductCategoryRequest.builder().build());
    // TODO: Handle 'response' of type ProductCategoryListResponse
} catch (ExposureListProductCategoryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryListResponse, ExposureListProductCategoryError> result =
        client.exposureProducts().exposureListProductCategoryAsResult(
                ExposureListProductCategoryRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCategoryListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListProductCategoryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListProductCategoryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListProductCategoryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCategoryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryListResponse.kt)</code>

**OnError**: <code>[ExposureListProductCategoryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCategoryError.kt)</code> holding <code>[ExposureListProductCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCategoryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCategoryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryListResponse.kt), [ExposureListProductCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCategoryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ProductCompositionListResponse exposureListProductComposition(ExposureListProductCompositionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full product composition records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCompositionListResponse response = client.exposureProducts()
            .exposureListProductComposition(ExposureListProductCompositionRequest.builder()
                    .build());
    // TODO: Handle 'response' of type ProductCompositionListResponse
} catch (ExposureListProductCompositionException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionListResponse, ExposureListProductCompositionError> result =
        client.exposureProducts().exposureListProductCompositionAsResult(
                ExposureListProductCompositionRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCompositionListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListProductCompositionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListProductCompositionRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListProductCompositionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCompositionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionListResponse.kt)</code>

**OnError**: <code>[ExposureListProductCompositionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCompositionError.kt)</code> holding <code>[ExposureListProductCompositionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCompositionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCompositionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionListResponse.kt), [ExposureListProductCompositionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCompositionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ProductCategoryResponse exposureSearchProductCategoryByCichemId(ExposureSearchProductCategoryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns product categories for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCategoryResponse response = client.exposureProducts()
            .exposureSearchProductCategoryByCichemId(
                    ExposureSearchProductCategoryByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type ProductCategoryResponse
} catch (ExposureSearchProductCategoryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryResponse, ExposureSearchProductCategoryByCichemIdError> result =
        client.exposureProducts().exposureSearchProductCategoryByCichemIdAsResult(
                ExposureSearchProductCategoryByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCategoryResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchProductCategoryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchProductCategoryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchProductCategoryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCategoryResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryResponse.kt)</code>

**OnError**: <code>[ExposureSearchProductCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCategoryByCichemIdError.kt)</code> holding <code>[ExposureSearchProductCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCategoryResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryResponse.kt), [ExposureSearchProductCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCategoryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ProductCompositionResponse exposureSearchProductCompositionByCichemId(ExposureSearchProductCompositionByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns product compositions for a given Chemical Insights Registry of Chemicals Identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ProductCompositionResponse response = client.exposureProducts()
            .exposureSearchProductCompositionByCichemId(
                    ExposureSearchProductCompositionByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build());
    // TODO: Handle 'response' of type ProductCompositionResponse
} catch (ExposureSearchProductCompositionByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionResponse, ExposureSearchProductCompositionByCichemIdError> result =
        client.exposureProducts().exposureSearchProductCompositionByCichemIdAsResult(
                ExposureSearchProductCompositionByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ProductCompositionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchProductCompositionByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchProductCompositionByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchProductCompositionByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ProductCompositionResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionResponse.kt)</code>

**OnError**: <code>[ExposureSearchProductCompositionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCompositionByCichemIdError.kt)</code> holding <code>[ExposureSearchProductCompositionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCompositionByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCompositionResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionResponse.kt), [ExposureSearchProductCompositionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCompositionByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureTkSummary

> Source: [ExposureTkSummary](src/main/kotlin/com/chemicalinsightsapi/api/ExposureTkSummary.kt)

<details>
<summary><code>List&lt;HttkMetricsResponse&gt; exposureListTkExecSummary()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns aggregated metrics across HTTK and IVIVE data including unique chemical counts, in-vivo data (human and animal), and HTTK measurements (measured and predicted).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttkMetricsResponse> response = client.exposureTkSummary().exposureListTkExecSummary();
    // TODO: Handle 'response' of type List<HttkMetricsResponse>
} catch (ExposureListTkExecSummaryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkMetricsResponse>, ExposureListTkExecSummaryError> result =
        client.exposureTkSummary().exposureListTkExecSummaryAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttkMetricsResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListTkExecSummaryError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttkMetricsResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkMetricsResponse.kt)&gt;</code>

**OnError**: <code>[ExposureListTkExecSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListTkExecSummaryError.kt)</code> holding <code>[ExposureListTkExecSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListTkExecSummaryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttkMetricsResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkMetricsResponse.kt)&gt;, [ExposureListTkExecSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListTkExecSummaryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;TkExecSummaryResponse&gt; exposureSearchTkExecSummaryByCichemId(ExposureSearchTkExecSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns a summary of TK data availability for a specific chemical identifier across multiple tables. Checks existence in mv_chemicals, mv_httk, mv_invivo (human), mv_invivo (non-human), and mv_ivive tables.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<TkExecSummaryResponse> response = client.exposureTkSummary()
            .exposureSearchTkExecSummaryByCichemId(
                    ExposureSearchTkExecSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000255273")
                            .build());
    // TODO: Handle 'response' of type List<TkExecSummaryResponse>
} catch (ExposureSearchTkExecSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<TkExecSummaryResponse>, ExposureSearchTkExecSummaryByCichemIdError> result =
        client.exposureTkSummary().exposureSearchTkExecSummaryByCichemIdAsResult(
                ExposureSearchTkExecSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000255273")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<TkExecSummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchTkExecSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchTkExecSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchTkExecSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[TkExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/TkExecSummaryResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchTkExecSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchTkExecSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchTkExecSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchTkExecSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[TkExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/TkExecSummaryResponse.kt)&gt;, [ExposureSearchTkExecSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchTkExecSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureUseDefinitions

> Source: [ExposureUseDefinitions](src/main/kotlin/com/chemicalinsightsapi/api/ExposureUseDefinitions.kt)

<details>
<summary><code>FunctionCategoryDefinitionListResponse exposureListFunctionCategoryDefinition(ExposureListFunctionCategoryDefinitionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns function category definition records ordered by id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    FunctionCategoryDefinitionListResponse response = client.exposureUseDefinitions()
            .exposureListFunctionCategoryDefinition(
                    ExposureListFunctionCategoryDefinitionRequest.builder().build());
    // TODO: Handle 'response' of type FunctionCategoryDefinitionListResponse
} catch (ExposureListFunctionCategoryDefinitionException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionCategoryDefinitionListResponse, ExposureListFunctionCategoryDefinitionError> result =
        client.exposureUseDefinitions().exposureListFunctionCategoryDefinitionAsResult(
                ExposureListFunctionCategoryDefinitionRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<FunctionCategoryDefinitionListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListFunctionCategoryDefinitionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListFunctionCategoryDefinitionRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListFunctionCategoryDefinitionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[FunctionCategoryDefinitionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionCategoryDefinitionListResponse.kt)</code>

**OnError**: <code>[ExposureListFunctionCategoryDefinitionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListFunctionCategoryDefinitionError.kt)</code> holding <code>[ExposureListFunctionCategoryDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListFunctionCategoryDefinitionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionCategoryDefinitionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionCategoryDefinitionListResponse.kt), [ExposureListFunctionCategoryDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListFunctionCategoryDefinitionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ListPresenceKeywordDefinitionListResponse exposureListListPresenceKeywordDefinition(ExposureListListPresenceKeywordDefinitionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns list presence keyword definitions records ordered by id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ListPresenceKeywordDefinitionListResponse response = client.exposureUseDefinitions()
            .exposureListListPresenceKeywordDefinition(
                    ExposureListListPresenceKeywordDefinitionRequest.builder().build());
    // TODO: Handle 'response' of type ListPresenceKeywordDefinitionListResponse
} catch (ExposureListListPresenceKeywordDefinitionException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceKeywordDefinitionListResponse, ExposureListListPresenceKeywordDefinitionError> result =
        client.exposureUseDefinitions().exposureListListPresenceKeywordDefinitionAsResult(
                ExposureListListPresenceKeywordDefinitionRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ListPresenceKeywordDefinitionListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListListPresenceKeywordDefinitionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListListPresenceKeywordDefinitionRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListListPresenceKeywordDefinitionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ListPresenceKeywordDefinitionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceKeywordDefinitionListResponse.kt)</code>

**OnError**: <code>[ExposureListListPresenceKeywordDefinitionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceKeywordDefinitionError.kt)</code> holding <code>[ExposureListListPresenceKeywordDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceKeywordDefinitionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceKeywordDefinitionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceKeywordDefinitionListResponse.kt), [ExposureListListPresenceKeywordDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceKeywordDefinitionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PucDefinitionListResponse exposureListPucDefinition(ExposureListPucDefinitionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns PUC definitions records ordered by id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PucDefinitionListResponse response = client.exposureUseDefinitions().exposureListPucDefinition(
            ExposureListPucDefinitionRequest.builder().build());
    // TODO: Handle 'response' of type PucDefinitionListResponse
} catch (ExposureListPucDefinitionException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PucDefinitionListResponse, ExposureListPucDefinitionError> result =
        client.exposureUseDefinitions().exposureListPucDefinitionAsResult(
                ExposureListPucDefinitionRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PucDefinitionListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureListPucDefinitionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureListPucDefinitionRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureListPucDefinitionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PucDefinitionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/PucDefinitionListResponse.kt)</code>

**OnError**: <code>[ExposureListPucDefinitionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPucDefinitionError.kt)</code> holding <code>[ExposureListPucDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPucDefinitionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PucDefinitionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/PucDefinitionListResponse.kt), [ExposureListPucDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPucDefinitionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>FunctionCategoryDefinitionDetailSearchResponse exposureSearchFunctionCategoryDefinitionByFunctionCategory(ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns function category definition records for a given function category value.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    FunctionCategoryDefinitionDetailSearchResponse response = client.exposureUseDefinitions()
            .exposureSearchFunctionCategoryDefinitionByFunctionCategory(
                    ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest.builder()
                            .functionCategory("Adhesives and Sealants")
                            .build());
    // TODO: Handle 'response' of type FunctionCategoryDefinitionDetailSearchResponse
} catch (ExposureSearchFunctionCategoryDefinitionByFunctionCategoryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionCategoryDefinitionDetailSearchResponse, ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError> result =
        client.exposureUseDefinitions()
                .exposureSearchFunctionCategoryDefinitionByFunctionCategoryAsResult(
                        ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest.builder()
                                .functionCategory("Adhesives and Sealants")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<FunctionCategoryDefinitionDetailSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[FunctionCategoryDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionCategoryDefinitionDetailSearchResponse.kt)</code>

**OnError**: <code>[ExposureSearchFunctionCategoryDefinitionByFunctionCategoryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.kt)</code> holding <code>[ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionCategoryDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionCategoryDefinitionDetailSearchResponse.kt), [ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ListPresenceKeywordDefinitionDetailSearchResponse exposureSearchListPresenceKeywordDefinitionByKeyword(ExposureSearchListPresenceKeywordDefinitionByKeywordRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns list presence keyword definition records for a given list presence keyword value (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ListPresenceKeywordDefinitionDetailSearchResponse response = client.exposureUseDefinitions()
            .exposureSearchListPresenceKeywordDefinitionByKeyword(
                    ExposureSearchListPresenceKeywordDefinitionByKeywordRequest.builder()
                            .keyword("Cosmetics")
                            .build());
    // TODO: Handle 'response' of type ListPresenceKeywordDefinitionDetailSearchResponse
} catch (ExposureSearchListPresenceKeywordDefinitionByKeywordException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceKeywordDefinitionDetailSearchResponse, ExposureSearchListPresenceKeywordDefinitionByKeywordError> result =
        client.exposureUseDefinitions()
                .exposureSearchListPresenceKeywordDefinitionByKeywordAsResult(
                        ExposureSearchListPresenceKeywordDefinitionByKeywordRequest.builder()
                                .keyword("Cosmetics")
                                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ListPresenceKeywordDefinitionDetailSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchListPresenceKeywordDefinitionByKeywordError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchListPresenceKeywordDefinitionByKeywordRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchListPresenceKeywordDefinitionByKeywordRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ListPresenceKeywordDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceKeywordDefinitionDetailSearchResponse.kt)</code>

**OnError**: <code>[ExposureSearchListPresenceKeywordDefinitionByKeywordException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceKeywordDefinitionByKeywordError.kt)</code> holding <code>[ExposureSearchListPresenceKeywordDefinitionByKeywordError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceKeywordDefinitionByKeywordError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceKeywordDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceKeywordDefinitionDetailSearchResponse.kt), [ExposureSearchListPresenceKeywordDefinitionByKeywordError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceKeywordDefinitionByKeywordError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PucDefinitionDetailSearchResponse exposureSearchPucDefinitionByPucShort(ExposureSearchPucDefinitionByPucShortRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns PUC definition records for a given PUC short name value (exact match, uses index).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PucDefinitionDetailSearchResponse response = client.exposureUseDefinitions()
            .exposureSearchPucDefinitionByPucShort(
                    ExposureSearchPucDefinitionByPucShortRequest.builder()
                            .pucShort(
                                    "Arts, Crafts, and Office Supplies_art and craft supplies_paints and finishes")
                            .build());
    // TODO: Handle 'response' of type PucDefinitionDetailSearchResponse
} catch (ExposureSearchPucDefinitionByPucShortException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PucDefinitionDetailSearchResponse, ExposureSearchPucDefinitionByPucShortError> result =
        client.exposureUseDefinitions().exposureSearchPucDefinitionByPucShortAsResult(
                ExposureSearchPucDefinitionByPucShortRequest.builder()
                        .pucShort(
                                "Arts, Crafts, and Office Supplies_art and craft supplies_paints and finishes")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PucDefinitionDetailSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchPucDefinitionByPucShortError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchPucDefinitionByPucShortRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchPucDefinitionByPucShortRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PucDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/PucDefinitionDetailSearchResponse.kt)</code>

**OnError**: <code>[ExposureSearchPucDefinitionByPucShortException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPucDefinitionByPucShortError.kt)</code> holding <code>[ExposureSearchPucDefinitionByPucShortError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPucDefinitionByPucShortError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PucDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/PucDefinitionDetailSearchResponse.kt), [ExposureSearchPucDefinitionByPucShortError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPucDefinitionByPucShortError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## ExposureUseSummary

> Source: [ExposureUseSummary](src/main/kotlin/com/chemicalinsightsapi/api/ExposureUseSummary.kt)

<details>
<summary><code>List&lt;UseSummaryResponse&gt; exposureSearchUseSummaryByCichemId(ExposureSearchUseSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns an executive summary of exposure-use data for a given Chemical Insights Registry of Chemicals Identifier.
The summary includes aggregated counts across multiple data sources:
- Product Use Categories
- CDR Consumer Categories
- CDR NAICS Codes
- Products
- Reported Functions
- Predicted Functions (probability > 0.9)
- List Presence Keywords

Results are ordered by display_order for consistent UI presentation.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<UseSummaryResponse> response = client.exposureUseSummary()
            .exposureSearchUseSummaryByCichemId(ExposureSearchUseSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM000225292")
                    .build());
    // TODO: Handle 'response' of type List<UseSummaryResponse>
} catch (ExposureSearchUseSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<UseSummaryResponse>, ExposureSearchUseSummaryByCichemIdError> result =
        client.exposureUseSummary().exposureSearchUseSummaryByCichemIdAsResult(
                ExposureSearchUseSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000225292")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<UseSummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ExposureSearchUseSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ExposureSearchUseSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/ExposureSearchUseSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[UseSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/UseSummaryResponse.kt)&gt;</code>

**OnError**: <code>[ExposureSearchUseSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchUseSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchUseSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchUseSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[UseSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/UseSummaryResponse.kt)&gt;, [ExposureSearchUseSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchUseSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardAssayAnnotation

> Source: [HazardAssayAnnotation](src/main/kotlin/com/chemicalinsightsapi/api/HazardAssayAnnotation.kt)

<details>
<summary><code>AssayAnnotationListResponse hazardListAssayAnnotation(HazardListAssayAnnotationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Assay Annotation records ordered by id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationListResponse response = client.hazardAssayAnnotation().hazardListAssayAnnotation(
            HazardListAssayAnnotationRequest.builder().limit(1000).build());
    // TODO: Handle 'response' of type AssayAnnotationListResponse
} catch (HazardListAssayAnnotationException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationListResponse, HazardListAssayAnnotationError> result =
        client.hazardAssayAnnotation().hazardListAssayAnnotationAsResult(
                HazardListAssayAnnotationRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListAssayAnnotationError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListAssayAnnotationRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListAssayAnnotationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationListResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationListResponse.kt)</code>

**OnError**: <code>[HazardListAssayAnnotationException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayAnnotationError.kt)</code> holding <code>[HazardListAssayAnnotationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayAnnotationError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationListResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationListResponse.kt), [HazardListAssayAnnotationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayAnnotationError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayListListResponse hazardListAssayList(HazardListAssayListRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Assay Lists records ordered by id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayListListResponse response = client.hazardAssayAnnotation().hazardListAssayList(
            HazardListAssayListRequest.builder().limit(1000).build());
    // TODO: Handle 'response' of type AssayListListResponse
} catch (HazardListAssayListException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListListResponse, HazardListAssayListError> result = client.hazardAssayAnnotation()
        .hazardListAssayListAsResult(HazardListAssayListRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayListListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListAssayListError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListAssayListRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListAssayListRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayListListResponse.kt)</code>

**OnError**: <code>[HazardListAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayListError.kt)</code> holding <code>[HazardListAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayListError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayListListResponse.kt), [HazardListAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayListError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayAnnotationSearchResponse hazardSearchAssayAnnotationByAeid(HazardSearchAssayAnnotationByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records for an invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationSearchResponse response = client.hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByAeid(HazardSearchAssayAnnotationByAeidRequest.builder()
                    .aeid(2112)
                    .build());
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (HazardSearchAssayAnnotationByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByAeidError> result =
        client.hazardAssayAnnotation().hazardSearchAssayAnnotationByAeidAsResult(
                HazardSearchAssayAnnotationByAeidRequest.builder().aeid(2112).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchAssayAnnotationByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchAssayAnnotationByAeidRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchAssayAnnotationByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAeidError.kt)</code> holding <code>[HazardSearchAssayAnnotationByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayAnnotationSearchResponse hazardSearchAssayAnnotationByAssayName(HazardSearchAssayAnnotationByAssayNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records matching a human-readable assay name (case-insensitive).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationSearchResponse response = client.hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByAssayName(
                    HazardSearchAssayAnnotationByAssayNameRequest.builder()
                            .assayName("TOX21_AChE_Fluor_Antagonist")
                            .build());
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (HazardSearchAssayAnnotationByAssayNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByAssayNameError> result =
        client.hazardAssayAnnotation().hazardSearchAssayAnnotationByAssayNameAsResult(
                HazardSearchAssayAnnotationByAssayNameRequest.builder()
                        .assayName("TOX21_AChE_Fluor_Antagonist")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchAssayAnnotationByAssayNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchAssayAnnotationByAssayNameRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByAssayNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchAssayAnnotationByAssayNameException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAssayNameError.kt)</code> holding <code>[HazardSearchAssayAnnotationByAssayNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAssayNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByAssayNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAssayNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayAnnotationSearchResponse hazardSearchAssayAnnotationByNcbiTaxonId(HazardSearchAssayAnnotationByNcbiTaxonIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records for a NCBI taxonomy id of the assay organism.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationSearchResponse response = client.hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByNcbiTaxonId(
                    HazardSearchAssayAnnotationByNcbiTaxonIdRequest.builder()
                            .ncbiTaxonId(9606)
                            .build());
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (HazardSearchAssayAnnotationByNcbiTaxonIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByNcbiTaxonIdError> result =
        client.hazardAssayAnnotation().hazardSearchAssayAnnotationByNcbiTaxonIdAsResult(
                HazardSearchAssayAnnotationByNcbiTaxonIdRequest.builder()
                        .ncbiTaxonId(9606)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchAssayAnnotationByNcbiTaxonIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchAssayAnnotationByNcbiTaxonIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByNcbiTaxonIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchAssayAnnotationByNcbiTaxonIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByNcbiTaxonIdError.kt)</code> holding <code>[HazardSearchAssayAnnotationByNcbiTaxonIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByNcbiTaxonIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByNcbiTaxonIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByNcbiTaxonIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayAnnotationSearchResponse hazardSearchAssayAnnotationByOfficialSymbol(HazardSearchAssayAnnotationByOfficialSymbolRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records whose semicolon-delimited official gene symbol list contains the given symbol (case-insensitive, partial match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationSearchResponse response = client.hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByOfficialSymbol(
                    HazardSearchAssayAnnotationByOfficialSymbolRequest.builder()
                            .symbol("ACHE")
                            .build());
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (HazardSearchAssayAnnotationByOfficialSymbolException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByOfficialSymbolError> result =
        client.hazardAssayAnnotation().hazardSearchAssayAnnotationByOfficialSymbolAsResult(
                HazardSearchAssayAnnotationByOfficialSymbolRequest.builder()
                        .symbol("ACHE")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchAssayAnnotationByOfficialSymbolError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchAssayAnnotationByOfficialSymbolRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByOfficialSymbolRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchAssayAnnotationByOfficialSymbolException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByOfficialSymbolError.kt)</code> holding <code>[HazardSearchAssayAnnotationByOfficialSymbolError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByOfficialSymbolError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByOfficialSymbolError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByOfficialSymbolError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayAnnotationSearchResponse hazardSearchAssayAnnotationByTissue(HazardSearchAssayAnnotationByTissueRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay annotation records matching a tissue of origin (case-insensitive).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayAnnotationSearchResponse response = client.hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByTissue(
                    HazardSearchAssayAnnotationByTissueRequest.builder().tissue("bone").build());
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (HazardSearchAssayAnnotationByTissueException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByTissueError> result =
        client.hazardAssayAnnotation().hazardSearchAssayAnnotationByTissueAsResult(
                HazardSearchAssayAnnotationByTissueRequest.builder().tissue("bone").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayAnnotationSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchAssayAnnotationByTissueError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchAssayAnnotationByTissueRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayAnnotationByTissueRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchAssayAnnotationByTissueException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByTissueError.kt)</code> holding <code>[HazardSearchAssayAnnotationByTissueError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByTissueError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByTissueError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByTissueError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayListSearchResponse hazardSearchAssayListByAeid(HazardSearchAssayListByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay list records containing an invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayListSearchResponse response = client.hazardAssayAnnotation().hazardSearchAssayListByAeid(
            HazardSearchAssayListByAeidRequest.builder().aeid(1378).build());
    // TODO: Handle 'response' of type AssayListSearchResponse
} catch (HazardSearchAssayListByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListSearchResponse, HazardSearchAssayListByAeidError> result =
        client.hazardAssayAnnotation().hazardSearchAssayListByAeidAsResult(
                HazardSearchAssayListByAeidRequest.builder().aeid(1378).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchAssayListByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchAssayListByAeidRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayListByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayListSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchAssayListByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByAeidError.kt)</code> holding <code>[HazardSearchAssayListByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayListSearchResponse.kt), [HazardSearchAssayListByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssayListSearchResponse hazardSearchAssayListByName(HazardSearchAssayListByNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assay list records matching an assay collection (list) name (case-insensitive).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssayListSearchResponse response = client.hazardAssayAnnotation().hazardSearchAssayListByName(
            HazardSearchAssayListByNameRequest.builder().name("Developmental Toxicity").build());
    // TODO: Handle 'response' of type AssayListSearchResponse
} catch (HazardSearchAssayListByNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListSearchResponse, HazardSearchAssayListByNameError> result =
        client.hazardAssayAnnotation().hazardSearchAssayListByNameAsResult(
                HazardSearchAssayListByNameRequest.builder()
                        .name("Developmental Toxicity")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchAssayListByNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchAssayListByNameRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssayListByNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayListSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchAssayListByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByNameError.kt)</code> holding <code>[HazardSearchAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayListSearchResponse.kt), [HazardSearchAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardAssayBioactivity

> Source: [HazardAssayBioactivity](src/main/kotlin/com/chemicalinsightsapi/api/HazardAssayBioactivity.kt)

<details>
<summary><code>BioactivityListResponse hazardListBioactivity(HazardListBioactivityRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Bioactivity records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivityListResponse response = client.hazardAssayBioactivity().hazardListBioactivity(
            HazardListBioactivityRequest.builder().limit(1000).build());
    // TODO: Handle 'response' of type BioactivityListResponse
} catch (HazardListBioactivityException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivityListResponse, HazardListBioactivityError> result =
        client.hazardAssayBioactivity().hazardListBioactivityAsResult(
                HazardListBioactivityRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivityListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListBioactivityError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListBioactivityRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListBioactivityRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivityListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivityListResponse.kt)</code>

**OnError**: <code>[HazardListBioactivityException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityError.kt)</code> holding <code>[HazardListBioactivityError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivityListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivityListResponse.kt), [HazardListBioactivityError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BioactivityAssayListListResponse hazardListBioactivityAssayList(HazardListBioactivityAssayListRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Bioactivity By Assay List records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivityAssayListListResponse response = client.hazardAssayBioactivity()
            .hazardListBioactivityAssayList(HazardListBioactivityAssayListRequest.builder()
                    .limit(1000)
                    .build());
    // TODO: Handle 'response' of type BioactivityAssayListListResponse
} catch (HazardListBioactivityAssayListException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivityAssayListListResponse, HazardListBioactivityAssayListError> result =
        client.hazardAssayBioactivity().hazardListBioactivityAssayListAsResult(
                HazardListBioactivityAssayListRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivityAssayListListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListBioactivityAssayListError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListBioactivityAssayListRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListBioactivityAssayListRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivityAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivityAssayListListResponse.kt)</code>

**OnError**: <code>[HazardListBioactivityAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityAssayListError.kt)</code> holding <code>[HazardListBioactivityAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityAssayListError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivityAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivityAssayListListResponse.kt), [HazardListBioactivityAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityAssayListError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BioactivitySummaryListResponse hazardListBioactivitySummary(HazardListBioactivitySummaryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Bioactivity Summary records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivitySummaryListResponse response = client.hazardAssayBioactivity()
            .hazardListBioactivitySummary(HazardListBioactivitySummaryRequest.builder()
                    .limit(1000)
                    .build());
    // TODO: Handle 'response' of type BioactivitySummaryListResponse
} catch (HazardListBioactivitySummaryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySummaryListResponse, HazardListBioactivitySummaryError> result =
        client.hazardAssayBioactivity().hazardListBioactivitySummaryAsResult(
                HazardListBioactivitySummaryRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivitySummaryListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListBioactivitySummaryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListBioactivitySummaryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListBioactivitySummaryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivitySummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySummaryListResponse.kt)</code>

**OnError**: <code>[HazardListBioactivitySummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryError.kt)</code> holding <code>[HazardListBioactivitySummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySummaryListResponse.kt), [HazardListBioactivitySummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BioactivitySummaryAssayListListResponse hazardListBioactivitySummaryAssayList(HazardListBioactivitySummaryAssayListRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Bioactivity Summary By Assay List records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivitySummaryAssayListListResponse response = client.hazardAssayBioactivity()
            .hazardListBioactivitySummaryAssayList(
                    HazardListBioactivitySummaryAssayListRequest.builder().limit(1000).build());
    // TODO: Handle 'response' of type BioactivitySummaryAssayListListResponse
} catch (HazardListBioactivitySummaryAssayListException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySummaryAssayListListResponse, HazardListBioactivitySummaryAssayListError> result =
        client.hazardAssayBioactivity().hazardListBioactivitySummaryAssayListAsResult(
                HazardListBioactivitySummaryAssayListRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivitySummaryAssayListListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListBioactivitySummaryAssayListError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListBioactivitySummaryAssayListRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListBioactivitySummaryAssayListRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivitySummaryAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySummaryAssayListListResponse.kt)</code>

**OnError**: <code>[HazardListBioactivitySummaryAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryAssayListError.kt)</code> holding <code>[HazardListBioactivitySummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryAssayListError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySummaryAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySummaryAssayListListResponse.kt), [HazardListBioactivitySummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryAssayListError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>MinimumBioactivityListResponse hazardListMinimumBioactivity(HazardListMinimumBioactivityRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Minimum Bioactivity records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    MinimumBioactivityListResponse response = client.hazardAssayBioactivity()
            .hazardListMinimumBioactivity(HazardListMinimumBioactivityRequest.builder()
                    .limit(1000)
                    .build());
    // TODO: Handle 'response' of type MinimumBioactivityListResponse
} catch (HazardListMinimumBioactivityException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<MinimumBioactivityListResponse, HazardListMinimumBioactivityError> result =
        client.hazardAssayBioactivity().hazardListMinimumBioactivityAsResult(
                HazardListMinimumBioactivityRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<MinimumBioactivityListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListMinimumBioactivityError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListMinimumBioactivityRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMinimumBioactivityRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[MinimumBioactivityListResponse](src/main/kotlin/com/chemicalinsightsapi/models/MinimumBioactivityListResponse.kt)</code>

**OnError**: <code>[HazardListMinimumBioactivityException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMinimumBioactivityError.kt)</code> holding <code>[HazardListMinimumBioactivityError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMinimumBioactivityError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[MinimumBioactivityListResponse](src/main/kotlin/com/chemicalinsightsapi/models/MinimumBioactivityListResponse.kt), [HazardListMinimumBioactivityError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMinimumBioactivityError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BioactivityAssayListProjectionResponse hazardSearchBioactivityAssayListByCichemId(HazardSearchBioactivityAssayListByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns bioactivity-by-assay-list records for the given CIChem checksum chemical identifier. Use the 'projection' parameter to select 'detail' (default, all columns), 'cipher-potency-assay-list' (compact AC50/cytotoxicity potency by assay list, representative high-confidence active hits only), or 'cipher-potency-tissue' (same, grouped by tissue).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivityAssayListProjectionResponse response = client.hazardAssayBioactivity()
            .hazardSearchBioactivityAssayListByCichemId(
                    HazardSearchBioactivityAssayListByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .projection(BioactivityAssayListProjection.CIPHER_POTENCY_ASSAY_LIST)
                            .build());
    // TODO: Handle 'response' of type BioactivityAssayListProjectionResponse
} catch (HazardSearchBioactivityAssayListByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivityAssayListProjectionResponse, HazardSearchBioactivityAssayListByCichemIdError> result =
        client.hazardAssayBioactivity().hazardSearchBioactivityAssayListByCichemIdAsResult(
                HazardSearchBioactivityAssayListByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .projection(BioactivityAssayListProjection.CIPHER_POTENCY_ASSAY_LIST)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivityAssayListProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchBioactivityAssayListByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchBioactivityAssayListByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivityAssayListByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivityAssayListProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivityAssayListProjectionResponse.kt)</code>

**OnError**: <code>[HazardSearchBioactivityAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityAssayListByCichemIdError.kt)</code> holding <code>[HazardSearchBioactivityAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivityAssayListProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivityAssayListProjectionResponse.kt), [HazardSearchBioactivityAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityAssayListByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BioactivitySearchResponse hazardSearchBioactivityByAeid(HazardSearchBioactivityByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns bioactivity records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivitySearchResponse response = client.hazardAssayBioactivity()
            .hazardSearchBioactivityByAeid(HazardSearchBioactivityByAeidRequest.builder()
                    .aeid(2112L)
                    .build());
    // TODO: Handle 'response' of type BioactivitySearchResponse
} catch (HazardSearchBioactivityByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySearchResponse, HazardSearchBioactivityByAeidError> result =
        client.hazardAssayBioactivity().hazardSearchBioactivityByAeidAsResult(
                HazardSearchBioactivityByAeidRequest.builder().aeid(2112L).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivitySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchBioactivityByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchBioactivityByAeidRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivityByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySearchResponse.kt)</code>

**OnError**: <code>[HazardSearchBioactivityByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByAeidError.kt)</code> holding <code>[HazardSearchBioactivityByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySearchResponse.kt), [HazardSearchBioactivityByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BioactivityProjectionResponse hazardSearchBioactivityByCichemId(HazardSearchBioactivityByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns bioactivity records for the given CIChem checksum chemical identifier. Use the 'projection' parameter to select 'detail' (default, all columns) or 'cipher-potency-details' (compact potency/cytotoxicity/assay-annotation view).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivityProjectionResponse response = client.hazardAssayBioactivity()
            .hazardSearchBioactivityByCichemId(HazardSearchBioactivityByCichemIdRequest.builder()
                    .cichemId("CICHEM000201822")
                    .projection(BioactivityProjection.CIPHER_POTENCY_DETAILS)
                    .build());
    // TODO: Handle 'response' of type BioactivityProjectionResponse
} catch (HazardSearchBioactivityByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivityProjectionResponse, HazardSearchBioactivityByCichemIdError> result =
        client.hazardAssayBioactivity().hazardSearchBioactivityByCichemIdAsResult(
                HazardSearchBioactivityByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .projection(BioactivityProjection.CIPHER_POTENCY_DETAILS)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivityProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchBioactivityByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchBioactivityByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivityByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivityProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivityProjectionResponse.kt)</code>

**OnError**: <code>[HazardSearchBioactivityByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByCichemIdError.kt)</code> holding <code>[HazardSearchBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivityProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivityProjectionResponse.kt), [HazardSearchBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BioactivitySummaryAssayListProjectionResponse hazardSearchBioactivitySummaryAssayListByCichemId(HazardSearchBioactivitySummaryAssayListByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns bioactivity-summary-by-assay-list records for the given CIChem checksum chemical identifier. Supports the `cipher-lst-cov-histo` (assay-list screening coverage) and `cipher-lst-active-histo` (assay-list active endpoint counts) projections.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivitySummaryAssayListProjectionResponse response = client.hazardAssayBioactivity()
            .hazardSearchBioactivitySummaryAssayListByCichemId(
                    HazardSearchBioactivitySummaryAssayListByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .projection(BioactivitySummaryAssayListProjection.CIPHER_LST_COV_HISTO)
                            .build());
    // TODO: Handle 'response' of type BioactivitySummaryAssayListProjectionResponse
} catch (HazardSearchBioactivitySummaryAssayListByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySummaryAssayListProjectionResponse, HazardSearchBioactivitySummaryAssayListByCichemIdError> result =
        client.hazardAssayBioactivity().hazardSearchBioactivitySummaryAssayListByCichemIdAsResult(
                HazardSearchBioactivitySummaryAssayListByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .projection(BioactivitySummaryAssayListProjection.CIPHER_LST_COV_HISTO)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivitySummaryAssayListProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchBioactivitySummaryAssayListByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchBioactivitySummaryAssayListByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivitySummaryAssayListByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivitySummaryAssayListProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivitySummaryAssayListProjectionResponse.kt)</code>

**OnError**: <code>[HazardSearchBioactivitySummaryAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryAssayListByCichemIdError.kt)</code> holding <code>[HazardSearchBioactivitySummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySummaryAssayListProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivitySummaryAssayListProjectionResponse.kt), [HazardSearchBioactivitySummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryAssayListByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BioactivitySummaryProjectionResponse hazardSearchBioactivitySummaryByCichemId(HazardSearchBioactivitySummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns bioactivity summary records for the given CIChem checksum chemical identifier. Supports 'detail' (default, all columns), 'cipher-ta-exec-sum' (compact executive summary), and 'cipher-assay-summary' (chemistry-enriched summary for the Cipher UI) projections.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BioactivitySummaryProjectionResponse response = client.hazardAssayBioactivity()
            .hazardSearchBioactivitySummaryByCichemId(
                    HazardSearchBioactivitySummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .projection(BioactivitySummaryProjection.CIPHER_TA_EXEC_SUM)
                            .build());
    // TODO: Handle 'response' of type BioactivitySummaryProjectionResponse
} catch (HazardSearchBioactivitySummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySummaryProjectionResponse, HazardSearchBioactivitySummaryByCichemIdError> result =
        client.hazardAssayBioactivity().hazardSearchBioactivitySummaryByCichemIdAsResult(
                HazardSearchBioactivitySummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .projection(BioactivitySummaryProjection.CIPHER_TA_EXEC_SUM)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BioactivitySummaryProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchBioactivitySummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchBioactivitySummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchBioactivitySummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BioactivitySummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivitySummaryProjectionResponse.kt)</code>

**OnError**: <code>[HazardSearchBioactivitySummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryByCichemIdError.kt)</code> holding <code>[HazardSearchBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivitySummaryProjectionResponse.kt), [HazardSearchBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>MinimumBioactivitySearchResponse hazardSearchMinimumBioactivityByCichemId(HazardSearchMinimumBioactivityByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns minimum bioactivity records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    MinimumBioactivitySearchResponse response = client.hazardAssayBioactivity()
            .hazardSearchMinimumBioactivityByCichemId(
                    HazardSearchMinimumBioactivityByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .build());
    // TODO: Handle 'response' of type MinimumBioactivitySearchResponse
} catch (HazardSearchMinimumBioactivityByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<MinimumBioactivitySearchResponse, HazardSearchMinimumBioactivityByCichemIdError> result =
        client.hazardAssayBioactivity().hazardSearchMinimumBioactivityByCichemIdAsResult(
                HazardSearchMinimumBioactivityByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<MinimumBioactivitySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchMinimumBioactivityByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchMinimumBioactivityByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMinimumBioactivityByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[MinimumBioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/MinimumBioactivitySearchResponse.kt)</code>

**OnError**: <code>[HazardSearchMinimumBioactivityByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMinimumBioactivityByCichemIdError.kt)</code> holding <code>[HazardSearchMinimumBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMinimumBioactivityByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[MinimumBioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/MinimumBioactivitySearchResponse.kt), [HazardSearchMinimumBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMinimumBioactivityByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardAssayMc

> Source: [HazardAssayMc](src/main/kotlin/com/chemicalinsightsapi/api/HazardAssayMc.kt)

<details>
<summary><code>McAllDataListResponse hazardListMcAllData(HazardListMcAllDataRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Mc All Data records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McAllDataListResponse response = client.hazardAssayMc().hazardListMcAllData(
            HazardListMcAllDataRequest.builder().limit(1000).build());
    // TODO: Handle 'response' of type McAllDataListResponse
} catch (HazardListMcAllDataException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataListResponse, HazardListMcAllDataError> result = client.hazardAssayMc()
        .hazardListMcAllDataAsResult(HazardListMcAllDataRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McAllDataListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListMcAllDataError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListMcAllDataRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMcAllDataRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McAllDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/McAllDataListResponse.kt)</code>

**OnError**: <code>[HazardListMcAllDataException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcAllDataError.kt)</code> holding <code>[HazardListMcAllDataError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcAllDataError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McAllDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/McAllDataListResponse.kt), [HazardListMcAllDataError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcAllDataError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McRepresentativeSampleListResponse hazardListMcRepresentativeSample(HazardListMcRepresentativeSampleRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Mc Representative Sample records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McRepresentativeSampleListResponse response = client.hazardAssayMc()
            .hazardListMcRepresentativeSample(HazardListMcRepresentativeSampleRequest.builder()
                    .limit(1000)
                    .build());
    // TODO: Handle 'response' of type McRepresentativeSampleListResponse
} catch (HazardListMcRepresentativeSampleException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McRepresentativeSampleListResponse, HazardListMcRepresentativeSampleError> result =
        client.hazardAssayMc().hazardListMcRepresentativeSampleAsResult(
                HazardListMcRepresentativeSampleRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McRepresentativeSampleListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListMcRepresentativeSampleError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListMcRepresentativeSampleRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMcRepresentativeSampleRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McRepresentativeSampleListResponse](src/main/kotlin/com/chemicalinsightsapi/models/McRepresentativeSampleListResponse.kt)</code>

**OnError**: <code>[HazardListMcRepresentativeSampleException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcRepresentativeSampleError.kt)</code> holding <code>[HazardListMcRepresentativeSampleError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcRepresentativeSampleError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McRepresentativeSampleListResponse](src/main/kotlin/com/chemicalinsightsapi/models/McRepresentativeSampleListResponse.kt), [HazardListMcRepresentativeSampleError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcRepresentativeSampleError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McSummaryProjectionResponse hazardListMcSummary(HazardListMcSummaryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Without a projection parameter, returns full mc bioactivity summary records ordered by cichem_id and id, using keyset pagination (limit, nextCursor); total is the page size and traversal is not a snapshot. When a projection parameter is supplied, returns all records without pagination using `cipher-mc-sum-med-ac50` (cichem/DTXSID, median AC50, log10 median AC50). page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McSummaryProjectionResponse response = client.hazardAssayMc().hazardListMcSummary(
            HazardListMcSummaryRequest.builder()
                    .projection(McSummaryProjection.CIPHER_MC_SUM_MED_AC50)
                    .limit(1000)
                    .build());
    // TODO: Handle 'response' of type McSummaryProjectionResponse
} catch (HazardListMcSummaryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryProjectionResponse, HazardListMcSummaryError> result = client.hazardAssayMc()
        .hazardListMcSummaryAsResult(HazardListMcSummaryRequest.builder()
                .projection(McSummaryProjection.CIPHER_MC_SUM_MED_AC50)
                .limit(1000)
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McSummaryProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListMcSummaryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListMcSummaryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMcSummaryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McSummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/McSummaryProjectionResponse.kt)</code>

**OnError**: <code>[HazardListMcSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryError.kt)</code> holding <code>[HazardListMcSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/McSummaryProjectionResponse.kt), [HazardListMcSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McSummaryAssayListListResponse hazardListMcSummaryAssayList(HazardListMcSummaryAssayListRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Mc Bioactivity Summary By Assay List records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McSummaryAssayListListResponse response = client.hazardAssayMc().hazardListMcSummaryAssayList(
            HazardListMcSummaryAssayListRequest.builder().limit(1000).build());
    // TODO: Handle 'response' of type McSummaryAssayListListResponse
} catch (HazardListMcSummaryAssayListException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryAssayListListResponse, HazardListMcSummaryAssayListError> result =
        client.hazardAssayMc().hazardListMcSummaryAssayListAsResult(
                HazardListMcSummaryAssayListRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McSummaryAssayListListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListMcSummaryAssayListError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListMcSummaryAssayListRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListMcSummaryAssayListRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McSummaryAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListListResponse.kt)</code>

**OnError**: <code>[HazardListMcSummaryAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryAssayListError.kt)</code> holding <code>[HazardListMcSummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryAssayListError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListListResponse.kt), [HazardListMcSummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryAssayListError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McAllDataSearchResponse hazardSearchMcAllDataByAeid(HazardSearchMcAllDataByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc all data records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McAllDataSearchResponse response = client.hazardAssayMc().hazardSearchMcAllDataByAeid(
            HazardSearchMcAllDataByAeidRequest.builder().aeid(1378L).build());
    // TODO: Handle 'response' of type McAllDataSearchResponse
} catch (HazardSearchMcAllDataByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataSearchResponse, HazardSearchMcAllDataByAeidError> result = client.hazardAssayMc()
        .hazardSearchMcAllDataByAeidAsResult(HazardSearchMcAllDataByAeidRequest.builder()
                .aeid(1378L)
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McAllDataSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchMcAllDataByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchMcAllDataByAeidRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcAllDataByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McAllDataSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchMcAllDataByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByAeidError.kt)</code> holding <code>[HazardSearchMcAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McAllDataSearchResponse.kt), [HazardSearchMcAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McAllDataSearchResponse hazardSearchMcAllDataByCichemId(HazardSearchMcAllDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc all data records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McAllDataSearchResponse response = client.hazardAssayMc().hazardSearchMcAllDataByCichemId(
            HazardSearchMcAllDataByCichemIdRequest.builder().cichemId("CICHEM000201822").build());
    // TODO: Handle 'response' of type McAllDataSearchResponse
} catch (HazardSearchMcAllDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataSearchResponse, HazardSearchMcAllDataByCichemIdError> result =
        client.hazardAssayMc().hazardSearchMcAllDataByCichemIdAsResult(
                HazardSearchMcAllDataByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McAllDataSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchMcAllDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchMcAllDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcAllDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McAllDataSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchMcAllDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByCichemIdError.kt)</code> holding <code>[HazardSearchMcAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McAllDataSearchResponse.kt), [HazardSearchMcAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McRepresentativeSampleSearchResponse hazardSearchMcRepresentativeSampleByAeid(HazardSearchMcRepresentativeSampleByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc representative sample records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McRepresentativeSampleSearchResponse response = client.hazardAssayMc()
            .hazardSearchMcRepresentativeSampleByAeid(
                    HazardSearchMcRepresentativeSampleByAeidRequest.builder().aeid(1378L).build());
    // TODO: Handle 'response' of type McRepresentativeSampleSearchResponse
} catch (HazardSearchMcRepresentativeSampleByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McRepresentativeSampleSearchResponse, HazardSearchMcRepresentativeSampleByAeidError> result =
        client.hazardAssayMc().hazardSearchMcRepresentativeSampleByAeidAsResult(
                HazardSearchMcRepresentativeSampleByAeidRequest.builder().aeid(1378L).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McRepresentativeSampleSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchMcRepresentativeSampleByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchMcRepresentativeSampleByAeidRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcRepresentativeSampleByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McRepresentativeSampleSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchMcRepresentativeSampleByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByAeidError.kt)</code> holding <code>[HazardSearchMcRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McRepresentativeSampleSearchResponse.kt), [HazardSearchMcRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McRepresentativeSampleProjectionResponse hazardSearchMcRepresentativeSampleByCichemId(HazardSearchMcRepresentativeSampleByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc representative sample records for the given CIChem checksum chemical identifier. Supports 'detail' (default, all columns) and 'cipher-mbc-dist-histo' (active-hit AC50 potency, compact) projections.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McRepresentativeSampleProjectionResponse response = client.hazardAssayMc()
            .hazardSearchMcRepresentativeSampleByCichemId(
                    HazardSearchMcRepresentativeSampleByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .projection(McRepresentativeSampleProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type McRepresentativeSampleProjectionResponse
} catch (HazardSearchMcRepresentativeSampleByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McRepresentativeSampleProjectionResponse, HazardSearchMcRepresentativeSampleByCichemIdError> result =
        client.hazardAssayMc().hazardSearchMcRepresentativeSampleByCichemIdAsResult(
                HazardSearchMcRepresentativeSampleByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .projection(McRepresentativeSampleProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McRepresentativeSampleProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchMcRepresentativeSampleByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchMcRepresentativeSampleByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcRepresentativeSampleByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McRepresentativeSampleProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/McRepresentativeSampleProjectionResponse.kt)</code>

**OnError**: <code>[HazardSearchMcRepresentativeSampleByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByCichemIdError.kt)</code> holding <code>[HazardSearchMcRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McRepresentativeSampleProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/McRepresentativeSampleProjectionResponse.kt), [HazardSearchMcRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McSummaryAssayListSearchResponse hazardSearchMcSummaryAssayListByCichemId(HazardSearchMcSummaryAssayListByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc bioactivity summary by assay list records for the given CIChem checksum chemical identifier (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McSummaryAssayListSearchResponse response = client.hazardAssayMc()
            .hazardSearchMcSummaryAssayListByCichemId(
                    HazardSearchMcSummaryAssayListByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .build());
    // TODO: Handle 'response' of type McSummaryAssayListSearchResponse
} catch (HazardSearchMcSummaryAssayListByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByCichemIdError> result =
        client.hazardAssayMc().hazardSearchMcSummaryAssayListByCichemIdAsResult(
                HazardSearchMcSummaryAssayListByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McSummaryAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchMcSummaryAssayListByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchMcSummaryAssayListByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcSummaryAssayListByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchMcSummaryAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByCichemIdError.kt)</code> holding <code>[HazardSearchMcSummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt), [HazardSearchMcSummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McSummaryAssayListSearchResponse hazardSearchMcSummaryAssayListById(HazardSearchMcSummaryAssayListByIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc bioactivity summary by assay list records for the given invitrodb assay list (collection) id (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McSummaryAssayListSearchResponse response = client.hazardAssayMc()
            .hazardSearchMcSummaryAssayListById(HazardSearchMcSummaryAssayListByIdRequest.builder()
                    .assayListId(158)
                    .build());
    // TODO: Handle 'response' of type McSummaryAssayListSearchResponse
} catch (HazardSearchMcSummaryAssayListByIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByIdError> result =
        client.hazardAssayMc().hazardSearchMcSummaryAssayListByIdAsResult(
                HazardSearchMcSummaryAssayListByIdRequest.builder().assayListId(158).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McSummaryAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchMcSummaryAssayListByIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchMcSummaryAssayListByIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcSummaryAssayListByIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchMcSummaryAssayListByIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByIdError.kt)</code> holding <code>[HazardSearchMcSummaryAssayListByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt), [HazardSearchMcSummaryAssayListByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McSummaryAssayListSearchResponse hazardSearchMcSummaryAssayListByName(HazardSearchMcSummaryAssayListByNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc bioactivity summary by assay list records whose assay collection (list) name contains the given value, using a case-insensitive partial match (ILIKE).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McSummaryAssayListSearchResponse response = client.hazardAssayMc()
            .hazardSearchMcSummaryAssayListByName(
                    HazardSearchMcSummaryAssayListByNameRequest.builder()
                            .assayListName("Cardiotoxicity")
                            .build());
    // TODO: Handle 'response' of type McSummaryAssayListSearchResponse
} catch (HazardSearchMcSummaryAssayListByNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByNameError> result =
        client.hazardAssayMc().hazardSearchMcSummaryAssayListByNameAsResult(
                HazardSearchMcSummaryAssayListByNameRequest.builder()
                        .assayListName("Cardiotoxicity")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McSummaryAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchMcSummaryAssayListByNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchMcSummaryAssayListByNameRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcSummaryAssayListByNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchMcSummaryAssayListByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByNameError.kt)</code> holding <code>[HazardSearchMcSummaryAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt), [HazardSearchMcSummaryAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>McSummarySearchResponse hazardSearchMcSummaryByCichemId(HazardSearchMcSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns mc bioactivity summary records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    McSummarySearchResponse response = client.hazardAssayMc().hazardSearchMcSummaryByCichemId(
            HazardSearchMcSummaryByCichemIdRequest.builder().cichemId("CICHEM000201822").build());
    // TODO: Handle 'response' of type McSummarySearchResponse
} catch (HazardSearchMcSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummarySearchResponse, HazardSearchMcSummaryByCichemIdError> result =
        client.hazardAssayMc().hazardSearchMcSummaryByCichemIdAsResult(
                HazardSearchMcSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<McSummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchMcSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchMcSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchMcSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[McSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummarySearchResponse.kt)</code>

**OnError**: <code>[HazardSearchMcSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryByCichemIdError.kt)</code> holding <code>[HazardSearchMcSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummarySearchResponse.kt), [HazardSearchMcSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardAssaySc

> Source: [HazardAssaySc](src/main/kotlin/com/chemicalinsightsapi/api/HazardAssaySc.kt)

<details>
<summary><code>ScAllDataListResponse hazardListScAllData(HazardListScAllDataRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Sc All Data records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScAllDataListResponse response = client.hazardAssaySc().hazardListScAllData(
            HazardListScAllDataRequest.builder().limit(1000).build());
    // TODO: Handle 'response' of type ScAllDataListResponse
} catch (HazardListScAllDataException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataListResponse, HazardListScAllDataError> result = client.hazardAssaySc()
        .hazardListScAllDataAsResult(HazardListScAllDataRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScAllDataListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListScAllDataError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListScAllDataRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListScAllDataRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScAllDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataListResponse.kt)</code>

**OnError**: <code>[HazardListScAllDataException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScAllDataError.kt)</code> holding <code>[HazardListScAllDataError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScAllDataError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScAllDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataListResponse.kt), [HazardListScAllDataError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScAllDataError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScRepresentativeSampleListResponse hazardListScRepresentativeSample(HazardListScRepresentativeSampleRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Sc Representative Sample records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScRepresentativeSampleListResponse response = client.hazardAssaySc()
            .hazardListScRepresentativeSample(HazardListScRepresentativeSampleRequest.builder()
                    .limit(1000)
                    .build());
    // TODO: Handle 'response' of type ScRepresentativeSampleListResponse
} catch (HazardListScRepresentativeSampleException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleListResponse, HazardListScRepresentativeSampleError> result =
        client.hazardAssaySc().hazardListScRepresentativeSampleAsResult(
                HazardListScRepresentativeSampleRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScRepresentativeSampleListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListScRepresentativeSampleError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListScRepresentativeSampleRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListScRepresentativeSampleRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScRepresentativeSampleListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleListResponse.kt)</code>

**OnError**: <code>[HazardListScRepresentativeSampleException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScRepresentativeSampleError.kt)</code> holding <code>[HazardListScRepresentativeSampleError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScRepresentativeSampleError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleListResponse.kt), [HazardListScRepresentativeSampleError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScRepresentativeSampleError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScSummaryListResponse hazardListScSummary(HazardListScSummaryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Sc Bioactivity Summary records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScSummaryListResponse response = client.hazardAssaySc().hazardListScSummary(
            HazardListScSummaryRequest.builder().limit(1000).build());
    // TODO: Handle 'response' of type ScSummaryListResponse
} catch (HazardListScSummaryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryListResponse, HazardListScSummaryError> result = client.hazardAssaySc()
        .hazardListScSummaryAsResult(HazardListScSummaryRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScSummaryListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListScSummaryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListScSummaryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListScSummaryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryListResponse.kt)</code>

**OnError**: <code>[HazardListScSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryError.kt)</code> holding <code>[HazardListScSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryListResponse.kt), [HazardListScSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScSummaryAssayListListResponse hazardListScSummaryAssayList(HazardListScSummaryAssayListRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full Sc Bioactivity Summary By Assay List records ordered by cichem_id and id, using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScSummaryAssayListListResponse response = client.hazardAssaySc().hazardListScSummaryAssayList(
            HazardListScSummaryAssayListRequest.builder().limit(1000).build());
    // TODO: Handle 'response' of type ScSummaryAssayListListResponse
} catch (HazardListScSummaryAssayListException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryAssayListListResponse, HazardListScSummaryAssayListError> result =
        client.hazardAssaySc().hazardListScSummaryAssayListAsResult(
                HazardListScSummaryAssayListRequest.builder().limit(1000).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScSummaryAssayListListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListScSummaryAssayListError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListScSummaryAssayListRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListScSummaryAssayListRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScSummaryAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListListResponse.kt)</code>

**OnError**: <code>[HazardListScSummaryAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryAssayListError.kt)</code> holding <code>[HazardListScSummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryAssayListError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListListResponse.kt), [HazardListScSummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryAssayListError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScAllDataSearchResponse hazardSearchScAllDataByAeid(HazardSearchScAllDataByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc all data records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScAllDataSearchResponse response = client.hazardAssaySc().hazardSearchScAllDataByAeid(
            HazardSearchScAllDataByAeidRequest.builder().aeid(69L).build());
    // TODO: Handle 'response' of type ScAllDataSearchResponse
} catch (HazardSearchScAllDataByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataSearchResponse, HazardSearchScAllDataByAeidError> result = client.hazardAssaySc()
        .hazardSearchScAllDataByAeidAsResult(HazardSearchScAllDataByAeidRequest.builder()
                .aeid(69L)
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScAllDataSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchScAllDataByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchScAllDataByAeidRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScAllDataByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchScAllDataByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByAeidError.kt)</code> holding <code>[HazardSearchScAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataSearchResponse.kt), [HazardSearchScAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScAllDataSearchResponse hazardSearchScAllDataByCichemId(HazardSearchScAllDataByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc all data records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScAllDataSearchResponse response = client.hazardAssaySc().hazardSearchScAllDataByCichemId(
            HazardSearchScAllDataByCichemIdRequest.builder().cichemId("CICHEM000201822").build());
    // TODO: Handle 'response' of type ScAllDataSearchResponse
} catch (HazardSearchScAllDataByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataSearchResponse, HazardSearchScAllDataByCichemIdError> result =
        client.hazardAssaySc().hazardSearchScAllDataByCichemIdAsResult(
                HazardSearchScAllDataByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScAllDataSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchScAllDataByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchScAllDataByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScAllDataByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchScAllDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByCichemIdError.kt)</code> holding <code>[HazardSearchScAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataSearchResponse.kt), [HazardSearchScAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScRepresentativeSampleSearchResponse hazardSearchScRepresentativeSampleByAeid(HazardSearchScRepresentativeSampleByAeidRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc representative sample records for the given invitrodb assay endpoint id (aeid).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScRepresentativeSampleSearchResponse response = client.hazardAssaySc()
            .hazardSearchScRepresentativeSampleByAeid(
                    HazardSearchScRepresentativeSampleByAeidRequest.builder().aeid(63L).build());
    // TODO: Handle 'response' of type ScRepresentativeSampleSearchResponse
} catch (HazardSearchScRepresentativeSampleByAeidException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleSearchResponse, HazardSearchScRepresentativeSampleByAeidError> result =
        client.hazardAssaySc().hazardSearchScRepresentativeSampleByAeidAsResult(
                HazardSearchScRepresentativeSampleByAeidRequest.builder().aeid(63L).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScRepresentativeSampleSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchScRepresentativeSampleByAeidError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchScRepresentativeSampleByAeidRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScRepresentativeSampleByAeidRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchScRepresentativeSampleByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByAeidError.kt)</code> holding <code>[HazardSearchScRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByAeidError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleSearchResponse.kt), [HazardSearchScRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByAeidError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScRepresentativeSampleSearchResponse hazardSearchScRepresentativeSampleByCichemId(HazardSearchScRepresentativeSampleByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc representative sample records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScRepresentativeSampleSearchResponse response = client.hazardAssaySc()
            .hazardSearchScRepresentativeSampleByCichemId(
                    HazardSearchScRepresentativeSampleByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .build());
    // TODO: Handle 'response' of type ScRepresentativeSampleSearchResponse
} catch (HazardSearchScRepresentativeSampleByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleSearchResponse, HazardSearchScRepresentativeSampleByCichemIdError> result =
        client.hazardAssaySc().hazardSearchScRepresentativeSampleByCichemIdAsResult(
                HazardSearchScRepresentativeSampleByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScRepresentativeSampleSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchScRepresentativeSampleByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchScRepresentativeSampleByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScRepresentativeSampleByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchScRepresentativeSampleByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByCichemIdError.kt)</code> holding <code>[HazardSearchScRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleSearchResponse.kt), [HazardSearchScRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScSummaryAssayListSearchResponse hazardSearchScSummaryAssayListByCichemId(HazardSearchScSummaryAssayListByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc bioactivity summary by assay list records for the given CIChem checksum chemical identifier (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScSummaryAssayListSearchResponse response = client.hazardAssaySc()
            .hazardSearchScSummaryAssayListByCichemId(
                    HazardSearchScSummaryAssayListByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .build());
    // TODO: Handle 'response' of type ScSummaryAssayListSearchResponse
} catch (HazardSearchScSummaryAssayListByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByCichemIdError> result =
        client.hazardAssaySc().hazardSearchScSummaryAssayListByCichemIdAsResult(
                HazardSearchScSummaryAssayListByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScSummaryAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchScSummaryAssayListByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchScSummaryAssayListByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScSummaryAssayListByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchScSummaryAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByCichemIdError.kt)</code> holding <code>[HazardSearchScSummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt), [HazardSearchScSummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScSummaryAssayListSearchResponse hazardSearchScSummaryAssayListById(HazardSearchScSummaryAssayListByIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc bioactivity summary by assay list records for the given invitrodb assay list (collection) id (exact match).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScSummaryAssayListSearchResponse response = client.hazardAssaySc()
            .hazardSearchScSummaryAssayListById(HazardSearchScSummaryAssayListByIdRequest.builder()
                    .assayListId(151)
                    .build());
    // TODO: Handle 'response' of type ScSummaryAssayListSearchResponse
} catch (HazardSearchScSummaryAssayListByIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByIdError> result =
        client.hazardAssaySc().hazardSearchScSummaryAssayListByIdAsResult(
                HazardSearchScSummaryAssayListByIdRequest.builder().assayListId(151).build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScSummaryAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchScSummaryAssayListByIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchScSummaryAssayListByIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScSummaryAssayListByIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchScSummaryAssayListByIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByIdError.kt)</code> holding <code>[HazardSearchScSummaryAssayListByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt), [HazardSearchScSummaryAssayListByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScSummaryAssayListSearchResponse hazardSearchScSummaryAssayListByName(HazardSearchScSummaryAssayListByNameRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc bioactivity summary by assay list records whose assay collection (list) name contains the given value, using a case-insensitive partial match (ILIKE).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScSummaryAssayListSearchResponse response = client.hazardAssaySc()
            .hazardSearchScSummaryAssayListByName(
                    HazardSearchScSummaryAssayListByNameRequest.builder()
                            .assayListName("ToxCast ER")
                            .build());
    // TODO: Handle 'response' of type ScSummaryAssayListSearchResponse
} catch (HazardSearchScSummaryAssayListByNameException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByNameError> result =
        client.hazardAssaySc().hazardSearchScSummaryAssayListByNameAsResult(
                HazardSearchScSummaryAssayListByNameRequest.builder()
                        .assayListName("ToxCast ER")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScSummaryAssayListSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchScSummaryAssayListByNameError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchScSummaryAssayListByNameRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScSummaryAssayListByNameRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchScSummaryAssayListByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByNameError.kt)</code> holding <code>[HazardSearchScSummaryAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByNameError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt), [HazardSearchScSummaryAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByNameError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ScSummarySearchResponse hazardSearchScSummaryByCichemId(HazardSearchScSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns sc bioactivity summary records for the given CIChem checksum chemical identifier.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ScSummarySearchResponse response = client.hazardAssaySc().hazardSearchScSummaryByCichemId(
            HazardSearchScSummaryByCichemIdRequest.builder().cichemId("CICHEM000201822").build());
    // TODO: Handle 'response' of type ScSummarySearchResponse
} catch (HazardSearchScSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummarySearchResponse, HazardSearchScSummaryByCichemIdError> result =
        client.hazardAssaySc().hazardSearchScSummaryByCichemIdAsResult(
                HazardSearchScSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000201822")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ScSummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchScSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchScSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchScSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ScSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummarySearchResponse.kt)</code>

**OnError**: <code>[HazardSearchScSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryByCichemIdError.kt)</code> holding <code>[HazardSearchScSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummarySearchResponse.kt), [HazardSearchScSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardAssessments

> Source: [HazardAssessments](src/main/kotlin/com/chemicalinsightsapi/api/HazardAssessments.kt)

<details>
<summary><code>AssessmentProjectionResponse hazardBatchSearchAssessmentByCichemId(HazardBatchSearchAssessmentByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns assessments for a batch of Chemical Insights Unique Chemical IDs.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssessmentProjectionResponse response = client.hazardAssessments()
            .hazardBatchSearchAssessmentByCichemId(
                    HazardBatchSearchAssessmentByCichemIdRequest.builder()
                            .body(AssessmentBatchByCichemIdRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type AssessmentProjectionResponse
} catch (HazardBatchSearchAssessmentByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssessmentProjectionResponse, HazardBatchSearchAssessmentByCichemIdError> result =
        client.hazardAssessments().hazardBatchSearchAssessmentByCichemIdAsResult(
                HazardBatchSearchAssessmentByCichemIdRequest.builder()
                        .body(AssessmentBatchByCichemIdRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssessmentProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchAssessmentByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchAssessmentByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchAssessmentByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssessmentProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/AssessmentProjectionResponse.kt)</code>

**OnError**: <code>[HazardBatchSearchAssessmentByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchAssessmentByCichemIdError.kt)</code> holding <code>[HazardBatchSearchAssessmentByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchAssessmentByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssessmentProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/AssessmentProjectionResponse.kt), [HazardBatchSearchAssessmentByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchAssessmentByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CarcinogenicClassificationSearchResponse hazardBatchSearchCarcinogenicClassificationByCichemId(HazardBatchSearchCarcinogenicClassificationByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns carcinogenic classification records for a batch of Chemical Insights Unique Chemical IDs.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CarcinogenicClassificationSearchResponse response = client.hazardAssessments()
            .hazardBatchSearchCarcinogenicClassificationByCichemId(
                    HazardBatchSearchCarcinogenicClassificationByCichemIdRequest.builder()
                            .body(CarcinogenicClassificationBatchByCichemIdRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type CarcinogenicClassificationSearchResponse
} catch (HazardBatchSearchCarcinogenicClassificationByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationSearchResponse, HazardBatchSearchCarcinogenicClassificationByCichemIdError> result =
        client.hazardAssessments().hazardBatchSearchCarcinogenicClassificationByCichemIdAsResult(
                HazardBatchSearchCarcinogenicClassificationByCichemIdRequest.builder()
                        .body(CarcinogenicClassificationBatchByCichemIdRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CarcinogenicClassificationSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchCarcinogenicClassificationByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchCarcinogenicClassificationByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchCarcinogenicClassificationByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationSearchResponse.kt)</code>

**OnError**: <code>[HazardBatchSearchCarcinogenicClassificationByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchCarcinogenicClassificationByCichemIdError.kt)</code> holding <code>[HazardBatchSearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchCarcinogenicClassificationByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationSearchResponse.kt), [HazardBatchSearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchCarcinogenicClassificationByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssessmentListResponse hazardListAssessment(HazardListAssessmentRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full assessment records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssessmentListResponse response = client.hazardAssessments().hazardListAssessment(
            HazardListAssessmentRequest.builder().build());
    // TODO: Handle 'response' of type AssessmentListResponse
} catch (HazardListAssessmentException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssessmentListResponse, HazardListAssessmentError> result = client.hazardAssessments()
        .hazardListAssessmentAsResult(HazardListAssessmentRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssessmentListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListAssessmentError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListAssessmentRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListAssessmentRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssessmentListResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssessmentListResponse.kt)</code>

**OnError**: <code>[HazardListAssessmentException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssessmentError.kt)</code> holding <code>[HazardListAssessmentError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssessmentError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssessmentListResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssessmentListResponse.kt), [HazardListAssessmentError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssessmentError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CarcinogenicClassificationListResponse hazardListCarcinogenicClassification(HazardListCarcinogenicClassificationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns carcinogenic classification records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CarcinogenicClassificationListResponse response = client.hazardAssessments()
            .hazardListCarcinogenicClassification(
                    HazardListCarcinogenicClassificationRequest.builder().build());
    // TODO: Handle 'response' of type CarcinogenicClassificationListResponse
} catch (HazardListCarcinogenicClassificationException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationListResponse, HazardListCarcinogenicClassificationError> result =
        client.hazardAssessments().hazardListCarcinogenicClassificationAsResult(
                HazardListCarcinogenicClassificationRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CarcinogenicClassificationListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListCarcinogenicClassificationError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListCarcinogenicClassificationRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListCarcinogenicClassificationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CarcinogenicClassificationListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationListResponse.kt)</code>

**OnError**: <code>[HazardListCarcinogenicClassificationException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListCarcinogenicClassificationError.kt)</code> holding <code>[HazardListCarcinogenicClassificationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListCarcinogenicClassificationError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationListResponse.kt), [HazardListCarcinogenicClassificationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListCarcinogenicClassificationError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>AssessmentProjectionResponse hazardSearchAssessmentByCichemId(HazardSearchAssessmentByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns hazard assessment records for a single Chemical Insights Unique Chemical ID. Empty matches return data=[].

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    AssessmentProjectionResponse response = client.hazardAssessments()
            .hazardSearchAssessmentByCichemId(HazardSearchAssessmentByCichemIdRequest.builder()
                    .cichemId("CICHEM000242008")
                    .build());
    // TODO: Handle 'response' of type AssessmentProjectionResponse
} catch (HazardSearchAssessmentByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssessmentProjectionResponse, HazardSearchAssessmentByCichemIdError> result =
        client.hazardAssessments().hazardSearchAssessmentByCichemIdAsResult(
                HazardSearchAssessmentByCichemIdRequest.builder()
                        .cichemId("CICHEM000242008")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<AssessmentProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchAssessmentByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchAssessmentByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchAssessmentByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[AssessmentProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/AssessmentProjectionResponse.kt)</code>

**OnError**: <code>[HazardSearchAssessmentByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssessmentByCichemIdError.kt)</code> holding <code>[HazardSearchAssessmentByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssessmentByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssessmentProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/AssessmentProjectionResponse.kt), [HazardSearchAssessmentByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssessmentByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CarcinogenicClassificationSearchResponse hazardSearchCarcinogenicClassificationByCichemId(HazardSearchCarcinogenicClassificationByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns carcinogenic classification records for one Chemical Insights Unique Chemical ID. Empty matches return data=[].

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CarcinogenicClassificationSearchResponse response = client.hazardAssessments()
            .hazardSearchCarcinogenicClassificationByCichemId(
                    HazardSearchCarcinogenicClassificationByCichemIdRequest.builder()
                            .cichemId("CICHEM000215970")
                            .build());
    // TODO: Handle 'response' of type CarcinogenicClassificationSearchResponse
} catch (HazardSearchCarcinogenicClassificationByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationSearchResponse, HazardSearchCarcinogenicClassificationByCichemIdError> result =
        client.hazardAssessments().hazardSearchCarcinogenicClassificationByCichemIdAsResult(
                HazardSearchCarcinogenicClassificationByCichemIdRequest.builder()
                        .cichemId("CICHEM000215970")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CarcinogenicClassificationSearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchCarcinogenicClassificationByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchCarcinogenicClassificationByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchCarcinogenicClassificationByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationSearchResponse.kt)</code>

**OnError**: <code>[HazardSearchCarcinogenicClassificationByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchCarcinogenicClassificationByCichemIdError.kt)</code> holding <code>[HazardSearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchCarcinogenicClassificationByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationSearchResponse.kt), [HazardSearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchCarcinogenicClassificationByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardHtpp

> Source: [HazardHtpp](src/main/kotlin/com/chemicalinsightsapi/api/HazardHtpp.kt)

<details>
<summary><code>List&lt;HtppCategoryResponse&gt; hazardBatchSearchHtppCategoryByCichemId(HazardBatchSearchHtppCategoryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTPP category records for a batch of Chemical Insights Unique Chemical IDs.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HtppCategoryResponse> response = client.hazardHtpp()
            .hazardBatchSearchHtppCategoryByCichemId(
                    HazardBatchSearchHtppCategoryByCichemIdRequest.builder()
                            .body(HtppCategoryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type List<HtppCategoryResponse>
} catch (HazardBatchSearchHtppCategoryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppCategoryResponse>, HazardBatchSearchHtppCategoryByCichemIdError> result =
        client.hazardHtpp().hazardBatchSearchHtppCategoryByCichemIdAsResult(
                HazardBatchSearchHtppCategoryByCichemIdRequest.builder()
                        .body(HtppCategoryBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HtppCategoryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchHtppCategoryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchHtppCategoryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHtppCategoryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HtppCategoryResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryResponse.kt)&gt;</code>

**OnError**: <code>[HazardBatchSearchHtppCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppCategoryByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppCategoryResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryResponse.kt)&gt;, [HazardBatchSearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppCategoryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HtppFeatureProjectionResponse&gt; hazardBatchSearchHtppFeatureByCichemId(HazardBatchSearchHtppFeatureByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTPP feature records for a batch of Chemical Insights Unique Chemical IDs. Supported projections: detail (default), cipher-htpp-feature.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HtppFeatureProjectionResponse> response = client.hazardHtpp()
            .hazardBatchSearchHtppFeatureByCichemId(
                    HazardBatchSearchHtppFeatureByCichemIdRequest.builder()
                            .body(HtppFeatureBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(HtppFeatureProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<HtppFeatureProjectionResponse>
} catch (HazardBatchSearchHtppFeatureByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppFeatureProjectionResponse>, HazardBatchSearchHtppFeatureByCichemIdError> result =
        client.hazardHtpp().hazardBatchSearchHtppFeatureByCichemIdAsResult(
                HazardBatchSearchHtppFeatureByCichemIdRequest.builder()
                        .body(HtppFeatureBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(HtppFeatureProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HtppFeatureProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchHtppFeatureByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchHtppFeatureByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHtppFeatureByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HtppFeatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppFeatureProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardBatchSearchHtppFeatureByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppFeatureByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHtppFeatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppFeatureByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppFeatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppFeatureProjectionResponse.kt)&gt;, [HazardBatchSearchHtppFeatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppFeatureByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HtppPodProjectionResponse&gt; hazardBatchSearchHtppPodByCichemId(HazardBatchSearchHtppPodByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTPP POD records for a batch of Chemical Insights Unique Chemical IDs. Supported projections: detail (default), cipher-pod.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HtppPodProjectionResponse> response = client.hazardHtpp()
            .hazardBatchSearchHtppPodByCichemId(HazardBatchSearchHtppPodByCichemIdRequest.builder()
                    .body(HtppPodBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                            .build())
                    .projection(HtppPodProjection.DETAIL)
                    .build());
    // TODO: Handle 'response' of type List<HtppPodProjectionResponse>
} catch (HazardBatchSearchHtppPodByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppPodProjectionResponse>, HazardBatchSearchHtppPodByCichemIdError> result =
        client.hazardHtpp().hazardBatchSearchHtppPodByCichemIdAsResult(
                HazardBatchSearchHtppPodByCichemIdRequest.builder()
                        .body(HtppPodBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(HtppPodProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HtppPodProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchHtppPodByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchHtppPodByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHtppPodByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HtppPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppPodProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardBatchSearchHtppPodByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppPodByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHtppPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppPodByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppPodProjectionResponse.kt)&gt;, [HazardBatchSearchHtppPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppPodByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>HtppCategoryListResponse hazardListHtppCategory(HazardListHtppCategoryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full HTPP category records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    HtppCategoryListResponse response = client.hazardHtpp().hazardListHtppCategory(
            HazardListHtppCategoryRequest.builder().build());
    // TODO: Handle 'response' of type HtppCategoryListResponse
} catch (HazardListHtppCategoryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HtppCategoryListResponse, HazardListHtppCategoryError> result = client.hazardHtpp()
        .hazardListHtppCategoryAsResult(HazardListHtppCategoryRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<HtppCategoryListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListHtppCategoryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListHtppCategoryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHtppCategoryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[HtppCategoryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryListResponse.kt)</code>

**OnError**: <code>[HazardListHtppCategoryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppCategoryError.kt)</code> holding <code>[HazardListHtppCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppCategoryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HtppCategoryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryListResponse.kt), [HazardListHtppCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppCategoryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>HtppFeatureListResponse hazardListHtppFeature(HazardListHtppFeatureRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full HTPP feature records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    HtppFeatureListResponse response = client.hazardHtpp().hazardListHtppFeature(
            HazardListHtppFeatureRequest.builder().build());
    // TODO: Handle 'response' of type HtppFeatureListResponse
} catch (HazardListHtppFeatureException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HtppFeatureListResponse, HazardListHtppFeatureError> result = client.hazardHtpp()
        .hazardListHtppFeatureAsResult(HazardListHtppFeatureRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<HtppFeatureListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListHtppFeatureError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListHtppFeatureRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHtppFeatureRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[HtppFeatureListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppFeatureListResponse.kt)</code>

**OnError**: <code>[HazardListHtppFeatureException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppFeatureError.kt)</code> holding <code>[HazardListHtppFeatureError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppFeatureError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HtppFeatureListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppFeatureListResponse.kt), [HazardListHtppFeatureError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppFeatureError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>HtppPodListResponse hazardListHtppPod(HazardListHtppPodRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full HTPP POD records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    HtppPodListResponse response = client.hazardHtpp().hazardListHtppPod(
            HazardListHtppPodRequest.builder().build());
    // TODO: Handle 'response' of type HtppPodListResponse
} catch (HazardListHtppPodException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HtppPodListResponse, HazardListHtppPodError> result = client.hazardHtpp()
        .hazardListHtppPodAsResult(HazardListHtppPodRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<HtppPodListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListHtppPodError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListHtppPodRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHtppPodRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[HtppPodListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppPodListResponse.kt)</code>

**OnError**: <code>[HazardListHtppPodException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppPodError.kt)</code> holding <code>[HazardListHtppPodError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppPodError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HtppPodListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppPodListResponse.kt), [HazardListHtppPodError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppPodError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HtppCategoryResponse&gt; hazardSearchHtppCategoryByCichemId(HazardSearchHtppCategoryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTPP category records for one Chemical Insights Unique Chemical ID. Empty matches return empty list.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HtppCategoryResponse> response = client.hazardHtpp().hazardSearchHtppCategoryByCichemId(
            HazardSearchHtppCategoryByCichemIdRequest.builder()
                    .cichemId("CICHEM010365120")
                    .build());
    // TODO: Handle 'response' of type List<HtppCategoryResponse>
} catch (HazardSearchHtppCategoryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppCategoryResponse>, HazardSearchHtppCategoryByCichemIdError> result =
        client.hazardHtpp().hazardSearchHtppCategoryByCichemIdAsResult(
                HazardSearchHtppCategoryByCichemIdRequest.builder()
                        .cichemId("CICHEM010365120")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HtppCategoryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchHtppCategoryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchHtppCategoryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHtppCategoryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HtppCategoryResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchHtppCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppCategoryByCichemIdError.kt)</code> holding <code>[HazardSearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppCategoryResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryResponse.kt)&gt;, [HazardSearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppCategoryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HtppFeatureProjectionResponse&gt; hazardSearchHtppFeatureByCichemId(HazardSearchHtppFeatureByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTPP feature records for one Chemical Insights Unique Chemical ID. Empty matches return empty list.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HtppFeatureProjectionResponse> response = client.hazardHtpp()
            .hazardSearchHtppFeatureByCichemId(HazardSearchHtppFeatureByCichemIdRequest.builder()
                    .cichemId("CICHEM010365120")
                    .build());
    // TODO: Handle 'response' of type List<HtppFeatureProjectionResponse>
} catch (HazardSearchHtppFeatureByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppFeatureProjectionResponse>, HazardSearchHtppFeatureByCichemIdError> result =
        client.hazardHtpp().hazardSearchHtppFeatureByCichemIdAsResult(
                HazardSearchHtppFeatureByCichemIdRequest.builder()
                        .cichemId("CICHEM010365120")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HtppFeatureProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchHtppFeatureByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchHtppFeatureByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHtppFeatureByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HtppFeatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppFeatureProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchHtppFeatureByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppFeatureByCichemIdError.kt)</code> holding <code>[HazardSearchHtppFeatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppFeatureByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppFeatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppFeatureProjectionResponse.kt)&gt;, [HazardSearchHtppFeatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppFeatureByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HtppPodProjectionResponse&gt; hazardSearchHtppPodByCichemId(HazardSearchHtppPodByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTPP POD records for one Chemical Insights Unique Chemical ID. Empty matches return empty list.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HtppPodProjectionResponse> response = client.hazardHtpp().hazardSearchHtppPodByCichemId(
            HazardSearchHtppPodByCichemIdRequest.builder().cichemId("CICHEM010365120").build());
    // TODO: Handle 'response' of type List<HtppPodProjectionResponse>
} catch (HazardSearchHtppPodByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppPodProjectionResponse>, HazardSearchHtppPodByCichemIdError> result =
        client.hazardHtpp().hazardSearchHtppPodByCichemIdAsResult(
                HazardSearchHtppPodByCichemIdRequest.builder().cichemId("CICHEM010365120").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HtppPodProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchHtppPodByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchHtppPodByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHtppPodByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HtppPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppPodProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchHtppPodByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppPodByCichemIdError.kt)</code> holding <code>[HazardSearchHtppPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppPodByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppPodProjectionResponse.kt)&gt;, [HazardSearchHtppPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppPodByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardHttr

> Source: [HazardHttr](src/main/kotlin/com/chemicalinsightsapi/api/HazardHttr.kt)

<details>
<summary><code>List&lt;HttrPodProjectionResponse&gt; hazardBatchSearchHttrPodByCichemId(HazardBatchSearchHttrPodByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTTR POD records for a batch of Chemical Insights Unique Chemical IDs.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttrPodProjectionResponse> response = client.hazardHttr()
            .hazardBatchSearchHttrPodByCichemId(HazardBatchSearchHttrPodByCichemIdRequest.builder()
                    .body(HttrPodBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                            .build())
                    .projection(HttrPodProjection.DETAIL)
                    .build());
    // TODO: Handle 'response' of type List<HttrPodProjectionResponse>
} catch (HazardBatchSearchHttrPodByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttrPodProjectionResponse>, HazardBatchSearchHttrPodByCichemIdError> result =
        client.hazardHttr().hazardBatchSearchHttrPodByCichemIdAsResult(
                HazardBatchSearchHttrPodByCichemIdRequest.builder()
                        .body(HttrPodBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(HttrPodProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttrPodProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchHttrPodByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchHttrPodByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHttrPodByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttrPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrPodProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardBatchSearchHttrPodByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrPodByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHttrPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrPodByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttrPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrPodProjectionResponse.kt)&gt;, [HazardBatchSearchHttrPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrPodByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HttrSignatureProjectionResponse&gt; hazardBatchSearchHttrSignatureByCichemId(HazardBatchSearchHttrSignatureByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTTR signature records for a batch of Chemical Insights Unique Chemical IDs. The 'cipher-httr-signature' projection returns a wrapper with signatures and celltype nodes.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttrSignatureProjectionResponse> response = client.hazardHttr()
            .hazardBatchSearchHttrSignatureByCichemId(
                    HazardBatchSearchHttrSignatureByCichemIdRequest.builder()
                            .body(HttrSignatureBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(HttrSignatureProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<HttrSignatureProjectionResponse>
} catch (HazardBatchSearchHttrSignatureByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttrSignatureProjectionResponse>, HazardBatchSearchHttrSignatureByCichemIdError> result =
        client.hazardHttr().hazardBatchSearchHttrSignatureByCichemIdAsResult(
                HazardBatchSearchHttrSignatureByCichemIdRequest.builder()
                        .body(HttrSignatureBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(HttrSignatureProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttrSignatureProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchHttrSignatureByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchHttrSignatureByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchHttrSignatureByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttrSignatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrSignatureProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardBatchSearchHttrSignatureByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrSignatureByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHttrSignatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrSignatureByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttrSignatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrSignatureProjectionResponse.kt)&gt;, [HazardBatchSearchHttrSignatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrSignatureByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>HttrPodListResponse hazardListHttrPod(HazardListHttrPodRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full HTTR POD records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    HttrPodListResponse response = client.hazardHttr().hazardListHttrPod(
            HazardListHttrPodRequest.builder().build());
    // TODO: Handle 'response' of type HttrPodListResponse
} catch (HazardListHttrPodException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HttrPodListResponse, HazardListHttrPodError> result = client.hazardHttr()
        .hazardListHttrPodAsResult(HazardListHttrPodRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<HttrPodListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListHttrPodError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListHttrPodRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHttrPodRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[HttrPodListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttrPodListResponse.kt)</code>

**OnError**: <code>[HazardListHttrPodException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrPodError.kt)</code> holding <code>[HazardListHttrPodError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrPodError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HttrPodListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttrPodListResponse.kt), [HazardListHttrPodError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrPodError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>HttrSignatureListResponse hazardListHttrSignature(HazardListHttrSignatureRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full HTTR signature records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size, sort and projection are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    HttrSignatureListResponse response = client.hazardHttr().hazardListHttrSignature(
            HazardListHttrSignatureRequest.builder().build());
    // TODO: Handle 'response' of type HttrSignatureListResponse
} catch (HazardListHttrSignatureException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HttrSignatureListResponse, HazardListHttrSignatureError> result = client.hazardHttr()
        .hazardListHttrSignatureAsResult(HazardListHttrSignatureRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<HttrSignatureListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListHttrSignatureError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListHttrSignatureRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListHttrSignatureRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[HttrSignatureListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttrSignatureListResponse.kt)</code>

**OnError**: <code>[HazardListHttrSignatureException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrSignatureError.kt)</code> holding <code>[HazardListHttrSignatureError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrSignatureError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HttrSignatureListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttrSignatureListResponse.kt), [HazardListHttrSignatureError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrSignatureError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HttrPodProjectionResponse&gt; hazardSearchHttrPodByCichemId(HazardSearchHttrPodByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTTR POD records for one Chemical Insights Unique Chemical ID. Empty matches return empty list.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttrPodProjectionResponse> response = client.hazardHttr().hazardSearchHttrPodByCichemId(
            HazardSearchHttrPodByCichemIdRequest.builder().cichemId("CICHEM010365120").build());
    // TODO: Handle 'response' of type List<HttrPodProjectionResponse>
} catch (HazardSearchHttrPodByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttrPodProjectionResponse>, HazardSearchHttrPodByCichemIdError> result =
        client.hazardHttr().hazardSearchHttrPodByCichemIdAsResult(
                HazardSearchHttrPodByCichemIdRequest.builder().cichemId("CICHEM010365120").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttrPodProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchHttrPodByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchHttrPodByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHttrPodByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttrPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrPodProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchHttrPodByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrPodByCichemIdError.kt)</code> holding <code>[HazardSearchHttrPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrPodByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttrPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrPodProjectionResponse.kt)&gt;, [HazardSearchHttrPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrPodByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HttrSignatureProjectionResponse&gt; hazardSearchHttrSignatureByCichemId(HazardSearchHttrSignatureByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns HTTR signature records for one Chemical Insights Unique Chemical ID. Empty matches return empty list.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HttrSignatureProjectionResponse> response = client.hazardHttr()
            .hazardSearchHttrSignatureByCichemId(
                    HazardSearchHttrSignatureByCichemIdRequest.builder()
                            .cichemId("CICHEM010365120")
                            .build());
    // TODO: Handle 'response' of type List<HttrSignatureProjectionResponse>
} catch (HazardSearchHttrSignatureByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttrSignatureProjectionResponse>, HazardSearchHttrSignatureByCichemIdError> result =
        client.hazardHttr().hazardSearchHttrSignatureByCichemIdAsResult(
                HazardSearchHttrSignatureByCichemIdRequest.builder()
                        .cichemId("CICHEM010365120")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HttrSignatureProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchHttrSignatureByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchHttrSignatureByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchHttrSignatureByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HttrSignatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrSignatureProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchHttrSignatureByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrSignatureByCichemIdError.kt)</code> holding <code>[HazardSearchHttrSignatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrSignatureByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttrSignatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrSignatureProjectionResponse.kt)&gt;, [HazardSearchHttrSignatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrSignatureByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardInVivo

> Source: [HazardInVivo](src/main/kotlin/com/chemicalinsightsapi/api/HazardInVivo.kt)

<details>
<summary><code>InVivoSummaryLookupProjectionResponse hazardBatchSearchInVivoSummaryByCichemId(HazardBatchSearchInVivoSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all matching in vivo records for a batch of Chemical Insights Unique Chemical IDs using the selected projection, without pagination or sorting.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    InVivoSummaryLookupProjectionResponse response = client.hazardInVivo()
            .hazardBatchSearchInVivoSummaryByCichemId(
                    HazardBatchSearchInVivoSummaryByCichemIdRequest.builder()
                            .body(InVivoSummaryBatchByCichemIdRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(InVivoSummaryProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type InVivoSummaryLookupProjectionResponse
} catch (HazardBatchSearchInVivoSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<InVivoSummaryLookupProjectionResponse, HazardBatchSearchInVivoSummaryByCichemIdError> result =
        client.hazardInVivo().hazardBatchSearchInVivoSummaryByCichemIdAsResult(
                HazardBatchSearchInVivoSummaryByCichemIdRequest.builder()
                        .body(InVivoSummaryBatchByCichemIdRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(InVivoSummaryProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<InVivoSummaryLookupProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchInVivoSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchInVivoSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchInVivoSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[InVivoSummaryLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/InVivoSummaryLookupProjectionResponse.kt)</code>

**OnError**: <code>[HazardBatchSearchInVivoSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchInVivoSummaryByCichemIdError.kt)</code> holding <code>[HazardBatchSearchInVivoSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchInVivoSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[InVivoSummaryLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/InVivoSummaryLookupProjectionResponse.kt), [HazardBatchSearchInVivoSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchInVivoSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>InVivoSummaryListResponse hazardListInVivoSummary(HazardListInVivoSummaryRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full in vivo summary records ordered by cichem_id and id using keyset pagination. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    InVivoSummaryListResponse response = client.hazardInVivo().hazardListInVivoSummary(
            HazardListInVivoSummaryRequest.builder().build());
    // TODO: Handle 'response' of type InVivoSummaryListResponse
} catch (HazardListInVivoSummaryException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<InVivoSummaryListResponse, HazardListInVivoSummaryError> result = client.hazardInVivo()
        .hazardListInVivoSummaryAsResult(HazardListInVivoSummaryRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<InVivoSummaryListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListInVivoSummaryError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListInVivoSummaryRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListInVivoSummaryRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[InVivoSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVivoSummaryListResponse.kt)</code>

**OnError**: <code>[HazardListInVivoSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListInVivoSummaryError.kt)</code> holding <code>[HazardListInVivoSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListInVivoSummaryError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[InVivoSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVivoSummaryListResponse.kt), [HazardListInVivoSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListInVivoSummaryError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>InVivoSummaryLookupProjectionResponse hazardSearchInVivoSummaryByCichemId(HazardSearchInVivoSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all matching records for one Chemical Insights Unique Chemical ID using the selected projection, without pagination or sorting. The cipher-exec-summary projection returns its existing aggregated hierarchy.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    InVivoSummaryLookupProjectionResponse response = client.hazardInVivo()
            .hazardSearchInVivoSummaryByCichemId(
                    HazardSearchInVivoSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000238485")
                            .build());
    // TODO: Handle 'response' of type InVivoSummaryLookupProjectionResponse
} catch (HazardSearchInVivoSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<InVivoSummaryLookupProjectionResponse, HazardSearchInVivoSummaryByCichemIdError> result =
        client.hazardInVivo().hazardSearchInVivoSummaryByCichemIdAsResult(
                HazardSearchInVivoSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000238485")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<InVivoSummaryLookupProjectionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchInVivoSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchInVivoSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchInVivoSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[InVivoSummaryLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/InVivoSummaryLookupProjectionResponse.kt)</code>

**OnError**: <code>[HazardSearchInVivoSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchInVivoSummaryByCichemIdError.kt)</code> holding <code>[HazardSearchInVivoSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchInVivoSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[InVivoSummaryLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/InVivoSummaryLookupProjectionResponse.kt), [HazardSearchInVivoSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchInVivoSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardModelsSummary

> Source: [HazardModelsSummary](src/main/kotlin/com/chemicalinsightsapi/api/HazardModelsSummary.kt)

<details>
<summary><code>List&lt;ModelsExecSummaryResponse&gt; hazardSearchModelsExecSummaryByCichemId(HazardSearchModelsExecSummaryByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns a fixed-shape executive summary (always 5 rows) indicating data presence and result classification for the following hazard models: ToxCast AR pathway model 2017, ToxCast ER pathway model 2017, OPERA COMPARA, OPERA CERAPP, and OPERA CATMoS. Each row's 'present' is 1 when a positive (bioactivity models) or reliable (structure-based models) result is found, otherwise 0.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ModelsExecSummaryResponse> response = client.hazardModelsSummary()
            .hazardSearchModelsExecSummaryByCichemId(
                    HazardSearchModelsExecSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000249409")
                            .build());
    // TODO: Handle 'response' of type List<ModelsExecSummaryResponse>
} catch (HazardSearchModelsExecSummaryByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ModelsExecSummaryResponse>, HazardSearchModelsExecSummaryByCichemIdError> result =
        client.hazardModelsSummary().hazardSearchModelsExecSummaryByCichemIdAsResult(
                HazardSearchModelsExecSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000249409")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ModelsExecSummaryResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchModelsExecSummaryByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchModelsExecSummaryByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchModelsExecSummaryByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ModelsExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/ModelsExecSummaryResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchModelsExecSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchModelsExecSummaryByCichemIdError.kt)</code> holding <code>[HazardSearchModelsExecSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchModelsExecSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ModelsExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/ModelsExecSummaryResponse.kt)&gt;, [HazardSearchModelsExecSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchModelsExecSummaryByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardOpera

> Source: [HazardOpera](src/main/kotlin/com/chemicalinsightsapi/api/HazardOpera.kt)

<details>
<summary><code>List&lt;OperaCatmosEndpointProjectionResponse&gt; hazardBatchSearchOperaCatmosEndpointByCichemId(HazardBatchSearchOperaCatmosEndpointByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all OPERA CatMOS endpoint prediction records for the provided list of cichem_id values.
Supports optional 'projection' query parameter.
Allowed projection values: detail (default), cipher-catmos.
Returns an empty list when no records match (not an error).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<OperaCatmosEndpointProjectionResponse> response = client.hazardOpera()
            .hazardBatchSearchOperaCatmosEndpointByCichemId(
                    HazardBatchSearchOperaCatmosEndpointByCichemIdRequest.builder()
                            .body(OperaCatmosEndpointBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(OperaCatmosEndpointProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<OperaCatmosEndpointProjectionResponse>
} catch (HazardBatchSearchOperaCatmosEndpointByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<OperaCatmosEndpointProjectionResponse>, HazardBatchSearchOperaCatmosEndpointByCichemIdError> result =
        client.hazardOpera().hazardBatchSearchOperaCatmosEndpointByCichemIdAsResult(
                HazardBatchSearchOperaCatmosEndpointByCichemIdRequest.builder()
                        .body(OperaCatmosEndpointBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(OperaCatmosEndpointProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<OperaCatmosEndpointProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchOperaCatmosEndpointByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchOperaCatmosEndpointByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchOperaCatmosEndpointByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[OperaCatmosEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCatmosEndpointProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardBatchSearchOperaCatmosEndpointByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCatmosEndpointByCichemIdError.kt)</code> holding <code>[HazardBatchSearchOperaCatmosEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCatmosEndpointByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[OperaCatmosEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCatmosEndpointProjectionResponse.kt)&gt;, [HazardBatchSearchOperaCatmosEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCatmosEndpointByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;OperaCerappComparaEndpointProjectionResponse&gt; hazardBatchSearchOperaCerappComparaEndpointByCichemId(HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all OPERA CERAPP/CoMPARA endpoint prediction records for the provided list of cichem_id values.
Supports optional 'projection' query parameter.
Allowed projection values: detail (default), cipher-compara.
Returns an empty list when no records match (not an error).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<OperaCerappComparaEndpointProjectionResponse> response = client.hazardOpera()
            .hazardBatchSearchOperaCerappComparaEndpointByCichemId(
                    HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest.builder()
                            .body(OperaCerappComparaEndpointBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(OperaCerappComparaEndpointProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<OperaCerappComparaEndpointProjectionResponse>
} catch (HazardBatchSearchOperaCerappComparaEndpointByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<OperaCerappComparaEndpointProjectionResponse>, HazardBatchSearchOperaCerappComparaEndpointByCichemIdError> result =
        client.hazardOpera().hazardBatchSearchOperaCerappComparaEndpointByCichemIdAsResult(
                HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest.builder()
                        .body(OperaCerappComparaEndpointBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(OperaCerappComparaEndpointProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<OperaCerappComparaEndpointProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchOperaCerappComparaEndpointByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[OperaCerappComparaEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCerappComparaEndpointProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardBatchSearchOperaCerappComparaEndpointByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.kt)</code> holding <code>[HazardBatchSearchOperaCerappComparaEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[OperaCerappComparaEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCerappComparaEndpointProjectionResponse.kt)&gt;, [HazardBatchSearchOperaCerappComparaEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>OperaCatmosEndpointListResponse hazardListOperaCatmosEndpoint(HazardListOperaCatmosEndpointRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    OperaCatmosEndpointListResponse response = client.hazardOpera().hazardListOperaCatmosEndpoint(
            HazardListOperaCatmosEndpointRequest.builder().build());
    // TODO: Handle 'response' of type OperaCatmosEndpointListResponse
} catch (HazardListOperaCatmosEndpointException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<OperaCatmosEndpointListResponse, HazardListOperaCatmosEndpointError> result =
        client.hazardOpera().hazardListOperaCatmosEndpointAsResult(
                HazardListOperaCatmosEndpointRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<OperaCatmosEndpointListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListOperaCatmosEndpointError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListOperaCatmosEndpointRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListOperaCatmosEndpointRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[OperaCatmosEndpointListResponse](src/main/kotlin/com/chemicalinsightsapi/models/OperaCatmosEndpointListResponse.kt)</code>

**OnError**: <code>[HazardListOperaCatmosEndpointException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCatmosEndpointError.kt)</code> holding <code>[HazardListOperaCatmosEndpointError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCatmosEndpointError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[OperaCatmosEndpointListResponse](src/main/kotlin/com/chemicalinsightsapi/models/OperaCatmosEndpointListResponse.kt), [HazardListOperaCatmosEndpointError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCatmosEndpointError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>OperaCerappComparaEndpointListResponse hazardListOperaCerappComparaEndpoint(HazardListOperaCerappComparaEndpointRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    OperaCerappComparaEndpointListResponse response = client.hazardOpera()
            .hazardListOperaCerappComparaEndpoint(
                    HazardListOperaCerappComparaEndpointRequest.builder().build());
    // TODO: Handle 'response' of type OperaCerappComparaEndpointListResponse
} catch (HazardListOperaCerappComparaEndpointException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<OperaCerappComparaEndpointListResponse, HazardListOperaCerappComparaEndpointError> result =
        client.hazardOpera().hazardListOperaCerappComparaEndpointAsResult(
                HazardListOperaCerappComparaEndpointRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<OperaCerappComparaEndpointListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListOperaCerappComparaEndpointError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListOperaCerappComparaEndpointRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListOperaCerappComparaEndpointRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[OperaCerappComparaEndpointListResponse](src/main/kotlin/com/chemicalinsightsapi/models/OperaCerappComparaEndpointListResponse.kt)</code>

**OnError**: <code>[HazardListOperaCerappComparaEndpointException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCerappComparaEndpointError.kt)</code> holding <code>[HazardListOperaCerappComparaEndpointError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCerappComparaEndpointError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[OperaCerappComparaEndpointListResponse](src/main/kotlin/com/chemicalinsightsapi/models/OperaCerappComparaEndpointListResponse.kt), [HazardListOperaCerappComparaEndpointError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCerappComparaEndpointError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;OperaCatmosEndpointProjectionResponse&gt; hazardSearchOperaCatmosEndpointByCichemId(HazardSearchOperaCatmosEndpointByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all OPERA CatMOS endpoint prediction records for the given cichem_id.
Supports optional 'projection' query parameter to control response shape:
- detail (default): all fields including neighbor arrays
- cipher-catmos: optimized fields for Navigator UI (includes neighbor arrays)
Returns an empty list when no records are found (not an error).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<OperaCatmosEndpointProjectionResponse> response = client.hazardOpera()
            .hazardSearchOperaCatmosEndpointByCichemId(
                    HazardSearchOperaCatmosEndpointByCichemIdRequest.builder()
                            .cichemId("CICHEM-001")
                            .projection(OperaCatmosEndpointProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<OperaCatmosEndpointProjectionResponse>
} catch (HazardSearchOperaCatmosEndpointByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<OperaCatmosEndpointProjectionResponse>, HazardSearchOperaCatmosEndpointByCichemIdError> result =
        client.hazardOpera().hazardSearchOperaCatmosEndpointByCichemIdAsResult(
                HazardSearchOperaCatmosEndpointByCichemIdRequest.builder()
                        .cichemId("CICHEM-001")
                        .projection(OperaCatmosEndpointProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<OperaCatmosEndpointProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchOperaCatmosEndpointByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchOperaCatmosEndpointByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchOperaCatmosEndpointByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[OperaCatmosEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCatmosEndpointProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchOperaCatmosEndpointByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCatmosEndpointByCichemIdError.kt)</code> holding <code>[HazardSearchOperaCatmosEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCatmosEndpointByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[OperaCatmosEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCatmosEndpointProjectionResponse.kt)&gt;, [HazardSearchOperaCatmosEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCatmosEndpointByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;OperaCerappComparaEndpointProjectionResponse&gt; hazardSearchOperaCerappComparaEndpointByCichemId(HazardSearchOperaCerappComparaEndpointByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all OPERA CERAPP/CoMPARA endpoint prediction records for the given cichem_id.
Supports optional 'projection' query parameter to control response shape:
- detail (default): all fields including neighbor arrays
- cipher-compara: optimized fields for Navigator UI (includes neighbor arrays)
Returns an empty list when no records are found (not an error).

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<OperaCerappComparaEndpointProjectionResponse> response = client.hazardOpera()
            .hazardSearchOperaCerappComparaEndpointByCichemId(
                    HazardSearchOperaCerappComparaEndpointByCichemIdRequest.builder()
                            .cichemId("CICHEM-001")
                            .projection(OperaCerappComparaEndpointProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<OperaCerappComparaEndpointProjectionResponse>
} catch (HazardSearchOperaCerappComparaEndpointByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<OperaCerappComparaEndpointProjectionResponse>, HazardSearchOperaCerappComparaEndpointByCichemIdError> result =
        client.hazardOpera().hazardSearchOperaCerappComparaEndpointByCichemIdAsResult(
                HazardSearchOperaCerappComparaEndpointByCichemIdRequest.builder()
                        .cichemId("CICHEM-001")
                        .projection(OperaCerappComparaEndpointProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<OperaCerappComparaEndpointProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchOperaCerappComparaEndpointByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchOperaCerappComparaEndpointByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchOperaCerappComparaEndpointByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[OperaCerappComparaEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCerappComparaEndpointProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchOperaCerappComparaEndpointByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCerappComparaEndpointByCichemIdError.kt)</code> holding <code>[HazardSearchOperaCerappComparaEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCerappComparaEndpointByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[OperaCerappComparaEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCerappComparaEndpointProjectionResponse.kt)&gt;, [HazardSearchOperaCerappComparaEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCerappComparaEndpointByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardSkinSensitization

> Source: [HazardSkinSensitization](src/main/kotlin/com/chemicalinsightsapi/api/HazardSkinSensitization.kt)

<details>
<summary><code>SkinSensitizationSummarySearchResponse hazardBatchSearchSkinSensitizationByCichemId(HazardBatchSearchSkinSensitizationByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all skin sensitization records for a batch of Chemical Insights Unique Chemical IDs. Results have no guaranteed order.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SkinSensitizationSummarySearchResponse response = client.hazardSkinSensitization()
            .hazardBatchSearchSkinSensitizationByCichemId(
                    HazardBatchSearchSkinSensitizationByCichemIdRequest.builder()
                            .body(SkinSensitizationByCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build());
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (HazardBatchSearchSkinSensitizationByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, HazardBatchSearchSkinSensitizationByCichemIdError> result =
        client.hazardSkinSensitization().hazardBatchSearchSkinSensitizationByCichemIdAsResult(
                HazardBatchSearchSkinSensitizationByCichemIdRequest.builder()
                        .body(SkinSensitizationByCichemIdBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SkinSensitizationSummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchSkinSensitizationByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchSkinSensitizationByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchSkinSensitizationByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt)</code>

**OnError**: <code>[HazardBatchSearchSkinSensitizationByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchSkinSensitizationByCichemIdError.kt)</code> holding <code>[HazardBatchSearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchSkinSensitizationByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt), [HazardBatchSearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchSkinSensitizationByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SkinSensitizationListResponse hazardListSkinSensitization(HazardListSkinSensitizationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns skin sensitization records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SkinSensitizationListResponse response = client.hazardSkinSensitization()
            .hazardListSkinSensitization(HazardListSkinSensitizationRequest.builder().build());
    // TODO: Handle 'response' of type SkinSensitizationListResponse
} catch (HazardListSkinSensitizationException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationListResponse, HazardListSkinSensitizationError> result =
        client.hazardSkinSensitization().hazardListSkinSensitizationAsResult(
                HazardListSkinSensitizationRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SkinSensitizationListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListSkinSensitizationError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListSkinSensitizationRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListSkinSensitizationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SkinSensitizationListResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationListResponse.kt)</code>

**OnError**: <code>[HazardListSkinSensitizationException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListSkinSensitizationError.kt)</code> holding <code>[HazardListSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListSkinSensitizationError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SkinSensitizationListResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationListResponse.kt), [HazardListSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListSkinSensitizationError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SkinSensitizationSummarySearchResponse hazardSearchSkinSensitization(HazardSearchSkinSensitizationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all skin sensitization records filtered by cichem_id. Results have no guaranteed order.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SkinSensitizationSummarySearchResponse response = client.hazardSkinSensitization()
            .hazardSearchSkinSensitization(HazardSearchSkinSensitizationRequest.builder()
                    .cichemId("CICHEM000278713")
                    .build());
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (HazardSearchSkinSensitizationException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, HazardSearchSkinSensitizationError> result =
        client.hazardSkinSensitization().hazardSearchSkinSensitizationAsResult(
                HazardSearchSkinSensitizationRequest.builder().cichemId("CICHEM000278713").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SkinSensitizationSummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchSkinSensitizationError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchSkinSensitizationRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchSkinSensitizationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt)</code>

**OnError**: <code>[HazardSearchSkinSensitizationException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationError.kt)</code> holding <code>[HazardSearchSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt), [HazardSearchSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SkinSensitizationSummarySearchResponse hazardSearchSkinSensitizationByCichemId(HazardSearchSkinSensitizationByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all skin sensitization records for one Chemical Insights Unique Chemical ID. Results have no guaranteed order. Empty matches return data=[].

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SkinSensitizationSummarySearchResponse response = client.hazardSkinSensitization()
            .hazardSearchSkinSensitizationByCichemId(
                    HazardSearchSkinSensitizationByCichemIdRequest.builder()
                            .cichemId("CICHEM000278713")
                            .build());
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (HazardSearchSkinSensitizationByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, HazardSearchSkinSensitizationByCichemIdError> result =
        client.hazardSkinSensitization().hazardSearchSkinSensitizationByCichemIdAsResult(
                HazardSearchSkinSensitizationByCichemIdRequest.builder()
                        .cichemId("CICHEM000278713")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SkinSensitizationSummarySearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchSkinSensitizationByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchSkinSensitizationByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchSkinSensitizationByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt)</code>

**OnError**: <code>[HazardSearchSkinSensitizationByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationByCichemIdError.kt)</code> holding <code>[HazardSearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt), [HazardSearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## HazardToxCast

> Source: [HazardToxCast](src/main/kotlin/com/chemicalinsightsapi/api/HazardToxCast.kt)

<details>
<summary><code>List&lt;ToxcastArPathwayModelProjectionResponse&gt; hazardBatchSearchToxcastArPathwayModelByCichemId(HazardBatchSearchToxcastArPathwayModelByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns ToxCast androgen receptor pathway model predictions for multiple CIChem identifiers.
Supports optional 'projection' query parameter.
Allowed projection values: detail (default), cipher-toxcast-ar.
Maximum batch size is 1000.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ToxcastArPathwayModelProjectionResponse> response = client.hazardToxCast()
            .hazardBatchSearchToxcastArPathwayModelByCichemId(
                    HazardBatchSearchToxcastArPathwayModelByCichemIdRequest.builder()
                            .body(ToxcastArPathwayModelBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(ToxcastArPathwayModelProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<ToxcastArPathwayModelProjectionResponse>
} catch (HazardBatchSearchToxcastArPathwayModelByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ToxcastArPathwayModelProjectionResponse>, HazardBatchSearchToxcastArPathwayModelByCichemIdError> result =
        client.hazardToxCast().hazardBatchSearchToxcastArPathwayModelByCichemIdAsResult(
                HazardBatchSearchToxcastArPathwayModelByCichemIdRequest.builder()
                        .body(ToxcastArPathwayModelBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(ToxcastArPathwayModelProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ToxcastArPathwayModelProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchToxcastArPathwayModelByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchToxcastArPathwayModelByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchToxcastArPathwayModelByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ToxcastArPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastArPathwayModelProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardBatchSearchToxcastArPathwayModelByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastArPathwayModelByCichemIdError.kt)</code> holding <code>[HazardBatchSearchToxcastArPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastArPathwayModelByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ToxcastArPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastArPathwayModelProjectionResponse.kt)&gt;, [HazardBatchSearchToxcastArPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastArPathwayModelByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;ToxcastErPathwayModelProjectionResponse&gt; hazardBatchSearchToxcastErPathwayModelByCichemId(HazardBatchSearchToxcastErPathwayModelByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns ToxCast estrogen receptor pathway model predictions for multiple CIChem identifiers. Supports optional 'projection' query parameter. Allowed projection values: detail (default), cipher-toxcast-er. Maximum batch size is 1000.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ToxcastErPathwayModelProjectionResponse> response = client.hazardToxCast()
            .hazardBatchSearchToxcastErPathwayModelByCichemId(
                    HazardBatchSearchToxcastErPathwayModelByCichemIdRequest.builder()
                            .body(ToxcastErPathwayModelBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(ToxcastErPathwayModelProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<ToxcastErPathwayModelProjectionResponse>
} catch (HazardBatchSearchToxcastErPathwayModelByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ToxcastErPathwayModelProjectionResponse>, HazardBatchSearchToxcastErPathwayModelByCichemIdError> result =
        client.hazardToxCast().hazardBatchSearchToxcastErPathwayModelByCichemIdAsResult(
                HazardBatchSearchToxcastErPathwayModelByCichemIdRequest.builder()
                        .body(ToxcastErPathwayModelBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .projection(ToxcastErPathwayModelProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ToxcastErPathwayModelProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardBatchSearchToxcastErPathwayModelByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardBatchSearchToxcastErPathwayModelByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardBatchSearchToxcastErPathwayModelByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ToxcastErPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastErPathwayModelProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardBatchSearchToxcastErPathwayModelByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastErPathwayModelByCichemIdError.kt)</code> holding <code>[HazardBatchSearchToxcastErPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastErPathwayModelByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ToxcastErPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastErPathwayModelProjectionResponse.kt)&gt;, [HazardBatchSearchToxcastErPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastErPathwayModelByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ToxcastArPathwayModelListResponse hazardListToxcastArPathwayModel(HazardListToxcastArPathwayModelRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ToxcastArPathwayModelListResponse response = client.hazardToxCast()
            .hazardListToxcastArPathwayModel(HazardListToxcastArPathwayModelRequest.builder()
                    .build());
    // TODO: Handle 'response' of type ToxcastArPathwayModelListResponse
} catch (HazardListToxcastArPathwayModelException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ToxcastArPathwayModelListResponse, HazardListToxcastArPathwayModelError> result =
        client.hazardToxCast().hazardListToxcastArPathwayModelAsResult(
                HazardListToxcastArPathwayModelRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ToxcastArPathwayModelListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListToxcastArPathwayModelError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListToxcastArPathwayModelRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListToxcastArPathwayModelRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ToxcastArPathwayModelListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ToxcastArPathwayModelListResponse.kt)</code>

**OnError**: <code>[HazardListToxcastArPathwayModelException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastArPathwayModelError.kt)</code> holding <code>[HazardListToxcastArPathwayModelError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastArPathwayModelError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ToxcastArPathwayModelListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ToxcastArPathwayModelListResponse.kt), [HazardListToxcastArPathwayModelError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastArPathwayModelError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ToxcastErPathwayModelListResponse hazardListToxcastErPathwayModel(HazardListToxcastErPathwayModelRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns full records ordered by cichem_id and id. total is the page size. Traversal is not a snapshot; concurrent changes can cause omissions or repeats. page, size and sort are not supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ToxcastErPathwayModelListResponse response = client.hazardToxCast()
            .hazardListToxcastErPathwayModel(HazardListToxcastErPathwayModelRequest.builder()
                    .build());
    // TODO: Handle 'response' of type ToxcastErPathwayModelListResponse
} catch (HazardListToxcastErPathwayModelException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ToxcastErPathwayModelListResponse, HazardListToxcastErPathwayModelError> result =
        client.hazardToxCast().hazardListToxcastErPathwayModelAsResult(
                HazardListToxcastErPathwayModelRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ToxcastErPathwayModelListResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardListToxcastErPathwayModelError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardListToxcastErPathwayModelRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardListToxcastErPathwayModelRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ToxcastErPathwayModelListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ToxcastErPathwayModelListResponse.kt)</code>

**OnError**: <code>[HazardListToxcastErPathwayModelException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastErPathwayModelError.kt)</code> holding <code>[HazardListToxcastErPathwayModelError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastErPathwayModelError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ToxcastErPathwayModelListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ToxcastErPathwayModelListResponse.kt), [HazardListToxcastErPathwayModelError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastErPathwayModelError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;ToxcastArPathwayModelProjectionResponse&gt; hazardSearchToxcastArPathwayModelByCichemId(HazardSearchToxcastArPathwayModelByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all ToxCast androgen receptor pathway model predictions for the specified CIChem identifier.
Supports optional 'projection' query parameter to control response shape:
- detail (default): all fields including confidence intervals, cytotoxicity, and pseudo AC metrics
- cipher-toxcast-ar: flattened agonist and antagonist model results
Returns an empty list if no results are found.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ToxcastArPathwayModelProjectionResponse> response = client.hazardToxCast()
            .hazardSearchToxcastArPathwayModelByCichemId(
                    HazardSearchToxcastArPathwayModelByCichemIdRequest.builder()
                            .cichemId("CICHEM_12345")
                            .projection(ToxcastArPathwayModelProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<ToxcastArPathwayModelProjectionResponse>
} catch (HazardSearchToxcastArPathwayModelByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ToxcastArPathwayModelProjectionResponse>, HazardSearchToxcastArPathwayModelByCichemIdError> result =
        client.hazardToxCast().hazardSearchToxcastArPathwayModelByCichemIdAsResult(
                HazardSearchToxcastArPathwayModelByCichemIdRequest.builder()
                        .cichemId("CICHEM_12345")
                        .projection(ToxcastArPathwayModelProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ToxcastArPathwayModelProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchToxcastArPathwayModelByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchToxcastArPathwayModelByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchToxcastArPathwayModelByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ToxcastArPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastArPathwayModelProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchToxcastArPathwayModelByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastArPathwayModelByCichemIdError.kt)</code> holding <code>[HazardSearchToxcastArPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastArPathwayModelByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ToxcastArPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastArPathwayModelProjectionResponse.kt)&gt;, [HazardSearchToxcastArPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastArPathwayModelByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;ToxcastErPathwayModelProjectionResponse&gt; hazardSearchToxcastErPathwayModelByCichemId(HazardSearchToxcastErPathwayModelByCichemIdRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all ToxCast estrogen receptor pathway model predictions for the specified CIChem identifier.
Supports optional 'projection' query parameter to control response shape:
- detail (default): all fields including threshold values and references
- cipher-toxcast-er: fields for the Navigator UI
Returns an empty list if no results are found.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<ToxcastErPathwayModelProjectionResponse> response = client.hazardToxCast()
            .hazardSearchToxcastErPathwayModelByCichemId(
                    HazardSearchToxcastErPathwayModelByCichemIdRequest.builder()
                            .cichemId("CICHEM_12345")
                            .projection(ToxcastErPathwayModelProjection.DETAIL)
                            .build());
    // TODO: Handle 'response' of type List<ToxcastErPathwayModelProjectionResponse>
} catch (HazardSearchToxcastErPathwayModelByCichemIdException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ToxcastErPathwayModelProjectionResponse>, HazardSearchToxcastErPathwayModelByCichemIdError> result =
        client.hazardToxCast().hazardSearchToxcastErPathwayModelByCichemIdAsResult(
                HazardSearchToxcastErPathwayModelByCichemIdRequest.builder()
                        .cichemId("CICHEM_12345")
                        .projection(ToxcastErPathwayModelProjection.DETAIL)
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<ToxcastErPathwayModelProjectionResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<HazardSearchToxcastErPathwayModelByCichemIdError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[HazardSearchToxcastErPathwayModelByCichemIdRequest](src/main/kotlin/com/chemicalinsightsapi/requests/HazardSearchToxcastErPathwayModelByCichemIdRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[ToxcastErPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastErPathwayModelProjectionResponse.kt)&gt;</code>

**OnError**: <code>[HazardSearchToxcastErPathwayModelByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastErPathwayModelByCichemIdError.kt)</code> holding <code>[HazardSearchToxcastErPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastErPathwayModelByCichemIdError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ToxcastErPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastErPathwayModelProjectionResponse.kt)&gt;, [HazardSearchToxcastErPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastErPathwayModelByCichemIdError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## PlatformApiKeys

> Source: [PlatformApiKeys](src/main/kotlin/com/chemicalinsightsapi/api/PlatformApiKeys.kt)

<details>
<summary><code>ApiKeyRequestResponse requestApiKey(RequestApiKeyRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Records a request in ci_api.api_keys with status submitted. An administrator reviews the request and approves it. The key is never returned by this endpoint. Only one request is accepted per email address. This endpoint does not require an API key.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ApiKeyRequestResponse response = client.platformApiKeys().requestApiKey(
            RequestApiKeyRequest.builder().body(ApiKeyRequest.builder().build()).build());
    // TODO: Handle 'response' of type ApiKeyRequestResponse
} catch (RequestApiKeyException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ApiKeyRequestResponse, RequestApiKeyError> result = client.platformApiKeys()
        .requestApiKeyAsResult(RequestApiKeyRequest.builder()
                .body(ApiKeyRequest.builder().build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ApiKeyRequestResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<RequestApiKeyError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[RequestApiKeyRequest](src/main/kotlin/com/chemicalinsightsapi/requests/RequestApiKeyRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ApiKeyRequestResponse](src/main/kotlin/com/chemicalinsightsapi/models/ApiKeyRequestResponse.kt)</code>

**OnError**: <code>[RequestApiKeyException](src/main/kotlin/com/chemicalinsightsapi/errors/RequestApiKeyError.kt)</code> holding <code>[RequestApiKeyError](src/main/kotlin/com/chemicalinsightsapi/errors/RequestApiKeyError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ApiKeyRequestResponse](src/main/kotlin/com/chemicalinsightsapi/models/ApiKeyRequestResponse.kt), [RequestApiKeyError](src/main/kotlin/com/chemicalinsightsapi/errors/RequestApiKeyError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## PlatformUiConfig

> Source: [PlatformUiConfig](src/main/kotlin/com/chemicalinsightsapi/api/PlatformUiConfig.kt)

<details>
<summary><code>List&lt;GridColumnCreatedResponse&gt; createColumns(CreateColumnsRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Creates column definitions in ui.ui_grid_column for the given grid. Accepts a non-empty array of column definitions. All columns are validated before any are inserted (all-or-nothing). fieldName, displayOrder, and rowGroupIndex must be unique within the submitted array and across existing columns.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<GridColumnCreatedResponse> response = client.platformUiConfig().createColumns(
            CreateColumnsRequest.builder()
                    .gridKey("study-results")
                    .body(Arrays.asList(GridColumnConfigRequest.builder().build()))
                    .build());
    // TODO: Handle 'response' of type List<GridColumnCreatedResponse>
} catch (CreateColumnsException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<GridColumnCreatedResponse>, CreateColumnsError> result = client.platformUiConfig()
        .createColumnsAsResult(CreateColumnsRequest.builder()
                .gridKey("study-results")
                .body(Arrays.asList(GridColumnConfigRequest.builder().build()))
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<GridColumnCreatedResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreateColumnsError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreateColumnsRequest](src/main/kotlin/com/chemicalinsightsapi/requests/CreateColumnsRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[GridColumnCreatedResponse](src/main/kotlin/com/chemicalinsightsapi/models/GridColumnCreatedResponse.kt)&gt;</code>

**OnError**: <code>[CreateColumnsException](src/main/kotlin/com/chemicalinsightsapi/errors/CreateColumnsError.kt)</code> holding <code>[CreateColumnsError](src/main/kotlin/com/chemicalinsightsapi/errors/CreateColumnsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[GridColumnCreatedResponse](src/main/kotlin/com/chemicalinsightsapi/models/GridColumnCreatedResponse.kt)&gt;, [CreateColumnsError](src/main/kotlin/com/chemicalinsightsapi/errors/CreateColumnsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>GridConfigResponse createGrid(CreateGridRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Creates a new grid record in ui.ui_grid. Returns the created grid with an empty columns list.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    GridConfigResponse response = client.platformUiConfig().createGrid(
            CreateGridRequest.builder().body(GridConfigRequest.builder().build()).build());
    // TODO: Handle 'response' of type GridConfigResponse
} catch (CreateGridException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<GridConfigResponse, CreateGridError> result = client.platformUiConfig()
        .createGridAsResult(CreateGridRequest.builder()
                .body(GridConfigRequest.builder().build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<GridConfigResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreateGridError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreateGridRequest](src/main/kotlin/com/chemicalinsightsapi/requests/CreateGridRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapi/models/GridConfigResponse.kt)</code>

**OnError**: <code>[CreateGridException](src/main/kotlin/com/chemicalinsightsapi/errors/CreateGridError.kt)</code> holding <code>[CreateGridError](src/main/kotlin/com/chemicalinsightsapi/errors/CreateGridError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapi/models/GridConfigResponse.kt), [CreateGridError](src/main/kotlin/com/chemicalinsightsapi/errors/CreateGridError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;HelpContentResponse&gt; getAllHelpContent()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all help content records from ui.ui_help_content, ordered by lookup_key. The frontend loads this at startup and resolves tooltip or panel help by lookupKey. Returns an empty array when no records are configured.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<HelpContentResponse> response = client.platformUiConfig().getAllHelpContent();
    // TODO: Handle 'response' of type List<HelpContentResponse>
} catch (GetAllHelpContentException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HelpContentResponse>, GetAllHelpContentError> result = client.platformUiConfig()
        .getAllHelpContentAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<HelpContentResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetAllHelpContentError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[HelpContentResponse](src/main/kotlin/com/chemicalinsightsapi/models/HelpContentResponse.kt)&gt;</code>

**OnError**: <code>[GetAllHelpContentException](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllHelpContentError.kt)</code> holding <code>[GetAllHelpContentError](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllHelpContentError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HelpContentResponse](src/main/kotlin/com/chemicalinsightsapi/models/HelpContentResponse.kt)&gt;, [GetAllHelpContentError](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllHelpContentError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>List&lt;LinkSpecResponse&gt; getAllLinkSpecs()</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all active link specifications from ui.ui_link_spec, ordered by link_key. Only rows where is_active = true are returned. The frontend loads this at startup and resolves link behavior by linkKey. Returns an empty array when no active records are configured.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    List<LinkSpecResponse> response = client.platformUiConfig().getAllLinkSpecs();
    // TODO: Handle 'response' of type List<LinkSpecResponse>
} catch (GetAllLinkSpecsException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<LinkSpecResponse>, GetAllLinkSpecsError> result = client.platformUiConfig()
        .getAllLinkSpecsAsResult();
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<List<LinkSpecResponse>>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetAllLinkSpecsError>
}
```

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>List&lt;[LinkSpecResponse](src/main/kotlin/com/chemicalinsightsapi/models/LinkSpecResponse.kt)&gt;</code>

**OnError**: <code>[GetAllLinkSpecsException](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllLinkSpecsError.kt)</code> holding <code>[GetAllLinkSpecsError](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllLinkSpecsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[LinkSpecResponse](src/main/kotlin/com/chemicalinsightsapi/models/LinkSpecResponse.kt)&gt;, [GetAllLinkSpecsError](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllLinkSpecsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>GridConfigResponse getByGridKey(GetByGridKeyRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns the grid configuration including ordered active column definitions for the given unique grid key. Only active grids and active columns are returned. Columns are ordered by display order. When detailGridKey is set, the detail grid is loaded and included one level deep.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    GridConfigResponse response = client.platformUiConfig().getByGridKey(
            GetByGridKeyRequest.builder().gridKey("traditional-toxicity-results").build());
    // TODO: Handle 'response' of type GridConfigResponse
} catch (GetByGridKeyException e) {
    e.getError().problemDetail().ifPresent(error -> {
        // TODO: Handle 'error' of type ProblemDetail
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<GridConfigResponse, GetByGridKeyError> result = client.platformUiConfig()
        .getByGridKeyAsResult(GetByGridKeyRequest.builder()
                .gridKey("traditional-toxicity-results")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<GridConfigResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetByGridKeyError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetByGridKeyRequest](src/main/kotlin/com/chemicalinsightsapi/requests/GetByGridKeyRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapi/models/GridConfigResponse.kt)</code>

**OnError**: <code>[GetByGridKeyException](src/main/kotlin/com/chemicalinsightsapi/errors/GetByGridKeyError.kt)</code> holding <code>[GetByGridKeyError](src/main/kotlin/com/chemicalinsightsapi/errors/GetByGridKeyError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapi/models/GridConfigResponse.kt), [GetByGridKeyError](src/main/kotlin/com/chemicalinsightsapi/errors/GetByGridKeyError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>


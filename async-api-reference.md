# Async Reference

Every operation of `ChemicalInsightsApiAsyncClient`, the asynchronous client that `client.async()` returns, is listed below in two forms. Both return a `CompletableFuture` and send the request without blocking the calling thread. The method named after the operation completes with the response, and exceptionally on an error status. Its `…AsResult` sibling completes with `ApiResult<T, E>` instead, holding the status code, the headers and either the response or the error, and never completes exceptionally for an error status. The samples wait with `join()`, which throws `CompletionException` when the call failed; its cause is the exception the synchronous client throws for the same failure: the operation's own exception when the spec declares an error type for it, `RawErrorException` when it declares none, and otherwise `SdkConnectionException`, `SdkTimeoutException`, `ResponseDeserializationException` or `AuthException`. The synchronous client is covered in [api-reference.md](api-reference.md).

> Source: [ChemicalInsightsApiAsyncClient](src/main/kotlin/com/chemicalinsightsapi/ChemicalInsightsApiAsyncClient.kt)

## AsyncChemicalCollections

> Source: [AsyncChemicalCollections](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalCollections.kt)

<details>
<summary><code>CompletableFuture&lt;ChemicalCollectionFullResponse&gt; chemicalBatchSearchCollectionById(ChemicalBatchSearchCollectionByIdRequest request)</code></summary>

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
    ChemicalCollectionFullResponse response = client.async()
            .chemicalCollections()
            .chemicalBatchSearchCollectionById(ChemicalBatchSearchCollectionByIdRequest.builder()
                    .body(ChemicalCollectionByIdRequest.builder().build())
                    .build())
            .join();
    // TODO: Handle 'response' of type ChemicalCollectionFullResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalBatchSearchCollectionByIdException) {
        ChemicalBatchSearchCollectionByIdException cause =
                (ChemicalBatchSearchCollectionByIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionFullResponse, ChemicalBatchSearchCollectionByIdError> result =
        client.async()
                .chemicalCollections()
                .chemicalBatchSearchCollectionByIdAsResult(
                        ChemicalBatchSearchCollectionByIdRequest.builder()
                                .body(ChemicalCollectionByIdRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalBatchSearchCollectionByIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByIdError.kt)</code> holding <code>[ChemicalBatchSearchCollectionByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt), [ChemicalBatchSearchCollectionByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ChemicalCollectionFullResponse&gt; chemicalBatchSearchCollectionByName(ChemicalBatchSearchCollectionByNameRequest request)</code></summary>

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
    ChemicalCollectionFullResponse response = client.async()
            .chemicalCollections()
            .chemicalBatchSearchCollectionByName(
                    ChemicalBatchSearchCollectionByNameRequest.builder()
                            .body(ChemicalCollectionByNameRequest.builder().build())
                            .build())
            .join();
    // TODO: Handle 'response' of type ChemicalCollectionFullResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalBatchSearchCollectionByNameException) {
        ChemicalBatchSearchCollectionByNameException cause =
                (ChemicalBatchSearchCollectionByNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionFullResponse, ChemicalBatchSearchCollectionByNameError> result =
        client.async()
                .chemicalCollections()
                .chemicalBatchSearchCollectionByNameAsResult(
                        ChemicalBatchSearchCollectionByNameRequest.builder()
                                .body(ChemicalCollectionByNameRequest.builder().build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalBatchSearchCollectionByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByNameError.kt)</code> holding <code>[ChemicalBatchSearchCollectionByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt), [ChemicalBatchSearchCollectionByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionByNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;CollectionChemicalIntegrateResponse&gt;&gt; chemicalBatchSearchCollectionChemicalByCollectionGroups(ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest request)</code></summary>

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
    List<CollectionChemicalIntegrateResponse> response = client.async()
            .chemicalCollections()
            .chemicalBatchSearchCollectionChemicalByCollectionGroups(
                    ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest.builder()
                            .body(CollectionChemicalIntegrateRequest.builder()
                                    .collections(Arrays.asList(
                                            Arrays.asList(1L, 2L, 5L),
                                            Arrays.asList(6L, 7L, 2L),
                                            Arrays.asList(1L, 5L, 9L, 10L)))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type List<CollectionChemicalIntegrateResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalBatchSearchCollectionChemicalByCollectionGroupsException) {
        ChemicalBatchSearchCollectionChemicalByCollectionGroupsException cause =
                (ChemicalBatchSearchCollectionChemicalByCollectionGroupsException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CollectionChemicalIntegrateResponse>, ChemicalBatchSearchCollectionChemicalByCollectionGroupsError> result =
        client.async()
                .chemicalCollections()
                .chemicalBatchSearchCollectionChemicalByCollectionGroupsAsResult(
                        ChemicalBatchSearchCollectionChemicalByCollectionGroupsRequest.builder()
                                .body(CollectionChemicalIntegrateRequest.builder()
                                        .collections(Arrays.asList(
                                                Arrays.asList(1L, 2L, 5L),
                                                Arrays.asList(6L, 7L, 2L),
                                                Arrays.asList(1L, 5L, 9L, 10L)))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalBatchSearchCollectionChemicalByCollectionGroupsException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.kt)</code> holding <code>[ChemicalBatchSearchCollectionChemicalByCollectionGroupsError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[CollectionChemicalIntegrateResponse](src/main/kotlin/com/chemicalinsightsapi/models/CollectionChemicalIntegrateResponse.kt)&gt;, [ChemicalBatchSearchCollectionChemicalByCollectionGroupsError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchCollectionChemicalByCollectionGroupsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ChemicalCollectionFullResponse&gt; chemicalGetCollectionById(ChemicalGetCollectionByIdRequest request)</code></summary>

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
    ChemicalCollectionFullResponse response = client.async()
            .chemicalCollections()
            .chemicalGetCollectionById(ChemicalGetCollectionByIdRequest.builder().id(101L).build())
            .join();
    // TODO: Handle 'response' of type ChemicalCollectionFullResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalGetCollectionByIdException) {
        ChemicalGetCollectionByIdException cause =
                (ChemicalGetCollectionByIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionFullResponse, ChemicalGetCollectionByIdError> result = client.async()
        .chemicalCollections()
        .chemicalGetCollectionByIdAsResult(ChemicalGetCollectionByIdRequest.builder()
                .id(101L)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalGetCollectionByIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetCollectionByIdError.kt)</code> holding <code>[ChemicalGetCollectionByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetCollectionByIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt), [ChemicalGetCollectionByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetCollectionByIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ChemicalCollectionsResponse&gt; chemicalListCollection(ChemicalListCollectionRequest request)</code></summary>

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
    ChemicalCollectionsResponse response = client.async()
            .chemicalCollections()
            .chemicalListCollection(ChemicalListCollectionRequest.builder()
                    .projection(CollectionCatalogProjection.FULL)
                    .build())
            .join();
    // TODO: Handle 'response' of type ChemicalCollectionsResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalListCollectionException) {
        ChemicalListCollectionException cause = (ChemicalListCollectionException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionsResponse, ChemicalListCollectionError> result = client.async()
        .chemicalCollections()
        .chemicalListCollectionAsResult(ChemicalListCollectionRequest.builder()
                .projection(CollectionCatalogProjection.FULL)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalListCollectionException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionError.kt)</code> holding <code>[ChemicalListCollectionError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionsResponse](src/main/kotlin/com/chemicalinsightsapi/models/anyof/ChemicalCollectionsResponse.kt), [ChemicalListCollectionError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CollectionChemicalListResponse&gt; chemicalListCollectionChemical(ChemicalListCollectionChemicalRequest request)</code></summary>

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
    CollectionChemicalListResponse response = client.async()
            .chemicalCollections()
            .chemicalListCollectionChemical(ChemicalListCollectionChemicalRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type CollectionChemicalListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalListCollectionChemicalException) {
        ChemicalListCollectionChemicalException cause =
                (ChemicalListCollectionChemicalException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CollectionChemicalListResponse, ChemicalListCollectionChemicalError> result =
        client.async()
                .chemicalCollections()
                .chemicalListCollectionChemicalAsResult(
                        ChemicalListCollectionChemicalRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalListCollectionChemicalException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionChemicalError.kt)</code> holding <code>[ChemicalListCollectionChemicalError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionChemicalError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CollectionChemicalListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CollectionChemicalListResponse.kt), [ChemicalListCollectionChemicalError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListCollectionChemicalError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ChemicalCollectionFullResponse&gt; chemicalSearchCollectionByName(ChemicalSearchCollectionByNameRequest request)</code></summary>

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
    ChemicalCollectionFullResponse response = client.async()
            .chemicalCollections()
            .chemicalSearchCollectionByName(ChemicalSearchCollectionByNameRequest.builder()
                    .name("Priority Pollutants")
                    .build())
            .join();
    // TODO: Handle 'response' of type ChemicalCollectionFullResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalSearchCollectionByNameException) {
        ChemicalSearchCollectionByNameException cause =
                (ChemicalSearchCollectionByNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalCollectionFullResponse, ChemicalSearchCollectionByNameError> result =
        client.async()
                .chemicalCollections()
                .chemicalSearchCollectionByNameAsResult(
                        ChemicalSearchCollectionByNameRequest.builder()
                                .name("Priority Pollutants")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalSearchCollectionByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionByNameError.kt)</code> holding <code>[ChemicalSearchCollectionByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionByNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalCollectionFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalCollectionFullResponse.kt), [ChemicalSearchCollectionByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionByNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;CollectionChemicalByCichemResponse&gt;&gt; chemicalSearchCollectionChemicalByCichemId(ChemicalSearchCollectionChemicalByCichemIdRequest request)</code></summary>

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
    List<CollectionChemicalByCichemResponse> response = client.async()
            .chemicalCollections()
            .chemicalSearchCollectionChemicalByCichemId(
                    ChemicalSearchCollectionChemicalByCichemIdRequest.builder()
                            .cichemId("DTXCID7021")
                            .projection(CollectionChemicalByCichemProjection.CHEMICALDETAILS)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<CollectionChemicalByCichemResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalSearchCollectionChemicalByCichemIdException) {
        ChemicalSearchCollectionChemicalByCichemIdException cause =
                (ChemicalSearchCollectionChemicalByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CollectionChemicalByCichemResponse>, ChemicalSearchCollectionChemicalByCichemIdError> result =
        client.async()
                .chemicalCollections()
                .chemicalSearchCollectionChemicalByCichemIdAsResult(
                        ChemicalSearchCollectionChemicalByCichemIdRequest.builder()
                                .cichemId("DTXCID7021")
                                .projection(CollectionChemicalByCichemProjection.CHEMICALDETAILS)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalSearchCollectionChemicalByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCichemIdError.kt)</code> holding <code>[ChemicalSearchCollectionChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[CollectionChemicalByCichemResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/CollectionChemicalByCichemResponse.kt)&gt;, [ChemicalSearchCollectionChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;CollectionChemicalByCollectionResponse&gt;&gt; chemicalSearchCollectionChemicalByCollectionId(ChemicalSearchCollectionChemicalByCollectionIdRequest request)</code></summary>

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
    List<CollectionChemicalByCollectionResponse> response = client.async()
            .chemicalCollections()
            .chemicalSearchCollectionChemicalByCollectionId(
                    ChemicalSearchCollectionChemicalByCollectionIdRequest.builder()
                            .collectionId(1L)
                            .projection(CollectionChemicalByCollectionProjection.FULL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<CollectionChemicalByCollectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalSearchCollectionChemicalByCollectionIdException) {
        ChemicalSearchCollectionChemicalByCollectionIdException cause =
                (ChemicalSearchCollectionChemicalByCollectionIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CollectionChemicalByCollectionResponse>, ChemicalSearchCollectionChemicalByCollectionIdError> result =
        client.async()
                .chemicalCollections()
                .chemicalSearchCollectionChemicalByCollectionIdAsResult(
                        ChemicalSearchCollectionChemicalByCollectionIdRequest.builder()
                                .collectionId(1L)
                                .projection(CollectionChemicalByCollectionProjection.FULL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalSearchCollectionChemicalByCollectionIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCollectionIdError.kt)</code> holding <code>[ChemicalSearchCollectionChemicalByCollectionIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCollectionIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[CollectionChemicalByCollectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/CollectionChemicalByCollectionResponse.kt)&gt;, [ChemicalSearchCollectionChemicalByCollectionIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchCollectionChemicalByCollectionIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncChemicalDetails

> Source: [AsyncChemicalDetails](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalDetails.kt)

<details>
<summary><code>CompletableFuture&lt;ChemicalDetailLookupResponse&gt; chemicalBatchSearchDetailByCichemId(ChemicalBatchSearchDetailByCichemIdRequest request)</code></summary>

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
    ChemicalDetailLookupResponse response = client.async()
            .chemicalDetails()
            .chemicalBatchSearchDetailByCichemId(
                    ChemicalBatchSearchDetailByCichemIdRequest.builder()
                            .body(ChemicalDetailByCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type ChemicalDetailLookupResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalBatchSearchDetailByCichemIdException) {
        ChemicalBatchSearchDetailByCichemIdException cause =
                (ChemicalBatchSearchDetailByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalDetailLookupResponse, ChemicalBatchSearchDetailByCichemIdError> result =
        client.async()
                .chemicalDetails()
                .chemicalBatchSearchDetailByCichemIdAsResult(
                        ChemicalBatchSearchDetailByCichemIdRequest.builder()
                                .body(ChemicalDetailByCichemIdBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalBatchSearchDetailByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchDetailByCichemIdError.kt)</code> holding <code>[ChemicalBatchSearchDetailByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchDetailByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalDetailLookupResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailLookupResponse.kt), [ChemicalBatchSearchDetailByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchDetailByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ChemicalDetailListResponse&gt; chemicalListDetail(ChemicalListDetailRequest request)</code></summary>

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
    ChemicalDetailListResponse response = client.async()
            .chemicalDetails()
            .chemicalListDetail(ChemicalListDetailRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type ChemicalDetailListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalListDetailException) {
        ChemicalListDetailException cause = (ChemicalListDetailException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalDetailListResponse, ChemicalListDetailError> result = client.async()
        .chemicalDetails()
        .chemicalListDetailAsResult(ChemicalListDetailRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalListDetailException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListDetailError.kt)</code> holding <code>[ChemicalListDetailError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListDetailError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalDetailListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailListResponse.kt), [ChemicalListDetailError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListDetailError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ChemicalDetailLookupResponse&gt; chemicalSearchDetailByCichemId(ChemicalSearchDetailByCichemIdRequest request)</code></summary>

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
    ChemicalDetailLookupResponse response = client.async()
            .chemicalDetails()
            .chemicalSearchDetailByCichemId(ChemicalSearchDetailByCichemIdRequest.builder()
                    .cichemId("CICHEM000201822")
                    .build())
            .join();
    // TODO: Handle 'response' of type ChemicalDetailLookupResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalSearchDetailByCichemIdException) {
        ChemicalSearchDetailByCichemIdException cause =
                (ChemicalSearchDetailByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalDetailLookupResponse, ChemicalSearchDetailByCichemIdError> result = client.async()
        .chemicalDetails()
        .chemicalSearchDetailByCichemIdAsResult(ChemicalSearchDetailByCichemIdRequest.builder()
                .cichemId("CICHEM000201822")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalSearchDetailByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchDetailByCichemIdError.kt)</code> holding <code>[ChemicalSearchDetailByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchDetailByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalDetailLookupResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalDetailLookupResponse.kt), [ChemicalSearchDetailByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchDetailByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncChemicalIdentifiers

> Source: [AsyncChemicalIdentifiers](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalIdentifiers.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;ChemicalIdentifierResponse&gt;&gt; chemicalSearchIdentifierByCichemId(ChemicalSearchIdentifierByCichemIdRequest request)</code></summary>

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
    List<ChemicalIdentifierResponse> response = client.async()
            .chemicalIdentifiers()
            .chemicalSearchIdentifierByCichemId(ChemicalSearchIdentifierByCichemIdRequest.builder()
                    .cichemId("CICHEM-001")
                    .projection(ChemicalIdentifierProjection.FULL)
                    .build())
            .join();
    // TODO: Handle 'response' of type List<ChemicalIdentifierResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalSearchIdentifierByCichemIdException) {
        ChemicalSearchIdentifierByCichemIdException cause =
                (ChemicalSearchIdentifierByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ChemicalIdentifierResponse>, ChemicalSearchIdentifierByCichemIdError> result =
        client.async()
                .chemicalIdentifiers()
                .chemicalSearchIdentifierByCichemIdAsResult(
                        ChemicalSearchIdentifierByCichemIdRequest.builder()
                                .cichemId("CICHEM-001")
                                .projection(ChemicalIdentifierProjection.FULL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalSearchIdentifierByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchIdentifierByCichemIdError.kt)</code> holding <code>[ChemicalSearchIdentifierByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchIdentifierByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ChemicalIdentifierResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ChemicalIdentifierResponse.kt)&gt;, [ChemicalSearchIdentifierByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchIdentifierByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncChemicalImage

> Source: [AsyncChemicalImage](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalImage.kt)

<details>
<summary><code>CompletableFuture&lt;BinaryContent&gt; chemicalGetImageByCichemId(ChemicalGetImageByCichemIdRequest request)</code></summary>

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
try (BinaryContent response = client.async()
        .chemicalImage()
        .chemicalGetImageByCichemId(ChemicalGetImageByCichemIdRequest.builder()
                .cichemId("CICHEM000201822")
                .type(ImageType.PNG)
                .build())
        .join()) {
    // TODO: Handle 'response' of type BinaryContent
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalGetImageByCichemIdException) {
        ChemicalGetImageByCichemIdException cause =
                (ChemicalGetImageByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BinaryContent, ChemicalGetImageByCichemIdError> result = client.async()
        .chemicalImage()
        .chemicalGetImageByCichemIdAsResult(ChemicalGetImageByCichemIdRequest.builder()
                .cichemId("CICHEM000201822")
                .type(ImageType.PNG)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalGetImageByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetImageByCichemIdError.kt)</code> holding <code>[ChemicalGetImageByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetImageByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BinaryContent](src/main/kotlin/com/chemicalinsightsapi/core/models/BinaryContent.kt), [ChemicalGetImageByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalGetImageByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncChemicalProperties

> Source: [AsyncChemicalProperties](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalProperties.kt)

<details>
<summary><code>CompletableFuture&lt;ChemicalPropertyListResponse&gt; chemicalListProperty(ChemicalListPropertyRequest request)</code></summary>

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
    ChemicalPropertyListResponse response = client.async()
            .chemicalProperties()
            .chemicalListProperty(ChemicalListPropertyRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type ChemicalPropertyListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalListPropertyException) {
        ChemicalListPropertyException cause = (ChemicalListPropertyException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalPropertyListResponse, ChemicalListPropertyError> result = client.async()
        .chemicalProperties()
        .chemicalListPropertyAsResult(ChemicalListPropertyRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalListPropertyException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListPropertyError.kt)</code> holding <code>[ChemicalListPropertyError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListPropertyError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalPropertyListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalPropertyListResponse.kt), [ChemicalListPropertyError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListPropertyError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;ChemicalPropertyProjectionResponse&gt;&gt; chemicalSearchPropertyByCichemId(ChemicalSearchPropertyByCichemIdRequest request)</code></summary>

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
    List<ChemicalPropertyProjectionResponse> response = client.async()
            .chemicalProperties()
            .chemicalSearchPropertyByCichemId(ChemicalSearchPropertyByCichemIdRequest.builder()
                    .cichemId("CICHEM000201822")
                    .projection(ChemicalPropertiesProjection.CIPHER_CHEM_PROPS)
                    .build())
            .join();
    // TODO: Handle 'response' of type List<ChemicalPropertyProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalSearchPropertyByCichemIdException) {
        ChemicalSearchPropertyByCichemIdException cause =
                (ChemicalSearchPropertyByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ChemicalPropertyProjectionResponse>, ChemicalSearchPropertyByCichemIdError> result =
        client.async()
                .chemicalProperties()
                .chemicalSearchPropertyByCichemIdAsResult(
                        ChemicalSearchPropertyByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .projection(ChemicalPropertiesProjection.CIPHER_CHEM_PROPS)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalSearchPropertyByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchPropertyByCichemIdError.kt)</code> holding <code>[ChemicalSearchPropertyByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchPropertyByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ChemicalPropertyProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ChemicalPropertyProjectionResponse.kt)&gt;, [ChemicalSearchPropertyByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchPropertyByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncChemicalReferenceData

> Source: [AsyncChemicalReferenceData](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalReferenceData.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;IdentifierTypeResponse&gt;&gt; chemicalListIdentifierType()</code></summary>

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
    List<IdentifierTypeResponse> response = client.async()
            .chemicalReferenceData()
            .chemicalListIdentifierType()
            .join();
    // TODO: Handle 'response' of type List<IdentifierTypeResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalListIdentifierTypeException) {
        ChemicalListIdentifierTypeException cause =
                (ChemicalListIdentifierTypeException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IdentifierTypeResponse>, ChemicalListIdentifierTypeError> result = client.async()
        .chemicalReferenceData()
        .chemicalListIdentifierTypeAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalListIdentifierTypeException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListIdentifierTypeError.kt)</code> holding <code>[ChemicalListIdentifierTypeError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListIdentifierTypeError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IdentifierTypeResponse](src/main/kotlin/com/chemicalinsightsapi/models/IdentifierTypeResponse.kt)&gt;, [ChemicalListIdentifierTypeError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListIdentifierTypeError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;QcLevelResponse&gt;&gt; chemicalListQcLevel()</code></summary>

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
    List<QcLevelResponse> response = client.async()
            .chemicalReferenceData()
            .chemicalListQcLevel()
            .join();
    // TODO: Handle 'response' of type List<QcLevelResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalListQcLevelException) {
        ChemicalListQcLevelException cause = (ChemicalListQcLevelException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<QcLevelResponse>, ChemicalListQcLevelError> result = client.async()
        .chemicalReferenceData()
        .chemicalListQcLevelAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalListQcLevelException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListQcLevelError.kt)</code> holding <code>[ChemicalListQcLevelError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListQcLevelError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[QcLevelResponse](src/main/kotlin/com/chemicalinsightsapi/models/QcLevelResponse.kt)&gt;, [ChemicalListQcLevelError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalListQcLevelError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncChemicalSearch

> Source: [AsyncChemicalSearch](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncChemicalSearch.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;ChemicalBatchSearchResponse&gt;&gt; chemicalBatchSearchChemicalByEqual(ChemicalBatchSearchChemicalByEqualRequest request)</code></summary>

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
    List<ChemicalBatchSearchResponse> response = client.async()
            .chemicalSearch()
            .chemicalBatchSearchChemicalByEqual(ChemicalBatchSearchChemicalByEqualRequest.builder()
                    .body("water\noxidane\n50000\nno-such-chemical")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<ChemicalBatchSearchResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalBatchSearchChemicalByEqualException) {
        ChemicalBatchSearchChemicalByEqualException cause =
                (ChemicalBatchSearchChemicalByEqualException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ChemicalBatchSearchResponse>, ChemicalBatchSearchChemicalByEqualError> result =
        client.async()
                .chemicalSearch()
                .chemicalBatchSearchChemicalByEqualAsResult(
                        ChemicalBatchSearchChemicalByEqualRequest.builder()
                                .body("water\noxidane\n50000\nno-such-chemical")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalBatchSearchChemicalByEqualException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchChemicalByEqualError.kt)</code> holding <code>[ChemicalBatchSearchChemicalByEqualError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchChemicalByEqualError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ChemicalBatchSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalBatchSearchResponse.kt)&gt;, [ChemicalBatchSearchChemicalByEqualError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalBatchSearchChemicalByEqualError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ChemicalSearchStandardSearchResponse&gt; chemicalSearchChemicalByContain(ChemicalSearchChemicalByContainRequest request)</code></summary>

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
    ChemicalSearchStandardSearchResponse response = client.async()
            .chemicalSearch()
            .chemicalSearchChemicalByContain(ChemicalSearchChemicalByContainRequest.builder()
                    .word("chloride")
                    .build())
            .join();
    // TODO: Handle 'response' of type ChemicalSearchStandardSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalSearchChemicalByContainException) {
        ChemicalSearchChemicalByContainException cause =
                (ChemicalSearchChemicalByContainException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByContainError> result =
        client.async()
                .chemicalSearch()
                .chemicalSearchChemicalByContainAsResult(
                        ChemicalSearchChemicalByContainRequest.builder().word("chloride").build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalSearchChemicalByContainException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByContainError.kt)</code> holding <code>[ChemicalSearchChemicalByContainError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByContainError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalSearchStandardSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt), [ChemicalSearchChemicalByContainError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByContainError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ChemicalSearchStandardSearchResponse&gt; chemicalSearchChemicalByEqual(ChemicalSearchChemicalByEqualRequest request)</code></summary>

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
    ChemicalSearchStandardSearchResponse response = client.async()
            .chemicalSearch()
            .chemicalSearchChemicalByEqual(ChemicalSearchChemicalByEqualRequest.builder()
                    .word("50-00-0")
                    .build())
            .join();
    // TODO: Handle 'response' of type ChemicalSearchStandardSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalSearchChemicalByEqualException) {
        ChemicalSearchChemicalByEqualException cause =
                (ChemicalSearchChemicalByEqualException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByEqualError> result =
        client.async()
                .chemicalSearch()
                .chemicalSearchChemicalByEqualAsResult(
                        ChemicalSearchChemicalByEqualRequest.builder().word("50-00-0").build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalSearchChemicalByEqualException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByEqualError.kt)</code> holding <code>[ChemicalSearchChemicalByEqualError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByEqualError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalSearchStandardSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt), [ChemicalSearchChemicalByEqualError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByEqualError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ChemicalSearchStandardSearchResponse&gt; chemicalSearchChemicalByStartWith(ChemicalSearchChemicalByStartWithRequest request)</code></summary>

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
    ChemicalSearchStandardSearchResponse response = client.async()
            .chemicalSearch()
            .chemicalSearchChemicalByStartWith(ChemicalSearchChemicalByStartWithRequest.builder()
                    .word("water")
                    .top(100)
                    .build())
            .join();
    // TODO: Handle 'response' of type ChemicalSearchStandardSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ChemicalSearchChemicalByStartWithException) {
        ChemicalSearchChemicalByStartWithException cause =
                (ChemicalSearchChemicalByStartWithException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ChemicalSearchStandardSearchResponse, ChemicalSearchChemicalByStartWithError> result =
        client.async()
                .chemicalSearch()
                .chemicalSearchChemicalByStartWithAsResult(
                        ChemicalSearchChemicalByStartWithRequest.builder()
                                .word("water")
                                .top(100)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ChemicalSearchChemicalByStartWithException](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByStartWithError.kt)</code> holding <code>[ChemicalSearchChemicalByStartWithError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByStartWithError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ChemicalSearchStandardSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ChemicalSearchStandardSearchResponse.kt), [ChemicalSearchChemicalByStartWithError](src/main/kotlin/com/chemicalinsightsapi/errors/ChemicalSearchChemicalByStartWithError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureCdrConsumer

> Source: [AsyncExposureCdrConsumer](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureCdrConsumer.kt)

<details>
<summary><code>CompletableFuture&lt;CdrConsumerDataFullSearchResponse&gt; exposureBatchSearchCdrConsumerDataByCichemId(ExposureBatchSearchCdrConsumerDataByCichemIdRequest request)</code></summary>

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
    CdrConsumerDataFullSearchResponse response = client.async()
            .exposureCdrConsumer()
            .exposureBatchSearchCdrConsumerDataByCichemId(
                    ExposureBatchSearchCdrConsumerDataByCichemIdRequest.builder()
                            .body(CdrConsumerDataBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrConsumerDataFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchCdrConsumerDataByCichemIdException) {
        ExposureBatchSearchCdrConsumerDataByCichemIdException cause =
                (ExposureBatchSearchCdrConsumerDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataFullSearchResponse, ExposureBatchSearchCdrConsumerDataByCichemIdError> result =
        client.async()
                .exposureCdrConsumer()
                .exposureBatchSearchCdrConsumerDataByCichemIdAsResult(
                        ExposureBatchSearchCdrConsumerDataByCichemIdRequest.builder()
                                .body(CdrConsumerDataBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchCdrConsumerDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerDataByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataFullSearchResponse.kt), [ExposureBatchSearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrConsumerSummaryFullSearchResponse&gt; exposureBatchSearchCdrConsumerSummaryByCichemId(ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest request)</code></summary>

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
    CdrConsumerSummaryFullSearchResponse response = client.async()
            .exposureCdrConsumer()
            .exposureBatchSearchCdrConsumerSummaryByCichemId(
                    ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest.builder()
                            .body(CdrConsumerSummaryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrConsumerSummaryFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchCdrConsumerSummaryByCichemIdException) {
        ExposureBatchSearchCdrConsumerSummaryByCichemIdException cause =
                (ExposureBatchSearchCdrConsumerSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerSummaryFullSearchResponse, ExposureBatchSearchCdrConsumerSummaryByCichemIdError> result =
        client.async()
                .exposureCdrConsumer()
                .exposureBatchSearchCdrConsumerSummaryByCichemIdAsResult(
                        ExposureBatchSearchCdrConsumerSummaryByCichemIdRequest.builder()
                                .body(CdrConsumerSummaryBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchCdrConsumerSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerSummaryByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerSummaryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryFullSearchResponse.kt), [ExposureBatchSearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrConsumerSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrConsumerDataListResponse&gt; exposureListCdrConsumerData(ExposureListCdrConsumerDataRequest request)</code></summary>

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
    CdrConsumerDataListResponse response = client.async()
            .exposureCdrConsumer()
            .exposureListCdrConsumerData(ExposureListCdrConsumerDataRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type CdrConsumerDataListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListCdrConsumerDataException) {
        ExposureListCdrConsumerDataException cause =
                (ExposureListCdrConsumerDataException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataListResponse, ExposureListCdrConsumerDataError> result = client.async()
        .exposureCdrConsumer()
        .exposureListCdrConsumerDataAsResult(ExposureListCdrConsumerDataRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListCdrConsumerDataException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerDataError.kt)</code> holding <code>[ExposureListCdrConsumerDataError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerDataError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataListResponse.kt), [ExposureListCdrConsumerDataError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerDataError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrConsumerSummaryListResponse&gt; exposureListCdrConsumerSummary(ExposureListCdrConsumerSummaryRequest request)</code></summary>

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
    CdrConsumerSummaryListResponse response = client.async()
            .exposureCdrConsumer()
            .exposureListCdrConsumerSummary(ExposureListCdrConsumerSummaryRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type CdrConsumerSummaryListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListCdrConsumerSummaryException) {
        ExposureListCdrConsumerSummaryException cause =
                (ExposureListCdrConsumerSummaryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerSummaryListResponse, ExposureListCdrConsumerSummaryError> result =
        client.async()
                .exposureCdrConsumer()
                .exposureListCdrConsumerSummaryAsResult(
                        ExposureListCdrConsumerSummaryRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListCdrConsumerSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerSummaryError.kt)</code> holding <code>[ExposureListCdrConsumerSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerSummaryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryListResponse.kt), [ExposureListCdrConsumerSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrConsumerSummaryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrConsumerDataResponse&gt; exposureSearchCdrConsumerDataByCichemId(ExposureSearchCdrConsumerDataByCichemIdRequest request)</code></summary>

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
    CdrConsumerDataResponse response = client.async()
            .exposureCdrConsumer()
            .exposureSearchCdrConsumerDataByCichemId(
                    ExposureSearchCdrConsumerDataByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrConsumerDataResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchCdrConsumerDataByCichemIdException) {
        ExposureSearchCdrConsumerDataByCichemIdException cause =
                (ExposureSearchCdrConsumerDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerDataResponse, ExposureSearchCdrConsumerDataByCichemIdError> result =
        client.async()
                .exposureCdrConsumer()
                .exposureSearchCdrConsumerDataByCichemIdAsResult(
                        ExposureSearchCdrConsumerDataByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchCdrConsumerDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerDataByCichemIdError.kt)</code> holding <code>[ExposureSearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerDataResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerDataResponse.kt), [ExposureSearchCdrConsumerDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrConsumerSummaryResponse&gt; exposureSearchCdrConsumerSummaryByCichemId(ExposureSearchCdrConsumerSummaryByCichemIdRequest request)</code></summary>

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
    CdrConsumerSummaryResponse response = client.async()
            .exposureCdrConsumer()
            .exposureSearchCdrConsumerSummaryByCichemId(
                    ExposureSearchCdrConsumerSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrConsumerSummaryResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchCdrConsumerSummaryByCichemIdException) {
        ExposureSearchCdrConsumerSummaryByCichemIdException cause =
                (ExposureSearchCdrConsumerSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrConsumerSummaryResponse, ExposureSearchCdrConsumerSummaryByCichemIdError> result =
        client.async()
                .exposureCdrConsumer()
                .exposureSearchCdrConsumerSummaryByCichemIdAsResult(
                        ExposureSearchCdrConsumerSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchCdrConsumerSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrConsumerSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrConsumerSummaryResponse.kt), [ExposureSearchCdrConsumerSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrConsumerSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureCdrIndustrial

> Source: [AsyncExposureCdrIndustrial](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureCdrIndustrial.kt)

<details>
<summary><code>CompletableFuture&lt;CdrIndustrialDataFullSearchResponse&gt; exposureBatchSearchCdrIndustrialDataByCichemId(ExposureBatchSearchCdrIndustrialDataByCichemIdRequest request)</code></summary>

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
    CdrIndustrialDataFullSearchResponse response = client.async()
            .exposureCdrIndustrial()
            .exposureBatchSearchCdrIndustrialDataByCichemId(
                    ExposureBatchSearchCdrIndustrialDataByCichemIdRequest.builder()
                            .body(CdrIndustrialDataBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrIndustrialDataFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchCdrIndustrialDataByCichemIdException) {
        ExposureBatchSearchCdrIndustrialDataByCichemIdException cause =
                (ExposureBatchSearchCdrIndustrialDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataFullSearchResponse, ExposureBatchSearchCdrIndustrialDataByCichemIdError> result =
        client.async()
                .exposureCdrIndustrial()
                .exposureBatchSearchCdrIndustrialDataByCichemIdAsResult(
                        ExposureBatchSearchCdrIndustrialDataByCichemIdRequest.builder()
                                .body(CdrIndustrialDataBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchCdrIndustrialDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialDataByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataFullSearchResponse.kt), [ExposureBatchSearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrIndustrialSummaryFullSearchResponse&gt; exposureBatchSearchCdrIndustrialSummaryByCichemId(ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest request)</code></summary>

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
    CdrIndustrialSummaryFullSearchResponse response = client.async()
            .exposureCdrIndustrial()
            .exposureBatchSearchCdrIndustrialSummaryByCichemId(
                    ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest.builder()
                            .body(CdrIndustrialSummaryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrIndustrialSummaryFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchCdrIndustrialSummaryByCichemIdException) {
        ExposureBatchSearchCdrIndustrialSummaryByCichemIdException cause =
                (ExposureBatchSearchCdrIndustrialSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialSummaryFullSearchResponse, ExposureBatchSearchCdrIndustrialSummaryByCichemIdError> result =
        client.async()
                .exposureCdrIndustrial()
                .exposureBatchSearchCdrIndustrialSummaryByCichemIdAsResult(
                        ExposureBatchSearchCdrIndustrialSummaryByCichemIdRequest.builder()
                                .body(CdrIndustrialSummaryBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchCdrIndustrialSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialSummaryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryFullSearchResponse.kt), [ExposureBatchSearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCdrIndustrialSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrIndustrialDataListResponse&gt; exposureListCdrIndustrialData(ExposureListCdrIndustrialDataRequest request)</code></summary>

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
    CdrIndustrialDataListResponse response = client.async()
            .exposureCdrIndustrial()
            .exposureListCdrIndustrialData(ExposureListCdrIndustrialDataRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type CdrIndustrialDataListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListCdrIndustrialDataException) {
        ExposureListCdrIndustrialDataException cause =
                (ExposureListCdrIndustrialDataException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataListResponse, ExposureListCdrIndustrialDataError> result = client.async()
        .exposureCdrIndustrial()
        .exposureListCdrIndustrialDataAsResult(ExposureListCdrIndustrialDataRequest.builder()
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListCdrIndustrialDataException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialDataError.kt)</code> holding <code>[ExposureListCdrIndustrialDataError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialDataError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataListResponse.kt), [ExposureListCdrIndustrialDataError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialDataError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrIndustrialSummaryListResponse&gt; exposureListCdrIndustrialSummary(ExposureListCdrIndustrialSummaryRequest request)</code></summary>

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
    CdrIndustrialSummaryListResponse response = client.async()
            .exposureCdrIndustrial()
            .exposureListCdrIndustrialSummary(ExposureListCdrIndustrialSummaryRequest.builder()
                    .build())
            .join();
    // TODO: Handle 'response' of type CdrIndustrialSummaryListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListCdrIndustrialSummaryException) {
        ExposureListCdrIndustrialSummaryException cause =
                (ExposureListCdrIndustrialSummaryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialSummaryListResponse, ExposureListCdrIndustrialSummaryError> result =
        client.async()
                .exposureCdrIndustrial()
                .exposureListCdrIndustrialSummaryAsResult(
                        ExposureListCdrIndustrialSummaryRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListCdrIndustrialSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialSummaryError.kt)</code> holding <code>[ExposureListCdrIndustrialSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialSummaryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryListResponse.kt), [ExposureListCdrIndustrialSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCdrIndustrialSummaryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrIndustrialDataResponse&gt; exposureSearchCdrIndustrialDataByCichemId(ExposureSearchCdrIndustrialDataByCichemIdRequest request)</code></summary>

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
    CdrIndustrialDataResponse response = client.async()
            .exposureCdrIndustrial()
            .exposureSearchCdrIndustrialDataByCichemId(
                    ExposureSearchCdrIndustrialDataByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrIndustrialDataResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchCdrIndustrialDataByCichemIdException) {
        ExposureSearchCdrIndustrialDataByCichemIdException cause =
                (ExposureSearchCdrIndustrialDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialDataResponse, ExposureSearchCdrIndustrialDataByCichemIdError> result =
        client.async()
                .exposureCdrIndustrial()
                .exposureSearchCdrIndustrialDataByCichemIdAsResult(
                        ExposureSearchCdrIndustrialDataByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchCdrIndustrialDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialDataByCichemIdError.kt)</code> holding <code>[ExposureSearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialDataResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialDataResponse.kt), [ExposureSearchCdrIndustrialDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CdrIndustrialSummaryResponse&gt; exposureSearchCdrIndustrialSummaryByCichemId(ExposureSearchCdrIndustrialSummaryByCichemIdRequest request)</code></summary>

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
    CdrIndustrialSummaryResponse response = client.async()
            .exposureCdrIndustrial()
            .exposureSearchCdrIndustrialSummaryByCichemId(
                    ExposureSearchCdrIndustrialSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type CdrIndustrialSummaryResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchCdrIndustrialSummaryByCichemIdException) {
        ExposureSearchCdrIndustrialSummaryByCichemIdException cause =
                (ExposureSearchCdrIndustrialSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CdrIndustrialSummaryResponse, ExposureSearchCdrIndustrialSummaryByCichemIdError> result =
        client.async()
                .exposureCdrIndustrial()
                .exposureSearchCdrIndustrialSummaryByCichemIdAsResult(
                        ExposureSearchCdrIndustrialSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchCdrIndustrialSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CdrIndustrialSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/CdrIndustrialSummaryResponse.kt), [ExposureSearchCdrIndustrialSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCdrIndustrialSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureCache

> Source: [AsyncExposureCache](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureCache.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;CacheStatusResponse&gt;&gt; getExposureCacheStatuses()</code></summary>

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
    List<CacheStatusResponse> response = client.async()
            .exposureCache()
            .getExposureCacheStatuses()
            .join();
    // TODO: Handle 'response' of type List<CacheStatusResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetExposureCacheStatusesException) {
        GetExposureCacheStatusesException cause = (GetExposureCacheStatusesException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<CacheStatusResponse>, GetExposureCacheStatusesError> result = client.async()
        .exposureCache()
        .getExposureCacheStatusesAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetExposureCacheStatusesException](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCacheStatusesError.kt)</code> holding <code>[GetExposureCacheStatusesError](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCacheStatusesError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[CacheStatusResponse](src/main/kotlin/com/chemicalinsightsapi/models/CacheStatusResponse.kt)&gt;, [GetExposureCacheStatusesError](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCacheStatusesError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;ExposureCardResponse&gt;&gt; getExposureCardSnapshot()</code></summary>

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
    List<ExposureCardResponse> response = client.async()
            .exposureCache()
            .getExposureCardSnapshot()
            .join();
    // TODO: Handle 'response' of type List<ExposureCardResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetExposureCardSnapshotException) {
        GetExposureCardSnapshotException cause = (GetExposureCardSnapshotException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ExposureCardResponse>, GetExposureCardSnapshotError> result = client.async()
        .exposureCache()
        .getExposureCardSnapshotAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetExposureCardSnapshotException](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCardSnapshotError.kt)</code> holding <code>[GetExposureCardSnapshotError](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCardSnapshotError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ExposureCardResponse](src/main/kotlin/com/chemicalinsightsapi/models/ExposureCardResponse.kt)&gt;, [GetExposureCardSnapshotError](src/main/kotlin/com/chemicalinsightsapi/errors/GetExposureCardSnapshotError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureEmission

> Source: [AsyncExposureEmission](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureEmission.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;EmissionProjectionResponse&gt;&gt; exposureBatchSearchEmissionByCichemId(ExposureBatchSearchEmissionByCichemIdRequest request)</code></summary>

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
    List<EmissionProjectionResponse> response = client.async()
            .exposureEmission()
            .exposureBatchSearchEmissionByCichemId(
                    ExposureBatchSearchEmissionByCichemIdRequest.builder()
                            .body(EmissionCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(EmissionProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<EmissionProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchEmissionByCichemIdException) {
        ExposureBatchSearchEmissionByCichemIdException cause =
                (ExposureBatchSearchEmissionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<EmissionProjectionResponse>, ExposureBatchSearchEmissionByCichemIdError> result =
        client.async()
                .exposureEmission()
                .exposureBatchSearchEmissionByCichemIdAsResult(
                        ExposureBatchSearchEmissionByCichemIdRequest.builder()
                                .body(EmissionCichemIdBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(EmissionProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchEmissionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[EmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt)&gt;, [ExposureBatchSearchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchEmissionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;PredictedEmissionProjectionResponse&gt;&gt; exposureBatchSearchPredictedEmissionByCichemId(ExposureBatchSearchPredictedEmissionByCichemIdRequest request)</code></summary>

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
    List<PredictedEmissionProjectionResponse> response = client.async()
            .exposureEmission()
            .exposureBatchSearchPredictedEmissionByCichemId(
                    ExposureBatchSearchPredictedEmissionByCichemIdRequest.builder()
                            .body(EmissionCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(EmissionProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<PredictedEmissionProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchPredictedEmissionByCichemIdException) {
        ExposureBatchSearchPredictedEmissionByCichemIdException cause =
                (ExposureBatchSearchPredictedEmissionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<PredictedEmissionProjectionResponse>, ExposureBatchSearchPredictedEmissionByCichemIdError> result =
        client.async()
                .exposureEmission()
                .exposureBatchSearchPredictedEmissionByCichemIdAsResult(
                        ExposureBatchSearchPredictedEmissionByCichemIdRequest.builder()
                                .body(EmissionCichemIdBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(EmissionProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchPredictedEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedEmissionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[PredictedEmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/PredictedEmissionProjectionResponse.kt)&gt;, [ExposureBatchSearchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedEmissionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;ProductionUseProjectionResponse&gt;&gt; exposureBatchSearchProductionUseByCichemId(ExposureBatchSearchProductionUseByCichemIdRequest request)</code></summary>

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
    List<ProductionUseProjectionResponse> response = client.async()
            .exposureEmission()
            .exposureBatchSearchProductionUseByCichemId(
                    ExposureBatchSearchProductionUseByCichemIdRequest.builder()
                            .body(EmissionCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(ProductionUseProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<ProductionUseProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchProductionUseByCichemIdException) {
        ExposureBatchSearchProductionUseByCichemIdException cause =
                (ExposureBatchSearchProductionUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ProductionUseProjectionResponse>, ExposureBatchSearchProductionUseByCichemIdError> result =
        client.async()
                .exposureEmission()
                .exposureBatchSearchProductionUseByCichemIdAsResult(
                        ExposureBatchSearchProductionUseByCichemIdRequest.builder()
                                .body(EmissionCichemIdBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(ProductionUseProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchProductionUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductionUseByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductionUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ProductionUseProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ProductionUseProjectionResponse.kt)&gt;, [ExposureBatchSearchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductionUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;EmissionListResponse&gt; exposureListEmission(ExposureListEmissionRequest request)</code></summary>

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
    EmissionListResponse response = client.async()
            .exposureEmission()
            .exposureListEmission(ExposureListEmissionRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type EmissionListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListEmissionException) {
        ExposureListEmissionException cause = (ExposureListEmissionException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<EmissionListResponse, ExposureListEmissionError> result = client.async()
        .exposureEmission()
        .exposureListEmissionAsResult(ExposureListEmissionRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListEmissionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListEmissionError.kt)</code> holding <code>[ExposureListEmissionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListEmissionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[EmissionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/EmissionListResponse.kt), [ExposureListEmissionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListEmissionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PredictedEmissionListResponse&gt; exposureListPredictedEmission(ExposureListPredictedEmissionRequest request)</code></summary>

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
    PredictedEmissionListResponse response = client.async()
            .exposureEmission()
            .exposureListPredictedEmission(ExposureListPredictedEmissionRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type PredictedEmissionListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListPredictedEmissionException) {
        ExposureListPredictedEmissionException cause =
                (ExposureListPredictedEmissionException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedEmissionListResponse, ExposureListPredictedEmissionError> result = client.async()
        .exposureEmission()
        .exposureListPredictedEmissionAsResult(ExposureListPredictedEmissionRequest.builder()
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListPredictedEmissionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedEmissionError.kt)</code> holding <code>[ExposureListPredictedEmissionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedEmissionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PredictedEmissionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedEmissionListResponse.kt), [ExposureListPredictedEmissionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedEmissionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ProductionUseListResponse&gt; exposureListProductionUse(ExposureListProductionUseRequest request)</code></summary>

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
    ProductionUseListResponse response = client.async()
            .exposureEmission()
            .exposureListProductionUse(ExposureListProductionUseRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type ProductionUseListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListProductionUseException) {
        ExposureListProductionUseException cause =
                (ExposureListProductionUseException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductionUseListResponse, ExposureListProductionUseError> result = client.async()
        .exposureEmission()
        .exposureListProductionUseAsResult(ExposureListProductionUseRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListProductionUseException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductionUseError.kt)</code> holding <code>[ExposureListProductionUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductionUseError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductionUseListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductionUseListResponse.kt), [ExposureListProductionUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductionUseError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;EmissionProjectionResponse&gt;&gt; exposureSearchEmissionByCichemId(ExposureSearchEmissionByCichemIdRequest request)</code></summary>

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
    List<EmissionProjectionResponse> response = client.async()
            .exposureEmission()
            .exposureSearchEmissionByCichemId(ExposureSearchEmissionByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(EmissionProjection.DETAIL)
                    .build())
            .join();
    // TODO: Handle 'response' of type List<EmissionProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchEmissionByCichemIdException) {
        ExposureSearchEmissionByCichemIdException cause =
                (ExposureSearchEmissionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<EmissionProjectionResponse>, ExposureSearchEmissionByCichemIdError> result =
        client.async()
                .exposureEmission()
                .exposureSearchEmissionByCichemIdAsResult(
                        ExposureSearchEmissionByCichemIdRequest.builder()
                                .cichemId("DTXCID...")
                                .projection(EmissionProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchEmissionByCichemIdError.kt)</code> holding <code>[ExposureSearchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[EmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt)&gt;, [ExposureSearchEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchEmissionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;EmissionProjectionResponse&gt;&gt; exposureSearchPredictedEmissionByCichemId(ExposureSearchPredictedEmissionByCichemIdRequest request)</code></summary>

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
    List<EmissionProjectionResponse> response = client.async()
            .exposureEmission()
            .exposureSearchPredictedEmissionByCichemId(
                    ExposureSearchPredictedEmissionByCichemIdRequest.builder()
                            .cichemId("DTXCID...")
                            .projection(EmissionProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<EmissionProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchPredictedEmissionByCichemIdException) {
        ExposureSearchPredictedEmissionByCichemIdException cause =
                (ExposureSearchPredictedEmissionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<EmissionProjectionResponse>, ExposureSearchPredictedEmissionByCichemIdError> result =
        client.async()
                .exposureEmission()
                .exposureSearchPredictedEmissionByCichemIdAsResult(
                        ExposureSearchPredictedEmissionByCichemIdRequest.builder()
                                .cichemId("DTXCID...")
                                .projection(EmissionProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchPredictedEmissionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedEmissionByCichemIdError.kt)</code> holding <code>[ExposureSearchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedEmissionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[EmissionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/EmissionProjectionResponse.kt)&gt;, [ExposureSearchPredictedEmissionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedEmissionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;ProductionUseProjectionResponse&gt;&gt; exposureSearchProductionUseByCichemId(ExposureSearchProductionUseByCichemIdRequest request)</code></summary>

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
    List<ProductionUseProjectionResponse> response = client.async()
            .exposureEmission()
            .exposureSearchProductionUseByCichemId(
                    ExposureSearchProductionUseByCichemIdRequest.builder()
                            .cichemId("DTXCID...")
                            .projection(ProductionUseProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<ProductionUseProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchProductionUseByCichemIdException) {
        ExposureSearchProductionUseByCichemIdException cause =
                (ExposureSearchProductionUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ProductionUseProjectionResponse>, ExposureSearchProductionUseByCichemIdError> result =
        client.async()
                .exposureEmission()
                .exposureSearchProductionUseByCichemIdAsResult(
                        ExposureSearchProductionUseByCichemIdRequest.builder()
                                .cichemId("DTXCID...")
                                .projection(ProductionUseProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchProductionUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductionUseByCichemIdError.kt)</code> holding <code>[ExposureSearchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductionUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ProductionUseProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ProductionUseProjectionResponse.kt)&gt;, [ExposureSearchProductionUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductionUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureFunctionalUse

> Source: [AsyncExposureFunctionalUse](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureFunctionalUse.kt)

<details>
<summary><code>CompletableFuture&lt;FunctionalUseFullSearchResponse&gt; exposureBatchSearchCollectedFunctionalUseByCichemId(ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest request)</code></summary>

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
    FunctionalUseFullSearchResponse response = client.async()
            .exposureFunctionalUse()
            .exposureBatchSearchCollectedFunctionalUseByCichemId(
                    ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest.builder()
                            .body(FunctionalUseBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type FunctionalUseFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchCollectedFunctionalUseByCichemIdException) {
        ExposureBatchSearchCollectedFunctionalUseByCichemIdException cause =
                (ExposureBatchSearchCollectedFunctionalUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseFullSearchResponse, ExposureBatchSearchCollectedFunctionalUseByCichemIdError> result =
        client.async()
                .exposureFunctionalUse()
                .exposureBatchSearchCollectedFunctionalUseByCichemIdAsResult(
                        ExposureBatchSearchCollectedFunctionalUseByCichemIdRequest.builder()
                                .body(FunctionalUseBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchCollectedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCollectedFunctionalUseByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCollectedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseFullSearchResponse.kt), [ExposureBatchSearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchCollectedFunctionalUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PredictedFunctionalUseFullSearchResponse&gt; exposureBatchSearchPredictedFunctionalUseByCichemId(ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest request)</code></summary>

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
    PredictedFunctionalUseFullSearchResponse response = client.async()
            .exposureFunctionalUse()
            .exposureBatchSearchPredictedFunctionalUseByCichemId(
                    ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest.builder()
                            .body(PredictedFunctionalUseBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type PredictedFunctionalUseFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchPredictedFunctionalUseByCichemIdException) {
        ExposureBatchSearchPredictedFunctionalUseByCichemIdException cause =
                (ExposureBatchSearchPredictedFunctionalUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseFullSearchResponse, ExposureBatchSearchPredictedFunctionalUseByCichemIdError> result =
        client.async()
                .exposureFunctionalUse()
                .exposureBatchSearchPredictedFunctionalUseByCichemIdAsResult(
                        ExposureBatchSearchPredictedFunctionalUseByCichemIdRequest.builder()
                                .body(PredictedFunctionalUseBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchPredictedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedFunctionalUseByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseFullSearchResponse.kt), [ExposureBatchSearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchPredictedFunctionalUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;FunctionalUseListResponse&gt; exposureListCollectedFunctionalUse(ExposureListCollectedFunctionalUseRequest request)</code></summary>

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
    FunctionalUseListResponse response = client.async()
            .exposureFunctionalUse()
            .exposureListCollectedFunctionalUse(ExposureListCollectedFunctionalUseRequest.builder()
                    .build())
            .join();
    // TODO: Handle 'response' of type FunctionalUseListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListCollectedFunctionalUseException) {
        ExposureListCollectedFunctionalUseException cause =
                (ExposureListCollectedFunctionalUseException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseListResponse, ExposureListCollectedFunctionalUseError> result =
        client.async()
                .exposureFunctionalUse()
                .exposureListCollectedFunctionalUseAsResult(
                        ExposureListCollectedFunctionalUseRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListCollectedFunctionalUseException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCollectedFunctionalUseError.kt)</code> holding <code>[ExposureListCollectedFunctionalUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCollectedFunctionalUseError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionalUseListResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseListResponse.kt), [ExposureListCollectedFunctionalUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListCollectedFunctionalUseError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PredictedFunctionalUseListResponse&gt; exposureListPredictedFunctionalUse(ExposureListPredictedFunctionalUseRequest request)</code></summary>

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
    PredictedFunctionalUseListResponse response = client.async()
            .exposureFunctionalUse()
            .exposureListPredictedFunctionalUse(ExposureListPredictedFunctionalUseRequest.builder()
                    .build())
            .join();
    // TODO: Handle 'response' of type PredictedFunctionalUseListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListPredictedFunctionalUseException) {
        ExposureListPredictedFunctionalUseException cause =
                (ExposureListPredictedFunctionalUseException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseListResponse, ExposureListPredictedFunctionalUseError> result =
        client.async()
                .exposureFunctionalUse()
                .exposureListPredictedFunctionalUseAsResult(
                        ExposureListPredictedFunctionalUseRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListPredictedFunctionalUseException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedFunctionalUseError.kt)</code> holding <code>[ExposureListPredictedFunctionalUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedFunctionalUseError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseListResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseListResponse.kt), [ExposureListPredictedFunctionalUseError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPredictedFunctionalUseError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;FunctionalUseResponse&gt; exposureSearchCollectedFunctionalUseByCichemId(ExposureSearchCollectedFunctionalUseByCichemIdRequest request)</code></summary>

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
    FunctionalUseResponse response = client.async()
            .exposureFunctionalUse()
            .exposureSearchCollectedFunctionalUseByCichemId(
                    ExposureSearchCollectedFunctionalUseByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type FunctionalUseResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchCollectedFunctionalUseByCichemIdException) {
        ExposureSearchCollectedFunctionalUseByCichemIdException cause =
                (ExposureSearchCollectedFunctionalUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionalUseResponse, ExposureSearchCollectedFunctionalUseByCichemIdError> result =
        client.async()
                .exposureFunctionalUse()
                .exposureSearchCollectedFunctionalUseByCichemIdAsResult(
                        ExposureSearchCollectedFunctionalUseByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchCollectedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCollectedFunctionalUseByCichemIdError.kt)</code> holding <code>[ExposureSearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCollectedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionalUseResponse.kt), [ExposureSearchCollectedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchCollectedFunctionalUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PredictedFunctionalUseResponse&gt; exposureSearchPredictedFunctionalUseByCichemId(ExposureSearchPredictedFunctionalUseByCichemIdRequest request)</code></summary>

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
    PredictedFunctionalUseResponse response = client.async()
            .exposureFunctionalUse()
            .exposureSearchPredictedFunctionalUseByCichemId(
                    ExposureSearchPredictedFunctionalUseByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type PredictedFunctionalUseResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchPredictedFunctionalUseByCichemIdException) {
        ExposureSearchPredictedFunctionalUseByCichemIdException cause =
                (ExposureSearchPredictedFunctionalUseByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PredictedFunctionalUseResponse, ExposureSearchPredictedFunctionalUseByCichemIdError> result =
        client.async()
                .exposureFunctionalUse()
                .exposureSearchPredictedFunctionalUseByCichemIdAsResult(
                        ExposureSearchPredictedFunctionalUseByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchPredictedFunctionalUseByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedFunctionalUseByCichemIdError.kt)</code> holding <code>[ExposureSearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedFunctionalUseByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PredictedFunctionalUseResponse](src/main/kotlin/com/chemicalinsightsapi/models/PredictedFunctionalUseResponse.kt), [ExposureSearchPredictedFunctionalUseByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPredictedFunctionalUseByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureHttk

> Source: [AsyncExposureHttk](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureHttk.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;HttkFullResponse&gt;&gt; exposureBatchSearchHttkByCichemId(ExposureBatchSearchHttkByCichemIdRequest request)</code></summary>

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
    List<HttkFullResponse> response = client.async()
            .exposureHttk()
            .exposureBatchSearchHttkByCichemId(ExposureBatchSearchHttkByCichemIdRequest.builder()
                    .body(HttkBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HttkFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchHttkByCichemIdException) {
        ExposureBatchSearchHttkByCichemIdException cause =
                (ExposureBatchSearchHttkByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkFullResponse>, ExposureBatchSearchHttkByCichemIdError> result = client.async()
        .exposureHttk()
        .exposureBatchSearchHttkByCichemIdAsResult(
                ExposureBatchSearchHttkByCichemIdRequest.builder()
                        .body(HttkBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchHttkByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchHttkByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchHttkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchHttkByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkFullResponse.kt)&gt;, [ExposureBatchSearchHttkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchHttkByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;HttkListResponse&gt; exposureListHttk(ExposureListHttkRequest request)</code></summary>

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
    HttkListResponse response = client.async()
            .exposureHttk()
            .exposureListHttk(ExposureListHttkRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type HttkListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListHttkException) {
        ExposureListHttkException cause = (ExposureListHttkException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HttkListResponse, ExposureListHttkError> result = client.async()
        .exposureHttk()
        .exposureListHttkAsResult(ExposureListHttkRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListHttkException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListHttkError.kt)</code> holding <code>[ExposureListHttkError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListHttkError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HttkListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkListResponse.kt), [ExposureListHttkError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListHttkError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HttkFullResponse&gt;&gt; exposureSearchHttkByCichemId(ExposureSearchHttkByCichemIdRequest request)</code></summary>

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
    List<HttkFullResponse> response = client.async()
            .exposureHttk()
            .exposureSearchHttkByCichemId(ExposureSearchHttkByCichemIdRequest.builder()
                    .cichemId("CICHEM000255695")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HttkFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchHttkByCichemIdException) {
        ExposureSearchHttkByCichemIdException cause =
                (ExposureSearchHttkByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkFullResponse>, ExposureSearchHttkByCichemIdError> result = client.async()
        .exposureHttk()
        .exposureSearchHttkByCichemIdAsResult(ExposureSearchHttkByCichemIdRequest.builder()
                .cichemId("CICHEM000255695")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchHttkByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchHttkByCichemIdError.kt)</code> holding <code>[ExposureSearchHttkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchHttkByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkFullResponse.kt)&gt;, [ExposureSearchHttkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchHttkByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureIvive

> Source: [AsyncExposureIvive](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureIvive.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;IviveFullResponse&gt;&gt; exposureBatchSearchIviveByCichemId(ExposureBatchSearchIviveByCichemIdRequest request)</code></summary>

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
    List<IviveFullResponse> response = client.async()
            .exposureIvive()
            .exposureBatchSearchIviveByCichemId(ExposureBatchSearchIviveByCichemIdRequest.builder()
                    .body(IviveBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type List<IviveFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchIviveByCichemIdException) {
        ExposureBatchSearchIviveByCichemIdException cause =
                (ExposureBatchSearchIviveByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveFullResponse>, ExposureBatchSearchIviveByCichemIdError> result = client.async()
        .exposureIvive()
        .exposureBatchSearchIviveByCichemIdAsResult(
                ExposureBatchSearchIviveByCichemIdRequest.builder()
                        .body(IviveBatchRequest.builder()
                                .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                .build())
                        .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchIviveByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIviveByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveFullResponse.kt)&gt;, [ExposureBatchSearchIviveByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;IviveChemicalProjectionResponse&gt;&gt; exposureBatchSearchIviveChemicalByCichemId(ExposureBatchSearchIviveChemicalByCichemIdRequest request)</code></summary>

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
    List<IviveChemicalProjectionResponse> response = client.async()
            .exposureIvive()
            .exposureBatchSearchIviveChemicalByCichemId(
                    ExposureBatchSearchIviveChemicalByCichemIdRequest.builder()
                            .body(IviveChemicalBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(IviveChemicalProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<IviveChemicalProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchIviveChemicalByCichemIdException) {
        ExposureBatchSearchIviveChemicalByCichemIdException cause =
                (ExposureBatchSearchIviveChemicalByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveChemicalProjectionResponse>, ExposureBatchSearchIviveChemicalByCichemIdError> result =
        client.async()
                .exposureIvive()
                .exposureBatchSearchIviveChemicalByCichemIdAsResult(
                        ExposureBatchSearchIviveChemicalByCichemIdRequest.builder()
                                .body(IviveChemicalBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(IviveChemicalProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchIviveChemicalByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveChemicalByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIviveChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveChemicalByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveChemicalProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IviveChemicalProjectionResponse.kt)&gt;, [ExposureBatchSearchIviveChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveChemicalByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;IviveListResponse&gt; exposureListIvive(ExposureListIviveRequest request)</code></summary>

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
    IviveListResponse response = client.async()
            .exposureIvive()
            .exposureListIvive(ExposureListIviveRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type IviveListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListIviveException) {
        ExposureListIviveException cause = (ExposureListIviveException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IviveListResponse, ExposureListIviveError> result = client.async()
        .exposureIvive()
        .exposureListIviveAsResult(ExposureListIviveRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListIviveException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveError.kt)</code> holding <code>[ExposureListIviveError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IviveListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveListResponse.kt), [ExposureListIviveError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;IviveChemicalListResponse&gt; exposureListIviveChemical(ExposureListIviveChemicalRequest request)</code></summary>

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
    IviveChemicalListResponse response = client.async()
            .exposureIvive()
            .exposureListIviveChemical(ExposureListIviveChemicalRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type IviveChemicalListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListIviveChemicalException) {
        ExposureListIviveChemicalException cause =
                (ExposureListIviveChemicalException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IviveChemicalListResponse, ExposureListIviveChemicalError> result = client.async()
        .exposureIvive()
        .exposureListIviveChemicalAsResult(ExposureListIviveChemicalRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListIviveChemicalException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveChemicalError.kt)</code> holding <code>[ExposureListIviveChemicalError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveChemicalError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IviveChemicalListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveChemicalListResponse.kt), [ExposureListIviveChemicalError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveChemicalError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;IviveFullResponse&gt;&gt; exposureSearchIviveByCichemId(ExposureSearchIviveByCichemIdRequest request)</code></summary>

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
    List<IviveFullResponse> response = client.async()
            .exposureIvive()
            .exposureSearchIviveByCichemId(ExposureSearchIviveByCichemIdRequest.builder()
                    .cichemId("CICHEM000255695")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<IviveFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchIviveByCichemIdException) {
        ExposureSearchIviveByCichemIdException cause =
                (ExposureSearchIviveByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveFullResponse>, ExposureSearchIviveByCichemIdError> result = client.async()
        .exposureIvive()
        .exposureSearchIviveByCichemIdAsResult(ExposureSearchIviveByCichemIdRequest.builder()
                .cichemId("CICHEM000255695")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchIviveByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveByCichemIdError.kt)</code> holding <code>[ExposureSearchIviveByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveFullResponse.kt)&gt;, [ExposureSearchIviveByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;IviveChemicalProjectionResponse&gt;&gt; exposureSearchIviveChemicalByCichemId(ExposureSearchIviveChemicalByCichemIdRequest request)</code></summary>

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
    List<IviveChemicalProjectionResponse> response = client.async()
            .exposureIvive()
            .exposureSearchIviveChemicalByCichemId(
                    ExposureSearchIviveChemicalByCichemIdRequest.builder()
                            .cichemId("CICHEM000255695")
                            .projection(IviveChemicalProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<IviveChemicalProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchIviveChemicalByCichemIdException) {
        ExposureSearchIviveChemicalByCichemIdException cause =
                (ExposureSearchIviveChemicalByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveChemicalProjectionResponse>, ExposureSearchIviveChemicalByCichemIdError> result =
        client.async()
                .exposureIvive()
                .exposureSearchIviveChemicalByCichemIdAsResult(
                        ExposureSearchIviveChemicalByCichemIdRequest.builder()
                                .cichemId("CICHEM000255695")
                                .projection(IviveChemicalProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchIviveChemicalByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveChemicalByCichemIdError.kt)</code> holding <code>[ExposureSearchIviveChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveChemicalByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveChemicalProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IviveChemicalProjectionResponse.kt)&gt;, [ExposureSearchIviveChemicalByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveChemicalByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureIviveInVivo

> Source: [AsyncExposureIviveInVivo](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureIviveInVivo.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;IviveInVivoFullResponse&gt;&gt; exposureBatchSearchIviveInVivoByCichemId(ExposureBatchSearchIviveInVivoByCichemIdRequest request)</code></summary>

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
    List<IviveInVivoFullResponse> response = client.async()
            .exposureIviveInVivo()
            .exposureBatchSearchIviveInVivoByCichemId(
                    ExposureBatchSearchIviveInVivoByCichemIdRequest.builder()
                            .body(IviveInVivoBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type List<IviveInVivoFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchIviveInVivoByCichemIdException) {
        ExposureBatchSearchIviveInVivoByCichemIdException cause =
                (ExposureBatchSearchIviveInVivoByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveInVivoFullResponse>, ExposureBatchSearchIviveInVivoByCichemIdError> result =
        client.async()
                .exposureIviveInVivo()
                .exposureBatchSearchIviveInVivoByCichemIdAsResult(
                        ExposureBatchSearchIviveInVivoByCichemIdRequest.builder()
                                .body(IviveInVivoBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchIviveInVivoByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveInVivoByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIviveInVivoByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveInVivoByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveInVivoFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoFullResponse.kt)&gt;, [ExposureBatchSearchIviveInVivoByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIviveInVivoByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;IviveInVivoListResponse&gt; exposureListIviveInVivo(ExposureListIviveInVivoRequest request)</code></summary>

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
    IviveInVivoListResponse response = client.async()
            .exposureIviveInVivo()
            .exposureListIviveInVivo(ExposureListIviveInVivoRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type IviveInVivoListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListIviveInVivoException) {
        ExposureListIviveInVivoException cause = (ExposureListIviveInVivoException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IviveInVivoListResponse, ExposureListIviveInVivoError> result = client.async()
        .exposureIviveInVivo()
        .exposureListIviveInVivoAsResult(ExposureListIviveInVivoRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListIviveInVivoException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveInVivoError.kt)</code> holding <code>[ExposureListIviveInVivoError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveInVivoError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IviveInVivoListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoListResponse.kt), [ExposureListIviveInVivoError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIviveInVivoError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;IviveInVivoFullResponse&gt;&gt; exposureSearchIviveInVivoByCichemId(ExposureSearchIviveInVivoByCichemIdRequest request)</code></summary>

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
    List<IviveInVivoFullResponse> response = client.async()
            .exposureIviveInVivo()
            .exposureSearchIviveInVivoByCichemId(
                    ExposureSearchIviveInVivoByCichemIdRequest.builder()
                            .cichemId("CICHEM000255695")
                            .build())
            .join();
    // TODO: Handle 'response' of type List<IviveInVivoFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchIviveInVivoByCichemIdException) {
        ExposureSearchIviveInVivoByCichemIdException cause =
                (ExposureSearchIviveInVivoByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IviveInVivoFullResponse>, ExposureSearchIviveInVivoByCichemIdError> result =
        client.async()
                .exposureIviveInVivo()
                .exposureSearchIviveInVivoByCichemIdAsResult(
                        ExposureSearchIviveInVivoByCichemIdRequest.builder()
                                .cichemId("CICHEM000255695")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchIviveInVivoByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveInVivoByCichemIdError.kt)</code> holding <code>[ExposureSearchIviveInVivoByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveInVivoByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IviveInVivoFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IviveInVivoFullResponse.kt)&gt;, [ExposureSearchIviveInVivoByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIviveInVivoByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureInVitroTk

> Source: [AsyncExposureInVitroTk](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureInVitroTk.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;InVitroTkFullResponse&gt;&gt; exposureBatchSearchInVitroTkByCichemId(ExposureBatchSearchInVitroTkByCichemIdRequest request)</code></summary>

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
    List<InVitroTkFullResponse> response = client.async()
            .exposureInVitroTk()
            .exposureBatchSearchInVitroTkByCichemId(
                    ExposureBatchSearchInVitroTkByCichemIdRequest.builder()
                            .body(InVitroTkBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type List<InVitroTkFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchInVitroTkByCichemIdException) {
        ExposureBatchSearchInVitroTkByCichemIdException cause =
                (ExposureBatchSearchInVitroTkByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InVitroTkFullResponse>, ExposureBatchSearchInVitroTkByCichemIdError> result =
        client.async()
                .exposureInVitroTk()
                .exposureBatchSearchInVitroTkByCichemIdAsResult(
                        ExposureBatchSearchInVitroTkByCichemIdRequest.builder()
                                .body(InVitroTkBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchInVitroTkByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchInVitroTkByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchInVitroTkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchInVitroTkByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[InVitroTkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkFullResponse.kt)&gt;, [ExposureBatchSearchInVitroTkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchInVitroTkByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;InVitroTkListResponse&gt; exposureListInVitroTk(ExposureListInVitroTkRequest request)</code></summary>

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
    InVitroTkListResponse response = client.async()
            .exposureInVitroTk()
            .exposureListInVitroTk(ExposureListInVitroTkRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type InVitroTkListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListInVitroTkException) {
        ExposureListInVitroTkException cause = (ExposureListInVitroTkException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<InVitroTkListResponse, ExposureListInVitroTkError> result = client.async()
        .exposureInVitroTk()
        .exposureListInVitroTkAsResult(ExposureListInVitroTkRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListInVitroTkException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListInVitroTkError.kt)</code> holding <code>[ExposureListInVitroTkError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListInVitroTkError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[InVitroTkListResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkListResponse.kt), [ExposureListInVitroTkError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListInVitroTkError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;InVitroTkFullResponse&gt;&gt; exposureSearchInVitroTkByCichemId(ExposureSearchInVitroTkByCichemIdRequest request)</code></summary>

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
    List<InVitroTkFullResponse> response = client.async()
            .exposureInVitroTk()
            .exposureSearchInVitroTkByCichemId(ExposureSearchInVitroTkByCichemIdRequest.builder()
                    .cichemId("CICHEM000255695")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<InVitroTkFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchInVitroTkByCichemIdException) {
        ExposureSearchInVitroTkByCichemIdException cause =
                (ExposureSearchInVitroTkByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<InVitroTkFullResponse>, ExposureSearchInVitroTkByCichemIdError> result =
        client.async()
                .exposureInVitroTk()
                .exposureSearchInVitroTkByCichemIdAsResult(
                        ExposureSearchInVitroTkByCichemIdRequest.builder()
                                .cichemId("CICHEM000255695")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchInVitroTkByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchInVitroTkByCichemIdError.kt)</code> holding <code>[ExposureSearchInVitroTkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchInVitroTkByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[InVitroTkFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVitroTkFullResponse.kt)&gt;, [ExposureSearchInVitroTkByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchInVitroTkByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureIntake

> Source: [AsyncExposureIntake](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureIntake.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;IntakeInferenceFullResponse&gt;&gt; exposureBatchSearchIntakeInferenceByCichemId(ExposureBatchSearchIntakeInferenceByCichemIdRequest request)</code></summary>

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
    List<IntakeInferenceFullResponse> response = client.async()
            .exposureIntake()
            .exposureBatchSearchIntakeInferenceByCichemId(
                    ExposureBatchSearchIntakeInferenceByCichemIdRequest.builder()
                            .body(IntakeInferenceBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type List<IntakeInferenceFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchIntakeInferenceByCichemIdException) {
        ExposureBatchSearchIntakeInferenceByCichemIdException cause =
                (ExposureBatchSearchIntakeInferenceByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakeInferenceFullResponse>, ExposureBatchSearchIntakeInferenceByCichemIdError> result =
        client.async()
                .exposureIntake()
                .exposureBatchSearchIntakeInferenceByCichemIdAsResult(
                        ExposureBatchSearchIntakeInferenceByCichemIdRequest.builder()
                                .body(IntakeInferenceBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchIntakeInferenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakeInferenceByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIntakeInferenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakeInferenceByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakeInferenceFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceFullResponse.kt)&gt;, [ExposureBatchSearchIntakeInferenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakeInferenceByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;IntakePathwayFullSearchResponse&gt; exposureBatchSearchIntakePathwayByCichemId(ExposureBatchSearchIntakePathwayByCichemIdRequest request)</code></summary>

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
    IntakePathwayFullSearchResponse response = client.async()
            .exposureIntake()
            .exposureBatchSearchIntakePathwayByCichemId(
                    ExposureBatchSearchIntakePathwayByCichemIdRequest.builder()
                            .body(IntakePathwayBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type IntakePathwayFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchIntakePathwayByCichemIdException) {
        ExposureBatchSearchIntakePathwayByCichemIdException cause =
                (ExposureBatchSearchIntakePathwayByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakePathwayFullSearchResponse, ExposureBatchSearchIntakePathwayByCichemIdError> result =
        client.async()
                .exposureIntake()
                .exposureBatchSearchIntakePathwayByCichemIdAsResult(
                        ExposureBatchSearchIntakePathwayByCichemIdRequest.builder()
                                .body(IntakePathwayBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchIntakePathwayByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePathwayByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIntakePathwayByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePathwayByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakePathwayFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayFullSearchResponse.kt), [ExposureBatchSearchIntakePathwayByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePathwayByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;IntakePredictionLookupProjectionResponse&gt;&gt; exposureBatchSearchIntakePredictionByCichemId(ExposureBatchSearchIntakePredictionByCichemIdRequest request)</code></summary>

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
    List<IntakePredictionLookupProjectionResponse> response = client.async()
            .exposureIntake()
            .exposureBatchSearchIntakePredictionByCichemId(
                    ExposureBatchSearchIntakePredictionByCichemIdRequest.builder()
                            .body(IntakePredictionBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type List<IntakePredictionLookupProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchIntakePredictionByCichemIdException) {
        ExposureBatchSearchIntakePredictionByCichemIdException cause =
                (ExposureBatchSearchIntakePredictionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakePredictionLookupProjectionResponse>, ExposureBatchSearchIntakePredictionByCichemIdError> result =
        client.async()
                .exposureIntake()
                .exposureBatchSearchIntakePredictionByCichemIdAsResult(
                        ExposureBatchSearchIntakePredictionByCichemIdRequest.builder()
                                .body(IntakePredictionBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchIntakePredictionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePredictionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchIntakePredictionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePredictionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakePredictionLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IntakePredictionLookupProjectionResponse.kt)&gt;, [ExposureBatchSearchIntakePredictionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchIntakePredictionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;IntakeInferenceListResponse&gt; exposureListIntakeInference(ExposureListIntakeInferenceRequest request)</code></summary>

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
    IntakeInferenceListResponse response = client.async()
            .exposureIntake()
            .exposureListIntakeInference(ExposureListIntakeInferenceRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type IntakeInferenceListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListIntakeInferenceException) {
        ExposureListIntakeInferenceException cause =
                (ExposureListIntakeInferenceException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakeInferenceListResponse, ExposureListIntakeInferenceError> result = client.async()
        .exposureIntake()
        .exposureListIntakeInferenceAsResult(ExposureListIntakeInferenceRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListIntakeInferenceException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeInferenceError.kt)</code> holding <code>[ExposureListIntakeInferenceError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeInferenceError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakeInferenceListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceListResponse.kt), [ExposureListIntakeInferenceError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeInferenceError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;IntakePathwayListResponse&gt; exposureListIntakePathway(ExposureListIntakePathwayRequest request)</code></summary>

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
    IntakePathwayListResponse response = client.async()
            .exposureIntake()
            .exposureListIntakePathway(ExposureListIntakePathwayRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type IntakePathwayListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListIntakePathwayException) {
        ExposureListIntakePathwayException cause =
                (ExposureListIntakePathwayException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakePathwayListResponse, ExposureListIntakePathwayError> result = client.async()
        .exposureIntake()
        .exposureListIntakePathwayAsResult(ExposureListIntakePathwayRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListIntakePathwayException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePathwayError.kt)</code> holding <code>[ExposureListIntakePathwayError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePathwayError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakePathwayListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayListResponse.kt), [ExposureListIntakePathwayError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePathwayError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ExposureIntakePredictionsResponse&gt; exposureListIntakePrediction(ExposureListIntakePredictionRequest request)</code></summary>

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
    ExposureIntakePredictionsResponse response = client.async()
            .exposureIntake()
            .exposureListIntakePrediction(ExposureListIntakePredictionRequest.builder()
                    .projection(IntakePredictionListProjection.SEEM3_CONSENSUS_HISTO)
                    .build())
            .join();
    // TODO: Handle 'response' of type ExposureIntakePredictionsResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListIntakePredictionException) {
        ExposureListIntakePredictionException cause =
                (ExposureListIntakePredictionException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ExposureIntakePredictionsResponse, ExposureListIntakePredictionError> result =
        client.async()
                .exposureIntake()
                .exposureListIntakePredictionAsResult(ExposureListIntakePredictionRequest.builder()
                        .projection(IntakePredictionListProjection.SEEM3_CONSENSUS_HISTO)
                        .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListIntakePredictionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePredictionError.kt)</code> holding <code>[ExposureListIntakePredictionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePredictionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ExposureIntakePredictionsResponse](src/main/kotlin/com/chemicalinsightsapi/models/anyof/ExposureIntakePredictionsResponse.kt), [ExposureListIntakePredictionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakePredictionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;IntakeSummaryListResponse&gt; exposureListIntakeSummary(ExposureListIntakeSummaryRequest request)</code></summary>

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
    IntakeSummaryListResponse response = client.async()
            .exposureIntake()
            .exposureListIntakeSummary(ExposureListIntakeSummaryRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type IntakeSummaryListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListIntakeSummaryException) {
        ExposureListIntakeSummaryException cause =
                (ExposureListIntakeSummaryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakeSummaryListResponse, ExposureListIntakeSummaryError> result = client.async()
        .exposureIntake()
        .exposureListIntakeSummaryAsResult(ExposureListIntakeSummaryRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListIntakeSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeSummaryError.kt)</code> holding <code>[ExposureListIntakeSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeSummaryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakeSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeSummaryListResponse.kt), [ExposureListIntakeSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListIntakeSummaryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;IntakeInferenceFullResponse&gt;&gt; exposureSearchIntakeInferenceByCichemId(ExposureSearchIntakeInferenceByCichemIdRequest request)</code></summary>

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
    List<IntakeInferenceFullResponse> response = client.async()
            .exposureIntake()
            .exposureSearchIntakeInferenceByCichemId(
                    ExposureSearchIntakeInferenceByCichemIdRequest.builder()
                            .cichemId("CICHEM000204420")
                            .build())
            .join();
    // TODO: Handle 'response' of type List<IntakeInferenceFullResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchIntakeInferenceByCichemIdException) {
        ExposureSearchIntakeInferenceByCichemIdException cause =
                (ExposureSearchIntakeInferenceByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakeInferenceFullResponse>, ExposureSearchIntakeInferenceByCichemIdError> result =
        client.async()
                .exposureIntake()
                .exposureSearchIntakeInferenceByCichemIdAsResult(
                        ExposureSearchIntakeInferenceByCichemIdRequest.builder()
                                .cichemId("CICHEM000204420")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchIntakeInferenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeInferenceByCichemIdError.kt)</code> holding <code>[ExposureSearchIntakeInferenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeInferenceByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakeInferenceFullResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeInferenceFullResponse.kt)&gt;, [ExposureSearchIntakeInferenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeInferenceByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;IntakePathwayFullSearchResponse&gt; exposureSearchIntakePathwayByCichemId(ExposureSearchIntakePathwayByCichemIdRequest request)</code></summary>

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
    IntakePathwayFullSearchResponse response = client.async()
            .exposureIntake()
            .exposureSearchIntakePathwayByCichemId(
                    ExposureSearchIntakePathwayByCichemIdRequest.builder()
                            .cichemId("CICHEM-001")
                            .build())
            .join();
    // TODO: Handle 'response' of type IntakePathwayFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchIntakePathwayByCichemIdException) {
        ExposureSearchIntakePathwayByCichemIdException cause =
                (ExposureSearchIntakePathwayByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<IntakePathwayFullSearchResponse, ExposureSearchIntakePathwayByCichemIdError> result =
        client.async()
                .exposureIntake()
                .exposureSearchIntakePathwayByCichemIdAsResult(
                        ExposureSearchIntakePathwayByCichemIdRequest.builder()
                                .cichemId("CICHEM-001")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchIntakePathwayByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePathwayByCichemIdError.kt)</code> holding <code>[ExposureSearchIntakePathwayByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePathwayByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[IntakePathwayFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakePathwayFullSearchResponse.kt), [ExposureSearchIntakePathwayByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePathwayByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;IntakePredictionLookupProjectionResponse&gt;&gt; exposureSearchIntakePredictionByCichemId(ExposureSearchIntakePredictionByCichemIdRequest request)</code></summary>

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
    List<IntakePredictionLookupProjectionResponse> response = client.async()
            .exposureIntake()
            .exposureSearchIntakePredictionByCichemId(
                    ExposureSearchIntakePredictionByCichemIdRequest.builder()
                            .cichemId("CICHEM003268935")
                            .projection(IntakePredictionLookupProjection.SEEM3_CONSENSUS_PATH_TILES)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<IntakePredictionLookupProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchIntakePredictionByCichemIdException) {
        ExposureSearchIntakePredictionByCichemIdException cause =
                (ExposureSearchIntakePredictionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakePredictionLookupProjectionResponse>, ExposureSearchIntakePredictionByCichemIdError> result =
        client.async()
                .exposureIntake()
                .exposureSearchIntakePredictionByCichemIdAsResult(
                        ExposureSearchIntakePredictionByCichemIdRequest.builder()
                                .cichemId("CICHEM003268935")
                                .projection(
                                        IntakePredictionLookupProjection.SEEM3_CONSENSUS_PATH_TILES)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchIntakePredictionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePredictionByCichemIdError.kt)</code> holding <code>[ExposureSearchIntakePredictionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePredictionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakePredictionLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/IntakePredictionLookupProjectionResponse.kt)&gt;, [ExposureSearchIntakePredictionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakePredictionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;IntakeSummaryResponse&gt;&gt; exposureSearchIntakeSummaryByCichemId(ExposureSearchIntakeSummaryByCichemIdRequest request)</code></summary>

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
    List<IntakeSummaryResponse> response = client.async()
            .exposureIntake()
            .exposureSearchIntakeSummaryByCichemId(
                    ExposureSearchIntakeSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000225292")
                            .build())
            .join();
    // TODO: Handle 'response' of type List<IntakeSummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchIntakeSummaryByCichemIdException) {
        ExposureSearchIntakeSummaryByCichemIdException cause =
                (ExposureSearchIntakeSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<IntakeSummaryResponse>, ExposureSearchIntakeSummaryByCichemIdError> result =
        client.async()
                .exposureIntake()
                .exposureSearchIntakeSummaryByCichemIdAsResult(
                        ExposureSearchIntakeSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM000225292")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchIntakeSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchIntakeSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[IntakeSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/IntakeSummaryResponse.kt)&gt;, [ExposureSearchIntakeSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchIntakeSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureListPresence

> Source: [AsyncExposureListPresence](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureListPresence.kt)

<details>
<summary><code>CompletableFuture&lt;ListPresenceFullSearchResponse&gt; exposureBatchSearchListPresenceByCichemId(ExposureBatchSearchListPresenceByCichemIdRequest request)</code></summary>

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
    ListPresenceFullSearchResponse response = client.async()
            .exposureListPresence()
            .exposureBatchSearchListPresenceByCichemId(
                    ExposureBatchSearchListPresenceByCichemIdRequest.builder()
                            .body(ListPresenceBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type ListPresenceFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchListPresenceByCichemIdException) {
        ExposureBatchSearchListPresenceByCichemIdException cause =
                (ExposureBatchSearchListPresenceByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceFullSearchResponse, ExposureBatchSearchListPresenceByCichemIdError> result =
        client.async()
                .exposureListPresence()
                .exposureBatchSearchListPresenceByCichemIdAsResult(
                        ExposureBatchSearchListPresenceByCichemIdRequest.builder()
                                .body(ListPresenceBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchListPresenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchListPresenceByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchListPresenceByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceFullSearchResponse.kt), [ExposureBatchSearchListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchListPresenceByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ListPresenceListResponse&gt; exposureListListPresence(ExposureListListPresenceRequest request)</code></summary>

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
    ListPresenceListResponse response = client.async()
            .exposureListPresence()
            .exposureListListPresence(ExposureListListPresenceRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type ListPresenceListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListListPresenceException) {
        ExposureListListPresenceException cause = (ExposureListListPresenceException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceListResponse, ExposureListListPresenceError> result = client.async()
        .exposureListPresence()
        .exposureListListPresenceAsResult(ExposureListListPresenceRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListListPresenceException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceError.kt)</code> holding <code>[ExposureListListPresenceError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceListResponse.kt), [ExposureListListPresenceError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ListPresenceResponse&gt; exposureSearchListPresenceByCichemId(ExposureSearchListPresenceByCichemIdRequest request)</code></summary>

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
    ListPresenceResponse response = client.async()
            .exposureListPresence()
            .exposureSearchListPresenceByCichemId(
                    ExposureSearchListPresenceByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type ListPresenceResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchListPresenceByCichemIdException) {
        ExposureSearchListPresenceByCichemIdException cause =
                (ExposureSearchListPresenceByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceResponse, ExposureSearchListPresenceByCichemIdError> result = client.async()
        .exposureListPresence()
        .exposureSearchListPresenceByCichemIdAsResult(
                ExposureSearchListPresenceByCichemIdRequest.builder()
                        .cichemId("CICHEM-12345")
                        .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchListPresenceByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceByCichemIdError.kt)</code> holding <code>[ExposureSearchListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceResponse.kt), [ExposureSearchListPresenceByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureMedia

> Source: [AsyncExposureMedia](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureMedia.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;SampleSummaryProjectionResponse&gt;&gt; exposureBatchSearchSampleSummaryByCichemId(ExposureBatchSearchSampleSummaryByCichemIdRequest request)</code></summary>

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
    List<SampleSummaryProjectionResponse> response = client.async()
            .exposureMedia()
            .exposureBatchSearchSampleSummaryByCichemId(
                    ExposureBatchSearchSampleSummaryByCichemIdRequest.builder()
                            .body(SampleSummaryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(SampleSummaryProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<SampleSummaryProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchSampleSummaryByCichemIdException) {
        ExposureBatchSearchSampleSummaryByCichemIdException cause =
                (ExposureBatchSearchSampleSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<SampleSummaryProjectionResponse>, ExposureBatchSearchSampleSummaryByCichemIdError> result =
        client.async()
                .exposureMedia()
                .exposureBatchSearchSampleSummaryByCichemIdAsResult(
                        ExposureBatchSearchSampleSummaryByCichemIdRequest.builder()
                                .body(SampleSummaryBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(SampleSummaryProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchSampleSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchSampleSummaryByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchSampleSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchSampleSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[SampleSummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/SampleSummaryProjectionResponse.kt)&gt;, [ExposureBatchSearchSampleSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchSampleSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;StudyDetectionProjectionResponse&gt;&gt; exposureBatchSearchStudyDetectionByCichemId(ExposureBatchSearchStudyDetectionByCichemIdRequest request)</code></summary>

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
    List<StudyDetectionProjectionResponse> response = client.async()
            .exposureMedia()
            .exposureBatchSearchStudyDetectionByCichemId(
                    ExposureBatchSearchStudyDetectionByCichemIdRequest.builder()
                            .body(StudyDetectionBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(StudyDetectionProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<StudyDetectionProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchStudyDetectionByCichemIdException) {
        ExposureBatchSearchStudyDetectionByCichemIdException cause =
                (ExposureBatchSearchStudyDetectionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<StudyDetectionProjectionResponse>, ExposureBatchSearchStudyDetectionByCichemIdError> result =
        client.async()
                .exposureMedia()
                .exposureBatchSearchStudyDetectionByCichemIdAsResult(
                        ExposureBatchSearchStudyDetectionByCichemIdRequest.builder()
                                .body(StudyDetectionBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(StudyDetectionProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchStudyDetectionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchStudyDetectionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchStudyDetectionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchStudyDetectionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[StudyDetectionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/StudyDetectionProjectionResponse.kt)&gt;, [ExposureBatchSearchStudyDetectionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchStudyDetectionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;MediaResponse&gt;&gt; exposureGetMediaByCichemId(ExposureGetMediaByCichemIdRequest request)</code></summary>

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
    List<MediaResponse> response = client.async()
            .exposureMedia()
            .exposureGetMediaByCichemId(ExposureGetMediaByCichemIdRequest.builder()
                    .cichemId("CICHEM000200063")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<MediaResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureGetMediaByCichemIdException) {
        ExposureGetMediaByCichemIdException cause =
                (ExposureGetMediaByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<MediaResponse>, ExposureGetMediaByCichemIdError> result = client.async()
        .exposureMedia()
        .exposureGetMediaByCichemIdAsResult(ExposureGetMediaByCichemIdRequest.builder()
                .cichemId("CICHEM000200063")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureGetMediaByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetMediaByCichemIdError.kt)</code> holding <code>[ExposureGetMediaByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetMediaByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapi/models/MediaResponse.kt)&gt;, [ExposureGetMediaByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetMediaByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;SampleSummaryProjectionResponse&gt;&gt; exposureGetSampleSummaryByCichemId(ExposureGetSampleSummaryByCichemIdRequest request)</code></summary>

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
    List<SampleSummaryProjectionResponse> response = client.async()
            .exposureMedia()
            .exposureGetSampleSummaryByCichemId(ExposureGetSampleSummaryByCichemIdRequest.builder()
                    .cichemId("DTXCID...")
                    .projection(SampleSummaryProjection.DETAIL)
                    .build())
            .join();
    // TODO: Handle 'response' of type List<SampleSummaryProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureGetSampleSummaryByCichemIdException) {
        ExposureGetSampleSummaryByCichemIdException cause =
                (ExposureGetSampleSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<SampleSummaryProjectionResponse>, ExposureGetSampleSummaryByCichemIdError> result =
        client.async()
                .exposureMedia()
                .exposureGetSampleSummaryByCichemIdAsResult(
                        ExposureGetSampleSummaryByCichemIdRequest.builder()
                                .cichemId("DTXCID...")
                                .projection(SampleSummaryProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureGetSampleSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetSampleSummaryByCichemIdError.kt)</code> holding <code>[ExposureGetSampleSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetSampleSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[SampleSummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/SampleSummaryProjectionResponse.kt)&gt;, [ExposureGetSampleSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetSampleSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;StudyDetectionProjectionResponse&gt;&gt; exposureGetStudyDetectionByCichemId(ExposureGetStudyDetectionByCichemIdRequest request)</code></summary>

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
    List<StudyDetectionProjectionResponse> response = client.async()
            .exposureMedia()
            .exposureGetStudyDetectionByCichemId(
                    ExposureGetStudyDetectionByCichemIdRequest.builder()
                            .cichemId("DTXCID...")
                            .projection(StudyDetectionProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<StudyDetectionProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureGetStudyDetectionByCichemIdException) {
        ExposureGetStudyDetectionByCichemIdException cause =
                (ExposureGetStudyDetectionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<StudyDetectionProjectionResponse>, ExposureGetStudyDetectionByCichemIdError> result =
        client.async()
                .exposureMedia()
                .exposureGetStudyDetectionByCichemIdAsResult(
                        ExposureGetStudyDetectionByCichemIdRequest.builder()
                                .cichemId("DTXCID...")
                                .projection(StudyDetectionProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureGetStudyDetectionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetStudyDetectionByCichemIdError.kt)</code> holding <code>[ExposureGetStudyDetectionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetStudyDetectionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[StudyDetectionProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/StudyDetectionProjectionResponse.kt)&gt;, [ExposureGetStudyDetectionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureGetStudyDetectionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;MediaResponse&gt;&gt; exposureListMedia()</code></summary>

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
    List<MediaResponse> response = client.async().exposureMedia().exposureListMedia().join();
    // TODO: Handle 'response' of type List<MediaResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListMediaException) {
        ExposureListMediaException cause = (ExposureListMediaException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<MediaResponse>, ExposureListMediaError> result = client.async()
        .exposureMedia()
        .exposureListMediaAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListMediaException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListMediaError.kt)</code> holding <code>[ExposureListMediaError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListMediaError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[MediaResponse](src/main/kotlin/com/chemicalinsightsapi/models/MediaResponse.kt)&gt;, [ExposureListMediaError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListMediaError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SampleSummaryListResponse&gt; exposureListSampleSummary(ExposureListSampleSummaryRequest request)</code></summary>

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
    SampleSummaryListResponse response = client.async()
            .exposureMedia()
            .exposureListSampleSummary(ExposureListSampleSummaryRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type SampleSummaryListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListSampleSummaryException) {
        ExposureListSampleSummaryException cause =
                (ExposureListSampleSummaryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SampleSummaryListResponse, ExposureListSampleSummaryError> result = client.async()
        .exposureMedia()
        .exposureListSampleSummaryAsResult(ExposureListSampleSummaryRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListSampleSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListSampleSummaryError.kt)</code> holding <code>[ExposureListSampleSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListSampleSummaryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SampleSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/SampleSummaryListResponse.kt), [ExposureListSampleSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListSampleSummaryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;StudyDetectionListResponse&gt; exposureListStudyDetection(ExposureListStudyDetectionRequest request)</code></summary>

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
    StudyDetectionListResponse response = client.async()
            .exposureMedia()
            .exposureListStudyDetection(ExposureListStudyDetectionRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type StudyDetectionListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListStudyDetectionException) {
        ExposureListStudyDetectionException cause =
                (ExposureListStudyDetectionException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<StudyDetectionListResponse, ExposureListStudyDetectionError> result = client.async()
        .exposureMedia()
        .exposureListStudyDetectionAsResult(ExposureListStudyDetectionRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListStudyDetectionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListStudyDetectionError.kt)</code> holding <code>[ExposureListStudyDetectionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListStudyDetectionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[StudyDetectionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/StudyDetectionListResponse.kt), [ExposureListStudyDetectionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListStudyDetectionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureProducts

> Source: [AsyncExposureProducts](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureProducts.kt)

<details>
<summary><code>CompletableFuture&lt;ProductCategoryFullSearchResponse&gt; exposureBatchSearchProductCategoryByCichemId(ExposureBatchSearchProductCategoryByCichemIdRequest request)</code></summary>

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
    ProductCategoryFullSearchResponse response = client.async()
            .exposureProducts()
            .exposureBatchSearchProductCategoryByCichemId(
                    ExposureBatchSearchProductCategoryByCichemIdRequest.builder()
                            .body(ProductCategoryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type ProductCategoryFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchProductCategoryByCichemIdException) {
        ExposureBatchSearchProductCategoryByCichemIdException cause =
                (ExposureBatchSearchProductCategoryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryFullSearchResponse, ExposureBatchSearchProductCategoryByCichemIdError> result =
        client.async()
                .exposureProducts()
                .exposureBatchSearchProductCategoryByCichemIdAsResult(
                        ExposureBatchSearchProductCategoryByCichemIdRequest.builder()
                                .body(ProductCategoryBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchProductCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCategoryByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchProductCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCategoryFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryFullSearchResponse.kt), [ExposureBatchSearchProductCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCategoryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ProductCompositionFullSearchResponse&gt; exposureBatchSearchProductCompositionByCichemId(ExposureBatchSearchProductCompositionByCichemIdRequest request)</code></summary>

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
    ProductCompositionFullSearchResponse response = client.async()
            .exposureProducts()
            .exposureBatchSearchProductCompositionByCichemId(
                    ExposureBatchSearchProductCompositionByCichemIdRequest.builder()
                            .body(ProductCompositionBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type ProductCompositionFullSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureBatchSearchProductCompositionByCichemIdException) {
        ExposureBatchSearchProductCompositionByCichemIdException cause =
                (ExposureBatchSearchProductCompositionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionFullSearchResponse, ExposureBatchSearchProductCompositionByCichemIdError> result =
        client.async()
                .exposureProducts()
                .exposureBatchSearchProductCompositionByCichemIdAsResult(
                        ExposureBatchSearchProductCompositionByCichemIdRequest.builder()
                                .body(ProductCompositionBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureBatchSearchProductCompositionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCompositionByCichemIdError.kt)</code> holding <code>[ExposureBatchSearchProductCompositionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCompositionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCompositionFullSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionFullSearchResponse.kt), [ExposureBatchSearchProductCompositionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureBatchSearchProductCompositionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ProductCategoryListResponse&gt; exposureListProductCategory(ExposureListProductCategoryRequest request)</code></summary>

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
    ProductCategoryListResponse response = client.async()
            .exposureProducts()
            .exposureListProductCategory(ExposureListProductCategoryRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type ProductCategoryListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListProductCategoryException) {
        ExposureListProductCategoryException cause =
                (ExposureListProductCategoryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryListResponse, ExposureListProductCategoryError> result = client.async()
        .exposureProducts()
        .exposureListProductCategoryAsResult(ExposureListProductCategoryRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListProductCategoryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCategoryError.kt)</code> holding <code>[ExposureListProductCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCategoryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCategoryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryListResponse.kt), [ExposureListProductCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCategoryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ProductCompositionListResponse&gt; exposureListProductComposition(ExposureListProductCompositionRequest request)</code></summary>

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
    ProductCompositionListResponse response = client.async()
            .exposureProducts()
            .exposureListProductComposition(ExposureListProductCompositionRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type ProductCompositionListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListProductCompositionException) {
        ExposureListProductCompositionException cause =
                (ExposureListProductCompositionException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionListResponse, ExposureListProductCompositionError> result =
        client.async()
                .exposureProducts()
                .exposureListProductCompositionAsResult(
                        ExposureListProductCompositionRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListProductCompositionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCompositionError.kt)</code> holding <code>[ExposureListProductCompositionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCompositionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCompositionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionListResponse.kt), [ExposureListProductCompositionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListProductCompositionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ProductCategoryResponse&gt; exposureSearchProductCategoryByCichemId(ExposureSearchProductCategoryByCichemIdRequest request)</code></summary>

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
    ProductCategoryResponse response = client.async()
            .exposureProducts()
            .exposureSearchProductCategoryByCichemId(
                    ExposureSearchProductCategoryByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type ProductCategoryResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchProductCategoryByCichemIdException) {
        ExposureSearchProductCategoryByCichemIdException cause =
                (ExposureSearchProductCategoryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCategoryResponse, ExposureSearchProductCategoryByCichemIdError> result =
        client.async()
                .exposureProducts()
                .exposureSearchProductCategoryByCichemIdAsResult(
                        ExposureSearchProductCategoryByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchProductCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCategoryByCichemIdError.kt)</code> holding <code>[ExposureSearchProductCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCategoryResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCategoryResponse.kt), [ExposureSearchProductCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCategoryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ProductCompositionResponse&gt; exposureSearchProductCompositionByCichemId(ExposureSearchProductCompositionByCichemIdRequest request)</code></summary>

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
    ProductCompositionResponse response = client.async()
            .exposureProducts()
            .exposureSearchProductCompositionByCichemId(
                    ExposureSearchProductCompositionByCichemIdRequest.builder()
                            .cichemId("CICHEM-12345")
                            .build())
            .join();
    // TODO: Handle 'response' of type ProductCompositionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchProductCompositionByCichemIdException) {
        ExposureSearchProductCompositionByCichemIdException cause =
                (ExposureSearchProductCompositionByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ProductCompositionResponse, ExposureSearchProductCompositionByCichemIdError> result =
        client.async()
                .exposureProducts()
                .exposureSearchProductCompositionByCichemIdAsResult(
                        ExposureSearchProductCompositionByCichemIdRequest.builder()
                                .cichemId("CICHEM-12345")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchProductCompositionByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCompositionByCichemIdError.kt)</code> holding <code>[ExposureSearchProductCompositionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCompositionByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ProductCompositionResponse](src/main/kotlin/com/chemicalinsightsapi/models/ProductCompositionResponse.kt), [ExposureSearchProductCompositionByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchProductCompositionByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureTkSummary

> Source: [AsyncExposureTkSummary](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureTkSummary.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;HttkMetricsResponse&gt;&gt; exposureListTkExecSummary()</code></summary>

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
    List<HttkMetricsResponse> response = client.async()
            .exposureTkSummary()
            .exposureListTkExecSummary()
            .join();
    // TODO: Handle 'response' of type List<HttkMetricsResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListTkExecSummaryException) {
        ExposureListTkExecSummaryException cause =
                (ExposureListTkExecSummaryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttkMetricsResponse>, ExposureListTkExecSummaryError> result = client.async()
        .exposureTkSummary()
        .exposureListTkExecSummaryAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListTkExecSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListTkExecSummaryError.kt)</code> holding <code>[ExposureListTkExecSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListTkExecSummaryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttkMetricsResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttkMetricsResponse.kt)&gt;, [ExposureListTkExecSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListTkExecSummaryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;TkExecSummaryResponse&gt;&gt; exposureSearchTkExecSummaryByCichemId(ExposureSearchTkExecSummaryByCichemIdRequest request)</code></summary>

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
    List<TkExecSummaryResponse> response = client.async()
            .exposureTkSummary()
            .exposureSearchTkExecSummaryByCichemId(
                    ExposureSearchTkExecSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000255273")
                            .build())
            .join();
    // TODO: Handle 'response' of type List<TkExecSummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchTkExecSummaryByCichemIdException) {
        ExposureSearchTkExecSummaryByCichemIdException cause =
                (ExposureSearchTkExecSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<TkExecSummaryResponse>, ExposureSearchTkExecSummaryByCichemIdError> result =
        client.async()
                .exposureTkSummary()
                .exposureSearchTkExecSummaryByCichemIdAsResult(
                        ExposureSearchTkExecSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM000255273")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchTkExecSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchTkExecSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchTkExecSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchTkExecSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[TkExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/TkExecSummaryResponse.kt)&gt;, [ExposureSearchTkExecSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchTkExecSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureUseDefinitions

> Source: [AsyncExposureUseDefinitions](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureUseDefinitions.kt)

<details>
<summary><code>CompletableFuture&lt;FunctionCategoryDefinitionListResponse&gt; exposureListFunctionCategoryDefinition(ExposureListFunctionCategoryDefinitionRequest request)</code></summary>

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
    FunctionCategoryDefinitionListResponse response = client.async()
            .exposureUseDefinitions()
            .exposureListFunctionCategoryDefinition(
                    ExposureListFunctionCategoryDefinitionRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type FunctionCategoryDefinitionListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListFunctionCategoryDefinitionException) {
        ExposureListFunctionCategoryDefinitionException cause =
                (ExposureListFunctionCategoryDefinitionException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionCategoryDefinitionListResponse, ExposureListFunctionCategoryDefinitionError> result =
        client.async()
                .exposureUseDefinitions()
                .exposureListFunctionCategoryDefinitionAsResult(
                        ExposureListFunctionCategoryDefinitionRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListFunctionCategoryDefinitionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListFunctionCategoryDefinitionError.kt)</code> holding <code>[ExposureListFunctionCategoryDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListFunctionCategoryDefinitionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionCategoryDefinitionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionCategoryDefinitionListResponse.kt), [ExposureListFunctionCategoryDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListFunctionCategoryDefinitionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ListPresenceKeywordDefinitionListResponse&gt; exposureListListPresenceKeywordDefinition(ExposureListListPresenceKeywordDefinitionRequest request)</code></summary>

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
    ListPresenceKeywordDefinitionListResponse response = client.async()
            .exposureUseDefinitions()
            .exposureListListPresenceKeywordDefinition(
                    ExposureListListPresenceKeywordDefinitionRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type ListPresenceKeywordDefinitionListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListListPresenceKeywordDefinitionException) {
        ExposureListListPresenceKeywordDefinitionException cause =
                (ExposureListListPresenceKeywordDefinitionException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceKeywordDefinitionListResponse, ExposureListListPresenceKeywordDefinitionError> result =
        client.async()
                .exposureUseDefinitions()
                .exposureListListPresenceKeywordDefinitionAsResult(
                        ExposureListListPresenceKeywordDefinitionRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListListPresenceKeywordDefinitionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceKeywordDefinitionError.kt)</code> holding <code>[ExposureListListPresenceKeywordDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceKeywordDefinitionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceKeywordDefinitionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceKeywordDefinitionListResponse.kt), [ExposureListListPresenceKeywordDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListListPresenceKeywordDefinitionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PucDefinitionListResponse&gt; exposureListPucDefinition(ExposureListPucDefinitionRequest request)</code></summary>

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
    PucDefinitionListResponse response = client.async()
            .exposureUseDefinitions()
            .exposureListPucDefinition(ExposureListPucDefinitionRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type PucDefinitionListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureListPucDefinitionException) {
        ExposureListPucDefinitionException cause =
                (ExposureListPucDefinitionException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PucDefinitionListResponse, ExposureListPucDefinitionError> result = client.async()
        .exposureUseDefinitions()
        .exposureListPucDefinitionAsResult(ExposureListPucDefinitionRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureListPucDefinitionException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPucDefinitionError.kt)</code> holding <code>[ExposureListPucDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPucDefinitionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PucDefinitionListResponse](src/main/kotlin/com/chemicalinsightsapi/models/PucDefinitionListResponse.kt), [ExposureListPucDefinitionError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureListPucDefinitionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;FunctionCategoryDefinitionDetailSearchResponse&gt; exposureSearchFunctionCategoryDefinitionByFunctionCategory(ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest request)</code></summary>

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
    FunctionCategoryDefinitionDetailSearchResponse response = client.async()
            .exposureUseDefinitions()
            .exposureSearchFunctionCategoryDefinitionByFunctionCategory(
                    ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest.builder()
                            .functionCategory("Adhesives and Sealants")
                            .build())
            .join();
    // TODO: Handle 'response' of type FunctionCategoryDefinitionDetailSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchFunctionCategoryDefinitionByFunctionCategoryException) {
        ExposureSearchFunctionCategoryDefinitionByFunctionCategoryException cause =
                (ExposureSearchFunctionCategoryDefinitionByFunctionCategoryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<FunctionCategoryDefinitionDetailSearchResponse, ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError> result =
        client.async()
                .exposureUseDefinitions()
                .exposureSearchFunctionCategoryDefinitionByFunctionCategoryAsResult(
                        ExposureSearchFunctionCategoryDefinitionByFunctionCategoryRequest.builder()
                                .functionCategory("Adhesives and Sealants")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchFunctionCategoryDefinitionByFunctionCategoryException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.kt)</code> holding <code>[ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[FunctionCategoryDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/FunctionCategoryDefinitionDetailSearchResponse.kt), [ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchFunctionCategoryDefinitionByFunctionCategoryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ListPresenceKeywordDefinitionDetailSearchResponse&gt; exposureSearchListPresenceKeywordDefinitionByKeyword(ExposureSearchListPresenceKeywordDefinitionByKeywordRequest request)</code></summary>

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
    ListPresenceKeywordDefinitionDetailSearchResponse response = client.async()
            .exposureUseDefinitions()
            .exposureSearchListPresenceKeywordDefinitionByKeyword(
                    ExposureSearchListPresenceKeywordDefinitionByKeywordRequest.builder()
                            .keyword("Cosmetics")
                            .build())
            .join();
    // TODO: Handle 'response' of type ListPresenceKeywordDefinitionDetailSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchListPresenceKeywordDefinitionByKeywordException) {
        ExposureSearchListPresenceKeywordDefinitionByKeywordException cause =
                (ExposureSearchListPresenceKeywordDefinitionByKeywordException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ListPresenceKeywordDefinitionDetailSearchResponse, ExposureSearchListPresenceKeywordDefinitionByKeywordError> result =
        client.async()
                .exposureUseDefinitions()
                .exposureSearchListPresenceKeywordDefinitionByKeywordAsResult(
                        ExposureSearchListPresenceKeywordDefinitionByKeywordRequest.builder()
                                .keyword("Cosmetics")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchListPresenceKeywordDefinitionByKeywordException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceKeywordDefinitionByKeywordError.kt)</code> holding <code>[ExposureSearchListPresenceKeywordDefinitionByKeywordError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceKeywordDefinitionByKeywordError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ListPresenceKeywordDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ListPresenceKeywordDefinitionDetailSearchResponse.kt), [ExposureSearchListPresenceKeywordDefinitionByKeywordError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchListPresenceKeywordDefinitionByKeywordError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PucDefinitionDetailSearchResponse&gt; exposureSearchPucDefinitionByPucShort(ExposureSearchPucDefinitionByPucShortRequest request)</code></summary>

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
    PucDefinitionDetailSearchResponse response = client.async()
            .exposureUseDefinitions()
            .exposureSearchPucDefinitionByPucShort(
                    ExposureSearchPucDefinitionByPucShortRequest.builder()
                            .pucShort(
                                    "Arts, Crafts, and Office Supplies_art and craft supplies_paints and finishes")
                            .build())
            .join();
    // TODO: Handle 'response' of type PucDefinitionDetailSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchPucDefinitionByPucShortException) {
        ExposureSearchPucDefinitionByPucShortException cause =
                (ExposureSearchPucDefinitionByPucShortException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PucDefinitionDetailSearchResponse, ExposureSearchPucDefinitionByPucShortError> result =
        client.async()
                .exposureUseDefinitions()
                .exposureSearchPucDefinitionByPucShortAsResult(
                        ExposureSearchPucDefinitionByPucShortRequest.builder()
                                .pucShort(
                                        "Arts, Crafts, and Office Supplies_art and craft supplies_paints and finishes")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchPucDefinitionByPucShortException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPucDefinitionByPucShortError.kt)</code> holding <code>[ExposureSearchPucDefinitionByPucShortError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPucDefinitionByPucShortError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[PucDefinitionDetailSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/PucDefinitionDetailSearchResponse.kt), [ExposureSearchPucDefinitionByPucShortError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchPucDefinitionByPucShortError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncExposureUseSummary

> Source: [AsyncExposureUseSummary](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncExposureUseSummary.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;UseSummaryResponse&gt;&gt; exposureSearchUseSummaryByCichemId(ExposureSearchUseSummaryByCichemIdRequest request)</code></summary>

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
    List<UseSummaryResponse> response = client.async()
            .exposureUseSummary()
            .exposureSearchUseSummaryByCichemId(ExposureSearchUseSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM000225292")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<UseSummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof ExposureSearchUseSummaryByCichemIdException) {
        ExposureSearchUseSummaryByCichemIdException cause =
                (ExposureSearchUseSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<UseSummaryResponse>, ExposureSearchUseSummaryByCichemIdError> result = client.async()
        .exposureUseSummary()
        .exposureSearchUseSummaryByCichemIdAsResult(
                ExposureSearchUseSummaryByCichemIdRequest.builder()
                        .cichemId("CICHEM000225292")
                        .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ExposureSearchUseSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchUseSummaryByCichemIdError.kt)</code> holding <code>[ExposureSearchUseSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchUseSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[UseSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/UseSummaryResponse.kt)&gt;, [ExposureSearchUseSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/ExposureSearchUseSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardAssayAnnotation

> Source: [AsyncHazardAssayAnnotation](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssayAnnotation.kt)

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationListResponse&gt; hazardListAssayAnnotation(HazardListAssayAnnotationRequest request)</code></summary>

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
    AssayAnnotationListResponse response = client.async()
            .hazardAssayAnnotation()
            .hazardListAssayAnnotation(HazardListAssayAnnotationRequest.builder()
                    .limit(1000)
                    .build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListAssayAnnotationException) {
        HazardListAssayAnnotationException cause =
                (HazardListAssayAnnotationException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationListResponse, HazardListAssayAnnotationError> result = client.async()
        .hazardAssayAnnotation()
        .hazardListAssayAnnotationAsResult(HazardListAssayAnnotationRequest.builder()
                .limit(1000)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListAssayAnnotationException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayAnnotationError.kt)</code> holding <code>[HazardListAssayAnnotationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayAnnotationError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationListResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationListResponse.kt), [HazardListAssayAnnotationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayAnnotationError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayListListResponse&gt; hazardListAssayList(HazardListAssayListRequest request)</code></summary>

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
    AssayListListResponse response = client.async()
            .hazardAssayAnnotation()
            .hazardListAssayList(HazardListAssayListRequest.builder().limit(1000).build())
            .join();
    // TODO: Handle 'response' of type AssayListListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListAssayListException) {
        HazardListAssayListException cause = (HazardListAssayListException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListListResponse, HazardListAssayListError> result = client.async()
        .hazardAssayAnnotation()
        .hazardListAssayListAsResult(HazardListAssayListRequest.builder().limit(1000).build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayListError.kt)</code> holding <code>[HazardListAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayListError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayListListResponse.kt), [HazardListAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssayListError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationSearchResponse&gt; hazardSearchAssayAnnotationByAeid(HazardSearchAssayAnnotationByAeidRequest request)</code></summary>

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
    AssayAnnotationSearchResponse response = client.async()
            .hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByAeid(HazardSearchAssayAnnotationByAeidRequest.builder()
                    .aeid(2112)
                    .build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchAssayAnnotationByAeidException) {
        HazardSearchAssayAnnotationByAeidException cause =
                (HazardSearchAssayAnnotationByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByAeidError> result =
        client.async()
                .hazardAssayAnnotation()
                .hazardSearchAssayAnnotationByAeidAsResult(
                        HazardSearchAssayAnnotationByAeidRequest.builder().aeid(2112).build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchAssayAnnotationByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAeidError.kt)</code> holding <code>[HazardSearchAssayAnnotationByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationSearchResponse&gt; hazardSearchAssayAnnotationByAssayName(HazardSearchAssayAnnotationByAssayNameRequest request)</code></summary>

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
    AssayAnnotationSearchResponse response = client.async()
            .hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByAssayName(
                    HazardSearchAssayAnnotationByAssayNameRequest.builder()
                            .assayName("TOX21_AChE_Fluor_Antagonist")
                            .build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchAssayAnnotationByAssayNameException) {
        HazardSearchAssayAnnotationByAssayNameException cause =
                (HazardSearchAssayAnnotationByAssayNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByAssayNameError> result =
        client.async()
                .hazardAssayAnnotation()
                .hazardSearchAssayAnnotationByAssayNameAsResult(
                        HazardSearchAssayAnnotationByAssayNameRequest.builder()
                                .assayName("TOX21_AChE_Fluor_Antagonist")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchAssayAnnotationByAssayNameException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAssayNameError.kt)</code> holding <code>[HazardSearchAssayAnnotationByAssayNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAssayNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByAssayNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByAssayNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationSearchResponse&gt; hazardSearchAssayAnnotationByNcbiTaxonId(HazardSearchAssayAnnotationByNcbiTaxonIdRequest request)</code></summary>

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
    AssayAnnotationSearchResponse response = client.async()
            .hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByNcbiTaxonId(
                    HazardSearchAssayAnnotationByNcbiTaxonIdRequest.builder()
                            .ncbiTaxonId(9606)
                            .build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchAssayAnnotationByNcbiTaxonIdException) {
        HazardSearchAssayAnnotationByNcbiTaxonIdException cause =
                (HazardSearchAssayAnnotationByNcbiTaxonIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByNcbiTaxonIdError> result =
        client.async()
                .hazardAssayAnnotation()
                .hazardSearchAssayAnnotationByNcbiTaxonIdAsResult(
                        HazardSearchAssayAnnotationByNcbiTaxonIdRequest.builder()
                                .ncbiTaxonId(9606)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchAssayAnnotationByNcbiTaxonIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByNcbiTaxonIdError.kt)</code> holding <code>[HazardSearchAssayAnnotationByNcbiTaxonIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByNcbiTaxonIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByNcbiTaxonIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByNcbiTaxonIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationSearchResponse&gt; hazardSearchAssayAnnotationByOfficialSymbol(HazardSearchAssayAnnotationByOfficialSymbolRequest request)</code></summary>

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
    AssayAnnotationSearchResponse response = client.async()
            .hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByOfficialSymbol(
                    HazardSearchAssayAnnotationByOfficialSymbolRequest.builder()
                            .symbol("ACHE")
                            .build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchAssayAnnotationByOfficialSymbolException) {
        HazardSearchAssayAnnotationByOfficialSymbolException cause =
                (HazardSearchAssayAnnotationByOfficialSymbolException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByOfficialSymbolError> result =
        client.async()
                .hazardAssayAnnotation()
                .hazardSearchAssayAnnotationByOfficialSymbolAsResult(
                        HazardSearchAssayAnnotationByOfficialSymbolRequest.builder()
                                .symbol("ACHE")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchAssayAnnotationByOfficialSymbolException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByOfficialSymbolError.kt)</code> holding <code>[HazardSearchAssayAnnotationByOfficialSymbolError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByOfficialSymbolError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByOfficialSymbolError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByOfficialSymbolError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayAnnotationSearchResponse&gt; hazardSearchAssayAnnotationByTissue(HazardSearchAssayAnnotationByTissueRequest request)</code></summary>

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
    AssayAnnotationSearchResponse response = client.async()
            .hazardAssayAnnotation()
            .hazardSearchAssayAnnotationByTissue(
                    HazardSearchAssayAnnotationByTissueRequest.builder().tissue("bone").build())
            .join();
    // TODO: Handle 'response' of type AssayAnnotationSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchAssayAnnotationByTissueException) {
        HazardSearchAssayAnnotationByTissueException cause =
                (HazardSearchAssayAnnotationByTissueException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayAnnotationSearchResponse, HazardSearchAssayAnnotationByTissueError> result =
        client.async()
                .hazardAssayAnnotation()
                .hazardSearchAssayAnnotationByTissueAsResult(
                        HazardSearchAssayAnnotationByTissueRequest.builder().tissue("bone").build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchAssayAnnotationByTissueException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByTissueError.kt)</code> holding <code>[HazardSearchAssayAnnotationByTissueError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByTissueError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayAnnotationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayAnnotationSearchResponse.kt), [HazardSearchAssayAnnotationByTissueError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayAnnotationByTissueError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayListSearchResponse&gt; hazardSearchAssayListByAeid(HazardSearchAssayListByAeidRequest request)</code></summary>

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
    AssayListSearchResponse response = client.async()
            .hazardAssayAnnotation()
            .hazardSearchAssayListByAeid(HazardSearchAssayListByAeidRequest.builder()
                    .aeid(1378)
                    .build())
            .join();
    // TODO: Handle 'response' of type AssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchAssayListByAeidException) {
        HazardSearchAssayListByAeidException cause =
                (HazardSearchAssayListByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListSearchResponse, HazardSearchAssayListByAeidError> result = client.async()
        .hazardAssayAnnotation()
        .hazardSearchAssayListByAeidAsResult(HazardSearchAssayListByAeidRequest.builder()
                .aeid(1378)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchAssayListByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByAeidError.kt)</code> holding <code>[HazardSearchAssayListByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayListSearchResponse.kt), [HazardSearchAssayListByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssayListSearchResponse&gt; hazardSearchAssayListByName(HazardSearchAssayListByNameRequest request)</code></summary>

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
    AssayListSearchResponse response = client.async()
            .hazardAssayAnnotation()
            .hazardSearchAssayListByName(HazardSearchAssayListByNameRequest.builder()
                    .name("Developmental Toxicity")
                    .build())
            .join();
    // TODO: Handle 'response' of type AssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchAssayListByNameException) {
        HazardSearchAssayListByNameException cause =
                (HazardSearchAssayListByNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssayListSearchResponse, HazardSearchAssayListByNameError> result = client.async()
        .hazardAssayAnnotation()
        .hazardSearchAssayListByNameAsResult(HazardSearchAssayListByNameRequest.builder()
                .name("Developmental Toxicity")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchAssayListByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByNameError.kt)</code> holding <code>[HazardSearchAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssayListSearchResponse.kt), [HazardSearchAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssayListByNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardAssayBioactivity

> Source: [AsyncHazardAssayBioactivity](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssayBioactivity.kt)

<details>
<summary><code>CompletableFuture&lt;BioactivityListResponse&gt; hazardListBioactivity(HazardListBioactivityRequest request)</code></summary>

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
    BioactivityListResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardListBioactivity(HazardListBioactivityRequest.builder().limit(1000).build())
            .join();
    // TODO: Handle 'response' of type BioactivityListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListBioactivityException) {
        HazardListBioactivityException cause = (HazardListBioactivityException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivityListResponse, HazardListBioactivityError> result = client.async()
        .hazardAssayBioactivity()
        .hazardListBioactivityAsResult(HazardListBioactivityRequest.builder().limit(1000).build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListBioactivityException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityError.kt)</code> holding <code>[HazardListBioactivityError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivityListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivityListResponse.kt), [HazardListBioactivityError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BioactivityAssayListListResponse&gt; hazardListBioactivityAssayList(HazardListBioactivityAssayListRequest request)</code></summary>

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
    BioactivityAssayListListResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardListBioactivityAssayList(HazardListBioactivityAssayListRequest.builder()
                    .limit(1000)
                    .build())
            .join();
    // TODO: Handle 'response' of type BioactivityAssayListListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListBioactivityAssayListException) {
        HazardListBioactivityAssayListException cause =
                (HazardListBioactivityAssayListException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivityAssayListListResponse, HazardListBioactivityAssayListError> result =
        client.async()
                .hazardAssayBioactivity()
                .hazardListBioactivityAssayListAsResult(
                        HazardListBioactivityAssayListRequest.builder().limit(1000).build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListBioactivityAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityAssayListError.kt)</code> holding <code>[HazardListBioactivityAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityAssayListError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivityAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivityAssayListListResponse.kt), [HazardListBioactivityAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivityAssayListError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BioactivitySummaryListResponse&gt; hazardListBioactivitySummary(HazardListBioactivitySummaryRequest request)</code></summary>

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
    BioactivitySummaryListResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardListBioactivitySummary(HazardListBioactivitySummaryRequest.builder()
                    .limit(1000)
                    .build())
            .join();
    // TODO: Handle 'response' of type BioactivitySummaryListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListBioactivitySummaryException) {
        HazardListBioactivitySummaryException cause =
                (HazardListBioactivitySummaryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySummaryListResponse, HazardListBioactivitySummaryError> result = client.async()
        .hazardAssayBioactivity()
        .hazardListBioactivitySummaryAsResult(HazardListBioactivitySummaryRequest.builder()
                .limit(1000)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListBioactivitySummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryError.kt)</code> holding <code>[HazardListBioactivitySummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySummaryListResponse.kt), [HazardListBioactivitySummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BioactivitySummaryAssayListListResponse&gt; hazardListBioactivitySummaryAssayList(HazardListBioactivitySummaryAssayListRequest request)</code></summary>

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
    BioactivitySummaryAssayListListResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardListBioactivitySummaryAssayList(
                    HazardListBioactivitySummaryAssayListRequest.builder().limit(1000).build())
            .join();
    // TODO: Handle 'response' of type BioactivitySummaryAssayListListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListBioactivitySummaryAssayListException) {
        HazardListBioactivitySummaryAssayListException cause =
                (HazardListBioactivitySummaryAssayListException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySummaryAssayListListResponse, HazardListBioactivitySummaryAssayListError> result =
        client.async()
                .hazardAssayBioactivity()
                .hazardListBioactivitySummaryAssayListAsResult(
                        HazardListBioactivitySummaryAssayListRequest.builder().limit(1000).build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListBioactivitySummaryAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryAssayListError.kt)</code> holding <code>[HazardListBioactivitySummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryAssayListError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySummaryAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySummaryAssayListListResponse.kt), [HazardListBioactivitySummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListBioactivitySummaryAssayListError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;MinimumBioactivityListResponse&gt; hazardListMinimumBioactivity(HazardListMinimumBioactivityRequest request)</code></summary>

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
    MinimumBioactivityListResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardListMinimumBioactivity(HazardListMinimumBioactivityRequest.builder()
                    .limit(1000)
                    .build())
            .join();
    // TODO: Handle 'response' of type MinimumBioactivityListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListMinimumBioactivityException) {
        HazardListMinimumBioactivityException cause =
                (HazardListMinimumBioactivityException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<MinimumBioactivityListResponse, HazardListMinimumBioactivityError> result = client.async()
        .hazardAssayBioactivity()
        .hazardListMinimumBioactivityAsResult(HazardListMinimumBioactivityRequest.builder()
                .limit(1000)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListMinimumBioactivityException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMinimumBioactivityError.kt)</code> holding <code>[HazardListMinimumBioactivityError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMinimumBioactivityError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[MinimumBioactivityListResponse](src/main/kotlin/com/chemicalinsightsapi/models/MinimumBioactivityListResponse.kt), [HazardListMinimumBioactivityError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMinimumBioactivityError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BioactivityAssayListProjectionResponse&gt; hazardSearchBioactivityAssayListByCichemId(HazardSearchBioactivityAssayListByCichemIdRequest request)</code></summary>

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
    BioactivityAssayListProjectionResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardSearchBioactivityAssayListByCichemId(
                    HazardSearchBioactivityAssayListByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .projection(BioactivityAssayListProjection.CIPHER_POTENCY_ASSAY_LIST)
                            .build())
            .join();
    // TODO: Handle 'response' of type BioactivityAssayListProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchBioactivityAssayListByCichemIdException) {
        HazardSearchBioactivityAssayListByCichemIdException cause =
                (HazardSearchBioactivityAssayListByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivityAssayListProjectionResponse, HazardSearchBioactivityAssayListByCichemIdError> result =
        client.async()
                .hazardAssayBioactivity()
                .hazardSearchBioactivityAssayListByCichemIdAsResult(
                        HazardSearchBioactivityAssayListByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .projection(
                                        BioactivityAssayListProjection.CIPHER_POTENCY_ASSAY_LIST)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchBioactivityAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityAssayListByCichemIdError.kt)</code> holding <code>[HazardSearchBioactivityAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivityAssayListProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivityAssayListProjectionResponse.kt), [HazardSearchBioactivityAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityAssayListByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BioactivitySearchResponse&gt; hazardSearchBioactivityByAeid(HazardSearchBioactivityByAeidRequest request)</code></summary>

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
    BioactivitySearchResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardSearchBioactivityByAeid(HazardSearchBioactivityByAeidRequest.builder()
                    .aeid(2112L)
                    .build())
            .join();
    // TODO: Handle 'response' of type BioactivitySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchBioactivityByAeidException) {
        HazardSearchBioactivityByAeidException cause =
                (HazardSearchBioactivityByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySearchResponse, HazardSearchBioactivityByAeidError> result = client.async()
        .hazardAssayBioactivity()
        .hazardSearchBioactivityByAeidAsResult(HazardSearchBioactivityByAeidRequest.builder()
                .aeid(2112L)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchBioactivityByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByAeidError.kt)</code> holding <code>[HazardSearchBioactivityByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/BioactivitySearchResponse.kt), [HazardSearchBioactivityByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BioactivityProjectionResponse&gt; hazardSearchBioactivityByCichemId(HazardSearchBioactivityByCichemIdRequest request)</code></summary>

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
    BioactivityProjectionResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardSearchBioactivityByCichemId(HazardSearchBioactivityByCichemIdRequest.builder()
                    .cichemId("CICHEM000201822")
                    .projection(BioactivityProjection.CIPHER_POTENCY_DETAILS)
                    .build())
            .join();
    // TODO: Handle 'response' of type BioactivityProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchBioactivityByCichemIdException) {
        HazardSearchBioactivityByCichemIdException cause =
                (HazardSearchBioactivityByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivityProjectionResponse, HazardSearchBioactivityByCichemIdError> result =
        client.async()
                .hazardAssayBioactivity()
                .hazardSearchBioactivityByCichemIdAsResult(
                        HazardSearchBioactivityByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .projection(BioactivityProjection.CIPHER_POTENCY_DETAILS)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchBioactivityByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByCichemIdError.kt)</code> holding <code>[HazardSearchBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivityProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivityProjectionResponse.kt), [HazardSearchBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivityByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BioactivitySummaryAssayListProjectionResponse&gt; hazardSearchBioactivitySummaryAssayListByCichemId(HazardSearchBioactivitySummaryAssayListByCichemIdRequest request)</code></summary>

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
    BioactivitySummaryAssayListProjectionResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardSearchBioactivitySummaryAssayListByCichemId(
                    HazardSearchBioactivitySummaryAssayListByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .projection(BioactivitySummaryAssayListProjection.CIPHER_LST_COV_HISTO)
                            .build())
            .join();
    // TODO: Handle 'response' of type BioactivitySummaryAssayListProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchBioactivitySummaryAssayListByCichemIdException) {
        HazardSearchBioactivitySummaryAssayListByCichemIdException cause =
                (HazardSearchBioactivitySummaryAssayListByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySummaryAssayListProjectionResponse, HazardSearchBioactivitySummaryAssayListByCichemIdError> result =
        client.async()
                .hazardAssayBioactivity()
                .hazardSearchBioactivitySummaryAssayListByCichemIdAsResult(
                        HazardSearchBioactivitySummaryAssayListByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .projection(
                                        BioactivitySummaryAssayListProjection.CIPHER_LST_COV_HISTO)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchBioactivitySummaryAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryAssayListByCichemIdError.kt)</code> holding <code>[HazardSearchBioactivitySummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySummaryAssayListProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivitySummaryAssayListProjectionResponse.kt), [HazardSearchBioactivitySummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryAssayListByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BioactivitySummaryProjectionResponse&gt; hazardSearchBioactivitySummaryByCichemId(HazardSearchBioactivitySummaryByCichemIdRequest request)</code></summary>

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
    BioactivitySummaryProjectionResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardSearchBioactivitySummaryByCichemId(
                    HazardSearchBioactivitySummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .projection(BioactivitySummaryProjection.CIPHER_TA_EXEC_SUM)
                            .build())
            .join();
    // TODO: Handle 'response' of type BioactivitySummaryProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchBioactivitySummaryByCichemIdException) {
        HazardSearchBioactivitySummaryByCichemIdException cause =
                (HazardSearchBioactivitySummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BioactivitySummaryProjectionResponse, HazardSearchBioactivitySummaryByCichemIdError> result =
        client.async()
                .hazardAssayBioactivity()
                .hazardSearchBioactivitySummaryByCichemIdAsResult(
                        HazardSearchBioactivitySummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .projection(BioactivitySummaryProjection.CIPHER_TA_EXEC_SUM)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchBioactivitySummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryByCichemIdError.kt)</code> holding <code>[HazardSearchBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[BioactivitySummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/BioactivitySummaryProjectionResponse.kt), [HazardSearchBioactivitySummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchBioactivitySummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;MinimumBioactivitySearchResponse&gt; hazardSearchMinimumBioactivityByCichemId(HazardSearchMinimumBioactivityByCichemIdRequest request)</code></summary>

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
    MinimumBioactivitySearchResponse response = client.async()
            .hazardAssayBioactivity()
            .hazardSearchMinimumBioactivityByCichemId(
                    HazardSearchMinimumBioactivityByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .build())
            .join();
    // TODO: Handle 'response' of type MinimumBioactivitySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchMinimumBioactivityByCichemIdException) {
        HazardSearchMinimumBioactivityByCichemIdException cause =
                (HazardSearchMinimumBioactivityByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<MinimumBioactivitySearchResponse, HazardSearchMinimumBioactivityByCichemIdError> result =
        client.async()
                .hazardAssayBioactivity()
                .hazardSearchMinimumBioactivityByCichemIdAsResult(
                        HazardSearchMinimumBioactivityByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchMinimumBioactivityByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMinimumBioactivityByCichemIdError.kt)</code> holding <code>[HazardSearchMinimumBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMinimumBioactivityByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[MinimumBioactivitySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/MinimumBioactivitySearchResponse.kt), [HazardSearchMinimumBioactivityByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMinimumBioactivityByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardAssayMc

> Source: [AsyncHazardAssayMc](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssayMc.kt)

<details>
<summary><code>CompletableFuture&lt;McAllDataListResponse&gt; hazardListMcAllData(HazardListMcAllDataRequest request)</code></summary>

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
    McAllDataListResponse response = client.async()
            .hazardAssayMc()
            .hazardListMcAllData(HazardListMcAllDataRequest.builder().limit(1000).build())
            .join();
    // TODO: Handle 'response' of type McAllDataListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListMcAllDataException) {
        HazardListMcAllDataException cause = (HazardListMcAllDataException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataListResponse, HazardListMcAllDataError> result = client.async()
        .hazardAssayMc()
        .hazardListMcAllDataAsResult(HazardListMcAllDataRequest.builder().limit(1000).build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListMcAllDataException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcAllDataError.kt)</code> holding <code>[HazardListMcAllDataError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcAllDataError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McAllDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/McAllDataListResponse.kt), [HazardListMcAllDataError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcAllDataError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McRepresentativeSampleListResponse&gt; hazardListMcRepresentativeSample(HazardListMcRepresentativeSampleRequest request)</code></summary>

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
    McRepresentativeSampleListResponse response = client.async()
            .hazardAssayMc()
            .hazardListMcRepresentativeSample(HazardListMcRepresentativeSampleRequest.builder()
                    .limit(1000)
                    .build())
            .join();
    // TODO: Handle 'response' of type McRepresentativeSampleListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListMcRepresentativeSampleException) {
        HazardListMcRepresentativeSampleException cause =
                (HazardListMcRepresentativeSampleException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McRepresentativeSampleListResponse, HazardListMcRepresentativeSampleError> result =
        client.async()
                .hazardAssayMc()
                .hazardListMcRepresentativeSampleAsResult(
                        HazardListMcRepresentativeSampleRequest.builder().limit(1000).build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListMcRepresentativeSampleException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcRepresentativeSampleError.kt)</code> holding <code>[HazardListMcRepresentativeSampleError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcRepresentativeSampleError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McRepresentativeSampleListResponse](src/main/kotlin/com/chemicalinsightsapi/models/McRepresentativeSampleListResponse.kt), [HazardListMcRepresentativeSampleError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcRepresentativeSampleError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McSummaryProjectionResponse&gt; hazardListMcSummary(HazardListMcSummaryRequest request)</code></summary>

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
    McSummaryProjectionResponse response = client.async()
            .hazardAssayMc()
            .hazardListMcSummary(HazardListMcSummaryRequest.builder()
                    .projection(McSummaryProjection.CIPHER_MC_SUM_MED_AC50)
                    .limit(1000)
                    .build())
            .join();
    // TODO: Handle 'response' of type McSummaryProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListMcSummaryException) {
        HazardListMcSummaryException cause = (HazardListMcSummaryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryProjectionResponse, HazardListMcSummaryError> result = client.async()
        .hazardAssayMc()
        .hazardListMcSummaryAsResult(HazardListMcSummaryRequest.builder()
                .projection(McSummaryProjection.CIPHER_MC_SUM_MED_AC50)
                .limit(1000)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListMcSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryError.kt)</code> holding <code>[HazardListMcSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/McSummaryProjectionResponse.kt), [HazardListMcSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McSummaryAssayListListResponse&gt; hazardListMcSummaryAssayList(HazardListMcSummaryAssayListRequest request)</code></summary>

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
    McSummaryAssayListListResponse response = client.async()
            .hazardAssayMc()
            .hazardListMcSummaryAssayList(HazardListMcSummaryAssayListRequest.builder()
                    .limit(1000)
                    .build())
            .join();
    // TODO: Handle 'response' of type McSummaryAssayListListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListMcSummaryAssayListException) {
        HazardListMcSummaryAssayListException cause =
                (HazardListMcSummaryAssayListException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryAssayListListResponse, HazardListMcSummaryAssayListError> result = client.async()
        .hazardAssayMc()
        .hazardListMcSummaryAssayListAsResult(HazardListMcSummaryAssayListRequest.builder()
                .limit(1000)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListMcSummaryAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryAssayListError.kt)</code> holding <code>[HazardListMcSummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryAssayListError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListListResponse.kt), [HazardListMcSummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListMcSummaryAssayListError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McAllDataSearchResponse&gt; hazardSearchMcAllDataByAeid(HazardSearchMcAllDataByAeidRequest request)</code></summary>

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
    McAllDataSearchResponse response = client.async()
            .hazardAssayMc()
            .hazardSearchMcAllDataByAeid(HazardSearchMcAllDataByAeidRequest.builder()
                    .aeid(1378L)
                    .build())
            .join();
    // TODO: Handle 'response' of type McAllDataSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchMcAllDataByAeidException) {
        HazardSearchMcAllDataByAeidException cause =
                (HazardSearchMcAllDataByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataSearchResponse, HazardSearchMcAllDataByAeidError> result = client.async()
        .hazardAssayMc()
        .hazardSearchMcAllDataByAeidAsResult(HazardSearchMcAllDataByAeidRequest.builder()
                .aeid(1378L)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchMcAllDataByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByAeidError.kt)</code> holding <code>[HazardSearchMcAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McAllDataSearchResponse.kt), [HazardSearchMcAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McAllDataSearchResponse&gt; hazardSearchMcAllDataByCichemId(HazardSearchMcAllDataByCichemIdRequest request)</code></summary>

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
    McAllDataSearchResponse response = client.async()
            .hazardAssayMc()
            .hazardSearchMcAllDataByCichemId(HazardSearchMcAllDataByCichemIdRequest.builder()
                    .cichemId("CICHEM000201822")
                    .build())
            .join();
    // TODO: Handle 'response' of type McAllDataSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchMcAllDataByCichemIdException) {
        HazardSearchMcAllDataByCichemIdException cause =
                (HazardSearchMcAllDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McAllDataSearchResponse, HazardSearchMcAllDataByCichemIdError> result = client.async()
        .hazardAssayMc()
        .hazardSearchMcAllDataByCichemIdAsResult(HazardSearchMcAllDataByCichemIdRequest.builder()
                .cichemId("CICHEM000201822")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchMcAllDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByCichemIdError.kt)</code> holding <code>[HazardSearchMcAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McAllDataSearchResponse.kt), [HazardSearchMcAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcAllDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McRepresentativeSampleSearchResponse&gt; hazardSearchMcRepresentativeSampleByAeid(HazardSearchMcRepresentativeSampleByAeidRequest request)</code></summary>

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
    McRepresentativeSampleSearchResponse response = client.async()
            .hazardAssayMc()
            .hazardSearchMcRepresentativeSampleByAeid(
                    HazardSearchMcRepresentativeSampleByAeidRequest.builder().aeid(1378L).build())
            .join();
    // TODO: Handle 'response' of type McRepresentativeSampleSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchMcRepresentativeSampleByAeidException) {
        HazardSearchMcRepresentativeSampleByAeidException cause =
                (HazardSearchMcRepresentativeSampleByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McRepresentativeSampleSearchResponse, HazardSearchMcRepresentativeSampleByAeidError> result =
        client.async()
                .hazardAssayMc()
                .hazardSearchMcRepresentativeSampleByAeidAsResult(
                        HazardSearchMcRepresentativeSampleByAeidRequest.builder()
                                .aeid(1378L)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchMcRepresentativeSampleByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByAeidError.kt)</code> holding <code>[HazardSearchMcRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McRepresentativeSampleSearchResponse.kt), [HazardSearchMcRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McRepresentativeSampleProjectionResponse&gt; hazardSearchMcRepresentativeSampleByCichemId(HazardSearchMcRepresentativeSampleByCichemIdRequest request)</code></summary>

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
    McRepresentativeSampleProjectionResponse response = client.async()
            .hazardAssayMc()
            .hazardSearchMcRepresentativeSampleByCichemId(
                    HazardSearchMcRepresentativeSampleByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .projection(McRepresentativeSampleProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type McRepresentativeSampleProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchMcRepresentativeSampleByCichemIdException) {
        HazardSearchMcRepresentativeSampleByCichemIdException cause =
                (HazardSearchMcRepresentativeSampleByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McRepresentativeSampleProjectionResponse, HazardSearchMcRepresentativeSampleByCichemIdError> result =
        client.async()
                .hazardAssayMc()
                .hazardSearchMcRepresentativeSampleByCichemIdAsResult(
                        HazardSearchMcRepresentativeSampleByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .projection(McRepresentativeSampleProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchMcRepresentativeSampleByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByCichemIdError.kt)</code> holding <code>[HazardSearchMcRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McRepresentativeSampleProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/McRepresentativeSampleProjectionResponse.kt), [HazardSearchMcRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcRepresentativeSampleByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McSummaryAssayListSearchResponse&gt; hazardSearchMcSummaryAssayListByCichemId(HazardSearchMcSummaryAssayListByCichemIdRequest request)</code></summary>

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
    McSummaryAssayListSearchResponse response = client.async()
            .hazardAssayMc()
            .hazardSearchMcSummaryAssayListByCichemId(
                    HazardSearchMcSummaryAssayListByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .build())
            .join();
    // TODO: Handle 'response' of type McSummaryAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchMcSummaryAssayListByCichemIdException) {
        HazardSearchMcSummaryAssayListByCichemIdException cause =
                (HazardSearchMcSummaryAssayListByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByCichemIdError> result =
        client.async()
                .hazardAssayMc()
                .hazardSearchMcSummaryAssayListByCichemIdAsResult(
                        HazardSearchMcSummaryAssayListByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchMcSummaryAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByCichemIdError.kt)</code> holding <code>[HazardSearchMcSummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt), [HazardSearchMcSummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McSummaryAssayListSearchResponse&gt; hazardSearchMcSummaryAssayListById(HazardSearchMcSummaryAssayListByIdRequest request)</code></summary>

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
    McSummaryAssayListSearchResponse response = client.async()
            .hazardAssayMc()
            .hazardSearchMcSummaryAssayListById(HazardSearchMcSummaryAssayListByIdRequest.builder()
                    .assayListId(158)
                    .build())
            .join();
    // TODO: Handle 'response' of type McSummaryAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchMcSummaryAssayListByIdException) {
        HazardSearchMcSummaryAssayListByIdException cause =
                (HazardSearchMcSummaryAssayListByIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByIdError> result =
        client.async()
                .hazardAssayMc()
                .hazardSearchMcSummaryAssayListByIdAsResult(
                        HazardSearchMcSummaryAssayListByIdRequest.builder()
                                .assayListId(158)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchMcSummaryAssayListByIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByIdError.kt)</code> holding <code>[HazardSearchMcSummaryAssayListByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt), [HazardSearchMcSummaryAssayListByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McSummaryAssayListSearchResponse&gt; hazardSearchMcSummaryAssayListByName(HazardSearchMcSummaryAssayListByNameRequest request)</code></summary>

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
    McSummaryAssayListSearchResponse response = client.async()
            .hazardAssayMc()
            .hazardSearchMcSummaryAssayListByName(
                    HazardSearchMcSummaryAssayListByNameRequest.builder()
                            .assayListName("Cardiotoxicity")
                            .build())
            .join();
    // TODO: Handle 'response' of type McSummaryAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchMcSummaryAssayListByNameException) {
        HazardSearchMcSummaryAssayListByNameException cause =
                (HazardSearchMcSummaryAssayListByNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummaryAssayListSearchResponse, HazardSearchMcSummaryAssayListByNameError> result =
        client.async()
                .hazardAssayMc()
                .hazardSearchMcSummaryAssayListByNameAsResult(
                        HazardSearchMcSummaryAssayListByNameRequest.builder()
                                .assayListName("Cardiotoxicity")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchMcSummaryAssayListByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByNameError.kt)</code> holding <code>[HazardSearchMcSummaryAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummaryAssayListSearchResponse.kt), [HazardSearchMcSummaryAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryAssayListByNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;McSummarySearchResponse&gt; hazardSearchMcSummaryByCichemId(HazardSearchMcSummaryByCichemIdRequest request)</code></summary>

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
    McSummarySearchResponse response = client.async()
            .hazardAssayMc()
            .hazardSearchMcSummaryByCichemId(HazardSearchMcSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM000201822")
                    .build())
            .join();
    // TODO: Handle 'response' of type McSummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchMcSummaryByCichemIdException) {
        HazardSearchMcSummaryByCichemIdException cause =
                (HazardSearchMcSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<McSummarySearchResponse, HazardSearchMcSummaryByCichemIdError> result = client.async()
        .hazardAssayMc()
        .hazardSearchMcSummaryByCichemIdAsResult(HazardSearchMcSummaryByCichemIdRequest.builder()
                .cichemId("CICHEM000201822")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchMcSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryByCichemIdError.kt)</code> holding <code>[HazardSearchMcSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[McSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/McSummarySearchResponse.kt), [HazardSearchMcSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchMcSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardAssaySc

> Source: [AsyncHazardAssaySc](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssaySc.kt)

<details>
<summary><code>CompletableFuture&lt;ScAllDataListResponse&gt; hazardListScAllData(HazardListScAllDataRequest request)</code></summary>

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
    ScAllDataListResponse response = client.async()
            .hazardAssaySc()
            .hazardListScAllData(HazardListScAllDataRequest.builder().limit(1000).build())
            .join();
    // TODO: Handle 'response' of type ScAllDataListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListScAllDataException) {
        HazardListScAllDataException cause = (HazardListScAllDataException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataListResponse, HazardListScAllDataError> result = client.async()
        .hazardAssaySc()
        .hazardListScAllDataAsResult(HazardListScAllDataRequest.builder().limit(1000).build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListScAllDataException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScAllDataError.kt)</code> holding <code>[HazardListScAllDataError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScAllDataError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScAllDataListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataListResponse.kt), [HazardListScAllDataError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScAllDataError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScRepresentativeSampleListResponse&gt; hazardListScRepresentativeSample(HazardListScRepresentativeSampleRequest request)</code></summary>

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
    ScRepresentativeSampleListResponse response = client.async()
            .hazardAssaySc()
            .hazardListScRepresentativeSample(HazardListScRepresentativeSampleRequest.builder()
                    .limit(1000)
                    .build())
            .join();
    // TODO: Handle 'response' of type ScRepresentativeSampleListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListScRepresentativeSampleException) {
        HazardListScRepresentativeSampleException cause =
                (HazardListScRepresentativeSampleException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleListResponse, HazardListScRepresentativeSampleError> result =
        client.async()
                .hazardAssaySc()
                .hazardListScRepresentativeSampleAsResult(
                        HazardListScRepresentativeSampleRequest.builder().limit(1000).build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListScRepresentativeSampleException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScRepresentativeSampleError.kt)</code> holding <code>[HazardListScRepresentativeSampleError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScRepresentativeSampleError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleListResponse.kt), [HazardListScRepresentativeSampleError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScRepresentativeSampleError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScSummaryListResponse&gt; hazardListScSummary(HazardListScSummaryRequest request)</code></summary>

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
    ScSummaryListResponse response = client.async()
            .hazardAssaySc()
            .hazardListScSummary(HazardListScSummaryRequest.builder().limit(1000).build())
            .join();
    // TODO: Handle 'response' of type ScSummaryListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListScSummaryException) {
        HazardListScSummaryException cause = (HazardListScSummaryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryListResponse, HazardListScSummaryError> result = client.async()
        .hazardAssaySc()
        .hazardListScSummaryAsResult(HazardListScSummaryRequest.builder().limit(1000).build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListScSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryError.kt)</code> holding <code>[HazardListScSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryListResponse.kt), [HazardListScSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScSummaryAssayListListResponse&gt; hazardListScSummaryAssayList(HazardListScSummaryAssayListRequest request)</code></summary>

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
    ScSummaryAssayListListResponse response = client.async()
            .hazardAssaySc()
            .hazardListScSummaryAssayList(HazardListScSummaryAssayListRequest.builder()
                    .limit(1000)
                    .build())
            .join();
    // TODO: Handle 'response' of type ScSummaryAssayListListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListScSummaryAssayListException) {
        HazardListScSummaryAssayListException cause =
                (HazardListScSummaryAssayListException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryAssayListListResponse, HazardListScSummaryAssayListError> result = client.async()
        .hazardAssaySc()
        .hazardListScSummaryAssayListAsResult(HazardListScSummaryAssayListRequest.builder()
                .limit(1000)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListScSummaryAssayListException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryAssayListError.kt)</code> holding <code>[HazardListScSummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryAssayListError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryAssayListListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListListResponse.kt), [HazardListScSummaryAssayListError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListScSummaryAssayListError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScAllDataSearchResponse&gt; hazardSearchScAllDataByAeid(HazardSearchScAllDataByAeidRequest request)</code></summary>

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
    ScAllDataSearchResponse response = client.async()
            .hazardAssaySc()
            .hazardSearchScAllDataByAeid(HazardSearchScAllDataByAeidRequest.builder()
                    .aeid(69L)
                    .build())
            .join();
    // TODO: Handle 'response' of type ScAllDataSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchScAllDataByAeidException) {
        HazardSearchScAllDataByAeidException cause =
                (HazardSearchScAllDataByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataSearchResponse, HazardSearchScAllDataByAeidError> result = client.async()
        .hazardAssaySc()
        .hazardSearchScAllDataByAeidAsResult(HazardSearchScAllDataByAeidRequest.builder()
                .aeid(69L)
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchScAllDataByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByAeidError.kt)</code> holding <code>[HazardSearchScAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataSearchResponse.kt), [HazardSearchScAllDataByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScAllDataSearchResponse&gt; hazardSearchScAllDataByCichemId(HazardSearchScAllDataByCichemIdRequest request)</code></summary>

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
    ScAllDataSearchResponse response = client.async()
            .hazardAssaySc()
            .hazardSearchScAllDataByCichemId(HazardSearchScAllDataByCichemIdRequest.builder()
                    .cichemId("CICHEM000201822")
                    .build())
            .join();
    // TODO: Handle 'response' of type ScAllDataSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchScAllDataByCichemIdException) {
        HazardSearchScAllDataByCichemIdException cause =
                (HazardSearchScAllDataByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScAllDataSearchResponse, HazardSearchScAllDataByCichemIdError> result = client.async()
        .hazardAssaySc()
        .hazardSearchScAllDataByCichemIdAsResult(HazardSearchScAllDataByCichemIdRequest.builder()
                .cichemId("CICHEM000201822")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchScAllDataByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByCichemIdError.kt)</code> holding <code>[HazardSearchScAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScAllDataSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScAllDataSearchResponse.kt), [HazardSearchScAllDataByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScAllDataByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScRepresentativeSampleSearchResponse&gt; hazardSearchScRepresentativeSampleByAeid(HazardSearchScRepresentativeSampleByAeidRequest request)</code></summary>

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
    ScRepresentativeSampleSearchResponse response = client.async()
            .hazardAssaySc()
            .hazardSearchScRepresentativeSampleByAeid(
                    HazardSearchScRepresentativeSampleByAeidRequest.builder().aeid(63L).build())
            .join();
    // TODO: Handle 'response' of type ScRepresentativeSampleSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchScRepresentativeSampleByAeidException) {
        HazardSearchScRepresentativeSampleByAeidException cause =
                (HazardSearchScRepresentativeSampleByAeidException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleSearchResponse, HazardSearchScRepresentativeSampleByAeidError> result =
        client.async()
                .hazardAssaySc()
                .hazardSearchScRepresentativeSampleByAeidAsResult(
                        HazardSearchScRepresentativeSampleByAeidRequest.builder().aeid(63L).build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchScRepresentativeSampleByAeidException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByAeidError.kt)</code> holding <code>[HazardSearchScRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByAeidError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleSearchResponse.kt), [HazardSearchScRepresentativeSampleByAeidError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByAeidError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScRepresentativeSampleSearchResponse&gt; hazardSearchScRepresentativeSampleByCichemId(HazardSearchScRepresentativeSampleByCichemIdRequest request)</code></summary>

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
    ScRepresentativeSampleSearchResponse response = client.async()
            .hazardAssaySc()
            .hazardSearchScRepresentativeSampleByCichemId(
                    HazardSearchScRepresentativeSampleByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .build())
            .join();
    // TODO: Handle 'response' of type ScRepresentativeSampleSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchScRepresentativeSampleByCichemIdException) {
        HazardSearchScRepresentativeSampleByCichemIdException cause =
                (HazardSearchScRepresentativeSampleByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScRepresentativeSampleSearchResponse, HazardSearchScRepresentativeSampleByCichemIdError> result =
        client.async()
                .hazardAssaySc()
                .hazardSearchScRepresentativeSampleByCichemIdAsResult(
                        HazardSearchScRepresentativeSampleByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchScRepresentativeSampleByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByCichemIdError.kt)</code> holding <code>[HazardSearchScRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScRepresentativeSampleSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScRepresentativeSampleSearchResponse.kt), [HazardSearchScRepresentativeSampleByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScRepresentativeSampleByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScSummaryAssayListSearchResponse&gt; hazardSearchScSummaryAssayListByCichemId(HazardSearchScSummaryAssayListByCichemIdRequest request)</code></summary>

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
    ScSummaryAssayListSearchResponse response = client.async()
            .hazardAssaySc()
            .hazardSearchScSummaryAssayListByCichemId(
                    HazardSearchScSummaryAssayListByCichemIdRequest.builder()
                            .cichemId("CICHEM000201822")
                            .build())
            .join();
    // TODO: Handle 'response' of type ScSummaryAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchScSummaryAssayListByCichemIdException) {
        HazardSearchScSummaryAssayListByCichemIdException cause =
                (HazardSearchScSummaryAssayListByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByCichemIdError> result =
        client.async()
                .hazardAssaySc()
                .hazardSearchScSummaryAssayListByCichemIdAsResult(
                        HazardSearchScSummaryAssayListByCichemIdRequest.builder()
                                .cichemId("CICHEM000201822")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchScSummaryAssayListByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByCichemIdError.kt)</code> holding <code>[HazardSearchScSummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt), [HazardSearchScSummaryAssayListByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScSummaryAssayListSearchResponse&gt; hazardSearchScSummaryAssayListById(HazardSearchScSummaryAssayListByIdRequest request)</code></summary>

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
    ScSummaryAssayListSearchResponse response = client.async()
            .hazardAssaySc()
            .hazardSearchScSummaryAssayListById(HazardSearchScSummaryAssayListByIdRequest.builder()
                    .assayListId(151)
                    .build())
            .join();
    // TODO: Handle 'response' of type ScSummaryAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchScSummaryAssayListByIdException) {
        HazardSearchScSummaryAssayListByIdException cause =
                (HazardSearchScSummaryAssayListByIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByIdError> result =
        client.async()
                .hazardAssaySc()
                .hazardSearchScSummaryAssayListByIdAsResult(
                        HazardSearchScSummaryAssayListByIdRequest.builder()
                                .assayListId(151)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchScSummaryAssayListByIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByIdError.kt)</code> holding <code>[HazardSearchScSummaryAssayListByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt), [HazardSearchScSummaryAssayListByIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScSummaryAssayListSearchResponse&gt; hazardSearchScSummaryAssayListByName(HazardSearchScSummaryAssayListByNameRequest request)</code></summary>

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
    ScSummaryAssayListSearchResponse response = client.async()
            .hazardAssaySc()
            .hazardSearchScSummaryAssayListByName(
                    HazardSearchScSummaryAssayListByNameRequest.builder()
                            .assayListName("ToxCast ER")
                            .build())
            .join();
    // TODO: Handle 'response' of type ScSummaryAssayListSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchScSummaryAssayListByNameException) {
        HazardSearchScSummaryAssayListByNameException cause =
                (HazardSearchScSummaryAssayListByNameException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummaryAssayListSearchResponse, HazardSearchScSummaryAssayListByNameError> result =
        client.async()
                .hazardAssaySc()
                .hazardSearchScSummaryAssayListByNameAsResult(
                        HazardSearchScSummaryAssayListByNameRequest.builder()
                                .assayListName("ToxCast ER")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchScSummaryAssayListByNameException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByNameError.kt)</code> holding <code>[HazardSearchScSummaryAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByNameError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummaryAssayListSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummaryAssayListSearchResponse.kt), [HazardSearchScSummaryAssayListByNameError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryAssayListByNameError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ScSummarySearchResponse&gt; hazardSearchScSummaryByCichemId(HazardSearchScSummaryByCichemIdRequest request)</code></summary>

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
    ScSummarySearchResponse response = client.async()
            .hazardAssaySc()
            .hazardSearchScSummaryByCichemId(HazardSearchScSummaryByCichemIdRequest.builder()
                    .cichemId("CICHEM000201822")
                    .build())
            .join();
    // TODO: Handle 'response' of type ScSummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchScSummaryByCichemIdException) {
        HazardSearchScSummaryByCichemIdException cause =
                (HazardSearchScSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ScSummarySearchResponse, HazardSearchScSummaryByCichemIdError> result = client.async()
        .hazardAssaySc()
        .hazardSearchScSummaryByCichemIdAsResult(HazardSearchScSummaryByCichemIdRequest.builder()
                .cichemId("CICHEM000201822")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchScSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryByCichemIdError.kt)</code> holding <code>[HazardSearchScSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ScSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/ScSummarySearchResponse.kt), [HazardSearchScSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchScSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardAssessments

> Source: [AsyncHazardAssessments](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardAssessments.kt)

<details>
<summary><code>CompletableFuture&lt;AssessmentProjectionResponse&gt; hazardBatchSearchAssessmentByCichemId(HazardBatchSearchAssessmentByCichemIdRequest request)</code></summary>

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
    AssessmentProjectionResponse response = client.async()
            .hazardAssessments()
            .hazardBatchSearchAssessmentByCichemId(
                    HazardBatchSearchAssessmentByCichemIdRequest.builder()
                            .body(AssessmentBatchByCichemIdRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type AssessmentProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchAssessmentByCichemIdException) {
        HazardBatchSearchAssessmentByCichemIdException cause =
                (HazardBatchSearchAssessmentByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssessmentProjectionResponse, HazardBatchSearchAssessmentByCichemIdError> result =
        client.async()
                .hazardAssessments()
                .hazardBatchSearchAssessmentByCichemIdAsResult(
                        HazardBatchSearchAssessmentByCichemIdRequest.builder()
                                .body(AssessmentBatchByCichemIdRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchAssessmentByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchAssessmentByCichemIdError.kt)</code> holding <code>[HazardBatchSearchAssessmentByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchAssessmentByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssessmentProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/AssessmentProjectionResponse.kt), [HazardBatchSearchAssessmentByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchAssessmentByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CarcinogenicClassificationSearchResponse&gt; hazardBatchSearchCarcinogenicClassificationByCichemId(HazardBatchSearchCarcinogenicClassificationByCichemIdRequest request)</code></summary>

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
    CarcinogenicClassificationSearchResponse response = client.async()
            .hazardAssessments()
            .hazardBatchSearchCarcinogenicClassificationByCichemId(
                    HazardBatchSearchCarcinogenicClassificationByCichemIdRequest.builder()
                            .body(CarcinogenicClassificationBatchByCichemIdRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type CarcinogenicClassificationSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchCarcinogenicClassificationByCichemIdException) {
        HazardBatchSearchCarcinogenicClassificationByCichemIdException cause =
                (HazardBatchSearchCarcinogenicClassificationByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationSearchResponse, HazardBatchSearchCarcinogenicClassificationByCichemIdError> result =
        client.async()
                .hazardAssessments()
                .hazardBatchSearchCarcinogenicClassificationByCichemIdAsResult(
                        HazardBatchSearchCarcinogenicClassificationByCichemIdRequest.builder()
                                .body(CarcinogenicClassificationBatchByCichemIdRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchCarcinogenicClassificationByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchCarcinogenicClassificationByCichemIdError.kt)</code> holding <code>[HazardBatchSearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchCarcinogenicClassificationByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationSearchResponse.kt), [HazardBatchSearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchCarcinogenicClassificationByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssessmentListResponse&gt; hazardListAssessment(HazardListAssessmentRequest request)</code></summary>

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
    AssessmentListResponse response = client.async()
            .hazardAssessments()
            .hazardListAssessment(HazardListAssessmentRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type AssessmentListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListAssessmentException) {
        HazardListAssessmentException cause = (HazardListAssessmentException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssessmentListResponse, HazardListAssessmentError> result = client.async()
        .hazardAssessments()
        .hazardListAssessmentAsResult(HazardListAssessmentRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListAssessmentException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssessmentError.kt)</code> holding <code>[HazardListAssessmentError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssessmentError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssessmentListResponse](src/main/kotlin/com/chemicalinsightsapi/models/AssessmentListResponse.kt), [HazardListAssessmentError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListAssessmentError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CarcinogenicClassificationListResponse&gt; hazardListCarcinogenicClassification(HazardListCarcinogenicClassificationRequest request)</code></summary>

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
    CarcinogenicClassificationListResponse response = client.async()
            .hazardAssessments()
            .hazardListCarcinogenicClassification(
                    HazardListCarcinogenicClassificationRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type CarcinogenicClassificationListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListCarcinogenicClassificationException) {
        HazardListCarcinogenicClassificationException cause =
                (HazardListCarcinogenicClassificationException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationListResponse, HazardListCarcinogenicClassificationError> result =
        client.async()
                .hazardAssessments()
                .hazardListCarcinogenicClassificationAsResult(
                        HazardListCarcinogenicClassificationRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListCarcinogenicClassificationException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListCarcinogenicClassificationError.kt)</code> holding <code>[HazardListCarcinogenicClassificationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListCarcinogenicClassificationError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationListResponse](src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationListResponse.kt), [HazardListCarcinogenicClassificationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListCarcinogenicClassificationError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;AssessmentProjectionResponse&gt; hazardSearchAssessmentByCichemId(HazardSearchAssessmentByCichemIdRequest request)</code></summary>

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
    AssessmentProjectionResponse response = client.async()
            .hazardAssessments()
            .hazardSearchAssessmentByCichemId(HazardSearchAssessmentByCichemIdRequest.builder()
                    .cichemId("CICHEM000242008")
                    .build())
            .join();
    // TODO: Handle 'response' of type AssessmentProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchAssessmentByCichemIdException) {
        HazardSearchAssessmentByCichemIdException cause =
                (HazardSearchAssessmentByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<AssessmentProjectionResponse, HazardSearchAssessmentByCichemIdError> result =
        client.async()
                .hazardAssessments()
                .hazardSearchAssessmentByCichemIdAsResult(
                        HazardSearchAssessmentByCichemIdRequest.builder()
                                .cichemId("CICHEM000242008")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchAssessmentByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssessmentByCichemIdError.kt)</code> holding <code>[HazardSearchAssessmentByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssessmentByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[AssessmentProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/AssessmentProjectionResponse.kt), [HazardSearchAssessmentByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchAssessmentByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CarcinogenicClassificationSearchResponse&gt; hazardSearchCarcinogenicClassificationByCichemId(HazardSearchCarcinogenicClassificationByCichemIdRequest request)</code></summary>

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
    CarcinogenicClassificationSearchResponse response = client.async()
            .hazardAssessments()
            .hazardSearchCarcinogenicClassificationByCichemId(
                    HazardSearchCarcinogenicClassificationByCichemIdRequest.builder()
                            .cichemId("CICHEM000215970")
                            .build())
            .join();
    // TODO: Handle 'response' of type CarcinogenicClassificationSearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchCarcinogenicClassificationByCichemIdException) {
        HazardSearchCarcinogenicClassificationByCichemIdException cause =
                (HazardSearchCarcinogenicClassificationByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CarcinogenicClassificationSearchResponse, HazardSearchCarcinogenicClassificationByCichemIdError> result =
        client.async()
                .hazardAssessments()
                .hazardSearchCarcinogenicClassificationByCichemIdAsResult(
                        HazardSearchCarcinogenicClassificationByCichemIdRequest.builder()
                                .cichemId("CICHEM000215970")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchCarcinogenicClassificationByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchCarcinogenicClassificationByCichemIdError.kt)</code> holding <code>[HazardSearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchCarcinogenicClassificationByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[CarcinogenicClassificationSearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/CarcinogenicClassificationSearchResponse.kt), [HazardSearchCarcinogenicClassificationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchCarcinogenicClassificationByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardHtpp

> Source: [AsyncHazardHtpp](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardHtpp.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;HtppCategoryResponse&gt;&gt; hazardBatchSearchHtppCategoryByCichemId(HazardBatchSearchHtppCategoryByCichemIdRequest request)</code></summary>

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
    List<HtppCategoryResponse> response = client.async()
            .hazardHtpp()
            .hazardBatchSearchHtppCategoryByCichemId(
                    HazardBatchSearchHtppCategoryByCichemIdRequest.builder()
                            .body(HtppCategoryBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type List<HtppCategoryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchHtppCategoryByCichemIdException) {
        HazardBatchSearchHtppCategoryByCichemIdException cause =
                (HazardBatchSearchHtppCategoryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppCategoryResponse>, HazardBatchSearchHtppCategoryByCichemIdError> result =
        client.async()
                .hazardHtpp()
                .hazardBatchSearchHtppCategoryByCichemIdAsResult(
                        HazardBatchSearchHtppCategoryByCichemIdRequest.builder()
                                .body(HtppCategoryBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchHtppCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppCategoryByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppCategoryResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryResponse.kt)&gt;, [HazardBatchSearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppCategoryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HtppFeatureProjectionResponse&gt;&gt; hazardBatchSearchHtppFeatureByCichemId(HazardBatchSearchHtppFeatureByCichemIdRequest request)</code></summary>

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
    List<HtppFeatureProjectionResponse> response = client.async()
            .hazardHtpp()
            .hazardBatchSearchHtppFeatureByCichemId(
                    HazardBatchSearchHtppFeatureByCichemIdRequest.builder()
                            .body(HtppFeatureBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(HtppFeatureProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<HtppFeatureProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchHtppFeatureByCichemIdException) {
        HazardBatchSearchHtppFeatureByCichemIdException cause =
                (HazardBatchSearchHtppFeatureByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppFeatureProjectionResponse>, HazardBatchSearchHtppFeatureByCichemIdError> result =
        client.async()
                .hazardHtpp()
                .hazardBatchSearchHtppFeatureByCichemIdAsResult(
                        HazardBatchSearchHtppFeatureByCichemIdRequest.builder()
                                .body(HtppFeatureBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(HtppFeatureProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchHtppFeatureByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppFeatureByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHtppFeatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppFeatureByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppFeatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppFeatureProjectionResponse.kt)&gt;, [HazardBatchSearchHtppFeatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppFeatureByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HtppPodProjectionResponse&gt;&gt; hazardBatchSearchHtppPodByCichemId(HazardBatchSearchHtppPodByCichemIdRequest request)</code></summary>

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
    List<HtppPodProjectionResponse> response = client.async()
            .hazardHtpp()
            .hazardBatchSearchHtppPodByCichemId(HazardBatchSearchHtppPodByCichemIdRequest.builder()
                    .body(HtppPodBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                            .build())
                    .projection(HtppPodProjection.DETAIL)
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HtppPodProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchHtppPodByCichemIdException) {
        HazardBatchSearchHtppPodByCichemIdException cause =
                (HazardBatchSearchHtppPodByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppPodProjectionResponse>, HazardBatchSearchHtppPodByCichemIdError> result =
        client.async()
                .hazardHtpp()
                .hazardBatchSearchHtppPodByCichemIdAsResult(
                        HazardBatchSearchHtppPodByCichemIdRequest.builder()
                                .body(HtppPodBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(HtppPodProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchHtppPodByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppPodByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHtppPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppPodByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppPodProjectionResponse.kt)&gt;, [HazardBatchSearchHtppPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHtppPodByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;HtppCategoryListResponse&gt; hazardListHtppCategory(HazardListHtppCategoryRequest request)</code></summary>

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
    HtppCategoryListResponse response = client.async()
            .hazardHtpp()
            .hazardListHtppCategory(HazardListHtppCategoryRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type HtppCategoryListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListHtppCategoryException) {
        HazardListHtppCategoryException cause = (HazardListHtppCategoryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HtppCategoryListResponse, HazardListHtppCategoryError> result = client.async()
        .hazardHtpp()
        .hazardListHtppCategoryAsResult(HazardListHtppCategoryRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListHtppCategoryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppCategoryError.kt)</code> holding <code>[HazardListHtppCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppCategoryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HtppCategoryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryListResponse.kt), [HazardListHtppCategoryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppCategoryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;HtppFeatureListResponse&gt; hazardListHtppFeature(HazardListHtppFeatureRequest request)</code></summary>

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
    HtppFeatureListResponse response = client.async()
            .hazardHtpp()
            .hazardListHtppFeature(HazardListHtppFeatureRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type HtppFeatureListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListHtppFeatureException) {
        HazardListHtppFeatureException cause = (HazardListHtppFeatureException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HtppFeatureListResponse, HazardListHtppFeatureError> result = client.async()
        .hazardHtpp()
        .hazardListHtppFeatureAsResult(HazardListHtppFeatureRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListHtppFeatureException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppFeatureError.kt)</code> holding <code>[HazardListHtppFeatureError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppFeatureError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HtppFeatureListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppFeatureListResponse.kt), [HazardListHtppFeatureError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppFeatureError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;HtppPodListResponse&gt; hazardListHtppPod(HazardListHtppPodRequest request)</code></summary>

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
    HtppPodListResponse response = client.async()
            .hazardHtpp()
            .hazardListHtppPod(HazardListHtppPodRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type HtppPodListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListHtppPodException) {
        HazardListHtppPodException cause = (HazardListHtppPodException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HtppPodListResponse, HazardListHtppPodError> result = client.async()
        .hazardHtpp()
        .hazardListHtppPodAsResult(HazardListHtppPodRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListHtppPodException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppPodError.kt)</code> holding <code>[HazardListHtppPodError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppPodError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HtppPodListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppPodListResponse.kt), [HazardListHtppPodError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHtppPodError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HtppCategoryResponse&gt;&gt; hazardSearchHtppCategoryByCichemId(HazardSearchHtppCategoryByCichemIdRequest request)</code></summary>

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
    List<HtppCategoryResponse> response = client.async()
            .hazardHtpp()
            .hazardSearchHtppCategoryByCichemId(HazardSearchHtppCategoryByCichemIdRequest.builder()
                    .cichemId("CICHEM010365120")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HtppCategoryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchHtppCategoryByCichemIdException) {
        HazardSearchHtppCategoryByCichemIdException cause =
                (HazardSearchHtppCategoryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppCategoryResponse>, HazardSearchHtppCategoryByCichemIdError> result =
        client.async()
                .hazardHtpp()
                .hazardSearchHtppCategoryByCichemIdAsResult(
                        HazardSearchHtppCategoryByCichemIdRequest.builder()
                                .cichemId("CICHEM010365120")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchHtppCategoryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppCategoryByCichemIdError.kt)</code> holding <code>[HazardSearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppCategoryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppCategoryResponse](src/main/kotlin/com/chemicalinsightsapi/models/HtppCategoryResponse.kt)&gt;, [HazardSearchHtppCategoryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppCategoryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HtppFeatureProjectionResponse&gt;&gt; hazardSearchHtppFeatureByCichemId(HazardSearchHtppFeatureByCichemIdRequest request)</code></summary>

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
    List<HtppFeatureProjectionResponse> response = client.async()
            .hazardHtpp()
            .hazardSearchHtppFeatureByCichemId(HazardSearchHtppFeatureByCichemIdRequest.builder()
                    .cichemId("CICHEM010365120")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HtppFeatureProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchHtppFeatureByCichemIdException) {
        HazardSearchHtppFeatureByCichemIdException cause =
                (HazardSearchHtppFeatureByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppFeatureProjectionResponse>, HazardSearchHtppFeatureByCichemIdError> result =
        client.async()
                .hazardHtpp()
                .hazardSearchHtppFeatureByCichemIdAsResult(
                        HazardSearchHtppFeatureByCichemIdRequest.builder()
                                .cichemId("CICHEM010365120")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchHtppFeatureByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppFeatureByCichemIdError.kt)</code> holding <code>[HazardSearchHtppFeatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppFeatureByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppFeatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppFeatureProjectionResponse.kt)&gt;, [HazardSearchHtppFeatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppFeatureByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HtppPodProjectionResponse&gt;&gt; hazardSearchHtppPodByCichemId(HazardSearchHtppPodByCichemIdRequest request)</code></summary>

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
    List<HtppPodProjectionResponse> response = client.async()
            .hazardHtpp()
            .hazardSearchHtppPodByCichemId(HazardSearchHtppPodByCichemIdRequest.builder()
                    .cichemId("CICHEM010365120")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HtppPodProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchHtppPodByCichemIdException) {
        HazardSearchHtppPodByCichemIdException cause =
                (HazardSearchHtppPodByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HtppPodProjectionResponse>, HazardSearchHtppPodByCichemIdError> result =
        client.async()
                .hazardHtpp()
                .hazardSearchHtppPodByCichemIdAsResult(
                        HazardSearchHtppPodByCichemIdRequest.builder()
                                .cichemId("CICHEM010365120")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchHtppPodByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppPodByCichemIdError.kt)</code> holding <code>[HazardSearchHtppPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppPodByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HtppPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HtppPodProjectionResponse.kt)&gt;, [HazardSearchHtppPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHtppPodByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardHttr

> Source: [AsyncHazardHttr](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardHttr.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;HttrPodProjectionResponse&gt;&gt; hazardBatchSearchHttrPodByCichemId(HazardBatchSearchHttrPodByCichemIdRequest request)</code></summary>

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
    List<HttrPodProjectionResponse> response = client.async()
            .hazardHttr()
            .hazardBatchSearchHttrPodByCichemId(HazardBatchSearchHttrPodByCichemIdRequest.builder()
                    .body(HttrPodBatchRequest.builder()
                            .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                            .build())
                    .projection(HttrPodProjection.DETAIL)
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HttrPodProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchHttrPodByCichemIdException) {
        HazardBatchSearchHttrPodByCichemIdException cause =
                (HazardBatchSearchHttrPodByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttrPodProjectionResponse>, HazardBatchSearchHttrPodByCichemIdError> result =
        client.async()
                .hazardHttr()
                .hazardBatchSearchHttrPodByCichemIdAsResult(
                        HazardBatchSearchHttrPodByCichemIdRequest.builder()
                                .body(HttrPodBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(HttrPodProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchHttrPodByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrPodByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHttrPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrPodByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttrPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrPodProjectionResponse.kt)&gt;, [HazardBatchSearchHttrPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrPodByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HttrSignatureProjectionResponse&gt;&gt; hazardBatchSearchHttrSignatureByCichemId(HazardBatchSearchHttrSignatureByCichemIdRequest request)</code></summary>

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
    List<HttrSignatureProjectionResponse> response = client.async()
            .hazardHttr()
            .hazardBatchSearchHttrSignatureByCichemId(
                    HazardBatchSearchHttrSignatureByCichemIdRequest.builder()
                            .body(HttrSignatureBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(HttrSignatureProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<HttrSignatureProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchHttrSignatureByCichemIdException) {
        HazardBatchSearchHttrSignatureByCichemIdException cause =
                (HazardBatchSearchHttrSignatureByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttrSignatureProjectionResponse>, HazardBatchSearchHttrSignatureByCichemIdError> result =
        client.async()
                .hazardHttr()
                .hazardBatchSearchHttrSignatureByCichemIdAsResult(
                        HazardBatchSearchHttrSignatureByCichemIdRequest.builder()
                                .body(HttrSignatureBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(HttrSignatureProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchHttrSignatureByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrSignatureByCichemIdError.kt)</code> holding <code>[HazardBatchSearchHttrSignatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrSignatureByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttrSignatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrSignatureProjectionResponse.kt)&gt;, [HazardBatchSearchHttrSignatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchHttrSignatureByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;HttrPodListResponse&gt; hazardListHttrPod(HazardListHttrPodRequest request)</code></summary>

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
    HttrPodListResponse response = client.async()
            .hazardHttr()
            .hazardListHttrPod(HazardListHttrPodRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type HttrPodListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListHttrPodException) {
        HazardListHttrPodException cause = (HazardListHttrPodException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HttrPodListResponse, HazardListHttrPodError> result = client.async()
        .hazardHttr()
        .hazardListHttrPodAsResult(HazardListHttrPodRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListHttrPodException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrPodError.kt)</code> holding <code>[HazardListHttrPodError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrPodError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HttrPodListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttrPodListResponse.kt), [HazardListHttrPodError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrPodError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;HttrSignatureListResponse&gt; hazardListHttrSignature(HazardListHttrSignatureRequest request)</code></summary>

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
    HttrSignatureListResponse response = client.async()
            .hazardHttr()
            .hazardListHttrSignature(HazardListHttrSignatureRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type HttrSignatureListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListHttrSignatureException) {
        HazardListHttrSignatureException cause = (HazardListHttrSignatureException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<HttrSignatureListResponse, HazardListHttrSignatureError> result = client.async()
        .hazardHttr()
        .hazardListHttrSignatureAsResult(HazardListHttrSignatureRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListHttrSignatureException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrSignatureError.kt)</code> holding <code>[HazardListHttrSignatureError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrSignatureError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[HttrSignatureListResponse](src/main/kotlin/com/chemicalinsightsapi/models/HttrSignatureListResponse.kt), [HazardListHttrSignatureError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListHttrSignatureError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HttrPodProjectionResponse&gt;&gt; hazardSearchHttrPodByCichemId(HazardSearchHttrPodByCichemIdRequest request)</code></summary>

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
    List<HttrPodProjectionResponse> response = client.async()
            .hazardHttr()
            .hazardSearchHttrPodByCichemId(HazardSearchHttrPodByCichemIdRequest.builder()
                    .cichemId("CICHEM010365120")
                    .build())
            .join();
    // TODO: Handle 'response' of type List<HttrPodProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchHttrPodByCichemIdException) {
        HazardSearchHttrPodByCichemIdException cause =
                (HazardSearchHttrPodByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttrPodProjectionResponse>, HazardSearchHttrPodByCichemIdError> result =
        client.async()
                .hazardHttr()
                .hazardSearchHttrPodByCichemIdAsResult(
                        HazardSearchHttrPodByCichemIdRequest.builder()
                                .cichemId("CICHEM010365120")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchHttrPodByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrPodByCichemIdError.kt)</code> holding <code>[HazardSearchHttrPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrPodByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttrPodProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrPodProjectionResponse.kt)&gt;, [HazardSearchHttrPodByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrPodByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HttrSignatureProjectionResponse&gt;&gt; hazardSearchHttrSignatureByCichemId(HazardSearchHttrSignatureByCichemIdRequest request)</code></summary>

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
    List<HttrSignatureProjectionResponse> response = client.async()
            .hazardHttr()
            .hazardSearchHttrSignatureByCichemId(
                    HazardSearchHttrSignatureByCichemIdRequest.builder()
                            .cichemId("CICHEM010365120")
                            .build())
            .join();
    // TODO: Handle 'response' of type List<HttrSignatureProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchHttrSignatureByCichemIdException) {
        HazardSearchHttrSignatureByCichemIdException cause =
                (HazardSearchHttrSignatureByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HttrSignatureProjectionResponse>, HazardSearchHttrSignatureByCichemIdError> result =
        client.async()
                .hazardHttr()
                .hazardSearchHttrSignatureByCichemIdAsResult(
                        HazardSearchHttrSignatureByCichemIdRequest.builder()
                                .cichemId("CICHEM010365120")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchHttrSignatureByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrSignatureByCichemIdError.kt)</code> holding <code>[HazardSearchHttrSignatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrSignatureByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HttrSignatureProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/HttrSignatureProjectionResponse.kt)&gt;, [HazardSearchHttrSignatureByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchHttrSignatureByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardInVivo

> Source: [AsyncHazardInVivo](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardInVivo.kt)

<details>
<summary><code>CompletableFuture&lt;InVivoSummaryLookupProjectionResponse&gt; hazardBatchSearchInVivoSummaryByCichemId(HazardBatchSearchInVivoSummaryByCichemIdRequest request)</code></summary>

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
    InVivoSummaryLookupProjectionResponse response = client.async()
            .hazardInVivo()
            .hazardBatchSearchInVivoSummaryByCichemId(
                    HazardBatchSearchInVivoSummaryByCichemIdRequest.builder()
                            .body(InVivoSummaryBatchByCichemIdRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(InVivoSummaryProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type InVivoSummaryLookupProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchInVivoSummaryByCichemIdException) {
        HazardBatchSearchInVivoSummaryByCichemIdException cause =
                (HazardBatchSearchInVivoSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<InVivoSummaryLookupProjectionResponse, HazardBatchSearchInVivoSummaryByCichemIdError> result =
        client.async()
                .hazardInVivo()
                .hazardBatchSearchInVivoSummaryByCichemIdAsResult(
                        HazardBatchSearchInVivoSummaryByCichemIdRequest.builder()
                                .body(InVivoSummaryBatchByCichemIdRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(InVivoSummaryProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchInVivoSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchInVivoSummaryByCichemIdError.kt)</code> holding <code>[HazardBatchSearchInVivoSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchInVivoSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[InVivoSummaryLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/InVivoSummaryLookupProjectionResponse.kt), [HazardBatchSearchInVivoSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchInVivoSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;InVivoSummaryListResponse&gt; hazardListInVivoSummary(HazardListInVivoSummaryRequest request)</code></summary>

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
    InVivoSummaryListResponse response = client.async()
            .hazardInVivo()
            .hazardListInVivoSummary(HazardListInVivoSummaryRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type InVivoSummaryListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListInVivoSummaryException) {
        HazardListInVivoSummaryException cause = (HazardListInVivoSummaryException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<InVivoSummaryListResponse, HazardListInVivoSummaryError> result = client.async()
        .hazardInVivo()
        .hazardListInVivoSummaryAsResult(HazardListInVivoSummaryRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListInVivoSummaryException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListInVivoSummaryError.kt)</code> holding <code>[HazardListInVivoSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListInVivoSummaryError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[InVivoSummaryListResponse](src/main/kotlin/com/chemicalinsightsapi/models/InVivoSummaryListResponse.kt), [HazardListInVivoSummaryError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListInVivoSummaryError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;InVivoSummaryLookupProjectionResponse&gt; hazardSearchInVivoSummaryByCichemId(HazardSearchInVivoSummaryByCichemIdRequest request)</code></summary>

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
    InVivoSummaryLookupProjectionResponse response = client.async()
            .hazardInVivo()
            .hazardSearchInVivoSummaryByCichemId(
                    HazardSearchInVivoSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000238485")
                            .build())
            .join();
    // TODO: Handle 'response' of type InVivoSummaryLookupProjectionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchInVivoSummaryByCichemIdException) {
        HazardSearchInVivoSummaryByCichemIdException cause =
                (HazardSearchInVivoSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<InVivoSummaryLookupProjectionResponse, HazardSearchInVivoSummaryByCichemIdError> result =
        client.async()
                .hazardInVivo()
                .hazardSearchInVivoSummaryByCichemIdAsResult(
                        HazardSearchInVivoSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM000238485")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchInVivoSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchInVivoSummaryByCichemIdError.kt)</code> holding <code>[HazardSearchInVivoSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchInVivoSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[InVivoSummaryLookupProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/InVivoSummaryLookupProjectionResponse.kt), [HazardSearchInVivoSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchInVivoSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardModelsSummary

> Source: [AsyncHazardModelsSummary](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardModelsSummary.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;ModelsExecSummaryResponse&gt;&gt; hazardSearchModelsExecSummaryByCichemId(HazardSearchModelsExecSummaryByCichemIdRequest request)</code></summary>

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
    List<ModelsExecSummaryResponse> response = client.async()
            .hazardModelsSummary()
            .hazardSearchModelsExecSummaryByCichemId(
                    HazardSearchModelsExecSummaryByCichemIdRequest.builder()
                            .cichemId("CICHEM000249409")
                            .build())
            .join();
    // TODO: Handle 'response' of type List<ModelsExecSummaryResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchModelsExecSummaryByCichemIdException) {
        HazardSearchModelsExecSummaryByCichemIdException cause =
                (HazardSearchModelsExecSummaryByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ModelsExecSummaryResponse>, HazardSearchModelsExecSummaryByCichemIdError> result =
        client.async()
                .hazardModelsSummary()
                .hazardSearchModelsExecSummaryByCichemIdAsResult(
                        HazardSearchModelsExecSummaryByCichemIdRequest.builder()
                                .cichemId("CICHEM000249409")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchModelsExecSummaryByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchModelsExecSummaryByCichemIdError.kt)</code> holding <code>[HazardSearchModelsExecSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchModelsExecSummaryByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ModelsExecSummaryResponse](src/main/kotlin/com/chemicalinsightsapi/models/ModelsExecSummaryResponse.kt)&gt;, [HazardSearchModelsExecSummaryByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchModelsExecSummaryByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardOpera

> Source: [AsyncHazardOpera](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardOpera.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;OperaCatmosEndpointProjectionResponse&gt;&gt; hazardBatchSearchOperaCatmosEndpointByCichemId(HazardBatchSearchOperaCatmosEndpointByCichemIdRequest request)</code></summary>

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
    List<OperaCatmosEndpointProjectionResponse> response = client.async()
            .hazardOpera()
            .hazardBatchSearchOperaCatmosEndpointByCichemId(
                    HazardBatchSearchOperaCatmosEndpointByCichemIdRequest.builder()
                            .body(OperaCatmosEndpointBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(OperaCatmosEndpointProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<OperaCatmosEndpointProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchOperaCatmosEndpointByCichemIdException) {
        HazardBatchSearchOperaCatmosEndpointByCichemIdException cause =
                (HazardBatchSearchOperaCatmosEndpointByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<OperaCatmosEndpointProjectionResponse>, HazardBatchSearchOperaCatmosEndpointByCichemIdError> result =
        client.async()
                .hazardOpera()
                .hazardBatchSearchOperaCatmosEndpointByCichemIdAsResult(
                        HazardBatchSearchOperaCatmosEndpointByCichemIdRequest.builder()
                                .body(OperaCatmosEndpointBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(OperaCatmosEndpointProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchOperaCatmosEndpointByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCatmosEndpointByCichemIdError.kt)</code> holding <code>[HazardBatchSearchOperaCatmosEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCatmosEndpointByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[OperaCatmosEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCatmosEndpointProjectionResponse.kt)&gt;, [HazardBatchSearchOperaCatmosEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCatmosEndpointByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;OperaCerappComparaEndpointProjectionResponse&gt;&gt; hazardBatchSearchOperaCerappComparaEndpointByCichemId(HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest request)</code></summary>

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
    List<OperaCerappComparaEndpointProjectionResponse> response = client.async()
            .hazardOpera()
            .hazardBatchSearchOperaCerappComparaEndpointByCichemId(
                    HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest.builder()
                            .body(OperaCerappComparaEndpointBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(OperaCerappComparaEndpointProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<OperaCerappComparaEndpointProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchOperaCerappComparaEndpointByCichemIdException) {
        HazardBatchSearchOperaCerappComparaEndpointByCichemIdException cause =
                (HazardBatchSearchOperaCerappComparaEndpointByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<OperaCerappComparaEndpointProjectionResponse>, HazardBatchSearchOperaCerappComparaEndpointByCichemIdError> result =
        client.async()
                .hazardOpera()
                .hazardBatchSearchOperaCerappComparaEndpointByCichemIdAsResult(
                        HazardBatchSearchOperaCerappComparaEndpointByCichemIdRequest.builder()
                                .body(OperaCerappComparaEndpointBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(OperaCerappComparaEndpointProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchOperaCerappComparaEndpointByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.kt)</code> holding <code>[HazardBatchSearchOperaCerappComparaEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[OperaCerappComparaEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCerappComparaEndpointProjectionResponse.kt)&gt;, [HazardBatchSearchOperaCerappComparaEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchOperaCerappComparaEndpointByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;OperaCatmosEndpointListResponse&gt; hazardListOperaCatmosEndpoint(HazardListOperaCatmosEndpointRequest request)</code></summary>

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
    OperaCatmosEndpointListResponse response = client.async()
            .hazardOpera()
            .hazardListOperaCatmosEndpoint(HazardListOperaCatmosEndpointRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type OperaCatmosEndpointListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListOperaCatmosEndpointException) {
        HazardListOperaCatmosEndpointException cause =
                (HazardListOperaCatmosEndpointException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<OperaCatmosEndpointListResponse, HazardListOperaCatmosEndpointError> result =
        client.async()
                .hazardOpera()
                .hazardListOperaCatmosEndpointAsResult(
                        HazardListOperaCatmosEndpointRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListOperaCatmosEndpointException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCatmosEndpointError.kt)</code> holding <code>[HazardListOperaCatmosEndpointError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCatmosEndpointError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[OperaCatmosEndpointListResponse](src/main/kotlin/com/chemicalinsightsapi/models/OperaCatmosEndpointListResponse.kt), [HazardListOperaCatmosEndpointError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCatmosEndpointError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;OperaCerappComparaEndpointListResponse&gt; hazardListOperaCerappComparaEndpoint(HazardListOperaCerappComparaEndpointRequest request)</code></summary>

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
    OperaCerappComparaEndpointListResponse response = client.async()
            .hazardOpera()
            .hazardListOperaCerappComparaEndpoint(
                    HazardListOperaCerappComparaEndpointRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type OperaCerappComparaEndpointListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListOperaCerappComparaEndpointException) {
        HazardListOperaCerappComparaEndpointException cause =
                (HazardListOperaCerappComparaEndpointException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<OperaCerappComparaEndpointListResponse, HazardListOperaCerappComparaEndpointError> result =
        client.async()
                .hazardOpera()
                .hazardListOperaCerappComparaEndpointAsResult(
                        HazardListOperaCerappComparaEndpointRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListOperaCerappComparaEndpointException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCerappComparaEndpointError.kt)</code> holding <code>[HazardListOperaCerappComparaEndpointError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCerappComparaEndpointError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[OperaCerappComparaEndpointListResponse](src/main/kotlin/com/chemicalinsightsapi/models/OperaCerappComparaEndpointListResponse.kt), [HazardListOperaCerappComparaEndpointError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListOperaCerappComparaEndpointError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;OperaCatmosEndpointProjectionResponse&gt;&gt; hazardSearchOperaCatmosEndpointByCichemId(HazardSearchOperaCatmosEndpointByCichemIdRequest request)</code></summary>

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
    List<OperaCatmosEndpointProjectionResponse> response = client.async()
            .hazardOpera()
            .hazardSearchOperaCatmosEndpointByCichemId(
                    HazardSearchOperaCatmosEndpointByCichemIdRequest.builder()
                            .cichemId("CICHEM-001")
                            .projection(OperaCatmosEndpointProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<OperaCatmosEndpointProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchOperaCatmosEndpointByCichemIdException) {
        HazardSearchOperaCatmosEndpointByCichemIdException cause =
                (HazardSearchOperaCatmosEndpointByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<OperaCatmosEndpointProjectionResponse>, HazardSearchOperaCatmosEndpointByCichemIdError> result =
        client.async()
                .hazardOpera()
                .hazardSearchOperaCatmosEndpointByCichemIdAsResult(
                        HazardSearchOperaCatmosEndpointByCichemIdRequest.builder()
                                .cichemId("CICHEM-001")
                                .projection(OperaCatmosEndpointProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchOperaCatmosEndpointByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCatmosEndpointByCichemIdError.kt)</code> holding <code>[HazardSearchOperaCatmosEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCatmosEndpointByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[OperaCatmosEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCatmosEndpointProjectionResponse.kt)&gt;, [HazardSearchOperaCatmosEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCatmosEndpointByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;OperaCerappComparaEndpointProjectionResponse&gt;&gt; hazardSearchOperaCerappComparaEndpointByCichemId(HazardSearchOperaCerappComparaEndpointByCichemIdRequest request)</code></summary>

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
    List<OperaCerappComparaEndpointProjectionResponse> response = client.async()
            .hazardOpera()
            .hazardSearchOperaCerappComparaEndpointByCichemId(
                    HazardSearchOperaCerappComparaEndpointByCichemIdRequest.builder()
                            .cichemId("CICHEM-001")
                            .projection(OperaCerappComparaEndpointProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<OperaCerappComparaEndpointProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchOperaCerappComparaEndpointByCichemIdException) {
        HazardSearchOperaCerappComparaEndpointByCichemIdException cause =
                (HazardSearchOperaCerappComparaEndpointByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<OperaCerappComparaEndpointProjectionResponse>, HazardSearchOperaCerappComparaEndpointByCichemIdError> result =
        client.async()
                .hazardOpera()
                .hazardSearchOperaCerappComparaEndpointByCichemIdAsResult(
                        HazardSearchOperaCerappComparaEndpointByCichemIdRequest.builder()
                                .cichemId("CICHEM-001")
                                .projection(OperaCerappComparaEndpointProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchOperaCerappComparaEndpointByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCerappComparaEndpointByCichemIdError.kt)</code> holding <code>[HazardSearchOperaCerappComparaEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCerappComparaEndpointByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[OperaCerappComparaEndpointProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/OperaCerappComparaEndpointProjectionResponse.kt)&gt;, [HazardSearchOperaCerappComparaEndpointByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchOperaCerappComparaEndpointByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardSkinSensitization

> Source: [AsyncHazardSkinSensitization](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardSkinSensitization.kt)

<details>
<summary><code>CompletableFuture&lt;SkinSensitizationSummarySearchResponse&gt; hazardBatchSearchSkinSensitizationByCichemId(HazardBatchSearchSkinSensitizationByCichemIdRequest request)</code></summary>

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
    SkinSensitizationSummarySearchResponse response = client.async()
            .hazardSkinSensitization()
            .hazardBatchSearchSkinSensitizationByCichemId(
                    HazardBatchSearchSkinSensitizationByCichemIdRequest.builder()
                            .body(SkinSensitizationByCichemIdBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .build())
            .join();
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchSkinSensitizationByCichemIdException) {
        HazardBatchSearchSkinSensitizationByCichemIdException cause =
                (HazardBatchSearchSkinSensitizationByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, HazardBatchSearchSkinSensitizationByCichemIdError> result =
        client.async()
                .hazardSkinSensitization()
                .hazardBatchSearchSkinSensitizationByCichemIdAsResult(
                        HazardBatchSearchSkinSensitizationByCichemIdRequest.builder()
                                .body(SkinSensitizationByCichemIdBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchSkinSensitizationByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchSkinSensitizationByCichemIdError.kt)</code> holding <code>[HazardBatchSearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchSkinSensitizationByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt), [HazardBatchSearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchSkinSensitizationByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SkinSensitizationListResponse&gt; hazardListSkinSensitization(HazardListSkinSensitizationRequest request)</code></summary>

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
    SkinSensitizationListResponse response = client.async()
            .hazardSkinSensitization()
            .hazardListSkinSensitization(HazardListSkinSensitizationRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type SkinSensitizationListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListSkinSensitizationException) {
        HazardListSkinSensitizationException cause =
                (HazardListSkinSensitizationException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationListResponse, HazardListSkinSensitizationError> result = client.async()
        .hazardSkinSensitization()
        .hazardListSkinSensitizationAsResult(HazardListSkinSensitizationRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListSkinSensitizationException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListSkinSensitizationError.kt)</code> holding <code>[HazardListSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListSkinSensitizationError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SkinSensitizationListResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationListResponse.kt), [HazardListSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListSkinSensitizationError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SkinSensitizationSummarySearchResponse&gt; hazardSearchSkinSensitization(HazardSearchSkinSensitizationRequest request)</code></summary>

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
    SkinSensitizationSummarySearchResponse response = client.async()
            .hazardSkinSensitization()
            .hazardSearchSkinSensitization(HazardSearchSkinSensitizationRequest.builder()
                    .cichemId("CICHEM000278713")
                    .build())
            .join();
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchSkinSensitizationException) {
        HazardSearchSkinSensitizationException cause =
                (HazardSearchSkinSensitizationException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, HazardSearchSkinSensitizationError> result =
        client.async()
                .hazardSkinSensitization()
                .hazardSearchSkinSensitizationAsResult(
                        HazardSearchSkinSensitizationRequest.builder()
                                .cichemId("CICHEM000278713")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchSkinSensitizationException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationError.kt)</code> holding <code>[HazardSearchSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt), [HazardSearchSkinSensitizationError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SkinSensitizationSummarySearchResponse&gt; hazardSearchSkinSensitizationByCichemId(HazardSearchSkinSensitizationByCichemIdRequest request)</code></summary>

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
    SkinSensitizationSummarySearchResponse response = client.async()
            .hazardSkinSensitization()
            .hazardSearchSkinSensitizationByCichemId(
                    HazardSearchSkinSensitizationByCichemIdRequest.builder()
                            .cichemId("CICHEM000278713")
                            .build())
            .join();
    // TODO: Handle 'response' of type SkinSensitizationSummarySearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchSkinSensitizationByCichemIdException) {
        HazardSearchSkinSensitizationByCichemIdException cause =
                (HazardSearchSkinSensitizationByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SkinSensitizationSummarySearchResponse, HazardSearchSkinSensitizationByCichemIdError> result =
        client.async()
                .hazardSkinSensitization()
                .hazardSearchSkinSensitizationByCichemIdAsResult(
                        HazardSearchSkinSensitizationByCichemIdRequest.builder()
                                .cichemId("CICHEM000278713")
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchSkinSensitizationByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationByCichemIdError.kt)</code> holding <code>[HazardSearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[SkinSensitizationSummarySearchResponse](src/main/kotlin/com/chemicalinsightsapi/models/SkinSensitizationSummarySearchResponse.kt), [HazardSearchSkinSensitizationByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchSkinSensitizationByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncHazardToxCast

> Source: [AsyncHazardToxCast](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncHazardToxCast.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;ToxcastArPathwayModelProjectionResponse&gt;&gt; hazardBatchSearchToxcastArPathwayModelByCichemId(HazardBatchSearchToxcastArPathwayModelByCichemIdRequest request)</code></summary>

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
    List<ToxcastArPathwayModelProjectionResponse> response = client.async()
            .hazardToxCast()
            .hazardBatchSearchToxcastArPathwayModelByCichemId(
                    HazardBatchSearchToxcastArPathwayModelByCichemIdRequest.builder()
                            .body(ToxcastArPathwayModelBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(ToxcastArPathwayModelProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<ToxcastArPathwayModelProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchToxcastArPathwayModelByCichemIdException) {
        HazardBatchSearchToxcastArPathwayModelByCichemIdException cause =
                (HazardBatchSearchToxcastArPathwayModelByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ToxcastArPathwayModelProjectionResponse>, HazardBatchSearchToxcastArPathwayModelByCichemIdError> result =
        client.async()
                .hazardToxCast()
                .hazardBatchSearchToxcastArPathwayModelByCichemIdAsResult(
                        HazardBatchSearchToxcastArPathwayModelByCichemIdRequest.builder()
                                .body(ToxcastArPathwayModelBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(ToxcastArPathwayModelProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchToxcastArPathwayModelByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastArPathwayModelByCichemIdError.kt)</code> holding <code>[HazardBatchSearchToxcastArPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastArPathwayModelByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ToxcastArPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastArPathwayModelProjectionResponse.kt)&gt;, [HazardBatchSearchToxcastArPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastArPathwayModelByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;ToxcastErPathwayModelProjectionResponse&gt;&gt; hazardBatchSearchToxcastErPathwayModelByCichemId(HazardBatchSearchToxcastErPathwayModelByCichemIdRequest request)</code></summary>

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
    List<ToxcastErPathwayModelProjectionResponse> response = client.async()
            .hazardToxCast()
            .hazardBatchSearchToxcastErPathwayModelByCichemId(
                    HazardBatchSearchToxcastErPathwayModelByCichemIdRequest.builder()
                            .body(ToxcastErPathwayModelBatchRequest.builder()
                                    .cichemIds(Arrays.asList("CICHEM000206011", "CICHEM000204495"))
                                    .build())
                            .projection(ToxcastErPathwayModelProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<ToxcastErPathwayModelProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardBatchSearchToxcastErPathwayModelByCichemIdException) {
        HazardBatchSearchToxcastErPathwayModelByCichemIdException cause =
                (HazardBatchSearchToxcastErPathwayModelByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ToxcastErPathwayModelProjectionResponse>, HazardBatchSearchToxcastErPathwayModelByCichemIdError> result =
        client.async()
                .hazardToxCast()
                .hazardBatchSearchToxcastErPathwayModelByCichemIdAsResult(
                        HazardBatchSearchToxcastErPathwayModelByCichemIdRequest.builder()
                                .body(ToxcastErPathwayModelBatchRequest.builder()
                                        .cichemIds(Arrays.asList(
                                                "CICHEM000206011",
                                                "CICHEM000204495"))
                                        .build())
                                .projection(ToxcastErPathwayModelProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardBatchSearchToxcastErPathwayModelByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastErPathwayModelByCichemIdError.kt)</code> holding <code>[HazardBatchSearchToxcastErPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastErPathwayModelByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ToxcastErPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastErPathwayModelProjectionResponse.kt)&gt;, [HazardBatchSearchToxcastErPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardBatchSearchToxcastErPathwayModelByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ToxcastArPathwayModelListResponse&gt; hazardListToxcastArPathwayModel(HazardListToxcastArPathwayModelRequest request)</code></summary>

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
    ToxcastArPathwayModelListResponse response = client.async()
            .hazardToxCast()
            .hazardListToxcastArPathwayModel(HazardListToxcastArPathwayModelRequest.builder()
                    .build())
            .join();
    // TODO: Handle 'response' of type ToxcastArPathwayModelListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListToxcastArPathwayModelException) {
        HazardListToxcastArPathwayModelException cause =
                (HazardListToxcastArPathwayModelException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ToxcastArPathwayModelListResponse, HazardListToxcastArPathwayModelError> result =
        client.async()
                .hazardToxCast()
                .hazardListToxcastArPathwayModelAsResult(
                        HazardListToxcastArPathwayModelRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListToxcastArPathwayModelException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastArPathwayModelError.kt)</code> holding <code>[HazardListToxcastArPathwayModelError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastArPathwayModelError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ToxcastArPathwayModelListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ToxcastArPathwayModelListResponse.kt), [HazardListToxcastArPathwayModelError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastArPathwayModelError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ToxcastErPathwayModelListResponse&gt; hazardListToxcastErPathwayModel(HazardListToxcastErPathwayModelRequest request)</code></summary>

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
    ToxcastErPathwayModelListResponse response = client.async()
            .hazardToxCast()
            .hazardListToxcastErPathwayModel(HazardListToxcastErPathwayModelRequest.builder()
                    .build())
            .join();
    // TODO: Handle 'response' of type ToxcastErPathwayModelListResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardListToxcastErPathwayModelException) {
        HazardListToxcastErPathwayModelException cause =
                (HazardListToxcastErPathwayModelException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ToxcastErPathwayModelListResponse, HazardListToxcastErPathwayModelError> result =
        client.async()
                .hazardToxCast()
                .hazardListToxcastErPathwayModelAsResult(
                        HazardListToxcastErPathwayModelRequest.builder().build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardListToxcastErPathwayModelException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastErPathwayModelError.kt)</code> holding <code>[HazardListToxcastErPathwayModelError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastErPathwayModelError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ToxcastErPathwayModelListResponse](src/main/kotlin/com/chemicalinsightsapi/models/ToxcastErPathwayModelListResponse.kt), [HazardListToxcastErPathwayModelError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardListToxcastErPathwayModelError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;ToxcastArPathwayModelProjectionResponse&gt;&gt; hazardSearchToxcastArPathwayModelByCichemId(HazardSearchToxcastArPathwayModelByCichemIdRequest request)</code></summary>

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
    List<ToxcastArPathwayModelProjectionResponse> response = client.async()
            .hazardToxCast()
            .hazardSearchToxcastArPathwayModelByCichemId(
                    HazardSearchToxcastArPathwayModelByCichemIdRequest.builder()
                            .cichemId("CICHEM_12345")
                            .projection(ToxcastArPathwayModelProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<ToxcastArPathwayModelProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchToxcastArPathwayModelByCichemIdException) {
        HazardSearchToxcastArPathwayModelByCichemIdException cause =
                (HazardSearchToxcastArPathwayModelByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ToxcastArPathwayModelProjectionResponse>, HazardSearchToxcastArPathwayModelByCichemIdError> result =
        client.async()
                .hazardToxCast()
                .hazardSearchToxcastArPathwayModelByCichemIdAsResult(
                        HazardSearchToxcastArPathwayModelByCichemIdRequest.builder()
                                .cichemId("CICHEM_12345")
                                .projection(ToxcastArPathwayModelProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchToxcastArPathwayModelByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastArPathwayModelByCichemIdError.kt)</code> holding <code>[HazardSearchToxcastArPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastArPathwayModelByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ToxcastArPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastArPathwayModelProjectionResponse.kt)&gt;, [HazardSearchToxcastArPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastArPathwayModelByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;ToxcastErPathwayModelProjectionResponse&gt;&gt; hazardSearchToxcastErPathwayModelByCichemId(HazardSearchToxcastErPathwayModelByCichemIdRequest request)</code></summary>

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
    List<ToxcastErPathwayModelProjectionResponse> response = client.async()
            .hazardToxCast()
            .hazardSearchToxcastErPathwayModelByCichemId(
                    HazardSearchToxcastErPathwayModelByCichemIdRequest.builder()
                            .cichemId("CICHEM_12345")
                            .projection(ToxcastErPathwayModelProjection.DETAIL)
                            .build())
            .join();
    // TODO: Handle 'response' of type List<ToxcastErPathwayModelProjectionResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof HazardSearchToxcastErPathwayModelByCichemIdException) {
        HazardSearchToxcastErPathwayModelByCichemIdException cause =
                (HazardSearchToxcastErPathwayModelByCichemIdException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<ToxcastErPathwayModelProjectionResponse>, HazardSearchToxcastErPathwayModelByCichemIdError> result =
        client.async()
                .hazardToxCast()
                .hazardSearchToxcastErPathwayModelByCichemIdAsResult(
                        HazardSearchToxcastErPathwayModelByCichemIdRequest.builder()
                                .cichemId("CICHEM_12345")
                                .projection(ToxcastErPathwayModelProjection.DETAIL)
                                .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[HazardSearchToxcastErPathwayModelByCichemIdException](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastErPathwayModelByCichemIdError.kt)</code> holding <code>[HazardSearchToxcastErPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastErPathwayModelByCichemIdError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[ToxcastErPathwayModelProjectionResponse](src/main/kotlin/com/chemicalinsightsapi/models/oneof/ToxcastErPathwayModelProjectionResponse.kt)&gt;, [HazardSearchToxcastErPathwayModelByCichemIdError](src/main/kotlin/com/chemicalinsightsapi/errors/HazardSearchToxcastErPathwayModelByCichemIdError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncPlatformApiKeys

> Source: [AsyncPlatformApiKeys](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncPlatformApiKeys.kt)

<details>
<summary><code>CompletableFuture&lt;ApiKeyRequestResponse&gt; requestApiKey(RequestApiKeyRequest request)</code></summary>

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
    ApiKeyRequestResponse response = client.async()
            .platformApiKeys()
            .requestApiKey(RequestApiKeyRequest.builder()
                    .body(ApiKeyRequest.builder().build())
                    .build())
            .join();
    // TODO: Handle 'response' of type ApiKeyRequestResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof RequestApiKeyException) {
        RequestApiKeyException cause = (RequestApiKeyException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ApiKeyRequestResponse, RequestApiKeyError> result = client.async()
        .platformApiKeys()
        .requestApiKeyAsResult(RequestApiKeyRequest.builder()
                .body(ApiKeyRequest.builder().build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[RequestApiKeyException](src/main/kotlin/com/chemicalinsightsapi/errors/RequestApiKeyError.kt)</code> holding <code>[RequestApiKeyError](src/main/kotlin/com/chemicalinsightsapi/errors/RequestApiKeyError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[ApiKeyRequestResponse](src/main/kotlin/com/chemicalinsightsapi/models/ApiKeyRequestResponse.kt), [RequestApiKeyError](src/main/kotlin/com/chemicalinsightsapi/errors/RequestApiKeyError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncPlatformUiConfig

> Source: [AsyncPlatformUiConfig](src/main/kotlin/com/chemicalinsightsapi/api/async/AsyncPlatformUiConfig.kt)

<details>
<summary><code>CompletableFuture&lt;List&lt;GridColumnCreatedResponse&gt;&gt; createColumns(CreateColumnsRequest request)</code></summary>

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
    List<GridColumnCreatedResponse> response = client.async()
            .platformUiConfig()
            .createColumns(CreateColumnsRequest.builder()
                    .gridKey("study-results")
                    .body(Arrays.asList(GridColumnConfigRequest.builder().build()))
                    .build())
            .join();
    // TODO: Handle 'response' of type List<GridColumnCreatedResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof CreateColumnsException) {
        CreateColumnsException cause = (CreateColumnsException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<GridColumnCreatedResponse>, CreateColumnsError> result = client.async()
        .platformUiConfig()
        .createColumnsAsResult(CreateColumnsRequest.builder()
                .gridKey("study-results")
                .body(Arrays.asList(GridColumnConfigRequest.builder().build()))
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreateColumnsException](src/main/kotlin/com/chemicalinsightsapi/errors/CreateColumnsError.kt)</code> holding <code>[CreateColumnsError](src/main/kotlin/com/chemicalinsightsapi/errors/CreateColumnsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[GridColumnCreatedResponse](src/main/kotlin/com/chemicalinsightsapi/models/GridColumnCreatedResponse.kt)&gt;, [CreateColumnsError](src/main/kotlin/com/chemicalinsightsapi/errors/CreateColumnsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;GridConfigResponse&gt; createGrid(CreateGridRequest request)</code></summary>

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
    GridConfigResponse response = client.async()
            .platformUiConfig()
            .createGrid(CreateGridRequest.builder()
                    .body(GridConfigRequest.builder().build())
                    .build())
            .join();
    // TODO: Handle 'response' of type GridConfigResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof CreateGridException) {
        CreateGridException cause = (CreateGridException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<GridConfigResponse, CreateGridError> result = client.async()
        .platformUiConfig()
        .createGridAsResult(CreateGridRequest.builder()
                .body(GridConfigRequest.builder().build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreateGridException](src/main/kotlin/com/chemicalinsightsapi/errors/CreateGridError.kt)</code> holding <code>[CreateGridError](src/main/kotlin/com/chemicalinsightsapi/errors/CreateGridError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapi/models/GridConfigResponse.kt), [CreateGridError](src/main/kotlin/com/chemicalinsightsapi/errors/CreateGridError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;HelpContentResponse&gt;&gt; getAllHelpContent()</code></summary>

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
    List<HelpContentResponse> response = client.async()
            .platformUiConfig()
            .getAllHelpContent()
            .join();
    // TODO: Handle 'response' of type List<HelpContentResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetAllHelpContentException) {
        GetAllHelpContentException cause = (GetAllHelpContentException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<HelpContentResponse>, GetAllHelpContentError> result = client.async()
        .platformUiConfig()
        .getAllHelpContentAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetAllHelpContentException](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllHelpContentError.kt)</code> holding <code>[GetAllHelpContentError](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllHelpContentError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[HelpContentResponse](src/main/kotlin/com/chemicalinsightsapi/models/HelpContentResponse.kt)&gt;, [GetAllHelpContentError](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllHelpContentError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;List&lt;LinkSpecResponse&gt;&gt; getAllLinkSpecs()</code></summary>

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
    List<LinkSpecResponse> response = client.async().platformUiConfig().getAllLinkSpecs().join();
    // TODO: Handle 'response' of type List<LinkSpecResponse>
} catch (CompletionException e) {
    if (e.getCause() instanceof GetAllLinkSpecsException) {
        GetAllLinkSpecsException cause = (GetAllLinkSpecsException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<List<LinkSpecResponse>, GetAllLinkSpecsError> result = client.async()
        .platformUiConfig()
        .getAllLinkSpecsAsResult()
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetAllLinkSpecsException](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllLinkSpecsError.kt)</code> holding <code>[GetAllLinkSpecsError](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllLinkSpecsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;List&lt;[LinkSpecResponse](src/main/kotlin/com/chemicalinsightsapi/models/LinkSpecResponse.kt)&gt;, [GetAllLinkSpecsError](src/main/kotlin/com/chemicalinsightsapi/errors/GetAllLinkSpecsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;GridConfigResponse&gt; getByGridKey(GetByGridKeyRequest request)</code></summary>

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
    GridConfigResponse response = client.async()
            .platformUiConfig()
            .getByGridKey(GetByGridKeyRequest.builder()
                    .gridKey("traditional-toxicity-results")
                    .build())
            .join();
    // TODO: Handle 'response' of type GridConfigResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof GetByGridKeyException) {
        GetByGridKeyException cause = (GetByGridKeyException) e.getCause();
        cause.getError().problemDetail().ifPresent(error -> {
            // TODO: Handle 'error' of type ProblemDetail
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<GridConfigResponse, GetByGridKeyError> result = client.async()
        .platformUiConfig()
        .getByGridKeyAsResult(GetByGridKeyRequest.builder()
                .gridKey("traditional-toxicity-results")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetByGridKeyException](src/main/kotlin/com/chemicalinsightsapi/errors/GetByGridKeyError.kt)</code> holding <code>[GetByGridKeyError](src/main/kotlin/com/chemicalinsightsapi/errors/GetByGridKeyError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt)&lt;[GridConfigResponse](src/main/kotlin/com/chemicalinsightsapi/models/GridConfigResponse.kt), [GetByGridKeyError](src/main/kotlin/com/chemicalinsightsapi/errors/GetByGridKeyError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>


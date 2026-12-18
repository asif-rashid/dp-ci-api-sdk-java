<!-- Generated file — do not edit; regenerated with the SDK. -->

# SDK map — Chemical Insights API (Java)

> A generated table of contents for this SDK. Consult this map and its sub-pages to learn signatures, error types, and server/auth wiring **by lookup**. Model shapes and enum values are *not* duplicated here — the map names the file declaring each type; read the shape there. The compiler is the backstop: a wrong name fails to build.

|  |  |
| --- | --- |
| SDK display name | Chemical Insights API |
| Root package | `com.chemicalinsightsapi` |
| Maven coordinates | `com.chemicalinsightsapi:chemical-insights-api-sdk:1.0.0` — not published; install it with `sh gradlew publishToMavenLocal` ([README → Installation](README.md#installation)) |
| Java | 8 and later — the SDK is Kotlin compiled for Java 8, with a Java-facing API |
| Generator | APIMatic |

Staleness check: the version in the Maven coordinates is the API spec version, and it changes when the SDK is regenerated from a new spec. If a lookup here fails to compile, trust the compiler and re-read the source file named in the row.

All `Source` paths on this map and its sub-pages are relative to the **SDK root** — the directory holding this file — never to the page that carries them; the build file is `build.gradle.kts`. Open them as-is from the SDK root, from any page; if the SDK sits under a subdirectory of a larger repo, prefix that subdirectory. Each is a Kotlin file; the signatures on these pages are what Java code sees.

---

## Getting a client

```java
ChemicalInsightsApiClient client = ChemicalInsightsApiClient.builder().build();
```

Every operation is a method on the client, or on a group the client returns (`client.{group}()`). Source: `src/main/kotlin/com/chemicalinsightsapi/ChemicalInsightsApiClient.kt`. The client is built only through `ChemicalInsightsApiClient.builder()` and is `AutoCloseable`: build one, share it across threads, and close it when the application stops.

Builder setters — each returns the builder, and `build()` ends the chain:

| Setter | Parameter type |
| --- | --- |
| `serverConfiguration` | `ServerConfiguration` |
| `httpClient` | `HttpClient` |
| `httpClient` | `okhttp3.OkHttpClient` |
| `clock` | `Clock` |
| `retry` | `RetryConfiguration` |
| `idleTimeout` | `Duration` |
| `apiKeyHeader` | `String` |
| `apiKeyHeaderProvider` | `Supplier<String>` |
| `apiKeyQuery` | `String` |
| `apiKeyQueryProvider` | `Supplier<String>` |

`client.async()` returns `ChemicalInsightsApiAsyncClient` (`src/main/kotlin/com/chemicalinsightsapi/ChemicalInsightsApiAsyncClient.kt`): the same groups and operations, each returning a `CompletableFuture`. `join()` throws `CompletionException`, whose cause is the exception the synchronous method throws.

`retry(RetryConfiguration)` sets the retries and the per-attempt timeout. `RetryConfiguration.builder()` setters (package `com.chemicalinsightsapi.core.retry`; source: `src/main/kotlin/com/chemicalinsightsapi/core/retry/RetryConfiguration.kt`; every setter has a default, so set only what you change, and `RetryConfiguration.disabled()` turns retries off):

| Setter | Parameter type | Default |
| --- | --- | --- |
| `statusCodesToRetry` | `Collection<Integer>` | 408, 429, 500, 502, 503, 504 |
| `httpMethodsToRetry` | `Collection<HttpMethod>` | `GET`, `HEAD`, `PUT`, `OPTIONS` |
| `maxRetries` | `int` | 3 |
| `delay` | `Duration` | 1 s |
| `timeout` | `Duration` | 100 s |
| `backoffFactor` | `double` | 2 |
| `useExponentialBackoff` | `boolean` | `true` |
| `maxJitter` | `Duration` | 500 ms |

`HttpMethod` is in package `com.chemicalinsightsapi.core.http` (`src/main/kotlin/com/chemicalinsightsapi/core/http/HttpMethod.kt`).

[README → Retries and Timeouts](README.md#retries-and-timeouts) says what is retried and how the timeouts apply.

---

## Error-handling model (read once — applies to every operation)

Every operation has two forms. The method named after the operation **throws** on an error status; its `…AsResult` twin returns `ApiResult<T, E>` holding the response or the error, and never throws for an error status. The thrown exception's `getError()` and the result's `getError()` hold the same error, of one of two kinds:

- **Case A — typed error.** The operation throws its own `{Operation}Exception`, declared in the file of its `{Operation}Error` class (`src/main/kotlin/com/chemicalinsightsapi/errors/`). `getError()` returns that class: one `Optional` accessor per error shape the operation declares, each present only for its statuses, plus `rawError()` for a status the operation does not declare. The operation blocks name the accessors and the statuses each maps to.
- **Case B — raw error.** The operation throws `RawErrorException`, whose `getError()` returns `RawError`: the status code and the raw body.

Both derive from `ApiErrorException`, so one `catch` of it takes an error status from any operation. It is one leaf of the `SdkException` family: a request that produced no usable response surfaces as `SdkConnectionException` or `SdkTimeoutException`, a body that does not match its declared type as `ResponseDeserializationException`, and a required credential that is not configured, or one that could not be applied, as `AuthException`. Every one is unchecked and names the failed call. The full table is in [README → Error Handling](README.md#error-handling).

Core types — public members as Java sees them:

| Type | Public members | Source |
| --- | --- | --- |
| `ApiResult<T, E>` | `boolean isSuccess()` · `boolean isFailure()` · `Optional<T> getResponse()` · `Optional<E> getError()` · `int getStatusCode()` · `Map<String, List<String>> getHeaders()` · `T responseOrThrow()` | `src/main/kotlin/com/chemicalinsightsapi/core/models/ApiResult.kt` |
| `RawErrorException` | `RawError getError()` · `int getStatusCode()` · `Map<String, List<String>> getHeaders()` | `src/main/kotlin/com/chemicalinsightsapi/core/exceptions/RawErrorException.kt` |
| `RawError` | `int getStatusCode()` · `String string()` · `ByteBuffer bytes()` | `src/main/kotlin/com/chemicalinsightsapi/core/errorresponse/RawError.kt` |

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

Of **194 operations**, **194 are Case A (typed)** and **0 are Case B (raw)**.

---

## Operations — by group (37 groups, 194 operations)

Each links to a sub-page with one block per operation: its HTTP verb and route, the Java signature, the request's builder setters, the `…AsResult` twin, and the error type with its typed accessors and the statuses each maps to — plus its server when the SDK declares several, and its credential when it needs one. Each operation also carries a **Type sources** table — every type it names, with the file that declares it — so resolving a request, response, or error payload to its source is a lookup, never a search. `RawError` and `ApiResult` are excluded there (their members and paths are above); an operation with no table names nothing but primitives.

**Each block states what is specific to its operation. Everything below holds for EVERY operation unless that operation's block says otherwise, so a block silent on one of these points is telling you the default here applies — take it and move on rather than opening the source to confirm it.**

| Applies to every operation | Stated where | A block departs from it only when |
| --- | --- | --- |
| **Two forms** — `op(…)` returns the response and throws on an error status; `opAsResult(…)` takes the same parameters and returns `ApiResult<T, E>` | this page, Error-handling model | never — every operation has both; the block's **Result** line spells the twin |
| **An async twin** — `client.async()` has the same groups and operations, each returning `CompletableFuture<T>` | here | never — each page names its async accessor and source |
| **No pagination** — every operation returns a single response | here | never — this SDK has no paginated operations |
| **Case B is always `RawErrorException` holding `RawError`** — members above | the `RawError` row above | never — a Case A block lists its own typed accessors |
| **4 servers** — each block names the server its operation calls in a **Server** bullet; base URLs per Servers & auth below | the operation's block | never — every block carries one |
| **Inputs are one request object** — an operation that takes input takes a single request object as its only parameter, built with its staged builder: the **builder** line lists the setters the builder asks for, in the order it asks for them, and the **optional** line the setters you may add before `build()` | the operation's block | never — it always holds |
| **No credentials** — an operation sends none | here | the operation needs one — its block carries an **Auth** bullet naming the builder setters (Servers & auth below) |

**The endpoint's behavioural prose lives on the method**, as the KDoc in the source file named at the top of its operations page, and as its description in [api-reference.md](api-reference.md). Blocks here give you the contract — names, types, shapes, errors. Where an operation's *semantics* decide what you must pass — a parameter whose value changes server-side behaviour, an ordering or exclusivity rule between fields — that is what the description settles; read it there rather than filling it in from memory.

| Group | Ops | Page |
| --- | --- | --- |
| `client.chemicalCollections()` | 9 | [map/operations/ChemicalCollections.md](map/operations/ChemicalCollections.md) |
| `client.chemicalDetails()` | 3 | [map/operations/ChemicalDetails.md](map/operations/ChemicalDetails.md) |
| `client.chemicalIdentifiers()` | 1 | [map/operations/ChemicalIdentifiers.md](map/operations/ChemicalIdentifiers.md) |
| `client.chemicalImage()` | 1 | [map/operations/ChemicalImage.md](map/operations/ChemicalImage.md) |
| `client.chemicalProperties()` | 2 | [map/operations/ChemicalProperties.md](map/operations/ChemicalProperties.md) |
| `client.chemicalReferenceData()` | 2 | [map/operations/ChemicalReferenceData.md](map/operations/ChemicalReferenceData.md) |
| `client.chemicalSearch()` | 4 | [map/operations/ChemicalSearch.md](map/operations/ChemicalSearch.md) |
| `client.exposureCdrConsumer()` | 6 | [map/operations/ExposureCdrConsumer.md](map/operations/ExposureCdrConsumer.md) |
| `client.exposureCdrIndustrial()` | 6 | [map/operations/ExposureCdrIndustrial.md](map/operations/ExposureCdrIndustrial.md) |
| `client.exposureCache()` | 2 | [map/operations/ExposureCache.md](map/operations/ExposureCache.md) |
| `client.exposureEmission()` | 9 | [map/operations/ExposureEmission.md](map/operations/ExposureEmission.md) |
| `client.exposureFunctionalUse()` | 6 | [map/operations/ExposureFunctionalUse.md](map/operations/ExposureFunctionalUse.md) |
| `client.exposureHttk()` | 3 | [map/operations/ExposureHttk.md](map/operations/ExposureHttk.md) |
| `client.exposureIvive()` | 6 | [map/operations/ExposureIvive.md](map/operations/ExposureIvive.md) |
| `client.exposureIviveInVivo()` | 3 | [map/operations/ExposureIviveInVivo.md](map/operations/ExposureIviveInVivo.md) |
| `client.exposureInVitroTk()` | 3 | [map/operations/ExposureInVitroTk.md](map/operations/ExposureInVitroTk.md) |
| `client.exposureIntake()` | 11 | [map/operations/ExposureIntake.md](map/operations/ExposureIntake.md) |
| `client.exposureListPresence()` | 3 | [map/operations/ExposureListPresence.md](map/operations/ExposureListPresence.md) |
| `client.exposureMedia()` | 8 | [map/operations/ExposureMedia.md](map/operations/ExposureMedia.md) |
| `client.exposureProducts()` | 6 | [map/operations/ExposureProducts.md](map/operations/ExposureProducts.md) |
| `client.exposureTkSummary()` | 2 | [map/operations/ExposureTkSummary.md](map/operations/ExposureTkSummary.md) |
| `client.exposureUseDefinitions()` | 6 | [map/operations/ExposureUseDefinitions.md](map/operations/ExposureUseDefinitions.md) |
| `client.exposureUseSummary()` | 1 | [map/operations/ExposureUseSummary.md](map/operations/ExposureUseSummary.md) |
| `client.hazardAssayAnnotation()` | 9 | [map/operations/HazardAssayAnnotation.md](map/operations/HazardAssayAnnotation.md) |
| `client.hazardAssayBioactivity()` | 11 | [map/operations/HazardAssayBioactivity.md](map/operations/HazardAssayBioactivity.md) |
| `client.hazardAssayMc()` | 12 | [map/operations/HazardAssayMc.md](map/operations/HazardAssayMc.md) |
| `client.hazardAssaySc()` | 12 | [map/operations/HazardAssaySc.md](map/operations/HazardAssaySc.md) |
| `client.hazardAssessments()` | 6 | [map/operations/HazardAssessments.md](map/operations/HazardAssessments.md) |
| `client.hazardHtpp()` | 9 | [map/operations/HazardHtpp.md](map/operations/HazardHtpp.md) |
| `client.hazardHttr()` | 6 | [map/operations/HazardHttr.md](map/operations/HazardHttr.md) |
| `client.hazardInVivo()` | 3 | [map/operations/HazardInVivo.md](map/operations/HazardInVivo.md) |
| `client.hazardModelsSummary()` | 1 | [map/operations/HazardModelsSummary.md](map/operations/HazardModelsSummary.md) |
| `client.hazardOpera()` | 6 | [map/operations/HazardOpera.md](map/operations/HazardOpera.md) |
| `client.hazardSkinSensitization()` | 4 | [map/operations/HazardSkinSensitization.md](map/operations/HazardSkinSensitization.md) |
| `client.hazardToxCast()` | 6 | [map/operations/HazardToxCast.md](map/operations/HazardToxCast.md) |
| `client.platformApiKeys()` | 1 | [map/operations/PlatformApiKeys.md](map/operations/PlatformApiKeys.md) |
| `client.platformUiConfig()` | 5 | [map/operations/PlatformUiConfig.md](map/operations/PlatformUiConfig.md) |

---

## Models — where they live, how to build them

**Shapes live only in the source.** Every file under `src/main/kotlin/com/chemicalinsightsapi/models/`, `src/main/kotlin/com/chemicalinsightsapi/errors/`, `src/main/kotlin/com/chemicalinsightsapi/requests/` and the directories below them declares one public type, named after the file — an error's file also declares the exception its operation throws — and no two share a name, so a type name *is* its path. Take it from the operation's **Type sources** table, or build it from the kind's directory below. Never grep for a type.

| Group | Count | Directory (file = `<TypeName>.kt`) |
| --- | --- | --- |
| Classes (immutable, with a staged builder) | 290 | `src/main/kotlin/com/chemicalinsightsapi/models/` |
| anyOf (a sealed class with one arm per member type) | 2 | `src/main/kotlin/com/chemicalinsightsapi/models/anyof/` |
| Enums (open: a constant per value) | 31 | `src/main/kotlin/com/chemicalinsightsapi/models/enums/` |
| oneOf (a sealed class with one arm per member type) | 28 | `src/main/kotlin/com/chemicalinsightsapi/models/oneof/` |
| Typed error classes, each with the exception its operation throws | 194 | `src/main/kotlin/com/chemicalinsightsapi/errors/` |
| Request classes (one per operation that takes input; never serialized) | 186 | `src/main/kotlin/com/chemicalinsightsapi/requests/` |

Conventions: a class has no public constructor. `{Type}.builder()` asks for the required properties that have no default first, one setter after another in a fixed order, so leaving one out does not compile; the optional ones and `build()` follow, and `toBuilder()` returns a builder holding a copy. Hold a builder as `{Type}.FinalStage` after the required setters; the `Builder` class is private. Each property is read through a method of its own name, which returns `null` for an optional property the value lacks. A field's wire name is its `@SerialName` and often differs from the Java name — read it off the property, don't derive it. A oneOf or anyOf holds one of its member types: create it with a member's factory (`{Union}.of{Member}(…)`), and read it with that member's `Optional` accessor, its `is{Member}()` test, or `accept(visitor)`, whose `Visitor` has one method per member. Enums are **not** Java `enum`s — use the constants (`{Enum}.{CONSTANT}`); `value()` is the wire value, `known()` returns a Java `enum` to `switch` on whose `_UNKNOWN` member stands for a value the SDK does not declare, and `lookup(value)` returns the constant for a wire value as an `Optional`.

Packages by content (add an `import` accordingly):

| Contents | Package |
| --- | --- |
| The client and its configuration classes (root) | `com.chemicalinsightsapi` |
| Operation groups | `com.chemicalinsightsapi.api` — their async twins in `com.chemicalinsightsapi.api.async` |
| Classes (immutable, with a staged builder) | `com.chemicalinsightsapi.models` |
| anyOf (a sealed class with one arm per member type) | `com.chemicalinsightsapi.models.anyof` |
| Enums (open: a constant per value) | `com.chemicalinsightsapi.models.enums` |
| oneOf (a sealed class with one arm per member type) | `com.chemicalinsightsapi.models.oneof` |
| Typed error classes, each with the exception its operation throws | `com.chemicalinsightsapi.errors` |
| Request classes (one per operation that takes input; never serialized) | `com.chemicalinsightsapi.requests` |
| Servers and environments | `com.chemicalinsightsapi.servers` |
| Core runtime (`ApiResult`, `RawError`, the exceptions, the credential classes) | `com.chemicalinsightsapi.core.…` — each file's own package; open the file the row names |

---

## Servers & auth

**API key in the `x-api-key` header (`apiKeyHeader`).** Set `apiKeyHeader(key)` on the builder, or `apiKeyHeaderProvider(…)` with a `Supplier` asked on every request. API key sent in the x-api-key header. Request one with POST /apikey/request.

**API key in the `api_key` query parameter (`apiKeyQuery`).** Set `apiKeyQuery(key)` on the builder, or `apiKeyQueryProvider(…)` with a `Supplier` asked on every request. API key sent as the api_key query parameter. The header is preferred.

Operation blocks name their credential in an **Auth** bullet, by its builder setter; an operation whose spec declares no scheme carries no such bullet.

- `AND` — every credential listed must be configured; the call fails before anything is sent, naming each one that is not.
- `OR` — the first configured credential that applies is sent, in the order listed; a configured one that fails falls through to the next; when none is configured the call fails before anything is sent, naming all of them.
- `OR anonymous` — the operation accepts anonymous callers: it is authenticated when a whole alternative listed before it is configured (every credential in an AND group), and sent without credentials otherwise.
- `(scopes: …)` — the OAuth 2.0 scopes the operation's token is requested with.

A required credential you never configured fails the call with `AuthException` before anything is sent, so a `401` on an operation that requires a credential means the server rejected the one that was sent. A credential not set on the builder is read from an environment variable when the client is built; the README's **Credentials from environment variables** table names them. A value set on the builder wins.

**4 servers.** Base URLs, and the configuration class that overrides them through `serverConfiguration(ServerConfiguration)` on the builder (`src/main/kotlin/com/chemicalinsightsapi/ServerConfiguration.kt`):

| Server | Base URL | Configuration class |
| --- | --- | --- |
| `default_` | `https://api.chemicalinsights.ul.org` | `DefaultServerConfiguration` (`src/main/kotlin/com/chemicalinsightsapi/servers/DefaultServerConfiguration.kt`) |
| `secondary` | `http://localhost:9300` | `SecondaryServerConfiguration` (`src/main/kotlin/com/chemicalinsightsapi/servers/SecondaryServerConfiguration.kt`) |
| `tertiary` | `https://ulri-ci-api-dev-01.azurewebsites.net` | `TertiaryServerConfiguration` (`src/main/kotlin/com/chemicalinsightsapi/servers/TertiaryServerConfiguration.kt`) |
| `quaternary` | `https://ulri-ci-api-stg-01.azurewebsites.net` | `QuaternaryServerConfiguration` (`src/main/kotlin/com/chemicalinsightsapi/servers/QuaternaryServerConfiguration.kt`) |


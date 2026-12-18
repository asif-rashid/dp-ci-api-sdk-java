package com.chemicalinsightsapi.errors

import com.chemicalinsightsapi.core.errorresponse.ApiError
import com.chemicalinsightsapi.core.errorresponse.ErrorType
import com.chemicalinsightsapi.core.errorresponse.RawError
import com.chemicalinsightsapi.core.errorresponse.RawErrorType
import com.chemicalinsightsapi.core.exceptions.ApiErrorException
import com.chemicalinsightsapi.core.http.HttpResponse
import com.chemicalinsightsapi.core.models.CallContext
import com.chemicalinsightsapi.core.response.JsonResponse
import com.chemicalinsightsapi.models.ProblemDetail
import java.util.Objects
import java.util.Optional

class ExposureSearchCollectedFunctionalUseByCichemIdError
private constructor(
    private val problemDetailValue: ProblemDetail?,
    private val rawErrorValue: RawError?,
) : ApiError() {

    fun problemDetail(): Optional<ProblemDetail> = Optional.ofNullable(problemDetailValue)

    override fun rawError(): Optional<RawError> = Optional.ofNullable(rawErrorValue)

    @JvmSynthetic
    override fun toException(
        message: String,
        call: CallContext,
        statusCode: Int,
        headers: Map<String, List<String>>,
    ): ApiErrorException =
        ExposureSearchCollectedFunctionalUseByCichemIdException(
            message,
            call,
            statusCode,
            headers,
            this,
        )

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is ExposureSearchCollectedFunctionalUseByCichemIdError &&
                problemDetailValue == other.problemDetailValue &&
                rawErrorValue == other.rawErrorValue)

    override fun hashCode(): Int = Objects.hash(problemDetailValue, rawErrorValue)

    override fun toString(): String =
        "ExposureSearchCollectedFunctionalUseByCichemIdError{problemDetail=$problemDetailValue, rawError=$rawErrorValue}"

    internal companion object {
        private fun create(
            response: HttpResponse,
            call: CallContext,
        ): ExposureSearchCollectedFunctionalUseByCichemIdError =
            when (response.statusCode) {
                400,
                500 ->
                    ExposureSearchCollectedFunctionalUseByCichemIdError(
                        JsonResponse.of<ProblemDetail>().map(response, call),
                        null,
                    )
                else ->
                    ExposureSearchCollectedFunctionalUseByCichemIdError(
                        null,
                        RawErrorType.map(response, call),
                    )
            }

        val errorType: ErrorType<ExposureSearchCollectedFunctionalUseByCichemIdError> =
            ErrorType(::create)
    }
}

class ExposureSearchCollectedFunctionalUseByCichemIdException
internal constructor(
    message: String,
    call: CallContext,
    statusCode: Int,
    headers: Map<String, List<String>>,
    override val error: ExposureSearchCollectedFunctionalUseByCichemIdError,
) : ApiErrorException(message, call, statusCode, headers)

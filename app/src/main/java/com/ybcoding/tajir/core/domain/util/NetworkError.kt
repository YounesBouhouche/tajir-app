package com.ybcoding.tajir.core.domain.util

import kotlinx.serialization.Serializable
import com.ybcoding.tajir.R

@Serializable
enum class NetworkError(val code: Int, val messageRes: Int): Error {
    // 4xx Client Error codes
    BAD_REQUEST(400, R.string.error_bad_request),
    UNAUTHORIZED(401, R.string.error_unauthorized),
    PAYMENT_REQUIRED(402, R.string.error_payment_required),
    FORBIDDEN(403, R.string.error_forbidden),
    NOT_FOUND(404, R.string.error_not_found),
    METHOD_NOT_ALLOWED(405, R.string.error_method_not_allowed),
    NOT_ACCEPTABLE(406, R.string.error_not_acceptable),
    PROXY_AUTHENTICATION_REQUIRED(407, R.string.error_proxy_auth_required),
    REQUEST_TIMEOUT(408, R.string.error_request_timeout),
    CONFLICT(409, R.string.error_conflict),
    GONE(410, R.string.error_gone),
    LENGTH_REQUIRED(411, R.string.error_length_required),
    PRECONDITION_FAILED(412, R.string.error_precondition_failed),
    PAYLOAD_TOO_LARGE(413, R.string.error_payload_too_large),
    URI_TOO_LONG(414, R.string.error_uri_too_long),
    UNSUPPORTED_MEDIA_TYPE(415, R.string.error_unsupported_media_type),
    RANGE_NOT_SATISFIABLE(416, R.string.error_range_not_satisfiable),
    EXPECTATION_FAILED(417, R.string.error_expectation_failed),
    IM_A_TEAPOT(418, R.string.error_im_a_teapot),
    MISDIRECTED_REQUEST(421, R.string.error_misdirected_request),
    UNPROCESSABLE_ENTITY(422, R.string.error_unprocessable_entity),
    LOCKED(423, R.string.error_locked),
    FAILED_DEPENDENCY(424, R.string.error_failed_dependency),
    TOO_EARLY(425, R.string.error_too_early),
    UPGRADE_REQUIRED(426, R.string.error_upgrade_required),
    PRECONDITION_REQUIRED(428, R.string.error_precondition_required),
    TOO_MANY_REQUESTS(429, R.string.error_too_many_requests),
    REQUEST_HEADER_FIELDS_TOO_LARGE(431, R.string.error_request_header_too_large),
    UNAVAILABLE_FOR_LEGAL_REASONS(451, R.string.error_unavailable_legal_reasons),

    // 5xx Server Error codes
    INTERNAL_SERVER_ERROR(500, R.string.error_internal_server_error),
    NOT_IMPLEMENTED(501, R.string.error_not_implemented),
    BAD_GATEWAY(502, R.string.error_bad_gateway),
    SERVICE_UNAVAILABLE(503, R.string.error_service_unavailable),
    GATEWAY_TIMEOUT(504, R.string.error_gateway_timeout),
    HTTP_VERSION_NOT_SUPPORTED(505, R.string.error_http_version_not_supported),
    VARIANT_ALSO_NEGOTIATES(506, R.string.error_variant_also_negotiates),
    INSUFFICIENT_STORAGE(507, R.string.error_insufficient_storage),
    LOOP_DETECTED(508, R.string.error_loop_detected),
    NOT_EXTENDED(510, R.string.error_not_extended),
    NETWORK_AUTHENTICATION_REQUIRED(511, R.string.error_network_auth_required),

    // Custom network errors
    NO_INTERNET_CONNECTION(1000, R.string.no_internet_error),
    REQUEST_CANCELLED(1001, R.string.error_request_cancelled),
    SERIALIZATION_ERROR(1002, R.string.serialization_error),
    UNKNOWN_ERROR(1003, R.string.unknown_error);

    fun isClientError(): Boolean {
        return code in 400..499
    }
    fun isServerError(): Boolean {
        return code in 500..599
    }
    fun isConnectionError(): Boolean {
        return this == NO_INTERNET_CONNECTION || this == REQUEST_CANCELLED
    }

    companion object {
        fun fromCode(code: Int): NetworkError {
            return entries.find { it.code == code } ?: UNKNOWN_ERROR
        }


    }
}
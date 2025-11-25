package com.prototype.model.enums;

/**
 * Represents the processing status of an equipment-related request.
 *
 * <p>
 * This enumeration is used to indicate whether a request is pending,
 * successfully completed, or has encountered an issue during processing.
 * It provides a standardized way to report outcomes of system operations.
 * </p>
 */
public enum RequestStatus {

    /**
     * The request has been created and is awaiting processing.
     */
    PENDING,

    /**
     * The request was processed successfully.
     */
    SUCCESS,

    /**
     * An unexpected error occurred during request processing.
     */
    ERROR,

    /**
     * The request could not be completed due to a known or expected failure.
     */
    FAILED
}

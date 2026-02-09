package com.example.health;

/**
 * Simple DTO used to serialize error responses as JSON.
 */
public class ErrorResponse {
    private String status;
    private String message;

    /** No-arg constructor for deserialization. */
    public ErrorResponse() {}

    /**
     * Create a new ErrorResponse.
     * @param status short status (eg. "error")
     * @param message human-readable message
     */
    public ErrorResponse(String status, String message) {
        this.status = status;
        this.message = message;
    }

    /** @return status code string */
    public String getStatus() {
        return status;
    }

    /** @param status set status */
    public void setStatus(String status) {
        this.status = status;
    }

    /** @return human-readable message */
    public String getMessage() {
        return message;
    }

    /** @param message set the message */
    public void setMessage(String message) {
        this.message = message;
    }
}

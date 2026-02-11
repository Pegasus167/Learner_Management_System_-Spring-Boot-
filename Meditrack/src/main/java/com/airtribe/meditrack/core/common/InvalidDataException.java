package com.airtribe.meditrack.core.common;

/**
 * Exception thrown when invalid data is encountered.
 */
public class InvalidDataException extends Exception {
    public InvalidDataException(String message) {
        super(message);
    }

    public InvalidDataException(String message, Throwable cause) {
        super(message, cause);
    }
}

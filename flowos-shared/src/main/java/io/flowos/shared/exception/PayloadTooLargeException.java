package io.flowos.shared.exception;

public class PayloadTooLargeException extends RuntimeException {
    public PayloadTooLargeException(String message) { super(message); }
    public PayloadTooLargeException(String message, Throwable cause) { super(message, cause); }
}

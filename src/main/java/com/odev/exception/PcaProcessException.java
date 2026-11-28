package com.odev.exception;

public class PcaProcessException extends RuntimeException {

    public PcaProcessException(String message) {
        super(message);
    }

    public PcaProcessException(String message, Throwable cause) {
        super(message, cause);
    }
}
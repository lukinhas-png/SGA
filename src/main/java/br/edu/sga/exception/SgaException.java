package br.edu.sga.exception;

public class SgaException extends RuntimeException {
    public SgaException(String message) {
        super(message);
    }

    public SgaException(String message, Throwable cause) {
        super(message, cause);
    }
}

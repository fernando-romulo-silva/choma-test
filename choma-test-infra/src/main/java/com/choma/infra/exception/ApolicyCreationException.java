package com.choma.infra.exception;

public class ApolicyCreationException extends IllegalArgumentException {

    public ApolicyCreationException(final String message) {
        super(message);
    }
}

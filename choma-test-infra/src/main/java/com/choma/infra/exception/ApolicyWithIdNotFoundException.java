package com.choma.infra.exception;

public class ApolicyWithIdNotFoundException extends RuntimeException {

    public ApolicyWithIdNotFoundException(final Long id) {
        super("Apolicy with ID '%s' not found".formatted(id));
    }
}

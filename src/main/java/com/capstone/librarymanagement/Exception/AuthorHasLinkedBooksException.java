package com.capstone.librarymanagement.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class AuthorHasLinkedBooksException extends RuntimeException {
    public AuthorHasLinkedBooksException(String message) {
        super(message);
    }
}

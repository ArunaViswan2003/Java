package com.capstone.librarymanagement.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class BookHasActiveCopiesException extends RuntimeException{
    public BookHasActiveCopiesException(String message){
        super(message);
    }
}

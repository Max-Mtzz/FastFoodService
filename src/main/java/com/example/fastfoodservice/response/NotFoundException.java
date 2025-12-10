package com.example.fastfoodservice.response;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//Indica que cada vez que se lance esta excepción el servidor responderá con un estado HTTP 404 (NOT FOUND)
@ResponseStatus(HttpStatus.NOT_FOUND)
public class NotFoundException extends RuntimeException{

    //Constructor que recibe el mensaje de error
    public NotFoundException(String message){
        super(message);
    }
}

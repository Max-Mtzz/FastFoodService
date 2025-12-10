package com.example.fastfoodservice.response;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//Esta anotación indica que cuando se lance esta excepción
//Spring devolvera el código 400
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BadRequestException extends RuntimeException {

    //Constructor que recibe el mensaje de error
    public BadRequestException(String message){
        //Se envía el mensaje a la clase RuntimeException para que Spring lo incluya en la respuesta
        super(message);
    }
}
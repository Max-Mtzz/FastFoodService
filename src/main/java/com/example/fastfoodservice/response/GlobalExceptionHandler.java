package com.example.fastfoodservice.response;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

//Esta clase se encarga de manejar todas las excepciones
@ControllerAdvice
public class GlobalExceptionHandler {
    
    //Maneja las excepciones de tipo NotFoundException
    //Se activa cuando en cualquier parte del sistema se lanza esta excepción
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> handleNotFound(NotFoundException ex) {
        //Retorna una respuesta con código y un mensaje de error
        return ResponseEntity.status(404).body(new ErrorMsg(ex.getMessage()));
    }

    //Maneja las excepciones de tipo BadRequestException
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> handleBadRequest(BadRequestException ex) {
        //Retorna una respuesta con código 400 y el mensaje de error
        return ResponseEntity.status(400).body(new ErrorMsg(ex.getMessage()));
    }

    //Maneja errores cuando un parámetro de la URL no es del tipo esperado
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> handleTypeMismatch(Exception ex) {
        //Retorna un error indicando que el argumento es inválido
        return ResponseEntity.status(400).body(new ErrorMsg("Argumento inválido"));
    }

    //Maneja cualquier otra excepción no controlada específicamente
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleAll(Exception ex) {
        // Retorna un error 500 con el mensaje de la excepción
        return ResponseEntity.status(500).body(new ErrorMsg("Error interno: " + ex.getMessage()));
    }

    //Clase interna que se usa para devolver los mensajes de error en formato JSON
    static class ErrorMsg {
        public String mensaje;

        //Constructor que asigna el mensaje de error
        public ErrorMsg(String m) { 
            this.mensaje = m; 
        }
    }
}
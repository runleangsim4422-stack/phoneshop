package com.leangsim.phoneshope.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlogalExceptionHandler {

    @ExceptionHandler(APIException.class)
    public ResponseEntity<?> handleAPIException(APIException e){
        ErrorResponse errorResponse = new ErrorResponse(e.getStatus(),e.getMessage());
        return ResponseEntity
                .status(e.getStatus())
                .body(errorResponse);
    }

}

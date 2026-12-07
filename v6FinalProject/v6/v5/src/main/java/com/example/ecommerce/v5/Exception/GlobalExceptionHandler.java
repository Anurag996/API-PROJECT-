package com.example.ecommerce.v5.Exception;

import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public String handleStudentNotFoundException(UserNotFoundException ex) {

        return ex.getMessage();

    }





}

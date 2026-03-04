package com.example.tendermanagementNew.controller;

import com.example.tendermanagementNew.ErrorBean.CustomException;
import com.example.tendermanagementNew.ErrorBean.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MyExceptionHandler {
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException e){
        ErrorResponse errorResponse = new ErrorResponse(e.getHttpStatus() , e.getMsg());
        return ResponseEntity.ok(errorResponse);
    }
}

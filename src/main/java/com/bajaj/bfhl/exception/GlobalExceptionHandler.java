package com.bajaj.bfhl.exception;

import com.bajaj.bfhl.dto.BfhlResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Collections;

@ControllerAdvice
public class GlobalExceptionHandler {

    @Value("${bfhl.user-id}")
    private String userId;

    @Value("${bfhl.email}")
    private String email;

    @Value("${bfhl.roll-number}")
    private String rollNumber;

    @ExceptionHandler({HttpMessageNotReadableException.class, Exception.class})
    public ResponseEntity<BfhlResponseDto> handleException(Exception ex) {
        BfhlResponseDto errorResponse = new BfhlResponseDto(
                false,
                userId,
                email,
                rollNumber,
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                "0",
                ""
        );
        return ResponseEntity.badRequest().body(errorResponse);
    }
}

package com.example.EmployeePayrollManagement.exception;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpServerErrorException.InternalServerError;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GenericExceptionHandler {
	
	@ExceptionHandler(InternalServerError.class)
	public GlobalError handleResourceNotFound(Exception ex, WebRequest wB) {
		GlobalError errorData =  new GlobalError(
				LocalDateTime.now(), ex.getMessage(), wB.getDescription(false), "Unexpected server error");	
		
		return errorData;
	}
	
}

package com.example.EmployeePayrollManagement.exception;

import java.time.LocalDateTime;

import org.apache.coyote.BadRequestException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;



@RestControllerAdvice
public class MethodArgumentNotValidException {
	@ExceptionHandler(BadRequestException.class)
	public GlobalError handleResourceNotFound(Exception ex, WebRequest wB) {
		GlobalError errorData =  new GlobalError(
				LocalDateTime.now(), ex.getMessage(), wB.getDescription(false), "BAD(Requested) Data");	
		return errorData;
	}

}


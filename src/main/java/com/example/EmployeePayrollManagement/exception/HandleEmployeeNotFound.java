package com.example.EmployeePayrollManagement.exception;


import java.time.LocalDateTime;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpServerErrorException.InternalServerError;
import org.springframework.web.context.request.WebRequest;

import jakarta.validation.ConstraintViolationException;
 
@RestControllerAdvice
public class HandleEmployeeNotFound {
 
	@ExceptionHandler({ResourceNotFoundException.class})
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public GlobalError handleResourceNotFound(Exception ex, WebRequest wB) {
		 GlobalError  errorData = new  GlobalError (
				LocalDateTime.now(),ex.getMessage(),
				wB.getDescription(false),"EMPLOYEE NOT FOUND");
		return errorData;
	}
	
	@ExceptionHandler({InternalServerError.class, IllegalArgumentException.class, ConstraintViolationException.class})
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public GlobalError handleInternal(Exception ex, WebRequest wB) {
		 GlobalError  errorData = new  GlobalError (
				LocalDateTime.now(),ex.getMessage(),
				wB.getDescription(false),"EMPLOYEE NOT FOUND - InteRNal Error");
		return errorData;
	}
	
//	@ExceptionHandler({InternalServerError.class, IllegalArgumentException.class, ConstraintViolationException.class})
//	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
//	public String  handleInternal(Exception ex, WebRequest wB) {
////		 GlobalError  errorData = new  GlobalError (
////				LocalDateTime.now(),ex.getMessage(),
////				wB.getDescription(false),"EMPLOYEE NOT FOUND - InteRNal Error");
//		return "Voilation occured Type - ConstraintViolationException";
//	}
	
	
	@ExceptionHandler(BadRequestException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public GlobalError handleResourceNotFound3(Exception ex, WebRequest wB) {
		GlobalError errorData =  new GlobalError(
				LocalDateTime.now(), ex.getMessage(), wB.getDescription(false), "BAD(Requested) Data");	
		return errorData;
	}
	
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
//	@ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
	public ResponseEntity<String>  handleResourceNotFound3(Exception ex) {
		return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body("http method not allowed for this endpoint");
	}
	
	
}


 

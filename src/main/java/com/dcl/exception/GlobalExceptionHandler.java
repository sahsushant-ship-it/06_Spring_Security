package com.dcl.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(exception= AppException.class)
	public ResponseEntity<?> handleExcetion(AppException exception){
		return new ResponseEntity<>(exception.getMessage(),exception.getHttpStaus());
	}
	
	@ExceptionHandler(exception= Exception.class)
	public ResponseEntity<?> handleException(Exception exception){
		
		return new ResponseEntity<>("user already exists",HttpStatus.CONFLICT);
		
	}

}

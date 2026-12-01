package com.sumedh.urlshortner.exception;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(UrlNotFoundException.class)
	public ResponseEntity<?> urlNotFound(UrlNotFoundException urlNotFoundException,HttpServletRequest request){
//		(String timestamp, int status, String error, String message, String path) 
		ApiErrorResponse apiErrorResponse = new ApiErrorResponse(
																Instant.now().toString(),
																HttpStatus.NOT_FOUND.value(),
																HttpStatus.NOT_FOUND.getReasonPhrase(),
																urlNotFoundException.getMessage(),
																request.getRequestURI()
																);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiErrorResponse);														 
	}
	
}

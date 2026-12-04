package com.sumedh.urlshortner.exception;

import java.time.Instant;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.validation.FieldError;

@RestControllerAdvice
public class GlobalExceptionHandler {
	//short code found but url not found exception 
	//short code not found exception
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
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidationError( MethodArgumentNotValidException methodArgumentNotValidException,HttpServletRequest request) {
	    // Return HTTP 400 Bad Request
		List<FieldError> fieldErrors = methodArgumentNotValidException.getBindingResult().getFieldErrors();

		StringBuilder message = new StringBuilder();

		for (FieldError error : fieldErrors) {

		    if (message.length() > 0) {
		        message.append(", ");
		    }

		    message.append(error.getField())
		           .append(": ")
		           .append(error.getDefaultMessage());
		}

		String finalMessage = message.toString();
		
		ApiErrorResponse apiErrorResponse = new ApiErrorResponse(
				Instant.now().toString(),
				HttpStatus.BAD_REQUEST.value(),
				HttpStatus.BAD_REQUEST.getReasonPhrase(),
				finalMessage,
				request.getRequestURI()
				);
	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiErrorResponse);
		
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiErrorResponse> handleGenericException(
	        Exception ex, HttpServletRequest request) {

	    ApiErrorResponse response = new ApiErrorResponse(
	            Instant.now().toString(),
	            HttpStatus.INTERNAL_SERVER_ERROR.value(),
	            HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
	            "An unexpected error occurred",
	            request.getRequestURI()
	    );

	    return ResponseEntity
	            .status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(response);
	}
	
}

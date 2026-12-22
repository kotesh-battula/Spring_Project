package com.example.spring.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidateException(MethodArgumentNotValidException e)
	{
		Map<String,String> errors=new HashMap<>();
		List<FieldError> error=e.getBindingResult().getFieldErrors();
		for(FieldError er:error)
		{
			errors.put(er.getField(),er.getDefaultMessage());
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, String>> integrityDuplicateException(DataIntegrityViolationException e)
	{
		Map<String,String> errors=new HashMap<>();
		errors.put("error","Emai is already existed");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	}
	
	 
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException e)
	{
		Map<String,String> errors=new HashMap<>();
		errors.put("Error",e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
	}
}

package com.expenses.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.expenses.exception.RecordNotFoundException;

@RestControllerAdvice
public class AplicationControllerAdvice {
	
	/** 
	 * 
	 * Método verifica Id não encontrado de uma entidade.
	 * 
	 * @param RecordNotFoundException
	 * 
	 * */
	@ExceptionHandler(RecordNotFoundException.class)
	@ResponseStatus(code = HttpStatus.NOT_FOUND)
	public String handleNotFoundException(RecordNotFoundException ex) {
		return ex.getMessage();
	}
	
	/** 
	 * 
	 * Método verifica validações de preenchimento
	 * 
	 * @param MethodArgumentNotValidException
	 * 
	 * */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
	public String handleValidation(MethodArgumentNotValidException ex) {
		return ex.getBindingResult().getFieldErrors().stream()
				.map(error -> error.getField() + " " + error.getDefaultMessage())
				.reduce("", (acc, error) -> acc + error + "\n");
	}
	
//	@ResponseStatus(code = HttpStatus.BAD_REQUEST)
//	@ExceptionHandler(MethodArgumentNotValidException.class)
//	ProblemDetail handleValidation(MethodArgumentNotValidException exception) {
//		
//		ProblemDetail problemDetail =  ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
//		
//		List<String> errors = new ArrayList<>();
//		List<FieldError> fieldErrors = exception.getFieldErrors();
//		
//		for (FieldError error: fieldErrors) {
//			errors.add(error.getDefaultMessage());
//		}
//		
//		problemDetail.setProperty("errors", errors);
//		
//		return problemDetail;
//	}

}

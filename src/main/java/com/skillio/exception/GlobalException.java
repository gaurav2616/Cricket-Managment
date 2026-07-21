package com.skillio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.skillio.model.ExceptionDTO;

@RestControllerAdvice
public class GlobalException {
     
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ExceptionDTO> changeException(NotFoundException nt) {
		ExceptionDTO ex=new ExceptionDTO();
		ex.setError(nt.getMessage());
		ex.setPath(nt.getMessage());
		ex.setStauts(HttpStatus.NOT_FOUND.value());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex);
	}
}

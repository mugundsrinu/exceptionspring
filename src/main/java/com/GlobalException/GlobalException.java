package com.GlobalException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
@ExceptionHandler(IDNotFoundException.class)
public ResponseEntity<Object> get(IDNotFoundException e) {
	return new ResponseEntity<Object>(e.getMessage(),HttpStatus.NOT_FOUND);
}	
@ExceptionHandler(nameNotFoundException.class)
public ResponseEntity<Object> getna(nameNotFoundException d) {
	return new ResponseEntity<Object>(d.getMessage(),HttpStatus.NOT_FOUND);
}
@ExceptionHandler(salaryNotFoundException.class)
public ResponseEntity<Object> getsa(salaryNotFoundException s) {
	return new ResponseEntity<Object>(s.getMessage(),HttpStatus.NOT_FOUND);
}
//@ExceptionHandler(salaryNotFoundException.class)
//public ResponseEntity <Object> getobid(salaryNotFoundException a) {
//	return new ResponseEntity <Object>(a.getMessage(),HttpStatus.NOT_FOUND);
//}
}

package com.country.egrovement.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse>handlerException(Exception e){
		ErrorResponse errResp = new ErrorResponse();
		errResp.setMessage(e.getMessage());
		errResp.setStatus(HttpStatus.NOT_FOUND.value());
		errResp.setTimeStamp(System.currentTimeMillis());
		return new ResponseEntity<>(errResp,HttpStatus.NOT_FOUND);
	}
	
	// category
	@ExceptionHandler(CatNotFoundException.class)
	public ResponseEntity<ErrorResponse>handlerException(CatNotFoundException e){
		ErrorResponse errResp = new ErrorResponse();
		errResp.setMessage(e.getMessage());
		errResp.setStatus(HttpStatus.NOT_FOUND.value());
		errResp.setTimeStamp(System.currentTimeMillis());
		return new ResponseEntity<>(errResp, HttpStatus.NOT_FOUND);
	}
	
	// subcat
	@ExceptionHandler(SubcatNotFoundException.class)
	public ResponseEntity<ErrorResponse>handlerException(SubcatNotFoundException e){
		ErrorResponse errResp = new ErrorResponse();
		errResp.setMessage(e.getMessage());
		errResp.setStatus(HttpStatus.NOT_FOUND.value());
		errResp.setTimeStamp(System.currentTimeMillis());
		return new ResponseEntity<>(errResp,HttpStatus.NOT_FOUND);
	}
	
	// childcat
		@ExceptionHandler(ChildcatNotFoundException.class)
		public ResponseEntity<ErrorResponse>handlerException(ChildcatNotFoundException e){
			ErrorResponse errResp = new ErrorResponse();
			errResp.setMessage(e.getMessage());
			errResp.setStatus(HttpStatus.NOT_FOUND.value());
			errResp.setTimeStamp(System.currentTimeMillis());
			return new ResponseEntity<>(errResp,HttpStatus.NOT_FOUND);
		}
		
		// tag
		@ExceptionHandler(TagNotFoundException.class)
		public ResponseEntity<ErrorResponse>handelException(TagNotFoundException e){
			ErrorResponse errResp = new ErrorResponse();
			errResp.setMessage(e.getMessage());
			errResp.setStatus(HttpStatus.NOT_FOUND.value());
			errResp.setTimeStamp(System.currentTimeMillis());
			return new ResponseEntity<>(errResp,HttpStatus.NOT_FOUND);
		}
		
		// Role
				@ExceptionHandler(RoleNotFoundException.class)
				public ResponseEntity<ErrorResponse>handelException(RoleNotFoundException e){
					ErrorResponse errResp = new ErrorResponse();
					errResp.setMessage(e.getMessage());
					errResp.setStatus(HttpStatus.NOT_FOUND.value());
					errResp.setTimeStamp(System.currentTimeMillis());
					return new ResponseEntity<>(errResp,HttpStatus.NOT_FOUND);
				}
				
		// User
				@ExceptionHandler(UserNotFoundException.class)
				public ResponseEntity<ErrorResponse>handleException(UserNotFoundException e){
					ErrorResponse errResp = new ErrorResponse();
					errResp.setMessage(e.getMessage());
					errResp.setStatus(HttpStatus.NOT_FOUND.value());
					errResp.setTimeStamp(System.currentTimeMillis());
					return new ResponseEntity<>(errResp,HttpStatus.NOT_FOUND);
				}
	
		// Product
				@ExceptionHandler(ProductNotFoundException.class)
				public ResponseEntity<ErrorResponse>handleException(ProductNotFoundException e){
					ErrorResponse errResp = new ErrorResponse();
					errResp.setMessage(e.getMessage());
					errResp.setStatus(HttpStatus.NOT_FOUND.value());
					errResp.setTimeStamp(System.currentTimeMillis());
					return new ResponseEntity<>(errResp,HttpStatus.NOT_FOUND);
				}
				
		// Order
				@ExceptionHandler(OrderNotFoundException.class)
				public ResponseEntity<ErrorResponse>handleException(OrderNotFoundException e){
					ErrorResponse errResp = new ErrorResponse();
					errResp.setMessage(e.getMessage());
					errResp.setStatus(HttpStatus.NOT_FOUND.value());
					errResp.setTimeStamp(System.currentTimeMillis());
					return new ResponseEntity<>(errResp,HttpStatus.NOT_FOUND);
				}
	
		// SaveFile
				@ExceptionHandler(FileSaveErrorException.class)
				public ResponseEntity<ErrorResponse>handleException(FileSaveErrorException e){
					ErrorResponse errResp = new ErrorResponse();
					errResp.setMessage(e.getMessage());
					errResp.setStatus(HttpStatus.NOT_FOUND.value());
					errResp.setTimeStamp(System.currentTimeMillis());
					return new ResponseEntity<>(errResp,HttpStatus.NOT_FOUND);
				}
 
}

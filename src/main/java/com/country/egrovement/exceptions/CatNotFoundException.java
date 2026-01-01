package com.country.egrovement.exceptions;

public class CatNotFoundException extends RuntimeException{

	public CatNotFoundException(String message) {
		super(message);
	}
}

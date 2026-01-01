package com.country.egrovement.exceptions;

import lombok.Data;

@Data
public class ErrorResponse {

	private String message;
	private int status;
	private Long timeStamp;
}

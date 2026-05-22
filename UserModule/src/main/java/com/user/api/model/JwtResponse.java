package com.user.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class JwtResponse {
	
	@JsonProperty("isValid")
	private boolean isValid;
	
	@JsonProperty("message")
	private String message;

}

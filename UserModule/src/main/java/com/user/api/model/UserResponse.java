package com.user.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class UserResponse<T> {
	
	@JsonProperty("Response")
	private T data;
	
	@JsonProperty("error")
	private String error;

}

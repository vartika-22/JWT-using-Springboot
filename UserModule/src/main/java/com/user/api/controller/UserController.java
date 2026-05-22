package com.user.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.user.api.config.JwtConfig;
import com.user.api.model.JwtResponse;
import com.user.api.model.UserData;
import com.user.api.model.UserResponse;
import com.user.api.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService service;
	
	@Autowired
	private JwtConfig jwtConfig;
	
	@GetMapping("/test")
	public String test(
			@RequestBody UserData data) {
		UserData user = service.getUserByUsername(data.getUsername());
		
		if(user != null && data.getUserpassword().equals(user.getUserpassword())) {
			return "Valid request";
		}else {
		return "hello";
		}
	}
	
	@GetMapping("/token")
	public String getToken(
			@RequestHeader String username,
			@RequestHeader String password) {
		UserData user = service.getUserByUsername(username);
		if( user != null && user.getUserpassword().equals(password)) {
			return jwtConfig.generateToke(username);
		} else {
			return "Invalid Credentials";
		}		
	}
	
	@GetMapping("/users")
	public ResponseEntity<UserResponse<List<UserData>>> getUsers(
			@RequestHeader("Authorization") String authToken ) {
		String token = authToken.replace("Bearer", "");
		UserResponse<List<UserData>> response = new UserResponse<>();
		JwtResponse authenticated = jwtConfig.validateToken(token);
		if(authenticated.isValid()) {
			List<UserData> serviceRes =  service.getAllUsers();
			response.setData(serviceRes);
		}else {
			response.setError(authenticated.getMessage());
		}
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@GetMapping("/users/{id}")
	public UserData getUsersById(
			@PathVariable int id
			) {
		return service.getUserById(id);
	}
	
	@PostMapping("/addUser")
	public UserData addUser(
	@RequestBody UserData data) {
		return service.save(data);
	}
	

}

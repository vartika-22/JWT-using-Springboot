package com.user.api.service;

import java.util.List;

import com.user.api.model.UserData;

public interface UserService {
	
	public List<UserData> getAllUsers();
	
	public UserData getUserById(int s);
	
	public UserData save(UserData userdata);
	public UserData getUserByUsername(String userName);
	

}

package com.user.api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.api.UserRepository;
import com.user.api.model.UserData;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository repository;

	@Override
	public List<UserData> getAllUsers() {
		
		return repository.findAll();
	}

	@Override
	public UserData getUserById(int s) {
		// TODO Auto-generated method stub
		return repository.findById(s);
	}

	@Override
	public UserData save(UserData userdata) {
		return repository.save(userdata);
	}
	
	@Override
	public UserData getUserByUsername(String userName) {
		return repository.findByUsername(userName);
	}

}

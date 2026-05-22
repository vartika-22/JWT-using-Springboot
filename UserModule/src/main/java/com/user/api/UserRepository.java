package com.user.api;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.user.api.model.UserData;

@Repository
public interface UserRepository extends JpaRepository<UserData, Long> {

	List<UserData> findAll();
	
	UserData findById(int id);
	UserData findByUsername(String username);
	
}

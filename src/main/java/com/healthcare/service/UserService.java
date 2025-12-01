package com.healthcare.service;

import java.util.List;

import com.healthcare.entity.User;

public interface UserService {
	
	void saveUser(User user);
	void updateUser(User user);
	void deleteUser(int id);
	User getbyUserId(int id);
	List<User> getAllUsers();
	User getUserByUsername(String username);
}

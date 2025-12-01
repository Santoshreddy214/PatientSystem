package com.healthcare.dao;

import java.util.List;

import com.healthcare.entity.User;

public interface UserDao {
	
	void save(User user);
	void update(User user);
	void delete(int id);
	User getbyId(int id);
	List<User> getAll();
	User getUserByUsername(String username);
	
}

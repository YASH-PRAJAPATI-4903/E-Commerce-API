package com.yash.service;

import com.yash.exception.UserException;
import com.yash.model.User;

public interface UserService {

	public User findUserById(Long userId) throws UserException;
	
	public User findUserProfileByJwt(String Jwt) throws UserException;
}

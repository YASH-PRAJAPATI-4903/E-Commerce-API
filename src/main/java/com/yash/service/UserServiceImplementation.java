package com.yash.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.yash.config.JwtProvider;
import com.yash.exception.UserException;
import com.yash.model.User;
import com.yash.repository.UserRepository;

@Service
public class UserServiceImplementation implements UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtProvider jwtProvider;

	@Override
	public User findUserById(Long userId) throws UserException {
		
		Optional<User> user = userRepository.findById(userId);
		if(user.isPresent()) {
			return user.get();
		}
		
		throw new UserException("user not found of exception: " + userId);
	}

	@Override
	public User findUserProfileByJwt(String jwt) throws UserException {
		
//		System.out.println("4. jwt " + jwt);
		
		String email = jwtProvider.getEmailFromToken(jwt);
		
//		System.out.println("5. email " + email);
		
		User user = userRepository.findByEmail(email);
		
		if(user==null)
			throw new UserException("User not found: " + email);
		
		return user;
	}

}
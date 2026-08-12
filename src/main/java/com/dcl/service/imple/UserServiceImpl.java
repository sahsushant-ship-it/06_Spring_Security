package com.dcl.service.imple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.dcl.dto.UserDto;
import com.dcl.entity.Users;
import com.dcl.repo.UserRepo;
import com.dcl.request.RegisterRequest;
import com.dcl.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepo urepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public UserDto register(RegisterRequest request) {
		Users alreadyExists=urepo.findByEmail(request.getEmail()).orElse(null);
		if(alreadyExists!=null) {
			throw new  RuntimeException("This Email is alreadt exists!");
		}
		Users user = new Users();
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user=urepo.save(user);
		
		UserDto dto = new UserDto();
		dto.setUserId(user.getUserId());
		dto.setEmail(user.getEmail());
		dto.setCreatedAt(user.getCreatedAt());
		return dto;
	}

}

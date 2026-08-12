package com.dcl.service.imple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.dto.UserDto;
import com.dcl.entity.User;
import com.dcl.repo.UserRepo;
import com.dcl.request.RegisterRequest;
import com.dcl.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepo urepo;

	@Override
	public UserDto register(RegisterRequest request) {
		User alreadyExists=urepo.findByEmail(request.getEmail()).orElse(null);
		if(alreadyExists!=null) {
			throw new  RuntimeException("This Email is alreadt exists!");
		}
		User user = new User();
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		user=urepo.save(user);
		
		UserDto dto = new UserDto();
		dto.setUserId(user.getUserId());
		dto.setEmail(user.getEmail());
		dto.setCreatedAt(user.getCreatedAt());
		return dto;
	}

}

package com.dcl.controller;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dcl.dto.UserDto;
import com.dcl.request.RegisterRequest;
import com.dcl.response.ApiResponse;
import com.dcl.service.UserService;


@RestController
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService uservice;
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequest request){
		
		UserDto dto =uservice.register(request);
		
		ApiResponse<?> response= new ApiResponse<>("User Registered Successfully", dto, HttpStatus.OK);
		return ResponseEntity.ok(response);
		
		
//		return ResponseEntity.ok(new ApiResponse<T>("User Registered Successfully", dto, HttpStatus.OK));
		
	}

}

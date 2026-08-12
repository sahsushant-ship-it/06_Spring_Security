package com.dcl.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.dcl.entity.Users;
import com.dcl.repo.UserRepo;

@Service
public class CustomerUserdetailsService implements UserDetailsService {
	
	
	@Autowired
	private UserRepo urepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users user = urepo.findByEmail(username)
					.orElseThrow(()-> new UsernameNotFoundException("User not found with email: " +username));
		return User.builder()
				.username(user.getEmail())
				.password(user.getPassword())
				.roles("USER")
				.build();
	}

}

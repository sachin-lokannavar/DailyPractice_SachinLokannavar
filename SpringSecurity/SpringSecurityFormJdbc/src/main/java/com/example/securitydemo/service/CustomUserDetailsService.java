package com.example.securitydemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.securitydemo.entity.AppUser;
import com.example.securitydemo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
	public CustomUserDetailsService() {
		this.repo = null;
		super();
		// TODO Auto-generated constructor stub
	}

	public CustomUserDetailsService(UserRepository repo) {
		super();
		this.repo = repo;
	}

	@Autowired 
	private final UserRepository repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		AppUser user = repo.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("user not found: " + username));
		return new User( 
						user.getUsername(),
						user.getPassword(),
						List.of(new SimpleGrantedAuthority(user.getRole()))
								
						);
	}

}
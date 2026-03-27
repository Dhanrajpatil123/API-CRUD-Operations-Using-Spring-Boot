package com.dhanraj.service_implementation;

import org.springframework.boot.autoconfigure.info.ProjectInfoProperties.Build;
import org.springframework.stereotype.Service;

import com.dhanraj.dto.AuthResponse;
import com.dhanraj.dto.LoginRequest;
import com.dhanraj.dto.RegisterRequest;
import com.dhanraj.model.User;
import com.dhanraj.repository.userRepository;
import com.dhanraj.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
	
	
	private final userRepository userRepository;
	

	@Override
	public AuthResponse register(RegisterRequest request) {
		
		if(this.userRepository.existsByEmail(request.getEmail()))
			throw new RuntimeException("Email already register");
		
		
		User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword()) // plain text
                .build();
		
		this.userRepository.save(user);
		
		return new AuthResponse(
				"User Register Successfully",
				user.getName(),
				user.getEmail()
				);
		
	}

	@Override
	public AuthResponse login(LoginRequest request) {
		
		User user = this.userRepository.findByEmail(request.getEmail())
				.orElseThrow(() -> new RuntimeException("User not found"));
		
		
		if (! user.getPassword().equals(request.getPassword())){
			throw new RuntimeException("Invalid Credentials");
		}
		
		
		return new AuthResponse(
					"Login Successfull",
					user.getName(),
					user.getEmail()
				);
	}

//	@Override
//	public AuthResponse getUserByEmail(String email) {
//		
//		User user = this.userRepository.get
//		
//		return null;
//	}

	
	
	
}

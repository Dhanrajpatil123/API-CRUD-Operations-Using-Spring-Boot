package com.dhanraj.service;

import com.dhanraj.dto.AuthResponse;
import com.dhanraj.dto.LoginRequest;
import com.dhanraj.dto.RegisterRequest;

public interface AuthService {
	
	AuthResponse register(RegisterRequest request);
	
	AuthResponse login(LoginRequest request);
	
//	AuthResponse getUserByEmail(String email);

}

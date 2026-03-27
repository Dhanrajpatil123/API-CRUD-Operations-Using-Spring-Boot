package com.dhanraj.repository; 

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.model.User;

public interface userRepository extends JpaRepository<User, Integer>{

	Optional<User> findByEmail(String email);
	
	boolean existsByEmail(String email);
	
}

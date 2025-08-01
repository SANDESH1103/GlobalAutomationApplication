package com.systemax.selenium.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.systemax.selenium.model.Users;
import com.systemax.selenium.repository.UsersRepository;

import jakarta.servlet.http.HttpSession;


@RestController
@RequestMapping("/users")
public class UsersController {
   @Autowired
	private UsersRepository usersRepository;
	@PostMapping
	public void createUser(@RequestBody Users users) {
		usersRepository.save(users);
	}
	
	@GetMapping("/session")
    public ResponseEntity<String> getSession(HttpSession session) {
        String sessionId = session.getId();
        return ResponseEntity.ok("Session ID: " + sessionId);
    }

	
	public String getCurrentUsername() {
	    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    if (authentication != null && authentication.isAuthenticated()) {
	        return authentication.getName();
	    }
	    return null;
	}

}

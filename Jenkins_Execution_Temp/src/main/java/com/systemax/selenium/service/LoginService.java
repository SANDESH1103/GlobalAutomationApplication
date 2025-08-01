package com.systemax.selenium.service;

import org.springframework.stereotype.Service;

@Service
public class LoginService {

	public boolean validateUser(String userid, String password) {
		boolean isUserCredentialsMatch=userid.equalsIgnoreCase("Sandesh")||userid.equalsIgnoreCase("Rohit");

		return isUserCredentialsMatch && password.equalsIgnoreCase("Test");
	}

}
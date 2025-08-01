package com.systemax.selenium.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.systemax.selenium.action.GlobalVariables;
import com.systemax.selenium.controller.UsersController;
import com.systemax.selenium.model.Users;
import com.systemax.selenium.repository.UsersRepository;

@Service
public class UsersService implements UserDetailsService  {
    @Autowired
    private UsersRepository usersRepository;


    @Autowired
    private PasswordEncoder passwordEncoder;
    
    UsersController usersController=new UsersController();
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = usersRepository.findByUsername(username);
        if (users == null) {
            throw new UsernameNotFoundException("User not found");
        }
        //GlobalVariables.userName = users.getUsername();
         //GlobalVariables.userName = usersController.getCurrentUsername();
        return new org.springframework.security.core.userdetails.User(users.getUsername(), users.getPassword(),new ArrayList<>());
    }
//	@Override
//	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//	System.out.println("username -----------> "+username);
//	
//	System.out.println("UserDetails------------------------> "+usersRepository.findByusername(username));
//	
//	 return usersRepository.findByusername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//	}

    public boolean checkPassword(String rawPassword, String encodedPassword) {
    	System.out.println("rawPassword --> "+rawPassword);
    	System.out.println("encodedPassword --> "+encodedPassword);
        return passwordEncoder.matches(passwordEncoder.encode(rawPassword), encodedPassword);
    }
   
	
	  public Users saveUser(Users user) {
	        return usersRepository.save(user);
	    }
}

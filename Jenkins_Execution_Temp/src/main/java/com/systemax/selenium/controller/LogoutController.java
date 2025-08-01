package com.systemax.selenium.controller;




import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpSession;
	 @RestController
	public class LogoutController {
	 
		 @RequestMapping(value = "/logout", method = RequestMethod.POST)
	    public String logout(HttpSession session) {
			
	        session.invalidate(); // Destroy the session
//	        //return "redirect:/login?logout";// Redirect to your login page
//	        
	        return "User logout sucessfully....."; 
	    }
//	 
//	    @RequestMapping("/login?logout")
//	    public String loginPage() {
//	        return "/login?logout"; // Assuming you have a login.jsp mapped
//	    }
	}
	 


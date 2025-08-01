package com.systemax.selenium.controller;




import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttributes;
@Controller
@SessionAttributes("name")

public class LoginController {

//	@Autowired
//	LoginService service;
//	@Autowired
//	UsersService uservice;
//
//	 
//	 Users user=new Users();
//	@RequestMapping(value = "/login", method = RequestMethod.GET)
//	public String showLoginPage(ModelMap model) {
//		return "login";
//	}
//
//	@RequestMapping(value = "/login", method = RequestMethod.POST)
//	public String showWelcomePage(ModelMap model, @RequestParam String name, @RequestParam String password) {
//
//		boolean isValidUser = service.validateUser(name, password);
//
//		System.out.println("isValidUser=> " + isValidUser) ;
//		if (!isValidUser) {
//			model.put("errorMessage", "Invalid Credentials");
//			return "login";
//		}
//		model.put("name", name);
//		model.put("password", password);
//		return "welcome";
//	}


 @RequestMapping(value = "/login", method = RequestMethod.GET)

    public String login() { 
	        return "automationExectionHomePage"; // Redirect to your login page
	       // return "login"; // Redirect to your login page
    }
 
 @RequestMapping(value = "/login?logout", method = RequestMethod.GET)

 public String homepage() { 
	        return "automationExectionHomePage"; // Redirect to your login page
 }
 
 @RequestMapping(value = "/WEB-INF/jsp/automationExectionHomePage.jsp?logout&continue", method = RequestMethod.GET)

 public String AfterLogoutLOginHomepage() { 
	        return "automationExectionHomePage"; // Redirect to your login page
 }

//	 @RequestMapping("/login?logout")
//    //@RequestMapping("/login?logout")
//    public String homepage() { 
//        return "/automationExectionHomePage"; // Redirect to your login page
//    }
}
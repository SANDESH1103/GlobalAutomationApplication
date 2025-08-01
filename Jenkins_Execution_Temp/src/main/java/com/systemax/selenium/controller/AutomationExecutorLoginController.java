package com.systemax.selenium.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.testng.Assert;

import com.systemax.selenium.action.GlobalVariables;
import com.systemax.selenium.model.Users;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.service.LoginService;
import com.systemax.selenium.utility.ExcelUtils;

@Controller
@SessionAttributes("name")
public class AutomationExecutorLoginController {

	@Autowired
	LoginService service;
	
	

	@RequestMapping(value = "/automationExecutorLogin", method = RequestMethod.GET)
	public String showLoginPage(ModelMap model) {
		return "automationExecutorLogin";
	}

	@RequestMapping(value = "/automationExecutorLogin", method = RequestMethod.POST)
	public String showWelcomePage(ModelMap model, @RequestParam String name, @RequestParam String password) {
	
		
		GlobalVariables.userName = name;

		System.out.println("Username =" + GlobalVariables.userName);
		boolean isValidUser = service.validateUser(name, password);

		String output = "";
		String parag = "";

		System.out.println("isValidUser=> " + isValidUser);
		if (!isValidUser) {
			model.put("errorMessage", "Invalid Credentials");
			return "automationExecutorLogin";
		}else {
		//System.out.println("User => "+name+" logged in at --> "+CommonMethods.getCurrentDateTimeMMDDHHSS());
		model.put("name", name);
		model.put("password", password);
		
		//ExcelUtils. handleExcelUploadDynamically();
		return "automationExectionHomePage";
		//return "excelUpload";
		}
		
	
	}
	



}
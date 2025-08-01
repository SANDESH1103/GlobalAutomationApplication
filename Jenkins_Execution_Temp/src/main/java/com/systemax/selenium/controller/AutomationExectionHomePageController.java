package com.systemax.selenium.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.systemax.selenium.action.GlobalVariables;
import com.systemax.selenium.model.Users;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.service.LoginService;
import com.systemax.selenium.utility.ExcelUtils;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
@SessionAttributes("name")
//public class AutomationExectionHomePageController extends HttpServlet{
	public class AutomationExectionHomePageController {
//@Autowired	
//HttpServletRequest req;
	String strUsername="";
	LoginService service;
	Users users= new Users();
	@RequestMapping(value = "/automationExectionHomePage", method = RequestMethod.GET)
	public String showHomePage(ModelMap model)  {
		
//		String Username= req .getParameter("username");
//		System.out.println(" ---> "+Username);
//		GlobalVariables.userName=Username;
//		String name = (String) model.get("name");
//		System.out.println("User => "+name+" logged in at --> "+CommonMethods.getCurrentDateTimeMMDDHHSS());
	
	
		return "automationExectionHomePage";
	}
//	@Override@RequestMapping(value = "/automationExectionHomePage", method = RequestMethod.GET)
//	 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		 //strUsername=req.getParameter("username");
//			strUsername=users.getUsername();
//			System.out.println("User => "+strUsername+" logged in at --> "+CommonMethods.getCurrentDateTimeMMDDHHSS());
//			GlobalVariables.userName=strUsername;
//			ExcelUtils.handleExcelUploadDynamically();
//	       RequestDispatcher rd=req.getRequestDispatcher("/automationExectionHomePage.jsp");
//	       rd.forward(req, resp);
//	    }
	
}
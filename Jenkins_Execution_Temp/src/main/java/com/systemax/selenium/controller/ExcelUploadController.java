package com.systemax.selenium.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.systemax.selenium.action.GlobalVariables;

@Controller
@SessionAttributes("name")
public class ExcelUploadController {
	
	@RequestMapping(value = "/excelUpload", method = RequestMethod.GET)
	public String handleExcelUploadDynamically() {
		GlobalVariables.MainDataExcelPath= GlobalVariables.projectFolderPath
				+ "//src//test//resources//MSWEBTestData.xlsm";
		try {
			if(GlobalVariables.userName.equalsIgnoreCase("AutomationUser")) {
				GlobalVariables.MainDataExcelPath= GlobalVariables.projectFolderPath
						+ "//src//test//resources//MSWEBTestData.xlsm";
			}else if(GlobalVariables.userName.equalsIgnoreCase("AutomationUser1")) {
				GlobalVariables.MainDataExcelPath = GlobalVariables.projectFolderPath
						+ "//src//test//resources//MSWEBTestData1.xlsm";
			}
	
			
		}catch(Exception e) {
			System.out.println("Excel not upload sucessfully..");
			return "login";
		}
		System.out.println("Main test data excel path --> "+GlobalVariables.MainDataExcelPath);
		return "automationExectionHomePage";
	}
}

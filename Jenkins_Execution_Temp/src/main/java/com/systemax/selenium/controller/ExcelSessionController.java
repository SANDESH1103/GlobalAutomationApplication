package com.systemax.selenium.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.systemax.selenium.action.GlobalVariables;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import  org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/excel")

public class ExcelSessionController {
//HttpSession session;
	 private static final Path USER_FILES_DIR = Paths.get("src/test/resources");
	 
	    // Step 1: Prepare session folder and copy user file
	    @GetMapping("/prepare")
	    public ResponseEntity<String> prepareUserExcel(HttpServletRequest request,String username) throws IOException {
	    
	    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    	//username=GlobalVariables.userName;
	    	username = authentication.getName();
	        String sessionId = request.getSession().getId();
	        Path sessionDir = getSessionDir(sessionId);
	        Files.createDirectories(sessionDir);
	      
	        Path sourceFile = USER_FILES_DIR.resolve("MSWEBTestData_"+username + ".xlsm");
	        Path targetFile = sessionDir.resolve("MSWEBTestData_"+username + ".xlsm");
	 
	        if (Files.notExists(sourceFile)) {
	            return ResponseEntity.badRequest().body("Excel file not found for user: " + username);
	        }
	 
	        Files.copy(sourceFile, targetFile, StandardCopyOption.REPLACE_EXISTING);
	       // session.setAttribute(username, targetFile);
	        return ResponseEntity.ok("Excel prepared at: " + targetFile);
	    }
	    
	    private Path getSessionDir(String sessionId) {
	    	return Paths.get(System.getProperty("java.io.tmpdir"), "excel", sessionId);
	    	    }
}

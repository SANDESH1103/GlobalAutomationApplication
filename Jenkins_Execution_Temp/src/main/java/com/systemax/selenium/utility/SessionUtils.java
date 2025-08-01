package com.systemax.selenium.utility;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.apache.commons.io.FileUtils;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.systemax.selenium.action.GlobalVariables;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
 
public class SessionUtils {
	HttpSession getSession;
	public static SessionUtils sessionUtils=new SessionUtils();
	
	public static SessionUtils getInstance() {
		return sessionUtils;
	}
	
    public static HttpSession getSession() {
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        if (requestAttributes == null) {
            return null;
        }
        HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
        
        return request.getSession();
    }
 
    public static Object getSessionAttribute(String name) {
        HttpSession session = getSession();
        return session != null ? session.getAttribute(name) : null;
    }
    
    public static String changeReportPath() throws IOException, InterruptedException {
    	Thread.sleep(2000);
    	String strReportFolderPath=(String)SessionUtils.getSessionAttribute("ReportsPath");
    	File file=new File(strReportFolderPath);
    	//Path sourceDir = Paths.get(GlobalVariables.projectFolderPath+"/test-output/emailable-report.html");
    	String  sourceDir = GlobalVariables.projectFolderPath+"/test-output/emailable-report.html";
    	
    	//Path targetDir = Paths.get(strReportFolderPath);
    	//Files.move(sourceDir, targetDir, StandardCopyOption.REPLACE_EXISTING);
    	FileUtils.copyFile(new File(sourceDir), new File( file+File.separator+"emailable-report.html"));
		return strReportFolderPath+File.separator+"emailable-report.html";
	}
    
    public static HttpSession getSession(HttpSession session) {
//        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
//        if (requestAttributes == null) {
//            return null;
//        }
//        HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
getInstance().getSession=session;
return session;
}
    
    public static String  getID() {                                                                                     
        return getInstance().getSession.getId();
    }
}

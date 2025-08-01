package com.systemax.selenium.service;

import java.util.concurrent.ConcurrentMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WebDriverService {


private final ConcurrentMap<String, WebDriver> driverMap;

 @Autowired
 public WebDriverService(ConcurrentMap<String, WebDriver> driverMap) {
 this.driverMap = driverMap;
}

 public WebDriver createAndStoreDriver(ChromeOptions options) {
	 WebDriver driver = new ChromeDriver(options);
	SessionId sessionId = ((RemoteWebDriver) driver).getSessionId();
		driverMap.put(sessionId.toString(), driver);
		return driver;
		}

public WebDriver getDriver(String sessionId) {
 return driverMap.get(sessionId);
}

public void removeDriver(String sessionId) {
WebDriver driver =driverMap.remove(sessionId);
if (driver != null) {
driver.quit();
}
}

}

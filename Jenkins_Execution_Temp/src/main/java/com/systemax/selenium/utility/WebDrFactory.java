package com.systemax.selenium.utility;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;
import org.springframework.beans.factory.annotation.Autowired;


public class WebDrFactory {
	 
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
 
    public static WebDriver createWebdriverAccordingToSession(ChromeOptions options) {
        if (driver.get() == null) {
            WebDriver newDriver = new ChromeDriver(options);
            driver.set(newDriver);
        }
        return driver.get();
    }
 
    public static WebDriver getDriver() {
        return driver.get();
    }
 
    public static void quitDriver() {
        WebDriver webDriver = driver.get();
        if (webDriver != null) {
            webDriver.quit();
            driver.remove();
        }
    }
}

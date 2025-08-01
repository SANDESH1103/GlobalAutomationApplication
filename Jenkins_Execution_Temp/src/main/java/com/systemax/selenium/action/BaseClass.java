package com.systemax.selenium.action;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Listeners;
import org.testng.asserts.Assertion;
import org.testng.asserts.IAssert;

import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
// TODO: Auto-generated Javadoc
/**
 * The Class BaseClass.
 */

public class BaseClass {
	 
    private static final ThreadLocal<BaseClass> baseInstance = ThreadLocal.withInitial(BaseClass::new);
    private WebDriver driver;
    public static boolean bResult;
 
    public BaseClass() {
        // private to enforce per-thread instance
    }
 
    public static BaseClass getInstance() {
        return baseInstance.get();
    }
 
    public WebDriver setUp(ChromeOptions options) {
        this.driver = WebDrFactory.createWebdriverAccordingToSession(options);
        driver.get(ConstantMain.URL);
        driver.manage().window().maximize();
        System.out.println("Driver for thread: " + Thread.currentThread().getId() + " --> " + driver);
        return driver;
    }
 
    public WebDriver getDriver() {
        return driver;
    }
 
    @AfterMethod
    public void onTestFailure(ITestResult testResult) {
        if (testResult.getStatus() == ITestResult.FAILURE) {
            System.out.println("Test failed: " + testResult.getName());
            bResult = false;
        }
        WebDrFactory.quitDriver();  // Important to clean up driver
        baseInstance.remove();      // Clean up BaseClass instance
    }
 
    protected void logErrorToReporter() {
        StackTraceElement[] arr = Thread.currentThread().getStackTrace();
        if (arr.length >= 2) {
            String className = this.getClass().getSimpleName();
            Reporter.log("Failed at: " + className + " : " + arr[2].getMethodName() + "()");
        }
    }
}
 
class CustomAssertion extends Assertion {
    WebDriver driver = BaseClass.getInstance().getDriver();
 
    @Override
    public void onAssertFailure(IAssert<?> assertCommand, AssertionError ex) {
        try {
            Utils.takeScreenshot(driver, "test case Name");
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
 

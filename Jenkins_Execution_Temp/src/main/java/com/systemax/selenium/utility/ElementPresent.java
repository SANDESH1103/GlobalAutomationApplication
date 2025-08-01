package com.systemax.selenium.utility;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

@SuppressWarnings("unused")
public class ElementPresent {

	@SuppressWarnings("deprecation")
	public static void ElementPresentCheck(WebDriver driver, String xpath) {
		@SuppressWarnings("deprecation")
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		if (!waitForElementToBePresent(driver, By.xpath(xpath), 500)) {
			System.out.println("Element " + By.xpath(xpath) + " Not found ");
		}

		// if (!isElementPresentbyCount(driver, By.xpath(xpath))) {
		// System.out.println("Element " + By.xpath(xpath) + " Not found ");
		// }

		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));

	}

	public static boolean waitForElementToBePresent(WebDriver driver, By by, int waitInMilliSeconds) {
		boolean flag = false;
		try {
			// WebDriver driver = getDriver();

			int wait = waitInMilliSeconds;
			int iterations = (wait / 250);
			long startmilliSec = System.currentTimeMillis();
			// System.out.println("startmilliSec " + startmilliSec);
			for (int i = 0; i < iterations; i++) {
				// System.out.println((System.currentTimeMillis() -
				// startmilliSec) + " > wait=> " + wait);
				if ((System.currentTimeMillis() - startmilliSec) > wait) {
					flag = false;
				}
				List<WebElement> elements = driver.findElements(by);
				if (elements != null && elements.size() > 0) {
					flag = true;
				}
				Thread.sleep(250);
			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return flag;
	}

	// public static boolean isElementPresentbyCount(WebDriver driver, By by) {
	// boolean flag = false;
	// try {
	// flag = driver.findElements(by).size() > 0;
	// return flag;
	// } catch (NoSuchElementException e) {
	// return flag;
	// }
	// }
}

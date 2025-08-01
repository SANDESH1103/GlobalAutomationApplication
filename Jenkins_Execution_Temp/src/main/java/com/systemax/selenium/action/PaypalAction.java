package com.systemax.selenium.action;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.PaypalPage;
//import com.systemax.web.selenium.util.PropertyLoader;
//import com.systemax.web.selenium.util.SeleniumContext;
import com.systemax.selenium.utility.PropertyLoader;

import com.systemax.selenium.utility.WebDrFactory;

public class PaypalAction extends BaseClass {

	public static void LoginToPaypal() throws Throwable {
		Reporter.log("Login to PayPal... ");

		// sm@systemax.com / newuser1

		String payPalUserName = "sm@systemax.com";
		String payPalPassword = "newuser1";

		Thread.sleep(500);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayPalPage.EmailIdTextBox"), 1);

		PaypalPage.enter_EmailIDOrMobileNo(payPalUserName);

		PaypalPage.click_EmailIdNextButton();
		PaypalPage.click_ContinuetoApplicationButton();
		PaypalPage.click_UsePasswordInsteadButton();
		PaypalPage.click_ContinuetoApplicationButton();
		PaypalPage.enter_Password(payPalPassword);
		PaypalPage.click_ContinuetoApplicationButton();
		// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
		// "Login_PAYPAL");

		PaypalPage.click_PaypalLoginButton();

		Thread.sleep(1000);
		PaypalPage.click_ContinuetoApplicationButton();
		// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
		// "PAYPAL");
		PaypalPage.click_PayButton();
		//PaypalPage.radioButton_PayWith("FirstRadioButton");

		// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
		// "PreParag_PAYPAL");

		// getInstance().getDriver().findElement(By.xpath("//a[@class='button
		// allow']/span[text()='Allow cookies']")).click();

		// getInstance().getDriver().findElement(By.xpath("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']"))
		// .click();

		// WebElement cookieAccept =
		// getInstance().getDriver().findElement(By.id("gdpr-banner-accept"));

		// Explicit Wait
		// System.out.println("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']
		// PreStart ");
		// Reporter.log("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']
		// Pre Start ");

		// Thread.sleep(1000);
		// System.out.println("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']
		// Accepted Start ");
		// Reporter.log("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']
		// Accepted Start ");

		// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
		// "PreClicked1_PAYPAL");
		try {
			WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOf(getInstance().getDriver()
					.findElement(By.xpath("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']"))));
			wait.until(ExpectedConditions.elementToBeClickable(getInstance().getDriver()
					.findElement(By.xpath("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']"))));

			// Thread.sleep(1000);

			boolean isAcceptAllCookeiesButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']", 1);

			System.out.println("isAcceptAllCookeiesButtonExist => " + isAcceptAllCookeiesButtonExist);
			if (isAcceptAllCookeiesButtonExist) {

				getInstance().getDriver()
						.findElement(By.xpath("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']"))
						.click();

				System.out.println("  AcceptAllCookeies Button  exist ");
				Reporter.log(" AcceptAllCookeies Button  exist ");

			} else {
				System.out.println("  AcceptAllCookeies Button doesn't exist ");
				Reporter.log(" AcceptAllCookeies Button doesn't exist ");

			}

			System.out.println("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton'] Accepted end ");

		} catch (Exception e) {
			System.out.println("Accept all button is not present.");
		}
		// Reporter.log("//*[@class='ccpaCookieBanner_buttonGroup']//*[@id='acceptAllButton']
		// Accepted end ");

		// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
		// "PreClicked2_PAYPAL");

		PaypalPage.click_ContinuetoApplicationButton();

		// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
		// "PostClicked1_PAYPAL");

		// selenium + unable to handle accept cookies window + we use cookies to
		// improve and customize your experience .

		// Set<String> parent = getInstance().getDriver().getWindowHandles();
		//
		// Iterator<String> it = parent.iterator();
		// String parentid = it.next();
		// String childid = it.next();
		//
		// System.out.println("parent.size()=> " + parent.size());
		// Reporter.log("parent.size()=> " + parent.size());
		//
		// System.out.println("parent => " + parent);
		// Reporter.log("parent => " + parent);

		// Reporter.log("Switching to Child Window=> " + childid);
		// getInstance().getDriver().switchTo().window(childid);
		//
		// if (parent.size() > 1) {
		// Reporter.log("Switching to Parent Window At internal PAYPAL => " +
		// parentid);
		// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
		// "PAYPAL");
		// getInstance().getDriver().switchTo().window(parentid);
		// }

	}

}

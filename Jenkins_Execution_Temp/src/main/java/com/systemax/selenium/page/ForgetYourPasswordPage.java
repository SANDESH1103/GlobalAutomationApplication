package com.systemax.selenium.page;

import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;


public class ForgetYourPasswordPage  extends BaseClass{


	 Actions action = new Actions(getInstance().getDriver());
	 WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	public static WebElement element;

	/** The methodeName. */
	private static String methodeName = "";

	public static WebElement SubcribeBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='myInput text-ellipsis']"));
		Log.info("The subcribe button is found");
		return element;
	}

	public static void click_ForgotPaswordSendButton() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpassword_SendEmailLink_XPATH")),
				methodeName);
	}

	public static void click_ForgotPaswordLink() throws ParseException, InterruptedException {
		int loopCount = 1;
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpasswordclickhere_Link_XPATH")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpasswordclickhere_Link_XPATH")),
				methodeName);

		boolean isForgetPasswordLinkpresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Forgotyourpasswordclickhere_Link_XPATH"), 5);
		while (isForgetPasswordLinkpresent && loopCount < 5) {
			Thread.sleep(500);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpasswordclickhere_Link_XPATH")));

			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpasswordclickhere_Link_XPATH")),
					methodeName);
			isForgetPasswordLinkpresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Forgotyourpasswordclickhere_Link_XPATH"), 1);
			loopCount++;
		}
	}

	public static WebElement get_ForgotPaswordLink() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpasswordclickhere_Link_XPATH")),
				methodeName);
	}

	public static WebElement get_ForgotyourpasswordCountDownMessage() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpassword_ResetPasswrod_CountDown_Text ")),
				methodeName);
	}

	public static void enter_YahooLoginUserName(String userName) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.loginusername")), userName,
				methodeName);

	}

	public static void click_LoginXYZ() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpassword_SendEmailLink_XPATH")),
				methodeName);
	}

	public static WebElement get_RepeatGuestUserForgetPasswordValidationMsg() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Checkout.ForgotPassword.CreateAccountValidationMsg"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Checkout.ForgotPassword.CreateAccountValidationMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Checkout.ForgotPassword.CreateAccountValidationMsg")),
				methodeName);
	}

	public static WebElement get_ActiveValidationMsg(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ActiveValidationMsg")
						+ "[" + i + "]",
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ActiveValidationMsg")
						+ "[" + i + "]"));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ForgotPassword.ResetPassword.ActiveValidationMsg") + "[" + i + "]"),
						methodeName);

	}

}

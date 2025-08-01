package com.systemax.selenium.action;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.TempEmailPage;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.WebDrFactory;

public class TempEmailAction extends BaseClass {

	
	public  static void verifyGlobalSharedCartMail(String parentwindow, String username)
			throws ParseException, InterruptedException {

		String tempEmailWebAddress = PropertyLoader.getInstance().getProperty("TempMail.Webaddress");
		boolean isShoppingCartPresent = false;

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);
		String tempMailWebTabwindow = getInstance().getDriver().getWindowHandle();

		// * go to your temporary mail button
		TempEmailPage.click_goToYourTempMailButton();

		TempEmailPage.enter_EmailIdInTextBox(username);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
				"EmailIdtextfield");

		int loopCount = 1;
		do {
			Thread.sleep(2000);
			boolean isGoogleAdsenseInboxPresent = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
			if (isGoogleAdsenseInboxPresent) {
				getInstance().getDriver().navigate().refresh();
				TempEmailPage.enter_EmailIdInTextBox(username);

				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
						"EmailIdtextfield");
			}
			getInstance().getDriver().navigate().refresh();
			try {
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList"), 120);

				List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList")));

				for (int i = 0; i < mailSubjectList.size(); i++) {

					boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubject(i + 1).getText()
							.equalsIgnoreCase(
									PropertyLoader.getInstance().getProperty("TempMail.GlobalSharedCartMailSubject"));

					if (isGlobalmailsubjectPresent) {
						TempEmailPage.get_ShowHtmlVersionText(i + 1).click();

						// * click view cart link

						TempEmailPage.click_ViewCart();

						break;
					}

				}

				if (!(mailSubjectList.isEmpty())) {
					isShoppingCartPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
							+ PropertyLoader.getInstance().getProperty("TempEmail.ViewCartlink.ShoppingCartTileXpath"),
							5);

					if (isShoppingCartPresent) {

						getInstance().getDriver().switchTo().window(parentwindow).close();
						getInstance().getDriver().switchTo().window(tempMailWebTabwindow);
						break;

					}
				}

			} catch (Exception e) {
				System.out.println("Mail inbox is empty.");
			}
			loopCount++;
		} while (!isShoppingCartPresent && loopCount < 6);
		if (loopCount == 6) {
			System.out.println("Unable to receive Shared cart mail");
			Assert.assertTrue(false, "Shared cart mail mail received");

		}

	}

	public  static void verifyGlobalSharedCartMailTemp(String parentwindow, String username, String tempEmailWebAddress)
			throws ParseException, InterruptedException {

		// String tempEmailWebAddress =
		// PropertyLoader.getInstance().getProperty("TempMail.Webaddress");
		boolean isShoppingCartPresent = false;

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);
		//String tempMailWebTabwindow = driver.getWindowHandle();

		int loopCount = 1;
		do {
			Thread.sleep(2000);

			try {
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp"), 120);

				List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp")));

				for (int i = 0; i < mailSubjectList.size(); i++) {

					boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubjectTemp(i + 1).getText()
							.equalsIgnoreCase(
									PropertyLoader.getInstance().getProperty("TempMail.GlobalSharedCartMailSubject"));

					if (isGlobalmailsubjectPresent) {
						// TempEmailPage.get_ShowHtmlVersionText(i + 1).click();
						TempEmailPage.get_MailSubjectTemp(i + 1).click();
						Thread.sleep(2000);
						WebElement frameElement = CommonMethods.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailBodyFrame")),
								"Frame Element");
						getInstance().getDriver().switchTo().frame(frameElement);
						// * click view cart link
						Thread.sleep(2000);
						TempEmailPage.click_ViewCartTemp();

						break;
					}

				}

				if (!(mailSubjectList.isEmpty())) {
					ArrayList<String> windowList = new ArrayList<String>(getInstance().getDriver().getWindowHandles());
					int windowCount = windowList.size();
					getInstance().getDriver().switchTo().window(windowList.get((windowCount - 1)));
					isShoppingCartPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
							+ PropertyLoader.getInstance().getProperty("TempEmail.ViewCartlink.ShoppingCartTileXpath"),
							5);

					if (isShoppingCartPresent) {

						getInstance().getDriver().switchTo().window(parentwindow).close();
						windowList = new ArrayList<String>(getInstance().getDriver().getWindowHandles());
						windowCount = windowList.size();
						getInstance().getDriver().switchTo().window(windowList.get((windowCount - 1)));
						// driver.switchTo().window(tempMailWebTabwindow);
						break;

					}
				}

			} catch (Exception e) {
				System.out.println("Mail inbox is empty.");
			}

			loopCount++;
		} while (!isShoppingCartPresent && loopCount < 6);
		if (loopCount == 6) {
			System.out.println("Unable to receive Shared cart mail");
			Assert.assertTrue(false, "Shared cart mail mail received");

		}

	}

	public static  void verifyGlobalForgotPasswordMail(String username, String parentwindow, String tempMailWebTabwindow)
			throws Throwable {

		boolean isEnterNewPasswordFieldPresent = false;
		String resetPasswordWindow = "";
		int loopCount = 1;
		do {
			Thread.sleep(2000);
			boolean isGoogleAdsenseInboxPresent = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
			if (isGoogleAdsenseInboxPresent) {
				getInstance().getDriver().navigate().refresh();
				TempEmailPage.enter_EmailIdInTextBox(username);

				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
						"EmailIdtextfield");
			}
			getInstance().getDriver().navigate().refresh();
			try {
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList"), 120);

				List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList")));

				for (int i = 0; i < mailSubjectList.size(); i++) {

					boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubject(i + 1).getText()
							.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempMail.GlobalMailsubject"));

					// String trimmedWebString = CommonMethods
					// .getStringTrimmingSpaces(LoginGecWebPage.get_MailTimeStamp(i
					// + 1).getText());
					// trimmedWebString = trimmedWebString
					// .replaceAll(trimmedWebString.substring(trimmedWebString.indexOf(":")),
					// "");
					// String trimmedComputedString = CommonMethods
					// .getStringTrimmingSpaces(LoginAtCheckOutAction.cetTimezone().replaceAll(LoginAtCheckOutAction
					// .cetTimezone().substring(LoginAtCheckOutAction.cetTimezone().indexOf(":")),
					// ""));
					// System.out.println("trimmedWebString-----> " +
					// trimmedWebString);
					// System.out.println("trimmedComputedString-----> " +
					// trimmedComputedString);
					// boolean isTimeStampmatch =
					// trimmedWebString.contains(trimmedComputedString);
					if (isGlobalmailsubjectPresent) {
						TempEmailPage.get_ShowHtmlVersionText(i + 1).click();

						// * click here to forget password link

						TempEmailPage.click_EmailForgetPasswordLink();

						// isMailPresent = true;
						break;
					}

				}
				if (!(mailSubjectList.isEmpty())) {
					Set<String> allWindows = getInstance().getDriver().getWindowHandles();

					for (String string : allWindows) {

						System.out.println("string-> " + string);
						if (!(string.contains(parentwindow) || string.contains(tempMailWebTabwindow))) {
							resetPasswordWindow = string;
							getInstance().getDriver().switchTo().window(string);
							//
							// //**Add for rectification invalid link msg remove
							// afterwards 03/10/2023
							// CommonMethods.userSpecifiedScreenshot(driver,
							// "AfterClickForgotPassword");

						}
					}
				}
				Thread.sleep(5000);
				isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"), 3);
				if (!isEnterNewPasswordFieldPresent) {
					if (!(mailSubjectList.isEmpty())) {
						getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
					}
					getInstance().getDriver().switchTo().window(tempMailWebTabwindow);

				}

			} catch (Exception e) {
				System.out.println("Mail inbox is empty.");
			}
			loopCount++;
		} while (!isEnterNewPasswordFieldPresent && loopCount < 6);
		if (loopCount == 6) {
			System.out.println("Unable to receive forgot password mail");
			Assert.assertTrue(false, "Forget passowrd mail received");

		}
	}

	public static  void verifyGlobalForgotPasswordMailTemp(String username, String parentwindow,
			String tempMailWebTabwindow) throws Throwable {

		boolean isEnterNewPasswordFieldPresent = false;
		String resetPasswordWindow = "";
		int loopCount = 1;
		int activeWindowCount = 0;
		do {
			Thread.sleep(2000);
			// boolean isGoogleAdsenseInboxPresent =
			// driver.getCurrentUrl()
			// .contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
			// if (isGoogleAdsenseInboxPresent) {
			// //driver.navigate().refresh();
			// TempEmailPage.enter_EmailIdInTextBox(username);
			//
			// CommonMethods.enterOnlyKeysInText(driver,
			// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
			// Keys.ENTER,
			// "EmailIdtextfield");
			// }
			// //driver.navigate().refresh();
			try {
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp"), 120);

				List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp")));

				for (int i = 0; i < mailSubjectList.size(); i++) {

					boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubjectTemp(i + 1).getText()
							.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempMail.GlobalMailsubject"));

					if (isGlobalmailsubjectPresent) {
						// TempEmailPage.get_ShowHtmlVersionText(i + 1).click();

						// * click here to forget password link
						TempEmailPage.get_MailSubjectTemp(i + 1).click();
						Thread.sleep(3000);

						// WebElement frameElement =
						// CommonMethods.getElement(driver,
						// By.xpath("//*[@id='content-wrapper']//*[@class='mt-10
						// flex-1 overflow-auto']//iframe"),
						// "Frame Element");

						WebElement frameElement = CommonMethods.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailBodyFrame")),
								"Frame Element");

						getInstance().getDriver().switchTo().frame(frameElement);
						TempEmailPage.click_EmailForgetPasswordLinkTemp();

						// isMailPresent = true;
						break;
					}

				}
				if (!(mailSubjectList.isEmpty())) {
					Set<String> allWindows = getInstance().getDriver().getWindowHandles();
					activeWindowCount = allWindows.size();
					for (String string : allWindows) {

						System.out.println("string-> " + string);
						// if (!(string.contains(parentwindow) ||
						// string.contains(tempMailWebTabwindow))) {
						if (!string.contains(parentwindow) && !string.contains(tempMailWebTabwindow)) {
							resetPasswordWindow = string;
							getInstance().getDriver().switchTo().window(string);
							//
							// //**Add for rectification invalid link msg remove
							// afterwards 03/10/2023
							// CommonMethods.userSpecifiedScreenshot(driver,
							// "AfterClickForgotPassword");

						}
					}
				}
				Thread.sleep(5000);
				isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"), 3);
				if (!isEnterNewPasswordFieldPresent && activeWindowCount > 2) {
					if (!(mailSubjectList.isEmpty())) {
						getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
					}
					getInstance().getDriver().switchTo().window(tempMailWebTabwindow);
					boolean isEmailHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailHeader"), 2);

					if (isEmailHeaderPresent) {
						getInstance().getDriver().navigate().back();
					}

				}

			} catch (Exception e) {
				System.out.println("Mail inbox is empty.");
			}
			loopCount++;
		} while (!isEnterNewPasswordFieldPresent && loopCount < 6);
		if (loopCount == 6) {
			System.out.println("Unable to receive forgot password mail");
			Assert.assertTrue(false, "Forget passowrd mail received");

		}
	}

	public  static void verifyGlobalCreatePasswordMail(String username, String parentwindow, String tempMailWebTabwindow)
			throws Throwable {

		boolean isEnterNewPasswordFieldPresent = false;
		String resetPasswordWindow = "";
		int loopCount = 1;
		do {
			Thread.sleep(1000);

			boolean isGoogleAdsenseInboxPresent = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
			if (isGoogleAdsenseInboxPresent) {
				getInstance().getDriver().navigate().refresh();
				TempEmailPage.enter_EmailIdInTextBox(username);

				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
						"EmailIdtextfield");
			}

			getInstance().getDriver().navigate().refresh();

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList"), 120);

			List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList")));

			for (int i = 0; i < mailSubjectList.size(); i++) {

				boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubject(i + 1).getText().equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("TempMail.CreatePasswordGlobalMailsubject"));

				// String trimmedWebString = CommonMethods
				// .getStringTrimmingSpaces(LoginGecWebPage.get_MailTimeStamp(i
				// + 1).getText());
				// trimmedWebString = trimmedWebString
				// .replaceAll(trimmedWebString.substring(trimmedWebString.indexOf(":")),
				// "");
				// String trimmedComputedString = CommonMethods
				// .getStringTrimmingSpaces(LoginAtCheckOutAction.cetTimezone().replaceAll(LoginAtCheckOutAction
				// .cetTimezone().substring(LoginAtCheckOutAction.cetTimezone().indexOf(":")),
				// ""));
				// System.out.println("trimmedWebString-----> " +
				// trimmedWebString);
				// System.out.println("trimmedComputedString-----> " +
				// trimmedComputedString);
				// boolean isTimeStampmatch =
				// trimmedWebString.contains(trimmedComputedString);
				if (isGlobalmailsubjectPresent) {
					TempEmailPage.get_ShowHtmlVersionText(i + 1).click();

					// * click here to forget password link

					TempEmailPage.click_EmailForgetPasswordLink();

					// isMailPresent = true;
					break;
				}

			}

			if (!(mailSubjectList.isEmpty())) {
				Set<String> allWindows = getInstance().getDriver().getWindowHandles();
				for (String string : allWindows) {

					System.out.println("string-> " + string);
					if (!(string.contains(parentwindow) || string.contains(tempMailWebTabwindow))) {
						resetPasswordWindow = string;
						getInstance().getDriver().switchTo().window(string);

						// **Add for rectification invalid link msg remove
						// afterwards 03/10/2023
						// CommonMethods.userSpecifiedScreenshot(driver,
						// "AfterClickForgotPassword");
					}
				}

				isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"), 3);
				if (!isEnterNewPasswordFieldPresent) {
					if (!(mailSubjectList.isEmpty())) {
						getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
					}
					getInstance().getDriver().switchTo().window(tempMailWebTabwindow);

				}
			}
			loopCount++;
		} while (!isEnterNewPasswordFieldPresent && loopCount < 10);
		if (loopCount == 10) {
			System.out.println("Unable to receive create password mail");
			Assert.assertTrue(false, "Create passowrd mail received");

		}
	}

	public  static void verifyGlobalCreatePasswordMailTemp(String username, String parentwindow,
			String tempMailWebTabwindow) throws Throwable {

		boolean isEnterNewPasswordFieldPresent = false;
		String resetPasswordWindow = "";
		int loopCount = 1;
		do {
			Thread.sleep(1000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp"), 120);

			List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp")));

			for (int i = 0; i < mailSubjectList.size(); i++) {

				boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubjectTemp(i + 1).getText()
						.equalsIgnoreCase(
								PropertyLoader.getInstance().getProperty("TempMail.CreatePasswordGlobalMailsubject"));

				if (isGlobalmailsubjectPresent) {

					TempEmailPage.get_MailSubjectTemp(i + 1).click();

					Thread.sleep(3000);

					WebElement frameElement = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailBodyFrame")),
							"Frame Element");

					getInstance().getDriver().switchTo().frame(frameElement);
					// * click here to forget password link
					TempEmailPage.click_EmailForgetPasswordLinkTemp();

					break;
				}

			}

			if (!(mailSubjectList.isEmpty())) {
				Set<String> allWindows = getInstance().getDriver().getWindowHandles();
				for (String string : allWindows) {

					System.out.println("string-> " + string);
					if (!(string.contains(parentwindow) || string.contains(tempMailWebTabwindow))) {
						resetPasswordWindow = string;
						getInstance().getDriver().switchTo().window(string);

						// **Add for rectification invalid link msg remove
						// afterwards 03/10/2023
						// CommonMethods.userSpecifiedScreenshot(driver,
						// "AfterClickForgotPassword");
					}
				}

				isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"), 3);
				if (!isEnterNewPasswordFieldPresent) {
					if (!(mailSubjectList.isEmpty())) {
						getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
					}
					getInstance().getDriver().switchTo().window(tempMailWebTabwindow);
					boolean isEmailHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailHeader"), 2);

					if (isEmailHeaderPresent) {
						getInstance().getDriver().navigate().back();
					}
				}
			}
			loopCount++;
		} while (!isEnterNewPasswordFieldPresent && loopCount < 10);
		if (loopCount == 10) {
			System.out.println("Unable to receive create password mail");
			Assert.assertTrue(false, "Create passowrd mail received");

		}
	}

	public  static void verifyForgetPasswordMailLinkOldPassValidations(ArrayList<String> oldPasswordList,
			SoftAssert objSA, String parentwindow, String username, String password, String strTestCaseName,
			int outerLoopCount) throws Throwable {

		String tempEmailWebAddress = PropertyLoader.getInstance().getProperty("TempMail.Webaddress");

		LoginGecWebPage.click_EmailLinkTo();

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);
		String tempMailWebTabwindow = getInstance().getDriver().getWindowHandle();

		// * go to your temporary mail button
		TempEmailPage.click_goToYourTempMailButton();

		TempEmailPage.enter_EmailIdInTextBox(username);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
				"EmailIdtextfield");
		// *verify mail subject
		verifyGlobalForgotPasswordMail(username, parentwindow, tempMailWebTabwindow);

		ForgetYourPasswordAction.verifyResetPasswordWithOldPassValidatioMsg(oldPasswordList, objSA, strTestCaseName,
				password, outerLoopCount);

	}

	public static  void verifyForgetPasswordMailLinkOldPassValidationsTemp(ArrayList<String> oldPasswordList,
			SoftAssert objSA, String parentwindow, String username, String password, String strTestCaseName,
			int outerLoopCount, String tempEmailWebAddress) throws Throwable {

		// String tempEmailWebAddress =
		// PropertyLoader.getInstance().getProperty("TempMail.Webaddress");

		LoginGecWebPage.click_EmailLinkTo();

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		Thread.sleep(1000);
		getInstance().getDriver().get(tempEmailWebAddress);
		Thread.sleep(3000);
		String tempMailWebTabwindow = getInstance().getDriver().getWindowHandle();

		// *verify mail subject
		// verifyGlobalForgotPasswordMail(username, parentwindow,
		// tempMailWebTabwindow);
		verifyGlobalForgotPasswordMailTemp(username, parentwindow, tempMailWebTabwindow);

		ForgetYourPasswordAction.verifyResetPasswordWithOldPassValidatioMsg(oldPasswordList, objSA, strTestCaseName,
				password, outerLoopCount);

	}

	public static  void verifyGetQuoteLinkGlobalForgotPasswordMail(String username, String parentwindow,
			String tempMailWebTabwindow) throws Throwable {

		boolean isEnterNewPasswordFieldPresent = false;
		String resetPasswordWindow = "";
		int loopCount = 1;
		do {
			Thread.sleep(2000);
			boolean isGoogleAdsenseInboxPresent = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
			if (isGoogleAdsenseInboxPresent) {
				getInstance().getDriver().navigate().refresh();
				TempEmailPage.enter_EmailIdInTextBox(username);

				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
						"EmailIdtextfield");
			}
			getInstance().getDriver().navigate().refresh();
			try {
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList"), 120);

				List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList")));

				for (int i = 0; i < mailSubjectList.size(); i++) {

					boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubject(i + 1).getText()
							.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempMail.GlobalMailsubject"));

					// String trimmedWebString = CommonMethods
					// .getStringTrimmingSpaces(LoginGecWebPage.get_MailTimeStamp(i
					// + 1).getText());
					// trimmedWebString = trimmedWebString
					// .replaceAll(trimmedWebString.substring(trimmedWebString.indexOf(":")),
					// "");
					// String trimmedComputedString = CommonMethods
					// .getStringTrimmingSpaces(LoginAtCheckOutAction.cetTimezone().replaceAll(LoginAtCheckOutAction
					// .cetTimezone().substring(LoginAtCheckOutAction.cetTimezone().indexOf(":")),
					// ""));
					// System.out.println("trimmedWebString-----> " +
					// trimmedWebString);
					// System.out.println("trimmedComputedString-----> " +
					// trimmedComputedString);
					// boolean isTimeStampmatch =
					// trimmedWebString.contains(trimmedComputedString);
					if (isGlobalmailsubjectPresent) {
						TempEmailPage.get_ShowHtmlVersionText(i + 1).click();

						// * click here to forget password link

						TempEmailPage.click_EmailForgetPasswordLink();

						// isMailPresent = true;
						break;
					}

				}
				if (!(mailSubjectList.isEmpty())) {
					Set<String> allWindows = getInstance().getDriver().getWindowHandles();

					for (String string : allWindows) {

						System.out.println("string-> " + string);
						if (!(string.contains(parentwindow) || string.contains(tempMailWebTabwindow))) {
							resetPasswordWindow = string;
							getInstance().getDriver().switchTo().window(string);
							//
							// //**Add for rectification invalid link msg remove
							// afterwards 03/10/2023
							// CommonMethods.userSpecifiedScreenshot(driver,
							// "AfterClickForgotPassword");

						}
					}
				}
				Thread.sleep(5000);
				isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"), 3);
				if (!isEnterNewPasswordFieldPresent) {
					if (!(mailSubjectList.isEmpty())) {
						getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
					}
					getInstance().getDriver().switchTo().window(tempMailWebTabwindow);

				}

			} catch (Exception e) {
				System.out.println("Mail inbox is empty.");
			}
			loopCount++;
		} while (!isEnterNewPasswordFieldPresent && loopCount < 6);
		if (loopCount == 6) {
			System.out.println("Unable to receive forgot password mail");
			Assert.assertTrue(false, "Forget passowrd mail received");

		}
	}

	public static  void verifyGetQuoteLinkGlobalForgotPasswordMailTemp(String username, String parentwindow,
			String tempMailWebTabwindow) throws Throwable {

		boolean isEnterNewPasswordFieldPresent = false;
		String resetPasswordWindow = "";
		int loopCount = 1;
		do {

			try {
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp"), 120);

				List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp")));

				for (int i = 0; i < mailSubjectList.size(); i++) {
					String strMailSubject = TempEmailPage.get_MailSubjectTemp(i + 1).getText();
					System.out.println("strMailSubject --> " + strMailSubject);
					boolean isGlobalmailsubjectPresent = strMailSubject
							.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempMail.GlobalMailsubject"));

					if (isGlobalmailsubjectPresent) {
						// TempEmailPage.get_ShowHtmlVersionText(i + 1).click();

						TempEmailPage.get_MailSubjectTemp(i + 1).click();
						Thread.sleep(2000);
						WebElement frameElement = CommonMethods.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailBodyFrame")),
								"Frame Element");

						getInstance().getDriver().switchTo().frame(frameElement);
						// * click here to forget password link
						Thread.sleep(1000);
						TempEmailPage.click_EmailForgetPasswordLinkTemp();

						// isMailPresent = true;
						break;
					}

				}
				if (!(mailSubjectList.isEmpty())) {
					Set<String> allWindows = getInstance().getDriver().getWindowHandles();

					for (String string : allWindows) {

						System.out.println("string-> " + string);
						if (!(string.contains(parentwindow) || string.contains(tempMailWebTabwindow))) {
							resetPasswordWindow = string;
							getInstance().getDriver().switchTo().window(string);
							//
							// //**Add for rectification invalid link msg remove
							// afterwards 03/10/2023
							// CommonMethods.userSpecifiedScreenshot(driver,
							// "AfterClickForgotPassword");

						}
					}
				}
				Thread.sleep(5000);
				isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"), 3);
				if (!isEnterNewPasswordFieldPresent) {
					if (!(mailSubjectList.isEmpty())) {
						getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
					}
					getInstance().getDriver().switchTo().window(tempMailWebTabwindow);

					boolean isEmailHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailHeader"), 2);

					if (isEmailHeaderPresent) {
						getInstance().getDriver().navigate().back();
					}

				}

			} catch (Exception e) {
				System.out.println("Mail inbox is empty.");
			}
			loopCount++;
		} while (!isEnterNewPasswordFieldPresent && loopCount < 6);
		if (loopCount == 6) {
			System.out.println("Unable to receive forgot password mail");
			Assert.assertTrue(false, "Forget passowrd mail received");

		}
	}

}

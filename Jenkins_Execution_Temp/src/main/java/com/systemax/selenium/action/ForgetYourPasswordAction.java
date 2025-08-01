package com.systemax.selenium.action;

import java.text.ParseException;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantForgotPassword;
import com.systemax.selenium.constants.ConstantForgotPassword_N24;
import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantVerifyResetPassword;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.ForgetYourPasswordPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.TempEmailPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class ForgetYourPasswordAction  extends BaseClass{
	 

	// ReadExcelTestData
	String projectPath = System.getProperty("user.dir");
	String filepath = projectPath + "\\src\\test\\resources\\testdata\\GECWeb2.0_TestData.xlsm";
	String sheetname = "ForgetPassword";
	String valuefromExcel[][];

	static String textMessage = null;

	/** The methodeName. */
	// private static String methodeName = "";

	/** The logger. */
	private static final Logger log = LogManager.getLogger(ForgetYourPasswordAction.class);

	/** The Forgotyourpassword_SuccessMessage */
	private final String Forgotyourpassword_SuccessMessageSec_XPATH = ".//*[@id='account_edit']//*[@class='confirm_sec']";

	/** The Forgotyourpassword_SuccessMessageIcon */
	private final String Forgotyourpassword_SuccessMessageIcon_XPATH = ".//*[@id='account_edit']//*[@class='confirm_icon']";

	/** The Forgotyourpassword_SuccessMessageText */
	private final String Forgotyourpassword_SuccessMessageText_XPATH = ".//*[@id='account_edit']//*[@class='confirm_sec']/p";

	/** The Forgotyourpassword_ErrorMessage */
	private final String Forgotyourpassword_ErrorMessageSec_XPATH = ".//*[@id='account_edit']//*[@class='error_sec']";

	/** The Forgotyourpassword_ErrorMessage */
	private final String Forgotyourpassword_ErrorMessageIcon_XPATH = ".//*[@id='account_edit']//*[@class='error_icon']";

	/** The Forgotyourpassword_ErrorMessage */
	private final String Forgotyourpassword_ErrorMessageText_XPATH = ".//*[@id='account_edit']//*[@class='error_sec']/p";

	// /** BackButton_Hyperlink_Label */
	// private final String Forgotyourpasswordclickhere_Link_XPATH =
	// "//*[@class='MuiButtonBase-root MuiButton-root MuiButton-contained
	// noStyleButtons forgotLink MuiButton-containedPrimary']
	// //*[@class='MuiButton-label']";
	//
	// /** The Forgotyourpasswordclickhere_Link element. */
	// @FindBy(how = How.XPATH, using = Forgotyourpasswordclickhere_Link_XPATH)
	// @CacheLookup
	// private WebElement Forgotyourpasswordclickhere_Link_Element;


	/**
	 * Gets the Forgotyourpasswordclickhere_Link
	 * 
	 * @return the Forgotyourpasswordclickhere_Link
	 */
	public static void getForgotyourpasswordclickhere_Link_Element(String sTestCaseName) {
		try {
			// if user is log in then logout that user
			// CommonMethodsFunctional.userLogout(driver);

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			// Click on Log In link
			Reporter.log(PropertyLoader.getInstance().getProperty("account.clickLogInLink"));

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();

			String strForgetYourPasswordLink = ForgetYourPasswordPage.get_ForgotPaswordLink().getText();

			System.out.println("Forgotyourpasswordclickhere_Link_Element.getText()=> " + strForgetYourPasswordLink);

			if (!strForgetYourPasswordLink.equalsIgnoreCase("Forgot Password?")) {
				//logErrorToReporter();
				Reporter.log("Failed cause : " + PropertyLoader.getInstance()
						.getProperty("account.forgetpassword.verifyforgetpasswordlinkmismatchError"));
				log.error("Failed cause : " + PropertyLoader.getInstance()
						.getProperty("account.forgetpassword.verifyforgetpasswordlinkmismatchError"));
				Assert.fail();
			} else {
				Reporter.log("The " + sTestCaseName + " passed successfully");
			}

		} catch (Exception e) {
			//logErrorToReporter();
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordlinkError"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordlinkError"));
			Assert.fail();
		}
	}

	public  static void  verifyForgetYourPasswordLinkRedirectedTo(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;

		try {
			// String redirectedPageURL = "";
			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();
			String username = "";
			String emailid = "";
			String password = "";
			if (!ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA);
				password = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_Password_QA);
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_UserId_QA);
			} else {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA_CA);
				password = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_Password_QA_CA);
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_UserId_QA_CA);
			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainUserName = sTestCaseName.toLowerCase().contains("UserName".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			if (isTestCaseContainUserName) {
				LoginGecWebPage.enter_LoginUserName(username);
			} else {
				LoginGecWebPage.enter_LoginUserName(emailid);
			}
			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();
			// This old page added accidently remove on 5 may 2023

			// if (!isTestCaseContainCheckOut) {
			// LoginGecWebPage.enter_EmailIdTextField(username);
			//
			// LoginGecWebPage.click_SendLink();

			Thread.sleep(3000);

			// redirectedPageURL =driver.getCurrentUrl();

			// Assert Forget You Password URL
			// Reporter.log(PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyurl")
			// + "=> "
			// + redirectedPageURL);
			//
			// Assert.assertTrue(redirectedPageURL.contains("account/reset-password"),
			// "Navigated Forgot Password URL");
			// }

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String redirectedPageHeader = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();
			// System.out.println("redirectedPageURL => " + redirectedPageURL +
			// " and redirectedPageHeader => "
			// + redirectedPageHeader);
			// Reporter.log("redirectedPageURL => " + redirectedPageURL + " and
			// redirectedPageHeader => "
			// + redirectedPageHeader);

			Assert.assertTrue(redirectedPageHeader.contains("Did you forget your password"),
					"Headrer contains 'Did you forget your password'");

			verifyForgetPasswordEmailLink(parentwindow, emailid, password, sTestCaseName);

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			Assert.fail();
		}
	}

	public  static void  verifyForgetYourPasswordLinkRedirectedTo_N24(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;

		try {
			// String redirectedPageURL = "";
			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();
			String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_USA);
			String emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_USA);
			String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_CANADA);
			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainUserName = sTestCaseName.toLowerCase().contains("UserName".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			if (isTestCaseContainUserName) {
				LoginGecWebPage.enter_LoginUserName(username);
			} else {
				LoginGecWebPage.enter_LoginUserName(emailid);
			}
			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();
			// This old page added accidently remove on 5 may 2023

			// if (!isTestCaseContainCheckOut) {
			// LoginGecWebPage.enter_EmailIdTextField(username);
			//
			// LoginGecWebPage.click_SendLink();

			Thread.sleep(3000);

			// redirectedPageURL =driver.getCurrentUrl();

			// Assert Forget You Password URL
			// Reporter.log(PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyurl")
			// + "=> "
			// + redirectedPageURL);
			//
			// Assert.assertTrue(redirectedPageURL.contains("account/reset-password"),
			// "Navigated Forgot Password URL");
			// }

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String redirectedPageHeader = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();
			// System.out.println("redirectedPageURL => " + redirectedPageURL +
			// " and redirectedPageHeader => "
			// + redirectedPageHeader);
			// Reporter.log("redirectedPageURL => " + redirectedPageURL + " and
			// redirectedPageHeader => "
			// + redirectedPageHeader);

			Assert.assertTrue(redirectedPageHeader.contains("Did you forget your password"),
					"Headrer contains 'Did you forget your password'");

			// String strRandomPassword =
			// verifyForgetPasswordEmailLink(parentwindow, emailid, password,
			// sTestCaseName);
			String strRandomPassword = verifyForgetPasswordEmailLinkTemp(parentwindow, emailid, password, sTestCaseName,
					tempEmailWebAddress);
			Thread.sleep(2000);
			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			LoginGecWebPage.click_SignoutButton();
			Reporter.log("<--- After reset passowrd--> Again login with new passowrd---> ");
			HomePage.click_GlobalLogo();
			if (isTestCaseContainUserName) {
				LoginGecWebAction.completeSignIn(username, strRandomPassword);
			} else {
				LoginGecWebAction.completeSignIn(emailid, strRandomPassword);
			}
			boolean ishomePagePresent = HomePageAction.isHomePagePresent();

			Assert.assertTrue(ishomePagePresent,
					"Reset passowrd--> Again login with new passowrd--> Home page displayed..");

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			Assert.fail();
		}
	}

	public  static void  verifyForgetYourPasswordUserNameLogin(String sTestCaseName, int iTestCaseRow) throws Throwable {

		int loopCount = 1;

		try {

			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();
			String username = "";
			String password = "";
			String userid = "";
			if (!ConstantMain.Is_CA_Locale) {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA);
				password = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_Password_QA);
				userid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_UserId_QA);
			} else {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA_CA);
				password = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_Password_QA_CA);
				userid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_UserId_QA_CA);
			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {
				Thread.sleep(4000);
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			Thread.sleep(2000);
			LoginGecWebPage.enter_LoginUserName(username);

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();
			// This old page added accidently remove on 5 may 2023

			// if (!isTestCaseContainCheckOut) {
			// LoginGecWebPage.enter_EmailIdTextField(username);
			//
			// LoginGecWebPage.click_SendLink();

			Thread.sleep(3000);

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String redirectedPageHeader = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();

			Assert.assertTrue(redirectedPageHeader.contains("Did you forget your password"),
					"Headrer contains 'Did you forget your password'");

			verifyForgetPasswordEmailLinkUsernameLogin(parentwindow, username, userid, password, sTestCaseName, "");

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			Assert.fail();
		}
	}

	public  static void  verifyForgetYourPasswordUserNameLogin_N24(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;

		try {

			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();

			String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_USA);
			String emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_USA);
			String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_CANADA);
			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {
				Thread.sleep(4000);
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			Thread.sleep(2000);
			LoginGecWebPage.enter_LoginUserName(emailid);

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();
			// This old page added accidently remove on 5 may 2023

			// if (!isTestCaseContainCheckOut) {
			// LoginGecWebPage.enter_EmailIdTextField(username);
			//
			// LoginGecWebPage.click_SendLink();

			Thread.sleep(3000);

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String redirectedPageHeader = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();

			Assert.assertTrue(redirectedPageHeader.contains("Did you forget your password"),
					"Headrer contains 'Did you forget your password'");

			// verifyForgetPasswordEmailLinkUsernameLogin(parentwindow, emailid,
			// username, password, sTestCaseName);
			verifyForgetPasswordEmailLinkUsernameLogin(parentwindow, emailid, username, password, sTestCaseName,
					tempEmailWebAddress);

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			Assert.fail();
		}
	}

	public  static void  verifyRepeatGuestUserForgotPasswordValidationMSG(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;

		try {

			String ItemKeyList = CommonMethods.getInputDataString();
			String username = "";
			// String password = "";
			if (!ConstantMain.Is_CA_Locale) {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA);
				// password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantForgotPassword.Col_Password_QA);
			} else {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA_CA);
				// password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantForgotPassword.Col_Password_QA_CA);
			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			LoginGecWebPage.enter_LoginUserName(username);

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();

			Thread.sleep(3000);

			Reporter.log("Verify Create account link send to mail text present or not");

			boolean isCreateAccountVAlidationMsgPresent = ForgetYourPasswordPage
					.get_RepeatGuestUserForgetPasswordValidationMsg().getText().contains(PropertyLoader.getInstance()
							.getProperty("Checkout.ForgotPassword.CreateAccountValidationMsgText"));

			Reporter.log("Info message present at web--> "
					+ ForgetYourPasswordPage.get_RepeatGuestUserForgetPasswordValidationMsg().getText());
			Assert.assertTrue(isCreateAccountVAlidationMsgPresent,
					"Account creation link send to mail message present");

		} catch (Exception e) {

			Assert.assertTrue(false,
					"Repeat Guest user-> Sign in page-> Enter email-> Click forgot password-> Account creation link send to mail message present");
		}
	}

	public  static void  verifyRepeatGuestUserForgotPasswordValidationMSG_N24(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;

		try {

			String ItemKeyList = CommonMethods.getInputDataString();

			String emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);

			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			LoginGecWebPage.enter_LoginUserName(emailid);

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();

			Thread.sleep(3000);

			Reporter.log("Verify Create account link send to mail text present or not");

			boolean isCreateAccountValidationMsgPresent = ForgetYourPasswordPage
					.get_RepeatGuestUserForgetPasswordValidationMsg().getText().contains(PropertyLoader.getInstance()
							.getProperty("Checkout.ForgotPassword.CreateAccountValidationMsgText"));

			Reporter.log("Info message present at web--> "
					+ ForgetYourPasswordPage.get_RepeatGuestUserForgetPasswordValidationMsg().getText());
			Assert.assertTrue(isCreateAccountValidationMsgPresent,
					"Account creation link send to mail message present");

		} catch (Exception e) {

			Assert.assertTrue(false,
					"Repeat Guest user-> Sign in page-> Enter email-> Click forgot password-> Account creation link send to mail message present");
		}
	}

	public  static void  verifyRepeatGuestUserWithoutCredetialsForgotPwdValidationMSG(String sTestCaseName,
			int iTestCaseRow) throws Throwable {

		int loopCount = 1;
		String strEmailIdTextFieldXpath = "";

		try {

			String ItemKeyList = CommonMethods.getInputDataString();

			String emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);

			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}

			if (isTestCaseContainCheckOut) {
				strEmailIdTextFieldXpath = PropertyLoader.getInstance()
						.getProperty("Checkout.ForgotPassword.EmailIdTextField");
			} else {
				strEmailIdTextFieldXpath = PropertyLoader.getInstance().getProperty("ForgotPassword.EmailIdTextField");
			}
			// click on Forgot Your Password? Click here link
			// Reporter.log(
			// PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();
			LoginGecWebPage.enter_EmailIdTextField(emailid, strEmailIdTextFieldXpath);
			Thread.sleep(3000);

			Reporter.log("Verify 'No account found' text present or not");
			String strNoAccountFoundValidationMsgXpath = PropertyLoader.getInstance()
					.getProperty("Checkout.WithoutCredentials.ForgotPassword.RepeatGuestValidationMsg");
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strNoAccountFoundValidationMsgXpath,
					20);
			String strValidatinMsg = CommonMethods
					.getElement(getInstance().getDriver(), By.xpath(strNoAccountFoundValidationMsgXpath), "").getText();

			Reporter.log("Validation message present at web--> " + strValidatinMsg);
			Assert.assertTrue(
					strValidatinMsg.equalsIgnoreCase(PropertyLoader.getInstance()
							.getProperty("Checkout.WithoutCredentials.ForgotPassword.RepeatGuestValidationMsgText")),
					"Without credentials --> click on 'Forgot password' link --> enter 'repeat guest' email id --> Expected validation msg displayed.");

		} catch (Exception e) {

			Assert.assertTrue(false,
					"Without credentials --> click on 'Forgot password' link --> enter 'repeat guest' email id --> Validation msg displayed.");
		}
	}

	public  static void  verifyForgetYourPasswordLinkOrderPlace(String sTestCaseName, int iTestCaseRow) throws Throwable {

		int loopCount = 1;

		try {

			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();
			String username = "";
			String password = "";
			if (!ConstantMain.Is_CA_Locale) {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
				password = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			} else {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
				password = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			LoginGecWebPage.enter_LoginUserName(username);

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();

			Thread.sleep(5000);

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String redirectedPageHeader = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();

			Assert.assertTrue(redirectedPageHeader.contains("Did you forget your password"),
					"Headrer contains 'Did you forget your password'");

			// verifyForgetPasswordEmailLinkOrderPlace(iTestCaseRow,
			// parentwindow, username, password, sTestCaseName);
			verifyForgetPasswordEmailLinkOrderPlaceTemp(iTestCaseRow, parentwindow, username, password, sTestCaseName,
					"");

		} catch (Exception e) {
			// logErrorToReporter();
			// Reporter.log("Failed cause : "
			// +
			// PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			// log.error("Failed cause : "
			// +
			// PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));

			Reporter.log("Failed cause : " + e.getMessage());
			log.error("Failed cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  verifyForgetYourPasswordLinkOrderPlace_N24(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;

		try {

			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();
			String strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_PROD_CANADA);
			}

			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			LoginGecWebPage.enter_LoginUserName(strEmailId);

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();

			Thread.sleep(5000);

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String redirectedPageHeader = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();

			Assert.assertTrue(redirectedPageHeader.contains("Did you forget your password"),
					"Headrer contains 'Did you forget your password'");

			// verifyForgetPasswordEmailLinkOrderPlace(iTestCaseRow,
			// parentwindow, username, password, sTestCaseName);
			verifyForgetPasswordEmailLinkOrderPlaceTemp(iTestCaseRow, parentwindow, strEmailId, strPassword,
					sTestCaseName, tempEmailWebAddress);

		} catch (Exception e) {
			// logErrorToReporter();
			// Reporter.log("Failed cause : "
			// +
			// PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			// log.error("Failed cause : "
			// +
			// PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));

			Reporter.log("Failed cause : " + e.getMessage());
			log.error("Failed cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  verifyForgetYourPasswordSMSLink(String sTestCaseName, int iTestCaseRow) throws Throwable {

		try {
			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();

			String username = "";
			String password = "";
			String strTempWebAddress = "";
			boolean isCaptchaPagePresent = false;

			if (!ConstantMain.Is_CA_Locale) {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA);
				password = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_Password_QA);
				strTempWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword.Col_TempPhoneNumWebAddress_QA);
			} else {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA_CA);
				password = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword.Col_Password_QA_CA);
				strTempWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword.Col_TempPhoneNumWebAddress_QA_CA);
			}

			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}

			LoginGecWebPage.enter_LoginUserName(username);

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();

			if (!isTestCaseContainCheckOut) {

				// old forgot password page added accidently remove on 5 may
				// 2023

				// LoginGecWebPage.enter_EmailIdTextField(username);
				//
				// LoginGecWebPage.click_SendLink();

				Thread.sleep(5000);

				String redirectedPageURL =getInstance().getDriver().getCurrentUrl();
				// Assert Forget You Password URL
				Reporter.log(PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyurl") + "=> "
						+ redirectedPageURL);

				Assert.assertTrue(redirectedPageURL.contains("account/reset-password"),
						"Navigated Forgot Password URL");
			}
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String redirectedPageHeader = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();
			// System.out.println("redirectedPageURL => " + redirectedPageURL +
			// " and redirectedPageHeader => "
			// + redirectedPageHeader);
			// Reporter.log("redirectedPageURL => " + redirectedPageURL + " and
			// redirectedPageHeader => "
			// + redirectedPageHeader);

			Assert.assertTrue(redirectedPageHeader.contains("Did you forget your password"),
					"Headrer contains 'Did you forget your password'");

			LoginGecWebPage.click_SMSCodeTo();

			getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
			Thread.sleep(1000);
			getInstance().getDriver().get(strTempWebAddress);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			String tempPhoneNumberWebWindow =getInstance().getDriver().getWindowHandle();

			Thread.sleep(3000);

			boolean isPageRefreshAfterCaptcha =getInstance().getDriver().getCurrentUrl().equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("TempPhoneNumberWeb.AftercaptchaPageUrl"));

			if (!isPageRefreshAfterCaptcha) {

				isCaptchaPagePresent = verifyForgetPasswordSMSLink(parentwindow, tempPhoneNumberWebWindow);

				if (!isCaptchaPagePresent) {
					verifyCreateNewPasswordLogin(username, password, sTestCaseName);
				}
			}
			if (isPageRefreshAfterCaptcha || isCaptchaPagePresent) {
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), sTestCaseName);
			}

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			// Assert.fail();
		}
	}

	public  static void  verifyForgetYourPasswordSMSLink_N24(String sTestCaseName, int iTestCaseRow) throws Throwable {

		try {
			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();

			boolean isCaptchaPagePresent = false;

			String emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_USA);
			String strTempWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);

				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_USA);
				strTempWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);

				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_CANADA);
				strTempWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);

				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_USA);
				strTempWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);

				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_CANADA);
				strTempWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);

				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_CANADA);
				strTempWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_PROD_CANADA);
			}

			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}

			LoginGecWebPage.enter_LoginUserName(emailid);

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();

			if (!isTestCaseContainCheckOut) {

				// old forgot password page added accidently remove on 5 may
				// 2023

				// LoginGecWebPage.enter_EmailIdTextField(username);
				//
				// LoginGecWebPage.click_SendLink();

				Thread.sleep(5000);

				String redirectedPageURL =getInstance().getDriver().getCurrentUrl();
				// Assert Forget You Password URL
				Reporter.log(PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyurl") + "=> "
						+ redirectedPageURL);

				Assert.assertTrue(redirectedPageURL.contains("account/reset-password"),
						"Navigated Forgot Password URL");
			}
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String redirectedPageHeader = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();
			// System.out.println("redirectedPageURL => " + redirectedPageURL +
			// " and redirectedPageHeader => "
			// + redirectedPageHeader);
			// Reporter.log("redirectedPageURL => " + redirectedPageURL + " and
			// redirectedPageHeader => "
			// + redirectedPageHeader);

			Assert.assertTrue(redirectedPageHeader.contains("Did you forget your password"),
					"Headrer contains 'Did you forget your password'");

			LoginGecWebPage.click_SMSCodeTo();

			getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
			Thread.sleep(1000);
			getInstance().getDriver().get(strTempWebAddress);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			String tempPhoneNumberWebWindow =getInstance().getDriver().getWindowHandle();

			Thread.sleep(3000);

			boolean isPageRefreshAfterCaptcha =getInstance().getDriver().getCurrentUrl().equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("TempPhoneNumberWeb.AftercaptchaPageUrl"));

			if (!isPageRefreshAfterCaptcha) {

				// isCaptchaPagePresent =
				// verifyForgetPasswordSMSLink(parentwindow,
				// tempPhoneNumberWebWindow);

				isCaptchaPagePresent = verifyForgetPasswordSMSLink_Temp(parentwindow, tempPhoneNumberWebWindow);

				if (!isCaptchaPagePresent) {
					verifyCreateNewPasswordLogin(emailid, password, sTestCaseName);
				}
			}
			if (isPageRefreshAfterCaptcha || isCaptchaPagePresent) {
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), sTestCaseName);
			}

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			// Assert.fail();
		}
	}

	public  static boolean verifyForgetPasswordSMSLink(String parentwindow, String tempPhoneNumberWebWindow)
			throws Throwable {
		int SMSCount = 0;
		String OTPString = "";
		boolean isCaptchaPagePresent = false;
		String OTP = "";
		int loopCount = 1;

		// boolean isOTPsendMsgPresent = false;
		boolean isOTPsendMsgPresent = true;
		do {

			// LoginGecWebPage.click_RefreshPage();
			getInstance().getDriver().navigate().refresh();
			Thread.sleep(1000);
			//getInstance().getDriver().switchTo().frame(0);
			// Thread.sleep(200);
			// CommonMethods.clickElement(driver,
			// By.xpath("//*[@class='ctp-checkbox-label']//input"), "");
			isCaptchaPagePresent =getInstance().getDriver().getCurrentUrl()
					.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempPhoneNumberWeb.CaptchapageUrl"));

			if (!isCaptchaPagePresent) {
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsList"), 15);
				List<WebElement> SMSList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsList")));
				SMSCount = SMSList.size();
				if (SMSCount > 10)
					SMSCount = 10;

				for (int i = 0; i < SMSCount; i++) {
					String strSMSText = LoginGecWebPage.get_SmsText((i + 1)).getText();

					boolean isGlobalOTPsmsPresent = strSMSText.contains(
							PropertyLoader.getInstance().getProperty("TempPhoneNumber.ForgotPassword..GlobalSmstext"));

					// if (i == 0) {
					// CommonMethods.userSpecifiedScreenshot(driver,
					// "SMS " + loopCount);
					// }
					if (isGlobalOTPsmsPresent) {

						System.out.println("OTPString--> "
								+ strSMSText.substring(strSMSText.indexOf(":"), (strSMSText.indexOf(":") + 8)));

						OTPString = strSMSText;
						OTP = (OTPString.substring(OTPString.indexOf(":"), (OTPString.indexOf(":") + 8))).replaceAll(
								PropertyLoader.getInstance().getProperty("TempPhoneNumber.Sms.OTPNumberRegex"), "")
								.trim();
						break;

					}

				}
				Thread.sleep(3000);
				if (!OTP.isEmpty()) {
					Set<String> allWindows =getInstance().getDriver().getWindowHandles();

					for (String string : allWindows) {
						if (string.contains(parentwindow)) {
							getInstance().getDriver().switchTo().window(string);
							LoginGecWebPage.enter_EnterCodeTextField(OTP);
							LoginGecWebPage.click_ContinueButton();
							Thread.sleep(2000);
							isOTPsendMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
									"xpath==" + PropertyLoader.getInstance()
											.getProperty("ForgotPassword.ResetPassword.VeificationCodeSendMessage"),
									3);
						}
					}

					if (isOTPsendMsgPresent) {
						getInstance().getDriver().switchTo().window(tempPhoneNumberWebWindow);
						loopCount++;
					}
				} else {
					loopCount++;
				}
				Thread.sleep(2000);
			} else {
				break;
			}
		} while (isOTPsendMsgPresent && loopCount < 10);
		if (loopCount == 10) {
			Assert.assertTrue(false, "Global forget password sms received on mobile number");
		}

		return isCaptchaPagePresent;

	}

	public  static boolean verifyForgetPasswordSMSLink_Temp(String parentwindow, String tempPhoneNumberWebWindow)
			throws Throwable {
		int SMSCount = 0;
		String OTPString = "";
		boolean isCaptchaPagePresent = false;
		String OTP = "";
		int loopCount = 1;

		// boolean isOTPsendMsgPresent = false;
		boolean isOTPsendMsgPresent = true;
		do {

			LoginGecWebPage.click_RefreshPage();
			//getInstance().getDriver().navigate().refresh();
			Thread.sleep(1000);
			//driver.switchTo().frame(0);
			// Thread.sleep(200);
			// CommonMethods.clickElement(driver,
			// By.xpath("//*[@class='ctp-checkbox-label']//input"), "");
			isCaptchaPagePresent =getInstance().getDriver().getCurrentUrl()
					.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempPhoneNumberWeb.CaptchapageUrl"));

			if (!isCaptchaPagePresent) {
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsListTemp"), 15);
				List<WebElement> SMSList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempPhoneNumber.SmsListTemp")));
				SMSCount = SMSList.size();
				if (SMSCount > 10)
					SMSCount = 10;

				for (int i = 0; i < SMSCount; i++) {
					String strSMSText = LoginGecWebPage.get_SmsTextTemp((i + 1)).getText();

					boolean isGlobalOTPsmsPresent = strSMSText.contains(
							PropertyLoader.getInstance().getProperty("TempPhoneNumber.ForgotPassword..GlobalSmstext"));

					// if (i == 0) {
					// CommonMethods.userSpecifiedScreenshot(driver,
					// "SMS " + loopCount);
					// }
					if (isGlobalOTPsmsPresent) {

						System.out.println("OTPString--> "
								+ strSMSText.substring(strSMSText.indexOf(":"), (strSMSText.indexOf(":") + 8)));

						OTPString = strSMSText;
						OTP = (OTPString.substring(OTPString.indexOf(":"), (OTPString.indexOf(":") + 8))).replaceAll(
								PropertyLoader.getInstance().getProperty("TempPhoneNumber.Sms.OTPNumberRegex"), "")
								.trim();
						break;

					}

				}
				Thread.sleep(3000);
				if (!OTP.isEmpty()) {
					Set<String> allWindows =getInstance().getDriver().getWindowHandles();

					for (String string : allWindows) {
						if (string.contains(parentwindow)) {
							getInstance().getDriver().switchTo().window(string);
							LoginGecWebPage.enter_EnterCodeTextField(OTP);
							LoginGecWebPage.click_ContinueButton();
							Thread.sleep(2000);
							isOTPsendMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
									"xpath==" + PropertyLoader.getInstance()
											.getProperty("ForgotPassword.ResetPassword.VeificationCodeSendMessage"),
									3);
						}
					}

					if (isOTPsendMsgPresent) {
						getInstance().getDriver().switchTo().window(tempPhoneNumberWebWindow);
						loopCount++;
					}
				} else {
					loopCount++;
				}
				Thread.sleep(2000);
			} else {
				break;
			}
		} while (isOTPsendMsgPresent && loopCount < 10);
		if (loopCount == 10) {
			Assert.assertTrue(false, "Global forget password sms received on mobile number");
		}

		return isCaptchaPagePresent;

	}

	public  static String verifyForgetPasswordEmailLink(String parentwindow, String username, String password,
			String strTestCaseName) throws Throwable {
		String tempEmailWebAddress = "";

		tempEmailWebAddress = PropertyLoader.getInstance().getProperty("TempMail.Webaddress");

		LoginGecWebPage.click_EmailLinkTo();

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);
		String tempMailWebTabwindow =getInstance().getDriver().getWindowHandle();

		// * go to your temporary mail button
		TempEmailPage.click_goToYourTempMailButton();

		TempEmailPage.enter_EmailIdInTextBox(username);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
				"EmailIdtextfield");
		// *verify mail subject
		TempEmailAction.verifyGlobalForgotPasswordMail(username, parentwindow, tempMailWebTabwindow);

		String strRandomPassword = verifyCreateNewPasswordLogin(username, password, strTestCaseName);

		return strRandomPassword;

	}

	public  static String verifyForgetPasswordEmailLinkTemp(String parentwindow, String username, String password,
			String strTestCaseName, String tempEmailWebAddress) throws Throwable {
		// String tempEmailWebAddress = "";
		//
		// tempEmailWebAddress =
		// PropertyLoader.getInstance().getProperty("TempMail.ForgotPasswordWebaddressTemp_QA_USA");

		LoginGecWebPage.click_EmailLinkTo();

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		Thread.sleep(2000);
		getInstance().getDriver().get(tempEmailWebAddress);
		String tempMailWebTabwindow =getInstance().getDriver().getWindowHandle();

		// * go to your temporary mail button
		// TempEmailPage.click_goToYourTempMailButton();

		// TempEmailPage.enter_EmailIdInTextBox(username);
		//
		// CommonMethods.enterOnlyKeysInText(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
		// Keys.ENTER,
		// "EmailIdtextfield");
		// *verify mail subject
		TempEmailAction.verifyGlobalForgotPasswordMailTemp(username, parentwindow, tempMailWebTabwindow);

		String strRandomPassword = verifyCreateNewPasswordLogin(username, password, strTestCaseName);

		return strRandomPassword;

	}

	public  static String verifyGetQuoteLinkForgetPasswordEmailLink(String parentwindow, String username,
			String password, String strTestCaseName) throws Throwable {
		String tempEmailWebAddress = "";

		tempEmailWebAddress = PropertyLoader.getInstance().getProperty("TempMail.Webaddress");

		LoginGecWebPage.click_EmailLinkTo();

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);
		String tempMailWebTabwindow =getInstance().getDriver().getWindowHandle();

		// * go to your temporary mail button
		TempEmailPage.click_goToYourTempMailButton();

		TempEmailPage.enter_EmailIdInTextBox(username);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
				"EmailIdtextfield");
		// *verify mail subject
		TempEmailAction.verifyGetQuoteLinkGlobalForgotPasswordMail(username, parentwindow, tempMailWebTabwindow);
		String strRandomPassword = verifyCreateNewPasswordLogin(username, password);

		return strRandomPassword;

	}

	public  static String verifyGetQuoteLinkForgetPasswordEmailLinkTemp(String parentwindow, String username,
			String password, String strTestCaseName, String tempEmailWebAddress) throws Throwable {

		LoginGecWebPage.click_EmailLinkTo();

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);
		String tempMailWebTabwindow =getInstance().getDriver().getWindowHandle();

		// // * go to your temporary mail button
		// TempEmailPage.click_goToYourTempMailButton();
		//
		// TempEmailPage.enter_EmailIdInTextBox(username);
		//
		// CommonMethods.enterOnlyKeysInText(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
		// Keys.ENTER,
		// "EmailIdtextfield");
		// *verify mail subject
		TempEmailAction.verifyGetQuoteLinkGlobalForgotPasswordMailTemp(username, parentwindow, tempMailWebTabwindow);
		String strRandomPassword = verifyCreateNewPasswordLogin(username, password);

		return strRandomPassword;

	}

	public  static void  verifyForgetPasswordEmailLinkUsernameLogin(String parentwindow, String emailid, String username,
			String password, String strTestCaseName, String tempEmailWebAddress) throws Throwable {

		// String tempEmailWebAddress = "";

		// tempEmailWebAddress =
		// PropertyLoader.getInstance().getProperty("TempMail.Webaddress");

		// tempEmailWebAddress =
		// PropertyLoader.getInstance().getProperty("TempMail.ForgotPasswordWebaddressTemp_QA_USA");
		LoginGecWebPage.click_EmailLinkTo();

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);
		String tempMailWebTabwindow =getInstance().getDriver().getWindowHandle();

		// * go to your temporary mail button
		// TempEmailPage.click_goToYourTempMailButton();
		//
		// TempEmailPage.enter_EmailIdInTextBox(emailid);
		//
		// CommonMethods.enterOnlyKeysInText(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
		// Keys.ENTER,
		// "EmailIdtextfield");
		// *verify mail subject
		// TempEmailAction.verifyGlobalForgotPasswordMail(emailid, parentwindow,
		// tempMailWebTabwindow);
		TempEmailAction.verifyGlobalForgotPasswordMailTemp(emailid, parentwindow, tempMailWebTabwindow);

		String strNewPassword = verifyCreateNewPasswordLogin(username, password, strTestCaseName);
		Thread.sleep(4000);
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();
		LoginGecWebAction.completeSignIn(username, strNewPassword);

		boolean ishomePagePresent = HomePageAction.isHomePagePresent();
		Assert.assertTrue(ishomePagePresent,
				"Change password by email link-> logout-> login with username=> 'Home page' displayed");

	}

	public  static void  verifyForgetPasswordEmailLinkOrderPlace(int iTestCaseRow, String parentwindow, String username,
			String password, String strTestCaseName) throws Throwable {

		LoginGecWebPage.click_EmailLinkTo();
		Thread.sleep(3000);
		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("TempMail.Webaddress"));
		String tempMailWebTabwindow =getInstance().getDriver().getWindowHandle();

		// * go to your temporary mail button
		TempEmailPage.click_goToYourTempMailButton();

		TempEmailPage.enter_EmailIdInTextBox(username);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
				"EmailIdtextfield");
		// *verify mail subject
		TempEmailAction.verifyGlobalForgotPasswordMail(username, parentwindow, tempMailWebTabwindow);

		verifyCreateNewPasswordLoginOrderPlace(iTestCaseRow, username, password, strTestCaseName);

	}

	public  static void  verifyForgetPasswordEmailLinkOrderPlaceTemp(int iTestCaseRow, String parentwindow,
			String username, String password, String strTestCaseName, String tempEmailWebAddress) throws Throwable {

		LoginGecWebPage.click_EmailLinkTo();
		Thread.sleep(3000);
		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		//driver.get(PropertyLoader.getInstance().getProperty("TempMail.ForgotPasswordWebaddressTemp_QA_USA"));

		getInstance().getDriver().get(tempEmailWebAddress);
		String tempMailWebTabwindow =getInstance().getDriver().getWindowHandle();

		// // * go to your temporary mail button
		// TempEmailPage.click_goToYourTempMailButton();
		//
		// TempEmailPage.enter_EmailIdInTextBox(username);
		//
		// CommonMethods.enterOnlyKeysInText(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
		// Keys.ENTER,
		// "EmailIdtextfield");
		// *verify mail subject
		TempEmailAction.verifyGlobalForgotPasswordMailTemp(username, parentwindow, tempMailWebTabwindow);

		verifyCreateNewPasswordLoginOrderPlace(iTestCaseRow, username, password, strTestCaseName);

	}

	public  static String verifyCreateNewPasswordLogin(String username, String password, String strTestCaseName)
			throws Throwable, ParseException, InterruptedException {
		// String strhomePageTitle = "";
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		boolean isCompleteorederpagepresent = true;
		Thread.sleep(5000);
		boolean isResetPasswordPagePresent = LoginGecWebPage.get_ResetPasswordSectionHeader().getText()
				.contains(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.SectionHeaderText"));
		subTCList.add("Click on verify code button -> User redirected to reset password page Status=> "
				+ isResetPasswordPagePresent);
		objSA.assertTrue(isResetPasswordPagePresent,
				"Click on verify code button -> User redirected to reset password page");

		String strRandomPassword = PropertyLoader.getInstance()
				.getProperty("ForgotPassword.ResetPassword.StaticPassword") + CommonMethods.getPlaneRandomString(3);

		System.out.println("strRandomPassword---> " + strRandomPassword);

		LoginGecWebPage.enter_NewPassword(
				PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.IncompletePassword"));
		boolean isPasswordNotMeetReqMsgPresent = LoginGecWebPage.get_PasswordNotMeetReqMsg().getText()
				.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsgText"));

		Reporter.log("Reset password page-> Password validation messsage at Web-> "
				+ LoginGecWebPage.get_PasswordNotMeetReqMsg().getText());
		subTCList.add("Enter incomplete password-> Password not meet req validation msg present Status=> "
				+ isPasswordNotMeetReqMsgPresent);
		objSA.assertTrue(isResetPasswordPagePresent,
				"Enter incomplete password-> Password not meet req validation msg present");

		LoginGecWebPage.enter_NewPassword(strRandomPassword);

		LoginGecWebPage.enter_ReEnterNewPassword(
				PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.IncompletePassword"));
		boolean isPasswordNotMatchMsgPresent = LoginGecWebPage.get_PasswordNotMatchMsg().getText()
				.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMatchValidationMsgText"));
		Reporter.log("Reset password page-> Re enter Password validation messsage at Web-> "
				+ LoginGecWebPage.get_PasswordNotMatchMsg().getText());
		subTCList.add("Re enter incomplete password-> Password not match validation msg present Status=> "
				+ isPasswordNotMatchMsgPresent);
		objSA.assertTrue(isResetPasswordPagePresent, "Re enter incomplete password-> not match validation msg present");
		LoginGecWebPage.enter_ReEnterNewPassword(strRandomPassword);

		LoginGecWebPage.click_ResetPassword();

		if (strTestCaseName.toLowerCase().contains("CheckOut".toLowerCase())) {

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath"),
					50);
			isCompleteorederpagepresent =getInstance().getDriver().getCurrentUrl().contains("CheckOut".toLowerCase());
			Assert.assertTrue(isCompleteorederpagepresent,
					"Checkout-> Reset password=> 'Complete order page' displayed");
			Reporter.log("Checkout -> Change password User redirected to 'Complete order page'");
			HomePage.click_GlobalLogo();

		} else {
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
					70);
			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				Assert.assertTrue(false, "Reset password=> 'Account management page' displayed");
			}
			Reporter.log("Reset password--> User redirected to 'Account management page'");
		}

		// ***Change in 'change password' functionality last 7 password not
		// accepted now 26 dec2023 by sandesh

		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink"),
		// 30);
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));

		// LoginGecWebPage.hover_LoginMyAccountCommonButton();

		// LoginGecWebPage.click_SignoutButton();
		//
		// // **If home page displayed instead of login page for checkout flow
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		// LoginGecWebAction.click_Popup_Login_button();
		//
		// LoginGecWebAction.enterUserCredentialsAndSignIn(username,
		// strRandomPassword);
		// // **If home page displayed instead of Account managemant page for
		// // checkout flow
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
		// 30);
		//
		// if (!(driver.getTitle()
		// .equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle"))))
		// {
		// Assert.assertTrue(false, "Reset password->Logout->Login again =>
		// 'Account management page' display");
		// }
		//
		// AccountManagementPage.click_AccountDetailsLink();
		//
		// AccountManagementAction.changPasswardFunction(strRandomPassword,
		// password);
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		// LoginGecWebPage.hover_LoginMyAccountCommonButton();
		//
		// LoginGecWebPage.click_SignoutButton();
		//
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		// LoginGecWebAction.click_Popup_Login_button();
		//
		// LoginGecWebAction.enterUserCredentialsAndSignIn(username, password);
		// Thread.sleep(2000);
		//
		// if (!ConstantMain.Is_CA_Locale) {
		// strhomePageTitle =
		// PropertyLoader.getInstance().getProperty("homePageTitle");
		// } else {
		// strhomePageTitle =
		// PropertyLoader.getInstance().getProperty("CAhomePageTitle");
		// }
		//
		// boolean isLoginPagePresent =
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("account.login.loginusername"),
		// 5);
		//
		// Assert.assertFalse(isLoginPagePresent,
		// "Change password to old password-> logout-> login => user unable to
		// login");
		//
		// System.out.println("PageTitle:-- " +driver.getTitle());
		// boolean ishomePagePresent =
		// CommonMethods.getStringTrimmingSpaces(driver.getTitle())
		// .equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(strhomePageTitle));
		//
		// Assert.assertTrue(ishomePagePresent,
		// "Change password to old password-> logout-> login => 'Home page'
		// displayed");

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

		return strRandomPassword;
	}

	public  static String verifyCreateNewPasswordLogin(String username, String password)
			throws Throwable, ParseException, InterruptedException {
		Thread.sleep(5000);

		String strRandomPassword = PropertyLoader.getInstance()
				.getProperty("ForgotPassword.ResetPassword.StaticPassword") + CommonMethods.getPlaneRandomString(3);

		System.out.println("strRandomPassword---> " + strRandomPassword);

		LoginGecWebPage.enter_NewPassword(strRandomPassword);

		LoginGecWebPage.enter_ReEnterNewPassword(strRandomPassword);

		LoginGecWebPage.click_ResetPassword();

		return strRandomPassword;
	}

	public  static void  verifyCreateNewPasswordLoginOrderPlace(int iTestCaseRow, String username, String password,
			String strTestCaseName) throws Throwable, ParseException, InterruptedException {
		// String strhomePageTitle = "";
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

		String ItemKeyList = CommonMethods.getInputDataString();
		ArrayList<String> subTCList = new ArrayList<String>();
		int loopCount = 1;
		SoftAssert objSA = new SoftAssert();
		boolean isCompleteorederpagepresent = true;
		Thread.sleep(5000);
		boolean isResetPasswordPagePresent = LoginGecWebPage.get_ResetPasswordSectionHeader().getText()
				.contains(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.SectionHeaderText"));
		subTCList.add("Click on verify code button -> User redirected to reset password page Status=> "
				+ isResetPasswordPagePresent);
		objSA.assertTrue(isResetPasswordPagePresent,
				"Click on verify code button -> User redirected to reset password page");

		String strRandomPassword = PropertyLoader.getInstance()
				.getProperty("ForgotPassword.ResetPassword.StaticPassword") + CommonMethods.getPlaneRandomString(3);

		System.out.println("strRandomPassword---> " + strRandomPassword);

		LoginGecWebPage.enter_NewPassword(
				PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.IncompletePassword"));
		boolean isPasswordNotMeetReqMsgPresent = LoginGecWebPage.get_PasswordNotMeetReqMsg().getText()
				.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsgText"));

		Reporter.log("Reset password page-> Password validation messsage at Web-> "
				+ LoginGecWebPage.get_PasswordNotMeetReqMsg().getText());
		subTCList.add("Enter incomplete password-> Password not meet req validation msg present Status=> "
				+ isPasswordNotMeetReqMsgPresent);
		objSA.assertTrue(isResetPasswordPagePresent,
				"Enter incomplete password-> Password not meet req validation msg present");

		LoginGecWebPage.enter_NewPassword(strRandomPassword);

		LoginGecWebPage.enter_ReEnterNewPassword(
				PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.IncompletePassword"));
		boolean isPasswordNotMatchMsgPresent = LoginGecWebPage.get_PasswordNotMatchMsg().getText()
				.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMatchValidationMsgText"));
		Reporter.log("Reset password page-> Re enter Password validation messsage at Web-> "
				+ LoginGecWebPage.get_PasswordNotMatchMsg().getText());
		subTCList.add("Re enter incomplete password-> Password not match validation msg present Status=> "
				+ isPasswordNotMatchMsgPresent);
		objSA.assertTrue(isResetPasswordPagePresent, "Re enter incomplete password-> not match validation msg present");
		LoginGecWebPage.enter_ReEnterNewPassword(strRandomPassword);
		LoginGecWebPage.click_ResetPassword();

		if (strTestCaseName.toLowerCase().contains("CheckOut".toLowerCase())) {
			isCompleteorederpagepresent =getInstance().getDriver().getCurrentUrl().contains("CheckOut".toLowerCase());
			Assert.assertTrue(isCompleteorederpagepresent,
					"Checkout-> Reset password=> 'Complete order page' displayed");
			Reporter.log("Checkout -> Reset password User redirected to 'Complete order page'");

		} else {
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
					30);
			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				Assert.assertTrue(false, "Reset password=> 'Account management page' displayed");
			}

			Reporter.log("Reset password User redirected to 'Account management page'");

			ViewCartAction.deleteAllItemsInShoppingCart();

			SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			ViewCartPage.click_ViewShoppingCartCheckOutButton();
		}

		Thread.sleep(4000);

		boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
				.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

		while (isUrlContainsTokenFailure && loopCount <= 5) {
			ViewCartPage.click_ViewShoppingCartCheckOutButton();

			Thread.sleep(2000);
			isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			loopCount++;
		}

		Reporter.log("Verifying Address as " + addressType);

		CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

		Reporter.log("Verifying Payment Methods for " + paymentType);

		CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		// **There is change in change password functionality can't reset
		// password to old password sandesh_3jan2024

		// homePage.click_GlobalLogo();
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink"),
		// 10);
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		//
		// LoginGecWebPage.hover_LoginMyAccountCommonButton();
		//
		// LoginGecWebPage.click_SignoutButton();
		//
		// // **If home page displayed instead of login page for checkout flow
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		//
		// LoginGecWebAction.click_Popup_Login_button();
		//
		// LoginGecWebAction.enterUserCredentialsAndSignIn(username,
		// strRandomPassword);
		// // **If home page displayed instead of Account managemant page for
		// // checkout flow
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
		// 5);
		//
		// if (!(driver.getTitle()
		// .equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle"))))
		//
		// {
		// Assert.assertTrue(false, "Reset password->Logout->Login again =>
		// 'Account management page' display");
		// }
		//
		// AccountManagementPage.click_AccountDetailsLink();
		//
		// AccountManagementAction.changPasswardFunction(strRandomPassword,
		// password);
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		// LoginGecWebPage.hover_LoginMyAccountCommonButton();
		//
		// LoginGecWebPage.click_SignoutButton();
		//
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		// LoginGecWebAction.click_Popup_Login_button();
		//
		// LoginGecWebAction.enterUserCredentialsAndSignIn(username, password);
		// Thread.sleep(2000);
		// if (!ConstantMain.Is_CA_Locale) {
		// strhomePageTitle =
		// PropertyLoader.getInstance().getProperty("homePageTitle");
		// } else {
		// strhomePageTitle =
		// PropertyLoader.getInstance().getProperty("CAhomePageTitle");
		// }
		//
		// boolean ishomePagePresent =
		// CommonMethods.getStringTrimmingSpaces(driver.getTitle())
		// .equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(strhomePageTitle));
		//
		// Assert.assertTrue(ishomePagePresent,
		// "Change password to old password-> logout-> login => 'Home page'
		// displayed");

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public  static void  CreateNewPasswordLoginFlow(String username, String password, String strTestCaseName)
			throws Throwable, ParseException, InterruptedException {
		// ArrayList<String> subTCList = new ArrayList<String>();
		//
		// SoftAssert objSA = new SoftAssert();
		boolean isCompleteorederpagepresent = true;
		// boolean isResetPasswordPagePresent =
		// LoginGecWebPage.get_ResetPasswordSectionHeader().getText()
		// .contains(PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.SectionHeaderText"));
		// subTCList.add("Click on verify code button -> User redirected to
		// reset password page Status=> "
		// + isResetPasswordPagePresent);
		// objSA.assertTrue(isResetPasswordPagePresent,
		// "Click on verify code button -> User redirected to reset password
		// page");

		String strRandomPassword = PropertyLoader.getInstance()
				.getProperty("ForgotPassword.ResetPassword.StaticPassword") + CommonMethods.getPlaneRandomString(3);

		System.out.println(strRandomPassword);

		// LoginGecWebPage.enter_NewPassword(
		// PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.IncompletePassword"));
		// boolean isPasswordNotMeetReqMsgPresent =
		// LoginGecWebPage.get_PasswordNotMeetReqMsg().getText()
		// .contains(PropertyLoader.getInstance()
		// .getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsgText"));

		// Reporter.log("Reset password page-> Password validation messsage at
		// Web-> "
		// + LoginGecWebPage.get_PasswordNotMeetReqMsg().getText());
		// subTCList.add("Enter incomplete password-> Password not meet req
		// validation msg present Status=> "
		// + isPasswordNotMeetReqMsgPresent);
		// objSA.assertTrue(isResetPasswordPagePresent,
		// "Enter incomplete password-> Password not meet req validation msg
		// present");

		// LoginGecWebPage.enter_NewPassword(strRandomPassword);
		//
		// LoginGecWebPage.enter_ReEnterNewPassword(
		// PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.IncompletePassword"));
		// boolean isPasswordNotMatchMsgPresent =
		// LoginGecWebPage.get_PasswordNotMatchMsg().getText()
		// .contains(PropertyLoader.getInstance()
		// .getProperty("ForgotPassword.ResetPassword.PasswordNotMatchValidationMsgText"));
		// Reporter.log("Reset password page-> Re enter Password validation
		// messsage at Web-> "
		// + LoginGecWebPage.get_PasswordNotMatchMsg().getText());
		// subTCList.add("Re enter incomplete password-> Password not match
		// validation msg present Status=> "
		// + isPasswordNotMatchMsgPresent);
		// objSA.assertTrue(isResetPasswordPagePresent, "Re enter incomplete
		// password-> not match validation msg present");

		LoginGecWebPage.enter_NewPassword(strRandomPassword);
		LoginGecWebPage.enter_ReEnterNewPassword(strRandomPassword);
		LoginGecWebPage.click_ResetPassword();

		if (strTestCaseName.toLowerCase().contains("CheckOut".toLowerCase())) {
			isCompleteorederpagepresent =getInstance().getDriver().getCurrentUrl().contains("CheckOut".toLowerCase());
			Assert.assertTrue(isCompleteorederpagepresent,
					"Checkout-> Reset password=> 'Complete order page' displayed");
			Reporter.log("Checkout -> Change password User redirected to 'Complete order page'");

			HomePage.click_GlobalLogo();

		} else {
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
					30);
			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				Assert.assertTrue(false, "Reset password=> 'Account management page' displayed");
			}
			Reporter.log("Reset password User redirected to 'Account management page'");
		}
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		// LoginGecWebPage.hover_LoginMyAccountCommonButton();
		//
		// LoginGecWebPage.click_SignoutButton();
		//
		// // **If home page displayed instead of login page for checkout flow
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		// LoginGecWebAction.click_Popup_Login_button();
		//
		// LoginGecWebAction.enterUserCredentialsAndSignIn(username,
		// strRandomPassword);
		// // **If home page displayed instead of Account managemant page for
		// // checkout flow
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
		// 5);
		//
		// if (!(driver.getTitle()
		// .equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle"))))
		// {
		// Assert.assertTrue(false, "Reset password->Logout->Login again =>
		// 'Account management page' display");
		// }

	}

	public  static void  verifyForgotyourpasswordRequestSubmit(int iTestCaseRow) throws Throwable {

		// Start reading test data from excel file
		String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");

		System.out.println("filePath => " + filePath);

		try {
			while (iTestCaseRow >= 1) {

				// String testcaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantForgotPassword.Col_TestCaseName);
				// String strTestcaseType =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantForgotPassword.Col_TestCaseType);

				String emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA);
				String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_Password_QA);
				String ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword.Col_ErrorScenario);
				@SuppressWarnings("unused")
				String ErrorMsg = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorMSG);

				if (!ConstantMain.Is_CA_Locale) {

					emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA);
					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_Password_QA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorScenario);
					ErrorMsg = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorMSG);
				} else {

					emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA_CA);
					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_Password_QA_CA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorScenario);
					ErrorMsg = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorMSG);
				}

				//driver.findElement(By.xpath("//*[@class='companyLogo']")).click();

				// if user is log in then logout that user
				// CommonMethodsFunctional.userLogout(driver);

				// wait for page load
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				HomePage.click_GlobalLogo();
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

				// wait for page load
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				String userName = emailId;
				String passwrod = password;
				String strLoginMsgFlag = ErrorScenario;
				String redirectedPageHeader = "";
				System.out.println("Verifying... =============> " + strLoginMsgFlag);
				Reporter.log("Verifying... =============> " + strLoginMsgFlag);

				switch (strLoginMsgFlag) {
				case "inval_user":

					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

					enterUserNameForForgotPassword(userName, passwrod);

					if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("account.login.no_user.error"), 2)) {

						textMessage = "Invalid test scenario - for Userid " + userName + " : >> "
								+getInstance().getDriver().findElement(By
										.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
										.getText();

						System.out.println(textMessage);
						Reporter.log(textMessage);
					} else {

						textMessage = "Failed cause : Validation message not displayed for  invalid username  ";
						Reporter.log("Check ==> " + textMessage);

						// logErrorToReporter();
						// Reporter.log("Failed cause : "
						// +
						// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
						log.error("Failed cause : "
								+ PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
						Assert.assertTrue(false, "Validation message displayed for invalid username");
					}

					break;

				case "val_user":

					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

					enterUserNameForForgotPassword(userName, passwrod);

					Thread.sleep(4000);

					redirectedPageHeader =getInstance().getDriver().findElement(By.xpath(
							"//*[@class='MuiTypography-root resetpasswordHeading MuiTypography-h1']|//*[@class='MuiTypography-root MuiTypography-h1 resetpasswordHeading css-171h0ym']"))
							.getText();

					System.out.println("redirectedPageHeader=> " + redirectedPageHeader);

					if (redirectedPageHeader.contains("Did you forget your password")) {

						// Forget password old page added accidently remove on 5
						// may 2023

						// LoginGecWebPage.enter_EmailIdTextField(userName);
						//
						// LoginGecWebPage.click_SendLink();

						CommonMethods.waitForPageLoaded(getInstance().getDriver());
						LoginGecWebPage.click_EmailLinkTo();
						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("Forgotyourpassword_SendEmailLink_XPATH")));

						// ForgetYourPasswordPage.click_ForgotPaswordSendButton();

						Thread.sleep(1000);

						String strForgotPasswrodLinkSent = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();
						if (strForgotPasswrodLinkSent.contains("Check your email")) {
							// Reporter.log("The testcase passed successfully");

						} else {
							// logErrorToReporter();
							Reporter.log("Failed cause :" + PropertyLoader.getInstance()
									.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
							log.error("Failed cause :" + PropertyLoader.getInstance()
									.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
							Assert.assertTrue(false, " Forget password page url and header is as expected");
						}

					} else {
						// logErrorToReporter();
						Reporter.log("Failed cause :" + PropertyLoader.getInstance()
								.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
						log.error("Failed cause :" + PropertyLoader.getInstance()
								.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
						// Assert.fail();
					}
				}
				iTestCaseRow--;
			}
		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause :" + PropertyLoader.getInstance().getProperty("verifyforgetpasswordurlerror"));
			log.error("Failed cause :" + PropertyLoader.getInstance().getProperty("verifyforgetpasswordurlerror"));
			// Assert.fail();
		}
	}

	public  static void  verifyForgotyourpasswordRequestSubmit_N24(int iTestCaseRow, String strTestCaseName)
			throws Throwable {

		// Start reading test data from excel file
		String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");

		System.out.println("filePath => " + filePath);

		try {
			while (iTestCaseRow >= 1) {

				String exceltestcaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TestCaseName);
				// String strTestcaseType =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantForgotPassword.Col_TestCaseType);
				if (!(exceltestcaseName.toLowerCase().contains(strTestCaseName.toLowerCase()))) {
					break;
				}

				String emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);
				String password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_Password_PROD_USA);
				String ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_ErrorScenario);
				@SuppressWarnings("unused")
				String ErrorMsg = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_ErrorMSG);
				if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
					emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);

					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_USA);

				} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
					emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);

					password = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantForgotPassword_N24.Col_Password_UAT_CANADA);

				} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
					emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);

					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_USA);

				} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
					emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);

					password = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantForgotPassword_N24.Col_Password_QA_CANADA);

				} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
					emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);

					password = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantForgotPassword_N24.Col_Password_PROD_CANADA);

				}

				//driver.findElement(By.xpath("//*[@class='companyLogo']")).click();

				// if user is log in then logout that user
				// CommonMethodsFunctional.userLogout(driver);

				// wait for page load
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				HomePage.click_GlobalLogo();
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

				// wait for page load
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				String userName = emailId;
				String passwrod = password;
				String strLoginMsgFlag = ErrorScenario;
				String redirectedPageHeader = "";
				System.out.println("Verifying... =============> " + strLoginMsgFlag);
				Reporter.log("Verifying... =============> " + strLoginMsgFlag);

				switch (strLoginMsgFlag) {
				case "inval_user":

					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

					enterUserNameForForgotPassword(userName, passwrod);

					if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("account.login.no_user.error"), 2)) {

						textMessage = "Invalid test scenario - for Userid " + userName + " : >> "
								+getInstance().getDriver().findElement(By
										.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
										.getText();

						System.out.println(textMessage);
						Reporter.log(textMessage);
					} else {

						textMessage = "Failed cause : Validation message not displayed for  invalid username  ";
						Reporter.log("Check ==> " + textMessage);

						// logErrorToReporter();
						// Reporter.log("Failed cause : "
						// +
						// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
						log.error("Failed cause : "
								+ PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
						Assert.assertTrue(false, "Validation message displayed for invalid username");
					}

					break;

				case "val_user":

					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

					enterUserNameForForgotPassword(userName, passwrod);

					Thread.sleep(4000);

					redirectedPageHeader =getInstance().getDriver().findElement(By.xpath(
							"//*[@class='MuiTypography-root resetpasswordHeading MuiTypography-h1']|//*[@class='MuiTypography-root MuiTypography-h1 resetpasswordHeading css-171h0ym']"))
							.getText();

					System.out.println("redirectedPageHeader=> " + redirectedPageHeader);

					if (redirectedPageHeader.contains("Did you forget your password")) {

						// Forget password old page added accidently remove on 5
						// may 2023

						// LoginGecWebPage.enter_EmailIdTextField(userName);
						//
						// LoginGecWebPage.click_SendLink();

						CommonMethods.waitForPageLoaded(getInstance().getDriver());
						LoginGecWebPage.click_EmailLinkTo();
						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpassword_SendEmailLink_XPATH")));

						// ForgetYourPasswordPage.click_ForgotPaswordSendButton();

						Thread.sleep(1000);

						String strForgotPasswrodLinkSent = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();
						if (strForgotPasswrodLinkSent.contains("Check your email")) {
							// Reporter.log("The testcase passed successfully");

						} else {
							// logErrorToReporter();
							Reporter.log("Failed cause :" + PropertyLoader.getInstance()
									.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
							log.error("Failed cause :" + PropertyLoader.getInstance()
									.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
							Assert.assertTrue(false, " Forget password page url and header is as expected");
						}

					} else {
						// logErrorToReporter();
						Reporter.log("Failed cause :" + PropertyLoader.getInstance()
								.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
						log.error("Failed cause :" + PropertyLoader.getInstance()
								.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
						// Assert.fail();
					}
				}
				iTestCaseRow--;
			}
		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause :" + PropertyLoader.getInstance().getProperty("verifyforgetpasswordurlerror"));
			log.error("Failed cause :" + PropertyLoader.getInstance().getProperty("verifyforgetpasswordurlerror"));
			// Assert.fail();
		}
	}

	public  static void  verifyForgetPasswordWithoutCredentiales(int iTestCaseRow, String sTestCaseName)
			throws Throwable {

		int loopCount = 1;
		String strEmailIdTextFieldXpath = "";
		String username = "";
		String emailid = "";
		String password = "";
		String strTempWebAddress = "";
		boolean isCaptchaPagePresent = false;
		boolean isTestCaseContainSMS = false;
		boolean isTestCaseContainUserName = false;
		String parentwindow =getInstance().getDriver().getWindowHandle();
		try {

			if (!ConstantMain.Is_CA_Locale) {

				emailid = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_Password_QA);
				strTempWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword.Col_TempPhoneNumWebAddress_QA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_UserId_QA);

			} else {

				emailid = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_Password_QA_CA);
				strTempWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword.Col_TempPhoneNumWebAddress_QA_CA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_UserId_QA_CA);
			}

			String ItemKeyList = CommonMethods.getInputDataString();

			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			isTestCaseContainUserName = sTestCaseName.toLowerCase().contains("UserName".toLowerCase());
			isTestCaseContainSMS = sTestCaseName.toLowerCase().contains("SMS".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();

			Thread.sleep(3000);

			Reporter.log("Verify Enter mail id text field present");
			if (isTestCaseContainCheckOut) {
				strEmailIdTextFieldXpath = PropertyLoader.getInstance()
						.getProperty("Checkout.ForgotPassword.EmailIdTextField");
			} else {
				strEmailIdTextFieldXpath = PropertyLoader.getInstance().getProperty("ForgotPassword.EmailIdTextField");
			}
			boolean isEnterEmailIdFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strEmailIdTextFieldXpath, 10);

			Assert.assertTrue(isEnterEmailIdFieldPresent,
					"No credentiales -> Click forgot password-> Enter email id text field present");

		} catch (Exception e) {

			Assert.assertTrue(false, "No credentiales -> Click forgot password-> Enter email id text field present");
		}
		if (isTestCaseContainUserName) {
			LoginGecWebPage.enter_EmailIdTextField(username, strEmailIdTextFieldXpath);
		} else {
			LoginGecWebPage.enter_EmailIdTextField(emailid, strEmailIdTextFieldXpath);
		}
		LoginGecWebPage.click_SendLink();

		if (!isTestCaseContainSMS) {

			verifyForgetPasswordEmailLink(parentwindow, emailid, password, sTestCaseName);
		} else {

			LoginGecWebPage.click_SMSCodeTo();

			getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
			Thread.sleep(1000);
			getInstance().getDriver().get(strTempWebAddress);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			String tempPhoneNumberWebWindow =getInstance().getDriver().getWindowHandle();

			Thread.sleep(3000);

			// boolean isPageRefreshAfterCaptcha =
			//driver.getCurrentUrl().equalsIgnoreCase(
			// PropertyLoader.getInstance().getProperty("TempPhoneNumberWeb.AftercaptchaPageUrl"));

			// if (!isPageRefreshAfterCaptcha) {

			isCaptchaPagePresent = verifyForgetPasswordSMSLink(parentwindow, tempPhoneNumberWebWindow);

			if (!isCaptchaPagePresent) {
				verifyCreateNewPasswordLogin(username, password, sTestCaseName);
			}
			// }
			// if (isPageRefreshAfterCaptcha || isCaptchaPagePresent) {
			// CommonMethods.userSpecifiedScreenshot(driver,
			// sTestCaseName);
			// }

		}
	}

	public  static void  verifyForgetPasswordWithoutCredentiales_N24(int iTestCaseRow, String sTestCaseName)
			throws Throwable {

		int loopCount = 1;
		String strEmailIdTextFieldXpath = "";
		String strNewPassword = "";
		boolean isCaptchaPagePresent = false;
		boolean isTestCaseContainSMS = false;
		boolean isTestCaseContainUserName = false;
		String parentwindow =getInstance().getDriver().getWindowHandle();
		String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_USA);
		String emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_USA);
		String strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
				ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_PROD_USA);
		String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_USA);
		try {

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_USA);
				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_CANADA);

				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_USA);

				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_CANADA);

				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_QA_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_CANADA);

				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_PROD_CANADA);

				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_CANADA);

			}

			String ItemKeyList = CommonMethods.getInputDataString();

			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			isTestCaseContainUserName = sTestCaseName.toLowerCase().contains("UserName".toLowerCase());
			isTestCaseContainSMS = sTestCaseName.toLowerCase().contains("SMS".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();

			Thread.sleep(3000);

			Reporter.log("Verify Enter mail id text field present");
			if (isTestCaseContainCheckOut) {
				strEmailIdTextFieldXpath = PropertyLoader.getInstance()
						.getProperty("Checkout.ForgotPassword.EmailIdTextField");
			} else {
				strEmailIdTextFieldXpath = PropertyLoader.getInstance().getProperty("ForgotPassword.EmailIdTextField");
			}
			boolean isEnterEmailIdFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strEmailIdTextFieldXpath, 10);

			Assert.assertTrue(isEnterEmailIdFieldPresent,
					"No credentiales -> Click forgot password-> Enter email id text field present");

		} catch (Exception e) {

			Assert.assertTrue(false, "No credentiales -> Click forgot password-> Enter email id text field present");
		}
		if (isTestCaseContainUserName) {
			LoginGecWebPage.enter_EmailIdTextField(username, strEmailIdTextFieldXpath);
		} else {
			LoginGecWebPage.enter_EmailIdTextField(emailid, strEmailIdTextFieldXpath);
		}
		LoginGecWebPage.click_SendLink();

		if (!isTestCaseContainSMS) {

			// strNewPassword = verifyForgetPasswordEmailLink(parentwindow,
			// emailid, password, sTestCaseName);
			strNewPassword = verifyForgetPasswordEmailLinkTemp(parentwindow, emailid, password, sTestCaseName,
					tempEmailWebAddress);
		} else {

			LoginGecWebPage.click_SMSCodeTo();

			getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
			Thread.sleep(1000);
			getInstance().getDriver().get(strTempPhoneNmWebAddress);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			String tempPhoneNumberWebWindow =getInstance().getDriver().getWindowHandle();

			Thread.sleep(3000);

			isCaptchaPagePresent = verifyForgetPasswordSMSLink(parentwindow, tempPhoneNumberWebWindow);

			if (!isCaptchaPagePresent) {
				strNewPassword = verifyCreateNewPasswordLogin(username, password, sTestCaseName);
			}

		}
		HomePage.click_GlobalLogo();
		Thread.sleep(4000);
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();
		Reporter.log("<---After reset passowrd--> Again login with new passowrd--->");
		HomePage.click_GlobalLogo();
		Thread.sleep(1000);
		if (isTestCaseContainUserName) {
			LoginGecWebAction.completeSignIn(username, strNewPassword);
		} else {
			LoginGecWebAction.completeSignIn(emailid, strNewPassword);
		}

		Reporter.log(
				"<---After reset passowrd--> Again login with new password ---> verify 'Home page' displayed or not");
		boolean ishomePagePresent = HomePageAction.isHomePagePresent();

		Assert.assertTrue(ishomePagePresent,
				"Reset passowrd--> Again login with new password--> Home page displayed..");

	}

	public  static void  verifyWishList_ForgetPassword(int iTestCaseRow) throws Throwable {

		String strEmailIdTextFieldXpath = "";
		String strNewPassword = "";
		String sTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_TestCaseName);
		String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_USA);
		String emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_USA);
		String strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
				ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_PROD_USA);
		String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_USA);

		boolean isTestCaseContainSMS = false;
		boolean isTestCaseContainUserName = false;

		boolean isTestCaseContainWithoutCredentials = false;
		String parentwindow =getInstance().getDriver().getWindowHandle();
		try {

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_USA);
				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_CANADA);

				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_USA);

				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_CANADA);

				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_QA_CANADA);

				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_CANADA);

				strTempPhoneNmWebAddress = ExcelUtils.getCellData(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempPhoneNumWebAddress_PROD_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_CANADA);
			}

			String ItemKeyList = CommonMethods.getInputDataString();

			isTestCaseContainSMS = sTestCaseName.toLowerCase().contains("SMS".toLowerCase());
			isTestCaseContainUserName = sTestCaseName.toLowerCase().contains("UserName".toLowerCase());
			isTestCaseContainWithoutCredentials = sTestCaseName.toLowerCase()
					.contains("WithoutCredentials".toLowerCase());
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");

			SearchResultAction.navigateToSearchResultPageFromSearchBar_New(ItemKeyList);
			Thread.sleep(1000);
			SearchResultPage.click_WishListIcon(1);

			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));
			if (!isTestCaseContainWithoutCredentials) {
				if (isTestCaseContainUserName) {
					LoginGecWebPage.enter_LoginUserName(username);
				} else {
					LoginGecWebPage.enter_LoginUserName(emailid);
				}

			}

			ForgetYourPasswordPage.click_ForgotPaswordLink();
			Thread.sleep(3000);

			Reporter.log("Verify Enter mail id text field present");

			strEmailIdTextFieldXpath = PropertyLoader.getInstance()
					.getProperty("Checkout.ForgotPassword.EmailIdTextField");

			boolean isEnterEmailIdFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strEmailIdTextFieldXpath, 10);

			Assert.assertTrue(isEnterEmailIdFieldPresent,
					"No credentiales -> Click forgot password-> Enter email id text field present");

		} catch (Exception e) {

			Assert.assertTrue(false, "No credentiales -> Click forgot password-> Enter email id text field present");
		}

		if (isTestCaseContainUserName) {
			LoginGecWebPage.enter_EmailIdTextField(username, strEmailIdTextFieldXpath);
		} else {
			LoginGecWebPage.enter_EmailIdTextField(emailid, strEmailIdTextFieldXpath);
		}

		LoginGecWebPage.click_SendLink();

		if (!isTestCaseContainSMS) {

			// strNewPassword = verifyForgetPasswordEmailLink(parentwindow,
			// emailid, password, sTestCaseName);
			strNewPassword = verifyForgetPasswordEmailLinkTemp(parentwindow, emailid, password, sTestCaseName,
					tempEmailWebAddress);
		} else {

			LoginGecWebPage.click_SMSCodeTo();

			getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
			Thread.sleep(1000);
			getInstance().getDriver().get(strTempPhoneNmWebAddress);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			String tempPhoneNumberWebWindow =getInstance().getDriver().getWindowHandle();

			Thread.sleep(3000);

			verifyForgetPasswordSMSLink(parentwindow, tempPhoneNumberWebWindow);

			strNewPassword = verifyCreateNewPasswordLogin(username, password, sTestCaseName);

		}

		HomePage.click_GlobalLogo();
		Thread.sleep(2000);
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();
		Reporter.log("<---After reset passowrd--> Again login with new passowrd--->");
		HomePage.click_GlobalLogo();
		if (isTestCaseContainUserName) {
			LoginGecWebAction.completeSignIn(username, strNewPassword);
		} else {
			LoginGecWebAction.completeSignIn(emailid, strNewPassword);
		}

		Reporter.log(
				"<---After reset passowrd--> Again login with new password ---> verify 'Home page' displayed or not");
		boolean ishomePagePresent = HomePageAction.isHomePagePresent();

		Assert.assertTrue(ishomePagePresent,
				"Reset passowrd--> Again login with new password--> Home page displayed..");

	}

	public  static void  VerifyResetPassword(int iTestCaseRow) throws Throwable {

		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantVerifyResetPassword.Col_TestCaseName);
		@SuppressWarnings("unused")
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyResetPassword.Col_UserName);
		@SuppressWarnings("unused")
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyResetPassword.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyResetPassword.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyResetPassword.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyResetPassword.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyResetPassword.Col_Password_QA_CA);

		}
		// String userName_Yahoo = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyResetPassword.Col_UserName_Yahoo);
		// String password_Yahoo = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyResetPassword.Col_Password_Yahoo);
		String Email_Subject = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyResetPassword.Col_Email_Subject);

		if (!ConstantMain.Is_CA_Locale) {
			Reporter.log("Login to Site");
			// LoginResetPassword(userName);

		} else {
			Reporter.log("Login to Site");
			// LoginResetPassword_MSCA(userName);

		}
		Reporter.log("Closing Main URL");
		getInstance().getDriver().quit();

		Reporter.log("Email id Verification=========");
		Reporter.log("Opening URL=> https://www.yahoo.com/login");
		Utils.OpenBrowserWithURL("https://www.yahoo.com/login");

		Reporter.log("Verifying Email of Reset password with subject=>" + Email_Subject);
		getEmailYahoo(Email_Subject);

		Thread.sleep(2000);

	}

	public static  WebElement getEmailYahoo(String strSearch) throws Throwable {
		// boolean searchFlag = false;
		@SuppressWarnings("unused")

		int selectCount = 1;

		List<WebElement> li_collection_Lists;

		WebElement retElement = null;

		String new_Listelement = strSearch;
		// String strForgotPswdText = null;
		// boolean flagForgotPswdTextMatched = false;
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='M_0 P_0 ']/li", 3);
		li_collection_Lists =getInstance().getDriver().findElements(By.xpath("//*[@class='M_0 P_0 ']/li"));
		System.out.println("No of Rows => " + li_collection_Lists.size());

		Thread.sleep(1000);
		@SuppressWarnings("unused")
		int row_num, col_num, cnt;
		cnt = 0;
		row_num = 1;

		for (WebElement trElement : li_collection_Lists) {
			String strXpath = "//*[@class='M_0 P_0 ']/li[" + row_num + "]";
			if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(strXpath))) {

				Thread.sleep(1000);
				String emailSubject = trElement.findElement(By.xpath("//*[@class='M_0 P_0 ']/li[" + row_num + "]"))
						.getText();
				System.out.println("email subject=> " + emailSubject);
				if (emailSubject.contains(new_Listelement)) {
					trElement.findElement(By.xpath(strXpath)).click();

					String emailText =getInstance().getDriver().findElement(By.xpath(
							"/html/body/div[1]/div/div[1]/div/div[2]/div/div[2]/div[1]/div[2]/div[2]/div[4]/ul/li/div/div/div[1]/div[2]/div/div/div/div/table[2]/tbody/tr[2]/td/font/strong"))
							.getText();

					System.out.println("Expected result=> " + emailText);
					Reporter.log("Expected result=> " + emailText);

					Assert.assertTrue(emailText.contains("Forgot Your Password?"),
							"User can see Forgot Your Password text");
					break;

				}
				row_num++;
			}
		}

		return retElement;
	}

	public static void verifyForgotyourpasswordRequestSubmit878(String sTestCaseName) throws Throwable {

		// Start reading test data from excel file
		String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");

		/** The test case row. */
		int iTestCaseRow;

		ExcelUtils.setExcelFile(filePath, "ForgetPassword_MultipleUsers");
		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantForgotPassword.Col_TestCaseName);
		System.out.println("iTestCaseRow=> " + iTestCaseRow);

		try {
			while (iTestCaseRow >= 1) {

				// String testcaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantForgotPassword.Col_TestCaseName);
				// /String strTestcaseType =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantForgotPassword.Col_TestCaseType);

				String emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA);
				String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_Password_QA);
				String ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword.Col_ErrorScenario);
				@SuppressWarnings("unused")
				String ErrorMsg = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorMSG);

				if (!ConstantMain.Is_CA_Locale) {

					emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA);
					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_Password_QA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorScenario);
					ErrorMsg = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorMSG);
				} else {

					emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_EmailID_QA_CA);
					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_Password_QA_CA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorScenario);
					ErrorMsg = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword.Col_ErrorMSG);
				}

				Reporter.log("");

				getInstance().getDriver().findElement(By.xpath("//*[@class='companyLogo']")).click();

				// if user is log in then logout that user
				// CommonMethodsFunctional.userLogout(driver);

				// wait for page load
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

				// wait for page load
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				String userName = emailId;
				String passwrod = password;
				String strLoginMsgFlag = ErrorScenario;
				String redirectedPageHeader = "";
				System.out.println("Verifying... =============> " + strLoginMsgFlag);
				Reporter.log("Verifying... =============> " + strLoginMsgFlag);

				switch (strLoginMsgFlag) {
				case "inval_user":

					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

					enterUserNameForForgotPassword(userName, passwrod);

					if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
							.getProperty("account.login.no_account_exist_associated.error")))) {

						textMessage = "Invalid test scenario - for Userid " + userName + " : >> "
								+getInstance().getDriver()
										.findElement(By.xpath(PropertyLoader.getInstance()
												.getProperty("account.login.no_account_exist_associated.error")))
										.getText();

						System.out.println(textMessage);
						Reporter.log(textMessage);
					} else {

						textMessage = "Failed cause : Error message not displayed for  invalid username  ";
						Reporter.log("Check ==> " + textMessage);

						//logErrorToReporter();
						Reporter.log("Failed cause : "
								+ PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
						log.error("Failed cause : "
								+ PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
						Assert.fail();
					}

					break;

				case "val_user":

					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

					enterUserNameForForgotPassword(userName, passwrod);

					Thread.sleep(4000);

					redirectedPageHeader =getInstance().getDriver()
							.findElement(
									By.xpath("//*[@class='MuiTypography-root resetpasswordHeading MuiTypography-h1']"))
							.getText();

					System.out.println("redirectedPageHeader=> " + redirectedPageHeader);

					if (redirectedPageHeader.contains("Did you forget your password")) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
								.xpath(PropertyLoader.getInstance().getProperty("Forgotyourpassword_SendLink_XPATH")));

						ForgetYourPasswordPage.click_ForgotPaswordSendButton();

						Thread.sleep(1000);

						String strForgotPasswrodLinkSent =getInstance().getDriver().findElement(By.xpath(PropertyLoader
								.getInstance().getProperty("Forgotyourpassword_ResetPasswrod_Heading_Text"))).getText();

						// *[@class='forgotSection']/p[3]

						int cnt = 5;
						boolean isCountDownMsgExist = false;
						do {
							System.out.println("cntCommon=> " + cnt);

							System.out.println("'Login' BUTTON Clicked ");
							if (cnt > 0) {
								System.out.println("cnt thread Hit=> " + cnt);
								Thread.sleep(500);
							}
							cnt--;

							isCountDownMsgExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
									"xpath==//*[@id='acct-settings']/h4╧xpath==//*[@class='complete-btn']", 2);

//							 WebElement elementPaypalButton = (new WebdriverWait(driver, Duration.ofSeconds(10)))
//							 .until(ExpectedConditions.elementToBeClickable(By.xpath(PropertyLoader.getInstance()
//							 .getProperty("Forgotyourpassword_SendLink_XPATH"))));

						} while (!(isCountDownMsgExist) && cnt > 0);

						getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
								.getProperty("Forgotyourpassword_ResetPasswrod_Heading_Text"))).getText();

						if (strForgotPasswrodLinkSent.contains("Check your email")) {
							Reporter.log("The " + sTestCaseName + " passed successfully");

						} else {
							//logErrorToReporter();
							Reporter.log("Failed cause :" + PropertyLoader.getInstance()
									.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
							log.error("Failed cause :" + PropertyLoader.getInstance()
									.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
							Assert.fail();
						}

					} else {
						//logErrorToReporter();
						Reporter.log("Failed cause :" + PropertyLoader.getInstance()
								.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
						log.error("Failed cause :" + PropertyLoader.getInstance()
								.getProperty("account.forgetpassword.verifyforgetpasswordurlerror"));
						Assert.fail();
					}
				}
				iTestCaseRow--;
			}
		} catch (Exception e) {
			//logErrorToReporter();
			Reporter.log("Failed cause :" + PropertyLoader.getInstance().getProperty("verifyforgetpasswordurlerror"));
			log.error("Failed cause :" + PropertyLoader.getInstance().getProperty("verifyforgetpasswordurlerror"));
			Assert.fail();
		}
	}

	/** The Forgotyourpassword_SuccessMessageSec element. */
	@FindBy(how = How.XPATH, using = Forgotyourpassword_SuccessMessageSec_XPATH)
	@CacheLookup
	private WebElement Forgotyourpassword_SuccessMessageSec_Element;

	/**
	 * Gets the Forgotyourpassword_SuccessMessageSec
	 * 
	 * @return the Forgotyourpassword_SuccessMessageSec
	 */
	public String getForgotyourpassword_SuccessMessageSec_Element() {
		return Forgotyourpassword_SuccessMessageSec_Element.getText();
	}

	/** The Forgotyourpassword_SuccessMessageIcon element. */
	@FindBy(how = How.XPATH, using = Forgotyourpassword_SuccessMessageIcon_XPATH)
	@CacheLookup
	private WebElement Forgotyourpassword_SuccessMessageIcon_Element;

	/**
	 * Gets the ForgotyourpasswordIcon_SuccessMessage
	 * 
	 * @return the ForgotyourpasswordIcon_SuccessMessage
	 */
	public String getForgotyourpassword_SuccessMessageIcon_Element() {
		return Forgotyourpassword_SuccessMessageIcon_Element.getTagName();
	}

	/** The Forgotyourpassword_SuccessMessageText element. */
	@FindBy(how = How.XPATH, using = Forgotyourpassword_SuccessMessageText_XPATH)
	@CacheLookup
	private WebElement Forgotyourpassword_SuccessMessageText_Element;

	/**
	 * Gets the ForgotyourpasswordText_SuccessMessage
	 * 
	 * @return the ForgotyourpasswordText_SuccessMessage
	 */
	public String getForgotyourpassword_SuccessMessageText_Element() {
		return Forgotyourpassword_SuccessMessageText_Element.getText();
	}

	/** The Forgotyourpassword_ErrorMessageSec element. */
	@FindBy(how = How.XPATH, using = Forgotyourpassword_ErrorMessageSec_XPATH)
	@CacheLookup
	private WebElement Forgotyourpassword_ErrorMessageSec_Element;

	/**
	 * Gets the Forgotyourpassword_ErrorMessageSec
	 * 
	 * @return the Forgotyourpassword_ErrorMessageSec
	 */
	public String getForgotyourpassword_ErrorMessageSec_Element() {
		return Forgotyourpassword_ErrorMessageSec_Element.getText();
	}

	/** The Forgotyourpassword_ErrorMessageIcon element. */
	@FindBy(how = How.XPATH, using = Forgotyourpassword_ErrorMessageIcon_XPATH)
	@CacheLookup
	private WebElement Forgotyourpassword_ErrorMessageIcon_Element;

	/**
	 * Gets the Forgotyourpassword_ErrorMessageIcon
	 * 
	 * @return the Forgotyourpassword_ErrorMessageIcon
	 */
	public String getForgotyourpassword_ErrorMessageIcon_Element() {
		return Forgotyourpassword_ErrorMessageIcon_Element.getText();
	}

	/** The Forgotyourpassword_ErrorMessageText element. */
	@FindBy(how = How.XPATH, using = Forgotyourpassword_ErrorMessageText_XPATH)
	@CacheLookup
	private WebElement Forgotyourpassword_ErrorMessageText_Element;

	/**
	 * Gets the Forgotyourpassword_ErrorMessageText
	 * 
	 * @return the Forgotyourpassword_ErrorMessageText
	 */
	public String getForgotyourpassword_ErrorMessageText_Element() {
		return Forgotyourpassword_ErrorMessageText_Element.getText();
	}

	public static  void enterUserNameForForgotPassword(String Uname, String Pass)
			throws ParseException, InterruptedException {
		LoginGecWebPage.enter_LoginUserName(Uname);
		LoginGecWebPage.enter_LoginPassword(Pass);
		ForgetYourPasswordPage.click_ForgotPaswordLink();

		// wait for page load
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

	}

	public  static void  resetPasswordWithOldPassAndCheckValidatioMsg(int iTestCaseRow) throws Throwable {

		int loopCount = 1;
		ArrayList<String> oldPasswordList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {

			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();
			String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_USA);
			String sTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_TestCaseName);
			String emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_USA);
			String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_CANADA);
			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainUserName = sTestCaseName.toLowerCase().contains("UserName".toLowerCase());

			for (int i = 1; i <= 5; i++) {
				Reporter.log("  ");
				if (isTestCaseContainCheckOut) {
					Reporter.log("Adding item into cart and Clicking on CheckOut Button");

					SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					while (isUrlContainsTokenFailure && loopCount <= 5) {
						ViewCartPage.click_ViewShoppingCartCheckOutButton();

						Thread.sleep(2000);
						isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
								.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

						loopCount++;
					}

				} else {
					Thread.sleep(3000);
					LoginGecWebAction.click_Login_MyAccount_CommonLink();
					LoginGecWebAction.click_Popup_Login_button();

				}
				if (isTestCaseContainUserName) {
					LoginGecWebPage.enter_LoginUserName(username);
				} else {
					LoginGecWebPage.enter_LoginUserName(emailid);
				}
				// click on Forgot Your Password? Click here link
				Reporter.log(
						PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

				ForgetYourPasswordPage.click_ForgotPaswordLink();

				Thread.sleep(3000);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				// TempEmailAction.verifyForgetPasswordMailLinkOldPassValidations(oldPasswordList,
				// objSA, parentwindow,
				// emailid, password, sTestCaseName, i);

				TempEmailAction.verifyForgetPasswordMailLinkOldPassValidationsTemp(oldPasswordList, objSA, parentwindow,
						emailid, password, sTestCaseName, i, tempEmailWebAddress);
				Thread.sleep(3000);
				LoginGecWebPage.hover_LoginMyAccountCommonButton();
				LoginGecWebPage.click_SignoutButton();
			}

			objSA.assertAll();

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			Assert.fail();
		}
	}

	public  static void  verifyResetPasswordWithOldPassValidatioMsg(ArrayList<String> oldPasswordList, SoftAssert objSA,
			String strTestCaseName, String password, int outerLoopCount)
			throws Throwable, ParseException, InterruptedException {

		Thread.sleep(5000);
		String strText = "";
		String strRandomPassword = "";
		String strPassword = password;
		boolean isCompleteOrderPagePresent = true;

		String strExpectedLastThreePassMsg = PropertyLoader.getInstance()
				.getProperty("ForgotPassword.ResetPassword.LastThreeUsedPassText");
		strExpectedLastThreePassMsg = CommonMethods.getStringTrimmingSpaces(strExpectedLastThreePassMsg);

		String strDiffThanPreviousPassMsg = PropertyLoader.getInstance()
				.getProperty("ForgotPassword.ResetPassword.YourNewPassMustDiffThanPreUsedPassText");
		strDiffThanPreviousPassMsg = CommonMethods.getStringTrimmingSpaces(strDiffThanPreviousPassMsg);

		int oldPasswordCount = oldPasswordList.size();
		if (outerLoopCount != 5) {
			if (oldPasswordCount != 0) {
				for (int j = 0; j < oldPasswordCount; j++) {
					Reporter.log("  ");
					String oldPass = oldPasswordList.get(j);
					Reporter.log("(" + (j + 1) + ")** For old password --> " + oldPass
							+ " verify validation msg displayed or not ");
					LoginGecWebPage.enter_NewPassword(oldPass);
					LoginGecWebPage.enter_ReEnterNewPassword(oldPass);
					LoginGecWebPage.click_ResetPassword();

					CommonMethods
							.waitTillElementIsVisible(getInstance().getDriver(),
									"xpath==" + PropertyLoader.getInstance().getProperty(
											"ForgotPassword.ResetPassword.LastThreeOrPreviousPasswordValidationMsg"),
									30);
					String strValidationMsgWeb = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"ForgotPassword.ResetPassword.LastThreeOrPreviousPasswordValidationMsg")),
							"").getText();

					Reporter.log("<--- Validation msg at web ---> " + strValidationMsgWeb);

					strValidationMsgWeb = CommonMethods.getStringTrimmingSpaces(strValidationMsgWeb);

					boolean isLassThreePassValidationMsgPresent = strValidationMsgWeb
							.equalsIgnoreCase(strExpectedLastThreePassMsg);
					boolean isDifferantThanPrevoiusPassValidationMsgPresent = strValidationMsgWeb
							.equalsIgnoreCase(strDiffThanPreviousPassMsg);

					objSA.assertTrue(
							isLassThreePassValidationMsgPresent || isDifferantThanPrevoiusPassValidationMsgPresent,
							"(" + (j + 1) + ")** For old password --> '" + oldPass
									+ "' validation msg dispalyed was not as expected.");
				}
			}
			strRandomPassword = PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.StaticPassword")
					+ CommonMethods.getPlaneRandomString(3);

			System.out.println("strRandomPassword---> " + strRandomPassword);
			oldPasswordList.add(strRandomPassword);
			strPassword = strRandomPassword;

			Reporter.log("  ");
			Reporter.log("<--- Reset password ---> New password ---> '" + strPassword + "'");
			strText = "<---- Reset password ---> New password --->'" + strPassword
					+ "' --> verify user able to access account or not.";
		}
		if (outerLoopCount == 5) {
			strPassword = oldPasswordList.get(0);
		}
		LoginGecWebPage.enter_NewPassword(strPassword);

		LoginGecWebPage.enter_ReEnterNewPassword(strPassword);

		LoginGecWebPage.click_ResetPassword();
		if (outerLoopCount == 5) {
			strText = "<---- Reset password to old passowrd which is before three passwords --> '" + strPassword
					+ "' --> verify user able reset password and access account or not.";
		}
		Reporter.log("  ");
		Reporter.log(strText);
		if (strTestCaseName.toLowerCase().contains("CheckOut".toLowerCase())) {
			Thread.sleep(5000);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath"),
					50);
			isCompleteOrderPagePresent =getInstance().getDriver().getCurrentUrl().contains("CheckOut".toLowerCase());
			Assert.assertTrue(isCompleteOrderPagePresent,
					"Checkout-> Reset password=> 'Complete order page' displayed");
			Reporter.log("Checkout -> Reset password User redirected to 'Complete order page'");
			HomePage.click_GlobalLogo();

		} else {
			Thread.sleep(6000);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
					100);
			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				Assert.assertTrue(false, "Reset password=> 'Account management page' displayed");
			}
			Reporter.log("Reset password--> User redirected to 'Account management page'");
		}

		System.out.println("<-------------------- oldPasswordList--------------> " + oldPasswordList);

	}

	public  static void  verifyMultipleForgetYourPasswordLink(int iTestCaseRow) throws Throwable {

		int loopCount = 1;

		try {
			// String redirectedPageURL = "";
			String parentwindow =getInstance().getDriver().getWindowHandle();
			String ItemKeyList = CommonMethods.getInputDataString();
			String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_USA);
			String emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_USA);
			String strTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantForgotPassword_N24.Col_TestCaseName);
			String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_USA);
			ArrayList<String> timeStampList = new ArrayList<String>();
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_USA);
				;
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_CANADA);
				;
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_QA_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);
				username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_Password_PROD_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_CANADA);
			}
			boolean isTestCaseContainCheckOut = strTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainUserName = strTestCaseName.toLowerCase().contains("UserName".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			Reporter.log("<--------- Send 3 'Forgot password' link to email ------>");
			for (int i = 1; i <= 3; i++) {
				if (isTestCaseContainUserName) {
					LoginGecWebPage.enter_LoginUserName(username);
				} else {
					LoginGecWebPage.enter_LoginUserName(emailid);
				}
				// click on Forgot Your Password? Click here link
				Reporter.log(
						PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

				ForgetYourPasswordPage.click_ForgotPaswordLink();

				Thread.sleep(3000);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				String redirectedPageHeader = LoginGecWebPage.get_ForgetPasswordEmailHeader().getText();

				Assert.assertTrue(redirectedPageHeader.contains("Did you forget your password"),
						"Headrer contains 'Did you forget your password'");
				LoginGecWebPage.click_EmailLinkTo();
				Thread.sleep(3000);
				LoginGecWebPage.click_BackToSignIn();
			}
			timeStampList =CommonMethods.TimeStampListFromCurrentISTime(3);
			System.out.println("timeStampList --> " + timeStampList);

			getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
			getInstance().getDriver().get(tempEmailWebAddress);
			String tempMailWebTabwindow =getInstance().getDriver().getWindowHandle();

			// * go to your temporary mail button
			// TempEmailPage.click_goToYourTempMailButton();

			// LoginGecWebPage.enter_EmailIdInTextBox(username);
			//
			// CommonMethods.enterOnlyKeysInText(driver,
			// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
			// Keys.ENTER,
			// "EmailIdtextfield");
			Reporter.log("  ");
			Reporter.log("<--------- Verify 3 emails received in inbox or not ------>");

			// verifyGlobalMultipleForgotPasswordMail(emailid, password,
			// strTestCaseName, parentwindow,
			// tempMailWebTabwindow, timeStampList);
			verifyGlobalMultipleForgotPasswordMailTemp(emailid, password, strTestCaseName, parentwindow,
					tempMailWebTabwindow, timeStampList);

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("account.forgetpassword.verifyforgetpasswordpageerror"));
			Assert.fail();
		}
	}

	public  static void  verifyGlobalMultipleForgotPasswordMail(String username, String password, String strTestCaseName,
			String parentwindow, String tempMailWebTabwindow, ArrayList<String> timeList) throws Throwable {

		ArrayList<String> indexForgotPwdMailList = new ArrayList<String>();

		boolean isEnterNewPasswordFieldPresent = false;
		String resetPasswordWindow = "";
		int loopCount = 1;
		int forgotPwdLinkCount = 0;
		List<WebElement> mailSubjectList = null;
		Set<String> allWindows = null;
		try {
			TempEmailPage.enter_EmailIdInTextBox(username);

			CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
					"EmailIdtextfield");
			do {
				Thread.sleep(2000);
				// Handling google adsence
				boolean isGoogleAdsenseInboxPresent =getInstance().getDriver().getCurrentUrl()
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
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList"), 80);

				mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList")));

				for (int i = 0; i < mailSubjectList.size(); i++) {

					boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubject(i + 1).getText()
							.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempMail.GlobalMailsubject"));

					if (isGlobalmailsubjectPresent) {
						String WebMailTimeStamp = TempEmailPage.get_MailTimeStamp(i + 1).getText();

						if (timeList.contains(WebMailTimeStamp)) {
							indexForgotPwdMailList.add(String.valueOf((i + 1)));
							forgotPwdLinkCount++;
						}

					}
					// Restrict to three link search
					if (forgotPwdLinkCount == 3) {
						break;
					}
				}

				loopCount++;
			} while (forgotPwdLinkCount < 3 && loopCount < 11);
			if (loopCount == 11) {
				Assert.assertTrue(false, "Forgot password link received in inbox");
			}
			int random = CommonMethods.getRandomInt(0, 2);
			// Reset password with one link
			Reporter.log("  ");
			Reporter.log("<--------- Randomely selected reset password link email index ------>" + (random + 1));

			System.out.println("<--------- Randomely selected reset password link email index ------>" + (random + 1));
			TempEmailPage.get_ShowHtmlVersionText(Integer.parseInt(indexForgotPwdMailList.get(random))).click();

			TempEmailPage.click_EmailForgetPasswordLink();
			indexForgotPwdMailList.remove(random);
			if (!(mailSubjectList.isEmpty())) {
				allWindows =getInstance().getDriver().getWindowHandles();

				for (String string : allWindows) {

					System.out.println("string-> " + string);
					if (!(string.contains(parentwindow) || string.contains(tempMailWebTabwindow))) {
						resetPasswordWindow = string;
						getInstance().getDriver().switchTo().window(string);

					}
				}
			}
			Thread.sleep(5000);
			isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"),
					3);
			if (!isEnterNewPasswordFieldPresent) {

				getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
				getInstance().getDriver().switchTo().window(tempMailWebTabwindow);

			}

			verifyCreateNewPasswordLogin(username, password, strTestCaseName);
			getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
			// Check other links are expired or not
			Reporter.log("  ");
			Reporter.log("<--------- verify other links restrict user to reset password or not -------->");
			for (int j = 0; j <= 1; j++) {
				String emailIndex = indexForgotPwdMailList.get(j);
				Reporter.log("  ");
				Reporter.log("<---------  selected reset password link email index ------> " + emailIndex);
				getInstance().getDriver().switchTo().window(tempMailWebTabwindow);
				Thread.sleep(3000);
				TempEmailPage.get_ShowHtmlVersionText(Integer.parseInt(emailIndex)).click();
				TempEmailPage.click_EmailForgetPasswordLink();
				Thread.sleep(1000);

				allWindows =getInstance().getDriver().getWindowHandles();

				for (String string : allWindows) {

					System.out.println("string-> " + string);
					if (!(string.contains(parentwindow) || string.contains(tempMailWebTabwindow))) {
						resetPasswordWindow = string;
						getInstance().getDriver().switchTo().window(string);

					}
				}
				Thread.sleep(3000);
				isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"), 15);
				Reporter.log("Is reset password page present -->  " + isEnterNewPasswordFieldPresent);
				Assert.assertFalse(isEnterNewPasswordFieldPresent,
						"Reset password with remaining link having position -->" + emailIndex
								+ " --> Reset password page present.");

				getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
			}
			getInstance().getDriver().switchTo().window(parentwindow);

		} catch (Exception e) {
			Assert.fail(e.getMessage());
			System.out.println("Forgot password link not received in inbox");
		}

	}

	public  static void  verifyGlobalMultipleForgotPasswordMailTemp(String username, String password,
			String strTestCaseName, String parentwindow, String tempMailWebTabwindow, ArrayList<String> timeList)
			throws Throwable {

		ArrayList<String> indexForgotPwdMailList = new ArrayList<String>();

		boolean isEnterNewPasswordFieldPresent = false;
		String resetPasswordWindow = "";
		int loopCount = 1;
		int forgotPwdLinkCount = 0;
		List<WebElement> mailSubjectList = null;
		Set<String> allWindows = null;
		try {

			do {
				Thread.sleep(2000);

				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp"), 80);

				mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp")));

				for (int i = 0; i < mailSubjectList.size(); i++) {

					boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubjectTemp(i + 1).getText()
							.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempMail.GlobalMailsubject"));

					if (isGlobalmailsubjectPresent) {
						String WebMailTimeStamp = TempEmailPage.get_MailTimeStampTemp(i + 1).getText();

						if (timeList.contains(WebMailTimeStamp)) {
							indexForgotPwdMailList.add(String.valueOf((i + 1)));
							forgotPwdLinkCount++;
						}

					}
					// Restrict to three link search
					if (forgotPwdLinkCount == 3) {
						break;
					}
				}

				loopCount++;
			} while (forgotPwdLinkCount < 3 && loopCount < 11);
			if (loopCount == 11) {
				Assert.assertTrue(false, "Forgot password link received in inbox");
			}
			int random = CommonMethods.getRandomInt(0, 2);
			// Reset password with one link
			Reporter.log("  ");
			Reporter.log("<--------- Randomely selected reset password link email index ------>" + (random + 1));

			System.out.println("<--------- Randomely selected reset password link email index ------>" + (random + 1));

			TempEmailPage.get_MailSubjectTemp(Integer.parseInt(indexForgotPwdMailList.get(random))).click();
			Thread.sleep(1000);
			WebElement frameElement = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailBodyFrame")), "Frame Element");
			getInstance().getDriver().switchTo().frame(frameElement);

			TempEmailPage.click_EmailForgetPasswordLinkTemp();
			Thread.sleep(3000);
			indexForgotPwdMailList.remove(random);
			if (!(mailSubjectList.isEmpty())) {
				allWindows =getInstance().getDriver().getWindowHandles();

				for (String string : allWindows) {

					System.out.println("string-> " + string);
					if (!(string.contains(parentwindow) || string.contains(tempMailWebTabwindow))) {
						resetPasswordWindow = string;
						getInstance().getDriver().switchTo().window(string);

					}
				}
			}
			Thread.sleep(5000);
			isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"),
					3);
			if (!isEnterNewPasswordFieldPresent) {

				getInstance().getDriver().switchTo().window(resetPasswordWindow).close();
				getInstance().getDriver().switchTo().window(tempMailWebTabwindow);

				boolean isEmailHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailHeader"), 2);

				if (isEmailHeaderPresent) {
					getInstance().getDriver().navigate().back();
				}

			}

			verifyCreateNewPasswordLogin(username, password, strTestCaseName);
			getInstance().getDriver().switchTo().window(resetPasswordWindow).close();

			// Check other links are expired or not
			Reporter.log("  ");
			Reporter.log("<--------- verify other links restrict user to reset password or not -------->");
			for (int j = 0; j <= 1; j++) {
				String emailIndex = indexForgotPwdMailList.get(j);
				Reporter.log("  ");
				Reporter.log("<---------  selected reset password link email index ------> " + emailIndex);
				getInstance().getDriver().switchTo().window(tempMailWebTabwindow);

				Thread.sleep(3000);
				boolean isEmailHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailHeader"), 2);

				if (isEmailHeaderPresent) {
					getInstance().getDriver().navigate().back();
				}

				TempEmailPage.get_MailTimeStampTemp(Integer.parseInt(emailIndex)).click();
				Thread.sleep(1000);
				frameElement = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailBodyFrame")), "Frame Element");
				getInstance().getDriver().switchTo().frame(frameElement);

				TempEmailPage.click_EmailForgetPasswordLinkTemp();
				Thread.sleep(1000);

				allWindows =getInstance().getDriver().getWindowHandles();

				for (String string : allWindows) {

					System.out.println("string-> " + string);
					if (!(string.contains(parentwindow) || string.contains(tempMailWebTabwindow))) {
						resetPasswordWindow = string;
						getInstance().getDriver().switchTo().window(string);

					}
				}
				Thread.sleep(3000);
				isEnterNewPasswordFieldPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.EnterPassword"), 15);
				Reporter.log("Is reset password page present -->  " + isEnterNewPasswordFieldPresent);
				Assert.assertFalse(isEnterNewPasswordFieldPresent,
						"Reset password with remaining link having position -->" + emailIndex
								+ " --> Reset password page present.");

			}
			getInstance().getDriver().switchTo().window(parentwindow);

		} catch (Exception e) {
			Assert.fail(e.getMessage());
			System.out.println("Forgot password link not received in inbox");
		}

	}

	public  static void  verifyResetPasswordRequirements(int iTestCaseRow, String strTestCaseName) throws Throwable {

		int loopCount = 1;

		String ItemKeyList = CommonMethods.getInputDataString();

		try {

			String emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_USA);
			String username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_USA);

			String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_USA);
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_UAT_CANADA);
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_USA);
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_QA_CANADA);
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_QA_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				emailId = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_EmailId_PROD_CANADA);
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantForgotPassword_N24.Col_UserName_PROD_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantForgotPassword_N24.Col_TempEmailWebAddress_PROD_CANADA);

			}
			String parentwindow =getInstance().getDriver().getWindowHandle();
			boolean isTestCaseContainCheckOut = strTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainUserName = strTestCaseName.toLowerCase().contains("UserName".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			if (isTestCaseContainUserName) {
				LoginGecWebPage.enter_LoginUserName(username);
			} else {
				LoginGecWebPage.enter_LoginUserName(emailId);
			}
			// click on Forgot Your Password? Click here link
			Reporter.log(
					PropertyLoader.getInstance().getProperty("account.forgetpassword.clickforgetyourpasswordlink"));

			ForgetYourPasswordPage.click_ForgotPaswordLink();

			LoginGecWebPage.click_EmailLinkTo();

			getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
			getInstance().getDriver().get(tempEmailWebAddress);
			String tempMailWebTabwindow =getInstance().getDriver().getWindowHandle();

			// // * go to your temporary mail button
			// TempEmailPage.click_goToYourTempMailButton();
			//
			// TempEmailPage.enter_EmailIdInTextBox(emailId);
			//
			// CommonMethods.enterOnlyKeysInText(driver,
			// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
			// Keys.ENTER,
			// "EmailIdtextfield");
			// *verify mail subject
			// TempEmailAction.verifyGlobalForgotPasswordMail(emailId,
			// parentwindow, tempMailWebTabwindow);
			// *verify mail subject
			TempEmailAction.verifyGlobalForgotPasswordMailTemp(emailId, parentwindow, tempMailWebTabwindow);

			validateResetPasswordReqValidations(iTestCaseRow, strTestCaseName);

			LoginGecWebPage.click_ResetPassword();

			if (strTestCaseName.toLowerCase().contains("CheckOut".toLowerCase())) {

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath"),
						50);
				boolean isCompleteorederpagepresent =getInstance().getDriver().getCurrentUrl()
						.contains("CheckOut".toLowerCase());
				Assert.assertTrue(isCompleteorederpagepresent,
						"Checkout-> Reset password=> 'Complete order page' displayed");
				Reporter.log("Checkout -> Change password User redirected to 'Complete order page'");

			} else {
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
						70);
				if (!(getInstance().getDriver().getTitle()
						.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
					Assert.assertTrue(false, "Reset password=> 'Account management page' displayed");
				}
				Reporter.log("Reset password--> User redirected to 'Account management page'");
			}

		} catch (Exception e) {
			// TODO: handle exception

		}
	}

	public  static void  validateResetPasswordReqValidations(int iTestCaseRow, String strTestCaseName)
			throws Throwable, ParseException {
		SoftAssert objSA = new SoftAssert();
		ArrayList<Boolean> activeValidationMsgStatus = new ArrayList<Boolean>();
		String strActiveValidationMsg;
		int activeValidationCount;
		List<WebElement> activeValidationlist = null;
		String strInputString = "";
		while (iTestCaseRow >= 1) {
			String exceltestcaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantForgotPassword_N24.Col_TestCaseName);
			String actionFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantForgotPassword_N24.Col_ActionFlag);
			if (!(exceltestcaseName.toLowerCase().contains(strTestCaseName.toLowerCase()))) {
				break;
			}

			Reporter.log("Check validation for '" + actionFlag + "'");
			switch (actionFlag) {
			case "ATLEASTONEUPPERCASE":
				Reporter.log(" ");
				strInputString = CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 6)).toUpperCase();
				LoginGecWebPage.enter_NewPassword(strInputString);
				LoginGecWebPage.enter_ReEnterNewPassword(strInputString);
				strActiveValidationMsg = ForgetYourPasswordPage.get_ActiveValidationMsg(1).getText();
				Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);
				strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				boolean isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
				objSA.assertTrue(isActivationMsgPresent,
						"Enter --> " + strInputString + "In 'new password' field --> pwd contains at least one "
								+ actionFlag.toLowerCase() + " must be tick");
				String strPwdNotMeetReqMsg = LoginGecWebPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				boolean isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "ATLEASTONELOWERCASE":
				Reporter.log(" ");
				strInputString = CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 6)).toLowerCase();
				LoginGecWebPage.enter_NewPassword(strInputString);
				LoginGecWebPage.enter_ReEnterNewPassword(strInputString);
				strActiveValidationMsg = ForgetYourPasswordPage.get_ActiveValidationMsg(1).getText();
				Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);
				strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
				objSA.assertTrue(isActivationMsgPresent,
						"Enter --> " + strInputString + "In 'new password' field --> pwd contains at least one "
								+ actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = LoginGecWebPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "ATLEASTONENUMBER":
				Reporter.log(" ");
				strInputString = CommonMethods.getPlaneRandomNumber(CommonMethods.getRandomInt(2, 6));
				LoginGecWebPage.enter_NewPassword(strInputString);
				LoginGecWebPage.enter_ReEnterNewPassword(strInputString);
				strActiveValidationMsg = ForgetYourPasswordPage.get_ActiveValidationMsg(1).getText();
				Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);
				strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
				objSA.assertTrue(isActivationMsgPresent,
						"Enter --> " + strInputString + "In 'new password' field --> pwd contains at least one "
								+ actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = LoginGecWebPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "ATLEASTONESPECIALCHARACTER":
				// strInputString =
				Reporter.log(" ");
				LoginGecWebPage.enter_NewPassword("@$%@$@&*");
				LoginGecWebPage.enter_ReEnterNewPassword("@$%@$@&*");
				strActiveValidationMsg = ForgetYourPasswordPage.get_ActiveValidationMsg(1).getText();
				Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);
				strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
				objSA.assertTrue(isActivationMsgPresent,
						"Enter --> " + strInputString + "In 'new password' field --> pwd contains at least one "
								+ actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = LoginGecWebPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "ATLEAST8CHARACTERS":
				activeValidationlist.clear();
				activeValidationMsgStatus.clear();
				activeValidationCount = 0;
				int charecterCount = CommonMethods.getNumericValue(String.valueOf(CommonMethods.getRandomInt(1, 7)));
				Reporter.log(" ");
				Reporter.log(
						"<-- Enter characters less than 8 verify 'Atlest 8 charaters' validation message tick activated or not -->");

				strInputString = CommonMethods.getPlaneRandomString(charecterCount);
				LoginGecWebPage.enter_NewPassword(strInputString);
				LoginGecWebPage.enter_ReEnterNewPassword(strInputString);
				activeValidationlist = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ActiveValidationMsg")));
				activeValidationCount = activeValidationlist.size();
				for (int i = 1; i <= activeValidationCount; i++) {

					strActiveValidationMsg = ForgetYourPasswordPage.get_ActiveValidationMsg(i).getText();
					Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);

					strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
					isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
					activeValidationMsgStatus.add(isActivationMsgPresent);
				}

				objSA.assertFalse(activeValidationMsgStatus.contains(true), "Enter --> " + strInputString
						+ "In 'new password' field --> pwd contains " + actionFlag.toLowerCase() + " must not be tick");
				Reporter.log(" ");
				activeValidationlist.clear();
				activeValidationMsgStatus.clear();
				Reporter.log(
						"<--- Enter characters grater than 8 verify 'Atlest 8 charaters' validation message tick activated or not -->");
				charecterCount = CommonMethods.getNumericValue(actionFlag);
				strInputString = CommonMethods.getPlaneRandomString(charecterCount);
				LoginGecWebPage.enter_NewPassword(strInputString);
				LoginGecWebPage.enter_ReEnterNewPassword(strInputString);
				activeValidationlist = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ActiveValidationMsg")));
				activeValidationCount = activeValidationlist.size();
				for (int i = 1; i <= activeValidationCount; i++) {

					strActiveValidationMsg = ForgetYourPasswordPage.get_ActiveValidationMsg(i).getText();
					Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);

					strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
					isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
					activeValidationMsgStatus.add(isActivationMsgPresent);
				}

				objSA.assertTrue(activeValidationMsgStatus.contains(true), "Enter --> " + strInputString
						+ "In 'new password' field --> pwd contains " + actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = LoginGecWebPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "NOTEXCEED20CHARACTERS":
				// charecterCount =
				// CommonMethods.getNumericValue(String.valueOf(CommonMethods.getRandomInt(21,
				// 23)));
				// Reporter.log(" ");
				// Reporter.log(
				// "<-- Enter characters grater than 20 verify 'should not
				// exceed 20 characters' validation msg tick activated or
				// not -->");
				//
				// strInputString =
				// CommonMethods.getPlaneRandomString(charecterCount);
				// LoginGecWebPage.enter_NewPassword(strInputString);
				// LoginGecWebPage.enter_ReEnterNewPassword(strInputString);
				// activeValidationlist =
				// CommonMethods.getAllElements(driver,
				// By.xpath(PropertyLoader
				// .getInstance().getProperty("ForgotPassword.ResetPassword.ActiveValidationMsg")));
				// activeValidationCount = activeValidationlist.size();
				// for (int i = 1; i <= activeValidationCount; i++) {
				//
				// strActiveValidationMsg =
				// ForgetYourPasswordPage.get_ActiveValidationMsg(i).getText();
				// Reporter.log("Validation message tick at web ---> " +
				// strActiveValidationMsg);
				//
				// strActiveValidationMsg =
				// CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				// isActivationMsgPresent =
				// strActiveValidationMsg.contains(actionFlag.toLowerCase());
				// activeValidationMsgStatus.add(isActivationMsgPresent);
				// }
				//
				// objSA.assertFalse(activeValidationMsgStatus.contains(true),
				// "Enter --> " + strInputString + "In 'new password' field
				// --> pwd contains "
				// + actionFlag.toLowerCase() + " must not be tick");

				Reporter.log(" ");

				Reporter.log(
						"<--- Enter characters less than 20 verify 'should not exceed 20 characters' validation message tick activated or not -->");
				charecterCount = CommonMethods.getNumericValue(actionFlag);
				strInputString = CommonMethods.getPlaneRandomString(charecterCount);
				LoginGecWebPage.enter_NewPassword(strInputString);
				LoginGecWebPage.enter_ReEnterNewPassword(strInputString);
				activeValidationlist = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ActiveValidationMsg")));
				activeValidationCount = activeValidationlist.size();
				for (int i = 1; i <= activeValidationCount; i++) {

					strActiveValidationMsg = ForgetYourPasswordPage.get_ActiveValidationMsg(i).getText();
					Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);

					strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
					isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
					activeValidationMsgStatus.add(isActivationMsgPresent);
				}

				objSA.assertTrue(activeValidationMsgStatus.contains(true), "Enter --> " + strInputString
						+ "In 'new password' field --> pwd contains " + actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = LoginGecWebPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;

			case "VALIDCOMBINATION":
				Reporter.log(" ");
				activeValidationlist.clear();
				activeValidationMsgStatus.clear();
				activeValidationCount = 0;
				Reporter.log(
						"<-- Enter password as per requirement verify all validation messages are tick or not -->");

				strInputString = CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 5)).toUpperCase()
						+ CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 4)).toLowerCase() + "@"
						+ String.valueOf(CommonMethods.getPlaneRandomNumber(CommonMethods.getRandomInt(2, 6))
								+ CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 6)));
				LoginGecWebPage.enter_NewPassword(strInputString);
				LoginGecWebPage.enter_ReEnterNewPassword(strInputString);
				activeValidationlist = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("ForgotPassword.ResetPassword.ActiveValidationMsg")));
				activeValidationCount = activeValidationlist.size();
				for (int i = 1; i <= activeValidationCount; i++) {

					strActiveValidationMsg = ForgetYourPasswordPage.get_ActiveValidationMsg(i).getText();
					Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);

				}
				objSA.assertTrue(activeValidationCount == 6,
						"Password enter as per requirement and all required validation are tick");
				isPasswordNotMeetReqMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("ForgotPassword.ResetPassword.PasswordNotMeetRequirementValidationMsg"),
						10);

				objSA.assertFalse(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> 'Password not meet requirement' validation message present");

				Reporter.log(" ");

				break;
			}
			iTestCaseRow--;
		}

		objSA.assertAll();
	}

}
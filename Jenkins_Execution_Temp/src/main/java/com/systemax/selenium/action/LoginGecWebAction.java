package com.systemax.selenium.action;

import java.text.ParseException;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.stereotype.Component;
import org.testng.Assert;
import org.testng.Reporter;

import com.systemax.selenium.constants.ConstantCreateAccounts;
import com.systemax.selenium.constants.ConstantCreateAccounts_N24;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CommonMethodsFunctional;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;



	public class LoginGecWebAction  extends BaseClass{
		

	// ReadExcelTestData
	String projectPath = System.getProperty("user.dir");
	String filepath = projectPath + "\\src\\test\\resources\\testdata\\GECWeb2.0_TestData.xls";
	String sheetname = "Login";
	String valuefromExcel[][];

	static String textMessage = null;

	/** The methodeName. */
	// private static String methodeName = "";


	/** The logger. */
	private static final Logger log = LogManager.getLogger(LoginGecWebAction.class);

	/** The driver. */
	//public  WebDriver driver;

	/** The element. */
	// private static WebElement element = null;

	/** The SignIn_Button */
	private final String SignIn_Button_XPATH = ".//*[@id='midsec']//input[contains(@class, 'signin')]";
	/** The RememberMe_Check */
	private final static String RememberMe_Check_XPATH = ".//*[@class='remem_me']/*[@id='automaticLogin']";
	/** The RememberMe_Label */
	private final static String RememberMe_Label_XPATH = ".//*[@class='remem_me']/label";

	/** BackButton_Hyperlink_Label */
	private final static String BackButton_Hyperlink_XPATH = "//*[@class='backText']";

	/** The SignIn_Button element. */
	@FindBy(how = How.XPATH, using = SignIn_Button_XPATH)
	@CacheLookup
	private WebElement SignIn_Button_Element;

	/**
	 * Gets the RememberMe_Check
	 * 
	 * @return the RememberMe_Check
	 */
	// public static void  getSignIn_Button_Element() {
	// try {
	// // if user is log in then logout that user
	// // CommonMethodsFunctional.userLogout(driver);
	//
	// // QuickOrder.verifyFooterQuickOrderBlankItemValidation();
	//
	// // wait for page load
	// // CommonMethods.waitForPageLoaded(driver);
	//
	// // Click on Log In link
	// //
	// Reporter.log(PropertyLoader.getInstance().getProperty("account.clickLogInLink"));
	// // driver
	// // .findElement(By
	// //
	// .xpath(".//*[@id='global']//a[@href='/account/promptLogin'][text()[contains(.,'Log
	// // In')]]"))
	// // .click();
	// //
	// // if
	// //
	// (!(SignIn_Button_Element.getAttribute("type").equalsIgnoreCase("submit")))
	// // {
	// // //logErrorToReporter();
	// // Reporter.log("Failed cause : " +
	// //
	// PropertyLoader.getInstance().getProperty("account.login.signinerror"));
	// // log.error("Failed cause : " +
	// //
	// PropertyLoader.getInstance().getProperty("account.login.signinerror"));
	// // Assert.fail();
	// // }
	// Reporter.log("Test Case Passed ");
	//
	// } catch (Exception e) {
	// //logErrorToReporter();
	// Reporter.log("Failed cause : " +
	// PropertyLoader.getInstance().getProperty("account.login.loginerror"));
	// log.error("Failed cause : " +
	// PropertyLoader.getInstance().getProperty("account.login.loginerror"));
	// Assert.fail();
	// }
	// // return SignIn_Button_Element.getAttribute("type");
	// }

	/** The RememberMe_Check element. */
	@FindBy(how = How.XPATH, using = RememberMe_Check_XPATH)
	@CacheLookup
	private static WebElement RememberMe_Check_Element;

	/**
	 * Gets the RememberMe_Check
	 */
	public static void  getRememberMe_Check_Element() {
		try {
			// if user is log in then logout that user
			// CommonMethodsFunctional.userLogout(driver);

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			// Click on Log In link
			Reporter.log(PropertyLoader.getInstance().getProperty("account.clickLogInLink"));
			getInstance().getDriver()
					.findElement(By
							.xpath(".//*[@id='global']//a[@href='/account/promptLogin'][text()[contains(.,'Log In')]]"))
					.click();

			if (!RememberMe_Check_Element.getAttribute("type").equalsIgnoreCase("checkbox")) {
				// logErrorToReporter();
				Reporter.log("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("account.login.remembermecheckerror"));
				log.error("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("account.login.remembermecheckerror"));
				Assert.fail();
			}
		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : " + PropertyLoader.getInstance().getProperty("account.login.loginerror"));
			log.error("Failed cause : " + PropertyLoader.getInstance().getProperty("account.login.loginerror"));
			Assert.fail();
		}
	}

	// p//lpublic  WebElement accountTabsMouseHover() throws Throwable {
	// ///R// Reporter.log("Hovering on 'Account Tab' Link...");
	// S//tSystem.out.println("Hovering on 'Account Tab' Link... ");
	// A//iActions action = new Actions(driver);
	// e//melement =
	// driver.findElement(By.xpath("//*[@id='account-sign-in-out']"));
	// a//iaction.moveToElement(element).build().perform(); l//.log.info("The
	// 'Account Tab' Link... has been found"); ///R// Reporter.log("The on
	// Account Tab Link... is found "); r//ureturn element; }///}* The
	// RememberMe_Label element. */
	@FindBy(how = How.XPATH, using = RememberMe_Label_XPATH)
	@CacheLookup
	private static WebElement RememberMe_Label_Element;

	/**
	 * Gets the RememberMe_Label
	 */
	public static void  getRememberMe_Label_Element() {
		try {
			// if user is log in then logout that user
			// CommonMethodsFunctional.userLogout(driver);

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			// Click on Log In link
			Reporter.log(PropertyLoader.getInstance().getProperty("account.clickLogInLink"));

			 click_Login_MyAccount_CommonLink();
		     click_Popup_Login_button();

			if (!RememberMe_Label_Element.getText().equalsIgnoreCase("Remember me")) {
				// logErrorToReporter();
				Reporter.log("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("account.login.remembermelabelerror"));
				log.error("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("account.login.remembermelabelerror"));
				Assert.fail();
			}
		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : " + PropertyLoader.getInstance().getProperty("account.login.loginerror"));
			log.error("Failed cause : " + PropertyLoader.getInstance().getProperty("account.login.loginerror"));
			Assert.fail();
		}
	}

	@FindBy(how = How.XPATH, using = BackButton_Hyperlink_XPATH)
	@CacheLookup
	private static WebElement BackButton_Hyperlink_Element;

	/**
	 * Gets the backButton_Hyperlink
	 */
	public static void  getBackButton_Hyperlink_Element() {
		try {
			// if user is log in then logout that user
			// CommonMethodsFunctional.userLogout(driver);

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			// Click on Log In link
			Reporter.log(PropertyLoader.getInstance().getProperty("account.clickLogInLink"));
			// driver
			// .findElement(By
			// .xpath(".//*[@id='global']//a[@href='/account/promptLogin'][text()[contains(.,'Log
			// In')]]"))
			// .click();

			click_Login_MyAccount_CommonLink();

			click_Popup_Login_button();

			if (!BackButton_Hyperlink_Element.getText().equalsIgnoreCase("Back")) {
				// logErrorToReporter();
				Reporter.log("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("account.login.backbuttonHyperlinkerror"));
				log.error("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("account.login.backbuttonHyperlinkerror"));
				Assert.fail();
			}
		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause : " + PropertyLoader.getInstance().getProperty("account.login.loginerror"));
			log.error("Failed cause : " + PropertyLoader.getInstance().getProperty("account.login.loginerror"));
			Assert.fail();
		}
	}

	// public static void  verifyUserLoginLogoutFromHeader() throws Exception {
	// try {
	// // Start reading test data from excel file
	// String filePath =
	// PropertyLoader.getInstance().getProperty("InputDataFilePath");
	//
	// // String filePath =
	// // PropertyLoader.getInstance().getProperty("InputDataFilePath_OLD");
	//
	// filepath = projectPath + "\\" + filePath;
	// ReadExcelTestData testdata = new ReadExcelTestData(filepath, sheetname);
	// valuefromExcel = testdata.getDatafromXL2(filepath, sheetname);
	//
	// boolean exitvar = false;
	// File inputWorkbook = new File(filepath);
	// Workbook w = null;
	// w = Workbook.getWorkbook(inputWorkbook);
	// Sheet sheet = w.getSheet(sheetname);
	// int rowCount = sheet.getRows();
	//
	// for (int y = 1; y < rowCount; y++) {
	// Cell cell = sheet.getCell(0, y);
	// if (cell.getContents().equalsIgnoreCase("END")) {
	// exitvar = true;
	// break;
	// }
	// if (exitvar)
	// break;
	//
	// try {
	// /*
	// * Here user enter username and password and verifying
	// * breadcrumb and welcome text / error message
	// */
	//
	// Reporter.log("");
	// // if user is log in then logout that user
	// // CommonMethodsFunctional.userLogout(driver);
	//
	// // wait for page load
	// CommonMethods.waitForPageLoaded(driver);
	//
	// // // Click on log in link on home page
	// //
	// Reporter.log(PropertyLoader.getInstance().getProperty("account.clickLogInLink"));
	// //
	// // driver.findElement(By.xpath(
	// //
	// PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")))
	// // .click();
	//
	// ////////////////////////////////////////
	//
	// click_Login_MyAccount_CommonLink();
	//
	// // LoginGecWebPage objlogin = new LoginGecWebPage();
	// // objlogin.click_on_login_link();
	//
	// // lick_on_login_link();
	//
	// driver
	// .findElement(By.xpath(
	// PropertyLoader.getInstance().getProperty("account.Login.popup.login.button")))
	// .click();
	//
	// // wait for page load
	// CommonMethods.waitForPageLoaded(driver);
	//
	// String userName = valuefromExcel[0][y];
	// String passwrod = valuefromExcel[1][y];
	//
	// String strLoginMsgFlag = valuefromExcel[2][y];
	// System.out.println("Verifying... =============> " + strLoginMsgFlag);
	// Reporter.log("Verifying... =============> " + strLoginMsgFlag);
	//
	// switch (strLoginMsgFlag) {
	// case "val_user_val_pass":
	//
	// // driver.findElement(By.xpath(
	// //
	// PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")))
	// // .click();
	//
	// if (CommonMethods.isElementPresent(driver, By.xpath(
	// PropertyLoader.getInstance().getProperty("account.Login.popup.login.submit.button"))))
	// {
	// enterUserCredentialsAndSignIn(userName, passwrod);
	//
	// // // click on sign in button
	// //
	// Reporter.log(PropertyLoader.getInstance().getProperty("account.login.clicksigninbutton"));
	//
	// // driver.findElement(By.xpath(PropertyLoader.getInstance()
	// // .getProperty("account.Login.popup.login.submit.button"))).click();
	//
	// // wait for page load
	// CommonMethods.waitForPageLoaded(driver);
	//
	// driver.findElement(By.xpath(PropertyLoader.getInstance()
	// .getProperty("account.login.signin.myaccount.commonlink"))).click();
	//
	// // verify success / error message
	// Reporter.log(PropertyLoader.getInstance()
	// .getProperty("account.login.verifyloginsuccessmessage"));
	//
	// // verify welcome text on accounts home
	// textMessage = "Log in successfully With User >> " +
	// driver.findElement(By
	// .xpath(PropertyLoader.getInstance().getProperty("account.login.loggedin.userName")))
	// .getText();
	//
	// System.out.println(textMessage);
	// Reporter.log(textMessage);
	// } else {
	// // logErrorToReporter();
	// Reporter.log("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.validloginerror"));
	// log.error("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.validloginerror"));
	// Assert.fail();
	// }
	// break;
	//
	// case "val_user_no_pass":
	//
	// Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
	//
	// enterUserCredentialsAndSignIn(userName, passwrod);
	//
	// if (CommonMethods.isElementPresent(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_pass.error"))))
	// {
	//
	// textMessage = "Invalid test scenario - for Userid " + userName + " and
	// password " + passwrod
	// + " : >> "
	// + driver.findElement(By.xpath(
	// PropertyLoader.getInstance().getProperty("account.login.no_pass.error")))
	// .getText();
	// System.out.println(textMessage);
	// Reporter.log(textMessage);
	// } else {
	// textMessage = "Failed cause : Error message not displayed for valid
	// username and no password";
	// // logErrorToReporter();
	// Reporter.log("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// log.error("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// Assert.fail();
	// }
	// break;
	//
	// case "val_user_inval_pass":
	//
	// Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
	// enterUserCredentialsAndSignIn(userName, passwrod);
	//
	// if (CommonMethods.isElementPresent(driver, By.xpath(
	// PropertyLoader.getInstance().getProperty("account.login.invalidCredentials.error"))))
	// {
	//
	// textMessage = "Invalid test scenario - for Userid " + userName + " and
	// password " + passwrod
	// + " : >> " +
	// driver.findElement(By.xpath(PropertyLoader.getInstance()
	// .getProperty("account.login.invalidCredentials.error"))).getText();
	// System.out.println(textMessage);
	// Reporter.log(textMessage);
	// } else {
	// textMessage = "Failed cause : Error message not displayed for valid
	// username and no password";
	// // logErrorToReporter();
	// Reporter.log("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// log.error("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// Assert.fail();
	// }
	// break;
	//
	// case "inval_user_inval_pass":
	//
	// Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
	//
	// enterUserCredentialsAndSignIn(userName, passwrod);
	//
	// if (CommonMethods.isElementPresent(driver,
	// By.xpath(PropertyLoader.getInstance()
	// .getProperty("account.login.no_account_exist_associated.error")))) {
	//
	// textMessage = "Invalid test scenario - for Userid " + userName + " and
	// password " + passwrod
	// + " : >> "
	// + driver
	// .findElement(By.xpath(PropertyLoader.getInstance()
	// .getProperty("account.login.no_account_exist_associated.error")))
	// .getText();
	//
	// System.out.println(textMessage);
	// Reporter.log(textMessage);
	// } else {
	//
	// textMessage = "Failed cause : Error message not displayed for invalid
	// username and invalid password";
	// Reporter.log("Check Parag ==> " + textMessage);
	//
	// // logErrorToReporter();
	// Reporter.log("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// log.error("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// Assert.fail();
	// }
	//
	// break;
	// case "no_user_val_pass":
	//
	// Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
	//
	// enterUserCredentialsAndSignIn(userName, passwrod);
	//
	// if (CommonMethods.isElementPresent(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error"))))
	// {
	//
	// textMessage = "Invalid test scenario - for Userid " + userName + " and
	// password " + passwrod
	// + " : >> "
	// + driver.findElement(By.xpath(
	// PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
	// .getText();
	//
	// System.out.println(textMessage);
	// Reporter.log(textMessage);
	// } else {
	// textMessage = "Failed cause : Error message not displayed for valid
	// username and no password";
	//
	// // logErrorToReporter();
	// Reporter.log("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// log.error("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// Assert.fail();
	// }
	//
	// break;
	//
	// case "no_user_no_pass":
	//
	// Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
	//
	// enterUserCredentialsAndSignIn(userName, passwrod);
	//
	// if (CommonMethods.isElementPresent(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error"))))
	// {
	//
	// textMessage = "Invalid test scenario - for Userid " + userName + " and
	// password " + passwrod
	// + " : >> "
	// + driver.findElement(By.xpath(
	// PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
	// .getText();
	//
	// System.out.println(textMessage);
	// Reporter.log(textMessage);
	// } else {
	// textMessage = "Failed cause : Error message not displayed for valid
	// username and no password";
	//
	// // logErrorToReporter();
	// Reporter.log("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// log.error("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// Assert.fail();
	// }
	//
	// if (CommonMethods.isElementPresent(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_pass.error"))))
	// {
	//
	// textMessage = "Invalid test scenario - for Userid " + userName + " and
	// password " + passwrod
	// + " : >> "
	// + driver.findElement(By.xpath(
	// PropertyLoader.getInstance().getProperty("account.login.no_pass.error")))
	// .getText();
	//
	// System.out.println(textMessage);
	// Reporter.log(textMessage);
	// } else {
	// textMessage = "Failed cause : Error message not displayed for no username
	// and no password";
	//
	// // logErrorToReporter();
	// Reporter.log("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// log.error("Failed cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
	// Assert.fail();
	// }
	// break;
	// }
	// } catch (Exception e) {
	// // logErrorToReporter();
	// Reporter.log("Failed cause :"
	// +
	// PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
	// log.error("Failed cause :"
	// +
	// PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
	// Assert.fail();
	// }
	// }
	//
	// } catch (Exception e) {
	// // logErrorToReporter();
	// Reporter.log("Failed cause :" +
	// PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
	// log.error("Failed cause :" +
	// PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
	// Assert.fail();
	// }
	// }

	public  static void verifyUserLoginLogoutFromHeader(String sTestCaseName) throws Throwable {
		try {

			boolean flagContinueWithLoginPage = false;
			String FileName = PropertyLoader.getInstance().getProperty("FileName");

			/** The test case row. */
			int iTestCaseRow;
			// boolean exitvar = false;

			ExcelUtils.setExcelFile(FileName, "Multiple_UsersLogin");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantCreateAccounts.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			// String strTestcaseType = "";
			// String strTestCase = "";
			// String strCustomerType = "";

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			 click_Login_MyAccount_CommonLink();
			 click_Popup_Login_button();

			while (iTestCaseRow >= 1) {
				@SuppressWarnings("unused")
				String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_SearchKey);
				String emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_EmailID);
				String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Password);
				@SuppressWarnings("unused")
				String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Zip);
				String ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Error_Scenario);

				if (!ConstantMain.Is_CA_Locale) {
					itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_SearchKey_QA);
					emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_EmailID_QA);
					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Password_QA);
					zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Zip_QA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Error_Scenario);

				} else {
					itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_SearchKey_QA_CA);
					emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_EmailID_QA_CA);
					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Password_QA_CA);
					zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Zip_QA_CA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Error_Scenario);
				}

				// String firstName = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_FirstName);
				// String lastName = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_LastName);
				// String selectCustomerType =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_CustomerType);
				// String comapnyName = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_CompanyName);
				// String phoneNo = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_PhoneNumber);
				// String Extention = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_Extension);
				// String streetAddress1 =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_Street1);
				// String streetAddress2 =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_Street2);
				try {
					Reporter.log("");
					if (!flagContinueWithLoginPage) {

						Reporter.log("With 'Global Logo' Click");
						HomePage.click_GlobalLogo();
						// driver.findElement(By.xpath("//*[@class='companyLogo']")).click();
						// if user is log in then logout that user
						// CommonMethodsFunctional.userLogout(driver);
						// wait for page load
						CommonMethods.waitForPageLoaded(getInstance().getDriver());
						click_Login_MyAccount_CommonLink();
						click_Popup_Login_button();
					} else {
						Reporter.log("Without 'Global Logo' Click");
						// wait for page load
						// CommonMethods.waitForPageLoaded(getInstance().getDriver());
						// LoginGecWebpPage.click_Login_MyAccount_CommonLink();
						// LoginGecWebpPage.click_Popup_Login_button();

					}
					Thread.sleep(1000);

					// wait for page load
					CommonMethods.waitForPageLoaded(getInstance().getDriver());

					String userName = emailId;
					String passwrod = password;
					String strLoginMsgFlag = ErrorScenario;

					System.out.println("Verifying... =============> " + strLoginMsgFlag);
					Reporter.log("Verifying... =============> " + strLoginMsgFlag);

					switch (strLoginMsgFlag) {
					case "val_user_val_pass":

						// getInstance().getDriver().findElement(By.xpath(
						// PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")))
						// .click();

						if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("account.Login.popup.login.submit.button")))) {
							// enterUserCredentialsAndSignIn(userName,
							// passwrod);

							LoginGecWebPage.enter_LoginUserName(userName);

							getInstance().getDriver()
									.findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
									.clear();
							getInstance().getDriver()
									.findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
									.sendKeys(Keys.TAB);

							LoginGecWebPage.enter_LoginPassword(passwrod);

							LoginGecWebPage.click_LoginSubmitButton();

							// // click on sign in button
							// Reporter.log(PropertyLoader.getInstance().getProperty("account.login.clicksigninbutton"));

							// driver.findElement(By.xpath(PropertyLoader.getInstance()
							// .getProperty("account.Login.popup.login.submit.button"))).click();

							// wait for page load
							CommonMethods.waitForPageLoaded(getInstance().getDriver());

							CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
									.getInstance().getProperty("account.login.signin.myaccount.commonlink"), 30);
							getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
									.getProperty("account.login.signin.myaccount.commonlink"))).click();

							// verify success / error message
							Reporter.log(PropertyLoader.getInstance()
									.getProperty("account.login.verifyloginsuccessmessage"));
							CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
									+ PropertyLoader.getInstance().getProperty("account.login.loggedin.userName"), 30);
							// verify welcome text on accounts home
							textMessage = "Log in successfully  With User >> " + getInstance().getDriver().findElement(By
									.xpath(PropertyLoader.getInstance().getProperty("account.login.loggedin.userName")))
									.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							// logErrorToReporter();
							Reporter.log("Failed cause : "
									+ PropertyLoader.getInstance().getProperty("account.login.validloginerror"));
							log.error("Failed cause : "
									+ PropertyLoader.getInstance().getProperty("account.login.validloginerror"));
							Assert.fail();
						}
						break;

					case "val_user_no_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

						// enterUserCredentialsAndSignIn(userName, passwrod);

						LoginGecWebPage.enter_LoginUserName(userName);
						// enter_LoginPassword("");

						getInstance().getDriver()
								.findElement(By
										.xpath(PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
								.clear();

						getInstance().getDriver()
								.findElement(By
										.xpath(PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
								.sendKeys(Keys.TAB);

						LoginGecWebPage.click_LoginSubmitButton();

						boolean isInvalidLoginCredentialsError = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("account.login.invalidCredentials.error")));

						boolean isNoPasswordError = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_pass.error")));

						if (isInvalidLoginCredentialsError || isNoPasswordError) {
							if (isNoPasswordError) {
								textMessage = "Invalid test scenario - for Userid " + userName + " and password "
										+ passwrod + " : >> " + getInstance().getDriver().findElement(By.xpath(PropertyLoader
												.getInstance().getProperty("account.login.no_pass.error"))).getText();

							}
							if (isInvalidLoginCredentialsError) {
								textMessage = "Invalid test scenario - for Userid " + userName + " and password "
										+ passwrod + " : >> "
										+ getInstance().getDriver()
												.findElement(By.xpath(PropertyLoader.getInstance()
														.getProperty("account.login.invalidCredentials.error")))
												.getText();
							}

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for  valid username and no password";
							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}
						break;

					case "val_user_inval_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
						enterUserCredentialsAndSignIn(userName, passwrod);
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("account.login.invalidCredentials.error"),
								5);
						if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("account.login.invalidCredentials.error")))) {

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> " + getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
											.getProperty("account.login.invalidCredentials.error"))).getText();
							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for valid username and invalid password";
							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							log.error("Failed cause : "
									+ PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
							Assert.fail();
						}
						break;

					case "inval_user_inval_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
						enterUserCredentialsAndSignIn(userName, passwrod);

						// CommonMethods.isElementPresent(driver,
						// By.xpath(PropertyLoader.getInstance()
						// .getProperty("account.login.invalid_account_exist_associated.error")))
						// ||

						if (CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")))) {

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> "
									+ getInstance().getDriver().findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
											.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {

							textMessage = "Failed cause : Error message not displayed for  invalid username and invalid password";
							Reporter.log("Check ==> " + textMessage);

							// logErrorToReporter();
							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}

						break;
					case "no_user_val_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

						enterUserCredentialsAndSignIn(userName, passwrod);

						if (CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")))) {

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> "
									+ getInstance().getDriver().findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
											.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for  valid username and no password";

							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}

						break;

					case "no_user_no_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

						CommonMethods.handling_OfferActivation_Frame();

						enterUserCredentialsAndSignIn(userName, passwrod);

						// CommonMethods.isElementPresent(driver,
						// By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")));

						boolean isEmailRequiredErrorExist = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")));

						CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")));

						System.out.println("isEmailRequiredErrorExist=> " + isEmailRequiredErrorExist);

						if (isEmailRequiredErrorExist) {

							// *[@class='MuiFormGroup-root']
							// //*[@class='MuiFormHelperText-root
							// MuiFormHelperText-contained Mui-error
							// Mui-required']

							// *[@id="__next"]/section/section/main/div[2]/div/main/div[1]/div/span

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> "
									+ getInstance().getDriver().findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
											.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for  valid username and no password";

							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}

						if (CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_pass.error")))) {

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> "
									+ getInstance().getDriver().findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.no_pass.error")))
											.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for  no username and no password";

							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}
						break;
					}
				} catch (Exception e) {
					// logErrorToReporter();
					Reporter.log("Failed cause :"
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					log.error("Failed cause :"
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					Assert.fail();
				}
				iTestCaseRow--;
			}

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause :" + PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
			log.error("Failed cause :" + PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
			Assert.fail();
		}
	}

	public  static void verifyUserLoginLogoutFromHeader_N24(String sTestCaseName) throws Throwable {
		try {

			boolean flagContinueWithLoginPage = false;
			String FileName = PropertyLoader.getInstance().getProperty("FileName");

			/** The test case row. */
			int iTestCaseRow;
			// boolean exitvar = false;

			ExcelUtils.setExcelFile(FileName, "Multiple_UsersLogin_N24");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantCreateAccounts_N24.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			// String strTestcaseType = "";
			// String strTestCase = "";
			// String strCustomerType = "";

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			click_Login_MyAccount_CommonLink();
			click_Popup_Login_button();

			while (iTestCaseRow >= 1) {

				String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantCreateAccounts_N24.Col_EmailID_PROD_USA);
				String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantCreateAccounts_N24.Col_Password_PROD_USA);
				String ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantCreateAccounts_N24.Col_ErrorScenario_PROD_USA);

				if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
					strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_EmailID_UAT_USA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_Password_UAT_USA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_ErrorScenario_UAT_USA);
				} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
					strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_EmailID_UAT_CANADA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_Password_UAT_CANADA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_ErrorScenario_UAT_CANADA);
				} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
					strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_QA_USA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_Password_QA_USA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_ErrorScenario_QA_USA);
				} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
					strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_EmailID_QA_CANADA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_Password_QA_CANADA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_ErrorScenario_QA_CANADA);
				} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
					strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_EmailID_PROD_CANADA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_Password_PROD_CANADA);
					ErrorScenario = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantCreateAccounts_N24.Col_ErrorScenario_PROD_CANADA);
				}

				// String firstName = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_FirstName);
				// String lastName = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_LastName);
				// String selectCustomerType =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_CustomerType);
				// String comapnyName = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_CompanyName);
				// String phoneNo = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_PhoneNumber);
				// String Extention = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_Extension);
				// String streetAddress1 =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_Street1);
				// String streetAddress2 =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantCreateAccounts.Col_Street2);
				try {
					Reporter.log("");
					if (!flagContinueWithLoginPage) {

						Reporter.log("With 'Global Logo' Click");
						HomePage.click_GlobalLogo();
						// driver.findElement(By.xpath("//*[@class='companyLogo']")).click();
						// if user is log in then logout that user
						// CommonMethodsFunctional.userLogout(driver);
						// wait for page load
						CommonMethods.waitForPageLoaded(getInstance().getDriver());
						click_Login_MyAccount_CommonLink();
						click_Popup_Login_button();
					} else {
						Reporter.log("Without 'Global Logo' Click");
						// wait for page load
						// CommonMethods.waitForPageLoaded(getInstance().getDriver());
						// LoginGecWebpPage.click_Login_MyAccount_CommonLink();
						// LoginGecWebpPage.click_Popup_Login_button();

					}
					Thread.sleep(1000);

					// wait for page load
					CommonMethods.waitForPageLoaded(getInstance().getDriver());

					String userName = strEmailId;
					String passwrod = strPassword;
					String strLoginMsgFlag = ErrorScenario;

					System.out.println("Verifying... =============> " + strLoginMsgFlag);
					Reporter.log("Verifying... =============> " + strLoginMsgFlag);

					switch (strLoginMsgFlag) {
					case "val_user_val_pass":

						// getInstance().getDriver().findElement(By.xpath(
						// PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")))
						// .click();

						if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("account.Login.popup.login.submit.button")))) {
							// enterUserCredentialsAndSignIn(userName,
							// passwrod);

							LoginGecWebPage.enter_LoginUserName(userName);

							getInstance().getDriver()
									.findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
									.clear();
							getInstance().getDriver()
									.findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
									.sendKeys(Keys.TAB);

							LoginGecWebPage.enter_LoginPassword(passwrod);

							LoginGecWebPage.click_LoginSubmitButton();

							// // click on sign in button
							// Reporter.log(PropertyLoader.getInstance().getProperty("account.login.clicksigninbutton"));

							// driver.findElement(By.xpath(PropertyLoader.getInstance()
							// .getProperty("account.Login.popup.login.submit.button"))).click();

							// wait for page load
							CommonMethods.waitForPageLoaded(getInstance().getDriver());

							CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
									.getInstance().getProperty("account.login.signin.myaccount.commonlink"), 30);
							getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
									.getProperty("account.login.signin.myaccount.commonlink"))).click();

							// verify success / error message
							Reporter.log(PropertyLoader.getInstance()
									.getProperty("account.login.verifyloginsuccessmessage"));
							CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
									+ PropertyLoader.getInstance().getProperty("account.login.loggedin.userName"), 30);
							// verify welcome text on accounts home
							textMessage = "Log in successfully  With User >> " + getInstance().getDriver().findElement(By
									.xpath(PropertyLoader.getInstance().getProperty("account.login.loggedin.userName")))
									.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							// logErrorToReporter();
							Reporter.log("Failed cause : "
									+ PropertyLoader.getInstance().getProperty("account.login.validloginerror"));
							log.error("Failed cause : "
									+ PropertyLoader.getInstance().getProperty("account.login.validloginerror"));
							Assert.fail();
						}
						break;

					case "val_user_no_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

						// enterUserCredentialsAndSignIn(userName, passwrod);

						LoginGecWebPage.enter_LoginUserName(userName);
						// enter_LoginPassword("");

						getInstance().getDriver()
								.findElement(By
										.xpath(PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
								.clear();

						getInstance().getDriver()
								.findElement(By
										.xpath(PropertyLoader.getInstance().getProperty("account.login.loginpassword")))
								.sendKeys(Keys.TAB);

						LoginGecWebPage.click_LoginSubmitButton();

						boolean isInvalidLoginCredentialsError = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("account.login.invalidCredentials.error")));

						boolean isNoPasswordError = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_pass.error")));

						if (isInvalidLoginCredentialsError || isNoPasswordError) {
							if (isNoPasswordError) {
								textMessage = "Invalid test scenario - for Userid " + userName + " and password "
										+ passwrod + " : >> " + getInstance().getDriver().findElement(By.xpath(PropertyLoader
												.getInstance().getProperty("account.login.no_pass.error"))).getText();

							}
							if (isInvalidLoginCredentialsError) {
								textMessage = "Invalid test scenario - for Userid " + userName + " and password "
										+ passwrod + " : >> "
										+ getInstance().getDriver()
												.findElement(By.xpath(PropertyLoader.getInstance()
														.getProperty("account.login.invalidCredentials.error")))
												.getText();
							}

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for  valid username and no password";
							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}
						break;

					case "val_user_inval_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
						enterUserCredentialsAndSignIn(userName, passwrod);
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("account.login.invalidCredentials.error"),
								5);
						if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("account.login.invalidCredentials.error")))) {

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> " + getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
											.getProperty("account.login.invalidCredentials.error"))).getText();
							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for valid username and invalid password";
							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							log.error("Failed cause : "
									+ PropertyLoader.getInstance().getProperty("account.login.invalidloginerror"));
							Assert.fail();
						}
						break;

					case "inval_user_inval_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
						enterUserCredentialsAndSignIn(userName, passwrod);

						// CommonMethods.isElementPresent(driver,
						// By.xpath(PropertyLoader.getInstance()
						// .getProperty("account.login.invalid_account_exist_associated.error")))
						// ||

						if (CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")))) {

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> "
									+ getInstance().getDriver().findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
											.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {

							textMessage = "Failed cause : Error message not displayed for  invalid username and invalid password";
							Reporter.log("Check ==> " + textMessage);

							// logErrorToReporter();
							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}

						break;
					case "no_user_val_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

						enterUserCredentialsAndSignIn(userName, passwrod);

						if (CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")))) {

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> "
									+ getInstance().getDriver().findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
											.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for  valid username and no password";

							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}

						break;

					case "no_user_no_pass":

						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

						CommonMethods.handling_OfferActivation_Frame();

						enterUserCredentialsAndSignIn(userName, passwrod);

						// CommonMethods.isElementPresent(getInstance().getDriver(),
						// By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")));

						boolean isEmailRequiredErrorExist = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")));

						CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_user.error")));

						System.out.println("isEmailRequiredErrorExist=> " + isEmailRequiredErrorExist);

						if (isEmailRequiredErrorExist) {

							// *[@class='MuiFormGroup-root']
							// //*[@class='MuiFormHelperText-root
							// MuiFormHelperText-contained Mui-error
							// Mui-required']

							// *[@id="__next"]/section/section/main/div[2]/div/main/div[1]/div/span

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> "
									+ getInstance().getDriver().findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.no_user.error")))
											.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for  valid username and no password";

							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}

						if (CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("account.login.no_pass.error")))) {

							textMessage = "Invalid test scenario - for Userid " + userName + " and password " + passwrod
									+ " : >> "
									+ getInstance().getDriver().findElement(By.xpath(
											PropertyLoader.getInstance().getProperty("account.login.no_pass.error")))
											.getText();

							System.out.println(textMessage);
							Reporter.log(textMessage);
						} else {
							textMessage = "Failed cause : Error message not displayed for  no username and no password";

							// logErrorToReporter();

							System.out.println(textMessage);
							Reporter.log(textMessage);

							Assert.fail();
						}
						break;
					}
				} catch (Exception e) {
					// logErrorToReporter();
					Reporter.log("Failed cause :"
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					log.error("Failed cause :"
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					Assert.fail();
				}
				iTestCaseRow--;
			}

		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause :" + PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
			log.error("Failed cause :" + PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
			Assert.fail();
		}
	}

	public String getUserType() throws Exception {
		/*
		 * xpath //script[text()[contains(.,'dataLayer =')]]
		 * 
		 * returning text dataLayer = [{ 'serverID' : '90', 'siteVersion' :
		 * '2.0.101', 'serverSearch' : 'gsa-groupby', 'pageType' : 'other',
		 * 'pageMarkupType' : 'standard', 'visitorLoginState' : 'true',
		 * 'visitorAccountID' : '3125646', 'visitorTypeDetail' : 'Consumer',
		 * 'visitorType' : 'consumer', 'visitorID' : '3125646', 'cartTotal' :
		 * 69.40, 'cartNumProducts' : 2, 'cartProducts' : [{'id' : '30019643',
		 * 'name' : 'SHIPPING CONTAINER - 3 X 5 LABEL HOLDER, Price of 25/PKG',
		 * 'sku' : '334189', 'categoryID' : '1B1I', 'category' :
		 * 'Containers-Shipping', 'price' : 16.00, 'quantity' : 1 },{'id' :
		 * '30155615', 'name' : 'Distribution Container With Hinged Lid
		 * 19-5/8x11-7/8x7 Blue - Pkg Qty 6', 'sku' : '442218BL', 'categoryID' :
		 * '1B1I', 'category' : 'Containers-Shipping', 'price' : 53.40,
		 * 'quantity' : 1 }] }];
		 * 
		 * write method for trimming 1. create list with = and pick second
		 * string - remove dataLayer from text 2. trimmed spaces 3. remove
		 * initial and ended [{ and }] 4. trimmed spaces 5. create a list of all
		 * pair by , 6. remove ' from all lists 7. pick a value from list having
		 * text contains 'visitorType' 8. create a list with : 9. pick second
		 * sting >> userType
		 */
		String userType = null;
		try {
			if (CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath("script[text()[contains(.,'dataLayer =')]]"))) {

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return userType;
	}

	// used for valid users login and returning userType
	// public String userLoginAsPerTestData(String filepath, String sheetname,
	// int rowNum) throws Exception
	public String userLoginAsPerTestData(String[][] valuefromExcel, int rowNum) throws Exception {
		String userType = null;
		try {
			// if user is log in then logout that user
			// CommonMethodsFunctional.userLogout(driver);

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			// Click on log in link on home page
			Reporter.log(PropertyLoader.getInstance().getProperty("account.clickLogInLink"));
			getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance().getProperty("account.login.xpath")))
					.click();

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			// Enter user mail or id
			Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterusername") + " : "
					+ valuefromExcel[0][rowNum]);
			getInstance().getDriver().findElement(By.id("memberUsername")).clear();
			getInstance().getDriver().findElement(By.id("memberUsername")).sendKeys(valuefromExcel[0][rowNum]);
			// Enter user password
			Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterpassword") + " : "
					+ valuefromExcel[1][rowNum]);
			getInstance().getDriver().findElement(By.id("memberPassword")).clear();
			getInstance().getDriver().findElement(By.id("memberPassword")).sendKeys(valuefromExcel[1][rowNum]);

			// click on sign in button
			Reporter.log(PropertyLoader.getInstance().getProperty("account.login.clicksigninbutton"));
			getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']//input[contains(@class, 'signin')]")).click();

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			try {
				// verify success / error message
				Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));
				if (valuefromExcel[3][rowNum].equalsIgnoreCase("valid")) {

					if (CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(".//*[@id='global']//a[@href='/account/logout']"))) {
						// Get userType from excel or below steps pending
						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.getexcelusertype"));
						userType = valuefromExcel[2][rowNum];

						// verify welcome text on accounts home
						textMessage = "Log in successfully >> "
								+ getInstance().getDriver().findElement(By.className("hdr")).getText();
						// System.out.println("Valid scenario - for Userid
						// "+valuefromExcel[0][y]+" and password
						// "+valuefromExcel[1][y]+" : "+welcomMessage);

						// verify bread crumbs on accounts home
						Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyaccountbreadcrumb"));
						WebElement elementBreadcrumbs = getInstance().getDriver().findElement(By.className("breadcrumbs"));

						if (CommonMethodsFunctional.isBreadcrumbsMatched(getInstance().getDriver(), "Account - Welcome"))
							Reporter.log("Bread crumbs is : " + elementBreadcrumbs.getText());
						else
							textMessage = "Failed cause : on welcome page breadcrumb not found";

						// user redirect to home
						// getInstance().getDriver().findElement(By.id("logo")).click();
					} else {
						// logErrorToReporter();
						Reporter.log("Failed cause : "
								+ PropertyLoader.getInstance().getProperty("account.login.validloginerror"));
						log.error("Failed cause : "
								+ PropertyLoader.getInstance().getProperty("account.login.validloginerror"));
						Assert.fail();
					}

				} else if (valuefromExcel[3][rowNum].equalsIgnoreCase("invalid")) {
					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.verifyinvalidlogin"));

					if (CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(".//*[@id='midsec']//div[@class='error']")))
						textMessage = "Invalid test scenario - for Userid " + valuefromExcel[0][rowNum]
								+ " and password " + valuefromExcel[1][rowNum] + " : >> " + getInstance().getDriver()
										.findElement(By.xpath(".//*[@id='midsec']//div[@class='error']")).getText();
					else
						textMessage = "Failed cause : Error message not displayed for invalid username and password";
				}

				// Assert.assertTrue(!textMessage.contains("fail"),
				// textMessage);

			} catch (Exception e) {
				// logErrorToReporter();
				Reporter.log(
						"Failed cause :" + PropertyLoader.getInstance().getProperty("account.login.loginpageerror"));
				log.error("Failed cause :" + PropertyLoader.getInstance().getProperty("account.login.loginpageerror"));
				Assert.fail();
			}
			// } commented if
		} catch (Exception e) {
			// logErrorToReporter();
			Reporter.log("Failed cause :" + PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
			log.error("Failed cause :" + PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
			Assert.fail();
		}
		return userType;
	}

	public static  void click_Login_MyAccount_CommonLink() throws ParseException, InterruptedException {
		// Click on log in link on home page
		// @Given("^I have clicked the Login link")
		//System.out.println("getInstance().getDriver() chk2--------->"+getInstance().getDriver());
		try {
		WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(10));
		//System.out.println("getInstance().getDriver() chk3--------->"+getInstance().getDriver());
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class='flexWrapper']/i")));
		} catch (Exception e) {
			System.out.println("Login my account commonlink not present");
		}
		//System.out.println("getInstance().getDriver() chk4--------->"+getInstance().getDriver());
		LoginGecWebPage.click_LoginMyAccountCommonButton();
		Thread.sleep(1000);

	}
	// if (CommonMethods.waitTillElementIsVisible(driver,
	// "xpath==//*[@class='userNameDisplay']//*[@class='label']", 2)) {
	//
	// driver.navigate().refresh();
	// }

	public  static void Move_Login_MyAccount_CommonLink() {

		Actions action = new Actions(getInstance().getDriver());
		// Click on log in link on home page
		// @Given("^I have clicked the Login link")

		// click_LoginMyAccountCommonButton();

		// PropertyLoader.getInstance().getProp
		// erty("account.login.signin.myaccount.commonlink")

		action.moveToElement(getInstance().getDriver().findElement(
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink"))))
				.build().perform();

	}

	// // Click on log in link on home page
	// @Given("^I have clicked the Login link")
	public static  void click_Popup_Login_button() throws InterruptedException {
		LoginGecWebPage.click_PopupLoginButton();
		Thread.sleep(1000);
		// String url = getInstance().getDriver().getCurrentUrl();
		// driver.navigate().refresh();
		// driver.get(url);
	}

	public static  void click_Popup_CreateAccount_Button() {

		LoginGecWebPage.click_PopupCreateAccountButton();
	}

	public static  void enterUserCredentialsAndSignIn(String Uname, String Pass)
			throws ParseException, InterruptedException {

		// CommonMethods.handleFeedBackSurveyPopup_New();

		System.out.println("Processing 'Log In'");
		Reporter.log("Processing 'Log In'");

		LoginGecWebPage.enter_LoginUserName(Uname);
		LoginGecWebPage.enter_LoginPassword(Pass);

		LoginGecWebPage.click_LoginSubmitButton();
		// wait for page load
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Thread.sleep(5000);
		Reporter.log("Executed 'Log In' with Username => " + Uname + "/ Passwrod  => ***********");
		//
		// ConstantMain.IS_BUSINESSUSER = CommonMethods.isBusinessUser();
		// Reporter.log("IS BUSINESSUSER => " +
		// String.valueOf(ConstantMain.IS_BUSINESSUSER).toUpperCase());

		// CommonMethods.handleFeedBackSurveyPopup_New();
	}

	public static  void completeSignIn(String Uname, String Pass) throws Throwable {
		// CommonMethods.handleFeedBackSurveyPopup_New();
		CommonMethods.handling_OfferActivation_Frame_lowTimeNew();
		Reporter.log("Complete Sign In to Site...");
		click_Login_MyAccount_CommonLink();

		click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		enterUserCredentialsAndSignIn(Uname, Pass);

		// Reporter.log("Executed 'Log In' with Username => " + Uname + "/
		// Passwrod => " + Pass);
	}

	public static  boolean isuserLoggedIn() throws Throwable {
		boolean loggedInFlag = false;
		try {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));

			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			// if (ConstantMain.Is_CA_Locale) {
			// CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
			// }
			if (LoginGecWebPage.get_SignoutButton().getText().toString().equalsIgnoreCase("Sign Out")) {
				System.out.println("User LoggedIn");
				Reporter.log("User LoggedIn");
				loggedInFlag = true;
			} else {
				System.out.println("User is not LoggedIn");
				Reporter.log("User is not LoggedIn");
				loggedInFlag = false;
			}

			return loggedInFlag;
		} catch (NoSuchElementException e) {
			return loggedInFlag;
		}
	}
	// @Override
	// protected ArrayList<String> getPropertyFilesList() {
	// ArrayList<String> propertyFilesList = new ArrayList<String>();
	// // Here you can add property files as per your requirement.
	// propertyFilesList.add("account.properties");
	// propertyFilesList.add("products.properties");
	// propertyFilesList.add("cart.properties");
	// propertyFilesList.add("home.properties");
	//
	// return propertyFilesList;
	// }
}
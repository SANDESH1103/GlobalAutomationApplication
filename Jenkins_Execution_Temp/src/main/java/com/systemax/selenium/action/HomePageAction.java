package com.systemax.selenium.action;

import java.awt.Font;
import java.text.ParseException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantHomePage;
import com.systemax.selenium.constants.ConstantHomePage_N24;

import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantNewsletterSubscription;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.ForgetYourPasswordPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.PLPProductListingPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class HomePageAction extends BaseClass {

	ITestResult result;
	// ** The logger. */
	// private static final Logger log =
	// LogManager.getLogger(HomePageAction.class.getName());
	// private final CommonMethodsFunctional CommonMethodsFunctional = new
	// CommonMethodsFunctional(getInstance().getDriver());

	/** The methodeName. */
	// private static String methodeName = "";

	// Font myFont = new Font("Courier", Font.BOLD | Font.ITALIC ,20);
	Font myFont = new Font("Courier", Font.BOLD, 20);

	/** The List tab on homePage. */
	// private final String Home_ListTab_Xpath = "//a[text()='Lists']/div";

	/** The List tab Location. */
	/*
	 * Commenting below code because, the existing code is being modified to
	 * take the element locators from the properties file.
	 * 
	 * @FindBy(xpath = Home_ListTab_Xpath)
	 * 
	 * @CacheLookup private WebElement Home_ListTab;
	 */

	/*
	 * Commenting below code because, the findby annotation doesnt support the
	 * values being called from properties file private final String
	 * Home_ListTab_Xpath =
	 * PropertyLoader.getInstance().getProperty("home.ListTabXpath");
	 * 
	 * @FindBy(xpath = Home_ListTab_Xpath)
	 * 
	 * @CacheLookup private WebElement Home_ListTab;
	 */
	public boolean listMenuZeroCountAndLogin(WebDriver driver) {
		try {
			Reporter.log("* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.EnterSiteUrl"));
			System.out.println("* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.EnterSiteUrl"));
			Reporter.log("* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.Logout"));
			System.out.println("* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.Logout"));
			// CommonMethodsFunctional.userLogout(getInstance().getDriver());
			Reporter.log(
					"* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.ListMenuDefaultCountCheck"));
			WebElement listsMenu = getInstance().getDriver()
					.findElement(By.xpath(PropertyLoader.getInstance().getProperty("Home_ListTab_Xpath")));

			if (listsMenu.getText().contains("(0)")) {
				Reporter.log("List Menu displays count as zero in bracket before logging into the application");
				Reporter.log("* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.ListMenuClick"));
				listsMenu.click();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				// Login to the application
				Reporter.log("* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.Login"));
				// CommonMethodsFunctional.userLogInInputData(getInstance().getDriver());

				// checking the presence of logout button after logging into the
				// application
				Reporter.log("* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.Logout2"));
				checkLogoutLinkPresence(getInstance().getDriver());

				// Clicking on lists tab after logging into application
				return true;
			} else {
				Reporter.log(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.ListMenuCountError"));
				// logErrorToReporter();
				Reporter.log("Failure Cause :"
						+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.ListMenuCountError"));
				Assert.fail();
			}
			return false;
		} catch (Exception e) {
			Reporter.log(
					"Failed In: ***METHODNAME :- listMenuZeroCountAndLogin()   ***CLASSNAME :- HomeListTabPage.java.");
			// logErrorToReporter();
			Reporter.log(
					"Failure Cause :" + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.ListMenuError"));
			Assert.fail();
		}
		return false;
	}

	public void checkLogoutLinkPresence(WebDriver driver) {
		try {
			if (CommonMethods.isElementPresent(getInstance().getDriver(),
					By.linkText(PropertyLoader.getInstance().getProperty("LogOut_LinkText")))) {
				Reporter.log("The logout link is present");
			} else {
				Reporter.log(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
				// logErrorToReporter();
				Reporter.log("Failure cause:- "
						+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
				Assert.fail();
			}
		} catch (Exception e) {
			Reporter.log(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			// logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			Assert.fail();

		}
	}

	public void myShoppingListPopUpLinksVerification(WebDriver driver) {
		// String ExpectedLinksOnPage[] = { "Create New List" };
		try {
			Reporter.log(PropertyLoader.getInstance()
					.getProperty("Home.HomeListTabPage.myShoppingListPopUpLinksVerificationPrecondition"));
			Reporter.log("* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.Logout2"));
			checkLogoutLinkPresence(getInstance().getDriver());

			// Need to click on Lists link
			Reporter.log(
					"* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListLink.click"));
			getInstance().getDriver().findElement(By.xpath(
					PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListPopUpLinkMenu")))
					.click();

			// Wait for popup to be load with inner div
			new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30))
					.until(ExpectedConditions.visibilityOfElementLocated((By.xpath(PropertyLoader.getInstance()
							.getProperty("Home.HomeListTabPage.myShoppingListPopUpDiv_xpath")))));

			Reporter.log("* "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListPopUpLinksClose"));
			getInstance().getDriver()
					.findElement(By.xpath(
							PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListPopUp_class")))
					.click();

		} catch (Exception e) {
			Reporter.log(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			// logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			Assert.fail();
		}
	}

	public static void clearanceWidgetsCheckLeftRightNavigation(String strLeftRightNavigationGridXpath,
			String strLeftRightNavigationTileXpath, String strRightArrowXpath, String strLeftArrowXpath,
			String strPageName) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		int navigationGridItemCount = 0;
		boolean isLeftArrowVisible = false;
		boolean isRightArrowVisible = false;
		boolean isclearanceWIdgetPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.ClearanceWidgetsTitle"), 1);
		Assert.assertTrue(isclearanceWIdgetPresent, "Clearance widget Present");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.ClearanceWidgetsTitle")));

		List<WebElement> navigationGridItemList = getInstance().getDriver()
				.findElements(By.xpath(strLeftRightNavigationGridXpath + strLeftRightNavigationTileXpath));
		navigationGridItemCount = navigationGridItemList.size();

		System.out.print("NavigationGrid Item Count => " + navigationGridItemCount);
		Reporter.log(" NavigationGrid Item Count=> " + navigationGridItemCount);

		if (navigationGridItemCount >= 3) {
			isRightArrowVisible = true;

			while (isRightArrowVisible) {
				Reporter.log("While Forward arrow navigation Right arrow available for click");
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strLeftRightNavigationGridXpath + strRightArrowXpath));
				if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(strRightArrowXpath))) {
					CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
							By.xpath(strLeftRightNavigationGridXpath + strRightArrowXpath), "RightArrow");

				} else {
					Reporter.log("Invalid Arrow");
				}
				// CommonMethods.rightArrow(strLeftRightNavigationGridXpath,
				// strRightArrowXpath).click();

				boolean isRightArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath(strLeftRightNavigationGridXpath + strRightArrowXpath));

				if (isRightArrowExist == false) {
					isRightArrowVisible = false;
					isLeftArrowVisible = true;
				}
			}
		}
		while (isLeftArrowVisible) {
			Reporter.log("While Reverse arrow navigation Left arrow available for click");
			// CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
			// elementLocation, "leftArrow");

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strLeftRightNavigationGridXpath + strLeftArrowXpath));
			if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(strLeftArrowXpath))) {
				CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(strLeftRightNavigationGridXpath + strLeftArrowXpath), "LeftArrow");

			} else {
				Reporter.log("Invalid Arrow");
			}

			// CommonMethods.leftArrow(strLeftRightNavigationGridXpath,
			// strLeftArrowXpath).click();
			boolean isLeftArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath(strLeftRightNavigationGridXpath + strLeftArrowXpath));

			if (isLeftArrowExist == false) {
				isLeftArrowVisible = false;
			}

		}

		HomePage.click_ClearanceWidgetViewAll();
		Thread.sleep(2000);
		String inventoryClearancePageTitle = PropertyLoader.getInstance().getProperty("InventoryClearancePageTitle");
		boolean isInventoryClerancePagePresent = inventoryClearancePageTitle
				.equals(getInstance().getDriver().getTitle());

		subTCList.add("'Inventory clearance page' present Status=> " + String.valueOf(isInventoryClerancePagePresent));
		subTCList.add(
				"Clerance widget 'view all' link works Status=> " + String.valueOf(isInventoryClerancePagePresent));
		objSA.assertTrue(isInventoryClerancePagePresent, "Clerance widget 'view all' link works");
		objSA.assertTrue(isInventoryClerancePagePresent, "'Inventory clearance page' present");
		CommonMethods.subTestCaseStatusPrint(subTCList);

		objSA.assertAll();

	}

	public static void verifyStaticNewsLetter(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String staticNewsLetterSectionXpath = "";
		String strInvalidMailIdmsg = "";

		try {

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password);
			String emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantNewsletterSubscription.Col_EmailID_Extention);
			staticNewsLetterSectionXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.StaticNewsletterSubscriptionGrid");
			strInvalidMailIdmsg = PropertyLoader.getInstance()
					.getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox.Invalidmailmsg");

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password_QA);
				emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantNewsletterSubscription.Col_EmailID_Extention_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password_QA_CA);
				emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantNewsletterSubscription.Col_EmailID_Extention_QA_CA);
				// staticNewsLetterSectionXpath = PropertyLoader.getInstance()
				// .getProperty("homePage.StaticNewsletterSubscriptionGridCA");
				// strInvalidMailIdmsg = PropertyLoader.getInstance()
				// .getProperty("homePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox.InvalidmailmsgCA");
			}

			//
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			boolean isStaticNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + staticNewsLetterSectionXpath, 20);

			subTCList.add("'Static newsletter subscription section' present at footer Status=> "
					+ isStaticNewsletterGridPresent);
			objSA.assertTrue(isStaticNewsletterGridPresent,
					"'Static newsletter subscription section' present at footer");

			String defaultEmailId = HomePage.get_StaticNewsLetterEnterMailIdTextBox().getAttribute("value");

			boolean isDefaultMailidPresent = defaultEmailId.equalsIgnoreCase(userName);
			subTCList.add("User default email id present at 'static newsletter' email id text box Status=> "
					+ isDefaultMailidPresent);
			objSA.assertTrue(isDefaultMailidPresent,
					"User default email id present at 'static newsletter' email id text box");

			// ***temp function for window handle
			// if (ConstantMain.Is_CA_Locale) {
			// CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
			// }
			HomePage.enter_StaticnewsletterEmailid(
					PropertyLoader.getInstance().getProperty("HomePage.EnterMailidTextBox.InvalidMailId"));
			HomePage.click_StaticNewsletterSubscribe();

			boolean isInvalidmailerrorMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strInvalidMailIdmsg, 10);
			subTCList.add("'Static newsletter' subscription invalid mail id validation message present Status=> "
					+ isInvalidmailerrorMsgPresent);
			objSA.assertTrue(isInvalidmailerrorMsgPresent,
					"'Static newsletter' subscription invalid mail id validation message present");

			String invalidEmailidMsg = HomePage.get_StaticNewsletterInvalidEmailidMessage().getText();

			Reporter.log("'Static Newsletter subscription' Invalid email id message on web=> " + invalidEmailidMsg);

			String strRandom = CommonMethods.getMixedRandomString(4);
			/////

			emailExtention = "Test" + strRandom + emailExtention;

			HomePage.enter_StaticnewsletterEmailid(emailExtention);
			HomePage.click_StaticNewsletterSubscribe();
			boolean isSubscriptionSucessmsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Subscriptionsuccesmsg"), 20);

			subTCList.add("'Static newsletter' subscription subscribe button works Status=> "
					+ isSubscriptionSucessmsgPresent);

			objSA.assertTrue(isSubscriptionSucessmsgPresent, "'Static newsletter' subcription subscribe button works");
			subTCList.add("'Home page' footer=> subscription success message present Status=> "
					+ isSubscriptionSucessmsgPresent);
			objSA.assertTrue(isSubscriptionSucessmsgPresent,
					"'Home page' footer=> subscription success message present");
			Reporter.log("'Home page' footer=> subscription success message at web=> "
					+ HomePage.get_SubscriptionSucessMessage().getText());

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			// Reporter.log("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyStickyNewsLetter(int iTestCaseRow) throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password);
			String emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantNewsletterSubscription.Col_EmailID_Extention);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password_QA);
				emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantNewsletterSubscription.Col_EmailID_Extention_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password_QA_CA);
				emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantNewsletterSubscription.Col_EmailID_Extention_QA_CA);
			}

			//
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox")));

			boolean isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"),
					2);

			subTCList.add("'Sticky newsletter' subscription section present at footer Status=> "
					+ isStickyNewsletterGridPresent);
			objSA.assertTrue(isStickyNewsletterGridPresent,
					"'Sticky newsletter' subscription section present at footer");

			HomePage.click_StickyNewsletterSubscribe();
			Thread.sleep(5000);

			boolean isStickyNewsletterEmailIdPopupPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subscribe.EmailIdPopup"),
							2);
			subTCList.add("'Sticky newsletter' subcription subscribe button works Status=> "
					+ isStickyNewsletterEmailIdPopupPresent);

			objSA.assertTrue(isStickyNewsletterEmailIdPopupPresent,
					"'Sticky newsletter' subcription subscribe button works");

			subTCList.add("'Sticky newsletter' subscription email id popup present Status=> "
					+ isStickyNewsletterEmailIdPopupPresent);
			objSA.assertTrue(isStickyNewsletterEmailIdPopupPresent,
					"'Sticky newsletter' subscription email id popup present");

			String defaultEmailId = HomePage.get_StickynewsletterEntermailidTextBox().getAttribute("value");
			boolean isDefaultMailidPresent = defaultEmailId.equals(userName);
			subTCList.add("User default email id present at 'sticky newsletter' email id text box Status=> "
					+ isDefaultMailidPresent);
			objSA.assertTrue(isDefaultMailidPresent,
					"User default email id present at 'sticky newsletter' email id text box");
			HomePage.enter_StickynewsletterEmailid(
					PropertyLoader.getInstance().getProperty("HomePage.EnterMailidTextBox.InvalidMailId"));
			HomePage.click_StickyNewsletterEmailidpopupSubscribe();

			boolean isInvalidmailerrorMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"HomePage.StickyNewsletterSubscriptionGrid.SubscribeEnterMailidTextBox.Invalidmailmsg"),
					1);
			subTCList.add("'Sticky newsletter' subscription invalid mail id validation message present Status=> "
					+ isInvalidmailerrorMsgPresent);
			objSA.assertTrue(isInvalidmailerrorMsgPresent,
					"'Sticky newsletter' subscription invalid mail id validation message present");
			String invalidEmailidMsg = HomePage.get_StickyNewsletterInvalidEmailidMessage().getText();

			Reporter.log("'Sticky Newsletter subscription' Invalid email id message on web=> " + invalidEmailidMsg);
			String strRandom = CommonMethods.getMixedRandomString(4);

			emailExtention = "Test" + strRandom + emailExtention;

			HomePage.enter_StickynewsletterEmailid(emailExtention);
			HomePage.click_StickyNewsletterEmailidpopupSubscribe();

			boolean isSubscriptionSucessmsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Subscriptionsuccesmsg"), 1);

			subTCList.add(
					"'Sticky newletter' subscription Emailid popup => subscription success message present Status=> "
							+ isSubscriptionSucessmsgPresent);
			objSA.assertTrue(isSubscriptionSucessmsgPresent,
					"'Sticky newletter' subscription Emailid popup => subscription success message present");
			Reporter.log("'Sticky newletter' subscription Emailid popup=> subscription success message at web=> "
					+ HomePage.get_SubscriptionSucessMessage().getText());

			Thread.sleep(4000);
			isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"),
					1);

			subTCList.add("'Sticky newsletter' subscription section not present at footer Status=> "
					+ !isStickyNewsletterGridPresent);
			objSA.assertTrue(!isStickyNewsletterGridPresent,
					"'Sticky newsletter' subscription section not present at footer");

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyWithoutLoginStaticNewsLetter(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();
		String staticNewsLetterSectionXpath = "";
		SoftAssert objSA = new SoftAssert();
		try {
			String emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantNewsletterSubscription.Col_EmailID_Extention);

			staticNewsLetterSectionXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.StaticNewsletterSubscriptionGrid");
			if (!ConstantMain.Is_CA_Locale) {

				emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantNewsletterSubscription.Col_EmailID_Extention_QA);

			} else {
				// staticNewsLetterSectionXpath = PropertyLoader.getInstance()
				// .getProperty("homePage.StaticNewsletterSubscriptionGridCA");
				emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantNewsletterSubscription.Col_EmailID_Extention_QA_CA);
			}

			boolean isStaticNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + staticNewsLetterSectionXpath, 2);

			subTCList.add("'Static newsletter subscription section' present at footer Status=> "
					+ isStaticNewsletterGridPresent);
			objSA.assertTrue(isStaticNewsletterGridPresent,
					"'Static newsletter subscription section' present at footer");

			String defaultEmailId = HomePage.get_StaticNewsLetterEnterMailIdTextBox().getAttribute("value");
			boolean isDefaultMailidPresent = defaultEmailId.equals("");
			subTCList.add("By default email id not present at 'static newsletter' email id text box Status=> "
					+ isDefaultMailidPresent);
			objSA.assertTrue(isDefaultMailidPresent,
					"By default email id not present at 'static newsletter' email id text box");
			HomePage.enter_StaticnewsletterEmailid(
					PropertyLoader.getInstance().getProperty("HomePage.EnterMailidTextBox.InvalidMailId"));
			HomePage.click_StaticNewsletterSubscribe();

			boolean isInvalidmailerrorMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox.Invalidmailmsg"),
					5);
			subTCList.add("'Static newsletter' subscription invalid mail id validation message present Status=> "
					+ isInvalidmailerrorMsgPresent);
			objSA.assertTrue(isInvalidmailerrorMsgPresent,
					"'Static newsletter' subscription invalid mail id validation message present");

			String invalidEmailidMsg = HomePage.get_StaticNewsletterInvalidEmailidMessage().getText();

			Reporter.log("'Static Newsletter subscription' Invalid email id message on web=> " + invalidEmailidMsg);

			String strRandom = CommonMethods.getMixedRandomString(4);

			emailExtention = "Test" + strRandom + emailExtention;

			HomePage.enter_StaticnewsletterEmailid(emailExtention);
			HomePage.click_StaticNewsletterSubscribe();
			boolean isSubscriptionSucessmsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Subscriptionsuccesmsg"), 5);

			subTCList.add("'Static newsletter' subcription subscribe button works Status=> "
					+ isSubscriptionSucessmsgPresent);

			objSA.assertTrue(isSubscriptionSucessmsgPresent, "'Static newsletter' subcription subscribe button works");
			subTCList.add("'Home page' footer=> subscription success message present Status=> "
					+ isSubscriptionSucessmsgPresent);
			objSA.assertTrue(isSubscriptionSucessmsgPresent,
					"'Home page' footer=> subscription success message present");
			Reporter.log("'Home page' footer=> subscription success message at web=> "
					+ HomePage.get_SubscriptionSucessMessage().getText());

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();
		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Assert.fail();
		}

	}

	public static void verifyWithoutLoginStickyNewsLetter(int iTestCaseRow) throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {

			String emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantNewsletterSubscription.Col_EmailID_Extention);

			if (!ConstantMain.Is_CA_Locale) {

				emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantNewsletterSubscription.Col_EmailID_Extention_QA);
			} else {

				emailExtention = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantNewsletterSubscription.Col_EmailID_Extention_QA_CA);
			}

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox")));

			boolean isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"),
					2);

			subTCList.add("'Sticky newsletter' subscription section present at footer Status=> "
					+ isStickyNewsletterGridPresent);
			objSA.assertTrue(isStickyNewsletterGridPresent,
					"'Sticky newsletter' subscription section present at footer");

			HomePage.click_StickyNewsletterSubscribe();
			Thread.sleep(5000);

			boolean isStickyNewsletterEmailIdPopupPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subscribe.EmailIdPopup"),
							2);
			subTCList.add("'Sticky newsletter' subcription subscribe button works Status=> "
					+ isStickyNewsletterEmailIdPopupPresent);

			objSA.assertTrue(isStickyNewsletterEmailIdPopupPresent,
					"'Sticky newsletter' subcription subscribe button works");

			subTCList.add("'Sticky newsletter' subscription email id popup present Status=> "
					+ isStickyNewsletterEmailIdPopupPresent);
			objSA.assertTrue(isStickyNewsletterEmailIdPopupPresent,
					"'Sticky newsletter' subscription email id popup present");

			String defaultEmailId = HomePage.get_StickynewsletterEntermailidTextBox().getAttribute("value");
			boolean isDefaultMailidPresent = defaultEmailId.equals("");
			subTCList.add("By default email id not present at 'sticky newsletter' email id text box Status=> "
					+ isDefaultMailidPresent);
			objSA.assertTrue(isDefaultMailidPresent,
					"By default email id not present at 'sticky newsletter' email id text box");
			HomePage.enter_StickynewsletterEmailid(
					PropertyLoader.getInstance().getProperty("HomePage.EnterMailidTextBox.InvalidMailId"));
			HomePage.click_StickyNewsletterEmailidpopupSubscribe();

			boolean isInvalidmailerrorMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"HomePage.StickyNewsletterSubscriptionGrid.SubscribeEnterMailidTextBox.Invalidmailmsg"),
					1);
			subTCList.add("'Sticky newsletter' subscription invalid mail id validation message present Status=> "
					+ isInvalidmailerrorMsgPresent);
			objSA.assertTrue(isInvalidmailerrorMsgPresent,
					"'Sticky newsletter' subscription invalid mail id validation message present");
			String invalidEmailidMsg = HomePage.get_StickyNewsletterInvalidEmailidMessage().getText();

			Reporter.log("'Sticky Newsletter subscription' Invalid email id message on web=> " + invalidEmailidMsg);
			String strRandom = CommonMethods.getMixedRandomString(4);

			emailExtention = "Test" + strRandom + emailExtention;

			HomePage.enter_StickynewsletterEmailid(emailExtention);
			HomePage.click_StickyNewsletterEmailidpopupSubscribe();

			boolean isSubscriptionSucessmsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Subscriptionsuccesmsg"), 1);

			subTCList.add(
					"'Sticky newletter' subscription Emailid popup => subscription success message present Status=> "
							+ isSubscriptionSucessmsgPresent);
			objSA.assertTrue(isSubscriptionSucessmsgPresent,
					"'Sticky newletter' subscription Emailid popup => subscription success message present");
			Reporter.log("'Sticky newletter' subscription Emailid popup=> subscription success message at web=> "
					+ HomePage.get_SubscriptionSucessMessage().getText());

			Thread.sleep(4000);
			isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"),
					1);

			subTCList.add("'Sticky newsletter' subscription section not present at footer Status=> "
					+ !isStickyNewsletterGridPresent);
			objSA.assertTrue(!isStickyNewsletterGridPresent,
					"'Sticky newsletter' subscription section not present at footer");

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyStickyNewsLetterapperance(int iTestCaseRow) throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password_QA_CA);

			}

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox")));

			boolean isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"),
					2);

			subTCList.add("'Sticky newsletter' subscription section present at footer Status=> "
					+ isStickyNewsletterGridPresent);
			objSA.assertTrue(isStickyNewsletterGridPresent,
					"'Sticky newsletter' subscription section present at footer");

			HomePage.click_StickyNewsletterSubscribe();
			Thread.sleep(5000);

			CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subscribe.EmailIdPopup"),
							2);
			HomePage.click_StickyNewsletterEmailIdWindowCloseicon();

			Thread.sleep(4000);
			isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"),
					1);

			subTCList.add(
					"Click email id popup 'close icon''Sticky newsletter' subscription section not present at footer Status=> "
							+ !isStickyNewsletterGridPresent);
			objSA.assertTrue(!isStickyNewsletterGridPresent,
					"Click email id popup 'close icon''Sticky newsletter' subscription section not present at footer");
			subTCList.add(
					"'Sticky newsletter email id popup' close icon works Status=> " + !isStickyNewsletterGridPresent);
			objSA.assertTrue(!isStickyNewsletterGridPresent, "'Sticky newsletter email id popup' close icon works");

			verifyNoThanksButton(subTCList, objSA, userName, password);

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyWithoutloginStickyNewsLetterapperance() throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox")));

			boolean isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"),
					2);

			subTCList.add("'Sticky newsletter' subscription section present at footer Status=> "
					+ isStickyNewsletterGridPresent);
			objSA.assertTrue(isStickyNewsletterGridPresent,
					"'Sticky newsletter' subscription section present at footer");

			HomePage.click_StickyNewsletterSubscribe();
			Thread.sleep(5000);

			CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("HomePage.StickyNewsletterSubscriptionGrid.Subscribe.EmailIdPopup"),
							2);
			HomePage.click_StickyNewsletterEmailIdWindowCloseicon();

			Thread.sleep(4000);
			isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"),
					1);

			subTCList.add(
					"Click email id popup 'close icon''Sticky newsletter' subscription section not present at footer Status=> "
							+ !isStickyNewsletterGridPresent);
			objSA.assertTrue(!isStickyNewsletterGridPresent,
					"Click email id popup 'close icon''Sticky newsletter' subscription section not present at footer");
			subTCList.add(
					"'Sticky newsletter email id popup' close icon works Status=> " + !isStickyNewsletterGridPresent);
			objSA.assertTrue(!isStickyNewsletterGridPresent, "'Sticky newsletter email id popup' close icon works");

			// verifyWithoutloginNothanksButton(subTCList, objSA);

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyNoThanksButton(ArrayList<String> subTCList, SoftAssert objSA, String userName,
			String password) throws Throwable {
		getInstance().getDriver().quit();
		// BrowserLaunch objBrowserLaunch = new BrowserLaunch();
		// objBrowserLaunch.Launch();

		Utils.OpenBrowser(0);
		// getInstance().getDriver() = Utils.OpenBrowser(0);
		CommonMethods.handling_OfferActivation_Frame_lowTimeNew();
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox")));

		HomePage.click_StickyNewsletterNothanks();
		Thread.sleep(1000);
		boolean isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"), 1);

		subTCList.add("'Sticky newsletter' subscription section not present at footer Status=> "
				+ !isStickyNewsletterGridPresent);
		objSA.assertTrue(!isStickyNewsletterGridPresent,
				"'Sticky newsletter' subscription section not present at footer");

		subTCList.add("'Sticky newsletter' no thanks button works Status=> " + !isStickyNewsletterGridPresent);
		objSA.assertTrue(!isStickyNewsletterGridPresent, "'Sticky newsletter' no thanks button works");
	}

	public static void verifyWithoutloginNoThanksButton(ArrayList<String> subTCList, SoftAssert objSA)
			throws Throwable {
		getInstance().getDriver().quit();
		// BrowserLaunch objBrowserLaunch = new BrowserLaunch();
		// objBrowserLaunch.Launch();

		// getInstance().getDriver() = Utils.OpenBrowser(0);
		Utils.OpenBrowser(0);
		CommonMethods.handling_OfferActivation_Frame_lowTimeNew();
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox")));

		HomePage.click_StickyNewsletterNothanks();
		Thread.sleep(1000);
		boolean isStickyNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.StickyNewsletterSubscriptionGrid"), 1);

		subTCList.add("'Sticky newsletter' subscription section not present at footer Status=> "
				+ !isStickyNewsletterGridPresent);
		objSA.assertTrue(!isStickyNewsletterGridPresent,
				"'Sticky newsletter' subscription section not present at footer");

		subTCList.add(
				"Without login=>'Sticky newsletter' no thanks button works Status=> " + !isStickyNewsletterGridPresent);
		objSA.assertTrue(!isStickyNewsletterGridPresent, "Without login=>'Sticky newsletter' no thanks button works");
	}

	public static void verifyhomePageRecommendedcarousal(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage.Col_TestCaseName);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA_CA);

		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());

		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, userName, password);
		String strLeftRightNavigationGridXpath = PropertyLoader.getInstance()
				.getProperty("Home.LeftRightNavigationGridXpath");
		String strLeftRightNavigationTileXpath = PropertyLoader.getInstance()
				.getProperty("Home.LeftRightNavigationTileXpath");
		String strRightArrowXpath = PropertyLoader.getInstance().getProperty("Home.RightNavigationArrowXpath");
		String strLeftArrowXpath = PropertyLoader.getInstance().getProperty("Home.LeftNavigationArrowXpath");

		Thread.sleep(5000);
		boolean isRecommandedCaresoulePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(), "xpath==" + strLeftRightNavigationGridXpath, 10);
		Assert.assertTrue(isRecommandedCaresoulePresent, "Home Page --> Recommandation caresoule present");

		List<WebElement> leftRightNavigationGrid = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strLeftRightNavigationGridXpath));
		int leftRightNavigationGridCount = leftRightNavigationGrid.size();
		for (int i = 1; i <= leftRightNavigationGridCount; i++) {
			String strLeftRightNavigationGrid = strLeftRightNavigationGridXpath + "[" + i + "]";
			CommonMethods.checkLeftRightNavigation(strLeftRightNavigationGrid, strLeftRightNavigationTileXpath,
					strRightArrowXpath, strLeftArrowXpath, "Home Page");

			boolean isPDPPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductNamexpath"),
					5);
			if (isPDPPagePresent) {
				getInstance().getDriver().navigate().back();
			}
			Thread.sleep(5000);
		}

	}

	public static void verifyHomePageRecommendedcarousal_N24(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_CANADA);
		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());

		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, strUserName, strPassword);
		String strLeftRightNavigationGridXpath = PropertyLoader.getInstance()
				.getProperty("Home.LeftRightNavigationGridXpath");
		String strLeftRightNavigationTileXpath = PropertyLoader.getInstance()
				.getProperty("Home.LeftRightNavigationTileXpath");
		String strRightArrowXpath = PropertyLoader.getInstance().getProperty("Home.RightNavigationArrowXpath");
		String strLeftArrowXpath = PropertyLoader.getInstance().getProperty("Home.LeftNavigationArrowXpath");

		Thread.sleep(5000);
		boolean isRecommandedCaresoulePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(), "xpath==" + strLeftRightNavigationGridXpath, 10);
		Assert.assertTrue(isRecommandedCaresoulePresent, "Home Page --> Recommandation caresoule present");

		List<WebElement> leftRightNavigationGrid = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strLeftRightNavigationGridXpath));
		int leftRightNavigationGridCount = leftRightNavigationGrid.size();
		for (int i = 1; i <= leftRightNavigationGridCount; i++) {
			String strLeftRightNavigationGrid = strLeftRightNavigationGridXpath + "[" + i + "]";
			boolean isstrLeftRightNavigationGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(strLeftRightNavigationGrid));
			if (isstrLeftRightNavigationGridPresent) {
				CommonMethods.checkLeftRightNavigation(strLeftRightNavigationGrid, strLeftRightNavigationTileXpath,
						strRightArrowXpath, strLeftArrowXpath, "Home Page");

				boolean isPDPPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductNamexpath"), 5);
				if (isPDPPagePresent) {
					getInstance().getDriver().navigate().back();
				}
				Thread.sleep(5000);
			}
		}
	}

	public static void verifyStaticNewsLetterWithoutEmailIdValidations(int iTestCaseRow) throws Throwable {

		SoftAssert objSA = new SoftAssert();
		String staticNewsLetterSectionXpath = "";
		String strInvalidMailIdmsg = "";
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantNewsletterSubscription.Col_TestCaseName);

		try {

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password);

			staticNewsLetterSectionXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.StaticNewsletterSubscriptionGrid");
			strInvalidMailIdmsg = PropertyLoader.getInstance()
					.getProperty("HomePage.StaticNewsletterSubscriptionGrid.EnterMailidTextBox.Invalidmailmsg");

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_EmailID_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantNewsletterSubscription.Col_Password_QA_CA);

			}

			boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase()
					.contains("UserLoggedIn".toLowerCase());
			CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, userName, password);
			boolean isStaticNewsletterGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + staticNewsLetterSectionXpath, 2);

			objSA.assertTrue(isStaticNewsletterGridPresent,
					"'Static newsletter subscription section' present at footer");

			if (isTestCaseNameContainsUserLoggedIn) {
				String defaultEmailId = HomePage.get_StaticNewsLetterEnterMailIdTextBox().getAttribute("value");

				boolean isDefaultMailidPresent = defaultEmailId.equalsIgnoreCase(userName);

				objSA.assertTrue(isDefaultMailidPresent,
						"Login user--> User default email id present at 'static newsletter' email id text box");
			}

			HomePage.click_StaticNewsletterSubscribe();

			if (isTestCaseNameContainsUserLoggedIn) {
				boolean isSubscriptionSucessmsgPresent = CommonMethods.waitTillElementIsVisible(
						getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("Subscriptionsuccesmsg"), 5);

				objSA.assertTrue(isSubscriptionSucessmsgPresent,
						"Login user-->'Home page' footer=> Subscription success message present");

				Reporter.log("Login user--> 'Home page' footer=> Subscription success message at web=> "
						+ HomePage.get_SubscriptionSucessMessage().getText());
			} else {
				boolean isInvalidmailerrorMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strInvalidMailIdmsg, 10);

				objSA.assertTrue(isInvalidmailerrorMsgPresent,
						"Non login user-->'Static Newsletter subscription'--> Without email id--> click subscribe button --> Validation message present");

				String invalidEmailidMsg = HomePage.get_StaticNewsletterInvalidEmailidMessage().getText();

				Reporter.log(
						"Non login user-->'Static Newsletter subscription'--> Without email id--> click subscribe button --> Validation message on web=> "
								+ invalidEmailidMsg);
			}

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());

			Assert.fail();
		}
	}

	public static void verifyhomePageRecommendedCarasouleAddToList(int iTestCaseRow) throws Throwable {
		int productIndex = 1;
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage.Col_TestCaseName);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password);

		ArrayList<String> itemKeyList = new ArrayList<String>();
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA_CA);

		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());
		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, userName, password);

		Thread.sleep(5000);
		boolean isRecommandedCaresoulePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList"), 30);

		Assert.assertTrue(isRecommandedCaresoulePresent, "Home page --> recommanded caresoule present");
		List<WebElement> RecommendedCaresouelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList")));

		int randomelySelectedCaresouelIndex = CommonMethods.getRandomInt(1, RecommendedCaresouelList.size());
		String strCaresouelProductTileXpath = PropertyLoader.getInstance()
				.getProperty("HomePage.RecommendedCaresouel.ProductTileListPre") + randomelySelectedCaresouelIndex
				+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTileListPost");
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strCaresouelProductTileXpath));
		List<WebElement> CaresouelProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strCaresouelProductTileXpath));
		int caresouleProductTileCount = CaresouelProductTileList.size();
		if (caresouleProductTileCount != 1) {
			productIndex = 2;
		}
		String strCarasouleSeletcedProductKey = HomePage
				.get_RecommendedCaresouelProductKey(strCaresouelProductTileXpath, productIndex).getText();
		strCarasouleSeletcedProductKey = strCarasouleSeletcedProductKey
				.substring(strCarasouleSeletcedProductKey.indexOf(":") + 1).trim();

		itemKeyList.add(strCarasouleSeletcedProductKey);
		System.out.println("strCarasouleSeletcedProductKey--> " + strCarasouleSeletcedProductKey);

		String strItemAddedlstName = selectListType(isTestCaseNameContainsUserLoggedIn, strCaresouelProductTileXpath,
				"NEWLIST", userName, password, productIndex);

		AccountManagementAction.verifyItemAddedToListPresentAtPerticulerList(itemKeyList, strItemAddedlstName);
	}

	public static void verifyHomePageRecommendedCarasouleAddToList_N24(int iTestCaseRow) throws Throwable {
		int productIndex = 1;
		int carousaleCount = 1;
		String strCaresouelProductTileXpath = "";
		ArrayList<String> itemKeyList = new ArrayList<String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_CANADA);
		}
		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());
		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, strUserName, strPassword);

		Thread.sleep(5000);
		boolean isRecommandedCaresoulePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList"), 30);

		Assert.assertTrue(isRecommandedCaresoulePresent, "Home page --> recommanded caresoule present");
		List<WebElement> RecommendedCaresouelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList")));
		do {
			int randomelySelectedCaresouelIndex = CommonMethods.getRandomInt(1, RecommendedCaresouelList.size());
			strCaresouelProductTileXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.RecommendedCaresouel.ProductTileListPre") + randomelySelectedCaresouelIndex
					+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTileListPost");
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));

			isRecommandedCaresoulePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			carousaleCount++;
		} while (!isRecommandedCaresoulePresent && carousaleCount <= 5);
		List<WebElement> CaresouelProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strCaresouelProductTileXpath));
		int caresouleProductTileCount = CaresouelProductTileList.size();
		if (caresouleProductTileCount != 1) {
			productIndex = 2;
		}
		String strCarasouleSeletcedProductKey = HomePage
				.get_RecommendedCaresouelProductKey(strCaresouelProductTileXpath, productIndex).getText();
		strCarasouleSeletcedProductKey = strCarasouleSeletcedProductKey
				.substring(strCarasouleSeletcedProductKey.indexOf(":") + 1).trim();

		itemKeyList.add(strCarasouleSeletcedProductKey);
		System.out.println("strCarasouleSeletcedProductKey--> " + strCarasouleSeletcedProductKey);

		String strItemAddedlstName = selectListType(isTestCaseNameContainsUserLoggedIn, strCaresouelProductTileXpath,
				"NEWLIST", strUserName, strPassword, productIndex);

		AccountManagementAction.verifyItemAddedToListPresentAtPerticulerList(itemKeyList, strItemAddedlstName);
	}



	public static String selectListType(boolean isTestCaseNameContainsUserLoggedIn, String strCaresouelProductTileXpath,
			String listType, String strUserName, String strPassword, int productIndex) throws Throwable {
		String strlistName = "";
		int loopCount = 1;

		try {
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList"), 10);

			boolean isProductAlreadyAddedToList = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strCaresouelProductTileXpath + "[" + productIndex + "]"
							+ PropertyLoader.getInstance().getProperty(
									"HomePage.RecommendedCaresouel.WishList.AlreadyItemAddedHighlightedHeartIconXpath"),
					5);

			if (isProductAlreadyAddedToList) {

				HomePage.click_RecommendedCaresouelHeartIcon(strCaresouelProductTileXpath, productIndex);
			}

			Thread.sleep(5000);

			HomePage.click_RecommendedCaresouelHeartIcon(strCaresouelProductTileXpath, productIndex);
			if (!isTestCaseNameContainsUserLoggedIn) {

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

				String addedToListSucessMsg = HomePage.get_ItemAddedToListMsg().getText();
				strlistName = addedToListSucessMsg
						.substring(addedToListSucessMsg
								.indexOf(PropertyLoader.getInstance()
										.getProperty("HomePage.RecommendedCaresouel.WishList.SignInSucessMsgSubstring"))
								+ 2)
						.trim();

				System.out.println("strlistName=> " + strlistName);
				HomePage.click_SiginSucessfullGridCloseIcon();
			} else {

				String itemGrid = strCaresouelProductTileXpath + "[" + productIndex + "]" + PropertyLoader.getInstance()
						.getProperty("HomePage.RecommendedCaresouel.WishList.AddToListGrid");
				System.out.println("itemGrid--> " + itemGrid);

				boolean isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + itemGrid, 10);
				while (!isAddtiListGridPresent && loopCount <= 6) {

					HomePage.click_RecommendedCaresouelHeartIcon(strCaresouelProductTileXpath, productIndex);

					isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + itemGrid, 5);
					loopCount++;

				}

				if (listType.contains("NEWLIST")) {

					Reporter.log("Creating New List  <<========================== ");

					CommonMethods.hoverElement(getInstance().getDriver(), By.xpath(itemGrid), "");

					HomePage.click_AddToListCreateList();

					strlistName = "nLst_" + CommonMethods.getRandomString_CurrentSS(4);

					System.out.println("strlistName=> " + strlistName);

					isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + itemGrid, 5);
					if (!(CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + "" + PropertyLoader.getInstance().getProperty(
									"HomePage.RecommendedCaresouel.WishList.AlreadyItemAddedHighlightedHeartIconXpath"),
							2)) && !isAddtiListGridPresent) {

						HomePage.click_RecommendedCaresouelHeartIcon(strCaresouelProductTileXpath, productIndex);

						HomePage.click_AddToListCreateList();

					}
					HomePage.enter_ListName(strlistName);
					HomePage.click_ListSaveBtn();

					Reporter.log("Item added in to New List '" + strlistName + "'");

				} else {

					Reporter.log("Selecting Existing List <<========================== ");

					List<WebElement> existingShoppingListArray = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath("" + PropertyLoader.getInstance()
									.getProperty("HomePage.RecommendedCaresouel.WishList.ExistingListArray")));

					int randomIndex = CommonMethods.getRandomInt(0, (existingShoppingListArray.size() - 1));

					strlistName = existingShoppingListArray.get(randomIndex).getText();
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							existingShoppingListArray.get(randomIndex));
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							existingShoppingListArray.get(randomIndex));
					existingShoppingListArray.get(randomIndex).click();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());
			// Log.error("Failed cause :" + e.getMessage());
			Assert.fail();

		}

		return strlistName;
	}

	public static void verifyhomePageRecommendedCarasouleAddToCart(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage.Col_TestCaseName);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password);

		HashMap<String, String> ProductDetails = new HashMap<String, String>();
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA_CA);

		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());
		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, true, userName, password);
		HomePage.click_GlobalLogo();
		Thread.sleep(3000);
		boolean isRecommandedCaresoulePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList"), 40);
		Assert.assertTrue(isRecommandedCaresoulePresent, "Home Page --> Recommandation caresoule present");

		List<WebElement> RecommendedCaresouelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList")));

		for (int i = 1; i <= RecommendedCaresouelList.size(); i++) {
			String strCaresouelProductTileXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.RecommendedCaresouel.ProductTileListPre") + i
					+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTileListPost");
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			String strCarasouleSeletcedProductName = HomePage
					.get_RecommendedCaresouelProductName(strCaresouelProductTileXpath, 1).getText();

			strCarasouleSeletcedProductName = CommonMethods.getStringTrimmingSpaces(strCarasouleSeletcedProductName);
			System.out.println("strCarasouleSeletcedProductName--> " + strCarasouleSeletcedProductName);

			String strCarasouleSeletcedProductKey = HomePage
					.get_RecommendedCaresouelProductKey(strCaresouelProductTileXpath, 1).getText();
			strCarasouleSeletcedProductKey = strCarasouleSeletcedProductKey
					.substring(strCarasouleSeletcedProductKey.indexOf(":") + 1).trim();
			ProductDetails.put(strCarasouleSeletcedProductKey, strCarasouleSeletcedProductName);
			System.out.println("strCarasouleSeletcedProductKey--> " + strCarasouleSeletcedProductKey);

			HomePage.click_RecommendedCaresouelAddToCart(strCaresouelProductTileXpath, 1);
			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("searchResultPage.ViewCart.Continue.Button.Xpath"),
					10)) {
				SearchResultPage.click_AddedCartContinueShoppingButton();
			} else {
				HomePage.click_GlobalLogo();
			}

		}
		ViewCartPage.click_ViewCartImage();
		Reporter.log("Verify items added to cart or not.");
		verifyItemAddedTocart(ProductDetails, "Home page recommended carasoule");

	}

	public static void verifyHomePageRecommendedCarasouleAddToCart_N24(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_USA);

		HashMap<String, String> ProductDetails = new HashMap<String, String>();

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_CANADA);
		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());
		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, true, strUserName, strPassword);
		HomePage.click_GlobalLogo();
		Thread.sleep(3000);
		boolean isRecommandedCaresoulePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList"), 40);
		Assert.assertTrue(isRecommandedCaresoulePresent, "Home Page --> Recommandation caresoule present");

		List<WebElement> RecommendedCaresouelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList")));
		int widgetsCount = RecommendedCaresouelList.size();
		System.out.println("Recommended widgets count --> " + widgetsCount);
		for (int i = 1; i <= widgetsCount; i++) {
			String strCaresouelProductTileXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.RecommendedCaresouel.ProductTileListPre") + i
					+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTileListPost");
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			boolean IsCarouslePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			System.out.println("IsCarouslePresent --> " + i + IsCarouslePresent);
			if (IsCarouslePresent) {
				String strCarasouleSeletcedProductName = HomePage
						.get_RecommendedCaresouelProductName(strCaresouelProductTileXpath, 1).getText();

				strCarasouleSeletcedProductName = CommonMethods
						.getStringTrimmingSpaces(strCarasouleSeletcedProductName);
				System.out.println("strCarasouleSeletcedProductName--> " + strCarasouleSeletcedProductName);
				Thread.sleep(3000);
				String strCarasouleSeletcedProductKey = HomePage
						.get_RecommendedCaresouelProductKey(strCaresouelProductTileXpath, 1).getText();
				strCarasouleSeletcedProductKey = strCarasouleSeletcedProductKey
						.substring(strCarasouleSeletcedProductKey.indexOf(":") + 1).trim();
				ProductDetails.put(strCarasouleSeletcedProductKey, strCarasouleSeletcedProductName);
				System.out.println("strCarasouleSeletcedProductKey--> " + strCarasouleSeletcedProductKey);

				HomePage.click_RecommendedCaresouelAddToCart(strCaresouelProductTileXpath, 1);
				if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.ViewCart.Continue.Button.Xpath"),
						10)) {
					SearchResultPage.click_AddedCartContinueShoppingButton();
				} else {
					HomePage.click_GlobalLogo();

				}
				Thread.sleep(2000);
			}
		}
		ViewCartPage.click_ViewCartImage();
		Reporter.log("Verify items added to cart or not.");
		verifyItemAddedTocart(ProductDetails, "Home page recommended carasoule");

	}

	public static void verifyItemAddedTocart(HashMap<String, String> ProductDetails, String strFromWhichSection)
			throws ParseException, InterruptedException {
		String itemKey_ShoppingCart = "";
		String itemName_ShoppingCart = "";
		String strProductName = "";
		boolean isItemKeyPresent = false;
		boolean isItemFoundAtShoppingCart = false;
		SoftAssert objSA = new SoftAssert();
		boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 10);
		boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

			List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int intshoppingCartCount = tr_collection_ShoppingCart.size();

			Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART =>  " + intshoppingCartCount);
			System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " + intshoppingCartCount);

			Thread.sleep(4000);

			for (int i = 1; i <= intshoppingCartCount; i++) {

				String strShoppingCartGridXpath = PropertyLoader.getInstance()
						.getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]";

				boolean isShoopingCartItemExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath(strShoppingCartGridXpath));

				System.out.println("strShoppingCartGridXpath=> " + strShoppingCartGridXpath
						+ " \n isShoopingCartItemExist=> " + isShoopingCartItemExist);

				if (isShoopingCartItemExist) {

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strShoppingCartGridXpath));

					itemKey_ShoppingCart = ViewCartPage.get_ShoppingCartItemKey(strShoppingCartGridXpath).getText();
					isItemKeyPresent = ProductDetails.containsKey(itemKey_ShoppingCart);
					objSA.assertTrue(isItemKeyPresent, "ItemKey=> 'Shopping cart'" + itemKey_ShoppingCart
							+ " match with '" + strFromWhichSection + "'");
					strProductName = ProductDetails.get(itemKey_ShoppingCart);

					itemName_ShoppingCart = CommonMethods.getStringTrimmingSpaces(
							ViewCartPage.get_ShoppingCartItemName(strShoppingCartGridXpath).getText());
					System.out.println("Product Itemkey On Shopping Cart => " + itemKey_ShoppingCart);

					if (itemName_ShoppingCart.equalsIgnoreCase(strProductName)) {
						System.out.println("Post Validation=> ItemName=> '" + strFromWhichSection + "'=>"
								+ strProductName + " match with 'ShoppingCart'=> " + itemName_ShoppingCart);

						isItemFoundAtShoppingCart = true;

					}

					objSA.assertTrue(isItemFoundAtShoppingCart,
							strFromWhichSection + " item name => " + strProductName + " Present at 'shopping cart'");
					isItemFoundAtShoppingCart = false;

				} else {
					System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
				}

			}

		} else {
			System.out.println(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from "
							+ strFromWhichSection + " to cart");
			Reporter.log("Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from "
					+ strFromWhichSection + " to cart ");
			Assert.fail(
					"Post validation==> Cart is empty And Items not added from " + strFromWhichSection + " to cart");
		}

		objSA.assertAll();
	}

	public static void verifyhomePageRecommendedCarasouleToPDPRedirection(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage.Col_TestCaseName);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password);

		SoftAssert objSA = new SoftAssert();
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA_CA);

		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());
		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, userName, password);
		if (isTestCaseNameContainsUserLoggedIn) {

			Assert.assertTrue(LoginGecWebAction.isuserLoggedIn(),
					"'Login page'--> Enter credentials--> Click signin CTA--> 'Home page' displayed.");
		}
		HomePage.click_GlobalLogo();
		Thread.sleep(5000);
		boolean isRecommandedCaresoulePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList"), 20);

		Assert.assertTrue(isRecommandedCaresoulePresent, "Home page --> recommanded caresoule present");

		List<WebElement> RecommendedCaresouelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList")));
		int recommandedWidgetCount = RecommendedCaresouelList.size();
		for (int i = 1; i <= recommandedWidgetCount; i++) {
			int productIndex = 1;
			String strCaresouelProductTileXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.RecommendedCaresouel.ProductTileListPre") + i
					+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTileListPost");
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			List<WebElement> CaresouelProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			int caresouleProductTileCount = CaresouelProductTileList.size();
			if (caresouleProductTileCount != 1) {
				productIndex = 2;
			}
			String strCarasouleSeletcedProductName = HomePage
					.get_RecommendedCaresouelProductName(strCaresouelProductTileXpath, productIndex).getText();
			Reporter.log("Carasoule Seletced Product name--> " + strCarasouleSeletcedProductName);
			strCarasouleSeletcedProductName = CommonMethods.getStringTrimmingSpaces(strCarasouleSeletcedProductName);
			System.out.println("strCarasouleSeletcedProductName--> " + strCarasouleSeletcedProductName);

			String strCarasouleSeletcedProductKey = HomePage
					.get_RecommendedCaresouelProductKey(strCaresouelProductTileXpath, productIndex).getText();
			strCarasouleSeletcedProductKey = strCarasouleSeletcedProductKey
					.substring(strCarasouleSeletcedProductKey.indexOf(":") + 1).trim();
			Reporter.log("Carasoule Seletced Product key--> " + strCarasouleSeletcedProductKey);
			System.out.println("strCarasouleSeletcedProductKey--> " + strCarasouleSeletcedProductKey);
			Reporter.log("Select product from recommended caresoule--> " + i + " and redirect to PDP");
			HomePage.get_RecommendedCaresouelProductName(strCaresouelProductTileXpath, productIndex).click();

			Reporter.log("Verify product details match or not at 'PDP'");
			String strPDPProductName = ProductDetailsPage.get_ItemNameElement().getText();
			Reporter.log("PDP --> Product name --> " + strPDPProductName);
			strPDPProductName = CommonMethods.getStringTrimmingSpaces(strPDPProductName);
			boolean isProductNameMatch = strCarasouleSeletcedProductName.equals(strPDPProductName);
			System.out.println("isProductNameMatch--> " + isProductNameMatch);
			objSA.assertTrue(isProductNameMatch, "Product name--> 'Trending now carasoule'-> "
					+ strCarasouleSeletcedProductName + " 'PDP'-> " + strPDPProductName + " match");
			String strPDPProductKey = ProductDetailsPage.get_ItemKeyElement().getText().trim();
			strPDPProductKey = strPDPProductKey.substring(strPDPProductKey.indexOf(":") + 1).trim();
			Reporter.log("PDP --> Product key --> " + strPDPProductKey);
			boolean isProductKeyMatch = strCarasouleSeletcedProductKey.equals(strPDPProductKey);
			System.out.println("isProductKeyMatch--> " + isProductKeyMatch);
			objSA.assertTrue(isProductKeyMatch, "Product key--> 'Trending now carasoule'-> "
					+ strCarasouleSeletcedProductKey + " 'PDP'-> " + strPDPProductKey + " match");

			getInstance().getDriver().navigate().back();

			Thread.sleep(7000);

		}

		objSA.assertAll();

	}

	public static void verifyHomePageRecommendedCarasouleToPDPRedirection_N24(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_USA);

		SoftAssert objSA = new SoftAssert();

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_CANADA);
		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());
		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, strUserName, strPassword);
		if (isTestCaseNameContainsUserLoggedIn) {

			Assert.assertTrue(LoginGecWebAction.isuserLoggedIn(),
					"'Login page'--> Enter credentials--> Click signin CTA--> 'Home page' displayed.");
		}
		HomePage.click_GlobalLogo();
		Thread.sleep(5000);
		boolean isRecommandedCaresoulePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList"), 20);

		Assert.assertTrue(isRecommandedCaresoulePresent, "Home page --> recommanded caresoule present");

		List<WebElement> RecommendedCaresouelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList")));
		int recommandedWidgetCount = RecommendedCaresouelList.size();
		System.out.println("recommandedWidgetCount -->  " + recommandedWidgetCount);
		for (int i = 1; i <= recommandedWidgetCount; i++) {
			int productIndex = 1;
			String strCaresouelProductTileXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.RecommendedCaresouel.ProductTileListPre") + i
					+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTileListPost");

			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			boolean isCaresouelProductTilePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(strCaresouelProductTileXpath));
			System.out.println("isCaresouelProductTilePresent ---> " + isCaresouelProductTilePresent);
			if (isCaresouelProductTilePresent) {
				List<WebElement> CaresouelProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strCaresouelProductTileXpath));
				int caresouleProductTileCount = CaresouelProductTileList.size();
				if (caresouleProductTileCount != 1) {
					productIndex = 2;
				}
				String strCarasouleSeletcedProductName = HomePage
						.get_RecommendedCaresouelProductName(strCaresouelProductTileXpath, productIndex).getText();
				Reporter.log("Carasoule Seletced Product name--> " + strCarasouleSeletcedProductName);
				strCarasouleSeletcedProductName = CommonMethods
						.getStringTrimmingSpaces(strCarasouleSeletcedProductName);
				System.out.println("strCarasouleSeletcedProductName--> " + strCarasouleSeletcedProductName);

				String strCarasouleSeletcedProductKey = HomePage
						.get_RecommendedCaresouelProductKey(strCaresouelProductTileXpath, productIndex).getText();
				strCarasouleSeletcedProductKey = strCarasouleSeletcedProductKey
						.substring(strCarasouleSeletcedProductKey.indexOf(":") + 1).trim();
				Reporter.log("Carasoule Seletced Product key--> " + strCarasouleSeletcedProductKey);
				System.out.println("strCarasouleSeletcedProductKey--> " + strCarasouleSeletcedProductKey);
				Reporter.log("Select product from recommended caresoule--> " + i + " and redirect to PDP");
				HomePage.get_RecommendedCaresouelProductName(strCaresouelProductTileXpath, productIndex).click();

				Reporter.log("Verify product details match or not at 'PDP'");
				String strPDPProductName = ProductDetailsPage.get_ItemNameElement().getText();
				Reporter.log("PDP --> Product name --> " + strPDPProductName);
				strPDPProductName = CommonMethods.getStringTrimmingSpaces(strPDPProductName);
				boolean isProductNameMatch = strCarasouleSeletcedProductName.equals(strPDPProductName);
				System.out.println("isProductNameMatch--> " + isProductNameMatch);
				objSA.assertTrue(isProductNameMatch, "Product name--> 'Trending now carasoule'-> "
						+ strCarasouleSeletcedProductName + " 'PDP'-> " + strPDPProductName + " match");
				String strPDPProductKey = ProductDetailsPage.get_ItemKeyElement().getText().trim();
				strPDPProductKey = strPDPProductKey.substring(strPDPProductKey.indexOf(":") + 1).trim();
				Reporter.log("PDP --> Product key --> " + strPDPProductKey);
				boolean isProductKeyMatch = strCarasouleSeletcedProductKey.equals(strPDPProductKey);
				System.out.println("isProductKeyMatch--> " + isProductKeyMatch);
				objSA.assertTrue(isProductKeyMatch, "Product key--> 'Trending now carasoule'-> "
						+ strCarasouleSeletcedProductKey + " 'PDP'-> " + strPDPProductKey + " match");

				getInstance().getDriver().navigate().back();

				Thread.sleep(7000);

			}
		}
		objSA.assertAll();

	}

	public static void verifyClearancePageSelectedCategoryPLPPagination() throws Exception {
		String itemCount = "";
		String strhomePageTitle = "";
		String categoryName = "";
		int productCountInCategory = 0;

		SoftAssert objSA = new SoftAssert();
		ArrayList<Integer> primeCategoryLinkItemCountList = new ArrayList<Integer>();
		HomePage.hover_MegaMenuDeals();

		HomePage.click_Clearance();
		int productMaxCount = Integer
				.valueOf(PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryProductMaxCount"));
		int productMinCount = Integer
				.valueOf(PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryProductMinCount"));
		boolean isPrimeCategoreyLeftNavigationGridPresent = CommonMethods.waitTillElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLinkGrid"), 10);

		objSA.assertTrue(isPrimeCategoreyLeftNavigationGridPresent, "Left navigation prime category grid present");

		boolean isLeftNavigationCategoryLinksPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLinkList"), 10);

		objSA.assertTrue(isLeftNavigationCategoryLinksPresent, "Left navigation prime category links present");

		HomePage.click_ViewAllLink();

		List<WebElement> primeCatLinkItemCountList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ClearancePage.Browse.PrimeCategoryLinkList")));

		for (int i = 1; i <= primeCatLinkItemCountList.size(); i++) {

			itemCount = HomePage.get_PrimeCategoryFilterCount(i).getText();

			primeCategoryLinkItemCountList.add(productCountInCategory = CommonMethods.getNumericValue(itemCount));

			if (productCountInCategory < productMaxCount && productCountInCategory > productMinCount) {
				categoryName = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("ClearancePage.Browse.PrimeCategoryLinkList") + "[" + i + "]"),
								"")
						.getText();
				categoryName = categoryName.replaceAll("[(,),0-9]", "");
				System.out.println("categoryName-> " + categoryName);

				HomePage.click_LeftNavigationCategoryLink(categoryName, i);

				break;
			}

		}
		Collections.sort(primeCategoryLinkItemCountList);

		if (primeCategoryLinkItemCountList.get(0) > productMaxCount
				&& primeCategoryLinkItemCountList.get(primeCategoryLinkItemCountList.size() - 1) > productMaxCount) {
			Assert.assertTrue(false, "Prime categories contains product count less than 50");
		}

		System.out.println("Number of product at left navigation category link=> " + productCountInCategory);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.AppliedFilterSection"), 20);
		// Pagination logic

		verifyClearancePagePLPPagination(productCountInCategory, objSA);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ClearancePage.ResultsText")));

		String resultsText = CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ClearancePage.ResultsText")), "resultsText")
				.getText();
		int resultsNumber = CommonMethods.getNumericValue(resultsText);

		List<WebElement> productOnClearancePLP = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ClearancePage.ProductGridCount")));

		int productCountOnClearancePlp = productOnClearancePLP.size();

		System.out.println("Number of product On Clearance PLP=> " + productCountOnClearancePlp);

		System.out.println(" Comparing Product results number=> " + resultsNumber + " with "
				+ "product count at left navigation category Link=> " + productCountInCategory);

		Reporter.log(" Comparing product results number=> " + resultsNumber + " with "
				+ "Product count at left navigation category Link=> " + productCountInCategory);

		objSA.assertEquals(resultsNumber, productCountInCategory,
				"Results number=> " + resultsNumber + " expected to equal with "
						+ "Product count at left navigation category Link=> " + productCountInCategory);

		getInstance().getDriver().navigate().back();

		getInstance().getDriver().navigate().back();

		// if (!ConstantMain.Is_CA_Locale) {
		strhomePageTitle = PropertyLoader.getInstance().getProperty("homePageTitle");
		// } else {
		// strhomePageTitle =
		// PropertyLoader.getInstance().getProperty("CAhomePageTitle");
		// }
		boolean ishomePagePresent = CommonMethods.getStringTrimmingSpaces(getInstance().getDriver().getTitle())
				.contains(CommonMethods.getStringTrimmingSpaces(strhomePageTitle));

		objSA.assertTrue(ishomePagePresent,
				"Retrace twice from Selected Category--> " + categoryName + " 'Home page' displayed");
		objSA.assertAll();

	}

	public static void verifyClearancePagePLPPagination(int productCountInCategory, SoftAssert objSA)
			throws ParseException, InterruptedException {

		String strPaginatioPageCount = "";
		int finalPaginationItemCount = 0;
		boolean isPaginationGridWorks = false;
		boolean isPaginationGridPresent = false;
		String nextButtonStatus = "";
		boolean isNextButtonDisabled = false;
		boolean isProductCountMatches = false;
		Thread.sleep(2000);
		isPaginationGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid"), 2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid")));

		int initialTotalItemCount = 0;
		int itemCounter = 0;

		String itemKey = "";

		List<WebElement> allItems = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));
		System.out.println("allItems Count => " + allItems.size());
		System.out.println("initialTotalItemCount => " + initialTotalItemCount);

		initialTotalItemCount = allItems.size();

		itemCounter = initialTotalItemCount;

		for (int i = 1; i <= initialTotalItemCount; i++) {

			itemKey = ("i= " + i + "." + PLPProductListingPage.get_ProductItemKey(i).getText());
			System.out.println("itemKey=> " + itemKey);
			// Reporter.log("itemKey=> " + itemKey);
		}

		if (!isPaginationGridPresent) {
			Reporter.log("Pagination grid present=> " + isPaginationGridPresent);
			isProductCountMatches = itemCounter == productCountInCategory;

			objSA.assertEquals(itemCounter, productCountInCategory,
					" Product count at Left navigation category Link => " + productCountInCategory
							+ " expected to equal with 'Product count at PLP' => " + itemCounter);

		} else {
			nextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
					PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
			isNextButtonDisabled = Boolean.valueOf(nextButtonStatus);

			while (!isNextButtonDisabled) {

				PLPProductListingPage.click_PaginationNextButton();

				strPaginatioPageCount = PLPProductListingPage.get_PaginationItemsTotalCount().getText();

				System.out.println("strPaginatioPageCount=> " + strPaginatioPageCount);

				allItems = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));
				System.out.println("allItems Count => " + allItems.size());

				int dynamicGridCount = allItems.size();

				if (dynamicGridCount > itemCounter) {
					itemCounter = dynamicGridCount;
				} else {
					itemCounter = itemCounter + dynamicGridCount;
				}

				System.out.println("tempTotalItemCount => " + initialTotalItemCount);
				System.out.println("itemCounter => " + itemCounter);

				for (int i = 1; i <= dynamicGridCount; i++) {

					itemKey = ("i= " + i + "." + PLPProductListingPage.get_ProductItemKey(i).getText());
					System.out.println("itemKey=> " + itemKey);

				}

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid")));

				nextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
						PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
				isNextButtonDisabled = Boolean.valueOf(nextButtonStatus);

			}
			isPaginationGridWorks = true;

			objSA.assertTrue(isPaginationGridWorks, "'Pagination'  works at 'Clearance page PLP");
			strPaginatioPageCount = PLPProductListingPage.get_PaginationItemsTotalCount().getText();
			finalPaginationItemCount = CommonMethods
					.getNumericValue(
							strPaginatioPageCount
									.substring(strPaginatioPageCount
											.indexOf(PropertyLoader.getInstance()
													.getProperty("Products.PLP.Pagination.ProductCountSubstringText"))
											+ 2));

			System.out.println("finalPaginationItemCount=> " + finalPaginationItemCount);
			isProductCountMatches = itemCounter == finalPaginationItemCount;

			objSA.assertTrue(isProductCountMatches, "'Product count' at PLP" + itemCounter
					+ " and Pagination final count" + finalPaginationItemCount + " match");
			objSA.assertEquals(itemCounter, finalPaginationItemCount, "Final item count at 'pagination container'=> "
					+ finalPaginationItemCount + " expected to equal with 'Product count' at PLP => " + itemCounter);

		}

	}

	public static void verifyNewUserSectionFunctionality() throws ParseException, InterruptedException {
		SoftAssert objSA = new SoftAssert();

		for (int i = 1; i <= 2; i++) {

			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage.NewUserSectionTileXpath")));

			boolean isNewUserSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Homepage.NewUserSectionTileXpath"), 10);

			objSA.assertTrue(isNewUserSectionPresent,
					"Non loggedIn user--> Home page --> 'New User/New customer' section present");

			if (i == 1) {

				HomePage.click_NewUserSectionSignIn();
				Reporter.log(
						"Non loggedIn user--> Home page -> 'New User/New customer' section-> Click 'sign in' button-> verify 'Login page' present or not");
				boolean isLoginPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 20);

				objSA.assertTrue(isLoginPagePresent,
						"Non loggedIn user--> Home page -> 'New User/New customer' section-> Click 'sign in' button-> 'Login page' present");

			} else {

				HomePage.click_NewUserSectionStartHereLink();

				Reporter.log(
						"Non loggedIn user--> Home page -> 'New User/New customer' section-> Click 'start here' link -> verify 'Register/Create account page' present or not");
				boolean isUserRegistrationPagePresent = CommonMethods.waitTillElementIsVisible(
						getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("account.createAccount.firstNameEntered"),
						20);

				objSA.assertTrue(isUserRegistrationPagePresent,
						"Non loggedIn user--> Home page -> 'New User/New customer' section-> Click 'start here' link -> 'Register/Create account page' present");

			}
			getInstance().getDriver().navigate().back();
			Thread.sleep(1000);
		}

		objSA.assertAll();

	}

	public static void verifyExploreProductCategoriesSectionRedirection(int iTestCaseRow) throws Throwable {

		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage.Col_TestCaseName);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA_CA);

		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());
		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, userName, password);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.ExploreOurProductCategoriesSectionXpath")));

		boolean isExploreOurProductCatSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Homepage.ExploreOurProductCategoriesSectionXpath"),
				20);

		objSA.assertTrue(isExploreOurProductCatSectionPresent,
				"Home page --> 'Explore our product categories' section present");

		List<WebElement> exploreOurProductCatSectionLinkList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Homepage.ExploreOurProductCategoriesSection.CategoryLinkListXpath")));
		System.out.println("Category count--> " + exploreOurProductCatSectionLinkList.size());
		int randomelySelectedCatIndex = CommonMethods.getRandomInt(0, (exploreOurProductCatSectionLinkList.size() - 1));

		String strSelectedCategoryName = exploreOurProductCatSectionLinkList.get(randomelySelectedCatIndex).getText();
		strSelectedCategoryName = CommonMethods.getStringTrimmingSpaces(strSelectedCategoryName);
		System.out.println("strSelectedCategoryName--> " + strSelectedCategoryName);
		Reporter.log("Select '" + strSelectedCategoryName + "' category from 'Explore our product categories' section");
		exploreOurProductCatSectionLinkList.get(randomelySelectedCatIndex).click();

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Homepage.ExploreOurProductCategoriesSection.SelectedCategoryPageTitle"),
						10);

		Reporter.log("Verify user redirected to selected category--> '" + strSelectedCategoryName + "' page or not.");
		String strSelectedCategoryPageTitle = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Homepage.ExploreOurProductCategoriesSection.SelectedCategoryPageTitle")),
				"").getText();

		strSelectedCategoryPageTitle = CommonMethods.getStringTrimmingSpaces(strSelectedCategoryPageTitle);

		boolean isSelectedCategoryPagePresent = strSelectedCategoryName.equalsIgnoreCase(strSelectedCategoryPageTitle);

		objSA.assertTrue(isSelectedCategoryPagePresent,
				"Home page --> 'Explore our product categories' section-> select random category-> "
						+ strSelectedCategoryName + " user redirect to perticuler category page");
		objSA.assertAll();
	}

	public static void verifyExploreProductCategoriesSectionRedirection_N24(int iTestCaseRow) throws Throwable {

		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_CANADA);
		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());
		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, strUserName, strPassword);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.ExploreOurProductCategoriesSectionXpath")));

		boolean isExploreOurProductCatSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Homepage.ExploreOurProductCategoriesSectionXpath"),
				20);

		objSA.assertTrue(isExploreOurProductCatSectionPresent,
				"Home page --> 'Explore our product categories' section present");

		List<WebElement> exploreOurProductCatSectionLinkList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Homepage.ExploreOurProductCategoriesSection.CategoryLinkListXpath")));
		System.out.println("Category count--> " + exploreOurProductCatSectionLinkList.size());
		int randomelySelectedCatIndex = CommonMethods.getRandomInt(0, (exploreOurProductCatSectionLinkList.size() - 1));

		String strSelectedCategoryName = exploreOurProductCatSectionLinkList.get(randomelySelectedCatIndex).getText();
		strSelectedCategoryName = CommonMethods.getStringTrimmingSpaces(strSelectedCategoryName);
		System.out.println("strSelectedCategoryName--> " + strSelectedCategoryName);
		Reporter.log("Select '" + strSelectedCategoryName + "' category from 'Explore our product categories' section");
		exploreOurProductCatSectionLinkList.get(randomelySelectedCatIndex).click();

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Homepage.ExploreOurProductCategoriesSection.SelectedCategoryPageTitle"),
						10);

		Reporter.log("Verify user redirected to selected category--> '" + strSelectedCategoryName + "' page or not.");
		String strSelectedCategoryPageTitle = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Homepage.ExploreOurProductCategoriesSection.SelectedCategoryPageTitle")),
				"").getText();

		strSelectedCategoryPageTitle = CommonMethods.getStringTrimmingSpaces(strSelectedCategoryPageTitle);

		boolean isSelectedCategoryPagePresent = strSelectedCategoryName.equalsIgnoreCase(strSelectedCategoryPageTitle);

		objSA.assertTrue(isSelectedCategoryPagePresent,
				"Home page --> 'Explore our product categories' section-> select random category-> "
						+ strSelectedCategoryName + " user redirect to perticuler category page");
		objSA.assertAll();
	}

	public static boolean isHomePagePresent() {
		String strhomePageTitle = PropertyLoader.getInstance().getProperty("HomePageTitle");

		boolean ishomePagePresent = CommonMethods.getStringTrimmingSpaces(getInstance().getDriver().getTitle())
				.contains(CommonMethods.getStringTrimmingSpaces(strhomePageTitle));

		if (!ishomePagePresent) {
			ishomePagePresent = CommonMethods.getStringTrimmingSpaces(getInstance().getDriver().getTitle()).contains(
					CommonMethods.getStringTrimmingSpaces(PropertyLoader.getInstance().getProperty("HomePageTitle1")));
		}

		return ishomePagePresent;
	}

	public static void verifyNewUserSectionLoginPagePwdFreeLoginScenarios(int iTestCaseRow) throws Throwable {
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		String actionFlag = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_ActionFlag);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage.NewUserSectionTileXpath")));

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Homepage.NewUserSectionTileXpath"), 10);

		HomePage.click_NewUserSectionSignIn();
		switch (actionFlag) {
		case "USERID":
			LoginAtCheckOutAction.passwordFreeLogin_N24(iTestCaseRow, strTestCase);
			break;
		case "SMS":
			LoginAtCheckOutAction.smsPasswordFreeLogin_N24(iTestCaseRow);
			break;

		}

	}

	public static void RecomCarasouleAddToListRepeatGuestForgotPwdValidation(int iTestCaseRow) throws Throwable {
		int productIndex = 1;

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage_N24.Col_TestCaseName);
		String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_USA);
		String strEmailIdTextFieldXpath = "";

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_CANADA);

		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());
		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, strEmailId, strPassword);

		Thread.sleep(5000);
		boolean isRecommandedCaresoulePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList"), 30);

		Assert.assertTrue(isRecommandedCaresoulePresent, "Home page --> recommanded caresoule present");
		List<WebElement> RecommendedCaresouelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList")));

		int randomelySelectedCaresouelIndex = CommonMethods.getRandomInt(1, RecommendedCaresouelList.size());
		String strCaresouelProductTileXpath = PropertyLoader.getInstance()
				.getProperty("HomePage.RecommendedCaresouel.ProductTileListPre") + randomelySelectedCaresouelIndex
				+ PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouel.ProductTileListPost");
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strCaresouelProductTileXpath));
		List<WebElement> CaresouelProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strCaresouelProductTileXpath));
		int caresouleProductTileCount = CaresouelProductTileList.size();
		if (caresouleProductTileCount != 1) {
			productIndex = 2;
		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.RecommendedCaresouelList"), 10);

		boolean isProductAlreadyAddedToList = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strCaresouelProductTileXpath + "[" + productIndex + "]"
						+ PropertyLoader.getInstance().getProperty(
								"HomePage.RecommendedCaresouel.WishList.AlreadyItemAddedHighlightedHeartIconXpath"),
				5);

		if (isProductAlreadyAddedToList) {

			HomePage.click_RecommendedCaresouelHeartIcon(strCaresouelProductTileXpath, productIndex);
		}

		Thread.sleep(5000);

		HomePage.click_RecommendedCaresouelHeartIcon(strCaresouelProductTileXpath, productIndex);

		if (isTestCaseNameContainsUserLoggedIn) {
			strEmailIdTextFieldXpath = PropertyLoader.getInstance().getProperty("ForgotPassword.EmailIdTextField");
		} else {

			strEmailIdTextFieldXpath = PropertyLoader.getInstance()
					.getProperty("Checkout.ForgotPassword.EmailIdTextField");
		}

		ForgetYourPasswordPage.click_ForgotPaswordLink();
		LoginGecWebPage.enter_EmailIdTextField(strEmailId, strEmailIdTextFieldXpath);
		Thread.sleep(3000);

		Reporter.log("Verify 'No account found' text present or not");
		String strNoAccountFoundValidationMsgXpath = PropertyLoader.getInstance()
				.getProperty("Checkout.WithoutCredentials.ForgotPassword.RepeatGuestValidationMsg");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strNoAccountFoundValidationMsgXpath, 30);
		String strValidatinMsg = CommonMethods
				.getElement(getInstance().getDriver(), By.xpath(strNoAccountFoundValidationMsgXpath), "").getText();

		Reporter.log("Validation message present at web--> " + strValidatinMsg);
		Assert.assertTrue(
				strValidatinMsg.equalsIgnoreCase(PropertyLoader.getInstance()
						.getProperty("Checkout.WithoutCredentials.ForgotPassword.RepeatGuestValidationMsgText")),
				"Home page --> Recommanded carousle --> Add product to list --> Without credentials --> click on 'Forgot password' link --> enter 'repeat guest' email id --> Expected validation msg displayed.");

	}

	public static void navigateThroughQuickAcessLinks(String strOptions, SoftAssert objSA)
			throws ParseException, InterruptedException {
		Reporter.log(" ");
		switch (strOptions) {
		case "ORDERHISTORY":
			HomePage.click_QuickAcessOrderHistory();
			Thread.sleep(1000);
			boolean isOrderHistoryPageDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.HeaderText"), 20);
			objSA.assertTrue(isOrderHistoryPageDisplayed,
					"Home page --> 'Quick Acess' section --> click on 'Order history' link --> User redirected to 'order history page'");
			Reporter.log("Is Order History Page Displayed --> " + isOrderHistoryPageDisplayed);
			break;

		case "VIEWQUOTES":
			HomePage.click_QuickAcessViewQuotes();
			Thread.sleep(1000);
			boolean isRetriveQuotePageDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Quoteretrivepage.HeaderText"), 20);
			objSA.assertTrue(isRetriveQuotePageDisplayed,
					"Home page --> 'Quick Acess' section --> click on 'View quotes' link --> User redirected to 'Retrive quote page'");
			Reporter.log("Is Retrive quote Page Displayed --> " + isRetriveQuotePageDisplayed);
			break;
		case "VIEWLISTS":
			HomePage.click_QuickAcessViewLists();
			Thread.sleep(1000);
			boolean isShoppingListPageDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewListXpath"),
					20);
			objSA.assertTrue(isShoppingListPageDisplayed,
					"Home page --> 'Quick Acess' section --> click on 'View lists' link --> User redirected to 'Shopping list page'");
			Reporter.log("Is Shopping list Page Displayed --> " + isShoppingListPageDisplayed);
			break;

		case "WRITEAREVIEW":
			HomePage.click_QuiickAcessWriteAReview();
			Thread.sleep(1000);
			boolean isWriteAProductReviewsPageDisplayed = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountManagemantPage.WriteAReviewPage.HeadrText"), 20);
			objSA.assertTrue(isWriteAProductReviewsPageDisplayed,
					"Home page --> 'Quick Acess' section --> click on 'Write a review' link --> User redirected to 'Write product reviews page'");
			Reporter.log("Is Write a review page Displayed --> " + isWriteAProductReviewsPageDisplayed);
			break;

		}
		Reporter.log("");
	}

	public static void navigateThroughQuickAcessSection(int iTestCaseRow) throws Throwable {
		try {
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantHomePage_N24.Col_SearchKey_PROD_USA);

			String[] arraySearchElements = {};
			SoftAssert objSA = new SoftAssert();
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantHomePage_N24.Col_SearchKey_PROD_CANADA);
			}

			LoginGecWebAction.completeSignIn(strEmailId, strPassword);
			arraySearchElements = strItemKeyList.split(",");
			int SearchCount = arraySearchElements.length;
			for (int i = 0; i < SearchCount; i++) {
				String strLink = arraySearchElements[i];
				navigateThroughQuickAcessLinks(strLink, objSA);
				getInstance().getDriver().navigate().back();
			}

			objSA.assertAll();
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}

	public static void verifyTrackOrderFunctionality(int iTestCaseRow) throws Throwable {
		// ArrayList<String> OrderNumberList = new ArrayList<String>();
		try {

			String strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Zip_PROD_USA);
			String strOrderNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantHomePage_N24.Col_SearchKey_PROD_USA);

			SoftAssert objSA = new SoftAssert();
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {

				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Zip_UAT_USA);
				strOrderNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Zip_UAT_CANADA);
				strOrderNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Zip_QA_USA);
				strOrderNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Zip_QA_CANADA);
				strOrderNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Zip_PROD_CANADA);
				strOrderNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantHomePage_N24.Col_SearchKey_PROD_CANADA);
			}

			HomePage.click_TrackOrder();
			HomePage.enter_OrderOrPONumber(strOrderNumber);
			HomePage.enter_BillToOrShipToZipCode(strZipCode);
			HomePage.click_FindMyOrder();
			String strOrderNumberXpath = PropertyLoader.getInstance()
					.getProperty("HomePage.TrackOrder.OrderDetails.OrderNumber");
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strOrderNumberXpath, 20);
			String strOrderDetailsOrderNum = CommonMethods
					.getElement(getInstance().getDriver(), By.xpath(strOrderNumberXpath), "OrderNumber").getText();

			Reporter.log("Order details --> Order number --> " + strOrderDetailsOrderNum);
			objSA.assertTrue(strOrderNumber.equalsIgnoreCase(strOrderDetailsOrderNum), "Order number --> 'Search' --> "
					+ strOrderNumber + " At web --> " + strOrderDetailsOrderNum + " match");
			String strShippingAddressZipCode = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("HomePage.TrackOrder.OrderDetails.ShippingAddress.Zip")),
					"ShippingAddressZipCode").getText();
			strShippingAddressZipCode = CommonMethods.getStringTrimmingSpaces(strShippingAddressZipCode);
			Reporter.log("Order details --> Shipping address zipcode --> " + strShippingAddressZipCode);
			boolean isShippingAddressZipCodeMatch = strShippingAddressZipCode.equalsIgnoreCase(strZipCode);

			String strBillingAddressZipCode = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("HomePage.TrackOrder.OrderDetails.BillingAddress.Zip")),
					"BillingAddressZipCode").getText();
			strBillingAddressZipCode = CommonMethods.getStringTrimmingSpaces(strBillingAddressZipCode);
			Reporter.log("Order details --> Billing address zipcode --> " + strShippingAddressZipCode);
			boolean isBillingAddressZipCodeMatch = strBillingAddressZipCode.equalsIgnoreCase(strZipCode);
			objSA.assertTrue(isShippingAddressZipCodeMatch || isBillingAddressZipCodeMatch,
					"ZipCode --> 'Search' --> " + strZipCode + " At web Shipping address --> "
							+ strShippingAddressZipCode + "  Billing address --> " + strBillingAddressZipCode
							+ " match");

			HomePage.click_TrackOrderDetailsDownload();
			Thread.sleep(2000);
			Reporter.log("Verify order details page --> Download functionality ..");
			// OrderNumberList.add(strOrderDetailsOrderNum);
			// CommonMethods.verifyDownloadedFileAtLocation(strOrderDetailsOrderNum,
			// "." + "pdf");
			// CommonMethods.verifyDownloadedFileAtLocation_New(OrderNumberList,
			// "." + "pdf", 60, 5);
			CommonMethods.verifyDownloadedFileAtLocation_New(strOrderDetailsOrderNum, "." + "pdf", 60, 5);
			objSA.assertAll();
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}

	public static void verifyChatbotFunctionality(int iTestCaseRow) throws Throwable {
		try {
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantHomePage_N24.Col_SearchKey_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantHomePage_N24.Col_SearchKey_PROD_CANADA);
			}

			LoginGecWebAction.completeSignIn(strEmailId, strPassword);

			// getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("ChatBotFrameId"));
			HomePage.click_WeAreOnline();
			HomePage.click_BeginConversation();
			HomePage.click_ChatBotOrderStatus();
			HomePage.click_ChatBotOrderNumber();
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}

	}
}

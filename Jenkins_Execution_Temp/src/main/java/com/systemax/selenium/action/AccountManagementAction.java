package com.systemax.selenium.action;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantAccountManagement;
import com.systemax.selenium.constants.ConstantAccountManagement_N24;
import com.systemax.selenium.constants.ConstantChangePassword;
import com.systemax.selenium.constants.ConstantChangePassword_N24;
import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantVerifyAddToCartFunctionality;
import com.systemax.selenium.page.AccountManagementPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.OrderHistorySearchPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class AccountManagementAction extends BaseClass {


	/** The methodeName. */
	// private static String methodeName = "";
	private static final Logger log = LogManager.getLogger(CompleteOrderAction.class.getName());

	public static void AddAddressAdmin(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		SoftAssert objSA = new SoftAssert();
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
		}

		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);
		// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_PaymentType);
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		// String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		String strAccNum = AccountManagementPage.get_AccountNumberText().getText();
		System.out.println("Post Login Account Exist  " + strAccNum);
		Reporter.log("Post Login Account Exist  " + strAccNum);

		Thread.sleep(1000);
		// boolean isAccountNumberExist = !strAccNum.isEmpty();

		// Assert.assertTrue(isAccountNumberExist, "Post Login Account Exist=> "
		// + strAccNum);

		AccountManagementPage.click_ShippingAddressLink();
		AccountManagementPage.click_NewAddressLink();

		CompleteOrderAction.AddNewAddressDetails(iTestCaseRow);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.AddressaddConformationMsg"), 10);
		boolean isAddressAddConformationMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.AddressaddConformationMsg")));

		objSA.assertTrue(isAddressAddConformationMsgPresent, "Address added conformation message should be display");

		objSA.assertAll();
		System.out.println("Address Added...");

	}

	public static void AddAddressAdmin_N24(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		@SuppressWarnings("unused")
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		String strCarrierName = "";
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}

		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Extension);

		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetAsDefaultAddress));
		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);
		// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_PaymentType);
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		// String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		String strAccNum = AccountManagementPage.get_AccountNumberText().getText();
		System.out.println("Post Login Account Exist  " + strAccNum);
		Reporter.log("Post Login Account Exist  " + strAccNum);

		Thread.sleep(1000);
		// boolean isAccountNumberExist = !strAccNum.isEmpty();

		// Assert.assertTrue(isAccountNumberExist, "Post Login Account Exist=> "
		// + strAccNum);

		AccountManagementPage.click_ShippingAddressLink();
		AccountManagementPage.click_NewAddressLink();
		CompleteOrderAction.AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName,
				strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension, isUseSugguestedButtonClick,
				flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName, "", "");

		// CompleteOrderAction.AddNewAddressDetails(iTestCaseRow);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.AddressaddConformationMsg"), 10);
		boolean isAddressAddConformationMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.AddressaddConformationMsg")));

		objSA.assertTrue(isAddressAddConformationMsgPresent, "Address added conformation message should be display");

		objSA.assertAll();
		System.out.println("Address Added...");

	}

	public static void ChangePassword_Old(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

		if (!ConstantMain.Is_CA_Locale) {
			System.out.println("");
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		}

		LoginGecWebAction.completeSignIn(userName, password);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_AccountDetailsLink();

		String appendtoPass = PropertyLoader.getInstance().getProperty("ChangePassword_UpdatedCurrentPassword");

		String newPassword = password + appendtoPass;

		System.out.println("<------------ newPassword " + newPassword);

		changPasswardFunction(password, newPassword);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();

		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, newPassword);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_AccountDetailsLink();

		changPasswardFunction(newPassword, password);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();

		// userLogout(driver);

	}

	public static void ChangePassword(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantChangePassword.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantChangePassword.Col_Password);
		String newPasswordStart = ExcelUtils.getCellData(iTestCaseRow,
				ConstantChangePassword.Col_NewPasswordStartingText);
		if (!ConstantMain.Is_CA_Locale) {
			System.out.println("");
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantChangePassword.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantChangePassword.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantChangePassword.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantChangePassword.Col_Password_QA_CA);

		}

		LoginGecWebAction.completeSignIn(userName, password);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_AccountDetailsLink();

		CommonMethods.getCurrentMonthDayYear();
		String currentYear = String.valueOf(CommonMethods.currentYear);
		currentYear = currentYear.substring(2);
		String newPassword = newPasswordStart + CommonMethods.getPlaneRandomString(3)
				+ String.valueOf(CommonMethods.currentDate) + String.valueOf(CommonMethods.currentMonth) + currentYear;

		System.out.println("<------------ newPassword " + newPassword);

		changPasswardFunction(password, newPassword);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		Reporter.log("Login with new password--> verify user able to login or not");
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, newPassword);

		ExcelUtils.addNewPasswordInExcel(newPassword, iTestCaseRow);

		boolean isLoginPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 5);

		Assert.assertFalse(isLoginPagePresent, "User change password -> logout-> login => User unable to login");

		// ** 'Change password' functionality changes old password is not set as
		// default password now so commented below code by sandesh 26 dec 2023

		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		//
		// AccountManagementPage.click_AccountDetailsLink();
		//
		// changPasswardFunction(newPassword, password);
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		// LoginGecWebPage.hover_LoginMyAccountCommonButton();
		//
		// LoginGecWebPage.click_SignoutButton();

		// userLogout(driver);

	}

	public static void changPasswardFunction(String oldPass, String NewPass)
			throws InterruptedException, ParseException {
		AccountManagementPage.enter_CurrentPassword(oldPass);
		AccountManagementPage.enter_NewPassword(NewPass);
		AccountManagementPage.enter_ReEnterPassword(NewPass);

		Thread.sleep(1000);
		AccountManagementPage.click_saveDetailsButton();
	}

	public static void AddCreditCard(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
		}
		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);
		// String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_PaymentOptionLink();

		// AccountManagementPage.click_NewCreditCardLink();

		// CompleteOrderPage.AddCreditCard(iTestCaseRow, true);
		CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

		// CompleteOrderAction.AddCreditCard(iTestCaseRow, true, "ADDCC");

		System.out.println("Credit Card Added...");
	}

	public static void AddCreditCard_N24(int iTestCaseRow) throws Throwable {
		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		@SuppressWarnings("unused")
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}

		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardName);
		String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CVC);
		String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Month);
		String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Year);
		String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardNumber);
		boolean isSameAsShipping = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isSameAsShipping));
		boolean flagSetCCForFutureUse = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetCCForFutureUse));
		boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetDefaultPaymentMethod));
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);
		// String ItemKeyList = CommonMethods.getInputDataString();
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_PaymentType);
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_PaymentOptionLink();

		// AccountManagementPage.click_NewCreditCardLink();

		// CompleteOrderPage.AddCreditCard(iTestCaseRow, true);
		CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
				strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
				flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

		// CompleteOrderAction.AddCreditCard(iTestCaseRow, true, "ADDCC");

		System.out.println("Credit Card Added...");
	}

	public static void NavigateToAccountAdminPages2(String strOptions) throws Throwable {

		LoginGecWebPage.hover_LoginMyAccountCommonButton();
		Thread.sleep(1000);

		System.out.println("strOptions =>" + strOptions);

		switch (strOptions) {
		case "MYAACCOUNT":

			AccountManagementPage.click_MyAccountLink();
			break;
		case "MYORDERS":

			AccountManagementPage.click_MyOrdersLink();
			break;
		case "SHOPPING_LISTS":

			AccountManagementPage.click_ShoppingListLink();

			break;

		case "INVOICES":
			AccountManagementPage.click_InvoicesLink();
			break;

		case "ALERTS":
			break;

		case "QUOTES":
			AccountManagementPage.click_QuotesLink();
			break;

		case "QUOTES_ISSUED":
			break;

		case "SIGNOUT":

			userLogout(getInstance().getDriver());
			break;
		}
	}

	public static void NavigateToAccountAdminPages(String strOptions) throws Throwable {

		LoginGecWebPage.hover_LoginMyAccountCommonButton();
		Thread.sleep(1000);

		System.out.println("strOptions =>" + strOptions);

		switch (strOptions) {
		case "MYAACCOUNT":

			AccountManagementPage.click_MyAccountLink();
			break;
		case "MYORDERS":

			AccountManagementPage.click_MyOrdersLink();
			break;
		case "SHOPPING_LISTS":

			AccountManagementPage.click_ShoppingListLink();

			break;

		case "BROWSE_HISTORY":

			AccountManagementPage.click_BrowseHistoryLink();

			break;

		case "INVOICES":
			AccountManagementPage.click_InvoicesLink();
			break;

		case "ALERTS":
			break;

		case "QUOTES":
			AccountManagementPage.click_QuotesLink();
			break;

		case "QUOTES_ISSUED":
			break;

		case "SIGNOUT":

			userLogout(getInstance().getDriver());
			break;
		}
	}

	public static void NavigateToLeftSideManuAccountAdminPages(String strOptions) throws Throwable {

		LoginGecWebPage.click_LoginMyAccountCommonButton();

		Thread.sleep(1000);

		System.out.println("strOptions =>" + strOptions);

		switch (strOptions) {
		case "OVERVIEW":
			AccountManagementPage.click_OverviewLink();
			break;
		case "ACCOUNT_DETAILS":
			AccountManagementPage.click_AccountDetailsLink();
			break;

		case "PAYMENT_OPTIONS":
			AccountManagementPage.click_PaymentOptionLink();
			;
			break;

		case "SHIPPING_ADDRESS":
			AccountManagementPage.click_ShippingAddressLink();
			break;

		case "COMMUNICATION_PREFERENCES":
			AccountManagementPage.click_CommunicationAndPrivacyLink();
			break;

		case "VIEW_ACCOUNT_ACTIVITY":
			AccountManagementPage.click_ViewAccountActivityLink();
			break;

		case "USERROLES_SPENDINGLIMITS":
			AccountManagementPage.click_UserRolesSpendingLimitsLink();
			break;

		case "SAVINGS_&_REPORTS":
			AccountManagementPage.click_SavingsAndReportsLink();
			break;

		case "ORDER_HISTORY":
			AccountManagementPage.click_OrderHistoryLink();
			break;

		case "ORDERS_AWAITING_APPROVAL":
			AccountManagementPage.click_OrderAwaitingApprovalLink();
			break;

		case "AUTO_REORDER":
			AccountManagementPage.click_AutoReorderLink();
			break;

		case "ONLINE_RETURNS":
			AccountManagementPage.click_OnlineReturnsLink();
			break;
		case "RETURN_STATUS":
			AccountManagementPage.click_ReturnStatusLink();
			break;

		case "SHOPPING_LISTS":

			AccountManagementPage.click_LeftMenuShoppingListLink();

			break;

		case "INVOICES":
			AccountManagementPage.click_LeftMenuInvoicesLink();
			break;

		case "RETRIVE_QUOTES":
			AccountManagementPage.click_RetriveQuotesLink();
			break;

		case "RETRIVE_SHARED_CARTS":
			AccountManagementPage.click_RetriveSharedCartsLink();
			break;

		case "WRITE_PRODUCT_REVIEWS":
			AccountManagementPage.click_WriteProductReviewLink();
			break;

		case "SAVED_ARTICLES":
			AccountManagementPage.click_SavedArticlesLink();
			break;

		}
	}

	public static void userLogout(WebDriver driver) throws Throwable {
		try {
			Reporter.log(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.logoutloggedinuser"));
			// if user is log in then logout that user
			// driver.navigate().refresh();
			driver
					.findElement(By.xpath(PropertyLoader.getInstance().getProperty("HomePage_headerlogo_xpath")))
					.click();

			if (CommonMethods.isElementPresent(driver, By.linkText("Log Out"))) {
				driver.findElement(By.linkText("Log Out")).click();
				CommonMethods.waitForPageLoaded(driver);
			}
			// }
		} catch (Throwable e) {
			Log.error(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.logouterror"));
			// logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.logouterror"));
			Assert.fail();
		}
	}

	public static void manageCreditCards(int iTestCaseRow, String strActionFlag) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
		String addressType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_PaymentOptionLink();

		String strList = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath");
		String StrPre = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre");
		String strPost = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost");
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strList, 30);

		List<WebElement> allTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strList));
		if (allTilesList.isEmpty()) {
			Reporter.log(
					"<--- 'No Credit card' present to perform different operations first 'Add credit card' into account -->");
			Reporter.log(" ");
			Reporter.log("<----- Start -----> ");
			for (int i = 1; i <= 2; i++) {
				Reporter.log(" ");
				Reporter.log("<----- " + i + ") card -----> ");
				CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			}
			Reporter.log("<----- End -----> ");
		}
		Reporter.log(" ");
		String strSingleCCName = AccountManagementPage.getRandomCardHolderName(strList, StrPre, strPost);
		String strInteractedCreditCardNameAtAccMgmt = "";
		System.out.println("strActionFlag =>" + strActionFlag);
		switch (strActionFlag) {
		case "DELETESINGLE":
			strInteractedCreditCardNameAtAccMgmt = InteractPaymentOptionsRecords(iTestCaseRow, strActionFlag,
					strSingleCCName);
			break;

		case "DELETESINGLE_VERIFY_CC_AT_CHECKOUT":
			strInteractedCreditCardNameAtAccMgmt = InteractPaymentOptionsRecords(iTestCaseRow, "DELETESINGLE",
					strSingleCCName);

			CommonMethods.addSingleItemAndNavigateToCheckoutPage();
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			VerifyDeletedCreditCard_At_CheckoutPage(strInteractedCreditCardNameAtAccMgmt);

			break;

		case "EDITSINGLE":
			strInteractedCreditCardNameAtAccMgmt = InteractPaymentOptionsRecords(iTestCaseRow, strActionFlag,
					strSingleCCName);
			break;

		case "EDITSINGLE_VERIFY_CC_AT_CHECKOUT":
			strInteractedCreditCardNameAtAccMgmt = InteractPaymentOptionsRecords(iTestCaseRow, "EDITSINGLE",
					strSingleCCName);

			System.out.println("strInteractedCreditCardNameAtAccMgmt--> " + strInteractedCreditCardNameAtAccMgmt);
			CommonMethods.addSingleItemAndNavigateToCheckoutPage();
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			VerifyEditedCreditCard_At_CheckoutPage(strInteractedCreditCardNameAtAccMgmt);

			break;

		case "DELETEALL":
			InteractPaymentOptionsRecords(iTestCaseRow, strActionFlag, "ALL");
			break;
		}
	}

	public static void manageCreditCards_N24(int iTestCaseRow) throws Throwable {
		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		@SuppressWarnings("unused")
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		String strCarrierName = "";
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}
		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_AddressType);
		String strActionFlag = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_PaymentType);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Extension);
		String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardName);
		String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CVC);
		String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Month);
		String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Year);
		String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardNumber);

		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetAsDefaultAddress));
		boolean isSameAsShipping = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isSameAsShipping));
		boolean flagSetCCForFutureUse = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetCCForFutureUse));
		boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetDefaultPaymentMethod));
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_PaymentOptionLink();

		String strList = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath");
		String StrPre = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre");
		String strPost = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost");
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strList, 30);

		List<WebElement> allTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strList));
		if (allTilesList.isEmpty()) {
			Reporter.log(
					"<--- 'No Credit card' present to perform different operations first 'Add credit card' into account -->");
			Reporter.log(" ");
			Reporter.log("<----- Start -----> ");
			for (int i = 1; i <= 2; i++) {
				Reporter.log(" ");
				Reporter.log("<----- " + i + ") card -----> ");
				// CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
				AccountManagementPage.click_NewCreditCardLink();
				CompleteOrderAction.AddCreditCard_NS24V2(strTestCase, "ADD", inputCardType, strCardHolderName,
						strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
						flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			}
			Reporter.log("<----- End -----> ");
		}
		Reporter.log(" ");
		String strSingleCCName = AccountManagementPage.getRandomCardHolderName(strList, StrPre, strPost);
		String strInteractedCreditCardNameAtAccMgmt = "";
		System.out.println("strActionFlag =>" + strActionFlag);
		switch (strActionFlag) {
		case "DELETESINGLE":
			// strInteractedCreditCardNameAtAccMgmt =
			// InteractPaymentOptionsRecords(iTestCaseRow, strActionFlag,
			// strSingleCCName);

			strInteractedCreditCardNameAtAccMgmt = InteractPaymentOptionsRecords_N24(strTestCase, strActionFlag,
					strSingleCCName, strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode,
					isSameAsShipping, flagSetCCForFutureUse, flagSetDefaultPaymentMethod);
			break;

		case "DELETESINGLE_VERIFY_CC_AT_CHECKOUT":
			// strInteractedCreditCardNameAtAccMgmt =
			// InteractPaymentOptionsRecords(strTestCase, strActionFlag,
			// strSingleCCName);

			strInteractedCreditCardNameAtAccMgmt = InteractPaymentOptionsRecords_N24(strTestCase, strActionFlag,
					strSingleCCName, strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode,
					isSameAsShipping, flagSetCCForFutureUse, flagSetDefaultPaymentMethod);

			CommonMethods.addSingleItemAndNavigateToCheckoutPage();
			// CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");
			VerifyDeletedCreditCard_At_CheckoutPage(strInteractedCreditCardNameAtAccMgmt);

			break;

		case "EDITSINGLE":
			// strInteractedCreditCardNameAtAccMgmt =
			// InteractPaymentOptionsRecords(iTestCaseRow, strActionFlag,
			// strSingleCCName);

			strInteractedCreditCardNameAtAccMgmt = InteractPaymentOptionsRecords_N24(strTestCase, strActionFlag,
					strSingleCCName, strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode,
					isSameAsShipping, flagSetCCForFutureUse, flagSetDefaultPaymentMethod);
			break;

		case "EDITSINGLE_VERIFY_CC_AT_CHECKOUT":
			// strInteractedCreditCardNameAtAccMgmt =
			// InteractPaymentOptionsRecords(iTestCaseRow, "EDITSINGLE",
			// strSingleCCName);

			strInteractedCreditCardNameAtAccMgmt = InteractPaymentOptionsRecords_N24(strTestCase, strActionFlag,
					strSingleCCName, strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode,
					isSameAsShipping, flagSetCCForFutureUse, flagSetDefaultPaymentMethod);

			System.out.println("strInteractedCreditCardNameAtAccMgmt--> " + strInteractedCreditCardNameAtAccMgmt);
			CommonMethods.addSingleItemAndNavigateToCheckoutPage();
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			VerifyEditedCreditCard_At_CheckoutPage(strInteractedCreditCardNameAtAccMgmt);

			break;

		case "DELETEALL":
			// InteractPaymentOptionsRecords(iTestCaseRow, strActionFlag,
			// "ALL");

			InteractPaymentOptionsRecords_N24(strTestCase, strActionFlag, "ALL", strAddressLine1, strAddressLine2,
					strCVC, strMonth, strYear, strZipcode, isSameAsShipping, flagSetCCForFutureUse,
					flagSetDefaultPaymentMethod);
			break;
		}
	}

	public static void manageShippingAddresses(int iTestCaseRow, String strActionFlag) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);

		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
		}

		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);
		// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_PaymentType);
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);
		// String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_ShippingAddressLink();

		// AccountManagementPage.click_NewAddressLink();
		Thread.sleep(5000);
		String strList = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpath");
		String StrPre = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPre");
		String strPost = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPost");

		List<WebElement> allTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strList));
		if (allTilesList.isEmpty()) {
			Reporter.log(
					"<--- 'No Credit card' present to perform different operations first 'Add credit card' into account -->");
			Reporter.log(" ");
			Reporter.log("<----- Start -----> ");
			for (int i = 1; i <= 2; i++) {
				Reporter.log(" ");
				Reporter.log("<----- " + i + ") Address -----> ");
				AccountManagementPage.click_NewAddressLink();
				CompleteOrderAction.AddNewAddressDetails(iTestCaseRow);
			}
			Reporter.log("<----- End -----> ");
		}
		Reporter.log(" ");

		String strSingleAddressExistingName = AccountManagementPage.getRandomShippingAddressHolderName(strList, StrPre,
				strPost);
		String strInteractedAddressAtAccMgmt = "";

		System.out.println("strActionFlag=>" + strActionFlag);
		switch (strActionFlag) {
		case "DELETESINGLE":
			strInteractedAddressAtAccMgmt = InteractShippingAddressRecords(iTestCaseRow, strActionFlag,
					strSingleAddressExistingName, false);
			break;

		case "DELETESINGLE_VERIFY_ADDRESS_AT_CHECKOUT":
			strInteractedAddressAtAccMgmt = InteractShippingAddressRecords(iTestCaseRow, "DELETESINGLE",
					strSingleAddressExistingName, false);

			strInteractedAddressAtAccMgmt = strInteractedAddressAtAccMgmt.substring(0,
					strInteractedAddressAtAccMgmt.lastIndexOf(","));

			CommonMethods.addSingleItemAndNavigateToCheckoutPage();
			VerifyDeletedAddress_At_CheckoutPage(strInteractedAddressAtAccMgmt);

			break;
		case "EDITSINGLE":
			strInteractedAddressAtAccMgmt = InteractShippingAddressRecords(iTestCaseRow, strActionFlag,
					strSingleAddressExistingName, false);
			break;

		case "EDITSINGLE_VERIFY_ADDRESS_AT_CHECKOUT":
			strInteractedAddressAtAccMgmt = InteractShippingAddressRecords(iTestCaseRow, "EDITSINGLE",
					strSingleAddressExistingName, false);
			CommonMethods.addSingleItemAndNavigateToCheckoutPage();
			strInteractedAddressAtAccMgmt = strInteractedAddressAtAccMgmt.substring(0,
					strInteractedAddressAtAccMgmt.lastIndexOf(","));
			VerifyEditedAddress_At_CheckoutPage(strInteractedAddressAtAccMgmt);
			break;

		case "ALLDELETE":
			InteractShippingAddressRecords(iTestCaseRow, strActionFlag, "ALL", true);
			break;
		}
	}

	public static void manageShippingAddresses_N24(int iTestCaseRow) throws Throwable {
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		@SuppressWarnings("unused")
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		String strCarrierName = "";
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}
		String strActionFlag = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_AddressType);
		// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantAccountManagement_N24.Col_PaymentType);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Extension);

		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetAsDefaultAddress));

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_ShippingAddressLink();

		// AccountManagementPage.click_NewAddressLink();
		Thread.sleep(5000);
		String strList = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpath");
		String StrPre = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPre");
		String strPost = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPost");

		List<WebElement> allTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strList));
		if (allTilesList.isEmpty()) {
			Reporter.log(
					"<--- 'No Address' present to perform different operations first 'Add address' into account -->");
			Reporter.log(" ");
			Reporter.log("<----- Start -----> ");
			for (int i = 1; i <= 2; i++) {
				Reporter.log(" ");
				Reporter.log("<----- " + i + ") Address -----> ");
				AccountManagementPage.click_NewAddressLink();
				// CompleteOrderAction.AddNewAddressDetails(iTestCaseRow);

				CompleteOrderAction.AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName,
						strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
						isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
						strCarrierName, "", "");
			}
			Reporter.log("<----- End -----> ");
		}
		Reporter.log(" ");

		String strSingleAddressExistingName = AccountManagementPage.getRandomShippingAddressHolderName(strList, StrPre,
				strPost);

		System.out.println("strSingleAddressExistingName --> " + strSingleAddressExistingName);
		String strInteractedAddressAtAccMgmt = "";

		System.out.println("strActionFlag=>" + strActionFlag);
		switch (strActionFlag) {
		case "DELETESINGLE":
			// strInteractedAddressAtAccMgmt =
			// InteractShippingAddressRecords_N24(strTestCase, strActionFlag,
			// strSingleAddressExistingName, false);

			strInteractedAddressAtAccMgmt = InteractShippingAddressRecords_N24(strTestCase, strActionFlag,
					strSingleAddressExistingName, false, strFirstName, strLastName, strCompanyName, strAddressLine1,
					strAddressLine2, strZipcode, strPhoneNumber, strExtension, strCarrierName,
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			break;

		case "DELETESINGLE_VERIFY_ADDRESS_AT_CHECKOUT":
			strInteractedAddressAtAccMgmt = InteractShippingAddressRecords_N24(strTestCase, strActionFlag,
					strSingleAddressExistingName, false, strFirstName, strLastName, strCompanyName, strAddressLine1,
					strAddressLine2, strZipcode, strPhoneNumber, strExtension, strCarrierName,
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress);

			strInteractedAddressAtAccMgmt = strInteractedAddressAtAccMgmt.substring(0,
					strInteractedAddressAtAccMgmt.lastIndexOf(","));

			CommonMethods.addSingleItemAndNavigateToCheckoutPage();
			VerifyDeletedAddress_At_CheckoutPage(strInteractedAddressAtAccMgmt);

			break;
		case "EDITSINGLE":
			// strInteractedAddressAtAccMgmt =
			// InteractShippingAddressRecords_N24(iTestCaseRow, strActionFlag,
			// strSingleAddressExistingName, false);

			strInteractedAddressAtAccMgmt = InteractShippingAddressRecords_N24(strTestCase, strActionFlag,
					strSingleAddressExistingName, false, strFirstName, strLastName, strCompanyName, strAddressLine1,
					strAddressLine2, strZipcode, strPhoneNumber, strExtension, strCarrierName,
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			break;

		case "EDITSINGLE_VERIFY_ADDRESS_AT_CHECKOUT":
			// strInteractedAddressAtAccMgmt =
			// InteractShippingAddressRecords_N24(iTestCaseRow, "EDITSINGLE",
			// strSingleAddressExistingName, false);

			strInteractedAddressAtAccMgmt = InteractShippingAddressRecords_N24(strTestCase, strActionFlag,
					strSingleAddressExistingName, false, strFirstName, strLastName, strCompanyName, strAddressLine1,
					strAddressLine2, strZipcode, strPhoneNumber, strExtension, strCarrierName,
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			CommonMethods.addSingleItemAndNavigateToCheckoutPage();
			strInteractedAddressAtAccMgmt = strInteractedAddressAtAccMgmt.substring(0,
					strInteractedAddressAtAccMgmt.lastIndexOf(","));
			VerifyEditedAddress_At_CheckoutPage(strInteractedAddressAtAccMgmt);
			break;

		case "ALLDELETE":
			// InteractShippingAddressRecords(iTestCaseRow, strActionFlag,
			// "ALL", true);

			strInteractedAddressAtAccMgmt = InteractShippingAddressRecords_N24(strTestCase, strActionFlag, "ALL", false,
					strFirstName, strLastName, strCompanyName, strAddressLine1, strAddressLine2, strZipcode,
					strPhoneNumber, strExtension, strCarrierName, isUseSugguestedButtonClick,
					flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			break;
		}
	}

	public static void VerifyDeletedAddress_At_CheckoutPage(String strDelectedAddressAtAccMgmt) throws Throwable {

		Reporter.log(" Verifying... Account mgmt-> Deleted address holdername-> '" + strDelectedAddressAtAccMgmt
				+ "'  with checkout Page ...");
		SoftAssert objSA = new SoftAssert();

		String defaultAddressGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid");

		String AdddressSectionXpath = PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddressSection");

		Thread.sleep(5000);
		boolean isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + defaultAddressGridXpath, 20);
		boolean isAdddressSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + AdddressSectionXpath, 5);
		Assert.assertTrue(isDefaultAddressGridPresent || isAdddressSectionPresent,
				"Checkout page' Default address grid present");
		if (isDefaultAddressGridPresent) {
			String strCheckoutAddressHolderNameFull = CompleteOrderPage
					.get_DefaultAddressHolderName(defaultAddressGridXpath).getText();

			strCheckoutAddressHolderNameFull = strCheckoutAddressHolderNameFull.substring(0,
					strCheckoutAddressHolderNameFull.lastIndexOf(",") - 1);

			boolean isDefaultAddressNameNotMatched = !strCheckoutAddressHolderNameFull
					.contains(strDelectedAddressAtAccMgmt);

			Reporter.log(" Verifying....  Account mgmt-> Deleted address holdername-> '" + strDelectedAddressAtAccMgmt
					+ "'  with checkout-> default address-> Address holdername-> '" + strCheckoutAddressHolderNameFull
					+ "' ");

			objSA.assertTrue(isDefaultAddressNameNotMatched,
					"Account mgmt-> Deleted address->  checkout-> default address-> AddressName-> "
							+ strCheckoutAddressHolderNameFull + " Not match");

			objSA.assertTrue(isDefaultAddressNameNotMatched,
					"Account mgmt-> Deleted address->  checkout-> default address-> AddressHolderName-> "
							+ strDelectedAddressAtAccMgmt + "' ");
			objSA.assertAll();
		} else {
			Reporter.log(
					"At 'Shipping address page' only one address present which is deleted -->  verify 'add address' section populated at 'complete order page' or not");

			Assert.assertTrue(isAdddressSectionPresent,
					"At 'Shipping address page' only one address present which is deleted --> At 'complete order page' --> add address section populeted.");
			Reporter.log("'complete order page' --> add address section populeted.");
		}

	}

	public static void VerifyDeletedCreditCard_At_CheckoutPage(String strDelectedCreditCardAtAccMgmt) throws Throwable {

		Reporter.log(" Verifying....  Account mgmt-> Delete CreditCard-> '" + strDelectedCreditCardAtAccMgmt
				+ "'  with checkout page");
		SoftAssert objSA = new SoftAssert();
		String defaultCreditCardGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.CardHolderName");

		Thread.sleep(5000);

		boolean isAddCardSectionExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 5);

		boolean isChangeCardLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink"), 10);
		boolean isDefaultCreditCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + defaultCreditCardGridXpath, 10);
		if (isAddCardSectionExist || !isDefaultCreditCardGridPresent) {
			Reporter.log(
					"Only single Credit card present in account which is deleted, At Complete order page 'Add card' section is populated..");
		} else {
			if (isChangeCardLinkExist) {
				String strCCGridListXpath = PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.CCGridList");
				Thread.sleep(3000);
				CompleteOrderPage.click_PaymentDetailsChangeCardLink();

				List<WebElement> CCGridList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strCCGridListXpath));

				for (int i = 1; i <= CCGridList.size(); i++) {
					String strCCHolderName = CommonMethods
							.getStringTrimmingSpaces(CompleteOrderPage.get_ChangeCCSectionCCHolderName(i).getText());
					System.out.println("strCCHolderName--> " + strCCHolderName);
					boolean isCCHolderNameMatch = strCCHolderName
							.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(strDelectedCreditCardAtAccMgmt));
					if (isCCHolderNameMatch) {

						CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
								"deleteccataccountmgmtverifyatchangecc");
					}
					objSA.assertFalse(isCCHolderNameMatch,
							"CC holder name--> Deleted from 'Account managemant'--> " + strDelectedCreditCardAtAccMgmt
									+ " 'Checkout change CC section'--> " + strCCHolderName + " match");
				}
			} else {

				Assert.assertTrue(isDefaultCreditCardGridPresent, ",Checkout page' Default CC grid present");

				String strCheckoutCreditCardHolderNameFull = CommonMethods
						.getStringTrimmingSpaces(CompleteOrderPage.get_DefaultCCHolderName().getText());

				boolean isDefaultCreditCardNameMatched = strCheckoutCreditCardHolderNameFull
						.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(strDelectedCreditCardAtAccMgmt));

				Reporter.log(" Verifying....  Account mgmt-> Delete CreditCard-> '" + strDelectedCreditCardAtAccMgmt
						+ "'  with checkout-> default CreditCard-> CreditCard-> '" + strCheckoutCreditCardHolderNameFull
						+ "' ");

				objSA.assertTrue(!isDefaultCreditCardNameMatched,
						"Account mgmt-> Deleted CreditCard->  checkout-> default Creditcard-> strDelectedCreditCardAtAccMgmt-> "
								+ strCheckoutCreditCardHolderNameFull + " Not Found");

				Reporter.log(" Verifying....  Account mgmt-> Deleted CreditCard-> '" + strDelectedCreditCardAtAccMgmt
						+ "'  with checkout-> default CreditCard-> Credit Card-> '"
						+ strCheckoutCreditCardHolderNameFull + "' ");
			}
		}
		objSA.assertAll();
	}

	public static void VerifyEditedAddress_At_CheckoutPage(String strEditedAddressAtAccMgmt) throws Throwable {

		SoftAssert objSA = new SoftAssert();
		String defaultAddressGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid");

		Thread.sleep(5000);
		boolean isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + defaultAddressGridXpath, 20);
		Assert.assertTrue(isDefaultAddressGridPresent, ",Checkout page' Default address grid present");

		String strCheckoutAddressHolderNameFull = CompleteOrderPage
				.get_DefaultAddressHolderName(defaultAddressGridXpath).getText();

		strCheckoutAddressHolderNameFull = strCheckoutAddressHolderNameFull.substring(0,
				strCheckoutAddressHolderNameFull.lastIndexOf(","));

		strCheckoutAddressHolderNameFull = CommonMethods.getStringTrimmingSpaces(strCheckoutAddressHolderNameFull);
		strEditedAddressAtAccMgmt = CommonMethods.getStringTrimmingSpaces(strEditedAddressAtAccMgmt);
		boolean isDefaultAddressNameMatched = strEditedAddressAtAccMgmt
				.equalsIgnoreCase(strCheckoutAddressHolderNameFull);

		Reporter.log(
				" Verifying....   AddressHolder Name-> Account mgmt-> Edited address-> '" + strEditedAddressAtAccMgmt
						+ "'  with checkout-> default address-> '" + strCheckoutAddressHolderNameFull + "' ");

		objSA.assertTrue(isDefaultAddressNameMatched,
				" AddressHolder Name->Account mgmt-> Edited address->" + strEditedAddressAtAccMgmt
						+ " checkout-> default address-> " + strCheckoutAddressHolderNameFull + " matched");

		objSA.assertAll();
	}

	public static void VerifyEditedCreditCard_At_CheckoutPage(String strEditedCreditCardAtAccMgmt) throws Throwable {

		SoftAssert objSA = new SoftAssert();
		String defaultCreditCardGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid.CardHolderName");

		Thread.sleep(5000);
		boolean isDefaultCreditCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + defaultCreditCardGridXpath, 20);
		Assert.assertTrue(isDefaultCreditCardGridPresent, ",Checkout page' Default CC grid present");

		String strCheckoutCreditCardHolderNameFull = CommonMethods
				.getStringTrimmingSpaces(CompleteOrderPage.get_DefaultCCHolderName().getText());

		boolean isDefaultCreditCardNameMatched = strCheckoutCreditCardHolderNameFull
				.contains(strEditedCreditCardAtAccMgmt);

		Reporter.log(" Verifying....  Account mgmt-> Edited CreditCard-> '" + strEditedCreditCardAtAccMgmt
				+ " with checkout-> default CreditCard-> '" + strCheckoutCreditCardHolderNameFull + "' ");

		objSA.assertTrue(isDefaultCreditCardNameMatched,
				"Account mgmt-> Edited CreditCard-> '" + strEditedCreditCardAtAccMgmt
						+ "' checkout->default CreditCard-> '" + strCheckoutCreditCardHolderNameFull + "' matched");

		objSA.assertAll();
	}

	public  String getRandomElementName(String strList, String StrPre, String strPost) {

		List<WebElement> allTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strList));

		String strElementName = "";
		int getRandomAddressNumber = CommonMethods.getRandomInt(1, allTilesList.size());

		String strElementNameXpath = StrPre + "[" + getRandomAddressNumber + "]" + strPost;

		strElementName = AccountManagementPage.get_ShippingAddressNameElement(strElementNameXpath + PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName")).getText();

		return strElementName;

	}

	public static String InteractShippingAddressRecords(int iTestCaseRow, String strShippingAddressHolderNameAction,
			String strShippingAddressHolderNameValue, boolean isPartialDelete) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

		// boolean isTestCaseContainNoDefaultAddress =
		// strTestCase.toLowerCase().contains("NoDefault".toLowerCase());
		Thread.sleep(2000);
		// int addressCount = 0;
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpath"), 3);
		List<WebElement> allAddressTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpath")));

		String strAccMgmtAddressHolderNameReturn = " ";
		int shippingAddressTileCount = allAddressTilesList.size();

		// Assert.assertTrue(!(shippingAddressTileCount < 2), "Addresses " +
		// shippingAddressTileCount
		// + " to delete should be more than 2 in count to maintain balance.");
		// if (!isTestCaseContainNoDefaultAddress) {
		// Assert.assertTrue(!(shippingAddressTileCount < 2), "Addresses " +
		// shippingAddressTileCount
		// + " to delete should be more than 2 in count to maintain balance.");
		// }
		// if (isPartialDelete) {
		// addressCount = 3;
		// }

		for (int i = shippingAddressTileCount; i > 0; i--) {

			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpathPre") + "[" + i + "]"
					+ PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpathPost");

			String strshippingAddressHolderNameXpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPre") + "[" + i
					+ "]" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPost");

			String strshippingAddressHolderName = AccountManagementPage
					.get_ShippingAddressNameElement(strshippingAddressHolderNameXpath).getText();

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(Xpath));
			boolean isDeleteIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(Xpath
					+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath")));

			boolean isEditIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
					Xpath + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")));

			if (strShippingAddressHolderNameAction == "EDITSINGLE") {
				if (strshippingAddressHolderName.equals(strShippingAddressHolderNameValue)) {
					if (isEditIconPresent) {

						AccountManagementPage.click_EditIcon(Xpath);
						Reporter.log("Edited shipping address holder name:=> " + strshippingAddressHolderName);

						// editShippingAddressDetails(iTestCaseRow);

						Map<String, String> addressDetails = CompleteOrderAction.AddNewAddressDetails(iTestCaseRow);
						Thread.sleep(5000);
						String strshippingAddressHolderNameTemp = AccountManagementPage
								.get_ShippingAddressNameElement(PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPre")
										+ "[1]"
										+ PropertyLoader.getInstance().getProperty(
												"AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPost"))
								.getText();

						strAccMgmtAddressHolderNameReturn = strshippingAddressHolderNameTemp;

					} else {
						System.out.println("Edit icon not found ");
					}

				}
			} else if (strShippingAddressHolderNameAction == "DELETESINGLE") {
				if (strshippingAddressHolderName.equals(strShippingAddressHolderNameValue)) {
					if (isDeleteIconPresent) {

						AccountManagementPage.click_DeleteIcon(Xpath);

						String strDeleteConformationButton = PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
						AccountManagementPage
								.click_DeleteShippingAddressConformationButton(strDeleteConformationButton);

						Reporter.log("Deleted shipping address holder name:=> " + strshippingAddressHolderName);
						strAccMgmtAddressHolderNameReturn = strshippingAddressHolderName;
					} else {
						System.out.println("Delete icon not found ");
					}
				}
			} else if (strShippingAddressHolderNameAction == "ALLDELETE"
					&& strShippingAddressHolderNameValue == "ALL") {

				if (isDeleteIconPresent) {

					AccountManagementPage.click_DeleteIcon(Xpath);

					String strDeleteConformationButton = PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
					AccountManagementPage.click_DeleteShippingAddressConformationButton(strDeleteConformationButton);
					System.out.println("Deleted shipping address holder name:" + " " + strshippingAddressHolderName);

				}

			}
		}
		return strAccMgmtAddressHolderNameReturn;
	}

	public static  String InteractShippingAddressRecords_N24(String strTestCase,
			String strShippingAddressHolderNameAction, String strShippingAddressHolderNameValue,
			boolean isPartialDelete, String strFirstName, String strLastName, String strCompanyName,
			String strAddressLine1, String strAddressLine2, String strZipcode, String strPhoneNumber,
			String strExtension, String strCarrierName, boolean isUseSugguestedButtonClick,
			boolean flagAddThisShippAddToMyList, boolean flagSetAsDefaultAddress) throws Throwable {

		// boolean isTestCaseContainNoDefaultAddress =
		// strTestCase.toLowerCase().contains("NoDefault".toLowerCase());
		Thread.sleep(2000);
		// int addressCount = 0;
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpath"), 3);
		List<WebElement> allAddressTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpath")));

		String strAccMgmtAddressHolderNameReturn = " ";
		int shippingAddressTileCount = allAddressTilesList.size();

		// Assert.assertTrue(!(shippingAddressTileCount < 2), "Addresses " +
		// shippingAddressTileCount
		// + " to delete should be more than 2 in count to maintain balance.");
		// if (!isTestCaseContainNoDefaultAddress) {
		// Assert.assertTrue(!(shippingAddressTileCount < 2), "Addresses " +
		// shippingAddressTileCount
		// + " to delete should be more than 2 in count to maintain balance.");
		// }
		// if (isPartialDelete) {
		// addressCount = 3;
		// }

		for (int i = shippingAddressTileCount; i > 0; i--) {

			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpathPre") + "[" + i + "]"
					+ PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpathPost");

			String strshippingAddressHolderNameXpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPre") + "[" + i
					+ "]" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPost");

			String strshippingAddressHolderName = AccountManagementPage
					.get_ShippingAddressNameElement(strshippingAddressHolderNameXpath).getText();

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(Xpath));
			boolean isDeleteIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(Xpath
					+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath")));

			boolean isEditIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
					Xpath + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")));

			if (strShippingAddressHolderNameAction.contains("EDITSINGLE")) {
				if (strshippingAddressHolderName.equals(strShippingAddressHolderNameValue)) {
					if (isEditIconPresent) {

						AccountManagementPage.click_EditIcon(Xpath);
						Reporter.log("Edited shipping address holder name:=> " + strshippingAddressHolderName);

						// editShippingAddressDetails(iTestCaseRow);

						// Map<String, String> addressDetails =
						// CompleteOrderAction.AddNewAddressDetails(iTestCaseRow);
						Map<String, String> addressDetails = CompleteOrderAction.AddNewAddressDetails_NS24V2(
								strTestCase, strFirstName, strLastName, strCompanyName, strAddressLine1,
								strAddressLine2, strZipcode, strPhoneNumber, strExtension, isUseSugguestedButtonClick,
								flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName, "", "");

						Thread.sleep(5000);
						String strshippingAddressHolderNameTemp = AccountManagementPage
								.get_ShippingAddressNameElement(PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPre")
										+ "[1]"
										+ PropertyLoader.getInstance().getProperty(
												"AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpathPost"))
								.getText();

						strAccMgmtAddressHolderNameReturn = strshippingAddressHolderNameTemp;

					} else {
						System.out.println("Edit icon not found ");
					}

				}
			} else if (strShippingAddressHolderNameAction.contains("DELETESINGLE")) {
				if (strshippingAddressHolderName.equals(strShippingAddressHolderNameValue)) {
					if (isDeleteIconPresent) {

						AccountManagementPage.click_DeleteIcon(Xpath);

						String strDeleteConformationButton = PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
						AccountManagementPage
								.click_DeleteShippingAddressConformationButton(strDeleteConformationButton);

						Reporter.log("Deleted shipping address holder name:=> " + strshippingAddressHolderName);
						strAccMgmtAddressHolderNameReturn = strshippingAddressHolderName;
					} else {
						System.out.println("Delete icon not found ");
					}
				}
			} else if (strShippingAddressHolderNameAction.contains("ALLDELETE")
					&& strShippingAddressHolderNameValue.contains("ALL")) {

				if (isDeleteIconPresent) {

					AccountManagementPage.click_DeleteIcon(Xpath);

					String strDeleteConformationButton = PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
					AccountManagementPage.click_DeleteShippingAddressConformationButton(strDeleteConformationButton);
					System.out.println("Deleted shipping address holder name:" + " " + strshippingAddressHolderName);

				}

			}
		}
		return strAccMgmtAddressHolderNameReturn;
	}

	public static void InteractShoppingListRecords(String strShoppingListAction, String strShoppingListValue,
			String strEditShoppingListNewName) throws Exception {
		Thread.sleep(2000);
		int i = 0;
		List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int noOfShoppingListTilecount = allShoppingListTilesList.size();

		// if (strShoppingListAction == "DELETESINGLE" || strShoppingListAction
		// == "DELETEALL") {
		// Assert.assertTrue(noOfShoppingListTilecount > 2,
		// "For performing delete action shopping list count must be grater than
		// 2");
		// i = 3;
		// }

		for (i = noOfShoppingListTilecount; i > 0; i--) {

			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";

			String strshoppingListNameXpath = Xpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			String strshoppingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath)
					.getText();

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(Xpath));
			boolean isDeleteIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(Xpath
					+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath")));

			boolean isEditIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
					Xpath + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")));

			if (strShoppingListAction == "EDITSINGLE") {
				if (strshoppingListName.equals(strShoppingListValue)) {
					if (isEditIconPresent) {

						AccountManagementPage.click_EditShoppingListIcon(Xpath);

						String strShoopingListNameTextFieldxpath = PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.ShoppingList.ShoppingListName.EditShoppingList.Listnametextfieldxpath");
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + strShoopingListNameTextFieldxpath, 2);
						AccountManagementPage.get_ShoppingListNameTextFieldElement(strShoopingListNameTextFieldxpath)
								.clear();
						AccountManagementPage.enter_ShoppingListName(strEditShoppingListNewName);

						AccountManagementPage.click_ShoppingListSaveChangesButton();

						Reporter.log("Shopping list name before edit:=> " + strShoppingListValue);
						Reporter.log("Shopping list name after edit:=> " + strEditShoppingListNewName);

					} else {
						System.out.println("Edit icon not found ");
					}

				}
			} else if (strShoppingListAction == "DELETESINGLE") {
				if (strshoppingListName.equals(strShoppingListValue)) {
					if (isDeleteIconPresent) {

						AccountManagementPage.click_DeleteIcon(Xpath);

						Reporter.log("Deleted shopping List Name:=> " + strshoppingListName);

					} else {
						System.out.println("Delete icon not found ");
					}
				}
			} else if (strShoppingListAction == "DELETEALL" && strShoppingListValue == "ALL") {

				if (isDeleteIconPresent) {

					AccountManagementPage.click_DeleteIcon(Xpath);
					System.out.println("Deleted shopping list name:" + " " + strshoppingListName);

				}
			}
		}

		Thread.sleep(1000);
	}

	public static void manageShoppingList(int iTestCaseRow, String strActionFlag) throws Throwable {
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey);
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA_CA);
		}

		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);
		// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_PaymentType);
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);
		//
		// String ItemKeyList = CommonMethods.getInputDataString();
		boolean isTcContainsCombineList = strTestCase.toLowerCase().contains("combinedlist");
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		NavigateToAccountAdminPages("SHOPPING_LISTS");

		System.out.println("strActionFlag=>" + strActionFlag);
		String strList = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath");
		String StrPre = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpathPre");
		String strPost = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpathPost");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strList, 30);
		List<WebElement> allTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strList));
		int shoppingListTileCount = allTilesList.size();
		if (allTilesList.isEmpty() || (shoppingListTileCount == 1 && isTcContainsCombineList)) {
			if (shoppingListTileCount == 1 && isTcContainsCombineList) {
				Reporter.log(
						"<--- 'One shopping list' present to perform 'combine list' operation --> 'create shopping lists' and add item in it -->");
			} else {
				Reporter.log(
						"<--- 'No shopping list' present to perform different operations first 'create shopping lists' and add item in it -->");
			}
			Reporter.log(" ");

			Reporter.log("<----- Start -----> ");
			for (int i = 1; i <= 2; i++) {
				String ShoppingListName = "Test_" + CommonMethods.getCurrentDateTimeMMDDSS();

				SearchResultAction.addMultipleProductInWishList(itemKeyList, ShoppingListName, true, 1, userName,
						password, 1);
				Reporter.log("Added Shopping list name ---> " + ShoppingListName);
			}
			Reporter.log("<----- End -----> ");
			Reporter.log(" ");
	        NavigateToAccountAdminPages("SHOPPING_LISTS");
		}
		Reporter.log("  ");
		String strSingleShoopingListName = AccountManagementPage.getRandomShoopingListName(strList, StrPre, strPost);

		switch (strActionFlag) {
		case "DELETESINGLE":

			InteractShoppingListRecords("DELETESINGLE", strSingleShoopingListName, "");
			break;
		case "EDITSINGLE":

			String strUpdatedShopingListName = "Updated" + CommonMethods.getCurrentDateTime();

			strSingleShoopingListName = AccountManagementPage.getRandomShoopingListName(strList, StrPre, strPost);

			InteractShoppingListRecords("EDITSINGLE", strSingleShoopingListName, strUpdatedShopingListName);

			break;
		case "ALLDELETE":
			InteractShoppingListRecords("DELETEALL", "ALL", "");
			break;

		case "COMBINEDSHOPPINGLIST":

			String strCombineShopingListName = "CombLst" + CommonMethods.getCurrentDateTime();

			combineShoppingListItems(strCombineShopingListName, itemKeyList);

			break;

		}
	}

	public static void manageShoppingList_N24(int iTestCaseRow, String strActionFlag) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
		}

		boolean isCreateNewList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isCreateNewList));

		boolean isAllItemAddedToSameList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isAllItemAddedToSameList));

		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);
		// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_PaymentType);
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);
		//
		// String ItemKeyList = CommonMethods.getInputDataString();
		boolean isTcContainsCombineList = strTestCase.toLowerCase().contains("combinedlist");
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		 NavigateToAccountAdminPages("SHOPPING_LISTS");

		System.out.println("strActionFlag=>" + strActionFlag);
		String strList = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath");
		String StrPre = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpathPre");
		String strPost = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpathPost");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strList, 30);
		List<WebElement> allTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strList));
		int shoppingListTileCount = allTilesList.size();
		if (allTilesList.isEmpty() || (shoppingListTileCount == 1 && isTcContainsCombineList)) {
			if (shoppingListTileCount == 1 && isTcContainsCombineList) {
				Reporter.log(
						"<--- 'One shopping list' present to perform 'combine list' operation --> 'create shopping lists' and add item in it -->");
			} else {
				Reporter.log(
						"<--- 'No shopping list' present to perform different operations first 'create shopping lists' and add item in it -->");
			}
			Reporter.log(" ");

			Reporter.log("<----- Start -----> ");
			for (int i = 1; i <= 2; i++) {
				String ShoppingListName = "Test_" + CommonMethods.getCurrentDateTimeMMDDSS();

				// SearchResultAction.addMultipleProductInWishList(strItemKeyList,
				// ShoppingListName, true, 1, strUserName,
				// strPassword, 1);
				SearchResultAction.addSearchProductInWishList_V2(strTestCase, strItemKeyList, strUserName, strPassword,
						ShoppingListName, isCreateNewList, isAllItemAddedToSameList);
				Reporter.log("Added Shopping list name ---> " + ShoppingListName);
			}
			Reporter.log("<----- End -----> ");
			Reporter.log(" ");
		     NavigateToAccountAdminPages("SHOPPING_LISTS");
		}
		Reporter.log("  ");
		String strSingleShoopingListName = AccountManagementPage.getRandomShoopingListName(strList, StrPre, strPost);

		switch (strActionFlag) {
		case "DELETESINGLE":

			InteractShoppingListRecords("DELETESINGLE", strSingleShoopingListName, "");
			break;
		case "EDITSINGLE":

			String strUpdatedShopingListName = "Updated" + CommonMethods.getCurrentDateTime();

			strSingleShoopingListName = AccountManagementPage.getRandomShoopingListName(strList, StrPre, strPost);

			InteractShoppingListRecords("EDITSINGLE", strSingleShoopingListName, strUpdatedShopingListName);

			break;
		case "ALLDELETE":
			InteractShoppingListRecords("DELETEALL", "ALL", "");
			break;

		case "COMBINEDSHOPPINGLIST":

			String strCombineShopingListName = "CombLst" + CommonMethods.getCurrentDateTime();

			combineShoppingListItems(strCombineShopingListName, strItemKeyList);

			break;

		}
	}

	public static void combineShoppingListItems(String strCombineShoppingListName, String strItemKeyList)
			throws Throwable {
		int noOfItemsIncheckedShoppingList = 0;
		Thread.sleep(2000);
		ArrayList<Integer> previousIndexList = new ArrayList<Integer>();

		List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int shoopingListCount = allShoppingListTilesList.size();

		Reporter.log("  ");
		Reporter.log("Number of shooping list before combine list=>  " + shoopingListCount);
		int count = 0;
		for (int i = 1; i <= 10; i++) {

			int randomIndex = CommonMethods.getRandomInt(1, shoopingListCount);
			if (randomIndex != 0 && !previousIndexList.contains(randomIndex) && count != 2) {

				String strShoppingListTileXpath = PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + randomIndex + "]";
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strShoppingListTileXpath));

				String strNumberOfItemsInShoopingListXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListitemsXpath");
				String strshoppingListNameXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
				CommonMethods.waitForElementToBePresent(getInstance().getDriver(), By.xpath(strshoppingListNameXpath), 1);
				String strShoopingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath)
						.getText();

				CommonMethods.waitForElementToBePresent(getInstance().getDriver(), By.xpath(strNumberOfItemsInShoopingListXpath),
						1);

				String strNumberOfItemsInShoopingList = AccountManagementPage
						.get_NoOfItemsInShoopingListElement(strNumberOfItemsInShoopingListXpath).getText();

				int numberOfItemsInCurrentshoopingListCount = CommonMethods
						.getNumericValue(strNumberOfItemsInShoopingList);

				AccountManagementPage.checkBox_ShoppingListCheckbox(strShoppingListTileXpath);
				count++;
				Thread.sleep(1000);

				noOfItemsIncheckedShoppingList = noOfItemsIncheckedShoppingList
						+ numberOfItemsInCurrentshoopingListCount;
				Reporter.log("Name of checked shooping list=>  " + strShoopingListName);

				Reporter.log("Number of items in checked shooping list=>  " + numberOfItemsInCurrentshoopingListCount);

			}

			previousIndexList.add(randomIndex);
		}

		AccountManagementPage.click_CombinedShoppingList();

		Thread.sleep(1000);
		AccountManagementPage.enter_ShoppingListName(strCombineShoppingListName);

		AccountManagementPage.click_ShoppingListSaveChangesButton();

		allShoppingListTilesList.clear();

		Thread.sleep(5000);

		allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int shoopingListCountAfterCombine = allShoppingListTilesList.size();

		System.out.println("Total tiles:" + shoopingListCountAfterCombine);
		Reporter.log("Number of shooping list after combine list=>  " + shoopingListCountAfterCombine);

		for (int j = shoopingListCountAfterCombine; j > 0; j--) {

			String strShoppingListTileXpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + j + "]";
			String strshoppingListNameXpathAfterCombine = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");

			CommonMethods.waitForElementToBePresent(getInstance().getDriver(), By.xpath(strshoppingListNameXpathAfterCombine),
					1);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strshoppingListNameXpathAfterCombine));

			String strShoopingListNameAfterCombine = AccountManagementPage
					.get_ShoppingListNameElement(strshoppingListNameXpathAfterCombine).getText();

			if (strCombineShoppingListName.contains(strShoopingListNameAfterCombine)) {
				Reporter.log("Combine ShoopingList Name On Page>= " + strShoopingListNameAfterCombine);
				Reporter.log("'Expected'=> Combine ShoopingList Name=> " + strCombineShoppingListName);
				String strNumberOfItemsInCombineShoopingListXpath = strShoppingListTileXpath + PropertyLoader
						.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListitemsXpath");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
						By.xpath(strNumberOfItemsInCombineShoopingListXpath), 5);

				String strNumberOfItemsCombineInShoopingList = AccountManagementPage
						.get_NoOfItemsInCombineShoopingListElement(strNumberOfItemsInCombineShoopingListXpath)
						.getText();

				int combineShoppingListItemCount = CommonMethods.getNumericValue(strNumberOfItemsCombineInShoopingList);
				Reporter.log("'Actual' Items In CombineList=>  " + combineShoppingListItemCount);
				Reporter.log("'Expected' Items In CombineList=>  " + noOfItemsIncheckedShoppingList);
				Assert.assertEquals(combineShoppingListItemCount, noOfItemsIncheckedShoppingList,
						"Compare'Combine List'Item Count=> " + combineShoppingListItemCount
								+ " With'Calculated'Combine List Item Count=> " + noOfItemsIncheckedShoppingList);
			}

		}

	}

	//public static void InteractPaymentOptionsRecords(int iTestCaseRow, String
	// strCreditCardHolderNameAction,
	// String strCreditCardHolderNameValue) throws Throwable {
	//
	// List<WebElement> allCardTilesList =
	// CommonMethods.getAllElements(driver, By.xpath(PropertyLoader
	// .getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));
	//
	// int noOfCCTileCount = allCardTilesList.size();
	//
	// for (int i = noOfCCTileCount; i > 0; i--) {
	//
	// String Xpath = PropertyLoader.getInstance()
	// .getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre")
	// + "[" + i + "]"
	// + PropertyLoader.getInstance()
	// .getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost");
	//
	// String strCreditCadrHolderNameXpath = PropertyLoader.getInstance()
	// .getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderNameXpathPre")
	// + "[" + i + "]"
	// + PropertyLoader.getInstance()
	// .getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderNameXpathPost");
	// String strCreditCardHolderName = AccountManagementPage
	// .get_CardHolderNameElement(strCreditCadrHolderNameXpath).getText();
	//
	// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
	// By.xpath(Xpath));
	// boolean isDeleteIconPresent =
	// CommonMethods.isElementPresent(driver, By.xpath(Xpath
	// +
	// PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath")));
	//
	// boolean isEditIconPresent =
	// CommonMethods.isElementPresent(driver, By.xpath(
	// Xpath +
	// PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")));
	//
	// if (strCreditCardHolderNameAction == "EDITSINGLE") {
	// if (strCreditCardHolderName.equals(strCreditCardHolderNameValue)) {
	// if (isEditIconPresent) {
	//
	// AccountManagementPage.click_EditIcon(Xpath + PropertyLoader.getInstance()
	// .getProperty("AccountsHomePage.ManageAccount.Editiconxpath"));
	//
	// // AccountManagementPage.editCreditCard(iTestCaseRow);
	//
	// // AccountManagementPage.addc CreditCard(iTestCaseRow);
	//
	// CompleteOrderPage.AddCreditCard(iTestCaseRow, true);
	//
	// Reporter.log("Card holder name before edit:" + " " +
	// strCreditCardHolderName);
	//
	// } else {
	// System.out.println("Edit icon not found ");
	// }
	//
	// }
	// } else if (strCreditCardHolderNameAction == "DELETESINGLE") {
	// if (strCreditCardHolderName.equals(strCreditCardHolderNameValue)) {
	// if (isDeleteIconPresent) {
	//
	// AccountManagementPage.click_DeleteIcon(Xpath +
	// PropertyLoader.getInstance()
	// .getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath"));
	// Thread.sleep(20000);
	// String strDeleteConformationButton = PropertyLoader.getInstance()
	// .getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
	// AccountManagementPage.click_CCRecordsConformationButton(strDeleteConformationButton);
	//
	// Reporter.log("Deleted cadrd holder name:=> " + strCreditCardHolderName);
	//
	// } else {
	// System.out.println("Delete icon not found ");
	// }
	// }
	// } else if (strCreditCardHolderNameAction == "DELETEALL" &&
	// strCreditCardHolderNameValue == "ALL") {
	//
	// if (isDeleteIconPresent) {
	//
	// AccountManagementPage.click_DeleteIcon(Xpath +
	// PropertyLoader.getInstance()
	// .getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath"));
	// String strDeleteConformationButton = PropertyLoader.getInstance()
	// .getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
	// AccountManagementPage.click_CCRecordsConformationButton(strDeleteConformationButton);
	//
	// System.out.println("Deleted shipping Address name:=> " +
	// strCreditCardHolderName);
	//
	// }
	//
	// }
	// }
	// }

	public static WebElement getPaymentOptionsCCByName(String searchCCName) throws Throwable {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));
		List<WebElement> allCardTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));

		int noOfCCTileCount = allCardTilesList.size();
		String xpathCCSearch = "";

		for (int i = noOfCCTileCount; i > 0; i--) {

			xpathCCSearch = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre") + "[" + i + "]"
					+ PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost");

			WebElement elementCC = getInstance().getDriver().findElement(By.xpath(xpathCCSearch));
			String strListCCName = elementCC.findElement(By.xpath(PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName"))).getText();
			System.out.println("Comparing strListCCName=> " + strListCCName + " with searchCCName=> " + searchCCName);
			if (strListCCName == searchCCName) {
				System.out.println("CC found=>");
				Thread.sleep(2000);
				break;
			}
		}
		return getInstance().getDriver().findElement(By.xpath(xpathCCSearch));
	}

	public static  String getPaymentOptionsCCByNameNew(String searchCCName) throws Throwable {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));
		List<WebElement> allCardTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));

		int noOfCCTileCount = allCardTilesList.size();
		String xpathCCSearch = "";

		for (int i = noOfCCTileCount; i > 0; i--) {

			xpathCCSearch = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre") + "[" + i + "]"
					+ PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost");

			String strListCCName = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(xpathCCSearch + PropertyLoader.getInstance()
									.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName")),
							"")
					.getText();
			strListCCName = CommonMethods.getStringTrimmingSpaces(strListCCName);
			System.out.println("Comparing strListCCName=> " + strListCCName + " with searchCCName=> " + searchCCName);
			if (strListCCName.equalsIgnoreCase(searchCCName)) {
				System.out.println("CC found=>");
				Thread.sleep(2000);
				break;
			}
		}
		return xpathCCSearch;
	}

	public static  String InteractPaymentOptionsRecords(int iTestCaseRow, String strCreditCardHolderNameAction,
			String strCreditCardHolderNameValue) throws Throwable {

		// int loopCount = 0;
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));
		List<WebElement> allCardTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));

		String strAccmgmtCreditCardHolderNameReturn = "";

		int noOfCCTileCount = allCardTilesList.size();

		// Assert.assertTrue(!(noOfCCTileCount < 2),
		// "Credit Cards " + noOfCCTileCount + " to delete should be more than 2
		// in count to maintain balance.");
		//
		// if (strCreditCardHolderNameAction == "DELETEALL") {
		// loopCount = 3;
		//
		// }
		// for (int i = noOfCCTileCount; i > loopCount; i--) {
		for (int i = noOfCCTileCount; i > 0; i--) {
			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre") + "[" + i + "]"
					+ PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost");

			String strCreditCadrHolderNameXpath = Xpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName");

			String strCreditCardHolderName = AccountManagementPage
					.get_CardHolderNameElement(strCreditCadrHolderNameXpath).getText();

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(Xpath));

			boolean isDeleteIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(Xpath
					+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath")));

			boolean isEditIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
					Xpath + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")));

			if (strCreditCardHolderNameAction == "EDITSINGLE") {
				if (strCreditCardHolderName.equals(strCreditCardHolderNameValue)) {
					if (isEditIconPresent) {

						AccountManagementPage.click_EditIcon(Xpath);

						String inputCardType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

						Map<String, String> creditCardDetails = CompleteOrderAction.AddCreditCard(iTestCaseRow, true,
								"EDITSINGLE", inputCardType);

						String key = "";
						String value = "";
						Iterator<Map.Entry<String, String>> iterator = creditCardDetails.entrySet().iterator();
						if (iterator.hasNext()) {
							Map.Entry<String, String> firstEntry = iterator.next();
							key = firstEntry.getKey();
							value = firstEntry.getValue();
							System.out.println("First key: " + key);
							System.out.println("First value: " + value);
						} else {
							System.out.println("The map is empty");
						}

						// clicking the 'Use as default' link
						// getPaymentOptionsCCByName(key).findElement(By.xpath(PropertyLoader.getInstance()
						// .getProperty("AccountsHomePage.ManageAccount.UseAsDefaultCardLink"))).click();

						boolean isEditedCardAlreadySetAsDefaultCard = CommonMethods.waitTillElementIsVisible(
								getInstance().getDriver(),
								"xpath==" + getPaymentOptionsCCByNameNew(key) + PropertyLoader.getInstance()
										.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.DefaultCCHeader"),
								10);
						if (!isEditedCardAlreadySetAsDefaultCard) {

							// clicking the 'Use as default' link

							// CommonMethods.getElement(driver,
							// By.xpath(getPaymentOptionsCCByNameNew(key) +
							// PropertyLoader.getInstance()
							// .getProperty("AccountsHomePage.ManageAccount.UseAsDefaultCardLink")),
							// "").click();

							CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
									By.xpath(getPaymentOptionsCCByNameNew(key) + PropertyLoader.getInstance()
											.getProperty("AccountsHomePage.ManageAccount.UseAsDefaultCardLink")),
									"");
						}
						String strCreditCardHolderNameTemp = key;

						strAccmgmtCreditCardHolderNameReturn = strCreditCardHolderNameTemp;
						// ======================

						Reporter.log("Card holder name before edit:" + " " + strCreditCardHolderName);
						break;

					} else {
						System.out.println("Edit icon not found ");
					}

				}
			} else if (strCreditCardHolderNameAction == "DELETESINGLE") {
				if (strCreditCardHolderName.equals(strCreditCardHolderNameValue)) {
					if (isDeleteIconPresent) {

						AccountManagementPage.click_DeleteIcon(Xpath);

						Thread.sleep(1000);

						String strDeleteConformationButton = PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
						AccountManagementPage.click_DeleteCCConformationButton(strDeleteConformationButton);

						Reporter.log("Deleted card holder name:=> " + strCreditCardHolderName);
						strAccmgmtCreditCardHolderNameReturn = strCreditCardHolderName;
						break;

					} else {
						System.out.println("Delete icon not found ");
					}
				}
			} else if (strCreditCardHolderNameAction == "DELETEALL" && strCreditCardHolderNameValue == "ALL") {

				if (isDeleteIconPresent) {

					AccountManagementPage.click_DeleteIcon(Xpath);
					String strDeleteConformationButton = PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
					AccountManagementPage.click_DeleteCCConformationButton(strDeleteConformationButton);

					System.out.println("Deleted card holder name:=> " + strCreditCardHolderName);

				}
			}
		}

		return strAccmgmtCreditCardHolderNameReturn;
	}

	public static  String InteractPaymentOptionsRecords_N24(String strTestCase, String strCreditCardHolderNameAction,
			String strCreditCardHolderNameValue, String strAddressLine1, String strAddressLine2, String strCVC,
			String strMonth, String strYear, String strZipcode, boolean isSameAsShipping, boolean flagSetCCForFutureUse,
			boolean flagSetDefaultPaymentMethod) throws Throwable {

		// int loopCount = 0;
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));
		List<WebElement> allCardTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));

		String strAccmgmtCreditCardHolderNameReturn = "";

		int noOfCCTileCount = allCardTilesList.size();

		// Assert.assertTrue(!(noOfCCTileCount < 2),
		// "Credit Cards " + noOfCCTileCount + " to delete should be more than 2
		// in count to maintain balance.");
		//
		// if (strCreditCardHolderNameAction == "DELETEALL") {
		// loopCount = 3;
		//
		// }
		// for (int i = noOfCCTileCount; i > loopCount; i--) {
		for (int i = noOfCCTileCount; i > 0; i--) {
			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre") + "[" + i + "]"
					+ PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost");

			String strCreditCadrHolderNameXpath = Xpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName");

			String strCreditCardHolderName = AccountManagementPage
					.get_CardHolderNameElement(strCreditCadrHolderNameXpath).getText();

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(Xpath));

			boolean isDeleteIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(Xpath
					+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Deleteiconxpath")));

			boolean isEditIconPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
					Xpath + PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Editiconxpath")));

			// if (strCreditCardHolderNameAction == "EDITSINGLE") {

			if (strCreditCardHolderNameAction.contains("EDITSINGLE")) {
				if (strCreditCardHolderName.equals(strCreditCardHolderNameValue)) {
					if (isEditIconPresent) {

						AccountManagementPage.click_EditIcon(Xpath);

						String inputCardType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

						Map<String, String> creditCardDetails = CompleteOrderAction.AddCreditCard_NS24V2(strTestCase,
								strCreditCardHolderNameAction, inputCardType, strCreditCardHolderNameValue,
								strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode,
								isSameAsShipping, flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

						// int creditCardDetailsCount =
						// creditCardDetails.size();
						// String key = "";
						// String value = "";
						// Iterator<Map.Entry<String, String>> iterator =
						// creditCardDetails.entrySet().iterator();
						// if (iterator.hasNext()) {
						// Map.Entry<String, String> firstEntry =
						// iterator.next();
						// key = firstEntry.getKey();
						// value = firstEntry.getValue();
						// System.out.println("First key: " + key);
						// System.out.println("First value: " + value);
						// } else {
						// System.out.println("The map is empty");
						// }

						if (!(creditCardDetails.isEmpty())) {
							// Map.Entry<String, String> firstEntry =
							// iterator.next();
							strAccmgmtCreditCardHolderNameReturn = creditCardDetails.get("cardHolderName");
							// key = firstEntry.getKey();
							// value = firstEntry.getValue();
							System.out.println(
									"strAccmgmtCreditCardHolderNameReturn: " + strAccmgmtCreditCardHolderNameReturn);

						} else {
							System.out.println("The map is empty");
						}

						// clicking the 'Use as default' link
						// getPaymentOptionsCCByName(key).findElement(By.xpath(PropertyLoader.getInstance()
						// .getProperty("AccountsHomePage.ManageAccount.UseAsDefaultCardLink"))).click();

						boolean isEditedCardAlreadySetAsDefaultCard = CommonMethods.waitTillElementIsVisible(
								getInstance().getDriver(),
								"xpath==" + getPaymentOptionsCCByNameNew(strAccmgmtCreditCardHolderNameReturn)
										+ PropertyLoader.getInstance().getProperty(
												"AccountsHomePage.ManageAccount.PaymentOptions.DefaultCCHeader"),
								10);
						if (!isEditedCardAlreadySetAsDefaultCard) {

							// clicking the 'Use as default' link

							// CommonMethods.getElement(driver,
							// By.xpath(getPaymentOptionsCCByNameNew(key) +
							// PropertyLoader.getInstance()
							// .getProperty("AccountsHomePage.ManageAccount.UseAsDefaultCardLink")),
							// "").click();

							CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
									By.xpath(getPaymentOptionsCCByNameNew(strAccmgmtCreditCardHolderNameReturn)
											+ PropertyLoader.getInstance().getProperty(
													"AccountsHomePage.ManageAccount.UseAsDefaultCardLink")),
									"");
						}
						// String strCreditCardHolderNameTemp = key;

						// strAccmgmtCreditCardHolderNameReturn =
						// strCreditCardHolderNameTemp;
						// ======================

						Reporter.log("Card holder name before edit:" + " " + strCreditCardHolderName);
						break;

					} else {
						System.out.println("Edit icon not found ");
					}

				}
			} else if (strCreditCardHolderNameAction.contains("DELETESINGLE")) {
				if (strCreditCardHolderName.equals(strCreditCardHolderNameValue)) {
					if (isDeleteIconPresent) {

						AccountManagementPage.click_DeleteIcon(Xpath);

						Thread.sleep(1000);

						String strDeleteConformationButton = PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
						AccountManagementPage.click_DeleteCCConformationButton(strDeleteConformationButton);

						Reporter.log("Deleted card holder name:=> " + strCreditCardHolderName);
						strAccmgmtCreditCardHolderNameReturn = strCreditCardHolderName;
						break;

					} else {
						System.out.println("Delete icon not found ");
					}
				}
			} else if (strCreditCardHolderNameAction.contains("DELETEALL")
					&& strCreditCardHolderNameValue.contains("ALL")) {

				if (isDeleteIconPresent) {

					AccountManagementPage.click_DeleteIcon(Xpath);
					String strDeleteConformationButton = PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath");
					AccountManagementPage.click_DeleteCCConformationButton(strDeleteConformationButton);

					System.out.println("Deleted card holder name:=> " + strCreditCardHolderName);

				}
			}
		}

		return strAccmgmtCreditCardHolderNameReturn;
	}

	public static void verifyQuoteNoAtQuoteRetrievePage(int quoteConfmtnPageQuoteNo)
			throws InterruptedException, ParseException {

		boolean isShowMoreItemButtonExist = false;

		boolean isQuoteNoPresent = false;
		boolean isQuoteNoMatch = false;
		int initialTotalQuoteGridCount = 0;
		int loopCount = 0;
		String strQuoteRetrievePagequoteNo = "";
		int quotesCountAfterPagination = 0;
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));

		List<WebElement> quotesGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
		System.out.println("quoteNumGridList => " + quotesGridList.size());
		initialTotalQuoteGridCount = quotesGridList.size();

		System.out.println("initialTotalquoteGridCount => " + initialTotalQuoteGridCount);

		for (int i = 1; i <= initialTotalQuoteGridCount; i++) {
			String strQuotesGridXpath = PropertyLoader.getInstance()
					.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid") + "[" + i + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strQuotesGridXpath));
			try {
				strQuoteRetrievePagequoteNo = AccountManagementPage.get_QuoteNumberElement(strQuotesGridXpath)
						.getText();
			} catch (Exception e) {
				System.out.println("Quote number is expired");

			}

			isQuoteNoMatch = Integer.toString(quoteConfmtnPageQuoteNo).equals(strQuoteRetrievePagequoteNo);
			if (isQuoteNoMatch) {

				System.out.println(
						"Post Validation=> 'QuoteNumber's'=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  Match=> "
								+ strQuoteRetrievePagequoteNo);
				Reporter.log(
						"Post Validation=> 'QuoteNumber's'=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  Match=> "
								+ strQuoteRetrievePagequoteNo);
				isQuoteNoPresent = true;

				break;
			}
		}
		if (!isQuoteNoPresent) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath")));

			isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath"),
					1);

			if (!isShowMoreItemButtonExist)

			{
				System.out.println(
						"Post Validation=> 'QuoteNumber's'=> 'QuoteConformation Page' & 'QuoteRetrieve Page' Not Match=> "
								+ quoteConfmtnPageQuoteNo);
				Reporter.log(
						"Post Validation=> 'QuoteNumber's'=> 'QuoteConformation Page' & 'QuoteRetrieve Page' Not Match=> "
								+ quoteConfmtnPageQuoteNo);
				Assert.assertTrue(isQuoteNoPresent,
						"'QuoteNumber's'=> 'QuoteConformation Page' & 'QuoteRetrieve Page' Should Be Match ");
			} else {

				while (isShowMoreItemButtonExist && loopCount <= 5) {

					AccountManagementPage.click_ShowMoreButton();
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid"), 30);

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
					quotesGridList.clear();

					quotesGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
					System.out.println("quoteNumGridList => " + quotesGridList.size());

					int tempCnt = quotesGridList.size();
					quotesCountAfterPagination = tempCnt - initialTotalQuoteGridCount;

					System.out.println("initialTotalquoteGridCount => " + initialTotalQuoteGridCount);
					System.out.println("quotesCountAfterPagination => " + quotesCountAfterPagination);

					for (int j = initialTotalQuoteGridCount + 1; j <= tempCnt; j++) {
						String strQuotesGridXpath = PropertyLoader.getInstance()
								.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid") + "[" + j + "]";

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strQuotesGridXpath));
						try {
							strQuoteRetrievePagequoteNo = AccountManagementPage
									.get_QuoteNumberElement(strQuotesGridXpath).getText();
						} catch (Exception e) {
							System.out.println("Quote number is expired");

						}

						isQuoteNoMatch = Integer.toString(quoteConfmtnPageQuoteNo).equals(strQuoteRetrievePagequoteNo);
						if (isQuoteNoMatch) {

							System.out.println(
									"Post Validation=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  QuoteNumber Matches=> "
											+ strQuoteRetrievePagequoteNo);
							Reporter.log(
									"Post Validation=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  QuoteNumber Matches=> "
											+ strQuoteRetrievePagequoteNo);
							isQuoteNoPresent = true;
							break;

						}
					}
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath")));

					isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath"),
							1);

					loopCount++;
				}
				Reporter.log(
						"Post Validation=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  QuoteNumber Not Matches=> "
								+ quoteConfmtnPageQuoteNo);
				Assert.assertTrue(isQuoteNoPresent,
						"Post Validation=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  QuoteNumber Not Matches=> "
								+ quoteConfmtnPageQuoteNo);

			}

		}

	}

	public static void verifyQuoteNoAtQuoteRetrievePageAndSelect(int quoteConfmtnPageQuoteNo)
			throws InterruptedException, ParseException {

		boolean isShowMoreItemButtonExist = false;

		boolean isQuoteNoPresent = false;
		boolean isQuoteNoMatch = false;
		int initialTotalQuoteGridCount = 0;
		int loopCount = 1;
		String strQuoteRetrievePagequoteNo = "";
		int quotesCountAfterPagination = 0;
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));

		List<WebElement> quotesGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
		System.out.println("quoteNumGridList => " + quotesGridList.size());
		initialTotalQuoteGridCount = quotesGridList.size();

		System.out.println("initialTotalquoteGridCount => " + initialTotalQuoteGridCount);

		for (int i = 1; i <= initialTotalQuoteGridCount; i++) {
			String strQuotesGridXpath = PropertyLoader.getInstance()
					.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid") + "[" + i + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strQuotesGridXpath));
			try {
				strQuoteRetrievePagequoteNo = AccountManagementPage.get_QuoteNumberElement(strQuotesGridXpath)
						.getText();
			} catch (Exception e) {
				System.out.println("Quote number is expired");

			}
			isQuoteNoMatch = Integer.toString(quoteConfmtnPageQuoteNo).equals(strQuoteRetrievePagequoteNo);
			if (isQuoteNoMatch) {

				AccountManagementPage.get_QuoteNumberElement(strQuotesGridXpath).click();
				System.out.println(
						"Post Validation=> 'QuoteNumber's'=> 'PCS QuoteConformation Page' & 'WEB QuoteRetrieve Page'  Match=> "
								+ strQuoteRetrievePagequoteNo);
				Reporter.log(
						"Post Validation=> 'QuoteNumber's'=> 'PCS QuoteConformation Page' & 'WEB QuoteRetrieve Page'  Match=> "
								+ strQuoteRetrievePagequoteNo);
				isQuoteNoPresent = true;

				break;
			}
		}
		if (!isQuoteNoPresent) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath")));

			isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath"),
					1);

			if (!isShowMoreItemButtonExist)

			{
				System.out.println(
						"Post Validation=> 'QuoteNumber's'=> 'PCS QuoteConformation Page' & 'WEB QuoteRetrieve Page' Not Match=> "
								+ quoteConfmtnPageQuoteNo);
				Reporter.log(
						"Post Validation=> 'QuoteNumber's'=> 'PCS QuoteConformation Page' & 'WEB QuoteRetrieve Page' Not Match=> "
								+ quoteConfmtnPageQuoteNo);
				Assert.assertTrue(isQuoteNoPresent, "Post Validation=> 'QuoteNumber's'=> " + quoteConfmtnPageQuoteNo
						+ " not present at 'WEB QuoteRetrieve Page'");
			} else {

				while (isShowMoreItemButtonExist && loopCount <= 4) {

					AccountManagementPage.click_ShowMoreButton();
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid"), 30);

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
					quotesGridList.clear();

					quotesGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
					System.out.println("quoteNumGridList => " + quotesGridList.size());

					int tempCnt = quotesGridList.size();
					quotesCountAfterPagination = tempCnt - initialTotalQuoteGridCount;

					System.out.println("initialTotalquoteGridCount => " + initialTotalQuoteGridCount);
					System.out.println("quotesCountAfterPagination => " + quotesCountAfterPagination);

					for (int j = initialTotalQuoteGridCount + 1; j <= tempCnt; j++) {
						String strQuotesGridXpath = PropertyLoader.getInstance()
								.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid") + "[" + j + "]";

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strQuotesGridXpath));
						try {
							strQuoteRetrievePagequoteNo = AccountManagementPage
									.get_QuoteNumberElement(strQuotesGridXpath).getText();
						} catch (Exception e) {
							System.out.println("Quote number is expired");

						}
						isQuoteNoMatch = Integer.toString(quoteConfmtnPageQuoteNo).equals(strQuoteRetrievePagequoteNo);
						if (isQuoteNoMatch) {

							AccountManagementPage.get_QuoteNumberElement(strQuotesGridXpath).click();
							System.out.println(
									"Post Validation=> 'QuoteNumber's'=> 'PCS QuoteConformation Page' & 'WEB QuoteRetrieve Page' Matches=> "
											+ strQuoteRetrievePagequoteNo);
							Reporter.log(
									"Post Validation=> 'QuoteNumber's'=> 'PCS QuoteConformation Page' & 'WEB QuoteRetrieve Page' Matches=> "
											+ strQuoteRetrievePagequoteNo);
							isQuoteNoPresent = true;
							break;

						}
					}
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath")));

					isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath"),
							1);

					loopCount++;
				}
				Reporter.log(
						"Post Validation=> 'QuoteNumber's'=> 'PCS QuoteConformation Page'=> " + quoteConfmtnPageQuoteNo
								+ "& 'WEB QuoteRetrieve Page' Not Matches=> " + quoteConfmtnPageQuoteNo);
				Assert.assertTrue(isQuoteNoPresent, "Post Validation=> 'QuoteNumber's'=> " + quoteConfmtnPageQuoteNo
						+ " not present at 'WEB QuoteRetrieve Page'");

			}

		}

	}

	public static void VerifyOrderDetailsPageReorder(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		String strItemQtyAtCmpleteOrderpage = "";
		int strTotalItemQtyAtViewOrder = 0;
		int totalItemQtyAtCompleteOrederPage = 0;
		ArrayList<String> viewOrderItemKeyList = new ArrayList<String>();
		// ArrayList<String> viewOrderItemQtyList = new ArrayList<String>();
		ArrayList<String> matchStatus = new ArrayList<String>();
		boolean isProductDetailsMatch = false;

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
		}
		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement.Col_PaymentType);
		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement.Col_AddressType);
		// String ItemKeyList = CommonMethods.getInputDataString();

		String strItemQtyAtViewOrder = "";
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();

		Thread.sleep(2000);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")));

		String strOrderNumber = OrderHistorySearchPage.get_OrderNumber(1,
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")
						+ "[" + 1 + "]",
				PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber")).getText();

		Reporter.log("Selected order for Reorder order number--> " + strOrderNumber);

		OrderHistorySearchPage.click_ViewOrderLink();

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey")));

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey"), 50);

		List<WebElement> viewOrderItemKey = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey")));
		for (int i = 0; i < viewOrderItemKey.size(); i++) {
			String strItemKeyAtViewOrder = viewOrderItemKey.get(i).getText();
			viewOrderItemKeyList.add(strItemKeyAtViewOrder);
			Reporter.log("'ItemKey'=> Account Management Page->Order History->View Order=> " + strItemKeyAtViewOrder);
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemQty")));

		List<WebElement> viewOrderQtyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemQty")));

		for (int i = 0; i < viewOrderQtyList.size(); i++) {
			strItemQtyAtViewOrder = viewOrderQtyList.get(i).getText();
			if (viewOrderQtyList.size() > 1) {
				strTotalItemQtyAtViewOrder = strTotalItemQtyAtViewOrder + Integer.valueOf(strItemQtyAtViewOrder);
			} else {
				strTotalItemQtyAtViewOrder = Integer.valueOf(strItemQtyAtViewOrder);
			}
			Reporter.log("'ItemQty shipment line'=> Account Management Page->Order History->View Order=> "
					+ strItemQtyAtViewOrder);

		}
		Reporter.log("'Total ItemQty '=> Account Management Page->Order History->View Order=> "
				+ strTotalItemQtyAtViewOrder);

		OrderHistorySearchPage.click_ReorderLink();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		// Thread.sleep(5000);
		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.verifyStandardShippingOptionsPresent();

		String completeOrderReviewDetailsItemGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewDetails.ItemGrid");

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(completeOrderReviewDetailsItemGridXpath));

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + completeOrderReviewDetailsItemGridXpath, 30);

		List<WebElement> completeOrderReviewDetailsItemGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(completeOrderReviewDetailsItemGridXpath));

		for (int i = 0; i < completeOrderReviewDetailsItemGridList.size(); i++) {
			String strItemKeyAtCmpleteOrderpage = CompleteOrderPage
					.get_ItemKey(completeOrderReviewDetailsItemGridXpath, i + 1).getText();
			isProductDetailsMatch = viewOrderItemKeyList.contains(strItemKeyAtCmpleteOrderpage);
			matchStatus.add(String.valueOf(isProductDetailsMatch));

			Reporter.log("'ItemKey'=> Complete Order Page=> " + strItemKeyAtCmpleteOrderpage);

			try {
				strItemQtyAtCmpleteOrderpage = CompleteOrderPage
						.get_ItemQty(completeOrderReviewDetailsItemGridXpath, i + 1).getText();
			} catch (Exception e) {

				strItemQtyAtCmpleteOrderpage = CommonMethods.getAttributeValue(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.PackagedItemQty")),
						"value");
			}

			totalItemQtyAtCompleteOrederPage = totalItemQtyAtCompleteOrederPage
					+ Integer.valueOf(strItemQtyAtCmpleteOrderpage);

			Reporter.log(
					"'Total ItemQty'=> Complete Order Page => Item Details Section=> " + strItemQtyAtCmpleteOrderpage);
		}

		isProductDetailsMatch = String.valueOf(strTotalItemQtyAtViewOrder)
				.equals(String.valueOf(totalItemQtyAtCompleteOrederPage));

		matchStatus.add(String.valueOf(isProductDetailsMatch));

		if (isProductDetailsMatch = matchStatus.contains("false")) {

			Assert.assertFalse(isProductDetailsMatch,
					"'Product Details'=> 'Order History Page' && 'Complete Order Page' not match");

		} else {
			Reporter.log("'Product' Add=>'Order History Page' to 'Complete Order Page'");
		}

		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

		if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
		}

	}

	public static void VerifyOrderDetailsPageReorder_N24(int iTestCaseRow) throws Throwable {
		String strItemQtyAtViewOrder = "";
		String strItemQtyAtCmpleteOrderpage = "";
		int strTotalItemQtyAtViewOrder = 0;
		int totalItemQtyAtCompleteOrederPage = 0;
		ArrayList<String> viewOrderItemKeyList = new ArrayList<String>();
		// ArrayList<String> viewOrderItemQtyList = new ArrayList<String>();
		ArrayList<String> matchStatus = new ArrayList<String>();
		boolean isProductDetailsMatch = false;

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		@SuppressWarnings("unused")
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		String strCarrierName = "";
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}

		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_AddressType);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_PaymentType);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Extension);
		String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardName);
		String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CVC);
		String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Month);
		String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Year);
		String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardNumber);

		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetAsDefaultAddress));
		boolean isSameAsShipping = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isSameAsShipping));
		boolean flagSetCCForFutureUse = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetCCForFutureUse));
		boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetDefaultPaymentMethod));
		// String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();

		Thread.sleep(2000);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")));

		String strOrderNumber = OrderHistorySearchPage.get_OrderNumber(1,
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")
						+ "[" + 1 + "]",
				PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber")).getText();

		Reporter.log("Selected order for Reorder order number--> " + strOrderNumber);

		OrderHistorySearchPage.click_ViewOrderLink();

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey")));

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey"), 50);

		List<WebElement> viewOrderItemKey = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey")));
		for (int i = 0; i < viewOrderItemKey.size(); i++) {
			String strItemKeyAtViewOrder = viewOrderItemKey.get(i).getText();
			viewOrderItemKeyList.add(strItemKeyAtViewOrder);
			Reporter.log("'ItemKey'=> Account Management Page->Order History->View Order=> " + strItemKeyAtViewOrder);
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemQty")));

		List<WebElement> viewOrderQtyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemQty")));

		for (int i = 0; i < viewOrderQtyList.size(); i++) {
			strItemQtyAtViewOrder = viewOrderQtyList.get(i).getText();
			if (viewOrderQtyList.size() > 1) {
				strTotalItemQtyAtViewOrder = strTotalItemQtyAtViewOrder + Integer.valueOf(strItemQtyAtViewOrder);
			} else {
				strTotalItemQtyAtViewOrder = Integer.valueOf(strItemQtyAtViewOrder);
			}
			Reporter.log("'ItemQty shipment line'=> Account Management Page->Order History->View Order=> "
					+ strItemQtyAtViewOrder);

		}
		Reporter.log("'Total ItemQty '=> Account Management Page->Order History->View Order=> "
				+ strTotalItemQtyAtViewOrder);

		OrderHistorySearchPage.click_ReorderLink();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		// Thread.sleep(5000);
		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
				strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
				strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "",
				"");
		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.verifyStandardShippingOptionsPresent();

		String completeOrderReviewDetailsItemGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewDetails.ItemGrid");

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(completeOrderReviewDetailsItemGridXpath));

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + completeOrderReviewDetailsItemGridXpath, 30);

		List<WebElement> completeOrderReviewDetailsItemGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(completeOrderReviewDetailsItemGridXpath));

		for (int i = 0; i < completeOrderReviewDetailsItemGridList.size(); i++) {
			String strItemKeyAtCmpleteOrderpage = CompleteOrderPage
					.get_ItemKey(completeOrderReviewDetailsItemGridXpath, i + 1).getText();
			isProductDetailsMatch = viewOrderItemKeyList.contains(strItemKeyAtCmpleteOrderpage);
			matchStatus.add(String.valueOf(isProductDetailsMatch));

			Reporter.log("'ItemKey'=> Complete Order Page=> " + strItemKeyAtCmpleteOrderpage);

			try {
				strItemQtyAtCmpleteOrderpage = CompleteOrderPage
						.get_ItemQty(completeOrderReviewDetailsItemGridXpath, i + 1).getText();
			} catch (Exception e) {

				strItemQtyAtCmpleteOrderpage = CommonMethods.getAttributeValue(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.PackagedItemQty")),
						"value");
			}

			totalItemQtyAtCompleteOrederPage = totalItemQtyAtCompleteOrederPage
					+ Integer.valueOf(strItemQtyAtCmpleteOrderpage);

			Reporter.log(
					"'Total ItemQty'=> Complete Order Page => Item Details Section=> " + strItemQtyAtCmpleteOrderpage);
		}

		isProductDetailsMatch = String.valueOf(strTotalItemQtyAtViewOrder)
				.equals(String.valueOf(totalItemQtyAtCompleteOrederPage));

		matchStatus.add(String.valueOf(isProductDetailsMatch));

		if (isProductDetailsMatch = matchStatus.contains("false")) {

			Assert.assertFalse(isProductDetailsMatch,
					"'Product Details'=> 'Order History Page' && 'Complete Order Page' not match");

		} else {
			Reporter.log("'Product' Add=>'Order History Page' to 'Complete Order Page'");
		}

		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
				strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
				flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

		if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
		}

	}

	public static void verifyQuoteNoAtQuoteRetrievePageAndClickOnQuoteNumber(int quoteConfmtnPageQuoteNo)
			throws InterruptedException, ParseException {

		boolean isShowMoreItemButtonExist = false;

		boolean isQuoteNoPresent = false;

		int initialTotalQuoteGridCount = 0;
		int loopCount = 0;
		String strQuoteRetrievePagequoteNo = "";
		int quotesCountAfterPagination = 0;
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));

		List<WebElement> quotesGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
		System.out.println("quoteNumGridList => " + quotesGridList.size());
		initialTotalQuoteGridCount = quotesGridList.size();

		System.out.println("initialTotalquoteGridCount => " + initialTotalQuoteGridCount);

		for (int i = 1; i <= initialTotalQuoteGridCount; i++) {
			String strQuotesGridXpath = PropertyLoader.getInstance()
					.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid") + "[" + i + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strQuotesGridXpath));
			try {
				strQuoteRetrievePagequoteNo = AccountManagementPage.get_QuoteNumberElement(strQuotesGridXpath)
						.getText();
			} catch (Exception e) {
				System.out.println("Quote number is expired");

			}

			if (Integer.toString(quoteConfmtnPageQuoteNo).equals(strQuoteRetrievePagequoteNo)) {

				System.out.println(
						"Post Validation=> 'QuoteNumber's'=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  Match=> "
								+ strQuoteRetrievePagequoteNo);

				isQuoteNoPresent = true;
				AccountManagementPage.get_QuoteNumberElement(strQuotesGridXpath).click();

				break;
			}
		}
		if (!isQuoteNoPresent) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath")));

			isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath"),
					1);

			if (!isShowMoreItemButtonExist)

			{
				System.out.println(
						"Post Validation=> 'QuoteNumber's'=> 'QuoteConformation Page' & 'QuoteRetrieve Page' Not Match=> "
								+ quoteConfmtnPageQuoteNo);

				Assert.assertTrue(isQuoteNoPresent,
						"'QuoteNumber's'=> 'QuoteConformation Page' & 'QuoteRetrieve Page' Should Be Match ");
			} else {

				while (isShowMoreItemButtonExist && loopCount <= 5) {

					AccountManagementPage.click_ShowMoreButton();

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
					quotesGridList.clear();

					quotesGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
					System.out.println("quoteNumGridList => " + quotesGridList.size());

					int tempCnt = quotesGridList.size();
					quotesCountAfterPagination = tempCnt - initialTotalQuoteGridCount;

					System.out.println("initialTotalquoteGridCount => " + initialTotalQuoteGridCount);
					System.out.println("quotesCountAfterPagination => " + quotesCountAfterPagination);

					for (int j = initialTotalQuoteGridCount + 1; j <= tempCnt; j++) {
						String strQuotesGridXpath = PropertyLoader.getInstance()
								.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid") + "[" + j + "]";

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strQuotesGridXpath));
						try {
							strQuoteRetrievePagequoteNo = AccountManagementPage
									.get_QuoteNumberElement(strQuotesGridXpath).getText();
						} catch (Exception e) {
							System.out.println("Quote number is expired");

						}

						if (Integer.toString(quoteConfmtnPageQuoteNo).equals(strQuoteRetrievePagequoteNo)) {

							System.out.println(
									"Post Validation=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  QuoteNumber Matches=> "
											+ strQuoteRetrievePagequoteNo);

							isQuoteNoPresent = true;
							AccountManagementPage.get_QuoteNumberElement(strQuotesGridXpath).click();
							break;

						}
					}
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath")));

					isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("accountManagemantPage.RetriveQuotes.ShowMoreButtonXpath"),
							1);

					loopCount++;
				}
				Reporter.log(
						"Post Validation=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  QuoteNumber Not Matches=> "
								+ quoteConfmtnPageQuoteNo);
				Assert.assertTrue(isQuoteNoPresent,
						"Post Validation=> 'QuoteConformation Page' & 'QuoteRetrieve Page'  QuoteNumber Not Matches=> "
								+ quoteConfmtnPageQuoteNo);

			}

		}

	}

	public static void verifyShoppingListProductRedirectToPDP(int iTestCaseRow)
			throws Throwable, ParseException, InterruptedException {

		List<WebElement> shoppingListProduct = null;
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		String strTestCasename = ExcelUtils.getCellData(iTestCaseRow,
				ConstantVerifyAddToCartFunctionality.Col_TestCaseName);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);

		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		// String ItemKeyList = CommonMethods.getInputDataString();
		// boolean isLstNameVerified = false;
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();

	NavigateToAccountAdminPages("SHOPPING_LISTS");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 60);
		List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int noOfShoppingListTilecount = allShoppingListTilesList.size();

		if (noOfShoppingListTilecount == 1) {
			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + 1 + "]";
			shoppingListProduct = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(Xpath + PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ProductGridXpath")));
		}

		if (noOfShoppingListTilecount == 0 || (noOfShoppingListTilecount == 1 && shoppingListProduct.size() == 0)) {

			Reporter.log(
					"Shopping list not available /Single list contains no product, create new list and add product in it");

			SearchResultAction.navigateToPDPageByDynamicSearchItems("INPUT-USA-QAPRODDifferent_TypeItemList", 1, 1);

			Thread.sleep(500);

			ProductDetailsAction.selectListType("NEWLIST", strTestCasename, userName, password);

			getInstance().getDriver().navigate().refresh();

			NavigateToAccountAdminPages("SHOPPING_LISTS");
			Thread.sleep(3000);
			allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

			noOfShoppingListTilecount = allShoppingListTilesList.size();

		}

		for (int i = noOfShoppingListTilecount; i > 0; i--) {

			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";

			String strshoppingListNameXpath = Xpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strshoppingListNameXpath));

			shoppingListProduct = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(Xpath + PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ProductGridXpath")));

			if (shoppingListProduct.size() == 1) {
				// shoppingListProduct.get(0).click();
				CommonMethods.ForciblyClickElement(getInstance().getDriver(), shoppingListProduct.get(0));
			} else if (shoppingListProduct.size() == 0 && noOfShoppingListTilecount != 1) {
				continue;

			} else {
				int randomProductIndex = CommonMethods.getRandomInt(0, shoppingListProduct.size() - 1);

				// shoppingListProduct.get(randomProductIndex).click();
				CommonMethods.ForciblyClickElement(getInstance().getDriver(), shoppingListProduct.get(randomProductIndex));
			}

			break;

		}
		Reporter.log("Verify PDP page break");
		boolean isPDPPageBreaks = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.Uibreak.PrimeCatXapth"), 5);

		Assert.assertFalse(isPDPPageBreaks, "Shooping list-> select one product -> PDP page breaks");

	}

	public static void verifyShoppingListProductRedirectToPDP_N24(int iTestCaseRow)
			throws Throwable, ParseException, InterruptedException {

		List<WebElement> shoppingListProduct = null;

		String strTestCasename = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		// String ItemKeyList = CommonMethods.getInputDataString();
		// boolean isLstNameVerified = false;
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		ViewCartAction.deleteAllItemsInShoppingCart();

		NavigateToAccountAdminPages("SHOPPING_LISTS");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 60);
		List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int noOfShoppingListTilecount = allShoppingListTilesList.size();

		if (noOfShoppingListTilecount == 1) {
			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + 1 + "]";
			shoppingListProduct = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(Xpath + PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ProductGridXpath")));
		}

		if (noOfShoppingListTilecount == 0 || (noOfShoppingListTilecount == 1 && shoppingListProduct.size() == 0)) {

			Reporter.log(
					"Shopping list not available /Single list contains no product, create new list and add product in it");

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1("INPUT-USA-QAPRODDifferent_TypeItemList", 1, 1);

			Thread.sleep(500);

			ProductDetailsAction.selectListType("NEWLIST", strTestCasename, strUserName, strPassword);

			getInstance().getDriver().navigate().refresh();

			NavigateToAccountAdminPages("SHOPPING_LISTS");
			Thread.sleep(3000);
			allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

			noOfShoppingListTilecount = allShoppingListTilesList.size();

		}

		for (int i = noOfShoppingListTilecount; i > 0; i--) {

			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";

			String strshoppingListNameXpath = Xpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strshoppingListNameXpath));

			shoppingListProduct = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(Xpath + PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ProductGridXpath")));

			if (shoppingListProduct.size() == 1) {
				// shoppingListProduct.get(0).click();
				CommonMethods.ForciblyClickElement(getInstance().getDriver(), shoppingListProduct.get(0));
			} else if (shoppingListProduct.size() == 0 && noOfShoppingListTilecount != 1) {
				continue;

			} else {
				int randomProductIndex = CommonMethods.getRandomInt(0, shoppingListProduct.size() - 1);

				// shoppingListProduct.get(randomProductIndex).click();
				CommonMethods.ForciblyClickElement(getInstance().getDriver(), shoppingListProduct.get(randomProductIndex));
			}

			break;

		}
		Reporter.log("Verify PDP page break");
		boolean isPDPPageBreaks = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.Uibreak.PrimeCatXapth"), 5);

		Assert.assertFalse(isPDPPageBreaks, "Shooping list-> select one product -> PDP page breaks");

	}

	public static void verifyMegamenuShopAllCatChangesToOldNavigationOnLeftMenuLinkClick(int iTestCaseRow)
			throws Throwable, ParseException, InterruptedException {
		SoftAssert objSA = new SoftAssert();
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);

		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		// String ItemKeyList = CommonMethods.getInputDataString();
		// boolean isLstNameVerified = false;
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		Assert.assertTrue(LoginGecWebAction.isuserLoggedIn(),
				"'Login page'--> Enter credentials--> Click signin CTA--> 'Home page' displayed.");

		String strAccountMgmtleftmenuLinkList = PropertyLoader.getInstance()
				.getProperty("AccountManagementPage.LeftmenuLinkList");
		String[] accountMgmtleftmenuLinkArray = {};

		accountMgmtleftmenuLinkArray = strAccountMgmtleftmenuLinkList.split(",");

		for (int i = 0; i < accountMgmtleftmenuLinkArray.length; i++) {

			String accountMgmtleftmenuLink = accountMgmtleftmenuLinkArray[i];

			try {
				NavigateToLeftSideManuAccountAdminPages(accountMgmtleftmenuLink);
			} catch (Exception e) {
				System.out.println("Link not availlable");
			}

			if (accountMgmtleftmenuLink
					.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("OrderHistoryLinkText"))) {

				OrderHistorySearchPage.click_ViewOrderLink();

			}
			boolean isoldCategoreyNavigationPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("MegaMenu.OldCategoryNavigationXpath"), 3);

			objSA.assertFalse(isoldCategoreyNavigationPresent,
					"Link click-> " + accountMgmtleftmenuLink + " Mega menu-> 'Old categorey navigation' present");
		}

		objSA.assertAll();
	}

	public static void verifyMegamenuShopAllCatChangesToOldNavigationOnLeftMenuLinkClick_N24(int iTestCaseRow)
			throws Throwable, ParseException, InterruptedException {
		SoftAssert objSA = new SoftAssert();
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		// String ItemKeyList = CommonMethods.getInputDataString();
		// boolean isLstNameVerified = false;
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		Assert.assertTrue(LoginGecWebAction.isuserLoggedIn(),
				"'Login page'--> Enter credentials--> Click signin CTA--> 'Home page' displayed.");

		String strAccountMgmtleftmenuLinkList = PropertyLoader.getInstance()
				.getProperty("AccountManagementPage.LeftmenuLinkList");
		String[] accountMgmtleftmenuLinkArray = {};

		accountMgmtleftmenuLinkArray = strAccountMgmtleftmenuLinkList.split(",");

		for (int i = 0; i < accountMgmtleftmenuLinkArray.length; i++) {

			String accountMgmtleftmenuLink = accountMgmtleftmenuLinkArray[i];

			try {
				NavigateToLeftSideManuAccountAdminPages(accountMgmtleftmenuLink);
			} catch (Exception e) {
				System.out.println("Link not availlable");
			}

			if (accountMgmtleftmenuLink
					.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("OrderHistoryLinkText"))) {

				OrderHistorySearchPage.click_ViewOrderLink();

			}
			boolean isoldCategoreyNavigationPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("MegaMenu.OldCategoryNavigationXpath"), 3);

			objSA.assertFalse(isoldCategoreyNavigationPresent,
					"Link click-> " + accountMgmtleftmenuLink + " Mega menu-> 'Old categorey navigation' present");
		}

		objSA.assertAll();
	}

	public static void VerifyAccountMgmtAddCreditCard(String strCardHolderName) throws Throwable {
		Thread.sleep(3000);
		boolean isCardAddedSucessFully = false;
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));
		List<WebElement> allCardTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));

		int noOfCCTileCount = allCardTilesList.size();

		for (int i = noOfCCTileCount; i > 0; i--) {

			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPre") + "[" + i + "]"
					+ PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardTileXpathPost");

			String strCreditCadrHolderNameXpath = Xpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName");

			String strCCHolderName = AccountManagementPage.get_CardHolderNameElement(strCreditCadrHolderNameXpath)
					.getText();

			if (CommonMethods.getStringTrimmingSpaces(strCCHolderName)
					.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(strCardHolderName))) {

				Reporter.log("Card added sucessfully with card holder name--> " + strCardHolderName);
				isCardAddedSucessFully = true;
			}
			// String strCreditCardNumber =
			// AccountManagementPage.get_CardNumberElement(strCreditCadrHolderNameXpath)
			// .getText();

		}

		Assert.assertTrue(isCardAddedSucessFully, "Card added sucessfully");

	}

	public static void verifyShoppingListAllItemAddToCart(int iTestCaseRow) throws Throwable {

		Map<String, String> productDetails = new HashMap<String, String>();
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		SoftAssert objSA = new SoftAssert();
		boolean isItemFoundAtShoppingCart = false;
		boolean isItemKeyPresent = false;
		String strShoppingListProductName = "";
		String ItemKeyList = "";

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA_CA);
		}
		String strWishListName = "Test List";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		addProductTolistIfCountLessThandesiredAndClickTheSame(ItemKeyList, strWishListName, 3);

		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");
		Thread.sleep(1000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		for (int j = 1; j <= shoppingListProductDetailsTileList.size(); j++) {
			String strEstShippingMsg = CommonMethods
					.getStringTrimmingSpaces(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(strProductDetailsTile + "[" + j + "]"
											+ "//*[@class='deliveryInfo inlineOnDesktop']//*[@class='bold']"),
									"")
							.getText());
			System.out.println("strEstShippingMsg--> " + strEstShippingMsg);
			boolean isOutOfStockItemPresent = strEstShippingMsg.contains("Outofstock");

			if (!isOutOfStockItemPresent) {

				String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, j)
						.getText();
				System.out.println("strProductKey-> " + strProductKey);
				String strProductName = CommonMethods.getStringTrimmingSpaces(
						AccountManagementPage.get_ManageListProductName(strProductDetailsTile, j).getText());
				productDetails.put(strProductKey, strProductName);
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.Checkbox")),
						"ShoppingListItemCheckbox");
			}

		}

		System.out.println("productDetails--> " + productDetails);

		AccountManagementPage.click_ManageListAddAllItemsToCart();
		SearchResultPage.click_ViewCartCheckOutButton();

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
			objSA.assertTrue(intshoppingCartCount == shoppingListProductDetailsTileList.size(),
					"'Shopping cart'-> Product tile count match with 'shopping list' tile");
			Thread.sleep(4000);

			String itemKey_ShoppingCart = "";
			String itemName_ShoppingCart = "";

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
					isItemKeyPresent = productDetails.containsKey(itemKey_ShoppingCart);
					objSA.assertTrue(isItemKeyPresent,
							"ItemKey=> 'Shopping cart'" + itemKey_ShoppingCart + " match with 'Shopping list'");
					strShoppingListProductName = productDetails.get(itemKey_ShoppingCart);

					itemName_ShoppingCart = CommonMethods.getStringTrimmingSpaces(
							ViewCartPage.get_ShoppingCartItemName(strShoppingCartGridXpath).getText());
					System.out.println("Product  Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);

					if (itemName_ShoppingCart.equalsIgnoreCase(strShoppingListProductName)) {
						System.out.println("Post Validation=> ItemName=> 'Shooping list'=>" + strShoppingListProductName
								+ " match with 'ShoppingCart'=> " + itemName_ShoppingCart);

						isItemFoundAtShoppingCart = true;

					}

					objSA.assertTrue(isItemFoundAtShoppingCart,
							"Shopping list item name => " + strShoppingListProductName + " Present at shopping cart");
					isItemFoundAtShoppingCart = false;

				} else {
					System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
				}

			}

		} else {
			System.out.println(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not  successfully added from shopping list to cart");
			Reporter.log(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from shopping list to cart ");
			Assert.fail("Post validation==> Cart is empty And Items not added from shopping list to cart");
		}
		objSA.assertAll();
	}

	public static void verifyShoppingListAllItemAddToCart_N24(int iTestCaseRow) throws Throwable {

		Map<String, String> productDetails = new HashMap<String, String>();

		SoftAssert objSA = new SoftAssert();
		boolean isItemFoundAtShoppingCart = false;
		boolean isItemKeyPresent = false;
		String strShoppingListProductName = "";
		String strTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
		}
		boolean isCreateNewList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isCreateNewList));

		boolean isAllItemAddedToSameList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isAllItemAddedToSameList));

		String strWishListName = "";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		// addProductTolistIfCountLessThandesiredAndClickTheSame(strItemKeyList,
		// strWishListName, 3);
		addProductTolistIfCountLessThandesiredAndClickTheSame_V2(strItemKeyList, strWishListName, 3, strTestCaseName,
				strUserName, strPassword, isCreateNewList, isAllItemAddedToSameList);
		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");
		Thread.sleep(1000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		for (int j = 1; j <= shoppingListProductDetailsTileList.size(); j++) {
			String strEstShippingMsg = CommonMethods
					.getStringTrimmingSpaces(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(strProductDetailsTile + "[" + j + "]"
											+ "//*[@class='deliveryInfo inlineOnDesktop']//*[@class='bold']"),
									"")
							.getText());
			System.out.println("strEstShippingMsg--> " + strEstShippingMsg);
			boolean isOutOfStockItemPresent = strEstShippingMsg.contains("Outofstock");

			if (!isOutOfStockItemPresent) {

				String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, j)
						.getText();
				System.out.println("strProductKey-> " + strProductKey);
				String strProductName = CommonMethods.getStringTrimmingSpaces(
						AccountManagementPage.get_ManageListProductName(strProductDetailsTile, j).getText());
				productDetails.put(strProductKey, strProductName);
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.Checkbox")),
						"ShoppingListItemCheckbox");
			}

		}

		System.out.println("productDetails--> " + productDetails);

		AccountManagementPage.click_ManageListAddAllItemsToCart();
		SearchResultPage.click_ViewCartCheckOutButton();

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
			objSA.assertTrue(intshoppingCartCount == shoppingListProductDetailsTileList.size(),
					"'Shopping cart'-> Product tile count match with 'shopping list' tile");
			Thread.sleep(4000);

			String itemKey_ShoppingCart = "";
			String itemName_ShoppingCart = "";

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
					isItemKeyPresent = productDetails.containsKey(itemKey_ShoppingCart);
					objSA.assertTrue(isItemKeyPresent,
							"ItemKey=> 'Shopping cart'" + itemKey_ShoppingCart + " match with 'Shopping list'");
					strShoppingListProductName = productDetails.get(itemKey_ShoppingCart);

					itemName_ShoppingCart = CommonMethods.getStringTrimmingSpaces(
							ViewCartPage.get_ShoppingCartItemName(strShoppingCartGridXpath).getText());
					System.out.println("Product  Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);

					if (itemName_ShoppingCart.equalsIgnoreCase(strShoppingListProductName)) {
						System.out.println("Post Validation=> ItemName=> 'Shooping list'=>" + strShoppingListProductName
								+ " match with 'ShoppingCart'=> " + itemName_ShoppingCart);

						isItemFoundAtShoppingCart = true;

					}

					objSA.assertTrue(isItemFoundAtShoppingCart,
							"Shopping list item name => " + strShoppingListProductName + " Present at shopping cart");
					isItemFoundAtShoppingCart = false;

				} else {
					System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
				}

			}

		} else {
			System.out.println(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not  successfully added from shopping list to cart");
			Reporter.log(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from shopping list to cart ");
			Assert.fail("Post validation==> Cart is empty And Items not added from shopping list to cart");
		}
		objSA.assertAll();
	}

	public static void verifyShoppingListAllItemAddToCartChangeQty(int iTestCaseRow) throws Throwable {

		Map<String, String> productDetails = new HashMap<String, String>();
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		SoftAssert objSA = new SoftAssert();
		boolean isItemFoundAtShoppingList = false;
		boolean isItemKeyPresent = false;
		String strShoppingListProductQty = "";
		String ItemKeyList = "";

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA_CA);
		}
		String strWishListName = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.NewlyCreatedListName");

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		addProductTolistIfCountLessThandesiredAndClickTheSame(ItemKeyList, strWishListName, 3);

		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		for (int j = 1; j <= shoppingListProductDetailsTileList.size(); j++) {

			String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, j).getText();
			System.out.println("strProductKey-> " + strProductKey);

			AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j).click();
			List<WebElement> productqtyList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyList")));
			System.out.println("productqtyList-->" + productqtyList);
			int randomIndex = CommonMethods.getRandomInt(0, productqtyList.size() - 1);
			String strRandemleySelectedQty = productqtyList.get(randomIndex).getText();
			System.out.println("Qty select--> " + strRandemleySelectedQty);

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), productqtyList.get(randomIndex));
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), productqtyList.get(randomIndex));
			productqtyList.get(randomIndex).click();

			if (strRandemleySelectedQty.contains("+")) {
				strShoppingListProductQty = AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j)
						.getAttribute("value");

				System.out.println("strShoppingListProductQty--> " + strShoppingListProductQty);

				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyCount")),
						Keys.DELETE, "");
				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyCount")),
						Keys.BACK_SPACE, "");
				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyCount")),
						Keys.BACK_SPACE, "");
				AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j)
						.sendKeys(String.valueOf(CommonMethods.getRandomInt(11, 20)));
				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyCount")),
						Keys.TAB, "");

				Thread.sleep(500);
				strShoppingListProductQty = AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j)
						.getAttribute("value");
			} else {
				Thread.sleep(500);
				strShoppingListProductQty = AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j)
						.getText();
			}

			Reporter.log("Selected Qty--> " + strShoppingListProductQty);
			productDetails.put(strProductKey, strShoppingListProductQty);

			AccountManagementPage.click_ManageListAddToCart(strProductDetailsTile, j);
			Thread.sleep(1000);
			SearchResultPage.click_AddedCartContinueShoppingButton();

		}

		System.out.println("productDetails--> " + productDetails);

		ViewCartPage.click_ViewCartImage();

		Reporter.log("'Shopping cart'-> Verify all items with updated qty present or not");
		boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 5);

		Thread.sleep(2000);
		boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

			List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int intshoppingCartCount = tr_collection_ShoppingCart.size();

			Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART =>  " + intshoppingCartCount);
			System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " + intshoppingCartCount);

			objSA.assertTrue(intshoppingCartCount == shoppingListProductDetailsTileList.size(),
					"'Shopping cart'-> Product tile count match with 'shopping list' tile");
			Thread.sleep(4000);

			String itemKey_ShoppingCart = "";

			int itemQty_ShoppingCart = 0;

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
					isItemKeyPresent = productDetails.containsKey(itemKey_ShoppingCart);
					objSA.assertTrue(isItemKeyPresent,
							"ItemKey=> 'Shopping cart'" + itemKey_ShoppingCart + " match with 'Shopping list'");
					strShoppingListProductQty = productDetails.get(itemKey_ShoppingCart);

					itemQty_ShoppingCart = Integer.parseInt(
							ViewCartPage.get_ShoppingCartItemQty(strShoppingCartGridXpath).getAttribute("value"));
					System.out.println("Product  Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);

					if (itemQty_ShoppingCart == (Integer.parseInt(strShoppingListProductQty))) {
						System.out.println("Post Validation=> ItemQty=> 'Shooping list'=>" + strShoppingListProductQty
								+ " match with 'ShoppingCart'=> " + itemQty_ShoppingCart);

						isItemFoundAtShoppingList = true;

					}

					objSA.assertTrue(isItemFoundAtShoppingList,
							"'Shopping cart' item key => " + itemKey_ShoppingCart + " having qty=> "
									+ itemQty_ShoppingCart + " match with 'shopping list qty=> "
									+ strShoppingListProductQty);
					isItemFoundAtShoppingList = false;

				} else {
					System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
				}

			}

		} else {
			System.out.println(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from Shopping list page to cart");
			Reporter.log(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from Shopping list page to cart ");
			Assert.fail("Post validation==> Cart is empty And Items not added from Shopping list page to cart");
		}
		objSA.assertAll();
	}

	public static void verifyShoppingListAllItemAddToCartChangeQty_N24(int iTestCaseRow) throws Throwable {

		Map<String, String> productDetails = new HashMap<String, String>();

		SoftAssert objSA = new SoftAssert();
		boolean isItemFoundAtShoppingList = false;
		boolean isItemKeyPresent = false;
		String strShoppingListProductQty = "";
		String strTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
		}

		boolean isCreateNewList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isCreateNewList));

		boolean isAllItemAddedToSameList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isAllItemAddedToSameList));

		String strWishListName = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.NewlyCreatedListName");

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		// addProductTolistIfCountLessThandesiredAndClickTheSame(strItemKeyList,
		// strWishListName, 3);
		addProductTolistIfCountLessThandesiredAndClickTheSame_V2(strItemKeyList, strWishListName, 3, strTestCaseName,
				strUserName, strPassword, isCreateNewList, isAllItemAddedToSameList);
		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		for (int j = 1; j <= shoppingListProductDetailsTileList.size(); j++) {

			String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, j).getText();
			System.out.println("strProductKey-> " + strProductKey);
			try {
				AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j).click();
			} catch (Exception e) {
				CommonMethods.ForciblyClickElement(getInstance().getDriver(),
						AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j));
			}

			List<WebElement> productqtyList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyList")));
			System.out.println("productqtyList-->" + productqtyList);
			int randomIndex = CommonMethods.getRandomInt(0, productqtyList.size() - 1);
			String strRandemleySelectedQty = productqtyList.get(randomIndex).getText();
			System.out.println("Qty select--> " + strRandemleySelectedQty);
			try {
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), productqtyList.get(randomIndex));
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), productqtyList.get(randomIndex));
				productqtyList.get(randomIndex).click();
			} catch (Exception e) {
				CommonMethods.ForciblyClickElement(getInstance().getDriver(), productqtyList.get(randomIndex));
			}

			if (strRandemleySelectedQty.contains("+")) {
				strShoppingListProductQty = AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j)
						.getAttribute("value");

				System.out.println("strShoppingListProductQty--> " + strShoppingListProductQty);

				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyCount")),
						Keys.DELETE, "");
				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyCount")),
						Keys.BACK_SPACE, "");
				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyCount")),
						Keys.BACK_SPACE, "");
				AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j)
						.sendKeys(String.valueOf(CommonMethods.getRandomInt(11, 20)));
				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(strProductDetailsTile + "[" + j + "]" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.QtyCount")),
						Keys.TAB, "");

				Thread.sleep(500);
				strShoppingListProductQty = AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j)
						.getAttribute("value");
			} else {
				Thread.sleep(500);
				strShoppingListProductQty = AccountManagementPage.get_ManageListProductQty(strProductDetailsTile, j)
						.getText();
			}

			Reporter.log("Selected Qty--> " + strShoppingListProductQty);
			productDetails.put(strProductKey, strShoppingListProductQty);

			AccountManagementPage.click_ManageListAddToCart(strProductDetailsTile, j);
			Thread.sleep(1000);
			SearchResultPage.click_AddedCartContinueShoppingButton();

		}

		System.out.println("productDetails--> " + productDetails);

		ViewCartPage.click_ViewCartImage();

		Reporter.log("'Shopping cart'-> Verify all items with updated qty present or not");
		boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 5);

		Thread.sleep(2000);
		boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

			List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int intshoppingCartCount = tr_collection_ShoppingCart.size();

			Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART =>  " + intshoppingCartCount);
			System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " + intshoppingCartCount);

			objSA.assertTrue(intshoppingCartCount == shoppingListProductDetailsTileList.size(),
					"'Shopping cart'-> Product tile count match with 'shopping list' tile");
			Thread.sleep(4000);

			String itemKey_ShoppingCart = "";

			int itemQty_ShoppingCart = 0;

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
					isItemKeyPresent = productDetails.containsKey(itemKey_ShoppingCart);
					objSA.assertTrue(isItemKeyPresent,
							"ItemKey=> 'Shopping cart'" + itemKey_ShoppingCart + " match with 'Shopping list'");
					strShoppingListProductQty = productDetails.get(itemKey_ShoppingCart);

					itemQty_ShoppingCart = Integer.parseInt(
							ViewCartPage.get_ShoppingCartItemQty(strShoppingCartGridXpath).getAttribute("value"));
					System.out.println("Product  Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);

					if (itemQty_ShoppingCart == (Integer.parseInt(strShoppingListProductQty))) {
						System.out.println("Post Validation=> ItemQty=> 'Shooping list'=>" + strShoppingListProductQty
								+ " match with 'ShoppingCart'=> " + itemQty_ShoppingCart);

						isItemFoundAtShoppingList = true;

					}

					objSA.assertTrue(isItemFoundAtShoppingList,
							"'Shopping cart' item key => " + itemKey_ShoppingCart + " having qty=> "
									+ itemQty_ShoppingCart + " match with 'shopping list qty=> "
									+ strShoppingListProductQty);
					isItemFoundAtShoppingList = false;

				} else {
					System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
				}

			}

		} else {
			System.out.println(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from Shopping list page to cart");
			Reporter.log(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from Shopping list page to cart ");
			Assert.fail("Post validation==> Cart is empty And Items not added from Shopping list page to cart");
		}
		objSA.assertAll();
	}

	public static void addProductTolistIfCountLessThandesiredAndClickTheSame(String ItemKeyList, String strWishListName,
			int noOfItemsAdded) throws Throwable, ParseException {
		List<WebElement> allShoppingListTilesList;
		String strShoopingListName;
		String strMainShoopingListName;
		String strshoppingListNameXpath;
		int randomIndex = 0;
		Thread.sleep(4000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 10);

		allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int shoopingListCount = allShoppingListTilesList.size();

		if (shoopingListCount < 1) {

			addSearchProductInWishList(ItemKeyList, strWishListName, true);
			NavigateToAccountAdminPages("SHOPPING_LISTS");
			CommonMethods
					.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"),
							10);

			allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

			strMainShoopingListName = strWishListName;

		} else {

			randomIndex = CommonMethods.getRandomInt(1, 6);
			if (shoopingListCount < 6)
				randomIndex = CommonMethods.getRandomInt(1, shoopingListCount);

			String strShoppingListTileXpath = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + randomIndex + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strShoppingListTileXpath));

			String strNumberOfItemsInShoopingListXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListitemsXpath");

			strshoppingListNameXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strshoppingListNameXpath, 5);

			strShoopingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).getText();
			strMainShoopingListName = strShoopingListName;
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + strNumberOfItemsInShoopingListXpath, 10);

			String strNumberOfItemsInShoopingList = AccountManagementPage
					.get_NoOfItemsInShoopingListElement(strNumberOfItemsInShoopingListXpath).getText();

			int numberOfItemsInCurrentshoopingListCount = CommonMethods.getNumericValue(strNumberOfItemsInShoopingList);

			if (numberOfItemsInCurrentshoopingListCount < noOfItemsAdded) {
				addSearchProductInWishList(ItemKeyList, strMainShoopingListName, false);
				NavigateToAccountAdminPages("SHOPPING_LISTS");

			}

		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 50);

		for (int i = 1; i <= allShoppingListTilesList.size(); i++) {
			String strShoppingListTileXpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";
			strshoppingListNameXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strshoppingListNameXpath, 5);

			strShoopingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).getText();

			System.out.println("strShoopingListName--> " + strShoopingListName);
			if (strShoopingListName.equalsIgnoreCase(strMainShoopingListName)) {
				Thread.sleep(5000);
				try {
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath));
					AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).click();

				} catch (ElementClickInterceptedException e) {
					Thread.sleep(3000);
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath));
					// AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).click();
					CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strshoppingListNameXpath),
							strShoopingListName);
				}
				break;
			}

		}
	}

	public static void addProductTolistIfCountLessThandesiredAndClickTheSame_V1(String ItemKeyList,
			String strWishListName, int noOfItemsAdded, String strTestCaseName, String strUserName, String strPassword)
			throws Throwable, ParseException {
		List<WebElement> allShoppingListTilesList;
		String strShoopingListName;
		String strMainShoopingListName;
		String strshoppingListNameXpath;
		int randomIndex = 0;
		int loopCount = 1;
		boolean isShoppingListLinkPresent = false;
		Thread.sleep(4000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 10);

		allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int shoopingListCount = allShoppingListTilesList.size();

		if (shoopingListCount < 1) {

			// addSearchProductInWishList_V1(ItemKeyList, strWishListName, true,
			// strTestCaseName, strUserName,
			// strPassword);
			strMainShoopingListName = SearchResultAction.addSearchProductInWishList_V1(ItemKeyList, strWishListName,
					false, strTestCaseName, strUserName, strPassword);
			NavigateToAccountAdminPages("SHOPPING_LISTS");
			CommonMethods
					.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"),
							10);

			allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

			// strMainShoopingListName = strWishListName;

		} else {

			randomIndex = CommonMethods.getRandomInt(1, 6);
			if (shoopingListCount < 6)
				randomIndex = CommonMethods.getRandomInt(1, shoopingListCount);

			String strShoppingListTileXpath = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + randomIndex + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strShoppingListTileXpath));

			String strNumberOfItemsInShoopingListXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListitemsXpath");

			strshoppingListNameXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strshoppingListNameXpath, 5);

			strShoopingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).getText();
			strMainShoopingListName = strShoopingListName;
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + strNumberOfItemsInShoopingListXpath, 10);

			String strNumberOfItemsInShoopingList = AccountManagementPage
					.get_NoOfItemsInShoopingListElement(strNumberOfItemsInShoopingListXpath).getText();

			int numberOfItemsInCurrentshoopingListCount = CommonMethods.getNumericValue(strNumberOfItemsInShoopingList);

			if (numberOfItemsInCurrentshoopingListCount < noOfItemsAdded) {

				SearchResultAction.addSearchProductInWishList_V1(ItemKeyList, strMainShoopingListName, false,
						strTestCaseName, strUserName, strPassword);
				NavigateToAccountAdminPages("SHOPPING_LISTS");

			}

		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 50);

		for (int i = 1; i <= allShoppingListTilesList.size(); i++) {
			String strShoppingListTileXpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";
			strshoppingListNameXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strshoppingListNameXpath, 5);

			strShoopingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).getText();

			System.out.println("strShoopingListName--> " + strShoopingListName);
			if (strShoopingListName.equalsIgnoreCase(strMainShoopingListName)) {
				Thread.sleep(5000);
				do {

					CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strshoppingListNameXpath),
							strShoopingListName);

					isShoppingListLinkPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==" + strshoppingListNameXpath, 2);
					System.err.println("loopCount --> " + loopCount);
					loopCount++;
				} while (isShoppingListLinkPresent && loopCount <= 6);
				break;
			}

		}
	}

	public static void addProductTolistIfCountLessThandesiredAndClickTheSame_V2(String ItemKeyList,
			String strWishListName, int noOfItemsAdded, String strTestCaseName, String strUserName, String strPassword,
			boolean isCreateNewList, boolean isAllItemAddedToSameList) throws Throwable, ParseException {
		List<WebElement> allShoppingListTilesList;
		String strShoopingListName;
		String strMainShoopingListName;
		String strshoppingListNameXpath;
		int randomIndex = 0;
		int loopCount = 1;
		boolean isShoppingListLinkPresent = false;
		Thread.sleep(4000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 10);

		allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int shoopingListCount = allShoppingListTilesList.size();

		if (shoopingListCount < 1) {

			// addSearchProductInWishList_V1(ItemKeyList, strWishListName, true,
			// strTestCaseName, strUserName,
			// strPassword);

			strMainShoopingListName = SearchResultAction.addSearchProductInWishList_V2(strTestCaseName, ItemKeyList,
					strUserName, strPassword, strWishListName, isCreateNewList, isAllItemAddedToSameList);
			NavigateToAccountAdminPages("SHOPPING_LISTS");
			CommonMethods
					.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"),
							10);

			allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

			// strMainShoopingListName = strWishListName;

		} else {

			randomIndex = CommonMethods.getRandomInt(1, 6);
			if (shoopingListCount < 6)
				randomIndex = CommonMethods.getRandomInt(1, shoopingListCount);

			String strShoppingListTileXpath = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + randomIndex + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strShoppingListTileXpath));

			String strNumberOfItemsInShoopingListXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListitemsXpath");

			strshoppingListNameXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strshoppingListNameXpath, 5);

			strShoopingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).getText();
			strMainShoopingListName = strShoopingListName;
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + strNumberOfItemsInShoopingListXpath, 10);

			String strNumberOfItemsInShoopingList = AccountManagementPage
					.get_NoOfItemsInShoopingListElement(strNumberOfItemsInShoopingListXpath).getText();

			int numberOfItemsInCurrentshoopingListCount = CommonMethods.getNumericValue(strNumberOfItemsInShoopingList);

			if (numberOfItemsInCurrentshoopingListCount < noOfItemsAdded) {

				// SearchResultAction.addSearchProductInWishList_V1(ItemKeyList,
				// strMainShoopingListName, false,
				// strTestCaseName, strUserName, strPassword);

				SearchResultAction.addSearchProductInWishList_V2(strTestCaseName, ItemKeyList, strUserName, strPassword,
						strWishListName, isCreateNewList, isAllItemAddedToSameList);
				NavigateToAccountAdminPages("SHOPPING_LISTS");

			}

		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 50);

		for (int i = 1; i <= allShoppingListTilesList.size(); i++) {
			String strShoppingListTileXpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";
			strshoppingListNameXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strshoppingListNameXpath, 5);

			strShoopingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).getText();

			System.out.println("strShoopingListName--> " + strShoopingListName);
			if (strShoopingListName.equalsIgnoreCase(strMainShoopingListName)) {
				Thread.sleep(5000);
				do {

					CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strshoppingListNameXpath),
							strShoopingListName);

					isShoppingListLinkPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==" + strshoppingListNameXpath, 2);
					System.err.println("loopCount --> " + loopCount);
					loopCount++;
				} while (isShoppingListLinkPresent && loopCount <= 6);
				break;
			}

		}
	}

	public static String addSearchProductInWishList(String ItemKeyList, String strWishListName,
			boolean isAddedToNewList) throws Throwable {
		String[] arraySearchElements = {};
		int intListLength;
		String criteria;
		String SearchElement;

		if (ItemKeyList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemKeyList);

		} else {
			criteria = ItemKeyList;
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		intListLength = arraySearchElements.length;
		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];
			CommonMethods.handleFeedBackSurveyPopup_New();
			SearchResultAction.navigateToSearchResultPageFromSearchBar(SearchElement);

			try {

				boolean isItemAlreadyAddedToWishList = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("SearchResultPage.ProductAddedToWishlistIcon"),
						2);

				if (isItemAlreadyAddedToWishList) {
					SearchResultPage.click_WishListIcon(1);
					Thread.sleep(5000);

				}

				CommonMethods.handleFeedBackSurveyPopup_New();

				boolean isWishListSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistSection"), 1);
				if (!isWishListSectionPresent) {
					Thread.sleep(2000);
					SearchResultPage.click_WishListIcon(1);
				}

				// SearchResultPage.click_WishListIcon(1);

				boolean isLoginSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 1);

				if (isLoginSectionPresent) {
					String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
					strWishListName = addedToListSucessMsg
							.substring(
									addedToListSucessMsg
											.indexOf(PropertyLoader.getInstance()
													.getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
											+ 2)
							.trim();

					System.out.println("newLstName=> " + strWishListName);

				} else {

					List<WebElement> wishListNameList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("SearchResultPage.WishlistSection.ShoppingListNameList")));
					// if (k < 1 && !isExistingListPresent) {
					int wishListCount = wishListNameList.size();
					if (wishListCount == 0 || isAddedToNewList) {
						SearchResultPage.click_WishListCreateListLink();
						boolean isSurveyPopupDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.SurveyPopup"),
								5);
						if (isSurveyPopupDisplayed) {

							CommonMethods.handleFeedBackSurveyPopup_New();

							isWishListSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
									"xpath==" + PropertyLoader.getInstance()
											.getProperty("SearchResultPage.WishlistSection"),
									1);
							if (!isWishListSectionPresent) {
								Thread.sleep(2000);
								SearchResultPage.click_WishListIcon(1);
							}

							SearchResultPage.click_WishListCreateListLink();
						}
						SearchResultPage.enter_wishListName(strWishListName);
						SearchResultPage.click_WishListSave();

					} else {

						for (int i = 0; i < wishListCount; i++) {

							System.out.println("wishListName--> " + wishListNameList.get(i).getText());
							if (wishListNameList.get(i).getText().equalsIgnoreCase(strWishListName)) {
								CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
										wishListNameList.get(i));
								CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
										wishListNameList.get(i));
								wishListNameList.get(i).click();
								break;
							}
						}
					}
				}

			} catch (Exception e) {
				System.out.println("Item not present");
			}

		}

		return strWishListName;
	}

	public static void verifyShoppingListFewItemsAddToCart(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		String ItemKeyList = "";

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA_CA);
		}
		String strWishListName = "Test List";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		shoppingListManageListAddToCart(ItemKeyList, strWishListName, false);
	}

	public static void verifyShoppingListFewItemsAddToCart_N24(int iTestCaseRow) throws Throwable {
		String strTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
		}

		boolean isCreateNewList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isCreateNewList));

		boolean isAllItemAddedToSameList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isAllItemAddedToSameList));
		// String strWishListName = "Test List";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		// shoppingListManageListAddToCart(strItemKeyList, strWishListName,
		// false);
		shoppingListManageListAddToCart_New(strItemKeyList, "", false, strTestCaseName, strUserName, strPassword,
				isCreateNewList, isAllItemAddedToSameList);
	}

	public static void verifyShoppingListSingleItemAddToCart(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		String ItemKeyList = "";

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA_CA);
		}
		String strWishListName = "Test List";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		shoppingListManageListAddToCart(ItemKeyList, strWishListName, true);
	}

	public static void verifyShoppingListSingleItemAddToCart_N24(int iTestCaseRow) throws Throwable {
		String strTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
		}

		boolean isCreateNewList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isCreateNewList));

		boolean isAllItemAddedToSameList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isAllItemAddedToSameList));

		// String strWishListName = "Test List";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		// shoppingListManageListAddToCart(strItemKeyList, strWishListName,
		// true);
		shoppingListManageListAddToCart_New(strItemKeyList, "", true, strTestCaseName, strUserName, strPassword,
				isCreateNewList, isAllItemAddedToSameList);

	}

	public static void verifyShoppingListCreateSharedList(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		// String ItemKeyList="";
		ArrayList<String> sharedMembersEmailIdList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		int randomIndex = 0;
		int selectCount = 0;
		int noOfCheckboxTobeSelect = 0;
		boolean isSharedListPresent = false;
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
			// ItemKeyList=ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantAccountManagement.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
			// ItemKeyList=ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantAccountManagement.Col_SearchKey_QA_CA);
		}
		String strWishListName = "Test Shared List" + CommonMethods.getMixedRandomString(3)
				+ CommonMethods.getCurrentDateTimeHHMM();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");

		AccountManagementPage.click_CreateNewList();
		AccountManagementPage.enter_ListName(strWishListName);
		List<WebElement> listTypeNameList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.ListTypeNamesList")));

		for (int i = 0; i < listTypeNameList.size(); i++) {
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), listTypeNameList.get(i));
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), listTypeNameList.get(i));
			String strListTypeName = listTypeNameList.get(i).getText();
			System.out.println("strListTypeName--> " + strListTypeName);
			if (strListTypeName.equalsIgnoreCase(PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.ListTypesharedlisttext"))) {

				CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.ListTypeNamesList") + "["
						+ (i + 1) + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.ListTypeRadioButton")),
						"ListType" + strListTypeName + "RadioButton");
				break;
			}
		}

		boolean isSharedMembersPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid"),
				2);
		Assert.assertTrue(isSharedMembersPresent, "Create 'shared list' Shared members present");

		List<WebElement> sharedMembersList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid")));
		int sharedMembersListcount = sharedMembersList.size();

		if (sharedMembersListcount < 4) {
			noOfCheckboxTobeSelect = CommonMethods.getRandomInt(1, sharedMembersList.size());
		} else {
			noOfCheckboxTobeSelect = CommonMethods.getRandomInt(1, sharedMembersList.size() - 3);
		}
		System.out.println("noOfCheckboxTobeSelect--> " + noOfCheckboxTobeSelect);
		while (selectCount < noOfCheckboxTobeSelect) {
			randomIndex = CommonMethods.getRandomInt(0, sharedMembersList.size() - 1);

			System.out.println("sharedMembersEmailId-> " + sharedMembersList.get(randomIndex).getText());
			sharedMembersEmailIdList.add(sharedMembersList.get(randomIndex).getText());
			if (!(CommonMethods.isCheckboxChecked(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid") + "["
					+ (randomIndex + 1) + "]" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersCheckbox"))))) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
						.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid")
						+ "[" + (randomIndex + 1) + "]" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersCheckbox")));
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid")
						+ "[" + (randomIndex + 1) + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersCheckbox")),
						"SharedMemberCheckbox");
				Thread.sleep(500);
				selectCount++;
			}
		}

		AccountManagementPage.click_CreateListSaveChanges();

		System.out.println("sharedMembersEmailIdList--> " + sharedMembersEmailIdList);

		// **** Uncomment this code once create role create password link issue
		// resolved 29 sep 2023

		Reporter.log("Verify Shared list present or not in selected members account");

		for (int i = 0; i < sharedMembersEmailIdList.size(); i++) {

			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			LoginGecWebPage.click_SignoutButton();

			// **If home page displayed instead of login page for checkout flow
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();

			LoginGecWebAction.enterUserCredentialsAndSignIn(sharedMembersEmailIdList.get(i), password);

			NavigateToAccountAdminPages("SHOPPING_LISTS");
			Thread.sleep(1000);
			List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

			int noOfShoppingListTilecount = allShoppingListTilesList.size();

			for (int j = 1; j <= noOfShoppingListTilecount; j++) {

				String Xpath = PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + j + "]";

				String strshoppingListNameXpath = Xpath + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
				String strshoppingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath)
						.getText();

				if (strshoppingListName.equalsIgnoreCase(strWishListName)) {
					isSharedListPresent = true;
					break;
				}

			}

			objSA.assertTrue(isSharedListPresent,
					"Shared members account mail id--> " + sharedMembersEmailIdList.get(i) + " Shared list present");
			isSharedListPresent = false;
		}

		objSA.assertAll();
	}

	public static void verifyShoppingListCreateSharedList_N24(int iTestCaseRow) throws Throwable {
		ArrayList<String> sharedMembersEmailIdList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		int randomIndex = 0;
		int selectCount = 0;
		int noOfCheckboxTobeSelect = 0;
		boolean isSharedListPresent = false;

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);

		}
		String strWishListName = "Test Shared List" + CommonMethods.getMixedRandomString(3)
				+ CommonMethods.getCurrentDateTimeHHMM();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");

		AccountManagementPage.click_CreateNewList();
		AccountManagementPage.enter_ListName(strWishListName);
		List<WebElement> listTypeNameList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.ListTypeNamesList")));

		for (int i = 0; i < listTypeNameList.size(); i++) {
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), listTypeNameList.get(i));
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), listTypeNameList.get(i));
			String strListTypeName = listTypeNameList.get(i).getText();
			System.out.println("strListTypeName--> " + strListTypeName);
			if (strListTypeName.equalsIgnoreCase(PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.ListTypesharedlisttext"))) {

				CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.ListTypeNamesList") + "["
						+ (i + 1) + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.ListTypeRadioButton")),
						"ListType" + strListTypeName + "RadioButton");
				break;
			}
		}

		boolean isSharedMembersPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid"),
				2);
		Assert.assertTrue(isSharedMembersPresent, "Create 'shared list' Shared members present");

		List<WebElement> sharedMembersList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid")));
		int sharedMembersListcount = sharedMembersList.size();

		if (sharedMembersListcount < 4) {
			noOfCheckboxTobeSelect = CommonMethods.getRandomInt(1, sharedMembersList.size());
		} else {
			noOfCheckboxTobeSelect = CommonMethods.getRandomInt(1, sharedMembersList.size() - 3);
		}
		System.out.println("noOfCheckboxTobeSelect--> " + noOfCheckboxTobeSelect);
		while (selectCount < noOfCheckboxTobeSelect) {
			randomIndex = CommonMethods.getRandomInt(0, sharedMembersList.size() - 1);

			System.out.println("sharedMembersEmailId-> " + sharedMembersList.get(randomIndex).getText());
			sharedMembersEmailIdList.add(sharedMembersList.get(randomIndex).getText());
			if (!(CommonMethods.isCheckboxChecked(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid") + "["
					+ (randomIndex + 1) + "]" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersCheckbox"))))) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
						.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid")
						+ "[" + (randomIndex + 1) + "]" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersCheckbox")));
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersEmailid")
						+ "[" + (randomIndex + 1) + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.ShoppingList.CreateNewList.SharedMembersCheckbox")),
						"SharedMemberCheckbox");
				Thread.sleep(500);
				selectCount++;
			}
		}

		AccountManagementPage.click_CreateListSaveChanges();

		System.out.println("sharedMembersEmailIdList--> " + sharedMembersEmailIdList);

		// **** Uncomment this code once create role create password link issue
		// resolved 29 sep 2023

		Reporter.log("Verify Shared list present or not in selected members account");

		for (int i = 0; i < sharedMembersEmailIdList.size(); i++) {

			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			LoginGecWebPage.click_SignoutButton();

			// **If home page displayed instead of login page for checkout flow
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();

			LoginGecWebAction.enterUserCredentialsAndSignIn(sharedMembersEmailIdList.get(i), strPassword);

			NavigateToAccountAdminPages("SHOPPING_LISTS");
			Thread.sleep(1000);
			List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

			int noOfShoppingListTilecount = allShoppingListTilesList.size();

			for (int j = 1; j <= noOfShoppingListTilecount; j++) {

				String Xpath = PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + j + "]";

				String strshoppingListNameXpath = Xpath + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
				String strshoppingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath)
						.getText();

				if (strshoppingListName.equalsIgnoreCase(strWishListName)) {
					isSharedListPresent = true;
					break;
				}

			}

			objSA.assertTrue(isSharedListPresent,
					"Shared members account mail id--> " + sharedMembersEmailIdList.get(i) + " Shared list present");
			isSharedListPresent = false;
		}

		objSA.assertAll();
	}

	public static void shoppingListManageListAddToCart(String ItemKeyList, String strWishListName,
			boolean isSingleItemAdded) throws Throwable, ParseException, InterruptedException {
		Map<String, String> productDetails = new HashMap<String, String>();
		SoftAssert objSA = new SoftAssert();
		boolean isItemKeyPresent = false;
		int selectCount = 0;
		String strShoppingListProductName;
		boolean isItemFoundAtShoppingList = false;
		addProductTolistIfCountLessThandesiredAndClickTheSame(ItemKeyList, strWishListName, 3);
		// addProductTolistIfCountLessThandesiredAndClickTheSame_V1(ItemKeyList,
		// strWishListName, 3, strTestCaseName,
		// strUserName, strPassword);
		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");
		Thread.sleep(5000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		int noOfItemSelect = CommonMethods.getRandomInt(2, shoppingListProductDetailsTileList.size() - 1);
		System.out.println("Number of items to be select--> " + noOfItemSelect);
		while (selectCount < noOfItemSelect) {
			int randomIndex = CommonMethods.getRandomInt(1, shoppingListProductDetailsTileList.size());
			String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, randomIndex)
					.getText();
			System.out.println("strProductKey-> " + strProductKey);
			String strProductName = CommonMethods.getStringTrimmingSpaces(
					AccountManagementPage.get_ManageListProductName(strProductDetailsTile, randomIndex).getText());
			productDetails.put(strProductKey, strProductName);
			if (!(CommonMethods.isCheckboxChecked(getInstance().getDriver(),
					By.xpath(strProductDetailsTile + "[" + randomIndex + "]" + PropertyLoader.getInstance().getProperty(
							"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.Checkbox"))))) {
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strProductDetailsTile + "[" + randomIndex + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.Checkbox")),
						"ShoppingListItemCheckbox");
				selectCount++;
			}
			if (isSingleItemAdded) {
				break;
			}
		}

		System.out.println("productDetails--> " + productDetails);

		AccountManagementPage.click_ManageListFooterSectionAddAllItemsToCart();
		Thread.sleep(3000);
		SearchResultPage.click_ViewCartCheckOutButton();

		Reporter.log("'Shopping cart'-> Verify item(s)present or not");

		boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 5);
		boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

			List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int intshoppingCartCount = tr_collection_ShoppingCart.size();

			Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART =>  " + intshoppingCartCount);
			System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " + intshoppingCartCount);
			objSA.assertTrue(intshoppingCartCount == selectCount,
					"'Shopping cart'-> Product tile count match with 'shopping list' tile");
			Thread.sleep(4000);

			String itemKey_ShoppingCart = "";
			String itemName_ShoppingCart = "";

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
					System.out.println("Product Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);
					isItemKeyPresent = productDetails.containsKey(itemKey_ShoppingCart);
					objSA.assertTrue(isItemKeyPresent,
							"ItemKey=> 'Shopping cart'" + itemKey_ShoppingCart + " match with 'Shopping list'");
					strShoppingListProductName = productDetails.get(itemKey_ShoppingCart);

					itemName_ShoppingCart = CommonMethods.getStringTrimmingSpaces(
							ViewCartPage.get_ShoppingCartItemName(strShoppingCartGridXpath).getText());

					if (itemName_ShoppingCart.equalsIgnoreCase(strShoppingListProductName)) {
						System.out.println("Post Validation=> ItemName=> 'Shooping list'=>" + strShoppingListProductName
								+ " match with 'ShoppingCart'=> " + itemName_ShoppingCart);

						isItemFoundAtShoppingList = true;

					}

					objSA.assertTrue(isItemFoundAtShoppingList, "'Shopping list' item name => "
							+ strShoppingListProductName + " Present at 'shopping cart'");
					isItemFoundAtShoppingList = false;

				} else {
					System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
				}

			}

		} else {
			System.out.println(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not  successfully added from 'Manage Shopping list'  page to cart");
			Reporter.log(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from 'Manage Shopping list'  page to cart ");
			Assert.fail(
					"Post validation==> Cart is empty And Items not added from 'Manage Shopping list'  page to cart");
		}
		objSA.assertAll();
	}

	public static void shoppingListManageListAddToCart_New(String ItemKeyList, String strWishListName,
			boolean isSingleItemAdded, String strTestCaseName, String strUserName, String strPassword,
			boolean isCreateNewList, boolean isAllItemAddedToSameList)
			throws Throwable, ParseException, InterruptedException {
		Map<String, String> productDetails = new HashMap<String, String>();
		SoftAssert objSA = new SoftAssert();
		boolean isItemKeyPresent = false;
		int selectCount = 0;
		String strShoppingListProductName;
		boolean isItemFoundAtShoppingList = false;
		// addProductTolistIfCountLessThandesiredAndClickTheSame(ItemKeyList,
		// strWishListName, 3);
		// addProductTolistIfCountLessThandesiredAndClickTheSame_V1(ItemKeyList,
		// strWishListName, 3, strTestCaseName,
		// strUserName, strPassword);

		addProductTolistIfCountLessThandesiredAndClickTheSame_V2(ItemKeyList, strWishListName, 3, strTestCaseName,
				strUserName, strPassword, isCreateNewList, isAllItemAddedToSameList);
		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");
		Thread.sleep(5000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		int noOfItemSelect = CommonMethods.getRandomInt(2, shoppingListProductDetailsTileList.size() - 1);
		System.out.println("Number of items to be select--> " + noOfItemSelect);
		while (selectCount < noOfItemSelect) {
			int randomIndex = CommonMethods.getRandomInt(1, shoppingListProductDetailsTileList.size());
			String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, randomIndex)
					.getText();
			System.out.println("strProductKey-> " + strProductKey);
			String strProductName = CommonMethods.getStringTrimmingSpaces(
					AccountManagementPage.get_ManageListProductName(strProductDetailsTile, randomIndex).getText());
			productDetails.put(strProductKey, strProductName);
			if (!(CommonMethods.isCheckboxChecked(getInstance().getDriver(),
					By.xpath(strProductDetailsTile + "[" + randomIndex + "]" + PropertyLoader.getInstance().getProperty(
							"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.Checkbox"))))) {
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strProductDetailsTile + "[" + randomIndex + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.Checkbox")),
						"ShoppingListItemCheckbox");
				selectCount++;
			}
			if (isSingleItemAdded) {
				break;
			}
		}

		System.out.println("productDetails--> " + productDetails);

		AccountManagementPage.click_ManageListFooterSectionAddAllItemsToCart();
		Thread.sleep(3000);
		SearchResultPage.click_ViewCartCheckOutButton();

		Reporter.log("'Shopping cart'-> Verify item(s)present or not");

		boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 5);
		boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

			List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int intshoppingCartCount = tr_collection_ShoppingCart.size();

			Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART =>  " + intshoppingCartCount);
			System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " + intshoppingCartCount);
			objSA.assertTrue(intshoppingCartCount == selectCount,
					"'Shopping cart'-> Product tile count match with 'shopping list' tile");
			Thread.sleep(4000);

			String itemKey_ShoppingCart = "";
			String itemName_ShoppingCart = "";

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
					System.out.println("Product Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);
					isItemKeyPresent = productDetails.containsKey(itemKey_ShoppingCart);
					objSA.assertTrue(isItemKeyPresent,
							"ItemKey=> 'Shopping cart'" + itemKey_ShoppingCart + " match with 'Shopping list'");
					strShoppingListProductName = productDetails.get(itemKey_ShoppingCart);

					itemName_ShoppingCart = CommonMethods.getStringTrimmingSpaces(
							ViewCartPage.get_ShoppingCartItemName(strShoppingCartGridXpath).getText());

					if (itemName_ShoppingCart.equalsIgnoreCase(strShoppingListProductName)) {
						System.out.println("Post Validation=> ItemName=> 'Shooping list'=>" + strShoppingListProductName
								+ " match with 'ShoppingCart'=> " + itemName_ShoppingCart);

						isItemFoundAtShoppingList = true;

					}

					objSA.assertTrue(isItemFoundAtShoppingList, "'Shopping list' item name => "
							+ strShoppingListProductName + " Present at 'shopping cart'");
					isItemFoundAtShoppingList = false;

				} else {
					System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
				}

			}

		} else {
			System.out.println(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not  successfully added from 'Manage Shopping list'  page to cart");
			Reporter.log(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from 'Manage Shopping list'  page to cart ");
			Assert.fail(
					"Post validation==> Cart is empty And Items not added from 'Manage Shopping list'  page to cart");
		}
		objSA.assertAll();
	}

	public static void verifyShoppingListManageListRemoveItems(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		String ItemKeyList = "";

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA_CA);
		}
		String strWishListName = "Test List";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		shoppingListManageListRemoveItem(ItemKeyList, strWishListName, false);
	}

	public static void verifyShoppingListManageListRemoveItems_N24(int iTestCaseRow) throws Throwable {
		String strTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
		}

		boolean isCreateNewList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isCreateNewList));

		boolean isAllItemAddedToSameList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isAllItemAddedToSameList));
		// String strWishListName = "Test List";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		// shoppingListManageListRemoveItem(strItemKeyList, strWishListName,
		// false);
		shoppingListManageListRemoveItem_New(strItemKeyList, "", false, strTestCaseName, strUserName, strPassword,
				isCreateNewList, isAllItemAddedToSameList);
	}

	public static void shoppingListManageListRemoveItem(String ItemKeyList, String strWishListName,
			boolean isSingleItemRemove) throws Throwable, ParseException, InterruptedException {
		Map<String, String> productDetails = new HashMap<String, String>();
		SoftAssert objSA = new SoftAssert();
		// boolean isItemKeyPresent=false;
		int selectCount = 0;
		// String strShoppingListProductName;
		// boolean isItemFoundAtShoppingList=false;
		int beforeItemRemoveTileCount = 0;
		int afterItemRemoveTileCount = 0;
		addProductTolistIfCountLessThandesiredAndClickTheSame(ItemKeyList, strWishListName, 3);

		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		beforeItemRemoveTileCount = shoppingListProductDetailsTileList.size();
		int noOfItemSelect = CommonMethods.getRandomInt(2, shoppingListProductDetailsTileList.size() - 1);
		System.out.println("Number of items to be select--> " + noOfItemSelect);
		while (selectCount < noOfItemSelect) {
			int randomIndex = CommonMethods.getRandomInt(1, shoppingListProductDetailsTileList.size());
			String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, randomIndex)
					.getText();

			System.out.println("strProductKey-> " + strProductKey);
			String strProductName = CommonMethods.getStringTrimmingSpaces(
					AccountManagementPage.get_ManageListProductName(strProductDetailsTile, randomIndex).getText());
			productDetails.put(strProductKey, strProductName);

			AccountManagementPage.click_ManageListRemove(strProductDetailsTile, randomIndex);
			System.out.println("Remove product itemkey--> " + strProductKey);
			Reporter.log("Remove product itemkey--> " + strProductKey);
			shoppingListProductDetailsTileList.clear();
			Thread.sleep(1000);
			// CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
			// "xpath=="+strProductDetailsTile, 10);
			shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strProductDetailsTile));
			afterItemRemoveTileCount = shoppingListProductDetailsTileList.size();
			objSA.assertTrue(beforeItemRemoveTileCount != afterItemRemoveTileCount,
					"Shopping list-> Manage list-> After remove item from list product tile count not match");

			beforeItemRemoveTileCount = afterItemRemoveTileCount;

			selectCount++;

			if (isSingleItemRemove) {
				break;
			}
		}
		shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		for (int i = 1; i <= shoppingListProductDetailsTileList.size(); i++) {
			String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, i).getText();

			System.out.println("IsRemovedItemKeyPresent--> " + productDetails.containsKey(strProductKey));
			System.out.println("strProductKey-> " + strProductKey);
			objSA.assertFalse(productDetails.containsKey(strProductKey),
					"'Shopping list' Removed Product having itemkey--> " + strProductKey + " Present");

		}

		System.out.println("productDetails--> " + productDetails);

		// shoppingListProductDetailsTileList =
		// CommonMethods.getAllElements(driver,
		// By.xpath(strProductDetailsTile));
		//
		// productDetails.clear();
		//
		// System.out.println("productDetails--> "+productDetails);
		//
		// for (int j = 1; j <= shoppingListProductDetailsTileList.size(); j++)
		// {
		//
		// String
		// strProductKey=AccountManagementPage.get_ManageListProductKey(strProductDetailsTile,
		// j).getText();
		// System.out.println("strProductKey-> "+strProductKey);
		// String
		// strProductName=CommonMethods.getStringTrimmingSpaces(AccountManagementPage.get_ManageListProductName(strProductDetailsTile,
		// j).getText());
		// productDetails.put(strProductKey, strProductName);
		//// CommonMethods.clickElement(driver,
		// By.xpath(strProductDetailsTile+"["+j+"]"+PropertyLoader.getInstance()
		//// .getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile.Checkbox")),
		// "ShoppingListItemCheckbox");
		//
		// }
		//
		//
		// System.out.println("productDetails--> "+productDetails);
		//
		// AccountManagementPage.click_ManageListAddAllItemsToCart();
		// SearchResultPage.click_ViewCartCheckOutButton();
		//
		//
		// boolean isCartEmptyMsgPresent =
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"),
		// 5);
		// boolean isShoopingCartGridPresent =
		// CommonMethods.isElementPresentbyCount(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));
		//
		// if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {
		//
		// List<WebElement> tr_collection_ShoppingCart =
		// driver.findElements(
		// By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));
		//
		// int intshoppingCartCount = tr_collection_ShoppingCart.size();
		//
		//
		// Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART => " +
		// intshoppingCartCount);
		// System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " +
		// intshoppingCartCount);
		// objSA.assertTrue(intshoppingCartCount==shoppingListProductDetailsTileList.size(),
		// "'Shopping cart'-> Product tile count match with 'shopping list'
		// tile");
		// Thread.sleep(4000);
		//
		//
		// String itemKey_ShoppingCart = "";
		// String itemName_ShoppingCart = "";
		//
		// for (int i = 1; i <=intshoppingCartCount; i++) {
		//
		//
		// String strShoppingCartGridXpath = PropertyLoader.getInstance()
		// .getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]";
		//
		// boolean isShoopingCartItemExist =
		// CommonMethods.isElementPresentbyCount(driver,
		// By.xpath(strShoppingCartGridXpath));
		//
		// System.out.println("strShoppingCartGridXpath=> " +
		// strShoppingCartGridXpath
		// + " \n isShoopingCartItemExist=> " + isShoopingCartItemExist);
		//
		// if (isShoopingCartItemExist) {
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(strShoppingCartGridXpath));
		//
		// itemKey_ShoppingCart =
		// ViewCartPage.get_ShoppingCartItemKey(strShoppingCartGridXpath).getText();
		// isItemKeyPresent=productDetails.containsKey(itemKey_ShoppingCart);
		// objSA.assertTrue(isItemKeyPresent, "ItemKey=> 'Shopping cart'-> "
		// +itemKey_ShoppingCart +" match with 'Shopping list'");
		// strShoppingListProductName =
		// productDetails.get(itemKey_ShoppingCart);
		//
		// itemName_ShoppingCart=CommonMethods.getStringTrimmingSpaces(ViewCartPage.get_ShoppingCartItemName(strShoppingCartGridXpath).getText());
		// System.out.println("Product Itemkey On Shopping Cart => " +
		// itemKey_ShoppingCart);
		//
		// if
		// (itemName_ShoppingCart.equalsIgnoreCase(strShoppingListProductName))
		// {
		// System.out.println(
		// "Post Validation=> ItemName=> 'Shooping list'=>" +
		// strShoppingListProductName
		// + " match with 'ShoppingCart'=> " + itemName_ShoppingCart);
		//
		// isItemFoundAtShoppingList = true;
		//
		//
		// }
		//
		// objSA.assertTrue(isItemFoundAtShoppingList,
		// "Shopping list item name => " + strShoppingListProductName + "
		// Present at shopping cart");
		// isItemFoundAtShoppingList = false;
		//
		// } else {
		// System.out.println("Item doesn't find strShoppingCartGridXpath=> " +
		// strShoppingCartGridXpath);
		// }
		//
		// }
		//
		//
		// } else {
		// System.out.println(
		// "Post validation==> Shopping Cart :- Cart is empty And The Item not
		// successfully added from document to cart");
		// Reporter.log(
		// "Post validation==> Shopping Cart :- Cart is empty And The Item not
		// successfully added from document to cart ");
		// Assert.fail("Post validation==> Cart is empty And Items not added
		// from document to cart");
		// }
		objSA.assertAll();
	}

	public static void shoppingListManageListRemoveItem_New(String ItemKeyList, String strWishListName,
			boolean isSingleItemRemove, String strTestCaseName, String strUserName, String strPassword,
			boolean isCreateNewList, boolean isAllItemAddedToSameList)
			throws Throwable, ParseException, InterruptedException {
		Map<String, String> productDetails = new HashMap<String, String>();
		SoftAssert objSA = new SoftAssert();
		// boolean isItemKeyPresent=false;
		int selectCount = 0;
		// String strShoppingListProductName;
		// boolean isItemFoundAtShoppingList=false;
		int beforeItemRemoveTileCount = 0;
		int afterItemRemoveTileCount = 0;
		// addProductTolistIfCountLessThandesiredAndClickTheSame(ItemKeyList,
		// strWishListName, 3);

		// addProductTolistIfCountLessThandesiredAndClickTheSame_V1(ItemKeyList,
		// strWishListName, 3, strTestCaseName,
		// strUserName, strPassword);
		addProductTolistIfCountLessThandesiredAndClickTheSame_V2(ItemKeyList, strWishListName, 3, strTestCaseName,
				strUserName, strPassword, isCreateNewList, isAllItemAddedToSameList);

		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		beforeItemRemoveTileCount = shoppingListProductDetailsTileList.size();
		int noOfItemSelect = CommonMethods.getRandomInt(2, shoppingListProductDetailsTileList.size() - 1);
		System.out.println("Number of items to be select--> " + noOfItemSelect);
		while (selectCount < noOfItemSelect) {
			int randomIndex = CommonMethods.getRandomInt(1, shoppingListProductDetailsTileList.size());
			String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, randomIndex)
					.getText();

			System.out.println("strProductKey-> " + strProductKey);
			String strProductName = CommonMethods.getStringTrimmingSpaces(
					AccountManagementPage.get_ManageListProductName(strProductDetailsTile, randomIndex).getText());
			productDetails.put(strProductKey, strProductName);

			AccountManagementPage.click_ManageListRemove(strProductDetailsTile, randomIndex);
			System.out.println("Remove product itemkey--> " + strProductKey);
			Reporter.log("Remove product itemkey--> " + strProductKey);
			shoppingListProductDetailsTileList.clear();
			Thread.sleep(1000);
			// CommonMethods.waitTillMultipleElementIsVisible(driver,
			// "xpath=="+strProductDetailsTile, 10);
			shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strProductDetailsTile));
			afterItemRemoveTileCount = shoppingListProductDetailsTileList.size();
			objSA.assertTrue(beforeItemRemoveTileCount != afterItemRemoveTileCount,
					"Shopping list-> Manage list-> After remove item from list product tile count not match");

			beforeItemRemoveTileCount = afterItemRemoveTileCount;

			selectCount++;

			if (isSingleItemRemove) {
				break;
			}
		}
		shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		for (int i = 1; i <= shoppingListProductDetailsTileList.size(); i++) {
			String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, i).getText();

			System.out.println("IsRemovedItemKeyPresent--> " + productDetails.containsKey(strProductKey));
			System.out.println("strProductKey-> " + strProductKey);
			objSA.assertFalse(productDetails.containsKey(strProductKey),
					"'Shopping list' Removed Product having itemkey--> " + strProductKey + " Present");

		}

		System.out.println("productDetails--> " + productDetails);

		objSA.assertAll();
	}

	public static void AddCreditCardAndVerifyAtChekoutPage(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		SoftAssert objSA = new SoftAssert();
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		String paymentType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_PaymentType);
		String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey);
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA_CA);
		}
		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);

		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);
		// String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToLeftSideManuAccountAdminPages("PAYMENT_OPTIONS");
		AccountManagementPage.click_NewCreditCardLink();

		Map<String, String> cardDetails = CompleteOrderAction.AddCreditCard(iTestCaseRow, true, paymentType,
				inputRandomCardNoWithType);

		System.out.println("Credit Card Added...");
		SearchResultAction.multipleItemsAddToCart(itemKeyList, 1, 1);
		ViewCartPage.click_ViewShoppingCartCheckOutButton();
		Thread.sleep(1000);
		/**
		 * If account does n't have any address to handle add address section
		 * add this _sandesh 25June2024
		 **/
		CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
		boolean isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
				20);

		if (isDefaultCardGridPresent) {

			String strCardHolderName = CompleteOrderPage.get_DefaultCCHolderName().getText();
			strCardHolderName = CommonMethods.getStringTrimmingSpaces(strCardHolderName);
			boolean isCardHolderNameMatch = cardDetails.containsKey(strCardHolderName);

			objSA.assertTrue(isCardHolderNameMatch,
					"Card added on 'Account mgmgt page'Card holder name at 'checkout page'-> " + strCardHolderName
							+ " Match");

			if (isCardHolderNameMatch) {
				String strCardNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();

				String strAccmgmtCardNumber = cardDetails.get(strCardHolderName);
				System.out.println("Acc mgmgt card no--> " + strAccmgmtCardNumber);
				strCardNumber = CommonMethods.getStringTrimmingSpaces(strCardNumber);
				strCardNumber = String.valueOf(CommonMethods.getNumericValue(strCardNumber));

				strAccmgmtCardNumber = strAccmgmtCardNumber.substring(strAccmgmtCardNumber.length() - 4);

				System.out.println("Acc mgmgt card last four no--> " + strAccmgmtCardNumber);
				boolean isCardNumberMatch = Integer.parseInt(strCardNumber) == Integer.parseInt(strAccmgmtCardNumber);
				System.out.println("isCardNumberMatch--> " + isCardNumberMatch);
				objSA.assertTrue(isCardNumberMatch,
						"Card added on 'Account mgmt page'Card number at 'checkout page' last four digit -> "
								+ strCardNumber + " Match");
			}

		} else {
			Assert.assertTrue(isDefaultCardGridPresent, "'Order details page'-> Default CC grid present");
		}

	}

	public static void AddCreditCardAndVerifyAtChekoutPage_N24(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		String strCarrierName = "";
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_PaymentType);
		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_AddressType);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Extension);
		String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardName);
		String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CVC);
		String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Month);
		String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Year);
		// String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantAccountManagement_N24.Col_CardNumber);

		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetAsDefaultAddress));
		boolean isSameAsShipping = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isSameAsShipping));
		boolean flagSetCCForFutureUse = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetCCForFutureUse));
		boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetDefaultPaymentMethod));
		// String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToLeftSideManuAccountAdminPages("PAYMENT_OPTIONS");
		AccountManagementPage.click_NewCreditCardLink();
		String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
		Map<String, String> cardDetails = CompleteOrderAction.AddCreditCard_NS24V2(strTestCase, paymentType,
				inputRandomCardNoWithType, strCardHolderName, strAddressLine1, strAddressLine2, strCVC, strMonth,
				strYear, strZipcode, isSameAsShipping, flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
		System.out.println("Credit Card Added...");
		SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
		ViewCartPage.click_ViewShoppingCartCheckOutButton();
		Thread.sleep(1000);
		/**
		 * If account does n't have any address to handle add address section
		 * add this _sandesh 25June2024
		 **/
		CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
				strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
				strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "",
				"");
		boolean isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
				20);

		if (isDefaultCardGridPresent) {
			strCardHolderName = "";
			strCardHolderName = CompleteOrderPage.get_DefaultCCHolderName().getText();
			strCardHolderName = CommonMethods.getStringTrimmingSpaces(strCardHolderName);
			boolean isCardHolderNameMatch = cardDetails.containsKey(strCardHolderName);

			objSA.assertTrue(isCardHolderNameMatch,
					"Card added on 'Account mgmgt page'Card holder name at 'checkout page'-> " + strCardHolderName
							+ " Match");

			if (isCardHolderNameMatch) {
				String strCardNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();

				String strAccmgmtCardNumber = cardDetails.get(strCardHolderName);
				System.out.println("Acc mgmgt card no--> " + strAccmgmtCardNumber);
				strCardNumber = CommonMethods.getStringTrimmingSpaces(strCardNumber);
				strCardNumber = String.valueOf(CommonMethods.getNumericValue(strCardNumber));

				strAccmgmtCardNumber = strAccmgmtCardNumber.substring(strAccmgmtCardNumber.length() - 4);

				System.out.println("Acc mgmgt card last four no--> " + strAccmgmtCardNumber);
				boolean isCardNumberMatch = Integer.parseInt(strCardNumber) == Integer.parseInt(strAccmgmtCardNumber);
				System.out.println("isCardNumberMatch--> " + isCardNumberMatch);
				objSA.assertTrue(isCardNumberMatch,
						"Card added on 'Account mgmt page'Card number at 'checkout page' last four digit -> "
								+ strCardNumber + " Match");
			}

		} else {
			Assert.assertTrue(isDefaultCardGridPresent, "'Order checkout page'-> Default CC grid present");
		}

	}

	public static void AddAddressAndVerifyAtCheckoutPage(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		SoftAssert objSA = new SoftAssert();
		String defaultAddressGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid");
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		// String paymentType=ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantAccountManagement.Col_PaymentType);
		// String inputRandomCardNoWithType =
		// PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey);
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA_CA);
		}
		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);

		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);
		// String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
		AccountManagementPage.click_NewAddressLink();
		Map<String, String> addressDetails = CompleteOrderAction.AddNewAddressDetails(iTestCaseRow);
		Thread.sleep(3000);
		SearchResultAction.multipleItemsAddToCart(itemKeyList, 1, 1);
		ViewCartPage.click_ViewShoppingCartCheckOutButton();
		Thread.sleep(5000);
		boolean isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + defaultAddressGridXpath, 20);
		Assert.assertTrue(isDefaultAddressGridPresent, ",Checkout page' Default address grid present");

		String strcheckoutZipCode = String
				.valueOf(CompleteOrderPage.get_DefaultAddressZipcode(defaultAddressGridXpath).getText());
		strcheckoutZipCode = CommonMethods
				.getStringTrimmingSpaces(strcheckoutZipCode.substring(strcheckoutZipCode.lastIndexOf(",") + 1));
		if (!ConstantMain.Is_CA_Locale) {
			strcheckoutZipCode = String.valueOf(CommonMethods.getNumericValue(strcheckoutZipCode));
		}
		boolean isDefaultAddressZipcodeMatch = addressDetails.containsKey(strcheckoutZipCode);

		objSA.assertTrue(isDefaultAddressZipcodeMatch,
				"Account mgmt-> add address-> Set as default-> checkout-> default address-> zipcode/postalcode-> "
						+ strcheckoutZipCode + " match");
		String strAccmgmtAddressHolderName = addressDetails.get(strcheckoutZipCode);
		System.out.println("strAccmgmtAddressHolderName-> " + strAccmgmtAddressHolderName);
		String strcheckoutAddressHolderName = CompleteOrderPage.get_DefaultAddressHolderName(defaultAddressGridXpath)
				.getText().replaceAll("[^A-Z^a-z^0-9]", "");
		strcheckoutAddressHolderName = CommonMethods.getStringTrimmingSpaces(strcheckoutAddressHolderName);

		System.out.println("strcheckoutAddressHolderName-> " + strcheckoutAddressHolderName);

		objSA.assertTrue(strAccmgmtAddressHolderName.equalsIgnoreCase(strcheckoutAddressHolderName),
				"Add address-> Set as default-> 'Account mgmt'-> AccmgmtAddressHolderName-> "
						+ strAccmgmtAddressHolderName + " Checkout-> default address-> AddressHolderName-> "
						+ strcheckoutAddressHolderName + " match");

		objSA.assertAll();
	}

	public static void AddAddressAndVerifyAtCheckoutPage_N24(int iTestCaseRow) throws Throwable {
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);
		SoftAssert objSA = new SoftAssert();
		String defaultAddressGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid");
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		String strCarrierName = "";
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}

		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Extension);

		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetAsDefaultAddress));

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		ViewCartAction.deleteAllItemsInShoppingCart();
		NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
		AccountManagementPage.click_NewAddressLink();
		Map<String, String> addressDetails = CompleteOrderAction.AddNewAddressDetails_NS24V2(strTestCase, strFirstName,
				strLastName, strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
				isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName, "",
				"");

		Thread.sleep(3000);
		SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
		ViewCartPage.click_ViewShoppingCartCheckOutButton();
		Thread.sleep(5000);
		boolean isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + defaultAddressGridXpath, 20);
		Assert.assertTrue(isDefaultAddressGridPresent, ",Checkout page' Default address grid present");

		String strcheckoutZipCode = String
				.valueOf(CompleteOrderPage.get_DefaultAddressZipcode(defaultAddressGridXpath).getText());
		strcheckoutZipCode = CommonMethods
				.getStringTrimmingSpaces(strcheckoutZipCode.substring(strcheckoutZipCode.lastIndexOf(",") + 1));
		if (!ConstantMain.Is_CA_Locale) {
			strcheckoutZipCode = String.valueOf(CommonMethods.getNumericValue(strcheckoutZipCode));
		}
		boolean isDefaultAddressZipcodeMatch = addressDetails.containsKey(strcheckoutZipCode);

		objSA.assertTrue(isDefaultAddressZipcodeMatch,
				"Account mgmt-> add address-> Set as default-> checkout-> default address-> zipcode/postalcode-> "
						+ strcheckoutZipCode + " match");
		String strAccmgmtAddressHolderName = addressDetails.get(strcheckoutZipCode);
		System.out.println("strAccmgmtAddressHolderName-> " + strAccmgmtAddressHolderName);
		String strcheckoutAddressHolderName = CompleteOrderPage.get_DefaultAddressHolderName(defaultAddressGridXpath)
				.getText().replaceAll("[^A-Z^a-z^0-9]", "");
		strcheckoutAddressHolderName = CommonMethods.getStringTrimmingSpaces(strcheckoutAddressHolderName);

		System.out.println("strcheckoutAddressHolderName-> " + strcheckoutAddressHolderName);

		objSA.assertTrue(strAccmgmtAddressHolderName.equalsIgnoreCase(strcheckoutAddressHolderName),
				"Add address-> Set as default-> 'Account mgmt'-> AccmgmtAddressHolderName-> "
						+ strAccmgmtAddressHolderName + " Checkout-> default address-> AddressHolderName-> "
						+ strcheckoutAddressHolderName + " match");

		objSA.assertAll();
	}

	public static void selectItemFromShoppingListVerifyUserRedirectedToPDP(int iTestCaseRow) throws Throwable {
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		String ItemKeyList = "";
		SoftAssert objSA = new SoftAssert();

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_SearchKey_QA_CA);
		}
		String strWishListName = "Test List";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		NavigateToAccountAdminPages("SHOPPING_LISTS");

		addProductTolistIfCountLessThandesiredAndClickTheSame(ItemKeyList, strWishListName, 1);
		Reporter.log("Manage list page--> Click on item and verify user redirect to PDP or not..");
		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");
		Thread.sleep(2000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		int randomIndex = CommonMethods.getRandomInt(1, shoppingListProductDetailsTileList.size());
		String strShoppingListProductKey = AccountManagementPage
				.get_ManageListProductKey(strProductDetailsTile, randomIndex).getText();
		System.out.println("strShoppingListProductKey-> " + strShoppingListProductKey);
		String strShoppingListProductName = CommonMethods.getStringTrimmingSpaces(
				AccountManagementPage.get_ManageListProductName(strProductDetailsTile, randomIndex).getText());

		AccountManagementPage.get_ManageListProductName(strProductDetailsTile, randomIndex).click();

		String strPdpItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
		strPdpItemKey = CommonMethods.getStringTrimmingSpaces(strPdpItemKey);
		strPdpItemKey = strPdpItemKey.substring(strPdpItemKey.indexOf(":") + 1);
		System.out.println("Product key on PDP=> " + strPdpItemKey);
		objSA.assertTrue(strPdpItemKey.equalsIgnoreCase(strShoppingListProductKey), "ItemKey--> " + "PDP-->"
				+ strPdpItemKey + " Shopping list---> " + strShoppingListProductKey + " match");

		String strPdpItemName = ProductDetailsPage.get_ItemNameElement().getText();
		strPdpItemName = CommonMethods.getStringTrimmingSpaces(strPdpItemName);

		objSA.assertTrue(strPdpItemName.equalsIgnoreCase(strShoppingListProductName), "ItemName--> " + "PDP-->"
				+ strPdpItemName + " Shopping list---> " + strShoppingListProductName + " match");
		objSA.assertAll();
	}

	public static void selectItemFromShoppingListVerifyUserRedirectedToPDP_N24(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
		}

		String strTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_TestCaseName);
		boolean isCreateNewList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isCreateNewList));

		boolean isAllItemAddedToSameList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isAllItemAddedToSameList));
		// String strWishListName = "Test List";

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		NavigateToAccountAdminPages("SHOPPING_LISTS");

		// addProductTolistIfCountLessThandesiredAndClickTheSame_V2(strItemKeyList,
		// strWishListName, 1);

		addProductTolistIfCountLessThandesiredAndClickTheSame_V2(strItemKeyList, "", 3, strTestCaseName, strUserName,
				strPassword, isCreateNewList, isAllItemAddedToSameList);
		Reporter.log("Manage list page--> Click on item and verify user redirect to PDP or not..");
		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");
		Thread.sleep(2000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
		List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductDetailsTile));

		int randomIndex = CommonMethods.getRandomInt(1, shoppingListProductDetailsTileList.size());
		String strShoppingListProductKey = AccountManagementPage
				.get_ManageListProductKey(strProductDetailsTile, randomIndex).getText();
		System.out.println("strShoppingListProductKey-> " + strShoppingListProductKey);
		String strShoppingListProductName = CommonMethods.getStringTrimmingSpaces(
				AccountManagementPage.get_ManageListProductName(strProductDetailsTile, randomIndex).getText());

		AccountManagementPage.get_ManageListProductName(strProductDetailsTile, randomIndex).click();

		String strPdpItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
		strPdpItemKey = CommonMethods.getStringTrimmingSpaces(strPdpItemKey);
		strPdpItemKey = strPdpItemKey.substring(strPdpItemKey.indexOf(":") + 1);
		System.out.println("Product key on PDP=> " + strPdpItemKey);
		objSA.assertTrue(strPdpItemKey.equalsIgnoreCase(strShoppingListProductKey), "ItemKey--> " + "PDP-->"
				+ strPdpItemKey + " Shopping list---> " + strShoppingListProductKey + " match");

		String strPdpItemName = ProductDetailsPage.get_ItemNameElement().getText();
		strPdpItemName = CommonMethods.getStringTrimmingSpaces(strPdpItemName);

		objSA.assertTrue(strPdpItemName.equalsIgnoreCase(strShoppingListProductName), "ItemName--> " + "PDP-->"
				+ strPdpItemName + " Shopping list---> " + strShoppingListProductName + " match");
		objSA.assertAll();
	}

	public static void verifyItemAddedToListPresentAtPerticulerList(ArrayList<String> itemKeyList,
			String strItemAddedLstName) throws Throwable, Exception, InterruptedException, ParseException {

		boolean isItemAddedToList = false;

		SoftAssert objSA = new SoftAssert();
		Thread.sleep(1000);
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		System.out.println("Searching List Name=> '" + strItemAddedLstName + "' to 'Shopping List Page'");
		Reporter.log("Searching List Name=> '" + strItemAddedLstName + "' to 'Shopping List Page'");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 60);
		List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int noOfShoppingListTilecount = allShoppingListTilesList.size();

		for (int i = noOfShoppingListTilecount; i > 0; i--) {

			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";

			String strshoppingListNameXpath = Xpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strshoppingListNameXpath));
			String strshoppingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath)
					.getText();
			System.out.println("strshoppingListName --> " + strshoppingListName);
			System.out.println("strItemAddedLstName --> " + strItemAddedLstName);

			if (strshoppingListName.equalsIgnoreCase(strItemAddedLstName)) {

				Thread.sleep(3000);
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath));
				/**
				 * Shopping list name click intercepted to reduce failure added
				 * _sandesh 6jun2024
				 **/
				// AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).click();
				WebElement shippingNameElement = getInstance().getDriver().findElement(By.xpath(strshoppingListNameXpath));
				CommonMethods.ForciblyClickElement(getInstance().getDriver(), shippingNameElement);

				CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strshoppingListNameXpath),
						"ShoppingListName");
				String strManageListGrid = PropertyLoader.getInstance()
						.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");

				String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
						"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");
				Thread.sleep(1000);
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 70);
				List<WebElement> shoppingListProductDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strProductDetailsTile));

				for (int j = 0; j < itemKeyList.size(); j++) {

					String strlistItemKey = itemKeyList.get(j);

					Reporter.log("Searching added Item in list product key=> " + strlistItemKey
							+ " to 'Shopping List Management Page'");
					System.out.println("List Added product Itemkey--> " + strlistItemKey);
					for (int k = 1; k <= shoppingListProductDetailsTileList.size(); k++) {

						String strProductKey = AccountManagementPage.get_ManageListProductKey(strProductDetailsTile, k)
								.getText();
						System.out.println("strProduct Key at manage list page-> " + strProductKey);

						if (strProductKey.equalsIgnoreCase(strlistItemKey)) {

							isItemAddedToList = true;
							break;
						}
					}

					objSA.assertTrue(isItemAddedToList, "Account mgmt-> Shopping list-> List Name-> '"
							+ strItemAddedLstName + "' Itemkey-> '" + itemKeyList.get(j) + "' added");

				}
				break;
			}

		}

		objSA.assertAll();
	}

	public static void VerifyOrderHistoryOrderHeaderReorder(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip);
		// String strItemQtyAtCmpleteOrderpage = "";
		// int strTotalItemQtyAtViewOrder = 0;
		// int totalItemQtyAtCompleteOrederPage = 0;
		ArrayList<String> orderDetailsItemKeyList = new ArrayList<String>();

		ArrayList<String> matchStatus = new ArrayList<String>();
		boolean isProductDetailsMatch = false;
		int pageCount = 1;

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Zip_QA_CA);
		}

		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement.Col_PaymentType);
		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement.Col_AddressType);

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();

		Thread.sleep(2000);
		String strOrderDetailsTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath");

		String strOrderDetailsItemTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.OrderDetailsTile.ItemTileXpath");

		boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 5);

		while (isShowMoreButtonPresent && pageCount <= 4) {
			OrderHistorySearchPage.click_ShowMoreButton();
			isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 5);
			pageCount++;
		}

		List<WebElement> OrdersTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strOrderDetailsTileXpath));

		int randomIndex = CommonMethods.getRandomInt(1, OrdersTileList.size());

		String strRandomelySelectedOrderDetailsTileXpath = strOrderDetailsTileXpath + "[" + randomIndex + "]";
		String strOrderNumber = OrderHistorySearchPage.get_OrderNumber(randomIndex, strOrderDetailsTileXpath,
				PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber")).getText();

		Reporter.log("Selected order order number for Reorder --> " + strOrderNumber);

		List<WebElement> OrderDetailsItemTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strRandomelySelectedOrderDetailsTileXpath + strOrderDetailsItemTileXpath));

		for (int i = 1; i <= OrderDetailsItemTileList.size(); i++) {

			String strItemKey = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(strRandomelySelectedOrderDetailsTileXpath + strOrderDetailsItemTileXpath + "[" + i + "]"
							+ PropertyLoader.getInstance().getProperty(
									"AccountsHomePage.ManageOrders.OrderHistory.OrderDetailsTile.ItemTile.ItemName")),
					"").getText();

			strItemKey = CommonMethods.getStringTrimmingSpaces(strItemKey.substring((strItemKey.indexOf('|') + 1)));

			System.out.println("strItemKey--> " + strItemKey);
			orderDetailsItemKeyList.add(strItemKey);

		}

		OrderHistorySearchPage.click_OrderHeaderReorderLink(randomIndex);

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		// Thread.sleep(5000);
		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.verifyStandardShippingOptionsPresent();
		String completeOrderReviewDetailsItemGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewDetails.ItemGrid");

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(completeOrderReviewDetailsItemGridXpath));

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + completeOrderReviewDetailsItemGridXpath, 30);

		List<WebElement> completeOrderReviewDetailsItemGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(completeOrderReviewDetailsItemGridXpath));

		for (int j = 1; j <= completeOrderReviewDetailsItemGridList.size(); j++) {
			String strItemKeyAtCmpleteOrderpage = CompleteOrderPage
					.get_ItemKey(completeOrderReviewDetailsItemGridXpath, j).getText();
			isProductDetailsMatch = orderDetailsItemKeyList.contains(strItemKeyAtCmpleteOrderpage);
			matchStatus.add(String.valueOf(isProductDetailsMatch));

			Reporter.log("'ItemKey'=> Complete Order Page=> " + strItemKeyAtCmpleteOrderpage);

		}

		if (isProductDetailsMatch = matchStatus.contains("false")) {

			Assert.assertFalse(isProductDetailsMatch,
					"'Product Details'=> 'Order History Page' && 'Complete Order Page' not match");

		} else {
			Reporter.log("'Product' Add=>'Order History Page' to 'Complete Order Page'");
		}

		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

		if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
		}

	}

	public static void VerifyOrderHistoryOrderHeaderReorder_N24(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		ArrayList<String> orderDetailsItemKeyList = new ArrayList<String>();

		ArrayList<String> matchStatus = new ArrayList<String>();
		boolean isProductDetailsMatch = false;
		int pageCount = 1;

		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		String strCarrierName = "";
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}
		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_AddressType);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_PaymentType);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Extension);
		String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardName);
		String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CVC);
		String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Month);
		String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Year);
		String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardNumber);

		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetAsDefaultAddress));
		boolean isSameAsShipping = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isSameAsShipping));
		boolean flagSetCCForFutureUse = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetCCForFutureUse));
		boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetDefaultPaymentMethod));

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();

		Thread.sleep(2000);
		String strOrderDetailsTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath");

		String strOrderDetailsItemTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.OrderDetailsTile.ItemTileXpath");

		boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 5);

		while (isShowMoreButtonPresent && pageCount <= 4) {
			OrderHistorySearchPage.click_ShowMoreButton();
			isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 5);
			pageCount++;
		}

		List<WebElement> OrdersTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strOrderDetailsTileXpath));

		int randomIndex = CommonMethods.getRandomInt(1, OrdersTileList.size());

		String strRandomelySelectedOrderDetailsTileXpath = strOrderDetailsTileXpath + "[" + randomIndex + "]";
		String strOrderNumber = OrderHistorySearchPage.get_OrderNumber(randomIndex, strOrderDetailsTileXpath,
				PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber")).getText();

		Reporter.log("Selected order order number for Reorder --> " + strOrderNumber);

		List<WebElement> OrderDetailsItemTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strRandomelySelectedOrderDetailsTileXpath + strOrderDetailsItemTileXpath));

		for (int i = 1; i <= OrderDetailsItemTileList.size(); i++) {

			String strItemKey = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(strRandomelySelectedOrderDetailsTileXpath + strOrderDetailsItemTileXpath + "[" + i + "]"
							+ PropertyLoader.getInstance().getProperty(
									"AccountsHomePage.ManageOrders.OrderHistory.OrderDetailsTile.ItemTile.ItemName")),
					"").getText();

			strItemKey = CommonMethods.getStringTrimmingSpaces(strItemKey.substring((strItemKey.indexOf('|') + 1)))
					.trim();

			System.out.println("strItemKey--> " + strItemKey);
			orderDetailsItemKeyList.add(strItemKey);

		}

		OrderHistorySearchPage.click_OrderHeaderReorderLink(randomIndex);

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		// Thread.sleep(5000);
		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
				strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
				strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "",
				"");

		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.verifyStandardShippingOptionsPresent();
		String completeOrderReviewDetailsItemGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewDetails.ItemGrid");

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(completeOrderReviewDetailsItemGridXpath));

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + completeOrderReviewDetailsItemGridXpath, 30);

		List<WebElement> completeOrderReviewDetailsItemGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(completeOrderReviewDetailsItemGridXpath));

		for (int j = 1; j <= completeOrderReviewDetailsItemGridList.size(); j++) {
			String strItemKeyAtCmpleteOrderpage = CompleteOrderPage
					.get_ItemKey(completeOrderReviewDetailsItemGridXpath, j).getText();
			isProductDetailsMatch = orderDetailsItemKeyList.contains(strItemKeyAtCmpleteOrderpage);
			matchStatus.add(String.valueOf(isProductDetailsMatch));

			Reporter.log("'ItemKey'=> Complete Order Page=> " + strItemKeyAtCmpleteOrderpage);

		}

		if (isProductDetailsMatch = matchStatus.contains("false")) {

			Assert.assertFalse(isProductDetailsMatch,
					"'Product Details'=> 'Order History Page' && 'Complete Order Page' not match");

		} else {
			Reporter.log("'Product' Add=>'Order History Page' to 'Complete Order Page'");
		}

		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
				strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
				flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

		if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
		}

	}

	public static void CreatePrivateListAndVerifyPresentOnShoppingListPage(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password);
		SoftAssert objSA = new SoftAssert();
		boolean isPrivateListPresent = false;

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement.Col_Password_QA_CA);

		}
		String strWishListName = "Test Private List " + CommonMethods.getMixedRandomString(3)
				+ CommonMethods.getCurrentDateTimeHHMM();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		Thread.sleep(5000);
		AccountManagementPage.click_CreateNewList();
		AccountManagementPage.enter_ListName(strWishListName);

		AccountManagementPage.click_CreateListSaveChanges();

		Reporter.log("Verify created private list--> '" + strWishListName + "' present on 'shopping list' page.");
		Thread.sleep(7000);
		List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int noOfShoppingListTilecount = allShoppingListTilesList.size();

		for (int i = 1; i <= noOfShoppingListTilecount; i++) {

			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";

			String strshoppingListNameXpath = Xpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			String strshoppingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath)
					.getText();

			if (strshoppingListName.equalsIgnoreCase(strWishListName)) {
				isPrivateListPresent = true;
				break;
			}

		}

		objSA.assertTrue(isPrivateListPresent,
				"'Shopping list page'--> Created list '" + strWishListName + "'displayed");

		getInstance().getDriver().navigate().back();
		Thread.sleep(3000);

		boolean isHomePagePresent = HomePageAction.isHomePagePresent();
		objSA.assertTrue(isHomePagePresent, "Shopping list--> Navigate to previous page--> 'Home page' displayed");

		getInstance().getDriver().navigate().forward();
		Thread.sleep(8000);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));
		boolean isShoppinglistPagePresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"),
				30);
		objSA.assertTrue(isShoppinglistPagePresent,
				"'Home page' --> Navigate to forword--> 'Shopping list page' present");

		objSA.assertAll();

	}

	public static void CreatePrivateListAndVerifyPresentOnShoppingListPage_N24(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();
		boolean isPrivateListPresent = false;

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);

		}
		String strWishListName = "Test Private List " + CommonMethods.getMixedRandomString(3)
				+ CommonMethods.getCurrentDateTimeHHMM();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		Thread.sleep(5000);
		AccountManagementPage.click_CreateNewList();
		AccountManagementPage.enter_ListName(strWishListName);

		AccountManagementPage.click_CreateListSaveChanges();

		Reporter.log("Verify created private list--> '" + strWishListName + "' present on 'shopping list' page.");
		Thread.sleep(7000);
		List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		int noOfShoppingListTilecount = allShoppingListTilesList.size();

		for (int i = 1; i <= noOfShoppingListTilecount; i++) {

			String Xpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";

			String strshoppingListNameXpath = Xpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			String strshoppingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath)
					.getText();

			if (strshoppingListName.equalsIgnoreCase(strWishListName)) {
				isPrivateListPresent = true;
				break;
			}

		}

		objSA.assertTrue(isPrivateListPresent,
				"'Shopping list page'--> Created list '" + strWishListName + "'displayed");

		getInstance().getDriver().navigate().back();
		Thread.sleep(3000);

		boolean isHomePagePresent = HomePageAction.isHomePagePresent();
		objSA.assertTrue(isHomePagePresent, "Shopping list--> Navigate to previous page--> 'Home page' displayed");

		getInstance().getDriver().navigate().forward();
		Thread.sleep(8000);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));
		boolean isShoppinglistPagePresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"),
				30);
		objSA.assertTrue(isShoppinglistPagePresent,
				"'Home page' --> Navigate to forword--> 'Shopping list page' present");

		objSA.assertAll();

	}

	public static void verifyExpiredYearErrorMsgAtAddToCardSection(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
		String yearListBox = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);

		}

		LoginGecWebAction.completeSignIn(userName, password);

		NavigateToLeftSideManuAccountAdminPages("PAYMENT_OPTIONS");

		AccountManagementPage.click_NewCreditCardLink();

		if (ConstantMain.Is_UAT_Environment) {
			yearListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear");
		} else {
			yearListBox = PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCYearNew");
		}

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + yearListBox, 30);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(yearListBox), "ExpYearListBox");

		CommonMethods.getCurrentMonthDayYear();
		String currentYear = String.valueOf(CommonMethods.currentYear - 1);
		currentYear = currentYear.substring(2);
		AccountManagementPage.enter_CreditCardExpYear(currentYear);

		boolean isInvalidExpYearMsgDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.ExpYear.ValidationMsg"), 10);
		Assert.assertTrue(isInvalidExpYearMsgDisplayed, "Enter invalid exp year--> validation message present");
		String strValidationMsg = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.ExpYear.ValidationMsg")), "")
				.getText();
		Reporter.log("Enter invalid exp year--> validation message at web---> " + strValidationMsg);

	}

	public static void verifyExpiredYearErrorMsgAtAddToCardSection_N24(int iTestCaseRow) throws Throwable {

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_CANADA);

		}

		LoginGecWebAction.completeSignIn(strUserName, strPassword);

		NavigateToLeftSideManuAccountAdminPages("PAYMENT_OPTIONS");

		AccountManagementPage.click_NewCreditCardLink();

		// if (ConstantMain.Is_UAT_Environment) {
		// yearListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear");
		// } else {
		// yearListBox =
		// PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCYearNew");
		// }
		String yearListBox = PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCYearNew");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + yearListBox, 30);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(yearListBox), "ExpYearListBox");

		CommonMethods.getCurrentMonthDayYear();
		String currentYear = String.valueOf(CommonMethods.currentYear - 1);
		currentYear = currentYear.substring(2);
		AccountManagementPage.enter_CreditCardExpYear(currentYear);

		boolean isInvalidExpYearMsgDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.ExpYear.ValidationMsg"), 10);
		Assert.assertTrue(isInvalidExpYearMsgDisplayed, "Enter invalid exp year--> validation message present");
		String strValidationMsg = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.ExpYear.ValidationMsg")), "")
				.getText();
		Reporter.log("Enter invalid exp year--> validation message at web---> " + strValidationMsg);

	}

	public  static Map<String, String> AddNewAddressWithFreightCarrierDetails(int iTestCaseRow, String strCarrierName)
			throws Throwable {

		Map<String, String> freightDetails = new HashMap<String, String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_LastName);
		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CompanyName);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address2);
		String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
		boolean isNineDigitRequiredMsgDisplayed = false;
		// String fullName = "";
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		@SuppressWarnings("unused")
		boolean isTestCaseContainOrderPlace = strTestCase.toLowerCase().contains("OrderPlace".toLowerCase());

		if (!ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
		} else {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
		}
		String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_PhoneNumber);
		String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Extension);
		String addDescription = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address1);

		Reporter.log("Entering Shipping Address values...");

		String strRandom = CommonMethods.getMixedRandomString(4);

		String strRandomstring = firstName + "-Auto-" + strRandom;
		firstName = strRandomstring;
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage")), 20);
		boolean isPOBoxesMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage"), 5);

		Assert.assertTrue(isPOBoxesMsgPresent, "'PO Boxes' message present");

		CompleteOrderPage.enter_FirstName(firstName);
		CompleteOrderPage.enter_LastName(lastName);
		CompleteOrderPage.enter_PhoneNumber(phoneNumber);
		CompleteOrderPage.enter_Extension(extension);
		CompleteOrderPage.enter_CompanyName(companyName);

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin"),
				4)) {

			CompleteOrderPage.enter_ZipcodeAdmin(zipCode);
			CompleteOrderPage.enter_streetAddressLine1Admin(firstAddress);
			CompleteOrderPage.enter_AddressLin2Admin(secondAddress);

		} else {

			CompleteOrderPage.enter_Zipcode(zipCode);
			// if (ConstantMain.Is_CA_Locale && isTestCaseContainOrderPlace) {
			// CompleteOrderPage.enter_streetAddressLine1CA(firstAddress);
			// CompleteOrderPage.enter_AddressLine2CA(secondAddress);
			// } else {
			CompleteOrderPage.enter_streetAddressLine1(firstAddress);
			CompleteOrderPage.enter_AddressLine2(secondAddress);
			// }
		}

		CompleteOrderPage.enter_AddressDesc(addDescription);

		CompleteOrderPage.click_SetAsDefaultAddress();

		if (strCarrierName.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("FreightCarreirText"))) {
			AccountManagementPage.click_FreightCarrierListBox();

			List<WebElement> FreightCarrierNameList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrierNameList")));

			int randomIndex = CommonMethods.getRandomInt(0, (FreightCarrierNameList.size() - 1));

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), FreightCarrierNameList.get(randomIndex));

			String strSelectedFreightCarrierName = FreightCarrierNameList.get(randomIndex).getText();
			Reporter.log("Selected carrier name ---> " + strSelectedFreightCarrierName);
			freightDetails.put("Carrier name", strSelectedFreightCarrierName);
			FreightCarrierNameList.get(randomIndex).click();
			String strAccountNumber = CommonMethods.getPlaneRandomNumber(6);

			AccountManagementPage.enter_FrieghtCarrierAccountNum(strAccountNumber);

			isNineDigitRequiredMsgDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.AccountNumber.NinedigitRequiredValidationMsg"),
					5);

			if (isNineDigitRequiredMsgDisplayed) {
				strAccountNumber = CommonMethods.getPlaneRandomNumber(9);
				AccountManagementPage.enter_FrieghtCarrierAccountNum(strAccountNumber);
			}
			freightDetails.put("Carrier account number", strAccountNumber);
			AccountManagementPage.enter_FrieghtCarrierPhoneNumber(phoneNumber);
			freightDetails.put("Carrier phone number", phoneNumber);
			AccountManagementPage.enter_FrieghtCarrierExtension(extension);
			freightDetails.put("Carrier phone number ext", extension);
		} else if (strCarrierName.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("GroundCarreirText"))) {

			AccountManagementPage.click_GroundCarrierListBox();
			List<WebElement> GroundCarrierNameList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrierNameList")));

			int randomIndex = CommonMethods.getRandomInt(0, (GroundCarrierNameList.size() - 1));

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), GroundCarrierNameList.get(randomIndex));

			String strSelectedGroundCarrierName = GroundCarrierNameList.get(randomIndex).getText();
			Reporter.log("Selected carrier name ---> " + strSelectedGroundCarrierName);
			freightDetails.put("Carrier name", strSelectedGroundCarrierName);
			GroundCarrierNameList.get(randomIndex).click();
			String strAccountNumber = CommonMethods.getPlaneRandomNumber(6);
			AccountManagementPage.enter_GroundCarrierAccountNum(strAccountNumber);

			isNineDigitRequiredMsgDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.AccountNumber.NinedigitRequiredValidationMsg"),
					5);

			if (isNineDigitRequiredMsgDisplayed) {
				strAccountNumber = CommonMethods.getPlaneRandomNumber(9);
				AccountManagementPage.enter_GroundCarrierAccountNum(strAccountNumber);
			}

			freightDetails.put("Carrier account number", strAccountNumber);
			AccountManagementPage.enter_GroundCarrierPhoneNumber(phoneNumber);
			freightDetails.put("Carrier phone number", phoneNumber);
			AccountManagementPage.enter_GroundCarrierExtension(extension);
			freightDetails.put("Carrier phone number ext", extension);

		}

		Thread.sleep(1000);
		CompleteOrderPage.click_AddaddressButton();
		Thread.sleep(500);

		CompleteOrderPage.click_UseSuggestedAddress();

		boolean isKeepThisAddress_Single_ButtonExist = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton"),
						2);
		if (isKeepThisAddress_Single_ButtonExist) {

			CompleteOrderPage.click_KeepThisAddressSingle();

		}

		// fullName = firstName + lastName;
		// fullName =
		// CommonMethods.getStringTrimmingSpaces(fullName.replaceAll("[^A-Z^a-z^0-9]",
		// ""));
		// click_SaveChangesButton();

		// =========================== New Add code End
		// freightDetails.put(zipCode, fullName);

		return freightDetails;
	}

	public static void EditDefaultAddressAndVerifyAtCheckoutPage(int iTestCaseRow) throws Throwable {

		SoftAssert objSA = new SoftAssert();

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CardNumber);
		// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CVC);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
		Thread.sleep(1000);

		String strDefaultAddressHeader = "("
				+ PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpath")
				+ ")" + "[" + 1 + "]" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.DefaultAddressHeader");
		boolean isDefaultAddressPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + strDefaultAddressHeader, 2);

		if (!isDefaultAddressPresent) {

			Reporter.log("<----Account not having any address--> 'Add address' in account--->");
			AccountManagementPage.click_NewAddressLink();
			AddNewAddressDetails_N24(iTestCaseRow, true);

		}
		Thread.sleep(1000);
		AccountManagementPage.click_EditIcon(strDefaultAddressHeader);

		Map<String, String> addressDetails = AddNewAddressDetails_N24(iTestCaseRow, true);
		SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
		ViewCartPage.click_ViewShoppingCartCheckOutButton();
		Thread.sleep(5000);
		Reporter.log("<--- 'Complete order page' verify edited 'default address' present or not --->");
		String defaultAddressGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid");
		boolean isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + defaultAddressGridXpath, 20);
		Assert.assertTrue(isDefaultAddressGridPresent,
				",Edit address at shipping address pg, On 'Checkout page' Default address grid present");

		String strAccmgmtAddressHolderName = addressDetails.get("Addressholdername");

		System.out.println("strAccmgmtAddressHolderName-> " + strAccmgmtAddressHolderName);
		String strcheckoutAddressHolderName = CompleteOrderPage.get_DefaultAddressHolderName(defaultAddressGridXpath)
				.getText().replaceAll("[^A-Z^a-z^0-9]", "");
		strcheckoutAddressHolderName = CommonMethods.getStringTrimmingSpaces(strcheckoutAddressHolderName);
		Reporter.log("Default 'addressholder name'--> " + strcheckoutAddressHolderName);
		System.out.println("strcheckoutAddressHolderName-> " + strcheckoutAddressHolderName);

		objSA.assertTrue(strAccmgmtAddressHolderName.equalsIgnoreCase(strcheckoutAddressHolderName),
				"Edit default address->'Account mgmt'-> AccmgmtAddressHolderName-> " + strAccmgmtAddressHolderName
						+ " 'Complete order page' -> default address-> AddressHolderName-> "
						+ strcheckoutAddressHolderName + " match");

		String strcheckoutZipCode = String
				.valueOf(CompleteOrderPage.get_DefaultAddressZipcode(defaultAddressGridXpath).getText());
		strcheckoutZipCode = CommonMethods
				.getStringTrimmingSpaces(strcheckoutZipCode.substring(strcheckoutZipCode.lastIndexOf(",") + 1));
		if (!ConstantMain.Is_CA_Locale) {
			strcheckoutZipCode = String.valueOf(CommonMethods.getNumericValue(strcheckoutZipCode));
		}

		Reporter.log("Default address 'zip/postal code' --> " + strcheckoutZipCode);
		boolean isDefaultAddressZipcodeMatch = addressDetails.containsKey(strcheckoutZipCode);

		objSA.assertTrue(isDefaultAddressZipcodeMatch,
				"Account mgmt-> Edit default address-> 'Complete order page'-> default address-> zipcode/postalcode-> "
						+ strcheckoutZipCode + " match");

		String strAccmgmtAddressPhonenm = CommonMethods
				.getStringTrimmingSpaces((addressDetails.get("phoneNumber").replaceAll("[-]", "")));
		String strCheckoutDefAddressPhonenm = CommonMethods
				.getStringTrimmingSpaces(
						CommonMethods
								.getElement(getInstance().getDriver(),
										By.xpath(defaultAddressGridXpath + PropertyLoader.getInstance().getProperty(
												"CompleteOrderPage.ShippingInfo.DefaultAddressGrid.Phonenumber")),
										"")
								.getText().replaceAll("[()-]", ""));
		Reporter.log("Default address 'phone number'--> " + strCheckoutDefAddressPhonenm);

		objSA.assertTrue(strAccmgmtAddressPhonenm.equalsIgnoreCase(strCheckoutDefAddressPhonenm),
				"Edit default address->'Account mgmt'-> AccmgmtAddressHolderName-> " + strAccmgmtAddressPhonenm
						+ " 'Complete order page'-> default address-> AddressHolderName-> "
						+ strCheckoutDefAddressPhonenm + " match");

		objSA.assertAll();
	}

	public  static Map<String, String> AddNewAddressDetails_N24(int iTestCaseRow, boolean isUseSugguestedButtonClick)
			throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// address details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> addressDetails = new HashMap<String, String>();
		@SuppressWarnings("unused")
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);
		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_LastName);
		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CompanyName);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		String fullName = "";
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		// boolean isTestCaseContainGuestUserOrderPlace =
		// strTestCase.toLowerCase().contains("GuestUser".toLowerCase());

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);
		}

		String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_PhoneNumber);
		String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Extension);
		String addDescription = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);

		Reporter.log("Entering Shipping Address values...");

		String strRandom = CommonMethods.getMixedRandomString(4);

		String strRandomstring = firstName + "-Auto-" + strRandom;
		firstName = strRandomstring;
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage")), 20);
		boolean isPOBoxesMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage"), 5);

		Assert.assertTrue(isPOBoxesMsgPresent, "'PO Boxes' message present");

		CompleteOrderPage.enter_FirstName(firstName);
		CompleteOrderPage.enter_LastName(lastName);
		CompleteOrderPage.enter_PhoneNumber(phoneNumber);
		CompleteOrderPage.enter_Extension(extension);
		CompleteOrderPage.enter_CompanyName(companyName);

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin"),
				4)) {

			CompleteOrderPage.enter_ZipcodeAdmin(zipcode);
			CompleteOrderPage.enter_streetAddressLine1Admin(firstAddress);
			CompleteOrderPage.enter_AddressLin2Admin(secondAddress);

		} else {

			CompleteOrderPage.enter_Zipcode(zipcode);
			// if (ConstantMain.Is_CA_Locale && isTestCaseContainOrderPlace) {
			// CompleteOrderPage.enter_streetAddressLine1CA(firstAddress);
			// CompleteOrderPage.enter_AddressLine2CA(secondAddress);
			// } else {
			CompleteOrderPage.enter_streetAddressLine1(firstAddress);
			CompleteOrderPage.enter_AddressLine2(secondAddress);
			// }
		}

		CompleteOrderPage.enter_AddressDesc(addDescription);

		CompleteOrderPage.click_SetAsDefaultAddress();

		Thread.sleep(1000);
		CompleteOrderPage.click_AddaddressButton();
		Thread.sleep(500);
		if (isUseSugguestedButtonClick) {
			CompleteOrderPage.click_UseSuggestedAddress();
		} else {
			CompleteOrderPage.click_KeepThisAddress();
		}
		boolean isKeepThisAddress_Single_ButtonExist = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton"),
						2);
		if (isKeepThisAddress_Single_ButtonExist) {

			CompleteOrderPage.click_KeepThisAddressSingle();

		}

		fullName = firstName + lastName;
		fullName = CommonMethods.getStringTrimmingSpaces(fullName.replaceAll("[^A-Z^a-z^0-9]", ""));
		// click_SaveChangesButton();

		// =========================== New Add code End
		addressDetails.put(zipcode, fullName);
		addressDetails.put("companyName", companyName);
		addressDetails.put("Addressholdername", fullName);
		addressDetails.put("zipcode", zipcode);
		addressDetails.put("phoneNumber", phoneNumber);
		return addressDetails;
	}

	public  static Map<String, String> AddCreditCard_N24(int iTestCaseRow, boolean isSameAsShipping, String actionFlag,
			String inputCardType) throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// card details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> cardHolderDetails = new HashMap<String, String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);

		String monthListBox = "";
		String monthPreElementItem = "";
		String monthPostElementItem = "";
		String yearListBox = "";
		String yearPreElementItem = "";
		String yearPostElementItem = "";

		String cardNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardNumber);
		String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CardName);
		String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Month);
		String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Year);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		String cvcCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CVC);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);
		}

		boolean isTestCaseContainAccountMgmt = strTestCase.toLowerCase().contains("AccountMgmt".toLowerCase());
		boolean isTestCaseContainReorder = strTestCase.toLowerCase().contains("Reorder".toLowerCase());
		boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
		boolean isTestCaseContainRepeatGuestUser = strTestCase.toLowerCase().contains("RepeatGuestUser".toLowerCase());
		boolean isCreditCardTextBoxVisible = true;
		String strDynamicCreditCardNumber = "";

		// String criteria = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		// criteria =
		// PropertyLoader.getInstance().getProperty("INPUT-QA-VISA-MASTER-CC");

		if (!inputCardType.isEmpty())
			arraySearchElements = inputCardType.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int i = 1; i <= intListLength; i++) {
			isCreditCardTextBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber"), 1);

			System.out.println("isCreditCardTextBoxVisible=> " + isCreditCardTextBoxVisible);

			if (isCreditCardTextBoxVisible) {
				strDynamicCreditCardNumber = arraySearchElements[0];
				System.out.println("Random CC selected  strDynamicCreditCardNumber=> " + strDynamicCreditCardNumber);
				break;
			}
			Thread.sleep(1000);
		}

		cardNumber = strDynamicCreditCardNumber;
		cardHolderName = cardHolderName + " " + CommonMethods.getMixedRandomString(2);

		// CommonMethods.waitForPageLoaded(driver);
		Thread.sleep(1000);

		// if (ConstantMain.Is_UAT_Environment) {
		// monthListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonth");
		// monthPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItem");
		// monthPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");
		//
		// yearListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear");
		// yearPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItem");
		//
		// yearPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// } else {
		monthListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonthNew");
		monthPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItemNew");
		monthPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");

		yearListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYearNew");
		yearPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItemNew");

		yearPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// }

		Thread.sleep(2000);

		try {

			if (!isTestCaseContainAccountMgmt) {
				if (!(actionFlag == "EDITSINGLE")) {
					CompleteOrderPage.enter_CreditCardNumber(cardNumber);

					CompleteOrderPage.enter_CVC(cvcCode);
				}

				CompleteOrderPage.enter_CardHolderName(cardHolderName);

				if (isSameAsShipping) {
					CompleteOrderPage.checkBox_SameAsShipping();
				} else {

					CompleteOrderPage.enter_EditCCAddressLine1(firstAddress);
					CompleteOrderPage.enter_EditCCAddressLine2(secondAddress);
					CompleteOrderPage.enter_PostalCodeorZipCode(zipCode);
				}

			} else {
				AccountManagementPage.enter_ZipCode(zipCode);
				Thread.sleep(1000);

				if (!(actionFlag == "EDITSINGLE")) {

					AccountManagementPage.enter_CreditCardNumber(cardNumber);

				}

				AccountManagementPage.enter_CardHolderName(cardHolderName);

				if (strTestCase.toLowerCase().contains("Reorder".toLowerCase())) {
					CompleteOrderPage.enter_CVC(cvcCode);
				}
				AccountManagementPage.enter_AddressLine1(firstAddress);
				AccountManagementPage.enter_AddressLine2(secondAddress);

				// if (ConstantMain.Is_UAT_Environment) {
				// monthPreElementItem = PropertyLoader.getInstance()
				// .getProperty("accountManagemantPage.Payments.CCMonth.preElementItem");
				// monthPostElementItem = PropertyLoader.getInstance()
				// .getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");
				//
				// yearPreElementItem = PropertyLoader.getInstance()
				// .getProperty("accountManagemantPage.Payments.CCYear.preElementItem");
				// yearPostElementItem = PropertyLoader.getInstance()
				// .getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				// } else {
				monthPreElementItem = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.Payments.CCMonth.preElementItemNew");
				monthPostElementItem = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

				yearPreElementItem = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.Payments.CCYear.preElementItemNew");
				yearPostElementItem = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				// }
			}

			CompleteOrderPage.Select_CardMonth(monthListBox, monthPreElementItem, monthPostElementItem,
					Integer.valueOf(month));

			CompleteOrderPage.Select_CardYear(yearListBox, yearPreElementItem, yearPostElementItem,
					Integer.valueOf(year));

			if (isTestCaseContainRepeatGuestUser) {
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								1)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(driver,
					// "RepeatguestSaveCCfor future use before click use card");

				}
			}
			if (!isTestCaseContainGuestUser) {

				CompleteOrderPage.checkBox_SetCCForFutureUse();
				CompleteOrderPage.checkBox_SetAsDefaultPaymentMethod();
			}
			CompleteOrderPage.click_AddCardButton();

			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");

				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use");

					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(driver,
					// "RepeatguestSaveCCfor future use1");
				}
			}

			Thread.sleep(2000);

			AccountManagementPage.click_KeepThisAddressButton();
			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(driver,
					// "RepeatguestSaveCCforfutureuseafterclickkeepthisaddress");

				}
			}

			// AccountManagementPage.click_SaveDetailsButton();

			if (!isTestCaseContainAccountMgmt || isTestCaseContainReorder) {

				System.out.println("Verifying Add CC at CompleteOrder Page.. ");

				boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

				Assert.assertTrue(isPlaceOrderButtonExist, "CC addded and Completer Order Page Visible");

			} else {
				System.out.println("Verifying Add CC at Manage CC Page...");

				VerifyAccountMgmtAddCreditCard(cardHolderName);
			}

		} catch (

		Throwable e) {
		
			// Assert.assertTrue(false, "Complete Order button is visible");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log(" Failure cause : Unable to Add Credit Card");
			log.error("Failure cause : Unable to Add Credit Card");
			Assert.fail();
		}

		cardHolderName = CommonMethods.getStringTrimmingSpaces(cardHolderName);

		cardHolderDetails.put(cardHolderName, cardNumber);
		cardHolderDetails.put("cardholdername", cardHolderName);
		cardHolderDetails.put("zipcode", zipCode);

		return cardHolderDetails;
	}

	public static void DeleteDefaultCCAndVerifyAtCheckoutPage(int iTestCaseRow) throws Throwable {

		SoftAssert objSA = new SoftAssert();
		String strPaymentOptionsDeletedCCHolderName = "";
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CardNumber);
		// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CVC);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}

		String addressType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_AddressType);
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		NavigateToLeftSideManuAccountAdminPages("PAYMENT_OPTIONS");
		Thread.sleep(1000);
		String strCCTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath");
		String strDefaultCCHeader = strCCTileXpath + "[1]" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.DefaultCCHeader");
		boolean isDefaultCCPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strDefaultCCHeader, 10);

		if (!isDefaultCCPresent) {

			Reporter.log("<----Account not having any CC--> 'Add CC' in account--->");
			AccountManagementPage.click_NewCreditCardLink();

			String inputCardType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
			AddCreditCard_N24(iTestCaseRow, true, "", inputCardType);

		}
		Thread.sleep(1000);

		String strPaymentOptionsCCHolderNameXpath = strCCTileXpath + "[1]" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName");

		strPaymentOptionsDeletedCCHolderName = CommonMethods.getStringTrimmingSpaces(AccountManagementPage
				.get_CardHolderNameElement(strPaymentOptionsCCHolderNameXpath).getText().replaceAll("[,]", "").trim());

		String strPaymentOptionsCardNumber = CommonMethods
				.getStringTrimmingSpaces(
						CommonMethods
								.getElement(getInstance().getDriver(),
										By.xpath(strCCTileXpath + PropertyLoader.getInstance().getProperty(
												"AccountsHomePage.ManageAccount.PaymentOptions.cardNumber")),
										"")
								.getText());
		AccountManagementPage.click_DeleteIcon(strCCTileXpath + "[1]");
		AccountManagementPage.click_DeleteCCConformationButton(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.DeleteRecordConformationButtonxpath"));

		Thread.sleep(1000);
		List<WebElement> CCGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strCCTileXpath));

		Thread.sleep(1000);

		SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
		ViewCartPage.click_ViewShoppingCartCheckOutButton();
		Thread.sleep(5000);

		CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);
		Reporter.log(
				"CC deleted at 'Payment options' page, At 'Checkout page/Complete order page' verify deleted 'default CC' present or not.");
		if (CCGridList.isEmpty()) {
			Reporter.log(
					"Single available CC deleted at 'Payment options' page, At 'Checkout page/Complete order page' verify 'default card' section displayed or not.");

			// boolean isAddCardSectionExist =
			// CommonMethods.waitTillElementIsVisible(driver,
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);

			boolean isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"), 5);

			Assert.assertFalse(isDefaultCardGridPresent,
					"Single available CC deleted at 'Payment options' page, At 'Checkout page/Complete order page' 'default card' section present/CC deleted sucessfully.");

		} else {

			String strcheckoutCCHolderName = CompleteOrderPage.get_DefaultCCHolderName().getText()
					.replaceAll("[^A-Z^a-z^0-9]", "");
			strcheckoutCCHolderName = CommonMethods.getStringTrimmingSpaces(strcheckoutCCHolderName);
			Reporter.log("Default 'CCholder name'--> " + strcheckoutCCHolderName);
			System.out.println("strcheckoutCCHolderName-> " + strcheckoutCCHolderName);

			objSA.assertFalse(strPaymentOptionsDeletedCCHolderName.equalsIgnoreCase(strcheckoutCCHolderName),
					"Deleted default CC ->'Account mgmt'-> --> 'Payment options page'--> DeletedCCHolderName-> "
							+ strPaymentOptionsDeletedCCHolderName + " Checkout-> default CC -> CCHolderName-> "
							+ strcheckoutCCHolderName + " match");

			String strCheckoutPgDefaultCCNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();

			// strCheckoutPgDefaultCCNumber = String
			// .valueOf(CommonMethods.getNumericValue_NS24(strCheckoutPgDefaultCCNumber));

			strCheckoutPgDefaultCCNumber = CommonMethods
					.getStringTrimmingSpaces(strCheckoutPgDefaultCCNumber.replaceAll("[^0-9]", ""));
			Reporter.log("Default 'CC number ends with '--> " + strCheckoutPgDefaultCCNumber);

			objSA.assertFalse(strPaymentOptionsCardNumber.contains(strCheckoutPgDefaultCCNumber),
					"Deleted default CC ->'Account mgmt'-> --> 'Payment options page'--> DeletedCCNumber-> "
							+ strPaymentOptionsCardNumber + " Checkout-> default CC -> CCNumber-> "
							+ strCheckoutPgDefaultCCNumber + " match");

		}

		objSA.assertAll();
	}

	public static void EditDefaultCCAndVerifyAtCheckoutPage(int iTestCaseRow) throws Throwable {
		Map<String, String> cardDetails = new HashMap<String, String>();
		SoftAssert objSA = new SoftAssert();
		String strPaymentOptionsDeletedCCHolderName = "";
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_USA);
		// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CardNumber);
		// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CVC);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey_QA_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Zip_PROD_CANADA);

		}

		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_TestCaseName);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Address2);
		String strPhone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Extension);

		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isUseSugguestedButtonClick));

		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagAddThisShippAddToMyList));

		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_flagSetAsDefaultAddress));
		String addressType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_AddressType);
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		NavigateToLeftSideManuAccountAdminPages("PAYMENT_OPTIONS");
		Thread.sleep(1000);
		String strCCTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath");
		String strDefaultCCHeader = strCCTileXpath + "[1]" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.DefaultCCHeader");
		boolean isDefaultCCPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strDefaultCCHeader, 10);

		if (!isDefaultCCPresent) {

			Reporter.log("<----Account not having any CC--> 'Add CC' in account--->");
			AccountManagementPage.click_NewCreditCardLink();

			String inputCardType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
			AddCreditCard_N24(iTestCaseRow, true, "", inputCardType);

		}
		Thread.sleep(1000);

		String strPaymentOptionsCCHolderNameXpath = strCCTileXpath + "[1]" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName");

		String strPaymentOptionsCardNumber = CommonMethods
				.getStringTrimmingSpaces(
						CommonMethods
								.getElement(getInstance().getDriver(),
										By.xpath(strCCTileXpath + PropertyLoader.getInstance().getProperty(
												"AccountsHomePage.ManageAccount.PaymentOptions.cardNumber")),
										"")
								.getText());

		strPaymentOptionsCardNumber = CommonMethods
				.getStringTrimmingSpaces(strPaymentOptionsCardNumber.replaceAll("[^0-9]", ""));
		strPaymentOptionsCardNumber = strPaymentOptionsCardNumber.substring(0, 4);
		AccountManagementPage.click_EditIcon(strCCTileXpath + "[1]");
		Reporter.log("Edit card details...");
		String inputCardType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
		cardDetails = AddCreditCard_N24(iTestCaseRow, true, "EDITSINGLE", inputCardType);
		strPaymentOptionsDeletedCCHolderName = CommonMethods.getStringTrimmingSpaces(AccountManagementPage
				.get_CardHolderNameElement(strPaymentOptionsCCHolderNameXpath).getText().replaceAll("[,]", "").trim());
		Thread.sleep(1000);

		SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
		ViewCartPage.click_ViewShoppingCartCheckOutButton();
		Thread.sleep(5000);

		// CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

		CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
				strCompanyName, strAddressLine1, strAddressLine2, zipcode, strPhone, strExtension, "",
				isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");
		Reporter.log(
				"Default CC edited at 'Payment options' page, At 'Checkout page/Complete order page' verify edited 'default CC' present or not.");

		String strcheckoutCCHolderName = CompleteOrderPage.get_DefaultCCHolderName().getText()
				.replaceAll("[^A-Z^a-z^0-9]", "");
		strcheckoutCCHolderName = CommonMethods.getStringTrimmingSpaces(strcheckoutCCHolderName);
		Reporter.log("Default 'CCholder name'--> " + strcheckoutCCHolderName);
		System.out.println("strcheckoutCCHolderName-> " + strcheckoutCCHolderName);

		objSA.assertTrue(strPaymentOptionsDeletedCCHolderName.equalsIgnoreCase(strcheckoutCCHolderName),
				"Edited default CC ->'Account mgmt'-> --> 'Payment options page'--> DeletedCCHolderName-> "
						+ strPaymentOptionsDeletedCCHolderName + " Checkout-> default CC -> CCHolderName-> "
						+ strcheckoutCCHolderName + " match");

		String strCheckoutPgDefaultCCNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();

		// strCheckoutPgDefaultCCNumber =
		// String.valueOf(CommonMethods.getNumericValue(strCheckoutPgDefaultCCNumber));

		strCheckoutPgDefaultCCNumber = CommonMethods
				.getStringTrimmingSpaces(strCheckoutPgDefaultCCNumber.replaceAll("[^0-9]", ""));

		Reporter.log("Default 'CC number ends with '--> " + strCheckoutPgDefaultCCNumber);

		objSA.assertTrue(strPaymentOptionsCardNumber.contains(strCheckoutPgDefaultCCNumber),
				"Edited default CC ->'Account mgmt'-> --> 'Payment options page'--> Edited CCNumber-> "
						+ strPaymentOptionsCardNumber + " Checkout-> default CC-> CCNumber-> "
						+ strCheckoutPgDefaultCCNumber + " match");

		String strcheckoutZipCode = CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ompleteOrderPage.PaymentDetails.DefaultCardGrid")
								+ PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid.ZipCode")),
						"")
				.getText();

		strcheckoutZipCode = CommonMethods
				.getStringTrimmingSpaces(strcheckoutZipCode.substring(strcheckoutZipCode.lastIndexOf(",") + 1));
		if (!ConstantMain.Is_CA_Locale) {
			strcheckoutZipCode = String.valueOf(CommonMethods.getNumericValue(strcheckoutZipCode));
		}

		Reporter.log("Default address 'zip/postal code' --> " + strcheckoutZipCode);
		String strPaymentOptionsPgZipcode = cardDetails.get("zipcode");

		boolean isDefaultCCZipcodeMatch = strPaymentOptionsPgZipcode.equalsIgnoreCase(strcheckoutZipCode);

		objSA.assertTrue(isDefaultCCZipcodeMatch,
				" Zipcode/postalcode--> Account mgmt-> 'Payment options pg'--> Edit default CC-> "
						+ strPaymentOptionsPgZipcode + " checkout-> default CC->-> " + strcheckoutZipCode + " match");

		objSA.assertAll();
	}

	public static void verifyChangePassValidationMsg(int iTestCaseRow) throws Throwable {
	
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_Password_PROD_USA);
		String newPasswordStartingText = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantChangePassword_N24.Col_NewPasswordStartingText);
		int coloumnNumber = ConstantChangePassword_N24.Col_Password_PROD_USA;
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			coloumnNumber = ConstantChangePassword_N24.Col_Password_UAT_USA;
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			coloumnNumber = ConstantChangePassword_N24.Col_Password_UAT_CANADA;
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			coloumnNumber = ConstantChangePassword_N24.Col_Password_QA_USA;
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			coloumnNumber = ConstantChangePassword_N24.Col_Password_QA_CANADA;
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			coloumnNumber = ConstantChangePassword_N24.Col_Password_PROD_CANADA;
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_Password_PROD_CANADA);

		}
		LoginGecWebAction.completeSignIn(userName, password);
		NavigateToLeftSideManuAccountAdminPages("ACCOUNT_DETAILS");
		changePasswardAndCheckValidationMsg(newPasswordStartingText, password, iTestCaseRow, coloumnNumber);
	}

	public static void verifyAccountDetailsChangePrimaryEmailId(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String registeredEmailId = PropertyLoader.getInstance().getProperty("RegisteredEmailId_PROD_USA");

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			registeredEmailId = PropertyLoader.getInstance().getProperty("RegisteredEmailId_UAT_USA");

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			registeredEmailId = PropertyLoader.getInstance().getProperty("RegisteredEmailId_UAT_CA");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			registeredEmailId = PropertyLoader.getInstance().getProperty("RegisteredEmailId_QA_USA");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			registeredEmailId = PropertyLoader.getInstance().getProperty("RegisteredEmailId_QA_CA");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			registeredEmailId = PropertyLoader.getInstance().getProperty("RegisteredEmailId_PROD_CA");
		}
		LoginGecWebAction.completeSignIn(userName, password);
		NavigateToLeftSideManuAccountAdminPages("ACCOUNT_DETAILS");
		Thread.sleep(3000);
		AccountManagementPage.enter_AccountDetailsPrimaryEmailId(registeredEmailId);
		boolean isValidationMsgPresent = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.AccountDetails.PrimaryMailId.AlreadyRegisteredValidationMsg"),
						10);
		subTCList.add(
				"Account details --> enter already registered primary email id  --> validation message displayed.Status=> "
						+ isValidationMsgPresent);
		objSA.assertTrue(isValidationMsgPresent,
				"Account details --> enter already registered primary email id  --> validation message displayed.");
		if (isValidationMsgPresent) {
			String strValidationMsg = CommonMethods
					.getElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountManagemantPage.AccountDetails.PrimaryMailId.AlreadyRegisteredValidationMsg")), "")
					.getText();
			Reporter.log("Validation message at web ------> " + strValidationMsg);

		}

		registeredEmailId = "TestAuto" + CommonMethods.getCurrentDateTimeHHMM() + "@yahoo.com";

		AccountManagementPage.enter_AccountDetailsPrimaryEmailId(registeredEmailId);
		Thread.sleep(2000);
		boolean isSaveDetailsButtonDisabled = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("AccountManagemantPage.AccountDetails.DisabledSaveDetailsButton"),
				5);

		Assert.assertFalse(isSaveDetailsButtonDisabled,
				"Account details --> change primary email id --> 'save details' button disabled");
		AccountManagementPage.click_saveDetailsButton();

		isValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("AccountManagemantPage.AccountDetails.AccountUpdateSuccessfullyValidationMsg"),
				30);
		objSA.assertTrue(isValidationMsgPresent,
				"Account details --> change primary email id  --> 'Account updated sucessfully' message displayed.");
		String strAccountUpdateValidationMsg = CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.AccountDetails.AccountUpdateSuccessfullyValidationMsg")),
						"")
				.getText();
		Reporter.log("<--- Validation msg at web ---> " + strAccountUpdateValidationMsg);

		Thread.sleep(2000);
		Reporter.log("<--- Reset primary email id to existing --->");
		AccountManagementPage.enter_AccountDetailsPrimaryEmailId(userName);

		AccountManagementPage.click_saveDetailsButton();

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static void changePasswardAndCheckValidationMsg(String strNewpasswordStatingText, String strPassword,
			int iTestCaseRow, int coloumnNumber) throws Throwable {
		String newPassword = "";
		String strNewPasswordExcelPath="";
		try {
			SoftAssert objSA = new SoftAssert();

			String strValidationMsg = "";
			ArrayList<String> oldPasswordList = new ArrayList<String>();
			oldPasswordList.add(strPassword);
			for (int i = 0; i < 3; i++) {
				int oldPasswordCount = oldPasswordList.size();
				String currentPassword = oldPasswordList.get(i);

				for (int j = 0; j < oldPasswordCount; j++) {
					Reporter.log("  ");
					String oldPass = oldPasswordList.get(j);
					Reporter.log("(" + (j + 1) + ")** For old password --> " + oldPass
							+ " verify 'Password should not be last three password' validation msg displayed or not ");
					AccountManagementPage.enter_CurrentPassword(currentPassword);
					AccountManagementPage.enter_NewPassword(oldPass);
					AccountManagementPage.enter_ReEnterPassword(oldPass);

					Thread.sleep(1000);
					AccountManagementPage.click_saveDetailsButton();

					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"AccountManagemantPage.AccountDetails.PassShouldNotOneOfYourLast3PassValidationMsg"),
							20);
					strValidationMsg = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"AccountManagemantPage.AccountDetails.PassShouldNotOneOfYourLast3PassValidationMsg")),
							"").getText();

					Reporter.log("<--- Validation msg at web ---> " + strValidationMsg);

					strValidationMsg = CommonMethods.getStringTrimmingSpaces(strValidationMsg);

					boolean isShouldNotOneOfLastThreePassMsgPresent = strValidationMsg
							.equalsIgnoreCase(PropertyLoader.getInstance().getProperty(
									"AccountManagemantPage.AccountDetails.PassShouldNotOneOfYourLast3PassValidationMsgText"));
					objSA.assertTrue(isShouldNotOneOfLastThreePassMsgPresent,
							"(" + (j + 1) + ")** For old password --> " + oldPass
									+ " 'Password should not be last three password' validation msg displayed.");
				}
				newPassword = strNewpasswordStatingText + String
						.valueOf(CommonMethods.getPlaneRandomNumber(3) + CommonMethods.getCurrentDateTimeMMDDSS());
				Reporter.log("  ");
				Reporter.log("<--- Change password ---> New password ---> " + newPassword);
				AccountManagementPage.enter_CurrentPassword(currentPassword);

				AccountManagementPage.enter_NewPassword(newPassword);
				AccountManagementPage.enter_ReEnterPassword(newPassword);

				Thread.sleep(1000);
				AccountManagementPage.click_saveDetailsButton();
				oldPasswordList.add(newPassword);

			}
			System.out.println("<---------- oldPasswordList------>  " + oldPasswordList);
			Reporter.log("  ");
			Reporter.log(
					"<---- Change password to old passowrd which is before three passwords --> verify password change or not");
			changPasswardFunction(newPassword, strPassword);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountManagemantPage.AccountDetails.AccountUpdateSuccessfullyValidationMsg"),
					60);

			try {
				strValidationMsg = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.AccountDetails.AccountUpdateSuccessfullyValidationMsg")),
						"").getText();
				Reporter.log("<--- Validation msg at web ---> " + strValidationMsg);

			} catch (Exception e) {
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.AccountDetails.PassShouldNotOneOfYourLast3PassValidationMsg"),
						40);

				strValidationMsg = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"AccountManagemantPage.AccountDetails.PassShouldNotOneOfYourLast3PassValidationMsg")),
						"").getText();
				Reporter.log("<--- Validation msg at web ---> " + strValidationMsg);

			}

			strValidationMsg = CommonMethods.getStringTrimmingSpaces(strValidationMsg);

			boolean isAccountUpdateSuccessfullyMsgPresent = strValidationMsg
					.equalsIgnoreCase(PropertyLoader.getInstance().getProperty(
							"AccountManagemantPage.AccountDetails.AccountUpdateSuccessfullyValidationMsgText"));
			objSA.assertTrue(isAccountUpdateSuccessfullyMsgPresent,
					" For password --> " + strPassword + "'Account updated successfully' validation msg displayed.");
			
			strNewPasswordExcelPath=(String) SessionUtils.getSessionAttribute("ChgPwdExcelPath");
			 if(strNewPasswordExcelPath==null) {
				 strNewPasswordExcelPath=PropertyLoader.getInstance().getProperty("NewPasswordExcel");
			 }
			ExcelUtils.updateSingleColumnAllRowsDataInExcel_N24(
					strNewPasswordExcelPath, "ChangePassword_N24", coloumnNumber,
					ExcelUtils.rowCount, strPassword);

			objSA.assertAll();
		} catch (Exception e) {

			CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "LassThreePasswordMsgTc");

			if (!(newPassword.isEmpty())) {
				ExcelUtils.updateSingleColumnAllRowsDataInExcel_N24(
						strNewPasswordExcelPath, "ChangePassword_N24",
						coloumnNumber, ExcelUtils.rowCount, newPassword);
			}

			Assert.assertTrue(false, "Account password change sucessfully");

		}
	}

	public static void verifyBrowserHistoryPage(int iTestCaseRow) throws Throwable {

		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantAccountManagement_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_USA);
		String strAction = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
			// strAction = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
			// strAction = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
			// strAction = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantAccountManagement_N24.Col_SearchKey_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_CANADA);
			// strAction = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
			// strAction = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);

		}

		LoginGecWebAction.completeSignIn(userName, password);
		NavigateToAccountAdminPages("BROWSE_HISTORY");

		navigateBrowserHistoryPage(strAction);

	}

	public static void navigateBrowserHistoryPage(String strAction)
			throws ParseException, Throwable, InterruptedException {
		int loopCount=0;
		boolean isCallForPricingProductPresent=false;
		String strSelectedProductXpath ="";
		String strBrowsePgProductPrice = "";
		String strProductGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.BrowseHistory.ProductGridList");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strProductGridXpath, 20);
		Thread.sleep(7000);
		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductGridXpath));
		int initialProductCount = productGridList.size();
		do {
		int randomIndex = CommonMethods.getRandomInt(1, initialProductCount);
		strSelectedProductXpath = strProductGridXpath + "[" + randomIndex + "]";
		strBrowsePgProductPrice = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strSelectedProductXpath
				+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ProductPrice")), "")
				.getText();
		isCallForPricingProductPresent=	strBrowsePgProductPrice.contains(PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ProductPrice.CallForPricingText"));
		loopCount++;
		}while(isCallForPricingProductPresent && loopCount<=5);
		switch (strAction) {
		case "PDP_REDIRECTION":

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strSelectedProductXpath));
			String strBrowsePgProductName = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strSelectedProductXpath
					+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ProductName")), "")
					.getText();
			Reporter.log("BrowsePgProductName --> " + strBrowsePgProductName);
			strBrowsePgProductName = CommonMethods.getStringTrimmingSpaces(strBrowsePgProductName);
			String strBrowsePgProductKey = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strSelectedProductXpath
					+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ProductKey")), "")
					.getText();

			Reporter.log("BrowsePgProductKey --> " + strBrowsePgProductKey);
//			strBrowsePgProductPrice = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strSelectedProductXpath
//					+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ProductPrice")), "")
//					.getText();
			Reporter.log("BrowsePgProductPrice --> " + strBrowsePgProductPrice);
			double BrowsePgProductPrice = CommonMethods.getNumericDollerAmount(strBrowsePgProductPrice);
			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strSelectedProductXpath
					+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ProductName")),
					"ProductName");

			Reporter.log(
					"Browse history page --> Click on one product randomely --> Verify user is redirect on PDP or not");
			boolean isUserRedirectedToPDPPage = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.xpathproductdetailsTitle"),
					30);

			Assert.assertTrue(isUserRedirectedToPDPPage,
					"Browse history page --> Click on one product randomely --> User redirected to PDP");

			String PDPProductName = ProductDetailsPage.get_ItemNameElement().getText();

			Reporter.log("PDPProductName --> " + PDPProductName);
			PDPProductName = CommonMethods.getStringTrimmingSpaces(PDPProductName);
			String PDPProductKey = ProductDetailsPage.get_ItemKeyElement().getText();
			PDPProductKey = CommonMethods
					.getStringTrimmingSpaces(PDPProductKey.substring(PDPProductKey.indexOf(':') + 1));
			Reporter.log("PDPProductKey --> " + PDPProductKey);
			String strPDPProductPrice = ProductDetailsPage.get_ItemPrice().getText();

			Reporter.log("PDPProductPrice --> " + strPDPProductPrice);
			double PDPProductPrice = CommonMethods.getNumericDollerAmount(strPDPProductPrice);

			Assert.assertTrue(strBrowsePgProductName.equalsIgnoreCase(PDPProductName),
					"Product name--> Browse history page --> " + strBrowsePgProductName + " PDP --> " + PDPProductName
							+ " match");

			Assert.assertTrue(strBrowsePgProductKey.equalsIgnoreCase(PDPProductKey),
					"Product key--> Browse history page --> " + strBrowsePgProductKey + " PDP --> " + PDPProductKey
							+ " match");

			Assert.assertTrue(BrowsePgProductPrice == PDPProductPrice, "Product price --> Browse history page --> "
					+ BrowsePgProductPrice + " PDP --> " + PDPProductPrice + " match");

			break;
		case "REMOVE_SINGLE":
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strSelectedProductXpath));
			strBrowsePgProductKey = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strSelectedProductXpath
					+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ProductKey")), "")
					.getText();
			Reporter.log("Remove randomely selected product having key --> " + strBrowsePgProductKey);
			CommonMethods
					.clickElement(getInstance().getDriver(),
							By.xpath(strSelectedProductXpath + PropertyLoader.getInstance()
									.getProperty("AccountManagemantPage.BrowseHistory.ProductRemoveLink")),
							"RemoveLink");

			Thread.sleep(7000);
			productGridList.clear();
			productGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strProductGridXpath));
			int ProductCount = productGridList.size();
			Reporter.log("Searching removed product key --> " + strBrowsePgProductKey + " in remaining product list");
			for (int i = 1; i <= ProductCount; i++) {

				strSelectedProductXpath = strProductGridXpath + "[" + i + "]";
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strSelectedProductXpath));
				String strItemkey = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strSelectedProductXpath
						+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ProductKey")),
						"").getText();

				Assert.assertFalse(strItemkey.contains(strBrowsePgProductKey),
						"Browse history page --> Remove product key " + strBrowsePgProductKey
								+ " present in browse history");

			}

			break;

		case "REMOVE_ALL":
			if (!(productGridList.isEmpty())) {
				productGridList.clear();
			}
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ClearAllLink")));
			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("AccountManagemantPage.BrowseHistory.ClearAllLink")),
					"ClearAllLink");

			Thread.sleep(2000);
			productGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strProductGridXpath));
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("AccountManagemantPage.BrowseHistory.NoRecentlyViewItemMsg"), 15);
			Reporter.log(
					"Text message present on web --> "
							+ CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance().getProperty(
													"AccountManagemantPage.BrowseHistory.NoRecentlyViewItemMsg")),
											"")
									.getText());

			Assert.assertTrue(productGridList.isEmpty(),
					"Browse history page --> Remove all product --> browse history page empty ");

			break;

		}
	}

	public static void ChangePassword_N24(int iTestCaseRow) throws Throwable {
		String newPassword = null;
		String strNewPasswordExcelPath="";
		int coloumnNumber = 0;
		int loopCount=0;
		try {
			coloumnNumber = ConstantChangePassword_N24.Col_Password_PROD_USA;
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, coloumnNumber);
			String newPasswordStart = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantChangePassword_N24.Col_NewPasswordStartingText);
			String loginFrom = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_LoginFrom);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				coloumnNumber = ConstantChangePassword_N24.Col_Password_UAT_USA;
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, coloumnNumber);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				coloumnNumber = ConstantChangePassword_N24.Col_Password_UAT_CANADA;
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, coloumnNumber);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				coloumnNumber = ConstantChangePassword_N24.Col_Password_QA_USA;
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, coloumnNumber);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				coloumnNumber = ConstantChangePassword_N24.Col_Password_QA_CANADA;
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, coloumnNumber);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				coloumnNumber = ConstantChangePassword_N24.Col_Password_PROD_CANADA;
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantChangePassword_N24.Col_EmailId_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, coloumnNumber);

			}
			String ItemKeyList = CommonMethods.getInputDataString();
			LoginGecWebAction.completeSignIn(userName, password);

			LoginGecWebAction.click_Login_MyAccount_CommonLink();

			AccountManagementPage.click_AccountDetailsLink();

			CommonMethods.getCurrentMonthDayYear();
			String currentYear = String.valueOf(CommonMethods.currentYear);
			currentYear = currentYear.substring(2);
			newPassword = newPasswordStart + CommonMethods.getPlaneRandomString(3)
					+ String.valueOf(CommonMethods.currentDate) + String.valueOf(CommonMethods.currentMonth)
					+ currentYear;

			System.out.println("<------------ newPassword " + newPassword);

			changPasswardFunction(password, newPassword);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			LoginGecWebPage.click_SignoutButton();

			switch (loginFrom) {
			case "NORMAL":

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				Reporter.log(
						"<-- Change password--> Logout --> Login with new password--> verify user able to login or not -->");
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, newPassword);

				boolean isLoginPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 5);

				Assert.assertFalse(isLoginPagePresent,
						"User change password -> logout-> login => User unable to login");
				break;

			case "CHECKOUT":
				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(2000);
					isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}
				
				
				Reporter.log(
						"<--- Change password--> Logout --> Checkout-> Login with new password--> verify user able to login or not --> ");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, newPassword);
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath"),
						70);
				boolean isCompleteorederpagepresent = getInstance().getDriver().getCurrentUrl()
						.contains("CheckOut".toLowerCase());
				Assert.assertTrue(isCompleteorederpagepresent,
						"Change password--> Logout --> Checkout-> Login at checkout with new password => 'Complete order page' displayed");
				Reporter.log(
						"Change password--> Logout --> Checkout -> Login with new password => 'Complete order page' displayed");

				break;

			case "WISHLIST":
				SearchResultAction.navigateToSearchResultPageFromSearchBar_New(ItemKeyList);
				SearchResultPage.click_WishListIcon(1);
				Reporter.log(
						"<-- Change password--> Logout --> WishList-> Login with new password--> verify user able to login or not -->");
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, newPassword);
				boolean isSignInSuccessfullMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("WishList.SignInSuccessfulMsg"), 10);

				Assert.assertTrue(isSignInSuccessfullMsgPresent,
						"Change password--> Logout --> Wishlist-> Login at checkout with new password => User unable to login");

				Reporter.log("Text Message at web---> " + CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("WishList.SignInSuccessfulMsg")), "")
						.getText());

				break;

			}
  strNewPasswordExcelPath=(String) SessionUtils.getSessionAttribute("ChgPwdExcelPath");
 if(strNewPasswordExcelPath==null) {
	 strNewPasswordExcelPath=PropertyLoader.getInstance().getProperty("NewPasswordExcel_Sandesh");
 }
			ExcelUtils.updateSingleColumnAllRowsDataInExcel_N24(
					strNewPasswordExcelPath, "ChangePassword_N24", coloumnNumber,
					ExcelUtils.rowCount, newPassword);

			} catch (Exception e) {
			if (!(newPassword.isEmpty())) {
				ExcelUtils.updateSingleColumnAllRowsDataInExcel_N24(
						strNewPasswordExcelPath, "ChangePassword_N24",
						coloumnNumber, ExcelUtils.rowCount, newPassword);
			}
		}
		// ** 'Change password' functionality changes old password is not set as
		// default password now so commented below code by sandesh 26 dec 2023

		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		//
		// AccountManagementPage.click_AccountDetailsLink();
		//
		// changPasswardFunction(newPassword, password);
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		// LoginGecWebPage.hover_LoginMyAccountCommonButton();
		//
		// LoginGecWebPage.click_SignoutButton();

		// userLogout(driver);

	}

	public static void addProductTolistAndNavigateToManageListPage(String strTestCaseName, String strUserName,
			String strPassword, String ItemKeyList, String strWishListName, boolean isCreateNewList,
			boolean isAllItemAddedToSameList) throws Throwable {

		// SearchResultAction.addMultipleProductInWishList(ItemKeyList,
		// strWishListName, true, 1, "", "", 1);
		// strWishListName =
		// SearchResultAction.addSearchProductInWishList_V1(ItemKeyList,
		// strWishListName, false,
		// strTestCaseName, strUserName, strPassword);
		strWishListName = SearchResultAction.addSearchProductInWishList_V2(strTestCaseName, ItemKeyList, strUserName,
				strPassword, strWishListName, isCreateNewList, isAllItemAddedToSameList);
		NavigateToAccountAdminPages("SHOPPING_LISTS");
		Thread.sleep(2000);

		List<WebElement> allShoppingListTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));

		for (int i = 1; i <= allShoppingListTilesList.size(); i++) {
			String strShoppingListTileXpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath") + "[" + i + "]";
			String strshoppingListNameXpath = strShoppingListTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strshoppingListNameXpath, 5);

			String strShoopingListName = AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath)
					.getText();

			System.out.println("strShoopingListName--> " + strShoopingListName);
			if (strShoopingListName.equalsIgnoreCase(strWishListName)) {
				Thread.sleep(5000);
				try {
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath));
					AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).click();
				} catch (Exception e) {
					Thread.sleep(3000);
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath));
					AccountManagementPage.get_ShoppingListNameElement(strshoppingListNameXpath).click();
				}
				break;
			}

		}

	}

	public static void VerifyManageListPageDiffProductTypePrice(int iTestCaseRow) {
		SoftAssert objSA = new SoftAssert();
		String strManageListGrid = PropertyLoader.getInstance()
				.getProperty("AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid");
		String strProductDetailsTile = strManageListGrid + PropertyLoader.getInstance().getProperty(
				"AccountManagemantPage.ManageOrders.ShoppingList.ManageList.ListDetailsGrid.ProductDetailsTile");

		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_USA);

			String ItemkeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_SearchKey_PROD_USA);

			String strAction = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);
				ItemkeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_SearchKey_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_UAT_CANADA);
				ItemkeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_SearchKey_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);
				ItemkeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_SearchKey_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_QA_CANADA);
				ItemkeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_PROD_CANADA);
				ItemkeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_SearchKey_PROD_CANADA);

			}

			boolean isCreateNewList = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_isCreateNewList));

			boolean isAllItemAddedToSameList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_isAllItemAddedToSameList));

			boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase()
					.contains("UserLoggedIn".toLowerCase());
			CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, true, userName, password);

			addProductTolistAndNavigateToManageListPage(strTestCase, userName, password, ItemkeyList, "",
					isCreateNewList, isAllItemAddedToSameList);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strProductDetailsTile, 50);
			// List<WebElement> shoppingListProductDetailsTileList =
			// CommonMethods.getAllElements(driver,
			// By.xpath(strProductDetailsTile));

			String strManageShoppinglstProductPrice = AccountManagementPage
					.get_ManageListProductPrice(strProductDetailsTile, 1).getText();
			// String strManageShoppinglstProductName
			// =AccountManagementPage.get_ManageListProductName(strProductDetailsTile,
			// 1).getText();
			String strManageShoppinglstProductKey = AccountManagementPage
					.get_ManageListProductKey(strProductDetailsTile, 1).getText();

			strManageShoppinglstProductPrice = CommonMethods.getStringTrimmingSpaces(strManageShoppinglstProductPrice);
			switch (strAction) {
			case "SeePriceInCart":

				boolean isTextPresent = strManageShoppinglstProductPrice.equalsIgnoreCase(strAction);

				objSA.assertTrue(isTextPresent,
						"Manage shopping list page --> See price in cart product --> 'See price in cart' text present");

				AccountManagementPage.click_ManageListAddAllItemsToCart();

				Thread.sleep(3000);
				SearchResultPage.click_ViewCartCheckOutButton();

				Reporter.log("'Shopping cart'-> Verify item present or not");

				boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"),
						5);
				boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

				if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

					List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
							By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

					int intshoppingCartCount = tr_collection_ShoppingCart.size();

					Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART =>  " + intshoppingCartCount);
					System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " + intshoppingCartCount);

					Thread.sleep(4000);

					String itemKey_ShoppingCart = "";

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

							itemKey_ShoppingCart = ViewCartPage.get_ShoppingCartItemKey(strShoppingCartGridXpath)
									.getText();
							System.out.println("Product Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);

							// itemName_ShoppingCart =
							// CommonMethods.getStringTrimmingSpaces(
							// ViewCartPage.get_ShoppingCartItemName(strShoppingCartGridXpath).getText());

							if (itemKey_ShoppingCart.equalsIgnoreCase(strManageShoppinglstProductKey)) {

								String itemPrice_ShoppingCart = String.valueOf(CommonMethods.getNumericDollerAmount(
										ViewCartPage.get_ShoppingCartItemPrice(strShoppingCartGridXpath).getText()));

								Reporter.log("Shopping cart --> 'See price in cart' item price --> "
										+ itemPrice_ShoppingCart);
								itemPrice_ShoppingCart = CommonMethods.getStringTrimmingSpaces(itemPrice_ShoppingCart);
								objSA.assertFalse(itemPrice_ShoppingCart.equalsIgnoreCase(strAction),
										"'See price in cart' product --> Wishlist to cart --> Product price should be 'see price in cart'");

								break;
							}

						} else {
							System.out.println(
									"Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
						}

					}

				} else {
					System.out.println(
							"Post validation==> Shopping Cart :- Cart is empty And The Item not  successfully added from 'Manage Shopping list'  page to cart");
					Reporter.log(
							"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from 'Manage Shopping list'  page to cart ");
					Assert.fail(
							"Post validation==> Cart is empty And Items not added from 'Manage Shopping list'  page to cart");
				}
				break;
			case "CallForPricing":

				isTextPresent = strManageShoppinglstProductPrice.equalsIgnoreCase(strAction);

				objSA.assertTrue(isTextPresent,
						"Manage shopping list page --> Call for pricing product --> 'Call for pricing' text present");
				Reporter.log(
						"<-- Manage shopping list page --> Call for pricing product--> verify product added to cart or not -->");
				AccountManagementPage.click_ManageListAddAllItemsToCart();

				boolean isMiniCartPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.ViewCart.CheckOut.Button.Xpath"),
						5);
				objSA.assertFalse(isMiniCartPresent,
						"Manage shopping list page --> 'Call for pricing' product --> Click 'Add All item to cart' button --> minicart present");
				break;

			}

			objSA.assertAll();
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			Assert.fail("Failure cause ---> " + e);
		}

	}

	public static void navigateAccountOverviewPage(int iTestCaseRow) {

		SoftAssert objSA = new SoftAssert();

		try {

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_USA);

			String strAction = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_PROD_CANADA);

			}

			LoginGecWebAction.completeSignIn(userName, password);

			NavigateToAccountAdminPages("MYAACCOUNT");

			switch (strAction) {
			case "VIEWORDERHISTORY":
				Thread.sleep(3000);
				AccountManagementPage.click_AccountOverviewViewOrderHistory();
				Reporter.log(
						"Account overview page--> Click 'view order history' link --> verify user navigate to 'order history' page or not");
				Thread.sleep(2000);
				boolean isOrderHistoryPagePresent = CommonMethods
						.waitTillMultipleElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath"),
								10);
				objSA.assertTrue(isOrderHistoryPagePresent,
						"Account overview --> Click on'view order history' link --> order history page displayed.");

				break;

			case "VIEWORDERANDORDERNUMBER":

				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
						.getInstance().getProperty("AccountManagemantPage.Overview.TrackRecentOrderTileList"), 10);
				Thread.sleep(1000);
				List<WebElement> TrackRecentOrderTileList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountManagemantPage.Overview.TrackRecentOrderTileList")));
				int randomIndex = CommonMethods.getRandomInt(1, TrackRecentOrderTileList.size());

				Reporter.log("Account overview page--> Select '" + randomIndex
						+ "' product --> Click 'view order' link --> verify user navigate to 'order details' page or not");

				Thread.sleep(1000);
				AccountManagementPage.click_AccountOverviewViewOrder(randomIndex);
				Thread.sleep(1000);
				boolean isOrderDetailsPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistroy.OrderDetails.OrderNumber"),
						50);
				objSA.assertTrue(isOrderDetailsPagePresent,
						"Account overview --> Click on'View order' --> 'Order details' page displayed.");
				getInstance().getDriver().navigate().back();
				Thread.sleep(2000);
				Reporter.log("<-- Navigate back to 'account overview' page--> ");
				AccountManagementPage.click_AccountOverviewOrderNumber(randomIndex);
				Thread.sleep(1000);
				Reporter.log("Account overview page--> Select '" + randomIndex
						+ "' product --> Click 'Order Number' link --> verify user navigate to 'order details' page or not");
				isOrderDetailsPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistroy.OrderDetails.OrderNumber"),
						50);
				objSA.assertTrue(isOrderDetailsPagePresent,
						"Account overview --> Click 'Order number'link --> 'Order details' page displayed.");

				break;
			case "QUOTESVIEWALL":

				AccountManagementPage.click_AccountOverviewQuotesViewAll();
				Thread.sleep(1000);
				Reporter.log(
						"Account overview page--> Click 'Quote view all' link --> verify user navigate to 'Retrive quote' page or not");
				boolean isRetriveQuotesPagePresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("Quoteretrivepage.QuoteNumberList"), 10);
				objSA.assertTrue(isRetriveQuotesPagePresent,
						"Account overview --> Click on'Quotes view all link ' --> 'Retrive quotes' page displayed.");
				break;

			case "SALESREPSENDREQUEST":
				int loopCount = 0;
				AccountManagementPage.click_SendRequest();
				boolean isSendRequestButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.SendRequest"), 5);
				while (isSendRequestButtonPresent && loopCount <= 3) {
					Thread.sleep(500);
					isSendRequestButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
							+ PropertyLoader.getInstance().getProperty("AccountManagemantPage.Overview.SendRequest"),
							5);
					loopCount++;
				}

				boolean isConformationMsgPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("AccountManagemantPage.Overview.SendRequest.ConformationMsgXpath"),
								30);
				objSA.assertTrue(isConformationMsgPresent,
						"Account overview --> Click on'Send request button' --> conformation message displayed.");
				String strConformationMsg = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty(
										"AccountManagemantPage.Overview.SendRequest.ConformationMsgXpath")),
								"")
						.getText();

				Reporter.log("Message at web --> " + strConformationMsg);
				strConformationMsg = CommonMethods.getStringTrimmingSpaces(strConformationMsg);
				objSA.assertTrue(
						strConformationMsg.equalsIgnoreCase(PropertyLoader.getInstance()
								.getProperty("AccountManagemantPage.Overview.SendRequest.ConformationMsg")),
						"Account overview --> Click on'Send request button' --> Conformation msg as per requirement");

				break;

			}

			objSA.assertAll();
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			Assert.fail();
		}
	}

	public static void navigateSavingsAndReportsPage(int iTestCaseRow) {
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String selectedOptionText = "";
		try {

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_USA);

			String strAction = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey);
			String strStartDate = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Start_Date);
			String strEndDate = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_End_Date);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_PROD_CANADA);

			}

			LoginGecWebAction.completeSignIn(userName, password);

			NavigateToLeftSideManuAccountAdminPages("SAVINGS_&_REPORTS");

			switch (strAction) {
			case "DOWNLOAD":

				AccountManagementPage.click_SavingsAndReportReports();

				selectedOptionText = reportsPageSelectFilterOptions(strStartDate, strEndDate);
				if (selectedOptionText.equalsIgnoreCase("XLS")) {
					selectedOptionText = "xlsx";
				}
				Thread.sleep(10000);
				CommonMethods
						.waitTillElementIsVisibleByFluentWait(getInstance().getDriver(),
								PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.TableCellList"),
								60, 5);

				boolean isDataTablePresent = CommonMethods
						.waitTillMultipleElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.TableCellList"),
								80);

				subTCList.add("After apply filter table data/values present Status=> " + isDataTablePresent);

				objSA.assertTrue(isDataTablePresent, "After apply filter table data/values present");

				String strTableRowXpath = PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.TableRowList");
				List<WebElement> TableRowList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strTableRowXpath));
				int tableRowCount = TableRowList.size();

				Reporter.log("<-- After apply filter table data/values present or not --> ");

				Reporter.log("<-- There are --> '" + tableRowCount + "' rows in table -->");
				for (int i = 1; i <= tableRowCount; i++) {
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strTableRowXpath + "[" + i + "]"));
					// Reporter.log("<-- For " + i + " Table Row -->");
					System.out.println("<-- For " + i + " Table Row -->");
					List<WebElement> TableCellList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(strTableRowXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
									"AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.TableCellList")));
					int tableCellCount = TableCellList.size();
					for (int j = 0; j < tableCellCount; j++) {

						// Reporter.log("Data present At Table-->" +
						// TableCellList.get(j).getText());
						System.out.println("Data present At Table-->" + TableCellList.get(j).getText());
					}
					// Reporter.log(" ");
					System.out.println(" ");
				}

				AccountManagementPage.click_SavingsAndReportReportsDownload();

				Reporter.log("<--- Verify downloaded file present in download folder or not --> ");
				Thread.sleep(20000);
				// boolean isDownlodedFilePresent =
				// CommonMethods.verifyDownloadedFileAtLocation("report",
				// "." + selectedOptionText.toLowerCase());
				// boolean isDownlodedFilePresent =
				// CommonMethods.verifyDownloadedFileAtLocation_New("report",
				// "." + selectedOptionText.toLowerCase(), 120, 5);
				// objSA.assertTrue(isDownlodedFilePresent,
				// "Savings and reports page--> Reports --> Select file type -->
				// select " + selectedOptionText
				// + " option. file present in download folder");

				CommonMethods.verifyDownloadedFileAtLocation_New("report", "." + selectedOptionText.toLowerCase(), 120,
						5);
				// objSA.assertTrue(isDownlodedFilePresent,
				// "Savings and reports page--> Reports --> Select file type -->
				// select " + selectedOptionText
				// + " option. file present in download folder");

				break;

			case "PRINT":
				AccountManagementPage.click_SavingsAndReportReports();

				selectedOptionText = reportsPageSelectFilterOptions(strStartDate, strEndDate);
				Thread.sleep(2000);
				AccountManagementPage.click_SavingsAndReportReportsPrint();
				Reporter.log("<--- Verify Print preview screen displayed or not. --> ");
				Thread.sleep(7000);

				Set<String> browserWindowList = getInstance().getDriver().getWindowHandles();
				for (String string : browserWindowList) {
					System.out.println("browserWindowList ---> " + string);
				}

				Iterator<String> list = browserWindowList.iterator();

				String parent = list.next();
				String printPreview = list.next();
				String child = list.next();
				getInstance().getDriver().switchTo().window(printPreview);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "SavingsAndReportsPrintPreview_1");

				getInstance().getDriver().switchTo().window(child);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "SavingsAndReportsPrintPreview_2");
				getInstance().getDriver().switchTo().window(parent);
				break;

			}

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

			objSA.assertAll();
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			Assert.fail();
		}

	}

	public static String reportsPageSelectFilterOptions(String strStartDate, String strEndDate)
			throws ParseException, Exception, InterruptedException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.DateRangeListBox"),
				20);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.DateRangeListBox")),
				"DateRangeListBox");

		List<WebElement> DateOptionsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.DateRangeListBox.DateOptionsList")));
		int DateOptionsListCount = DateOptionsList.size();
		int RandomIndex = CommonMethods.getRandomInt(0, (DateOptionsListCount - 1));
		WebElement DateOptionsElement = DateOptionsList.get(RandomIndex);
		String selectedOptionText = DateOptionsElement.getText();
		Reporter.log("<-- Savings and reports page--> Reports --> Date range --> select --> '" + selectedOptionText
				+ "' option");

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), DateOptionsElement);
		DateOptionsElement.click();
		Thread.sleep(1000);
		if (selectedOptionText.equalsIgnoreCase("Custom Range")) {
			OrderHistorySearchAction.selectDate(getInstance().getDriver(), strStartDate, strEndDate);
		}

		Thread.sleep(5000);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.SelectFileTypeListBox")),
				"SelectFileTypeListBox");

		List<WebElement> FileTypeOptionsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.SavingsAndReports.ReportsTab.DateRangeListBox.DateOptionsList")));
		int FileTypeOptionsListCount = FileTypeOptionsList.size();
		RandomIndex = CommonMethods.getRandomInt(0, (FileTypeOptionsListCount - 1));
		WebElement FileTypeOptionsElement = FileTypeOptionsList.get(RandomIndex);
		selectedOptionText = FileTypeOptionsElement.getText();
		Reporter.log("<-- Savings and reports page--> Reports --> Select file type --> select --> '"
				+ selectedOptionText + "' option");

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), FileTypeOptionsElement);
		FileTypeOptionsElement.click();
		return selectedOptionText;
	}

	public static void verifyInvoicesDownload(int iTestCaseRow) {
		int RandomIndex = 0;
		int checkboxCheckedCount = 0;
		try {
			// String strTestCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantAccountManagement_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_USA);
			String actionFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey);
			ArrayList<String> checkedCheckboxList = new ArrayList<String>();
			ArrayList<String> selectedInvoiceNumList = new ArrayList<String>();
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_PROD_CANADA);

			}
			String strInvoiceArrayList = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList");
			// boolean isTcContainsBulk =
			// strTestCaseName.toLowerCase().contains("bulk");
			LoginGecWebAction.completeSignIn(userName, password);

			NavigateToAccountAdminPages("INVOICES");
			// Thread.sleep(5000);
			CommonMethods.waitTillElementIsVisibleByFluentWait(getInstance().getDriver(),
					PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList"),
					120, 5);
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList")));
			boolean isInvoicesTablePresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList"),
					200);

			Assert.assertTrue(isInvoicesTablePresent, "Invoices table present.");
			List<WebElement> InvoiceList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strInvoiceArrayList));

			switch (actionFlag) {
			case "SINGLE":
				if (InvoiceList.size() != 1)
					RandomIndex = CommonMethods.getRandomInt(1, (InvoiceList.size() - 1));
				String strInvoiceNumber = InvoiceList.get(RandomIndex).getText();
				selectedInvoiceNumList.add(strInvoiceNumber);
				Reporter.log("<--- Invoice number --> " + strInvoiceNumber + " selected to download ---> ");
				Reporter.log("Click on invoice number");
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), InvoiceList.get(RandomIndex));
				InvoiceList.get(RandomIndex).click();
				Thread.sleep(15000);

				// CommonMethods.verifyDownloadedFileAtLocation(strInvoiceNumber,
				// "." + "pdf");
				// CommonMethods.verifyDownloadedFileAtLocation(selectedInvoiceNumList,
				// "." + "pdf");
				CommonMethods.verifyDownloadedFileAtLocation_New(selectedInvoiceNumList, ".pdf", 120, 5);
				break;

			case "BULK":
				for (int i = 1; i <= 10; i++) {
					RandomIndex = CommonMethods.getRandomInt(1, InvoiceList.size());
					if (!(checkedCheckboxList.contains(String.valueOf(RandomIndex)))) {
						strInvoiceNumber = InvoiceList.get((RandomIndex - 1)).getText();
						Reporter.log("<--- Invoice number ------> " + strInvoiceNumber + " selected to download ---> ");
						selectedInvoiceNumList.add(strInvoiceNumber);
						String strCheckboxXpath = strInvoiceArrayList + "[" + RandomIndex + "]" + PropertyLoader
								.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.Checkbox");
						CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
								By.xpath(strCheckboxXpath));
						CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), "Invoice Checkbox");
						checkedCheckboxList.add(String.valueOf(RandomIndex));
						checkboxCheckedCount++;
					}
					if (checkboxCheckedCount >= 2)
						break;
				}

				CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
						.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.HeaderDownload")));
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.Invoices.HeaderDownload")),
						"HeaderDownload");
				// Thread.sleep(5000);
				// CommonMethods.verifyDownloadedFileAtLocation(selectedInvoiceNumList,
				// "." + "pdf");
				CommonMethods.verifyDownloadedFileAtLocation_New(selectedInvoiceNumList, ".pdf", 120, 5);
			}

		} catch (Throwable e) {

			Assert.fail(e.getMessage());
			e.printStackTrace();
		}
	}

	public static void verifyInvoicesPrint(int iTestCaseRow) {
		int RandomIndex = 0;
		int checkboxCheckedCount = 0;
		String strInvoiceNumber = "";
		String strCheckboxXpath = "";
		ArrayList<String> checkedCheckboxList = new ArrayList<String>();
		ArrayList<String> selectedInvoiceNumList = new ArrayList<String>();
		ArrayList<Boolean> invoicePrintPreviewPgFoundFalgList = new ArrayList<Boolean>();
		try {

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_USA);
			String actionFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_SearchKey);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_PROD_CANADA);

			}
			String parentWindow = getInstance().getDriver().getWindowHandle();
			String strInvoiceArrayList = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList");

			LoginGecWebAction.completeSignIn(userName, password);

			NavigateToAccountAdminPages("INVOICES");
			Reporter.log(" ");
			// Thread.sleep(5000);
			CommonMethods.waitTillElementIsVisibleByFluentWait(getInstance().getDriver(),
					PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList"), 60,
					5);

			boolean isInvoicesTablePresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList"),
					400);
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList")));
			Assert.assertTrue(isInvoicesTablePresent, "Invoices table present.");
			List<WebElement> InvoiceList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strInvoiceArrayList));
			int invoicesCount = InvoiceList.size();
			switch (actionFlag) {
			case "SINGLE":

				if (invoicesCount != 1) {
					RandomIndex = CommonMethods.getRandomInt(1, InvoiceList.size());
					strInvoiceNumber = InvoiceList.get((RandomIndex - 1)).getText();
					strCheckboxXpath = strInvoiceArrayList + "[" + RandomIndex + "]" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.Invoices.Checkbox");
				} else {
					strInvoiceNumber = InvoiceList.get(RandomIndex).getText();
					strCheckboxXpath = strInvoiceArrayList + "[" + (RandomIndex + 1) + "]" + PropertyLoader
							.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.Checkbox");
				}

				selectedInvoiceNumList.add(strInvoiceNumber);
				Reporter.log("<--- Invoice number --> " + strInvoiceNumber + " selected to print ---> ");
				CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
						By.xpath(strCheckboxXpath));
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), "Invoice Checkbox");

				break;

			case "BULK":
				for (int i = 1; i <= 10; i++) {
					RandomIndex = CommonMethods.getRandomInt(1, InvoiceList.size());
					if (!(checkedCheckboxList.contains(String.valueOf(RandomIndex)))) {
						strInvoiceNumber = InvoiceList.get((RandomIndex - 1)).getText();
						Reporter.log("<--- Invoice number ------> " + strInvoiceNumber + " selected to print ---> ");
						selectedInvoiceNumList.add(strInvoiceNumber);
						strCheckboxXpath = strInvoiceArrayList + "[" + RandomIndex + "]" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.Invoices.Checkbox");
						CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
								By.xpath(strCheckboxXpath));
						CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), "Invoice Checkbox");
						checkedCheckboxList.add(String.valueOf(RandomIndex));
						checkboxCheckedCount++;
					}
					if (checkboxCheckedCount >= 2)
						break;
				}

			}

			CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.HeaderPrint")));
			CommonMethods
					.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("AccountsHomePage.ManageAccount.Invoices.HeaderPrint")),
							"HeaderPrint");

			Reporter.log(" ");
			Reporter.log("Verify print preview page displayed or not....");
			Thread.sleep(5000);

			Set<String> windowList = getInstance().getDriver().getWindowHandles();

			for (String string : windowList) {
				if (!(string.equalsIgnoreCase(parentWindow))) {
					getInstance().getDriver().switchTo().window(string);
					break;
				}
			}
			Thread.sleep(5000);
			String pageURL = getInstance().getDriver().getCurrentUrl();
			int invoiceNumCount = selectedInvoiceNumList.size();
			for (int i = 0; i <= invoiceNumCount - 1; i++) {
				String strInvoiceNo = selectedInvoiceNumList.get(i);
				boolean isPrintPreviewPagePresent = pageURL.contains(strInvoiceNo);
				invoicePrintPreviewPgFoundFalgList.add(isPrintPreviewPagePresent);
				System.out.println("isPrintPreviewPagePresent ----> " + isPrintPreviewPagePresent);

			}
			boolean isPageNotPresent = invoicePrintPreviewPgFoundFalgList.contains(false);
			isPageNotPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
					.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.Print.DataNotFoundPage"), 2);

			Reporter.log("Is invoice print preview page present ----> " + !isPageNotPresent);
			Assert.assertFalse(isPageNotPresent, "'Invoice print preview' page not present");

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			Assert.fail(e.getMessage());
			e.printStackTrace();
		}
	}

	public static void verifyPayInvoiceOrViewInvoiceHistoryCTA(int iTestCaseRow) {
		int RandomIndex = 0;
		int checkboxCheckedCount = 0;
		String strInvoiceNumber = "";
		String strCheckboxXpath = "";
		ArrayList<String> checkedCheckboxList = new ArrayList<String>();
		// ArrayList<String> selectedInvoiceNumList = new ArrayList<String>();

		try {

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantAccountManagement_N24.Col_Password_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantAccountManagement_N24.Col_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantAccountManagement_N24.Col_Password_PROD_CANADA);

			}
			String parentWindow = getInstance().getDriver().getWindowHandle();
			String strInvoiceArrayList = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList");

			LoginGecWebAction.completeSignIn(userName, password);

			NavigateToAccountAdminPages("INVOICES");
			Reporter.log(" ");
			Thread.sleep(3000);
			CommonMethods.waitTillElementIsVisibleByFluentWait(getInstance().getDriver(),
					PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList"), 60,
					5);
			boolean isInvoicesTablePresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.InvoiceList"),
					100);

			Assert.assertTrue(isInvoicesTablePresent, "Invoices table present.");
			List<WebElement> InvoiceList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strInvoiceArrayList));
			int invoicesCount = InvoiceList.size();
			if (invoicesCount == 1) {

				strInvoiceNumber = InvoiceList.get(RandomIndex).getText();
				strCheckboxXpath = strInvoiceArrayList + "[" + (RandomIndex + 1) + "]"
						+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageAccount.Invoices.Checkbox");

				// selectedInvoiceNumList.add(strInvoiceNumber);
				Reporter.log("<--- Invoice number --> " + strInvoiceNumber + " selected ---> ");
				CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
						By.xpath(strCheckboxXpath));
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), "Invoice Checkbox");

			} else {
				for (int i = 1; i <= 10; i++) {

					RandomIndex = CommonMethods.getRandomInt(1, InvoiceList.size());
					if (!(checkedCheckboxList.contains(String.valueOf(RandomIndex)))) {
						strInvoiceNumber = InvoiceList.get((RandomIndex - 1)).getText();
						Reporter.log("<--- Invoice number ------> " + strInvoiceNumber + " selected ---> ");
						// selectedInvoiceNumList.add(strInvoiceNumber);
						strCheckboxXpath = strInvoiceArrayList + "[" + RandomIndex + "]" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.Invoices.Checkbox");
						CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
								By.xpath(strCheckboxXpath));
						CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCheckboxXpath), "Invoice Checkbox");
						checkedCheckboxList.add(String.valueOf(RandomIndex));
						checkboxCheckedCount++;
					}
					if (checkboxCheckedCount >= 2)
						break;
				}
			}

			AccountManagementPage.click_PayInvoiceOrViewInvoiceHistory();

			Reporter.log(" ");
			Reporter.log("Verify invoice history page displayed or not....");
			Thread.sleep(5000);

			Set<String> windowList = getInstance().getDriver().getWindowHandles();

			for (String string : windowList) {
				if (!(string.equalsIgnoreCase(parentWindow))) {
					getInstance().getDriver().switchTo().window(string);
					break;
				}
			}
			Thread.sleep(5000);

			boolean isPayInvoiceOrInvoicesHistoryPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.Invoices.PayInvoiceViewInvoiceHistory.InvoiceHistoryPageContent"),
					20);
			Assert.assertTrue(isPayInvoiceOrInvoicesHistoryPagePresent,
					"'Invoices -> click pay now/view invoice history --> 'Invoice history page' displayed");
			String pageContent = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.Invoices.PayInvoiceViewInvoiceHistory.InvoiceHistoryPageContent")),
					"").getText();
			Reporter.log("Pay invoice or invoices history page message --> " + pageContent);

		} catch (

		Throwable e) {
			// TODO Auto-generated catch block
			Assert.fail(e.getMessage());
			e.printStackTrace();
		}
	}

}

package com.systemax.selenium.action;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantUserRoleOrderMgmt;
import com.systemax.selenium.constants.ConstantUserRoleVerification;
import com.systemax.selenium.constants.ConstantUserRoleVerification_N24;
import com.systemax.selenium.page.AccountManagementPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.OrderHistorySearchPage;
import com.systemax.selenium.page.TempEmailPage;
import com.systemax.selenium.page.UserRoleVetificationPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.WebDrFactory;

public class UserRoleVetificationAction extends BaseClass {
	public  double PageResults;
	// ** The logger. */
	private static final Logger log = LogManager.getLogger(UserRoleVetificationAction.class.getName());
	static WebElement retElement = null;

	public  static void UserRoleVetificationMain(String sTestCaseName) throws Throwable {

		/** The s test case name. */
		// String sTestCaseName = "";

		/** The i test case row. */
		int iTestCaseRow;

		/** The Browser index. */

		/** The File main excel. */
		// String TestData2;

		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);
		ExcelUtils.setExcelFile(FileName, "UserRolesVerification");

		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantUserRoleVerification.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		while (iTestCaseRow >= 1) {

			boolean flagIsIncluded = false;

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_TestCaseName);
			String isTCIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification.Col_IsTCIncluded);

			String IsCreateMultipleRole = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification.Col_IsCreateMultipleRole);

			String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
			} else {
				userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);
			}

			String firstName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_FirstName);
			String lastName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_LastName);
			String phone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_PhoneNumber);
			String email = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Email);

			String userRolePassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification.Col_UserRolePassword);

			String strUserRole = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_UserRole);

			String administrator = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification.Col_Administrator);

			String spendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification.Col_SpendingLimits);

			if (!isTCIncluded.equalsIgnoreCase("FALSE"))
				flagIsIncluded = true;

			if (flagIsIncluded && sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {

				System.out.println("The strTestCaseType is " + strTestCase);

				UserRoleVetification(iTestCaseRow, IsCreateMultipleRole, userName, password, firstName, lastName, phone,
						email, strUserRole, userRolePassword, administrator, spendingLimits);

				Reporter.log("The UserRole=> " + strUserRole + " And Spending Limit add successfully..");
				Reporter.log(" ");

			}
			iTestCaseRow--;

		}

	}

	public  static void UserRoleVetificationMain_N24(String sTestCaseName) throws Throwable {

		/** The s test case name. */
		// String sTestCaseName = "";

		/** The i test case row. */
		int iTestCaseRow;

		/** The Browser index. */

		/** The File main excel. */
		// String TestData2;

		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);
		ExcelUtils.setExcelFile(FileName, "UserRolesVerification_N24");

		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantUserRoleVerification_N24.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		while (iTestCaseRow >= 1) {

			boolean flagIsIncluded = false;
			String isTCIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_IsTCIncluded);

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_TestCaseName);

			String IsCreateMultipleRole = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_IsCreateMultipleRole);
			String IsExistingUserAssignAsAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_IsExistingUserAssignAsAdmin);

			String strEmailId = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_PROD_USA);
			String strUserRole = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_PROD_USA);
			String strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_Password_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_Password_UAT_USA);
				strUserRole = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_UAT_USA);
				strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_Password_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);
				strUserRole = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_UAT_CANADA);
				strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_Password_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_Password_QA_USA);
				strUserRole = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_QA_USA);
				strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_Password_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);
				strUserRole = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_QA_CANADA);
				strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_Password_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);
				strUserRole = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_PROD_CANADA);
				strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_Password_PROD_CANADA);
			}
			String firstName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_FirstName);
			String lastName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_LastName);
			String phone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_PhoneNumber);
			String strEmailDomain = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_EmailDomainName);
			// String administrator = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantUserRoleVerification.Col_Administrator);

			String spendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_SpendingLimits);

			System.out.println("The strTestCaseType is " + strTestCase);

			if (!isTCIncluded.equalsIgnoreCase("FALSE"))
				flagIsIncluded = true;

			if (flagIsIncluded && sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {

				System.out.println("The strTestCaseType is " + strTestCase);

				UserRoleVetification_New(iTestCaseRow, IsCreateMultipleRole, IsExistingUserAssignAsAdmin, strEmailId,
						strPassword, firstName, lastName, phone, strEmailId, strUserRole, strUserRolePassword,
						spendingLimits, strEmailDomain);
				Reporter.log("The UserRole=> " + strUserRole + " And Spending Limit add successfully..");
				Reporter.log(" ");

			}
			iTestCaseRow--;

		}

	}

	public static  String UserRoleCreate(int iTestCaseRow) throws Throwable {

		// /** The s test case name. */
		// // String sTestCaseName = "";
		//
		// /** The i test case row. */
		// int iTestCaseRow;
		//
		// /** The Browser index. */
		//
		// /** The File main excel. */
		// // String TestData2;
		//
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "UserRolesVerification");
		//
		// iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName,
		// ConstantUserRoleVerification.Col_TestCaseName);
		// System.out.println("testcase row is=" + iTestCaseRow);
		//
		// while (iTestCaseRow >= 1) {

		// boolean flagIsIncluded = false;

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_TestCaseName);
		// String isTCIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantUserRoleVerification.Col_IsTCIncluded);

		String IsCreateMultipleRole = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification.Col_IsCreateMultipleRole);

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);
		}

		String firstName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_FirstName);
		String lastName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_LastName);
		String phone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_PhoneNumber);
		String email = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Email);

		String userRolePassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification.Col_UserRolePassword);

		String strUserRole = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_UserRole);

		String administrator = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Administrator);

		String spendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification.Col_SpendingLimits);

		// if (!isTCIncluded.equalsIgnoreCase("FALSE"))
		// flagIsIncluded = true;

		System.out.println("The strTestCaseType is " + strTestCase);

		String roleEmailId = UserRoleVetification(iTestCaseRow, IsCreateMultipleRole, userName, password, firstName,
				lastName, phone, email, strUserRole, userRolePassword, administrator, spendingLimits);

		return roleEmailId;
	}

	public static  String UserRoleCreate_N24(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_TestCaseName);

		String IsCreateMultipleRole = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_IsCreateMultipleRole);
		String IsExistingUserAssignAsAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_IsExistingUserAssignAsAdmin);

		String strEmailId = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_Password_PROD_USA);
		String strUserRole = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserRole_PROD_USA);
		String strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserRole_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_USA);
			strUserRole = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserRole_UAT_USA);
			strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);
			strUserRole = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_UAT_CANADA);
			strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_USA);
			strUserRole = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserRole_QA_USA);
			strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);
			strUserRole = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserRole_QA_CANADA);
			strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);
			strUserRole = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_PROD_CANADA);
			strUserRolePassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_Password_PROD_CANADA);
		}
		String firstName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_FirstName);
		String lastName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_LastName);
		String phone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_PhoneNumber);
		String strEmailDomain = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_EmailDomainName);
		// String administrator = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantUserRoleVerification.Col_Administrator);

		String spendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_SpendingLimits);

		System.out.println("The strTestCaseType is " + strTestCase);

		String roleEmailId = UserRoleVetification_New(iTestCaseRow, IsCreateMultipleRole, IsExistingUserAssignAsAdmin,
				strEmailId, strPassword, firstName, lastName, phone, strEmailId, strUserRole, strUserRolePassword,
				spendingLimits, strEmailDomain);

		return roleEmailId;
	}

	public static  String UserRoleVetification(int iTestCaseRow, String strMultipleRoleFlag, String userName,
			String password, String firstName, String lastName, String phone, String email, String strUserRole,
			String userRolePassword, String administrator, String spendingLimits) throws Throwable {

		// String ItemKeyList = CommonMethods.getInputDataString();
		String userFullName = "";
		String updatedLastName = "";
		boolean isCreatedUserPresentOnPage = false;
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		if (LoginGecWebAction.isuserLoggedIn()) {
			System.out.println("User LoggedIn");
		} else {
			System.out.println("User is not LoggedIn");

		}

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");

		UserRoleVetificationPage.click_AddNewUserLink();

		UserRoleVetificationPage.enter_FirstName(firstName);
		updatedLastName = CommonMethods.getPlaneRandomString(3) + lastName;
		UserRoleVetificationPage.enter_LastName(updatedLastName);
		userFullName = CommonMethods.getStringTrimmingSpaces(firstName + updatedLastName);
		UserRoleVetificationPage.enter_PhoneNumber(phone);

		UserRoleVetificationPage.enter_Extension(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ExtensionNumber"));

		email = lastName.trim() + CommonMethods.getPlaneRandomString(2) + CommonMethods.getCurrentDateTimeMMDDHHMMSS()
				+ PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EmailIdDomain");

		UserRoleVetificationPage.enter_EmailId(email.replaceAll(
				PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EmailIdRemoveSpaceCondition"),
				""));

		UserRoleVetificationPage.Select_AssignRole(strUserRole);

		UserRoleVetificationPage.Select_AssignSubRoleDynamic();

		UserRoleVetificationPage.enter_SpendingLimit(spendingLimits);

		UserRoleVetificationPage.click_AddUserButton();

		Thread.sleep(7000);

		String cretedUserGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String cretedUserNameXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.UserName");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 30);
		List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(cretedUserGridXpath));

		for (int i = 1; i <= cretedUserGridList.size(); i++) {
			String createdUserName = CommonMethods.getStringTrimmingSpaces(CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(cretedUserGridXpath + "[" + i + "]" + cretedUserNameXpath), "CratedUserName").getText());
			if (createdUserName.trim().equalsIgnoreCase(userFullName.trim())) {

				Reporter.log("User successfully created with name-> " + createdUserName);
				isCreatedUserPresentOnPage = true;
				break;
			}

		}

		Assert.assertTrue(isCreatedUserPresentOnPage, "Created user role present on page");
		// WebElement searchedUser;

		System.out.println("strMultipleRoleFlag=>" + strMultipleRoleFlag);

		if (Boolean.valueOf(strMultipleRoleFlag)) {

			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			LoginGecWebPage.click_SignoutButton();
		}
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		// searchedUser = searchUserRoleInGrid_New("searchItem", lastName);
		// Assert.assertTrue((searchedUser != null), "User Role Data Found");
		return email;

		// switch (strActionFlag) {
		// case "DELETESINGLE":
		//
		// // InteractShoppingListRecords("DELETESINGLE",
		// // strSingleShoopingListName, "");
		// break;
		// case "EDITSINGLE":
		//
		// String strUpdatedShopingListName = "Updated" +
		// CommonMethods.getCurrentDateTime();
		//
		// // strSingleShoopingListName =
		// // AccountManagementPage.getRandomShoopingListName(strList, StrPre,
		// // strPost);
		//
		// // InteractShoppingListRecords("EDITSINGLE",
		// // strSingleShoopingListName, strUpdatedShopingListName);
		//
		// break;
		// case "ALLDELETE":
		// // InteractShoppingListRecords("DELETEALL", "ALL", "");
		// break;
		//
		// case "SINGLEDELETE":
		// // InteractShoppingListRecords("DELETEALL", "ALL", "");
		// break;
		//
		// }
	}

	public static  String UserRoleVetification_New(int iTestCaseRow, String strMultipleRoleFlag,
			String IsExistingUserAssignAsAdminFlag, String userName, String password, String firstName, String lastName,
			String phone, String strEmailId, String strUserRole, String userRolePassword, String spendingLimits,
			String strEmailDomain) throws Throwable {

		// String ItemKeyList = CommonMethods.getInputDataString();
		String userFullName = "";
		String updatedLastName = "";
		String strAccountHolderName = "";
		boolean isCreatedUserPresentOnPage = false;
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		if (LoginGecWebAction.isuserLoggedIn()) {
			System.out.println("User LoggedIn");
		} else {
			System.out.println("User is not LoggedIn");

		}
		if (Boolean.parseBoolean(IsExistingUserAssignAsAdminFlag)) {
			LoginGecWebAction.click_Login_MyAccount_CommonLink();

			strAccountHolderName = AccountManagementPage.get_AccountHolderName().getText();
			strAccountHolderName = strAccountHolderName.replace("Hi", "").replace("!", "").trim();

			System.out.println("strAccountHolderName--> " + strAccountHolderName);
		}
	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");

		UserRoleVetificationPage.click_AddNewUserLink();

		UserRoleVetificationPage.enter_FirstName(firstName);
		updatedLastName = CommonMethods.getPlaneRandomString(3) + lastName;
		UserRoleVetificationPage.enter_LastName(updatedLastName);
		userFullName = CommonMethods.getStringTrimmingSpaces(firstName + updatedLastName);
		UserRoleVetificationPage.enter_PhoneNumber(phone);

		UserRoleVetificationPage.enter_Extension(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ExtensionNumber"));

		// email = lastName.trim() + CommonMethods.getPlaneRandomString(2) +
		// CommonMethods.getCurrentDateTimeMMDDHHMMSS()
		// + PropertyLoader.getInstance()
		// .getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EmailIdDomain");

		strEmailId = lastName.trim() + CommonMethods.getPlaneRandomString(2)
				+ CommonMethods.getCurrentDateTimeMMDDHHMMSS() + strEmailDomain;
		strEmailId = strEmailId.replaceAll(PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EmailIdRemoveSpaceCondition"), "");
		// UserRoleVetificationPage.enter_EmailId(email.replaceAll(
		// PropertyLoader.getInstance().getProperty(
		// "AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EmailIdRemoveSpaceCondition"),
		// ""));

		System.out.println("strEmailId --> " + strEmailId);

		UserRoleVetificationPage.enter_EmailId(strEmailId);
		UserRoleVetificationPage.Select_AssignRole(strUserRole);

		UserRoleVetificationPage.Select_AssignedBuyerOrAdmin(Boolean.parseBoolean(IsExistingUserAssignAsAdminFlag),
				strAccountHolderName);
		UserRoleVetificationPage.enter_SpendingLimit(spendingLimits);

		UserRoleVetificationPage.click_AddUserButton();

		Thread.sleep(7000);

		String cretedUserGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String cretedUserNameXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.UserName");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 30);
		List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(cretedUserGridXpath));

		for (int i = 1; i <= cretedUserGridList.size(); i++) {
			String createdUserName = CommonMethods.getStringTrimmingSpaces(CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(cretedUserGridXpath + "[" + i + "]" + cretedUserNameXpath), "CratedUserName").getText());
			if (createdUserName.trim().equalsIgnoreCase(userFullName.trim())) {

				Reporter.log("User successfully created with name-> " + createdUserName);
				isCreatedUserPresentOnPage = true;
				break;
			}

		}

		Assert.assertTrue(isCreatedUserPresentOnPage, "Created user role present on page");

		System.out.println("strMultipleRoleFlag=>" + strMultipleRoleFlag);

		if (Boolean.valueOf(strMultipleRoleFlag)) {

			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			LoginGecWebPage.click_SignoutButton();
		}
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		// searchedUser = searchUserRoleInGrid_New("searchItem", lastName);
		// Assert.assertTrue((searchedUser != null), "User Role Data Found");
		return strEmailId;

		// switch (strActionFlag) {
		// case "DELETESINGLE":
		//
		// // InteractShoppingListRecords("DELETESINGLE",
		// // strSingleShoopingListName, "");
		// break;
		// case "EDITSINGLE":
		//
		// String strUpdatedShopingListName = "Updated" +
		// CommonMethods.getCurrentDateTime();
		//
		// // strSingleShoopingListName =
		// // AccountManagementPage.getRandomShoopingListName(strList, StrPre,
		// // strPost);
		//
		// // InteractShoppingListRecords("EDITSINGLE",
		// // strSingleShoopingListName, strUpdatedShopingListName);
		//
		// break;
		// case "ALLDELETE":
		// // InteractShoppingListRecords("DELETEALL", "ALL", "");
		// break;
		//
		// case "SINGLEDELETE":
		// // InteractShoppingListRecords("DELETEALL", "ALL", "");
		// break;
		//
		// }
	}

	public  static void UserRoleDelete(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		String cretedUserGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		if (LoginGecWebAction.isuserLoggedIn()) {
			System.out.println("User LoggedIn");
		} else {
			System.out.println("User is not LoggedIn");

		}

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");
		try {
			String totalPaginationCount = UserRoleVetificationPage.get_PaginationItemsTotalCount().getText();

			totalPaginationCount = totalPaginationCount.substring(
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPreText"))
							+ 2,
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPostText"))
							- 1)
					.trim();

			System.out.println("totalPaginationCount=> " + totalPaginationCount);

			boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
					2);
			while (isShowMoreButtonPresent && loopCount < 15) {

				UserRoleVetificationPage.click_ShowMoreButton();

				isShowMoreButtonPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
								2);
				loopCount++;
			}

			Thread.sleep(1000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);
			List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(cretedUserGridXpath));

			Assert.assertTrue(Integer.valueOf(totalPaginationCount) == cretedUserGridList.size(),
					"'Pagination tile' total grid count and grid count present on page match");
		} catch (Exception e) {
			System.out.println("Show more button not present");
		}
		List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(cretedUserGridXpath));

		if (cretedUserGridList.size() < 10) {
			Assert.assertTrue(false, "Sufficient roles present to perform delete opration.");
		}
		for (int i = cretedUserGridList.size(); i > 10; i--) {

			String createdUserName = CommonMethods
					.getStringTrimmingSpaces(UserRoleVetificationPage.get_CreatedUserName(i).getText());
			UserRoleVetificationPage.click_DeleteIcon(createdUserName, i);
			Reporter.log("User successfully deleted with name-> " + createdUserName);

		}

		cretedUserGridList.clear();

		Thread.sleep(1000);
		cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(cretedUserGridXpath));

	}

	public  static void UserRoleDelete_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		String cretedUserGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);

		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		if (LoginGecWebAction.isuserLoggedIn()) {
			System.out.println("User LoggedIn");
		} else {
			System.out.println("User is not LoggedIn");

		}

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");
		try {
			String totalPaginationCount = UserRoleVetificationPage.get_PaginationItemsTotalCount().getText();

			totalPaginationCount = totalPaginationCount.substring(
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPreText"))
							+ 2,
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPostText"))
							- 1)
					.trim();

			System.out.println("totalPaginationCount=> " + totalPaginationCount);

			boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
					2);
			while (isShowMoreButtonPresent && loopCount < 15) {
				UserRoleVetificationPage.click_ShowMoreButton();

				isShowMoreButtonPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
								2);
				loopCount++;
			}

			Thread.sleep(1000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);
			List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(cretedUserGridXpath));

			Assert.assertTrue(Integer.valueOf(totalPaginationCount) == cretedUserGridList.size(),
					"'Pagination tile' total grid count and grid count present on page match");
		} catch (Exception e) {
			System.out.println("Show more button not present");
		}
		List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(cretedUserGridXpath));

		if (cretedUserGridList.size() < 10) {
			Assert.assertTrue(false, "Sufficient roles present to perform delete opration.");
		}
		for (int i = cretedUserGridList.size(); i > 10; i--) {

			String createdUserName = CommonMethods
					.getStringTrimmingSpaces(UserRoleVetificationPage.get_CreatedUserName(i).getText());
			UserRoleVetificationPage.click_DeleteIcon(createdUserName, i);
			Reporter.log("User successfully deleted with name-> " + createdUserName);

		}

		cretedUserGridList.clear();

		Thread.sleep(1000);
		cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(cretedUserGridXpath));

	}

	public  static void UserRoleEdit(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int randomNumber = 1;

		String cretedUserGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
		String strUserRole = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_UserRole);
		String spendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification.Col_SpendingLimits);
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		if (LoginGecWebAction.isuserLoggedIn()) {
			System.out.println("User LoggedIn");
		} else {
			System.out.println("User is not LoggedIn");

		}

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");
		try {

			String totalPaginationCount = UserRoleVetificationPage.get_PaginationItemsTotalCount().getText();

			totalPaginationCount = totalPaginationCount.substring(
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPreText"))
							+ 2,
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPostText"))
							- 1)
					.trim();

			System.out.println("totalPaginationCount=> " + totalPaginationCount);

			boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
					2);
			while (isShowMoreButtonPresent && loopCount < 10) {

				UserRoleVetificationPage.click_ShowMoreButton();

				isShowMoreButtonPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
								2);
				loopCount++;
			}

			Thread.sleep(1000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);
			List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(cretedUserGridXpath));

			System.out.println("cretedUserGridSize--> " + cretedUserGridList.size());
			// Assert.assertTrue(Integer.valueOf(totalPaginationCount) ==
			// cretedUserGridList.size(),
			// "'Pagination tile total grid' count and grid present on page
			// match");

		} catch (Exception e) {
			System.out.println("Show more button not present");
		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 30);
		List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(cretedUserGridXpath));

		randomNumber = CommonMethods.getRandomInt(1, (cretedUserGridList.size() - 1));
		String createdUserName = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_CreatedUserName(randomNumber).getText());

		UserRoleVetificationPage.click_EditIcon(createdUserName, randomNumber);

		UserRoleVetificationPage.Select_AssignRole(strUserRole);

		UserRoleVetificationPage.Select_AssignSubRoleDynamic();

		UserRoleVetificationPage.enter_SpendingLimit(spendingLimits);

		String contactName = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_contactName().getText());
		String assignRoleName = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_assignRoleName().getText());
		String assignBuyerorAdminName = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_assignBuyerorAdminName().getText());
		String speendingLimit = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_speendingLimit("value"));

		UserRoleVetificationPage.click_AddUserButton();

		Thread.sleep(7000);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);
		cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(cretedUserGridXpath));
		int createdUserCount = cretedUserGridList.size();
		for (int i = 1; i <= createdUserCount; i++) {

			String UserName = CommonMethods
					.getStringTrimmingSpaces(UserRoleVetificationPage.get_CreatedUserName(i).getText());

			if (UserName.equalsIgnoreCase(createdUserName)) {
				String assignAdminorBuyerPresentAtGrid = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.AssignBuyerOrAdminNameText")
								+ "[" + i + "]"),
						"").getText();

				assignAdminorBuyerPresentAtGrid = CommonMethods
						.getStringTrimmingSpaces(assignAdminorBuyerPresentAtGrid);

				String assignRolePresentAtGrid = CommonMethods.getStringTrimmingSpaces(CommonMethods.getElement(
						getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.AssignRoleTextList")
								+ "[" + i + "]"),
						"").getText());

				double speendingLimitAmountAtGrid = CommonMethods.getNumericDollerAmount(CommonMethods.getElement(
						getInstance().getDriver(),
						By.xpath(cretedUserGridXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.SpeendingLimit")),
						"").getText());

				System.out.println("Name--> " + contactName.contains(createdUserName));
				System.out.println("Role--> " + assignRoleName.equalsIgnoreCase(assignRolePresentAtGrid));
				System.out.println("assignBuyerorAdminName-->" + assignBuyerorAdminName);
				System.out.println("assignAdminorBuyerPresentAtGrid--> " + assignAdminorBuyerPresentAtGrid);
				System.out.println("assignAdminName--> "
						+ assignBuyerorAdminName.equalsIgnoreCase(assignAdminorBuyerPresentAtGrid));
				System.out.println(
						"SpeendingLimit--> " + String.valueOf(speendingLimitAmountAtGrid).contains(speendingLimit));

				if (contactName.contains(createdUserName) && assignRoleName.equalsIgnoreCase(assignRolePresentAtGrid)
						&& assignBuyerorAdminName.equalsIgnoreCase(assignAdminorBuyerPresentAtGrid)
						&& String.valueOf(speendingLimitAmountAtGrid).contains(speendingLimit)) {
					Reporter.log("User successfully edited having name-> " + createdUserName);
					break;
				} else {
					Assert.assertTrue(false, "User successfully edited having name-> " + createdUserName);
				}

			}
		}

	}

	public  static void UserRoleEdit_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int randomNumber = 1;

		String cretedUserGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_Password_PROD_USA);
		String strUserRole = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserRole_PROD_USA);
		String strSpendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_SpendingLimits);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_USA);
			strUserRole = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);
			strUserRole = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_USA);
			strUserRole = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserRole_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);
			strUserRole = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);
			strUserRole = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserRole_PROD_CANADA);
		}
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		if (LoginGecWebAction.isuserLoggedIn()) {
			System.out.println("User LoggedIn");
		} else {
			System.out.println("User is not LoggedIn");

		}

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");
		try {

			String totalPaginationCount = UserRoleVetificationPage.get_PaginationItemsTotalCount().getText();

			totalPaginationCount = totalPaginationCount.substring(
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPreText"))
							+ 2,
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPostText"))
							- 1)
					.trim();

			System.out.println("totalPaginationCount=> " + totalPaginationCount);

			boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
					2);
			while (isShowMoreButtonPresent && loopCount < 10) {

				UserRoleVetificationPage.click_ShowMoreButton();

				isShowMoreButtonPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
								2);
				loopCount++;
			}

			Thread.sleep(1000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);
			List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(cretedUserGridXpath));

			System.out.println("cretedUserGridSize--> " + cretedUserGridList.size());
			// Assert.assertTrue(Integer.valueOf(totalPaginationCount) ==
			// cretedUserGridList.size(),
			// "'Pagination tile total grid' count and grid present on page
			// match");

		} catch (Exception e) {
			System.out.println("Show more button not present");
		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 30);
		List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(cretedUserGridXpath));

		randomNumber = CommonMethods.getRandomInt(1, (cretedUserGridList.size() - 1));
		String createdUserName = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_CreatedUserName(randomNumber).getText());

		UserRoleVetificationPage.click_EditIcon(createdUserName, randomNumber);

		UserRoleVetificationPage.Select_AssignRole(strUserRole);

		UserRoleVetificationPage.Select_AssignSubRoleDynamic();

		UserRoleVetificationPage.enter_SpendingLimit(strSpendingLimits);

		String contactName = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_contactName().getText());
		String assignRoleName = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_assignRoleName().getText());
		String assignBuyerorAdminName = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_assignBuyerorAdminName().getText());
		String speendingLimit = CommonMethods
				.getStringTrimmingSpaces(UserRoleVetificationPage.get_speendingLimit("value"));

		UserRoleVetificationPage.click_AddUserButton();

		Thread.sleep(7000);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);
		cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(cretedUserGridXpath));
		int createdUserCount = cretedUserGridList.size();
		for (int i = 1; i <= createdUserCount; i++) {

			String UserName = CommonMethods
					.getStringTrimmingSpaces(UserRoleVetificationPage.get_CreatedUserName(i).getText());

			if (UserName.equalsIgnoreCase(createdUserName)) {
				String assignAdminorBuyerPresentAtGrid = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.AssignBuyerOrAdminNameText")
								+ "[" + i + "]"),
						"").getText();

				assignAdminorBuyerPresentAtGrid = CommonMethods
						.getStringTrimmingSpaces(assignAdminorBuyerPresentAtGrid);

				String assignRolePresentAtGrid = CommonMethods.getStringTrimmingSpaces(CommonMethods.getElement(
						getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.AssignRoleTextList")
								+ "[" + i + "]"),
						"").getText());

				double speendingLimitAmountAtGrid = CommonMethods.getNumericDollerAmount(CommonMethods.getElement(
						getInstance().getDriver(),
						By.xpath(cretedUserGridXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.SpeendingLimit")),
						"").getText());

				System.out.println("Name--> " + contactName.contains(createdUserName));
				System.out.println("Role--> " + assignRoleName.equalsIgnoreCase(assignRolePresentAtGrid));
				System.out.println("assignBuyerorAdminName-->" + assignBuyerorAdminName);
				System.out.println("assignAdminorBuyerPresentAtGrid--> " + assignAdminorBuyerPresentAtGrid);
				System.out.println("assignAdminName--> "
						+ assignBuyerorAdminName.equalsIgnoreCase(assignAdminorBuyerPresentAtGrid));
				System.out.println(
						"SpeendingLimit--> " + String.valueOf(speendingLimitAmountAtGrid).contains(speendingLimit));

				if (contactName.contains(createdUserName) && assignRoleName.equalsIgnoreCase(assignRolePresentAtGrid)
						&& assignBuyerorAdminName.equalsIgnoreCase(assignAdminorBuyerPresentAtGrid)
						&& String.valueOf(speendingLimitAmountAtGrid).contains(speendingLimit)) {
					Reporter.log("User successfully edited having name-> " + createdUserName);
					break;
				} else {
					Assert.assertTrue(false, "User successfully edited having name-> " + createdUserName);
				}

			}
		}

	}

	public  static void UserRoleDisable(int iTestCaseRow) throws Throwable {

		int loopCount = 1;
		int count = 1;
		boolean isEnabledToggleButtonPresent = false;
		int randomNumber = 0;
		String cretedUserGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		if (LoginGecWebAction.isuserLoggedIn()) {
			System.out.println("User LoggedIn");
		} else {

			System.out.println("User is not LoggedIn");

		}

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");
		try {

			String totalPaginationCount = UserRoleVetificationPage.get_PaginationItemsTotalCount().getText();

			totalPaginationCount = totalPaginationCount.substring(
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPreText"))
							+ 2,
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPostText"))
							- 1)
					.trim();

			System.out.println("totalPaginationCount=> " + totalPaginationCount);

			boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
					2);
			while (isShowMoreButtonPresent && loopCount < 5) {

				UserRoleVetificationPage.click_ShowMoreButton();

				isShowMoreButtonPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
								2);
				loopCount++;
			}

			Thread.sleep(2000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);
			List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(cretedUserGridXpath));

			Assert.assertTrue(Integer.valueOf(totalPaginationCount) == cretedUserGridList.size(),
					"'Pagination tile total grid' count and grid present on page match");

		} catch (Exception e) {
			System.out.println("Show more button not present");
		}
		List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(cretedUserGridXpath));
		do {
			randomNumber = CommonMethods.getRandomInt(1, cretedUserGridList.size());

			isEnabledToggleButtonPresent = UserRoleVetificationPage
					.get_ToggleButton(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.ToggleButtonAttribute"),
							randomNumber)
					.contains(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.ToggleButtonAttributeValue"));

			count++;
		} while (!isEnabledToggleButtonPresent && count < 10);

		if (count == 10) {
			Assert.assertTrue(false, "Most of roles are Enabled");
		}

		String createdUserName = UserRoleVetificationPage.get_CreatedUserName(randomNumber).getText();

		UserRoleVetificationPage.click_ToggleIcon(createdUserName, randomNumber);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);

		for (WebElement webElement : cretedUserGridList) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.StatusText")
							+ "[" + randomNumber + "]"));
			String userRoleStatusAtGrid = webElement.findElement(By.xpath(PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.StatusText") + "["
					+ randomNumber + "]")).getText();

			if (userRoleStatusAtGrid.equalsIgnoreCase(PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.DisabledStatusText"))) {
				Reporter.log("User successfully disabled having name-> " + createdUserName);
				break;
			} else {
				Assert.assertTrue(false, "User successfully disabled having name-> " + createdUserName);
			}

		}

	}

	public  static void UserRoleDisable_N24(int iTestCaseRow) throws Throwable {

		int loopCount = 1;
		int count = 1;
		boolean isEnabledToggleButtonPresent = false;
		int randomNumber = 0;
		String cretedUserGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);

		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		if (LoginGecWebAction.isuserLoggedIn()) {
			System.out.println("User LoggedIn");
		} else {

			System.out.println("User is not LoggedIn");

		}

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");
		try {

			String totalPaginationCount = UserRoleVetificationPage.get_PaginationItemsTotalCount().getText();

			totalPaginationCount = totalPaginationCount.substring(
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPreText"))
							+ 2,
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPostText"))
							- 1)
					.trim();

			System.out.println("totalPaginationCount=> " + totalPaginationCount);

			boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
					2);
			while (isShowMoreButtonPresent && loopCount < 5) {

				UserRoleVetificationPage.click_ShowMoreButton();

				isShowMoreButtonPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
								2);
				loopCount++;
			}

			Thread.sleep(2000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);
			List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(cretedUserGridXpath));

			Assert.assertTrue(Integer.valueOf(totalPaginationCount) == cretedUserGridList.size(),
					"'Pagination tile total grid' count and grid present on page match");

		} catch (Exception e) {
			System.out.println("Show more button not present");
		}
		List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(cretedUserGridXpath));
		do {
			randomNumber = CommonMethods.getRandomInt(1, cretedUserGridList.size());

			isEnabledToggleButtonPresent = UserRoleVetificationPage
					.get_ToggleButton(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.ToggleButtonAttribute"),
							randomNumber)
					.contains(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.ToggleButtonAttributeValue"));

			count++;
		} while (!isEnabledToggleButtonPresent && count < 10);

		if (count == 10) {
			Assert.assertTrue(false, "Most of roles are Enabled");
		}

		String createdUserName = UserRoleVetificationPage.get_CreatedUserName(randomNumber).getText();

		UserRoleVetificationPage.click_ToggleIcon(createdUserName, randomNumber);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath, 10);

		for (WebElement webElement : cretedUserGridList) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.StatusText")
							+ "[" + randomNumber + "]"));
			String userRoleStatusAtGrid = webElement.findElement(By.xpath(PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.StatusText") + "["
					+ randomNumber + "]")).getText();

			if (userRoleStatusAtGrid.equalsIgnoreCase(PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.DisabledStatusText"))) {
				Reporter.log("User successfully disabled having name-> " + createdUserName);
				break;
			} else {
				Assert.assertTrue(false, "User successfully disabled having name-> " + createdUserName);
			}

		}

	}

	@SuppressWarnings("unlikely-arg-type")
	public  static void verifySearchByAssignRole(String sTestCaseName, ArrayList<String> subTCList, SoftAssert objSA)
			throws Throwable {

		/** The i test case row. */
		int iTestCaseRow;

		String userRole = "";

		ArrayList<Boolean> assignRolePresentStatus = new ArrayList<Boolean>();

		boolean isAssignRoleNotMatch = false;

		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);
		ExcelUtils.setExcelFile(FileName, "UserRolesVerification");

		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantUserRoleVerification.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");

		while (iTestCaseRow >= 1) {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_TestCaseName);

			System.out.println("The strTestCaseType is " + strTestCase);
			if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {

				userRole = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_UserRole);

				Reporter.log("Search user assign role-> " + userRole);

				UserRoleVetificationPage.enter_SearchBox(userRole);

				UserRoleVetificationPage.click_SearchButton();

				boolean isNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchBox.NoResultFoundMsg"),
						1);

				if (isNoResultFoundMsgPresent) {

					subTCList.add("Assign role-> " + userRole + " No result found message present Status=> "
							+ isNoResultFoundMsgPresent);
					objSA.assertFalse(isNoResultFoundMsgPresent,
							"Assign role-> " + userRole + " No result found message present");
				} else {
					String cretedUserGridXpath = PropertyLoader.getInstance()

							.getProperty(
									"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

					String createdUserAssignRoleXpath = PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.AssignRoleText");

					CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath,
							10);
					List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(cretedUserGridXpath));

					for (int i = cretedUserGridList.size(); i >= 1; i--) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(cretedUserGridXpath + "[" + i + "]" + createdUserAssignRoleXpath));

						String createdUserAssignRole = CommonMethods.getElement(getInstance().getDriver(),
								By.xpath(cretedUserGridXpath + "[" + i + "]" + createdUserAssignRoleXpath),
								"CreatedUserAssignRole").getText();
						boolean isAssignRoleMatch = userRole.equalsIgnoreCase(createdUserAssignRole);
						assignRolePresentStatus.add(isAssignRoleMatch);

					}

					isAssignRoleNotMatch = assignRolePresentStatus.contains(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchResultNotMatchFlag"));

					subTCList.add("Search assign role-> " + userRole.toUpperCase() + " present on web page Status=> "
							+ !isAssignRoleNotMatch);
					objSA.assertTrue(!isAssignRoleNotMatch,
							"Search assign role-> " + userRole.toLowerCase() + " present on web page");
				}

			}

			iTestCaseRow--;
		}

	}

	@SuppressWarnings("unlikely-arg-type")
	public  static void verifySearchByAssignRole_N24(String sTestCaseName, ArrayList<String> subTCList, SoftAssert objSA)
			throws Throwable {

		/** The i test case row. */
		int iTestCaseRow;

		String userRole = "";

		ArrayList<Boolean> assignRolePresentStatus = new ArrayList<Boolean>();

		boolean isAssignRoleNotMatch = false;

		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);
		ExcelUtils.setExcelFile(FileName, "UserRolesVerification_N24");

		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantUserRoleVerification_N24.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");

		while (iTestCaseRow >= 1) {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_TestCaseName);

			System.out.println("The strTestCaseType is " + strTestCase);
			if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {

				userRole = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleVerification_N24.Col_UserRole_PROD_USA);
				if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
					userRole = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantUserRoleVerification_N24.Col_UserRole_UAT_USA);
				} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
					userRole = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantUserRoleVerification_N24.Col_UserRole_UAT_CANADA);
				} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
					userRole = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantUserRoleVerification_N24.Col_UserRole_QA_USA);
				} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
					userRole = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantUserRoleVerification_N24.Col_UserRole_QA_CANADA);
				} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
					userRole = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantUserRoleVerification_N24.Col_UserRole_PROD_CANADA);
				}
				Reporter.log("Search user assign role-> " + userRole);

				UserRoleVetificationPage.enter_SearchBox(userRole);

				UserRoleVetificationPage.click_SearchButton();

				boolean isNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchBox.NoResultFoundMsg"),
						1);

				if (isNoResultFoundMsgPresent) {

					subTCList.add("Assign role-> " + userRole + " No result found message present Status=> "
							+ isNoResultFoundMsgPresent);
					objSA.assertFalse(isNoResultFoundMsgPresent,
							"Assign role-> " + userRole + " No result found message present");
				} else {
					String cretedUserGridXpath = PropertyLoader.getInstance()

							.getProperty(
									"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

					String createdUserAssignRoleXpath = PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.AssignRoleText");

					CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath,
							10);
					List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(cretedUserGridXpath));

					for (int i = cretedUserGridList.size(); i >= 1; i--) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(cretedUserGridXpath + "[" + i + "]" + createdUserAssignRoleXpath));

						String createdUserAssignRole = CommonMethods.getElement(getInstance().getDriver(),
								By.xpath(cretedUserGridXpath + "[" + i + "]" + createdUserAssignRoleXpath),
								"CreatedUserAssignRole").getText();
						boolean isAssignRoleMatch = userRole.equalsIgnoreCase(createdUserAssignRole);
						assignRolePresentStatus.add(isAssignRoleMatch);

					}

					isAssignRoleNotMatch = assignRolePresentStatus.contains(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchResultNotMatchFlag"));

					subTCList.add("Search assign role-> " + userRole.toUpperCase() + " present on web page Status=> "
							+ !isAssignRoleNotMatch);
					objSA.assertTrue(!isAssignRoleNotMatch,
							"Search assign role-> " + userRole.toLowerCase() + " present on web page");
				}

			}

			iTestCaseRow--;
		}

	}

	@SuppressWarnings("unlikely-arg-type")
	public  static void verifySearchByUserLastName(String sTestCaseName, ArrayList<String> subTCList, SoftAssert objSA)
			throws Throwable {

		/** The i test case row. */
		int iTestCaseRow;

		String userLastName = "";

		ArrayList<Boolean> userLastNamePresentStatus = new ArrayList<Boolean>();

		boolean isUserLastNameNotMatch = false;

		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);
		ExcelUtils.setExcelFile(FileName, "UserRolesVerification");

		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantUserRoleVerification.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");

		while (iTestCaseRow >= 1) {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_TestCaseName);

			System.out.println("The strTestCaseType is " + strTestCase);
			if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {

				userLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_LastName);

				Reporter.log("Search user last name-> " + userLastName);

				UserRoleVetificationPage.enter_SearchBox(userLastName);

				UserRoleVetificationPage.click_SearchButton();

				boolean isNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchBox.NoResultFoundMsg"),
						2);

				if (isNoResultFoundMsgPresent) {

					subTCList.add("Search user last name-> " + userLastName
							+ " No result found message present Status=> " + isNoResultFoundMsgPresent);
					objSA.assertFalse(isNoResultFoundMsgPresent,
							"Search user last name-> " + userLastName + " No result found message present");
				} else {
					String cretedUserGridXpath = PropertyLoader.getInstance()

							.getProperty(
									"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

					String createdUserNameXpath = PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.UserName");

					CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath,
							10);
					List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(cretedUserGridXpath));

					for (int i = cretedUserGridList.size(); i >= 1; i--) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(cretedUserGridXpath + "[" + i + "]" + createdUserNameXpath));

						String createdUserName = CommonMethods.getElement(getInstance().getDriver(),
								By.xpath(cretedUserGridXpath + "[" + i + "]" + createdUserNameXpath), "CreatedUserName")
								.getText();
						boolean isUserLastNameMatch = createdUserName.contains(userLastName);

						userLastNamePresentStatus.add(isUserLastNameMatch);

					}

					isUserLastNameNotMatch = userLastNamePresentStatus
							.contains(PropertyLoader.getInstance().getProperty(
									"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchResultNotMatchFlag"));

					subTCList.add("Search user last name-> " + userLastName.toUpperCase()
							+ " present on web page Status=> " + !isUserLastNameNotMatch);
					objSA.assertTrue(!isUserLastNameNotMatch,
							"Search user last name-> " + userLastName.toLowerCase() + " present on web page");
				}

			}

			iTestCaseRow--;
		}

	}

	@SuppressWarnings("unlikely-arg-type")
	public  static void verifySearchByUserLastName_N24(String sTestCaseName, ArrayList<String> subTCList,
			SoftAssert objSA) throws Throwable {

		/** The i test case row. */
		int iTestCaseRow;

		String userLastName = "";

		ArrayList<Boolean> userLastNamePresentStatus = new ArrayList<Boolean>();

		boolean isUserLastNameNotMatch = false;

		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);
		ExcelUtils.setExcelFile(FileName, "UserRolesVerification_N24");

		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantUserRoleVerification_N24.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");

		while (iTestCaseRow >= 1) {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_TestCaseName);

			System.out.println("The strTestCaseType is " + strTestCase);
			if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {

				userLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_LastName);

				Reporter.log("Search user last name-> " + userLastName);

				UserRoleVetificationPage.enter_SearchBox(userLastName);

				UserRoleVetificationPage.click_SearchButton();

				boolean isNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchBox.NoResultFoundMsg"),
						2);

				if (isNoResultFoundMsgPresent) {

					subTCList.add("Search user last name-> " + userLastName
							+ " No result found message present Status=> " + isNoResultFoundMsgPresent);
					objSA.assertFalse(isNoResultFoundMsgPresent,
							"Search user last name-> " + userLastName + " No result found message present");
				} else {
					String cretedUserGridXpath = PropertyLoader.getInstance()

							.getProperty(
									"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

					String createdUserNameXpath = PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.UserName");

					CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + cretedUserGridXpath,
							10);
					List<WebElement> cretedUserGridList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(cretedUserGridXpath));

					for (int i = cretedUserGridList.size(); i >= 1; i--) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(cretedUserGridXpath + "[" + i + "]" + createdUserNameXpath));

						String createdUserName = CommonMethods.getElement(getInstance().getDriver(),
								By.xpath(cretedUserGridXpath + "[" + i + "]" + createdUserNameXpath), "CreatedUserName")
								.getText();
						boolean isUserLastNameMatch = createdUserName.contains(userLastName);

						userLastNamePresentStatus.add(isUserLastNameMatch);

					}

					isUserLastNameNotMatch = userLastNamePresentStatus
							.contains(PropertyLoader.getInstance().getProperty(
									"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchResultNotMatchFlag"));

					subTCList.add("Search user last name-> " + userLastName.toUpperCase()
							+ " present on web page Status=> " + !isUserLastNameNotMatch);
					objSA.assertTrue(!isUserLastNameNotMatch,
							"Search user last name-> " + userLastName.toLowerCase() + " present on web page");
				}

			}

			iTestCaseRow--;
		}

	}

	public  static void UserRoleVetification_old2021(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		String firstName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_FirstName);
		String lastName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_LastName);
		String phone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_PhoneNumber);
		String email = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Email);

		String userRolePassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification.Col_UserRolePassword);
		String struserRole = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_UserRole);

		// String userRole = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantUserRoleVerification.Col_UserRole);

		String administrator = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Administrator);

		String spendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification.Col_SpendingLimits);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);
		}

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, password);

		Reporter.log("Click on Account setting link");
		UserRoleVetificationPage.AccountSetting().click();

		Reporter.log("Click on UserRolesAndSpendingLimits link");
		UserRoleVetificationPage.UserRolesAndSpendingLimitsLink().click();

		Reporter.log("Click on AddUser Btn");
		UserRoleVetificationPage.AddUserBtn().click();

		Reporter.log("Enter first name");
		UserRoleVetificationPage.FirstnameTextBox().sendKeys(firstName);

		lastName = lastName + CommonMethods.getCurrentDateTime();

		Reporter.log("Enter last name=>" + lastName);
		UserRoleVetificationPage.LastnameTextBox().sendKeys(lastName);

		Reporter.log("Enter Phone Number=>" + phone);
		UserRoleVetificationPage.PhoneNumberTextBox().sendKeys(phone);

		email = lastName + "@yahoo.com";
		Reporter.log("Enter Email id=>" + email);
		UserRoleVetificationPage.EmailTextBox().clear();
		UserRoleVetificationPage.EmailTextBox().sendKeys(email);

		Reporter.log("Enter userRolePassword =>" + userRolePassword);
		UserRoleVetificationPage.UserRolePasswordTextBox().clear();
		UserRoleVetificationPage.UserRolePasswordTextBox().sendKeys(userRolePassword);

		Reporter.log("Selecting User Role");
		selectUserRole(struserRole);

		Reporter.log("Selecting Administrator Role");
		selectAdministratorRole(administrator);

		Reporter.log("Enter spending limits=>" + spendingLimits);
		UserRoleVetificationPage.SpendingLimitsTextBox().sendKeys(spendingLimits);

		Reporter.log("Click on submit Btn");
		UserRoleVetificationPage.SubmitBtn().click();

		// searchUserRoleInGrid();

		WebElement searchedUser;
		searchedUser = searchUserRoleInGrid("searchItem", lastName);
		Assert.assertTrue((searchedUser != null), "User Role Data Found");

	}

	public  static void SearchByLastName(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		String firstName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_FirstName);
		String lastName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_LastName);
		String phone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_PhoneNumber);

		String email = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Email);

		String userRolePassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification.Col_UserRolePassword);

		String struserRole = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_UserRole);

		// String userRole = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantUserRoleVerification.Col_UserRole);

		String administrator = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Administrator);

		String spendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification.Col_SpendingLimits);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);

		}

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, password);

		Reporter.log("Click on Account setting link");
		UserRoleVetificationPage.AccountSetting().click();

		Reporter.log("Click on UserRolesAndSpendingLimits link");
		UserRoleVetificationPage.UserRolesAndSpendingLimitsLink().click();

		Reporter.log("Click on AddUser Btn");
		UserRoleVetificationPage.AddUserBtn().click();

		Reporter.log("Enter first name");
		UserRoleVetificationPage.FirstnameTextBox().sendKeys(firstName);

		lastName = lastName + CommonMethods.getCurrentDateTime();

		Reporter.log("Enter last name=>" + lastName);
		UserRoleVetificationPage.LastnameTextBox().sendKeys(lastName);

		Reporter.log("Enter Phone Number=>" + phone);
		UserRoleVetificationPage.PhoneNumberTextBox().sendKeys(phone);

		email = lastName + "@yahoo.com";
		Reporter.log("Enter Email id=>" + email);
		UserRoleVetificationPage.EmailTextBox().clear();
		UserRoleVetificationPage.EmailTextBox().sendKeys(email);

		Reporter.log("Enter userRolePassword =>" + userRolePassword);
		UserRoleVetificationPage.UserRolePasswordTextBox().clear();
		UserRoleVetificationPage.UserRolePasswordTextBox().sendKeys(userRolePassword);

		Reporter.log("Selecting User Role");
		selectUserRole(struserRole);

		Reporter.log("Selecting Administrator Role");
		selectAdministratorRole(administrator);
		Thread.sleep(2000);

		Reporter.log("Enter spending limits=>" + spendingLimits);
		UserRoleVetificationPage.SpendingLimitsTextBox().sendKeys(spendingLimits);
		Reporter.log("Click on submit Btn");
		UserRoleVetificationPage.SubmitBtn().click();

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='view-extranet-users']/div/input", 5);
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='view-extranet-users']/div/input"));

		Thread.sleep(500);

		Reporter.log("Entering last name in search text box=>" + lastName);
		UserRoleVetificationPage.SearchTextBox().sendKeys(lastName);

		Reporter.log("Clicking on Search Button");
		UserRoleVetificationPage.SearchButn();

		searchElementsInRow(lastName);

	}

	public static  WebElement searchElementsInRow(String strSearch) throws Throwable {
		boolean searchFlag = false;
		@SuppressWarnings("unused")
		int selectCount = 1;

		List<WebElement> lr_collection_Lists;
		List<WebElement> li_collection_Lists;

		WebElement retElement = null;
		String new_Listelement = strSearch;

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='user-save']"));

		lr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='user-1']"));
		System.out.println("No of Rows => " + lr_collection_Lists.size());

		li_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='user-1']/li"));
		System.out.println("No of Rows => " + li_collection_Lists.size());

		@SuppressWarnings("unused")
		int row_num, col_num, cnt;
		cnt = 0;
		row_num = 1;

		for (WebElement ldElement : li_collection_Lists) {

			searchFlag = ldElement.getText().contains(new_Listelement);
			if (searchFlag) {
				System.out.println("Element Matched=========> " + ldElement.getText());
				Reporter.log("Element Matched=========> " + ldElement.getText());
				retElement = ldElement;

				break;

			}

			row_num++;
		}
		return retElement;

	}

	public  static void UserRolesAdministratorAccount(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		System.out.println("The username is " + userName);

		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);
		System.out.println("The password is " + password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);

		}

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, password);

		Reporter.log("Click on Account setting link");
		UserRoleVetificationPage.AccountSetting().click();

		String strUserRolesText = UserRoleVetificationPage.UserRolesAndSpendingLimitsLink().getText();
		System.out.println("Text=>" + strUserRolesText);

		System.out.println("Text==>" + strUserRolesText);
		if (strUserRolesText.contains("User Roles")) {
			System.out.println("User should able to see User Roles & Spending Limits link Successfully");
			Reporter.log("User should able to see User Roles & Spending Limits link Successfully");

		} else {
			System.out.println("User Roles & Spending Limits link is not verified ");
			Reporter.log("User Roles & Spending Limits link is not verified ");

			Assert.assertTrue(strUserRolesText.contains("User Roles"),
					"User Roles Administrator Account Verified Successfully");
		}
	}

	public  static void selectUserRole(String strElement) throws Throwable {
		List<WebElement> allElements = getInstance().getDriver()
				.findElements(By.xpath("//*[@id='save-role-frm']/fieldset[3]/div[1]/div[1]/div/ul/li"));
		// //System.out.println("AllElements=>" + allElements);

		ArrayList<String> currentOptions = new ArrayList<String>();
		for (WebElement element : allElements) {
			currentOptions.add(element.getAttribute("data-text"));
		}

		for (int i = 0; i < currentOptions.size(); i++) {
			CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
					By.xpath("//*[@id='user-roles-frm']/div[2]/button[1]"));
			System.out.println("currentOptions.get(" + i + ")=> " + currentOptions.get(i));
			int j = i + 1;
			System.out.println("j= " + j
					+ getInstance().getDriver().findElement(
							By.xpath("//*[@id='save-role-frm']/fieldset[3]/div[1]/div[1]/div/ul/li[" + j + "]/label"))
							.getText());

			if (currentOptions.get(i).toString().contains(strElement)) {
				// CommonMethods.scrollWindowUntilElementVisible(driver,
				// By.xpath("//*[@id='user-roles-frm']/div[2]/button[1]"));
				getInstance().getDriver()
						.findElement(By.xpath("//*[@id='save-role-frm']/fieldset[3]/div[1]/div[1]/div")).click();
				getInstance().getDriver().findElement(
						By.xpath("//*[@id='save-role-frm']/fieldset[3]/div[1]/div[1]/div/ul/li[" + j + "]/label"))
						.click();
				Thread.sleep(1000);
				System.out.println("Item ' " + strElement + " ' selected ");
				break;
			}
		}
	}

	public  static void selectAdministratorRole(String strElement) throws InterruptedException {
		List<WebElement> allElements = getInstance().getDriver().findElements(By.xpath("//*[@id='contact-select-role']/ul/li"));
		// //System.out.println("AllElements=>" + allElements);

		ArrayList<String> currentOptions = new ArrayList<String>();
		for (WebElement element : allElements) {
			currentOptions.add(element.getAttribute("data-text"));
		}

		for (int i = 0; i < currentOptions.size(); i++) {
			// System.out.println("currentOptions.get(" + i + ")=> " +
			// currentOptions.get(i));
			int j = i + 1;
			// System.out.println("j= " + j
			// +
			// getInstance().getDriver().findElement(By.xpath("//*[@id='contact-select-role']/ul/li["
			// + j + "]/label")).getText());

			if (currentOptions.get(i).toString().contains(strElement)) {
				getInstance().getDriver().findElement(By.xpath("//*[@id='contact-select-role']")).click();
				getInstance().getDriver().findElement(By.xpath("//*[@id='contact-select-role']/ul/li[" + j + "]/label")).click();
				System.out.println("Item ' " + strElement + " ' selected ");
				break;
			}
		}

	}

	public  static void UserRoleDisableDeleteMethod(int iTestCaseRow, String flagTestType) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		String firstName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_FirstName);
		String lastName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_LastName);
		String phone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_PhoneNumber);
		String email = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_Email);

		String userRolePassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification.Col_UserRolePassword);

		String struserRole = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_UserRole);
		// String userRole = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantUserRoleVerification.Col_UserRole);
		String administrator = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Administrator);
		String spendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification.Col_SpendingLimits);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification.Col_Password_QA_CA);

		}

		// Reporter.log("Click on login link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, password);

		Reporter.log("Click on Account setting link");
		UserRoleVetificationPage.AccountSetting().click();

		Reporter.log("Click on UserRolesAndSpendingLimits link");
		UserRoleVetificationPage.UserRolesAndSpendingLimitsLink().click();

		Reporter.log("Click on AddUser Btn");
		UserRoleVetificationPage.AddUserBtn().click();

		Reporter.log("Enter first name");
		UserRoleVetificationPage.FirstnameTextBox().sendKeys(firstName);

		lastName = lastName + CommonMethods.getCurrentDateTime();

		Reporter.log("Enter last name=>" + lastName);
		UserRoleVetificationPage.LastnameTextBox().sendKeys(lastName);

		Reporter.log("Enter Phone Number=>" + phone);
		UserRoleVetificationPage.PhoneNumberTextBox().sendKeys(phone);

		email = lastName + "@yahoo.com";
		Reporter.log("Enter Email id=>" + email);
		UserRoleVetificationPage.EmailTextBox().clear();
		UserRoleVetificationPage.EmailTextBox().sendKeys(email);

		Reporter.log("Enter userRolePassword =>" + userRolePassword);
		UserRoleVetificationPage.UserRolePasswordTextBox().clear();
		UserRoleVetificationPage.UserRolePasswordTextBox().sendKeys(userRolePassword);

		Reporter.log("Selecting User Role");
		selectUserRole(struserRole);

		Reporter.log("Selecting Administrator Role");
		selectAdministratorRole(administrator);
		Thread.sleep(2000);

		Reporter.log("Enter spending limits=>" + spendingLimits);
		UserRoleVetificationPage.SpendingLimitsTextBox().sendKeys(spendingLimits);
		Reporter.log("Click on submit Btn");
		UserRoleVetificationPage.SubmitBtn().click();

		Thread.sleep(2000);

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='view-extranet-users']/div/input"));
		Reporter.log("Entering last name in search text box=>" + lastName);

		UserRoleVetificationPage.SearchTextBox().sendKeys(lastName);

		Reporter.log("Clicking on Search Button");
		UserRoleVetificationPage.SearchButn();

		if (flagTestType.equalsIgnoreCase("disable")) {

			Reporter.log("Verifying Added User has been Disable");
			UserDisableDelete(lastName, "disable");
		}
		// UserDisableDelete(lastName,"disable");

		else if (flagTestType.equalsIgnoreCase("delete")) {

			Reporter.log("Verifying Added User has been Deleted");
			UserDisableDelete(lastName, "delete");
		}

		// if (flag.equalsIgnoreCase("disable")) {

		// Reporter.log("Verifying Added User has been Disable");
		// UserRoleDisable(lastName);
		// }
		// else if (flag.equalsIgnoreCase("delete")) {

		// Reporter.log("Verifying Added User has been Deleted");
		// UserRoleDelete(lastName);
		// }
		else if (flagTestType.equalsIgnoreCase("add")) {

			Reporter.log("Verifying added user");
			searchElementsInRow(lastName);

			if (!ConstantMain.Is_CA_Locale) {
				CommonMethods.logOutLink();
				// Reporter.log("Clicking on logout button");
				// UserRoleVetificationPage.LogOutBtn().click();

			} else {
				Reporter.log("Clicking on logout button");
				CommonMethods.logOutLink();
				// UserRoleVetificationPage.LogOutBtn_CA().click();
			}

			// Reporter.log("Click on login link");
			// CommonMethods.logInLink().click();

			Reporter.log("Login to Site");
			CommonMethods.LoginAndContinueClick(email, userRolePassword);
		}
	}

	public  static WebElement UserRoleDisable(String strSearch) throws Throwable {
		boolean searchFlag = false;
		@SuppressWarnings("unused")
		// flag = strFlag;

		int selectCount = 1;

		List<WebElement> lr_collection_Lists;

		List<WebElement> li_collection_Lists;

		WebElement retElement = null;

		String new_Listelement = strSearch;

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='user-save']"));
		lr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='user-1']"));
		System.out.println("No of Rows => " + lr_collection_Lists.size());

		li_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='user-1']/li"));
		System.out.println("No of Rows => " + li_collection_Lists.size());

		@SuppressWarnings("unused")
		int row_num, col_num, cnt;
		cnt = 0;
		row_num = 1;

		for (WebElement ldElement : li_collection_Lists) {

			searchFlag = ldElement.getText().contains(new_Listelement);
			// String flag = "Disable";
			if (searchFlag) {
				System.out.println("Element Matched=========> " + ldElement.getText());

				Reporter.log("Clicking on Disabled Button");
				UserRoleVetificationPage.SelectDisableDropDown();

				retElement = ldElement;
				break;
			}

			row_num++;
		}
		return retElement;
	}

	public  static WebElement UserRoleDelete(String strSearch) throws Throwable {
		boolean searchFlag = false;
		@SuppressWarnings("unused")
		// flag = strFlag;

		int selectCount = 1;

		List<WebElement> lr_collection_Lists;

		List<WebElement> li_collection_Lists;

		WebElement retElement = null;

		String new_Listelement = strSearch;

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='user-save']"));
		lr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='user-1']"));
		System.out.println("No of Rows => " + lr_collection_Lists.size());

		li_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='user-1']/li"));
		System.out.println("No of Rows => " + li_collection_Lists.size());

		@SuppressWarnings("unused")
		int row_num, col_num, cnt;
		cnt = 0;
		row_num = 1;

		for (WebElement ldElement : li_collection_Lists) {

			searchFlag = ldElement.getText().contains(new_Listelement);
			// String flag = "Disable";
			if (searchFlag) {
				System.out.println("Element Matched=========> " + ldElement.getText());

				UserRoleVetificationPage.SelectCheckbox().click();
				Reporter.log("Clicking on Delete Button");
				UserRoleVetificationPage.DeleteBtn().click();
				String result = getInstance().getDriver().findElement(By.xpath("//*[@class='users-container']/p"))
						.getText();
				Reporter.log("Verifying User has been Deleted");
				Assert.assertTrue(result.contains("0 Results"));
				retElement = ldElement;
				break;

			}

			row_num++;
		}
		return retElement;
	}

	public  static WebElement searchUserRoleInGrid_New(String strFlag, String strSearch) throws Throwable {

		return retElement;

	}

	public static  WebElement searchUserRoleInGrid(String strFlag, String strSearch) throws Throwable {
		// boolean flag = false;
		boolean isPaginationAvailable = false;
		boolean seachFlag = false;
		boolean isRewindtrue = false;
		boolean Exit = false;
		// int selectCount = 4;
		int intSel = -1;
		String strSel = null;
		int Paginationcount = 0;
		List<WebElement> lr_collection_Lists;
		@SuppressWarnings("unused")
		boolean isleftArrowVisible = false;
		boolean isrightArrowVisible = false;
		int k = 1;
		int m = 0;
		int n = 0;
		WebElement retElement = null;

		String new_ListName = strSearch;
		int j = 2;
		String strArrow = "";

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@class='float-label-txt']"));

		List<WebElement> pagination = getInstance().getDriver().findElements(By.xpath("//*[@id='users-container']/ul"));
		Paginationcount = pagination.size(); // *[@id='paging']/div

		isPaginationAvailable = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='users-container']/p"));
		System.out.print("No of Rows =>" + Paginationcount);

		do {
			if (Paginationcount >= 10 && isPaginationAvailable) {
				isrightArrowVisible = false;
				if (k == 1) {
					isleftArrowVisible = UserRoleVetificationPage.isLeftArrow2Displayed("<");
					isrightArrowVisible = UserRoleVetificationPage.isRightArrow2Displayed("<");
					strArrow = "<";

				} else {
					// isrightArrowVisible =
					// UserRoleVetificationPage.isRightArrow2Displayed("<");
					isleftArrowVisible = UserRoleVetificationPage.isLeftArrow2Displayed(">");
					if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()>2]"))) {
						isrightArrowVisible = UserRoleVetificationPage.isRightArrow2Displayed(">");
						strArrow = ">";
					} else {
						// isRewindFlagTrue = true;
						int rewindIndex = Integer.valueOf(getInstance().getDriver()
								.findElement(By.xpath("//*[@id='paging'] //button[contains(@class,'sel')]"))
								.getAttribute("data-page"));
						n = rewindIndex;
					}
				}
				// String Sel = getInstance().getDriver()
				// .findElement(By.xpath("//*[@id='paging']
				// //button[contains(@class,'sel')]"))
				// .getAttribute("data-page");

				if (j != 1) {
					intSel = Integer.valueOf(getInstance().getDriver()
							.findElement(By.xpath("//*[@id='paging'] //button[contains(@class,'prev-next')]"))
							.getAttribute("data-page"));
				}

				System.out.println(" strSel=> " + strSel + " intSel=> " + intSel + " k=> " + k + " j=> " + j);

				if (!isRewindtrue) {
					if (k == 1) {
						k = k + 1;
					} else {
						k = j;
					}
				} else {
					if (n > 1) {
						m = n - 1;
					} else {
						m = n;
						Exit = true;
					}
				}
			}

			lr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='users-container']/ul"));
			System.out.println("No of Rows => " + lr_collection_Lists.size());

			Thread.sleep(2000);
			@SuppressWarnings("unused")
			int row_num, col_num, cnt;
			cnt = 0;
			row_num = 1;
			for (WebElement lrElement : lr_collection_Lists) {
				// System.out.println("Lr Elements=>" + lrElement.getText());
				System.out.println("row_num=> " + row_num + " LrElement=> " + lrElement.getText());

				if (strFlag == "searchItem") {
					seachFlag = lrElement.getText().contains(new_ListName);
					if (seachFlag) {
						System.out.println("Item  Matched==> " + lrElement.getText());
						retElement = lrElement;
						// Exit = false;
						Exit = true;
						break;
					}
				}
				row_num++;
			}

			j++;

			System.out.println("Clicking Page No => " + k);
			if (intSel != 0 && Paginationcount > 0 && isrightArrowVisible && !seachFlag && !isRewindtrue) {
				Reporter.log("While Forward Pagination; Page No " + k + " available for click");
				UserRoleVetificationPage.rightArrow(strArrow).click();
				// rightArrow(k).click();
			} else {
				Reporter.log("While Reverse Pagination; Page No " + m + " available for click");
				// rightArrow(k).click();
				n--;
				if (Exit)
					break;
			}

			CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
					By.xpath("//*[@class='float-label-txt']"));

			Thread.sleep(5000);
			// CommonMethods.waitForPageLoaded(driver);

		} while (Paginationcount > 0 && !seachFlag && !Exit);

		return retElement;
	}

	public static  WebElement UserDisableDelete(String strSearch, String flagTestType) throws Throwable {
		boolean searchFlag = false;
		@SuppressWarnings("unused")
		// flag = strFlag;

		int selectCount = 1;

		List<WebElement> lr_collection_Lists;

		List<WebElement> li_collection_Lists;

		WebElement retElement = null;

		String new_Listelement = strSearch;

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='user-save']"));
		lr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='user-1']"));
		System.out.println("No of Rows => " + lr_collection_Lists.size());

		li_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='user-1']/li"));
		System.out.println("No of Rows => " + li_collection_Lists.size());

		@SuppressWarnings("unused")
		int row_num = 1;

		for (WebElement ldElement : li_collection_Lists) {

			searchFlag = ldElement.getText().contains(new_Listelement);
			// String flag = "Disable";
			if (searchFlag && flagTestType.equalsIgnoreCase("disable")) {
				System.out.println("Element Matched=========> " + ldElement.getText());

				Reporter.log("Clicking on Disabled Button");
				UserRoleVetificationPage.SelectDisableDropDown();
				retElement = ldElement;
				break;
			} else if (searchFlag && flagTestType.equalsIgnoreCase("delete")) {
				System.out.println("Element Matched=========> " + ldElement.getText());

				UserRoleVetificationPage.SelectCheckbox().click();
				Reporter.log("Clicking on Delete Button...");
				UserRoleVetificationPage.DeleteBtn().click();

				String result = getInstance().getDriver().findElement(By.xpath("//*[@class='users-container']/p"))
						.getText();

				Assert.assertTrue(result.contains("0 Results"), "Verified the user has been deleted");
				retElement = ldElement;
				break;

			}

			row_num++;
		}
		return retElement;
	}

	public  static void createRoleOrderPlaceFlow(int iTestCaseRow, String ItemKeyList, String strTestCase)
			throws Throwable, ParseException, InterruptedException {

		String strEmailId = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_Password_PROD_USA);
		String tempEmailWebAddress = ExcelUtils.getCellData(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_TempEmailWebAddress_PROD_USA);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_USA);
			tempEmailWebAddress = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_TempEmailWebAddress_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);
			tempEmailWebAddress = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_TempEmailWebAddress_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_USA);
			tempEmailWebAddress = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_TempEmailWebAddress_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);
			tempEmailWebAddress = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_TempEmailWebAddress_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);
			tempEmailWebAddress = ExcelUtils.getCellData(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_TempEmailWebAddress_PROD_CANADA);
		}

		// createRoleToPlaceOrderFlowForAssignRoleAccount(iTestCaseRow,
		// ItemKeyList, strTestCase, strPassword);

		createRoleToPlaceOrderFlowForAssignRoleAccountTemp(iTestCaseRow, ItemKeyList, strTestCase, strPassword,
				tempEmailWebAddress);

		HomePage.click_GlobalLogo();
		Thread.sleep(7000);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));

		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();
		Thread.sleep(2000);
		// **If home page displayed instead of login page for
		// checkout flow
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();

		LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);

	}

	public  static void createRoleToPlaceOrderFlowForAssignRoleAccount(int iTestCaseRow, String ItemKeyList,
			String strTestCase, String password) throws Throwable, ParseException, InterruptedException {
		if (ConstantMain.Is_CA_Locale) {
			CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		}

		int loopCount = 1;
		String parentwindow = getInstance().getDriver().getWindowHandle();

		String roleEmailId = UserRoleCreate_N24(iTestCaseRow);

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		Thread.sleep(2000);
		getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("TempMail.Webaddress"));
		Thread.sleep(2000);
		String tempMailWebTabwindow = getInstance().getDriver().getWindowHandle();

		// * go to your temporary mail button
		TempEmailPage.click_goToYourTempMailButton();

		TempEmailPage.enter_EmailIdInTextBox(roleEmailId);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
				"EmailIdtextfield");
		// *verify mail subject
		// TempEmailAction.verifyGlobalCreatePasswordMail(roleEmailId,
		// parentwindow, tempMailWebTabwindow);

		TempEmailAction.verifyGlobalCreatePasswordMail(roleEmailId, parentwindow, tempMailWebTabwindow);
		ForgetYourPasswordAction.CreateNewPasswordLoginFlow(roleEmailId, password, strTestCase);
		SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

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

		CompleteOrderAction.SelectAddressType(iTestCaseRow,
				PropertyLoader.getInstance().getProperty("completeOrder.ShippingAddress.AddressType"));

		CompleteOrderAction.PaymentMethod(iTestCaseRow,
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.PaymentType"));
		CompleteOrderAction.verifyStandardShippingOptionsPresent();
		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.PaymentType"));

		boolean isTccontainsAdminApprove = strTestCase.toLowerCase().contains("Adminapprove".toLowerCase());
		boolean isTccontainsAdminDeny = strTestCase.toLowerCase().contains("Admindeny".toLowerCase());
		if (isTccontainsAdminApprove || isTccontainsAdminDeny) {
			String exceededSpendingLimitMsg = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(
							PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ExceededSpendingLimitMsg")),
					"").getText();

			if (exceededSpendingLimitMsg.contains("You have exceeded your spending limit")) {
				Reporter.log("Exceeded spending Limit message at Web-> " + exceededSpendingLimitMsg);
			} else {
				Assert.assertTrue(false, "Speending limit message present at 'complete order page'");
			}
		} else {
			HomePage.click_GlobalLogo();
		AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDER_HISTORY");

			OrderHistorySearchAction.verifyOrderNumberAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);
		}
	}

	public  static void createRoleToPlaceOrderFlowForAssignRoleAccountTemp(int iTestCaseRow, String ItemKeyList,
			String strTestCase, String password, String tempEmailWebAddres)
			throws Throwable, ParseException, InterruptedException {
		if (ConstantMain.Is_CA_Locale) {
			CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		}

		int loopCount = 1;
		String parentwindow = getInstance().getDriver().getWindowHandle();

		String roleEmailId = UserRoleCreate_N24(iTestCaseRow);

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		Thread.sleep(2000);
		getInstance().getDriver().get(tempEmailWebAddres + roleEmailId);
		Thread.sleep(2000);
		String tempMailWebTabwindow = getInstance().getDriver().getWindowHandle();

		TempEmailAction.verifyGlobalCreatePasswordMailTemp(roleEmailId, parentwindow, tempMailWebTabwindow);
		ForgetYourPasswordAction.CreateNewPasswordLoginFlow(roleEmailId, password, strTestCase);
		SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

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

		CompleteOrderAction.SelectAddressType(iTestCaseRow,
				PropertyLoader.getInstance().getProperty("completeOrder.ShippingAddress.AddressType"));

		CompleteOrderAction.PaymentMethod(iTestCaseRow,
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.PaymentType"));
		CompleteOrderAction.verifyStandardShippingOptionsPresent();
		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.PaymentType"));

		boolean isTccontainsAdminApprove = strTestCase.toLowerCase().contains("Adminapprove".toLowerCase());
		boolean isTccontainsAdminDeny = strTestCase.toLowerCase().contains("Admindeny".toLowerCase());
		if (isTccontainsAdminApprove || isTccontainsAdminDeny) {
			String exceededSpendingLimitMsg = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(
							PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ExceededSpendingLimitMsg")),
					"").getText();

			if (exceededSpendingLimitMsg.contains("You have exceeded your spending limit")) {
				Reporter.log("Exceeded spending Limit message at Web-> " + exceededSpendingLimitMsg);
			} else {
				Assert.assertTrue(false, "Speending limit message present at 'complete order page'");
			}
		} else {
			HomePage.click_GlobalLogo();
		AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDER_HISTORY");

			OrderHistorySearchAction.verifyOrderNumberAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);
		}
	}

	public  static void createRoleResetPasswordOrderPlaceAdminApprove(int iTestCaseRow, String strTestCase)
			throws Throwable, ParseException, InterruptedException {

		String ItemKeyList = PropertyLoader.getInstance().getProperty("ExceedingspeendingLimitItemKeyList");
		createRoleOrderPlaceFlow(iTestCaseRow, ItemKeyList, strTestCase);

		OrderAwaitingApprovalAction.adminApproveOrderPresentAtOrderAwaitingApproval();

		AccountManagementPage.click_OrderHistoryLink();

		OrderHistorySearchAction.verifyOrderNumberAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);
	}

	public  static void createRoleResetPasswordOrderPlaceAdminOrderHistory(int iTestCaseRow, String strTestCase)
			throws Throwable, ParseException, InterruptedException {

		String ItemKeyList = CommonMethods.getInputDataString();

		createRoleOrderPlaceFlow(iTestCaseRow, ItemKeyList, strTestCase);

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDERS_AWAITING_APPROVAL");

		String orderAwaitingApprovalTableRowsXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable");
		boolean isOrdersApprovalTablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + orderAwaitingApprovalTableRowsXpath, 2);

		if (isOrdersApprovalTablePresent) {
			List<WebElement> orderNumberList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(orderAwaitingApprovalTableRowsXpath + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.OrderNumber")));
			for (int i = 1; i <= orderNumberList.size(); i++) {

				String orderNumber = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
						orderAwaitingApprovalTableRowsXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.OrderNumber")),
						"").getText();
				if (ConstantMain.PlacedOrderNumber.equals(orderNumber)) {

					Assert.assertFalse(true,
							"'Order awaiting approval page'-> Assign role place Order-> Amount less than assign limit -> Order number present");
					Reporter.log("'Order awaiting approval' page-> Order Number-> " + ConstantMain.PlacedOrderNumber
							+ " present");
				}
			}
		}

		AccountManagementPage.click_OrderHistoryLink();

		OrderHistorySearchAction.verifyOrderNumberAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);
	}

	public  static void createRoleResetPasswordOrderPlaceAdminDeny(int iTestCaseRow, String strTestCase)
			throws Throwable, ParseException, InterruptedException {

		String ItemKeyList = PropertyLoader.getInstance().getProperty("ExceedingspeendingLimitItemKeyList");
		String strOrderHistoryPageOrderNo = "";
		String itemOrderStatus = "";

		createRoleOrderPlaceFlow(iTestCaseRow, ItemKeyList, strTestCase);

		OrderAwaitingApprovalAction.adminDenyOrderPresentAtOrderAwaitingApproval();

		AccountManagementPage.click_OrderHistoryLink();

		Thread.sleep(4000);

		OrderHistorySearchAction.verifyOrderNumberAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);

		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String strOrderStatusXpath = PropertyLoader.getInstance().getProperty("OrderHistory.Productorderstatus");
		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
		for (int j = 1; j <= itemGridList.size(); j++) {

			try {
				strOrderHistoryPageOrderNo = OrderHistorySearchPage.get_OrderNumberElement(j).getText();
			} catch (Exception e) {
				System.out.println("Order number not present");

			}

			if (ConstantMain.PlacedOrderNumber.equals(strOrderHistoryPageOrderNo)) {

				itemOrderStatus = OrderHistorySearchPage.get_OrderStatus(j, stritemGridXpath, strOrderStatusXpath)
						.getText().trim();

				if (itemOrderStatus.equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("OrderHistory.CancelledItemOrderStatus"))) {

					Reporter.log("'Order history page'-> Denyed order number-> " + ConstantMain.PlacedOrderNumber
							+ " Order status-> cancelled present");

				} else {
					Assert.assertTrue(false, "'Order history page'-> Denyed order number-->"
							+ ConstantMain.PlacedOrderNumber + " Order status->  cancelled present");
				}
				break;
			}
		}
	}

	public static  Map<String, String> AddNewAddressDetails_NS24(int iTestCaseRow, boolean isUseSugguestedButtonClick)
			throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// address details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> addressDetails = new HashMap<String, String>();
		@SuppressWarnings("unused")
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_TestCaseName);
		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_LastName);
		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_CompanyName);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Address2);
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_PROD_USA);
		String fullName = "";
		String[] ZipcodeArray = null;
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		boolean isTestCaseContainTaxExempted = strTestCase.toLowerCase().contains("TaxExempted".toLowerCase());
		// boolean isTestCaseContainStateRestricted =
		// strTestCase.toLowerCase().contains("StateRestricted".toLowerCase());
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_PROD_CANADA);
		}

		if (isTestCaseContainTaxExempted) {
			ZipcodeArray = zipcode.split(",");
			Collections.shuffle(Arrays.asList(ZipcodeArray));
			int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length - 1));
			zipcode = ZipcodeArray[randomNumber];

		}

		// if (isTestCaseContainStateRestricted) {
		//
		// CompleteOrderPage.click_AddAdddressCrossIcon();
		// String strStateRestrictedMsg =
		// CompleteOrderPage.get_StateRestrictedItemMsg(1).getText();
		//
		// if (CommonMethods.isStringContainsNumber(strStateRestrictedMsg)) {
		// strStateRestrictedMsg =
		// strStateRestrictedMsg.replaceAll("[a-zA-z|:]", "");
		// strStateRestrictedMsg =
		// CommonMethods.getStringTrimmingSpaces(strStateRestrictedMsg).trim();
		// strStateRestrictedMsg = strStateRestrictedMsg.substring(0, 5);
		// zipcode = strStateRestrictedMsg;
		// } else {
		// strStateRestrictedMsg =
		// strStateRestrictedMsg.substring((strStateRestrictedMsg.indexOf(':') +
		// 1))
		// .trim();
		// zipcode =
		// CommonMethods.getZipOrPostalCodeFromState(strStateRestrictedMsg);
		// ZipcodeArray = zipcode.split(",");
		// Collections.shuffle(Arrays.asList(ZipcodeArray));
		// int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length
		// - 1));
		// zipcode = ZipcodeArray[randomNumber];
		// }
		//
		// CompleteOrderPage.click_DefaultAddressPencileIcon();
		//
		// }

		String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_PhoneNumber);
		String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Extension);
		String addDescription = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Address1);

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

	public static  Map<String, String> AddCreditCard_NS24(int iTestCaseRow, boolean isSameAsShipping, String actionFlag,
			String inputCardType) throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// card details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> cardHolderDetails = new HashMap<String, String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_TestCaseName);

		String cardNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_CardNumber);
		String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_CardName);
		String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Month);
		String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Year);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Address2);
		String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_PROD_USA);
		String cvcCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_CVC);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Zip_PROD_CANADA);
		}

		String monthListBox = "";
		String monthPreElementItem = "";
		String monthPostElementItem = "";
		String yearListBox = "";
		String yearPreElementItem = "";
		String yearPostElementItem = "";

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
				AccountManagementPage.checkBox_SetAsDefaultPaymentMethod();
				if (ConstantMain.Is_UAT_Environment) {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItem");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItem");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				} else {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItemNew");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItemNew");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				}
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
				CompleteOrderPage.checkBox_SetAsDefaultPaymentMethod_N24();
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

			AccountManagementAction.VerifyAccountMgmtAddCreditCard(cardHolderName);
			}

			cardHolderName = CommonMethods.getStringTrimmingSpaces(cardHolderName);

			cardHolderDetails.put(cardHolderName, cardNumber);

			cardHolderDetails.put("cardHolderName", cardHolderName);
			cardHolderDetails.put("cardNumber", cardNumber);
			cardHolderDetails.put("zipCode", zipCode);

		} catch (

		Throwable e) {
			// TODO Auto-generated catch block
			// Assert.assertTrue(false, "Complete Order button is visible");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log(" Failure cause : Unable to Add Credit Card");
			log.error("Failure cause : Unable to Add Credit Card");
			Assert.fail();
		}
		return cardHolderDetails;
	}

	public  static void VerifyLoginByUserRoleDisabledAndEnabled(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		int loopCount = 1;
		int count = 1;
		boolean isEnabledToggleButtonPresent = false;
		int randomNumber = 0;
		String UserRoleGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_Password_PROD_USA);
		String strEmailDomainName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_EmailDomainName);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);

		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");
		try {

			String totalPaginationCount = UserRoleVetificationPage.get_PaginationItemsTotalCount().getText();

			totalPaginationCount = totalPaginationCount.substring(
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPreText"))
							+ 2,
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPostText"))
							- 1)
					.trim();

			System.out.println("totalPaginationCount=> " + totalPaginationCount);

			boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
					2);
			while (isShowMoreButtonPresent && loopCount < 5) {

				UserRoleVetificationPage.click_ShowMoreButton();

				isShowMoreButtonPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
								2);
				loopCount++;
			}

			Thread.sleep(2000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + UserRoleGridXpath, 10);

		} catch (Exception e) {
			System.out.println("Show more button not present");
		}
		List<WebElement> UserRoleGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(UserRoleGridXpath));
		do {
			randomNumber = CommonMethods.getRandomInt(1, UserRoleGridList.size());

			isEnabledToggleButtonPresent = UserRoleVetificationPage
					.get_ToggleButton(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.ToggleButtonAttribute"),
							randomNumber)
					.contains(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.ToggleButtonAttributeValue"));

			count++;
		} while (!isEnabledToggleButtonPresent && count < 10);

		if (count == 10) {
			Assert.assertTrue(false, "Most of roles are Enabled");
		}

		String UserRoleName = UserRoleVetificationPage.get_CreatedUserName(randomNumber).getText();
		UserRoleName = CommonMethods.getStringTrimmingSpaces(UserRoleName);
		UserRoleVetificationPage.click_ToggleIcon(UserRoleName, randomNumber);
		Thread.sleep(2000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + UserRoleGridXpath, 10);

		for (WebElement webElement : UserRoleGridList) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.StatusText")
							+ "[" + randomNumber + "]"));
			String userRoleStatusAtGrid = webElement.findElement(By.xpath(PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.StatusText") + "["
					+ randomNumber + "]")).getText();

			if (userRoleStatusAtGrid.equalsIgnoreCase(PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.DisabledStatusText"))) {
				Reporter.log("User successfully disabled having name-> " + UserRoleName);
				break;
			} else {
				Assert.assertTrue(false, "User successfully disabled having name-> " + UserRoleName);
			}

		}
		String userEmailID = UserRoleName + strEmailDomainName;

		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();

		Reporter.log("  ");

		Reporter.log(
				"<--- Disabled role --> logout --> try to login with same credentials --> verify user restricted or not --->");
		LoginGecWebAction.completeSignIn(userEmailID, password);
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		// LoginGecWebAction.click_Popup_Login_button();
		// CommonMethods.waitForPageLoaded(getInstance().getDriver());
		// LoginGecWebAction.enterUserCredentialsAndSignIn(userEmailID,
		// password);

		boolean isValidationMsgDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.login.no_user.error"), 5);

		subTCList.add(
				"Disabled role --> logout --> try to login with same credentials --> User restricted at 'login page' Status=> "
						+ isValidationMsgDisplayed);

		objSA.assertTrue(isValidationMsgDisplayed,
				"Disabled role --> logout --> try to login with same credentials --> User restricted at 'login page'");
		Reporter.log("  ");

		Reporter.log("<--- To enable same role --> Login with admin account --->");

		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");
		try {

			String totalPaginationCount = UserRoleVetificationPage.get_PaginationItemsTotalCount().getText();

			totalPaginationCount = totalPaginationCount.substring(
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPreText"))
							+ 2,
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPostText"))
							- 1)
					.trim();

			System.out.println("totalPaginationCount=> " + totalPaginationCount);

			boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
					2);
			while (isShowMoreButtonPresent && loopCount < 5) {

				UserRoleVetificationPage.click_ShowMoreButton();

				isShowMoreButtonPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
								2);
				loopCount++;
			}

			Thread.sleep(2000);

		} catch (Exception e) {
			System.out.println("Show more button not present");
		}
		UserRoleGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(UserRoleGridXpath));

		int userGridCount = UserRoleGridList.size();

		for (int i = 1; i <= userGridCount; i++) {
			String StrUserName = UserRoleVetificationPage.get_CreatedUserName(i).getText();
			StrUserName = CommonMethods.getStringTrimmingSpaces(StrUserName);
			if (StrUserName.equalsIgnoreCase(UserRoleName)) {
				UserRoleVetificationPage.click_ToggleIcon(UserRoleName, i);
				break;
			}
		}
		Thread.sleep(2000);
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();
		Reporter.log("    ");

		Reporter.log(
				"<--- Enabled role --> logout from admin acccount  --> try to login with same role credentials --> verify user sucessfully logged in or not --> ");
		LoginGecWebAction.completeSignIn(userEmailID, password);
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();
		// LoginGecWebAction.click_Popup_Login_button();
		//
		// LoginGecWebAction.enterUserCredentialsAndSignIn(userEmailID,
		// password);
		Thread.sleep(3000);
		boolean isUserLoggedIn = LoginGecWebAction.isuserLoggedIn();
		Reporter.log(
				"<--- Enabled role --> logout --> try to login with same credentials --> User sucessfully logged in --> "
						+ isUserLoggedIn);

		subTCList.add(
				"Enabled role --> logout --> try to login with same credentials --> User sucessfully logged in Status=> "
						+ isUserLoggedIn);

		objSA.assertTrue(isUserLoggedIn,
				"Enabled role --> logout --> try to login with same credentials --> User sucessfully logged in");

		CommonMethods.subTestCaseStatusPrint(subTCList);

		objSA.assertAll();
	}

	public  static void UserRoleEditSpeendingLimit(int iTestCaseRow) throws Throwable {

		int loopCount = 1;
		int count = 1;
		int selectedCheckboxCount = 1;
		int editSpendingLimitBtnClickCount = 1;
		boolean isSpendingLimitPresent = false;
		int randomNumber = 0;
		ArrayList<Integer> selectedGridList = new ArrayList<Integer>();
		SoftAssert objSA = new SoftAssert();
		String UserRoleGridXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList");

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_Password_PROD_USA);
		String strSpendingLimits = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantUserRoleVerification_N24.Col_SpendingLimits);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleVerification_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantUserRoleVerification_N24.Col_Password_PROD_CANADA);

		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

	AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("USERROLES_SPENDINGLIMITS");
		try {

			String totalPaginationCount = UserRoleVetificationPage.get_PaginationItemsTotalCount().getText();

			totalPaginationCount = totalPaginationCount.substring(
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPreText"))
							+ 2,
					totalPaginationCount.indexOf(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PaginationTotalcountSubstringPostText"))
							- 1)
					.trim();

			System.out.println("totalPaginationCount=> " + totalPaginationCount);

			boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
					2);
			while (isShowMoreButtonPresent && loopCount < 3) {

				UserRoleVetificationPage.click_ShowMoreButton();

				isShowMoreButtonPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"),
								2);
				loopCount++;
			}

			Thread.sleep(2000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + UserRoleGridXpath, 10);

		} catch (Exception e) {
			System.out.println("Show more button not present");
		}
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + UserRoleGridXpath, 10);

		List<WebElement> UserRoleGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(UserRoleGridXpath));
		do {
			randomNumber = CommonMethods.getRandomInt(1, (UserRoleGridList.size() - 1));

			String strUserRoleGrid = UserRoleGridXpath + "[" + randomNumber + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strUserRoleGrid));
			boolean isRoleGridHeaderCheckboxChecked = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strUserRoleGrid + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.UserGrid.HeaderCheckedCheckbox"),
					1);
			isSpendingLimitPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strUserRoleGrid + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.SpeendingLimit"),
					1);
			if (!isRoleGridHeaderCheckboxChecked && isSpendingLimitPresent) {
				selectedGridList.add(randomNumber);
				Reporter.log("Select role randomely having position --> " + randomNumber);
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(strUserRoleGrid + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.UserGrid.HeaderCheckbox")),
						"UserRoleHeaderCheckbox");

				selectedCheckboxCount++;
			}
			count++;
		} while (selectedCheckboxCount < 3 && count < 10);

		if (count == 10) {
			Assert.assertTrue(false, "Most of roles are Administraters please update role list");
		}

		Thread.sleep(4000);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EditSpendingLimitLink")));

		Thread.sleep(1000);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EditSpendingLimitLink")),
				"EditSpendingLimit");

		boolean isSpendingLimitTfPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.UserGrid.EditSpendingLimit.spendingLimitTf"),
				5);
		while (!isSpendingLimitTfPresent && editSpendingLimitBtnClickCount <= 7) {
			Thread.sleep(1000);
			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EditSpendingLimitLink")),
					"EditSpendingLimit");
			isSpendingLimitTfPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.UserGrid.EditSpendingLimit.spendingLimitTf"),
					5);

			editSpendingLimitBtnClickCount++;

		}

		CommonMethods.enterText(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.UserGrid.EditSpendingLimit.spendingLimitTf")),
				strSpendingLimits, "SpendingLimitTf");
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.UserGrid.EditSpendingLimit.SaveChangesButton")));
		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.UserGrid.EditSpendingLimit.SaveChangesButton")),
				"SaveChanges");

		int SelectedGridCount = selectedGridList.size();
		Reporter.log("<-- Verify role spending limit change or not -->");
		for (int i = 0; i < SelectedGridCount; i++) {
			String strUserRoleGrid = UserRoleGridXpath + "[" + selectedGridList.get(i) + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strUserRoleGrid));
			Thread.sleep(1000);
			String spendingLimitAmount = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(strUserRoleGrid + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.SpeendingLimit")),
					"SpendingLimitAmount").getText();
			spendingLimitAmount = String.valueOf(CommonMethods.getNumericDollerAmount(spendingLimitAmount));
			Reporter.log("<-- Role having position --> " + selectedGridList.get(i) + " Spending limit amount -->"
					+ spendingLimitAmount);
			objSA.assertTrue(spendingLimitAmount.equalsIgnoreCase(strSpendingLimits),
					"Role having index --> " + selectedGridList.get(i) + "spending amount update sucessfully");

		}

	}
}

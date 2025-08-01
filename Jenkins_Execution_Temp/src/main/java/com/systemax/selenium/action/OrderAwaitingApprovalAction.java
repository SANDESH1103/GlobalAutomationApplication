package com.systemax.selenium.action;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantUserRoleOrderMgmt;
import com.systemax.selenium.page.AccountManagementPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.OrderAwaitingApprovalPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class OrderAwaitingApprovalAction extends BaseClass {
	public  static void  adminApproveOrderPresentAtOrderAwaitingApproval() throws Throwable {

		AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDERS_AWAITING_APPROVAL");

		String orderAwaitingApprovalTableRowsXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable");
		boolean isOrdersApprovalTablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + orderAwaitingApprovalTableRowsXpath, 20);

		if (isOrdersApprovalTablePresent) {
			Thread.sleep(3000);
			List<WebElement> orderNumberList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(orderAwaitingApprovalTableRowsXpath + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.OrderNumber")));
			for (int i = 1; i <= orderNumberList.size(); i++) {

				String orderNumber = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
						orderAwaitingApprovalTableRowsXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.OrderNumber")),
						"").getText();
				if (ConstantMain.PlacedOrderNumber.equals(orderNumber)) {
					Reporter.log("'Order awaiting approval' page-> Order Number-> " + ConstantMain.PlacedOrderNumber
							+ " present");

					AccountManagementPage.click_AwaitingApprovalApprove(i);
					break;
				}
			}
		} else {
			Assert.assertTrue(isOrdersApprovalTablePresent, "Orders exceeding limit present for approval");
		}

	}

	public  static void  adminDenyOrderPresentAtOrderAwaitingApproval() throws Throwable {

		AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDERS_AWAITING_APPROVAL");

		String orderAwaitingApprovalTableRowsXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable");
		boolean isOrdersApprovalTablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + orderAwaitingApprovalTableRowsXpath, 20);

		if (isOrdersApprovalTablePresent) {
			Thread.sleep(3000);
			List<WebElement> orderNumberList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(orderAwaitingApprovalTableRowsXpath + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.OrderNumber")));
			for (int i = 1; i <= orderNumberList.size(); i++) {

				String orderNumber = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
						orderAwaitingApprovalTableRowsXpath + "[" + i + "]" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.OrderNumber")),
						"").getText();
				if (ConstantMain.PlacedOrderNumber.equals(orderNumber)) {
					Reporter.log("'Order awaiting approval' page-> Order Number-> " + ConstantMain.PlacedOrderNumber
							+ " present");

					OrderAwaitingApprovalPage.click_AwaitingApprovalDeny(i);
				}
			}
		} else {
			Assert.assertTrue(isOrdersApprovalTablePresent, "Orders exceeding limit present for approval");
		}

	}

	public  static void  handleOrderAwaitingApprovalPageOptions(ArrayList<String> subTCList, SoftAssert objSA,
			String strPageName, String strRoleName) throws ParseException {
		boolean isOrderNumberPresent = false;

		// ArrayList<String> subTCList = new ArrayList<String>();
		// SoftAssert objSA = new SoftAssert();
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.TableRow"), 15);

		switch (strPageName) {
		case "Awaiting Approval":
			OrderAwaitingApprovalPage.click_AwaitingApproval();
			break;

		case "Approved Orders":
			OrderAwaitingApprovalPage.click_ApprovedOrders();
			break;
		case "Denied Orders":
			OrderAwaitingApprovalPage.click_DeniedOrders();
			break;

		}

		Reporter.log("<----------- '" + strRoleName + "' Account--> '" + strPageName
				+ "' Page Searching order number-----> " + ConstantMain.PlacedOrderNumber);
		OrderAwaitingApprovalPage.enter_SearchTextField(ConstantMain.PlacedOrderNumber);

		OrderAwaitingApprovalPage.click_SearchIcon();

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.TableRow"), 15);

		List<WebElement> TableRowList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.TableRow")));

		for (int i = 1; i <= TableRowList.size(); i++) {
			String strOrderNumber = OrderAwaitingApprovalPage.get_TableOrderNumber(i).getText();

			if (strOrderNumber.equalsIgnoreCase(ConstantMain.PlacedOrderNumber)) {
				isOrderNumberPresent = true;
				break;
			}

		}

		// subTCList.add(strRoleName + " Account--> " + strSectionName + "
		// Section Order number--> "
		// + ConstantMain.PlacedOrderNumber + " present Status=> " +
		// isOrderNumberPresent);
		objSA.assertTrue(isOrderNumberPresent, strRoleName + " Account--> " + strPageName + " Section Order number--> "
				+ ConstantMain.PlacedOrderNumber + " present");
		isOrderNumberPresent = false;
	}

	public static HashMap<String, String> placeOrder(int iTestCaseRow) {

		boolean isUrlContainsTokenFailure = false;
		int loopCount = 1;
		String strTestCase = "";
		String userNameAdmin = "";
		String passwordAdmin = "";
		String userName = "";
		String password = "";
		String itemKeyList = "";
		// String zipcode = "";
		HashMap<String, String> UserDetails = new HashMap<String, String>();
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_TestCaseName);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userNameAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_UserNameAdmin_UAT_USA);
				passwordAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_PasswordAdmin_UAT_USA);

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_SearchKey_UAT_USA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantUserRoleOrderMgmt.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				userNameAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_UserNameAdmin_UAT_CANADA);
				passwordAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_PasswordAdmin_UAT_CANADA);
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_SearchKey_UAT_CANADA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantUserRoleOrderMgmt.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				userNameAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_UserNameAdmin_QA_USA);
				passwordAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_PasswordAdmin_QA_USA);
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_SearchKey_QA_USA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantUserRoleOrderMgmt.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				userNameAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_UserNameAdmin_QA_CANADA);
				passwordAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_PasswordAdmin_QA_CANADA);
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_SearchKey_QA_CANADA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantUserRoleOrderMgmt.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && !ConstantMain.Is_CA_Locale) {

				userNameAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_UserNameAdmin_PROD_USA);
				passwordAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_PasswordAdmin_PROD_USA);
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_UserName_PROD_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Password_PROD_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_SearchKey_PROD_USA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantUserRoleOrderMgmt.Col_Zip_PROD_USA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userNameAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_UserNameAdmin_PROD_CANADA);
				passwordAdmin = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_PasswordAdmin_PROD_CANADA);
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantUserRoleOrderMgmt.Col_SearchKey_PROD_CANADA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantUserRoleOrderMgmt.Col_Zip_PROD_CANADA);

			}
			UserDetails.put("userNameAdmin", userNameAdmin);
			UserDetails.put("passwordAdmin", passwordAdmin);
			UserDetails.put("userName", userName);
			UserDetails.put("password", password);
			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantUserRoleOrderMgmt.Col_CustomerType);

			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Thread.sleep(1000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(3000);
					isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();
				SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Thread.sleep(1000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				while (isUrlContainsTokenFailure && loopCount <= 5) {
					ViewCartPage.click_ViewShoppingCartCheckOutButton();

					Thread.sleep(3000);
					isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
							.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

					loopCount++;
				}

			}

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(1000);
			Reporter.log("Verifying Address as " + addressType);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"), 2);

			boolean isAddCardSectionExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
					2);
			System.out.println("isAddCardSectionExist => " + isAddCardSectionExist);
			if (isAddCardSectionExist) {

				CompleteOrderPage.click_AddCreditCardCloseButton();
			}

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);

			if (isNewAddressFirstNameTxtBoxVisible) {
				UserRoleVetificationAction.AddNewAddressDetails_NS24(iTestCaseRow, true);
			}
			Reporter.log("Verifying Payment Methods for " + paymentType);
			boolean isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
					1);
			isAddCardSectionExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
					5);

			System.out.println("isAddCardSectionExist => " + isAddCardSectionExist);
			String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

			if (isAddCardSectionExist) {

				UserRoleVetificationAction.AddCreditCard_NS24(iTestCaseRow, true, paymentType,
						inputRandomCardNoWithType);
			} else if (!isAddCardSectionExist && !isMainCVCExist) {
				CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				UserRoleVetificationAction.AddCreditCard_NS24(iTestCaseRow, true, paymentType,
						inputRandomCardNoWithType);
			}
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _12June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
		return UserDetails;
	}

	public  static void  verifyApprovedOrderOnApprovedOrderPageOrOrderHistoryPage(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_TestCaseName);
			boolean isTestCaseContainOrderHistory = strTestCase.toLowerCase().contains("OrderHistory".toLowerCase());
			boolean isTestCaseContainAdmin = strTestCase.toLowerCase().contains("Admin".toLowerCase());
			String customerType = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_CustomerType);

			HashMap<String, String> UserDetails = placeOrder(iTestCaseRow);

			String strAdminUserName = UserDetails.get("userNameAdmin");
			String strAdminPassword = UserDetails.get("passwordAdmin");
			String strUserName = UserDetails.get("userName");
			String strPassword = UserDetails.get("password");
			HomePage.click_GlobalLogo();
			Thread.sleep(4000);
			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			LoginGecWebPage.click_SignoutButton();

			Reporter.log("<-----------Login to 'Admin' account and approve the same order.---------->");
			LoginGecWebAction.completeSignIn(strAdminUserName, strAdminPassword);

			adminApproveOrderPresentAtOrderAwaitingApproval();
			if (isTestCaseContainAdmin) {

				handleOrderAwaitingApprovalPageOptions(subTCList, objSA, "Approved Orders", "Admin");
			} else {
				// HomePage.click_GlobalLogo();

				Thread.sleep(4000);
				LoginGecWebPage.hover_LoginMyAccountCommonButton();

				LoginGecWebPage.click_SignoutButton();

				Reporter.log("<------------Again Login to '" + customerType + "' account--------->");

				LoginGecWebAction.completeSignIn(strUserName, strPassword);

				if (isTestCaseContainOrderHistory) {
					AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDER_HISTORY");
					Reporter.log("<----------- " + customerType + " Account--> "
							+ "'Order history page' Searching order number-----> " + ConstantMain.PlacedOrderNumber);
					OrderHistorySearchAction.verifyOrderNumberAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);
				} else {
					AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDERS_AWAITING_APPROVAL");

					handleOrderAwaitingApprovalPageOptions(subTCList, objSA, "Approved Orders", customerType);

					// CommonMethods.subTestCaseStatusPrint(subTCList);
					objSA.assertAll();

				}

			}

		} catch (

		Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

	}

	public  static void  verifyDeniedOrderOnDeniedOrderPage(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_TestCaseName);
			boolean isTestCaseContainAdmin = strTestCase.toLowerCase().contains("Admin".toLowerCase());
			String customerType = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_CustomerType);

			HashMap<String, String> UserDetails = placeOrder(iTestCaseRow);

			String strAdminUserName = UserDetails.get("userNameAdmin");
			String strAdminPassword = UserDetails.get("passwordAdmin");
			String strUserName = UserDetails.get("userName");
			String strPassword = UserDetails.get("password");

			HomePage.click_GlobalLogo();
			Thread.sleep(2000);
			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			LoginGecWebPage.click_SignoutButton();

			Reporter.log("<-----------Login to 'Admin' account and denied the same order.---------->");
			LoginGecWebAction.completeSignIn(strAdminUserName, strAdminPassword);

			adminDenyOrderPresentAtOrderAwaitingApproval();
			if (isTestCaseContainAdmin) {
				handleOrderAwaitingApprovalPageOptions(subTCList, objSA, "Denied Orders", "Admin");
			} else {
				Thread.sleep(2000);
				LoginGecWebPage.hover_LoginMyAccountCommonButton();

				LoginGecWebPage.click_SignoutButton();

				Reporter.log("<------------Again Login to '" + customerType + "' account--------->");

				LoginGecWebAction.completeSignIn(strUserName, strPassword);

				AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDERS_AWAITING_APPROVAL");

				handleOrderAwaitingApprovalPageOptions(subTCList, objSA, "Denied Orders", customerType);

				// CommonMethods.subTestCaseStatusPrint(subTCList);
				objSA.assertAll();

			}

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

	}

	public  static void  verifyOrderAwiatingApprovalPage(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {

			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantUserRoleOrderMgmt.Col_TestCaseName);

			String customerType = ExcelUtils.getCellData(iTestCaseRow, ConstantUserRoleOrderMgmt.Col_CustomerType);

			placeOrder(iTestCaseRow);

			HomePage.click_GlobalLogo();
			Thread.sleep(3000);
			AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDERS_AWAITING_APPROVAL");

			handleOrderAwaitingApprovalPageOptions(subTCList, objSA, "Awaiting Approval", customerType);

			// CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

	}

	public  static void  placeOrderAndVerifyOrderAtOrderHistoryPage(int iTestCaseRow) throws Throwable {
		placeOrder(iTestCaseRow);
		HomePage.click_GlobalLogo();

		Thread.sleep(3000);
		AccountManagementAction.NavigateToAccountAdminPages("MYORDERS");
		Reporter.log("Verifying Order Number '" + ConstantMain.PlacedOrderNumber + "' at 'OrderHistory Page'");
		System.out.println("Verifying Order Number '" + ConstantMain.PlacedOrderNumber + "' at 'OrderHistory Page'");

		Thread.sleep(5000);

		OrderHistorySearchAction.verifyOrderNumberAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);
	}

}

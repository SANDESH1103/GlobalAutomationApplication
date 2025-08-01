package com.systemax.selenium.action;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.SetMultimap;
import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantPCS;
import com.systemax.selenium.page.AccountManagementPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.HomePage;

import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.OrderHistorySearchPage;
import com.systemax.selenium.page.PcsPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.WebDrFactory;

public class PcsAction extends BaseClass{

	/** The methodeName. */
	// private static String methodeName = "";
	private static final Logger log = LogManager.getLogger(PcsAction.class.getName());

	



	public  static void orderAwaitingApprovalPcsRelease(int iTestCaseRow) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();
		//
		// SoftAssert objSA = new SoftAssert();

		String strActionoption = PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown.Release");

		String strWebOrderStatus = PropertyLoader.getInstance()
				.getProperty("OrderHistory.OrderStatus.PCSReleaseItemStatus");
		// Map<String, String> paymentOrderNomap = LoginAtCheckOutAction
		// .placeorderWithdifferantPaymentMethods(iTestCaseRow);

		// String strOrderNumber = paymentOrderNomap
		// .get(PropertyLoader.getInstance().getProperty("PaymentMethodOpencredittext"));
		// String strorderNumbersList =
		//getInstance().getDriver().manage().getCookieNamed("transactions").toString();
		//
		//getInstance().getDriver().manage().addCookie(new Cookie("order",
		// strorderNumbersList
		// .substring((strorderNumbersList.indexOf("=") + 1),
		// strorderNumbersList.indexOf(";"))));

		getOrderNumFromExcelVerifyAwaitingApprovalPCS_N24(iTestCaseRow, strActionoption, "", "", strWebOrderStatus);

		// verifyPcsOrderAwaitingApproval(strOrderNumber, strActionoption, "",
		// "",
		// PropertyLoader.getInstance().getProperty("OrderHistory.OrderStatus.PCSReleaseItemStatus"));

		// CommonMethods.subTestCaseStatusPrint(subTCList);
		// objSA.assertAll();

	}

	public  static void orderAwaitingApprovalPcsCancel(int iTestCaseRow) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();
		//
		// SoftAssert objSA = new SoftAssert();
		String strActionoption = PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown.Cancel");
		String strStatusDropdownXpath = PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.CancelStatusdropdown");
		String strStatusReason = PropertyLoader.getInstance().getProperty(
				"Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Statusdropdown.CancelReason");
		String strWebOrderStatus = PropertyLoader.getInstance()
				.getProperty("OrderHistory.OrderStatus.PCSCancelItemStatus");

		getOrderNumFromExcelVerifyAwaitingApprovalPCS_N24(iTestCaseRow, strActionoption, strStatusDropdownXpath,
				strStatusReason, strWebOrderStatus);

		// Map<String, String> paymentOrderNomap = LoginAtCheckOutAction
		// .placeorderWithdifferantPaymentMethods(iTestCaseRow);
		//
		// String strOrderNumber = paymentOrderNomap
		// .get(PropertyLoader.getInstance().getProperty("PaymentMethodOpencredittext"));
		//
		// verifyPcsOrderAwaitingApproval(strOrderNumber, strActionoption,
		// strStatusDropdownXpath, strStatusReason,
		// PropertyLoader.getInstance().getProperty("OrderHistory.OrderStatus.PCSCancelItemStatus"));

		// CommonMethods.subTestCaseStatusPrint(subTCList);
		// objSA.assertAll();

	}

	public  static void orderAwaitingApprovalPcsHold(int iTestCaseRow) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();
		//
		// SoftAssert objSA = new SoftAssert();
		String strActionoption = PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown.Hold");
		String strStatusDropdownXpath = PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Statusdropdown");
		String strStatusReason = PropertyLoader.getInstance().getProperty(
				"Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Statusdropdown.HoldReason");

		String strWebOrderStatus = PropertyLoader.getInstance()
				.getProperty("OrderHistory.OrderStatus.PCSHoldItemStatus");

		getOrderNumFromExcelVerifyAwaitingApprovalPCS_N24(iTestCaseRow, strActionoption, strStatusDropdownXpath,
				strStatusReason, strWebOrderStatus);

		// Map<String, String> paymentOrderNomap = LoginAtCheckOutAction
		// .placeorderWithdifferantPaymentMethods(iTestCaseRow);
		//
		// String strOrderNumber = paymentOrderNomap
		// .get(PropertyLoader.getInstance().getProperty("PaymentMethodOpencredittext"));
		//
		// verifyPcsOrderAwaitingApproval(strOrderNumber, strActionoption,
		// strStatusDropdownXpath, strStatusReason,
		// PropertyLoader.getInstance().getProperty("OrderHistory.OrderStatus.PCSHoldItemStatus"));

		// CommonMethods.subTestCaseStatusPrint(subTCList);
		// objSA.assertAll();

	}

	public  static void orderAwaitingApprovalPcsSuspend(int iTestCaseRow) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();
		//
		// SoftAssert objSA = new SoftAssert();
		String strActionoption = PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown.Suspended");
		String strStatusDropdownXpath = PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Statusdropdown");
		String strStatusReason = PropertyLoader.getInstance().getProperty(
				"Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Statusdropdown.SuspendPONeededReason");

		String strWebOrderStatus = PropertyLoader.getInstance()
				.getProperty("OrderHistory.OrderStatus.PCSSuspendedItemStatus");
		getOrderNumFromExcelVerifyAwaitingApprovalPCS_N24(iTestCaseRow, strActionoption, strStatusDropdownXpath,
				strStatusReason, strWebOrderStatus);

		// Map<String, String> paymentOrderNomap = LoginAtCheckOutAction
		// .placeorderWithdifferantPaymentMethods(iTestCaseRow);
		//
		// String strOrderNumber = paymentOrderNomap
		// .get(PropertyLoader.getInstance().getProperty("PaymentMethodOpencredittext"));
		//
		// verifyPcsOrderAwaitingApproval(strOrderNumber, strActionoption,
		// strStatusDropdownXpath, strStatusReason,
		// PropertyLoader.getInstance().getProperty("OrderHistory.OrderStatus.PCSSuspendedItemStatus"));

		// CommonMethods.subTestCaseStatusPrint(subTCList);
		// objSA.assertAll();

	}

	public  static void verifyPcsOrderAwaitingApproval(String strOrderNumber, String strActionoption,
			String strStatusDropdownXpath, String strStatusReason, String strWebOrderStatus)
			throws InterruptedException, ParseException {
		// String[] orderNumberArray = {};
		int loopCount = 1;
		String pcsWindow = "";
		// String orderNumber = "";
		String parentWindow =getInstance().getDriver().getWindowHandle();

		System.out.println("parentWindow:- " + parentWindow);
		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		String childWindow =getInstance().getDriver().getWindowHandle();
		System.out.println("childWindow:- " + childWindow);
		getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("Pcsurl"));
		if (!ConstantMain.Is_CA_Locale) {
			PcsPage.enter_PcsUsername(PropertyLoader.getInstance().getProperty("PcsLoginpage.Login.Username"));
			PcsPage.enter_PcsPassword(PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.Password"));
		} else {
			PcsPage.enter_PcsUsername(PropertyLoader.getInstance().getProperty("PcsLoginpage.Login.Username"));
			PcsPage.enter_PcsPassword(PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.Password"));
		}
		PcsPage.click_Submit();
		Set<String> windowList =getInstance().getDriver().getWindowHandles();
		System.out.println(windowList.size());
		System.out.println(windowList);
		for (String string :getInstance().getDriver().getWindowHandles()) {
			System.out.println(string);
			if (!(string.equals(parentWindow) || string.equals(childWindow))) {

				getInstance().getDriver().switchTo().window(string);

				Thread.sleep(1000);
				boolean isPcsHomePagepresent =getInstance().getDriver().getTitle()
						.equals(PropertyLoader.getInstance().getProperty("PcshomepageTitle"));
				if (isPcsHomePagepresent) {
					pcsWindow =getInstance().getDriver().getWindowHandle();
					System.out.println("PcsWindow=> " + pcsWindow);
					break;
				}

			}
		}

		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));

		PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcsHomePage.OrderPendingCreditApprovalText"));

		PcsPage.click_OrderPendingCreditApproval();

		// strorderNumbersList=strorderNumbersList.replaceAll("[|]", ",");

		// orderNumberArray = strorderNumbersList.split("|");

		// for (int i = 0; i < orderNumberArray.length; i++) {
		// orderNumber = orderNumberArray[i];
		PcsPage.enter_SearchBy(strOrderNumber);

		PcsPage.click_OrderPendingCreditApprovalSubmit();

		boolean isOrderNumberPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Ordernumber"),
				20);
		// if (isOrderNumberPresent) {
		//
		// System.out.println("Order number present at pcs --> " +
		// orderNumberArray[i]);
		// break;
		// }

		// }

		while (!isOrderNumberPresent && loopCount <= 30) {

			PcsPage.enter_SearchBy(strOrderNumber);

			PcsPage.click_OrderPendingCreditApprovalSubmit();

			isOrderNumberPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Ordernumber"),
					50);

			Thread.sleep(5000);

			loopCount++;
		}

		if (!(PcsPage.get_OrderNumberElement().getText().equals(strOrderNumber))) {
			Assert.assertTrue(false, "Order number present on order pending credit approval");
		}

		Thread.sleep(4000);
		CommonMethods.waitTillElementIsVisibleByFluentWait(getInstance().getDriver(), PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown"), 60, 5);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown"),
				25);
		JavascriptExecutor js = (JavascriptExecutor)getInstance().getDriver();

		// WebElement Element =
		//getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
		// .getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Lastelement")));

		// This will scroll the page Horizontally till the element is found
		js.executeScript("arguments[0].scrollIntoView();", CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Lastelement")),
				""));

		Select select = new Select(CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown")),
				""));

		select.selectByVisibleText(strActionoption);

		Thread.sleep(1000);

		if (!(strStatusReason.isEmpty())) {

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strStatusDropdownXpath, 10);

			Select selectOpt = new Select(
					CommonMethods.getElement(getInstance().getDriver(), By.xpath(strStatusDropdownXpath), ""));

			// List<WebElement> statusReasonList = selectOpt.getOptions();
			//
			// int randomIndex = CommonMethods.getRandomInt(1,
			// statusReasonList.size());
			// try {
			// select.selectByIndex(randomIndex - 1);
			// } catch (Exception e) {
			//getInstance().getDriver().navigate().refresh();
			// Thread.sleep(5000);
			// select.selectByIndex(randomIndex - 1);
			// }

			selectOpt.selectByVisibleText(strStatusReason);
		}
		PcsPage.checkBox_OrderPendingCreditApprovalTableSelectAll();

		PcsPage.click_OrderPendingCreditApprovalTableSave();

		for (String string :getInstance().getDriver().getWindowHandles()) {
			System.out.println(string);
			if (string.equals(parentWindow)) {
				getInstance().getDriver().switchTo().window(string);
				break;
			}
		}

		HomePage.click_GlobalLogo();

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();

		OrderHistorySearchAction.verifyOrderStatuschangeAtOrderHistoryPage(strOrderNumber, strWebOrderStatus);

	}

	public  static void getOrderNumFromExcelVerifyAwaitingApprovalPCS(int iTestCaseRow, String strActionoption,
			String strStatusDropdownXpath, String strStatusReason, String strWebOrderStatus)
			throws Throwable, FileNotFoundException, IOException, ParseException, InterruptedException {
		String strOrderNumber = "";
		String strPcsUserName = "";
		String strPcsPassword = "";
		boolean isOrderNumberPresent = false;

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			strPcsUserName = PropertyLoader.getInstance().getProperty("PcsLoginpage.Login.Username");
			strPcsPassword = PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.Password");

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			strPcsUserName = PropertyLoader.getInstance().getProperty("PcsLoginpage.Login.CAUsername");
			strPcsPassword = PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.CAPassword");
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		String parentWindow =getInstance().getDriver().getWindowHandle();

		System.out.println("parentWindow:- " + parentWindow);

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		String childWindow =getInstance().getDriver().getWindowHandle();
		System.out.println("childWindow:- " + childWindow);
		getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("Pcsurl"));

		PcsPage.enter_PcsUsername(strPcsUserName);
		PcsPage.enter_PcsPassword(strPcsPassword);

		PcsPage.click_Submit();

		Set<String> windowList =getInstance().getDriver().getWindowHandles();

		System.out.println("windowList----> " + windowList);
		for (String string :getInstance().getDriver().getWindowHandles()) {
			System.out.println(string);
			if (!(string.equals(parentWindow) || string.equals(childWindow))) {

				getInstance().getDriver().switchTo().window(string);

				Thread.sleep(5000);
				boolean isPcsHomePagepresent =getInstance().getDriver().getTitle()
						.equals(PropertyLoader.getInstance().getProperty("PcshomepageTitle"));
				if (isPcsHomePagepresent) {
					String pcsWindow =getInstance().getDriver().getWindowHandle();
					System.out.println("PcsWindow=> " + pcsWindow);
					break;
				}

			}
		}

		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));
		Thread.sleep(5000);
		PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcsHomePage.OrderPendingCreditApprovalText"));

		PcsPage.click_OrderPendingCreditApproval();

		ArrayList<String> openCreditOrderNumberList = ExcelUtils.getOrderNumberFromExcel(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.PaymentType"));

		System.out.println("openCreditOrderNumberList-----> " + openCreditOrderNumberList);

		for (int i = 0; i < openCreditOrderNumberList.size(); i++) {
			strOrderNumber = openCreditOrderNumberList.get(i);
			PcsPage.enter_SearchBy(strOrderNumber);

			PcsPage.click_OrderPendingCreditApprovalSubmit();

			isOrderNumberPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Ordernumber"),
					10);
			if (isOrderNumberPresent) {

				break;
			}

		}

		Assert.assertTrue(isOrderNumberPresent, "Order number present for credit approval");

		Thread.sleep(4000);
		CommonMethods.waitTillElementIsVisibleByFluentWait(getInstance().getDriver(), PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown"), 60, 5);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown"),
				25);
		JavascriptExecutor js = (JavascriptExecutor)getInstance().getDriver();

		js.executeScript("arguments[0].scrollIntoView();", CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Lastelement")),
				""));

		Select select = new Select(CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown")),
				""));

		select.selectByVisibleText(strActionoption);

		Thread.sleep(5000);

		if (!(strStatusReason.isEmpty())) {

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strStatusDropdownXpath, 10);

			Select selectOpt = new Select(
					CommonMethods.getElement(getInstance().getDriver(), By.xpath(strStatusDropdownXpath), ""));

			// List<WebElement> statusReasonList = selectOpt.getOptions();
			//
			// int randomIndex = CommonMethods.getRandomInt(1,
			// statusReasonList.size() - 1);
			// try {
			// select.selectByIndex(randomIndex);
			// } catch (Exception e) {
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" + strStatusDropdownXpath, 10);
			// statusReasonList.clear();
			// Select selectOpt1 = new Select(
			// CommonMethods.getElement(getInstance().getDriver(),
			// By.xpath(strStatusDropdownXpath), ""));
			//
			// statusReasonList = selectOpt1.getOptions();
			//
			// randomIndex = CommonMethods.getRandomInt(1,
			// statusReasonList.size() - 1);
			// select.selectByIndex(randomIndex);
			//
			// }

			selectOpt.selectByVisibleText(strStatusReason);
		}
		PcsPage.checkBox_OrderPendingCreditApprovalTableSelectAll();

		PcsPage.click_OrderPendingCreditApprovalTableSave();

		Thread.sleep(2000);
		System.out
				.println("PCS--> Order pending credit approval--> Order number--> " + strOrderNumber + "status change");
		for (String string :getInstance().getDriver().getWindowHandles()) {
			System.out.println(string);
			if (string.equals(parentWindow)) {
				getInstance().getDriver().switchTo().window(string);
				break;
			}
		}

		if (ConstantMain.Is_CA_Locale) {
			CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		}
		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();

		OrderHistorySearchAction.verifyOrderStatuschangeAtOrderHistoryPage(strOrderNumber, strWebOrderStatus);
	}

	public  static void getOrderNumFromExcelVerifyAwaitingApprovalPCS_N24(int iTestCaseRow, String strActionoption,
			String strStatusDropdownXpath, String strStatusReason, String strWebOrderStatus)
			throws Throwable, FileNotFoundException, IOException, ParseException, InterruptedException {
		String strOrderNumber = "";
		String strOrderHistoryPageOrderNo = "";

		boolean isOrderNumberPresent = false;
		String itemOrderStatus = "";
		boolean isOrderStatusChange = false;
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_USA);
		String strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_USA);
		String strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_USA);

		String strProductTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath");

		String strOrderStatusXpath = PropertyLoader.getInstance().getProperty("OrderHistory.Productorderstatus");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_USA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_USA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_CANADA);

			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_CANADA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_USA);

			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_USA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_CANADA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_CANADA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_CANADA);

			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_CANADA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_CANADA);

		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		String parentWindow =getInstance().getDriver().getWindowHandle();

		System.out.println("parentWindow:- " + parentWindow);

		pcsLoginToPcsHomePageRedirectionFlow(strPcsUserName, strPcsPassword, parentWindow);
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));
		Thread.sleep(5000);
		PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcsHomePage.OrderPendingCreditApprovalText"));

		PcsPage.click_OrderPendingCreditApproval();

		ArrayList<String> openCreditOrderNumberList = ExcelUtils.getOrderNumberFromExcel_N24(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.PaymentType"));

		System.out.println("openCreditOrderNumberList-----> " + openCreditOrderNumberList);
		int opencreditOrderNumberCount = openCreditOrderNumberList.size();
		for (int i = 0; i < opencreditOrderNumberCount; i++) {
			strOrderNumber = openCreditOrderNumberList.get(i);
			PcsPage.enter_SearchBy(strOrderNumber);

			PcsPage.click_OrderPendingCreditApprovalSubmit();
			Thread.sleep(2000);
			isOrderNumberPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Ordernumber"),
					20);
			if (isOrderNumberPresent) {

				break;
			}

		}

		Assert.assertTrue(isOrderNumberPresent, "Order number present for credit approval");
		Thread.sleep(4000);
		CommonMethods.waitTillElementIsVisibleByFluentWait(getInstance().getDriver(), PropertyLoader.getInstance()
				.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown"), 120, 5);
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" + PropertyLoader.getInstance()
		// .getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown"),
		// 25);
		JavascriptExecutor js = (JavascriptExecutor)getInstance().getDriver();

		js.executeScript("arguments[0].scrollIntoView();", CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Lastelement")),
				""));

		Select select = new Select(CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Actiondropdown")),
				""));

		select.selectByVisibleText(strActionoption);

		Thread.sleep(5000);

		if (!(strStatusReason.isEmpty())) {

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strStatusDropdownXpath, 10);

			Select selectOpt = new Select(
					CommonMethods.getElement(getInstance().getDriver(), By.xpath(strStatusDropdownXpath), ""));

			// List<WebElement> statusReasonList = selectOpt.getOptions();
			//
			// int randomIndex = CommonMethods.getRandomInt(1,
			// statusReasonList.size() - 1);
			// try {
			// select.selectByIndex(randomIndex);
			// } catch (Exception e) {
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" + strStatusDropdownXpath, 10);
			// statusReasonList.clear();
			// Select selectOpt1 = new Select(
			// CommonMethods.getElement(getInstance().getDriver(),
			// By.xpath(strStatusDropdownXpath), ""));
			//
			// statusReasonList = selectOpt1.getOptions();
			//
			// randomIndex = CommonMethods.getRandomInt(1,
			// statusReasonList.size() - 1);
			// select.selectByIndex(randomIndex);
			//
			// }
			try {
				selectOpt.selectByVisibleText(strStatusReason);
			} catch (Exception e) {
				System.out.println("Option not present");
			}
		}
		PcsPage.checkBox_OrderPendingCreditApprovalTableSelectAll();

		PcsPage.click_OrderPendingCreditApprovalTableSave();

		Thread.sleep(2000);
		System.out.println(
				"PCS--> Order pending credit approval--> Order number--> " + strOrderNumber + " status change");
		for (String string :getInstance().getDriver().getWindowHandles()) {
			System.out.println(string);
			if (string.equals(parentWindow)) {
				getInstance().getDriver().switchTo().window(string);
				break;
			}
		}

		if (ConstantMain.Is_CA_Locale) {
			CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		}
		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();
		Thread.sleep(3000);
		OrderHistorySearchPage.enter_SearchValue(strOrderNumber);
		OrderHistorySearchPage.click_SearchIcon();
		try {
			strOrderHistoryPageOrderNo = OrderHistorySearchPage.get_OrderNumberElement(1).getText();
			System.out.println("strOrderHistoryPageOrderNo--> " + strOrderHistoryPageOrderNo);
			String strOrderProductItemKey = OrderHistorySearchPage.get_OrderItemKey(1).getText();
			System.out.println("strOrderProductItemKey--> " + strOrderProductItemKey);

		} catch (Exception e) {
			System.out.println("Order number is not present");

		}
		isOrderNumberPresent = strOrderNumber.equals(strOrderHistoryPageOrderNo);

		itemOrderStatus = OrderHistorySearchPage.get_OrderStatus(1, strProductTileXpath, strOrderStatusXpath).getText()
				.trim();

		isOrderStatusChange = CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim()
				.contains(CommonMethods.getStringTrimmingSpaces(strWebOrderStatus).toLowerCase().trim());

		System.out.println("Post Validation=> 'Order History Page'-> 'Order Number'-> " + strOrderHistoryPageOrderNo
				+ " 'Order Status'->" + itemOrderStatus);

		Reporter.log("Post Validation=> 'Order History Page'-> 'Order Number'-> " + strOrderHistoryPageOrderNo
				+ " 'Order Status'-> " + itemOrderStatus);
		Assert.assertTrue(isOrderStatusChange, "'Order History Page'-> 'Order Number'-> " + strOrderHistoryPageOrderNo
				+ " 'Order Status'-> " + itemOrderStatus + " changed");

		// OrderHistorySearchAction.verifyOrderStatuschangeAtOrderHistoryPage(strOrderNumber,
		// strWebOrderStatus);
	}

	public static  String pcsLoginToPcsHomePageRedirectionFlow(String strPcsUserName, String strPcsPassword,
			String webWindow) throws InterruptedException {
		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		String pcsLoginWindow =getInstance().getDriver().getWindowHandle();
		System.out.println("pcsLoginWindow:- " + pcsLoginWindow);
		if (ConstantMain.Is_UAT_Environment) {
			getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("Pcsurl"));
		} else if (ConstantMain.Is_QA_Environment) {
			getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("QAPcsurl"));
		}
		PcsPage.enter_PcsUsername(strPcsUserName);
		PcsPage.enter_PcsPassword(strPcsPassword);

		PcsPage.click_Submit();

		Set<String> windowList =getInstance().getDriver().getWindowHandles();

		System.out.println("windowList----> " + windowList);
		for (String string : windowList) {
			System.out.println(string);
			if (!(string.equals(webWindow) || string.equals(pcsLoginWindow))) {

				getInstance().getDriver().switchTo().window(string);

				Thread.sleep(5000);
				boolean isPcsHomePagepresent =getInstance().getDriver().getTitle()
						.equals(PropertyLoader.getInstance().getProperty("PcshomepageTitle"));
				if (isPcsHomePagepresent) {

					break;
				}

			}
		}
		return pcsLoginWindow;
	}

	@SuppressWarnings("unused")
	public  static void verifySpecialQuoteFunctionality(int iTestCaseRow) throws Throwable {
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CompanyName);
		String strStreet2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address2);
		String strPhone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_PhoneNumber);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_LastName);
		String strPcsUserName = "";
		String strPcsPassword = "";
		String strAccountKey = "";
		String strDistributorVendorKey = "";
		String strManufacturerVendorKey = "";
		String strPostalCode = "";
		String strQuoteCnfmtionPageQuoteNo = "";
		String strStreet1 = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingAddress.Street1");
		String strDescribtion = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.DescriptionText");
		String strCategorey = "";
		String strUnitCost = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitCostText");

		String strLeadTimeDays = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.LeadTimeDaysText");
		String strSpecialNote = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.SpecialNoteText");

		String strLinesQty = PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesQty");
		String strFirstName = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingAddress.ContactDetails.FirstName");

		String strQuoteApprovalPcsUserName = "";
		int ramdomIndex = 0;
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			strPcsUserName = PropertyLoader.getInstance().getProperty("Pcs.SpecialQuote.USAUserName");
			strPcsPassword = PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.Password");

			strAccountKey = PropertyLoader.getInstance().getProperty("Pcs.SpecialQuote.USAAccountKey");
			strQuoteApprovalPcsUserName = PropertyLoader.getInstance()
					.getProperty("Pcs.SpecialQuote.QuoteApprovalUSAUserName");
			strDistributorVendorKey = PropertyLoader.getInstance()
					.getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistributerVendorKeyText");
			strManufacturerVendorKey = PropertyLoader.getInstance()
					.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeyText");
			strCategorey = PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CategoryText");
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			strPcsUserName = PropertyLoader.getInstance().getProperty("Pcs.SpecialQuote.CAUserName");

			strQuoteApprovalPcsUserName = PropertyLoader.getInstance()
					.getProperty("Pcs.SpecialQuote.QuoteApprovalCAUserName");
			strPcsPassword = PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.CAPassword");
			strAccountKey = PropertyLoader.getInstance().getProperty("Pcs.SpecialQuote.CAccountKey");
			strDistributorVendorKey = PropertyLoader.getInstance()
					.getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistributerVendorKeyText");
			strManufacturerVendorKey = PropertyLoader.getInstance()
					.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeyText");
			strCategorey = PropertyLoader.getInstance()
					.getProperty("Pcs.QuoteSection.CreateSpecialQuote.CACategoryText");
			strPostalCode = PropertyLoader.getInstance().getProperty(
					"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.CAPostalCode");
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		String webWindow =getInstance().getDriver().getWindowHandle();
		System.out.println("webWindow:- " + webWindow);
		String pcsLoginWindow = pcsLoginToPcsHomePageRedirectionFlow(strPcsUserName, strPcsPassword,
				webWindow);
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcs.HeaderFrameName"));
		PcsPage.click_HeaderQuoteLink();

		getInstance().getDriver().switchTo().defaultContent();
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));

		PcsPage.enter_QuoteSectionAccountNumber(strAccountKey);
		PcsPage.click_QuoteSectionSearchIcon();
		PcsPage.click_QuoteSectionCreateSpecialLink();
		PcsPage.enter_CreateSpecialDistributerVendorKey(strDistributorVendorKey);
		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistrbuterVenderKeySuggetionList"),
						100);
		List<WebElement> distributerVendorKeySuggetionList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistrbuterVenderKeySuggetionList")));

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), distributerVendorKeySuggetionList.get(0));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), distributerVendorKeySuggetionList.get(0));
		distributerVendorKeySuggetionList.get(0).click();

		PcsPage.enter_CreateSpecialManufacturerVendorKey(strManufacturerVendorKey);

		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeySuggetionList"),
						700);
		List<WebElement> manufacturerVendorKeySuggetionList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeySuggetionList")));

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), manufacturerVendorKeySuggetionList.get(0));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), manufacturerVendorKeySuggetionList.get(0));
		manufacturerVendorKeySuggetionList.get(0).click();

		PcsPage.enter_CreateSpecialDistributerPart(CommonMethods.getPlaneRandomNumber(5));

		PcsPage.enter_CreateSpecialManufacturerPart(CommonMethods.getPlaneRandomNumber(5));
		PcsPage.enter_CreateSpecialDescription("This is test special quote");
		PcsPage.click_CreateSpecialWebPrimeDropdown();

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WebPrimelist"),
				50);
		List<WebElement> webPrimeList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WebPrimelist")));

		ramdomIndex = CommonMethods.getRandomInt(0, webPrimeList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), webPrimeList.get(ramdomIndex));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), webPrimeList.get(ramdomIndex));

		webPrimeList.get(ramdomIndex).click();

		PcsPage.enter_CreateSpecialCategory(strCategorey);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CategorySuggetionList"),
				50);
		List<WebElement> categorySugguestionList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CategorySuggetionList")));

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), categorySugguestionList.get(0));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), categorySugguestionList.get(0));
		categorySugguestionList.get(0).click();

		PcsPage.click_CreateSpecialCountryDropdown();
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CountryList"),
				50);
		List<WebElement> countryList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CountryList")));

		ramdomIndex = CommonMethods.getRandomInt(0, countryList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), countryList.get(ramdomIndex));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), countryList.get(ramdomIndex));

		countryList.get(ramdomIndex).click();

		PcsPage.enter_CreateSpecialUnitCost(strUnitCost);

		PcsPage.click_CreateSpecialUnitOfMeasureDropdown();

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitOfMeasureList"),
				50);
		List<WebElement> unitOfMeasuresList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitOfMeasureList")));

		ramdomIndex = CommonMethods.getRandomInt(0, unitOfMeasuresList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), unitOfMeasuresList.get(ramdomIndex));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), unitOfMeasuresList.get(ramdomIndex));

		unitOfMeasuresList.get(ramdomIndex).click();

		PcsPage.enter_CreateSpecialWeight(CommonMethods.getPlaneRandomNumber(2));
		PcsPage.enter_CreateSpecialLeadTimeDays(strLeadTimeDays);

		PcsPage.enter_CreateSpecialSpecialNote(strSpecialNote);

		PcsPage.enter_CreateSpecialHTSCode(CommonMethods.getPlaneRandomNumber(5));

		PcsPage.enter_CreateSpecialLength(CommonMethods.getPlaneRandomNumber(2));

		PcsPage.enter_CreateSpecialWidth(CommonMethods.getPlaneRandomNumber(2));

		PcsPage.enter_CreateSpecialHeight(CommonMethods.getPlaneRandomNumber(2));
		PcsPage.click_CreateSpecialSaveButton();
		PcsPage.enter_LinesQty(strLinesQty);

		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.SourcesRadioButtonList"),
						50);
		List<WebElement> sourcesRadioButtonList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.SourcesRadioButtonList")));

		ramdomIndex = CommonMethods.getRandomInt(0, sourcesRadioButtonList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), sourcesRadioButtonList.get(ramdomIndex));
		sourcesRadioButtonList.get(ramdomIndex).click();
		PcsPage.click_LinesAddButton();

		PcsPage.click_AddressInfoProgramSources();

		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSourcesCheckboxList"),
						50);
		List<WebElement> programSourcesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSourcesCheckboxList")));

		ramdomIndex = CommonMethods.getRandomInt(0, programSourcesList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), programSourcesList.get(ramdomIndex));
		programSourcesList.get(ramdomIndex).click();

		Select selectQuotesType = new Select(CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.QuotesTypes")),
				"Quotestypedropdown"));

		selectQuotesType.selectByIndex(1);
		PcsPage.click_AddressInfoProceedButton();

		// PcsPage.click_ShippingInfoExistingButton();

		PcsPage.click_ShippingInfoNewButton();

		PcsPage.enter_ContactDetailsFirstName(strFirstName);

		PcsPage.enter_ContactDetailsLastName(strLastName);

		PcsPage.enter_CompanyDetailsCompanyName(strCompanyName);

		PcsPage.enter_ShippingAddressStreet1(strStreet1);

		List<WebElement> shippingAddressSuggestionList;

		if (!ConstantMain.Is_CA_Locale) {
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList"),
					50);
			shippingAddressSuggestionList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList")));
			ramdomIndex = CommonMethods.getRandomInt(0, shippingAddressSuggestionList.size() - 1);
			Thread.sleep(1000);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					shippingAddressSuggestionList.get(ramdomIndex));
			Thread.sleep(1000);
			shippingAddressSuggestionList.get(ramdomIndex).click();
			Thread.sleep(1000);
		}
		PcsPage.enter_ShippingAddressStreet2(strStreet2);
		if (ConstantMain.Is_CA_Locale) {
			PcsPage.enter_ShippingAddressPostalCode(strPostalCode);
		}
		PcsPage.enter_ShippingAddressPhone(CommonMethods.getPlaneRandomNumber(10));
		PcsPage.enter_ShippingAddressEmail(userName);
		PcsPage.click_ShippingInfoProceed();

		boolean isValidationErrorAlertPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ValidationErrorAlert"),
				10);
		if (isValidationErrorAlertPresent) {
			PcsPage.click_ValidationErrorAlertOk();
			PcsPage.enter_ShippingAddressEmail(userName);
			PcsPage.enter_BillingAddressEmail(userName);
			PcsPage.enter_BillingAddressPhone(CommonMethods.getPlaneRandomNumber(10));
			PcsPage.click_ShippingInfoProceed();

			PcsPage.enter_ShippingAddressStreet1(strStreet1);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList"),
					50);
			shippingAddressSuggestionList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList")));

			ramdomIndex = CommonMethods.getRandomInt(0, shippingAddressSuggestionList.size() - 1);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					shippingAddressSuggestionList.get(ramdomIndex));
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					shippingAddressSuggestionList.get(ramdomIndex));

			shippingAddressSuggestionList.get(ramdomIndex).click();
		}
		if (!ConstantMain.Is_CA_Locale) {
			PcsPage.click_ShippingInfoProceed();
			PcsPage.click_SelectAddressKeepIt();
		}
		PcsPage.click_ShippingProceed();
		PcsPage.click_SummeryCreateQuote();
		if (!ConstantMain.Is_CA_Locale) {
			strQuoteCnfmtionPageQuoteNo = PcsPage.get_QuoteConformationSectionQuoteNumber().getText();
		} else {
			strQuoteCnfmtionPageQuoteNo = String
					.valueOf(CommonMethods.getNumericValue(PcsPage.get_QuoteConfmtionSectionQuoteMsg().getText()));
		}
		Reporter.log("Pcs-> Special quote Quote conformation section-> Quote-> " + strQuoteCnfmtionPageQuoteNo);
		System.out.println("Pcs-> Special quote Quote conformation section-> Quote-> " + strQuoteCnfmtionPageQuoteNo);

		getInstance().getDriver().switchTo().defaultContent();
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcs.HeaderFrameName"));
		PcsPage.click_GlobalLogo();
		PcsPage.click_Logoff();
		getInstance().getDriver().switchTo().window(pcsLoginWindow);

		PcsPage.enter_PcsUsername(strQuoteApprovalPcsUserName);

		PcsPage.enter_PcsPassword(strPcsPassword);

		PcsPage.click_Submit();

		Set<String> windowList =getInstance().getDriver().getWindowHandles();

		System.out.println("windowList----> " + windowList);
		for (String string : windowList) {
			System.out.println(string);
			if (!(string.equals(webWindow) || string.equals(pcsLoginWindow))) {

				getInstance().getDriver().switchTo().window(string);

				Thread.sleep(1000);
				boolean isPcsHomePagepresent =getInstance().getDriver().getTitle()
						.equals(PropertyLoader.getInstance().getProperty("PcshomepageTitle"));
				if (isPcsHomePagepresent) {

					break;
				}

			}
		}
		Thread.sleep(5000);
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));

		PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcsHomePage.QuoteApprovalText"));

		PcsPage.click_QuoteApprovalLink();

		PcsPage.enter_QuoteApprovalSearchQuote(strQuoteCnfmtionPageQuoteNo);

		PcsPage.checkBox_QuoteApprovalActionsApprove();
		PcsPage.click_QuoteApprovalSave();
		Thread.sleep(4000);
		getInstance().getDriver().switchTo().alert().accept();

		getInstance().getDriver().switchTo().window(webWindow);

		AccountManagementAction.NavigateToAccountAdminPages("QUOTES");

		AccountManagementAction
				.verifyQuoteNoAtQuoteRetrievePageAndSelect(Integer.parseInt(strQuoteCnfmtionPageQuoteNo));

		Reporter.log("'Quote details page'->Special quote msg displayed at web-> "
				+ CompleteOrderPage.get_QuoteDetailsPageSpecialQuoteMsg().getText());

		boolean isQuoteDetailsPageCheckoutButtonEnabled = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteDetailsPage.CheckOut.Button.Xpath")), "")
				.isEnabled();

		Assert.assertFalse(isQuoteDetailsPageCheckoutButtonEnabled,
				"'Quote details page'-> Special quote-> checkout button enabled. ");
	}

	public  static void verifySpecialQuoteFunctionality_N24(int iTestCaseRow) throws Throwable {
		int ramdomIndex = 0;
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_USA);
		// String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantPCS.Col_SearchKey_PROD_USA);
		String strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_USA);
		String strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_USA);
		String strQuoteApprovalPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantPCS.Col_PCS_QuoteApproval_UserName_PROD_USA);
		String strQuoteApprovalPcsUserPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantPCS.Col_PCS_QuoteApproval_Password_PROD_USA);
		String strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_PROD_USA);
		String strDistributorVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantPCS.Col_DistributorVendorKey_PROD_USA);
		String strManufacturerVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantPCS.Col_ManufacturerVendorKey_PROD_USA);
		String strCategorey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Categorey_PROD_USA);
		String strPostalCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_PROD_USA);
		// String strPcsUserName =;
		// String strPcsPassword =
		// String strAccountKey =
		// String strDistributorVendorKey =
		// String strManufacturerVendorKey =

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_USA);
			// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantPCS.Col_SearchKey_UAT_USA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_USA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_USA);
			strQuoteApprovalPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_UserName_UAT_USA);
			strQuoteApprovalPcsUserPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_Password_UAT_USA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_UAT_USA);
			strDistributorVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_DistributorVendorKey_UAT_USA);
			strManufacturerVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_ManufacturerVendorKey_UAT_USA);
			strCategorey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Categorey_UAT_USA);
			strPostalCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_CANADA);
			// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantPCS.Col_SearchKey_UAT_CANADA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_CANADA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_CANADA);
			strQuoteApprovalPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_UserName_UAT_CANADA);
			strQuoteApprovalPcsUserPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_Password_UAT_CANADA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_UAT_CANADA);
			strDistributorVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_DistributorVendorKey_UAT_CANADA);
			strManufacturerVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_ManufacturerVendorKey_UAT_CANADA);
			strCategorey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Categorey_UAT_CANADA);
			strPostalCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_USA);
			// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantPCS.Col_SearchKey_QA_USA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_USA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_USA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_QA_USA);
			strQuoteApprovalPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_UserName_QA_USA);
			strQuoteApprovalPcsUserPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_Password_QA_USA);
			strDistributorVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_DistributorVendorKey_QA_USA);
			strManufacturerVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_ManufacturerVendorKey_QA_USA);
			strCategorey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Categorey_QA_USA);
			strPostalCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_CANADA);
			// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantPCS.Col_SearchKey_QA_CANADA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_CANADA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_CANADA);
			strQuoteApprovalPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_UserName_QA_CANADA);
			strQuoteApprovalPcsUserPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_Password_QA_CANADA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_QA_CANADA);
			strDistributorVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_DistributorVendorKey_QA_CANADA);
			strManufacturerVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_ManufacturerVendorKey_QA_CANADA);
			strCategorey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Categorey_QA_CANADA);
			strPostalCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_CANADA);
			// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantPCS.Col_SearchKey_PROD_CANADA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_CANADA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_CANADA);
			strQuoteApprovalPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_UserName_PROD_CANADA);
			strQuoteApprovalPcsUserPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_PCS_QuoteApproval_Password_PROD_CANADA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_PROD_CANADA);
			strDistributorVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_DistributorVendorKey_PROD_CANADA);
			strManufacturerVendorKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantPCS.Col_ManufacturerVendorKey_PROD_CANADA);
			strCategorey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Categorey_PROD_CANADA);
			strPostalCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_PROD_CANADA);

		}
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_FirstName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_CompanyName);
		String strStreet1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Address1);
		String strStreet2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Address2);
		String strPhone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PhoneNumber);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_LastName);
		String strUnitCost = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UnitCost);
		String strLeadTimeDays = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_LeadTimeDays);
		String strLinesQty = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Qty);
		String strSpecialNote = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SpecialNote);
		String strQuoteCnfmtionPageQuoteNo = "";

		// String strDescribtion = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.DescriptionText");
		// String strCategorey = "";
		// String strUnitCost = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitCostText");
		//
		// String strLeadTimeDays = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.LeadTimeDaysText");
		// String strSpecialNote = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.SpecialNoteText");

		// String strLinesQty =
		// PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesQty");
		// String strFirstName = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingAddress.ContactDetails.FirstName");

		// String strQuoteApprovalPcsUserName = "";

		// if (!ConstantMain.Is_CA_Locale) {
		// userName = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_UserName_QA);
		// password = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_Password_QA);
		// strPcsUserName =
		// PropertyLoader.getInstance().getProperty("Pcs.SpecialQuote.USAUserName");
		// strPcsPassword =
		// PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.Password");
		//
		// strAccountKey =
		// PropertyLoader.getInstance().getProperty("Pcs.SpecialQuote.USAAccountKey");
		// strQuoteApprovalPcsUserName = PropertyLoader.getInstance()
		// .getProperty("Pcs.SpecialQuote.QuoteApprovalUSAUserName");
		// strDistributorVendorKey = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistributerVendorKeyText");
		// strManufacturerVendorKey = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeyText");
		// strCategorey =
		// PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CategoryText");
		// } else {
		// userName = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_UserName_QA_CA);
		// password = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_Password_QA_CA);
		// strPcsUserName =
		// PropertyLoader.getInstance().getProperty("Pcs.SpecialQuote.CAUserName");
		//
		// strQuoteApprovalPcsUserName = PropertyLoader.getInstance()
		// .getProperty("Pcs.SpecialQuote.QuoteApprovalCAUserName");
		// strPcsPassword =
		// PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.CAPassword");
		// strAccountKey =
		// PropertyLoader.getInstance().getProperty("Pcs.SpecialQuote.CAccountKey");
		// strDistributorVendorKey = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistributerVendorKeyText");
		// strManufacturerVendorKey = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeyText");
		// strCategorey = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.CreateSpecialQuote.CACategoryText");
		// strPostalCode = PropertyLoader.getInstance().getProperty(
		// "Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.CAPostalCode");
		// }

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		String webWindow =getInstance().getDriver().getWindowHandle();
		System.out.println("webWindow:- " + webWindow);
		String pcsLoginWindow = pcsLoginToPcsHomePageRedirectionFlow(strPcsUserName, strPcsPassword,
				webWindow);
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcs.HeaderFrameName"));
		PcsPage.click_HeaderQuoteLink();

		getInstance().getDriver().switchTo().defaultContent();
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));

		PcsPage.enter_QuoteSectionAccountNumber(strAccountKey);
		PcsPage.click_QuoteSectionSearchIcon();
		PcsPage.click_QuoteSectionCreateSpecialLink();
		PcsPage.enter_CreateSpecialDistributerVendorKey(strDistributorVendorKey);
		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistrbuterVenderKeySuggetionList"),
						100);
		List<WebElement> distributerVendorKeySuggetionList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistrbuterVenderKeySuggetionList")));

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), distributerVendorKeySuggetionList.get(0));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), distributerVendorKeySuggetionList.get(0));
		distributerVendorKeySuggetionList.get(0).click();

		PcsPage.enter_CreateSpecialManufacturerVendorKey(strManufacturerVendorKey);

		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeySuggetionList"),
						700);
		List<WebElement> manufacturerVendorKeySuggetionList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeySuggetionList")));

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), manufacturerVendorKeySuggetionList.get(0));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), manufacturerVendorKeySuggetionList.get(0));
		manufacturerVendorKeySuggetionList.get(0).click();

		PcsPage.enter_CreateSpecialDistributerPart(CommonMethods.getPlaneRandomNumber(5));

		PcsPage.enter_CreateSpecialManufacturerPart(CommonMethods.getPlaneRandomNumber(5));
		// PcsPage.enter_CreateSpecialDescription("This is test special quote");
		PcsPage.enter_CreateSpecialDescription(strSpecialNote);
		PcsPage.click_CreateSpecialWebPrimeDropdown();

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WebPrimelist"),
				50);
		List<WebElement> webPrimeList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WebPrimelist")));

		ramdomIndex = CommonMethods.getRandomInt(0, webPrimeList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), webPrimeList.get(ramdomIndex));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), webPrimeList.get(ramdomIndex));

		webPrimeList.get(ramdomIndex).click();

		PcsPage.enter_CreateSpecialCategory(strCategorey);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CategorySuggetionList"),
				50);
		List<WebElement> categorySugguestionList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CategorySuggetionList")));

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), categorySugguestionList.get(0));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), categorySugguestionList.get(0));
		categorySugguestionList.get(0).click();

		PcsPage.click_CreateSpecialCountryDropdown();
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CountryList"),
				50);
		List<WebElement> countryList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CountryList")));

		ramdomIndex = CommonMethods.getRandomInt(0, countryList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), countryList.get(ramdomIndex));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), countryList.get(ramdomIndex));

		countryList.get(ramdomIndex).click();

		PcsPage.enter_CreateSpecialUnitCost(strUnitCost);

		PcsPage.click_CreateSpecialUnitOfMeasureDropdown();

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitOfMeasureList"),
				50);
		List<WebElement> unitOfMeasuresList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitOfMeasureList")));

		ramdomIndex = CommonMethods.getRandomInt(0, unitOfMeasuresList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), unitOfMeasuresList.get(ramdomIndex));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), unitOfMeasuresList.get(ramdomIndex));

		unitOfMeasuresList.get(ramdomIndex).click();

		PcsPage.enter_CreateSpecialWeight(CommonMethods.getPlaneRandomNumber(2));
		PcsPage.enter_CreateSpecialLeadTimeDays(strLeadTimeDays);

		PcsPage.enter_CreateSpecialSpecialNote(strSpecialNote);

		PcsPage.enter_CreateSpecialHTSCode(CommonMethods.getPlaneRandomNumber(5));

		PcsPage.enter_CreateSpecialLength(CommonMethods.getPlaneRandomNumber(2));

		PcsPage.enter_CreateSpecialWidth(CommonMethods.getPlaneRandomNumber(2));

		PcsPage.enter_CreateSpecialHeight(CommonMethods.getPlaneRandomNumber(2));
		PcsPage.click_CreateSpecialSaveButton();
		PcsPage.enter_LinesQty(strLinesQty);

		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.SourcesRadioButtonList"),
						50);
		List<WebElement> sourcesRadioButtonList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.SourcesRadioButtonList")));

		ramdomIndex = CommonMethods.getRandomInt(0, sourcesRadioButtonList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), sourcesRadioButtonList.get(ramdomIndex));
		sourcesRadioButtonList.get(ramdomIndex).click();
		PcsPage.click_LinesAddButton();

		PcsPage.click_AddressInfoProgramSources();

		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSourcesCheckboxList"),
						50);
		List<WebElement> programSourcesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSourcesCheckboxList")));

		ramdomIndex = CommonMethods.getRandomInt(0, programSourcesList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), programSourcesList.get(ramdomIndex));
		programSourcesList.get(ramdomIndex).click();

		Select selectQuotesType = new Select(CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.QuotesTypes")),
				"Quotestypedropdown"));

		selectQuotesType.selectByIndex(1);
		PcsPage.click_AddressInfoProceedButton();

		// PcsPage.click_ShippingInfoExistingButton();

		PcsPage.click_ShippingInfoNewButton();

		PcsPage.enter_ContactDetailsFirstName(strFirstName);

		PcsPage.enter_ContactDetailsLastName(strLastName);

		PcsPage.enter_CompanyDetailsCompanyName(strCompanyName);
		Thread.sleep(5000);
		PcsPage.enter_ShippingAddressStreet1(strStreet1);

		List<WebElement> shippingAddressSuggestionList;

		boolean isAddressSuggetionsPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList"),
				50);
		if (isAddressSuggetionsPresent) {
			shippingAddressSuggestionList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList")));
			ramdomIndex = CommonMethods.getRandomInt(0, shippingAddressSuggestionList.size() - 1);
			Thread.sleep(1000);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					shippingAddressSuggestionList.get(ramdomIndex));
			Thread.sleep(1000);
			shippingAddressSuggestionList.get(ramdomIndex).click();
			Thread.sleep(1000);
		}
		PcsPage.enter_ShippingAddressStreet2(strStreet2);
		if (ConstantMain.Is_CA_Locale) {
			PcsPage.enter_ShippingAddressPostalCode(strPostalCode);
		}
		PcsPage.enter_ShippingAddressPhone(CommonMethods.getPlaneRandomNumber(10));
		PcsPage.enter_ShippingAddressEmail(userName);
		PcsPage.click_ShippingInfoProceed();

		boolean isValidationErrorAlertPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ValidationErrorAlert"),
				10);
		if (isValidationErrorAlertPresent) {
			PcsPage.click_ValidationErrorAlertOk();
			PcsPage.enter_ShippingAddressEmail(userName);
			PcsPage.enter_ShippingAddressPostalCode(strPostalCode);
			PcsPage.enter_BillingAddressEmail(userName);
			Thread.sleep(1000);
			PcsPage.enter_BillingAddressPhone(CommonMethods.getPlaneRandomNumber(10));
			PcsPage.click_ShippingInfoProceed();
			isValidationErrorAlertPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ValidationErrorAlert"),
					10);
			if (isValidationErrorAlertPresent) {
				PcsPage.click_ValidationErrorAlertOk();
				PcsPage.enter_BillingAddressPhone(CommonMethods.getPlaneRandomNumber(10));

			}

			if ((ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale && ConstantMain.Is_QA_Environment)) {

				PcsPage.enter_ShippingAddressStreet1(strStreet1);

				isAddressSuggetionsPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList"),
						50);
				if (isAddressSuggetionsPresent) {
					shippingAddressSuggestionList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList")));

					ramdomIndex = CommonMethods.getRandomInt(0, shippingAddressSuggestionList.size() - 1);
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							shippingAddressSuggestionList.get(ramdomIndex));
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							shippingAddressSuggestionList.get(ramdomIndex));

					shippingAddressSuggestionList.get(ramdomIndex).click();
				}
				PcsPage.click_ShippingInfoProceed();
				PcsPage.click_SelectAddressKeepIt();
			}
		}

		PcsPage.click_ShippingProceed();
		PcsPage.click_SummeryCreateQuote();

		strQuoteCnfmtionPageQuoteNo = PcsPage.get_QuoteConformationSectionQuoteNumber().getText();

		Reporter.log("Pcs-> Special quote Quote conformation section-> Quote-> " + strQuoteCnfmtionPageQuoteNo);
		System.out.println("Pcs-> Special quote Quote conformation section-> Quote-> " + strQuoteCnfmtionPageQuoteNo);

		getInstance().getDriver().switchTo().defaultContent();
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcs.HeaderFrameName"));
		PcsPage.click_GlobalLogo();
		PcsPage.click_Logoff();
		getInstance().getDriver().switchTo().window(pcsLoginWindow);

		PcsPage.enter_PcsUsername(strQuoteApprovalPcsUserName);

		PcsPage.enter_PcsPassword(strQuoteApprovalPcsUserPassword);

		PcsPage.click_Submit();

		Set<String> windowList =getInstance().getDriver().getWindowHandles();

		System.out.println("windowList----> " + windowList);
		for (String string : windowList) {
			System.out.println(string);
			if (!(string.equals(webWindow) || string.equals(pcsLoginWindow))) {

				getInstance().getDriver().switchTo().window(string);

				Thread.sleep(1000);
				boolean isPcsHomePagepresent =getInstance().getDriver().getTitle()
						.equals(PropertyLoader.getInstance().getProperty("PcshomepageTitle"));
				if (isPcsHomePagepresent) {

					break;
				}

			}
		}
		Thread.sleep(5000);
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));

		PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcsHomePage.QuoteApprovalText"));

		PcsPage.click_QuoteApprovalLink();

		PcsPage.enter_QuoteApprovalSearchQuote(strQuoteCnfmtionPageQuoteNo);

		PcsPage.checkBox_QuoteApprovalActionsApprove();
		PcsPage.click_QuoteApprovalSave();
		Thread.sleep(7000);

		try {
			getInstance().getDriver().switchTo().alert().accept();
		} catch (Exception e) {
			System.out.println("Altert not handled");
		}

		getInstance().getDriver().switchTo().window(webWindow);

		AccountManagementAction.NavigateToAccountAdminPages("QUOTES");

		AccountManagementAction
				.verifyQuoteNoAtQuoteRetrievePageAndSelect(Integer.parseInt(strQuoteCnfmtionPageQuoteNo));

		Reporter.log("'Quote details page'->Special quote msg displayed at web-> "
				+ CompleteOrderPage.get_QuoteDetailsPageSpecialQuoteMsg().getText());

		boolean isQuoteDetailsPageCheckoutButtonEnabled = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteDetailsPage.CheckOut.Button.Xpath")), "")
				.isEnabled();

		Assert.assertFalse(isQuoteDetailsPageCheckoutButtonEnabled,
				"'Quote details page'-> Special quote-> checkout button enabled. ");
	}

	public  static void QuoteCreation(int iTestCaseRow) throws Throwable {
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_USA);
		String strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_PROD_USA);
		String strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_USA);
		String strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_PROD_USA);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_CompanyName);
		String strStreet2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Address2);
		String strPhone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PhoneNumber);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_LastName);
		String paymentType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PaymentType);
		String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_CardName);
		String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Month);
		String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Year);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Address2);
		String cvcCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_CVC);

		String strQuoteCnfmtionPageQuoteNo = "";
		String strAddonsPrice = "";
		String strStreet1 = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingAddress.Street1");

		String strFirstName = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingAddress.ContactDetails.FirstName");

		SetMultimap<String, String> QuoteDetailsList = HashMultimap.create();
		SoftAssert objSA = new SoftAssert();
		int randomIndex = 0;
		int loopCount = 1;
		int addressloopCount = 1;
		List<WebElement> shippingAddressSuggestionList;
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_USA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_UAT_USA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_USA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_UAT_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_CANADA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_UAT_CANADA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_CANADA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_UAT_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_USA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_QA_USA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_USA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_QA_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_CANADA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_QA_CANADA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_CANADA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_QA_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_CANADA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_PROD_CANADA);
			strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_CANADA);
			strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_PROD_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Zip_PROD_CANADA);

		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		String webWindow =getInstance().getDriver().getWindowHandle();
		System.out.println("webWindow:- " + webWindow);
	    pcsLoginToPcsHomePageRedirectionFlow(strPcsUserName, strPcsPassword, webWindow);
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcs.HeaderFrameName"));
		PcsPage.click_HeaderQuoteLink();

		getInstance().getDriver().switchTo().defaultContent();
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));

		PcsPage.enter_QuoteSectionAccountNumber(strAccountKey);
		PcsPage.click_QuoteSectionSearchIcon();

		PcsPage.enter_QuoteName("Test quote");
		PcsPage.click_AddressInfoProgramSources();

		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSourcesCheckboxList"),
						50);
		List<WebElement> programSourcesList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSourcesCheckboxList")));

		randomIndex = CommonMethods.getRandomInt(0, programSourcesList.size() - 1);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), programSourcesList.get(randomIndex));
		programSourcesList.get(randomIndex).click();

		Select selectQuotesType = new Select(CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.QuotesTypes")),
				"Quotestypedropdown"));

		selectQuotesType.selectByIndex(1);
		String[] itemkeyArray = itemKeyList.split(",");
		Collections.shuffle(Arrays.asList(itemkeyArray));
		int itemkeyCount = itemkeyArray.length;
		for (int i = 0; i < itemkeyCount; i++) {
			PcsPage.enter_QuickFind(itemkeyArray[i].trim());
			PcsPage.click_QuickFindSearchIcon();
			Thread.sleep(3000);
			boolean isProductDetailsTablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.ProductDetailsTable"), 50);

			if (isProductDetailsTablePresent)

				break;
		}

		String strAddOnAccordianXpath = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.ActiveAccordianList");
		String strActiveAddOnXpath = PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.ActiveAddonList");

		// String strProductAndAddPriceXpath = PropertyLoader.getInstance()
		// .getProperty("Pcs.QuoteSection.ProductAndAddOnsPricelist");

		String strPlusIconPreXpath = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.ActiveAccordian.QtyPlusIconPre");
		String strPlusIconPostXpath = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.ActiveAccordian.QtyPlusIconPost");
		String strQtyPlusIconOrRadioButtonXpath = "";
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strAddOnAccordianXpath, 50);
		Thread.sleep(5000);
		String strSearchProductPrice = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.ProductDetailsTable.ProductPrice")),
				"").getText();
		strSearchProductPrice = strSearchProductPrice.substring(0, strSearchProductPrice.indexOf('(')).trim();

		QuoteDetailsList.put("SearchProduct", strSearchProductPrice);
		Thread.sleep(7000);
		List<WebElement> AddOnList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strAddOnAccordianXpath));

		for (WebElement accordianName : AddOnList) {
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), accordianName);
			accordianName.click();
		}
		Thread.sleep(2000);
		List<WebElement> ActiveAddOnList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strActiveAddOnXpath));

		int activeAddOnCount = ActiveAddOnList.size();

		for (int i = 0; i < activeAddOnCount; i++) {
			WebElement accordianName = ActiveAddOnList.get(i);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), accordianName);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), accordianName);
			String strSelectedAddonName = accordianName.getText();

			Reporter.log("Randomely select one option from --> " + strSelectedAddonName + " add on");
			strQtyPlusIconOrRadioButtonXpath = strPlusIconPreXpath + (i + 1) + strPlusIconPostXpath;
			if (strSelectedAddonName.equalsIgnoreCase("Warranties")) {

				strQtyPlusIconOrRadioButtonXpath = strPlusIconPreXpath + (i + 1) + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.WarrantyActiveAccordian.WarrantyRadioButton");
			}

			List<WebElement> AddonOptionsQtyIncreaseIconList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strQtyPlusIconOrRadioButtonXpath));
			int AddonOptionsQtyIncreaseIconCount = AddonOptionsQtyIncreaseIconList.size();
			do {
				if (AddonOptionsQtyIncreaseIconCount == 1) {
					randomIndex = 0;
				} else {
					randomIndex = CommonMethods.getRandomInt(0, (AddonOptionsQtyIncreaseIconCount - 1));
				}
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						AddonOptionsQtyIncreaseIconList.get(randomIndex));
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						AddonOptionsQtyIncreaseIconList.get(randomIndex));
				strAddonsPrice = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath("(" + strQtyPlusIconOrRadioButtonXpath + ")[" + (randomIndex + 1) + "]"
								+ PropertyLoader.getInstance()
										.getProperty("Pcs.QuoteSection.ActiveAccordian.TableRow.ProductPrice")),
						"AddOnPrice").getText();
				loopCount++;
			} while (strAddonsPrice.isEmpty() && loopCount <= 5);
			Reporter.log("add on header --> " + strSelectedAddonName + " selected item index--> " + (randomIndex + 1)
					+ " having amount --->" + strAddonsPrice);
			AddonOptionsQtyIncreaseIconList.get(randomIndex).click();

			System.out.println("strAddonsPrice---> " + strAddonsPrice);

			QuoteDetailsList.put(strSelectedAddonName, strAddonsPrice);

		}

		PcsPage.click_AddOnAdd();

		Thread.sleep(5000);
		// List<WebElement> ProductAndAddonPriceList =
		// CommonMethods.getAllElements(getInstance().getDriver(),
		// By.xpath(strProductAndAddPriceXpath));
		//
		// for (WebElement webElement : ProductAndAddonPriceList) {
		// String strPrice = webElement.getText();
		//
		// ProductAndAddOnprice.add(String.valueOf(CommonMethods.getNumericDollerAmount(strPrice)));
		// }

		PcsPage.click_AddressInfoProceedButton();

		Thread.sleep(3000);

		// PcsPage.click_ShippingInfoExistingButton();

		// PcsPage.click_ShippingInfoSelectAddress();

		// List<WebElement> existingAddressList =
		// CommonMethods.getAllElements(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty(
		// "Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.SelectAddress.AddressList")));
		// int random = CommonMethods.getRandomInt(0,
		// (existingAddressList.size() - 1));
		//
		// existingAddressList.get(random).click();

		PcsPage.click_ShippingInfoNewButton();
		PcsPage.enter_ContactDetailsFirstName(strFirstName);

		PcsPage.enter_ContactDetailsLastName(strLastName);

		PcsPage.enter_CompanyDetailsCompanyName(strCompanyName);

		PcsPage.enter_ShippingAddressStreet1(strStreet1);

		// if (!ConstantMain.Is_CA_Locale) {
		boolean isAutoSuggetionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList"),
				20);
		if (isAutoSuggetionPresent) {
			shippingAddressSuggestionList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList")));
			randomIndex = CommonMethods.getRandomInt(0, shippingAddressSuggestionList.size() - 1);
			Thread.sleep(1000);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					shippingAddressSuggestionList.get(randomIndex));
			Thread.sleep(1000);
			shippingAddressSuggestionList.get(randomIndex).click();
			Thread.sleep(1000);
		}
		PcsPage.enter_ShippingAddressStreet2(strStreet2);

		PcsPage.enter_ShippingAddressPostalCode(zipcode);

		PcsPage.enter_ShippingAddressPhone(strPhone);
		PcsPage.enter_ShippingAddressEmail(userName);
		PcsPage.click_ShippingInfoProceed();

		boolean isValidationErrorAlertPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ValidationErrorAlert"),
				10);

		while (isValidationErrorAlertPresent && addressloopCount <= 5) {
			PcsPage.click_ValidationErrorAlertOk();
			PcsPage.enter_ShippingAddressStreet1(strStreet1);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList"),
					50);
			shippingAddressSuggestionList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1SuggestionList")));

			randomIndex = CommonMethods.getRandomInt(0, shippingAddressSuggestionList.size() - 1);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					shippingAddressSuggestionList.get(randomIndex));
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					shippingAddressSuggestionList.get(randomIndex));

			shippingAddressSuggestionList.get(randomIndex).click();
			PcsPage.enter_ShippingAddressEmail("TestAutoUSBU" + CommonMethods.getPlaneRandomNumber(3) + "@yahoo.com");
			PcsPage.enter_BillingAddressEmail(userName);
			PcsPage.click_ShippingInfoProceed();
			isValidationErrorAlertPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ValidationErrorAlert"),
					5);

			addressloopCount++;
		}

		PcsPage.click_SelectAddressKeepIt();

		PcsPage.click_ShippingProceed();

		String strSummeryQuoteTotal = String
				.valueOf(CommonMethods.getNumericDollerAmount(CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.QuoteConformationSection.QuoteTotal")),
						"SummeryQuoteTotal").getText()));
		QuoteDetailsList.put("Total", strSummeryQuoteTotal);
		PcsPage.click_SummeryCreateQuote();
		boolean isQuoteTypeSuggestionAlertPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.SummerySection.QuoteTypeSuggetionAlert"),
				5);
		System.out.println("isQuoteTypeSuggestionAlertPresent-->" + isQuoteTypeSuggestionAlertPresent);
		if (isQuoteTypeSuggestionAlertPresent) {
			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.SummerySection.QuoteTypeSuggetionAlert.OkButton")),
					"QuoteSugguestionALertOkBtn");
		}
		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.QuoteConformationSection.QuoteNumber"),
				50);
		if (isElementPresent) {
			strQuoteCnfmtionPageQuoteNo = PcsPage.get_QuoteConformationSectionQuoteNumber().getText();
		} else {
			strQuoteCnfmtionPageQuoteNo = String
					.valueOf(CommonMethods.getNumericValue(PcsPage.get_QuoteConfmtionSectionQuoteMsg().getText()));
		}
		Reporter.log("Pcs-> Quote conformation section-> Quote number-> " + strQuoteCnfmtionPageQuoteNo);
		System.out.println("Pcs-> Quote conformation section-> Quote number-> " + strQuoteCnfmtionPageQuoteNo);

		getInstance().getDriver().switchTo().defaultContent();
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcs.HeaderFrameName"));
		PcsPage.click_GlobalLogo();

		getInstance().getDriver().switchTo().window(webWindow);

		AccountManagementAction.NavigateToAccountAdminPages("QUOTES");

		AccountManagementAction
				.verifyQuoteNoAtQuoteRetrievePageAndSelect(Integer.parseInt(strQuoteCnfmtionPageQuoteNo));

		CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		Thread.sleep(1000);

		CompleteOrderAction.verifyPcsQuoteDetails(QuoteDetailsList, objSA);
		boolean isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"), 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));
		Thread.sleep(2000);
		boolean isAddCardSectionExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 10);

		System.out.println("isAddCardCardExist => " + isAddCardSectionExist);
		String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

		if (isAddCardSectionExist) {

			CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, paymentType,
					inputRandomCardNoWithType, cardHolderName, firstAddress, secondAddress, cvcCode, month, year,
					zipcode);
		} else if (!isAddCardSectionExist && !isMainCVCExist) {
			CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
			CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, paymentType,
					inputRandomCardNoWithType, cardHolderName, firstAddress, secondAddress, cvcCode, month, year,
					zipcode);
		}
		CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
		objSA.assertAll();

	}

	public  static void VerifyCancelledOrderSrcNumber(int iTestCaseRow) throws Throwable {

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_USA);
		String strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_USA);
		String strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_USA);
		boolean isSrcNumberPresent = false;
		int loopCount = 0;
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_USA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_USA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_CANADA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_CANADA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_USA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_USA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_CANADA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_CANADA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_CANADA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_CANADA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_CANADA);

		}
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		String strWebWindow =getInstance().getDriver().getWindowHandle();
		String strOrderNumber = OrderHistorySearchAction.orderDetailsPageCancelOrder(false);

		pcsLoginToPcsHomePageRedirectionFlow(strPCSUserName, strPCSPassword, strWebWindow);
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));
		Thread.sleep(5000);
		PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcsHomePage.NewReportingControlText"));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.Favorites.NewReportingControl")),
				"NewRepotingControl");
		PcsPage.enter_ServiceReportingToolSearch(strOrderNumber);
		PcsPage.click_ServiceReportingToolSearch();
		isSrcNumberPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.ServiceReportingTool.SrcNumber"), 20);
		while (!isSrcNumberPresent && loopCount <= 5) {
			PcsPage.enter_ServiceReportingToolSearch(strOrderNumber);
			PcsPage.click_ServiceReportingToolSearch();
			isSrcNumberPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.ServiceReportingTool.SrcNumber"), 20);
			loopCount++;
		}

		Assert.assertTrue(isSrcNumberPresent,
				"Cancek order from web --> PCS --> 'Service reporting tool' page --> Src number present");

		List<WebElement> SRCNumberList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ServiceReportingTool.SrcNumber")));
		for (WebElement SRCNumber : SRCNumberList) {
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), SRCNumber);
			Reporter.log("PCS --> 'Service reporting tool' page --> Src number --> " + SRCNumber.getText());
		}
	}

	public  static void changeUserIDorEmailIDVerifyWebLogin(int iTestCaseRow) throws Throwable {
		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_TestCaseName);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_USA);
		String strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_USA);
		String strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_USA);
		String strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_PROD_USA);
		String strUserName = "AutoMSUSBUPROD" + CommonMethods.getCurrentDateTimeMMDDHHSS();
		String strEmailId = "AutoMSUSBUPROD" + CommonMethods.getCurrentDateTimeMMDDHHSS() + "@"
				+ PropertyLoader.getInstance().getProperty("ThirdPartyEmailDomain");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {

			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_USA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_USA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_USA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_UAT_USA);
			strUserName = "AutoMSUSBU" + CommonMethods.getCurrentDateTimeMMDDHHSS();
			strEmailId = "AutoMSUSBU" + CommonMethods.getCurrentDateTimeMMDDHHSS() + "@"
					+ PropertyLoader.getInstance().getProperty("ThirdPartyEmailDomain");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_CANADA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_CANADA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_CANADA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_UAT_CANADA);
			strUserName = "AutoMSCABU" + CommonMethods.getCurrentDateTimeMMDDHHSS();
			strEmailId = "AutoMSCABU" + CommonMethods.getCurrentDateTimeMMDDHHSS() + "@"
					+ PropertyLoader.getInstance().getProperty("ThirdPartyEmailDomain");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_USA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_USA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_USA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_QA_USA);
			strUserName = "AutoMSUSBUQA" + CommonMethods.getCurrentDateTimeMMDDHHSS();
			strEmailId = "AutoMSUSBUQA" + CommonMethods.getCurrentDateTimeMMDDHHSS() + "@"
					+ PropertyLoader.getInstance().getProperty("ThirdPartyEmailDomain");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_CANADA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_CANADA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_CANADA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_QA_CANADA);
			strUserName = "AutoMSCABUQA" + CommonMethods.getCurrentDateTimeMMDDHHSS();
			strEmailId = "AutoMSCABUQA" + CommonMethods.getCurrentDateTimeMMDDHHSS() + "@"
					+ PropertyLoader.getInstance().getProperty("ThirdPartyEmailDomain");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_CANADA);
			strPCSUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_CANADA);
			strPCSPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_CANADA);
			strAccountKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Account_Key_PROD_CANADA);
			strUserName = "AutoMSCABUPROD" + CommonMethods.getCurrentDateTimeMMDDHHSS();
			strEmailId = "AutoMSCABUPROD" + CommonMethods.getCurrentDateTimeMMDDHHSS() + "@"
					+ PropertyLoader.getInstance().getProperty("ThirdPartyEmailDomain");
		}
		boolean isTestCaseContainEmailId = strTestCase.toLowerCase().contains("EmailId".toLowerCase());
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		String strWebWindow =getInstance().getDriver().getWindowHandle();
		pcsLoginToPcsHomePageRedirectionFlow(strPCSUserName, strPCSPassword, strWebWindow);
		Thread.sleep(3000);
		getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));
		Thread.sleep(5000);
		PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcsHomePage.BusinessAccountText"));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.Favourates.BusinessAccount")),
				"BusinessAccount");
		PcsPage.enter_SearchAccounts(strAccountKey);
		PcsPage.click_SearchAccountsSearch();
		Thread.sleep(2000);
		PcsPage.click_SuggestedAccountDetails();
		PcsPage.click_PrimaryContactsCount();
		PcsPage.click_PrimaryContactsEdit();
		if (isTestCaseContainEmailId) {
			boolean isPrimaryUserEmailIdorUserIdCheckboxChecked = CommonMethods.isCheckboxChecked(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Pcs.BusinessAccount.PrimaryContact.UserNamecheckbox")));
			if (isPrimaryUserEmailIdorUserIdCheckboxChecked) {
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Pcs.BusinessAccount.PrimaryContact.UserNamecheckbox")),
						"checkboxPrimaryContactsUserIdOrEmailId");

			}
			PcsPage.enter_PrimaryContactsUserIdOrEmailId(strEmailId);
		} else {
			PcsPage.checkBox_PrimaryContactUserName();
			PcsPage.enter_PrimaryContactsUserIdOrEmailId(strUserName);
		}

		PcsPage.click_ContactsSave();
		Thread.sleep(1000);
		getInstance().getDriver().switchTo().window(strWebWindow);
		Thread.sleep(1000);
		if (isTestCaseContainEmailId) {
			LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
		} else {
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		}
		Thread.sleep(3000);
		boolean isLoginPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 10);
		boolean isHomePagePresent = HomePageAction.isHomePagePresent();
		if (isTestCaseContainEmailId) {
			Assert.assertTrue(!isLoginPagePresent && isHomePagePresent,
					"PCS --> Change Email id --> Web --> Try to login with updated Email id --> Home page displayed..");
		} else {
			Assert.assertTrue(!isLoginPagePresent && isHomePagePresent,
					"PCS --> Change username --> Web --> Try to login with updated username --> Home page displayed..");
		}
		Reporter.log("Verify Account key enter in PCS and web match or not ..");
		LoginGecWebPage.click_LoginMyAccountCommonButton();
		String strWebAccountKey = AccountManagementPage.get_AccountKey().getText().trim();
		System.out.println("strWebAccountKey --->" + strWebAccountKey);
		Reporter.log("Account key --->" + strWebAccountKey);
		boolean isAccountKeyMatch = strWebAccountKey.equals(strAccountKey);
		Assert.assertTrue(isAccountKeyMatch, "Account key --> " + "Account overview page --> " + strWebAccountKey
				+ "and PCS ---> " + strAccountKey + " Match.");
	}

	public  static void verifyProductDescriptionChanges(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantPCS.Col_TestCaseName);
		@SuppressWarnings("unused")
		String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_USA);
		@SuppressWarnings("unused")
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_PROD_USA);
		String strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_USA);
		String strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_USA);
		SoftAssert objSA = new SoftAssert();

		String strItemKey = "";
		try {
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_UAT_USA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_USA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_UAT_CANADA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_CANADA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_QA_USA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_USA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_QA_CANADA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_CANADA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_PROD_CANADA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_CANADA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_CANADA);

			}

			// boolean isUserWithoutLogin =
			// strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			// if (!isUserWithoutLogin) {
			//
			// LoginGecWebAction.click_Login_MyAccount_CommonLink();
			// LoginGecWebAction.click_Popup_Login_button();
			// CommonMethods.waitForPageLoaded(getInstance().getDriver());
			// LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId,
			// strPassword);
			// System.out.println(" The Browser launched & SignIn");
			// Reporter.log(" The Browser launched & SignIn");
			//
			// } else {
			// System.out.println(" The Browser launched ");
			// Reporter.log(" The Browser launched ");
			//
			// }

			String parentWindow =getInstance().getDriver().getWindowHandle();
			Thread.sleep(2000);
			System.out.println("PCS --> Data update Start time --> " + CommonMethods.getCurrentDateTimeHHMM());
			Reporter.log("PCS --> Data update Start time --> " + CommonMethods.getCurrentDateTimeHHMM());
			pcsLoginToPcsHomePageRedirectionFlow(strPcsUserName, strPcsPassword, parentWindow);
			getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));
			Thread.sleep(5000);
			PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcsHomePage.ProductCatalogText"));

			String strTextToEnter = "Global industrial automation" + CommonMethods.getCurrentDateTimeHHMM();
			PcsPage.click_ProductCatalog();
			String[] itemKeyArray = strItemKeyList.split(",");
			int itemKeyCount = itemKeyArray.length;
			System.out.println("itemKeyCount --> " + itemKeyCount);
			for (int i = 0; i < itemKeyCount; i++) {
				strItemKey = itemKeyArray[i];
				strItemKey = CommonMethods.getStringTrimmingSpaces(strItemKey);
				System.out.println("strItemKey --> " + strItemKey);
				PcsPage.enter_ProductCatalogSearchBy(strItemKey);
				PcsPage.click_ProductCatalogSubmit();
				Thread.sleep(2000);
				PcsPage.enter_ProductDescription(strTextToEnter);

				// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				// By.xpath(PropertyLoader
				// .getInstance().getProperty("Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")));
				//
				// CommonMethods.clickElement(getInstance().getDriver(),
				// By.xpath(PropertyLoader.getInstance()
				// .getProperty("Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")),
				// "WebOutofStockItemCheckbox");

				PcsPage.click_ProductCatalogSaveButton();
				Thread.sleep(5000);
				try {
					getInstance().getDriver().switchTo().alert().accept();
				} catch (Exception e) {
					System.out.println("Alert not present");

				}
			}
			getInstance().getDriver().switchTo().window(parentWindow);
			Reporter.log("   ");
			System.out.println("Web --> Verification Start time --> " + CommonMethods.getCurrentDateTimeHHMM());
			Reporter.log("Web --> Verification Start time --> " + CommonMethods.getCurrentDateTimeHHMM());
			for (int i = 0; i < itemKeyCount; i++) {

				strItemKey = itemKeyArray[i].trim();
				HomePage.enter_SearchBarTextBox(itemKeyArray[i]);
				HomePage.click_SearchBarButton();
				String strProductName = ProductDetailsPage.get_ItemNameElement().getText();
				boolean isProductDescriptionChange = strProductName.contains(strTextToEnter);
				System.out.println("Is product description/Name change --> " + isProductDescriptionChange);
				Reporter.log("Is product description/Name change --> " + isProductDescriptionChange);
				Reporter.log("");
				objSA.assertTrue(isProductDescriptionChange,
						"For Product key --> " + strItemKey + " PCS Product descrption/name changes present");
			}

			System.out.println("Web --> Verification end time --> " + CommonMethods.getCurrentDateTimeHHMM());
			Reporter.log("Web --> Verification end time --> " + CommonMethods.getCurrentDateTimeHHMM());
			objSA.assertAll();
			// SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKeyList,
			// 1, 1);
		} catch (Exception e) {
			System.out.println("Failure cause --> " + e.getMessage());
			e.printStackTrace();
		}

	}

	public  static void verifyProductAttributeChange(int iTestCaseRow) throws Throwable {

		@SuppressWarnings("unused")
		String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_USA);
		@SuppressWarnings("unused")
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_PROD_USA);
		String strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_USA);
		String strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_USA);
		SoftAssert objSA = new SoftAssert();

		String strItemKey = "";
		// int expectedAttributeRowIndex = 0;
		try {
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_UAT_USA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_USA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_UAT_CANADA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_UAT_CANADA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_QA_USA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_USA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_QA_CANADA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_QA_CANADA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_SearchKey_PROD_CANADA);
				strPcsUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_UserName_PROD_CANADA);
				strPcsPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantPCS.Col_PCS_Password_PROD_CANADA);

			}

			String parentWindow =getInstance().getDriver().getWindowHandle();
			Thread.sleep(2000);
			System.out.println("PCS --> Data update Start time --> " + CommonMethods.getCurrentDateTimeHHMM());
			Reporter.log("PCS --> Data update Start time --> " + CommonMethods.getCurrentDateTimeHHMM());
		    pcsLoginToPcsHomePageRedirectionFlow(strPcsUserName, strPcsPassword, parentWindow);
			getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));
			Thread.sleep(5000);
			PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcsHomePage.ProductCatalogText"));

			String strTextToEnter = "Global industrial automation " + CommonMethods.getCurrentDateTimeHHMM();
			PcsPage.click_ProductCatalog();
			String[] itemKeyArray = strItemKeyList.split(",");
			int itemKeyCount = itemKeyArray.length;
			System.out.println("itemKeyCount --> " + itemKeyCount);
			for (int i = 0; i < itemKeyCount; i++) {
				strItemKey = itemKeyArray[i];
				strItemKey = CommonMethods.getStringTrimmingSpaces(strItemKey);
				System.out.println("strItemKey --> " + strItemKey);
				PcsPage.enter_ProductCatalogSearchBy(strItemKey);
				PcsPage.click_ProductCatalogSubmit();
				Thread.sleep(2000);

				PcsPage.click_ProductCatalogAttributeLink();
				String strTableRowXpath = PropertyLoader.getInstance()
						.getProperty("Pcs.ProductCatalog.Attribute.DescriptionRow");
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strTableRowXpath, 40);
				List<WebElement> AttributeDescriptionList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strTableRowXpath));
				int attributeDescriptionCount = AttributeDescriptionList.size();

				for (int j = 0; j < attributeDescriptionCount; j++) {
					String strAttributeName = AttributeDescriptionList.get(j).getText();
					if (strAttributeName.equalsIgnoreCase("Brand")) {

						// expectedAttributeRowIndex=j;
						String strExpectedAttributeRowXpath = strTableRowXpath + "[" + (j + 1) + "]";
						PcsPage.checkBox_SelectedAttribute(strExpectedAttributeRowXpath);
						PcsPage.enter_AttributeValue(strExpectedAttributeRowXpath, strTextToEnter);
						PcsPage.click_ProductCatalogAttributeSave();
						Thread.sleep(5000);
						try {
							getInstance().getDriver().switchTo().alert().accept();
						} catch (Exception e) {
							System.out.println("Alert not present");

						}

						break;
					}

				}

				PcsPage.click_ProductCatalog();

			}

			getInstance().getDriver().switchTo().window(parentWindow);
			Reporter.log("   ");
			System.out.println("Web --> Verification Start time --> " + CommonMethods.getCurrentDateTimeHHMM());
			Reporter.log("Web --> Verification Start time --> " + CommonMethods.getCurrentDateTimeHHMM());
			for (int i = 0; i < itemKeyCount; i++) {

				strItemKey = itemKeyArray[i].trim();
				HomePage.enter_SearchBarTextBox(itemKeyArray[i]);
				HomePage.click_SearchBarButton();

				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList"),
						10);

				List<WebElement> tableRowList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")));

				for (int j = 1; j <= tableRowList.size(); j++) {

					String strPDPattributeName = ProductDetailsPage.get_AttributeName(j).getText();
					strPDPattributeName = CommonMethods.getStringTrimmingSpaces(strPDPattributeName);
					if (strPDPattributeName.equalsIgnoreCase("Brand")) {
						strTextToEnter = CommonMethods.getStringTrimmingSpaces(strTextToEnter);
						System.out.println("strTextToEnter --> " + strTextToEnter);
						String strPDPAttributeValue = ProductDetailsPage.get_AttributeValue(j).getText();
						strPDPAttributeValue = CommonMethods.getStringTrimmingSpaces(strPDPAttributeValue);
						System.out.println("strPDPAttributeValue --> " + strPDPAttributeValue);
						boolean isAttributeValueUpdated = strPDPAttributeValue.equalsIgnoreCase(strTextToEnter);
						Reporter.log("Is Attribute Value Updated --> " + isAttributeValueUpdated);
						Reporter.log(" ");
						objSA.assertTrue(isAttributeValueUpdated,
								"For Itemkey --> " + strItemKey + " Brand attribute value updated.");
						break;
					}
				}
			}

			System.out.println("Web --> Verification end time --> " + CommonMethods.getCurrentDateTimeHHMM());
			Reporter.log("Web --> Verification end time --> " + CommonMethods.getCurrentDateTimeHHMM());
			objSA.assertAll();
		} catch (Exception e) {
			System.out.println("Failure cause --> " + e.getMessage());
			e.printStackTrace();
		}
	}
}

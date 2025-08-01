package com.systemax.selenium.action;

import static org.testng.Assert.assertTrue;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Month;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantOrderHistorySearch;
import com.systemax.selenium.constants.ConstantOrderHistorySearch_Multiple;
import com.systemax.selenium.constants.ConstantOrderHistorySearch_Multiple_N24;
import com.systemax.selenium.constants.ConstantOrderHistorySearch_ValueDate;
import com.systemax.selenium.constants.ConstantOrderHistorySearch_ValueDate_N24;
import com.systemax.selenium.constants.ConstantURL;
import com.systemax.selenium.constants.ConstantVerifyAddToCartFunctionality;
import com.systemax.selenium.page.AccountManagementPage;
import com.systemax.selenium.page.AllProductsOrderedSearchByPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginAtCheckoutPage;
import com.systemax.selenium.page.OnlineReturnsPage;
import com.systemax.selenium.page.OrderHistorySearchPage;

import com.systemax.selenium.page.TempEmailPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;

import com.systemax.selenium.utility.WebDrFactory;

/**
 * The Class OrderHistorySearchAction.
 */
public class OrderHistorySearchAction extends BaseClass {

	
	public static void orderHistroyReorder(String strExcelTab) throws Throwable {
		// String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		// String sTestCaseName = "";
		// String StrTCString = "";
		// String strFinalTCString = "";
		String strSearchByActualValue = null;
		int numTCCnt = 1;

		// System.out.println("The username / password are " + userName + " / "
		// + password);

		// Reporter.log("Clicking on 'Order History' Tab");
		// OrderHistorySearchPage.AccountANDListTab().click();

		while (iTestCaseRow >= 1) {
			// Reporter.log("Clicking on 'Order Mgmt ' link");
			// OrderHistorySearchPage.OrderMgmtButton().click();

			boolean individualTestCaseResponse = false;
			@SuppressWarnings("unused")
			boolean flagFinalTC = false;
			boolean IsIncluded = false;
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			String strIsIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

			if (!strIsIncluded.equalsIgnoreCase("FALSE"))
				IsIncluded = true;

			if (IsIncluded) {
				String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				String strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_SearchByDate);

				// int SearchByValue = ExcelUtils.getRowContains(strTestCase,
				// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				if (!ConstantMain.Is_QA_Environment) {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue);
				}
				if (!ConstantMain.Is_CA_Locale) {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA);
				} else {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA_CA);
				}
				String strFromDate = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_StartDate);
				String strToDate = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_EndDate);
				// String userName = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
				// String password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_Password_QA);

				// finalTestCaseName = getTestCaseName(strTestCase, strSearchBy,
				// strSearchByDate, strSearchByActualValue);

				Reporter.log("");
				Reporter.log("TestCase Started for No=========================================> " + numTCCnt);

				CommonMethods.deleteAllItemsInShoppingCart();

				if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath("//*[@id='account-sign-in-out']"))) {

					CommonMethods.accountTab(ConstantURL.lnk_MyOrders);
					Thread.sleep(2000);
				}

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='order-mgmt']", 3);

				Reporter.log("Clicking on 'Order Mgmt' link... ");
				OrderHistorySearchPage.orderMgmtTileLink().click();
				Thread.sleep(2000);

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='listings']/ul[1]/li[6]/button", 3);

				Reporter.log("strSearchBy => " + strSearchBy + " strSearchByActualValue=> " + strSearchByActualValue);
				selectSearchByList(strSearchBy);
				Thread.sleep(2000);

				selectSearchByOrderStatusList(strSearchBy, strSearchByActualValue);

				SelectOrederCreationDateByCriteria(strSearchByDate, strFromDate, strToDate);

				Reporter.log("Clicking on 'Search Icon'....");
				OrderHistorySearchPage.searchIcon();
				Reporter.log("Search Icon clicked and Waiting for 3 Sec ...");
				Thread.sleep(2000);
				// sandy changes
				// CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				// "xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p",
				// 5);
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p", 2);

				WebElement searchedItem;
				// String reportTokan = "FAIL";
				// searchedItem = searchItemInGrid("searchItem", "15289153");
				searchedItem = searchItemInGrid(strSearchBy, strSearchByActualValue);
				// String strSearchedOrderValue = "";

				Reporter.log("Scrolling & Click on 'Searched Order...");
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						By.xpath("//*[@id='listings']"));

				searchedItem.click();
				Thread.sleep(2000);

				Reporter.log("Clicking on 'OrderHistory HeaderLink...");
				OrderHistorySearchPage.orderHistoryHeaderLink();
				Thread.sleep(2000);

				// String content =
				// driver.findElement(By.tagName("body")).getText();
				// System.out.println(content);

				individualTestCaseResponse = CommonMethods.verifyTextPresent(strSearchByActualValue);
				if (individualTestCaseResponse) {
					System.out.println("Test Case Passed for " + strSearchBy);
					Reporter.log("Test Case Passed for " + strSearchBy);
				} else {
					System.out.println("Test Case Failed to search " + strSearchBy);
					Reporter.log("Test Case Failed to search " + strSearchBy);
				}
				flagFinalTC = individualTestCaseResponse;

				OrderHistorySearchPage.reorderBtn().click();
				Thread.sleep(2000);

				Reporter.log("Clicking on 'checkOutAtViewCart' Btn");
				CommonMethods.checkOutAtViewCartBtn();

				Reporter.log("Verifying Post Checkout Payment process ...");
				// LoginAtCheckOutAction.EnterCVV();

				Reporter.log("verifying post 'CompleteOrder' Validation ");
				CommonMethods.completeOrderBtn_newCheckOut();
				Thread.sleep(1000);

			}
			System.out.println("ItestCaseRow= " + iTestCaseRow + " numTCCnt= " + numTCCnt);
			iTestCaseRow--;
		}
	}

	public static void orderHistroyTrackOrderFunctionality(String strExcelTab) throws Throwable {
		// String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";
		// String StrTCString = "";
		// String strFinalTCString = "";
		// String strSearchByActualValue = null;
		// int numTCCnt = 1;

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		Reporter.log("Clicking on 'TrackOrder' Tab");
		OrderHistorySearchPage.TrackOrder().click();
		System.out.println("TrackOrder button is clicked");

		if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath("//*[@id='close-track-order']"))) {

			getInstance().getDriver().findElement(By.xpath("//*[@id='close-track-order']")).click();
			Thread.sleep(1000);

		}
		OrderHistorySearchPage.trackOrderFirstOrder().click();
		System.out.println("trackOrder FirstOrder is clicked");

		if (OrderHistorySearchPage.trackOrderOrderNo().isDisplayed()) {
			String strOrderNo = OrderHistorySearchPage.trackOrderOrderNo().getText();
			System.out.println("strOrderNo= > " + strOrderNo);
			Reporter.log("strOrderNo= > " + strOrderNo);
		} else {
			Assert.assertTrue(false, "Order No Exist");
		}

		// while (iTestCaseRow >= 1) {
		// // Reporter.log("Clicking on 'Order Mgmt ' link");
		// // OrderHistorySearchPage.OrderMgmtButton().click();
		//
		// boolean IsIncluded = false;
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		// String strIsIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);
		//
		// if (!strIsIncluded.equalsIgnoreCase("FALSE"))
		// IsIncluded = true;
		//
		// if (IsIncluded) {
		//
		// String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
		// String strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_SearchByDate);
		//
		// int SearchByValue = ExcelUtils.getRowContains(strTestCase,
		// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
		// if (!ConstantMain.Is_QA_Environment) {
		// strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_SearchValue);
		// String userName = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_UserName);
		// String password = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_Password);
		// } else {
		// strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA);
		// String userName = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
		// String password = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_Password_QA);
		// }
		// String strFromDate = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_StartDate);
		// String strToDate = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_EndDate);
		//
		// finalTestCaseName = getTestCaseName(strTestCase, strSearchBy,
		// strSearchByDate, strSearchByActualValue);
		//
		// Reporter.log("");
		// Reporter.log("TestCase Started for
		// No=========================================> " + numTCCnt);
		//
		// // Reporter.log("Clicking on 'Order Mgmt' link... ");
		// // OrderHistorySearchPage.OrderMgmtButton().click();
		// // Thread.sleep(1000);
		//
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==//*[@id='listings']/ul[1]/li[6]/button", 3);
		//
		// Reporter.log("strSearchBy => " + strSearchBy + "
		// strSearchByActualValue=> " + strSearchByActualValue);
		// selectSearchByList(strSearchBy);
		// Thread.sleep(2000);
		//
		// selectSearchByOrderStatusList(strSearchBy, strSearchByActualValue);
		//
		// SelectDateByCriteria(strSearchByDate, strFromDate, strToDate);
		// // searchItemInGrid("", "15289019");
		//
		// Reporter.log("Clicking on 'Search Icon'....");
		// OrderHistorySearchPage.searchIcon();
		// Reporter.log("Search Icon clicked and Waiting for 10 Sec ...");
		// Thread.sleep(2000);
		//
		// CommonMethods.waitTillMultipleElementIsVisible(driver,
		// "xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p",
		// 5);
		//
		// WebElement searchedItem;
		// String reportTokan = "FAIL";
		// // searchedItem = searchItemInGrid("searchItem", "15289153");
		// searchedItem = searchItemInGrid(strSearchBy, strSearchByActualValue);
		// String strSearchedOrderValue = "";
		//
		// boolean individualTestCaseResponse = false;
		// boolean flagFinalTC = false;
		//
		// switch (strSearchBy) {
		// case "Order #":
		// flagFinalTC = searchResultVerification(searchedItem,
		// strSearchByActualValue, strSearchBy);
		// break;
		//
		// case "Item #":
		// flagFinalTC = searchResultVerification(searchedItem,
		// strSearchByActualValue, strSearchBy);
		// break;
		//
		// case "Mfr Part #":
		// flagFinalTC = searchResultVerification(searchedItem,
		// strSearchByActualValue, strSearchBy);
		// break;
		//
		// case "PO #":
		// flagFinalTC = searchResultVerification(searchedItem,
		// strSearchByActualValue, strSearchBy);
		// break;
		//
		// case "Shipping Address":
		// if (searchedItem != null) {
		// searchedItem.click();
		// Thread.sleep(2000);
		// OrderHistorySearchPage.OrderHistoryGenericLink().click();
		// Thread.sleep(2000);
		//
		// // String content =
		// //
		// driver.findElement(By.tagName("body")).getText();
		// // System.out.println(content);
		//
		// individualTestCaseResponse =
		// CommonMethods.verifyTextPresent(strSearchByActualValue);
		// if (individualTestCaseResponse) {
		// System.out.println("Test Case Passed for " + strSearchBy);
		// Reporter.log("Test Case Passed for " + strSearchBy);
		// } else {
		// System.out.println("Test Case Failed for " + strSearchBy);
		// Reporter.log("Test Case Failed for " + strSearchBy);
		// }
		// flagFinalTC = individualTestCaseResponse;
		//
		// } else {
		// flagFinalTC = false;
		// System.out.println("No Data Found. Test Case Failed for " +
		// strSearchBy);
		// Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
		// }
		// break;
		//
		// case "Order Status":
		// if (searchedItem != null) {
		// flagFinalTC = true;
		// } else {
		// flagFinalTC = false;
		// System.out.println("No Data Found. Test Case Failed for " +
		// strSearchBy);
		// Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
		// }
		// break;
		// }
		//
		// if (searchedItem != null && flagFinalTC)
		// reportTokan = "PASS";
		//
		// StrTCString = " SrNo=> " + numTCCnt + " " + finalTestCaseName + "
		// Result==> " + reportTokan;
		// // Reporter.log("s=> " + StrTCString);
		// strFinalTCString = strFinalTCString + StrTCString + "<br>";
		// // System.out.println("The finalTestCaseName is " +
		// // finalTestCaseName);
		//
		// Reporter.log("TestCase End for
		// No=========================================> " + numTCCnt);
		// numTCCnt++;
		// }
		//
		// System.out.println("sTestCaseName=> " + sTestCaseName + "
		// strTestCase=> " + strTestCase);
		// if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase()))
		// {
		// // System.out.println("sTestCaseName=> " + sTestCaseName + "
		// // strTestCase=> " + strTestCase);
		// Reporter.log("The strTestCase is " + strTestCase);
		// // OrderHistorySearchAction.SearchByDate(iTestCaseRow);
		// Reporter.log("The OrderHistorySearchBy Date TestCase is passed
		// successfully");
		// // break;
		// }
		//
		// System.out.println("ItestCaseRow= " + iTestCaseRow + " numTCCnt= " +
		// numTCCnt);
		// iTestCaseRow--;
		// }

		// Reporter.log(" ");
		// Reporter.log("Final Consolidated Report strFinalTCString =>");
		// Reporter.log(strFinalTCString);
		// Reporter.log(" ");
		//
		// boolean flagTestCase = strFinalTCString.contains("FAIL");
		//
		// Assert.assertTrue(!flagTestCase, "All Sub-testcases Passed");

	}

	public static void orderHistorySearch(String strExcelTab) throws Throwable {
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		String sTestCaseName = "";
		String StrTCString = "";
		String strFinalTCString = "";
		String strSearchByActualValue = null;
		int numTCCnt = 1;

		sMaintTestCaseName = "OrderHistorySearch";

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data dile name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		// System.out.println("The username / password are " + userName + " / "
		// + password);

		// Reporter.log("Clicking on 'Order History' Tab");
		// OrderHistorySearchPage.AccountANDListTab().click();

		while (iTestCaseRow >= 1) {
			// Reporter.log("Clicking on 'Order Mgmt ' link");
			// OrderHistorySearchPage.OrderMgmtButton().click();

			boolean flagIsIncluded = false;
			String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

			if (!isIncluded.equalsIgnoreCase("FALSE"))
				flagIsIncluded = true;

			if (flagIsIncluded) {

				String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				String strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_SearchByDate);

				@SuppressWarnings("unused")
				int SearchByValue = ExcelUtils.getRowContains(strTestCaseName,
						ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				if (!ConstantMain.Is_QA_Environment) {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue);
				} else {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA);
				}
				String strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_StartDate);
				String strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_EndDate);
				// String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
				// String password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_Password_QA);

				// finalTestCaseName = getTestCaseName(strTestCaseName,
				// strSearchBy, strSearchByDate,
				// strSearchByActualValue);

				Reporter.log("");
				Reporter.log("TestCase Started for No=========================================> " + numTCCnt);

				LoginGecWebAction.click_Login_MyAccount_CommonLink();

				AccountManagementPage.click_OrderHistoryLink();

				// Reporter.log("Clicking on 'Order Mgmt' link... ");
				// OrderHistorySearchPage.orderMgmtTileLink().click();

				SelectOrederCreationDateByCriteria(strSearchByDate, strFromDate, strToDate);
				// searchItemInGrid("", "15289019");

				Reporter.log("Clicking on 'view Order History' link... ");
				OrderHistorySearchPage.viewOrderHistoryLink().click();

				Thread.sleep(1000);

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='listings']/ul[1]/li[6]/button", 2);

				Reporter.log("strSearchBy => " + strSearchBy + " strSearchByActualValue=> " + strSearchByActualValue);
				selectSearchByList(strSearchBy);
				Thread.sleep(1000);

				selectSearchByOrderStatusList(strSearchBy, strSearchByActualValue);

				// SelectDateByCriteria(strSearchByDate, strFromDate,
				// strToDate);
				// // searchItemInGrid("", "15289019");

				Reporter.log("Clicking on 'Search Icon'....");
				OrderHistorySearchPage.searchIcon();
				Reporter.log("Search Icon clicked and Waiting for 10 Sec ...");
				Thread.sleep(3000);
				// sandy changes
				// CommonMethods.waitTillMultipleElementIsVisible(driver,
				// "xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p",
				// 7);
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p", 2);

				// CommonMethods.waitTillElementIsVisible(driver,
				// "xpath==//*[@id='listings']/ul[1]/li[6]/button", 8);

				WebElement searchedItem;
				String reportTokan = "FAIL";
				// searchedItem = searchItemInGrid("searchItem", "15289153");
				searchedItem = searchItemInGrid(strSearchBy, strSearchByActualValue);

				// String strSearchedOrderValue = "";
				boolean individualTestCaseResponse = false;
				boolean flagFinalTC = false;

				switch (strSearchBy) {
				case "Order #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "Item #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "Mfr Part #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "PO #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "Shipping Address":
					if (searchedItem != null) {
						searchedItem.click();
						Thread.sleep(1000);
						OrderHistorySearchPage.OrderHistoryGenericLink().click();
						Thread.sleep(1000);

						// String content =
						// driver.findElement(By.tagName("body")).getText();
						// System.out.println(content);

						individualTestCaseResponse = CommonMethods.verifyTextPresent(strSearchByActualValue);
						if (individualTestCaseResponse) {
							System.out.println("Test Case Passed for " + strSearchBy);
							Reporter.log("Test Case Passed for " + strSearchBy);
						} else {
							System.out.println("Test Case Failed for " + strSearchBy);
							Reporter.log("Test Case Failed for " + strSearchBy);
						}
						flagFinalTC = individualTestCaseResponse;

					} else {
						flagFinalTC = false;
						System.out.println("No Data Found. Test Case Failed for " + strSearchBy);
						Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
					}
					break;

				case "Order Status":
					if (searchedItem != null) {
						flagFinalTC = true;
					} else {
						flagFinalTC = false;
						System.out.println("No Data Found. Test Case Failed for " + strSearchBy);
						Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
					}
					break;
				}

				// if (!strSearchBy.contains("Order Status")) {
				// System.out.println("searchedItem.getText()=> " +
				// searchedItem.getText());
				// String strSearchedStatus =
				// searchedItem.findElement(By.xpath("//*[@id='listings']/ul/li[5]"))
				// .getText();
				// System.out.println("strSearchedStatus=> " +
				// strSearchedStatus);
				//
				// //
				// Assert.assertTrue(searchedItem.getText().contains(new_ListName),
				// // " Item found ");
				// System.out.println(" ");
				// }
				//
				// List<WebElement> refList =
				// searchedItem.findElements(By.tagName("a"));
				// for (WebElement we : refList) {
				// System.out.println(we.getAttribute("href"));
				// String[] bits =
				// we.getAttribute("href").toString().split("=");
				// int value = Integer.valueOf(bits[bits.length - 1]);
				// System.out.println("href Value=> " + value);
				//
				// if
				// (we.getAttribute("href").toString().trim().contains("editShoppingList")
				// && strSearchBy == "editlist") {
				// // edit list
				// Reporter.log("Editing Shoppping List");
				// we.click();
				// Thread.sleep(1000);
				//
				// String strupdated = new_ListName + "_Updated";
				// MyShoppingListsAction.EnterListValue(strupdated);
				// MyShoppingListsPage.myShoppingListsLnk().click();
				// searchedItem = searchItemInGrid("addedit",
				// strupdated);
				// System.out.println("after => " +
				// searchedItem.getText() + "searchedItem=> " +
				// strupdated);
				// Assert.assertTrue(searchedItem.getText().contains(strupdated),
				// "Edited Item found ");
				// System.out.println("Edit List Test Case Verification
				// Test Case passed in Reverification");
				// Reporter.log("Edit List Test Case passed in
				// Reverification");
				// break;
				// } else if
				// (we.getAttribute("href").toString().trim().contains("viewList")
				// && strSearchBy == "addlist") {
				// // View List
				// we.click();
				// System.out.println("Viewing List Test Case passed");
				// Reporter.log("Viewing List Test Case passed");
				// break;
				// }
				// }

				if (searchedItem != null && flagFinalTC)
					reportTokan = "PASS";

				StrTCString = " SrNo=> " + numTCCnt + " " + finalTestCaseName + " Result==> " + reportTokan;
				// Reporter.log("s=> " + StrTCString);
				strFinalTCString = strFinalTCString + StrTCString + "<br>";
				// System.out.println("The finalTestCaseName is " +
				// finalTestCaseName);

				Reporter.log("TestCase End for No=========================================> " + numTCCnt);
				numTCCnt++;

			}

			System.out.println("sTestCaseName=> " + sTestCaseName + " strTestCase=> " + strTestCaseName);
			if (sTestCaseName.toLowerCase().contains(strTestCaseName.toLowerCase())) {
				// System.out.println("sTestCaseName=> " + sTestCaseName + "
				// strTestCase=> " + strTestCase);
				Reporter.log("The strTestCase is " + strTestCaseName);
				// OrderHistorySearchAction.SearchByDate(iTestCaseRow);
				Reporter.log("The OrderHistorySearchBy Date TestCase is passed successfully");
				// break;
			}

			System.out.println("ItestCaseRow= " + iTestCaseRow + " numTCCnt= " + numTCCnt);
			iTestCaseRow--;
		}

		Reporter.log(" ");
		Reporter.log("Final Consolidated Report strFinalTCString =>");
		Reporter.log(strFinalTCString);
		Reporter.log(" ");

		boolean flagTestCase = strFinalTCString.contains("FAIL");

		Assert.assertTrue(!flagTestCase, "All Sub-testcases Passed");

	}

	public static void AllProductsOrderedSearch(String strExcelTab) throws Throwable {
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		String sTestCaseName = "";
		String StrTCString = "";
		String strFinalTCString = "";
		String strSearchByActualValue = null;
		int numTCCnt = 1;

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		// System.out.println("The username / password are " + userName + " / "
		// + password);

		// Reporter.log("Clicking on 'Order History' Tab");
		// OrderHistorySearchPage.AccountANDListTab().click();

		while (iTestCaseRow >= 1) {
			// Reporter.log("Clicking on 'Order Mgmt ' link");
			// OrderHistorySearchPage.OrderMgmtButton().click();

			boolean IsIncluded = false;
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			String strIsIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

			if (!strIsIncluded.equalsIgnoreCase("FALSE"))
				IsIncluded = true;

			if (IsIncluded) {

				String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				// String strSearchByDate =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_SearchByDate);
				//
				// int SearchByValue = ExcelUtils.getRowContains(strTestCase,
				// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				if (!ConstantMain.Is_QA_Environment) {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue);
				} else {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA);
				}
				// String strFromDate = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_StartDate);
				// String strToDate = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_EndDate);
				// String userName = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
				// String password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_Password_QA);

				// finalTestCaseName = getTestCaseName(strTestCase, strSearchBy,
				// strSearchByDate, strSearchByActualValue);

				Reporter.log("");
				Reporter.log("TestCase Started for No=========================================> " + numTCCnt);

				Reporter.log("Clicking on 'Order Mgmt' link... ");
				OrderHistorySearchPage.orderMgmtTileLink().click();

				Reporter.log("Clicking on 'all Products Ordered' link... ");
				OrderHistorySearchPage.allProductsOrderedLink().click();
				Thread.sleep(1000);

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='listings']/ul[1]/li[6]/button", 2);

				Reporter.log("strSearchBy => " + strSearchBy + " strSearchByActualValue=> " + strSearchByActualValue);
				selectSearchByList(strSearchBy);
				Thread.sleep(2000);

				selectSearchByOrderStatusList(strSearchBy, strSearchByActualValue);

				// SelectDateByCriteria(true, strSearchByDate, strFromDate,
				// strToDate);
				// searchItemInGrid("", "15289019");

				Reporter.log("Clicking on 'Search Icon'....");
				OrderHistorySearchPage.searchIcon();
				Reporter.log("Search Icon clicked and Waiting for 10 Sec ...");
				Thread.sleep(3000);

				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p", 2);

				WebElement searchedItem;
				String reportTokan = "FAIL";
				// searchedItem = searchItemInGrid("searchItem", "15289153");
				searchedItem = searchItemInGrid(strSearchBy, strSearchByActualValue);
				// String strSearchedOrderValue = "";

				boolean individualTestCaseResponse = false;
				boolean flagFinalTC = false;

				switch (strSearchBy) {
				case "Order #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "Item #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "Mfr Part #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "PO #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "Shipping Address":
					if (searchedItem != null) {
						searchedItem.click();
						Thread.sleep(1000);
						OrderHistorySearchPage.OrderHistoryGenericLink().click();
						Thread.sleep(2000);

						// String content =
						// driver.findElement(By.tagName("body")).getText();
						// System.out.println(content);

						individualTestCaseResponse = CommonMethods.verifyTextPresent(strSearchByActualValue);
						if (individualTestCaseResponse) {
							System.out.println("Test Case Passed for " + strSearchBy);
							Reporter.log("Test Case Passed for " + strSearchBy);
						} else {
							System.out.println("Test Case Failed for " + strSearchBy);
							Reporter.log("Test Case Failed for " + strSearchBy);
						}
						flagFinalTC = individualTestCaseResponse;

					} else {
						flagFinalTC = false;
						System.out.println("No Data Found. Test Case Failed for " + strSearchBy);
						Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
					}
					break;

				case "Order Status":
					if (searchedItem != null) {
						flagFinalTC = true;
					} else {
						flagFinalTC = false;
						System.out.println("No Data Found. Test Case Failed for " + strSearchBy);
						Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
					}
					break;
				}

				// if (!strSearchBy.contains("Order Status")) {
				// System.out.println("searchedItem.getText()=> " +
				// searchedItem.getText());
				// String strSearchedStatus =
				// searchedItem.findElement(By.xpath("//*[@id='listings']/ul/li[5]"))
				// .getText();
				// System.out.println("strSearchedStatus=> " +
				// strSearchedStatus);
				//
				// //
				// Assert.assertTrue(searchedItem.getText().contains(new_ListName),
				// // " Item found ");
				// System.out.println(" ");
				// }
				//
				// List<WebElement> refList =
				// searchedItem.findElements(By.tagName("a"));
				// for (WebElement we : refList) {
				// System.out.println(we.getAttribute("href"));
				// String[] bits =
				// we.getAttribute("href").toString().split("=");
				// int value = Integer.valueOf(bits[bits.length - 1]);
				// System.out.println("href Value=> " + value);
				//
				// if
				// (we.getAttribute("href").toString().trim().contains("editShoppingList")
				// && strSearchBy == "editlist") {
				// // edit list
				// Reporter.log("Editing Shoppping List");
				// we.click();
				// Thread.sleep(1000);
				//
				// String strupdated = new_ListName + "_Updated";
				// MyShoppingListsAction.EnterListValue(strupdated);
				// MyShoppingListsPage.myShoppingListsLnk().click();
				// searchedItem = searchItemInGrid("addedit",
				// strupdated);
				// System.out.println("after => " +
				// searchedItem.getText() + "searchedItem=> " +
				// strupdated);
				// Assert.assertTrue(searchedItem.getText().contains(strupdated),
				// "Edited Item found ");
				// System.out.println("Edit List Test Case Verification
				// Test Case passed in Reverification");
				// Reporter.log("Edit List Test Case passed in
				// Reverification");
				// break;
				// } else if
				// (we.getAttribute("href").toString().trim().contains("viewList")
				// && strSearchBy == "addlist") {
				// // View List
				// we.click();
				// System.out.println("Viewing List Test Case passed");
				// Reporter.log("Viewing List Test Case passed");
				// break;
				// }
				// }

				if (searchedItem != null && flagFinalTC)
					reportTokan = "PASS";

				StrTCString = " SrNo=> " + numTCCnt + " " + finalTestCaseName + " Result==> " + reportTokan;
				// Reporter.log("s=> " + StrTCString);
				strFinalTCString = strFinalTCString + StrTCString + "<br>";
				// System.out.println("The finalTestCaseName is " +
				// finalTestCaseName);

				Reporter.log("TestCase End for No=========================================> " + numTCCnt);
				numTCCnt++;
			}

			System.out.println("sTestCaseName=> " + sTestCaseName + " strTestCase=> " + strTestCase);
			if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {
				// System.out.println("sTestCaseName=> " + sTestCaseName + "
				// strTestCase=> " + strTestCase);
				Reporter.log("The strTestCase is " + strTestCase);
				// OrderHistorySearchAction.SearchByDate(iTestCaseRow);
				Reporter.log("The OrderHistorySearchBy Date TestCase is passed successfully");
				// break;
			}

			System.out.println("ItestCaseRow= " + iTestCaseRow + " numTCCnt= " + numTCCnt);
			iTestCaseRow--;
		}

		Reporter.log(" ");
		Reporter.log("Final Consolidated Report strFinalTCString =>");
		Reporter.log(strFinalTCString);
		Reporter.log(" ");

		boolean flagTestCase = strFinalTCString.contains("FAIL");

		Assert.assertTrue(!flagTestCase, "All Sub-testcases Passed");
	}

	public static void AllProductsOrderedAndAddItemsIntoCart(String strExcelTab) throws Throwable {
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		String sTestCaseName = "";
		String StrTCString = "";
		String strFinalTCString = "";
		String strSearchByActualValue = null;
		int numTCCnt = 1;

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		// System.out.println("The username / password are " + userName + " / "
		// + password);

		// Reporter.log("Clicking on 'Account AND ListTab' Tab");
		// OrderHistorySearchPage.AccountANDListTab().click();

		while (iTestCaseRow >= 1) {
			// Reporter.log("Clicking on 'Order Mgmt ' link");
			// OrderHistorySearchPage.OrderMgmtButton().click();

			boolean IsIncluded = false;
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			String strIsIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

			if (!strIsIncluded.equalsIgnoreCase("FALSE"))
				IsIncluded = true;

			if (IsIncluded) {

				String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				// String strSearchByDate =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_SearchByDate);
				//
				// int SearchByValue = ExcelUtils.getRowContains(strTestCase,
				// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				if (!ConstantMain.Is_QA_Environment) {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue);
				} else {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA);
				}
				// String strFromDate = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_StartDate);
				// String strToDate = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_EndDate);
				// String userName = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
				// String password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_Password_QA);

				// finalTestCaseName = getTestCaseName(strTestCase, strSearchBy,
				// strSearchByDate, strSearchByActualValue);

				Reporter.log("");
				Reporter.log("TestCase Started for No=========================================> " + numTCCnt);

				Reporter.log("Clicking on 'Order Mgmt' link... ");
				OrderHistorySearchPage.orderMgmtTileLink().click();

				Reporter.log("Clicking on 'all Products Ordered' link... ");
				OrderHistorySearchPage.allProductsOrderedLink().click();
				Thread.sleep(1000);

				// CommonMethods.waitTillElementIsVisible(driver,
				// "xpath==//*[@id='listings']/ul[1]/li[6]/button", 2);

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='product-container']/div[1]/div[7]/label", 2);

				Reporter.log("strSearchBy => " + strSearchBy + " strSearchByActualValue=> " + strSearchByActualValue);
				selectSearchByList(strSearchBy);
				Thread.sleep(2000);

				selectSearchByOrderStatusList(strSearchBy, strSearchByActualValue);
				// **********sandesh comment
				// SelectDateByCriteria(true, strSearchByDate, strFromDate,
				// strToDate);
				// searchItemInGrid("", "15289019");

				Reporter.log("Clicking on 'Search Icon'....");
				OrderHistorySearchPage.searchIcon();
				Reporter.log("Search Icon clicked and Waiting for 10 Sec ...");
				Thread.sleep(3000);
				// *[@id="product-container"]/div[1]/div[7]/label
				// CommonMethods.waitTillMultipleElementIsVisible(driver,
				// "xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p",
				// 2);

				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='product-container']/div[1]/div[7]/label╧xpath==//*[@id='listings']/p", 2);

				WebElement searchedItem = null;

				// int k = 1;
				String reportTokan = "FAIL";
				// searchedItem = searchItemInGrid("searchItem", "15289153");
				// searchedItem = searchItemInGrid(strSearchBy,
				// strSearchByActualValue);
				searchedItem = (WebElement) AddItemsInGrid();
				// String strSearchedOrderValue = "";

				boolean individualTestCaseResponse = false;
				boolean flagFinalTC = false;

				switch (strSearchBy) {
				case "Order #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "Item #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "Mfr Part #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "PO #":
					flagFinalTC = searchResultVerification(searchedItem, strSearchByActualValue, strSearchBy);
					break;

				case "Shipping Address":
					if (searchedItem != null) {
						searchedItem.click();
						Thread.sleep(1000);
						OrderHistorySearchPage.OrderHistoryGenericLink().click();
						Thread.sleep(2000);

						// String content =
						// driver.findElement(By.tagName("body")).getText();
						// System.out.println(content);

						individualTestCaseResponse = CommonMethods.verifyTextPresent(strSearchByActualValue);
						if (individualTestCaseResponse) {
							System.out.println("Test Case Passed for " + strSearchBy);
							Reporter.log("Test Case Passed for " + strSearchBy);
						} else {
							System.out.println("Test Case Failed for " + strSearchBy);
							Reporter.log("Test Case Failed for " + strSearchBy);
						}
						flagFinalTC = individualTestCaseResponse;

					} else {
						flagFinalTC = false;
						System.out.println("No Data Found. Test Case Failed for " + strSearchBy);
						Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
					}
					break;

				case "Order Status":
					if (searchedItem != null) {
						flagFinalTC = true;
					} else {
						flagFinalTC = false;
						System.out.println("No Data Found. Test Case Failed for " + strSearchBy);
						Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
					}
					break;
				}

				// if (!strSearchBy.contains("Order Status")) {
				// System.out.println("searchedItem.getText()=> " +
				// searchedItem.getText());
				// String strSearchedStatus =
				// searchedItem.findElement(By.xpath("//*[@id='listings']/ul/li[5]"))
				// .getText();
				// System.out.println("strSearchedStatus=> " +
				// strSearchedStatus);
				//
				// //
				// Assert.assertTrue(searchedItem.getText().contains(new_ListName),
				// // " Item found ");
				// System.out.println(" ");
				// }
				//
				// List<WebElement> refList =
				// searchedItem.findElements(By.tagName("a"));
				// for (WebElement we : refList) {
				// System.out.println(we.getAttribute("href"));
				// String[] bits =
				// we.getAttribute("href").toString().split("=");
				// int value = Integer.valueOf(bits[bits.length - 1]);
				// System.out.println("href Value=> " + value);
				//
				// if
				// (we.getAttribute("href").toString().trim().contains("editShoppingList")
				// && strSearchBy == "editlist") {
				// // edit list
				// Reporter.log("Editing Shoppping List");
				// we.click();
				// Thread.sleep(1000);
				//
				// String strupdated = new_ListName + "_Updated";
				// MyShoppingListsAction.EnterListValue(strupdated);
				// MyShoppingListsPage.myShoppingListsLnk().click();
				// searchedItem = searchItemInGrid("addedit",
				// strupdated);
				// System.out.println("after => " +
				// searchedItem.getText() + "searchedItem=> " +
				// strupdated);
				// Assert.assertTrue(searchedItem.getText().contains(strupdated),
				// "Edited Item found ");
				// System.out.println("Edit List Test Case Verification
				// Test Case passed in Reverification");
				// Reporter.log("Edit List Test Case passed in
				// Reverification");
				// break;
				// } else if
				// (we.getAttribute("href").toString().trim().contains("viewList")
				// && strSearchBy == "addlist") {
				// // View List
				// we.click();
				// System.out.println("Viewing List Test Case passed");
				// Reporter.log("Viewing List Test Case passed");
				// break;
				// }
				// }

				if (searchedItem != null && flagFinalTC)
					reportTokan = "PASS";

				StrTCString = " SrNo=> " + numTCCnt + " " + finalTestCaseName + " Result==> " + reportTokan;
				// Reporter.log("s=> " + StrTCString);
				strFinalTCString = strFinalTCString + StrTCString + "<br>";
				// System.out.println("The finalTestCaseName is " +
				// finalTestCaseName);

				Reporter.log("TestCase End for No=========================================> " + numTCCnt);
				numTCCnt++;
			}

			System.out.println("sTestCaseName=> " + sTestCaseName + " strTestCase=> " + strTestCase);
			if (sTestCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {
				// System.out.println("sTestCaseName=> " + sTestCaseName + "
				// strTestCase=> " + strTestCase);
				Reporter.log("The strTestCase is " + strTestCase);
				// OrderHistorySearchAction.SearchByDate(iTestCaseRow);
				Reporter.log("The OrderHistorySearchBy Date TestCase is passed successfully");
				// break;
			}

			System.out.println("ItestCaseRow= " + iTestCaseRow + " numTCCnt= " + numTCCnt);
			iTestCaseRow--;
		}

		Reporter.log(" ");
		Reporter.log("Final Consolidated Report strFinalTCString =>");
		Reporter.log(strFinalTCString);
		Reporter.log(" ");

		boolean flagTestCase = strFinalTCString.contains("FAIL");

		Assert.assertTrue(!flagTestCase, "All Sub-testcases Passed");
	}

	// public static void FeatureManagement(String strExcelTab) throws Throwable
	// {
	// String finalTestCaseName = "";
	// String sMaintTestCaseName = null;
	// int iTestCaseRow = 0;
	// String sTestCaseName = "";
	// String StrTCString = "";
	// String strFinalTCString = "";
	// String strSearchByActualValue = null;
	// int numTCCnt = 1;
	//
	// String FileTestData =
	// PropertyLoader.getInstance().getProperty("FileName");
	// System.out.println("The File Path and name of the file is=> " +
	// FileTestData);
	// ExcelUtils.setExcelFile(FileTestData, strExcelTab);
	// iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
	// ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
	// System.out.println("testcase row is=" + iTestCaseRow);
	//
	// // System.out.println("The username / password are " + userName + " / "
	// // + password);
	//
	// Reporter.log("Clicking on 'Order History' Tab");
	// OrderHistorySearchPage.AccountANDListTab().click();
	//
	// Reporter.log("Clicking on 'FeatureMgmtButtonS' link... ");
	// OrderHistorySearchPage.FeatureMgmtButton().click();
	//
	// Reporter.log("Verifying existatnce of 'My Shopping Lists' link... ");
	// Assert.assertTrue(OrderHistorySearchPage.myShoppingListsLink().isDisplayed(),
	// "'My Shopping Lists' link available");
	//
	// Reporter.log("Verifying existatnce of 'My Product Ratings' link... ");
	// Assert.assertTrue(OrderHistorySearchPage.myProductRatingsLink().isDisplayed(),
	// "'My Product Ratings' link available");
	//
	// Reporter.log("Verifying existatnce of 'Retrieve Quote' link... ");
	// Assert.assertTrue(OrderHistorySearchPage.retrieveQuoteLink().isDisplayed(),
	// "'Retrieve Quote' link available");
	//
	// Reporter.log("Verifying existatnce of 'Manage your email preferences'
	// link... ");
	// Assert.assertTrue(OrderHistorySearchPage.manageYourEemailPreferencesLink().isDisplayed(),
	// "'Manage your email preferences' link available");
	//
	// }

	public static String getTestCaseName(String strTestCase, String strSearchBy, String strSearchByValue,
			String strSortByValue, String strSearchByOrderStatus, String strSearchByOrderCreationDate,
			String strSearchByOrderDeliveryDate) {

		String finalTestCaseName = strTestCase;

		if (strTestCase.trim() != "") {
			finalTestCaseName = strTestCase.trim();
		}
		if (strSearchBy.trim() != "") {
			finalTestCaseName = finalTestCaseName + " _ " + strSearchBy.trim();
		}
		if (strSearchByValue.trim() != "") {
			finalTestCaseName = finalTestCaseName + " -> " + strSearchByValue.trim();
		}
		if (strSortByValue.trim() != "") {
			finalTestCaseName = finalTestCaseName + " _SortBy-> " + strSortByValue.trim();
		}
		if (strSearchByOrderStatus.trim() != "") {
			finalTestCaseName = finalTestCaseName + " _ Order Status-> " + strSearchByOrderStatus.trim();
		}

		if (strSearchByOrderCreationDate.trim() != "") {
			finalTestCaseName = finalTestCaseName + "_ Order creation date-> "
					+ strSearchByOrderCreationDate.toLowerCase().trim();
		}
		if (strSearchByOrderDeliveryDate.trim() != "") {
			finalTestCaseName = finalTestCaseName + "_ Order delivery date-> "
					+ strSearchByOrderDeliveryDate.toLowerCase().trim();
		}

		finalTestCaseName = CommonMethods.getStringTrimmingSpaces(finalTestCaseName);
		System.out.println("The finalTestCaseName  is " + finalTestCaseName);
		return finalTestCaseName;
	}

	public static String getTestCaseName(String strTestCase, String strSearchBy, String strSearchByValue) {

		String finalTestCaseName = strTestCase;

		if (strTestCase.trim() != "") {
			finalTestCaseName = strTestCase.trim();
		}
		if (strSearchBy.trim() != "") {
			finalTestCaseName = finalTestCaseName + "_" + strSearchBy.trim();
		}
		if (strSearchByValue.trim() != "") {
			finalTestCaseName = finalTestCaseName + "_" + strSearchByValue.trim();
		}

		finalTestCaseName = CommonMethods.getStringTrimmingSpaces(finalTestCaseName);
		System.out.println("The finalTestCaseName  is " + finalTestCaseName);
		return finalTestCaseName;
	}

	public static boolean searchDataAtPDPage(WebElement searchedItem, String strSearchByActualValue, String strSearchBy)
			throws Throwable {
		@SuppressWarnings("unused")
		String strSearchedOrderValue = "";
		boolean individualTestCaseResponse = false;
		boolean flagFinalTC = false;

		if (searchedItem != null) {
			strSearchedOrderValue = searchedItem.findElement(By.xpath("//*[@id='listings']/ul/li[4]")).getText();

			searchedItem.click();

			Thread.sleep(1000);

			OrderHistorySearchPage.OrderHistoryGenericLink().click();

			Thread.sleep(1000);

			// String content =
			// driver.findElement(By.tagName("body")).getText();
			// System.out.println(content);

			@SuppressWarnings("unused")
			Map<String, List<String>> mapGetArrays = new HashMap<String, List<String>>();

			mapGetArrays = multipleItemsAtOrderDetailsPage();

			// CommonMethods.verifyItemsAtShoppingCart(mapGetArrays.get("itemKeyList"),
			// mapGetArrays.get("itemNameList"),
			// mapGetArrays.get("priceList"), mapGetArrays.get("qtyList"));

			individualTestCaseResponse = CommonMethods.verifyTextPresent(strSearchByActualValue);

			if (individualTestCaseResponse) {
				System.out.println("Test Case Passed for " + strSearchBy);
				Reporter.log("Test Case Passed for " + strSearchBy);
			} else {
				System.out.println("Test Case Failed for " + strSearchBy);
				Reporter.log("Test Case Failed for " + strSearchBy);
			}
			flagFinalTC = individualTestCaseResponse;

		} else {
			flagFinalTC = false;
			System.out.println("No Data Found. Test Case Failed for " + strSearchBy);
			Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
		}

		return flagFinalTC;
	}

	public static Map<String, List<String>> multipleItemsAtOrderDetailsPage() throws Throwable {
		// String ItemList;
		// int maxProductSearch;
		// int inputItemQty;

		Reporter.log("Verifying multiple Items At OrderDetailsPage...");
		System.out.println("Verifying multiple Items At OrderDetailsPage...");

		// String SearchElement = null;
		// boolean tempItemFoundFlag = false;
		// String[] arraySearchElements = {};
		// int intListLength = 0;
		// String criteria = null;

		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();
		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();

		// boolean isItemKeyMatched = false, isItemNameMatched = false,
		// isPriceMatched = false, isQtyMatched = false,
		// isSingleItemVerified = false, isAllItemVerified = false;
		String strRowElementItemKey = null, strRowElementName = null, strRowElementPrice = null,
				strRowElementQty = null;

		@SuppressWarnings("unused")
		Iterator<String> itrItemKey = null, itrItemName = null, itrQty = null;
		// Iterator<String> itrPrice = null;

		// itrItemKey = tempItemKeyList.iterator();
		// itrItemName = tempItemNameList.iterator();
		// itrPrice = tempPriceList.iterator();
		// itrQty = tempQtyList.iterator();
		//

		int rowCnt = 0;
		// Thread.sleep(1000);
		do {
			// isAllItemVerified = false;
			List<WebElement> tr_collection_Review = getInstance().getDriver().findElements(By.xpath(
					"//*[@id='order-mgmt-body']/div[2]/section[3] //div[contains(@class,'product-ordered grp')]"));
			// Reporter.log("NUMBER OF ROWS IN THIS TABLE = " +
			// rowCnt);
			rowCnt = tr_collection_Review.size();
			System.out.println("NUMBER OF ROWS IN THIS TABLE => " + rowCnt);

			int row_num;
			row_num = 2;

			// String strItemKey = itrItemKey.next();
			// String strName = itrItemName.next();
			// String strPrice = itrPrice.next();
			// String strQty = itrQty.next();

			// String strItemNumber = null;
			for (WebElement trElement : tr_collection_Review) {

				strRowElementItemKey = trElement
						.findElement(
								By.xpath("//*[@id='order-mgmt-body']/div[2]/section[3]/div[" + row_num + "]/div[2]"))
						.getText();

				strRowElementItemKey = trElement
						.findElement(By.xpath("//*[@id='order-mgmt-body']/div[2]/section[3]/div[" + row_num
								+ "] //*[contains(@class,'item-number')]"))
						.getText();

				strRowElementName = trElement.findElement(By.xpath("//*[@id='order-mgmt-body']/div[2]/section[3]/div["
						+ row_num + "] //*[contains(@class,'item-info')]/p[1]/a")).getText();

				strRowElementPrice = trElement.findElement(By.xpath("//*[@id='order-mgmt-body']/div[2]/section[3]/div["
						+ row_num + "] //*[contains(@class,'price')]")).getText();
				// *[@id="order-mgmt-body"]/div[2]/section[3]/div[2]/div[3]
				strRowElementQty = trElement.findElement(By.xpath("//*[@id='order-mgmt-body']/div[2]/section[3]/div["
						+ row_num + "] //*[contains(@class,'quantity')]")).getText();

				// isItemKeyMatched =
				// strRowElementItemKey.toLowerCase().contains(strItemKey.toString().toLowerCase());
				// isItemNameMatched =
				// strRowElementName.toLowerCase().contains(strName.toString().toLowerCase());
				// isPriceMatched =
				// strRowElementPrice.toLowerCase().contains(strPrice.toString().toLowerCase());
				// isQtyMatched =
				// strRowElementQty.toLowerCase().contains(strQty.toString().toLowerCase());

				System.out.println("Verification for Row No---------------------------->" + rowCnt);
				System.out.println("=================>");

				// System.out.println("Comparing strRowElementName=> " +
				// strRowElementName + " strItemKey======>"
				// + strItemKey + "<br> isItemKeyMatched=> " +
				// isItemKeyMatched);
				//
				// System.out.println("Comparing strRowElementName=> " +
				// strRowElementName + " strName======>" + strName
				// + "<br> isItemNameMatched=> " + isItemNameMatched);
				// System.out.println("Comparing strRowElementPrice=> " +
				// strRowElementPrice + " strPrice=> " + strPrice
				// + "<br> isPriceMatched=> " + isPriceMatched);
				// System.out.println("Comparing strRowElementQty=> " +
				// strRowElementQty + " strQty=>" + strQty
				// + "<br> isQtyMatched=> " + isQtyMatched);
				System.out.println("=================>");

				System.out.println("Try with next input item");

				itemKeyList.add(strRowElementItemKey);
				itemNameList.add(strRowElementName);
				priceList.add(strRowElementPrice);
				qtyList.add(strRowElementQty);

				row_num++;
				rowCnt--;
			}
			// itrItemName.hasNext()&&
		} while (rowCnt > 0);

		@SuppressWarnings({ "unchecked", "rawtypes" })
		Map<String, List<String>> map = new HashMap();

		map.put("itemKeyList", itemKeyList);
		map.put("itemNameList", itemNameList);
		map.put("priceList", priceList);
		map.put("qtyList", qtyList);

		return map;
	}

	public static boolean searchResultVerification(WebElement searchedItem, String strSearchByActualValue,
			String strSearchBy) {
		String strSearchedOrderValue = "";
		boolean individualTestCaseResponse = false;
		boolean flagFinalTC = false;

		if (searchedItem != null) {
			strSearchedOrderValue = searchedItem.findElement(By.xpath("//*[@id='listings']/ul/li[4]")).getText();

			System.out.println("strSearchedOrderValue=> " + strSearchedOrderValue);
			System.out.println("strSearchedOrderValue=> " + strSearchedOrderValue + "strSearchByActualValue=> "
					+ strSearchByActualValue);

			individualTestCaseResponse = strSearchedOrderValue.contains(strSearchByActualValue);
			if (individualTestCaseResponse) {
				System.out.println("Test Case Passed for " + strSearchBy);
				Reporter.log("Test Case Passed for " + strSearchBy);
			} else {
				System.out.println("Test Case Failed for " + strSearchBy);
				Reporter.log("Test Case Failed for " + strSearchBy);
			}

			flagFinalTC = individualTestCaseResponse;
		} else {
			flagFinalTC = false;
			System.out.println("No Data Found. Test Case Failed for " + strSearchBy);
			Reporter.log("No Data Found. Test Case Failed for " + strSearchBy);
		}

		return flagFinalTC;
	}

	public static void SearchByDate(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch.Col_TestCaseName);
		// String sSearchBy = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch.Col_SearchBy);
		@SuppressWarnings("unused")
		int SearchByValue = 0;
		SearchByValue = ExcelUtils.getRowContains(strTestCase, ConstantOrderHistorySearch.Col_SearchBy);
		@SuppressWarnings("unused")
		String searchByActualValue = null;
		if (!ConstantMain.Is_QA_Environment) {
			searchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch.Col_SearchValue);
		} else {
			searchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch.Col_SearchValue_QA);
		}
		@SuppressWarnings("unused")
		String strDateValue = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch.Col_DateValue);
		// String strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantOrderHistorySearch.Col_StartDate);
		// String strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantOrderHistorySearch.Col_EndDate);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch.Col_Password);

		System.out.println("The username / password are " + userName + " / " + password);

		// Reporter.log("Clicking on 'Order History' Tab");
		// OrderHistorySearchPage.AccountANDListTab().click();

		Reporter.log("Clicking on 'Order Mgmt ' link");
		OrderHistorySearchPage.orderMgmtTileLink().click();

		// String orderNo = null;
		// boolean SearchItemsFound = false;
		// int cntAvoidInfinityLoop = 8;
		// while (!SearchItemsFound && cntAvoidInfinityLoop > 0) {
		// strFromDate = "03/14/2018";
		// strToDate = "07/12/2019";

		// boolean isTestCaseContainOrderStatus =
		// strTestCase.toLowerCase().contains("OrderStatus".toLowerCase());

		// Reporter.log("sSearchBy => " + sSearchBy + "searchByActualValue => "
		// + searchByActualValue);
		// selectSearchByList(sSearchBy);
		// Thread.sleep(2000);
		// selectSearchByOrderStatusList(sSearchBy, searchByActualValue);
		//
		// SelectDateByCriteria(strDateValue, strFromDate, strToDate);
		// searchItemInGrid("", "15289019");

		Thread.sleep(5000);

		WebElement searchedItem;
		searchedItem = searchItemInGrid2("searchItem", "15289153");
		Assert.assertTrue((searchedItem != null), "OrderHistory Data Found");

	}

	public static void selectSearchByList(String strSearchBy) throws Throwable {

		OrderHistorySearchPage.click_SearchBydropdown();

		List<WebElement> searchByList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.SearchbyList")));

		System.out.println(" searchByList=>" + searchByList);

		ArrayList<String> currentOptions = new ArrayList<String>();

		for (int i = 1; i <= searchByList.size(); i++) {

			currentOptions.add(OrderHistorySearchPage.get_SeachByValue(i).getText());

			System.out.println(" currentOptions.get(" + i + ")=> " + currentOptions.get(i - 1));

			if (currentOptions.get(i - 1).toString().contains(strSearchBy)) {

				OrderHistorySearchPage.get_SeachByValue(i).click();
				System.out.println("Search by-> " + strSearchBy + "  selected");
				Reporter.log("Search by-> " + strSearchBy + "  selected");
				break;
			}
		}
	}

	public static void selectSearchByOrderStatusList(String strSearchBy, String strSearchByActualValue)
			throws InterruptedException {
		System.out.println("strSearchBy  => " + strSearchBy);
		if (strSearchBy.contains("Order Status")) {

			List<WebElement> allElements = getInstance().getDriver()
					.findElements(By.xpath("//*[@id='status-sort']/div/ul/li"));
			// //System.out.println("AllElements=>" + allElements);

			ArrayList<String> currentOptions = new ArrayList<String>();

			for (WebElement element : allElements) {
				currentOptions.add(element.getAttribute("data-txt"));
			}

			for (int i = 0; i < currentOptions.size(); i++) {
				System.out.println("currentOptions.get(" + i + ")=> " + currentOptions.get(i));
				int j = i + 1;
				System.out.println("j= " + j + getInstance().getDriver()
						.findElement(By.xpath("//*[@id='status-sort']/div/ul/li[" + j + "]")).getText());

				if (currentOptions.get(i).toString().equalsIgnoreCase(strSearchByActualValue)) {
					getInstance().getDriver().findElement(By.xpath("//*[@id='status-sort']/div/p")).click();

					getInstance().getDriver().findElement(By.xpath("//*[@id='status-sort']/div/ul/li[" + j + "]"))
							.click();
					System.out.println("Item '" + strSearchByActualValue + "' selected ");
					Reporter.log("Item '" + strSearchByActualValue + "' selected ");
					break;
				}
			}
		} else {
			getInstance().getDriver().findElement(By.xpath("//*[@id='search-fld']"))
					.sendKeys(strSearchByActualValue);
		}
	}

	public static void SelectOrederCreationDateByCriteria(String selectDateCriteria, String strStartDate,
			String strEndDate) throws Throwable {
		if (selectDateCriteria != "") {
			System.out.println("Selecting a Date Selection Type...");
			Reporter.log("Selecting a Date Selection Type-> " + selectDateCriteria.toLowerCase());
			Reporter.log("Clicking on Calender MainControl...");

			OrderHistorySearchPage.click_OrderCreationDateCalenderListBox();

			System.out.println("selectCriteria=>" + selectDateCriteria);

			switch (selectDateCriteria) {
			case "TODAY":
				OrderHistorySearchPage.click_OrderCreationDateToday();
				break;
			case "YESTERDAY":
				// **for rectifiction of failure 26 oct 2023
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"orderhistoryyesterdayordercreationdatebfryesyerdayclick");
				OrderHistorySearchPage.click_OrderCreationDateYesterday();
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"orderhistoryyesterdayordercreationdateaftryesyerdayclick");

				break;

			case "LAST30DAYS":
				OrderHistorySearchPage.click_OrderCreationDateLastDays();
				break;
			case "THISMONTH":
				OrderHistorySearchPage.click_OrderCreationDateThisMonth();
				break;
			case "LASTMONTH":
				OrderHistorySearchPage.click_OrderCreationDateLastMonth();
				break;
			case "CUSTOMRANGE":
				if (strStartDate != "" && strEndDate != "") {
					OrderHistorySearchPage.click_OrderCreationDateCustomRange();

					selectDate(getInstance().getDriver(), strStartDate, strEndDate);

				} else {
					Reporter.log("Input StartDate and EndDate are not avaibale ");
				}

				break;
			}
			Thread.sleep(2000);

		} else {
			Reporter.log("Input DateCriteria is not available");
		}

	}

	public static void SelectDeliveryDateByCriteria(String selectDateCriteria, String strStartDate, String strEndDate)
			throws Throwable {
		if (selectDateCriteria != "") {
			System.out.println("Selecting a Date Selection Type...");
			Reporter.log("Selecting a Date Selection Type-> " + selectDateCriteria.toLowerCase());
			Reporter.log("Clicking on Calender MainControl...");

			OrderHistorySearchPage.click_OrderDeliveryDateCalenderListBox();

			System.out.println("selectCriteria=>" + selectDateCriteria);

			switch (selectDateCriteria) {
			case "TODAY":
				OrderHistorySearchPage.click_OrderDeliveryDateToday();
				break;
			case "YESTERDAY":
				OrderHistorySearchPage.click_OrderDeliveryDateYesterday();
				break;

			case "LAST30DAYS":
				OrderHistorySearchPage.click_OrderDeliveryDateLastDays();
				break;
			case "THISMONTH":
				OrderHistorySearchPage.click_OrderDeliveryDateThisMonth();
				break;
			case "LASTMONTH":
				OrderHistorySearchPage.click_OrderDeliveryDateLastMonth();
				break;
			case "CUSTOMRANGE":
				if (strStartDate != "" && strEndDate != "") {
					OrderHistorySearchPage.click_OrderDeliveryDateCustomRange();

					selectDate(getInstance().getDriver(), strStartDate, strEndDate);

				} else {
					Reporter.log("Input StartDate and EndDate are not avaibale ");
				}

				break;
			}
			Thread.sleep(4000);

		} else {
			Reporter.log("Input DateCriteria is not available");
		}

	}

	public static void SelectCalenderDate(String strStartDate, String strEndDate) {

		Reporter.log("Selecting  StartDate=> " + strStartDate + " & EndDate=> " + strEndDate);
		OrderHistorySearchPage.SelectStartDate(strStartDate);

		// Reporter.log("Selecting EndDate=> " + strEndDate);
		OrderHistorySearchPage.SelectEndDate(strStartDate, strEndDate);

		Reporter.log("Clicking 'Apply' button");
		OrderHistorySearchPage.Cal_ApplyBtn().click();
	}

	/**
	 * Execute.
	 *
	 * @param iTestCaseRow
	 *            the i test case row
	 * @param SearchByValue
	 *            the Search by value
	 * @throws Throwable
	 *             the exception
	 */

	public static void OrderHistorySearchByValue(int iTestCaseRow, int SearchByValue) throws Throwable {

		String sSearchBy = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch.Col_SearchBy);
		Log.info("The Data is read through excel");
		System.out.println("The Searh by value is :" + sSearchBy);
		String SearchByActualValue = null;

		if (!ConstantMain.Is_QA_Environment) {
			SearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch.Col_SearchValue);
		} else {
			SearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch.Col_SearchValue_QA);
		}

		Reporter.log("Clicking on TrackOrder");
		OrderHistorySearchPage.clickTrackOrder().click();

		String orderNo = OrderHistorySearchPage.clickOnOrderNo().getText();
		Reporter.log("Clicking on the OrderNo=> " + orderNo);

		Log.info("The Data is read through excel for searh by value");

		OrderHistorySearchPage.OrderHistoryLink();
		Log.info("The Order history link is found");
		if ((sSearchBy).contains("Order #")) {
			OrderHistorySearchPage.OrderHistoryLinkSearchId(SearchByValue);
			Reporter.log("Step 4:The Search key is entered in the serach by SearchBy field => " + sSearchBy);

			OrderHistorySearchPage.OrderHistoryLinkSearchValue().sendKeys(orderNo);
			Reporter.log("Step 5:The Search By value is entered in the serach by value field=> " + SearchByActualValue);
		} else {
			OrderHistorySearchPage.OrderHistoryLinkSearchId(SearchByValue);
			Reporter.log("Step 4:The Search key is entered in the serach by SearchBy field => " + sSearchBy);

			OrderHistorySearchPage.OrderHistoryLinkSearchValue().sendKeys(SearchByActualValue);
			Reporter.log("Step 5:The Search By value is entered in the serach by value field=> " + SearchByActualValue);

		}

		Reporter.log("Click on Search Button");
		OrderHistorySearchPage.OrderHistorySearchButton().click();

		if (!OrderHistorySearchPage.isSearchDataDisplayed()) {
			switchRadioButton();
			OrderHistorySearchPage.OrderHistorySearchButton().click();
			Thread.sleep(2000);
		}

		Assert.assertTrue(OrderHistorySearchPage.isSearchDataDisplayed(), "Search Data Found");

		String strOrderNo = OrderHistorySearchPage.OrderHistoryLinkSearchOrder().getText();
		String strOrderAmt = AllProductsOrderedSearchByPage.allProductsOrderedAmtLink().getText();
		String strOrderStatus = AllProductsOrderedSearchByPage.allProductsOrderedStatusLink().getText();

		OrderHistorySearchPage.OrderHistoryLinkSearchOrder().click();
		Reporter.log("Step 6:The OrderHistory serach is clicked");
		Log.info("The search button is clicked");

		Thread.sleep(2000);
		Reporter.log("Step 7:The Verifying Data");

		String strOrderNoAtResult = AllProductsOrderedSearchByPage.OrderNoAtResult().getText();
		String strOrderAmtAtResult = AllProductsOrderedSearchByPage.OrderAmtAtResult().getText();
		String strOrderStatusAtResult = AllProductsOrderedSearchByPage.OrderStatusAtResult().getText();

		Assert.assertTrue(strOrderNoAtResult.contains(strOrderNo), "Order No Verified ");
		Assert.assertTrue(strOrderAmtAtResult.contains(strOrderAmt), "Order No Verified ");
		Assert.assertTrue(strOrderStatusAtResult.contains(strOrderStatus), "Order No Verified ");
	}

	public static void OrdersAwaitingMyApprovalMethod() throws InterruptedException {

		Reporter.log("Clicking on OrdersAwaitingMyApproval link");
		OrderHistorySearchPage.OrdersAwaitingMyApproval().click();
		Reporter.log("OrdersAwaitingMyApproval link clicked");

		Reporter.log("Clicking on OrdersAwaitingMyApprovalOrderNo link");

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='actinfo_orders']/div/table/tbody/tr[1]/td[1]/a"))) {

			OrderHistorySearchPage.OrdersAwaitingMyApprovalOrderNo().click();
			Reporter.log("OrdersAwaitingMyApprovalOrderNo link clicked");

			OrderHistorySearchPage.OrderApproveButton().click();
			Thread.sleep(2000);

			OrderHistorySearchPage.OrderComfirmYesButton().click();

			Reporter.log("Clicking on OrdersAwaitingMyApproval Verified");
		} else {
			Reporter.log("Order Number is not available for approval");
			System.out.println("Order Number is not available for approval");
			Assert.assertTrue(
					CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[@id='actinfo_orders']/div/table/tbody/tr[1]/td[1]/a")),
					"Order No is available for approval");
		}
	}

	public static void OrderHistorySearchPagination(int iTestCaseRow, int SearchByValue) throws Throwable {

		String sSearchBy = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch.Col_SearchBy);
		Log.info("The Data is read through excel");
		System.out.println("The Searh by value is :" + sSearchBy);
		String SearchByActualValue = null;

		if (!ConstantMain.Is_QA_Environment) {
			SearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch.Col_SearchValue);
		} else {
			SearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch.Col_SearchValue_QA);
		}

		Reporter.log("The Data is read through excel for searh by value");

		OrderHistorySearchPage.OrderHistoryLink();

		Reporter.log("The Order history link is found");

		OrderHistorySearchPage.OrderHistoryLinkSearchId(SearchByValue);
		Reporter.log("Step 4:The Search key is entered in the serach by SearchBy field => " + sSearchBy);

		OrderHistorySearchPage.OrderHistoryLinkSearchValue().sendKeys(SearchByActualValue);
		Reporter.log("Step 5:The Search By value is entered in the serach by value field=> " + SearchByActualValue);

		Reporter.log("Click on Search Button");
		OrderHistorySearchPage.OrderHistorySearchButton().click();

		if (!OrderHistorySearchPage.isSearchDataDisplayed()) {
			switchRadioButton();
			OrderHistorySearchPage.OrderHistorySearchButton().click();
			Thread.sleep(2000);
		}

		Assert.assertTrue(OrderHistorySearchPage.isSearchDataDisplayed(), "Search Data Found");

		String strOrderNo = AllProductsOrderedSearchByPage.AllProductsOrderHistoryFirstOrder().getText();
		String strOrderAmt = AllProductsOrderedSearchByPage.allProductsOrderedAmtLink().getText();
		String strOrderStatus = AllProductsOrderedSearchByPage.allProductsOrderedStatusLink().getText();

		OrderHistorySearchPage.OrderHistoryLinkSearchOrder().click();
		Reporter.log("Step 6:The OrderHistory serach is clicked");
		Log.info("The search button is clicked");

		Thread.sleep(2000);
		Reporter.log("Step 7:The Verifying Data");

		String strOrderNoAtResult = AllProductsOrderedSearchByPage.OrderNoAtResult().getText();
		String strOrderAmtAtResult = AllProductsOrderedSearchByPage.OrderAmtAtResult().getText();
		String strOrderStatusAtResult = AllProductsOrderedSearchByPage.OrderStatusAtResult().getText();

		Assert.assertTrue(strOrderNoAtResult.contains(strOrderNo), "Order No Verified ");
		Assert.assertTrue(strOrderAmtAtResult.contains(strOrderAmt), "Order No Verified ");
		Assert.assertTrue(strOrderStatusAtResult.contains(strOrderStatus), "Order No Verified ");

	}

	public static void switchRadioButton() throws Throwable {
		if (ConstantMain.IS_BUSINESSUSER && CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//input[@type='radio'and@name='searchScope' and@value='myOrders']"))) {
			if (OrderHistorySearchPage.isMyOrders().isSelected()) {
				OrderHistorySearchPage.isCompanyOrders().click();
			} else {
				OrderHistorySearchPage.isMyOrders().click();
			}
		}
	}

	public WebElement searchAddItemsIntoCartGrid(String strFlag, String strSearch) throws Throwable {
		boolean seachFlag = false;
		boolean seachFlagOrderStatus = false;
		boolean isSearchDataFound = false;
		// boolean isRewindFlagTrue = false;
		boolean isExit = false;
		// int intSel = -1;
		int paginationRowsCount = 0;
		List<WebElement> tr_collection_Lists;
		// boolean isLeftArrowVisible = false;
		// boolean isRightArrowVisible = false;
		int k = 1;
		// int m = 0;
		// int n = 0;
		WebElement retElement = null;

		String new_ListName = strSearch;
		@SuppressWarnings("unused")
		int j = 2;
		// String strArrowPara = " ";
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@class='float-label-txt']"));

		isSearchDataFound = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='product-container']"));

		// System.out.print("No of Row's paginationRowsCount=> " +
		// paginationRowsCount);
		// Reporter.log("No of Row's paginationRowsCount=> " +
		// paginationRowsCount);

		do {
			if (isSearchDataFound) {
				if (paginationRowsCount >= 1) {

				}

				tr_collection_Lists = getInstance().getDriver()
						.findElements(By.xpath("//*[@id='product-container']/div"));
				System.out.println("No of Rows => " + tr_collection_Lists.size());

				Thread.sleep(2000);
				@SuppressWarnings("unused")
				int row_num, col_num, cnt;
				cnt = 0;
				row_num = 1;
				for (WebElement trElement : tr_collection_Lists) {
					System.out.println(" row_num=> " + row_num + " trElement=> " + trElement.getText());

					// String strSearchByActualValue = strSearch;
					// String strSearchBy = strFlag;
					// boolean individualTestCaseResponse = false;
					// if (!strFlag.equalsIgnoreCase("Order Status")) {
					if (paginationRowsCount == 1) {
						// ============== Start Waiting for back Button

						seachFlag = trElement.getText().contains(new_ListName);

						if (seachFlag) {
							retElement = trElement;
							isExit = true;
							// break;
						}
						break;

					} else {
						List<WebElement> td_collection = trElement
								.findElements(By.xpath("//*[@id='product-container']/div[" + row_num + "]"));
						System.out.println("NUMBER OF COLUMNS=" + td_collection.size());

						col_num = 1;
						for (WebElement tdElement : td_collection) {
							System.out.println(
									"row # " + row_num + ", col # " + col_num + " text=" + tdElement.getText());
							String strStatusItem = tdElement.getAttribute("class").toString();
							boolean strColFound = strStatusItem.equalsIgnoreCase("status");
							System.out.println("strStatusItem=> " + strStatusItem + " strColFound=> " + strColFound);
							String actualStatus = tdElement.getText();
							System.out.println("actualStatus=> " + actualStatus + " new_ListName=> " + new_ListName);

							if (strColFound) {
								seachFlagOrderStatus = actualStatus.equalsIgnoreCase(new_ListName);
								if (seachFlagOrderStatus) {
									System.out.println("ActualStatus => " + actualStatus + " with Expected=> "
											+ new_ListName + " 'Matched'");
									Reporter.log("ActualStatus => " + actualStatus + " with Expected=> " + new_ListName
											+ " 'Matched'");
									retElement = tdElement;
									// isExit = true;
									// break;
								} else {
									System.out.println("ActualStatus ==> " + actualStatus + " with Expected==> "
											+ new_ListName + " Not 'Matched'");
									Reporter.log("ActualStatus ==> " + actualStatus + " with Expected==> "
											+ new_ListName + " Not 'Matched'");
									// isExit = true;
									// break;
								}
							}
							col_num++;
						}
					}
					// if (isExit)
					// break;
					row_num++;
				}
				if (k == 3)
					isExit = true;

				if (isExit)
					break;
				j++;

			}
		} while (isSearchDataFound && paginationRowsCount > 0 && paginationRowsCount >= 10 && !seachFlag && !isExit);

		return retElement;
	}

	public static List<String> selectItemsAtSearchResults() throws Throwable {
		// String textForItemNo = "";

		// String itemKeyList ="";
		List<String> itemKeyList = new ArrayList<>();

		for (int j = 1; j <= 2; j++) {
			String strItemKey = getInstance().getDriver().findElement(By.xpath("//*[@id='product-container']/div[" + j + "]/div[2]/a"))
					.getText();

			System.out.println("ItemNo=>" + strItemKey);

			boolean isItemSelected = OrderHistorySearchPage.forCheckBoxToAddItems(j).isSelected();

			if (!isItemSelected) {
				OrderHistorySearchPage.forCheckBoxToAddItemsForClick(j);
				Thread.sleep(1000);
			}
			itemKeyList.add(strItemKey);
			// itemKeyList.add(
			// driver.findElement(By.xpath("//*[@id='product-container']/div[" +
			// j + "]/div[2]/a")).toString());
			// textForItemNo = strItemKey + "+" + strItemKey;

		}
		return itemKeyList;

	}

	public static WebElement searchItemInGrid2(String strFlag, String strSearch) throws Throwable {
		boolean seachFlag = false;
		boolean isPaginationAvailable = false;
		boolean isRewindFlagTrue = false;
		boolean isExit = false;
		int intSel = -1;
		int Paginationcount = 0;
		List<WebElement> tr_collection_Lists;
		@SuppressWarnings("unused")
		boolean isleftArrowVisible = false;
		boolean isrightArrowVisible = false;
		int k = 1;
		int m = 0;
		int n = 0;
		WebElement retElement = null;
		String strSelparag = null;
		// int intSelparag = 0;

		String new_ListName = strSearch;
		int j = 2;
		@SuppressWarnings("unused")
		String strArrowPara = "";

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@class='float-label-txt']"));

		List<WebElement> pagination = getInstance().getDriver().findElements(By.xpath("//*[@id='listings']/ul"));
		Paginationcount = pagination.size(); // *[@id="paging"]/div

		isPaginationAvailable = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='dont-show']"));

		System.out.print("No of Rows =>" + Paginationcount);

		do {
			if (Paginationcount >= 10 && isPaginationAvailable) {
				isrightArrowVisible = false;
				if (k == 1) {
					isleftArrowVisible = OrderHistorySearchPage.isLeftArrow2Displayed("<");
					isrightArrowVisible = OrderHistorySearchPage.isRightArrow2Displayed("<");
					strArrowPara = "<";

				} else {
					isleftArrowVisible = OrderHistorySearchPage.isLeftArrow2Displayed(">");
					if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()>2]"))) {
						isrightArrowVisible = OrderHistorySearchPage.isRightArrow2Displayed(">");
						strArrowPara = ">";
					} else {
						// isRewindFlagTrue = true;
						int rewindIndex = Integer.valueOf(getInstance().getDriver()
								.findElement(By.xpath("//*[@id='paging'] //button[contains(@class,'sel')]"))
								.getAttribute("data-page"));
						n = rewindIndex;
					}
				}

				// String Sel = driver
				// .findElement(By.xpath("//*[@id='paging']
				// //button[contains(@class,'sel')]"))
				// .getAttribute("data-page");

				if (j != 1) {
					intSel = Integer.valueOf(getInstance().getDriver()
							.findElement(By.xpath("//*[@id='paging'] //button[contains(@class,'prev-next')]"))
							.getAttribute("data-page"));
				}

				System.out.println(" strSelparag=> " + strSelparag + " intSel=> " + intSel + " k=> " + k + " j=> " + j);

				if (!isRewindFlagTrue) {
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
						isExit = true;
					}
				}
			}

			tr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='listings']/ul"));
			System.out.println("Noof Rows => " + tr_collection_Lists.size());

			Thread.sleep(2000);
			@SuppressWarnings("unused")
			int row_num, cnt;
			cnt = 0;
			row_num = 1;
			for (WebElement trElement : tr_collection_Lists) {
				System.out.println("row_num=> " + row_num + " trElement=> " + trElement.getText());
				if (strFlag == "searchItem") {
					seachFlag = trElement.getText().contains(new_ListName);
					if (seachFlag) {
						System.out.println("Item  Matched==> " + trElement.getText());
						retElement = trElement;
						isExit = true;
						break;
					}
				}
				row_num++;
			}

			j++;
			System.out.println("Clicking Page No => " + k);
			if (intSel != 0 && Paginationcount > 0 && isrightArrowVisible && !seachFlag && !isRewindFlagTrue) {
				Reporter.log("While Forward Pagination; Page No " + k + " available for click");
				// OrderHistorySearchPage.PageNumber(k).click();
				OrderHistorySearchPage.rightArrow(">").click();

			} else {
				Reporter.log("While Reverse Pagination; Page No " + m + " available for click");
				// OrderHistorySearchPage.PageNumber(m).click();
				// OrderHistorySearchPage.leftArrow(strArrowPara).click();
				n--;
				if (isExit)
					break;
			}

			CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
					By.xpath("//*[@class='float-label-txt']"));

			Thread.sleep(5000);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

		} while (Paginationcount > 0 && !seachFlag && !isExit);

		return retElement;
	}

	public static void OrderMgmt_Return(String strExcelTab) throws Throwable {
		// String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";
		// String StrTCString = "";
		// String strFinalTCString = "";
		// String strSearchByActualValue = null;
		// int numTCCnt = 1;

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		// System.out.println("The username / password are " + userName + " / "
		// + password);

		// Reporter.log("Clicking on 'Account AND ListTab' Tab");
		// OrderHistorySearchPage.AccountANDListTab().click();

		Reporter.log("Clicking on 'Order Mgmt' link... ");
		OrderHistorySearchPage.orderMgmtTileLink().click();

		Reporter.log("Clicking on 'Return' link... ");
		OrderHistorySearchPage.returnLink().click();
		Thread.sleep(1000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='returns']/h2", 2);
	}

	public static void orderHistroyPrintOrderDetails(String strExcelTab) throws Throwable {
		// String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		// int numTCCnt = 1;

		// boolean individualTestCaseResponse = false;
		// boolean flagFinalTC = false;
		@SuppressWarnings("unused")
		boolean IsIncluded = false;
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		String strIsIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

		if (!strIsIncluded.equalsIgnoreCase("FALSE"))
			IsIncluded = true;

		// String userName = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
		// String password = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_Password_QA);

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='account-sign-in-out']"))) {

			CommonMethods.accountTab(ConstantURL.lnk_MyOrders);
			Thread.sleep(2000);
		}

		// CommonMethods.deleteAllItemsInShoppingCart();

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='order-mgmt']", 3);

		Reporter.log("Clicking on 'Order Mgmt' link... ");
		OrderHistorySearchPage.orderMgmtTileLink().click();
		Thread.sleep(2000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='listings']/ul[1]/li[6]/button", 3);

		Reporter.log("Search Icon clicked and Waiting for 3 Sec ...");
		Thread.sleep(2000);
		// sandy changes
		// CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
		// "xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p",
		// 5);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p", 2);

		Reporter.log("Clicking on order no");
		OrderHistorySearchPage.orderHistoryFirstOrder();
		Thread.sleep(2000);
		// sandy changes

		// CommonMethods.waitTillMultipleElementIsVisible(driver,
		// "xpath==//*[@id='order-mgmt-body']/div[2]/section[1]/h5╧xpath==//*[@id='print-order']",
		// 5);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='order-mgmt-body']/div[2]/section[1]/h5╧xpath==//*[@id='print-order']", 2);

		boolean isPrintOrderDetailsTextVisisble = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='print-order']"));
		boolean isPrintOrderDetailsBtnExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='print-order']", 2);

		System.out.println("isPrintCartLinkExist=> " + isPrintOrderDetailsBtnExist);

		if (isPrintOrderDetailsTextVisisble && isPrintOrderDetailsBtnExist) {
			Assert.assertTrue(isPrintOrderDetailsBtnExist, "PrintCart Link Exist");

			// As click on Print Link stuck the selenium. So only verifying link
			// 19 mar 2021

			// Reporter.log("Clicking on 'Print Order Details' Btn");
			// OrderHistorySearchPage.printOrderDetailsBtn().click();

		} else {
			Assert.assertTrue(isPrintOrderDetailsBtnExist, "The Print Order Details btn is not found");
		}

	}

	public static void orderHistroyRecentOrders(String strExcelTab) throws Throwable {
		// String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		// String sTestCaseName = "";
		// String StrTCString = "";
		// String strFinalTCString = "";
		//
		// boolean individualTestCaseResponse = false;
		@SuppressWarnings("unused")
		boolean flagFinalTC = false;
		@SuppressWarnings("unused")
		boolean IsIncluded = false;
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		String strIsIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

		if (!strIsIncluded.equalsIgnoreCase("FALSE"))
			IsIncluded = true;

		// String userName = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
		// String password = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_Password_QA);

		CommonMethods.deleteAllItemsInShoppingCart();

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='account-sign-in-out']"))) {

			CommonMethods.accountTab(ConstantURL.lnk_MyOrders);
			Thread.sleep(1000);
		}

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='order-mgmt']", 3);

		Reporter.log("Clicking on 'Order Mgmt' link... ");
		OrderHistorySearchPage.orderMgmtTileLink().click();
		Thread.sleep(2000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='listings']/ul[1]/li[6]/button", 3);

		Reporter.log("Verifying recent orders in row ");
		VerifyRecentOrdersInGrid();
	}

	public static WebElement VerifyRecentOrdersInGrid() throws Throwable {
		int k = 1;
		List<WebElement> tr_collection_Lists;
		WebElement retElement = null;
		String OrderNo = null;
		String OrderNoHeader = null;
		tr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='listings']/ul"));
		System.out.println("No of Rows => " + tr_collection_Lists.size());

		@SuppressWarnings("unused")
		int row_num, cnt;
		cnt = 0;
		row_num = 1;
		int i = 1;
		for (i = 1; i < 2; i++) {
			boolean viewOrderFlag = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
					By.xpath("//*[@id='listings']/ul[" + k + "]/li[6]/button"));

			boolean orderHeaderFlag = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
					By.xpath("//*[@id='order-container']/div[1]/a"));

			if (viewOrderFlag || orderHeaderFlag) {

				// System.out.println("Item=> " + trElement.getText());
				OrderNo = getInstance().getDriver().findElement(By.xpath("//*[@id='listings']/ul[" + k + "]/li[4]"))
						.getText();
				System.out.println("Order no=> " + OrderNo);

				if (viewOrderFlag = true) {
					Reporter.log("Clicking on view button");

					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath("//*[@id='listings']/ul[" + k + "]/li[6]/button"));

					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//*[@id='listings']/ul[" + k + "]/li[6]/button", 4);
					// getInstance().getDriver()
					// .findElement(By.xpath("//*[@id='listings']/ul[" + k +
					// "]/li[6]/button")).click();

					OrderHistorySearchPage.orderHistoryViewBtn(k);

					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//*[@id='order-container']/div[1]/a/p[4]/span", 3);

					OrderNoHeader = OrderHistorySearchPage.OrderNoHeader().getText();
					System.out.println("Order no on header=> " + OrderNoHeader);

					Assert.assertTrue(OrderNo.contentEquals(OrderNoHeader),
							"Order no " + OrderNo + "  has matched with " + OrderNoHeader);

				} else {
					Assert.assertTrue(OrderNo.contentEquals(OrderNoHeader),
							"Order no " + OrderNo + "  has matched with " + OrderNoHeader);
				}
				Reporter.log("Clicking on recent order ");
				OrderHistorySearchPage.OrderNoHeader().click();

				boolean isOrderDetailsDisplayed = OrderHistorySearchPage.OrderDetails().isDisplayed();

				if (isOrderDetailsDisplayed) {
					Reporter.log("The Order details page is found ");

					Assert.assertTrue(isOrderDetailsDisplayed, "Order details page is found");
				} else {

					Reporter.log("The Order details page is Not found ");
				}

				Reporter.log("Clicking on view order history link");
				OrderHistorySearchPage.RecentOrderViewOrderHistoryLink().click();

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='listings']/ul[" + k + "]/li[6]/button", 3);
			}

			row_num++;
			k++;
		}

		return retElement;
	}

	public static void orderHistroyPrintInvoiceShippedOrders(String strExcelTab) throws Throwable {
		// String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		// String sTestCaseName = "";
		// String StrTCString = "";
		// String strFinalTCString = "";
		String strSearchByActualValue = null;
		int numTCCnt = 1;

		while (iTestCaseRow >= 1) {

			// boolean individualTestCaseResponse = false;
			// boolean flagFinalTC = false;
			boolean IsIncluded = false;
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			String strIsIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

			if (!strIsIncluded.equalsIgnoreCase("FALSE"))
				IsIncluded = true;

			if (IsIncluded) {
				String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				// String strSearchByDate =
				// ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_SearchByDate);

				// int SearchByValue = ExcelUtils.getRowContains(strTestCase,
				// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
				if (!ConstantMain.Is_QA_Environment) {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue);
				}
				if (!ConstantMain.Is_CA_Locale) {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA);
				} else {
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA_CA);
				}
				// String strFromDate = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_StartDate);
				// String strToDate = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_EndDate);
				// String userName = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
				// String password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_Password_QA);

				// finalTestCaseName = getTestCaseName(strTestCase, strSearchBy,
				// strSearchByDate, strSearchByActualValue);

				Reporter.log("");
				Reporter.log("TestCase Started for No=========================================> " + numTCCnt);

				CommonMethods.deleteAllItemsInShoppingCart();

				if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath("//*[@id='account-sign-in-out']"))) {

					CommonMethods.accountTab(ConstantURL.lnk_MyOrders);
					Thread.sleep(2000);
				}

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='order-mgmt']", 3);

				Reporter.log("Clicking on 'Order Mgmt' link... ");
				OrderHistorySearchPage.orderMgmtTileLink().click();
				Thread.sleep(2000);

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='listings']/ul[1]/li[6]/button", 3);

				Reporter.log("strSearchBy => " + strSearchBy + " strSearchByActualValue=> " + strSearchByActualValue);
				selectSearchByList(strSearchBy);
				Thread.sleep(2000);

				selectSearchByOrderStatusList(strSearchBy, strSearchByActualValue);

				Reporter.log("Clicking on 'Search Icon'....");
				OrderHistorySearchPage.searchIcon();
				Reporter.log("Search Icon clicked and Waiting for 3 Sec ...");
				Thread.sleep(2000);

				boolean isInvoiveButtonIsExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='order-container']/div[2]/div[1]/div/a", 3);

				System.out.println("isInvoiceButtonExist=> " + isInvoiveButtonIsExist);

				if (isInvoiveButtonIsExist) {
					Assert.assertTrue(isInvoiveButtonIsExist, "The Invoice btn is found");
					Reporter.log("Verified Invoice button");
					break;
					// As click on invoice button stuck the selenium. So only
					// verifying link
					// 19 mar 2021

					// Reporter.log("Clicking on invoice button ");
					// OrderHistorySearchPage.InvoiceButton().click();

				} else {
					Assert.assertTrue(isInvoiveButtonIsExist, "The Invoice btn is not found");
				}

			}
		}
	}

	public static WebElement searchItemInGrid(String strFlag, String strSearch) throws Throwable {
		boolean seachFlag = false;
		boolean seachFlagOrderStatus = false;
		boolean isSearchDataFound = false;
		boolean isRewindFlagTrue = false;
		boolean isExit = false;
		int intSel = -1;
		int paginationRowsCount = 0;
		List<WebElement> tr_collection_Lists;
		boolean isLeftArrowVisible = false;
		boolean isRightArrowVisible = false;
		int k = 1;
		@SuppressWarnings("unused")
		int m = 0;
		int n = 0;
		WebElement retElement = null;

		String new_ListName = strSearch;
		int j = 2;
		String strArrowPara = " ";
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@class='float-label-txt']"));
		List<WebElement> pagination = getInstance().getDriver().findElements(By.xpath("//*[@id='listings']/ul"));
		paginationRowsCount = pagination.size();

		isSearchDataFound = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='listings']"));

		System.out.print("No  of Row's paginationRowsCount=> " + paginationRowsCount);
		Reporter.log("No of Row's paginationRowsCount=> " + paginationRowsCount);

		do {
			if (isSearchDataFound) {
				if (paginationRowsCount >= 1) {

					isRightArrowVisible = false;
					if (k == 1) {
						isLeftArrowVisible = OrderHistorySearchPage.isLeftArrow2Displayed("<");
						isRightArrowVisible = OrderHistorySearchPage.isRightArrow2Displayed("<");
						strArrowPara = "<";
					} else if (k > 1) {

						isLeftArrowVisible = OrderHistorySearchPage.isLeftArrow2Displayed(">");
						if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
								By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()>2]"))) {
							isRightArrowVisible = OrderHistorySearchPage.isRightArrow2Displayed(">");
							strArrowPara = ">";
						} else {
							// isRewindFlagTrue = true;
							int rewindIndex = Integer.valueOf(getInstance().getDriver()
									.findElement(By.xpath("//*[@id='paging'] //button[contains(@class,'sel')]"))
									.getAttribute("data-page"));
							// isrightArrowVisible =
							// OrderHistorySearchPage.isRightArrow2Displayed("<");

							if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By
									.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()<2]"))) {
								// // this code is time being. Waiting for Rao's
								// // checkin code_ parag 15 nov 19
								// isRightArrowVisible =
								// OrderHistorySearchPage.isRightArrow2Displayed("<");
								// strArrowPara = ">";
							} else {
								n = rewindIndex;
								isExit = true;
							}
						}
					}
					// String Sel = driver
					// .findElement(By.xpath("//*[@id='paging']
					// //button[contains(@class,'sel')]"))
					// .getAttribute("data-page");

					if (j != 1 && (isRightArrowVisible || isLeftArrowVisible)) {
						intSel = Integer.valueOf(getInstance().getDriver()
								.findElement(By.xpath("//*[@id='paging']//button[contains(@class,'prev-next')]"))
								.getAttribute("data-page"));
					}
					// System.out.println("intSel=> " + intSel + " k=> " + k + "
					// j=> " + j);
					System.out.println("intSel=> k=> " + k + " j=> " + j);
					if (!isRewindFlagTrue) {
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
							isExit = true;
						}
					}
				}

				tr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='listings']/ul"));
				System.out.println("No of Rows => " + tr_collection_Lists.size());

				Thread.sleep(2000);
				@SuppressWarnings("unused")
				int row_num, col_num, cnt;
				cnt = 0;
				row_num = 1;
				for (WebElement trElement : tr_collection_Lists) {
					System.out.println(" row_num=> " + row_num + " trElement=> " + trElement.getText());

					// String strSearchByActualValue = strSearch;
					// String strSearchBy = strFlag;
					// boolean individualTestCaseResponse = false;
					// if (!strFlag.equalsIgnoreCase("Order Status")) {
					if (paginationRowsCount == 1) {
						// ============== Start Waiting for back Button

						seachFlag = trElement.getText().contains(new_ListName);

						// switch (strFlag) {
						// case "Order #":
						// seachFlag = searchDataAtPDPage(trElement,
						// strSearchByActualValue, strSearchBy);
						// OrderHistorySearchPage.ODBackToOrderHistory().click();
						// Thread.sleep(1000);
						//
						// break;
						//
						// case "Item #":
						// seachFlag = searchDataAtPDPage(trElement,
						// strSearchByActualValue, strSearchBy);
						// break;
						//
						// case "PO #":
						// seachFlag = searchDataAtPDPage(trElement,
						// strSearchByActualValue, strSearchBy);
						// break;
						//
						// case "Shipping Address":
						// seachFlag = searchDataAtPDPage(trElement,
						// strSearchByActualValue, strSearchBy);
						// break;
						//
						// case "Order Status":
						// if (trElement != null) {
						// seachFlag = true;
						// } else {
						// seachFlag = false;
						// System.out.println("No Data Found. Test Case Failed
						// for " + strSearchBy);
						// Reporter.log("No Data Found. Test Case Failed for " +
						// strSearchBy);
						// }
						//
						// break;
						// }
						// ======================== End Waiting for back Button
						if (seachFlag) {
							retElement = trElement;
							isExit = true;
							// break;
						}
						break;

					} else {
						List<WebElement> td_collection = trElement
								.findElements(By.xpath("//*[@id='listings']/ul[" + row_num + "]/li"));
						System.out.println("NUMBER OF COLUMNS=" + td_collection.size());

						col_num = 1;
						for (WebElement tdElement : td_collection) {
							System.out.println(
									"row # " + row_num + ", col # " + col_num + " text=" + tdElement.getText());
							String strStatusItem = tdElement.getAttribute("class").toString();

							boolean strColFound = strStatusItem.equalsIgnoreCase("status");
							System.out.println("strStatusItem=> " + strStatusItem + " strColFound=> " + strColFound);
							String actualStatus = tdElement.getText();
							System.out.println("actualStatus=> " + actualStatus + " new_ListName=> " + new_ListName);

							if (strColFound) {
								seachFlagOrderStatus = actualStatus.equalsIgnoreCase(new_ListName);
								if (seachFlagOrderStatus) {
									System.out.println("ActualStatus => " + actualStatus + " with Expected=> "
											+ new_ListName + " 'Matched'");
									Reporter.log("ActualStatus => " + actualStatus + " with Expected=> " + new_ListName
											+ " 'Matched'");
									retElement = tdElement;
									// isExit = true;
									// break;
								} else {
									System.out.println("ActualStatus ==> " + actualStatus + " with Expected==> "
											+ new_ListName + " Not 'Matched'");
									Reporter.log("ActualStatus ==> " + actualStatus + " with Expected==> "
											+ new_ListName + " Not 'Matched'");
									// isExit = true;
									// break;
								}
							}
							col_num++;
						}
					}
					// if (isExit)
					// break;
					row_num++;
				}
				if (k == 3)
					isExit = true;

				if (isExit)
					break;
				j++;
				System.out.println("Verifying Pagination..." + k);
				if (intSel != 0 && paginationRowsCount > 0 && isRightArrowVisible && !seachFlag && !isRewindFlagTrue) {

					// if (paginationRowsCount > 0 && isRightArrowVisible &&
					// !seachFlag && !isRewindFlagTrue) {

					System.out.println("Clicking Page No... => " + k);
					Reporter.log("While Forward Pagination; Page No " + k + " available for click");

					Thread.sleep(1000);
					// OrderHistorySearchPage.PageNumber(k).click();
					OrderHistorySearchPage.rightArrow(strArrowPara);

					System.out.println("Clicked for 'Next page' so waiting for 10 sec for loading Page...");
					Thread.sleep(3000);

					// CommonMethods.waitForPageLoaded(getInstance().getDriver());
					CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings]/p", 3);

					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath("//*[@class='float-label-txt']"));

					pagination = getInstance().getDriver().findElements(By.xpath("//*[@id='listings']/ul"));
					paginationRowsCount = pagination.size();

					isSearchDataFound = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[@id='dont-show-archive']"));

				} else {
					// Reporter.log("While Reverse Pagination; Page No " + m + "
					// available for click");

					// OrderHistorySearchPage.PageNumber(m).click();
					// OrderHistorySearchPage.leftArrow(strArrowPara).click();
					n--;
					if (!isRightArrowVisible || isExit)
						break;
				}
			}
		} while (isSearchDataFound && paginationRowsCount > 0 && paginationRowsCount >= 10 && !seachFlag && !isExit);

		return retElement;
	}

	public static WebElement searchElementsInRow(String strSearch) throws Throwable {
		boolean searchFlag = false;
		@SuppressWarnings("unused")
		int selectCount = 1;

		List<WebElement> lr_collection_Lists;
		List<WebElement> li_collection_Lists;

		WebElement retElement = null;
		String new_Listelement = strSearch;

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='listings']/ul"));

		lr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='listings']/ul"));
		System.out.println("No of Rows => " + lr_collection_Lists.size());

		li_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='listings']/ul/li"));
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

	public static List<String> AddItemsInGrid() throws Throwable {
		// int k = 0;
		boolean correctItemsonPopup = true;
		boolean shoppingcartpageExist = true;
		// String retElement = null;

		// for (int i = 0; i <k; i++) {

		List<String> itemKeyList = selectItemsAtSearchResults();

		// String strSelectedItemsAtSearchResults =
		// webelementSelectedItemsAtSearchResults.toString();
		// retElement= webelementSelectedItemsAtSearchResults;

		Reporter.log("====================================================");
		Reporter.log("'Add items button ' has been Click<br>");
		OrderHistorySearchPage.AddItemToCartButton().click();
		Thread.sleep(1000);

		// correctItemsonPopup = true;
		// String finalItemsOne = "";
		shoppingcartpageExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@class='left-container']/p", 3);

		if (shoppingcartpageExist) {
			shoppingcartpageExist = true;

			String firstItemNumberonShoppingcart = OrderHistorySearchPage.firstItemNumberShoppingCart().getText();
			firstItemNumberonShoppingcart = firstItemNumberonShoppingcart.replaceAll("[a-zA-Z]", "");
			System.out.println("First item=>" + firstItemNumberonShoppingcart);

			for (String itemKey : itemKeyList) {
				if (itemKey.contains(firstItemNumberonShoppingcart)) {
					Assert.assertTrue(itemKeyList.contains(firstItemNumberonShoppingcart));
					break;
				}
			}

			String secondItemNumberShoppingCart = OrderHistorySearchPage.secondItemNumberShoppingCart().getText();
			secondItemNumberShoppingCart = secondItemNumberShoppingCart.replaceAll("[a-zA-Z]", "");
			System.out.println("second item=>" + secondItemNumberShoppingCart);

			for (String itemKey : itemKeyList) {
				if (itemKey.contains(secondItemNumberShoppingCart)) {
					Assert.assertTrue(itemKeyList.contains(secondItemNumberShoppingCart));
					break;
				}
			}

			Reporter.log("Verified that Correct Items were added into the cart");
			System.out.println("Correct Items are added into the cart");
		}

		else {
			Reporter.log("incorrect items added into cart");
			System.out.println("incorrect items added into cart");
		}

		Reporter.log("<br>Clicking on 'Back 'to Product List");
		Reporter.log("====================================================");
		// SearchResultScreenPage.compareBackToProductLink().click();
		getInstance().getDriver().navigate().back();

		Assert.assertTrue(correctItemsonPopup, "InCorrect Items are loaded in the compare PopUp menu");
		Reporter.log(" ");

		return itemKeyList;

	}

	public static void orderHistroyRecentOrders_FreeFreight(int iTestCaseRow) throws Throwable {

		// String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA);
		String customerTyp = ExcelUtils.getCellData(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate.Col_CustomerType);

		String userName_CU = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_CU);
		String password_CU = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_CU);

		if (customerTyp.equalsIgnoreCase("Business")) {
			Reporter.log("Selecting Customer type=>" + customerTyp);

			Reporter.log("Login to Site...");
			CommonMethods.LoginAndContinueClick(userName, password);
		} else {
			Reporter.log("Selecting Customer type=>" + customerTyp);
			Reporter.log("Login to Site...");
			CommonMethods.LoginAndContinueClick(userName_CU, password_CU);
		}
		Reporter.log("");
		String strOrderNo = "";
		@SuppressWarnings("unused")
		WebElement searchedItem;

		CommonMethods.deleteAllItemsInShoppingCart();

		Reporter.log("Searching data for free freight item");
		CommonMethods.searchCriteriaTextBox().clear();
		CommonMethods.searchCriteriaTextBox().sendKeys("WB184881");
		CommonMethods.SearchBtn();
		LoginAtCheckoutPage.ProductDetailsLink().click();

		Reporter.log("Clicking on Add to cart Btn");
		CommonMethods.addToCart();

		Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");
		CommonMethods.checkOutBtn();

		Reporter.log("Clicking on 'checkOutAtViewCart' Btn");
		CommonMethods.checkOutAtViewCartBtn();

		// LoginAtCheckOutAction.EnterCVV();
		Reporter.log("Clicking on 'Complete Order Btn'");
		CommonMethods.completeOrderBtn_newCheckOut();
		Thread.sleep(1000);
		Reporter.log("After 'Complete Order' button click; verifying post 'CompleteOrder' Validation ");
		CommonMethods.postCompleteOrderValidation();

		Reporter.log("Post Login to Site");
		// CommonMethods.postCheckoutAction(userName, password);

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='checkout-complete-body']/section[1]/h4/span"))) {
			Reporter.log("Validating order details...");
			String strOrderConfimationMessage = CommonMethods.OrderConfimationMessage().getText();
			strOrderNo = CommonMethods.OrderNo().getText();

			if (strOrderConfimationMessage.equalsIgnoreCase("ORDER CONFIRMATION") && !strOrderNo.toString().isEmpty()) {
				System.out.println("Order Confirmed Successfully with Order No=> " + strOrderNo);
				Reporter.log("Order Confirmed Successfully with Order No=> " + strOrderNo);
			} else {
				assertTrue(false, "Order confirmed successfully");
			}
		} else {
			assertTrue(false, "Order confirmed cuccessfully");
		}
		Reporter.log("Clicking on 'view cart' Btn...");
		// FeatureManagementPage.viewCartBtn().click();
		// TimeUnit.SECONDS);
		Thread.sleep(2000);

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='account-sign-in-out']"))) {

			CommonMethods.accountTab(ConstantURL.lnk_MyOrders);
			Thread.sleep(2000);
		}

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='order-mgmt']", 3);

		Reporter.log("Clicking on 'Order Mgmt' link... ");
		OrderHistorySearchPage.orderMgmtTileLink().click();
		Thread.sleep(2000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='listings']/ul[1]/li[6]/button", 3);

		searchedItem = searchElementsInRow(strOrderNo);
		// String strSearchedOrderValue = "";

		Reporter.log("Scrolling & Click on 'Searched Order...");
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
				By.xpath("//*[@id='listings']/ul"));

		// searchedItem.click();
		// Thread.sleep(2000);

		Reporter.log("Clicking on 'OrderHistory HeaderLink...");
		OrderHistorySearchPage.orderHistoryHeaderLink();
		Thread.sleep(2000);

		OrderHistorySearchPage.reorderBtn().click();
		Thread.sleep(2000);

		Reporter.log("Clicking on 'checkOutAtViewCart' Btn");
		CommonMethods.checkOutAtViewCartBtn();

		Reporter.log("Verifying Post Checkout Payment process ...");
		// CommonMethods.actionForCVV();
		// LoginAtCheckOutAction.EnterCVV();

		Reporter.log("Clicking on 'Complete Order Btn'");
		CommonMethods.completeOrderBtn_newCheckOut();
		Thread.sleep(1000);
		Reporter.log("After 'Complete Order' button click; verifying post 'CompleteOrder' Validation ");
		CommonMethods.postCompleteOrderValidation();

	}

	public static void PrintInvoiceVerifyInDB(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		String dbQuery = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

		// select * from PCS_ORDER_TRACKING where division_key=1 and
		// order_key=12139837;

		CommonMethods.LoginAndContinueClick(userName, password);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='order-mgmt']", 3);

		Reporter.log("Clicking on 'Order Mgmt' link... ");
		OrderHistorySearchPage.orderMgmtTileLink().click();
		Thread.sleep(2000);

		// String getResult = "";
		String searchColumnName = "";
		// String QUERY1 = "select * from PCS_ORDER_TRACKING where
		// division_key=1 and order_key='";

		String strOutput = DBConnectAction.getQueryOutput(dbQuery, searchColumnName);

		System.out.println("strOutput=> " + strOutput);
		System.out.println("DB tested");

	}

	public static void orderHistorySearchBy(String strExcelTab, String sTestCaseName) throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		int iTestCaseRow = 0;

		String strSearchByActualValue = null;

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data dile name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		String strTestCaseName = "";
		String userName = "";
		String password = "";
		while (iTestCaseRow >= 1) {

			if (!ConstantMain.Is_CA_Locale) {
				strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
				password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA);
			} else {
				strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_UserName_QA_CA);
				password = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_Password_QA_CA);
			}

			if (sTestCaseName.toLowerCase().contains(strTestCaseName.toLowerCase())) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				Reporter.log("Step 2: The sign in action performed successfully");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				AccountManagementPage.click_OrderHistoryLink();

				break;
			}

			iTestCaseRow--;

		}

		while (iTestCaseRow >= 1) {

			strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			if (sTestCaseName.toLowerCase().contains(strTestCaseName.toLowerCase())) {
				boolean flagIsIncluded = false;
				// String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);

				String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

				if (!isIncluded.equalsIgnoreCase("FALSE"))
					flagIsIncluded = true;

				if (flagIsIncluded) {

					String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchBy);

					// int SearchByValue =
					// ExcelUtils.getRowContains(strTestCaseName,
					// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
					if (!ConstantMain.Is_CA_Locale) {
						strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA);
					} else {
						strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate.Col_SearchValue_QA_CA);
					}

					// finalTestCaseName = getTestCaseName(strTestCaseName,
					// strSearchBy, strSearchByActualValue);

					System.out.println(
							"strSearchBy => " + strSearchBy + " strSearchByActualValue=> " + strSearchByActualValue);
					Reporter.log("strSearchBy =>  " + strSearchBy + "   strSearchByActualValue=>  "
							+ strSearchByActualValue);

					searchByValue(subTcList, objSA, strSearchByActualValue, strSearchBy);
				}
			}
			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();

	}

	public static void orderHistorySearchBy_N24(String strExcelTab, String sTestCaseName) throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		int iTestCaseRow = 0;

		String strSearchByActualValue = null;
		String strTestCaseName = "";
		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data dile name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName,
				ConstantOrderHistorySearch_ValueDate_N24.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		while (iTestCaseRow >= 1) {

			strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_TestCaseName);

			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_CANADA);
			}

			if (sTestCaseName.toLowerCase().contains(strTestCaseName.toLowerCase())) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				Reporter.log("Step 2: The sign in action performed successfully");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				AccountManagementPage.click_OrderHistoryLink();

				break;
			}

			iTestCaseRow--;

		}

		while (iTestCaseRow >= 1) {

			strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_TestCaseName);
			if (sTestCaseName.toLowerCase().contains(strTestCaseName.toLowerCase())) {
				boolean flagIsIncluded = false;
				// String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);

				String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_PROD_USA);

				if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
					isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_UAT_USA);
				} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
					isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_UAT_CANADA);
				} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
					isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_QA_USA);
				} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
					isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_QA_CANADA);
				} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
					isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_PROD_CANADA);
				}

				if (!isIncluded.equalsIgnoreCase("FALSE"))
					flagIsIncluded = true;

				if (flagIsIncluded) {

					String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_PROD_USA);
					strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_SearchValue_PROD_USA);
					// int SearchByValue =
					// ExcelUtils.getRowContains(strTestCaseName,
					// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
					if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_UAT_USA);
						strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchValue_UAT_USA);
					} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_UAT_CANADA);
						strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchValue_UAT_CANADA);
					} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_QA_USA);
						strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchValue_QA_USA);
					} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_QA_CANADA);
						strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchValue_QA_CANADA);
					} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_PROD_CANADA);
						strSearchByActualValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_ValueDate_N24.Col_SearchValue_PROD_CANADA);
					}

					// finalTestCaseName = getTestCaseName(strTestCaseName,
					// strSearchBy, strSearchByActualValue);

					System.out.println(
							"strSearchBy => " + strSearchBy + " strSearchByActualValue=> " + strSearchByActualValue);
					Reporter.log("strSearchBy =>  " + strSearchBy + "   strSearchByActualValue=>  "
							+ strSearchByActualValue);

					searchByValue(subTcList, objSA, strSearchByActualValue, strSearchBy);
				}
			}
			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();

	}

	public static void orderHistoryPrint(int iTestCaseRow) throws Throwable {
		ArrayList<String> orderNumberList = new ArrayList<String>();
		ArrayList<String> orderNumberPresentStatusList = new ArrayList<String>();
		ArrayList<String> selectedOrderCheckboxList = new ArrayList<String>();
		int selectCheckboxLoopcount = 1;
		boolean isItemCheckboxEnabled = false;

		int randomNumber = 0;
		int itemCount = 1;
		int loopCount = 1;
		int paginationCount = 1;
		String userName = "";
		String password = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA_CA);
		}

		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();
		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");

		String strOrderNumberXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 20);

		boolean isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath"),
				5);

		while (isShowMoreItemButtonExist && paginationCount <= 4) {

			OrderHistorySearchPage.click_OrderHistoryShowMoreButton();

			isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath"),
					5);

			paginationCount++;
		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 20);

		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));

		while (selectCheckboxLoopcount < 3 && loopCount <= 10) {

			randomNumber = CommonMethods.getRandomInt(1, itemGridList.size());
			System.out.println("randomNumber--> " + randomNumber);
			if (selectedOrderCheckboxList.isEmpty()) {
				selectedOrderCheckboxList.add(String.valueOf(randomNumber));
			}

			if (!(selectedOrderCheckboxList.contains(String.valueOf(randomNumber))) || itemCount == 1) {
				isItemCheckboxEnabled = OrderHistorySearchPage.get_ItemCheckbox(randomNumber).isEnabled();

				if (isItemCheckboxEnabled) {

					orderNumberList.add(OrderHistorySearchPage
							.get_OrderNumber(randomNumber, stritemGridXpath, strOrderNumberXpath).getText());
					CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "["
									+ randomNumber + "]"
									+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectItemCheckbox")),
							"Itemcheckbox");
					selectedOrderCheckboxList.add(String.valueOf(randomNumber));
					selectCheckboxLoopcount++;
				}
			}
			loopCount++;
		}
		OrderHistorySearchPage.click_PrintLink();

		Thread.sleep(2000);

		Set<String> parent = getInstance().getDriver().getWindowHandles();
		Iterator<String> it = parent.iterator();
		String parentid = it.next();
		String childid = it.next();

		System.out.println("Parag_Tracker_18");
		// Thread.sleep(5000);
		CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "PG_1");

		Reporter.log("Switching to Child Window");

		getInstance().getDriver().switchTo().window(childid);
		Thread.sleep(8000);
		String orderConformationPrintPageUrl = getInstance().getDriver().getCurrentUrl();
		orderConformationPrintPageUrl = orderConformationPrintPageUrl.substring(
				orderConformationPrintPageUrl.lastIndexOf("/") + 1, orderConformationPrintPageUrl.indexOf("?"));

		System.out.println("Parag_Tracker_14");
		System.out.println("Order history-> Order Print page URL-> " + orderConformationPrintPageUrl);

		// driver.close();
		Thread.sleep(4000);
		Reporter.log("Switching to Parent Window");
		getInstance().getDriver().switchTo().window(parentid);

		Thread.sleep(5000);

		System.out.println("Parag_Tracker_1_orderNumberList.size()" + orderNumberList.size());

		for (int i = 0; i < orderNumberList.size(); i++) {

			orderNumberPresentStatusList
					.add(String.valueOf(orderConformationPrintPageUrl.contains(orderNumberList.get(i))));
			System.out.println("Parag_Tracker_1_" + i);
			Thread.sleep(1000);
			CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "PG_1_" + i);
		}
		boolean isOrderNumberNotPresentAtPrintPreviewPage = orderNumberPresentStatusList
				.contains(PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumberCondition"));
		Assert.assertTrue(!isOrderNumberNotPresentAtPrintPreviewPage,
				"Order number-> " + orderConformationPrintPageUrl + " present at 'printpreview page'");
		Reporter.log("Order number-> " + orderConformationPrintPageUrl + " present at 'Print preview page'");
	}

	public static void orderPlaceCancelItem(String strExcelTab) throws Throwable {

		String testCaseName = PropertyLoader.getInstance().getProperty("OrderHistory.TestcaseName");
		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String strOrderNumberXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber");
		String strOrderStatusXpath = PropertyLoader.getInstance().getProperty("OrderHistory.Productorderstatus");
		String strReasonForCancellationListBox = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellationListBox");
		String strReasonForCancellationReasonList = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellation.ReasonList");
		boolean isCancelledOrderStatusPresent = false;
		boolean isOrderNumberPresent = false;
		int iTestCaseRow = 0;
		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);
		ExcelUtils.setExcelFile(FileName, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(testCaseName, ConstantLoginAtCheckout.Col_TestCaseName);
		while (iTestCaseRow >= 1) {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

			if (testCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {

				Log.debug(("iTesrCaseRow1=" + iTestCaseRow));
				LoginAtCheckOutAction.placeOrder(iTestCaseRow);
				break;
			}
			iTestCaseRow--;
		}

		System.out.println("Order number:- " + ConstantMain.PlacedOrderNumber);
		HomePage.click_GlobalLogo();
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 5);

		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
		for (int i = 1; i <= itemGridList.size(); i++) {
			String orderNumber = OrderHistorySearchPage.get_OrderNumber(i, stritemGridXpath, strOrderNumberXpath)
					.getText();
			if (ConstantMain.PlacedOrderNumber.equalsIgnoreCase(orderNumber)) {
				OrderHistorySearchPage.get_CancelOrderButton(i).click();
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox"), 10);
				// List<WebElement> itemCHeckboxList =
				// CommonMethods.getAllElements(driver,
				// By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox")));
				for (int j = 1; j <= itemGridList.size(); j++) {
					CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox") + "["
									+ j + "]"),
							"CancellationWindowItemCheckbox");
				}

				Select_CancellationReason(strReasonForCancellationListBox, strReasonForCancellationReasonList, "");

				OrderHistorySearchPage.click_CancelItemsButton();

				boolean isCancellationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrder.CancellationMessage"), 50);
				Assert.assertTrue(isCancellationMsgPresent,
						"'Order history page'-> Cancel order -> Order cancellation message present");

				Reporter.log("Order cancellation message at web -> "
						+ OrderHistorySearchPage.get_CancellationMsg().getText());

				Thread.sleep(3000);
				isCancelledOrderStatusPresent = OrderHistorySearchPage
						.get_OrderStatus(i, stritemGridXpath, strOrderStatusXpath).getText().equalsIgnoreCase(
								PropertyLoader.getInstance().getProperty("OrderHistory.CancelledItemOrderStatus"));
				Assert.assertTrue(isCancelledOrderStatusPresent,
						"'Order history page' order status changed to cancelled");

				isOrderNumberPresent = true;
				break;
			}
		}

		Assert.assertTrue(isOrderNumberPresent, "'Order history page' order number present");

	}

	public static void orderPlaceCancelItem_N24(String strExcelTab) throws Throwable {

		String testCaseName = PropertyLoader.getInstance().getProperty("OrderHistory.TestcaseName");
		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String strOrderNumberXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber");
		String strOrderStatusXpath = PropertyLoader.getInstance().getProperty("OrderHistory.Productorderstatus");
		String strReasonForCancellationListBox = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellationListBox");
		String strReasonForCancellationReasonList = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellation.ReasonList");
		boolean isCancelledOrderStatusPresent = false;
		boolean isOrderNumberPresent = false;
		int iTestCaseRow = 0;
		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);
		ExcelUtils.setExcelFile(FileName, strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(testCaseName, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		while (iTestCaseRow >= 1) {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);

			if (testCaseName.toLowerCase().contains(strTestCase.toLowerCase())) {

				Log.debug(("iTesrCaseRow1=" + iTestCaseRow));
				LoginAtCheckOutAction.placeOrder_NS24V2(iTestCaseRow);
				break;
			}
			iTestCaseRow--;
		}

		System.out.println("Order number:- " + ConstantMain.PlacedOrderNumber);
		HomePage.click_GlobalLogo();
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 15);

		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
		for (int i = 1; i <= itemGridList.size(); i++) {
			String orderNumber = OrderHistorySearchPage.get_OrderNumber(i, stritemGridXpath, strOrderNumberXpath)
					.getText();
			if (ConstantMain.PlacedOrderNumber.equalsIgnoreCase(orderNumber)) {
				OrderHistorySearchPage.get_CancelOrderButton(i).click();
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox"), 10);
				// List<WebElement> itemCHeckboxList =
				// CommonMethods.getAllElements(driver,
				// By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox")));
				for (int j = 1; j <= itemGridList.size(); j++) {
					CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox") + "["
									+ j + "]"),
							"CancellationWindowItemCheckbox");
				}

				Select_CancellationReason(strReasonForCancellationListBox, strReasonForCancellationReasonList, "");

				OrderHistorySearchPage.click_CancelItemsButton();

				boolean isCancellationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrder.CancellationMessage"), 50);
				Assert.assertTrue(isCancellationMsgPresent,
						"'Order history page'-> Cancel order -> Order cancellation message present");

				Reporter.log("Order cancellation message at web -> "
						+ OrderHistorySearchPage.get_CancellationMsg().getText());

				Thread.sleep(3000);
				isCancelledOrderStatusPresent = OrderHistorySearchPage
						.get_OrderStatus(i, stritemGridXpath, strOrderStatusXpath).getText().equalsIgnoreCase(
								PropertyLoader.getInstance().getProperty("OrderHistory.CancelledItemOrderStatus"));
				Assert.assertTrue(isCancelledOrderStatusPresent,
						"'Order history page' order status changed to cancelled");

				isOrderNumberPresent = true;
				break;
			}
		}

		Assert.assertTrue(isOrderNumberPresent, "'Order history page' order number present");

	}

	public static void orderHistoryCancelItem(int iTestCaseRow) throws Throwable {

		String userName = "";
		String password = "";

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA_CA);
		}

		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		Reporter.log("Step 2: The sign in action performed successfully");
		cancelRandomelySelectedItem();
	}

	public static void orderHistoryCancelItem_N24(int iTestCaseRow) throws Throwable {

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_CANADA);
		}

		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		Reporter.log("Step 2: The sign in action performed successfully");
		cancelRandomelySelectedItem();
	}

	public static void orderHistoryOrderDetailsCancelOrder(int iTestCaseRow) throws Throwable {

		String userName = "";
		String password = "";

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA_CA);
		}

		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		Reporter.log("Step 2: The sign in action performed successfully");
		orderDetailsPageCancelOrder(true);
	}

	public static void orderHistoryOrderDetailsCancelOrder_N24(int iTestCaseRow) throws Throwable {

		String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_CANADA);

		}
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
		// Reporter.log("Step 2: The sign in action performed successfully");
		orderDetailsPageCancelOrder(true);
	}

	public static void cancelRandomelySelectedItem() throws ParseException, Throwable, InterruptedException {
		int randomNumber;
		int pageCount = 1;
		int itemSearchCount = 1;

		boolean isCancelOrderButtonPresent = false;
		boolean isCancelledOrderStatusPresent;
		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String strOrderStatusXpath = PropertyLoader.getInstance().getProperty("OrderHistory.Productorderstatus");
		String strReasonForCancellationListBox = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellationListBox");
		String strReasonForCancellationReasonList = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellation.ReasonList");

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();

		boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 5);

		while (isShowMoreButtonPresent && pageCount <= 4) {
			OrderHistorySearchPage.click_ShowMoreButton();
			isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 5);
			pageCount++;
		}
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 5);

		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
		int orderCount = itemGridList.size();
		do {

			randomNumber = CommonMethods.getRandomInt(1, orderCount);

			// CommonMethods
			// .scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList")
			// + "["
			// + randomNumber + "]" + PropertyLoader.getInstance()
			// .getProperty("OrderHistory.CancelOrderButton")));
			isCancelOrderButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "["
							+ randomNumber + "]"
							+ PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrderButton"),
					2);

			itemSearchCount++;
		} while (!isCancelOrderButtonPresent && itemSearchCount <= 10);

		OrderHistorySearchPage.get_CancelOrderButton(randomNumber).click();

		orderCancellationFlow(strReasonForCancellationListBox, strReasonForCancellationReasonList);

		Thread.sleep(3000);
		isCancelledOrderStatusPresent = OrderHistorySearchPage
				.get_OrderStatus(randomNumber, stritemGridXpath, strOrderStatusXpath).getText()
				.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("OrderHistory.CancelledItemOrderStatus"));

		Assert.assertTrue(isCancelledOrderStatusPresent, "'Order history page' order status changed to cancelled");

	}

	public static void orderCancellationFlow(String strReasonForCancellationListBox,
			String strReasonForCancellationReasonList) throws Throwable, ParseException, InterruptedException {

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox"), 5);
		List<WebElement> itemCheckboxList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox")));
		for (int j = 1; j <= itemCheckboxList.size(); j++) {
			CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By
					.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox") + "[" + j + "]"),
					"CancellationWindowItemCheckbox");
		}

		Select_CancellationReason(strReasonForCancellationListBox, strReasonForCancellationReasonList, "");
		OrderHistorySearchPage.click_CancelItemsButton();

		boolean isCancellationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrder.CancellationMessage"),
				50);
		Assert.assertTrue(isCancellationMsgPresent,
				"'Order history page'-> Cancel order -> Order cancellation message present");
		Reporter.log("Order cancellation message at web-> " + OrderHistorySearchPage.get_CancellationMsg().getText());

	}

	public static void Select_CancellationReason(String elementListBox, String preElementItem, String postElementItem)
			throws Throwable {

		try {

			Thread.sleep(1000);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(elementListBox));

			// CommonMethods.click_ListBox(elementListBox);
			OrderHistorySearchPage.click_CancelOrderSelectReasonListBox(elementListBox);
			Thread.sleep(1000);

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));
			int getRandomNumber = CommonMethods.getRandomInt(1, allItemResults.size());

			String strCancellationReasonXpath = preElementItem + "[" + getRandomNumber + "]" + postElementItem;

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strCancellationReasonXpath));
			Thread.sleep(1000);
			String strCancellationReason = OrderHistorySearchPage.get_ElementName(strCancellationReasonXpath).getText();

			System.out.println("Selecting '" + strCancellationReason + "' at Listbox ...");
			Reporter.log("Selecting '" + strCancellationReason + "' at Listbox ...");
			int i = 1;
			for (WebElement trElement : allItemResults) {

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem));

				if (CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem))) {

					String strItem = trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem))
							.getText().toString();

					if (strItem.equalsIgnoreCase(strCancellationReason)) {

						CommonMethods.clickElement(getInstance().getDriver(),
								By.xpath(preElementItem + "[" + i + "]" + postElementItem), strItem);
						Thread.sleep(1000);
						break;
					}
				} else {
					System.out.println("Doesn't Contains expected Items");

				}
				i++;
			}
		} catch (Exception e) {
			Assert.fail();
		}
	}

	public static void searchByValue(ArrayList<String> subTcList, SoftAssert objSA, String strSearchByActualValue,
			String strSearchBy) throws Throwable, InterruptedException, ParseException {
		selectSearchValue(strSearchByActualValue, strSearchBy);

		// sandy changes
		// CommonMethods.waitTillMultipleElementIsVisible(driver,
		// "xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p",
		// 7);
		Thread.sleep(2000);
		searchByValueValidation(subTcList, objSA, strSearchByActualValue, strSearchBy);
	}

	public static void selectSearchValue(String strSearchByActualValue, String strSearchBy)
			throws Throwable, InterruptedException {
		selectSearchByList(strSearchBy);
		Thread.sleep(1000);

		Reporter.log("Search by value--> " + strSearchByActualValue);
		OrderHistorySearchPage.enter_SearchValue(strSearchByActualValue);

		Reporter.log("Clicking on 'Search Icon'....");
		OrderHistorySearchPage.click_SearchIcon();
		Thread.sleep(5000);
	}

	public static void searchByValueValidation(ArrayList<String> subTcList, SoftAssert objSA,
			String strSearchByActualValue, String strSearchBy) throws ParseException, InterruptedException {
		// String strSearchedOrderValue = "";

		// boolean flagFinalTC = false;

		switch (strSearchBy) {
		case "Order#":
			searchResultbyvalueVerification(strSearchBy, strSearchByActualValue, subTcList, objSA);
			break;

		case "Item#":
			searchResultbyvalueVerification(strSearchBy, strSearchByActualValue, subTcList, objSA);
			break;

		case "Keyword":
			searchResultbyvalueVerification(strSearchBy, strSearchByActualValue, subTcList, objSA);
			break;

		}
	}

	public static void searchResultbyvalueVerification(String strSearchBy, String strSearchByActualValue,
			ArrayList<String> subTcList, SoftAssert objSA) throws ParseException, InterruptedException {
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Reporter.log("Validate search result value-> " + strSearchByActualValue);
		ArrayList<String> searchStatus = new ArrayList<String>();
		boolean issubTestCaseFail;
		// boolean isShowMoreItemButtonExist = false;
		String itemName = "";
		List<WebElement> newProductNameList = null;
		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String strProductDetailsXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ProductName");
		String strOrderNumberXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber");
		Thread.sleep(1000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 15);
		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));

		int ListSize = itemGridList.size();
		int k = 0;
		int dynamicProductListCount = itemGridList.size();
		int loopCount = 1;
		int count = 0;
		int previousListSize = 0;
		while (ListSize > 0 && loopCount <= 4) {

			for (int i = k; i < dynamicProductListCount; i++) {

				switch (strSearchBy) {
				case "Order#":
					boolean isOrderNumberPresent = OrderHistorySearchPage
							.get_OrderNumber(i + 1, stritemGridXpath, strOrderNumberXpath).getText()
							.equals(strSearchByActualValue);
					searchStatus.add(String.valueOf(isOrderNumberPresent));
					break;

				case "Item#":
					itemName = OrderHistorySearchPage
							.get_ProductDetails(i + 1, stritemGridXpath, strProductDetailsXpath).getText().trim();

					boolean isItemkeyPresent = itemName.contains(strSearchByActualValue.trim());
					searchStatus.add(String.valueOf(isItemkeyPresent));
					break;

				case "Keyword":
					itemName = OrderHistorySearchPage
							.get_ProductDetails(i + 1, stritemGridXpath, strProductDetailsXpath).getText().trim()
							.toLowerCase();

					boolean isKeywordPresent = itemName.contains(strSearchByActualValue.trim().toLowerCase());
					searchStatus.add(String.valueOf(isKeywordPresent));
					break;

				}

			}

			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 1)) {
				OrderHistorySearchPage.click_ShowMoreButton();

				newProductNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList")));

				dynamicProductListCount = newProductNameList.size();
				System.out.println("newProductNameList=> " + dynamicProductListCount);
				if (count == 0) {
					k = itemGridList.size();
				} else {
					k = previousListSize;
				}
				previousListSize = newProductNameList.size();
				System.out.println("previousListSize=> " + previousListSize);

				loopCount++;
			} else {

				ListSize = 0;
			}

			count++;
		}
		issubTestCaseFail = searchStatus.contains("false");
		boolean flagNoResultFoundmsg = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.Noresultfoundmsg"), 1);
		if (flagNoResultFoundmsg) {
			issubTestCaseFail = true;

			subTcList.add("Order History->Search by->" + strSearchBy + "->" + strSearchByActualValue
					+ " 'No result found' message displayed=> " + flagNoResultFoundmsg);
			objSA.assertFalse(flagNoResultFoundmsg, "Order History->Search by->" + strSearchBy + "->"
					+ strSearchByActualValue + " 'No result found' message displayed=> ");

		} else {

			subTcList.add("Order History->Search by->" + strSearchBy + "->" + strSearchByActualValue + " works fine=> "
					+ !issubTestCaseFail);
			objSA.assertTrue(!issubTestCaseFail,
					"Order history->Search by->" + strSearchBy + "->" + strSearchByActualValue + " works fine");
		}
	}

	public static void orderHistoryOrderStatus(String strExcelTab) throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		@SuppressWarnings("unused")
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";

		// String strSearchByActualValue = null;

		sMaintTestCaseName = "OrderHistoryFilterbyOrderStatus";

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data file name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);
		String userName = "";
		String password = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA_CA);
		}
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();

		while (iTestCaseRow >= 1) {

			boolean flagIsIncluded = false;
			String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

			if (!isIncluded.equalsIgnoreCase("FALSE"))
				flagIsIncluded = true;

			if (flagIsIncluded) {

				String strSearchByOrderStatus = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate.Col_SearchBy);

				finalTestCaseName = getTestCaseName(strTestCaseName, strSearchByOrderStatus, "");

				Thread.sleep(1000);

				searchByOrderStatus(subTcList, objSA, strSearchByOrderStatus);
			}
			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();
		// Reporter.log(finalTestCaseName + "passed successfully");

	}

	public static void orderHistoryOrderStatus_N24(String strExcelTab) throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		@SuppressWarnings("unused")
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";

		// String strSearchByActualValue = null;

		sMaintTestCaseName = "OrderHistoryFilterbyOrderStatus";

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data file name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_USA);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_CANADA);
		}
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();

		while (iTestCaseRow >= 1) {

			boolean flagIsIncluded = false;
			String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_PROD_USA);
			String strSearchByOrderStatus = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_UAT_USA);
				strSearchByOrderStatus = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_UAT_CANADA);
				strSearchByOrderStatus = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_QA_USA);
				strSearchByOrderStatus = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_QA_CANADA);
				strSearchByOrderStatus = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_PROD_CANADA);
				strSearchByOrderStatus = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchBy_PROD_CANADA);
			}

			if (!isIncluded.equalsIgnoreCase("FALSE"))
				flagIsIncluded = true;

			if (flagIsIncluded) {

				// String strSearchByOrderStatus =
				// ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);

				finalTestCaseName = getTestCaseName(strTestCaseName, strSearchByOrderStatus, "");

				Thread.sleep(1000);

				searchByOrderStatus(subTcList, objSA, strSearchByOrderStatus);
			}
			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();
		// Reporter.log(finalTestCaseName + "passed successfully");

	}

	public static void searchByOrderStatus(ArrayList<String> subTcList, SoftAssert objSA, String strSearchByOrderStatus)
			throws Throwable, InterruptedException, ParseException {
		System.out.println("SearchByOrderStatus => " + strSearchByOrderStatus);
		Reporter.log("SearchByOrderStatus  =>  " + strSearchByOrderStatus);
		boolean isMultipleOrderStatus = false;
		String[] orderStatusArray = strSearchByOrderStatus.split(",");
		if (orderStatusArray.length > 1) {
			isMultipleOrderStatus = true;
		}
		selectOrderStatus(strSearchByOrderStatus, isMultipleOrderStatus);
		// sandy changes
		// CommonMethods.waitTillMultipleElementIsVisible(driver,
		// "xpath==//*[@id='listings']/ul[1]/li[6]/button╧xpath==//*[@id='listings']/p",
		// 7);
		Thread.sleep(7000);
		orderStatusValidation(subTcList, objSA, strSearchByOrderStatus, isMultipleOrderStatus);
	}

	public static void orderStatusValidation(ArrayList<String> subTcList, SoftAssert objSA,
			String strSearchByOrderStatus, boolean isMultipleOrderStatus) throws ParseException, InterruptedException {
		if (isMultipleOrderStatus) {
			searchResultbyOrderStatusVerification(strSearchByOrderStatus, isMultipleOrderStatus, subTcList, objSA);
		} else {
			switch (strSearchByOrderStatus) {
			case "Pending Approval":
				searchResultbyOrderStatusVerification(strSearchByOrderStatus, isMultipleOrderStatus, subTcList, objSA);
				break;

			case "Verification In Process":
				searchResultbyOrderStatusVerification(strSearchByOrderStatus, isMultipleOrderStatus, subTcList, objSA);
				break;

			case "Verified":
				searchResultbyOrderStatusVerification(strSearchByOrderStatus, isMultipleOrderStatus, subTcList, objSA);
				break;

			case "Awaiting Shipment":
				searchResultbyOrderStatusVerification(strSearchByOrderStatus, isMultipleOrderStatus, subTcList, objSA);
				break;

			case "Shipped":
				searchResultbyOrderStatusVerification(strSearchByOrderStatus, isMultipleOrderStatus, subTcList, objSA);
				break;
			case "Delivered":
				searchResultbyOrderStatusVerification(strSearchByOrderStatus, isMultipleOrderStatus, subTcList, objSA);
				break;

			case "Cancelled":
				searchResultbyOrderStatusVerification(strSearchByOrderStatus, isMultipleOrderStatus, subTcList, objSA);
				break;
			}
		}

	}

	public static void selectOrderStatus(String strSearchBy, boolean isMultipleOrderStatus)
			throws Throwable, InterruptedException {
		selectOrderStatusList(strSearchBy, isMultipleOrderStatus);
		Thread.sleep(1000);

		OrderHistorySearchPage.click_Orderstatusdone();

		Thread.sleep(2000);
	}

	public static void selectOrderStatusList(String strSearchBy, boolean flagIsmultipleOrderStatus) throws Throwable {
		String orderStatus = "";
		OrderHistorySearchPage.click_OrderStatusdropdown();
		try {
			List<WebElement> selectedOrderStatusList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("OrderHistory.FilterBy.OrderStatusList.selectedcheckbox")));
			if (!(selectedOrderStatusList.isEmpty())) {
				int selectedOrderStatusCount = selectedOrderStatusList.size();

				for (int i = 0; i < selectedOrderStatusCount; i++) {
					WebElement orderStatusElement = selectedOrderStatusList.get(i);
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), orderStatusElement);
					orderStatusElement.click();
				}
			}
			// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
			// By.xpath(PropertyLoader
			// .getInstance().getProperty("OrderHistory.FilterBy.OrderStatusList.selectedcheckbox")));
			// driver.findElement(By.xpath(
			// PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatusList.selectedcheckbox")))
			// .click();

		} catch (Exception e) {
			System.out.println("Order status not checked");
		}
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatusList"), 20);
		List<WebElement> orderStatusList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatusList")));

		System.out.println(" orderStatusList=>" + orderStatusList.size());

		ArrayList<String> currentOptions = new ArrayList<String>();

		for (int i = 0; i < orderStatusList.size(); i++) {
			orderStatus = OrderHistorySearchPage.get_OrderStatusValue(i + 1).getText();
			currentOptions.add(orderStatus);
			if (flagIsmultipleOrderStatus) {
				if (CommonMethods.getStringTrimmingSpaces(strSearchBy).toLowerCase().trim().contains(
						CommonMethods.getStringTrimmingSpaces(currentOptions.get(i).toString().toLowerCase().trim()))) {

					OrderHistorySearchPage.get_OrderStatuscheckbox(i + 1).click();
					System.out.println("Search by OrderStatus-> " + orderStatus + "  selected");
					Reporter.log("Search by OrderStatus-> " + orderStatus + "  selected");

				}
			} else {
				if (currentOptions.get(i).toString().contains((strSearchBy))) {

					OrderHistorySearchPage.get_OrderStatuscheckbox(i + 1).click();
					System.out.println("Search by OrderStatus-> " + strSearchBy + "  selected");
					Reporter.log("Search by OrderStatus-> " + strSearchBy + "  selected");
					break;
				}
			}
		}

	}

	public static void searchResultbyOrderStatusVerification(String strSearchByOrderStatus,
			boolean isMultipleOrderStatus, ArrayList<String> subTcList, SoftAssert objSA)
			throws ParseException, InterruptedException {

		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Reporter.log("Validate order status-> " + strSearchByOrderStatus);
		ArrayList<String> searchStatus = new ArrayList<String>();
		boolean issubTestCaseFail;
		// boolean isShowMoreItemButtonExist = false;
		boolean isOrderStatusPresent = false;
		String itemOrderStatus = "";
		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String strOrderStatusXpath = PropertyLoader.getInstance().getProperty("OrderHistory.Productorderstatus");
		List<WebElement> newproductOrderstatusList = null;
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 20);
		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
		int ListSize = itemGridList.size();
		System.out.println("ListSize--> " + ListSize);
		int k = 0;
		int dynamicItemGridCount = itemGridList.size();
		int loopCount = 1;
		int count = 0;
		int previousListSize = 0;
		while (ListSize > 0 && loopCount <= 4) {

			for (int i = k; i < dynamicItemGridCount; i++) {

				if (isMultipleOrderStatus) {
					itemOrderStatus = OrderHistorySearchPage
							.get_OrderStatus(i + 1, stritemGridXpath, strOrderStatusXpath).getText().trim();

					isOrderStatusPresent = CommonMethods.getStringTrimmingSpaces(strSearchByOrderStatus).toLowerCase()
							.trim()
							.contains(CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim());
					searchStatus.add(String.valueOf(isOrderStatusPresent));
				} else {
					switch (strSearchByOrderStatus) {
					case "Pending Approval":
						itemOrderStatus = OrderHistorySearchPage
								.get_OrderStatus(i + 1, stritemGridXpath, strOrderStatusXpath).getText().trim();

						isOrderStatusPresent = CommonMethods.getStringTrimmingSpaces(strSearchByOrderStatus)
								.toLowerCase().trim()
								.contains(CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim());
						searchStatus.add(String.valueOf(isOrderStatusPresent));
						break;

					case "Verification In Process":
						itemOrderStatus = OrderHistorySearchPage
								.get_OrderStatus(i + 1, stritemGridXpath, strOrderStatusXpath).getText().trim();

						isOrderStatusPresent = CommonMethods.getStringTrimmingSpaces(strSearchByOrderStatus)
								.toLowerCase().trim()
								.contains(CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim());
						searchStatus.add(String.valueOf(isOrderStatusPresent));
						break;

					case "Verified":
						itemOrderStatus = OrderHistorySearchPage
								.get_OrderStatus(i + 1, stritemGridXpath, strOrderStatusXpath).getText().trim();

						isOrderStatusPresent = CommonMethods.getStringTrimmingSpaces(strSearchByOrderStatus)
								.toLowerCase().trim()
								.contains(CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim());
						searchStatus.add(String.valueOf(isOrderStatusPresent));
						break;
					case "Awaiting Shipment":
						itemOrderStatus = OrderHistorySearchPage
								.get_OrderStatus(i + 1, stritemGridXpath, strOrderStatusXpath).getText().trim();

						isOrderStatusPresent = CommonMethods.getStringTrimmingSpaces(strSearchByOrderStatus)
								.toLowerCase().trim()
								.contains(CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim());
						searchStatus.add(String.valueOf(isOrderStatusPresent));
						break;
					case "Shipped":
						itemOrderStatus = OrderHistorySearchPage
								.get_OrderStatus(i + 1, stritemGridXpath, strOrderStatusXpath).getText().trim();

						isOrderStatusPresent = CommonMethods.getStringTrimmingSpaces(strSearchByOrderStatus)
								.toLowerCase().trim()
								.contains(CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim());
						searchStatus.add(String.valueOf(isOrderStatusPresent));
						break;
					case "Delivered":
						itemOrderStatus = OrderHistorySearchPage
								.get_OrderStatus(i + 1, stritemGridXpath, strOrderStatusXpath).getText().trim();

						isOrderStatusPresent = CommonMethods.getStringTrimmingSpaces(strSearchByOrderStatus)
								.toLowerCase().trim()
								.contains(CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim());
						searchStatus.add(String.valueOf(isOrderStatusPresent));
						break;
					case "Cancelled":
						itemOrderStatus = OrderHistorySearchPage
								.get_OrderStatus(i + 1, stritemGridXpath, strOrderStatusXpath).getText().trim();

						isOrderStatusPresent = CommonMethods.getStringTrimmingSpaces(strSearchByOrderStatus)
								.toLowerCase().trim()
								.contains(CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim());
						searchStatus.add(String.valueOf(isOrderStatusPresent));
						break;
					}
				}

			}

			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 1)) {
				OrderHistorySearchPage.click_ShowMoreButton();
				Thread.sleep(10000);
				newproductOrderstatusList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList")));

				dynamicItemGridCount = newproductOrderstatusList.size();
				System.out.println("newProductNameList=> " + dynamicItemGridCount);
				if (count == 0) {
					k = itemGridList.size();
				} else {
					k = previousListSize;
				}
				previousListSize = newproductOrderstatusList.size();
				System.out.println("previousListSize=> " + previousListSize);

				loopCount++;
			} else {

				ListSize = 0;
			}

			count++;
		}

		issubTestCaseFail = searchStatus.contains("false");
		boolean flagNoResultFoundMsg = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistoryPage.NoresultFoundXpath"), 1);
		if (flagNoResultFoundMsg) {
			subTcList.add("Order History-> Filter by-> Order Status-> " + strSearchByOrderStatus
					+ "'No result found' message displayed => " + flagNoResultFoundMsg);
			objSA.assertFalse(flagNoResultFoundMsg, "Order History-> Filter by-> Order Status-> "
					+ strSearchByOrderStatus + "'No result found' message displayed => ");
		} else {

			subTcList.add("Order History-> Filter by-> Order Status-> " + strSearchByOrderStatus + " works fine=> "
					+ !issubTestCaseFail);
			objSA.assertTrue(!issubTestCaseFail,
					"Order History-> Filter by-> Order Status-> " + strSearchByOrderStatus + " works fine");
		}
	}

	public static void verifyOrderHistorySortBy(String sTestCaseName, int iTestCaseRow, ArrayList<String> subTcList,
			SoftAssert objSA) throws Throwable {
		System.out.println("The strTestCaseType is " + sTestCaseName);

		String userName = "";
		String password = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_Multiple.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_Multiple.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_Multiple.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_Multiple.Col_Password_QA_CA);
		}

		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();
		Thread.sleep(2000);
		while (iTestCaseRow > 1) {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple.Col_TestCaseName);

			String sortByValue = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_Multiple.Col_SortBy);
			if (sTestCaseName.toLowerCase().equals(strTestCase.toLowerCase())) {

				sortByTotalCostValue(sortByValue);
				Thread.sleep(4000);
				sortByTotalCostValidation(sortByValue, subTcList, objSA);
			}
			iTestCaseRow--;
		}

	}

	public static void verifyOrderHistorySortBy_N24(String sTestCaseName, int iTestCaseRow) throws Throwable {

		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		System.out.println("The strTestCaseType is " + sTestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_Multiple_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_Multiple_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_PROD_CANADA);
		}

		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		AccountManagementPage.click_OrderHistoryLink();
		Thread.sleep(2000);
		while (iTestCaseRow > 1) {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_TestCaseName);
			String sortByValue = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				sortByValue = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				sortByValue = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				sortByValue = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				sortByValue = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				sortByValue = ExcelUtils.getCellData(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_PROD_CANADA);
			}

			if (sTestCaseName.toLowerCase().equals(strTestCase.toLowerCase())) {

				sortByTotalCostValue(sortByValue);
				Thread.sleep(4000);
				sortByTotalCostValidation(sortByValue, subTcList, objSA);
			}
			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();
	}

	public static void sortByTotalCostValue(String strSortValue) throws Throwable {
		try {

			OrderHistorySearchPage.click_SortByListbox();

			List<WebElement> sortByList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.Sortbylist")));

			for (int i = 0; i < sortByList.size(); i++) {
				OrderHistorySearchPage.click_SortByListbox();
				String strSortByFlag = OrderHistorySearchPage.get_SortByName(i + 1).getText();
				if (strSortByFlag.equalsIgnoreCase(strSortValue)) {

					// CommonMethods.clickElement(driver,
					// By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.Sortbylist")
					// + "["
					// + (i + 1) + "]"),
					// "");
					try {
						OrderHistorySearchPage.get_SortByName(i + 1).click();
					} catch (ElementClickInterceptedException e) {
						OrderHistorySearchPage.get_SortByName(i + 1).click();

					} catch (Throwable e) {
						OrderHistorySearchPage.get_SortByName(i + 1).click();
					}
					// ** for rectification added please remove afterwards
					// CommonMethods.userSpecifiedScreenshot(driver,
					// "OrderHistorysortbylistelement ");

					Reporter.log("Sort By--> " + strSortValue + " Selected");
					break;
				}

			}
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	public static void sortByTotalCostValidation(String strSortByFlag, ArrayList<String> subTcList, SoftAssert objSA)
			throws Throwable {

		// ** for rectification added please remove afterwards
		// CommonMethods.userSpecifiedScreenshot(driver,
		// "OrderHistorsortbyinsidevalidationfunction ");

		switch (strSortByFlag) {

		case "Recently Created Order":

			break;

		case "Order Total: High To Low":

			verifyLowToHighSortbyOrderCost("High", subTcList, objSA);

			break;
		case "Order Total: Low To High":
			verifyLowToHighSortbyOrderCost("Low", subTcList, objSA);
			break;

		}
	}

	public static void verifyLowToHighSortby(String strSortByFlag, ArrayList<String> subTcList, SoftAssert objSA)
			throws ParseException {

		String computedMax = "";
		String computedMin = "";
		List<WebElement> newItemGridList = null;
		@SuppressWarnings({ "rawtypes", "unchecked", "unused" })
		ArrayList<Double> originalTotalCost = new <Double> ArrayList();
		ArrayList<Double> tempORIGINALObtainedTotalCostList;

		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String stritemTotalCostXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderTotalCostList");
		try {
			List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
			int ListSize = itemGridList.size();
			System.out.println("ListSize" + ListSize);
			int k = 0;
			int dynamicitemGridCount = itemGridList.size();

			int count = 0;
			int previousListSize = 0;

			while (ListSize > 0) {

				for (int i = k; i < dynamicitemGridCount; i++) {
					String strItemTotalCost = OrderHistorySearchPage
							.get_itemTotalCost(i + 1, stritemGridXpath, stritemTotalCostXpath).getText()
							.replaceAll("[^\\d.]+", "");
					originalTotalCost.add(Double.valueOf(strItemTotalCost));
				}
				if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 1)) {
					OrderHistorySearchPage.click_ShowMoreButton();

					newItemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));

					dynamicitemGridCount = newItemGridList.size();
					System.out.println("newTotalCostList=> " + dynamicitemGridCount);
					if (count == 0) {
						k = itemGridList.size();
					} else {
						k = previousListSize;
					}
					previousListSize = newItemGridList.size();
					System.out.println("previousListSize=> " + previousListSize);
				} else {

					ListSize = 0;
				}

				count++;
			}

			tempORIGINALObtainedTotalCostList = new ArrayList<Double>(originalTotalCost);
			String pageOriginalMax = Collections.max(tempORIGINALObtainedTotalCostList).toString();
			String pageOriginalMin = Collections.min(tempORIGINALObtainedTotalCostList).toString();
			if (strSortByFlag == "Low") {

				Collections.sort(originalTotalCost);
				computedMin = Collections.min(originalTotalCost).toString();
				System.out.println("After L->H Computed Sorted List =>    " + originalTotalCost);
				Reporter.log("After L->H Web Page Sorted List => " + tempORIGINALObtainedTotalCostList);
				Reporter.log("After L->H Computed Sorted List => " + originalTotalCost);
				boolean isArrayListMath = tempORIGINALObtainedTotalCostList.equals(originalTotalCost);
				objSA.assertTrue(isArrayListMath, "Order History->SortBy->Order Total: Low to High works fine");
				System.out.println("Verifying computed Min Price => " + computedMin + " With Page Min Price => "
						+ pageOriginalMin);
				Reporter.log("Verifying computed Min Price => " + computedMin + " With Page Min Price => "
						+ pageOriginalMin);
				subTcList.add("Order History->SortBy->Order Total: Low to High works fine=> " + isArrayListMath);
				objSA.assertTrue(pageOriginalMin.contains(computedMin), "Lowest Total Cost Matched");

			} else {
				Collections.sort(originalTotalCost);
				Collections.reverse(originalTotalCost);
				computedMax = Collections.max(originalTotalCost).toString();
				System.out.println("After H->L Computed Sorted List =>    " + originalTotalCost);
				Reporter.log("After H->L Web Page Sorted List => " + tempORIGINALObtainedTotalCostList);
				Reporter.log("After H->L Computed Sorted List => " + originalTotalCost);
				boolean isArrayListMath = tempORIGINALObtainedTotalCostList.equals(originalTotalCost);
				subTcList.add("Order History->SortBy->Order Total: High to Low works fine=> " + isArrayListMath);
				objSA.assertTrue(isArrayListMath, "Order History->SortBy->Order Total: High to Low works fine");

				System.out.println("Verifying computed Max Price => " + computedMax + " With Page Max Price => "
						+ pageOriginalMax);
				Reporter.log("Verifying computed Max Price => " + computedMax + " With Page Max Price => "
						+ pageOriginalMax);

				objSA.assertTrue(pageOriginalMax.contains(computedMax), "Highest Total Cost Matched");

			}
		} catch (Exception e) {
			boolean flagNOResultFoundmsg = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistoryPage.NoresultFoundXpath"), 2);
			if (flagNOResultFoundmsg) {
				subTcList.add("Order History->SortBy->Order Total: Low to High 'No result found' message present=> "
						+ flagNOResultFoundmsg);
				objSA.assertFalse(flagNOResultFoundmsg,
						"Order History->SortBy->Order Total: Low to High 'No result found' message present=> ");

			}
		}

	}

	public static void verifyLowToHighSortbyOrderCost(String strSortByFlag, ArrayList<String> subTcList,
			SoftAssert objSA) throws ParseException, InterruptedException {
		// Thread.sleep(1000);
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Reporter.log("Validate sort by -> " + strSortByFlag);
		String computedMax = "";
		String computedMin = "";

		@SuppressWarnings({ "unused", "rawtypes", "unchecked" })
		ArrayList<Double> originalTotalCost = new <Double> ArrayList();
		ArrayList<Double> tempORIGINALObtainedTotalCostList;
		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String stritemTotalCostXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderTotalCost");
		try {
			List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));

			for (int i = 0; i < itemGridList.size(); i++) {
				String strItemTotalCost = OrderHistorySearchPage
						.get_itemTotalCost(i + 1, stritemGridXpath, stritemTotalCostXpath).getText()
						.replaceAll("[^\\d.]+", "");
				originalTotalCost.add(Double.valueOf(strItemTotalCost));
			}

			tempORIGINALObtainedTotalCostList = new ArrayList<Double>(originalTotalCost);
			String pageOriginalMax = Collections.max(tempORIGINALObtainedTotalCostList).toString();
			String pageOriginalMin = Collections.min(tempORIGINALObtainedTotalCostList).toString();
			if (strSortByFlag == "Low") {

				Collections.sort(originalTotalCost);
				computedMin = Collections.min(originalTotalCost).toString();
				System.out.println("After L->H Computed Sorted List =>    " + originalTotalCost);
				Reporter.log("After L->H Web Page Sorted List => " + tempORIGINALObtainedTotalCostList);
				Reporter.log("After L->H Computed Sorted List => " + originalTotalCost);
				boolean isArrayListMath = tempORIGINALObtainedTotalCostList.equals(originalTotalCost);
				objSA.assertTrue(isArrayListMath, "Order History->SortBy->Order Total: Low to High works fine");
				System.out.println("Verifying computed Min Price => " + computedMin + " With Page Min Price => "
						+ pageOriginalMin);
				Reporter.log("Verifying computed Min Price => " + computedMin + " With Page Min Price => "
						+ pageOriginalMin);
				subTcList.add("Order History->SortBy->Order Total: Low to High works fine=> " + isArrayListMath);
				objSA.assertTrue(pageOriginalMin.contains(computedMin), "Lowest Total Cost Matched");

			} else {
				Collections.sort(originalTotalCost);
				Collections.reverse(originalTotalCost);
				computedMax = Collections.max(originalTotalCost).toString();
				System.out.println("After H->L Computed Sorted List =>    " + originalTotalCost);
				Reporter.log("After H->L Web Page Sorted List => " + tempORIGINALObtainedTotalCostList);
				Reporter.log("After H->L Computed Sorted List => " + originalTotalCost);
				boolean isArrayListMath = tempORIGINALObtainedTotalCostList.equals(originalTotalCost);
				subTcList.add("Order History->SortBy->Order Total: High to Low works fine=> " + isArrayListMath);
				objSA.assertTrue(isArrayListMath, "Order History->SortBy->Order Total: High to Low works fine");

				System.out.println("Verifying computed Max Price => " + computedMax + " With Page Max Price => "
						+ pageOriginalMax);
				Reporter.log("Verifying computed Max Price => " + computedMax + " With Page Max Price => "
						+ pageOriginalMax);

				objSA.assertTrue(pageOriginalMax.contains(computedMax), "Highest Total Cost Matched");

			}
		} catch (Exception e) {
			boolean flagNOResultFoundmsg = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistoryPage.NoresultFoundXpath"), 2);
			if (flagNOResultFoundmsg) {
				subTcList.add("Order History->SortBy->Order Total: Low to High 'No result found' message present=> "
						+ flagNOResultFoundmsg);
				objSA.assertFalse(flagNOResultFoundmsg,
						"Order History->SortBy->Order Total: Low to High 'No result found' message present=> ");

			}
		}

	}

	public static void orderHistorySelectOrderCreationDate(String strExcelTab, String testCaseName) throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		@SuppressWarnings("unused")
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";

		// String strSearchByActualValue = null;

		sMaintTestCaseName = "OrderHistorySearchByOrderCreationDate";

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data file name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);
		String userName = "";
		String password = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA_CA);
		}

		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();

		while (iTestCaseRow >= 1) {

			boolean flagIsIncluded = false;
			String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

			if (!isIncluded.equalsIgnoreCase("FALSE"))
				flagIsIncluded = true;

			if (flagIsIncluded) {
				if (strTestCaseName.equalsIgnoreCase(testCaseName)) {
					// String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
					// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);
					String strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchByDate);

					String strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_StartDate);
					String strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_EndDate);

					finalTestCaseName = getTestCaseName(strTestCaseName, strSearchByDate, "");

					selectOrderCreationDate(subTcList, objSA, strSearchByDate, strFromDate, strToDate);
				}
			}
			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();
		// Reporter.log(finalTestCaseName + "passed successfully");
	}

	public static void orderHistorySelectOrderCreationDate_N24(String strExcelTab, String testCaseName)
			throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		@SuppressWarnings("unused")
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";

		// String strSearchByActualValue = null;

		sMaintTestCaseName = "OrderHistorySearchByOrderCreationDate";

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data file name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_CANADA);
		}
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();

		while (iTestCaseRow >= 1) {

			boolean flagIsIncluded = false;
			String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_TestCaseName);

			String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_PROD_CANADA);
			}

			if (!isIncluded.equalsIgnoreCase("FALSE"))
				flagIsIncluded = true;

			// if (flagIsIncluded) {
			if (strTestCaseName.equalsIgnoreCase(testCaseName) && flagIsIncluded) {
				String strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_PROD_USA);
				String strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_PROD_USA);
				String strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_PROD_USA);
				if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {

					strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_UAT_USA);

					strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_UAT_USA);
					strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_UAT_USA);
				} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

					strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_UAT_CANADA);

					strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_UAT_CANADA);
					strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_UAT_CANADA);
				} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

					strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_QA_USA);

					strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_QA_USA);
					strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_QA_USA);
				} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

					strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_QA_CANADA);

					strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_QA_CANADA);
					strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_QA_CANADA);
				} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

					strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_PROD_CANADA);

					strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_PROD_CANADA);
					strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_PROD_CANADA);
				}

				// String strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate.Col_SearchBy);

				finalTestCaseName = getTestCaseName(strTestCaseName, strSearchByDate, "");

				selectOrderCreationDate(subTcList, objSA, strSearchByDate, strFromDate, strToDate);
			}
			// }
			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();
		// Reporter.log(finalTestCaseName + "passed successfully");
	}

	public static void selectOrderCreationDate(ArrayList<String> subTcList, SoftAssert objSA, String strSearchByDate,
			String strFromDate, String strToDate) throws Throwable, InterruptedException {
		SelectOrederCreationDateByCriteria(strSearchByDate, strFromDate, strToDate);

		selectedOrderCreationDateValidation(subTcList, objSA, strSearchByDate, strFromDate, strToDate);
	}

	public static void selectedDeliveryDateValidation(ArrayList<String> subTcList, SoftAssert objSA,
			String strSearchByDate, String strFromDate, String strToDate) throws InterruptedException, ParseException {
		// Thread.sleep(1000);
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		Reporter.log("Validate order delivery date type->" + strSearchByDate);
		Calendar cal = Calendar.getInstance();
		DateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");

		Date date;
		switch (strSearchByDate) {
		case "TODAY":

			verifySelectedDeliveryDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);

			break;

		case "YESTERDAY":

			cal.add(Calendar.DATE, -1);
			date = cal.getTime();
			String yesterDayDate = dateFormat.format(date).toString().trim();
			verifySelectedDeliveryDate(strSearchByDate, yesterDayDate, strToDate, subTcList, objSA);

			break;

		case "LAST30DAYS":

			verifySelectedDeliveryDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);
			break;

		case "THISMONTH":

			verifySelectedDeliveryDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);
			break;

		case "LASTMONTH":

			verifySelectedDeliveryDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);

			break;
		case "CUSTOMRANGE":

			verifySelectedDeliveryDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);
			break;

		}
	}

	public static void verifySelectedDeliveryDate(String strDateValue, String dateString, String strToDate,
			ArrayList<String> subTcList, SoftAssert objSA) throws ParseException, InterruptedException {

		Thread.sleep(2000);

		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String stritemDateXpath = "";
		String strShortMonthOfTargetDate = "";
		int numberOfDaysInmonth = 0;
		boolean isDatePresent = false;

		String strOrderDateListboxName = "'Order delivery date type '-> ";
		stritemDateXpath = PropertyLoader.getInstance()
				.getProperty("OrderHistory.SelectByOrderDeliveryDate.EstimatedDeliveryDate");

		int tempIndex = 0;

		ArrayList<String> dateList = new ArrayList<>();
		ArrayList<String> searchDateStatus = new ArrayList<>();

		CommonMethods.getCurrentMonthDayYear();
		strShortMonthOfTargetDate = CommonMethods.getShortMonthName(CommonMethods.currentMonth);

		numberOfDaysInmonth = getNumberOfDaysInMonth(CommonMethods.currentYear, CommonMethods.currentMonth);
		System.out.println(strShortMonthOfTargetDate + CommonMethods.currentDate + "," + CommonMethods.currentYear);
		String computedTrimDate = "";

		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
		switch (strDateValue) {
		case "TODAY":

			computedTrimDate = CommonMethods.getStringTrimmingSpaces(
					CommonMethods.currentDate + strShortMonthOfTargetDate + CommonMethods.currentYear);

			for (int i = 0; i < itemGridList.size(); i++) {
				String trimDate = CommonMethods.getStringTrimmingSpaces(
						OrderHistorySearchPage.get_actualDate(i, itemGridList, stritemDateXpath).getText());
				tempIndex = trimDate.indexOf(",");
				trimDate = trimDate.substring(tempIndex + 1).trim();
				isDatePresent = trimDate.contains(computedTrimDate);
				searchDateStatus.add(String.valueOf(isDatePresent));

			}
			postDateVerificationSoftAssert(strOrderDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

			break;

		case "YESTERDAY":
			CommonMethods.getTargetMonthDayYear(dateString);
			numberOfDaysInmonth = getNumberOfDaysInMonth(CommonMethods.targetYear, CommonMethods.targetMonth);
			verifyYesterdayDeliveryDate(strDateValue, subTcList, objSA, searchDateStatus, CommonMethods.targetDay,
					CommonMethods.targetYear, strShortMonthOfTargetDate, itemGridList, stritemDateXpath,
					strOrderDateListboxName);

			break;

		case "LAST30DAYS":
			verifyLast30DaysDeliveryDates(strDateValue, subTcList, objSA, searchDateStatus, CommonMethods.currentDate,
					CommonMethods.currentYear, CommonMethods.currentMonth, dateList, strShortMonthOfTargetDate,
					itemGridList, stritemDateXpath, strOrderDateListboxName, numberOfDaysInmonth);

			break;

		case "THISMONTH":
			for (int i = numberOfDaysInmonth; i > 0; i--) {
				if (i < 10) {

					dateList.add(CommonMethods.getStringTrimmingSpaces(String.format("%02d", (numberOfDaysInmonth--))
							+ strShortMonthOfTargetDate + CommonMethods.currentYear));
				} else {
					dateList.add(CommonMethods.getStringTrimmingSpaces(
							(numberOfDaysInmonth--) + strShortMonthOfTargetDate + CommonMethods.currentYear));
				}

			}
			for (int j = 0; j < itemGridList.size(); j++) {
				String trimDate = CommonMethods.getStringTrimmingSpaces(
						OrderHistorySearchPage.get_actualDate(j, itemGridList, stritemDateXpath).getText());

				tempIndex = trimDate.indexOf(",");
				trimDate = trimDate.substring(tempIndex + 1).trim();

				isDatePresent = dateList.contains(CommonMethods.getStringTrimmingSpaces(trimDate).trim());
				searchDateStatus.add(String.valueOf(isDatePresent));
			}
			postDateVerificationSoftAssert(strOrderDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

			break;

		case "LASTMONTH":
			verifyLastMonthDeliveryDates(strDateValue, subTcList, objSA, searchDateStatus, CommonMethods.currentYear,
					CommonMethods.currentMonth, dateList, itemGridList, stritemDateXpath, strOrderDateListboxName);

			break;
		case "CUSTOMRANGE":

			ArrayList<Date> customRangeDateList = CommonMethods.getDatesBetweenRange(dateString, strToDate);
			ArrayList<String> formattedDateList = getOrderDeliveryCustomRangeDateList(customRangeDateList);
			for (int i = 0; i < formattedDateList.size(); i++) {
				// System.out.println("Dates......" + formattedDateList.get(i));
			}

			for (int j = 0; j < itemGridList.size(); j++) {
				String trimDate = CommonMethods.getStringTrimmingSpaces(
						OrderHistorySearchPage.get_actualDate(j, itemGridList, stritemDateXpath).getText());
				tempIndex = trimDate.indexOf(",");
				trimDate = trimDate.substring(tempIndex + 1).trim();

				isDatePresent = formattedDateList.contains(trimDate);
				searchDateStatus.add(String.valueOf(isDatePresent));

			}

			postDateVerificationSoftAssert(strOrderDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

			break;
		}

	}

	public static void verifyYesterdayDeliveryDate(String strDateValue, ArrayList<String> subTcList, SoftAssert objSA,
			ArrayList<String> searchDateStatus, int currentDate, int currentYear, String strShortMonthOfTargetDate,
			List<WebElement> itemGridList, String stritemDateXpath, String strDateListboxName) throws ParseException {

		String computedTrimDate;
		boolean isDatePresent = false;

		computedTrimDate = CommonMethods.getStringTrimmingSpaces(strShortMonthOfTargetDate + currentDate + "," + currentYear);

		for (int i = 0; i < itemGridList.size(); i++) {
			String trimDate = CommonMethods.getStringTrimmingSpaces(
					OrderHistorySearchPage.get_actualDate(i, itemGridList, stritemDateXpath).getText());

			isDatePresent = trimDate.contains(computedTrimDate);
			searchDateStatus.add(String.valueOf(isDatePresent));

		}
		postDateVerificationSoftAssert(strDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

	}

	public static void verifyLastMonthDeliveryDates(String strDateValue, ArrayList<String> subTcList, SoftAssert objSA,
			ArrayList<String> searchDateStatus, int currentYear, int currentMonth, ArrayList<String> dateList,
			List<WebElement> itemGridList, String stritemDateXpath, String strDateListboxName) throws ParseException {
		int lastMonthNumber;
		String strShortMonthOfTargetDate;
		int numberOfDaysInmonth;
		boolean isDatePresent = false;

		if (currentMonth == 1) {
			lastMonthNumber = 12;
			currentYear = currentYear - 1;
		} else {
			lastMonthNumber = currentMonth - 1;
		}

		strShortMonthOfTargetDate = CommonMethods.getShortMonthName(lastMonthNumber);
		numberOfDaysInmonth = getNumberOfDaysInMonth(currentYear, lastMonthNumber);

		for (int i = numberOfDaysInmonth; i > 0; i--) {

			if (i < 10) {

				dateList.add(CommonMethods.getStringTrimmingSpaces(
						String.format("%02d", (numberOfDaysInmonth--)) + strShortMonthOfTargetDate + currentYear));
			} else {
				dateList.add(CommonMethods.getStringTrimmingSpaces((numberOfDaysInmonth--) + strShortMonthOfTargetDate + currentYear));
			}
		}
		for (int j = 0; j < itemGridList.size(); j++) {
			String trimDate = CommonMethods.getStringTrimmingSpaces(
					OrderHistorySearchPage.get_actualDate(j, itemGridList, stritemDateXpath).getText());

			int tempIndex = trimDate.indexOf(",");
			trimDate = trimDate.substring(tempIndex + 1).trim();

			isDatePresent = dateList.contains(trimDate);
			searchDateStatus.add(String.valueOf(isDatePresent));
		}

		postDateVerificationSoftAssert(strDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

	}

	public static void verifyLast30DaysDeliveryDates(String strDateValue, ArrayList<String> subTcList, SoftAssert objSA,
			ArrayList<String> searchDateStatus, int currentDate, int currentYear, int currentMonth,
			ArrayList<String> dateList, String strShortMonthOfTargetDate, List<WebElement> itemGridList,
			String stritemDateXpath, String strDateListboxName, int numberOfDaysInmonth) throws ParseException {
		int lastMonthNumber;

		boolean isDatePresent = false;

		boolean isDaysAdjustInCurrentMonth = currentDate == numberOfDaysInmonth;

		if (currentDate != 31) {

			for (int i = currentDate; i > 0; i--) {

				if (i < 10) {

					dateList.add(CommonMethods.getStringTrimmingSpaces(
							String.format("%02d", (currentDate--)) + strShortMonthOfTargetDate + currentYear));

				} else {
					dateList.add(CommonMethods.getStringTrimmingSpaces((currentDate--) + strShortMonthOfTargetDate + currentYear));
				}

			}
		} else {
			for (int i = currentDate; i > 1; i--) {

				if (i < 10) {
					dateList.add(CommonMethods.getStringTrimmingSpaces(
							String.format("%02d", (currentDate--)) + strShortMonthOfTargetDate + currentYear));
				} else {
					dateList.add(CommonMethods.getStringTrimmingSpaces((currentDate--) + strShortMonthOfTargetDate + currentYear));
				}

			}
		}
		if (!isDaysAdjustInCurrentMonth) {

			if (currentMonth == 1) {
				lastMonthNumber = 12;
				currentYear = currentYear - 1;
			} else {
				lastMonthNumber = currentMonth - 1;
			}

			strShortMonthOfTargetDate = CommonMethods.getShortMonthName(lastMonthNumber);
			numberOfDaysInmonth = getNumberOfDaysInMonth(currentYear, lastMonthNumber);

			for (int j = numberOfDaysInmonth; j > CommonMethods.currentDate; j--) {

				if (j < 10) {
					dateList.add(CommonMethods.getStringTrimmingSpaces(
							String.format("%02d", (numberOfDaysInmonth--)) + strShortMonthOfTargetDate + currentYear));
				} else {
					dateList.add(CommonMethods.getStringTrimmingSpaces(
							(numberOfDaysInmonth--) + strShortMonthOfTargetDate + currentYear));
				}

			}

		}
		for (int j = 0; j < itemGridList.size(); j++) {
			String trimDate = CommonMethods.getStringTrimmingSpaces(
					OrderHistorySearchPage.get_actualDate(j, itemGridList, stritemDateXpath).getText());

			int tempIndex = trimDate.indexOf(",");
			trimDate = trimDate.substring(tempIndex + 1).trim();

			isDatePresent = dateList.contains(trimDate);
			searchDateStatus.add(String.valueOf(isDatePresent));
		}
		postDateVerificationSoftAssert(strDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

	}

	public static void selectedOrderCreationDateValidation(ArrayList<String> subTcList, SoftAssert objSA,
			String strSearchByDate, String strFromDate, String strToDate) throws Throwable {
		// Thread.sleep(1000);
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Reporter.log("Validate order creation date type->" + strSearchByDate);
		Calendar cal = Calendar.getInstance();
		DateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");

		Date date;
		switch (strSearchByDate) {
		case "TODAY":

			verifySelectedOrderCreationDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);

			break;

		case "YESTERDAY":
			// **Rectification for failure 26 oct2023
			// CommonMethods.userSpecifiedScreenshot(driver,
			// "orderhistoryyesterdayordercreationdatebfrverificationstart");
			cal.add(Calendar.DATE, -1);
			date = cal.getTime();
			String yesterDayDate = dateFormat.format(date).toString().trim();
			verifySelectedOrderCreationDate(strSearchByDate, yesterDayDate, strToDate, subTcList, objSA);

			break;

		case "LAST30DAYS":

			verifySelectedOrderCreationDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);
			break;

		case "THISMONTH":

			verifySelectedOrderCreationDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);
			break;

		case "LASTMONTH":

			verifySelectedOrderCreationDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);

			break;
		case "CUSTOMRANGE":

			verifySelectedOrderCreationDate(strSearchByDate, strFromDate, strToDate, subTcList, objSA);
			break;

		}
	}

	public static void verifySelectedOrderCreationDate(String strDateValue, String dateString, String strToDate,
			ArrayList<String> subTcList, SoftAssert objSA) throws Throwable {
		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String stritemDateXpath = "";
		String strShortMonthOfTargetDate = "";
		String strDateListboxName = "'Order creation date type '->";

		stritemDateXpath = PropertyLoader.getInstance()
				.getProperty("OrderHistory.SelectByOrderCreationDate.OrderCreatedDate");
		int numberOfDaysInmonth = 0;

		ArrayList<String> dateList = new ArrayList<>();
		ArrayList<String> searchDateStatus = new ArrayList<String>();

		boolean isDatePresent = false;

		CommonMethods.getCurrentMonthDayYear();

		strShortMonthOfTargetDate = CommonMethods.getShortMonthName(CommonMethods.currentMonth);

		numberOfDaysInmonth = getNumberOfDaysInMonth(CommonMethods.currentYear, CommonMethods.currentMonth);
		// System.out.println(strShortMonthOfTargetDate +
		// CommonMethods.currentDate + "," + CommonMethods.currentYear);
		String computedTrimDate = "";
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 10);
		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
		switch (strDateValue) {
		case "TODAY":

			computedTrimDate = CommonMethods.getStringTrimmingSpaces(
					strShortMonthOfTargetDate + CommonMethods.currentDate + "," + CommonMethods.currentYear);

			for (int i = 0; i < itemGridList.size(); i++) {
				String trimDate = CommonMethods.getStringTrimmingSpaces(
						OrderHistorySearchPage.get_actualDate(i, itemGridList, stritemDateXpath).getText());

				isDatePresent = trimDate.contains(computedTrimDate);
				searchDateStatus.add(String.valueOf(isDatePresent));

			}
			postDateVerificationSoftAssert(strDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

			break;

		case "YESTERDAY":
			CommonMethods.getTargetMonthDayYear(dateString);
			numberOfDaysInmonth = getNumberOfDaysInMonth(CommonMethods.targetYear, CommonMethods.targetMonth);
			verifyYesterdayOrderCreationDate(strDateValue, subTcList, objSA, searchDateStatus, CommonMethods.targetDay,
					CommonMethods.targetYear, strShortMonthOfTargetDate, itemGridList, stritemDateXpath,
					strDateListboxName);

			break;

		case "LAST30DAYS":
			verifyLast30DaysOrderCreationDate(strDateValue, subTcList, objSA, searchDateStatus,
					CommonMethods.currentDate, CommonMethods.currentYear, CommonMethods.currentMonth, dateList,
					strShortMonthOfTargetDate, itemGridList, stritemDateXpath, strDateListboxName, numberOfDaysInmonth);

			break;

		case "THISMONTH":
			for (int i = numberOfDaysInmonth; i > 0; i--) {

				dateList.add(CommonMethods.getStringTrimmingSpaces(
						strShortMonthOfTargetDate + (numberOfDaysInmonth--) + "," + CommonMethods.currentYear));

			}
			for (int j = 0; j < itemGridList.size(); j++) {
				String trimDate = CommonMethods.getStringTrimmingSpaces(
						OrderHistorySearchPage.get_actualDate(j, itemGridList, stritemDateXpath).getText());

				isDatePresent = dateList.contains(trimDate);
				searchDateStatus.add(String.valueOf(isDatePresent));
			}
			postDateVerificationSoftAssert(strDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

			break;

		case "LASTMONTH":
			verifyLastMonthOrderCreationDate(strDateValue, subTcList, objSA, searchDateStatus,
					CommonMethods.currentYear, CommonMethods.currentMonth, dateList, itemGridList, stritemDateXpath,
					strDateListboxName);

			break;
		case "CUSTOMRANGE":

			ArrayList<Date> customRangeDateList = CommonMethods.getDatesBetweenRange(dateString, strToDate);
			ArrayList<String> formattedDateList = getOrderCreationCustomRangeDateList(customRangeDateList);
			for (int i = 0; i < formattedDateList.size(); i++) {
				// System.out.println("Dates......" + formattedDateList.get(i));
			}

			for (int j = 0; j < itemGridList.size(); j++) {
				String trimDate = CommonMethods.getStringTrimmingSpaces(
						OrderHistorySearchPage.get_actualDate(j, itemGridList, stritemDateXpath).getText());

				isDatePresent = formattedDateList.contains(trimDate);
				searchDateStatus.add(String.valueOf(isDatePresent));

			}

			postDateVerificationSoftAssert(strDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

			break;
		}

	}

	public static void verifyYesterdayOrderCreationDate(String strDateValue, ArrayList<String> subTcList,
			SoftAssert objSA, ArrayList<String> searchDateStatus, int currentDate, int currentYear,
			String strShortMonthOfTargetDate, List<WebElement> itemGridList, String stritemDateXpath,
			String strDateListboxName) throws Throwable {

		String computedTrimDate;
		boolean isDatePresent = false;

		computedTrimDate = CommonMethods.getStringTrimmingSpaces(strShortMonthOfTargetDate + currentDate + "," + currentYear);

		for (int i = 0; i < itemGridList.size(); i++) {
			// **Rectification for failure 26 oct2023
			// CommonMethods.userSpecifiedScreenshot(driver,
			// "orderhistoryyesterdayordercreationdatebfrverifications" +
			// String.valueOf(i));
			String trimDate = CommonMethods.getStringTrimmingSpaces(
					OrderHistorySearchPage.get_actualDate(i, itemGridList, stritemDateXpath).getText());

			isDatePresent = trimDate.contains(computedTrimDate);
			searchDateStatus.add(String.valueOf(isDatePresent));

		}
		postDateVerificationSoftAssert(strDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

	}

	public static void verifyLastMonthOrderCreationDate(String strDateValue, ArrayList<String> subTcList,
			SoftAssert objSA, ArrayList<String> searchDateStatus, int currentYear, int currentMonth,
			ArrayList<String> dateList, List<WebElement> itemGridList, String stritemDateXpath,
			String strDateListboxName) throws ParseException {
		int lastMonthNumber;
		String strShortMonthOfTargetDate;
		int numberOfDaysInmonth;
		boolean isDatePresent = false;

		if (currentMonth == 1) {
			lastMonthNumber = 12;
			currentYear = currentYear - 1;
		} else {
			lastMonthNumber = currentMonth - 1;
		}

		strShortMonthOfTargetDate = CommonMethods.getShortMonthName(lastMonthNumber);
		numberOfDaysInmonth = getNumberOfDaysInMonth(currentYear, lastMonthNumber);

		for (int i = numberOfDaysInmonth; i > 0; i--) {

			dateList.add(CommonMethods.getStringTrimmingSpaces(strShortMonthOfTargetDate + (numberOfDaysInmonth--) + "," + currentYear));

		}
		for (int j = 0; j < itemGridList.size(); j++) {
			String trimDate = CommonMethods.getStringTrimmingSpaces(
					OrderHistorySearchPage.get_actualDate(j, itemGridList, stritemDateXpath).getText());

			isDatePresent = dateList.contains(trimDate);
			searchDateStatus.add(String.valueOf(isDatePresent));
		}
		postDateVerificationSoftAssert(strDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

	}

	public static void verifyLast30DaysOrderCreationDate(String strDateValue, ArrayList<String> subTcList,
			SoftAssert objSA, ArrayList<String> searchDateStatus, int currentDate, int currentYear, int currentMonth,
			ArrayList<String> dateList, String strShortMonthOfTargetDate, List<WebElement> itemGridList,
			String stritemDateXpath, String strDateListboxName, int numberOfDaysInmonth) throws ParseException {
		int lastMonthNumber;

		boolean isDatePresent = false;

		boolean isDaysAdjustInCurrentMonth = currentDate == numberOfDaysInmonth;
		if (currentDate != 31) {

			for (int i = currentDate; i > 0; i--) {

				dateList.add(CommonMethods.getStringTrimmingSpaces(strShortMonthOfTargetDate + (currentDate--) + "," + currentYear));

			}
		} else {
			for (int i = currentDate; i > 1; i--) {

				dateList.add(CommonMethods.getStringTrimmingSpaces(strShortMonthOfTargetDate + (currentDate--) + "," + currentYear));

			}
		}
		if (!isDaysAdjustInCurrentMonth) {

			if (currentMonth == 1) {
				lastMonthNumber = 12;
				currentYear = currentYear - 1;
			} else {
				lastMonthNumber = currentMonth - 1;
			}

			strShortMonthOfTargetDate = CommonMethods.getShortMonthName(lastMonthNumber);
			numberOfDaysInmonth = getNumberOfDaysInMonth(currentYear, lastMonthNumber);

			for (int j = numberOfDaysInmonth; j > CommonMethods.currentDate; j--) {

				dateList.add(CommonMethods.getStringTrimmingSpaces(
						strShortMonthOfTargetDate + (numberOfDaysInmonth--) + "," + currentYear));

			}

		}
		for (int j = 0; j < itemGridList.size(); j++) {
			String trimDate = CommonMethods.getStringTrimmingSpaces(
					OrderHistorySearchPage.get_actualDate(j, itemGridList, stritemDateXpath).getText());

			isDatePresent = dateList.contains(trimDate);
			searchDateStatus.add(String.valueOf(isDatePresent));
		}
		postDateVerificationSoftAssert(strDateListboxName, strDateValue, searchDateStatus, subTcList, objSA);

	}

	public static void selectDate(WebDriver driver, String strStartDate, String strEndDate) throws Exception {
		int startDay = 0;
		Month startMonth;
		int startYear = 0;

		int endDay = 0;
		Month endMonth;
		int endYear = 0;

		// int monthNumber = 0;
		Reporter.log("Selecting  StartDate=> " + strStartDate + " & EndDate=> " + strEndDate);
		System.out.println("Selecting  StartDate=> " + strStartDate + " & EndDate=> " + strEndDate);

		// Get an instance of LocalTime
		// from date
		try {
			// LocalDate currentDate = LocalDate.parse(strStartDate);
			//
			// // Get day from date
			// startDay = currentDate.getDayOfMonth();
			//
			// // Get month from date
			// startMonth = currentDate.getMonth();
			//
			// // Get year from date
			// startYear = currentDate.getYear();
			CommonMethods.getStartMonthDayYear(strStartDate);
			startDay = CommonMethods.startDay;
			startMonth = Month.of(CommonMethods.startMonth);
			startYear = CommonMethods.startYear;
			// Print the day, month, and year
			System.out.println("startDay: " + startDay);
			System.out.println("startMonth: " + startMonth);
			System.out.println("startYear: " + startYear);

			// Get an instance of LocalTime
			// from date
			// LocalDate endDate = LocalDate.parse(strEndDate);
			//
			// // Get day from date
			// endDay = endDate.getDayOfMonth();
			//
			// // Get month from date
			// endtMonth = endDate.getMonth();
			//
			// // Get year from date
			// endYear = endDate.getYear();

			CommonMethods.getTargetMonthDayYear(strEndDate);
			endDay = CommonMethods.targetDay;
			endMonth = Month.of(CommonMethods.targetMonth);
			endYear = CommonMethods.targetYear;
			// Print the day, month, and year
			System.out.println("endDay: " + CommonMethods.targetDay);
			System.out.println("endMonth: " + endMonth);
			System.out.println("endYear: " + endYear);
			selectYear(true, startYear);
			selectMonth(true, startMonth);
			selectDay_New(startYear, startMonth, startDay);
			selectYear(false, endYear);
			selectMonth(false, endMonth);
			selectDay_New(endYear, endMonth, endDay);
			OrderHistorySearchPage.click_calenderApply();

		} catch (Exception e) {
			throw new Exception("Invalid data provided,please check input data");
		}

	}

	public static void selectYear(boolean flagStart, int year) throws ParseException {
		String strYearOnCal = "";
		if (flagStart) {
			strYearOnCal = OrderHistorySearchPage.get_startYear().getText();
		} else {
			strYearOnCal = OrderHistorySearchPage.get_endYear().getText();
		}
		boolean isYearSame = strYearOnCal.contains(String.valueOf(year));
		boolean isElementpreesnt = false;
		if (!isYearSame) {
			if (flagStart) {
				OrderHistorySearchPage.get_startYear().click();
			} else {
				OrderHistorySearchPage.get_endYear().click();
			}

			while (year < Integer.parseInt(strYearOnCal)) {
				List<WebElement> yearList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.YearList")));

				for (int i = 0; i < yearList.size(); i++) {
					if (OrderHistorySearchPage.get_Year(i + 1).getText().equals(String.valueOf(year))) {
						OrderHistorySearchPage.get_Year(i + 1).click();
						isElementpreesnt = true;
						break;
					}
				}
				if (!isElementpreesnt) {
					OrderHistorySearchPage.click_calenderLeftArrow();
				} else {
					break;
				}

			}

			while (year > Integer.parseInt(strYearOnCal)) {
				List<WebElement> yearList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.YearList")));

				for (int i = 0; i < yearList.size(); i++) {
					if (OrderHistorySearchPage.get_Year(i + 1).getText().equals(String.valueOf(year))) {
						OrderHistorySearchPage.get_Year(i + 1).click();
						isElementpreesnt = true;
						break;
					}
				}
				if (!isElementpreesnt) {
					OrderHistorySearchPage.click_calenderRightArrow();
				} else {
					break;
				}

			}

		}
	}

	public static void selectMonth(boolean flagStart, Month month) throws ParseException {
		String strMonthOnCal = "";
		if (flagStart) {
			strMonthOnCal = OrderHistorySearchPage.get_startMonth().getText();
		} else {
			strMonthOnCal = OrderHistorySearchPage.get_endMonth().getText();
		}

		boolean isMonthSame = String.valueOf(month).contains(strMonthOnCal);

		if (!isMonthSame) {
			if (flagStart) {
				OrderHistorySearchPage.get_startMonth().click();
			} else {
				OrderHistorySearchPage.get_endMonth().click();
			}

			List<WebElement> monthList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.MonthList")));

			for (int i = 0; i < monthList.size(); i++) {
				if (OrderHistorySearchPage.get_Month(i + 1).getText().equalsIgnoreCase(String.valueOf(month))) {
					OrderHistorySearchPage.get_Month(i + 1).click();
					System.out.println("Selected month --> " + String.valueOf(month));
					Reporter.log("Selected month --> " + String.valueOf(month));
					break;
				}
			}

		}

	}

	public static void selectDay(int year, Month month, int day) {
		int monthNumber = 0;
		int numberOfDaysInmonth = 0;
		try {
			Date date = new SimpleDateFormat("MMM", Locale.ENGLISH).parse(String.valueOf(month));

			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			monthNumber = cal.get(Calendar.MONTH);
			System.out.println(monthNumber);

		} catch (Exception e) {
			e.printStackTrace();
		}
		numberOfDaysInmonth = getNumberOfDaysInMonth(year, monthNumber + 1);

		for (int i = 0; i < numberOfDaysInmonth; i++) {
			if (OrderHistorySearchPage.get_Day(i + 1).getText().equalsIgnoreCase(String.valueOf(day))) {
				OrderHistorySearchPage.get_Day(i + 1).click();

				break;
			}
		}

	}

	public static void selectDay_New(int year, Month month, int day) {

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.DayPre") + day
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.DayPost")),
				String.valueOf(day));

	}

	public static int getNumberOfDaysInMonth(int year, int month) {
		YearMonth yearMonthObject = YearMonth.of(year, month);
		int daysInMonth = yearMonthObject.lengthOfMonth();
		return daysInMonth;
	}

	public static void orderHistoryMultipleOptions(String strExcelTab, String testCaseName) throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";

		// String strSearchByActualValue = null;

		sMaintTestCaseName = "OrderHistoryFilterByMultipleOptions";

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data file name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_Multiple.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);
		String userName = "";
		String password = "";
		String isIncluded = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_Multiple.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_Multiple.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_Multiple.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_Multiple.Col_Password_QA_CA);
		}

		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();
		int combination = 1;
		while (iTestCaseRow >= 1) {

			String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple.Col_TestCaseName);
			if (!ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple.Col_IsIncluded);
			} else {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple.Col_IsIncluded_QA_CA);
			}
			if (testCaseName.contains(strTestCaseName)) {

				if (Boolean.valueOf(isIncluded)) {
					if (combination > 1) {

						OrderHistorySearchPage.click_ClearAllLink();

					}
					Reporter.log("    ");
					Reporter.log("===***==== Combination " + combination + " starts ====***====");
					String strSearchBy = "";
					String strSearchValue = "";
					String sortByValue = "";
					String orderStatusValue = "";
					String strOrderCreationFromDate = "";
					String strOrderCreationToDate = "";
					String strOrderDeliverFromDate = "";
					String strOrderDeliveryToDate = "";
					String strSearchByCreationValue = "";
					String strSearchByDeliveryValue = "";
					String isSearchBy = "";
					String isSortBy = "";
					String isOrderStatus = "";
					String isOrderCreationCalender = "";
					String isOrderDeliveryCalender = "";
					boolean isMultipleOrderStatus = false;
					if (!ConstantMain.Is_CA_Locale) {
						isSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsSearchBy);
						isSortBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsSortBy);
						isOrderStatus = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsOrderStatus);
						isOrderCreationCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsOrderCreationDate);
						isOrderDeliveryCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsOrderDeliveryDate);
						strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_SearchBy);
						strSearchValue = ExcelUtils.getCellData(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_SearchValue);
						orderStatusValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_OrderStatus);

						strSearchByCreationValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_SearchByOrderCreationValue);
						strOrderCreationFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_OrderCreationStartDate);
						strOrderCreationToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_OrderCreationEndDate);

						strSearchByDeliveryValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_SearchByDeliveryValue);
						strOrderDeliverFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_DeliveryStartDate);
						strOrderDeliveryToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_DeliveryEndDate);

					} else {
						isSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsSearchBy_QA_CA);
						isSortBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsSortBy_QA_CA);
						isOrderStatus = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsOrderStatus_QA_CA);
						isOrderCreationCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsOrderCreationDate_QA_CA);
						isOrderDeliveryCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_IsOrderDeliveryDate_QA_CA);
						strSearchBy = ExcelUtils.getCellData(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_SearchBy_QA_CA);
						strSearchValue = ExcelUtils.getCellData(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_SearchValue_QA_CA);
						orderStatusValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_OrderStatus_QA_CA);

						strSearchByCreationValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_SearchByOrderCreationValue_QA_CA);
						strOrderCreationFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_OrderCreationStartDate_QA_CA);
						strOrderCreationToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_OrderCreationEndDate_QA_CA);

						strSearchByDeliveryValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_SearchByDeliveryValue_QA_CA);
						strOrderDeliverFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_DeliveryStartDate_QA_CA);
						strOrderDeliveryToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_DeliveryEndDate_QA_CA);
					}
					if (Boolean.valueOf(isSearchBy)) {

						// Reporter.log("--***-- Subtestcase for-> " +
						// strSearchBy + "-> " + strSearchValue
						// + " starts ====***====");
						selectSearchValue(strSearchValue, strSearchBy);
					} else {
						strSearchBy = "";
					}

					if (Boolean.valueOf(isSortBy)) {

						sortByValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple.Col_SortBy);

						// Reporter.log("====***==== Subtestcase for-> " +
						// sortByValue + " starts ====***====");

						sortByTotalCostValue(sortByValue);
					} else {
						sortByValue = "";
					}
					if (Boolean.valueOf(isOrderStatus)) {

						String[] orderStatusArray = orderStatusValue.split(",");
						if (orderStatusArray.length > 1) {
							isMultipleOrderStatus = true;
						}
						// Reporter.log("====***==== Subtestcase for-> " +
						// orderStatusValue + " starts ====***====");
						selectOrderStatus(orderStatusValue, isMultipleOrderStatus);
					} else {
						orderStatusValue = "";
					}
					if (Boolean.valueOf(isOrderCreationCalender)) {

						// Reporter.log("====***==== Subtestcase for order
						// creation date-> "
						// + strSearchByCreationValue.toLowerCase() + " starts
						// ====***====");

						SelectOrederCreationDateByCriteria(strSearchByCreationValue, strOrderCreationFromDate,
								strOrderCreationToDate);
					} else {
						strOrderCreationFromDate = "";
						strOrderCreationToDate = "";
					}
					if (Boolean.valueOf(isOrderDeliveryCalender)) {

						// Reporter.log("====***==== Subtestcase for order
						// delivery date-> "
						// + strSearchByDeliveryValue.toLowerCase() + " starts
						// ====***====");

						SelectDeliveryDateByCriteria(strSearchByDeliveryValue, strOrderDeliverFromDate,
								strOrderDeliveryToDate);
					} else {
						strSearchByDeliveryValue = "";
						strOrderDeliverFromDate = "";
						strOrderDeliveryToDate = "";
					}

					if (Boolean.valueOf(isSearchBy)) {

						searchByValueValidation(subTcList, objSA, strSearchValue, strSearchBy);
						// Reporter.log("====***==== Subtestcase for-> " +
						// strSearchBy + "-> " + strSearchValue
						// + " ends ====***====");

					} else {
						strSearchBy = "";
						strSearchValue = "";
					}

					if (Boolean.valueOf(isSortBy)) {

						sortByTotalCostValidation(sortByValue, subTcList, objSA);
						// Reporter.log("====***==== Subtestcase for-> " +
						// sortByValue + " ends ====***====");
					} else {
						sortByValue = "";
					}
					if (Boolean.valueOf(isOrderStatus)) {

						orderStatusValidation(subTcList, objSA, orderStatusValue, isMultipleOrderStatus);
						// Reporter.log("====***==== Subtestcase for-> " +
						// orderStatusValue + " ends ====***====");
					} else {
						orderStatusValue = "";
					}

					if (Boolean.valueOf(isOrderCreationCalender)) {

						selectedOrderCreationDateValidation(subTcList, objSA, strSearchByCreationValue,
								strOrderCreationFromDate, strOrderCreationToDate);
						// Reporter.log("====***==== Subtestcase for order
						// creation date-> "
						// + strSearchByCreationValue.toLowerCase() + " ends
						// ====***====");

					} else {
						strSearchByCreationValue = "";
						strOrderCreationFromDate = "";
						strOrderCreationToDate = "";
					}
					if (Boolean.valueOf(isOrderDeliveryCalender)) {

						selectedDeliveryDateValidation(subTcList, objSA, strSearchByDeliveryValue,
								strOrderDeliverFromDate, strOrderDeliveryToDate);
						// Reporter.log("====***==== Subtestcase for order
						// delivery date-> "
						// + strSearchByDeliveryValue.toLowerCase() + " ends
						// ====***====");

					} else {
						strSearchByDeliveryValue = "";
						strOrderDeliverFromDate = "";
						strOrderDeliveryToDate = "";
					}

					finalTestCaseName = getTestCaseName(strTestCaseName, strSearchBy, strSearchValue, sortByValue,
							orderStatusValue, strSearchByCreationValue, strSearchByDeliveryValue);
					Reporter.log("---***--- Combination " + combination + " FinalTestCaseName-> " + finalTestCaseName
							+ "---***---");
					Reporter.log("====***==== Combination " + combination + " ends ====***====");
					Reporter.log("----------------------------------------##---------------------------------------");
					Thread.sleep(1000);
					combination++;
				}

			}
			iTestCaseRow--;

		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();
		// Reporter.log(finalTestCaseName + "passed successfully");

	}

	public static void orderHistoryMultipleOptions_N24(String strExcelTab, String testCaseName) throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";

		// String strSearchByActualValue = null;

		sMaintTestCaseName = "OrderHistoryFilterByMultipleOptions";

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data file name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_Multiple.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_Multiple_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_Multiple_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_Password_PROD_CANADA);

		}
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();
		int combination = 1;
		while (iTestCaseRow >= 1) {

			String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple.Col_TestCaseName);
			String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_Multiple_N24.Col_IsIncluded_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_IsIncluded_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_IsIncluded_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_IsIncluded_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_IsIncluded_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_Multiple_N24.Col_IsIncluded_PROD_CANADA);
			}
			if (testCaseName.contains(strTestCaseName)) {

				if (Boolean.valueOf(isIncluded)) {
					if (combination > 1) {

						OrderHistorySearchPage.click_ClearAllLink();

					}
					Reporter.log("    ");
					Reporter.log("===***==== Combination " + combination + " starts ====***====");
					String strSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_IsSearchBy_PRDO_USA);
					String strSearchValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_SearchValue_PROD_USA);
					String sortByValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_PROD_USA);
					String orderStatusValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_PROD_USA);
					String strOrderCreationFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationStartDate_PROD_USA);
					String strOrderCreationToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationEndDate_PROD_USA);
					String strOrderDeliverFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryStartDate_PROD_USA);
					String strOrderDeliveryToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryEndDate_PROD_USA);

					String strSearchByCreationValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_SearchByOrderCreationValue_PROD_USA);

					String strSearchByDeliveryValue = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_SearchByDeliveryValue_PROD_USA);

					String isSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_PROD_USA);

					String isSortBy = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_IsSortBy_PROD_USA);

					String isOrderStatus = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderStatus_PROD_USA);

					String isOrderCreationCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderCreationDate_PROD_USA);

					String isOrderDeliveryCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderDeliveryDate_PROD_USA);

					boolean isMultipleOrderStatus = false;
					if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSearchBy_UAT_USA);
						strSearchValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchValue_UAT_USA);
						sortByValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_UAT_USA);
						orderStatusValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_UAT_USA);
						strOrderCreationFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationStartDate_UAT_USA);
						strOrderCreationToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationEndDate_UAT_USA);
						strOrderDeliverFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryStartDate_UAT_USA);
						strOrderDeliveryToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryEndDate_UAT_USA);

						strSearchByCreationValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByOrderCreationValue_UAT_USA);

						strSearchByDeliveryValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByDeliveryValue_UAT_USA);

						isSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_UAT_USA);

						isSortBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSortBy_UAT_USA);

						isOrderStatus = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderStatus_UAT_USA);

						isOrderCreationCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderCreationDate_UAT_USA);

						isOrderDeliveryCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderDeliveryDate_UAT_USA);
					} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSearchBy_UAT_CANADA);
						strSearchValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchValue_UAT_CANADA);
						sortByValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_UAT_CANADA);
						orderStatusValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_UAT_CANADA);
						strOrderCreationFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationStartDate_UAT_CANADA);
						strOrderCreationToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationEndDate_UAT_CANADA);
						strOrderDeliverFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryStartDate_UAT_CANADA);
						strOrderDeliveryToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryEndDate_UAT_CANADA);

						strSearchByCreationValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByOrderCreationValue_UAT_CANADA);

						strSearchByDeliveryValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByDeliveryValue_UAT_CANADA);

						isSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_UAT_CANADA);

						isSortBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSortBy_UAT_CANADA);

						isOrderStatus = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderStatus_UAT_CANADA);

						isOrderCreationCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderCreationDate_UAT_CANADA);

						isOrderDeliveryCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderDeliveryDate_UAT_CANADA);
					} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSearchBy_QA_USA);
						strSearchValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchValue_QA_USA);
						sortByValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_QA_USA);
						orderStatusValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_QA_USA);
						strOrderCreationFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationStartDate_QA_USA);
						strOrderCreationToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationEndDate_QA_USA);
						strOrderDeliverFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryStartDate_QA_USA);
						strOrderDeliveryToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryEndDate_QA_USA);

						strSearchByCreationValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByOrderCreationValue_QA_USA);

						strSearchByDeliveryValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByDeliveryValue_QA_USA);

						isSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_QA_USA);

						isSortBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSortBy_QA_USA);

						isOrderStatus = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderStatus_QA_USA);

						isOrderCreationCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderCreationDate_QA_USA);

						isOrderDeliveryCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderDeliveryDate_QA_USA);
					} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSearchBy_QA_CANADA);
						strSearchValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchValue_QA_CANADA);
						sortByValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_QA_CANADA);
						orderStatusValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_QA_CANADA);
						strOrderCreationFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationStartDate_QA_CANADA);
						strOrderCreationToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationEndDate_QA_CANADA);
						strOrderDeliverFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryStartDate_QA_CANADA);
						strOrderDeliveryToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryEndDate_QA_CANADA);

						strSearchByCreationValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByOrderCreationValue_QA_CANADA);

						strSearchByDeliveryValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByDeliveryValue_QA_CANADA);

						isSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_QA_CANADA);

						isSortBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSortBy_QA_CANADA);

						isOrderStatus = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderStatus_QA_CANADA);

						isOrderCreationCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderCreationDate_QA_CANADA);

						isOrderDeliveryCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderDeliveryDate_QA_CANADA);
					} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
						strSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSearchBy_PROD_CANADA);
						strSearchValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchValue_PROD_CANADA);
						sortByValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SortBy_PROD_CANADA);
						orderStatusValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_PROD_CANADA);
						strOrderCreationFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationStartDate_PROD_CANADA);
						strOrderCreationToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderCreationEndDate_PROD_CANADA);
						strOrderDeliverFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryStartDate_PROD_CANADA);
						strOrderDeliveryToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_DeliveryEndDate_PROD_CANADA);

						strSearchByCreationValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByOrderCreationValue_PROD_CANADA);

						strSearchByDeliveryValue = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_SearchByDeliveryValue_PROD_CANADA);

						isSearchBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_OrderStatus_PROD_CANADA);

						isSortBy = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsSortBy_PROD_CANADA);

						isOrderStatus = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderStatus_PROD_CANADA);

						isOrderCreationCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderCreationDate_PROD_CANADA);

						isOrderDeliveryCalender = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantOrderHistorySearch_Multiple_N24.Col_IsOrderDeliveryDate_PROD_CANADA);
					}
					if (Boolean.valueOf(isSearchBy)) {

						// Reporter.log("--***-- Subtestcase for-> " +
						// strSearchBy + "-> " + strSearchValue
						// + " starts ====***====");
						selectSearchValue(strSearchValue, strSearchBy);
					} else {
						strSearchBy = "";
					}

					if (Boolean.valueOf(isSortBy)) {

						// sortByValue = ExcelUtils.getCellDataInt(iTestCaseRow,
						// ConstantOrderHistorySearch_Multiple.Col_SortBy);

						// Reporter.log("====***==== Subtestcase for-> " +
						// sortByValue + " starts ====***====");

						sortByTotalCostValue(sortByValue);
					} else {
						sortByValue = "";
					}
					if (Boolean.valueOf(isOrderStatus)) {

						String[] orderStatusArray = orderStatusValue.split(",");
						if (orderStatusArray.length > 1) {
							isMultipleOrderStatus = true;
						}
						// Reporter.log("====***==== Subtestcase for-> " +
						// orderStatusValue + " starts ====***====");
						selectOrderStatus(orderStatusValue, isMultipleOrderStatus);
					} else {
						orderStatusValue = "";
					}
					if (Boolean.valueOf(isOrderCreationCalender)) {

						// Reporter.log("====***==== Subtestcase for order
						// creation date-> "
						// + strSearchByCreationValue.toLowerCase() + " starts
						// ====***====");

						SelectOrederCreationDateByCriteria(strSearchByCreationValue, strOrderCreationFromDate,
								strOrderCreationToDate);
					} else {
						strOrderCreationFromDate = "";
						strOrderCreationToDate = "";
					}
					if (Boolean.valueOf(isOrderDeliveryCalender)) {

						// Reporter.log("====***==== Subtestcase for order
						// delivery date-> "
						// + strSearchByDeliveryValue.toLowerCase() + " starts
						// ====***====");

						SelectDeliveryDateByCriteria(strSearchByDeliveryValue, strOrderDeliverFromDate,
								strOrderDeliveryToDate);
					} else {
						strSearchByDeliveryValue = "";
						strOrderDeliverFromDate = "";
						strOrderDeliveryToDate = "";
					}

					if (Boolean.valueOf(isSearchBy)) {

						searchByValueValidation(subTcList, objSA, strSearchValue, strSearchBy);
						// Reporter.log("====***==== Subtestcase for-> " +
						// strSearchBy + "-> " + strSearchValue
						// + " ends ====***====");

					} else {
						strSearchBy = "";
						strSearchValue = "";
					}

					if (Boolean.valueOf(isSortBy)) {

						sortByTotalCostValidation(sortByValue, subTcList, objSA);
						// Reporter.log("====***==== Subtestcase for-> " +
						// sortByValue + " ends ====***====");
					} else {
						sortByValue = "";
					}
					if (Boolean.valueOf(isOrderStatus)) {

						orderStatusValidation(subTcList, objSA, orderStatusValue, isMultipleOrderStatus);
						// Reporter.log("====***==== Subtestcase for-> " +
						// orderStatusValue + " ends ====***====");
					} else {
						orderStatusValue = "";
					}

					if (Boolean.valueOf(isOrderCreationCalender)) {

						selectedOrderCreationDateValidation(subTcList, objSA, strSearchByCreationValue,
								strOrderCreationFromDate, strOrderCreationToDate);
						// Reporter.log("====***==== Subtestcase for order
						// creation date-> "
						// + strSearchByCreationValue.toLowerCase() + " ends
						// ====***====");

					} else {
						strSearchByCreationValue = "";
						strOrderCreationFromDate = "";
						strOrderCreationToDate = "";
					}
					if (Boolean.valueOf(isOrderDeliveryCalender)) {

						selectedDeliveryDateValidation(subTcList, objSA, strSearchByDeliveryValue,
								strOrderDeliverFromDate, strOrderDeliveryToDate);
						// Reporter.log("====***==== Subtestcase for order
						// delivery date-> "
						// + strSearchByDeliveryValue.toLowerCase() + " ends
						// ====***====");

					} else {
						strSearchByDeliveryValue = "";
						strOrderDeliverFromDate = "";
						strOrderDeliveryToDate = "";
					}

					finalTestCaseName = getTestCaseName(strTestCaseName, strSearchBy, strSearchValue, sortByValue,
							orderStatusValue, strSearchByCreationValue, strSearchByDeliveryValue);
					Reporter.log("---***--- Combination " + combination + " FinalTestCaseName-> " + finalTestCaseName
							+ "---***---");
					Reporter.log("====***==== Combination " + combination + " ends ====***====");
					Reporter.log("----------------------------------------##---------------------------------------");
					Thread.sleep(1000);
					combination++;
				}

			}
			iTestCaseRow--;

		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();
		// Reporter.log(finalTestCaseName + "passed successfully");

	}

	public static void orderHistorySelectOrderDeliveryDate(String strExcelTab, String testCaseName) throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		@SuppressWarnings("unused")
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";

		sMaintTestCaseName = "orderHistorySelectOrderDeliveryDate";

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data file name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);

		String userName = "";
		String password = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantOrderHistorySearch_ValueDate.Col_Password_QA_CA);
		}

		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();

		while (iTestCaseRow >= 1) {

			boolean flagIsIncluded = false;
			String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
			String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate.Col_IsIncluded);

			if (!isIncluded.equalsIgnoreCase("FALSE"))
				flagIsIncluded = true;

			if (flagIsIncluded) {
				if (strTestCaseName.equalsIgnoreCase(testCaseName)) {

					String strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_SearchByDate);

					String strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_StartDate);
					String strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantOrderHistorySearch_ValueDate.Col_EndDate);

					finalTestCaseName = getTestCaseName(strTestCaseName, strSearchByDate, "");

					selectOrderDeliveryDate(subTcList, objSA, strSearchByDate, strFromDate, strToDate);
				}
			}
			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();

	}

	public static void orderHistorySelectOrderDeliveryDate_N24(String strExcelTab, String testCaseName)
			throws Throwable {
		ArrayList<String> subTcList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		@SuppressWarnings("unused")
		String finalTestCaseName = "";
		String sMaintTestCaseName = null;
		int iTestCaseRow = 0;
		// String sTestCaseName = "";

		// String strSearchByActualValue = null;

		sMaintTestCaseName = "OrderHistorySearchByOrderCreationDate";

		String FileTestData = PropertyLoader.getInstance().getProperty("FileName");
		System.out.println("The File Path and name of the file is=> " + FileTestData);
		ExcelUtils.setExcelFile(FileTestData, strExcelTab);
		System.out.println("Excel data file name=>" + strExcelTab);
		iTestCaseRow = ExcelUtils.getRowContains(sMaintTestCaseName,
				ConstantOrderHistorySearch_ValueDate.Col_TestCaseName);
		System.out.println("testcase row is=" + iTestCaseRow);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_CANADA);
		}
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		Reporter.log("Step 2: The sign in action performed successfully");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		AccountManagementPage.click_OrderHistoryLink();

		while (iTestCaseRow >= 1) {

			boolean flagIsIncluded = false;
			String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_TestCaseName);

			String isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_PROD_USA);
			String strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_PROD_USA);

			String strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_PROD_USA);
			String strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_UAT_USA);
				strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_UAT_USA);

				strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_UAT_USA);
				strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_UAT_CANADA);
				strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_UAT_CANADA);

				strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_UAT_CANADA);
				strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_QA_USA);
				strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_QA_USA);

				strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_QA_USA);
				strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_QA_CANADA);
				strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_QA_CANADA);

				strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_QA_CANADA);
				strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				isIncluded = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_IsIncluded_PROD_CANADA);
				strSearchByDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchByDate_PROD_CANADA);

				strFromDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_StartDate_PROD_CANADA);
				strToDate = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EndDate_PROD_CANADA);
			}
			if (!isIncluded.equalsIgnoreCase("FALSE"))
				flagIsIncluded = true;

			if (strTestCaseName.equalsIgnoreCase(testCaseName) && flagIsIncluded) {

				finalTestCaseName = getTestCaseName(strTestCaseName, strSearchByDate, "");

				selectOrderDeliveryDate(subTcList, objSA, strSearchByDate, strFromDate, strToDate);
			}

			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTcList);
		objSA.assertAll();

	}

	public static void selectOrderDeliveryDate(ArrayList<String> subTcList, SoftAssert objSA, String strSearchByDate,
			String strFromDate, String strToDate) throws Throwable, InterruptedException {
		SelectDeliveryDateByCriteria(strSearchByDate, strFromDate, strToDate);

		selectedDeliveryDateValidation(subTcList, objSA, strSearchByDate, strFromDate, strToDate);
	}

	public static void postDateVerificationSoftAssert(String strDateListboxName, String strDateValue,
			ArrayList<String> searchDateStatus, ArrayList<String> subTcList, SoftAssert objSA) throws ParseException {
		boolean issubTestCaseFail = false;
		boolean flgNoresultfoundMsg = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistoryPage.NoresultFoundXpath"), 2);
		if (flgNoresultfoundMsg) {

			subTcList.add(strDateListboxName + strDateValue
					+ "'Order history page'-> 'No result found' message present => " + flgNoresultfoundMsg);
			objSA.assertFalse(flgNoresultfoundMsg,
					strDateListboxName + strDateValue + " 'Order history page'-> 'No result found' message present");

		} else {
			issubTestCaseFail = searchDateStatus.contains("false");
			subTcList.add(
					strDateListboxName + strDateValue + " 'Order history page' dates matches=> " + !issubTestCaseFail);
			objSA.assertTrue(!issubTestCaseFail,
					strDateListboxName + strDateValue + " 'Order history page' dates matches");
		}

	}

	public static ArrayList<String> getOrderCreationCustomRangeDateList(ArrayList<Date> dates) throws ParseException {
		ArrayList<String> dateList = new ArrayList<String>();
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");

		for (int i = 0; i < dates.size(); i++) {
			Date lDate = dates.get(i);
			String ds = formatter.format(lDate);
			String dateString = ds.substring(0, 2);
			String monthString = ds.substring((ds.indexOf("/") + 1), ds.lastIndexOf("/"));
			monthString = CommonMethods.getShortMonthName(Integer.valueOf(monthString));
			String yearString = ds.substring((ds.lastIndexOf("/") + 1));

			dateList.add(monthString + dateString.replaceAll("^0+(?!$)", "") + "," + yearString);

		}

		return dateList;
	}

	public static ArrayList<String> getOrderDeliveryCustomRangeDateList(ArrayList<Date> dates) throws ParseException {
		ArrayList<String> dateList = new ArrayList<String>();
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");

		for (int i = 0; i < dates.size(); i++) {
			Date lDate = dates.get(i);
			String ds = formatter.format(lDate);
			String dateString = ds.substring(0, 2);
			String monthString = ds.substring((ds.indexOf("/") + 1), ds.lastIndexOf("/"));
			monthString = CommonMethods.getShortMonthName(Integer.valueOf(monthString));
			String yearString = ds.substring((ds.lastIndexOf("/") + 1));

			dateList.add(dateString + monthString + yearString);

		}

		return dateList;
	}

	public static String verifyOrderNumberAtOrderHistoryPage(String orderConfmtnPageOrderNo)
			throws InterruptedException, ParseException {

		Thread.sleep(2000);
		boolean isShowMoreItemButtonExist = false;

		boolean isOrderNoPresent = false;

		int loopCount = 1;
		int initialTotalOrderTileCount = 0;

		String strOrderHistoryPageOrderNo = "";
		String strOrderProductItemKey = "";
		String strItemKey = "";
		int orderCountAfterPagination = 0;
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")));

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath"), 10);
		List<WebElement> ordersTileList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")));
		System.out.println("ordersGridList => " + ordersTileList.size());
		initialTotalOrderTileCount = ordersTileList.size();

		System.out.println("initialTotalOrderTileCount => " + initialTotalOrderTileCount);

		for (int i = 1; i <= initialTotalOrderTileCount; i++) {
			// String strOrdersTileXpath = PropertyLoader.getInstance()
			// .getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")
			// + "[" + i + "]";

			try {
				strOrderHistoryPageOrderNo = OrderHistorySearchPage.get_OrderNumberElement(i).getText();
				strOrderProductItemKey = OrderHistorySearchPage.get_OrderItemKey(i).getText();
				strItemKey = strOrderProductItemKey.substring(strOrderProductItemKey.indexOf('|') + 1);

			} catch (Exception e) {
				System.out.println("Order number is not present");

			}

			if (orderConfmtnPageOrderNo.equals(strOrderHistoryPageOrderNo)) {

				System.out.println(
						"Post Validation=> 'OrderNumber'=> 'OrderConformation Page' & 'OrderHistory Page'  Match=> "
								+ strOrderHistoryPageOrderNo);
				Reporter.log(
						"Post Validation=> 'OrderNumber'=> 'OrderConformation Page' & 'OrderHistory Page'  Match=> "
								+ strOrderHistoryPageOrderNo);
				isOrderNoPresent = true;

				break;
			}
		}
		if (!isOrderNoPresent) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath")));

			isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath"),
					1);

			if (!isShowMoreItemButtonExist)

			{
				System.out.println(
						"Post Validation=> 'OrderNumber'=> 'OrderConformation Page' & 'OrderHistory Page'  Match=> "
								+ strOrderHistoryPageOrderNo);
				Reporter.log(
						"Post Validation=> 'OrderNumber'=> 'OrderConformation Page' & 'OrderHistory Page'  Match=> "
								+ strOrderHistoryPageOrderNo);
				Assert.assertTrue(isOrderNoPresent,
						"'OrderNumber's'=> 'OrderConformation Page' & 'OrderHistory Page' Should Be Match ");
			} else {

				while (isShowMoreItemButtonExist && loopCount <= 4) {

					OrderHistorySearchPage.click_OrderHistoryShowMoreButton();

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")));
					ordersTileList.clear();

					ordersTileList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")));
					System.out.println("ordersGridList => " + ordersTileList.size());

					int tempCnt = ordersTileList.size();
					orderCountAfterPagination = tempCnt - initialTotalOrderTileCount;

					System.out.println("initialTotalOrderTileCount => " + initialTotalOrderTileCount);
					System.out.println("orderCountAfterPagination => " + orderCountAfterPagination);

					for (int j = initialTotalOrderTileCount + 1; j <= tempCnt; j++) {
						String strOrdersTileXpath = PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath") + "[" + j + "]";

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strOrdersTileXpath));
						try {
							strOrderHistoryPageOrderNo = OrderHistorySearchPage.get_OrderNumberElement(j).getText();
						} catch (Exception e) {
							System.out.println("Order number not present");

						}

						if (orderConfmtnPageOrderNo.equals(strOrderHistoryPageOrderNo)) {

							System.out.println(
									"Post Validation=> 'OrderNumber'=> 'OrderConformation Page' & 'OrderHistory Page'  Match=> "
											+ strOrderHistoryPageOrderNo);
							Reporter.log(
									"Post Validation=> 'OrderNumber'=> 'OrderConformation Page' & 'OrderHistory Page'  Match=> "
											+ strOrderHistoryPageOrderNo);
							isOrderNoPresent = true;
							break;

						}
					}
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath")));

					isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath"),
							1);
					loopCount++;
				}
				Reporter.log(
						"Post Validation=> 'Order Conformation Page' & 'Order History Page'  Order  Number Not Matches=> "
								+ orderConfmtnPageOrderNo);
				Assert.assertTrue(isOrderNoPresent,
						"Post Validation=> 'Order Conformation Page' & 'Order History Page'  Order Number Not Matches=> "
								+ orderConfmtnPageOrderNo);

			}

		}
		return strItemKey;

	}

	public static String verifyOrderStatuschangeAtOrderHistoryPage(String orderConfmtnPageOrderNo,
			String strOrderStatusText) throws InterruptedException, ParseException {

		boolean isShowMoreItemButtonExist = false;

		boolean isOrderStatusChange = false;

		int loopCount = 1;
		int initialTotalOrderTileCount = 0;

		String strOrderHistoryPageOrderNo = "";
		String strOrderProductItemKey = "";
		String strItemKey = "";
		String itemOrderStatus = "";
		int orderCountAfterPagination = 0;
		boolean isOrderNumberFound = false;

		String strProductTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath");

		String strOrderStatusXpath = PropertyLoader.getInstance().getProperty("OrderHistory.Productorderstatus");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strProductTileXpath));
		Thread.sleep(6000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strProductTileXpath, 10);
		List<WebElement> ordersTileList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")));
		System.out.println("ordersGridList => " + ordersTileList.size());
		initialTotalOrderTileCount = ordersTileList.size();

		System.out.println("initialTotalOrderTileCount => " + initialTotalOrderTileCount);

		for (int i = 1; i <= initialTotalOrderTileCount; i++) {
			// String strOrdersTileXpath = strProductTileXpath + "[" + i + "]";

			try {
				strOrderHistoryPageOrderNo = OrderHistorySearchPage.get_OrderNumberElement(i).getText();
				System.out.println("strOrderHistoryPageOrderNo--> " + strOrderHistoryPageOrderNo);
				strOrderProductItemKey = OrderHistorySearchPage.get_OrderItemKey(i).getText();
				System.out.println("strOrderProductItemKey--> " + strOrderProductItemKey);
				strItemKey = strOrderProductItemKey.substring(strOrderProductItemKey.indexOf('|') + 1);

			} catch (Exception e) {
				System.out.println("Order number is not present");

			}

			if (orderConfmtnPageOrderNo.equals(strOrderHistoryPageOrderNo)) {

				itemOrderStatus = OrderHistorySearchPage.get_OrderStatus(i, strProductTileXpath, strOrderStatusXpath)
						.getText().trim();

				isOrderStatusChange = CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase().trim()
						.contains(CommonMethods.getStringTrimmingSpaces(strOrderStatusText).toLowerCase().trim());

				System.out.println("Post Validation=> 'Order History Page'-> 'Order Number'-> "
						+ orderConfmtnPageOrderNo + "'Order Status'->" + itemOrderStatus);

				Reporter.log("Post Validation=> 'Order History Page'-> 'Order Number'-> " + orderConfmtnPageOrderNo
						+ "'Order Status'-> " + itemOrderStatus);

				isOrderNumberFound = true;

				break;
			}
		}

		if (!isOrderNumberFound) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath")));

			isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath"),
					1);

			if (!isShowMoreItemButtonExist)

			{

				Assert.assertTrue(isOrderStatusChange, "'Order History Page'-> 'Order Number'-> "
						+ orderConfmtnPageOrderNo + "'Order Status'-> " + itemOrderStatus + " changed");
			} else {

				while (isShowMoreItemButtonExist && loopCount <= 15 && !isOrderNumberFound) {

					OrderHistorySearchPage.click_OrderHistoryShowMoreButton();

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")));
					ordersTileList.clear();
					Thread.sleep(5000);
					ordersTileList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath")));
					System.out.println("ordersGridList => " + ordersTileList.size());

					int tempCnt = ordersTileList.size();
					orderCountAfterPagination = tempCnt - initialTotalOrderTileCount;

					System.out.println("initialTotalOrderTileCount => " + initialTotalOrderTileCount);
					System.out.println("orderCountAfterPagination => " + orderCountAfterPagination);

					for (int j = initialTotalOrderTileCount + 1; j <= tempCnt; j++) {
						// String strOrdersTileXpath = strProductTileXpath + "["
						// + j + "]";

						try {
							strOrderHistoryPageOrderNo = OrderHistorySearchPage.get_OrderNumberElement(j).getText();
							System.out.println("strOrderHistoryPageOrderNo--> " + strOrderHistoryPageOrderNo);
						} catch (Exception e) {
							System.out.println("Order number not present");

						}

						if (orderConfmtnPageOrderNo.equals(strOrderHistoryPageOrderNo)) {

							itemOrderStatus = OrderHistorySearchPage
									.get_OrderStatus(j, strProductTileXpath, strOrderStatusXpath).getText().trim();

							isOrderStatusChange = CommonMethods.getStringTrimmingSpaces(itemOrderStatus).toLowerCase()
									.trim().contains(CommonMethods.getStringTrimmingSpaces(strOrderStatusText)
											.toLowerCase().trim());

							System.out.println("Post Validation=> 'Order History Page'-> 'Order Number'-> "
									+ orderConfmtnPageOrderNo + "'Order Status'-> " + itemOrderStatus);

							Reporter.log("Post Validation=> 'Order History Page'-> 'Order Number'-> "
									+ orderConfmtnPageOrderNo + "'Order Status'-> " + itemOrderStatus);

							isOrderNumberFound = true;
							Assert.assertTrue(isOrderStatusChange, "'Order History Page'-> 'Order Number'-> "
									+ orderConfmtnPageOrderNo + "'Order Status'-> " + itemOrderStatus + " changed");

							break;

						}

					}

					initialTotalOrderTileCount = tempCnt;

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath")));

					isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath"),
							1);

					loopCount++;

				}

				Assert.assertTrue(isOrderNumberFound, "'Order History Page'-> 'Order Number'-> "
						+ orderConfmtnPageOrderNo + " Present in set pagination count");

			}

		} else {

			Assert.assertTrue(isOrderStatusChange, "'Order History Page'-> 'Order Number'-> " + orderConfmtnPageOrderNo
					+ "'Order Status'-> " + itemOrderStatus + " changed");

		}

		return strItemKey;

	}

	@SuppressWarnings("unused")
	public static void verifyNonCancellabelItemPresentAtCancellationPage()
			throws ParseException, Throwable, InterruptedException {

		ArrayList<String> nonCancelleableProductNameList = new ArrayList<String>();
		ArrayList<String> cancelleableProductNameList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		boolean isCancelledOrderStatusPresent;
		String strOrderGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderGridList");
		String strItemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderGrid.ItemGrid");
		// String strNoncancellableItemMSGXpath = PropertyLoader.getInstance()
		// .getProperty("OrderHistory.OrderGrid.ItemGrid.NonCancellableItemMsg");
		String strOrderNumberXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber");

		String strCancelItemNameXpath = PropertyLoader.getInstance()
				.getProperty("OrderHistory.CancelOrder.ProductName");

		String strProductNameXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemwiseGrid.ProductName");

		String strOrderStatusXpath = PropertyLoader.getInstance().getProperty("OrderHistory.Productorderstatus");

		String strReasonForCancellationListBox = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellationListBox");
		String strReasonForCancellationReasonList = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellation.ReasonList");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strOrderGridXpath, 5);

		List<WebElement> orderGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strOrderGridXpath));
		for (int i = 1; i <= orderGridList.size(); i++) {

			String orderNumber = OrderHistorySearchPage.get_OrderNumber(i, strOrderGridXpath, strOrderNumberXpath)
					.getText();
			if (ConstantMain.PlacedOrderNumber.equalsIgnoreCase(orderNumber)) {

				List<WebElement> orderItemwiseList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strOrderGridXpath + "[" + i + "]" + strItemGridXpath));
				int j = 1;
				for (WebElement webElement : orderItemwiseList) {

					System.out.println("webElement--> " + webElement);

					boolean isNonCancellableItemMsgPresent = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
							(By.xpath(strOrderGridXpath + "[" + i + "]" + strItemGridXpath + "[" + j + "]"
									+ PropertyLoader.getInstance()
											.getProperty("OrderHistory.OrderGrid.ItemGrid.NonCancellableItemMsg"))));
					if (isNonCancellableItemMsgPresent) {

						System.out.println("Product name--> " + webElement
								.findElement(By.xpath(strItemGridXpath + "[" + j + "]" + strProductNameXpath))
								.getText());
						nonCancelleableProductNameList.add(
								webElement.findElement(By.xpath(strItemGridXpath + "[" + j + "]" + strProductNameXpath))
										.getText());

					}
					j++;
				}

				OrderHistorySearchPage.get_CancelOrderButton(i).click();

				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strCancelItemNameXpath,
						10);

				List<WebElement> cancellableItemList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strCancelItemNameXpath));
				for (int k = 0; k < cancellableItemList.size(); k++) {

					cancelleableProductNameList.add(cancellableItemList.get(k).getText());

				}

				boolean isCancellableItemPresentForCancellation = nonCancelleableProductNameList
						.contains(cancelleableProductNameList);

				Assert.assertFalse(isCancellableItemPresentForCancellation,
						"Order history-> Cancel order-> Non cancellable item present");

				List<WebElement> itemCheckboxList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox")));
				for (int l = 1; l <= itemCheckboxList.size(); l++) {
					CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelItemCheckbox") + "["
									+ l + "]"),
							"CancellationWindowItemCheckbox");
				}

				OrderHistorySearchAction.Select_CancellationReason(strReasonForCancellationListBox,
						strReasonForCancellationReasonList, "");
				OrderHistorySearchPage.click_CancelItemsButton();

				boolean isCancellationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrder.CancellationMessage"), 50);
				Assert.assertTrue(isCancellationMsgPresent,
						"'Order history page'-> Cancel order -> Order cancellation message present");
				Reporter.log("Order cancellation message at web-> "
						+ OrderHistorySearchPage.get_CancellationMsg().getText());

				Thread.sleep(3000);

			}

			break;
		}

		Reporter.log("Verify product status changed to cancelled...");

		orderGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strOrderGridXpath));
		for (int i = 1; i <= orderGridList.size(); i++) {
			String orderNumber = OrderHistorySearchPage.get_OrderNumber(i, strOrderGridXpath, strOrderNumberXpath)
					.getText();
			if (ConstantMain.PlacedOrderNumber.equalsIgnoreCase(orderNumber)) {

				List<WebElement> orderItemwiseList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strOrderGridXpath + "[" + i + "]" + strItemGridXpath));
				int j = 1;
				for (WebElement webElement : orderItemwiseList) {

					System.out.println("webElement--> " + webElement);

					String strProductName = webElement
							.findElement(By.xpath(strItemGridXpath + "[" + j + "]" + strProductNameXpath)).getText()
							.trim();

					strProductName = strProductName.substring(0, strProductName.indexOf("|")).trim();

					System.out.println("Product name--> " + strProductName);
					boolean isCancelledProductPresent = cancelleableProductNameList.contains(strProductName);
					if (isCancelledProductPresent) {
						String strOrderStatus = OrderHistorySearchPage
								.get_OrderStatus(j, strItemGridXpath, strOrderStatusXpath).getText();

						System.out.println("strOrderStatus--> " + strOrderStatus);

						isCancelledOrderStatusPresent = CommonMethods.getStringTrimmingSpaces(PropertyLoader.getInstance()
										.getProperty("OrderHistory.CancelledItemOrderStatus"))
								.toLowerCase().trim()
								.contains(CommonMethods.getStringTrimmingSpaces(strOrderStatus).toLowerCase().trim());

						objSA.assertTrue(isCancelledOrderStatusPresent, "'Order history page-> Order Number-> "
								+ orderNumber + j + "th Product in order Cancellaed order status present");

					}

					j++;
				}

				break;
			}

		}

		objSA.assertAll();
	}

	@SuppressWarnings("unused")
	public static void verifyItemwiseCancellationAtOrderHistoryPage()
			throws ParseException, Throwable, InterruptedException {

		SoftAssert objSA = new SoftAssert();
		boolean isCancelledOrderStatusPresent = false;
		boolean isCancelOrderLinkPresent = true;
		String strOrderGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderGridList");
		String strItemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderGrid.ItemGrid");

		String strOrderNumberXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber");
		String strCancellableItemNameAtOrderHistoryPage = "";
		String strCancellableItemNameAtOrderCancellationTile = "";
		boolean isCancellableItemNameMatch = false;
		String strCancelItemNameXpath = PropertyLoader.getInstance()
				.getProperty("OrderHistory.CancelOrder.ProductName");

		String strProductNameXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemwiseGrid.ProductName");

		String strOrderStatusXpath = PropertyLoader.getInstance()
				.getProperty("OrderHistory.OrderGrid.ItemGrid.OrderStatus");

		String strCancelItemLinkXpath = PropertyLoader.getInstance()
				.getProperty("OrderHistory.OrderGrid.ItemGrid.CancelItemLink");
		String strReasonForCancellationListBox = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellationListBox");
		String strReasonForCancellationReasonList = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellation.ReasonList");

		Thread.sleep(3000);
		int j = 1;
		List<WebElement> orderGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strOrderGridXpath));
		for (int i = 1; i <= orderGridList.size(); i++) {

			String orderNumber = OrderHistorySearchPage.get_OrderNumber(i, strOrderGridXpath, strOrderNumberXpath)
					.getText();
			if (ConstantMain.PlacedOrderNumber.equalsIgnoreCase(orderNumber)) {

				List<WebElement> orderItemwiseList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strOrderGridXpath + "[" + i + "]" + strItemGridXpath));

				List<WebElement> temporderItemwiseList = orderItemwiseList;
				while (j <= temporderItemwiseList.size()) {

					String strItemwiseListXpath = strOrderGridXpath + "[" + i + "]" + strItemGridXpath + "[" + j + "]";

					System.out.println("j--> " + j);
					isCancelOrderLinkPresent = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
							(By.xpath(strItemwiseListXpath + strCancelItemLinkXpath)));
					if (isCancelOrderLinkPresent) {

						strCancellableItemNameAtOrderHistoryPage = OrderHistorySearchPage
								.get_ProductItemName(strItemwiseListXpath).getText();

						strCancellableItemNameAtOrderHistoryPage = strCancellableItemNameAtOrderHistoryPage
								.substring(0, strCancellableItemNameAtOrderHistoryPage.indexOf("|")).trim();

						Reporter.log("Click multiline item cancel order link");

						OrderHistorySearchPage.get_CancelItemLink(strItemwiseListXpath + strCancelItemLinkXpath)
								.click();
						CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
								"xpath==" + strCancelItemNameXpath, 10);

						strCancellableItemNameAtOrderCancellationTile = OrderHistorySearchPage
								.get_CancellableItemName(strCancelItemNameXpath).getText();

						isCancellableItemNameMatch = strCancellableItemNameAtOrderHistoryPage
								.equalsIgnoreCase(strCancellableItemNameAtOrderCancellationTile);

						objSA.assertTrue(isCancellableItemNameMatch,
								"'Cancel order tile'-> cancel item name and 'order history page' cancel item name match");

						orderCancellationFlow(strReasonForCancellationListBox, strReasonForCancellationReasonList);
						Thread.sleep(5000);
						Reporter.log("Verify product status changed to cancelled...");

						isCancelledOrderStatusPresent = verifyCancelledItemStatusAtOrderHistoryPage(objSA,
								strOrderGridXpath, strItemGridXpath, strOrderNumberXpath, strProductNameXpath,
								strOrderStatusXpath, strCancellableItemNameAtOrderCancellationTile);

					}

					if (isCancelledOrderStatusPresent) {
						orderItemwiseList = CommonMethods.getAllElements(getInstance().getDriver(),
								By.xpath(strOrderGridXpath + "[" + i + "]" + strItemGridXpath));

						temporderItemwiseList = orderItemwiseList;
						j = 1;
						isCancelledOrderStatusPresent = false;
					} else if (!isCancelledOrderStatusPresent || !isCancelOrderLinkPresent) {

						orderItemwiseList = CommonMethods.getAllElements(getInstance().getDriver(),
								By.xpath(strOrderGridXpath + "[" + i + "]" + strItemGridXpath));

						temporderItemwiseList = orderItemwiseList;

						j++;

					}
				}
				break;
			}

		}

		objSA.assertAll();

	}

	public static boolean verifyCancelledItemStatusAtOrderHistoryPage(SoftAssert objSA, String strOrderGridXpath,
			String strItemGridXpath, String strOrderNumberXpath, String strProductNameXpath, String strOrderStatusXpath,
			String strCancelledItemName) throws ParseException {

		boolean isCancelledOrderStatusPresent = false;
		List<WebElement> orderGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strOrderGridXpath));
		for (int i = 1; i <= orderGridList.size(); i++) {
			String orderNumber = OrderHistorySearchPage.get_OrderNumber(i, strOrderGridXpath, strOrderNumberXpath)
					.getText();
			if (ConstantMain.PlacedOrderNumber.equalsIgnoreCase(orderNumber)) {

				List<WebElement> orderItemwiseList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strOrderGridXpath + "[" + i + "]" + strItemGridXpath));
				int j = 1;
				for (WebElement webElement : orderItemwiseList) {

					System.out.println("webElement--> " + webElement);

					String strProductName = webElement
							.findElement(By.xpath(strItemGridXpath + "[" + j + "]" + strProductNameXpath)).getText()
							.trim();

					strProductName = strProductName.substring(0, strProductName.indexOf("|")).trim();

					System.out.println("Product name--> " + strProductName);
					boolean isCancelledProductPresent = strProductName.equalsIgnoreCase(strCancelledItemName);
					if (isCancelledProductPresent) {

						String strOrderStatus = webElement
								.findElement(By.xpath(strItemGridXpath + "[" + j + "]" + strOrderStatusXpath)).getText()
								.trim();

						System.out.println("strOrderStatus--> " + strOrderStatus);

						isCancelledOrderStatusPresent = CommonMethods
								.getStringTrimmingSpaces(PropertyLoader.getInstance()
										.getProperty("OrderHistory.CancelledItemOrderStatus"))
								.toLowerCase().trim()
								.contains(CommonMethods.getStringTrimmingSpaces(strOrderStatus).toLowerCase().trim());

						objSA.assertTrue(isCancelledOrderStatusPresent, "'Order history page-> Order Number-> "
								+ orderNumber + j + "th Product in order Cancellaed order status present");

						break;
					}

					j++;
				}

				break;
			}

		}

		return isCancelledOrderStatusPresent;
	}

	public static String orderDetailsPageCancelOrder(Boolean isVerifyStatusChange)
			throws ParseException, Throwable, InterruptedException {
		int randomNumber;
		int pageCount = 1;
		int itemSearchCount = 1;

		boolean isCancelOrderButtonPresent = false;
		boolean isCancelledOrderStatusPresent;
		String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");
		String strReasonForCancellationListBox = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellationListBox");
		String strReasonForCancellationReasonList = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellation.ReasonList");

		Thread.sleep(2000);
		AccountManagementAction.NavigateToAccountAdminPages("MYORDERS");

		boolean isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 20);

		while (isShowMoreButtonPresent && pageCount <= 4) {
			OrderHistorySearchPage.click_ShowMoreButton();
			isShowMoreButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton"), 5);
			pageCount++;
		}
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 5);

		List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));

		do {

			randomNumber = CommonMethods.getRandomInt(1, itemGridList.size());

			isCancelOrderButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "["
							+ randomNumber + "]"
							+ PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrderButton"),
					2);

			itemSearchCount++;
		} while (!isCancelOrderButtonPresent && itemSearchCount <= 10);

		OrderHistorySearchPage.click_ViewOrderLink(randomNumber);
		OrderHistorySearchPage.click_OrderDetailsCancelOrder();
		orderCancellationFlow(strReasonForCancellationListBox, strReasonForCancellationReasonList);

		Thread.sleep(3000);

		String strOrderDetailspgOrderStatus = OrderHistorySearchPage.get_OrderDetailsOrderStatus().getText();
		System.out.println("strOrderDetailspgOrderStatus--> " + strOrderDetailspgOrderStatus);
		String strOrderNum = OrderHistorySearchPage.get_OrderDetailsOrderNumber().getText();
		if (isVerifyStatusChange) {
			isCancelledOrderStatusPresent = strOrderDetailspgOrderStatus.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("OrderHistory.CancelledItemOrderStatus"));
			Assert.assertTrue(isCancelledOrderStatusPresent, "'Order history page' order status changed to cancelled");
		}
		return strOrderNum;
	}

	public static void verifyGlobalOrderCancellationMail(String username) throws Throwable {

		boolean isOrderCancellationMailPresent = false;

		int loopCount = 1;
		boolean isGoogleAdsenseInboxPresent = getInstance().getDriver().getCurrentUrl()
				.contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
		if (isGoogleAdsenseInboxPresent) {
			getInstance().getDriver().navigate().refresh();
		}
		// * go to your temporary mail button
		TempEmailPage.click_goToYourTempMailButton();

		TempEmailPage.enter_EmailIdInTextBox(username);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
				"EmailIdtextfield");
		do {
			Thread.sleep(2000);
			isGoogleAdsenseInboxPresent = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
			if (isGoogleAdsenseInboxPresent) {
				getInstance().getDriver().navigate().refresh();
				TempEmailPage.enter_EmailIdInTextBox(username);

				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
						"EmailIdtextfield");
			}
			getInstance().getDriver().navigate().refresh();

			boolean isMailPresentInInbox = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList"), 80);
			if (isMailPresentInInbox) {
				List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList")));
				int mailCount = mailSubjectList.size();
				for (int i = 1; i <= mailCount; i++) {
					String strGlobalMailSubject = TempEmailPage.get_MailSubject(i).getText();

					boolean isGlobalOrdeCancellationMailSubjectPresent = strGlobalMailSubject.contains(
							PropertyLoader.getInstance().getProperty("TempMail.GlobalOrderCancellationMailSubject"));

					if (isGlobalOrdeCancellationMailSubjectPresent) {

						// * verify subject order number
						isOrderCancellationMailPresent = strGlobalMailSubject.contains(ConstantMain.PlacedOrderNumber);

					}
					if (isOrderCancellationMailPresent) {
						Reporter.log("Received mail subject ---> " + strGlobalMailSubject);
						break;
					}
				}

			}
			System.out.println("loopCount=================================> " + loopCount);
			loopCount++;

		} while (!isOrderCancellationMailPresent && loopCount < 30);
		if (loopCount == 30) {
			System.out.println("Unable to receive 'Order cancellation notice' mail");
			Assert.assertTrue(false, "'Order cancellation notice' mail received");

		}
	}

	public static void verifyGlobalOrderCancellationMailTemp(String username) throws Throwable {

		boolean isOrderCancellationMailPresent = false;

		int loopCount = 1;

		do {
			Thread.sleep(2000);

			boolean isMailPresentInInbox = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp"), 80);
			if (isMailPresentInInbox) {
				List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp")));
				int mailCount = mailSubjectList.size();
				for (int i = 1; i <= mailCount; i++) {
					String strGlobalMailSubject = TempEmailPage.get_MailSubjectTemp(i).getText();

					boolean isGlobalOrdeCancellationMailSubjectPresent = strGlobalMailSubject.contains(
							PropertyLoader.getInstance().getProperty("TempMail.GlobalOrderCancellationMailSubject"));

					if (isGlobalOrdeCancellationMailSubjectPresent) {

						// * verify subject order number
						isOrderCancellationMailPresent = strGlobalMailSubject.contains(ConstantMain.PlacedOrderNumber);

					}
					if (isOrderCancellationMailPresent) {
						Reporter.log("Received mail subject ---> " + strGlobalMailSubject);
						break;
					}
				}

			}
			System.out.println("loopCount=================================> " + loopCount);
			loopCount++;

		} while (!isOrderCancellationMailPresent && loopCount < 30);
		if (loopCount == 30) {
			System.out.println("Unable to receive 'Order cancellation notice' mail");
			Assert.assertTrue(false, "'Order cancellation notice' mail received");

		}
	}
	// public static void verifyGlobalOrderCancellationRequestMail(String
	// username) throws Throwable {
	//
	// boolean isOrderCancellationRequestMailPresent = false;
	//
	// int loopCount = 1;
	//
	// boolean isGoogleAdsenseInboxPresent = driver.getCurrentUrl()
	// .contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
	// if (isGoogleAdsenseInboxPresent) {
	// driver.navigate().refresh();
	// }
	// // * go to your temporary mail button
	// LoginGecWebPage.click_goToYourTempMailButton();
	//
	// LoginGecWebPage.enter_EmailIdInTextBox(username);
	// CommonMethods.enterOnlyKeysInText(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
	// Keys.ENTER,
	// "EmailIdtextfield");
	// do {
	// Thread.sleep(2000);
	// isGoogleAdsenseInboxPresent = driver.getCurrentUrl()
	// .contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
	// if (isGoogleAdsenseInboxPresent) {
	// driver.navigate().refresh();
	// LoginGecWebPage.enter_EmailIdInTextBox(username);
	//
	// CommonMethods.enterOnlyKeysInText(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
	// Keys.ENTER,
	// "EmailIdtextfield");
	// }
	// driver.navigate().refresh();
	//
	// boolean isMailPresentInInbox =
	// CommonMethods.waitTillMultipleElementIsVisible(driver,
	// "xpath==" +
	// PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList"),
	// 15);
	// if (isMailPresentInInbox) {
	// List<WebElement> mailSubjectList =
	// CommonMethods.getAllElements(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList")));
	//
	// for (int i = 0; i < mailSubjectList.size(); i++) {
	// String strGlobalMailSubject = LoginGecWebPage.get_MailSubject(i +
	// 1).getText();
	//
	// boolean isGlobalOrderCancellationRequestMailSubjectPresent =
	// strGlobalMailSubject
	// .contains(PropertyLoader.getInstance()
	// .getProperty("TempMail.GlobalOrderCancellationRequetedMailSubject"));
	//
	// if (isGlobalOrderCancellationRequestMailSubjectPresent) {
	//
	// // * verify subject order number
	// isOrderCancellationRequestMailPresent = strGlobalMailSubject
	// .contains(ConstantMain.PlacedOrderNumber);
	//
	// }
	// if (isOrderCancellationRequestMailPresent) {
	// Reporter.log("Received mail subject ---> " + strGlobalMailSubject);
	// break;
	// }
	// }
	//
	// }
	//
	// loopCount++;
	// } while (!isOrderCancellationRequestMailPresent && loopCount < 20);
	// if (loopCount == 20) {
	// System.out.println("Unable to receive 'Order cancellation request'
	// mail");
	// Assert.assertTrue(false, "'Order cancellation request' mail received");
	//
	// }
	// }

	public static void cancelOrderAndVerifyOrderCancellationMail(int iTestCaseRow) throws Throwable {

		String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_PROD_USA);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_UAT_USA);
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_UAT_CANADA);
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_QA_USA);
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_QA_CANADA);
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_PROD_CANADA);
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
		}
		tempEmailWebAddress = tempEmailWebAddress + userName;
		Map<String, String> LoginCredentials = LoginAtCheckOutAction.placeOrderAndCancelAtOrderDetailsPage_N24(iTestCaseRow);
		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);
		Reporter.log("<--- Verify 'order cancellation notice' received on mail or not --->");
		OrderHistorySearchAction.verifyGlobalOrderCancellationMailTemp(LoginCredentials.get("username"));
	}

	public static void navigateThroughDeliveredOrShippedOrderVariousOptions(int iTestCaseRow) throws Throwable {
		int randomOrderIndex = 1;
		int randomItemIndex = 1;
		int itemGridCount = 1;
		String strItemXpath = "";
		String stritemGridXpath = "";
		List<WebElement> itemGridList = null;
		boolean isReturnItemLinkPresent = false;
		boolean isActiveTrackingIdLinkPresent = false;
		try {

			String emailid = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_USA);
			String searchByOrderStatus = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_SearchValue_PROD_USA);
			String actionFlag = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_ActionFlag);
			ArrayList<Boolean> itemDetailsMatch = new ArrayList<Boolean>();
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				emailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				emailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				emailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				emailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				emailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_CANADA);

			}
			String parentWindow = getInstance().getDriver().getWindowHandle();
			LoginGecWebAction.completeSignIn(emailid, password);
			AccountManagementAction.NavigateToAccountAdminPages("MYORDERS");
			Thread.sleep(5000);
			selectOrderStatus(searchByOrderStatus, true);
			String strOrderGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderGridList");
			Thread.sleep(5000);
			List<WebElement> strOrderGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strOrderGridXpath));
			int orderGridCount = strOrderGridList.size();
			if (!(actionFlag.equalsIgnoreCase("ReturnItem")) && !(actionFlag.equalsIgnoreCase("TrackingId"))) {
				randomOrderIndex = CommonMethods.getRandomInt(1, orderGridCount);
				Reporter.log("Select order having index ---> '" + randomOrderIndex + "'");
				strOrderGridXpath = strOrderGridXpath + "[" + randomOrderIndex + "]";
				stritemGridXpath = strOrderGridXpath
						+ PropertyLoader.getInstance().getProperty("OrderHistory.OrderGrid.ItemGrid");

				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 20);
				itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
				itemGridCount = itemGridList.size();

				randomItemIndex = CommonMethods.getRandomInt(1, itemGridCount);

				Reporter.log("Select itemgrid having index ---> '" + randomItemIndex + "'");

				strItemXpath = stritemGridXpath + "[" + randomItemIndex + "]";
			}
			switch (actionFlag) {
			case "ReturnItem":
				for (int i = 1; i <= orderGridCount; i++) {
					stritemGridXpath = strOrderGridXpath + "[" + i + "]"
							+ PropertyLoader.getInstance().getProperty("OrderHistory.OrderGrid.ItemGrid");
					itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
					itemGridCount = itemGridList.size();
					for (int j = 1; j <= itemGridCount; j++) {
						strItemXpath = stritemGridXpath + "[" + j + "]";
						isReturnItemLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ strItemXpath
								+ PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.ReturnItemsLink"), 5);
						if (isReturnItemLinkPresent) {
							Reporter.log("Select order having index ---> '" + i + "'");
							Reporter.log("Select itemgrid having index ---> '" + j + "'");
							break;
						}
					}
					if (isReturnItemLinkPresent) {
						randomOrderIndex = i;
						break;
					}
				}
				Assert.assertTrue(isReturnItemLinkPresent, "'Return item' link present within order list");

				String strOrderHistoryPgOrderNumber = OrderHistorySearchPage.get_OrderNumberElement(randomOrderIndex)
						.getText();
				Reporter.log("Order history --> Order number --> " + strOrderHistoryPgOrderNumber);
				String strOrderHistoryPgProductNm = OrderHistorySearchPage.get_ProductItemName(strItemXpath).getText();
				Reporter.log("Order history --> Product name --> " + strOrderHistoryPgProductNm);
				String strOrderHistoryPgItemQty = OrderHistorySearchPage.get_ItemQty(strItemXpath).getText();
				Reporter.log("Order history --> Product quantity --> " + strOrderHistoryPgItemQty);
				OrderHistorySearchPage.click_ReturnItem(strItemXpath);
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OnlineReturns.ProductGrid"), 20);
				String strOnlineReturnsPgOrderNumber = OnlineReturnsPage.get_OrderNumber().getText();
				Reporter.log("Onilne returns --> Order number --> " + strOrderHistoryPgOrderNumber);
				String strOnlineReturnsPgItemNm = OnlineReturnsPage.get_ProductName().getText();
				Reporter.log("Onilne returns --> Product name --> " + strOnlineReturnsPgItemNm);

				String strOnlineReturnsPgItemQty = OnlineReturnsPage.get_ProductQty().getText();
				Reporter.log("Onilne returns--> Product quantity --> " + strOnlineReturnsPgItemQty);
				itemDetailsMatch.add(strOrderHistoryPgProductNm.contains(strOnlineReturnsPgItemNm));
				itemDetailsMatch.add(strOnlineReturnsPgOrderNumber.equalsIgnoreCase(strOrderHistoryPgOrderNumber));
				itemDetailsMatch.add(strOnlineReturnsPgItemQty.equalsIgnoreCase(strOrderHistoryPgItemQty));

				Assert.assertTrue(!(itemDetailsMatch.contains(false)),
						"Order history --> click on 'return item' user redirected to 'Online return' page and details are match.");
				break;
			case "TrackOrder":
				strOrderHistoryPgProductNm = OrderHistorySearchPage.get_ProductItemName(strItemXpath).getText();
				String strOrderHistoryPgProductKey = strOrderHistoryPgProductNm
						.substring((strOrderHistoryPgProductNm.indexOf("|") + 1)).trim();
				Reporter.log("Order history --> Product key --> " + strOrderHistoryPgProductKey);
				String strOrderTrackingId = OrderHistorySearchPage.get_ItemTrackingId(strItemXpath).getText();
				Reporter.log("Order history --> Tracking Id --> " + strOrderTrackingId);
				OrderHistorySearchPage.click_TrackOrder(strItemXpath);

				String strTrackOrderSectionProductKey = OrderHistorySearchPage.get_TrackOrderProductItemKey().getText();
				Reporter.log("Tracking order section --> Product key --> " + strTrackOrderSectionProductKey);
				String strTrackOrderSectionTrackingId = OrderHistorySearchPage.get_TrackOrderTrackingId().getText();
				Reporter.log("Tracking order section --> Tracking Id --> " + strTrackOrderSectionTrackingId);
				itemDetailsMatch.add(strTrackOrderSectionProductKey.equalsIgnoreCase(strOrderHistoryPgProductKey));
				itemDetailsMatch.add(strTrackOrderSectionTrackingId.equalsIgnoreCase(strOrderTrackingId));
				Assert.assertTrue(!(itemDetailsMatch.contains(false)),
						"Order history --> click on 'Track order' user redirected to 'Track order section' and details are match.");
				break;
			case "ShippmentLevel_TrackOrder":
				strOrderHistoryPgProductNm = OrderHistorySearchPage.get_ProductItemName(strItemXpath).getText();
				strOrderHistoryPgProductKey = strOrderHistoryPgProductNm
						.substring((strOrderHistoryPgProductNm.indexOf("|") + 1)).trim();
				Reporter.log("Order history --> Product key --> " + strOrderHistoryPgProductKey);
				strOrderTrackingId = OrderHistorySearchPage.get_ItemTrackingId(strItemXpath).getText();
				Reporter.log("Order history --> Tracking Id --> " + strOrderTrackingId);
				OrderHistorySearchPage.click_ShipmentLevelTrackOrder(strItemXpath);
				strTrackOrderSectionProductKey = OrderHistorySearchPage.get_TrackOrderProductItemKey().getText();
				Reporter.log("Tracking order section --> Product key --> " + strTrackOrderSectionProductKey);
				strTrackOrderSectionTrackingId = OrderHistorySearchPage.get_TrackOrderTrackingId().getText();
				Reporter.log("Tracking order section --> Tracking Id --> " + strTrackOrderSectionTrackingId);

				itemDetailsMatch.add(strTrackOrderSectionProductKey.equalsIgnoreCase(strOrderHistoryPgProductKey));
				itemDetailsMatch.add(strTrackOrderSectionTrackingId.equalsIgnoreCase(strOrderTrackingId));
				Assert.assertTrue(!(itemDetailsMatch.contains(false)),
						"Order history --> click on 'Shipment level track order' user redirected to 'Track order section' and details are match.");
				break;
			case "Invoice":
				String strInvoiceNumber = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(strItemXpath
								+ PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.InvoiceLink")),
						"href");
				strInvoiceNumber = strInvoiceNumber.substring((strInvoiceNumber.lastIndexOf("invoiceDownload/")),
						strInvoiceNumber.indexOf("?"));
				strInvoiceNumber = String.valueOf(CommonMethods.getNumericValue_NS24(strInvoiceNumber));
				System.out.println("strInvoiceNumber-----> " + strInvoiceNumber);
				OrderHistorySearchPage.click_Invoice(strItemXpath);
				Thread.sleep(3000);
				CommonMethods.verifyDownloadedFileAtLocation(strInvoiceNumber, ".pdf");

				break;
			case "ViewOrder":
				OrderHistorySearchPage.click_ViewOrderLink(randomOrderIndex);
				boolean isOrderDetailsPagePresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey"),
								50);
				Reporter.log("isOrderDetailsPagePresent ----> " + isOrderDetailsPagePresent);
				Assert.assertTrue(isOrderDetailsPagePresent,
						"Order history --> click on 'view order' user redirected to 'order details page'");
				break;

			case "TrackingId":
				for (int i = 1; i <= orderGridCount; i++) {
					stritemGridXpath = strOrderGridXpath + "[" + i + "]"
							+ PropertyLoader.getInstance().getProperty("OrderHistory.OrderGrid.ItemGrid");
					itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));
					itemGridCount = itemGridList.size();
					for (int j = 1; j <= itemGridCount; j++) {
						strItemXpath = stritemGridXpath + "[" + j + "]";
						isActiveTrackingIdLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + strItemXpath + PropertyLoader.getInstance()
										.getProperty("OrderHistory.ItemGrid.ActiveTrackingIdLink"),
								5);
						if (isActiveTrackingIdLinkPresent) {
							Reporter.log("Select order having index ---> '" + i + "'");
							Reporter.log("Select itemgrid having index ---> '" + j + "'");
							break;
						}
					}
					if (isActiveTrackingIdLinkPresent) {
						randomOrderIndex = i;
						break;
					}
				}
				Assert.assertTrue(isActiveTrackingIdLinkPresent, "'ActiveTrackingId' link present within order list");

				OrderHistorySearchPage.click_TrackingId(strItemXpath);
				Thread.sleep(3000);
				Set<String> windowList = getInstance().getDriver().getWindowHandles();
				for (String string : windowList) {
					if (!(string.equalsIgnoreCase(parentWindow)))
						getInstance().getDriver().switchTo().window(string);
				}

				String siteURL = getInstance().getDriver().getCurrentUrl();

				Assert.assertTrue(siteURL.contains("ups"),
						"Order history --> click on 'Tracking id' user redirected to 'Third party courrier tracking' page");
				Reporter.log("Third party currier site URL --> " + siteURL);
				break;

			case "WriteAReview":
				OrderHistorySearchPage.click_WriteAReview(strItemXpath);
				Thread.sleep(1000);
				boolean isWriteReviewSectionPopUp = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("OrderHistory.ItemGrid.WriteReviewLink.WriteReviewSection"),
						30);
				Reporter.log("Is write review section pop up --> " + isWriteReviewSectionPopUp);
				Assert.assertTrue(isWriteReviewSectionPopUp,
						"Order history --> click on 'Write review' user redirected to 'Write review sectio'");
				break;

			}

		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public static void navigateThroughTableHeaderOptions(int iTestCaseRow) throws Throwable {

		ArrayList<String> orderNumberList = new ArrayList<String>();
		ArrayList<String> orderNumberPresentStatusList = new ArrayList<String>();
		ArrayList<String> selectedOrderCheckboxList = new ArrayList<String>();
		int selectCheckboxLoopcount = 1;
		boolean isItemCheckboxEnabled = false;

		int randomNumber = 0;
		int itemCount = 1;
		int loopCount = 1;
		int paginationCount = 1;

		try {
			String strEmailid = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_USA);

			String actionFlag = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantOrderHistorySearch_ValueDate_N24.Col_ActionFlag);
			// ArrayList<Boolean> itemDetailsMatch = new ArrayList<Boolean>();
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailid = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_Password_PROD_CANADA);

			}
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailid, strPassword);
			Reporter.log("Step 2: The sign in action performed successfully");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			AccountManagementPage.click_OrderHistoryLink();
			String stritemGridXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList");

			String strOrderNumberXpath = PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumber");

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 20);

			boolean isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath"),
					5);

			while (isShowMoreItemButtonExist && paginationCount <= 4) {

				OrderHistorySearchPage.click_OrderHistoryShowMoreButton();

				isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath"),
						5);

				paginationCount++;
			}

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + stritemGridXpath, 20);

			List<WebElement> itemGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(stritemGridXpath));

			while (selectCheckboxLoopcount < 3 && loopCount <= 10) {

				randomNumber = CommonMethods.getRandomInt(1, itemGridList.size());
				System.out.println("randomNumber--> " + randomNumber);
				if (selectedOrderCheckboxList.isEmpty()) {
					selectedOrderCheckboxList.add(String.valueOf(randomNumber));
				}

				if (!(selectedOrderCheckboxList.contains(String.valueOf(randomNumber))) || itemCount == 1) {
					isItemCheckboxEnabled = OrderHistorySearchPage.get_ItemCheckbox(randomNumber).isEnabled();

					if (isItemCheckboxEnabled) {

						orderNumberList.add(OrderHistorySearchPage
								.get_OrderNumber(randomNumber, stritemGridXpath, strOrderNumberXpath).getText());
						CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "["
										+ randomNumber + "]"
										+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectItemCheckbox")),
								"Itemcheckbox");
						selectedOrderCheckboxList.add(String.valueOf(randomNumber));
						selectCheckboxLoopcount++;
					}
				}
				loopCount++;
			}
			switch (actionFlag) {
			case "Print":
				OrderHistorySearchPage.click_PrintLink();

				Thread.sleep(2000);

				Set<String> parent = getInstance().getDriver().getWindowHandles();
				Iterator<String> it = parent.iterator();
				String parentid = it.next();
				String childid = it.next();

				System.out.println("Parag_Tracker_18");
				// Thread.sleep(5000);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "PG_1");

				Reporter.log("Switching to Child Window");

				getInstance().getDriver().switchTo().window(childid);
				Thread.sleep(8000);
				String orderConformationPrintPageUrl = getInstance().getDriver().getCurrentUrl();
				orderConformationPrintPageUrl = orderConformationPrintPageUrl.substring(
						orderConformationPrintPageUrl.lastIndexOf("/") + 1, orderConformationPrintPageUrl.indexOf("?"));

				System.out.println("Parag_Tracker_14");
				System.out.println("Order history-> Order Print page URL-> " + orderConformationPrintPageUrl);

				// driver.close();
				Thread.sleep(4000);
				Reporter.log("Switching to Parent Window");
				getInstance().getDriver().switchTo().window(parentid);

				Thread.sleep(5000);

				System.out.println("Parag_Tracker_1_orderNumberList.size()" + orderNumberList.size());

				for (int i = 0; i < orderNumberList.size(); i++) {

					orderNumberPresentStatusList
							.add(String.valueOf(orderConformationPrintPageUrl.contains(orderNumberList.get(i))));
					System.out.println("Parag_Tracker_1_" + i);
					Thread.sleep(1000);
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "PG_1_" + i);
				}
				boolean isOrderNumberNotPresentAtPrintPreviewPage = orderNumberPresentStatusList
						.contains(PropertyLoader.getInstance().getProperty("OrderHistory.OrderNumberCondition"));
				Assert.assertTrue(!isOrderNumberNotPresentAtPrintPreviewPage,
						"Order number-> " + orderConformationPrintPageUrl + " present at 'printpreview page'");
				Reporter.log("Order number-> " + orderConformationPrintPageUrl + " present at 'Print preview page'");
				break;

			case "Download":
				OrderHistorySearchPage.click_DownloadLink();

				Thread.sleep(2000);
				CommonMethods.verifyDownloadedFileAtLocation_New(orderNumberList, "pdf", 120, 5);
				break;
			}

		} catch (Exception e) {
			System.out.println("Failure cuase --> " + e.getMessage());
		}
	}
}

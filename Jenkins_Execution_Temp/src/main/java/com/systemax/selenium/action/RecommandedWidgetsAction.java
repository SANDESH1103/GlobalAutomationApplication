package com.systemax.selenium.action;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantRecommendationWidgets;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.RecommandedWidgetsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class RecommandedWidgetsAction  extends BaseClass{

	/** The methodeName. */
	// private static String methodeName = "";

	@SuppressWarnings("unchecked")
	public static void verifyRecomWidgetsPlaceOrder(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		try {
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
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

			Thread.sleep(1000);
			ArrayList<String> primeCategoryNameList = new ArrayList<String>();
			ArrayList<String> primeCategoryNameListBforeSort = new ArrayList<String>();

			HomePage.hover_MegaMenuDeals();

			HomePage.click_Clearance();
			Reporter.log("'Clearance CLP' subdtestcases start----------->");
			List<WebElement> primeCategoryList = CommonMethods.getAllElements(getInstance().getDriver(), By
					.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.PrimecategoryListXpath")));

			Reporter.log("<====Prime categories' on 'clearance clp page'====> " + primeCategoryList.size());
			for (int i = 0; i < primeCategoryList.size(); i++) {
				primeCategoryNameList.add(primeCategoryList.get(i).getText());
			}
			primeCategoryNameListBforeSort = (ArrayList<String>) primeCategoryNameList.clone();
			Collections.sort(primeCategoryNameList);
			boolean isPrimeCategoreyInAsendingOrder = primeCategoryNameListBforeSort.equals(primeCategoryNameList);
			subTCList.add("Shop by categorey->'Prime categorey in asending order Status=> "
					+ isPrimeCategoreyInAsendingOrder);
			objSA.assertTrue(isPrimeCategoreyInAsendingOrder, "Shop by categorey->'Prime categorey in asending order");
			Reporter.log("'Clearance CLP' subdtestcases end----------->");

			String resultsTextBeforeFilterAdd = getInstance().getDriver()
					.findElement(
							By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.ResultsText")))
					.getText();
			int resultsNumberBeforeFilterAdd = CommonMethods.getNumericValue(resultsTextBeforeFilterAdd);
			RecommandedWidgetsPage.click_RecommandedWidgetBuildingSuppliesTile();
			RecommandedWidgetsPage.click_CacelIconOnPillButton();
			Thread.sleep(8000);

			boolean isAppliedFiltersSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("InventoryClearancePage.AppliedFilterSection"),
					10);
			subTCList.add("'Cancel Icon' In pill button Works=> " + !isAppliedFiltersSectionPresent);
			objSA.assertTrue(!isAppliedFiltersSectionPresent, "'Cancel Icon' In pill button Works");
			RecommandedWidgetsPage.click_RecommandedWidgetBuildingSuppliesTile();
			RecommandedWidgetsPage.click_ClearAll();
			Thread.sleep(5000);
			String resultsTextAfterFilterRemove = getInstance().getDriver()
					.findElement(
							By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.ResultsText")))
					.getText();
			int resultsNumberAfterFilterRemove = CommonMethods.getNumericValue(resultsTextAfterFilterRemove);
			boolean isResultNumberSameAfterClearAllFilters = (String.valueOf(resultsNumberBeforeFilterAdd)
					.equals(String.valueOf(resultsNumberAfterFilterRemove)));
			subTCList.add("'Clear all' Link work Status=> " + isResultNumberSameAfterClearAllFilters);
			objSA.assertEquals(resultsNumberBeforeFilterAdd, resultsNumberAfterFilterRemove,
					"resultsNumberBeforeFilterAdd=> " + resultsNumberBeforeFilterAdd + " expected to equal with"
							+ "resultsNumberAfterFilterRemove=> " + resultsNumberAfterFilterRemove);
			RecommandedWidgetsPage.click_RecommandedWidgetBuildingSuppliesTile();

			RecommandedWidgetsPage.click_RecommandedWidgetFirstSearchedAddToCartButton();
			Thread.sleep(500);
			SearchResultPage.click_ViewCartCheckOutButton();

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

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(1000);
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}
			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	@SuppressWarnings("unchecked")
	public static void verifyRecomWidgetsPlaceOrder_N24(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		try {
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_TestCaseName);
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_Password_PROD_USA);

			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_UAT_USA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_UAT_CANADA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_QA_USA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_QA_CANADA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_PROD_CANADA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantRecommendationWidgets.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantRecommendationWidgets.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_flagSetDefaultPaymentMethod));

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			ViewCartAction.deleteAllItemsInShoppingCart();

			Thread.sleep(1000);
			ArrayList<String> primeCategoryNameList = new ArrayList<String>();
			ArrayList<String> primeCategoryNameListBforeSort = new ArrayList<String>();

			HomePage.hover_MegaMenuDeals();

			HomePage.click_Clearance();
			Reporter.log("'Clearance CLP' subdtestcases start----------->");
			List<WebElement> primeCategoryList = CommonMethods.getAllElements(getInstance().getDriver(), By
					.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.PrimecategoryListXpath")));

			Reporter.log("<====Prime categories' on 'clearance clp page'====> " + primeCategoryList.size());
			for (int i = 0; i < primeCategoryList.size(); i++) {
				primeCategoryNameList.add(primeCategoryList.get(i).getText());
			}
			primeCategoryNameListBforeSort = (ArrayList<String>) primeCategoryNameList.clone();
			Collections.sort(primeCategoryNameList);
			boolean isPrimeCategoreyInAsendingOrder = primeCategoryNameListBforeSort.equals(primeCategoryNameList);
			subTCList.add("Shop by categorey->'Prime categorey in asending order Status=> "
					+ isPrimeCategoreyInAsendingOrder);
			objSA.assertTrue(isPrimeCategoreyInAsendingOrder, "Shop by categorey->'Prime categorey in asending order");
			Reporter.log("'Clearance CLP' subdtestcases end----------->");

			String resultsTextBeforeFilterAdd = getInstance().getDriver()
					.findElement(
							By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.ResultsText")))
					.getText();
			int resultsNumberBeforeFilterAdd = CommonMethods.getNumericValue(resultsTextBeforeFilterAdd);
			RecommandedWidgetsPage.click_RecommandedWidgetBuildingSuppliesTile();
			RecommandedWidgetsPage.click_CacelIconOnPillButton();
			Thread.sleep(8000);

			boolean isAppliedFiltersSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("InventoryClearancePage.AppliedFilterSection"),
					10);
			subTCList.add("'Cancel Icon' In pill button Works=> " + !isAppliedFiltersSectionPresent);
			objSA.assertTrue(!isAppliedFiltersSectionPresent, "'Cancel Icon' In pill button Works");
			RecommandedWidgetsPage.click_RecommandedWidgetBuildingSuppliesTile();
			RecommandedWidgetsPage.click_ClearAll();
			Thread.sleep(5000);
			String resultsTextAfterFilterRemove = getInstance().getDriver()
					.findElement(
							By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.ResultsText")))
					.getText();
			int resultsNumberAfterFilterRemove = CommonMethods.getNumericValue(resultsTextAfterFilterRemove);
			boolean isResultNumberSameAfterClearAllFilters = (String.valueOf(resultsNumberBeforeFilterAdd)
					.equals(String.valueOf(resultsNumberAfterFilterRemove)));
			subTCList.add("'Clear all' Link work Status=> " + isResultNumberSameAfterClearAllFilters);
			objSA.assertEquals(resultsNumberBeforeFilterAdd, resultsNumberAfterFilterRemove,
					"resultsNumberBeforeFilterAdd=> " + resultsNumberBeforeFilterAdd + " expected to equal with"
							+ "resultsNumberAfterFilterRemove=> " + resultsNumberAfterFilterRemove);
			RecommandedWidgetsPage.click_RecommandedWidgetBuildingSuppliesTile();

			RecommandedWidgetsPage.click_RecommandedWidgetFirstSearchedAddToCartButton();
			Thread.sleep(500);
			SearchResultPage.click_ViewCartCheckOutButton();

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

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(1000);
			Reporter.log("Verifying Address as " + addressType);
		    CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}
			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyCategoryNavigationAtRecomWidget(int iTestCaseRow) throws Throwable {
		try {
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
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

			Thread.sleep(1000);

			HomePage.hover_MegaMenuDeals();

			HomePage.click_Clearance();

			verifyCategoryNavigation();

			RecommandedWidgetsPage.click_RecommandedWidgetFirstSearchedAddToCartButton();

			SearchResultPage.click_ViewCartCheckOutButton();

			ViewCartPage.click_ViewShoppingCartCheckOutButton();

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(1000);
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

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
	}

	public static void verifyCategoryNavigationAtRecomWidget_N24(int iTestCaseRow) throws Throwable {
		try {
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_TestCaseName);
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_Password_PROD_USA);

			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_UAT_USA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_UAT_CANADA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_QA_USA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_QA_CANADA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantRecommendationWidgets.Col_Password_PROD_CANADA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantRecommendationWidgets.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantRecommendationWidgets.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantRecommendationWidgets.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantRecommendationWidgets.Col_flagSetDefaultPaymentMethod));
			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			ViewCartAction.deleteAllItemsInShoppingCart();

			Thread.sleep(1000);

			HomePage.hover_MegaMenuDeals();

			HomePage.click_Clearance();

			verifyCategoryNavigation();

			RecommandedWidgetsPage.click_RecommandedWidgetFirstSearchedAddToCartButton();

			SearchResultPage.click_ViewCartCheckOutButton();

			ViewCartPage.click_ViewShoppingCartCheckOutButton();

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(1000);
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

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
	}

	public static void verifyCategoryNavigation() throws Exception {
		ArrayList<String> subTCList = new ArrayList<String>();
		ArrayList<Integer> primeCategoryLinkItemCountList = new ArrayList<Integer>();

		SoftAssert objSA = new SoftAssert();
		int productCountInCategory = 0;
		int randomIndex = 0;
		int productMaxCount = Integer.valueOf(
				PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.PrimeCategoryProductMaxCount"));
		int productMinCount = Integer.valueOf(
				PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.PrimeCategoryProductMinCount"));
		String categoryName = "";

		String itemCount = "";
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browse.ViewAllLink")));

		Reporter.log("'Clearance CLP' Subtest cases-------> Start");
		boolean isPrimeCategoryGridPresentAtLeftNavigation = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("InventoryClearancePage.Browse.PrimeCategoryLeftNavigationGrid")));
		subTCList.add("'Inventory clerance page->LeftNavigation 'prime category grid' present Status=> "
				+ isPrimeCategoryGridPresentAtLeftNavigation);
		objSA.assertTrue(isPrimeCategoryGridPresentAtLeftNavigation,
				"'Inventory clerance page->LeftNavigation 'prime category grid' present");
		List<WebElement> primeCategoryList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList")));
		Reporter.log("By default=> 'Prime categories' present At left navigation " + primeCategoryList.size());
		RecommandedWidgetsPage.click_ViewAllLink();
		primeCategoryList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList")));
		Reporter.log("Click View All=>'Prime categories' present At left navigation " + primeCategoryList.size());
		RecommandedWidgetsPage.click_ViewLessLink();
		RecommandedWidgetsPage.click_UpArrowSign();
		String primeCategoryVisible = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browsegrid")),
				"aria-expanded");

		subTCList.add("'Up arrow' work Status=> " + !(Boolean.valueOf(primeCategoryVisible)));
		objSA.assertTrue(!(Boolean.valueOf(primeCategoryVisible)), "'Click up arrow sign'->'Up arrow' works");
		RecommandedWidgetsPage.click_downArrowSign();

		primeCategoryVisible = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browsegrid")),
				"aria-expanded");
		subTCList.add("'Down arrow' work Status=> " + Boolean.valueOf(primeCategoryVisible));
		objSA.assertTrue(Boolean.valueOf(primeCategoryVisible), "'Click down arrow sign'->'down arrow' work");
		Reporter.log("'Clearance CLP' Subtest cases-------> End");

		RecommandedWidgetsPage.click_ViewAllLink();

		List<WebElement> primeCatLinkItemCountList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList")));
		for (int i = 1; i <= primeCatLinkItemCountList.size(); i++) {
			// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getINstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty(
			// "InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList")
			// + "[" + i + "]"));
			// itemCount = CommonMethods.getElement(driver,
			// By.xpath(PropertyLoader.getInstance()
			// .getProperty("InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList")
			// + "[" + i
			// + "]"
			// + PropertyLoader.getInstance()
			// .getProperty("InventoryClearancePage.Browse.PrimeCategoryFilterProductCount")),
			// "").getText();

			itemCount = RecommandedWidgetsPage.get_PrimeCategoryFilterCount(i).getText();

			primeCategoryLinkItemCountList.add(productCountInCategory = CommonMethods.getNumericValue(itemCount));

			if (productCountInCategory < productMaxCount && productCountInCategory > productMinCount) {
				categoryName = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList") + "[" + i + "]"),
						"resultsText").getText();
				// CommonMethods.clickElement(driver,
				// By.xpath(PropertyLoader.getInstance().getProperty(
				// "InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList")
				// + "[" + i + "]"),
				// categoryName.replaceAll("[(,),0-9]", ""));
				RecommandedWidgetsPage.click_LeftNavigationCategoryLink(categoryName.replaceAll("[(,),0-9]", ""), i);
				randomIndex = i;
				break;
			}

		}

		Collections.sort(primeCategoryLinkItemCountList);

		if (primeCategoryLinkItemCountList.get(0) > productMaxCount
				&& primeCategoryLinkItemCountList.get(primeCategoryLinkItemCountList.size() - 1) > productMaxCount) {
			Assert.assertTrue(false, "Prime categories contains product count less than 50");
		}

		System.out.println("Number of product in filter link-> " + " " + productCountInCategory);

		boolean isAppliedFiltersSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("InventoryClearancePage.AppliedFilterSection"),
				20);
		if (isAppliedFiltersSectionPresent) {
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("InventoryClearancePage.ProdctGridCount"), 10);

			String resultsText = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.ResultsText")),
					"resultsText").getText();
			int resultsNumber = CommonMethods.getNumericValue(resultsText);

			List<WebElement> productsOnPLP = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.ProdctGridCount")));

			int productCountOnPLP = productsOnPLP.size();
			System.out.println("Number of product on Clearaance PLP" + " " + productCountOnPLP);

			System.out.println("Compare->Product results number-> " + " " + resultsNumber + " With "
					+ "ProductCountInCategory-> " + productCountInCategory);

			Reporter.log("Compare-> 'Product results number'-> " + " " + resultsNumber + " With "
					+ "'ProductCountInCategory'-> " + productCountInCategory);

			subTCList.add("'Compare=> 'ProductCountInCategory'-> " + productCountInCategory + "& 'ResultsCount'-> "
					+ resultsNumber + " Status=> "
					+ (String.valueOf(productCountInCategory).equals(String.valueOf(resultsNumber))));

			objSA.assertEquals(productCountInCategory, resultsNumber, "ResultsNumber=> " + resultsNumber
					+ " Expected to equal with" + "ProductCountInCategory=> " + productCountInCategory);

			System.out.println("Compare=> ProductCountOnClearancePLP" + " " + productCountOnPLP + " With "
					+ "ProductCountInCategory " + productCountInCategory);

			Reporter.log("Compare=> 'ProductCountOnClearancePLP'->" + " " + productCountOnPLP + " With "
					+ "'ProductCountInCategory'-> " + productCountInCategory);

			subTCList.add("'Compare=> 'ProductCountOnClearancePLP'-> " + productCountOnPLP
					+ " & 'ProductCountInCategory'-> " + productCountInCategory + " Status=> "
					+ (String.valueOf(productCountOnPLP).equals(String.valueOf(productCountInCategory))));

			objSA.assertEquals(productCountInCategory, productCountOnPLP,
					"productCountOnClearancePLP=> " + productCountOnPLP + " Expected to equal with"
							+ "ProductCountInCategory=> " + productCountInCategory);
		}
		RecommandedWidgetsPage.click_ClearAll();

		RecommandedWidgetsPage.click_ViewAllLink();
		int primeCategoryListAfterViewAll = primeCategoryList.size();
		Reporter.log("'Clearance PLP' Subtest cases-------> Start");
		RecommandedWidgetsPage.click_ViewLessLink();
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList"), 20);
		primeCategoryList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList")));

		int primeCategoryListAfterViewLess = primeCategoryList.size();
		boolean isPrimeCategoryCountSame = primeCategoryListAfterViewAll == primeCategoryListAfterViewLess;
		subTCList.add("'View Less link' works Status=> " + !isPrimeCategoryCountSame);
		objSA.assertTrue(!isPrimeCategoryCountSame, "'View Less link' works");
		RecommandedWidgetsPage.click_UpArrowSign();
		primeCategoryVisible = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browsegrid")),
				"aria-expanded");

		subTCList.add("'Up arrow' work Status=> " + !(Boolean.valueOf(primeCategoryVisible)));
		objSA.assertTrue(!(Boolean.valueOf(primeCategoryVisible)), "'Click up arrow sign'->'Up arrow' works");
		RecommandedWidgetsPage.click_downArrowSign();

		primeCategoryVisible = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("InventoryClearancePage.Browsegrid")),
				"aria-expanded");
		subTCList.add("'Down arrow' work Status=> " + Boolean.valueOf(primeCategoryVisible));
		objSA.assertTrue(Boolean.valueOf(primeCategoryVisible), "'Click down arrow sign'->'down arrow' work");
		Reporter.log("'Clearance PLP' Subtest cases-------> End");

		RecommandedWidgetsPage.click_ViewAllLink();

		Thread.sleep(1000);
		RecommandedWidgetsPage.click_LeftNavigationCategoryLink(categoryName.replaceAll("[(,),0-9]", ""), randomIndex);
		// CommonMethods.clickElementWithJavaScript(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty(
		// "InventoryClearancePage.Browse.PrimeCategoryLeftNavigationList") +
		// "[" + randomIndex + "]"),
		// categoryName.replaceAll("[(,),0-9]", ""));

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

}
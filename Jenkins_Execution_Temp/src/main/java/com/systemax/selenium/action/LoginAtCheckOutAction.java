package com.systemax.selenium.action;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantOrderHistorySearch_ValueDate_N24;
import com.systemax.selenium.constants.ConstantQuoteCreation;
import com.systemax.selenium.constants.ConstantQuoteCreation_N24;
import com.systemax.selenium.page.AccountManagementPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.CreateNewUserAccountPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginAtCheckoutPage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.OrderConformationPage;
import com.systemax.selenium.page.OrderHistorySearchPage;
import com.systemax.selenium.page.PcsPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.TempEmailPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class LoginAtCheckOutAction extends BaseClass{

	public  static void  autoReorder(int iTestCaseRow) throws Throwable {
		String itemKeyAtSearchResultPage = null;
		ArrayList<String> subTCList = new ArrayList<String>();
		int loopCount = 1;
		SoftAssert objSA = new SoftAssert();
		ArrayList<String> orderNumberList = new ArrayList<String>();
		// boolean isFrequencyChange = false;
		boolean isAutoReordeSavingsAppliedAtOrderSummery = false;
		boolean isFreeshippingAutoReorderProductPresent = false;
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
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

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String ItemKeyList = PropertyLoader.getInstance().getProperty("AutoreorderList");
		boolean isAutoReorderItemPresent = false;

		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");
			SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);
			ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

			Map<String, List<String>> map = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase,
					subTCList, objSA);
			List<String> FrequencyList = map.get("frequencyName");

			List<String> itemKeyList = map.get("itemKeyList");
			String frequncySelectedAtMiniCart = FrequencyList.get(0);
			itemKeyAtSearchResultPage = itemKeyList.get(0);

			String autoReorderGrid = PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorderGrid");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + autoReorderGrid, 30);
			boolean isAutoReorderGridPresentAtCart = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(autoReorderGrid));
			subTCList.add("'Shopping Cart=> 'Auto Reorder Grid' Should Be Present Status=> "
					+ isAutoReorderGridPresentAtCart);

			objSA.assertTrue(isAutoReorderGridPresentAtCart, "'Shopping Cart=> 'Auto Reorder Grid' Should Be Present");

			List<WebElement> shoppingCartGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(autoReorderGrid));

			for (WebElement webElement : shoppingCartGridList) {
				String frequencyDisabled = webElement
						.findElement(By.xpath(
								PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.frequencyListBox")))
						.getAttribute("aria-disabled");

				if (Boolean.valueOf(frequencyDisabled)) {
					boolean isWithoutSubscribeProductCheckboxUnChecked = webElement.findElement(By.xpath(
							PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.UnCheckedCheckBox")))
							.isSelected();
					subTCList.add(
							"'Shopping Cart 'Auto Reorder Product' and 'Ordinary Product' should be present Status=> "
									+ !isWithoutSubscribeProductCheckboxUnChecked);

					objSA.assertTrue(!isWithoutSubscribeProductCheckboxUnChecked,
							"'Shopping Cart 'Auto Reorder Product' and 'Ordinary Product' should be present");
					break;
				}
			}

			boolean isInfoIconPresentAtAutoReorderGrid = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.InfoIcon")));
			subTCList.add("'Shopping Cart=> 'Auto Reorder (i)Icon' Should Be Present=> "
					+ isInfoIconPresentAtAutoReorderGrid);

			objSA.assertTrue(isInfoIconPresentAtAutoReorderGrid,
					"'Shopping Cart=> 'Auto Reorder (i)Icon' Should Be Present");
			Thread.sleep(2000);
			String frequencyAtShoppingCart = ViewCartPage.get_AutoreOrderFrequency().getText();

			boolean isFrequencySame = frequncySelectedAtMiniCart.equalsIgnoreCase(frequencyAtShoppingCart);
			objSA.assertTrue(isFrequencySame, "Frequency At 'Mini cart' & 'shopping cart' same");

			ViewCartPage.click_FrequencyField();

			List<WebElement> autoReorderFrequencyList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.FrequencyList")));
			int randomFrequnencyIndex = CommonMethods.getRandomInt(1, (autoReorderFrequencyList.size() - 1));
			String randomFrequencyName = autoReorderFrequencyList.get(randomFrequnencyIndex).getText();

			while (randomFrequencyName.equalsIgnoreCase(frequencyAtShoppingCart)) {
				randomFrequnencyIndex = CommonMethods.getRandomInt(1, (autoReorderFrequencyList.size() - 1));
				randomFrequencyName = autoReorderFrequencyList.get(randomFrequnencyIndex).getText();
			}
			for (int l = 0; l < autoReorderFrequencyList.size(); l++) {

				if (autoReorderFrequencyList.get(l).getText().equals(randomFrequencyName)) {

					autoReorderFrequencyList.get(l).click();
					Reporter.log("'Shopping Cart' => Frequency Change To=> " + randomFrequencyName);
					frequencyAtShoppingCart = ViewCartPage.get_AutoreOrderFrequency().getText();

					boolean isFrequencySameAfterChange = randomFrequencyName.equalsIgnoreCase(frequencyAtShoppingCart);
					subTCList.add("'Shopping Cart' => Frequency Change Status=> " + isFrequencySameAfterChange);
					objSA.assertTrue(isFrequencySameAfterChange, "'Shopping Cart' => Frequency Change Status=> ");

					break;
				}

			}
			String strAutororderGridDiscountMsg = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.DiscountText")), "")
					.getText();
			// ** for free shipping auto reorder item auto reorder savings are
			// not applied at summery _Sandesh 23feb2024
			isFreeshippingAutoReorderProductPresent = strAutororderGridDiscountMsg.contains(
					PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.DiscountText.FreeShippingText"));

			ViewCartPage.click_ViewShoppingCartCheckOutButton();

		}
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

		if (!isFreeshippingAutoReorderProductPresent) {
			Reporter.log("<---Verify autoreorder discount at 'Order summery' applied or not--->");
			Thread.sleep(7000);
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ItemDetailsList"),
					10);
			List<WebElement> OrderSummeryItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ItemDetailsList")));

			for (int i = 1; i <= OrderSummeryItemDetailsList.size(); i++) {

				String strItemDetails = CompleteOrderPage.get_OrderSummeryItemDetails(i).getText().toLowerCase();
				System.out.println("Autoreorder text--> " + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.YourOrderSummery.AutoReorderText").toLowerCase());
				isAutoReordeSavingsAppliedAtOrderSummery = strItemDetails.contains(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.YourOrderSummery.AutoReorderText").toLowerCase());

			}

			if (!isAutoReordeSavingsAppliedAtOrderSummery) {
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "OrderSummeryautoreordersavingsapplied ");
			}
			objSA.assertTrue(isAutoReordeSavingsAppliedAtOrderSummery,
					"'Order details page'-> 'Order summery' auto reorder savings present");
		}
		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

		Reporter.log("Verifying Payment Methods for " + paymentType);

		CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.verifyStandardShippingOptionsPresent();

		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		// homePage.click_GlobalLogo();
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();

		// As per new functionality changes the first placed order (parent order
		// ) number should not be displayed on
		// order history page. 25 april 2023

		// AccountManagementPage.click_OrderHistoryLink();
		//
		// Reporter.log("Verifying Order Number=> " +
		// ConstantMain.PlacedOrderNumber + " at OrderHistory Page");
		// System.out.println("Verifying Order Number=> " +
		// ConstantMain.PlacedOrderNumber + " at OrderHistory Page");
		//
		// Thread.sleep(2000);
		//
		// String strItemKeyAtOrderHistoryPage = AccountManagementAction
		// .verifyOrderNoAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);
		// AccountManagementPage.click_AutoReorderLink();

		// For autoreorder item on order conformation page click on view order
		// details cta user redirected to autoreorder subscription page
		// 02/05/2023

		OrderConformationPage.click_ViewOrderDetails();

		AccountManagementPage.click_AutoReorderSubcriptionsLink();

		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.AutoReorder.Subcriptions.SubcriptionsTile"),
						60);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.AutoReorder.Subcriptions.SubcriptionsTile")));

		List<WebElement> subcriptionsTileList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.AutoReorder.Subcriptions.SubcriptionsTile")));
		System.out.println("subcriptionsTileList => " + subcriptionsTileList.size());
		int totalSubscriptionTilesCount = subcriptionsTileList.size();

		System.out.println("totalSubscriptionTilesCount => " + totalSubscriptionTilesCount);

		for (int i = 1; i <= totalSubscriptionTilesCount; i++) {
			String strSubcriptionsTileXpath = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageOrders.AutoReorder.Subcriptions.SubcriptionsTile") + "[" + i + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strSubcriptionsTileXpath));

			String strAutoReorderPageSubcriptionsItemKey = AccountManagementPage
					.get_SubscribeProductItemKey(strSubcriptionsTileXpath).getText();

			String strAutoReorderSubcriptionsItemKey = strAutoReorderPageSubcriptionsItemKey
					.substring(strAutoReorderPageSubcriptionsItemKey.indexOf(':') + 1).trim();

			if (itemKeyAtSearchResultPage.contains(strAutoReorderSubcriptionsItemKey)) {

				System.out.println(
						"Post Validation=> 'Product ItemKey'=> 'Order History Page' & 'Auto Reorder Subcription Page' Match=> "
								+ strAutoReorderPageSubcriptionsItemKey);
				Reporter.log(
						"Post Validation=> 'Product ItemKey'=> 'Order History Page' &'Auto Reorder Subcription Page' Match=> "
								+ strAutoReorderPageSubcriptionsItemKey);
				isAutoReorderItemPresent = true;
				break;
			}

		}
		objSA.assertTrue(isAutoReorderItemPresent,
				"'Autoreorder Subscribe Item' Should Be Present At AutoReorder Subcription Section");

		orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

		ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public  static void  autoReorder_N24(int iTestCaseRow) throws Throwable {
		String itemKeyAtSearchResultPage = null;
		ArrayList<String> subTCList = new ArrayList<String>();
		int loopCount = 1;
		SoftAssert objSA = new SoftAssert();
		ArrayList<String> orderNumberList = new ArrayList<String>();
		// boolean isFrequencyChange = false;
		boolean isAutoReordeSavingsAppliedAtOrderSummery = false;
		boolean isFreeshippingAutoReorderProductPresent = false;
		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
		@SuppressWarnings("unused")
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
		String strCarrierName = "";
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

		}

		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
		String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardName);
		String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
		String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
		String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
		String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
		boolean isSameAsShipping = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
		boolean flagSetCCForFutureUse = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
		boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String ItemKeyList = PropertyLoader.getInstance().getProperty("AutoreorderList");
		boolean isAutoReorderItemPresent = false;

		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");
			SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);
			ViewCartPage.click_ViewShoppingCartCheckOutButton();
			Reporter.log("Login to Site...");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		} else {

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();

			LoginGecWebAction.click_Popup_Login_button();

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			ViewCartAction.deleteAllItemsInShoppingCart();

			Map<String, List<String>> map = SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1, strTestCase,
					subTCList, objSA);
			List<String> FrequencyList = map.get("frequencyName");

			List<String> itemKeyList = map.get("itemKeyList");
			String frequncySelectedAtMiniCart = FrequencyList.get(0);
			itemKeyAtSearchResultPage = itemKeyList.get(0);

			String autoReorderGrid = PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorderGrid");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + autoReorderGrid, 30);
			boolean isAutoReorderGridPresentAtCart = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(autoReorderGrid));
			subTCList.add("'Shopping Cart=> 'Auto Reorder Grid' Should Be Present Status=> "
					+ isAutoReorderGridPresentAtCart);

			objSA.assertTrue(isAutoReorderGridPresentAtCart, "'Shopping Cart=> 'Auto Reorder Grid' Should Be Present");

			List<WebElement> shoppingCartGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(autoReorderGrid));

			for (WebElement webElement : shoppingCartGridList) {
				String frequencyDisabled = webElement
						.findElement(By.xpath(
								PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.frequencyListBox")))
						.getAttribute("aria-disabled");

				if (Boolean.valueOf(frequencyDisabled)) {
					boolean isWithoutSubscribeProductCheckboxUnChecked = webElement.findElement(By.xpath(
							PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.UnCheckedCheckBox")))
							.isSelected();
					subTCList.add(
							"'Shopping Cart 'Auto Reorder Product' and 'Ordinary Product' should be present Status=> "
									+ !isWithoutSubscribeProductCheckboxUnChecked);

					objSA.assertTrue(!isWithoutSubscribeProductCheckboxUnChecked,
							"'Shopping Cart 'Auto Reorder Product' and 'Ordinary Product' should be present");
					break;
				}
			}

			boolean isInfoIconPresentAtAutoReorderGrid = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.InfoIcon")));
			subTCList.add("'Shopping Cart=> 'Auto Reorder (i)Icon' Should Be Present=> "
					+ isInfoIconPresentAtAutoReorderGrid);

			objSA.assertTrue(isInfoIconPresentAtAutoReorderGrid,
					"'Shopping Cart=> 'Auto Reorder (i)Icon' Should Be Present");
			Thread.sleep(2000);
			String frequencyAtShoppingCart = ViewCartPage.get_AutoreOrderFrequency().getText();

			boolean isFrequencySame = frequncySelectedAtMiniCart.equalsIgnoreCase(frequencyAtShoppingCart);
			objSA.assertTrue(isFrequencySame, "Frequency At 'Mini cart' & 'shopping cart' same");

			ViewCartPage.click_FrequencyField();

			List<WebElement> autoReorderFrequencyList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.FrequencyList")));
			int randomFrequnencyIndex = CommonMethods.getRandomInt(1, (autoReorderFrequencyList.size() - 1));
			String randomFrequencyName = autoReorderFrequencyList.get(randomFrequnencyIndex).getText();

			while (randomFrequencyName.equalsIgnoreCase(frequencyAtShoppingCart)) {
				randomFrequnencyIndex = CommonMethods.getRandomInt(1, (autoReorderFrequencyList.size() - 1));
				randomFrequencyName = autoReorderFrequencyList.get(randomFrequnencyIndex).getText();
			}
			for (int l = 0; l < autoReorderFrequencyList.size(); l++) {

				if (autoReorderFrequencyList.get(l).getText().equals(randomFrequencyName)) {

					autoReorderFrequencyList.get(l).click();
					Reporter.log("'Shopping Cart' => Frequency Change To=> " + randomFrequencyName);
					frequencyAtShoppingCart = ViewCartPage.get_AutoreOrderFrequency().getText();

					boolean isFrequencySameAfterChange = randomFrequencyName.equalsIgnoreCase(frequencyAtShoppingCart);
					subTCList.add("'Shopping Cart' => Frequency Change Status=> " + isFrequencySameAfterChange);
					objSA.assertTrue(isFrequencySameAfterChange, "'Shopping Cart' => Frequency Change Status=> ");

					break;
				}

			}
			String strAutororderGridDiscountMsg = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.DiscountText")), "")
					.getText();
			// ** for free shipping auto reorder item auto reorder savings are
			// not applied at summery _Sandesh 23feb2024
			isFreeshippingAutoReorderProductPresent = strAutororderGridDiscountMsg.contains(
					PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorder.DiscountText.FreeShippingText"));

			ViewCartPage.click_ViewShoppingCartCheckOutButton();

		}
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

		if (!isFreeshippingAutoReorderProductPresent) {
			Reporter.log("<---Verify autoreorder discount at 'Order summery' applied or not--->");
			Thread.sleep(7000);
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ItemDetailsList"),
					10);
			List<WebElement> OrderSummeryItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.ItemDetailsList")));

			for (int i = 1; i <= OrderSummeryItemDetailsList.size(); i++) {

				String strItemDetails = CompleteOrderPage.get_OrderSummeryItemDetails(i).getText().toLowerCase();
				System.out.println("Autoreorder text--> " + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.YourOrderSummery.AutoReorderText").toLowerCase());
				isAutoReordeSavingsAppliedAtOrderSummery = strItemDetails.contains(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.YourOrderSummery.AutoReorderText").toLowerCase());

			}

			if (!isAutoReordeSavingsAppliedAtOrderSummery) {
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "OrderSummeryautoreordersavingsapplied ");
			}
			objSA.assertTrue(isAutoReordeSavingsAppliedAtOrderSummery,
					"'Order details page'-> 'Order summery' auto reorder savings present");
		}
		Reporter.log("Verifying Address as " + addressType);

		CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
				strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
				strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "",
				"");

		Reporter.log("Verifying Payment Methods for " + paymentType);

		CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
				strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
				flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.verifyStandardShippingOptionsPresent();

		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		// homePage.click_GlobalLogo();
		// LoginGecWebAction.click_Login_MyAccount_CommonLink();

		// As per new functionality changes the first placed order (parent order
		// ) number should not be displayed on
		// order history page. 25 april 2023

		// AccountManagementPage.click_OrderHistoryLink();
		//
		// Reporter.log("Verifying Order Number=> " +
		// ConstantMain.PlacedOrderNumber + " at OrderHistory Page");
		// System.out.println("Verifying Order Number=> " +
		// ConstantMain.PlacedOrderNumber + " at OrderHistory Page");
		//
		// Thread.sleep(2000);
		//
		// String strItemKeyAtOrderHistoryPage = AccountManagementAction
		// .verifyOrderNoAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);
		// AccountManagementPage.click_AutoReorderLink();

		// For autoreorder item on order conformation page click on view order
		// details cta user redirected to autoreorder subscription page
		// 02/05/2023

		OrderConformationPage.click_ViewOrderDetails();

		AccountManagementPage.click_AutoReorderSubcriptionsLink();

		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.AutoReorder.Subcriptions.SubcriptionsTile"),
						60);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.AutoReorder.Subcriptions.SubcriptionsTile")));

		List<WebElement> subcriptionsTileList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.AutoReorder.Subcriptions.SubcriptionsTile")));
		System.out.println("subcriptionsTileList => " + subcriptionsTileList.size());
		int totalSubscriptionTilesCount = subcriptionsTileList.size();

		System.out.println("totalSubscriptionTilesCount => " + totalSubscriptionTilesCount);

		for (int i = 1; i <= totalSubscriptionTilesCount; i++) {
			String strSubcriptionsTileXpath = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageOrders.AutoReorder.Subcriptions.SubcriptionsTile") + "[" + i + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strSubcriptionsTileXpath));

			String strAutoReorderPageSubcriptionsItemKey = AccountManagementPage
					.get_SubscribeProductItemKey(strSubcriptionsTileXpath).getText();

			String strAutoReorderSubcriptionsItemKey = strAutoReorderPageSubcriptionsItemKey
					.substring(strAutoReorderPageSubcriptionsItemKey.indexOf(':') + 1).trim();

			if (itemKeyAtSearchResultPage.contains(strAutoReorderSubcriptionsItemKey)) {

				System.out.println(
						"Post Validation=> 'Product ItemKey'=> 'Order History Page' & 'Auto Reorder Subcription Page' Match=> "
								+ strAutoReorderPageSubcriptionsItemKey);
				Reporter.log(
						"Post Validation=> 'Product ItemKey'=> 'Order History Page' &'Auto Reorder Subcription Page' Match=> "
								+ strAutoReorderPageSubcriptionsItemKey);
				isAutoReorderItemPresent = true;
				break;
			}

		}
		objSA.assertTrue(isAutoReorderItemPresent,
				"'Autoreorder Subscribe Item' Should Be Present At AutoReorder Subcription Section");

		orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

		ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public  static void  AutoReorderWithExpiredCard(int iTestCaseRow) throws Throwable {

		int loopCount = 1;
		// SoftAssert objSA = new SoftAssert();
		String strAutoReorderFrequency = "";

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);
			strAutoReorderFrequency = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout.Col_AutoReorderFrequency_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA_CA);
			strAutoReorderFrequency = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout.Col_AutoReorderFrequency_QA_CA);
		}

		// String customerType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CustomerType);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);
		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		// String ItemKeyList =
		// PropertyLoader.getInstance().getProperty("AutoreorderList");

		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");

			SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);
			ProductDetailsPage.click_AutoReorderButton();
			ProductDetailsAction.createAutoReorderSubscriptionAndVerifyAtShoppingCart(strAutoReorderFrequency);
			ViewCartPage.click_ViewShoppingCartCheckOutButton();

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

			SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);

			ProductDetailsPage.click_AutoReorderButton();

			ProductDetailsAction.createAutoReorderSubscriptionAndVerifyAtShoppingCart(strAutoReorderFrequency);

			ViewCartPage.click_ViewShoppingCartCheckOutButton();

		}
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

		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		// objSA.assertAll();
	}

	public  static void  placeOrder(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);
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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			boolean isTestCaseContainNoDefaultAddress = strTestCase.toLowerCase().contains("NoDefault".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			if (paymentType.equalsIgnoreCase("paypal")) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _25June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			if (!(paymentType.equalsIgnoreCase("paypal"))) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			if (isTestCaseContainNoDefaultAddress) {
				HomePage.click_GlobalLogo();
				AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
				AccountManagementAction.InteractShippingAddressRecords(iTestCaseRow, "ALLDELETE", "ALL", false);
				Thread.sleep(1000);
			}

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static Map<String, String> placeOrder_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();

		Map<String, String> loginCredentials = new HashMap<String, String>();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			@SuppressWarnings("unused")
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);

			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			boolean isTestCaseContainNoDefaultAddress = strTestCase.toLowerCase().contains("NoDefault".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			if (paymentType.equalsIgnoreCase("paypal")) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _25June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			if (!(paymentType.equalsIgnoreCase("paypal"))) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			if (isTestCaseContainNoDefaultAddress) {
				HomePage.click_GlobalLogo();
				AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
				AccountManagementAction.InteractShippingAddressRecords(iTestCaseRow, "ALLDELETE", "ALL", false);
				Thread.sleep(1000);
			}

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

			loginCredentials.put("username", userName);
			loginCredentials.put("password", password);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

		return loginCredentials;
	}

	public  static Map<String, String> placeOrder_NS24V2(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();

		Map<String, String> loginCredentials = new HashMap<String, String>();
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}
			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			boolean isTestCaseContainNoDefaultAddress = strTestCase.toLowerCase().contains("NoDefault".toLowerCase());

			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {
				Reporter.log("Login to Site...");
				System.out.println("getInstance().getDriver() chk1--------->"+getInstance().getDriver());
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				// SearchResultAction.multipleItemsAddToCart(strItemKeyList, 1,
				// 1);
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);

			// CompleteOrderAction.SelectAddressType_N24(iTestCaseRow,
			// addressType);

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			if (paymentType.equalsIgnoreCase("paypal")) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _25June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}
			Reporter.log("Verifying Payment Methods for " + paymentType);
			// CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			if (!(paymentType.equalsIgnoreCase("paypal"))) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			if (isTestCaseContainNoDefaultAddress) {
				HomePage.click_GlobalLogo();
				AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
				AccountManagementAction.InteractShippingAddressRecords(iTestCaseRow, "ALLDELETE", "ALL", false);
				Thread.sleep(1000);
			}

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

			loginCredentials.put("username", strUserName);
			loginCredentials.put("password", strPassword);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

		return loginCredentials;
	}

	public  static void  placeOrderNewCCUncheckSetAsDefaultPaymentAndCCforFutureUse(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);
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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = PropertyLoader.getInstance().getProperty("AutoreorderList");

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);

			boolean isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
					5);

			if (isAddCardCardExist) {
				CompleteOrderAction.AddCC(iTestCaseRow, true,
						PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA"));
			} else {
				CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

				CompleteOrderAction.AddCC(iTestCaseRow, true,
						PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA"));
			}
			// CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderNewCCUncheckSetAsDefaultPaymentAndCCforFutureUse_N24(int iTestCaseRow)
			throws Throwable {

		try {
			placeOrder_NS24V2(iTestCaseRow);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderAlongWithNonCancellableItem(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		String strProductTypeList = PropertyLoader.getInstance().getProperty("ProductTypeList");
		String strProductType = "";
		// String strNonCancellableProductName = "";

		// boolean isCancelledOrderStatusPresent = false;
		String ItemKeyList = "";
		String[] productTypeArray = {};

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);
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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			productTypeArray = strProductTypeList.split(",");
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					ItemKeyList = itemKeyByProductType(strProductType);
					SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				}
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					ItemKeyList = itemKeyByProductType(strProductType);
					SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				}

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			HomePage.click_GlobalLogo();

			AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDER_HISTORY");

			OrderHistorySearchAction.verifyNonCancellabelItemPresentAtCancellationPage();

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderAlongWithNonCancellableItem_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		// String strProductTypeList =
		// PropertyLoader.getInstance().getProperty("ProductTypeList");
		String strProductType = "";
		// String strNonCancellableProductName = "";

		// boolean isCancelledOrderStatusPresent = false;
		// String ItemKeyList = "";
		String[] productTypeArray = {};

		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			productTypeArray = strProductTypeList.split(",");
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					strItemKeyList = itemKeyByProductType(strProductType);
					SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				}
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					strItemKeyList = itemKeyByProductType(strProductType);
					SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				}

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			if (paymentType.equalsIgnoreCase("paypal")) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _25June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}
			Reporter.log("Verifying Payment Methods for " + paymentType);

			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			if (!(paymentType.equalsIgnoreCase("paypal"))) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			HomePage.click_GlobalLogo();
			Thread.sleep(2000);
			AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDER_HISTORY");

			OrderHistorySearchAction.verifyNonCancellabelItemPresentAtCancellationPage();

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeMultiLineOrder(int iTestCaseRow) throws Throwable {

		placeOrderWithMultipleProductType(iTestCaseRow);

		HomePage.click_GlobalLogo();

		AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDER_HISTORY");

		OrderHistorySearchAction.verifyItemwiseCancellationAtOrderHistoryPage();

	}

	public  static void  placeMultiLineOrder_N24(int iTestCaseRow) throws Throwable {

		placeOrderWithMultipleProductType_N24(iTestCaseRow);

		HomePage.click_GlobalLogo();
		Thread.sleep(3000);
		AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ORDER_HISTORY");

		OrderHistorySearchAction.verifyItemwiseCancellationAtOrderHistoryPage();

	}

	public  static void  placeOrderWithMultipleProductType(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		String strProductType = "";
		String strProductTypeList = "";

		String ItemKeyList = "";
		String[] productTypeArray = {};

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);
			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_ProductTypeCombination_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_ProductTypeCombination_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			productTypeArray = strProductTypeList.split(",");

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					ItemKeyList = itemKeyByProductType(strProductType);

					SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);

				}

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					ItemKeyList = itemKeyByProductType(strProductType);
					// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1,
					// 1);

					SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);

				}

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());
			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderWithMultipleProductType_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		String[] productTypeArray = {};

		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			productTypeArray = strProductType.split(",");

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					strItemKeyList = itemKeyByProductType(strProductType);

					SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1, strTestCase, subTCList, objSA);

				}

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					strItemKeyList = itemKeyByProductType(strProductType);
					// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1,
					// 1);

					SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1, strTestCase, subTCList, objSA);

				}

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());
			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderWithPromocodeAndAddCharges(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		String strProductType = "";
		String strProductTypeList = "";

		String ItemKeyList = "";
		String[] productTypeArray = {};
		@SuppressWarnings("unused")
		String strChargesListExcel = "";
		@SuppressWarnings("unused")
		String additionalCharge = "";
		@SuppressWarnings("unused")
		String additionalChargesAmt = "";
		String AdditionalChargesList = "";
		@SuppressWarnings("unused")
		String[] additionalChargesArray = {};
		String strSubtotalAtCart = "";
		String strPromocode = "";

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);
			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_ProductTypeCombination_QA);
				AdditionalChargesList = ExcelUtils.getCellData(iTestCaseRow,
						ConstantLoginAtCheckout.Col_AdditionalCharges_QA);
				strPromocode = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_Promocode_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_ProductTypeCombination_QA_CA);
				AdditionalChargesList = ExcelUtils.getCellData(iTestCaseRow,
						ConstantLoginAtCheckout.Col_AdditionalCharges_QA_CA);
				strPromocode = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_Promocode_QA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			productTypeArray = strProductTypeList.split(",");

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					ItemKeyList = itemKeyByProductType(strProductType);

					SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);

				}

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					ItemKeyList = itemKeyByProductType(strProductType);
					// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1,
					// 1);

					SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);

				}

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				strSubtotalAtCart = ViewCartAction.verifyPromoCode(strPromocode);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			Thread.sleep(3000);
			String strSubtotalAtOrderDetailsPage = String.valueOf(
					CommonMethods.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText()));

			boolean isSubtotalSameAfterPromocodeApplied = strSubtotalAtCart
					.equalsIgnoreCase(strSubtotalAtOrderDetailsPage);

			Assert.assertTrue(isSubtotalSameAfterPromocodeApplied, "Promocode applied=> Subtotal=> At cart-> "
					+ strSubtotalAtCart + " & At order details page-> " + strSubtotalAtOrderDetailsPage + "Match");

			Reporter.log("Verifying Address as " + addressType);

			CompleteOrderAction.verifyAdditionalChargesAppliedAtOrderSummery(AdditionalChargesList);
			Reporter.log("Verifying Payment Methods for " + paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());
			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderWithPromocodeAndAddCharges_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		String strProductType = "";
		String[] productTypeArray = {};

		String strSubtotalAtCart = "";

		try {

			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_USA);
			String strAdditionalCharges = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_AdditionalCharges_PROD_USA);

			String strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Promocode_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_USA);
				strAdditionalCharges = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_AdditionalCharges_UAT_USA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_CANADA);
				strAdditionalCharges = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_AdditionalCharges_UAT_CANADA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_USA);
				strAdditionalCharges = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_AdditionalCharges_QA_USA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_CANADA);
				strAdditionalCharges = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_AdditionalCharges_QA_CANADA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_CANADA);
				strAdditionalCharges = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_AdditionalCharges_PROD_CANADA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			productTypeArray = strProductTypeList.split(",");

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					strItemKeyList = itemKeyByProductType(strProductType);

					SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1, strTestCase, subTCList, objSA);

				}

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				for (int i = 0; i < productTypeArray.length; i++) {
					strProductType = productTypeArray[i];

					// Reporter.log("Add product to cart having type--> " +
					// strProductType.toLowerCase());

					System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

					strItemKeyList = itemKeyByProductType(strProductType);
					// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1,
					// 1);

					SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1, strTestCase, subTCList, objSA);

				}

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				strSubtotalAtCart = ViewCartAction.verifyPromoCode(strPromocode);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			Reporter.log("Verifying Payment Methods for " + paymentType);

			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			Thread.sleep(3000);
			String strSubtotalAtOrderDetailsPage = String.valueOf(
					CommonMethods.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText()));

			boolean isSubtotalSameAfterPromocodeApplied = strSubtotalAtCart
					.equalsIgnoreCase(strSubtotalAtOrderDetailsPage);

			Assert.assertTrue(isSubtotalSameAfterPromocodeApplied, "Promocode applied=> Subtotal=> At cart-> "
					+ strSubtotalAtCart + " & At order details page-> " + strSubtotalAtOrderDetailsPage + "Match");

			CompleteOrderAction.verifyAdditionalChargesAppliedAtOrderSummery(strAdditionalCharges);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());
			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderWithDeleteExistingAddressAndAddNewAddress(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);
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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			// Delete existing address
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			// Add existing address
			Reporter.log("Clicking at new Address Link");

			CompleteOrderPage.click_AccountDetailsAddNewAddressLink();

			CompleteOrderAction.AddNewAddressDetails(iTestCaseRow);
			// CompleteOrderAction.SelectAddressType(iTestCaseRow-1,
			// addressType);
			Thread.sleep(2000);
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderWithDeleteExistingAddressAndAddNewAddress_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);

			// Delete existing address
			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			// Add new address
			Reporter.log("Clicking at new Address Link");

			CompleteOrderPage.click_AccountDetailsAddNewAddressLink();

			CompleteOrderAction.AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName,
					strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName,
					"", "");
			// CompleteOrderAction.SelectAddressType(iTestCaseRow-1,
			// addressType);
			Thread.sleep(2000);
			if (paymentType.equalsIgnoreCase("paypal")) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _25June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}
			Reporter.log("Verifying Payment Methods for " + paymentType);

			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			if (!(paymentType.equalsIgnoreCase("paypal"))) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderAndVerifyOrderAtOrderHistoryPage(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		boolean isUrlContainsTokenFailure = false;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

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
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);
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
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}
			placeOrder_NS24V2(iTestCaseRow);

			HomePage.click_GlobalLogo();
			LoginGecWebAction.click_Login_MyAccount_CommonLink();

			AccountManagementPage.click_OrderHistoryLink();

			Reporter.log("Verifying Order Number '" + ConstantMain.PlacedOrderNumber + "' at 'OrderHistory Page'");
			System.out
					.println("Verifying Order Number '" + ConstantMain.PlacedOrderNumber + "' at 'OrderHistory Page'");

			Thread.sleep(5000);

			OrderHistorySearchAction.verifyOrderNumberAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderAndVerifyOrderAtOrderHistoryPage_N24(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		boolean isUrlContainsTokenFailure = false;
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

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
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1, strTestCase, subTCList, objSA);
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

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			if (paymentType.equalsIgnoreCase("paypal")) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _25June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}
			Reporter.log("Verifying Payment Methods for " + paymentType);

			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			if (!(paymentType.equalsIgnoreCase("paypal"))) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			// placeOrder_NS24V2(iTestCaseRow);

			HomePage.click_GlobalLogo();
			Thread.sleep(4000);
			LoginGecWebAction.click_Login_MyAccount_CommonLink();

			AccountManagementPage.click_OrderHistoryLink();

			Reporter.log("Verifying Order Number '" + ConstantMain.PlacedOrderNumber + "' at 'OrderHistory Page'");
			System.out
					.println("Verifying Order Number '" + ConstantMain.PlacedOrderNumber + "' at 'OrderHistory Page'");

			Thread.sleep(5000);

			OrderHistorySearchAction.verifyOrderNumberAtOrderHistoryPage(ConstantMain.PlacedOrderNumber);

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreationFlow(int iTestCaseRow) {

		String strTestCase;

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		String strParentWindow = getInstance().getDriver().getWindowHandle();
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_TestCaseName);

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainAdditionalCharges = strTestCase.toLowerCase()
					.contains("AdditionalCharges".toLowerCase());
			String ItemKeyList = CommonMethods.getInputDataString();
			if (isTestCaseContainAdditionalCharges) {
				ItemKeyList = PropertyLoader.getInstance().getProperty("AdditionalChargesItemKey");
			}

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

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

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				// Thread.sleep(5000);
				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 25);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ViewCartLink")), 25);

				boolean isViewCartLinkPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ViewCartLink")));
				subTCList.add("Quote placement page --> 'view cart' link present Status=> " + isViewCartLinkPresent);
				objSA.assertTrue(isViewCartLinkPresent, "Quote placement page'view cart link present");

				CompleteOrderPage.click_QuotePlacementPageViewCartLink();

				Thread.sleep(7000);
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ShoppingCartHeader"), 20);
				boolean isShoppingCartPagePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCartHeader")));
				subTCList.add("Shopping cart page' present Status=> " + isShoppingCartPagePresent);
				objSA.assertTrue(isShoppingCartPagePresent, "Shopping cart page' present");
				ViewCartPage.click_ViewShoppingCartGetQuoteButton();
			}

			// ViewCartAction.verifyPromoCode();

			// CommonMethods.waitTillMultipleElementIsVisible(driver,
			// "xpath=="
			// +
			// PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList"),
			// 10);
			// List<WebElement> quoteSummeryItemDetailsList =
			// CommonMethods.getAllElements(driver, By.xpath(
			// PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")));
			//
			// for (int i = 1; i <= quoteSummeryItemDetailsList.size(); i++) {
			// if (!(i % 2 == 0)) {
			// String strItemDetails =
			// CompleteOrderPage.get_QuotePlacementPageQuoteSummeryItemDetails(i).getText()
			// .toLowerCase();
			//
			// boolean isPromocodeAppliedAtQuoteSummery =
			// strItemDetails.contains("Promo Code".toLowerCase());
			//
			// if (isPromocodeAppliedAtQuoteSummery) {
			// CommonMethods.userSpecifiedScreenshot(driver,
			// "QuoteSummerypromocodeapplied ");
			// }
			// objSA.assertFalse(isPromocodeAppliedAtQuoteSummery,
			// "'Shopping cart'-> Apply promocode -> click get quote link ->
			// 'Quote summery' promocode applied");
			//
			// }
			// }
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);
			CompleteOrderAction.verifyQuoteCompletionPagePrintLink(subTCList, objSA);
			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (

		Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreationFlow_N24(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			@SuppressWarnings("unused")
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

			}

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainAdditionalCharges = strTestCase.toLowerCase()
					.contains("AdditionalCharges".toLowerCase());
			// String ItemKeyList = CommonMethods.getInputDataString();
			if (isTestCaseContainAdditionalCharges) {
				strItemKeyList = PropertyLoader.getInstance().getProperty("AdditionalChargesItemKey");
			}

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 25);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ViewCartLink")), 25);

				boolean isViewCartLinkPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ViewCartLink")));
				subTCList.add("Quote placement page --> 'view cart' link present Status=> " + isViewCartLinkPresent);
				objSA.assertTrue(isViewCartLinkPresent, "Quote placement page'view cart link present");

				CompleteOrderPage.click_QuotePlacementPageViewCartLink();

				Thread.sleep(7000);
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ShoppingCartHeader"), 20);
				boolean isShoppingCartPagePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCartHeader")));
				subTCList.add("Shopping cart page' present Status=> " + isShoppingCartPagePresent);
				objSA.assertTrue(isShoppingCartPagePresent, "Shopping cart page' present");
				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			}

			// ViewCartAction.verifyPromoCode();

			// CommonMethods.waitTillMultipleElementIsVisible(driver,
			// "xpath=="
			// +
			// PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList"),
			// 10);
			// List<WebElement> quoteSummeryItemDetailsList =
			// CommonMethods.getAllElements(driver, By.xpath(
			// PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")));
			//
			// for (int i = 1; i <= quoteSummeryItemDetailsList.size(); i++) {
			// if (!(i % 2 == 0)) {
			// String strItemDetails =
			// CompleteOrderPage.get_QuotePlacementPageQuoteSummeryItemDetails(i).getText()
			// .toLowerCase();
			//
			// boolean isPromocodeAppliedAtQuoteSummery =
			// strItemDetails.contains("Promo Code".toLowerCase());
			//
			// if (isPromocodeAppliedAtQuoteSummery) {
			// CommonMethods.userSpecifiedScreenshot(driver,
			// "QuoteSummerypromocodeapplied ");
			// }
			// objSA.assertFalse(isPromocodeAppliedAtQuoteSummery,
			// "'Shopping cart'-> Apply promocode -> click get quote link ->
			// 'Quote summery' promocode applied");
			//
			// }
			// }
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);
			Reporter.log(" ");
			Reporter.log(" <----- 'Quote conformation page' details ---> ");
			String strShippingAddress = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteConfirmationPage.QuoteShippingAddress")),
							"Shipping address")
					.getText();
			Reporter.log(" Shipping address --------> " + strShippingAddress);

			String strBillingAddress = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteConfirmationPage.QuoteBillingAddress")),
							"Billing address")
					.getText();
			Reporter.log(" Billing address ---------> " + strBillingAddress);

			Reporter.log(" ");
			Reporter.log(" <----- 'Quote conformation page' --> Order summery details ---> ");
			String strItemTotal = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.OrderSummary.ItemTotal")),
					"OrderSummeryItemTotal").getText();
			Reporter.log(" Item Total -------------> " + strItemTotal);

			String strSubTotal = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.OrderSummary.SubTotal")),
					"OrderSummeryItemSubTotal").getText();
			Reporter.log("Subtotal -----------> " + strSubTotal);
			String strShipping = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.OrderSummary.Shipping")),
					"OrderSummeryShipping").getText();
			Reporter.log("Shipping ---------------> " + strShipping);
			String strEstimatedTax = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("QuoteConfirmationPage.OrderSummary.EstimatedTax")),
					"OrderSummeryEstimatedTax").getText();
			Reporter.log(" Estimated tax ----------------> " + strEstimatedTax);
			String strSummeryTotal = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteConfirmationPage.OrderSummary.Total")),
							"OrderSummeryTotal")
					.getText();
			Reporter.log("Total ------------> " + strSummeryTotal);

			Reporter.log(" ");
			Reporter.log(" <----- 'Quote conformation page' --> Item details ---> ");

			List<WebElement> ItemDetailsTiles = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetailsGrid")));
			int ItemDetailsTilesCount = ItemDetailsTiles.size();
			for (int i = 1; i <= ItemDetailsTilesCount; i++) {
				String strItemTileXpath = PropertyLoader.getInstance()
						.getProperty("QuoteConfirmationPage.ItemDetailsGrid") + "[" + i + "]";
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strItemTileXpath));
				String strItemName = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strItemTileXpath + PropertyLoader.getInstance()
										.getProperty("QuoteConfirmationPage.ItemDetails.ItemName")),
								"Item name")
						.getText();
				Reporter.log(" Item name ---------> " + strItemName);

				String strItemQty = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strItemTileXpath + PropertyLoader.getInstance()
										.getProperty("QuoteConfirmationPage.ItemDetails.ItemQty")),
								"Item qty")
						.getText();
				Reporter.log("Item qty ---------> " + strItemQty);

				String strItemKey = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strItemTileXpath + PropertyLoader.getInstance()
										.getProperty("QuoteConfirmationPage.ItemDetails.ItemKey")),
								"Item key")
						.getText();
				Reporter.log(" Item key --------> " + strItemKey);

				String strItemPriceXpath = strItemTileXpath
						+ PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetails.ItemPrice");
				boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strItemPriceXpath, 1);
				if (!isElementPresent)
					strItemPriceXpath = strItemTileXpath
							+ PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetails.ItemPrice1");
				String strItemPrice = CommonMethods
						.getElement(getInstance().getDriver(), By.xpath(strItemPriceXpath), "Item price").getText();
				Reporter.log("Item price ---------> " + strItemPrice);
				String strTotalXpath = strItemTileXpath
						+ PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetails.Total");
				isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strTotalXpath,
						1);
				if (!isElementPresent)
					strTotalXpath = strItemTileXpath
							+ PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetails.Total1");
				String strTotal = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strTotalXpath), "Item total")
						.getText();
				Reporter.log(" Item total ----------> " + strTotal);
			}

			CompleteOrderAction.verifyQuoteCompletionPagePrintLink(subTCList, objSA);

			CommonMethods
					.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteConfirmationPage.ContinueShoppingbuttonXpath")),
							"ContinueShopping");
			Thread.sleep(3000);
			boolean ishomePagePresent = HomePageAction.isHomePagePresent();
			subTCList.add(
					"Quote conformation page --> Click on 'Continue shopping' CTA ---> User redirect to 'Home page' status =>"
							+ ishomePagePresent);
			objSA.assertTrue(ishomePagePresent,
					"Quote conformation page --> Click on 'Continue shopping' CTA ---> User redirect to 'Home page'");
			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (

		Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreationFlow_N24V2(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		try {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			@SuppressWarnings("unused")
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

			}

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);

			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetAsDefaultAddress));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainAdditionalCharges = strTestCase.toLowerCase()
					.contains("AdditionalCharges".toLowerCase());
			// String ItemKeyList = CommonMethods.getInputDataString();
			if (isTestCaseContainAdditionalCharges) {
				strItemKeyList = PropertyLoader.getInstance().getProperty("AdditionalChargesItemKey");
			}

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 25);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ViewCartLink")), 25);

				boolean isViewCartLinkPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ViewCartLink")));
				subTCList.add("Quote placement page --> 'view cart' link present Status=> " + isViewCartLinkPresent);
				objSA.assertTrue(isViewCartLinkPresent, "Quote placement page'view cart link present");

				CompleteOrderPage.click_QuotePlacementPageViewCartLink();

				Thread.sleep(7000);
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ShoppingCartHeader"), 20);
				boolean isShoppingCartPagePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ShoppingCartHeader")));
				subTCList.add("Shopping cart page' present Status=> " + isShoppingCartPagePresent);
				objSA.assertTrue(isShoppingCartPagePresent, "Shopping cart page' present");
				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			}

			// ViewCartAction.verifyPromoCode();

			// CommonMethods.waitTillMultipleElementIsVisible(driver,
			// "xpath=="
			// +
			// PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList"),
			// 10);
			// List<WebElement> quoteSummeryItemDetailsList =
			// CommonMethods.getAllElements(driver, By.xpath(
			// PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")));
			//
			// for (int i = 1; i <= quoteSummeryItemDetailsList.size(); i++) {
			// if (!(i % 2 == 0)) {
			// String strItemDetails =
			// CompleteOrderPage.get_QuotePlacementPageQuoteSummeryItemDetails(i).getText()
			// .toLowerCase();
			//
			// boolean isPromocodeAppliedAtQuoteSummery =
			// strItemDetails.contains("Promo Code".toLowerCase());
			//
			// if (isPromocodeAppliedAtQuoteSummery) {
			// CommonMethods.userSpecifiedScreenshot(driver,
			// "QuoteSummerypromocodeapplied ");
			// }
			// objSA.assertFalse(isPromocodeAppliedAtQuoteSummery,
			// "'Shopping cart'-> Apply promocode -> click get quote link ->
			// 'Quote summery' promocode applied");
			//
			// }
			// }

			Reporter.log("Verifying Address as " + addressType);

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension, "",
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);
			Reporter.log(" ");
			Reporter.log(" <----- 'Quote conformation page' details ---> ");
			String strShippingAddress = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteConfirmationPage.QuoteShippingAddress")),
							"Shipping address")
					.getText();
			Reporter.log(" Shipping address --------> " + strShippingAddress);

			String strBillingAddress = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteConfirmationPage.QuoteBillingAddress")),
							"Billing address")
					.getText();
			Reporter.log(" Billing address ---------> " + strBillingAddress);

			Reporter.log(" ");
			Reporter.log(" <----- 'Quote conformation page' --> Order summery details ---> ");
			String strItemTotal = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.OrderSummary.ItemTotal")),
					"OrderSummeryItemTotal").getText();
			Reporter.log(" Item Total -------------> " + strItemTotal);

			String strSubTotal = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.OrderSummary.SubTotal")),
					"OrderSummeryItemSubTotal").getText();
			Reporter.log("Subtotal -----------> " + strSubTotal);
			String strShipping = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.OrderSummary.Shipping")),
					"OrderSummeryShipping").getText();
			Reporter.log("Shipping ---------------> " + strShipping);
			String strEstimatedTax = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("QuoteConfirmationPage.OrderSummary.EstimatedTax")),
					"OrderSummeryEstimatedTax").getText();
			Reporter.log(" Estimated tax ----------------> " + strEstimatedTax);
			String strSummeryTotal = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteConfirmationPage.OrderSummary.Total")),
							"OrderSummeryTotal")
					.getText();
			Reporter.log("Total ------------> " + strSummeryTotal);

			Reporter.log(" ");
			Reporter.log(" <----- 'Quote conformation page' --> Item details ---> ");

			List<WebElement> ItemDetailsTiles = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetailsGrid")));
			int ItemDetailsTilesCount = ItemDetailsTiles.size();
			for (int i = 1; i <= ItemDetailsTilesCount; i++) {
				String strItemTileXpath = PropertyLoader.getInstance()
						.getProperty("QuoteConfirmationPage.ItemDetailsGrid") + "[" + i + "]";
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strItemTileXpath));
				String strItemName = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strItemTileXpath + PropertyLoader.getInstance()
										.getProperty("QuoteConfirmationPage.ItemDetails.ItemName")),
								"Item name")
						.getText();
				Reporter.log(" Item name ---------> " + strItemName);

				String strItemQty = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strItemTileXpath + PropertyLoader.getInstance()
										.getProperty("QuoteConfirmationPage.ItemDetails.ItemQty")),
								"Item qty")
						.getText();
				Reporter.log("Item qty ---------> " + strItemQty);

				String strItemKey = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strItemTileXpath + PropertyLoader.getInstance()
										.getProperty("QuoteConfirmationPage.ItemDetails.ItemKey")),
								"Item key")
						.getText();
				Reporter.log(" Item key --------> " + strItemKey);

				String strItemPriceXpath = strItemTileXpath
						+ PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetails.ItemPrice");
				boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strItemPriceXpath, 1);
				if (!isElementPresent)
					strItemPriceXpath = strItemTileXpath
							+ PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetails.ItemPrice1");
				String strItemPrice = CommonMethods
						.getElement(getInstance().getDriver(), By.xpath(strItemPriceXpath), "Item price").getText();
				Reporter.log("Item price ---------> " + strItemPrice);
				String strTotalXpath = strItemTileXpath
						+ PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetails.Total");
				isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strTotalXpath,
						1);
				if (!isElementPresent)
					strTotalXpath = strItemTileXpath
							+ PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetails.Total1");
				String strTotal = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strTotalXpath), "Item total")
						.getText();
				Reporter.log(" Item total ----------> " + strTotal);
			}

			CompleteOrderAction.verifyQuoteCompletionPagePrintLink(subTCList, objSA);

			CommonMethods
					.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteConfirmationPage.ContinueShoppingbuttonXpath")),
							"ContinueShopping");
			Thread.sleep(3000);
			boolean ishomePagePresent = HomePageAction.isHomePagePresent();
			subTCList.add(
					"Quote conformation page --> Click on 'Continue shopping' CTA ---> User redirect to 'Home page' status =>"
							+ ishomePagePresent);
			objSA.assertTrue(ishomePagePresent,
					"Quote conformation page --> Click on 'Continue shopping' CTA ---> User redirect to 'Home page'");
			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (

		Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  verifyPromocodeAppliedAtQuoteSummery(int iTestCaseRow) {

		String strTestCase;
		String strPromocode = "";

		SoftAssert objSA = new SoftAssert();
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_TestCaseName);

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA);
				strPromocode = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_Promocode_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA_CA);
				strPromocode = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_Promocode_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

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

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 25);

			}

			ViewCartAction.verifyPromoCode(strPromocode);

			ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			Reporter.log("<---Verify promocode discount at 'Quote summery' applied or not--->");
			Thread.sleep(7000);

			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList"), 10);
			List<WebElement> quoteSummeryItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")));

			for (int i = 1; i <= quoteSummeryItemDetailsList.size(); i++) {

				String strItemDetails = CompleteOrderPage.get_QuotePlacementPageQuoteSummeryItemDetails(i).getText()
						.toLowerCase();

				boolean isPromocodeAppliedAtQuoteSummery = strItemDetails.contains(PropertyLoader.getInstance()
						.getProperty("QuotePlacementPage.QuoteSummery.PromoCodeText").toLowerCase());
				Reporter.log(
						"<--- Is promocode text present at 'Quote summery' --> " + isPromocodeAppliedAtQuoteSummery);
				if (isPromocodeAppliedAtQuoteSummery) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "QuoteSummerypromocodeapplied ");
				}
				objSA.assertFalse(isPromocodeAppliedAtQuoteSummery,
						"'Shopping cart'-> Apply promocode  -> click get quote link -> 'Quote summery' promocode applied");

			}
			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

			objSA.assertAll();

		} catch (

		Throwable e) {

			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  verifyPromocodeAppliedAtQuoteSummery_N24(int iTestCaseRow) {

		// String strTestCase;

		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			String strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_PROOMOCODE_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PROOMOCODE_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_PROD_CANADA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetAsDefaultAddress));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 25);

			}

			ViewCartAction.verifyPromoCode(strPromocode);

			ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			Reporter.log("<---Verify promocode discount at 'Quote summery' applied or not--->");
			Thread.sleep(7000);

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList"), 10);
			List<WebElement> quoteSummeryItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")));

			for (int i = 1; i <= quoteSummeryItemDetailsList.size(); i++) {

				String strItemDetails = CompleteOrderPage.get_QuotePlacementPageQuoteSummeryItemDetails(i).getText()
						.toLowerCase();

				boolean isPromocodeAppliedAtQuoteSummery = strItemDetails.contains(PropertyLoader.getInstance()
						.getProperty("QuotePlacementPage.QuoteSummery.PromoCodeText").toLowerCase());
				Reporter.log(
						"<--- Is promocode text present at 'Quote summery' --> " + isPromocodeAppliedAtQuoteSummery);
				if (isPromocodeAppliedAtQuoteSummery) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "QuoteSummerypromocodeapplied ");
				}
				objSA.assertFalse(isPromocodeAppliedAtQuoteSummery,
						"'Shopping cart'-> Apply promocode  -> click get quote link -> 'Quote summery' promocode applied");

			}
			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

			objSA.assertAll();

		} catch (

		Throwable e) {

			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  verifyAutoReorderDiscountAppliedAtQuoteSummery(int iTestCaseRow) {

		String strTestCase;

		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_TestCaseName);

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_PaymentType);
			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = PropertyLoader.getInstance().getProperty("AutoreorderList");

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);
				ProductDetailsAction.autoReorderFunctionality();
				SearchResultPage.click_ViewCartCheckOutButton();

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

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

				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);

				boolean isAutoReorderButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton"),
						5);

				while (!isAutoReorderButtonPresent && loopCount <= 6) {

					SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);
					isAutoReorderButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath=="
									+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton"),
							5);

					loopCount++;
				}
				ProductDetailsAction.autoReorderFunctionality();

				SearchResultPage.click_ViewCartCheckOutButton();
				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 25);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			}

			Reporter.log("<---Verify autoreorder discount at 'Quote summery' applied or not--->");
			Thread.sleep(7000);
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList"), 10);
			List<WebElement> quoteSummeryItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")));

			for (int i = 1; i <= quoteSummeryItemDetailsList.size(); i++) {

				String strItemDetails = CompleteOrderPage.get_QuotePlacementPageQuoteSummeryItemDetails(i).getText()
						.toLowerCase();
				System.out.println("Autoreorder text--> " + PropertyLoader.getInstance()
						.getProperty("QuotePlacementPage.QuoteSummery.AutoReorderText").toLowerCase());
				boolean isAutoReordeSavingsAppliedAtQuoteSummery = strItemDetails.contains(PropertyLoader.getInstance()
						.getProperty("QuotePlacementPage.QuoteSummery.AutoReorderText").toLowerCase());

				if (isAutoReordeSavingsAppliedAtQuoteSummery) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "QuoteSummeryautoreordersavingsapplied ");
				}
				objSA.assertFalse(isAutoReordeSavingsAppliedAtQuoteSummery,
						"'Shopping cart'-> auto reorder savings present  -> click get quote link -> 'Quote summery' auto reorder savings present");

			}
			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

			objSA.assertAll();

		} catch (

		Throwable e) {

			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  verifyAutoReorderDiscountAppliedAtQuoteSummery_N24(int iTestCaseRow) {

		// String strTestCase;

		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

			}

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);

			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetAsDefaultAddress));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList =
			// PropertyLoader.getInstance().getProperty("AutoreorderList");

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKeyList, 1, 1);
				ProductDetailsAction.autoReorderFunctionality();
				SearchResultPage.click_ViewCartCheckOutButton();

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKeyList, 1, 1);

				boolean isAutoReorderButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton"),
						5);

				while (!isAutoReorderButtonPresent && loopCount <= 6) {

					SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKeyList, 1, 1);
					isAutoReorderButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath=="
									+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton"),
							5);

					loopCount++;
				}
				ProductDetailsAction.autoReorderFunctionality();

				SearchResultPage.click_ViewCartCheckOutButton();
				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 25);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			}
			Thread.sleep(7000);

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			Reporter.log("<---Verify autoreorder discount at 'Quote summery' applied or not--->");

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList"), 10);
			List<WebElement> quoteSummeryItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")));

			for (int i = 1; i <= quoteSummeryItemDetailsList.size(); i++) {

				String strItemDetails = CompleteOrderPage.get_QuotePlacementPageQuoteSummeryItemDetails(i).getText()
						.toLowerCase();
				System.out.println("Autoreorder text--> " + PropertyLoader.getInstance()
						.getProperty("QuotePlacementPage.QuoteSummery.AutoReorderText").toLowerCase());
				boolean isAutoReordeSavingsAppliedAtQuoteSummery = strItemDetails.contains(PropertyLoader.getInstance()
						.getProperty("QuotePlacementPage.QuoteSummery.AutoReorderText").toLowerCase());

				if (isAutoReordeSavingsAppliedAtQuoteSummery) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "QuoteSummeryautoreordersavingsapplied ");
				}
				objSA.assertFalse(isAutoReordeSavingsAppliedAtQuoteSummery,
						"'Shopping cart'-> auto reorder savings present  -> click get quote link -> 'Quote summery' auto reorder savings present");

			}

			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

			objSA.assertAll();

		} catch (

		Throwable e) {

			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreationFlowWithMultipleOptions(int iTestCaseRow) {

		String strTestCase;

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainAdditionalCharges = strTestCase.toLowerCase()
					.contains("AdditionalCharges".toLowerCase());
			String ItemKeyList = CommonMethods.getInputDataString();
			if (isTestCaseContainAdditionalCharges) {
				ItemKeyList = PropertyLoader.getInstance().getProperty("AdditionalChargesItemKey");
			}
			// String strDiscountType = "";

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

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

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				// Thread.sleep(5000);
				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 25);
		 WebDriverWait wait = new WebDriverWait(getInstance().getDriver(),
				 Duration.ofSeconds(25));
				 wait.until(ExpectedConditions.presenceOfElementLocated(
				 By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName"))));
			

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				CompleteOrderAction.ClickonTermsAndGetQuoteButton(addressType, strTestCase, paymentType, iTestCaseRow,
						subTCList, objSA);

				CommonMethods.subTestCaseStatusPrint(subTCList);
				objSA.assertAll();

			}

		} catch (

		Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreationFlowWithMultipleOptions_N24(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_PaymentType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);
			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetAsDefaultAddress));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			// boolean isTestCaseContainAdditionalCharges =
			// strTestCase.toLowerCase()
			// .contains("AdditionalCharges".toLowerCase());
			// String ItemKeyList = CommonMethods.getInputDataString();
			// if (isTestCaseContainAdditionalCharges) {
			// strItemKeyList =
			// PropertyLoader.getInstance().getProperty("AdditionalChargesItemKey");
			// }
			// String strDiscountType = "";

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				// Thread.sleep(5000);
				CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 25);
			 WebDriverWait wait = new WebDriverWait(getInstance().getDriver(),
				 Duration.ofSeconds(25));
				 wait.until(ExpectedConditions.presenceOfElementLocated(
				 By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName"))));
			

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
						strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension, "",
						isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");

				CompleteOrderAction.ClickonTermsAndGetQuoteButton(addressType, strTestCase, paymentType, iTestCaseRow,
						subTCList, objSA);

				CommonMethods.subTestCaseStatusPrint(subTCList);
				objSA.assertAll();

			}

		} catch (

		Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  verifyQuickAccessViewQuotesLinkAndQuoteNumber(ArrayList<String> subTCList, SoftAssert objSA,
			ArrayList<Integer> quoteNumberList) throws ParseException, InterruptedException {
		// homePage.click_GlobalLogo();

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.QuickAccessGrid"), 40);
		boolean isQuickAccessGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("HomePage.QuickAccessGrid")));
		objSA.assertTrue(isQuickAccessGridPresent, "'Home Page'=>Quick access grid should be present");
		if (isQuickAccessGridPresent) {

			HomePage.click_ViewQuotes();

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid"), 30);

			boolean isRetriveQuotesPageDisplay = CommonMethods.isElementPresent(getInstance().getDriver(), By
					.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid")));
			subTCList.add(
					"'Home Page Quick access=>' 'View quotes' link after click redirected to 'retrive quotes page' Status=> "
							+ isRetriveQuotesPageDisplay);

			objSA.assertTrue(isRetriveQuotesPageDisplay,
					"'Home Page Quick access=>' 'View quotes' link after click redirected to 'retrive quotes page'");

		}

		for (int i = 0; i < quoteNumberList.size(); i++) {

			AccountManagementAction.verifyQuoteNoAtQuoteRetrievePage(quoteNumberList.get(i));
		}

	}

	public  static void  quoteToOrderConversion(int iTestCaseRow) {
		// ArrayList<String> subTCList = new ArrayList<String>();

		// SoftAssert objSA = new SoftAssert();
		ArrayList<String> orderNumberList = new ArrayList<String>();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				if (ConstantMain.Is_CA_Locale) {
					CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
				}

				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

				Thread.sleep(1000);

				AccountManagementAction.NavigateToAccountAdminPages("QUOTES");
				// *****************sandy changes for thread.sleep
				CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
						"(//*[@id='vertical-tabpanel-11']//*[@class='MuiDataGrid-renderingZone' or @class='MuiDataGrid-virtualScrollerRenderZone css-1inm7gi']//a)[1]"),
						50);
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==(//*[@id='vertical-tabpanel-11']//*[@class='MuiDataGrid-renderingZone' or @class='MuiDataGrid-virtualScrollerRenderZone css-1inm7gi']//a)[1]",
						10);

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
						"(//*[@id='vertical-tabpanel-11']//*[@class='MuiDataGrid-renderingZone' or @class='MuiDataGrid-virtualScrollerRenderZone css-1inm7gi']//a)[1]"));

				WebElement eleQuote = getInstance().getDriver().findElement(By.xpath(
						"(//*[@id='vertical-tabpanel-11']//*[@class='MuiDataGrid-renderingZone' or @class='MuiDataGrid-virtualScrollerRenderZone css-1inm7gi']//a)[1]"));

				String strQuoteName = eleQuote.getText();

				eleQuote.click();
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber"),
						50);

				String strQuoteDetailsQuoteNumber = getInstance().getDriver()
						.findElement(By.xpath(
								PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")))
						.getText();

				Assert.assertEquals(strQuoteDetailsQuoteNumber, strQuoteName, "Quote Matched");

				CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();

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

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteToOrderConversion_N24(int iTestCaseRow) {

		ArrayList<String> orderNumberList = new ArrayList<String>();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			String strRetrieveQuotePageQuoteNum = "";
			boolean isQuoteExpired = false;
			boolean isSpecialQuoteMsgPresent = true;
			boolean isValidQuoteFound = false;
			int validQuoteSearchCount = 1;
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

			}
			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_AddressType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_PaymentType);
			// String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_FirstName);
			// String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_LastName);
			// String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			// String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_PhoneNumber);
			// String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CardNumber);
			//
			// boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
			// ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_isUseSugguestedButtonClick));
			// boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
			// ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_flagAddThisShippAddToMyList));
			// boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
			// ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				if (ConstantMain.Is_CA_Locale) {
					CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
				}

				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);

				Thread.sleep(1000);

				AccountManagementAction.NavigateToAccountAdminPages("QUOTES");
				// *****************sandy changes for thread.sleep

				// CommonMethods.waitTillElementClickable(driver,
				// By.xpath(
				// "(//*[@id='vertical-tabpanel-11']//*[@class='MuiDataGrid-renderingZone'
				// or @class='MuiDataGrid-virtualScrollerRenderZone
				// css-1inm7gi']//a)[1]"),
				// 50);
				// CommonMethods.waitTillElementIsVisible(driver,
				// "xpath==(//*[@id='vertical-tabpanel-11']//*[@class='MuiDataGrid-renderingZone'
				// or @class='MuiDataGrid-virtualScrollerRenderZone
				// css-1inm7gi']//a)[1]",
				// 10);
				//
				// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
				// By.xpath(
				// "(//*[@id='vertical-tabpanel-11']//*[@class='MuiDataGrid-renderingZone'
				// or @class='MuiDataGrid-virtualScrollerRenderZone
				// css-1inm7gi']//a)[1]"));
				//
				// WebElement eleQuote = driver.findElement(By.xpath(
				// "(//*[@id='vertical-tabpanel-11']//*[@class='MuiDataGrid-renderingZone'
				// or @class='MuiDataGrid-virtualScrollerRenderZone
				// css-1inm7gi']//a)[1]"));
				//
				// String strQuoteName = eleQuote.getText();
				//
				// eleQuote.click();
				String strQuoteTileList = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid");

				CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strQuoteTileList + "[1]"), 50);
				while (isSpecialQuoteMsgPresent && validQuoteSearchCount <= 7) {
					CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strQuoteTileList));
					List<WebElement> quotesTileList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(strQuoteTileList));
					int quoteTileCount = quotesTileList.size();
					System.out.println("quoteTileCount => " + quoteTileCount);

					int randomQuoteIndex = CommonMethods.getRandomInt(1, quoteTileCount);

					String strQuoteTile = strQuoteTileList + "[" + randomQuoteIndex + "]";

					try {
						strRetrieveQuotePageQuoteNum = AccountManagementPage.get_QuoteNumberElement(strQuoteTile)
								.getText();
					} catch (Exception e) {
						System.out.println("Quote number is expired");
						isQuoteExpired = true;

					}
					if (!isQuoteExpired) {
						AccountManagementPage.get_QuoteNumberElement(strQuoteTile).click();

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber"),
								50);

						isSpecialQuoteMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("Quoteretrivepage.Quotedetails.SpecialQuoteMsg"),
								10);

						if (!isSpecialQuoteMsgPresent) {
							isValidQuoteFound = true;
						} else {
							getInstance().getDriver().navigate().back();
							Thread.sleep(2000);
						}

					}
					validQuoteSearchCount++;
				}

				if (isQuoteExpired && !isValidQuoteFound) {
					Assert.fail("Most of invoices are expired");
				}
				String strAccountNumber = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.AccountNumber")),
						"AccountNumber").getText();
				Reporter.log("Quote details page --> Account number --> " + strAccountNumber);
				String strQuoteDetailsQuoteNumber = getInstance().getDriver()
						.findElement(By.xpath(
								PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")))
						.getText();
				Reporter.log("Quote details page --> Quote number --> " + strQuoteDetailsQuoteNumber);
				Assert.assertTrue(strQuoteDetailsQuoteNumber.equalsIgnoreCase(strRetrieveQuotePageQuoteNum),
						"Quote number ---> 'Quote details' page --> " + strQuoteDetailsQuoteNumber
								+ " and 'Retrive quote' page--> " + strRetrieveQuotePageQuoteNum + " Matched");
				String strIssuedDate = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.QuoteIssuedDate")),
						"Issued Date").getText();
				Reporter.log("Quote details page --> Issued date --> " + strIssuedDate);

				String strExpiringDate = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.QuoteExpiringDate")),
						"Expiring Date").getText();
				Reporter.log("Quote details page --> Expiring dtae --> " + strExpiringDate);
				String strShippingAddress = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.ShippingAddress")),
						"Shipping Address").getText();
				Reporter.log("Quote details page --> Shipping Address --> " + strShippingAddress);

				String strBillingAddress = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.BillingAddress")),
						"Billing Address").getText();
				Reporter.log("Quote details page --> Billing Address --> " + strBillingAddress);

				Reporter.log("Quote details page --> Order summery details...");

				String strItemTotal = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("QuotedetailsPage.OrderSummery.ItemTotal")),
								"Item total")
						.getText();
				Reporter.log("Quote details page --> Order summery --> Item total --> " + strItemTotal);

				String strSubTotal = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.OrderSummery.SubTotal")),
						"Subtotal").getText();
				Reporter.log("Quote details page --> Order summery --> Subtotal --> " + strSubTotal);
				String strShipping = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.OrderSummery.Shipping")),
						"Shipping").getText();
				Reporter.log("Quote details page --> Order summery --> Shipping--> " + strShipping);
				String strEstimatedTax = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("QuotedetailsPage.OrderSummery.EstimatedTax")),
								"Estimated tax")
						.getText();
				Reporter.log("Quote details page --> Order summery --> Estimated tax --> " + strEstimatedTax);
				String strSummeryTotal = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.OrderSummery.Total")),
						"Total").getText();
				Reporter.log("Quote details page --> Order summery --> Total --> " + strSummeryTotal);

				List<WebElement> ItemDetailsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Quoteretrivepage.ItemDetails.ItemGrid")));
				int ItemDetailsTileListCount = ItemDetailsTileList.size();

				for (int i = 1; i <= ItemDetailsTileListCount; i++) {
					Reporter.log("Product --> '" + i + "' details ....");
					String strTileXpath = PropertyLoader.getInstance()
							.getProperty("Quoteretrivepage.ItemDetails.ItemGrid") + "[" + i + "]";
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strTileXpath));
					String strItemName = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(strTileXpath + PropertyLoader.getInstance()
									.getProperty("Quoteretrivepage.ItemDetails.ItemGrid.ItemName")),
							"Item name").getText();
					Reporter.log("Quote details page -->Item details --> Item name --> " + strItemName);

					String strItemKey = CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(strTileXpath + PropertyLoader.getInstance()
											.getProperty("Quoteretrivepage.ItemDetails.ItemGrid.ItemKey")),
									"Item key")
							.getText();
					Reporter.log("Quote details page -->Item details --> Item key --> " + strItemKey);
					String strItemQty = CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(strTileXpath + PropertyLoader.getInstance()
											.getProperty("Quoteretrivepage.ItemDetails.ItemGrid.ItemQty")),
									"Item name")
							.getText();
					Reporter.log("Quote details page -->Item details --> Item qty --> " + strItemQty);
					String strItemPrice = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(strTileXpath + PropertyLoader.getInstance()
									.getProperty("Quoteretrivepage.ItemDetails.ItemGrid.ItemPrice")),
							"Item price").getText();
					Reporter.log("Quote details page -->Item details --> Item price --> " + strItemPrice);
					String strTotal = CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(strTileXpath + PropertyLoader.getInstance()
											.getProperty("Quoteretrivepage.ItemDetails.ItemGrid.Total")),
									"Total")
							.getText();
					Reporter.log("Quote details page -->Item details --> Total --> " + strTotal);
					String strDeliveryInfo = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(strTileXpath + PropertyLoader.getInstance()
									.getProperty("Quoteretrivepage.ItemDetails.ItemGrid.DeliveryInfo")),
							"Delivery info").getText();
					Reporter.log("Quote details page -->Item details --> Delivery info--> " + strDeliveryInfo);
					Reporter.log(" ");

				}
				CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();

			}

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			Thread.sleep(1000);

			Reporter.log("Verifying Payment Methods for " + paymentType);

			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			// boolean isMainCVCExist =
			// CommonMethods.waitTillElementIsVisible(driver,
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
			// 1);
			//
			// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
			// By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));
			// Thread.sleep(2000);
			//
			// boolean isAddCardSectionExist =
			// CommonMethods.waitTillElementIsVisible(driver,
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// System.out.println("isAddCardCardExist => " +
			// isAddCardSectionExist);
			// String inputRandomCardNoWithType =
			// PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
			//
			// if (isAddCardSectionExist) {
			//
			// CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true,
			// true, true, paymentType,
			// inputRandomCardNoWithType, cardHolderName, addressLine1,
			// addressLine2, CVV, month, year,
			// strZipCode);
			// } else if (!isAddCardSectionExist && !isMainCVCExist) {
			// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
			// CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true,
			// true, true, paymentType,
			// inputRandomCardNoWithType, cardHolderName, addressLine1,
			// addressLine2, CVV, month, year,
			// strZipCode);
			// }

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  orderWithFreightCarrier(int iTestCaseRow) {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA, "");
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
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
			Thread.sleep(3000);
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			Thread.sleep(1000);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			CompleteOrderAction.freightCarrierChange(subTCList, objSA);

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}
			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();
			Thread.sleep(1000);

		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  orderWithFreightCarrier_N24(int iTestCaseRow) {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			@SuppressWarnings("unused")
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1, strTestCase, subTCList, objSA, "");
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Thread.sleep(2000);
				boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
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
			Thread.sleep(3000);
			Reporter.log("Verifying Address as " + addressType);
			// CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			Thread.sleep(1000);
			// CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			CompleteOrderAction.freightCarrierChange(subTCList, objSA);

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}
			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();
			Thread.sleep(1000);

		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  addMuiltpleShippingAddresses(int iTestCaseRow) {

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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
			Thread.sleep(1000);

		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  AddToCartUpdateQuantityAtViewCart(int iTestCaseRow) {
		System.out.println("TT Pan .. In Update code=> ");

		String strTestCase;
		int loopCount = 1;
		// ArrayList<String> subTCList = new ArrayList<String>();

		// SoftAssert objSA = new SoftAssert();
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartAction.viewCartUpdateQuantity();

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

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
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}

			Thread.sleep(1000);

		} catch (Throwable e) {
			Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();
			Reporter.log("Failure cause : Unable to place Order");
			Log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public  static void  AddToCartUpdateQuantityAtViewCart_N24(int iTestCaseRow) {
		System.out.println("TT Pan .. In Update code=> ");

		int loopCount = 1;
		// ArrayList<String> subTCList = new ArrayList<String>();

		// SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			@SuppressWarnings("unused")
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

				ViewCartAction.viewCartUpdateQuantity();

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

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

			Thread.sleep(1000);

		} catch (Throwable e) {
			Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();
			Reporter.log("Failure cause : Unable to place Order");
			Log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public static  String itemKeyByDiscountLabelType(String itemType) {
		String itemKey = "";
		switch (itemType) {
		case "CLEARANCE":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("ClearanceItemList");
			itemKey = CommonMethods.getInputClearanceItemDataString();
			return itemKey;

		case "PROMOTIONAL":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("PromotionalItemList");
			itemKey = CommonMethods.getInputPromotionalItemDataString();
			return itemKey;

		case "FIXEDFREIGHT":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("FixedFreighttemList");
			itemKey = CommonMethods.getInputFixedFreightDataString();
			return itemKey;

		case "FREEFREIGHT":
			itemKey = "";
			return itemKey;

		case "SPECIAL":
			itemKey = "";
			return itemKey;

		case "PRICEBREAK":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("PricebreakItemList");
			itemKey = CommonMethods.getInputPriceBreakItemDataString();
			return itemKey;

		case "WARRANTY":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("WarrantyItemList");
			itemKey = CommonMethods.getInputWarrantyItemDataString();
			return itemKey;

		case "ADDON":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("AddonItemList");
			itemKey = CommonMethods.getInputAddOnsItemDataString();
			return itemKey;

		case "PACKAGE":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("PackageItemList");
			itemKey = CommonMethods.getInputPackageItemDataString();
			return itemKey;

		case "ASSEMBLED":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("AssembledItemList");
			itemKey = CommonMethods.getInputAssembledItemDataString();
			return itemKey;

		}
		return itemKey;
	}

	public static  String itemKeyByProductType(String productType) {
		String itemKey = "";
		switch (productType) {
		case "UPS":
			itemKey = CommonMethods.getInputDataStringDifferentItem();

			return itemKey;

		case "NONCANCELLABLE":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("NonCancellableItemList");
			itemKey = CommonMethods.getInputNonCancellableItemDataString();
			return itemKey;

		case "NONRETURNABLE":
			// itemKey = PropertyLoader.getInstance().getProperty("");
			itemKey = CommonMethods.getInputNonCancellableItemDataString();
			return itemKey;

		case "NONCANCELLABLENONRETURNABLE":
			// itemKey = "";
			itemKey = CommonMethods.getInputNonCancellableNonReturnableItemDataString();
			return itemKey;

		case "LTL":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("LTLItemList");
			itemKey = CommonMethods.getInputLTLItemDataString();
			return itemKey;
		case "CANCELLABLECUSTOMCUT":
			itemKey = PropertyLoader.getInstance().getProperty("CancellableCustomCutItemList");
			return itemKey;

		case "CUSTOMCUT":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("CustomCutItemList");
			itemKey = CommonMethods.getInputCustomCutItemDataString();
			return itemKey;

		case "CUSTOMIZE":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("CustomizeItemList");
			itemKey = CommonMethods.getInputCustomizeItemDataString();
			return itemKey;

		case "AUTOREORDER":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("AutoreorderList");
			itemKey = CommonMethods.getInputAutoReorderItemDataString();
			return itemKey;

		case "CONSUMABLE":
			// itemKey =
			// PropertyLoader.getInstance().getProperty("ConsumableItemList");
			itemKey = CommonMethods.getInputConsumableItemDataString();
			return itemKey;
		}
		return itemKey;
	}

	public  static void  quoteCreationWithAdditionalCharges(int iTestCaseRow, String strTestCase, String strItemKeyList,
			String addressType, String paymentType, String strZipcode, ArrayList<String> subTCList, SoftAssert objSA)
			throws Throwable {
		int loopCount = 1;
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);
		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetAsDefaultAddress));

		String AdditionalChargesList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantQuoteCreation_N24.Col_AdditinalChargesType_PROD_USA);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			AdditionalChargesList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_AdditinalChargesType_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			AdditionalChargesList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_AdditinalChargesType_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			AdditionalChargesList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_AdditinalChargesType_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			AdditionalChargesList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_AdditinalChargesType_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			AdditionalChargesList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_AdditinalChargesType_PROD_CANADA);
		}
		// String AdditionalChargesList = PropertyLoader.getInstance()
		// .getProperty("QuotePlacementPage.AdditionalChargesType");
		// String ItemKeyList =
		// PropertyLoader.getInstance().getProperty("AdditionalChargesItemKey");
		String[] AdditionalCharges = {};
		ArrayList<Integer> quoteNumberList = new ArrayList<>();
		AdditionalCharges = AdditionalChargesList.split(",");
		for (int i = 0; i < AdditionalCharges.length; i++) {

			SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1, strTestCase, subTCList, objSA);
			Thread.sleep(5000);

			ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			// CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension, "",
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _12June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("QuotePlacementPage.AdditionalChargesGrid"),
					50);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.AdditionalChargesGrid")));
			List<WebElement> additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.AdditionalChargesList")));
			String AdditionalChrgAmt = CompleteOrderPage.get_QuotePlacementPageAdditionalChgAmt(i + 3).getText();
			additionalChargesList.get(i + 1).click();
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesGrid"),
					30);
			boolean isAdditionalChargesGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesGrid")));
			while (!isAdditionalChargesGridPresent && loopCount <= 6)
				if (!isAdditionalChargesGridPresent) {
					additionalChargesList.get(i + 1).click();

					isAdditionalChargesGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesGrid")));

					loopCount++;
				}
			subTCList.add("'Quote placement page'=>'Quote summery Additinal charges grid present Status=> "
					+ isAdditionalChargesGridPresent);
			objSA.assertTrue(isAdditionalChargesGridPresent,
					"'Quote placement page'=>'Quote summery Additinal charges grid present");
			String quoteSummeryAdditionalChrgAmt = CompleteOrderPage
					.get_QuotePlacementPageQuoteSummeryAdditionalChgAmt().getText();
			objSA.assertTrue(AdditionalChrgAmt.equals(quoteSummeryAdditionalChrgAmt),
					"'Additional charges Amount'=>'Quote summery' &'additional charges section'match");
			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);
			Reporter.log("<======For Additional charges====> " + "'" + AdditionalCharges[i] + "'"
					+ " quote placed sucessfully===>");
			String strQuoteNumber = getInstance().getDriver()
					.findElement(
							By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
					.getText();

			int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);
			quoteNumberList.add(quoteConfmtonpageQuoteNo);
			HomePage.click_GlobalLogo();

		}
		verifyQuickAccessViewQuotesLinkAndQuoteNumber(subTCList, objSA, quoteNumberList);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public  static void  quoteCreationToOrderWithDiscountItems(int iTestCaseRow, String strTestCase,
			String strDiscountTypeList, String addressType, String paymentType, String strZipcode,
			ArrayList<String> subTCList, SoftAssert objSA) throws Throwable {
		String strDiscountType = "";
		// String strDiscountTypeList =
		// PropertyLoader.getInstance().getProperty("DiscountTypeList");

		ArrayList<String> orderNumberList = new ArrayList<String>();
		String[] discountTypeArray = {};

		discountTypeArray = strDiscountTypeList.split(",");
		for (int i = 0; i < discountTypeArray.length; i++) {
			strDiscountType = discountTypeArray[i];
			Reporter.log("-------------------------------------> START");
			Reporter.log("====*****===='Create quote & place order=> " + strDiscountType + " item Payment type=>'"
					+ paymentType + "'====*****====");
			System.out.println(
					"'Create quote & place order=> '" + strDiscountType + "' item Payment type=>'Open credit'");
			String ItemKeyList = itemKeyByDiscountLabelType(strDiscountType);

			SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1, strTestCase, subTCList, objSA,
					strDiscountType);
			// Thread.sleep(5000);
			// *************sandy changes for thread.sleep
			 WebDriverWait wait = new WebDriverWait(getInstance().getDriver(),
			 Duration.ofSeconds(25));
			 wait.until(ExpectedConditions.presenceOfElementLocated(
			 By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName"))));
			CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemName")), 50);
			String strItemname = ViewCartPage.get_ShoppingCartItemName().getText();
			String strItemkey = ViewCartPage.get_ShoppingCartItemKey().getText();
			String strItemqty = ViewCartPage.get_ShoppingCartItemQty().getText();
			String strItemprice = ViewCartPage.get_ShoppingCartItemPrice().getText();

			String strItemdeliverymsg = ViewCartPage.get_ShoppingCartEstimateDeliveryMsg().getText();

			ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			int quoteNumber = CompleteOrderAction.ClickonTermsAndGetQuoteButton(addressType, strTestCase, paymentType,
					iTestCaseRow, subTCList, objSA, strItemname, strItemkey, strItemqty, strItemprice, strZipcode,
					strItemdeliverymsg, strDiscountType);
			CompleteOrderAction.quoteCreationOrderLogic(subTCList, objSA, strTestCase, iTestCaseRow, paymentType,
					strZipcode, strDiscountType, quoteNumber);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());
		}

		System.out.println("orderNumberList---> " + orderNumberList);

		ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public  static void  quoteCreationAddtionalChargesFlow(int iTestCaseRow) {

		String strTestCase;

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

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
				quoteCreationWithAdditionalCharges(iTestCaseRow, strTestCase, ItemKeyList, addressType, paymentType,
						zipcode, subTCList, objSA);

			}

		} catch (Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreationAddtionalChargesFlow_N24(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

			}
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_PaymentType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();
				quoteCreationWithAdditionalCharges(iTestCaseRow, strTestCase, strItemKeyList, addressType, paymentType,
						strZipcode, subTCList, objSA);

			}

		} catch (

		Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteToOrderDiscountItemsFlow(int iTestCaseRow) {

		String strTestCase;

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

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
				quoteCreationToOrderWithDiscountItems(iTestCaseRow, strTestCase, "", addressType, paymentType, zipcode,
						subTCList, objSA);

			}

		} catch (

		Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteToOrderDiscountItemsFlow_N24(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);

			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			String strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_ProductType_Combination_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_ProductType_Combination_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_ProductType_Combination_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_ProductType_Combination_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);
				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_ProductType_Combination_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);
				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_ProductType_Combination_PROD_CANADA);

			}
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_PaymentType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();
				quoteCreationToOrderWithDiscountItems(iTestCaseRow, strTestCase, strDiscountTypeList, addressType,
						paymentType, strZipcode, subTCList, objSA);

			}

		} catch (

		Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderGuestUser(int iTestCaseRow) throws Throwable {
		String username = "";
		String password = "";
		int loopCount = 1;
		SoftAssert objSA = new SoftAssert();
		String selectCustomerType;
		String strRandom = CommonMethods.getMixedRandomString(4);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
		// String strhomePageTitle = "";
		boolean isTCContainsRepeatGuestUser = strTestCase.toLowerCase().contains("RepeatGuest".toLowerCase());
		ArrayList<String> orderNumberList = new ArrayList<String>();
		if (!ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSUSBU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);

		} else if (ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))
				&& !isTCContainsRepeatGuestUser) {

			username = "TestAuto" + strRandom + "MSCABU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);

		} else if (!ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSUSCU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);

		} else if (ConstantMain.Is_CA_Locale && isTCContainsRepeatGuestUser) {

			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);

		} else if (!ConstantMain.Is_CA_Locale && isTCContainsRepeatGuestUser) {

			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
		} else {
			username = "TestAuto" + strRandom + "MSCACU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
		}

		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

		if (strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype"))) {
			selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype");
		} else {
			selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerCustomertype");
		}

		String ItemKeyList = CommonMethods.getInputDataString();

		SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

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
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		LoginAtCheckoutPage.enter_GustUserEmailId(username);

		String customerTypeListBox = PropertyLoader.getInstance().getProperty("NewguestUser.CustomertypeField");

		String customerTypePreElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPre");
		String customerTypePostElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPost");

		if (!isTCContainsRepeatGuestUser) {
			CreateNewUserAccountAction.Select_CustomerType(customerTypeListBox, customerTypePreElementItem,
					customerTypePostElementItem, selectCustomerType);

			// if (selectCustomerType.equalsIgnoreCase("Business")) {
			// ** Ui changes industry type list box remove

			// String selectIndustryType = "Apparel";
			//
			// String industryListBox =
			// PropertyLoader.getInstance().getProperty("NewguestUser.IndustrytypeField");
			//
			// String industryPreElementItem = PropertyLoader.getInstance()
			// .getProperty("NewguestUser.IndustrytypeListPre");
			// String industryPostElementItem = PropertyLoader.getInstance()
			// .getProperty("NewguestUser.IndustrytypeListPost");
			//
			// CreateNewUserAccountAction.Select_IndustryType(industryListBox,
			// industryPreElementItem,
			// industryPostElementItem, selectIndustryType);

			LoginAtCheckoutPage.click_ContinueAsGuestButton();

		} else {

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("NewguestUser.RepeatGuest.ValidationMsgAtCheckoutXpath"),
					20);

			String strRepeatGuestValidationMsg = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("NewguestUser.RepeatGuest.ValidationMsgAtCheckoutXpath")),
							"")
					.getText();

			Reporter.log("Repeat guest user validation Msg at checkout--> " + strRepeatGuestValidationMsg);
			boolean isLookLikeYouShopWIthUsValidationMsgPresent = strRepeatGuestValidationMsg.trim().equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("NewguestUser.RepeatGuest.ValidationMsgAtCheckout"));

			objSA.assertTrue(isLookLikeYouShopWIthUsValidationMsgPresent,
					"'Repeat guest user'-> Checkout ->Validation msg present");

			LoginAtCheckoutPage.click_NothanksContinueToGuestCheckoutButton();

		}
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Reporter.log("Executed 'Log In' with Username => " + username + "/ Passwrod  => " + password);

		// ConstantMain.IS_BUSINESSUSER = CommonMethods.isBusinessUser();
		// Reporter.log("IS BUSINESSUSER => " +
		// String.valueOf(ConstantMain.IS_BUSINESSUSER).toUpperCase());

		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		if (!isTCContainsRepeatGuestUser) {
			OrderConformationPage.enter_guestuserPassword(password);
			OrderConformationPage.enter_guestuserReEnterPassword(password);
			if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.GuestUser.SaveCCForFutureUseCheckbox")))) {
				OrderConformationPage.checkBox_GuestUserSetCCForFutureUse();
			}

			OrderConformationPage.click_CreateAccount();

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
					20);

			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				objSA.assertTrue(false, "Newly created account=> 'Account management page' display");
			}
			// Thread.sleep(500);
			// LoginGecWebPage.hover_LoginMyAccountCommonButton();
			// Thread.sleep(500);
			// LoginGecWebPage.click_SignoutButton();

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
			LoginGecWebPage.hover_LoginMyAccountCommonButton();
			Thread.sleep(3000);
			LoginGecWebPage.click_SignoutButton();
			// ******Many times home page visible instead login page
			Thread.sleep(1000);
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();

			// *******
			Reporter.log("Login to Site...");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 20);

			LoginGecWebAction.enterUserCredentialsAndSignIn(username, password);

			// if (!ConstantMain.Is_CA_Locale) {
			// strhomePageTitle =
			// PropertyLoader.getInstance().getProperty("homePageTitle");
			// } else {
			// strhomePageTitle =
			// PropertyLoader.getInstance().getProperty("CAhomePageTitle");
			// }

			if (HomePageAction.isHomePagePresent()) {
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
			}
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
					30);
			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				objSA.assertTrue(false, "Newly created account Login => 'Account management page' display");
			}
			LoginGecWebPage.hover_LoginMyAccountCommonButton();
			LoginGecWebPage.click_SignoutButton();

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		}

		objSA.assertAll();
	}

	public  static void  placeOrderGuestUser_N24(int iTestCaseRow) throws Throwable {
		String username = "";
		String password = "";
		int loopCount = 1;
		SoftAssert objSA = new SoftAssert();
		String selectCustomerType;
		String strRandom = CommonMethods.getMixedRandomString(4);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);

		boolean isTCContainsRepeatGuestUser = strTestCase.toLowerCase().contains("RepeatGuest".toLowerCase());
		boolean isTCContainsPassReqValidations = strTestCase.toLowerCase()
				.contains("PasswordReqValidations".toLowerCase());
		ArrayList<String> orderNumberList = new ArrayList<String>();

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSUSBU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))
				&& !isTCContainsRepeatGuestUser) {

			username = "TestAuto" + strRandom + "MSCABU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSUSCU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSCACU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSUSBUQA@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))
				&& !isTCContainsRepeatGuestUser) {

			username = "TestAuto" + strRandom + "MSCABUQA@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSUSCUQA@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSCACUQA@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSUSBUPROD@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))
				&& !isTCContainsRepeatGuestUser) {

			username = "TestAuto" + strRandom + "MSCABUPROD@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSUSCUPROD@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerAccount"))
				&& !isTCContainsRepeatGuestUser) {
			username = "TestAuto" + strRandom + "MSCACUPROD@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale && isTCContainsRepeatGuestUser) {

			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale && isTCContainsRepeatGuestUser) {

			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale && isTCContainsRepeatGuestUser) {

			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale && isTCContainsRepeatGuestUser) {

			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale && isTCContainsRepeatGuestUser) {

			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && !ConstantMain.Is_CA_Locale && isTCContainsRepeatGuestUser) {

			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
		}

		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

		if (strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype"))) {
			selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype");
		} else {
			selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerCustomertype");
		}

		String ItemKeyList = CommonMethods.getInputDataString();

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
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		LoginAtCheckoutPage.enter_GustUserEmailId(username);

		String customerTypeListBox = PropertyLoader.getInstance().getProperty("NewguestUser.CustomertypeField");

		String customerTypePreElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPre");
		String customerTypePostElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPost");

		if (!isTCContainsRepeatGuestUser) {
			CreateNewUserAccountAction.Select_CustomerType(customerTypeListBox, customerTypePreElementItem,
					customerTypePostElementItem, selectCustomerType);

			LoginAtCheckoutPage.click_ContinueAsGuestButton();

		} else {

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("NewguestUser.RepeatGuest.ValidationMsgAtCheckoutXpath"),
					20);

			String strRepeatGuestValidationMsg = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("NewguestUser.RepeatGuest.ValidationMsgAtCheckoutXpath")),
							"")
					.getText();

			Reporter.log("Repeat guest user validation Msg at checkout--> " + strRepeatGuestValidationMsg);
			boolean isLookLikeYouShopWIthUsValidationMsgPresent = strRepeatGuestValidationMsg.trim().equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("NewguestUser.RepeatGuest.ValidationMsgAtCheckout"));

			objSA.assertTrue(isLookLikeYouShopWIthUsValidationMsgPresent,
					"'Repeat guest user'-> Checkout ->Validation msg present");

			LoginAtCheckoutPage.click_NothanksContinueToGuestCheckoutButton();

		}
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		// ConstantMain.IS_BUSINESSUSER = CommonMethods.isBusinessUser();
		// Reporter.log("IS BUSINESSUSER => " +
		// String.valueOf(ConstantMain.IS_BUSINESSUSER).toUpperCase());

		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
		if (isTCContainsPassReqValidations) {
			password = OrderConformationAction.validateGuestUserCreatePasswordReqValidations(iTestCaseRow, strTestCase,
					objSA);
		} else if (!isTCContainsRepeatGuestUser) {
			OrderConformationPage.enter_guestuserPassword(password);
			OrderConformationPage.enter_guestuserReEnterPassword(password);
			if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.GuestUser.SaveCCForFutureUseCheckbox")))) {
				OrderConformationPage.checkBox_GuestUserSetCCForFutureUse();
			}
		}
		if (!isTCContainsRepeatGuestUser) {
			OrderConformationPage.click_CreateAccount();

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
					20);

			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				objSA.assertTrue(false, "Newly created account=> 'Account management page' display");
			}
			// Thread.sleep(500);
			// LoginGecWebPage.hover_LoginMyAccountCommonButton();
			// Thread.sleep(500);
			// LoginGecWebPage.click_SignoutButton();

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
			LoginGecWebPage.hover_LoginMyAccountCommonButton();
			Thread.sleep(3000);
			LoginGecWebPage.click_SignoutButton();
			// ******Many times home page visible instead login page
			Thread.sleep(1000);
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();

			// *******
			Reporter.log("Login to Site...");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 20);

			LoginGecWebAction.enterUserCredentialsAndSignIn(username, password);

			// if (!ConstantMain.Is_CA_Locale) {
			// strhomePageTitle =
			// PropertyLoader.getInstance().getProperty("homePageTitle");
			// } else {
			// strhomePageTitle =
			// PropertyLoader.getInstance().getProperty("CAhomePageTitle");
			// }

			if (HomePageAction.isHomePagePresent()) {
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
			}
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"),
					30);
			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				objSA.assertTrue(false, "Newly created account Login => 'Account management page' display");
			}
			LoginGecWebPage.hover_LoginMyAccountCommonButton();
			LoginGecWebPage.click_SignoutButton();

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);
		}
		objSA.assertAll();
	}

	public  static void  existingUserGuestCheckoutValidations(int iTestCaseRow) throws Throwable {
		String username = "";

		int loopCount = 1;
		SoftAssert objSA = new SoftAssert();
		String selectCustomerType;
		boolean isCompleteorederpageCartSummeryDisplayed = false;
		boolean isExistingUserValidationMsgPresent = false;
		String strExistingUserValidationMsg = "";

		if (!ConstantMain.Is_CA_Locale) {

			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);

		} else {
			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);

		}

		String ItemKeyList = CommonMethods.getInputDataString();

		SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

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
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		String customerTypeListBox = PropertyLoader.getInstance().getProperty("NewguestUser.CustomertypeField");

		String customerTypePreElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPre");
		String customerTypePostElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPost");

		selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype");

		Reporter.log("Existing user--> " + username + " Select customer type--> " + selectCustomerType);
		CreateNewUserAccountAction.Select_CustomerType(customerTypeListBox, customerTypePreElementItem,
				customerTypePostElementItem, selectCustomerType);

		LoginAtCheckoutPage.enter_GustUserEmailId(username);

		isExistingUserValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg"),
				20);
		strExistingUserValidationMsg = CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg")),
						"")
				.getText();

		objSA.assertTrue(isExistingUserValidationMsgPresent,
				"Existing user-> New customer section-> Enter email id-> Existing user validation msg displayed");
		Reporter.log("Existing user-> New customer section-> Enter email id-> Validation msg at web-> "
				+ strExistingUserValidationMsg);
		LoginAtCheckoutPage.click_ContinueAsGuestButton();

		isCompleteorederpageCartSummeryDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummeryGrid"), 10);

		objSA.assertFalse(isCompleteorederpageCartSummeryDisplayed, "Existing user-> " + username
				+ "-> Selecting customer type => " + selectCustomerType + " 'order details page' displayed");

		if (isCompleteorederpageCartSummeryDisplayed) {
			getInstance().getDriver().navigate().back();
			LoginAtCheckoutPage.enter_GustUserEmailId(username);

			isExistingUserValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg"),
					20);
			strExistingUserValidationMsg = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg")),
							"")
					.getText();

			objSA.assertTrue(isExistingUserValidationMsgPresent,
					"Existing user-> New customer section-> Enter email id-> Existing user validation msg displayed");
			Reporter.log("Existing user-> New customer section-> Enter email id-> Validation msg at web-> "
					+ strExistingUserValidationMsg);
		}

		selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerCustomertype");

		Reporter.log("Existing user--> " + username + " Select customer type--> " + selectCustomerType);
		CreateNewUserAccountAction.Select_CustomerType(customerTypeListBox, customerTypePreElementItem,
				customerTypePostElementItem, selectCustomerType);

		LoginAtCheckoutPage.enter_GustUserEmailId(username);

		isExistingUserValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg"),
				20);

		strExistingUserValidationMsg = CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg")),
						"")
				.getText();

		objSA.assertTrue(isExistingUserValidationMsgPresent,
				"Existing user-> New customer section-> Enter email id-> Existing user validation msg displayed");
		Reporter.log("Existing user-> New customer section-> Enter email id-> Validation msg at web-> "
				+ strExistingUserValidationMsg);

		LoginAtCheckoutPage.click_ContinueAsGuestButton();

		isCompleteorederpageCartSummeryDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummeryGrid"), 20);

		objSA.assertFalse(isCompleteorederpageCartSummeryDisplayed, "Existing user-> " + username
				+ "-> Selecting customer type => " + selectCustomerType + " 'order details page' displayed");

		objSA.assertAll();
	}

	public  static void  existingUserGuestCheckoutValidations_N24(int iTestCaseRow) throws Throwable {

		int loopCount = 1;
		SoftAssert objSA = new SoftAssert();
		String selectCustomerType;
		boolean isCompleteorederpageCartSummeryDisplayed = false;
		boolean isExistingUserValidationMsgPresent = false;
		String strExistingUserValidationMsg = "";
		String strUsername = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
		;

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
		}

		String ItemKeyList = CommonMethods.getInputDataString();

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
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		String customerTypeListBox = PropertyLoader.getInstance().getProperty("NewguestUser.CustomertypeField");

		String customerTypePreElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPre");
		String customerTypePostElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPost");

		selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype");

		Reporter.log("Existing user--> " + strUsername + " Select customer type--> " + selectCustomerType);
		CreateNewUserAccountAction.Select_CustomerType(customerTypeListBox, customerTypePreElementItem,
				customerTypePostElementItem, selectCustomerType);

		LoginAtCheckoutPage.enter_GustUserEmailId(strUsername);

		isExistingUserValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg"),
				20);
		strExistingUserValidationMsg = CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg")),
						"")
				.getText();

		objSA.assertTrue(isExistingUserValidationMsgPresent,
				"Existing user-> New customer section-> Enter email id-> Existing user validation msg displayed");
		Reporter.log("Existing user-> New customer section-> Enter email id-> Validation msg at web-> "
				+ strExistingUserValidationMsg);
		LoginAtCheckoutPage.click_ContinueAsGuestButton();

		isCompleteorederpageCartSummeryDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummeryGrid"), 10);

		objSA.assertFalse(isCompleteorederpageCartSummeryDisplayed, "Existing user-> " + strUsername
				+ "-> Selecting customer type => " + selectCustomerType + " 'order details page' displayed");

		if (isCompleteorederpageCartSummeryDisplayed) {
			getInstance().getDriver().navigate().back();
			LoginAtCheckoutPage.enter_GustUserEmailId(strUsername);

			isExistingUserValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg"),
					20);
			strExistingUserValidationMsg = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg")),
							"")
					.getText();

			objSA.assertTrue(isExistingUserValidationMsgPresent,
					"Existing user-> New customer section-> Enter email id-> Existing user validation msg displayed");
			Reporter.log("Existing user-> New customer section-> Enter email id-> Validation msg at web-> "
					+ strExistingUserValidationMsg);
		}

		selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerCustomertype");

		Reporter.log("Existing user--> " + strUsername + " Select customer type--> " + selectCustomerType);
		CreateNewUserAccountAction.Select_CustomerType(customerTypeListBox, customerTypePreElementItem,
				customerTypePostElementItem, selectCustomerType);

		LoginAtCheckoutPage.enter_GustUserEmailId(strUsername);

		isExistingUserValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg"),
				20);

		strExistingUserValidationMsg = CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ExistingUser.NewCustomerScetion.EmailIdFieldValidationMsg")),
						"")
				.getText();

		objSA.assertTrue(isExistingUserValidationMsgPresent,
				"Existing user-> New customer section-> Enter email id-> Existing user validation msg displayed");
		Reporter.log("Existing user-> New customer section-> Enter email id-> Validation msg at web-> "
				+ strExistingUserValidationMsg);

		LoginAtCheckoutPage.click_ContinueAsGuestButton();

		isCompleteorederpageCartSummeryDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummeryGrid"), 20);

		objSA.assertFalse(isCompleteorederpageCartSummeryDisplayed, "Existing user-> " + strUsername
				+ "-> Selecting customer type => " + selectCustomerType + " 'order details page' displayed");

		objSA.assertAll();
	}

	public  static void  placeOrderGuestUserGICC(int iTestCaseRow) throws Throwable {
		String username = "";
		String password = "";
		String strRandom = CommonMethods.getMixedRandomString(4);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);
		String strhomePageTitle = "";
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		if (!ConstantMain.Is_CA_Locale) {
			username = "TestAuto" + strRandom + "USBU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			// strhomePageTitle =
			// PropertyLoader.getInstance().getProperty("homePageTitle");
		} else {

			username = "TestAuto" + strRandom + "CABU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			// strhomePageTitle =
			// PropertyLoader.getInstance().getProperty("CAhomePageTitle");
		}
		strhomePageTitle = PropertyLoader.getInstance().getProperty("homePageTitle");
		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

		String selectCustomerType = "Business";

		String ItemKeyList = PropertyLoader.getInstance().getProperty("GICCItemList");

		SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
		ViewCartPage.click_ViewShoppingCartCheckOutButton();

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		LoginAtCheckoutPage.enter_GustUserEmailId(username);

		String customerTypeListBox = PropertyLoader.getInstance().getProperty("NewguestUser.CoustomertypeField");

		String customerTypePreElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CoustomertypeListPre");
		String customerTypePostElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CoustomertypeListPost");

		CreateNewUserAccountAction.Select_CustomerType(customerTypeListBox, customerTypePreElementItem,
				customerTypePostElementItem, selectCustomerType);

		if (selectCustomerType.equalsIgnoreCase("Business")) {
			// ** Ui changes industry type list box remove

			// String selectIndustryType = "Apparel";
			//
			// String industryListBox =
			// PropertyLoader.getInstance().getProperty("NewguestUser.IndustrytypeField");
			//
			// String industryPreElementItem = PropertyLoader.getInstance()
			// .getProperty("NewguestUser.IndustrytypeListPre");
			// String industryPostElementItem = PropertyLoader.getInstance()
			// .getProperty("NewguestUser.IndustrytypeListPost");
			//
			// CreateNewUserAccountAction.Select_IndustryType(industryListBox,
			// industryPreElementItem,
			// industryPostElementItem, selectIndustryType);
			LoginAtCheckoutPage.click_ContinueAsGuestButton();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			Thread.sleep(1000);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			OrderConformationPage.enter_guestuserPassword(password);
			OrderConformationPage.enter_guestuserReEnterPassword(password);
			if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.GuestUser.SaveCCForFutureUseCheckbox")))) {
				CompleteOrderPage.checkBox_SetCCForFutureUse();
			}
			OrderConformationPage.click_CreateAccount();
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"), 2);

			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				Assert.assertTrue(false, "Newly created account=> 'Account management page' display");
			}

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
			LoginGecWebPage.hover_LoginMyAccountCommonButton();

			LoginGecWebPage.click_SignoutButton();
			// ******Many times home page visible instead login page
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			// *******
			Reporter.log("Login to Site...");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 5);

			LoginGecWebAction.enterUserCredentialsAndSignIn(username, password);

			if (getInstance().getDriver().getTitle()
					.equalsIgnoreCase(PropertyLoader.getInstance().getProperty(strhomePageTitle))) {
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
			}
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"), 2);
			if (!(getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
				Assert.assertTrue(false, "Newly created account Login => 'Account management page' display");
			}
			LoginGecWebPage.hover_LoginMyAccountCommonButton();
			LoginGecWebPage.click_SignoutButton();

		}

	}

	public  static void  OrderWithFrieghtCarrierGuestUser(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		String username = "";
		String password = "";
		// String strhomePageTitle = "";
		int loopCount = 1;
		String selectCustomerType;
		String strRandom = CommonMethods.getMixedRandomString(4);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
		ArrayList<String> orderNumberList = new ArrayList<String>();

		if (!ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))) {
			username = "TestAuto" + strRandom + "MSUSBU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);

		} else if (ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount"))) {

			username = "TestAuto" + strRandom + "MSCABU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);

		} else if (!ConstantMain.Is_CA_Locale
				&& strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerAccount"))) {
			username = "TestAuto" + strRandom + "MSUSCU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);

		} else {

			username = "TestAuto" + strRandom + "MSCACU@yahoo.com";
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);

		}

		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);
		if (strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype"))) {
			selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype");
		} else {
			selectCustomerType = PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerCustomertype");
		}

		String ItemKeyList = CommonMethods.getInputDataString();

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
		LoginAtCheckoutPage.enter_GustUserEmailId(username);

		String customerTypeListBox = PropertyLoader.getInstance().getProperty("NewguestUser.CustomertypeField");

		String customerTypePreElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPre");
		String customerTypePostElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPost");

		CreateNewUserAccountAction.Select_CustomerType(customerTypeListBox, customerTypePreElementItem,
				customerTypePostElementItem, selectCustomerType);

		// if (selectCustomerType.equalsIgnoreCase("Business")) {
		// ** Ui changes industry type list box remove

		// String selectIndustryType = "Apparel";
		//
		// String industryListBox =
		// PropertyLoader.getInstance().getProperty("NewguestUser.IndustrytypeField");
		//
		// String industryPreElementItem = PropertyLoader.getInstance()
		// .getProperty("NewguestUser.IndustrytypeListPre");
		// String industryPostElementItem = PropertyLoader.getInstance()
		// .getProperty("NewguestUser.IndustrytypeListPost");
		//
		// CreateNewUserAccountAction.Select_IndustryType(industryListBox,
		// industryPreElementItem,
		// industryPostElementItem, selectIndustryType);

		LoginAtCheckoutPage.click_ContinueAsGuestButton();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Reporter.log("Executed 'Log In' with Username => " + username + "/ Passwrod  => " + password);

		// ConstantMain.IS_BUSINESSUSER = CommonMethods.isBusinessUser();
		// Reporter.log("IS BUSINESSUSER => " +
		// String.valueOf(ConstantMain.IS_BUSINESSUSER).toUpperCase());

		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
		CompleteOrderAction.freightCarrierChange(subTCList, objSA);

		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
		OrderConformationPage.enter_guestuserPassword(password);
		OrderConformationPage.enter_guestuserReEnterPassword(password);
		if (CommonMethods.isElementPresent(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GuestUser.CreateAccountbutton")))) {
			OrderConformationPage.checkBox_GuestUserSetCCForFutureUse();
		}
		OrderConformationPage.click_CreateAccount();
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"), 50);

		if (!(getInstance().getDriver().getTitle()
				.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
			Assert.assertTrue(false, "Newly created account=> 'Account management page' display");
		}
		Thread.sleep(3000);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();
		// ******Many times home page visible instead login page
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		// *******
		Reporter.log("Login to Site...");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 5);

		LoginGecWebAction.enterUserCredentialsAndSignIn(username, password);

		// if (!ConstantMain.Is_CA_Locale) {
		// strhomePageTitle =
		// PropertyLoader.getInstance().getProperty("homePageTitle");
		// } else {
		// strhomePageTitle =
		// PropertyLoader.getInstance().getProperty("CAhomePageTitle");
		// }
		if (HomePageAction.isHomePagePresent()) {
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
		}
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"), 20);
		if (!(getInstance().getDriver().getTitle()
				.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
			Assert.assertTrue(false, "Newly created account Login => 'Account management page' display");
		}
		LoginGecWebPage.hover_LoginMyAccountCommonButton();
		LoginGecWebPage.click_SignoutButton();

		orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

		ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public  static void  OrderWithFrieghtCarrierGuestUser_N24(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		// String strhomePageTitle = "";
		int loopCount = 1;

		String strRandom = CommonMethods.getMixedRandomString(4);
		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		ArrayList<String> orderNumberList = new ArrayList<String>();
		String strBusinessUser = PropertyLoader.getInstance().getProperty("NewguestUser.BusinessAccount");
		String strConsumerUser = PropertyLoader.getInstance().getProperty("NewguestUser.NewguestUser.ConsumerAccount");

		String strEmaillId = "TestAuto" + strRandom + "MSUSBUPROD@yahoo.com";

		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
		String selectCustomerType = strBusinessUser;
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale && strTestCase.contains(strBusinessUser)) {
			strEmaillId = "TestAuto" + strRandom + "MSUSBUUAT@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
			selectCustomerType = strBusinessUser;
		} else if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strConsumerUser)) {
			strEmaillId = "TestAuto" + strRandom + "MSUSCUUAT@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
			selectCustomerType = strConsumerUser;
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strBusinessUser)) {
			strEmaillId = "TestAuto" + strRandom + "MSCABUUAT@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
			selectCustomerType = strBusinessUser;
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strConsumerUser)) {
			strEmaillId = "TestAuto" + strRandom + "MSCACUUAT@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
			selectCustomerType = strConsumerUser;
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strBusinessUser)) {
			strEmaillId = "TestAuto" + strRandom + "MSUSBUQA@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
			selectCustomerType = strBusinessUser;
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strConsumerUser)) {

			strEmaillId = "TestAuto" + strRandom + "MSUSCUQA@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
			selectCustomerType = strConsumerUser;
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strBusinessUser)) {

			strEmaillId = "TestAuto" + strRandom + "MSCABUQA@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
			selectCustomerType = strBusinessUser;
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strConsumerUser)) {

			strEmaillId = "TestAuto" + strRandom + "MSCACUQA@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
			selectCustomerType = strConsumerUser;
		} else if (ConstantMain.Is_PROD_Environment && !ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strConsumerUser)) {

			strEmaillId = "TestAuto" + strRandom + "MSUSCUPROD@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			selectCustomerType = strConsumerUser;
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strBusinessUser)) {

			strEmaillId = "TestAuto" + strRandom + "MSCABUPROD@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
			selectCustomerType = strBusinessUser;
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale
				&& strTestCase.contains(strConsumerUser)) {
			strEmaillId = "TestAuto" + strRandom + "MSCACUPROD@yahoo.com";
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
			selectCustomerType = strConsumerUser;
		}
		String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
		// if
		// (strTestCase.contains(PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype")))
		// {
		// selectCustomerType =
		// PropertyLoader.getInstance().getProperty("NewguestUser.BusinessCustomertype");
		// } else {
		// selectCustomerType =
		// PropertyLoader.getInstance().getProperty("NewguestUser.ConsumerCustomertype");
		// }

		String ItemKeyList = CommonMethods.getInputDataString();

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
		LoginAtCheckoutPage.enter_GustUserEmailId(strEmaillId);

		String customerTypeListBox = PropertyLoader.getInstance().getProperty("NewguestUser.CustomertypeField");

		String customerTypePreElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPre");
		String customerTypePostElementItem = PropertyLoader.getInstance()
				.getProperty("NewguestUser.CustomertypeListPost");

		CreateNewUserAccountAction.Select_CustomerType(customerTypeListBox, customerTypePreElementItem,
				customerTypePostElementItem, selectCustomerType);

		// if (selectCustomerType.equalsIgnoreCase("Business")) {
		// ** Ui changes industry type list box remove

		// String selectIndustryType = "Apparel";
		//
		// String industryListBox =
		// PropertyLoader.getInstance().getProperty("NewguestUser.IndustrytypeField");
		//
		// String industryPreElementItem = PropertyLoader.getInstance()
		// .getProperty("NewguestUser.IndustrytypeListPre");
		// String industryPostElementItem = PropertyLoader.getInstance()
		// .getProperty("NewguestUser.IndustrytypeListPost");
		//
		// CreateNewUserAccountAction.Select_IndustryType(industryListBox,
		// industryPreElementItem,
		// industryPostElementItem, selectIndustryType);

		LoginAtCheckoutPage.click_ContinueAsGuestButton();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Reporter.log("Executed 'Log In' with Username => " + strEmaillId + "/ Passwrod  => " + strPassword);

		// ConstantMain.IS_BUSINESSUSER = CommonMethods.isBusinessUser();
		// Reporter.log("IS BUSINESSUSER => " +
		// String.valueOf(ConstantMain.IS_BUSINESSUSER).toUpperCase());

		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType_NS24(iTestCaseRow, addressType, false, false);

		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod_NS24(iTestCaseRow, paymentType, true, false, false);
		CompleteOrderAction.freightCarrierChange(subTCList, objSA);

		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
		OrderConformationPage.enter_guestuserPassword(strPassword);
		OrderConformationPage.enter_guestuserReEnterPassword(strPassword);
		if (CommonMethods.isElementPresent(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GuestUser.CreateAccountbutton")))) {
			OrderConformationPage.checkBox_GuestUserSetCCForFutureUse();
		}
		OrderConformationPage.click_CreateAccount();
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"), 50);

		if (!(getInstance().getDriver().getTitle()
				.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
			Assert.assertTrue(false, "Newly created account=> 'Account management page' display");
		}
		Thread.sleep(3000);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();
		// ******Many times home page visible instead login page
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		// *******
		Reporter.log("Login to Site...");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 5);

		LoginGecWebAction.enterUserCredentialsAndSignIn(strEmaillId, strPassword);

		// if (!ConstantMain.Is_CA_Locale) {
		// strhomePageTitle =
		// PropertyLoader.getInstance().getProperty("homePageTitle");
		// } else {
		// strhomePageTitle =
		// PropertyLoader.getInstance().getProperty("CAhomePageTitle");
		// }
		if (HomePageAction.isHomePagePresent()) {
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
		}
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagementpage.AccountHolderName"), 20);
		if (!(getInstance().getDriver().getTitle()
				.equals(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle")))) {
			Assert.assertTrue(false, "Newly created account Login => 'Account management page' display");
		}
		LoginGecWebPage.hover_LoginMyAccountCommonButton();
		LoginGecWebPage.click_SignoutButton();

		orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

		ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public  static void  placeOrderWithGICC(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);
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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = (PropertyLoader.getInstance().getProperty("GICCItemList"));

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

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

	public  static void  contractPriceNew(int iTestCaseRow) throws Throwable {

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			// Thread.sleep(5000);
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  contractPrice(int iTestCaseRow, String sTestCaseName) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		while (iTestCaseRow >= 1) {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

			if (strTestCase.toLowerCase().contains(sTestCaseName.toLowerCase())) {
				System.out.println("The strTestCaseType is " + strTestCase);
				Reporter.log("The strTestCaseType is " + strTestCase);

				String strTestType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseType);
				String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
				String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
				// String discount = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantLoginAtCheckout.Col_Discount);
				@SuppressWarnings("unused")
				String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
				String searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);

				if (!ConstantMain.Is_CA_Locale) {
					searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);
					userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
					zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);

				} else {
					searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA_CA);
					userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
					password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
					zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);

				}

				Reporter.log("Verifying 'Price Contract' for " + strTestType);

				// String ItemKeyList = CommonMethods.getInputDataString();

				// mapGetArraysBeforeLogin =
				// CommonMethods.SearchData(searchKey);
				Map<String, List<String>> mapGetArraysBeforeLogin = new HashMap<String, List<String>>();
				mapGetArraysBeforeLogin = SearchResultAction.multipleItemsAddToCart(searchKey, 1, 1);

				// int itemCounterBeforeLogin =
				// mapGetArraysBeforeLogin.get("itemKeyList").size();
				String priceBeforeLogin = mapGetArraysBeforeLogin.get("priceList").get(0);

				System.out.println("priceBeforeLogin=> " + priceBeforeLogin);

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();
				Map<String, List<String>> mapGetArraysAfterLogin = new HashMap<String, List<String>>();
				// mapGetArraysAfterLogin = CommonMethods.SearchData(searchKey);
				mapGetArraysAfterLogin = SearchResultAction.multipleItemsAddToCart(searchKey, 1, 1);

				// int itemCounterAfterLogin =
				// mapGetArraysAfterLogin.get("itemKeyList").size();

				String priceAfterLogin = mapGetArraysAfterLogin.get("priceList").get(0);

				System.out.println("priceBeforeLogin=> " + priceBeforeLogin + "  AfterLogin with " + strTestType
						+ " Account, priceAfterLogin=> " + priceAfterLogin);

				Reporter.log("priceBeforeLogin=> " + priceBeforeLogin + " priceAfterLogin With " + strTestType
						+ " Account=> " + priceAfterLogin);
				boolean isPriceChageAfterContractApplied = !priceBeforeLogin.equals(priceAfterLogin);
				subTCList.add(strTestType + " applied->  Price before login-> " + priceBeforeLogin
						+ " and Price after login-> " + priceAfterLogin + " not match status=> "
						+ isPriceChageAfterContractApplied);
				// Assert.assertTrue(!(priceBeforeLogin.equals(priceAfterLogin)),
				// " " +
				// strTestType + " Account Verified");
				objSA.assertTrue((isPriceChageAfterContractApplied), " " + strTestType + " Account Verified");
				objSA.assertNotEquals(priceBeforeLogin, priceAfterLogin, "Price before login-> " + priceBeforeLogin
						+ " and Price after login-> " + priceAfterLogin + " should not match");
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
				LoginGecWebPage.hover_LoginMyAccountCommonButton();
				Thread.sleep(3000);
				LoginGecWebPage.click_SignoutButton();
				Thread.sleep(1000);
			}

			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static void contractPrice_N24(int iTestCaseRow, String sTestCaseName) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		while (iTestCaseRow >= 1) {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);

			if (strTestCase.toLowerCase().contains(sTestCaseName.toLowerCase())) {
				System.out.println("The strTestCaseType is " + strTestCase);
				Reporter.log("The strTestCaseType is " + strTestCase);

				String strTestType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseType);
				String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
				String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
				String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
				@SuppressWarnings("unused")
				String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);

				if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
					strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
					strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
					strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
				} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

					strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
					strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
					strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
				} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

					strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
					strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
					strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
				} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

					strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
					strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
					strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

				} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

					strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
					strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
					strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
					strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
							ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

				}

				Reporter.log("Verifying 'Price Contract' for " + strTestType);

				// String ItemKeyList = CommonMethods.getInputDataString();

				// mapGetArraysBeforeLogin =
				// CommonMethods.SearchData(searchKey);
				Map<String, List<String>> mapGetArraysBeforeLogin = new HashMap<String, List<String>>();
				mapGetArraysBeforeLogin = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				// int itemCounterBeforeLogin =
				// mapGetArraysBeforeLogin.get("itemKeyList").size();
				String priceBeforeLogin = mapGetArraysBeforeLogin.get("priceList").get(0);

				System.out.println("priceBeforeLogin=> " + priceBeforeLogin);

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();
				Map<String, List<String>> mapGetArraysAfterLogin = new HashMap<String, List<String>>();
				// mapGetArraysAfterLogin = CommonMethods.SearchData(searchKey);
				mapGetArraysAfterLogin = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				// int itemCounterAfterLogin =
				// mapGetArraysAfterLogin.get("itemKeyList").size();

				String priceAfterLogin = mapGetArraysAfterLogin.get("priceList").get(0);

				System.out.println("priceBeforeLogin=> " + priceBeforeLogin + "  AfterLogin with " + strTestType
						+ " Account, priceAfterLogin=> " + priceAfterLogin);

				Reporter.log("priceBeforeLogin=> " + priceBeforeLogin + " priceAfterLogin With " + strTestType
						+ " Account=> " + priceAfterLogin);
				boolean isPriceChageAfterContractApplied = !priceBeforeLogin.equals(priceAfterLogin);
				subTCList.add(strTestType + " applied->  Price before login-> " + priceBeforeLogin
						+ " and Price after login-> " + priceAfterLogin + " not match status=> "
						+ isPriceChageAfterContractApplied);
				// Assert.assertTrue(!(priceBeforeLogin.equals(priceAfterLogin)),
				// " " +
				// strTestType + " Account Verified");
				objSA.assertTrue((isPriceChageAfterContractApplied), " " + strTestType + " Account Verified");
				objSA.assertNotEquals(priceBeforeLogin, priceAfterLogin, "Price before login-> " + priceBeforeLogin
						+ " and Price after login-> " + priceAfterLogin + " should not match");
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
				LoginGecWebPage.hover_LoginMyAccountCommonButton();
				Thread.sleep(3000);
				LoginGecWebPage.click_SignoutButton();
				Thread.sleep(1000);
			}

			iTestCaseRow--;
		}
		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public  static void  quoteCreationToOrderAdditionalCharges(String sTestCaseName) throws Throwable {
		String strTestCase = "";
		String strChargesListExcel = "";
		String additionalCharge = "";
		String additionalChargesAmt = "";
		String paymentType = "";
		String[] additionalChargesArray = {};
		ArrayList<String> orderNumberList = new ArrayList<String>();
		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);
		ExcelUtils.setExcelFile(FileName, "QuoteCreation");
		int iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantQuoteCreation.Col_TestCaseName);

		Log.debug(("iTesrCaseRow1=" + iTestCaseRow));
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_TestCaseName);

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantQuoteCreation.Col_CustomerType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = PropertyLoader.getInstance().getProperty("AdditionalChargesItemKey");
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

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

				while (iTestCaseRow >= 1) {
					strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_TestCaseName);
					String AdditionalChargesList = ExcelUtils.getCellData(iTestCaseRow,
							ConstantQuoteCreation.Col_Additional_ChargesType);

					if (sTestCaseName.toLowerCase().equalsIgnoreCase(strTestCase.toLowerCase())) {
						paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_PaymentType);
						String addressType = ExcelUtils.getCellData(iTestCaseRow,
								ConstantQuoteCreation.Col_AddressType);
						Reporter.log("");
						Reporter.log("--------------Start---------------");
						SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

						ViewCartPage.click_ViewShoppingCartGetQuoteButton();

						CommonMethods.waitForPageLoaded(getInstance().getDriver());
						CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.AdditionalChargesGrid"),
								50);
						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("QuotePlacementPage.AdditionalChargesGrid")));
						List<WebElement> additionalChargesNameList = CommonMethods.getAllElements(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("QuotePlacementPage.AdditionalChargesNameList")));
						List<WebElement> additionalChargesNameCheckboxList = CommonMethods
								.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
										.getProperty("QuotePlacementPage.AdditionalChargesList")));

						for (int i = 0; i < additionalChargesNameList.size(); i++) {
							String strChargesAtweb = additionalChargesNameList.get(i).getText().toLowerCase();
							System.out.println(AdditionalChargesList.toLowerCase());
							strChargesAtweb = strChargesAtweb.replaceAll(PropertyLoader.getInstance()
									.getProperty("QuotePlacementPage.AdditionalCharges.RemoveChargesAmtCondition"), "");

							System.out.println("strChargesAtweb--> " + strChargesAtweb);
							// ** for some products Additional charges ->
							// liftgate delivery checkbox
							// by default checked to unchecked it do changes
							// 05/09/2023
							if (strChargesAtweb.equalsIgnoreCase("liftgatedeliverynodock")) {
								Thread.sleep(1000);
								additionalChargesNameCheckboxList = CommonMethods.getAllElements(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("QuotePlacementPage.AdditionalChargesList")));
								System.out.println(
										"IsSelected---> " + additionalChargesNameCheckboxList.get(i).isSelected());

								if (additionalChargesNameCheckboxList.get(i).isSelected()) {
									additionalChargesNameCheckboxList.get(i).click();
									Thread.sleep(1000);
								}
							}
							additionalChargesArray = AdditionalChargesList.split(",");
							for (int j = 0; j < additionalChargesArray.length; j++) {
								strChargesListExcel = CommonMethods.getStringTrimmingSpaces(additionalChargesArray[j])
										.toLowerCase();

								if (strChargesAtweb.contains(strChargesListExcel)) {
									additionalChargesNameCheckboxList = CommonMethods.getAllElements(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance()
													.getProperty("QuotePlacementPage.AdditionalChargesList")));
									if (!(additionalChargesNameCheckboxList.get(i).isSelected()))
										additionalChargesNameCheckboxList.get(i).click();
									Thread.sleep(1000);
									break;
								}

							}
						}

						CommonMethods
								.waitTillElementIsVisible(getInstance().getDriver(),
										"xpath==" + PropertyLoader.getInstance()
												.getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesGrid"),
										10);
						boolean isAdditionalChargesGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesGrid")));
						Assert.assertTrue(isAdditionalChargesGridPresent,
								"Order summery-> Additional charges grid present");
						if (isAdditionalChargesGridPresent) {
							List<WebElement> additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesList")));
							for (int i = 0; i < additionalChargesList.size(); i++) {
								if (i % 2 == 0) {
									additionalCharge = CompleteOrderPage
											.get_QuotePlacementPageQuoteSummeryAdditionalChgName((i + 1)).getText();
									additionalChargesAmt = CompleteOrderPage
											.get_QuotePlacementPageQuoteSummeryAdditionalChgAmt((i + 2)).getText();
									Reporter.log("Order summery-> Additional charge-> " + additionalCharge
											+ " Additional charges amt-> " + additionalChargesAmt);
									System.out.println("Order summery-> Additional charge-> " + additionalCharge
											+ " Additional charges amt-> " + additionalChargesAmt);
								}

							}

						}

						CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

						String strQuoteNumber = getInstance().getDriver().findElement(By.xpath(
								PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
								.getText();

						int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

						CompleteOrderPage.click_ViewQuoteStatus();
						Thread.sleep(1000);

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber"),
								50);

						String strQuoteDetailsQuoteNumber = getInstance().getDriver().findElement(By.xpath(
								PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")))
								.getText();

						Assert.assertEquals(strQuoteDetailsQuoteNumber, String.valueOf(quoteConfmtonpageQuoteNo),
								"Quote Matched");

						CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();

						CommonMethods.waitForPageLoaded(getInstance().getDriver());

						Thread.sleep(1000);
						CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
						CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
						CompleteOrderAction.ClickonTermsAndCompleteOrderButton();

						HomePage.click_GlobalLogo();
						Reporter.log("<= For Additional charges=> " + "'" + AdditionalChargesList + "'"
								+ " quote crated and order placed sucessfully =>");
						Reporter.log("");
						Reporter.log("--------------End---------------");

						orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());
					}
					iTestCaseRow--;
				}

				ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, sTestCaseName, paymentType);

			}
		} catch (Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreationToOrderAdditionalCharges_N24(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		String strChargesListExcel = "";
		String additionalCharge = "";
		String additionalChargesAmt = "";

		String[] additionalChargesArray = {};
		ArrayList<String> orderNumberList = new ArrayList<String>();
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "QuoteCreation_N24");
		// int iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName,
		// ConstantQuoteCreation_N24.Col_TestCaseName);
		//
		// Log.debug(("iTesrCaseRow1=" + iTestCaseRow));
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);

			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

			}
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_PaymentType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetDefaultPaymentMethod));
			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantQuoteCreation.Col_CustomerType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList =
			// PropertyLoader.getInstance().getProperty("AdditionalChargesItemKey");
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button ");
				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				while (iTestCaseRow >= 1) {
					if (sTestCaseName.toLowerCase().equalsIgnoreCase(strTestCase.toLowerCase())) {

						String AdditionalChargesList = ExcelUtils.getCellData(iTestCaseRow,
								ConstantQuoteCreation_N24.Col_AdditinalChargesType_PROD_USA);

						if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
							AdditionalChargesList = ExcelUtils.getCellData(iTestCaseRow,
									ConstantQuoteCreation_N24.Col_AdditinalChargesType_UAT_USA);
						} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
							AdditionalChargesList = ExcelUtils.getCellData(iTestCaseRow,
									ConstantQuoteCreation_N24.Col_AdditinalChargesType_UAT_CANADA);
						} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
							AdditionalChargesList = ExcelUtils.getCellData(iTestCaseRow,
									ConstantQuoteCreation_N24.Col_AdditinalChargesType_QA_USA);
						} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
							AdditionalChargesList = ExcelUtils.getCellData(iTestCaseRow,
									ConstantQuoteCreation_N24.Col_AdditinalChargesType_QA_CANADA);
						} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
							AdditionalChargesList = ExcelUtils.getCellData(iTestCaseRow,
									ConstantQuoteCreation_N24.Col_AdditinalChargesType_PROD_CANADA);
						}
						strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);

						addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);
						paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_PaymentType);
						Reporter.log("");
						Reporter.log("--------------Start---------------");
						SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

						ViewCartPage.click_ViewShoppingCartGetQuoteButton();

						CommonMethods.waitForPageLoaded(getInstance().getDriver());

						CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName,
								strLastName, strCompanyName, strAddressLine1, strAddressLine2, strZipcode,
								strPhoneNumber, strExtension, "", isUseSugguestedButtonClick,
								flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.AdditionalChargesGrid"),
								50);
						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("QuotePlacementPage.AdditionalChargesGrid")));
						List<WebElement> additionalChargesNameList = CommonMethods.getAllElements(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("QuotePlacementPage.AdditionalChargesNameList")));
						List<WebElement> additionalChargesNameCheckboxList = CommonMethods
								.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
										.getProperty("QuotePlacementPage.AdditionalChargesList")));

						for (int i = 0; i < additionalChargesNameList.size(); i++) {
							String strChargesAtweb = additionalChargesNameList.get(i).getText().toLowerCase();
							System.out.println(AdditionalChargesList.toLowerCase());
							strChargesAtweb = strChargesAtweb.replaceAll(PropertyLoader.getInstance()
									.getProperty("QuotePlacementPage.AdditionalCharges.RemoveChargesAmtCondition"), "");

							System.out.println("strChargesAtweb--> " + strChargesAtweb);
							// ** for some products Additional charges ->
							// liftgate delivery checkbox
							// by default checked to unchecked it do changes
							// 05/09/2023
							if (strChargesAtweb.equalsIgnoreCase("liftgatedeliverynodock")) {
								Thread.sleep(1000);
								additionalChargesNameCheckboxList = CommonMethods.getAllElements(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("QuotePlacementPage.AdditionalChargesList")));
								System.out.println(
										"IsSelected---> " + additionalChargesNameCheckboxList.get(i).isSelected());

								if (additionalChargesNameCheckboxList.get(i).isSelected()) {
									additionalChargesNameCheckboxList.get(i).click();
									Thread.sleep(1000);
								}
							}
							additionalChargesArray = AdditionalChargesList.split(",");
							for (int j = 0; j < additionalChargesArray.length; j++) {
								strChargesListExcel = CommonMethods.getStringTrimmingSpaces(additionalChargesArray[j])
										.toLowerCase();

								if (strChargesAtweb.contains(strChargesListExcel)) {
									additionalChargesNameCheckboxList = CommonMethods.getAllElements(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance()
													.getProperty("QuotePlacementPage.AdditionalChargesList")));
									if (!(additionalChargesNameCheckboxList.get(i).isSelected()))
										additionalChargesNameCheckboxList.get(i).click();
									Thread.sleep(1000);
									break;
								}

							}
						}

						CommonMethods
								.waitTillElementIsVisible(getInstance().getDriver(),
										"xpath==" + PropertyLoader.getInstance()
												.getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesGrid"),
										10);
						boolean isAdditionalChargesGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesGrid")));
						Assert.assertTrue(isAdditionalChargesGridPresent,
								"Order summery-> Additional charges grid present");
						if (isAdditionalChargesGridPresent) {
							List<WebElement> additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("QuotePlacementPage.QuoteSummery.AdditionalChargesList")));
							for (int i = 0; i < additionalChargesList.size(); i++) {
								if (i % 2 == 0) {
									additionalCharge = CompleteOrderPage
											.get_QuotePlacementPageQuoteSummeryAdditionalChgName((i + 1)).getText();
									additionalChargesAmt = CompleteOrderPage
											.get_QuotePlacementPageQuoteSummeryAdditionalChgAmt((i + 2)).getText();
									Reporter.log("Order summery-> Additional charge-> " + additionalCharge
											+ " Additional charges amt-> " + additionalChargesAmt);
									System.out.println("Order summery-> Additional charge-> " + additionalCharge
											+ " Additional charges amt-> " + additionalChargesAmt);
								}

							}

						}

						CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

						String strQuoteNumber = getInstance().getDriver().findElement(By.xpath(
								PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
								.getText();

						int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

						CompleteOrderPage.click_ViewQuoteStatus();
						Thread.sleep(1000);

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber"),
								50);

						String strQuoteDetailsQuoteNumber = getInstance().getDriver().findElement(By.xpath(
								PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")))
								.getText();

						Assert.assertEquals(strQuoteDetailsQuoteNumber, String.valueOf(quoteConfmtonpageQuoteNo),
								"Quote Matched");

						CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();

						CommonMethods.waitForPageLoaded(getInstance().getDriver());

						Thread.sleep(1000);
						CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName,
								strLastName, strCompanyName, strAddressLine1, strAddressLine2, strZipcode,
								strPhoneNumber, strExtension, "", isUseSugguestedButtonClick,
								flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");
						CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType,
								strCardHolderName, strAddressLine1, strAddressLine2, strCVC, strMonth, strYear,
								strZipcode, isSameAsShipping, flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "",
								"");

						CompleteOrderAction.ClickonTermsAndCompleteOrderButton();

						HomePage.click_GlobalLogo();
						Reporter.log("<= For Additional charges=> " + "'" + AdditionalChargesList + "'"
								+ " quote crated and order placed sucessfully =>");
						Reporter.log("");
						Reporter.log("--------------End---------------");

						orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());
					}
					iTestCaseRow--;
				}

				ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, sTestCaseName, paymentType);

			}

		} catch (Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : " + e.getMessage());
			Log.error("Failure cause : " + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  passwordFreeLogin(int iTestCaseRow, String sTestCaseName) throws Throwable {
		int loopCount = 1;
		String strUserName = "";
		String strInvalidmailOrUserId = "";
		String strValidationMsg = "";
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		if (!ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			strInvalidmailOrUserId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout.Col_InvalidUserOrEmailId_QA);
		} else {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			strInvalidmailOrUserId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout.Col_InvalidUserOrEmailId_QA_CA);
		}
		String ItemKeyList = CommonMethods.getInputDataString();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		String parentWindow = getInstance().getDriver().getWindowHandle();
		boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");

			SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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
			LoginAtCheckoutPage.click_WantPasswordFreeLoginLink();
		} else {
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
		}
		String strRadioButtonName = PropertyLoader.getInstance().getProperty("PasswordFreeLogin.EmailRadioButtonText");
		selectPasswordFreeLoginRadioButton(strRadioButtonName);
		LoginGecWebPage.enter_PasswordFreeLoginEmailidOrUserid(strInvalidmailOrUserId);
		LoginGecWebPage.click_PasswordFreeLoginSendLinkButton();

		if (sTestCaseName.contains("Email")) {
			strValidationMsg = PropertyLoader.getInstance()
					.getProperty("PasswordFreeLogin.NoAssociatedAccountValidationMsgxpath");
		} else {
			strValidationMsg = PropertyLoader.getInstance()
					.getProperty("PasswordFreeLogin.UserId.NoAccountFoundValidationMsgxpath");
		}
		boolean isValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strValidationMsg, 10);

		Reporter.log("<---Validation message at web---> "
				+ LoginGecWebPage.get_Validationmessage(strValidationMsg).getText());

		subTCList.add(
				"'No account associated with email id OR No Account Found for the User ID / Email ID provided' validation message displayed Status=> "
						+ isValidationMsgPresent);
		objSA.assertTrue(isValidationMsgPresent,
				"'No account associated with email id OR No Account Found for the User ID / Email ID provided'validation message displayed");

		LoginGecWebPage.enter_PasswordFreeLoginEmailidOrUserid(strUserName);

		LoginGecWebPage.click_PasswordFreeLoginSendLinkButton();

		Reporter.log("Mail send conformation message header at web-> "
				+ LoginGecWebPage.get_EmailConformationMsg().getText());

		boolean isMailsendMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.MailSendMsg"), 10);
		subTCList.add("Mail send conformation message displayed Status=> " + isMailsendMsgPresent);
		objSA.assertTrue(isMailsendMsgPresent, "Mail send conformation message displayed");

		Reporter.log("Mail send conformation message  at web-> " + LoginGecWebPage.get_Emailmessage().getText());
		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("TempMail.Webaddress"));

		verifyGlobalEmailPasswordFreeLogin(parentWindow, sTestCaseName, strUserName);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static  void passwordFreeLogin_N24(int iTestCaseRow, String sTestCaseName) throws Throwable {
		int loopCount = 1;

		String strValidationMsg = "";
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
		String strUserId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserId_PROD_USA);
		String strInvalidmailOrUserId = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantLoginAtCheckout_N24.Col_InvalidUserOrEmailId_PROD_USA);
		String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_PROD_USA);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
			strUserId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserId_UAT_USA);
			strInvalidmailOrUserId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_InvalidUserOrEmailId_UAT_USA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
			strUserId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserId_UAT_CANADA);
			strInvalidmailOrUserId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_InvalidUserOrEmailId_UAT_CANADA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
			strUserId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserId_QA_USA);
			strInvalidmailOrUserId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_InvalidUserOrEmailId_QA_USA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
			strUserId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserId_QA_CANADA);
			strInvalidmailOrUserId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_InvalidUserOrEmailId_QA_CANADA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
			strUserId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserId_PROD_CANADA);
			strInvalidmailOrUserId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_InvalidUserOrEmailId_PROD_CANADA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempEmailWebAddress_PROD_CANADA);
		}

		String ItemKeyList = CommonMethods.getInputDataString();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		String parentWindow = getInstance().getDriver().getWindowHandle();
		boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");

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
			LoginAtCheckoutPage.click_WantPasswordFreeLoginLink();
		} else {
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
		}
		String strRadioButtonName = PropertyLoader.getInstance().getProperty("PasswordFreeLogin.EmailRadioButtonText");
		selectPasswordFreeLoginRadioButton(strRadioButtonName);
		LoginGecWebPage.enter_PasswordFreeLoginEmailidOrUserid(strInvalidmailOrUserId);
		LoginGecWebPage.click_PasswordFreeLoginSendLinkButton();

		if (sTestCaseName.contains("Email")) {
			strValidationMsg = PropertyLoader.getInstance()
					.getProperty("PasswordFreeLogin.NoAssociatedAccountValidationMsgxpath");
		} else {
			strValidationMsg = PropertyLoader.getInstance()
					.getProperty("PasswordFreeLogin.UserId.NoAccountFoundValidationMsgxpath");
		}
		boolean isValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strValidationMsg, 20);

		Reporter.log("<---Validation message at web---> "
				+ LoginGecWebPage.get_Validationmessage(strValidationMsg).getText());

		subTCList.add(
				"'No account associated with email id OR No Account Found for the User ID / Email ID provided' validation message displayed Status=> "
						+ isValidationMsgPresent);
		objSA.assertTrue(isValidationMsgPresent,
				"'No account associated with email id OR No Account Found for the User ID / Email ID provided'validation message displayed");
		if (sTestCaseName.contains("Email")) {
			LoginGecWebPage.enter_PasswordFreeLoginEmailidOrUserid(strUserName);
		} else {
			LoginGecWebPage.enter_PasswordFreeLoginEmailidOrUserid(strUserId);
		}

		LoginGecWebPage.click_PasswordFreeLoginSendLinkButton();

		Reporter.log("Mail send conformation message header at web-> "
				+ LoginGecWebPage.get_EmailConformationMsg().getText());

		boolean isMailsendMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.MailSendMsg"), 10);
		subTCList.add("Mail send conformation message displayed Status=> " + isMailsendMsgPresent);
		objSA.assertTrue(isMailsendMsgPresent, "Mail send conformation message displayed");

		Reporter.log("Mail send conformation message  at web-> " + LoginGecWebPage.get_Emailmessage().getText());
		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);

		// verifyGlobalEmailPasswordFreeLogin(parentWindow, sTestCaseName,
		// strUserName);
		verifyGlobalEmailPasswordFreeLoginTemp(parentWindow, sTestCaseName, strUserName, tempEmailWebAddress);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public  static void  verifyGlobalEmailPasswordFreeLogin(String parentWindow, String sTestCaseName, String strUserName)
			throws ParseException, InterruptedException {
		boolean isAccountpagepresent = true;
		boolean isCheckoutDetailsPagePresent = true;
		boolean isTestCaseContainsCheckout = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
		int loopCount = 1;

		do {

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String tempMailWebWindow = getInstance().getDriver().getWindowHandle();
			// * go to your temporary mail button

			TempEmailPage.click_goToYourTempMailButton();

			TempEmailPage.enter_EmailIdInTextBox(strUserName);

			CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
					"EmailIdtextfield");

			// *verify mail subject

			getInstance().getDriver().navigate().refresh();

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList"), 80);

			List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList")));
			for (int i = 0; i < mailSubjectList.size(); i++) {

				boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubject(i + 1).getText()
						.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempMail.GlobalMailSubjecttext"));

				// String trimmedWebString = CommonMethods
				// .getStringTrimmingSpaces(LoginGecWebPage.get_MailTimeStamp(i
				// + 1).getText());
				// trimmedWebString = trimmedWebString
				// .replaceAll(trimmedWebString.substring(trimmedWebString.indexOf(":")),
				// "");
				// String trimmedComputedString =
				// CommonMethods.getStringTrimmingSpaces(
				// cetTimezone().replaceAll(cetTimezone().substring(cetTimezone().indexOf(":")),
				// ""));
				// System.out.println("trimmedWebString-----> " +
				// trimmedWebString);
				// System.out.println("trimmedComputedString-----> " +
				// trimmedComputedString);
				// boolean isTimeStampmatch =
				// trimmedWebString.contains(trimmedComputedString);
				if (isGlobalmailsubjectPresent) {
					TempEmailPage.get_ShowHtmlVersionText(i + 1).click();

					// * click login now link
					TempEmailPage.click_LoginNowButton();

					break;
				}

			}
			LoginGecWebAction.click_Login_MyAccount_CommonLink();

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			if (!(isTestCaseContainsCheckout)) {
				isAccountpagepresent = getInstance().getDriver().getTitle()
						.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle"));
				if (isAccountpagepresent) {
					Reporter.log("Click Password free login link-> User redirected to 'Account management page'-> "
							+ isAccountpagepresent);
				}
			} else {
				isCheckoutDetailsPagePresent = getInstance().getDriver().getCurrentUrl().contains("CheckOut".toLowerCase());
				if (isCheckoutDetailsPagePresent) {
					Reporter.log("Click Password free login link-> User redirected to 'Checkout details page'-> "
							+ isCheckoutDetailsPagePresent);
				}
			}
			// break;
			// }
			//
			// }

			Thread.sleep(2000);

			Set<String> allWindows = getInstance().getDriver().getWindowHandles();

			for (String string : allWindows) {
				if ((!isAccountpagepresent || !isCheckoutDetailsPagePresent) && string.contains(tempMailWebWindow)) {
					getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
					getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("TempMail.Webaddress"));
					getInstance().getDriver().switchTo().window(tempMailWebWindow).close();

					loopCount++;
					// break;
				}

			}

			allWindows = getInstance().getDriver().getWindowHandles();
			for (String string : allWindows) {
				if (!string.contains(parentWindow)) {
					getInstance().getDriver().switchTo().window(string);

				}
			}
			Thread.sleep(2000);
		} while ((!isAccountpagepresent || !isCheckoutDetailsPagePresent) && loopCount < 10);

		if (loopCount == 10 && !(isTestCaseContainsCheckout)) {

			Assert.assertTrue(isAccountpagepresent, "Globel 'account management page' present");
		}
		if (loopCount == 10 && (isTestCaseContainsCheckout)) {
			Assert.assertTrue(isCheckoutDetailsPagePresent,
					"Checkout -> Password free login -> 'checkout page' present");
		}

	}

	public  static void  verifyGlobalEmailPasswordFreeLoginTemp(String parentWindow, String sTestCaseName,
			String strUserName, String tempEmailWebAddress) throws ParseException, InterruptedException {
		boolean isAccountpagepresent = true;
		boolean isCheckoutDetailsPagePresent = true;
		boolean isTestCaseContainsCheckout = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
		int loopCount = 1;

		do {

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String tempMailWebWindow = getInstance().getDriver().getWindowHandle();
			// * go to your temporary mail button

			// TempEmailPage.click_goToYourTempMailButton();
			//
			// TempEmailPage.enter_EmailIdInTextBox(strUserName);
			//
			// CommonMethods.enterOnlyKeysInText(driver,
			// By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")),
			// Keys.ENTER,
			// "EmailIdtextfield");
			//
			// // *verify mail subject
			//
			// driver.navigate().refresh();

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp"), 80);

			List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp")));
			int mailSubjectCount = mailSubjectList.size();
			for (int i = 0; i < mailSubjectCount; i++) {

				boolean isGlobalmailsubjectPresent = TempEmailPage.get_MailSubjectTemp(i + 1).getText()
						.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TempMail.GlobalMailSubjecttext"));

				// String trimmedWebString = CommonMethods
				// .getStringTrimmingSpaces(LoginGecWebPage.get_MailTimeStamp(i
				// + 1).getText());
				// trimmedWebString = trimmedWebString
				// .replaceAll(trimmedWebString.substring(trimmedWebString.indexOf(":")),
				// "");
				// String trimmedComputedString =
				// CommonMethods.getStringTrimmingSpaces(
				// cetTimezone().replaceAll(cetTimezone().substring(cetTimezone().indexOf(":")),
				// ""));
				// System.out.println("trimmedWebString-----> " +
				// trimmedWebString);
				// System.out.println("trimmedComputedString-----> " +
				// trimmedComputedString);
				// boolean isTimeStampmatch =
				// trimmedWebString.contains(trimmedComputedString);
				if (isGlobalmailsubjectPresent) {
					// TempEmailPage.get_ShowHtmlVersionText(i + 1).click();

					TempEmailPage.get_MailSubjectTemp(i + 1).click();

					Thread.sleep(3000);

					WebElement frameElement = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailBodyFrame")),
							"Frame Element");

					getInstance().getDriver().switchTo().frame(frameElement);

					// * click login now link
					TempEmailPage.click_LoginNowButtonTemp();
					getInstance().getDriver().switchTo().defaultContent();
					break;
				}

			}
			Thread.sleep(2000);
			Set<String> allWindows = getInstance().getDriver().getWindowHandles();

			for (String string : allWindows) {
				if (!string.contains(parentWindow)) {
					getInstance().getDriver().switchTo().window(string);

				}
			}

			// if (!(mailSubjectList.isEmpty())) {
			LoginGecWebAction.click_Login_MyAccount_CommonLink();

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			if (!(isTestCaseContainsCheckout)) {
				String strPageTitle = getInstance().getDriver().getTitle();
				System.out.println("strPageTitle --> " + strPageTitle);
				isAccountpagepresent = strPageTitle
						.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("AccountManagementPageTitle"));
				if (isAccountpagepresent) {
					Reporter.log("Click Password free login link-> User redirected to 'Account management page'-> "
							+ isAccountpagepresent);
				}
			} else {
				isCheckoutDetailsPagePresent = getInstance().getDriver().getCurrentUrl().contains("CheckOut".toLowerCase());
				if (isCheckoutDetailsPagePresent) {
					Reporter.log("Click Password free login link-> User redirected to 'Checkout details page'-> "
							+ isCheckoutDetailsPagePresent);
				}
			}
			// }
			// break;
			// }
			//
			// }

			Thread.sleep(2000);

			allWindows = getInstance().getDriver().getWindowHandles();

			for (String string : allWindows) {
				if ((!isAccountpagepresent || !isCheckoutDetailsPagePresent) && string.contains(tempMailWebWindow)) {
					getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
					// getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("TempMail.Webaddress"));
					getInstance().getDriver().get(tempEmailWebAddress);
					getInstance().getDriver().switchTo().window(tempMailWebWindow).close();

					loopCount++;
					// break;
				}

			}

			allWindows = getInstance().getDriver().getWindowHandles();
			for (String string : allWindows) {
				if (!string.contains(parentWindow)) {
					getInstance().getDriver().switchTo().window(string);

				}
			}
			Thread.sleep(2000);
		} while ((!isAccountpagepresent || !isCheckoutDetailsPagePresent) && loopCount < 10);

		if (loopCount == 10 && !(isTestCaseContainsCheckout)) {

			Assert.assertTrue(isAccountpagepresent, "Globel 'account management page' present");
		}
		if (loopCount == 10 && (isTestCaseContainsCheckout)) {
			Assert.assertTrue(isCheckoutDetailsPagePresent,
					"Checkout -> Password free login -> 'checkout page' present");
		}

	}

	public  static void  smsPasswordFreeLogin(int iTestCaseRow) throws Throwable {
		try {

			ArrayList<String> subTCList = new ArrayList<String>();

			SoftAssert objSA = new SoftAssert();
			String ItemKeyList = CommonMethods.getInputDataString();
			boolean isAccountpagepresent = true;
			boolean isCheckoutDetailspagepresent = true;
			boolean isCaptchaPagePresent = false;
			int loopCount = 1;

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

			String tempNumberWebAddress = "";
			String tempNumber = "";

			if (!ConstantMain.Is_CA_Locale) {

				tempNumberWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_TempPhoneNumWebAddress_QA);
				tempNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_TempPhoneNumber_QA);
			} else {

				tempNumberWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_TempPhoneNumWebAddress_QA_CA);
				tempNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_TempPhoneNumber_QA_CA);
			}

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String parentWebWindow = getInstance().getDriver().getWindowHandle();
			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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
				LoginAtCheckoutPage.click_WantPasswordFreeLoginLink();

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
			}
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String strRadioButtonName = PropertyLoader.getInstance()
					.getProperty("PasswordFreeLogin.SmsRadioButtonText");
			selectPasswordFreeLoginRadioButton(strRadioButtonName);
			LoginGecWebPage.enter_PhoneNumber(
					PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.NoAccountFoundPhoneNumber"));
			LoginGecWebPage.click_SendCode();
			boolean isValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("PasswordFreeLogin.SMS.NoAccountFoundValidationMsgxpath"),
					10);

			subTCList.add("'No account found' validation message displayed Status=> " + isValidationMsgPresent);
			objSA.assertTrue(isValidationMsgPresent, "'No account found' validation message displayed");
			LoginGecWebPage.enter_PhoneNumber(tempNumber);

			LoginGecWebPage.click_SendCode();

			Reporter.log("Otp send conformation message header at web-> "
					+ LoginGecWebPage.get_OTPSentConformationMsg().getText());

			boolean isOTPsentMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.OtpSendMsg"), 20);
			subTCList.add("Otp send conformation message displayed Status=> " + isOTPsentMsgPresent);
			objSA.assertTrue(isOTPsentMsgPresent, "Otp send conformation message displayed");

			Reporter.log("Otp send conformation message  at web-> " + LoginGecWebPage.get_OtpSendmessage().getText());
			getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
			getInstance().getDriver().get(tempNumberWebAddress);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			String tempPhoneNumberWebWindow = getInstance().getDriver().getWindowHandle();
			Thread.sleep(3000);

			boolean isPageRefreshAfterCaptcha = getInstance().getDriver().getCurrentUrl().equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("TempPhoneNumberWeb.AftercaptchaPageUrl"));

			if (!isPageRefreshAfterCaptcha) {

				isCaptchaPagePresent = verifyGlobalsmsPasswordFreeLogin(parentWebWindow, tempPhoneNumberWebWindow);
				Thread.sleep(3000);
				if (!isCaptchaPagePresent) {
					if (!(strTestCase.toLowerCase().contains("CheckOut".toLowerCase()))) {
						LoginGecWebAction.click_Login_MyAccount_CommonLink();
						isAccountpagepresent = getInstance().getDriver().getTitle().equalsIgnoreCase(
								PropertyLoader.getInstance().getProperty("AccountManagementPageTitle"));
						objSA.assertTrue(isAccountpagepresent,
								"Login page-> Password free login-> Otp verification-> 'Account management page' present");

						Reporter.log("Click Password free login link-> User redirected to 'Account management page'-> "
								+ isAccountpagepresent);
					} else {
						isCheckoutDetailspagepresent = getInstance().getDriver().getCurrentUrl()
								.contains("CheckOut".toLowerCase());
						objSA.assertTrue(isCheckoutDetailspagepresent,
								"Add to cart-> Checkout-> SmsPassword free login-> Otp verification-> 'Checkout details page' present");

						Reporter.log(
								"Checkout -> Click Password free login link-> User redirected to 'Checkout details page'-> "
										+ isAccountpagepresent);
					}
				}
			}

			if (isPageRefreshAfterCaptcha || isCaptchaPagePresent) {
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), strTestCase);
			}

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Exception e) {
			Reporter.log("Failure cause:- " + e.getMessage());
			Assert.fail();
		}

	}

	public static void smsPasswordFreeLogin_N24(int iTestCaseRow) throws Throwable {
		try {

			ArrayList<String> subTCList = new ArrayList<String>();

			SoftAssert objSA = new SoftAssert();
			String ItemKeyList = CommonMethods.getInputDataString();
			boolean isAccountpagepresent = true;
			boolean isCheckoutDetailspagepresent = true;
			boolean isCaptchaPagePresent = false;
			int loopCount = 1;

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

			String tempNumberWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempPhoneNumWebAddress_PROD_USA);
			String tempNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TempPhoneNumber_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				tempNumberWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumWebAddress_UAT_USA);
				tempNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumber_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				tempNumberWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumWebAddress_UAT_CANADA);
				tempNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumber_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				tempNumberWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumWebAddress_QA_USA);
				tempNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumber_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				tempNumberWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumWebAddress_QA_CANADA);
				tempNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumber_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				tempNumberWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumWebAddress_PROD_CANADA);
				tempNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_TempPhoneNumber_PROD_CANADA);

			}
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String parentWebWindow = getInstance().getDriver().getWindowHandle();
			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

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
				LoginAtCheckoutPage.click_WantPasswordFreeLoginLink();

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
			}
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String strRadioButtonName = PropertyLoader.getInstance()
					.getProperty("PasswordFreeLogin.SmsRadioButtonText");
			selectPasswordFreeLoginRadioButton(strRadioButtonName);
			LoginGecWebPage.enter_PhoneNumber(
					PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.NoAccountFoundPhoneNumber"));
			LoginGecWebPage.click_SendCode();
			boolean isValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("PasswordFreeLogin.SMS.NoAccountFoundValidationMsgxpath"),
					10);

			subTCList.add("'No account found' validation message displayed Status=> " + isValidationMsgPresent);
			objSA.assertTrue(isValidationMsgPresent, "'No account found' validation message displayed");
			LoginGecWebPage.enter_PhoneNumber(tempNumber);

			LoginGecWebPage.click_SendCode();

			Reporter.log("Otp send conformation message header at web-> "
					+ LoginGecWebPage.get_OTPSentConformationMsg().getText());

			boolean isOTPsentMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.OtpSendMsg"), 20);
			subTCList.add("Otp send conformation message displayed Status=> " + isOTPsentMsgPresent);
			objSA.assertTrue(isOTPsentMsgPresent, "Otp send conformation message displayed");

			Reporter.log("Otp send conformation message  at web-> " + LoginGecWebPage.get_OtpSendmessage().getText());
			getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
			getInstance().getDriver().get(tempNumberWebAddress);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			String tempPhoneNumberWebWindow = getInstance().getDriver().getWindowHandle();
			Thread.sleep(3000);

			boolean isPageRefreshAfterCaptcha = getInstance().getDriver().getCurrentUrl().equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("TempPhoneNumberWeb.AftercaptchaPageUrl"));

			if (!isPageRefreshAfterCaptcha) {

				isCaptchaPagePresent = verifyGlobalsmsPasswordFreeLogin(parentWebWindow, tempPhoneNumberWebWindow);
				Thread.sleep(7000);
				if (!isCaptchaPagePresent) {
					if (!(strTestCase.toLowerCase().contains("CheckOut".toLowerCase()))) {
						LoginGecWebAction.click_Login_MyAccount_CommonLink();
						isAccountpagepresent = getInstance().getDriver().getTitle().equalsIgnoreCase(
								PropertyLoader.getInstance().getProperty("AccountManagementPageTitle"));
						objSA.assertTrue(isAccountpagepresent,
								"Login page-> Password free login-> Otp verification-> 'Account management page' present");

						Reporter.log("Click Password free login link-> User redirected to 'Account management page'-> "
								+ isAccountpagepresent);
					} else {
						isCheckoutDetailspagepresent = getInstance().getDriver().getCurrentUrl()
								.contains("CheckOut".toLowerCase());
						objSA.assertTrue(isCheckoutDetailspagepresent,
								"Add to cart-> Checkout-> SmsPassword free login-> Otp verification-> 'Checkout details page' present");

						Reporter.log(
								"Checkout -> Click Password free login link-> User redirected to 'Checkout details page'-> "
										+ isAccountpagepresent);
					}
				}
			}

			if (isPageRefreshAfterCaptcha || isCaptchaPagePresent) {
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), strTestCase);
			}

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Exception e) {
			Reporter.log("Failure cause:- " + e.getMessage());
			Assert.fail();
		}

	}

	public static  boolean verifyGlobalsmsPasswordFreeLogin(String parentWebWindow, String tempPhoneNumberWebWindow)
			throws Throwable {
		int SMSCount = 0;
		String OTPString = "";
		String OTP = "";
		boolean isCaptchaPagePresent = false;
		int loopCount = 1;
		boolean isOtpsendMsgPresent = true;

		do {
			Thread.sleep(1000);
			// LoginGecWebPage.click_TheLatestVerificationCode();

			// LoginGecWebPage.click_RefreshPage();
			getInstance().getDriver().navigate().refresh();
			Thread.sleep(500);

			isCaptchaPagePresent = getInstance().getDriver().getCurrentUrl()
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
					// if (i == 0) {
					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "SMS " + loopCount);
					// }
					boolean isGlobalOTPsmsPresent = strSMSText
							.contains(PropertyLoader.getInstance().getProperty("TempPhoneNumber.GlobalSmstext"));

					// boolean isGlobalOTPtimeinSecPresent =
					// LoginGecWebPage.get_SmsTime((i + 1)).getText()
					// .contains(PropertyLoader.getInstance().getProperty("TempPhoneNumber.Sms.Timetext"));
					// System.out.println(LoginGecWebPage.get_SmsTime((i +
					// 1)).getText());
					if (isGlobalOTPsmsPresent) {
						System.out.println("strSMSText => " + strSMSText);
						OTPString = strSMSText;
						OTP = OTPString.substring(40);

						break;
					}

				}
				Thread.sleep(3000);
				if (!OTP.isEmpty()) {
					Set<String> allWindows = getInstance().getDriver().getWindowHandles();

					for (String string : allWindows) {
						if (string.contains(parentWebWindow)) {
							getInstance().getDriver().switchTo().window(string);
							LoginGecWebPage.enter_EnterOtpTextField(OTP);
							LoginGecWebPage.click_VerifyOtp();
							Thread.sleep(5000);
							isOtpsendMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
									+ PropertyLoader.getInstance().getProperty("PasswordFreeLogin.SMS.OtpSendMsg"), 3);
						}
					}

					if (isOtpsendMsgPresent) {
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
		} while (isOtpsendMsgPresent && loopCount < 6);

		if (loopCount == 6) {
			Assert.assertTrue(false, "Global password free login sms received on mobile number");
		}
		return isCaptchaPagePresent;
	}

	public  static void  selectPasswordFreeLoginRadioButton(String strRadioButtonName) {
		List<WebElement> radioButtonNameList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.RadioButtonsList")));

		try {

			int i = 1;
			for (WebElement trElement : radioButtonNameList) {

				if (CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.RadioButtonsList") + "["
								+ i + "]"
								+ PropertyLoader.getInstance().getProperty("PasswordFreeLogin.RadioButtonsName")))) {

					String strItem = trElement
							.findElement(By.xpath(
									PropertyLoader.getInstance().getProperty("PasswordFreeLogin.RadioButtonsList") + "["
											+ i + "]"
											+ PropertyLoader.getInstance()
													.getProperty("PasswordFreeLogin.RadioButtonsName")))
							.getText().toString();

					if (strRadioButtonName.contains(CommonMethods.getStringTrimmingSpaces(strItem))) {

						CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("PasswordFreeLogin.RadioButtonsList")
										+ "[" + i + "]"
										+ PropertyLoader.getInstance()
												.getProperty("PasswordFreeLogin.RadioButtonXpath")),
								strRadioButtonName + " radioButton");

						break;
					}

				} else {
					System.out.println("Doesn't Exist");

				}
				i++;
			}
		} catch (Exception e) { // logErrorToReporter();

			Assert.fail();

		}
	}

	public  String cetTimezone() {

		// Getting the current date from java.util.Date class
		Date currentTime = new Date();

		// Date time to current timezone
		SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		String ISTTime = dateFormatter.format(currentTime);
		System.out.println("IST time : " + ISTTime);

		// Date time to CET
		// Creating CET timezone

		TimeZone cetTimezone = TimeZone.getTimeZone("CET");

		// setting cet timezone to formatter.

		dateFormatter.setTimeZone(cetTimezone);
		// converting IST to CET

		String cstTime = dateFormatter.format(currentTime);

		System.out.println("CET Timezone : " + cstTime);
		return cstTime;
	}

	public  static void  verifyRepeatGuestUserLoginValidationMSG(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;

		try {

			String ItemKeyList = CommonMethods.getInputDataString();
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);

			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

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

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

			}
			LoginGecWebPage.enter_LoginUserName(userName);

			LoginGecWebPage.click_LoginSubmitButton();

			Thread.sleep(3000);

			Reporter.log("Verify 'Create account' link send to mail msg present or not");

			boolean isCreateAccountValidationMsgPresent = LoginAtCheckoutPage.get_RepeatGuestUserLoginValidationMsg()
					.getText().contains(PropertyLoader.getInstance()
							.getProperty("Checkout.RepeatGuestUser.Login.CreateAccountValidationMsgText"));

			Reporter.log("Validation message present at web--> "
					+ LoginAtCheckoutPage.get_RepeatGuestUserLoginValidationMsg().getText());
			Assert.assertTrue(isCreateAccountValidationMsgPresent,
					"Account creation link send to mail message present");

		} catch (Exception e) {
			Assert.assertTrue(false,
					"Repeat Guest user-> Sign in page-> Enter email-> Click login-> Account creation link send to mail message present");
			// Assert.fail();
		}
	}

	public void verifyRepeatGuestUserPasswordFreeLoginValidationMSG(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;

		try {

			String ItemKeyList = CommonMethods.getInputDataString();
			String username = "";
			// String password = "";
			if (!ConstantMain.Is_CA_Locale) {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
				// password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantForgotPassword.Col_Password_QA);
			} else {
				username = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
				// password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstantForgotPassword.Col_Password_QA_CA);
			}
			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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
				LoginAtCheckoutPage.click_WantPasswordFreeLoginLink();

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

				String strRadioButtonName = PropertyLoader.getInstance()
						.getProperty("PasswordFreeLogin.EmailRadioButtonText");
				selectPasswordFreeLoginRadioButton(strRadioButtonName);

			}

			LoginGecWebPage.enter_PasswordFreeLoginEmailidOrUserid(username);
			LoginGecWebPage.click_PasswordFreeLoginSendLinkButton();

			Reporter.log("Password free login-> Verify Repeat guest user restrict or not");

			String strValidationMsg = PropertyLoader.getInstance()
					.getProperty("PasswordFreeLogin.NoAssociatedAccountValidationMsgxpath");

			boolean isValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strValidationMsg, 10);

			Reporter.log("<---Validation message at web---> "
					+ LoginGecWebPage.get_Validationmessage(strValidationMsg).getText());

			Assert.assertTrue(isValidationMsgPresent,
					"Repeat Guest user-> Sign in page->  Click password free login -> No account associated with email id message displayed");

		} catch (Exception e) {

			Assert.assertTrue(false,
					"Repeat Guest user-> Sign in page->  Click password free login -> No account associated with email id message displayed");

		}
	}

	public  static void  verifyRepeatGuestUserPasswordFreeLoginValidationMSG_N24(String sTestCaseName, int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;

		try {

			String ItemKeyList = CommonMethods.getInputDataString();

			String strUsername = ExcelUtils.getCellData(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUsername = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				strUsername = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				strUsername = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				strUsername = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				strUsername = ExcelUtils.getCellData(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
			}

			boolean isTestCaseContainCheckOut = sTestCaseName.toLowerCase().contains("CheckOut".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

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
				LoginAtCheckoutPage.click_WantPasswordFreeLoginLink();

			} else {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();

				String strRadioButtonName = PropertyLoader.getInstance()
						.getProperty("PasswordFreeLogin.EmailRadioButtonText");
				selectPasswordFreeLoginRadioButton(strRadioButtonName);

			}

			LoginGecWebPage.enter_PasswordFreeLoginEmailidOrUserid(strUsername);
			LoginGecWebPage.click_PasswordFreeLoginSendLinkButton();

			Reporter.log("Password free login-> Verify Repeat guest user restrict or not");

			String strValidationMsg = PropertyLoader.getInstance()
					.getProperty("PasswordFreeLogin.NoAssociatedAccountValidationMsgxpath");

			boolean isValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strValidationMsg, 10);

			Reporter.log("<---Validation message at web---> "
					+ LoginGecWebPage.get_Validationmessage(strValidationMsg).getText());

			Assert.assertTrue(isValidationMsgPresent,
					"Repeat Guest user-> Sign in page->  Click password free login -> No account associated with email id message displayed");

		} catch (Exception e) {

			Assert.assertTrue(false,
					"Repeat Guest user-> Sign in page->  Click password free login -> No account associated with email id message displayed");

		}
	}

	public  static void  quoteCreationToOrderSubtotalGreterThanPerticulerAmt(int iTestCaseRow) throws Throwable {
		// int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();

		String ItemKeyList = "";
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);
			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_SearchKey_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA_CA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_SearchKey_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			double cartFinalSubtotal = 0;
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding items into cart and Clicking on get quote link");

				while (cartFinalSubtotal <= Double
						.parseDouble(PropertyLoader.getInstance().getProperty("MiniCart.CartMaxsubTotal"))) {
					try {
						SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);
						ProductDetailsPage.click_ProductDetailsAddToCartButton();
					} catch (Exception e) {
						System.out.println("Out of stock or see price in cart item present");
					}
					Thread.sleep(4000);
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.CartsubTotal"), 15);

					double cartIconSubTotal = CommonMethods
							.getNumericDollerAmount(ProductDetailsPage.get_MiniCartCartIconSubtotal().getText());

					cartFinalSubtotal = cartFinalSubtotal + cartIconSubTotal;
					System.out.println("cartFinalSubtotal--> " + cartFinalSubtotal);
					if (cartFinalSubtotal <= Double
							.parseDouble(PropertyLoader.getInstance().getProperty("MiniCart.CartMaxsubTotal"))) {

						SearchResultPage.click_AddedCartContinueShoppingButton();
					}

				}

				SearchResultPage.click_ViewCartCheckOutButton();

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();
				while (cartFinalSubtotal <= Double
						.parseDouble(PropertyLoader.getInstance().getProperty("MiniCart.CartMaxsubTotal"))) {
					try {
						SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);
						ProductDetailsPage.click_ProductDetailsAddToCartButton();
					} catch (Exception e) {
						System.out.println("Out of stock or see price in cart item present");
					}
					Thread.sleep(4000);
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.CartsubTotal"), 15);

					double cartIconSubTotal = CommonMethods
							.getNumericDollerAmount(ProductDetailsPage.get_MiniCartCartIconSubtotal().getText());

					cartFinalSubtotal = cartFinalSubtotal + cartIconSubTotal;

					if (cartFinalSubtotal <= Double
							.parseDouble(PropertyLoader.getInstance().getProperty("MiniCart.CartMaxsubTotal"))) {
						SearchResultPage.click_AddedCartContinueShoppingButton();
					}
				}

				SearchResultPage.click_ViewCartCheckOutButton();
				ViewCartPage.click_ViewShoppingCartGetQuoteButton();
			}

			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

			String strQuoteNumber = getInstance().getDriver()
					.findElement(
							By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
					.getText();

			int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

			CompleteOrderPage.click_ViewQuoteStatus();
			Thread.sleep(1000);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber"),
					50);

			String strQuoteDetailsQuoteNumber = getInstance().getDriver()
					.findElement(By.xpath(
							PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")))
					.getText();

			Assert.assertEquals(strQuoteDetailsQuoteNumber, String.valueOf(quoteConfmtonpageQuoteNo), "Quote Matched");

			CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			Thread.sleep(4000);

			// boolean isUrlContainsTokenFailure =
			// getInstance().getDriver().getCurrentUrl()
			// .contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));
			//
			// while (isUrlContainsTokenFailure && loopCount <= 5) {
			// ViewCartPage.click_ViewShoppingCartCheckOutButton();
			//
			// Thread.sleep(2000);
			// isUrlContainsTokenFailure = driver.getCurrentUrl()
			// .contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));
			//
			// loopCount++;
			// }

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreationToOrderSubtotalGreterThanPerticulerAmt_N24(int iTestCaseRow) throws Throwable {
		// int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();

		// String ItemKeyList = "";
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

			}
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_PaymentType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			double cartFinalSubtotal = 0;
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding items into cart and Clicking on get quote link");

				while (cartFinalSubtotal <= Double
						.parseDouble(PropertyLoader.getInstance().getProperty("MiniCart.CartMaxsubTotal"))) {
					try {
						SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKeyList, 1, 1);
						ProductDetailsPage.click_ProductDetailsAddToCartButton();
					} catch (Exception e) {
						System.out.println("Out of stock or see price in cart item present");
					}
					Thread.sleep(4000);
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.CartsubTotal"), 15);

					double cartIconSubTotal = CommonMethods
							.getNumericDollerAmount(ProductDetailsPage.get_MiniCartCartIconSubtotal().getText());

					cartFinalSubtotal = cartFinalSubtotal + cartIconSubTotal;
					System.out.println("cartFinalSubtotal--> " + cartFinalSubtotal);
					if (cartFinalSubtotal <= Double
							.parseDouble(PropertyLoader.getInstance().getProperty("MiniCart.CartMaxsubTotal"))) {

						SearchResultPage.click_AddedCartContinueShoppingButton();
					}

				}

				SearchResultPage.click_ViewCartCheckOutButton();

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();
				while (cartFinalSubtotal <= Double
						.parseDouble(PropertyLoader.getInstance().getProperty("MiniCart.CartMaxsubTotal"))) {
					try {
						SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKeyList, 1, 1);
						ProductDetailsPage.click_ProductDetailsAddToCartButton();
					} catch (Exception e) {
						System.out.println("Out of stock or see price in cart item present");
					}
					Thread.sleep(4000);
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.CartsubTotal"), 15);

					double cartIconSubTotal = CommonMethods
							.getNumericDollerAmount(ProductDetailsPage.get_MiniCartCartIconSubtotal().getText());

					cartFinalSubtotal = cartFinalSubtotal + cartIconSubTotal;

					if (cartFinalSubtotal <= Double
							.parseDouble(PropertyLoader.getInstance().getProperty("MiniCart.CartMaxsubTotal"))) {
						SearchResultPage.click_AddedCartContinueShoppingButton();
					}
				}

				SearchResultPage.click_ViewCartCheckOutButton();
				ViewCartPage.click_ViewShoppingCartGetQuoteButton();
			}

			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");
			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

			String strQuoteNumber = getInstance().getDriver()
					.findElement(
							By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
					.getText();

			int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

			CompleteOrderPage.click_ViewQuoteStatus();
			Thread.sleep(1000);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber"),
					50);

			String strQuoteDetailsQuoteNumber = getInstance().getDriver()
					.findElement(By.xpath(
							PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")))
					.getText();

			Assert.assertEquals(strQuoteDetailsQuoteNumber, String.valueOf(quoteConfmtonpageQuoteNo), "Quote Matched");

			CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			Thread.sleep(4000);

			// boolean isUrlContainsTokenFailure =
			// driver.getCurrentUrl()
			// .contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));
			//
			// while (isUrlContainsTokenFailure && loopCount <= 5) {
			// ViewCartPage.click_ViewShoppingCartCheckOutButton();
			//
			// Thread.sleep(2000);
			// isUrlContainsTokenFailure = driver.getCurrentUrl()
			// .contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));
			//
			// loopCount++;
			// }

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			orderNumberList.add(ConstantMain.PlacedOrderNumber.toString());

			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreateAndVerifyQuoteEmailLinkSendToDifferantAccount(int iTestCaseRow) throws Throwable {

		String ItemKeyList = "";
		String strEmailId = "";
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip);
			if (!ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_SearchKey_QA);
				// strEmailId =
				// PropertyLoader.getInstance().getProperty("USATempMail");
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Zip_QA_CA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_SearchKey_QA_CA);
				// strEmailId =
				// PropertyLoader.getInstance().getProperty("CATempMail");
			}

			strEmailId = userName.replace(userName.substring(userName.indexOf("@") + 1),
					PropertyLoader.getInstance().getProperty("TempMailExtention"));

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);

			quoteCreation(ItemKeyList, strTestCase, userName, password,iTestCaseRow);

			String strQuoteNumber = getInstance().getDriver()
					.findElement(
							By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
					.getText();

			int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

			LoginAtCheckoutPage.enter_QuoteConformationPageEmailIdTextBox(strEmailId);
			LoginAtCheckoutPage.click_QuoteConformationPageSendButton();
			HomePage.click_GlobalLogo();
			Thread.sleep(2000);
			LoginGecWebPage.hover_LoginMyAccountCommonButton();
			LoginGecWebPage.click_SignoutButton();
			String strParentWindowId = getInstance().getDriver().getWindowHandle();

		LoginAtCheckOutAction.verifyGlobalQuoteMail(strEmailId, strParentWindowId,
					String.valueOf(quoteConfmtonpageQuoteNo));

			LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, password);

			Reporter.log("<---- 'Quote details page'-> Verify Quote details displayed or not ---->");
			boolean isQuoteDetailsPageCheckoutButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("QuoteDetailsPage.CheckOut.Button.Xpath"), 30);

			if (isQuoteDetailsPageCheckoutButtonPresent) {
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"DifferentAccountQuoteDetailsPageDetailsNotDisplayed");
			}

			Assert.assertFalse(isQuoteDetailsPageCheckoutButtonPresent,
					"'Quote create Account'-> " + userName + "'Quote Conformation page' Quote send to Email-> "
							+ strEmailId + "click email link login with-> " + strEmailId
							+ " 'Quote Details page' -> Quote details displayed");

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreateAndVerifyQuoteEmailLinkSendToDifferantAccount_N24(int iTestCaseRow) throws Throwable {

		String strEmailId = "";
		try {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			@SuppressWarnings("unused")
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			String strTempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_TempEmailWebAddress_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
				strTempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_UAT_USA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
				strTempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_UAT_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
				strTempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_QA_USA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);
				strTempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_QA_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);

				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);
				strTempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_PROD_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
			}
			String strTempEmailDomain = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_TempEmailDomain);
			strEmailId = strUserName.replace(strUserName.substring(strUserName.indexOf("@")), strTempEmailDomain);
			// strTempEmailWebAddress = strTempEmailWebAddress + strEmailId;

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);

			quoteCreation(ItemKeyList, strTestCase, strUserName, strPassword,iTestCaseRow);

			String strQuoteNumber = getInstance().getDriver()
					.findElement(
							By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
					.getText();

			int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

			LoginAtCheckoutPage.enter_QuoteConformationPageEmailIdTextBox(strEmailId);
			LoginAtCheckoutPage.click_QuoteConformationPageSendButton();
			HomePage.click_GlobalLogo();
			Thread.sleep(2000);
			LoginGecWebPage.hover_LoginMyAccountCommonButton();
			LoginGecWebPage.click_SignoutButton();
			String strParentWindowId = getInstance().getDriver().getWindowHandle();

			String strTempMailWebWindow = verifyGlobalQuoteMailTemp(strEmailId, strParentWindowId,
					String.valueOf(quoteConfmtonpageQuoteNo), strTempEmailWebAddress);

			Set<String> allWindows = getInstance().getDriver().getWindowHandles();

			for (String string : allWindows) {
				if (!(string.equalsIgnoreCase(strTempMailWebWindow))) {
					getInstance().getDriver().switchTo().window(string);
				}

			}

			LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);

			Reporter.log("<---- 'Quote details page'-> Verify Quote details displayed or not ---->");
			boolean isQuoteDetailsPageCheckoutButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("QuoteDetailsPage.CheckOut.Button.Xpath"), 30);

			if (isQuoteDetailsPageCheckoutButtonPresent) {
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"DifferentAccountQuoteDetailsPageDetailsNotDisplayed");
			}

			Assert.assertFalse(isQuoteDetailsPageCheckoutButtonPresent,
					"'Quote create Account'-> " + strUserName + "'Quote Conformation page' Quote send to Email-> "
							+ strEmailId + "click email link login with-> " + strEmailId
							+ " 'Quote Details page' -> Quote details displayed");

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  quoteCreation(String ItemKeyList, String strTestCase, String userName, String password,int iTestCaseRow)
			throws Throwable, ParseException, InterruptedException {
		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding items into cart and Clicking on get quote link");

			SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
			ViewCartPage.click_ViewShoppingCartGetQuoteButton();
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		} else {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

			ViewCartPage.click_ViewShoppingCartGetQuoteButton();
		}

		CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);
	}

	public  static void  verifyGlobalQuoteMail(String strEmailId, String strParentWindowId, String quoteNumber)
			throws ParseException, InterruptedException {

		// boolean isLoginPagePresent = false;
		boolean isGlobalMailSubjectContainsQuoteNumber = false;
		int loopCount = 1;

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);

		String strTempMailWebWindow = getInstance().getDriver().getWindowHandle();

		getInstance().getDriver().switchTo().window(strParentWindowId).close();
		getInstance().getDriver().switchTo().window(strTempMailWebWindow);

		getInstance().getDriver().get(PropertyLoader.getInstance().getProperty("TempMail.Webaddress"));

		// * go to your temporary mail button
		TempEmailPage.click_goToYourTempMailButton();

		TempEmailPage.enter_EmailIdInTextBox(strEmailId);

		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
				"EmailIdtextfield");
		do {
			Thread.sleep(1000);

			boolean isGoogleAdsenseInboxPresent = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("TempMail.GoogleAdsenseInboxurl"));
			if (isGoogleAdsenseInboxPresent) {
				getInstance().getDriver().navigate().refresh();
				TempEmailPage.enter_EmailIdInTextBox(strEmailId);

				CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("TempMail.EmailIdtextfield")), Keys.ENTER,
						"EmailIdtextfield");
			}
			getInstance().getDriver().navigate().refresh();

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList"), 80);

			List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectList")));

			for (int i = 0; i < mailSubjectList.size(); i++) {

				isGlobalMailSubjectContainsQuoteNumber = CommonMethods
						.getStringTrimmingSpaces(TempEmailPage.get_MailSubject(i + 1).getText()).contains(quoteNumber);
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
				if (isGlobalMailSubjectContainsQuoteNumber) {
					TempEmailPage.get_ShowHtmlVersionText(i + 1).click();

					// * click here to login and place order link
					TempEmailPage.click_ClickHereToLoginAndPlaceOrderLink();

					// isLoginPagePresent =
					// CommonMethods.waitTillElementIsVisible(driver,
					// "xpath==" +
					// PropertyLoader.getInstance().getProperty("account.login.loginusername"),
					// 30);
					break;
				}

			}

			loopCount++;
		} while (!isGlobalMailSubjectContainsQuoteNumber && loopCount < 20);
		if (loopCount == 20) {
			System.out.println("Unable to receive Quote conformation mail...");
			Assert.assertTrue(false, "Quote conformation mail received");

		}
	}

	public static   String verifyGlobalQuoteMailTemp(String strEmailId, String strParentWindowId, String quoteNumber,
			String tempEmailWebAddress) throws ParseException, InterruptedException {

		// boolean isLoginPagePresent = false;
		boolean isGlobalMailSubjectContainsQuoteNumber = false;
		int loopCount = 1;

		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		Thread.sleep(2000);
		String strTempMailWebWindow = getInstance().getDriver().getWindowHandle();
		// driver.switchTo().window(strParentWindowId).close();

		getInstance().getDriver().switchTo().window(strTempMailWebWindow);
		Thread.sleep(3000);
		getInstance().getDriver().get(tempEmailWebAddress);

		do {
			Thread.sleep(1000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp"), 80);

			List<WebElement> mailSubjectList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailSubjectListTemp")));

			for (int i = 0; i < mailSubjectList.size(); i++) {

				isGlobalMailSubjectContainsQuoteNumber = CommonMethods
						.getStringTrimmingSpaces(TempEmailPage.get_MailSubjectTemp(i + 1).getText())
						.contains(quoteNumber);

				if (isGlobalMailSubjectContainsQuoteNumber) {
					TempEmailPage.get_MailSubjectTemp(i + 1).click();
					Thread.sleep(2000);
					WebElement frameElement = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("TempMail.MailBodyFrame")),
							"Frame Element");
					getInstance().getDriver().switchTo().frame(frameElement);
					Thread.sleep(1000);
					// * click here to login and place order link
					// TempEmailPage.click_ClickHereToLoginAndPlaceOrderLink();

					TempEmailPage.click_ClickHereToLoginAndPlaceOrderLinkTemp();

					// isLoginPagePresent =
					// CommonMethods.waitTillElementIsVisible(driver,
					// "xpath==" +
					// PropertyLoader.getInstance().getProperty("account.login.loginusername"),
					// 30);
					break;
				}

			}

			loopCount++;
		} while (!isGlobalMailSubjectContainsQuoteNumber && loopCount < 40);
		if (loopCount == 40) {
			System.out.println("Unable to receive Quote conformation mail...");
			Assert.assertTrue(false, "Quote conformation mail received");

		}

		return strTempMailWebWindow;
	}

	public  static void  verifyPartialQuoteFunctionality(int iTestCaseRow) throws Throwable {
		String ItemKeyList = "";
		String strOutOfStockItemKey = "";
		String strPcsUserName = "";
		String strPcsPassword = "";
		int loopCount = 1;
		int outOfStockCountItem = 1;
		String pcsWindow = "";
		String pcsLoginWindow = "";
		SoftAssert objSA = new SoftAssert();
		boolean isPartialQuoteMsgPresent = false;
		boolean isOutOfStockItemPresent = false;
		boolean isOutOfStockItemAlreadyOutOfStock = false;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_SearchKey_QA);
				strPcsUserName = PropertyLoader.getInstance().getProperty("PcsLoginpage.Login.Username");
				strPcsPassword = PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.Password");
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_Password_QA_CA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation.Col_SearchKey_QA_CA);
				strPcsUserName = PropertyLoader.getInstance().getProperty("PcsLoginpage.Login.CAUsername");
				strPcsPassword = PropertyLoader.getInstance().getProperty("PcsLoginpage.PasswordField.CAPassword");
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String[] itemKeyArrray = {};

			itemKeyArrray = ItemKeyList.split(",");

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String webWindow = getInstance().getDriver().getWindowHandle();
			System.out.println("webWindow:- " + webWindow);
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding items into cart and Clicking on get quote link");
				for (int i = 0; i < itemKeyArrray.length; i++) {
					strOutOfStockItemKey = itemKeyArrray[0];

					if (i == 0) {

						HomePage.enter_SearchBarTextBox(itemKeyArrray[i]);

						HomePage.click_SearchBarButton();

						isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 5);
						if (isOutOfStockItemPresent) {
							pcsLoginWindow = PcsAction.pcsLoginToPcsHomePageRedirectionFlow(strPcsUserName,
									strPcsPassword, webWindow);
							getInstance().getDriver().switchTo()
									.frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));

							pcsWindow = getInstance().getDriver().getWindowHandle();

							Thread.sleep(1000);
							PcsPage.enter_Searchbox(
									PropertyLoader.getInstance().getProperty("PcshomePage.ProductCatalogText"));

							PcsPage.click_ProductCatalog();
							PcsPage.enter_ProductCatalogSearchBy(strOutOfStockItemKey);
							PcsPage.click_ProductCatalogSubmit();
							CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance().getProperty(
											"Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")));

							CommonMethods.clickElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance().getProperty(
											"Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")),
									"WebOutofStockItemCheckbox");

							PcsPage.click_ProductCatalogSaveButton();
							Thread.sleep(500);
							getInstance().getDriver().switchTo().alert().accept();

							getInstance().getDriver().switchTo().window(webWindow);

							isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
									+ PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"),
									3);
							while (isOutOfStockItemPresent && outOfStockCountItem <= 8) {
								getInstance().getDriver().navigate().refresh();
								isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
										"xpath==" + PropertyLoader.getInstance()
												.getProperty("SearchResultPage.OutofStockItemtext"),
										5);

								outOfStockCountItem++;
							}
							isOutOfStockItemAlreadyOutOfStock = true;
						}

					}

					SearchResultAction.multipleItemsAddToCart(itemKeyArrray[i], 1, 1);

				}

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();
				for (int i = 0; i < itemKeyArrray.length; i++) {
					strOutOfStockItemKey = itemKeyArrray[0];

					if (i == 0) {

						HomePage.enter_SearchBarTextBox(itemKeyArrray[i]);

						HomePage.click_SearchBarButton();

						isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 5);
						if (isOutOfStockItemPresent) {
							pcsLoginWindow = PcsAction.pcsLoginToPcsHomePageRedirectionFlow(strPcsUserName,
									strPcsPassword, webWindow);
							getInstance().getDriver().switchTo()
									.frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));

							pcsWindow = getInstance().getDriver().getWindowHandle();

							Thread.sleep(1000);
							PcsPage.enter_Searchbox(
									PropertyLoader.getInstance().getProperty("PcshomePage.ProductCatalogText"));

							PcsPage.click_ProductCatalog();
							PcsPage.enter_ProductCatalogSearchBy(strOutOfStockItemKey);
							PcsPage.click_ProductCatalogSubmit();
							CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance().getProperty(
											"Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")));

							CommonMethods.clickElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance().getProperty(
											"Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")),
									"WebOutofStockItemCheckbox");

							PcsPage.click_ProductCatalogSaveButton();
							Thread.sleep(500);
							getInstance().getDriver().switchTo().alert().accept();

							getInstance().getDriver().switchTo().window(webWindow);

							isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
									+ PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"),
									3);
							while (isOutOfStockItemPresent && outOfStockCountItem <= 50) {
								getInstance().getDriver().navigate().refresh();
								isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
										"xpath==" + PropertyLoader.getInstance()
												.getProperty("SearchResultPage.OutofStockItemtext"),
										5);

								outOfStockCountItem++;
							}
							isOutOfStockItemAlreadyOutOfStock = true;
						}

					}

					SearchResultAction.multipleItemsAddToCart(itemKeyArrray[i], 1, 1);

				}
				ViewCartPage.click_ViewShoppingCartGetQuoteButton();
			}

			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);
			if (!isOutOfStockItemAlreadyOutOfStock) {
				pcsLoginWindow = PcsAction.pcsLoginToPcsHomePageRedirectionFlow(strPcsUserName, strPcsPassword,
						webWindow);
			} else {
				getInstance().getDriver().switchTo().window(pcsWindow);
			}
			getInstance().getDriver().switchTo().frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));

			pcsWindow = getInstance().getDriver().getWindowHandle();

			System.out.println("pcsWindow:- " + pcsWindow);
			if (!isOutOfStockItemAlreadyOutOfStock) {
				PcsPage.enter_Searchbox(PropertyLoader.getInstance().getProperty("PcshomePage.ProductCatalogText"));
				PcsPage.click_ProductCatalog();
				PcsPage.enter_ProductCatalogSearchBy(strOutOfStockItemKey);
				PcsPage.click_ProductCatalogSubmit();
			}
			PcsPage.checkBox_WebOutOfStockItemCheckbox();

			PcsPage.click_ReleaseDateCalenderIcon();

			Thread.sleep(1000);

			Set<String> windowListAftrClickOnCalenderIcon = getInstance().getDriver().getWindowHandles();

			System.out.println(
					"WindowList after click on release date calender icon----> " + windowListAftrClickOnCalenderIcon);
			for (String string : windowListAftrClickOnCalenderIcon) {

				if (!(string.equals(webWindow) || string.equals(pcsLoginWindow) || string.equals(pcsWindow))) {

					getInstance().getDriver().switchTo().window(string);

					CommonMethods.getCurrentMonthDayYear();

					PcsPage.click_ProductCatalogReleaseDateCalenderDate();

					getInstance().getDriver().switchTo().window(pcsWindow);
					getInstance().getDriver().switchTo()
							.frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));
					Thread.sleep(1000);
					PcsPage.click_ProductCatalogSaveButton();
					Thread.sleep(500);
					getInstance().getDriver().switchTo().alert().accept();
					getInstance().getDriver().switchTo().window(webWindow);

					String strQuoteNumber = getInstance().getDriver()
							.findElement(By.xpath(
									PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
							.getText();

					int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

					CompleteOrderPage.click_ViewQuoteStatus();

					Reporter.log("'Quote details page'-> Verify Partial quote message present or not.");
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
							+ PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber"),
							50);

					String strQuoteDetailsQuoteNumber = getInstance().getDriver().findElement(By.xpath(
							PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")))
							.getText();

					objSA.assertEquals(strQuoteDetailsQuoteNumber, String.valueOf(quoteConfmtonpageQuoteNo),
							"Quote-> 'Quote conformation page'-> " + String.valueOf(quoteConfmtonpageQuoteNo)
									+ " 'Quote details page'" + strQuoteDetailsQuoteNumber + " Matched");

					isPartialQuoteMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Quoteretrivepage.PartialQuoteMsg"),
							10);

					while (!isPartialQuoteMsgPresent && loopCount <= 20) {

						getInstance().getDriver().navigate().refresh();
						Thread.sleep(500);
						isPartialQuoteMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath=="
										+ PropertyLoader.getInstance().getProperty("Quoteretrivepage.PartialQuoteMsg"),
								30);

						loopCount++;

					}

					String strPartialQuoteMsg = CompleteOrderPage.get_QuoteDetailsPagePartialQuoteMsg().getText();

					System.out.println("Partial Quote Msg on web-> " + strPartialQuoteMsg);
					Reporter.log("Partial Quote Msg on web-> " + strPartialQuoteMsg);
					boolean isPartialQuoteMsgCorrect = strPartialQuoteMsg
							.contains(PropertyLoader.getInstance().getProperty("Quoteretrivepage.PartialQuoteMsgText"));
					objSA.assertTrue(isPartialQuoteMsgCorrect, "Quote detailes page-> Partial quote message-> "
							+ strPartialQuoteMsg + " displayed as per requirement");
					// String strItemDetailesItemGridXpath =
					// PropertyLoader.getInstance()
					// .getProperty("Quoteretrivepage.ItemDetails.ItemGrid");
					// List<WebElement> ItemDetailsItemGridList =
					// CommonMethods.getAllElements(getInstance().getDriver(),
					// By.xpath(strItemDetailesItemGridXpath));
					//
					// for (int i = 1; i <= ItemDetailsItemGridList.size(); i++)
					// {
					//
					// String strItemDetailsItemKey = CompleteOrderPage
					// .get_QuoteDetailsPageItemDetailsItemKey(strItemDetailesItemGridXpath,
					// i).getText();
					//
					// objSA.assertFalse(strOutOfStockItemKey.equalsIgnoreCase(strItemDetailsItemKey),
					// "'Quote details page'-> Item details section-> Out of
					// stock item present");
					//
					// }

					CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid"), 30);
					String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

					List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(strReviewOrderItemDetailsGridXpath));

					for (int i = 1; i <= ReviewOrderItemDetailsGridList.size(); i++) {

						String strItemDetailsItemKey = CompleteOrderPage
								.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

						objSA.assertFalse(strOutOfStockItemKey.equalsIgnoreCase(strItemDetailsItemKey),
								"'Quote details page'-> Item details section-> Out of stock item present");

					}

					getInstance().getDriver().switchTo().window(pcsWindow);

					getInstance().getDriver().switchTo()
							.frame(PropertyLoader.getInstance().getProperty("Pcshomepage.framename"));
					Thread.sleep(1000);
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")));

					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")),
							"WebOutofStockItemCheckbox");

					PcsPage.click_ProductCatalogSaveButton();
					Thread.sleep(500);
					getInstance().getDriver().switchTo().alert().accept();

					break;

				}

			}
			objSA.assertAll();
		} catch (

		Throwable e) {
			e.printStackTrace();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderAndCancelAtOrderDetailsPage(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		String strReasonForCancellationListBox = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellationListBox");
		String strReasonForCancellationReasonList = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellation.ReasonList");
		boolean isCancelledOrderStatusPresent = false;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA_CA);
			}

			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.completeSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _12June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			OrderConformationPage.click_ViewOrderDetails();
			Thread.sleep(5000);
			OrderHistorySearchPage.click_OrderDetailsCancelOrder();
			OrderHistorySearchAction.orderCancellationFlow(strReasonForCancellationListBox,
					strReasonForCancellationReasonList);

			String strOrderDetailspgOrderStatus = OrderHistorySearchPage.get_OrderDetailsOrderStatus().getText();
			System.out.println("strOrderDetailspgOrderStatus--> " + strOrderDetailspgOrderStatus);
			isCancelledOrderStatusPresent = strOrderDetailspgOrderStatus.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("OrderHistory.CancelledItemOrderStatus"));
			Assert.assertTrue(isCancelledOrderStatusPresent, "'Order history page' order status changed to cancelled");

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderWithAutoPopulatedFreightCarrier(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		Map<String, String> freightDetails = new HashMap<String, String>();
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey);
			String strCarrierName = "";
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);
			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);

			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			boolean isTestCaseContainsUPS = strTestCase.toLowerCase().contains("UPS".toLowerCase());

			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
				AccountManagementPage.click_NewAddressLink();
				if (isTestCaseContainsUPS) {
					strCarrierName = PropertyLoader.getInstance().getProperty("GroundCarreirText");
				} else {
					strCarrierName = PropertyLoader.getInstance().getProperty("FreightCarreirText");
				}

				freightDetails = AccountManagementAction.AddNewAddressWithFreightCarrierDetails(iTestCaseRow,
						strCarrierName);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			// Reporter.log("Verifying Address as " + addressType);
			// CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			String freightCarrierListBox = PropertyLoader.getInstance()
					.getProperty("CheckoutPage.FreightCarrierListBox.xpath");

			boolean isFreightCarrierSectionAutoPopulated = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Completeorderpage.FreightCarrierSction"), 30);
			Assert.assertTrue(isFreightCarrierSectionAutoPopulated,
					"Account mgmt--> add address with '" + strCarrierName + "' details--> 'Complete order page'--> '"
							+ strCarrierName + "' details auto populated");
			subTCList.add("Account mgmt--> add address with '" + strCarrierName
					+ "' details--> 'Complete order page'--> '" + strCarrierName
					+ "' details auto populated--> Status=>  " + isFreightCarrierSectionAutoPopulated);
			objSA.assertTrue(isFreightCarrierSectionAutoPopulated, "Account mgmt--> add address with '" + strCarrierName
					+ "' details--> 'Complete order page'--> '" + strCarrierName + "' details auto populated");
			String strAccmgmtFreightCarrierName = freightDetails.get("Carrier name");
			System.out.println("strAccmgmtFreightCarrierName--> " + strAccmgmtFreightCarrierName);

			String strAccmgmtFreightAccountNumber = freightDetails.get("Carrier account number");
			System.out.println("strAccmgmtFreightAccountNumber--> " + strAccmgmtFreightAccountNumber);

			String strAccmgmtFreightCarrierPhoneNum = freightDetails.get("Carrier phone number");
			System.out.println("strAccmgmtFreightCarrierPhoneNum--> " + strAccmgmtFreightCarrierPhoneNum);

			String strAccmgmtFreightCarrierPhoneNumExt = freightDetails.get("Carrier phone number ext");
			System.out.println("strAccmgmtFreightCarrierPhoneNumExt--> " + strAccmgmtFreightCarrierPhoneNumExt);

			Reporter.log("Verify '" + strCarrierName
					+ " details'---> 'Acount mgmt--> add address and 'complete order page' match or not");
			String strFreightCarrierName = CompleteOrderPage.get_FrieghtCarrierName(freightCarrierListBox).getText();
			Reporter.log("'Complete order page'--> Freight carrier name--> " + strFreightCarrierName);
			objSA.assertTrue(strFreightCarrierName.equalsIgnoreCase(strAccmgmtFreightCarrierName),
					"'freight carrier name'--> 'Account mgmgt page'--> add address--> " + strAccmgmtFreightCarrierName
							+ " and 'complete order page'--> " + strFreightCarrierName + " match");
			String strFreightCarrierAccountNumber = CompleteOrderPage.get_FrieghtCarrierAccountNumber()
					.getAttribute("value");
			Reporter.log(
					"'Complete order page'--> Freight carrier account number--> " + strFreightCarrierAccountNumber);

			objSA.assertTrue(strFreightCarrierAccountNumber.equalsIgnoreCase(strAccmgmtFreightAccountNumber),
					"'freight carrier account number'--> 'Account mgmgt page'--> add address-->"
							+ strAccmgmtFreightAccountNumber + " and 'complete order page'--> "
							+ strFreightCarrierAccountNumber + " match");

			String strFreightCarrierPhoneExt = CompleteOrderPage.get_FrieghtCarrierPhoneNumext().getAttribute("value");

			Reporter.log("'Complete order page'--> Freight carrier phone number ext --> " + strFreightCarrierPhoneExt);
			objSA.assertTrue(strFreightCarrierPhoneExt.equalsIgnoreCase(strAccmgmtFreightCarrierPhoneNumExt),
					"'freight carrier phone number ext'--> 'Account mgmgt page'--> add address--> "
							+ strAccmgmtFreightCarrierPhoneNumExt + " and 'complete order page'"
							+ strFreightCarrierPhoneExt + " match");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			Reporter.log("Verify 'Order conformation page'--> Shipping method details match or not");
			String strOrderConfFreigtCarrierName = CompleteOrderPage.get_OrderConfomPgFrieghtCarrierName().getText();

			Reporter.log("'Order conformation page'--> Shipping method--> Freight carrier name--> "
					+ strOrderConfFreigtCarrierName);
			objSA.assertTrue(strOrderConfFreigtCarrierName.equalsIgnoreCase(strFreightCarrierName),
					"Frieght carrier name--> 'complete order page'--> " + strFreightCarrierName
							+ " and 'Order conformation page'" + strOrderConfFreigtCarrierName + " match");
			String strOrderConfFreigtCarrierAccountNum = CompleteOrderPage.get_OrderConfomPgFrieghtCarrierAccountNum()
					.getText();

			Reporter.log("'Order conformation page'--> Shipping method--> Freight carrier account number--> "
					+ strOrderConfFreigtCarrierAccountNum);
			strOrderConfFreigtCarrierAccountNum = strOrderConfFreigtCarrierAccountNum
					.substring((strOrderConfFreigtCarrierAccountNum.indexOf(":") + 1)).trim();

			objSA.assertTrue(strOrderConfFreigtCarrierAccountNum.equalsIgnoreCase(strFreightCarrierAccountNumber),
					"Frieght carrier account number --> 'complete order page'--> " + strFreightCarrierAccountNumber
							+ " and 'Order conformation page'" + strOrderConfFreigtCarrierAccountNum + " match");
			String strOrderConfFreigtCarrierPhoneNum = CompleteOrderPage.get_OrderConfomPgFrieghtCarrierPhoneNum()
					.getText();

			Reporter.log("'Order conformation page'--> Shipping method--> Freight carrier phone number--> "
					+ strOrderConfFreigtCarrierPhoneNum);
			strOrderConfFreigtCarrierPhoneNum = strOrderConfFreigtCarrierPhoneNum
					.substring((strOrderConfFreigtCarrierPhoneNum.indexOf(":") + 1)).trim();

			strAccmgmtFreightCarrierPhoneNum = strAccmgmtFreightCarrierPhoneNum.replaceAll("[()-]", "").trim();

			objSA.assertTrue(strOrderConfFreigtCarrierPhoneNum.equalsIgnoreCase(strAccmgmtFreightCarrierPhoneNum),
					"Frieght carrier phone number --> 'Account mgmt page'--> " + strAccmgmtFreightCarrierPhoneNum
							+ " and 'Order conformation page'" + strOrderConfFreigtCarrierPhoneNum + " match");

			String strOrderConfFreigtCarrierPhoneNumExt = CompleteOrderPage.get_OrderConfomPgFrieghtCarrierPhoneNumExt()
					.getText();

			strOrderConfFreigtCarrierPhoneNumExt = strOrderConfFreigtCarrierPhoneNumExt
					.substring((strOrderConfFreigtCarrierPhoneNumExt.indexOf(":") + 1)).trim();
			Reporter.log("'Order conformation page'--> Shipping method--> Freight carrier phone number ext--> "
					+ strOrderConfFreigtCarrierPhoneNumExt);

			objSA.assertTrue(strOrderConfFreigtCarrierPhoneNumExt.equalsIgnoreCase(strFreightCarrierPhoneExt),
					"Frieght carrier phone number ext--> 'complete order page'--> " + strFreightCarrierPhoneExt
							+ " and 'Order conformation page'" + strOrderConfFreigtCarrierPhoneNumExt + " match");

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

	public  static void  placeOrderWithAutoPopulatedFreightCarrier_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		Map<String, String> freightDetails = new HashMap<String, String>();
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		try {

			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}
			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout_N24.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			boolean isTestCaseContainsUPS = strTestCase.toLowerCase().contains("UPS".toLowerCase());
			boolean isUseSugguestedButtonClick = true;
			boolean flagAddThisShippAddToMyList = true;
			boolean flagSetAsDefaultAddress = true;
			boolean isSameAsShipping = true;
			boolean flagSetCCForFutureUse = true;
			boolean flagSetDefaultPaymentMethod = true;
			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
				AccountManagementPage.click_NewAddressLink();
				if (isTestCaseContainsUPS) {
					strCarrierName = PropertyLoader.getInstance().getProperty("GroundCarreirText");
				} else {
					strCarrierName = PropertyLoader.getInstance().getProperty("FreightCarreirText");
				}

				// freightDetails =
				// AccountManagementAction.AddNewAddressWithFreightCarrierDetails(iTestCaseRow,
				// strCarrierName);

				freightDetails = CompleteOrderAction.AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName,
						strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
						isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
						strCarrierName, "", "");

				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			// Reporter.log("Verifying Address as " + addressType);
			// CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			String freightCarrierListBox = PropertyLoader.getInstance()
					.getProperty("CheckoutPage.FreightCarrierListBox.xpath");

			boolean isFreightCarrierSectionAutoPopulated = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Completeorderpage.FreightCarrierSction"), 30);
			Assert.assertTrue(isFreightCarrierSectionAutoPopulated,
					"Account mgmt--> add address with '" + strCarrierName + "' details--> 'Complete order page'--> '"
							+ strCarrierName + "' details auto populated");
			subTCList.add("Account mgmt--> add address with '" + strCarrierName
					+ "' details--> 'Complete order page'--> '" + strCarrierName
					+ "' details auto populated--> Status=>  " + isFreightCarrierSectionAutoPopulated);
			objSA.assertTrue(isFreightCarrierSectionAutoPopulated, "Account mgmt--> add address with '" + strCarrierName
					+ "' details--> 'Complete order page'--> '" + strCarrierName + "' details auto populated");
			String strAccmgmtFreightCarrierName = freightDetails.get("Carrier name");
			System.out.println("strAccmgmtFreightCarrierName--> " + strAccmgmtFreightCarrierName);

			String strAccmgmtFreightAccountNumber = freightDetails.get("Carrier account number");
			System.out.println("strAccmgmtFreightAccountNumber--> " + strAccmgmtFreightAccountNumber);

			String strAccmgmtFreightCarrierPhoneNum = freightDetails.get("Carrier phone number");
			System.out.println("strAccmgmtFreightCarrierPhoneNum--> " + strAccmgmtFreightCarrierPhoneNum);

			String strAccmgmtFreightCarrierPhoneNumExt = freightDetails.get("Carrier phone number ext");
			System.out.println("strAccmgmtFreightCarrierPhoneNumExt--> " + strAccmgmtFreightCarrierPhoneNumExt);

			Reporter.log("Verify '" + strCarrierName
					+ " details'---> 'Acount mgmt--> add address and 'complete order page' match or not");
			String strFreightCarrierName = CompleteOrderPage.get_FrieghtCarrierName(freightCarrierListBox).getText();
			Reporter.log("'Complete order page'--> Freight carrier name--> " + strFreightCarrierName);
			objSA.assertTrue(strFreightCarrierName.equalsIgnoreCase(strAccmgmtFreightCarrierName),
					"'freight carrier name'--> 'Account mgmgt page'--> add address--> " + strAccmgmtFreightCarrierName
							+ " and 'complete order page'--> " + strFreightCarrierName + " match");
			String strFreightCarrierAccountNumber = CompleteOrderPage.get_FrieghtCarrierAccountNumber()
					.getAttribute("value");
			Reporter.log(
					"'Complete order page'--> Freight carrier account number--> " + strFreightCarrierAccountNumber);

			objSA.assertTrue(strFreightCarrierAccountNumber.equalsIgnoreCase(strAccmgmtFreightAccountNumber),
					"'freight carrier account number'--> 'Account mgmgt page'--> add address-->"
							+ strAccmgmtFreightAccountNumber + " and 'complete order page'--> "
							+ strFreightCarrierAccountNumber + " match");

			String strFreightCarrierPhoneExt = CompleteOrderPage.get_FrieghtCarrierPhoneNumext().getAttribute("value");

			Reporter.log("'Complete order page'--> Freight carrier phone number ext --> " + strFreightCarrierPhoneExt);
			objSA.assertTrue(strFreightCarrierPhoneExt.equalsIgnoreCase(strAccmgmtFreightCarrierPhoneNumExt),
					"'freight carrier phone number ext'--> 'Account mgmgt page'--> add address--> "
							+ strAccmgmtFreightCarrierPhoneNumExt + " and 'complete order page'"
							+ strFreightCarrierPhoneExt + " match");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			// CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, "", strCardHolderName, strAddressLine1,
					strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping, flagSetCCForFutureUse,
					flagSetDefaultPaymentMethod, "", "");
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			Reporter.log("Verify 'Order conformation page'--> Shipping method details match or not");
			String strOrderConfFreigtCarrierName = CompleteOrderPage.get_OrderConfomPgFrieghtCarrierName().getText();

			Reporter.log("'Order conformation page'--> Shipping method--> Freight carrier name--> "
					+ strOrderConfFreigtCarrierName);
			objSA.assertTrue(strOrderConfFreigtCarrierName.equalsIgnoreCase(strFreightCarrierName),
					"Frieght carrier name--> 'complete order page'--> " + strFreightCarrierName
							+ " and 'Order conformation page'" + strOrderConfFreigtCarrierName + " match");
			String strOrderConfFreigtCarrierAccountNum = CompleteOrderPage.get_OrderConfomPgFrieghtCarrierAccountNum()
					.getText();

			Reporter.log("'Order conformation page'--> Shipping method--> Freight carrier account number--> "
					+ strOrderConfFreigtCarrierAccountNum);
			strOrderConfFreigtCarrierAccountNum = strOrderConfFreigtCarrierAccountNum
					.substring((strOrderConfFreigtCarrierAccountNum.indexOf(":") + 1)).trim();

			objSA.assertTrue(strOrderConfFreigtCarrierAccountNum.equalsIgnoreCase(strFreightCarrierAccountNumber),
					"Frieght carrier account number --> 'complete order page'--> " + strFreightCarrierAccountNumber
							+ " and 'Order conformation page'" + strOrderConfFreigtCarrierAccountNum + " match");
			String strOrderConfFreigtCarrierPhoneNum = CompleteOrderPage.get_OrderConfomPgFrieghtCarrierPhoneNum()
					.getText();

			Reporter.log("'Order conformation page'--> Shipping method--> Freight carrier phone number--> "
					+ strOrderConfFreigtCarrierPhoneNum);
			strOrderConfFreigtCarrierPhoneNum = strOrderConfFreigtCarrierPhoneNum
					.substring((strOrderConfFreigtCarrierPhoneNum.indexOf(":") + 1)).trim();

			strAccmgmtFreightCarrierPhoneNum = strAccmgmtFreightCarrierPhoneNum.replaceAll("[()-]", "").trim();

			objSA.assertTrue(strOrderConfFreigtCarrierPhoneNum.equalsIgnoreCase(strAccmgmtFreightCarrierPhoneNum),
					"Frieght carrier phone number --> 'Account mgmt page'--> " + strAccmgmtFreightCarrierPhoneNum
							+ " and 'Order conformation page'" + strOrderConfFreigtCarrierPhoneNum + " match");

			String strOrderConfFreigtCarrierPhoneNumExt = CompleteOrderPage.get_OrderConfomPgFrieghtCarrierPhoneNumExt()
					.getText();

			strOrderConfFreigtCarrierPhoneNumExt = strOrderConfFreigtCarrierPhoneNumExt
					.substring((strOrderConfFreigtCarrierPhoneNumExt.indexOf(":") + 1)).trim();
			Reporter.log("'Order conformation page'--> Shipping method--> Freight carrier phone number ext--> "
					+ strOrderConfFreigtCarrierPhoneNumExt);

			objSA.assertTrue(strOrderConfFreigtCarrierPhoneNumExt.equalsIgnoreCase(strFreightCarrierPhoneExt),
					"Frieght carrier phone number ext--> 'complete order page'--> " + strFreightCarrierPhoneExt
							+ " and 'Order conformation page'" + strOrderConfFreigtCarrierPhoneNumExt + " match");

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

	public  static void  PlaceOrderWithValidatePDPAutoreorderSubscriptionMsg(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
				ProductDetailsPage.click_AutoReorderButton();
				ProductDetailsAction.createAutoReorderSubscription("");
				Thread.sleep(2000);
				ProductDetailsPage.click_AutoReorderModelCloseIcon();
				Reporter.log(
						"<-----PDP--> Create 'autoreorder' subscription--> 'Auto reorder subscription' msg present or not----->");
				boolean isPDPAutoReorderSubscriptionMsgPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.AutoReorderSubscriptionMsg"), 10);

				Assert.assertTrue(isPDPAutoReorderSubscriptionMsgPresent,
						"PDP--> Create 'Autoreorder' subscription--> 'Auto reorder subscription' msg present");

				Reporter.log(
						"PDP--> Autoreorder subscription msg at web--> " + CommonMethods
								.getElement(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("ProductDetailsPage.AutoReorderSubscriptionMsg")),
										"")
								.getText());
				ViewCartPage.click_ViewCartImage();
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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

				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
				ProductDetailsPage.click_AutoReorderButton();
				ProductDetailsAction.createAutoReorderSubscription("");
				Thread.sleep(2000);
				ProductDetailsPage.click_AutoReorderModelCloseIcon();
				Reporter.log(
						"<-----PDP--> Create 'autoreorder' subscription--> 'Auto reorder subscription' msg present or not----->");
				boolean isPDPAutoReorderSubscriptionMsgPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.AutoReorderSubscriptionMsg"), 10);

				Assert.assertTrue(isPDPAutoReorderSubscriptionMsgPresent,
						"PDP--> Create 'autoreorder' subscription--> Auto reorder subscription msg present");

				Reporter.log(
						"PDP--> Autoreorder subscription msg at web--> " + CommonMethods
								.getElement(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("ProductDetailsPage.AutoReorderSubscriptionMsg")),
										"")
								.getText());
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				ViewCartPage.click_ViewCartImage();
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  PlaceOrderWithValidatePDPAutoreorder_PromoApplied_VerifyOrderSummery_Stacking(int iTestCaseRow,
			String testcaseType) throws Throwable {
		int loopCount = 1;
		String strCartSubtotal = "";
		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Promocode_PROD_USA);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_PROD_CANADA);

			}

			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
				ProductDetailsPage.click_AutoReorderButton();
				ProductDetailsAction.createAutoReorderSubscription("");
				Thread.sleep(2000);
				ProductDetailsPage.click_AutoReorderModelCloseIcon();
				Reporter.log(
						"<-----PDP--> Create 'autoreorder' subscription--> 'Auto reorder subscription' msg present or not----->");
				boolean isPDPAutoReorderSubscriptionMsgPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.AutoReorderSubscriptionMsg"), 10);

				Assert.assertTrue(isPDPAutoReorderSubscriptionMsgPresent,
						"PDP--> Create 'Autoreorder' subscription--> 'Auto reorder subscription' msg present");

				Reporter.log(
						"PDP--> Autoreorder subscription msg at web--> " + CommonMethods
								.getElement(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("ProductDetailsPage.AutoReorderSubscriptionMsg")),
										"")
								.getText());
				ViewCartPage.click_ViewCartImage();

				strCartSubtotal = ViewCartAction.verifyPromoCode(strPROMOCode);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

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

				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
				ProductDetailsPage.click_AutoReorderButton();
				ProductDetailsAction.createAutoReorderSubscription("");
				Thread.sleep(2000);
				ProductDetailsPage.click_AutoReorderModelCloseIcon();
				Reporter.log(
						"<-----PDP--> Create 'autoreorder' subscription--> 'Auto reorder subscription' msg present or not----->");
				boolean isPDPAutoReorderSubscriptionMsgPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.AutoReorderSubscriptionMsg"), 10);

				Assert.assertTrue(isPDPAutoReorderSubscriptionMsgPresent,
						"PDP--> Create 'autoreorder' subscription--> Auto reorder subscription msg present");

				Reporter.log(
						"PDP--> Autoreorder subscription msg at web--> " + CommonMethods
								.getElement(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("ProductDetailsPage.AutoReorderSubscriptionMsg")),
										"")
								.getText());
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				ViewCartPage.click_ViewCartImage();

				strCartSubtotal = ViewCartAction.verifyPromoCode_Stacking(false, strPROMOCode, "10");
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			boolean isPromocodeRemoveBtnPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.RemovePromocodeLink"), 15);

			if (isPromocodeRemoveBtnPresent) {
				Reporter.log("Checkout page' -->  promocode applied --> Remove procode ..");
				System.out.println("Checkout page' -->  promocode applied --> Remove procode ..");
				CompleteOrderPage.click_RemovePromocode();
				Thread.sleep(5000);
			}

			CompleteOrderPage.click_HavePromocodeText();

			CompleteOrderPage.enter_PromocodeTf(strPROMOCode);

			CompleteOrderPage.click_ApplyPromocode();

			Reporter.log("<----- Apply promocode--> order summery --> verify promocode applied or not ----->");

			boolean isPromoCodeTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodeText"),
					50);
			objSA.assertTrue(isPromoCodeTextPresentAtOrderSummery,
					"Apply promocode--> order summery --> promocode applied");
			if (isPromoCodeTextPresentAtOrderSummery) {
				String strPromoDiscountAmt = CompleteOrderPage.get_PromocodeDiscountedAmt().getText()
						.replaceAll("[^0-9^-^.]", "");

				Reporter.log("Order summery --> promocode discounted amount at web--> " + strPromoDiscountAmt);
			}

			double OrderSummerySubtotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			System.out.println("OrderSummerySubtotal --> " + OrderSummerySubtotal);
			boolean isSubtotalSame = OrderSummerySubtotal == Double.valueOf(strCartSubtotal);
			System.out.println("Prmocode--> " + strPROMOCode + " Subtotal--> 'View cart' cart summery --> "
					+ strCartSubtotal + " Checkout page -->  Order summery--> " + OrderSummerySubtotal);
			objSA.assertTrue(isSubtotalSame,
					"Prmocode--> " + strPROMOCode + " Subtotal--> 'View cart' cart summery --> " + strCartSubtotal
							+ " Checkout page -->  Order summery--> " + OrderSummerySubtotal + " match");

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			objSA.assertAll();
		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void placeOrderUncheckCCforFutureUseAndVerifyAtPaymentOptionsPage(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList =
			// PropertyLoader.getInstance().getProperty("AutoreorderList");

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1, strTestCase, subTCList, objSA);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1, strTestCase, subTCList, objSA);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			Map<String, String> cardDetails = CompleteOrderAction.PaymentMethod_NS24(iTestCaseRow, paymentType, true,
					false, false);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			HomePage.click_GlobalLogo();
			Reporter.log(
					"<---- Place order with CC by uncheck 'set CC for future use' option at 'complete order page' verify at account mgmt--> 'Payment options' page CC present or not.--->");

			AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("PAYMENT_OPTIONS");

			Thread.sleep(5000);
			String strCCTileXpath = PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath");

			List<WebElement> CCGridList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strCCTileXpath));

			int CCGridCount = CCGridList.size();
			String strCompleteOrderPgCardNumber = CommonMethods.getStringTrimmingSpaces(cardDetails.get("cardNumber"));

			for (int i = 1; i <= CCGridCount; i++) {

				String strPaymentOptionsCardNumber = CommonMethods.getStringTrimmingSpaces(CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strCCTileXpath + "[" + i + "]"
										+ PropertyLoader.getInstance().getProperty(
												"AccountsHomePage.ManageAccount.PaymentOptions.cardNumber")),
								"")
						.getText());

				Assert.assertFalse(strPaymentOptionsCardNumber.contains(strCompleteOrderPgCardNumber),
						"Card number--> 'Payment options page'--> " + strPaymentOptionsCardNumber
								+ " 'Complete order page'--> " + strCompleteOrderPgCardNumber + " match");

			}
			// boolean isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(driver,
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// if (isAddCardCardExist) {
			// CompleteOrderAction.AddCC(iTestCaseRow, true,
			// PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA"));
			// } else {
			// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
			//
			// CompleteOrderAction.AddCC(iTestCaseRow, true,
			// PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA"));
			// }
			// // CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  placeOrderAndCancelItemAtOrderDetailsPage(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		int randomIndex = 0;
		boolean isCancelItemLinkPresent = false;

		String strReasonForCancellationListBox = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellationListBox");
		String strReasonForCancellationReasonList = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellation.ReasonList");

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);

			// String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantOrderHistorySearch_ValueDate_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantOrderHistorySearch_ValueDate_N24.Col_SearchKey_UAT_USA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				// zipcode =
				// ExcelUtils.getCellDataInt(iTestCaseRow,ConstantOrderHistorySearch_ValueDate_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantOrderHistorySearch_ValueDate_N24.Col_Zip_PROD_CANADA);

			}
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			Map<String, List<String>> ItemKeylist;
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				ItemKeylist = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 3, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.completeSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();

				ItemKeylist = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 3, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);
			List<String> addedItemList = ItemKeylist.get("itemKeyList");
			CompleteOrderAction.RemoveExtraItemFromReviewOrder(addedItemList);
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			OrderConformationPage.click_ViewOrderDetails();
			Thread.sleep(5000);
			String strOrderItemsTileListXpath = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTileList");

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strOrderItemsTileListXpath,
					30);

			List<WebElement> OrderItemsTileList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strOrderItemsTileListXpath));

			do {
				randomIndex = CommonMethods.getRandomInt(1, OrderItemsTileList.size());
				isCancelItemLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ strOrderItemsTileListXpath + "[" + randomIndex + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTile.CancelItem"),
						10);

				loopCount++;
			} while (!isCancelItemLinkPresent && loopCount < 5);
			String strCancelProductItemKey = OrderHistorySearchPage.get_OrderDetailsMultilineProductItemKey(randomIndex)
					.getText();
			OrderHistorySearchPage.click_OrderDetailsCancelItem(randomIndex);

			OrderHistorySearchAction.orderCancellationFlow(strReasonForCancellationListBox,
					strReasonForCancellationReasonList);
			Reporter.log("'Order Details page'-> Cancel Item -> '" + strCancelProductItemKey
					+ "' verify Item status change to 'cancelled' or not");
			Thread.sleep(3000);
			String strItemStatus = OrderHistorySearchPage.get_OrderDetailsItemStatus(randomIndex).getText();
			boolean isItemStatusChangeToCancelled = strItemStatus.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("OrderHistory.CancelledItemOrderStatus"));

			Assert.assertTrue(isItemStatusChangeToCancelled, "'Order Details page'-> Cancel Item -> '"
					+ strCancelProductItemKey + "' Item status changes to 'cancelled'");
			Reporter.log("'Order Details page'-> Cancel Item -> '" + strCancelProductItemKey
					+ "' Item status at web --> " + strItemStatus);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  verifyRepeatGuestUserValidationMsgAtRegistrationPage(int iTestCaseRow) throws Throwable {

		try {

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);

			}

			CommonMethods.handling_OfferActivation_Frame_lowTimeNew();

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_CreateAccount_Button();
			Reporter.log("'Registration page' => Enter 'Repeat guest' Email id --> validation msg displayed or not");

			CreateNewUserAccountPage.enter_EmailID(userName);

			boolean isValidationMsgDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("account.createAccount.RepeatGuestEmailId.ValidationMsg"),
					15);
			String strValidationMsg = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("account.createAccount.RepeatGuestEmailId.ValidationMsg")),
							"")
					.getText();
			Reporter.log("'Registration page' => Enter 'Repeat guest' Email id --> validation msg at web --> "
					+ strValidationMsg);
			Assert.assertTrue(isValidationMsgDisplayed,
					"'Registration page' => Enter 'Repeat guest' Email id --> validation msg displayed");

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  PlaceOrderWithMasterLockItem(int iTestCaseRow) throws Throwable, ParseException {

		int PDPKeyNumber = 1;
		String strMasterKeyLockerType = "";
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);

		// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CardNumber);
		// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CVC);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);

		}
		String addressType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

		String paymentType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("Checkout".toLowerCase());
		boolean isTestCaseContainExistingKey = strTestCase.toLowerCase().contains("ExistingKey".toLowerCase());
		// boolean isTestCaseContainNewKey =
		// strTestCase.toLowerCase().contains("NewKey".toLowerCase());

		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
			if (isTestCaseContainExistingKey) {
				PDPKeyNumber = Integer.parseInt(
						ProductDetailsAction.selectKeyForMasterLockItem(itemKeyList, isTestCaseContainExistingKey));
			} else {
				strMasterKeyLockerType = ProductDetailsAction.selectKeyForMasterLockItem(itemKeyList,
						isTestCaseContainExistingKey);
			}
			ViewCartPage.click_ViewShoppingCartCheckOutButton();
			Reporter.log("Login to Site...");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		} else {
			Reporter.log("Login to Site...");
			LoginGecWebAction.completeSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

			if (isTestCaseContainExistingKey) {
				PDPKeyNumber = Integer.parseInt(
						ProductDetailsAction.selectKeyForMasterLockItem(itemKeyList, isTestCaseContainExistingKey));
			} else {
				strMasterKeyLockerType = ProductDetailsAction.selectKeyForMasterLockItem(itemKeyList,
						isTestCaseContainExistingKey);
			}
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			ViewCartPage.click_ViewShoppingCartCheckOutButton();
		}

		Reporter.log("Verifying Address as " + addressType);
		CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

		Thread.sleep(1000);
		CompleteOrderAction.verifyStandardShippingOptionsPresent();
		Reporter.log("Verifying Payment Methods for " + paymentType);
		CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

		CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		OrderConformationPage.click_ViewOrderDetails();
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("OrderConfirmationPage.ViewOrderDetails.Itemdetails.MasterKeyText"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("OrderConfirmationPage.ViewOrderDetails.Itemdetails.MasterKeyText")));
		String strMasterKeyNumber = CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("OrderConfirmationPage.ViewOrderDetails.Itemdetails.MasterKeyText")),
						"")
				.getText();
		if (isTestCaseContainExistingKey) {
			Reporter.log("'Order details page'--> verify provided 'key number' present or not");
			int OrderDetailsPgKeyNumber = CommonMethods.getNumericValue(strMasterKeyNumber);
			Reporter.log("'Order details page'--> Master key number -->" + OrderDetailsPgKeyNumber);
			Assert.assertTrue(PDPKeyNumber == OrderDetailsPgKeyNumber, "Master key number--> PDP-->" + PDPKeyNumber
					+ " and 'order details page'--> " + OrderDetailsPgKeyNumber + " match.");
		} else {
			Reporter.log("'Order details page'--> verify Master key New text present or not");
			strMasterKeyNumber = CommonMethods.getStringTrimmingSpaces(strMasterKeyNumber);
			strMasterKeyNumber = strMasterKeyNumber.substring((strMasterKeyNumber.indexOf(':') + 1));
			Reporter.log("'Order details page'--> Master key text -->" + strMasterKeyNumber);
			Assert.assertTrue(strMasterKeyLockerType.equalsIgnoreCase("New"), "Master key Locker type --> PDP-->"
					+ strMasterKeyLockerType + " and 'order details page'--> " + strMasterKeyNumber + " match.");

		}
	}

	public  static Map<String, String> placeOrderAndCancelAtOrderDetailsPage_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		Map<String, String> LoginCredentials = new HashMap<String, String>();
		String strReasonForCancellationListBox = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellationListBox");
		String strReasonForCancellationReasonList = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ReasonForcancellation.ReasonList");
		boolean isCancelledOrderStatusPresent = false;
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
			String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CardName);
			String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);
			String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
			String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
			String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);

			boolean isUseSugguestedButtonClick = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
			boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
			boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
			boolean isSameAsShipping = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isSameAsShipping));
			boolean flagSetCCForFutureUse = Boolean.parseBoolean(
					ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetCCForFutureUse));
			boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_flagSetDefaultPaymentMethod));

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.completeSignIn(strUserName, strPassword);
				ViewCartAction.deleteAllItemsInShoppingCart();

				SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			OrderConformationPage.click_ViewOrderDetails();
			Thread.sleep(5000);
			OrderHistorySearchPage.click_OrderDetailsCancelOrder();
			OrderHistorySearchAction.orderCancellationFlow(strReasonForCancellationListBox,
					strReasonForCancellationReasonList);

			String strOrderDetailspgOrderStatus = OrderHistorySearchPage.get_OrderDetailsOrderStatus().getText();
			System.out.println("strOrderDetailspgOrderStatus--> " + strOrderDetailspgOrderStatus);
			isCancelledOrderStatusPresent = strOrderDetailspgOrderStatus.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("OrderHistory.CancelledItemOrderStatus"));
			Assert.assertTrue(isCancelledOrderStatusPresent, "'Order history page' order status changed to cancelled");
			LoginCredentials.put("username", strUserName);
			LoginCredentials.put("password", strPassword);
		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

		return LoginCredentials;
	}

	public  static void  placeOrderAndVerifyOrderConforamtionMail(int iTestCaseRow) throws Throwable {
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

		tempEmailWebAddress += userName;
		Map<String, String> LoginCredentials = placeOrder_N24(iTestCaseRow);
		getInstance().getDriver().switchTo().newWindow(WindowType.TAB);
		getInstance().getDriver().get(tempEmailWebAddress);
		Reporter.log("<---- Verify 'order conformation'  mail received or not --> ");
		OrderPlacementAction.verifyGlobalOrderConformationMailTemp(LoginCredentials.get("username"));
	}

	public  static void  FlatRate_Shipping_Calculation_At_ViewCartSummery(int iTestCaseRow) {

		String strTestCase;
		int loopCount = 1;
		// ArrayList<String> subTCList = new ArrayList<String>();

		// SoftAssert objSA = new SoftAssert();
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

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

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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


				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

				ViewCartAction.VerifyFlatShippingCalculation();

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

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
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}

			Thread.sleep(1000);

		} catch (Throwable e) {
			Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();
			Reporter.log("Failure cause : Unable to place Order");
			Log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public  static void  navigateThroughQuoteDetailsPageHeaderOptions(int iTestCaseRow) throws Throwable {

		boolean isQuoteExpired = false;
		boolean isValidQuoteFound = false;
		int validQuoteSearchCount = 0;
		String strQuoteTile = "";
		String strRetrieveQuotePageQuoteNum = "";
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Flag);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);

			}

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
				HomePage.click_GlobalLogo();
			} else {

				Reporter.log("Login to Site...");

				LoginGecWebAction.completeSignIn(strEmailId, strPassword);
			}

			Thread.sleep(1000);

			AccountManagementAction.NavigateToAccountAdminPages("QUOTES");
			String strQuoteTileList = PropertyLoader.getInstance()
					.getProperty("accountManagemantPage.RetriveQuotes.QuotesGrid");
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strQuoteTileList));
			List<WebElement> quotesTileList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strQuoteTileList));
			int quoteTileCount = quotesTileList.size();
			System.out.println("quoteTileCount => " + quoteTileCount);
			while (!isValidQuoteFound && validQuoteSearchCount <= 7) {

				int randomQuoteIndex = CommonMethods.getRandomInt(1, quoteTileCount);

				strQuoteTile = strQuoteTileList + "[" + randomQuoteIndex + "]";

				try {
					strRetrieveQuotePageQuoteNum = AccountManagementPage.get_QuoteNumberElement(strQuoteTile).getText();
					System.out.println("strRetrieveQuotePageQuoteNum ---> " + strRetrieveQuotePageQuoteNum);
					isValidQuoteFound = true;
				} catch (Exception e) {
					System.out.println("Quote number is expired");
					isValidQuoteFound = false;

				}

				validQuoteSearchCount++;
			}
			if (isQuoteExpired) {
				Assert.fail("Most of invoices are expired");
			}

			AccountManagementPage.get_QuoteNumberElement(strQuoteTile).click();
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber"),
					50);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")));
			String strQuoteDetailsQuoteNumber = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")),
					"Quote details page quote number").getText().trim();
			Reporter.log("Quote details page --> Quote number --> " + strQuoteDetailsQuoteNumber);
			System.out.println("Quote details page --> Quote number --> " + strQuoteDetailsQuoteNumber);

			switch (strFlag) {
			case "Download":
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.DownloadLink")),
						"Quote details download");
				CommonMethods.verifyDownloadedFileAtLocation_New("quoteKeys_" + strQuoteDetailsQuoteNumber, ".pdf", 60,
						5);
				break;

			case "Print":
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotedetailsPage.PrintLink")),
						"Quote details print");
				Thread.sleep(3000);

				Set<String> windowSet = getInstance().getDriver().getWindowHandles();
				Iterator<String> it = windowSet.iterator();
				String parentid = it.next();
				String childid = it.next();

				// System.out.println("Sandesh_Tracker_18");

				// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
				// "PG_1");

				Reporter.log("Switching to Child Window");

				getInstance().getDriver().switchTo().window(childid);
				Thread.sleep(5000);
				String strQuoteDetailsPrintPageUrl = getInstance().getDriver().getCurrentUrl();
				System.out
						.println("Quote details page -> Quote print preview page URL-> " + strQuoteDetailsPrintPageUrl);
				strQuoteDetailsPrintPageUrl = strQuoteDetailsPrintPageUrl.substring(
						strQuoteDetailsPrintPageUrl.lastIndexOf("/") + 1, strQuoteDetailsPrintPageUrl.indexOf("?"));

				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "Quote Details print preview page");

				boolean isQuoteDetailsPrintPreviewPageDisplayed = strQuoteDetailsPrintPageUrl
						.contains(strQuoteDetailsQuoteNumber);
				Assert.assertTrue(isQuoteDetailsPrintPreviewPageDisplayed,
						"Order number-> " + strQuoteDetailsQuoteNumber + " present at 'printpreview page'");

				Reporter.log("Switching to Parent Window");
				getInstance().getDriver().switchTo().window(parentid);
				break;
			}
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}

	}
}

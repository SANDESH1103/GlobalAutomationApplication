package com.systemax.selenium.action;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
//import java.sql.Statement;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantURL;
import com.systemax.selenium.constants.ConstantVerifyAddToCartFunctionality;
import com.systemax.selenium.constants.ConstantVerifyOrderPlacementForAssembledItem;
import com.systemax.selenium.constants.ConstantViewCartFunctionality_N24;
import com.systemax.selenium.constants.ConstantWarrantyBundlesProduct;
//import com.systemax.selenium.action.OldAction.DBConnectAction;
//import com.systemax.selenium.action.OldAction.LoginAtCheckOutAction;
import com.systemax.selenium.page.AddToCartFunctionalityPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.LoginAtCheckoutPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.VerifyOrderPlacementForAssembledItemPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.SystemaxEmailAccess;
import com.systemax.selenium.utility.WebDrFactory;

@SuppressWarnings("unused")
public class AddToCartFunctionalityAction extends BaseClass{
	

	static boolean SearchTitle = false;
	// static boolean SearchTitleSavedForLater = false;
	static String getItem = null;
	public static String cartLst = null;

	public static void  VerifyAddToCartFunctionality(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		CommonMethods.deleteAllItemsInShoppingCart();

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		Reporter.log("Add Product into Cart");
		Reporter.log("Selecting first Product from 'Shop Categories'");

		String strProductTile = selectProductAndAddtoCart(ConstantURL.prim_cat_Second_product);

		Thread.sleep(1000);

		Reporter.log("Searching " + strProductTile + " At ShoppingCart");
		SearchTitle = searchProductTitleAtShoppingCart(strProductTile);

		Assert.assertTrue(SearchTitle, "Prodcut exist in 'View Cart'");
		Reporter.log("Prodcut exist in 'View Cart'");

	}

	public static void  VerifyAddToCartEmail_PRINTCart(int iTestCaseRow, String testType) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
		}

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);
		Reporter.log("Verifying View Cart Functionality ");
		AddToCartFunctionalityPage.viewCart().click();

		CommonMethods.deleteAllItemsInShoppingCart();

		Reporter.log("Selecting first Product from 'Shop Categories'");
		CommonMethods.AddShopCategoriesItem(ConstantURL.prim_cat_Second_product);

		Reporter.log("Click on addToCart ");
		System.out.println("Click on addToCart ");
		CommonMethods.addToCart();

		Thread.sleep(500);

		Reporter.log("Clicking on 'CheckOut' Btn");
		CommonMethods.checkOutBtn();

		if (testType.equalsIgnoreCase("PRINT")) {
			Reporter.log("Clicking on 'PrintCart' Link");

			boolean isPrintCartLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@id='print-cart']", 2);

			System.out.println("isPrintCartLinkExist=> " + isPrintCartLinkExist);
			Assert.assertTrue(isPrintCartLinkExist, "PrintCart Link Exist");
			Reporter.log("'PrintCart' Link Verified");
			// As click on Print Link stuck the selenium. So only verifying link
			// availablity so far _ Parag 6 feb 20
			// AddToCartFunctionalityPage.PrintCartLink().click();
			// Thread.sleep(1000);
			// VerifyPrintDialogExist();

		} else if (testType.equalsIgnoreCase("EMAIL")) {
			Reporter.log("Clicking on 'EmailCart' Link");
			AddToCartFunctionalityPage.EmailCartLink().click();

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='friends-name']",
					2);

			sendAndVerifyEmail();
		}

	}

	public static void  sendAndVerifyEmail() throws Throwable {

		String strRecipientName = PropertyLoader.getInstance().getProperty("recipientName");
		String strRecipientEmailID = PropertyLoader.getInstance().getProperty("recipientEmailID");
		String strSenderName = PropertyLoader.getInstance().getProperty("senderName");
		String strSenderEmailID = PropertyLoader.getInstance().getProperty("senderEmailID");

		Reporter.log("Entering Receipent name=> " + strRecipientName);
		AddToCartFunctionalityPage.RecipientsNameTextBox().clear();
		AddToCartFunctionalityPage.RecipientsNameTextBox().sendKeys(strRecipientName);

		Reporter.log("Entering strRecipientName recipient EmailID=> " + strRecipientEmailID);
		AddToCartFunctionalityPage.RecipientsEmailTextBox().clear();
		AddToCartFunctionalityPage.RecipientsEmailTextBox().sendKeys(strRecipientEmailID);

		Reporter.log("Entering strRecipientName SenderName=> " + strSenderName);
		AddToCartFunctionalityPage.YourNameTextBox().clear();
		AddToCartFunctionalityPage.YourNameTextBox().sendKeys(strSenderName);

		Reporter.log("Entering Sender's EmailID => " + strSenderEmailID);
		AddToCartFunctionalityPage.YourEmailTextBox().clear();
		AddToCartFunctionalityPage.YourEmailTextBox().sendKeys(strSenderEmailID);

		Reporter.log("Clicking Submit Button");
		AddToCartFunctionalityPage.SubmitButton();

		Thread.sleep(500);

		boolean isContinueButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@class='slide-btn-close']", 2);

		System.out.println("isContinueButtonExist=> " + isContinueButtonExist);
		Assert.assertTrue(isContinueButtonExist, "Continue Button Exist");

		Reporter.log("Clicking Continue Button");
		AddToCartFunctionalityPage.ContineButton().click();

	}

	public static void  VerifyPrintDialogExist() {
		try {
			// Actions action = new Actions(driver);
			Reporter.log("Wait for Print Dialog to be appeared ");

			ArrayList<String> tabs2 = new ArrayList<String>(getInstance().getDriver().getWindowHandles());

			getInstance().getDriver().switchTo().window(tabs2.get(1));
			getInstance().getDriver().switchTo().window(tabs2.get(1));

			// Utils.takeScreenshot(driver,
			// "VerifyCompareProductsPrintFunctionality");

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void  deletesavedCart(String SeatchItem) throws Throwable {

		WebElement searchedItem;
		searchedItem = searchItemInShippingAddressGrid(SeatchItem);
		Assert.assertTrue((searchedItem != null), "SaveCart " + SeatchItem + " Data Found");

		searchedItem.findElement(By.xpath("//*[contains(@id,'cart_savecart')]")).click();

		Thread.sleep(3000);

		Reporter.log("Approve Delete Address");
		AddToCartFunctionalityPage.AddressDeletePopupYes();
		Reporter.log("The'yes' button clicked");

		System.out.println("SaveCart '" + SeatchItem + "' deleted");
		Reporter.log("SaveCart '" + SeatchItem + "' deleted	");
	}

	public static WebElement searchItemInShippingAddressGrid(String strSearch) throws Throwable {
		Reporter.log("Clicking on ViewCart ");
		AddToCartFunctionalityPage.viewCart().click();

		Thread.sleep(1000);

		Reporter.log("Clicking on loadCartBtn ");
		AddToCartFunctionalityPage.loadCartBtn();

		Thread.sleep(1000);

		Reporter.log("Collecting SaveCart list data ");

		List<WebElement> tr_collection_Review = getInstance().getDriver()
				.findElements(By.xpath("//*[@id='save_later']/table/tbody/tr"));
		Reporter.log("NUMBER OF ROWS IN THIS TABLE = " + tr_collection_Review.size());
		System.out.println("NUMBER OF ROWS IN THIS TABLE = " + tr_collection_Review.size());
		int row_num;
		row_num = 1;
		WebElement retElement = null;
		for (WebElement trElement : tr_collection_Review) {

			if (getInstance().getDriver()
					.findElement(By.xpath("//*[@id='save_later']/table/tbody/tr[" + row_num + "]")).getText()
					.toLowerCase().contains(strSearch.toLowerCase())) {
				Reporter.log(strSearch + " Item Found in Grid");
				System.out.println(strSearch + " Item Found in Grid");
				retElement = trElement;
				break;
			}
			row_num++;
		}
		Thread.sleep(1000);
		return retElement;

	}

	public static void  AddToCartKeepForlaterFunctionality(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
		}

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		Reporter.log("Verifying View Cart Functionality ");
		AddToCartFunctionalityPage.viewCart().click();

		CommonMethods.deleteAlItemsInKeepForLaterGrid();
		CommonMethods.deleteAllItemsInShoppingCart();

		Reporter.log("Selecting first Product from 'Shop Categories'");
		CommonMethods.AddShopCategoriesItem(ConstantURL.prim_cat_Second_product);

		String[] bits = CommonMethods.getItemKey_MainFromDescription().getText().split(":");
		String itemKey_PD = bits[bits.length - 1].trim();
		String strProductTitle = CommonMethods.getProductTitleFromDescription().getText();
		String strProductQty = CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
		String strProductItemNo = CommonMethods.getProductItemNoFromDescription().getText();
		String strProductPrice = CommonMethods.getProductPriceFromDescription().getText();

		int quantity = Integer.parseInt(strProductQty);
		double ProductAmount = CommonMethods.getNumericDollerAmount(strProductPrice);

		System.out.println("strProductTitle=> " + strProductTitle + "strProductItemNo=> " + strProductItemNo
				+ "quantity=> " + quantity + "ProductAmount=> " + ProductAmount);

		Reporter.log("Click on addToCart ");
		System.out.println("Click on addToCart ");
		CommonMethods.addToCart();

		Thread.sleep(1000);

		Reporter.log("Clicking on 'CheckOut' Btn");
		CommonMethods.checkOutBtn();

		Thread.sleep(1000);

		WebElement searchedItem;
		searchedItem = searchProductItemAtShoppingCartGrid(itemKey_PD);

		// System.out.println("strProductQtyfromCart = " + productQtyfromCart);
		//
		// String strProductPricefromCart = searchedItem
		// .findElement(By.xpath("//*[@id='cart-item-1']
		// //*[contains(@id,'price')]")).getText();
		//
		// double productPricefromCartCart =
		// CommonMethods.getNumericDollerAmount(strProductPricefromCart);
		// System.out.println("productPricefromCartCart = " +
		// productPricefromCartCart);
		//
		// String strCartAmount =
		// CommonMethods.getSubtotalAtShoppingCart().getText();
		// double subtotalAtShoppingCartAmount =
		// CommonMethods.getNumericDollerAmount(strCartAmount);
		// System.out.println("subtotalAtShoppingCartAmount = " +
		// subtotalAtShoppingCartAmount);
		//
		// compareAmtFlag = updateQtyAndVerifySubTotalAmount(itemKey_Main,
		// searchedItem, productQtyfromCart,
		// productPricefromCartCart, subtotalAtShoppingCartAmount);
		// Assert.assertTrue(compareAmtFlag, "Subtotal Matched after Update");

		Thread.sleep(500);
		System.out.println("Click on 'Keep For Later' Btn Click ");
		Reporter.log("Click on 'Keep For Later' Btn Click");
		searchedItem.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@class,'keep-later')]")).click();
		Thread.sleep(1000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='save-later-container']", 3);

		WebElement searchedItemForSaveForLaterGrid;
		searchedItemForSaveForLaterGrid = searchProductItemAtKeepForLaterGrid(itemKey_PD);

		String strItemKey = searchedItemForSaveForLaterGrid
				.findElement(By.xpath("//*[@id='save-later-container']/div[1]/div[2]")).getText();

		boolean itemKeepForLaterFound = itemKey_PD.toString().contains(strItemKey);
		System.out.println("temKeepForLaterFound =>" + itemKeepForLaterFound + " with strItemKey=> " + strItemKey
				+ " itemKey_PD=> " + itemKey_PD);

		Assert.assertTrue(itemKeepForLaterFound, "'Keep For Later' functionality Verified ");

	}

	public static void  VerifyAddToCartLoadCartFunctionality(int iTestCaseRow) throws Throwable {

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick();

		CommonMethods.deleteAllItemsInShoppingCart();

		String productKey;
		if (!ConstantMain.Is_QA_Environment) {
			productKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantWarrantyBundlesProduct.Col_ProductKey);
		} else {
			productKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantWarrantyBundlesProduct.Col_ProductKey_QA);
		}

		Reporter.log("The Home Link is clicked and the application navigated to home screen");
		AddToCartFunctionalityPage.searchTxtBox().sendKeys(productKey);
		Reporter.log("The search key is entered again" + productKey);
		AddToCartFunctionalityPage.searchBtn();
		Reporter.log("The Search Button is clicked");

		AddToCartFunctionalityPage.FirstItemFound().click();
		Reporter.log("The warranty and bundles item clicked");
		AddToCartFunctionalityPage.addToCartBtn();
		Reporter.log("The Add to cart button clicked");

		// String itemValue =
		// VerifyAddToCartFunctionalityPage.FirstItemFound().getAttribute("ga_eecomid").toString();

		AddToCartFunctionalityPage.addOnBtnCheckouteBtn();

		Thread.sleep(2000);

		Reporter.log(
				"The addOnBtnCheckouteBtnon add on popup is clicked and the navigated back to shopping cart sceeen");

		// loadCart Cart
		Thread.sleep(2000);
		Reporter.log("Click on loadCart Cart");
		AddToCartFunctionalityPage.loadCartBtn();
		Reporter.log(
				"The Load to cart button is clicked and the application navigated to list of available shopping carts");

		AddToCartFunctionalityPage.loadFirstSavedCartLink();

		Thread.sleep(2000);

		Assert.assertTrue(AddToCartFunctionalityPage.SaveedCartloadedMessage().getText()
				.contains("The saved cart has been loaded"), "cart has been loaded Successfully");

	}

	public static void  MultipleItemsInAddToCart(int iTestCaseRow, int maxProductSearch, int maxItemQty)
			throws Throwable {
		boolean flagCheckOutError = false, flagCompleterOrderErrorExist = false;
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_TestCaseName);
		String[] arrayUserName = {};
		String strReport = "";
		// String strTempReport = "";
		String strFinalSubject = "";

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		String searchKey = null;
		if (!ConstantMain.Is_QA_Environment) {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		} else {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		}
		int OrderCounter = 1;

		String criteria = PropertyLoader.getInstance().getProperty("QAPRODUserNameData");

		if (!criteria.isEmpty())
			arrayUserName = criteria.split(",");

		Collections.shuffle(Arrays.asList(arrayUserName));

		for (int k = 0; k < arrayUserName.length && (maxProductSearch > 0); k++) {
			userName = arrayUserName[k];
			passWord = "newuser1";
			strFinalSubject = "Notification_(OnfailuresOnly)";
			Reporter.log("Click on 'Log In' link");
			// CommonMethods.logInLink().click();

			Reporter.log("Login to Site");
			CommonMethods.LoginAndContinueClick(userName, passWord);

			Reporter.log("PlaceOrder Start_Time_e=> " + CommonMethods.getCurrentDateTimeHHMM() + " OrderCounter => "
					+ OrderCounter);
			System.out.println("PlaceOrder Start_Time_e=> " + CommonMethods.getCurrentDateTimeHHMM()
					+ " OrderCounter => " + OrderCounter);

			CommonMethods.deleteAllItemsInShoppingCart();

			int itemsSearchCount = maxProductSearch;
			int itemsQty = maxItemQty;

			CommonMethods.multipleItemsAddToCart(searchKey, itemsSearchCount, itemsQty);

			Reporter.log("Clicking on 'CheckOutAtViewCart' Btn");
			CommonMethods.checkOutAtViewCartBtn();

			if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath("//*[@id='view-cart-body']/section[1]/p"))) {

				String strErrorMsg = CommonMethods.checkOutErrorMsg().getText();

				flagCheckOutError = strErrorMsg
						.contains("We're sorry, there was an error during checkout. Please try again or call");
				String[] bits = strErrorMsg.split("#");
				String strTempCheckOutReferNo = bits[bits.length - 1].toString().trim();

				strReport = userName + " / " + passWord + " :: " + "Checkout_Err :: Ref No:-" + strTempCheckOutReferNo;

				strFinalSubject = strFinalSubject + "_CHECKOUT_ERROR";

				Assert.assertTrue(!flagCheckOutError, "Check Out Error Not Found");
			}

			// CommonMethods.EnterCvv();
			Reporter.log("Post Checkout actions on Complete Order page(actionForCVV)...");
			CommonMethods.actionForCVV();

			// Reporter.log("Click on TermsAndCompleteButton");
			// CommonMethods.ClickonTermsAndCompleteOrderButton();

			System.out.println("Waiting for 4 sec & Verifying 'CompleteOrder Error' if exist");

			CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
					By.xpath("//*[@id='header-msg']/p"), 500);

			Thread.sleep(1000);

			if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath("//*[@id='fld-msg-error-authError']"))) {// *[@id="fld-msg-error-authError"]

				// String strCompleteOrderErrorMsg =
				// CommonMethods.CompleteOrderPageErrorMsg().getText();

				String strCompleteOrderErrorReferNo = CommonMethods.CompleteOrderPageErrorMsg()
						.getAttribute("data-trace").toString().trim();

				flagCompleterOrderErrorExist = !strCompleteOrderErrorReferNo.isEmpty();

				// .contains("We're sorry, there was an error processing
				// your order");
				// String[] bits = strCompleteOrderErrorMsg.split("#");
				// String strCompleteOrderTempReport = bits[bits.length
				// -
				// 1].toString().trim();

				String strCompleteOrderPageReport = userName + " / " + passWord + " :: "
						+ "CompleteOrderPage_Error_Observed :: Ref No:-" + strCompleteOrderErrorReferNo;
				strReport = strReport + strCompleteOrderPageReport;

				strFinalSubject = strFinalSubject + "_CompleteOrder_ERROR";

			}

			if (flagCheckOutError || flagCompleterOrderErrorExist) {

				Reporter.log("Send Email Process");

				// String RecepientTOEMailIDS = PropertyLoader.getInstance()
				// .getProperty("RecepientTOEMailIDS_MSQA_CheckOutError");

				Reporter.log(" ");
				System.out.println("FINAL Error Report=> " + strReport);

				// SystemaxEmailAccess objmail = new SystemaxEmailAccess();
				// objmail.sendMail("" + strFinalSubject + "", strReport,
				// RecepientTOEMailIDS);

				flagCheckOutError = false;
				flagCompleterOrderErrorExist = false;
				strFinalSubject = "";
				strReport = "";
			}

			Reporter.log("PlaceOrder End_Time=> " + CommonMethods.getCurrentDateTimeHHMM() + " OrderCounter => "
					+ OrderCounter);
			System.out.println("PlaceOrder End_Time=> " + CommonMethods.getCurrentDateTimeHHMM() + " OrderCounter => "
					+ OrderCounter);

			Reporter.log("Clicking on Home Page");
			CommonMethods.globalHomePageLogo().click();

			Thread.sleep(1000);

			Reporter.log("Click on 'Log Out' link");
			AddToCartFunctionalityPage.logInLink().click();

			OrderCounter++;
			maxProductSearch--;
		}
	}

	public static void  MultipleItemsInAddToCart__2(int iTestCaseRow, int maxProductSearch, int maxItemQty)
			throws Throwable {
		boolean flagCheckOutError = false, flagCompleterOrderErrorExist = false;
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_TestCaseName);
		// String[] arrayUserName = {};
		String strReport = "";
		// String strTempReport = "";
		String strFinalSubject = "";

		addItemsIntoCart(iTestCaseRow, maxProductSearch, maxItemQty);

		Reporter.log("Clicking on 'CheckOutAtViewCart' Btn");
		CommonMethods.checkOutAtViewCartBtn();

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='view-cart-body']/section[1]/p"))) {

			String strErrorMsg = CommonMethods.checkOutErrorMsg().getText();

			flagCheckOutError = strErrorMsg
					.contains("We're sorry, there was an error during checkout. Please try again or call");
			String[] bits = strErrorMsg.split("#");
			String strTempCheckOutReferNo = bits[bits.length - 1].toString().trim();

			strReport = " /   :: " + "Checkout_Err :: Ref No:-" + strTempCheckOutReferNo;

			strFinalSubject = strFinalSubject + "_CHECKOUT_ERROR";

			Assert.assertTrue(!flagCheckOutError, "Check Out Error Not Found");
		}

		// CommonMethods.EnterCvv();
		Reporter.log("Post Checkout actions on Complete Order page(actionForCVV)...");
		CommonMethods.actionForCVV();

		// Reporter.log("Click on TermsAndCompleteButton");
		// CommonMethods.ClickonTermsAndCompleteOrderButton();

		System.out.println("Waiting for 4 sec & Verifying 'CompleteOrder Error' if exist");

		CommonMethods.waitForElementToBePresent(getInstance().getDriver(), By.xpath("//*[@id='header-msg']/p"),
				500);

		Thread.sleep(1000);

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='fld-msg-error-authError']"))) {// *[@id="fld-msg-error-authError"]

			// String strCompleteOrderErrorMsg =
			// CommonMethods.CompleteOrderPageErrorMsg().getText();

			String strCompleteOrderErrorReferNo = CommonMethods.CompleteOrderPageErrorMsg().getAttribute("data-trace")
					.toString().trim();

			flagCompleterOrderErrorExist = !strCompleteOrderErrorReferNo.isEmpty();

			// .contains("We're sorry, there was an error processing
			// your order");
			// String[] bits = strCompleteOrderErrorMsg.split("#");
			// String strCompleteOrderTempReport = bits[bits.length
			// -
			// 1].toString().trim();

			String strCompleteOrderPageReport = " /  :: " + "CompleteOrderPage_Error_Observed :: Ref No:-"
					+ strCompleteOrderErrorReferNo;
			strReport = strReport + strCompleteOrderPageReport;

			strFinalSubject = strFinalSubject + "_CompleteOrder_ERROR";

		}

		if (flagCheckOutError || flagCompleterOrderErrorExist) {

			Reporter.log("Send Email Process");

			// String RecepientTOEMailIDS = PropertyLoader.getInstance()
			// .getProperty("RecepientTOEMailIDS_MSQA_CheckOutError");

			Reporter.log(" ");
			System.out.println("FINAL Error Report=> " + strReport);

			// SystemaxEmailAccess objmail = new SystemaxEmailAccess();
			// objmail.sendMail("" + strFinalSubject + "", strReport,
			// RecepientTOEMailIDS);

			flagCheckOutError = false;
			flagCompleterOrderErrorExist = false;
			strFinalSubject = "";
			strReport = "";
		}

		// Reporter.log(
		// "PlaceOrder End_Time=> " + CommonMethods.getCurrentDateTimeHHMM() + "
		// OrderCounter => " + OrderCounter);
		// System.out.println(
		// "PlaceOrder End_Time=> " + CommonMethods.getCurrentDateTimeHHMM() + "
		// OrderCounter => " + OrderCounter);

		Reporter.log("Clicking on Home Page");
		CommonMethods.globalHomePageLogo().click();

		Thread.sleep(1000);

		Reporter.log("Click on 'Log Out' link");
		// CommonMethods.logInLink().click();

		// OrderCounter++;
		// maxProductSearch--;
		// }

	}

	public static void  addItemsIntoCart(int iTestCaseRow, int maxProductSearch, int maxItemQty) throws Throwable {
		// String[] arrayUserName = {};

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		@SuppressWarnings("unused")
		String criteria = PropertyLoader.getInstance().getProperty("QAPRODUserNameData");

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			criteria = PropertyLoader.getInstance().getProperty("QAPRODUserNameData");
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
			criteria = PropertyLoader.getInstance().getProperty("CA_QAPRODUserNameData");
		}

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		CommonMethods.deleteAllItemsInShoppingCart();

		String ItemKeyList = CommonMethods.getInputDataString();

		Map<String, List<String>> mapGetArrays = new HashMap<String, List<String>>();
		mapGetArrays = CommonMethods.multipleItemsAddToCart(ItemKeyList, maxProductSearch, maxItemQty);

		// if (!criteria.isEmpty())
		// arrayUserName = criteria.split(",");
		//
		// Collections.shuffle(Arrays.asList(arrayUserName));
		//
		// Map<String, List<String>> mapGetArrays = new HashMap<String,
		// List<String>>();
		//
		// int itemCounter = 0;
		// for (int k = 0; k < arrayUserName.length && (maxProductSearch > 0);
		// k++) {
		// userName = arrayUserName[k];
		//
		// Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();
		//
		// Reporter.log("Login to Site");
		// CommonMethods.LoginAndContinueClick(userName, passWord);
		//
		// CommonMethods.deleteAllItemsInShoppingCart();
		//
		// // int itemsSearchCount = maxProductSearch;
		// // int itemsQty = maxItemQty;
		// mapGetArrays = CommonMethods.multipleItemsAddToCart();
		//
		// if (mapGetArrays.get("itemKeyList").size() == maxProductSearch) {
		// maxProductSearch = 0;
		//
		// } else {
		// break;
		// }
		//
		// }

		int itemCounter = mapGetArrays.get("itemKeyList").size();
		System.out.println("itemCounter=> " + itemCounter);

		CommonMethods.verifyItemsAtShoppingCart(mapGetArrays.get("itemKeyList"), mapGetArrays.get("itemNameList"),
				mapGetArrays.get("priceList"), mapGetArrays.get("qtyList"));

		Reporter.log("Around '" + itemCounter + "' items were added into'Shopping Cart'");
		System.out.println("Around '" + itemCounter + "' items were added into 'Shopping Cart'");
	}

	public static void  VerifyShoppingCartDetails(int iTestCaseRow, int maxProductSearch, int maxItemQty)
			throws Throwable {
		// String[] arrayUserName = {};

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
		}

		// String searchKey =
		// PropertyLoader.getInstance().getProperty("INPUT-USA-QAPRODCommonSearchItemList");
		String searchKey = CommonMethods.getInputDataString();

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site...");
		CommonMethods.LoginAndContinueClick(userName, passWord);
		Thread.sleep(1000);

		CommonMethods.deleteAllItemsInShoppingCart();

		Map<String, List<String>> mapGetArrays = new HashMap<String, List<String>>();

		int itemsSearchCount = maxProductSearch;
		int itemsQty = maxItemQty;
		mapGetArrays = CommonMethods.multipleItemsAddToCart(searchKey, itemsSearchCount, itemsQty);
		// int itemCounter = mapGetArrays.get("itemKeyList").size();

		Reporter.log("Verifying  Items At Shopping Cart ...");
		// mapGetArrays = CommonMethods.multipleItemsAddToCart();
		CommonMethods.verifyItemsAtShoppingCart(mapGetArrays.get("itemKeyList"), mapGetArrays.get("itemNameList"),
				mapGetArrays.get("priceList"), mapGetArrays.get("qtyList"));

		// CommonMethods.actionForCVV();
		// Reporter.log("Around '" + itemCounter + "' items where added into
		// 'Shopping Cart'");
		// System.out.println("Around '" + itemCounter + "' items where added
		// into 'Shopping Cart'");
	}

	@SuppressWarnings("static-access")
	public static void  VerifyMultiUserMultipleAddToCart(int iTestCaseRow, int maxProductSearch, int maxItemQty)
			throws Throwable {
		boolean flagCheckOutError = false, flagCompleterOrderErrorExist = false;

		String userName = null;
		String passWord = null;
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_TestCaseName);
		String[] arrayUserName = {};
		String strReport = "";

		String strFinalSubject = "";
		String searchKey = null;

		if (!ConstantMain.Is_QA_Environment) {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		} else {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		}
		int OrderCounter = 1;
		int orderMax = Integer.valueOf(ConstantMain.MAILPARAM);

		while (orderMax > 0) {
			try {
				String criteria = PropertyLoader.getInstance().getProperty("QAPRODUserNameData");

				if (!criteria.isEmpty())
					arrayUserName = criteria.split(",");

				Collections.shuffle(Arrays.asList(arrayUserName));

				for (int k = 0; k < arrayUserName.length && (orderMax > 0); k++) {
					userName = arrayUserName[k];
					passWord = "newuser1";
					strFinalSubject = "Notification_(OnfailuresOnly)";

					Reporter.log("Click on 'Log In' link");
					// CommonMethods.logInLink().click();

					Reporter.log("Login to Site");
					CommonMethods.LoginAndContinueClick(userName, passWord);

					Reporter.log("PlaceOrder Start_Time1=> " + CommonMethods.getCurrentDateTimeHHMM()
							+ " OrderCounter => " + OrderCounter + " orderMax => " + orderMax);
					System.out.println("PlaceOrder Start_Time1=> " + CommonMethods.getCurrentDateTimeHHMM()
							+ " OrderCounter => " + OrderCounter + " orderMax => " + orderMax);

					CommonMethods.deleteAllItemsInShoppingCart();

					// searchKey = "INPUT-USA-QAPRODCommonSearchItemList";
					searchKey = CommonMethods.getInputDataString();

					int itemsSearchCount = maxProductSearch;
					int itemsQty = maxItemQty;

					CommonMethods.multipleItemsAddToCart(searchKey, itemsSearchCount, itemsQty);

					Reporter.log("Clicking on 'CheckOutAtViewCart' Btn");
					CommonMethods.checkOutAtViewCartBtn();

					if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[@id='view-cart-body']/section[1]/p"))) {

						String strErrorMsg = CommonMethods.checkOutErrorMsg().getText();

						flagCheckOutError = strErrorMsg
								.contains("We're sorry, there was an error during checkout. Please try again or call");
						String[] bits = strErrorMsg.split("#");
						String strTempCheckOutReferNo = bits[bits.length - 1].toString().trim();

						strReport = userName + " / " + passWord + " :: " + "Checkout_Err :: Ref No:-"
								+ strTempCheckOutReferNo;

						strFinalSubject = strFinalSubject + "_CHECKOUT_ERROR";
						Reporter.log("strReport Checkout => " + strReport);

					}

					System.out.println("Post Checkout actions on Complete Order page(actionForCVV) chk...");
					Reporter.log("Post Checkout actions on Complete Order page(actionForCVV) chk...");
					CommonMethods.actionForCVV();

					System.out.println("Waiting for few sec & Verifying 'CompleteOrder Error' if exist");

					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//*[@id='header-msg']/p", 2);

					Thread.sleep(1000);

					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//*[@id='fld-msg-error-authError']", 1);

					if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[@id='fld-msg-error-authError']"))) {

						String strCompleteOrderErrorReferNo = CommonMethods.CompleteOrderPageErrorMsg()
								.getAttribute("data-trace").toString().trim();

						flagCompleterOrderErrorExist = !strCompleteOrderErrorReferNo.isEmpty();

						String strCompleteOrderPageReport = ConstantMain.URL + " :: " + userName + " / " + passWord
								+ " :: " + "CompleteOrderPage_Error_Observed :: Ref No:-"
								+ strCompleteOrderErrorReferNo;
						strReport = strReport + strCompleteOrderPageReport;

						Reporter.log("strReport CompleteOrder => " + strReport);
						strFinalSubject = strFinalSubject + "_CompleteOrder_ERROR";
					}

					String RecepientTOEMailIDS = PropertyLoader.getInstance()
							.getProperty("RecepientTOEMailIDS_MSQA_CheckOutError");

					if (flagCheckOutError || flagCompleterOrderErrorExist) {
						Reporter.log(" ");
						System.out.println("FINAL Error Report if exist=> " + strReport);
						Reporter.log("Send Email Process");
						SystemaxEmailAccess objmail = new SystemaxEmailAccess();
						objmail.sendMail("" + strFinalSubject + "", strReport, RecepientTOEMailIDS);

						flagCheckOutError = false;
						flagCompleterOrderErrorExist = false;
						strFinalSubject = "";
						strReport = "";

						// OrderCounter++;
					}
					Reporter.log("PlaceOrder End_Time=> " + CommonMethods.getCurrentDateTimeHHMM() + " OrderCounter => "
							+ OrderCounter + " orderMax => " + orderMax);
					Reporter.log("  ");
					Reporter.log("====================================================================> ");
					System.out.println("PlaceOrder End_Time=> " + CommonMethods.getCurrentDateTimeHHMM()
							+ " OrderCounter => " + OrderCounter + " orderMax => " + orderMax);

					Reporter.log("Clicking on Home Page");
					CommonMethods.globalHomePageLogo().click();

					Thread.sleep(1000);

					Reporter.log("Click on 'Log Out' link");
					AddToCartFunctionalityPage.logInLink().click();

					OrderCounter++;
					orderMax--;
				}
				Reporter.log(" Total placed Orders => " + (OrderCounter - 1));
			}

			finally {
				Reporter.log(" Finally Clicking on Home Page");
				CommonMethods.globalHomePageLogo().click();
			}
		}
	}

	public static void  VerifyMultipleItemsInAddToCart(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		String searchKey = null;
		if (!ConstantMain.Is_QA_Environment) {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		} else {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		}

		Reporter.log("Click on 'Log In' link");
		AddToCartFunctionalityPage.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		// ArrayList<String> itemNameList = new ArrayList<String>();
		// ArrayList<Double> priceList = new ArrayList<Double>();
		// ArrayList<String> qtyList = new ArrayList<String>();
		// itemNameList.add("Portable Hydraulic Drum Lifting Jack 800 Lb.
		// Capacity");
		// itemNameList.add("Pentel® Clic Eraser, Retractable, Pocket Clip,
		// Rubber Grip, Black Barrel");
		// itemNameList.add("GE 78796 Halogen Bulb A-19 Medium Screw, 750
		// Lumens, 43W, 120V, Clear, 2-Pack");
		//
		// priceList.add(508.0);
		// priceList.add(1.04);
		// priceList.add(3.42);
		//
		// qtyList.add("1");
		// qtyList.add("1");
		// qtyList.add("1");
		// CommonMethods.verifyItemsAtShoppingCart(itemNameList, priceList,
		// qtyList);

		CommonMethods.deleteAllItemsInShoppingCart();

		CommonMethods.multipleItemsAddToCart(searchKey, 5, 1);

		Reporter.log("Product exist in 'View Cart'");
	}

	public static void  AddToCartViewCartFunctionality(int iTestCaseRow, int maxProductSearch, int maxItemQty)
			throws Throwable {
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
		}

		String searchKey = null;
		if (!ConstantMain.Is_QA_Environment) {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		} else {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		}

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		CommonMethods.deleteAllItemsInShoppingCart();
		// int itemscount = 1;
		// int itemsqty = 0;
		// CommonMethods.multipleItemsAddToCart(searchKey, itemsqty,
		// itemscount);

		int itemsSearchCount = maxProductSearch;
		int itemsQty = maxItemQty;
		CommonMethods.multipleItemsAddToCart(searchKey, itemsSearchCount, itemsQty);
		// CommonMethods.multipleItemsAddToCart(searchKey, null, 1);

		Reporter.log("Product exist in 'View Cart'");

		// Assert.assertTrue(SearchTitle, "Prodcut exist in 'View Cart'");

	}

	public static void  AddToCartWarrantyOnAddOnsItems(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
		}

		String searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);

		if (!ConstantMain.Is_QA_Environment) {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		} else {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		}

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		Reporter.log("Verifying View Cart Functionality ");
		AddToCartFunctionalityPage.viewCart().click();

		CommonMethods.deleteAllItemsInShoppingCart();

		Reporter.log("Adding Warranty item from searh");
		CommonMethods.multipleItemsAddToCart(searchKey, 2, 1);

		// String[] bits =
		// CommonMethods.getitemKey_MainFromDescription().getText().split(":");
		// String itemKey_Main = bits[bits.length - 1].trim();
		// String strProductTitle =
		// CommonMethods.getProductTitleFromDescription().getText();
		// String strProductQty =
		// CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
		// String strProductItemNo =
		// CommonMethods.getProductItemNoFromDescription().getText();
		// String strProductPrice =
		// CommonMethods.getProductPriceFromDescription().getText();
		//
		// int quantity = Integer.parseInt(strProductQty);
		// double ProductAmount =
		// CommonMethods.getNumericDollerAmount(strProductPrice);
		//
		// System.out.println("strProductTitle=> " + strProductTitle +
		// "strProductItemNo=> " + strProductItemNo
		// + "quantity=> " + quantity + "ProductAmount=> " + ProductAmount);
		//
		// Reporter.log("Click on addToCart ");
		// CommonMethods.addToCart();
		//
		// Thread.sleep(1000);

		// Reporter.log("Clicking on 'CheckOut' Btn");
		// CommonMethods.checkOutBtn();

		Thread.sleep(1000);

		@SuppressWarnings("unused")
		WebElement searchedItem;
		searchedItem = searchProductItemAtShoppingCartGrid(searchKey);

		// boolean compareAmtFlag = false;
		// String strProductQtyfromCart = searchedItem
		// .findElement(By.xpath("//*[@id='cart-item-1']
		// //*[contains(@id,'qty-fld')]")).getAttribute("value");
		// int productQtyfromCart = Integer.parseInt(strProductQtyfromCart);
		// System.out.println("strProductQtyfromCart = " +
		// productQtyfromCart);
		//
		// String strProductPricefromCart = searchedItem
		// .findElement(By.xpath("//*[@id='cart-item-1']
		// //*[contains(@id,'price')]")).getText();
		//
		// double productPricefromCartCart =
		// OrderPlacewithPromoAndCleranceItemsTestCase

		// CommonMethods.getNumericDollerAmount(strProductPricefromCart);
		// System.out.println("productPricefromCartCart = " +
		// productPricefromCartCart);

		String strCartAmount = CommonMethods.getSubtotalAtShoppingCart().getText();
		double subtotalAtShoppingCartAmount = CommonMethods.getNumericDollerAmount(strCartAmount);
		System.out.println("subtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);

		// compareAmtFlag = updateQtyAndVerifySubTotalAmount(itemKey,
		// searchedItem, productQtyfromCart,
		// productPricefromCartCart, subtotalAtShoppingCartAmount);
		// Assert.assertTrue(compareAmtFlag, "Subtotal Matched after
		// Update");
	}

	public static void  OrderPlacewithPromoAndCleranceItems(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
		}

		String searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);

		if (!ConstantMain.Is_QA_Environment) {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		} else {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		}

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		Reporter.log("Verifying View Cart Functionality ");
		AddToCartFunctionalityPage.viewCart().click();

		CommonMethods.deleteAllItemsInShoppingCart();

		Reporter.log("Adding Warranty item from searh");
		CommonMethods.multipleItemsAddToCart(searchKey, 2, 1);

		// String[] bits =
		// CommonMethods.getitemKey_MainFromDescription().getText().split(":");
		// String itemKey_Main = bits[bits.length - 1].trim();
		// String strProductTitle =
		// CommonMethods.getProductTitleFromDescription().getText();
		// String strProductQty =
		// CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
		// String strProductItemNo =
		// CommonMethods.getProductItemNoFromDescription().getText();
		// String strProductPrice =
		// CommonMethods.getProductPriceFromDescription().getText();
		//
		// int quantity = Integer.parseInt(strProductQty);
		// double ProductAmount =
		// CommonMethods.getNumericDollerAmount(strProductPrice);
		//
		// System.out.println("strProductTitle=> " + strProductTitle +
		// "strProductItemNo=> " + strProductItemNo
		// + "quantity=> " + quantity + "ProductAmount=> " + ProductAmount);
		//
		// Reporter.log("Click on addToCart ");
		// CommonMethods.addToCart();
		//
		// Thread.sleep(1000);

		Thread.sleep(1000);

		@SuppressWarnings("unused")
		WebElement searchedItem;
		searchedItem = searchProductItemAtShoppingCartGrid(searchKey);

		// boolean compareAmtFlag = false;
		// String strProductQtyfromCart = searchedItem
		// .findElement(By.xpath("//*[@id='cart-item-1']
		// //*[contains(@id,'qty-fld')]")).getAttribute("value");
		// int productQtyfromCart = Integer.parseInt(strProductQtyfromCart);
		// System.out.println("strProductQtyfromCart = " +
		// productQtyfromCart);
		//
		// String strProductPricefromCart = searchedItem
		// .findElement(By.xpath("//*[@id='cart-item-1']
		// //*[contains(@id,'price')]")).getText();
		//
		// double productPricefromCartCart =
		// OrderPlacewithPromoAndCleranceItemsTestCase

		// CommonMethods.getNumericDollerAmount(strProductPricefromCart);
		// System.out.println("productPricefromCartCart = " +
		// productPricefromCartCart);

		String strCartAmount = CommonMethods.getSubtotalAtShoppingCart().getText();
		double subtotalAtShoppingCartAmount = CommonMethods.getNumericDollerAmount(strCartAmount);
		System.out.println("subtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);

		// compareAmtFlag = updateQtyAndVerifySubTotalAmount(itemKey,
		// searchedItem, productQtyfromCart,
		// productPricefromCartCart, subtotalAtShoppingCartAmount);
		// Assert.assertTrue(compareAmtFlag, "Subtotal Matched after
		// Update");

		Reporter.log("Clicking on 'CheckOut At ViewCart' Btn");
		CommonMethods.checkOutAtViewCartBtn();

		Reporter.log("Post Login to Site");
		// CommonMethods.postCheckoutAction(userName, passWord);

		// LoginAtCheckOutAction.EnterCVV();

		Reporter.log("Clicking on 'Complete Order Btn'");
		CommonMethods.completeOrderBtn_newCheckOut();
		Thread.sleep(1000);
		Reporter.log("After 'Complete Order' button click; verifying post 'CompleteOrder' Validation ");
		CommonMethods.postCompleteOrderValidation();

	}

	public static void  AddToCartUpdateQuantityAtViewCart(int iTestCaseRow) throws Throwable {
		try {

			String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
			String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
				passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);

			} else {
				userName = ExcelUtils.getCellData(iTestCaseRow,
						ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
				passWord = ExcelUtils.getCellData(iTestCaseRow,
						ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
			}

			Reporter.log("Click on 'Log In' link");
			// CommonMethods.logInLink().click();

			Reporter.log("Login to Site");
			CommonMethods.LoginAndContinueClick(userName, passWord);

			Reporter.log("Verifying View Cart Functionality ");
			AddToCartFunctionalityPage.viewCart().click();

			CommonMethods.deleteAllItemsInShoppingCart();

			Reporter.log("Selecting first Product from 'Shop Categories'");
			CommonMethods.AddShopCategoriesItem(ConstantURL.prim_cat_Second_product);

			String[] bits = CommonMethods.getItemKey_MainFromDescription().getText().split(":");
			String itemKey_Main = bits[bits.length - 1].trim();
			String strProductTitle = CommonMethods.getProductTitleFromDescription().getText();
			String strProductQty = CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
			String strProductItemNo = CommonMethods.getProductItemNoFromDescription().getText();
			String strProductPrice = CommonMethods.getProductPriceFromDescription().getText();

			int quantity = Integer.parseInt(strProductQty);
			double ProductAmount = CommonMethods.getNumericDollerAmount(strProductPrice);

			System.out.println("strProductTitle=> " + strProductTitle + "strProductItemNo=> " + strProductItemNo
					+ "quantity=> " + quantity + "ProductAmount=> " + ProductAmount);

			Reporter.log("Click on addToCart ");
			CommonMethods.addToCart();

			Thread.sleep(1000);

			Reporter.log("Clicking on 'CheckOut' Btn");
			CommonMethods.checkOutBtn();

			Thread.sleep(1000);

			WebElement searchedItem;
			searchedItem = searchProductItemAtShoppingCartGrid(itemKey_Main);

			boolean compareAmtFlag = false;
			String strProductQtyfromCart = searchedItem
					.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'qty-fld')]")).getAttribute("value");
			int productQtyfromCart = Integer.parseInt(strProductQtyfromCart);
			System.out.println("strProductQtyfromCart = " + productQtyfromCart);

			String strProductPricefromCart = searchedItem
					.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'price')]")).getText();

			double productPricefromCartCart = CommonMethods.getNumericDollerAmount(strProductPricefromCart);
			System.out.println("productPricefromCartCart = " + productPricefromCartCart);

			String strCartAmount = CommonMethods.getSubtotalAtShoppingCart().getText();
			double subtotalAtShoppingCartAmount = CommonMethods.getNumericDollerAmount(strCartAmount);
			System.out.println("subtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);

			compareAmtFlag = updateQtyAndVerifySubTotalAmount(itemKey_Main, searchedItem, productQtyfromCart,
					productPricefromCartCart, subtotalAtShoppingCartAmount);
			Assert.assertTrue(compareAmtFlag, "Subtotal Matched after Update");

		} catch (Throwable e) {
			System.out.println("exception is " + e);
		}
	}

	// public static void  verifyUpdateQuantityAtPDPage(int iTestCaseRow) throws
	// Throwable {
	// // verifyUpdateQuantityAtPDPage
	// try {
	//
	// String userName = ExcelUtils.getCellData(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_UserName);
	// String passWord = ExcelUtils.getCellData(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_Password);
	//
	// Reporter.log("Click on 'Log In' link");
	// VerifyAddToCartFunctionalityPage.logInLink().click();
	//
	// Reporter.log("Login to Site");
	// CommonMethods.LoginAndContinueClick(userName, passWord);
	//
	// Reporter.log("Verifying View Cart Functionality ");
	// VerifyAddToCartFunctionalityPage.viewCart().click();
	//
	// CommonMethods.deleteAlItemsInShoppingCart();
	// // String strProduct = "WBB784797";
	// Reporter.log("Searching Product from 'Search Box'");
	// // SearchResultAction.getDataFromSearchBar(strProduct);
	// CommonMethods.SearchData();
	//
	// Thread.sleep(1000);
	//
	// String[] bits =
	// CommonMethods.getitemKey_MainFromDescription().getText().split(":");
	// String itemKey_Main = bits[bits.length - 1].trim();
	// String strProductTitle =
	// CommonMethods.getProductTitleFromDescription().getText();
	// String strProductQty =
	// CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
	// String strProductItemNo =
	// CommonMethods.getProductItemNoFromDescription().getText();
	// String strProductPrice =
	// CommonMethods.getProductPriceFromDescription().getText();
	//
	// int quantity = Integer.parseInt(strProductQty);
	// double ProductAmount =
	// CommonMethods.getNumericDollerAmount(strProductPrice);
	//
	// System.out.println("strProductTitle=> " + strProductTitle +
	// "strProductItemNo=> " + strProductItemNo
	// + "quantity=> " + quantity + "ProductAmount=> " + ProductAmount);
	//
	// Reporter.log("Click on addToCart ");
	// CommonMethods.addToCart().click();
	//
	// Thread.sleep(1000);

	//
	// Reporter.log("Clicking on 'CheckOut' Btn");
	// CommonMethods.checkOutBtn().click();
	//
	// Thread.sleep(1000);

	//
	// WebElement searchedItem;
	// searchedItem = searchProductItemAtShoppingCartGrid(itemKey_Main);
	//
	// boolean compareAmtFlag = false;
	// String strProductQtyfromCart = searchedItem
	// .findElement(By.xpath("//*[@id='cart-item-1']
	// //*[contains(@id,'qty-fld')]")).getAttribute("value");
	// int productQtyfromCart = Integer.parseInt(strProductQtyfromCart);
	// System.out.println("strProductQtyfromCart = " + productQtyfromCart);
	//
	// String strProductPricefromCart = searchedItem
	// .findElement(By.xpath("//*[@id='cart-item-1']
	// //*[contains(@id,'price')]")).getText();
	//
	// double productPricefromCartCart =
	// CommonMethods.getNumericDollerAmount(strProductPricefromCart);
	// System.out.println("productPricefromCartCart = " +
	// productPricefromCartCart);
	//
	// String strCartAmount =
	// CommonMethods.getSubtotalAtShoppingCart().getText();
	// double subtotalAtShoppingCartAmount =
	// CommonMethods.getNumericDollerAmount(strCartAmount);
	// System.out.println("subtotalAtShoppingCartAmount = " +
	// subtotalAtShoppingCartAmount);
	//
	// compareAmtFlag = updateQtyAndVerifySubTotalAmount(itemKey_Main,
	// searchedItem, productQtyfromCart,
	// productPricefromCartCart, subtotalAtShoppingCartAmount);
	// Assert.assertTrue(compareAmtFlag, "Subtotal Matched after Update");
	//
	// } catch (Throwable e) {
	// System.out.println("exception is " + e);
	// }
	// }

	public static void  ClearAddtoCartList() throws Throwable {
		CommonMethods.deleteAllItemsInShoppingCart();

		Reporter.log("AddtoCart List has been cleared successfully");
	}

	public static void  verifyUpdateQuantityAtPDPage(int iTestCaseRow, int maxProductSearch, int maxItemQty)
			throws Throwable {
		// boolean flagCheckOutError = false, flagCompleterOrderErrorExist =
		// false;
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_TestCaseName);
		String[] arrayUserName = {};
		// String strReport = "";
		// String strTempReport = "";
		// String strFinalSubject = "";

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		String criteria = PropertyLoader.getInstance().getProperty("QAPRODUserNameData");

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			criteria = PropertyLoader.getInstance().getProperty("QAPRODUserNameData");
			passWord = "newuser1";

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
			criteria = PropertyLoader.getInstance().getProperty("CA_QAPRODUserNameData");
			passWord = "Newuser@12";
		}

		// String searchKey = null;
		// if (!ConstantMain.Is_QA_Environment) {
		// searchKey = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// } else {
		// searchKey = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// }
		// int itemCounter = 0;

		if (!criteria.isEmpty())
			arrayUserName = criteria.split(",");

		Collections.shuffle(Arrays.asList(arrayUserName));

		for (int k = 0; k < arrayUserName.length && (maxProductSearch > 0); k++) {
			userName = arrayUserName[k];

			// strFinalSubject = "Notification_(OnfailuresOnly)";
			Reporter.log("Click on 'Log In' link");
			// CommonMethods.logInLink().click();

			Reporter.log("Login to Site");
			CommonMethods.LoginAndContinueClick(userName, passWord);

			CommonMethods.deleteAllItemsInShoppingCart();

			Map<String, List<String>> mapGetArrays = new HashMap<String, List<String>>();
			// int itemsSearchCount = maxProductSearch;
			// int itemsQty = maxItemQty;
			mapGetArrays = CommonMethods.multipleItemsAddToCart();

			if (mapGetArrays.get("itemKeyList").size() == maxProductSearch) {
				maxProductSearch = 0;
			} else {
				break;
			}
		}

	}

	public static boolean updateQtyAndVerifySubTotalAmount(String itemKey_Main, WebElement eleItemRow, int tempCartQty,
			double tempCartPrice, double tempSubTotalAmount) throws Throwable {

		boolean compareAmtFlag = false;

		int increasedQty = tempCartQty + 1;
		eleItemRow.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'qty-fld')]")).click();
		eleItemRow.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'qty-fld')]")).clear();
		eleItemRow.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'qty-fld')]"))
				.sendKeys(Keys.BACK_SPACE);
		eleItemRow.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'qty-fld')]"))
				.sendKeys(String.valueOf(increasedQty));

		if (eleItemRow.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'update-btn')]")).isDisplayed()) {
			eleItemRow.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'update-btn')]")).click();

			Thread.sleep(1000);

			double subtotalAtShoppingCartAmount = CommonMethods
					.getNumericDollerAmount(CommonMethods.getSubtotalAtShoppingCart().getText());
			System.out.println("After UpdatesubtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);

			Reporter.log("After UpdatesubtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);
			Reporter.log(" increasedQty * tempCartPrice = " + increasedQty * tempCartPrice);

			compareAmtFlag = (subtotalAtShoppingCartAmount == (increasedQty * tempCartPrice));

		} else {
			System.out.println("Update Button Not Found");

		}
		return compareAmtFlag;

	}

	public static  WebElement searchProductItemAtShoppingCartGrid(String itemKey_PD) throws InterruptedException {

		Thread.sleep(1000);
		List<WebElement> tr_collection_Review = getInstance().getDriver()
				.findElements(By.xpath("//*[@id='cart-items-container']/div"));

		int rowCnt = tr_collection_Review.size();
		System.out.println("NUMBER OF ROWS IN THIS TABLE => " + rowCnt);
		int row_num;
		row_num = 1;
		WebElement retElement = null;
		for (WebElement trElement : tr_collection_Review) {
			if (trElement
					.findElement(By.xpath("//*[@id='cart-item-" + row_num + "']//div[2] //*[(@class='item-number')]"))
					.getText().trim().equalsIgnoreCase(itemKey_PD.trim())) {

				retElement = trElement;
				break;
			}
			row_num++;
		}
		return retElement;
	}

	public static  WebElement searchProductItemAtKeepForLaterGrid(String itemKey_PD) throws InterruptedException {
		Reporter.log("Searching Data At Keep For Later Grid");

		Thread.sleep(1000);
		List<WebElement> tr_collection_Review =getInstance().getDriver()
				.findElements(By.xpath("//*[@id='save-later-container']/div"));

		int rowCnt = tr_collection_Review.size();
		System.out.println("NUMBER OF ROWS IN THIS TABLE => " + rowCnt);
		int row_num;
		row_num = 1;
		WebElement retElement = null;

		for (WebElement trElement : tr_collection_Review) {
			String strItemKey = trElement
					.findElement(By.xpath("//*[@id='save-later-container']/div[" + row_num + "]/div[2]")).getText();
			System.out.println("trElement ItemKey => " + strItemKey);

			if (itemKey_PD.trim().contains(strItemKey.trim())) {
				retElement = trElement;
				break;
			}
			row_num++;
		}
		return retElement;
	}

	@SuppressWarnings("unused")
	public static void  VerifyUpdateQuantityByAddToCart(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		// Verifying View Cart Functionality
		Reporter.log("Verifying View Cart Functionality ");
		AddToCartFunctionalityPage.viewCart().click();

		Thread.sleep(2000);

		// deleteing all items in Shopping Cart.
		CommonMethods.deleteAllItemsInShoppingCart();

		Reporter.log("All Items in Shopping cart has been deleted");
		Reporter.log("Add Product into Cart");
		Reporter.log("Selecting first Product from 'Shop Categories'");

		// String strProductTile =
		// selectProductAndAddtoCart(Constant2.prim_cat_First_product);

		CommonMethods.AddShopCategoriesItem(ConstantURL.prim_cat_Second_product);

		String itemKey_Main = CommonMethods.getItemKey_MainFromDescription().getAttribute("value").toString();
		String strProductTitle = CommonMethods.getProductTitleFromDescription().getText();
		String strProductQty = CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
		String strProductItemNo = CommonMethods.getProductItemNoFromDescription().getText();
		String strProductPrice = CommonMethods.getProductPriceFromDescription().getText();

		int quantity = Integer.parseInt(strProductQty);
		double ProductAmount = CommonMethods.getNumericDollerAmount(strProductPrice);

		Reporter.log("Click on addToCart ");
		CommonMethods.addToCart();

		Thread.sleep(3000);

		Reporter.log("Click on checkOutFromItems ");
		CommonMethods.checkOutFromItems();

		Thread.sleep(2000);

		Reporter.log("Searching " + strProductTitle + " At ShoppingCart");
		searchProductTitleAtShoppingCart(strProductTitle);

		// Verifying View Cart Functionality
		Reporter.log("Verifying View Cart Functionality ");
		AddToCartFunctionalityPage.viewCart().click();

		Reporter.log("After 'View Cart' Click,  Searching " + strProductTitle + " At ShoppingCart");
		searchProductTitleAtShoppingCart(strProductTitle);

		Assert.assertTrue(SearchTitle, "Prodcut exist in 'View Cart'");

		CommonMethods.AddShopCategoriesItem(ConstantURL.prim_cat_Second_product);

		Reporter.log("Click on addToCart ");
		CommonMethods.addToCart().click();

		Thread.sleep(3000);

		Reporter.log("Click on checkOutFromItems ");
		CommonMethods.checkOutFromItems();

		Thread.sleep(2000);

		String strCartAmount = CommonMethods.getSubtotalAtShoppingCart().getText();
		double subtotalAtShoppingCartAmount = CommonMethods.getNumericDollerAmount(strCartAmount);

		System.out.println("subtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);
		System.out.println("from Description = " + quantity * 2 * ProductAmount);

		Assert.assertTrue((subtotalAtShoppingCartAmount == quantity * 2 * ProductAmount), "Subtotal Matched");

		// if (subtotalAtShoppingCartAmount == quantity *2* ProductAmount))

	}

	public static  String selectProductAndAddtoCart(int tempProduct) throws Throwable {

		CommonMethods.AddShopCategoriesItem(tempProduct);

		String strProductTilefromProductDescPage = CommonMethods.getProductTitleFromDescription().getText();

		Reporter.log("Click on addToCart Button ");
		CommonMethods.addToCart();

		Thread.sleep(3000);

		Reporter.log("Click on CheckOutFromItems Button ");

		CommonMethods.checkOutFromItems();

		return strProductTilefromProductDescPage;

	}

	public static  boolean searchProductTitleAtShoppingCart(String searchElement) throws InterruptedException {

		List<WebElement> tr_collection_Review = getInstance().getDriver()
				.findElements(By.xpath("//*[@id='cartUpdateForm']/table/tbody/tr"));

		Reporter.log("NUMBER OF ROWS IN THIS TABLE = " + tr_collection_Review.size());
		System.out.println("NUMBER OF ROWS IN THIS TABLE = " + tr_collection_Review.size());
		@SuppressWarnings("unused")
		int row_num;
		row_num = 1;
		for (WebElement trElement : tr_collection_Review) {
			if (trElement.getText().toLowerCase().contains(searchElement.toString().toLowerCase())) {
				Reporter.log(" trElement.getText()=> " + trElement.getText() + " searchElement=> " + searchElement);
				System.out
						.println(" trElement.getText()=> " + trElement.getText() + " searchElement=> " + searchElement);
				SearchTitle = true;
			}
			row_num++;
		}
		return SearchTitle;
	}

	public static void  orderPlacementWithAddOnsItem(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifyOrderPlacementForAssembledItem.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifyOrderPlacementForAssembledItem.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifyOrderPlacementForAssembledItem.Col_SearchKey);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifyOrderPlacementForAssembledItem.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifyOrderPlacementForAssembledItem.Col_Password_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifyOrderPlacementForAssembledItem.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifyOrderPlacementForAssembledItem.Col_Password_QA_CA);
		}

		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, password);

		CommonMethods.deleteAllItemsInShoppingCart();

		Reporter.log("Adding Assembled item into cart");
		// CommonMethods.multipleItemsAddToCart();
		CommonMethods.multipleItemsAddToCart(itemKey, 1, 1);

		Reporter.log("Clicking on 'add-ons' Btn");
		VerifyOrderPlacementForAssembledItemPage.addOnsAddLogo().click();
		// Thread.sleep(1000);

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("VerifyOrderPlacementForAssembledItem.addOnsAddBtn1.xpath")));

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='json-accessories-1']/div[2]/div[1]/div/div[1]/div/button", 2);

		Reporter.log("Clicking on 'add-ons Add 1' Btn");
		VerifyOrderPlacementForAssembledItemPage.addOnsAddBtn1().click();
		// Thread.sleep(1000);

		Reporter.log("Clicking on 'add-ons Add 2' Btn");
		VerifyOrderPlacementForAssembledItemPage.addOnsAddBtn2().click();
		// Thread.sleep(1000);

		Reporter.log("Clicking on 'Apply' Btn");
		VerifyOrderPlacementForAssembledItemPage.applyBtn().click();
		// Thread.sleep(2000);

		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==//*[@id='checkout-btn']", 5);

		// sandy changes
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='checkout-btn']", 2);
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='checkout-btn']"));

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

	public static void  VerifyDiscountedPriceAsPerQty(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		String itemKey = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		String itemQty = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Quantity);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);

			passWord = "Newuser@12";

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
			// criteria =
			// PropertyLoader.getInstance().getProperty("CA_QAPRODUserNameData");
			passWord = "Newuser@12";
		}

		boolean compareAmtFlag = false;
		boolean compDiscAmtFlag = false;

		// Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		CommonMethods.deleteAllItemsInShoppingCart();

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='search-input']", 2);
		Reporter.log("Searching For Discounted Item->" + itemKey);
		CommonMethods.searchCriteriaTextBox().sendKeys(itemKey);

		Reporter.log("Clicking on Search Button");
		CommonMethods.SearchBtn();

		Reporter.log("Clicking on product details link ");
		AddToCartFunctionalityPage.ProductDetailsLink().click();

		CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='qty-discount']"));

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=//*[@id='qty-discount']", 3);
		boolean isQtyDiscntVisible = CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.xpath("//*[@id='qty-discount']"));

		String strDiscount = AddToCartFunctionalityPage.getDiscountedPrice().getText();
		double strDiscountedAmt = CommonMethods.getNumericDollerAmount(strDiscount);
		System.out.println("Qty Discount Ammount = " + strDiscountedAmt);

		if (isQtyDiscntVisible) {

			AddToCartFunctionalityPage.qtyTextBocAtProductDetails().clear();

			Reporter.log("Upadating Qty=>" + itemQty);
			AddToCartFunctionalityPage.qtyTextBocAtProductDetails().sendKeys(itemQty);

			Reporter.log("Clicking on Add to cart btn");
			AddToCartFunctionalityPage.AddToCartBtn();

			Reporter.log("Clicking on Checkout btn");
			AddToCartFunctionalityPage.CheckoutBtn();
			Thread.sleep(1000);
		}

		// sandy changes
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==//*[@id='cart-item-1'] //*[contains(@id,'qty-fld')]", 5);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='cart-item-1'] //*[contains(@id,'qty-fld')]", 2);

		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==//*[@class='savings-note']/p", 5);
		// String discMsg= driver
		// .findElement(By.xpath("//*[@class='savings-note']/p")).getText();
		// System.out.println("strProductDiscMsg = " + discMsg);

		String strProductQtyfromCart = getInstance().getDriver()
				.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'qty-fld')]")).getAttribute("value");
		int productQtyfromCart = Integer.parseInt(strProductQtyfromCart);
		System.out.println("strProductQtyfromCart = " + productQtyfromCart);
		String strProductPricefromCart = getInstance().getDriver()
				.findElement(By.xpath("//*[@id='cart-item-1'] //*[contains(@id,'price')]")).getText();

		double productPricefromCartCart = CommonMethods.getNumericDollerAmount(strProductPricefromCart);
		System.out.println("productPricefromCartCart = " + productPricefromCartCart);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='cart-total-price']", 5);

		// Thread.sleep(1000);

		String strCartAmount = CommonMethods.getSubtotalAtShoppingCart().getText();
		double subtotalAtShoppingCartAmount = CommonMethods.getNumericDollerAmount(strCartAmount);
		System.out.println("subtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);

		Reporter.log("After UpdatesubtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);
		// compareAmtFlag = subtotalAtShoppingCartAmount ==
		// Math.round((productQtyfromCart * productPricefromCartCart));

		double subTotal = (productQtyfromCart * productPricefromCartCart);

		compareAmtFlag = CommonMethods.compareDoubleValues(subtotalAtShoppingCartAmount, subTotal);
		Assert.assertTrue(compareAmtFlag, "Discount price applied in subtotal Ammount after qty update");

		// compDiscAmtFlag = ((productPricefromCartCart == strDiscountedAmt));

		compDiscAmtFlag = CommonMethods.compareDoubleValues(productPricefromCartCart, strDiscountedAmt);
		Assert.assertTrue(compDiscAmtFlag, "Verified Discounted price added after  Qty Update");

		// Assert.assertTrue(discMsg.contains("You saved"), "Discount price
		// added after qty update");

	}

	public static void  selectListType(String listType) throws Throwable {
		if (listType.contains("NEWLIST")) {
			Reporter.log("Clicking on New shopping list radio button");
			Thread.sleep(1000);
			CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='new-list']"));
			AddToCartFunctionalityPage.NewShoppingListRadioBtn();

			Reporter.log("Entering New Shopping list name=> " + cartLst);
			AddToCartFunctionalityPage.NewShoppingListTextBox().sendKeys(cartLst);

			Reporter.log("Clicking on 'Create new List Button'");
			AddToCartFunctionalityPage.CreateNewListBtn();
			Reporter.log("'Create new List' Button clicked and wait for 5 sec...");
		} else {
			boolean isSavedLstRadiobtnVisible = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath("//*[@id='saved-list']"));
			if (isSavedLstRadiobtnVisible && !AddToCartFunctionalityPage.SavedListRadioBtn().isSelected()) {
				Reporter.log("Clicking on Saved list Radio Button");
				AddToCartFunctionalityPage.SavedListRadioBtn().click();
			}

			Reporter.log("Selecting First Saved shopping list ");
			AddToCartFunctionalityPage.SavedShoppinglistDropDwn(1);

			Reporter.log("Clicking on Update Button wait for 5 sec...");
			AddToCartFunctionalityPage.UpdateBtn();
		}
		// Thread.sleep(3000);

		// sandy changes
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==//*[@class='success'] //*[@id='list-name']", 5);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='success'] //*[@id='list-name']", 3);

	}

	public static void  VerifyCustomersAlsoViewedItem(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListName = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
			// passWord = "newuser1";
			// passWord = "newuser10";

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
			// criteria =
			// PropertyLoader.getInstance().getProperty("CA_QAPRODUserNameData");
			// passWord = "newuser10";
		}
		Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		Reporter.log("Searching For Discounted Item->" + itemKey);
		AddToCartFunctionalityPage.SearchTextBox().clear();
		AddToCartFunctionalityPage.SearchTextBox().sendKeys(itemKey);

		Reporter.log("Clicking on Search Button");
		AddToCartFunctionalityPage.SearchBtn().click();

		Reporter.log("Clicking on product details link ");
		AddToCartFunctionalityPage.ProductDetailsLink().click();

		CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@class='also-viewed']/h3"));

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@class='also-viewed']/h3"));

		Reporter.log("Verifying items in row");
		VerifyElementsInRow();

	}

	public static  WebElement VerifyElementsInRow() throws Throwable {
		int k = 1;
		// int i= 0;
		List<WebElement> tr_collection_Lists;
		WebElement retElement = null;
		String strItemName = null;

		tr_collection_Lists = getInstance().getDriver().findElements(By.xpath("//*[@id='viewed-swiper']/div/div/a/p"));
		System.out.println("No of Items => " + tr_collection_Lists.size());
		Reporter.log("No of Items => " + tr_collection_Lists.size());

		@SuppressWarnings("unused")
		int row_num, cnt;
		cnt = 0;
		row_num = 1;

		for (WebElement trElement : tr_collection_Lists) {
			for (int i = 1; i <= tr_collection_Lists.size(); i++) {

				boolean isItemNameExist = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
						By.xpath("//*[@id='viewed-swiper']/div/div[" + k + "]/a/p"));

				if (isItemNameExist) {

					strItemName = trElement.findElement(By.xpath("//*[@id='viewed-swiper']/div/div[" + i + "]/a/p"))
							.getText();
					System.out.println("Item=> " + strItemName);
					Reporter.log("Item=> " + strItemName);

				}

				row_num++;
				k++;
			}
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@id='viewed-swiper']/div/div[1]/a/p", 3);
			if (CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
					By.xpath("//*[@id='viewed-swiper']/div/div[1]/a/p"))) {
				// System.out.println("Clicking on this Element");
				Reporter.log("Clicking on the first item");
				AddToCartFunctionalityPage.FirstProductCustomerViewed();
				break;
			}
		}
		return retElement;

	}

	public static void  VerifyOrdersAwaitingMyApproval(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);

			passWord = "Newuser@12";

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);

			passWord = "Newuser@12";
		}

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='order-mgmt']", 3);

		Reporter.log("Clicking on 'Order Mgmt' link... ");
		AddToCartFunctionalityPage.orderMgmtTileLink().click();

		Reporter.log("Verifying Orders Awaiting my Approval Link");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='order-mgmt-body']/div[1]/nav/ul/li[3]/a", 2);
		boolean isOrdersAwaitingMyApprovlLinkVisisble = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='order-mgmt-body']/div[1]/nav/ul/li[3]/a"));
		if (isOrdersAwaitingMyApprovlLinkVisisble) {
			Reporter.log("The Orders Awaiting My Approval link is found");

			Reporter.log("Clicking on 'Order Awaiting My Approval' link... ");
			AddToCartFunctionalityPage.ordersAwaitingMyApprovalLink().click();

		} else {
			Assert.assertTrue(isOrdersAwaitingMyApprovlLinkVisisble, "The Orders Awaiting My Approval link is found");
		}

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='approval-list']", 2);
		boolean isOrdersAwaitingDataAvailable = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='approval-list']"));
		if (isOrdersAwaitingDataAvailable) {
			Reporter.log("The Orders Awaiting My Approval Data is found");

		} else {
			Assert.assertTrue(isOrdersAwaitingDataAvailable, "The Orders Awaiting My Approval data is found");
		}

	}

	public static void  AddToCartSalesQtyMin(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);
		String itemQty = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Quantity);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
			// passWord = "newuser1";
			// passWord = "newuser10";

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
			// criteria =
			// PropertyLoader.getInstance().getProperty("CA_QAPRODUserNameData");
			// passWord = "newuser10";
		}

		// Reporter.log("Click on 'Log In' link");
		// CommonMethods.logInLink().click();

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		CommonMethods.deleteAllItemsInShoppingCart();

		SearchResultAction.navigateToProductDetailsPageFromSearchBar(itemKey);

		CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@class='qty']"));
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@class='qty']"));

		Reporter.log("Updating Sales Mininmum Qty");
		AddToCartFunctionalityPage.qtyTextBocAtProductDetails().clear();

		Reporter.log("Updating Sales Mininmum Qty" + itemQty);
		AddToCartFunctionalityPage.qtyTextBocAtProductDetails().sendKeys(itemQty);

	}

	public static void  verifyAutoReorder(int iTestCaseRow) throws Throwable {

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);
		// String itemQty = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_Quantity);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
			// passWord = "newuser1";
			// passWord = "newuser10";

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);

		}

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(userName, passWord);

		Reporter.log("Clicking on Order Mgmt link");
		AddToCartFunctionalityPage.orderMgmtTileLink().click();

		Reporter.log("Clicking on Auto-Reorder link");
		AddToCartFunctionalityPage.AutoReorderBtn().click();

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='approval-list']", 2);
		boolean isAutoreorderInfoAvailable = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@class='nr-benefits']"));
		if (isAutoreorderInfoAvailable) {
			Reporter.log("The Aoto-ReOrders Information is found");

			String autoReorderInfo = AddToCartFunctionalityPage.AutoReorderBtn().getText();

			Assert.assertTrue(autoReorderInfo.contains("Benefits of Using Auto Reorder"),
					"The Aoto-ReOrders Information is found");

		} else {
			Assert.assertTrue(isAutoreorderInfoAvailable, "The Aoto-ReOrders Information is found");
		}

	}

	public static void  verifyDBConnections(int iTestCaseRow) throws Throwable {

		@SuppressWarnings("unused")
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		@SuppressWarnings("unused")
		String passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);
		// String itemQty = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_Quantity);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
			// passWord = "newuser1";
			// passWord = "newuser10";

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			passWord = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);

		}

		/*
		 * DriverManager.getConnection(URL, “userid”, “password”) (DESCRIPTION =
		 * (ADDRESS = (PROTOCOL = TCP)(HOST =
		 * qaexadb-ol0i6-scan.dbsn.qavcn.oraclevcn.com)(PORT = 1521))
		 * (CONNECT_DATA = (SERVER = DEDICATED) (SERVICE_NAME =
		 * PDBGECQ.dbsn.qavcn.oraclevcn.com)
		 * 
		 * Class.forName("com.mysql.jdbc.Driver"); ))
		 */

		// String DB_URL = "jdbc:mysql://localhost/TUTORIALSPOINT";

		// static final String USER = "guest";
		// static final String PASS = "guest123";
		// static final String QUERY = "SELECT id, first, last, age FROM
		// Employees";

	}

	public class DBConnection {

		String DB_URL = "oracle.jdbc.driver.OracleDriver";

		String USER = "pcsapp";
		String PASS = "apppcs";
		String QUERY = "SELECT id, first, last, age FROM Employees";

		public static void  main(String[] args) {
			// Open a connection
//			try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
//					//Statement stmt = conn.createStatement();
//					ResultSet rs = stmt.executeQuery(QUERY);) {
//				// Extract data from result set
//				while (rs.next()) {
//					// Retrieve by column name
//					System.out.print("ID: " + rs.getInt("id"));
//					System.out.print(", Age: " + rs.getInt("age"));
//					System.out.print(", First: " + rs.getString("first"));
//					System.out.println(", Last: " + rs.getString("last"));
//				}
//			} catch (SQLException e) {
//				e.printStackTrace();
//			}
		}
	}

	public static void  main1(String[] args) {
		try {
			String DB_URL = "oracle.jdbc.driver.OracleDriver";

			String USER = "pcsapp";
			String PASS = "apppcs";
			String QUERY = "SELECT id, first, last, age FROM Employees";

			// Open a connectiontry(
			Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
			//Statement stmt = conn.createStatement();
		//	ResultSet rs = stmt.executeQuery(QUERY);

			// Extract data from result setwhile (rs.next())
			// Retrieve by column name
//			System.out.print("ID: " + rs.getInt("id"));
//			System.out.print(", Age: " + rs.getInt("age"));
//			System.out.print(", First: " + rs.getString("first"));
//			System.out.println(", Last: " + rs.getString("last"));
		}

		catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public static void  main(String[] args) throws ClassNotFoundException, SQLException {
		// Connection URL Syntax: "jdbc:mysql://ipaddress:portnumber/db_name"
		String dbUrl = "jdbc:mysql://localhost:3036/emp";

		// Database Username
		String username = "sukhada";

		// Database Password
		String password = "";

		// Query to Execute
		String query = "select *  from employee;";

		// Load mysql jdbc driver
		Class.forName("com.mysql.jdbc.Driver");

		// Create Connection to DB
		Connection con = DriverManager.getConnection(dbUrl, username, password);

		// Create Statement Object
		//Statement stmt = con.createStatement();

		// Execute the SQL Query. Store results in ResultSet
//		ResultSet rs = stmt.executeQuery(query);
//
//		// While Loop to iterate through all data and print results
//		while (rs.next()) {
//			String myName = rs.getString(1);
//			String myAge = rs.getString(2);
//			System.out.println(myName + "  " + myAge);
//		}
		// closing DB Connection
		con.close();
	}

	final static String pdbgecu = "(jdbc:oracle:thin:@DESCRIPTION =(ADDRESS =(PROTOCOL = TCP)(HOST = QAEXADB-OL0I6-SCAN.DBSN.QAVCN.ORACLEVCN.COM)(PORT = 1521))(CONNECT_DATA =( SERVER = DEDICATED)(SERVICE_NAME = PDBGECQ2.DBSN.QAVCN.ORACLEVCN.COM)))";
	final static String DB_URL = "jdbc:oracle:thin:@(DESCRIPTION =(ADDRESS = (PROTOCOL = TCP)(HOST = qaexadb-ol0i6-scan.dbsn.qavcn.oraclevcn.com)(PORT = 1521))(CONNECT_DATA = (SERVER = DEDICATED)(SERVICE_NAME = PDBGECQ2.dbsn.qavcn.oraclevcn.com)(FAILOVER_MODE = (TYPE = select) (METHOD = basic))))";
	final static String USER = "pcsapp";
	final static String PASS = "apppcs";
	String QUERY = "SELECT item_key FROM pcs_product_header";

	// select * from PCS_ORDER_TRACKING where division_key=1 and
	// order_key=12139837;

	static String getResult = "";

//	public static void   String getQueryOutput(String strQuery, String searchColumnName)
//			throws InterruptedException, ParseException {
//		System.out.println("Accessing QA Database ... ");
//		Reporter.log("Accessing QA Database ... ");
//
//		// Open a connection
//		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
//				// Statement stmt = conn.createStatement();
//				//ResultSet rs = stmt.executeQuery(strQuery);) {
//			// Extract data from result set
//			while (rs.next()) {
//				// Retrieve by column name
//				System.out.println(rs.getInt(searchColumnName));
//				getResult = String.valueOf(rs.getInt(searchColumnName));
//			}
//
//		} catch (SQLException e) {
//
//			System.out.println("e=>" + e);
//			e.printStackTrace();
//		}
//
//		return getResult;
//	}

	public static void  CustomersAlsoViewedItem_VerifyInDB(int iTestCaseRow) throws Throwable {

		String dbQuery = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

		// select * from PCS_ORDER_TRACKING where division_key=1 and
		// order_key=12139837;

		// String getResult = "";

		VerifyCustomersAlsoViewedItem(iTestCaseRow);

		Reporter.log("Clicking on Add to card Button");
		CommonMethods.addToCart();

		Reporter.log("Clicking on Checkout button");
		CommonMethods.checkOutBtn();

		Reporter.log("Clicking on Checkout at view cart button");
		CommonMethods.checkOutAtViewCartBtn();

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='complete-btn']",
				2);

		// LoginAtCheckOutAction.EnterCVV();

		Reporter.log("Clicking on 'Complete Order Btn'");
		CommonMethods.completeOrderBtn_newCheckOut();
		Thread.sleep(1000);
		Reporter.log("After 'Complete Order' button click; verifying post 'CompleteOrder' Validation ");
		CommonMethods.postCompleteOrderValidation();

		String strOrderNo = CommonMethods.OrderNo().getText();
		// String QUERY1 = "select * from PCS_ORDER_TRACKING where
		// division_key=1 and order_key='" + strOrderNo + "'";

		String strOutput = DBConnectAction.getQueryOutput(dbQuery, strOrderNo);

		System.out.println("strOutput=> " + strOutput);
		System.out.println("DB tested");

	}

	public static void  FrequentlyPurchasedItem_VerifyInDB(int iTestCaseRow) throws Throwable {

		String dbQuery = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

		// select * from PCS_ORDER_TRACKING where division_key=1 and
		// order_key=12139837;

		// String getResult = "";

		// CheckFrequentlyPurchasedAreaAction.verifyFrequentlyPurchasedSection(iTestCaseRow);

		Reporter.log("Clicking on Add to card Button");
		CommonMethods.addToCart();

		Reporter.log("Clicking on Checkout button");
		CommonMethods.checkOutBtn();

		Reporter.log("Clicking on Checkout at view cart button");
		CommonMethods.checkOutAtViewCartBtn();

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='complete-btn']",
				2);

		// LoginAtCheckOutAction.EnterCVV();

		Reporter.log("Clicking on 'Complete Order Btn'");
		CommonMethods.completeOrderBtn_newCheckOut();
		Thread.sleep(1000);
		Reporter.log("After 'Complete Order' button click; verifying post 'CompleteOrder' Validation ");
		CommonMethods.postCompleteOrderValidation();

		String strOrderNo = CommonMethods.OrderNo().getText();
		// String QUERY1 = "select * from PCS_ORDER_TRACKING where
		// division_key=1 and order_key='" + strOrderNo + "'";

		String strOutput = DBConnectAction.getQueryOutput(dbQuery, strOrderNo);

		System.out.println("strOutput=> " + strOutput);
		System.out.println("DB tested");

	}

	public static void  addToCartFuncationality(int iTestCaseRow) throws Throwable {

		String strTestCase;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		// try {

		System.out.println("Check for commit code ");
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
		// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_PaymentType);
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		String ItemKeyList = CommonMethods.getInputDataString();

		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");
			// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
			ArrayList<String> itemKeyListSearchRsltPage = SearchResultAction.addMultipleItemsInCart(ItemKeyList, 2, 2);
			ViewCartAction.verifyItemPresentAtShoopingCart(itemKeyListSearchRsltPage);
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

			ArrayList<String> itemKeyListSearchRsltPage = SearchResultAction.addMultipleItemsInCart(ItemKeyList, 2, 2);
			ViewCartAction.verifyItemPresentAtShoopingCart(itemKeyListSearchRsltPage);
			ViewCartPage.click_BackToShopping();
			Thread.sleep(2000);

			boolean isPDPPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductKeyxpath"),
					15);

			subTCList.add(
					"'Shopping Cart' => Click 'Back to shopping' --> User navigate to 'Product details page' Status=> "
							+ isPDPPagePresent);
			objSA.assertTrue(isPDPPagePresent,
					"'Shopping Cart' => Click 'Back to shopping' --> User navigate to 'Product details page'");

		}
		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

		// } catch (Throwable e) {
		// Assert.assertTrue(false, "Item added succesfully in shopping cart");
		// e.printStackTrace();
		//
		// Reporter.log("Failure cause : Unable to add item in shopping cart");
		// Log.error("Failure cause : Unable to add item in shopping cart");
		// // Assert.fail();
		// }
	}

	public static void addToCartFuncationality_N24(int iTestCaseRow) throws Throwable {

		String strTestCase;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		// try {

		System.out.println("Check for commit code ");
		strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);

		String strPassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);

		@SuppressWarnings("unused")
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Zipcode_PRO_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);

			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_QA_USA);

			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_PRO_USA);

		}

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		String ItemKeyList = CommonMethods.getInputDataString();
		Map<String, List<String>> ItemDetails = null;
		ArrayList<String> ProductList = null;
		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");
			// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

			// ArrayList<String> itemKeyListSearchRsltPage =
			// SearchResultAction.addMultipleItemsInCart(ItemKeyList, 2, 2);

			ItemDetails = SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 2, 2);
			ProductList = (ArrayList<String>) ItemDetails.get("itemKeyList");

			ViewCartAction.verifyItemPresentAtShoopingCart(ProductList);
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

			// ArrayList<String> itemKeyListSearchRsltPage =
			// SearchResultAction.addMultipleItemsInCart(ItemKeyList, 2, 2);

			ItemDetails = SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 2, 2);
			ProductList = (ArrayList<String>) ItemDetails.get("itemKeyList");
			ViewCartAction.verifyItemPresentAtShoopingCart(ProductList);
			ViewCartPage.click_BackToShopping();
			Thread.sleep(2000);

			boolean isPDPPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductKeyxpath"),
					15);

			subTCList.add(
					"'Shopping Cart' => Click 'Back to shopping' --> User navigate to 'Product details page' Status=> "
							+ isPDPPagePresent);
			objSA.assertTrue(isPDPPagePresent,
					"'Shopping Cart' => Click 'Back to shopping' --> User navigate to 'Product details page'");

		}

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

		// } catch (Throwable e) {
		// Assert.assertTrue(false, "Item added succesfully in shopping cart");
		// e.printStackTrace();
		//
		// Reporter.log("Failure cause : Unable to add item in shopping cart");
		// Log.error("Failure cause : Unable to add item in shopping cart");
		// // Assert.fail();
		// }
	}

}

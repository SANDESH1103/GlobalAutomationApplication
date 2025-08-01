package com.systemax.selenium.action;

//public class X1 {

//
//}

//package com.systemax.web.selenium.pages.home;

import java.awt.Font;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.google.common.collect.Multimap;
import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantVerifyAddToCartFunctionality;
import com.systemax.selenium.constants.ConstantViewCartFunctionality;
import com.systemax.selenium.constants.ConstantViewCartFunctionality_N24;

import com.systemax.selenium.page.AccountManagementPage;
import com.systemax.selenium.page.AllCategoriesPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CommonMethodsFunctional;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class ViewCartAction extends BaseClass{
	 
	ITestResult result;
	// ** The logger. */
	private static final Logger log = LogManager.getLogger(ViewCartAction.class.getName());
	//private final CommonMethodsFunctional CommonMethodsFunctional = new CommonMethodsFunctional();

	/** The methodeName. */
	private static String methodeName = "";

	// Font myFont = new Font("Courier", Font.BOLD | Font.ITALIC ,20);
	Font myFont = new Font("Courier", Font.BOLD, 20);

	public void checkLogoutLinkPresence(WebDriver driver) {
		try {
			if (CommonMethods.isElementPresent(getInstance().getDriver(),
					By.linkText(PropertyLoader.getInstance().getProperty("LogOut_LinkText")))) {
				log.info("The logout link is present");
			} else {
				log.error(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
				//logErrorToReporter();
				Reporter.log("Failure cause:- "
						+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
				Assert.fail();
			}
		} catch (Exception e) {
			log.error(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			//logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			Assert.fail();

		}
	}

	public void myShoppingListPopUpLinksVerification(WebDriver driver) throws Throwable {
		String ExpectedLinksOnPage[] = { "Create New List" };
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

		CommonMethodsFunctional.VerifyMultipleLinksOnPage(getInstance().getDriver(), ExpectedLinksOnPage, By.className("btnsShopList"),
					By.tagName("a"));

			Reporter.log("* "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListPopUpLinksClose"));
			getInstance().getDriver()
					.findElement(By.xpath(
							PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListPopUp_class")))
					.click();

		} catch (Exception e) {
			log.error(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			//logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			Assert.fail();
		}
	}

	public static  void deleteAllItemsInShoppingCart() throws Throwable {
		int intshoppingListCount = 0;
		List<WebElement> tr_collection_ShoppingCart;
		// CommonMethods.handling_OfferActivation_Frame();

		// **Count to restrict infinite execution.
		int loopCount = 1;
		// CommonMethods.handleFeedBackSurveyPopup_New();

		System.out.println("Deleteing 'Shopping Cart' Grid Content...");
		Reporter.log("Deleteing 'Shopping Cart' Grid Content...");
		// sandy changes
		// boolean isViewCartImageExist =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"),
		// 5);
		boolean isViewCartImageExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 2);

		System.out.println("isViewCartImageExist=> " + isViewCartImageExist + " xpath => "
				+ PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"));

		if (isViewCartImageExist) {
			Reporter.log("Verifying & deleting existing 'View Cart' items...");
			ViewCartPage.click_ViewCartImage();

			Thread.sleep(1000);

			boolean isCartEmpty = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 3);

			if (!isCartEmpty) {
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='__next']/div/main/div/div[2]/section[1]/div", 1);

				tr_collection_ShoppingCart =getInstance().getDriver().findElements(
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));
				String itemKey = "";
				intshoppingListCount = tr_collection_ShoppingCart.size();
				int totalNoofItems = intshoppingListCount;

				Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART TO DELETE=>  " + intshoppingListCount);
				System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART TO DELETE=> " + intshoppingListCount);

				// int col_num;

				int row_num = 55;

				while (intshoppingListCount >= 1 && !isCartEmpty && row_num > 0 && loopCount <= 30) {
					row_num = intshoppingListCount;

					String strXpath = PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")
							+ "[" + row_num + "]";

					boolean isItemExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(strXpath));

					System.out.println("strXpath=> " + strXpath + " \n isItemExist=> " + isItemExist);

					if (isItemExist) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
						Thread.sleep(1000);
						// itemKey =getInstance().getDriver()
						// .findElement(By.xpath(strXpath +
						// "//*[@class='item-no']/span/span[2]")).getText();
						itemKey =getInstance().getDriver()
								.findElement(
										By.xpath(strXpath + "//*[@class='item-no']//*[@class='itemHash']//span[2]"))
								.getText();

						CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
								By.xpath(strXpath + "//*[@class='link'][2]"), "remove");

						Thread.sleep(3000);

						tr_collection_ShoppingCart =getInstance().getDriver().findElements(By
								.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

						intshoppingListCount = tr_collection_ShoppingCart.size();

						isCartEmpty = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"),
								1);

					} else {
						System.out.println("Item doesn't find strXpath=> " + strXpath);
					}
					row_num--;

					loopCount++;
					System.out.println("Shopping Cart :- Deleted the Item with itemkey=> " + itemKey);

					System.out.println(
							"restricted loopCount================================================================================>>> "
									+ loopCount);
					System.out.println(
							"row_num================================================================================>>> "
									+ row_num);

				}
				Reporter.log(totalNoofItems + " item(s) in Shopping cart has been deleted");

			} else {
				Reporter.log("Shopping cart is already Empty / single Item");
			}
		} else {
			Reporter.log("View CartImage not available");
		}

		tr_collection_ShoppingCart =getInstance().getDriver()
				.findElements(By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		intshoppingListCount = tr_collection_ShoppingCart.size();

		if (loopCount >= 30 && intshoppingListCount >= 0) {

			Assert.assertTrue(false, "View cart page'--> delete all functionality working properly..");
		}

		Reporter.log("Delete 'Shopping cart' handled Successfully...");
	}

	public static  void deleteAlItemsInSaveForLaterGrid() throws Throwable {

		System.out.println("Deleteing 'Save For Later Cart' Grid Content... ");
		Reporter.log("Deleteing 'Save For Later Cart' Grid Content... ");

		List<WebElement> tr_collection_SavedForLater;
		int intSaveForLaterListCount = 0;
		// **Count to restrict infinite execution.
		int loopCount = 0;
		String itemKey = "";
		// sandy changes
		// boolean isViewCartImageExist =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"),
		// 5);
		boolean isViewCartImageExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 2);

		System.out.println("isViewCartImageExist=> " + isViewCartImageExist + " xpath => "
				+ PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"));

		if (isViewCartImageExist) {
			Reporter.log("Verifying & deleting existing 'Save For Later Cart' items... ");
			ViewCartPage.click_ViewCartImage();

			Thread.sleep(1000);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("ViewCartPage.SaveForLaterGrid.ViewCartExitXpath")));

			boolean isSaveForLaterCartExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("ViewCartPage.SaveForLaterGrid.ViewCartExitXpath"), 1);
			System.out.println("isSaveForLaterCartExist=> " + isSaveForLaterCartExist);
			if (isSaveForLaterCartExist) {
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray"), 1);

				// List<WebElement> tr_collection_SavedForLater =
				//getInstance().getDriver().findElements(
				// By.xpath("//*[@class='savedforlater'] //*[@class='fullWidth
				// flexWrapContent productTile']"));

				tr_collection_SavedForLater =getInstance().getDriver().findElements(
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray")));

				intSaveForLaterListCount = tr_collection_SavedForLater.size();
				int totalNoofItems = intSaveForLaterListCount;

				Reporter.log("NUMBER OF ROWS IN THIS SAVE FOR LATER CART TO DELETE => " + intSaveForLaterListCount);
				System.out
						.println("NUMBER OF ROWS IN THIS SAVE FOR LATER CART TO DELETE=> " + intSaveForLaterListCount);

				// int col_num;

				int row_num = 0;

				while (intSaveForLaterListCount >= 1 && isSaveForLaterCartExist && loopCount <= 30) {

					row_num = intSaveForLaterListCount;

					// String strXpath = "(//*[@class='savedforlater']
					// //*[@class='fullWidth flexWrapContent productTile']) ["
					// + row_num + "]";

					String strXpath = PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray")
							+ "[" + row_num + "]";
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strXpath + "//*[@class='link'][2]"));

					boolean isItemExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath(strXpath + "//*[@class='link'][2]"));

					System.out.println("strXpath=> " + strXpath + " \n isItemExist=> " + isItemExist);

					if (isItemExist) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

						itemKey =getInstance().getDriver()
								.findElement(By.xpath(strXpath + "//*[@class='item-no']/span/span[2]")).getText();

						System.out.println(
								" Save For Later Cart :- Deleteing the  Save For Later Item with itemkey=> " + itemKey);
						CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
								By.xpath(strXpath + "//*[@class='link'][2]"), "remove");
						//getInstance().getDriver().findElement(By.xpath(strXpath +
						// "//*[@class='link'][2]")).click();

						Thread.sleep(3000);

						// tr_collection_SavedForLater =
						//getInstance().getDriver().findElements(By.xpath(
						// " //*[@class='savedforlater'] //*[@class='fullWidth
						// flexWrapContent productTile']"));

						tr_collection_SavedForLater =getInstance().getDriver().findElements(By.xpath(
								PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray")));
						intSaveForLaterListCount = tr_collection_SavedForLater.size();

						isSaveForLaterCartExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("ViewCartPage.SaveForLaterGrid.ViewCartExitXpath"),
								1);

					} else {
						System.out.println("Item doesn't find strXpath=> " + strXpath);

					}
					row_num++;
					loopCount++;

					System.out.println(
							"View cart page --> 'Save for later' tile -->  Deleted the Item with itemkey=> " + itemKey);

					System.out.println(
							"restricted loopCount================================================================================>>> "
									+ loopCount);
					System.out.println(
							"row_num================================================================================>>> "
									+ row_num);
				}

				Reporter.log(totalNoofItems + " item(s) in  Save For Later cart has been deleted");

			} else {
				Reporter.log("Save For Later cart is already Empty / single Item");
			}

		}

		tr_collection_SavedForLater =getInstance().getDriver().findElements(
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray")));
		intSaveForLaterListCount = tr_collection_SavedForLater.size();

		if (loopCount >= 30 && intSaveForLaterListCount >= 0) {

			Assert.assertTrue(false,
					"'View cart page'--> 'Save for later' tile --> delete all functionality working properly..");
		}
		Reporter.log("Delete 'Save For Later  Cart' handled...");
	}

	public static  void viewCartUpdateQuantity() throws Throwable {
		System.out.println("Viewcart Update Quantity Code");
		// Reporter.log("Viewcart Update Quantity Code");

		try {
			Thread.sleep(1000);

			String strInitialtemQty = ViewCartPage.get_ItemQty().getText();

			int intInitialtemQty = Integer.valueOf(strInitialtemQty);

			String strItemPrice = ViewCartPage.get_ItemPrice().getText();

			System.out.println("strItemPrice => " + strItemPrice + " strItemQty => " + strInitialtemQty);

			double dblItemPrice;
			double dbSinglelItemPrice = 0;

			dblItemPrice = CommonMethods.getNumericDollerAmount(strItemPrice);

			System.out.println("strItemQty => " + strInitialtemQty);
			System.out.println("strItemPrice=> " + strItemPrice);

			if (intInitialtemQty > 1) {
				dbSinglelItemPrice = dblItemPrice / intInitialtemQty;
			} else {
				dbSinglelItemPrice = dblItemPrice;
			}

			int selectViewcartQty = 2;

			String viewcartQtyListBox = PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartQtyListBox");
			String viewcartQtyPreElementItem = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.viewcartQtyListBox.viewcartQtyPreElementItem");
			String viewcartQtyPostElementItem = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.viewcartQtyListBox.selectIndustry.viewcartQtyPostElementItem");

			int intItemQty = Integer.valueOf(strInitialtemQty);

			int[] intArrayExcludedNumbers = new int[] { intItemQty };

			System.out.println("Existing Selection Quantity value => " + intItemQty);
			getInstance().getDriver().findElement(By.xpath(viewcartQtyListBox)).click();

			List<WebElement> viewcartQtyList =getInstance().getDriver().findElements(By.xpath(viewcartQtyPreElementItem));

			selectViewcartQty = CommonMethods.getRandomWithExclusion(intItemQty,
					intItemQty + (viewcartQtyList.size() - 2), intArrayExcludedNumbers);

			for (WebElement webElement : viewcartQtyList) {

				webElement.findElement(By.xpath(viewcartQtyPreElementItem + "[" + 1 + "]" + viewcartQtyPostElementItem))
						.click();

				break;
			}

			System.out.println("Quantity value to change => " + selectViewcartQty);

			ViewCartPage.Select_ViewCartQuantityAtViewCart(viewcartQtyListBox, viewcartQtyPreElementItem,
					viewcartQtyPostElementItem, selectViewcartQty);

			Thread.sleep(1000);

			String strItemPricePostUpdate =getInstance().getDriver()
					.findElement(By.xpath("//*[@class='product-details'] //*[@class='priceArea']/div")).getText();

			String strItemQtyPostUpdate =getInstance().getDriver()
					.findElement(By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartQtyListBox")))
					.getText();

			System.out.println("strItemQtyPostUpdate=> " + strItemQtyPostUpdate);
			System.out.println("strItemPricePostUpdate=> " + strItemPricePostUpdate);

			double tempDblItemPricePostUpdate = CommonMethods.getNumericDollerAmount(strItemPricePostUpdate);

			BigDecimal dblItemPricePostUpdate = new BigDecimal(tempDblItemPricePostUpdate).setScale(2,
					RoundingMode.HALF_UP);

			System.out.println("dblItemPricePostUpdate=> " + dblItemPricePostUpdate);

			double tempActualCalulatedPriceAfterUpdate = dbSinglelItemPrice * Integer.valueOf(selectViewcartQty);

			BigDecimal tempActualCalulatedPriceAfterUpdate1 = new BigDecimal(tempActualCalulatedPriceAfterUpdate)
					.setScale(2, RoundingMode.HALF_UP);

			System.out.println("tempActualCalulatedPriceAfterUpdate1=> " + tempActualCalulatedPriceAfterUpdate1);

			System.out.println("After Change in Qty to " + selectViewcartQty + " Comparing earlier Single Item price=> "
					+ dbSinglelItemPrice + " dblItemPricePostUpdate:=> " + dblItemPricePostUpdate
					+ " with Calculted Price=>" + tempActualCalulatedPriceAfterUpdate1);

			Reporter.log("After Change in Qty to " + selectViewcartQty + " Comparing earlier Single Item price=> "
					+ dbSinglelItemPrice + " dblItemPricePostUpdate:=> " + dblItemPricePostUpdate
					+ " with Calculted Price=>" + tempActualCalulatedPriceAfterUpdate1);

			Thread.sleep(1000);

			Assert.assertEquals(dblItemPricePostUpdate, tempActualCalulatedPriceAfterUpdate1,
					"Quantity updated the price accordingly...");

			Thread.sleep(5000);

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	public static  void ViewCartCalculateShippingwithGroundSecondDayNextDay(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String zipCode = "";
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);
		String shippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality.Col_Shipping_Methods);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA);
			shippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality.Col_Shipping_Methods_QA);
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Zipcode_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA_CA);
			shippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality.Col_Shipping_Methods_QA_CA);
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Zipcode_QA_CA);

		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		deleteAllItemsInShoppingCart();
		SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
		verifyCalculateShippingByChangeZipCode(shippingMethod, zipCode, subTCList, objSA);

	}

	public static  void ViewCartCalculateShippingwithGroundSecondDayNextDay_N24(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		String strUserName = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);

		String strPassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);

		@SuppressWarnings("unused")
		String strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);
		String strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Shipping_Methods_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Zipcode_PRO_USA);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);

			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_QA_USA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);

			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);

			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);

			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_PROD_CANADA);
		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		deleteAllItemsInShoppingCart();
		SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
		verifyCalculateShippingByChangeZipCode(strShippingMethod, strZipcode, subTCList, objSA);

	}

	public static  void ViewCartCalculateShippingWithdiffZipcodeAndShippingMethods(int iTestCaseRow) throws Throwable {

		@SuppressWarnings("unused")
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_TestCaseName);
		String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
		// String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);
		String strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Shipping_Methods_PROD_USA);

		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Zipcode_PRO_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);
			// strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);
			// strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);
			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_USA);
			// strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);
			// strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);
			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);
			// strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
			strShippingMethod = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Shipping_Methods_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_PROD_CANADA);

		}
		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Address2);
		String strPhone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Extension);
		String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
		deleteAllItemsInShoppingCart();
		SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
		boolean isEstimatedShippingAmtPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.CalculateShippingExisitngAmt"),
				20);
		if (!isEstimatedShippingAmtPresent) {
			Reporter.log(
					"<---- Estimated shipping amount not present, Account doesn't contain any address first add address ---> ");
			System.out.println(
					"<---- Estimated shipping amount not present, Account doesn't contain any address first add address ---> ");
			AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
			AccountManagementPage.click_ShippingAddressLink();

			CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, strFirstName, strLastName, strCompanyName,
					strAddressLine1, strAddressLine2, strZipcode, strPhone, strExtension, true, true, true);
			ViewCartPage.click_ViewCartImage();
		}
		verifyCalculateShippingByChangeZipCodeAndShippingmethod(strShippingMethod, strZipcode);

	}

	public static  void ViewCartCalculateShippingPromoCode(int iTestCaseRow) throws Throwable {

		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA);
		String strPromocode = "";
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA);
			strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Promocode_QA);
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA_CA);
			strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Promocode_QA_CA);
		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		// String ItemKeyList = CommonMethods.getInputDataString();
		String ItemKeyList = PropertyLoader.getInstance().getProperty("PromocodeTcItemList");
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		deleteAllItemsInShoppingCart();

		SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

		verifyPromoCode(strPromocode);

	}

	public static  void ViewCartCalculateShippingPromoCode_N24(int iTestCaseRow) throws Throwable {

		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);
		String strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Promocode_PROD_USA);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
			strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Promocode_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);
			strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Promocode_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
			strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Promocode_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);
			strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Promocode_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
			strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Promocode_PROD_CANADA);
		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		// String ItemKeyList = CommonMethods.getInputDataString();
		// String ItemKeyList =
		// PropertyLoader.getInstance().getProperty("PromocodeTcItemList");
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		deleteAllItemsInShoppingCart();

		SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

		verifyPromoCode(strPromocode);

	}

	public static  String verifyPromoCode(String strPromocode) throws Throwable {
		boolean isSubTotalMatch = false;
		System.out.println("Verify PromoCode ...");
		Reporter.log("Verify PromoCode ... ");

		String strItemTotal = ViewCartPage.get_ItemTotal().getText();
		Reporter.log("Itemtotal before apply promocode-> " + strItemTotal);

		String strSubtotal = ViewCartPage.get_SubTotal().getText();
		Reporter.log("Subtotal before apply promocode-> " + strSubtotal);
		String strTotal = ViewCartPage.get_Total().getText();
		Reporter.log("Total before apply promocode-> " + strTotal);

		// ViewCartPage.click_PromoCodeLink();
		Reporter.log("<---Verify promocode discount at 'Cart summery' applied properly or not--->");
		double calSubTotal = calculatePromocodeValue(strPromocode);

		System.out.println("Calculated subtotal-> " + calSubTotal);
		String strSubtotalAfterPromo = ViewCartPage.get_SubTotal().getText();
		Reporter.log("Subtotal after apply promocode-> " + strSubtotalAfterPromo);
		String strTotalAfterPromo = ViewCartPage.get_Total().getText();
		Reporter.log("Total after apply promocode-> " + strTotalAfterPromo);

		double actualSubtotal = CommonMethods.getNumericDollerAmount(strSubtotalAfterPromo);
		if (Double.toString(calSubTotal).equals(Double.toString(actualSubtotal))) {
			isSubTotalMatch = true;
		}
		Assert.assertTrue(isSubTotalMatch,
				"Comparing  actualSubtotal on page=> " + actualSubtotal + " With calSubTotal=> " + calSubTotal);

		return String.valueOf(actualSubtotal);
	}

	public static  double calculatePromocodeValue(String strPromocode) throws ParseException, InterruptedException {

		double promocodeDiscount = applyPromoCodeForDiscount(strPromocode);

		String strItemPrice = ViewCartPage.get_ItemTotal().getText();

		double itemPrice = CommonMethods.getNumericDollerAmount(strItemPrice);
		double promoCodeDiscountAmt = CommonMethods.getRoundOffNumber(itemPrice * (promocodeDiscount / 100));
		double subTotal = itemPrice - promoCodeDiscountAmt;

		double subTotalRoundoff = CommonMethods.getRoundOffNumberWithPrecision(subTotal);
		System.out.println("Subtotal value" + " " + subTotalRoundoff);
		return subTotalRoundoff;

	}

	public static  double calculatePromocodeValue_Stacking(String strPromocode) throws Throwable {

		double promocodeDiscount = applyPromoCodeForDiscount_Stacking(strPromocode);

		String strItemPrice = ViewCartPage.get_ItemTotal().getText();

		double itemPrice = CommonMethods.getNumericDollerAmount(strItemPrice);
		double promoCodeDiscountAmt = CommonMethods.getRoundOffNumber(itemPrice * (promocodeDiscount / 100));
		double subTotal = itemPrice - promoCodeDiscountAmt;

		double subTotalRoundoff = CommonMethods.getRoundOffNumberWithPrecision(subTotal);
		System.out.println("Subtotal value" + " " + subTotalRoundoff);
		return subTotalRoundoff;

	}

	public static  double applyPromoCodeForDiscount(String strPromocode) throws ParseException, InterruptedException {

		// String promoCode =
		// PropertyLoader.getInstance().getProperty("ViewCartPage.PromoCode");

		ViewCartPage.enter_Promocode(strPromocode);
		ViewCartPage.click_ApplyButton();

		Thread.sleep(5000);

		String promoCodeValue = ViewCartPage.get_PromoCodeValue().getText();

		double promoCodeDiscount = CommonMethods.getNumericDollerAmount(promoCodeValue);

		System.out.println("Promocode  discount" + " " + promoCodeDiscount + " " + "Percent");
		return promoCodeDiscount;
	}

	public static  double applyPromoCodeForDiscount_Stacking(String strPromocode) throws Throwable {
		String promoCodeValue = "ABC";
		// String promoCode =
		// PropertyLoader.getInstance().getProperty("ViewCartPage.PromoCode");

		// boolean isHavePromocodeLinkVisible =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.PromoCodeLink"),
		// 10);

		// if (isHavePromocodeLinkVisible) {
		// ViewCartPage.click_PromoCodeLink();
		// }

		ViewCartPage.enter_Promocode(strPromocode);

		Thread.sleep(2000);

		ViewCartPage.click_ApplyButton();

		Thread.sleep(5000);
		System.out.println("Promocode " + strPromocode + " Applied Successfully");

		// if this value not available then assert the code here _Parag Sept24
		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.FieldXpathAfterApplyCode"), 10)) {
			promoCodeValue = ViewCartPage.get_PromoCodeValue().getText();

			Reporter.log("Promocode " + strPromocode + " Applied Successfully");
		} else {
			Assert.assertTrue(true, "Promocode " + strPromocode + " Applied Successfully");
		}

		double promoCodeDiscount = CommonMethods.getNumericDollerAmount(promoCodeValue);

		System.out.println("Promocode discount" + " " + promoCodeDiscount + " " + "Percent");
		return promoCodeDiscount;
	}

	public static  void ViewCartSaveForlaterFunctionality(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		@SuppressWarnings("unused")
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		@SuppressWarnings("unused")
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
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

		String ItemKeyList = CommonMethods.getInputDataString();

		deleteAlItemsInSaveForLaterGrid();

		deleteAllItemsInShoppingCart();

		SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

		System.out.println("Keep for Later Functionality Start here");

		System.out.println("Clicking the First Item to convert as 'Save For Later'  ");
		WebElement searchedItem;

		searchedItem = searchProductAtViewCartGrid(1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath("//*[@class='item-no']/span/span[2]"));

		String strViewCart_ItemKey = searchedItem.findElement(By.xpath("//*[@class='item-no']/span/span[2]")).getText();

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath("//*[@class='links-section flexDisplay']//*[@class='link'][1]"));
		searchedItem.findElement(By.xpath("//*[@class='links-section flexDisplay']//*[@class='link'][1]")).click();

		String searchedItemForSaveForLaterGridXpath = searchProductAtSavedForLaterCartGrid(strViewCart_ItemKey,
				subTCList, objSA);

		String strSavedForLater_ItemKey = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(searchedItemForSaveForLaterGridXpath + "//*[@class='item-no']/span/span[2]"),
				"saveForLaterItemKey").getText();
		boolean isItemSavedForLaterFound = strSavedForLater_ItemKey.toString().contains(strViewCart_ItemKey);

		System.out.println("isItemSavedForLaterFound =>" + isItemSavedForLaterFound + " with strViewCart_ItemKey=> "
				+ strViewCart_ItemKey + " strSavedForLater_ItemKey=> " + strSavedForLater_ItemKey);

		Reporter.log("isItemSavedForLaterFound =>" + isItemSavedForLaterFound + " with strViewCart_ItemKey=> "
				+ strViewCart_ItemKey + " strSavedForLater_ItemKey=> " + strSavedForLater_ItemKey);

		objSA.assertTrue(isItemSavedForLaterFound, "'Saved For Later' functionality Verified ");

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static  void ViewCartSaveForlaterFunctionality_N24(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		@SuppressWarnings("unused")
		String strUserName = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
		@SuppressWarnings("unused")
		String strPassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
		@SuppressWarnings("unused")
		String strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_QA_USA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String ItemKeyList = CommonMethods.getInputDataString();

		deleteAlItemsInSaveForLaterGrid();

		deleteAllItemsInShoppingCart();

		SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

		System.out.println("Keep for Later Functionality Start here");

		System.out.println("Clicking the First Item to convert as 'Save For Later'  ");
		WebElement searchedItem;

		searchedItem = searchProductAtViewCartGrid(1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath("//*[@class='item-no']/span/span[2]"));

		String strViewCart_ItemKey = searchedItem.findElement(By.xpath("//*[@class='item-no']/span/span[2]")).getText();

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath("//*[@class='links-section flexDisplay']//*[@class='link'][1]"));
		searchedItem.findElement(By.xpath("//*[@class='links-section flexDisplay']//*[@class='link'][1]")).click();

		String searchedItemForSaveForLaterGridXpath = searchProductAtSavedForLaterCartGrid(strViewCart_ItemKey,
				subTCList, objSA);

		String strSavedForLater_ItemKey = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(searchedItemForSaveForLaterGridXpath + "//*[@class='item-no']/span/span[2]"),
				"saveForLaterItemKey").getText();
		boolean isItemSavedForLaterFound = strSavedForLater_ItemKey.toString().contains(strViewCart_ItemKey);

		System.out.println("isItemSavedForLaterFound =>" + isItemSavedForLaterFound + " with strViewCart_ItemKey=> "
				+ strViewCart_ItemKey + " strSavedForLater_ItemKey=> " + strSavedForLater_ItemKey);

		Reporter.log("isItemSavedForLaterFound =>" + isItemSavedForLaterFound + " with strViewCart_ItemKey=> "
				+ strViewCart_ItemKey + " strSavedForLater_ItemKey=> " + strSavedForLater_ItemKey);

		objSA.assertTrue(isItemSavedForLaterFound, "'Saved For Later' functionality Verified ");

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static  WebElement searchProductAtViewCartGrid(int numberCount) throws InterruptedException, ParseException {
		Thread.sleep(1000);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));
		List<WebElement> tr_collection_Review =getInstance().getDriver()
				.findElements(By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		int rowCnt = tr_collection_Review.size();
		System.out.println("NUMBER OF ROWS IN THIS TABLE => " + rowCnt);
		int row_num;
		row_num = 1;
		WebElement retElement = null;
		for (WebElement trElement : tr_collection_Review) {

			String strItem = trElement.findElement(By.xpath("(//*[@class='item-no']/span/span[2])[" + row_num + "]"))
					.getText();
			System.out.println("strItem => " + strItem);

			if (row_num == numberCount) {

				retElement = trElement;
				break;
			}
			row_num++;
		}
		return retElement;
	}

	public  WebElement searchProductAtViewCartGrid(String itemKey_PD) throws InterruptedException {
		Thread.sleep(1000);
		List<WebElement> tr_collection_Review =getInstance().getDriver()
				.findElements(By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		int rowCnt = tr_collection_Review.size();
		System.out.println("NUMBER OF ROWS IN THIS TABLE => " + rowCnt);
		int row_num;
		row_num = 1;
		WebElement retElement = null;
		for (WebElement trElement : tr_collection_Review) {

			String strItem = trElement.findElement(By.xpath("//*[@id='__next']/div/main/div/div[2]/section[1]/div["
					+ row_num + "] //*[@class='item-no']/span/span[2]")).getText();
			System.out.println("strItem => " + strItem);
			if (strItem.trim().equalsIgnoreCase(itemKey_PD.trim())) {

				retElement = trElement;
				break;
			}
			row_num++;
		}
		return retElement;
	}

	public  static String searchProductAtSavedForLaterCartGrid(String itemKey_PD, ArrayList<String> subTCList,
			SoftAssert objSA) throws Exception {
		Thread.sleep(1000);
		String strXpath = "";
		int finalQty = 0;
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray")));
		List<WebElement> tr_collection_Review =getInstance().getDriver().findElements(
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray")));

		int rowCnt = tr_collection_Review.size();
		System.out.println("NUMBER OF ROWS IN THIS TABLE => " + rowCnt);
		int row_num;
		row_num = 1;
		WebElement retElement = null;
		for (WebElement trElement : tr_collection_Review) {
			strXpath = PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray") + "[" + row_num
					+ "]";
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), trElement);
			String strItemKey = trElement.findElement(By.xpath(strXpath + "//*[@class='item-no']/span/span[2]"))
					.getText();

			System.out.println("strItemKey => " + strItemKey);
			boolean isItemImageExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath(strXpath + "//img"));

			objSA.assertTrue(isItemImageExist, "'Save For Later Section Item Image'Should be Present");
			boolean isItemNameExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath(strXpath + "//*[@class='product-title']"));
			subTCList.add("'Item Name' At Save For Later Cart' present Status=> " + isItemNameExist);

			objSA.assertTrue(isItemNameExist, "'Item Name' At Save For Later Cart's Should be Present");

			String itemName =getInstance().getDriver().findElement(By.xpath(strXpath + "//*[@class='product-title']/a/p"))
					.getText();

			Reporter.log("'Save For Later Cart=>Item Name=>" + itemName);

			String itemQty =getInstance().getDriver().findElement(By.xpath(strXpath + "//*[@class='savelaterQtyLabel']"))
					.getText();
			int qty = (int) (CommonMethods.getNumericDollerAmount(itemQty));
			finalQty = finalQty + qty;

			if (strItemKey.trim().equalsIgnoreCase(itemKey_PD.trim())) {

				retElement = trElement;
				break;
			}
			row_num++;

		}

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), retElement);

		boolean isSaveForLaterTitleQtyExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("(//*[@class='section_title_h3'])[2]"));

		subTCList.add("'Number of Item's' At Save For Later Tile' present Status=> " + isSaveForLaterTitleQtyExist);

		objSA.assertTrue(isSaveForLaterTitleQtyExist, "'Item Quantity' At 'Save For Later Tile'Should be Present");

		return strXpath;
	}

	public static  void ViewCartDeleteAllItemsFunctionality(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		@SuppressWarnings("unused")
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		@SuppressWarnings("unused")
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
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

		Assert.assertTrue(LoginGecWebAction.isuserLoggedIn(),
				"'Login page'--> Enter credentials--> Click signin CTA--> 'Home page' displayed.");

		deleteAllItemsInShoppingCart();

	}

	public static  void ViewCartDeleteAllItemsFunctionality_N24(int iTestCaseRow) throws Throwable {

		@SuppressWarnings("unused")
		String strUserName = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
		@SuppressWarnings("unused")
		String strPassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
		@SuppressWarnings("unused")
		String strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);

			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);

			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_QA_USA);

			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);

			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);

			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
		}
		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		// String ItemKeyList = CommonMethods.getInputDataString();

		Assert.assertTrue(LoginGecWebAction.isuserLoggedIn(),
				"'Login page'--> Enter credentials--> Click signin CTA--> 'Home page' displayed.");

		deleteAllItemsInShoppingCart();

	}

	public  WebElement get_CartEmptyMsg() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath")),
				methodeName);
	}

	public static  void verifyCalculateShippingByChangeZipCode(String shippingMethod, String zipCode,
			ArrayList<String> subTCList, SoftAssert objSA) throws Throwable {

		System.out.println("Verify CalculateShipping by change in ZipCode");
		Reporter.log("Verify CalculateShipping by change in ZipCode");

		String strExistingAmt = ViewCartPage.get_CalculateShippingExisitngAmt().getText();
		System.out.println("strExistingAmt=>  " + strExistingAmt);

		Double dblExistingAmt = CommonMethods.getNumericDollerAmount(strExistingAmt);
		System.out.println("dblExistingAmt=> " + dblExistingAmt);
		Thread.sleep(1000);
		ViewCartPage.hover_EstimateShippingTooltip();
		String EstimateShippingToolTipmsg = ViewCartPage.get_EstimateShippingToolTipmsg().getText();
		Reporter.log("Estimate ShippingToolTip Msg At Cart Summery=>" + EstimateShippingToolTipmsg);
		Thread.sleep(1000);
		ViewCartPage.click_CalculateShippingLink();

		ViewCartPage.enter_CalculateShippingZipCode("305");
		boolean isGetShippingCostButtonPresent = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("ViewCartPage.viewcartSummary.CalculateShippingGetshippingcostButton"),
						10);
		subTCList.add("'Invalid Zipcode'=> 'Get Shipping Cost Button' Should Not Be Present=> "
				+ !isGetShippingCostButtonPresent);

		objSA.assertFalse(isGetShippingCostButtonPresent, "'Invalid Zipcode'=> 'Get Shipping Cost Button' Present");

		ViewCartPage.click_EstimateShippingText();

		ViewCartPage.enter_CalculateShippingZipCode(zipCode);

		ViewCartPage.click_EstimateShippingText();

		ViewCartPage.radio_ShippingMethods(shippingMethod);

		ViewCartPage.checkBox_ResidentialAddress();

		ViewCartPage.click_CalculateShippingGetshippingcostButton();

		Thread.sleep(3000);
		Double strNewShippingAmt = CommonMethods
				.getNumericDollerAmount(ViewCartPage.get_CalculateShippingExisitngAmt().getText());

		System.out.println("Comparing strExistingAmt =>" + dblExistingAmt + " with  strNewShippingAmt=> "
				+ strNewShippingAmt + "Its should not be match");

		Reporter.log("Comparing strExistingAmt =>" + dblExistingAmt + " with  strNewShippingAmt=> " + strNewShippingAmt
				+ " Amount should not be equal");

		// objSA.assertTrue(!(String.valueOf(dblExistingAmt).equals(String.valueOf(strNewShippingAmt))),
		// "Shipping cost doesn't match");
		objSA.assertFalse((String.valueOf(dblExistingAmt).equals(String.valueOf(strNewShippingAmt))),

				"Zipcode-->" + zipCode + " Shipping method--> " + shippingMethod + "'Shipping cost' Previous --> "
						+ dblExistingAmt + "  New cost--> " + strNewShippingAmt + " match");

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static  void verifyCalculateShippingByChangeZipCodeAndShippingmethod(String shippingMethod, String zipCode)
			throws Throwable {
		SoftAssert objSA = new SoftAssert();

		String[] zipCodeArray = {};
		String[] shippingMethodArray = {};

		zipCodeArray = zipCode.split(",");

		shippingMethodArray = shippingMethod.split(",");
		for (int i = 0; i < zipCodeArray.length; i++) {

			for (int j = 0; j < shippingMethodArray.length; j++) {

				System.out.println("Verify CalculateShipping by change in ZipCode and shipping method");
				Reporter.log("Verify CalculateShipping by change in ZipCode and shipping method");

				String strExistingAmt = ViewCartPage.get_CalculateShippingExisitngAmt().getText();
				System.out.println("strExistingAmt=>  " + strExistingAmt);

				Double dblExistingAmt = CommonMethods.getNumericDollerAmount(strExistingAmt);
				System.out.println("dblExistingAmt=> " + dblExistingAmt);

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.ShippingMethodText"),
						30);

				String strShippingMethod = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.ShippingMethodText")),
						"").getText();

				if (!(strShippingMethod.equalsIgnoreCase("Ground")
						&& shippingMethodArray[j].equalsIgnoreCase("Ground"))) {
					ViewCartPage.click_CalculateShippingLink();

					if (shippingMethodArray[j].equalsIgnoreCase("Ground")) {
						ViewCartPage.enter_CalculateShippingZipCode(zipCodeArray[i]);
					}

					Thread.sleep(1000);

					ViewCartPage.radio_ShippingMethods(shippingMethodArray[j]);
					Thread.sleep(1000);
					ViewCartPage.checkBox_ResidentialAddress();

					ViewCartPage.click_CalculateShippingGetshippingcostButton();

					Thread.sleep(3000);

					String strShippingMethodText = CommonMethods.getStringTrimmingSpaces(CommonMethods
							.getElement(getInstance().getDriver(), By.xpath("(//*[@class='spaceBetween boldText'])[3]"), "")
							.getText());
					boolean isShippingMethodTextMatch = strShippingMethodText.equalsIgnoreCase(shippingMethodArray[j]);

					objSA.assertTrue(isShippingMethodTextMatch,
							"Zipcode--> " + zipCodeArray[i] + " Shopping cart--> Selected radio button-->"
									+ shippingMethodArray[j] + " Shipping method text--> " + strShippingMethodText
									+ " match");

					Double strNewShippingAmt = CommonMethods
							.getNumericDollerAmount(ViewCartPage.get_CalculateShippingExisitngAmt().getText());

					System.out.println("Comparing strExistingAmt =>" + dblExistingAmt + " with  strNewShippingAmt=> "
							+ strNewShippingAmt + "Its should not be match");

					Reporter.log("Zipcode-->" + zipCodeArray[i] + " Shipping method--> " + shippingMethodArray[j]
							+ " Comparing strExistingAmt =>" + dblExistingAmt + " with  strNewShippingAmt=> "
							+ strNewShippingAmt + " Amount should not be equal");

					objSA.assertFalse((String.valueOf(dblExistingAmt).equals(String.valueOf(strNewShippingAmt))),

							"Zipcode-->" + zipCodeArray[i] + " Shipping method--> " + shippingMethodArray[j]
									+ "'Shipping cost' Previous --> " + dblExistingAmt + " New --> " + strNewShippingAmt
									+ " match");

				}
			}

		}

		objSA.assertAll();

	}

	public static  void interactShareTab(int iTestCaseRow, boolean isWithLogin) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();

		// SoftAssert objSA = new SoftAssert();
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
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_PaymentType);
			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_AddressType);

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isWithLogin) {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				deleteAllItemsInShoppingCart();

			}
			SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
			// sandy changes
			// boolean isViewCartImageExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"),
			// 5);
			boolean isViewCartImageExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 2);

			System.out.println("isViewCartImageExist=> " + isViewCartImageExist + " xpath => "
					+ PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"));

			String strSenderName = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.SenderName");
			String strSenderEmail = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.SenderEmail");
			String strRecipientsName = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.RecipientsName");
			String strRecipientsEmail = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.RecipientsEmail");
			if (isViewCartImageExist) {

				ViewCartPage.click_ViewCartImage();
				boolean isEmailSpecificationModel = true;
				verifyShareCartBymail(isEmailSpecificationModel, strSenderName, strSenderEmail, strRecipientsName,
						strRecipientsEmail);

			}
		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());

			Assert.fail();
		}
	}

	public static  void interactShareTab_N24(int iTestCaseRow, boolean isWithLogin) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();

		// SoftAssert objSA = new SoftAssert();
		try {

			String strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);

			String strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
			@SuppressWarnings("unused")
			String strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);

				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);

				strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);

				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);

				strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);

				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_QA_USA);

				strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);

				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);

				strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);

				strPassword = ExcelUtils.getCellData(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);

				strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
			}
			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_PaymentType);
			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_AddressType);

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isWithLogin) {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				deleteAllItemsInShoppingCart();

			}
			SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
			// sandy changes
			// boolean isViewCartImageExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"),
			// 5);
			boolean isViewCartImageExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 2);

			System.out.println("isViewCartImageExist=> " + isViewCartImageExist + " xpath => "
					+ PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"));

			String strSenderName = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.SenderName");
			String strSenderEmail = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.SenderEmail");
			String strRecipientsName = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.RecipientsName");
			String strRecipientsEmail = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.RecipientsEmail");
			if (isViewCartImageExist) {

				ViewCartPage.click_ViewCartImage();
				boolean isEmailSpecificationModel = true;
				verifyShareCartBymail(isEmailSpecificationModel, strSenderName, strSenderEmail, strRecipientsName,
						strRecipientsEmail);

			}
		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());

			Assert.fail();
		}
	}

	public static  void verifySharedCardMailCartDetailsAndPlaceOrder(int iTestCaseRow) throws Throwable {
		int loopCount = 0;
		boolean isEmailSpecificationModel = true;
		boolean isProductNameMatch = false;
		boolean isProductKeyMatch = false;
		String strSharedCartProductName = "";
		String strSharedCartProductKey = "";
		Map<String, List<String>> ProductDetails = null;
		List<String> ProductKeyList = new ArrayList<String>();
		List<String> ProductNameList = new ArrayList<String>();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_PRO_USA);
			String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_TempEmailWebAddress_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_TempEmailWebAddress_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_TempEmailWebAddress_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_TempEmailWebAddress_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Zipcode_QA_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_TempEmailWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Zipcode_PROD_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_TempEmailWebAddress_PROD_CANADA);

			}

			String paymentType = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_PaymentType);

			String strTempMailDomain = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_TempMailDomain);
			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantViewCartFunctionality_N24.Col_AddressType);

			String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_FirstName);
			String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_LastName);
			String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_CardName);
			String companyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_CompanyName);
			String addressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Address1);
			String addressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Address2);
			String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_PhoneNumber);
			String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Extension);
			String CVV = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_CVC);
			String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Month);
			String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Year);
			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			String parentwindow =getInstance().getDriver().getWindowHandle();
			String strRecipientsEmail = userName.substring(0, (userName.indexOf('@'))) + strTempMailDomain;
			System.out.println("strRecipientsEmail --> " + strRecipientsEmail);
			tempEmailWebAddress = tempEmailWebAddress + strRecipientsEmail;
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);

				verifyShareCartBymail(isEmailSpecificationModel, lastName, userName, firstName, strRecipientsEmail);
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.CloseIcon")),
						"EmailSpecificationCloseIcon");

				Reporter.log("Verify 'shared cart' received in Receiver inbox or not");
				TempEmailAction.verifyGlobalSharedCartMailTemp(parentwindow, strRecipientsEmail, tempEmailWebAddress);
				ProductKeyList = ProductDetails.get("itemKeyList");
				ProductNameList = ProductDetails.get("itemNameList");
				Reporter.log("Verify 'shared cart' details match or not");
				strSharedCartProductName = ViewCartPage.get_ShoppingCartItemName("").getText();
				Reporter.log("Shared Cart Product Name --> " + strSharedCartProductName);
				isProductNameMatch = ProductNameList.get(0).equalsIgnoreCase(strSharedCartProductName);
				strSharedCartProductKey = ViewCartPage.get_ShoppingCartItemKey("").getText();
				Reporter.log("Shared Cart Product Key --> " + strSharedCartProductKey);
				isProductKeyMatch = ProductKeyList.get(0).equalsIgnoreCase(strSharedCartProductKey);
				Assert.assertTrue(isProductNameMatch && isProductKeyMatch,
						"'Shrared cart details' --> 'Shopping cart' and Email match");
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
				Reporter.log("Login to Site...");
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strRecipientsEmail, password);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				deleteAllItemsInShoppingCart();

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);

				verifyShareCartBymail(isEmailSpecificationModel, lastName, userName, firstName, strRecipientsEmail);
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.CloseIcon")),
						"EmailSpecificationCloseIcon");
				Thread.sleep(1000);
				LoginGecWebPage.hover_LoginMyAccountCommonButton();
				LoginGecWebPage.click_SignoutButton();
				Reporter.log("Verify 'shared cart' received in Receiver inbox or not");
				TempEmailAction.verifyGlobalSharedCartMailTemp(parentwindow, strRecipientsEmail, tempEmailWebAddress);
				/**
				 * As we need to check login with different account user able to
				 * place order or not.
				 **/
				Thread.sleep(4000);
				ProductKeyList = ProductDetails.get("itemKeyList");
				ProductNameList = ProductDetails.get("itemNameList");
				Reporter.log("Verify 'shared cart' details match or not");
				strSharedCartProductName = ViewCartPage.get_ShoppingCartItemName("").getText();
				isProductNameMatch = ProductNameList.get(0).equalsIgnoreCase(strSharedCartProductName);
				Reporter.log("Shared Cart Product Name --> " + strSharedCartProductName);
				strSharedCartProductKey = ViewCartPage.get_ShoppingCartItemKey("").getText();
				Reporter.log("Shared Cart Product Key --> " + strSharedCartProductKey);
				isProductKeyMatch = ProductKeyList.get(0).equalsIgnoreCase(strSharedCartProductKey);
				Assert.assertTrue(isProductNameMatch && isProductKeyMatch,
						"'Shrared cart details' --> 'Shopping cart' and Email match");

				Reporter.log("<-- Sign in with differant email id --> ");
				LoginGecWebAction.completeSignIn(strRecipientsEmail, password);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}
			Reporter.log("<-- Verify whether user able to place order with different credentials -->");
			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Complete order page' no address present--> first Add address -->");

				CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
						addressLine1, addressLine2, zipcode, phoneNumber, extension, false, true, true);
			}

			boolean isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
					1);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));
			Thread.sleep(2000);
			boolean isAddCardSectionExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
					5);

			System.out.println("isAddCardCardExist => " + isAddCardSectionExist);
			String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

			if (isAddCardSectionExist) {

				CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, paymentType,
						inputRandomCardNoWithType, cardHolderName, addressLine1, addressLine2, CVV, month, year,
						zipcode);
			} else if (!isAddCardSectionExist && !isMainCVCExist) {
				CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, paymentType,
						inputRandomCardNoWithType, cardHolderName, addressLine1, addressLine2, CVV, month, year,
						zipcode);
			}

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _12June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton();

		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());

			Assert.fail();
		}
	}

	public static  void verifyShareCartBymail(boolean isEmailSpecificationModel, String senderName, String senderEmail,
			String RecipientsName, String RecipientsEmail) throws Throwable {

		// int noOfMemberTobeSelect = 0;
		// int selectCount = 0;
		// int randomIndex = 0;
		// boolean isSharedCartPresent = false;
		// SoftAssert objSA = new SoftAssert();
		// ArrayList<String> sharedMembersEmailIdList = new ArrayList<String>();

		ViewCartPage.click_ViewCartMenuBarShareTab();

		boolean isShareItWithMemborsOptionPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ShareTab.ShareItWithMemberOptionsXpath")));
		if (!isShareItWithMemborsOptionPresent) {
			System.out.println(
					"Share it with membors option not present User click ViewCart Menu Bar Share tab  without login");

			Reporter.log(
					"Share it with membors option not present User click ViewCart Menu Bar Share tab  without login");
		} else {
			System.out.println("Share it with members option  present User click ViewCart Menu Bar Share tab by login");
			Reporter.log("Share it with members option  present User click ViewCart Menu Bar Share tab  by login");
		}
		if (isEmailSpecificationModel) {
			ViewCartPage.click_EmailSpecifications();

			String strSenderName = ViewCartPage.get_SenderNameElement().getAttribute("value");
			String strSenderEmailid = ViewCartPage.get_SenderEmailElement().getAttribute("value");
			boolean isSenderNameEmpty = strSenderName.isEmpty();
			boolean isSenderEmailEmpty = strSenderEmailid.isEmpty();

			if (isSenderNameEmpty && isSenderEmailEmpty) {
				System.out.println("Sender name and  email id by default not present user is  not login");

				Reporter.log("Sender name and  email id by default not present user is  not login");

				ViewCartPage.enter_SenderName(senderName);
				ViewCartPage.enter_SenderEmailId(senderEmail);

			}

			ViewCartPage.enter_RecipientsName(RecipientsName);
			ViewCartPage.enter_RecipientsEmail(RecipientsEmail);

			ViewCartPage.click_EmailSendButton();

			boolean isMailSendConformationMsgExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.mailSendConformationmsgXpath"),
					10);

			String strMailSendConformationMsg = ViewCartPage.get_MailSendConformationMsgElement().getText();
			CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "ViewcartEmailShareTakeScForreferance");
			System.out.println("isMailSendConformationMsgExist=====> " + isMailSendConformationMsgExist);
			if (isMailSendConformationMsgExist && strMailSendConformationMsg.contains(PropertyLoader.getInstance()
					.getProperty("ViewCartPage.ShreTab.EmailSpecifictions.mailSendConformationmsg"))) {

				Reporter.log("Post validation=====> Mail send conformation message seen on web=> "
						+ strMailSendConformationMsg);
				System.out.println("Mail send successfully");
				Reporter.log("Mail send successfully");

			} else {
				System.out.println("Mail send successfully");
				Assert.assertTrue(false, "Mail send successfully");

			}
		} else {

			// ViewCartPage.click_ShareItWithMembers();
			//
			// boolean isSharedMembersPresent =
			// CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
			// "xpath=="
			// +
			// PropertyLoader.getInstance().getProperty("ViewCartPage.ShreTab.ShareItWithMembers.MembersList"),
			// 2);
			// Assert.assertTrue(isSharedMembersPresent,
			// "'Shopping cart'-->Click Share-->Share it with members--> Shared
			// members present");
			// String strSharedMembersGridXpath = PropertyLoader.getInstance()
			// .getProperty("ViewCartPage.ShreTab.ShareItWithMembers.MembersList");
			// List<WebElement> sharedMembersList =
			// CommonMethods.getAllElements(getInstance().getDriver(),
			// By.xpath(strSharedMembersGridXpath));
			// int sharedMembersListcount = sharedMembersList.size();
			//
			// if (sharedMembersListcount < 4) {
			// noOfMemberTobeSelect = CommonMethods.getRandomInt(1,
			// sharedMembersList.size());
			// } else {
			// noOfMemberTobeSelect = CommonMethods.getRandomInt(1,
			// sharedMembersList.size() - 3);
			// }
			// System.out.println("noOfMemberTobeSelect--> " +
			// noOfMemberTobeSelect);
			// while (selectCount < noOfMemberTobeSelect) {
			// randomIndex = CommonMethods.getRandomInt(1,
			// sharedMembersList.size());
			// boolean isCartAlreadySharedWithMember =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" + strSharedMembersGridXpath + "[" + randomIndex + "]" +
			// PropertyLoader.getInstance()
			// .getProperty("ViewCartPage.ShreTab.ShareItWithMembers.SharedTick"),
			// 1);
			// // System.out.println("sharedMembersEmailId-> " +
			// // sharedMembersList.get(randomIndex).getText());
			// //
			// sharedMembersEmailIdList.add(sharedMembersList.get(randomIndex).getText());
			// if (!(isCartAlreadySharedWithMember)) {
			//
			// String strMemberEmailId =
			// ViewCartPage.get_ShareMemberEmailId(randomIndex).getText();
			// System.out.println("strMemberEmailId--> " + strMemberEmailId);
			// ViewCartPage.get_SearchCompanyMemberTf().sendKeys(strMemberEmailId);
			// // ViewCartPage.enter_CompanyMemberEmailId(strMemberEmailId);
			// ViewCartPage.click_ShareItWithMembersSearchButton();
			// sharedMembersEmailIdList.add(strMemberEmailId);
			// ViewCartPage.click_ShareItWithMembersShareLink(1);
			// Thread.sleep(500);
			// CommonMethods.enterKeysAndCtrAInText(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance()
			// .getProperty("ViewCartPage.ShreTab.ShareItWithMembers.SearchCompanymembersTf")),
			// Keys.CLEAR, "");
			// //
			// ViewCartPage.get_SearchCompanyMemberTf().sendKeys(Keys.TAB.CONTROL.A);
			//
			// Thread.sleep(500);
			// selectCount++;
			// }
			//
			// }
			//
			// Reporter.log("Verify Shared cart present or not in selected
			// members account");
			//
			// for (int i = 0; i < sharedMembersEmailIdList.size(); i++) {
			//
			// LoginGecWebPage.hover_LoginMyAccountCommonButton();
			//
			// LoginGecWebPage.click_SignoutButton();
			//
			// // **If home page displayed instead of login page for checkout
			// // flow
			// LoginGecWebAction.click_Login_MyAccount_CommonLink();
			// LoginGecWebAction.click_Popup_Login_button();
			//
			// LoginGecWebAction.enterUserCredentialsAndSignIn(sharedMembersEmailIdList.get(i),
			// "Newuser@12");
			//
			// AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("RETRIVE_SHARED_CARTS");
			// Thread.sleep(1000);
			//
			// AccountManagementPage.click_RetriveSharedListDateDropdown();
			// List<WebElement> allDateDropdownOptionsList =
			// CommonMethods.getAllElements(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance()
			// .getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));
			// for (int j = 0; j < allDateDropdownOptionsList.size(); j++) {
			// String strDateOptions =
			// allDateDropdownOptionsList.get(j).getText();
			// System.out.println("Options--> " + strDateOptions);
			// if
			// (strDateOptions.equalsIgnoreCase(PropertyLoader.getInstance().getProperty(
			// "AccountManagemantPage.RetriveSharedCarts.DateDropdown.OptionsList.TodayText")))
			// {
			// CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
			// allDateDropdownOptionsList.get(j));
			// allDateDropdownOptionsList.get(j).click();
			// break;
			// }
			// }
			//
			// List<WebElement> allSharedCartsList =
			// CommonMethods.getAllElements(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance()
			// .getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")));
			//
			// int noOfSharedCartTilecount = allSharedCartsList.size();
			//
			// for (int j = 1; j <= noOfSharedCartTilecount; j++) {
			//
			// String Xpath = PropertyLoader.getInstance().getProperty(
			// "AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath")
			// + "[" + j + "]";
			//
			// String strshoppingListNameXpath = Xpath +
			// PropertyLoader.getInstance()
			// .getProperty("AccountsHomePage.ManageOrders.ShoppingList.shoppingListNameXpath");
			// String strshoppingListName = AccountManagementPage
			// .get_ShoppingListNameElement(strshoppingListNameXpath).getText();
			//
			// if (strshoppingListName.equalsIgnoreCase("")) {
			// isSharedCartPresent = true;
			// break;
			// }
			//
			// }
			//
			// objSA.assertTrue(isSharedCartPresent,
			// "Shared member account mail id--> " +
			// sharedMembersEmailIdList.get(i) + " Shared cart present");
			// isSharedCartPresent = false;
			//
			// }
		}
	}

	public static  void verifyItemPresentAtShoopingCart(ArrayList<String> itemKey_SearchResultPageList)
			throws ParseException {
		boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 2);
		boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

			List<WebElement> shoppingCartGridList =getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int intshoppingCartGridCount = shoppingCartGridList.size();

			Reporter.log("Number Of Rows In Shopping Cart =>  " + intshoppingCartGridCount);
			System.out.println("Number Of Rows In Shopping Cart =>  " + intshoppingCartGridCount);

			boolean searchRoundFlag = false;
			String itemKey_ShoppingCartItem = "";

			searchRoundFlag = false;
			boolean isItemFoundAtShoppingCart = false;

			for (int i = intshoppingCartGridCount; i >= 1; i--) {
				isItemFoundAtShoppingCart = false;
				String strShoppingCartGridXpath = PropertyLoader.getInstance()
						.getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]";

				boolean isShoopingCartItemExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath(strShoppingCartGridXpath));

				System.out.println("strShoppingCartGridXpath=> " + strShoppingCartGridXpath
						+ " \n isShoopingCartItemExist=> " + isShoopingCartItemExist);

				if (isShoopingCartItemExist) {

					itemKey_ShoppingCartItem = ViewCartPage.get_ItemkeyElement(strShoppingCartGridXpath).getText();

					System.out.println("'Shopping Cart's ItemKey  => " + itemKey_ShoppingCartItem);

					if (itemKey_SearchResultPageList.contains(itemKey_ShoppingCartItem)) {

						System.out.println(
								"Post validation=>'Search Result Page's ItemKey matched with 'Shopping Cart's ItemKey "
										+ itemKey_ShoppingCartItem);
						Reporter.log(
								"Post validation=>'Search Result Page's ItemKey matched with 'Shopping Cart's ItemKey "
										+ itemKey_ShoppingCartItem);
						isItemFoundAtShoppingCart = true;

					} else {
						System.out.println(" 'Search Result Page's ItemKey=> " + itemKey_SearchResultPageList
								+ " doesn't match with 'Shopping Cart's ItemKey => " + itemKey_ShoppingCartItem);
						isItemFoundAtShoppingCart = false;
					}

				} else {
					System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
				}

			}

			searchRoundFlag = isItemFoundAtShoppingCart;

			Assert.assertTrue(searchRoundFlag, "'Search Result Page's ItemKey=> " + itemKey_SearchResultPageList
					+ "  Matches 'Shopping Cart's ItemKey => " + itemKey_ShoppingCartItem);

		} else {
			System.out.println("Post validation=>Cart is empty And The Item not added  to cart");
			Reporter.log("Post validation=>Cart is empty And The Item not added  to cart ");
			Assert.fail("Post validation=>Cart is empty And Items not added  to cart");
		}

	}

	public static  void viewCartUpdateQtyAddWarrantyVerifyOrderSummery(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password);

		// String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantViewCartFunctionality.Col_ItemKeys_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA);
			// itemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantViewCartFunctionality.Col_ItemKeys_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA_CA);

		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String ItemKeyList = PropertyLoader.getInstance().getProperty("ViewCartPage.WarrantyItemList");
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		deleteAllItemsInShoppingCart();

		SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);
		viewCartCalculateWarrantyAmt(subTCList, objSA);

	}

	public static  void viewCartUpdateQtyAddWarrantyVerifyOrderSummery_N24(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);

		String strPassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);

		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String ItemKeyList = PropertyLoader.getInstance().getProperty("ViewCartPage.WarrantyItemList");
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		deleteAllItemsInShoppingCart();

		SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);
		viewCartCalculateWarrantyAmt(subTCList, objSA);

	}

	public static  void viewCartCalculateWarrantyAmt(ArrayList<String> subTCList, SoftAssert objSA) throws Throwable {

		try {

			Thread.sleep(1000);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.WarrantySection.ExpandedView")));

			boolean isWarrantySectionExpandedViewPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.WarrantySection.ExpandedView")));
			Assert.assertTrue(isWarrantySectionExpandedViewPresent,
					"Warranty Section Should be Present On Shopping Cart");

			if (isWarrantySectionExpandedViewPresent) {
				String strInitialtemQtyInCart = ViewCartPage.get_ItemQty().getText();

				int intInitialtemQty = Integer.valueOf(strInitialtemQtyInCart);

				String strItemPriceInCart = ViewCartPage.get_ItemPrice().getText();

				System.out.println("strItemPriceInCart => " + strItemPriceInCart + " strInitialtemQtyInCart => "
						+ strInitialtemQtyInCart);

				String strItemPriceInSummery = ViewCartPage.get_ItemTotal().getText();
				Reporter.log("'Without Warranty Plan'=> Itemtotal=> " + strItemPriceInSummery);

				String strSubtotalInSummery = ViewCartPage.get_SubTotal().getText();
				Reporter.log("'Without Warranty Plan'=> Subtotal=> " + strSubtotalInSummery);
				String strTotal = ViewCartPage.get_Total().getText();
				Reporter.log("'Without Warranty Plan'=> Total=> " + strTotal);

				double dblItemPrice;
				@SuppressWarnings("unused")
				double dbSinglelItemPrice = 0;

				dblItemPrice = CommonMethods.getNumericDollerAmount(strItemPriceInCart);

				System.out.println("strItemQty => " + strInitialtemQtyInCart);
				System.out.println("strItemPrice=> " + strItemPriceInCart);

				if (intInitialtemQty > 1) {
					dbSinglelItemPrice = dblItemPrice / intInitialtemQty;
				} else {
					dbSinglelItemPrice = dblItemPrice;
				}
				// Reporter.log("Viewcart Update Quantity Code");

				int selectViewcartQty = 2;

				String viewcartQtyListBox = PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartQtyListBox");
				String viewcartQtyPreElementItem = PropertyLoader.getInstance()
						.getProperty("ViewCartPage.viewcartQtyListBox.viewcartQtyPreElementItem");
				String viewcartQtyPostElementItem = PropertyLoader.getInstance()
						.getProperty("ViewCartPage.viewcartQtyListBox.selectIndustry.viewcartQtyPostElementItem");

				int intItemQty = Integer.valueOf(strInitialtemQtyInCart);

				int[] intArrayExcludedNumbers = new int[] { intItemQty };

				System.out.println("Existing  Quantity value => " + intItemQty);

				selectViewcartQty = CommonMethods.getRandomWithExclusion(intItemQty, 10, intArrayExcludedNumbers);

				System.out.println("Quantity value to change => " + selectViewcartQty);

				ViewCartPage.Select_ViewCartQuantityAtViewCart(viewcartQtyListBox, viewcartQtyPreElementItem,
						viewcartQtyPostElementItem, selectViewcartQty);

				ViewCartPage.click_AddWarrantyPlanLink();
				Thread.sleep(2000);
				boolean isWarrantyFieldPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.OrderSummery.WarrantyText")));
				subTCList.add("'Warranty Plan' APPLIED=> 'Warranty Text' Displayed At 'Order Summery' Status=> "
						+ isWarrantyFieldPresent);

				objSA.assertTrue(isWarrantyFieldPresent,
						"'Warranty Plan' APPLIED=> 'Warranty Text' Displayed At 'Order Summery'");

				if (isWarrantyFieldPresent) {

					double calSubTotal = calculateWarrantyPlanSubTotal(selectViewcartQty);

					System.out.println("'Warranty Plan' APPLIED=> Calculated Subtotal=> " + calSubTotal);
					String strSubtotalAfterWPlan = ViewCartPage.get_SubTotal().getText();
					double subTotalAfterWPlan = CommonMethods.getNumericDollerAmount(strSubtotalAfterWPlan);

					Reporter.log("'Warranty Plan' APPLIED=> Subtotal=> " + strSubtotalAfterWPlan);
					String strTotalAfterWPlan = ViewCartPage.get_Total().getText();
					Reporter.log("'Warranty Plan' APPLIED=> Total=> " + strTotalAfterWPlan);

					System.out.println(
							"'Qty Changed=> to " + selectViewcartQty + " Comparing  Subtotal Before Warranty=> "
									+ strSubtotalInSummery + "Subtotal After Warranty At Summery=> "
									+ subTotalAfterWPlan + " With Calculated Subtotal=>" + calSubTotal);

					Reporter.log("'Qty Changed=> to " + selectViewcartQty
							+ " Comparing Earlier Subtotal Before Warranty At 'Summery' => " + strSubtotalInSummery
							+ " 'Subtotal' After Warranty At 'Summery'=> " + strSubtotalAfterWPlan
							+ " With 'Calculated Subtotal'=> " + calSubTotal);

					boolean isCalSubtotalAndSubtotalOnSummerySame = String.valueOf(subTotalAfterWPlan)
							.equals(String.valueOf(calSubTotal));

					subTCList.add(
							"'Warranty Plan' APPLIED=> Subtotal At 'Order Summery' & 'Calculated' Subtotal Should Be Matched Status=> "
									+ isCalSubtotalAndSubtotalOnSummerySame);

					objSA.assertEquals(String.valueOf(subTotalAfterWPlan), String.valueOf(calSubTotal),
							"'Warranty Plan' APPLIED=> Subtotal At 'Order Summery'=> " + subTotalAfterWPlan
									+ " 'Calculated' Subtotal " + calSubTotal);
					ViewCartPage.click_RemoveWarrantyPlanLink();
					Thread.sleep(2000);
					strItemPriceInCart = ViewCartPage.get_ItemPrice().getText();

					Reporter.log("'Warranty Plan' REMOVED=> Item Price At Shooping Cart=> " + strItemPriceInCart);
					strItemPriceInSummery = ViewCartPage.get_ItemTotal().getText();
					Reporter.log("'Warranty Plan' REMOVED=> Item Price At Order Summery=> " + strItemPriceInSummery);
					boolean isItemPriceInCartAndSummerySame = strItemPriceInCart.equals(strItemPriceInSummery);
					subTCList.add(
							"'Warranty Plan' REMOVED=> 'Item Price' at 'Shooping Cart' & 'Order Summery' Should Be Matched Status=> "
									+ isItemPriceInCartAndSummerySame);

					objSA.assertEquals(strItemPriceInCart, strItemPriceInSummery,
							"Warranty Plan' REMOVED=> Compare Shopping Cart's Item Price=>" + strItemPriceInCart
									+ " With Order Summery's Item Price=>" + strItemPriceInSummery);

					isWarrantyFieldPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By
							.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.OrderSummery.WarrantyText")));
					subTCList.add(
							"'Warranty Plan' REMOVED=> Warranty Field Should Not Be Present At Order Summery Status=> "
									+ !isWarrantyFieldPresent);

					objSA.assertTrue(!isWarrantyFieldPresent,
							"'Warranty Plan' REMOVED=> Warranty Field Should Not Be Present At Order Summery");
					deleteAllItemsInShoppingCart();
					CommonMethods
							.waitTillElementIsVisible(getInstance().getDriver(),
									"xpath==" + PropertyLoader.getInstance()
											.getProperty("ViewCartPage.viewcartSummary.CalculateShippingExisitngAmt"),
									20);
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
							.getInstance().getProperty("ViewCartPage.viewcartSummary.CalculateShippingExisitngAmt")));
					double EstimateShippingAmt = CommonMethods
							.getNumericDollerAmount(ViewCartPage.get_CalculateShippingExisitngAmt().getText());
					boolean isEstShippingAmtZero = String.valueOf(EstimateShippingAmt).equals("0.0");
					if (isEstShippingAmtZero) {

						subTCList.add("'Item' REMOVED=> From Cart Estimated Shippping Amount Should Be Zero Status=> "
								+ isEstShippingAmtZero);

					} else {
						subTCList.add("'Item' REMOVED=> From Cart Estimated Shippping Amount Should Be Zero Status=> "
								+ isEstShippingAmtZero);

						objSA.assertEquals(String.valueOf(EstimateShippingAmt), "0.0");
						objSA.assertTrue(!isEstShippingAmtZero,
								"'Item' REMOVED=> From Cart Estimated Shippping Amount Should Be Zero");

					}
					CommonMethods.subTestCaseStatusPrint(subTCList);

					objSA.assertAll();
				}

			}
		} catch (Exception e) {
			Assert.fail();
			e.printStackTrace();
		}

	}

	public static  double calculateWarrantyPlanSubTotal(int Itemqty) throws ParseException {

		String strWarrantyAmtPerUnit = ViewCartPage.get_WarrantyAmtPerUnitElement().getText();
		double WarrantyAmtPerUnit = CommonMethods.getNumericDollerAmount(strWarrantyAmtPerUnit);
		double calWarrantyAmt = WarrantyAmtPerUnit * Itemqty;

		String strItemPrice = ViewCartPage.get_ItemTotal().getText();

		double itemPrice = CommonMethods.getNumericDollerAmount(strItemPrice);

		double subTotal = CommonMethods.getRoundOffNumber(itemPrice + calWarrantyAmt);

		return subTotal;

	}

	public static  void AddToListAndVerifyAtManagementPage(int iTestCaseRow) throws Throwable {
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);
		String productItemKey = "";
		String lstName = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);

		}

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		String ItemKeyList = CommonMethods.getInputDataString();
		boolean isLstNameVerified = false;
		if (isTestCaseContainCheckOut) {

			Reporter.log("Adding item into cart and Clicking on CheckOut Button");
			Map<String, List<String>> itemKeyList = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
			List<String> itemKeyL = itemKeyList.get(PropertyLoader.getInstance().getProperty("MiniCart.itemsMapKey"));

			productItemKey = itemKeyL.get(0);

			ViewCartPage.click_AddToListBtn();

			Reporter.log("Login to Site...");

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			// ***Uat Usa add to list functionality changes
			// if (!ConstantMain.Is_CA_Locale) {
			String addedToListSucessMsg = ViewCartPage.get_ItemAddedToListMsg().getText();
			lstName = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
					PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
					+ 2);
			ViewCartPage.click_SiginSucessfullGridCloseIcon();
			// } else {
			// lstName = selectListType(productItemKey, "NEWLIST");
			// }

		} else {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			deleteAllItemsInShoppingCart();

			Map<String, List<String>> itemKeyList = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
			List<String> itemKeyL = itemKeyList.get("itemKeyList");

			productItemKey = itemKeyL.get(0);
			Thread.sleep(500);
			lstName = selectListType(productItemKey, "NEWLIST");
		}

		getInstance().getDriver().navigate().refresh();

		AccountManagementAction.NavigateToAccountAdminPages("SHOPPING_LISTS");

		Reporter.log("Searching List Name=> '" + lstName + "' to 'Shopping List Management Page'");
		Thread.sleep(2000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 5);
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

			if (strshoppingListName.trim().equalsIgnoreCase((lstName).trim())) {
				isLstNameVerified = true;

				break;
			}

		}
		Assert.assertTrue(isLstNameVerified, "List Name=> '" + lstName + "' to 'Shopping List Management Page'");
	}

	public static  void AddToListAndVerifyAtManagementPage_N24(int iTestCaseRow) throws Throwable {
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);

		String strPassword = ExcelUtils.getCellData(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);

		}

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		String ItemKeyList = CommonMethods.getInputDataString();
		boolean isLstNameVerified = false;
		String productItemKey = "";
		String lstName = "";
		if (isTestCaseContainCheckOut) {

			Reporter.log("Adding item into cart and Clicking on CheckOut Button");
			Map<String, List<String>> itemKeyList = SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
			List<String> itemKeyL = itemKeyList.get(PropertyLoader.getInstance().getProperty("MiniCart.itemsMapKey"));

			productItemKey = itemKeyL.get(0);

			ViewCartPage.click_AddToListBtn();

			Reporter.log("Login to Site...");

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			// ***Uat Usa add to list functionality changes
			// if (!ConstantMain.Is_CA_Locale) {
			String addedToListSucessMsg = ViewCartPage.get_ItemAddedToListMsg().getText();
			lstName = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
					PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
					+ 2);
			ViewCartPage.click_SiginSucessfullGridCloseIcon();
			// } else {
			// lstName = selectListType(productItemKey, "NEWLIST");
			// }

		} else {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			deleteAllItemsInShoppingCart();

			Map<String, List<String>> itemKeyList = SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
			List<String> itemKeyL = itemKeyList.get("itemKeyList");

			productItemKey = itemKeyL.get(0);
			Thread.sleep(500);
			lstName = selectListType(productItemKey, "NEWLIST");
		}

		getInstance().getDriver().navigate().refresh();

		AccountManagementAction.NavigateToAccountAdminPages("SHOPPING_LISTS");

		Reporter.log("Searching List Name=> '" + lstName + "' to 'Shopping List Management Page'");
		Thread.sleep(2000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.ShoppingList.ShoppingListTileXpath"), 5);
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

			if (strshoppingListName.trim().equalsIgnoreCase((lstName).trim())) {
				isLstNameVerified = true;

				break;
			}

		}
		Assert.assertTrue(isLstNameVerified, "List Name=> '" + lstName + "' to 'Shopping List Management Page'");
	}

	public static  void AddToListGetQuote(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);
		String productItemKey = "";
		String lstName = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);

		}

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		String ItemKeyList = CommonMethods.getInputDataString();
		// boolean isLstNameVerified = false;
		if (isTestCaseContainCheckOut) {

			Reporter.log("Adding item into cart and Clicking on CheckOut Button");
			Map<String, List<String>> itemKeyList = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
			List<String> itemKeyL = itemKeyList.get(PropertyLoader.getInstance().getProperty("MiniCart.itemsMapKey"));

			productItemKey = itemKeyL.get(0);

			ViewCartPage.click_AddToListBtn();

			Reporter.log("Login to Site...");

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			// ***Uat Usa add to list functionality changes
			// if (!ConstantMain.Is_CA_Locale) {
			String addedToListSucessMsg = ViewCartPage.get_ItemAddedToListMsg().getText();
			lstName = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
					PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
					+ 2);
			ViewCartPage.click_SiginSucessfullGridCloseIcon();
			// } else {
			// lstName = selectListType(productItemKey, "NEWLIST");
			// }

		} else {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			deleteAllItemsInShoppingCart();

			Map<String, List<String>> itemKeyList = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
			List<String> itemKeyL = itemKeyList.get("itemKeyList");

			productItemKey = itemKeyL.get(0);
			Thread.sleep(500);
			lstName = selectListType(productItemKey, "NEWLIST");
		}

		Reporter.log("Item added list name--> " + lstName);

		ViewCartPage.click_ViewShoppingCartGetQuoteButton();

		boolean isQuoteDetailsPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath"), 30);

		Assert.assertTrue(isQuoteDetailsPagePresent, "Click Get quote--> User navigate to 'Quote details page'");

	}

	public  static String selectListType(String itemKey, String listType) throws Throwable {
		String newLst = "";
		String shoopingCartItemGridXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.ShoppingCartGridArray");
		try {

			if (listType.contains("NEWLIST")) {

				List<WebElement> shoopingCartItemGridList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(shoopingCartItemGridXpath));
				for (int i = shoopingCartItemGridList.size(); i >= 1; i--) {
					String strShoppingCartGridXpath = PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]";
					String itemKey_ShoppingCart = ViewCartPage.get_ItemkeyElement(strShoppingCartGridXpath).getText();

					if (itemKey.equalsIgnoreCase(itemKey_ShoppingCart)) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strShoppingCartGridXpath
										+ PropertyLoader.getInstance().getProperty("ShoppingCart.AddToListLink")));
						if (!(CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("ShoppingCart.AddToList.ExistingListArray"),
								1))) {

							CommonMethods.clickElement(getInstance().getDriver(),
									By.xpath(strShoppingCartGridXpath
											+ PropertyLoader.getInstance().getProperty("ShoppingCart.AddToListLink")),
									"addToList");
						}
						break;

					}
				}

				Reporter.log("Creating New List  <<========================== ");

				ViewCartPage.click_AddToListCreateList();

				newLst = "nLst_" + CommonMethods.getRandomString_CurrentSS(4);

				System.out.println("newLst=> " + newLst);

				ViewCartPage.enter_ListName(newLst);
				ViewCartPage.click_ListSaveBtn();

				Reporter.log("Item added in to New List '" + newLst + "'");

			} else {

				Reporter.log("Selecting Existing List <<========================== ");

				String itemGrid = PropertyLoader.getInstance().getProperty("ShoppingCart.AddToList.ExistingListArray");

				ProductDetailsAction.Select_ItemFromList(itemGrid, "Top");
			}

		} catch (Exception e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();

		}

		return newLst;
	}

	public static  void verifyViewCartMegaMenuPrimeCatL1CatDisplay()
			throws ParseException, Throwable, InterruptedException {
		SoftAssert objSA = new SoftAssert();
		boolean isViewCartImageExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 2);

		System.out.println("isViewCartImageExist=> " + isViewCartImageExist + " xpath => "
				+ PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"));

		if (isViewCartImageExist) {
			Reporter.log("Verifying & deleting existing 'View Cart' items...");
			ViewCartPage.click_ViewCartImage();
			ViewCartPage.click_ShopNow();
			Thread.sleep(1000);
			getInstance().getDriver().navigate().back();

			AllCategoriesPage.click_AllCategoriesLink();

			String primeCategoryListXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_PrimaryArrayList");

			List<WebElement> primeCategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(primeCategoryListXpath));

			for (int i = 1; i <= primeCategoryList.size(); i++) {

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(primeCategoryListXpath + "[" + i + "]"));

				String primeCategoryname = CommonMethods
						.getElement(getInstance().getDriver(), By.xpath(primeCategoryListXpath + "[" + i + "]"), "").getText();

				Reporter.log(" ");

				System.out.println("Prime category name-------------> " + primeCategoryname);
				Reporter.log("Prime category name-------------> " + primeCategoryname);

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(primeCategoryListXpath + "[" + i + "]"));

				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(primeCategoryListXpath + "[" + i + "]"),
						primeCategoryname + " Link");

				// String l1CategoryListPreXpath =
				// PropertyLoader.getInstance()
				// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryPre");
				//
				// String l1CategoryListMidXpath =
				// PropertyLoader.getInstance()
				// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryMid");
				// String l1CategoryListPostXpath =
				// PropertyLoader.getInstance()
				// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryPost");

				// String l1CategoryForwordArrowXpath =
				// PropertyLoader.getInstance()
				// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryArray.ForwordArrowXpath");
				//
				// String l2CategoryViewAllLinkXpath =
				// PropertyLoader.getInstance()
				// .getProperty("Homepage_Caregories_All_CATEGORIES_L2CategoryArray.ViewAllLink");

				// String l1CategoryListXpath = l1CategoryListPreXpath +
				// primeCatCount + l1CategoryListMidXpath + primeCatCount
				// + l1CategoryListPostXpath;

				boolean isL1CategoryDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryGrid"),
						1);

				if (!isL1CategoryDisplayed) {
					objSA.assertTrue(isL1CategoryDisplayed,
							"View cart Page--> Prime category--> '" + primeCategoryname + "' L1 categories displayed");
				}
			}

			objSA.assertAll();
		}
	}

	public static  void verifyVariousDiscountsAtOrderSummery(int iTestCaseRow) throws Throwable {
		String itemKey = "";
		double orderSummeryDiscountValue = 0;
		String strOrderSmmeryDiscountValue = "";
		boolean isDiscountPriceApplied = false;
		boolean isFreeshippingAutoReorderProductPresent = false;
		Map<String, Double> discountPrice = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Password);
		String strDiscountType = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality.Col_DiscountType_QA);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Zipcode_QA);
		// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CardNumber);
		// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CVC);
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Zipcode_QA);
			strDiscountType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality.Col_DiscountType_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Zipcode_QA_CA);
			strDiscountType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality.Col_DiscountType_QA_CA);
		}

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String[] discountTypeArray = {};

		discountTypeArray = strDiscountType.split(",");

		if (isTestCaseContainCheckOut) {

			for (int i = 0; i < discountTypeArray.length; i++) {
				System.out.println("Discount type--> " + discountTypeArray[i]);
				itemKey = LoginAtCheckOutAction.itemKeyByDiscountLabelType(discountTypeArray[i]);
				if (itemKey.isEmpty()) {
					itemKey = LoginAtCheckOutAction.itemKeyByProductType(discountTypeArray[i]);
				}
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
				Thread.sleep(5000);
				ProductDetailsAction.getDifferantDiscountPricesFromPDP(discountPrice, discountTypeArray[i], itemKey);

				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				Thread.sleep(2000);
				SearchResultPage.click_AddedCartContinueShoppingButton();
			}

			SearchResultPage.click_ViewCartCheckOutButton();
			Reporter.log("Login to Site...");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		} else {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			deleteAllItemsInShoppingCart();

			for (int i = 0; i < discountTypeArray.length; i++) {

				System.out.println("Discount type--> " + discountTypeArray[i]);
				Reporter.log("Discount type--> " + discountTypeArray[i]);

				itemKey = LoginAtCheckOutAction.itemKeyByDiscountLabelType(discountTypeArray[i]);
				if (itemKey.isEmpty()) {
					itemKey = LoginAtCheckOutAction.itemKeyByProductType(discountTypeArray[i]);
				}
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
				Thread.sleep(5000);
				ProductDetailsAction.getDifferantDiscountPricesFromPDP(discountPrice, discountTypeArray[i], itemKey);

				if (!(discountTypeArray[i].equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("productdetialsPage.AutoreorderText")))) {

					ProductDetailsPage.click_ProductDetailsAddToCartButton();
				} else {
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ProductDetailsPage.AutoReorderModel.DiscountText"), 30);
					String strAutororderGridDiscountMsg = CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("ProductDetailsPage.AutoReorderModel.DiscountText")),
									"")
							.getText();

					isFreeshippingAutoReorderProductPresent = strAutororderGridDiscountMsg
							.contains(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.DiscountText.FreeShippingText"));
				}
				Thread.sleep(2000);
				SearchResultPage.click_AddedCartContinueShoppingButton();
			}

			System.out.println("Discounted price--> " + discountPrice);

			ViewCartPage.click_ViewCartImage();

			Reporter.log("Shopping cart-> Order summery-> Validate discount prices applied properly or not. ");
			List<WebElement> orderSumeryDiscountList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.OrderSummery.DiscountsList")));

			List<String> disCountTypeList = new ArrayList<>(discountPrice.keySet());
			for (int i = 0; i < disCountTypeList.size(); i++) {
				if (!(disCountTypeList.get(i).equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("productdetialsPage.AutoreorderText"))
						&& isFreeshippingAutoReorderProductPresent)) {
					for (int j = 1; j <= orderSumeryDiscountList.size(); j++) {

						String strOrderSmmeryDiscountText = ViewCartPage.get_CartSummeryDiscounts(j).getText();

						if (!(j % 2 == 0)) {
							System.out.println("discount type--> " + disCountTypeList.get(i));

							if ((CommonMethods.getStringTrimmingSpaces(strOrderSmmeryDiscountText))
									.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(disCountTypeList.get(i)))) {

								strOrderSmmeryDiscountValue = ViewCartPage.get_CartSummeryDiscounts(j + 1).getText();

								orderSummeryDiscountValue = Double
										.parseDouble(strOrderSmmeryDiscountValue.replaceAll("[^0-9^.]", "").trim());

								System.out.println(
										"Calculated discounted price--> " + discountPrice.get(disCountTypeList.get(i)));
								System.out.println("Actual discounted price at web--> " + orderSummeryDiscountValue);

								objSA.assertTrue(
										orderSummeryDiscountValue == discountPrice.get(disCountTypeList.get(i)),
										"View cart-->'Order Summery'--> Discount type--> " + disCountTypeList.get(i)
												+ " CalCulated discount--> "
												+ discountPrice.get(disCountTypeList.get(i))
												+ " Actual discount at web--> " + orderSummeryDiscountValue + " Match");
								isDiscountPriceApplied = true;
								break;

							} else if (CommonMethods.getStringTrimmingSpaces(strOrderSmmeryDiscountText).toLowerCase()
									.contains(disCountTypeList.get(i).toLowerCase().trim())) {

								strOrderSmmeryDiscountValue = ViewCartPage.get_CartSummeryDiscounts(j + 1).getText();

								orderSummeryDiscountValue = Double
										.parseDouble(strOrderSmmeryDiscountValue.replaceAll("[^0-9^.]", "").trim());

								System.out.println(
										"Calculated discounted price--> " + discountPrice.get(disCountTypeList.get(i)));
								System.out.println("Actual discounted price at web--> " + orderSummeryDiscountValue);

								objSA.assertTrue(
										orderSummeryDiscountValue == discountPrice.get(disCountTypeList.get(i)),
										"View cart-->'Order Summery'--> Discount type--> " + disCountTypeList.get(i)
												+ " CalCulated discount--> "
												+ discountPrice.get(disCountTypeList.get(i))
												+ " Actual discount at web--> " + orderSummeryDiscountValue + " Match");
								isDiscountPriceApplied = true;
								break;
							}

						}
					}

				} else {
					Reporter.log(
							"'Free shipping auto reorder' item added to cart auto reorder savings not applied/displayed at 'cart summery'");
					isDiscountPriceApplied = true;
				}

				objSA.assertTrue(isDiscountPriceApplied, "Shooping cart-> Order summery-> " + "Discount type--> "
						+ disCountTypeList.get(i) + " Appplied");
				isDiscountPriceApplied = false;

			}

		}

		objSA.assertAll();
	}

	public static  void verifyVariousDiscountsAtOrderSummery_N24(int iTestCaseRow) throws Throwable {
		String itemKey = "";
		double orderSummeryDiscountValue = 0;
		String strOrderSmmeryDiscountValue = "";
		boolean isDiscountPriceApplied = false;
		boolean isFreeshippingAutoReorderProductPresent = false;
		Map<String, Double> discountPrice = new HashMap<>();
		SoftAssert objSA = new SoftAssert();

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
		String strDiscountType = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_DiscountType_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);
			strDiscountType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_DiscountType_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);
			strDiscountType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_DiscountType_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_USA);
			strDiscountType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_DiscountType_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);
			strDiscountType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_DiscountType_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);
			strDiscountType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_DiscountType_PROD_CANADA);
		}

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String[] discountTypeArray = {};

		discountTypeArray = strDiscountType.split(",");

		if (isTestCaseContainCheckOut) {

			for (int i = 0; i < discountTypeArray.length; i++) {
				System.out.println("Discount type--> " + discountTypeArray[i]);
				itemKey = LoginAtCheckOutAction.itemKeyByDiscountLabelType(discountTypeArray[i]);
				if (itemKey.isEmpty()) {
					itemKey = LoginAtCheckOutAction.itemKeyByProductType(discountTypeArray[i]);
				}
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
				Thread.sleep(5000);
				ProductDetailsAction.getDifferantDiscountPricesFromPDP(discountPrice, discountTypeArray[i], itemKey);

				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				Thread.sleep(2000);
				SearchResultPage.click_AddedCartContinueShoppingButton();
			}

			SearchResultPage.click_ViewCartCheckOutButton();
			Reporter.log("Login to Site...");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		} else {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			deleteAllItemsInShoppingCart();

			for (int i = 0; i < discountTypeArray.length; i++) {

				System.out.println("Discount type--> " + discountTypeArray[i]);
				Reporter.log("Discount type--> " + discountTypeArray[i]);

				itemKey = LoginAtCheckOutAction.itemKeyByDiscountLabelType(discountTypeArray[i]);
				if (itemKey.isEmpty()) {
					itemKey = LoginAtCheckOutAction.itemKeyByProductType(discountTypeArray[i]);
				}
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
				Thread.sleep(5000);
				ProductDetailsAction.getDifferantDiscountPricesFromPDP(discountPrice, discountTypeArray[i], itemKey);

				if (!(discountTypeArray[i].equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("productdetialsPage.AutoreorderText")))) {

					ProductDetailsPage.click_ProductDetailsAddToCartButton();
				} else {
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ProductDetailsPage.AutoReorderModel.DiscountText"), 30);
					String strAutororderGridDiscountMsg = CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("ProductDetailsPage.AutoReorderModel.DiscountText")),
									"")
							.getText();

					isFreeshippingAutoReorderProductPresent = strAutororderGridDiscountMsg
							.contains(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.DiscountText.FreeShippingText"));
				}
				Thread.sleep(2000);
				SearchResultPage.click_AddedCartContinueShoppingButton();
			}

			System.out.println("Discounted price--> " + discountPrice);

			ViewCartPage.click_ViewCartImage();

			Reporter.log("Shopping cart-> Order summery-> Validate discount prices applied properly or not. ");
			List<WebElement> orderSumeryDiscountList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.OrderSummery.DiscountsList")));

			List<String> disCountTypeList = new ArrayList<>(discountPrice.keySet());
			for (int i = 0; i < disCountTypeList.size(); i++) {
				if (!(disCountTypeList.get(i).equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("productdetialsPage.AutoreorderText"))
						&& isFreeshippingAutoReorderProductPresent)) {
					for (int j = 1; j <= orderSumeryDiscountList.size(); j++) {

						String strOrderSmmeryDiscountText = ViewCartPage.get_CartSummeryDiscounts(j).getText();

						if (!(j % 2 == 0)) {
							System.out.println("discount type--> " + disCountTypeList.get(i));

							if ((CommonMethods.getStringTrimmingSpaces(strOrderSmmeryDiscountText))
									.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(disCountTypeList.get(i)))) {

								strOrderSmmeryDiscountValue = ViewCartPage.get_CartSummeryDiscounts(j + 1).getText();

								orderSummeryDiscountValue = Double
										.parseDouble(strOrderSmmeryDiscountValue.replaceAll("[^0-9^.]", "").trim());

								System.out.println(
										"Calculated discounted price--> " + discountPrice.get(disCountTypeList.get(i)));
								System.out.println("Actual discounted price at web--> " + orderSummeryDiscountValue);

								objSA.assertTrue(
										orderSummeryDiscountValue == discountPrice.get(disCountTypeList.get(i)),
										"View cart-->'Order Summery'--> Discount type--> " + disCountTypeList.get(i)
												+ " CalCulated discount--> "
												+ discountPrice.get(disCountTypeList.get(i))
												+ " Actual discount at web--> " + orderSummeryDiscountValue + " Match");
								isDiscountPriceApplied = true;
								break;

							} else if (CommonMethods.getStringTrimmingSpaces(strOrderSmmeryDiscountText).toLowerCase()
									.contains(disCountTypeList.get(i).toLowerCase().trim())) {

								strOrderSmmeryDiscountValue = ViewCartPage.get_CartSummeryDiscounts(j + 1).getText();

								orderSummeryDiscountValue = Double
										.parseDouble(strOrderSmmeryDiscountValue.replaceAll("[^0-9^.]", "").trim());

								System.out.println(
										"Calculated discounted price--> " + discountPrice.get(disCountTypeList.get(i)));
								System.out.println("Actual discounted price at web--> " + orderSummeryDiscountValue);

								objSA.assertTrue(
										orderSummeryDiscountValue == discountPrice.get(disCountTypeList.get(i)),
										"View cart-->'Order Summery'--> Discount type--> " + disCountTypeList.get(i)
												+ " CalCulated discount--> "
												+ discountPrice.get(disCountTypeList.get(i))
												+ " Actual discount at web--> " + orderSummeryDiscountValue + " Match");
								isDiscountPriceApplied = true;
								break;
							}

						}
					}

				} else {
					Reporter.log(
							"'Free shipping auto reorder' item added to cart auto reorder savings not applied/displayed at 'cart summery'");
					isDiscountPriceApplied = true;
				}

				objSA.assertTrue(isDiscountPriceApplied, "Shooping cart-> Order summery-> " + "Discount type--> "
						+ disCountTypeList.get(i) + " Appplied");
				isDiscountPriceApplied = false;

			}

		}

		objSA.assertAll();
	}

	public static  void interactPrintTab(int iTestCaseRow) throws Throwable {

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Zipcode_QA);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Zipcode_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_Zipcode_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_PaymentType);
			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_AddressType);

			String ItemKeyList = CommonMethods.getInputDataString();

			boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase()
					.contains("UserLoggedIn".toLowerCase());

			if (isTestCaseNameContainsUserLoggedIn) {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				deleteAllItemsInShoppingCart();

			}
			SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

			ViewCartPage.click_ViewCartImage();

			// *** This is tentative code if needed can be removed in near
			// future _Sandesh 22feb2024

			ViewCartPage.click_ViewCartMenuBarPrintTab();

			Reporter.log("Shopping cart--> Verify print option works or not");
			Thread.sleep(7000);
			CommonMethods.handlingJavascriptPrintWindow();
			System.out.println("Shopping cart--> Verify print option works or not");
			CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "Viewcartprintoption");

		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());

			Assert.fail();
		}
	}

	public static  void interactPrintTab_N24(int iTestCaseRow) throws Throwable {

		try {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
			}
			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_PaymentType);
			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_AddressType);

			// String ItemKeyList = CommonMethods.getInputDataString();

			boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase()
					.contains("UserLoggedIn".toLowerCase());

			if (isTestCaseNameContainsUserLoggedIn) {

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				deleteAllItemsInShoppingCart();

			}
			SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

			ViewCartPage.click_ViewCartImage();

			// *** This is tentative code if needed can be removed in near
			// future _Sandesh 22feb2024

			ViewCartPage.click_ViewCartMenuBarPrintTab();

			Reporter.log("Shopping cart--> Verify print option works or not");
			Thread.sleep(7000);
			CommonMethods.handlingJavascriptPrintWindow();
			System.out.println("Shopping cart--> Verify print option works or not");
			CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "Viewcartprintoption");

		} catch (Throwable e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());

			Assert.fail();
		}
	}

	public static  void ViewCartProductRelToItemAndRecentlyViewedSection(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		@SuppressWarnings("unused")
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName);
		@SuppressWarnings("unused")
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password);

		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA);
		int loopCount = 1;
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA_CA);
		}
		// *** logged in user required if not then for fresh session recently
		// viewed section is absent on shopping cart and tc failure chances are
		// more.

		LoginGecWebAction.completeSignIn(userName, password);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

		ViewCartPage.click_ViewCartImage();

		Thread.sleep(1000);

		boolean isProductRelatedToItemSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ProductRelatedToItemInCartSection"),
				20);

		while (!isProductRelatedToItemSectionPresent && loopCount <= 10) {
			deleteAllItemsInShoppingCart();

			SearchResultAction.multipleItemsAddToCart(itemKey, 1, 1);
			isProductRelatedToItemSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ProductRelatedToItemInCartSection"),
					10);
			loopCount++;

		}
		Reporter.log("  ");
		Reporter.log("<-----Verify 'Product related to items in cart' section present or not----->");

		subTCList.add(
				"'Products related to items in cart' section present Status=> " + isProductRelatedToItemSectionPresent);

		objSA.assertTrue(isProductRelatedToItemSectionPresent, "'Products related to items in cart' section present");

		List<WebElement> productKeyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ProductRelatedToItemInCartSection.ItemKey")));

		Reporter.log("List of items present in 'Products related to items in cart' section");

		for (int i = 0; i < productKeyList.size(); i++) {
			if (productKeyList.get(i).isDisplayed()) {
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), productKeyList.get(i));
				Reporter.log("Product key--> " + productKeyList.get(i).getText());
			}
		}
		Reporter.log("  ");
		Reporter.log("<-----Verify 'Save for later' section present or not----->");
		String strSavForLaterTile = PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray");
		boolean isSaveForLaterSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + strSavForLaterTile, 20);
		subTCList.add("'Save for later' section present Status=> " + isSaveForLaterSectionPresent);
		objSA.assertTrue(isSaveForLaterSectionPresent, "'Save for later' section present");

		List<WebElement> saveForLaterTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strSavForLaterTile));

		Reporter.log("List of items present in 'Save for later' section");

		for (int i = 1; i <= saveForLaterTileList.size(); i++) {
			Reporter.log("Product key--> " + ViewCartPage.get_SaveForLaterItemKey(i).getText());
		}
		Reporter.log("  ");
		Reporter.log("<-----Verify 'Recently viewed' section present or not----->");

		boolean isRecentlyViewedSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.RecentlyViewedSection"), 20);

		subTCList.add("'Recently viewed products' section present Status=> " + isRecentlyViewedSectionPresent);

		objSA.assertTrue(isRecentlyViewedSectionPresent, "'Recently viewed products' section present");

		List<WebElement> recViewedproductKeyList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.RecentlyViewedSection.ItemKey")));

		Reporter.log("List of items present in 'Recetly viewed products' section");

		for (int i = 0; i < recViewedproductKeyList.size(); i++) {
			if (recViewedproductKeyList.get(i).isDisplayed()) {
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), recViewedproductKeyList.get(i));
				Reporter.log("Product key--> " + recViewedproductKeyList.get(i).getText());
			}

		}

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static  void ViewCartProductRelToItemAndRecentlyViewedSection_N24(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);

		int loopCount = 1;

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
		}

		// *** logged in user required if not then for fresh session recently
		// viewed section is absent on shopping cart and tc failure chances are
		// more.

		LoginGecWebAction.completeSignIn(strUserName, strPassword);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

		ViewCartPage.click_ViewCartImage();

		Thread.sleep(1000);

		boolean isProductRelatedToItemSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ProductRelatedToItemInCartSection"),
				20);

		while (!isProductRelatedToItemSectionPresent && loopCount <= 10) {
			deleteAllItemsInShoppingCart();

			SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
			isProductRelatedToItemSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ProductRelatedToItemInCartSection"),
					10);
			loopCount++;

		}
		Reporter.log("  ");
		Reporter.log("<-----Verify 'Product related to items in cart' section present or not----->");

		subTCList.add(
				"'Products related to items in cart' section present Status=> " + isProductRelatedToItemSectionPresent);

		objSA.assertTrue(isProductRelatedToItemSectionPresent, "'Products related to items in cart' section present");

		List<WebElement> productKeyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ViewCartPage.ProductRelatedToItemInCartSection.ItemKey")));

		Reporter.log("List of items present in 'Products related to items in cart' section");

		for (int i = 0; i < productKeyList.size(); i++) {
			if (productKeyList.get(i).isDisplayed()) {
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), productKeyList.get(i));
				Reporter.log("Product key--> " + productKeyList.get(i).getText());
			}
		}
		Reporter.log("  ");
		Reporter.log("<-----Verify 'Save for later' section present or not----->");
		String strSavForLaterTile = PropertyLoader.getInstance().getProperty("ViewCartPage.SavedForLaterGridArray");
		boolean isSaveForLaterSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + strSavForLaterTile, 20);
		subTCList.add("'Save for later' section present Status=> " + isSaveForLaterSectionPresent);
		objSA.assertTrue(isSaveForLaterSectionPresent, "'Save for later' section present");

		List<WebElement> saveForLaterTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strSavForLaterTile));

		Reporter.log("List of items present in 'Save for later' section");

		for (int i = 1; i <= saveForLaterTileList.size(); i++) {
			Reporter.log("Product key--> " + ViewCartPage.get_SaveForLaterItemKey(i).getText());
		}
		Reporter.log("  ");
		Reporter.log("<-----Verify 'Recently viewed' section present or not----->");

		boolean isRecentlyViewedSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.RecentlyViewedSection"), 20);

		subTCList.add("'Recently viewed products' section present Status=> " + isRecentlyViewedSectionPresent);

		objSA.assertTrue(isRecentlyViewedSectionPresent, "'Recently viewed products' section present");

		List<WebElement> recViewedproductKeyList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.RecentlyViewedSection.ItemKey")));

		Reporter.log("List of items present in 'Recetly viewed products' section");

		for (int i = 0; i < recViewedproductKeyList.size(); i++) {
			if (recViewedproductKeyList.get(i).isDisplayed()) {
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), recViewedproductKeyList.get(i));
				Reporter.log("Product key--> " + recViewedproductKeyList.get(i).getText());
			}

		}

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static  void CartIDSection(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName);

		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password);

		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA);
		int loopCount = 1;
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality.Col_ItemKeys_QA_CA);
		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());

		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, userName, password);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

		ViewCartPage.click_ViewCartImage();

		Thread.sleep(1000);
		if (isTestCaseNameContainsUserLoggedIn) {
			Reporter.log("<----Verify Cart already contains items and cart id present.If not then add items---->");
		}
		boolean isCartIDSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.CartIDsection"), 15);

		while (!isCartIDSectionPresent && loopCount <= 10) {

			SearchResultAction.multipleItemsAddToCart(itemKey, 1, 1);
			isCartIDSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.CartIDsection"), 5);
			loopCount++;

		}
		Thread.sleep(2000);
		String strCartSummeryItemTotal = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.ItemTotal")), "")
				.getText();
		strCartSummeryItemTotal = String.valueOf(CommonMethods.getNumericDollerAmount(strCartSummeryItemTotal));
		Reporter.log("<--- Cart--> Item total-->  " + strCartSummeryItemTotal.toUpperCase() + " --->");
		Reporter.log("<-----Verify 'Cart id' section present or not----->");

		subTCList.add("View cart page--> 'Cart id' section present Status=> " + isCartIDSectionPresent);

		objSA.assertTrue(isCartIDSectionPresent, "View cart page--> 'Cart id' section present");
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.CartIDsection")));
		Reporter.log("'Cart ID' message displayed at web--> " + CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.CartIDsection")), "")
				.getText());

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static  void CartIDSection_N24(int iTestCaseRow) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_TestCaseName);
		int loopCount = 0;

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());

		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, strUserName, strPassword);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

		ViewCartPage.click_ViewCartImage();

		Thread.sleep(1000);
		if (isTestCaseNameContainsUserLoggedIn) {
			Reporter.log("<----Verify Cart already contains items and cart id present.If not then add items---->");
		}
		boolean isCartIDSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.CartIDsection"), 15);

		while (!isCartIDSectionPresent && loopCount <= 10) {

			SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
			isCartIDSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.CartIDsection"), 5);
			loopCount++;

		}
		Thread.sleep(2000);
		String strCartSummeryItemTotal = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartSummary.ItemTotal")), "")
				.getText();
		strCartSummeryItemTotal = String.valueOf(CommonMethods.getNumericDollerAmount(strCartSummeryItemTotal));
		Reporter.log("<--- Cart--> Item total-->  " + strCartSummeryItemTotal.toUpperCase() + " --->");
		Reporter.log("<-----Verify 'Cart id' section present or not----->");

		subTCList.add("View cart page--> 'Cart id' section present Status=> " + isCartIDSectionPresent);

		objSA.assertTrue(isCartIDSectionPresent, "View cart page--> 'Cart id' section present");
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.CartIDsection")));
		Reporter.log("'Cart ID' message displayed at web--> " + CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.CartIDsection")), "")
				.getText());

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static  void VerifyFlatShippingCalculation() throws Throwable {
		System.out.println("Verify Flat Shipping Calculation...");

		try {
			Thread.sleep(1000);

			String strInitialtemQty = ViewCartPage.get_ItemQty().getText();

			int intInitialtemQty = Integer.valueOf(strInitialtemQty);

			String strItemPrice = ViewCartPage.get_ItemPrice().getText();

			System.out.println("strItemPrice => " + strItemPrice + " strItemQty => " + strInitialtemQty);

			double dblItemPrice;
			double dbSinglelItemPrice = 0;

			dblItemPrice = CommonMethods.getNumericDollerAmount(strItemPrice);

			System.out.println("strItemQty => " + strInitialtemQty);
			System.out.println("strItemPrice=> " + strItemPrice);

			if (intInitialtemQty > 1) {
				dbSinglelItemPrice = dblItemPrice / intInitialtemQty;
			} else {
				dbSinglelItemPrice = dblItemPrice;
			}

			// 1 100 9.99
			// 100 250 14.99
			// 250 500 19.99
			// 500 750 49.99

			while (dblItemPrice < 751) {

				if (dblItemPrice > 1 & dblItemPrice < 101) {
					// 9.99

				} else if (1 < dblItemPrice & dblItemPrice < 101) {

					// 14.99
				} else if (100 < dblItemPrice & dblItemPrice < 251) {
					// 19.99

				} else if (250 < dblItemPrice & dblItemPrice < 501) {

					// 49.99
				} else if (500 < dblItemPrice & dblItemPrice < 751) {

				}

			}

			int selectViewcartQty = 2;

			String viewcartQtyListBox = PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartQtyListBox");
			String viewcartQtyPreElementItem = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.viewcartQtyListBox.viewcartQtyPreElementItem");
			String viewcartQtyPostElementItem = PropertyLoader.getInstance()
					.getProperty("ViewCartPage.viewcartQtyListBox.selectIndustry.viewcartQtyPostElementItem");

			int intItemQty = Integer.valueOf(strInitialtemQty);

			int[] intArrayExcludedNumbers = new int[] { intItemQty };

			System.out.println("Existing Selection Quantity value => " + intItemQty);
			getInstance().getDriver().findElement(By.xpath(viewcartQtyListBox)).click();

			List<WebElement> viewcartQtyList =getInstance().getDriver().findElements(By.xpath(viewcartQtyPreElementItem));

			// Start New code from here

			selectViewcartQty = CommonMethods.getRandomWithExclusion(intItemQty,
					intItemQty + (viewcartQtyList.size() - 2), intArrayExcludedNumbers);

			for (WebElement webElement : viewcartQtyList) {

				webElement.findElement(By.xpath(viewcartQtyPreElementItem + "[" + 1 + "]" + viewcartQtyPostElementItem))
						.click();

				break;
			}

			System.out.println("Quantity value to change => " + selectViewcartQty);

			ViewCartPage.Select_ViewCartQuantityAtViewCart(viewcartQtyListBox, viewcartQtyPreElementItem,
					viewcartQtyPostElementItem, selectViewcartQty);

			Thread.sleep(1000);

			String strItemPricePostUpdate =getInstance().getDriver()
					.findElement(By.xpath("//*[@class='product-details'] //*[@class='priceArea']/div")).getText();

			String strItemQtyPostUpdate =getInstance().getDriver()
					.findElement(By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.viewcartQtyListBox")))
					.getText();

			System.out.println("strItemQtyPostUpdate=> " + strItemQtyPostUpdate);
			System.out.println("strItemPricePostUpdate=> " + strItemPricePostUpdate);

			double tempDblItemPricePostUpdate = CommonMethods.getNumericDollerAmount(strItemPricePostUpdate);

			BigDecimal dblItemPricePostUpdate = new BigDecimal(tempDblItemPricePostUpdate).setScale(2,
					RoundingMode.HALF_UP);

			System.out.println("dblItemPricePostUpdate=> " + dblItemPricePostUpdate);

			double tempActualCalulatedPriceAfterUpdate = dbSinglelItemPrice * Integer.valueOf(selectViewcartQty);

			BigDecimal tempActualCalulatedPriceAfterUpdate1 = new BigDecimal(tempActualCalulatedPriceAfterUpdate)
					.setScale(2, RoundingMode.HALF_UP);

			System.out.println("tempActualCalulatedPriceAfterUpdate1=> " + tempActualCalulatedPriceAfterUpdate1);

			System.out.println("After Change in Qty to " + selectViewcartQty + " Comparing earlier Single Item price=> "
					+ dbSinglelItemPrice + " dblItemPricePostUpdate:=> " + dblItemPricePostUpdate
					+ " with Updated Price=>" + tempActualCalulatedPriceAfterUpdate1);

			Reporter.log("After Change in Qty to " + selectViewcartQty + " Comparing earlier Single Item price=> "
					+ dbSinglelItemPrice + " dblItemPricePostUpdate:=> " + dblItemPricePostUpdate
					+ " with Updated Price=>" + tempActualCalulatedPriceAfterUpdate1);

			Thread.sleep(1000);

			Assert.assertEquals(dblItemPricePostUpdate, tempActualCalulatedPriceAfterUpdate1,
					"Quantity updated the price accordingly...");

			Thread.sleep(5000);

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	public static  void verifyEmptyCartNewProductsAndShopNowFunctionality(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();

		ViewCartPage.click_ViewCartImage();

		ViewCartPage.click_NewProducts();
		Reporter.log(
				"Empty cart --> click 'new products' link --> verify user redirected to 'New products page' or not");
		boolean isNewproductsPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("NewProductsPage.BreadScrum"), 30);
		objSA.assertTrue(isNewproductsPagePresent,
				"Empty cart --> click 'new products' link --> user redirected to 'New products page'");

		getInstance().getDriver().navigate().back();

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.EmptyCart.NewproductsLink"), 20);
		Thread.sleep(2000);
		ViewCartPage.click_ShopNow();
		Reporter.log("Empty cart --> click 'Shop now' --> verify user redirected to 'Home page' or not");
		Thread.sleep(1000);
		boolean isHomePagePresent = HomePageAction.isHomePagePresent();
		objSA.assertTrue(isHomePagePresent, "Empty cart --> click 'shop Now' --> user redirected to 'Home page'");
		objSA.assertAll();
	}

	public static  void verifyConsumableItemsSection(int iTestCaseRow) throws Throwable {
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_USA);
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_PRO_USA);

		int loopCount = 0;

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_UAT_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_QA_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Zipcode_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_ItemKeys_PROD_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantViewCartFunctionality_N24.Col_Zipcode_PROD_CANADA);

		}

		String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_PaymentType);

		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantViewCartFunctionality_N24.Col_AddressType);

		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_LastName);
		String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_CardName);
		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_CompanyName);
		String addressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Address1);
		String addressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Address2);
		String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_PhoneNumber);
		String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Extension);
		String CVV = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_CVC);
		String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Month);
		String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantViewCartFunctionality_N24.Col_Year);
		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");

			SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
			addCosumableItemToCart();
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
			deleteAllItemsInShoppingCart();

			SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			addCosumableItemToCart();

			ViewCartPage.click_ViewShoppingCartCheckOutButton();
		}

		Thread.sleep(4000);

		boolean isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
				.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

		while (isUrlContainsTokenFailure && loopCount <= 5) {
			ViewCartPage.click_ViewShoppingCartCheckOutButton();

			Thread.sleep(2000);
			isUrlContainsTokenFailure =getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			loopCount++;
		}

		boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"), 5);
		if (isNewAddressFirstNameTxtBoxVisible) {
			Reporter.log("<-- 'Complete order page' no address present--> first Add address -->");

			CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
					addressLine1, addressLine2, zipcode, phoneNumber, extension, false, true, true);
		}

		boolean isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"), 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));
		Thread.sleep(2000);
		boolean isAddCardSectionExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 5);

		System.out.println("isAddCardCardExist => " + isAddCardSectionExist);
		String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

		if (isAddCardSectionExist) {

			CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, paymentType,
					inputRandomCardNoWithType, cardHolderName, addressLine1, addressLine2, CVV, month, year, zipcode);
		} else if (!isAddCardSectionExist && !isMainCVCExist) {
			CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
			CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, paymentType,
					inputRandomCardNoWithType, cardHolderName, addressLine1, addressLine2, CVV, month, year, zipcode);
		}

		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.verifyStandardShippingOptionsPresent();
		CompleteOrderAction.ClickonTermsAndCompleteOrderButton();

	}

	public static  void addCosumableItemToCart() throws ParseException, InterruptedException, Exception {
		boolean isLeftArrowVisible = false;
		boolean isRightArrowVisible = false;
		int searchUpsellSectionProductCount = 1;
		String strUpsellSectionXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.ShoppingCart.UpSellSection");
		String viewcartQtyPreElementItem = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.viewcartQtyListBox.viewcartQtyPreElementItem");
		String strRightArrowXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.ShoppingCart.UpSellSectionRightNavigationArrowXpath");
		String strLeftArrowXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.ShoppingCart.UpSellSectionLeftNavigationArrowXpath");
		String strShoppingCartGridArrayXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.ShoppingCartGridArray");
		int randomIndex = 1;
		boolean isConsumableProductFound = false;
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strUpsellSectionXpath, 50);
		String strConsumableItemListXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.ShoppingCart.UpSellSection.ItemList");
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strUpsellSectionXpath));

		boolean isFreeShippingUpshellSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.UpSellSection.HeaderText"), 1);
		if (isFreeShippingUpshellSectionPresent) {
			String strUpShellSectionFreeShippingText = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShoppingCart.UpSellSection.HeaderText")),
					"UpSellSectionFreeShippingMsg").getText();
			Reporter.log("UpShell section --> Free shipping text --> " + strUpShellSectionFreeShippingText);
			CommonMethods.hoverElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShoppingCart.UpSellSection.ToolTipIcon")),
					"UpshellSectionFreeShippingHeaderToolTip");
			String strUpShellSectionToolTipText = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShoppingCart.UpSellSection.ToolTipMsg")),
					"UpSellSectionToolTipMsg").getText();
			Reporter.log("UpShell section --> Tool Tip Message --> " + strUpShellSectionToolTipText);
		}
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strConsumableItemListXpath, 15);
		List<WebElement> ConsumableItemList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strConsumableItemListXpath));
		int ConsumableItemCount = ConsumableItemList.size();

		Reporter.log(" Upsell Section -->  Item Count=> " + ConsumableItemCount);
		isRightArrowVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strUpsellSectionXpath + strRightArrowXpath, 2);
		if (isRightArrowVisible) {
			if (ConsumableItemCount >= 3) {
				isRightArrowVisible = true;

				while (isRightArrowVisible) {
					Reporter.log("While Forward arrow navigation Right arrow available for click");
					Thread.sleep(1000);
					CommonMethods.rightArrow(strUpsellSectionXpath, strRightArrowXpath).click();
					Thread.sleep(1000);
					String strItemNameXpath = strUpsellSectionXpath + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShoppingCart.UpSellSection.ItemName");
					List<WebElement> ItemNameList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(strItemNameXpath));
					for (WebElement element : ItemNameList) {
						if (element.isDisplayed()) {
							Reporter.log("Carousel product name ---> " + element.getText());
						}
					}
					boolean isRightArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath(strUpsellSectionXpath + strRightArrowXpath));

					if (isRightArrowExist == false) {
						isRightArrowVisible = false;
						isLeftArrowVisible = true;
					}
				}
			}
			while (isLeftArrowVisible) {
				Reporter.log("While Reverse arrow navigation Left arrow available for click");
				Thread.sleep(1000);
				CommonMethods.leftArrow(strUpsellSectionXpath, strLeftArrowXpath).click();
				Thread.sleep(1000);
				String strItemNameXpath = strUpsellSectionXpath
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.UpSellSection.ItemName");
				List<WebElement> ItemNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strItemNameXpath));
				for (WebElement element : ItemNameList) {
					if (element.isDisplayed()) {
						Reporter.log("Carousel product name ---> " + element.getText());
					}
				}
				boolean isLeftArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath(strUpsellSectionXpath + strLeftArrowXpath));

				if (isLeftArrowExist == false) {
					isLeftArrowVisible = false;
				}

			}
			Thread.sleep(3000);
			ConsumableItemList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strConsumableItemListXpath));
			ConsumableItemCount = ConsumableItemList.size();
			if (ConsumableItemCount > 1) {
				randomIndex = CommonMethods.getRandomInt(2, ConsumableItemCount);
			}
			strConsumableItemListXpath = strConsumableItemListXpath + "[" + randomIndex + "]";
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strConsumableItemListXpath + "[" + randomIndex + "]"));

			Thread.sleep(3000);
			boolean isElementDisplayed = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ strConsumableItemListXpath
					+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.UpSellSection.ItemName"), 15);
			while (!isElementDisplayed && searchUpsellSectionProductCount <= 7) {
				CommonMethods.rightArrow(strUpsellSectionXpath, strRightArrowXpath).click();
				isElementDisplayed = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
						+ strConsumableItemListXpath
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.UpSellSection.ItemName"),
						3);
				searchUpsellSectionProductCount++;
			}

			String strSelectedCosumableItemName = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(strConsumableItemListXpath + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShoppingCart.UpSellSection.ItemName")),
					"SelectedCosumableItemName").getText();
			Reporter.log("Selected Cosumable Item Name --> " + strSelectedCosumableItemName);
			String strSelectedCosumableItemPrice = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(strConsumableItemListXpath + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShoppingCart.UpSellSection.ItemPrice")),
					"SelectedCosumableItemPrice").getText();
			strSelectedCosumableItemPrice = String
					.valueOf(CommonMethods.getNumericDollerAmount(strSelectedCosumableItemPrice));

			Reporter.log("Selected Cosumable Item Price --> " + strSelectedCosumableItemPrice);

			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(strConsumableItemListXpath
							+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.UpSellSection.Add")),
					"UpsellSectionAdd");

			Reporter.log(
					"<---- 'Consumable item' section --> Select random product --> verify product added to cart or not ---->");

			Thread.sleep(2000);
			List<WebElement> ShoppingCartItemGrid = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strShoppingCartGridArrayXpath));

			int ShoppingCartItemGridCount = ShoppingCartItemGrid.size();
			for (int i = 1; i <= ShoppingCartItemGridCount; i++) {
				String strXpath = strShoppingCartGridArrayXpath + "[" + i + "]";
				String strPricePerUnit = strXpath
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemPricePerUnit");
				String strProductName = ViewCartPage.get_ShoppingCartItemName(strXpath).getText();

				if (strProductName.equalsIgnoreCase(strSelectedCosumableItemName)) {
					Reporter.log("Shopping cart --> Consumable product name--> " + strProductName);
					boolean isPricePerUnitPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strPricePerUnit, 5);
					String strProductPrice = ViewCartPage.get_ShoppingCartItemPrice(strXpath).getText();
					if (isPricePerUnitPresent) {
						strProductPrice = ViewCartPage.get_ShoppingCartItemPerUnitPrice(strXpath).getText()
								.replaceAll("[^0-9,^.]", "").trim();

					}
					strProductPrice = String.valueOf(CommonMethods.getNumericDollerAmount(strProductPrice));
					Reporter.log("Shopping cart --> Consumable product price--> " + strProductPrice);
					Assert.assertTrue(strProductPrice.equalsIgnoreCase(strSelectedCosumableItemPrice),
							"Selected consumable item added to cart");

					String strInitialtemQty = CommonMethods.getAttributeValue(getInstance().getDriver(),
							By.xpath(strXpath
									+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductQty")),
							"value");

					int intInitialtemQty = Integer.valueOf(strInitialtemQty);

					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.QtyListBox")),
							"ConsumableItemQtyListbox");

					List<WebElement> viewcartQtyList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(viewcartQtyPreElementItem));
					int ViewcartQtyCount = viewcartQtyList.size();
					int selectViewcartQty = CommonMethods.getRandomInt((intInitialtemQty + 1),
							((intInitialtemQty + (ViewcartQtyCount - 2))));
					Reporter.log("For 'consumable product' --> Selected quantity --> ' " + selectViewcartQty
							+ " ' From listbox");
					for (int j = 0; j < ViewcartQtyCount; j++) {
						WebElement strQtyElement = viewcartQtyList.get(j);
						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), strQtyElement);
						if (strQtyElement.getText().equalsIgnoreCase(String.valueOf(selectViewcartQty))) {
							strQtyElement.click();
							isConsumableProductFound = true;
							break;

						}
					}

				}
				if (isConsumableProductFound)
					break;
			}
		}
	}

	public static  void verifyProductPresentInCart(List<String> ProductNameList, List<String> ProductPriceList)
			throws ParseException, InterruptedException {
		Thread.sleep(2000);
		String strShoppingCartGridArrayXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.ShoppingCartGridArray");
		List<WebElement> ShoppingCartItemGrid = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strShoppingCartGridArrayXpath));

		int ShoppingCartItemGridCount = ShoppingCartItemGrid.size();
		for (int i = 1; i <= ShoppingCartItemGridCount; i++) {
			String strXpath = strShoppingCartGridArrayXpath + "[" + i + "]";
			String strShoppingCartProductName = ViewCartPage.get_ShoppingCartItemName(strXpath).getText();

			String strShoppingCartProductPrice = ViewCartPage.get_ShoppingCartItemPrice(strXpath).getText();
			strShoppingCartProductPrice = String
					.valueOf(CommonMethods.getNumericDollerAmount(strShoppingCartProductPrice));

			if (ProductNameList.contains(strShoppingCartProductName)) {
				Reporter.log("Shopping cart --> product name--> " + strShoppingCartProductName);

				Reporter.log("Shopping cart --> product price--> " + strShoppingCartProductPrice);
				Assert.assertTrue(ProductPriceList.contains(strShoppingCartProductPrice), "Product added to cart");
				break;

			}
		}
	}

	public static  void updateProductQtyInCart() throws Exception {
		String strShoppingCartGridArrayXpath = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.ShoppingCartGridArray");
		String viewcartQtyPreElementItem = PropertyLoader.getInstance()
				.getProperty("ViewCartPage.viewcartQtyListBox.viewcartQtyPreElementItem");
		List<WebElement> ShoppingCartItemGrid = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strShoppingCartGridArrayXpath));

		int ShoppingCartItemGridCount = ShoppingCartItemGrid.size();
		for (int i = 1; i <= ShoppingCartItemGridCount; i++) {
			String strXpath = strShoppingCartGridArrayXpath + "[" + i + "]";
			String strInitialtemQty = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(strXpath
							+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ProductQty")),
					"value");

			int intInitialtemQty = Integer.valueOf(strInitialtemQty);

			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(strXpath + PropertyLoader.getInstance().getProperty("ViewCartPage.QtyListBox")),
					"ConsumableItemQtyListbox");

			List<WebElement> viewcartQtyList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(viewcartQtyPreElementItem));
			int ViewcartQtyCount = viewcartQtyList.size();
			int selectViewcartQty = CommonMethods.getRandomInt((intInitialtemQty + 1),
					((intInitialtemQty + (ViewcartQtyCount - 2))));
			Reporter.log(
					"For '" + i + "'product' --> Selected quantity --> ' " + selectViewcartQty + " ' From qty listbox");
			for (int j = 0; j < ViewcartQtyCount; j++) {
				WebElement strQtyElement = viewcartQtyList.get(j);
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), strQtyElement);
				if (strQtyElement.getText().equalsIgnoreCase(String.valueOf(selectViewcartQty))) {
					strQtyElement.click();

				}
			}

		}

	}

	public static  void verifyItemPresentAtShoopingCart(Multimap<String, String> AddToCartProductDetailsMap)
			throws ParseException {
		SoftAssert objSA = new SoftAssert();
		String itemKey_ShoppingCartItem = "";
		boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 2);
		boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

			List<WebElement> shoppingCartGridList =getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int intshoppingCartGridCount = shoppingCartGridList.size();

			Reporter.log("Number Of Rows In Shopping Cart =>  " + intshoppingCartGridCount);
			System.out.println("Number Of Rows In Shopping Cart =>  " + intshoppingCartGridCount);

			for (int i = 1; i <= intshoppingCartGridCount; i++) {

				String strShoppingCartGridXpath = PropertyLoader.getInstance()
						.getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]";
				String strPricePerUnitXpath = strShoppingCartGridXpath
						+ PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.ItemPricePerUnit");
				itemKey_ShoppingCartItem = ViewCartPage.get_ItemkeyElement(strShoppingCartGridXpath).getText();

				System.out.println("'Shopping Cart's ItemKey  => " + itemKey_ShoppingCartItem);
				boolean isProductKeyMatch = AddToCartProductDetailsMap.containsKey(itemKey_ShoppingCartItem);
				Reporter.log("For shopping cart itemkey '" + itemKey_ShoppingCartItem + "' verify details ..");
				objSA.assertTrue(isProductKeyMatch,
						"For itemkey '" + itemKey_ShoppingCartItem + "' product details match ..");
				if (isProductKeyMatch) {
					Collection<String> productDetails = AddToCartProductDetailsMap.get(itemKey_ShoppingCartItem);
					int productDetailsCount = productDetails.size();
					String itemQty_ShoppingCartItem = ViewCartPage.get_ShoppingCartItemQty(strShoppingCartGridXpath)
							.getAttribute("value");
					String itemPrice_ShoppingCartItem = ViewCartPage.get_ShoppingCartItemPrice(strShoppingCartGridXpath)
							.getText().replaceAll("[^0-9^.]", "").trim();

					itemPrice_ShoppingCartItem = String.valueOf(CommonMethods.getRoundOffNumberWithPrecision(Double.parseDouble(itemPrice_ShoppingCartItem)));
					boolean isProductQtyMatch = productDetails.contains(itemQty_ShoppingCartItem);
					Reporter.log("For itemkey --> '" + itemKey_ShoppingCartItem + "' ItemQty -->'Shopping cart' --> "
							+ itemQty_ShoppingCartItem);
					objSA.assertTrue(isProductQtyMatch, "For itemkey '" + itemKey_ShoppingCartItem
							+ "' ItemQty -->'Shopping cart' --> " + itemQty_ShoppingCartItem + " match.");
					if (productDetailsCount == 1) {
						boolean isProductPerUnitPricePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + strPricePerUnitXpath, 5);
						if (isProductPerUnitPricePresent) {
							String strProductPerUnitPrice = ViewCartPage
									.get_ShoppingCartItemPerUnitPrice(strShoppingCartGridXpath).getText()
									.replaceAll("[^0-9,^.]", "").trim();
							double calProductPrice = CommonMethods.getRoundOffNumberWithPrecision(Double.parseDouble(strProductPerUnitPrice)
											* Double.parseDouble(itemQty_ShoppingCartItem));
							AddToCartProductDetailsMap.put(itemKey_ShoppingCartItem, String.valueOf(calProductPrice));

							productDetails = AddToCartProductDetailsMap.get(itemKey_ShoppingCartItem);

						}

					}

					boolean isProductPriceMatch = productDetails.contains(itemPrice_ShoppingCartItem);

					objSA.assertTrue(isProductPriceMatch, "For itemkey --> '" + itemKey_ShoppingCartItem
							+ "' ItemPrice -->'Shopping cart' --> " + itemPrice_ShoppingCartItem + " match.");
				}

			}
			objSA.assertAll();
		} else {
			System.out.println("Post validation=>Cart is empty And The Item not added  to cart");
			Reporter.log("Post validation=>Cart is empty And The Item not added  to cart ");
			Assert.fail("Post validation=>Cart is empty And Items not added  to cart");
		}
	}

	public static  void verifyItemPresentAtShoopingCart(Map<String, String> itemKeyQtyMap) throws ParseException {
		SoftAssert objSA = new SoftAssert();
		String itemKey_ShoppingCartItem = "";
		boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 2);
		boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

			List<WebElement> shoppingCartGridList =getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int intshoppingCartGridCount = shoppingCartGridList.size();

			Reporter.log("Number Of Rows In Shopping Cart =>  " + intshoppingCartGridCount);
			System.out.println("Number Of Rows In Shopping Cart =>  " + intshoppingCartGridCount);

			for (int i = 1; i <= intshoppingCartGridCount; i++) {

				String strShoppingCartGridXpath = PropertyLoader.getInstance()
						.getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]";

				itemKey_ShoppingCartItem = ViewCartPage.get_ItemkeyElement(strShoppingCartGridXpath).getText();

				System.out.println("'Shopping Cart's ItemKey  => " + itemKey_ShoppingCartItem);

				String strQty = itemKeyQtyMap.get(itemKey_ShoppingCartItem);

				String itemQty_ShoppingCartItem = ViewCartPage.get_ShoppingCartItemQty(strShoppingCartGridXpath)
						.getAttribute("value");

				Reporter.log("For itemkey '" + itemKey_ShoppingCartItem + "' ItemQty -->'Shopping cart' --> "
						+ itemQty_ShoppingCartItem);
				objSA.assertTrue(Integer.parseInt(itemQty_ShoppingCartItem) == Integer.parseInt(strQty),
						"For itemkey '" + itemKey_ShoppingCartItem + "' ItemQty -->'Shopping cart' --> "
								+ itemQty_ShoppingCartItem + " match with compare --> " + strQty);

			}
			objSA.assertAll();
		} else {
			System.out.println("Post validation=>Cart is empty And The Item not added  to cart");
			Reporter.log("Post validation=>Cart is empty And The Item not added  to cart ");
			Assert.fail("Post validation=>Cart is empty And Items not added  to cart");
		}
	}

	public static  String verifyPromoCode_Stacking(boolean isGivenPROMOCODE_Discount_Greater, String strPDPSpecialPriceText,
			String strPROMOCode, String strPDPDiscountedPercent, String strDiscountedAmount,
			String strPDPOriginalOldPrice, String strPDPProductQty, String strPDPFinalDiscountedPrice)
			throws Throwable {
		boolean isSubTotalMatch = false;
		System.out.println("Verify PromoCode ...");
		Reporter.log("Verify PromoCode ... ");

		String strItemTotal = ViewCartPage.get_ItemTotal().getText();
		Reporter.log("Itemtotal before apply promocode=> " + strItemTotal);

		String strSubtotal = ViewCartPage.get_SubTotal().getText();
		Reporter.log("Subtotal before apply promocode=> " + strSubtotal);
		String strTotal = ViewCartPage.get_Total().getText();
		Reporter.log("Total before apply promocode-> " + strTotal);

		String strDiscountLable = ViewCartPage.get_PromoCodeAppliedLable().getText();
		Reporter.log("strDiscountLable-> " + strDiscountLable);
		// Decide Promocode as per clerance Item's percentage
		strPROMOCode = determinePromoCodeToBeApply(isGivenPROMOCODE_Discount_Greater, strPDPDiscountedPercent);

		// ViewCartPage.click_PromoCodeLink();
		Reporter.log("<---Verify promocode discount at 'Cart summery' applied properly or not--->");
		double calSubTotal = calculatePromocodeValue_Stacking(strPROMOCode);

		// if this value not available then assert the code here _Parag Sept 24

		// String promoCodeValue = ViewCartPage.get_PromoCodeValue().getText();

		String strPromoCodeAppliedLable = ViewCartPage.get_PromoCodeAppliedLable().getText();
		Reporter.log("PromoCodeAppliedLable-> " + strPromoCodeAppliedLable);

		System.out.println("Calculated subtotal-> " + calSubTotal);
		String strSubtotalAfterPromo = ViewCartPage.get_SubTotal().getText();
		Reporter.log("Subtotal after apply promocode-> " + strSubtotalAfterPromo);
		String strTotalAfterPromo = ViewCartPage.get_Total().getText();
		Reporter.log("Total after apply promocode-> " + strTotalAfterPromo);

		double actualSubtotal = CommonMethods.getNumericDollerAmount(strSubtotalAfterPromo);
		if (Double.toString(calSubTotal).equals(Double.toString(actualSubtotal))) {
			isSubTotalMatch = true;
		}
		Assert.assertTrue(isSubTotalMatch,
				"Comparing  actualSubtotal on page=> " + actualSubtotal + " With calSubTotal=> " + calSubTotal);

		return String.valueOf(actualSubtotal);
	}

public static String verifyPromoCode_Stacking(boolean isGivenPROMOCODE_Discount_Greater, String strPROMOCode,
			String strPDPDiscountedPercent) throws Throwable {
		boolean isSubTotalMatch = false;
		System.out.println("Verify PromoCode ...");
		Reporter.log("Verify PromoCode ... ");

		String strItemTotal = ViewCartPage.get_ItemTotal().getText();
		Reporter.log("Itemtotal before apply promocode=> " + strItemTotal);
		System.out.println("Itemtotal before apply promocode=> " + strItemTotal);
		String strSubtotal = ViewCartPage.get_SubTotal().getText();
		Reporter.log("Subtotal before apply promocode=> " + strSubtotal);
		System.out.println("Subtotal before apply promocode=> " + strSubtotal);
		String strTotal = ViewCartPage.get_Total().getText();
		Reporter.log("Total before apply promocode-> " + strTotal);
		System.out.println("Total before apply promocode-> " + strTotal);
		try {
			String strPromoLable = ViewCartPage.get_PromoCodeAppliedLable().getText();
			Reporter.log("strPromoLable-> " + strPromoLable);
			System.out.println("strPromoLable-> " + strPromoLable);
		} catch (Exception e) {
			System.out.println("Element not present.");
		}
		strPROMOCode = determinePromoCodeToBeApply(isGivenPROMOCODE_Discount_Greater, strPDPDiscountedPercent);

		Thread.sleep(5000);

		// ViewCartPage.click_PromoCodeLink();
		Reporter.log("<---Verify promocode discount at 'Cart summery' applied properly or not--->");
		double calSubTotal = calculatePromocodeValue_Stacking(strPROMOCode);

		// if this value not available then assert the code here _Parag 2024

		// String promoCodeValue = ViewCartPage.get_PromoCodeValue().getText();

		String strPromoCodeAppliedLable = ViewCartPage.get_PromoCodeAppliedLable().getText();
		// Reporter.log("PromoCodeAppliedLable-> " + strPromoCodeAppliedLable);
		Reporter.log("DiscountAppliedLable-> " + strPromoCodeAppliedLable);
		System.out.println("Calculated subtotal-> " + calSubTotal);
		String strSubtotalAfterPromo = ViewCartPage.get_SubTotal().getText();
		Reporter.log("Subtotal after apply promocode-> " + strSubtotalAfterPromo);
		String strTotalAfterPromo = ViewCartPage.get_Total().getText();
		Reporter.log("Total after apply promocode-> " + strTotalAfterPromo);

		double actualSubtotal = CommonMethods.getNumericDollerAmount(strSubtotalAfterPromo);
		if (Double.toString(calSubTotal).equals(Double.toString(actualSubtotal))) {
			isSubTotalMatch = true;
		}
		// Assert.assertTrue(isSubTotalMatch,
		// "Comparing actualSubtotal on page=> " + actualSubtotal + " With
		// calSubTotal=> " + calSubTotal);

		return String.valueOf(actualSubtotal);
	}

	public  static String determinePromoCodeToBeApply(Boolean isGivenPROMOCODE_Discount_Greater,
			String strPDPDiscountedPercent) throws ParseException {

		String finalizedPromocode = "AUTOMATION10";

		// String promocodeList =
		// "AUTOMATION1,AUTOMATION10,AUTOMATION20,AUTOMATION30,AUTOMATION40,AUTOMATION50,AUTOMATION60,AUTOMATION70,AUTOMATION80,AUTOMATION90,AUTOMATION99";
		// promocodeList =
		// "AUTOMATION10,AUTOMATION20,AUTOMATION30,AUTOMATION40,AUTOMATION50,AUTOMATION60,AUTOMATION70,AUTOMATION80,AUTOMATION90";
		String promocodeList = PropertyLoader.getInstance().getProperty("StackingPromoCodeList");
		// Convert strPDPDiscountedPercent to integer
		int pdpDiscount = Integer.parseInt(strPDPDiscountedPercent);

		// Split the promocodeList into an array
		// String[] promocodes = promocodeList.split(",");

		List<String> promocodes = new ArrayList<>(Arrays.asList(promocodeList.split(",")));

		// Shuffle the list of promo codes
		Collections.shuffle(promocodes);

		// Loop through each promocode
		for (String promocode : promocodes) {
			if (promocode.length() > 0) { // Skip empty entries
				// Extract the discount value from the promo code (e.g.,
				// "AUTOMATION50" -> 50)
				int promoDiscount = Integer.parseInt(promocode.replaceAll("\\D+", ""));

				if (isGivenPROMOCODE_Discount_Greater) {
					// If promo discount is greater than the given
					// strPDPDiscountedPercent
					if (promoDiscount > pdpDiscount) {
						finalizedPromocode = promocode;
						break;
					}
				}

				else {
					// If promo discount is less than or equal to the given
					// strPDPDiscountedPercent

					// if (promoDiscount <= pdpDiscount) {
					// finalizedPromocode = promocode;
					// break;
					// }
				}
			}
		}

		return finalizedPromocode;
	}

	static String selectPromoCodeAndVerifyStackingFunctionality(String strPromoCodeDiscount, String StrFLAG,
			String strGivenAmount) {

		boolean isPROMOCODE_Discount_Greater = false;

		String strPDPSpecialPriceText, strPROMOCode;
		String strPDPDiscountedPercent, strDiscountedAmount;
		String strPDPOriginalOldPrice, strPDPProductQty;
		String strPDPFinalDiscountedPrice;

		// Convert strings to numeric values
		double promoDiscount = Double.parseDouble(strPromoCodeDiscount);
		double givenAmount = Double.parseDouble(strGivenAmount);

		// Initialize an empty result variable
		String result = "";

		// Check the condition based on the flag
		if (isPROMOCODE_Discount_Greater) {
			if (givenAmount > promoDiscount) {
				result = "Promo code applies";
			} else {
				result = "Promo code does not apply";
			}
		} else if (StrFLAG.equals("<")) {
			if (givenAmount < promoDiscount) {
				result = "Promo code applies";
			} else {
				result = "Promo code does not apply";
			}
		}

		// else {
		// // For any unsupported flags, return an error message or default
		// // result
		// result = "Invalid flag provided";
		// }
		return result;
	}

}

package com.systemax.selenium.action;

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
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;

import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.TempEmailPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class OrderPlacementAction extends BaseClass{
	
	// ReadExcelTestData
	String projectPath = System.getProperty("user.dir");
	String filepath = projectPath + "\\src\\test\\resources\\testdata\\GECWeb2.0_TestData.xlsm";
	String sheetname = "AddAccount";

	String valuefromExcel[][];

	String textMessage = null;



	/** The logger. */
	private static final Logger log = LogManager.getLogger(OrderPlacementAction.class);

	/** The driver. */
	// public  Webdriver driver;
	// public  Webdriver driver1 = driver;


	/** The element. */
	private static WebElement element = null;

	/** The methodeName. */
	// private static String methodeName = "";

public  static void selectElementInList(String selecrsearch, String ClickcustomerTypListBox, String selectElements)
			throws Throwable {
		String[] nameArray = { selecrsearch };
		if (!selecrsearch.isEmpty())

			if (nameArray.length > 0) {
				for (int i = 0; i < nameArray.length; i++) {
					String newselect = (nameArray[i]);

					Thread.sleep(1000);

					Reporter.log("selecting list => " + newselect);
					System.out.println("selecting list=> " + newselect);

					getInstance().getDriver().findElement(By.xpath(ClickcustomerTypListBox)).click();

					Thread.sleep(1000);

					if (nameArray[i].equalsIgnoreCase("Business")) {
						getInstance().getDriver().findElement(By.xpath(selectElements)).click();

					} else if (nameArray[i].equalsIgnoreCase("IndividualConsumer")) {
						getInstance().getDriver().findElement(By.xpath(selectElements)).click();
					}
				}
			}
	}

	// New Functionality 2022 End

	// == Start

public  static void orderWithCreditCard(int iTestCaseRow) {
		String strTestCase;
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
				multipleItemsAddToCart(ItemKeyList, 1, 1);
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

				multipleItemsAddToCart(ItemKeyList, 1, 1);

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

			System.out.println("done");

		} catch (Throwable e) {

			e.printStackTrace();

			Assert.fail();
		}

	}

	public void AddToCartUpdateQuantityAtViewCart(int iTestCaseRow) {
		System.out.println("TT Pan .. In Update code=> ");

		String strTestCase;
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
			System.out.println("CHK1 => ");

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			} else {

				System.out.println("CHK2 => ");

				// if user is log in then logout that user
				//CommonMethodsFunctional.userLogout(getInstance().getDriver());

				System.out.println("CHK3 Nishchit=> ");

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();

				System.out.println("CHK4 Nishchit=> ");
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();

				multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartAction.viewCartUpdateQuantity();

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

			Thread.sleep(4000);

			System.out.println("done");

		} catch (Throwable e) {
			Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public void quoteCreationFlow(int iTestCaseRow) {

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
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			} else {

				// if user is log in then logout that user
				//CommonMethodsFunctional.userLogout(getInstance().getDriver());

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();

				multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			}

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			Thread.sleep(1000);
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			CompleteOrderAction.ClickonTermsAndGetQuoteButton(addressType, strTestCase, paymentType, iTestCaseRow,
					subTCList, objSA);

			Thread.sleep(4000);

			System.out.println("done");

		} catch (Throwable e) {
			Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public void quoteToOrderConversion(int iTestCaseRow) {

		String strTestCase;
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
				multipleItemsAddToCart(ItemKeyList, 1, 1);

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

				Thread.sleep(1000);

				LoginGecWebAction.Move_Login_MyAccount_CommonLink();

				Thread.sleep(1000);

				LoginGecWebPage.click_LoginMyAccountQuoteButton();

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
						"//*[@id='vertical-tabpanel-11']/div/p/main/div[2]/div/div/div[2]/div[2]/div/div/div/div/div/div[1]/div[1]/a"));

				WebElement eleQuote = getInstance().getDriver().findElement(By.xpath(
						"//*[@id='vertical-tabpanel-11']/div/p/main/div[2]/div/div/div[2]/div[2]/div/div/div/div/div/div[1]/div[1]/a"));

				String strQuoteName = eleQuote.getText();

				eleQuote.click();

				String strQuoteDetailsQuoteNumber = getInstance().getDriver().findElement(By.xpath(
						"//*[@id='vertical-tabpanel-11']/div/p/section/section/div[2]/div[1]/div/span/div/div[2]/span[2]"))
						.getText();

				Assert.assertEquals(strQuoteName, strQuoteDetailsQuoteNumber, "Quote Matched");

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

			Thread.sleep(4000);

			System.out.println("done");

		} catch (Throwable e) {
			Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public static  Map<String, List<String>> multipleItemsAddToCart(String ItemList, int maxProductSearch,
			int inputItemQty) throws Throwable {
		Reporter.log("Adding Item(s) into cart...");
		System.out.println("Adding Item(s) into cart...");

		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		@SuppressWarnings("unused")
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		int intListLength = 0;
		String criteria = null;

		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();
		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

			criteria = "WB292938,WBB2093693,WBB2093698";

			criteria = "WBB2093693";
		} else {
			criteria = ItemList;
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;
		if (intListLength == 1)
			maxProductSearch = intListLength;

		int nItemCount = 1;
		looplbl: for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			HomePage.enter_SearchBarTextBox(SearchElement);

			HomePage.click_SearchBarButton();

			// CommonMethods.handleFeedBackSurveyPopup_New();

			Reporter.log(nItemCount + ". Searching and adding Item =======================START> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);

			List<WebElement> qallItemResults = null;
			boolean resultGridFound = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath("//*[@class='productViews']//*[@class='productTileContainer']"));

			if (resultGridFound) {
				foundItemList = foundItemList + "," + SearchElement;
				qallItemResults = getInstance().getDriver()
						.findElements(By.xpath("//*[@class='productViews']//*[@class='productTileContainer']/div"));

				String strItemName = null;
				String strItemKey = null;
				@SuppressWarnings("unused")
				String itemPrice = null;
				String itemPriceOnAddedCart = null;
				@SuppressWarnings("unused")
				String strQty, strQtyOnAddedCart = null;
				/// int nItemsCount = 0;
				int i = 1;

				for (WebElement trElement : qallItemResults) {

					// String strPackagedPrice = "";
					// int strPackagedQty = 0;
					boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath("//*[@class='productViews']//*[@class='productTileContainer']/div[" + i
									+ "]//*[@class='ellipsis']"));

					isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
							"//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));

					if (isItemNameExist) {
						strItemName = trElement.findElement(
								By.xpath("//*[@class='productViews']//*[@class='productTileContainer']/div[" + i
										+ "] //*[@class='ellipsis']"))
								.getText();

						strItemKey = trElement.findElement(
								By.xpath("//*[@class='productViews']//*[@class='productTileContainer']/div[" + i
										+ "]//*[@class='prod-itemkey-num']"))
								.getText();

						String[] bits = strItemKey.split(":");

						strItemKey = bits[bits.length - 1].toString().trim();

						String strPrice = trElement.findElement(
								By.xpath("//*[@class='productViews']//*[@class='productTileContainer']/div[" + i
										+ "]//*[@class='MuiTypography-root MuiTypography-caption']"))
								.getText();

						if (strPrice.equalsIgnoreCase("SEE PRICE IN CART")) {
							Reporter.log(
									"Note=> Item Contains TAG of 'SEE PRICE IN CART' with Quantity as strPackagedQty ");
						} else {
							itemPrice = String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));
						}

						SearchResultPage.click_SearchedItemName(i);

						Thread.sleep(1000);

						CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")),
								2);

						strQty = getInstance().getDriver()
								.findElement(By.xpath(
										PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")))
								.getText();

						if (inputItemQty != 1) {

							getInstance().getDriver()
									.findElement(By.xpath("//*[@id='mui-component-select-country']/div/div[2]/span"))
									.clear();

							getInstance().getDriver()
									.findElement(By.xpath("//*[@id='mui-component-select-country']/div/div[2]/span"))
									.sendKeys(String.valueOf(inputItemQty));
						}

						Reporter.log("Clicking on 'add To Cart' Button...");
						System.out.println("Clicking on 'add To Cart' Button...");

						ProductDetailsPage.click_ProductDetailsAddToCartButton();
						Thread.sleep(1000);
						// sandy changes
						// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						// "xpath==//*[@class='minicartDetails']/p[2]", 10);
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==//*[@class='minicartDetails']/p[2]", 2);

						boolean isItemPriceVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==//*[@class='subTotal']", 10);

						boolean isItemPriceDispalyed = getInstance().getDriver().findElement(By.xpath("//*[@class='subTotal']"))
								.isDisplayed();

						CommonMethods.handleFeedBackSurveyPopup_New();

						if (isItemPriceVisible || isItemPriceDispalyed) {

							System.out.println("Waiting for Item price to be appeared...");
							strQtyOnAddedCart = getInstance().getDriver()
									.findElement(By.xpath("//*[@class='minicartDetails']/p[2]")).getText();
							itemPriceOnAddedCart = getInstance().getDriver().findElement(By.xpath("//*[@class='subTotal']"))
									.getText();

							itemPriceOnAddedCart = String
									.valueOf(CommonMethods.getNumericDollerAmount(itemPriceOnAddedCart));

							String strMsg = "ItemKey=> " + strItemKey + "<br>ItemName=> " + strItemName
									+ "<br> ItemPriceOnAddedCart=> " + itemPriceOnAddedCart + "<br>QtyOnAddedCart=>"
									+ strQtyOnAddedCart;
							System.out.println(strMsg);
							Reporter.log("#----------------------------------#");
							Reporter.log(strMsg);

							itemKeyList.add(strItemKey);
							itemNameList.add(strItemName);
							priceList.add(itemPriceOnAddedCart);
							qtyList.add(strQtyOnAddedCart);
							System.out.println("ListAddedItem=> " + strItemKey);
						} else {
							System.out.println("Itme price appeared / displayed");
						}

						if ((nItemCount < maxProductSearch) && (nItemCount > 0)) {
							tempItemFoundFlag = true;

							SearchResultPage.click_AddedCartContinueShoppingButton();

							Reporter.log("' " + nItemCount + " ' " + strItemKey + " get added into Cart => '"
									+ strItemName + "' ");

							Reporter.log("#----------------------------------#");
							Reporter.log("Searching and adding Item ======================= END> " + SearchElement);
							Reporter.log(" ");

							Thread.sleep(1000);
							nItemCount++;
							break;
						} else {
							System.out.println("Around " + nItemCount + " item(s) were added to Cart");
							Reporter.log("Item get added into Cart => '" + strItemKey + "' ");
							Reporter.log("<br> Around '" + nItemCount
									+ "' items where added into 'Shopping Cart' Successfully");

							Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");

							SearchResultPage.click_ViewCartCheckOutButton();

							break looplbl;
						}
					}
					k++;
				}

			} else {
				Reporter.log(" SearchResults Doesn't Contains Item. Need to add another item ");
				System.out.println("SearchResults Doesn't Contains Item. Need to add another item");
				notFoundItemList = notFoundItemList + "," + SearchElement;
				Reporter.log(" Not Found ItemList=> " + notFoundItemList);
			}
		}

		System.out.println("Final Not Found ItemList=> " + notFoundItemList);
		Reporter.log("Final Not Found ItemList=> " + notFoundItemList);
		System.out.println("Final FoundItemList=> " + foundItemList);

		System.out.println("itemNameList.size()=>" + itemNameList.size() + "priceList.size()=>" + priceList.size()
				+ "qtyList.size()=>" + qtyList.size());

		@SuppressWarnings({ "rawtypes", "unchecked" })
		Map<String, List<String>> map = new HashMap();

		map.put("itemKeyList", itemKeyList);
		map.put("itemNameList", itemNameList);
		map.put("priceList", priceList);
		map.put("qtyList", qtyList);

		return map;
	}

	public  WebElement getQtyOnPDPage() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//input[@class='add-cart-qty number-only-input']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//input[@class='add-cart-qty number-only-input']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='custom-cut-item-qty']"));
		}
		return element;
	}

	public void placeOrder(String sTestCaseName) throws Throwable {
		try {
			/** The test case row. */
			int iTestCaseRow;
			// if user is log in then logout that user
			// CommonMethodsFunctional.userLogout(getInstance().getDriver());

			CommonMethods.handling_OfferActivation_Frame();

			Reporter.log("Step 1: The Browser launched");

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");

			// filePath = "src/test/resources/testdata/GECWeb2.0_TestData.xlsm";

			log.debug("The File Path and name of the file is" + filePath);

			ExcelUtils.setExcelFile(filePath, "LoginAtCheckout");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantLoginAtCheckout.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			@SuppressWarnings("unused")
			String strTestcaseType = "";
			String strTestCase = "";
			String strCustomerType = "";

			while (iTestCaseRow >= 1) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
				strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CustomerType);
				strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseType);
				System.out.println("strTestCase  22=> " + strTestCase);

				if (strTestCase.contains(sTestCaseName)) {

					System.out.println("CustomerType=> " + strCustomerType);
					Reporter.log("CustomerType=> " + strCustomerType);

					orderWithCreditCard(iTestCaseRow);
				}
				iTestCaseRow--;
			}

		} catch (Exception e) {
			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public void ViewCartUpdateQuantity(String sTestCaseName) throws Throwable {
		try {
			/** The test case row. */
			int iTestCaseRow;

			CommonMethods.handling_OfferActivation_Frame();

			Reporter.log("Step 1: The Browser launched");

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");

			log.debug("The File Path and name of the file is" + filePath);

			ExcelUtils.setExcelFile(filePath, "LoginAtCheckout");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantLoginAtCheckout.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			@SuppressWarnings("unused")
			String strTestcaseType = "";
			String strTestCase = "";
			String strCustomerType = "";

			while (iTestCaseRow >= 1) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
				strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CustomerType);
				strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseType);

				if (strTestCase.contains(sTestCaseName)) {

					System.out.println("CustomerType S => " + strCustomerType);
					Reporter.log("CustomerType R => " + strCustomerType);

					AddToCartUpdateQuantityAtViewCart(iTestCaseRow);
				}
				iTestCaseRow--;
			}

		} catch (Exception e) {
			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public void quoteCreation(String sTestCaseName) throws Throwable {
		try {
			/** The test case row. */
			int iTestCaseRow;

			CommonMethods.handling_OfferActivation_Frame();

			Reporter.log("Step 1: The Browser launched");

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");
			log.debug("The File Path and name of the file is" + filePath);

			ExcelUtils.setExcelFile(filePath, "QuoteCreation");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantLoginAtCheckout.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			@SuppressWarnings("unused")
			String strTestcaseType = "";
			String strTestCase = "";
			String strCustomerType = "";

			while (iTestCaseRow >= 1) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
				strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CustomerType);
				strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseType);

				if (strTestCase.contains(sTestCaseName)) {

					System.out.println("CustomerType=> " + strCustomerType);
					Reporter.log("CustomerType=> " + strCustomerType);

					quoteCreationFlow(iTestCaseRow);
				}
				iTestCaseRow--;
			}

		} catch (Exception e) {
			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public void quoteToOrder(String sTestCaseName) throws Throwable {
		try {
			/** The test case row. */
			int iTestCaseRow;

			CommonMethods.handling_OfferActivation_Frame();

			Reporter.log("Step 1: The Browser launched");

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");
			log.debug("The File Path and name of the file is" + filePath);

			ExcelUtils.setExcelFile(filePath, "QuoteCreation");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantLoginAtCheckout.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			@SuppressWarnings("unused")
			String strTestcaseType = "";
			String strTestCase = "";
			String strCustomerType = "";

			while (iTestCaseRow >= 1) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
				strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CustomerType);
				strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseType);

				if (strTestCase.contains(sTestCaseName)) {

					System.out.println("CustomerType=> " + strCustomerType);
					Reporter.log("CustomerType=> " + strCustomerType);

					quoteToOrderConversion(iTestCaseRow);
				}
				iTestCaseRow--;
			}

		} catch (Exception e) {
			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public void placeOrderWithFreightCarrier(String sTestCaseName) throws Throwable {
		try {
			/** The test case row. */
			int iTestCaseRow;

			CommonMethods.handling_OfferActivation_Frame();

			Reporter.log("Step 1: The Browser launched");

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");

			log.debug("The File Path and name of the file is" + filePath);

			ExcelUtils.setExcelFile(filePath, "LoginAtCheckout");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantLoginAtCheckout.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			@SuppressWarnings("unused")
			String strTestcaseType = "";
			String strTestCase = "";
			String strCustomerType = "";

			while (iTestCaseRow >= 1) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
				strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CustomerType);
				strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseType);

				if (strTestCase.contains(sTestCaseName)) {

					System.out.println("CustomerType=> " + strCustomerType);
					Reporter.log("CustomerType=> " + strCustomerType);

					orderWithFreightCarrier(iTestCaseRow);
				}
				iTestCaseRow--;
			}

		} catch (Exception e) {
			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public void orderWithFreightCarrier(int iTestCaseRow) {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		String strTestCase;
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
				multipleItemsAddToCart(ItemKeyList, 1, 1);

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

				multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			CompleteOrderAction.freightCarrierChange(subTCList, objSA);

			Thread.sleep(1000);
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}

			Thread.sleep(4000);

			System.out.println("done");

		} catch (Throwable e) {
			Assert.assertTrue(false, "Order placed succesfully");
			e.printStackTrace();

			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

public  static void verifyGlobalOrderConformationMail(String username) throws Throwable {

		boolean isOrderConformationMailPresent = false;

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

					boolean isGlobalOrderCnfMailSubjectPresent = strGlobalMailSubject.contains(
							PropertyLoader.getInstance().getProperty("TempMail.GlobalOrderConformationMailSubject"));

					if (isGlobalOrderCnfMailSubjectPresent) {

						// * verify subject order number
						isOrderConformationMailPresent = strGlobalMailSubject.contains(ConstantMain.PlacedOrderNumber);

					}
					if (isOrderConformationMailPresent) {
						Reporter.log("Received mail subject ---> " + strGlobalMailSubject);
						break;
					}
				}

			}

			loopCount++;
		} while (!isOrderConformationMailPresent && loopCount < 20);
		if (loopCount == 20) {
			System.out.println("Unable to receive 'Order conformation' mail");
			Assert.assertTrue(false, "'Order conformation' mail received");

		}
	}

	public static  void verifyGlobalOrderConformationMailTemp(String username) throws Throwable {

		boolean isOrderConformationMailPresent = false;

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

					boolean isGlobalOrderCnfMailSubjectPresent = strGlobalMailSubject.contains(
							PropertyLoader.getInstance().getProperty("TempMail.GlobalOrderConformationMailSubject"));

					if (isGlobalOrderCnfMailSubjectPresent) {

						// * verify subject order number
						isOrderConformationMailPresent = strGlobalMailSubject.contains(ConstantMain.PlacedOrderNumber);

					}
					if (isOrderConformationMailPresent) {
						Reporter.log("Received mail subject ---> " + strGlobalMailSubject);
						break;
					}
				}

			}

			loopCount++;
		} while (!isOrderConformationMailPresent && loopCount < 40);
		if (loopCount == 40) {
			System.out.println("Unable to receive 'Order conformation' mail");
			Assert.assertTrue(false, "'Order conformation' mail received");

		}
	}

}

// @Override
// protected ArrayList<String> getPropertyFilesList() {
// ArrayList<String> propertyFilesList = new ArrayList<String>();
// // Here you can add property files as per your requirement.
// propertyFilesList.add("account.properties");
// propertyFilesList.add("home.properties");
// propertyFilesList.add("search.properties");
//
// return propertyFilesList;
// }

// == End

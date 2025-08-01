package com.systemax.selenium.action;

import java.awt.Font;
import java.text.ParseException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.SetMultimap;
import com.systemax.selenium.constants.ConstantCreateAccounts;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantVerifySearchResult;
import com.systemax.selenium.constants.ConstantVerifySearchResult_N24;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompareProductsAtpicGroupGridPage;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.PLPProductListingPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

@SuppressWarnings("unused")
public class SearchResultAction extends BaseClass {


	
	ITestResult result;
	// ** The logger. */
	private static final Logger log = LogManager.getLogger(SearchResultAction.class.getName());
	/** The methodeName. */
	// private static String methodeName = "";

	// Font myFont = new Font("Courier", Font.BOLD | Font.ITALIC ,20);
	Font myFont = new Font("Courier", Font.BOLD, 20);

	public static void checkLogoutLinkPresence(WebDriver driver) {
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

	public static void myShoppingListPopUpLinksVerification(WebDriver driver) {
		// String ExpectedLinksOnPage[] = { "Create New List" };
		try {
			Reporter.log(PropertyLoader.getInstance()
					.getProperty("Home.HomeListTabPage.myShoppingListPopUpLinksVerificationPrecondition"));
			Reporter.log("* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.Logout2"));
			checkLogoutLinkPresence(driver);

			// Need to click on Lists link
			Reporter.log(
					"* " + PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListLink.click"));
		driver.findElement(By.xpath(
					PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListPopUpLinkMenu")))
					.click();

			// Wait for popup to be load with inner div
		new WebDriverWait(driver, Duration.ofSeconds(30))
				.until(ExpectedConditions.visibilityOfElementLocated((By.xpath(PropertyLoader.getInstance()
						.getProperty("Home.HomeListTabPage.myShoppingListPopUpDiv_xpath")))));

			Reporter.log("* "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListPopUpLinksClose"));
			driver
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

	public static  ArrayList<String> navigateToPDPageByDynamicSearchItems(String ItemList, int maxProductSearch,
			int inputItemQty) throws Throwable {

		Reporter.log("Adding Item(s) into cart ...");
		System.out.println("Adding Item(s) into cart...");

		// String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		// boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		int intListLength = 0;
		String criteria = null;
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		ArrayList<String> itemKeyList = new ArrayList<String>();
		// ArrayList<String> itemNameList = new ArrayList<String>();
		// List<String> priceList = new ArrayList<String>();
		// ArrayList<String> qtyList = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

		} else {
			criteria = ItemList;
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;
		if (intListLength == 1)
			maxProductSearch = intListLength;

		// int nItemCount = 1;

		looplbl: for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			HomePage.enter_SearchBarTextBox(SearchElement);

			HomePage.click_SearchBarButton();

			// CommonMethods.handleFeedBackSurveyPopup_New();
			boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strSearchItemSection, 1);

			if (resultGridFound) {

				String strSearchProductItemKey = SearchResultPage
						.get_SearchResultPageItemKeyElement(strSearchItemSection).getText();

				strSearchProductItemKey = CommonMethods.getStringTrimmingSpaces(
						strSearchProductItemKey.substring(strSearchProductItemKey.lastIndexOf(" ")));
				itemKeyList.add(strSearchProductItemKey);
				SearchResultPage.click_SearchedItemName(1);

				break;
			} else {
				System.out.println("No result found message present");
			}

		}

		return itemKeyList;
	}

	public static ArrayList<String> navigateToPDPageByDynamicSearchItems_V1(String ItemList, int maxProductSearch,
			int inputItemQty) throws Throwable {

		Reporter.log("Adding Item(s) into cart ...");
		System.out.println("Adding Item(s) into cart...");

		// String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean isOutOfStockItemPresent = false;
		// boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		List<WebElement> qallItemResults = null;
		int intListLength = 0;
		String criteria = null;
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strSearchItemName = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath");
		ArrayList<String> itemKeyList = new ArrayList<String>();
		// ArrayList<String> itemNameList = new ArrayList<String>();
		// List<String> priceList = new ArrayList<String>();
		// ArrayList<String> qtyList = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

		} else {
			criteria = ItemList;
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;
		if (intListLength == 1)
			maxProductSearch = intListLength;

		// int nItemCount = 1;

		looplbl: for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			HomePage.enter_SearchBarTextBox(SearchElement);

			HomePage.click_SearchBarButton();

			Thread.sleep(2000);
			boolean isWeAreSorryMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SorryWeAreNotAbleToFindMsg"),
					1);
			boolean isDisContinuedItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.DiscontinuedItemMessage"), 2);
			
			
			
			// boolean isOutOfStockItemPresent =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"),
			// 1);
			// if (!isWeAreSorryMsgPresent && !isOutOfStockItemPresent) {
			if (!isWeAreSorryMsgPresent && !isDisContinuedItemPresent) {
				qallItemResults = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strSearchItemGrid));
				int productListCount = qallItemResults.size();
				System.out.println("productListCount => " + productListCount);

				String itemPriceOnAddedCart = null;

				int nItemsCount = 0;
				int i = 1;
				boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strSearchItemSection, 1);
				if (productListCount != 0) {
					//if (ConstantMain.Is_QA_Environment) {
//						Assert.assertFalse(productListCount == 1 && resultGridFound,
//								"Search --> " + SearchElement + "'Search result page' displayed");
					//}

					int randomProductIndex = CommonMethods.getRandomInt(1, productListCount);
					String strItemGrid = strSearchItemGrid + "[" + randomProductIndex + "]";
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strItemGrid + strSearchItemName, 5);

//					isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
//							"xpath==" + strItemGrid
//									+ PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"),
//							1);
					boolean isPDPAddToCartBtnPresent=CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"), 2);

					boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(strItemGrid + strSearchItemName));
			
					// **In demand information label
					// isItemNameExist =
					// CommonMethods.isElementPresent(getInstance().getDriver(),
					// By.xpath(
					// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));

					System.out.println("isItemNameExist => " + isItemNameExist);

					if (isItemNameExist && isPDPAddToCartBtnPresent) {

						String strSearchProductItemKey = SearchResultPage
								.get_SearchResultPageItemKeyElement(strSearchItemSection).getText();

						strSearchProductItemKey = CommonMethods.getStringTrimmingSpaces(
								strSearchProductItemKey.substring(strSearchProductItemKey.lastIndexOf(" ")));
						itemKeyList.add(strSearchProductItemKey);

						System.out.println("strSearchProductItemKey => " + strSearchProductItemKey);

						SearchResultPage.click_SearchedItemName(randomProductIndex);
						break;
					}

				} else {

					System.out.println("Search --> Product key --> "+SearchElement+"redirected to 'PDP'");
					break;
				}
			} else {
				if (isWeAreSorryMsgPresent) {
					System.out.println("'No result found' message present");
					if (isOutOfStockItemPresent) {
						System.out.println("'Out of stock item' message present");
					}
				}

			}

		}

		return itemKeyList;
	}

	public static  void navigateToProductDetailsPageFromSearchBar(String strProduct) throws Throwable {

		Reporter.log("Searching for Item=> " + strProduct);
		HomePage.enter_SearchBarTextBox(strProduct);

		HomePage.click_SearchBarButton();

		// CommonMethods.handleFeedBackSurveyPopup_New();

		SearchResultPage.click_SearchedItemName(1);
		Thread.sleep(1000);
		Reporter.log("The Product clicked=> " + strProduct);

	}

	public static  void navigateToProductComparePageFromSearchBar(String strProductList) throws Throwable {
		navigateToSearchResultPageFromSearchBar_New(strProductList);
		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isListViewPresent)) {

			PLPProductListingPage.click_GridView();
		}

		Thread.sleep(2000);

		CompareProductsAtpicGroupGridPage.compareCheckBox1(2);
		Reporter.log("The Compare Checkbox is checked");

		PLPProductListingPage.click_CompareButton();
	}

	public static  void navigateToSearchResultPageFromSearchBar(String strProduct) throws Throwable {

		Reporter.log("Searching for Item=> " + strProduct);
		HomePage.enter_SearchBarTextBox(strProduct);

		HomePage.click_SearchBarButton();

		// CommonMethods.handleFeedBackSurveyPopup_New();

		// SearchResultPage.click_SearchedItemName(1);
		Thread.sleep(1000);
		// Reporter.log("The Product clicked=> " + strProduct);

	}

	public static  String navigateToSearchResultPageFromSearchBar_New(String strProductList) throws Throwable {
		String[] arraySearchElements = {};
		String criteria = null;
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String SearchElement = "";
		if (strProductList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(strProductList);

		} else {
			criteria = strProductList;
		}
		if (!strProductList.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		int intListLength = arraySearchElements.length;

		looplbl: for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			Reporter.log("Searching for Item=> " + SearchElement);
			HomePage.enter_SearchBarTextBox(SearchElement);

			HomePage.click_SearchBarButton();

			String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
					PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

			if (Boolean.valueOf(isListViewPresent)) {

				PLPProductListingPage.click_GridView();
			}
			Thread.sleep(3000);
			boolean resultGridFound1 = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(strSearchItemSection));

			boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strSearchItemSection, 10);

			System.out.println("resultGridFound => " + resultGridFound);
			System.out.println("resultGridFound2 => " + resultGridFound1);

			boolean isOutOfStockItemPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strSearchItemGrid + "[1]"
									+ PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"),
							1);

			if (resultGridFound && !isOutOfStockItemPresent) {

				break looplbl;

			}

		}
		// CommonMethods.handleFeedBackSurveyPopup_New();

		// SearchResultPage.click_SearchedItemName(1);
		Thread.sleep(1000);
		// Reporter.log("The Product clicked=> " + strProduct);

		return SearchElement;
	}

	public static  Map<String, List<String>> multipleItemsAddToCart(String ItemList, int maxProductSearch,
			int inputItemQty, String strTestCase, ArrayList<String> subTCList, SoftAssert objSA, String strDiscountType)
			throws Throwable {

		Reporter.log("Adding Item(s) into cart...");
		System.out.println("Adding Item(s) into cart...");

		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		int intListLength = 0;
		String criteria = null;

		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();

		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strSearchItemName = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath");
		String strSearchItemKey = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemKeyXpath");
		String strSearchItemPricePre = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemPricePre");
		String strSearchItemPricePost = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.SearchItemPricePost");
		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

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

			CommonMethods.handleFeedBackSurveyPopup_New();

			Reporter.log(nItemCount + ".Searching and adding Item =======================START> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);

			List<WebElement> qallItemResults = null;
			boolean resultGridFound1 = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(strSearchItemSection));

			boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strSearchItemSection, 10);

			System.out.println("resultGridFound => " + resultGridFound);
			System.out.println("resultGridFound2 => " + resultGridFound1);

			boolean isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);

			if (resultGridFound && !isOutOfStockItemPresent) {
				foundItemList = foundItemList + "," + SearchElement;
				qallItemResults = getInstance().getDriver().findElements(By.xpath(strSearchItemGrid));

				System.out.println("qallItemResults => " + qallItemResults.size());

				String strItemName = null;
				String strItemKey = null;
				String itemPrice = null;
				String itemPriceOnAddedCart = null;
				String strQty, strQtyOnAddedCart = null;
				int nItemsCount = 0;
				int i = 1;

				for (WebElement trElement : qallItemResults) {

					String strPackagedPrice = "";
					int strPackagedQty = 0;
					String strItemGrid = strSearchItemGrid + "[" + i + "]";
					boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(strItemGrid + strSearchItemName));

					// **In demand information label
					// isItemNameExist =
					// CommonMethods.isElementPresent(getInstance().getDriver(),
					// By.xpath(
					// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));
					System.out.println("isItemNameExist => " + isItemNameExist);

					if (isItemNameExist) {
						strItemName = trElement.findElement(By.xpath(strItemGrid + strSearchItemName)).getText();

						strItemKey = trElement.findElement(By.xpath(strItemGrid + strSearchItemKey)).getText();

						System.out.println("strItemName => " + strItemName);
						System.out.println("strItemKey => " + strItemKey);

						String[] bits = strItemKey.split(":");

						strItemKey = bits[bits.length - 1].toString().trim();
						try {
							String strPrice = trElement.findElement(By.xpath("(" + strSearchItemSection
									+ strSearchItemPricePre + ")[" + i + "]" + strSearchItemPricePost)).getText();

							itemPrice = String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));

						} catch (Exception e) {
							System.out.println("Item price is see price in cart");
						}

						SearchResultPage.click_SearchedItemName(i);

						Thread.sleep(500);

						// CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
						// By.xpath(
						// "//*[@class='flexDisplay priceSection' or
						// @class='flexDisplay priceSection
						// miniQty']//*[@class='MuiListItem-root
						// MuiListItem-gutters']//*[@class='MuiListItemText-root
						// selectBoxText']/span"),
						// 2);

						CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")),
								2);

						// strQty = getInstance().getDriver()
						// .findElement(By
						// .xpath("//*[@class='flexDisplay priceSection']
						// //*[@class='MuiListItem-root
						// MuiListItem-gutters']/div[2]/span"))
						// .getText();

						strQty = getInstance().getDriver()
								.findElement(By.xpath(
										PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")))
								.getText();
						if (inputItemQty != 1) {

							ProductDetailsPage.click_QuantityListBox();

							List<WebElement> qty = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
									PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")));

							for (int l = 0; l < qty.size(); l++) {
								CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
										PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")
												+ "[" + l + "]"));
								if (qty.get(l).getText().contains(String.valueOf(inputItemQty))) {
									qty.get(l).click();
									break;
								}
							}
						}

						Reporter.log("Clicking on 'add To Cart' Button...");
						System.out.println("Clicking on 'add To Cart' Button...");

						ProductDetailsPage.click_ProductDetailsAddToCartButton();

						// CommonMethods.handling_OfferActivation_Frame_lowTimeNew();
						// CommonMethods.handleFeedBackSurveyPopup_New();

						// sandy changes
						// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						// "xpath==//*[@class='minicartDetails']/p[2]", 10);
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductQty"), 2);

						boolean isItemPriceVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal"), 10);

						if (!isItemPriceVisible) {
							Reporter.log("Unable  display minicart-> PDP Url----> " + getInstance().getDriver().getCurrentUrl());
						}

						// boolean isItemPriceDispalyed = getInstance().getDriver()
						// .findElement(By.xpath(
						// PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")))
						// .isDisplayed();

						if (isItemPriceVisible) {

							System.out.println("Waiting for Item price to be appeared...");

							strQtyOnAddedCart = ProductDetailsPage.get_MiniCartProductQty().getText();
							strQtyOnAddedCart = String.valueOf(CommonMethods.getNumericDollerAmount(strQtyOnAddedCart));

							itemPriceOnAddedCart = ProductDetailsPage.get_MiniCartSubtotal().getText();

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
							//
							// boolean isYourCartNamePresent =
							// CommonMethods.isElementPresent(getInstance().getDriver(),
							// By.xpath(PropertyLoader.getInstance()
							// .getProperty("SearchResultPage.MiniCart.YourCartXpath")));
							// objSA.assertTrue(isYourCartNamePresent,
							// "'MiniCart'=> Your Cart Name Present");
							//
							// subTCList.add("'MiniCart'=> 'Your Cart' Name
							// Present Status=> " + isYourCartNamePresent);
							//
							// boolean isDeliveryInfoPresent =
							// CommonMethods.isElementPresent(getInstance().getDriver(),
							// By.xpath(PropertyLoader.getInstance()
							// .getProperty("SearchResultPage.MiniCart.DeliveryInformationXpath")));
							// String strDeliveryInfo =
							// SearchResultPage.get_MiniCartDeliveryInfoElement().getText();
							// subTCList
							// .add("'MiniCart'=> Delivery Information Present
							// Status=> " + isDeliveryInfoPresent);
							//
							// Reporter.log("'Mini Cart=>");
							// Reporter.log("Delivery Information => " +
							// strDeliveryInfo);
							// objSA.assertTrue(isDeliveryInfoPresent,
							// "'MiniCart'=> Delivery Information Present");
							// boolean isTaxInfoPresent =
							// CommonMethods.isElementPresent(getInstance().getDriver(),
							// By.xpath(PropertyLoader.getInstance()
							// .getProperty("SearchResultPage.MiniCart.TaxesInformationXpath")));
							// String strTaxInfo =
							// SearchResultPage.get_MiniCartTaxesInfoElement().getText();
							// subTCList.add("Tax Infomation present Status=> "
							// + isTaxInfoPresent);
							//
							// Reporter.log("Tax Information=> " + strTaxInfo);
							// objSA.assertTrue(isTaxInfoPresent, "'MiniCart'=>
							// Tax Infomation present");

							if (strDiscountType.equals("ADDON")) {

								CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
										.getInstance().getProperty("SearchResultPage.MiniCart.ProductCarousel"), 10);
								CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("SearchResultPage.MiniCart.ProductCarousel")));
								boolean isProductCarouselPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("SearchResultPage.MiniCart.ProductCarousel")));
								subTCList.add(
										"'MiniCart'=> Product carousel present Status=> " + isProductCarouselPresent);

								objSA.assertTrue(isProductCarouselPresent, "'MiniCart'=> Product carousel present");
								List<WebElement> productCarouselItemList = CommonMethods
										.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
												.getProperty("SearchResultPage.MiniCart.ProductCarousel.ItemList")));
								CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
										"xpath==" + productCarouselItemList.get(0), 1);
								productCarouselItemList.get(0).click();
							}

							if (strDiscountType == "WARRANTY") {
								String strSubTotalAtMiniCart = SearchResultPage.get_MiniCartSubTotalElement().getText();
								double Subtotal = CommonMethods.getNumericDollerAmount(strSubTotalAtMiniCart);

								SearchResultPage.click_MiniCartWarrantyAddPlanLink();

								CommonMethods
										.waitTillElementIsVisible(getInstance().getDriver(),
												"xpath==" + PropertyLoader.getInstance().getProperty(
														"SearchResultPage.MiniCart.Warranty.AddedWarrantyPlanGrid"),
												50);
								boolean isAddPlanWarrantyGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance().getProperty(
												"SearchResultPage.MiniCart.Warranty.AddedWarrantyPlanGrid")));
								subTCList.add(
										"Warranty Grid Should Be Present Status=> " + isAddPlanWarrantyGridPresent);

								String strWarrantyAmtAtMiniCart = SearchResultPage
										.get_WarrantyAmountElement(Integer.valueOf(strQty)).getText();
								double warrantyAmt = CommonMethods.getNumericDollerAmount(strWarrantyAmtAtMiniCart);
								double calCulatedSubTotal = CommonMethods.getRoundOffNumber(Subtotal + warrantyAmt);

								String strSubTotalAfterWarrantyAdd = SearchResultPage.get_MiniCartSubTotalElement()
										.getText();
								double subTotalAfterWarrantyAdd = CommonMethods.getRoundOffNumber(
										CommonMethods.getNumericDollerAmount(strSubTotalAfterWarrantyAdd));

								boolean isSubtotalSameAfterAddWarranty = String.valueOf(calCulatedSubTotal)
										.equals(String.valueOf(subTotalAfterWarrantyAdd));
								subTCList.add("'Add Warranty'=> 'SubTotal'Should Be Update Status=> "
										+ isSubtotalSameAfterAddWarranty);

								objSA.assertEquals(subTotalAfterWarrantyAdd, calCulatedSubTotal,
										"Compare's=> 'Subtotal' At MiniCart=> On Page=> " + subTotalAfterWarrantyAdd
												+ " With Calulated=> " + calCulatedSubTotal);
								Reporter.log(
										"'Add Warranty Plan'=>'Subtotal' At MiniCart => " + subTotalAfterWarrantyAdd);
								SearchResultPage.click_MiniCartWarrantyRemovePlanLink();
								boolean isWarrantyGridPresentAfterRemoveWarranty = CommonMethods
										.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
												.getProperty("SearchResultPage.MiniCart.Warranty.WarrantyGrid")));
								objSA.assertTrue(!isWarrantyGridPresentAfterRemoveWarranty,
										"'Remove Warranty Plan'=> Warranty Plan Grid Should Not Be Present At Mini Cart");
								String strSubTotalAfterWarrantyRemove = SearchResultPage.get_MiniCartSubTotalElement()
										.getText();
								double subTotalAfterWarrantyRemove = CommonMethods
										.getNumericDollerAmount(strSubTotalAfterWarrantyRemove);
								boolean isSubtotalSameAfterRemoveWarranty = String.valueOf(subTotalAfterWarrantyRemove)
										.equals(String.valueOf(subTotalAfterWarrantyAdd));
								subTCList.add("'Remove Warranty'=> 'SubTotal'Should Be Update Status=> "
										+ !isSubtotalSameAfterRemoveWarranty);

								objSA.assertTrue(!isSubtotalSameAfterRemoveWarranty,
										"'Subtotal'=> 'Without Warranty Plan'=> " + subTotalAfterWarrantyRemove
												+ " & 'With Warranty Plan'=> " + subTotalAfterWarrantyAdd
												+ "Should Not Be Same");

								Reporter.log("'Remove Warranty Plan'=>'Subtotal' At MiniCart => "
										+ subTotalAfterWarrantyRemove);
							}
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

	public static  Map<String, List<String>> multipleItemsAddToCart_V1(String ItemList, int maxProductSearch,
			int inputItemQty, String strTestCase, ArrayList<String> subTCList, SoftAssert objSA, String strDiscountType)
			throws Throwable {

		Reporter.log("Adding Item(s) into cart...");
		System.out.println("Adding Item(s) into cart...");

		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		String[] bits = {};
		int intListLength = 0;
		String criteria = null;

		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();

		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strSearchItemName = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath");
		String strSearchItemKey = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemKeyXpath");
		String strSearchItemPricePre = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemPricePre");
		String strSearchItemPricePost = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.SearchItemPricePost");
		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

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

			CommonMethods.handleFeedBackSurveyPopup_New();

			Reporter.log(nItemCount + ".Searching and adding Item =======================START> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);

			List<WebElement> qallItemResults = null;

			boolean isWeAreSorryMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SorryWeAreNotAbleToFindMsg"),
					1);
			boolean isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);
			
			boolean isDiscontinuedItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.DiscontinuedItemMessage"), 5);
			if (!isWeAreSorryMsgPresent && !isOutOfStockItemPresent && !isDiscontinuedItemPresent) {
				boolean resultGridFound1 = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(strSearchItemSection));

				boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strSearchItemSection, 15);

				System.out.println("resultGridFound => " + resultGridFound);
				System.out.println("resultGridFound2 => " + resultGridFound1);

				// if (resultGridFound && !isOutOfStockItemPresent) {
				// if (resultGridFound) {
				foundItemList = foundItemList + "," + SearchElement;
				// qallItemResults =
				// getInstance().getDriver().findElements(By.xpath(strSearchItemGrid));

				Thread.sleep(2000);
				qallItemResults = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strSearchItemGrid));
				int productListCount = qallItemResults.size();
				System.out.println("productListCount => " + productListCount);
				String strItemName = null;
				String strItemKey = null;
				String itemPrice = null;
				String itemPriceOnAddedCart = null;
				String strQty, strQtyOnAddedCart = null;
				int nItemsCount = 0;
				int i = 1;
				if (productListCount != 0) {
//					if (ConstantMain.Is_QA_Environment) {
//						Assert.assertFalse(productListCount == 1 && resultGridFound,
//								"Search --> " + SearchElement + "'Search result page' displayed");
//					}
					for (WebElement trElement : qallItemResults) {
						int randomProductIndex = CommonMethods.getRandomInt(1, productListCount);
						String strItemGrid = strSearchItemGrid + "[" + randomProductIndex + "]";
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + strItemGrid + strSearchItemName, 5);

						boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(strItemGrid + strSearchItemName));

						// **In demand information label
						// isItemNameExist =
						// CommonMethods.isElementPresent(getInstance().getDriver(),
						// By.xpath(
						// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));

						System.out.println("isItemNameExist => " + isItemNameExist);

						if (isItemNameExist) {
							// strItemName =
							// trElement.findElement(By.xpath(strItemGrid +
							// strSearchItemName)).getText();
							strItemName = SearchResultPage.get_SearchResultPageItemNameElement(strItemGrid).getText();
							// strItemKey =
							// trElement.findElement(By.xpath(strItemGrid +
							// strSearchItemKey)).getText();
							strItemKey = SearchResultPage.get_SearchResultPageItemKeyElement(strItemGrid).getText();
							System.out.println("strItemName => " + strItemName);
							System.out.println("strItemKey => " + strItemKey);

							bits = strItemKey.split(":");

							strItemKey = bits[bits.length - 1].toString().trim();

							try {
								String strPrice = SearchResultPage.get_ItemPrice(strItemGrid).getText();
								// String strPrice = trElement
								// .findElement(By.xpath("(" +
								// strSearchItemSection + strSearchItemPricePre
								// + ")["
								// + randomProductIndex + "]" +
								// strSearchItemPricePost))
								// .getText();

								itemPrice = String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));

							} catch (Exception e) {
								System.out.println("Item price is see price in cart");
							}

							SearchResultPage.click_SearchedItemName(randomProductIndex);
							break;
						}
						// k++;
					}
				}
				// for (WebElement trElement : qallItemResults) {
				//
				// String strPackagedPrice = "";
				// int strPackagedQty = 0;
				// String strItemGrid = strSearchItemGrid + "[" + i + "]";
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==" + strItemGrid + strSearchItemName, 5);
				//
				// boolean isItemNameExist =
				// CommonMethods.isElementPresent(getInstance().getDriver(),
				// By.xpath(strItemGrid + strSearchItemName));
				//
				// /**In demand information label
				// // isItemNameExist =
				// // CommonMethods.isElementPresent(getInstance().getDriver(),
				// // By.xpath(
				// //
				// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));
				// **/
				//
				//
				//
				// System.out.println("isItemNameExist => " + isItemNameExist);
				//
				// if (isItemNameExist) {
				// strItemName = trElement.findElement(By.xpath(strItemGrid +
				// strSearchItemName)).getText();
				//
				// strItemKey = trElement.findElement(By.xpath(strItemGrid +
				// strSearchItemKey)).getText();
				//
				// System.out.println("strItemName => " + strItemName);
				// System.out.println("strItemKey => " + strItemKey);
				//
				// String[] bits = strItemKey.split(":");
				//
				// strItemKey = bits[bits.length - 1].toString().trim();
				//
				// try {
				// String strPrice = trElement.findElement(By.xpath("(" +
				// strSearchItemSection
				// + strSearchItemPricePre + ")[" + i + "]" +
				// strSearchItemPricePost)).getText();
				//
				// itemPrice =
				// String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));
				//
				// } catch (Exception e) {
				// System.out.println("Item price is see price in cart");
				// }
				//
				// SearchResultPage.click_SearchedItemName(i);

				Thread.sleep(1000);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				boolean isPDPAddToCartBtnPresent=CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"), 2);
				if (!resultGridFound && isPDPAddToCartBtnPresent) {
					strItemName = ProductDetailsPage.get_ItemNameElement().getText();

					strItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
					bits = strItemKey.split(":");

					strItemKey = bits[bits.length - 1].toString().trim();

					System.out.println("strItemName => " + strItemName);
					System.out.println("strItemKey => " + strItemKey);
				}
				Thread.sleep(500);

				// CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
				// By.xpath(
				// "//*[@class='flexDisplay priceSection' or
				// @class='flexDisplay priceSection
				// miniQty']//*[@class='MuiListItem-root
				// MuiListItem-gutters']//*[@class='MuiListItemText-root
				// selectBoxText']/span"),
				// 2);

				CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")), 2);

				// strQty = getInstance().getDriver()
				// .findElement(By
				// .xpath("//*[@class='flexDisplay priceSection']
				// //*[@class='MuiListItem-root
				// MuiListItem-gutters']/div[2]/span"))
				// .getText();

				strQty = getInstance().getDriver()
						.findElement(
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")))
						.getText();
				if (inputItemQty != 1) {

					ProductDetailsPage.click_QuantityListBox();

					List<WebElement> qty = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")));

					for (int l = 0; l < qty.size(); l++) {
						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")
										+ "[" + l + "]"));
						if (qty.get(l).getText().contains(String.valueOf(inputItemQty))) {
							qty.get(l).click();
							break;
						}
					}
				}

				Reporter.log("Clicking on 'add To Cart' Button...");
				System.out.println("Clicking on 'add To Cart' Button...");

				ProductDetailsPage.click_ProductDetailsAddToCartButton();

				// CommonMethods.handling_OfferActivation_Frame_lowTimeNew();
				// CommonMethods.handleFeedBackSurveyPopup_New();

				// sandy changes
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==//*[@class='minicartDetails']/p[2]", 10);
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductQty"), 2);

				boolean isItemPriceVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal"), 10);

				if (!isItemPriceVisible) {
					Reporter.log("Unable  display minicart-> PDP Url----> " + getInstance().getDriver().getCurrentUrl());
				}

				// boolean isItemPriceDispalyed = getInstance().getDriver()
				// .findElement(By.xpath(
				// PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")))
				// .isDisplayed();

				if (isItemPriceVisible) {

					System.out.println("Waiting for Item price to be appeared...");

					strQtyOnAddedCart = ProductDetailsPage.get_MiniCartProductQty().getText();
					strQtyOnAddedCart = String.valueOf(CommonMethods.getNumericDollerAmount(strQtyOnAddedCart));

					itemPriceOnAddedCart = ProductDetailsPage.get_MiniCartSubtotal().getText();

					itemPriceOnAddedCart = String.valueOf(CommonMethods.getNumericDollerAmount(itemPriceOnAddedCart));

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

					Reporter.log(
							"' " + nItemCount + " ' " + strItemKey + " get added into Cart => '" + strItemName + "' ");

					Reporter.log("#----------------------------------#");
					Reporter.log("Searching and adding Item ======================= END> " + SearchElement);
					Reporter.log(" ");

					Thread.sleep(1000);
					nItemCount++;
					break;
				} else {
					System.out.println("Around " + nItemCount + " item(s) were added to Cart");
					Reporter.log("Item get added into Cart => '" + strItemKey + "' ");
					Reporter.log(
							"<br> Around '" + nItemCount + "' items where added into 'Shopping Cart' Successfully");

					Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");
					//
					// boolean isYourCartNamePresent =
					// CommonMethods.isElementPresent(getInstance().getDriver(),
					// By.xpath(PropertyLoader.getInstance()
					// .getProperty("SearchResultPage.MiniCart.YourCartXpath")));
					// objSA.assertTrue(isYourCartNamePresent,
					// "'MiniCart'=> Your Cart Name Present");
					//
					// subTCList.add("'MiniCart'=> 'Your Cart' Name
					// Present Status=> " + isYourCartNamePresent);
					//
					// boolean isDeliveryInfoPresent =
					// CommonMethods.isElementPresent(getInstance().getDriver(),
					// By.xpath(PropertyLoader.getInstance()
					// .getProperty("SearchResultPage.MiniCart.DeliveryInformationXpath")));
					// String strDeliveryInfo =
					// SearchResultPage.get_MiniCartDeliveryInfoElement().getText();
					// subTCList
					// .add("'MiniCart'=> Delivery Information Present
					// Status=> " + isDeliveryInfoPresent);
					//
					// Reporter.log("'Mini Cart=>");
					// Reporter.log("Delivery Information => " +
					// strDeliveryInfo);
					// objSA.assertTrue(isDeliveryInfoPresent,
					// "'MiniCart'=> Delivery Information Present");
					// boolean isTaxInfoPresent =
					// CommonMethods.isElementPresent(getInstance().getDriver(),
					// By.xpath(PropertyLoader.getInstance()
					// .getProperty("SearchResultPage.MiniCart.TaxesInformationXpath")));
					// String strTaxInfo =
					// SearchResultPage.get_MiniCartTaxesInfoElement().getText();
					// subTCList.add("Tax Infomation present Status=> "
					// + isTaxInfoPresent);
					//
					// Reporter.log("Tax Information=> " + strTaxInfo);
					// objSA.assertTrue(isTaxInfoPresent, "'MiniCart'=>
					// Tax Infomation present");

					if (strDiscountType.equals("ADDON")) {

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.ProductCarousel"),
								10);
						CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.ProductCarousel")));
						boolean isProductCarouselPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.ProductCarousel")));
						subTCList.add("'MiniCart'=> Product carousel present Status=> " + isProductCarouselPresent);

						objSA.assertTrue(isProductCarouselPresent, "'MiniCart'=> Product carousel present");
						List<WebElement> productCarouselItemList = CommonMethods.getAllElements(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("SearchResultPage.MiniCart.ProductCarousel.ItemList")));
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + productCarouselItemList.get(0), 1);
						productCarouselItemList.get(0).click();
					}

					if (strDiscountType == "WARRANTY") {
						String strSubTotalAtMiniCart = SearchResultPage.get_MiniCartSubTotalElement().getText();
						double Subtotal = CommonMethods.getNumericDollerAmount(strSubTotalAtMiniCart);

						SearchResultPage.click_MiniCartWarrantyAddPlanLink();

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
								.getInstance().getProperty("SearchResultPage.MiniCart.Warranty.AddedWarrantyPlanGrid"),
								50);
						boolean isAddPlanWarrantyGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("SearchResultPage.MiniCart.Warranty.AddedWarrantyPlanGrid")));
						subTCList.add("Warranty Grid Should Be Present Status=> " + isAddPlanWarrantyGridPresent);

						String strWarrantyAmtAtMiniCart = SearchResultPage
								.get_WarrantyAmountElement(Integer.valueOf(strQty)).getText();
						double warrantyAmt = CommonMethods.getNumericDollerAmount(strWarrantyAmtAtMiniCart);
						double calCulatedSubTotal = CommonMethods.getRoundOffNumber(Subtotal + warrantyAmt);

						String strSubTotalAfterWarrantyAdd = SearchResultPage.get_MiniCartSubTotalElement().getText();
						double subTotalAfterWarrantyAdd = CommonMethods
								.getRoundOffNumber(CommonMethods.getNumericDollerAmount(strSubTotalAfterWarrantyAdd));

						boolean isSubtotalSameAfterAddWarranty = String.valueOf(calCulatedSubTotal)
								.equals(String.valueOf(subTotalAfterWarrantyAdd));
						subTCList.add("'Add Warranty'=> 'SubTotal'Should Be Update Status=> "
								+ isSubtotalSameAfterAddWarranty);

						objSA.assertEquals(subTotalAfterWarrantyAdd, calCulatedSubTotal,
								"Compare's=> 'Subtotal' At MiniCart=> On Page=> " + subTotalAfterWarrantyAdd
										+ " With Calulated=> " + calCulatedSubTotal);
						Reporter.log("'Add Warranty Plan'=>'Subtotal' At MiniCart => " + subTotalAfterWarrantyAdd);
						SearchResultPage.click_MiniCartWarrantyRemovePlanLink();
						boolean isWarrantyGridPresentAfterRemoveWarranty = CommonMethods
								.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
										.getProperty("SearchResultPage.MiniCart.Warranty.WarrantyGrid")));
						objSA.assertTrue(!isWarrantyGridPresentAfterRemoveWarranty,
								"'Remove Warranty Plan'=> Warranty Plan Grid Should Not Be Present At Mini Cart");
						String strSubTotalAfterWarrantyRemove = SearchResultPage.get_MiniCartSubTotalElement()
								.getText();
						double subTotalAfterWarrantyRemove = CommonMethods
								.getNumericDollerAmount(strSubTotalAfterWarrantyRemove);
						boolean isSubtotalSameAfterRemoveWarranty = String.valueOf(subTotalAfterWarrantyRemove)
								.equals(String.valueOf(subTotalAfterWarrantyAdd));
						subTCList.add("'Remove Warranty'=> 'SubTotal'Should Be Update Status=> "
								+ !isSubtotalSameAfterRemoveWarranty);

						objSA.assertTrue(!isSubtotalSameAfterRemoveWarranty,
								"'Subtotal'=> 'Without Warranty Plan'=> " + subTotalAfterWarrantyRemove
										+ " & 'With Warranty Plan'=> " + subTotalAfterWarrantyAdd
										+ "Should Not Be Same");

						Reporter.log(
								"'Remove Warranty Plan'=>'Subtotal' At MiniCart => " + subTotalAfterWarrantyRemove);
					}
					SearchResultPage.click_ViewCartCheckOutButton();

					break looplbl;
				}
				// }
				// k++;
				// }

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

	public static void searchFunction(String sTestCaseName) throws Throwable {

		try {
			/** The test case row. */
			int iTestCaseRow;
			// if user is log in then logout that user
			// CommonMethodsFunctional.userLogout(getInstance().getDriver());

			Reporter.log("Step 1: The Browser launched");

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");

			// filePath = "src/test/resources/testdata/GECWeb2.0_TestData.xlsm";

			// log.debug("The File Path and name of the file is" + filePath);

			ExcelUtils.setExcelFile(filePath, "VerifySearchFunction");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantCreateAccounts.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			String strTestcaseType = "";
			String strTestCase = "";
			String strCustomerType = "";

			while (iTestCaseRow >= 1) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantCreateAccounts.Col_TestCaseName);
				strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_CustomerType);
				strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_TestCaseType);

				if (strTestCase.contains(sTestCaseName)) {
					// "OrderPlace_Business_CC_Existing_ShipAddTestCase"

					System.out.println("CustomerType=> " + strCustomerType);
					Reporter.log("CustomerType=> " + strCustomerType);

					searchFunction(iTestCaseRow);
					// Reporter.log(" ");
				}

				iTestCaseRow--;
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();

			//logErrorToReporter();
			//Reporter.log("Failure cause : Unable to place Order");
			// log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	@SuppressWarnings("null")
	public static  void searchFunction(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();
		String searchItem = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult.Col_SearchKey);
		String searchType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult.Col_SearchTypeKey);
		String strExpectedProductName = "";
		String strExpectedProductKey = "";
		String strPDPAttributeValue = "";
		int charCount = 0;
		int fwdSlashCount = 0;
		int secounddashIndex = 0;
		boolean isSearchAttributePresent = false;
		boolean isAttributeValueContainsRange = false;
		System.out.println("The Search String is " + searchItem);

		if (!ConstantMain.Is_CA_Locale) {
			searchItem = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult.Col_SearchKey);
			searchType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult.Col_SearchTypeKey);
			strExpectedProductName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult.Col_ExpectedProductname);
			strExpectedProductKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult.Col_ExpectedProductKey);
		} else {
			searchItem = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult.Col_SearchKey_CA);
			searchType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult.Col_SearchTypeKey);
			strExpectedProductName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult.Col_ExpectedProductname_CA);
			strExpectedProductKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult.Col_ExpectedProductKey_CA);
		}
		if (searchType.equalsIgnoreCase("ByInvalidAlphanumericAndSpecialCharecter")) {
			searchItem = "&*!$#&%^" + CommonMethods.getMixedRandomString(5);

		}

		HomePage.enter_SearchBarTextBox(searchItem);
		switch (searchType) {

		case "ByString":
			System.out.println("searchType=>" + searchType);
			HomePage.click_SearchBarButton();

			// CommonMethods.handleFeedBackSurveyPopup_New();

			VerifyElementsInRow(searchType, searchItem);

			SearchResultPage.click_SearchedItemName(1);

			break;
		case "Autopopulate":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;

		case "ByUpperLimit":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;

		case "ByItemKey":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			Reporter.log("'Search result page'=> verify itemkey=>" + searchItem + " present or not");
			String strProductKey = SearchResultPage.get_SearchResultPageItemKeyElement("").getText();
			strProductKey = CommonMethods
					.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
			objSA.assertTrue(strProductKey.equalsIgnoreCase(searchItem), "Product key-> 'Search result page'-> "
					+ strProductKey + " 'Expected'-> " + strExpectedProductKey + " match");

			break;

		case "ByItemKeyAddToCart":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			List<WebElement> SearchResultPageItemGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList")));

			System.out.println("SearchResultPageItemGridList => " + SearchResultPageItemGridList.size());

			objSA.assertTrue(SearchResultPageItemGridList.size() == 1,
					"Search result page-> Search by itemkey-> " + searchItem + " single search Present");

			String strSearchResultItemKey = SearchResultPage.get_SearchResultPageItemKeyElement(
					PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList")).getText();
			strSearchResultItemKey = CommonMethods
					.getStringTrimmingSpaces(strSearchResultItemKey.substring(strSearchResultItemKey.lastIndexOf(" ")));

			objSA.assertTrue(searchItem.equalsIgnoreCase(strSearchResultItemKey), "Iremkey=> 'Input data'-> "
					+ searchItem + " 'Search result page'-> " + strSearchResultItemKey + " match");

			SearchResultPage.click_SearchResultAddToCartButton("");
			SearchResultPage.click_MiniCartImage();
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + (PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")), 20);
			List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int totalNoofItems = tr_collection_ShoppingCart.size();

			String strViewCartItemKey = ViewCartPage
					.get_ItemkeyElement(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray"))
					.getText();
			objSA.assertTrue(strSearchResultItemKey.equalsIgnoreCase(strViewCartItemKey),
					"Itemkey--> 'search result page'--> " + strSearchResultItemKey + " view cart-> "
							+ strViewCartItemKey + " match");

			break;
		case "ByRandomNumbers":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;

		case "VerifySuggestions":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;
		case "SearchItemAndCategory":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;

		case "ByLegacyNo":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			String strProductName = CommonMethods
					.getStringTrimmingSpaces(SearchResultPage.get_SearchResultPageItemNameElement("").getText());
			strProductKey = SearchResultPage.get_SearchResultPageItemKeyElement("").getText();
			strProductKey = CommonMethods
					.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
			objSA.assertTrue(strProductName.equalsIgnoreCase(strExpectedProductName),
					"Product name-> 'Search result page'-> " + strProductName + " 'Expected'-> "
							+ strExpectedProductName + " match");
			objSA.assertTrue(strProductKey.equalsIgnoreCase(strExpectedProductKey),
					"Product key-> 'Search result page'-> " + strProductKey + " 'Expected'-> " + strExpectedProductKey
							+ " match");
			break;

		case "ByAttribute":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			Thread.sleep(2000);
			List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));

			int randomIndex = CommonMethods.getRandomInt(1, productGridList.size());

			String itemKey = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();

			Reporter.log("Randomely Selected Product ItemKey--> " + itemKey);

			// PLPProductListingPage.get_SearchedItemName(randomIndex).click();

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "["
							+ randomIndex + "]"
							+ PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemName")),
					"SearchedItemName");

			String isSpecificationsTabSelected = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab")),
					PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.SelectAttribute"));

			if (!Boolean.valueOf(isSpecificationsTabSelected)) {
				ProductDetailsPage.click_SpecificationsTab();

			}

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList"), 10);

			List<WebElement> tableRowList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")));

			String strSearchAttributeName = searchItem.substring(0, searchItem.indexOf(" "));
			String strSearchAttributeValue = CommonMethods
					.getStringTrimmingSpaces(searchItem.substring(searchItem.indexOf(" ")));

			for (int j = 1; j <= tableRowList.size(); j++) {

				String strPDPattributeName = ProductDetailsPage.get_AttributeName(j).getText().toLowerCase();

				if (CommonMethods.getStringTrimmingSpaces(strPDPattributeName).contains(strSearchAttributeName)) {
					strPDPAttributeValue = ProductDetailsPage.get_AttributeValue(j).getText();
					strPDPAttributeValue = CommonMethods.getStringTrimmingSpaces(strPDPAttributeValue);
					char[] str = strPDPAttributeValue.toCharArray();
					for (int i = 0; i < strPDPAttributeValue.length(); i++) {

						if (str[i] == '-') {
							charCount++;
							if (charCount == 2) {
								secounddashIndex = i;
							}
						} else if (str[i] == '/') {
							fwdSlashCount++;
						}
					}

					if (fwdSlashCount > 1) {
						strSearchAttributeValue = strSearchAttributeValue.replaceAll("[^0-9]", "");
						String min = strPDPAttributeValue.substring(0, secounddashIndex);
						String max = strPDPAttributeValue.substring(secounddashIndex + 1).replaceAll("[A-Za-z]", "");
						min = CommonMethods.getDecimalFromFraction(min).trim();
						max = CommonMethods.getDecimalFromFraction(max).trim();

						isSearchAttributePresent = Double.valueOf(strSearchAttributeValue) >= Double.valueOf(min)
								&& Double.valueOf(max) <= Double.valueOf(strSearchAttributeValue);
						break;
					} else if (charCount == 1 && fwdSlashCount == 1) {

						strSearchAttributeValue = strSearchAttributeValue.replaceAll("[^0-9]", "");
						strPDPAttributeValue = strPDPAttributeValue.replaceAll("[A-Za-z]", "");
						strPDPAttributeValue = CommonMethods.getDecimalFromFraction(strPDPAttributeValue);
						isSearchAttributePresent = strPDPAttributeValue.equalsIgnoreCase(strSearchAttributeValue);
						break;
					} else if (charCount == 1) {
						strSearchAttributeValue = strSearchAttributeValue.replaceAll("[^0-9]", "");
						String min = strPDPAttributeValue.substring(0, strPDPAttributeValue.indexOf("-"));
						String max = strPDPAttributeValue.substring(strPDPAttributeValue.indexOf("-") + 1)
								.replaceAll("[A-Za-z]", "");
						isSearchAttributePresent = Double.valueOf(strSearchAttributeValue) >= Double.valueOf(min)
								&& Double.valueOf(max) <= Double.valueOf(strSearchAttributeValue);
						break;
					}
					isSearchAttributePresent = strPDPAttributeValue
							.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(strSearchAttributeValue));
					break;
				}

			}

			objSA.assertTrue(isSearchAttributePresent, "Attribute value >>> 'PDP' -> " + strPDPAttributeValue
					+ " 'Search >>> '" + strSearchAttributeValue + " match");

			break;

		case "ByPartNo":
			String strProductPartNumber = "";
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			SearchResultPage.click_SearchedItemName(1);

			String strPDPProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

			// Below commented logic only used for Uat. For production vendor
			// key may be alphanumeric

			// for (int i = 0; i < strPDPProductKey.length(); i++) {
			// boolean isDigitPresent =
			// Character.isDigit(strPDPProductKey.charAt(i));
			// if (isDigitPresent) {
			// strProductPartNumber = strPDPProductKey.substring(i);
			// System.out.println("strProductPartNumber--> " +
			// strProductPartNumber);
			// break;
			//
			// }
			// }

			// objSA.assertTrue(strProductPartNumber.equalsIgnoreCase(searchItem),
			// "PDP>> Search part number-> " + searchItem + " present");

			Reporter.log("PDP>> Verify part number present");
			objSA.assertTrue(strPDPProductKey.contains(searchItem),
					"PDP>> Search part number-> " + searchItem + " present");

			break;

		case "ByMPNNo":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			SearchResultPage.click_SearchedItemName(1);

			String strMpnNumber = ProductDetailsPage.get_MPNNumber().getText();
			strMpnNumber = CommonMethods.getStringTrimmingSpaces(strMpnNumber.substring(strMpnNumber.lastIndexOf(" ")));

			objSA.assertTrue(strMpnNumber.equalsIgnoreCase(searchItem),
					"MPN--> 'Input data'-> " + searchItem + "'PDP'-> " + strMpnNumber + " match");

			break;
		case "ByInvalidAlphanumericAndSpecialCharecter":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection"), 2);

			System.out.println("resultGridFound => " + resultGridFound);

			boolean isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);
			System.out.println("isOutOfStockItemPresent=> " + isOutOfStockItemPresent);
			objSA.assertFalse(resultGridFound || isOutOfStockItemPresent,
					"Search result page--> Search with invalid alphanumeric and special charecter-> product displayed.");

			break;

		case "ByIncompleteProductDescription":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection"), 2);

			System.out.println("resultGridFound => " + resultGridFound);

			isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);
			System.out.println("isOutOfStockItemPresent=> " + isOutOfStockItemPresent);
			objSA.assertFalse(resultGridFound || isOutOfStockItemPresent,
					"Search result page--> Search with incomplete product description -> product displayed.");

			break;

		// case "ByPartNo":
		//
		// System.out.println("searchType=>" + searchType);
		//
		// HomePage.click_SearchBarButton();
		//
		// break;
		}
		objSA.assertAll();
		Reporter.log(" Item(s) Searched / Verified Successfully");

	}

	public static  void searchFunction_N24(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();
		String searchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_SearchKey_PROD_USA);
		String searchType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_SearchTypeKey);
		String strExpectedProductName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_ExpectedProductname_PROD_USA);
		String strExpectedProductKey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_ExpectedProductKey_PROD_USA);
		String strPDPAttributeValue = "";
		String strProductKey = "";
		String strProductName = "";
		String strSearchProductGridXpath = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.SearchItemGrildList");
		String strQtyListBoxXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemQtyListBox");
		String strQtyTextFieldXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemQtyTextBox");
		String strQtyListBoxOptionsXpath = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.SearchItemQtyListBox.QtyList");
		String strViewCartGridXpath = PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray");
		int charCount = 0;
		int fwdSlashCount = 0;
		int secounddashIndex = 0;
		int updatedProductQty = 0;
		boolean isSearchAttributePresent = false;
		boolean isAttributeValueContainsRange = false;
		System.out.println("The Search String is " + searchItem);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			searchItem = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_SearchKey_UAT_USA);

			strExpectedProductName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductname_UAT_USA);
			strExpectedProductKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductKey_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			searchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_UAT_CANADA);

			strExpectedProductName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductname_UAT_CANADA);
			strExpectedProductKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductKey_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			searchItem = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_SearchKey_QA_USA);

			strExpectedProductName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductname_QA_USA);
			strExpectedProductKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductKey_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			searchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_QA_CANADA);

			strExpectedProductName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductname_QA_CANADA);
			strExpectedProductKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductKey_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			searchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_PROD_CANADA);

			strExpectedProductName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductname_PROD_CANADA);
			strExpectedProductKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_ExpectedProductKey_PROD_CANADA);

		}
		if (searchType.equalsIgnoreCase("ByInvalidAlphanumericAndSpecialCharecter")) {
			searchItem = "&*!$#&%^" + CommonMethods.getMixedRandomString(8);

		}

		HomePage.enter_SearchBarTextBox(searchItem);
		switch (searchType) {

		case "ByString":
			System.out.println("searchType=>" + searchType);
			HomePage.click_SearchBarButton();

			// CommonMethods.handleFeedBackSurveyPopup_New();

			VerifyElementsInRow(searchType, searchItem);

			SearchResultPage.click_SearchedItemName(1);

			break;
		case "Autopopulate":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;

		case "ByUpperLimit":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;

		case "ByItemKey":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			// if (!(ConstantMain.Is_QA_Environment)) {

			// Reporter.log("'Search result page'=> verify itemkey=>" +
			// searchItem + " present or not");
			// strProductKey =
			// SearchResultPage.get_SearchResultPageItemKeyElement("").getText();
			// strProductKey = CommonMethods
			// .getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf("
			// ")));
			// objSA.assertTrue(strProductKey.equalsIgnoreCase(searchItem),
			// "Product key-> 'Search result page'-> "
			// + strProductKey + " 'Expected'-> " + strExpectedProductKey + "
			// match");
			// } else {

			/** Search new enhancement change 11Feb2025 **/
			Reporter.log("'Product details page'=> verify itemkey=>" + searchItem + " present or not");

			strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();
			//
			strProductKey = CommonMethods
					.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
			objSA.assertTrue(strProductKey.equalsIgnoreCase(searchItem), "Product key-> 'Product details page'-> "
					+ strProductKey + " 'Expected'-> " + strExpectedProductKey + " match");
			// }
			break;

		case "ByItemKeyAddToCart":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			// if (!(ConstantMain.Is_QA_Environment)) {
			//
			// List<WebElement> SearchResultPageItemGridList =
			// CommonMethods.getAllElements(getInstance().getDriver(),
			// By.xpath(strSearchProductGridXpath));
			//
			// System.out.println("SearchResultPageItemGridList => " +
			// SearchResultPageItemGridList.size());
			//
			// objSA.assertTrue(SearchResultPageItemGridList.size() == 1,
			// "Search result page-> Search by itemkey-> " + searchItem + "
			// single search Present");
			// strProductName =
			// SearchResultPage.get_SearchResultPageItemNameElement(strSearchProductGridXpath)
			// .getText();
			// Reporter.log("Search result page --> product name --> " +
			// strProductName);
			// strProductKey =
			// SearchResultPage.get_SearchResultPageItemKeyElement(strSearchProductGridXpath)
			// .getText();
			// strProductKey = CommonMethods
			// .getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf("
			// ")));
			// Reporter.log("Search result page --> product key --> " +
			// strProductKey);
			//
			// objSA.assertTrue(searchItem.equalsIgnoreCase(strProductKey),
			// "Iremkey=> 'Input data'-> " + searchItem
			// + " 'Search result page'-> " + strProductKey + " match");
			// SearchResultPage.get_SearchResultPageItemQtyElement(strSearchProductGridXpath).click();
			// strQtyTextFieldXpath = strSearchProductGridXpath +
			// strQtyTextFieldXpath;
			// updatedProductQty = CommonMethods.updateProductQty(false, 1,
			// "QtyListBox", strQtyTextFieldXpath,
			// strQtyListBoxOptionsXpath);
			// SearchResultPage.click_SearchResultAddToCartButton(strSearchProductGridXpath);
			// } else {

			/** Search new enhancement change 11Feb2025 **/
			strProductName = ProductDetailsPage.get_ItemNameElement().getText();
			Reporter.log("Product details page --> product name --> " + strProductName);
			strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();
			strProductKey = CommonMethods
					.getStringTrimmingSpaces(strProductKey.substring(strProductKey.indexOf(":") + 1));

			Reporter.log("Product details page  --> product key --> " + strProductKey);

			objSA.assertTrue(searchItem.equalsIgnoreCase(strProductKey),
					"Iremkey=> 'Input data'-> " + searchItem + " 'Product details page'-> " + strProductKey + " match");

			updatedProductQty = ProductDetailsAction.updateProductQty();
			ProductDetailsPage.click_ProductDetailsAddToCartButton();
			// }

			String strMiniCartItemName = ProductDetailsPage.get_MiniCartProductName().getText();
			// strMiniCartItemName = CommonMethods
			// .getStringTrimmingSpaces();
			Reporter.log("Mini cart --> product name --> " + strMiniCartItemName);
			objSA.assertTrue(strProductName.equalsIgnoreCase(strMiniCartItemName),
					"Product name---> Search result page/PDP --> " + strProductName + " Mini cart--> "
							+ strMiniCartItemName + " matches");
			String strMiniCartItemKey = CommonMethods
					.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductKey().getText());

			strMiniCartItemKey = strMiniCartItemKey.substring(strMiniCartItemKey.indexOf('#') + 1);
			Reporter.log("Mini cart --> product key --> " + strMiniCartItemKey);

			objSA.assertTrue(strProductKey.equalsIgnoreCase(strMiniCartItemKey),
					"Product key--->Search result page/PDP --> " + strProductKey + " Mini cart--> " + strMiniCartItemKey
							+ " matches");
			String strMiniCartProductQty = ProductDetailsPage.get_MiniCartProductQty().getText();
			strMiniCartProductQty = String.valueOf(CommonMethods.getNumericValue_NS24(strMiniCartProductQty));
			Reporter.log("Mini cart --> product qty --> " + strMiniCartProductQty);

			// objSA.assertTrue(strProductKey.equalsIgnoreCase(strMiniCartItemKey),
			// "Product key--->Search result page/PDP --> " + strProductKey + "
			// Mini cart--> "
			// + strMiniCartItemKey + " matches");

			objSA.assertTrue(updatedProductQty == Integer.parseInt(strMiniCartProductQty),
					"Product qty --->Search result page/PDP --> " + updatedProductQty + " Mini cart--> "
							+ strMiniCartProductQty + " matches");
			String strMiniCartSubtotal = ProductDetailsPage.get_MiniCartSubtotal().getText();
			strMiniCartSubtotal = String.valueOf(CommonMethods.getNumericDollerAmount(strMiniCartSubtotal));
			Reporter.log("Mini cart --> Subtotal--> " + strMiniCartSubtotal);
			CommonMethods.handleFeedBackSurveyPopup_New();
			SearchResultPage.click_MiniCartImage();

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strViewCartGridXpath, 20);
			List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(By.xpath(strViewCartGridXpath));

			int totalNoofItems = tr_collection_ShoppingCart.size();

			String strViewCartItemName = ViewCartPage.get_ShoppingCartItemName(strViewCartGridXpath).getText();
			Reporter.log("View cart page --> product name --> " + strViewCartItemName);

			objSA.assertTrue(strProductName.equalsIgnoreCase(strViewCartItemName),
					"ItemName--> 'search result page/PDP'--> " + strProductName + " 'view cart'-> "
							+ strViewCartItemName + " match");
			String strViewCartItemKey = ViewCartPage.get_ItemkeyElement(strViewCartGridXpath).getText();
			Reporter.log("View cart page --> product key --> " + strViewCartItemKey);
			objSA.assertTrue(strProductKey.equalsIgnoreCase(strViewCartItemKey),
					"Itemkey--> 'search result page/PDP'--> " + strProductKey + " view cart-> " + strViewCartItemKey
							+ " match");

			String strViewCartItemPrice = ViewCartPage.get_ShoppingCartItemPrice(strViewCartGridXpath).getText();
			strViewCartItemPrice = String.valueOf(CommonMethods.getNumericDollerAmount(strViewCartItemPrice));
			Reporter.log("View cart page --> product price --> " + strViewCartItemPrice);

			break;
		case "ByRandomNumbers":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;

		case "VerifySuggestions":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;
		case "SearchItemAndCategory":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			break;

		case "ByLegacyNo":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();
			// if (!(ConstantMain.Is_QA_Environment)) {
			// strProductName = CommonMethods
			// .getStringTrimmingSpaces(SearchResultPage.get_SearchResultPageItemNameElement("").getText());
			// strProductKey =
			// SearchResultPage.get_SearchResultPageItemKeyElement("").getText();
			// strProductKey = CommonMethods
			// .getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf("
			// ")));
			// } else {
			strProductName = CommonMethods.getStringTrimmingSpaces(ProductDetailsPage.get_ItemNameElement().getText());
			Reporter.log("Product details page --> product name --> " + strProductName);
			strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();
			strProductKey = CommonMethods
					.getStringTrimmingSpaces(strProductKey.substring(strProductKey.indexOf(":") + 1));

			// }
			objSA.assertTrue(strProductName.equalsIgnoreCase(strExpectedProductName),
					"Product name-> 'Search result page'-> " + strProductName + " 'Expected'-> "
							+ strExpectedProductName + " match");
			objSA.assertTrue(strProductKey.equalsIgnoreCase(strExpectedProductKey),
					"Product key-> 'Search result page'-> " + strProductKey + " 'Expected'-> " + strExpectedProductKey
							+ " match");
			break;

		case "ByAttribute":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			Thread.sleep(2000);
			List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));

			int randomIndex = CommonMethods.getRandomInt(1, productGridList.size());

			String itemKey = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();

			Reporter.log("Randomely Selected Product ItemKey--> " + itemKey);

			// PLPProductListingPage.get_SearchedItemName(randomIndex).click();

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "["
							+ randomIndex + "]"
							+ PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemName")),
					"SearchedItemName");

			String isSpecificationsTabSelected = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab")),
					PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.SelectAttribute"));

			if (!Boolean.valueOf(isSpecificationsTabSelected)) {
				ProductDetailsPage.click_SpecificationsTab();

			}

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList"), 10);

			List<WebElement> tableRowList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")));

			String strSearchAttributeName = searchItem.substring(0, searchItem.indexOf(" "));
			String strSearchAttributeValue = CommonMethods
					.getStringTrimmingSpaces(searchItem.substring(searchItem.indexOf(" ")));

			for (int j = 1; j <= tableRowList.size(); j++) {

				String strPDPattributeName = ProductDetailsPage.get_AttributeName(j).getText().toLowerCase();

				if (CommonMethods.getStringTrimmingSpaces(strPDPattributeName).contains(strSearchAttributeName)) {
					strPDPAttributeValue = ProductDetailsPage.get_AttributeValue(j).getText();
					strPDPAttributeValue = CommonMethods.getStringTrimmingSpaces(strPDPAttributeValue);
					char[] str = strPDPAttributeValue.toCharArray();
					for (int i = 0; i < strPDPAttributeValue.length(); i++) {

						if (str[i] == '-') {
							charCount++;
							if (charCount == 2) {
								secounddashIndex = i;
							}
						} else if (str[i] == '/') {
							fwdSlashCount++;
						}
					}

					if (fwdSlashCount > 1) {
						strSearchAttributeValue = strSearchAttributeValue.replaceAll("[^0-9]", "");
						String min = strPDPAttributeValue.substring(0, secounddashIndex);
						String max = strPDPAttributeValue.substring(secounddashIndex + 1).replaceAll("[A-Za-z]", "");
						min = CommonMethods.getDecimalFromFraction(min).trim();
						max = CommonMethods.getDecimalFromFraction(max).trim();

						isSearchAttributePresent = Double.valueOf(strSearchAttributeValue) >= Double.valueOf(min)
								&& Double.valueOf(max) <= Double.valueOf(strSearchAttributeValue);
						break;
					} else if (charCount == 1 && fwdSlashCount == 1) {

						strSearchAttributeValue = strSearchAttributeValue.replaceAll("[^0-9]", "");
						strPDPAttributeValue = strPDPAttributeValue.replaceAll("[A-Za-z]", "");
						strPDPAttributeValue = CommonMethods.getDecimalFromFraction(strPDPAttributeValue);
						isSearchAttributePresent = strPDPAttributeValue.equalsIgnoreCase(strSearchAttributeValue);
						break;
					} else if (charCount == 1) {
						strSearchAttributeValue = strSearchAttributeValue.replaceAll("[^0-9]", "");
						String min = strPDPAttributeValue.substring(0, strPDPAttributeValue.indexOf("-"));
						String max = strPDPAttributeValue.substring(strPDPAttributeValue.indexOf("-") + 1)
								.replaceAll("[A-Za-z]", "");
						isSearchAttributePresent = Double.valueOf(strSearchAttributeValue) >= Double.valueOf(min)
								&& Double.valueOf(max) <= Double.valueOf(strSearchAttributeValue);
						break;
					}
					isSearchAttributePresent = strPDPAttributeValue
							.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(strSearchAttributeValue));
					break;
				}

			}

			objSA.assertTrue(isSearchAttributePresent, "Attribute value >>> 'PDP' -> " + strPDPAttributeValue
					+ " 'Search >>> '" + strSearchAttributeValue + " match");

			break;

		case "ByPartNo":
			String strProductPartNumber = "";
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			SearchResultPage.click_SearchedItemName(1);

			String strPDPProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

			// Below commented logic only used for Uat. For production vendor
			// key may be alphanumeric

			// for (int i = 0; i < strPDPProductKey.length(); i++) {
			// boolean isDigitPresent =
			// Character.isDigit(strPDPProductKey.charAt(i));
			// if (isDigitPresent) {
			// strProductPartNumber = strPDPProductKey.substring(i);
			// System.out.println("strProductPartNumber--> " +
			// strProductPartNumber);
			// break;
			//
			// }
			// }

			// objSA.assertTrue(strProductPartNumber.equalsIgnoreCase(searchItem),
			// "PDP>> Search part number-> " + searchItem + " present");

			Reporter.log("PDP>> Verify part number present");
			objSA.assertTrue(strPDPProductKey.contains(searchItem),
					"PDP>> Search part number-> " + searchItem + " present");

			break;

		case "ByMPNNo":
			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			SearchResultPage.click_SearchedItemName(1);

			String strMpnNumber = ProductDetailsPage.get_MPNNumber().getText();
			strMpnNumber = CommonMethods.getStringTrimmingSpaces(strMpnNumber.substring(strMpnNumber.lastIndexOf(" ")));

			objSA.assertTrue(strMpnNumber.equalsIgnoreCase(searchItem),
					"MPN--> 'Input data'-> " + searchItem + "'PDP'-> " + strMpnNumber + " match");

			break;
		case "ByInvalidAlphanumericAndSpecialCharecter":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection"), 2);

			System.out.println("resultGridFound => " + resultGridFound);

			boolean isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);
			System.out.println("isOutOfStockItemPresent=> " + isOutOfStockItemPresent);
			objSA.assertFalse(resultGridFound || isOutOfStockItemPresent,
					"Search result page--> Search with invalid alphanumeric and special charecter-> product displayed.");

			boolean isWeAreSorryMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SorryWeAreNotAbleToFindMsg"),
					1);
			objSA.assertTrue(isWeAreSorryMsgPresent,
					"Search invalid alephabet and numeric charecter --> We are sorry message displayed.");
			if (isWeAreSorryMsgPresent) {
				String strWeareSorryMsg = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("SearchResultPage.SorryWeAreNotAbleToFindMsg")), "")
						.getText();
				Reporter.log("Message at web --> " + strWeareSorryMsg);

			}
			boolean isRecentlyViewedCarouslePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("SearchResultPage.WeAreSorryMsg.RecentlyViewedProductsCarousle"),
					1);
			if (isRecentlyViewedCarouslePresent) {
				objSA.assertTrue(isRecentlyViewedCarouslePresent,
						"Search invalid alephabet and numeric charecter -->'Recently viewed carousle' present.");

				Reporter.log("Is recently viewed carousle present --> " + isRecentlyViewedCarouslePresent);
			}

			boolean isShopByCategorySectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("SearchResultPage.WeAreSorryMsg.ShopByCategorySection"),
					5);
			objSA.assertTrue(isShopByCategorySectionPresent,
					"Search invalid alephabet and numeric charecter -->'Shop by category' section present.");

			Reporter.log("Is 'Shop by category' section present --> " + isShopByCategorySectionPresent);
			break;

		case "ByIncompleteProductDescription":

			System.out.println("searchType=>" + searchType);

			HomePage.click_SearchBarButton();

			resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection"), 2);

			System.out.println("resultGridFound => " + resultGridFound);

			isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);
			System.out.println("isOutOfStockItemPresent=> " + isOutOfStockItemPresent);
			objSA.assertFalse(resultGridFound || isOutOfStockItemPresent,
					"Search result page--> Search with incomplete product description -> product displayed.");

			break;

		// case "ByPartNo":
		//
		// System.out.println("searchType=>" + searchType);
		//
		// HomePage.click_SearchBarButton();
		//
		// break;
		}
		objSA.assertAll();
		Reporter.log(" Item(s) Searched / Verified Successfully");

	}

	public  static WebElement VerifyElementsInRow(String strFlag, String strSearch) throws Throwable {

		List<WebElement> tr_discription_Lists;
		// WebElement price_Lists;
		WebElement retElement = null;
		String new_ListName = strSearch;

		// tr_discription_Lists =
		// getInstance().getDriver().findElements(By.xpath("//*[@class='info']/a"));
		// System.out.println("No of Elements => " +
		// tr_discription_Lists.size());

		List<WebElement> qallItemResults = null;

		boolean resultGridFound = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection")));

		qallItemResults = getInstance().getDriver().findElements(
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList")));

		System.out.println("qallItemResults => " + qallItemResults.size());

		int row_num, cnt;
		cnt = 0;
		row_num = 1;
		boolean isItemFoundFlag = false;

		for (WebElement trElement : qallItemResults) {
			System.out.println("Element=> " + trElement.getText());
			boolean isItemFindInseachResults = trElement.getText().contains(new_ListName);

			if (isItemFindInseachResults && !isItemFoundFlag) {

				isItemFoundFlag = true;
				Reporter.log("Verified search result by string");
				break;
			} else {
				Reporter.log("search result by string not verified");

				Assert.assertTrue(isItemFindInseachResults, "Search result verified");

			}
			row_num++;
		}
		return retElement;
	}

	// @Override
	// protected ArrayList<String> getPropertyFilesList() {
	// ArrayList<String> propertyFilesList = new ArrayList<String>();
	// propertyFilesList.add("account.properties");
	// propertyFilesList.add("home.properties");
	// propertyFilesList.add("search.properties");
	//
	// return propertyFilesList;
	// }

	public static  ArrayList<String> addMultipleItemsInCart(String ItemList, int maxProductSearch, int inputItemQty)
			throws Throwable {
		Reporter.log("Adding Item(s) into cart...");
		System.out.println("Adding Item(s) into cart...");

		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		int intListLength = 0;
		String criteria = null;

		ArrayList<String> itemKeyListSearchResultpage = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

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

			Reporter.log(nItemCount + ".Searching and adding Item ===START> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection"), 4);

			boolean isSearchResultPageItemSectionFound = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection")));

			System.out.println("isSearchResultPageItemSectionFound => " + isSearchResultPageItemSectionFound);

			if (isSearchResultPageItemSectionFound) {
				foundItemList = foundItemList + "," + SearchElement;

				List<WebElement> SearchResultPageItemGridList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList")));

				System.out.println("SearchResultPageItemTileList => " + SearchResultPageItemGridList.size());

				String strItemNameAtSearchResultpg = null;
				String strItemKeyAtSearchResultpg = null;

				for (int j = 1; j <= SearchResultPageItemGridList.size(); j++) {
					String strItemGridXpath = PropertyLoader.getInstance()
							.getProperty("SearchResultPage.SearchItemGrildList") + "[" + j + "]";
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strItemGridXpath, 2);

					boolean isSearchResultpageItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(strItemGridXpath + PropertyLoader.getInstance()
									.getProperty("SearchResultPage.SearchItemPriceXpath")));

					System.out.println("isSearchResultpageItemNameExist => " + isSearchResultpageItemNameExist);

					if (isSearchResultpageItemNameExist) {
						strItemNameAtSearchResultpg = SearchResultPage
								.get_SearchResultPageItemNameElement(strItemGridXpath).getText();

						strItemKeyAtSearchResultpg = SearchResultPage
								.get_SearchResultPageItemKeyElement(strItemGridXpath).getText();

						System.out.println("strItemNameAtSearchResultpg => " + strItemNameAtSearchResultpg);
						System.out.println("strItemKeyAtSearchResultpg => " + strItemKeyAtSearchResultpg);

						String[] itemKeyArray = strItemKeyAtSearchResultpg.split(":");

						strItemKeyAtSearchResultpg = itemKeyArray[itemKeyArray.length - 1].toString().trim();
						itemKeyListSearchResultpage.add(strItemKeyAtSearchResultpg);

						SearchResultPage.click_SearchedItemName(j);

						CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")),
								1);

						if (inputItemQty != 1) {

							ProductDetailsPage.click_QuantityListBox();

							List<WebElement> qty = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
									PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")));

							for (int l = 0; l < qty.size(); l++) {
								CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
										PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")
												+ "[" + l + "]"));
								if (qty.get(l).getText().contains(String.valueOf(inputItemQty))) {
									qty.get(l).click();
									break;
								}
							}
						}

						Reporter.log("Clicking on 'add To Cart' Button...");
						System.out.println("Clicking on 'add To Cart' Button...");

						ProductDetailsPage.click_ProductDetailsAddToCartButton();
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), PropertyLoader.getInstance()
								.getProperty("SearchResultPage.ViewCart.Continue.Button.Xpath"), 1);

						Thread.sleep(1000);
						// CommonMethods.handleFeedBackSurveyPopup_New();

						if ((nItemCount < maxProductSearch) && (nItemCount > 0)) {
							tempItemFoundFlag = true;

							SearchResultPage.click_AddedCartContinueShoppingButton();

							Reporter.log("' " + nItemCount + " ' " + strItemKeyAtSearchResultpg
									+ " get added into Cart => '" + strItemNameAtSearchResultpg + "' ");

							Reporter.log("#----------------------------------#");
							Reporter.log("Searching and adding Item === END> " + SearchElement);

							nItemCount++;
							break;
						} else {
							System.out.println("Around " + nItemCount + " item(s) were added to Cart");
							Reporter.log("Item get added into Cart => '" + strItemKeyAtSearchResultpg + "' ");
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

		return itemKeyListSearchResultpage;
	}

	public static  Map<String, List<String>> multipleItemsAddToCart(String ItemList, int maxProductSearch,
			int inputItemQty) throws Throwable {
		Reporter.log("Adding Item(s) into cart...");
		System.out.println("Adding Item(s) into cart...");

		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		int intListLength = 0;
		String criteria = null;
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strSearchItemName = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath");
		String strSearchItemKey = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemKeyXpath");
		String strSearchItemPricePre = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemPricePre");
		String strSearchItemPricePost = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.SearchItemPricePost");
		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();
		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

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

			Reporter.log(nItemCount + ".Searching and adding Item =======================START> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);

			// CommonMethods.handleFeedBackSurveyPopup_New();

			List<WebElement> qallItemResults = null;
			boolean resultGridFound1 = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(strSearchItemSection));

			boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strSearchItemSection, 10);

			System.out.println("resultGridFound => " + resultGridFound);
			System.out.println("resultGridFound2 => " + resultGridFound1);

			boolean isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);

			if (resultGridFound && !isOutOfStockItemPresent) {
				foundItemList = foundItemList + "," + SearchElement;
				qallItemResults = getInstance().getDriver()
						.findElements(By.xpath("//*[@class='productViews']//*[@class='productTileContainer']/div"));

				System.out.println("qallItemResults => " + qallItemResults.size());

				String strItemName = null;
				String strItemKey = null;
				String itemPrice = null;
				String itemPriceOnAddedCart = null;
				String strQty, strQtyOnAddedCart = null;
				int nItemsCount = 0;
				int i = 1;

				for (WebElement trElement : qallItemResults) {

					String strPackagedPrice = "";
					int strPackagedQty = 0;
					String strItemGrid = strSearchItemGrid + "[" + i + "]";
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strItemGrid + strSearchItemName, 5);

					boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(strItemGrid + strSearchItemName));

					// **In demand information label
					// isItemNameExist =
					// CommonMethods.isElementPresent(getInstance().getDriver(),
					// By.xpath(
					// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));

					System.out.println("isItemNameExist => " + isItemNameExist);

					if (isItemNameExist) {
						strItemName = trElement.findElement(By.xpath(strItemGrid + strSearchItemName)).getText();

						strItemKey = trElement.findElement(By.xpath(strItemGrid + strSearchItemKey)).getText();

						System.out.println("strItemName => " + strItemName);
						System.out.println("strItemKey => " + strItemKey);

						String[] bits = strItemKey.split(":");

						strItemKey = bits[bits.length - 1].toString().trim();

						try {
							String strPrice = trElement.findElement(By.xpath("(" + strSearchItemSection
									+ strSearchItemPricePre + ")[" + i + "]" + strSearchItemPricePost)).getText();
							// (//*[@class='productViews']//*[@class='productTileContainer']//*[@class='price'])[1]//*[@class='MuiTypography-root
							// MuiTypography-caption']

							itemPrice = String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));
						} catch (Exception e) {
							System.out.println("Item price is see price in cart");
						}

						SearchResultPage.click_SearchedItemName(i);
						Thread.sleep(1000);

						CommonMethods.waitForPageLoaded(getInstance().getDriver());
						CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")),
								2);

						strQty = getInstance().getDriver()
								.findElement(By.xpath(
										PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")))
								.getText();
						if (inputItemQty != 1) {

							ProductDetailsPage.click_QuantityListBox();

							List<WebElement> qty = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
									PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")));

							for (int l = 0; l < qty.size(); l++) {
								CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
										PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")
												+ "[" + l + "]"));
								if (qty.get(l).getText().contains(String.valueOf(inputItemQty))) {
									qty.get(l).click();
									break;
								}
							}
						}
						Reporter.log("Clicking on 'add To Cart' Button...");
						System.out.println("Clicking on 'add To Cart' Button...");

						ProductDetailsPage.click_ProductDetailsAddToCartButton();
						Thread.sleep(1000);

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductQty"), 10);

						boolean isItemPriceVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal"), 10);

						if (!isItemPriceVisible) {
							Reporter.log("Unable  display minicart-> PDP Url----> " + getInstance().getDriver().getCurrentUrl());
						}
						// boolean isItemPriceDispalyed = getInstance().getDriver()
						// .findElement(By.xpath(
						// PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")))
						// .isDisplayed();

						if (isItemPriceVisible) {

							System.out.println("Waiting for Item price to be appeared...");

							strQtyOnAddedCart = ProductDetailsPage.get_MiniCartProductQty().getText();
							strQtyOnAddedCart = String.valueOf(CommonMethods.getNumericDollerAmount(strQtyOnAddedCart));

							itemPriceOnAddedCart = ProductDetailsPage.get_MiniCartSubtotal().getText();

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

	public static Map<String, List<String>> multipleItemsAddToCart_V1(String ItemList, int maxProductSearch,
			int inputItemQty) throws Throwable {
		Reporter.log("Adding Item(s) into cart...");
		System.out.println("Adding Item(s) into cart...");

		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		String[] bits = {};
		int intListLength = 0;
		String criteria = null;
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strSearchItemName = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath");
		String strSearchItemKey = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemKeyXpath");
		String strSearchItemPricePre = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemPricePre");
		String strSearchItemPricePost = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.SearchItemPricePost");
		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();
		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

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

			CommonMethods.handleFeedBackSurveyPopup_New();

			Reporter.log(nItemCount + ".Searching and adding Item =======================START> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);

			List<WebElement> qallItemResults = null;

			boolean isWeAreSorryMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SorryWeAreNotAbleToFindMsg"),
					1);
			boolean isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);
			
			boolean isDiscontinuedItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.DiscontinuedItemMessage"), 5);
			if (!isWeAreSorryMsgPresent && !isOutOfStockItemPresent && !isDiscontinuedItemPresent) {
				boolean resultGridFound1 = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(strSearchItemSection));

				boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strSearchItemSection, 15);

				System.out.println("resultGridFound => " + resultGridFound);
				System.out.println("resultGridFound2 => " + resultGridFound1);

				// if (resultGridFound && !isOutOfStockItemPresent) {
				// if (resultGridFound) {
				foundItemList = foundItemList + "," + SearchElement;
				// qallItemResults =
				// getInstance().getDriver().findElements(By.xpath(strSearchItemGrid));

				Thread.sleep(2000);
				qallItemResults = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strSearchItemGrid));
				int productListCount = qallItemResults.size();
				System.out.println("productListCount => " + productListCount);
				String strItemName = null;
				String strItemKey = null;
				String itemPrice = null;
				String itemPriceOnAddedCart = null;
				String strQty, strQtyOnAddedCart = null;
				int nItemsCount = 0;
				int i = 1;
				if (productListCount != 0) {
//					if (ConstantMain.Is_QA_Environment) {
//						Assert.assertFalse(productListCount == 1 && resultGridFound,
//								"Search --> " + SearchElement + "'Search result page' displayed");
//					}

					for (WebElement trElement : qallItemResults) {
						int randomProductIndex = CommonMethods.getRandomInt(1, productListCount);
						String strItemGrid = strSearchItemGrid + "[" + randomProductIndex + "]";
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + strItemGrid + strSearchItemName, 5);

						boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(strItemGrid + strSearchItemName));

						// **In demand information label
						// isItemNameExist =
						// CommonMethods.isElementPresent(getInstance().getDriver(),
						// By.xpath(
						// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));

						System.out.println("isItemNameExist => " + isItemNameExist);

						if (isItemNameExist) {
							// strItemName =
							// trElement.findElement(By.xpath(strItemGrid +
							// strSearchItemName)).getText();
							strItemName = SearchResultPage.get_SearchResultPageItemNameElement(strItemGrid).getText();
							// strItemKey =
							// trElement.findElement(By.xpath(strItemGrid +
							// strSearchItemKey)).getText();
							strItemKey = SearchResultPage.get_SearchResultPageItemNameElement(strItemGrid).getText();
							System.out.println("strItemName => " + strItemName);
							System.out.println("strItemKey => " + strItemKey);

							bits = strItemKey.split(":");

							strItemKey = bits[bits.length - 1].toString().trim();

							try {
								String strPrice = SearchResultPage.get_ItemPrice(strItemGrid).getText();
								// String strPrice = trElement
								// .findElement(By.xpath("(" +
								// strSearchItemSection + strSearchItemPricePre
								// + ")["
								// + randomProductIndex + "]" +
								// strSearchItemPricePost))
								// .getText();

								itemPrice = String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));

							} catch (Exception e) {
								System.out.println("Item price is see price in cart");
								continue looplbl;
							}

							SearchResultPage.click_SearchedItemName(randomProductIndex);
							break;
						}
						// k++;
					}
				}
				// for (WebElement trElement : qallItemResults) {
				//
				// String strPackagedPrice = "";
				// int strPackagedQty = 0;
				// String strItemGrid = strSearchItemGrid + "[" + i + "]";
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==" + strItemGrid + strSearchItemName, 5);
				//
				// boolean isItemNameExist =
				// CommonMethods.isElementPresent(getInstance().getDriver(),
				// By.xpath(strItemGrid + strSearchItemName));
				//
				// /**In demand information label
				// // isItemNameExist =
				// // CommonMethods.isElementPresent(getInstance().getDriver(),
				// // By.xpath(
				// //
				// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));
				// **/
				//
				//
				//
				// System.out.println("isItemNameExist => " + isItemNameExist);
				//
				// if (isItemNameExist) {
				// strItemName = trElement.findElement(By.xpath(strItemGrid +
				// strSearchItemName)).getText();
				//
				// strItemKey = trElement.findElement(By.xpath(strItemGrid +
				// strSearchItemKey)).getText();
				//
				// System.out.println("strItemName => " + strItemName);
				// System.out.println("strItemKey => " + strItemKey);
				//
				// String[] bits = strItemKey.split(":");
				//
				// strItemKey = bits[bits.length - 1].toString().trim();
				//
				// try {
				// String strPrice = trElement.findElement(By.xpath("(" +
				// strSearchItemSection
				// + strSearchItemPricePre + ")[" + i + "]" +
				// strSearchItemPricePost)).getText();
				//
				// itemPrice =
				// String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));
				//
				// } catch (Exception e) {
				// System.out.println("Item price is see price in cart");
				// }
				//
				// SearchResultPage.click_SearchedItemName(i);

				Thread.sleep(1000);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				boolean isPDPAddToCartBtnPresent=CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"), 2);

				//if (!resultGridFound && isPDPAddToCartBtnPresent ) {
					
					if (isPDPAddToCartBtnPresent ) {
					strItemName = ProductDetailsPage.get_ItemNameElement().getText();

					strItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
					bits = strItemKey.split(":");

					strItemKey = bits[bits.length - 1].toString().trim();

					System.out.println("strItemName => " + strItemName);
					System.out.println("strItemKey => " + strItemKey);
			
				CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")), 2);

				strQty =getInstance().getDriver()
						.findElement(
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")))
						.getText();
				if (inputItemQty != 1) {

					ProductDetailsPage.click_QuantityListBox();

					List<WebElement> qty = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")));

					for (int l = 0; l < qty.size(); l++) {
						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")
										+ "[" + l + "]"));
						if (qty.get(l).getText().contains(String.valueOf(inputItemQty))) {
							qty.get(l).click();
							break;
						}
					}
				}
				Reporter.log("Clicking on 'add To Cart' Button...");
				System.out.println("Clicking on 'add To Cart' Button...");

				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				Thread.sleep(1000);

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductQty"), 10);

				boolean isItemPriceVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal"), 10);

				if (!isItemPriceVisible) {
					Reporter.log("Unable  display minicart-> PDP Url----> " + getInstance().getDriver().getCurrentUrl());
				}
				// boolean isItemPriceDispalyed = getInstance().getDriver()
				// .findElement(By.xpath(
				// PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")))
				// .isDisplayed();

				if (isItemPriceVisible) {

					System.out.println("Waiting for Item price to be appeared...");

					strQtyOnAddedCart = ProductDetailsPage.get_MiniCartProductQty().getText();
					strQtyOnAddedCart = String.valueOf(CommonMethods.getNumericDollerAmount(strQtyOnAddedCart));

					itemPriceOnAddedCart = ProductDetailsPage.get_MiniCartSubtotal().getText();

					itemPriceOnAddedCart = String.valueOf(CommonMethods.getNumericDollerAmount(itemPriceOnAddedCart));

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

					Reporter.log(
							"' " + nItemCount + " ' " + strItemKey + " get added into Cart => '" + strItemName + "' ");

					Reporter.log("#----------------------------------#");
					Reporter.log("Searching and adding Item ======================= END> " + SearchElement);
					Reporter.log(" ");

					Thread.sleep(1000);
					nItemCount++;
					// break;
				} else {
					System.out.println("Around " + nItemCount + " item(s) were added to Cart");
					Reporter.log("Item get added into Cart => '" + strItemKey + "' ");
					Reporter.log(
							"<br> Around '" + nItemCount + "' items where added into 'Shopping Cart' Successfully");

					Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");

					SearchResultPage.click_ViewCartCheckOutButton();

					break looplbl;
				}

				// k++;
				// }

				// }
				}} else {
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

	public static  Map<String, List<String>> multipleItemsAddToCart(String ItemList, int maxProductSearch,
			int inputItemQty, String strTestCase, ArrayList<String> subTCList, SoftAssert objSA) throws Throwable {
		boolean isTCContainsAutoReorder = strTestCase.toLowerCase().contains("AutoReorder".toLowerCase());
		boolean isTCContainsWarranty = strTestCase.toLowerCase().contains("Warranty".toLowerCase());
		Reporter.log("Adding Item(s) into cart...");
		System.out.println("Adding Item(s) into cart...");
		boolean isProductSubscriptionSucessMsgPresent = false;
		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		int intListLength = 0;
		String criteria = null;
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strSearchItemName = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath");
		String strSearchItemKey = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemKeyXpath");
		String strSearchItemPricePre = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemPricePre");
		String strSearchItemPricePost = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.SearchItemPricePost");
		String randomFrequencyName = "";

		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();
		ArrayList<String> frequencyList = new ArrayList<String>();

		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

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

			Reporter.log(nItemCount + ".Searching and adding Item =======================START> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);

			// CommonMethods.handleFeedBackSurveyPopup_New();

			List<WebElement> qallItemResults = null;
			boolean resultGridFound1 = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(strSearchItemSection));

			boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strSearchItemSection, 10);

			System.out.println("resultGridFound => " + resultGridFound);
			System.out.println("resultGridFound2 => " + resultGridFound1);

			boolean isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);

			if (resultGridFound && !isOutOfStockItemPresent) {
				foundItemList = foundItemList + "," + SearchElement;
				qallItemResults = getInstance().getDriver()
						.findElements(By.xpath("//*[@class='productViews']//*[@class='productTileContainer']/div"));

				System.out.println("qallItemResults => " + qallItemResults.size());

				String strItemName = null;
				String strItemKey = null;
				String itemPrice = null;
				String itemPriceOnAddedCart = null;
				String strQty, strQtyOnAddedCart = null;
				int nItemsCount = 0;
				int i = 1;

				for (WebElement trElement : qallItemResults) {

					String strPackagedPrice = "";
					int strPackagedQty = 0;
					String strItemGrid = strSearchItemGrid + "[" + i + "]";
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strItemGrid + strSearchItemName, 5);

					boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(strItemGrid + strSearchItemName));

					// **In demand information label
					// isItemNameExist =
					// CommonMethods.isElementPresent(getInstance().getDriver(),
					// By.xpath(
					// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));

					System.out.println("isItemNameExist => " + isItemNameExist);

					if (isItemNameExist) {
						strItemName = trElement.findElement(By.xpath(strItemGrid + strSearchItemName)).getText();

						strItemKey = trElement.findElement(By.xpath(strItemGrid + strSearchItemKey)).getText();

						System.out.println("strItemName => " + strItemName);
						System.out.println("strItemKey => " + strItemKey);

						String[] bits = strItemKey.split(":");

						strItemKey = bits[bits.length - 1].toString().trim();

						try {
							String strPrice = trElement.findElement(By.xpath("(" + strSearchItemSection
									+ strSearchItemPricePre + ")[" + i + "]" + strSearchItemPricePost)).getText();
							// (//*[@class='productViews']//*[@class='productTileContainer']//*[@class='price'])[1]//*[@class='MuiTypography-root
							// MuiTypography-caption']

							itemPrice = String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));
						} catch (Exception e) {
							System.out.println("Item price is see price in cart");
						}

						SearchResultPage.click_SearchedItemName(i);

						Thread.sleep(500);

						CommonMethods.waitForPageLoaded(getInstance().getDriver());

						CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")),
								10);

						strQty = getInstance().getDriver()
								.findElement(By.xpath(
										PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")))
								.getText();

						// CommonMethods.handleFeedBackSurveyPopup_New();

						if (inputItemQty != 1) {

							ProductDetailsPage.click_QuantityListBox();

							List<WebElement> qty = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
									PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")));

							for (int l = 0; l < qty.size(); l++) {
								CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
										PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")
												+ "[" + l + "]"));
								if (qty.get(l).getText().contains(String.valueOf(inputItemQty))) {
									qty.get(l).click();
									break;
								}
							}
						}

						Reporter.log("Clicking on 'add To Cart' Button...");
						System.out.println("Clicking on 'add To Cart' Button...");

						boolean isAutoReorderButtonPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton")));

						if (isAutoReorderButtonPresent && isTCContainsAutoReorder) {

							ProductDetailsPage.click_SeeMoreDetailsLink();
							boolean isUserNavigateToProductDescriptionSection = Boolean
									.valueOf(CommonMethods.getAttributeValue(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance()
													.getProperty("ProductDetailsPage.ProductDescriptionTab")),
											"aria-selected"));

							objSA.assertTrue(isUserNavigateToProductDescriptionSection,
									"PDP --> Click on 'see more details' link user navigate to 'product description' section");
							subTCList.add(
									"PDP --> Click on 'see more details' link user navigate to 'product description' section Status=> "
											+ isUserNavigateToProductDescriptionSection);

							boolean isFrequencyChange = false;
							CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
									PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton")));
							ProductDetailsPage.click_AutoReorderButton();
							CommonMethods
									.waitTillElementIsVisible(getInstance().getDriver(),
											"xpath==" + PropertyLoader.getInstance()
													.getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderGrid"),
											2);

							boolean isAutoReorderModelPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderGrid")));
							subTCList
									.add("'Auto Reorder Model'Should Be Present Status=> " + isAutoReorderModelPresent);

							objSA.assertTrue(isAutoReorderModelPresent, "'Auto Reorder Model' Should Be Present");
							Thread.sleep(2000);
							CommonMethods
									.waitTillElementIsVisible(getInstance().getDriver(),
											"xpath==" + PropertyLoader.getInstance().getProperty(
													"ProductDetailsPage.AutoReorderModel.AutoReorderModelProductImage"),
											10);
							boolean isAutoReorderModelProductImagePresent = CommonMethods.isElementPresent(
									getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
											"ProductDetailsPage.AutoReorderModel.AutoReorderModelProductImage")));
							subTCList.add("'Auto Reorder Model=> Product Image' Should Be Present Status=> "
									+ isAutoReorderModelProductImagePresent);

							objSA.assertTrue(isAutoReorderModelProductImagePresent,
									"'Auto Reorder Model=> Product Image' Should Be Present");

							boolean isAutoReorderModelProductNamePresent = CommonMethods.isElementPresent(
									getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
											"ProductDetailsPage.AutoReorderModel.AutoReorderModelProductName")));
							subTCList.add("'Auto Reorder Model=> Product Name' Should Be Present Status=> "
									+ isAutoReorderModelProductNamePresent);

							objSA.assertTrue(isAutoReorderModelProductNamePresent,
									"'Auto Reorder Model=> Product Name' Should Be Present");

							boolean isAutoReorderModelProductQuantityPresent = CommonMethods.isElementPresent(
									getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
											"ProductDetailsPage.AutoReorderModel.AutoReorderModelProductQty")));

							subTCList.add("'Auto Reorder Model=> Product Quantity' Should Be Present Status=> "
									+ isAutoReorderModelProductQuantityPresent);

							objSA.assertTrue(isAutoReorderModelProductQuantityPresent,
									"'Auto Reorder Model=> Product Image' Should Be Present");

							boolean isAutoReorderFrequencyGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("ProductDetailsPage.AutoReorderModel.FrequencyGrid")));
							subTCList.add("'Auto Reorder Model=> Frequency Grid' Should Be Present Status=> "
									+ isAutoReorderFrequencyGridPresent);

							objSA.assertTrue(isAutoReorderFrequencyGridPresent,
									"'Auto Reorder Model=> Frequency Grid' Should Be Present");
							ProductDetailsPage.click_FrequencyField();

							boolean isFrequencyListPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("ProductDetailsPage.AutoReorderModel.FrequencyListGrid")));
							subTCList.add("'Auto Reorder Model=> Frequency List' Should Be Present Status=> "
									+ isFrequencyListPresent);

							objSA.assertTrue(isFrequencyListPresent,
									"'Auto Reorder Model=> Frequency List' Should Be Present");

							List<WebElement> autoReorderFrequencyList = CommonMethods.getAllElements(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("ProductDetailsPage.AutoReorderModel.FrequencyList")));
							int randumFrequnencyIndex = CommonMethods.getRandomInt(1,
									(autoReorderFrequencyList.size() - 1));
							for (int l = 1; l < autoReorderFrequencyList.size(); l++) {

								randomFrequencyName = autoReorderFrequencyList.get(randumFrequnencyIndex).getText();

								if (autoReorderFrequencyList.get(l).getText().equals(randomFrequencyName)) {

									autoReorderFrequencyList.get(l).click();

									Reporter.log(
											"'PDP Auto Reorder Model'=> Frequency Change to " + randomFrequencyName);
									isFrequencyChange = true;

									break;
								}

							}
							frequencyList.add(randomFrequencyName);

							subTCList.add("'PDP Auto Reorder Model'=> Frequency Should Be Change Status=> "
									+ isFrequencyChange);

							boolean isDisclamerMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("ProductDetailsPage.AutoReorderModel.DisclamerMsg")));
							subTCList.add("'PDP Auto Reorder Model'=> 'Disclamer Message' should be present Status=> "
									+ isDisclamerMsgPresent);

							objSA.assertTrue(isDisclamerMsgPresent,
									"'PDP Auto Reorder Model'=> 'Disclamer Message' should be present");

							ProductDetailsPage.click_CreateSubsription();
							if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
									.getInstance().getProperty("MiniCart.ProductSubscriptionSucessMessage"), 20)) {

								isProductSubscriptionSucessMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("MiniCart.ProductSubscriptionSucessMessage")));

							} else {

								isProductSubscriptionSucessMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("MiniCart.ProductSubscriptionSucessMessageNew")));
							}

							subTCList
									.add("'MiniCart'=> Product Subscription Success Message Should Be Present Status=> "
											+ isProductSubscriptionSucessMsgPresent);

							objSA.assertTrue(isProductSubscriptionSucessMsgPresent,
									"'MiniCart'=> Product Subscription Success Message Should Be Present");

						} else {
							ProductDetailsPage.click_ProductDetailsAddToCartButton();
						}

						// CommonMethods.handleFeedBackSurveyPopup_New();

						// sandy changes
						// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						// "xpath==//*[@class='minicartDetails']/p[2]", 10);

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductQty"), 10);

						boolean isItemPriceVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
								+ PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal"), 10);

						if (!isItemPriceVisible) {
							Reporter.log("Unable  display minicart-> PDP Url----> " + getInstance().getDriver().getCurrentUrl());
						}
						// boolean isItemPriceDispalyed = getInstance().getDriver()
						// .findElement(By.xpath(
						// PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")))
						// .isDisplayed();

						if (isItemPriceVisible) {

							System.out.println("Waiting for Item price to be appeared...");

							strQtyOnAddedCart = ProductDetailsPage.get_MiniCartProductQty().getText();
							strQtyOnAddedCart = String.valueOf(CommonMethods.getNumericDollerAmount(strQtyOnAddedCart));

							itemPriceOnAddedCart = ProductDetailsPage.get_MiniCartSubtotal().getText();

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
							if (isItemPriceVisible) {
								System.out.println("Around " + nItemCount + " item(s) were added to Cart");
								Reporter.log("Item get added into Cart => '" + strItemKey + "' ");
								Reporter.log("<br> Around '" + nItemCount
										+ "' items where added into 'Shopping Cart' Successfully");

								Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");

								boolean isYourCartNamePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("SearchResultPage.MiniCart.YourCartXpath")));
								objSA.assertTrue(isYourCartNamePresent, "'MiniCart'=> Your Cart Name Present");

								subTCList.add("'MiniCart'=> 'Your Cart' Name Present Status=> "
										+ String.valueOf(isYourCartNamePresent));

								boolean isDeliveryInfoPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("SearchResultPage.MiniCart.DeliveryInformationXpath")));
								String strDeliveryInfo = SearchResultPage.get_MiniCartDeliveryInfoElement().getText();
								subTCList.add(
										"'MiniCart'=> Delivery Information Present Status=> " + isDeliveryInfoPresent);

								Reporter.log("'Mini Cart=>");
								Reporter.log("Delivery Information => " + strDeliveryInfo);
								objSA.assertTrue(isDeliveryInfoPresent, "'MiniCart'=> Delivery Information Present");
								boolean isTaxInfoPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("SearchResultPage.MiniCart.TaxesInformationXpath")));
								String strTaxInfo = SearchResultPage.get_MiniCartTaxesInfoElement().getText();
								subTCList.add("'MiniCart'=>Tax Infomation present Status=> " + isTaxInfoPresent);

								Reporter.log("Tax Information=> " + strTaxInfo);
								objSA.assertTrue(isTaxInfoPresent, "'MiniCart'=> Tax Infomation present");
							}
							if (isTCContainsWarranty) {
								CommonMethods
										.waitTillMultipleElementIsVisible(getInstance().getDriver(),
												"xpath==" + PropertyLoader.getInstance()
														.getProperty("SearchResultPage.MiniCart.Warranty.WarrantyGrid"),
												2);
								String strSubTotalAtMiniCart = SearchResultPage.get_MiniCartSubTotalElement().getText();
								double Subtotal = CommonMethods.getNumericDollerAmount(strSubTotalAtMiniCart);

								SearchResultPage.click_MiniCartWarrantyAddPlanLink();

								boolean isSingleExtendedWarrantyPlanGridPresent = CommonMethods
										.waitTillMultipleElementIsVisible(getInstance().getDriver(),
												"xpath==" + PropertyLoader.getInstance().getProperty(
														"SearchResultPage.MiniCart.Warranty.ExtendedWarrantyGrid"),
												10);

								subTCList.add(
										"'Add Warranty Plan'=> single extended 'Warranty plan' grid Present Status=> "
												+ isSingleExtendedWarrantyPlanGridPresent);

								String strWarrantyAmtAtMiniCart = SearchResultPage
										.get_WarrantyAmountElement(Integer.valueOf(strQty)).getText();

								double warrantyAmt = CommonMethods.getNumericDollerAmount(strWarrantyAmtAtMiniCart);
								double calCulatedSubTotal = CommonMethods.getRoundOffNumber(Subtotal + warrantyAmt);

								String strSubTotalAfterWarrantyAdd = SearchResultPage.get_MiniCartSubTotalElement()
										.getText();
								double subTotalAfterWarrantyAdd = CommonMethods.getRoundOffNumber(
										CommonMethods.getNumericDollerAmount(strSubTotalAfterWarrantyAdd));

								boolean isSubtotalSameAfterAddWarranty = String.valueOf(calCulatedSubTotal)
										.equals(String.valueOf(subTotalAfterWarrantyAdd));
								subTCList.add("'Add Warranty Plan'=> 'SubTotal' should be Update Status=> "
										+ isSubtotalSameAfterAddWarranty);

								objSA.assertEquals(subTotalAfterWarrantyAdd, calCulatedSubTotal,
										"Compare's=> 'Subtotal' At MiniCart=> On Page=> " + subTotalAfterWarrantyAdd
												+ " With Calulated=> " + calCulatedSubTotal);
								Reporter.log(
										"'Add Warranty Plan'=>'Subtotal' At MiniCart => " + subTotalAfterWarrantyAdd);
								SearchResultPage.click_MiniCartWarrantyRemovePlanLink();
								boolean isWarrantyGridPresentAfterRemoveWarranty = CommonMethods
										.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
												.getProperty("SearchResultPage.MiniCart.Warranty.WarrantyGrid")));
								subTCList.add(
										"'Remove Warranty Plan'=> Warranty plan grid present at Mini Cart  Status=>  "
												+ isWarrantyGridPresentAfterRemoveWarranty);
								objSA.assertTrue(isWarrantyGridPresentAfterRemoveWarranty,
										"'Remove Warranty Plan'=> Warranty plan grid Present at Mini Cart");
								String strSubTotalAfterWarrantyRemove = SearchResultPage.get_MiniCartSubTotalElement()
										.getText();
								double subTotalAfterWarrantyRemove = CommonMethods
										.getNumericDollerAmount(strSubTotalAfterWarrantyRemove);
								boolean isSubtotalSameAfterRemoveWarranty = String.valueOf(subTotalAfterWarrantyRemove)
										.equals(String.valueOf(subTotalAfterWarrantyAdd));
								subTCList.add("'Remove Warranty'=> 'SubTotal'should be update Status=> "
										+ !isSubtotalSameAfterRemoveWarranty);

								objSA.assertTrue(!isSubtotalSameAfterRemoveWarranty,
										"'Subtotal'=> 'Without Warranty Plan'=> " + subTotalAfterWarrantyRemove
												+ " & 'With Warranty Plan'=> " + subTotalAfterWarrantyAdd
												+ "should not be same");

								Reporter.log("'Remove Warranty Plan'=>'Subtotal' At MiniCart => "
										+ subTotalAfterWarrantyRemove);
							}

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
		map.put("frequencyName", frequencyList);
		// Reporter.log("Verifying... Data at Shopping List");
		// verifyItemsAtShoppingCart(itemNameList, priceList, qtyList);
		return map;
	}

	public static Map<String, List<String>> multipleItemsAddToCart_V1(String ItemList, int maxProductSearch,
			int inputItemQty, String strTestCase, ArrayList<String> subTCList, SoftAssert objSA) throws Throwable {
		boolean isTCContainsAutoReorder = strTestCase.toLowerCase().contains("AutoReorder".toLowerCase());
		boolean isTCContainsWarranty = strTestCase.toLowerCase().contains("Warranty".toLowerCase());
		Reporter.log("Adding Item(s) into cart...");
		System.out.println("Adding Item(s) into cart...");
		boolean isProductSubscriptionSucessMsgPresent = false;
		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		String[] bits = {};
		int intListLength = 0;
		String criteria = null;
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strSearchItemName = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath");
		String strSearchItemKey = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemKeyXpath");
		String strSearchItemPricePre = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemPricePre");
		String strSearchItemPricePost = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.SearchItemPricePost");
		String randomFrequencyName = "";

		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();
		ArrayList<String> frequencyList = new ArrayList<String>();

		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);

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

			Reporter.log(nItemCount + ".Searching and adding Item =======================START> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);

			// CommonMethods.handleFeedBackSurveyPopup_New();

			List<WebElement> qallItemResults = null;

			boolean isWeAreSorryMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SorryWeAreNotAbleToFindMsg"),
					1);
			boolean isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"), 1);
			boolean isDiscontinuedItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.DiscontinuedItemMessage"), 5);
			if (!isWeAreSorryMsgPresent && !isOutOfStockItemPresent && !isDiscontinuedItemPresent) {
				boolean resultGridFound1 = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(strSearchItemSection));

				boolean resultGridFound = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strSearchItemSection, 15);

				System.out.println("resultGridFound => " + resultGridFound);
				System.out.println("resultGridFound2 => " + resultGridFound1);

				// if (resultGridFound && !isOutOfStockItemPresent) {
				// if (resultGridFound) {
				foundItemList = foundItemList + "," + SearchElement;
				// qallItemResults =
				// getInstance().getDriver().findElements(By.xpath(strSearchItemGrid));

				Thread.sleep(2000);
				qallItemResults = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strSearchItemGrid));
				int productListCount = qallItemResults.size();
				System.out.println("productListCount => " + productListCount);
				String strItemName = null;
				String strItemKey = null;
				String itemPrice = null;
				String itemPriceOnAddedCart = null;
				String strQty, strQtyOnAddedCart = null;
				int nItemsCount = 0;
				int i = 1;
				if (productListCount != 0) {
//					if (ConstantMain.Is_QA_Environment) {
//						Assert.assertFalse(productListCount == 1 && resultGridFound,
//								"Search --> " + SearchElement + "'Search result page' displayed");
//					}

					for (WebElement trElement : qallItemResults) {
						int randomProductIndex = CommonMethods.getRandomInt(1, productListCount);
						String strItemGrid = strSearchItemGrid + "[" + randomProductIndex + "]";
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + strItemGrid + strSearchItemName, 5);

						boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(strItemGrid + strSearchItemName));

						// **In demand information label
						// isItemNameExist =
						// CommonMethods.isElementPresent(getInstance().getDriver(),
						// By.xpath(
						// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));

						System.out.println("isItemNameExist => " + isItemNameExist);

						if (isItemNameExist) {
							// strItemName =
							// trElement.findElement(By.xpath(strItemGrid +
							// strSearchItemName)).getText();
							strItemName = SearchResultPage.get_SearchResultPageItemNameElement(strItemGrid).getText();
							// strItemKey =
							// trElement.findElement(By.xpath(strItemGrid +
							// strSearchItemKey)).getText();
							strItemKey = SearchResultPage.get_SearchResultPageItemKeyElement(strItemGrid).getText();
							System.out.println("strItemName => " + strItemName);
							System.out.println("strItemKey => " + strItemKey);

							bits = strItemKey.split(":");

							strItemKey = bits[bits.length - 1].toString().trim();

							try {
								String strPrice = SearchResultPage.get_ItemPrice(strItemGrid).getText();
								// String strPrice = trElement
								// .findElement(By.xpath("(" +
								// strSearchItemSection + strSearchItemPricePre
								// + ")["
								// + randomProductIndex + "]" +
								// strSearchItemPricePost))
								// .getText();

								itemPrice = String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));

							} catch (Exception e) {
								System.out.println("Item price is see price in cart");
								continue looplbl;
							}

							SearchResultPage.click_SearchedItemName(randomProductIndex);
							break;
						}
						// k++;
					}
				}
				// for (WebElement trElement : qallItemResults) {
				//
				// String strPackagedPrice = "";
				// int strPackagedQty = 0;
				// String strItemGrid = strSearchItemGrid + "[" + i + "]";
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==" + strItemGrid + strSearchItemName, 5);
				//
				// boolean isItemNameExist =
				// CommonMethods.isElementPresent(getInstance().getDriver(),
				// By.xpath(strItemGrid + strSearchItemName));
				//
				// /**In demand information label
				// // isItemNameExist =
				// // CommonMethods.isElementPresent(getInstance().getDriver(),
				// // By.xpath(
				// //
				// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));
				// **/
				//
				//
				//
				// System.out.println("isItemNameExist => " + isItemNameExist);
				//
				// if (isItemNameExist) {
				// strItemName = trElement.findElement(By.xpath(strItemGrid +
				// strSearchItemName)).getText();
				//
				// strItemKey = trElement.findElement(By.xpath(strItemGrid +
				// strSearchItemKey)).getText();
				//
				// System.out.println("strItemName => " + strItemName);
				// System.out.println("strItemKey => " + strItemKey);
				//
				// String[] bits = strItemKey.split(":");
				//
				// strItemKey = bits[bits.length - 1].toString().trim();
				//
				// try {
				// String strPrice = trElement.findElement(By.xpath("(" +
				// strSearchItemSection
				// + strSearchItemPricePre + ")[" + i + "]" +
				// strSearchItemPricePost)).getText();
				//
				// itemPrice =
				// String.valueOf(CommonMethods.getNumericDollerAmount(strPrice));
				//
				// } catch (Exception e) {
				// System.out.println("Item price is see price in cart");
				// }
				//
				// SearchResultPage.click_SearchedItemName(i);

				Thread.sleep(1000);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				boolean isPDPAddToCartBtnPresent=CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"), 2);

				
				if (!resultGridFound && isPDPAddToCartBtnPresent) {
					strItemName = ProductDetailsPage.get_ItemNameElement().getText();

					strItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
					bits = strItemKey.split(":");

					strItemKey = bits[bits.length - 1].toString().trim();

					System.out.println("strItemName => " + strItemName);
					System.out.println("strItemKey => " + strItemKey);
		

				CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")), 10);

				strQty = getInstance().getDriver()
						.findElement(
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")))
						.getText();

				// CommonMethods.handleFeedBackSurveyPopup_New();

				if (inputItemQty != 1) {

					ProductDetailsPage.click_QuantityListBox();

					List<WebElement> qty = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")));

					for (int l = 0; l < qty.size(); l++) {
						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath")
										+ "[" + l + "]"));
						if (qty.get(l).getText().contains(String.valueOf(inputItemQty))) {
							qty.get(l).click();
							break;
						}
					}
				}

				Reporter.log("Clicking on 'add To Cart' Button...");
				System.out.println("Clicking on 'add To Cart' Button...");

				boolean isAutoReorderButtonPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton")));

				if (isAutoReorderButtonPresent && isTCContainsAutoReorder) {

					ProductDetailsPage.click_SeeMoreDetailsLink();

					boolean isThreeColViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage.ThreeColView"),
							10);
					if (isThreeColViewPresent) {
						boolean isThreeColSeeMoreDetailsLinkPresent = CommonMethods
								.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
										.getProperty("productdetialsPage.ThreeColView.SeeMoreDetailsLink"), 5);

						objSA.assertFalse(isThreeColSeeMoreDetailsLinkPresent,
								"3 Coloum view --> PDP --> Click on 'see more details' link 'product description' section Whole details displayed");
						subTCList.add(
								"3 Coloum view --> PDP --> Click on 'see more details' link 'product description' section Whole details displayed  Status=> "
										+ isThreeColSeeMoreDetailsLinkPresent);
					} else {

						boolean isUserNavigateToProductDescriptionSection = Boolean
								.valueOf(CommonMethods.getAttributeValue(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance()
												.getProperty("ProductDetailsPage.ProductDescriptionTab")),
										"aria-selected"));

						objSA.assertTrue(isUserNavigateToProductDescriptionSection,
								"PDP --> Click on 'see more details' link user navigate to 'product description' section");
						subTCList.add(
								"PDP --> Click on 'see more details' link user navigate to 'product description' section Status=> "
										+ isUserNavigateToProductDescriptionSection);

					}

					boolean isFrequencyChange = false;
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton")));
					ProductDetailsPage.click_AutoReorderButton();
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderGrid"), 2);

					boolean isAutoReorderModelPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderGrid")));
					subTCList.add("'Auto Reorder Model'Should Be Present Status=> " + isAutoReorderModelPresent);

					objSA.assertTrue(isAutoReorderModelPresent, "'Auto Reorder Model' Should Be Present");
					Thread.sleep(2000);
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderModelProductImage"),
							10);
					boolean isAutoReorderModelProductImagePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderModelProductImage")));
					subTCList.add("'Auto Reorder Model=> Product Image' Should Be Present Status=> "
							+ isAutoReorderModelProductImagePresent);

					objSA.assertTrue(isAutoReorderModelProductImagePresent,
							"'Auto Reorder Model=> Product Image' Should Be Present");

					boolean isAutoReorderModelProductNamePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderModelProductName")));
					subTCList.add("'Auto Reorder Model=> Product Name' Should Be Present Status=> "
							+ isAutoReorderModelProductNamePresent);

					objSA.assertTrue(isAutoReorderModelProductNamePresent,
							"'Auto Reorder Model=> Product Name' Should Be Present");

					boolean isAutoReorderModelProductQuantityPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderModelProductQty")));

					subTCList.add("'Auto Reorder Model=> Product Quantity' Should Be Present Status=> "
							+ isAutoReorderModelProductQuantityPresent);

					objSA.assertTrue(isAutoReorderModelProductQuantityPresent,
							"'Auto Reorder Model=> Product Image' Should Be Present");

					boolean isAutoReorderFrequencyGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.FrequencyGrid")));
					subTCList.add("'Auto Reorder Model=> Frequency Grid' Should Be Present Status=> "
							+ isAutoReorderFrequencyGridPresent);

					objSA.assertTrue(isAutoReorderFrequencyGridPresent,
							"'Auto Reorder Model=> Frequency Grid' Should Be Present");
					ProductDetailsPage.click_FrequencyField();

					boolean isFrequencyListPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.FrequencyListGrid")));
					subTCList.add("'Auto Reorder Model=> Frequency List' Should Be Present Status=> "
							+ isFrequencyListPresent);

					objSA.assertTrue(isFrequencyListPresent, "'Auto Reorder Model=> Frequency List' Should Be Present");

					List<WebElement> autoReorderFrequencyList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.FrequencyList")));
					int randumFrequnencyIndex = CommonMethods.getRandomInt(1, (autoReorderFrequencyList.size() - 1));
					for (int l = 1; l < autoReorderFrequencyList.size(); l++) {

						randomFrequencyName = autoReorderFrequencyList.get(randumFrequnencyIndex).getText();

						if (autoReorderFrequencyList.get(l).getText().equals(randomFrequencyName)) {

							autoReorderFrequencyList.get(l).click();

							Reporter.log("'PDP Auto Reorder Model'=> Frequency Change to " + randomFrequencyName);
							isFrequencyChange = true;

							break;
						}

					}
					frequencyList.add(randomFrequencyName);

					subTCList
							.add("'PDP Auto Reorder Model'=> Frequency Should Be Change Status=> " + isFrequencyChange);

					boolean isDisclamerMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.AutoReorderModel.DisclamerMsg")));
					subTCList.add("'PDP Auto Reorder Model'=> 'Disclamer Message' should be present Status=> "
							+ isDisclamerMsgPresent);

					objSA.assertTrue(isDisclamerMsgPresent,
							"'PDP Auto Reorder Model'=> 'Disclamer Message' should be present");

					ProductDetailsPage.click_CreateSubsription();
					if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
							+ PropertyLoader.getInstance().getProperty("MiniCart.ProductSubscriptionSucessMessage"),
							20)) {

						isProductSubscriptionSucessMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("MiniCart.ProductSubscriptionSucessMessage")));

					} else {

						isProductSubscriptionSucessMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("MiniCart.ProductSubscriptionSucessMessageNew")));
					}

					subTCList.add("'MiniCart'=> Product Subscription Success Message Should Be Present Status=> "
							+ isProductSubscriptionSucessMsgPresent);

					objSA.assertTrue(isProductSubscriptionSucessMsgPresent,
							"'MiniCart'=> Product Subscription Success Message Should Be Present");

				} else {
					ProductDetailsPage.click_ProductDetailsAddToCartButton();
				}

				// CommonMethods.handleFeedBackSurveyPopup_New();

				// sandy changes
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==//*[@class='minicartDetails']/p[2]", 10);

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductQty"), 10);

				boolean isItemPriceVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal"), 10);

				if (!isItemPriceVisible) {
					Reporter.log("Unable  display minicart-> PDP Url----> " + getInstance().getDriver().getCurrentUrl());
				}
				// boolean isItemPriceDispalyed = getInstance().getDriver()
				// .findElement(By.xpath(
				// PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")))
				// .isDisplayed();

				if (isItemPriceVisible) {

					System.out.println("Waiting for Item price to be appeared...");

					strQtyOnAddedCart = ProductDetailsPage.get_MiniCartProductQty().getText();
					strQtyOnAddedCart = String.valueOf(CommonMethods.getNumericDollerAmount(strQtyOnAddedCart));

					itemPriceOnAddedCart = ProductDetailsPage.get_MiniCartSubtotal().getText();

					itemPriceOnAddedCart = String.valueOf(CommonMethods.getNumericDollerAmount(itemPriceOnAddedCart));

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

					Reporter.log(
							"' " + nItemCount + " ' " + strItemKey + " get added into Cart => '" + strItemName + "' ");

					Reporter.log("#----------------------------------#");
					Reporter.log("Searching and adding Item ======================= END> " + SearchElement);
					Reporter.log(" ");

					Thread.sleep(1000);
					nItemCount++;
					break;
				} else {
					if (isItemPriceVisible) {
						System.out.println("Around " + nItemCount + " item(s) were added to Cart");
						Reporter.log("Item get added into Cart => '" + strItemKey + "' ");
						Reporter.log(
								"<br> Around '" + nItemCount + "' items where added into 'Shopping Cart' Successfully");

						Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");

						boolean isYourCartNamePresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
								PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.YourCartXpath")));
						objSA.assertTrue(isYourCartNamePresent, "'MiniCart'=> Your Cart Name Present");

						subTCList.add("'MiniCart'=> 'Your Cart' Name Present Status=> "
								+ String.valueOf(isYourCartNamePresent));

						boolean isDeliveryInfoPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("SearchResultPage.MiniCart.DeliveryInformationXpath")));
						String strDeliveryInfo = SearchResultPage.get_MiniCartDeliveryInfoElement().getText();
						subTCList.add("'MiniCart'=> Delivery Information Present Status=> " + isDeliveryInfoPresent);

						Reporter.log("'Mini Cart=>");
						Reporter.log("Delivery Information => " + strDeliveryInfo);
						objSA.assertTrue(isDeliveryInfoPresent, "'MiniCart'=> Delivery Information Present");
						boolean isTaxInfoPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("SearchResultPage.MiniCart.TaxesInformationXpath")));
						String strTaxInfo = SearchResultPage.get_MiniCartTaxesInfoElement().getText();
						subTCList.add("'MiniCart'=>Tax Infomation present Status=> " + isTaxInfoPresent);

						Reporter.log("Tax Information=> " + strTaxInfo);
						objSA.assertTrue(isTaxInfoPresent, "'MiniCart'=> Tax Infomation present");
					}
					if (isTCContainsWarranty) {
						CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
								.getInstance().getProperty("SearchResultPage.MiniCart.Warranty.WarrantyGrid"), 2);
						String strSubTotalAtMiniCart = SearchResultPage.get_MiniCartSubTotalElement().getText();
						double Subtotal = CommonMethods.getNumericDollerAmount(strSubTotalAtMiniCart);

						SearchResultPage.click_MiniCartWarrantyAddPlanLink();

						boolean isSingleExtendedWarrantyPlanGridPresent = CommonMethods
								.waitTillMultipleElementIsVisible(getInstance().getDriver(),
										"xpath==" + PropertyLoader.getInstance()
												.getProperty("SearchResultPage.MiniCart.Warranty.ExtendedWarrantyGrid"),
										10);

						subTCList.add("'Add Warranty Plan'=> single extended 'Warranty plan' grid Present Status=> "
								+ isSingleExtendedWarrantyPlanGridPresent);

						String strWarrantyAmtAtMiniCart = SearchResultPage
								.get_WarrantyAmountElement(Integer.valueOf(strQty)).getText();

						double warrantyAmt = CommonMethods.getNumericDollerAmount(strWarrantyAmtAtMiniCart);
						double calCulatedSubTotal = CommonMethods.getRoundOffNumber(Subtotal + warrantyAmt);

						String strSubTotalAfterWarrantyAdd = SearchResultPage.get_MiniCartSubTotalElement().getText();
						double subTotalAfterWarrantyAdd = CommonMethods
								.getRoundOffNumber(CommonMethods.getNumericDollerAmount(strSubTotalAfterWarrantyAdd));

						boolean isSubtotalSameAfterAddWarranty = String.valueOf(calCulatedSubTotal)
								.equals(String.valueOf(subTotalAfterWarrantyAdd));
						subTCList.add("'Add Warranty Plan'=> 'SubTotal' should be Update Status=> "
								+ isSubtotalSameAfterAddWarranty);

						objSA.assertEquals(subTotalAfterWarrantyAdd, calCulatedSubTotal,
								"Compare's=> 'Subtotal' At MiniCart=> On Page=> " + subTotalAfterWarrantyAdd
										+ " With Calulated=> " + calCulatedSubTotal);
						Reporter.log("'Add Warranty Plan'=>'Subtotal' At MiniCart => " + subTotalAfterWarrantyAdd);
						SearchResultPage.click_MiniCartWarrantyRemovePlanLink();
						boolean isWarrantyGridPresentAfterRemoveWarranty = CommonMethods
								.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
										.getProperty("SearchResultPage.MiniCart.Warranty.WarrantyGrid")));
						subTCList.add("'Remove Warranty Plan'=> Warranty plan grid present at Mini Cart  Status=>  "
								+ isWarrantyGridPresentAfterRemoveWarranty);
						objSA.assertTrue(isWarrantyGridPresentAfterRemoveWarranty,
								"'Remove Warranty Plan'=> Warranty plan grid Present at Mini Cart");
						String strSubTotalAfterWarrantyRemove = SearchResultPage.get_MiniCartSubTotalElement()
								.getText();
						double subTotalAfterWarrantyRemove = CommonMethods
								.getNumericDollerAmount(strSubTotalAfterWarrantyRemove);
						boolean isSubtotalSameAfterRemoveWarranty = String.valueOf(subTotalAfterWarrantyRemove)
								.equals(String.valueOf(subTotalAfterWarrantyAdd));
						subTCList.add("'Remove Warranty'=> 'SubTotal'should be update Status=> "
								+ !isSubtotalSameAfterRemoveWarranty);

						objSA.assertTrue(!isSubtotalSameAfterRemoveWarranty,
								"'Subtotal'=> 'Without Warranty Plan'=> " + subTotalAfterWarrantyRemove
										+ " & 'With Warranty Plan'=> " + subTotalAfterWarrantyAdd
										+ "should not be same");

						Reporter.log(
								"'Remove Warranty Plan'=>'Subtotal' At MiniCart => " + subTotalAfterWarrantyRemove);
					}

					SearchResultPage.click_ViewCartCheckOutButton();

					break looplbl;
				}

				// }
				// k++;
				// }

				}} else {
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
		map.put("frequencyName", frequencyList);
		// Reporter.log("Verifying... Data at Shopping List");
		// verifyItemsAtShoppingCart(itemNameList, priceList, qtyList);
		return map;
	}

	public  List<String> searchNoresultItemKeys(String itemKeyList) throws Throwable {
		String SearchElement = null;
		String[] arraySearchElements = {};
		String criteria = null;
		int intListLength = 0;

		List<String> NoresultItemKey = new ArrayList<String>();
		if (itemKeyList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(itemKeyList);

		} else {
			criteria = itemKeyList;
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			HomePage.enter_SearchBarTextBox(SearchElement);

			HomePage.click_SearchBarButton();

			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.SearchBox.NoresultFoundXpath"), 5)) {

				NoresultItemKey.add(SearchElement);
			}
		}
		return NoresultItemKey;
	}

	public  List<String> searchNANPriceItems(String itemKeyList) throws Throwable {
		String SearchElement = null;
		String[] arraySearchElements = {};
		String criteria = null;
		int intListLength = 0;

		List<String> NaNPriceItemKey = new ArrayList<String>();
		if (itemKeyList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(itemKeyList);

		} else {
			criteria = itemKeyList;
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			HomePage.enter_SearchBarTextBox(SearchElement.trim());

			// HomePage.click_SearchBarButton();
			try {
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("HomePage.SearchBox.autosuggestile"), 50);
				String itemPrice = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("HomePage.SearchBox.ItemPriceXpath")),
						"SearchBoxAutoSugguestItemPrice").getText();

				if (itemPrice.contains(PropertyLoader.getInstance().getProperty("HomePage.SearchBox.NaNItemPrice"))) {

					NaNPriceItemKey.add(SearchElement);
				}
			} catch (Exception e) {
				System.out.println("Item not present");
			}
		}
		return NaNPriceItemKey;
	}

	public static Map<String, List<String>> searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(
			String ItemList, String strFlag) throws Throwable {
		String strCategoryName = "";
		String strCategoryCountLink = "";
		String strLabelXpath = "";
		int productCountInCategory = 0;
		int loopCount = 1;
		boolean isLabelPresent = false;
		Map<String, List<String>> itemKeyListMap = new HashMap<>();
		List<String> itemKeyList = new ArrayList<>();
		HomePage.hover_MegaMenuDeals();

		if (strFlag.equalsIgnoreCase("CLEARANCE")) {
			HomePage.click_Clearance();
//		} else if (strFlag.equalsIgnoreCase("PROMOTIONAL")) {
//			HomePage.click_DealsSeationalDealsOrPromotions();
		} else if (strFlag.equalsIgnoreCase("FREE SHIPPING")) {
			HomePage.click_DealsFreeShopping();
		}
		if (strFlag.equalsIgnoreCase("PROMOTIONAL")) {
			String strItemkeyList=CommonMethods.getInputPromotionalItemDataString();
			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemkeyList, 1, 1);
			String strProductKey=ProductDetailsPage.get_ItemKeyElement().getText();
			//strProductKey=CommonMethods.getStringTrimmingSpaces(strProductKey);
			strProductKey=strProductKey.substring(strProductKey.indexOf(":")+1).trim();
			itemKeyList.add(strProductKey);
			itemKeyListMap.put(strFlag, itemKeyList);
			Reporter.log("Selected '" + strFlag + "' product itemkey--> " + strProductKey);
			System.out.println("strProductKey--> " + strProductKey);
			}else {
		
		int productMaxCount = Integer
				.valueOf(PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryProductMaxCount"));
		int productMinCount = Integer
				.valueOf(PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryProductMinCount"));

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList"), 15);

		HomePage.click_ViewAllLink();

		List<WebElement> primeCatLinkItemCountList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList")));

		for (int i = 1; i <= primeCatLinkItemCountList.size(); i++) {

			strCategoryCountLink = PLPProductListingPage.get_PrimeCategoryFilterCount(i).getText();

			productCountInCategory = CommonMethods.getNumericValue(strCategoryCountLink);
			if (productCountInCategory < productMaxCount && productCountInCategory > productMinCount) {
				strCategoryName = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList") + "[" + i + "]"),
						"").getText();
				strCategoryName = strCategoryName.replaceAll("[(,),0-9]", "");
				System.out.println("strCategoryName-> " + strCategoryName);

				PLPProductListingPage.click_LeftNavigationCategoryLink(strCategoryName, i);
				break;
			}
		}

		Thread.sleep(2000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductTileArrayList"), 20);
		List<WebElement> allItemsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductTileArrayList")));

		if (strFlag.equalsIgnoreCase("CLEARANCE")) {
			strLabelXpath = PropertyLoader.getInstance().getProperty("Products.PLP.ClearanceTag");
		} else if (strFlag.equalsIgnoreCase("PROMOTIONAL")) {
			strLabelXpath = PropertyLoader.getInstance().getProperty("Products.PLP.PromotionalTag");
		} else if (strFlag.equalsIgnoreCase("FREE SHIPPING")) {
			strLabelXpath = PropertyLoader.getInstance().getProperty("Products.PLP.FreeShippingTag");
		}
		while (!isLabelPresent && loopCount <= 30) {
			int randomIndex = CommonMethods.getRandomInt(1, allItemsList.size());
			isLabelPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductTileArrayList") + "["
							+ randomIndex + "]" + strLabelXpath,
					1);

			if (isLabelPresent) {
				String strProductKey = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();
				itemKeyList.add(strProductKey);

				Reporter.log("Selected '" + strFlag + "' product itemkey--> " + strProductKey);
				System.out.println("strProductKey--> " + strProductKey);

				// PLPProductListingPage.click_AddToCartButton(randomIndex);
				PLPProductListingPage.click_SearchedItemName(randomIndex);
			}
			loopCount++;

			System.out.println("loopCount--> " + loopCount);
		}

		Assert.assertTrue(isLabelPresent, "'" + strFlag + "' page --> '" + strFlag + "' items present.");

		// ProductDetailsAction.getDifferantDiscountPricesFromPDP(discountPrice,
		// discountTypeArray[i], itemKey);
		if (!(strFlag.equalsIgnoreCase("FREE SHIPPING"))) {
			String text = "Save $3.52 (24%)";
			try {
				String strSavingPrice = ProductDetailsPage.get_DiscountedSavingPrice().getText().trim();

				text = strSavingPrice;

				// strSavingPrice =
				// strSavingPrice.substring((strSavingPrice.indexOf("$") + 1),
				// strSavingPrice.indexOf("("));

				// Regular expressions to extract the discount and percentage
				String dollarPattern = "\\$(\\d+\\.\\d{2})";
				String percentPattern = "\\((\\d+)%\\)";

				// Extract the dollar amount
				Pattern pattern = Pattern.compile(dollarPattern);
				Matcher matcher = pattern.matcher(text);
				String dollarAmount = "";
				if (matcher.find()) {
					dollarAmount = matcher.group(1);
				}

				// Extract the percentage
				pattern = Pattern.compile(percentPattern);
				matcher = pattern.matcher(text);
				String percent = "";
				if (matcher.find()) {
					percent = matcher.group(1);
				}

				// Output the results
				System.out.println("Dollar Amount: $" + dollarAmount);
				System.out.println("Percentage: " + percent + "%");
			} catch (Exception e) {
				System.out.println("Element not present");
			}
			String isSpecialPriceText = ProductDetailsPage.get_SpecialPriceText().getText().trim();
		}
			}
		ProductDetailsPage.click_ProductDetailsAddToCartButton();
		Thread.sleep(2000);
		SearchResultPage.click_AddedCartContinueShoppingButton();

		// SearchResultPage.click_ViewCartCheckOutButton();
		// Reporter.log("Login to Site...");
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		
		// SearchResultPage.click_AddedCartContinueShoppingButton();

		itemKeyListMap = SearchResultAction.multipleItemsAddToCart_V1(ItemList, 1, 1);
		itemKeyListMap.put(strFlag, itemKeyList);
		return itemKeyListMap;
	}

	public static Map<String, List<String>> searchAndAddPromotionalorClearanceorFreeShippingItemsStacking(
			String strFlag) throws Throwable {
		String strCategoryName = "";
		String strCategoryCountLink = "";
		String strLabelXpath = "";
		String strDiscountedPriceXpath = PropertyLoader.getInstance().getProperty("Products.PLP.DiscountedPriceXpath");
		int productCountInCategory = 0;
		int loopCount = 1;
		int promotionalLableCount=1;
		boolean isLabelPresent = false;
		boolean isDiscountedPricePresent = false;
		boolean isPromotionalLablePresent=false;
		Map<String, List<String>> itemKeyListMap = new HashMap<>();
		List<String> itemKeyList = new ArrayList<>();
		HomePage.hover_MegaMenuDeals();

		if (strFlag.equalsIgnoreCase("CLEARANCE")) {
			HomePage.click_Clearance();
//		} else if (strFlag.equalsIgnoreCase("PROMOTIONAL")) {
//			HomePage.click_DealsSeationalDealsOrPromotions();
		} else if (strFlag.equalsIgnoreCase("FREE SHIPPING")) {
			HomePage.click_DealsFreeShopping();
		}
		if (strFlag.equalsIgnoreCase("PROMOTIONAL")) {
//		String strItemkeyList=CommonMethods.getInputPromotionalItemDataString();
//		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemkeyList, 1, 1);
		do {
			String strPromotionalItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
					PropertyLoader.getInstance().getProperty("productdetialsPage.PromotionalText"));
			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strPromotionalItemKeyList, 1, 1);
			isPromotionalLablePresent= CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),"xpath=="+PropertyLoader.getInstance().getProperty("ProducutDetailsPage.PromotionalPriceLable"), 5);
			promotionalLableCount++;
		}while(!isPromotionalLablePresent && promotionalLableCount<=5) ;
			Assert.assertTrue(isPromotionalLablePresent,"'Promotional' item present in provided list");
		
		}else {
		int productMaxCount = Integer
				.valueOf(PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryProductMaxCount"));
		int productMinCount = Integer
				.valueOf(PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryProductMinCount"));

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList"), 15);

		HomePage.click_ViewAllLink();

		List<WebElement> primeCatLinkItemCountList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList")));

		for (int i = 1; i <= primeCatLinkItemCountList.size(); i++) {

			strCategoryCountLink = PLPProductListingPage.get_PrimeCategoryFilterCount(i).getText();

			productCountInCategory = CommonMethods.getNumericValue(strCategoryCountLink);
			if (productCountInCategory < productMaxCount && productCountInCategory > productMinCount) {
				strCategoryName = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("PLP.Browse.PrimeCategoryLinkList") + "[" + i + "]"),
						"").getText();
				strCategoryName = strCategoryName.replaceAll("[(,),0-9]", "");
				System.out.println("strCategoryName-> " + strCategoryName);

				PLPProductListingPage.click_LeftNavigationCategoryLink(strCategoryName, i);
				break;
			}
		}
	
		Thread.sleep(2000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductTileArrayList"), 40);
		List<WebElement> allItemsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductTileArrayList")));
		boolean isClearanceItemSearch = strFlag.equalsIgnoreCase("CLEARANCE");
		boolean isPromotionalItemSearch = strFlag.equalsIgnoreCase("PROMOTIONAL");
		boolean isFreeShippingItemSearch = strFlag.equalsIgnoreCase("FREE SHIPPING");
		if (isClearanceItemSearch) {
			strLabelXpath = PropertyLoader.getInstance().getProperty("Products.PLP.ClearanceTag");
		} else if (isPromotionalItemSearch) {
			strLabelXpath = PropertyLoader.getInstance().getProperty("Products.PLP.PromotionalSaleTag");
		} else if (isFreeShippingItemSearch) {
			strLabelXpath = PropertyLoader.getInstance().getProperty("Products.PLP.FreeShippingTag");
		}
		while (!isLabelPresent && loopCount <= 30) {
			int randomIndex = CommonMethods.getRandomInt(1, allItemsList.size());
			isLabelPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductTileArrayList") + "["
							+ randomIndex + "]" + strLabelXpath,
					1);
			isDiscountedPricePresent=CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductTileArrayList") + "["
							+ randomIndex + "]" + strDiscountedPriceXpath,
					1);
			if (!isLabelPresent && isPromotionalItemSearch && isDiscountedPricePresent) {
				strLabelXpath = PropertyLoader.getInstance().getProperty("Products.PLP.PromotionalBestSellerTag");
				isLabelPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductTileArrayList") + "["
								+ randomIndex + "]" + strLabelXpath,
						1);
			}
			if (isLabelPresent) {
				String strProductKey = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();
				itemKeyList.add(strProductKey);

				Reporter.log("Selected '" + strFlag + "' product itemkey--> " + strProductKey);
				System.out.println("strProductKey--> " + strProductKey);

				// PLPProductListingPage.click_AddToCartButton(randomIndex);
				PLPProductListingPage.click_SearchedItemName(randomIndex);
			}
			if (!isLabelPresent && isPromotionalItemSearch && isDiscountedPricePresent) {
				strLabelXpath = PropertyLoader.getInstance().getProperty("Products.PLP.PromotionalSaleTag");
			}
			loopCount++;

			System.out.println("loopCount--> " + loopCount);
		}
		}
		return itemKeyListMap;
	}

	public static  void SearchRecommandedSectionAddToCart(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();
		String ProductKey = "";
		String ProductName = "";
		double ProductPrice = 0.0;
		String ProductKey_ShoppingCart = "";
		String ProductName_ShoppingCart = "";
		double ProductPrice_ShoppingCart = 0.0;
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_SearchKey_PROD_USA);
		String searchSection = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_SearchTypeKey);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_SearchKey_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_SearchKey_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_PROD_CANADA);

		}

		String SearchElement = null;
		String[] arraySearchElements = {};
		String criteria = null;
		int intListLength = 0;
		int randomIndex = 1;
		List<String> NaNPriceItemKey = new ArrayList<String>();
		if (itemKeyList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(itemKeyList);

		} else {
			criteria = itemKeyList;
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			HomePage.enter_SearchBarTextBox(SearchElement.trim());
			String strSectionXpath = PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGridList");
			if (!searchSection.equalsIgnoreCase("Related product and add ons"))
				strSectionXpath = PropertyLoader.getInstance().getProperty("Search.RecommendedProductSection");

			boolean isSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + strSectionXpath, 10);

			if (isSectionPresent)
				break;

		}
		switch (searchSection) {
		case "Recommended product":

			ProductName = SearchResultPage.get_RecommandedProductName().getText();
			Reporter.log("'Recommanded product section' --> Product name --> " + ProductName);
			ProductName = CommonMethods.getStringTrimmingSpaces(ProductName);
			ProductKey = SearchResultPage.get_RecommandedProductKey().getText();
			ProductKey = ProductKey.substring(ProductKey.indexOf(':') + 1).trim();
			Reporter.log("'Recommanded product section' --> Product key --> " + ProductKey);
			ProductPrice = CommonMethods
					.getNumericDollerAmount(SearchResultPage.get_RecommandedProductPrice().getText());
			Reporter.log("'Recommanded product section' --> Product price --> " + ProductPrice);
			SearchResultPage.click_RecommandedProductAddToCart();

			break;

		case "Related product and add ons":
			List<WebElement> RelatedAndAddOnsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Search.RelatedAndAddOnsGridList")));
			int RelatedAndAddOnsGridCount = RelatedAndAddOnsGridList.size();
			if (RelatedAndAddOnsGridCount > 1)
				randomIndex = CommonMethods.getRandomInt(1, RelatedAndAddOnsGridCount);

			ProductName = SearchResultPage.get_ReleatedProductAndAddOnGridProductName(randomIndex).getText();
			Reporter.log("'Releated product and addon section' --> Selected product name --> " + ProductName);
			ProductName = CommonMethods.getStringTrimmingSpaces(ProductName);
			ProductKey = SearchResultPage.get_ReleatedProductAndAddOnGridProductKey(randomIndex).getText();
			ProductKey = ProductKey.substring(ProductKey.indexOf(':') + 1).trim();
			Reporter.log("'Releated product and addon section' --> Selected product key --> " + ProductKey);
			ProductPrice = CommonMethods.getNumericDollerAmount(
					SearchResultPage.get_ReleatedProductAndAddOnGridProductPrice(randomIndex).getText());
			Reporter.log("'Releated product and addon section' --> Selected product price --> " + ProductPrice);
			SearchResultPage.click_ReleatedProductAndAddOnGridProductAddToCart(randomIndex);
			break;

		}

		ViewCartPage.click_ViewCartImage();

		Reporter.log("<-- 'Shopping cart'-> Verify item present or not -->");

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

			Thread.sleep(4000);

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

					ProductName_ShoppingCart = ViewCartPage.get_ShoppingCartItemName(strShoppingCartGridXpath)
							.getText();
					Reporter.log("'View cart' --> product name --> " + ProductName_ShoppingCart);
					ProductName_ShoppingCart = CommonMethods.getStringTrimmingSpaces(ProductName_ShoppingCart);

					objSA.assertTrue(ProductName_ShoppingCart.equalsIgnoreCase(ProductName),
							"Product Name => 'Shopping cart'--> " + ProductName_ShoppingCart + " match with'"
									+ searchSection + " Section'--> " + ProductName);

					ProductKey_ShoppingCart = ViewCartPage.get_ShoppingCartItemKey(strShoppingCartGridXpath).getText();

					Reporter.log("'View cart' --> product key --> " + ProductKey_ShoppingCart);
					System.out.println("Product key On Shopping Cart => " + ProductKey_ShoppingCart);

					objSA.assertTrue(ProductKey_ShoppingCart.equalsIgnoreCase(ProductKey),
							"Product Key=> 'Shopping cart'--> " + ProductKey_ShoppingCart + " match with'"
									+ searchSection + " Section'--> " + ProductKey);
					ProductPrice_ShoppingCart = CommonMethods.getNumericDollerAmount(
							(ViewCartPage.get_ShoppingCartItemPrice(strShoppingCartGridXpath).getText()));
					Reporter.log("'View cart' --> product price --> " + ProductPrice_ShoppingCart);

					objSA.assertTrue(ProductPrice_ShoppingCart == ProductPrice,
							"Product price => 'Shopping cart'--> " + ProductPrice_ShoppingCart + " match with'"
									+ searchSection + " Section'--> " + ProductPrice);

				} else {
					System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
				}

			}

		} else {
			System.out.println(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not  successfully added from Search--> '"
							+ searchSection + "' section to cart");
			Reporter.log(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from Search--> '"
							+ searchSection + "' section to cart");
			Assert.fail("Post validation==> Cart is empty And Items not added from Search--> '" + searchSection
					+ "' section to cart");
		}
		objSA.assertAll();

	}

	public static  String addMultipleProductInWishList(String ItemKeyList, String strWishListName,
			boolean isAddedToNewList, int noOfItems, String strUserName, String strPassword, int productIndex)
			throws Throwable {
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
		Collections.shuffle(Arrays.asList(arraySearchElements));
		intListLength = arraySearchElements.length;
		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];
			CommonMethods.handleFeedBackSurveyPopup_New();
			navigateToSearchResultPageFromSearchBar(SearchElement);

			try {

				boolean isItemAlreadyAddedToWishList = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("SearchResultPage.ProductAddedToWishlistIcon"),
						2);

				if (isItemAlreadyAddedToWishList) {
					SearchResultPage.click_WishListIcon(productIndex);
					Thread.sleep(5000);

				}

				CommonMethods.handleFeedBackSurveyPopup_New();

				SearchResultPage.click_WishListIcon(productIndex);

				boolean isLoginSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 1);

				if (isLoginSectionPresent) {

					LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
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

					if (wishListNameList.size() == 0 || isAddedToNewList) {
						SearchResultPage.click_WishListCreateListLink();
						SearchResultPage.enter_wishListName(strWishListName);
						SearchResultPage.click_WishListSave();
						if (k == (noOfItems - 1))

							break;
					}
					for (int i = 0; i < wishListNameList.size(); i++) {

						System.out.println("wishListName--> " + wishListNameList.get(i).getText());
						if (wishListNameList.get(i).getText().equalsIgnoreCase(strWishListName)) {
							CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), wishListNameList.get(i));
							CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), wishListNameList.get(i));
							wishListNameList.get(i).click();
							if (k == (noOfItems - 1))

								break;
						}
					}
				}

			} catch (Exception e) {
				System.out.println("Item not present");
			}

		}

		return strWishListName;
	}

	public static  String addProductInWishList(String ItemKeyList, String strWishListName, boolean isAddedToNewList,
			int noOfItems, String strUserName, String strPassword, int productIndex) throws Throwable {
		boolean isWishListPresent = false;
		String wishListName = "";
		int randomListIndex = 0;
		WebElement wishListElement;
		try {

			boolean isItemAlreadyAddedToWishList = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "["
							+ productIndex + "]"
							+ PropertyLoader.getInstance().getProperty("SearchResultPage.ProductAddedToWishlistIcon"),
					2);

			if (isItemAlreadyAddedToWishList) {
				SearchResultPage.click_WishListIcon(productIndex);
				Thread.sleep(2000);

			}

			SearchResultPage.click_WishListIcon(productIndex);
			CommonMethods.handleFeedBackSurveyPopup_New();
			boolean isLoginSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 1);

			if (isLoginSectionPresent) {

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
				strWishListName = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
						PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
						+ 2).trim();

				System.out.println("newLstName=> " + strWishListName);

			} else {
				boolean isWishListSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistSection"), 1);
				if (!isWishListSectionPresent) {
					Thread.sleep(2000);
					SearchResultPage.click_WishListIcon(productIndex);
				}
				List<WebElement> wishListNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("SearchResultPage.WishlistSection.ShoppingListNameList")));

				int wishListNameCount = wishListNameList.size();
				if (wishListNameCount == 0 || isAddedToNewList) {
					SearchResultPage.click_WishListCreateListLink();
					SearchResultPage.enter_wishListName(strWishListName);
					SearchResultPage.click_WishListSave();

				} else {

					for (int i = 0; i < wishListNameCount; i++) {
						wishListElement = wishListNameList.get(i);
						wishListName = wishListElement.getText();
						System.out.println("wishListName--> " + wishListName);
						if (wishListName.equalsIgnoreCase(strWishListName)) {
							CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), wishListNameList.get(i));
							CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), wishListNameList.get(i));
							wishListElement.click();
							isWishListPresent = true;
							break;
						}
					}

					if (!isWishListPresent) {
						if (wishListNameCount != 1)
							randomListIndex = CommonMethods.getRandomInt(0, (wishListNameCount - 1));
						wishListElement = wishListNameList.get(randomListIndex);
						wishListName = wishListElement.getText();
						wishListElement.click();
						strWishListName = wishListName;
					}
				}
			}

		} catch (Exception e) {
			System.out.println("Item not present");
		}

		System.out.println("'Search result page'--> Product added list name --> " + strWishListName);
		return strWishListName;
	}

	public static  void addToListVerifyAtAccountMgmtPage(int iTestCaseRow) throws Throwable {
		ArrayList<String> ItemKeyList = new ArrayList<String>();
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList");
		boolean isWishListIconPresent = false;
		int loopCount = 10;
		int randomIndex = 1;
		try {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_PROD_CANADA);

			}

			boolean isTestCaseContainsNonloggedIn = strTestCase.toLowerCase().contains("NonloggedIn".toLowerCase());
			if (!isTestCaseContainsNonloggedIn) {
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
			}
			navigateToSearchResultPageFromSearchBar_New(strItemKeyList);
			List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strProductGridXpath));
			int productGridListCount = productGridList.size();
			do {
				randomIndex = CommonMethods.getRandomInt(1, productGridListCount);

				isWishListIconPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strProductGridXpath + "[" + randomIndex + "]"
								+ PropertyLoader.getInstance().getProperty("SearchResultPage.WishlistIcon"),
						5);
				loopCount++;
			} while (isWishListIconPresent && loopCount <= 10);
			Reporter.log("Selected product index --> " + randomIndex);
			System.out.println("Selected product index --> " + randomIndex);
			strProductGridXpath = strProductGridXpath + "[" + randomIndex + "]";
			String strSearchProductItemName = SearchResultPage.get_SearchResultPageItemNameElement(strProductGridXpath)
					.getText();
			Reporter.log("Product Name ---> " + strSearchProductItemName);
			System.out.println("Product Name ---> " + strSearchProductItemName);
			String strSearchProductItemKey = SearchResultPage.get_SearchResultPageItemKeyElement(strProductGridXpath)
					.getText();

			strSearchProductItemKey = CommonMethods.getStringTrimmingSpaces(
					strSearchProductItemKey.substring(strSearchProductItemKey.lastIndexOf(" ")));
			Reporter.log("Product Itemkey ---> " + strSearchProductItemKey);
			System.out.println("Product Itemkey ---> " + strSearchProductItemKey);
			boolean isHeroAtributeSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ strProductGridXpath
					+ PropertyLoader.getInstance().getProperty("Products.PLP.ProductGrid.HeroAttributeSectionList"), 5);
			if (isHeroAtributeSectionPresent) {
				List<WebElement> attributeNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strProductGridXpath + PropertyLoader.getInstance()
								.getProperty("Products.PLP.ProductHeroAttributeSection.AttributeName")));
				int AttributeNameCount = attributeNameList.size();
				List<WebElement> attributeValueList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strProductGridXpath + PropertyLoader.getInstance()
								.getProperty("Products.PLP.ProductHeroAttributeSection.AttributeValue")));
				for (int i = 0; i < AttributeNameCount; i++) {
					WebElement strElement = attributeNameList.get(i);
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), strElement);
					Reporter.log("Hero attribute section --> Attribute name --> " + strElement.getText()
							+ "::  Attribute value --> " + attributeValueList.get(i).getText());
					System.out.println("Hero attribute section --> Attribute name --> " + strElement.getText()
							+ "::  Attribute value --> " + attributeValueList.get(i).getText());
				}

			}
			String strWishListName = addProductInWishList(strItemKeyList,
					"TestList_" + CommonMethods.getCurrentDateTimeMMDDSS(), false, 1, strEmailId, strPassword,
					randomIndex);
			Reporter.log("Product added in wishList ---> Wishlist name ---> " + strWishListName);

			Thread.sleep(3000);
			ItemKeyList.add(strSearchProductItemKey);
			AccountManagementAction.verifyItemAddedToListPresentAtPerticulerList(ItemKeyList, strWishListName);

		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}

	public static  void verifyWriteAReviewRedirectionToPDP(int iTestCaseRow) throws Throwable {
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList");
		boolean isWishListIconPresent = false;
		int loopCount = 10;
		int randomIndex = 1;
		SoftAssert objSA = new SoftAssert();
		try {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_PROD_CANADA);

			}

			boolean isTestCaseContainsNonloggedIn = strTestCase.toLowerCase().contains("NonloggedIn".toLowerCase());
			if (!isTestCaseContainsNonloggedIn) {
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
			}
			navigateToSearchResultPageFromSearchBar_New(strItemKeyList);
			List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strProductGridXpath));
			int productGridListCount = productGridList.size();
			randomIndex = CommonMethods.getRandomInt(1, productGridListCount);

			SearchResultPage.click_ReviewLink(randomIndex);
			Thread.sleep(3000);
			Boolean isReviewWriteFirstButtonVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewWriteFirstButton"),
					10);

			if (!isReviewWriteFirstButtonVisible) {
				isReviewWriteFirstButtonVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewWriteButton"),
						10);

			}
			System.out.println(" ReviewWrite First Button Visible=> " + isReviewWriteFirstButtonVisible);
			Reporter.log(" Review write section visible=> " + isReviewWriteFirstButtonVisible);
			objSA.assertTrue(isReviewWriteFirstButtonVisible,
					"Search result page --> Click on review --> user redirected to PDP 'Write review' section");
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}

	public static  void leftNavigationFilters(boolean isSingleFilterApply, int iTestCaseRow)
			throws Throwable, ParseException, InterruptedException, Exception {

		ArrayList<String> filterListPDP = new ArrayList<String>();
		ArrayList<String> ftrPresentAtSearchResultPageHeroAttributeSectionList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		boolean isStopOnPlpPage = true;

		boolean isNextButtonDisabled = false;

		String nextButtonStatus;

		int loopCount = 1;

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_TestCaseName);
		String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_SearchKey_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_PROD_CANADA);

		}

		boolean isTestCaseContainsNonloggedIn = strTestCase.toLowerCase().contains("NonLoggedIn".toLowerCase());
		if (!isTestCaseContainsNonloggedIn) {
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
		}
		navigateToSearchResultPageFromSearchBar_New(strItemKeyList);

		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTab")),
				PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isListViewPresent)) {

			SearchResultPage.click_GridView();
		}
		Thread.sleep(3000);

		Multimap<String, String> selectedAttributeWithFilterNameList = navigateToLeftFilters(isSingleFilterApply);

		Set<String> filtersNameSet = selectedAttributeWithFilterNameList.keySet();

		for (String string : filtersNameSet) {
			// ***
			filterListPDP.add(string.toLowerCase());
		}

		ftrPresentAtSearchResultPageHeroAttributeSectionList = listOfFiltersPresentAtFirstPage(filtersNameSet);

		for (int i = 0; i < ftrPresentAtSearchResultPageHeroAttributeSectionList.size(); i++) {

			System.out.println(ftrPresentAtSearchResultPageHeroAttributeSectionList.get(i));
			filterListPDP.remove(ftrPresentAtSearchResultPageHeroAttributeSectionList.get(i));

		}

		System.out.println("Prefinal set of filters check at PDP--> " + filterListPDP);

		for (int i = filterListPDP.size() - 1; i >= 0; i--) {
			if (filterListPDP.get(i).equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.PriceFilterText"))
					|| filterListPDP.get(i).equalsIgnoreCase(PropertyLoader.getInstance()
							.getProperty("SearchResultPage.LeftFilters.AvailabilityFilterText"))) {
				ftrPresentAtSearchResultPageHeroAttributeSectionList.add(filterListPDP.get(i).toLowerCase());
				filterListPDP.remove(i);

			}
		}

		System.out.println("Set of filters present at search result page--> "
				+ ftrPresentAtSearchResultPageHeroAttributeSectionList);

		Reporter.log("Set of filters check at search result page--> "
				+ ftrPresentAtSearchResultPageHeroAttributeSectionList);

		System.out.println("Set of filters check at PDP--> " + filterListPDP);

		Reporter.log("Set of filters check at PDP--> " + filterListPDP);

		boolean isPaginationGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.PaginationGrid"), 1);

		while (isPaginationGridPresent && !isNextButtonDisabled && loopCount <= 2) {

			SearchResultPage.click_PaginationNextButton();
			nextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.PreviousButtonStatus")),
					PropertyLoader.getInstance().getProperty("SearchResultPage.ButtonsStatusAttribute"));
			isNextButtonDisabled = Boolean.valueOf(nextButtonStatus);
			loopCount++;
		}

		if (!(ftrPresentAtSearchResultPageHeroAttributeSectionList.isEmpty())) {

		verityFiltersAttributeValuesPresentAtSearchResultPage(
					ftrPresentAtSearchResultPageHeroAttributeSectionList, objSA, selectedAttributeWithFilterNameList);
		}

		if (!(filterListPDP.isEmpty())) {

			ProductDetailsAction.verifyFiltersAttributeValuesPresentAtPDP(filterListPDP, objSA,
					selectedAttributeWithFilterNameList, true);

		}

		objSA.assertAll();
	}

	public static  Multimap<String, String> navigateToLeftFilters(boolean isSingleFilterApply)
			throws Exception, ParseException, InterruptedException {

		SetMultimap<String, String> selectedAttributeValueList = HashMultimap.create();

		int atrRandomIndex;
		int ftrRandomIndex = 1;
		int loopCount = 1;

		int randomInt = CommonMethods.getRandomInt(2, 4);
		while (loopCount <= randomInt) {

			List<WebElement> leftNavigationFtrList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FiltersList")));

			// **Use while and take filter list again again reason for this is
			// on some plp pages after selecting filters like height and length,
			// changes filters
			// size and add another filters like height range and length range
			// which causes failure if use for loop

			// Filter index should be count -1 because taking filter name from
			// list by using get function
			// eg.leftNavigationFtrList.get(ftrRandomIndex).getText()

			ftrRandomIndex = CommonMethods.getRandomInt(0, leftNavigationFtrList.size() - 1);

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), leftNavigationFtrList.get(ftrRandomIndex));

			System.out.println("Parent filter--> " + leftNavigationFtrList.get(ftrRandomIndex).getText());

			if (!(leftNavigationFtrList.get(ftrRandomIndex).getText().trim().equalsIgnoreCase("Brand PDP"))
					&& !(leftNavigationFtrList.get(ftrRandomIndex).getText().trim()
							.equalsIgnoreCase("Ships From Canada"))) {

				String gridExapandedStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FiltersList")
								+ "[" + (ftrRandomIndex + 1) + "]"
								+ PropertyLoader.getInstance()
										.getProperty("SearchResultPage.LeftFilters.FilterNameGrid")),
						PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.Grid.ExapandAttribute"));

				if (gridExapandedStatus.equalsIgnoreCase(PropertyLoader.getInstance()
						.getProperty("SearchResultPage.LeftFilters.Grid.ExapandAttributeValue"))) {

					SearchResultPage.click_LeftNavigationFilterGridArrow(ftrRandomIndex);

				}

				boolean isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FiltersList") + "["
						+ (ftrRandomIndex + 1) + "]"
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FilterNameGrid")
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid")
						+ PropertyLoader.getInstance()
								.getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid.ViewAllLink"),
						1);
				if (isViewAllLinkPresent) {

					SearchResultPage.click_LeftNavigationFilterViewAll(ftrRandomIndex);
				}

				List<WebElement> leftNavigationAttributeValueList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.LeftFilters.FiltersList")
								+ "[" + (ftrRandomIndex + 1) + "]"
								+ PropertyLoader.getInstance()
										.getProperty("SearchResultPage.LeftFilters.FilterNameGrid")
								+ PropertyLoader.getInstance()
										.getProperty("SearchResultPage.LeftFilters.FilterAttributeGrid")
								+ PropertyLoader.getInstance().getProperty(
										"SearchResultPage.LeftFilters.FilterAttributeGrid.AttributeNameList")));

				// can directly take index/count of attribute value no need to
				// reduce by 1 this are the selected values from filters

				atrRandomIndex = CommonMethods.getRandomInt(1, leftNavigationAttributeValueList.size());
				// **
				String attributeValue = SearchResultPage.get_AttributeValue(ftrRandomIndex, atrRandomIndex).getText()
						.toLowerCase();
				// **
				String strLeftNavigationFtr = leftNavigationFtrList.get(ftrRandomIndex).getText().toLowerCase();
				if (!(selectedAttributeValueList.get(strLeftNavigationFtr).contains(attributeValue))) {
					// **
					selectedAttributeValueList.put(strLeftNavigationFtr, attributeValue);

					Thread.sleep(1000);

					Reporter.log("Filter-> '" + strLeftNavigationFtr + "' Attribute value-> '" + attributeValue
							+ "' checkbox selected");

					System.out.println("Filter-> '" + strLeftNavigationFtr + "' Attribute value-> '" + attributeValue
							+ "' checkbox selected");

					SearchResultPage.checkBox_attributeValue(attributeValue, ftrRandomIndex, atrRandomIndex);

					Thread.sleep(5000);

					if (isSingleFilterApply) {
						break;
					}

					loopCount++;
				}
			}
		}

		return selectedAttributeValueList;
	}

	public static  ArrayList<String> listOfFiltersPresentAtFirstPage(Set<String> filtersNameSet)
			throws ParseException, Exception {

		ArrayList<String> filterPresentAtHeroAttributeSectionList = new ArrayList<String>();

		List<WebElement> productHeroAttributeSectionList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList")
						+ PropertyLoader.getInstance().getProperty("SearchResultPage.HeroAttributeSectionList")));

		if (!(productHeroAttributeSectionList.isEmpty())) {
			for (int i = 1; i <= productHeroAttributeSectionList.size(); i++) {

				List<WebElement> attributeNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "[" + i
								+ "]" + PropertyLoader.getInstance()
										.getProperty("SearchResultPage.ProductHeroAttributeSection.AttributeName")));
				for (int j = 0; j < attributeNameList.size(); j++) {
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), attributeNameList.get(j));
					// ***
					String strAttributeName = attributeNameList.get(j).getText().toLowerCase();
					if (filtersNameSet.contains(strAttributeName)) {

						if (!(filterPresentAtHeroAttributeSectionList.contains(strAttributeName))) {
							filterPresentAtHeroAttributeSectionList.add(strAttributeName);
						}
					}
				}

			}
		}
		return filterPresentAtHeroAttributeSectionList;
	}

	public static  void verityFiltersAttributeValuesPresentAtSearchResultPage(
			ArrayList<String> ftrPresentAtHeroAttributeSectionList, SoftAssert objSA,
			Multimap<String, String> selectedAttributeWithFilterNameList) throws ParseException, Exception {
		Collection<String> filterAttributeValues;
		boolean isAppliedFilterValueMatch;
		String attributeValue = "";
		String strItemPrice = "";
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList");
		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductGridXpath));
		for (String filterPLP : ftrPresentAtHeroAttributeSectionList) {
			System.out.println("filterAtPLP--> " + filterPLP);

			filterAttributeValues = selectedAttributeWithFilterNameList.get(filterPLP);

			Reporter.log("Search result page>>> Verify filter---> '" + filterPLP + "' having values ---> "
					+ filterAttributeValues);

			for (int i = 1; i <= productGridList.size(); i++) {
				strProductGridXpath = strProductGridXpath + "[" + i + "]";
				switch (filterPLP) {
				case "Price":

					boolean isNameContainsPkg = SearchResultPage
							.get_SearchResultPageItemNameElement(strProductGridXpath).getText().toLowerCase()
							.contains("Pkg".toLowerCase());

					try {
						if (isNameContainsPkg) {
							strItemPrice = SearchResultPage.get_SearchedPkgedItemSingleQty(strProductGridXpath)
									.getText().replaceAll("[^\\d.]+", "");

						} else {
							strItemPrice = SearchResultPage.get_ItemPrice(strProductGridXpath).getText();

							if (strItemPrice.contains("Notify me when")) {
								strItemPrice = SearchResultPage.get_SearchedOutOfStockItemPrice(strProductGridXpath)
										.getText().replaceAll("[^\\d.]+", "");

							} else if (strItemPrice.contains("See price")) {

								continue;

							} else {
								strItemPrice = SearchResultPage.get_ItemPrice(strProductGridXpath).getText()
										.replaceAll("[^\\d.]+", "");
							}
						}
					} catch (Exception e) {
						System.out.println("Item price not found on page");
					}

					isAppliedFilterValueMatch = isValueInRangeFromMultipleRanges(filterAttributeValues, strItemPrice);

					// if (isFilterContainsMultipleValues) {
					//
					// if (!isAppliedFilterValueMatch) {
					// continue;
					// }
					// }

					// if (!isAppliedFilterValueMatch) {
					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "PLPLeftfiltersTc" + "ItemPricePLP-> " +
					// strItemPrice);
					// }

					objSA.assertTrue(isAppliedFilterValueMatch,
							"Search result page >>> Grid view=> Apllied filter-> '" + filterPLP
									+ "' Attribute value-> '" + strItemPrice + " With selected range-> "
									+ filterAttributeValues + "' match");

					break;
				case "Availability":

					String shippingDaysInfo = SearchResultPage.get_ShippingDaysInfo(i).getText();

					attributeValue = shippingDaysInfo;

					for (String attributeValueAppliedFtr : filterAttributeValues) {

						System.out.println("attributeValueFtr-> " + attributeValueAppliedFtr);
						if (attributeValueAppliedFtr.contains(
								PropertyLoader.getInstance().getProperty("SearchResultPage.SameDayShippingInfoText"))) {

							isAppliedFilterValueMatch = shippingDaysInfo.contains(PropertyLoader.getInstance()
									.getProperty("SearchResultPage.SameDayShippingInfoText"));

						} else {

							isAppliedFilterValueMatch = shippingDaysInfo.equalsIgnoreCase(attributeValueAppliedFtr);

						}

						objSA.assertTrue(isAppliedFilterValueMatch,
								"Search result page >>> Grid view=> Apllied filter-> '" + filterPLP
										+ "' Attribute value-> '" + shippingDaysInfo + " With selected filter value -> "
										+ attributeValueAppliedFtr + "' match");

					}
					break;
				default:

					List<WebElement> attributeNameList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList") + "["
									+ i + "]" + PropertyLoader.getInstance().getProperty(
											"SearchResultPage.ProductHeroAttributeSection.AttributeName")));
					for (int j = 0; j < attributeNameList.size(); j++) {
						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), attributeNameList.get(j));

						if (CommonMethods.getStringTrimmingSpaces(filterPLP).equalsIgnoreCase(
								CommonMethods.getStringTrimmingSpaces(attributeNameList.get(j).getText()))) {

							List<WebElement> attributeValueList = CommonMethods.getAllElements(getInstance().getDriver(), By
									.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList")
											+ "[" + i + "]" + PropertyLoader.getInstance().getProperty(
													"SearchResultPage.ProductHeroAttributeSection.AttributeValue")));

							attributeValue = attributeValueList.get(j).getText().toLowerCase();
							System.out.println("attributeValuePLP-> " + attributeValue);

							isAppliedFilterValueMatch = filterAttributeValues.contains(attributeValue);

							// if (isFilterContainsMultipleValues) {
							//
							// if (!isAppliedFilterValueMatch) {
							// continue;
							// }
							// }

							// if (!isAppliedFilterValueMatch) {
							// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
							// "PLPLeftfiltersTc" + "attributeValuePLP-> " +
							// attributeValue);
							// }

							objSA.assertTrue(isAppliedFilterValueMatch,
									"Search result page >>> Grid view=> Apllied filter-> '" + filterPLP
											+ "' Attribute value-> '" + attributeValue
											+ " With selected filter value/values -> " + filterAttributeValues
											+ "' match");

							break;
						}

					}
					break;
				}

			}

		}
	}

	public static  boolean isValueInRangeFromMultipleRanges(Collection<String> filterAttributeValues, String strValue)
			throws ParseException {

		ArrayList<Double> rangeValuesList = new ArrayList<Double>();

		for (String string : filterAttributeValues) {

			String trimmedValue = CommonMethods.getStringTrimmingSpaces(string);
			if (trimmedValue.contains("-")) {
				rangeValuesList.add(Double.valueOf(
						trimmedValue.substring(trimmedValue.indexOf(trimmedValue.charAt(0)), trimmedValue.indexOf('-'))
								.replaceAll("[$,\\s+]", "").trim()));
				rangeValuesList.add(Double.valueOf(
						trimmedValue.substring(trimmedValue.indexOf("-") + 1).replaceAll("[$,\\s+]", "").trim()));

			} else if (trimmedValue.contains(PropertyLoader.getInstance()
					.getProperty("SearchResultPage.LeftFilters.MorethanFilterAttributeText"))) {

				rangeValuesList.add(Double.valueOf(trimmedValue.replaceAll("[$,A-Z,a-z]", "")) + 1);
				rangeValuesList.add(1000000.00);

			} else if (trimmedValue.contains(PropertyLoader.getInstance()
					.getProperty("SearchResultPage.LeftFilters.AsandaboveFilterAttributeText"))) {
				rangeValuesList.add(Double.valueOf(trimmedValue.replaceAll("[$,A-Z,a-z]", "")));
				rangeValuesList.add(10000.00);
			} else if (trimmedValue.contains(PropertyLoader.getInstance()
					.getProperty("SearchResultPage.LeftFilters.LessthanFilterAttributeText"))) {
				rangeValuesList.add(Double.valueOf(trimmedValue.replaceAll("[$,A-Z,a-z]", "")) - 1);
				rangeValuesList.add(0.1);

			}
		}
		Collections.sort(rangeValuesList);

		String min = Collections.min(rangeValuesList).toString();
		String max = Collections.max(rangeValuesList).toString();

		boolean isValueInRange = Double.valueOf(strValue) >= Double.valueOf(min)
				&& Double.valueOf(strValue) <= Double.valueOf(max);

		return isValueInRange;
	}

	public static  void verifyFiltersAttributeValuesPresentAtPDP(ArrayList<String> filterListPDP, SoftAssert objSA,
			Multimap<String, String> selectedAttributeWithFilterNameList, boolean isNavigatetoPLP)
			throws ParseException {
		Collection<String> filterAttributeValues;
		boolean isAppliedFilterValueMatch = false;
		boolean isFilterContainsRange = false;
		String attributeValue = "";
		boolean isFilterContainsMultipleValues = false;
		boolean isAttributeNamePresentAtPDP = false;
		int pdpPageCount = 1;
		int checkCount = 0;

		String ftrPDP = "";
		ArrayList<String> selectedItemKeyList = new ArrayList<String>();
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList");
		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductGridXpath));

		int randomIndex = CommonMethods.getRandomInt(1, productGridList.size());
		strProductGridXpath = strProductGridXpath + "[" + randomIndex + "]";
		String itemKey = SearchResultPage.get_SearchResultPageItemKeyElement(strProductGridXpath).getText();
		selectedItemKeyList.add(itemKey);
		Reporter.log("Randomely Selected Product ItemKey--> " + itemKey);

		SearchResultPage.get_SearchResultPageItemNameElement(strProductGridXpath).click();

		for (String filterPDP : filterListPDP) {
			int loopCount = 1;
			ftrPDP = filterPDP;
			System.out.println("filterPDP--> " + filterPDP);

			filterAttributeValues = selectedAttributeWithFilterNameList.get(filterPDP);

			Reporter.log("PDP>>> Verify filter---> '" + filterPDP + "' having value ---> " + filterAttributeValues);

			if (pdpPageCount > 1 && isNavigatetoPLP && productGridList.size() > 1) {

				do {
					randomIndex = CommonMethods.getRandomInt(1, productGridList.size());

					itemKey = SearchResultPage.get_SearchResultPageItemKeyElement(strProductGridXpath).getText();

					loopCount++;
				} while (selectedItemKeyList.contains(itemKey) && loopCount < 5);
				if (!(selectedItemKeyList.contains(itemKey))) {
					selectedItemKeyList.add(itemKey);
				}
				Reporter.log("Randomely Selected Product ItemKey--> " + itemKey);

				SearchResultPage.get_SearchResultPageItemNameElement(strProductGridXpath).click();
			}
			isFilterContainsMultipleValues = filterAttributeValues.size() > 1;

			for (String ftrAttributeValue : filterAttributeValues) {

				boolean isSpecialPriceFilterApplied = CommonMethods.getStringTrimmingSpaces(filterPDP)
						.contains(PropertyLoader.getInstance()
								.getProperty("SearchResultPage.LeftFilters.SpecialPriceAttributeText"));

				if (isSpecialPriceFilterApplied) {

					isAppliedFilterValueMatch = CommonMethods
							.getStringTrimmingSpaces(ProductDetailsPage.get_SpecialPriceText().getText().toLowerCase())
							.contains(ftrAttributeValue.toLowerCase());

					if (!isAppliedFilterValueMatch) {
						continue;
					}

					objSA.assertTrue(isAppliedFilterValueMatch,
							"PDP >>> Apllied filter-> '" + filterPDP + "' Attribute value-> '" + ftrAttributeValue
									+ "' match with Search result page >>> selected filter value-> '"
									+ ftrAttributeValue + "'");

					isAttributeNamePresentAtPDP = true;
				}
				boolean isFreeShippingFilterApplied = CommonMethods.getStringTrimmingSpaces(filterPDP)
						.contains(PropertyLoader.getInstance()
								.getProperty("SearchResultPage.LeftFilters.FreeShippingAttributeText"));

				if (isFreeShippingFilterApplied) {

					String freeShippingTextPDP = ProductDetailsPage.get_freeShippingText().getText();

					isAppliedFilterValueMatch = CommonMethods.getStringTrimmingSpaces(filterPDP)
							.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(freeShippingTextPDP));

					objSA.assertTrue(isAppliedFilterValueMatch,
							"PDP >>> Apllied filter-> '" + filterPDP + "' Attribute value-> '" + freeShippingTextPDP
									+ "' match with Search result page >>> selected filter value-> '"
									+ ftrAttributeValue + "'");

					isAttributeNamePresentAtPDP = true;
				}
				if (!(isSpecialPriceFilterApplied || isFreeShippingFilterApplied)) {
					String isSpecificationsTabSelected = CommonMethods.getAttributeValue(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab")),
							PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.SpecificationTab.SelectAttribute"));

					if (!Boolean.valueOf(isSpecificationsTabSelected)) {
						ProductDetailsPage.click_SpecificationsTab();

					}

					CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
							.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList"), 10);

					List<WebElement> tableRowList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.SpecificationTab.TableRowList")));

					isFilterContainsRange = CommonMethods.getStringTrimmingSpaces(filterPDP)
							.contains(PropertyLoader.getInstance().getProperty("FilterContainsRangeText"));

					if (isFilterContainsRange) {

						filterPDP = filterPDP.substring(filterPDP.indexOf(filterPDP.charAt(0)),
								filterPDP.indexOf(PropertyLoader.getInstance().getProperty("FilterContainsRangeText")));
					}

					for (int j = 1; j <= tableRowList.size(); j++) {

						String attributeName = ProductDetailsPage.get_AttributeName(j).getText();

						if (CommonMethods.getStringTrimmingSpaces(filterPDP)
								.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(attributeName))) {
							attributeValue = ProductDetailsPage.get_AttributeValue(j).getText();
							if (isFilterContainsRange) {

								attributeValue = CommonMethods.getDecimalFromFraction(attributeValue);

								isAppliedFilterValueMatch = isValueInRangeFromMultipleRanges(filterAttributeValues,
										attributeValue);

							} else {

								isAppliedFilterValueMatch = ftrAttributeValue.equalsIgnoreCase(attributeValue);

								if (!isAppliedFilterValueMatch && isFilterContainsMultipleValues) {
									checkCount++;

									isAttributeNamePresentAtPDP = true;

									break;
								}

							}

							objSA.assertTrue(isAppliedFilterValueMatch,
									"PDP >>> Apllied filter-> '" + filterPDP + "' Attribute value-> '" + attributeValue
											+ "' match with Search result page >>> selected filter value-> '"
											+ ftrAttributeValue + "'");

							isAttributeNamePresentAtPDP = true;

							break;
						}

					}

					if (!isAppliedFilterValueMatch && filterAttributeValues.size() == checkCount) {
						objSA.assertTrue(isAppliedFilterValueMatch, "PDP >>> Apllied filter-> '" + filterPDP
								+ "' Attribute values-> '" + filterAttributeValues + "' match");

					}

					objSA.assertTrue(isAttributeNamePresentAtPDP,
							"PDP >>> Atttribute Name--> '" + ftrPDP + "' present");

				}

				if (isFilterContainsRange) {
					break;
				}
			}
			System.out.println("filterAttributeValuesAtPDP--> " + filterAttributeValues);

			if (productGridList.size() > 1 && isNavigatetoPLP) {
				getInstance().getDriver().navigate().back();
			}
			pdpPageCount++;
		}
	}

	public static  void verifySortByFunctionality(int iTestCaseRow)
			throws ParseException, Throwable, InterruptedException {
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_TestCaseName);
		String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_SearchKey_PROD_USA);

		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_PROD_CANADA);

		}
		navigateToSearchResultPageFromSearchBar_New(strItemKeyList);

		boolean isShareLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.Share"), 10);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.Share")), "Share");
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.Share.CopyLink")), "CopyLink");

		subTCList.add("Share link present Status =>" + isShareLinkPresent);
		objSA.assertTrue(isShareLinkPresent, "Share link present");

		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTab")),
				PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isListViewPresent)) {

			boolean isListViewTablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTable"), 15);
			subTCList.add("'List view' present status => " + isListViewTablePresent);
			objSA.assertTrue(isListViewTablePresent, "'List view' present");
			SearchResultPage.click_GridView();
		} else {
			SearchResultPage.click_ListView();
			boolean isListViewTablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTable"), 15);
			subTCList.add("'List view' present status => " + isListViewTablePresent);
			objSA.assertTrue(isListViewTablePresent, "'List view' present");
			SearchResultPage.click_GridView();
		}

		boolean isGridViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList"), 15);

		subTCList.add("'Grid view' present status => " + isGridViewPresent);
		objSA.assertTrue(isGridViewPresent, "'Grid view' present");

		boolean isSortByListBoxExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBox"), 15);

		if (isSortByListBoxExist) {
			SearchResultPage.click_SortByListBox();
		}

		Thread.sleep(3000);

		List<WebElement> allElements = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.SortByOptionsList")));

		ArrayList<String> currentOptions = new ArrayList<String>();
		for (WebElement element : allElements) {
			currentOptions.add(element.getAttribute("data-value"));
		}

		for (int i = 5; i <= 6; i++) {

			isSortByListBoxExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SortByListBox"), 2);

			if (isSortByListBoxExist) {
				SearchResultPage.click_SortByListBox();
			}

			String strSortListItem = SearchResultPage.get_SortByListBoxElements(i).getText().trim();

			if (strSortListItem == null) {
				SearchResultPage.click_SortByListBox();
				Thread.sleep(1000);
			}

			Reporter.log("Clicking on the ListBox item");
			SearchResultPage.click_SortByListBoxElements(i);

			System.out.println("Item Clicked=>" + strSortListItem);
			Reporter.log("Item Clicked=>" + strSortListItem);

			Thread.sleep(1000);

			Reporter.log("Verifying Sort Functionality with=> " + strSortListItem);

			switch (strSortListItem) {

			case "Most Relevant":
				break;

			case "Most Popular":
				break;

			case "Top Rated":
				break;

			case "Best Selling":
				break;

			case "Price Low to High":

				VerifyFilteredItemsByLowHight("LOW");
				break;

			case "Price High to Low":

				VerifyFilteredItemsByLowHight("HIGH");
				break;

			case "Sale":
				break;

			case "In Stock":
				break;

			case "New Arrivals":
				break;

			}
		}

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public static  void VerifyFilteredItemsByLowHight(String strFlag) throws InterruptedException, ParseException {
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList");
		String strItemPrice = "";
		ArrayList<Double> obtainedDollerList = new ArrayList<Double>();
		Thread.sleep(3000);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strProductGridXpath));
		List<WebElement> elementList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strProductGridXpath));

		ArrayList<Double> tempORIGINALObtainedDollerList;
		int elementCount = elementList.size();

		for (int i = 1; i <= elementCount; i++) {
			String strProductGrid = strProductGridXpath + "[" + i + "]";
			boolean isNameContainsPkg = SearchResultPage.get_SearchResultPageItemNameElement(strProductGrid).getText()
					.toLowerCase().contains("Pkg".toLowerCase());

			System.out.println("i=> " + i);
			try {
				if (isNameContainsPkg) {
					obtainedDollerList.add(Double.valueOf(SearchResultPage
							.get_SearchedPkgedItemSingleQty(strProductGrid).getText().replaceAll("[^\\d.]+", "")));

				} else {
					strItemPrice = SearchResultPage.get_ItemPrice(strProductGrid).getText();

					if (strItemPrice.contains("Notify me when")) {
						obtainedDollerList.add(Double.valueOf(SearchResultPage
								.get_SearchedOutOfStockItemPrice(strProductGrid).getText().replaceAll("[^\\d.]+", "")));

					} else if (strItemPrice.contains("See price in cart")) {

					} else if (strItemPrice.contains("Call for pricing")) {

					} else {
						obtainedDollerList.add(Double.valueOf(
								SearchResultPage.get_ItemPrice(strProductGrid).getText().replaceAll("[^\\d.]+", "")));
					}
				}
			} catch (Exception e) {
				System.out.println("Item price  not found on page");
			}
		}

		tempORIGINALObtainedDollerList = new ArrayList<Double>(obtainedDollerList);
		System.out.println("Before Sort tempORIGINALObtainedDollerList=>" + tempORIGINALObtainedDollerList);
		Reporter.log("Before Sort tempORIGINALObtainedDollerList=>" + tempORIGINALObtainedDollerList);

		String pageOriginalMax = Collections.max(tempORIGINALObtainedDollerList).toString();
		String pageOriginalMin = Collections.min(tempORIGINALObtainedDollerList).toString();

		String computedMax = "";
		String computedMin = "";

		if (strFlag == "HIGH") {

			Collections.sort(obtainedDollerList);
			Collections.reverse(obtainedDollerList);

			computedMax = Collections.max(obtainedDollerList).toString();

			System.out.println("After H->L Computed Sorted List =>    " + obtainedDollerList);
			Reporter.log("After H->L Computed Sorted List => " + obtainedDollerList);

			Assert.assertTrue((tempORIGINALObtainedDollerList.containsAll(obtainedDollerList)),
					"Order High to Low Matched");

			System.out.println(
					"Verifying computed Max Price => " + computedMax + " With Page Max Price => " + pageOriginalMax);
			Reporter.log(
					"Verifying computed Max Price => " + computedMax + " With Page Max Price => " + pageOriginalMax);

			Assert.assertTrue(pageOriginalMax.contains(computedMax), "Highest Sorting matched");

		} else {
			Collections.sort(obtainedDollerList);
			computedMin = Collections.min(obtainedDollerList).toString();

			System.out.println("After L->H Sort,Computed Sorted List=>    " + obtainedDollerList);
			Reporter.log("After L->H Sort,Computed Sorted List=> " + obtainedDollerList);

			Assert.assertTrue(tempORIGINALObtainedDollerList.containsAll((obtainedDollerList)),
					"Order Low to High Matched");

			System.out.println("Verifying computed Lowest Price=> " + computedMin + " With Page Lowest Price => "
					+ pageOriginalMin);
			Reporter.log("Verifying computed Lowest Price=> " + computedMin + " With Page Lowest Price => "
					+ pageOriginalMin);

			Assert.assertTrue(pageOriginalMin.contains(computedMin), "Lowest Sorting matched");
		}
	}

	public static  void searchKeywordAddToCartPlaceOrder(int iTestCaseRow) {
		int loopCount = 1;
		boolean isKeywordSectionPresent = false;

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_PROD_USA);

			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_PROD_USA);

			String strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_UAT_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Zip_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_UAT_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Zip_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_QA_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Zip_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_QA_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_PROD_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_AddressType);

			String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_FirstName);
			String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_LastName);
			String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_CardName);
			String companyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_CompanyName);
			String addressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Address1);
			String addressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Address2);
			String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_PhoneNumber);
			String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Extension);
			String CVV = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_CVC);
			String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Month);
			String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Year);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				searchSelectRandomKeyword(strItemKeyList);
				Thread.sleep(3000);
				addRandomProductWithUpdatedQty();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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
				searchSelectRandomKeyword(strItemKeyList);
				Thread.sleep(3000);
				addRandomProductWithUpdatedQty();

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
			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Complete order page' no address present--> first Add address -->");

				CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
						addressLine1, addressLine2, strZipCode, phoneNumber, extension, false, true, true);
			}
			Reporter.log("Verifying Payment Methods for " + paymentType);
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
						strZipCode);
			} else if (!isAddCardSectionExist && !isMainCVCExist) {
				CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, paymentType,
						inputRandomCardNoWithType, cardHolderName, addressLine1, addressLine2, CVV, month, year,
						strZipCode);
			}

			if (!(paymentType.equalsIgnoreCase("paypal"))) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static  void searchSelectRandomKeyword(String strItemKeyList) throws Throwable, ParseException {
		boolean isKeywordSectionPresent;
		String[] arraySearchElements = {};
		String criteria = null;
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");

		if (strItemKeyList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(strItemKeyList);

		} else {
			criteria = strItemKeyList;
		}
		if (!strItemKeyList.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		int intListLength = arraySearchElements.length;

		looplbl: for (int k = 0; k < intListLength; k++) {
			String SearchElement = arraySearchElements[k];

			Reporter.log("Searching for Item=> " + SearchElement);
			HomePage.enter_SearchBarTextBox(SearchElement);
			isKeywordSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Search.KeywordsSection"), 10);
			if (isKeywordSectionPresent) {
				break looplbl;
			}

		}
		List<WebElement> keywordOptionList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Search.KeywordsSection.KeywordsList")));
		int keywordOptionsCount = keywordOptionList.size();
		int randomIndex = CommonMethods.getRandomInt(0, (keywordOptionsCount - 1));
		if (keywordOptionsCount == 1)
			randomIndex = 0;
		WebElement keywordElement = keywordOptionList.get(randomIndex);
		String keywordName = keywordElement.getText();
		keywordElement.click();
		Reporter.log("Selected keyword option --> " + keywordName);
	}

	public static  String searchSelectRandomCategory(String strItemKeyList) throws Throwable, ParseException {
		boolean isCategorySectionPresent = false;
		String[] arraySearchElements = {};
		String criteria = null;
		String strSearchItemSection = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String categoryName = "";
		if (strItemKeyList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(strItemKeyList);

		} else {
			criteria = strItemKeyList;
		}
		if (!strItemKeyList.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		int intListLength = arraySearchElements.length;

		looplbl: for (int k = 0; k < intListLength; k++) {
			String SearchElement = arraySearchElements[k];

			Reporter.log("Searching for Item=> " + SearchElement);
			HomePage.enter_SearchBarTextBox(SearchElement);
			isCategorySectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Search.CategoriesSection"), 10);
			if (isCategorySectionPresent) {
				break looplbl;
			}

		}
		Assert.assertTrue(isCategorySectionPresent, "Search --> 'Category section' present");
		List<WebElement> categoryOptionList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Search.CategoriesSection.CategoriesList")));
		int keywordOptionsCount = categoryOptionList.size();
		int randomIndex = CommonMethods.getRandomInt(0, (keywordOptionsCount - 1));
		if (keywordOptionsCount == 1)
			randomIndex = 0;
		WebElement categoryElement = categoryOptionList.get(randomIndex);
		categoryName = categoryElement.getText();
		categoryElement.click();
		Reporter.log("Selected category option --> " + categoryName);
		System.out.println("Selected category option --> " + categoryName);
		return categoryName;
	}

	public static  void addRandomProductWithUpdatedQty() throws Throwable {
		boolean isAddToCartButtonPresent = false;
		int addToCartBtnSearchCount = 1;

		String strProductGridXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strQtyListBoxXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemQtyListBox");
		String strQtyTextFieldXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemQtyTextBox");
		String strQtyListBoxOptionsXpath = PropertyLoader.getInstance()
				.getProperty("SearchResultPage.SearchItemQtyListBox.QtyList");

		int randomIndex;
		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTab")),
				PropertyLoader.getInstance().getProperty("SearchResultPage.ListViewTabSelectAttribute"));

		SearchResultPage.click_GridView();
		Thread.sleep(2000);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strProductGridXpath));

		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductGridXpath));
		int productGridListCount = productGridList.size();
		do {
			randomIndex = CommonMethods.getRandomInt(1, productGridListCount);

			isAddToCartButtonPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strProductGridXpath + "[" + randomIndex + "]"
									+ PropertyLoader.getInstance().getProperty("SearchResult.AddToCart.Button.Xpath"),
							5);
			addToCartBtnSearchCount++;
		} while (!isAddToCartButtonPresent && addToCartBtnSearchCount <= 10);
		System.out.println("addToCartBtnSearchCount --> " + addToCartBtnSearchCount);
		Reporter.log("Selected product index --> " + randomIndex);
		String strProductGrid = strProductGridXpath + "[" + randomIndex + "]";
		CommonMethods.handleFeedBackSurveyPopup_New();
		SearchResultPage.get_SearchResultPageItemQtyElement(strProductGrid).click();
		strQtyTextFieldXpath = strProductGrid + strQtyTextFieldXpath;
		int updatedProductQty = CommonMethods.updateProductQty(false, 1, "QtyListBox", strQtyTextFieldXpath,
				strQtyListBoxOptionsXpath);

		SearchResultPage.click_SearchResultAddToCartButton(strProductGrid);
		SearchResultPage.click_ViewCartCheckOutButton();
	}

	public static  void searchCampaignKeyAddToCartPlaceOrder(int iTestCaseRow) {
		int loopCount = 1;
		boolean isKeywordSectionPresent = false;
		boolean isAddToCartButtonPresent = false;
		int addToCartBtnSearchCount = 0;
		String strSearchKey = "";
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Password_PROD_USA);

			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_PROD_USA);

			String strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_UAT_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Zip_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_UAT_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Zip_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_QA_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Zip_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_QA_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_SearchKey_PROD_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantVerifySearchResult_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifySearchResult_N24.Col_AddressType);

			String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_FirstName);
			String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_LastName);
			String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_CardName);
			String companyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_CompanyName);
			String addressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Address1);
			String addressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Address2);
			String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_PhoneNumber);
			String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Extension);
			String CVV = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_CVC);
			String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Month);
			String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifySearchResult_N24.Col_Year);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				// searchSelectRandomKeyword(strItemKeyList);

				do {
					strSearchKey = navigateToSearchResultPageFromSearchBar_New(strItemKeyList);

					isAddToCartButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("SearchResult.AddToCart.Button.Xpath"),
							5);
					addToCartBtnSearchCount++;
				} while (!isAddToCartButtonPresent && addToCartBtnSearchCount <= 10);
				System.out.println("addToCartBtnSearchCount --> " + addToCartBtnSearchCount);
				Thread.sleep(3000);

				strProductGridXpath = strProductGridXpath + "[" + 1 + "]";
				String strSearchProductItemKey = SearchResultPage.get_SearchResultPageItemKeyElement(strProductGridXpath).getText();

				strSearchProductItemKey = CommonMethods.getStringTrimmingSpaces(
						strSearchProductItemKey.substring(strSearchProductItemKey.lastIndexOf(" ")));
				strSearchProductItemKey = String.valueOf(CommonMethods.getNumericValue(strSearchProductItemKey));
				boolean isCampaignKeyPresent = strSearchKey.contains(strSearchProductItemKey);
				Assert.assertTrue(isCampaignKeyPresent,
						"Search with campaign key --> " + strSearchKey + "displayed proper result");
				CommonMethods.handleFeedBackSurveyPopup_New();
				addRandomProductWithUpdatedQty();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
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
				// searchSelectRandomKeyword(strItemKeyList);
				do {
					strSearchKey = navigateToSearchResultPageFromSearchBar_New(strItemKeyList);

					isAddToCartButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("SearchResult.AddToCart.Button.Xpath"),
							5);
					addToCartBtnSearchCount++;
				} while (!isAddToCartButtonPresent && addToCartBtnSearchCount <= 10);
				System.out.println("addToCartBtnSearchCount --> " + addToCartBtnSearchCount);
				Thread.sleep(3000);

				strProductGridXpath = strProductGridXpath + "[" + 1 + "]";
				String strSearchProductItemKey = SearchResultPage
						.get_SearchResultPageItemKeyElement(strProductGridXpath).getText();

				strSearchProductItemKey = CommonMethods.getStringTrimmingSpaces(
						strSearchProductItemKey.substring(strSearchProductItemKey.lastIndexOf(" ")));
				strSearchProductItemKey = String.valueOf(CommonMethods.getNumericValue(strSearchProductItemKey));
				boolean isCampaignKeyPresent = strSearchKey.contains(strSearchProductItemKey);
				Assert.assertTrue(isCampaignKeyPresent,
						"Search with campaign key --> " + strSearchKey + "displayed proper result");

				Thread.sleep(3000);
				CommonMethods.handleFeedBackSurveyPopup_New();
				addRandomProductWithUpdatedQty();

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
			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Complete order page' no address present--> first Add address -->");

				CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
						addressLine1, addressLine2, strZipCode, phoneNumber, extension, false, true, true);
			}
			Reporter.log("Verifying Payment Methods for " + paymentType);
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
						strZipCode);
			} else if (!isAddCardSectionExist && !isMainCVCExist) {
				CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, paymentType,
						inputRandomCardNoWithType, cardHolderName, addressLine1, addressLine2, CVV, month, year,
						strZipCode);
			}

			if (!(paymentType.equalsIgnoreCase("paypal"))) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static  void searchSelectRandomCategoryRedirectionToCategoryPage(int iTestCaseRow) throws Throwable {

		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantVerifySearchResult_N24.Col_SearchKey_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {

			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantVerifySearchResult_N24.Col_SearchKey_PROD_CANADA);

		}
		String strSelectedCategoryName = searchSelectRandomCategory(strItemKeyList);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PageTitle"), 30);
		String strPageTitle = CommonMethods
				.getElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("PageTitle")), "")
				.getText();
		Reporter.log("<--- Category page ---> Category name --> " + strPageTitle);
		Assert.assertTrue(strSelectedCategoryName.equalsIgnoreCase(strPageTitle),
				"category name --> search category section --> " + strSelectedCategoryName + " and category page -->"
						+ strPageTitle + " match");

	}

	public static String addSearchProductInWishList_V1(String ItemKeyList, String strWishListName,
			boolean isAddedToNewList, String strTestCase, String strEmailId, String strPassword) throws Throwable {
		String[] arraySearchElements = {};
		int intListLength;
		String criteria;
		String SearchElement;
		boolean isOutOfStockItemPresent = false;
		List<WebElement> qallItemResults = null;
		// String strSearchItemSection =
		// PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strSearchItemName = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath");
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
			boolean isWeAreSorryMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SorryWeAreNotAbleToFindMsg"),
					1);
			if (!isWeAreSorryMsgPresent) {
				qallItemResults = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strSearchItemGrid));
				int productListCount = qallItemResults.size();
				System.out.println("productListCount => " + productListCount);

				if (productListCount != 0) {

//					if (ConstantMain.Is_QA_Environment) {
//						Assert.assertFalse(productListCount == 1,
//								"Search --> " + SearchElement + "'Search result page' displayed");
//					}

					int randomProductIndex = CommonMethods.getRandomInt(1, productListCount);
					String strItemGrid = strSearchItemGrid + "[" + randomProductIndex + "]";
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strItemGrid + strSearchItemName, 5);

					isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strItemGrid
									+ PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"),
							1);

					boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(strItemGrid + strSearchItemName));

					// **In demand information label
					// isItemNameExist =
					// CommonMethods.isElementPresent(getInstance().getDriver(),
					// By.xpath(
					// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));

					System.out.println("isItemNameExist => " + isItemNameExist);

					if (isItemNameExist && !isOutOfStockItemPresent) {
						SearchResultPage.click_SearchedItemName(randomProductIndex);

					} else {
						System.out.println("'Out of stock' item selected.");
					}

				}

				strWishListName = ProductDetailsAction.addProductToList(strTestCase, strEmailId, strPassword,
						isAddedToNewList, strWishListName);
			} else {
				System.out.println("'We are sorry' message displayed.");
			}

		}
		return strWishListName;
	}

	public static String addSearchProductInWishList_V2(String strTestCase, String ItemKeyList, String strEmailId,
			String strPassword, String strWishListName, boolean isAddedToNewList, boolean isAllItemAddedToSameList)
			throws Throwable {
		String[] arraySearchElements = {};
		int intListLength;
		String criteria;
		String SearchElement;
		boolean isOutOfStockItemPresent = false;
		List<WebElement> qallItemResults = null;
		// String strSearchItemSection =
		// PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemSection");
		String strSearchItemGrid = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemGrildList");
		String strSearchItemName = PropertyLoader.getInstance().getProperty("SearchResultPage.SearchItemNameXpath");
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
			//CommonMethods.handleFeedBackSurveyPopup_New();
			SearchResultAction.navigateToSearchResultPageFromSearchBar(SearchElement);
			boolean isWeAreSorryMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.SorryWeAreNotAbleToFindMsg"),
					1);
			if (!isWeAreSorryMsgPresent) {
				qallItemResults = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(strSearchItemGrid));
				int productListCount = qallItemResults.size();
				System.out.println("productListCount => " + productListCount);

				if (productListCount != 0) {
//
//					if (ConstantMain.Is_QA_Environment) {
//						Assert.assertFalse(productListCount == 1,
//								"Search --> " + SearchElement + "'Search result page' displayed");
//					}

					int randomProductIndex = CommonMethods.getRandomInt(1, productListCount);
					String strItemGrid = strSearchItemGrid + "[" + randomProductIndex + "]";
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strItemGrid + strSearchItemName, 5);

					isOutOfStockItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strItemGrid
									+ PropertyLoader.getInstance().getProperty("SearchResultPage.OutofStockItemtext"),
							1);

					boolean isItemNameExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(strItemGrid + strSearchItemName));

					// **In demand information label
					// isItemNameExist =
					// CommonMethods.isElementPresent(getInstance().getDriver(),
					// By.xpath(
					// "//*[@class='productViews']//*[@class='productTileContainer']/div[1]/section/div[2]/a/p"));

					System.out.println("isItemNameExist => " + isItemNameExist);

					if (isItemNameExist && !isOutOfStockItemPresent) {
						SearchResultPage.click_SearchedItemName(randomProductIndex);

					} else {
						System.out.println("'Out of stock' item selected.");
					}

				}

				strWishListName = ProductDetailsAction.addProductToList_V2(strTestCase, strEmailId, strPassword,
						isAddedToNewList, isAllItemAddedToSameList, strWishListName);
			} else {
				System.out.println("'We are sorry' message displayed.");
			}

		}
		return strWishListName;
	}

}

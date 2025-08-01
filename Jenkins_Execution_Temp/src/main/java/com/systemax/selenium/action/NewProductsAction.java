package com.systemax.selenium.action;

import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;

import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.NewProductsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class NewProductsAction extends BaseClass {

	/** The methodeName. */
	// private static String methodeName = "";

	public  static void WidgetItemAddtoCartPlaceOrder(int iTestCaseRow) throws Throwable {

		
		Map<String, String> ProductDetails = new HashMap<String, String>();

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

		int loopCount = 1;

		try {
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);

				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);

			}

			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				HomePage.click_NewProducts();

				ProductDetails = navigateThroughSwipeCaresouleAddToCartProduct();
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
				HomePage.click_NewProducts();

				ProductDetails = navigateThroughSwipeCaresouleAddToCartProduct();
				SearchResultPage.click_ViewCartCheckOutButton();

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
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

			// CompleteOrderAction.RemoveExtraItemFromReviewOrder(ItemKeylist);
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _09July2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			Thread.sleep(1000);
			CompleteOrderAction.VerifyItemPresentAtReviewOrder(ProductDetails);
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

		} catch (Exception e) {
			Assert.fail(e.getMessage());

		}
	}

	public static  Map<String, String> navigateThroughSwipeCaresouleAddToCartProduct() throws Throwable {
		Map<String, String> ProductDetails = new HashMap<String, String>();
		String strCaresouleProductList = PropertyLoader.getInstance()
				.getProperty("NewProdutsPage.SwipeCaresoule.ProductList");
		String strCaresouleRightArrow = PropertyLoader.getInstance()
				.getProperty("NewProdutsPage.SwipeCaresoule.RightArrow");
		String strCaresouleLeftArrow = PropertyLoader.getInstance()
				.getProperty("NewProdutsPage.SwipeCaresoule.RightArrow");
		String strRecommandedProductQtyListbox = PropertyLoader.getInstance()
				.getProperty("NewProdutsPage.RecommandedProduct.Qtylistbox");
		String strRecommandedProductQtyList = PropertyLoader.getInstance()
				.getProperty("NewProdutsPage.RecommandedProduct.QtyList");
		navigateSwipeCaresoules(strCaresouleProductList, strCaresouleRightArrow, strCaresouleLeftArrow, 1);

		strCaresouleProductList = PropertyLoader.getInstance()
				.getProperty("NewProdutsPage.RecommandedProduct.SwipeCaresoule.ProductList");
		strCaresouleRightArrow = PropertyLoader.getInstance()
				.getProperty("NewProdutsPage.RecommandedProduct.SwipeCaresoule.RightArrow");
		strCaresouleLeftArrow = PropertyLoader.getInstance()
				.getProperty("NewProdutsPage.RecommandedProduct.SwipeCaresoule.LeftArrow");

		int caresouleProductCount = navigateSwipeCaresoules(strCaresouleProductList, strCaresouleRightArrow,
				strCaresouleLeftArrow, 2);
		int randomCaresouleTile = CommonMethods.getRandomInt(2, caresouleProductCount);
		Reporter.log("<-- Select product having index '" + randomCaresouleTile + "' from recommanded caresoule -->");
		for (int i = 1; i <= randomCaresouleTile; i++) {
			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("NewProdutsPage.RecommandedProduct.SwipeCaresoule.RightArrow")),
					"Recommanded Caresoule Right Arrow");
		}

		String strRecommandedProductName = NewProductsPage.get_RecommandedCaresouleProductName().getText();
		Reporter.log("Recommanded caresoule --> Selected product name --> " + strRecommandedProductName);

		String strRecommandedProductKey = NewProductsPage.get_RecommandedCaresouleProductKey().getText();
		strRecommandedProductKey = strRecommandedProductKey.substring(strRecommandedProductKey.indexOf("#") + 1).trim();
		ProductDetails.put(strRecommandedProductKey, strRecommandedProductName);
		Reporter.log("Recommanded caresoule --> Selected product key --> " + strRecommandedProductKey);
		System.out.println("strRecommandedProductKey------> " + strRecommandedProductKey);

		int randomQty = CommonMethods.getRandomInt(2, 10);
		CommonMethods.select_ItemFromList(strRecommandedProductQtyListbox, strRecommandedProductQtyList, "", randomQty);

		NewProductsPage.click_RecommandedProductAddToCart();
		return ProductDetails;
	}

	public static  int navigateSwipeCaresoules(String strCaresouleProductList, String strCaresouleRightArrow,
			String strCaresouleLeftArrow, int loopCount) throws ParseException, InterruptedException {
		Reporter.log("  ");
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strCaresouleProductList, 30);
		List<WebElement> CaresouleProductList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strCaresouleProductList));
		int caresouleProductCount = CaresouleProductList.size();
		Reporter.log("<--- Number of products in swipe caresoule --> " + caresouleProductCount);
		if (caresouleProductCount > 3) {
			Reporter.log("Navigate through swipe caresoule..");
			for (int i = 1; i <= caresouleProductCount; i++) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strCaresouleRightArrow));
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCaresouleRightArrow), "Caresoule Right Arrow");

			}
			for (int i = 1; i <= caresouleProductCount; i++) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strCaresouleLeftArrow));
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCaresouleLeftArrow), "Caresoule Left Arrow");
				boolean isPlaybuttonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("NewProdutsPage.VideoBannerPlayButton"),
						10);
				if (isPlaybuttonPresent && loopCount == 1) {
					Reporter.log("Templete play button present");
					NewProductsPage.click_VideoBannerPlay();
					Thread.sleep(2000);
					NewProductsPage.click_VidewTempleteCrossIcon();

				}

			}

		}
		Reporter.log("  ");
		return caresouleProductCount;

	}

}

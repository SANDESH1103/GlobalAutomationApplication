package com.systemax.selenium.action;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.SetMultimap;
import com.systemax.selenium.constants.ConstantItemCountVerification;
import com.systemax.selenium.constants.ConstantLTLProductDetails;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantProductDetailsCustomerReview;
import com.systemax.selenium.constants.ConstantProductDetailsCustomerReview_N24;
import com.systemax.selenium.constants.ConstantProductDetailsPage_N24;

import com.systemax.selenium.constants.ConstantProductDetailsPage;

import com.systemax.selenium.constants.ConstantVerifyAccessoriesTab;
import com.systemax.selenium.constants.ConstantVerifyAddToCartFunctionality;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompareProductsAtpicGroupGridPage;
import com.systemax.selenium.page.CompleteOrderPage;

import com.systemax.selenium.page.LoginAtCheckoutPage;
import com.systemax.selenium.page.PLPProductListingPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ColorNamesFinder;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;

import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class ProductDetailsAction extends BaseClass {

	private static String strRecipientName = null;
	private static String strRecipientEmailID = null;
	private static String strSenderName = null;
	private static String strSenderEmailID = null;

	/** The methodeName. */
	// private static String methodeName = "";

	public static void VerifyProductDetailsInformation(int iTestCaseRow) throws Throwable {

		// CommonMethods.deleteAllItemsInShoppingCart();

		// getToProductDetails(iTestCaseRow);

		String ItemKeyList = CommonMethods.getInputDataString();
		int maxProductSearch = 1;
		int inputItemQty = 1;

		// String criteria;
		@SuppressWarnings("unused")
		Map<String, List<String>> mapGetArrays = new HashMap<String, List<String>>();
		mapGetArrays = CommonMethods.getToProductDetailsPage(ItemKeyList, maxProductSearch, inputItemQty);
		Thread.sleep(500);

		// String itemKey_Main =
		// CommonMethods.getitemKey_MainFromDescription().getAttribute("value").toString();
		String[] bits = CommonMethods.getItemKey_MainFromDescription().getText().split(":");
		String itemKey_Main = bits[bits.length - 1].trim();
		String strProductTitle = CommonMethods.getProductTitleFromDescription().getText();
		String strProductQty = CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
		String strProductItemNo = CommonMethods.getProductItemNoFromDescription().getText();
		String strProductPrice = CommonMethods.getProductPriceFromDescription().getText();

		String strInfo = "itemKey_Main=> " + itemKey_Main + " strProductTitle=> " + strProductTitle
				+ " strProductQty=> " + strProductQty + " strProductItemNo=> " + strProductItemNo
				+ " strProductPrice=> " + strProductPrice;

		System.out.println(strInfo);
		Reporter.log(strInfo);

		Assert.assertTrue(!itemKey_Main.isEmpty(), "ItemKey_Main Found");
		Assert.assertTrue(!strProductTitle.isEmpty(), "ProductTitle Found");
		Assert.assertTrue(!strProductQty.isEmpty(), "ProductQty Found");
		Assert.assertTrue(!strProductItemNo.isEmpty(), "ProductItemNo Found");
		Assert.assertTrue(!strProductPrice.isEmpty(), "ProductPrice Found");

	}

	@SuppressWarnings("unused")
	public static void VerifyProductDetailsMultipleAddtoCart(int iTestCaseRow) throws Throwable {

		// CommonMethods.logInLink().click();
		CommonMethods.LoginAndContinueClick();

		// deleteing all items in Shopping Cart.
		CommonMethods.deleteAllItemsInShoppingCart();

		double TotalProductAmount = 0;
		while (iTestCaseRow >= 1) {
			Thread.sleep(1000);
			System.out.println("iTestCaseRow=>" + iTestCaseRow);

			String testCaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantItemCountVerification.Col_TestCaseName);

			Reporter.log(" Verify Add to Cart Functionality");
			getToProductDetails(iTestCaseRow);
			Thread.sleep(1000);

			String itemKey_Main = CommonMethods.getItemKey_MainFromDescription().getAttribute("value").toString();
			String strProductTitle = CommonMethods.getProductTitleFromDescription().getText();
			String strProductQty = CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
			String strProductItemNo = CommonMethods.getProductItemNoFromDescription().getText();
			String strProductPrice = CommonMethods.getProductPriceFromDescription().getText();

			int quantity = Integer.parseInt(strProductQty);
			double ProductAmount = CommonMethods.getNumericDollerAmount(strProductPrice);

			Reporter.log("ProductAmount => " + ProductAmount);

			TotalProductAmount = TotalProductAmount + ProductAmount;

			Reporter.log("The quanity is entered in the text box");
			Reporter.log("Clicking on Add to Cart Button ");
			CommonMethods.addToCart();

			Thread.sleep(1000);
			Reporter.log("The Add to Cart Button Clicked");

			Thread.sleep(1000);

			if ((iTestCaseRow > 1)) {
				Reporter.log("Clicking on AddToCarts Continue Button ");
				ProductDetailsPage.AddToCartContinueShopingBtn();
			}

			Thread.sleep(3000);
			iTestCaseRow--;
		}

		Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");
		CommonMethods.checkOutBtn();
		Reporter.log("The Checkout button at addtoCart Sidebar clicked");

		System.out.println("TotalProductAmount => " + TotalProductAmount);

		String strCartAmount = CommonMethods.getSubtotalAtShoppingCart().getText();
		double subtotalAtShoppingCartAmount = CommonMethods.getNumericDollerAmount(strCartAmount);
		System.out.println("subtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);

		boolean compareAmtFlag = false;
		// compareAmtFlag = updateQtyAndVerifySubTotalAmount(itemKey_Main,
		// searchedItem, productQtyfromCart,
		// productPricefromCartCart, subtotalAtShoppingCartAmount);

		Reporter.log(
				"Comparing " + Math.round(TotalProductAmount) + " with " + Math.round(subtotalAtShoppingCartAmount));

		compareAmtFlag = (Math.round(TotalProductAmount) == Math.round(subtotalAtShoppingCartAmount));

		Assert.assertTrue(compareAmtFlag, "Subtotal Matched after Update");

		Thread.sleep(2000);
		ProductDetailsPage.CheckOutBtn();
		Reporter.log("The Check out button clicked");

		Thread.sleep(2000);

		Reporter.log("Verifying Post Cheackoput Action");
		CommonMethods.postCheckoutAction();
		Reporter.log("The complete order button is clicked");

		Reporter.log("Clicking on homePage");
		LoginAtCheckoutPage.homePage().click();
	}

	@SuppressWarnings("unused")
	public static void ProductDetailsUpdateQty(int iTestCaseRow) throws Throwable {

		// CommonMethods.deleteAllItemsInShoppingCart();

		getToProductDetails(iTestCaseRow);

		Thread.sleep(500);

		String[] bits = CommonMethods.getItemKey_MainFromDescription().getText().split(":");
		String itemKey_Main = bits[bits.length - 1].trim();
		String strProductTitle = CommonMethods.getProductTitleFromDescription().getText();
		String strProductQty = CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
		String strProductItemNo = CommonMethods.getProductItemNoFromDescription().getText();
		String strProductPrice = CommonMethods.getProductPriceFromDescription().getText();

		int quantity = Integer.parseInt(strProductQty);
		String strProductQtyAtProductDetailsPage = String.valueOf(quantity + 1);

		double ProductAmount = CommonMethods.getNumericDollerAmount(strProductPrice);

		CommonMethods.getProductQtyFromDescription().clear();
		CommonMethods.getProductQtyFromDescription().sendKeys(strProductQtyAtProductDetailsPage);

		Thread.sleep(500);
		Reporter.log("The quanity is entered in the text box =>" + strProductQtyAtProductDetailsPage);

		Reporter.log("Clicking on Add to Cart Button ");
		CommonMethods.addToCart();

		Thread.sleep(500);
		Reporter.log("The Add to Cart Button Clicked");

		Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");
		CommonMethods.checkOutBtn();
		Reporter.log("The Checkout button at addtoCart Sidebar clicked");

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

	}

	public static boolean updateQtyAndVerifySubTotalAmount(String itemKey_Main, WebElement eleItemRow, int tempCartQty,
			double tempCartPrice, double tempSubTotalAmount) throws Throwable {

		boolean compareAmtFlag = false;

		// int increasedQty = tempCartQty + 1;
		// eleItemRow.findElement(By.xpath("//*[contains(@id,'qty_" +
		// itemKey_Main + "')]")).clear();
		// eleItemRow.findElement(By.xpath("//*[contains(@id,'qty_" +
		// itemKey_Main + "')]"))
		// .sendKeys(String.valueOf(increasedQty));

		// if (eleItemRow.findElement(By.xpath("//*[contains(@id,'cartUpd_" +
		// itemKey_Main + "')]")).isDisplayed()) {
		// eleItemRow.findElement(By.xpath("//*[contains(@id,'cartUpd_" +
		// itemKey_Main + "')]")).click();

		Thread.sleep(1000);

		double subtotalAtShoppingCartAmount = CommonMethods
				.getNumericDollerAmount(CommonMethods.getSubtotalAtShoppingCart().getText());
		System.out.println("After UpdatesubtotalAtShoppingCartAmount = " + subtotalAtShoppingCartAmount);
		if (Math.round(subtotalAtShoppingCartAmount) == Math.round(tempCartQty * tempCartPrice)) {

			compareAmtFlag = true;
		} else {
			compareAmtFlag = false;
			System.out.println("Update Button Not Found");
		}
		return compareAmtFlag;

	}

	@SuppressWarnings("unused")
	public static WebElement searchProductItemAtShoppingCartGrid(String itemKey_Cart) throws InterruptedException {

		Thread.sleep(1000);

		List<WebElement> tr_collection_Review = getInstance().getDriver()
				.findElements(By.xpath("//*[@id='cart-items-container']/div"));

		Reporter.log("NUMBER OF ROWS IN THIS TABLE = " + tr_collection_Review.size());
		System.out.println("NUMBER OF ROWS IN THIS TABLE = " + tr_collection_Review.size());
		int row_num, col_num;
		row_num = 1;
		WebElement retElement = null;
		for (WebElement trElement : tr_collection_Review) {
			if (trElement
					.findElement(By.xpath("//*[@id='cart-item-" + row_num + "'] //*[contains(@class,'item-number')]"))
					.getText().equalsIgnoreCase(itemKey_Cart)) {

				retElement = trElement;
				break;
			}
			row_num++;
		}
		return retElement;
	}

	public static void VerifyShoppingCartDetails(int iTestCaseRow, String testType) throws Throwable {

		String postalZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_PostalZipCode);

		if (!ConstantMain.Is_CA_Locale) {
			postalZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_PostalZipCode);
		} else {
			postalZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_CA_Zip);
		}

		getToProductDetails(iTestCaseRow);

		Thread.sleep(2000);

		Thread.sleep(2000);
		Reporter.log("The quanity is entered in the text box");

		Reporter.log("Clicking on Add to Cart Button ");
		CommonMethods.addToCart();

		Thread.sleep(2000);
		Reporter.log("The Add to Cart Button Clicked");

		ProductDetailsPage.AddItemsToCartBtn();

		Thread.sleep(3000);

		Reporter.log("The Checkout button on the popup clicked");

		if (testType == "Email") {
			Reporter.log("Verifying ShoppingCartEmailButton ");
			Reporter.log("Clicking on ShoppingCartEmailButton ");
			ProductDetailsPage.ShoppingCartEmailButton().click();

			sendAndVerifyEmail();

		} else if (testType == "Print") {

			Reporter.log("Verifying ShoppingCartPrintButton ");

			Thread.sleep(1000);

			String oldtab = getInstance().getDriver().getWindowHandle();

			// Reporter.log("Clicking on PrintOrderDetails ");
			// TrackOrdersOfExistingUserPage.clickPrintOrderDetails().click();
			Thread.sleep(1000);

			Reporter.log("Clicking on prodcutDetailsEmailButton ");
			ProductDetailsPage.ShoppingCartPrintButton().click();

			Thread.sleep(2000);

			ArrayList<String> newTab = new ArrayList<String>(getInstance().getDriver().getWindowHandles());

			System.out.println(" newTab Size=> " + newTab.size() + " newTab=> " + newTab);
			getInstance().getDriver().switchTo().window(newTab.get(newTab.size() - 1));

			String C = getInstance().getDriver().getCurrentUrl();
			System.out.println("C =>" + C);

			getInstance().getDriver().close();
			String A1 = getInstance().getDriver().switchTo().window(oldtab).getCurrentUrl();
			System.out.println(A1);

			Assert.assertTrue(C.contains("print"), "Print Functionality Verified");
			System.out.println("Print Functionality Verified");
		} else if (testType == "CalculateShipping") {
			Reporter.log("Verifying CalculateShipping ");

			ProductDetailsPage.calculateBtnSellers().click();
			Reporter.log("The Calculate shipping button is clicked");
			ProductDetailsPage.postalCodeTxtSellers().sendKeys(postalZipCode);
			Reporter.log(postalZipCode + " The postal code is entered");

			ProductDetailsPage.calculateShippingBtnSellers().click();
			Reporter.log("The calculate shipping button on the popup is clicked");

			Thread.sleep(2000);

			// Reporter.log("Verifying Postal code with Calculated Shippiong
			// amount on Product Details Page");
			//
			// Assert.assertTrue(ProductDetailsPage.calculatedShippingAmt().getText().contains(postalZipCode),
			// "Postal code is matched with Calculated Shippiong amount ");

			Reporter.log("Verifying Postal code with Calculated Shippiong amount on Product Details Page");

			System.out
					.println(" calculatedShippingAmt Text is " + ProductDetailsPage.calculatedShippingAmt().getText());
			String[] bits = ProductDetailsPage.calculatedShippingAmt().getText().split(" ");
			ProductDetailsPage.calculatedShippingAmt().getText().split(" ");
			String strDollerValue = "";

			strDollerValue = bits[bits.length - 1];
			strDollerValue = bits[bits.length - bits.length];

			System.out.println(" strDollerValue=> " + strDollerValue);
			System.out.println(" strDollerValue is " + CommonMethods.getNumericDollerAmount(strDollerValue));

			Assert.assertTrue(String.valueOf(CommonMethods.getNumericDollerAmount(strDollerValue)) != null,
					" Calculated Shippiong amount is verified ");

		}

		Thread.sleep(2000);
		ProductDetailsPage.CheckOutBtn();
		Reporter.log("The Check out button clicked");

		Thread.sleep(2000);

		Reporter.log("Verifying Post Cheackoput Action");
		CommonMethods.postCheckoutAction();
		Reporter.log("The complete order button is clicked");

		Reporter.log("Clicking on homePage");
		LoginAtCheckoutPage.homePage().click();

	}

	public static void ProductDetailsCustomerReview(int iTestCaseRow) throws Throwable {
		String ratingNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_RatingCount);
		getToProductDetails(iTestCaseRow);

		Thread.sleep(1000);
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='custReview']"))) {
			Reporter.log("Clicking on  Customer Review Button");
			ProductDetailsPage.CustomerReviewBtn();
			Reporter.log("The Customer Review Button Clicked");
		}

		Thread.sleep(1000);

		Reporter.log("Clicking on writereviewLnk");
		ProductDetailsPage.writereviewLnk();

		Reporter.log("The write review button clicked");
		Thread.sleep(1000);
		ProductDetailsPage.WriteReviewNickNameTxtbox().sendKeys("Parag Sanyasi");
		Thread.sleep(1000);
		ProductDetailsPage.WriteReviewEmailTxtbox().sendKeys("parag@yahoo.com");
		ProductDetailsPage.WriteReviewLocationTxtbox().sendKeys("Pune");
		ProductDetailsPage.WriteReviewTitleTxtbox().sendKeys("NOTE:- THIS IS AN AUTOMATED TEST REVIEW");
		ProductDetailsPage.WriteReviewRatingDropDown(Integer.valueOf(ratingNumber));
		ProductDetailsPage.WriteReviewWriteReviewTxtbox()
				.sendKeys("NOTE:- THIS IS AN AUTOMATED TEST REVIEW FROM QA-TEAM AND SHOULD NOT BE APPROVED");
		ProductDetailsPage.WriteReviewProsTxtbox().sendKeys("No Pros");
		ProductDetailsPage.WriteReviewConsTxtbox().sendKeys("No Cons");

		// Skipping this TestCases as it is QA only
		CommonMethods.skipTestCaseAs_QAOnly();

		ProductDetailsPage.WriteReviewSubmitBtn().click();
		Reporter.log("The review button on Write review is clicked");
		Reporter.log("The first review is written");
		Thread.sleep(2000);

		ProductDetailsPage.WriteReviewSubmitCloseBtn().click();
		Reporter.log("The close button on   review popup clicked");

		Thread.sleep(1000);

		Reporter.log("Verifying Read review ");
	}

	public static void ProductDetailsProductQA(int iTestCaseRow) throws Throwable {

		// CommonMethods.logInLink().click();
		CommonMethods.LoginAndContinueClick();

		getToProductDetails(iTestCaseRow);

		Thread.sleep(3000);
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='prodQA']"))) {
			Reporter.log("Clicking on Product QnA  Button");
			ProductDetailsPage.ProductQnABtn();
			Reporter.log("The Product QnA button clicked");
		}

		Thread.sleep(1000);

		Reporter.log("Clicking on askQuestionLnk");
		ProductDetailsPage.askQuestionLnk();

		Thread.sleep(1000);
		Assert.assertTrue(
				CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath("//*[contains(@id,'askQuestionUrl1')]/div/div[1]")),
				"Submit question pop up available");
		ProductDetailsPage.questionTxtbox()
				.sendKeys("What is the use of this Product. Note :- THIS IS QA TESTING QUESTION. CAN APPROVE ");
		Thread.sleep(1000);
		ProductDetailsPage.locationTxtbox().sendKeys("Newyork");

		if (!ProductDetailsPage.chkEmailOnPosted().isSelected()) {
			ProductDetailsPage.chkEmailOnPosted().click();
		}

		if (!ProductDetailsPage.chkEmailOnAnswered().isSelected()) {
			ProductDetailsPage.chkEmailOnAnswered().click();
		}

		ProductDetailsPage.QuestionSubmitBtn().click();
		Reporter.log("The Submit Question Button is clicked");

		Thread.sleep(2000);

		ProductDetailsPage.QuestionSubmitPopupCloseBtn().click();
		Reporter.log("The QuestionSubmitPopupCloseBtn is clicked");

	}

	public static void ProductDetailsWarrenty(int iTestCaseRow) throws Throwable {

		getToProductDetails(iTestCaseRow);

		Thread.sleep(3000);
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='warranty']"))) {
			Reporter.log("Clicking Warranty Button");
			ProductDetailsPage.WarrantyBtn();
			Reporter.log("The Warranty Button Clicked");
		}

		Thread.sleep(2000);

		Reporter.log("The quanity is entered in the text box");

		Reporter.log("Clicking on Add to Cart Button ");
		CommonMethods.addToCart();

		Reporter.log("The Add to cart button clicked");

		String itemValue = ProductDetailsPage.FirstItemFound().getAttribute("ga_eecomid").toString();

		Reporter.log("Enter TextBox Value And Click Add");
		EnterTextValueAndClickAdd(itemValue, "2");

		Reporter.log("The Add to cart button next to quantity is clicked");

		Reporter.log("Enter TextBox Value And Click Add");
		EnterTextValueAndClickAdd(itemValue, "2");

		Reporter.log("The Add to cart button next quantity is clicked");
		ProductDetailsPage.AddToCartContinueShopingBtn();

		Reporter.log("The Continue Shopping Button on add to cart popup is clicked");
		ProductDetailsPage.flowCartBtn();

		Reporter.log("The shopping cart icon is clicked and the application navigated to shopping cart screen");
		ProductDetailsPage.addOnBtn();
		Reporter.log("The add on the shopping cart screen is clicked and the application navigated to add on popup ");

		Thread.sleep(1000);
		Reporter.log("On Add on Popup Enter TextBox Value And Click Add");
		EnterTextValueAndClickAdd(itemValue, "2");

		Reporter.log("The add to cart button next to quantity text box is clicked");

		Reporter.log("On Add on Popup Enter TextBox Value And Click Add");
		EnterTextValueAndClickAdd(itemValue, "3");

		Reporter.log("The add to cart button next to quantity is clicked");
		ProductDetailsPage.addOnBtnContinueBtn();

		Reporter.log("The continue button on add on popup is clicked and the navigated back to shopping cart sceeen");

		Thread.sleep(3000);

		ProductDetailsPage.saveCartBtn();
		Reporter.log("The Save cart button on shopping cart screen is clicked");

		Reporter.log("Continue for Post Login Steps");
		CommonMethods.LoginAndContinueClick();

	}

	public static void EnterTextValueAndClickAdd(String strItemvalue, String valuetoEnter) throws InterruptedException {

		ProductDetailsPage.ymalQuantityTxtBox(strItemvalue).clear();
		ProductDetailsPage.ymalQuantityTxtBox(strItemvalue).sendKeys(valuetoEnter);
		Reporter.log("The first quantity for you might also like is entered ");
		Thread.sleep(1000);
		ProductDetailsPage.ymalAddToCartBtn(strItemvalue).click();
	}

	public static void ProductDetailsPhotoVideoGallery(int iTestCaseRow) throws Throwable {

		getToProductDetails(iTestCaseRow);

		Thread.sleep(3000);
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='photos']"))) {
			Reporter.log("Clicking Photo Button ");
			ProductDetailsPage.ltlPhotoBtn();
			Reporter.log("The Photo Button Clicked");
		}

		Thread.sleep(1000);

		Thread.sleep(1000);

		Reporter.log("Clicking on  firstPhotoOfGallery");
		ProductDetailsPage.firstPhotoOfGallery();

		Reporter.log("Clicking on  firstPhotoAddToCartBtn");
		ProductDetailsPage.firstPhotoAddToCartBtn();

		Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");
		CommonMethods.checkOutBtn();
		Reporter.log("The Checkout button at addtoCart Sidebar clicked");

		Thread.sleep(2000);
		ProductDetailsPage.CheckOutBtn();
		Reporter.log("The Check out button clicked");

		Thread.sleep(2000);

		Reporter.log("Verifying Post Cheackoput Action");
		CommonMethods.postCheckoutAction();
		Reporter.log("The complete order button is clicked");

		Reporter.log("Clicking on homePage");
		LoginAtCheckoutPage.homePage().click();

	}

	public static void ProductDetailsPhotoVideoGalleryVerification(int iTestCaseRow, String strFlag) throws Throwable {

		getToProductDetails(iTestCaseRow);

		Thread.sleep(3000);
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='photos']"))) {
			Reporter.log("Clicking Photo Button ");
			ProductDetailsPage.ltlPhotoBtn();
			Reporter.log("The Photo Button Clicked");
		}

		Thread.sleep(1000);

		Thread.sleep(1000);

		if (strFlag.equalsIgnoreCase("Video")) {

			Reporter.log("Clicking on videoInGallery");
			ProductDetailsPage.videoInGallery();

			Thread.sleep(2000);

			Reporter.log("Verifying the Video Pop Up");
			Thread.sleep(1000);
			Assert.assertTrue(CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath("//*[contains(@class,'tab_video')]")), "Item contains Video");

			Thread.sleep(2000);

			Reporter.log("Closing the Video Pop Up");
			ProductDetailsPage.VideoPopupClose();
		} else if (strFlag.equalsIgnoreCase("Image")) {

			Reporter.log("Clicking on  firstPhoto Of Gallery");
			ProductDetailsPage.firstPhotoOfGallery();

			Reporter.log("Verifying the Image Pop Up");
			Thread.sleep(1000);
			Assert.assertTrue(CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath("//*[@id='popupBoxClose']/img")), "Item contains Image");

			Thread.sleep(2000);

			Reporter.log("Closing the Image Pop Up");
			ProductDetailsPage.ImagePopupClose();
		}

	}

	public static void VerifyFrequnetlyPurcahsedItemsDetails(int iTestCaseRow, String flagVerify) throws Throwable {

		if (flagVerify == "VerifyFRQProductDetails") {

			getToProductDetails(iTestCaseRow);

			// VerifyFrequnetlyPurcahsedItemsDetails();

			String strFre_PurchasedItemTitle = ProductDetailsPage.Fre_PurchasedItemName().getText();

			Reporter.log("Verifying click on FrequntlyPurchasedImage ");
			ProductDetailsPage.FrequntlyPurchasedImage().click();

			Thread.sleep(1000);
			verifyProductDetails(strFre_PurchasedItemTitle, "Title");
			getInstance().getDriver().navigate().back();

			Reporter.log("Verifying click on FrequntlyPurchasedTitle ");
			ProductDetailsPage.FrequntlyPurchasedTitle().click();

			Thread.sleep(1000);
			verifyProductDetails(strFre_PurchasedItemTitle, "Title");
			getInstance().getDriver().navigate().back();

			if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath("//*[@id='index_0']/div[2]/p[3]/a"))) {
				String reviewCount = ProductDetailsPage.FrequntlyPurchasedReviewLink().getText()
						.replaceAll("[^0-9]", "").toString();
				ProductDetailsPage.FrequntlyPurchasedReviewLink().click();

				Thread.sleep(1000);
				verifyProductDetails(reviewCount, "Reviewcount");
			}

			getInstance().getDriver().navigate().back();
		} else if (flagVerify == "VerifyNavagation") {
			VerifyLeftRightNavigation();
		}

	}

	public static void VerifyFrequnetlyPurcahsedItemsFunctionality(int iTestCaseRow) throws Throwable {

		CommonMethods.deleteAllItemsInShoppingCart();

		getToProductDetails(iTestCaseRow);
		String strFre_PurchasedItemTitle = ProductDetailsPage.Fre_PurchasedItemName().getText();

		Reporter.log("Functionality for Test the frequently Purchased item");
		// String strFre_PurchasedItemTitle;
		String strProductDetailsItemTitle;
		strFre_PurchasedItemTitle = ProductDetailsPage.Fre_PurchasedItemName().getText();
		strProductDetailsItemTitle = ProductDetailsPage.ProductDetailsItemName().getText();

		ProductDetailsPage.addToCartForFrequntlyPurchased();

		Thread.sleep(2000);

		ProductDetailsPage.AddToCartContinueShopingBtn();

		Thread.sleep(2000);

		Reporter.log("Clicking on Add to Cart Button ");
		CommonMethods.addToCart();

		Thread.sleep(2000);
		Reporter.log("The Add to Cart Button Clicked");

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='customizedProductCheckout']"))) {
			Reporter.log("Clicking on AddItemsToCart button ");
			ProductDetailsPage.AddItemsToCart();
			Reporter.log("The AddItemsToCart Button Clicked");
		} else {
			Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");
			CommonMethods.checkOutBtn();
			Reporter.log("The Checkout button at addtoCart Sidebar clicked");
			;
		}

		Thread.sleep(2000);

		Reporter.log("Verifying Items Name in Shopping cart");
		System.out.println("strProductDetailsItemName=> " + strProductDetailsItemTitle + " strFre_PurchasedItemName=> "
				+ strFre_PurchasedItemTitle);

		Assert.assertTrue(CommonMethods.searchProductItemAtShoppingCartGrid(strProductDetailsItemTitle).getText()
				.contains(strProductDetailsItemTitle), strProductDetailsItemTitle + " Available at Shopping Cart");

		Assert.assertTrue(CommonMethods.searchProductItemAtShoppingCartGrid(strFre_PurchasedItemTitle).getText()
				.contains(strFre_PurchasedItemTitle), strFre_PurchasedItemTitle + " Available at Shopping Cart");

		Thread.sleep(2000);
		ProductDetailsPage.CheckOutBtn();
		Reporter.log("The Check out button clicked");

		Thread.sleep(2000);

		Reporter.log("Verifying Post Cheackoput Action");
		CommonMethods.postCheckoutAction();
		Reporter.log("The complete order button is clicked");

		Reporter.log("Clicking on homePage");

		LoginAtCheckoutPage.homePage().click();

	}

	@SuppressWarnings("unused")
	public static void PDVerifyEmailAndPrint(int iTestCaseRow, String testType) throws Throwable {

		String postalZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_PostalZipCode);

		if (!ConstantMain.Is_CA_Locale) {
			postalZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_PostalZipCode);
		} else {
			postalZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_CA_Zip);
		}

		// CommonMethods.logInLink().click();
		CommonMethods.LoginAndContinueClick();

		getToProductDetails(iTestCaseRow);

		if (testType == "Email") {
			Reporter.log("Verifying prodcutDetails Email Functionality ");

			Reporter.log("Clicking on prodcutDetails Email Link ");
			ProductDetailsPage.prodcutDetailsEmailLink();

			sendAndVerifyEmail();

		} else if (testType == "Print") {
			Reporter.log("Verifying prodcutDetails Print Functionality ");

			String oldtab = getInstance().getDriver().getWindowHandle();

			String strPritnTxt = ProductDetailsPage.prodcutDetailsPrintLink().getAttribute("data-icon");
			System.out.println("PritnLink is=>" + strPritnTxt);

			Assert.assertTrue(!strPritnTxt.isEmpty(), "Print Button Exist");

			// Parag SanThis code is blocked as clicked on Print button lead to
			// selenium
			// to halted .

			// ProductDetailsPage.prodcutDetailsPrintLink().click();
			// System.out.println("ProdcutDetails Print Link Clicked and waiting
			// for 10 sec for Print window appeared...");
			// Thread.sleep(10000);

			// ArrayList<String> newTab = new
			// ArrayList<String>(getInstance().getDriver().getWindowHandles());
			// System.out.println("newTab Size=>" + newTab.size() + " newTab=>"
			// + newTab);

			// getInstance().getDriver().switchTo().window(newTab.get(newTab.size()
			// - 1));
			//
			// String C = getInstance().getDriver().getCurrentUrl();
			// System.out.println("C =>" + C);
			//
			// String A1 =
			// getInstance().getDriver().switchTo().window(oldtab).getCurrentUrl();
			// System.out.println(A1);
			// getInstance().getDriver().close();
			// Assert.assertTrue(C.contains("printProduct"), "Print
			// Functionality Verified");
			// System.out.println("Print Functionality Verified");

		} else if (testType == "CalculateShipping") {
			Reporter.log("Verifying CalculateShipping ");

			ProductDetailsPage.calculateBtnSellers().click();
			Reporter.log("The Calculate shipping button is clicked");
			ProductDetailsPage.postalCodeTxtSellers().sendKeys(postalZipCode);
			Reporter.log(postalZipCode + " The postal code is entered");

			ProductDetailsPage.calculateShippingBtnSellers().click();
			Reporter.log("The calculate shipping button on the popup is clicked");

			Thread.sleep(2000);

			Reporter.log("Verifying Postal code with  Calculated Shippiong amount on Product Details Page");

			Assert.assertTrue(ProductDetailsPage.calculatedShippingAmt().getText().contains(postalZipCode),
					"Postal code is matched with Calculated Shippiong amount ");

			Reporter.log("Verifying Postal code with Calculated Shippiong amount on Product Details Page");

			System.out
					.println(" calculatedShippingAmt Text is " + ProductDetailsPage.calculatedShippingAmt().getText());
			String[] bits = ProductDetailsPage.calculatedShippingAmt().getText().split(" ");
			ProductDetailsPage.calculatedShippingAmt().getText().split(" ");
			String strDollerValue = "";

			strDollerValue = bits[bits.length - 1];
			strDollerValue = bits[bits.length - bits.length];

			System.out.println(" strDollerValue=> " + strDollerValue);
			System.out.println(" strDollerValue is " + CommonMethods.getNumericDollerAmount(strDollerValue));

			Assert.assertTrue(String.valueOf(CommonMethods.getNumericDollerAmount(strDollerValue)) != null,
					" Calculated Shippiong amount is verified ");

			// CommonMethods.addToCart();
			// ProductDetailsPage.CheckOutBtn();
		}
	}

	public static void sendAndVerifyEmail() throws Throwable {
		Reporter.log("Sending Mail to Friend..");
		strRecipientName = PropertyLoader.getInstance().getProperty("recipientName");
		strRecipientEmailID = PropertyLoader.getInstance().getProperty("recipientEmailID");
		strSenderName = PropertyLoader.getInstance().getProperty("senderName");
		strSenderEmailID = PropertyLoader.getInstance().getProperty("senderEmailID");

		Reporter.log("Entering Receipent name=> " + strRecipientName);
		CompareProductsAtpicGroupGridPage.recipientName().clear();
		CompareProductsAtpicGroupGridPage.recipientName().sendKeys(strRecipientName);

		Reporter.log("Entering strRecipientName recipient EmailID=> " + strRecipientEmailID);
		ProductDetailsPage.recipientEmailID().clear();
		ProductDetailsPage.recipientEmailID().sendKeys(strRecipientEmailID);

		Reporter.log("Entering strRecipientName SenderName=> " + strSenderName);
		ProductDetailsPage.senderName().clear();
		ProductDetailsPage.senderName().sendKeys(strSenderName);

		Reporter.log("Entering Sender's EmailID => " + strSenderEmailID);
		ProductDetailsPage.senderEmailID().clear();
		ProductDetailsPage.senderEmailID().sendKeys(strSenderEmailID);

		Reporter.log("Clicking on Email Submit Button");
		ProductDetailsPage.emailSubmitBtn();
	}

	public static void verifyProductDetails(String strSearchItem, String searchByType) throws Throwable {

		Thread.sleep(1000);

		if (searchByType == "Title") {
			Assert.assertTrue(ProductDetailsPage.ProductDetailsTitle().getText().contains(strSearchItem),
					"ProductDetails Title Verified");

		} else if (searchByType == "Reviewcount") {

			System.out.println("Review Count=> "
					+ ProductDetailsPage.ProductDetailsReviewCount().getText().replaceAll("[^0-9]", ""));

			Assert.assertTrue(ProductDetailsPage.ProductDetailsReviewCount().getText().replaceAll("[^0-9]", "")
					.contains(strSearchItem), "ProductDetailsReview Count Verified");
		}

	}

	public static void VerifyLeftRightNavigation() throws InterruptedException {

		List<WebElement> allItemsIn = getInstance().getDriver().findElements(By.xpath(".//*[@id='addOnSlider']/li"));
		int intAllItemsIn = allItemsIn.size();
		boolean flagIsRewind = false, flagLeftVerified = false, flagRighttVerified = false;

		do {
			String leftDisabled = "";
			try {
				leftDisabled = ProductDetailsPage.leftArrow().getAttribute("disabled").toString();
			} catch (Throwable e) {
				System.out.println("left enabled");
			}

			String rightDisabled = "";
			try {
				rightDisabled = ProductDetailsPage.rightArrow().getAttribute("disabled").toString();
			} catch (Throwable e) {
				System.out.println("right enabled");
			}

			System.out.println(rightDisabled + "," + leftDisabled);

			if ((rightDisabled.equalsIgnoreCase("true") || leftDisabled.equalsIgnoreCase("")) && intAllItemsIn > 3
					&& flagIsRewind) {
				ProductDetailsPage.leftArrow().click();
				Thread.sleep(2000);

				try {
					leftDisabled = ProductDetailsPage.leftArrow().getAttribute("disabled").toString();
				} catch (Throwable e) {
					leftDisabled = "false";
					System.out.println("left enabled");
				}

				if (leftDisabled.equalsIgnoreCase("false")) {
					Reporter.log("Left and Right navigation passed");
					System.out.println("Left and Right navigation passed");
				} else {
					Reporter.log("Left navigation Verified");
					System.out.println("Left navigation Verified");
					flagLeftVerified = true;

				}
			} else {
				if ((leftDisabled.equalsIgnoreCase("true") || rightDisabled.equalsIgnoreCase("")) && intAllItemsIn > 3
						&& !flagIsRewind) {
					ProductDetailsPage.rightArrow().click();
					Thread.sleep(2000);

					try {
						rightDisabled = ProductDetailsPage.rightArrow().getAttribute("disabled").toString();
					} catch (Throwable e) {
						rightDisabled = "false";
						System.out.println("right enabled");
					}
					if (rightDisabled.equalsIgnoreCase("false")) {
						Reporter.log("Left and Right navigation passed");
						System.out.println("Left and Right navigation passed");
					} else {
						flagIsRewind = true;
						Reporter.log("Right navigation Verified");
						System.out.println("Right navigation Verified");
						flagRighttVerified = true;
					}
				}
			}
		} while (intAllItemsIn > 3 && !flagLeftVerified);

		Assert.assertTrue(flagRighttVerified && intAllItemsIn > 3,
				"Right navigation Verified for FrequentlyPurchasedItems");
		Assert.assertTrue(flagLeftVerified && intAllItemsIn > 3,
				"Left navigation Verified for FrequentlyPurchasedItems");
	}

	public static void VerifyDetailsAccessoriesTab(int iTestCaseRow) throws Throwable {

		Reporter.log("Launching 'Product Details' Page");
		Reporter.log("The quanity is entered in the text box");
		getToProductDetails(iTestCaseRow);

		Reporter.log("Verifying Accessories Button");

		Thread.sleep(3000);
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='accessories']"))) {
			Reporter.log("Clicking on Accessories Button");
			ProductDetailsPage.AccessoriesBtn();
			Reporter.log("The Accessories Button Clicked");
		}

		Thread.sleep(2000);

		Thread.sleep(2000);
		Reporter.log("The quanity is entered in the text box");

		Reporter.log("Clicking on Add to Cart Button ");
		CommonMethods.addToCart();

		Thread.sleep(2000);
		Reporter.log("The Add to Cart Button Clicked");

		Thread.sleep(5000);

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='customizedProductCheckout']"))) {
			Reporter.log("Clicking on AddItemsToCart button ");
			ProductDetailsPage.AddItemsToCart();
			Reporter.log("The AddItemsToCart Button Clicked");
		} else {
			Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");
			CommonMethods.checkOutBtn();
			Reporter.log("The Checkout button at addtoCart Sidebar clicked");
		}

		// Thread.sleep(5000);
		ProductDetailsPage.CheckOutBtn();
		Reporter.log("The Check out button clicked");

		Thread.sleep(2000);

		Reporter.log("Verifying Post Cheackoput Action");
		CommonMethods.postCheckoutAction();
		Reporter.log("The complete order button is clicked");

		Reporter.log("Clicking on homePage");
		LoginAtCheckoutPage.homePage().click();

	}

	public static void VerifyAllProductsfamilyfunctionality(int iTestCaseRow) throws Throwable {

		getToSearchResultPage(iTestCaseRow);

		String strForNItems = ProductDetailsPage.forNItemsforAllProductFamily().getText();

		int nItemCount = Integer.valueOf(strForNItems.replaceAll("[^0-9]", ""));

		System.out.println(" nItemCount from Link=> " + nItemCount);
		ProductDetailsPage.forNItemsforAllProductFamily().click();
		Thread.sleep(3000);

		// CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
		// By.xpath(".//*[@id='rowList_" + j + "']/td[1]/input"));

		// WebElement tbl =
		// getInstance().getDriver().findElement(By.xpath(".//*[@id='divShowmore']"));
		//
		// List<WebElement> qallItemResults =
		// tbl.findElements(By.tagName("tr"));
		// int itemCountOnGrid = qallItemResults.size();
		// itemCountOnGrid = itemCountOnGrid - 1;
		//
		int itemCountOnGrid = 0;
		itemCountOnGrid = CommonMethods.compareItemCountOnGridwithLinkCount(getInstance().getDriver(),
				By.xpath(".//*[@id='pictureGridContainer']/table"), By.xpath("//*[@id='copyright']"), nItemCount);
		System.out.println("Item Count On Grid => " + itemCountOnGrid);

		Reporter.log("product count in link " + nItemCount + " and  count on Grid " + itemCountOnGrid + " matches");
		Assert.assertTrue((nItemCount == itemCountOnGrid),
				"product count in link " + nItemCount + " and  count on Grid " + itemCountOnGrid + " matches");

		if (nItemCount == itemCountOnGrid) {
			Reporter.log("See all N number of items passed");
			System.out.println("See all N number of items passed");
		} else {
			Reporter.log("See all N number of items failed");
			System.out.println("See all N number of items failed");
		}
		Assert.assertTrue(nItemCount == itemCountOnGrid,
				"See all N number of items Verified with Prodcut Details page");

	}

	public static void ProductDetailsVerifyRateCustomerReviewLink(int iTestCaseRow) throws Throwable {

		getToSearchResultPage(iTestCaseRow);

		// String strForNItems =
		// ProductDetailsPage.forNItemsforAllProductFamily().getText();
		//
		// ProductDetailsPage.rateCustomerReviewLink().click();
		Thread.sleep(3000);

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='index_0']/div[2]/p[5]/a"))) {
			String reviewCount = ProductDetailsPage.rateCustomerReviewLink().getText().replaceAll("[^0-9]", "")
					.toString();
			ProductDetailsPage.rateCustomerReviewLink().click();

			Thread.sleep(1000);
			verifyProductDetails(reviewCount, "Reviewcount");
		}

	}

	public static void ProductDetailsVerifyScrollAndPageNavigation(int iTestCaseRow) throws Throwable {

		getToSearchResultPage(iTestCaseRow);

		// String strForNItems =
		// ProductDetailsPage.forNItemsforAllProductFamily().getText();
		//
		// ProductDetailsPage.rateCustomerReviewLink().click();
		Thread.sleep(3000);

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='index_0']/div[2]/p[5]/a"))) {
			String reviewCount = ProductDetailsPage.rateCustomerReviewLink().getText().replaceAll("[^0-9]", "")
					.toString();
			ProductDetailsPage.rateCustomerReviewLink().click();

			Thread.sleep(1000);
			verifyProductDetails(reviewCount, "Reviewcount");
		}

		// Write Code for Page Review

	}

	@SuppressWarnings("unused")
	public static void getToProductDetails(int iTestCaseRow) throws Throwable {
		String searchKey = null;
		if (!ConstantMain.Is_QA_Environment) {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_ProductKey);
		} else {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_ProductKey_QA);
		}

		String searchQty = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_Quantity);
		String ratingNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_RatingCount);
		System.out.println("The Product Key entered in the text box=> " + searchKey);
		Reporter.log("The Product Key entered in the text box=> " + searchKey);

		ProductDetailsPage.searchTxtBox().clear();
		ProductDetailsPage.searchTxtBox().sendKeys(searchKey);
		ProductDetailsPage.searchBtn();

		Thread.sleep(800);

		ProductDetailsPage.ProductDescLink();
		System.out.println("The Product desc link Clicked");
		Reporter.log("The Product desc link Clicked");
	}

	@SuppressWarnings("unused")
	public static void getToSearchResultPage(int iTestCaseRow) throws Throwable {
		String searchKey = null;
		if (!ConstantMain.Is_QA_Environment) {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_ProductKey);
		} else {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_ProductKey_QA);
		}

		String searchQty = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_Quantity);
		String ratingNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLTLProductDetails.Col_RatingCount);
		System.out.println("The Search String is " + searchKey);
		Reporter.log("The Product Key entered in the text box = " + searchKey);

		ProductDetailsPage.searchTxtBox().clear();
		ProductDetailsPage.searchTxtBox().sendKeys(searchKey);
		ProductDetailsPage.searchBtn();

		Thread.sleep(1000);

	}

	public static void VerifyAccessoriesTab(int iTestCaseRow) throws Throwable {

		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);

		if (!ConstantMain.Is_CA_Locale) {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);
		} else {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA_CA);
		}
		ProductDetailsPage.searchTxtBox().clear();
		Reporter.log("Searching for " + itemKey);
		ProductDetailsPage.searchTxtBox().sendKeys(itemKey);

		Reporter.log("Clicking on Search Button");
		ProductDetailsPage.searchBtn();

		Reporter.log("Clicking on product Discription");
		ProductDetailsPage.productDiscriptionLink().click();

		Reporter.log("Verifying Accessories Tab");
		if (CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='tabs']//*[contains(@data-tab,'the-accessories')]"))) {
			Reporter.log("The Accessories Tab is found ");
			Reporter.log("Clicking on Accessories Tab");
			ProductDetailsPage.accessoriesTab().click();

		} else {
			Reporter.log("The Accessories Tab is not found ");
		}

		VerifyElementsInRow();

	}

	public static WebElement VerifyElementsInRow() throws Throwable {
		int k = 2;
		List<WebElement> tr_collection_Lists;
		WebElement retElement = null;

		tr_collection_Lists = getInstance().getDriver()
				.findElements(By.xpath("//*[@class='tabs-accessories acc-parts']//*[@class='item']"));
		System.out.println("No of Rows => " + tr_collection_Lists.size());

		@SuppressWarnings("unused")
		int row_num, cnt;
		cnt = 0;
		row_num = 1;

		for (WebElement trElement : tr_collection_Lists) {
			boolean qtyElementFlag = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
					By.xpath("//*[@id='the-accessories']/div[" + k + "]/div[3]/input"));

			boolean addElementFlag = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
					By.xpath("//*[@id='the-accessories']/div[" + k + "]/div[3]/button"));

			if (qtyElementFlag || addElementFlag) {

				System.out.println("Item=> " + trElement.getText());
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='the-accessories']/div[" + k + "]/div[3]/input", 2);
				if (ProductDetailsPage.qtyTextBox(k).isDisplayed()) {
					Reporter.log("The Qty TextBox is found ");
				} else {
					Reporter.log("The Qty TextBox is not found ");
				}
				Assert.assertTrue(ProductDetailsPage.qtyTextBox(k).isDisplayed(), "The Qty TextBox is found");

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='the-accessories']/div[" + k + "]/div[3]/button", 2);
				if (ProductDetailsPage.addBtn(k).isDisplayed()) {

					Reporter.log("The Add Button is found ");

				} else {
					Reporter.log("The Add Button is not found ");
				}

				Assert.assertTrue(ProductDetailsPage.addBtn(k).isDisplayed(), "The Add Button is found");
			}

			row_num++;
			k++;
		}

		if (CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='the-accessories']/div[2]/div[3]/button"))) {
			System.out.println("Clicking on this Element=> ");
			ProductDetailsPage.firstElementAddBtn().click();

			Reporter.log("Clicking on checkout Btn...");
			CommonMethods.checkOutBtn();
		}

		return retElement;
	}

	public static void VerifyQAndATab(int iTestCaseRow) throws Throwable {

		String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);
		String question = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Question);
		String answer = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Answer);

		if (!ConstantMain.Is_CA_Locale) {
			username = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);
			// passWord = "newuser1";
			// password = "newuser10";

		} else {
			username = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA_CA);
			// password = "newuser10";
		}

		Reporter.log("Clicking on log in link");

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(username, password);

		ProductDetailsPage.searchTxtBox().clear();
		Reporter.log("Searching for " + itemKey);
		ProductDetailsPage.searchTxtBox().sendKeys(itemKey);

		Reporter.log("Clicking on Search Button");
		ProductDetailsPage.searchBtn();

		Reporter.log("Clicking on product Discription");
		ProductDetailsPage.productDiscriptionLink().click();

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath(("//*[@id='tabs']//*[contains(@data-tab,'the-qa')]")));

		String strProductQandAText = ProductDetailsPage.ProductQandATab().getText();
		System.out.println("Text==>" + strProductQandAText);
		if (strProductQandAText.contains("Product Q&A")) {
			System.out.println("User should navigate to Product Details Page Successfully");
			Reporter.log("User should navigate to Product Details Page Successfully");

		} else {

			Assert.assertTrue(strProductQandAText.contains("Product Q & A"),
					"User should able to see'Product Q and A tab' Successfully");
		}

		Reporter.log("Clicking on Product Q and A tab");
		ProductDetailsPage.ProductQandATab().click();

		CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.xpath("//*[@id='ask-question-btn']"));

		Reporter.log("Clicking on Ask Question Button");
		ProductDetailsPage.AskQuestionTab();

		Reporter.log("Entering Question");
		ProductDetailsPage.WriteQuestion().sendKeys(question);

		Reporter.log("Clicking on Email me when my Question is posted CheckBox");
		ProductDetailsPage.QuestionPostedEmailCheckBox().click();

		Reporter.log("Clicking on Email me when my Answer is posted CheckBox");
		ProductDetailsPage.AnswerPostedEmailCheckBox().click();

		ProductDetailsPage.EmailTextBox().clear();

		Reporter.log("Clicking on Submit Button");
		ProductDetailsPage.SubmitBtn().click();

		String errorTextMsg = ProductDetailsPage.EmailErrorTextBox().getText();
		System.out.println("Validation error message=>" + errorTextMsg);
		Reporter.log("Validation error message=>" + errorTextMsg);

		Assert.assertTrue(errorTextMsg.contains("Email is required"));

		Reporter.log("Entering Email id");
		ProductDetailsPage.EmailTextBox().sendKeys(username);

		Reporter.log("Clicking on Submit Button");
		ProductDetailsPage.SubmitBtn().click();
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='qa-details']/li[1]/div[1]/p",
				4);
		Reporter.log("Clicking on Answer this Question Button");
		ProductDetailsPage.AnswerThisQuestionTab();

		Reporter.log("Entering Answer");
		ProductDetailsPage.WriteAnswerTab().sendKeys(answer);

		Reporter.log("Clicking on Email me when my Answer is posted CheckBox");
		ProductDetailsPage.AnswerPostedEmailMeCheckBox().click();

		ProductDetailsPage.EmailTextBox().clear();

		Reporter.log("Clicking on Submit Button");
		ProductDetailsPage.SubmitBtn().click();

		String errorAnsTextMsg = ProductDetailsPage.EmailErrorTextBox().getText();
		System.out.println("Validation error=>" + errorAnsTextMsg);
		Reporter.log("Validation error=>" + errorAnsTextMsg);

		Assert.assertTrue(errorAnsTextMsg.contains("Email is required"));

		Reporter.log("Entering Email id");
		ProductDetailsPage.EmailTextBox().sendKeys(username);

		Reporter.log("Clicking on Submit Button");
		ProductDetailsPage.SubmitBtn().click();

	}

	public static void VerifyQAndATabLoginAtProductDetailsPage(int iTestCaseRow) throws Throwable {

		String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);
		String question = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Question);
		String answer = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Answer);

		if (!ConstantMain.Is_CA_Locale) {
			username = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);
			// passWord = "newuser1";
			// password = "newuser10";

		} else {
			username = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA_CA);
			// password = "newuser10";

		}

		ProductDetailsPage.searchTxtBox().clear();
		Reporter.log("Searching for " + itemKey);
		ProductDetailsPage.searchTxtBox().sendKeys(itemKey);

		Reporter.log("Clicking on Search Button");
		ProductDetailsPage.searchBtn();

		Reporter.log("Clicking on product Discription");
		ProductDetailsPage.productDiscriptionLink().click();

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath(("//*[@id='tabs']//*[contains(@data-tab,'the-qa')]")));

		String strProductQandAText = ProductDetailsPage.ProductQandATab().getText();
		System.out.println("Text==>" + strProductQandAText);
		if (strProductQandAText.contains("Product Q&A")) {
			System.out.println("User should navigate to Product Details Page Successfully");
			Reporter.log("User should navigate to Product Details Page Successfully");

		} else {

			Assert.assertTrue(strProductQandAText.contains("Product Q & A"),
					"User should able to see'Product Q and A tab' Successfully");
		}

		Reporter.log("Clicking on Product Q and A tab");
		ProductDetailsPage.ProductQandATab().click();

		CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.xpath("//*[@id='ask-question-btn']"));

		Reporter.log("Clicking on Ask Question Button");
		ProductDetailsPage.AskQuestionTab();

		boolean isLoginUsernameVisible = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='email']"));
		boolean isLoginUsernameVisible_CA = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='email-address-find']"));
		if (isLoginUsernameVisible) {
			System.out.println("User should navigate to Login Page Successfully");
			Reporter.log("User should navigate to Login Page Successfully");
			Reporter.log("Login to Site");
			LoginAtProductDetails(username, password);
		}
		if (isLoginUsernameVisible_CA) {
			System.out.println("User should navigate to Login Page Successfully");
			Reporter.log("User should navigate to Login Page Successfully");
			Reporter.log("Login to Site");
			LoginAtProductDetails(username, password);
		} else {
			Assert.assertTrue(isLoginUsernameVisible, "User should able to navigate to 'Login page' Successfully");
		}

		Reporter.log("Entering Question");
		ProductDetailsPage.WriteQuestion().sendKeys(question);

		Reporter.log("Clicking on Email me when my Question is posted CheckBox");
		ProductDetailsPage.QuestionPostedEmailCheckBox().click();

		Reporter.log("Clicking on Email me when my Answer is posted CheckBox");
		ProductDetailsPage.AnswerPostedEmailCheckBox().click();

		Reporter.log("Entering Email id=>" + username);
		ProductDetailsPage.EmailTextBox().sendKeys(username);

		Reporter.log("Clicking on Submit Button");
		ProductDetailsPage.SubmitBtn().click();

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='qa-details']/li[1]/div[1]/p",
				3);
		Reporter.log("Clicking on Answer this Question Button");
		ProductDetailsPage.AnswerThisQuestionTab();

		Reporter.log("Entering Answer");
		ProductDetailsPage.WriteAnswerTab().sendKeys(answer);

		Reporter.log("Clicking on Email me when my Answer is posted CheckBox");
		ProductDetailsPage.AnswerPostedEmailMeCheckBox().click();
		Reporter.log("Entering Email id=>" + username);
		ProductDetailsPage.EmailTextBox().sendKeys(username);

		Reporter.log("Clicking on Submit Button");
		ProductDetailsPage.SubmitBtn().click();

	}

	public static void VerifyViewAnswer(int iTestCaseRow) throws Throwable {

		String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);
		// String question = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAccessoriesTab.Col_Question);
		// String answer = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAccessoriesTab.Col_Answer);

		if (!ConstantMain.Is_CA_Locale) {
			username = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);
			// passWord = "newuser1";
			// password = "newuser10";

		} else {
			username = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA_CA);
			// password = "newuser10";

		}
		Reporter.log("Clicking on log in link");

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(username, password);

		ProductDetailsPage.searchTxtBox().clear();
		Reporter.log("Searching for " + itemKey);
		ProductDetailsPage.searchTxtBox().sendKeys(itemKey);

		Reporter.log("Clicking on Search Button");
		ProductDetailsPage.searchBtn();

		Reporter.log("Clicking on product Discription");
		ProductDetailsPage.productDiscriptionLink().click();

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath(("//*[@id='tabs']//*[contains(@data-tab,'the-qa')]")));

		String strProductQandAText = ProductDetailsPage.ProductQandATab().getText();
		System.out.println("Text==>" + strProductQandAText);
		if (strProductQandAText.contains("Product Q&A")) {
			System.out.println("User should navigate to Product Details Page Successfully");
			Reporter.log("User should navigate to Product Details Page Successfully");

		} else {

			Assert.assertTrue(strProductQandAText.contains("Product Q & A"),
					"User should able to see'Product Q and A tab' Successfully");
		}

		Reporter.log("Clicking on Product Q and A tab");
		ProductDetailsPage.ProductQandATab().click();

		CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.xpath("//*[@id='ask-question-btn']"));

		VerifyViewAnswer();

	}

	public static void VerifyViewAnswer() throws Throwable {
		System.out.println("Verifying view answer .... ");
		// sandy changes
		// boolean isView1AnswerExist =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==//*[contains(text(),'+ View 1 Answer')]", 5);
		// boolean isView1AnswerExist =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==//*[contains(text(),'+ View 1 Answer')]", 2);
		String answerCounts = getInstance().getDriver().findElement(By.xpath("//*[@id='the-qa']/div[2]/p")).getText();
		System.out.println("view answers= " + answerCounts);

		String count = answerCounts.substring(answerCounts.indexOf("and ") + 4, answerCounts.indexOf(" answers"));
		int k = Integer.parseInt(count);

		Reporter.log("Verifying view answer at Q and A section ");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='qa-details']//*[contains(text(),'+ View 1 Answer')]", 1);

		int row_num;
		row_num = 1;
		for (int i = 1; i < k; i++) {
			String strXpath = "//*[@id='qa-details']/li[ " + row_num + "]/div[1]/button";
			if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(strXpath))) {
				CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
						By.xpath(strXpath));
				String view1Answer = getInstance().getDriver()
						.findElement(By.xpath("//*[@id='qa-details']/li[ " + row_num + "]/div[1]/button")).getText();
				System.out.println("Clicking on view 1 answer=> " + view1Answer);

				// =============Start 1

				if (!view1Answer.contains("Not Answered Yet")) {

					// =============Start 1

					if (view1Answer.contains("View 1 Answer")) {
						getInstance().getDriver().findElement(By.xpath(strXpath)).click();

						String ansCount = view1Answer.substring(view1Answer.indexOf("View ") + 4,
								view1Answer.indexOf(" Answer"));
						Reporter.log("Number of view answers = " + ansCount);
						System.out.println("Number of view answers= " + ansCount);

					}
					if (view1Answer.contains("View 2 Answer")) {
						getInstance().getDriver().findElement(By.xpath(strXpath)).click();
						// Thread.sleep(1000);
						String ansCount = view1Answer.substring(view1Answer.indexOf("View ") + 4,
								view1Answer.indexOf(" Answer"));
						Reporter.log("Number of view answers = " + ansCount);
						System.out.println("Number of view answers= " + ansCount);
						break;
					}
				} else {
					i--;

				}
			}
			row_num++;
		}

		Reporter.log("View answer has been clicked successfully");
	}

	public static void LoginAtProductDetails(String Username, String Password) throws Throwable {
		try {
			String strPostLoginAskQuestionPopup = "";
			boolean isPostLoginAskQuestionTextMatched = false;

			boolean isAcctNotFoundMsgExist = false;
			String getCurrentUrl = getInstance().getDriver().getCurrentUrl();
			System.out.println("getCurrentUrl=> " + getCurrentUrl);

			Reporter.log("Verifying 'Login' Process with '" + Username + " / " + Password + "'");

			if (!ConstantMain.Is_CA_Locale) {
				CommonMethods.userNameTxtBox().sendKeys(Username);
				CommonMethods.passwordTxtBox().sendKeys(Keys.TAB);

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='no-account-msg']",
						1);

				// boolean isNoAccMsgText =
				// CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				// By.xpath("//*[@id=//*[@id='no-account-msg']"));
				isAcctNotFoundMsgExist = CommonMethods.noAccountFoundText().getText().trim().contains("not associated");

				CommonMethods.passwordTxtBox().sendKeys(Password);

				int cnt = 5;
				boolean isAskQuestionPopUpExist = false;
				do {
					System.out.println("cntCommon=> " + cnt);
					CommonMethods.loginBtn();
					Reporter.log("'Login' BUTTON Clicked");
					if (cnt > 0) {
						System.out.println("cnt thread Hit=> " + cnt);
						Thread.sleep(500);
					}
					cnt--;
					isAskQuestionPopUpExist = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==//*[@id='ask-question-frm']/h5╧xpath==//*[@id='your-question']", 1);

				} while (!(isAskQuestionPopUpExist) && cnt > 0);

				Reporter.log("isAcctNotFoundMsgExist=>" + isAskQuestionPopUpExist);

			} else {

				CommonMethods.userNameTxtBox_CA().sendKeys(Username);

				int cnt = 15;
				// sandy changes
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==//*[@id='sign-in'] //*[@class='continue']", 5
				while (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[@id='sign-in'] //*[@class='continue']", 2) && cnt > 0) {

					System.out.println("cntCommon=> " + cnt);
					CommonMethods.signInContinueFirstBtn();
					Thread.sleep(200);
					if (cnt > 10) {
						System.out.println("cnt thread Hit=> " + cnt);
						Thread.sleep(1000);
					}
					// Thread.sleep(200);
					cnt--;
				}
				CommonMethods.passwordTxtBoxFor_Canada().sendKeys(Password);
				CommonMethods.logInContinueSecondBtn();
				CommonMethods.waitForLoad(getInstance().getDriver());
			}

			Reporter.log("Verifying Post-login Screen...");
			if (!isAcctNotFoundMsgExist) {

				boolean flagPostLoginWriteQuestionPopup = true;

				Thread.sleep(1000);
				if (flagPostLoginWriteQuestionPopup) {

					flagPostLoginWriteQuestionPopup = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
							By.xpath("//*[@id='ask-question-frm']/h5"));
					// sandy changes
					// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					// "xpath==//*[@id='ask-question-frm']/h5", 5);
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//*[@id='ask-question-frm']/h5", 2);
					strPostLoginAskQuestionPopup = ProductDetailsPage.PostLoginAskQuestionPopUp().getText();

					isPostLoginAskQuestionTextMatched = strPostLoginAskQuestionPopup.contains("Ask A Question");

				} else {
					Assert.assertTrue(false, "User should navigate to 'Ask Question PopUp'window");
				}

				if (isPostLoginAskQuestionTextMatched) {
					System.out.println("User '" + Username + "' 'Logged In'Successfully");
					Reporter.log("User '" + Username + "' 'Logged In' Successfully");
				} else {
					Assert.assertTrue(false, " User 'Logged in' Successfully");
				}
			}

		} catch (InterruptedException e) {

			e.printStackTrace();
		}

	}

	public static void VerifyWarrantyTab(int iTestCaseRow) throws Throwable {

		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);

		if (!ConstantMain.Is_CA_Locale) {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA);
		} else {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_SearchKey_QA_CA);
		}

		ProductDetailsPage.searchTxtBox().clear();
		Reporter.log("Searching for " + itemKey);
		ProductDetailsPage.searchTxtBox().sendKeys(itemKey);

		Reporter.log("Clicking on Search Button");
		ProductDetailsPage.searchBtn();

		Reporter.log("Clicking on product Discription");
		ProductDetailsPage.productDiscriptionLink().click();

		boolean warrantyTab = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='tabs']/div[5]"));
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='tabs']/div[5]]"));
		Reporter.log("Verifying Warranty Tab");
		if (warrantyTab) {
			Reporter.log("The Warranty Tab is found ");
			ProductDetailsPage.warrantyTab().click();
			Assert.assertTrue(warrantyTab, "The Warranty tab is found");

		} else {
			Reporter.log("The Warranty Tab is not found ");
		}
		boolean warrantyAddprotection = CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='warranty-addcart-btn']"));
		Reporter.log("Verifying Warranty Add protection Btn");
		if (warrantyAddprotection) {
			Reporter.log("The Warranty Add protection Btn is found ");
			Assert.assertTrue(warrantyAddprotection, "The Warranty Add protection Btn is found");

		} else {
			Reporter.log("The Warranty Add protection Btn is not found ");
		}
	}

	public static void verifyUpdateQtyWithDifferentBrowser(int iTestCaseRow) throws Throwable {

		getToProductDetails(iTestCaseRow);
		String username = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_UserName_QA_CA);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAccessoriesTab.Col_Password_QA_CA);

		Thread.sleep(500);

		// String[] bits =
		// CommonMethods.getItemKey_MainFromDescription().getText().split(":");
		// String itemKey_Main = bits[bits.length - 1].trim();
		// String strProductTitle =
		// CommonMethods.getProductTitleFromDescription().getText();
		String strProductQty = CommonMethods.getProductQtyFromDescription().getAttribute("value").toString();
		// String strProductItemNo =
		// CommonMethods.getProductItemNoFromDescription().getText();
		// String strProductPrice =
		// CommonMethods.getProductPriceFromDescription().getText();

		int quantity = Integer.parseInt(strProductQty);
		String strProductQtyAtProductDetailsPage = String.valueOf(quantity + 1);

		// double ProductAmount =
		// CommonMethods.getNumericDollerAmount(strProductPrice);

		CommonMethods.getProductQtyFromDescription().clear();
		CommonMethods.getProductQtyFromDescription().sendKeys(strProductQtyAtProductDetailsPage);

		Thread.sleep(500);
		Reporter.log("The quanity is entered in the text box =>" + strProductQtyAtProductDetailsPage);

		Reporter.log("Clicking on Add to Cart Button ");
		CommonMethods.addToCart();

		Thread.sleep(500);
		Reporter.log("The Add to Cart Button Clicked");

		Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");
		CommonMethods.checkOutBtn();
		Reporter.log("The Checkout button at addtoCart Sidebar clicked");

		Thread.sleep(1000);

		Reporter.log("Closing Main URL");
		getInstance().getDriver().quit();

		Reporter.log("Qty verification");
		Reporter.log("");
		// Utils.OpenBrowserWithURL("");
		// getInstance().getDriver() = new FirefoxgetInstance().getDriver()();
		//

		// getInstance().getDriver() = Utils.OpenBrowser(iTestCaseRow);

		Utils.OpenBrowser(iTestCaseRow);

		Utils.OpenBrowserWithURL("http://qagecmsus.systemax.com");

		Reporter.log("Login to Site");
		CommonMethods.LoginAndContinueClick(username, password);

		Thread.sleep(2000);

	}

	// Parag New Website from 6 July 2022

	public static void AddToList(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
				ConstantVerifyAddToCartFunctionality.Col_TestCaseName);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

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

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		if (ConstantMain.Is_CA_Locale) {
			CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		}

		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		ViewCartAction.deleteAllItemsInShoppingCart();

		// SearchResultAction.getDataFromSearchBar(itemKey);

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1("INPUT-USA-QAPRODDifferent_TypeItemList", 1, 1);

		Thread.sleep(500);

		selectListType("NEWLIST", strTestCaseName, userName, password);

		// getInstance().getDriver().navigate().refresh();
		// Reporter.log("Refreshing Page ");

		Thread.sleep(2000);

		selectListType("EDITLIST", strTestCaseName, userName, password);

		// ============================================================================================================================================================

		//
		// cartLst = "NewcartLst_" + CommonMethods.getCurrentDateTime();
		//
		// selectListType("NEWLIST");
		//
		// CommonMethods.waitTillElementIsVisible(AddToCartFunctionalityPage.getInstance().getDriver(),
		// "xpath==//*[@class='success']", 5);
		// CommonMethods.waitTillElementIsVisible(AddToCartFunctionalityPage.getInstance().getDriver(),
		// "xpath==//*[@class='success'] //*[@id='list-name']", 5);
		// CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
		// By.xpath("//*[@class='success'] //*[@id='list-name']"));
		// String newListMsg =
		// AddToCartFunctionalityPage.SuccessMsgText().getText();
		// System.out.println("AddList Success Msg==> " + newListMsg);
		// Reporter.log("AddList Success Msg==> " + newListMsg);
		//
		// boolean flagSuccessMsg = newListMsg.contains("The item above has been
		// added to your shopping list");
		// System.out.println("flagSuccessMsg=> " + flagSuccessMsg);
		//
		// String listName = AddToCartFunctionalityPage.ListName().getText();
		// System.out.println("List Name =>" + listName);
		//
		// Assert.assertTrue(flagSuccessMsg, "New Shopping list has been
		// created");
		//
		// Assert.assertTrue(listName.contains(cartLst), "Added New list name
		// verified");
		//
		// Reporter.log("Clicking on Close Button");
		// AddToCartFunctionalityPage.CloseBtn().click();
		// Thread.sleep(1000);
		//
		// Reporter.log("Verifying Add to List with 'Saveded Shopping List'");
		// SearchResultAction.getDataFromSearchBar(itemKey);
		//
		// CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
		// By.xpath("//*[@id='add-to-list']"));
		// CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
		// By.xpath("//*[@id='add-to-list']"));
		//
		// Reporter.log("Clicking on Add to list Button");
		// AddToCartFunctionalityPage.AddToListBtn();
		// Thread.sleep(1000);
		//
		// selectListType("EDITLIST");
		//
		// CommonMethods.waitTillElementIsVisible(AddToCartFunctionalityPage.getInstance().getDriver(),
		// "xpath==//*[@class='success']", 5);
		// CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
		// By.xpath("//*[@class='success'] //*[@id='list-name']"));
		//
		// String updateListsuccessMsg =
		// AddToCartFunctionalityPage.SuccessMsgText().getText();
		//
		// System.out.println("Update List Success Msg==> " +
		// updateListsuccessMsg);
		// Reporter.log("Update List Success Msg==> " + updateListsuccessMsg);
		//
		// CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
		// By.xpath("//*[@id='list-name']"));
		// String savedlistName =
		// AddToCartFunctionalityPage.ListName().getText();
		// System.out.println("Saved shopping List Name =>" + savedlistName);
		//
		// boolean flagListUpdateded = updateListsuccessMsg
		// .contains("The item above has been added to your shopping list");
		//
		// Assert.assertTrue(flagListUpdateded, "Saved list has been Updated");
	}

	public static void AddToList_N24(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);

		}

		// boolean isTestCaseContainCheckOut =
		// strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		// String ItemKeyList = CommonMethods.getInputDataString();

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		if (ConstantMain.Is_CA_Locale) {
			CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		}

		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);

		// ViewCartAction.deleteAllItemsInShoppingCart();

		// SearchResultAction.getDataFromSearchBar(itemKey);

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1("INPUT-USA-QAPRODDifferent_TypeItemList", 1, 1);

		Thread.sleep(500);

		selectListType("NEWLIST", strTestCase, strEmailId, strPassword);

		// getInstance().getDriver().navigate().refresh();
		// Reporter.log("Refreshing Page ");

		Thread.sleep(2000);

		selectListType("EDITLIST", strTestCase, strEmailId, strPassword);

		// ============================================================================================================================================================

		//
		// cartLst = "NewcartLst_" + CommonMethods.getCurrentDateTime();
		//
		// selectListType("NEWLIST");
		//
		// CommonMethods.waitTillElementIsVisible(AddToCartFunctionalityPage.getInstance().getDriver(),
		// "xpath==//*[@class='success']", 5);
		// CommonMethods.waitTillElementIsVisible(AddToCartFunctionalityPage.getInstance().getDriver(),
		// "xpath==//*[@class='success'] //*[@id='list-name']", 5);
		// CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
		// By.xpath("//*[@class='success'] //*[@id='list-name']"));
		// String newListMsg =
		// AddToCartFunctionalityPage.SuccessMsgText().getText();
		// System.out.println("AddList Success Msg==> " + newListMsg);
		// Reporter.log("AddList Success Msg==> " + newListMsg);
		//
		// boolean flagSuccessMsg = newListMsg.contains("The item above has been
		// added to your shopping list");
		// System.out.println("flagSuccessMsg=> " + flagSuccessMsg);
		//
		// String listName = AddToCartFunctionalityPage.ListName().getText();
		// System.out.println("List Name =>" + listName);
		//
		// Assert.assertTrue(flagSuccessMsg, "New Shopping list has been
		// created");
		//
		// Assert.assertTrue(listName.contains(cartLst), "Added New list name
		// verified");
		//
		// Reporter.log("Clicking on Close Button");
		// AddToCartFunctionalityPage.CloseBtn().click();
		// Thread.sleep(1000);
		//
		// Reporter.log("Verifying Add to List with 'Saveded Shopping List'");
		// SearchResultAction.getDataFromSearchBar(itemKey);
		//
		// CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
		// By.xpath("//*[@id='add-to-list']"));
		// CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
		// By.xpath("//*[@id='add-to-list']"));
		//
		// Reporter.log("Clicking on Add to list Button");
		// AddToCartFunctionalityPage.AddToListBtn();
		// Thread.sleep(1000);
		//
		// selectListType("EDITLIST");
		//
		// CommonMethods.waitTillElementIsVisible(AddToCartFunctionalityPage.getInstance().getDriver(),
		// "xpath==//*[@class='success']", 5);
		// CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
		// By.xpath("//*[@class='success'] //*[@id='list-name']"));
		//
		// String updateListsuccessMsg =
		// AddToCartFunctionalityPage.SuccessMsgText().getText();
		//
		// System.out.println("Update List Success Msg==> " +
		// updateListsuccessMsg);
		// Reporter.log("Update List Success Msg==> " + updateListsuccessMsg);
		//
		// CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
		// By.xpath("//*[@id='list-name']"));
		// String savedlistName =
		// AddToCartFunctionalityPage.ListName().getText();
		// System.out.println("Saved shopping List Name =>" + savedlistName);
		//
		// boolean flagListUpdateded = updateListsuccessMsg
		// .contains("The item above has been added to your shopping list");
		//
		// Assert.assertTrue(flagListUpdateded, "Saved list has been Updated");
	}

	public static void AddToListAndVerifyAtManagementPage(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow,
				ConstantVerifyAddToCartFunctionality.Col_TestCaseName);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);

		}

		boolean isTestCaseContainNonloginUser = strTestCaseName.toLowerCase().toLowerCase()
				.contains("NonLoginUser".toLowerCase());

		if (!isTestCaseContainNonloginUser) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		}

		ArrayList<String> itemKeyList = SearchResultAction
				.navigateToPDPageByDynamicSearchItems_V1("INPUT-USA-QAPRODDifferent_TypeItemList", 1, 1);

		if (itemKeyList.isEmpty()) {
			String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

			strProductKey = CommonMethods
					.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
			itemKeyList.add(strProductKey);
		}
		Thread.sleep(500);
		String lstName = selectListType("NEWLIST", strTestCaseName, userName, password);

		AccountManagementAction.verifyItemAddedToListPresentAtPerticulerList(itemKeyList, lstName);
	}

	public static void AddToListAndVerifyAtManagementPage_N24(int iTestCaseRow) throws Throwable {

		String strTestCaseName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);

		String strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);

			strPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);

		}
		boolean isTestCaseContainNonloginUser = strTestCaseName.toLowerCase().toLowerCase()
				.contains("NonLoginUser".toLowerCase());

		if (!isTestCaseContainNonloginUser) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		}

		ArrayList<String> itemKeyList = SearchResultAction
				.navigateToPDPageByDynamicSearchItems_V1("INPUT-USA-QAPRODDifferent_TypeItemList", 1, 1);

		if (itemKeyList.isEmpty()) {
			String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

			strProductKey = CommonMethods
					.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
			itemKeyList.add(strProductKey);
		}

		Thread.sleep(500);
		String lstName = selectListType("NEWLIST", strTestCaseName, strUserName, strPassword);

		AccountManagementAction.verifyItemAddedToListPresentAtPerticulerList(itemKeyList, lstName);
	}

	public static String selectListType(String listType, String strTestCaseName, String strUserName, String strPassword)
			throws Throwable {
		String newLst = "";
		int loopCount = 1;
		// boolean isProductAlreadyAddedTolist = false;

		boolean isTcContainsNonlogin = strTestCaseName.toLowerCase().toLowerCase()
				.contains("NonLoginUser".toLowerCase());
		try {

			// Wishlist changes to avoid duplication of item in multiple lists
			// if (!ConstantMain.Is_CA_Locale) {
			if (CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
							10)) {

				ProductDetailsPage.click_AddToListBtn();
				// isProductAlreadyAddedTolist = true;
			}
			// }

			Thread.sleep(5000);
			ProductDetailsPage.click_AddToListBtn();

			if (isTcContainsNonlogin) {

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				// ***Uat Usa add to list functionality changes
				// if (!ConstantMain.Is_CA_Locale) {
				String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
				newLst = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
						PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
						+ 2).trim();

				System.out.println("newLst=> " + newLst);
				ProductDetailsPage.click_SiginSucessfullGridCloseIcon();
			} else {

				String itemGrid = PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray");
				System.out.println("itemGrid--> " + itemGrid);

				boolean isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
						20);
				while (!isAddtiListGridPresent && loopCount <= 6) {
					Thread.sleep(500);
					ProductDetailsPage.click_AddToListBtn();
					isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
							5);
					loopCount++;

				}

				if (listType.contains("NEWLIST")) {

					Reporter.log("Creating New List  <<========================== ");
					if (ConstantMain.Is_CA_Locale) {
						CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
					}
					CommonMethods.hoverElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid")),
							"AddToListGrid");

					ProductDetailsPage.click_AddToListCreateList();

					newLst = "nLst_" + CommonMethods.getRandomString_CurrentSS(4);

					System.out.println("newLst=> " + newLst);

					// Utils.takeScreenshot(getInstance().getDriver(), "rrr");
					isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
							5);
					if (!(CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
							2)) && !isAddtiListGridPresent) {

						ProductDetailsPage.click_AddToListBtn();
						ProductDetailsPage.click_AddToListCreateList();

					}
					ProductDetailsPage.enter_ListName(newLst);
					ProductDetailsPage.click_ListSaveBtn();

					Reporter.log("Item added in to New List '" + newLst + "'");

				} else {

					Reporter.log("Selecting Existing List <<========================== ");

					Select_ItemFromList(itemGrid, "Top");
				}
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

	public String selectListType_V1(String listType, String strTestCaseName, String strUserName, String strPassword)
			throws Throwable {
		String newLst = "";
		int loopCount = 1;
		// boolean isProductAlreadyAddedTolist = false;

		boolean isTcContainsNonlogin = strTestCaseName.toLowerCase().toLowerCase()
				.contains("NonLoginUser".toLowerCase());
		try {

			// Wishlist changes to avoid duplication of item in multiple lists
			// if (!ConstantMain.Is_CA_Locale) {
			if (CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
							10)) {

				ProductDetailsPage.click_AddToListBtn();
				// isProductAlreadyAddedTolist = true;
			}
			// }

			Thread.sleep(5000);
			ProductDetailsPage.click_AddToListBtn();

			if (isTcContainsNonlogin) {

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				// ***Uat Usa add to list functionality changes
				// if (!ConstantMain.Is_CA_Locale) {
				String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
				newLst = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
						PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
						+ 2).trim();

				System.out.println("newLst=> " + newLst);
				ProductDetailsPage.click_SiginSucessfullGridCloseIcon();
			} else {

				String itemGrid = PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray");
				System.out.println("itemGrid--> " + itemGrid);

				boolean isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
						20);
				while (!isAddtiListGridPresent && loopCount <= 6) {
					Thread.sleep(500);
					ProductDetailsPage.click_AddToListBtn();
					isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
							5);
					loopCount++;

				}

				if (listType.contains("NEWLIST")) {

					Reporter.log("Creating New List  <<========================== ");
					if (ConstantMain.Is_CA_Locale) {
						CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
					}
					CommonMethods.hoverElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid")),
							"AddToListGrid");

					ProductDetailsPage.click_AddToListCreateList();

					newLst = "nLst_" + CommonMethods.getRandomString_CurrentSS(4);

					System.out.println("newLst=> " + newLst);

					// Utils.takeScreenshot(getInstance().getDriver(), "rrr");
					isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
							5);
					if (!(CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
							2)) && !isAddtiListGridPresent) {

						ProductDetailsPage.click_AddToListBtn();
						ProductDetailsPage.click_AddToListCreateList();

					}
					ProductDetailsPage.enter_ListName(newLst);
					ProductDetailsPage.click_ListSaveBtn();

					Reporter.log("Item added in to New List '" + newLst + "'");

				} else {

					Reporter.log("Selecting Existing List <<========================== ");

					Select_ItemFromList_New(itemGrid, "Top");
				}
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

	public static String addProductToList(String strTestCaseName, String strUserName, String strPassword,
			boolean isAddedToNewList, String strWishListName) {
		String strNewLstName = "";
		int loopCount = 1;
		boolean isTcContainsNonlogin = strTestCaseName.toLowerCase().toLowerCase()
				.contains("NonLoginUser".toLowerCase());
		try {

			// Wishlist changes to avoid duplication of item in multiple lists
			// if (!ConstantMain.Is_CA_Locale) {
			if (CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
							10)) {

				ProductDetailsPage.click_AddToListBtn();

			}
			// }

			Thread.sleep(5000);
			ProductDetailsPage.click_AddToListBtn();

			if (isTcContainsNonlogin) {

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				// ***Uat Usa add to list functionality changes
				// if (!ConstantMain.Is_CA_Locale) {
				String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
				strNewLstName = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
						PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
						+ 2).trim();

				System.out.println("strNewLstName=> " + strNewLstName);
				ProductDetailsPage.click_SiginSucessfullGridCloseIcon();

			} else {

				String itemGrid = PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray");
				System.out.println("itemGrid--> " + itemGrid);

				boolean isAddTolistListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
						20);
				while (!isAddTolistListGridPresent && loopCount <= 6) {
					Thread.sleep(500);
					ProductDetailsPage.click_AddToListBtn();
					isAddTolistListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
							5);
					loopCount++;

				}

				List<WebElement> wishListNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray")));

				int wishListCount = wishListNameList.size();
				if (wishListCount == 0 || isAddedToNewList) {
					strNewLstName = "nLst" + CommonMethods.getCurrentDateTimeMMDDSS();
					ProductDetailsPage.click_AddToListCreateList();
					// boolean isSurveyPopupDisplayed = CommonMethods
					// .waitTillElementIsVisible(getInstance().getDriver(),
					// "xpath==" +
					// PropertyLoader
					// .getInstance().getProperty("ProductDetailsPage.SurveyPopup"),
					// 5);
					// if (isSurveyPopupDisplayed) {
					//
					// CommonMethods.handleFeedBackSurveyPopup_New();
					//
					// isAddTolistListGridPresent =
					// CommonMethods.waitTillElementIsVisible(
					// getInstance().getDriver(), "xpath==" +
					// PropertyLoader.getInstance()
					// .getProperty("SearchResultPage.WishlistSection"),
					// 1);
					// if (!isAddTolistListGridPresent) {
					// Thread.sleep(2000);
					// SearchResultPage.click_WishListIcon(1);
					// }
					//
					//
					// }

					ProductDetailsPage.enter_ListName(strNewLstName);
					ProductDetailsPage.click_ListSaveBtn();

					strWishListName = strNewLstName;

				} else {

					for (int i = 0; i < wishListCount; i++) {
						String strPresentWishlistName = wishListNameList.get(i).getText();
						System.out.println("strPresentWishlistName--> " + strPresentWishlistName);
						// if
						// (strPresentWishlistName.equalsIgnoreCase(strWishListName))
						// {
						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
								wishListNameList.get(i));
						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
								wishListNameList.get(i));
						wishListNameList.get(i).click();
						strWishListName = strPresentWishlistName;
						break;
						// }
					}

				}

			}
		} catch (Exception e) {

		}

		return strWishListName;
	}

	public static String addProductToList_V1_old(String strTestCaseName, String strUserName, String strPassword,
			boolean isAddedToNewList, boolean isAllItemsAddedToSameList, String strWishListName) {
		String strNewLstName = "";
		String strPresentWishlistName = "";
		int loopCount = 1;
		boolean isTcContainsNonlogin = strTestCaseName.toLowerCase().toLowerCase()
				.contains("NonLoginUser".toLowerCase());
		try {

			// Wish list changes to avoid duplication of item in multiple lists
			// if (!ConstantMain.Is_CA_Locale) {
			if (CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
							10)) {

				ProductDetailsPage.click_AddToListBtn();

			}
			// }

			Thread.sleep(5000);
			ProductDetailsPage.click_AddToListBtn();

			if (isTcContainsNonlogin) {

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
				// ***UAT USA add to list functionality changes

				String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
				strNewLstName = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
						PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
						+ 2).trim();

				System.out.println("strNewLstName=> " + strNewLstName);
				ProductDetailsPage.click_SiginSucessfullGridCloseIcon();

			} else {

				String itemGrid = PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray");
				System.out.println("itemGrid--> " + itemGrid);

				boolean isAddTolistListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
						20);
				while (!isAddTolistListGridPresent && loopCount <= 6) {
					Thread.sleep(500);
					ProductDetailsPage.click_AddToListBtn();
					isAddTolistListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
							5);
					loopCount++;

				}

				List<WebElement> wishListNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray")));

				int wishListCount = wishListNameList.size();

				if (wishListCount == 0 || isAddedToNewList) {
					if (strWishListName.isEmpty()) {
						strNewLstName = "nLst" + CommonMethods.getCurrentDateTimeMMDDSS();
						strWishListName = strNewLstName;
					}

					ProductDetailsPage.click_AddToListCreateList();
					// boolean isSurveyPopupDisplayed = CommonMethods
					// .waitTillElementIsVisible(getInstance().getDriver(),
					// "xpath==" +
					// PropertyLoader
					// .getInstance().getProperty("ProductDetailsPage.SurveyPopup"),
					// 5);
					// if (isSurveyPopupDisplayed) {
					//
					// CommonMethods.handleFeedBackSurveyPopup_New();
					//
					// isAddTolistListGridPresent =
					// CommonMethods.waitTillElementIsVisible(
					// getInstance().getDriver(), "xpath==" +
					// PropertyLoader.getInstance()
					// .getProperty("SearchResultPage.WishlistSection"),
					// 1);
					// if (!isAddTolistListGridPresent) {
					// Thread.sleep(2000);
					// SearchResultPage.click_WishListIcon(1);
					// }
					//
					//
					// }

					ProductDetailsPage.enter_ListName(strWishListName);
					ProductDetailsPage.click_ListSaveBtn();

				} else {

					if (!isAllItemsAddedToSameList) {
						// *** Added item to randomly selected wish list.
						int wishListIndex = CommonMethods.getRandomInt(1, wishListCount);
						strPresentWishlistName = wishListNameList.get(wishListIndex).getText();
						System.out.println("strPresentWishlistName--> " + strPresentWishlistName);
						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
								wishListNameList.get(wishListIndex));
						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
								wishListNameList.get(wishListIndex));
						wishListNameList.get(wishListIndex).click();
					} else {

						// *** Added item to provided wish list.
						if (wishListCount == 1 && !isAddedToNewList) {
							strWishListName = wishListNameList.get(0).getText();
						}

						for (int i = 0; i < wishListCount; i++) {

							strPresentWishlistName = wishListNameList.get(i).getText();
							System.out.println("strPresentWishlistName--> " + strPresentWishlistName);
							if (strPresentWishlistName.equalsIgnoreCase(strWishListName)) {
								CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
										wishListNameList.get(i));
								CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
										wishListNameList.get(i));
								wishListNameList.get(i).click();
								strWishListName = strPresentWishlistName;
								break;
							}
						}

					}

				}

			}

		} catch (Exception e) {

		}

		return strWishListName;
	}

	public static String addProductToList_V1(String strTestCaseName, String strUserName, String strPassword,
			boolean isAddedToNewList, boolean isAllItemsAddedToSameList, String strWishListName) {
		String strNewLstName = "";
		String strPresentWishlistName = "";
		int loopCount = 1;
		boolean isTcContainsNonlogin = strTestCaseName.toLowerCase().toLowerCase()
				.contains("NonLoginUser".toLowerCase());
		try {
			boolean isItemAlreadyAddedToWishList = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
							5);

			if (!isItemAlreadyAddedToWishList) {

				Thread.sleep(2000);
				ProductDetailsPage.click_AddToListBtn();

				if (isTcContainsNonlogin) {

					Reporter.log("Login to Site...");

					CommonMethods.waitForPageLoaded(getInstance().getDriver());

					LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
					// ***UAT USA add to list functionality changes

					String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
					strNewLstName = addedToListSucessMsg
							.substring(
									addedToListSucessMsg
											.indexOf(PropertyLoader.getInstance()
													.getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
											+ 2)
							.trim();

					System.out.println("strNewLstName=> " + strNewLstName);
					ProductDetailsPage.click_SiginSucessfullGridCloseIcon();

				} else {

					String itemGrid = PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray");
					System.out.println("itemGrid--> " + itemGrid);

					boolean isAddTolistListGridPresent = CommonMethods.waitTillElementIsVisible(
							getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
							20);
					while (!isAddTolistListGridPresent && loopCount <= 6) {
						Thread.sleep(500);
						ProductDetailsPage.click_AddToListBtn();
						isAddTolistListGridPresent = CommonMethods
								.waitTillElementIsVisible(getInstance().getDriver(),
										"xpath==" + PropertyLoader.getInstance()
												.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
										5);
						loopCount++;

					}

					List<WebElement> wishListNameList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray")));

					int wishListCount = wishListNameList.size();

					if (wishListCount == 0 || isAddedToNewList) {
						if (strWishListName.isEmpty()) {
							strNewLstName = "nLst" + CommonMethods.getCurrentDateTimeMMDDSS();
							strWishListName = strNewLstName;
						}

						ProductDetailsPage.click_AddToListCreateList();
						// boolean isSurveyPopupDisplayed = CommonMethods
						// .waitTillElementIsVisible(getInstance().getDriver(),
						// "xpath==" +
						// PropertyLoader
						// .getInstance().getProperty("ProductDetailsPage.SurveyPopup"),
						// 5);
						// if (isSurveyPopupDisplayed) {
						//
						// CommonMethods.handleFeedBackSurveyPopup_New();
						//
						// isAddTolistListGridPresent =
						// CommonMethods.waitTillElementIsVisible(
						// getInstance().getDriver(), "xpath==" +
						// PropertyLoader.getInstance()
						// .getProperty("SearchResultPage.WishlistSection"),
						// 1);
						// if (!isAddTolistListGridPresent) {
						// Thread.sleep(2000);
						// SearchResultPage.click_WishListIcon(1);
						// }
						//
						//
						// }

						ProductDetailsPage.enter_ListName(strWishListName);
						ProductDetailsPage.click_ListSaveBtn();

					} else {

						if (!isAllItemsAddedToSameList) {
							// *** Added item to randomly selected wish list.
							int wishListIndex = CommonMethods.getRandomInt(1, wishListCount);
							strPresentWishlistName = wishListNameList.get(wishListIndex).getText();
							System.out.println("strPresentWishlistName--> " + strPresentWishlistName);
							CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
									wishListNameList.get(wishListIndex));
							CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
									wishListNameList.get(wishListIndex));
							wishListNameList.get(wishListIndex).click();
						} else {

							// *** Added item to provided wish list.
							if (wishListCount == 1 && !isAddedToNewList) {
								strWishListName = wishListNameList.get(0).getText();
							}

							for (int i = 0; i < wishListCount; i++) {

								strPresentWishlistName = wishListNameList.get(i).getText();
								System.out.println("strPresentWishlistName--> " + strPresentWishlistName);
								if (strPresentWishlistName.equalsIgnoreCase(strWishListName)) {
									CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
											wishListNameList.get(i));
									CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
											wishListNameList.get(i));
									wishListNameList.get(i).click();
									strWishListName = strPresentWishlistName;
									break;
								}
							}

						}

					}

				}
			}
		} catch (Exception e) {

		}

		return strWishListName;
	}
	
	public static String addProductToList_V2(String strTestCaseName, String strUserName, String strPassword,
			boolean isAddedToNewList, boolean isAllItemsAddedToSameList, String strWishListName) {
		String strNewLstName = "";
		String strPresentWishlistName = "";
		int loopCount = 1;
		boolean isTcContainsNonlogin = strTestCaseName.toLowerCase().toLowerCase()
				.contains("NonLoginUser".toLowerCase());
		try {
//			boolean isItemAlreadyAddedToWishList = CommonMethods
//					.waitTillElementIsVisible(getInstance().getDriver(),
//							"xpath==" + PropertyLoader.getInstance().getProperty(
//									"Products.ProducutDetailsPage.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
//							5);
//
//			if (!isItemAlreadyAddedToWishList) {

				Thread.sleep(2000);
				ProductDetailsPage.click_AddToListBtn();

				if (isTcContainsNonlogin) {

					Reporter.log("Login to Site...");

					CommonMethods.waitForPageLoaded(getInstance().getDriver());

					LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
					// ***UAT USA add to list functionality changes

					String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
					strNewLstName = addedToListSucessMsg
							.substring(
									addedToListSucessMsg
											.indexOf(PropertyLoader.getInstance()
													.getProperty("ViewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
											+ 2)
							.trim();

					System.out.println("strNewLstName=> " + strNewLstName);
					ProductDetailsPage.click_SiginSucessfullGridCloseIcon();

				} else {

					String itemGrid = PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray");
					System.out.println("itemGrid--> " + itemGrid);

					boolean isAddTolistListGridPresent = CommonMethods.waitTillElementIsVisible(
							getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
							20);
					while (!isAddTolistListGridPresent && loopCount <= 6) {
						Thread.sleep(500);
						ProductDetailsPage.click_AddToListBtn();
						isAddTolistListGridPresent = CommonMethods
								.waitTillElementIsVisible(getInstance().getDriver(),
										"xpath==" + PropertyLoader.getInstance()
												.getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
										5);
						loopCount++;

					}

					List<WebElement> wishListNameList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.AddToList_ExistingListArray")));

					int wishListCount = wishListNameList.size();
					
					/**  If wishlist count is zero or Product added to new list  multiple item in same  list     **/
					if (wishListCount == 0 || (!isAllItemsAddedToSameList && wishListCount<2)) {
						if (strWishListName.isEmpty()) {
							strNewLstName = "nLst" + CommonMethods.getCurrentDateTimeMMDDSS();
							strWishListName = strNewLstName;
						}

						ProductDetailsPage.click_AddToListCreateList();
						ProductDetailsPage.enter_ListName(strWishListName);
						ProductDetailsPage.click_ListSaveBtn();

					} else {
						/**  Add single item in Random list **/
						if (!isAllItemsAddedToSameList && wishListCount>2) {
							// *** Added item to randomly selected wish list.
							int wishListIndex = CommonMethods.getRandomInt(1, wishListCount);
							strPresentWishlistName = wishListNameList.get(wishListIndex).getText();
							System.out.println("strPresentWishlistName--> " + strPresentWishlistName);
							CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
									wishListNameList.get(wishListIndex));
							CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
									wishListNameList.get(wishListIndex));
							wishListNameList.get(wishListIndex).click();
						} else  {
							/**  Add multiple items in same  list**/
						
							if (wishListCount == 1 && isAllItemsAddedToSameList && !isAddedToNewList) {
								strWishListName = wishListNameList.get(0).getText();
								for (int i = 0; i < wishListCount; i++) {

									strPresentWishlistName = wishListNameList.get(i).getText();
									System.out.println("strPresentWishlistName--> " + strPresentWishlistName);
									if (strPresentWishlistName.equalsIgnoreCase(strWishListName)) {
										CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
												wishListNameList.get(i));
										CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
												wishListNameList.get(i));
										wishListNameList.get(i).click();
										strWishListName = strPresentWishlistName;
										break;
									}
								}
							}else {
								if (strWishListName.isEmpty()) {
								strNewLstName = "nLst" + CommonMethods.getCurrentDateTimeMMDDSS();
								strWishListName = strNewLstName;
								ProductDetailsPage.click_AddToListCreateList();
								ProductDetailsPage.enter_ListName(strWishListName);
								ProductDetailsPage.click_ListSaveBtn();
								
								}else {
									for (int i = 0; i < wishListCount; i++) {

										strPresentWishlistName = wishListNameList.get(i).getText();
										System.out.println("strPresentWishlistName--> " + strPresentWishlistName);
										if (strPresentWishlistName.equalsIgnoreCase(strWishListName)) {
											CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
													wishListNameList.get(i));
											CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
													wishListNameList.get(i));
											wishListNameList.get(i).click();
											strWishListName = strPresentWishlistName;
											break;
										}
									}
								}
								
							}

							

						}

					}

				}
			//}
		} catch (Exception e) {

		}

		return strWishListName;
	}
	// public static void ProductDetailsApplyZipCodes(int iTestCaseRow) throws
	// Throwable {
	// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
	// ConstantLoginAtCheckout.Col_TestCaseName);
	// String userName = ExcelUtils.getCellData(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_UserName);
	// String password = ExcelUtils.getCellData(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_Password);
	// String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
	// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
	// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);
	//
	// if (!ConstantMain.Is_CA_Locale) {
	// userName = ExcelUtils.getCellData(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
	// password = ExcelUtils.getCellData(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_Password_QA);
	// itemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
	//
	// } else {
	// userName = ExcelUtils.getCellData(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
	// password = ExcelUtils.getCellData(iTestCaseRow,
	// ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);
	//
	// }
	//
	// SearchResultAction.navigateToProductDetailsPageFromSearchBar(itemKey);
	//
	// Reporter.log("Verify Change in Zip Code...");
	// CommonMethods.waitForPageLoaded(getInstance().getDriver());
	//
	// getInstance().getDriver().navigate().refresh();
	// Thread.sleep(500);
	//
	// ProductDetailsPage.click_AddOrChangeZipCodeLink();
	// // boolean isZipCodeSymbolVisible = true;
	// String strZipcode = null;
	//
	// // String[] arraySearchElements = {};
	// // int intListLength = 0;
	// if (ConstantMain.Is_CA_Locale) {
	// strZipcode =
	// PropertyLoader.getInstance().getProperty("INPUT-CA-ZIPCodes");
	//
	// } else {
	// strZipcode =
	// PropertyLoader.getInstance().getProperty("INPUT-USA-ZIPCode");
	// }
	//
	// // if (!criteria.isEmpty())
	// // arraySearchElements = criteria.split(",");
	// //
	// // Collections.shuffle(Arrays.asList(arraySearchElements));
	// //
	// // intListLength = arraySearchElements.length;
	//
	// // for (int i = 3; i <= 5; i++) {
	// //
	// // isZipCodeSymbolVisible =
	// // CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
	// "xpath=="
	// // +
	// //
	// PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddNewZipCodeSymol"),
	// // 1);
	// // System.out.println("isZipCodeSymbolVisible=> " +
	// // isZipCodeSymbolVisible);
	// //
	// // if (isZipCodeSymbolVisible) {
	// // ProductDetailsPage.click_AddNewZipCodeSymbol();
	// //
	// // }
	// // int j = i;
	// //
	// // String strZipCode = arraySearchElements[j - 3];
	// //
	// // Thread.sleep(1000);
	//
	// ProductDetailsPage.enter_ZipCodeTextBoxes(strZipcode);
	//
	// // }Thread.sleep(1000);
	//
	// ProductDetailsPage.click_ApplyZipCodeLink();
	//
	// Thread.sleep(3000);
	//
	// // boolean flagZipcodeFound = false;
	// boolean isZipCodePresent = false;
	//
	// Reporter.log("Verifying Estimation Details");
	// //
	// // for(
	// // int l = 1;l<intListLength+1;l++)
	// // {
	//
	// String strEstimationDetails =
	// ProductDetailsPage.get_ZipCodeEstimation().getText();
	//
	// System.out.println(" Verifying EstimationDetails=> " +
	// strEstimationDetails);
	// Reporter.log(" Verifying EstimationDetails=> " + strEstimationDetails);
	// isZipCodePresent = strEstimationDetails.contains(strZipcode);
	// System.out.println(" isZipCodePresent=> " + isZipCodePresent);
	//
	// Assert.assertTrue(isZipCodePresent, "ZipCode Preset at Estiatmion
	// Delivery");
	// // for (int k = 0; k < intListLength; k++) {
	// // String strZipCode = arraySearchElements[k];
	//
	// // if (isZipCodePresent) {
	// // flagZipcodeFound = isZipCodePresent;
	// // break;
	// // }
	// // }
	//
	// }

	public static void ProductDetailsApplyZipCodes(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		@SuppressWarnings("unused")
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		@SuppressWarnings("unused")
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);

		}

		SearchResultAction.navigateToProductDetailsPageFromSearchBar(itemKey);

		Reporter.log("Verify Change in Zip Code...");
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		getInstance().getDriver().navigate().refresh();
		Thread.sleep(500);

		ProductDetailsPage.click_AddOrChangeZipCodeLink();
		boolean isZipCodeSymbolVisible = true;
		String criteria = null;

		String[] arraySearchElements = {};
		int intListLength = 0;
		if (ConstantMain.Is_CA_Locale) {
			criteria = PropertyLoader.getInstance().getProperty("INPUT-CA-ZIPCodes");

		} else {
			criteria = PropertyLoader.getInstance().getProperty("INPUT-USA-ZIPCodes");
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;
		System.out.println("intListLength " + intListLength);

		for (int i = 0; i <= 2; i++) {

			isZipCodeSymbolVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddNewZipCodeSymol"), 1);
			System.out.println("isZipCodeSymbolVisible=> " + isZipCodeSymbolVisible);

			if (isZipCodeSymbolVisible) {
				ProductDetailsPage.click_AddNewZipCodeSymbol();

			}
			// int j = i;

			String strZipCode = arraySearchElements[i];

			Thread.sleep(1000);

			ProductDetailsPage.enter_ZipCodeTextBoxes(strZipCode, i + 1);

		}
		Thread.sleep(1000);

		ProductDetailsPage.click_ApplyZipCodeLink();

		Thread.sleep(3000);

		boolean flagZipcodeFound = false;
		boolean isZipCodePresent = false;

		Reporter.log("Verifying Estimation Details");

		for (int l = 1; l < intListLength + 1; l++) {

			String strEstimationDetails = CommonMethods
					.getStringTrimmingSpaces(ProductDetailsPage.get_ZipCodeEstimation(l).getText());

			System.out.println(" Verifying EstimationDetails=> " + strEstimationDetails);
			Reporter.log(" Verifying EstimationDetails=> " + strEstimationDetails);

			for (int k = 0; k < intListLength; k++) {
				String strZipCode = arraySearchElements[k];
				isZipCodePresent = strEstimationDetails.contains(strZipCode);
				System.out.println(" isZipCodePresent=> " + isZipCodePresent);
				if (isZipCodePresent) {
					flagZipcodeFound = isZipCodePresent;
					break;
				}
			}
		}
		Assert.assertTrue(flagZipcodeFound, "ZipCode Preset at Estiatmion Delivery");
	}

	public static void ProductDetailsApplyZipCodes_N24(int iTestCaseRow) throws Throwable {

		String criteria = null;
		String strEstimationDetails = "";
		String[] arraySearchElements = {};
		int intListLength = 0;
		boolean isZipCodeSymbolVisible = true;
		boolean flagZipcodeFound = false;
		boolean isZipCodePresent = false;

		// String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		// String password = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			// userName = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			// password = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			// userName = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			// password = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			// userName = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			// password = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			// userName = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			// password = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			// userName = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			// password = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		// SearchResultAction.navigateToProductDetailsPageFromSearchBar(itemKeyList);
		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
		Reporter.log("Verify Change in Zip Code...");
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		getInstance().getDriver().navigate().refresh();
		Thread.sleep(500);

		ProductDetailsPage.click_AddOrChangeZipCodeLink();

		if (ConstantMain.Is_CA_Locale) {
			criteria = PropertyLoader.getInstance().getProperty("INPUT-CA-ZIPCodes");

		} else {
			criteria = PropertyLoader.getInstance().getProperty("INPUT-USA-ZIPCodes");
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));
		String strZipCode = arraySearchElements[1];
		intListLength = arraySearchElements.length;
		System.out.println("intListLength " + intListLength);
		boolean isThreeColViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage.ThreeColView"), 10);
		if (isThreeColViewPresent) {

			ProductDetailsPage.click_ChangeZipCodeLink();
			ProductDetailsPage.enter_ZipCodeTextBox(strZipCode.trim());
			ProductDetailsPage.click_ZipCodeSave();
			Thread.sleep(3000);
			strEstimationDetails = CommonMethods
					.getStringTrimmingSpaces(ProductDetailsPage.get_ZipCodeEstimationMsg().getText());

			System.out.println(" Verifying EstimationDetails=> " + strEstimationDetails);
			Reporter.log(" Verifying EstimationDetails=> " + strEstimationDetails);
			// boolean
			// isMsgContainsSpecialCharecter=strEstimationDetails.contains("0");
			// if(isMsgContainsSpecialCharecter) {
			// strEstimationDetails.replaceAll("0", "0");
			// }
			isZipCodePresent = strEstimationDetails.contains(strZipCode);
			Assert.assertTrue(isZipCodePresent, "ZipCode Present at Estimated delivery message");

		} else {
			for (int i = 0; i <= 2; i++) {

				isZipCodeSymbolVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddNewZipCodeSymol"),
						1);
				System.out.println("isZipCodeSymbolVisible=> " + isZipCodeSymbolVisible);

				if (isZipCodeSymbolVisible) {
					ProductDetailsPage.click_AddNewZipCodeSymbol();

				}
				// int j = i;

				strZipCode = arraySearchElements[i];

				Thread.sleep(1000);

				ProductDetailsPage.enter_ZipCodeTextBoxes(strZipCode, i + 1);

			}
			Thread.sleep(1000);

			ProductDetailsPage.click_ApplyZipCodeLink();

			Thread.sleep(3000);

			Reporter.log("Verifying Estimation Details");

			for (int l = 1; l < intListLength + 1; l++) {

				strEstimationDetails = CommonMethods
						.getStringTrimmingSpaces(ProductDetailsPage.get_ZipCodeEstimation(l).getText());

				System.out.println(" Verifying EstimationDetails=> " + strEstimationDetails);
				Reporter.log(" Verifying EstimationDetails=> " + strEstimationDetails);

				for (int k = 0; k < intListLength; k++) {
					strZipCode = arraySearchElements[k];
					isZipCodePresent = strEstimationDetails.contains(strZipCode);
					System.out.println(" isZipCodePresent=> " + isZipCodePresent);
					if (isZipCodePresent) {
						flagZipcodeFound = isZipCodePresent;
						break;
					}
				}
			}
			Assert.assertTrue(flagZipcodeFound, "ZipCode Present at Estimated delivery message");
		}

	}

	public static void ProductDetailsChangeQuantityAddToCart(int iTestCaseRow) throws Throwable {
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);
		@SuppressWarnings("unused")
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName);
		@SuppressWarnings("unused")
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password);
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantVerifyAddToCartFunctionality.Col_SavedListIndex);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_ItemNoOne_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantVerifyAddToCartFunctionality.Col_Password_QA_CA);

		}

		ViewCartAction.deleteAllItemsInShoppingCart();

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1("INPUT-USA-QAPRODDifferent_TypeItemList", 1, 1);

		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Thread.sleep(1000);

		Reporter.log("Verify Change In Quantity...");

		PDPUpdateQuantity();

	}

	public static void ProductDetailsChangeQuantityAddToCart_N24(int iTestCaseRow) throws Throwable {

		@SuppressWarnings("unused")
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		@SuppressWarnings("unused")
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		@SuppressWarnings("unused")
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		ViewCartAction.deleteAllItemsInShoppingCart();

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1("INPUT-USA-QAPRODDifferent_TypeItemList", 1, 1);

		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Thread.sleep(1000);

		Reporter.log("Verify Change In Quantity...");

		PDPUpdateQuantity();

	}

	public static void PDPUpdateQuantity() throws Throwable {
		System.out.println("Viewcart Update Quantity Code");
		// Reporter.log("Viewcart Update Quantity Code");
		try {

			String strItemQty = ProductDetailsPage.get_ItemQty().getText();
			String strItemPrice = ProductDetailsPage.get_ItemPrice().getText();
			System.out.println("strItemPrice => " + strItemPrice + " strItemQty => " + strItemQty);
			Reporter.log("strItemPrice => " + strItemPrice + " strItemQty => " + strItemQty);

			double dblItemPrice;
			dblItemPrice = CommonMethods.getNumericDollerAmount(strItemPrice);

			System.out.println("strItemQty => " + strItemQty);
			System.out.println("strItemPrice=> " + strItemPrice);

			int selectProdcutDetailsItemQty = 2;

			String QtyListBox = PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPageQtyListBox");
			String QtyPreElementItem = PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPageQtyListBox.QtyElementPre");
			String QtyPostElementItem = PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPageQtyListBox.QtyElementPost");

			int intItemQty = Integer.valueOf(strItemQty);

			int[] intArrayExcludedNumbers = new int[] { intItemQty };

			System.out.println("Existing Selection Quantity value => " + intItemQty);

			selectProdcutDetailsItemQty = CommonMethods.getRandomWithExclusion(1, 10, intArrayExcludedNumbers);

			System.out.println("Quantity value to change => " + selectProdcutDetailsItemQty);

			ProductDetailsPage.Select_QuantityAtProdcutDetails(QtyListBox, QtyPreElementItem, QtyPostElementItem,
					String.valueOf(selectProdcutDetailsItemQty));

			Thread.sleep(1000);

			ProductDetailsPage.click_ProductDetailsAddToCartButton();

			CommonMethods.handleFeedBackSurveyPopup_New();

			String strItemPricePostUpdate = getInstance().getDriver().findElement(By
					.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MiniCart.ItemPrice")))
					.getText();

			String strItemQtyPostUpdate = getInstance().getDriver().findElement(By
					.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MiniCart.ItemCount")))
					.getText();

			System.out.println("strItemQtyPostUpdate=> " + strItemQtyPostUpdate);
			System.out.println("strItemPricePostUpdate=> " + strItemPricePostUpdate);

			double tempDblItemPricePostUpdate = CommonMethods.getNumericDollerAmount(strItemPricePostUpdate);

			BigDecimal dblItemPricePostUpdate = new BigDecimal(tempDblItemPricePostUpdate).setScale(2,
					RoundingMode.HALF_UP);

			System.out.println("dblItemPricePostUpdate=> " + dblItemPricePostUpdate);

			double tempActualCalulatedPriceAfterUpdate = dblItemPrice * Integer.valueOf(selectProdcutDetailsItemQty);

			BigDecimal tempActualCalulatedPriceAfterUpdate1 = new BigDecimal(tempActualCalulatedPriceAfterUpdate)
					.setScale(2, RoundingMode.HALF_UP);

			System.out.println("tempActualCalulatedPriceAfterUpdate1=> " + tempActualCalulatedPriceAfterUpdate1);

			System.out.println("After Change in Qty to " + selectProdcutDetailsItemQty + " Comparing earlier price=> "
					+ strItemPrice + " dblItemPricePostUpdate:=> " + dblItemPricePostUpdate + " with Updated Price=>"
					+ tempActualCalulatedPriceAfterUpdate1);

			Reporter.log("After Change in Qty to " + selectProdcutDetailsItemQty + " Comparing earlier price=> "
					+ strItemPrice + " dblItemPricePostUpdate:=> " + dblItemPricePostUpdate + " with Updated Price=>"
					+ tempActualCalulatedPriceAfterUpdate1);

			Thread.sleep(1000);

			Assert.assertEquals(dblItemPricePostUpdate, tempActualCalulatedPriceAfterUpdate1,
					"Quantity updated the price accordingly...");

			Thread.sleep(2000);

		} catch (

		Exception e) {

			e.printStackTrace();
		}

	}

	public static void Select_ItemFromList(String ItemList, String selectItem) throws Throwable {
		String strItem = "";
		int loopCount = 1;
		// String Xpath = "";
		// boolean isListAdded = false;
		boolean isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"), 5);

		while (!isAddtiListGridPresent && loopCount <= 6) {

			ProductDetailsPage.click_AddToListBtn();
			isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
					10);
			loopCount++;

		}
		// CommonMethods.hoverElement(getInstance().getDriver(), By.xpath(
		// PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid")),
		// "");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + ItemList, 10);
		List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(ItemList));

		int itemCount = allItemResults.size();
		Reporter.log("Existing List count is=> '" + itemCount + " '");

		if (itemCount > 0) {
			int i = 1;
			for (WebElement trElement : allItemResults) {
				if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(ItemList + "[" + i + "]"))) {

					strItem = trElement.findElement(By.xpath(ItemList + "[" + i + "]")).getText().toString();
					System.out.println("strItem=> " + strItem);

					if (i > 0 && i == 1) {
						Reporter.log("Selecting '" + strItem + "' list");
						trElement.findElement(By.xpath(ItemList + "[" + i + "]")).click();

						Reporter.log("Item added in to Existing List '" + strItem + "'");
						break;
					}

				} else {
					System.out.println("Group Doesn't Contains expected Items");

				}
				i++;
			}
		} else {
			Assert.assertTrue(false, "ItemCount is greater than zero");
		}

	}

	public static void Select_ItemFromList_New(String ItemList, String strWishListName) throws Throwable {
		String strItem = "";
		int loopCount = 1;
		// String Xpath = "";
		// boolean isListAdded = false;
		boolean isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"), 5);

		while (!isAddtiListGridPresent && loopCount <= 6) {

			ProductDetailsPage.click_AddToListBtn();
			isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid"),
					10);
			loopCount++;

		}
		// CommonMethods.hoverElement(getInstance().getDriver(), By.xpath(
		// PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList.AddToListGrid")),
		// "");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + ItemList, 10);
		// List<WebElement> allItemResults =
		// getInstance().getDriver().findElements(By.xpath(ItemList));
		List<WebElement> allItemResults = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(ItemList));
		int itemCount = allItemResults.size();
		Reporter.log("Existing List count is=> '" + itemCount + " '");

		if (itemCount > 0) {
			int i = 1;
			for (WebElement trElement : allItemResults) {
				if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(ItemList + "[" + i + "]"))) {

					strItem = trElement.findElement(By.xpath(ItemList + "[" + i + "]")).getText().toString();
					System.out.println("strItem=> " + strItem);

					if (i > 0 && i == 1) {
						Reporter.log("Selecting '" + strItem + "' list");
						trElement.findElement(By.xpath(ItemList + "[" + i + "]")).click();

						Reporter.log("Item added in to Existing List '" + strItem + "'");
						break;
					}

				} else {
					System.out.println("Group Doesn't Contains expected Items");

				}
				i++;
			}
		} else {
			Assert.assertTrue(false, "ItemCount is greater than zero");
		}

	}

	public static void ProductDetailsInteractShareEmail(int iTestCaseRow, boolean flagWithoutLogin) throws Throwable {

		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantProductDetailsPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		String recipentsname = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Recipent_Name);
		String recipentsEmail = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Recipent_Email);
		String senderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Sender_Name);
		String senderMail = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Sender_Email);
		// String errorName = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantProductDetailsPage.Col_NameError_msg);
		String errorEmail = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_EmailError_msg);
		String message = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Message);
		// String itemKeysaved = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantProductDetailsPage.Col_ItemNoOne);
		// String savedListIndex = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantProductDetailsPage.Col_SavedListIndex);
		String mailSendConformationMsg = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage.Col_MailSend_Conformationmsg);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);

		}

		if (flagWithoutLogin) {
			System.out.println(" The Browser launched ");
			Reporter.log(" The Browser launched ");

		} else {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");
		}

		SearchResultAction.navigateToProductDetailsPageFromSearchBar(itemKey);

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		boolean isClickEmailSpeficficationLinkVisible = true;
		interactShareCartByMail(isClickEmailSpeficficationLinkVisible, senderName, senderMail, recipentsname,
				recipentsEmail, message, mailSendConformationMsg);

		ProductDetailsPage.click_CrossIcon();

		boolean isClickOnCancelButton = false;
		interactShareCartByMailCancel(isClickOnCancelButton);

		isClickOnCancelButton = true;
		interactShareCartByMailCancel(isClickOnCancelButton);

		interactShareCartByMailErrorMsg(senderName, recipentsname, errorEmail, message);

	}

	public static void ProductDetailsInteractShareEmail_N24(int iTestCaseRow, boolean flagWithoutLogin)
			throws Throwable {

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		String recipentsname = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_Recipent_Name);
		String recipentsEmail = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_Recipent_EmailId);
		String senderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Sender_Name);
		String senderMail = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Sender_EmailId);

		String invalidEmail = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_Invalid_EmailId);
		String message = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Message);

		String mailSendConformationMsg = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_MailSend_Conformationmsg);

		if (flagWithoutLogin) {
			System.out.println(" The Browser launched ");
			Reporter.log(" The Browser launched ");

		} else {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");
		}

		// SearchResultAction.navigateToProductDetailsPageFromSearchBar(itemKey);
		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		boolean isClickEmailSpeficficationLinkVisible = true;
		interactShareCartByMail(isClickEmailSpeficficationLinkVisible, senderName, senderMail, recipentsname,
				recipentsEmail, message, mailSendConformationMsg);

		ProductDetailsPage.click_CrossIcon();

		boolean isClickOnCancelButton = false;
		interactShareCartByMailCancel(isClickOnCancelButton);

		isClickOnCancelButton = true;
		interactShareCartByMailCancel(isClickOnCancelButton);

		interactShareCartByMailErrorMsg(senderName, recipentsname, invalidEmail, message);

	}

	public static void interactShareCartByMail(boolean flagEmailNotificationModel, String senderName,
			String senderEmail, String recipientName, String recipientEmail, String message, String mailConformationMsg)
			throws Throwable {
		String strPdpItemName = ProductDetailsPage.get_ItemNameElement().getText();
		String strPdpItemNameTrim = CommonMethods.getStringTrimmingSpaces(strPdpItemName);
		System.out.println("Product name on PDP=> " + strPdpItemName);
		Reporter.log("Product name on PDP=> " + strPdpItemName);
		String strPdpItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
		String strPdpItemKeyTrim = CommonMethods.getStringTrimmingSpaces(strPdpItemKey);
		System.out.println("Product key on PDP=> " + strPdpItemKey);
		Reporter.log("Product key on PDP=> " + strPdpItemKey);

		String strPdpItemPrice = ProductDetailsPage.get_ItemPrice().getText();
		String strPdpItemPriceTrim = CommonMethods.getStringTrimmingSpaces(strPdpItemPrice);
		System.out.println("Product price on PDP=> " + strPdpItemPrice);
		Reporter.log("Product price on PDP=> " + strPdpItemPrice);

		ProductDetailsPage.click_MenuBarShareTab();

		String strShareItWithMemborsOption = ProductDetailsPage.get_ShareItWithMemborsElement().getText();

		if (!strShareItWithMemborsOption.contains("Share it with members")) {
			System.out.println(
					"Pre validation================>Share it with membors option not present User click share tab without login");

			Reporter.log(
					"Pre validation================>Share it with membors option not present User click share tab without login");
		} else {
			System.out.println(
					"Pre validation================>Share it with membors option  present User click share tab by login");
			Reporter.log(
					"Pre validation================>Share it with membors option  present User click share tab by login");
		}
		if (flagEmailNotificationModel) {
			ProductDetailsPage.click_EmailSpecifications();

			String strEmailProductName = ProductDetailsPage.get_EmailProductNameElement().getText();
			String strEmailProductNameTrim = CommonMethods.getStringTrimmingSpaces(strEmailProductName);
			String strEmailProductKey = ProductDetailsPage.get_EmailProductKeyElement().getText();
			String strEmailProductKeyTrim = CommonMethods.getStringTrimmingSpaces(strEmailProductKey);
			String strEmailProductPrice = ProductDetailsPage.get_EmailProductPriceElement().getText();
			String strEmailProductPriceTrim = CommonMethods.getStringTrimmingSpaces(strEmailProductPrice);
			Reporter.log("Product name on Email specification model=> " + strEmailProductName);
			Reporter.log("Product key on Email specification model=> " + strEmailProductKey);
			Reporter.log("Product price on Email specification model=> " + strEmailProductPrice);

			if (strPdpItemNameTrim.equals(strEmailProductNameTrim) && strPdpItemKeyTrim.equals(strEmailProductKeyTrim)
					&& strPdpItemPriceTrim.contains(strEmailProductPriceTrim)) {
				System.out.println(
						"Pre validation================>Product details are match on Email specification model");
				Reporter.log("Pre validation================>Product details are match on Email specification model");
				System.out.println("Item name=>" + strEmailProductName + "Item key=>" + strEmailProductKey
						+ "Item price=>" + strEmailProductPrice + "matches on email specification model");
				Reporter.log("Item name=>" + strEmailProductName + "Item key=>" + strEmailProductKey + "Item price=>"
						+ strEmailProductPrice + "Matches on email specification model");

			} else {
				System.out.println(
						"Pre validation================>Product details are not match on Email specification model");
				Reporter.log(
						"Pre validation================>Product details are match not on Email specification model");
				System.out.println("Item name=>" + strEmailProductName + "Item key=>" + strEmailProductKey
						+ "Item price=>" + strEmailProductPrice + "not matches on email specification model");
				Reporter.log("Item name=>" + strEmailProductName + "Item key=>" + strEmailProductKey + "Item price=>"
						+ strEmailProductPrice + "not matches on email specification model");
				Assert.fail("Product details not match on email specification model");
			}

			boolean isSenderNameEmpty = ProductDetailsPage.get_SenderNameElement().getAttribute("value").isEmpty();
			boolean isSenderEmailEmpty = ProductDetailsPage.get_SenderEmailElement().getAttribute("value").isEmpty();

			if (isSenderNameEmpty && isSenderEmailEmpty) {
				System.out.println(
						"Pre validation================>Sender name and  email id by default not present user is  not login");

				Reporter.log(
						"Pre validation================>Sender name and  email id by default not present user is  not login");

				ProductDetailsPage.enter_SenderName(senderName);
				ProductDetailsPage.enter_SenderEmailId(senderEmail);
			}

			ProductDetailsPage.enter_RecipientsName(recipientName);
			ProductDetailsPage.enter_RecipientsEmail(recipientEmail);
			ProductDetailsPage.enter_Message(message);

			ProductDetailsPage.click_SendEmailButton();

			try {

				boolean isMailSendConformationMsgExist = CommonMethods.waitTillElementIsVisible(
						getInstance().getDriver(),
						"xpath ==" + PropertyLoader.getInstance().getProperty(
								"Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.mailSendConformationmsgXpath"),
						20);
				String strMailSendConformationMsg = ProductDetailsPage.get_MailSendConformationMsgElement().getText();
				System.out.println("Post validation=========>isMailSendConformationMsgExist=========> "
						+ isMailSendConformationMsgExist);
				Reporter.log("Post validation=========>isMailSendConformationMsgExist=========> "
						+ isMailSendConformationMsgExist);
				if (isMailSendConformationMsgExist && strMailSendConformationMsg.contains(mailConformationMsg)) {
					Reporter.log("Mail send conformation message seen on web=> " + strMailSendConformationMsg);
					System.out.println("Mail send successfully");
					Reporter.log("Mail send successfully");

				}
			} catch (Exception e) {
				System.out.println(
						"Post validation================>Mail send conformation message not seen on web or madetory field are not fill properly");
				Reporter.log(
						"Post validation================>Mail send conformation message not seen on web or madetory field are not fill properly ");
				System.out.println("Mail not send successfully");
				Assert.assertTrue(false, "Mail send successfully");
			}

		} else {
			///////////////////
			// future Enhancement

		}
	}

	public static void interactShareCartByMailCancel(boolean flagClickCancelButton)
			throws InterruptedException, ParseException {

		ProductDetailsPage.click_MenuBarShareTab();

		ProductDetailsPage.click_EmailSpecifications();
		if (flagClickCancelButton) {
			ProductDetailsPage.click_CancelButton();
		} else {
			ProductDetailsPage.click_CrossIcon();
		}

		boolean isProductNamePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath((PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductNamexpath"))));

		boolean isProductKeyPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath((PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductKeyxpath"))));

		boolean isProductPricePresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath((PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ItemPrice"))));

		if (isProductNamePresent && isProductKeyPresent && isProductPricePresent && flagClickCancelButton) {
			System.out.println(
					"Post validation================>is Product name present on PDP=> " + isProductNamePresent);
			Reporter.log("Post validation================>is Product name present on PDP=> " + isProductNamePresent);
			System.out
					.println("Post validation================>is Product Key present on PDP=> " + isProductKeyPresent);
			Reporter.log("Post validation================>is Product Key present on PDP=> " + isProductKeyPresent);
			System.out.println(
					"Post validation================>is Product Price present on PDP=> " + isProductPricePresent);
			Reporter.log("Post validation================>is Product Price present on PDP=> " + isProductPricePresent);

			System.out.println("Post validation================>After click on cancel button return back to PDP page");
			Reporter.log("Post validation================>After click on cancel button return back to PDP page");

		} else if (isProductNamePresent && isProductKeyPresent && isProductPricePresent && !flagClickCancelButton) {

			System.out.println(
					"Post validation================>is Product name present on PDP=> " + isProductNamePresent);
			Reporter.log("Post validation================>is Product name present on PDP=> " + isProductNamePresent);
			System.out
					.println("Post validation================>is Product Key present on PDP=> " + isProductKeyPresent);
			Reporter.log("Post validation================>is Product Key present on PDP=> " + isProductKeyPresent);
			System.out.println(
					"Post validation================>is Product Price present on PDP=> " + isProductPricePresent);
			Reporter.log("Post validation================>is Product Price present on PDP=> " + isProductPricePresent);

			System.out.println("Post validation================>After click on cross icon return back to PDP page");
			Reporter.log("Post validation================>After click on cross icon return back to PDP page");
		} else {
			System.out.println("Post validation================>Not return back to PDP page");
			Reporter.log("Post validation================>Not return back to PDP page");
			Assert.fail("Post validation================>Not return back to PDP page");
		}
	}

	public static void interactShareCartByMailErrorMsg(String senderName, String recipientsName, String invalidEmail,
			String message) throws Exception {

		ProductDetailsPage.click_MenuBarShareTab();

		ProductDetailsPage.click_EmailSpecifications();
		String strRecipientName = ProductDetailsPage.get_RecipientNameElement().getAttribute("value");
		String strRecipientEmailid = ProductDetailsPage.get_RecipientEmailElement().getAttribute("value");

		String strSenderName = ProductDetailsPage.get_SenderNameElement().getAttribute("value");
		String strSenderEmailid = ProductDetailsPage.get_SenderEmailElement().getAttribute("value");
		boolean isRecipientNameEmpty = strRecipientName.isEmpty();
		boolean isRecipientEmailEmpty = strRecipientEmailid.isEmpty();
		boolean isSenderNameEmpty = strSenderName.isEmpty();
		boolean isSenderEmailEmpty = strSenderEmailid.isEmpty();

		if (isRecipientNameEmpty && isSenderNameEmpty && isRecipientEmailEmpty && isSenderEmailEmpty) {
			System.out
					.println("Pre validation======>All required field are empty before add data and user is not login");

			Reporter.log("Pre validation======>All required field are empty before add data and user is not login");

		} else {
			System.out.println(
					"Pre validation======>All required field are not empty before add data and user is  login");
			Reporter.log("Pre validation======>All required field are not empty before add data and user is  login");

		}

		ProductDetailsPage.enter_SenderName(senderName);
		ProductDetailsPage.enter_SenderEmailId(invalidEmail);
		ProductDetailsPage.enter_RecipientsName(recipientsName);
		ProductDetailsPage.enter_RecipientsEmail(invalidEmail);
		ProductDetailsPage.enter_Message(message);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.RecipientsNameTfXpath")));

		boolean isErrorMsgSeen = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ErrorMsgXpath")));

		String strErrorMsg = ProductDetailsPage.get_ErrorMsgElement().getText();

		if (isErrorMsgSeen && strErrorMsg.contains("Please enter")) {
			System.out.println("Post validation======>Error msg seen on text field======>" + strErrorMsg);
			Reporter.log("Post validation======>Error msg seen on text field========>" + strErrorMsg);

		} else {
			System.out.println("Post validation======>Error msg not seen on text field");
			Reporter.log("Post validation======>Error msg not seen on text field");
			Assert.fail("Error msg not seen on text field");
		}
	}

	public static void handleSurveyPopup() throws ParseException, InterruptedException {
		Thread.sleep(1000);
		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.SurveyPopup"), 2)) {
			ProductDetailsPage.click_SurveypopupCloseIcon();
		} else {
			System.out.println("Survey popup not present");
		}
	}

	public static void SubmitCustomerReview(int iTestCaseRow) throws Throwable {
		int reviewSubmitCount = 0;
		int alreadyReviewedCount = 0;

		boolean isProductReviewWindowVisible = false;
		boolean issubmitReviewMsgVisible = false;
		boolean isUserAlreadysubmitReviewMsgVisible = false;
		boolean isOopsSomethingWentWrongMsgVisible = false;
		// String trimmedString = "";
		@SuppressWarnings("unused")
		String searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsCustomerReview.Col_SearchKey);
		String username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsCustomerReview.Col_Username);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsCustomerReview.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsCustomerReview.Col_SearchKey_QA);
			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsCustomerReview.Col_Username_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsCustomerReview.Col_Password_QA);

		} else {
			searchKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview.Col_SearchKey_QA_CA);
			username = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsCustomerReview.Col_Username_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsCustomerReview.Col_Password_QA_CA);

		}
		String strRating = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsCustomerReview.Col_Rating);
		int randomRating = CommonMethods.getRandomInt(1, Integer.parseInt(strRating));
		String strFinalRandomRating = String.valueOf(randomRating);

		String strReviewTitle = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsCustomerReview.Col_ReviewTittle);

		String strReviewDetails = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsCustomerReview.Col_WriteReview);

		Reporter.log("Login to Site");
		LoginGecWebAction.completeSignIn(username, password);

		do {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(
					PropertyLoader.getInstance().getProperty("ProductReviewItemKeyList"), 1, 1);

			// SearchResultAction.navigateToPDPageByDynamicSearchItems("INPUT-USA-QAPRODCommonSearchItemList",
			// 1, 1);

			Reporter.log("Verify Submit_Review... ");
			WriteProductReview(strFinalRandomRating, strReviewTitle, strReviewDetails);
			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.Review.AlertMsg"),
					10)) {

				isUserAlreadysubmitReviewMsgVisible = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("Products.ProducutDetailsPage.Review.AlertMsg")),
								"")
						.getText().trim().contains(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AlreadyReviewedMsg"));

				if (isUserAlreadysubmitReviewMsgVisible) {

					alreadyReviewedCount++;
				}

				issubmitReviewMsgVisible = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("Products.ProducutDetailsPage.Review.AlertMsg")),
								"")
						.getText().trim().contains(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.ReviewSuccessMsg"));
				if (issubmitReviewMsgVisible) {
					Reporter.log("Review Submitted Sccessfully with rating" + strFinalRandomRating + " ... ");
					Thread.sleep(10000);
					isProductReviewWindowVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.ReviewSubmit"),
							5);
					Assert.assertTrue(!isProductReviewWindowVisible,
							"Product Review submitted and review window closed");
					reviewSubmitCount++;
				}
			} else {
				isOopsSomethingWentWrongMsgVisible = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("Products.ProducutDetailsPage.Review.OopssomethingwentwrongMsg")),
								"")
						.getText().trim().contains(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.Review.OopssomethingwentwrongMsgText"));
				if (isOopsSomethingWentWrongMsgVisible) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "OopsSomethingMsgProductReview");
					Assert.assertFalse(isOopsSomethingWentWrongMsgVisible,
							"Product review--> 'Oops something went wrong' msg displayed");
				}
			}

		} while (reviewSubmitCount < 1 && alreadyReviewedCount < 10);
		if (alreadyReviewedCount >= 10) {
			Assert.fail("Already reviewed product count exceed by 10");
		}
	}

	public static void SubmitCustomerReview_N24(int iTestCaseRow) throws Throwable {
		int reviewSubmitCount = 0;
		int alreadyReviewedCount = 0;

		boolean isProductReviewWindowVisible = false;
		boolean issubmitReviewMsgVisible = false;
		boolean isUserAlreadysubmitReviewMsgVisible = false;
		boolean isOopsSomethingWentWrongMsgVisible = false;
		// String trimmedString = "";
		@SuppressWarnings("unused")
		String strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsCustomerReview_N24.Col_ItemKeys_PROD_USA);
		String strUsername = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsCustomerReview_N24.Col_EmailID_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsCustomerReview_N24.Col_Password_PROD_USA);

		String strReviewTitle = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsCustomerReview_N24.Col_ReviewTittle_PROD_USA);

		String strReviewDetails = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsCustomerReview_N24.Col_WriteReview_PROD_USA);
		String strRating = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsCustomerReview_N24.Col_Rating_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ItemKeys_UAT_USA);
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_EmailID_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Password_UAT_USA);

			strReviewTitle = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ReviewTittle_UAT_USA);

			strReviewDetails = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_WriteReview_UAT_USA);
			strRating = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Rating_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ItemKeys_UAT_CANADA);
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_EmailID_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Password_UAT_CANADA);

			strReviewTitle = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ReviewTittle_UAT_CANADA);

			strReviewDetails = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_WriteReview_UAT_CANADA);
			strRating = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Rating_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ItemKeys_QA_USA);
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_EmailID_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Password_QA_USA);

			strReviewTitle = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ReviewTittle_QA_USA);

			strReviewDetails = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_WriteReview_QA_USA);
			strRating = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Rating_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ItemKeys_QA_CANADA);
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_EmailID_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Password_QA_CANADA);

			strReviewTitle = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ReviewTittle_QA_CANADA);

			strReviewDetails = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_WriteReview_QA_CANADA);
			strRating = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Rating_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemkey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ItemKeys_PROD_CANADA);
			strUsername = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_EmailID_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Password_PROD_CANADA);

			strReviewTitle = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_ReviewTittle_PROD_CANADA);

			strReviewDetails = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_WriteReview_PROD_CANADA);
			strRating = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsCustomerReview_N24.Col_Rating_PROD_CANADA);
		}

		int randomRating = CommonMethods.getRandomInt(1, Integer.parseInt(strRating));
		String strFinalRandomRating = String.valueOf(randomRating);

		Reporter.log("Login to Site");
		LoginGecWebAction.completeSignIn(strUsername, strPassword);

		do {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(
					PropertyLoader.getInstance().getProperty("ProductReviewItemKeyList"), 1, 1);

			// SearchResultAction.navigateToPDPageByDynamicSearchItems("INPUT-USA-QAPRODCommonSearchItemList",
			// 1, 1);

			Reporter.log("Verify Submit_Review... ");
			WriteProductReview(strFinalRandomRating, strReviewTitle, strReviewDetails);
			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.Review.AlertMsg"),
					10)) {

				isUserAlreadysubmitReviewMsgVisible = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("Products.ProducutDetailsPage.Review.AlertMsg")),
								"")
						.getText().trim().contains(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AlreadyReviewedMsg"));

				if (isUserAlreadysubmitReviewMsgVisible) {

					alreadyReviewedCount++;
				}

				issubmitReviewMsgVisible = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("Products.ProducutDetailsPage.Review.AlertMsg")),
								"")
						.getText().trim().contains(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.ReviewSuccessMsg"));
				if (issubmitReviewMsgVisible) {
					Reporter.log("Review Submitted Sccessfully with rating" + strFinalRandomRating + " ... ");
					Thread.sleep(10000);
					isProductReviewWindowVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.ReviewSubmit"),
							5);
					Assert.assertTrue(!isProductReviewWindowVisible,
							"Product Review submitted and review window closed");
					reviewSubmitCount++;
				}
			} else {
				isOopsSomethingWentWrongMsgVisible = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("Products.ProducutDetailsPage.Review.OopssomethingwentwrongMsg")),
								"")
						.getText().trim().contains(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.Review.OopssomethingwentwrongMsgText"));
				if (isOopsSomethingWentWrongMsgVisible) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "OopsSomethingMsgProductReview");
					Assert.assertFalse(isOopsSomethingWentWrongMsgVisible,
							"Product review--> 'Oops something went wrong' msg displayed");
				}
			}

		} while (reviewSubmitCount < 1 && alreadyReviewedCount < 10);
		if (alreadyReviewedCount >= 10) {
			Assert.fail("Already reviewed product count exceed by 10");
		}
	}

	public static void WriteProductReview(String numRating, String reviewTitle, String reviewDetails)
			throws InterruptedException, ParseException {

		Thread.sleep(1000);

		ProductDetailsPage.click_WriteProductReviewButton();
		ProductDetailsPage.click_ReviewRatingImage(numRating);

		ProductDetailsPage.enter_ReviewTitle(reviewTitle);
		ProductDetailsPage.enter_ReviewDetails(reviewDetails);

		ProductDetailsPage.click_ReviewSubmitButton();
		// Thread.sleep(3000);
		// Reporter.log("Tracker Chk1 ... ");
		// Thread.sleep(3000);
		// boolean isProductReviewWindowVisible =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewSubmit"),
		// 5);
		//
		// Thread.sleep(3000);
		// Reporter.log("Tracker Chk2 ... ");
		// Thread.sleep(3000);
		// Assert.assertTrue(!isProductReviewWindowVisible, "Product Review //
		// submitted and review window closed");
		// Reporter.log("Tracker Chk3 ... ");

		// Reporter.log("Review Submitted Sccessfully with rating" + numRating +
		// " ... ");
	}

	public static void verifyCallForPricingTextAtPDP(int iTestCaseRow) throws Throwable, ParseException {
		String SearchElement = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		SoftAssert objSA = new SoftAssert();

		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		if (!ConstantMain.Is_CA_Locale) {

			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		} else {

			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		// if (!ConstantMain.Is_CA_Locale) {
		// ItemKeyList =
		// PropertyLoader.getInstance().getProperty("CallForPricingItemList_USA");
		// } else {
		// ItemKeyList =
		// PropertyLoader.getInstance().getProperty("CallForPricingItemList_CA");
		// }

		if (!ItemKeyList.isEmpty())
			arraySearchElements = ItemKeyList.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice"), 10);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice")));
			String pdpItemPrice = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice")),
					"PdpItemPrice").getText().toLowerCase();
			boolean isCallForPricingItemPresent = pdpItemPrice.contains(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingText"));

			if (!isCallForPricingItemPresent) {
				objSA.assertTrue(isCallForPricingItemPresent,
						"PDP-> call for pricing text present itemKey-> " + SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"CallForPricingTestCase" + SearchElement);
			}
			boolean isAddToCartButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"), 5);
			objSA.assertFalse(isAddToCartButtonPresent,
					"PDP-> Call for pricing itemkey -> " + SearchElement + " Add to cart button present");
			ProductDetailsPage.click_MenuBarShareTab();

			if (ConstantMain.Is_CA_Locale) {
				CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
			}
			ProductDetailsPage.click_EmailSpecifications();

			String strEmailProductPrice = ProductDetailsPage.get_EmailProductPriceElement().getText().toLowerCase();

			isCallForPricingItemPresent = strEmailProductPrice.contains(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingText"));
			if (!isCallForPricingItemPresent) {
				objSA.assertTrue(isCallForPricingItemPresent,
						"PDP-> share -> Email specification model-> call for pricing text present itemKey-> "
								+ SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"CallForPricingTestCase" + SearchElement);
			}

			ProductDetailsPage.click_CrossIcon();
		}

		objSA.assertAll();
	}

	public static void verifyCallForPricingTextAtPDP_N24(int iTestCaseRow) throws Throwable, ParseException {
		String SearchElement = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		SoftAssert objSA = new SoftAssert();

		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		if (!itemKeyList.isEmpty())
			arraySearchElements = itemKeyList.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice"), 10);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice")));
			String pdpItemPrice = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice")),
					"PdpItemPrice").getText().toLowerCase();
			boolean isCallForPricingItemPresent = pdpItemPrice.contains(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingText"));

			if (!isCallForPricingItemPresent) {
				objSA.assertTrue(isCallForPricingItemPresent,
						"PDP-> call for pricing text present itemKey-> " + SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"CallForPricingTestCase" + SearchElement);
			}
			boolean isAddToCartButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"), 5);
			objSA.assertFalse(isAddToCartButtonPresent,
					"PDP-> Call for pricing itemkey -> " + SearchElement + " Add to cart button present");
			ProductDetailsPage.click_MenuBarShareTab();

			if (ConstantMain.Is_CA_Locale) {
				CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
			}
			ProductDetailsPage.click_EmailSpecifications();

			String strEmailProductPrice = ProductDetailsPage.get_EmailProductPriceElement().getText().toLowerCase();

			isCallForPricingItemPresent = strEmailProductPrice.contains(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingText"));
			if (!isCallForPricingItemPresent) {
				objSA.assertTrue(isCallForPricingItemPresent,
						"PDP-> share -> Email specification model-> call for pricing text present itemKey-> "
								+ SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"CallForPricingTestCase" + SearchElement);
			}

			ProductDetailsPage.click_CrossIcon();
		}

		objSA.assertAll();
	}

	public static void verifyFiltersAttributeValuesPresentAtPDP(ArrayList<String> filterListPDP, SoftAssert objSA,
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
		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));

		int randomIndex = CommonMethods.getRandomInt(1, productGridList.size());

		String itemKey = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();
		selectedItemKeyList.add(itemKey);
		Reporter.log("Randomely Selected Product ItemKey--> " + itemKey);

		PLPProductListingPage.get_SearchedItemName(randomIndex).click();

		for (String filterPDP : filterListPDP) {
			int loopCount = 1;
			ftrPDP = filterPDP;
			System.out.println("filterPDP--> " + filterPDP);

			filterAttributeValues = selectedAttributeWithFilterNameList.get(filterPDP);

			Reporter.log("PDP>>> Verify filter---> '" + filterPDP + "' having value ---> " + filterAttributeValues);

			if (pdpPageCount > 1 && isNavigatetoPLP && productGridList.size() > 1) {

				do {
					randomIndex = CommonMethods.getRandomInt(1, productGridList.size());

					itemKey = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();

					loopCount++;
				} while (selectedItemKeyList.contains(itemKey) && loopCount < 5);
				if (!(selectedItemKeyList.contains(itemKey))) {
					selectedItemKeyList.add(itemKey);
				}
				Reporter.log("Randomely Selected Product ItemKey--> " + itemKey);

				PLPProductListingPage.get_SearchedItemName(randomIndex).click();
			}
			isFilterContainsMultipleValues = filterAttributeValues.size() > 1;

			for (String ftrAttributeValue : filterAttributeValues) {

				boolean isSpecialPriceFilterApplied = CommonMethods.getStringTrimmingSpaces(filterPDP).contains(
						PropertyLoader.getInstance().getProperty("Plp.LeftFilters.SpecialPriceAttributeText"));

				if (isSpecialPriceFilterApplied) {

					isAppliedFilterValueMatch = CommonMethods
							.getStringTrimmingSpaces(ProductDetailsPage.get_SpecialPriceText().getText().toLowerCase())
							.contains(ftrAttributeValue.toLowerCase());

					if (!isAppliedFilterValueMatch) {
						continue;
					}

					objSA.assertTrue(isAppliedFilterValueMatch,
							"PDP >>> Apllied filter-> '" + filterPDP + "' Attribute value-> '" + ftrAttributeValue
									+ "' match with PLP >>> selected filter value-> '" + ftrAttributeValue + "'");

					isAttributeNamePresentAtPDP = true;
				}
				boolean isFreeShippingFilterApplied = CommonMethods.getStringTrimmingSpaces(filterPDP).contains(
						PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FreeShippingAttributeText"));

				if (isFreeShippingFilterApplied) {

					String freeShippingTextPDP = ProductDetailsPage.get_freeShippingText().getText();

					isAppliedFilterValueMatch = CommonMethods.getStringTrimmingSpaces(filterPDP)
							.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(freeShippingTextPDP));

					objSA.assertTrue(isAppliedFilterValueMatch,
							"PDP >>> Apllied filter-> '" + filterPDP + "' Attribute value-> '" + freeShippingTextPDP
									+ "' match with PLP >>> selected filter value-> '" + ftrAttributeValue + "'");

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

								// isAppliedFilterValueMatch =
								// isDoubleValueInRange(ftrAttributeValue,
								// attributeValue);

								isAppliedFilterValueMatch = PLPProductListingAction
										.isValueInRangeFromMultipleRanges(filterAttributeValues, attributeValue);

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
											+ "' match with PLP >>> selected filter value-> '" + ftrAttributeValue
											+ "'");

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

	@SuppressWarnings("unused")
	public static Map<String, Double> getDifferantDiscountPricesFromPDP(Map<String, Double> discountPrice,
			String strDiscountType, String itemKey) throws Throwable {

		Map<Integer, Double> priceBreakPrice = new TreeMap<>();
		double strPriceBreakPrice = 0;
		String strValue = "";
		int randomIndex = 0;
		int randomQty = 0;
		int loopCount = 1;
		String strOriginalProductPrice = "";
		Integer minQtyForBulkOrder = 0;
		double originalProductPrice = 0;
		boolean isElementPresent = false;
		String strDiscountTypeLabelXpath = "";
		if (strDiscountType
				.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("productdetialsPage.ClearanceText"))) {
			strDiscountTypeLabelXpath = PropertyLoader.getInstance()
					.getProperty("ProductDetailsPage.SpecialPriceSection.ClearacneDiscountLable");
		} else if (strDiscountType
				.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("productdetialsPage.PromotionalText"))) {
			strDiscountTypeLabelXpath = PropertyLoader.getInstance()
					.getProperty("ProductDetailsPage.SpecialPriceSection.PromotionalDiscountLable");
		}
		if (strDiscountType
				.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("productdetialsPage.ClearanceText"))
				|| strDiscountType.equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PromotionalText"))) {

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecialPriceSection.DiscountLable"),
					10);
			String strDiscountLable = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.SpecialPriceSection.DiscountLable")),
							"")
					.getText();

			isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strDiscountTypeLabelXpath, 10);
			while (!isElementPresent && loopCount <= 6) {
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

				isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strDiscountTypeLabelXpath, 5);
				loopCount++;
			}

			Assert.assertTrue(isElementPresent, "'Discount text' present within itemkeylist items");

			String strSavingPrice = ProductDetailsPage.get_DiscountedSavingPrice().getText();

			strSavingPrice = strSavingPrice.trim();
			strSavingPrice = strSavingPrice.substring((strSavingPrice.indexOf("$") + 1), strSavingPrice.indexOf("("));
			int strProductQty = Integer.parseInt(ProductDetailsPage.get_ItemQty().getText());
			strSavingPrice = String.valueOf(Double.valueOf(strSavingPrice) * strProductQty);
			System.out.println("strSavingPrice--> " + Double.valueOf(strSavingPrice));

			discountPrice.put(strDiscountType, Double.valueOf(strSavingPrice));
		} else if (strDiscountType
				.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("productdetialsPage.AutoreorderText"))) {

			isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton"), 5);
			while (!isElementPresent && loopCount <= 6) {
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

				isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton"),
						5);
				loopCount++;
			}
			Assert.assertTrue(isElementPresent, "'Autoreorder button' present within itemkeylist items");
			strOriginalProductPrice = ProductDetailsPage.get_ItemPrice().getText();

			originalProductPrice = CommonMethods.getNumericDollerAmount(strOriginalProductPrice);

			ProductDetailsAction.autoReorderFunctionality();

			double calAutoreorderPrice = CommonMethods.getRoundOffNumberWithPrecision(originalProductPrice * 0.15);
			int strProductQty = Integer.parseInt(ProductDetailsPage.get_ItemQty().getText());
			calAutoreorderPrice = calAutoreorderPrice * strProductQty;

			System.out.println("calAutoreorderPrice--> " + calAutoreorderPrice);

			discountPrice.put(strDiscountType, calAutoreorderPrice);
		} else if (strDiscountType
				.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"))) {

			isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid"), 10);
			while (!isElementPresent && loopCount <= 6) {
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

				isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid"), 5);
				loopCount++;
			}

			Assert.assertTrue(isElementPresent, "'Price break' section present within itemkeylist items");
			strOriginalProductPrice = ProductDetailsPage.get_ItemPrice().getText();
			originalProductPrice = CommonMethods.getNumericDollerAmount(strOriginalProductPrice);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid"), 10);

			List<WebElement> priceBreakSectionRowList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakRows")));

			for (int i = 1; i <= priceBreakSectionRowList.size(); i++) {

				List<WebElement> priceBreakSectionColList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakRows") + "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakColumns")));

				System.out.println("priceBreakSectionColList---> " + priceBreakSectionColList.size());

				for (int j = priceBreakSectionColList.size(); j >= 1; j--) {

					if (j % 2 == 0) {
						strValue = ProductDetailsPage.get_PriceBreakSectionPrice(i).getText();
						strPriceBreakPrice = CommonMethods.getNumericDollerAmount(strValue);
					} else {
						strValue = ProductDetailsPage.get_PriceBreakSectionQty(i, j).getText();
						strValue = strValue.replaceAll("[^0-9,^+,^-]", "");
						if (strValue.contains("+")) {

							strValue = strValue.replaceAll("[^0-9]", "");

							for (int k = Integer.valueOf(strValue); k <= 10000; k++) {
								priceBreakPrice.put(k, strPriceBreakPrice);
							}

						} else {
							if (Double.valueOf(originalProductPrice) != (strPriceBreakPrice)) {

								strValue = strValue.replaceAll("[^0-9,^-]", "");

								String strMin = strValue.substring(0, strValue.indexOf("-"));
								String strMax = strValue.substring(strValue.indexOf("-") + 1);

								// System.out.println("str1-->" + strMin + "||
								// str2--> " + strMax);

								for (int k = Integer.valueOf(strMin); k <= Integer.valueOf(strMax); k++) {
									// System.out.println("k-->" + k);
									priceBreakPrice.put(k, strPriceBreakPrice);
								}
							}
						}

					}

				}
			}

			Set<Integer> keySeries = priceBreakPrice.keySet();
			for (Integer string : keySeries) {
				minQtyForBulkOrder = string;
				break;
			}
			System.out.println("Min Qty for bulk order--> " + minQtyForBulkOrder);

			// System.out.println("priceBreakPrice--> " + priceBreakPrice);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					"//*[@class='flexDisplay priceSection']//*[@class='verticalFlex pdpqty']//*[@id='mui-component-select-country']"));
			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
					"//*[@class='flexDisplay priceSection']//*[@class='verticalFlex pdpqty']//*[@id='mui-component-select-country']"),
					"quantityListBox");
			Thread.sleep(5000);
			List<WebElement> qty = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					"//*[@class='MuiList-root MuiMenu-list MuiList-padding']//*[@class='MuiListItemText-root selectOptionsText']/span"));

			int qtyCount = qty.size();
			if (minQtyForBulkOrder > qtyCount) {
				randomIndex = qtyCount - 1;
			} else {
				randomIndex = CommonMethods.getRandomInt((minQtyForBulkOrder - 1), (qtyCount - 1));
			}
			for (int l = 0; l < qtyCount; l++) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
						"//*[@class='MuiList-root MuiMenu-list MuiList-padding']//*[@class='MuiListItemText-root selectOptionsText']/span["
								+ l + "]"));

				WebElement strRandomListBoxQtyIndex = qty.get(randomIndex);

				String strRandomListBoxQty = strRandomListBoxQtyIndex.getText();
				if (strRandomListBoxQty.contains("+")) {
					randomIndex = Integer.valueOf(strRandomListBoxQty.replaceAll("[^0-9]", ""));
					strRandomListBoxQtyIndex.click();

					randomQty = CommonMethods.getRandomInt(minQtyForBulkOrder, 200);
					ProductDetailsPage.enter_ItemQty(String.valueOf(randomQty));

					System.out.println("Selected random Index--> " + randomIndex);
					System.out.println("Selected random Qty--> " + randomQty);
					// Reporter.log("Selected Qty--> " + randomQty);
					break;
				} else {

					randomQty = Integer.valueOf(strRandomListBoxQty);
					System.out.println("Selected random Index--> " + randomIndex);
					System.out.println("Selected random Qty--> " + randomQty);
					Reporter.log("Selected Qty--> " + randomQty);
					(strRandomListBoxQtyIndex).click();

					break;

				}
			}

			double bulkQtyPricePresentAtWeb = priceBreakPrice.get(randomQty);

			// **Cal bulk qty discount

			strOriginalProductPrice = ProductDetailsPage.get_ItemPrice().getText();

			originalProductPrice = CommonMethods.getNumericDollerAmount(strOriginalProductPrice);

			double calBulkQtyDiscount = CommonMethods
					.getRoundOffNumber((originalProductPrice - bulkQtyPricePresentAtWeb) * randomQty);

			System.out.println("calBulkQtyDiscount--> " + calBulkQtyDiscount);
			discountPrice.put(PropertyLoader.getInstance().getProperty("productdetialsPage.BulkQtyText"),
					calBulkQtyDiscount);

			CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath")),
					Keys.TAB, "Add to cart");
		}
		return discountPrice;
	}

	public static void verifyOutOfStockFunctionality(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int stickyHeaderloopCnt = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

		boolean isOutOfStockSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 10);
		while (!isOutOfStockSectionPresent && loopCount <= 6) {
			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
			isOutOfStockSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 10);
			loopCount++;
		}
		objSA.assertTrue(isOutOfStockSectionPresent, "PDP-> Itemkey-> " + itemKey + " Out of stock section present");
		if (isOutOfStockSectionPresent) {

			String strOutOfStockText = ProductDetailsPage.get_OutOfStockButton().getText();
			boolean isOutOfStockCTAPresent = strOutOfStockText.equalsIgnoreCase("Out of Stock");

			subTCList.add(
					"PDP --> 'Add to cart' CTA replace with 'out of stock' CTA Status =>" + isOutOfStockCTAPresent);
			objSA.assertTrue(isOutOfStockCTAPresent, "PDP-> Out of Stock button-> Out of stock text present");
			Reporter.log("PDP--> Verify 'out of stock' CTA disabled or not");
			boolean isOutOfStockCTAEnabled = ProductDetailsPage.get_OutOfStockButton().isEnabled();
			subTCList.add("PDP -->'Out of stock' CTA should be disabled Status =>" + !isOutOfStockCTAEnabled);
			objSA.assertFalse(isOutOfStockCTAEnabled, "PDP-> Out of stock CTA enabled");
			Reporter.log("PDP --> 'Out Of Stock' CTA Enabled--> " + isOutOfStockCTAEnabled);

			boolean isRestockMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 10);
			objSA.assertTrue(isRestockMsgPresent, "PDP-> Out of stock section-> Restock msg present");
			Reporter.log("PDP-> Restock message at web-> " + ProductDetailsPage.get_ReStockMsg().getText());
			Reporter.log("PDP-> Self notification alert message at web-> "
					+ ProductDetailsPage.get_NotificationMsg().getText());

			boolean isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader"),
					5);
			Reporter.log("Sticky header -->  Verify 'out of stock' CTA greyed out or not ");
			while (!isStickyHeaderPresent && stickyHeaderloopCnt < 15) {
				JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
				js.executeScript("window.scrollBy(0,150)", "");

				isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader"),
						1);

				stickyHeaderloopCnt++;
			}
			boolean isStickyHeaderOutOfStockCTAEnabled = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.StickyHeader.AddToCartButton")),
							"")
					.isEnabled();
			Reporter.log("Sticky header --> 'Out Of Stock' CTA Enabled--> " + isStickyHeaderOutOfStockCTAEnabled);
			subTCList.add("PDP -->  Sticky header --> 'Out of stock' CTA should be disabled Status =>"
					+ !isStickyHeaderOutOfStockCTAEnabled);
			objSA.assertFalse(isStickyHeaderOutOfStockCTAEnabled,
					"PDP --> Sticky header --> 'Out of stock' CTA enabled");
			ProductDetailsPage.enter_OutOfStockEmailId(userName);

			ProductDetailsPage.click_OutOfStockSubmit();

			boolean isStockNotificationEmailAlertMsgPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ProductDetailsPage.OutOfStockSection.ReStockNotificationMsg"), 10);
			objSA.assertTrue(isStockNotificationEmailAlertMsgPresent,
					"PDP-> Out of stock section->PDP-> Enter Email id-> Click submit button-> Notification message present");
			Reporter.log("PDP-> Enter Email id-> Click submit button-> Notification message at web-> "
					+ ProductDetailsPage.get_RestockNotificationMsg().getText());

		} else {
			objSA.assertTrue(isOutOfStockSectionPresent, "Out of stock section present in provided item list");
		}
		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public static void verifyOutOfStockFunctionality_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int stickyHeaderloopCnt = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

		boolean isOutOfStockSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 10);
		while (!isOutOfStockSectionPresent && loopCount <= 6) {
			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
			isOutOfStockSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 15);
			loopCount++;
		}
		objSA.assertTrue(isOutOfStockSectionPresent,
				"PDP-> Itemkeylist ---> " + itemKeyList + " Out of stock section present");
		if (isOutOfStockSectionPresent) {

			String strOutOfStockText = ProductDetailsPage.get_OutOfStockButton().getText();
			boolean isOutOfStockCTAPresent = strOutOfStockText.equalsIgnoreCase("Out of Stock");

			subTCList.add(
					"PDP --> 'Add to cart' CTA replace with 'out of stock' CTA Status =>" + isOutOfStockCTAPresent);
			objSA.assertTrue(isOutOfStockCTAPresent, "PDP-> Out of Stock button-> Out of stock text present");
			Reporter.log("PDP--> Verify 'out of stock' CTA disabled or not");
			boolean isOutOfStockCTAEnabled = ProductDetailsPage.get_OutOfStockButton().isEnabled();
			subTCList.add("PDP -->'Out of stock' CTA should be disabled Status =>" + !isOutOfStockCTAEnabled);
			objSA.assertFalse(isOutOfStockCTAEnabled, "PDP-> Out of stock CTA enabled");
			Reporter.log("PDP --> 'Out Of Stock' CTA Enabled--> " + isOutOfStockCTAEnabled);

			boolean isRestockMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 10);
			objSA.assertTrue(isRestockMsgPresent, "PDP-> Out of stock section-> Restock msg present");
			Reporter.log("PDP-> Restock message at web-> " + ProductDetailsPage.get_ReStockMsg().getText());
			Reporter.log("PDP-> Self notification alert message at web-> "
					+ ProductDetailsPage.get_NotificationMsg().getText());

			boolean isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader"),
					5);
			Reporter.log("Sticky header -->  Verify 'out of stock' CTA greyed out or not ");
			while (!isStickyHeaderPresent && stickyHeaderloopCnt < 15) {
				JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
				js.executeScript("window.scrollBy(0,150)", "");

				isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader"),
						1);

				stickyHeaderloopCnt++;
			}
			boolean isStickyHeaderOutOfStockCTAEnabled = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.StickyHeader.AddToCartButton")),
							"")
					.isEnabled();
			Reporter.log("Sticky header --> 'Out Of Stock' CTA Enabled--> " + isStickyHeaderOutOfStockCTAEnabled);
			subTCList.add("PDP -->  Sticky header --> 'Out of stock' CTA should be disabled Status =>"
					+ !isStickyHeaderOutOfStockCTAEnabled);
			objSA.assertFalse(isStickyHeaderOutOfStockCTAEnabled,
					"PDP --> Sticky header --> 'Out of stock' CTA enabled");
			ProductDetailsPage.enter_OutOfStockEmailId(userName);

			ProductDetailsPage.click_OutOfStockSubmit();

			boolean isStockNotificationEmailAlertMsgPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ProductDetailsPage.OutOfStockSection.ReStockNotificationMsg"), 10);
			objSA.assertTrue(isStockNotificationEmailAlertMsgPresent,
					"PDP-> Out of stock section->PDP-> Enter Email id-> Click submit button-> Notification message present");
			Reporter.log("PDP-> Enter Email id-> Click submit button-> Notification message at web-> "
					+ ProductDetailsPage.get_RestockNotificationMsg().getText());

		} else {
			objSA.assertTrue(isOutOfStockSectionPresent, "Out of stock section present in provided item list");
		}
		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public static void verifyCompareFunctionality(int iTestCaseRow) throws Throwable {
		Map<String, Double> ProductNamePriceKeyValue = new HashMap<String, Double>();
		SoftAssert objSA = new SoftAssert();

		boolean isProductNameMatch = false;
		int loopCount = 0;
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

		boolean isCompareSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList"), 10);
		while (!isCompareSectionPresent && loopCount <= 3) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

			isCompareSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList"), 10);
			loopCount++;
		}

		if (isCompareSectionPresent) {

			List<WebElement> compareSectionList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList")));

			for (int i = 1; i <= compareSectionList.size(); i++) {
				String strPDPItemName = CommonMethods
						.getStringTrimmingSpaces(ProductDetailsPage.get_ItemNameElement().getText());

				double strPDPItemPrice = CommonMethods
						.getNumericDollerAmount(ProductDetailsPage.get_ItemPrice().getText());

				ProductNamePriceKeyValue.put(strPDPItemName, strPDPItemPrice);
				String strPDPCompareItemName = ProductDetailsPage.get_CompareProductName(i).getText();
				strPDPCompareItemName = CommonMethods.getStringTrimmingSpaces(strPDPCompareItemName);
				double strPDPCompareItemPrice = CommonMethods
						.getNumericDollerAmount(ProductDetailsPage.get_CompareProductPrice(i).getText());
				ProductNamePriceKeyValue.put(strPDPCompareItemName, strPDPCompareItemPrice);
				ProductDetailsPage.click_Compare(i);

				// Start product compare page

				String strCurrentPgURL = getInstance().getDriver().getCurrentUrl();
				List<WebElement> compareProductGridList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.compare.ProductComparePage.CompareItemGrid")));

				ArrayList<String> PDPProductList = new ArrayList<String>(ProductNamePriceKeyValue.keySet());
				for (int j = 0; j < PDPProductList.size(); j++) {
					String strPDPProductName = PDPProductList.get(j);
					System.out.println("Product name--> " + strPDPProductName);

					for (int k = 1; k <= compareProductGridList.size(); k++) {
						WebElement CompareGridProduct = CompareProductsAtpicGroupGridPage.get_ProductName(k);
						String strCompareGridProductName = CommonMethods
								.getStringTrimmingSpaces(CompareGridProduct.getText());
						System.out.println("ItemKey--> " + CompareGridProduct.getAttribute("itemkey"));
						boolean isUrlContainsItemKey = strCurrentPgURL
								.contains(CompareGridProduct.getAttribute("itemkey"));
						objSA.assertTrue(isUrlContainsItemKey,
								"URL Contains ItemKey--> " + CompareGridProduct.getAttribute("itemkey"));
						isProductNameMatch = strPDPProductName.equalsIgnoreCase(strCompareGridProductName);
						if (isProductNameMatch) {
							String strCompareProductPrice = CompareProductsAtpicGroupGridPage.get_ProductPrice(k)
									.getText();

							strCompareProductPrice = String
									.valueOf(CommonMethods.getNumericDollerAmount(strCompareProductPrice));
							System.out.println(
									"PDPProductPrice--> " + ProductNamePriceKeyValue.get(strCompareGridProductName));

							System.out.println("ProductComparePage-> ProductPrice--> " + strCompareProductPrice);

							boolean isProductPriceMatch = ProductNamePriceKeyValue
									.get(strCompareGridProductName) == Double.parseDouble(strCompareProductPrice);

							objSA.assertTrue(isProductPriceMatch, "ProductComparePage-> Product Price-> "
									+ ProductNamePriceKeyValue.get(strCompareGridProductName) + " Match");

							break;

						}

					}

					objSA.assertTrue(isProductNameMatch,
							"ProductComparePage-> Product Name-> " + strPDPProductName + " Match");

				}

				if (compareSectionList.size() > 1) {

					PLPProductListingPage.click_CompareBackButton();
					ProductNamePriceKeyValue.clear();
				}
			}

		}

		// Reporter.log("Itemkey list compare section not present------> " +
		// compareSectionNotPresentItemKeyList);
		objSA.assertAll();
	}

	public static void verifyCompareFunctionality_N24(int iTestCaseRow) throws Throwable {
		Map<String, Double> ProductNamePriceKeyValue = new HashMap<String, Double>();
		SoftAssert objSA = new SoftAssert();

		boolean isProductNameMatch = false;
		int loopCount = 0;

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

		boolean isCompareSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList"), 10);
		while (!isCompareSectionPresent && loopCount <= 3) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

			isCompareSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList"), 10);
			loopCount++;
		}

		if (isCompareSectionPresent) {

			List<WebElement> compareSectionList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList")));

			for (int i = 1; i <= compareSectionList.size(); i++) {
				String strPDPItemName = CommonMethods
						.getStringTrimmingSpaces(ProductDetailsPage.get_ItemNameElement().getText());

				double strPDPItemPrice = CommonMethods
						.getNumericDollerAmount(ProductDetailsPage.get_ItemPrice().getText());

				ProductNamePriceKeyValue.put(strPDPItemName, strPDPItemPrice);
				String strPDPCompareItemName = ProductDetailsPage.get_CompareProductName(i).getText();
				strPDPCompareItemName = CommonMethods.getStringTrimmingSpaces(strPDPCompareItemName);
				double strPDPCompareItemPrice = CommonMethods
						.getNumericDollerAmount(ProductDetailsPage.get_CompareProductPrice(i).getText());
				ProductNamePriceKeyValue.put(strPDPCompareItemName, strPDPCompareItemPrice);
				ProductDetailsPage.click_Compare(i);

				// Start product compare page

				String strCurrentPgURL = getInstance().getDriver().getCurrentUrl();
				List<WebElement> compareProductGridList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.compare.ProductComparePage.CompareItemGrid")));

				ArrayList<String> PDPProductList = new ArrayList<String>(ProductNamePriceKeyValue.keySet());
				for (int j = 0; j < PDPProductList.size(); j++) {
					String strPDPProductName = PDPProductList.get(j);
					System.out.println("Product name--> " + strPDPProductName);

					for (int k = 1; k <= compareProductGridList.size(); k++) {
						WebElement CompareGridProduct = CompareProductsAtpicGroupGridPage.get_ProductName(k);
						String strCompareGridProductName = CommonMethods
								.getStringTrimmingSpaces(CompareGridProduct.getText());
						System.out.println("ItemKey--> " + CompareGridProduct.getAttribute("itemkey"));
						boolean isUrlContainsItemKey = strCurrentPgURL
								.contains(CompareGridProduct.getAttribute("itemkey"));
						objSA.assertTrue(isUrlContainsItemKey,
								"URL Contains ItemKey--> " + CompareGridProduct.getAttribute("itemkey"));
						isProductNameMatch = strPDPProductName.equalsIgnoreCase(strCompareGridProductName);
						if (isProductNameMatch) {
							String strCompareProductPrice = CompareProductsAtpicGroupGridPage.get_ProductPrice(k)
									.getText();

							strCompareProductPrice = String
									.valueOf(CommonMethods.getNumericDollerAmount(strCompareProductPrice));
							System.out.println(
									"PDPProductPrice--> " + ProductNamePriceKeyValue.get(strCompareGridProductName));

							System.out.println("ProductComparePage-> ProductPrice--> " + strCompareProductPrice);

							boolean isProductPriceMatch = ProductNamePriceKeyValue
									.get(strCompareGridProductName) == Double.parseDouble(strCompareProductPrice);

							objSA.assertTrue(isProductPriceMatch, "ProductComparePage-> Product Price-> "
									+ ProductNamePriceKeyValue.get(strCompareGridProductName) + " Match");

							break;

						}

					}

					objSA.assertTrue(isProductNameMatch,
							"ProductComparePage-> Product Name-> " + strPDPProductName + " Match");

				}

				if (compareSectionList.size() > 1) {

					PLPProductListingPage.click_CompareBackButton();
					ProductNamePriceKeyValue.clear();
				}
			}

		}

		// Reporter.log("Itemkey list compare section not present------> " +
		// compareSectionNotPresentItemKeyList);
		objSA.assertAll();
	}

	public static void autoReorderFunctionality() throws Exception {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton")));
		ProductDetailsPage.click_AutoReorderButton();
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderGrid"), 10);

		ProductDetailsPage.click_FrequencyField();
		Thread.sleep(1000);
		List<WebElement> autoReorderFrequencyList = CommonMethods.getAllElements(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderModel.FrequencyList")));
		int randumFrequnencyIndex = CommonMethods.getRandomInt(1, (autoReorderFrequencyList.size() - 1));
		int autoreorderFrequencyCount = autoReorderFrequencyList.size();
		for (int l = 1; l < autoreorderFrequencyCount; l++) {

			String randomFrequencyName = autoReorderFrequencyList.get(randumFrequnencyIndex).getText();
			WebElement autoreorderFrequencyNameElement = autoReorderFrequencyList.get(l);
			if (autoreorderFrequencyNameElement.getText().equals(randomFrequencyName)) {
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						autoreorderFrequencyNameElement);

				autoreorderFrequencyNameElement.click();

				Reporter.log("'PDP Auto Reorder Model'=> Frequency Change to-> " + randomFrequencyName);

				break;
			}

		}

		ProductDetailsPage.click_CreateSubsription();
	}

	public static void verifyCustomizeItemFunctionality(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int recWidgetElementCheckCount = 1;
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		String customizeSectionProductName = "";
		double customizeSectionProductPrice = 0.0;

		String miniCartCustomizeProductName = "";
		double miniCartCustomizeProductPrice = 0.0;
		int cartFinalProductCount = 0;
		int randomIndex = 0;
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launch ed & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

		boolean isOutOfStockSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 10);
		while (isOutOfStockSectionPresent && loopCount <= 6) {
			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
			isOutOfStockSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 10);
			loopCount++;
		}

		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		boolean isCustomizeItemSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection"),
				5);
		if (isCustomizeItemSectionPresent) {
			boolean isRecommendedWidgetsPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.RecommendedWidgetGrid"),
					10);

			if (isRecommendedWidgetsPresent) {
				Thread.sleep(5000);
				List<WebElement> recWidgetCategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"ProductDetailsPage.MiniCart.CustomizeItemSection.RecommendedWidgetGrid.CategoryCount")));

				randomIndex = CommonMethods.getRandomInt(0, recWidgetCategoryList.size() - 1);

				boolean isElementDisplayed = CommonMethods.isElementDisplayed(getInstance().getDriver(),
						recWidgetCategoryList.get(randomIndex));
				System.out.println("IsElementDisplayed-> " + isElementDisplayed);
				while (!isElementDisplayed && recWidgetElementCheckCount <= 5) {
					boolean isRightArrowDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"ProductDetailsPage.MiniCart.CustomizeItemSection.RecommendedWidgetGrid.RightArrow"),
							1);

					if (isRightArrowDisplayed) {
						ProductDetailsPage.click_CustomizeRecommWidgetRightArrow();
					}
					isElementDisplayed = CommonMethods.isElementDisplayed(getInstance().getDriver(),
							recWidgetCategoryList.get(randomIndex));

					recWidgetElementCheckCount++;
				}

				recWidgetCategoryList.get(randomIndex).click();

			}

			List<WebElement> CustomizeSectionProductGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemGridList")));

			randomIndex = CommonMethods.getRandomInt(0, CustomizeSectionProductGridList.size() - 1);

			if (CustomizeSectionProductGridList.size() != 1) {
				randomIndex = (randomIndex + 1);
			}
			String strCustomizeSectionProductGridXpath = PropertyLoader.getInstance()
					.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemGridList") + "["
					+ (randomIndex) + "]";

			cartFinalProductCount = cartFinalProductCount
					+ Integer.parseInt(ProductDetailsPage.get_MiniCartCartIconProductCount().getText());
			boolean isAutoReorderSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strCustomizeSectionProductGridXpath + PropertyLoader.getInstance().getProperty(
							"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.AutoreorderSection"),
					2);
			if (isAutoReorderSectionPresent) {

				ProductDetailsPage.click_CustomizeCartProductAutoReorderCheckbox(strCustomizeSectionProductGridXpath);
				Thread.sleep(1000);
				cartFinalProductCount = cartFinalProductCount
						+ Integer.parseInt(ProductDetailsPage.get_MiniCartCartIconProductCount().getText());
				if (cartFinalProductCount != 1) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
							"PDPCustomizeCartAutoreorderChecked");
					objSA.assertFalse(true,
							"'Customize Item autoreorder section' checkbox checked Item count update at cart icon");
				}
				ProductDetailsPage.click_CustomizeCartProductAutoReorderCheckbox(strCustomizeSectionProductGridXpath);
				Thread.sleep(1000);
				cartFinalProductCount = cartFinalProductCount
						+ Integer.parseInt(ProductDetailsPage.get_MiniCartCartIconProductCount().getText());
				if (cartFinalProductCount != 1) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
							"PDPCustomizeCartAutoReorderUnchecked");
					objSA.assertFalse(true,
							"'Customize Item autoreorder section' checkbox unchecked Item count update at cart icon");
				}

			}
			customizeSectionProductName = CommonMethods.getStringTrimmingSpaces(
					ProductDetailsPage.get_CustomizeCartProductName(strCustomizeSectionProductGridXpath).getText());
			customizeSectionProductPrice = CommonMethods.getNumericDollerAmount(
					ProductDetailsPage.get_CustomizeCartProductPrice(strCustomizeSectionProductGridXpath).getText());

			ProductDetailsPage.click_CustomizeCartProductAdd(strCustomizeSectionProductGridXpath);

			Thread.sleep(1000);
			List<WebElement> MiniCartProductGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.ItemGridList")));

			for (int i = 2; i <= MiniCartProductGridList.size(); i++) {

				String strMiniProductGridXpath = PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.MiniCart.ItemGridList") + "[" + i + "]";

				miniCartCustomizeProductName = CommonMethods.getStringTrimmingSpaces(
						ProductDetailsPage.get_MiniCartCustomizeProductName(strMiniProductGridXpath).getText());
				miniCartCustomizeProductPrice = CommonMethods.getNumericDollerAmount(
						ProductDetailsPage.get_MiniCartCustomizeProductPrice(strMiniProductGridXpath).getText());

				System.out.println("Product name match-> "
						+ miniCartCustomizeProductName.equalsIgnoreCase(customizeSectionProductName));
				System.out.println("Product price match-> "
						+ String.valueOf(miniCartCustomizeProductPrice == customizeSectionProductPrice));

				objSA.assertTrue(miniCartCustomizeProductName.equalsIgnoreCase(customizeSectionProductName),
						"Irem Name-> 'Customize section'->" + customizeSectionProductName + " 'Mini cart'"
								+ miniCartCustomizeProductName + "Match.");
				objSA.assertTrue(miniCartCustomizeProductPrice == customizeSectionProductPrice,
						"Irem Price-> 'Customize section'->" + customizeSectionProductPrice + " 'Mini cart'"
								+ miniCartCustomizeProductPrice + "Match.");
				Thread.sleep(1000);
			}
		}

		objSA.assertAll();
	}

	public static void verifyCustomizeItemFunctionality_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int recWidgetElementCheckCount = 1;
		SoftAssert objSA = new SoftAssert();
		String customizeSectionProductName = "";
		double customizeSectionProductPrice = 0.0;

		String miniCartCustomizeProductName = "";
		double miniCartCustomizeProductPrice = 0.0;
		int cartFinalProductCount = 0;
		int randomIndex = 0;

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launch ed & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

		boolean isOutOfStockSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 10);
		while (isOutOfStockSectionPresent && loopCount <= 6) {
			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
			isOutOfStockSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 10);
			loopCount++;
		}

		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		boolean isCustomizeItemSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection"),
				5);
		if (isCustomizeItemSectionPresent) {
			boolean isRecommendedWidgetsPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.RecommendedWidgetGrid"),
					10);

			if (isRecommendedWidgetsPresent) {
				Thread.sleep(5000);
				List<WebElement> recWidgetCategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"ProductDetailsPage.MiniCart.CustomizeItemSection.RecommendedWidgetGrid.CategoryCount")));

				randomIndex = CommonMethods.getRandomInt(0, recWidgetCategoryList.size() - 1);

				boolean isElementDisplayed = CommonMethods.isElementDisplayed(getInstance().getDriver(),
						recWidgetCategoryList.get(randomIndex));
				System.out.println("IsElementDisplayed-> " + isElementDisplayed);
				while (!isElementDisplayed && recWidgetElementCheckCount <= 5) {
					boolean isRightArrowDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"ProductDetailsPage.MiniCart.CustomizeItemSection.RecommendedWidgetGrid.RightArrow"),
							1);

					if (isRightArrowDisplayed) {
						ProductDetailsPage.click_CustomizeRecommWidgetRightArrow();
					}
					isElementDisplayed = CommonMethods.isElementDisplayed(getInstance().getDriver(),
							recWidgetCategoryList.get(randomIndex));

					recWidgetElementCheckCount++;
				}

				recWidgetCategoryList.get(randomIndex).click();

			}

			List<WebElement> CustomizeSectionProductGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemGridList")));

			randomIndex = CommonMethods.getRandomInt(0, CustomizeSectionProductGridList.size() - 1);

			if (CustomizeSectionProductGridList.size() != 1) {
				randomIndex = (randomIndex + 1);
			}
			String strCustomizeSectionProductGridXpath = PropertyLoader.getInstance()
					.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemGridList") + "["
					+ (randomIndex) + "]";

			cartFinalProductCount = cartFinalProductCount
					+ Integer.parseInt(ProductDetailsPage.get_MiniCartCartIconProductCount().getText());
			boolean isAutoReorderSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strCustomizeSectionProductGridXpath + PropertyLoader.getInstance().getProperty(
							"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.AutoreorderSection"),
					2);
			if (isAutoReorderSectionPresent) {

				ProductDetailsPage.click_CustomizeCartProductAutoReorderCheckbox(strCustomizeSectionProductGridXpath);
				Thread.sleep(1000);
				cartFinalProductCount = cartFinalProductCount
						+ Integer.parseInt(ProductDetailsPage.get_MiniCartCartIconProductCount().getText());
				if (cartFinalProductCount != 1) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
							"PDPCustomizeCartAutoreorderChecked");
					objSA.assertFalse(true,
							"'Customize Item autoreorder section' checkbox checked Item count update at cart icon");
				}
				ProductDetailsPage.click_CustomizeCartProductAutoReorderCheckbox(strCustomizeSectionProductGridXpath);
				Thread.sleep(1000);
				cartFinalProductCount = cartFinalProductCount
						+ Integer.parseInt(ProductDetailsPage.get_MiniCartCartIconProductCount().getText());
				if (cartFinalProductCount != 1) {
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
							"PDPCustomizeCartAutoReorderUnchecked");
					objSA.assertFalse(true,
							"'Customize Item autoreorder section' checkbox unchecked Item count update at cart icon");
				}

			}
			customizeSectionProductName = CommonMethods.getStringTrimmingSpaces(
					ProductDetailsPage.get_CustomizeCartProductName(strCustomizeSectionProductGridXpath).getText());
			customizeSectionProductPrice = CommonMethods.getNumericDollerAmount(
					ProductDetailsPage.get_CustomizeCartProductPrice(strCustomizeSectionProductGridXpath).getText());

			ProductDetailsPage.click_CustomizeCartProductAdd(strCustomizeSectionProductGridXpath);

			Thread.sleep(1000);
			List<WebElement> MiniCartProductGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.ItemGridList")));

			for (int i = 2; i <= MiniCartProductGridList.size(); i++) {

				String strMiniProductGridXpath = PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.MiniCart.ItemGridList") + "[" + i + "]";

				miniCartCustomizeProductName = CommonMethods.getStringTrimmingSpaces(
						ProductDetailsPage.get_MiniCartCustomizeProductName(strMiniProductGridXpath).getText());
				miniCartCustomizeProductPrice = CommonMethods.getNumericDollerAmount(
						ProductDetailsPage.get_MiniCartCustomizeProductPrice(strMiniProductGridXpath).getText());

				System.out.println("Product name match-> "
						+ miniCartCustomizeProductName.equalsIgnoreCase(customizeSectionProductName));
				System.out.println("Product price match-> "
						+ String.valueOf(miniCartCustomizeProductPrice == customizeSectionProductPrice));

				objSA.assertTrue(miniCartCustomizeProductName.equalsIgnoreCase(customizeSectionProductName),
						"Irem Name-> 'Customize section'->" + customizeSectionProductName + " 'Mini cart'"
								+ miniCartCustomizeProductName + "Match.");
				objSA.assertTrue(miniCartCustomizeProductPrice == customizeSectionProductPrice,
						"Irem Price-> 'Customize section'->" + customizeSectionProductPrice + " 'Mini cart'"
								+ miniCartCustomizeProductPrice + "Match.");
				Thread.sleep(1000);
			}
		}

		objSA.assertAll();
	}

	public static void verifyGroupViewAllLinkFunctionality(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int tabelIndex = 1;
		int itemKeyColIndex = 1;
		String tabelGridXpath = "";
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		boolean isItemKeyPresent = false;
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

		boolean isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

				, 5);
		while (!isViewAllLinkPresent && loopCount <= 10) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
			isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

					, 5);
			loopCount++;
		}

		objSA.assertTrue(isViewAllLinkPresent, "PDP-> View all link present in given itemkey list");
		String strPdpItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
		String strPdpItemKeyTrim = CommonMethods.getStringTrimmingSpaces(strPdpItemKey);
		strPdpItemKeyTrim = strPdpItemKeyTrim.substring(strPdpItemKeyTrim.indexOf(":") + 1);
		System.out.println("Product key on PDP=> " + strPdpItemKey);
		Reporter.log("Product key on PDP=> " + strPdpItemKey);

		String strViewAllLinkText = ProductDetailsPage.get_GroupViewAllLink().getText();

		strViewAllLinkText = strViewAllLinkText.substring(strViewAllLinkText.indexOf("All") + 3).trim();

		ProductDetailsPage.get_GroupViewAllLink().click();

		String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isGridViewPresent)) {

			PLPProductListingPage.click_ListView();
		}
		Thread.sleep(3000);
		List<WebElement> groupTabelTitleList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList")));

		for (int i = 1; i <= groupTabelTitleList.size(); i++) {
			String strTabelTitle = PLPProductListingPage.get_ListViewTabelTitle(i).getText();
			System.out.println("strTabelTitle--> " + strTabelTitle);
			if (strTabelTitle.equalsIgnoreCase(strViewAllLinkText)) {
				tabelIndex = i;
				break;
			}
		}

		boolean isRelatedProductsSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.RelatedProductSection"), 1);
		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "[" + tabelIndex
				+ "]" + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView1");
		if (isRelatedProductsSectionPresent) {
			tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "["
					+ tabelIndex + "]" + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView2");
		}

		List<WebElement> groupTabelHeaderRowCellList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderRowCellList")));

		for (int i = 1; i <= groupTabelHeaderRowCellList.size(); i++) {
			String strTabelHeaderColNames = PLPProductListingPage.get_ListViewTabelHeaderCell(tabelGridXpath, i)
					.getText();
			System.out.println("strTabelHeaderColNames-->" + strTabelHeaderColNames);
			if (strTabelHeaderColNames.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderColText"))) {

				itemKeyColIndex = i;
				break;
			}
		}

		List<WebElement> groupTabelItemKeyColCellList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelCellList")
						+ "[" + itemKeyColIndex + "]"));

		for (int i = 0; i < groupTabelItemKeyColCellList.size(); i++) {

			System.out.println("strTabelItemKey-->" + groupTabelItemKeyColCellList.get(i).getText());
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					groupTabelItemKeyColCellList.get(i));
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					groupTabelItemKeyColCellList.get(i));
			String strTabelItemKey = groupTabelItemKeyColCellList.get(i).getText();
			if (strTabelItemKey.equalsIgnoreCase(strPdpItemKeyTrim)) {

				boolean isSelectedItemExpandedViewPresent = CommonMethods.waitTillElementIsVisible(
						getInstance().getDriver(),
						"xpath==" + tabelGridXpath
								+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.RowExpandedView"),
						1);

				objSA.assertTrue(isSelectedItemExpandedViewPresent, "Plp-> List view-> Selected item->"
						+ strPdpItemKeyTrim + " details displayed in expanded view");

				isItemKeyPresent = true;
				break;
			}
		}

		if (!isItemKeyPresent) {
			boolean isShowLessButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + tabelGridXpath
							+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.ShowLessButton"),
					1);
			objSA.assertTrue(isShowLessButtonPresent,
					"'PLP'-> Item present in current list and show less button present");

			boolean isShowAllButtonPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + tabelGridXpath
									+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.ShowallButton"),
							1);
			if (isShowAllButtonPresent) {
				PLPProductListingPage.click_ListViewTabelShowAll(tabelGridXpath);
				Thread.sleep(4000);
				groupTabelItemKeyColCellList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(tabelGridXpath
								+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelCellList") + "["
								+ itemKeyColIndex + "]"));

				for (int i = 0; i < groupTabelItemKeyColCellList.size(); i++) {

					System.out.println("strTabelItemKey-->" + groupTabelItemKeyColCellList.get(i).getText());
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							groupTabelItemKeyColCellList.get(i));
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							groupTabelItemKeyColCellList.get(i));
					String strTabelItemKey = groupTabelItemKeyColCellList.get(i).getText();
					if (strTabelItemKey.equalsIgnoreCase(strPdpItemKeyTrim)) {

						boolean isSelectedItemExpandedViewPresent = CommonMethods
								.waitTillElementIsVisible(
										getInstance().getDriver(), "xpath==" + tabelGridXpath + PropertyLoader
												.getInstance().getProperty("Plp.ListView.GroupTabel.RowExpandedView"),
										1);

						objSA.assertTrue(isSelectedItemExpandedViewPresent, "'PLP'-> List view->Item->"
								+ strPdpItemKeyTrim + " details displayed in expanded view");

						isItemKeyPresent = true;
						break;
					}

				}
			} else {
				objSA.assertTrue(!isShowAllButtonPresent,
						"'PLP'-> Item present in currrent list and show all button not present");
			}

		}
		objSA.assertAll();
	}

	public static void verifyGroupViewAllLinkFunctionality_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int tabelIndex = 1;
		int itemKeyColIndex = 1;
		String tabelGridXpath = "";
		boolean isItemKeyPresent = false;
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

		boolean isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

				, 5);
		while (!isViewAllLinkPresent && loopCount <= 10) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
			isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

					, 5);
			loopCount++;
		}

		objSA.assertTrue(isViewAllLinkPresent, "PDP-> View all link present in given itemkey list");
		String strPdpItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
		String strPdpItemKeyTrim = CommonMethods.getStringTrimmingSpaces(strPdpItemKey);
		strPdpItemKeyTrim = strPdpItemKeyTrim.substring(strPdpItemKeyTrim.indexOf(":") + 1);
		System.out.println("Product key on PDP=> " + strPdpItemKey);
		Reporter.log("Product key on PDP=> " + strPdpItemKey);

		String strViewAllLinkText = ProductDetailsPage.get_GroupViewAllLink().getText();

		strViewAllLinkText = strViewAllLinkText.substring(strViewAllLinkText.indexOf("All") + 3).trim();

		ProductDetailsPage.get_GroupViewAllLink().click();

		String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isGridViewPresent)) {

			PLPProductListingPage.click_ListView();
		}
		Thread.sleep(3000);
		List<WebElement> groupTabelTitleList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList")));

		for (int i = 1; i <= groupTabelTitleList.size(); i++) {
			String strTabelTitle = PLPProductListingPage.get_ListViewTabelTitle(i).getText();
			System.out.println("strTabelTitle--> " + strTabelTitle);
			if (strTabelTitle.equalsIgnoreCase(strViewAllLinkText)) {
				tabelIndex = i;
				break;
			}
		}

		boolean isRelatedProductsSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.RelatedProductSection"), 1);
		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "[" + tabelIndex
				+ "]" + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView1");
		if (isRelatedProductsSectionPresent) {
			tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "["
					+ tabelIndex + "]" + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView2");
		}

		List<WebElement> groupTabelHeaderRowCellList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderRowCellList")));

		for (int i = 1; i <= groupTabelHeaderRowCellList.size(); i++) {
			String strTabelHeaderColNames = PLPProductListingPage.get_ListViewTabelHeaderCell(tabelGridXpath, i)
					.getText();
			System.out.println("strTabelHeaderColNames-->" + strTabelHeaderColNames);
			if (strTabelHeaderColNames.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderColText"))) {

				itemKeyColIndex = i;
				break;
			}
		}

		List<WebElement> groupTabelItemKeyColCellList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelCellList")
						+ "[" + itemKeyColIndex + "]"));

		for (int i = 0; i < groupTabelItemKeyColCellList.size(); i++) {

			System.out.println("strTabelItemKey-->" + groupTabelItemKeyColCellList.get(i).getText());
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					groupTabelItemKeyColCellList.get(i));
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					groupTabelItemKeyColCellList.get(i));
			String strTabelItemKey = groupTabelItemKeyColCellList.get(i).getText();
			if (strTabelItemKey.equalsIgnoreCase(strPdpItemKeyTrim)) {

				// boolean isSelectedItemExpandedViewPresent =
				// CommonMethods.waitTillElementIsVisible(
				// getInstance().getDriver(),
				// "xpath==" + tabelGridXpath
				// +
				// PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.RowExpandedView"),
				// 1);
				//
				// objSA.assertTrue(isSelectedItemExpandedViewPresent, "Plp->
				// List view-> Selected item->"
				// + strPdpItemKeyTrim + " details displayed in expanded view");

				isItemKeyPresent = true;
				break;
			}
		}

		if (!isItemKeyPresent) {
			boolean isShowLessButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + tabelGridXpath
							+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.ShowLessButton"),
					1);
			objSA.assertTrue(isShowLessButtonPresent,
					"'PLP'-> Item present in current list and show less button present");

			boolean isShowAllButtonPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + tabelGridXpath
									+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.ShowallButton"),
							1);
			if (isShowAllButtonPresent) {
				PLPProductListingPage.click_ListViewTabelShowAll(tabelGridXpath);
				Thread.sleep(4000);
				groupTabelItemKeyColCellList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(tabelGridXpath
								+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelCellList") + "["
								+ itemKeyColIndex + "]"));

				for (int i = 0; i < groupTabelItemKeyColCellList.size(); i++) {

					System.out.println("strTabelItemKey-->" + groupTabelItemKeyColCellList.get(i).getText());
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							groupTabelItemKeyColCellList.get(i));
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							groupTabelItemKeyColCellList.get(i));
					String strTabelItemKey = groupTabelItemKeyColCellList.get(i).getText();
					if (strTabelItemKey.equalsIgnoreCase(strPdpItemKeyTrim)) {

						// boolean isSelectedItemExpandedViewPresent =
						// CommonMethods
						// .waitTillElementIsVisible(
						// getInstance().getDriver(), "xpath==" + tabelGridXpath
						// + PropertyLoader
						// .getInstance().getProperty("Plp.ListView.GroupTabel.RowExpandedView"),
						// 1);
						//
						// objSA.assertTrue(isSelectedItemExpandedViewPresent,
						// "'PLP'-> List view->Item->"
						// + strPdpItemKeyTrim + " details displayed in expanded
						// view");

						isItemKeyPresent = true;
						break;
					}

				}
			} else {
				objSA.assertTrue(!isShowAllButtonPresent,
						"'PLP'-> Item present in currrent list and show all button not present");
			}

		}
		objSA.assertAll();
	}

	public static void verifySeePriceInCartTextAtPDP(int iTestCaseRow) throws Throwable, ParseException {
		String SearchElement = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		SoftAssert objSA = new SoftAssert();

		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		if (!ConstantMain.Is_CA_Locale) {

			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		} else {

			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		// if (!ConstantMain.Is_CA_Locale) {
		// ItemKeyList =
		// PropertyLoader.getInstance().getProperty("SeePriceInCartItemList_USA");
		// } else {
		// ItemKeyList =
		// PropertyLoader.getInstance().getProperty("SeePriceInCartItemList_CA");
		// }

		if (!ItemKeyList.isEmpty())
			arraySearchElements = ItemKeyList.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.SeePriceInCartItem.ItemPrice"), 10);
			Reporter.log("Verify product price  'see price in cart' display on 'PDP'");
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("Products.ProducutDetailsPage.SeePriceInCartItem.ItemPrice")));

			String pdpItemPrice = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.SeePriceInCartItem.ItemPrice")),
					"PdpItemPrice").getText().toLowerCase();
			boolean isSeeCartForPricingTextPresent = pdpItemPrice.contains(PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.SeePriceInCartText").toLowerCase());

			if (!isSeeCartForPricingTextPresent) {
				objSA.assertTrue(isSeeCartForPricingTextPresent,
						"PDP-> see price i cart text present itemKey-> " + SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"SeePriceIncartTestCase" + SearchElement);
			}

			ProductDetailsPage.click_MenuBarShareTab();

			if (ConstantMain.Is_CA_Locale) {
				CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
			}
			ProductDetailsPage.click_EmailSpecifications();

			Reporter.log("Verify product price 'see price in cart' display on 'Email specification model'");
			String strEmailProductPrice = ProductDetailsPage.get_EmailProductPriceElement().getText().toLowerCase();

			isSeeCartForPricingTextPresent = strEmailProductPrice.contains(PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.SeePriceInCartText").toLowerCase());
			if (!isSeeCartForPricingTextPresent) {
				objSA.assertTrue(isSeeCartForPricingTextPresent,
						"PDP-> share -> Email specification model-> See price in cart text present itemKey-> "
								+ SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"SeePriceincartemailspecification" + SearchElement);
			}

			ProductDetailsPage.click_CrossIcon();

			ProductDetailsPage.click_ProductDetailsAddToCartButton();

			Reporter.log("Verify product price 'see price in cart' display or not  on 'mini cart'");
			String strminicartProductPrice = ProductDetailsPage.get_MiniCartProductPrice().getText();
			boolean isMiniCartProductPriceShowsSeePriceincart = strminicartProductPrice.equalsIgnoreCase(pdpItemPrice);
			if (isMiniCartProductPriceShowsSeePriceincart) {
				objSA.assertFalse(isMiniCartProductPriceShowsSeePriceincart,
						"Mini cart--> Item price 'see price in cart' displayed.");
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"Mini cartSeePriceincart" + "Mini cart Item price See price cart");
			}

			SearchResultPage.click_ViewCartCheckOutButton();

			Thread.sleep(2000);

			boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 5);
			boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			Reporter.log("Verify product price 'see price in cart' display or not  on 'shopping cart'");
			if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

				List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

				int intshoppingCartCount = tr_collection_ShoppingCart.size();

				Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART =>  " + intshoppingCartCount);
				System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " + intshoppingCartCount);
				Thread.sleep(4000);

				String itemKey_ShoppingCart = "";

				for (int i = intshoppingCartCount; i >= 1; i--) {

					String strShoppingCartGridXpath = PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]";

					boolean isShoopingCartItemExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath(strShoppingCartGridXpath));

					System.out.println("strShoppingCartGridXpath=> " + strShoppingCartGridXpath
							+ " \n isShoopingCartItemExist=> " + isShoopingCartItemExist);

					if (isShoopingCartItemExist) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strShoppingCartGridXpath));

						itemKey_ShoppingCart = ViewCartPage.get_ShoppingCartItemKey(strShoppingCartGridXpath).getText();

						System.out.println("Product  Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);

						if (itemKey_ShoppingCart.contains(SearchElement)) {

							String itemPrice_ShoppingCart = ViewCartPage
									.get_ShoppingCartItemPrice(strShoppingCartGridXpath).getText();

							boolean iscartProductPriceShowsSeePriceincart = itemPrice_ShoppingCart
									.equalsIgnoreCase(pdpItemPrice);
							if (iscartProductPriceShowsSeePriceincart) {
								objSA.assertFalse(iscartProductPriceShowsSeePriceincart,
										"View shopping cart --> Item price 'see price in cart' displayed.");
								CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
										"SeePriceincart" + "Shopping cart Item price See price cart");
							}

							break;

						}

					} else {
						System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
					}

				}

			} else {
				System.out.println(
						"Post validation==> Shopping Cart :- Cart is empty And The Item not  successfully added from PDP to cart");
				Reporter.log(
						"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from PDP to cart ");
				Assert.fail("Post validation==> Cart is empty And Items not added from PDP to cart");
			}

		}

		objSA.assertAll();
	}

	public static void verifySeePriceInCartTextAtPDP_N24(int iTestCaseRow) throws Throwable, ParseException {
		String SearchElement = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		SoftAssert objSA = new SoftAssert();

		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		if (!itemKeyList.isEmpty())
			arraySearchElements = itemKeyList.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.SeePriceInCartItem.ItemPrice"), 10);
			Reporter.log("Verify product price  'see price in cart' display on 'PDP'");
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("Products.ProducutDetailsPage.SeePriceInCartItem.ItemPrice")));

			String pdpItemPrice = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.SeePriceInCartItem.ItemPrice")),
					"PdpItemPrice").getText().toLowerCase();
			boolean isSeeCartForPricingTextPresent = pdpItemPrice.contains(PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.SeePriceInCartText").toLowerCase());

			if (!isSeeCartForPricingTextPresent) {
				objSA.assertTrue(isSeeCartForPricingTextPresent,
						"PDP-> see price i cart text present itemKey-> " + SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"SeePriceIncartTestCase" + SearchElement);
			}

			ProductDetailsPage.click_MenuBarShareTab();

			if (ConstantMain.Is_CA_Locale) {
				CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
			}
			ProductDetailsPage.click_EmailSpecifications();

			Reporter.log("Verify product price 'see price in cart' display on 'Email specification model'");
			String strEmailProductPrice = ProductDetailsPage.get_EmailProductPriceElement().getText().toLowerCase();

			isSeeCartForPricingTextPresent = strEmailProductPrice.contains(PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.SeePriceInCartText").toLowerCase());
			if (!isSeeCartForPricingTextPresent) {
				objSA.assertTrue(isSeeCartForPricingTextPresent,
						"PDP-> share -> Email specification model-> See price in cart text present itemKey-> "
								+ SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"SeePriceincartemailspecification" + SearchElement);
			}

			ProductDetailsPage.click_CrossIcon();

			ProductDetailsPage.click_ProductDetailsAddToCartButton();

			Reporter.log("Verify product price 'see price in cart' display or not  on 'mini cart'");
			String strminicartProductPrice = ProductDetailsPage.get_MiniCartProductPrice().getText();
			boolean isMiniCartProductPriceShowsSeePriceincart = strminicartProductPrice.equalsIgnoreCase(pdpItemPrice);
			if (isMiniCartProductPriceShowsSeePriceincart) {
				objSA.assertFalse(isMiniCartProductPriceShowsSeePriceincart,
						"Mini cart--> Item price 'see price in cart' displayed.");
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"Mini cartSeePriceincart" + "Mini cart Item price See price cart");
			}

			SearchResultPage.click_ViewCartCheckOutButton();

			Thread.sleep(2000);

			boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 5);
			boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			Reporter.log("Verify product price 'see price in cart' display or not  on 'shopping cart'");
			if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

				List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

				int intshoppingCartCount = tr_collection_ShoppingCart.size();

				Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART =>  " + intshoppingCartCount);
				System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " + intshoppingCartCount);
				Thread.sleep(4000);

				String itemKey_ShoppingCart = "";

				for (int i = intshoppingCartCount; i >= 1; i--) {

					String strShoppingCartGridXpath = PropertyLoader.getInstance()
							.getProperty("ViewCartPage.ShoppingCartGridArray") + "[" + i + "]";

					boolean isShoopingCartItemExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
							By.xpath(strShoppingCartGridXpath));

					System.out.println("strShoppingCartGridXpath=> " + strShoppingCartGridXpath
							+ " \n isShoopingCartItemExist=> " + isShoopingCartItemExist);

					if (isShoopingCartItemExist) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strShoppingCartGridXpath));

						itemKey_ShoppingCart = ViewCartPage.get_ShoppingCartItemKey(strShoppingCartGridXpath).getText();

						System.out.println("Product  Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);

						if (itemKey_ShoppingCart.contains(SearchElement)) {

							String itemPrice_ShoppingCart = ViewCartPage
									.get_ShoppingCartItemPrice(strShoppingCartGridXpath).getText();

							boolean iscartProductPriceShowsSeePriceincart = itemPrice_ShoppingCart
									.equalsIgnoreCase(pdpItemPrice);
							if (iscartProductPriceShowsSeePriceincart) {
								objSA.assertFalse(iscartProductPriceShowsSeePriceincart,
										"View shopping cart --> Item price 'see price in cart' displayed.");
								CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
										"SeePriceincart" + "Shopping cart Item price See price cart");
							}

							break;

						}

					} else {
						System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
					}

				}

			} else {
				System.out.println(
						"Post validation==> Shopping Cart :- Cart is empty And The Item not  successfully added from PDP to cart");
				Reporter.log(
						"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from PDP to cart ");
				Assert.fail("Post validation==> Cart is empty And Items not added from PDP to cart");
			}

		}

		objSA.assertAll();
	}

	public static void verify1ClickreorderAtPDP(int iTestCaseRow) throws Throwable, ParseException {
		String SearchElement = null;

		String[] arraySearchElements = {};
		int intListLength = 0;
		ArrayList<String> oneclickreorderSectionNotFoundItemkeyList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password);

		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		if (!ItemKeyList.isEmpty())
			arraySearchElements = ItemKeyList.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);
			Thread.sleep(1000);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
					.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.1clickreorderlink")));
			boolean is1clickreordersectionpresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.1clickreorderlink"),
					15);
			if (is1clickreordersectionpresent) {
				ProductDetailsPage.click_1ClickReorderLink();

				Reporter.log("PDP-> Click on '1ClickReorder'Link verify user redirect to 'order details page or not");

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath"),
						30);
				boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

				objSA.assertTrue(isPlaceOrderButtonExist, "PDP-> itemKey--> " + SearchElement
						+ " Click '1-clickreorder' link 'order details page displayed");
			} else {
				oneclickreorderSectionNotFoundItemkeyList.add(SearchElement);
			}

			getInstance().getDriver().navigate().back();

		}

		Reporter.log("One click reorder Section Not Found ItemkeyList--> " + oneclickreorderSectionNotFoundItemkeyList);

		objSA.assertAll();

	}

	public static void verify1ClickreorderAtPDP_N24(int iTestCaseRow) throws Throwable, ParseException {
		String SearchElement = null;

		String[] arraySearchElements = {};
		int intListLength = 0;
		ArrayList<String> oneclickreorderSectionNotFoundItemkeyList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		if (!itemKeyList.isEmpty())
			arraySearchElements = itemKeyList.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);
			Thread.sleep(1000);
			boolean isOutOfStockSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection"), 5);
			if (!isOutOfStockSectionPresent) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.1clickreorderlink")));
				boolean is1clickreordersectionpresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.1clickreorderlink"), 15);
				if (is1clickreordersectionpresent) {
					ProductDetailsPage.click_1ClickReorderLink();

					Reporter.log(
							"PDP-> Click on '1ClickReorder'Link verify user redirect to 'order details page or not");

					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
							+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath"),
							30);
					boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

					objSA.assertTrue(isPlaceOrderButtonExist, "PDP-> itemKey--> " + SearchElement
							+ " Click '1-clickreorder' link 'order details page displayed");
				} else {
					oneclickreorderSectionNotFoundItemkeyList.add(SearchElement);
				}

				getInstance().getDriver().navigate().back();
			}
		}

		Reporter.log("One click reorder Section Not Found ItemkeyList--> " + oneclickreorderSectionNotFoundItemkeyList);

		objSA.assertAll();

	}

	public static void verifyStickyHeaderAtPDP(int iTestCaseRow) throws Throwable, ParseException {
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		int loopCount = 1;
		String strSelectedRandomQty = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		boolean isTestCaseContainLogin = strTestCase.toLowerCase().contains("Login".toLowerCase());

		if (isTestCaseContainLogin) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(ItemKeyList, 1, 1);

		boolean isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader"), 10);

		while (!isStickyHeaderPresent && loopCount < 15) {
			JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
			js.executeScript("window.scrollBy(0,150)", "");

			isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader"),
					1);

			loopCount++;
		}
		Thread.sleep(1000);
		Assert.assertTrue(isStickyHeaderPresent, "PDP--> Stricky header present");

		String strStickyHeaderProductName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_StickyHeaderProductName().getText());

		String strStickyHeaderProductPrice = String.valueOf(
				CommonMethods.getNumericDollerAmount(ProductDetailsPage.get_StickyHeaderProductPrice().getText()));

		String strDefaultProductQty = ProductDetailsPage.get_StickyHeaderQtyField().getText();

		Thread.sleep(1000);
		ProductDetailsPage.get_StickyHeaderQtyField().click();
		Thread.sleep(2000);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.QtyField.QtyList"), 10);
		List<WebElement> qtyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.QtyField.QtyList")));

		int randomQtyIndex = CommonMethods.getRandomInt(Integer.parseInt(strDefaultProductQty), (qtyList.size() - 1));

		strSelectedRandomQty = qtyList.get(randomQtyIndex).getText();
		System.out.println("strSelectedRandomQty--> " + strSelectedRandomQty);

		qtyList.get(randomQtyIndex).click();

		if (strSelectedRandomQty.contains("+")) {

			int enteredRandomQty = CommonMethods.getRandomInt(12, 100);
			ProductDetailsPage.get_StickyHeaderQtyField().click();
			ProductDetailsPage.get_StickyHeaderQtyField().sendKeys(Keys.BACK_SPACE);
			ProductDetailsPage.get_StickyHeaderQtyField().sendKeys(Keys.BACK_SPACE);
			ProductDetailsPage.get_StickyHeaderQtyField().sendKeys(String.valueOf(enteredRandomQty));
			strSelectedRandomQty = ProductDetailsPage.get_StickyHeaderQtyField().getAttribute("value");

		}

		Reporter.log(
				"Sticky header product qty->Default -> " + strDefaultProductQty + "-> New-> " + strSelectedRandomQty);

		ProductDetailsPage.click_StickyHeaderAddToCart();

		String strMiniCartProductName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductName().getText());

		String strMiniCartProductPrice = String
				.valueOf(CommonMethods.getNumericDollerAmount(ProductDetailsPage.get_MiniCartProductPrice().getText()));

		objSA.assertTrue(strStickyHeaderProductName.equalsIgnoreCase(strMiniCartProductName),
				"Product name--> Sticky header--> " + strStickyHeaderProductName + " Minicart--> "
						+ strMiniCartProductName + " matches");

		double calProductPrice = CommonMethods.getRoundOffNumberWithPrecision(
				Double.parseDouble(strStickyHeaderProductPrice) * Double.parseDouble(strSelectedRandomQty));

		objSA.assertTrue(String.valueOf(calProductPrice).equalsIgnoreCase(strMiniCartProductPrice),
				"Product price--> Calculated--> " + calProductPrice + " Minicart--> " + strMiniCartProductPrice
						+ " matches");
		// double minicartSubtotal =
		// CommonMethods.getRoundOffNumberWithPrecision(
		// CommonMethods.getNumericDollerAmount(SearchResultPage.get_MiniCartSubTotalElement().getText()));

		// objSA.assertTrue(strStickyHeaderProductPrice.equalsIgnoreCase(strMiniCartProductPrice),
		// "Subtotal--> Calculated--> " + calSubtotal + " Minicart--> " +
		// minicartSubtotal + " matches");
		objSA.assertAll();
	}

	public static void verifyStickyHeaderAtPDP_N24(int iTestCaseRow) throws Throwable, ParseException {
		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		String strSelectedRandomQty = "";

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		boolean isTestCaseContainLogin = strTestCase.toLowerCase().contains("Login".toLowerCase());

		if (isTestCaseContainLogin) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

		boolean isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader"), 10);

		while (!isStickyHeaderPresent && loopCount < 15) {
			JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
			js.executeScript("window.scrollBy(0,150)", "");

			isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader"),
					1);

			loopCount++;
		}
		Thread.sleep(1000);
		Assert.assertTrue(isStickyHeaderPresent, "PDP--> Stricky header present");

		String strStickyHeaderProductName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_StickyHeaderProductName().getText());
		Reporter.log("Sticky header --> Product name ---> " + strStickyHeaderProductName);
		String strStickyHeaderProductPrice = String.valueOf(
				CommonMethods.getNumericDollerAmount(ProductDetailsPage.get_StickyHeaderProductPrice().getText()));
		Reporter.log("Sticky header --> Product price ---> " + strStickyHeaderProductPrice);
		String strDefaultProductQty = ProductDetailsPage.get_StickyHeaderQtyField().getText();
		Reporter.log("Sticky header --> Product qty ---> " + strDefaultProductQty);
		Thread.sleep(1000);
		ProductDetailsPage.get_StickyHeaderQtyField().click();
		Thread.sleep(2000);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.QtyField.QtyList"), 10);
		List<WebElement> qtyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.QtyField.QtyList")));

		int randomQtyIndex = CommonMethods.getRandomInt(Integer.parseInt(strDefaultProductQty), (qtyList.size() - 1));

		strSelectedRandomQty = qtyList.get(randomQtyIndex).getText();
		System.out.println("strSelectedRandomQty--> " + strSelectedRandomQty);

		qtyList.get(randomQtyIndex).click();

		if (strSelectedRandomQty.contains("+")) {

			int enteredRandomQty = CommonMethods.getRandomInt(12, 100);
			ProductDetailsPage.get_StickyHeaderQtyField().click();
			ProductDetailsPage.get_StickyHeaderQtyField().sendKeys(Keys.BACK_SPACE);
			ProductDetailsPage.get_StickyHeaderQtyField().sendKeys(Keys.BACK_SPACE);
			ProductDetailsPage.get_StickyHeaderQtyField().sendKeys(String.valueOf(enteredRandomQty));
			strSelectedRandomQty = ProductDetailsPage.get_StickyHeaderQtyField().getAttribute("value");

		}

		Reporter.log(
				"Sticky header product qty->Default -> " + strDefaultProductQty + "-> New-> " + strSelectedRandomQty);

		ProductDetailsPage.click_StickyHeaderAddToCart();

		String strMiniCartProductName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductName().getText());

		String strMiniCartProductPrice = String
				.valueOf(CommonMethods.getNumericDollerAmount(ProductDetailsPage.get_MiniCartProductPrice().getText()));

		objSA.assertTrue(strStickyHeaderProductName.equalsIgnoreCase(strMiniCartProductName),
				"Product name--> Sticky header--> " + strStickyHeaderProductName + " Minicart--> "
						+ strMiniCartProductName + " matches");

		double calProductPrice = CommonMethods.getRoundOffNumberWithPrecision(
				Double.parseDouble(strStickyHeaderProductPrice) * Double.parseDouble(strSelectedRandomQty));

		objSA.assertTrue(String.valueOf(calProductPrice).equalsIgnoreCase(strMiniCartProductPrice),
				"Product price--> Calculated--> " + calProductPrice + " Minicart--> " + strMiniCartProductPrice
						+ " matches");
		// double minicartSubtotal =
		// CommonMethods.getRoundOffNumberWithPrecision(
		// CommonMethods.getNumericDollerAmount(SearchResultPage.get_MiniCartSubTotalElement().getText()));

		// objSA.assertTrue(strStickyHeaderProductPrice.equalsIgnoreCase(strMiniCartProductPrice),
		// "Subtotal--> Calculated--> " + calSubtotal + " Minicart--> " +
		// minicartSubtotal + " matches");
		objSA.assertAll();
	}

	public static void verifyMasterLockLockerLockFunctionality(int iTestCaseRow) throws Throwable, ParseException {
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_TestCaseName);
		int loopCount = 1;
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		boolean isTestCaseContainLogin = strTestCase.toLowerCase().contains("Login".toLowerCase());

		if (isTestCaseContainLogin) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(ItemKeyList, 1, 1);

		boolean isLockerLockGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLockGrid"),
				10);

		while (!isLockerLockGridPresent && loopCount < 6) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(ItemKeyList, 1, 1);

			isLockerLockGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLockGrid"),
					10);

			loopCount++;
		}

		Assert.assertTrue(isLockerLockGridPresent, "PDP--> Locker lock grid present");

		ProductDetailsPage.click_LockerLockListBox();
		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.LockerLocktypeList"),
						10);
		List<WebElement> LockerLockTypeList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.LockerLocktypeList")));
		String strSelectedLockerLockOption = LockerLockTypeList.get(1).getText();
		System.out.println("strSelectedLockerLockOption--> " + strSelectedLockerLockOption);
		LockerLockTypeList.get(1).click();
		int strRandomKeyNumber = Integer.parseInt(CommonMethods.getPlaneRandomNumber(6));
		ProductDetailsPage.enter_MasterLockKeyNumber(String.valueOf(strRandomKeyNumber));
		ProductDetailsPage.click_LockerLockUpdateSelection();
		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		SearchResultPage.click_ViewCartCheckOutButton();

		boolean isLockerLockGridPresentAtViewCart = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.LockerLockGrid"), 20);

		objSA.assertTrue(isLockerLockGridPresentAtViewCart, "View cart page--> Locker lock grid present");

		String strViewCartLockerLockoption = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("ViewCartPage.LockerLockGrid.SelectedLockerLockText")),
				"value");

		objSA.assertTrue(strSelectedLockerLockOption.equalsIgnoreCase(strViewCartLockerLockoption),
				"'Locker Lock option'--> PDP-->" + strSelectedLockerLockOption + " View cart page--> "
						+ strViewCartLockerLockoption + " matches");

		String strViewCartLockerLockKeyNumber = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.LockerLockGrid.KeyNumber")), "value");

		objSA.assertTrue(strRandomKeyNumber == Integer.parseInt(strViewCartLockerLockKeyNumber),
				"'Locker Lock key number'--> PDP-->" + strRandomKeyNumber + " View cart page--> "
						+ Integer.parseInt(strViewCartLockerLockKeyNumber) + " matches");
		objSA.assertAll();
	}

	public static void verifyMasterLockLockerLockFunctionality_N24(int iTestCaseRow) throws Throwable, ParseException {
		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}
		boolean isTestCaseContainLogin = strTestCase.toLowerCase().contains("Login".toLowerCase());

		if (isTestCaseContainLogin) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

		boolean isLockerLockGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLockGrid"),
				10);

		while (!isLockerLockGridPresent && loopCount < 6) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

			isLockerLockGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLockGrid"),
					10);

			loopCount++;
		}

		Assert.assertTrue(isLockerLockGridPresent, "PDP--> Locker lock grid present");

		ProductDetailsPage.click_LockerLockListBox();
		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.LockerLocktypeList"),
						10);
		List<WebElement> LockerLockTypeList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.LockerLocktypeList")));
		String strSelectedLockerLockOption = LockerLockTypeList.get(1).getText();
		System.out.println("strSelectedLockerLockOption--> " + strSelectedLockerLockOption);
		LockerLockTypeList.get(1).click();
		int strRandomKeyNumber = Integer.parseInt(CommonMethods.getPlaneRandomNumber(6));
		ProductDetailsPage.enter_MasterLockKeyNumber(String.valueOf(strRandomKeyNumber));
		ProductDetailsPage.click_LockerLockUpdateSelection();
		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		SearchResultPage.click_ViewCartCheckOutButton();

		boolean isLockerLockGridPresentAtViewCart = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.LockerLockGrid"), 20);

		objSA.assertTrue(isLockerLockGridPresentAtViewCart, "View cart page--> Locker lock grid present");

		String strViewCartLockerLockoption = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("ViewCartPage.LockerLockGrid.SelectedLockerLockText")),
				"value");

		objSA.assertTrue(strSelectedLockerLockOption.equalsIgnoreCase(strViewCartLockerLockoption),
				"'Locker Lock option'--> PDP-->" + strSelectedLockerLockOption + " View cart page--> "
						+ strViewCartLockerLockoption + " matches");

		String strViewCartLockerLockKeyNumber = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.LockerLockGrid.KeyNumber")), "value");

		objSA.assertTrue(strRandomKeyNumber == Integer.parseInt(strViewCartLockerLockKeyNumber),
				"'Locker Lock key number'--> PDP-->" + strRandomKeyNumber + " View cart page--> "
						+ Integer.parseInt(strViewCartLockerLockKeyNumber) + " matches");
		objSA.assertAll();
	}

	public static void verifyRecommendedWidgetsAtPDP(int iTestCaseRow) throws Throwable, ParseException {

		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantProductDetailsPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		String strRecommendedWidgetXpath = "";
		String strRecommendedWidgetsXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidgetList");

		String strRecommendedWidgetProductTileXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidget.ProductTile");

		String strRightArrowXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidget.RightArrowXpath");
		String strLeftArrowXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidget.LeftArrowXpath");
		boolean isRecommWidgetRightArrowPresent = false;
		int loopCount = 1;
		int recommendedWidgetCount = 0;
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}
		// ItemKeyList = CommonMethods.getInputDataString();
		// boolean isTestCaseContainLogin =
		// strTestCase.toLowerCase().contains("Login".toLowerCase());

		// if (isTestCaseContainLogin) {
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();

		// }

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(ItemKeyList, 1, 1);
		Thread.sleep(5000);
		List<WebElement> recommendedWidgetsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strRecommendedWidgetsXpath));
		recommendedWidgetCount = recommendedWidgetsList.size();

		while (loopCount < 10 && !isRecommWidgetRightArrowPresent) {

			if (recommendedWidgetCount == 0) {
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(ItemKeyList, 1, 1);
			}
			recommendedWidgetsList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.RecommendedWidgetList")));
			recommendedWidgetCount = recommendedWidgetsList.size();

			if (recommendedWidgetCount > 0) {

				for (int i = 1; i <= recommendedWidgetCount; i++) {
					strRecommendedWidgetXpath = strRecommendedWidgetsXpath + "[" + i + "]";
					CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strRecommendedWidgetXpath));
					isRecommWidgetRightArrowPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strRecommendedWidgetXpath + strRightArrowXpath, 10);
					if (isRecommWidgetRightArrowPresent) {
						break;
					}
				}
				if (!isRecommWidgetRightArrowPresent) {
					recommendedWidgetCount = 0;
				}

			}
			loopCount++;

		}
		Assert.assertTrue(isRecommWidgetRightArrowPresent,
				"PDP --> Recommended widget with left right navigation arrow present.");

		System.out.println("strRecommendedWidgetXpath--> " + strRecommendedWidgetXpath);

		checkLeftRightNavigation(strRecommendedWidgetXpath, strRecommendedWidgetProductTileXpath, strRightArrowXpath,
				strLeftArrowXpath);

	}

	public static void verifyRecommendedWidgetsAtPDP_N24(int iTestCaseRow) throws Throwable, ParseException {

		String strRecommendedWidgetXpath = "";
		String strRecommendedWidgetsXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidgetList");

		String strRecommendedWidgetProductTileXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidget.ProductTile");

		String strRightArrowXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidget.RightArrowXpath");
		String strLeftArrowXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidget.LeftArrowXpath");
		boolean isRecommWidgetRightArrowPresent = false;
		int loopCount = 1;
		int recommendedWidgetCount = 0;
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		// boolean isTestCaseContainLogin =
		// strTestCase.toLowerCase().contains("Login".toLowerCase());

		// if (isTestCaseContainLogin) {
		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		ViewCartAction.deleteAllItemsInShoppingCart();

		// }

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
		Thread.sleep(5000);
		List<WebElement> recommendedWidgetsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strRecommendedWidgetsXpath));
		recommendedWidgetCount = recommendedWidgetsList.size();

		while (loopCount < 10 && !isRecommWidgetRightArrowPresent) {

			if (recommendedWidgetCount == 0) {
				SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);
			}
			recommendedWidgetsList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.RecommendedWidgetList")));
			recommendedWidgetCount = recommendedWidgetsList.size();

			if (recommendedWidgetCount > 0) {

				for (int i = 1; i <= recommendedWidgetCount; i++) {
					strRecommendedWidgetXpath = strRecommendedWidgetsXpath + "[" + i + "]";
					CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strRecommendedWidgetXpath));
					isRecommWidgetRightArrowPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strRecommendedWidgetXpath + strRightArrowXpath, 10);
					if (isRecommWidgetRightArrowPresent) {
						break;
					}
				}
				if (!isRecommWidgetRightArrowPresent) {
					recommendedWidgetCount = 0;
				}

			}
			loopCount++;

		}
		Assert.assertTrue(isRecommWidgetRightArrowPresent,
				"PDP --> Recommended widget with left right navigation arrow present.");

		System.out.println("strRecommendedWidgetXpath--> " + strRecommendedWidgetXpath);

		checkLeftRightNavigation(strRecommendedWidgetXpath, strRecommendedWidgetProductTileXpath, strRightArrowXpath,
				strLeftArrowXpath);

	}

	public static void checkLeftRightNavigation(String strLeftRightNavigationGridXpath,
			String strRecommendedWidgetProductTileXpath, String strRightArrowXpath, String strLeftArrowXpath)
			throws Throwable {

		SoftAssert objSA = new SoftAssert();

		String strRecommendedWidgetProductNameXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidget.ProductName");
		String strRecommendedWidgetProductKeyXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidget.ProductKey");

		String strRecommendedWidgetProductAddButtonXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.RecommendedWidget.ProductAddButton");

		int navigationGridItemCount = 0;
		boolean isLeftArrowVisible = false;
		boolean isRightArrowVisible = false;
		Thread.sleep(3000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + strLeftRightNavigationGridXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strLeftRightNavigationGridXpath));
		Thread.sleep(2000);
		List<WebElement> navigationGridItemList = getInstance().getDriver()
				.findElements(By.xpath(strLeftRightNavigationGridXpath + strRecommendedWidgetProductTileXpath));
		navigationGridItemCount = navigationGridItemList.size();

		System.out.print("NavigationGrid Item Count => " + navigationGridItemCount);
		Reporter.log(" NavigationGrid Item Count=> " + navigationGridItemCount);

		if (navigationGridItemCount >= 3) {
			isRightArrowVisible = true;

			while (isRightArrowVisible) {
				Reporter.log("While Forward arrow navigation Right arrow available for click");
				Thread.sleep(500);
				CommonMethods.rightArrow(strLeftRightNavigationGridXpath, strRightArrowXpath).click();
				boolean isRightArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath(strLeftRightNavigationGridXpath + strRightArrowXpath));

				if (isRightArrowExist == false) {
					isRightArrowVisible = false;
					isLeftArrowVisible = true;
				}
			}
		}
		while (isLeftArrowVisible) {
			Reporter.log("While Reverse arrow navigation Left arrow available for click");
			Thread.sleep(500);
			CommonMethods.leftArrow(strLeftRightNavigationGridXpath, strLeftArrowXpath).click();
			boolean isLeftArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath(strLeftRightNavigationGridXpath + strLeftArrowXpath));

			if (isLeftArrowExist == false) {
				isLeftArrowVisible = false;
			}

		}

		// *** find product name add to cart on mini cart compare

		Reporter.log("Select one item from widget and add to cart");
		Thread.sleep(1000);
		String strSelectedItemNameAtWidget = CommonMethods.getStringTrimmingSpaces(
				navigationGridItemList.get(2).findElement(By.xpath(strRecommendedWidgetProductNameXpath)).getText());
		Reporter.log("Item name --> " + strSelectedItemNameAtWidget);
		String strSelectedItemKeyAtWidget = CommonMethods.getStringTrimmingSpaces(
				navigationGridItemList.get(2).findElement(By.xpath(strRecommendedWidgetProductKeyXpath)).getText());
		strSelectedItemKeyAtWidget = strSelectedItemKeyAtWidget.substring(strSelectedItemKeyAtWidget.indexOf(':') + 1)
				.trim();

		Reporter.log("Item key --> " + strSelectedItemKeyAtWidget);
		navigationGridItemList.get(2).findElement(By.xpath(strRecommendedWidgetProductAddButtonXpath)).click();

		Thread.sleep(1000);
		Reporter.log("<--- Veirfy details on mini cart --->");
		String strMiniCartItemName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductName().getText());
		Reporter.log("Mini cart Item name --> " + strMiniCartItemName);
		String strMiniCartItemKey = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductKey().getText());
		strMiniCartItemKey = strMiniCartItemKey.substring(strMiniCartItemKey.indexOf('#') + 1);

		Reporter.log("Mini cart Item key --> " + strMiniCartItemKey);
		objSA.assertTrue(strSelectedItemNameAtWidget.equalsIgnoreCase(strMiniCartItemName), "Product name--> "
				+ "Widget--> " + strSelectedItemNameAtWidget + " mini cart--> " + strMiniCartItemName + "matches.");

		objSA.assertTrue(strSelectedItemKeyAtWidget.equalsIgnoreCase(strMiniCartItemKey), "Product name--> "
				+ "Widget--> " + strSelectedItemKeyAtWidget + " mini cart--> " + strMiniCartItemKey + "matches.");

		objSA.assertAll();

	}

	public static void verifyCustomCutItemFunctionality(int iTestCaseRow) throws Throwable, ParseException {
		SoftAssert objSA = new SoftAssert();
		String strMaxLength = "";
		String strMinLength = "1";
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		int loopCount = 0;
		boolean isItemDetailsLengthMatch = false;
		String strLengthAtOrderDetails = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		boolean isTestCaseContainCheckout = strTestCase.toLowerCase().contains("Checkout".toLowerCase());

		if (!isTestCaseContainCheckout) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);

		boolean isCustomCutSelectLengthGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SelectLengthGrid"),
				10);

		while (!isCustomCutSelectLengthGridPresent && loopCount < 6) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);

			isCustomCutSelectLengthGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SelectLengthGrid"),
					10);

			loopCount++;
		}

		Assert.assertTrue(isCustomCutSelectLengthGridPresent, "PDP-->Customcut item -> Select length grid present");

		for (int i = 1; i <= 2; i++) {

			double itemPreviousPrice = CommonMethods
					.getNumericDollerAmount(ProductDetailsPage.get_ItemPrice().getText());
			int randomNumber = (i + CommonMethods.getRandomInt(1, 4));
			if (i % 2 == 0) {
				while (loopCount != randomNumber) {
					ProductDetailsPage.click_SelectLengthDownarrow();
					loopCount++;
				}
			} else {
				while (loopCount != randomNumber) {
					ProductDetailsPage.click_SelectLengthUparrow();
					loopCount++;
				}
			}

			double itemCurrentPrice = CommonMethods
					.getNumericDollerAmount(ProductDetailsPage.get_ItemPrice().getText());

			String strSelectedLength = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.SelectLength.LengthtextBox")),
					"value");

			objSA.assertFalse(itemPreviousPrice == itemCurrentPrice,
					"PDP--> for Length--> " + strSelectedLength + " custom cut item price--> Previous-> "
							+ itemPreviousPrice + " Current-> " + itemCurrentPrice + " match");

			loopCount = 0;
		}
		try {
			strMinLength = String
					.valueOf(
							CommonMethods.getNumericValue(CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance().getProperty(
													"Products.ProducutDetailsPage.SelectLength.MinLengthText")),
											"")
									.getText()));

			System.out.println("strMinLength--> " + strMinLength);

		} catch (Throwable e) {

		}

		try {
			strMaxLength = String
					.valueOf(
							CommonMethods.getNumericValue(CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance().getProperty(
													"Products.ProducutDetailsPage.SelectLength.MaxLengthText")),
											"")
									.getText()));
			System.out.println("strMaxLength--> " + strMaxLength);
		} catch (Exception e) {
			System.out.println("Maximum length not present");
		}

		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		SearchResultPage.click_ViewCartCheckOutButton();

		isCustomCutSelectLengthGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLengthGrid"), 30);
		Assert.assertTrue(isCustomCutSelectLengthGridPresent, "View cart--> Customcut item Select length grid present");

		for (int i = 1; i <= 2; i++) {

			double itemPreviousPrice = CommonMethods
					.getNumericDollerAmount(ViewCartPage.get_ShoppingCartItemPrice().getText());
			int randomNumber = (i + CommonMethods.getRandomInt(1, 4));
			if (i % 2 == 0) {
				while (loopCount != randomNumber) {
					ViewCartPage.click_SelectLengthDownarrow();
					loopCount++;
				}
			} else {
				while (loopCount != randomNumber) {
					ViewCartPage.click_SelectLengthUparrow();
					loopCount++;
				}
			}

			double itemCurrentPrice = CommonMethods
					.getNumericDollerAmount(ViewCartPage.get_ShoppingCartItemPrice().getText());

			String strSelectedLength = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox")),
					"value");

			objSA.assertFalse(itemPreviousPrice == itemCurrentPrice,
					"for Length--> " + strSelectedLength + " ViewCart --> custom cut item price--> Previous-> "
							+ itemPreviousPrice + " Current-> " + itemCurrentPrice + " match");

			loopCount = 0;
		}

		int randomLength = CommonMethods.getRandomInt(Integer.parseInt(strMinLength), Integer.parseInt(strMaxLength));

		ViewCartPage.get_CustomcutItemLengthTextbox().click();

		CommonMethods.ForciblyEnterValueIntoTextBox(getInstance().getDriver(),
				ViewCartPage.get_CustomcutItemLengthTextbox(), String.valueOf(randomLength));

		Thread.sleep(1000);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.CheckOut.Button.Xpath")), Keys.TAB, "");
		ViewCartPage.click_ViewShoppingCartCheckOutButton();

		if (isTestCaseContainCheckout) {

			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		}

		Thread.sleep(3000);

		boolean isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 10);

		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {
			CompleteOrderPage.click_AddCreditCardCloseButton();
		}
		String strreviewOrderItemDetailsXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

		String strreviewOrderItemDetailsLengthTextXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.Customcutitemselectedlengthtext");
		List<WebElement> reviewOrderItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strreviewOrderItemDetailsXpath));

		for (int i = 1; i <= reviewOrderItemDetailsList.size(); i++) {
			String strItemGridXpath = strreviewOrderItemDetailsXpath + "[" + i + "]"
					+ strreviewOrderItemDetailsLengthTextXpath;
			boolean isLengthTextPresentAtItemDetails = CommonMethods
					.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strItemGridXpath, 1);

			if (isLengthTextPresentAtItemDetails) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strItemGridXpath));
				strLengthAtOrderDetails = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(strItemGridXpath), "value");
				isItemDetailsLengthMatch = randomLength == Integer.parseInt(strLengthAtOrderDetails);
				if (isItemDetailsLengthMatch) {
					break;
				}
			}
		}

		objSA.assertTrue(isItemDetailsLengthMatch, "Length--> 'View cart page'--> " + String.valueOf(randomLength)
				+ "'Complete order page'--> " + strLengthAtOrderDetails + " match");

		objSA.assertAll();
	}

	public static void verifyCustomCutItemFunctionality_N24(int iTestCaseRow) throws Throwable, ParseException {
		SoftAssert objSA = new SoftAssert();
		String strMaxLength = "";
		String strMinLength = "1";
		int loopCount = 0;
		boolean isItemDetailsLengthMatch = false;
		boolean isItemDetailsPriceMatch = false;
		String strLengthAtOrderDetails = "";
		double itemCurrentPrice = 0.0;
		String strSelectedLength = "";
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		boolean isTestCaseContainCheckout = strTestCase.toLowerCase().contains("Checkout".toLowerCase());

		if (!isTestCaseContainCheckout) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);

		boolean isCustomCutSelectLengthGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SelectLengthGrid"),
				10);

		while (!isCustomCutSelectLengthGridPresent && loopCount < 6) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);

			isCustomCutSelectLengthGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SelectLengthGrid"),
					10);

			loopCount++;
		}

		Assert.assertTrue(isCustomCutSelectLengthGridPresent, "PDP-->Customcut item -> Select length grid present");
		Reporter.log(" ");

		Reporter.log("<---- 'PDP' verify product price change according to change in length or not --->");
		for (int i = 1; i <= 2; i++) {

			double itemPreviousPrice = CommonMethods
					.getNumericDollerAmount(ProductDetailsPage.get_ItemPrice().getText());
			int randomNumber = (i + CommonMethods.getRandomInt(1, 4));
			if (i % 2 == 0) {
				while (loopCount != randomNumber) {
					ProductDetailsPage.click_SelectLengthDownarrow();
					itemCurrentPrice = CommonMethods
							.getNumericDollerAmount(ProductDetailsPage.get_ItemPrice().getText());
					strSelectedLength = CommonMethods
							.getAttributeValue(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("Products.ProducutDetailsPage.SelectLength.LengthtextBox")),
									"value");
					Reporter.log("For Length'" + strSelectedLength + "' product price --> " + itemCurrentPrice);
					loopCount++;
				}
			} else {
				while (loopCount != randomNumber) {
					ProductDetailsPage.click_SelectLengthUparrow();
					itemCurrentPrice = CommonMethods
							.getNumericDollerAmount(ProductDetailsPage.get_ItemPrice().getText());
					strSelectedLength = CommonMethods
							.getAttributeValue(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("Products.ProducutDetailsPage.SelectLength.LengthtextBox")),
									"value");
					Reporter.log("For Length'" + strSelectedLength + "' product price --> " + itemCurrentPrice);
					loopCount++;
				}
			}

			objSA.assertFalse(itemPreviousPrice == itemCurrentPrice,
					"PDP--> for Length--> " + strSelectedLength + " custom cut item price--> Previous-> "
							+ itemPreviousPrice + " Current-> " + itemCurrentPrice + " match");

			loopCount = 0;
		}
		try {
			strMinLength = String
					.valueOf(
							CommonMethods.getNumericValue(CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance().getProperty(
													"Products.ProducutDetailsPage.SelectLength.MinLengthText")),
											"")
									.getText()));
			Reporter.log("<---- Minimum length --> " + strMinLength);
			System.out.println("strMinLength--> " + strMinLength);

		} catch (Throwable e) {
			System.out.println("Minimum length not present");
		}

		try {
			strMaxLength = String
					.valueOf(
							CommonMethods.getNumericValue(CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance().getProperty(
													"Products.ProducutDetailsPage.SelectLength.MaxLengthText")),
											"")
									.getText()));
			Reporter.log("<------ Maximum length --> " + strMaxLength);
			System.out.println("strMaxLength--> " + strMaxLength);
		} catch (Exception e) {
			System.out.println("Maximum length not present");
		}

		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		SearchResultPage.click_ViewCartCheckOutButton();
		Reporter.log(" ");
		Reporter.log("<---- View cart page verify product price change according to change in length or not --->");
		isCustomCutSelectLengthGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLengthGrid"), 30);
		Assert.assertTrue(isCustomCutSelectLengthGridPresent, "View cart--> Customcut item Select length grid present");

		for (int i = 1; i <= 2; i++) {

			double itemPreviousPrice = CommonMethods
					.getNumericDollerAmount(ViewCartPage.get_ShoppingCartItemPrice().getText());
			int randomNumber = (i + CommonMethods.getRandomInt(1, 4));
			if (i % 2 == 0) {
				while (loopCount != randomNumber) {
					ViewCartPage.click_SelectLengthDownarrow();
					Thread.sleep(1000);
					itemCurrentPrice = CommonMethods
							.getNumericDollerAmount(ViewCartPage.get_ShoppingCartItemPrice().getText());
					strSelectedLength = CommonMethods.getAttributeValue(getInstance().getDriver(), By
							.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox")),
							"value");
					Reporter.log("For Length'" + strSelectedLength + "' product price --> " + itemCurrentPrice);
					loopCount++;
				}
			} else {
				while (loopCount != randomNumber) {
					ViewCartPage.click_SelectLengthUparrow();
					Thread.sleep(1000);
					itemCurrentPrice = CommonMethods
							.getNumericDollerAmount(ViewCartPage.get_ShoppingCartItemPrice().getText());
					strSelectedLength = CommonMethods.getAttributeValue(getInstance().getDriver(), By
							.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox")),
							"value");
					Reporter.log("For Length'" + strSelectedLength + "' product price --> " + itemCurrentPrice);
					loopCount++;
				}
			}

			// itemCurrentPrice =
			// CommonMethods.getNumericDollerAmount(ViewCartPage.get_ShoppingCartItemPrice().getText());
			//
			// strSelectedLength =
			// CommonMethods.getAttributeValue(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.SelectLength.LengthtextBox")),
			// "value");

			objSA.assertFalse(itemPreviousPrice == itemCurrentPrice,
					"for Length--> " + strSelectedLength + " ViewCart --> custom cut item price--> Previous-> "
							+ itemPreviousPrice + " Current-> " + itemCurrentPrice + " match");

			loopCount = 0;
		}
		Reporter.log("'View cart page' --> selected Length --> " + strSelectedLength);
		// int randomLength =
		// CommonMethods.getRandomInt(Integer.parseInt(strMinLength),
		// Integer.parseInt(strMaxLength));
		//
		// ViewCartPage.get_CustomcutItemLengthTextbox().click();
		// ViewCartPage.get_CustomcutItemLengthTextbox().clear();
		// ViewCartPage.get_CustomcutItemLengthTextbox().clear();
		// CommonMethods.ForciblyEnterValueIntoTextBox(getInstance().getDriver(),
		// ViewCartPage.get_CustomcutItemLengthTextbox(),
		// String.valueOf(randomLength));
		//
		// Thread.sleep(1000);
		//
		// // CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
		// //
		// By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.CheckOut.Button.Xpath")),
		// // Keys.TAB, "");

		double strCartProductPrice = CommonMethods.getNumericDollerAmount(ViewCartPage.get_ItemPrice().getText());

		Reporter.log("View cart page --> product price ---> " + strCartProductPrice);
		Reporter.log(" ");
		ViewCartPage.click_ViewShoppingCartCheckOutButton();

		if (isTestCaseContainCheckout) {

			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		}

		Thread.sleep(3000);
		Reporter.log("<---- 'Complete order page' --> Review order --> verify selected length present or not --->");
		boolean isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 10);

		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {
			CompleteOrderPage.click_AddCreditCardCloseButton();
		}
		String strreviewOrderItemDetailsXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

		String strreviewOrderItemDetailsLengthTextXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.Customcutitemselectedlengthtext");
		List<WebElement> reviewOrderItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strreviewOrderItemDetailsXpath));

		for (int i = 1; i <= reviewOrderItemDetailsList.size(); i++) {
			String strItemGridXpath = strreviewOrderItemDetailsXpath + "[" + i + "]"
					+ strreviewOrderItemDetailsLengthTextXpath;
			boolean isLengthTextPresentAtItemDetails = CommonMethods
					.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strItemGridXpath, 1);

			if (isLengthTextPresentAtItemDetails) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strItemGridXpath));
				strLengthAtOrderDetails = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(strItemGridXpath), "value");
				Reporter.log("Review order section --> length present --> " + strLengthAtOrderDetails);
				isItemDetailsLengthMatch = Integer.parseInt(strSelectedLength) == Integer
						.parseInt(strLengthAtOrderDetails);

				if (isItemDetailsLengthMatch) {

					double strReviewOrderProductPrice = CommonMethods
							.getNumericDollerAmount(CompleteOrderPage.get_ReviewOrderProductAmt(i).getText());
					Reporter.log("Review order --> product price ---> " + strReviewOrderProductPrice);
					isItemDetailsPriceMatch = strReviewOrderProductPrice == strCartProductPrice;
					break;
				}
			}
		}

		objSA.assertTrue(isItemDetailsLengthMatch && isItemDetailsPriceMatch, "Length--> 'View cart page'--> "
				+ strSelectedLength + "'Complete order page'--> " + strLengthAtOrderDetails + " match");

		objSA.assertAll();
	}

	public static void verifyCustomCutItemFunctionality_N24_Stacking(int iTestCaseRow, String testcaseType)
			throws Throwable, ParseException {
		SoftAssert objSA = new SoftAssert();
		int loopCount = 0;
		boolean isDiscountTextPresentAtOrderSummery = false;
		String strOrderSummeryDiscountValue = "";
		double orderSummeryDiscountValue = 0.0;
		String strCartSummeryDiscountValue = "";
		double cartSummeryDiscountValue = 0.0;

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);
		String strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_Zipcode_PROD_USA);
		String strQty = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Quantity);
		String strAddressType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_AddressType);
		Map<String, Double> CartSummeryDetailsMap = new HashMap<String, Double>();
		// Map<String, Double> OrderSummeryDetailsMap = new HashMap<String,
		// Double>();
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);
			strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Zipcode_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);
			strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Zipcode_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);
			strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Zipcode_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);
			strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Zipcode_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);
			strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Zipcode_PROD_CANADA);
		}

		boolean isTestCaseContainCheckout = strTestCase.toLowerCase().contains("Checkout".toLowerCase());

		String addressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Address1);
		String addressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Address2);
		String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_PhoneNumber);

		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_LastName);

		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_CompanyName);

		String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Extension);
		if (!isTestCaseContainCheckout) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);

		boolean isCustomCutSelectLengthGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SelectLengthGrid"),
				10);

		while (!isCustomCutSelectLengthGridPresent && loopCount < 6) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);

			isCustomCutSelectLengthGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SelectLengthGrid"),
					10);

			loopCount++;
		}

		Assert.assertTrue(isCustomCutSelectLengthGridPresent, "PDP-->Customcut item -> Select length grid present");
		Reporter.log(" ");

		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		SearchResultPage.click_ViewCartCheckOutButton();

		double strCartProductPrice = CommonMethods.getNumericDollerAmount(ViewCartPage.get_ItemPrice().getText());

		Reporter.log("View cart page --> product price ---> " + strCartProductPrice);
		Reporter.log(" ");
		String strPROMOCode = "Automation10";

		boolean isGivenPROMOCODE_Discount_Greater = true;
		if (testcaseType == "PROMO_GREATER_THAN_GIVEN") {
			isGivenPROMOCODE_Discount_Greater = true;
		}

		Thread.sleep(2000);
		ViewCartPage.get_ItemQty_New().click();
		Thread.sleep(1000);
		List<WebElement> qtyList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCart.Qtylistbox.QtyList")));

		System.out.println("QtyList Size-->" + qtyList.size());

		for (int i = 0; i < qtyList.size(); i++) {

			if (qtyList.get(i).getText().equalsIgnoreCase("10+")) {
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), qtyList.get(i));

				qtyList.get(i).click();
				break;
			}
		}
		ViewCartPage.get_ItemQty_New().click();
		ViewCartPage.get_ItemQty_New().sendKeys(Keys.BACK_SPACE);
		Thread.sleep(100);
		ViewCartPage.get_ItemQty_New().sendKeys(Keys.BACK_SPACE);
		Thread.sleep(100);
		ViewCartPage.get_ItemQty_New().sendKeys(strQty);

		ViewCartPage.get_ItemQty_New().sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		ViewCartAction.verifyPromoCode_Stacking(isGivenPROMOCODE_Discount_Greater, strPROMOCode, "80");

		List<WebElement> CartSummeryDiscountList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.OrderSummery.DiscountsList")));
		int cartSummeryDiscountListCount = CartSummeryDiscountList.size();

		for (int i = 1; i <= cartSummeryDiscountListCount; i++) {

			String strCartSummeryDiscountText = ViewCartPage.get_CartSummeryDiscounts(i).getText();

			System.out.println("'Cart summery --> Discounted type --> " + strCartSummeryDiscountText);

			System.out.println();
			if (!(i == cartSummeryDiscountListCount)) {
				i = (i + 1);
			}
			strCartSummeryDiscountValue = ViewCartPage.get_CartSummeryDiscounts(i).getText();

			cartSummeryDiscountValue = Double
					.parseDouble(strCartSummeryDiscountValue.replaceAll("[^0-9^.]", "").trim());

			System.out.println("'Cart summery --> discounted price --> " + strCartSummeryDiscountValue);
			CartSummeryDetailsMap.put(strCartSummeryDiscountText, cartSummeryDiscountValue);

		}

		String strItemTotalInSummery = ViewCartPage.get_ItemTotal().getText();
		double cartSummeryItemTotal = CommonMethods.getNumericDollerAmount(strItemTotalInSummery);
		// CartSummeryDetailsMap.put("strItemTotalInSummery",
		// cartSummeryItemTotal);
		Reporter.log("'Cart summery'=> strItemTotalInSummery => " + strItemTotalInSummery);
		System.out.println("'Cart summery'=> strItemTotalInSummery => " + strItemTotalInSummery);
		String strSubtotalInSummery = ViewCartPage.get_SubTotal().getText();
		double cartSummerySubtotal = CommonMethods.getNumericDollerAmount(strSubtotalInSummery);
		// CartSummeryDetailsMap.put("strSubtotalInSummery", subtotal);
		Reporter.log("'Cart summery'=> Subtotal=> " + strSubtotalInSummery);
		System.out.println("'Cart summery'=> Subtotal=> " + strSubtotalInSummery);

		System.out.println("CartSummeryDetailsMap --> " + CartSummeryDetailsMap);

		ViewCartPage.click_ViewShoppingCartCheckOutButton();

		if (isTestCaseContainCheckout) {
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		}

		// ===

		Thread.sleep(3000);

		// CompleteOrderAction.SelectAddressType_N24(iTestCaseRow,
		// strAddressType);

		boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
				20);
		if (isNewAddressFirstNameTxtBoxVisible) {
			Reporter.log("<-- 'Quote checkout page' no address present--> first Add address -->");

			CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
					addressLine1, addressLine2, strZipCode, phoneNumber, extension, true, true, true);
		}
		boolean isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 10);

		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {
			CompleteOrderPage.click_AddCreditCardCloseButton();
		}

		List<WebElement> orderSumeryDiscountList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.YourOrderSummery.DiscountsList")));
		int orderSummeryDiscountListCount = orderSumeryDiscountList.size();

		for (int i = 1; i <= orderSummeryDiscountListCount; i++) {
			if (!(i % 2 == 0)) {
				String strOrderSummeryDiscountText = CompleteOrderPage.get_OrderSummeryDiscounts(i).getText();
				isDiscountTextPresentAtOrderSummery = CartSummeryDetailsMap.containsKey(strOrderSummeryDiscountText);
				objSA.assertTrue(isDiscountTextPresentAtOrderSummery, "Discount text --> Order summery --> "
						+ strOrderSummeryDiscountText + " match with cart Summery");
				System.out.println("'Order summery' --> Discounted type --> " + strOrderSummeryDiscountText);
			}

			System.out.println();
			if (isDiscountTextPresentAtOrderSummery) {
				if (!(i == orderSummeryDiscountListCount)) {
					i = (i + 1);
				}
				strOrderSummeryDiscountValue = CompleteOrderPage.get_OrderSummeryDiscounts(i).getText();

				orderSummeryDiscountValue = Double
						.parseDouble(strOrderSummeryDiscountValue.replaceAll("[^0-9^.]", "").trim());

				System.out.println("'Order summery' --> discounted price --> " + orderSummeryDiscountValue);

				boolean isDiscountedPriceMatchAtOrderSummery = CartSummeryDetailsMap
						.containsValue(orderSummeryDiscountValue);
				objSA.assertTrue(isDiscountedPriceMatchAtOrderSummery, "Discount amount --> Order summery --> "
						+ orderSummeryDiscountValue + " match with Cart Summery");

			}
		}

		// System.out.println("OrderSummeryDetailsMap --> " +
		// OrderSummeryDetailsMap);

		String strItemTotalInOrderSummery = CompleteOrderPage.get_OrderSummeryItemTotal().getText();
		double orderSummeryItemTotal = CommonMethods.getNumericDollerAmount(strItemTotalInOrderSummery);
		boolean isItemTotalMatch = orderSummeryItemTotal == cartSummeryItemTotal;
		objSA.assertTrue(isItemTotalMatch, "ItemTotal --> Cart summery --> " + cartSummeryItemTotal
				+ " Order Summery --> " + orderSummeryItemTotal);
		Reporter.log("'Order summery'=> Itemtotal=> " + orderSummeryItemTotal);
		System.out.println("'Order summery'=> Itemtotal=> " + orderSummeryItemTotal);
		String strSubtotalInOrderSummery = CompleteOrderPage.get_OrderSummerySubTotal().getText();
		double orderSummerySubtotal = CommonMethods.getNumericDollerAmount(strSubtotalInOrderSummery);

		boolean isSubTotalMatch = orderSummerySubtotal == cartSummerySubtotal;
		objSA.assertTrue(isSubTotalMatch,
				"SubTotal --> Cart summery --> " + cartSummerySubtotal + " Order Summery --> " + orderSummerySubtotal);
		Reporter.log("'Order summery'=> Subtotal=> " + strSubtotalInOrderSummery);
		System.out.println("'Order summery'=> Subtotal=> " + strSubtotalInOrderSummery);

		objSA.assertAll();
	}

	public static void verifyMultipleVariantItemFunctionality(int iTestCaseRow) throws Throwable, ParseException {
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		HashMap<String, String> attributeNameValueList = new HashMap<String, String>();

		ArrayList<String> attributeNameList = new ArrayList<String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password);
		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		int loopCount = 0;
		boolean isItemDetailsMatch = false;

		String strListAttributeName = "";
		int randomNumber = 0;
		String strAttributeName = "";
		boolean isAttributeValueMatch = false;
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		boolean isTestCaseContainCheckout = strTestCase.toLowerCase().contains("Checkout".toLowerCase());

		if (!isTestCaseContainCheckout) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

		}

		String strAttributeListBoxXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.AttributeListBoxList");
		SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);

		boolean isAttributeGridPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + strAttributeListBoxXpath, 20);

		while (!isAttributeGridPresent && loopCount < 6) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems(ItemKeyList, 1, 1);

			isAttributeGridPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + strAttributeListBoxXpath, 20);

			loopCount++;
		}

		Assert.assertTrue(isAttributeGridPresent, "PDP-->Multiple variant item -> Attribute grid present");
		Thread.sleep(1000);
		Reporter.log(" ");
		List<WebElement> attributeList = CommonMethods.getAllElements(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AttributeListBoxList")));

		for (int i = 1; i <= attributeList.size(); i++) {

			ProductDetailsPage.get_AttributeValueListbox(strAttributeListBoxXpath, i).click();

			List<WebElement> attributeValueList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AttributeValueList")));
			int attributeValueCount = attributeValueList.size();
			if (attributeValueCount == 1) {
				randomNumber = 0;
			} else {
				randomNumber = CommonMethods.getRandomInt(0, attributeValueCount - 1);
			}
			Thread.sleep(500);
			attributeValueList.get(randomNumber).click();
			strAttributeName = ProductDetailsPage.get_AttributeLabelName(strAttributeListBoxXpath, i).getText()
					.toLowerCase();
			Reporter.log("PDP --> Selected attribute name ---> " + strAttributeName);
			String strAttributeValue = ProductDetailsPage.get_AttributeValueListbox(strAttributeListBoxXpath, i)
					.getText().replaceAll("[a-zA-Z]", "").trim();
			Reporter.log("PDP --> Selected attribute value ---> " + strAttributeValue);
			attributeNameValueList.put(strAttributeName, strAttributeValue);
			attributeNameList.add(strAttributeName);
		}

		Reporter.log(" ");
		Reporter.log("<------ Verify selected attributes present in specification table or not ------>");
		String isSpecificationsTabSelected = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab")),
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.SelectAttribute"));

		if (!Boolean.valueOf(isSpecificationsTabSelected)) {
			ProductDetailsPage.click_SpecificationsTab();

		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList"),
				10);

		for (int i = 0; i < attributeNameList.size(); i++) {
			strListAttributeName = attributeNameList.get(i);
			System.out.println("AttributeName--> " + strListAttributeName);

			List<WebElement> tableRowList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")));
			for (int j = 1; j <= tableRowList.size(); j++) {
				String attributeName = ProductDetailsPage.get_AttributeName(j).getText().toLowerCase();

				boolean isattributeNameMatch = CommonMethods.getStringTrimmingSpaces(strListAttributeName)
						.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(attributeName));
				if (isattributeNameMatch) {
					String strSpecTableattrattributeValue = ProductDetailsPage.get_AttributeValue(j).getText()
							.replaceAll("[a-zA-Z]", "").trim();

					String strListAttributeValue = attributeNameValueList.get(attributeName);

					isAttributeValueMatch = strListAttributeValue.equalsIgnoreCase(strSpecTableattrattributeValue);
					Reporter.log("Specifications table --> Attribute name --> " + attributeName);
					Reporter.log("Specifications table --> Attribute value --> " + strListAttributeValue);
					objSA.assertTrue(isAttributeValueMatch,
							"PDP Attribute--> " + strAttributeName + " --> Attribute valiue--> Size list--> "
									+ strListAttributeValue + " specification table--> "
									+ strSpecTableattrattributeValue);
					break;

				}
			}

		}
		Reporter.log(" ");
		objSA.assertTrue(isAttributeValueMatch,
				"PDP--> Attribute name--> Size list--> " + strListAttributeName + " Present At specification table ");

		String strPdpItemName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_ItemNameElement().getText().toLowerCase());

		String strPdpItemKey = CommonMethods.getStringTrimmingSpaces(ProductDetailsPage.get_ItemKeyElement().getText());

		strPdpItemKey = strPdpItemKey.substring(strPdpItemKey.indexOf(':') + 1);
		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		String strMiniCartItemName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductName().getText());

		String strMiniCartItemKey = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductKey().getText());

		strMiniCartItemKey = strMiniCartItemKey.substring(strMiniCartItemKey.indexOf('#') + 1);

		objSA.assertTrue(strPdpItemName.equalsIgnoreCase(strMiniCartItemName),
				"Product name---> PDP--> " + strPdpItemName + " Mini cart--> " + strMiniCartItemName + " matches");
		objSA.assertTrue(strPdpItemKey.equalsIgnoreCase(strMiniCartItemKey),
				"Product key---> PDP--> " + strPdpItemKey + " Mini cart--> " + strMiniCartItemKey + " matches");

		SearchResultPage.click_ViewCartCheckOutButton();

		ViewCartPage.click_ViewShoppingCartCheckOutButton();
		if (isTestCaseContainCheckout) {

			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		}

		Thread.sleep(3000);

		boolean isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 10);

		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {
			CompleteOrderPage.click_AddCreditCardCloseButton();
		}
		Reporter.log(" ");
		Reporter.log("Complete order page --> Review order--> Verify item details");

		String strreviewOrderItemDetailsXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

		List<WebElement> reviewOrderItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strreviewOrderItemDetailsXpath));

		for (int i = 1; i <= reviewOrderItemDetailsList.size(); i++) {

			String strReviewOrderProductKey = CommonMethods.getStringTrimmingSpaces(
					CompleteOrderPage.get_ReviewOrderProductItemKey(strreviewOrderItemDetailsXpath, i).getText());

			boolean isItemKeyPresentAtItemDetails = strReviewOrderProductKey.equalsIgnoreCase(strPdpItemKey);

			System.out.println("isItemKeyPresentAtItemDetails--> " + isItemKeyPresentAtItemDetails);
			if (isItemKeyPresentAtItemDetails) {
				String strReviewOrderProductName = CompleteOrderPage
						.get_ReviewOrderProductName(strreviewOrderItemDetailsXpath, i).getText();

				Reporter.log("Product name--> " + strReviewOrderProductName);
				strReviewOrderProductName = CommonMethods
						.getStringTrimmingSpaces(strReviewOrderProductName.toLowerCase());

				Reporter.log("Product key--> " + strReviewOrderProductKey);
				boolean isProductNameMatch = strReviewOrderProductName.equalsIgnoreCase(strPdpItemName);

				System.out.println("isProductNameMatch--> " + isProductNameMatch);

				isItemDetailsMatch = isItemKeyPresentAtItemDetails && isProductNameMatch;

				String strReviewOrderProductPrice = CompleteOrderPage.get_ReviewOrderProductAmt(i).getText();
				Reporter.log("Product price--> " + strReviewOrderProductPrice);

				break;

			}
		}
		subTCList.add("'Product details' --> 'Order details page' and Pdp match Status=> " + isItemDetailsMatch);
		objSA.assertTrue(isItemDetailsMatch, "Product details --> 'Order details page' and Pdp match ");
		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public static void verifyMultipleVariantItemFunctionality_N24(int iTestCaseRow) throws Throwable, ParseException {
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		HashMap<String, String> attributeNameValueList = new HashMap<String, String>();
		int loopCount = 0;
		boolean isItemDetailsMatch = false;
		String strListAttributeName = "";
		int randomNumber = 0;
		String strAttributeName = "";
		boolean isAttributeValueMatch = false;
		ArrayList<String> attributeNameList = new ArrayList<String>();

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		boolean isTestCaseContainCheckout = strTestCase.toLowerCase().contains("Checkout".toLowerCase());

		if (!isTestCaseContainCheckout) {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

		}

		String strAttributeListBoxXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.AttributeListBoxList");
		SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);

		boolean isAttributeGridPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + strAttributeListBoxXpath, 20);

		while (!isAttributeGridPresent && loopCount < 6) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);

			isAttributeGridPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + strAttributeListBoxXpath, 20);

			loopCount++;
		}

		Assert.assertTrue(isAttributeGridPresent, "PDP-->Multiple variant item -> Attribute grid present");
		Thread.sleep(1000);
		Reporter.log(" ");
		List<WebElement> attributeList = CommonMethods.getAllElements(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AttributeListBoxList")));

		for (int i = 1; i <= attributeList.size(); i++) {

			ProductDetailsPage.get_AttributeValueListbox(strAttributeListBoxXpath, i).click();

			List<WebElement> attributeValueList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AttributeValueList")));
			int attributeValueCount = attributeValueList.size();
			if (attributeValueCount == 1) {
				randomNumber = 0;
			} else {
				randomNumber = CommonMethods.getRandomInt(0, attributeValueCount - 1);
			}
			Thread.sleep(500);
			attributeValueList.get(randomNumber).click();
			strAttributeName = ProductDetailsPage.get_AttributeLabelName(strAttributeListBoxXpath, i).getText()
					.toLowerCase();
			Reporter.log("PDP --> Selected attribute name ---> " + strAttributeName);
			String strAttributeValue = ProductDetailsPage.get_AttributeValueListbox(strAttributeListBoxXpath, i)
					.getText().replaceAll("[a-zA-Z]", "").trim();
			Reporter.log("PDP --> Selected attribute value ---> " + strAttributeValue);
			attributeNameValueList.put(strAttributeName, strAttributeValue);
			attributeNameList.add(strAttributeName);
		}

		Reporter.log(" ");
		Reporter.log("<------ Verify selected attributes present in specification table or not ------>");
		String isSpecificationsTabSelected = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab")),
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.SelectAttribute"));

		if (!Boolean.valueOf(isSpecificationsTabSelected)) {
			ProductDetailsPage.click_SpecificationsTab();

		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList"),
				10);

		for (int i = 0; i < attributeNameList.size(); i++) {
			strListAttributeName = attributeNameList.get(i);
			System.out.println("AttributeName--> " + strListAttributeName);

			List<WebElement> tableRowList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")));
			for (int j = 1; j <= tableRowList.size(); j++) {
				String attributeName = ProductDetailsPage.get_AttributeName(j).getText().toLowerCase();

				boolean isattributeNameMatch = CommonMethods.getStringTrimmingSpaces(strListAttributeName)
						.equalsIgnoreCase(CommonMethods.getStringTrimmingSpaces(attributeName));
				if (isattributeNameMatch) {
					String strSpecTableattrattributeValue = ProductDetailsPage.get_AttributeValue(j).getText()
							.replaceAll("[a-zA-Z]", "").trim();

					String strListAttributeValue = attributeNameValueList.get(attributeName);

					isAttributeValueMatch = strListAttributeValue.equalsIgnoreCase(strSpecTableattrattributeValue);
					Reporter.log("Specifications table --> Attribute name --> " + attributeName);
					Reporter.log("Specifications table --> Attribute value --> " + strListAttributeValue);
					objSA.assertTrue(isAttributeValueMatch,
							"PDP Attribute--> " + strAttributeName + " --> Attribute valiue--> Size list--> "
									+ strListAttributeValue + " specification table--> "
									+ strSpecTableattrattributeValue);
					break;

				}
			}

		}
		Reporter.log(" ");
		objSA.assertTrue(isAttributeValueMatch,
				"PDP--> Attribute name--> Size list--> " + strListAttributeName + " Present At specification table ");

		String strPdpItemName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_ItemNameElement().getText().toLowerCase());

		String strPdpItemKey = CommonMethods.getStringTrimmingSpaces(ProductDetailsPage.get_ItemKeyElement().getText());

		strPdpItemKey = strPdpItemKey.substring(strPdpItemKey.indexOf(':') + 1);
		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		String strMiniCartItemName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductName().getText());

		String strMiniCartItemKey = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductKey().getText());

		strMiniCartItemKey = strMiniCartItemKey.substring(strMiniCartItemKey.indexOf('#') + 1);

		objSA.assertTrue(strPdpItemName.equalsIgnoreCase(strMiniCartItemName),
				"Product name---> PDP--> " + strPdpItemName + " Mini cart--> " + strMiniCartItemName + " matches");
		objSA.assertTrue(strPdpItemKey.equalsIgnoreCase(strMiniCartItemKey),
				"Product key---> PDP--> " + strPdpItemKey + " Mini cart--> " + strMiniCartItemKey + " matches");

		SearchResultPage.click_ViewCartCheckOutButton();

		ViewCartPage.click_ViewShoppingCartCheckOutButton();
		if (isTestCaseContainCheckout) {

			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		}

		Thread.sleep(3000);

		boolean isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 10);

		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {
			CompleteOrderPage.click_AddCreditCardCloseButton();
		}
		Reporter.log(" ");
		Reporter.log("Complete order page --> Review order--> Verify item details");

		String strreviewOrderItemDetailsXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

		List<WebElement> reviewOrderItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strreviewOrderItemDetailsXpath));

		for (int i = 1; i <= reviewOrderItemDetailsList.size(); i++) {

			String strReviewOrderProductKey = CommonMethods.getStringTrimmingSpaces(
					CompleteOrderPage.get_ReviewOrderProductItemKey(strreviewOrderItemDetailsXpath, i).getText());

			boolean isItemKeyPresentAtItemDetails = strReviewOrderProductKey.equalsIgnoreCase(strPdpItemKey);

			System.out.println("isItemKeyPresentAtItemDetails--> " + isItemKeyPresentAtItemDetails);
			if (isItemKeyPresentAtItemDetails) {
				String strReviewOrderProductName = CompleteOrderPage
						.get_ReviewOrderProductName(strreviewOrderItemDetailsXpath, i).getText();

				Reporter.log("Product name--> " + strReviewOrderProductName);
				strReviewOrderProductName = CommonMethods
						.getStringTrimmingSpaces(strReviewOrderProductName.toLowerCase());

				Reporter.log("Product key--> " + strReviewOrderProductKey);
				boolean isProductNameMatch = strReviewOrderProductName.equalsIgnoreCase(strPdpItemName);

				System.out.println("isProductNameMatch--> " + isProductNameMatch);

				isItemDetailsMatch = isItemKeyPresentAtItemDetails && isProductNameMatch;

				String strReviewOrderProductPrice = CompleteOrderPage.get_ReviewOrderProductAmt(i).getText();
				Reporter.log("Product price--> " + strReviewOrderProductPrice);

				break;

			}
		}
		subTCList.add("'Product details' --> 'Order details page' and Pdp match Status=> " + isItemDetailsMatch);
		objSA.assertTrue(isItemDetailsMatch, "Product details --> 'Order details page' and Pdp match ");
		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public static void VerifyItemsImage_PriceChanges_on_Color_Selction(int iTestCaseRow)
			throws Throwable, ParseException {
		String SearchElement = null;

		boolean IsColorMatched = false;
		String ProductDetailsTitle = "";

		String[] arraySearchElements = {};
		int intListLength = 0;
		@SuppressWarnings("unused")
		ArrayList<String> oneclickreorderSectionNotFoundItemkeyList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password);

		String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_Password_QA_CA);
			ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage.Col_ItemKeys_QA_CA);
		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		if (!ItemKeyList.isEmpty())
			arraySearchElements = ItemKeyList.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);

			boolean isproductColorSelectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.xpathproductColorSelection"),
					5);

			if (isproductColorSelectionPresent) {

				// verifyColor(SearchElement);

				List<WebElement> colorList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.xpathproductColorSelectionList")));

				int intColorListLength = colorList.size();
				String strRGB = "";
				for (int m = intColorListLength; m > 0; m--) {

					ProductDetailsPage.get_ProductColorElement(m).click();

					WebElement spanElement = ProductDetailsPage.get_ProductColorElement(m)
							.findElement(By.cssSelector("span[style*='background: conic-gradient']"));

					// Get the value of the style attribute
					String styleAttribute = spanElement.getAttribute("style");

					// Use regular expressions to extract the RGB values
					String regex = "rgb\\((\\d+), (\\d+), (\\d+)\\)";

					java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
					java.util.regex.Matcher matcher = pattern.matcher(styleAttribute);

					if (matcher.find()) {
						int red = Integer.parseInt(matcher.group(1));
						int green = Integer.parseInt(matcher.group(2));
						int blue = Integer.parseInt(matcher.group(3));
						strRGB = "rgb(" + red + ", " + green + ", " + blue + ")";

						// ColorNameFinder2 finder2 = new ColorNameFinder2();
						// String colorName23 = finder2.getColorName(red, green,
						// blue);
						// System.out.println("The closest color name is: " +
						// colorName23);

						ColorNamesFinder finder3 = new ColorNamesFinder();
						@SuppressWarnings("static-access")
						String colorName3 = finder3.findClosestColorName(red, green, blue);
						System.out.println("The closest color name is: " + colorName3);

						System.out.println("strRGB => " + strRGB);

						String c = Color.fromString(strRGB).asHex();
						System.out.println("c=>" + c);

						// String colorName = getColorName(red, green, blue);
						// System.out.println("Color Name: " + colorName);

						ProductDetailsTitle = ProductDetailsPage.get_ProductDetailsTitle().getText();
						Reporter.log("Trying to match the ProductDetailsTitle=> " + ProductDetailsTitle
								+ "  with selected color ===> " + colorName3);

						IsColorMatched = ProductDetailsTitle.contains(colorName3);

						objSA.assertTrue(IsColorMatched, "ColorMatched");

					} else {
						System.out.println("RGB value not found in the style attribute.");
					}
				}
			}
		}

		objSA.assertAll();
	}

	public static void VerifyItemsImage_PriceChanges_on_Color_Selction_N24(int iTestCaseRow)
			throws Throwable, ParseException {
		String SearchElement = null;

		boolean IsColorMatched = false;
		String ProductDetailsTitle = "";

		String[] arraySearchElements = {};
		int intListLength = 0;
		@SuppressWarnings("unused")
		ArrayList<String> oneclickreorderSectionNotFoundItemkeyList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		Reporter.log("Login to Site...");
		LoginGecWebAction.click_Login_MyAccount_CommonLink();
		LoginGecWebAction.click_Popup_Login_button();
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

		if (!itemKeyList.isEmpty())
			arraySearchElements = itemKeyList.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);

			boolean isproductColorSelectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.xpathproductColorSelection"),
					5);

			if (isproductColorSelectionPresent) {

				// verifyColor(SearchElement);

				List<WebElement> colorList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.xpathproductColorSelectionList")));

				int intColorListLength = colorList.size();
				String strRGB = "";
				for (int m = intColorListLength; m > 0; m--) {

					ProductDetailsPage.get_ProductColorElement(m).click();

					WebElement spanElement = ProductDetailsPage.get_ProductColorElement(m)
							.findElement(By.cssSelector("span[style*='background: conic-gradient']"));

					// Get the value of the style attribute
					String styleAttribute = spanElement.getAttribute("style");

					// Use regular expressions to extract the RGB values
					String regex = "rgb\\((\\d+), (\\d+), (\\d+)\\)";

					java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
					java.util.regex.Matcher matcher = pattern.matcher(styleAttribute);

					if (matcher.find()) {
						int red = Integer.parseInt(matcher.group(1));
						int green = Integer.parseInt(matcher.group(2));
						int blue = Integer.parseInt(matcher.group(3));
						strRGB = "rgb(" + red + ", " + green + ", " + blue + ")";

						// ColorNameFinder2 finder2 = new ColorNameFinder2();
						// String colorName23 = finder2.getColorName(red, green,
						// blue);
						// System.out.println("The closest color name is: " +
						// colorName23);

						ColorNamesFinder finder3 = new ColorNamesFinder();
						@SuppressWarnings("static-access")
						String colorName3 = finder3.findClosestColorName(red, green, blue);
						System.out.println("The closest color name is: " + colorName3);

						System.out.println("strRGB => " + strRGB);

						String c = Color.fromString(strRGB).asHex();
						System.out.println("c=>" + c);

						// String colorName = getColorName(red, green, blue);
						// System.out.println("Color Name: " + colorName);

						ProductDetailsTitle = ProductDetailsPage.get_ProductDetailsTitle().getText();
						Reporter.log("Trying to match the ProductDetailsTitle=> " + ProductDetailsTitle
								+ "  with selected color ===> " + colorName3);

						IsColorMatched = ProductDetailsTitle.contains(colorName3);

						objSA.assertTrue(IsColorMatched, "ColorMatched");

					} else {
						System.out.println("RGB value not found in the style attribute.");
					}
				}
			}
		}

		objSA.assertAll();
	}

	public static void verifyColor(String strSearchElement) throws ParseException {

		List<WebElement> colorList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.xpathproductColorSelectionList")));

		int intListLength = colorList.size();
		String strRGB = "";
		for (int k = intListLength; k > 0; k--) {

			ProductDetailsPage.get_ProductColorElement(k).click();

			WebElement spanElement = ProductDetailsPage.get_ProductColorElement(k)
					.findElement(By.cssSelector("span[style*='background: conic-gradient']"));

			// Get the value of the style attribute
			String styleAttribute = spanElement.getAttribute("style");

			// Use regular expressions to extract the RGB values
			String regex = "rgb\\((\\d+), (\\d+), (\\d+)\\)";

			java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
			java.util.regex.Matcher matcher = pattern.matcher(styleAttribute);

			if (matcher.find()) {
				int red = Integer.parseInt(matcher.group(1));
				int green = Integer.parseInt(matcher.group(2));
				int blue = Integer.parseInt(matcher.group(3));
				strRGB = "rgb(" + red + ", " + green + ", " + blue + ")";
				System.out.println("strRGB => " + strRGB);

				String c = Color.fromString(strRGB).asHex();
				System.out.println("c=>" + c);

				// String colorName = getColorName(red, green, blue);
				// System.out.println("Color Name: " + colorName);

			} else {
				System.out.println("RGB value not found in the style attribute.");
			}
		}

		// ProductDetailsPage.click_ProductColor();

		// objSA.assertTrue(isPlaceOrderButtonExist,
		// "PDP-> itemKey--> " + strSearchElement + " Click '1-clickreorder'
		// link 'order details page displayed");

	}

	@SuppressWarnings("unused")
	private static String getColorName(int red, int green, int blue) {
		Map<String, RGBColor> colorMap = new HashMap<>();
		colorMap.put("Red", new RGBColor(255, 0, 0, "Red"));
		colorMap.put("Green", new RGBColor(0, 255, 0, "Green"));
		colorMap.put("Blue", new RGBColor(0, 0, 255, "Blue"));
		// Add more color mappings as needed

		String closestMatch = null;
		int closestDistance = Integer.MAX_VALUE;

		for (RGBColor color : colorMap.values()) {
			int r = color.red;
			int g = color.green;
			int b = color.blue;

			int distance = (int) Math.sqrt(Math.pow(r - red, 2) + Math.pow(g - green, 2) + Math.pow(b - blue, 2));

			if (distance < closestDistance) {
				closestDistance = distance;
				closestMatch = color.name;
			}
		}

		return closestMatch;
	}

	public static void createAutoReorderSubscriptionAndVerifyAtShoppingCart(String strSelectFrequency)
			throws Throwable {

		createAutoReorderSubscription(strSelectFrequency);

		SearchResultPage.click_ViewCartCheckOutButton();

		String autoReorderGrid = PropertyLoader.getInstance().getProperty("ShoppingCart.AutoReorderGrid");

		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + autoReorderGrid, 10);

		String frequencyAtShoppingCart = ViewCartPage.get_AutoreOrderFrequency().getText();

		boolean isAutoReorderFrequencyMatch = frequencyAtShoppingCart.equalsIgnoreCase(strSelectFrequency);
		Assert.assertTrue(isAutoReorderFrequencyMatch,
				"Frequency--> Autoreorder subscription model and shopping cart--> " + frequencyAtShoppingCart
						+ " match");

	}

	public static void createAutoReorderSubscription(String strSelectFrequency)
			throws ParseException, InterruptedException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderGrid"), 2);

		Thread.sleep(2000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("ProductDetailsPage.AutoReorderModel.AutoReorderModelProductImage"), 10);

		ProductDetailsPage.click_FrequencyField();

		List<WebElement> autoReorderFrequencyList = CommonMethods.getAllElements(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderModel.FrequencyList")));

		if (strSelectFrequency.isEmpty()) {
			int randumFrequnencyIndex = CommonMethods.getRandomInt(1, (autoReorderFrequencyList.size() - 1));
			String randomFrequencyName = autoReorderFrequencyList.get(randumFrequnencyIndex).getText();
			strSelectFrequency = randomFrequencyName;
		}
		for (int l = 1; l < autoReorderFrequencyList.size(); l++) {

			if (autoReorderFrequencyList.get(l).getText().equalsIgnoreCase(strSelectFrequency)) {
				Thread.sleep(1000);
				autoReorderFrequencyList.get(l).click();

				Reporter.log("'PDP Auto Reorder Model'=> Frequency Change to " + strSelectFrequency);

				break;
			}

		}

		ProductDetailsPage.click_CreateSubsription();
	}

	public static String selectKeyForMasterLockItem(String itemKeyList, boolean isTestCaseContainExistingKey)
			throws ParseException, Throwable, InterruptedException {
		int loopCount = 1;
		String strPDPKeyNumber = "";
		boolean isLockerLockGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLockGrid"),
				10);

		while (!isLockerLockGridPresent && loopCount < 6) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);

			isLockerLockGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLockGrid"),
					10);

			loopCount++;
		}

		Assert.assertTrue(isLockerLockGridPresent, "PDP--> Locker lock grid present");

		ProductDetailsPage.click_LockerLockListBox();
		CommonMethods
				.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.LockerLocktypeList"),
						10);

		List<WebElement> LockerLockTypeList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.LockerLocktypeList")));
		int LockerLockTypeCout = LockerLockTypeList.size();
		for (int i = 0; i < LockerLockTypeCout; i++) {
			String strSelectedLockerLockOption = LockerLockTypeList.get(i).getText();
			System.out.println("strSelectedLockerLockOption--> " + strSelectedLockerLockOption);
			if (isTestCaseContainExistingKey && strSelectedLockerLockOption.equalsIgnoreCase("Existing")) {
				LockerLockTypeList.get(i).click();
				strPDPKeyNumber = String.valueOf(CommonMethods.getPlaneRandomNumber(6));
				ProductDetailsPage.enter_MasterLockKeyNumber(String.valueOf(strPDPKeyNumber));
				ProductDetailsPage.click_LockerLockUpdateSelection();
				break;
			} else if (!isTestCaseContainExistingKey && strSelectedLockerLockOption.equalsIgnoreCase("New")) {
				LockerLockTypeList.get(i).click();
				strPDPKeyNumber = strSelectedLockerLockOption;
				break;
			}
		}

		ProductDetailsPage.click_ProductDetailsAddToCartButton();
		SearchResultPage.click_ViewCartCheckOutButton();
		return strPDPKeyNumber;
	}

	public static void verifyBreadscrumNavigation(SoftAssert objSA) throws ParseException, InterruptedException {

		List<WebElement> Breadscrumlist = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.BreadscrumList")));
		int breadScrumCount = Breadscrumlist.size();

		for (int i = 0; i < breadScrumCount; i++) {
			Reporter.log("  ");
			Breadscrumlist = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.BreadscrumList")));
			String strOption = Breadscrumlist.get(i).getText();
			switch (i) {
			case 0:
				Reporter.log("Breadscrum --> Click on '" + strOption + "' option");
				Breadscrumlist.get(i).click();

				Reporter.log("<--- Verify user navigate to '" + strOption + "' page or not ---> ");

				objSA.assertTrue(HomePageAction.isHomePagePresent(), "PDP bread scrum --> click on '" + strOption
						+ "' --> User navigate to '" + strOption + "' page");
				getInstance().getDriver().navigate().back();
				Thread.sleep(1000);
				break;

			case 1:

				Reporter.log("Breadscrum --> Click on '" + strOption + "' option");
				Breadscrumlist.get(i).click();

				Reporter.log("<--- Verify user navigate to '" + strOption + "' Prime Category page or not ---> ");
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PageTitle"), 30);
				String strPageTitle = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("PageTitle")), "").getText();
				Reporter.log("<--- Page Title ---> " + strPageTitle);
				objSA.assertTrue(strPageTitle.equals(strOption), "PDP bread scrum --> click on '" + strOption
						+ "' --> User navigate to Prime '" + strOption + "' Category page");
				getInstance().getDriver().navigate().back();
				Thread.sleep(1000);
				break;
			case 2:

				Reporter.log("Breadscrum --> Click on '" + strOption + "' option");
				Breadscrumlist.get(i).click();

				Reporter.log("<--- Verify user navigate to '" + strOption + "' L1 Category page or not ---> ");
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PageTitle"), 30);
				strPageTitle = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("PageTitle")), "").getText();
				Reporter.log("<--- Page Title ---> " + strPageTitle);
				objSA.assertTrue(strPageTitle.equals(strOption), "PDP bread scrum --> click on '" + strOption
						+ "' --> User navigate to L1 '" + strOption + "' Category page");
				getInstance().getDriver().navigate().back();
				Thread.sleep(1000);
				break;
			case 3:
				Reporter.log("Breadscrum --> Click on '" + strOption + "' option");
				Breadscrumlist.get(i).click();

				Reporter.log("<--- Verify user navigate to '" + strOption + "' L2 Category page or not ---> ");
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PageTitle"), 30);
				strPageTitle = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("PageTitle")), "").getText();
				Reporter.log("<--- Page Title ---> " + strPageTitle);

				objSA.assertTrue(strPageTitle.equals(strOption), "PDP bread scrum --> click on '" + strOption
						+ "' --> User navigate to L2 '" + strOption + "' Category page");
				getInstance().getDriver().navigate().back();
				Thread.sleep(1000);
				break;

			case 4:
				Reporter.log("Breadscrum --> Click on '" + strOption + "' option");
				Breadscrumlist.get(i).click();

				Reporter.log("<--- Verify user navigate to '" + strOption + "' PLP ---> ");
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PageTitle"), 30);
				strPageTitle = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("PageTitle")), "").getText();
				Reporter.log("<--- Page Title ---> " + strPageTitle);

				objSA.assertTrue(strPageTitle.equals(strOption), "PDP bread scrum --> click on '" + strOption
						+ "' --> User navigate to '" + strOption + "' PLP");
				Thread.sleep(1000);
				break;

			}
		}

	}

	public static void IdentifyMultipleSections(int iTestCaseRow) throws Throwable {
		boolean isProductDescriptionSectionPresent = false;
		String QtyListBox = PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPageQtyListBox");
		String QtyPreElementItem = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPageQtyListBox.QtyElementPre");
		String QtyPostElementItem = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPageQtyListBox.QtyElementPost");
		int selectProdcutDetailsItemQty = 2;
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);
		List<WebElement> modelNumberList = null;
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}
		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");
			ViewCartAction.deleteAllItemsInShoppingCart();

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);
		Reporter.log("<----- Verify model number present or not --->");
		boolean isModelNumPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductKeyxpath"),
				20);
		objSA.assertTrue(isModelNumPresent, "Product model number present");
		String ProductModelNum = ProductDetailsPage.get_ItemKeyElement().getText();
		Reporter.log("Product model number --> " + ProductModelNum);

		boolean isMPNNumPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MPNNumber"), 1);
		if (isMPNNumPresent) {
			Reporter.log("<----- Verify MPN number present or not --->");
			Reporter.log("MPN number ---> " + ProductDetailsPage.get_MPNNumber().getText());
		}
		Reporter.log("<----- Change product quantity ---> verify product added to cart or not");
		boolean isProductQtyPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPageQtyListBox"), 20);
		objSA.assertTrue(isProductQtyPresent, "Product quantity present");
		String ProductQty = ProductDetailsPage.get_ItemQty().getText();
		Reporter.log("Product qty --> " + ProductQty);

		int intItemQty = Integer.valueOf(ProductQty);

		int[] intArrayExcludedNumbers = new int[] { intItemQty };

		System.out.println("Existing Selection Quantity value => " + intItemQty);

		selectProdcutDetailsItemQty = CommonMethods.getRandomWithExclusion(1, 10, intArrayExcludedNumbers);

		System.out.println("Quantity value to change => " + selectProdcutDetailsItemQty);

		ProductDetailsPage.Select_QuantityAtProdcutDetails(QtyListBox, QtyPreElementItem, QtyPostElementItem,
				String.valueOf(selectProdcutDetailsItemQty));

		Thread.sleep(1000);

		ProductDetailsPage.click_ProductDetailsAddToCartButton();

		int strMinicartProductQty = CommonMethods
				.getNumericValue(ProductDetailsPage.get_MiniCartProductQty().getText());
		Reporter.log("Mini cart --> Product qty --> " + strMinicartProductQty);
		objSA.assertTrue(strMinicartProductQty == selectProdcutDetailsItemQty,
				"PDP --> product quantity change and product added to cart");

		SearchResultPage.click_AddedCartContinueShoppingButton();

		Reporter.log("<----- Product description present or not ----->");

		boolean isThreeColViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage.ThreeColView"), 10);
		if (isThreeColViewPresent) {
			isProductDescriptionSectionPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProductDetailsPage.ThreeColView.ProductDescriptionSection"),
							5);
			if (!isProductDescriptionSectionPresent) {
				ProductDetailsPage.click_ProductDescription();
			}
			isProductDescriptionSectionPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Products.ProductDetailsPage.ThreeColView.ProductDescriptionSection"),
							5);

		} else {
			isProductDescriptionSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.ProductDescriptionTab"),
					20);
			if (!(Boolean.valueOf(CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ProductDescriptionTab")),
					"aria-selected")))) {
				ProductDetailsPage.click_ProductDescription();
			}

		}
		Reporter.log("Is 'product description'  present ---> " + isProductDescriptionSectionPresent);
		objSA.assertTrue(isProductDescriptionSectionPresent, "PDP --> 'Product description' section present");

		Reporter.log("<----- Product specifications present or not --->");
		boolean isSpecificationsSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationsTab"), 2);
		if (!(Boolean.valueOf(CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationsTab")),
				"aria-selected")))) {
			ProductDetailsPage.click_SpecificationsTab();
		}
		Reporter.log("Is 'Product specifications'  present ---> " + isSpecificationsSectionPresent);
		objSA.assertTrue(isSpecificationsSectionPresent, "PDP --> 'Specifications' section present");

		Reporter.log("<----- Verify 'frequently purchased together'Section present or not --->");
		boolean isFrequentlyPurchasedTogetherSectionPresent = CommonMethods.waitTillElementIsVisible(
				getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.FrequentlyPurchasedTogetherTab"),
				5);
		if (isFrequentlyPurchasedTogetherSectionPresent) {
			if (!(Boolean
					.valueOf(CommonMethods.getAttributeValue(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.FrequentlyPurchasedTogetherTab")),
							"aria-selected")))) {
				ProductDetailsPage.click_FrequentlyPurchasedTogether();

			}
			Thread.sleep(2000);
			modelNumberList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CarousleModelNumber")));
			for (WebElement element : modelNumberList) {
				if (element.isDisplayed()) {
					Reporter.log("Carousle product model number ---> " + element.getText());
				}
			}
			objSA.assertTrue(isFrequentlyPurchasedTogetherSectionPresent,
					"PDP --> 'Frequently purchased together' section present");
		}
		Reporter.log("<----- Verify 'Related products and accessories'Section present or not --->");

		boolean isRelatedProductsAndAccessoriesSectionPresent = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.RelatedProductsAndAccessoriesTab"), 5);
		if (isRelatedProductsAndAccessoriesSectionPresent) {
			modelNumberList.clear();
			if (!(Boolean
					.valueOf(CommonMethods.getAttributeValue(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("ProductDetailsPage.RelatedProductsAndAccessoriesTab")),
							"aria-selected")))) {
				ProductDetailsPage.click_RelatedProductsAndAccessories();
				Thread.sleep(2000);
				modelNumberList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CarousleModelNumber")));

				for (WebElement element : modelNumberList) {
					if (element.isDisplayed()) {
						Reporter.log("Carousle product model number ---> " + element.getText());
					}
				}
			}
			objSA.assertTrue(isRelatedProductsAndAccessoriesSectionPresent,
					"PDP --> 'Related Products And Accessories' section present");
		}

		Reporter.log("<----- Verify 'Reviews'Section present or not --->");
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ReviewsTab")));
		boolean isReviewsSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.ReviewsTab"), 20);
		if (!(Boolean.valueOf(CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ReviewsTab")),
				"aria-selected")))) {
			ProductDetailsPage.click_Reviews();

		}
		Reporter.log("Is 'Reviews'  present ---> " + isReviewsSectionPresent);
		objSA.assertTrue(isReviewsSectionPresent, "PDP --> 'Reviews' section present");
		Reporter.log("<----- Verify 'Questions and Answers'Section present or not --->");
		boolean isQuestionsAndAnswersSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.QuestionAndAnswersTab"), 5);
		if (!(Boolean.valueOf(CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.QuestionAndAnswersTab")),
				"aria-selected")))) {
			ProductDetailsPage.click_QuestionsAndAnswers();
			boolean isAskQuestionButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("ProductDetailsPage.QuestionAndAnswersTab.AskAQuestionButton"),
					15);
			Reporter.log("Is 'ask question' button present ---> " + isAskQuestionButtonPresent);
			objSA.assertTrue(isQuestionsAndAnswersSectionPresent,
					"PDP --> click --> 'Questions And Answers'--> 'Ask question' button present");

		}
		objSA.assertTrue(isQuestionsAndAnswersSectionPresent, "PDP --> 'Questions And Answers' section present");

		objSA.assertAll();
	}

	public static void interactSpecSheetTab(int iTestCaseRow) throws Throwable {
		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
			String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);
			String actionFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ActionFlag);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
				itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
				itemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
				itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
				itemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
				itemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

			}

			boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			if (!isUserWithoutLogin) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				System.out.println(" The Browser launched & SignIn");
				Reporter.log(" The Browser launched & SignIn");

			} else {
				System.out.println(" The Browser launched ");
				Reporter.log(" The Browser launched ");

			}

			SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKey, 1, 1);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			switch (actionFlag) {
			case "Print":

				ProductDetailsPage.click_MenuBarSpecSheetTab();
				ProductDetailsPage.click_SpecSheetPrint();
				Thread.sleep(8000);
				CommonMethods.handlingJavascriptPrintWindow();

				break;

			case "Download":
				// for future use
				break;
			}

		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}

	}

	public static void customizeProductAddOnAddTocart(int iTestCaseRow) throws Throwable {
		try {
			Map<String, String> ProductKeyWithQtyMap = new HashMap<String, String>();
			int modelAttributeIndex = 0;
			int randomRowIndex = 1;
			int tableRowCount = 1;

			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

			String strSelectedRandomQty = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

			}

			boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			if (!isUserWithoutLogin) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				System.out.println(" The Browser launched & SignIn");
				Reporter.log(" The Browser launched & SignIn");
				ViewCartAction.deleteAllItemsInShoppingCart();

			} else {
				System.out.println(" The Browser launched ");
				Reporter.log(" The Browser launched ");

			}

			SearchResultAction.navigateToPDPageByDynamicSearchItems(itemKeyList, 1, 1);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();
			strProductKey = strProductKey.substring((strProductKey.indexOf(":") + 1)).trim();
			ProductDetailsPage.click_ProductDetailsAddToCartButton();
			Thread.sleep(3000);
			String strDefaultProductQty = ProductDetailsPage.get_CustomizeItemQtyField().getText();
			Reporter.log("Customize product --> Product qty ---> " + strDefaultProductQty);

			ProductDetailsPage.get_CustomizeItemQtyField().click();
			Thread.sleep(2000);
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CustomizeItemPage.MainProductQtyList"), 10);

			List<WebElement> qtyList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CustomizeItemPage.MainProductQtyList")));

			int randomQtyIndex = CommonMethods.getRandomInt(Integer.parseInt(strDefaultProductQty),
					(qtyList.size() - 1));

			strSelectedRandomQty = qtyList.get(randomQtyIndex).getText();
			System.out.println("strSelectedRandomQty--> " + strSelectedRandomQty);
			qtyList.get(randomQtyIndex).click();

			if (strSelectedRandomQty.contains("+")) {

				int enteredRandomQty = CommonMethods
						.getRandomInt((CommonMethods.getNumericValue(strSelectedRandomQty) + 1), 100);
				ProductDetailsPage.get_CustomizeItemQtyField().click();
				ProductDetailsPage.get_CustomizeItemQtyField().sendKeys(Keys.BACK_SPACE);
				ProductDetailsPage.get_CustomizeItemQtyField().sendKeys(Keys.BACK_SPACE);
				ProductDetailsPage.get_CustomizeItemQtyField().sendKeys(String.valueOf(enteredRandomQty));
				strSelectedRandomQty = ProductDetailsPage.get_CustomizeItemQtyField().getAttribute("value");

			}
			ProductKeyWithQtyMap.put(strProductKey, strSelectedRandomQty);

			List<WebElement> AddOnList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnList")));
			int addOnCount = AddOnList.size();
			for (int i = 1; i <= addOnCount; i++) {
				WebElement addOnElement = AddOnList.get((i - 1));
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), addOnElement);
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), addOnElement);
				String strAddOnName = addOnElement.getText();

				addOnElement.click();

				Reporter.log("Add product from '" + strAddOnName + "' group table");
				Thread.sleep(2000);
				String strTableXpath = PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnTable");
				String strTableHeaderXpath = strTableXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnTableHeader.AttributeList");
				if (i == 1) {
					List<WebElement> TableHeaderAttributeList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(strTableHeaderXpath));
					int attributeCount = TableHeaderAttributeList.size();
					for (int j = 0; j < attributeCount; j++) {
						String strTableHeaderAttribute = TableHeaderAttributeList.get(j).getText();
						if (strTableHeaderAttribute.equalsIgnoreCase("Model")) {
							modelAttributeIndex = (j + 1);
							break;
						}
					}
				}

				String strTableRowXpath = strTableXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnTable.Row");

				List<WebElement> TableRowList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strTableRowXpath));
				tableRowCount = TableRowList.size();
				if (tableRowCount != 1) {
					randomRowIndex = CommonMethods.getRandomInt(1, tableRowCount);
				}
				strTableRowXpath = strTableRowXpath + "[" + randomRowIndex + "]";

				boolean isAddButtonEnabled = ProductDetailsPage.get_CustomizeItemAddOnsAdd(strTableRowXpath)
						.isEnabled();
				if (isAddButtonEnabled) {
					String strAddOnModelNum = ProductDetailsPage
							.get_CustomizeItemAddOnsModelNum(strTableRowXpath, modelAttributeIndex).getText();
					Reporter.log("Customize product --> 'Add on' Product model number ---> " + strAddOnModelNum);
					strDefaultProductQty = ProductDetailsPage.get_CustomizeItemAddOnsQtyField(strTableRowXpath)
							.getText();
					Reporter.log("Customize product --> 'Add on' Product default qty ---> " + strDefaultProductQty);
					Thread.sleep(1000);
					ProductDetailsPage.get_CustomizeItemAddOnsQtyField(strTableRowXpath).click();
					Thread.sleep(2000);
					CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
							+ PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnTable.Row.QtyList"), 10);

					qtyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnTable.Row.QtyList")));

					randomQtyIndex = CommonMethods.getRandomInt(Integer.parseInt(strDefaultProductQty),
							(qtyList.size() - 1));

					strSelectedRandomQty = qtyList.get(randomQtyIndex).getText();

					qtyList.get(randomQtyIndex).click();

					if (strSelectedRandomQty.contains("+")) {

						int enteredRandomQty = CommonMethods
								.getRandomInt((CommonMethods.getNumericValue(strSelectedRandomQty) + 1), 100);
						ProductDetailsPage.get_CustomizeItemAddOnsQtyField(strTableRowXpath).click();
						ProductDetailsPage.get_CustomizeItemAddOnsQtyField(strTableRowXpath).sendKeys(Keys.BACK_SPACE);
						ProductDetailsPage.get_CustomizeItemAddOnsQtyField(strTableRowXpath).sendKeys(Keys.BACK_SPACE);
						ProductDetailsPage.get_CustomizeItemAddOnsQtyField(strTableRowXpath)
								.sendKeys(String.valueOf(enteredRandomQty));
						strSelectedRandomQty = ProductDetailsPage.get_CustomizeItemAddOnsQtyField(strTableRowXpath)
								.getAttribute("value");

					}
					System.out.println("strSelectedRandomQty--> " + strSelectedRandomQty);
					Reporter.log(
							"Customize product --> 'Add on' Product selected random qty ---> " + strSelectedRandomQty);

					ProductKeyWithQtyMap.put(strAddOnModelNum, strSelectedRandomQty);
					ProductDetailsPage.get_CustomizeItemAddOnsAdd(strTableRowXpath).click();

					randomRowIndex = 1;
					Thread.sleep(3000);
				}

			}

			System.out.println("Map---> " + ProductKeyWithQtyMap);
			SearchResultPage.click_ViewCartCheckOutButton();
			Reporter.log("");
			Reporter.log("<--- Verify 'Customize product add ons' added to cart or not --->");
			ViewCartAction.verifyItemPresentAtShoopingCart(ProductKeyWithQtyMap);
			Reporter.log("");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void verifyProductImageCarousel(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();
		int loopCount = 0;
		int callForPricingProductCount = 0;
		boolean isCallForPricingItemPresent = true;
		String strPaymentType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_PaymentType);
		// String strAddressType = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantProductDetailsPage_N24.Col_AddressType);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_CompanyName);
		String strAddress1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Address1);
		String strAddress2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Extension);
		// String strCardNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantProductDetailsPage_N24.Col_CardNumber);
		String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_CardHolderName);
		String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Month);
		String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Year);
		String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_CVC);

		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_Zipcode_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Zipcode_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Zipcode_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Zipcode_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Zipcode_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductDetailsPage_N24.Col_Zipcode_PROD_CANADA);

		}
		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		if (isTestCaseContainCheckOut) {
			Reporter.log("Adding item into cart and Clicking on CheckOut Button");
			while (isCallForPricingItemPresent && callForPricingProductCount <= 5) {
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKeyList, 1, 1);
				String pdpItemPrice = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice")),
						"PdpItemPrice").getText().toLowerCase();
				isCallForPricingItemPresent = pdpItemPrice.contains(
						PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingText"));
				callForPricingProductCount++;
			}
			verifyImageGalleryCarousel(objSA);

			updateProductQty();

			Thread.sleep(1000);

			ProductDetailsPage.click_ProductDetailsAddToCartButton();
			SearchResultPage.click_ViewCartCheckOutButton();
			ViewCartPage.click_ViewShoppingCartCheckOutButton();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

		} else {
			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			ViewCartAction.deleteAllItemsInShoppingCart();

			//SearchResultAction.navigateToPDPageByDynamicSearchItems(strItemKeyList, 1, 1);
			
			while (isCallForPricingItemPresent && callForPricingProductCount <= 5) {
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKeyList, 1, 1);
				String pdpItemPrice = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice")),
						"PdpItemPrice").getText().toLowerCase();
				isCallForPricingItemPresent = pdpItemPrice.contains(
						PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingText"));
				callForPricingProductCount++;
			}

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			verifyImageGalleryCarousel(objSA);

			updateProductQty();

			Thread.sleep(1000);

			ProductDetailsPage.click_ProductDetailsAddToCartButton();
			SearchResultPage.click_ViewCartCheckOutButton();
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
		Reporter.log("");
		boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
				5);
		if (isNewAddressFirstNameTxtBoxVisible) {
			Reporter.log("<-- 'Complete order page' no address present--> first Add address -->");

			CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, strFirstName, strLastName, strCompanyName,
					strAddress1, strAddress2, strZipcode, strPhoneNumber, strExtension, false, true, true);
		}
		Reporter.log("");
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

			CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, strPaymentType,
					inputRandomCardNoWithType, strCardHolderName, strAddress1, strAddress2, strCVC, strMonth, strYear,
					strZipcode);
		} else if (!isAddCardSectionExist && !isMainCVCExist) {
			CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
			CompleteOrderAction.AddCreditCard_NS24V1(iTestCaseRow, true, true, true, strPaymentType,
					inputRandomCardNoWithType, strCardHolderName, strAddress1, strAddress2, strCVC, strMonth, strYear,
					strZipcode);
		}

		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.verifyStandardShippingOptionsPresent();
		CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
		objSA.assertAll();
	}

	public static int updateProductQty() throws Throwable {
		Reporter.log("<----- Update product qty ----->");
		String QtyListBox = PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPageQtyListBox");
		String QtyPreElementItem = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPageQtyListBox.QtyElementPre");
		String QtyPostElementItem = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPageQtyListBox.QtyElementPost");
		int selectProdcutDetailsItemQty;
		int[] intArrayExcludedNumbers;
		int intItemQty;
		String strItemQty;
		strItemQty = ProductDetailsPage.get_ItemQty().getText();
		intItemQty = Integer.valueOf(strItemQty);

		intArrayExcludedNumbers = new int[] { intItemQty };

		System.out.println("Existing Selection Quantity value => " + intItemQty);

		selectProdcutDetailsItemQty = CommonMethods.getRandomWithExclusion(1, 10, intArrayExcludedNumbers);

		System.out.println("Quantity value to change => " + selectProdcutDetailsItemQty);

		ProductDetailsPage.Select_QuantityAtProdcutDetails(QtyListBox, QtyPreElementItem, QtyPostElementItem,
				String.valueOf(selectProdcutDetailsItemQty));
		return selectProdcutDetailsItemQty;
	}

	public static void verifyImageGalleryCarousel(SoftAssert objSA) throws ParseException, Throwable {

		String strImageGalleryCarousel = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.ImageGalleryCarousel");
		String strImageGalleryCarouselLeftArrow = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.ImageGalleryCarousel.LeftArrow");
		String strImageGalleryCarouselRightArrow = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.ImageGalleryCarousel.RightArrow");
		String strImageGalleryCarouselUpArrow = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.ImageGalleryCarousel.UpArrow");
		String strImageGalleryCarouselDownArrow = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.ImageGalleryCarousel.DownArrow");
		String strImageGalleryCarouselVisibleImages = strImageGalleryCarousel + PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.ImageGalleryCarousel.VisibleImagesList");
		String strLeftOrUpArrowxpath = "";
		String strRightOrDownArrowxpath = "";

		int imagePlayBtnClickCount = 0;
		int loopCountRightOrDownArrowClick = 0;
		int loopCountLeftOrUpArrowClick = 0;
		int visibleImageCount = 0;
		boolean isLeftorUpArrowVisible = false;
		boolean isRightOrDownArrowVisible = false;
		List<WebElement> visibleImageList = null;

		Reporter.log("<---- Verify master image --> magnified image displayed or not --->");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ImageGalleryCarousel"),
				20);
		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterImage.MagnifyIcon"),
				2)) {
			CommonMethods.hoverElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterImage")),
					"Master Image");
			boolean isMagnifiedImagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.MasterImage.MagnifiedImage"),
					2);
			Reporter.log("<----Is magnified image displayed --> " + isMagnifiedImagePresent);
			objSA.assertTrue(isMagnifiedImagePresent, "Hover on master image --> magnified image displayed");
		}
		strLeftOrUpArrowxpath = strImageGalleryCarouselUpArrow;
		strRightOrDownArrowxpath = strImageGalleryCarouselDownArrow;
		boolean isHorzontalImageGalleryCarouslePresent = CommonMethods.waitTillElementIsVisible(
				getInstance().getDriver(), "xpath==" + strImageGalleryCarousel + strImageGalleryCarouselRightArrow, 1);

		if (isHorzontalImageGalleryCarouslePresent) {
			Reporter.log("<--- Horizontal image carousel present ---> ");
			strLeftOrUpArrowxpath = strImageGalleryCarouselLeftArrow;
			strRightOrDownArrowxpath = strImageGalleryCarouselRightArrow;

		}
		Reporter.log("");
		isRightOrDownArrowVisible = true;
		Reporter.log("<--- Verify  'image carousel' navigation ---> ");
		while (isRightOrDownArrowVisible && loopCountRightOrDownArrowClick <= 10) {
			Reporter.log("");
			Reporter.log("While Forward or Downword navigation Right or Down arrow available for click");
			visibleImageList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strImageGalleryCarouselVisibleImages));
			visibleImageCount = visibleImageList.size();
			Reporter.log("Visible image count ---> " + visibleImageCount);
			for (int i = 1; i <= visibleImageCount; i++) {
				String strImageGalleryCarouselVisibleImagePlayIcon = strImageGalleryCarouselVisibleImages + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty(
								"Products.ProducutDetailsPage.ImageGalleryCarousel.ImageContainPlayButton");
				boolean isImageContainsPlayButton = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strImageGalleryCarouselVisibleImagePlayIcon, 1);
				if (isImageContainsPlayButton && imagePlayBtnClickCount < 1) {
					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(strImageGalleryCarouselVisibleImagePlayIcon), "ImagePlayButton");
					CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "PDPImageGallery");
					boolean isVideoThumbnailPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.ImageGalleryCarousel.ImageGallerySection.VideoThumnail"),
							1);
					objSA.assertTrue(isVideoThumbnailPresent,
							"Image caresoule --> click on image contains play button --> Image gallery --> video section displayed.");
					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.ImageGalleryCarousel.VideoSectionCloseIcon")),
							"ImageGalleryCloseIcon");
					imagePlayBtnClickCount++;
				}

			}

			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strRightOrDownArrowxpath),
					"RightorDownArrow");
			boolean isRightOrDownArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath(strRightOrDownArrowxpath));
			if (isRightOrDownArrowExist == false) {
				isRightOrDownArrowVisible = false;
				isLeftorUpArrowVisible = true;
			}
			loopCountRightOrDownArrowClick++;
			Reporter.log("");
		}

		if (imagePlayBtnClickCount == 0) {
			Reporter.log("<---- Image carousle --> doesn't contains image having video ------>");
		}

		while (isLeftorUpArrowVisible && loopCountLeftOrUpArrowClick <= 10) {
			Reporter.log("");
			Reporter.log("While Reverse or Upword  navigation Left or Up arrow available for click");

			visibleImageList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strImageGalleryCarouselVisibleImages));
			visibleImageCount = visibleImageList.size();
			Reporter.log("Visible image count ---> " + visibleImageCount);

			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strLeftOrUpArrowxpath), "LeftorUpArrow");
			boolean isLeftOrUpArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath(strLeftOrUpArrowxpath));
			if (isLeftOrUpArrowExist == false) {
				isLeftorUpArrowVisible = false;
			}
			loopCountLeftOrUpArrowClick++;
			Reporter.log("");
		}

		if (loopCountRightOrDownArrowClick == 10 || loopCountLeftOrUpArrowClick == 10) {
			Assert.assertTrue(false, "Image carousel arrow click works fine.");
		}
	}

	public static void VerifyBestDiscountMsg_WithAdvantageAccounts(int iTestCaseRow) throws Throwable {
		String SearchElement = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		SoftAssert objSA = new SoftAssert();

		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_USA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		if (!itemKeyList.isEmpty())
			arraySearchElements = itemKeyList.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice"), 10);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice")));
			String pdpItemPrice = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Products.ProducutDetailsPage.CallForPricingItem.ItemPrice")),
					"PdpItemPrice").getText().toLowerCase();
			boolean isCallForPricingItemPresent = pdpItemPrice.contains(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingText"));

			if (!isCallForPricingItemPresent) {
				objSA.assertTrue(isCallForPricingItemPresent,
						"PDP-> call for pricing text present itemKey-> " + SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"CallForPricingTestCase" + SearchElement);
			}
			boolean isAddToCartButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"), 5);
			objSA.assertFalse(isAddToCartButtonPresent,
					"PDP-> Call for pricing itemkey -> " + SearchElement + " Add to cart button present");
			ProductDetailsPage.click_MenuBarShareTab();

			if (ConstantMain.Is_CA_Locale) {
				CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
			}
			ProductDetailsPage.click_EmailSpecifications();

			String strEmailProductPrice = ProductDetailsPage.get_EmailProductPriceElement().getText().toLowerCase();

			isCallForPricingItemPresent = strEmailProductPrice.contains(
					PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.CallForPricingText"));
			if (!isCallForPricingItemPresent) {
				objSA.assertTrue(isCallForPricingItemPresent,
						"PDP-> share -> Email specification model-> call for pricing text present itemKey-> "
								+ SearchElement);
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
						"CallForPricingTestCase" + SearchElement);
			}

			ProductDetailsPage.click_CrossIcon();
		}

		objSA.assertAll();

	}

	public static void verifyReadReturnPolicyLink(int iTestCaseRow) throws Throwable {

		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_TestCaseName);
		String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_EmailId_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_Password_PROD_USA);
		String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_USA);

		try {
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductDetailsPage_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductDetailsPage_N24.Col_ItemKeys_PROD_CANADA);

			}

			boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			if (!isUserWithoutLogin) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
				System.out.println(" The Browser launched & SignIn");
				Reporter.log(" The Browser launched & SignIn");

			} else {
				System.out.println(" The Browser launched ");
				Reporter.log(" The Browser launched ");

			}
			String parentWindow = getInstance().getDriver().getWindowHandle();

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKeyList, 1, 1);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			ProductDetailsPage.click_ReadReturnPolicyLink();
			Thread.sleep(3000);
			Set<String> WindowList = getInstance().getDriver().getWindowHandles();

			for (String window : WindowList) {
				if (!(window.equalsIgnoreCase(parentWindow))) {
					getInstance().getDriver().switchTo().window(window);
					boolean isReturnPolicyPagePresent = CommonMethods.waitTillElementIsVisible(
							getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("ReturnPolicyBreadscrum"), 10);
					String strReturnPageTitle = getInstance().getDriver().getTitle();
					Reporter.log("'Return policy' page title --> " + strReturnPageTitle);
					System.out.println("strReturnPageTitle --> " + strReturnPageTitle);
					boolean isReturnPageTitleMatch = strReturnPageTitle
							.contains(PropertyLoader.getInstance().getProperty("ReturnPageTitle"));
					System.out.println("isReturnPageTitleMatch --> " + isReturnPageTitleMatch);
					Assert.assertTrue(isReturnPolicyPagePresent && isReturnPageTitleMatch,
							"PDP --> Click 'Read return policy' link --> User navigate to 'Returns policy' page.");

				}
			}
		} catch (Exception e) {
			System.out.println("Faliure cause --> " + e.getMessage());
		}
	}

	public static void verifyBestDiscountAppliedValidationMsg(SoftAssert objSA) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PDP_PurchaseInformation_Lable"), 20);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PDP_PurchaseInformation_Lable")));

		boolean isPDP_Advantage_PriceLableExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PDP_Advantage_PriceLable"), 10);

		boolean isPDP_BestDiscountAppliedMsgExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProducutDetailsPage.BestPriceValidationMessage"),
				5);

		objSA.assertFalse(isPDP_Advantage_PriceLableExist && isPDP_BestDiscountAppliedMsgExist,
				"PDP --> Advantage rewards label and 'Best price applied' msg present simultaneously.");

		if (isPDP_BestDiscountAppliedMsgExist) {
			String strBestPriceValidationMsg = ProductDetailsPage.get_BestDiscountAppliedMsg().getText();
			Reporter.log("Best price validation message --> " + strBestPriceValidationMsg);
			// subTCList.add("PDP --> 'Best price applied' validation
			// msg present status => "
			// + isPDP_BestDiscountAppliedMsgExist);
			objSA.assertTrue(isPDP_BestDiscountAppliedMsgExist, "PDP --> 'Best price applied' validation msg present");
		}
	}

	public static Multimap<String, String> VerifyPDPPriceDetails_staking() throws Throwable {

		SetMultimap<String, String> selectedPDPValueList = HashMultimap.create();
		// ArrayList<String> selectedPDPValueList = new ArrayList<String>();
		// productDetailsAction.getDifferantDiscountPricesFromPDP(discountPrice,
		// discountTypeArray[i], itemKey);
		String text = "Save $3.52 (24%)";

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
		String strDiscountedAmount = "";
		if (matcher.find()) {
			strDiscountedAmount = matcher.group(1);
		}

		// Extract the percentage
		pattern = Pattern.compile(percentPattern);
		matcher = pattern.matcher(text);
		String strPDPDiscountedPercent = "";
		if (matcher.find()) {
			strPDPDiscountedPercent = matcher.group(1);
		}

		double dblDiscountedAmount = CommonMethods.getNumericDollerAmount(strDiscountedAmount);

		// Output the results
		System.out.println("Dollar Amount: $" + dblDiscountedAmount);
		System.out.println("strPDPDiscountedPercent: " + strPDPDiscountedPercent + "%");

		String strPDPSpecialPriceText = ProductDetailsPage.get_SpecialPriceText().getText().trim();
		System.out.println("strPDPSpecialPriceText: " + strPDPSpecialPriceText);

		String strPDPFinalDiscountedPrice = ProductDetailsPage.get_FinalDiscountedPrice().getText();
		System.out.println("strPDPFinalDiscountedPrice: " + strPDPFinalDiscountedPrice);

		String strPDPOriginalOldPrice = ProductDetailsPage.get_OlddPrice().getText();
		System.out.println("strPDPOriginalOldPrice: " + strPDPOriginalOldPrice);

		String strPDPProductQty = ProductDetailsPage.get_ItemQty().getText();
		System.out.println("strPDPProductQty: " + strPDPProductQty);

		System.out.println("\n strPDPSpecialPriceText=> " + strPDPSpecialPriceText + "\n strPDPDiscountedPercent=> "
				+ strPDPDiscountedPercent + "\n strPDPOriginalOldPrice=> " + strPDPOriginalOldPrice
				+ "\n strPDPProductQty=> " + strPDPProductQty + " \n strPDPFinalDiscountedPrice=> "
				+ strPDPFinalDiscountedPrice);

		// ProductDetailsPage.click_ProductDetailsAddToCartButton();
		// Thread.sleep(2000);
		// // SearchResultPage.click_AddedCartContinueShoppingButton();
		//
		// SearchResultPage.click_ViewCartCheckOutButton();

		// Here need to verify items Details with shopping Cart values First
		// with Clearance Discount and later on Promotional Discount. Which
		// ever discount is Better it should apply it on Original amount of
		// items.

		// ViewCartAction.verifyPromoCode("Automation30");

		selectedPDPValueList.put("strPDPSpecialPriceText", strPDPSpecialPriceText);
		// selectedPDPValueList.put("strPROMOCode", strPROMOCode);
		selectedPDPValueList.put("strPDPDiscountedPercent", strPDPDiscountedPercent);
		selectedPDPValueList.put("strDiscountedAmount", strDiscountedAmount);
		selectedPDPValueList.put("strPDPOriginalOldPrice", strPDPOriginalOldPrice);
		selectedPDPValueList.put("strPDPProductQty", strPDPProductQty);
		selectedPDPValueList.put("strPDPFinalDiscountedPrice", strPDPFinalDiscountedPrice);

		if (strPDPSpecialPriceText.equalsIgnoreCase("YOUR PRICE")) {
			strPDPSpecialPriceText = PropertyLoader.getInstance().getProperty("ContractualText");
		}
		// strPDPSpecialPriceText =
		// CommonMethods.capitalizeFirstLetterOfEachWord(strPDPSpecialPriceText);
		selectedPDPValueList.put(strPDPSpecialPriceText.toLowerCase(), strDiscountedAmount);
		// ViewCartAction.verifyPromoCodeAndClearance_Stacking(isPROMOCODE_Discount_Greater,
		// strPDPSpecialPriceText,
		// strPROMOCode, strPDPDiscountedPercent, strDiscountedAmount,
		// strPDPOriginalOldPrice, strPDPProductQty,
		// strPDPFinalDiscountedPrice);

		// =================================

		// String strPDPSpecialPriceText, String strPROMOCCODE_FLAG,String
		// strPROMOCode,strPDPDiscountedPercent
		// String strDiscountedAmount, String strPDPOriginalOldPrice, String
		// strPDPProductQty,String strPDPFinalDiscountedPrice

		System.out.println("selectedPDPValueList --> " + selectedPDPValueList);
		// Reporter.log("Login to Site...");
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		return selectedPDPValueList;

	}

	public static void VerifyPDPPriceDetails_staking(SetMultimap<String, String> selectedPDPValueList)
			throws Throwable {

		// SetMultimap<String, String> selectedPDPValueList =
		// HashMultimap.create();

		String text = "Save $3.52 (24%)";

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
		String strDiscountedAmount = "";
		if (matcher.find()) {
			strDiscountedAmount = matcher.group(1);
		}

		// Extract the percentage
		pattern = Pattern.compile(percentPattern);
		matcher = pattern.matcher(text);
		String strPDPDiscountedPercent = "";
		if (matcher.find()) {
			strPDPDiscountedPercent = matcher.group(1);
		}

		double dblDiscountedAmount = CommonMethods.getNumericDollerAmount(strDiscountedAmount);

		// Output the results
		System.out.println("Dollar Amount: $" + dblDiscountedAmount);
		System.out.println("strPDPDiscountedPercent: " + strPDPDiscountedPercent + "%");

		String strPDPSpecialPriceText = ProductDetailsPage.get_SpecialPriceText().getText().trim();
		System.out.println("strPDPSpecialPriceText: " + strPDPSpecialPriceText);

		String strPDPFinalDiscountedPrice = ProductDetailsPage.get_FinalDiscountedPrice().getText();
		System.out.println("strPDPFinalDiscountedPrice: " + strPDPFinalDiscountedPrice);

		String strPDPOriginalOldPrice = ProductDetailsPage.get_OlddPrice().getText();
		System.out.println("strPDPOriginalOldPrice: " + strPDPOriginalOldPrice);

		String strPDPProductQty = ProductDetailsPage.get_ItemQty().getText();
		System.out.println("strPDPProductQty: " + strPDPProductQty);

		System.out.println("\n strPDPSpecialPriceText=> " + strPDPSpecialPriceText + "\n strPDPDiscountedPercent=> "
				+ strPDPDiscountedPercent + "\n strPDPOriginalOldPrice=> " + strPDPOriginalOldPrice
				+ "\n strPDPProductQty=> " + strPDPProductQty + " \n strPDPFinalDiscountedPrice=> "
				+ strPDPFinalDiscountedPrice);

		// ProductDetailsPage.click_ProductDetailsAddToCartButton();
		// Thread.sleep(2000);
		// // SearchResultPage.click_AddedCartContinueShoppingButton();
		//
		// SearchResultPage.click_ViewCartCheckOutButton();

		// Here need to verify items Details with shopping Cart values First
		// with Clearance Discount and later on Promotional Discount. Which
		// ever discount is Better it should apply it on Original amount of
		// items.

		// ViewCartAction.verifyPromoCode("Automation30");

		selectedPDPValueList.put("strPDPSpecialPriceText", strPDPSpecialPriceText);
		// selectedPDPValueList.put("strPROMOCode", strPROMOCode);
		selectedPDPValueList.put("strPDPDiscountedPercent", strPDPDiscountedPercent);
		selectedPDPValueList.put("strDiscountedAmount", strDiscountedAmount);
		selectedPDPValueList.put("strPDPOriginalOldPrice", strPDPOriginalOldPrice);
		selectedPDPValueList.put("strPDPProductQty", strPDPProductQty);
		selectedPDPValueList.put("strPDPFinalDiscountedPrice", strPDPFinalDiscountedPrice);

		if (strPDPSpecialPriceText.equalsIgnoreCase("YOUR PRICE")) {
			strPDPSpecialPriceText = PropertyLoader.getInstance().getProperty("ContractualText");
		} else if (strPDPSpecialPriceText.equalsIgnoreCase("CLEARANCE PRICE")) {
			strPDPSpecialPriceText = PropertyLoader.getInstance().getProperty("ClearanceText");
		}
		// strPDPSpecialPriceText =
		// CommonMethods.capitalizeFirstLetterOfEachWord(strPDPSpecialPriceText);
		selectedPDPValueList.put(strPDPSpecialPriceText.toLowerCase(), strDiscountedAmount);
		// ViewCartAction.verifyPromoCodeAndClearance_Stacking(isPROMOCODE_Discount_Greater,
		// strPDPSpecialPriceText,
		// strPROMOCode, strPDPDiscountedPercent, strDiscountedAmount,
		// strPDPOriginalOldPrice, strPDPProductQty,
		// strPDPFinalDiscountedPrice);

		// =================================

		// String strPDPSpecialPriceText, String strPROMOCCODE_FLAG,String
		// strPROMOCode,strPDPDiscountedPercent
		// String strDiscountedAmount, String strPDPOriginalOldPrice, String
		// strPDPProductQty,String strPDPFinalDiscountedPrice

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		// return selectedPDPValueList;

	}

}

class RGBColor {
	int red;
	int green;
	int blue;
	String name;

	public RGBColor(int red, int green, int blue, String name) {
		this.red = red;
		this.green = green;
		this.blue = blue;
		this.name = name;
	}
}

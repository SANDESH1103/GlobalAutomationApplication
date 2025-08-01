package com.systemax.selenium.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.google.common.collect.Multimap;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantQuoteCreation_N24;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.ForgetYourPasswordPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.page.OrderConformationPage;
import com.systemax.selenium.page.ProductDetailsPage;

import com.systemax.selenium.page.QuoteCheckoutPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.WebDrFactory;

public class QuoteCheckoutAction extends BaseClass{
	
	
	public  static void verifyStandardShippingOptionsAndCreateQuote(int iTestCaseRow) {
		SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

			}

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);

			String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);

			String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);
			String addressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String addressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
			String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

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
			}
			Thread.sleep(2000);

			Reporter.log("Verifying Address as " + addressType);
			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Quote checkout page' no address present--> first Add address -->");

				CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
						addressLine1, addressLine2, strZipCode, phoneNumber, extension, false, true, true);
			}
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			verifyStandardShippingOptions(objSA);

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

	public  static void verifyStandardShippingOptions(SoftAssert objSA) throws Throwable {
		Reporter.log(" ");
		List<WebElement> StandardShippingOptions = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("QuotePlacementPage.StandardShipping.ShippingOptionsList")));
		int standardShippingOptionsCount = StandardShippingOptions.size();

		for (int i = 1; i <= standardShippingOptionsCount; i++) {
			String strStandardShippingOptionXpath = PropertyLoader.getInstance()
					.getProperty("QuotePlacementPage.StandardShipping.ShippingOptionsList") + "[" + i + "]";
			CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
					By.xpath(strStandardShippingOptionXpath));
			QuoteCheckoutPage.click_StandardShippingRadioButton(i);
			Thread.sleep(2000);
			String strStandardShippingName = QuoteCheckoutPage.get_StandardShippingName(i).getText();
			strStandardShippingName = strStandardShippingName.replaceAll("[^A-Z^a-z]", "").trim();
			Reporter.log("Selected standard shipping name --> '" + strStandardShippingName + "'");
			String strStandardShippingCharge = QuoteCheckoutPage.get_StandardShippingPrice(i).getText();
			double StandardShippingCharge = CommonMethods.getNumericDollerAmount(strStandardShippingCharge);
			String strQuoteSummeryShippingCharge = QuoteCheckoutPage.get_QuoteSummeryShipping().getText();
			double QuoteSummeryShippingCharge = CommonMethods.getNumericDollerAmount(strQuoteSummeryShippingCharge);
			objSA.assertTrue(StandardShippingCharge == QuoteSummeryShippingCharge,
					"Standard shipping charges --> 'Standard shipping' section --> " + StandardShippingCharge
							+ "'Quote sumery' --> " + QuoteSummeryShippingCharge);

			Reporter.log("'Quote placement page'=>'Quote summery'=>");
			String strSummeryTotal = QuoteCheckoutPage.get_QuoteSummeryItemTotal().getText();
			Reporter.log("'Item total'at web=> " + strSummeryTotal);
			System.out.println("'Item total'at web=> " + strSummeryTotal);
			String strSummerySubTotal = QuoteCheckoutPage.get_QuoteSummerySubtotal().getText();
			Reporter.log("'subtotal'at web=> " + strSummerySubTotal);
			System.out.println("'subtotal'at web=> " + strSummerySubTotal);
			String strSummeryShipping = QuoteCheckoutPage.get_QuoteSummeryShipping().getText();
			Reporter.log("'shipping'at web=> " + strSummeryShipping);
			System.out.println("'shipping'at web=> " + strSummeryShipping);
			String strSummeryTotalbfrTax = QuoteCheckoutPage.get_QuoteSummeryTotalbfreTax().getText();
			Reporter.log("'Total before tax'at web=> " + strSummeryTotalbfrTax);
			System.out.println("'Total before tax'at web=> " + strSummeryTotalbfrTax);
			String strEstimatedTax = QuoteCheckoutPage.get_QuoteSummeryEstimatedTax().getText();
			Reporter.log("'Estimated tax'at web=> " + strEstimatedTax);
			System.out.println("'Estimated tax'at web=> " + strEstimatedTax);
			String strTotal = QuoteCheckoutPage.get_QuoteSummeryTotal().getText();
			Reporter.log("'Total'at web=> " + strTotal);
			System.out.println("'Total'at web=> " + strTotal);
			Reporter.log(" ");
		}

	}

	public  static void quoteCreationToOrderSubtotalGreterThanPerticulerAmt_N24(int iTestCaseRow) throws Throwable {

		ArrayList<String> orderNumberList = new ArrayList<String>();

		try {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);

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
				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);

			} else {
				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strPassword);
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
					strCompanyName, strAddressLine1, strAddressLine2, strZipCode, strPhoneNumber, strExtension, "",
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");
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

			Reporter.log("Verifying Payment Methods for " + paymentType);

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
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipCode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
			Reporter.log("<-- Verify cart id section .... --->");
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("QuoteToOrderCheckoutPage.CartIdSection"), 15);

			String strCartId = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteToOrderCheckoutPage.CartIdSection.CartId")),
					"CartId").getText();
			Reporter.log("Cart id section --> Cart id --> " + strCartId);
			String strContactNumber = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteToOrderCheckoutPage.CartIdSection.MobileNum")),
							"ContactNumber")
					.getText();
			Reporter.log("Cart id section --> Contact number --> " + strContactNumber);
			CommonMethods
					.hoverElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("QuoteToOrderCheckoutPage.CartIdSection.ToolTipIcon")),
							"CartIdToolTipIcon");
			String strToolTipMsg = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("QuoteToOrderCheckoutPage.CartIdSection.ToolTipIcon.ToolTipMsg")),
					"ToolTipMsg").getText();
			Reporter.log("Cart id section --> Tool tip message --> " + strToolTipMsg);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			Reporter.log(" ");
			OrderConformationPage.enter_MobileNumberTf(strPhoneNumber);
			OrderConformationPage.click_MobileNumberSend();
			String strUpdatedSendValidationMsg = OrderConformationPage.get_UpdatesConformationMsg().getText();
			Reporter.log("Order conformation page --> Enter mobile number --> Validation message --> "
					+ strUpdatedSendValidationMsg);
			boolean isExpectedMsgDisplayed = strUpdatedSendValidationMsg.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("OrderConfirmationPage.UpdatedValidationMsgText"));
			Assert.assertTrue(isExpectedMsgDisplayed,
					"Order conformation page --> Enter mobile number -->Required validation message");
			Reporter.log(" ");
			OrderConformationPage.enter_EmailIdTf(strEmailId);
			OrderConformationPage.click_EmailIdSend();
			String strMailSendValidationMsg = OrderConformationPage.get_MailSendConformationMsg().getText();
			Reporter.log(
					"Order conformation page --> Enter email --> Validation message --> " + strMailSendValidationMsg);
			isExpectedMsgDisplayed = strMailSendValidationMsg.contains(
					PropertyLoader.getInstance().getProperty("OrderConfirmationPage.EmailSendValidationMsgText"));
			Assert.assertTrue(isExpectedMsgDisplayed,
					"Order conformation page --> Enter email -->Required validation message");
			Reporter.log(" ");

			Reporter.log(" <----- 'Order conformation page' details ---> ");

			String strShippingAddress = OrderConformationPage.get_ShippingAddress().getText();
			Reporter.log(" Shipping address --------> " + strShippingAddress);
			System.out.println(" Shipping address --------> " + strShippingAddress);
			String strBillingAddress = OrderConformationPage.get_BillingAddress().getText();
			Reporter.log("Billing address --------> " + strBillingAddress);
			System.out.println("Billing address --------> " + strBillingAddress);
			String strPaymentDetails = OrderConformationPage.get_PaymentDetails().getText();
			Reporter.log("Payment Details -------> " + strPaymentDetails);
			System.out.println("Payment Details -------> " + strPaymentDetails);
			Reporter.log(" ");
			Reporter.log(" <----- 'Order conformation page' --> Order summery details ---> ");

			String strItemTotal = OrderConformationPage.get_SummeryItemTotal().getText();
			Reporter.log("Item Total --------> " + strItemTotal);
			System.out.println("Item Total --------> " + strItemTotal);
			String strSubTotal = OrderConformationPage.get_SummerySubTotal().getText();
			Reporter.log("Subtotal --------> " + strSubTotal);
			System.out.println("Subtotal --------> " + strSubTotal);
			String strShipping = OrderConformationPage.get_SummeryShipping().getText();
			Reporter.log("Shipping --------> " + strShipping);
			System.out.println("Shipping --------> " + strShipping);
			String strEstimatedTax = OrderConformationPage.get_SummeryEstimatedTax().getText();
			Reporter.log("Estimated tax ---------> " + strEstimatedTax);
			System.out.println("Estimated tax ---------> " + strEstimatedTax);
			String strSummeryTotal = OrderConformationPage.get_SummeryTotal().getText();
			Reporter.log("Total ---------> " + strSummeryTotal);
			System.out.println("Total ---------> " + strSummeryTotal);
			Reporter.log(" ");
			Reporter.log(" <----- 'Order conformation page' --> Item details ---> ");

			List<WebElement> ItemDetailsTiles = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ItemDetailsGrid")));
			int ItemDetailsTilesCount = ItemDetailsTiles.size();
			for (int i = 1; i <= ItemDetailsTilesCount; i++) {
				String strItemTileXpath = PropertyLoader.getInstance()
						.getProperty("OrderConfirmationPage.ItemDetailsGrid") + "[" + i + "]";
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strItemTileXpath));

				String strItemName = OrderConformationPage.get_ItemDetailsItemName(strItemTileXpath).getText();
				Reporter.log("Item name -----------> " + strItemName);
				System.out.println("Item name -----------> " + strItemName);
				String strItemQty = OrderConformationPage.get_ItemDetailsItemQty(strItemTileXpath).getText();
				Reporter.log("Item qty --------> " + strItemQty);
				System.out.println("Item qty --------> " + strItemQty);
				String strItemKey = OrderConformationPage.get_ItemDetailsItemKey(strItemTileXpath).getText();
				Reporter.log("Item key ----------> " + strItemKey);
				System.out.println("Item key ----------> " + strItemKey);
				String strItemPrice = OrderConformationPage.get_ItemDetailsItemPrice(strItemTileXpath).getText();
				Reporter.log("Item price ----------> " + strItemPrice);
				System.out.println("Item price ----------> " + strItemPrice);
				String strTotal = OrderConformationPage.get_ItemDetailsItemTotal(strItemTileXpath).getText();
				Reporter.log("Item total -----------> " + strTotal);
				System.out.println("Item total -----------> " + strTotal);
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

	public  static void quoteCreation_ForgotPwd_OrderPlace(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> orderNumberList = new ArrayList<String>();
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		String strProductType = "";
		String strProductTypeList = "UPS,LTL,CONSUMABLE";
		String strNewPassword = "";
		String ItemKeyList = "";
		String[] productTypeArray = {};

		int addAddressLoopCount = 0;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_TempEmailWebAddress_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strEmailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				strProductTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				strZipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);
				tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_TempEmailWebAddress_PROD_CANADA);
			}

			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_PaymentType);
			String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CardName);
			String addressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String addressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
			String CVV = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CVC);
			String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Month);
			String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Year);

			String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);

			String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);

			String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);

			productTypeArray = strProductTypeList.split(",");

			String strParentWindowId = getInstance().getDriver().getWindowHandle();
			for (int i = 0; i < productTypeArray.length; i++) {
				strProductType = productTypeArray[i];

				System.out.println("Add product to cart having type--> " + strProductType.toLowerCase());

				ItemKeyList = LoginAtCheckOutAction.itemKeyByProductType(strProductType);

				SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1, strTestCase, subTCList, objSA);

			}

			ViewCartPage.enter_CalculateShippingZipCode(strZipCode);
			Thread.sleep(2000);
			List<WebElement> shippingMethodRadioButtonList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.viewcartSummary.ShippingMethodRadioButtonList")));
			int shippingMethodRadioButtonCount = shippingMethodRadioButtonList.size();
			int randomShippingMethodIndex = CommonMethods.getRandomInt(1, shippingMethodRadioButtonCount);
			String strShippingMethodName = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.viewcartSummary.ShippingMethodRadioButtonList") + "["
							+ randomShippingMethodIndex + "]"),
					"").getText();
			ViewCartPage.radio_ShippingMethods(strShippingMethodName);
			Thread.sleep(1000);
			ViewCartPage.checkBox_ResidentialAddress();

			ViewCartPage.click_CalculateShippingGetshippingcostButton();

			Thread.sleep(3000);

			Double strShippingAmt = CommonMethods
					.getNumericDollerAmount(ViewCartPage.get_CalculateShippingExisitngAmt().getText());
			Reporter.log(
					"Click --> " + strShippingMethodName + " radio button --> Shipping amount --> " + strShippingAmt);
			ViewCartPage.click_ViewShoppingCartGetQuoteButton();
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

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Reporter.log(" ");
			LoginGecWebPage.enter_LoginUserName(strEmailId);
			LoginGecWebPage.enter_LoginPassword(strPassword);
			ForgetYourPasswordPage.click_ForgotPaswordLink();
			// ** Issue observe prod 25Sep2024_Sandesh
			String strEmailIdTextFieldXpath = PropertyLoader.getInstance()
					.getProperty("Checkout.ForgotPassword.EmailIdTextField");
			LoginGecWebPage.enter_EmailIdTextField(strEmailId, strEmailIdTextFieldXpath);
			LoginGecWebPage.click_SendLink();
			LoginGecWebPage.click_EmailLinkTo();
			// strNewPassword =
			// ForgetYourPasswordAction.verifyGetQuoteLinkForgetPasswordEmailLink(strParentWindowId,
			// strEmailId, strPassword, strTestCase);

			strNewPassword = ForgetYourPasswordAction.verifyGetQuoteLinkForgetPasswordEmailLinkTemp(strParentWindowId,
					strEmailId, strPassword, strTestCase, tempEmailWebAddress);
			Thread.sleep(2000);
			Reporter.log(" ");
			boolean isQuoteCheckoutPageDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath"),
					30);

			Assert.assertTrue(isQuoteCheckoutPageDisplayed,
					"Without credentails --> Add item to cart --> Click 'Get quote' link --> reset password --> User redirected to 'quote checkout' page");

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					20);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Quote checkout page' no address present--> first Add address -->");

				CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
						addressLine1, addressLine2, strZipCode, phoneNumber, extension, false, true, true);
			}
			Reporter.log(" ");
			boolean isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
					2);

			System.out.println("isNewAddressFirstNameTxtBoxVisible => " + isNewAddressFirstNameTxtBoxVisible);
			while (!isChangeAddressLinkExist && addAddressLoopCount < 5) {
				Reporter.log(
						"<-- 'Complete order page'--> single address present--> again add one address to perform change address.--> ");
				CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
				CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
						addressLine1, addressLine2, strZipCode, phoneNumber, extension, false, true, true);

				isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
						2);

				addAddressLoopCount++;
			}
			Reporter.log(" ");
			Thread.sleep(3000);
			String strBeforeChangeAddressName = CompleteOrderPage.get_DefaultAddressHolderNm().getText();

			CompleteOrderPage.click_ChangeAddressLink();

			Reporter.log("Veriying address...");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			CompleteOrderAction.changeAddress();

			Thread.sleep(1000);

			String strNewExistingAddText = CompleteOrderPage.get_DefaultAddressHolderNm().getText();

			boolean isAddressNotMatched = strNewExistingAddText.contains(strBeforeChangeAddressName);

			System.out.println("Comparing => " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Reporter.log(" Comparing=> " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Assert.assertTrue(!isAddressNotMatched, "Address Changed");

			Reporter.log("Address has been changed ...");
			Reporter.log(" ");
			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

			String strQuoteNumber = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")),
					"QuoteNumber").getText();

			int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

			HomePage.click_GlobalLogo();
			Thread.sleep(2000);
			LoginGecWebPage.hover_LoginMyAccountCommonButton();
			LoginGecWebPage.click_SignoutButton();
			Reporter.log(" ");
			// LoginAtCheckOutAction.verifyGlobalQuoteMail(strEmailId,
			// strParentWindowId,
			// String.valueOf(quoteConfmtonpageQuoteNo));

			LoginAtCheckOutAction.verifyGlobalQuoteMailTemp(strEmailId, strParentWindowId,
					String.valueOf(quoteConfmtonpageQuoteNo), tempEmailWebAddress);

			// Set<String> allWindows = driver.getWindowHandles();

			ArrayList<String> windowList = new ArrayList<String>(getInstance().getDriver().getWindowHandles());
			int windowSize = windowList.size();
			getInstance().getDriver().switchTo().window(windowList.get((windowSize - 1)));
			// for (String string : allWindows) {
			//
			// System.out.println("string-> " + string);
			//
			// driver.switchTo().window(string);
			//
			// }
			LoginGecWebAction.enterUserCredentialsAndSignIn(strEmailId, strNewPassword);
			Reporter.log(" ");
			Reporter.log(" Verify Quote details page displayed or not ---->");
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("QuoteDetailsPage.CheckOut.Button.Xpath"), 30);

			CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			Thread.sleep(1000);
			Reporter.log(" ");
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

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}
			Reporter.log(" ");
			ExcelUtils.addOrderNumberInExcel_N24(orderNumberList, strTestCase, paymentType);

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

	}

	public  static void QuoteCreationPromoGreaterThanPromotional_Stacking(int iTestCaseRow) {

		int loopCount = 1;

		SoftAssert objSA = new SoftAssert();
		double PDPPromotionalDiscountedAmt = 0.0;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			@SuppressWarnings("unused")
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			String strFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Flag);
			String strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_PROOMOCODE_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PROOMOCODE_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainsPromocodeGreaterThan = strTestCase.toLowerCase()
					.contains("PromoGreaterThan".toLowerCase());
			System.out.println("isTestCaseContainsPromocodeGreaterThan --> " + isTestCaseContainsPromocodeGreaterThan);
			String addressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String addressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);

			String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);

			String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);

			String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.searchAndAddPromotionalorClearanceorFreeShippingItemsStacking(
						PropertyLoader.getInstance().getProperty("ClearanceText"));
				// till here ?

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

				SearchResultAction.searchAndAddPromotionalorClearanceorFreeShippingItemsStacking(strFlag);

				Multimap<String, String> selectedPDPDetailsList = ProductDetailsAction.VerifyPDPPriceDetails_staking();

				String strPDPSpecialPriceText = selectedPDPDetailsList.get("strPDPDiscountedPercent").stream()
						.findFirst().get();
				// String strPROMOCode =
				// selectedPDPDetailsList.get("strPROMOCode").stream().findFirst().get();
				String strPDPDiscountedPercent = selectedPDPDetailsList.get("strPDPDiscountedPercent").stream()
						.findFirst().get();
				String strDiscountedAmount = selectedPDPDetailsList.get("strDiscountedAmount").stream().findFirst()
						.get();
				String strPDPOriginalOldPrice = selectedPDPDetailsList.get("strPDPOriginalOldPrice").stream()
						.findFirst().get();
				String strPDPProductQty = selectedPDPDetailsList.get("strPDPProductQty").stream().findFirst().get();
				String strPDPFinalDiscountedPrice = selectedPDPDetailsList.get("strPDPFinalDiscountedPrice").stream()
						.findFirst().get();

				System.out.println("strPDPSpecialPriceText=>" + strPDPSpecialPriceText);
				// System.out.println("strPROMOCode=>" + strPROMOCode);
				System.out.println("strPDPDiscountedPercent=>" + strPDPDiscountedPercent);
				System.out.println("strDiscountedAmount=>" + strDiscountedAmount);
				System.out.println("strPDPProductQty=>" + strPDPProductQty);
				System.out.println("strPDPFinalDiscountedPrice=>" + strPDPFinalDiscountedPrice);
				System.out.println("strPDPOriginalOldPrice=> " + strPDPOriginalOldPrice);
				strDiscountedAmount = strDiscountedAmount.replaceAll("[^0-9.]", "");
				PDPPromotionalDiscountedAmt = Double.parseDouble(strDiscountedAmount);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				Thread.sleep(2000);

				SearchResultPage.click_ViewCartCheckOutButton();
				Reporter.log(" ");
				ViewCartAction.verifyPromoCode_Stacking(isTestCaseContainsPromocodeGreaterThan, strPROMOCode,
						strPDPDiscountedPercent);

				boolean isPromocodeDiscountPresentAtCartSummery = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("ViewCartPage.YourCartSummery.PromocodeDiscount"), 30);
				objSA.assertTrue(isPromocodeDiscountPresentAtCartSummery,
						"'Promocode' discount greater than 'Promotional' --> View cart page --> Cart summery --> 'Promocode' discount displayed.");
				System.out.println(
						"isPromocodeDiscountPresentAtCartSummery --> " + isPromocodeDiscountPresentAtCartSummery);

				Reporter.log("Is 'promocode' discount present at cartSummery --> "
						+ isPromocodeDiscountPresentAtCartSummery);

				Reporter.log(
						"'View cart page'--> Apply promocode having discount greater than 'promotional discount' --> Cart summery --> verify 'Promotional' discount displayed or not");

				boolean isPromotionalDiscountPresentAtCartSummery = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("ViewCartPage.YourCartSummery.PromotionalDiscount"), 5);
				objSA.assertFalse(isPromotionalDiscountPresentAtCartSummery,
						" 'Promocode' discount greater than 'Promotional' --> View cart page --> Cart summery --> 'Promotional' discount displayed.");

				System.out.println(
						"isPromotionalDiscountPresentAtCartSummery --> " + isPromotionalDiscountPresentAtCartSummery);

				Reporter.log("Is 'Promotional' discount present At cartSummery --> "
						+ isPromotionalDiscountPresentAtCartSummery);
				// End here
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			}

			Thread.sleep(4000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			Reporter.log(" ");
			Reporter.log("Verifying Address as " + addressType);

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					20);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Quote checkout page' no address present--> first Add address -->");

				CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
						addressLine1, addressLine2, zipCode, phoneNumber, extension, true, true, true);
			}
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			boolean isPromotionalDiscountPresentAtQuoteChkPge = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("QuotePlacementPage.QuoteSummery.PromotionalDiscount"),
					30);

			objSA.assertTrue(isPromotionalDiscountPresentAtQuoteChkPge,
					"Apply promocode having discount greater than 'promotional discount'--> 'Quote checkout page'--> quote summery --> 'promotional' discount present");

			System.out.println(
					"isPromotionalDiscountPresentAtQuoteChkPge --> " + isPromotionalDiscountPresentAtQuoteChkPge);
			Reporter.log("Is 'promotional' discount present at quote checkout page --> "
					+ isPromotionalDiscountPresentAtQuoteChkPge);

			Reporter.log("'Quote checkout page'--> Quote summery --> verify 'promocode' discount displayed or not");

			boolean isPromocodeDiscountPresentAtQuoteChkPge = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("QuotePlacementPage.QuoteSummery.PromocodeDiscount"),
					5);

			objSA.assertFalse(isPromocodeDiscountPresentAtQuoteChkPge,
					"Apply promocode having discount grater than 'promotional discount'--> 'Quote checkout page'--> quote summery --> 'promocode' discount present");

			System.out.println(
					"isPromocodeDiscountPresentAtQuoteChkPge --> " + isPromotionalDiscountPresentAtQuoteChkPge);
			Reporter.log("Is 'promocode' discount present at quote checkout page --> "
					+ isPromocodeDiscountPresentAtQuoteChkPge);

			String strQuoteChckPgeSummeryPromotionalDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("QuotePlacementPage.QuoteSummery.PromotionalDiscountAmt")),
					"Promotional discount amt").getText();

			strQuoteChckPgeSummeryPromotionalDiscountedAmt = strQuoteChckPgeSummeryPromotionalDiscountedAmt
					.replaceAll("[^0-9.]", "");
			double QuoteChckPgeSummeryPromotionalDiscountedAmt = Double
					.parseDouble(strQuoteChckPgeSummeryPromotionalDiscountedAmt);
			Reporter.log("Quote checkout page  --> Quote summery --> 'Promotional' discounted amount --> "
					+ QuoteChckPgeSummeryPromotionalDiscountedAmt);
			boolean isPDPAndQuoteChckPgeSummeryPromotionalAmtMatch = QuoteChckPgeSummeryPromotionalDiscountedAmt == PDPPromotionalDiscountedAmt;
			objSA.assertTrue(isPDPAndQuoteChckPgeSummeryPromotionalAmtMatch,
					"'Promotional discounted' amount --> PDP --> " + PDPPromotionalDiscountedAmt
							+ " 'Quote checkout page' --> Quote summery --> "
							+ QuoteChckPgeSummeryPromotionalDiscountedAmt + " Match.");

			String strQuoteChkPgeQuoteSummerySubTotal = QuoteCheckoutPage.get_QuoteSummerySubtotal().getText();

			double QuoteChckoutPgeSubtotalAmt = CommonMethods
					.getNumericDollerAmount(strQuoteChkPgeQuoteSummerySubTotal);
			Reporter.log("'Quote Checkout page'--> Quote summery --> Item subtotal--> " + QuoteChckoutPgeSubtotalAmt);

			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

			Reporter.log(" ");
			Reporter.log(
					"'Quote conformation page'--> Your order summery --> verify 'promotional' discount displayed or not");

			boolean isPromotionalDiscountPresentAtQuoteCnfgPage = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("QuoteConfirmationPage.YourOrderSummery.PromotionalDiscount"), 30);

			objSA.assertTrue(isPromotionalDiscountPresentAtQuoteCnfgPage,
					"Apply promocode having discount grater than 'promotional discount'--> 'Quote conformation page'--> Your order summery--> 'promotional' discount present");

			Reporter.log("Is 'Promotional' discount present at quote conformation page --> "
					+ isPromotionalDiscountPresentAtQuoteCnfgPage);

			Reporter.log(
					"'Quote conformation page'--> Your order summery --> verify 'promocode' discount displayed or not");
			boolean isPromocodeDiscountPresentAtQuoteCnfgPage = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("QuoteConfirmationPage.YourOrderSummery.PromocodeDiscount"),
					5);

			objSA.assertFalse(isPromocodeDiscountPresentAtQuoteCnfgPage,
					"Apply promocode having discount grater than 'promotional discount'--> place Quote--> 'Quote conformation page'--> Your order summery--> 'promocode' discount present");

			Reporter.log("Is 'Promocode' discount present at quote conformation page --> "
					+ isPromocodeDiscountPresentAtQuoteCnfgPage);
			String strQuoteCnfPgeSummeryPromotionalDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("QuoteConfirmationPage.YourOrderSummery.PromotionalDiscountAmt")),
					"Promotional discount amt").getText();

			strQuoteCnfPgeSummeryPromotionalDiscountedAmt = strQuoteCnfPgeSummeryPromotionalDiscountedAmt
					.replaceAll("[^0-9.]", "");
			double QuoteCnfPgeSummeryPromotionalDiscountedAmt = Double
					.parseDouble(strQuoteCnfPgeSummeryPromotionalDiscountedAmt);
			Reporter.log("Quote conformation page  --> Your Order summery --> 'Promotional' discounted amount --> "
					+ QuoteCnfPgeSummeryPromotionalDiscountedAmt);
			boolean isPDPAndQuoteCngPgeSummeryPromotionalAmtMatch = QuoteChckPgeSummeryPromotionalDiscountedAmt == PDPPromotionalDiscountedAmt;
			objSA.assertTrue(isPDPAndQuoteCngPgeSummeryPromotionalAmtMatch,
					"'Promotional discounted' amount --> PDP --> " + PDPPromotionalDiscountedAmt
							+ " 'Quote conformation page' --> Your order summery --> "
							+ QuoteCnfPgeSummeryPromotionalDiscountedAmt + " Match.");

			double QuotecnfrpgSubtotalAmt = CommonMethods.getNumericDollerAmount(CommonMethods.getElement(
					getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.OrderSummary.SubTotal")),
					"Quote Conformation Page Item SubTotal").getText());

			Reporter.log(
					"'Quote conformation page'--> Your order summery --> Item subtotal--> " + QuotecnfrpgSubtotalAmt);

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void verifyQuoteSummeryForBulkQtywithPromoCode_Stacking(int iTestCaseRow) {

		int loopCount = 1;

		// Map<String, List<String>> itemKeyListmap = new HashMap<>();
		Map<String, Double> BulkQuantitydiscountedPrice = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strBulkQtyDiscountAmt = "";
		String strSelectedRandomQty = "";
		// String strItemKeyList = "";
		String strBulkQtyItemKeyList = "";
		List<String> BulkQuantityProductItemkeyList = null;
		String strPromoDiscountAmt = "";
		boolean isSubtotalSame = false;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_PROD_USA);
			@SuppressWarnings("unused")
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_SearchKey_PROD_USA);
			String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
			// String strFlag = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_Flag);
			String strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantQuoteCreation_N24.Col_PROOMOCODE_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_SearchKey_UAT_USA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_UAT_CANADA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_SearchKey_QA_USA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PROOMOCODE_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_QA_CANADA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_EmailId_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_SearchKey_PROD_CANADA);
				zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantQuoteCreation_N24.Col_PROOMOCODE_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantQuoteCreation_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainsPromocodeGreaterThan = strTestCase.toLowerCase()
					.contains("PromoGreaterThan".toLowerCase());
			System.out.println("isTestCaseContainsPromocodeGreaterThan --> " + isTestCaseContainsPromocodeGreaterThan);
			String addressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
			String addressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
			String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);

			String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
			String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);

			String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);

			String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("ProductdetialsPage.PriceBreakText"));
				BulkQuantityProductItemkeyList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems_V1(strBulkQtyItemKeyList, 1, 1);

				if (BulkQuantityProductItemkeyList.isEmpty()) {
					String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

					strProductKey = CommonMethods
							.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
					BulkQuantityProductItemkeyList.add(strProductKey);
				}
				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("ProductdetialsPage.PriceBreakText"),
						strBulkQtyItemKeyList);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();

				SearchResultPage.click_ViewCartCheckOutButton();

				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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

				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("ProductdetialsPage.PriceBreakText"));
				BulkQuantityProductItemkeyList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems_V1(strBulkQtyItemKeyList, 1, 1);

				if (BulkQuantityProductItemkeyList.isEmpty()) {
					String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

					strProductKey = CommonMethods
							.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
					BulkQuantityProductItemkeyList.add(strProductKey);
				}
				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("ProductdetialsPage.PriceBreakText"),
						strBulkQtyItemKeyList);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();

				SearchResultPage.click_ViewCartCheckOutButton();

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				// ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			double PDPCalculatedBulkQtyDiscount = BulkQuantitydiscountedPrice.get("BULK QUANTITY");
			System.out.println("PDPCalculatedBulkQtyDiscount ---> " + PDPCalculatedBulkQtyDiscount);
			//
			// double itemSubtotalbfrConvertToUnitQty = CommonMethods
			// .getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			// System.out.println("itemSubtotalbfrConvertToUnitQty--> " +
			// itemSubtotalbfrConvertToUnitQty);

			Reporter.log(" ");
			Reporter.log(
					"Added 'Bulk quantity' item in cart --> ViewCart order page--> Order summery --> verify 'Bulk qty discount' applied or not");

			boolean isBulkQtyTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.BulkQuantityDiscount"),
					20);

			objSA.assertTrue(isBulkQtyTextPresentAtOrderSummery,
					"Added 'Bulk qty' item in cart --> ViewCart page--> Cart summery --> 'Bulk qty discount' applied");
			// String strPROMOCode = "Automation10";

			String strCartSummeryBulkQtyDiscountAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.BulkQuantityDiscountAmt")),
					"Cart summery Bulk Qty Amt").getText().replaceAll("[^0-9^-^.]", "");

			double CartSummeryBulkQtyDiscountAmt = Double.parseDouble(strCartSummeryBulkQtyDiscountAmt);
			Reporter.log("View Cart --> Cart summery -->'Bulk qty discount' amount at web--> "
					+ CartSummeryBulkQtyDiscountAmt);
			System.out.println("CartSummeryBulkQtyDiscountAmt--> " + CartSummeryBulkQtyDiscountAmt);
			ViewCartAction.verifyPromoCode_Stacking(isTestCaseContainsPromocodeGreaterThan, strPROMOCode, "80");

			ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			Thread.sleep(3000);

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartGetQuoteButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath"),
					30);

			Reporter.log(" ");
			Reporter.log("Verifying Address as " + addressType);

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					20);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Quote checkout page' no address present--> first Add address -->");

				CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, firstName, lastName, companyName,
						addressLine1, addressLine2, zipCode, phoneNumber, extension, true, true, true);
			}
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			// String strPromoLable =
			// ViewCartPage.get_PromoCodeAppliedLable().getText();
			//
			// boolean isLableContainsPROMO = strPromoLable.contains("Promo
			// Code");
			// objSA.assertTrue(!isLableContainsPROMO,
			// "As PROMO code is not visible Promocode is removed at 'Quote
			// checkout page'");

			boolean isPromoCodeDiscountPresentAtQuoteChkPge = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("QuotePlacementPage.QuoteSummery.PromocodeDiscount"),
					5);
			objSA.assertFalse(isPromoCodeDiscountPresentAtQuoteChkPge,
					" At 'View cart page' --> Apply promocode Along with 'Bulk qty discount'--> At 'Quote checkout page'--> quote summery --> 'Promocode' discount present.");

			System.out
					.println("isPromoCodeDiscountPresentAtQuoteChkPge --> " + isPromoCodeDiscountPresentAtQuoteChkPge);
			Reporter.log("Is 'Promo code' discount present at quote checkout page --> "
					+ isPromoCodeDiscountPresentAtQuoteChkPge);
			boolean isBulkQtyDiscountPresentAtQuoteChkPge = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("QuotePlacementPage.QuoteSummery.BulkQuantityDiscount"),
					30);

			objSA.assertTrue(isBulkQtyDiscountPresentAtQuoteChkPge,
					"At 'View cart page' --> Apply promocode Along with 'Bulk qty discount'--> At 'Quote checkout page'--> quote summery --> 'Bulk qty' discount present");

			System.out.println("isBulkQtyDiscountPresentAtQuoteChkPge --> " + isBulkQtyDiscountPresentAtQuoteChkPge);
			Reporter.log("Is 'Bulk quantity' discount present at quote checkout page --> "
					+ isBulkQtyDiscountPresentAtQuoteChkPge);

			String strQuoteChckPgeSummeryBulkQtyDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("QuotePlacementPage.QuoteSummery.BulkQuantityDiscountAmt")),
					"Bulk qty discount amt").getText();

			strQuoteChckPgeSummeryBulkQtyDiscountedAmt = strQuoteChckPgeSummeryBulkQtyDiscountedAmt
					.replaceAll("[^0-9.]", "");
			double QuoteChckPgeSummeryBulkQtyDiscountedAmt = Double
					.parseDouble(strQuoteChckPgeSummeryBulkQtyDiscountedAmt);
			Reporter.log("Quote checkout page  --> Quote summery --> 'Bulk quantity' discounted amount --> "
					+ QuoteChckPgeSummeryBulkQtyDiscountedAmt);
			boolean isPDPAndQuoteChckPgeSummeryBulkQtyAmtMatch = QuoteChckPgeSummeryBulkQtyDiscountedAmt == PDPCalculatedBulkQtyDiscount;
			objSA.assertTrue(isPDPAndQuoteChckPgeSummeryBulkQtyAmtMatch,
					"'Bulk qty' discounted amount --> PDP --> " + PDPCalculatedBulkQtyDiscount
							+ " 'Quote checkout page' --> Quote summery --> " + QuoteChckPgeSummeryBulkQtyDiscountedAmt
							+ " Match.");

			boolean isViewCartPgeAndQuoteChckPgeSummeryBulkQtyAmtMatch = QuoteChckPgeSummeryBulkQtyDiscountedAmt == CartSummeryBulkQtyDiscountAmt;
			objSA.assertTrue(isViewCartPgeAndQuoteChckPgeSummeryBulkQtyAmtMatch,
					"'Bulk qty' discounted amount --> View cart page  --> Cart summery --> "
							+ CartSummeryBulkQtyDiscountAmt + " 'Quote checkout page' --> Quote summery --> "
							+ QuoteChckPgeSummeryBulkQtyDiscountedAmt + " Match.");

			CompleteOrderAction.ClickonTermsAndGetQuoteButton(iTestCaseRow);

			Reporter.log(" ");
			Reporter.log("Post Quote Creation Applied Promocode removed  Verification");
			boolean isPromoCodeDiscountPresentAtQuoteCnfPge = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("QuoteConfirmationPage.YourOrderSummery.PromocodeDiscount"),
					5);
			objSA.assertFalse(isPromoCodeDiscountPresentAtQuoteCnfPge,
					" At 'View cart page' --> Apply promocode Along with 'Bulk qty discount'--> At 'Quote conformation page'--> order summery --> 'Promocode' discount present.");

			System.out
					.println("isPromoCodeDiscountPresentAtQuoteCnfPge --> " + isPromoCodeDiscountPresentAtQuoteCnfPge);
			Reporter.log("Is 'Promo code' discount present at quote confromation page --> "
					+ isPromoCodeDiscountPresentAtQuoteCnfPge);
			boolean isBulkQtyDiscountPresentAtQuoteCnfPge = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("QuoteConfirmationPage.YourOrderSummery.BulkQuantityDiscount"),
					30);

			objSA.assertTrue(isBulkQtyDiscountPresentAtQuoteCnfPge,
					"At 'View cart page' --> Apply promocode Along with 'Bulk qty discount'--> At 'Quote conformation page'--> order summery --> 'Bulk qty' discount present");

			System.out.println("isBulkQtyDiscountPresentAtQuoteCnfPge --> " + isBulkQtyDiscountPresentAtQuoteChkPge);
			Reporter.log("Is 'Bulk quantity' discount present at quote confromation page --> "
					+ isBulkQtyDiscountPresentAtQuoteChkPge);

			String strQuoteCnfPgeSummeryBulkQtyDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("QuoteConfirmationPage.YourOrderSummery.BulkQuantityDiscountAmt")),
					"Bulk qty discount amt").getText();

			strQuoteCnfPgeSummeryBulkQtyDiscountedAmt = strQuoteCnfPgeSummeryBulkQtyDiscountedAmt.replaceAll("[^0-9.]",
					"");
			double QuoteCnfPgeSummeryBulkQtyDiscountedAmt = Double
					.parseDouble(strQuoteCnfPgeSummeryBulkQtyDiscountedAmt);
			Reporter.log("Quote conformation page  --> Order summery --> 'Bulk quantity' discounted amount --> "
					+ QuoteCnfPgeSummeryBulkQtyDiscountedAmt);
			boolean isPDPAndQuoteCnfPgeSummeryBulkQtyAmtMatch = QuoteCnfPgeSummeryBulkQtyDiscountedAmt == PDPCalculatedBulkQtyDiscount;
			objSA.assertTrue(isPDPAndQuoteCnfPgeSummeryBulkQtyAmtMatch,
					"'Bulk qty' discounted amount --> PDP --> " + PDPCalculatedBulkQtyDiscount
							+ " 'Quote conformation page' --> Order summery --> "
							+ QuoteCnfPgeSummeryBulkQtyDiscountedAmt + " Match.");

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

}

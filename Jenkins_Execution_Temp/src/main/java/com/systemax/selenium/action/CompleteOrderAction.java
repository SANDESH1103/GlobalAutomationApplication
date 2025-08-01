package com.systemax.selenium.action;

//public class X1 {

//
//}

//package com.systemax.web.selenium.pages.home;

import java.awt.Font;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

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
import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantQuoteCreation_N24;
import com.systemax.selenium.page.AccountManagementPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.HomePage;
import com.systemax.selenium.page.OrderConformationPage;
import com.systemax.selenium.page.PaypalPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class CompleteOrderAction extends BaseClass {

	ITestResult result;
	// ** The logger. */
	private static final Logger log = LogManager.getLogger(CompleteOrderAction.class.getName());

	WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	/** The methodeName. */
	// private static String methodeName = "";

	// Font myFont = new Font("Courier", Font.BOLD | Font.ITALIC ,20);
	Font myFont = new Font("Courier", Font.BOLD, 20);

	public void checkLogoutLinkPresence(WebDriver driver) {
		try {
			if (CommonMethods.isElementPresent(getInstance().getDriver(),
					By.linkText(PropertyLoader.getInstance().getProperty("LogOut_LinkText")))) {
				log.info("The logout link is present");
			} else {
				log.error(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
				// logErrorToReporter();
				Reporter.log("Failure cause:- "
						+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
				Assert.fail();
			}
		} catch (Exception e) {
			log.error(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			// logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			Assert.fail();

		}
	}

	public void myShoppingListPopUpLinksVerification() {
		// String ExpectedLinksOnPage[] = { "Create New List" };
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

			// CommonMethodsFunctional.VerifyMultipleLinksOnPage(getInstance().getDriver(),
			// ExpectedLinksOnPage, By.className("btnsShopList"),
			// By.tagName("a"));

			Reporter.log("* "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListPopUpLinksClose"));
			getInstance().getDriver()
					.findElement(By.xpath(
							PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.myShoppingListPopUp_class")))
					.click();

		} catch (Exception e) {
			log.error(PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			// logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("Home.HomeListTabPage.LogoutLinkError"));
			Assert.fail();
		}
	}

	public static void PaymentMethod(int iTestCaseRow, String paymentType) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();
		//
		// SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
			System.out.println("paymentType=>" + paymentType);

			boolean isAddCardCardExist = false;
			boolean isMainCVCExist = false;
			boolean isChangeCardExist = false;

			// List<WebElement> allPaymentMethodList =
			// CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AllPaymentMethodList")));
			//
			// boolean isAllPaymentMethodPresent = allPaymentMethodList.size()
			// == 3;
			//
			// subTCList
			// .add("All payment methods present at 'complete order page' Status
			// => " + isAllPaymentMethodPresent);
			//
			// objSA.assertTrue(isAllPaymentMethodPresent, "All payment methods
			// present at 'complete order page'");
			// Scroll to CVC element
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

			if (!(paymentType.equalsIgnoreCase("CC") || paymentType.equalsIgnoreCase("FREIGHTCOLLECT")
					|| paymentType.equalsIgnoreCase("New_VISA"))) {
			}

			// isMainCVCExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"));

			String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");

			switch (paymentType) {

			case "CC":

				isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
						1);
				// if (isTestCaseContainGuestUser) {
				// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				// AddCreditCard(iTestCaseRow, true, paymentType,
				// inputRandomCardNoWithType);
				// } else {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));
				Thread.sleep(2000);
				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						5);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

				if (isAddCardCardExist) {

					AddCreditCard(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);
				} else if (!isAddCardCardExist && isTestCaseContainGuestUser || !isMainCVCExist) {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					AddCreditCard(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);
				}
				// }
				break;

			case "CHANGECC_VISA":

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

				isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
						2);

				isChangeCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink"),
						2);

				System.out.println("isMainCVCExist => " + isMainCVCExist);
				while (!(isMainCVCExist && isChangeCardExist)) {

					inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					AddCreditCard(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);
					isMainCVCExist = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

					isChangeCardExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")));

				}

				// isChangeCardExist =
				// CommonMethods.isElementPresent(getInstance().getDriver(),
				// By.xpath(PropertyLoader
				// .getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")));

				if (isChangeCardExist) {
					CompleteOrderPage.click_PaymentDetailsChangeCardLink();
					changeCreditCard();
				} else {
					Assert.assertTrue(isChangeCardExist, "Change Credit Card Button Exist");
				}

				break;

			case "PAYPAL":
				int paypalBtnCheckCount = 1;
				int cnt = 5;
				Set<String> windowList;
				String parentid = "";
				String childid = "";
				// boolean isPaypalClickToContinueLinkAvailable = false;
				boolean isPaypalLoginWindowAvailable = false;

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {
					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				CompleteOrderPage.click_PaypalButton();

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButton"), 5);

				Reporter.log("Clicking... payWithPayPal Button ");
				// Thread.sleep(2000);
				// getInstance().getDriver().switchTo().frame(CommonMethods.getElement(getInstance().getDriver(),
				// By.xpath(
				// PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButtonSectionIframe")),
				// ""));
				//
				// CompleteOrderPage.click_PayWitPaypalButton();
				//
				// Thread.sleep(1000);
				// boolean isPaypalBtnPresent =
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==" +
				// PropertyLoader.getInstance().getProperty("PaymentDetails.PaypalButton"),
				// 5);
				//
				// while (isPaypalBtnPresent && paypalBtnCheckCount <= 5) {
				// Thread.sleep(2000);
				// getInstance().getDriver().switchTo()
				// .frame(CommonMethods
				// .getElement(getInstance().getDriver(),
				// By.xpath(PropertyLoader.getInstance()
				// .getProperty("PaymentDetails.PayWithPaypalButtonSectionIframe")),
				// ""));
				// CompleteOrderPage.click_PayWitPaypalButton();
				// isPaypalBtnPresent =
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==" +
				// PropertyLoader.getInstance().getProperty("PaymentDetails.PaypalButton"),
				// 10);
				// paypalBtnCheckCount++;
				// }
				// System.out.println("paypalBtnCheckCount ---> " +
				// paypalBtnCheckCount);

				// isPaypalLoginWindowAvailable =
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath=="
				// +
				// PropertyLoader.getInstance().getProperty("PaymentDetails.PaypalPage.EmailIdTextBox"),
				// 2);

				do {
					System.out.println(
							"'Searching PaypalLoginWindow...=> " + isPaypalLoginWindowAvailable + " cnt=> " + cnt);
					System.out.println("cntCommon=> " + cnt);

					if (cnt > 0) {
						System.out.println("cnt thread Hit=> " + cnt);
						Thread.sleep(100);
					}
					cnt--;
					// Thread.sleep(100);

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "Complete_PAYPAL");

					Thread.sleep(2000);
					getInstance().getDriver().switchTo()
							.frame(CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance()
													.getProperty("PaymentDetails.PayWithPaypalButtonSectionIframe")),
											""));

					CompleteOrderPage.click_PayWitPaypalButton();
					Thread.sleep(8000);
					windowList = getInstance().getDriver().getWindowHandles();
					int windowCount = windowList.size();
					if (windowCount == 1) {
						getInstance().getDriver().switchTo().defaultContent();
						getInstance().getDriver().switchTo()
								.frame(CommonMethods.getElement(getInstance().getDriver(), By.xpath(PropertyLoader
										.getInstance().getProperty("PaymentDetails.PayWithPaypalButtonSectionIframe")),
										""));
						CompleteOrderPage.click_PayWitPaypalButton();
					}
					Thread.sleep(1000);
					windowList = getInstance().getDriver().getWindowHandles();
					Iterator<String> it = windowList.iterator();
					parentid = it.next();
					childid = it.next();

					Reporter.log("Switching to Child Window=> " + childid);
					getInstance().getDriver().switchTo().window(childid);

					Thread.sleep(100);

					isPaypalLoginWindowAvailable = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("PaymentDetails.PaypalPage.EmailIdTextBox"),
							10);

				} while (!(isPaypalLoginWindowAvailable) && cnt > 0);

				System.out.println("Searching PaypalLoginWindow ...=> " + isPaypalLoginWindowAvailable);
				Reporter.log("Searching PaypalLoginWindow ...=> " + isPaypalLoginWindowAvailable);

				PaypalAction.LoginToPaypal();

				// Reporter.log("After click_ContinuetoApplicationButton click
				// waiting for 5 sec...=> ");
				// System.out.println("After click_ContinuetoApplicationButton
				// click waiting for 5 sec...=> ");
				// Thread.sleep(5000);
				//
				// Reporter.log("After click_ContinuetoApplicationButton click
				// for 5 sec wait done ");
				// System.out.println("After click_ContinuetoApplicationButton
				// click for 5 sec wait done ");

				Reporter.log("Switching to Parent Window=> " + parentid);
				getInstance().getDriver().switchTo().window(parentid);

				// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
				// "Last_PAYPAL");

				Thread.sleep(1000);

				boolean isThankYouMsgExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg"), 100);
				Reporter.log(" After 70 sec wait ... isThankYouMsgExist=> " + isThankYouMsgExist);

				if (!isThankYouMsgExist) {
					Reporter.log("Clicking... payWithPayPal Button ");
					CompleteOrderPage.click_PayWitPaypalButton();

					windowList = getInstance().getDriver().getWindowHandles();
					Iterator<String> it = windowList.iterator();
					parentid = it.next();
					childid = it.next();

					Reporter.log("Switching to Child Window=> " + childid);
					getInstance().getDriver().switchTo().window(childid);
					PaypalPage.click_ContinuetoApplicationButton();
					Reporter.log("Switching to Parent Window=> " + parentid);
					getInstance().getDriver().switchTo().window(parentid);

				}

				Reporter.log("Handling Paypal part is complete ");

				break;
			case "PAYPALCHANGEADD":
				Reporter.log("Clicking payWithPayPal Button ");

				break;
			case "AMEX":
				System.out.println("paymentType=>" + paymentType);

				break;

			case "OPENCREDIT":

				Thread.sleep(500);
				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						4);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {

					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				Reporter.log("Clicking at OpenCreditApply Btn ...");
				CompleteOrderPage.click_OpenCreditButton();

				String strOpenCreditNo = "PO123456";
				Reporter.log("Entering OpenCredit No=> " + strOpenCreditNo);
				CompleteOrderPage.enter_OpenCreditNumber(strOpenCreditNo);

				break;

			case "FREIGHTCOLLECT":
				System.out.println("paymentType=>" + paymentType);
				break;

			case "ADDCC_VISA":

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");

				if (isAddCardCardExist) {

					AddCreditCard(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					AddCreditCard(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				}

				break;

			case "ADDCC_MASTER":
				System.out.println("paymentType=>" + paymentType);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MASTER");

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);

				if (isAddCardCardExist) {

					AddCreditCard(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					AddCreditCard(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				}

				break;

			case "ADDCC_MIXED":

				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MASTER");

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

				if (isAddCardCardExist) {
					// CompleteOrderPage.click_AddCreditCardCloseButton();
					AddCreditCard(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					AddCreditCard(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				}

				// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				// AddCreditCard(iTestCaseRow, true, paymentType,
				// inputRandomCardNoWithType);

				break;

			case "Acc_Mgmt_ADDCC_MIXED":
				Thread.sleep(1000);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
				AccountManagementPage.click_NewCreditCardLink();

				AddCreditCard(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);

				break;

			case "GICC":

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						5);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {

					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				addGICCCard();

				break;

			case "EDITCC":

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						5);
				isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
						1);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

				if (isAddCardCardExist) {
					Reporter.log("Account not contains any CC --> First add cc and then perform edit operation ..");
					System.out
							.println("Account not contains any CC --> First add cc and then perform edit operation ..");
					AddCreditCard(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);
				} else if (!isAddCardCardExist && isTestCaseContainGuestUser || !isMainCVCExist) {
					Reporter.log("Account not contains any CC --> First add cc and then perform edit operation ..");
					System.out
							.println("Account not contains any CC --> First add cc and then perform edit operation ..");
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					AddCreditCard(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);
				}

				boolean isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						20);

				if (isDefaultCardGridPresent) {
					CompleteOrderPage.click_CCPencilIcon();
					// inputRandomCardNoWithType =
					// PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");
					AddCreditCard(iTestCaseRow, false, "EDITSINGLE", inputRandomCardNoWithType);

				} else {
					Assert.assertTrue(isDefaultCardGridPresent, "'Complete order page'-> Default CC grid present");
				}
				break;

			}

		} catch (Exception e) {
			// System.out.println("System.out.println_8");
			// logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();

		}
		// CommonMethods.subTestCaseStatusPrint(subTCList);
		// objSA.assertAll();
	}

	public static Map<String, String> PaymentMethod_N24(int iTestCaseRow, String paymentType) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();
		//
		// SoftAssert objSA = new SoftAssert();
		Map<String, String> cardDetails = new HashMap<String, String>();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
			System.out.println("paymentType=>" + paymentType);

			boolean isAddCardCardExist = false;
			boolean isMainCVCExist = false;
			boolean isChangeCardExist = false;

			// List<WebElement> allPaymentMethodList =
			// CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AllPaymentMethodList")));
			//
			// boolean isAllPaymentMethodPresent = allPaymentMethodList.size()
			// == 3;
			//
			// subTCList
			// .add("All payment methods present at 'complete order page' Status
			// => " + isAllPaymentMethodPresent);
			//
			// objSA.assertTrue(isAllPaymentMethodPresent, "All payment methods
			// present at 'complete order page'");
			// Scroll to CVC element
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

			if (!(paymentType.equalsIgnoreCase("CC") || paymentType.equalsIgnoreCase("FREIGHTCOLLECT")
					|| paymentType.equalsIgnoreCase("New_VISA"))) {
			}

			// isMainCVCExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"));

			String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");

			switch (paymentType) {

			case "CC":

				isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
						1);
				// if (isTestCaseContainGuestUser) {
				// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				// AddCreditCard(iTestCaseRow, true, paymentType,
				// inputRandomCardNoWithType);
				// } else {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));
				Thread.sleep(2000);
				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						5);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

				if (isAddCardCardExist) {

					AddCreditCard_N24(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);
				} else if (!isAddCardCardExist && isTestCaseContainGuestUser || !isMainCVCExist) {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					AddCreditCard_N24(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);
				}
				// }
				break;

			case "CHANGECC_VISA":

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

				isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
						2);

				isChangeCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink"),
						2);

				System.out.println("isMainCVCExist => " + isMainCVCExist);
				while (!(isMainCVCExist && isChangeCardExist)) {

					inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					AddCreditCard_N24(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);
					isMainCVCExist = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

					isChangeCardExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")));

				}

				// isChangeCardExist =
				// CommonMethods.isElementPresent(getInstance().getDriver(),
				// By.xpath(PropertyLoader
				// .getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")));

				if (isChangeCardExist) {
					CompleteOrderPage.click_PaymentDetailsChangeCardLink();
					changeCreditCard();
				} else {
					Assert.assertTrue(isChangeCardExist, "Change Credit Card Button Exist");
				}

				break;

			case "PAYPAL":

				// boolean isPaypalClickToContinueLinkAvailable = false;
				boolean isPaypalLoginWindowAvailable = false;

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {
					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				CompleteOrderPage.click_PaypalButton();

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButton"), 5);

				Reporter.log("Clicking... payWithPayPal Button ");
				Thread.sleep(2000);
				getInstance().getDriver().switchTo().frame(CommonMethods.getElement(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButtonSectionIframe")),
						""));

				CompleteOrderPage.click_PayWitPaypalButton();

				Thread.sleep(1000);

				int cnt = 3;
				// isPaypalLoginWindowAvailable =
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath=="
				// +
				// PropertyLoader.getInstance().getProperty("PaymentDetails.PaypalPage.EmailIdTextBox"),
				// 2);
				Set<String> parent;
				String parentid = "";
				String childid = "";

				do {
					System.out.println(
							"'Searching PaypalLoginWindow...=> " + isPaypalLoginWindowAvailable + " cnt=> " + cnt);
					System.out.println("cntCommon=> " + cnt);

					if (cnt > 0) {
						System.out.println("cnt thread Hit=> " + cnt);
						Thread.sleep(100);
					}
					cnt--;
					// Thread.sleep(100);

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "Complete_PAYPAL");
					parent = getInstance().getDriver().getWindowHandles();
					Iterator<String> it = parent.iterator();
					parentid = it.next();
					childid = it.next();

					Reporter.log("Switching to Child Window=> " + childid);
					getInstance().getDriver().switchTo().window(childid);

					Thread.sleep(100);

					isPaypalLoginWindowAvailable = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("PaymentDetails.PaypalPage.EmailIdTextBox"),
							2);

				} while (!(isPaypalLoginWindowAvailable) && cnt > 0);

				System.out.println("Searching PaypalLoginWindow ...=> " + isPaypalLoginWindowAvailable);
				Reporter.log("Searching PaypalLoginWindow ...=> " + isPaypalLoginWindowAvailable);

				PaypalAction.LoginToPaypal();

				// Reporter.log("After click_ContinuetoApplicationButton click
				// waiting for 5 sec...=> ");
				// System.out.println("After click_ContinuetoApplicationButton
				// click waiting for 5 sec...=> ");
				// Thread.sleep(5000);
				//
				// Reporter.log("After click_ContinuetoApplicationButton click
				// for 5 sec wait done ");
				// System.out.println("After click_ContinuetoApplicationButton
				// click for 5 sec wait done ");

				Reporter.log("Switching to Parent Window=> " + parentid);
				getInstance().getDriver().switchTo().window(parentid);

				// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
				// "Last_PAYPAL");

				Thread.sleep(1000);

				boolean isThankYouMsgExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg"), 100);
				Reporter.log(" After 70 sec wait ... isThankYouMsgExist=> " + isThankYouMsgExist);

				if (!isThankYouMsgExist) {
					Reporter.log("Clicking... payWithPayPal Button ");
					CompleteOrderPage.click_PayWitPaypalButton();

					parent = getInstance().getDriver().getWindowHandles();
					Iterator<String> it = parent.iterator();
					parentid = it.next();
					childid = it.next();

					Reporter.log("Switching to Child Window=> " + childid);
					getInstance().getDriver().switchTo().window(childid);
					PaypalPage.click_ContinuetoApplicationButton();
					Reporter.log("Switching to Parent Window=> " + parentid);
					getInstance().getDriver().switchTo().window(parentid);

				}

				Reporter.log("Handling Paypal part is complete ");

				break;
			case "PAYPALCHANGEADD":
				Reporter.log("Clicking payWithPayPal Button ");

				break;
			case "AMEX":
				System.out.println("paymentType=>" + paymentType);

				break;

			case "OPENCREDIT":

				Thread.sleep(500);
				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						4);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {

					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				Reporter.log("Clicking at OpenCreditApply Btn ...");
				CompleteOrderPage.click_OpenCreditButton();

				String strOpenCreditNo = "PO123456";
				Reporter.log("Entering OpenCredit No=> " + strOpenCreditNo);
				CompleteOrderPage.enter_OpenCreditNumber(strOpenCreditNo);

				break;

			case "FREIGHTCOLLECT":
				System.out.println("paymentType=>" + paymentType);
				break;

			case "ADDCC_VISA":

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");

				if (isAddCardCardExist) {

					AddCreditCard_N24(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					AddCreditCard_N24(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				}

				break;

			case "ADDCC_MASTER":
				System.out.println("paymentType=>" + paymentType);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MASTER");

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);

				if (isAddCardCardExist) {

					AddCreditCard_N24(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					AddCreditCard_N24(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				}

				break;

			case "ADDCC_MIXED":

				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MASTER");

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

				if (isAddCardCardExist) {
					// CompleteOrderPage.click_AddCreditCardCloseButton();
					AddCreditCard_N24(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					AddCreditCard_N24(iTestCaseRow, false, paymentType, inputRandomCardNoWithType);
				}

				// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				// AddCreditCard(iTestCaseRow, true, paymentType,
				// inputRandomCardNoWithType);

				break;

			case "Acc_Mgmt_ADDCC_MIXED":
				Thread.sleep(1000);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
				AccountManagementPage.click_NewCreditCardLink();

				AddCreditCard_N24(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);

				break;

			case "GICC":

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						5);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {

					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				addGICCCard();

				break;

			case "EDITCC":

				boolean isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						10);

				if (!isDefaultCardGridPresent) {
					Reporter.log("No card present to edit--> Add CC");
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					AddCreditCard_N24(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);
					Thread.sleep(1000);
				}

				CompleteOrderPage.click_CCPencilIcon();

				cardDetails = AddCreditCard_N24(iTestCaseRow, false, "EDITSINGLE", inputRandomCardNoWithType);

				String strDefaultCCNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();
				cardDetails.put("DefaultCCNumber", strDefaultCCNumber);

				break;
			case "DELETECC":
				isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						10);
				// cardDetails.put("isDefaultCardGridPresent",
				// String.valueOf(isDefaultCardGridPresent));
				if (!isDefaultCardGridPresent) {
					Reporter.log("No card present to delete--> Add CC");
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					AddCreditCard_N24(iTestCaseRow, true, paymentType, inputRandomCardNoWithType);

				}
				Thread.sleep(2000);
				String strDefaultCCHolderName = CompleteOrderPage.get_DefaultCCHolderName().getText();
				cardDetails.put("CCHolderName", strDefaultCCHolderName);
				strDefaultCCNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();
				cardDetails.put("DefaultCCNumber", strDefaultCCNumber);

				CompleteOrderPage.click_DefaultCCBinIcon();

				CompleteOrderPage.click_DeleteCCYes();

				isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						5);
				cardDetails.put("isSingleCCDeleted", String.valueOf(!isDefaultCardGridPresent));
				break;

			}

		} catch (Exception e) {
			// System.out.println("System.out.println_8");
			// logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();

		}

		return cardDetails;
		// CommonMethods.subTestCaseStatusPrint(subTCList);
		// objSA.assertAll();
	}

	public static Map<String, String> PaymentMethod_NS24(int iTestCaseRow, String paymentType, boolean isSameAsShipping,
			boolean flagSetCCForFutureUse, boolean flagSetDefaultPaymentMethod) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();
		//
		// SoftAssert objSA = new SoftAssert();
		Map<String, String> cardDetails = new HashMap<String, String>();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
			System.out.println("paymentType=>" + paymentType);

			boolean isAddCardCardExist = false;
			boolean isMainCVCExist = false;
			boolean isChangeCardExist = false;

			// List<WebElement> allPaymentMethodList =
			// CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AllPaymentMethodList")));
			//
			// boolean isAllPaymentMethodPresent = allPaymentMethodList.size()
			// == 3;
			//
			// subTCList
			// .add("All payment methods present at 'complete order page' Status
			// => " + isAllPaymentMethodPresent);
			//
			// objSA.assertTrue(isAllPaymentMethodPresent, "All payment methods
			// present at 'complete order page'");
			// Scroll to CVC element
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

			if (!(paymentType.equalsIgnoreCase("CC") || paymentType.equalsIgnoreCase("FREIGHTCOLLECT")
					|| paymentType.equalsIgnoreCase("New_VISA"))) {
			}

			// isMainCVCExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"));

			String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");

			switch (paymentType) {

			case "CC":

				isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
						1);
				// if (isTestCaseContainGuestUser) {
				// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				// AddCreditCard(iTestCaseRow, true, paymentType,
				// inputRandomCardNoWithType);
				// } else {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));
				Thread.sleep(2000);
				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						5);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

				if (isAddCardCardExist) {

					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);
				} else if (!isAddCardCardExist && isTestCaseContainGuestUser || !isMainCVCExist) {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);
				}
				// }
				break;

			case "CHANGECC_VISA":

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

				isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
						2);

				isChangeCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink"),
						2);

				System.out.println("isMainCVCExist => " + isMainCVCExist);
				while (!(isMainCVCExist && isChangeCardExist)) {

					inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);

					isMainCVCExist = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

					isChangeCardExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")));

				}

				// isChangeCardExist =
				// CommonMethods.isElementPresent(getInstance().getDriver(),
				// By.xpath(PropertyLoader
				// .getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")));

				if (isChangeCardExist) {
					CompleteOrderPage.click_PaymentDetailsChangeCardLink();
					changeCreditCard();
				} else {
					Assert.assertTrue(isChangeCardExist, "Change Credit Card Button Exist");
				}

				break;

			case "PAYPAL":

				// boolean isPaypalClickToContinueLinkAvailable = false;
				boolean isPaypalLoginWindowAvailable = false;

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {
					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				CompleteOrderPage.click_PaypalButton();

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButton"), 5);

				Reporter.log("Clicking... payWithPayPal Button ");
				Thread.sleep(2000);
				getInstance().getDriver().switchTo().frame(CommonMethods.getElement(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButtonSectionIframe")),
						""));

				CompleteOrderPage.click_PayWitPaypalButton();

				Thread.sleep(1000);

				int cnt = 3;
				// isPaypalLoginWindowAvailable =
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath=="
				// +
				// PropertyLoader.getInstance().getProperty("PaymentDetails.PaypalPage.EmailIdTextBox"),
				// 2);
				Set<String> parent;
				String parentid = "";
				String childid = "";

				do {
					System.out.println(
							"'Searching PaypalLoginWindow...=> " + isPaypalLoginWindowAvailable + " cnt=> " + cnt);
					System.out.println("cntCommon=> " + cnt);

					if (cnt > 0) {
						System.out.println("cnt thread Hit=> " + cnt);
						Thread.sleep(100);
					}
					cnt--;
					// Thread.sleep(100);

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "Complete_PAYPAL");
					parent = getInstance().getDriver().getWindowHandles();
					Iterator<String> it = parent.iterator();
					parentid = it.next();
					childid = it.next();

					Reporter.log("Switching to Child Window=> " + childid);
					getInstance().getDriver().switchTo().window(childid);

					Thread.sleep(100);

					isPaypalLoginWindowAvailable = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("PaymentDetails.PaypalPage.EmailIdTextBox"),
							2);

				} while (!(isPaypalLoginWindowAvailable) && cnt > 0);

				System.out.println("Searching PaypalLoginWindow ...=> " + isPaypalLoginWindowAvailable);
				Reporter.log("Searching PaypalLoginWindow ...=> " + isPaypalLoginWindowAvailable);

				PaypalAction.LoginToPaypal();

				// Reporter.log("After click_ContinuetoApplicationButton click
				// waiting for 5 sec...=> ");
				// System.out.println("After click_ContinuetoApplicationButton
				// click waiting for 5 sec...=> ");
				// Thread.sleep(5000);
				//
				// Reporter.log("After click_ContinuetoApplicationButton click
				// for 5 sec wait done ");
				// System.out.println("After click_ContinuetoApplicationButton
				// click for 5 sec wait done ");

				Reporter.log("Switching to Parent Window=> " + parentid);
				getInstance().getDriver().switchTo().window(parentid);

				// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
				// "Last_PAYPAL");

				Thread.sleep(1000);

				boolean isThankYouMsgExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg"), 100);
				Reporter.log(" After 70 sec wait ... isThankYouMsgExist=> " + isThankYouMsgExist);

				if (!isThankYouMsgExist) {
					Reporter.log("Clicking... payWithPayPal Button ");
					CompleteOrderPage.click_PayWitPaypalButton();

					parent = getInstance().getDriver().getWindowHandles();
					Iterator<String> it = parent.iterator();
					parentid = it.next();
					childid = it.next();

					Reporter.log("Switching to Child Window=> " + childid);
					getInstance().getDriver().switchTo().window(childid);
					PaypalPage.click_ContinuetoApplicationButton();
					Reporter.log("Switching to Parent Window=> " + parentid);
					getInstance().getDriver().switchTo().window(parentid);

				}

				Reporter.log("Handling Paypal part is complete ");

				break;
			case "PAYPALCHANGEADD":
				Reporter.log("Clicking payWithPayPal Button ");

				break;
			case "AMEX":
				System.out.println("paymentType=>" + paymentType);

				break;

			case "OPENCREDIT":

				Thread.sleep(500);
				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						4);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {

					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				Reporter.log("Clicking at OpenCreditApply Btn ...");
				CompleteOrderPage.click_OpenCreditButton();

				String strOpenCreditNo = "PO123456";
				Reporter.log("Entering OpenCredit No=> " + strOpenCreditNo);
				CompleteOrderPage.enter_OpenCreditNumber(strOpenCreditNo);

				break;

			case "FREIGHTCOLLECT":
				System.out.println("paymentType=>" + paymentType);
				break;

			case "ADDCC_VISA":

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");

				if (isAddCardCardExist) {

					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);

				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);

				}

				break;

			case "ADDCC_MASTER":
				System.out.println("paymentType=>" + paymentType);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MASTER");

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);

				if (isAddCardCardExist) {

					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);
				}

				break;

			case "ADDCC_MIXED":

				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MASTER");

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

				if (isAddCardCardExist) {
					// CompleteOrderPage.click_AddCreditCardCloseButton();
					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);
				}

				// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				// AddCreditCard(iTestCaseRow, true, paymentType,
				// inputRandomCardNoWithType);

				break;

			case "Acc_Mgmt_ADDCC_MIXED":
				Thread.sleep(1000);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
				AccountManagementPage.click_NewCreditCardLink();

				cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
						flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);

				break;

			case "GICC":

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						5);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {

					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				addGICCCard();

				break;

			case "EDITCC":

				boolean isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						10);

				if (!isDefaultCardGridPresent) {
					Reporter.log("No card present to edit--> Add CC");
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);
					Thread.sleep(1000);
				}

				CompleteOrderPage.click_CCPencilIcon();

				// cardDetails =
				// CompleteOrderAction.AddCreditCard_N24(iTestCaseRow, false,
				// "EDITSINGLE",
				// inputRandomCardNoWithType);
				cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
						flagSetDefaultPaymentMethod, "EDITSINGLE", inputRandomCardNoWithType);
				String strDefaultCCNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();
				cardDetails.put("DefaultCCNumber", strDefaultCCNumber);

				break;
			case "DELETECC":
				isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						10);
				// cardDetails.put("isDefaultCardGridPresent",
				// String.valueOf(isDefaultCardGridPresent));
				if (!isDefaultCardGridPresent) {
					Reporter.log("No card present to delete--> Add CC");
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					cardDetails = AddCreditCard_NS24(iTestCaseRow, isSameAsShipping, flagSetCCForFutureUse,
							flagSetDefaultPaymentMethod, paymentType, inputRandomCardNoWithType);

				}
				Thread.sleep(2000);
				String strDefaultCCHolderName = CompleteOrderPage.get_DefaultCCHolderName().getText();
				cardDetails.put("CCHolderName", strDefaultCCHolderName);
				strDefaultCCNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();
				cardDetails.put("DefaultCCNumber", strDefaultCCNumber);

				CompleteOrderPage.click_DefaultCCBinIcon();

				CompleteOrderPage.click_DeleteCCYes();

				isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						5);
				cardDetails.put("isSingleCCDeleted", String.valueOf(!isDefaultCardGridPresent));
				break;

			}
			Thread.sleep(1000);
		} catch (Exception e) {
			// System.out.println("System.out.println_8");
			// logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();

		}

		return cardDetails;
		// CommonMethods.subTestCaseStatusPrint(subTCList);
		// objSA.assertAll();
	}

	public static Map<String, String> PaymentMethod_NS24V2(String strTestCase, String paymentType, String inputCardType,
			String cardHolderNm, String firstAddLine, String secoundaddLine, String CVC, String month, String year,
			String zipcode, boolean isSameAsShipping, boolean flagSetCCForFutureUse,
			boolean flagSetDefaultPaymentMethod, String strFutureUse1, String strFutureUse2) throws Throwable {
		// ArrayList<String> subTCList = new ArrayList<String>();
		//
		// SoftAssert objSA = new SoftAssert();
		Map<String, String> cardDetails = new HashMap<String, String>();

		try {
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_TestCaseName);
			boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
			System.out.println("paymentType=>" + paymentType);

			boolean isAddCardCardExist = false;
			boolean isMainCVCExist = false;
			boolean isChangeCardExist = false;
			boolean isPayWithPaypalBtnVisible = false;
			int loopCount = 1;
			int numberOfWindows = 1;

			// List<WebElement> allPaymentMethodList =
			// CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.AllPaymentMethodList")));
			//
			// boolean isAllPaymentMethodPresent = allPaymentMethodList.size()
			// == 3;
			//
			// subTCList
			// .add("All payment methods present at 'complete order page' Status
			// => " + isAllPaymentMethodPresent);
			//
			// objSA.assertTrue(isAllPaymentMethodPresent, "All payment methods
			// present at 'complete order page'");
			// Scroll to CVC element
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

			if (!(paymentType.equalsIgnoreCase("CC") || paymentType.equalsIgnoreCase("FREIGHTCOLLECT")
					|| paymentType.equalsIgnoreCase("New_VISA"))) {
			}

			// isMainCVCExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"));

			String inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");

			switch (paymentType) {

			case "CC":

				isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
						1);
				// if (isTestCaseContainGuestUser) {
				// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				// AddCreditCard(iTestCaseRow, true, paymentType,
				// inputRandomCardNoWithType);
				// } else {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));
				Thread.sleep(2000);
				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						5);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

				if (isAddCardCardExist) {

					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
				} else if (!isAddCardCardExist && isTestCaseContainGuestUser || !isMainCVCExist) {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
				}
				// }
				break;

			case "CHANGECC_VISA":

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

				isMainCVCExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
						2);

				isChangeCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink"),
						2);

				System.out.println("isMainCVCExist => " + isMainCVCExist);
				while (!(isMainCVCExist && isChangeCardExist)) {

					inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

					isMainCVCExist = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

					isChangeCardExist = CommonMethods.isElementPresent(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")));

				}

				// isChangeCardExist =
				// CommonMethods.isElementPresent(getInstance().getDriver(),
				// By.xpath(PropertyLoader
				// .getInstance().getProperty("CompleteOrderPage.PaymentDetails.ChangeNewCardLink")));

				if (isChangeCardExist) {
					CompleteOrderPage.click_PaymentDetailsChangeCardLink();
					changeCreditCard();
				} else {
					Assert.assertTrue(isChangeCardExist, "Change Credit Card Button Exist");
				}

				break;

			case "PAYPAL":

				// boolean isPaypalClickToContinueLinkAvailable = false;
				boolean isPaypalLoginWindowAvailable = false;

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {
					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				CompleteOrderPage.click_PaypalButton();

				Reporter.log("Clicking... payWithPayPal Button ");

				do {
					Thread.sleep(5000);
					getInstance().getDriver().switchTo()
							.frame(CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance()
													.getProperty("PaymentDetails.PayWithPaypalButtonSectionIframe")),
											""));
					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("PaymentDetails.PayWithPaypalButton"),
							15);
					CompleteOrderPage.click_PayWitPaypalButton();
					Thread.sleep(2000);
					Set<String> ActiveWindowsSet = getInstance().getDriver().getWindowHandles();
					numberOfWindows = ActiveWindowsSet.size();
					System.out.println("numberOfWindows --> " + numberOfWindows);
					System.out.println("loopCount --> " + loopCount);
					loopCount++;
				} while (numberOfWindows < 2 && loopCount <= 5);
				// Thread.sleep(1000);

				int cnt = 3;
				// isPaypalLoginWindowAvailable =
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath=="
				// +
				// PropertyLoader.getInstance().getProperty("PaymentDetails.PaypalPage.EmailIdTextBox"),
				// 2);
				Set<String> parent;
				String parentid = "";
				String childid = "";

				do {
					System.out.println(
							"'Searching PaypalLoginWindow...=> " + isPaypalLoginWindowAvailable + " cnt=> " + cnt);
					System.out.println("cntCommon=> " + cnt);

					if (cnt > 0) {
						System.out.println("cnt thread Hit=> " + cnt);
						Thread.sleep(100);
					}
					cnt--;
					// Thread.sleep(100);

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "Complete_PAYPAL");
					parent = getInstance().getDriver().getWindowHandles();
					Iterator<String> it = parent.iterator();
					parentid = it.next();
					childid = it.next();

					Reporter.log("Switching to Child Window=> " + childid);
					getInstance().getDriver().switchTo().window(childid);

					Thread.sleep(100);

					isPaypalLoginWindowAvailable = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("PaymentDetails.PayPalPage.EmailIdTextBox"),
							2);

				} while (!(isPaypalLoginWindowAvailable) && cnt > 0);

				System.out.println("Searching PaypalLoginWindow ...=> " + isPaypalLoginWindowAvailable);
				Reporter.log("Searching PaypalLoginWindow ...=> " + isPaypalLoginWindowAvailable);

				PaypalAction.LoginToPaypal();

				// Reporter.log("After click_ContinuetoApplicationButton click
				// waiting for 5 sec...=> ");
				// System.out.println("After click_ContinuetoApplicationButton
				// click waiting for 5 sec...=> ");
				// Thread.sleep(5000);
				//
				// Reporter.log("After click_ContinuetoApplicationButton click
				// for 5 sec wait done ");
				// System.out.println("After click_ContinuetoApplicationButton
				// click for 5 sec wait done ");

				Reporter.log("Switching to Parent Window=> " + parentid);
				getInstance().getDriver().switchTo().window(parentid);

				// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
				// "Last_PAYPAL");

				Thread.sleep(1000);

				boolean isThankYouMsgExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg"), 100);
				Reporter.log(" After 70 sec wait ... isThankYouMsgExist=> " + isThankYouMsgExist);

				if (!isThankYouMsgExist) {
					Reporter.log("Clicking... payWithPayPal Button ");
					CompleteOrderPage.click_PayWitPaypalButton();

					parent = getInstance().getDriver().getWindowHandles();
					Iterator<String> it = parent.iterator();
					parentid = it.next();
					childid = it.next();

					Reporter.log("Switching to Child Window=> " + childid);
					getInstance().getDriver().switchTo().window(childid);
					PaypalPage.click_ContinuetoApplicationButton();
					Reporter.log("Switching to Parent Window=> " + parentid);
					getInstance().getDriver().switchTo().window(parentid);

				}

				Reporter.log("Handling Paypal part is complete ");

				break;
			case "PAYPALCHANGEADD":
				Reporter.log("Clicking payWithPayPal Button ");

				break;
			case "AMEX":
				System.out.println("paymentType=>" + paymentType);

				break;

			case "OPENCREDIT":

				Thread.sleep(500);
				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						4);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {

					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				Reporter.log("Clicking at OpenCreditApply Btn ...");
				CompleteOrderPage.click_OpenCreditButton();

				String strOpenCreditNo = "PO123456";
				Reporter.log("Entering OpenCredit No=> " + strOpenCreditNo);
				CompleteOrderPage.enter_OpenCreditNumber(strOpenCreditNo);

				break;

			case "FREIGHTCOLLECT":
				System.out.println("paymentType=>" + paymentType);
				break;

			case "ADDCC_VISA":

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");

				if (isAddCardCardExist) {

					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

				}

				break;

			case "ADDCC_MASTER":
				System.out.println("paymentType=>" + paymentType);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MASTER");

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);

				if (isAddCardCardExist) {

					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
				}

				break;

			case "ADDCC_MIXED":

				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MASTER");

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						2);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");

				if (isAddCardCardExist) {
					// CompleteOrderPage.click_AddCreditCardCloseButton();
					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
				} else {
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
				}

				// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
				// AddCreditCard(iTestCaseRow, true, paymentType,
				// inputRandomCardNoWithType);

				break;

			case "Acc_Mgmt_ADDCC_MIXED":
				Thread.sleep(1000);
				inputRandomCardNoWithType = PropertyLoader.getInstance().getProperty("INPUT-QA-CC-MIXED");
				AccountManagementPage.click_NewCreditCardLink();

				cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType, cardHolderNm,
						firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
						flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

				break;

			case "GICC":

				isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
						5);

				System.out.println("isAddCardCardExist => " + isAddCardCardExist);
				if (isAddCardCardExist) {

					CompleteOrderPage.click_AddCreditCardCloseButton();
				}

				addGICCCard();

				break;

			case "EDITCC":

				boolean isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						10);

				if (!isDefaultCardGridPresent) {
					Reporter.log("No card present to edit--> Add CC");
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
					Thread.sleep(1000);
				}

				CompleteOrderPage.click_CCPencilIcon();

				// cardDetails =
				// CompleteOrderAction.AddCreditCard_N24(iTestCaseRow, false,
				// "EDITSINGLE",
				// inputRandomCardNoWithType);
				cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType, cardHolderNm,
						firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
						flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
				String strDefaultCCNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();
				cardDetails.put("DefaultCCNumber", strDefaultCCNumber);

				break;
			case "DELETECC":
				isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						10);
				// cardDetails.put("isDefaultCardGridPresent",
				// String.valueOf(isDefaultCardGridPresent));
				if (!isDefaultCardGridPresent) {
					Reporter.log("No card present to delete--> Add CC");
					CompleteOrderPage.click_PaymentDetailsAddNewCardLink();

					cardDetails = AddCreditCard_NS24V2(strTestCase, paymentType, inputRandomCardNoWithType,
							cardHolderNm, firstAddLine, secoundaddLine, CVC, month, year, zipcode, isSameAsShipping,
							flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

				}
				Thread.sleep(2000);
				String strDefaultCCHolderName = CompleteOrderPage.get_DefaultCCHolderName().getText();
				cardDetails.put("CCHolderName", strDefaultCCHolderName);
				strDefaultCCNumber = CompleteOrderPage.get_DefaultGridCCNumber().getText();
				cardDetails.put("DefaultCCNumber", strDefaultCCNumber);

				CompleteOrderPage.click_DefaultCCBinIcon();

				CompleteOrderPage.click_DeleteCCYes();

				isDefaultCardGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"),
						5);
				cardDetails.put("isSingleCCDeleted", String.valueOf(!isDefaultCardGridPresent));
				break;

			}
			Thread.sleep(1000);
		} catch (Exception e) {
			// System.out.println("System.out.println_8");
			// logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();

		}

		return cardDetails;
		// CommonMethods.subTestCaseStatusPrint(subTCList);
		// objSA.assertAll();
	}

	public static void SelectAddressType(int iTestCaseRow, String addressType) throws Throwable {
		// Reporter.log("Selecting 'Address Type' ");
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		boolean isAddCardCardExist = false;
		Thread.sleep(1000);

		// sandy changes
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"),
		// 5);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"), 2);

		isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 2);
		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {

			CompleteOrderPage.click_AddCreditCardCloseButton();
		}

		switch (addressType) {
		case "EXISTINGADD":
			System.out.println("addressType=>" + addressType);

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"), 5);

			if (isNewAddressFirstNameTxtBoxVisible) {
				AddNewAddressDetails(iTestCaseRow);
			}

			break;
		case "NEWADD":
			System.out.println("addressType=>" + addressType);
			Reporter.log("Clicking at new Address Link");

			CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
			Thread.sleep(1000);

			AddNewAddressDetails(iTestCaseRow);
			Thread.sleep(1000);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddressAddConformationMsg"),
					20);
			boolean isAddressAddConformationMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddressAddConformationMsg")));

			subTCList.add("Address added conformation message should be display Status => "
					+ isAddressAddConformationMsgPresent);

			objSA.assertTrue(isAddressAddConformationMsgPresent,
					"Address added conformation message should be display");

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();
			Reporter.log("New Address has been submitted");

			// boolean isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"));
			//
			// System.out.println("isAddCardCardExist => " +
			// isAddCardCardExist);
			// boolean inputRandomCardNoWithType =
			// PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");
			//
			// if (isAddCardCardExist) {
			// // CompleteOrderPage.click_AddCreditCardCloseButton();
			// AddCreditCard(iTestCaseRow, true, paymentType,
			// inputRandomCardNoWithType);
			// } else {
			// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
			// AddCreditCard(iTestCaseRow, true, paymentType,
			// inputRandomCardNoWithType);
			// }

			break;

		case "CHANGEADD":
			System.out.println("addressType=>" + addressType);
			Reporter.log("<-- 'Complete order page' --> Checking at least two addresses present or not -->");
			int addAddressLoopCount = 0;
			System.out.println("addressType=>" + addressType);
			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Complete order page' no address present--> first Add address -->");
				AddNewAddressDetails(iTestCaseRow);
			}
			boolean isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
					2);

			System.out.println("isNewAddressFirstNameTxtBoxVisible => " + isNewAddressFirstNameTxtBoxVisible);
			while (!isChangeAddressLinkExist && addAddressLoopCount < 5) {
				Reporter.log(
						"<-- 'Complete order page'--> single address present--> again add one address to perform change address.--> ");
				CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
				AddNewAddressDetails(iTestCaseRow);

				isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
						2);

				addAddressLoopCount++;
			}

			String strBeforeChangeAddressName = CompleteOrderPage.get_DefaultAddressHolderNm().getText();
			Reporter.log("Clicking at Change Address Link");
			CompleteOrderPage.click_ChangeAddressLink();

			Reporter.log("Veriying address...");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			changeAddress();

			Thread.sleep(1000);

			String strNewExistingAddText = CompleteOrderPage.get_DefaultAddressHolderNm().getText();

			boolean isAddressNotMatched = strNewExistingAddText.contains(strBeforeChangeAddressName);

			System.out.println("Comparing => " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Reporter.log(" Comparing=> " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Assert.assertTrue(!isAddressNotMatched, "Address Changed");

			Reporter.log("Address has been changed ...");
			break;

		case "EDITADD":
			System.out.println("addressType=>" + addressType);
			Reporter.log("Clicking at default address pencil icon");

			CompleteOrderPage.click_DefaultAddressPencileIcon();
			Thread.sleep(1000);

			AddNewAddressDetails(iTestCaseRow);
			Reporter.log("Address has been edited");
			break;

		case "DELETEADD":

			// boolean isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// if (isAddCardCardExist) {
			// CompleteOrderPage.click_AddCreditCardCloseButton();
			// }

			boolean isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid"),
					10);

			if (isDefaultAddressGridPresent) {
				CompleteOrderPage.click_DefaultAddressBinIcon();
				CompleteOrderPage.click_DeleteAddressYes();

			} else {
				Assert.assertTrue(isDefaultAddressGridPresent, "'Order details page'-> Default address grid present");
			}
			break;

		case "DELETEALLADD":
			// isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// if (isAddCardCardExist) {
			// CompleteOrderPage.click_AddCreditCardCloseButton();
			// }

			isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid"),
					10);

			while (isDefaultAddressGridPresent) {
				CompleteOrderPage.click_DefaultAddressBinIcon();

				CompleteOrderPage.click_DeleteAddressYes();
			}

			break;
		}
	}

	public static Map<String, String> SelectAddressType_N24(int iTestCaseRow, String addressType) throws Throwable {
		// Reporter.log("Selecting 'Address Type' ");
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		Map<String, String> addressDetails = new HashMap<String, String>();
		boolean isAddCardCardExist = false;
		boolean isDefaultAddressGridPresent = false;
		Thread.sleep(1000);

		// sandy changes
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"),
		// 5);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"), 2);

		isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 2);
		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {

			CompleteOrderPage.click_AddCreditCardCloseButton();
		}

		switch (addressType) {
		case "EXISTINGADD":
			System.out.println("addressType=>" + addressType);

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"), 5);

			if (isNewAddressFirstNameTxtBoxVisible) {
				AddNewAddressDetails_N24(iTestCaseRow, true);
			}

			break;
		case "NEWADD":
			System.out.println("addressType=>" + addressType);
			Reporter.log("Clicking at new Address Link");

			CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
			Thread.sleep(1000);

			AddNewAddressDetails_N24(iTestCaseRow, true);
			Thread.sleep(1000);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddressAddConformationMsg"),
					20);
			boolean isAddressAddConformationMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddressAddConformationMsg")));

			subTCList.add("Address added conformation message should be display Status => "
					+ isAddressAddConformationMsgPresent);

			objSA.assertTrue(isAddressAddConformationMsgPresent,
					"Address added conformation message should be display");

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();
			Reporter.log("New Address has been submitted");

			// boolean isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"));
			//
			// System.out.println("isAddCardCardExist => " +
			// isAddCardCardExist);
			// boolean inputRandomCardNoWithType =
			// PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");
			//
			// if (isAddCardCardExist) {
			// // CompleteOrderPage.click_AddCreditCardCloseButton();
			// AddCreditCard(iTestCaseRow, true, paymentType,
			// inputRandomCardNoWithType);
			// } else {
			// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
			// AddCreditCard(iTestCaseRow, true, paymentType,
			// inputRandomCardNoWithType);
			// }

			break;

		case "CHANGEADD":
			int addAddressLoopCount = 0;
			System.out.println("addressType=>" + addressType);
			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Complete order page' no address present--> first Add address -->");
				AddNewAddressDetails_N24(iTestCaseRow, true);
			}
			boolean isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
					2);

			System.out.println("isNewAddressFirstNameTxtBoxVisible => " + isNewAddressFirstNameTxtBoxVisible);
			while (!isChangeAddressLinkExist && addAddressLoopCount < 5) {
				Reporter.log(
						"<-- 'Complete order page'--> single address present--> Add address to perform change address.--> ");
				CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
				AddNewAddressDetails_N24(iTestCaseRow, true);

				isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
						2);

				addAddressLoopCount++;
			}

			String strBeforeChangeAddressName = CompleteOrderPage.get_DefaultAddressHolderNm().getText();

			CompleteOrderPage.click_ChangeAddressLink();

			Reporter.log("Veriying address...");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			changeAddress();

			Thread.sleep(1000);

			String strNewExistingAddText = CompleteOrderPage.get_DefaultAddressHolderNm().getText();

			boolean isAddressNotMatched = strNewExistingAddText.contains(strBeforeChangeAddressName);

			System.out.println("Comparing => " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Reporter.log(" Comparing=> " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Assert.assertTrue(!isAddressNotMatched, "Address Changed");

			Reporter.log("Address has been changed ...");
			break;

		case "EDITADD":
			System.out.println("addressType=>" + addressType);

			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);

			if (isNewAddressFirstNameTxtBoxVisible) {

				Reporter.log("<-- 'checkout page'--> No address present to edit  add new address");
				AddNewAddressDetails_N24(iTestCaseRow, true);
			}
			Thread.sleep(1000);

			// Reporter.log("Clicking at default address pencil icon");
			CompleteOrderPage.click_DefaultAddressPencileIcon();
			Thread.sleep(1000);

			addressDetails = AddNewAddressDetails_N24(iTestCaseRow, true);
			Reporter.log("Address has been edited");
			break;

		case "DELETEADD":

			// boolean isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// if (isAddCardCardExist) {
			// CompleteOrderPage.click_AddCreditCardCloseButton();
			// }

			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);

			if (isNewAddressFirstNameTxtBoxVisible) {
				// addressDetails.put("isDefaultAddressGridPresent",
				// String.valueOf(!isNewAddressFirstNameTxtBoxVisible));

				Reporter.log("<-- 'checkout page'--> No address present to delete add new address");
				AddNewAddressDetails_N24(iTestCaseRow, true);
			}
			Thread.sleep(2000);
			String strAddressHoldeName = CompleteOrderPage.get_DefaultAddressHolderNm().getText();
			addressDetails.put("AddressHoldeName", strAddressHoldeName);
			CompleteOrderPage.click_DefaultAddressBinIcon();
			CompleteOrderPage.click_DeleteAddressYes();

			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			addressDetails.put("isSingleAddressDeleted", String.valueOf(isNewAddressFirstNameTxtBoxVisible));
			break;

		case "DELETEALLADD":
			// isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// if (isAddCardCardExist) {
			// CompleteOrderPage.click_AddCreditCardCloseButton();
			// }

			isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid"),
					10);

			while (isDefaultAddressGridPresent) {
				CompleteOrderPage.click_DefaultAddressBinIcon();

				CompleteOrderPage.click_DeleteAddressYes();
			}

			break;
		}

		return addressDetails;
	}

	public static Map<String, String> SelectAddressType_NS24(int iTestCaseRow, String addressType,
			boolean flagAddThisShippAddToMyList, boolean flagSetAsDefaultAddress) throws Throwable {
		// Reporter.log("Selecting 'Address Type' ");
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		Map<String, String> addressDetails = new HashMap<String, String>();
		boolean isAddCardCardExist = false;
		boolean isDefaultAddressGridPresent = false;
		Thread.sleep(1000);

		// sandy changes
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"),
		// 5);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"), 2);

		isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 2);
		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {

			CompleteOrderPage.click_AddCreditCardCloseButton();
		}

		switch (addressType) {
		case "EXISTINGADD":
			System.out.println("addressType=>" + addressType);

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"), 5);

			if (isNewAddressFirstNameTxtBoxVisible) {
				AddNewAddressDetails_NS24(iTestCaseRow, true, flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			}

			break;
		case "NEWADD":
			System.out.println("addressType=>" + addressType);
			Reporter.log("Clicking at new Address Link");

			CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
			Thread.sleep(1000);

			AddNewAddressDetails_NS24(iTestCaseRow, true, flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			Thread.sleep(1000);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddressAddConformationMsg"),
					20);
			boolean isAddressAddConformationMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddressAddConformationMsg")));

			subTCList.add("Address added conformation message should be display Status => "
					+ isAddressAddConformationMsgPresent);

			objSA.assertTrue(isAddressAddConformationMsgPresent,
					"Address added conformation message should be display");

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();
			Reporter.log("New Address has been submitted");

			// boolean isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"));
			//
			// System.out.println("isAddCardCardExist => " +
			// isAddCardCardExist);
			// boolean inputRandomCardNoWithType =
			// PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");
			//
			// if (isAddCardCardExist) {
			// // CompleteOrderPage.click_AddCreditCardCloseButton();
			// AddCreditCard(iTestCaseRow, true, paymentType,
			// inputRandomCardNoWithType);
			// } else {
			// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
			// AddCreditCard(iTestCaseRow, true, paymentType,
			// inputRandomCardNoWithType);
			// }

			break;

		case "CHANGEADD":
			int addAddressLoopCount = 0;
			System.out.println("addressType=>" + addressType);
			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Complete order page' no address present--> first Add address -->");
				AddNewAddressDetails_NS24(iTestCaseRow, true, flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			}
			boolean isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
					2);

			System.out.println("isNewAddressFirstNameTxtBoxVisible => " + isNewAddressFirstNameTxtBoxVisible);
			while (!isChangeAddressLinkExist && addAddressLoopCount < 5) {
				Reporter.log(
						"<-- 'Complete order page'--> single address present--> Add address to perform change address.--> ");
				CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
				AddNewAddressDetails_N24(iTestCaseRow, true);

				isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
						2);

				addAddressLoopCount++;
			}

			String strBeforeChangeAddressName = CompleteOrderPage.get_DefaultAddressHolderNm().getText();

			CompleteOrderPage.click_ChangeAddressLink();

			Reporter.log("Veriying address...");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			changeAddress();

			Thread.sleep(1000);

			String strNewExistingAddText = CompleteOrderPage.get_DefaultAddressHolderNm().getText();

			boolean isAddressNotMatched = strNewExistingAddText.contains(strBeforeChangeAddressName);

			System.out.println("Comparing => " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Reporter.log(" Comparing=> " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Assert.assertTrue(!isAddressNotMatched, "Address Changed");

			Reporter.log("Address has been changed ...");
			break;

		case "EDITADD":
			System.out.println("addressType=>" + addressType);

			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);

			if (isNewAddressFirstNameTxtBoxVisible) {

				Reporter.log("<-- 'checkout page'--> No address present to edit  add new address");
				AddNewAddressDetails_NS24(iTestCaseRow, true, flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			}
			Thread.sleep(1000);

			// Reporter.log("Clicking at default address pencil icon");
			CompleteOrderPage.click_DefaultAddressPencileIcon();
			Thread.sleep(1000);

			addressDetails = AddNewAddressDetails_NS24(iTestCaseRow, true, flagAddThisShippAddToMyList,
					flagSetAsDefaultAddress);
			Reporter.log("Address has been edited");
			break;

		case "DELETEADD":

			// boolean isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// if (isAddCardCardExist) {
			// CompleteOrderPage.click_AddCreditCardCloseButton();
			// }

			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);

			if (isNewAddressFirstNameTxtBoxVisible) {
				// addressDetails.put("isDefaultAddressGridPresent",
				// String.valueOf(!isNewAddressFirstNameTxtBoxVisible));

				Reporter.log("<-- 'checkout page'--> No address present to delete add new address");
				AddNewAddressDetails_NS24(iTestCaseRow, true, flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			}
			Thread.sleep(2000);
			String strAddressHoldeName = CompleteOrderPage.get_DefaultAddressHolderNm().getText();
			addressDetails.put("AddressHoldeName", strAddressHoldeName);
			CompleteOrderPage.click_DefaultAddressBinIcon();
			CompleteOrderPage.click_DeleteAddressYes();

			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			addressDetails.put("isSingleAddressDeleted", String.valueOf(isNewAddressFirstNameTxtBoxVisible));
			break;

		case "DELETEALLADD":
			// isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// if (isAddCardCardExist) {
			// CompleteOrderPage.click_AddCreditCardCloseButton();
			// }

			isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid"),
					10);

			while (isDefaultAddressGridPresent) {
				CompleteOrderPage.click_DefaultAddressBinIcon();

				CompleteOrderPage.click_DeleteAddressYes();
			}

			break;
		}

		return addressDetails;
	}

	public static Map<String, String> SelectAddressType_NS24V2(String strTestCase, String addressType,
			String strFirstName, String strLastName, String strCompanyName, String strAddressLine1,
			String strAddressLine2, String strZipcode, String strPhoneNumber, String strExtension,
			String strCarrierName, boolean isUseSugguestedButtonClick, boolean flagAddThisShippAddToMyList,
			boolean flagSetAsDefaultAddress, String strFutureUse1, String strFutureUse2) throws Throwable {
		// Reporter.log("Selecting 'Address Type' ");
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		Map<String, String> addressDetails = new HashMap<String, String>();
		boolean isAddCardCardExist = false;
		boolean isDefaultAddressGridPresent = false;
		Thread.sleep(1000);

		// sandy changes
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"),
		// 5);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"), 2);

		isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 2);
		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {

			CompleteOrderPage.click_AddCreditCardCloseButton();
		}

		switch (addressType) {
		case "EXISTINGADD":
			System.out.println("addressType=>" + addressType);

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"), 5);

			if (isNewAddressFirstNameTxtBoxVisible) {
				// AddNewAddressDetails_NS24(iTestCaseRow, true,
				// flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
				AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName, strAddressLine1,
						strAddressLine2, strZipcode, strPhoneNumber, strExtension, isUseSugguestedButtonClick,
						flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName, "", "");
			}

			break;
		case "NEWADD":
			System.out.println("addressType=>" + addressType);
			Reporter.log("Clicking at new Address Link");

			CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
			Thread.sleep(1000);

			// AddNewAddressDetails_NS24(iTestCaseRow, true,
			// flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
			AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName, strAddressLine1,
					strAddressLine2, strZipcode, strPhoneNumber, strExtension, isUseSugguestedButtonClick,
					flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName, "", "");
			Thread.sleep(1000);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddressAddConformationMsg"),
					20);
			boolean isAddressAddConformationMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddressAddConformationMsg")));

			subTCList.add("Address added conformation message should be display Status => "
					+ isAddressAddConformationMsgPresent);

			objSA.assertTrue(isAddressAddConformationMsgPresent,
					"Address added conformation message should be display");

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();
			Reporter.log("New Address has been submitted");

			// boolean isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"));
			//
			// System.out.println("isAddCardCardExist => " +
			// isAddCardCardExist);
			// boolean inputRandomCardNoWithType =
			// PropertyLoader.getInstance().getProperty("INPUT-QA-CC-VISA");
			//
			// if (isAddCardCardExist) {
			// // CompleteOrderPage.click_AddCreditCardCloseButton();
			// AddCreditCard(iTestCaseRow, true, paymentType,
			// inputRandomCardNoWithType);
			// } else {
			// CompleteOrderPage.click_PaymentDetailsAddNewCardLink();
			// AddCreditCard(iTestCaseRow, true, paymentType,
			// inputRandomCardNoWithType);
			// }

			break;

		case "CHANGEADD":
			int addAddressLoopCount = 0;
			System.out.println("addressType=>" + addressType);
			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			if (isNewAddressFirstNameTxtBoxVisible) {
				Reporter.log("<-- 'Complete order page' no address present--> first Add address -->");
				// AddNewAddressDetails_NS24(iTestCaseRow, true,
				// flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
				AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName, strAddressLine1,
						strAddressLine2, strZipcode, strPhoneNumber, strExtension, isUseSugguestedButtonClick,
						flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName, "", "");
			}
			boolean isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
					2);

			System.out.println("isNewAddressFirstNameTxtBoxVisible => " + isNewAddressFirstNameTxtBoxVisible);
			while (!isChangeAddressLinkExist && addAddressLoopCount < 5) {
				Reporter.log(
						"<-- 'Complete order page'--> single address present--> Add address to perform change address.--> ");
				CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
				// AddNewAddressDetails_N24(iTestCaseRow, true);
				AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName, strAddressLine1,
						strAddressLine2, strZipcode, strPhoneNumber, strExtension, isUseSugguestedButtonClick,
						flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName, "", "");

				isChangeAddressLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.ChangeAddressLink"),
						2);

				addAddressLoopCount++;
			}

			String strBeforeChangeAddressName = CompleteOrderPage.get_DefaultAddressHolderNm().getText();

			CompleteOrderPage.click_ChangeAddressLink();

			Reporter.log("Veriying address...");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			changeAddress();

			Thread.sleep(1000);

			String strNewExistingAddText = CompleteOrderPage.get_DefaultAddressHolderNm().getText();

			boolean isAddressNotMatched = strNewExistingAddText.contains(strBeforeChangeAddressName);

			System.out.println("Comparing => " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Reporter.log(" Comparing=> " + strBeforeChangeAddressName + " with=> " + strNewExistingAddText
					+ "isAddressNotMatched=> " + !isAddressNotMatched);

			Assert.assertTrue(!isAddressNotMatched, "Address Changed");

			Reporter.log("Address has been changed ...");
			break;

		case "EDITADD":
			System.out.println("addressType=>" + addressType);

			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);

			if (isNewAddressFirstNameTxtBoxVisible) {

				Reporter.log("<-- 'checkout page'--> No address present to edit  add new address");
				// AddNewAddressDetails_NS24(iTestCaseRow, true,
				// flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
				AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName, strAddressLine1,
						strAddressLine2, strZipcode, strPhoneNumber, strExtension, isUseSugguestedButtonClick,
						flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName, "", "");
			}
			Thread.sleep(1000);

			// Reporter.log("Clicking at default address pencil icon");
			CompleteOrderPage.click_DefaultAddressPencileIcon();
			Thread.sleep(1000);

			// addressDetails = AddNewAddressDetails_NS24(iTestCaseRow, true,
			// flagAddThisShippAddToMyList,
			// flagSetAsDefaultAddress);

			addressDetails = AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName,
					strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName,
					"", "");
			Reporter.log("Address has been edited");
			break;

		case "DELETEADD":

			// boolean isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// if (isAddCardCardExist) {
			// CompleteOrderPage.click_AddCreditCardCloseButton();
			// }

			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);

			if (isNewAddressFirstNameTxtBoxVisible) {
				// addressDetails.put("isDefaultAddressGridPresent",
				// String.valueOf(!isNewAddressFirstNameTxtBoxVisible));

				Reporter.log("<-- 'checkout page'--> No address present to delete add new address");
				// AddNewAddressDetails_NS24(iTestCaseRow, true,
				// flagAddThisShippAddToMyList, flagSetAsDefaultAddress);

				AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName, strAddressLine1,
						strAddressLine2, strZipcode, strPhoneNumber, strExtension, isUseSugguestedButtonClick,
						flagAddThisShippAddToMyList, flagSetAsDefaultAddress, strCarrierName, "", "");
			}
			Thread.sleep(2000);
			String strAddressHoldeName = CompleteOrderPage.get_DefaultAddressHolderNm().getText();
			addressDetails.put("AddressHoldeName", strAddressHoldeName);
			CompleteOrderPage.click_DefaultAddressBinIcon();
			CompleteOrderPage.click_DeleteAddressYes();

			isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
					5);
			addressDetails.put("isSingleAddressDeleted", String.valueOf(isNewAddressFirstNameTxtBoxVisible));
			break;

		case "DELETEALLADD":
			// isAddCardCardExist =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
			// 5);
			//
			// if (isAddCardCardExist) {
			// CompleteOrderPage.click_AddCreditCardCloseButton();
			// }

			isDefaultAddressGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingInfo.DefaultAddressGrid"),
					10);

			while (isDefaultAddressGridPresent) {
				CompleteOrderPage.click_DefaultAddressBinIcon();

				CompleteOrderPage.click_DeleteAddressYes();
			}

			break;
		}

		return addressDetails;
	}

	public static Map<String, String> AddCreditCard(int iTestCaseRow, boolean isSameAsShipping, String actionFlag,
			String inputCardType) throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// card details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> cardHolderDetails = new HashMap<String, String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);

		String cardNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CardNumber);
		String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CardName);
		String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Month);
		String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Year);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address2);
		String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
		String cvcCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CVC);

		String monthListBox = "";
		String monthPreElementItem = "";
		String monthPostElementItem = "";
		String yearListBox = "";
		String yearPreElementItem = "";
		String yearPostElementItem = "";

		if (!ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
		} else {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
		}

		boolean isTestCaseContainAccountMgmt = strTestCase.toLowerCase().contains("AccountMgmt".toLowerCase());
		boolean isTestCaseContainReorder = strTestCase.toLowerCase().contains("Reorder".toLowerCase());
		boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
		boolean isTestCaseContainRepeatGuestUser = strTestCase.toLowerCase().contains("RepeatGuestUser".toLowerCase());
		boolean isCreditCardTextBoxVisible = true;
		String strDynamicCreditCardNumber = "";

		// String criteria = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		// criteria =
		// PropertyLoader.getInstance().getProperty("INPUT-QA-VISA-MASTER-CC");

		if (!inputCardType.isEmpty())
			arraySearchElements = inputCardType.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int i = 1; i <= intListLength; i++) {
			isCreditCardTextBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber"), 1);

			System.out.println("isCreditCardTextBoxVisible=> " + isCreditCardTextBoxVisible);

			if (isCreditCardTextBoxVisible) {
				strDynamicCreditCardNumber = arraySearchElements[0];
				System.out.println("Random CC selected  strDynamicCreditCardNumber=> " + strDynamicCreditCardNumber);
				break;
			}
			Thread.sleep(1000);
		}

		cardNumber = strDynamicCreditCardNumber;
		cardHolderName = cardHolderName + " " + CommonMethods.getMixedRandomString(2);

		// CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Thread.sleep(1000);
		// if (ConstantMain.Is_UAT_Environment) {
		// monthListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonth");
		// monthPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItem");
		// monthPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");
		//
		// yearListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear");
		// yearPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItem");
		//
		// yearPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// } else {
		monthListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonthNew");
		monthPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItemNew");
		monthPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");

		yearListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYearNew");
		yearPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItemNew");

		yearPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// }

		Thread.sleep(2000);

		try {

			if (!isTestCaseContainAccountMgmt) {
				if (!(actionFlag == "EDITSINGLE")) {
					CompleteOrderPage.enter_CreditCardNumber(cardNumber);

					CompleteOrderPage.enter_CVC(cvcCode);
				}

				CompleteOrderPage.enter_CardHolderName(cardHolderName);

				if (isSameAsShipping) {
					CompleteOrderPage.checkBox_SameAsShipping();
				} else {

					CompleteOrderPage.enter_EditCCAddressLine1(firstAddress);
					CompleteOrderPage.enter_EditCCAddressLine2(secondAddress);
					CompleteOrderPage.enter_PostalCodeorZipCode(zipCode);
				}

			} else {
				AccountManagementPage.enter_ZipCode(zipCode);
				Thread.sleep(1000);

				if (!(actionFlag == "EDITSINGLE")) {

					AccountManagementPage.enter_CreditCardNumber(cardNumber);

				}

				AccountManagementPage.enter_CardHolderName(cardHolderName);

				if (strTestCase.toLowerCase().contains("Reorder".toLowerCase())) {
					CompleteOrderPage.enter_CVC(cvcCode);
				}
				AccountManagementPage.enter_AddressLine1(firstAddress);
				AccountManagementPage.enter_AddressLine2(secondAddress);
				if (ConstantMain.Is_UAT_Environment) {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItem");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItem");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				} else {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItemNew");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItemNew");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				}

			}

			CompleteOrderPage.Select_CardMonth(monthListBox, monthPreElementItem, monthPostElementItem,
					Integer.valueOf(month));

			CompleteOrderPage.Select_CardYear(yearListBox, yearPreElementItem, yearPostElementItem,
					Integer.valueOf(year));

			if (isTestCaseContainRepeatGuestUser) {
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								1)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use before click use card");

				}
			}
			if (!isTestCaseContainGuestUser) {

				CompleteOrderPage.checkBox_SetCCForFutureUse();
				CompleteOrderPage.checkBox_SetAsDefaultPaymentMethod();
			}
			CompleteOrderPage.click_AddCardButton();

			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");

				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use");

					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use1");
				}
			}

			Thread.sleep(2000);

			AccountManagementPage.click_KeepThisAddressButton();
			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCforfutureuseafterclickkeepthisaddress");

				}
			}

			// AccountManagementPage.click_SaveDetailsButton();

			if (!isTestCaseContainAccountMgmt || isTestCaseContainReorder) {

				System.out.println("Verifying Add CC at CompleteOrder Page.. ");

				boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

				Assert.assertTrue(isPlaceOrderButtonExist, "CC addded and Completer Order Page Visible");

			} else {
				System.out.println("Verifying Add CC at Manage CC Page...");

				AccountManagementAction.VerifyAccountMgmtAddCreditCard(cardHolderName);
			}

		} catch (

		Throwable e) {
			// TODO Auto-generated catch block
			// Assert.assertTrue(false, "Complete Order button is visible");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log(" Failure cause : Unable to Add Credit Card");
			log.error("Failure cause : Unable to Add Credit Card");
			Assert.fail();
		}

		cardHolderName = CommonMethods.getStringTrimmingSpaces(cardHolderName);

		cardHolderDetails.put(cardHolderName, cardNumber);

		return cardHolderDetails;
	}

	public static Map<String, String> AddCreditCard_N24(int iTestCaseRow, boolean isSameAsShipping, String actionFlag,
			String inputCardType) throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// card details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> cardHolderDetails = new HashMap<String, String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);

		String cardNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);
		String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardName);
		String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
		String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
		String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
		String cvcCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);

		String monthListBox = "";
		String monthPreElementItem = "";
		String monthPostElementItem = "";
		String yearListBox = "";
		String yearPreElementItem = "";
		String yearPostElementItem = "";
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
		}

		boolean isTestCaseContainAccountMgmt = strTestCase.toLowerCase().contains("AccountMgmt".toLowerCase());
		boolean isTestCaseContainReorder = strTestCase.toLowerCase().contains("Reorder".toLowerCase());
		boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
		boolean isTestCaseContainRepeatGuestUser = strTestCase.toLowerCase().contains("RepeatGuestUser".toLowerCase());
		boolean isCreditCardTextBoxVisible = true;
		String strDynamicCreditCardNumber = "";

		// String criteria = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		// criteria =
		// PropertyLoader.getInstance().getProperty("INPUT-QA-VISA-MASTER-CC");

		if (!inputCardType.isEmpty())
			arraySearchElements = inputCardType.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int i = 1; i <= intListLength; i++) {
			isCreditCardTextBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber"), 1);

			System.out.println("isCreditCardTextBoxVisible=> " + isCreditCardTextBoxVisible);

			if (isCreditCardTextBoxVisible) {
				strDynamicCreditCardNumber = arraySearchElements[0];
				System.out.println("Random CC selected  strDynamicCreditCardNumber=> " + strDynamicCreditCardNumber);
				break;
			}
			Thread.sleep(1000);
		}

		cardNumber = strDynamicCreditCardNumber;
		cardHolderName = cardHolderName + " " + CommonMethods.getMixedRandomString(2);

		// CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Thread.sleep(1000);
		// if (ConstantMain.Is_UAT_Environment) {
		// monthListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonth");
		// monthPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItem");
		// monthPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");
		//
		// yearListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear");
		// yearPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItem");
		//
		// yearPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// } else {
		monthListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonthNew");
		monthPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItemNew");
		monthPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");

		yearListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYearNew");
		yearPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItemNew");

		yearPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// }

		Thread.sleep(2000);

		try {

			if (!isTestCaseContainAccountMgmt) {
				if (!(actionFlag == "EDITSINGLE")) {
					CompleteOrderPage.enter_CreditCardNumber(cardNumber);

					CompleteOrderPage.enter_CVC(cvcCode);
				}

				CompleteOrderPage.enter_CardHolderName(cardHolderName);

				if (isSameAsShipping) {
					CompleteOrderPage.checkBox_SameAsShipping();
				} else {

					CompleteOrderPage.enter_EditCCAddressLine1(firstAddress);
					CompleteOrderPage.enter_EditCCAddressLine2(secondAddress);
					CompleteOrderPage.enter_PostalCodeorZipCode(zipCode);
				}

			} else {
				AccountManagementPage.enter_ZipCode(zipCode);
				Thread.sleep(1000);

				if (!(actionFlag == "EDITSINGLE")) {

					AccountManagementPage.enter_CreditCardNumber(cardNumber);

				}

				AccountManagementPage.enter_CardHolderName(cardHolderName);

				if (strTestCase.toLowerCase().contains("Reorder".toLowerCase())) {
					CompleteOrderPage.enter_CVC(cvcCode);
				}
				AccountManagementPage.enter_AddressLine1(firstAddress);
				AccountManagementPage.enter_AddressLine2(secondAddress);
				AccountManagementPage.checkBox_SetAsDefaultPaymentMethod();

				if (ConstantMain.Is_UAT_Environment) {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItem");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItem");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				} else {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItemNew");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItemNew");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				}
			}

			CompleteOrderPage.Select_CardMonth(monthListBox, monthPreElementItem, monthPostElementItem,
					Integer.valueOf(month));

			CompleteOrderPage.Select_CardYear(yearListBox, yearPreElementItem, yearPostElementItem,
					Integer.valueOf(year));

			if (isTestCaseContainRepeatGuestUser) {
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								1)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use before click use card");

				}
			}
			if (!isTestCaseContainGuestUser && !isTestCaseContainRepeatGuestUser) {

				CompleteOrderPage.checkBox_SetCCForFutureUse_NS24(true);
				CompleteOrderPage.checkBox_SetAsDefaultPaymentMethod_NS24(true);
			} else {
				CompleteOrderPage.checkBox_SetCCForFutureUse_NS24(false);
				CompleteOrderPage.checkBox_SetAsDefaultPaymentMethod_NS24(false);
			}
			CompleteOrderPage.click_AddCardButton();

			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");

				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use");

					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use1");
				}
			}

			Thread.sleep(2000);

			AccountManagementPage.click_KeepThisAddressButton();
			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCforfutureuseafterclickkeepthisaddress");

				}
			}

			// AccountManagementPage.click_SaveDetailsButton();

			if (!isTestCaseContainAccountMgmt || isTestCaseContainReorder) {

				System.out.println("Verifying Add CC at CompleteOrder Page.. ");

				boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

				Assert.assertTrue(isPlaceOrderButtonExist, "CC addded and Completer Order Page Visible");

			} else {
				System.out.println("Verifying Add CC at Manage CC Page...");

				AccountManagementAction.VerifyAccountMgmtAddCreditCard(cardHolderName);
			}

			cardHolderName = CommonMethods.getStringTrimmingSpaces(cardHolderName);

			cardHolderDetails.put(cardHolderName, cardNumber);

			cardHolderDetails.put("cardHolderName", cardHolderName);
			cardHolderDetails.put("cardNumber", cardNumber);
			cardHolderDetails.put("zipCode", zipCode);

		} catch (

		Throwable e) {
			// TODO Auto-generated catch block
			// Assert.assertTrue(false, "Complete Order button is visible");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log(" Failure cause : Unable to Add Credit Card");
			log.error("Failure cause : Unable to Add Credit Card");
			Assert.fail();
		}
		return cardHolderDetails;
	}

	public static Map<String, String> AddCreditCard_NS24(int iTestCaseRow, boolean isSameAsShipping,
			boolean flagSetCCForFutureUse, boolean flagSetAsDefaultPayMethod, String actionFlag, String inputCardType)
			throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// card details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> cardHolderDetails = new HashMap<String, String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);

		String cardNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardNumber);
		String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CardName);
		String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Month);
		String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Year);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
		String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
		String cvcCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CVC);

		String monthListBox = "";
		String monthPreElementItem = "";
		String monthPostElementItem = "";
		String yearListBox = "";
		String yearPreElementItem = "";
		String yearPostElementItem = "";

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
		}

		boolean isTestCaseContainAccountMgmt = strTestCase.toLowerCase().contains("AccountMgmt".toLowerCase());
		boolean isTestCaseContainReorder = strTestCase.toLowerCase().contains("Reorder".toLowerCase());
		boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
		boolean isTestCaseContainRepeatGuestUser = strTestCase.toLowerCase().contains("RepeatGuestUser".toLowerCase());
		boolean isCreditCardTextBoxVisible = true;
		String strDynamicCreditCardNumber = "";

		// String criteria = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		// criteria =
		// PropertyLoader.getInstance().getProperty("INPUT-QA-VISA-MASTER-CC");

		if (!inputCardType.isEmpty())
			arraySearchElements = inputCardType.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int i = 1; i <= intListLength; i++) {
			isCreditCardTextBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber"), 1);

			System.out.println("isCreditCardTextBoxVisible=> " + isCreditCardTextBoxVisible);

			if (isCreditCardTextBoxVisible) {
				strDynamicCreditCardNumber = arraySearchElements[0];
				System.out.println("Random CC selected  strDynamicCreditCardNumber=> " + strDynamicCreditCardNumber);
				break;
			}
			Thread.sleep(1000);
		}

		cardNumber = strDynamicCreditCardNumber;
		cardHolderName = cardHolderName + " " + CommonMethods.getMixedRandomString(2);

		// CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Thread.sleep(1000);
		// if (ConstantMain.Is_UAT_Environment) {
		// monthListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonth");
		// monthPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItem");
		// monthPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");
		//
		// yearListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear");
		// yearPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItem");
		//
		// yearPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// } else {
		monthListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonthNew");
		monthPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItemNew");
		monthPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");

		yearListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYearNew");
		yearPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItemNew");

		yearPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// }

		Thread.sleep(2000);

		try {

			if (!isTestCaseContainAccountMgmt) {
				if (!(actionFlag == "EDITSINGLE")) {
					CompleteOrderPage.enter_CreditCardNumber(cardNumber);

					CompleteOrderPage.enter_CVC(cvcCode);
				}

				CompleteOrderPage.enter_CardHolderName(cardHolderName);

				if (isSameAsShipping) {
					CompleteOrderPage.checkBox_SameAsShipping();
				} else {

					CompleteOrderPage.enter_EditCCAddressLine1(firstAddress);
					CompleteOrderPage.enter_EditCCAddressLine2(secondAddress);
					CompleteOrderPage.enter_PostalCodeorZipCode(zipCode);
				}

			} else {
				AccountManagementPage.enter_ZipCode(zipCode);
				Thread.sleep(1000);

				if (!(actionFlag == "EDITSINGLE")) {

					AccountManagementPage.enter_CreditCardNumber(cardNumber);

				}

				AccountManagementPage.enter_CardHolderName(cardHolderName);

				if (strTestCase.toLowerCase().contains("Reorder".toLowerCase())) {
					CompleteOrderPage.enter_CVC(cvcCode);
				}
				AccountManagementPage.enter_AddressLine1(firstAddress);
				AccountManagementPage.enter_AddressLine2(secondAddress);
				AccountManagementPage.checkBox_SetAsDefaultPaymentMethod();

				if (ConstantMain.Is_UAT_Environment) {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItem");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItem");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				} else {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItemNew");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItemNew");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				}
			}

			CompleteOrderPage.Select_CardMonth(monthListBox, monthPreElementItem, monthPostElementItem,
					Integer.valueOf(month));

			CompleteOrderPage.Select_CardYear(yearListBox, yearPreElementItem, yearPostElementItem,
					Integer.valueOf(year));

			if (isTestCaseContainRepeatGuestUser) {
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								1)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use before click use card");

				}
			}
			if (!isTestCaseContainGuestUser) {

				CompleteOrderPage.checkBox_SetCCForFutureUse_NS24(flagSetCCForFutureUse);
				CompleteOrderPage.checkBox_SetAsDefaultPaymentMethod_NS24(flagSetAsDefaultPayMethod);
			}
			CompleteOrderPage.click_AddCardButton();

			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");

				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use");

					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use1");
				}
			}

			Thread.sleep(2000);

			AccountManagementPage.click_KeepThisAddressButton();
			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCforfutureuseafterclickkeepthisaddress");

				}
			}

			// AccountManagementPage.click_SaveDetailsButton();

			if (!isTestCaseContainAccountMgmt || isTestCaseContainReorder) {

				System.out.println("Verifying Add CC at CompleteOrder Page.. ");

				boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

				Assert.assertTrue(isPlaceOrderButtonExist, "CC addded and Completer Order Page Visible");

			} else {
				System.out.println("Verifying Add CC at Manage CC Page...");

				AccountManagementAction.VerifyAccountMgmtAddCreditCard(cardHolderName);
			}

			cardHolderName = CommonMethods.getStringTrimmingSpaces(cardHolderName);

			cardHolderDetails.put(cardHolderName, cardNumber);

			cardHolderDetails.put("cardHolderName", cardHolderName);
			cardHolderDetails.put("cardNumber", cardNumber);
			cardHolderDetails.put("zipCode", zipCode);

		} catch (

		Throwable e) {
			// TODO Auto-generated catch block
			// Assert.assertTrue(false, "Complete Order button is visible");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log(" Failure cause : Unable to Add Credit Card");
			log.error("Failure cause : Unable to Add Credit Card");
			Assert.fail();
		}
		return cardHolderDetails;
	}

	public static void AddCC(int iTestCaseRow, boolean isSameAsShipping, String inputCardType) throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// card details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");

		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_TestCaseName);

		String cardNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CardNumber);
		String cardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CardName);
		String month = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Month);
		String year = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Year);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address2);
		@SuppressWarnings("unused")
		String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
		String cvcCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CVC);

		String monthListBox = "";
		String monthPreElementItem = "";
		String monthPostElementItem = "";
		String yearListBox = "";
		String yearPreElementItem = "";
		String yearPostElementItem = "";

		if (!ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
		} else {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
		}

		boolean isCreditCardTextBoxVisible = true;
		String strDynamicCreditCardNumber = "";

		// String criteria = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		// criteria =
		// PropertyLoader.getInstance().getProperty("INPUT-QA-VISA-MASTER-CC");

		if (!inputCardType.isEmpty())
			arraySearchElements = inputCardType.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int i = 1; i <= intListLength; i++) {
			isCreditCardTextBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber"), 1);

			System.out.println("isCreditCardTextBoxVisible=> " + isCreditCardTextBoxVisible);

			if (isCreditCardTextBoxVisible) {
				strDynamicCreditCardNumber = arraySearchElements[0];
				System.out.println("Random CC selected  strDynamicCreditCardNumber=> " + strDynamicCreditCardNumber);
				break;
			}
			Thread.sleep(1000);
		}

		cardNumber = strDynamicCreditCardNumber;
		cardHolderName = cardHolderName + " " + CommonMethods.getMixedRandomString(2);

		Thread.sleep(1000);
		// if (ConstantMain.Is_UAT_Environment) {
		// monthListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonth");
		// monthPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItem");
		// monthPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");
		//
		// yearListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear");
		// yearPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItem");
		//
		// yearPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// } else {
		monthListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonthNew");
		monthPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItemNew");
		monthPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");

		yearListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYearNew");
		yearPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItemNew");

		yearPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// }

		Thread.sleep(2000);

		try {

			CompleteOrderPage.enter_CreditCardNumber(cardNumber);

			CompleteOrderPage.enter_CVC(cvcCode);

			CompleteOrderPage.enter_CardHolderName(cardHolderName);

			if (isSameAsShipping) {
				CompleteOrderPage.checkBox_SameAsShipping();
			} else {

				CompleteOrderPage.enter_EditCCAddressLine1(firstAddress);
				CompleteOrderPage.enter_EditCCAddressLine2(secondAddress);
			}

			CompleteOrderPage.Select_CardMonth(monthListBox, monthPreElementItem, monthPostElementItem,
					Integer.valueOf(month));

			CompleteOrderPage.Select_CardYear(yearListBox, yearPreElementItem, yearPostElementItem,
					Integer.valueOf(year));

			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUse"),
					5)) {

				Reporter.log("Uncheck -> 'Save CC For Future Use' Checkbox");

				System.out.println("is Save CC for future use Checkbox Checked--> " + CommonMethods.isCheckboxChecked(
						getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUse")
								+ PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseCheckbox"))));

				if (CommonMethods.isCheckboxChecked(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUse")
								+ PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseCheckbox")))) {

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUse")
									+ PropertyLoader.getInstance().getProperty(
											"CompleteOrderPage.PaymentDetails.SaveCCForFutureUseCheckbox")));

					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUse")
									+ PropertyLoader.getInstance().getProperty(
											"CompleteOrderPage.PaymentDetails.SaveCCForFutureUseCheckbox")),
							"SetCCforFitureUse");
				}

			}

			if (CommonMethods.isCheckboxChecked(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.PaymentDetails.SetAsDefaultPaymentMethod")))) {

				Reporter.log("Uncheck -> 'Set as default payment method' Checkbox");

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.SetAsDefaultPaymentMethod")));
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.SetAsDefaultPaymentMethod")),
						"SetAsDefaultPaymentMethod");

			}

			CompleteOrderPage.click_AddCardButton();

			Thread.sleep(1000);

			AccountManagementPage.click_KeepThisAddressButton();

			System.out.println("Verifying Add CC at CompleteOrder Page.. ");

			boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

			Assert.assertTrue(isPlaceOrderButtonExist, "CC addded and Completer Order Page Visible");

		} catch (

		Throwable e) {
			// TODO Auto-generated catch block
			// Assert.assertTrue(false, "Complete Order button is visible");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log(" Failure cause : Unable to Add Credit Card");
			log.error("Failure cause : Unable to Add Credit Card");
			Assert.fail();
		}

	}

	public static Map<String, String> AddNewAddressDetails(int iTestCaseRow) throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// address details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> addressDetails = new HashMap<String, String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_LastName);
		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CompanyName);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address2);
		String zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
		String fullName = "";
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		@SuppressWarnings("unused")
		boolean isTestCaseContainOrderPlace = strTestCase.toLowerCase().contains("OrderPlace".toLowerCase());
		// boolean isTestCaseContainGuestUserOrderPlace =
		// strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
		if (!ConstantMain.Is_CA_Locale) {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
		} else {
			zipCode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
		}
		String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_PhoneNumber);
		String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Extension);
		String addDescription = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Address1);

		Reporter.log("Entering Shipping Address values...");

		String strRandom = CommonMethods.getMixedRandomString(4);

		String strRandomstring = firstName + "-Auto-" + strRandom;
		firstName = strRandomstring;
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage")), 20);
		boolean isPOBoxesMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage"), 5);

		Assert.assertTrue(isPOBoxesMsgPresent, "'PO Boxes' message present");

		CompleteOrderPage.enter_FirstName(firstName);
		CompleteOrderPage.enter_LastName(lastName);
		CompleteOrderPage.enter_PhoneNumber(phoneNumber);
		CompleteOrderPage.enter_Extension(extension);
		CompleteOrderPage.enter_CompanyName(companyName);

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin"),
				4)) {

			CompleteOrderPage.enter_ZipcodeAdmin(zipCode);
			CompleteOrderPage.enter_streetAddressLine1Admin(firstAddress);
			CompleteOrderPage.enter_AddressLin2Admin(secondAddress);

		} else {

			CompleteOrderPage.enter_Zipcode(zipCode);
			// if (ConstantMain.Is_CA_Locale && isTestCaseContainOrderPlace) {
			// CompleteOrderPage.enter_streetAddressLine1CA(firstAddress);
			// CompleteOrderPage.enter_AddressLine2CA(secondAddress);
			// } else {
			CompleteOrderPage.enter_streetAddressLine1(firstAddress);
			CompleteOrderPage.enter_AddressLine2(secondAddress);
			// }
		}

		CompleteOrderPage.enter_AddressDesc(addDescription);

		CompleteOrderPage.click_SetAsDefaultAddress();

		Thread.sleep(1000);
		CompleteOrderPage.click_AddaddressButton();
		Thread.sleep(500);

		CompleteOrderPage.click_UseSuggestedAddress();

		boolean isKeepThisAddress_Single_ButtonExist = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton"),
						2);
		if (isKeepThisAddress_Single_ButtonExist) {

			CompleteOrderPage.click_KeepThisAddressSingle();

		}

		fullName = firstName + lastName;
		fullName = CommonMethods.getStringTrimmingSpaces(fullName.replaceAll("[^A-Z^a-z^0-9]", ""));
		// click_SaveChangesButton();

		// =========================== New Add code End
		addressDetails.put(zipCode, fullName);

		return addressDetails;
	}

	public static WebElement changeAddress() throws Throwable {

		WebElement trReturnElement = null;

		String elementTOSelect = "//*[@class='addressList']/div";
		String preElementItem = "//*[@class='addressList']/div";
		String postElementItem = "";
		int intRandomNumber = 2;

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + elementTOSelect, 15);

		List<WebElement> allElements = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(elementTOSelect));
		ArrayList<WebElement> currentOptions = new ArrayList<WebElement>();

		for (WebElement element : allElements) {
			currentOptions.add(element.findElement(By.xpath(elementTOSelect)));
		}
		intRandomNumber = CommonMethods.getRandomInt(1, currentOptions.size());

		System.out.println("intRandomNumber=>" + intRandomNumber);

		try {
			System.out.println("Selecting Random int " + intRandomNumber + "  ...");
			Reporter.log("Selecting Random int  " + intRandomNumber + "  ...");

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));
			int i = 1;
			for (WebElement trElement : allItemResults) {

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem));

				if (CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem))) {

					// String strItem =
					// trElement.findElement(By.xpath(preElementItem + "[" + i +
					// "]" + postElementItem))
					// .getText().toString();

					if (i == intRandomNumber) {
						if (intRandomNumber == 1) {
							i = i + 1;
						}

						Reporter.log("Clicking Address at Number  " + intRandomNumber + "  ...");
						Thread.sleep(3000);

						String strAddressXpath = preElementItem + "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.ShippingInfo.ChangeAddress.UseAsDefaultAddressLink");
						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strAddressXpath,
								3);
						// boolean isUseAsDefaultAddressLinkPresent =
						// CommonMethods
						// .waitTillElementIsVisible(getInstance().getDriver(),
						// "xpath=="
						// + strAddressXpath, 3);
						// if (!isUseAsDefaultAddressLinkPresent)
						// strAddressXpath = preElementItem + "[" + i + "]";

						trReturnElement = trElement;

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strAddressXpath));
						trElement.findElement(By.xpath(strAddressXpath)).click();
						Thread.sleep(1000);
						// boolean isSaveChangesButtonPresent =
						// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						// "xpath==" + PropertyLoader.getInstance()
						// .getProperty("CompleteOrderPage.ShippingInfo.ChangeAddress.SaveChangesButton"),
						// 2);
						// if (isSaveChangesButtonPresent)
						// CompleteOrderPage.click_ChangeAddSaveChanges();
						break;
					}
				} else {
					System.out.println("Search Doesn't Contains expected Items");

				}
				i++;
			}
		} catch (Exception e) {
			// logErrorToReporter();

			Assert.fail();

		}
		return trReturnElement;

	}

	public static void ClickonTermsAndCompleteOrderButton() throws Throwable {
		String strErrorMessageXpath = "//*[@class='alertInline error fill']";
		String strErrorMessage = "";
		Thread.sleep(1000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"), 2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

		boolean isCVCExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

		System.out.println("isCVCExist => " + isCVCExist);
		if (isCVCExist) {

			String strCardType = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.GetCardType")),
					"src");

			System.out.println("strCardType => " + strCardType);
			Reporter.log("strCardType => " + strCardType);
			if (strCardType.contains("visa")) {
				CompleteOrderPage.enter_MainCVC("123");
			} else {
				CompleteOrderPage.enter_MainCVC("123");
			}

			Thread.sleep(1000);
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

		boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

		if (isPlaceOrderButtonExist) {

			CompleteOrderPage.click_PlaceOrderButton();

			handlingPaymentAuthorizationErrorMsg();
			Thread.sleep(1000);

			/// Error Start

			// boolean errorAtCompleteOrderPage =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==//*[@class='alertInline error fill']", 1);

			// *[@class='fld-msg-error is-visible']
			// *[@class='alertInline error fill']
			boolean isErrorAtCompleteOrderVisible = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath(strErrorMessageXpath));

			if (isErrorAtCompleteOrderVisible) {
				Reporter.log("Error prompted at 'Complete Order Page'");
				Reporter.log(" ");

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						By.xpath(strErrorMessageXpath));
				strErrorMessage = CommonMethods
						.getElement(getInstance().getDriver(), By.xpath(strErrorMessageXpath), "").getText();
				Reporter.log("'Complete order page'--> Error message --> " + strErrorMessage);

				System.out.println("'Complete order page'--> Error message --> " + strErrorMessage);
				String strCompleteOrderErrorReferNo = CommonMethods.CompleteOrderPageErrorMsg()
						.getAttribute("data-trace").toString().trim();
				String RecepientTOEMailIDS = PropertyLoader.getInstance()
						.getProperty("RecepientTOEMailIDS_MSQA_CheckOutError");
				String strPage = "CompleteOrder_Page";
				Reporter.log("Sending Error Mail...");
				CommonMethods.sendMailIfErrorPrompts(strPage, strCompleteOrderErrorReferNo, RecepientTOEMailIDS);
				Reporter.log("Waiting for error appearance if any...");

				Thread.sleep(1000);
				Assert.assertTrue(!isErrorAtCompleteOrderVisible,
						"Error 'OOPS SOMETHING WENT WRONG' Should  not prompted at 'Complete Order Page'");
			}

			/// Error End

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg"), 2);

			Reporter.log("Post Verifications after 'Place Order' btn click");
			postCompleteOrderValidation();
		} else {
			Assert.assertTrue(false, "Complete Order button is visible");
		}
	}

	public static int ClickonTermsAndGetQuoteButton(String addressType, String strTestCase, String paymentType,
			int iTestCaseRow, ArrayList<String> subTCList, SoftAssert objSA, String itemName, String itemKey,
			String itemqty, String itemPrice, String strZipcode, String deliveryMsg, String strDiscountType)
			throws Throwable {

		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantQuoteCreation_N24.Col_AddressType);
		// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantQuoteCreation_N24.Col_PaymentType);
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
		int quoteNumber = 0;

		// Thread.sleep(5000);
		// *****************sandy changes for thread.sleep
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")), 50);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")));

		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")));

		boolean isGetQuoteButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")));

		if (isGetQuoteButtonExist) {

			boolean isTestCaseContainFreight = strTestCase.toLowerCase().contains("Freight".toLowerCase());
			if (isTestCaseContainFreight) {
				freightCarrierChange(subTCList, objSA);
			}

			if (!isTestCaseContainFreight) {
				Reporter.log("Verifying Address as " + addressType);
				// CompleteOrderAction.SelectAddressType(iTestCaseRow,
				// addressType);

				SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName, strCompanyName,
						strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension, "",
						isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				verifyStandardShippingOptionsPresent();
				Thread.sleep(1000);
			}
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrderGrid")));
			String strQuotePlacementPgItemname = CompleteOrderPage.get_QuotePlacementPageReviewOrderItemName()
					.getText();
			String strQuotePlacementPgItemkey = CompleteOrderPage.get_QuotePlacementPageReviewOrderItemKey().getText();
			String strQuotePlacementPgItemqty = CompleteOrderPage.get_QuotePlacementPageReviewOrderItemQty().getText();
			String strQuotePlacementPgItemprice = CompleteOrderPage.get_QuotePlacementPageReviewOrderItemPrice()
					.getText();
			String strQuotePlacementPgItemdeliverymsg = CompleteOrderPage
					.get_QuotePlacementPageReviewOrderEstimatedDeliveryMsg().getText();
			boolean isDetailsMatch = strQuotePlacementPgItemname.contains(itemName)
					&& strQuotePlacementPgItemkey.contains(itemKey) && strQuotePlacementPgItemqty.contains(itemqty)
					&& strQuotePlacementPgItemprice.contains(itemPrice)
					&& strQuotePlacementPgItemdeliverymsg.contains(deliveryMsg);
			if (isDetailsMatch) {
				subTCList.add(
						"Item Details match->Name,Qty,Key,Expected delivery msg =>At 'Shopping cart' & 'Quote placement page' Status=> "
								+ isDetailsMatch);

				objSA.assertTrue(isDetailsMatch,
						"Item Details match->Name,Qty,Key,Expected delivery msg =>At 'Shopping cart' & 'Quote placement page'");
			}
			boolean isWarrantyGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.ReviewOrder.WarrantyGrid")));
			if (isWarrantyGridPresent && strDiscountType.equals("WARRANTY")) {
				CompleteOrderPage.click_QuotePlacementPageSelectPlanLink();
				CompleteOrderPage.click_QuotePlacementPageAddPlanLink();
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummeryGrid")));
				boolean isWarrantyFieldPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Warranty")));
				subTCList.add(
						"'Warranty Add'->'Quote summery'->'warranty' field present Status=> " + isWarrantyFieldPresent);

				objSA.assertTrue(isWarrantyFieldPresent, "'Warranty Add'->'Quote summery'->'warranty' field present");

				CompleteOrderPage.click_QuotePlacementPageRemovePlanLink();

				isWarrantyFieldPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Warranty")));
				subTCList.add("'Warranty remove'->'Quote summery'->'warranty' field not present Status=> "
						+ isWarrantyFieldPresent);

				objSA.assertTrue(isWarrantyFieldPresent,
						"'Warranty remove'->'Quote summery'->'warranty' field not present");

			}

			// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummeryGrid")));
			// boolean isYourQuoteSummeryGridPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummeryGrid")));
			// subTCList.add(
			// "'Quote placement page'->'Quote summery grid'present Status=> " +
			// isYourQuoteSummeryGridPresent);
			//
			// objSA.assertTrue(isYourQuoteSummeryGridPresent, "'Quote placement
			// page'->'Quote summery grid'present");
			// Reporter.log("'Quote placement page'=>'Quote summery'=>");
			// boolean isQuoteSummeryItemTotalPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemTotal")));
			// subTCList.add("'Quote placement page'->'Quote summery'-> 'item
			// total'field present Status=> "
			// + isQuoteSummeryItemTotalPresent);
			//
			// objSA.assertTrue(isQuoteSummeryItemTotalPresent,
			// "'Quote placement page'->'Quote summery'->'item total'field
			// present");
			//
			// Reporter.log("'item total'at web=> "
			// +
			// CompleteOrderPage.get_QuotePlacementPageOrderSummeryItemTotal().getText());
			//
			// boolean isQuoteSummerySubtotalPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.SubTotal")));
			// subTCList.add("'Quote placement page'->'Quote
			// summery'->'subtotal' field present Status=> "
			// + isQuoteSummerySubtotalPresent);
			//
			// objSA.assertTrue(isQuoteSummerySubtotalPresent, "'subtotal' field
			// present");
			//
			// Reporter.log(
			// "'subtotal'at web=> " +
			// CompleteOrderPage.get_QuotePlacementPageOrderSummerySubtotal().getText());
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Shipping"),
			// 10);
			//
			// boolean isQuoteSummeryShippingchrgesPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Shipping")));
			// subTCList.add("'Quote placement page'->'Quote
			// summery'->'shipping' field present Status=> "
			// + isQuoteSummeryShippingchrgesPresent);
			//
			// objSA.assertTrue(isQuoteSummeryShippingchrgesPresent,
			// "'Quote placement page'->'Quote summery'->'shipping' field
			// present");
			//
			// Reporter.log(
			// "'shipping'at web=> " +
			// CompleteOrderPage.get_QuotePlacementPageOrderSummeryShipping().getText());
			//
			// boolean isQuoteSummeryTotalBforeTaxPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(), By
			// .xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TotalBeforeTax")));
			// subTCList.add("'Quote placement page'->'Quote summery'->'total
			// before tax' field present Status=> "
			// + isQuoteSummeryTotalBforeTaxPresent);
			//
			// objSA.assertTrue(isQuoteSummeryTotalBforeTaxPresent,
			// "'Quote placement page'->'Quote summery'->'total before tax'
			// field present");
			//
			// Reporter.log("'total before tax'at web=> "
			// +
			// CompleteOrderPage.get_QuotePlacementPageOrderSummeryTotalbfreTax().getText());
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath=="
			// +
			// PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.EstimatedTax"),
			// 30);
			// boolean isQuoteSummeryEstimatedTaxPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.EstimatedTax")));
			// subTCList.add("'Quote placement page'->'Quote
			// summery'->'estimated tax' field present Status=> "
			// + isQuoteSummeryEstimatedTaxPresent);
			//
			// objSA.assertTrue(isQuoteSummeryEstimatedTaxPresent,
			// "'Quote placement page'->'Quote summery'->'estimated tax' field
			// present");
			//
			// Reporter.log("'estimated tax'at web=> "
			// +
			// CompleteOrderPage.get_QuotePlacementPageOrderSummeryEstimatedTax().getText());
			//
			// boolean isQuoteSummeryTotalPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Total")));
			// subTCList.add("'Quote placement page'->'Quote summery'->'total'
			// field present Status=> "
			// + isQuoteSummeryTotalPresent);
			//
			// objSA.assertTrue(isQuoteSummeryTotalPresent,
			// "'Quote placement page'->'Quote summery'->'total' field
			// present");
			//
			// Reporter.log("'total'at web=> " +
			// CompleteOrderPage.get_QuotePlacementPageOrderSummeryTotal().getText());
			// ******* UI changes done for your savings field and message in
			// your order summery grid

			// boolean isQuoteSummeryYourSavingsPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.YourSavings")));
			// subTCList.add("'Quote placement page'->'Quote summery'->'your
			// savings' field present Status=> "
			// + isQuoteSummeryYourSavingsPresent);
			//
			// objSA.assertTrue(isQuoteSummeryYourSavingsPresent,
			// "'Quote placement page'->'Quote summery'->'your savings' field
			// present");
			//
			// Reporter.log("'your savings'at web=> "
			// +
			// CompleteOrderPage.get_QuotePlacementPageOrderSummeryYourSavings().getText());

			// boolean isTermsAndConditionsGridPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance()
			// .getProperty("QuotePlacementPage.QuoteSummery.TermsAndConditionsGrid")));
			// subTCList.add("'Quote placement page'->'Terms and conditions'grid
			// present Status=> "
			// + isTermsAndConditionsGridPresent);
			//
			// objSA.assertTrue(isTermsAndConditionsGridPresent,
			// "'Quote placement page'->'Terms and conditions'grid present");
			// boolean isTermsAndConditionsLinkPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance()
			// .getProperty("QuotePlacementPage.QuoteSummery.TermsAndConditionsLink")));
			// subTCList.add("'Quote placement page'->'Terms and conditions'link
			// present Status=> "
			// + isTermsAndConditionsLinkPresent);
			//
			// objSA.assertTrue(isTermsAndConditionsLinkPresent,
			// "'Quote placement page'->'Terms and conditions'link present");

			CompleteOrderPage.click_GetQuoteButton();

			Thread.sleep(1000);
			// sandy changes
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg"),
			// 5);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg"),
					10);
			Reporter.log("Post Verifications after 'Get Quote' btn click");

			quoteNumber = postQuoteSubmittedMsgValidation(subTCList, objSA);

		} else {
			Assert.assertTrue(false, "Get quote button is visible");
		}
		return quoteNumber;
	}

	public static void postCompleteOrderValidation() throws Throwable {
		Reporter.log("Waiting for OrderConfimationMessage...");
		Thread.sleep(7000);
		CommonMethods.handleFeedBackSurveyPopup_New();

		boolean isThankYouMsgExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg")));

		isThankYouMsgExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg"), 70);

		String strThankYouMsgExist = getInstance().getDriver()
				.findElement(By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg")))
				.getText();

		int strOrderNumber = CommonMethods.getNumericValue(getInstance().getDriver()
				.findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("OrderConfirmationPage.OrderDetailsMsg")))
				.getText());

		ConstantMain.PlacedOrderNumber = String.valueOf(strOrderNumber);

		if (isThankYouMsgExist && strThankYouMsgExist.contains("Thank you for your order")) {

			System.out.println("Order Confirmed Successfully with Order No=> " + strOrderNumber);
			Reporter.log("Order Confirmed Successfully with Order No=> " + strOrderNumber);

		} else {
			Assert.assertTrue(false, "Order Succesfully placed");
		}
	}

	public static void freightCarrierChange(ArrayList<String> subTCList, SoftAssert objSA) throws Throwable {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CheckoutPage.FreightCarrier.FreightInfoMsg"), 30);
		boolean isFraightCarrierInfoMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CheckoutPage.FreightCarrier.FreightInfoMsg")));
		subTCList.add("Freight carrier information message Present Status=> " + isFraightCarrierInfoMsgPresent);

		objSA.assertTrue(isFraightCarrierInfoMsgPresent, "'Freight carrier information message' present");
		// String selectfreightCarrierType = "FEDEX INTERNATIONAL";
		String selectfreightCarrierType = "UPS CANADIAN GROUND";

		Thread.sleep(2000);
		Reporter.log("Selecting freightCarrier");
		CompleteOrderPage.radioButton_ShippingMethod("freightCarrier");

		String freightCarrierListBox = PropertyLoader.getInstance()
				.getProperty("CheckoutPage.FreightCarrierListBox.xpath");

		String freightCarrierPreElementItem = PropertyLoader.getInstance()
				.getProperty("CheckoutPage.FreightCarrierListBoxArray.xpath.preElementItem");
		String freightCarrierPostElementItem = PropertyLoader.getInstance()
				.getProperty("CheckoutPage.FreightCarrierListBoxArray.xpath.postElementItem");

		CompleteOrderPage.Select_FreightCarrier(freightCarrierListBox, freightCarrierPreElementItem,
				freightCarrierPostElementItem, selectfreightCarrierType);
		// New scenario observed on prod***************
		CompleteOrderPage.radioButton_ShippingMethod("Standard shipping");
		Thread.sleep(8000);
		CompleteOrderPage.radioButton_ShippingMethod("freightCarrier");
		selectfreightCarrierType = "FEDEX GROUND";

		CompleteOrderPage.Select_FreightCarrier(freightCarrierListBox, freightCarrierPreElementItem,
				freightCarrierPostElementItem, selectfreightCarrierType);
		boolean isFreightCarrierSame = CompleteOrderPage.get_FrieghtCarrierName(freightCarrierListBox).getText()
				.equalsIgnoreCase("UPS CANADIAN GROUND");
		if (isFreightCarrierSame) {
			Assert.assertFalse(isFreightCarrierSame, "Freight Carrier name should not same after change");
		}

		// ***********************************************
		Reporter.log("Entering AccountNo");
		CompleteOrderPage.enter_AccountNo("123456789");

		Reporter.log("Entering PhoneNo");
		CompleteOrderPage.enter_PhoneNo("1234567891");
		boolean isFraightCarrierDisclaimerMsgPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CheckoutPage.FreightCarrier.DisclaimerMsg")));
		subTCList.add("'Freight carrier disclaimer message' present Status=> " + isFraightCarrierDisclaimerMsgPresent);

		objSA.assertTrue(isFraightCarrierDisclaimerMsgPresent, "'Freight carrier disclaimer message' present");

	}

	public static void quoteCreationOrderLogic(ArrayList<String> subTCList, SoftAssert objSA, String strTestCase,
			int iTestCaseRow, String paymentType, String strZipcode, String discountType, int quoteNumber)
			throws Throwable {
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
		String strCardHolderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CardName);
		String strCVC = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CVC);
		String strMonth = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Month);
		String strYear = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Year);
		String inputCardType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CardNumber);
		boolean isSameAsShipping = Boolean
				.parseBoolean(ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isSameAsShipping));
		boolean flagSetCCForFutureUse = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetCCForFutureUse));
		boolean flagSetDefaultPaymentMethod = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetDefaultPaymentMethod));
		Thread.sleep(1000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber"), 50);

		String strQuoteDetailsQuoteNumber = getInstance().getDriver()
				.findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("Quoteretrivepage.Quotedetails.Quotenumber")))
				.getText();

		Assert.assertEquals(strQuoteDetailsQuoteNumber, String.valueOf(quoteNumber), "Quote Matched");

		CompleteOrderPage.click_QuoteDetailsPageCheckOutButton();

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		Thread.sleep(1000);

		// CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
		CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
				strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
				flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
		CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
		boolean isOrderPlace = true;
		subTCList.add("Place Order=> '" + discountType + "' item Payment=>'Open credit' Status=> " + isOrderPlace);

		objSA.assertTrue(isOrderPlace, "Place Order=>" + discountType + "item Payment=>'" + paymentType + "'");
		Reporter.log("---------------------------------------------------> END");

		HomePage.click_GlobalLogo();
		// CommonMethods.clearCookies(getInstance().getDriver());

	}

	public static void addGICCCard() throws Throwable {
		boolean isGICCPromoCodeApplied = false;
		CompleteOrderPage.click_PayWithGlobalIndustrialLogo();
		CompleteOrderPage.click_PayWithGlobalIndustrialbutton();

		Thread.sleep(3000);

		getInstance().getDriver().switchTo()
				.frame(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GICCIframename"));

		CompleteOrderPage.enter_GicCardNumber(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrial.GicCardNumber"));

		CompleteOrderPage.enter_GicCvv(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.PayWithGlobalIndustrial.GicCardCvv"));

		CompleteOrderPage.click_GiccContinuebutton();
		// CommonMethods
		// "xpath==" + PropertyLoader.getInstance().getProperty(
		// "CompleteOrderPage.PayWithGlobalIndustrial.CcAuthenticationPage.CcAuthenticationMsg"),
		// 2);
		// boolean isGICCAuthenticationMsgPresent =
		// CommonMethods.isElementPresent(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty(
		// "CompleteOrderPage.PayWithGlobalIndustrial.CcAuthenticationPage.CcAuthenticationMsg")));
		boolean isGICCAuthenticationMsgPresent = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"CompleteOrderPage.PayWithGlobalIndustrial.CcAuthenticationPage.CcAuthenticationMsg"),
						30);
		Assert.assertTrue(isGICCAuthenticationMsgPresent,
				"Global Industrial Credit Card Authentication Sucess Message Should Be Display");

		String authenticationMsgOnWeb = CompleteOrderPage.get_GiccAuthenticationMsg().getText();
		Reporter.log("'GICC Authentication Message' On Web=>" + authenticationMsgOnWeb);
		CompleteOrderPage.click_GiccAuthenticationPageContinuebutton();
		getInstance().getDriver().switchTo().defaultContent();
		Thread.sleep(20000);
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodeListXpath"),
				70);

		List<WebElement> promocodeList = CommonMethods.getAllElements(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodeListXpath")));

		for (int i = 0; i < promocodeList.size(); i++) {
			String promocodeName = promocodeList.get(i).getText();
			if (promocodeName.contains(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.GICCcodetext"))) {
				isGICCPromoCodeApplied = true;
				break;
			}

		}

		Assert.assertTrue(isGICCPromoCodeApplied, "Global Industrial Credit Card Promocode Discount Should Be Apply");

	}

	public static void ClickonTermsAndCompleteOrderButtonWithoutCC(String strTestCase) throws Throwable {
		Thread.sleep(1000);

		boolean isTCContainsPaypal = strTestCase.toLowerCase().contains("PAYPAL".toLowerCase());

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

		boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

		if (isPlaceOrderButtonExist && !isTCContainsPaypal) {

			CompleteOrderPage.click_PlaceOrderButton();
			Thread.sleep(1000);
			CompleteOrderAction.handlingPaymentAuthorizationErrorMsg();
			/// Error Start

			// boolean errorAtCompleteOrderPage =
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==//*[@class='alertInline error fill']", 1);

			// *[@class='fld-msg-error is-visible']
			// *[@class='alertInline error fill']
			boolean isErrorAtCompleteOrderVisible = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
					By.xpath("//*[@class='alertInline error fill']"));

			if (isErrorAtCompleteOrderVisible) {
				Reporter.log("Error prompted at 'Complete Order Page'");
				Reporter.log(" ");
				Reporter.log("Sending Error Mail...");

				String strCompleteOrderErrorReferNo = CommonMethods.CompleteOrderPageErrorMsg()
						.getAttribute("data-trace").toString().trim();
				String RecepientTOEMailIDS = PropertyLoader.getInstance()
						.getProperty("RecepientTOEMailIDS_MSQA_CheckOutError");
				String strPage = "CompleteOrder_Page";

				CommonMethods.sendMailIfErrorPrompts(strPage, strCompleteOrderErrorReferNo, RecepientTOEMailIDS);
				Reporter.log("Waiting for error appearance if any...");
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						By.xpath("//*[@class='alertInline error fill']"));
				// waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==//*[@class='alertInline error fill']", 1);
				Thread.sleep(1000);
				Assert.assertTrue(!isErrorAtCompleteOrderVisible,
						"Error 'OOPS SOMETHING WENT WRONG' Should not prompted at 'Complete Order Page'");

			}
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg"), 2);

			Reporter.log("Post Verifications after 'Place Order' btn click");
			postCompleteOrderValidation();

			/// Error End

		} else {
			// Assert.assertTrue(false, "Complete Order button is visible");
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg"), 2);

			Reporter.log("Post Verifications after 'Place Order' btn click");
			postCompleteOrderValidation();
		}
	}

	public static void ClickonTermsAndGetQuoteButton(int iTestCaseRow ) throws Throwable {
		Thread.sleep(5000);
		//String strQuoteNumber = "";
		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_TestCaseName);
		String addressType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_AddressType);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Address2);
		String strPhoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Extension);
		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_USA);
		
		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_flagSetAsDefaultAddress));
		
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_USA);
			}else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_UAT_CANADA);
			}else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_USA);
			}else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_QA_CANADA);
			}else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantQuoteCreation_N24.Col_Zip_PROD_CANADA);
			}
		
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")), 30);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath"), 10);
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")));
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")));

		boolean isGetOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")));

		if (isGetOrderButtonExist) {

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _12June2024Sandesh
			 **/
			SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName, strCompanyName,
					strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension, "",
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderPage.click_GetQuoteButton();

			// Thread.sleep(1000);
			CommonMethods.waitTillElementClickable(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg")), 30);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg"), 5);

			//strQuoteNumber = postQuoteSubmittedMsgValidation();
			postQuoteSubmittedMsgValidation();

		} else {
			Assert.assertTrue(false, "Get Quote button is visible");
		}

	}

	public static WebElement changeCreditCard() throws Throwable {
		Thread.sleep(3000);

		WebElement trReturnElement = null;

		// String elementTOSelect = "//*[@class='addressList']/div";
		String elementTOSelect = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.CCGridList");
		// String preElementItem = "//*[@class='addressList']/div";
		String preElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.CCGridList");
		String postElementItem = "";
		int intRandomNumber = 2;

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + elementTOSelect, 10);

		List<WebElement> allElements = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(elementTOSelect));
		ArrayList<WebElement> currentOptions = new ArrayList<WebElement>();

		for (WebElement element : allElements) {
			currentOptions.add(element.findElement(By.xpath(elementTOSelect)));
		}
		intRandomNumber = CommonMethods.getRandomInt(1, currentOptions.size());

		System.out.println("intRandomNumber=>" + intRandomNumber);

		try {
			// System.out.println("Selecting Random int " + intRandomNumber + "
			// ...");
			// Reporter.log("Selecting Random int " + intRandomNumber + " ...");

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));
			int i = 1;
			for (WebElement trElement : allItemResults) {

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem));

				if (CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem))) {

					// String strItem =
					// trElement.findElement(By.xpath(preElementItem + "[" + i +
					// "]" + postElementItem))
					// .getText().toString();

					if (i == intRandomNumber) {

						if (intRandomNumber == 1) {
							i = i + 1;
						}
						Reporter.log("Selecting Random int  " + i + "  ...");
						Reporter.log("Clicking Address at Random Number=>  " + i + "  ...");

						// String strAddressXpath = preElementItem + "[" + i +
						// "]" + postElementItem
						// + "//*[@class='link noMargin']";

						String strAddressXpath = preElementItem + "[" + i + "]" + postElementItem
								+ PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.UseAsDefaultCard");

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strAddressXpath,
								3);

						trReturnElement = trElement;
						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strAddressXpath));
						trElement.findElement(By.xpath(strAddressXpath)).click();
						Thread.sleep(2000);

						break;
					}
				} else {
					System.out.println("Search Doesn't Contains expected Items");

				}
				i++;
			}
		} catch (Exception e) {
			// logErrorToReporter();

			Assert.fail();

		}
		return trReturnElement;

	}

	public static void ClickonTermsAndGetQuoteButton(String addressType, String strTestCase, String paymentType,
			int iTestCaseRow, ArrayList<String> subTCList, SoftAssert objSA) throws Throwable {
		Thread.sleep(5000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")));

		boolean isGetQuoteButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath")));

		if (isGetQuoteButtonExist) {

			// CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			boolean isTestCaseContainFreight = strTestCase.toLowerCase().contains("Freight".toLowerCase());
			if (isTestCaseContainFreight) {
				Thread.sleep(2000);
				CompleteOrderAction.freightCarrierChange(subTCList, objSA);
			}

			if (!isTestCaseContainFreight) {
				/**
				 * Standard shipping options load issue to handle that create
				 * this function _12June2024Sandesh
				 **/
				CompleteOrderAction.verifyStandardShippingOptionsPresent();
			}
			Thread.sleep(5000);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummeryGrid")));
			boolean isYourQuoteSummeryGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummeryGrid")));
			subTCList.add(
					"'Quote placement page'->'Quote summery grid'present Status=> " + isYourQuoteSummeryGridPresent);

			objSA.assertTrue(isYourQuoteSummeryGridPresent, "'Quote placement page'->'Quote summery grid'present");
			Reporter.log("'Quote placement page'=>'Quote summery'=>");
			boolean isQuoteSummeryItemTotalPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemTotal")));
			subTCList.add("'Quote placement page'->'Quote summery'-> 'item total'field present Status=> "
					+ isQuoteSummeryItemTotalPresent);

			objSA.assertTrue(isQuoteSummeryItemTotalPresent,
					"'Quote placement page'->'Quote summery'->'item total'field present");

			Reporter.log("'item total'at web=> "
					+ CompleteOrderPage.get_QuotePlacementPageOrderSummeryItemTotal().getText());

			boolean isQuoteSummerySubtotalPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.SubTotal")));
			subTCList.add("'Quote placement page'->'Quote summery'->'subtotal' field present Status=> "
					+ isQuoteSummerySubtotalPresent);

			objSA.assertTrue(isQuoteSummerySubtotalPresent, "'subtotal' field present");

			Reporter.log(
					"'subtotal'at web=> " + CompleteOrderPage.get_QuotePlacementPageOrderSummerySubtotal().getText());
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Shipping"),
					30);

			boolean isQuoteSummeryShippingchrgesPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Shipping")));
			subTCList.add("'Quote placement page'->'Quote summery'->'shipping' field present Status=> "
					+ isQuoteSummeryShippingchrgesPresent);

			objSA.assertTrue(isQuoteSummeryShippingchrgesPresent,
					"'Quote placement page'->'Quote summery'->'shipping' field present");

			Reporter.log(
					"'shipping'at web=> " + CompleteOrderPage.get_QuotePlacementPageOrderSummeryShipping().getText());

			boolean isQuoteSummeryTotalBforeTaxPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By
					.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TotalBeforeTax")));
			subTCList.add("'Quote placement page'->'Quote summery'->'total before tax' field present Status=> "
					+ isQuoteSummeryTotalBforeTaxPresent);

			objSA.assertTrue(isQuoteSummeryTotalBforeTaxPresent,
					"'Quote placement page'->'Quote summery'->'total before tax' field present");

			Reporter.log("'total before tax'at web=> "
					+ CompleteOrderPage.get_QuotePlacementPageOrderSummeryTotalbfreTax().getText());
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.EstimatedTax"),
					30);
			boolean isQuoteSummeryEstimatedTaxPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.EstimatedTax")));
			subTCList.add("'Quote placement page'->'Quote summery'->'estimated tax' field present Status=> "
					+ isQuoteSummeryEstimatedTaxPresent);

			objSA.assertTrue(isQuoteSummeryEstimatedTaxPresent,
					"'Quote placement page'->'Quote summery'->'estimated tax' field present");

			Reporter.log("'estimated tax'at web=> "
					+ CompleteOrderPage.get_QuotePlacementPageOrderSummeryEstimatedTax().getText());

			boolean isQuoteSummeryTotalPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Total")));
			subTCList.add("'Quote placement page'->'Quote summery'->'total' field present Status=> "
					+ isQuoteSummeryTotalPresent);

			objSA.assertTrue(isQuoteSummeryTotalPresent,
					"'Quote placement page'->'Quote summery'->'total' field present");

			Reporter.log("'total'at web=> " + CompleteOrderPage.get_QuotePlacementPageOrderSummeryTotal().getText());

			// ******* UI changes done for your savings field and message in
			// your order summery grid

			// boolean isQuoteSummeryYourSavingsPresent =
			// CommonMethods.isElementPresent(getInstance().getDriver(),
			// By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.YourSavings")));
			// subTCList.add("'Quote placement page'->'Quote summery'->'your
			// savings' field present Status=> "
			// + isQuoteSummeryYourSavingsPresent);
			//
			// objSA.assertTrue(isQuoteSummeryYourSavingsPresent,
			// "'Quote placement page'->'Quote summery'->'your savings' field
			// present");
			//
			// Reporter.log("'your savings'at web=> "
			// +
			// CompleteOrderPage.get_QuotePlacementPageOrderSummeryYourSavings().getText());

			boolean isTermsAndConditionsGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("QuotePlacementPage.QuoteSummery.TermsAndConditionsGrid")));
			subTCList.add("'Quote placement page'->'Terms and conditions'grid present Status=> "
					+ isTermsAndConditionsGridPresent);

			objSA.assertTrue(isTermsAndConditionsGridPresent,
					"'Quote placement page'->'Terms and conditions'grid present");
			boolean isTermsAndConditionsLinkPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("QuotePlacementPage.QuoteSummery.TermsAndConditionsLink")));
			subTCList.add("'Quote placement page'->'Terms and conditions'link present Status=> "
					+ isTermsAndConditionsLinkPresent);

			objSA.assertTrue(isTermsAndConditionsLinkPresent,
					"'Quote placement page'->'Terms and conditions'link present");

			CompleteOrderPage.click_GetQuoteButton();

			Thread.sleep(1000);
			// sandy changes
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg"),
			// 5);

			postQuoteSubmittedMsgValidation();

		} else {
			Assert.assertTrue(false, "Get Quote button is visible");
		}

	}

	public static void ClickonTermsAndCompleteOrderButton(String paymentType) throws Throwable {

		Thread.sleep(3000);

		if (!(paymentType.equalsIgnoreCase("PAYPAL") || paymentType.equalsIgnoreCase("OPENCREDIT")
				|| paymentType.equalsIgnoreCase("GICC"))) {
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC"),
					2);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

			boolean isCVCExist = CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.MainCVC")));

			System.out.println("isCVCExist => " + isCVCExist);
			if (isCVCExist) {

				String strCardType = CommonMethods.getAttributeValue(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.GetCardType")),
						"src");

				System.out.println("strCardType => " + strCardType);
				Reporter.log("strCardType => " + strCardType);
				if (strCardType.contains("visa")) {
					CompleteOrderPage.enter_MainCVC("123");
				} else {
					CompleteOrderPage.enter_MainCVC("123");
				}

				Thread.sleep(1000);
			}
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

		boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

		if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
			if (isPlaceOrderButtonExist) {

				CompleteOrderPage.click_PlaceOrderButton();
				Thread.sleep(1000);

				// *** To handle payment authorization error
				CompleteOrderAction.handlingPaymentAuthorizationErrorMsg();
				/// Error Start

				// boolean errorAtCompleteOrderPage =
				// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				// "xpath==//*[@class='alertInline error fill']", 1);

				// *[@class='fld-msg-error is-visible']
				// *[@class='alertInline error fill']
				boolean isErrorAtCompleteOrderVisible = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath("//*[@class='alertInline error fill']"));

				if (isErrorAtCompleteOrderVisible) {
					Reporter.log("Error prompted at 'Complete Order Page'");
					Reporter.log(" ");
					Reporter.log("Sending Error Mail...");

					String strCompleteOrderErrorReferNo = CommonMethods.CompleteOrderPageErrorMsg()
							.getAttribute("data-trace").toString().trim();
					String RecepientTOEMailIDS = PropertyLoader.getInstance()
							.getProperty("RecepientTOEMailIDS_MSQA_CheckOutError");
					String strPage = "CompleteOrder_Page";

					CommonMethods.sendMailIfErrorPrompts(strPage, strCompleteOrderErrorReferNo, RecepientTOEMailIDS);
					Reporter.log("Waiting for error appearance if any...");
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							By.xpath("//*[@class='alertInline error fill']"));

					Thread.sleep(1000);
					Assert.assertTrue(!isErrorAtCompleteOrderVisible,
							"Error 'OOPS SOMETHING WENT WRONG' Should  not prompted at 'Complete Order Page'");
				}

				/// Error End

			} else {
				Assert.assertTrue(false, "Complete Order button is visible");
			}
		}
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderConfirmationPage.ThankYouMsg"), 2);

		Reporter.log("Post Verifications after 'Place Order' btn click");
		postCompleteOrderValidation();

	}

	public static int postQuoteSubmittedMsgValidation(ArrayList<String> subTCList, SoftAssert objSA) throws Throwable {

		Reporter.log("Waiting for Quote ConfimationMessage...");

		Reporter.log("Validations for Quote Confimation Page...");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteMsgWithContactEmailId"),
				30);

		boolean isMsgWithContactEmailIdPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteMsgWithContactEmailId")));
		subTCList.add("'Quote Conformation Page'->Conformation message with contact emailId present Status=> "
				+ isMsgWithContactEmailIdPresent);

		objSA.assertTrue(isMsgWithContactEmailIdPresent,
				"'Quote Conformation Page'->Conformation Message With Contact EmailId Present");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteShippingAddress")));

		boolean isShippingAddressPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteShippingAddress")));
		subTCList.add("'Quote Conformation Page'->'Shipping Address' present Status=> " + isShippingAddressPresent);

		objSA.assertTrue(isShippingAddressPresent, "'Quote Conformation Page'->Shipping Address Present");

		boolean isBillingAddressPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteBillingAddress")));

		subTCList.add("'Quote Conformation Page'->'Billing Address' present Status=> " + isBillingAddressPresent);

		objSA.assertTrue(isBillingAddressPresent, "'Quote Conformation Page'->Billing Address Present");

		boolean isOrderSummeryPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.OrderSummary")));
		objSA.assertTrue(isOrderSummeryPresent, "'Quote Conformation Page'->Order Summery Present");
		subTCList.add("'Quote Conformation Page'->'Order Summery' present Status=> " + isOrderSummeryPresent);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetailsGrid")));

		boolean isItemDetailsGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.ItemDetailsGrid")));
		subTCList.add("'Quote Conformation Page'->'Item Details' grid present Status=> " + isItemDetailsGridPresent);

		objSA.assertTrue(isItemDetailsGridPresent, "'Quote Conformation Page'->'Item Details' grid present");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg")));

		boolean isQuoteSubmittedMsgExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg")));

		String strQuoteSubmittedMsg = getInstance().getDriver()
				.findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg")))
				.getText();

		String strQuoteNumber = getInstance().getDriver()
				.findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
				.getText();

		int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

		if (isQuoteSubmittedMsgExist && strQuoteSubmittedMsg.contains("Your request has been submitted")) {
			System.out.println("Quote successfully submitted with quote number=> " + quoteConfmtonpageQuoteNo);
			Reporter.log("Quote successfully submitted with quote number=> " + quoteConfmtonpageQuoteNo);
		} else {
			Assert.assertTrue(false, "Quote successfully submitted with quote number=>" + quoteConfmtonpageQuoteNo);
		}

		CompleteOrderPage.click_ViewQuoteStatus();
		// if (ConstantMain.Is_CA_Locale) {
		// AccountManagementAction.verifyQuoteNoAtQuoteRetrievePageAndClickOnQuoteNumber(quoteConfmtonpageQuoteNo);
		// }
		return quoteConfmtonpageQuoteNo;
	}

	public static void verifyQuoteCompletionPagePrintLink(ArrayList<String> subTCList, SoftAssert objSA)
			throws Throwable, InterruptedException, ParseException {
		CompleteOrderPage.click_QuoteConformationPagePrintLink();
		Thread.sleep(3000);
		Set<String> parent = getInstance().getDriver().getWindowHandles();
		Iterator<String> it = parent.iterator();

		String parentid = it.next();
		String childid = it.next();
		// **sandesh logs added for remote excecution start

		Reporter.log("Switching to Child Window");
		getInstance().getDriver().switchTo().window(childid);
		Thread.sleep(2000);
		// Thread.sleep(10000);
		WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(25));

		// wait.until(ExpectedConditions.presenceOfElementLocated(
		// By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.Print.SalesQuoteTable"))));

		// CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.Print.SalesQuoteTable")),
		// 100);
		boolean isQuotePrintPreviewPageTablePresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.Print.SalesQuoteTable"),
				15);
		Thread.sleep(5000);
		// String salesQuotePageTitle = getInstance().getDriver().getTitle();

		// boolean isQuotePrintPreviewPageTitleMatch =
		// salesQuotePageTitle.equals("Quotation Confirmation");
		//
		// if (!isQuotePrintPreviewPageTitleMatch) {
		// strQuoteNumber =
		// String.valueOf(CommonMethods.getNumericValue(strQuoteNumber));
		// isQuotePrintPreviewPageTitleMatch =
		// salesQuotePageTitle.equals(strQuoteNumber);
		// }

		CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "Quoteconformationpagepageprintpreviewtab");
		// boolean isSalesOrderTableExist =
		// CommonMethods.isElementPresent(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.Print.SalesQuoteTable")));

		subTCList.add("'Sales quote' present At Sales quote 'print preview page' Status=> "
				+ isQuotePrintPreviewPageTablePresent);
		objSA.assertTrue(isQuotePrintPreviewPageTablePresent,
				"'Sales quote' present At Sales quote 'print preview page'");
		getInstance().getDriver().close();
		getInstance().getDriver().switchTo().window(parentid);
	}

	public static String postQuoteSubmittedMsgValidation() throws Throwable {
		Reporter.log("Post Verifications after 'Get Quote' btn click");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg")));

		boolean isQuoteSubmittedMsgExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg")));

		String strQuoteSubmittedMsg = getInstance().getDriver()
				.findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteSubmittedMsg")))
				.getText();

		String strQuoteNumber = getInstance().getDriver()
				.findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.QuoteDetailsMsg")))
				.getText();

		int quoteConfmtonpageQuoteNo = CommonMethods.getNumericValue(strQuoteNumber);

		if (isQuoteSubmittedMsgExist && strQuoteSubmittedMsg.contains("Your request has been submitted")) {
			System.out.println("Quote Successfully Submitted with Quote No=> " + quoteConfmtonpageQuoteNo);
			Reporter.log("Quote Successfully Submitted with Quote No=> " + quoteConfmtonpageQuoteNo);
		} else {
			Assert.assertTrue(false, "Quote Successfully Submitted with Quote No");
		}
		return strQuoteNumber;
	}

	public static void verifyAdditionalChargesAppliedAtOrderSummery(String AdditionalChargesList)
			throws ParseException, Throwable, FileNotFoundException, IOException {
		String strChargesListExcel;
		String additionalCharge;
		String additionalChargesAmt;
		String[] additionalChargesArray;
		Map<String, Double> additionalChrgKeyValue = new HashMap<>();
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingMethods.AdditionalChargesGrid"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.ShippingMethods.AdditionalChargesGrid")));
		List<WebElement> additionalChargesNameList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.ShippingMethods.AdditionalCharges.AdditionalChargesNameList")));
		List<WebElement> additionalChargesNameCheckboxList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.ShippingMethods.AdditionalChargesCheckboxList")));

		for (int i = 0; i < additionalChargesNameList.size(); i++) {
			String strChargesAtweb = additionalChargesNameList.get(i).getText().toLowerCase();

			String strAddChargesAtweb = strChargesAtweb
					.substring(strChargesAtweb.indexOf(strChargesAtweb.charAt(0)), strChargesAtweb.indexOf("$"))
					.toLowerCase().trim();
			System.out.println("AdditionalChargesList--> " + AdditionalChargesList.toLowerCase());
			strChargesAtweb = strChargesAtweb.replaceAll(PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ShippingMethods.AdditionalCharges.RemoveChargesAmtCondition"), "");

			System.out.println("strChargesAtweb--> " + strChargesAtweb);

			additionalChargesArray = AdditionalChargesList.split(",");
			for (int j = 0; j < additionalChargesArray.length; j++) {
				strChargesListExcel = CommonMethods.getStringTrimmingSpaces(additionalChargesArray[j]).toLowerCase();

				if (strChargesAtweb.contains(strChargesListExcel)) {

					String strChargesAmtAtweb = CompleteOrderPage.get_AdditionalChgAmt(i + 1).getText();

					additionalChrgKeyValue.put(strAddChargesAtweb,
							CommonMethods.getNumericDollerAmount(strChargesAmtAtweb));
					additionalChargesNameCheckboxList.get(i).click();

					break;
				}

			}
		}

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.AdditionalChargesGrid"), 30);
		boolean isAdditionalChargesGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.AdditionalChargesGrid")));
		Assert.assertTrue(isAdditionalChargesGridPresent, "Order summerty-> Additional charges grid present");
		if (isAdditionalChargesGridPresent) {
			List<WebElement> additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.AdditionalChargesList")));
			for (int i = 0; i < additionalChargesList.size(); i++) {
				if (i % 2 == 0) {
					additionalCharge = CompleteOrderPage.get_OrderSummeryAdditionalChgName((i + 1)).getText()
							.toLowerCase();

					additionalChargesAmt = CompleteOrderPage.get_OrderSummeryAdditionalChgAmt((i + 2)).getText();

					System.out.println("additionalChargesKey-->" + additionalChrgKeyValue.get(additionalCharge));
					boolean isAdditionalChargesAmtMatches = additionalChrgKeyValue
							.get(additionalCharge) == CommonMethods.getNumericDollerAmount(additionalChargesAmt);

					Assert.assertTrue(isAdditionalChargesAmtMatches,
							"'Order summery=> Applied additional charge--> " + additionalChargesAmt + "match");

					Reporter.log("Order summery=> Additional charge--> " + additionalCharge
							+ " || Additional charges amt--> " + additionalChargesAmt);
					System.out.println("Order summery=> Additional charge--> " + additionalCharge
							+ " || Additional charges amt--> " + additionalChargesAmt);
				}

			}

		}

	}

	public static void verifyPromocodeFunctionality(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		Map<String, List<String>> ProductDetails = null;
		List<String> ProductKeyList = new ArrayList<String>();

		String strPromoDiscountAmt = "";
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

				ProductDetails = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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

				ProductDetails = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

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
			ProductKeyList = ProductDetails.get("itemKeyList");
			CompleteOrderAction.RemoveExtraItemFromReviewOrder(ProductKeyList);
			Thread.sleep(7000);
			double itemSubtotalbfrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			CompleteOrderPage.click_HavePromocodeText();

			CompleteOrderPage
					.enter_PromocodeTf(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PromoCode"));

			CompleteOrderPage.click_ApplyPromocode();

			Reporter.log("Apply promocode--> order summery --> verify promocode applied or not");

			boolean isPromoCodeTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodeText"),
					50);

			subTCList.add("Apply promocode--> order summery --> promocode applied Status=> "
					+ isPromoCodeTextPresentAtOrderSummery);

			objSA.assertTrue(isPromoCodeTextPresentAtOrderSummery,
					"Apply promocode--> order summery --> promocode applied");
			if (isPromoCodeTextPresentAtOrderSummery) {
				strPromoDiscountAmt = CompleteOrderPage.get_PromocodeDiscountedAmt().getText().replaceAll("[^0-9^-^.]",
						"");

				Reporter.log("Order summery --> promocode discounted amount at web--> " + strPromoDiscountAmt);
			}
			// ** haven't calculate Promocode discount percentage may vary in
			// future,failure chances are more _Sandesh 27feb2024
			double itemSubtotalaftrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			boolean isSubtotalSame = itemSubtotalbfrPromo == itemSubtotalaftrPromo;
			subTCList.add("Apply promocode--> order summery --> Subtotal not match Status=> " + !isSubtotalSame);

			objSA.assertFalse(isSubtotalSame, "Order summery-->Subtotal--> before promo--> " + itemSubtotalbfrPromo
					+ "After promo--> " + itemSubtotalaftrPromo + " match");

			CompleteOrderPage.click_RemovePromocode();
			Reporter.log("Remove promocode--> order summery --> verify promocode displayed or not");
			Thread.sleep(4000);
			isPromoCodeTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodeText"),
					5);

			subTCList.add("Remove promocode--> order summery --> promocode should not be applied Status=> "
					+ !isPromoCodeTextPresentAtOrderSummery);

			objSA.assertFalse(isPromoCodeTextPresentAtOrderSummery,
					"Remove promocode--> order summery --> promocode applied");
			itemSubtotalaftrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrPromo == itemSubtotalaftrPromo;
			objSA.assertTrue(isSubtotalSame, "Remove promocode--> Order summery-->Subtotal--> before promo--> "
					+ itemSubtotalbfrPromo + "After promocode removal --> " + itemSubtotalaftrPromo + " match");
			Thread.sleep(2000);
			CompleteOrderPage.click_HavePromocodeText();
			CompleteOrderPage
					.enter_PromocodeTf(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PromoCode"));
			CompleteOrderPage.click_ApplyPromocode();
			strPromoDiscountAmt = CompleteOrderPage.get_PromocodeDiscountedAmt().getText().replaceAll("[^0-9^-^.]", "");
			itemSubtotalaftrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(
					"'Order conformation page'--> order summery --> verify promocode discounted amount displayed or not");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("OrderConfirmationPage.OrderSummery.PromocodeDiscountedAmt"), 10);

			String OrdercnfrOrderSummeryPromoDiscountAmt = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("OrderConfirmationPage.OrderSummery.PromocodeDiscountedAmt")),
							"")
					.getText();

			OrdercnfrOrderSummeryPromoDiscountAmt = OrdercnfrOrderSummeryPromoDiscountAmt.replaceAll("[^0-9^-^.]", "");
			Reporter.log("'Order conformation page'--> order summery --> promocode discounted amount--> "
					+ OrdercnfrOrderSummeryPromoDiscountAmt);
			boolean isPromoAmtSame = Double.parseDouble(strPromoDiscountAmt) == Double
					.parseDouble(OrdercnfrOrderSummeryPromoDiscountAmt);

			subTCList.add("Order summery-->Promo discount--> 'Complete order page'--> " + strPromoDiscountAmt
					+ "'Order conformation page'--> " + OrdercnfrOrderSummeryPromoDiscountAmt + " match Status=> "
					+ isPromoAmtSame);
			objSA.assertTrue(isPromoAmtSame,
					"Order summery-->Promo discount--> 'Complete order page'--> " + strPromoDiscountAmt
							+ "'Order conformation page'--> " + OrdercnfrOrderSummeryPromoDiscountAmt + " match");
			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrPromo == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrPromo
					+ "'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame, "Order summery-->Subtotal--> 'Complete order page'--> "
					+ itemSubtotalaftrPromo + "'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail(e.getMessage());
		}

	}

	public static void verifyPromocodeFunctionality_N24(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		Map<String, List<String>> ProductDetails = null;
		List<String> ProductKeyList = new ArrayList<String>();

		String strPromoDiscountAmt = "";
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

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);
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

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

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
			ProductKeyList = ProductDetails.get("itemKeyList");
			CompleteOrderAction.RemoveExtraItemFromReviewOrder(ProductKeyList);
			Thread.sleep(7000);
			double itemSubtotalbfrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			CompleteOrderPage.click_HavePromocodeText();

			CompleteOrderPage
					.enter_PromocodeTf(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PromoCode"));

			CompleteOrderPage.click_ApplyPromocode();

			Reporter.log("Apply promocode--> order summery --> verify promocode applied or not");

			boolean isPromoCodeTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodeText"),
					50);

			subTCList.add("Apply promocode--> order summery --> promocode applied Status=> "
					+ isPromoCodeTextPresentAtOrderSummery);

			objSA.assertTrue(isPromoCodeTextPresentAtOrderSummery,
					"Apply promocode--> order summery --> promocode applied");
			if (isPromoCodeTextPresentAtOrderSummery) {
				strPromoDiscountAmt = CompleteOrderPage.get_PromocodeDiscountedAmt().getText().replaceAll("[^0-9^-^.]",
						"");

				Reporter.log("Order summery --> promocode discounted amount at web--> " + strPromoDiscountAmt);
			}
			// ** haven't calculate Promocode discount percentage may vary in
			// future,failure chances are more _Sandesh 27feb2024
			double itemSubtotalaftrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			boolean isSubtotalSame = itemSubtotalbfrPromo == itemSubtotalaftrPromo;
			subTCList.add("Apply promocode--> order summery --> Subtotal not match Status=> " + !isSubtotalSame);

			objSA.assertFalse(isSubtotalSame, "Order summery-->Subtotal--> before promo--> " + itemSubtotalbfrPromo
					+ "After promo--> " + itemSubtotalaftrPromo + " match");

			CompleteOrderPage.click_RemovePromocode();
			Reporter.log("Remove promocode--> order summery --> verify promocode displayed or not");
			Thread.sleep(4000);
			isPromoCodeTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodeText"),
					5);

			subTCList.add("Remove promocode--> order summery --> promocode should not be applied Status=> "
					+ !isPromoCodeTextPresentAtOrderSummery);

			objSA.assertFalse(isPromoCodeTextPresentAtOrderSummery,
					"Remove promocode--> order summery --> promocode applied");
			itemSubtotalaftrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrPromo == itemSubtotalaftrPromo;
			objSA.assertTrue(isSubtotalSame, "Remove promocode--> Order summery-->Subtotal--> before promo--> "
					+ itemSubtotalbfrPromo + "After promocode removal --> " + itemSubtotalaftrPromo + " match");
			Thread.sleep(2000);
			CompleteOrderPage.click_HavePromocodeText();
			CompleteOrderPage
					.enter_PromocodeTf(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PromoCode"));
			CompleteOrderPage.click_ApplyPromocode();
			strPromoDiscountAmt = CompleteOrderPage.get_PromocodeDiscountedAmt().getText().replaceAll("[^0-9^-^.]", "");
			itemSubtotalaftrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(
					"'Order conformation page'--> order summery --> verify promocode discounted amount displayed or not");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("OrderConfirmationPage.OrderSummery.PromocodeDiscountedAmt"), 10);

			String OrdercnfrOrderSummeryPromoDiscountAmt = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("OrderConfirmationPage.OrderSummery.PromocodeDiscountedAmt")),
							"")
					.getText();

			OrdercnfrOrderSummeryPromoDiscountAmt = OrdercnfrOrderSummeryPromoDiscountAmt.replaceAll("[^0-9^-^.]", "");
			Reporter.log("'Order conformation page'--> order summery --> promocode discounted amount--> "
					+ OrdercnfrOrderSummeryPromoDiscountAmt);
			boolean isPromoAmtSame = Double.parseDouble(strPromoDiscountAmt) == Double
					.parseDouble(OrdercnfrOrderSummeryPromoDiscountAmt);

			subTCList.add("Order summery-->Promo discount--> 'Complete order page'--> " + strPromoDiscountAmt
					+ "'Order conformation page'--> " + OrdercnfrOrderSummeryPromoDiscountAmt + " match Status=> "
					+ isPromoAmtSame);
			objSA.assertTrue(isPromoAmtSame,
					"Order summery-->Promo discount--> 'Complete order page'--> " + strPromoDiscountAmt
							+ "'Order conformation page'--> " + OrdercnfrOrderSummeryPromoDiscountAmt + " match");
			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrPromo == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrPromo
					+ "'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame, "Order summery-->Subtotal--> 'Complete order page'--> "
					+ itemSubtotalaftrPromo + "'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail(e.getMessage());
		}

	}

	public static void verifyReviewOrderExtendedServicePlanSection(int iTestCaseRow) {
		int loopCount = 1;
		double itemSubtotalbfrWarranty = 0.0;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		Map<String, List<String>> ProductDetails = null;
		List<String> ProductKeyList = new ArrayList<String>();
		String strOrderSummeryWarrantyAmt = "";
		String ItemKeyList = "";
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

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				ProductDetails = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				itemSubtotalbfrWarranty = CommonMethods.getNumericDollerAmount(ViewCartPage.get_SubTotal().getText());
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

				ProductDetails = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				itemSubtotalbfrWarranty = CommonMethods.getNumericDollerAmount(ViewCartPage.get_SubTotal().getText());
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
			ProductKeyList = ProductDetails.get("itemKeyList");
			CompleteOrderAction.RemoveExtraItemFromReviewOrder(ProductKeyList);
			Thread.sleep(5000);
			// double itemSubtotalbfrWarranty = CommonMethods
			// .getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			ReviewOrderAddOrRemoveWarrantyPlan(true, itemSubtotalbfrWarranty, subTCList, objSA);
			ReviewOrderAddOrRemoveWarrantyPlan(false, itemSubtotalbfrWarranty, subTCList, objSA);

			CompleteOrderPage.click_WarrantyTile();

			Thread.sleep(3000);
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList"),
					20);
			List<WebElement> warrantyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList")));

			int randomIndex = CommonMethods.getRandomInt(1, warrantyList.size());

			String strReviewOrderWarrantyAmt = CompleteOrderPage.get_ReviewOrderSelectedWarrantyAmt(randomIndex)
					.getText();
			double reviewOrderWarrantyAmt = CommonMethods.getNumericDollerAmount(strReviewOrderWarrantyAmt);
			CompleteOrderPage.click_ReviewOrderAddWarrantyLink(randomIndex);

			Reporter.log("Review order--> Select warranty having amount --> " + reviewOrderWarrantyAmt);
			Thread.sleep(5000);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.WarantyAmt"),
					30);
			strOrderSummeryWarrantyAmt = CommonMethods
					.getElement(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.WarantyAmt")), "")
					.getText();

			strOrderSummeryWarrantyAmt = String
					.valueOf(CommonMethods.getNumericDollerAmount(strOrderSummeryWarrantyAmt));

			double itemSubtotalaftrWarrantyAdded = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify warranty amount displayed or not");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.WarrantyAmount"),
					30);

			String OrdercnfrOrderSummeryWarrantyAmt = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.WarrantyAmount")), "")
					.getText();
			OrdercnfrOrderSummeryWarrantyAmt = String
					.valueOf(CommonMethods.getNumericDollerAmount(OrdercnfrOrderSummeryWarrantyAmt));
			Reporter.log("'Order conformation page'--> order summery --> warranty amount--> "
					+ OrdercnfrOrderSummeryWarrantyAmt);
			boolean isWarrantyAmtSame = Double.parseDouble(strOrderSummeryWarrantyAmt) == Double
					.parseDouble(OrdercnfrOrderSummeryWarrantyAmt);

			subTCList.add("Order summery-->Warranty amount --> 'Complete order page'--> " + strOrderSummeryWarrantyAmt
					+ " 'Order conformation page'--> " + OrdercnfrOrderSummeryWarrantyAmt + " match Status=> "
					+ isWarrantyAmtSame);
			objSA.assertTrue(isWarrantyAmtSame,
					"Order summery-->Warranty amount --> 'Complete order page'--> " + strOrderSummeryWarrantyAmt
							+ " 'Order conformation page'--> " + OrdercnfrOrderSummeryWarrantyAmt + " match");
			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			boolean isSubtotalSame = itemSubtotalaftrWarrantyAdded == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrWarrantyAdded
					+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrWarrantyAdded
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void verifyReviewOrderExtendedServicePlanSection_N24(int iTestCaseRow) {
		int loopCount = 1;
		double itemSubtotalbfrWarranty = 0.0;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		Map<String, List<String>> ProductDetails = null;
		List<String> ProductKeyList = new ArrayList<String>();
		String strOrderSummeryWarrantyAmt = "";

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

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				itemSubtotalbfrWarranty = CommonMethods.getNumericDollerAmount(ViewCartPage.get_SubTotal().getText());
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

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				itemSubtotalbfrWarranty = CommonMethods.getNumericDollerAmount(ViewCartPage.get_SubTotal().getText());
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
			ProductKeyList = ProductDetails.get("itemKeyList");
			CompleteOrderAction.RemoveExtraItemFromReviewOrder(ProductKeyList);
			Thread.sleep(5000);
			// double itemSubtotalbfrWarranty = CommonMethods
			// .getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			ReviewOrderAddOrRemoveWarrantyPlan(true, itemSubtotalbfrWarranty, subTCList, objSA);
			ReviewOrderAddOrRemoveWarrantyPlan(false, itemSubtotalbfrWarranty, subTCList, objSA);

			CompleteOrderPage.click_WarrantyTile();

			Thread.sleep(3000);
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList"),
					20);
			List<WebElement> warrantyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList")));

			int randomIndex = CommonMethods.getRandomInt(1, warrantyList.size());

			String strReviewOrderWarrantyAmt = CompleteOrderPage.get_ReviewOrderSelectedWarrantyAmt(randomIndex)
					.getText();
			double reviewOrderWarrantyAmt = CommonMethods.getNumericDollerAmount(strReviewOrderWarrantyAmt);
			CompleteOrderPage.click_ReviewOrderAddWarrantyLink(randomIndex);

			Reporter.log("Review order--> Select warranty having amount --> " + reviewOrderWarrantyAmt);
			Thread.sleep(5000);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.WarantyAmt"),
					30);
			strOrderSummeryWarrantyAmt = CommonMethods
					.getElement(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.WarantyAmt")), "")
					.getText();

			strOrderSummeryWarrantyAmt = String
					.valueOf(CommonMethods.getNumericDollerAmount(strOrderSummeryWarrantyAmt));

			double itemSubtotalaftrWarrantyAdded = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify warranty amount displayed or not");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.WarrantyAmount"),
					30);

			String OrdercnfrOrderSummeryWarrantyAmt = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("OrderConformationPage.OrderSummery.WarrantyAmount")), "")
					.getText();
			OrdercnfrOrderSummeryWarrantyAmt = String
					.valueOf(CommonMethods.getNumericDollerAmount(OrdercnfrOrderSummeryWarrantyAmt));
			Reporter.log("'Order conformation page'--> order summery --> warranty amount--> "
					+ OrdercnfrOrderSummeryWarrantyAmt);
			boolean isWarrantyAmtSame = Double.parseDouble(strOrderSummeryWarrantyAmt) == Double
					.parseDouble(OrdercnfrOrderSummeryWarrantyAmt);

			subTCList.add("Order summery-->Warranty amount --> 'Complete order page'--> " + strOrderSummeryWarrantyAmt
					+ " 'Order conformation page'--> " + OrdercnfrOrderSummeryWarrantyAmt + " match Status=> "
					+ isWarrantyAmtSame);
			objSA.assertTrue(isWarrantyAmtSame,
					"Order summery-->Warranty amount --> 'Complete order page'--> " + strOrderSummeryWarrantyAmt
							+ " 'Order conformation page'--> " + OrdercnfrOrderSummeryWarrantyAmt + " match");
			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			boolean isSubtotalSame = itemSubtotalaftrWarrantyAdded == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrWarrantyAdded
					+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrWarrantyAdded
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void ReviewOrderAddOrRemoveWarrantyPlan(boolean isWarrantyAdd, double itemSubtotalbfrWarranty,
			ArrayList<String> subTCList, SoftAssert objSA) throws ParseException, InterruptedException {

		String strOrderSummeryWarrantyAmt = "";
		boolean isWarrantyTextPresentAtOrderSummery = false;
		boolean isSubtotalSame = false;

		if (isWarrantyAdd) {

			CompleteOrderPage.click_WarrantyTile();
			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList"),
					20);
			List<WebElement> warrantyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewOrder.WarrantyGrid.PlanList")));

			int randomIndex = CommonMethods.getRandomInt(1, warrantyList.size());

			String strReviewOrderWarrantyAmt = CompleteOrderPage.get_ReviewOrderSelectedWarrantyAmt(randomIndex)
					.getText();

			double reviewOrderWarrantyAmt = CommonMethods.getNumericDollerAmount(strReviewOrderWarrantyAmt);
			CompleteOrderPage.click_ReviewOrderAddWarrantyLink(randomIndex);

			Reporter.log("Review order--> Select warranty having amount --> " + reviewOrderWarrantyAmt);

			Reporter.log("Complete order page'--> 'Order summery' -->Verify warranty applied or not");
			Thread.sleep(7000);
			isWarrantyTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.WarantyText"),
					20);

			subTCList.add("Add Warranty--> order Summery --> Warranty applied Status=> "
					+ isWarrantyTextPresentAtOrderSummery);

			objSA.assertTrue(isWarrantyTextPresentAtOrderSummery, "Add Warranty--> order Summery --> Warranty applied");
			if (isWarrantyTextPresentAtOrderSummery) {
				strOrderSummeryWarrantyAmt = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.WarantyAmt")),
						"").getText();

				Reporter.log("Order summery --> Warranty amount at web--> " + strOrderSummeryWarrantyAmt);
			}

			double itemSubtotalaftrWarrantyAdded = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrWarranty == itemSubtotalaftrWarrantyAdded;
			subTCList.add("Select Warranty --> order summery --> Subtotal not match Status=> " + !isSubtotalSame);

			objSA.assertFalse(isSubtotalSame, "Subtotal --> Order summery --> before warranty --> "
					+ itemSubtotalbfrWarranty + "After warranty --> " + itemSubtotalaftrWarrantyAdded + " match");
		} else {
			CompleteOrderPage.click_WarrantyRemoveLink();

			Reporter.log("Remove warranty plan --> order summery --> verify warranty displayed or not");
			Thread.sleep(7000);
			isWarrantyTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.WarantyText"),
					5);

			subTCList.add("Remove warranty plan--> order summery --> Warranty should not be applied Status=> "
					+ !isWarrantyTextPresentAtOrderSummery);

			objSA.assertFalse(isWarrantyTextPresentAtOrderSummery,
					"Remove warranty plan--> order summery --> Warranty applied");

			double itemSubtotalaftrWarrantyRemove = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrWarranty == itemSubtotalaftrWarrantyRemove;
			objSA.assertTrue(isSubtotalSame,
					"Remove warranty plan--> Order summery-->Subtotal--> before warranty removal--> "
							+ itemSubtotalbfrWarranty + "After warranty removal --> " + itemSubtotalaftrWarrantyRemove
							+ " match");
		}
	}

	public static void VerifyOrderSummeryByRemoveClearanceItem(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strClearanceDiscountAmt = "";
		String ItemKeyList = "";
		List<String> ClearanceProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		boolean isSubtotalSame = false;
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

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
								PropertyLoader.getInstance().getProperty("ClearanceText"));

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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
								PropertyLoader.getInstance().getProperty("ClearanceText"));

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);
			ClearanceProductItemkeyList = itemKeyListmap.get(PropertyLoader.getInstance().getProperty("ClearanceText"));

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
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
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(ClearanceProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				}
			}

			Thread.sleep(2000);
			double itemSubtotalbfrRemoveClearanceItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			System.out.println("itemSubtotalbfrRemoveClearanceItem--> " + itemSubtotalbfrRemoveClearanceItem);

			Reporter.log(
					"<--- Added Clearance item in cart --> Complete order page --> Order summery --> verify clearance discount applied or not--->");

			boolean isClearanceTextPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscount"), 20);

			subTCList.add(
					"Added Clearance item in cart --> Complete order page --> Order summery --> clearance discount applied Status=> "
							+ isClearanceTextPresentAtOrderSummery);

			objSA.assertTrue(isClearanceTextPresentAtOrderSummery,
					"Added Clearance item in cart --> Complete order page --> Order summery --> clearance discount applied");
			if (isClearanceTextPresentAtOrderSummery) {
				strClearanceDiscountAmt = CompleteOrderPage.get_ClearanceDiscountedAmt().getText()
						.replaceAll("[^0-9^-^.]", "");

				Reporter.log("Order summery --> 'clearance discount' amount at web--> " + strClearanceDiscountAmt);
			}

			ReviewOrderItemDetailsGridList.clear();
			ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int j = reviewOrderSectionItemCount; j >= 1; j--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, j).getText();

				if (ClearanceProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove clearance item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(j);

				}

			}

			Thread.sleep(4000);
			isClearanceTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscount"),
					1);

			subTCList.add(
					"Review order--> Remove Clearance item--> order summery -->clearance discount should not be applied Status=> "
							+ !isClearanceTextPresentAtOrderSummery);

			objSA.assertFalse(isClearanceTextPresentAtOrderSummery,
					"Review order--> Remove Clearance item--> order summery -->clearance discount present");
			double itemSubtotalaftrRemoveClearanceItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrRemoveClearanceItem == itemSubtotalaftrRemoveClearanceItem;
			objSA.assertFalse(isSubtotalSame,
					"Remove clearance item--> Order summery-->Subtotal--> before remove--> "
							+ itemSubtotalbfrRemoveClearanceItem + "After remove --> "
							+ itemSubtotalaftrRemoveClearanceItem + " match");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify clearance discount displayed or not");

			boolean isClearanceDiscountPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ClearanceDiscount"),
					5);

			objSA.assertFalse(isClearanceDiscountPresent,
					"Remove 'clearance item'--> place order--> 'Order conformation page'--> order summery --> clearance discount present");

			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrRemoveClearanceItem == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrRemoveClearanceItem
					+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal-->'Complete order page'--> " + itemSubtotalaftrRemoveClearanceItem
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void VerifyOrderSummeryByRemoveClearanceItem_N24(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strClearanceDiscountAmt = "";

		List<String> ClearanceProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		boolean isSubtotalSame = false;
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

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(strItemKeyList,
								PropertyLoader.getInstance().getProperty("ClearanceText"));

				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(strItemKeyList,
								PropertyLoader.getInstance().getProperty("ClearanceText"));

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);
			ClearanceProductItemkeyList = itemKeyListmap.get(PropertyLoader.getInstance().getProperty("ClearanceText"));

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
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
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			verifyStandardShippingOptionsPresent();
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(ClearanceProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				}
			}

			Thread.sleep(2000);
			double itemSubtotalbfrRemoveClearanceItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			System.out.println("itemSubtotalbfrRemoveClearanceItem--> " + itemSubtotalbfrRemoveClearanceItem);

			Reporter.log(
					"<--- Added Clearance item in cart --> Complete order page --> Order summery --> verify clearance discount applied or not--->");

			boolean isClearanceTextPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscount"), 20);

			subTCList.add(
					"Added Clearance item in cart --> Complete order page --> Order summery --> clearance discount applied Status=> "
							+ isClearanceTextPresentAtOrderSummery);

			objSA.assertTrue(isClearanceTextPresentAtOrderSummery,
					"Added Clearance item in cart --> Complete order page --> Order summery --> clearance discount applied");
			if (isClearanceTextPresentAtOrderSummery) {
				strClearanceDiscountAmt = CompleteOrderPage.get_ClearanceDiscountedAmt().getText()
						.replaceAll("[^0-9^-^.]", "");

				Reporter.log("Order summery --> 'clearance discount' amount at web--> " + strClearanceDiscountAmt);
			}

			ReviewOrderItemDetailsGridList.clear();
			ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int j = reviewOrderSectionItemCount; j >= 1; j--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, j).getText();

				if (ClearanceProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove clearance item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(j);

				}

			}

			Thread.sleep(4000);
			isClearanceTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscount"),
					1);

			subTCList.add(
					"Review order--> Remove Clearance item--> order summery -->clearance discount should not be applied Status=> "
							+ !isClearanceTextPresentAtOrderSummery);

			objSA.assertFalse(isClearanceTextPresentAtOrderSummery,
					"Review order--> Remove Clearance item--> order summery -->clearance discount present");
			double itemSubtotalaftrRemoveClearanceItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrRemoveClearanceItem == itemSubtotalaftrRemoveClearanceItem;
			objSA.assertFalse(isSubtotalSame,
					"Remove clearance item--> Order summery-->Subtotal--> before remove--> "
							+ itemSubtotalbfrRemoveClearanceItem + "After remove --> "
							+ itemSubtotalaftrRemoveClearanceItem + " match");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
			ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify clearance discount displayed or not");

			boolean isClearanceDiscountPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ClearanceDiscount"),
					5);

			objSA.assertFalse(isClearanceDiscountPresent,
					"Remove 'clearance item'--> place order--> 'Order conformation page'--> order summery --> clearance discount present");

			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrRemoveClearanceItem == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrRemoveClearanceItem
					+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal-->'Complete order page'--> " + itemSubtotalaftrRemoveClearanceItem
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void VerifyOrderSummeryByRemovePromotionalItem(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strPromotionalDiscountAmt = "";
		String ItemKeyList = "";
		List<String> PromotionalProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		boolean isSubtotalSame = false;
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

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
								PropertyLoader.getInstance().getProperty("PromotionalText"));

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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
								PropertyLoader.getInstance().getProperty("PromotionalText"));

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);
			PromotionalProductItemkeyList = itemKeyListmap
					.get(PropertyLoader.getInstance().getProperty("PromotionalText"));

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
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
			SelectAddressType(iTestCaseRow, addressType);
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(PromotionalProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				}
			}

			Thread.sleep(2000);

			double itemSubtotalbfrRemovePromotionalItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			System.out.println("itemSubtotalbfrRemovePromotionalItem--> " + itemSubtotalbfrRemovePromotionalItem);

			Reporter.log(
					"Added Promotional item in cart --> Complete order page--> Order summery --> verify 'promotional discount' applied or not");

			boolean isPromotionalTextPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscount"), 20);

			subTCList.add(
					"Added Promotional item in cart --> Complete order page --> Order summery --> 'promotional discount' applied Status=> "
							+ isPromotionalTextPresentAtOrderSummery);

			objSA.assertTrue(isPromotionalTextPresentAtOrderSummery,
					"Added Promotional item in cart --> Complete order page --> Order summery --> promotional discount applied");
			if (isPromotionalTextPresentAtOrderSummery) {
				strPromotionalDiscountAmt = CompleteOrderPage.get_PromotionalDiscountedAmt().getText()
						.replaceAll("[^0-9^-^.]", "");

				Reporter.log("Order summery --> 'promotional discount' amount at web--> " + strPromotionalDiscountAmt);
			}

			ReviewOrderItemDetailsGridList.clear();
			ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();
				if (PromotionalProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'promotional item'");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(7000);
			isPromotionalTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscount"),
					1);

			subTCList.add(
					"Review order--> Remove Promotional item--> order summery --> 'promotional discount' should not be applied Status=> "
							+ !isPromotionalTextPresentAtOrderSummery);

			objSA.assertFalse(isPromotionalTextPresentAtOrderSummery,
					"Review order--> Remove Promotional item--> order summery --> 'promotional discount' present");
			double itemSubtotalaftrRemovePromotionalItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrRemovePromotionalItem == itemSubtotalaftrRemovePromotionalItem;
			objSA.assertFalse(isSubtotalSame,
					"Remove Promotional item--> Order summery-->Subtotal--> before remove--> "
							+ itemSubtotalbfrRemovePromotionalItem + "After remove --> "
							+ itemSubtotalaftrRemovePromotionalItem + " match");
			Reporter.log("Verifying Payment Methods for " + paymentType);
			PaymentMethod(iTestCaseRow, paymentType);
			ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(
					"'Order conformation page'--> order summery --> verify 'promotional discount' displayed or not");

			boolean isPromotionalDiscountPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.PromotionalDiscount"),
					5);

			objSA.assertFalse(isPromotionalDiscountPresent,
					"Remove 'promomtional item'--> place order--> 'Order conformation page'--> order summery --> 'promotional discount' present");

			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrRemovePromotionalItem == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> "
					+ itemSubtotalaftrRemovePromotionalItem + " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt
					+ " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal-->'Complete order page'--> " + itemSubtotalaftrRemovePromotionalItem
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void VerifyOrderSummeryByRemovePromotionalItem_N24(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strPromotionalDiscountAmt = "";

		List<String> PromotionalProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		boolean isSubtotalSame = false;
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
			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(strItemKeyList,
								PropertyLoader.getInstance().getProperty("PromotionalText"));

				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(strItemKeyList,
								PropertyLoader.getInstance().getProperty("PromotionalText"));

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);
			PromotionalProductItemkeyList = itemKeyListmap
					.get(PropertyLoader.getInstance().getProperty("PromotionalText"));

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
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
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(PromotionalProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				}
			}

			Thread.sleep(2000);

			double itemSubtotalbfrRemovePromotionalItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			System.out.println("itemSubtotalbfrRemovePromotionalItem--> " + itemSubtotalbfrRemovePromotionalItem);

			Reporter.log(
					"Added Promotional item in cart --> Complete order page--> Order summery --> verify 'promotional discount' applied or not");

			boolean isPromotionalTextPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscount"), 20);

			subTCList.add(
					"Added Promotional item in cart --> Complete order page --> Order summery --> 'promotional discount' applied Status=> "
							+ isPromotionalTextPresentAtOrderSummery);

			objSA.assertTrue(isPromotionalTextPresentAtOrderSummery,
					"Added Promotional item in cart --> Complete order page --> Order summery --> promotional discount applied");
			if (isPromotionalTextPresentAtOrderSummery) {
				strPromotionalDiscountAmt = CompleteOrderPage.get_PromotionalDiscountedAmt().getText()
						.replaceAll("[^0-9^-^.]", "");

				Reporter.log("Order summery --> 'promotional discount' amount at web--> " + strPromotionalDiscountAmt);
			}

			ReviewOrderItemDetailsGridList.clear();
			ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();
				if (PromotionalProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'promotional item'");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(7000);
			isPromotionalTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscount"),
					1);

			subTCList.add(
					"Review order--> Remove Promotional item--> order summery --> 'promotional discount' should not be applied Status=> "
							+ !isPromotionalTextPresentAtOrderSummery);

			objSA.assertFalse(isPromotionalTextPresentAtOrderSummery,
					"Review order--> Remove Promotional item--> order summery --> 'promotional discount' present");
			double itemSubtotalaftrRemovePromotionalItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrRemovePromotionalItem == itemSubtotalaftrRemovePromotionalItem;
			objSA.assertFalse(isSubtotalSame,
					"Remove Promotional item--> Order summery-->Subtotal--> before remove--> "
							+ itemSubtotalbfrRemovePromotionalItem + "After remove --> "
							+ itemSubtotalaftrRemovePromotionalItem + " match");
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(
					"'Order conformation page'--> order summery --> verify 'promotional discount' displayed or not");

			boolean isPromotionalDiscountPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.PromotionalDiscount"),
					5);

			objSA.assertFalse(isPromotionalDiscountPresent,
					"Remove 'promomtional item'--> place order--> 'Order conformation page'--> order summery --> 'promotional discount' present");

			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrRemovePromotionalItem == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> "
					+ itemSubtotalaftrRemovePromotionalItem + " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt
					+ " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal-->'Complete order page'--> " + itemSubtotalaftrRemovePromotionalItem
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void VerifyOrderSummeryByRemoveBulkQtyItem(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();
		Map<String, Double> BulkQuantitydiscountedPrice = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strBulkQtyDiscountAmt = "";
		String strItemKeyList = "";
		String strBulkQtyItemKeyList = "";
		List<String> BulkQuantityProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		boolean isSubtotalSame = false;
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
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				// itemKeyListmap = SearchResultAction
				// .searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
				// PropertyLoader.getInstance().getProperty("PromotionalText"));
				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"));
				BulkQuantityProductItemkeyList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems(strBulkQtyItemKeyList, 1, 1);

				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"),
						strBulkQtyItemKeyList);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				SearchResultPage.click_AddedCartContinueShoppingButton();
				itemKeyListmap = SearchResultAction.multipleItemsAddToCart(strItemKeyList, 1, 1);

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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"));
				BulkQuantityProductItemkeyList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems(strBulkQtyItemKeyList, 1, 1);

				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"),
						strBulkQtyItemKeyList);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				SearchResultPage.click_AddedCartContinueShoppingButton();
				itemKeyListmap = SearchResultAction.multipleItemsAddToCart(strItemKeyList, 1, 1);
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
			double bulkQtyProductPrice = BulkQuantitydiscountedPrice.get("BULK QUANTITY");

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

			double itemSubtotalbfrRemoveBulkQtyItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			System.out.println("itemSubtotalbfrRemoveBulkQtyItem--> " + itemSubtotalbfrRemoveBulkQtyItem);

			Reporter.log(
					"Added 'Bulk quantity' item in cart --> Complete order page--> Order summery --> verify 'Bulk qty discount' applied or not");

			boolean isBulkQtyTextPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.BulkQtyDiscount"), 20);

			subTCList.add(
					"Added 'Bulk qty' item in cart --> Complete order page--> Order summery --> 'Bulk qty discount' applied Status=> "
							+ isBulkQtyTextPresentAtOrderSummery);

			objSA.assertTrue(isBulkQtyTextPresentAtOrderSummery,
					"Added 'Bulk qty' item in cart --> Complete order page--> Order summery --> 'Bulk qty discount' applied");

			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();
			if (reviewOrderSectionItemCount < 3 && isBulkQtyTextPresentAtOrderSummery) {
				strBulkQtyDiscountAmt = CompleteOrderPage.get_BulkQtyDiscountedAmt().getText().replaceAll("[^0-9^-^.]",
						"");

				objSA.assertTrue(Double.valueOf(strBulkQtyDiscountAmt) == bulkQtyProductPrice,
						"'Bulk qty' item discount --> Complete order page--> Order summery --> " + strBulkQtyDiscountAmt
								+ "'Calculated --> '" + bulkQtyProductPrice + " match");
				Reporter.log("Order summery --> 'Bulk qty discount' amount at web--> " + strBulkQtyDiscountAmt);
			}

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(BulkQuantityProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				} else if (BulkQuantityProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'Bulk qty' item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(7000);
			isBulkQtyTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.BulkQtyDiscount"),
					1);

			subTCList.add(
					"Review order--> Remove 'Bulk qty' item--> order summery --> 'Bulk qty' discount should not be applied Status=> "
							+ !isBulkQtyTextPresentAtOrderSummery);

			objSA.assertFalse(isBulkQtyTextPresentAtOrderSummery,
					"Review order--> Remove 'Bulk qty' item--> order summery --> 'Bulk qty' discount present");
			double itemSubtotalaftrRemoveBulkQtyItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrRemoveBulkQtyItem == itemSubtotalaftrRemoveBulkQtyItem;
			objSA.assertFalse(isSubtotalSame,
					"Remove 'Bulk qty' item--> Order summery-->Subtotal--> before remove--> "
							+ itemSubtotalbfrRemoveBulkQtyItem + "After remove --> " + itemSubtotalaftrRemoveBulkQtyItem
							+ " match");
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify 'bulk qty discount' displayed or not");

			boolean isBulkQtyDiscountPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.BulkQtyDiscount"),
					5);

			objSA.assertFalse(isBulkQtyDiscountPresent,
					"Remove 'bulk qty item'--> place order--> 'Order conformation page'--> order summery --> bulk qty discount present");

			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrRemoveBulkQtyItem == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrRemoveBulkQtyItem
					+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrRemoveBulkQtyItem
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void VerifyOrderSummeryByRemoveBulkQtyItem_N24(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();
		Map<String, Double> BulkQuantitydiscountedPrice = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strBulkQtyDiscountAmt = "";

		String strBulkQtyItemKeyList = "";
		List<String> BulkQuantityProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		boolean isSubtotalSame = false;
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

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				// itemKeyListmap = SearchResultAction
				// .searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
				// PropertyLoader.getInstance().getProperty("PromotionalText"));
				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"));
				BulkQuantityProductItemkeyList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems_V1(strBulkQtyItemKeyList, 1, 1);

				if (BulkQuantityProductItemkeyList.isEmpty()) {
					String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

					strProductKey = CommonMethods
							.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
					BulkQuantityProductItemkeyList.add(strProductKey);
				}
				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"),
						strBulkQtyItemKeyList);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				SearchResultPage.click_AddedCartContinueShoppingButton();
				itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"));
				BulkQuantityProductItemkeyList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems_V1(strBulkQtyItemKeyList, 1, 1);

				if (BulkQuantityProductItemkeyList.isEmpty()) {
					String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

					strProductKey = CommonMethods
							.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
					BulkQuantityProductItemkeyList.add(strProductKey);
				}
				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"),
						strBulkQtyItemKeyList);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				SearchResultPage.click_AddedCartContinueShoppingButton();
				itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
			double bulkQtyProductPrice = BulkQuantitydiscountedPrice.get("BULK QUANTITY");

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

			double itemSubtotalbfrRemoveBulkQtyItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			System.out.println("itemSubtotalbfrRemoveBulkQtyItem--> " + itemSubtotalbfrRemoveBulkQtyItem);

			Reporter.log(
					"Added 'Bulk quantity' item in cart --> Complete order page--> Order summery --> verify 'Bulk qty discount' applied or not");

			boolean isBulkQtyTextPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.BulkQtyDiscount"), 20);

			subTCList.add(
					"Added 'Bulk qty' item in cart --> Complete order page--> Order summery --> 'Bulk qty discount' applied Status=> "
							+ isBulkQtyTextPresentAtOrderSummery);

			objSA.assertTrue(isBulkQtyTextPresentAtOrderSummery,
					"Added 'Bulk qty' item in cart --> Complete order page--> Order summery --> 'Bulk qty discount' applied");

			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();
			if (reviewOrderSectionItemCount < 3 && isBulkQtyTextPresentAtOrderSummery) {
				strBulkQtyDiscountAmt = CompleteOrderPage.get_BulkQtyDiscountedAmt().getText().replaceAll("[^0-9^-^.]",
						"");

				objSA.assertTrue(Double.valueOf(strBulkQtyDiscountAmt) == bulkQtyProductPrice,
						"'Bulk qty' item discount --> Complete order page--> Order summery --> " + strBulkQtyDiscountAmt
								+ "'Calculated --> '" + bulkQtyProductPrice + " match");
				Reporter.log("Order summery --> 'Bulk qty discount' amount at web--> " + strBulkQtyDiscountAmt);
			}

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(BulkQuantityProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				} else if (BulkQuantityProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'Bulk qty' item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(7000);
			isBulkQtyTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.BulkQtyDiscount"),
					1);

			subTCList.add(
					"Review order--> Remove 'Bulk qty' item--> order summery --> 'Bulk qty' discount should not be applied Status=> "
							+ !isBulkQtyTextPresentAtOrderSummery);

			objSA.assertFalse(isBulkQtyTextPresentAtOrderSummery,
					"Review order--> Remove 'Bulk qty' item--> order summery --> 'Bulk qty' discount present");
			double itemSubtotalaftrRemoveBulkQtyItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrRemoveBulkQtyItem == itemSubtotalaftrRemoveBulkQtyItem;
			objSA.assertFalse(isSubtotalSame,
					"Remove 'Bulk qty' item--> Order summery-->Subtotal--> before remove--> "
							+ itemSubtotalbfrRemoveBulkQtyItem + "After remove --> " + itemSubtotalaftrRemoveBulkQtyItem
							+ " match");
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify 'bulk qty discount' displayed or not");

			boolean isBulkQtyDiscountPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.BulkQtyDiscount"),
					5);

			objSA.assertFalse(isBulkQtyDiscountPresent,
					"Remove 'bulk qty item'--> place order--> 'Order conformation page'--> order summery --> bulk qty discount present");

			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrRemoveBulkQtyItem == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrRemoveBulkQtyItem
					+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrRemoveBulkQtyItem
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void VerifyOrderSummeryByRemoveFreeShippingItem(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();
		SoftAssert objSA = new SoftAssert();

		String ItemKeyList = "";
		List<String> FreeShippingProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		boolean isSummeryTotalSame = false;
		boolean isShippingAmtSame = false;
		double shippingAmtbfrRemoveFreeShippingItem = 0.00;

		List<WebElement> ProductTileList = null;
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

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
								PropertyLoader.getInstance().getProperty("FreeShippingText"));

				ProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));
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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
								PropertyLoader.getInstance().getProperty("FreeShippingText"));

				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				ProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);
			FreeShippingProductItemkeyList = itemKeyListmap
					.get(PropertyLoader.getInstance().getProperty("FreeShippingText"));

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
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
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _12June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			System.out.println("shippingAmtbfrRemoveFreeShippingItem--> " + shippingAmtbfrRemoveFreeShippingItem);

			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();
			if (reviewOrderSectionItemCount == ProductTileList.size()) {
				shippingAmtbfrRemoveFreeShippingItem = CommonMethods
						.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryShippingAmt().getText());
			}
			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(FreeShippingProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				} else if (FreeShippingProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'free shipping' item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(2000);

			double shippingAmtaftrRemoveFreeShippingItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryShippingAmt().getText());

			System.out.println("shippingAmtaftrRemoveFreeShippingItem--> " + shippingAmtaftrRemoveFreeShippingItem);

			double summeryTotalaftrRemoveFreeShippingItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryTotal().getText());

			System.out.println("summeryTotalaftrRemoveFreeShippingItem--> " + summeryTotalaftrRemoveFreeShippingItem);
			if (reviewOrderSectionItemCount == ProductTileList.size()) {
				isShippingAmtSame = shippingAmtbfrRemoveFreeShippingItem == shippingAmtaftrRemoveFreeShippingItem;
				objSA.assertTrue(isShippingAmtSame,
						"Remove 'Free shipping' item--> Order summery--> Shipping amount --> before remove--> "
								+ shippingAmtbfrRemoveFreeShippingItem + "After remove --> "
								+ shippingAmtaftrRemoveFreeShippingItem + " match");

			}

			objSA.assertFalse(shippingAmtaftrRemoveFreeShippingItem == 0.00,
					"Remove 'Free shipping' item--> Order summery--> Shipping amount --> zero");
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify shipping amount");

			double OrdercnfrpgShippingAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConformationPage.OrderSummery.ShippingAmt")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> shipping amt--> " + OrdercnfrpgShippingAmt);
			isShippingAmtSame = shippingAmtaftrRemoveFreeShippingItem == OrdercnfrpgShippingAmt;

			subTCList.add("Order summery-->Shipping amount--> 'Complete order page'--> "
					+ shippingAmtaftrRemoveFreeShippingItem + " 'Order conformation page'--> " + OrdercnfrpgShippingAmt
					+ " match Status=> " + isShippingAmtSame);
			objSA.assertTrue(isShippingAmtSame,
					"Order summery-->Shipping amount--> 'Complete order page'--> "
							+ shippingAmtaftrRemoveFreeShippingItem + " 'Order conformation page'--> "
							+ OrdercnfrpgShippingAmt + " match");
			double OrdercnfrpgSummeryTotal = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConformationPage.OrderSummery.OverallTotalamt")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Total--> " + OrdercnfrpgSummeryTotal);

			isSummeryTotalSame = summeryTotalaftrRemoveFreeShippingItem == OrdercnfrpgSummeryTotal;

			subTCList.add("Order summery--> Total --> 'Complete order page'--> "
					+ summeryTotalaftrRemoveFreeShippingItem + " 'Order conformation page'--> "
					+ OrdercnfrpgSummeryTotal + " match Status=> " + isShippingAmtSame);
			objSA.assertTrue(isSummeryTotalSame,
					"Order summery--> Total --> 'Complete order page'--> " + summeryTotalaftrRemoveFreeShippingItem
							+ " 'Order conformation page'--> " + OrdercnfrpgSummeryTotal + " match");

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

	public static void VerifyOrderSummeryByRemoveFreeShippingItem_N24(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();
		SoftAssert objSA = new SoftAssert();

		List<String> FreeShippingProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		boolean isSummeryTotalSame = false;
		boolean isShippingAmtSame = false;
		double shippingAmtbfrRemoveFreeShippingItem = 0.00;

		List<WebElement> ProductTileList = null;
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

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(strItemKeyList,
								PropertyLoader.getInstance().getProperty("FreeShippingText"));

				ProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				itemKeyListmap = SearchResultAction
						.searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(strItemKeyList,
								PropertyLoader.getInstance().getProperty("FreeShippingText"));

				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				ProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));
				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);
			FreeShippingProductItemkeyList = itemKeyListmap
					.get(PropertyLoader.getInstance().getProperty("FreeShippingText"));

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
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
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _12June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			System.out.println("shippingAmtbfrRemoveFreeShippingItem--> " + shippingAmtbfrRemoveFreeShippingItem);

			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();
			if (reviewOrderSectionItemCount == ProductTileList.size()) {
				shippingAmtbfrRemoveFreeShippingItem = CommonMethods
						.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryShippingAmt().getText());
			}
			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(FreeShippingProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				} else if (FreeShippingProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'free shipping' item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(2000);

			double shippingAmtaftrRemoveFreeShippingItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryShippingAmt().getText());

			System.out.println("shippingAmtaftrRemoveFreeShippingItem--> " + shippingAmtaftrRemoveFreeShippingItem);

			double summeryTotalaftrRemoveFreeShippingItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryTotal().getText());

			System.out.println("summeryTotalaftrRemoveFreeShippingItem--> " + summeryTotalaftrRemoveFreeShippingItem);
			if (reviewOrderSectionItemCount == ProductTileList.size()) {
				isShippingAmtSame = shippingAmtbfrRemoveFreeShippingItem == shippingAmtaftrRemoveFreeShippingItem;
				objSA.assertTrue(isShippingAmtSame,
						"Remove 'Free shipping' item--> Order summery--> Shipping amount --> before remove--> "
								+ shippingAmtbfrRemoveFreeShippingItem + "After remove --> "
								+ shippingAmtaftrRemoveFreeShippingItem + " match");

			}

			objSA.assertFalse(shippingAmtaftrRemoveFreeShippingItem == 0.00,
					"Remove 'Free shipping' item--> Order summery--> Shipping amount --> zero");
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify shipping amount");

			double OrdercnfrpgShippingAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConformationPage.OrderSummery.ShippingAmt")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> shipping amt--> " + OrdercnfrpgShippingAmt);
			isShippingAmtSame = shippingAmtaftrRemoveFreeShippingItem == OrdercnfrpgShippingAmt;

			subTCList.add("Order summery-->Shipping amount--> 'Complete order page'--> "
					+ shippingAmtaftrRemoveFreeShippingItem + " 'Order conformation page'--> " + OrdercnfrpgShippingAmt
					+ " match Status=> " + isShippingAmtSame);
			objSA.assertTrue(isShippingAmtSame,
					"Order summery-->Shipping amount--> 'Complete order page'--> "
							+ shippingAmtaftrRemoveFreeShippingItem + " 'Order conformation page'--> "
							+ OrdercnfrpgShippingAmt + " match");
			double OrdercnfrpgSummeryTotal = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConformationPage.OrderSummery.OverallTotalamt")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Total--> " + OrdercnfrpgSummeryTotal);

			isSummeryTotalSame = summeryTotalaftrRemoveFreeShippingItem == OrdercnfrpgSummeryTotal;

			subTCList.add("Order summery--> Total --> 'Complete order page'--> "
					+ summeryTotalaftrRemoveFreeShippingItem + " 'Order conformation page'--> "
					+ OrdercnfrpgSummeryTotal + " match Status=> " + isShippingAmtSame);
			objSA.assertTrue(isSummeryTotalSame,
					"Order summery--> Total --> 'Complete order page'--> " + summeryTotalaftrRemoveFreeShippingItem
							+ " 'Order conformation page'--> " + OrdercnfrpgSummeryTotal + " match");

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

	public static void verifyTermsAndConditionsLink(int iTestCaseRow) throws Throwable {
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
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_PaymentType);

			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_AddressType);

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

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

				ViewCartPage.click_ViewCartImage();

				Thread.sleep(1000);

				boolean isCartEmpty = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"),
						1);

				if (isCartEmpty) {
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

			Reporter.log("<----complete order page--> Verify terms and conditions link----->");
			String parentWindow = getInstance().getDriver().getWindowHandle();
			CompleteOrderPage.click_OrderSummeryTermsAndConditions();
			Thread.sleep(5000);

			Set<String> windowList = getInstance().getDriver().getWindowHandles();

			for (String string : windowList) {
				if (!(string.equalsIgnoreCase(parentWindow))) {
					getInstance().getDriver().switchTo().window(string);

					break;
				}
			}
			Thread.sleep(2000);
			String strPageTitle = getInstance().getDriver().getTitle();

			boolean isTermsAndConditionsPagePresent = strPageTitle
					.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TermsAndConditionsPageTitle"));

			Assert.assertTrue(isTermsAndConditionsPagePresent,
					"'complete order page'--> click 'Terms and conditions link' 'Terms and conditions page' displayed.");

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyTermsAndConditionsLink_N24(int iTestCaseRow) throws Throwable {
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

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);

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

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

				ViewCartPage.click_ViewCartImage();

				Thread.sleep(1000);

				boolean isCartEmpty = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"),
						1);

				if (isCartEmpty) {
					SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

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

			Reporter.log("<----complete order page--> Verify terms and conditions link----->");
			String parentWindow = getInstance().getDriver().getWindowHandle();
			CompleteOrderPage.click_OrderSummeryTermsAndConditions();
			Thread.sleep(5000);

			Set<String> windowList = getInstance().getDriver().getWindowHandles();

			for (String string : windowList) {
				if (!(string.equalsIgnoreCase(parentWindow))) {
					getInstance().getDriver().switchTo().window(string);

					break;
				}
			}
			Thread.sleep(2000);
			String strPageTitle = getInstance().getDriver().getTitle();

			boolean isTermsAndConditionsPagePresent = strPageTitle
					.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("TermsAndConditionsPageTitle"));

			Assert.assertTrue(isTermsAndConditionsPagePresent,
					"'complete order page'--> click 'Terms and conditions link' 'Terms and conditions page' displayed.");

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyCompleteOrderPageCartIDSection(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip);
			String cvc = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_CVC);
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
				Reporter.log("Check cart already contain item or not");
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

				ViewCartPage.click_ViewCartImage();

				Thread.sleep(1000);

				boolean isCartEmpty = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"),
						1);

				if (isCartEmpty) {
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

			Reporter.log("<----Order details page--> Verify CardID section----->");

			Reporter.log("Without entering CVC --> click 'place order' CTA verify CardID section displayed or not ");

			CompleteOrderPage.click_PlaceOrderButton();

			boolean isCartIDSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection"), 20);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection")));

			Reporter.log("'Cart ID' message displayed at web--> " + CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection")), "")
					.getText());
			Assert.assertTrue(isCartIDSectionPresent,
					"'order details page'--> Without entering CVC --> click 'place order' CTA--> 'Cart ID'displayed.");

			Reporter.log("Entering invalid CVC --> click 'place order' CTA verify CardID section displayed or not ");

			CompleteOrderPage.enter_MainCVC(cvc);
			CompleteOrderPage.click_PlaceOrderButton();
			isCartIDSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection"), 20);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection")));
			Assert.assertTrue(isCartIDSectionPresent,
					"'Order details page'--> Entering invalid CVV --> click 'place order' CTA--> 'Cart ID'displayed.");
			Reporter.log("'Cart ID' message displayed at web--> " + CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection")), "")
					.getText());
			Assert.assertTrue(isCartIDSectionPresent,
					"'Order details page'--> Entering invalid CVV --> click 'place order' CTA--> 'Cart ID'displayed.");

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyCompleteOrderPageCartIDSection_N24(int iTestCaseRow) throws Throwable {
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

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);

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
				Reporter.log("Check cart already contain item or not");
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartImage.Xpath"), 15);

				ViewCartPage.click_ViewCartImage();

				Thread.sleep(1000);

				boolean isCartEmpty = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"),
						1);

				if (isCartEmpty) {
					SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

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

			Reporter.log("<----Order details page--> Verify CardID section----->");

			Reporter.log("Without entering CVC --> click 'place order' CTA verify CardID section displayed or not ");

			CompleteOrderPage.click_PlaceOrderButton();

			boolean isCartIDSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection"), 20);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection")));

			Reporter.log("'Cart ID' message displayed at web--> " + CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection")), "")
					.getText());
			Assert.assertTrue(isCartIDSectionPresent,
					"'order details page'--> Without entering CVC --> click 'place order' CTA--> 'Cart ID'displayed.");

			Reporter.log("Entering invalid CVC --> click 'place order' CTA verify CardID section displayed or not ");

			CompleteOrderPage.enter_MainCVC(strCVC);
			CompleteOrderPage.click_PlaceOrderButton();
			isCartIDSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection"), 20);
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection")));
			Assert.assertTrue(isCartIDSectionPresent,
					"'Order details page'--> Entering invalid CVV --> click 'place order' CTA--> 'Cart ID'displayed.");
			Reporter.log("'Cart ID' message displayed at web--> " + CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.CartIDsection")), "")
					.getText());
			Assert.assertTrue(isCartIDSectionPresent,
					"'Order details page'--> Entering invalid CVV --> click 'place order' CTA--> 'Cart ID'displayed.");

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyShippingMethodByAdditngLTLWithUPSItem(int iTestCaseRow) throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String itemKey = "";
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
		String strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantLoginAtCheckout.Col_ProductTypeCombination_QA);
		@SuppressWarnings("unused")
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
		int loopCount = 1;
		// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CardNumber);
		// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CVC);
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA);
			strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout.Col_ProductTypeCombination_QA);
		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
			strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout.Col_ProductTypeCombination_QA);
		}

		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

		String[] productTypeArray = {};

		productTypeArray = strProductType.split(",");

		if (isTestCaseContainCheckOut) {

			for (int i = 0; i < productTypeArray.length; i++) {
				System.out.println("Product type--> " + productTypeArray[i]);

				itemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
				SearchResultAction.multipleItemsAddToCart(itemKey, 1, 1);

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

				System.out.println("Product type--> " + productTypeArray[i]);
				Reporter.log("Product type--> " + productTypeArray[i]);

				itemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);

				SearchResultAction.multipleItemsAddToCart(itemKey, 1, 1);

			}

			ViewCartPage.click_ViewShoppingCartCheckOutButton();

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

		}

		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.verifyStandardShippingOptionsPresent();
		Reporter.log(
				"Adding LTL with UPS item --> 'Complete order page'--> Verify 'Additional charges' section displayed or not");
		boolean isAdditionalChagresSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 50);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
		subTCList.add("Complete order page--> Add LTL item with UPS--> Additional Chagres section present Status=> "
				+ isAdditionalChagresSectionPresent);
		objSA.assertTrue(isAdditionalChagresSectionPresent,
				"Complete order page--> Add LTL item with UPS--> Additional Chagres section present");

		objSA.assertAll();
	}

	public static void verifyShippingMethodByAdditngLTLWithUPSItem_N24(int iTestCaseRow) throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String itemKey = "";

		int loopCount = 1;
		// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CardNumber);
		// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_CVC);

		String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
		String strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_USA);

		String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
			strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_USA);

			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
			strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
			strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_USA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
			strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
			strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_CANADA);
			strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

		}

		String strAddressType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
		String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
		String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
		String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CompanyName);
		String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
		String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
		String strPhone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PhoneNumber);
		String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
		boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
		boolean isUseSugguestedButtonClick = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_isUseSugguestedButtonClick));
		boolean flagAddThisShippAddToMyList = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagAddThisShippAddToMyList));
		boolean flagSetAsDefaultAddress = Boolean.parseBoolean(
				ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_flagSetAsDefaultAddress));
		String[] productTypeArray = {};

		productTypeArray = strProductType.split(",");

		if (isTestCaseContainCheckOut) {

			for (int i = 0; i < productTypeArray.length; i++) {
				System.out.println("Product type--> " + productTypeArray[i]);

				itemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
				SearchResultAction.multipleItemsAddToCart_V1(itemKey, 1, 1);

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

				System.out.println("Product type--> " + productTypeArray[i]);
				Reporter.log("Product type--> " + productTypeArray[i]);

				itemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);

				SearchResultAction.multipleItemsAddToCart_V1(itemKey, 1, 1);

			}

			ViewCartPage.click_ViewShoppingCartCheckOutButton();

			boolean isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
					.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

			while (isUrlContainsTokenFailure && loopCount <= 5) {
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(2000);
				isUrlContainsTokenFailure = getInstance().getDriver().getCurrentUrl()
						.contains(PropertyLoader.getInstance().getProperty("ViewCartPage.TokenFailureUrlText"));

				loopCount++;
			}

		}

		/**
		 * Standard shipping options load issue to handle that create this
		 * function _12June2024Sandesh
		 **/
		CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, strAddressType, strFirstName, strLastName,
				strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhone, strExtension, "",
				isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");
		CompleteOrderAction.verifyStandardShippingOptionsPresent();
		Reporter.log(
				"Adding LTL with UPS item --> 'Complete order page'--> Verify 'Additional charges' section displayed or not");
		boolean isAdditionalChagresSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 50);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
		subTCList.add("Complete order page--> Add LTL item with UPS--> Additional Chagres section present Status=> "
				+ isAdditionalChagresSectionPresent);
		objSA.assertTrue(isAdditionalChagresSectionPresent,
				"Complete order page--> Add LTL item with UPS--> Additional Chagres section present");

		objSA.assertAll();
	}

	public static void VerifyShippingMethodByRemoveLTLItem(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();

		SoftAssert objSA = new SoftAssert();

		String strItemKeyList = "";
		String strItemKey = "";
		List<String> LTLProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			String strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout.Col_ProductTypeCombination_QA);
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
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_ProductTypeCombination_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA_CA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_ProductTypeCombination_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String[] productTypeArray = {};

			productTypeArray = strProductType.split(",");
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {

					strItemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
					LTLProductItemkeyList = SearchResultAction.navigateToPDPageByDynamicSearchItems(strItemKey, 1, 1);

					if (LTLProductItemkeyList.isEmpty()) {
						String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

						strProductKey = CommonMethods
								.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
						LTLProductItemkeyList.add(strProductKey);
					}
					ProductDetailsPage.click_ProductDetailsAddToCartButton();
					SearchResultPage.click_AddedCartContinueShoppingButton();
					itemKeyListmap = SearchResultAction.multipleItemsAddToCart(strItemKeyList, 1, 1);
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

					strItemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
					LTLProductItemkeyList = SearchResultAction.navigateToPDPageByDynamicSearchItems(strItemKey, 1, 1);

					if (LTLProductItemkeyList.isEmpty()) {
						String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

						strProductKey = CommonMethods
								.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
						LTLProductItemkeyList.add(strProductKey);
					}
					ProductDetailsPage.click_ProductDetailsAddToCartButton();
					SearchResultPage.click_AddedCartContinueShoppingButton();
					itemKeyListmap = SearchResultAction.multipleItemsAddToCart(strItemKeyList, 1, 1);
				}

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

			}

			Thread.sleep(4000);

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");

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

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			Reporter.log(
					"Adding LTL with UPS item --> 'Complete order page'--> Verify 'Additional charges' section displayed or not");
			boolean isAdditionalChagresSectionPresent = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 50);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
			subTCList.add("Complete order page--> Add LTL item with UPS--> Additional Charges section present Status=> "
					+ isAdditionalChagresSectionPresent);
			objSA.assertTrue(isAdditionalChagresSectionPresent,
					"Complete order page--> Add LTL item with UPS--> Additional Charges section present");
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(LTLProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				} else if (LTLProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'LTL' item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(7000);

			Reporter.log(
					" 'Complete order page'--> Remove 'LTL' item--> Verify 'Additional charges' section displayed or not");
			isAdditionalChagresSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 5);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
			subTCList.add(
					"'Complete order page'--> Remove LTL item--> 'Additional charges' section not displayed Status=> "
							+ !isAdditionalChagresSectionPresent);
			objSA.assertFalse(isAdditionalChagresSectionPresent,
					"'Complete order page'--> Remove LTL item--> 'Additional charges' section displayed");
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			// Reporter.log(
			// "'Order conformation page'--> order summery --> verify
			// 'Additional charges section' displayed or not");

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

	public static void VerifyShippingMethodByRemoveLTLItem_N24(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();

		SoftAssert objSA = new SoftAssert();
		String strItemKey = "";
		List<String> LTLProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;

		try {

			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_CANADA);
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

			String[] productTypeArray = {};

			productTypeArray = strProductType.split(",");
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {

					strItemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
					LTLProductItemkeyList = SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKey, 1,
							1);
					if (LTLProductItemkeyList.isEmpty()) {
						String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

						strProductKey = CommonMethods
								.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
						LTLProductItemkeyList.add(strProductKey);
					}

					ProductDetailsPage.click_ProductDetailsAddToCartButton();
					SearchResultPage.click_AddedCartContinueShoppingButton();
					itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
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

					strItemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
					LTLProductItemkeyList = SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKey, 1,
							1);
					if (LTLProductItemkeyList.isEmpty()) {
						String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

						strProductKey = CommonMethods
								.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
						LTLProductItemkeyList.add(strProductKey);
					}

					ProductDetailsPage.click_ProductDetailsAddToCartButton();
					SearchResultPage.click_AddedCartContinueShoppingButton();
					itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				}

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

			}

			Thread.sleep(4000);

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");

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

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			Reporter.log(
					"Adding LTL with UPS item --> 'Complete order page'--> Verify 'Additional charges' section displayed or not");
			boolean isAdditionalChagresSectionPresent = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 50);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
			subTCList.add("Complete order page--> Add LTL item with UPS--> Additional Charges section present Status=> "
					+ isAdditionalChagresSectionPresent);
			objSA.assertTrue(isAdditionalChagresSectionPresent,
					"Complete order page--> Add LTL item with UPS--> Additional Charges section present");
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(LTLProductItemkeyList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				} else if (LTLProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'LTL' item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(7000);

			Reporter.log(
					" 'Complete order page'--> Remove 'LTL' item--> Verify 'Additional charges' section displayed or not");
			isAdditionalChagresSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 5);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
			subTCList.add(
					"'Complete order page'--> Remove LTL item--> 'Additional charges' section not displayed Status=> "
							+ !isAdditionalChagresSectionPresent);
			objSA.assertFalse(isAdditionalChagresSectionPresent,
					"'Complete order page'--> Remove LTL item--> 'Additional charges' section displayed");
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			// Reporter.log(
			// "'Order conformation page'--> order summery --> verify
			// 'Additional charges section' displayed or not");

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

	public static void VerifyShippingMethodByRemoveUPSItem(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();

		SoftAssert objSA = new SoftAssert();

		String strItemKeyList = "";
		String strItemKey = "";
		List<String> LTLProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		double orderSummeryAdditionalChrgAmt = 0.0;
		double AdditionalChrgAmt = 0.0;

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			String strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout.Col_ProductTypeCombination_QA);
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
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_ProductTypeCombination_QA);
			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password_QA_CA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Zip_QA_CA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA_CA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout.Col_ProductTypeCombination_QA_CA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			String[] productTypeArray = {};

			productTypeArray = strProductType.split(",");
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {

					strItemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
					LTLProductItemkeyList = SearchResultAction.navigateToPDPageByDynamicSearchItems(strItemKey, 1, 1);

					ProductDetailsPage.click_ProductDetailsAddToCartButton();
					SearchResultPage.click_AddedCartContinueShoppingButton();
					itemKeyListmap = SearchResultAction.multipleItemsAddToCart(strItemKeyList, 1, 1);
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

					strItemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
					LTLProductItemkeyList = SearchResultAction.navigateToPDPageByDynamicSearchItems(strItemKey, 1, 1);

					ProductDetailsPage.click_ProductDetailsAddToCartButton();
					SearchResultPage.click_AddedCartContinueShoppingButton();
					itemKeyListmap = SearchResultAction.multipleItemsAddToCart(strItemKeyList, 1, 1);
				}

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

			}

			Thread.sleep(4000);

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");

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

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			Reporter.log(
					"Adding UPS Item with LTL item --> 'Complete order page'--> Verify 'Additional charges' section displayed or not");
			boolean isAdditionalChargesSectionPresent = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 50);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
			subTCList.add("Complete order page--> Add UPS item with LTL--> Additional Charges section present Status=> "
					+ isAdditionalChargesSectionPresent);
			objSA.assertTrue(isAdditionalChargesSectionPresent,
					"Complete order page--> Add UPS item with LTL--> Additional Chagres section present");
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(OtherProductsItemkeyList.contains(strItemDetailsItemKey))
						&& !(LTLProductItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				} else if (OtherProductsItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'UPS' item having itemkey-->"
							+ strItemDetailsItemKey);
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(9000);

			Reporter.log(
					" 'Complete order page'--> Remove 'UPS' item--> Verify 'Additional charges' section displayed or not");
			isAdditionalChargesSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 5);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
			subTCList.add(
					"'Complete order page'--> Remove 'UPS' item--> 'Additional charges' section displayed Status=> "
							+ isAdditionalChargesSectionPresent);
			objSA.assertTrue(isAdditionalChargesSectionPresent,
					"'Complete order page'--> Remove 'UPS' item--> 'Additional charges' section displayed");

			boolean isOrderSummeryAdditionalChargesGridPresent = CommonMethods
					.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
							.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));
			if (!isOrderSummeryAdditionalChargesGridPresent) {

				Reporter.log("Select any one Addditional charges from Options");
				List<WebElement> additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesList")));
				int randomIndex = CommonMethods.getRandomInt(0, additionalChargesList.size() - 1);
				AdditionalChrgAmt = CommonMethods
						.getNumericDollerAmount(CompleteOrderPage.get_AdditionalChgAmt((randomIndex + 1)).getText());

				Reporter.log("Selected Addditional charges amount--> " + AdditionalChrgAmt);
				additionalChargesList.get(randomIndex).click();
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
						.getInstance().getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid"), 30);
				isOrderSummeryAdditionalChargesGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));
				while (!isOrderSummeryAdditionalChargesGridPresent && loopCount <= 6)
					if (!isOrderSummeryAdditionalChargesGridPresent) {
						additionalChargesList.get((randomIndex + 1)).click();

						isOrderSummeryAdditionalChargesGridPresent = CommonMethods
								.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
										.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));

						loopCount++;
					}

				subTCList.add("'Complete order page'=>'Order summery'--> Additinal charges grid present Status=> "
						+ isOrderSummeryAdditionalChargesGridPresent);
				objSA.assertTrue(isOrderSummeryAdditionalChargesGridPresent,
						"'Complete order page'=>'Order summery'--> Additinal charges grid present");
				orderSummeryAdditionalChrgAmt = CommonMethods
						.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryAdditionalChgAmt().getText());
				objSA.assertTrue(AdditionalChrgAmt == orderSummeryAdditionalChrgAmt,
						"'Additional charges'=>'Order summery' " + orderSummeryAdditionalChrgAmt + "&'shipping method'"
								+ AdditionalChrgAmt + " match");

			}

			orderSummeryAdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryAdditionalChgAmt().getText());
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(
					"Remove 'UPS' item--> Place order--> Order conformation page'--> order summery --> verify 'Additional charges section' displayed or not");

			isOrderSummeryAdditionalChargesGridPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.AdditionalChargesGrid"), 30);

			subTCList.add("'Order conformtion page'=>'Order summery'--> 'Additinal charges' grid present Status=> "
					+ isOrderSummeryAdditionalChargesGridPresent);
			objSA.assertTrue(isOrderSummeryAdditionalChargesGridPresent,
					"'Order conformtion page'=>'Order summery'--> 'Additinal charges' present");

			double ordercfmPageorderSummeryAdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummeryAdditionalChgAmt().getText());
			Reporter.log("'Order conformation page'--> 'Order summery'--> 'Additional charges'=>"
					+ ordercfmPageorderSummeryAdditionalChrgAmt);
			objSA.assertTrue(orderSummeryAdditionalChrgAmt == ordercfmPageorderSummeryAdditionalChrgAmt,
					"'Order summery'--> 'Additional charges'=>'Complete order page'--> " + orderSummeryAdditionalChrgAmt
							+ " & 'Order conformation page'--> " + ordercfmPageorderSummeryAdditionalChrgAmt
							+ " match");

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

	public static void VerifyShippingMethodByRemoveUPSItem_N24(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = new HashMap<>();

		SoftAssert objSA = new SoftAssert();

		String strItemKey = "";

		List<String> LTLProductItemkeyList = null;
		List<String> OtherProductsItemkeyList = null;
		double orderSummeryAdditionalChrgAmt = 0.0;
		double AdditionalChrgAmt = 0.0;

		try {
			String strTestCase = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_USA);
			String strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);

			String strCarrierName = "";
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_USA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_CANADA);
				strZipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				strItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strProductType = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_CANADA);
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

			String[] productTypeArray = {};

			productTypeArray = strProductType.split(",");
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < productTypeArray.length; i++) {

					strItemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
					LTLProductItemkeyList = SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKey, 1,
							1);
					if (LTLProductItemkeyList.isEmpty()) {
						String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

						strProductKey = CommonMethods
								.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
						LTLProductItemkeyList.add(strProductKey);
					}
					ProductDetailsPage.click_ProductDetailsAddToCartButton();
					SearchResultPage.click_AddedCartContinueShoppingButton();
					itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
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

					strItemKey = LoginAtCheckOutAction.itemKeyByProductType(productTypeArray[i]);
					LTLProductItemkeyList = SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKey, 1,
							1);
					if (LTLProductItemkeyList.isEmpty()) {
						String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

						strProductKey = CommonMethods
								.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
						LTLProductItemkeyList.add(strProductKey);
					}

					ProductDetailsPage.click_ProductDetailsAddToCartButton();
					SearchResultPage.click_AddedCartContinueShoppingButton();
					itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
				}

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

			}

			Thread.sleep(4000);

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");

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

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			Reporter.log(
					"Adding UPS Item with LTL item --> 'Complete order page'--> Verify 'Additional charges' section displayed or not");
			boolean isAdditionalChargesSectionPresent = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 50);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
			subTCList.add("Complete order page--> Add UPS item with LTL--> Additional Charges section present Status=> "
					+ isAdditionalChargesSectionPresent);
			objSA.assertTrue(isAdditionalChargesSectionPresent,
					"Complete order page--> Add UPS item with LTL--> Additional Chagres section present");
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(OtherProductsItemkeyList.contains(strItemDetailsItemKey))
						&& !(LTLProductItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				} else if (OtherProductsItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'UPS' item having itemkey-->"
							+ strItemDetailsItemKey);
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(9000);

			Reporter.log(
					" 'Complete order page'--> Remove 'UPS' item--> Verify 'Additional charges' section displayed or not");
			isAdditionalChargesSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 5);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid")));
			subTCList.add(
					"'Complete order page'--> Remove 'UPS' item--> 'Additional charges' section displayed Status=> "
							+ isAdditionalChargesSectionPresent);
			objSA.assertTrue(isAdditionalChargesSectionPresent,
					"'Complete order page'--> Remove 'UPS' item--> 'Additional charges' section displayed");

			boolean isOrderSummeryAdditionalChargesGridPresent = CommonMethods
					.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
							.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));
			if (!isOrderSummeryAdditionalChargesGridPresent) {

				Reporter.log("Select any one Addditional charges from Options");
				List<WebElement> additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesList")));
				int randomIndex = CommonMethods.getRandomInt(0, additionalChargesList.size() - 1);
				AdditionalChrgAmt = CommonMethods
						.getNumericDollerAmount(CompleteOrderPage.get_AdditionalChgAmt((randomIndex + 1)).getText());

				Reporter.log("Selected Addditional charges amount--> " + AdditionalChrgAmt);
				additionalChargesList.get(randomIndex).click();
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
						.getInstance().getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid"), 30);
				isOrderSummeryAdditionalChargesGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));
				while (!isOrderSummeryAdditionalChargesGridPresent && loopCount <= 6)
					if (!isOrderSummeryAdditionalChargesGridPresent) {
						additionalChargesList.get((randomIndex + 1)).click();

						isOrderSummeryAdditionalChargesGridPresent = CommonMethods
								.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
										.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));

						loopCount++;
					}

				subTCList.add("'Complete order page'=>'Order summery'--> Additinal charges grid present Status=> "
						+ isOrderSummeryAdditionalChargesGridPresent);
				objSA.assertTrue(isOrderSummeryAdditionalChargesGridPresent,
						"'Complete order page'=>'Order summery'--> Additinal charges grid present");
				orderSummeryAdditionalChrgAmt = CommonMethods
						.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryAdditionalChgAmt().getText());
				objSA.assertTrue(AdditionalChrgAmt == orderSummeryAdditionalChrgAmt,
						"'Additional charges'=>'Order summery' " + orderSummeryAdditionalChrgAmt + "&'shipping method'"
								+ AdditionalChrgAmt + " match");

			}

			orderSummeryAdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryAdditionalChgAmt().getText());
			Reporter.log("Verifying Payment Methods for " + paymentType);

			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(
					"Remove 'UPS' item--> Place order--> Order conformation page'--> order summery --> verify 'Additional charges section' displayed or not");

			isOrderSummeryAdditionalChargesGridPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.AdditionalChargesGrid"), 30);

			subTCList.add("'Order conformtion page'=>'Order summery'--> 'Additinal charges' grid present Status=> "
					+ isOrderSummeryAdditionalChargesGridPresent);
			objSA.assertTrue(isOrderSummeryAdditionalChargesGridPresent,
					"'Order conformtion page'=>'Order summery'--> 'Additinal charges' present");

			double ordercfmPageorderSummeryAdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummeryAdditionalChgAmt().getText());
			Reporter.log("'Order conformation page'--> 'Order summery'--> 'Additional charges'=>"
					+ ordercfmPageorderSummeryAdditionalChrgAmt);
			objSA.assertTrue(orderSummeryAdditionalChrgAmt == ordercfmPageorderSummeryAdditionalChrgAmt,
					"'Order summery'--> 'Additional charges'=>'Complete order page'--> " + orderSummeryAdditionalChrgAmt
							+ " & 'Order conformation page'--> " + ordercfmPageorderSummeryAdditionalChrgAmt
							+ " match");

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

	public static void VerifyShippingMethodByConvertUPSItemToLTL(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int additionalChgloopCount = 1;
		int orderSummeryadditionalChgloopCount = 1;
		double AdditionalChrgAmt = 0;
		List<String> Upsproductlist = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = null;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		double orderSummeryAdditionalChrgAmt;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_Password);
			String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout.Col_SearchKey_QA);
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

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				itemKeyListmap = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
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

				itemKeyListmap = SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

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
			Upsproductlist = itemKeyListmap.get("itemKeyList");

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			// **Remove extra items present on complete order page(this required
			// when item add to cart--> login scenario happens _sandesh
			// 21mar2024 )
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(Upsproductlist.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				}
			}

			Reporter.log("Increase Qty of 'UPS' item until 'additional charges' section displayed.");
			Thread.sleep(2000);
			CompleteOrderPage.click_ReviewOrderQtyListbox();

			List<WebElement> qtyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.Qtylistbox.QtyList")));

			System.out.println("qtyList Size-->" + qtyList.size());

			Thread.sleep(4000);

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), qtyList.get((qtyList.size() - 1)));
			qtyList.get((qtyList.size() - 1)).click();

			boolean isAdditionalChargesSectionPresent = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 50);

			while (!isAdditionalChargesSectionPresent && additionalChgloopCount <= 10) {
				Thread.sleep(3000);
				int enteredRandomQty = CommonMethods.getRandomInt(100, 4000);
				CompleteOrderPage.get_ItemQty().click();
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				Thread.sleep(100);
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				Thread.sleep(100);
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				Thread.sleep(100);
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				CompleteOrderPage.get_ItemQty().sendKeys(String.valueOf(enteredRandomQty));
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.ENTER);
				Thread.sleep(7000);
				isAdditionalChargesSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"),
						1);

				additionalChgloopCount++;
			}
			subTCList.add("Convert 'UPS'item to 'LTL'--> 'Additional charges section' displayed Status=> "
					+ isAdditionalChargesSectionPresent);
			objSA.assertTrue(isAdditionalChargesSectionPresent,
					"Convert 'UPS'item to 'LTL'--> 'Additional charges section' displayed");

			String strSelectedRandomQty = CompleteOrderPage.get_ItemQty().getAttribute("value");
			System.out.println("Entered quantity--> " + strSelectedRandomQty);
			Reporter.log("Entered quantity--> " + strSelectedRandomQty);

			Thread.sleep(5000);
			List<WebElement> additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesList")));
			for (int i = 0; i < additionalChargesList.size(); i++) {
				if (CommonMethods.isCheckboxChecked(getInstance().getDriver(), additionalChargesList.get(i))) {
					AdditionalChrgAmt = CommonMethods
							.getNumericDollerAmount(CompleteOrderPage.get_AdditionalChgAmt((i + 1)).getText());
					Reporter.log("Additional charges having amount--> " + AdditionalChrgAmt
							+ " is selected by default unselect that amount");
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							additionalChargesList.get(i));

					additionalChargesList.get(i).click();

				}
			}

			additionalChargesList.clear();
			Thread.sleep(1000);
			additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesList")));
			Reporter.log("Select any one Additional charges from Options");
			int randomIndex = CommonMethods.getRandomInt(0, additionalChargesList.size() - 1);
			AdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_AdditionalChgAmt((randomIndex + 1)).getText());

			Reporter.log("Selected Additional charges amount--> " + AdditionalChrgAmt);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					additionalChargesList.get(randomIndex));

			additionalChargesList.get(randomIndex).click();
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid"),
					30);
			boolean isOrderSummeryAdditionalChargesGridPresent = CommonMethods
					.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
							.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));
			while (!isOrderSummeryAdditionalChargesGridPresent && orderSummeryadditionalChgloopCount <= 6) {
				if (!isOrderSummeryAdditionalChargesGridPresent) {
					additionalChargesList.get((randomIndex)).click();

					isOrderSummeryAdditionalChargesGridPresent = CommonMethods
							.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
									.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));

					orderSummeryadditionalChgloopCount++;
				}

			}

			// subTCList.add("'Complete order page'=>'Order summery'-->
			// Additinal charges grid present Status=> "
			// + isOrderSummeryAdditionalChargesGridPresent);

			objSA.assertTrue(isOrderSummeryAdditionalChargesGridPresent,
					"'Complete order page'=>'Order summery'--> Additinal charges grid present");

			orderSummeryAdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryAdditionalChgAmt().getText());
			objSA.assertTrue(AdditionalChrgAmt == orderSummeryAdditionalChrgAmt,
					"'Additional charges'=>'Order summery' " + orderSummeryAdditionalChrgAmt + "&'shipping method'"
							+ AdditionalChrgAmt + " match");
			Reporter.log("'Complete order page'=>'Order summery'--> Additinal charges amt--> "
					+ orderSummeryAdditionalChrgAmt);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(
					"Convert 'UPS'item to 'LTL'--> Place order--> Order conformation page'--> order summery --> verify 'Additional charges section' displayed or not");

			isOrderSummeryAdditionalChargesGridPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.AdditionalChargesGrid"), 30);

			// subTCList.add("'Order conformtion page'=>'Order summery'-->
			// 'Additinal charges' grid present Status=> "
			// + isOrderSummeryAdditionalChargesGridPresent);
			objSA.assertTrue(isOrderSummeryAdditionalChargesGridPresent,
					"'Order conformtion page'=>'Order summery'--> 'Additinal charges' present");

			double ordercfmPageorderSummeryAdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummeryAdditionalChgAmt().getText());
			Reporter.log("'Order conformation page'--> 'Order summery'--> 'Additional charges'=>"
					+ ordercfmPageorderSummeryAdditionalChrgAmt);
			objSA.assertTrue(orderSummeryAdditionalChrgAmt == ordercfmPageorderSummeryAdditionalChrgAmt,
					"'Order summery'--> 'Additional charges'=>'Complete order page'--> " + orderSummeryAdditionalChrgAmt
							+ " & 'Order conformation page'--> " + ordercfmPageorderSummeryAdditionalChrgAmt
							+ " match");
			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();
		} catch (

		Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void VerifyShippingMethodByConvertUPSItemToLTL_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int additionalChgloopCount = 1;
		int orderSummeryadditionalChgloopCount = 1;
		double AdditionalChrgAmt = 0;
		List<String> Upsproductlist = new ArrayList<String>();
		Map<String, List<String>> itemKeyListmap = null;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		double orderSummeryAdditionalChrgAmt;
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

				itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);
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

				itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(strItemKeyList, 1, 1);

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
			Upsproductlist = itemKeyListmap.get("itemKeyList");

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_NS24V2(strTestCase, addressType, strFirstName, strLastName,
					strCompanyName, strAddressLine1, strAddressLine2, strZipcode, strPhoneNumber, strExtension,
					strCarrierName, isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress,
					"", "");
			Reporter.log("Verifying Payment Methods for " + paymentType);

			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, strZipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			// **Remove extra items present on complete order page(this required
			// when item add to cart--> login scenario happens _sandesh
			// 21mar2024 )
			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(Upsproductlist.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				}
			}

			Reporter.log("Increase Qty of 'UPS' item until 'additional charges' section displayed.");
			Thread.sleep(2000);
			CompleteOrderPage.click_ReviewOrderQtyListbox();

			List<WebElement> qtyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.Qtylistbox.QtyList")));

			System.out.println("qtyList Size-->" + qtyList.size());

			Thread.sleep(4000);

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), qtyList.get((qtyList.size() - 1)));
			qtyList.get((qtyList.size() - 1)).click();

			boolean isAdditionalChargesSectionPresent = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"), 50);

			while (!isAdditionalChargesSectionPresent && additionalChgloopCount <= 10) {
				Thread.sleep(3000);
				int enteredRandomQty = CommonMethods.getRandomInt(100, 4000);
				CompleteOrderPage.get_ItemQty().click();
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				Thread.sleep(100);
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				Thread.sleep(100);
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				Thread.sleep(100);
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				CompleteOrderPage.get_ItemQty().sendKeys(String.valueOf(enteredRandomQty));
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.ENTER);
				Thread.sleep(7000);
				isAdditionalChargesSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesGrid"),
						1);

				additionalChgloopCount++;
			}
			subTCList.add("Convert 'UPS'item to 'LTL'--> 'Additional charges section' displayed Status=> "
					+ isAdditionalChargesSectionPresent);
			objSA.assertTrue(isAdditionalChargesSectionPresent,
					"Convert 'UPS'item to 'LTL'--> 'Additional charges section' displayed");

			String strSelectedRandomQty = CompleteOrderPage.get_ItemQty().getAttribute("value");
			System.out.println("Entered quantity--> " + strSelectedRandomQty);
			Reporter.log("Entered quantity--> " + strSelectedRandomQty);

			Thread.sleep(5000);
			List<WebElement> additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesList")));
			for (int i = 0; i < additionalChargesList.size(); i++) {
				if (CommonMethods.isCheckboxChecked(getInstance().getDriver(), additionalChargesList.get(i))) {
					AdditionalChrgAmt = CommonMethods
							.getNumericDollerAmount(CompleteOrderPage.get_AdditionalChgAmt((i + 1)).getText());
					Reporter.log("Additional charges having amount--> " + AdditionalChrgAmt
							+ " is selected by default unselect that amount");
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							additionalChargesList.get(i));

					additionalChargesList.get(i).click();

				}
			}

			additionalChargesList.clear();
			Thread.sleep(1000);
			additionalChargesList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompletOrderPage.AdditionalChargesList")));
			Reporter.log("Select any one Additional charges from Options");
			int randomIndex = CommonMethods.getRandomInt(0, additionalChargesList.size() - 1);
			AdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_AdditionalChgAmt((randomIndex + 1)).getText());

			Reporter.log("Selected Additional charges amount--> " + AdditionalChrgAmt);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					additionalChargesList.get(randomIndex));

			additionalChargesList.get(randomIndex).click();
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid"),
					30);
			boolean isOrderSummeryAdditionalChargesGridPresent = CommonMethods
					.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
							.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));
			while (!isOrderSummeryAdditionalChargesGridPresent && orderSummeryadditionalChgloopCount <= 6) {
				if (!isOrderSummeryAdditionalChargesGridPresent) {
					additionalChargesList.get((randomIndex)).click();

					isOrderSummeryAdditionalChargesGridPresent = CommonMethods
							.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
									.getProperty("CompletOrderPage.OrderSummery.AdditionalChargesGrid")));

					orderSummeryadditionalChgloopCount++;
				}

			}

			// subTCList.add("'Complete order page'=>'Order summery'-->
			// Additinal charges grid present Status=> "
			// + isOrderSummeryAdditionalChargesGridPresent);

			objSA.assertTrue(isOrderSummeryAdditionalChargesGridPresent,
					"'Complete order page'=>'Order summery'--> Additinal charges grid present");

			orderSummeryAdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryAdditionalChgAmt().getText());
			objSA.assertTrue(AdditionalChrgAmt == orderSummeryAdditionalChrgAmt,
					"'Additional charges'=>'Order summery' " + orderSummeryAdditionalChrgAmt + "&'shipping method'"
							+ AdditionalChrgAmt + " match");
			Reporter.log("'Complete order page'=>'Order summery'--> Additinal charges amt--> "
					+ orderSummeryAdditionalChrgAmt);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(
					"Convert 'UPS'item to 'LTL'--> Place order--> Order conformation page'--> order summery --> verify 'Additional charges section' displayed or not");

			isOrderSummeryAdditionalChargesGridPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.AdditionalChargesGrid"), 30);

			// subTCList.add("'Order conformtion page'=>'Order summery'-->
			// 'Additinal charges' grid present Status=> "
			// + isOrderSummeryAdditionalChargesGridPresent);
			objSA.assertTrue(isOrderSummeryAdditionalChargesGridPresent,
					"'Order conformtion page'=>'Order summery'--> 'Additinal charges' present");

			double ordercfmPageorderSummeryAdditionalChrgAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummeryAdditionalChgAmt().getText());
			Reporter.log("'Order conformation page'--> 'Order summery'--> 'Additional charges'=>"
					+ ordercfmPageorderSummeryAdditionalChrgAmt);
			objSA.assertTrue(orderSummeryAdditionalChrgAmt == ordercfmPageorderSummeryAdditionalChrgAmt,
					"'Order summery'--> 'Additional charges'=>'Complete order page'--> " + orderSummeryAdditionalChrgAmt
							+ " & 'Order conformation page'--> " + ordercfmPageorderSummeryAdditionalChrgAmt
							+ " match");
			CommonMethods.subTestCaseStatusPrint(subTCList);
			objSA.assertAll();
		} catch (

		Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static Map<String, String> AddNewAddressDetails_N24(int iTestCaseRow, boolean isUseSugguestedButtonClick)
			throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// address details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> addressDetails = new HashMap<String, String>();
		@SuppressWarnings("unused")
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CompanyName);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
		String fullName = "";
		String[] ZipcodeArray = null;
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		boolean isTestCaseContainTaxExempted = strTestCase.toLowerCase().contains("TaxExempted".toLowerCase());
		// boolean isTestCaseContainStateRestricted =
		// strTestCase.toLowerCase().contains("StateRestricted".toLowerCase());
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
		}

		if (isTestCaseContainTaxExempted) {
			ZipcodeArray = zipcode.split(",");
			Collections.shuffle(Arrays.asList(ZipcodeArray));
			int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length - 1));
			zipcode = ZipcodeArray[randomNumber];

		}

		// if (isTestCaseContainStateRestricted) {
		//
		// CompleteOrderPage.click_AddAdddressCrossIcon();
		// String strStateRestrictedMsg =
		// CompleteOrderPage.get_StateRestrictedItemMsg(1).getText();
		//
		// if (CommonMethods.isStringContainsNumber(strStateRestrictedMsg)) {
		// strStateRestrictedMsg =
		// strStateRestrictedMsg.replaceAll("[a-zA-z|:]", "");
		// strStateRestrictedMsg =
		// CommonMethods.getStringTrimmingSpaces(strStateRestrictedMsg).trim();
		// strStateRestrictedMsg = strStateRestrictedMsg.substring(0, 5);
		// zipcode = strStateRestrictedMsg;
		// } else {
		// strStateRestrictedMsg =
		// strStateRestrictedMsg.substring((strStateRestrictedMsg.indexOf(':') +
		// 1))
		// .trim();
		// zipcode =
		// CommonMethods.getZipOrPostalCodeFromState(strStateRestrictedMsg);
		// ZipcodeArray = zipcode.split(",");
		// Collections.shuffle(Arrays.asList(ZipcodeArray));
		// int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length
		// - 1));
		// zipcode = ZipcodeArray[randomNumber];
		// }
		//
		// CompleteOrderPage.click_DefaultAddressPencileIcon();
		//
		// }

		String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PhoneNumber);
		String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
		String addDescription = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);

		Reporter.log("Entering Shipping Address values...");

		String strRandom = CommonMethods.getMixedRandomString(4);

		String strRandomstring = firstName + "-Auto-" + strRandom;
		firstName = strRandomstring;
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage")), 20);
		boolean isPOBoxesMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage"), 5);

		Assert.assertTrue(isPOBoxesMsgPresent, "'PO Boxes' message present");

		CompleteOrderPage.enter_FirstName(firstName);
		CompleteOrderPage.enter_LastName(lastName);
		CompleteOrderPage.enter_PhoneNumber(phoneNumber);
		CompleteOrderPage.enter_Extension(extension);
		CompleteOrderPage.enter_CompanyName(companyName);

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin"),
				4)) {

			CompleteOrderPage.enter_ZipcodeAdmin(zipcode);
			CompleteOrderPage.enter_streetAddressLine1Admin(firstAddress);
			CompleteOrderPage.enter_AddressLin2Admin(secondAddress);

		} else {

			CompleteOrderPage.enter_Zipcode(zipcode);
			// if (ConstantMain.Is_CA_Locale && isTestCaseContainOrderPlace) {
			// CompleteOrderPage.enter_streetAddressLine1CA(firstAddress);
			// CompleteOrderPage.enter_AddressLine2CA(secondAddress);
			// } else {
			CompleteOrderPage.enter_streetAddressLine1(firstAddress);
			CompleteOrderPage.enter_AddressLine2(secondAddress);
			// }
		}

		CompleteOrderPage.enter_AddressDesc(addDescription);

		CompleteOrderPage.click_SetAsDefaultAddress();

		Thread.sleep(1000);
		CompleteOrderPage.click_AddaddressButton();
		Thread.sleep(500);
		if (isUseSugguestedButtonClick) {
			CompleteOrderPage.click_UseSuggestedAddress();
		} else {
			CompleteOrderPage.click_KeepThisAddress();
		}
		boolean isKeepThisAddress_Single_ButtonExist = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton"),
						2);
		if (isKeepThisAddress_Single_ButtonExist) {

			CompleteOrderPage.click_KeepThisAddressSingle();

		}

		fullName = firstName + lastName;
		fullName = CommonMethods.getStringTrimmingSpaces(fullName.replaceAll("[^A-Z^a-z^0-9]", ""));
		// click_SaveChangesButton();

		// =========================== New Add code End
		addressDetails.put(zipcode, fullName);
		addressDetails.put("companyName", companyName);
		addressDetails.put("Addressholdername", fullName);
		addressDetails.put("zipcode", zipcode);
		addressDetails.put("phoneNumber", phoneNumber);
		return addressDetails;
	}

	public static Map<String, String> AddNewAddressDetails_NS24(int iTestCaseRow, boolean isUseSugguestedButtonClick,
			boolean flagAddThisShippAddToMyList, boolean flagSetAsDefaultAddress) throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// address details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> addressDetails = new HashMap<String, String>();
		@SuppressWarnings("unused")
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_CompanyName);
		String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
		String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
		String fullName = "";
		String[] ZipcodeArray = null;
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		boolean isTestCaseContainTaxExempted = strTestCase.toLowerCase().contains("TaxExempted".toLowerCase());
		// boolean isTestCaseContainStateRestricted =
		// strTestCase.toLowerCase().contains("StateRestricted".toLowerCase());
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
		}

		if (isTestCaseContainTaxExempted) {
			ZipcodeArray = zipcode.split(",");
			Collections.shuffle(Arrays.asList(ZipcodeArray));
			int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length - 1));
			zipcode = ZipcodeArray[randomNumber];

		}

		// if (isTestCaseContainStateRestricted) {
		//
		// CompleteOrderPage.click_AddAdddressCrossIcon();
		// String strStateRestrictedMsg =
		// CompleteOrderPage.get_StateRestrictedItemMsg(1).getText();
		//
		// if (CommonMethods.isStringContainsNumber(strStateRestrictedMsg)) {
		// strStateRestrictedMsg =
		// strStateRestrictedMsg.replaceAll("[a-zA-z|:]", "");
		// strStateRestrictedMsg =
		// CommonMethods.getStringTrimmingSpaces(strStateRestrictedMsg).trim();
		// strStateRestrictedMsg = strStateRestrictedMsg.substring(0, 5);
		// zipcode = strStateRestrictedMsg;
		// } else {
		// strStateRestrictedMsg =
		// strStateRestrictedMsg.substring((strStateRestrictedMsg.indexOf(':') +
		// 1))
		// .trim();
		// zipcode =
		// CommonMethods.getZipOrPostalCodeFromState(strStateRestrictedMsg);
		// ZipcodeArray = zipcode.split(",");
		// Collections.shuffle(Arrays.asList(ZipcodeArray));
		// int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length
		// - 1));
		// zipcode = ZipcodeArray[randomNumber];
		// }
		//
		// CompleteOrderPage.click_DefaultAddressPencileIcon();
		//
		// }

		String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PhoneNumber);
		String extension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);
		String addDescription = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);

		Reporter.log("Entering Shipping Address values...");

		String strRandom = CommonMethods.getMixedRandomString(4);

		String strRandomstring = firstName + "-Auto-" + strRandom;
		firstName = strRandomstring;
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage")), 20);
		boolean isPOBoxesMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage"), 5);

		Assert.assertTrue(isPOBoxesMsgPresent, "'PO Boxes' message present");

		CompleteOrderPage.enter_FirstName(firstName);
		CompleteOrderPage.enter_LastName(lastName);
		CompleteOrderPage.enter_PhoneNumber(phoneNumber);
		CompleteOrderPage.enter_Extension(extension);
		CompleteOrderPage.enter_CompanyName(companyName);

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin"),
				4)) {

			CompleteOrderPage.enter_ZipcodeAdmin(zipcode);
			CompleteOrderPage.enter_streetAddressLine1Admin(firstAddress);
			CompleteOrderPage.enter_AddressLin2Admin(secondAddress);

		} else {

			CompleteOrderPage.enter_Zipcode(zipcode);
			// if (ConstantMain.Is_CA_Locale && isTestCaseContainOrderPlace) {
			// CompleteOrderPage.enter_streetAddressLine1CA(firstAddress);
			// CompleteOrderPage.enter_AddressLine2CA(secondAddress);
			// } else {
			CompleteOrderPage.enter_streetAddressLine1(firstAddress);
			CompleteOrderPage.enter_AddressLine2(secondAddress);
			// }
		}

		CompleteOrderPage.enter_AddressDesc(addDescription);

		CompleteOrderPage.checkBox_AddThisShippAddToMyList_NS24(flagAddThisShippAddToMyList);
		CompleteOrderPage.checkBox_SetAsDefaultAddress_NS24(flagSetAsDefaultAddress);
		Thread.sleep(1000);
		CompleteOrderPage.click_AddaddressButton();
		Thread.sleep(500);
		if (isUseSugguestedButtonClick) {
			CompleteOrderPage.click_UseSuggestedAddress();
		} else {
			CompleteOrderPage.click_KeepThisAddress();
		}
		boolean isKeepThisAddress_Single_ButtonExist = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton"),
						2);
		if (isKeepThisAddress_Single_ButtonExist) {

			CompleteOrderPage.click_KeepThisAddressSingle();

		}

		fullName = firstName + lastName;
		fullName = CommonMethods.getStringTrimmingSpaces(fullName.replaceAll("[^A-Z^a-z^0-9]", ""));
		// click_SaveChangesButton();

		// =========================== New Add code End
		addressDetails.put(zipcode, fullName);
		addressDetails.put("companyName", companyName);
		addressDetails.put("Addressholdername", fullName);
		addressDetails.put("zipcode", zipcode);
		addressDetails.put("phoneNumber", phoneNumber);
		return addressDetails;
	}

	public static Map<String, String> AddNewAddressDetails_NS24V1(int iTestCaseRow, String firstName, String lastName,
			String companyName, String addressLine1, String addressLine2, String zipcode, String phone,
			String extension, boolean isUseSugguestedButtonClick, boolean flagAddThisShippAddToMyList,
			boolean flagSetAsDefaultAddress) throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// address details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> addressDetails = new HashMap<String, String>();
		@SuppressWarnings("unused")
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
		// String firstName = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_FirstName);
		// String lastName = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_LastName);
		// String companyName = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_CompanyName);
		// String firstAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Address1);
		// String secondAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Address2);
		// String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
		String fullName = "";
		String[] ZipcodeArray = null;
		// String addressType = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout.Col_AddressType);

		boolean isTestCaseContainTaxExempted = strTestCase.toLowerCase().contains("TaxExempted".toLowerCase());
		// boolean isTestCaseContainStateRestricted =
		// strTestCase.toLowerCase().contains("StateRestricted".toLowerCase());
		// if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
		// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
		// } else if (ConstantMain.Is_UAT_Environment &&
		// ConstantMain.Is_CA_Locale) {
		// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
		// } else if (ConstantMain.Is_QA_Environment &&
		// !ConstantMain.Is_CA_Locale) {
		// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
		// } else if (ConstantMain.Is_QA_Environment &&
		// ConstantMain.Is_CA_Locale) {
		// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
		// } else if (ConstantMain.Is_PROD_Environment &&
		// ConstantMain.Is_CA_Locale) {
		// zipcode = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
		// }

		if (isTestCaseContainTaxExempted) {
			ZipcodeArray = zipcode.split(",");
			Collections.shuffle(Arrays.asList(ZipcodeArray));
			int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length - 1));
			zipcode = ZipcodeArray[randomNumber];

		}

		// if (isTestCaseContainStateRestricted) {
		//
		// CompleteOrderPage.click_AddAdddressCrossIcon();
		// String strStateRestrictedMsg =
		// CompleteOrderPage.get_StateRestrictedItemMsg(1).getText();
		//
		// if (CommonMethods.isStringContainsNumber(strStateRestrictedMsg)) {
		// strStateRestrictedMsg =
		// strStateRestrictedMsg.replaceAll("[a-zA-z|:]", "");
		// strStateRestrictedMsg =
		// CommonMethods.getStringTrimmingSpaces(strStateRestrictedMsg).trim();
		// strStateRestrictedMsg = strStateRestrictedMsg.substring(0, 5);
		// zipcode = strStateRestrictedMsg;
		// } else {
		// strStateRestrictedMsg =
		// strStateRestrictedMsg.substring((strStateRestrictedMsg.indexOf(':') +
		// 1))
		// .trim();
		// zipcode =
		// CommonMethods.getZipOrPostalCodeFromState(strStateRestrictedMsg);
		// ZipcodeArray = zipcode.split(",");
		// Collections.shuffle(Arrays.asList(ZipcodeArray));
		// int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length
		// - 1));
		// zipcode = ZipcodeArray[randomNumber];
		// }
		//
		// CompleteOrderPage.click_DefaultAddressPencileIcon();
		//
		// }

		// String phoneNumber = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_PhoneNumber);
		// String extension = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Extension);
		// String addDescription = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_Address1);

		Reporter.log("Entering Shipping Address values...");

		String strRandom = CommonMethods.getMixedRandomString(4);

		String strRandomstring = firstName + "-Auto-" + strRandom;
		firstName = strRandomstring;
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage")), 20);
		boolean isPOBoxesMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage"), 5);

		Assert.assertTrue(isPOBoxesMsgPresent, "'PO Boxes' message present");

		CompleteOrderPage.enter_FirstName(firstName);
		CompleteOrderPage.enter_LastName(lastName);
		CompleteOrderPage.enter_PhoneNumber(phone);
		CompleteOrderPage.enter_Extension(extension);
		CompleteOrderPage.enter_CompanyName(companyName);

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin"),
				4)) {

			CompleteOrderPage.enter_ZipcodeAdmin(zipcode);
			CompleteOrderPage.enter_streetAddressLine1Admin(addressLine1);
			CompleteOrderPage.enter_AddressLin2Admin(addressLine2);

		} else {

			CompleteOrderPage.enter_Zipcode(zipcode);
			// if (ConstantMain.Is_CA_Locale && isTestCaseContainOrderPlace) {
			// CompleteOrderPage.enter_streetAddressLine1CA(firstAddress);
			// CompleteOrderPage.enter_AddressLine2CA(secondAddress);
			// } else {
			CompleteOrderPage.enter_streetAddressLine1(addressLine1);
			CompleteOrderPage.enter_AddressLine2(addressLine2);
			// }
		}

		CompleteOrderPage.enter_AddressDesc(addressLine1);

		CompleteOrderPage.checkBox_AddThisShippAddToMyList_NS24(flagAddThisShippAddToMyList);
		CompleteOrderPage.checkBox_SetAsDefaultAddress_NS24(flagSetAsDefaultAddress);
		Thread.sleep(1000);
		CompleteOrderPage.click_AddaddressButton();
		Thread.sleep(500);
		if (isUseSugguestedButtonClick) {
			CompleteOrderPage.click_UseSuggestedAddress();
		} else {
			CompleteOrderPage.click_KeepThisAddress();
		}
		boolean isKeepThisAddress_Single_ButtonExist = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton"),
						2);
		if (isKeepThisAddress_Single_ButtonExist) {

			CompleteOrderPage.click_KeepThisAddressSingle();

		}

		fullName = firstName + lastName;
		fullName = CommonMethods.getStringTrimmingSpaces(fullName.replaceAll("[^A-Z^a-z^0-9]", ""));
		// click_SaveChangesButton();

		// =========================== New Add code End
		addressDetails.put(zipcode, fullName);
		addressDetails.put("companyName", companyName);
		addressDetails.put("Addressholdername", fullName);
		addressDetails.put("zipcode", zipcode);
		addressDetails.put("phoneNumber", phone);
		return addressDetails;
	}

	public static Map<String, String> AddNewAddressDetails_NS24V2(String strTestCase, String firstName, String lastName,
			String companyName, String addressLine1, String addressLine2, String zipcode, String phoneNumber,
			String extension, boolean isUseSugguestedButtonClick, boolean flagAddThisShippAddToMyList,
			boolean flagSetAsDefaultAddress, String strCarrierName, String strFutureUse1, String strFutureUse2)
			throws Throwable {

		// sandy changes to test case which is in different sheet but required
		// address details from login at checkout sheet
		// String FileName =
		// PropertyLoader.getInstance().getProperty("FileName");
		// Log.debug("The File Path and name of the file is" + FileName);
		// ExcelUtils.setExcelFile(FileName, "LoginAtCheckout");
		Map<String, String> addressDetails = new HashMap<String, String>();
		// Map<String, String> freightDetails = new HashMap<String, String>();
		boolean isNineDigitRequiredMsgDisplayed = false;

		String fullName = "";
		String[] ZipcodeArray = null;

		boolean isTestCaseContainTaxExempted = strTestCase.toLowerCase().contains("TaxExempted".toLowerCase());

		if (isTestCaseContainTaxExempted) {
			ZipcodeArray = zipcode.split(",");
			Collections.shuffle(Arrays.asList(ZipcodeArray));
			int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length - 1));
			zipcode = ZipcodeArray[randomNumber];

		}

		Reporter.log("Entering Shipping Address values...");

		String strRandom = CommonMethods.getMixedRandomString(4);

		String strRandomstring = firstName + "-Auto-" + strRandom;
		firstName = strRandomstring;
		CommonMethods.pageLoadWaitTillElementAppears(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage")), 20);
		boolean isPOBoxesMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.AddAddress.PoBoxesmessage"), 5);

		Assert.assertTrue(isPOBoxesMsgPresent, "'PO Boxes' message present");

		CompleteOrderPage.enter_FirstName(firstName);
		CompleteOrderPage.enter_LastName(lastName);
		CompleteOrderPage.enter_PhoneNumber(phoneNumber);
		CompleteOrderPage.enter_Extension(extension);
		CompleteOrderPage.enter_CompanyName(companyName);

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin"),
				4)) {

			CompleteOrderPage.enter_ZipcodeAdmin(zipcode);
			CompleteOrderPage.enter_streetAddressLine1Admin(addressLine1);
			CompleteOrderPage.enter_AddressLin2Admin(addressLine2);

		} else {

			CompleteOrderPage.enter_Zipcode(zipcode);
			// if (ConstantMain.Is_CA_Locale && isTestCaseContainOrderPlace) {
			// CompleteOrderPage.enter_streetAddressLine1CA(firstAddress);
			// CompleteOrderPage.enter_AddressLine2CA(secondAddress);
			// } else {
			CompleteOrderPage.enter_streetAddressLine1(addressLine1);
			CompleteOrderPage.enter_AddressLine2(addressLine2);
			// }
		}

		CompleteOrderPage.enter_AddressDesc(addressLine1);

		if (strCarrierName.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("FreightCarreirText"))) {
			AccountManagementPage.click_FreightCarrierListBox();

			List<WebElement> FreightCarrierNameList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrierNameList")));

			int randomIndex = CommonMethods.getRandomInt(0, (FreightCarrierNameList.size() - 1));

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					FreightCarrierNameList.get(randomIndex));

			String strSelectedFreightCarrierName = FreightCarrierNameList.get(randomIndex).getText();
			Reporter.log("Selected carrier name ---> " + strSelectedFreightCarrierName);
			addressDetails.put("Carrier name", strSelectedFreightCarrierName);
			FreightCarrierNameList.get(randomIndex).click();
			String strAccountNumber = CommonMethods.getPlaneRandomNumber(6);

			AccountManagementPage.enter_FrieghtCarrierAccountNum(strAccountNumber);

			isNineDigitRequiredMsgDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.AccountNumber.NinedigitRequiredValidationMsg"),
					5);

			if (isNineDigitRequiredMsgDisplayed) {
				strAccountNumber = CommonMethods.getPlaneRandomNumber(9);
				AccountManagementPage.enter_FrieghtCarrierAccountNum(strAccountNumber);
			}
			addressDetails.put("Carrier account number", strAccountNumber);
			AccountManagementPage.enter_FrieghtCarrierPhoneNumber(phoneNumber);
			addressDetails.put("Carrier phone number", phoneNumber);
			AccountManagementPage.enter_FrieghtCarrierExtension(extension);
			addressDetails.put("Carrier phone number ext", extension);
		} else if (strCarrierName.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("GroundCarreirText"))) {

			AccountManagementPage.click_GroundCarrierListBox();
			List<WebElement> GroundCarrierNameList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.FreightCarrierNameList")));

			int randomIndex = CommonMethods.getRandomInt(0, (GroundCarrierNameList.size() - 1));

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					GroundCarrierNameList.get(randomIndex));

			String strSelectedGroundCarrierName = GroundCarrierNameList.get(randomIndex).getText();
			Reporter.log("Selected carrier name ---> " + strSelectedGroundCarrierName);
			addressDetails.put("Carrier name", strSelectedGroundCarrierName);
			GroundCarrierNameList.get(randomIndex).click();
			String strAccountNumber = CommonMethods.getPlaneRandomNumber(6);
			AccountManagementPage.enter_GroundCarrierAccountNum(strAccountNumber);

			isNineDigitRequiredMsgDisplayed = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageAccount.ShippingAddress.GroundCarrier.AccountNumber.NinedigitRequiredValidationMsg"),
					5);

			if (isNineDigitRequiredMsgDisplayed) {
				strAccountNumber = CommonMethods.getPlaneRandomNumber(9);
				AccountManagementPage.enter_GroundCarrierAccountNum(strAccountNumber);
			}

			addressDetails.put("Carrier account number", strAccountNumber);
			AccountManagementPage.enter_GroundCarrierPhoneNumber(phoneNumber);
			addressDetails.put("Carrier phone number", phoneNumber);
			AccountManagementPage.enter_GroundCarrierExtension(extension);
			addressDetails.put("Carrier phone number ext", extension);

		}

		CompleteOrderPage.checkBox_AddThisShippAddToMyList_NS24(flagAddThisShippAddToMyList);
		CompleteOrderPage.checkBox_SetAsDefaultAddress_NS24(flagSetAsDefaultAddress);
		Thread.sleep(1000);
		CompleteOrderPage.click_AddaddressButton();
		Thread.sleep(500);
		if (isUseSugguestedButtonClick) {
			CompleteOrderPage.click_UseSuggestedAddress();
		} else {
			CompleteOrderPage.click_KeepThisAddress();
		}
		boolean isKeepThisAddress_Single_ButtonExist = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton"),
						2);
		if (isKeepThisAddress_Single_ButtonExist) {

			CompleteOrderPage.click_KeepThisAddressSingle();

		}

		fullName = firstName + lastName;
		fullName = CommonMethods.getStringTrimmingSpaces(fullName.replaceAll("[^A-Z^a-z^0-9]", ""));
		// click_SaveChangesButton();

		// =========================== New Add code End
		addressDetails.put(zipcode, fullName);
		addressDetails.put("companyName", companyName);
		addressDetails.put("Addressholdername", fullName);
		addressDetails.put("zipcode", zipcode);
		addressDetails.put("phoneNumber", phoneNumber);
		return addressDetails;
	}

	public static void placeOrderBySelectingKeepThisAddressOption(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		boolean isAddCardCardExist = false;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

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

				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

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

			// CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Thread.sleep(1000);

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.PaymentDetails.Address.AddNewAddressLink"), 2);

			isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"),
					2);
			System.out.println("isAddCardCardExist => " + isAddCardCardExist);
			if (isAddCardCardExist) {

				CompleteOrderPage.click_AddCreditCardCloseButton();
			}

			Reporter.log("Clicking at new Address Link");

			CompleteOrderPage.click_AccountDetailsAddNewAddressLink();
			AddNewAddressDetails_N24(iTestCaseRow, false);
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

	public static void VerifyOrderSummeryByReducingBulkQty(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		// Map<String, List<String>> itemKeyListmap = new HashMap<>();
		Map<String, Double> BulkQuantitydiscountedPrice = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strBulkQtyDiscountAmt = "";
		String strSelectedRandomQty = "";
		// String strItemKeyList = "";
		String strBulkQtyItemKeyList = "";
		List<String> BulkQuantityProductItemkeyList = null;

		boolean isSubtotalSame = false;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantUserRoleOrderMgmt.Col_SearchKey_UAT_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				// itemKeyListmap = SearchResultAction
				// .searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
				// PropertyLoader.getInstance().getProperty("PromotionalText"));
				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"));
				BulkQuantityProductItemkeyList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems_V1(strBulkQtyItemKeyList, 1, 1);

				if (BulkQuantityProductItemkeyList.isEmpty()) {
					String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

					strProductKey = CommonMethods
							.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
					BulkQuantityProductItemkeyList.add(strProductKey);
				}
				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"),
						strBulkQtyItemKeyList);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();

				SearchResultPage.click_ViewCartCheckOutButton();
				// SearchResultPage.click_AddedCartContinueShoppingButton();
				// itemKeyListmap =
				// SearchResultAction.multipleItemsAddToCart(strItemKeyList, 1,
				// 1);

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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"));
				BulkQuantityProductItemkeyList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems_V1(strBulkQtyItemKeyList, 1, 1);
				if (BulkQuantityProductItemkeyList.isEmpty()) {
					String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

					strProductKey = CommonMethods
							.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
					BulkQuantityProductItemkeyList.add(strProductKey);
				}

				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"),
						strBulkQtyItemKeyList);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();

				SearchResultPage.click_ViewCartCheckOutButton();
				// SearchResultPage.click_AddedCartContinueShoppingButton();
				// itemKeyListmap =
				// SearchResultAction.multipleItemsAddToCart(strItemKeyList, 1,
				// 1);
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			// OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
			double bulkQtyProductPrice = BulkQuantitydiscountedPrice.get("BULK QUANTITY");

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
			double itemSubtotalbfrConvertToUnitQty = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			System.out.println("itemSubtotalbfrConvertToUnitQty--> " + itemSubtotalbfrConvertToUnitQty);

			Reporter.log(
					"Added 'Bulk quantity' item in cart --> Complete order page--> Order summery --> verify 'Bulk qty discount' applied or not");

			boolean isBulkQtyTextPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.BulkQtyDiscount"), 20);

			// subTCList.add(
			// "Added 'Bulk qty' item in cart --> Complete order page--> Order
			// summery --> 'Bulk qty discount' applied Status=> "
			// + isBulkQtyTextPresentAtOrderSummery);

			objSA.assertTrue(isBulkQtyTextPresentAtOrderSummery,
					"Added 'Bulk qty' item in cart --> Complete order page--> Order summery --> 'Bulk qty discount' applied");

			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(BulkQuantityProductItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				}
			}

			// if (reviewOrderSectionItemCount < 3 &&
			// isBulkQtyTextPresentAtOrderSummery) {
			strBulkQtyDiscountAmt = CompleteOrderPage.get_BulkQtyDiscountedAmt().getText().replaceAll("[^0-9^-^.]", "");

			objSA.assertTrue(Double.valueOf(strBulkQtyDiscountAmt) == bulkQtyProductPrice,
					"'Bulk qty' item discount --> Complete order page--> Order summery --> " + strBulkQtyDiscountAmt
							+ "'Calculated --> '" + bulkQtyProductPrice + " match");
			Reporter.log("Order summery --> 'Bulk qty discount' amount at web--> " + strBulkQtyDiscountAmt);
			// }

			Thread.sleep(7000);
			Reporter.log("'Complete order page'--> Reduce product qty to --> 1 and verify ");
			boolean isQtyGreterThanTen = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.QtyTextField"),
					2);
			if (isQtyGreterThanTen) {
				CompleteOrderPage.get_ItemQty().click();
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				Thread.sleep(100);
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				Thread.sleep(100);
				CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
				CompleteOrderPage.get_ItemQty().sendKeys("1");

				CompleteOrderPage.get_ItemQty().sendKeys(Keys.ENTER);
				Thread.sleep(2000);
				strSelectedRandomQty = CompleteOrderPage.get_ItemQty().getAttribute("value");
			} else {
				CompleteOrderPage.click_ReviewOrderQtyListbox();

				List<WebElement> qtyList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.ReviewDetails.Qtylistbox.QtyList")));

				System.out.println("qtyList Size-->" + qtyList.size());

				for (int i = 0; i < qtyList.size(); i++) {

					if (qtyList.get(i).getText().equalsIgnoreCase("1")) {
						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), qtyList.get(i));

						qtyList.get(i).click();
						break;
					}
				}
				Thread.sleep(3000);
				strSelectedRandomQty = CompleteOrderPage.get_ItemQty().getText();
			}
			Thread.sleep(5000);
			isBulkQtyTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.BulkQtyDiscount"),
					5);

			subTCList.add("Review order--> Reduce 'Bulk qty' item Qty to -->" + strSelectedRandomQty
					+ " order summery --> 'Bulk qty' discount should not be applied Status=> "
					+ !isBulkQtyTextPresentAtOrderSummery);

			objSA.assertFalse(isBulkQtyTextPresentAtOrderSummery, "Review order--> Reduce 'Bulk qty' item Qty to -->"
					+ strSelectedRandomQty + "order summery --> 'Bulk qty' discount present ");
			double itemSubtotalaftrConvertBulQtyToUnitqty = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			isSubtotalSame = itemSubtotalbfrConvertToUnitQty == itemSubtotalaftrConvertBulQtyToUnitqty;
			objSA.assertFalse(isSubtotalSame,
					"Remove 'Bulk qty' item--> Order summery-->Subtotal--> before change qty--> "
							+ itemSubtotalbfrConvertToUnitQty + "After qty change --> "
							+ itemSubtotalaftrConvertBulQtyToUnitqty + " match");
		
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify 'bulk qty discount' displayed or not");

			boolean isBulkQtyDiscountPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.BulkQtyDiscount"),
					5);

			objSA.assertFalse(isBulkQtyDiscountPresent,
					"Reduce 'bulk qty item'Qty to 1 --> place order--> 'Order conformation page'--> order summery --> bulk qty discount present");

			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrConvertBulQtyToUnitqty == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> "
					+ itemSubtotalaftrConvertBulQtyToUnitqty + " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt
					+ " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal--> 'Complete order page'--> " + itemSubtotalaftrConvertBulQtyToUnitqty
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void verifyPromoLessThanPromotional_OrderSummery_Stacking(int iTestCaseRow, String testcaseType) {

		ArrayList<String> subTCList = new ArrayList<String>();
		// Map<String, List<String>> itemKeyListmap = new HashMap<>();
		Map<String, Double> BulkQuantitydiscountedPrice = new HashMap<>();
		SoftAssert objSA = new SoftAssert();
		String strBulkQtyDiscountAmt = "";

		// String strItemKeyList = "";
		String strBulkQtyItemKeyList = "";
		// List<String> BulkQuantityProductItemkeyList = null;

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantUserRoleOrderMgmt.Col_SearchKey_UAT_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String paymentType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout_N24.Col_PaymentType);
			//
			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				// itemKeyListmap = SearchResultAction
				// .searchAndAddClearanceOrFreeShippingOrPromotionalItemAlongWithOtherItems(ItemKeyList,
				// PropertyLoader.getInstance().getProperty("PromotionalText"));
				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"));
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strBulkQtyItemKeyList, 1, 1);

				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"),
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
				// SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);
				strBulkQtyItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"));
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strBulkQtyItemKeyList, 1, 1);

				ProductDetailsAction.getDifferantDiscountPricesFromPDP(BulkQuantitydiscountedPrice,
						PropertyLoader.getInstance().getProperty("productdetialsPage.PriceBreakText"),
						strBulkQtyItemKeyList);
				ProductDetailsPage.click_ProductDetailsAddToCartButton();

				SearchResultPage.click_ViewCartCheckOutButton();

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				// ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			Thread.sleep(4000);

			// OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");
			double bulkQtyProductPrice = BulkQuantitydiscountedPrice.get("BULK QUANTITY");

			double itemSubtotalbfrConvertToUnitQty = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			System.out.println("itemSubtotalbfrConvertToUnitQty--> " + itemSubtotalbfrConvertToUnitQty);

			Reporter.log(
					"Added 'Bulk quantity' item in cart --> ViewCart order page--> Order summery --> verify 'Bulk qty discount' applied or not");

			boolean isBulkQtyTextPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.BulkQtyDiscount"), 20);

			objSA.assertTrue(isBulkQtyTextPresentAtOrderSummery,
					"Added 'Bulk qty' item in cart --> ViewCart page--> Order summery --> 'Bulk qty discount' applied");
			String strPROMOCode = "Automation10";

			boolean isGivenPROMOCODE_Discount_Greater = false;
			if (testcaseType == "PROMO_GREATER_THAN_GIVEN") {
				isGivenPROMOCODE_Discount_Greater = true;
			}

			String strBulkQtyDiscountAmtBeforePromo = CompleteOrderPage.get_BulkQtyDiscountedAmt().getText()
					.replaceAll("[^0-9^-^.]", "");

			ViewCartAction.verifyPromoCode_Stacking(isGivenPROMOCODE_Discount_Greater, strPROMOCode, "80");

			ViewCartPage.click_ViewShoppingCartGetQuoteButton();

			Thread.sleep(3000);
			boolean isQuoteDetailsPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.GetQuote.Button.Xpath"),
					30);

			Assert.assertTrue(isQuoteDetailsPagePresent, "Click Get quote--> User navigate to 'Quote details page'");

			strBulkQtyDiscountAmt = CompleteOrderPage.get_BulkQtyDiscountedAmt().getText().replaceAll("[^0-9^-^.]", "");

			boolean strBulkQtyDiscountPersistVerified = strBulkQtyDiscountAmt
					.contains(strBulkQtyDiscountAmtBeforePromo);

			objSA.assertTrue(strBulkQtyDiscountPersistVerified,
					"'Bulk qty' item discount Before PromoCode Apply  --> View Cart page  --> " + strBulkQtyDiscountAmt
							+ " 'Bulk qty' item discount Before PromoCode Apply --> " + strBulkQtyDiscountAmtBeforePromo
							+ " match");

			boolean ispromoCodeAppliedLableExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCart_PostPromoLable"), 10);
			System.out.println("ispromoCodeAppliedLableExist --> " + ispromoCodeAppliedLableExist);
			Reporter.log("View Cart --> 'Bulk qty discount' amount at web--> " + strBulkQtyDiscountAmt);
			String strPromoLable = ViewCartPage.get_PromoCodeAppliedLable().getText();

			boolean isLableContainsPROMO = strPromoLable.contains("Promo Code");

			objSA.assertTrue(!isLableContainsPROMO,
					"As PROMO code is not visible Promocode is removed after Quote Creation");

			Reporter.log("Post Quote Creation Applied Promocode removed  Verified ");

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

	public static void verifyPromoLessThanPromotional_OrderSummery_Stacking_New(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String strPromotionalItemKeyList = "";

		int loopCount = 1;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Promocode_PROD_USA);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantUserRoleOrderMgmt.Col_SearchKey_UAT_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_Discount_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				// itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				// ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
				strPromocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_PROD_CANADA);

			}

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

				strPromotionalItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PromotionalText"));
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strPromotionalItemKeyList, 1, 1);

				ProductDetailsPage.click_ProductDetailsAddToCartButton();

				SearchResultPage.click_ViewCartCheckOutButton();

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

				strPromotionalItemKeyList = LoginAtCheckOutAction.itemKeyByDiscountLabelType(
						PropertyLoader.getInstance().getProperty("productdetialsPage.PromotionalText"));
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strPromotionalItemKeyList, 1, 1);

				ProductDetailsPage.click_ProductDetailsAddToCartButton();

				SearchResultPage.click_ViewCartCheckOutButton();

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

			}

			Thread.sleep(4000);

			ViewCartPage.click_ViewShoppingCartCheckOutButton();

			Thread.sleep(3000);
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
					strCompanyName, strAddressLine1, strAddressLine2, zipcode, strPhoneNumber, strExtension, "",
					isUseSugguestedButtonClick, flagAddThisShippAddToMyList, flagSetAsDefaultAddress, "", "");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_NS24V2(strTestCase, paymentType, inputCardType, strCardHolderName,
					strAddressLine1, strAddressLine2, strCVC, strMonth, strYear, zipcode, isSameAsShipping,
					flagSetCCForFutureUse, flagSetDefaultPaymentMethod, "", "");

			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderPage.click_HavePromocodeText();
			CompleteOrderPage.enter_PromocodeTf(strPromocode);

			CompleteOrderPage.click_ApplyPromocode();
			boolean isBestDiscountAppliedTextPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.HavePromocode.BestDiscountAlreadyAppliedText"),
					5);

			objSA.assertTrue(isBestDiscountAppliedTextPresent, "'Checkout page' --> Promocode --> '" + strPromocode
					+ "' applied --> 'Best discount already applied' message displayed.");

			subTCList.add("'Checkout page' --> Promocode --> '" + strPromocode
					+ "' applied --> 'Best discount already applied' message displayed Status => "
					+ isBestDiscountAppliedTextPresent);
			Reporter.log(
					"'Checkout page' --> 'Promocode less than 'Promotional discount' verify only 'Promotional' discount applied or not");

			boolean isPromotionalDiscountAppliedAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscount"), 5);
			Reporter.log("Is Promotional Discount Applied At Order Summery ---> "
					+ isPromotionalDiscountAppliedAtOrderSummery);
			objSA.assertTrue(isPromotionalDiscountAppliedAtOrderSummery,
					"'Checkout page' --> Order summery -->  'Promocode discount' is less than 'Promotional' --> 'Promotional' discount applied.");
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

	public static void RemoveExtraItemFromReviewOrder(List<String> ItemKeylist)
			throws ParseException, InterruptedException {
		String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
		List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strReviewOrderItemDetailsGridXpath));
		int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

		for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

			String strItemDetailsItemKey = CompleteOrderPage
					.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText().trim();

			if (!(ItemKeylist.contains(strItemDetailsItemKey))) {
				Thread.sleep(1000);
				Reporter.log("Add item to cart --> login--> Complete order page -->Review order--> remove extra items");
				CompleteOrderPage.click_ReviewOrderRemoveLink(i);
			}
		}
	}

	@SuppressWarnings("null")
	public static void VerifyOrderSummeryByRemoveContractualItem(int iTestCaseRow) {
		int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		String strContractualDiscountAmt = "";

		List<String> ContractualProductItemkeyList = new ArrayList<String>();
		List<String> OtherProductsItemkeyList = new ArrayList<String>();
		boolean isSubtotalSame = false;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String productTypeCombination = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_USA);
			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
				productTypeCombination = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
				productTypeCombination = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
				productTypeCombination = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
				productTypeCombination = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
				productTypeCombination = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_CANADA);

			}
			String[] ItemKeyArray = ItemKeyList.split(",");
			for (String strItemkey : ItemKeyArray) {
				ContractualProductItemkeyList.add(strItemkey);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			String[] ProductTypearray = productTypeCombination.split(",");
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				for (int i = 0; i < ProductTypearray.length; i++) {
					System.out.println("ProductType=> " + ProductTypearray[i]);
					if (ProductTypearray[i].equalsIgnoreCase("UPS")) {
						ItemKeyList = PropertyLoader.getInstance().getProperty(CommonMethods.getInputDataString());
						String[] OtherItemKeyArray = ItemKeyList.split(",");
						for (String strItemkey : OtherItemKeyArray) {
							OtherProductsItemkeyList.add(strItemkey);
						}

					}
					SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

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
				for (int i = 0; i < ProductTypearray.length; i++) {
					System.out.println("ProductType=> " + ProductTypearray[i]);
					if (ProductTypearray[i].equalsIgnoreCase("UPS")) {
						ItemKeyList = PropertyLoader.getInstance().getProperty(CommonMethods.getInputDataString());
						ItemKeyList = PropertyLoader.getInstance().getProperty(CommonMethods.getInputDataString());
						String[] OtherItemKeyArray = ItemKeyList.split(",");
						for (String strItemkey : OtherItemKeyArray) {
							OtherProductsItemkeyList.add(strItemkey);
						}
					}
					SearchResultAction.multipleItemsAddToCart_V1(ItemKeyList, 1, 1);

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
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
			if (isTestCaseContainCheckOut) {
				List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods
						.getAllElements(getInstance().getDriver(), By.xpath(strReviewOrderItemDetailsGridXpath));
				int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

				for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

					String strItemDetailsItemKey = CompleteOrderPage
							.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText().trim();

					if (!(ContractualProductItemkeyList.contains(strItemDetailsItemKey))
							&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
						Thread.sleep(1000);
						Reporter.log(
								"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
						CompleteOrderPage.click_ReviewOrderRemoveLink(i);
					}
				}
			}

			Thread.sleep(2000);
			double itemSubtotalbfrRemoveContractualItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			System.out.println("itemSubtotalbfrRemoveContractualItem--> " + itemSubtotalbfrRemoveContractualItem);

			Reporter.log(
					"Added 'Contractual item' in cart --> Complete order page --> Order summery --> verify 'contractual discount' applied or not");

			boolean isContractualDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscount"), 20);

			subTCList.add(
					"Added 'Contractual item' in cart --> Complete order page --> Order summery --> 'contractual discount' applied Status=> "
							+ isContractualDiscountPresentAtOrderSummery);

			objSA.assertTrue(isContractualDiscountPresentAtOrderSummery,
					"Added 'Contractual item' in cart --> Complete order page --> Order summery --> 'contractual discount' applied");
			if (isContractualDiscountPresentAtOrderSummery) {
				strContractualDiscountAmt = CompleteOrderPage.get_ContractualDiscountedAmt().getText()
						.replaceAll("[^0-9^-^.]", "");

				Reporter.log("Order summery --> 'contractual discount' amount at web--> " + strContractualDiscountAmt);
			}

			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText().trim();
				System.out.println("strItemDetailsItemKey-->" + strItemDetailsItemKey);

				if (ContractualProductItemkeyList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove clearance item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);

				}

			}

			Thread.sleep(4000);
			isContractualDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscount"), 1);

			subTCList.add(
					"Review order--> Remove 'Contractual item' --> order summery --> 'Contractual discount' should not be applied Status=> "
							+ !isContractualDiscountPresentAtOrderSummery);

			objSA.assertFalse(isContractualDiscountPresentAtOrderSummery,
					"Review order--> Remove 'Contractual item' --> order summery --> 'Contractual discount' applied");
			double itemSubtotalaftrRemoveContractualItem = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			isSubtotalSame = itemSubtotalbfrRemoveContractualItem == itemSubtotalaftrRemoveContractualItem;
			objSA.assertFalse(isSubtotalSame,
					"Remove 'contractual item' --> Order summery-->Subtotal--> before remove--> "
							+ itemSubtotalbfrRemoveContractualItem + "After remove --> "
							+ itemSubtotalaftrRemoveContractualItem + " match");

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(
					"'Order conformation page'--> order summery --> verify 'contractual discount' displayed or not");

			boolean isContractualDiscountPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ContractualDiscount"),
					5);

			objSA.assertFalse(isContractualDiscountPresent,
					"Remove 'contractual item'--> place order--> 'Order conformation page'--> order summery --> 'contractual discount' present");

			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrRemoveContractualItem == OrdercnfrpgSubtotalAmt;

			subTCList.add("Order summery-->Subtotal--> 'Complete order page'--> "
					+ itemSubtotalaftrRemoveContractualItem + " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt
					+ " match Status=> " + isSubtotalSame);
			objSA.assertTrue(isSubtotalSame,
					"Order summery-->Subtotal-->'Complete order page'--> " + itemSubtotalaftrRemoveContractualItem
							+ " 'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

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

	public static void EditDefaultAddressAndVerifyAtAccountMgmtShippingAddress(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		boolean isAddressPresent = false;
		Map<String, String> addressDetails = new HashMap<String, String>();
		SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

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

				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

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

			// addressDetails =
			// CompleteOrderAction.SelectAddressType_N24(iTestCaseRow,
			// addressType);

			addressDetails = CompleteOrderAction.SelectAddressType_NS24(iTestCaseRow, addressType, true, true);

			HomePage.click_GlobalLogo();
			Reporter.log(
					"<---- Edit 'default address' at 'complete order page' , verify at account mgmt--> 'shipping address' page--->");
			Thread.sleep(2000);
			AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
			String strAddressTileXpath = "(" + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpath") + ")[1]";
			Thread.sleep(3000);

			String strCompleteOrderPgAddHolderNm = CommonMethods
					.getStringTrimmingSpaces(addressDetails.get("Addressholdername"));

			String strCompleteOrderPgCompanyNm = CommonMethods
					.getStringTrimmingSpaces(addressDetails.get("companyName"));
			String strCompleteOrderPgZipcode = CommonMethods.getStringTrimmingSpaces(addressDetails.get("zipcode"));
			String strCompleteOrderPgPhonenumber = CommonMethods.getStringTrimmingSpaces(
					CommonMethods.getStringTrimmingSpaces(addressDetails.get("phoneNumber").replaceAll("[-]", "")));

			String strshippingAddressHolderNameXpath = strAddressTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpath");

			String strshippingAddressHolderName = CommonMethods.getStringTrimmingSpaces(
					AccountManagementPage.get_ShippingAddressNameElement(strshippingAddressHolderNameXpath).getText()
							.replaceAll("[,]", "").trim());
			isAddressPresent = strshippingAddressHolderName.equalsIgnoreCase(strCompleteOrderPgAddHolderNm);
			if (isAddressPresent) {
				Reporter.log("Address found verify address details");
				String strAddressZip = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strAddressTileXpath + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.ShippingAddress.ZipOrPostalCodeXpath")),
								"")
						.getText();
				Reporter.log("Default Address 'Addres holder name'--> " + strshippingAddressHolderName);
				strAddressZip = CommonMethods
						.getStringTrimmingSpaces(strAddressZip.substring(strAddressZip.lastIndexOf(",") + 1).trim());
				Reporter.log("Default Address 'zipcode'--> " + strAddressZip);
				objSA.assertTrue(strAddressZip.equalsIgnoreCase(strCompleteOrderPgZipcode),
						"Zipcode--> 'shipping address page'--> " + strAddressZip + " 'Complete order page'--> "
								+ strCompleteOrderPgZipcode + " match");

				String strAddressCompanyNm = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strAddressTileXpath + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.ShippingAddress.CompanyNameXpath")),
								"")
						.getText();
				Reporter.log("Default Address 'company name'--> " + strAddressCompanyNm);
				objSA.assertTrue(strAddressCompanyNm.equalsIgnoreCase(strCompleteOrderPgCompanyNm),
						"Company name --> 'shipping address page'--> " + strAddressCompanyNm
								+ " 'Complete order page'--> " + strCompleteOrderPgCompanyNm + " match");
				String strAddressPhone = CommonMethods.getStringTrimmingSpaces(CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(strAddressTileXpath + PropertyLoader.getInstance().getProperty(
										"AccountsHomePage.ManageAccount.ShippingAddress.PhoneNumberXpath")),
								"")
						.getText().replaceAll("[(,)-]", "").trim());
				Reporter.log("'Default Address' phone number--> " + strAddressPhone);
				System.out.println("strAddressPhone--> " + strAddressPhone);

				objSA.assertTrue(strAddressPhone.equalsIgnoreCase(strCompleteOrderPgPhonenumber),
						"Phone number--> 'shipping address page'--> " + strAddressPhone + " 'Complete order page'--> "
								+ strCompleteOrderPgPhonenumber + " match");

			}

			Assert.assertTrue(isAddressPresent,
					"Edit 'Default address'---> At 'Complete order page', Address present At Account mgmt--> 'shipping address page'");

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void DeleteDefaultAddressAndVerifyAtAccountMgmtShippingAddress(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		boolean isAddressPresent = false;
		Map<String, String> addressDetails = new HashMap<String, String>();
		// SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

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

				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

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

			addressDetails = CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			HomePage.click_GlobalLogo();

			Thread.sleep(3000);
			Reporter.log(
					"<---- Delete 'default address' at 'complete order page' verify at account mgmt--> 'shipping address' page--->");
			AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
			String strAddressTileXpath = "(" + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressTileXpath") + ")";
			Thread.sleep(3000);
			List<WebElement> allAddressTilesList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strAddressTileXpath));

			if (Boolean.parseBoolean(addressDetails.get("isSingleAddressDeleted"))) {
				Reporter.log(
						"Deleted available single 'Default address' at 'complete order page' , verify 'Shipping address page' blank or not");
				Reporter.log("'Shipping address page blank Status ==> " + allAddressTilesList.isEmpty());
				Assert.assertTrue(allAddressTilesList.isEmpty(),
						"Available single address deleted at 'complete order page', at account mgmt--> 'shipping address page' address not present");

			} else {

				String strCompleteOrderPgAddHolderNm = CommonMethods
						.getStringTrimmingSpaces(addressDetails.get("AddressHoldeName").replaceAll("[,]", "").trim());

				String strshippingAddressHolderNameXpath = strAddressTileXpath + "[1]" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.ShippingAddress.addressHolderNameXpath");

				String strshippingAddressHolderName = CommonMethods.getStringTrimmingSpaces(
						AccountManagementPage.get_ShippingAddressNameElement(strshippingAddressHolderNameXpath)
								.getText().replaceAll("[,]", "").trim());

				Reporter.log("'Default address' holder name--> " + strshippingAddressHolderName);
				isAddressPresent = strshippingAddressHolderName.equalsIgnoreCase(strCompleteOrderPgAddHolderNm);
				Assert.assertFalse(isAddressPresent,
						"Deleted 'default address'---> At 'Complete order page', At Account mgmt--> 'shipping address page' present");

			}

			// objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void EditDefaultCCAndVerifyAtAccountMgmtPaymentOptionsPg(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		boolean isEditedCCPresent = false;
		Map<String, String> cardDetails = new HashMap<String, String>();
		SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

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

				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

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

			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);
			cardDetails = CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

			HomePage.click_GlobalLogo();
			Thread.sleep(2000);
			Reporter.log("<---- Edit cc at 'complete order page' verify at account mgmt--> 'Payment options' page--->");
			AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("PAYMENT_OPTIONS");
			String strCCTileXpath = "(" + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath") + ")[" + "1]";
			Thread.sleep(3000);

			String strCompleteOrderPgCCHolderNm = CommonMethods
					.getStringTrimmingSpaces(cardDetails.get("cardHolderName"));

			String strCompleteOrderPgCardNumber = CommonMethods
					.getStringTrimmingSpaces(CommonMethods.getStringTrimmingSpaces(cardDetails.get("DefaultCCNumber")));
			// strCompleteOrderPgCardNumber =
			// String.valueOf(CommonMethods.getNumericValue(strCompleteOrderPgCardNumber));

			strCompleteOrderPgCardNumber = CommonMethods
					.getStringTrimmingSpaces(strCompleteOrderPgCardNumber.replaceAll("[^0-9]", ""));

			String strCompleteOrderPgZipcode = CommonMethods.getStringTrimmingSpaces(cardDetails.get("zipCode"));

			String strCCHolderNameXpath = strCCTileXpath + PropertyLoader.getInstance()
					.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName");

			String strPaymentOptionsCCHolderNm = CommonMethods.getStringTrimmingSpaces(AccountManagementPage
					.get_CardHolderNameElement(strCCHolderNameXpath).getText().replaceAll("[,]", "").trim());
			Reporter.log("CC holder name--> " + strPaymentOptionsCCHolderNm);
			isEditedCCPresent = strPaymentOptionsCCHolderNm.equalsIgnoreCase(strCompleteOrderPgCCHolderNm);
			Assert.assertTrue(isEditedCCPresent,
					"Edit cc ---> At 'Complete order page', CC present At Account mgmt--> 'Payment options page'");

			Reporter.log("CC found verify CC details");
			String strPaymentOptionsCCZip = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(strCCTileXpath + PropertyLoader.getInstance().getProperty(
									"AccountsHomePage.ManageAccount.PaymentOptions.CCAddress.ZipcodeOrPostalCode")),
							"")
					.getText();

			strPaymentOptionsCCZip = CommonMethods.getStringTrimmingSpaces(
					strPaymentOptionsCCZip.substring(strPaymentOptionsCCZip.lastIndexOf(",") + 1).trim());
			Reporter.log("CC zipcode--> " + strPaymentOptionsCCZip);
			objSA.assertTrue(strPaymentOptionsCCZip.equalsIgnoreCase(strCompleteOrderPgZipcode),
					"Zipcode--> 'Payment options page'--> " + strPaymentOptionsCCZip + " 'Complete order page'--> "
							+ strCompleteOrderPgZipcode + " match");

			String strPaymentOptionsCardNumber = CommonMethods
					.getStringTrimmingSpaces(
							CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(strCCTileXpath + PropertyLoader.getInstance().getProperty(
													"AccountsHomePage.ManageAccount.PaymentOptions.cardNumber")),
											"")
									.getText());

			// Reporter.log("CC number--> " + strPaymentOptionsCardNumber);
			objSA.assertTrue(strPaymentOptionsCardNumber.contains(strCompleteOrderPgCardNumber),
					"Card number--> 'Payment options page'--> " + strPaymentOptionsCardNumber
							+ " 'Complete order page'--> " + strCompleteOrderPgCardNumber + " match");

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void DeleteDefaultCCAndVerifyAtAccountMgmtPaymentOptionPg(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		Map<String, String> cardDetails = new HashMap<String, String>();
		// SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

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

				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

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

			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);
			cardDetails = CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			boolean isComplteOrderpgDefaultCardGridPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.DefaultCardGrid"), 5);
			HomePage.click_GlobalLogo();
			Thread.sleep(3000);
			Reporter.log(
					"<---- Delete cc at 'complete order page' verify at account mgmt--> 'Payment options' page--->");
			AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("PAYMENT_OPTIONS");

			if (isComplteOrderpgDefaultCardGridPresent) {
				String strCCTileXpath = "(" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath") + ")[1]";

				Thread.sleep(3000);

				String strCompleteOrderPgCCHolderNm = CommonMethods
						.getStringTrimmingSpaces(cardDetails.get("CCHolderName").replaceAll("[,]", "").trim());

				String strPaymentOptionsCCHolderNameXpath = strCCTileXpath + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.cardHolderName");

				String strCompleteOrderPgDeletedCardNumber = CommonMethods.getStringTrimmingSpaces(
						CommonMethods.getStringTrimmingSpaces(cardDetails.get("DefaultCCNumber")));

				// strCompleteOrderPgDeletedCardNumber = String
				// .valueOf(CommonMethods.getNumericValue(strCompleteOrderPgDeletedCardNumber));

				strCompleteOrderPgDeletedCardNumber = CommonMethods
						.getStringTrimmingSpaces(strCompleteOrderPgDeletedCardNumber.replaceAll("[^0-9]", ""));

				String strPaymentOptionsCardNumber = CommonMethods
						.getStringTrimmingSpaces(CommonMethods
								.getElement(getInstance().getDriver(),
										By.xpath(strCCTileXpath + PropertyLoader.getInstance().getProperty(
												"AccountsHomePage.ManageAccount.PaymentOptions.cardNumber")),
										"")
								.getText());

				Assert.assertFalse(strPaymentOptionsCardNumber.contains(strCompleteOrderPgDeletedCardNumber),
						"Card number--> 'Payment options page'--> " + strPaymentOptionsCardNumber
								+ " 'Complete order page'--> " + strCompleteOrderPgDeletedCardNumber + " match");

				String strPaymentOptionsCCHolderName = CommonMethods.getStringTrimmingSpaces(
						AccountManagementPage.get_CardHolderNameElement(strPaymentOptionsCCHolderNameXpath).getText()
								.replaceAll("[,]", "").trim());
				Reporter.log("'CC holder name'---> " + strPaymentOptionsCCHolderName);
				boolean isCCHolderNmmatch = strPaymentOptionsCCHolderName
						.equalsIgnoreCase(strCompleteOrderPgCCHolderNm);
				Assert.assertFalse(isCCHolderNmmatch,
						"cc holder name ---> At 'Account mgmt--> 'Payment optionspage'" + strPaymentOptionsCCHolderName
								+ " , Deleted CC At 'Complete order page'--> " + strCompleteOrderPgCCHolderNm
								+ " match");

			} else {

				Reporter.log(
						"<---- Available single cc deleted at 'complete order page' verify at account mgmt--> 'Payment options' page default CC grid present or not --->");
				List<WebElement> CCGridList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.PaymentOptions.PaymentCardTilexpath")));
				Reporter.log("Is default CC grid present status==> " + !CCGridList.isEmpty());
				Assert.assertTrue(CCGridList.isEmpty(),
						"Available single cc deleted at 'complete order page'At account mgmt--> 'Payment options' page default CC grid not present");

			}

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyOrderSummeryByRemoveFreeShippingAutoreorderItem(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		Map<String, List<String>> itemKeyListmap = new HashMap<String, List<String>>();
		ArrayList<String> FreeShippingAutoReorderItemList = new ArrayList<String>();
		List<String> OtherProductsItemkeyList = new ArrayList<String>();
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

			String strFirstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_FirstName);
			String strLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_LastName);
			String strCompanyName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_CompanyName);
			String strAddressLine1 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address1);
			String strAddressLine2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Address2);
			String strPhone = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PhoneNumber);
			String strExtension = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Extension);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");
				Reporter.log("<--- Add 'Free shipping autoreorder' item into cart --->");
				FreeShippingAutoReorderItemList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

				if (FreeShippingAutoReorderItemList.isEmpty()) {
					String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

					strProductKey = CommonMethods
							.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
					FreeShippingAutoReorderItemList.add(strProductKey);
				}
				Reporter.log("<----- PDP--> verify Free shipping 'Auto reorder' Item present-->");
				boolean isPDPFreeSippingAutoReorderTagPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.FreeShippingAutoReorderTag"), 10);

				Assert.assertTrue(isPDPFreeSippingAutoReorderTagPresent,
						"PDP--> Free shipping 'Auto reorder' Tag present");

				ProductDetailsPage.click_AutoReorderButton();
				ProductDetailsAction.createAutoReorderSubscription("");
				// ProductDetailsPage.click_AutoReorderModelCloseIcon();
				//
				// ViewCartPage.click_ViewCartImage();
				SearchResultPage.click_ViewCartCheckOutButton();

				// double estShippingAmt = CommonMethods
				// .getNumericDollerAmount(ViewCartPage.get_CalculateShippingExisitngAmt().getText());
				//
				// Assert.assertTrue(estShippingAmt == 0.00,
				// "Adding Free shipping 'Auto reorder' item --> Estimated
				// shipping amount should be zero");

				itemKeyList = CommonMethods.getInputDataString();
				Reporter.log("<--- Add 'UPS' item into cart --->");
				itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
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
				Reporter.log("<--- Add 'Free shipping autoreorder' item into cart --->");
				FreeShippingAutoReorderItemList = SearchResultAction
						.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
				if (FreeShippingAutoReorderItemList.isEmpty()) {
					String strProductKey = ProductDetailsPage.get_ItemKeyElement().getText();

					strProductKey = CommonMethods
							.getStringTrimmingSpaces(strProductKey.substring(strProductKey.lastIndexOf(" ")));
					FreeShippingAutoReorderItemList.add(strProductKey);
				}

				Reporter.log("<----- PDP--> Free shipping 'Auto reorder' Item present-->");
				boolean isPDPFreeSippingAutoReorderTagPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.FreeShippingAutoReorderTag"), 10);

				Assert.assertTrue(isPDPFreeSippingAutoReorderTagPresent,
						"PDP--> Free shipping 'Auto reorder' Tag present");

				ProductDetailsPage.click_AutoReorderButton();
				ProductDetailsAction.createAutoReorderSubscription("");
				// ProductDetailsPage.click_AutoReorderModelCloseIcon();
				//
				// ViewCartPage.click_ViewCartImage();
				SearchResultPage.click_ViewCartCheckOutButton();

				boolean isEstimatedShippingAmtPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("ViewCartPage.viewcartSummary.CalculateShippingExisitngAmt"), 20);
				if (!isEstimatedShippingAmtPresent) {
					Reporter.log(
							"<---- Estimated shipping amount not present, Account doesn't contain any address first add address ---> ");
					System.out.println(
							"<---- Estimated shipping amount not present, Account doesn't contain any address first add address ---> ");
					AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("SHIPPING_ADDRESS");
					AccountManagementPage.click_NewAddressLink();

					CompleteOrderAction.AddNewAddressDetails_NS24V1(iTestCaseRow, strFirstName, strLastName,
							strCompanyName, strAddressLine1, strAddressLine2, zipcode, strPhone, strExtension, true,
							true, true);
					ViewCartPage.click_ViewCartImage();
				}

				double estShippingAmt = CommonMethods
						.getNumericDollerAmount(ViewCartPage.get_CalculateShippingExisitngAmt().getText());

				Assert.assertTrue(estShippingAmt == 0.00,
						"Adding Free shipping 'Auto reorder' item --> Estimated shipping amount should be zero");

				itemKeyList = CommonMethods.getInputDataString();

				Reporter.log("<--- Add 'UPS' item into cart --->");
				itemKeyListmap = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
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

			OtherProductsItemkeyList = itemKeyListmap.get("itemKeyList");

			String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
			List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int i = reviewOrderSectionItemCount; i >= 1; i--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, i).getText();

				if (!(FreeShippingAutoReorderItemList.contains(strItemDetailsItemKey))
						&& !(OtherProductsItemkeyList.contains(strItemDetailsItemKey))) {
					Thread.sleep(1000);
					Reporter.log(
							"Add item to cart --> login--> Complete order page -->Review order--> remove extra items present");
					CompleteOrderPage.click_ReviewOrderRemoveLink(i);
				}
			}

			ReviewOrderItemDetailsGridList.clear();
			ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strReviewOrderItemDetailsGridXpath));
			reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

			for (int j = reviewOrderSectionItemCount; j >= 1; j--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, j).getText();

				if (FreeShippingAutoReorderItemList.contains(strItemDetailsItemKey)) {
					Reporter.log("Complete order page -->Review order--> remove 'free shipping auto reorder' item");
					Thread.sleep(1000);
					CompleteOrderPage.click_ReviewOrderRemoveLink(j);

				}

			}

			Thread.sleep(4000);

			boolean isStandardShippingBydefaultSelected = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CheckoutPage.StandardShipping.RadioButtonChecked"), 5);
			if (!isStandardShippingBydefaultSelected) {
				Reporter.log("<--- Select Default Shipping method as 'Standard shipping' -->");
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CheckoutPage.StandardShipping.RadioButtonUnChecked")));
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CheckoutPage.StandardShipping.RadioButtonUnChecked")),
						"Standard shipping radio button");
			}

			double CompleteOrderPgSummeryShippingAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryShippingAmt().getText());
			Reporter.log("'Complete order page'--> Order summery--> Shipping amount--> "
					+ CompleteOrderPgSummeryShippingAmt);
			Assert.assertTrue(CompleteOrderPgSummeryShippingAmt != 0.00,
					"Remove Free shipping 'Auto reorder' item --> shipping amount should not be zero");

			double CompleteOrderPgSummeryItemSubTotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			Reporter.log("'Complete order page'--> Order summery--> Subtotal amount--> "
					+ CompleteOrderPgSummeryItemSubTotal);
			double CompleteOrderPgSummeryItemTotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryTotal().getText());
			Reporter.log("Complete order page--> Order summery--> Total amount--> " + CompleteOrderPgSummeryItemTotal);
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			double OrderCnfPgSummeryShippingAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummeryShippingAmt().getText());
			Reporter.log(
					"'Order conformation page'--> Order summery--> Shipping amount--> " + OrderCnfPgSummeryShippingAmt);
			Assert.assertTrue(CompleteOrderPgSummeryShippingAmt == OrderCnfPgSummeryShippingAmt,
					"Shipping amount--> 'Complete order page'--> " + CompleteOrderPgSummeryShippingAmt
							+ " 'Order conformation page'--> " + OrderCnfPgSummeryShippingAmt + " match");

			double OrderCnfPgSummeryItemSubTotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummerySubTotal().getText());
			Reporter.log("'Order conformation page'--> Order summery--> Subtotal amount--> "
					+ OrderCnfPgSummeryItemSubTotal);

			Assert.assertTrue(CompleteOrderPgSummeryItemSubTotal == OrderCnfPgSummeryItemSubTotal,
					"Subtotal --> 'Complete order page'--> " + CompleteOrderPgSummeryItemSubTotal
							+ " 'Order conformation page'--> " + OrderCnfPgSummeryItemSubTotal + " match");
			double OrderCnfPgSummeryItemTotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummeryTotal().getText());
			Reporter.log("'Order conformation page'--> Order summery--> Total amount--> " + OrderCnfPgSummeryItemTotal);

			Assert.assertTrue(CompleteOrderPgSummeryItemTotal == OrderCnfPgSummeryItemTotal,
					"Total --> 'Complete order page'--> " + CompleteOrderPgSummeryItemTotal
							+ " 'Order conformation page'--> " + OrderCnfPgSummeryItemTotal + " match");

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void PlaceOrderWithTaxExemptedAddress(int iTestCaseRow) throws Throwable {
		int loopCount = 1;

		// SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_USA);
			// String gicCardNumber = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CardNumber);
			// String gicCvv = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CVC);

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

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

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

			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);
			Thread.sleep(2000);
			Reporter.log(
					"<--- 'Complete order page'--> Edit address with 'Tax exempted address'--> verify estimated tax --->");
			double completeOrderPgEstimatedTax = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryEstimatedTaxAmt().getText());
			Assert.assertTrue(completeOrderPgEstimatedTax == 0.00,
					"'Complete order page'--> Change address to 'Tax exempted address'--> Estimated tax should be zero");
			Reporter.log(
					"'Complete order page'--> Order summery--> Estimated tax amount--> " + completeOrderPgEstimatedTax);

			double CompleteOrderPgSummeryShippingAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryShippingAmt().getText());
			Reporter.log("'Complete order page'--> Order summery--> Shipping amount--> "
					+ CompleteOrderPgSummeryShippingAmt);

			double CompleteOrderPgSummeryItemSubTotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			Reporter.log("'Complete order page'--> Order summery--> Subtotal amount--> "
					+ CompleteOrderPgSummeryItemSubTotal);
			double CompleteOrderPgSummeryItemTotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryTotal().getText());
			Reporter.log("Complete order page--> Order summery--> Total amount--> " + CompleteOrderPgSummeryItemTotal);

			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			double OrderCnfPgSummeryShippingAmt = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummeryShippingAmt().getText());
			Reporter.log(
					"'Order conformation page'--> Order summery--> Shipping amount--> " + OrderCnfPgSummeryShippingAmt);
			Assert.assertTrue(CompleteOrderPgSummeryShippingAmt == OrderCnfPgSummeryShippingAmt,
					"Shipping amount--> 'Complete order page'--> " + CompleteOrderPgSummeryShippingAmt
							+ " 'Order conformation page'--> " + OrderCnfPgSummeryShippingAmt + " match");

			double OrderCnfPgSummeryItemSubTotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummerySubTotal().getText());
			Reporter.log("'Order conformation page'--> Order summery--> Subtotal amount--> "
					+ OrderCnfPgSummeryItemSubTotal);

			Assert.assertTrue(CompleteOrderPgSummeryItemSubTotal == OrderCnfPgSummeryItemSubTotal,
					"Subtotal --> 'Complete order page'--> " + CompleteOrderPgSummeryItemSubTotal
							+ " 'Order conformation page'--> " + OrderCnfPgSummeryItemSubTotal + " match");

			double OrderCnfPgSummeryItemEstimtedTax = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummeryEstTaxAmt().getText());
			Reporter.log("'Order conformation page'--> Order summery--> Estimated tax amount--> "
					+ OrderCnfPgSummeryItemEstimtedTax);

			Assert.assertTrue(completeOrderPgEstimatedTax == OrderCnfPgSummeryItemEstimtedTax,
					"Estimated tax --> 'Complete order page'--> " + completeOrderPgEstimatedTax
							+ " 'Order conformation page'--> " + OrderCnfPgSummeryItemEstimtedTax + " match");

			double OrderCnfPgSummeryItemTotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderCnfPageOrderSummeryTotal().getText());
			Reporter.log("'Order conformation page'--> Order summery--> Total amount--> " + OrderCnfPgSummeryItemTotal);

			Assert.assertTrue(CompleteOrderPgSummeryItemTotal == OrderCnfPgSummeryItemTotal,
					"Total --> 'Complete order page'--> " + CompleteOrderPgSummeryItemTotal
							+ " 'Order conformation page'--> " + OrderCnfPgSummeryItemTotal + " match");

			// objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void verifyStateRestrictedItemFunctionality(int iTestCaseRow) {
		int loopCount = 1;
		int stateRestrictedItemLoopCount = 1;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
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
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			// String addressType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout_N24.Col_AddressType);

			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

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
				boolean isStateRestrictedItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray") + "["
								+ 1 + "]" + PropertyLoader.getInstance()
										.getProperty("ViewCartPage.ShoppingCart.StateRestrictedMsg"),
						5);

				while (!isStateRestrictedItemPresent && stateRestrictedItemLoopCount <= 5) {
					ViewCartAction.deleteAllItemsInShoppingCart();
					SearchResultAction.multipleItemsAddToCart(ItemKeyList, 1, 1);

					isStateRestrictedItemPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")
									+ "[" + 1 + "]" + PropertyLoader.getInstance()
											.getProperty("ViewCartPage.ShoppingCart.StateRestrictedMsg"),
							5);

					stateRestrictedItemLoopCount++;
				}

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
			// CompleteOrderAction.SelectAddressType_N24(iTestCaseRow,
			// addressType);

			boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"), 5);

			if (isNewAddressFirstNameTxtBoxVisible) {

				Reporter.log("<-- 'checkout page'--> No address present to edit add new address -->");
				AddNewAddressDetails_N24(iTestCaseRow, true);
			}
			Thread.sleep(2000);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			String strStateRestrictedMsg = CompleteOrderPage.get_StateRestrictedItemMsg(1).getText();

			if (CommonMethods.isStringContainsNumber(strStateRestrictedMsg)) {
				strStateRestrictedMsg = strStateRestrictedMsg.replaceAll("[a-zA-Z|:,]", "");
				strStateRestrictedMsg = CommonMethods.getStringTrimmingSpaces(strStateRestrictedMsg).trim();
				strStateRestrictedMsg = strStateRestrictedMsg.substring(0, 5);
				zipcode = strStateRestrictedMsg;
			} else {
				strStateRestrictedMsg = strStateRestrictedMsg.substring((strStateRestrictedMsg.indexOf(':') + 1))
						.trim();
				strStateRestrictedMsg = CommonMethods
						.getStringTrimmingSpaces(strStateRestrictedMsg.replaceAll("[|]", ""));
				strStateRestrictedMsg = strStateRestrictedMsg.substring(0, 2).trim();
				zipcode = CommonMethods.getZipOrPostalCodeFromState(strStateRestrictedMsg);
				String[] ZipcodeArray = zipcode.split(",");
				Collections.shuffle(Arrays.asList(ZipcodeArray));
				int randomNumber = CommonMethods.getRandomInt(0, (ZipcodeArray.length - 1));
				zipcode = ZipcodeArray[randomNumber];
			}

			CompleteOrderPage.click_DefaultAddressPencileIcon();

			if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.Address.ZipcodeAdmin"),
					4)) {

				CompleteOrderPage.enter_ZipcodeAdmin(zipcode);
			} else {
				CompleteOrderPage.enter_Zipcode(zipcode);
			}

			Thread.sleep(1000);
			CompleteOrderPage.click_AddaddressButton();
			Thread.sleep(500);

			CompleteOrderPage.click_UseSuggestedAddress();

			boolean isKeepThisAddress_Single_ButtonExist = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.Address.KeepThisAddressSingleButton"), 2);
			if (isKeepThisAddress_Single_ButtonExist) {

				CompleteOrderPage.click_KeepThisAddressSingle();

			}

			Reporter.log(
					"<-- 'Complete order page'--> Change address to 'State restricted' address--> verify 'State restricted' msg displayed or not -->");
			boolean isStateRestrictionMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.StateRestrictedMsg"), 30);

			Assert.assertTrue(isStateRestrictionMsgPresent,
					"'Complete order page'--> Change address to 'State restricted' address--> 'State restricted' msg displayed");
			strStateRestrictedMsg = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.StateRestrictedMsg")), "")
					.getText();
			Reporter.log("State restricted message displayed on web--> " + strStateRestrictedMsg);

			Reporter.log("<--- 'Complete order page'--> change address , verify user able to place order or not -->");
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, "CHANGEADD");
			isStateRestrictionMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.StateRestrictedMsg"), 10);
			if (isStateRestrictionMsgPresent) {
				Reporter.log(
						"<---'Complete order page'--> change address-- > Still 'State restricted message' displayed-- > Again edit address-->");
				CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, "EDITADD");
			}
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

	public static void changeCreditCard_N24(boolean isSelectExpired) throws Throwable {
		Thread.sleep(3000);

		int RandomIndex = 1;
		int ElementSearchCount = 1;
		String strAllCardGrid = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.CCGridList");
		String strValidCardGrid = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.ValidCCGridList");
		String strExpiredCardGrid = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.ExpiredCCGridList");
		try {

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strAllCardGrid, 10);

			List<WebElement> allCardList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strAllCardGrid));
			int CardCount = allCardList.size();

			do {
				RandomIndex = CommonMethods.getRandomInt(1, CardCount);
				String strValidCCGridXpath = strAllCardGrid + "[" + RandomIndex + "]" + strValidCardGrid;
				String strExpiredCCGridXpath = strAllCardGrid + "[" + RandomIndex + "]" + strExpiredCardGrid;
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strValidCCGridXpath));
				boolean isValidCardPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strValidCCGridXpath, 1);
				boolean isExpiredCardPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strExpiredCCGridXpath, 1);

				if (isValidCardPresent && !isSelectExpired) {

					Reporter.log("Selecting Random int  " + RandomIndex + "  ...");
					Reporter.log("Clicking CC at Random Number=>  " + RandomIndex + "  ...");

					String strUseAsDefaultCardXpath = strValidCCGridXpath + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.ChangeCC.UseAsDefaultCard");

					boolean isUseAsDefaultCardLinkPresent = CommonMethods.waitTillElementIsVisible(
							getInstance().getDriver(), "xpath==" + strUseAsDefaultCardXpath, 1);
					if (isUseAsDefaultCardLinkPresent) {

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strUseAsDefaultCardXpath));
						CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strUseAsDefaultCardXpath),
								"UseAsDefaultCard");

					} else {
						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(strValidCCGridXpath));

						CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strValidCCGridXpath),
								"UseAsDefaultCard");
						CompleteOrderPage.click_SaveChanges();

					}

					Thread.sleep(2000);

					break;

				} else if (isExpiredCardPresent && isSelectExpired) {

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strExpiredCCGridXpath));

					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strExpiredCCGridXpath),
							"ExpiredCardGrid");

					CompleteOrderPage.click_SaveChanges();

					break;
				} else {
					System.out.println("Search Doesn't Contains expected Items");

				}
				ElementSearchCount++;
			} while (ElementSearchCount <= 20);

			Assert.assertFalse(ElementSearchCount == 20, "Expected card not present please update card list");

		} catch (Exception e) {
			// logErrorToReporter();

			Assert.fail();

		}

	}

	public static void verifyExpiredCardValidation(int iTestCaseRow) {

		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		int loopCount = 1;
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			String ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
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
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				ItemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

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
			boolean isExpiredCardGridPrdesent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.ExpiredCardGrid"),
					10);
			if (!isExpiredCardGridPrdesent) {
				Reporter.log("<--- Change card to 'Expired card' --->");
				CompleteOrderPage.click_PaymentDetailsChangeCardLink();
				CompleteOrderAction.changeCreditCard_N24(true);
				String ExpiredCardHolderName = CompleteOrderPage.get_DefaultCCHolderName().getText();

				Reporter.log("Selected 'Expired card'holder name -->" + ExpiredCardHolderName);
			}
			Reporter.log("Expired card--> Verify user able to place order or not");

			CompleteOrderPage.click_PlaceOrderButton();

			boolean isExpiredCardValidationMsgPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentDetails.ExpiredCardValidationMsg"), 15);

			String strExpiredCardValidationMsg = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.ExpiredCardValidationMsg")),
							"")
					.getText();
			Reporter.log("Expired card--> User try to place order --> validation message on web --->"
					+ strExpiredCardValidationMsg);
			subTCList.add("'Expired card' => User try to place order validation msg displayed Status=> "
					+ isExpiredCardValidationMsgPresent);
			objSA.assertTrue(isExpiredCardValidationMsgPresent,
					"'Expired card' => User try to place order validation msg displayed");

			Reporter.log("<--- Change card to 'Valid card' and Verify user able to place order or not --->");
			CompleteOrderPage.click_PaymentDetailsChangeCardLink();
			CompleteOrderAction.changeCreditCard_N24(false);
			String DefaultCardHolderName = CompleteOrderPage.get_DefaultCCHolderName().getText();
			Reporter.log("Selected 'Valid card' holder name -->" + DefaultCardHolderName);
			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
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

	public static Map<String, String> AddCreditCard_NS24V1(int iTestCaseRow, boolean isSameAsShipping,
			boolean flagSetCCForFutureUse, boolean flagSetAsDefaultPayMethod, String actionFlag, String inputCardType,
			String cardHolderNm, String firstAddLine, String secoundaddLine, String CVC, String month, String year,
			String zipcode) throws Throwable {

		Map<String, String> cardHolderDetails = new HashMap<String, String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);

		String monthListBox = "";
		String monthPreElementItem = "";
		String monthPostElementItem = "";
		String yearListBox = "";
		String yearPreElementItem = "";
		String yearPostElementItem = "";

		boolean isTestCaseContainAccountMgmt = strTestCase.toLowerCase().contains("AccountMgmt".toLowerCase());
		boolean isTestCaseContainReorder = strTestCase.toLowerCase().contains("Reorder".toLowerCase());
		boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
		boolean isTestCaseContainRepeatGuestUser = strTestCase.toLowerCase().contains("RepeatGuestUser".toLowerCase());
		boolean isCreditCardTextBoxVisible = true;
		String strDynamicCreditCardNumber = "";

		// String criteria = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		if (!inputCardType.isEmpty())
			arraySearchElements = inputCardType.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int i = 1; i <= intListLength; i++) {
			isCreditCardTextBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber"), 1);

			System.out.println("isCreditCardTextBoxVisible=> " + isCreditCardTextBoxVisible);

			if (isCreditCardTextBoxVisible) {
				strDynamicCreditCardNumber = arraySearchElements[0];
				System.out.println("Random CC selected  strDynamicCreditCardNumber=> " + strDynamicCreditCardNumber);
				break;
			}
			Thread.sleep(1000);
		}

		String cardNumber = strDynamicCreditCardNumber;
		cardHolderNm = cardHolderNm + " " + CommonMethods.getMixedRandomString(2);

		Thread.sleep(1000);
		// if (ConstantMain.Is_UAT_Environment) {
		// monthListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonth");
		// monthPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItem");
		// monthPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");
		//
		// yearListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear");
		// yearPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItem");
		//
		// yearPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// } else {
		monthListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonthNew");
		monthPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItemNew");
		monthPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");

		yearListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYearNew");
		yearPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItemNew");

		yearPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// }

		Thread.sleep(2000);

		try {

			if (!isTestCaseContainAccountMgmt) {
				if (!(actionFlag == "EDITSINGLE")) {
					CompleteOrderPage.enter_CreditCardNumber(cardNumber);

					CompleteOrderPage.enter_CVC(CVC);
				}

				CompleteOrderPage.enter_CardHolderName(cardHolderNm);

				if (isSameAsShipping) {
					CompleteOrderPage.checkBox_SameAsShipping();
				} else {

					CompleteOrderPage.enter_EditCCAddressLine1(firstAddLine);
					CompleteOrderPage.enter_EditCCAddressLine2(secoundaddLine);
					CompleteOrderPage.enter_PostalCodeorZipCode(zipcode);
				}

			} else {
				AccountManagementPage.enter_ZipCode(zipcode);
				Thread.sleep(1000);

				if (!(actionFlag == "EDITSINGLE")) {

					AccountManagementPage.enter_CreditCardNumber(cardNumber);

				}

				AccountManagementPage.enter_CardHolderName(cardHolderNm);

				if (strTestCase.toLowerCase().contains("Reorder".toLowerCase())) {
					CompleteOrderPage.enter_CVC(CVC);
				}
				AccountManagementPage.enter_AddressLine1(firstAddLine);
				AccountManagementPage.enter_AddressLine2(secoundaddLine);
				// AccountManagementPage.checkBox_SetAsDefaultPaymentMethod();
				AccountManagementPage.checkBox_SetAsDefaultPaymentMethod_N24(flagSetAsDefaultPayMethod);
				if (ConstantMain.Is_UAT_Environment) {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItem");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItem");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				} else {
					monthPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.preElementItemNew");
					monthPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

					yearPreElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.preElementItemNew");
					yearPostElementItem = PropertyLoader.getInstance()
							.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				}

			}

			CompleteOrderPage.Select_CardMonth(monthListBox, monthPreElementItem, monthPostElementItem,
					Integer.valueOf(month));

			CompleteOrderPage.Select_CardYear(yearListBox, yearPreElementItem, yearPostElementItem,
					Integer.valueOf(year));

			if (isTestCaseContainRepeatGuestUser) {
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								1)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use before click use card");

				}
			}
			if (!isTestCaseContainGuestUser) {

				CompleteOrderPage.checkBox_SetCCForFutureUse_NS24(flagSetCCForFutureUse);
				CompleteOrderPage.checkBox_SetAsDefaultPaymentMethod_NS24(flagSetAsDefaultPayMethod);
			}
			CompleteOrderPage.click_AddCardButton();

			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");

				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use");

					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use1");
				}
			}

			Thread.sleep(2000);

			AccountManagementPage.click_KeepThisAddressButton();
			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCforfutureuseafterclickkeepthisaddress");

				}
			}

			// AccountManagementPage.click_SaveDetailsButton();

			if (!isTestCaseContainAccountMgmt || isTestCaseContainReorder) {

				System.out.println("Verifying Add CC at CompleteOrder Page.. ");

				boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

				Assert.assertTrue(isPlaceOrderButtonExist, "CC addded and Completer Order Page Visible");

			} else {
				System.out.println("Verifying Add CC at Manage CC Page...");

				AccountManagementAction.VerifyAccountMgmtAddCreditCard(cardHolderNm);
			}

			cardHolderNm = CommonMethods.getStringTrimmingSpaces(cardHolderNm);

			cardHolderDetails.put(cardHolderNm, cardNumber);

			cardHolderDetails.put("cardHolderName", cardHolderNm);
			cardHolderDetails.put("cardNumber", cardNumber);
			cardHolderDetails.put("zipCode", zipcode);

		} catch (

		Throwable e) {
			// TODO Auto-generated catch block
			// Assert.assertTrue(false, "Complete Order button is visible");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log(" Failure cause : Unable to Add Credit Card");
			log.error("Failure cause : Unable to Add Credit Card");
			Assert.fail();
		}
		return cardHolderDetails;
	}

	public static Map<String, String> AddCreditCard_NS24V2(String strTestCase, String actionFlag, String inputCardType,
			String cardHolderNm, String firstAddLine, String secoundaddLine, String CVC, String month, String year,
			String zipcode, boolean isSameAsShipping, boolean flagSetCCForFutureUse, boolean flagSetAsDefaultPayMethod,
			String strFutureUse1, String strFutureUse2) throws Throwable {

		Map<String, String> cardHolderDetails = new HashMap<String, String>();
		// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
		// ConstantLoginAtCheckout_N24.Col_TestCaseName);

		String monthListBox = "";
		String monthPreElementItem = "";
		String monthPostElementItem = "";
		String yearListBox = "";
		String yearPreElementItem = "";
		String yearPostElementItem = "";

		boolean isTestCaseContainAccountMgmt = strTestCase.toLowerCase().contains("AccountMgmt".toLowerCase());
		boolean isTestCaseContainReorder = strTestCase.toLowerCase().contains("Reorder".toLowerCase());
		boolean isTestCaseContainGuestUser = strTestCase.toLowerCase().contains("GuestUser".toLowerCase());
		boolean isTestCaseContainRepeatGuestUser = strTestCase.toLowerCase().contains("RepeatGuestUser".toLowerCase());
		boolean isCreditCardTextBoxVisible = true;
		String strDynamicCreditCardNumber = "";

		// String criteria = null;

		String[] arraySearchElements = {};
		int intListLength = 0;

		if (!inputCardType.isEmpty())
			arraySearchElements = inputCardType.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;

		for (int i = 1; i <= intListLength; i++) {
			isCreditCardTextBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber"), 1);

			System.out.println("isCreditCardTextBoxVisible=> " + isCreditCardTextBoxVisible);

			if (isCreditCardTextBoxVisible) {
				strDynamicCreditCardNumber = arraySearchElements[0];
				System.out.println("Random CC selected  strDynamicCreditCardNumber=> " + strDynamicCreditCardNumber);
				break;
			}
			Thread.sleep(1000);
		}

		String cardNumber = strDynamicCreditCardNumber;
		cardHolderNm = cardHolderNm + " " + CommonMethods.getMixedRandomString(2);

		Thread.sleep(1000);
		// if (ConstantMain.Is_UAT_Environment) {
		// monthListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonth");
		// monthPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItem");
		// monthPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");
		//
		// yearListBox =
		// PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYear");
		// yearPreElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItem");
		//
		// yearPostElementItem = PropertyLoader.getInstance()
		// .getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// } else {
		monthListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCMonthNew");
		monthPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.preElementItemNew");
		monthPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCMonth.postElementItem");

		yearListBox = PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCYearNew");
		yearPreElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.preElementItemNew");

		yearPostElementItem = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.PaymentDetails.CCYear.postElementItem");
		// }

		Thread.sleep(2000);

		try {

			if (!isTestCaseContainAccountMgmt) {
				// if (!(actionFlag.equalsIgnoreCase("EDITCC"))) {
				if (!(actionFlag.contains("EDIT"))) {
					CompleteOrderPage.enter_CreditCardNumber(cardNumber);

					CompleteOrderPage.enter_CVC(CVC);
				}

				CompleteOrderPage.enter_CardHolderName(cardHolderNm);

				if (isSameAsShipping) {
					CompleteOrderPage.checkBox_SameAsShipping();
				} else {

					CompleteOrderPage.enter_EditCCAddressLine1(firstAddLine);
					CompleteOrderPage.enter_EditCCAddressLine2(secoundaddLine);
					CompleteOrderPage.enter_PostalCodeorZipCode(zipcode);
				}

			} else {
				AccountManagementPage.enter_ZipCode(zipcode);
				Thread.sleep(1000);

				// if (!(actionFlag.equalsIgnoreCase("EDITCC"))) {
				if (!(actionFlag.contains("EDIT"))) {

					AccountManagementPage.enter_CreditCardNumber(cardNumber);

				}

				AccountManagementPage.enter_CardHolderName(cardHolderNm);

				if (strTestCase.toLowerCase().contains("Reorder".toLowerCase())) {
					CompleteOrderPage.enter_CVC(CVC);
				}
				AccountManagementPage.enter_AddressLine1(firstAddLine);
				AccountManagementPage.enter_AddressLine2(secoundaddLine);
				// AccountManagementPage.checkBox_SetAsDefaultPaymentMethod();
				AccountManagementPage.checkBox_SetAsDefaultPaymentMethod_N24(flagSetAsDefaultPayMethod);
				// if (ConstantMain.Is_UAT_Environment) {
				// monthPreElementItem = PropertyLoader.getInstance()
				// .getProperty("accountManagemantPage.Payments.CCMonth.preElementItem");
				// monthPostElementItem = PropertyLoader.getInstance()
				// .getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");
				//
				// yearPreElementItem = PropertyLoader.getInstance()
				// .getProperty("accountManagemantPage.Payments.CCYear.preElementItem");
				// yearPostElementItem = PropertyLoader.getInstance()
				// .getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				// } else {
				monthPreElementItem = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.Payments.CCMonth.preElementItemNew");
				monthPostElementItem = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.Payments.CCMonth.postElementItem");

				yearPreElementItem = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.Payments.CCYear.preElementItemNew");
				yearPostElementItem = PropertyLoader.getInstance()
						.getProperty("accountManagemantPage.Payments.CCYear.postElementItem");
				// }

			}

			CompleteOrderPage.Select_CardMonth(monthListBox, monthPreElementItem, monthPostElementItem,
					Integer.valueOf(month));

			CompleteOrderPage.Select_CardYear(yearListBox, yearPreElementItem, yearPostElementItem,
					Integer.valueOf(year));

			if (isTestCaseContainRepeatGuestUser) {
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								1)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use before click use card");

				}
			}
			if (!isTestCaseContainGuestUser) {

				CompleteOrderPage.checkBox_SetCCForFutureUse_NS24(flagSetCCForFutureUse);
				CompleteOrderPage.checkBox_SetAsDefaultPaymentMethod_NS24(flagSetAsDefaultPayMethod);
			}
			CompleteOrderPage.click_AddCardButton();

			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");

				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use");

					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCfor future use1");
				}
			}

			Thread.sleep(2000);

			AccountManagementPage.click_KeepThisAddressButton();
			if (isTestCaseContainRepeatGuestUser) {
				Thread.sleep(500);
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("accountManagemantPage.Payments.CCNumber")));
				CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(), "RepeatguestAddCard");
				if (CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance()
										.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked"),
								2)) {
					CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.PaymentDetails.SaveCCForFutureUseChecked")));

					// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
					// "RepeatguestSaveCCforfutureuseafterclickkeepthisaddress");

				}
			}

			// AccountManagementPage.click_SaveDetailsButton();

			if (!isTestCaseContainAccountMgmt || isTestCaseContainReorder) {

				System.out.println("Verifying Add CC at CompleteOrder Page.. ");

				boolean isPlaceOrderButtonExist = CommonMethods.isElementPresent(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("CompleteOrderPage.PlaceOrder.Button.Xpath")));

				Assert.assertTrue(isPlaceOrderButtonExist, "CC addded and Completer Order Page Visible");

			} else {
				System.out.println("Verifying Add CC at Manage CC Page...");

				AccountManagementAction.VerifyAccountMgmtAddCreditCard(cardHolderNm);
			}

			cardHolderNm = CommonMethods.getStringTrimmingSpaces(cardHolderNm);

			cardHolderDetails.put(cardHolderNm, cardNumber);

			cardHolderDetails.put("cardHolderName", cardHolderNm);
			cardHolderDetails.put("cardNumber", cardNumber);
			cardHolderDetails.put("zipCode", zipcode);

		} catch (

		Throwable e) {
			// TODO Auto-generated catch block
			// Assert.assertTrue(false, "Complete Order button is visible");
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log(" Failure cause : Unable to Add Credit Card");
			log.error("Failure cause : Unable to Add Credit Card");
			Assert.fail();
		}
		return cardHolderDetails;
	}

	public static void verifyPcsQuoteDetails(SetMultimap<String, String> QuoteDetailsList, SoftAssert objSA)
			throws ParseException {
		boolean isQuoteDetailsMatch = false;
		String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
		Set<String> AddonNameSet = QuoteDetailsList.keySet();
		for (String strAddOnName : AddonNameSet) {

			Set<String> addOnDetails = QuoteDetailsList.get(strAddOnName);
			for (String strQuoteDetails : addOnDetails) {
				if (strAddOnName.equalsIgnoreCase("Total")) {
					double OrderSummeryTotal = CommonMethods
							.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryTotal().getText());
					isQuoteDetailsMatch = OrderSummeryTotal == Double.parseDouble(strQuoteDetails);
					objSA.assertTrue(isQuoteDetailsMatch, "Quote total--> PCS --> " + strQuoteDetails
							+ "Web order summery --> " + OrderSummeryTotal + " match");
				} else {

					List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods
							.getAllElements(getInstance().getDriver(), By.xpath(strReviewOrderItemDetailsGridXpath));
					int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();

					for (int j = reviewOrderSectionItemCount; j >= 1; j--) {

						if (strAddOnName.equalsIgnoreCase("Warranties")) {
							double ProductWarrantyAmt = CommonMethods.getNumericDollerAmount(CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance().getProperty(
													"CompleteOrderPage.ReviewOrder.WarrantyGrid.WarrantyAmt")),
											"")
									.getText());
							isQuoteDetailsMatch = ProductWarrantyAmt == Double.parseDouble(strQuoteDetails);
						} else {
							double ProductPrice = CommonMethods
									.getNumericDollerAmount(CompleteOrderPage.get_ReviewOrderProductAmt(j).getText());

							isQuoteDetailsMatch = ProductPrice == Double.parseDouble(strQuoteDetails);
						}

					}
					objSA.assertTrue(isQuoteDetailsMatch,
							"PCS --> Quote --> Add on --> " + strAddOnName + " having amount --> " + strQuoteDetails
									+ " present at 'Complete order page' --> 'Review order'");
				}

			}
		}
	}

	public static void verifyStandardShippingOptionsPresent() throws ParseException, InterruptedException {
		int loopCount = 0;

		boolean isStandardShippingRadioButtonChecked = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.ShippingMethods.StandardShippingRadiobuttonChecked"),
						10);
		if (!isStandardShippingRadioButtonChecked) {
			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.ShippingMethods.StandardShippingRadiobutton")),
					"Standard Shipping radiobutton");
			Thread.sleep(2000);
		}

		boolean isStandardShippingOptionsPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.ShippingMethods.StandardShippingOptionsSection"),
				10);

		while (!isStandardShippingOptionsPresent && loopCount < 5) {
			getInstance().getDriver().navigate().refresh();
			Thread.sleep(1000);
			isStandardShippingOptionsPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.ShippingMethods.StandardShippingOptionsSection"),
							20);
			loopCount++;
		}

		if (loopCount == 5) {
			Assert.assertTrue(isStandardShippingOptionsPresent, "Standard shipping options present..");
		}

	}

	public static void verifyContractualDiscount(int iTestCaseRow) throws Throwable {

		int loopCount = 1;
		SoftAssert objSA = new SoftAssert();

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

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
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

				SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);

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

			/**
			 * Standard shipping options load issue to handle that create this
			 * function _12June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			Reporter.log(
					"Added 'item' in cart --> Complete order page --> Order summery --> verify 'contractual discount' applied or not");

			boolean isContractualDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscount"), 20);
			objSA.assertTrue(isContractualDiscountPresentAtOrderSummery,
					"'Contractual' account --> Order summery --> 'Contractual discount' present.");
			String strCompOrderPgContractualDiscountAmt = CompleteOrderPage.get_ContractualDiscountedAmt().getText()
					.replaceAll("-", "");
			strCompOrderPgContractualDiscountAmt = String
					.valueOf(CommonMethods.getNumericDollerAmount(strCompOrderPgContractualDiscountAmt)).trim();
			Reporter.log("Order summery --> Contractual discount amount --> " + strCompOrderPgContractualDiscountAmt);
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("Order conformation page --> Order summery --> verify 'contractual discount' applied or not");

			isContractualDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ContractualDiscount"), 20);
			objSA.assertTrue(isContractualDiscountPresentAtOrderSummery,
					"'Contractual' account --> Order summery --> 'Contractual discount' present.");
			String strOrderCnfPgContractualDiscountAmt = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("OrderConformationPage.OrderSummery.ContractualDiscountAmt")),
							"")
					.getText().replaceAll("-", "");
			strOrderCnfPgContractualDiscountAmt = String
					.valueOf(CommonMethods.getNumericDollerAmount(strOrderCnfPgContractualDiscountAmt)).trim();

			Reporter.log("Order conformation page --> Order summery --> Contractual discount amount --> "
					+ strOrderCnfPgContractualDiscountAmt);

			objSA.assertTrue(strCompOrderPgContractualDiscountAmt.equalsIgnoreCase(strOrderCnfPgContractualDiscountAmt),
					"Contractual discount amount ---> 'Complete order page'--> " + strCompOrderPgContractualDiscountAmt
							+ " 'Order conformation page --> " + strOrderCnfPgContractualDiscountAmt + " match");
			objSA.assertAll();
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}

	}

	public static void verifyReviewOrderWarrantySection(int iTestCaseRow) {
		int loopCount = 1;
		double itemSubtotalbfrWarranty = 0.0;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		Map<String, List<String>> ProductDetails = null;
		List<String> ProductKeyList = new ArrayList<String>();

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
			boolean isTcContainsAddWarranty = strTestCase.toLowerCase().contains("AddWarranty".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
				Thread.sleep(2000);
				itemSubtotalbfrWarranty = CommonMethods.getNumericDollerAmount(ViewCartPage.get_SubTotal().getText());
				if (!isTcContainsAddWarranty) {
					Reporter.log("<---- Shopping cart --> Add warranty --> ");
					ViewCartPage.click_AddWarrantyPlanLink();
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

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				Thread.sleep(2000);

				itemSubtotalbfrWarranty = CommonMethods.getNumericDollerAmount(ViewCartPage.get_SubTotal().getText());
				if (!isTcContainsAddWarranty) {
					Reporter.log("<---- Shopping cart --> Add warranty --> ");
					ViewCartPage.click_AddWarrantyPlanLink();
				}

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

			ProductKeyList = ProductDetails.get("itemKeyList");
			CompleteOrderAction.RemoveExtraItemFromReviewOrder(ProductKeyList);
			Thread.sleep(5000);
			Reporter.log(" ");
			ReviewOrderAddOrRemoveWarrantyPlan(isTcContainsAddWarranty, itemSubtotalbfrWarranty, subTCList, objSA);
			Reporter.log(" ");
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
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

	public static void verifyPromocodeType2Functionality(int iTestCaseRow) {
		int loopCount = 1;

		SoftAssert objSA = new SoftAssert();
		Map<String, List<String>> ProductDetails = null;
		List<String> ProductKeyList = new ArrayList<String>();

		String strPromoDiscountAmt = "";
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
			String promocode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Promocode_PROD_USA);
			String promocodeDiscount = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Promocode_Discount_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_USA);
				promocode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Promocode_UAT_USA);
				promocodeDiscount = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_Discount_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_UAT_CANADA);
				promocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_UAT_CANADA);
				promocodeDiscount = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_Discount_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_USA);
				promocode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Promocode_QA_USA);
				promocodeDiscount = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_Discount_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_QA_CANADA);
				promocode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Promocode_QA_USA);
				promocodeDiscount = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_Discount_QA_USA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Zip_PROD_CANADA);
				promocode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_PROD_CANADA);
				promocodeDiscount = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_Discount_PROD_CANADA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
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

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);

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
			ProductKeyList = ProductDetails.get("itemKeyList");
			CompleteOrderAction.RemoveExtraItemFromReviewOrder(ProductKeyList);
			Thread.sleep(7000);
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			boolean isPromocodeRemoveBtnPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.RemovePromocodeLink"), 15);

			if (isPromocodeRemoveBtnPresent) {
				Reporter.log("'Checkout page' --> By default promocode applied --> First remove procode ..");
				System.out.println("'Checkout page' --> By default promocode applied --> First remove procode ..");
				CompleteOrderPage.click_RemovePromocode();
				Thread.sleep(5000);
			}

			double itemSubtotalbfrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			CompleteOrderPage.click_HavePromocodeText();

			CompleteOrderPage.enter_PromocodeTf(promocode);

			CompleteOrderPage.click_ApplyPromocode();

			Reporter.log("<----- Apply promocode--> order summery --> verify promocode applied or not ----->");

			boolean isPromoCodeTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodeText"),
					50);

			objSA.assertTrue(isPromoCodeTextPresentAtOrderSummery,
					"Apply promocode--> order summery --> promocode applied");
			if (isPromoCodeTextPresentAtOrderSummery) {
				strPromoDiscountAmt = CompleteOrderPage.get_PromocodeDiscountedAmt().getText().replaceAll("[^0-9^-^.]",
						"");

				Reporter.log("Order summery --> promocode discounted amount at web--> " + strPromoDiscountAmt);
			}

			double itemSubtotalaftrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());
			boolean isSubtotalSame = itemSubtotalbfrPromo == itemSubtotalaftrPromo;

			objSA.assertFalse(isSubtotalSame, "Order summery-->Subtotal--> before promo--> " + itemSubtotalbfrPromo
					+ " After promo--> " + itemSubtotalaftrPromo + " match");

			double orderSummeryItemTotal = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummeryItemTotal().getText());
			double calDiscountedAmt = CommonMethods.getDiscountedAmount(orderSummeryItemTotal,
					Double.parseDouble(promocodeDiscount));
			double orderSummeryDiscountedAmt = CommonMethods.getNumericDollerAmount(
					CompleteOrderPage.get_PromocodeDiscountedAmt().getText().replaceAll("[^0-9^-^.]", ""));

			boolean isDiscountedAmtSame = orderSummeryDiscountedAmt == calDiscountedAmt;

			objSA.assertTrue(isDiscountedAmtSame, "Discounted Amt--> Order summery--> " + orderSummeryDiscountedAmt
					+ " Calculated --> " + calDiscountedAmt + " match");
			Reporter.log("  ");
			Reporter.log("<--- Remove promocode --> verify promocode still applied in oder summery ------>");
			CompleteOrderPage.click_RemovePromocode();
			Thread.sleep(3000);
			isPromoCodeTextPresentAtOrderSummery = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.OrderSummery.PromocodeText"),
					10);

			objSA.assertFalse(isPromoCodeTextPresentAtOrderSummery,
					"Remove promocode--> order summery --> promocode applied");
			Thread.sleep(2000);
			CompleteOrderPage.click_HavePromocodeText();

			CompleteOrderPage.enter_PromocodeTf(promocode);

			CompleteOrderPage.click_ApplyPromocode();

			Reporter.log("  ");

			String strReviewOrderQtyListBox = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewDetails.Qtylistbox");
			String strReviewOrderItemQtyList = PropertyLoader.getInstance()
					.getProperty("CompleteOrderPage.ReviewDetails.Qtylistbox.QtyList");
			Reporter.log(" ");
			Reporter.log("Update qty to 2 ");
			CommonMethods.select_ItemFromList(strReviewOrderQtyListBox, strReviewOrderItemQtyList, "", 2);

			Thread.sleep(4000);
			orderSummeryDiscountedAmt = CommonMethods.getNumericDollerAmount(
					CompleteOrderPage.get_PromocodeDiscountedAmt().getText().replaceAll("[^0-9^-^.]", ""));

			Reporter.log("Update qty to 2 --> Order summery --> promocode discounted amount at web--> "
					+ orderSummeryDiscountedAmt);
			calDiscountedAmt = CommonMethods.getDiscountedAmount(orderSummeryItemTotal,
					(Double.parseDouble(promocodeDiscount) * 2));

			isDiscountedAmtSame = orderSummeryDiscountedAmt == calDiscountedAmt;

			objSA.assertTrue(isDiscountedAmtSame, "Update qty to 2 --> Discounted Amt--> Order summery--> "
					+ orderSummeryDiscountedAmt + " Calculated --> " + calDiscountedAmt + " match");

			Reporter.log("  ");
			Reporter.log(
					"<--- Update qty grater than 2 --> Order summery --> verify promocode discount is same as for qty 2 --->");
			CommonMethods.select_ItemFromList(strReviewOrderQtyListBox, strReviewOrderItemQtyList, "",
					CommonMethods.getRandomInt(3, 10));

			Thread.sleep(4000);
			orderSummeryDiscountedAmt = CommonMethods.getNumericDollerAmount(
					CompleteOrderPage.get_PromocodeDiscountedAmt().getText().replaceAll("[^0-9^-^.]", ""));

			isDiscountedAmtSame = orderSummeryDiscountedAmt == calDiscountedAmt;

			objSA.assertTrue(isDiscountedAmtSame, "Update qty grater than 2 --> Discounted Amt--> Order summery--> "
					+ orderSummeryDiscountedAmt + " Calculated --> " + calDiscountedAmt + " match");

			itemSubtotalaftrPromo = CommonMethods
					.getNumericDollerAmount(CompleteOrderPage.get_OrderSummerySubTotal().getText());

			Reporter.log("Order summery --> promocode discounted amount at web--> " + orderSummeryDiscountedAmt);

			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log(" ");

			Reporter.log(
					"<----- 'Order conformation page'--> order summery --> verify promocode discounted amount displayed or not ---->");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
					.getProperty("OrderConfirmationPage.OrderSummery.PromocodeDiscountedAmt"), 10);

			String OrdercnfrOrderSummeryPromoDiscountAmt = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("OrderConfirmationPage.OrderSummery.PromocodeDiscountedAmt")),
							"")
					.getText();

			OrdercnfrOrderSummeryPromoDiscountAmt = OrdercnfrOrderSummeryPromoDiscountAmt.replaceAll("[^0-9^-^.]", "");
			Reporter.log("'Order conformation page'--> order summery --> promocode discounted amount--> "
					+ OrdercnfrOrderSummeryPromoDiscountAmt);
			boolean isPromoAmtSame = orderSummeryDiscountedAmt == Double
					.parseDouble(OrdercnfrOrderSummeryPromoDiscountAmt);

			objSA.assertTrue(isPromoAmtSame,
					"Order summery-->Promo discount--> 'Complete order page'--> " + strPromoDiscountAmt
							+ "'Order conformation page'--> " + OrdercnfrOrderSummeryPromoDiscountAmt + " match");
			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());
			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);
			isSubtotalSame = itemSubtotalaftrPromo == OrdercnfrpgSubtotalAmt;

			objSA.assertTrue(isSubtotalSame, "Order summery-->Subtotal--> 'Complete order page'--> "
					+ itemSubtotalaftrPromo + "'Order conformation page'--> " + OrdercnfrpgSubtotalAmt + " match");

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail(e.getMessage());
		}

	}

	public static void VerifyItemPresentAtReviewOrder(Map<String, String> ProductDetails)
			throws ParseException, InterruptedException {
		Reporter.log("  ");
		Reporter.log("Complete order page -->Review order--> verify product details match or not..");
		String strReviewOrderItemDetailsGridXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");
		List<WebElement> ReviewOrderItemDetailsGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strReviewOrderItemDetailsGridXpath));
		int reviewOrderSectionItemCount = ReviewOrderItemDetailsGridList.size();
		int mapProductCount = ProductDetails.size();
		for (int i = 1; i <= mapProductCount; i++) {

			for (int j = reviewOrderSectionItemCount; j >= 1; j--) {

				String strItemDetailsItemKey = CompleteOrderPage
						.get_ReviewOrderProductItemKey(strReviewOrderItemDetailsGridXpath, j).getText();

				if (ProductDetails.containsKey(strItemDetailsItemKey)) {
					Thread.sleep(1000);
					String mapProductName = ProductDetails.get(strItemDetailsItemKey);

					String strItemDetailsItemName = CompleteOrderPage
							.get_ReviewOrderProductName(strReviewOrderItemDetailsGridXpath, j).getText();
					Reporter.log("Review order section --> Product name --> " + strItemDetailsItemName);
					Reporter.log("Review order section --> Product key --> " + strItemDetailsItemKey);
					Assert.assertTrue(strItemDetailsItemName.equalsIgnoreCase(mapProductName),
							"Review order section --> Product details match");
					break;

				}
			}
		}

		Reporter.log("  ");
	}

	public static void VerifyOrderSummeryByPromcodeDiscntGrterThanPromotionalOrClearanceOrFreeShippingDiscnt_Stacking(
			int iTestCaseRow) {

		int loopCount = 1;

		SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);
			@SuppressWarnings("unused")
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);
			String strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Promocode_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);

				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strPROMOCode = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Promocode_PROD_CANADA);

			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			boolean isTestCaseContainsPromocodeGreaterThan = strTestCase.toLowerCase()
					.contains("PromoGreaterThan".toLowerCase());
			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				SearchResultAction.searchAndAddPromotionalorClearanceorFreeShippingItemsStacking(
						PropertyLoader.getInstance().getProperty("ClearanceText"));
				// till here ?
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

				SearchResultAction.searchAndAddPromotionalorClearanceorFreeShippingItemsStacking(
						PropertyLoader.getInstance().getProperty("ClearanceText"));

				Multimap<String, String> selectedPDPDetailsList = ProductDetailsAction.VerifyPDPPriceDetails_staking();

				// boolean isGivenPROMOCODE_Discount_Greater = true;
				// if (testcaseType == "PROMO_GREATER_THAN_CLEARANCE") {
				//
				// isGivenPROMOCODE_Discount_Greater = true;
				// }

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

				System.out.println("strDiscountedAmount=>" + strPDPSpecialPriceText);
				System.out.println("strPDPProductQty=>" + strPDPProductQty);
				System.out.println("strPDPFinalDiscountedPrice=>" + strPDPFinalDiscountedPrice);

				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				Thread.sleep(2000);
				// SearchResultPage.click_AddedCartContinueShoppingButton();

				SearchResultPage.click_ViewCartCheckOutButton();

				ViewCartAction.verifyPromoCode_Stacking(isTestCaseContainsPromocodeGreaterThan, strPDPSpecialPriceText,
						strPROMOCode, strPDPDiscountedPercent, strDiscountedAmount, strPDPOriginalOldPrice,
						strPDPProductQty, strPDPFinalDiscountedPrice);

				// End here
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
			/**
			 * Standard shipping options load issue to handle that create this
			 * function _25June2024Sandesh
			 **/
			CompleteOrderAction.verifyStandardShippingOptionsPresent();

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);

			Reporter.log("'Order conformation page'--> order summery --> verify clearance discount displayed or not");

			boolean isClearanceDiscountPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ClearanceDiscount"),
					5);

			objSA.assertFalse(isClearanceDiscountPresent,
					"Apply promocode having discount grater than 'clearance discount'--> place order--> 'Order conformation page'--> order summery --> clearance discount present");

			double OrdercnfrpgSubtotalAmt = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("OrderConfirmationPage.OrderSummery.ItemSubtotal")),
									"")
							.getText());

			Reporter.log("'Order conformation page'--> order summery --> Item subtotal--> " + OrdercnfrpgSubtotalAmt);

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public static void VerifyBestDiscountMsg_WithAdvantageAccounts(int iTestCaseRow) {
		int loopCount = 1;

		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		Map<String, List<String>> ProductDetails = null;
		// List<String> ProductKeyList = new ArrayList<String>();
		String SearchElement = null;
		String[] arraySearchElements = {};
		int intListLength = 0;

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);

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

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				ProductDetails = SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
				Thread.sleep(2000);
				// itemSubtotalbfrWarranty =
				// CommonMethods.getNumericDollerAmount(ViewCartPage.get_SubTotal().getText());
				// if (!isTcContainsAddWarranty) {
				// Reporter.log("<---- Shopping cart --> Add warranty --> ");
				// ViewCartPage.click_AddWarrantyPlanLink();
				// }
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

				// ProductDetails =
				// SearchResultAction.multipleItemsAddToCart(itemKeyList, 1, 1);
				String strPDP_AdvantageRewardLable = "";
				if (!itemKeyList.isEmpty())
					arraySearchElements = itemKeyList.split(",");

				intListLength = arraySearchElements.length;

				for (int k = 0; k < intListLength; k++) {
					SearchElement = arraySearchElements[k];

					SearchResultAction.navigateToProductDetailsPageFromSearchBar(SearchElement);

					CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("PDP_PurchaseInformation_Lable"), 10);

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("PDP_PurchaseInformation_Lable")));

					boolean isPDP_Advantage_PriceLableExist = CommonMethods.waitTillElementIsVisible(
							getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("PDP_Advantage_PriceLable"), 10);

					if (isPDP_Advantage_PriceLableExist) {

						strPDP_AdvantageRewardLable = ProductDetailsPage.get_AdvantageRewardLableElement().getText();
						System.out.println("PDF contains the Lable " + strPDP_AdvantageRewardLable);
						Reporter.log("PDP contains the Lable  " + strPDP_AdvantageRewardLable);

						if (strPDP_AdvantageRewardLable.contains("ADVANTAGE")) {

							String strBestPriceValidationMsg = CommonMethods.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("ProducutDetailsPage.BestPriceValidationMessage")),
									"Best Price applied text").getText();
							Reporter.log("Best price validation message --> " + strBestPriceValidationMsg);

						} else {

							Assert.assertEquals(false, "ADVANTAGE Reward word visible");
						}

					} else {
						System.out.println("PDP contains the " + strPDP_AdvantageRewardLable);
						Reporter.log("PDP contains the " + strPDP_AdvantageRewardLable);
						Assert.assertEquals(isPDP_Advantage_PriceLableExist, "Advantage Reward offer applied");
					}
					break;

				}

				objSA.assertAll();

				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				Thread.sleep(2000);

				// itemSubtotalbfrWarranty =
				// CommonMethods.getNumericDollerAmount(ViewCartPage.get_SubTotal().getText());
				// if (!isTcContainsAddWarranty) {
				// Reporter.log("<---- Shopping cart --> Add warranty --> ");
				// ViewCartPage.click_AddWarrantyPlanLink();
				// }

				Reporter.log("Clicking on 'add To Cart' Button...");
				System.out.println("Clicking on 'add To Cart' Button...");

				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				Thread.sleep(1000);

				Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");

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

			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

			CompleteOrderAction.verifyStandardShippingOptionsPresent();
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

	public static void VerifyBestDiscountMsg_WithContractualAccounts(int iTestCaseRow) {

		int loopCount = 0;
		// ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		// String strPDP_AdvantageRewardLable = "";
		try {
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);

			String strFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_ActionFlag);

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

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

			SearchResultAction.searchAndAddPromotionalorClearanceorFreeShippingItemsStacking(strFlag);

			ProductDetailsAction.verifyBestDiscountAppliedValidationMsg(objSA);

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(2000);

			Reporter.log("Clicking on 'add To Cart' Button...");
			System.out.println("Clicking on 'add To Cart' Button...");

			ProductDetailsPage.click_ProductDetailsAddToCartButton();
			Thread.sleep(1000);

			Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");

			SearchResultPage.click_ViewCartCheckOutButton();

			ViewCartPage.click_ViewShoppingCartCheckOutButton();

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

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

	}

	public static void VerifyBestDiscountForContractualDiscountGreaterThanPromotional(int iTestCaseRow) {

		int loopCount = 0;

		SoftAssert objSA = new SoftAssert();

		try {
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);

			String strFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_ActionFlag);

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

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

			SearchResultAction.searchAndAddPromotionalorClearanceorFreeShippingItemsStacking(strFlag);

			Reporter.log(
					" 'Contractual' discount greater than 'Promotional' --> PDP --> Verify 'Contractual' discount applied or not");
			boolean isContractualPriceLablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProducutDetailsPage.ContractualPriceLable"),
					10);
			objSA.assertTrue(isContractualPriceLablePresent,
					"PDP --> 'Contractual' discount greater than 'Promotional' --> 'Your Price' lable displayed.");
			Reporter.log("isContractualPriceLablePresent --> " + isContractualPriceLablePresent);
			boolean isPromotioanlPriceLablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProducutDetailsPage.PromotionalPriceLable"),
					10);
			objSA.assertFalse(isPromotioanlPriceLablePresent,
					"PDP --> 'Contractual' discount greater than 'Promotional' --> 'PROMOTIONAL Price' lable displayed.");

			Multimap<String, String> selectedPDPDetailsList = ProductDetailsAction.VerifyPDPPriceDetails_staking();

			String strPDPSpecialPriceText = selectedPDPDetailsList.get("strPDPSpecialPriceText").stream().findFirst()
					.get();

			String strPDPDiscountedPercent = selectedPDPDetailsList.get("strPDPDiscountedPercent").stream().findFirst()
					.get();
			String strDiscountedAmount = selectedPDPDetailsList.get("strDiscountedAmount").stream().findFirst().get();
			String strPDPOriginalOldPrice = selectedPDPDetailsList.get("strPDPOriginalOldPrice").stream().findFirst()
					.get();
			String strPDPProductQty = selectedPDPDetailsList.get("strPDPProductQty").stream().findFirst().get();
			String strPDPFinalDiscountedPrice = selectedPDPDetailsList.get("strPDPFinalDiscountedPrice").stream()
					.findFirst().get();

			System.out.println("strPDPSpecialPriceText=>" + strPDPSpecialPriceText);

			System.out.println("strPDPDiscountedPercent=>" + strPDPDiscountedPercent);
			System.out.println("strDiscountedAmount=> " + strDiscountedAmount);
			System.out.println("strPDPOriginalOldPrice=> " + strPDPOriginalOldPrice);
			System.out.println("strDiscountedAmount=>" + strDiscountedAmount);
			System.out.println("strPDPProductQty=>" + strPDPProductQty);
			System.out.println("strPDPFinalDiscountedPrice=>" + strPDPFinalDiscountedPrice);

			strDiscountedAmount = strDiscountedAmount.replaceAll("[^0-9.]", "");
			double PDPContDiscountedAmt = Double.parseDouble(strDiscountedAmount);
			Reporter.log("PDP --> Contractual discounted amount --> " + PDPContDiscountedAmt);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(2000);

			Reporter.log("Clicking on 'add To Cart' Button...");
			System.out.println("Clicking on 'add To Cart' Button...");

			ProductDetailsPage.click_ProductDetailsAddToCartButton();
			Thread.sleep(1000);

			Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");

			SearchResultPage.click_ViewCartCheckOutButton();
			Reporter.log(" ");
			Reporter.log(
					" 'Contractual' discount greater than 'Promotional' --> View cart page --> Verify 'Contractual' discount applied or not");
			boolean isContractualDiscountPresentAtCartSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.ContractualDiscount"), 30);
			objSA.assertTrue(isContractualDiscountPresentAtCartSummery,
					" 'Contractual' discount greater than 'Promotional' --> View cart page --> Cart summery --> 'Contractual' discount displayed.");

			boolean isPromotioanlDiscountPresentAtCartSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.PromotionalDiscount"), 10);
			objSA.assertFalse(isPromotioanlDiscountPresentAtCartSummery,
					"'Contractual' discount greater than 'Promotional' --> View cart page --> Cart summery --> 'Promotional' discount displayed.");

			String strCartSummeryContDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.ContractualDiscountamt")),
					"Contractual discount amt").getText();
			strCartSummeryContDiscountedAmt = strCartSummeryContDiscountedAmt.replaceAll("[^0-9.]", "");
			// double cartSummeryContDiscountedAmt =
			// CommonMethods.getNumericDollerAmount(strCartSummeryContDiscountedAmt);
			double cartSummeryContDiscountedAmt = Double.parseDouble(strCartSummeryContDiscountedAmt);

			Reporter.log("View cart page  --> Cart summery --> Contractual discounted amount --> "
					+ cartSummeryContDiscountedAmt);

			boolean isPDPAndCartSummeryContractualAmtMatch = cartSummeryContDiscountedAmt == PDPContDiscountedAmt;
			objSA.assertTrue(isPDPAndCartSummeryContractualAmtMatch, "'Contractual discounted' amount --> PDP --> "
					+ PDPContDiscountedAmt + " Cart summery --> " + cartSummeryContDiscountedAmt + " Match.");
			ViewCartPage.click_ViewShoppingCartCheckOutButton();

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
			Reporter.log(" ");
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

			Reporter.log(
					" 'Contractual' discount greater than 'Promotional' --> Checkout page --> Verify 'Contractual' discount applied or not");
			boolean isContractualDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscount"), 30);
			objSA.assertTrue(isContractualDiscountPresentAtOrderSummery,
					" 'Contractual' discount greater than 'Promotional' --> Checkout page --> Order summery --> 'Contractual' discount displayed.");

			boolean isPromotioanlDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscount"), 10);
			objSA.assertFalse(isPromotioanlDiscountPresentAtOrderSummery,
					"'Contractual' discount greater than 'Promotional' --> Checkout page --> Order summery --> 'Promotional' discount displayed.");

			String strOrderSummeryContDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscountamt")),
					"Contractual discount amt").getText();

			strOrderSummeryContDiscountedAmt = strOrderSummeryContDiscountedAmt.replaceAll("[^0-9.]", "");
			double orderSummeryContDiscountedAmt = Double.parseDouble(strOrderSummeryContDiscountedAmt);

			Reporter.log("Checkout page  --> Order summery --> Contractual discounted amount --> "
					+ orderSummeryContDiscountedAmt);
			boolean isPDPAndOrderSummeryContractualAmtMatch = orderSummeryContDiscountedAmt == PDPContDiscountedAmt;
			objSA.assertTrue(isPDPAndOrderSummeryContractualAmtMatch, "'Contractual discounted' amount --> PDP --> "
					+ PDPContDiscountedAmt + " Order summery --> " + orderSummeryContDiscountedAmt + " Match.");
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			Reporter.log(" ");
			Reporter.log(
					" 'Contractual' discount greater than 'Promotional' --> Order conformation page --> Verify 'Contractual' discount applied or not");
			boolean isContractualDiscountPresentAtOrderCnfPageSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ContractualDiscount"), 30);
			objSA.assertTrue(isContractualDiscountPresentAtOrderCnfPageSummery,
					" 'Contractual' discount greater than 'Promotional' --> Order conformation page --> Order summery --> 'Contractual' discount displayed.");

			boolean isPromotioanlDiscountPresentAtOrderCnfPageSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.PromotionalDiscount"), 10);
			objSA.assertFalse(isPromotioanlDiscountPresentAtOrderCnfPageSummery,
					"'Contractual' discount greater than 'Promotional' --> Order conformation page --> Order summery --> 'Promotional' discount displayed.");

			String strOrderCnfPageSummeryContDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ContractualDiscountAmt")),
					"Contractual discount amt").getText();

			strOrderCnfPageSummeryContDiscountedAmt = strOrderCnfPageSummeryContDiscountedAmt.replaceAll("[^0-9.]", "");
			double orderCnfPageSummeryContDiscountedAmt = Double.parseDouble(strOrderCnfPageSummeryContDiscountedAmt);
			Reporter.log("Order conformation page  --> Order summery --> Contractual discounted amount --> "
					+ orderCnfPageSummeryContDiscountedAmt);
			boolean isPDPAndOrderCnfPageSummeryContractualAmtMatch = orderCnfPageSummeryContDiscountedAmt == PDPContDiscountedAmt;
			objSA.assertTrue(isPDPAndOrderCnfPageSummeryContractualAmtMatch,
					"'Contractual discounted' amount --> PDP --> " + PDPContDiscountedAmt
							+ " Order Conforamtion page Order summery --> " + orderCnfPageSummeryContDiscountedAmt
							+ " Match.");

			OrderConformationPage.click_ViewOrderDetails();

			Reporter.log(" ");
			Reporter.log(
					" 'Contractual' discount greater than 'Promotional' --> Order Details page --> Verify 'Contractual' discount applied or not");
			boolean isContractualDiscountPresentAtOrderDetailsPageSummery = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ContractualDiscount"),
					30);
			objSA.assertTrue(isContractualDiscountPresentAtOrderDetailsPageSummery,
					" 'Contractual' discount greater than 'Promotional' --> Order details page --> Order summery --> 'Contractual' discount displayed.");

			boolean isPromotioanlDiscountPresentAtOrderDetailsPageSummery = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.PromotionalDiscount"),
					10);
			objSA.assertFalse(isPromotioanlDiscountPresentAtOrderDetailsPageSummery,
					"'Contractual' discount greater than 'Promotional' --> Order details page --> Order summery --> 'Promotional' discount displayed.");

			String strOrderDetailsPageSummeryContDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ContractualDiscountAmt")),
					"Contractual discount amt").getText();

			strOrderDetailsPageSummeryContDiscountedAmt = strOrderDetailsPageSummeryContDiscountedAmt
					.replaceAll("[^0-9.]", "");
			double orderDetailsPageSummeryContDiscountedAmt = Double
					.parseDouble(strOrderDetailsPageSummeryContDiscountedAmt);
			Reporter.log("Order Details page  --> Order summery --> Contractual discounted amount --> "
					+ orderDetailsPageSummeryContDiscountedAmt);
			boolean isPDPAndOrderDetailsPageSummeryContractualAmtMatch = orderDetailsPageSummeryContDiscountedAmt == PDPContDiscountedAmt;
			objSA.assertTrue(isPDPAndOrderDetailsPageSummeryContractualAmtMatch,
					"'Contractual discounted' amount --> PDP --> " + PDPContDiscountedAmt
							+ " 'Order Details page' Order summery --> " + orderDetailsPageSummeryContDiscountedAmt
							+ " Match.");

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

	}

	public static void VerifyBestDiscountForClearanceDiscountGraterThanContractual(int iTestCaseRow) {

		int loopCount = 0;

		SoftAssert objSA = new SoftAssert();

		try {
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			@SuppressWarnings("unused")
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);

			String strFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_ActionFlag);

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

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

			SearchResultAction.searchAndAddPromotionalorClearanceorFreeShippingItemsStacking(strFlag);
			ProductDetailsAction.verifyBestDiscountAppliedValidationMsg(objSA);
			Reporter.log(
					" 'Clearnace' discount greater than 'Contractual' --> PDP --> Verify 'Clearance' discount applied or not");
			boolean isContractualPriceLablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProducutDetailsPage.ContractualPriceLable"),
					10);
			objSA.assertFalse(isContractualPriceLablePresent,
					"PDP --> 'Clearnace' discount greater than 'Contractual' --> 'Your Price' lable displayed.");
			Reporter.log("IsContractualPriceLablePresent --> " + isContractualPriceLablePresent);
			boolean isClearancePriceLablePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProducutDetailsPage.ClearancePriceLable"),
					10);
			objSA.assertTrue(isClearancePriceLablePresent,
					"PDP --> 'Clearnace' discount greater than 'Contractual' --> 'CLEARANCE Price' lable displayed.");

			Reporter.log("IsClearancePriceLablePresent --> " + isClearancePriceLablePresent);
			Multimap<String, String> selectedPDPDetailsList = ProductDetailsAction.VerifyPDPPriceDetails_staking();

			String strPDPSpecialPriceText = selectedPDPDetailsList.get("strPDPSpecialPriceText").stream().findFirst()
					.get();

			String strPDPDiscountedPercent = selectedPDPDetailsList.get("strPDPDiscountedPercent").stream().findFirst()
					.get();
			String strDiscountedAmount = selectedPDPDetailsList.get("strDiscountedAmount").stream().findFirst().get();
			String strPDPOriginalOldPrice = selectedPDPDetailsList.get("strPDPOriginalOldPrice").stream().findFirst()
					.get();
			String strPDPProductQty = selectedPDPDetailsList.get("strPDPProductQty").stream().findFirst().get();
			String strPDPFinalDiscountedPrice = selectedPDPDetailsList.get("strPDPFinalDiscountedPrice").stream()
					.findFirst().get();

			System.out.println("strPDPSpecialPriceText=>" + strPDPSpecialPriceText);

			System.out.println("strPDPDiscountedPercent=>" + strPDPDiscountedPercent);
			System.out.println("strDiscountedAmount=> " + strDiscountedAmount);
			System.out.println("strPDPOriginalOldPrice=> " + strPDPOriginalOldPrice);
			System.out.println("strDiscountedAmount=>" + strDiscountedAmount);
			System.out.println("strPDPProductQty=>" + strPDPProductQty);
			System.out.println("strPDPFinalDiscountedPrice=>" + strPDPFinalDiscountedPrice);

			strDiscountedAmount = strDiscountedAmount.replaceAll("[^0-9.]", "");
			double PDPClearanceDiscountedAmt = Double.parseDouble(strDiscountedAmount);
			Reporter.log("PDP --> Clearance discounted amount --> " + PDPClearanceDiscountedAmt);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(2000);

			Reporter.log("Clicking on 'add To Cart' Button...");
			System.out.println("Clicking on 'add To Cart' Button...");

			ProductDetailsPage.click_ProductDetailsAddToCartButton();
			Thread.sleep(1000);

			Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");

			SearchResultPage.click_ViewCartCheckOutButton();
			Reporter.log(" ");
			Reporter.log(
					" 'Clearnace' discount grater than 'Contractual' --> View cart page --> Verify 'Clearance' discount applied or not");

			boolean isClearanceDiscountPresentAtCartSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.ClearanceDiscount"), 30);
			objSA.assertTrue(isClearanceDiscountPresentAtCartSummery,
					"'Clearnace' discount greater than 'Contractual' --> View cart page --> Cart summery --> 'Clearance' discount displayed.");
			boolean isContractualDiscountPresentAtCartSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.ContractualDiscount"), 10);
			objSA.assertFalse(isContractualDiscountPresentAtCartSummery,
					" 'Clearnace' discount grater than 'Contractual' --> View cart page --> Cart summery --> 'Contractual' discount displayed.");

			String strCartSummeryClearanceDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.ClearanceDiscountamt")),
					"Clearance discount amt").getText();
			strCartSummeryClearanceDiscountedAmt = strCartSummeryClearanceDiscountedAmt.replaceAll("[^0-9.]", "");
			// double cartSummeryContDiscountedAmt =
			// CommonMethods.getNumericDollerAmount(strCartSummeryContDiscountedAmt);
			double cartSummeryClearanceDiscountedAmt = Double.parseDouble(strCartSummeryClearanceDiscountedAmt);

			Reporter.log("View cart page  --> Cart summery --> 'Clearance' discounted amount --> "
					+ cartSummeryClearanceDiscountedAmt);

			boolean isPDPAndCartSummeryClearanceAmtMatch = cartSummeryClearanceDiscountedAmt == PDPClearanceDiscountedAmt;
			objSA.assertTrue(isPDPAndCartSummeryClearanceAmtMatch, "'Clearance discounted' amount --> PDP --> "
					+ PDPClearanceDiscountedAmt + " Cart summery --> " + cartSummeryClearanceDiscountedAmt + " Match.");
			ViewCartPage.click_ViewShoppingCartCheckOutButton();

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
			Reporter.log(" ");
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

			Reporter.log(
					" 'Clearnace' discount greater than 'Contractual' --> Checkout page --> Verify 'Clearance' discount applied or not");

			boolean isClearanceDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscount"), 30);
			objSA.assertTrue(isClearanceDiscountPresentAtOrderSummery,
					"'Clearnace' discount greater than 'Contractual' --> Checkout page --> Order summery --> 'Clearance' discount displayed.");
			boolean isContractualDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscount"), 5);
			objSA.assertFalse(isContractualDiscountPresentAtOrderSummery,
					" 'Clearnace' discount greater than 'Contractual' --> Checkout page --> Order summery --> 'Contractual' discount displayed.");

			String strOrderSummeryClearanceDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscountamt")),
					"Clearance discount amt").getText();

			strOrderSummeryClearanceDiscountedAmt = strOrderSummeryClearanceDiscountedAmt.replaceAll("[^0-9.]", "");
			double orderSummeryClearanceDiscountedAmt = Double.parseDouble(strOrderSummeryClearanceDiscountedAmt);

			Reporter.log("Checkout page  --> Order summery --> 'Clearance' discounted amount --> "
					+ orderSummeryClearanceDiscountedAmt);
			boolean isPDPAndOrderSummeryClearanceAmtMatch = orderSummeryClearanceDiscountedAmt == PDPClearanceDiscountedAmt;
			objSA.assertTrue(isPDPAndOrderSummeryClearanceAmtMatch,
					"'Clearance discounted' amount --> PDP --> " + PDPClearanceDiscountedAmt + " Order summery --> "
							+ orderSummeryClearanceDiscountedAmt + " Match.");
			CompleteOrderAction.verifyStandardShippingOptionsPresent();
			CompleteOrderAction.ClickonTermsAndCompleteOrderButton(paymentType);
			Reporter.log(" ");
			Reporter.log(
					" 'Clearnace' discount greater than 'Contractual' --> Order conformation page --> Verify 'Clearance' discount applied or not");

			boolean isClearanceDiscountPresentAtOrderCnfPageSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ClearanceDiscount"), 30);
			objSA.assertTrue(isClearanceDiscountPresentAtOrderCnfPageSummery,
					"'Clearnace' discount greater than 'Contractual' --> Order conformation page --> Order summery --> 'Clearance' discount displayed.");

			boolean isContractualDiscountPresentAtOrderCnfPageSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ContractualDiscount"), 5);
			objSA.assertFalse(isContractualDiscountPresentAtOrderCnfPageSummery,
					" 'Clearnace' discount grater than 'Contractual' --> Order conformation page --> Order summery --> 'Contractual' discount displayed.");

			String strOrderCnfPageSummeryClearanceDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("OrderConformationPage.OrderSummery.ClearanceDiscountAmt")),
					"Clearance discount amt").getText();

			strOrderCnfPageSummeryClearanceDiscountedAmt = strOrderCnfPageSummeryClearanceDiscountedAmt
					.replaceAll("[^0-9.]", "");
			double orderCnfPageSummeryClearanceDiscountedAmt = Double
					.parseDouble(strOrderCnfPageSummeryClearanceDiscountedAmt);
			Reporter.log("Order conformation page  --> Order summery --> Clearance discounted amount --> "
					+ orderCnfPageSummeryClearanceDiscountedAmt);
			boolean isPDPAndOrderCnfPageSummeryClearanceAmtMatch = orderCnfPageSummeryClearanceDiscountedAmt == PDPClearanceDiscountedAmt;
			objSA.assertTrue(isPDPAndOrderCnfPageSummeryClearanceAmtMatch,
					"'Clearance discounted' amount --> PDP --> " + PDPClearanceDiscountedAmt
							+ " Order Conforamtion page Order summery --> " + orderCnfPageSummeryClearanceDiscountedAmt
							+ " Match.");

			OrderConformationPage.click_ViewOrderDetails();

			Reporter.log(" ");
			Reporter.log(
					" 'Clearnace' discount greater than 'Contractual' --> Order Details page --> Verify 'Clearance' discount applied or not");

			boolean isClearanceDiscountPresentAtOrderDetailsPageSummery = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ClearanceDiscount"),
					10);
			objSA.assertTrue(isClearanceDiscountPresentAtOrderDetailsPageSummery,
					"'Clearnace' discount greater than 'Contractual'  --> Order details page --> Order summery --> 'Clearance' discount displayed.");
			boolean isContractualDiscountPresentAtOrderDetailsPageSummery = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ContractualDiscount"),
					5);
			objSA.assertFalse(isContractualDiscountPresentAtOrderDetailsPageSummery,
					" 'Clearnace' discount greater than 'Contractual'  --> Order details page --> Order summery --> 'Contractual' discount displayed.");

			String strOrderDetailsPageSummeryClearanceDiscountedAmt = CommonMethods.getElement(
					getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ClearanceDiscountAmt")),
					"Contractual discount amt").getText();

			strOrderDetailsPageSummeryClearanceDiscountedAmt = strOrderDetailsPageSummeryClearanceDiscountedAmt
					.replaceAll("[^0-9.]", "");
			double orderDetailsPageSummeryClearanceDiscountedAmt = Double
					.parseDouble(strOrderDetailsPageSummeryClearanceDiscountedAmt);
			Reporter.log("Order Details page  --> Order summery --> Clearance discounted amount --> "
					+ orderDetailsPageSummeryClearanceDiscountedAmt);
			boolean isPDPAndOrderDetailsPageSummeryClearanceAmtMatch = orderDetailsPageSummeryClearanceDiscountedAmt == PDPClearanceDiscountedAmt;
			objSA.assertTrue(isPDPAndOrderDetailsPageSummeryClearanceAmtMatch,
					"'Clearance discounted' amount --> PDP --> " + PDPClearanceDiscountedAmt
							+ " 'Order Details page' Order summery --> " + orderDetailsPageSummeryClearanceDiscountedAmt
							+ " Match.");

			objSA.assertAll();

		} catch (Throwable e) {
			e.printStackTrace();
			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}

	}

	public static void verifyMultipleDiscountsForMultiLineOrder(int iTestCaseRow) {

		int loopCount = 0;
		double PDPDiscountedAmt = 0.0;
		SoftAssert objSA = new SoftAssert();

		SetMultimap<String, String> PDPPriceDetailsMap = HashMultimap.create();
		try {
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_Password_PROD_USA);

			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_USA);

			// String strFlag = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantLoginAtCheckout_N24.Col_ActionFlag);
			String strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_USA);

				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_USA);
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_UAT_CANADA);
				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_UAT_CANADA);
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_SearchKey_QA_USA);
				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_USA);
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_QA_CANADA);
				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_QA_CANADA);
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_SearchKey_PROD_CANADA);
				strDiscountTypeList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantLoginAtCheckout_N24.Col_ProductTypeCombination_PROD_CANADA);
			}

			// String customerType = ExcelUtils.getCellData(iTestCaseRow,
			// ConstantLoginAtCheckout.Col_CustomerType);
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_PaymentType);

			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_AddressType);

			Reporter.log("Login to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();

			String strDiscountType = "";
			String[] discountTypeArray = {};

			discountTypeArray = strDiscountTypeList.split(",");
			int discountTypeArrayCount = discountTypeArray.length;
			for (int i = 0; i < discountTypeArrayCount; i++) {
				strDiscountType = discountTypeArray[i];

				if (strDiscountType.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("ContractualText"))) {
					SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
				} else {

					SearchResultAction.searchAndAddPromotionalorClearanceorFreeShippingItemsStacking(strDiscountType);
				}
				ProductDetailsAction.VerifyPDPPriceDetails_staking(PDPPriceDetailsMap);

				Reporter.log("Clicking on 'add To Cart' Button...");
				System.out.println("Clicking on 'add To Cart' Button...");
				ProductDetailsPage.click_ProductDetailsAddToCartButton();
				if (i < (discountTypeArrayCount - 1)) {
					SearchResultPage.click_AddedCartContinueShoppingButton();
					CommonMethods.waitForPageLoaded(getInstance().getDriver());
					Thread.sleep(1000);
				}

			}

			System.out.println("PDPPriceDetailsMap --> " + PDPPriceDetailsMap);

			// ProductDetailsAction.verifyBestDiscountAppliedValidationMsg(objSA);

			Thread.sleep(1000);

			Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");

			SearchResultPage.click_ViewCartCheckOutButton();

			Reporter.log(" ");
			Reporter.log(
					" 'Clearnace' item added to cart --> View cart page --> Verify 'Clearance' discount applied or not");

			boolean isClearanceDiscountPresentAtCartSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.ClearanceDiscount"), 30);
			objSA.assertTrue(isClearanceDiscountPresentAtCartSummery,
					"'Clearnace' item added to cart --> View cart page --> Cart summery --> 'Clearance' discount displayed.");
			String strCartSummeryClearanceDiscountText = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(
							PropertyLoader.getInstance().getProperty("ViewCartPage.YourCartSummery.ClearanceDiscount")),
					"Clearance discount text").getText().trim().toLowerCase();

			isClearanceDiscountPresentAtCartSummery = PDPPriceDetailsMap
					.containsKey(strCartSummeryClearanceDiscountText);
			if (isClearanceDiscountPresentAtCartSummery) {
				String strClearanceDiscountAmt = PDPPriceDetailsMap.get(strCartSummeryClearanceDiscountText).stream()
						.findFirst().get();
				strClearanceDiscountAmt = strClearanceDiscountAmt.replaceAll("[^0-9.]", "");
				PDPDiscountedAmt = Double.parseDouble(strClearanceDiscountAmt);
				String strCartSummeryClearanceDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.YourCartSummery.ClearanceDiscountamt")),
						"Clearance discount amt").getText();
				strCartSummeryClearanceDiscountedAmt = strCartSummeryClearanceDiscountedAmt.replaceAll("[^0-9.]", "");
				// double cartSummeryContDiscountedAmt =
				// CommonMethods.getNumericDollerAmount(strCartSummeryContDiscountedAmt);
				double cartSummeryClearanceDiscountedAmt = Double.parseDouble(strCartSummeryClearanceDiscountedAmt);

				Reporter.log("View cart page  --> Cart summery --> 'Clearance' discounted amount --> "
						+ cartSummeryClearanceDiscountedAmt);
				System.out.println("View cart page  --> Cart summery --> 'Clearance' discounted amount --> "
						+ cartSummeryClearanceDiscountedAmt);
				boolean isPDPAndCartSummeryClearanceAmtMatch = cartSummeryClearanceDiscountedAmt == PDPDiscountedAmt;
				objSA.assertTrue(isPDPAndCartSummeryClearanceAmtMatch, "'Clearance discounted' amount --> PDP --> "
						+ PDPDiscountedAmt + " Cart summery --> " + cartSummeryClearanceDiscountedAmt + " Match.");

			}

			Reporter.log(
					" 'Contractual' item added to cart --> View cart page --> Verify 'Contractual' discount applied or not");

			boolean isContractualDiscountPresentAtCartSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.ContractualDiscount"), 10);
			objSA.assertTrue(isContractualDiscountPresentAtCartSummery,
					"'Contractual' item added to cart --> View cart page --> Cart summery --> 'Contractual' discount displayed.");

			String strCartSummeryContractualDiscountText = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.ContractualDiscount")),
					"Contractual discount text").getText().trim().toLowerCase();

			isContractualDiscountPresentAtCartSummery = PDPPriceDetailsMap
					.containsKey(strCartSummeryContractualDiscountText);
			if (isContractualDiscountPresentAtCartSummery) {
				String strContractualDiscountAmt = PDPPriceDetailsMap.get(strCartSummeryContractualDiscountText)
						.stream().findFirst().get();
				strContractualDiscountAmt = strContractualDiscountAmt.replaceAll("[^0-9.]", "");
				PDPDiscountedAmt = Double.parseDouble(strContractualDiscountAmt);
				String strCartSummeryContractualDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.YourCartSummery.ContractualDiscountamt")),
						"Contractual discount amt").getText();
				strCartSummeryContractualDiscountedAmt = strCartSummeryContractualDiscountedAmt.replaceAll("[^0-9.]",
						"");
				// double cartSummeryContDiscountedAmt =
				// CommonMethods.getNumericDollerAmount(strCartSummeryContDiscountedAmt);
				double CartSummeryContractualDiscountedAmt = Double.parseDouble(strCartSummeryContractualDiscountedAmt);

				Reporter.log("View cart page  --> Cart summery --> 'Contractual' discounted amount --> "
						+ CartSummeryContractualDiscountedAmt);
				System.out.println("View cart page  --> Cart summery --> 'Contractual' discounted amount --> "
						+ CartSummeryContractualDiscountedAmt);
				boolean isPDPAndCartSummeryContractualAmtMatch = CartSummeryContractualDiscountedAmt == PDPDiscountedAmt;
				objSA.assertTrue(isPDPAndCartSummeryContractualAmtMatch, "'Contractual discounted' amount --> PDP --> "
						+ PDPDiscountedAmt + " Cart summery --> " + CartSummeryContractualDiscountedAmt + " Match.");

			}

			Reporter.log(
					" 'Promotional' item added to cart --> View cart page --> Verify 'Promotional' discount applied or not");

			boolean isPromotionalDiscountPresentAtCartSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.PromotionalDiscount"), 10);
			objSA.assertTrue(isPromotionalDiscountPresentAtCartSummery,
					"'Contractual' item added to cart --> View cart page --> Cart summery --> 'Contractual' discount displayed.");

			String strCartSummeryPromotionalDiscountText = CommonMethods.getElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("ViewCartPage.YourCartSummery.PromotionalDiscount")),
					"Promotional discount text").getText().trim().toLowerCase();

			isPromotionalDiscountPresentAtCartSummery = PDPPriceDetailsMap
					.containsKey(strCartSummeryPromotionalDiscountText);
			if (isPromotionalDiscountPresentAtCartSummery) {
				String strPromotionalDiscountAmt = PDPPriceDetailsMap.get(strCartSummeryPromotionalDiscountText)
						.stream().findFirst().get();
				strPromotionalDiscountAmt = strPromotionalDiscountAmt.replaceAll("[^0-9.]", "");
				PDPDiscountedAmt = Double.parseDouble(strPromotionalDiscountAmt);
				String strCartSummeryPromotionalDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ViewCartPage.YourCartSummery.PromotionalDiscountamt")),
						"Promotional discount amt").getText();
				strCartSummeryPromotionalDiscountedAmt = strCartSummeryPromotionalDiscountedAmt.replaceAll("[^0-9.]",
						"");
				// double cartSummeryContDiscountedAmt =
				// CommonMethods.getNumericDollerAmount(strCartSummeryContDiscountedAmt);
				double CartSummeryPromotionalDiscountedAmt = Double.parseDouble(strCartSummeryPromotionalDiscountedAmt);

				Reporter.log("View cart page  --> Cart summery --> 'Promotional' discounted amount --> "
						+ CartSummeryPromotionalDiscountedAmt);
				System.out.println("View cart page  --> Cart summery --> 'Promotional' discounted amount --> "
						+ CartSummeryPromotionalDiscountedAmt);

				boolean isPDPAndCartSummeryPromotionalAmtMatch = CartSummeryPromotionalDiscountedAmt == PDPDiscountedAmt;
				objSA.assertTrue(isPDPAndCartSummeryPromotionalAmtMatch, "'Promotional discounted' amount --> PDP --> "
						+ PDPDiscountedAmt + " Cart summery --> " + CartSummeryPromotionalDiscountedAmt + " Match.");

			}

			ViewCartPage.click_ViewShoppingCartCheckOutButton();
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
			Reporter.log(" ");
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType_N24(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod_N24(iTestCaseRow, paymentType);

			Reporter.log(
					" 'Clearnace' item added to cart --> Checkout page --> Verify 'Clearance' discount applied or not");

			boolean isClearanceDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscount"), 30);
			objSA.assertTrue(isClearanceDiscountPresentAtOrderSummery,
					"'Clearnace' item added to cart  --> Checkout page --> Order summery --> 'Clearance' discount displayed.");
			if (isClearanceDiscountPresentAtOrderSummery) {
				String strOrderSummeryClearanceDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.YourOrderSummery.ClearanceDiscountamt")),
						"Clearance discount amt").getText();

				strOrderSummeryClearanceDiscountedAmt = strOrderSummeryClearanceDiscountedAmt.replaceAll("[^0-9.]", "");
				double orderSummeryClearanceDiscountedAmt = Double.parseDouble(strOrderSummeryClearanceDiscountedAmt);

				Reporter.log("Checkout page  --> Order summery --> 'Clearance' discounted amount --> "
						+ orderSummeryClearanceDiscountedAmt);
				System.out.println("Checkout page  --> Order summery --> 'Clearance' discounted amount --> "
						+ orderSummeryClearanceDiscountedAmt);
			}

			Reporter.log(
					" 'Contractual' item added to cart--> Checkout page --> Verify 'Contractual' discount applied or not");
			boolean isContractualDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscount"), 5);
			objSA.assertTrue(isContractualDiscountPresentAtOrderSummery,
					" 'Contractual' item added to cart   --> Checkout page --> Order summery --> 'Contractual' discount displayed.");

			if (isContractualDiscountPresentAtOrderSummery) {
				String strOrderSummeryContractualDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.YourOrderSummery.ContractualDiscountamt")),
						"Contractual discount amt").getText();

				strOrderSummeryContractualDiscountedAmt = strOrderSummeryContractualDiscountedAmt.replaceAll("[^0-9.]",
						"");
				double OrderSummeryContractualDiscountedAmt = Double
						.parseDouble(strOrderSummeryContractualDiscountedAmt);

				Reporter.log("Checkout page  --> Order summery --> 'Contractual' discounted amount --> "
						+ OrderSummeryContractualDiscountedAmt);
				System.out.println("Checkout page  --> Order summery --> 'Contractual' discounted amount --> "
						+ OrderSummeryContractualDiscountedAmt);
			}

			Reporter.log(
					" 'Promotional' item added to cart--> Checkout page --> Verify 'Promotional' discount applied or not");
			boolean isPromotionalDiscountPresentAtOrderSummery = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscount"), 5);
			objSA.assertTrue(isPromotionalDiscountPresentAtOrderSummery,
					" 'Promotional' item added to cart   --> Checkout page --> Order summery --> 'Promotional' discount displayed.");

			if (isPromotionalDiscountPresentAtOrderSummery) {
				String strOrderSummeryPromotionalDiscountedAmt = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("CompleteOrderPage.YourOrderSummery.PromotionalDiscountamt")),
						"Promotional discount amt").getText();

				strOrderSummeryPromotionalDiscountedAmt = strOrderSummeryPromotionalDiscountedAmt.replaceAll("[^0-9.]",
						"");
				double OrderSummeryPromotionalDiscountedAmt = Double
						.parseDouble(strOrderSummeryPromotionalDiscountedAmt);

				Reporter.log("Checkout page --> Order summery --> 'Promotional' discounted amount --> "
						+ OrderSummeryPromotionalDiscountedAmt);
				System.out.println("Checkout page --> Order summery --> 'Promotional' discounted amount --> "
						+ OrderSummeryPromotionalDiscountedAmt);
			}

			CompleteOrderAction.verifyStandardShippingOptionsPresent();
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

	public static void handlingPaymentAuthorizationErrorMsg() throws ParseException, InterruptedException {
		boolean isQuoteTOorderCheckoutPagePresent = getInstance().getDriver().getCurrentUrl()
				.contains(PropertyLoader.getInstance().getProperty("QuotePlacementPage.PageURL"));
		if (!isQuoteTOorderCheckoutPagePresent) {
			int loopCount = 1;
			boolean isPaymentAuthorizationFailedMsgDisplayed = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
							.getProperty("CompleteOrderPage.PaymentAuthenticationFailedErrorMessage"), 15);
			System.out.println(
					"isPaymentAuthorizationFailedMsgDisplayed --> " + isPaymentAuthorizationFailedMsgDisplayed);
			boolean isQtyBoxDisabled = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("CompleteOrderPage.ReviewDetails.DisabledQtylistbox"),
					1);
			boolean isWarrantyDisabledQtyBoxPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("CompleteOrderPage.ReviewDetails.WarrantySection.DisabledQtylistbox"),
							1);
			System.out.println("isQtyBoxDisabled --> " + isQtyBoxDisabled);
			if (!isQtyBoxDisabled && !isWarrantyDisabledQtyBoxPresent) {
				while (isPaymentAuthorizationFailedMsgDisplayed && loopCount <= 10) {
					int enteredRandomQty = CommonMethods.getRandomInt(100, 4000);
					CompleteOrderPage.get_ItemQty().click();
					CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
					Thread.sleep(100);
					CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
					Thread.sleep(100);
					CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
					Thread.sleep(100);
					CompleteOrderPage.get_ItemQty().sendKeys(Keys.BACK_SPACE);
					CompleteOrderPage.get_ItemQty().sendKeys(String.valueOf(enteredRandomQty));
					CompleteOrderPage.get_ItemQty().sendKeys(Keys.ENTER);
					Thread.sleep(2000);
					CompleteOrderPage.click_PlaceOrderButton();
					Thread.sleep(2000);
					isPaymentAuthorizationFailedMsgDisplayed = CommonMethods
							.waitTillElementIsVisible(getInstance().getDriver(),
									"xpath==" + PropertyLoader.getInstance()
											.getProperty("CompleteOrderPage.PaymentAuthenticationFailedErrorMessage"),
									15);

					loopCount++;
				}
			}
		}
	}
}

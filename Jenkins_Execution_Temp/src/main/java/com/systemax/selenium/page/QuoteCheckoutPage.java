package com.systemax.selenium.page;

import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class QuoteCheckoutPage  extends BaseClass{
	/** The methodeName. */
	private static String methodeName = "";

	
	public static void click_StandardShippingRadioButton(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance()
				.getProperty("QuotePlacementPage.StandardShipping.ShippingOptionsList") + "[" + i + "]"
				+ PropertyLoader.getInstance()
						.getProperty("QuotePlacementPage.StandardShipping.ShippingOptions.RadioButton");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 2);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement   get_StandardShippingName(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance()
				.getProperty("QuotePlacementPage.StandardShipping.ShippingOptionsList") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.StandardShipping.ShippingOptionName");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement   get_StandardShippingPrice(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance()
				.getProperty("QuotePlacementPage.StandardShipping.ShippingOptionsList") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.StandardShipping.ShippingOptionPrice");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement   get_QuoteSummeryItemTotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemTotal")),
				methodeName);
	}

	public static WebElement   get_QuoteSummerySubtotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.SubTotal")),
				methodeName);
	}

	public static WebElement   get_QuoteSummeryItemDetails(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsText")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.ItemDetailsText")),
				methodeName);

	}

	public static WebElement   get_QuoteSummeryShipping() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Shipping")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Shipping")),
				methodeName);
	}

	public static WebElement   get_QuoteSummeryTotalbfreTax() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TotalBeforeTax"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TotalBeforeTax")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TotalBeforeTax")),
				methodeName);
	}

	public static WebElement   get_QuoteSummeryEstimatedTax() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.EstimatedTax")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.EstimatedTax")),
				methodeName);
	}

	public static WebElement   get_QuoteSummeryTotal() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Total")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.Total")),
				methodeName);
	}

	public static WebElement   get_QuoteSummeryYourSavings() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.YourSavings")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.YourSavings")),
				methodeName);
	}

	public static void click_TermsAndConditionsLink() throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TermsAndConditionsLink")));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("QuotePlacementPage.QuoteSummery.TermsAndConditionsLink")),
				methodeName);
	}
}

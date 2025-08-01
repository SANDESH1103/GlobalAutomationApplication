package com.systemax.selenium.page;

import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class PcsPage extends BaseClass {

	/** The methodeName. */
	private static String methodeName = "";

	public static void enter_PcsUsername(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsLoginpage.Login")), element, methodeName);
	}

	public static void enter_PcsPassword(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsLoginpage.Password")), element, methodeName);
	}

	public static void click_Submit() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsLoginpage.Submit")), methodeName);

	}

	public static void enter_Searchbox(String element) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PcsHomePage.Searchbox"), 10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.Searchbox")), element, methodeName);
	}

	public static void click_OrderPendingCreditApproval() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.Favourates.OrderPendingCreditApproval")),
				methodeName);

	}

	public static void enter_SearchBy(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Pcs.OrderPendingCreditApproval.SearchByTextField"),
				150);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.OrderPendingCreditApproval.SearchByTextField")),
				element, methodeName);
	}

	public static void click_OrderPendingCreditApprovalSubmit() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.OrderPendingCreditApproval.SubmitButton")),
				methodeName);

	}

	public static WebElement  get_OrderNumberElement() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Ordernumber")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Ordernumber")),
				methodeName);
	}

	public static void checkBox_OrderPendingCreditApprovalTableSelectAll() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.SelectAllCheckbox")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
	CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.SelectAllCheckbox")),
				methodeName);
	}

	public static void click_OrderPendingCreditApprovalTableSave() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Savebutton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.OrderPendingCreditApproval.Orderpendingcreditapprovaltable.Savebutton")),
				methodeName);

	}

	public static void click_ProductCatalog() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.Favourates.ProductCatalog")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.Favourates.ProductCatalog")),
				methodeName);

	}

	public static void enter_ProductCatalogSearchBy(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.SearchByTextField"), 150);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.SearchByTextField")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.SearchByTextField")), element,
				methodeName);
	}

	public static void click_ProductCatalogSubmit() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.SubmitLink")), 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.SubmitLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.SubmitLink")), methodeName);

	}

	public static void click_ReleaseDateCalenderIcon() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.ProductCatalog.CategoreySection.ReleaseDateCalendorIcon")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Pcs.ProductCatalog.CategoreySection.ReleaseDateCalendorIcon")),
						methodeName);

	}

	public static void click_ProductCatalogReleaseDateCalenderDate() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + "//font[contains(text(),'" + String.valueOf(CommonMethods.currentDate) + "')]", 20);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath("//font[contains(text(),'" + String.valueOf(CommonMethods.currentDate) + "')]"));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath("//font[contains(text(),'" + String.valueOf(CommonMethods.currentDate) + "')]"), methodeName);

	}

	public static void checkBox_WebOutOfStockItemCheckbox() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
	CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Pcs.ProductCatalog.CategoreySection.WebOutofStockItemCheckbox")),
						methodeName);
	}

	public static void click_ProductCatalogSaveButton() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.CategoreySection.SaveButton"),
				50);

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.CategoreySection.SaveButton")),
				20);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.CategoreySection.SaveButton")));
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.CategoreySection.SaveButton")),
				30);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.CategoreySection.SaveButton")),
				methodeName);

	}

	public static void click_HeaderQuoteLink() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.Header.QuoteLink"), 50);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.Header.QuoteLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.Header.QuoteLink")), methodeName);

	}

	public static void enter_QuoteSectionAccountNumber(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.EnterAccountNumberTextField"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.EnterAccountNumberTextField")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.EnterAccountNumberTextField")),
				element, methodeName);
	}

	public static void click_QuoteSectionSearchIcon() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.SearchIcon"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.SearchIcon")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.SearchIcon")), methodeName);

	}

	public static void click_QuoteSectionCreateSpecialLink() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateQuoteLink"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateQuoteLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateQuoteLink")), methodeName);

	}

	public static void enter_CreateSpecialDistributerVendorKey(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistrbuterVenderKeyTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistrbuterVenderKeyTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistrbuterVenderKeyTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialManufacturerVendorKey(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeyTf"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeyTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerVendorKeyTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialManufacturerPart(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerPartTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerPartTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ManufacturerPartTf")),
						element, methodeName);
	}

	public static void enter_CreateSpecialDistributerPart(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistributerPartTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistributerPartTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.DistributerPartTf")),
						element, methodeName);
	}

	public static void enter_CreateSpecialDescription(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.DescriptionTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.DescriptionTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.DescriptionTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialCategory(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CategoryTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CategoryTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.CategoryTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialUnitCost(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitCostTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitCostTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitCostTf")),
				element, methodeName);
	}

	// public static void enter_CreateSpecialPrice(String element) throws
	// ParseException {
	//
	// CommonMethods.waitTillElementIsVisible(driver,
	// "xpath==" +
	// PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.PriceTf"),
	// 30);
	// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.PriceTf")));
	//
	// methodeName =
	// CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
	// "_", 1);
	//
	// CommonMethods.enterText(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.PriceTf")),
	// element, methodeName);
	// }

	public static void enter_CreateSpecialWeight(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WeightTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WeightTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WeightTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialLeadTimeDays(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LeadTimeDaysTf"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LeadTimeDaysTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LeadTimeDaysTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialSpecialNote(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.SpecialNoteTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.SpecialNoteTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.SpecialNoteTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialHTSCode(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.HTSCodeTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.HTSCodeTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.HTSCodeTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialLength(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LengthTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LengthTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LengthTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialWidth(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WidthTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WidthTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WidthTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialHeight(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.HeightTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.HeightTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.HeightTf")),
				element, methodeName);
	}

	public static void enter_CreateSpecialDistributerVenderKey(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty(""), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("")), element,
				methodeName);
	}

	public static void click_CreateSpecialWebPrimeDropdown() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WebPrime"),
				10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WebPrime")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.WebPrime")),
				methodeName);

	}

	public static void click_CreateSpecialCountryDropdown() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.Country"),
				10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.Country")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.Country")),
				methodeName);

	}

	public static void click_CreateSpecialUnitOfMeasureDropdown() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitOfMeasure"),
				10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitOfMeasure")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.UnitOfMeasure")),
				methodeName);

	}

	public static void click_CreateSpecialSaveButton() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.SaveButton"),
				10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.SaveButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.SaveButton")),
				methodeName);

	}

	public static void enter_LinesQty(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.QtyTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.QtyTf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.QtyTf")),
						element, methodeName);
	}

	public static void click_LinesSources() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSources"),
						10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSources")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSources")),
				methodeName);

	}

	public static void click_LinesAddButton() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.AddButton"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.AddButton")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.LinesSection.AddButton")),
						methodeName);

	}

	public static void click_AddressInfoProgramSources() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSources"),
						10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSources")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProgramSources")),
				methodeName);

	}

	public static void click_AddressInfoProceedButton() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProceedButton"),
						50);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProceedButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.AddressInfoSection.ProceedButton")),
				methodeName);

	}

	public static void click_ShippingInfoExistingButton() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ExistingButton"),
						10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ExistingButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ExistingButton")),
				methodeName);

	}

	public static void click_ShippingInfoSelectAddress() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.SelectAddressTf"),
						10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.SelectAddressTf")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.SelectAddressTf")),
				methodeName);

	}

	public static void click_ShippingInfoNewButton() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		boolean isNewButtonSelected = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.Quote.ShippingInfo.SelectedNewButton"),
				20);
		if (!isNewButtonSelected) {
			CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By
					.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.Quote.ShippingInfo.NewButton")));
		}
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.Quote.ShippingInfo.NewButton")),
				methodeName);

	}

	public static void enter_ContactDetailsFirstName(String element) throws ParseException {

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ContactDetails.FirstName"),
						30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ContactDetails.FirstName")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ContactDetails.FirstName")),
				element, methodeName);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ContactDetails.FirstName")),
				Keys.ENTER, "");
	}

	public static void enter_ContactDetailsLastName(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ContactDetails.LastName"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ContactDetails.LastName")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ContactDetails.LastName")),
				element, methodeName);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ContactDetails.LastName")),
				Keys.ENTER, "");

	}

	public static void enter_CompanyDetailsCompanyName(String element) throws ParseException {

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.CompanyDetails.CompanyName"),
						30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.CompanyDetails.CompanyName")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.CompanyDetails.CompanyName")),
				element, methodeName);
	}

	public static void enter_ShippingAddressPhone(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Phonetf"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Phonetf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Phonetf")),
				element, methodeName);
	}

	public static void enter_ShippingAddressEmail(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Emailtf"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Emailtf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Emailtf")),
				element, methodeName);
	}

	public static void enter_BillingAddressEmail(String element) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.BillingAddress.Emailtf"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.BillingAddress.Emailtf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.BillingAddress.Emailtf")),
				element, methodeName);
	}

	public static void enter_BillingAddressPhone(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.BillingAddress.Phonetf"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.BillingAddress.Phonetf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.BillingAddress.Phonetf")),
				element, methodeName);
	}

	public static void enter_ShippingAddressStreet1(String element) throws ParseException, InterruptedException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		try {
			Thread.sleep(3000);
			String strXpath = PropertyLoader.getInstance()
					.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street1tf");
			boolean isELementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath,
					20);

			if (!isELementPresent) {
				strXpath = PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.CAStreet1tf");
			}

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), "");
			CommonMethods.enterText(getInstance().getDriver(), By.xpath(strXpath), element, methodeName);
		} catch (Exception e) {
			System.out.println("Element not present");
		}
	}

	public static void enter_ShippingAddressStreet2(String element) throws ParseException {

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street2tf"),
						10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street2tf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.Street2tf")),
				element, methodeName);
	}

	public static void enter_ShippingAddressPostalCode(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		boolean isElementPresent = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.PostalCodetf"),
						10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.PostalCodetf")));

		if (isElementPresent) {
			CommonMethods.enterText(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ShippingAddress.PostalCodetf")),
					element, methodeName);
		} else {
			System.out.println("Element not present.");
		}

	}

	public static void click_ShippingInfoProceed() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ProceedButton"),
						30);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ProceedButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.ProceedButton")),
				methodeName);

	}

	public static void click_ValidationErrorAlertOk() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ValidationErrorAlert"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ValidationErrorAlert")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ValidationErrorAlert")),
				methodeName);

	}

	public static void click_SelectAddressKeepIt() throws ParseException {
		// try {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.SelectAddressSection.KeepItbutton"),
				10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.SelectAddressSection.KeepItbutton")));
		if (isElementPresent) {
			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
					"Pcs.QuoteSection.CreateSpecialQuote.ShippingInfoSection.SelectAddressSection.KeepItbutton")),
					methodeName);
		} else {
			System.out.println("Element not present");
		}
		// } catch (Exception e) {
		// e.getStackTrace();
		// System.out.println("Element not present");
		// }
	}

	public static void click_ShippingProceed() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ProceedButton"), 600);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ProceedButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.ShippingSection.ProceedButton")),
				methodeName);

	}

	public static void click_SummeryCreateQuote() throws ParseException, InterruptedException {
		Thread.sleep(5000);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Pcs.QuoteSection.CreateSpecialQuote.SummerySection.CreateQuoteButton"),
						80);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.QuoteSection.CreateSpecialQuote.SummerySection.CreateQuoteButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Pcs.QuoteSection.CreateSpecialQuote.SummerySection.CreateQuoteButton")),
				methodeName);

	}

	public static WebElement  get_QuoteConfmtionSectionQuoteMsg() throws ParseException {

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Pcs.QuoteSection.CreateSpecialQuote.QuoteConformationSection.QuoteConformationMsg"),
						400);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.QuoteConformationSection.QuoteConformationMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Pcs.QuoteSection.CreateSpecialQuote.QuoteConformationSection.QuoteConformationMsg")),
				methodeName);
	}

	public static WebElement  get_QuoteConformationSectionQuoteNumber() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance()
				.getProperty("Pcs.QuoteSection.CreateSpecialQuote.QuoteConformationSection.QuoteNumber");

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 100);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance()
					.getProperty("Pcs.QuoteSection.CreateSpecialQuote.QuoteConformationSection.QuoteConformationMsg");

		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_GlobalLogo() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PcsHomePage.GlobalLogo"), 30);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.GlobalLogo")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.GlobalLogo")), methodeName);

	}

	public static void click_Logoff() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PcsHomePage.LogoffButton"), 30);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.LogoffButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.LogoffButton")), methodeName);

	}

	public static void click_QuoteApprovalLink() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PcsHomePage.Favourates.QuoteApproval"), 30);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.Favourates.QuoteApproval")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PcsHomePage.Favourates.QuoteApproval")),
				methodeName);

	}

	public static void enter_QuoteApprovalSearchQuote(String element) throws ParseException {

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("PcsHomePage.Favourates.QuoteApproval.QuoteApprovalSection.SearchQuotetf"),
						500);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("PcsHomePage.Favourates.QuoteApproval.QuoteApprovalSection.SearchQuotetf")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("PcsHomePage.Favourates.QuoteApproval.QuoteApprovalSection.SearchQuotetf")),
				element, methodeName);
	}

	public static void checkBox_QuoteApprovalActionsApprove() throws ParseException {
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"PcsHomePage.Favourates.QuoteApproval.QuoteApprovalSection.ActionRadioApproveButton"),
						30);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"PcsHomePage.Favourates.QuoteApproval.QuoteApprovalSection.ActionRadioApproveButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
	CommonMethods.selectCheckBoxElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"PcsHomePage.Favourates.QuoteApproval.QuoteApprovalSection.ActionRadioApproveButton")),
				methodeName);
	}

	public static void click_QuoteApprovalSave() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("PcsHomePage.Favourates.QuoteApproval.QuoteApprovalSection.SaveButton"),
						30);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("PcsHomePage.Favourates.QuoteApproval.QuoteApprovalSection.SaveButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("PcsHomePage.Favourates.QuoteApproval.QuoteApprovalSection.SaveButton")),
				methodeName);

	}

	public static void enter_QuickFind(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuickFindTf"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuickFindTf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuickFindTf")), element,
				methodeName);
	}

	public static void click_QuickFindSearchIcon() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuickFindTf")
						+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuickFindSearchIcon"),
				10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuickFindTf")
						+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuickFindSearchIcon")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuickFindTf")
						+ PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuickFindSearchIcon")),
				methodeName);

	}

	public static void click_AddOnAdd() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.AddButton"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.AddButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.AddButton")), methodeName);

	}

	public static void enter_QuoteName(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuoteName"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuoteName")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.QuoteSection.QuoteName")), element, methodeName);
	}

	public static void click_ServiceReportingToolSearch() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.ServiceReportingTool.SearchButton"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ServiceReportingTool.SearchButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ServiceReportingTool.SearchButton")),
				methodeName);

	}

	public static void enter_ServiceReportingToolSearch(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.ServiceReportingTool.SearchBox"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ServiceReportingTool.SearchBox")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ServiceReportingTool.SearchBox")), element,
				methodeName);
	}

	public static void enter_SearchAccounts(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.SearchAccountsTf"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.SearchAccountsTf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.SearchAccountsTf")), element,
				methodeName);
	}

	public static void click_SearchAccountsSearch() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.SearchAccounts.SearchIcon"),
				10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.SearchAccounts.SearchIcon")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.SearchAccounts.SearchIcon")),
				methodeName);

	}

	public static void click_SuggestedAccountDetails() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Pcs.BusinessAccount.SearchAccounts.SugguestestedAccountDetails"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Pcs.BusinessAccount.SearchAccounts.SugguestestedAccountDetails")));

		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Pcs.BusinessAccount.SearchAccounts.SugguestestedAccountDetails")),
						methodeName);

	}

	public static void click_PrimaryContactsCount() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact")), methodeName);

	}

	public static void click_PrimaryContactsEdit() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.EditBtn"), 70);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.EditBtn")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.EditBtn")),
				methodeName);

	}

	public static void enter_PrimaryContactsUserIdOrEmailId(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.UserNameTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.UserNameTf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.UserNameTf")),
				element, methodeName);
	}

	public static void enter_PrimaryContactsPassword(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.PasswordTf"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.PasswordTf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.PasswordTf")),
				element, methodeName);
	}

	public static void click_ContactsSave() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.Contacts.SaveBtn"), 10);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.Contacts.SaveBtn")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.Contacts.SaveBtn")),
				methodeName);

	}

	public static void checkBox_PrimaryContactUserName() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.UserNamecheckbox"), 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.UserNamecheckbox")));

	CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Pcs.BusinessAccount.PrimaryContact.UserNamecheckbox")),
				methodeName);
	}

	public static void enter_ProductDescription(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.ProductDescriptionTf"),
		// 40);
		CommonMethods.waitTillElementIsVisibleByFluentWait(getInstance().getDriver(),
				PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.ProductDescriptionTf"), 40, 5);
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.ProductDescriptionTf")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.ProductDescriptionTf")), "");
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.ProductDescriptionTf")), element,
				methodeName);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.SubmitLink")), Keys.TAB, "");
	}

	public static void click_ProductCatalogAttributeLink() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strAttributeLinkXpath = PropertyLoader.getInstance().getProperty("PcsHomePage.Favourates.ProductCatalog")
				+ PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.AttributeLink");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strAttributeLinkXpath, 50);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strAttributeLinkXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strAttributeLinkXpath), methodeName);

	}

	public static void checkBox_SelectedAttribute(String strTableRowXpath) throws ParseException {
		String strCheckboxXpth = strTableRowXpath
				+ PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.Attribute.Checkbox");
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strCheckboxXpth, 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strCheckboxXpth));

	CommonMethods.selectCheckBoxElement(getInstance().getDriver(), By.xpath(strCheckboxXpth), methodeName);
	}

	public static void enter_AttributeValue(String strTableRowXpath, String strText) throws ParseException {

		String strAttributeValueTfXpth = strTableRowXpath
				+ PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.Attribute.AttributeValueTf");
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisibleByFluentWait(getInstance().getDriver(), strAttributeValueTfXpth, 40, 5);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strAttributeValueTfXpth), "");
		CommonMethods.enterText(getInstance().getDriver(), By.xpath(strAttributeValueTfXpth), strText, methodeName);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.Attribute.SaveButton")), Keys.TAB,
				"");
	}

	public static void click_ProductCatalogAttributeSave() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.Attribute.SaveButton"), 50);

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.Attribute.SaveButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Pcs.ProductCatalog.Attribute.SaveButton")),
				methodeName);

	}

}

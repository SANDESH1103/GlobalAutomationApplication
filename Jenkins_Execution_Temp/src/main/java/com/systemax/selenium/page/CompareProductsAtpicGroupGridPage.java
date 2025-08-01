package com.systemax.selenium.page;

import java.text.ParseException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.ElementPresent;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

@SuppressWarnings("unused")
public class CompareProductsAtpicGroupGridPage extends BaseClass {
	
	   PLPProductListingPage pLPProductListingPage=new PLPProductListingPage();
	/** The methodeName. */
	private static String methodeName = "";
	/** The wait. */
    WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));

	public static WebElement element;

	public static WebElement shopCategoriesMouseOver() {
		Actions action = new Actions(getInstance().getDriver());
		Reporter.log("Wait for Categorries Element to appeared ");
		element = getInstance().getDriver().findElement(By.linkText(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.shopCategoriesMouseOver.linkText")));

		Reporter.log("Wait for Shop Categorries Element to appeared ");

		Reporter.log("Wait for Action class to hover ");
		action.moveToElement(element).build().perform();

		Log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");
		return element;

	}

	public static WebElement shopCategories() {
		// element = getInstance().getDriver().findElement(By.linkText("Shop Categories"));
		element = getInstance().getDriver().findElement(
				By.id(PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.shopCategories.id")));
		// action.moveToElement(element).build().perform();
		element.click();
		Log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");
		return element;

	}

	public static WebElement subCategories() {
		// This was original code

		element = getInstance().getDriver().findElement(By.cssSelector(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.subCategories.cssSelector")));

		Log.info("The sub Categories has been found");
		element.click();
		Reporter.log("The element sub categories is found ");
		return element;
	}

	public static WebElement compareCheckBox(int k) throws Throwable {
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='grid-data-compare']/tr/th[1]"));
		// While (listItemCnt)

		for (int j = 0; j < k; j++) {
			Reporter.log("Clicking on CheckBoxe=> " + j);
			// CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
			// By.xpath(".//*[@id='rowList_" + j + "']/td[1]/input"),
			// 2000);

			if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='rowList_" + j + "']/td[1]/input"))) {
				// grid-view-checkbox-32183158

				Thread.sleep(1000);

				// CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(driver,
				// By.xpath(".//*[@id='rowList_" + j + "']/td[1]/input"));

				Thread.sleep(1000);

				if (!getInstance().getDriver().findElement(By.xpath(".//*[@id='rowList_" + j + "']/td[1]/input")).isSelected())
					getInstance().getDriver().findElement(By.xpath(".//*[@id='rowList_" + j + "']/td[1]/input")).click();
			}
		}
		return element;
	}

	public static void compareCheckBox1(int k) throws Throwable {

		String strCompareItemGridList = PropertyLoader.getInstance()
				.getProperty("ProductComparePage.CompareItemGridList");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strCompareItemGridList));

		Reporter.log("Comparing Items======================> " + k);

		// if (k == 4)
		// System.out.println("listItemCount=>");

		int listItemCount = 0;
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(strCompareItemGridList))) {
			List<WebElement> collection_ItemsLists = getInstance().getDriver().findElements(By.xpath(strCompareItemGridList));
			listItemCount = collection_ItemsLists.size();
			System.out.println("listItemCount=> " + listItemCount);
			Assert.assertTrue(listItemCount > 0, "Items present");
			k++;

			for (int i = 1; i <= listItemCount; i++) {

				String xpathOfElement = strCompareItemGridList + "[" + i + "]";

				// String itemKey = driver
				// .findElement(By.xpath(
				// "//*[@class='productTileContainer']/div[" + i + "]
				// /section/div[2]/div[1]/div/a"))
				// .getText();

				String itemKey = getInstance().getDriver().findElement(By.xpath(xpathOfElement + PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.Compare.ProductComparePage.ItemKey"))).getText();

				System.out.println("i=>" + i + " itemKey=> " + itemKey);
				int j = i;

				// WebElement ele = driver.findElement(
				// By.xpath("//*[@class='productTileContainer']/div[" + i +
				// "]/div[1]/span[1]/span[1]/input"));

				WebElement ele = getInstance().getDriver().findElement(
						By.xpath("(//*[@class='productTileContainer']//*[@class='compareProduct'])[" + i + "]//input"));

				if (j < k) {

					Reporter.log(j + ". Comparing Item=> '" + itemKey);

					CommonMethods.ForciblyClickElement(getInstance().getDriver(), ele);

				} else if (j == 5) {

					Reporter.log(" ");
					// Reporter.log(j + ". Comparing Item for => '" + itemKey);
					CommonMethods.ForciblyClickElement(getInstance().getDriver(), ele);

					String strCompareErrorMsg = PLPProductListingPage.get_CompareErrorMessage().getText();
					Thread.sleep(1000);
					System.out.println("Try to compare 5 th Item Error Msg=> " + strCompareErrorMsg);
					Reporter.log("Try to compare 5 th Item Error Msg=> " + strCompareErrorMsg);
					Reporter.log(" ");
					Assert.assertTrue(strCompareErrorMsg.contains("You've selected the maximum number of items (4)"),
							"5th Item willl not be comapare ");

					break;

				} else {
					break;
				}
			}

			// if (CommonMethods.isElementPresentbyCount(driver,
			// By.xpath("//*[@id='grid']/table/tbody[4]/tr"))) {
			//
			// List<WebElement> collection_ItemsLists1 = driver
			// .findElements(By.xpath("//*[@id='grid']/table/tbody[4]/tr"));
			//
			// listItemCount = collection_ItemsLists1.size();
			// System.out.println("listItemCount=> " + listItemCount);
			//
			// Assert.assertTrue(listItemCount > 0, "PickGroup Items present");
			// k++;
			//
			// for (int j = 1; j <= listItemCount; j++) {
			// String itemKey1 =
			// driver.findElement(By.xpath("//*[@id='grid-data']/tr["
			// + j + "]"))
			// .getAttribute("data-itemkey");
			//
			// System.out.println("j=>" + j + " itemKey=> " + itemKey1);
			// int p = j;
			// if (p < k) {
			// WebElement ele = driver
			// .findElement(By.xpath("//input[contains(@id,'grid-view-checkbox-"
			// + itemKey1 + "')]"));
			//
			// CommonMethods.ForciblyClickElement(driver, ele);
			//
			// } else {
			// break;
			// }
			// }
			// }
		}
	}

	public static void click_AddToCompareLink() throws ParseException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("Plp.compare.Comparepage.YouMayAlsoLikeGrid.AddToCompareLink")), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Plp.compare.Comparepage.YouMayAlsoLikeGrid.AddToCompareLink"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Plp.compare.Comparepage.YouMayAlsoLikeGrid.AddToCompareLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.YouMayAlsoLikeGrid.AddToCompareLink")),
						methodeName);
	}

	public static void click_AddToCompare() throws ParseException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("Plp.compare.Comparepage.SugguestedItemGrid.AddToCompareButton")), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Plp.compare.Comparepage.SugguestedItemGrid.AddToCompareButton"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Plp.compare.Comparepage.SugguestedItemGrid.AddToCompareButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.SugguestedItemGrid.AddToCompareButton")),
						methodeName);
	}

	public static void click_CalculateShippingLink() throws ParseException, InterruptedException {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.CalculateShippingLink")));

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.CalculateShippingLink"),
						10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.CalculateShippingLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.CalculateShippingLink")),
				methodeName);
	}

	public static void click_GetShippingCost() throws ParseException {

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.GetShippingCostButton"),
						10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.GetShippingCostButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.GetShippingCostButton")),
				methodeName);
	}

	public static WebElement get_ShippingMethodText() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.SelectedShippingMethodText"), 50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.SelectedShippingMethodText")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.SelectedShippingMethodText")),
				methodeName);
	}

	public static void enter_Zipcode(String searchItems) throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.ZipcodeTextField"))).clear();
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.ZipcodeTextField")),
				searchItems, methodeName);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.ZipcodeTextField")),
				Keys.ENTER, "");
	}

	public static void enter_SearchSimilarItem(String searchItems) throws Throwable {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Plp.compare.Comparepage.SearchSimilarItemGrid.SearchForSimilarItemTextBox"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.SearchSimilarItemGrid.SearchForSimilarItemTextBox")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		getInstance().getDriver()
				.findElement(By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.SearchSimilarItemGrid.SearchForSimilarItemTextBox")))
				.clear();
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.SearchSimilarItemGrid.SearchForSimilarItemTextBox")),
				searchItems, methodeName);
	}

	public static void VerifyContent() throws InterruptedException {
		boolean correct = true;
		for (int j = 2; j < 75; j += 2) {
			Thread.sleep(2000);

			// int intAllIndividualBrands = lstAllIndividualBrands.size();

			for (int k = 1; k < 2; k++) {
				Thread.sleep(500);
				String first = FirstColumn(j, k).getText();
				String second = SecondColumn(j, k + 1).getText();
				if (!FirstColumn(j, k).getAttribute("style").isEmpty()
						&& SecondColumn(j, k).getAttribute("style").isEmpty()) {
					correct = false;
					System.out.println(
							"Background color of FirstColumn =>" + FirstColumn(j, k).getAttribute("style").isEmpty()
									+ " Background color of SecondColumn => "
									+ SecondColumn(j, k).getAttribute("style").isEmpty());
				} else {
					correct = true;
				}
				// System.out.println("value of j =>" + j + " value of k => " +
				// k + " first=> " + first + " second=> "
				// + second + first.compareToIgnoreCase(second));
			}
		}
		if (correct == true) {
			Reporter.log(" CompareCheckTwoThreeFourItems pass");
			System.out.println(" CompareCheckTwoThreeFourItems pass");
		} else {
			Reporter.log(" CompareCheckTwoThreeFourItems fail");
			System.out.println(" CompareCheckTwoThreeFourItems fail");
		}
	}

	public static WebElement FirstColumn(int j, int k) {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(),
				".//*[@id='picGroupCompare_pop']/div/div[2]/div/div[3]/div[" + j + "]/div[" + k + "]");
		element = getInstance().getDriver().findElement(
				By.xpath(".//*[@id='picGroupCompare_pop']/div/div[2]/div/div[3]/div[" + j + "]/div[" + k + "]"));

		return element;
	}

	public static WebElement SecondColumn(int j, int k) {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(),
				".//*[@id='picGroupCompare_pop']/div/div[2]/div/div[3]/div[" + j + "]/div[" + k + "]");
		element = getInstance().getDriver().findElement(
				By.xpath(".//*[@id='picGroupCompare_pop']/div/div[2]/div/div[3]/div[" + j + "]/div[" + k + "]"));

		return element;
	}

	public static WebElement compareBtn() throws Throwable {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='compare-items-button']");
		element = getInstance().getDriver().findElement(
				By.xpath(PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.compareBtn.xpath")));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Reporter.log("The Compare Btn clicked");
		return element;
	}

	public static WebElement compareBackToProductLink() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.compareBackToProductLink.xpath")));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement highDifferencesBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.highDifferencesBtn.xpath")));
		Log.info("The high differences button has been found");
		Reporter.log("The highlight differences button is found ");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement CloseBtn() {
		element = getInstance().getDriver().findElement(
				By.xpath(PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.CloseBtn.xpath")));
		Log.info("The Closes button has been found");
		// element.click();
		Reporter.log("The Close button is found ");
		return element;
	}

	public static boolean VerifyClearFilterLinkExist() {
		return CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.VerifyClearFilterLinkExist.xpath")));
	}

	public static WebElement clearFilterLink() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.clearFilterLink.xpath")));
		Log.info("The Clear Filter Link has been found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement SingleItemPopupCloseBtn() {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.SingleItemPopupCloseBtn.xpath")));
		Log.info("The Closes button on PopUp has been found");
		// element.click();
		Reporter.log("The Close button on PopUp is found ");
		return element;
	}

	public static WebElement SingleItemPopupMessage() {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.SingleItemPopupMessage.xpath")));
		Log.info("The Message on PopUp  has been found");
		// element.click();
		Reporter.log("The message on PopUp is found ");
		return element;
	}

	public static WebElement FiveItemsPopupCloseBtn() {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.FiveItemsPopupCloseBtn.xpath")));
		Log.info("The Closes button on PopUp  has been found");
		// element.click();
		Reporter.log("The Close button on PopUp is found ");
		return element;
	}

	public static WebElement FiveItemsPopupMessage() {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.FiveItemsPopupMessage.xpath")));
		Log.info("The Message on PopUp  has been found");
		Reporter.log("The message on PopUp is found ");
		return element;
	}

	public static WebElement prtinComparisonBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.prtinComparisonBtn.xpath")));
		Log.info("The Print Comparison button has been found");
		Reporter.log("The Print Comparison button has been found ");

		// CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
		// By.xpath("//*[@id='compare-page-body']/div[4]/a"));
		// TimeUnit.SECONDS.sleep(1);
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);

		return element;
	}

	public static WebElement VerifyHtmlBody() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.VerifyHtmlBody.xpath")));
		Log.info("The Print Page Body has been found");
		// element.click();
		Reporter.log("The Print Page Body is found ");
		return element;
	}

	public static void VerifyPrintDialogExist() {
		try {
			Actions action = new Actions(getInstance().getDriver());
			Reporter.log("Wait for Print Dialog to be appeared ");

			ArrayList<String> tabs2 = new ArrayList<String>(getInstance().getDriver().getWindowHandles());
			getInstance().getDriver().switchTo().window(tabs2.get(1));
			getInstance().getDriver().switchTo().window(tabs2.get(1));
			Thread.sleep(2000);
			// Utils.takeScreenshot(driver,
			// "VerifyCompareProductsPrintFunctionality");

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static WebElement emailComparisonBtn() throws Throwable {

		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.emailComparisonBtn.xpath")));
		Log.info("The emailComparison button has been found");
		Reporter.log("The emailComparison button is found ");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);

		return element;
	}

	public static WebElement recipientName() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.verifyRecipientName.xpath")));
		Log.info("The recipientName TextBox has been found");
		Reporter.log("The recipientName TextBox is found ");
		return element;
	}

	public static WebElement recipientEmailID() {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.verifyRecipientEmailID.xpath")));
		Log.info("The recipientEmailID TextBox has been found");
		Reporter.log("The recipientEmailID TextBox is found ");
		return element;
	}

	public static WebElement senderName() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.verifySenderName.xpath")));
		Log.info("The senderName TextBox has been found");
		Reporter.log("The senderName TextBox is found ");
		return element;
	}

	public static WebElement senderEmailID() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.verifySenderEmailID.xpath")));
		Log.info("The senderEmailID TextBox has been found");
		Reporter.log("The senderEmailID TextBox is found ");
		return element;
	}

	public static WebElement emailSubmitBtn() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.emailSubmitBtn.xpath")));
		Log.info("The emailSubmitBtn TextBox has been found");
		Reporter.log("The emailSubmitBtn TextBox is found ");
		return element;
	}

	public static WebElement verifyRecipientName() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.verifyRecipientName.xpath")));
		Log.info("The sentRecipientName Text has been found");
		// element.click();
		Reporter.log("The sentRecipientName Text is found ");
		return element;
	}

	public static WebElement verifyRecipientEmailID() {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.verifyRecipientEmailID.xpath")));
		Log.info("The sentRecipientEmailID Text has been found");
		// element.click();
		Reporter.log("The sentRecipientEmailID Text is found ");
		return element;
	}

	public static WebElement verifySenderName() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.verifySenderName.xpath")));
		Log.info("The verifysenderName Text has been found");
		// element.click();
		Reporter.log("The verifysenderName Text is found ");
		return element;
	}

	public static WebElement verifySenderEmailID() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.verifySenderEmailID.xpath")));
		Log.info("The verifysenderEmailID Text has been found");
		// element.click();
		Reporter.log("The verifysenderEmailID Text is found ");
		return element;
	}

	public static WebElement sendEmailContinueBtn() {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("PicGroupGridCompareFiveProducts.sendEmailContinueBtn.xpath")));
		Log.info("The emailSubmitBtn TextBox has been found");
		// element.click();
		Reporter.log("The emailSubmitBtn TextBox is found ");
		return element;
	}

	public static WebElement emailCloseBtn() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("PicGroupGridCompareFiveProducts.emailCloseBtn.xpath")));
		Log.info("The emailSubmitBtn TextBox has been found");
		// element.click();
		Reporter.log("The emailSubmitBtn TextBox is found ");
		return element;
	}

	public static void hover_EstShippingToolTipIcon() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltipIcon")));

		CommonMethods.hoverElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltipIcon")),
				methodeName);
	}

	public static WebElement get_ProductName(int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.compare.ProductComparePage.CompareItemGrid")
				+ "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.Compare.ProductComparePage.ItemName"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.compare.ProductComparePage.CompareItemGrid") + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.Compare.ProductComparePage.ItemName")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.compare.ProductComparePage.CompareItemGrid") + "[" + i
								+ "]"
								+ PropertyLoader.getInstance()
										.getProperty("ProductDetailsPage.Compare.ProductComparePage.ItemName")),
						methodeName);
	}

	public static WebElement get_ProductPrice(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.compare.ProductComparePage.CompareItemGrid")
				+ "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.Compare.ProductComparePage.ItemPrice"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.compare.ProductComparePage.CompareItemGrid") + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.Compare.ProductComparePage.ItemPrice")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.compare.ProductComparePage.CompareItemGrid") + "[" + i
								+ "]"
								+ PropertyLoader.getInstance()
										.getProperty("ProductDetailsPage.Compare.ProductComparePage.ItemPrice")),
						methodeName);
	}

	public static WebElement get_CompareProductKey(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance()
				.getProperty("ProductDetailsPage.compare.ProductComparePage.CompareItemGrid") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.Compare.ProductComparePage.ItemKey");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_CompareProductHeartIcon(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid") + "[" + i
				+ "]" + PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.AlreadyAddedToListIcon");
		boolean isProductAlreadyAddedToWishList = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath, 1);
		if (!isProductAlreadyAddedToWishList)
			strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid") + "[" + i
					+ "]" + PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.HeartIcon");
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_CompareProductCreateListLink(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid") + "[" + i
				+ "]" + PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.HeartIcon.CreateListLink");
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_CompareProductCreateListSave(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid") + "[" + i
				+ "]"
				+ PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.HeartIcon.CreateList.SaveButton");
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void enter_CompareProductShoppingListName(String searchItems, int i) throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid") + "[" + i
				+ "]" + PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.HeartIcon.CreateListEnterListNameTf");
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		CommonMethods.enterText(getInstance().getDriver(), By.xpath(strXpath), searchItems, methodeName);

	}

	public static void click_CompareProductPrint() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.ComparisonSheet.Print");

		boolean isCompareSheetOptionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath, 1);
		if (!isCompareSheetOptionPresent) {
			strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.Print");
		}
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void click_CompareProductComparisionSheet() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.ComparisonSheet");
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void click_CompareProductShare() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.Share");
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void click_CompareProductEmailComparision() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.Share.EmailComparison");
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(strXpath), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void click_CancelButton() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.CancelButtonXpath")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.CancelButtonXpath")),
				methodeName);

	}

	public static void click_CrossIcon() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.CancelIconXpath")),
						methodeName);
	}

	public static void enter_SenderName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.SenderNameTfXpath")),
				element, methodeName);
	}

	public static void enter_SenderEmailId(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.SenderEmailTfXpath")),
				element, methodeName);
	}

	public static void enter_RecipientsName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.RecipientsNameTfXpath")),
				element, methodeName);
	}

	public static void enter_RecipientsEmail(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison..RecipientsEmailTfXpath")),
				element, methodeName);
	}

	public static void enter_Message(String element) throws InterruptedException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Thread.sleep(1000);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.MessageTextfieldXpath")),
				element, methodeName);
	}

	public static WebElement get_SenderNameElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.SenderNameTfXpath")),
				methodeName);
	}

	public static WebElement get_SenderEmailElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.SenderEmailTfXpath")),
				methodeName);
	}

	public static WebElement get_RecipientNameElement() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.RecipientsNameTfXpath")),
				methodeName);
	}

	public static WebElement get_RecipientEmailElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison..RecipientsEmailTfXpath")),
				methodeName);
	}

	public static WebElement get_ErrorMsgElement() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.ErrorMsgXpath")));

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.ErrorMsgXpath")),
						methodeName);
	}

	public static void click_SendEmailButton() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.waitTillElementClickable(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.SendEmailButtonXpath")),
						15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.SendEmailButtonXpath")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.SendEmailButtonXpath")),
				methodeName);

	}

	public static WebElement get_MailSendConformationMsgElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.ShareTab.EmailComparison.mailSendConformationmsgXpath")),
				methodeName);
	}

	public static WebElement get_CompareProductStickyHeaderProductName(int i) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeader.ProductGrid")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeader.ProductName")),
				methodeName);
	}

	public static WebElement get_CompareProductStickyHeaderProductPrice(int i) {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeader.ProductGrid")
								+ "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("Plp.compare.Comparepage.StickyHeader.ProductPrice")),
				methodeName);
	}

	public static void click_CompareProductStickyHeaderProductAdd(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeader.ProductGrid")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.StickyHeader.Product.AddButton")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeader.ProductGrid")
								+ "[" + i + "]"
								+ PropertyLoader.getInstance()
										.getProperty("Plp.compare.Comparepage.StickyHeader.Product.AddButton")),
				methodeName);

	}

	public static WebElement get_StickyHeaderQtyField(int i) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeader.ProductGrid")
				+ "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeader.ProductQtyFieldBox");

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 1);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeader.ProductGrid")
					+ "[" + i + "]" + PropertyLoader.getInstance()
							.getProperty("Plp.compare.Comparepage.StickyHeader.ProductQtyFieldtextBox");
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

}

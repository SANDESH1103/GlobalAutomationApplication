package com.systemax.selenium.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.ElementPresent;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class SearchResultScreenPage extends BaseClass {

	private static WebElement element;

	public static WebElement   searchCriteriaTextBox() {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='search-input']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-input']"));
		return element;
	}

	public static WebElement   SearchBtn() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='search-btn']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-btn']"));

		return element;
	}

	public static WebElement   clickSpecificCat(int i) {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='midsec']/div[4]/div[" + i + "]/div[1]/a");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div[4]/div[" + i + "]/div[1]/a"));

		return element;
	}

	// public static WebElement   forCompareItemNo(int j) {
	// ElementPresent.ElementPresentCheck(getInstance().getDriver(),
	// "//*[@class='grid']/ul/li[" + j + "]/div[1]/div[2]/a");
	// element = driver.findElement(By.xpath("//*[@class='grid']/ul/li["
	// + j + "]/div[1]/div[2]/a"));
	// return element;
	// }

	public static WebElement   forCompareItemNo(int j) {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='grid']//*[@count='" + j + "']/div[2]/a");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='grid']//*[@count='" + j + "']/div[2]/a"));
		return element;
	}

	public static WebElement   forCompareItemNoonPopup1(int j) {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(),
				"//*[@id='productCompare_pop']/div/div[2]/div/div[" + j + "]/a[2]/img");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='productCompare_pop']/div/div[2]/div/div[" + j + "]/a[2]/img"));
		return element;
	}

	public static WebElement   forCompareItemNoonPopup(int j) {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='compare-products-frm']/div[" + j + "]/input");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='compare-products-frm']/div[" + j + "]/input"));
		return element;
	}

	public static WebElement   forCheckBoxToCompare(String k) throws Throwable {
		// CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
		// By.xpath("//*[@id='search-compare-" + k + "']"));
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='search-compare-" + k + "']"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-compare-" + k + "']"));

		return element;
	}

	public static WebElement   forCheckBoxToCompareForClick(String k) throws Throwable {

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='search-compare-" + k + "']"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-compare-" + k + "']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement   searchElement(int k) {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='grid']//*[@count='" + k + "']/div[2]/a"); // *[@id="grid"]//*[@count="1"]/div[2]/a
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='grid']//*[@count='" + k + "']/div[2]/a"));
		return element;
	}

	public static WebElement   addToCartBtn() throws Throwable {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='add-cart-main']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-cart-main']"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);

		return element;
	}

	public static WebElement   checkOutBtn() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='sticky-section']/section[2]/a");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='sticky-section']/section[2]/a"));
		return element;
	}

	public static WebElement   completeOrderBtn() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@class='complete-btn']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='complete-btn']"));
		return element;
	}

	public static WebElement   OrderConfimationMessage() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='checkout-complete-body']/section[1]/h4/span");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='checkout-complete-body']/section[1]/h4/span"));
		return element;
	}

	public static WebElement   itemList() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='add-to-list']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-to-list']"));
		return element;
	}

	public static WebElement   forImageItemLoaded(String strItemKey) {
		// String s = "//*[@id='slot-" + strItemKey + "']/div/p[1]";
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='slot-" + strItemKey + "']/div/p[1]"); // *[@id="slot-30038293"]/div/p[1]
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='slot-" + strItemKey + "']/div/p[1]"));

		return element;
	}

	public static WebElement   clickCompare() throws Throwable {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='compare-items-button']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='compare-items-button']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement   clearAll() throws Throwable {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='clear-all']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='clear-all']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement   getNameAfterCompare(int l) {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='productCompare_pop']/div/div[2]/div/div[" + l + "]/a[1]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='productCompare_pop']/div/div[2]/div/div[" + l + "]/a[1]"));

		return element;
	}

	public static WebElement   compareBackToProductLink() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='back-btn']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='back-btn']"));
		return element;
	}

	public static WebElement   letTheRepHelpYouImage() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='leftnav']/div[4]/a/img");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='leftnav']/div[4]/a/img"));
		return element;
	}

	public static WebElement   letTheRepHelpYouName() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='en-pt']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='en-pt']"));
		return element;
	}

	public static WebElement   letTheRepHelpYouEmail() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='ee-pt']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='ee-pt']"));
		return element;
	}

	public static WebElement   letTheRepHelpYouQues() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='eq-pt']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='eq-pt']"));
		return element;
	}

	public static WebElement   letTheRepHelpYouSalaesandProduct() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='chatForm']/div/div[3]/div/div/input[1]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='chatForm']/div/div[3]/div/div/input[1]"));
		return element;
	}

	public static WebElement   letTheRepHelpYouAfterOrder() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='chatForm']/div/div[3]/div/div/input[2]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='chatForm']/div/div[3]/div/div/input[2]"));
		return element;
	}

	public static WebElement   SingleItemPopupCloseBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='productCompare_pop']/div/div[1]/a")); // *[@id="productCompare_pop"]/div/div[1]/a
		Log.info("The Closes button on PopUp  has been found");
		// element.click();
		Reporter.log("The Close button on PopUp is found ");
		return element;
	}

	public static WebElement   SingleItemPopupMessage() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='compare-products-frm']/div[1]/p"));
		Log.info("The Message on PopUp  has been found");
		// element.click();
		Reporter.log("The message on PopUp is found :");
		return element;
	}

	public static WebElement   FiveItemsPopupCloseBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='bb_pop']/div[1]/a"));
		Log.info("The Closes button on PopUp  has been found");
		// element.click();
		Reporter.log("The Close button on PopUp is found ");
		return element;
	}

	public static WebElement   FiveItemsPopupMessage() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='message-container']/div/span[2]"));
		Log.info("The Message on PopUp  has been found");
		Reporter.log("The message on PopUp is found ");
		return element;
	}

	public static WebElement   forLeftPanel() {
		element = getInstance().getDriver().findElement(By.cssSelector("div.lft-panel > a"));
		Log.info("The LeftPanel has been found");
		// element.click();
		Reporter.log("The The LeftPanel is found ");
		return element;
	}

	public static boolean isLeftPaneExist() {

		// return CommonMethods.isElementPresent(driver,
		// By.cssSelector("div.lft-panel > a"));
		return CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.cssSelector("div.lft-panel > a"));
	}
	// public static void CloseTheActiveWindow() {
	// getInstance().getDriver().switchTo().activeElement().sendKeys(Keys.chord(Keys.ALT));
	// driver.switchTo().activeElement().sendKeys(Keys.chord(Keys.F4));
	//
	// // driver.switchTo().activeElement().sendKeys(Keys.chord(value)
	// }

}

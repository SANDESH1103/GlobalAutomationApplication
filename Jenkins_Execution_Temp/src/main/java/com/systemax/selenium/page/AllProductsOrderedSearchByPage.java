package com.systemax.selenium.page;

import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class AllProductsOrderedSearchByPage  extends BaseClass{

	
	/** The element. */
	private static WebElement element;

	public static WebElement allProductsOrderedLnk() throws InterruptedException {
		Reporter.log("Verifying allProductsOrdered  Link");
		element = getInstance().getDriver().findElement(By.linkText("All Products Ordered"));
		// element =
		// driver.findElement(By.xpath(".//*[@id='actnav']/nav[2]/ul/li[3]/a"));
		Reporter.log("allProductsOrdered Link Found");
		Log.info("The all products ordered button is found");
		Thread.sleep(1000);
		return element;

	}

	// public static WebElement allProductsOrderedSearchByKeywordDropDown(int
	// searchBy) {
	// Select searchDropDownValue = new Select(
	// driver.findElement(By.xpath(".//*[@id='actinfo_orders']/form/div/div[3]/select[1]")));
	// searchDropDownValue.selectByIndex(searchBy);
	//
	// Log.info("The all products ordered SearchByKeyword drop down is found");
	//
	// return element;
	//
	// }

	/**
	 * Order history link search order.
	 *
	 * @return the web element
	 * @throws Throwable
	 *             the exception
	 */
	public static WebElement AllProductsOrderHistoryLinkSearchOrder() throws Throwable {
		element = null;

		try {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='products']/table/tbody/tr[1]/td[2]/a"));
			Log.info("Search button is found on order history page.");
		} catch (Throwable e) {
			Log.error("Search link is not found on order history page.");
			throw (e);
		}
		return element;
	}

	public static WebElement AllProductsOrderHistoryLinkSearchOrders() throws Throwable {
		element = null;

		try {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='products']/table/tbody/tr[1]/td[6]/a"));
			Log.info("Search button is found on order history page.");
		} catch (Throwable e) {
			Log.error("Search link is not found on order history page.");
			throw (e);
		}
		return element;
	}

	public static WebElement AllProductsOrderHistoryFirstOrder() throws Throwable {
		element = null;

		try {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[1]/a"));
			Log.info("Search button is found on order history page.");
		} catch (Throwable e) {
			Log.error("Search link is not found on order history page.");
			throw (e);
		}
		return element;
	}

	public boolean isFirstSearchDataDisplayed() {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.xpath("//*[@id='products']/table/tbody/tr[1]/td[2]/a"));
	}

	public static WebElement isMyOrders() {
		element = getInstance().getDriver().findElement(By.xpath("//input[@type='radio'and@name='searchScope' and@value='myOrders']")); // *[@id="searchScopeMyOrders"]
		Log.info("The MyOrders Radio btn is found");
		return element;

	}

	public static WebElement isCompanyOrders() {
		element = getInstance().getDriver()
				.findElement(By.xpath("//input[@type='radio'and@name='searchScope' and@value='companyOrders']"));
		Log.info("The  CompanyOrders Radio btn is found");
		return element;

	}

	public static WebElement allProductsOrderedSearchByKeywordDropDown(int searchByValue) throws Throwable {
		// try {

		// int searchByValueCast = Integer.parseInt(searchByValue);
		Select sel = new Select(getInstance().getDriver().findElement(By.xpath("//*[@id='actinfo_orders']/form/div/div[3]/select[1]")));
		new Select(getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/form/div/div[3]/select[1]")))
				.selectByIndex(searchByValue);

		List<WebElement> SearchValue = sel.getOptions();

		// int i = 0;
		// while (i == SearchValue.size()) {
		// System.out.println("The drop down values in the search by Value are:"
		// + SearchValue.get(i).getText());
		// Reporter.log("The drop down values in the search by Value are:" +
		// SearchValue.get(i).getText());
		//
		// }

		System.out.println("The drop down value in the 'Search By' is: " + searchByValue + "  "
				+ SearchValue.get(searchByValue).getText());
		Reporter.log("The drop down value in the 'Search By' is: " + searchByValue + "  "
				+ SearchValue.get(searchByValue).getText());
		return element;
	}

	// public static WebElement allProductsOrderedSearchByValueTxtBox() {
	//
	// element =
	// driver.findElement(By.xpath(".//*[@id='orderHistorySearchValue']"));
	//
	// Log.info("The all products ordered searchBy value txtbox is found");
	//
	// return element;
	//
	// }

	/**
	 * Order history link search value.
	 *
	 * @return the web element
	 * @throws Throwable
	 *             the exception
	 */
	public static WebElement allProductsOrderedSearchByValue() throws Throwable {
		element = null;
		try {
			if (CommonMethods.isElementHasAttributeValue(getInstance().getDriver(), By.xpath(".//*[@id='orderHistorySearchStatusValue']"),
					"style", "display: none;")) {
				element = getInstance().getDriver().findElement(By.xpath(".//*[@id='orderHistorySearchValue']"));
			} else {
				element = getInstance().getDriver().findElement(By.xpath(".//*[@id='orderHistorySearchStatusValue']"));
			}

			Log.info("Search By value is found on All Product order history page.");

		} catch (Throwable e) {
			Log.error("Search By value is not found on All Product order history page.");
			throw (e);
		}
		return element;
	}

	public static WebElement AccountsToolsBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'menu')]/ul/li[3]/a"));
		// element.click();
		Log.info("The update Btn is found");
		return element;
	}

	public static WebElement allProductsOrderedSearchBtn() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='actinfo_orders']/form/div/input"))) { // *[@id="actinfo_orders"]/div[2]/table/tbody/tr[1]/td[1]/a

			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/form/div/input"));
		}

		Log.info("The all products ordered search btn is found");

		return element;

	}

	public static WebElement addProductsOrdersToCartBtn() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='addProductsOrdersToCart']"))) {

			element = getInstance().getDriver().findElement(By.xpath("//*[@id='addProductsOrdersToCart']"));
		}

		Log.info("TheaddProductsOrdersToCart btn is found");

		return element;

	}

	public static WebElement addProductsOrdersSelletAllLink() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='products']/table/thead/tr/td[7]/a"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='products']/table/thead/tr/td[7]/a"));
		}
		Log.info("TheaddProductsOrdersToCart btn is found");

		return element;
	}

	public static WebElement shoppingCartHeaderText() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='shopcart']/div[1]"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='shopcart']/div[1]"));
		}
		Log.info("shoppingCartHeaderText btn is found");

		return element;
	}

	public static WebElement allProductsOrderedAmtLink() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(".//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[3]"))) {

			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[3]"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[1]/a"));
		}

		Log.info("The all products ordered search btn is found");

		return element;

	}

	public static WebElement allProductsOrderedStatusLink() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("// *[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[4]"))) {

			element = getInstance().getDriver().findElement(By.xpath(".// *[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[4]"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[1]/a"));
		}

		Log.info("The all products ordered search btn is found");

		return element;

	}

	public static WebElement OrderNoAtResult() {

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/ul/li[2]"));
		Log.info("The view account activity order number value is found");

		return element;
	}

	public static WebElement ItemNo() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='summary_confirm']/table/tbody/tr/td[2]"));
		Log.info("The ItemNo is found");

		return element;
	}

	public static WebElement OrderAmtAtResult() throws Throwable {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='totals']//*[@class='order_total']/p/span"));

		Log.info("The view account activity order number value is found");

		return element;
	}

	public static WebElement OrderStatusAtResult() {

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/ul/li[4]"));
		Log.info("The view account activity order number value is found");

		return element;
	}

	public static WebElement allProductsOrderedStartDate() {

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='from']"));

		Log.info("The all products ordered start date is found");

		return element;

	}

	public static WebElement pageNo() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='actinfo_orders']/div[2]/div[2]/div[2]/div/span/a[1]"));
		Log.info("The view account activity order number value is found");

		return element;
	}

	public static WebElement allProductsOrderedEndDate() {

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='to']"));

		Log.info("The all products ordered end date is found");

		return element;

	}

	public static WebElement allProductsOrderedSearchByStartDateVaule() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='ui-datepicker-div']/table/tbody/tr[1]/td[7]/a"));
		Log.info("The Search by start date value is found");
		return element;

	}

	public static WebElement allProductsOrderedSearchByEndDateValue() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='ui-datepicker-div']/table/tbody/tr[2]/td[3]/a"));
		Log.info("The Search by end date Value is found");
		return element;

	}

	public static  void SelectEndDate(String strDate) {
		try {
			CommonMethods.SelectCalenderDateByLocator(getInstance().getDriver(), By.xpath(".//*[@id='to']"), strDate);

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static  void SelectStartDate(String strDate) {
		try {
			CommonMethods.SelectCalenderDateByLocator(getInstance().getDriver(), By.xpath(".//*[@id='from']"), strDate);

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static  void selectDate(By locator) throws InterruptedException {
		String today = getCurrentDay(); // function
		getInstance().getDriver().findElement(locator).click();
		Thread.sleep(5000);
		WebElement dateWidgetForm = getInstance().getDriver().findElement(locator);
		java.util.List<WebElement> columns = dateWidgetForm.findElements(By.tagName("td"));

		for (WebElement cell : columns) {
			String z = cell.getAttribute("class").toString();
			if (z.equalsIgnoreCase("day")) {
				if (cell.getText().equals(today)) {
					cell.click();
					break;
				}
			}
		}
	}

	private static String getCurrentDay() {
		Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
		// Get Current Day as a number
		int todayInt = calendar.get(Calendar.DAY_OF_MONTH);
		System.out.println("Today Int: " + todayInt + "\n");

		// Integer to String Conversion
		String todayStr = Integer.toString(todayInt);
		return todayStr;
	}

	public static WebElement OrderHistoryLink() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actnav']/nav[2]/ul/li[1]/a"));
		Log.info("Order history link is found on order history page.");
		return element;
	}

	public static WebElement FirstOrderNumber() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[1]/a"));
		Log.info("Order history link is found on order history page.");
		return element;
	}
}

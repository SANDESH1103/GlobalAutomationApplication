package com.systemax.selenium.page;

import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.ElementPresent;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

// TODO: Auto-generated Javadoc
/**
 * The Class OrderHistorySearchPage.
 */
public class OrderHistorySearchPage extends BaseClass  {
	
	/** The element. */
	private static WebElement element;

	static int targetDay = 0, targetMonth = 0;

	static String strTargetMonth, strShortMonthOfTargetDate, strMMMYEAR = "";
	static int targetYear = 0;
	static String inputTargetYear = null;
	static int currenttDate = 0, currenttMonth = 0, currenttYear = 0;
	static int jumMonthBy = 0;
	static int montfromYear = 0;
	static boolean increment = false;

	/** The accept next alert. */
	private boolean acceptNextAlert = true;

	/**
	 * The Constructor.
	 *
	 * @param driver
	 *            the driver
	 */

	/** The methodeName. */
	private static String methodeName = "";
	// static Actions action = new Actions(driver);

//	public OrderHistorySearchPage(WebDriver driver) {
//		super(driver);
//	}
	  // CommonMethods CommonMethods=new CommonMethods(driver);
	   
	   //CommonMethods CommonMethods=new CommonMethods();
	public static WebElement AccountANDListTab() {
		element = getInstance().getDriver().findElement(
				By.xpath(PropertyLoader.getInstance().getProperty("VerifyLogin_Val_ValAtHeader.AccountTools.xpath")));
		Log.info("Account & ListTabis found ");
		return element;
	}

	public static WebElement TrackOrder() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='track no-menu']/a"));
		Log.info("Account & ListTabis found ");
		return element;
	}

	public static WebElement trackOrderFirstOrder() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='order-number']/span"));
		Log.info("trackOrder FirstOrder found ");
		return element;
	}

	public static WebElement trackOrderOrderNo() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='quote-info']/div[2]/p[2]"));
		Log.info("TrackOrder Found ");
		return element;
	}

	public static WebElement ODBackToOrderHistory() {
		element = getInstance().getDriver().findElement(By.linkText("Back to Order History"));
		Log.info("Back to Order History Link found ");
		return element;
	}

	public static WebElement orderMgmtTileLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-mgmt']"));
		Log.info("Order Mgmt Button found ");
		return element;
	}

	public static WebElement viewOrderHistoryLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-mgmt-body']/div[1]/nav/ul/li[1]/p"));
		Log.info("viewOrder History Link found ");
		return element;
	}

	public static WebElement orderHistoryViewBtn(int k) throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='listings']/ul[" + k + "]/li[6]/button"));
		Log.info("viewOrder History Link found ");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement RecentOrderViewOrderHistoryLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-mgmt-body']/div[1]/nav/ul/li[1]/a"));
		Log.info("viewOrder History Link found ");
		return element;
	}

	public static WebElement allProductsOrderedLink() {
		element = getInstance().getDriver().findElement(By.linkText("All Products Ordered"));
		Log.info("viewOrder History Link found ");
		return element;
	}

	public static WebElement returnLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-mgmt-body']/div[1]/nav/ul/li[5]/a"));
		Log.info("Return Link found ");
		return element;
	}

	public static WebElement myShoppingListsLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='feature-mgmt-body']/div[1]/nav/ul/li[1]/p"));
		Log.info("My Shopping Lists Link found ");
		return element;
	}

	public static WebElement myProductRatingsLink() {
		element = getInstance().getDriver().findElement(By.linkText("My Product Ratings"));
		Log.info("myProductRatings Link found ");
		return element;
	}

	public static WebElement retrieveQuoteLink() {
		element = getInstance().getDriver().findElement(By.linkText("Retrieve Quote"));
		Log.info("Retrieve Quote Link found ");
		return element;
	}

	public static WebElement manageYourEemailPreferencesLink() {
		element = getInstance().getDriver().findElement(By.linkText("Manage your email preferences"));
		Log.info("Manage your email preferences Link found ");
		return element;
	}

	public static WebElement Cal_MainControl() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='report-range']"));
		Log.info("Order Mgmt Calender control found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement Cal_Today() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@data-range-key='Today']"));
		Log.info("Today option found");
		return element;
	}

	public static WebElement Cal_Yesterday() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@data-range-key='Yesterday']"));
		Log.info("Yesterday option found");
		return element;
	}

	public static WebElement Cal_Last7Days() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@data-range-key='Last 7 Days']"));
		Log.info("Last 7 Days option found");
		return element;
	}

	public static WebElement Cal_Last30Days() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@data-range-key='Last 30 Days']"));
		Log.info("Last 30 Days option found");
		return element;
	}

	public static WebElement Cal_ThisMonth() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@data-range-key='This Month']"));
		Log.info("This Month option found");
		return element;
	}

	public static WebElement Cal_LastMonth() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@data-range-key='Last Month']"));
		Log.info("Last Month option found");
		return element;
	}

	public static WebElement Cal_CustomeRange() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@data-range-key='Custom Range']"));
		Log.info("Order Mgmt Calender control found");
		return element;
	}

	public static WebElement Cal_SelStartDate() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='date-start']"));
		Log.info("Selected Start Dateis found");
		return element;
	}

	public static WebElement Cal_SelEndDate() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='date-end']"));
		Log.info("Selected End Date is found");
		return element;
	}

	public static WebElement Cal_DatePicker() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'daterangepicker')]"));
		Log.info("  Calender DatePicker control found");
		return element;
	}

	public static WebElement Cal_CancelBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//button[contains(@class,'cancelBtn btn btn-sm btn-default')]"));
		Log.info("Order Mgmt Calender Cancel Button found");
		return element;
	}

	public static WebElement Cal_ApplyBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//button[contains(@class,'applyBtn btn btn-sm btn-primary')]"));
		Log.info("Order Mgmt Calender Apply Button found");
		return element;
	}

	public static WebElement Cal_PrevArrow() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'prev available')]"));
		Log.info("Order Mgmt Calender Prev Arrow link found ");
		return element;
	}

	public static WebElement Cal_NextArrow() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='next available']"));
		Log.info("Order Mgmt Calender Next Arrow link found ");
		return element;
	}

	public static WebElement Cal_StartMonth() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='drp-calendar left'] //*[ @class='month']"));
		Log.info("Order Mgmt Calender Start Month found");
		return element;
	}

	public static WebElement Cal_EndMonth() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='drp-calendar right'] //*[ @class='month']"));
		Log.info("Order Mgmt Calender End Month found");
		return element;
	}

	public static WebElement OrderHistoryGenericLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-container']/div[1]/a"));
		Log.info("Order History Generic Link is found on order history page.");
		return element;
	}

	public static WebElement orderHistoryHeaderLink() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-container']/div[1]/a"));
		Log.info("Order History Generic Link is found on order history page.");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement reorderBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='reorder-btn']"));
		return element;
	}

	public static WebElement printOrderDetailsBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='print-order']"));
		return element;
	}

	public static WebElement orderHistoryFirstOrder() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-container']/div[1]/a/p[1]"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement OrderHistoryLink() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actnav']/nav[2]/ul/li[1]/a"));
		Log.info("Order history link is found on order history page.");
		return element;
	}

	public static WebElement OrderNoHeader() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-container']/div[1]/a/p[4]/span"));
		Log.info("Order no on header found");
		return element;
	}

	public static WebElement OrderDetails() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-mgmt-body']/div[2]/section[1]/h5"));
		Log.info("Order no on header found");
		return element;
	}

	/**
	 * Order history link search id.
	 *
	 * @param SearchByValue
	 *            the Search by value
	 * @return the web element
	 * @throws Throwable
	 *             the exception
	 */
	public static WebElement OrderHistoryLinkSearchId(int searchByValue) throws Throwable {
		// try {

		// int searchByValueCast = Integer.parseInt(searchByValue);
		Select sel = new Select(getInstance().getDriver().findElement(By.xpath(".//*[@class='select-box']")));
		new Select(getInstance().getDriver().findElement(By.xpath(".//*[@id='searchTypeId']"))).selectByIndex(searchByValue);

		List<WebElement> SearchValue = sel.getOptions();

		int i = 0;
		while (i == SearchValue.size()) {
			System.out.println("The drop down values in the search by Value are:" + SearchValue.get(i).getText());

		}

		// sel.selectByIndex(SearchByValue);
		/*
		 * for (int i = 0; i < SearchValue.size(); i++) { sel.selectByIndex(i);
		 * System.out. println(
		 * "The drop down values in the search by Value are:" +
		 * SearchValue.get(i).getText()); }
		 */

		/*
		 * } catch (Throwable e) { Log.error(
		 * "Search By value is not found on order history page."); throw (e); }
		 */
		return element;
	}

	/**
	 * Order history link search value.
	 *
	 * @return the web element
	 * @throws Throwable
	 *             the exception
	 */
	public static WebElement OrderHistoryLinkSearchValue() throws Throwable {
		element = null;
		try {
			if (CommonMethods.isElementHasAttributeValue(getInstance().getDriver(), By.xpath(".//*[@id='orderHistorySearchStatusValue']"),
					"style", "display: none;")) {
				element = getInstance().getDriver().findElement(By.xpath(".//*[@id='orderHistorySearchValue']"));
			} else {
				element = getInstance().getDriver().findElement(By.xpath(".//*[@id='orderHistorySearchStatusValue']"));
			}

			Log.info("Search By value is found on order history page.");

		} catch (Throwable e) {
			Log.error("Search By value is not found on order history page.");
			throw (e);
		}
		return element;
	}

	/**
	 * Order history link search order.
	 *
	 * @return the web element
	 * @throws Throwable
	 *             the exception
	 */
	public static WebElement OrderHistoryLinkSearchOrder() throws Throwable {
		element = null;

		try {
			// Actions build = new Actions(driver);
			// WebdriverWait wait = new WebdriverWait(driver,
			// Duration.ofSeconds(30));

			element = getInstance().getDriver().findElement(By.xpath("//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[1]/a"));
			// build.click(element).build().perform();
			// element.click();
			// build.moveToElement(element).build().perform();
			// wait.until(
			// ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='actinfo_orders']/div[1]/form/input")));

			Log.info("Search button is found on order history page.");
		} catch (Throwable e) {
			Log.error("Search link is not found on order history page.");
			throw (e);
		}
		return element;
	}

	public static boolean isSearchDataDisplayed() {
		return CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[1]/a"));
	}

	public static WebElement OrderHistorySearchButton() {
		element = getInstance().getDriver().findElement(By.cssSelector("#actinfo_orders > div.search_by > form > input"));
		Log.info("The Search Button is found");
		return element;
	}

	public static WebElement isMyOrders() {
		element = getInstance().getDriver().findElement(By.xpath("//input[@type='radio'and@name='searchScope' and@value='myOrders']"));
		Log.info("The MyOrders Radio btn is found");
		return element;

	}

	public static WebElement isCompanyOrders() {
		element = getInstance().getDriver()
				.findElement(By.xpath("//input[@type='radio'and@name='searchScope' and@value='companyOrders']"));
		Log.info("The  CompanyOrders Radio btn is found");
		return element;

	}

	public static WebElement OrdersAwaitingMyApprovalOrderNo() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='actinfo_orders']/div/table/tbody/tr[1]/td[1]/a"));
		Log.info("Orders Awaiting My Approval link is found");

		return element;
	}

	public static WebElement OrdersAwaitingMyApproval() {
		element = getInstance().getDriver().findElement(By.linkText("Orders Awaiting My Approval"));
		Log.info("Orders Awaiting My Approval link is found");

		return element;
	}

	public static WebElement OrderApproveButton() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='actinfo_orders']/div[1]/a[1]"));
		Log.info("Order Approve Button is found");

		return element;
	}

	public static WebElement OrderComfirmYesButton() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='yes']"));
		Log.info("Order Approve Comfirm Yes Button is found");

		return element;
	}

	public static WebElement OrderHistorySearchByStartDateButton() {
		element = getInstance().getDriver().findElement(By.id("from"));
		Log.info("The Search by start date  is found");
		return element;
	}

	public static WebElement OrderHistorySearchByStartDateVaule() {
		element = getInstance().getDriver().findElement(By.linkText("1"));
		Log.info("The Search by start date value is found");
		return element;

	}

	public static WebElement OrderHistorySearchByEndDate() {
		element = getInstance().getDriver().findElement(By.id("to"));
		Log.info("The Search by end date is found");
		return element;

	}

	public static WebElement OrderHistorySearchByEndDateValue() {
		element = getInstance().getDriver().findElement(By.linkText("4"));
		Log.info("The Search by end date Value is found");
		return element;

	}

	public static WebElement OrderHistorySearchBtnDates() {
		element = getInstance().getDriver().findElement(By.cssSelector("input.btn.search"));
		Log.info("The Search button is found");
		return element;

	}

	@SuppressWarnings("unused")
	private boolean isElementPresent(By by) {
		try {
			getInstance().getDriver().findElement(by);
			return true;
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	/**
	 * Checks if is alert present.
	 *
	 * @return true, if checks if is alert present
	 */
	@SuppressWarnings("unused")
	private boolean isAlertPresent() {
		try {
			getInstance().getDriver().switchTo().alert();
			return true;
		} catch (NoAlertPresentException e) {
			return false;
		}
	}

	/**
	 * Close alert and get its text.
	 *
	 * @return the string
	 */
	@SuppressWarnings("unused")
	private String closeAlertAndGetItsText() {
		try {
			Alert alert = getInstance().getDriver().switchTo().alert();
			String alertText = alert.getText();
			if (acceptNextAlert) {
				alert.accept();
			} else {
				alert.dismiss();
			}
			return alertText;
		} finally {
			acceptNextAlert = true;
		}
	}

	public static void selectDate(String date) { // Here any date you can give
		WebElement eval = getInstance().getDriver().findElement(By.xpath(
				"//*[contains(@class,'daterangepicker ltr show-ranges opensleft show-calendar')]  /div[2]/div[1]/table/tbody"));

		List<WebElement> alldates = eval.findElements(By.tagName("td"));
		for (WebElement cell : alldates) {
			String day = cell.getText();
			if (cell.getText().contains(date)) {
				getInstance().getDriver().findElement(By.xpath(
						"//*[contains(@class,'daterangepicker ltr show-ranges opensleft show-calendar')]  /div[2]/div[1]/table/tbody/tr/td[text()='"
								+ day + "']"))

						// *[contains(@class,'daterangepicker')]//div[2]/div[1]/table/tbody/tr/td[text()='10'
						// and not(contains(@class, 'off available'))]

						// *[contains(@class,'left')]/div[1]/table/tbody/tr/td[text()='10'
						// and not(contains(@class, 'off available'))]

						.click();
				break;
			}
		}
	}

	public static void SelectStartDate(String strDate) {
		try {
			SelectCalenderDateByLocator(getInstance().getDriver(), true, "", strDate);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void SelectEndDate(String strOldDate, String strDate) {
		try {
			SelectCalenderDateByLocator(getInstance().getDriver(), false, strOldDate, strDate);

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@SuppressWarnings("unused")
	public static void SelectCalenderDateByLocator(WebDriver driver, boolean isStartCalender, String firstDate,
			String targetDate) throws InterruptedException {

		getTargetMonthDayYear(targetDate);
		getCurrentMonthDayYear(isStartCalender, firstDate);
		// System.out.println("Current Date=>" + currenttMonth + "/" +
		// currenttDate + "/" + currenttYear);

		System.out.println(
				"leftDate==> " + targetDate + " Taget Date=> " + targetMonth + "/" + targetDay + "/" + targetYear);
		calculateToHowManyMonthToJump(isStartCalender);
		// System.out.println(jumMonthBy);
		System.out.println("Searching for month strMMMYEAR=> " + strMMMYEAR);
		do {

			for (int i = 0; i < jumMonthBy * 2; i++) {
				if (increment) {
					// Cal_NextArrow().click();
					if (Cal_EndMonth().getText().equalsIgnoreCase(strMMMYEAR)) {
						System.out.println("End targetDate Month Match");
						break;
					} else {
						Cal_NextArrow().click();
					}

				} else {
					// Cal_PrevArrow().click();
					if (Cal_StartMonth().getText().equalsIgnoreCase(strMMMYEAR)) {
						System.out.println("Start targetDate Month Match");
						break;
					} else {
						Cal_PrevArrow().click();
					}
				}
			}
			Thread.sleep(1000);
			boolean flatTargetDay = false;

			do {
				WebElement datepicker = driver.findElement(
						By.xpath("//*[contains(@class,'daterangepicker ltr show-ranges opensleft show-calendar')]"));

				if (true) {

					if (isStartCalender) {
						driver.findElement(By.xpath("//*[contains(@class,'left')]/div[1]/table/tbody/tr/td[text()='"
								+ targetDay + "'and not(contains(@class, 'off available'))]")).click();
					} else {
						driver.findElement(By.xpath("//*[contains(@class,'right')]/div[1]/table/tbody/tr/td[text()='"
								+ targetDay + "'and not(contains(@class, 'off available'))]")).click();
					}

					flatTargetDay = true;
				} else {
					targetDay--;
					flatTargetDay = false;
				}
			} while (!flatTargetDay);
			// driver.findElement(locator).getAttribute("value").contains("Date")
		} while (false);
	}

	public static void getCurrentMonthDayYear(boolean flagCalender, String oldDate) {
		String dateString = "08/03/2017";

		if (flagCalender) {
			dateString = CommonMethods.getCurrentDate().toString().trim();
		} else {
			dateString = oldDate;
		}

		int firstIndex = dateString.indexOf("/");
		int lastIndex = dateString.lastIndexOf("/");

		String month = dateString.substring(0, firstIndex);
		currenttMonth = Integer.parseInt(month);

		String day = dateString.substring(firstIndex + 1, lastIndex);
		currenttDate = Integer.parseInt(day);

		String year = dateString.substring(lastIndex + 1, dateString.length());
		currenttYear = Integer.parseInt(year);
	}

	public static void getTargetMonthDayYear(String dateString) {

		int firstIndex = dateString.indexOf("/");
		int lastIndex = dateString.lastIndexOf("/");

		String month = dateString.substring(0, firstIndex);
		targetMonth = Integer.parseInt(month);

		String day = dateString.substring(firstIndex + 1, lastIndex);
		targetDay = Integer.parseInt(day);

		String year = dateString.substring(lastIndex + 1, dateString.length());
		targetYear = Integer.parseInt(year);
		inputTargetYear = year;
	}

	@SuppressWarnings("deprecation")
	public static void calculateToHowManyMonthToJump(boolean flagCalender) {
		Date currentCalenderDate = new Date(currenttYear, currenttMonth, currenttDate);
		Date targetDateforSelect = new Date(targetYear, targetMonth, targetDay);

		Calendar currentCalendarDate = new GregorianCalendar();
		currentCalendarDate.setTime(currentCalenderDate);

		Calendar targetCalendarDate = new GregorianCalendar();
		targetCalendarDate.setTime(targetDateforSelect);

		strTargetMonth = getMonthForInt(targetMonth);
		System.out.println("strTargetMonth=> " + strTargetMonth);

		strShortMonthOfTargetDate = CommonMethods.getShortMonthName(targetMonth);
		strMMMYEAR = strShortMonthOfTargetDate + " " + targetYear;

		int diffYear = targetCalendarDate.get(Calendar.YEAR) - currentCalendarDate.get(Calendar.YEAR);
		int diffMonth = diffYear * 12 + targetCalendarDate.get(Calendar.MONTH)
				- currentCalendarDate.get(Calendar.MONTH);

		if (diffMonth < 0) {
			diffMonth *= -1;
		}

		System.out.println("targetYear - currenttYear=> " + String.valueOf((targetYear - currenttYear)));

		if (targetYear - currenttYear > 0) {
			montfromYear = targetYear - currenttYear;
			System.out.println("True => " + montfromYear);
		} else {
			montfromYear = currenttYear - targetYear;
			System.out.println("Else=> " + montfromYear);
		}

		if ((targetYear - currenttYear >= 0) && (targetMonth - currenttMonth) > 0) {
			// jumMonthBy = targetMonth - currenttMonth;
			jumMonthBy = diffMonth - 1;
			// System.out.println("I");
			increment = true;

		} else {
			// jumMonthBy = currenttMonth - targetMonth;
			jumMonthBy = diffMonth - 2;
			// System.out.println("D");
			increment = false;
		}
	}

	static String getMonthForInt(int num) {
		num = num - 1;
		String month = "wrong ";
		DateFormatSymbols dfs = new DateFormatSymbols();
		String[] months = dfs.getMonths();
		if (num >= 0 && num <= 11) {
			month = months[num];
		}
		return month;
	}
	// @SuppressWarnings({ "deprecation", "static-access" })
	// public String subtract_months_from_date(String str) {
	// String strDate = null;
	// Calendar calendarDate = new GregorianCalendar();
	// getTargetMonthDayYear(str);
	//
	// Date currentCalenderDate = new Date(currenttYear, currenttMonth,
	// currenttDate);
	// Date targetDateforSelect = new Date(targetYear, targetMonth, targetDay);
	//
	// if (str == null) {
	// getTargetMonthDayYear(getCurrentDate());
	// currentCalenderDate = new Date(currenttYear, currenttMonth,
	// currenttDate);
	// } else {
	// getTargetMonthDayYear(str);
	// targetDateforSelect = new Date(targetYear, targetMonth, targetDay);
	// }
	//
	// Calendar superBowlXLV = Calendar.getInstance();
	// superBowlXLV.set(targetYear, targetMonth, targetDay, 0, 0);
	//
	// Calendar numberFour = Calendar.getInstance();
	// numberFour.add(superBowlXLV.MONTH, -1);
	//
	// SimpleDateFormat dateFormatter = new SimpleDateFormat("MM/dd/yyyy");
	// // System.out.println(dateFormatter.format(numberFour.getTime()));
	// strDate = dateFormatter.format(numberFour.getTime()).toString();
	// return strDate;
	// }

	public String getCurrentDate() {
		String timeStamp = new SimpleDateFormat("MMddyyyy").format(Calendar.getInstance().getTime());
		timeStamp = new SimpleDateFormat("MM/dd/yyyy").format(new Date());

		// DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
		return timeStamp;
	}

	public static WebElement clickTrackOrder() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'nav')]/li[4]/a"));
		return element;
	}

	public static WebElement clickOnOrderNo() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[1]/a"));
		return element;
	}

	public static WebElement InvoiceButton() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-container']/div[2]/div[1]/div/a"));
		return element;
	}

	public static WebElement searchIcon() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='search-icon']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement leftArrow(String k) {
		return element = getInstance().getDriver().findElement(
				By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()" + k + "1]"));
	}

	public static WebElement rightArrow(String k) throws Throwable {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()" + k + "2]"))) {
			element = getInstance().getDriver().findElement(
					By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()" + k + "2]"));
		} else {
			Reporter.log("Invalid Page No");
		}
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static boolean isLeftArrow2Displayed(String k) {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()" + k + "1]"));
	}

	public static boolean isRightArrow2Displayed(String k) {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()" + k + "2]"));
	}

	public static WebElement PageNumber(int k) {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='paging']/div/button[" + k + "]"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='paging']/div/button[" + k + "]"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='paging']/div/div/button[" + k + "]"));
		}
		Log.info("Page No " + k + " available for click");
		// Reporter.log("Page No " + k + " available for click");
		return element;
	}

	public static WebElement PageNumber() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='next-page']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='next-page']"));
		}

		else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='prev-page']"));
		}

		Reporter.log("Page No is available for click while Forward Process");
		return element;
	}

	public static WebElement forItemNo(int j) {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='product-container']/div[" + j + "]/div[2]/a");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='product-container']/div[" + j + "]/div[2]/a"));
		return element;
	}

	public static WebElement forCheckBoxToAddItems(int k) throws Throwable {
		// CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
		// By.xpath("//*[@id='search-compare-" + k + "']"));
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='product-container']/div[" + k + "]/div[7]/label"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='product-container']/div[" + k + "]/div[7]/label"));

		return element;
	}

	public static WebElement forCheckBoxToAddItemsForClick(int k) throws Throwable {

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='product-container']/div[" + k + "]/div[7]/label"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='product-container']/div[" + k + "]/div[7]/label"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement forImageItemLoaded(String strItemKey) {
		// String s = "//*[@id='slot-" + strItemKey + "']/div/p[1]";
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@data-legacynum=" + strItemKey + "']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@data-legacynum=" + strItemKey + "']"));

		return element;
	}

	public static WebElement AddItemToCartButton() {
		// String s = "//*[@id='slot-" + strItemKey + "']/div/p[1]";
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='add-cart-1']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-cart-1']"));

		return element;
	}

	public static WebElement firstItemNumberShoppingCart() {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='cart-item-2']/div[2]/p");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cart-item-2']/div[2]/p"));

		return element;
	}

	public static WebElement secondItemNumberShoppingCart() {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='cart-item-1']/div[2]/p");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cart-item-1']/div[2]/p"));

		return element;
	}

	public static void click_SearchBydropdown() throws InterruptedException, ParseException {
		Thread.sleep(1000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.SearchBydownarrow"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.SearchBydownarrow")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.hoverElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.SearchBydownarrow")),
				methodeName);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.SearchBydownarrow")),
				methodeName);
	}

	public static void click_OrderStatusdropdown() throws InterruptedException, ParseException {
		Thread.sleep(1000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatustextfield"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatustextfield")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.hoverElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatustextfield")),
				methodeName);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatustextfield")),
				methodeName);
	}

	// public static WebElement get_SearchByDownArrow() {
	// methodeName =
	// CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
	// "_", 1);
	// return CommonMethods.getElement(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.SearchBydownarrow")),
	// methodeName);
	// }

	public static WebElement get_SeachByValue(int i) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.SearchValue") + "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.SearchValue") + "[" + i + "]"),
				methodeName);
	}

	public static WebElement get_OrderStatusValue(int i) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatusList") + "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatusList") + "[" + i + "]"),
				methodeName);
	}

	public static WebElement get_OrderStatuscheckbox(int i) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatusList.checkboxList")
						+ "[" + i + "]"));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("OrderHistory.FilterBy.OrderStatusList.checkboxList") + "[" + i + "]"),
						methodeName);
	}

	public static void click_Orderstatusdone() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatusList.Donebutton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.FilterBy.OrderStatusList.Donebutton")),
				methodeName);

	}

	public static void enter_SearchValue(String element) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.Searchbox"), 10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.Searchbox")), element,
				methodeName);
	}

	public static void click_SearchIcon() throws ParseException, InterruptedException {
		Thread.sleep(3000);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.Searchbox.Searchicon"), 10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SearchBy.Searchbox.Searchicon")),
				methodeName);

	}

	public static WebElement get_ProductDetails(int i, String strItemGridXpath, String strItemDetails)
			throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strItemGridXpath + "[" + i + "]" + strItemDetails, 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strItemGridXpath + "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strItemGridXpath + "[" + i + "]" + strItemDetails),
				methodeName);
	}

	public static void click_ShowMoreButton() throws InterruptedException {
		Thread.sleep(1000);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton")), 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.showMorebutton")), methodeName);
	}

	public static WebElement get_OrderNumber(int i, String strItemGridXpath, String strOrderNoXpath)
			throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strItemGridXpath + "[" + i + "]" + strOrderNoXpath, 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strItemGridXpath + "[" + i + "]"));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strItemGridXpath + "[" + i + "]" + strOrderNoXpath),
				methodeName);
	}

	public static WebElement get_OrderStatus(int i, String strItemGrid, String strOrderStatus) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strItemGrid + "[" + i + "]" + strOrderStatus, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strItemGrid + "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strItemGrid + "[" + i + "]" + strOrderStatus),
				methodeName);
	}

	public static void click_SortByListbox() throws Throwable {
		int loopCount = 1;
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.SortByTextBox")), 30);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.SortByTextBox"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.SortByTextBox")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.SortByTextBox")), methodeName);

		boolean isSortByListboxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.SortbyListbox"), 1);

		while (!isSortByListboxVisible && loopCount <= 4) {

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.SortByTextBox")));

			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.SortByTextBox")),
					methodeName);
			isSortByListboxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.SortbyListbox"), 1);

			loopCount++;

		}
		// ** for rectification added please remove afterwards
		// CommonMethods.userSpecifiedScreenshot(driver,
		// "OrderHistorysortbylistbox");
	}

	public static WebElement get_SortByName(int i) {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.Sortbylist") + "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SortBy.Sortbylist") + "[" + i + "]"),
				methodeName);
	}

	public static WebElement get_itemTotalCost(int i, String itemGridXpath, String itemTotalCostXpath) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(itemGridXpath + "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(itemGridXpath + "[" + i + "]" + itemTotalCostXpath),
				methodeName);
	}

	public static void click_OrderCreationDateCalenderListBox() throws ParseException, InterruptedException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDateIcon")), 20);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDateIcon"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDateIcon")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDateIcon")),
				methodeName);
	}

	public static void click_OrderDeliveryDateCalenderListBox() throws ParseException, InterruptedException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDateListBox"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDateListBox")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDateListBox")),
				methodeName);
	}

	public static void click_OrderDeliveryDateToday() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Today"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Today")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Today")),
				methodeName);
	}

	public static void click_OrderDeliveryDateYesterday() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Yesterday"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Yesterday")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Yesterday")),
				methodeName);
	}

	public static void click_OrderDeliveryDateLastDays() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Last30days"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Last30days")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Last30days")),
				methodeName);
	}

	public static void click_OrderDeliveryDateThisMonth() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Thismonth"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Thismonth")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Thismonth")),
				methodeName);
	}

	public static void click_OrderDeliveryDateLastMonth() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Lastmonth"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Lastmonth")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Lastmonth")),
				methodeName);
	}

	public static void click_OrderDeliveryDateCustomRange() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Customrange")),
				30);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Customrange"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Customrange")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderDeliveryDate.Customrange")),
				methodeName);
	}

	public static void click_OrderCreationDateToday() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Today"),
				50);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Today")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Today")),
				methodeName);
	}

	public static void click_OrderCreationDateYesterday() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Yesterday"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Yesterday")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Yesterday")),
				methodeName);
	}

	public static void click_OrderCreationDateLastDays() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Last30days"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Last30days")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Last30days")),
				methodeName);
	}

	public static void click_OrderCreationDateThisMonth() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Thismonth"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Thismonth")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Thismonth")),
				methodeName);
	}

	public static void click_OrderCreationDateLastMonth() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Lastmonth"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Lastmonth")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Lastmonth")),
				methodeName);
	}

	public static void click_OrderCreationDateCustomRange() throws ParseException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Customrange")),
				30);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Customrange"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Customrange")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.Customrange")),
				methodeName);
	}

	public static WebElement get_ActualDate() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.ActualDate")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.ActualDate")),
				methodeName);
	}

	public static void click_calenderLeftArrow() throws ParseException {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.LeftArrow")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.LeftArrow")),
				methodeName);
	}

	public static void click_calenderRightArrow() throws ParseException {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.RightArrow")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.RightArrow")),
				methodeName);
	}

	public static WebElement get_MonthYear() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.MonthYearHeader")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.MonthYearHeader")),
				methodeName);
	}

	public static WebElement get_startMonth() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.startMonthHeader")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.startMonthHeader")),
				methodeName);
	}

	public static WebElement get_startYear() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.startYearHeader")),
				methodeName);
	}

	public static WebElement get_endMonth() {
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(
		// PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.endMonthHeader")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.endMonthHeader")),
				methodeName);
	}

	public static WebElement get_endYear() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.endYearHeader")),
				methodeName);
	}

	public static WebElement get_Year(int i) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.YearList")
						+ "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("OrderHistory.SelectByOrderCreationDate.YearList") + "[" + i + "]"),
						methodeName);
	}

	public static WebElement get_Month(int i) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.MonthList")
						+ "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("OrderHistory.SelectByOrderCreationDate.MonthList") + "[" + i + "]"),
						methodeName);
	}

	public static WebElement get_Day(int i) {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.DayList")
						+ "[" + i + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("OrderHistory.SelectByOrderCreationDate.DayList") + "[" + i + "]"),
						methodeName);
	}

	public static void click_calenderApply() throws ParseException {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.ApplyButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("OrderHistory.SelectByOrderCreationDate.ApplyButton")),
				methodeName);
	}

	public static WebElement get_actualDate(int i, List<WebElement> itemGridList, String strOrderDate)
			throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==(" + strOrderDate + ")" + "[" + (i + 1) + "]",
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath("(" + strOrderDate + ")" + "[" + (i + 1) + "]"));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return itemGridList.get(i).findElement(By.xpath(strOrderDate));
	}

	public static void click_ClearAllLink() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.ClearAllLink"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ClearAllLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ClearAllLink")), methodeName);
	}

	public static void click_PrintLink() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.PrintLink"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.PrintLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.PrintLink")), methodeName);
	}

	public static void click_DownloadLink() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.DownloadLink"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.DownloadLink")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.DownloadLink")), methodeName);
	}

	public static WebElement get_ItemCheckbox(int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(
				getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList")
						+ "[" + i + "]" + PropertyLoader.getInstance().getProperty("OrderHistory.SelectItemCheckbox"),
				2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("OrderHistory.SelectItemCheckbox")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(
				getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "["
						+ i + "]" + PropertyLoader.getInstance().getProperty("OrderHistory.SelectItemCheckbox")),
				methodeName);
	}

	public static WebElement get_CancelOrderButton(int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(
				getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList")
						+ "[" + i + "]" + PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrderButton"),
				5);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrderButton")));
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList")
		// + "[" + i + "]"
		// +
		// PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrderButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(
				getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "["
						+ i + "]" + PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrderButton")),
				methodeName);
	}

	public static WebElement get_ElementName(String strXpath) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_CancelItemsButton() throws ParseException {
		int loopCount = 1;
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("OrderHistory.ReasonForcancellation.CancelItemButton"), 5);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.ReasonForcancellation.CancelItemButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ReasonForcancellation.CancelItemButton")),
				methodeName);
		boolean isCancelOrederButtonEnabled = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("OrderHistory.ReasonForcancellation.CancelItemButton")), "")
				.isEnabled();
		boolean isCancelOrederButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("OrderHistory.ReasonForcancellation.CancelItemButton"), 1);

		while (isCancelOrederButtonEnabled && isCancelOrederButtonPresent && loopCount <= 6) {

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("OrderHistory.ReasonForcancellation.CancelItemButton")));
			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("OrderHistory.ReasonForcancellation.CancelItemButton")),
					methodeName);
			isCancelOrederButtonEnabled = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("OrderHistory.ReasonForcancellation.CancelItemButton")),
							"")
					.isEnabled();
			isCancelOrederButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("OrderHistory.ReasonForcancellation.CancelItemButton"),
					2);
			loopCount++;
		}

	}

	public static WebElement get_CancellationMsg() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrder.CancellationMessage"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrder.CancellationMessage")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.CancelOrder.CancellationMessage")),
				methodeName);
	}

	public static void click_OrderHistoryShowMoreButton() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("accountManagemantPage.OrderHistory.ShowMoreButtonXpath")),
				methodeName);
	}

	public static WebElement get_OrderNumberElement(int i) throws ParseException {
		String xpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath") + "[" + i + "]";
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath
				+ PropertyLoader.getInstance().getProperty("accountManagemantPage.OrderHistory.OrderNumberXpath")),
				methodeName);
	}

	public static WebElement get_OrderItemKey(int i) {
		String xpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath") + "[" + i + "]";
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath
				+ PropertyLoader.getInstance().getProperty("accountManagemantPage.OrderHistory.OrderProductItemKey")),
				methodeName);
	}

	public static void click_ViewOrderLink() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrderLink"),
				50);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrderLink")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrderLink")),
				methodeName);
	}

	public static void click_ReorderLink() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ReorderLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ReorderLink")),
						methodeName);
	}

	public static void click_OrderHeaderReorderLink(int i) {
		String strOrderTileXpath = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ProductTileXpath");
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strOrderTileXpath + "[" + i + "]" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.OrderHistory.OrderHeader.ReorderLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strOrderTileXpath + "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.OrderHistory.OrderHeader.ReorderLink")),
				methodeName);
	}

	public static WebElement get_ViewOrderItemKey() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey"), 50);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemKey")),
						methodeName);
	}

	public static WebElement get_ViewOrderItemQty() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.ItemQty")),
						methodeName);
	}

	public static WebElement get_CancellableItemName(String strXpath) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 50);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement get_ProductItemName(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strElementXpath = strXpath
				+ PropertyLoader.getInstance().getProperty("OrderHistory.ItemwiseGrid.ProductName");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strElementXpath, 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strElementXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strElementXpath), methodeName);
	}

	public static WebElement get_CancelItemLink(String strXpath) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_ViewOrderLink(int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList.ViewOrderLink"),
				50);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList.ViewOrderLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList.ViewOrderLink")),
				methodeName);
	}

	public static void click_OrderDetailsCancelOrder() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.CancelOrder"), 70);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.CancelOrder")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.CancelOrder")),
						methodeName);
	}

	public static void click_OrderDetailsCancelItem(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTileList")
				+ "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTile.CancelItem"),
				70);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTileList")
				+ "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTile.CancelItem")));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTileList")
				+ "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTile.CancelItem")),
				methodeName);
	}

	public static WebElement get_OrderDetailsOrderNumber() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("OrderHistroy.OrderDetails.OrderNumber"), 70);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistroy.OrderDetails.OrderNumber")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("OrderHistroy.OrderDetails.OrderNumber")),
				methodeName);
	}

	public static WebElement get_OrderDetailsOrderStatus() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderStatus"), 70);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderStatus")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderStatus")),
						methodeName);
	}

	public static void click_CancelOrderSelectReasonListBox(String strXpath) throws Throwable {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 5);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement get_OrderDetailsItemStatus(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String xpath = PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTileHeader.OrderStatus")
				+ "[" + i + "]";
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static WebElement get_OrderDetailsMultilineProductItemKey(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String xpath = PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageOrders.OrderHistory.ViewOrder.OrderDetails.ItemDetailsTile.ItemKey") + "[" + i
				+ "]";
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static void click_ReturnItem(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.ReturnItemsLink");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_WriteAReview(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.WriteReviewLink");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_TrackingId(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.ActiveTrackingIdLink");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_TrackOrder(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.TrackOrderLink");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement get_TrackOrderProductItemKey() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String xpath = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ItemGrid.TrackOrderLink.TrakingIdSection.ItemKey");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static WebElement get_TrackOrderTrackingId() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String xpath = PropertyLoader.getInstance()
				.getProperty("OrderHistory.ItemGrid.TrackOrderLink.TrakingIdSection.TrackingId");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static WebElement get_ItemTrackingId(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String xpath = strXpath + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.TrackingId");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static void click_ShipmentLevelTrackOrder(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath
				+ PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.ShipmentLevel.TrackOrderLink");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static void click_Invoice(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.InvoiceLink");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement get_OrderTotalItems(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = PropertyLoader.getInstance().getProperty("OrderHistory.ItemGridList") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.TotalItems");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

	public static WebElement get_ItemQty(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		strXpath = strXpath + PropertyLoader.getInstance().getProperty("OrderHistory.ItemGrid.ItemQty");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);
	}

}

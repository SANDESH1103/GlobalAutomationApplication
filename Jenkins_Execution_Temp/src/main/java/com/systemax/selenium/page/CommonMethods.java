package com.systemax.selenium.page;

import java.awt.Robot;
import java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Month;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.http.HttpRequest;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.SkipException;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.LoginGecWebAction;
import com.systemax.selenium.action.SearchResultAction;
import com.systemax.selenium.action.ViewCartAction;
import com.systemax.selenium.action.LoginGecWebAction;
import com.systemax.selenium.action.SearchResultAction;
import com.systemax.selenium.action.ViewCartAction;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.utility.ElementPresent;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.SystemaxEmailAccess;
import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

@SuppressWarnings("unused")
//public class CommonMethods extends BaseClass {
	public class CommonMethods extends BaseClass {
	

	FirefoxProfile profile;
	String[] dialog;
	static String LogoutLinkText = null;
	private static boolean acceptNextAlert = true;
	private static SecureRandom random = new SecureRandom();
	public static int targetDay = 0, targetMonth = 0, targetYear = 0;

	static String inputTargetYear = null;
	public static int currentDate = 0, currentMonth = 0, currentYear = 0;
	public static int startDay = 0, startMonth = 0, startYear = 0;
	static int jumMonthBy = 0;
	static int montfromYear = 0;
	static boolean increment = false;
	public static WebElement element;
	public static WebElement element1;
	private static String methodeName = "";

	public static int strOrderNumber = 0;

	// public static boolean isUserLoggedInforTesting;

//	public CommonMethods(WebDriver driver) {
//		super(driver);
//		
//	}
	//WebDriver driver;
//	public CommonMethods(WebDriver driver) {
//		super(getInstance().getDriver());
//
//	}
	
	
//	ViewCartPageviewCartPage=new ViewCartPage(driver);
//	HomePage HomePage=new HomePage(driver);
//	SearchResultPage searchResultPage=new SearchResultPage(driver);
//	ProductDetailsPage productDetailsPage=new ProductDetailsPage(driver);
//	SearchResultAction searchResultAction=new SearchResultAction(driver);
//	ViewCartAction viewCartAction=new ViewCartAction(driver);
//	LoginGecWebAction loginGecWebAction=new LoginGecWebAction(driver);
	
//	ViewCartPageviewCartPage=new ViewCartPage();
//	HomePage HomePage=new HomePage();
//	SearchResultPage searchResultPage=new SearchResultPage();
//	ProductDetailsPage productDetailsPage=new ProductDetailsPage();
//	SearchResultAction searchResultAction=new SearchResultAction();
//	ViewCartAction viewCartAction=new ViewCartAction();
//	LoginGecWebAction loginGecWebAction=new LoginGecWebAction();
	// public static boolean checkForForeSeeDialog(WebDriver driver) {
	// if (!isElementPresent(driver, By.id("fsrOverlay"))) {
	// return false;
	// } else {
	// driver.findElement(By.xpath(".//*[@id='fsrOverlay']//a[@class='fsrDeclineButton']")).click();
	// Reporter.log("***Test failed due to FORESEE dialog : Click on \"No
	// thanks\" button***");
	// // wait till invisibility of FORESEE dialog
	// WebDriverWait waitForDialogClose = new WebDriverWait(driver,
	// Duration.ofSeconds(30));
	// waitForDialogClose.until(ExpectedConditions.invisibilityOfElementLocated(By.id("fsrOverlay")));
	// driver.navigate().refresh();
	// waitForPageLoaded(driver);
	// /*
	// * try { waitForDialogClose.until(ExpectedConditions.
	// * invisibilityOfElementLocated(By.id("fsrOverlay"))); } catch
	// * (TimeoutException e) { e.printStackTrace(); }
	// */
	// return true;
	// }
	//
	// }

	public static void waitForPageLoaded(WebDriver driver) {
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			@Override
			public  Boolean apply(WebDriver driver) {
				boolean flagLoaded = ((JavascriptExecutor) driver).executeScript("return document.readyState")
						.equals("complete");
				System.out.println("waitForPageLoaded flagLoaded=> " + flagLoaded);
				return flagLoaded;
			}
		};
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		// Wait<WebDriver> wait = new WebDriverWait(driver, 30);
		try {
			wait.until(expectation);
		} catch (Throwable error) {
			Assert.assertFalse(true, "Timeout waiting for Page Load Request to complete.");
		}
	}

	public static boolean isElementPresentbyCount(WebDriver driver, By by) {
		boolean flag = false;
		try {
			flag = driver.findElements(by).size() > 0;
			return flag;
		} catch (NoSuchElementException e) {
			return flag;
		}
	}

	public static boolean isElementPresentbyCountAndAssert(WebDriver driver, By by, String strFailureItemName) {
		// function name=> new Object() {
		// }.getClass().getEnclosingMethod().getName()

		boolean flag = false;
		try {
			flag = driver.findElements(by).size() > 0;

		} catch (NoSuchElementException e) {
			System.out.println("Element " + strFailureItemName + " / " + by + " Not found ");
		}
		Assert.assertTrue(flag, "Element " + strFailureItemName + " / " + by + " found ");
		return flag;
	}

	public  static boolean isElementPresentbyWait(WebDriver driver, By by) {
		boolean flag = false;
		try {
			WebElement deviceNotFound = driver.findElement(by);
			if (deviceNotFound != null) {
				flag = true;
			}
		} catch (NoSuchElementException e) {
			flag = false;
		}
		return flag;
	}

	public static  boolean isElementPresentbyWait(WebDriver driver, WebElement element) {
		boolean flag = false;
		try {
			WebElement deviceNotFound = element;

			if (deviceNotFound != null) {
				flag = true;
			}
		} catch (NoSuchElementException e) {
			flag = false;
		}
		return flag;
	}

	public static boolean isElementPresentbyWaitNew(WebDriver driver, WebElement element) {
		boolean flag = false;
		try {
			boolean deviceNotFound = element.isDisplayed();

			if (deviceNotFound) {
				flag = true;
			}
		} catch (NoSuchElementException e) {
			flag = false;
		}
		return flag;
	}

	public static boolean verifyTextPresent(String value) {
		boolean flagPresent = false;
		flagPresent = getInstance().getDriver().findElement(By.tagName("body")).getText().contains(value);
		return flagPresent;
	}

	// public static void switchToSecondWindow() {
	// Reporter.log("Switching to Main Window...");
	//
	// Set<String> parent = driver.getWindowHandles();
	// Iterator<String> it = parent.iterator();
	// String parentid = it.next();
	// String childid = it.next();
	//
	// Reporter.log("Switching to Child Window");
	// driver.switchTo().window(parentid);
	//
	// // if (ConstantMain.AppMainWindowHandle == "") {
	// System.out.println("ConstantMain.AppMainWindowHandle=> " +
	// ConstantMain.AppMainWindowHandle);
	// ConstantMain.AppMainWindowHandle = childid;
	// // }
	//
	// String strTitle = driver.getTitle();
	// System.out.println(" parent Window Tilte=>=> " + parent + " Childid
	// Window Tilte=> " + strTitle);
	// Reporter.log(" parent Window Tilte=>=> " + parent + " Childid Window
	// Tilte=> " + strTitle);
	//
	// }

	// public static void SwithToFrame() throws InterruptedException {
	//
	// ArrayList<String> objHandle = new
	// ArrayList<String>(driver.getWindowHandles());
	// if (objHandle.size() > 1) {
	// System.out.println("objHandle.get(0) => " + objHandle.get(0) +
	// "objHandle.get(0) => " + objHandle.get(1));
	// System.out.println("Active Window URL=> " + driver.getCurrentUrl());
	// // Reporter.log("Before Switch Active Window URL=> " +
	// // driver.getCurrentUrl());
	// //
	// driver.switchTo().window(objHandle.get(1)).switchTo().frame("myFrame");
	// driver.switchTo().activeElement();
	// }
	// driver.switchTo().activeElement();
	// Thread.sleep(1000);
	// Reporter.log("Frame switch to 'myFrame' ");
	// }

	public static WebDriver getHandleToWindow(WebDriver Driver) throws InterruptedException {
		Thread.sleep(2000);
		// Storing parent window reference into a String Variable
		String currentWindow = Driver.getWindowHandle();
		System.out.println(" Check title " + Driver.getTitle() + " size=> " + Driver.getWindowHandles().size());
		for (String popUpHandle : Driver.getWindowHandles()) {
			if (popUpHandle.equalsIgnoreCase(currentWindow))
				continue;
			Driver.switchTo().window(popUpHandle);
			String sTitle = Driver.getTitle();
			System.out.println(" Check title after Switch to Child  " + Driver.getTitle());
		}
		return Driver;
	}

	// public static WebDriver getHandleToWindow1(String title) {
	//
	// // parentWindowHandle =
	// // WebDriverInitialize.getDriver().getWindowHandle(); // save the
	// // current window handle.
	// WebDriver popup = null;
	// Set<String> windowIterator =
	// WebDriverInitialize.getDriver().getWindowHandles();
	// System.err.println("No of windows : " + windowIterator.size());
	// for (String s : windowIterator) {
	// String windowHandle = s;
	// popup = WebDriverInitialize.getDriver().switchTo().window(windowHandle);
	// System.out.println("Window Title : " + popup.getTitle());
	// System.out.println("Window Url : " + popup.getCurrentUrl());
	// if (popup.getTitle().equals(title)) {
	// System.out.println("Selected Window Title : " + popup.getTitle());
	// return popup;
	// }
	//
	// }
	// System.out.println("Window Title :" + popup.getTitle());
	// System.out.println();
	// return popup;
	// }

	public static boolean isuserLoggedIn() {
		boolean flag = false;
		try {
			if (isElementPresentbyCount(getInstance().getDriver(),
					By.xpath("//*[contains(@class,'nav')]//*[contains(text(),'Log Out')]"))) {
				flag = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'nav')]//*[contains(text(),'Log Out')]"))
						.getText().equalsIgnoreCase("Log Out");
			} else if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@class='complete-btn']"))) {
				flag = true;
			}

			return flag;
		} catch (NoSuchElementException e) {
			return flag;
		}
	}

	// Blocked for New Controller By Parag on 06DEC23
	// public static boolean isBusinessUser_OLD() {
	// boolean isBusinessUserflag = false;
	//
	// String strSpan = "";
	// // *[@id='root']
	//
	// System.out.println("Verifying IS_BUSINESSUSER... ");
	//
	// // strSpan =
	// //
	// driver.findElement(By.xpath("/html/body/table/tbody/tr[2752]/td[2]/span[272]")).getText();
	//
	// // .getAttribute("Value").equalsIgnoreCase("business");
	//
	// String globalVariableForSelenium = "";
	//
	// // if (driver instanceof JavascriptExecutor) {
	// // ((JavascriptExecutor) driver).executeScript(
	// // "$(document).ajaxSuccess(function(event, xhr, settings) {
	// // globalVariableForSelenium = settings.headers });");
	// // }
	//
	// Object response = ((JavascriptExecutor) driver)
	// .executeAsyncScript("var callback = arguments[arguments.length - 1];"
	// + "var xhr = new XMLHttpRequest();" + "xhr.open('GET',
	// '/resource/data.json', true);"
	// + "xhr.onreadystatechange = function() {" + " if (xhr.readyState == 4) {"
	// + " callback(xhr.getResponseHeader());" + " }" + "};" + "xhr.send();");
	//
	// JsonElement json = new JsonParser().parse((String) response);
	//
	// // json.getAsString()
	// // json.
	//
	// // System.out.println("json.get( food ).getAsString()" +
	// // json.get("food").getAsString());
	//
	// // assertEquals("cheese", json.get("food").getAsString());
	//
	// // isBusinessUserflag =
	// //
	// driver.findElement(By.xpath("//*[@name='visitorType']")).getAttribute("Value")
	// // .equalsIgnoreCase("business");
	//
	// DevTools devTools = ((ChromeDriver) driver).getDevTools();
	//
	// // DevTools devTools = driver.getDevTools();
	// devTools.createSession();
	//
	// // ============================
	//
	// devTools.send(Performance.enable(Optional.empty()));
	// List<org.openqa.selenium.devtools.v85.performance.model.Metric>
	// metricList = devTools
	// .send(Performance.getMetrics());
	//
	// // driver.get("https://google.com");
	// // driver.quit();
	//
	// try {
	// Thread.sleep(2000);
	// } catch (InterruptedException e) {
	// // TODO Auto-generated catch block
	// e.printStackTrace();
	// }
	//
	// for (org.openqa.selenium.devtools.v85.performance.model.Metric m :
	// metricList) {
	// System.out.println(m.getName() + " = " + m.getValue());
	// }
	//
	// // ============================
	//
	// // devTools.send(Network.enable(Optional.empty(), Optional.empty(),
	// // Optional.empty()));
	// // devTools.addListener(Network.responseReceived(), responseReceived ->
	// // {
	// // Headers headers = responseReceived.getResponse().getHeaders();
	// // if (!headers.isEmpty()) {
	// // System.out.println("Headers:");
	// // headers.forEach((key, value) -> {
	// // System.out.println(" " + key + "=" + value);
	// // });
	// // }
	// // });
	//
	// if (isElementPresentbyCount(driver,
	// By.xpath("//*[@name='visitorType']"))) {
	// isBusinessUserflag =
	// driver.findElement(By.xpath("//*[@name='visitorType']")).getAttribute("Value")
	// .equalsIgnoreCase("business");
	// } else if (isElementPresentbyCount(driver, By.xpath("//*[@id='root']")))
	// {
	// System.out.println("LoginAtCheckout IsBusinessUser : "
	// +
	// driver.findElement(By.xpath("//*[@id='root']")).getAttribute("businessaccount"));
	// isBusinessUserflag =
	// driver.findElement(By.xpath("//*[@id='root']")).getAttribute("businessaccount")
	// .contains("true");
	// }
	//
	// System.out.println("IS_BUSINESSUSER=> " + isBusinessUserflag);
	//
	// return isBusinessUserflag;
	// }

	public static void SearchData() throws Throwable {
		try {
			String[] arraySearchElements = {};
			String criteria = PropertyLoader.getInstance().getProperty("QAPRODSearchMultipleItemsData");

			if (!criteria.isEmpty())
				arraySearchElements = criteria.split(",");

			// Collections.shuffle(Arrays.asList(arraySearchElements));
			//
			// searchCriteriaTextBox().clear();
			//
			// searchCriteriaTextBox().sendKeys(arraySearchElements[0]);
			//
			// SearchBtn();

			String strProduct = arraySearchElements[0];

			strProduct = "air";

			Reporter.log("Searching for Item=> " + strProduct);
			HomePage.enter_SearchBarTextBox(strProduct);

			HomePage.click_SearchBarButton();

			SearchResultPage.click_SearchedItemName(1);
			Thread.sleep(1000);

			Reporter.log("The Product clicked=> " + strProduct);
			//

			Reporter.log("Searching for " + arraySearchElements[0]);
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public Map<String, List<String>> SearchData(String ItemList) throws Throwable {

		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();
		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();

		String strItemNameOnPD = null;
		String strItemKeyOnPD = null;
		String strItemPrice = null;
		String strItemPriceOnPD = null;
		String strQtyOnPD = null;

		String criteria = null;
		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);
		} else {
			criteria = ItemList;
		}

		String[] arraySearchElements = {};
		// criteria =
		// PropertyLoader.getInstance().getProperty("QAPRODSearchMultipleItemsData");

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));
		searchCriteriaTextBox().clear();
		searchCriteriaTextBox().sendKeys(arraySearchElements[0]);
		SearchBtn();
		Reporter.log("Searching for " + arraySearchElements[0]);
		Thread.sleep(1000);

		// String[] bits = strItemKey.split(":");
		//
		// strItemKey = bits[bits.length - 1].toString().trim();
		//
		// String strPrice =
		// driver.findElement(By.xpath("//*[@id='grid']//*[@count='1']/div[3]/p[2]")).getText();
		//
		// if (strPrice.equalsIgnoreCase("SEE PRICE IN CART")) {
		// Reporter.log("Note=> Item Contains TAG of 'SEE PRICE IN CART' with
		// Quantity as strPackagedQty ");
		// } else {
		// strItemPrice =
		// String.valueOf( getNumericDollerAmount(strPrice));
		// }

		ProductBtn().click();
		Reporter.log("The Product link Clicked");

		strItemKeyOnPD = getItemKey_MainFromDescription().getText();
		String[] bits = strItemKeyOnPD.split(":");
		strItemKeyOnPD = bits[bits.length - 1].toString().trim();

		strItemNameOnPD = getProductTitleFromDescription().getText();

		strQtyOnPD = getProductQtyFromDescription().getAttribute("value");

		strItemPriceOnPD = getProductPriceFromDescription().getText();
		strItemPriceOnPD = String.valueOf(getNumericDollerAmount(strItemPriceOnPD));

		String strItemsInfor = " ItemPriceOnPD=>" + strItemPriceOnPD + " QtyOnPD=>" + strQtyOnPD + " ItemKeyOnPD=>"
				+ strItemKeyOnPD + "ItemNameOnPD=>" + strItemNameOnPD;
		System.out.println(strItemsInfor);
		Reporter.log(strItemsInfor);

		itemKeyList.add(strItemKeyOnPD);
		itemNameList.add(strItemNameOnPD);
		priceList.add(strItemPriceOnPD);
		qtyList.add(strQtyOnPD);

		@SuppressWarnings({ "rawtypes", "unchecked" })
		Map<String, List<String>> map = new HashMap();

		map.put("itemKeyList", itemKeyList);
		map.put("itemNameList", itemNameList);
		map.put("priceList", priceList);
		map.put("qtyList", qtyList);

		return map;
	}

	// public static void multipleItemsAddToCartEEEE() throws Throwable {
	// String searchKey = "magnet";
	// deleteAlItemsInShoppingCart();
	//
	// Map<String, List<String>> mapGetArrays = new HashMap<String,
	// List<String>>();
	//
	// mapGetArrays = multipleItemsAddToCart(searchKey, 2, 2);
	//
	// verifyItemsAtShoppingCart(mapGetArrays.get("itemKeyList"),
	// mapGetArrays.get("itemNameList"),
	// mapGetArrays.get("priceList"), mapGetArrays.get("qtyList"));
	// }

	public static void AddItemsAndCheckOut() throws Throwable {
		Reporter.log("Adding item into cart");
		multipleItemsAddToCart();

		Reporter.log("Clicking on 'checkOutAtViewCart' Btn");
		checkOutAtViewCartBtn();
	}

	public static void AddItemsAndCheckOut(String ItemList, int maxProductSearch, int inputItemQty) throws Throwable {
		Reporter.log("Adding item into cart");
		multipleItemsAddToCart(ItemList, maxProductSearch, inputItemQty);

		Reporter.log("Clicking on 'checkOutAtViewCart' Btn");
		checkOutAtViewCartBtn();
	}

	public static String getInputDataString() {
		String strItemKeyList = "INPUT-USA-QAPRODCommonSearchItemList";
		if (!ConstantMain.Is_CA_Locale) {
			strItemKeyList = "INPUT-USA-QAPRODCommonSearchItemList";
		} else {
			strItemKeyList = "INPUT-CA-QAPRODCommonSearchItemList";
		}
		return strItemKeyList;
	}

	public static String getInputDataStringDifferentItem() {
		String strItemKeyList = "INPUT-USA-QAPRODDifferent_TypeItemList";
		if (!ConstantMain.Is_CA_Locale) {
			strItemKeyList = "INPUT-USA-QAPRODDifferent_TypeItemList";
		} else {
			strItemKeyList = "INPUT-CA-QAPRODCommonSearchItemList";
		}
		return strItemKeyList;
	}

	public String getInputFreightCollectDataString() {
		String strItemKeyList = "INPUT-QAPRODCommonFreightCollectItemList";
		// if (!ConstantMain.Is_CA_Locale) {
		// strItemKeyList = "INPUT-QAPRODCommonFreightCollectItemList";
		// } else {
		// strItemKeyList = "INPUT-CA-QAPRODCommonSearchItemList";
		// }
		return strItemKeyList;
	}

	public String getInputFree_FreightDataString() {
		String strItemKeyList = "INPUT-QAPRODCommonFree_FreightItemList";
		// if (!ConstantMain.Is_CA_Locale) {
		// strItemKeyList = "INPUT-QAPRODCommonFreightCollectItemList";
		// } else {
		// strItemKeyList = "INPUT-CA-QAPRODCommonSearchItemList";
		// }
		return strItemKeyList;
	}

	public static String getInputFixedFreightDataString() {

		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Fixed_Freight_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Fixed_Freight_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Fixed_Freight_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Fixed_Freight_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Fixed_Freight_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Fixed_Freight_ItemList");
		}

		return strItemKeyList;
	}

	public static String getInputConsumableItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Consumable_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Consumable_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Consumable_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Consumable_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Consumable_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Consumable_ItemList");
		}
		return strItemKeyList;
	}

	public static String getInputPriceBreakItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Price_Break_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Price_Break_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Price_Break_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Price_Break_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Price_Break_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Price_Break_ItemList");
		}
		return strItemKeyList;
	}

	public static String getInputNonCancellableItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Non_Cancellable_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Non_Cancellable_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Non_Cancellable_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Non_Cancellable_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Non_Cancellable_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Non_Cancellable_ItemList");

		}
		return strItemKeyList;
	}

	public static String getInputNonCancellableNonReturnableItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");

		}
		return strItemKeyList;
	}

	public static String getInputLTLItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_LTL_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_LTL_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_LTL_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_LTL_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_LTL_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_LTL_ItemList");
		}
		return strItemKeyList;
	}

	public static String getInputAutoReorderItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_AutoReorder_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_AutoReorder_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_AutoReorder_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_AutoReorder_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_AutoReorder_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_AutoReorder_ItemList");

		}
		return strItemKeyList;
	}

	public static String getInputCustomCutItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_CustomCut_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_CustomCut_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_CustomCut_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_CustomCut_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_CustomCut_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_CustomCut_ItemList");
		}
		return strItemKeyList;
	}

	public String getInputCancellableCustomCutItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("");
		}
		return strItemKeyList;
	}

	public static String getInputWarrantyItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Warranty_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Warranty_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Warranty_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Warranty_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Warranty_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Warranty_ItemList");
		}
		return strItemKeyList;
	}

	public static String getInputCustomizeItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Customize_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Customize_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Customize_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Customize_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Customize_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Customize_ItemList");

		}
		return strItemKeyList;
	}

	public static String getInputPromotionalItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Promotional_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Promotional_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Promotional_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Promotional_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Promotional_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Promotional_ItemList");

		}
		return strItemKeyList;
	}

	public static String getInputClearanceItemDataString() {
		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Clearance_ItemList");

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Clearance_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Clearance_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Clearance_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Clearance_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Clearance_ItemList");
		}
		return strItemKeyList;
	}

	public static String getInputAddOnsItemDataString() {

		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_AddOns_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_AddOns_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_AddOns_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_AddOns_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_AddOns_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_AddOns_ItemList");
		}

		return strItemKeyList;
	}

	public static String getInputPackageItemDataString() {

		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Package_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Package_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Package_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Package_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Package_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Package_ItemList");
		}

		return strItemKeyList;
	}

	public static String getInputAssembledItemDataString() {

		String strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_USA_Assembled_ItemList");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_USA_Assembled_ItemList");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_UAT_CANADA_Assembled_ItemList");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_USA_Assembled_ItemList");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_QA_CANADA_Assembled_ItemList");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strItemKeyList = PropertyLoader.getInstance().getProperty("INPUT_PROD_CANADA_Assembled_ItemList");
		}

		return strItemKeyList;
	}

	public static Map<String, List<String>> multipleItemsAddToCart() throws Throwable {
		// String Item, int maxProductSearch, int inputItemQty
		// String ItemKeyList = "INPUT-USA-QAPRODCommonSearchItemList";
		String ItemKeyList = getInputDataString();
		int maxProductSearch = 2;
		int inputItemQty = 1;

		String criteria;
		Map<String, List<String>> mapGetArrays = new HashMap<String, List<String>>();
		mapGetArrays = multipleItemsAddToCart(ItemKeyList, maxProductSearch, inputItemQty);

		return mapGetArrays;
	}

	public static Map<String, List<String>> multipleItemsAddToCart(String ItemList, int maxProductSearch,
			int inputItemQty) throws Throwable {
		Reporter.log("Adding Item(s) into cart...");
		System.out.println("Adding Item(s) into cart...");

		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		int intListLength = 0;
		String criteria = null;

		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();
		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);
		} else {
			criteria = ItemList;
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;
		if (intListLength == 1)
			maxProductSearch = intListLength;

		int nItemCount = 1;
		looplbl: for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			searchCriteriaTextBox().clear();
			searchCriteriaTextBox().sendKeys(SearchElement);
			SearchBtn();
			Reporter.log(nItemCount + ". Searching and adding Item =======================START> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);

			List<WebElement> qallItemResults = null;
			boolean resultGridFound = isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='grid']"));

			if (resultGridFound) {
				foundItemList = foundItemList + "," + SearchElement;
				qallItemResults = getInstance().getDriver().findElements(By.xpath("//*[@id='grid'] //*[(@class='item')]"));

				String strItemName = null;
				String strItemKey = null;
				String itemPrice = null;
				String itemPriceOnAddedCart = null;
				String strQty, strQtyOnAddedCart = null;
				int nItemsCount = 0;
				int i = 1;

				for (WebElement trElement : qallItemResults) {

					String strPackagedPrice = "";
					int strPackagedQty = 0;
					boolean isItemNameExist = isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[@id='grid']//*[@count='" + i + "']"));

					if (isItemNameExist) {
						strItemName = trElement.findElement(By.xpath("//*[@id='grid']//*[@count='" + i + "']/div[2]/a"))
								.getText();

						strItemKey = trElement
								.findElement(By.xpath("//*[@id='grid']//*[@count='" + i + "']/div[2]/p[1]")).getText();

						String[] bits = strItemKey.split(":");

						strItemKey = bits[bits.length - 1].toString().trim();

						String strPrice = trElement
								.findElement(By.xpath("//*[@id='grid']//*[@count='" + i + "']/div[3]/p[2]")).getText();

						if (strPrice.equalsIgnoreCase("SEE PRICE IN CART")) {
							Reporter.log(
									"Note=> Item Contains TAG of 'SEE PRICE IN CART' with Quantity as strPackagedQty ");
						} else {
							itemPrice = String.valueOf(getNumericDollerAmount(strPrice));
						}

						Reporter.log("Clicking on Searched Item Name");
						getInstance().getDriver().findElement(By.xpath("//*[@id='grid']//*[@count='" + i + "']/div[2]/a")).click();

						Thread.sleep(1000);

						strQty = getQtyOnPDPage().getAttribute("value");

						if (inputItemQty != 1) {
							getQtyOnPDPage().clear();
							getQtyOnPDPage().sendKeys(String.valueOf(inputItemQty));
						}

						Reporter.log("Clicking on 'add To Cart' Button...");
						System.out.println("Clicking on 'add To Cart' Button...");
						addToCart();
						Thread.sleep(1000);
						// sandy changes
						// waitTillElementIsVisible(driver,
						// "xpath==//*[@id='add-cart-qty-main']", 10);
						waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='add-cart-qty-main']", 2);
						// waitTillElementIsVisible(driver,
						// "xpath==//*[@id='sticky-section']/section[2]/button",
						// 10);
						waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='sticky-section']/section[2]/button", 2);
						// boolean isItemPriceVisible =
						// waitTillElementIsVisible(driver,
						// "xpath==//span[contains(@id,'template-')]", 20);
						boolean isItemPriceVisible = waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==//span[contains(@id,'template-')]", 2);
						boolean isItemPriceDispalyed = getInstance().getDriver().findElement(By.xpath("//span[contains(@id,'template-')]"))
								.isDisplayed();

						if (isItemPriceVisible || isItemPriceDispalyed) {
							System.out.println("Waiting for Item price to be appeared...");
							strQtyOnAddedCart = getInstance().getDriver().findElement(By.xpath("//*[@id='add-cart-qty-main']")).getText();
							itemPriceOnAddedCart = getInstance().getDriver().findElement(By.xpath("//span[contains(@id,'template-')]"))
									.getText();
							itemPriceOnAddedCart = String.valueOf(getNumericDollerAmount(itemPriceOnAddedCart));

							String strMsg = "ItemKey=> " + strItemKey + "<br>ItemName=> " + strItemName
									+ "<br> ItemPriceOnAddedCart=> " + itemPriceOnAddedCart + "<br>QtyOnAddedCart=>"
									+ strQtyOnAddedCart;
							System.out.println(strMsg);
							Reporter.log("#----------------------------------#");
							Reporter.log(strMsg);

							itemKeyList.add(strItemKey);
							itemNameList.add(strItemName);
							priceList.add(itemPriceOnAddedCart);
							qtyList.add(strQtyOnAddedCart);
							System.out.println("ListAddedItem=> " + strItemKey);
						} else {
							System.out.println("Itme price appeared / displayed");
							// Assert.assertTrue(false, "Itme price appeared /
							// displayed ....");
						}

						if ((nItemCount < maxProductSearch) && (nItemCount > 0)) {
							tempItemFoundFlag = true;
							continueShoppingBtn().click();
							Reporter.log("' " + nItemCount + " ' " + strItemKey + " get added into Cart => '"
									+ strItemName + "' ");

							Reporter.log("#----------------------------------#");
							Reporter.log("Searching and adding Item ======================= END> " + SearchElement);
							Reporter.log(" ");
							Thread.sleep(1000);
							nItemCount++;
							break;
						} else {
							System.out.println("Around " + nItemCount + " item(s) were added to Cart");
							Reporter.log("Item get added into Cart => '" + strItemKey + "' ");
							Reporter.log("<br> Around '" + nItemCount
									+ "' items where added into 'Shopping Cart' Successfully");

							Reporter.log("Clicking on 'CheckOut' Btn at addtoCart Sidebar<br>");
							checkOutBtn();

							// WarrantyCostAddedAndRemovedPage.driver.navigate().refresh();
							// Thread.sleep(500);
							break looplbl;
						}
					}
					k++;
				}

			} else {
				Reporter.log(" SearchResults Doesn't Contains Item. Need to add another item ");
				System.out.println("SearchResults Doesn't Contains Item. Need to add another item");
				notFoundItemList = notFoundItemList + "," + SearchElement;
				Reporter.log(" Not Found ItemList=> " + notFoundItemList);
			}
		}

		System.out.println("Final Not Found ItemList=> " + notFoundItemList);
		Reporter.log("Final Not Found ItemList=> " + notFoundItemList);
		System.out.println("Final FoundItemList=> " + foundItemList);

		System.out.println("itemNameList.size()=>" + itemNameList.size() + "priceList.size()=>" + priceList.size()
				+ "qtyList.size()=>" + qtyList.size());

		@SuppressWarnings({ "rawtypes", "unchecked" })
		Map<String, List<String>> map = new HashMap();

		map.put("itemKeyList", itemKeyList);
		map.put("itemNameList", itemNameList);
		map.put("priceList", priceList);
		map.put("qtyList", qtyList);

		// Reporter.log("Verifying... Data at Shopping List");
		// verifyItemsAtShoppingCart(itemNameList, priceList, qtyList);
		return map;
	}

	public static Map<String, List<String>> getToProductDetailsPage(String ItemList, int maxProductSearch,
			int inputItemQty) throws Throwable {
		Reporter.log("Navigate to ProductDetails page...");
		System.out.println("Navigate to ProductDetails page...");

		String foundItemList = "", notFoundItemList = "";
		String SearchElement = null;
		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};
		int intListLength = 0;
		String criteria = null;
		ArrayList<String> itemKeyList = new ArrayList<String>();
		ArrayList<String> itemNameList = new ArrayList<String>();
		List<String> priceList = new ArrayList<String>();
		ArrayList<String> qtyList = new ArrayList<String>();

		if (ItemList.startsWith("INPUT")) {
			criteria = PropertyLoader.getInstance().getProperty(ItemList);
		} else {
			criteria = ItemList;
		}

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		Collections.shuffle(Arrays.asList(arraySearchElements));

		intListLength = arraySearchElements.length;
		if (intListLength == 1)
			maxProductSearch = intListLength;

		int nItemCount = 1;
		looplbl: for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			searchCriteriaTextBox().clear();
			searchCriteriaTextBox().sendKeys(SearchElement);
			SearchBtn();
			Reporter.log(nItemCount + ". Searching for item =======================> " + SearchElement);
			System.out.println("Searching for => " + SearchElement);

			List<WebElement> qallItemResults = null;
			boolean resultGridFound = isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='grid']"));

			if (resultGridFound) {
				foundItemList = foundItemList + "," + SearchElement;
				qallItemResults = getInstance().getDriver().findElements(By.xpath("//*[@id='grid'] //*[(@class='item')]"));

				String strItemName = null;
				String strItemKey = null;
				String itemPrice = null;

				String strItemKeyOnPDPage = null;
				String strItemNameOnPDPage = null;
				String itemPriceOnPDPage = null;
				String strQtyOnPDPage = null;

				String strQtyOnAddedCart = null;
				int nItemsCount = 0;
				int i = 1;

				for (WebElement trElement : qallItemResults) {

					String strPackagedPrice = "";
					int strPackagedQty = 0;
					boolean isItemNameExist = isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[@id='grid']//*[@count='" + i + "']"));

					if (isItemNameExist) {
						strItemName = trElement.findElement(By.xpath("//*[@id='grid']//*[@count='" + i + "']/div[2]/a"))
								.getText();

						strItemKey = trElement
								.findElement(By.xpath("//*[@id='grid']//*[@count='" + i + "']/div[2]/p[1]")).getText();

						String[] bits = strItemKey.split(":");

						strItemKey = bits[bits.length - 1].toString().trim();

						String strPrice = trElement
								.findElement(By.xpath("//*[@id='grid']//*[@count='" + i + "']/div[3]/p[2]")).getText();

						if (strPrice.equalsIgnoreCase("SEE PRICE IN CART")) {
							Reporter.log(
									"Note=> Item Contains TAG of 'SEE PRICE IN CART' with Quantity as strPackagedQty ");
						} else {
							itemPrice = String.valueOf(getNumericDollerAmount(strPrice));
						}

						Reporter.log("Clicking on " + i + " th 'Item Name' from Searched List");
						getInstance().getDriver().findElement(By.xpath("//*[@id='grid']//*[@count='" + i + "']/div[2]/a")).click();

						strQtyOnPDPage = getQtyOnPDPage().getAttribute("value");

						if (inputItemQty != 1) {
							getQtyOnPDPage().clear();
							getQtyOnPDPage().sendKeys(String.valueOf(inputItemQty));
						}

						strItemKeyOnPDPage = getInstance().getDriver().findElement(By.xpath("//*[@id='legacy']")).getText();
						String[] bits1 = strItemKey.split(":");
						strItemKeyOnPDPage = bits1[bits1.length - 1].toString().trim();

						String strItemPriceOnPDPage = getPriceOnPDPage().getText();

						String strItemNameOnPDPage1 = getInstance().getDriver().findElement(By.xpath("//*[@id='item-desc']")).getText();
						itemPriceOnPDPage = String.valueOf(getNumericDollerAmount(strItemPriceOnPDPage));

						System.out.println("strItemNameOnPDPage=>" + strItemNameOnPDPage1 + " itemPriceOnPDPage=>"
								+ itemPriceOnPDPage + " strQtyOnPDPage=>" + strQtyOnPDPage);

						Reporter.log("strItemNameOnPDPage=>" + strItemNameOnPDPage1 + " itemPriceOnPDPage=>"
								+ itemPriceOnPDPage + " strQtyOnPDPage=>" + strQtyOnPDPage);

						itemKeyList.add(strItemKey);
						itemNameList.add(strItemNameOnPDPage1);
						priceList.add(strItemNameOnPDPage1);

						qtyList.add(strQtyOnAddedCart);

						if ((nItemCount < maxProductSearch) && (nItemCount > 0)) {
							tempItemFoundFlag = true;
							// continueShoppingBtn().click();
							Reporter.log("' " + i + " ' " + strItemKey + " Prodcut Details page not found for => '"
									+ SearchElement + "' ");

							// Thread.sleep(1000);
							nItemCount++;
							break;
						} else {
							System.out.println("Product Details page Appeared with Item Key " + strItemKeyOnPDPage);
							Reporter.log("Product Details page Appeared with Item Key " + strItemKeyOnPDPage);

							break looplbl;
						}
					}
					i++;
				}

			} else {
				Reporter.log(" SearchResults Doesn't Contains Item. Need to add another item ");
				System.out.println("SearchResults Doesn't Contains Item. Need to add another item");
				notFoundItemList = notFoundItemList + "," + SearchElement;
			}
		}

		System.out.println("Final notFoundItemList=> " + notFoundItemList);
		System.out.println("Final FoundItemList=> " + foundItemList);

		System.out.println("itemNameList.size()=>" + itemNameList.size() + "priceList.size()=>" + priceList.size()
				+ "qtyList.size()=>" + qtyList.size());

		@SuppressWarnings({ "rawtypes", "unchecked" })
		Map<String, List<String>> map = new HashMap();

		map.put("itemKeyList", itemKeyList);
		map.put("itemNameList", itemNameList);
		map.put("priceList", priceList);
		map.put("qtyList", qtyList);

		return map;
	}

	public static WebElement getQtyOnPDPage() {
		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//input[@class='add-cart-qty number-only-input']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//input[@class='add-cart-qty number-only-input']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='custom-cut-item-qty']"));
		}
		return element;
	}

	public static WebElement getPriceOnPDPage() {
		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@class='price main']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@class='price main']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='cut-price']"));
		}
		return element;
	}

	public static WebElement HomePageItem() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='recommendations']/div/div[1]/div[1]/a"));

		return element;
	}

	public static void AddWarrentyItemWithExtendedService(int ratioButtonNo) {
		List<WebElement> allElements = getInstance().getDriver().findElements(By.xpath("//*[@id='warranty-plans-cart']/li"));

		int itemCnt = allElements.size();
		System.out.println(" itemCnt=>" + itemCnt);

		for (int i = 1; i < itemCnt; i++) {
			// System.out.println("allElements.get(" + i + ")=> " +
			// allElements.get(i));

			String strRadioBtnText = getInstance().getDriver()
					.findElement(By.xpath("//*[@id='warranty-plans-cart']/li[" + i + "]/label/span[2]")).getText();
			String strRadioBtnPrice = getInstance().getDriver()
					.findElement(By.xpath("//*[@id='warranty-plans-cart']/li[" + i + "]  //*[@class='price']"))
					.getText();

			System.out.println(" i=> " + i + "_" + strRadioBtnText + "  " + strRadioBtnPrice);

			if (i == ratioButtonNo) {
				getInstance().getDriver().findElement(By.xpath("//*[@id='warranty-plans-cart']/li[" + i + "] //*[@id='radio-graphic']"))
						.click();

				System.out.println(
						"Raidio Button '" + strRadioBtnText + "' with Price = " + strRadioBtnPrice + " selected ");
				Reporter.log("Raidio Button '" + strRadioBtnText + "' with Price = " + strRadioBtnPrice + " selected ");
				break;
			}
		}
	}

	public static void AddItemAtHomePage() throws Throwable {
		Reporter.log("Adding Item into cart");
		HomePageItem().click();
		Reporter.log("Clicking on 'Add to cart' Btn");
		addToCart();
		Reporter.log("Clicking on 'CheckOut' Btn");
		checkOutBtn();
	}

	public static void verifyItemsAtShoppingCart(List<String> tempItemKeyList, List<String> tempItemNameList,
			List<String> tempPriceList, List<String> tempQtyList) throws Throwable {

		Reporter.log("Verifying...Data at Shopping List");

		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='cart-btn']"))) {
			Reporter.log("Clicking on 'View Cart' button ");
			viewCart();
		}

		boolean isItemKeyMatched = false, isItemNameMatched = false, isPriceMatched = false, isQtyMatched = false,
				isSingleItemVerified = false, isAllItemVerified = false;
		String strRowElementItemKey = null, strRowElementName = null, strRowElementPrice = null,
				strRowElementQty = null;

		Iterator<String> itrItemKey, itrItemName, itrQty = null;
		Iterator<String> itrPrice = null;

		int arrayItemCnt = tempItemKeyList.size();

		itrItemKey = tempItemKeyList.iterator();
		itrItemName = tempItemNameList.iterator();
		itrPrice = tempPriceList.iterator();
		itrQty = tempQtyList.iterator();

		// Thread.sleep(1000);
		do {

			isAllItemVerified = false;
			List<WebElement> tr_collection_Review = getInstance().getDriver()
					.findElements(By.xpath("//*[@id='cart-items-container']/div"));
			// Reporter.log("NUMBER OF ROWS IN THIS TABLE = " +
			// rowCnt);
			int rowCnt = tr_collection_Review.size();
			System.out.println("NUMBER OF ROWS IN THIS TABLE => " + rowCnt);
			// Reporter.log("rowCnt=> " + rowCnt);
			Assert.assertTrue(rowCnt > 0, "Shopping Cart Item count(i.e. '" + rowCnt + "') must be nonZero number");

			int row_num, col_num;
			row_num = 1;

			String strItemKey = itrItemKey.next();
			String strName = itrItemName.next();
			String strPrice = itrPrice.next();
			String strQty = itrQty.next();
			// String strItemNumber = null;
			for (WebElement trElement : tr_collection_Review) {

				strRowElementItemKey = trElement
						.findElement(By.xpath("//*[@id='cart-item-" + row_num + "']//div[2]/p[1]")).getText();

				strRowElementItemKey = trElement
						.findElement(
								By.xpath("//*[@id='cart-item-" + row_num + "'] //*[contains(@class,'item-number')]"))
						.getText();

				strRowElementName = trElement.findElement(By.xpath("//*[@id='cart-item-" + row_num + "']//div[2]/a"))
						.getText();
				strRowElementPrice = trElement
						.findElement(By.xpath("//*[@id='cart-item-" + row_num + "'] //*[contains(@id,'price')]"))
						.getText();
				double dblRowElementPrice = getNumericDollerAmount(strRowElementPrice);

				strRowElementQty = trElement
						.findElement(By.xpath("//*[@id='cart-item-" + row_num + "'] //*[contains(@id,'qty-fld')]"))
						.getAttribute("value");
				int intRowElementQty = Integer.valueOf(strRowElementQty);

				if (intRowElementQty > 1) {
					System.out.println("Row Element Qty =>  " + intRowElementQty);
					// Reporter.log("Row Element Qty => " + intRowElementQty);
					dblRowElementPrice = dblRowElementPrice * intRowElementQty;
				}
				strRowElementPrice = String.valueOf(dblRowElementPrice);

				isItemKeyMatched = strRowElementItemKey.toLowerCase().contains(strItemKey.toString().toLowerCase());
				isItemNameMatched = strRowElementName.toLowerCase().contains(strName.toString().toLowerCase());
				isPriceMatched = strRowElementPrice.toLowerCase().contains(strPrice.toString().toLowerCase());
				isQtyMatched = strRowElementQty.toLowerCase().contains(strQty.toString().toLowerCase());

				System.out.println("Verification for Row No---------------------------->" + row_num);
				System.out.println("======================> Comparing Items START");
				System.out.println("ItemKey===========> " + strItemKey + "\nRowElementItemKey=> " + strRowElementItemKey
						+ " <br> isItemKeyMatched=> " + isItemKeyMatched);
				System.out.println("Name==============> " + strName + "\nRowElementName====> " + strRowElementName
						+ " <br> isItemNameMatched=> " + isItemNameMatched);
				System.out.println("Price=============> " + strPrice + "\nRowElementPrice===> " + strRowElementPrice
						+ " <br> isPriceMatched=> " + isPriceMatched);
				System.out.println("Qty===============> " + strQty + "\nRowElementQty=====> " + strRowElementQty
						+ " <br> isQtyMatched=> " + isQtyMatched);
				System.out.println("======================> Comparing Items END");

				if (isItemKeyMatched && isItemNameMatched && isPriceMatched && isQtyMatched && rowCnt > 0) {
					Reporter.log("row_num=> " + row_num + " ::  Item '" + strItemKey + "' found & Verified");
					isSingleItemVerified = true;
					break;
				} else {
					// if (!(rowCnt > 0))
					System.out.println("Item 'Not Found' in 'Shopping Cart' for this Search-Round==> " + row_num);
					isSingleItemVerified = false;
				}
				rowCnt--;
				row_num++;
			}

			isAllItemVerified = isAllItemVerified || isSingleItemVerified;
			System.out.println("isAllItemVerified=> " + isAllItemVerified + " isSingleItemVerified=> "
					+ isSingleItemVerified + " rowCnt=> " + rowCnt);

			if (!isAllItemVerified) { // && !(rowCnt > 0)

				// Reporter.log("======================> Comparing Items Failed
				// ");
				// Reporter.log("ItemKey===========> " + strItemKey +
				// "<br>RowElementItemKey=> " + strRowElementItemKey
				// + " <br> isItemKeyMatched=> " + isItemKeyMatched);
				// Reporter.log("Name==============> " + strName +
				// "<br>RowElementName====> " + strRowElementName
				// + " <br> isItemNameMatched=> " + isItemNameMatched);
				// Reporter.log("Price=============> " + strPrice +
				// "<br>RowElementPrice===> " + strRowElementPrice
				// + " <br> isPriceMatched=> " + isPriceMatched);
				// Reporter.log("Qty===============> " + strQty +
				// "<br>RowElementQty=====> " + strRowElementQty
				// + " <br> isQtyMatched=> " + isQtyMatched);
				// Reporter.log("======================> Comparing Items Failed
				// END");
				Reporter.log("row_num=> " + row_num + " ::  Item '" + strItemKey + "' Not Verified. Check Screenshot");
				Assert.assertTrue(isAllItemVerified, "Added Cart Item matched with ShoppingCarts items");
			}

			arrayItemCnt--;

		} while (itrItemName.hasNext() && (arrayItemCnt > 0) && isAllItemVerified);

		System.out.println("Try with next input  item");
	}

	public static void verifyItemsAtReviewOrderAtCompleteOrderPage(List<String> tempItemKeyList,
			List<String> tempItemNameList, List<String> tempPriceList, List<String> tempQtyList)
			throws InterruptedException {

		Reporter.log("Verifying... Data at 'Order Review'");

		boolean isItemKeyMatched = false, isItemNameMatched = false, isPriceMatched = false, isQtyMatched = false,
				isSingleItemVerified = false, isAllItemVerified = false;
		String strRowElementItemKey = null, strRowElementName = null, strRowElementPrice = null,
				strRowElementQty = null;

		Iterator<String> itrItemKey, itrItemName, itrQty = null;
		Iterator<String> itrPrice = null;

		itrItemKey = tempItemKeyList.iterator();
		itrItemName = tempItemNameList.iterator();
		itrPrice = tempPriceList.iterator();
		itrQty = tempQtyList.iterator();

		int arrayItemCnt = tempItemNameList.size();

		do {
			isAllItemVerified = false;
			List<WebElement> tr_collection_Review = getInstance().getDriver()
					.findElements(By.xpath("//*[@id='multi-shipping']/div[2]/div"));

			int rowCnt = tr_collection_Review.size();
			System.out.println("NUMBER OF ROWS IN THIS TABLE => " + rowCnt);

			int row_num, col_num;
			row_num = 1;

			String strItemKey = itrItemKey.next();
			String strName = itrItemName.next();
			String strPrice = itrPrice.next();
			String strQty = itrQty.next();

			for (WebElement trElement : tr_collection_Review) {

				strRowElementItemKey = trElement
						.findElement(
								By.xpath("//*[@id='grp-name-" + row_num + "'] //*[contains(@class,'item-number')]"))
						.getText();

				strRowElementName = trElement.findElement(By.xpath("//*[@id='grp-name-" + row_num + "']/div[2]/p[1]"))
						.getText();
				strRowElementPrice = trElement
						.findElement(By.xpath("//*[@id='grp-name-" + row_num + "'] //*[contains(@class,'price')]"))
						.getText();
				strRowElementQty = trElement
						.findElement(By
								.xpath("//*[@id='grp-name-" + row_num + "'] //*[contains(@id,'qty-" + row_num + "')]"))
						.getText();

				isItemKeyMatched = strRowElementName.toLowerCase().contains(strItemKey.toString().toLowerCase());
				isItemNameMatched = strRowElementName.toLowerCase().contains(strName.toString().toLowerCase());
				isPriceMatched = strRowElementPrice.toLowerCase().contains(strPrice.toString().toLowerCase());
				isQtyMatched = strRowElementQty.toLowerCase().contains(strQty.toString().toLowerCase());

				System.out.println("Verification for Row No---------------------------->" + rowCnt);
				System.out.println("=================>");

				System.out.println("Comparing strRowElementName=> " + strRowElementName + " strItemKey======>"
						+ strItemKey + "<br> isItemKeyMatched=> " + isItemKeyMatched);

				System.out.println("Comparing strRowElementName=> " + strRowElementName + " strName======>" + strName
						+ "<br> isItemNameMatched=> " + isItemNameMatched);
				System.out.println("Comparing strRowElementPrice=> " + strRowElementPrice + " strPrice=> " + strPrice
						+ "<br> isPriceMatched=> " + isPriceMatched);
				System.out.println("Comparing strRowElementQty=> " + strRowElementQty + " strQty=>" + strQty
						+ "<br> isQtyMatched=> " + isQtyMatched);
				System.out.println("=================>");
				if (isItemKeyMatched && isItemNameMatched && isPriceMatched && isQtyMatched && rowCnt > 0) {
					Reporter.log("Item found & Verified => " + strItemKey);

					isSingleItemVerified = true;
					break;
				} else {
					// if (!(rowCnt > 0))
					System.out.println("Item 'Not Found' in Shopping Cart");

					isSingleItemVerified = false;
				}
				rowCnt--;
				row_num++;
			}
			System.out.println("isSingleItemVerified=> " + isSingleItemVerified + " rowCnt=> " + rowCnt);

			if (isSingleItemVerified && !(rowCnt > 0)) {
				Reporter.log("Comparing strRowElementName=> " + strRowElementName + " strItemKey======>" + strItemKey
						+ "<br> isItemKeyMatched=> " + isItemKeyMatched);

				Reporter.log("Comparing strRowElementName=> " + strRowElementName + " strName=> " + strName
						+ "<br> isItemNameMatched=> " + isItemNameMatched);
				Reporter.log("Comparing strRowElementPrice=> " + strRowElementPrice + " strPrice=> " + strPrice
						+ "<br> isPriceMatched=> " + isPriceMatched);
				Reporter.log("Comparing strRowElementQty=> " + strRowElementQty + " strQty=> " + strQty
						+ "<br> isQtyMatched=> " + isQtyMatched);

				Assert.assertTrue(isSingleItemVerified, "Item doesnt matched with ShoppingCart");
				// && rowCnt > 0
			}
			isAllItemVerified = isSingleItemVerified;
			arrayItemCnt--;

		} while (itrItemName.hasNext() && (arrayItemCnt > 0));
		System.out.println("Try with next input item");
		Reporter.log("Data at Review Order were verifed ");

	}

	public static WebElement searchCriteriaTextBox() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='search-input']");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-input']"));
		return element;
	}

	public static WebElement SearchBtn() throws Throwable {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='search-btn']"); // *[@id='search-btn']
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-btn']"));
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement ProductBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='grid']//*[@count='1']/div[2]/a"));
		Log.info("the product btn is found");
		return element;
	}

	public static void getDataFromQuickOrder(String strProduct, String strQty) {
		quickOrder1().click();
		Reporter.log("The quick order button is clicked");

		itemNumberTxtBox().sendKeys(strProduct);
		Reporter.log("The item key has been enetered =" + strProduct);
		quantityTxtBox().sendKeys(strQty);
		Reporter.log("The quantity has been entered =" + strQty);

		addItemsToCartbtn().click();
		Reporter.log("The add Items to cart button has been clicked");
	}

	public static WebElement quickOrder1() {
		element = getInstance().getDriver().findElement(By.linkText("Quick Order"));

		Log.info("quick order link is found");
		return element;

	}

	public static WebElement itemNumberTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='quickOrderHeader_item1']"));
		Log.info("the item number textbox is found");
		return element;
	}

	public static WebElement quantityTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='quickOrderHeader_qty1']"));
		element.clear();
		Log.info("the quantity text box  is found");
		return element;
	}

	public static WebElement addItemsToCartbtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='quick_order']/div/input"));
		Log.info("the Add items to cart button is found");
		return element;
	}

	public static WebElement searchTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-input']"));
		Log.info("the search  text box is found");
		return element;
	}

	public static WebElement searchBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-btn']"));
		Log.info("the searchBtn  btn is found");
		return element;
	}

	public static WebElement firstDataInSearched() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='info']/a"));
		Log.info("the Data is found");
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	// public String retrieveCookieValue(String strKey) {
	//
	// HttpRequest request = this.getThreadLocalRequest();
	// Cookie[] cookies = request.getCookies();
	//
	// String cookieValue = null;
	//
	// // Get cookie value
	// if (cookies != null) {
	//
	// for (int i = 0; i < cookies.length; i++) {
	// if (cookies[i].getName().equals(strKey)) {
	// cookieValue = cookies[i].getValue();
	// }
	// }
	// }
	// return cookieValue;
	// }

	// public String retrieveCookieValue1(String strKey) {
	//
	// Cookie[] cookies = request.getCookies();
	//
	// if (cookies != null) {
	// for (Cookie cookie : cookies) {
	// if (cookie.getName().equals("cookieName")) {
	// // do something
	// // value can be retrieved using #cookie.getValue()
	// }
	// }
	// }
	// }
	// // GEC Web 2.0 on test fail take screenshot
	// public static void onTestFailureTakeScreenshot(WebDriver driver,
	// ITestResult tr) {
	//
	// // File screenshot = new File("screenshots" + File.separator +
	// // System.currentTimeMillis() + "_" + tr.getName() + ".png");
	// File screenshot = new File(
	// "screenshots" + File.separator + System.currentTimeMillis() + "_" +
	// tr.getName() + ".jpeg");
	// if (!screenshot.exists()) {
	// new File(screenshot.getParent()).mkdirs();
	// try {
	// screenshot.createNewFile();
	// } catch (IOException e) {
	// e.printStackTrace();
	// }
	// }
	// try {
	// new FileOutputStream(screenshot)
	// .write(((TakesScreenshot)
	// SeleniumContext.getWebDriver()).getScreenshotAs(OutputType.BYTES));
	// } catch (FileNotFoundException e) {
	// e.printStackTrace();
	// } catch (IOException e) {
	// e.printStackTrace();
	// }
	//
	// System.out.println("Written screenshot to " +
	// screenshot.getAbsolutePath());
	// // check any dialog box is present if present close that box (FORESEE
	// // Dialog)
	// CommonMethodsFunctional.checkForForeSeeDialog(SeleniumContext.getWebDriver());
	// }

	private HttpRequest getThreadLocalRequest() {
		// TODO Auto-generated method stub
		return null;
	}

	// GEC WEB 2.0 - Verify breadcrumbs text
	public static boolean isBreadcrumbsMatched(WebDriver driver, String expectedBreadcrumbsText) {
		// WebElement elementBreadcrumb =
		// driver.findElement(By.xpath(".//*[@id='tab_body']//div[@class='breadcrumbs']"));
		// WebElement elementBreadcrumb =
		// driver.findElement(By.className("breadcrumbs"));
		WebElement elementBreadcrumb = driver.findElement(By.xpath(".//*[contains(@class,'breadcrumb')]"));
		if (elementBreadcrumb.getText().contains(expectedBreadcrumbsText)) {
			return true;
		} else {
			return false;
		}
	}

	public static void clearCookies(WebDriver driver) {
		driver.manage().deleteAllCookies();
	}

	// GEC Web 2.0 Wait till the attribute value not matched
	public static void waitWhileElementHasAttributeValue(WebDriver driver, String locator, String attribute,
			String value) {
		while (!driver.findElement(LocatorStrategy.getLocatorMethod(locator)).getAttribute(attribute).contains(value)) {
			int timeout = 10;
			if (timeout > 0) {
				timeout--;
				try {
					System.out.println(attribute + "\t" + value);
					Thread.sleep(1000);
				} catch (Throwable e) {

				}
			}
		}
	}

	public static  boolean waitTillElementIsVisible(WebDriver driver, String locator, int maxTime)
			throws ParseException {
		int timeout = maxTime;
		boolean isLocatorDisplayed = false;
		getCurrentDateTimeMMDDYYYYHHMMSS();
		do {
			if (timeout > 0) {
				String strMsg = " Wait for element=> " + locator + " maxTime=> " + maxTime + " timeout=> " + timeout;
				System.out.println(strMsg);
				// Reporter.log(strMsg);
				try {
					Thread.sleep(100);
					System.out.println("100 ms Wait Used");
					// Reporter.log("100 ms Wait Used");
					isLocatorDisplayed = isElementPresent(driver, LocatorStrategy.getLocatorMethod(locator));
					System.out.println("100 ms Wait Used & isLocatorDisplayed=> " + isLocatorDisplayed);
				} catch (Throwable e) {
				}
				timeout--;
			} else {
				System.out.println(
						"Finally existing loop as wait timeout From maxTime => " + maxTime + "to ... " + timeout);
				break;
			}
		} while (!isLocatorDisplayed);

		getCurrentDateTimeMMDDYYYYHHMMSS();
		return isLocatorDisplayed;
	}

	public static boolean waitTillMultipleElementIsVisible(WebDriver driver, String locators, int maxTime) {
		int intListLength = 0;
		// String criteria = null;
		String[] arraySearchElements = {};
		String singleLocator = "";
		int timeout = 1;
		if (!locators.isEmpty())
			arraySearchElements = locators.split("╧");

		intListLength = arraySearchElements.length;
		int nItemCount = 1;
		boolean isLocatorDisplayed = false;
		for (int k = 0; k < intListLength; k++) {
			singleLocator = arraySearchElements[k];
			timeout = maxTime;
			do {
				if (timeout > 0) {
					String strMsg = "Wait for singleLocator=> " + singleLocator + " maxTime=> " + maxTime
							+ " timeout=> " + timeout;
					System.out.println(strMsg);
					// Reporter.log(strMsg);
					try {
						Thread.sleep(100);
						// System.out.println("100 ms Wait Used");
						// Reporter.log("Wait Used");
						isLocatorDisplayed = isElementPresent(driver, LocatorStrategy.getLocatorMethod(singleLocator));
						System.out.println("100 ms Wait Used=> " + isLocatorDisplayed);
					} catch (Throwable e) {
					}
					timeout--;
				} else {
					System.out.println("Finally existing loop as wait timeout");
					break;
				}

			} while (!isLocatorDisplayed);

			if (isLocatorDisplayed)
				break;

		}
		return isLocatorDisplayed;

	}

	public static boolean isElementPresent(WebDriver driver, By by) {
		boolean flag = false;
		try {

			flag = driver.findElement(by).isDisplayed();

			if (flag) {
				flag = true;
			} else {
				flag = false;
			}
			return flag;
		} catch (Exception e) {
			return false;
		}
	}

	// Wait for text value is updated
	public  boolean waitForElementVisible(WebDriver driver, final WebElement expectedElement) {
		boolean returnFlag = false;
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			@Override
			public  Boolean apply(WebDriver driver) {
				// return ((JavascriptExecutor)driver).executeScript("return
				// document.readyState").equals("complete");

				boolean isElementExist = expectedElement.isDisplayed();
				System.out.println("isElement " + expectedElement + " Exist :" + isElementExist);
				if (isElementExist) {
					isElementExist = true;
				} else {
					isElementExist = false;
				}
				return isElementExist;
			}
		};
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			wait.until(expectation);
		} catch (Throwable error) {
			Assert.assertFalse(false, "Timeout waiting for List Load Request to complete.");
		}
		return returnFlag;
	}

	// GEC Web 2.0 Verify that attribute value not matched
	public static boolean isElementHasAttributeValue(WebDriver driver, By by, String attribute, String value) {
		if (driver.findElement(by).getAttribute(attribute).contains(value)) {
			return true;
		}
		return false;
	}

	// Wait for image load
	public static void waitForImageLoaded(WebDriver driver, final WebElement imageElement) {
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			@Override
			public  Boolean apply(WebDriver driver) {
				return (Boolean) ((JavascriptExecutor) driver).executeScript(
						"return arguments[0].complete && typeof arguments[0].naturalWidth != \"undefined\" && arguments[0].naturalWidth > 0",
						imageElement);
				// Boolean isImageLoaded = (Boolean)
				// ((JavascriptExecutor)driver).executeScript("return
				// arguments[0].complete && typeof arguments[0].naturalWidth !=
				// \"undefined\" && arguments[0].naturalWidth > 0",
				// imageElement);
			}
		};
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		Wait<WebDriver> wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			wait.until(expectation);
		} catch (Throwable error) {
			Assert.assertFalse(false, "Timeout waiting for Page Load Request to complete.");
		}
	}

	/**
	 * Returns a pseudo-random number between min and max, inclusive. The
	 * difference between min and max can be at most
	 * <code>Integer.MAX_VALUE - 1</code>.
	 *
	 * @param min
	 *            Minimum value
	 * @param max
	 *            Maximum value. Must be greater than min.
	 * @return Integer between min and max, inclusive.
	 * @see java.util.Random#nextInt(int)
	 */

	@SuppressWarnings("null")
	public int randInt(int min, int max) {

		// NOTE: This will (intentionally) not run as written so that folks
		// copy-pasting have to think about how to initialize their
		// Random instance. Initialization of the Random instance is outside
		// the main scope of the question, but some decent options are to have
		// a field that is initialized once and then re-used as needed or to
		// use ThreadLocalRandom (if using at least Java 1.7).
		//
		// In particular, do NOT do 'Random rand = new Random()' here or you
		// will not get very good / not very random results.
		Random rand = null;

		// nextInt is normally exclusive of the top value,
		// so add 1 to make it inclusive
		int randomNum = rand.nextInt((max - min) + 1) + min;

		return randomNum;
	}

	public static int getRandomInt(int min, int max) {
		// Usually this can be a field rather than a method variable
		int randomNum = 1;

		Random rand = new Random();
		// nextInt is normally exclusive of the top value,
		// so add 1 to make it inclusive
		// int randomNum = rand.nextInt((max - min) + 1) + min;
		if (max > min) {
			randomNum = rand.nextInt((max - min) + 1) + min;
			System.out.println("random number = > " + randomNum);

		} else {
			randomNum = 1;
		}

		return randomNum;
	}

	public static int getRandomWithExclusion(int start, int end, int[] exclude) {
		Random rnd = new Random();
		int random = start + rnd.nextInt(end - start + 1 - exclude.length);
		for (int ex : exclude) {
			if (random < ex) {
				break;
			}
			random++;
		}
		return random;
	}

	public static double round(double value, int places) {
		if (places < 0)
			throw new IllegalArgumentException();

		long factor = (long) Math.pow(10, places);
		value = value * factor;
		long tmp = Math.round(value);
		return (double) tmp / factor;
	}

	public static boolean compareDoubleValues(double value1, double value2) {
		boolean flagComapareDoubles = false;
		double epsilon = 0.000001d;
		System.out
				.println("Comparing double value1=> '" + Math.round(value1) + "' With value2=> " + Math.round(value2));
		Reporter.log("Comparing double value1=> '" + Math.round(value1) + "' With value2=> " + Math.round(value2));

		double total = Math.abs(value1 - value2);
		flagComapareDoubles = (total < epsilon);
		System.out.println("flagComapareDoubles=> " + flagComapareDoubles);

		return flagComapareDoubles;
	}

	public int nextIntInRangeButExclude(int start, int end, int[] excludes) {
		Random rnd = new Random();
		int rangeLength = end - start - excludes.length;
		int randomInt = rnd.nextInt(rangeLength) + start;

		for (int i = 0; i < excludes.length; i++) {
			if (excludes[i] > randomInt) {
				return randomInt;
			}
			randomInt++;
		}
		return randomInt;

	}

	/**
	 * Generate random string of length x
	 * 
	 * @return
	 */
	public static String getMixedRandomString(int length) {
		String result = new BigInteger(Long.SIZE * length, random).toString(32);
		return result.substring(0, length);
	}

	public static String getPlaneRandomString(int length) {
		String result = new BigInteger(Long.SIZE * length, random).toString(32);
		return result.replaceAll("\\d", "").substring(0, length);
	}

	public static String getPlaneRandomNumber(int length) {
		String result = new BigInteger(Long.SIZE * length, random).toString(32);
		return result.replaceAll("[^0-9]", "").substring(0, length);
	}

	public static String getStringTrimmingSpaces(String inputString) {
		String strStringWithoutSpaces = inputString.replaceAll("\\s+", "");
		System.out.println("Input String : " + inputString);
		System.out.println("Input String Without Spaces : " + strStringWithoutSpaces);
		return strStringWithoutSpaces;
	}

	public static String getRandomString_CurrentSS(int length) {

		String result = new BigInteger(Long.SIZE * length, random).toString(32);
		return result.substring(0, length) + getCurrentSS();

	}

	public static String getShortMonthName(int monthNumber) {
		String output = Month.of(monthNumber).getDisplayName(TextStyle.SHORT, Locale.US);
		return output;
	}

	public static String getCurrentDateTime() {
		String timeStamp = new SimpleDateFormat("MMddyyyyHHmmss").format(Calendar.getInstance().getTime());
		return timeStamp;
	}

	public static String getCurrentDateTimeMMDDHHSS() {
		String timeStamp = new SimpleDateFormat("MMddhhss").format(Calendar.getInstance().getTime());
		return timeStamp;
	}

	public static String getCurrentDateTimeMMDDSS() {
		String timeStamp = new SimpleDateFormat("MMddss").format(Calendar.getInstance().getTime());
		return timeStamp;
	}

	public static String getCurrentDateTimeMMDDHHMMSS() {
		String timeStamp = new SimpleDateFormat("MMddhhmmss").format(Calendar.getInstance().getTime());
		return timeStamp;
	}

	public static  String getCurrentSS() {
		String timeStamp = new SimpleDateFormat("MMddss").format(Calendar.getInstance().getTime());
		return timeStamp;
	}

	public static String getCurrentDateTimeHHMM() {
		String timeStamp = new SimpleDateFormat("MMddyyyyHHmm").format(Calendar.getInstance().getTime());
		return timeStamp;
	}

	public static String getCurrentDateMMDDYYYY() {
		String timeStamp = new SimpleDateFormat("MMddyyyy").format(Calendar.getInstance().getTime());
		return timeStamp;
	}

	public static String getCurrentDateMMYYYY() {
		String timeStamp = new SimpleDateFormat("MMyyyy").format(Calendar.getInstance().getTime());
		return timeStamp;
	}

	public static Date   getCurrentDateTimeMMDDYYYYHHMMSS() throws ParseException {
		SimpleDateFormat timeStampFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
		String timeStampFormat1 = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss").format(Calendar.getInstance().getTime());
		Date returnDateStamp = timeStampFormat.parse(timeStampFormat1);
		// String strTime = returnDateStamp.getHours() + ":" +
		// returnDateStamp.getMinutes() + ":"
		// + returnDateStamp.getSeconds();
		// System.out.println("TimeStampHHMMSS ==> " + strTime);
		// Reporter.log("TimeStampHHMMSS ==> " + strTime);
		return returnDateStamp;
	}

	public String getCurrentDirectoryPath() {
		String timeStamp = new SimpleDateFormat("MMddyyyy").format(Calendar.getInstance().getTime());
		return timeStamp;
	}

	public static boolean deleteDir(File dir) {
		if (dir.isDirectory()) {
			String[] children = dir.list();
			for (int i = 0; i < children.length; i++) {
				boolean success = deleteDir(new File(dir, children[i]));

				if (!success) {
					return false;
				}
			}
		}
		// System.out.println("The directory is deleted.");
		return dir.delete();
	}

	public static boolean deleteFile(File file) {
		if (file.isFile()) {

			boolean success = file.delete();
			if (!success) {
				return false;
			}
		} // System.out.println("The file is deleted.");
		return file.delete();
	}

	public static boolean isLinkExist(WebDriver driver, String strStringInBody) {
		WebElement bodyTag = driver.findElement(By.tagName("tbody"));
		if (bodyTag.getText().contains(strStringInBody)) {
			System.out.println("Found << " + strStringInBody + " >>");
			return true;
		}
		return false;
	}

	public static boolean isImageLoaded(WebDriver driver, WebElement imageElement) {
		Boolean isImageLoaded = (Boolean) ((JavascriptExecutor) driver).executeScript(
				"return arguments[0].complete && typeof arguments[0].naturalWidth != \"undefined\" && arguments[0].naturalWidth > 0",
				imageElement);
		if (isImageLoaded) {
			System.out.println("Image is present");
		} else {
			System.out.println("Image is not present");
		}

		return isImageLoaded;
	}

	// Wait for attribute load
	public static void waitForAttributeValueChanged(WebDriver driver, final String previousAttributeValue,
			final WebElement element, final String attribute) {
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver driver) {
				// return ((JavascriptExecutor)driver).executeScript("return
				// document.readyState").equals("complete");
				String updatedText = element.getAttribute(attribute);
				// System.out.println(updatedText);
				return !updatedText.equals(previousAttributeValue);
			}
		};
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			wait.until(expectation);
		} catch (Throwable error) {
			Assert.assertFalse(false, "Timeout waiting for Request to complete.");
		}
	}

	// Wait for text value is updated
	public static void waitForTextUpdate(WebDriver driver, final String previousText,
			final WebElement expectedTextElement) {
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			@Override
			public  Boolean apply(WebDriver driver) {
				// return ((JavascriptExecutor)driver).executeScript("return
				// document.readyState").equals("complete");

				String updatedText = expectedTextElement.getText();
				System.out.println("updatedText :" + updatedText);
				if (updatedText.equals("")) {
					return false;
				} else {
					return !updatedText.equals(previousText);
				}
			}
		};
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			wait.until(expectation);
		} catch (Throwable error) {
			Assert.assertFalse(false, "Timeout waiting for List Load Request to complete.");
		}
	}

	public static boolean isLoginLogoutLinkAvailable(String strFlag) throws Throwable {
		boolean isWebSiteLaunchedFlag = false;
		boolean flag = false;
		do {
			isWebSiteLaunchedFlag = waitForElementToBePresent(getInstance().getDriver(),
					By.xpath("//*[contains(@id,'page')]//*[contains(text(),'Log ')]"), 1000);
			String strLoginLogout = getInstance().getDriver()
					.findElement(By.xpath("//*[contains(@id,'page')]//*[contains(text(),'Log ')]")).getText();
			if (strLoginLogout.equalsIgnoreCase(strFlag)) {
				flag = true;
				System.out.println(strFlag + " Link Available");
			} else {
				flag = false;
			}
			System.out.println("LoginLogoutLinkAvailable for " + strFlag + " => " + flag);
		} while (!isWebSiteLaunchedFlag);

		return flag;
	}

	public static boolean waitForElementToBePresent(WebDriver driver, By by, int waitInMilliSeconds) throws Throwable {
		// WebDriver driver = getDriver();
		boolean flag = false;
		int wait = waitInMilliSeconds;
		int iterations = (wait / 250);
		long startmilliSec = System.currentTimeMillis();
		// System.out.println("startmilliSec " + startmilliSec);
		for (int i = 0; i < iterations; i++) {

			System.out.println(
					" WaitTIme Counter=> " + (System.currentTimeMillis() - startmilliSec) + " > wait=> " + wait);

			if ((System.currentTimeMillis() - startmilliSec) > wait) {
				flag = false;
			}
			List<WebElement> elements = driver.findElements(by);
			if (elements != null && elements.size() > 0) {
				flag = true;
				break;
			}
			Thread.sleep(50);
		}
		return flag;
	}

	public static boolean customizeTimer(int waitInSeconds) throws Throwable {
		System.out.println("Waiting Time in sec =>  " + waitInSeconds);
		String startTime = getCurrentDateTime();
		System.out.println("startTime=> " + startTime);
		boolean flag = false;
		int waitInMilliSeconds = waitInSeconds * 1000;
		long t = System.currentTimeMillis();
		long end = t + waitInMilliSeconds;
		while (System.currentTimeMillis() < end) {
			// System.out.println(" System.currentTimeMillis()=> " +
			// System.currentTimeMillis() + " end=> " + end
			// + " flag=> " + (System.currentTimeMillis() < end));
			// pause to avoid churning
			Thread.sleep(50);
		}
		String endTime = getCurrentDateTime();
		System.out.println("  EndTime=> " + endTime);

		return flag;
	}

	public static boolean isStringExist(String s) {
		return (s == null || s.equals(""));
	}

	public String selectRandomStringValue(String aToZ) {
		Random rand = new Random();
		StringBuilder res = new StringBuilder();
		for (int i = 0; i < aToZ.length() + 2; i++) {
			int randIndex = rand.nextInt(aToZ.length());
			res.append(aToZ.charAt(randIndex));
		}
		return res.toString();
	}

	public String closeAlertAndGetItsText(WebDriver driver) {
		try {
			Alert alert = driver.switchTo().alert();
			if (acceptNextAlert) {
				alert.accept();
			} else {
				alert.dismiss();
			}
			return alert.getText();
		} finally {
			acceptNextAlert = true;
		}
	}

	public static boolean isAlertPresent(WebDriver driver) {
		try {
			driver.switchTo().alert();
			return true;
		} // try
		catch (NoAlertPresentException Ex) {
			return false;
		} // catch
	}

	public static void handleMultipleWindows(WebDriver driver, String windowURL) {
		Set<String> windows = driver.getWindowHandles();
		for (String window : windows) {
			driver.switchTo().window(window);
			if (driver.getCurrentUrl().contains(windowURL)) {
				return;
			}
		}
	}

	public static void closeWindows(WebDriver driver, String windowTitle) {
		Set<String> windows = driver.getWindowHandles();
		for (String window : windows) {
			driver.switchTo().window(window);
			if (driver.getTitle().equalsIgnoreCase(windowTitle)) {
				driver.close();
			}
		}
	}

	public static boolean isListEquals(List<String> listString, List<WebElement> listElement) {
		String stringElement = null;

		if (listString.size() != listElement.size()) {
			return false;
		}
		// System.out.println("-----------------------------");
		for (int i = 0; i < listString.size(); i++) {
			stringElement = listElement.get(i).getText();
			if (stringElement.contains("*")) {
				stringElement = stringElement.replaceAll("\\* Please Note: This Item Is Not Returnable.", "");
				stringElement = stringElement.trim();
			}

			if (stringElement.contains("Sold in packages of")) {
				stringElement = stringElement.substring(0, stringElement.length() - 1);
				stringElement = stringElement.replaceAll("\\Sold in packages of", "");
				stringElement = stringElement.trim();
			}

			if (!listString.get(i).trim().contains(stringElement.trim())) {
				System.out.println(listString.get(i));
				System.out.println(listElement.get(i).getText());
				return false;
			}
		}
		return true;
	}

	public static boolean isStringListEqualsWebElementList(List<String> listString, List<WebElement> listElement) {
		String stringElement = null;
		// String stringMyElement = null;
		if (listString.size() != listElement.size()) {
			return false;
		}
		// System.out.println("-----------------------------");
		for (int i = 0; i < listString.size(); i++) {
			stringElement = listElement.get(i).getText();
			if (stringElement.contains("*")) {
				stringElement = stringElement.replaceAll("\\* Please Note: This Item Is Not Returnable.", "");
				stringElement = stringElement.trim();
			}

			if (stringElement.contains("Sold in packages of")) {
				stringElement = stringElement.substring(0, stringElement.length() - 1);
				stringElement = stringElement.replaceAll("\\Sold in packages of", "");
				stringElement = stringElement.trim();
			}

			if (!listString.get(i).trim().contains(stringElement.trim())) {
				System.out.println(listString.get(i));
				System.out.println(listElement.get(i).getText());
				return false;
			}
		}
		return true;
	}

	// GEC Web 2.0 Compare 2 string list are matched
	public static boolean isStringListEquals(List<String> listString1, List<String> listString2) {
		int counter = 0;

		if (listString1.size() != listString2.size()) {
			return false;
		}
		// System.out.println("-----------------------------");
		for (String listStringBBB : listString1) {
			if (listString2.contains(listStringBBB)) {
				counter++;
			}
		}
		if (listString1.size() == counter) {
			return true;
		} else {
			return false;
		}
	}

	// check that list contains string
	public static boolean containsStringListWithString(List<WebElement> stringElements, String selectedElement) {
		for (WebElement stringElement : stringElements) {
			if (stringElement.getText().contains(selectedElement)) {
				return true;
			}
		}
		return false;
	}

	public static boolean isElementTextEquals(WebElement element, String string1) {
		if (element.getText().trim().contains(string1)) {
			return true;
		} else {
			return false;
		}
	}

	public ArrayList<String> getReversed(ArrayList<String> original) {
		ArrayList<String> copy = new ArrayList<String>(original);
		Collections.reverse(copy);
		return copy;
	}

	public static String getStringAfterSplitWith(String slittingString, String delimeter, int returnStringIndex) {
		ArrayList<String> stringList = new ArrayList<String>(Arrays.asList(slittingString.split(delimeter)));
		/*
		 * for(int i=0;i<stringList.size();i++) {
		 * System.out.println(stringList.get(i)); }
		 * System.out.println("------------------------------");
		 */
		return stringList.get(returnStringIndex);
	}

//	public  ExpectedCondition<Boolean> somethingIsPresent(By[] locators) {
//		final By[] finalLocators = locators;
//		return new ExpectedCondition<Boolean>() {
//			@Override
//			public  Boolean apply(WebDriver driver) {
//				boolean found = false;
//				for (By locator : finalLocators) {
//					if (isElementPresent(driver, locator)) {
//						found = true;
//						break;
//					}
//				}
//				return new Boolean(found);
//			}
//		};
//	}

	public static void waitForAjax(WebDriver driver, int timeoutInSeconds) {
		System.out.println("Checking active ajax calls by calling jquery.active");
		try {
			if (driver instanceof JavascriptExecutor) {
				JavascriptExecutor jsDriver = (JavascriptExecutor) driver;

				for (int i = 0; i < timeoutInSeconds; i++) {
					Object numberOfAjaxConnections = jsDriver.executeScript("return jQuery.active");
					// return should be a number
					if (numberOfAjaxConnections instanceof Long) {
						Long n = (Long) numberOfAjaxConnections;
						System.out.println("Number of active jquery ajax calls: " + n);
						if (n.longValue() == 0L) {
							break;
						}
					}
					Thread.sleep(1000);
				}
			} else {
				System.out.println("Web driver: " + driver + " cannot execute javascript");
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void runJS(WebDriver driver, String jsToRun) {
		// logger.debug("Running custom java script: " + jsToRun);
		((JavascriptExecutor) driver).executeScript(jsToRun);
	}

	public static void scrollTo(WebElement e) {
		JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
		js.executeAsyncScript("arguments[0].scrollIntoView(true)", e);
		js.executeAsyncScript("window.scrollBy(0,-150)");
	}

	public static void scrollWindowUntilElementVisibleUsingJavaScript(WebDriver driver, By byPathToscrolled)
			throws Throwable {
		try {
			if (isElementPresentbyCount(driver, byPathToscrolled)) {
				Thread.sleep(1000);
				WebElement element = driver.findElement(byPathToscrolled);
				List<WebElement> AllSearchElements = driver.findElements(byPathToscrolled);
				for (WebElement SearchElement : AllSearchElements) {
					// ((JavascriptExecutor)
					// driver).executeScript("arguments[0].scrollIntoView(false);",
					// SearchElement);
					// ((JavascriptExecutor)
					// driver).executeScript("arguments[0].scrollIntoView(false);",
					// SearchElement);
					JavascriptExecutor j = (JavascriptExecutor) driver;
					j.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'})", element);
				}
				Thread.sleep(1000);
			}
		} catch (Exception ex) {
			throw new Exception("Couldn't scroll to the requested element");
		}
	}

	public static void scrollWindow_UntilElementVisible_JavaScript(WebDriver driver, By byPathToscrolled) {
		try {
			if (isElementPresent(driver, byPathToscrolled)) {
				WebElement element = driver.findElement(byPathToscrolled);
				List<WebElement> AllSearchElements = driver.findElements(byPathToscrolled);
				for (WebElement SearchElement : AllSearchElements) {
					JavascriptExecutor j = (JavascriptExecutor) driver;
					j.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'})", element);
				}
				Thread.sleep(1000);
			} else {
				System.out.println("Item not FOund");
			}

		} catch (Exception ex) {
			// throw new Exception("Couldn't scroll to the requested element");
		}
	}

	public static void scrollWindow_Dynamic_UntilElementVisible_JavaScript(WebDriver driver, By byPathToscrolled) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		try {

			long lastHeight = ((Number) js.executeScript("return document.body.scrollHeight")).longValue();
			while (true) {
				((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
				Thread.sleep(2000);

				long newHeight = ((Number) js.executeScript("return document.body.scrollHeight")).longValue();
				if (newHeight == lastHeight) {
					break;
				}
				lastHeight = newHeight;
			}

			if (isElementPresent(driver, byPathToscrolled)) {
				WebElement element = driver.findElement(byPathToscrolled);
				List<WebElement> AllSearchElements = driver.findElements(byPathToscrolled);
				for (WebElement SearchElement : AllSearchElements) {
					JavascriptExecutor j = (JavascriptExecutor) driver;
					j.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'})", element);
				}
				Thread.sleep(1000);
			} else {
				System.out.println("Item not FOund");
			}

		} catch (Exception ex) {
			// throw new Exception("Couldn't scroll to the requested element");
		}
	}

	// public static void
	// scrollWindowUntilElementVisibleUsingJavaScript(WebDriver driver, By
	// byPathToscrolled)
	// throws Throwable {
	// try {
	// if (isElementPresentbyCount(driver, byPathToscrolled)) {
	//
	// // System.out.println("Maximizing Window before Scrolling... ");
	// // driver.manage().window().maximize();
	//
	// Thread.sleep(1000);
	//
	// // customMaximiseWindow(driver);
	//
	// WebElement element = driver.findElement(byPathToscrolled);
	// Point p = element.getLocation();
	//
	// List<WebElement> AllSearchElements =
	// driver.findElements(byPathToscrolled);
	//
	// for (WebElement SearchElement : AllSearchElements) {
	//
	// ((JavascriptExecutor)
	// driver).executeScript("arguments[0].scrollIntoView(false);",
	// SearchElement);
	// // ((JavascriptExecutor)
	// // driver).executeScript("window.scrollBy(0," + (p.getY()) +
	// // ");");
	// // ((JavascriptExecutor)
	// // driver).executeScript("window.scrollBy(" + (p.getX()) +
	// // ",0);");
	// ((JavascriptExecutor)
	// driver).executeScript("arguments[0].scrollIntoView(false);",
	// SearchElement);
	// }
	//
	// Thread.sleep(1000);
	// // System.out.println("Item Found" + byElementToscrolled);
	// // Reporter.log("Item Found" + byElementToscrolled);
	// }
	// } catch (Exception ex) {
	// throw new Exception("Couldn't scroll to the requested element");
	// }
	// }

	public static void scrollWindowUntilElementVisible(WebDriver driver, WebElement element) throws Exception {
		try {
			Thread.sleep(100);
			// ((JavascriptExecutor)
			// driver).executeScript("arguments[0].scrollIntoView(true);",
			// element);
			((JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'})", element);
			Thread.sleep(400);
		} catch (Exception ex) {
			throw new Exception("Couldn't scroll to the requested element");
		}
	}

	public  static void scrollWindowUntilElementVisible(WebDriver driver, By byPathToscrolled) throws Exception {
		try {
			if (isElementPresent(driver, byPathToscrolled)) {
				WebElement element = driver.findElement(byPathToscrolled);
				Point p = element.getLocation();
				((JavascriptExecutor) driver).executeScript("window.scrollBy(0," + (p.getY()) + " );");
				((JavascriptExecutor) driver).executeScript("window.scrollBy(" + (p.getX()) + " , 0);");

			}
		} catch (Exception ex) {
			throw new Exception("Couldn't scroll to the requested element");
		}
	}

	public static void customMaximiseWindow(WebDriver driver) throws Throwable {
		Thread.sleep(1000);

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		int intScreenWidth = Integer.parseInt(jse.executeScript("return screen.availWidth").toString());
		int intScreenHeight = Integer.parseInt(jse.executeScript("return screen.availHeight").toString());

		System.out.println("screenWidth=> " + intScreenWidth + " screenHeight=> " + intScreenHeight);
		// Reporter.log("screenWidth=> " + screenWidth + " screenHeight=> " +
		// screenHeight);
		// Thread.sleep(1000);
		System.out.println("Custom Maximizing Window ");
		Thread.sleep(1000);
		Dimension d = new Dimension(intScreenWidth, intScreenHeight);
		driver.manage().window().setSize(d);

		Thread.sleep(2000);
	}

	public static void ForciblyClickElement(WebDriver driver, WebElement element) throws Throwable {
		try {
			Thread.sleep(100);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", element);
			Thread.sleep(100);
			((JavascriptExecutor) driver).executeScript("arguments[0].click()", element);
			// Reporter.log("Forcibly Click on Element");
			Thread.sleep(100);
		} catch (Exception ex) {
			throw new Exception("Couldn't scroll to the requested element");
		}
	}

	public static void ForciblySendKeys(WebDriver driver, WebElement element) throws Throwable {
		try {
			Thread.sleep(200);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", element);
			Thread.sleep(200);
			((JavascriptExecutor) driver).executeScript("arguments[0].value='123';", element);
			// Reporter.log("Forcibly Click on Element");
			Thread.sleep(300);
		} catch (Exception ex) {
			throw new Exception("Couldn't scroll to the requested element");
		}
	}

	public static void ForciblygetText(WebDriver driver, WebElement element) throws Throwable {
		try {
			Thread.sleep(200);
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(false);", element);
			Thread.sleep(200);
			((JavascriptExecutor) driver).executeScript("arguments[0].value='123';", element);
			// Reporter.log("Forcibly Click on Element");
			Thread.sleep(300);
		} catch (Exception ex) {
			throw new Exception("Couldn't scroll to the requested element");
		}
	}

	// JavascriptExecutor js = (JavascriptExecutor)driver;
	// js.executeScript("document.getElementById('s').value='Avinash Mishra';");

	// public Map<String, Object> unmatchedString(String firstString, String
	// secondString){

	// public static WebElement getElementByXpath(String path) {
	// return document.evaluate(path, document, null,
	// XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;
	// }

	public String unmatchedString(String firstString, String secondString) {
		String tempFirst = "";
		String tempSecond = "";
		// Map<String, Object> unmatchedStringMap = new HashMap<String,
		// Object>();
		int maxSize = ((firstString.length() > secondString.length()) ? (firstString.length())
				: (secondString.length()));
		for (int i = 0; i < maxSize; i++) {
			if (i >= secondString.length()) {
				tempFirst += firstString.charAt(i);
			} else if (i >= firstString.length()) {
				tempSecond += secondString.charAt(i);
			} else if (firstString.charAt(i) != secondString.charAt(i)) {
				tempFirst += firstString.charAt(i);
				tempSecond += secondString.charAt(i);
			}
		}
		firstString = tempFirst;
		secondString = tempSecond;
		System.out.println("Final characters for FIRST not matching in second are" + firstString);
		System.out.println("Final characters for SECOND not matching in first are" + secondString);
		String unmatchedString = firstString + secondString;
		System.out.println("Unmatched string is" + unmatchedString);
		// unmatchedStringMap.put("firstUnmatchedString",firstString );
		// unmatchedStringMap.put("secondUnmatchedString",secondString );

		// return unmatchedStringMap;
		return unmatchedString;
	}

	public static void SelectCalenderDateByLocator(WebDriver driver, By locator, String inputDate)
			throws InterruptedException {
		// TODO Auto-generated method stub
		String dateToSet = "1916-16-12";

		getTargetMonthDayYear(inputDate);
		// getCurrentMonthDayYear(locator);
		// System.out.println("Current Date=>" + currenttMonth + "/" +
		// currenttDate + "/" + currenttYear);

		System.out.println(
				"inputDate==> " + inputDate + " Taget Date=> " + targetMonth + "/" + targetDay + "/" + targetYear);
		calculateToHowManyMonthToJump();
		// System.out.println(jumMonthBy);
		// System.out.println(increment);

		do {
			driver.findElement(locator).click();

			for (int i = 0; i < jumMonthBy; i++) {
				if (increment) {
					// System.out.print("Incre=>" + i);
					driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/a[2]/span")).click();
				} else {
					// System.out.print(" Deccre=>" + i);
					driver.findElement(By.xpath("//*[@id='ui-datepicker-div']/div/a[1]/span")).click();

				}
			}
			Thread.sleep(1000);
			boolean flatTargetDay = false;

			do {
				WebElement datepicker = driver.findElement(By.xpath("//*[@id='ui-datepicker-div']"));
				// WebElement tempDate =
				// datepicker.findElement(By.linkText(String.valueOf(targetDay)));

				if (isElementPresentbyWait(getInstance().getDriver(), By.linkText(String.valueOf(targetDay)))) {
					datepicker.findElement(By.linkText(String.valueOf(targetDay))).click();
					flatTargetDay = true;
				} else {
					targetDay--;
					flatTargetDay = false;
				}
			} while (!flatTargetDay);

		} while (driver.findElement(locator).getAttribute("value").contains("Date"));

	}

	public static String getCurrentDate() {
		String timeStamp = new SimpleDateFormat("MMddyyyy").format(Calendar.getInstance().getTime());
		timeStamp = new SimpleDateFormat("MM/dd/yyyy").format(new Date());
		DateFormat df = new SimpleDateFormat("MM/dd/yyyy");
		return timeStamp;
	}

	public static void getCurrentMonthDayYear() {
		// String dateString = "08/03/2017";

		String dateString = getCurrentDate().toString().trim();

		int firstIndex = dateString.indexOf("/");
		int lastIndex = dateString.lastIndexOf("/");

		String month = dateString.substring(0, firstIndex);
		currentMonth = Integer.parseInt(month);

		String day = dateString.substring(firstIndex + 1, lastIndex);
		currentDate = Integer.parseInt(day);

		String year = dateString.substring(lastIndex + 1, dateString.length());
		currentYear = Integer.parseInt(year);
	}

	public static void getStartMonthDayYear(String dateString) {
		// String dateString = "08/03/2017";

		// dateString = getCurrentDate().toString().trim();

		int firstIndex = dateString.indexOf("/");
		int lastIndex = dateString.lastIndexOf("/");

		String month = dateString.substring(0, firstIndex);
		startMonth = Integer.parseInt(month);

		String day = dateString.substring(firstIndex + 1, lastIndex);
		startDay = Integer.parseInt(day);

		String year = dateString.substring(lastIndex + 1, dateString.length());
		startYear = Integer.parseInt(year);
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

	@SuppressWarnings({ "deprecation", "static-access" })
	public String subtract_months_from_date(String str) {
		String strDate = null;
		Calendar calendarDate = new GregorianCalendar();
		getTargetMonthDayYear(str);

		Date currentCalenderDate = new Date(currentYear, currentMonth, currentDate);
		Date targetDateforSelect = new Date(targetYear, targetMonth, targetDay);

		if (str == null) {
			getTargetMonthDayYear(getCurrentDate());
			currentCalenderDate = new Date(currentYear, currentMonth, currentDate);
		} else {
			getTargetMonthDayYear(str);
			targetDateforSelect = new Date(targetYear, targetMonth, targetDay);
		}

		Calendar superBowlXLV = Calendar.getInstance();
		superBowlXLV.set(targetYear, targetMonth, targetDay, 0, 0);

		Calendar numberFour = Calendar.getInstance();
		numberFour.add(superBowlXLV.MONTH, -1);

		SimpleDateFormat dateFormatter = new SimpleDateFormat("MM/dd/yyyy");
		// System.out.println(dateFormatter.format(numberFour.getTime()));
		strDate = dateFormatter.format(numberFour.getTime()).toString();
		return strDate;
	}

	@SuppressWarnings("deprecation")
	public static void calculateToHowManyMonthToJump() {
		Date currentCalenderDate = new Date(currentYear, currentMonth, currentDate);
		Date targetDateforSelect = new Date(targetYear, targetMonth, targetDay);

		Calendar calendarDate = new GregorianCalendar();
		calendarDate.setTime(currentCalenderDate);
		Calendar endCalendar = new GregorianCalendar();
		endCalendar.setTime(targetDateforSelect);

		int diffYear = endCalendar.get(Calendar.YEAR) - calendarDate.get(Calendar.YEAR);
		int diffMonth = diffYear * 12 + endCalendar.get(Calendar.MONTH) - calendarDate.get(Calendar.MONTH);

		if (diffMonth < 0) {
			diffMonth *= -1;
		}

		if (targetYear - currentYear > 0) {
			montfromYear = targetYear - currentYear;
			// System.out.println("True => " + montfromYear);
		} else {
			montfromYear = currentYear - targetYear;
			// System.out.println("Else=> " + montfromYear);
		}

		if ((targetYear - currentYear > 0) && (targetMonth - currentMonth) > 0) {
			jumMonthBy = targetMonth - currentMonth;
			jumMonthBy = diffMonth;
			// System.out.println("I");
			increment = true;

		} else {
			jumMonthBy = currentMonth - targetMonth;
			jumMonthBy = diffMonth;
			// System.out.println("D");
			increment = false;
		}
	}

	public static void LoginAndContinueClick() throws Throwable {
		try {
			// String userName = "@globalindustrial.com";
			// String password = "newuser1" ;
			String userName = PropertyLoader.getInstance().getProperty("PropUserName");
			String password = PropertyLoader.getInstance().getProperty("PropPassword");

			LoginAndContinueClick(userName, password);

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void LoginAndContinueClick(String userName, String password) throws Throwable {
		try {

			String strPostLoginAccountSettingsText = "";
			boolean isPostLoginAccountSettingsTextMatched = false;
			boolean isLoginAtCheckout = false;
			boolean isAcctNotFoundMsgExist = false;
			boolean isPaypalLoginWindowExist = false;
			boolean isglobalCreditCardLoginExist = false;

			String getCurrentUrl = getInstance().getDriver().getCurrentUrl();
			System.out.println("getCurrentUrl=> " + getCurrentUrl);

			boolean isLoginLinkAvailable = false;
			Reporter.log("Verifying 'Login' Process with '" + userName + " / " + password + "'");

			if (getCurrentUrl.contains("checkout"))
				isLoginAtCheckout = true;

			System.out.println("LoginAtCheckout=> " + isLoginAtCheckout);
			Reporter.log("LoginAtCheckout=> " + isLoginAtCheckout);

			if (isLoginAtCheckout) {
				System.out.println("Login At Checkout...");
			} else {

				if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='account-sign-in-out']"))) {
					accountTab();
					isLoginLinkAvailable = true;
				}

				if (!isuserLoggedIn()) {
					if (isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[contains(@id,'page')]//*[contains(text(),'Log ')]"))) {
						Reporter.log("'Log In' Link found... ");
						logInLink();
					}
				}
			}

			if (!isuserLoggedIn()) {

				if (!ConstantMain.Is_CA_Locale) {

					waitForLoad(getInstance().getDriver());
					userNameTxtBox().sendKeys(userName);
					passwordTxtBox().sendKeys(Keys.TAB);

					waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='no-account-msg']", 1);

					boolean isNoAccMsgText = isElementPresentbyWait(getInstance().getDriver(),
							By.xpath("//*[@id=//*[@id='no-account-msg']"));
					isAcctNotFoundMsgExist = noAccountFoundText().getText().trim().contains("not associated");

					passwordTxtBox().sendKeys(password);

					int cnt = 5;
					boolean isAcctSettingsORCompleteOrderPageExist = false;
					do {
						System.out.println("cntCommon=> " + cnt);
						loginBtn();
						System.out.println("'Login' BUTTON Clicked ");
						if (cnt > 0) {
							System.out.println("cnt thread Hit=> " + cnt);
							Thread.sleep(500);
						}
						cnt--;
						// isAcctSettingsORCompleteOrderPageExist =
						// waitTillMultipleElementIsVisible(driver,
						// "xpath==//*[@class='complete-btn']", 5);

						isAcctSettingsORCompleteOrderPageExist = waitTillMultipleElementIsVisible(
								getInstance().getDriver(),
								"xpath==//*[@id='acct-settings']/h4╧xpath==//*[@class='complete-btn']", 2);

						handling_Video_Frame();
						System.out.println("Video screen handled successfully");

					} while (!(isAcctSettingsORCompleteOrderPageExist) && cnt > 0);

					System.out.println("'Login' BUTTON Clicked ");

					Reporter.log("isAcctNotFoundMsgExist=>" + isAcctNotFoundMsgExist);

				} else {

					Reporter.log("Entering Username...=> " + userName);
					waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='email-address-find']", 2);
					userNameTxtBox_CA().sendKeys(userName);

					int cnt = 15;
					// sandy changes
					// waitTillElementIsVisible(driver,
					// "xpath==//*[@id='sign-in'] //*[@class='continue']", 5
					while (waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='sign-in'] //*[@class='continue']", 2)
							&& cnt > 0) {

						System.out.println("cntCommon=> " + cnt);
						signInContinueFirstBtn();
						Thread.sleep(200);
						if (cnt > 10) {
							System.out.println("cnt thread Hit=> " + cnt);
							Thread.sleep(1000);
						}
						// Thread.sleep(200);
						cnt--;
					}

					passwordTxtBoxFor_Canada().sendKeys(password);
					logInContinueSecondBtn();
					waitForLoad(getInstance().getDriver());
				}

				Reporter.log("Verifying Post-login Screen...");
				if (!isAcctNotFoundMsgExist) {
					boolean flagCompleteOrderBtnExist = false;
					boolean flagPostLoginAccountSettingsTextLoaded = false;

					Thread.sleep(1000);
					if (!isLoginAtCheckout) {
						System.out.println("Normal Login=> " + !isLoginAtCheckout);
						Reporter.log("Normal Login=> " + !isLoginAtCheckout);

						flagPostLoginAccountSettingsTextLoaded = isElementPresentbyWait(getInstance().getDriver(),
								By.xpath("//*[@id='acct-settings']/h4"));
						// sandy changes
						// waitTillElementIsVisible(driver,
						// "xpath==//*[@id='acct-settings']/h4", 6);
						waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='acct-settings']/h4", 2);
						// strPostLoginAccountSettingsText =
						// LoginActionPage.postLoginWelcomeText().getText();
						// strPostLoginLogOutText = logOutLink().getText();
						isPostLoginAccountSettingsTextMatched = strPostLoginAccountSettingsText
								.contains("Account Settings");

					} else {
						System.out.println("LoginAtCheckout=> " + isLoginAtCheckout);
						Reporter.log("LoginAtCheckout=> " + isLoginAtCheckout);
						flagCompleteOrderBtnExist = isElementPresentbyWait(getInstance().getDriver(),
								By.xpath("//*[@class='complete-btn']"));
						// sandy changes
						// waitTillElementIsVisible(driver,
						// "xpath==//*[@class='complete-btn']", 15);
						waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='complete-btn']", 2);
					}

					if (isPostLoginAccountSettingsTextMatched || flagCompleteOrderBtnExist) {
						System.out.println("User '" + userName + "' 'Logged In'Successfully");
						Reporter.log("User '" + userName + "' 'Logged In' Successfully");
					} else {
						Assert.assertTrue(false, " User 'Logged in' Successfully");
					}

				} else {
					System.out.println("SignUp Process...");
					Assert.assertTrue(!isAcctNotFoundMsgExist, " 'User' Registered to site");
				}

				ConstantMain.IS_BUSINESSUSER = isBusinessUser();
				Reporter.log("IS BUSINESSUSER => " + String.valueOf(ConstantMain.IS_BUSINESSUSER).toUpperCase());

				Thread.sleep(500);
				Reporter.log("SignIn Action is successfully perfomred");
			} else {
				System.out.print("User is already 'Logged IN' ");
				Reporter.log("User is already 'Logged IN' ");
			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void LoginAtCheckoutForPayment(String userName, String password) throws Throwable {
		try {

			boolean isLoginAtCheckout = false;
			boolean isAcctNotFoundMsgExist = false;
			boolean isPaypalLoginWindowExist = false;
			boolean isglobalCreditCardLoginExist = false;

			String getCurrentUrl = getInstance().getDriver().getCurrentUrl();
			System.out.println("getCurrentUrl=> " + getCurrentUrl);

			boolean isLoginLinkAvailable = false;
			Reporter.log("Verifying 'Login' Process with '" + userName + " / " + password + "'");

			if (getCurrentUrl.contains("checkout"))
				isLoginAtCheckout = true;

			System.out.println("LoginAtCheckout=> " + isLoginAtCheckout);
			Reporter.log("LoginAtCheckout=> " + isLoginAtCheckout);

			if (isLoginAtCheckout) {
				System.out.println("Login At Checkout...");
			} else {

				if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='account-sign-in-out']"))) {
					accountTab();
					isLoginLinkAvailable = true;

				}
			}

			if (!isuserLoggedIn()) {

				if (!ConstantMain.Is_CA_Locale) {

					waitForLoad(getInstance().getDriver());
					userNameTxtBox().sendKeys(userName);
					passwordTxtBox().sendKeys(Keys.TAB);

					waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='no-account-msg']", 1);

					boolean isNoAccMsgText = isElementPresentbyWait(getInstance().getDriver(),
							By.xpath("//*[@id=//*[@id='no-account-msg']"));
					isAcctNotFoundMsgExist = noAccountFoundText().getText().trim().contains("not associated");

					passwordTxtBox().sendKeys(password);

					Reporter.log("Clicking on Login button ");
					loginBtn();

				} else {

					Reporter.log("Entering Username...=> " + userName);
					waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='email-address-find']", 2);
					userNameTxtBox_CA().sendKeys(userName);

					int cnt = 15;
					// sandy changes
					// waitTillElementIsVisible(driver,
					// "xpath==//*[@id='sign-in'] //*[@class='continue']", 5
					while (waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='sign-in'] //*[@class='continue']", 2)
							&& cnt > 0) {

						System.out.println("cntCommon=> " + cnt);
						signInContinueFirstBtn();
						Thread.sleep(200);
						if (cnt > 10) {
							System.out.println("cnt thread Hit=> " + cnt);
							Thread.sleep(1000);
						}
						// Thread.sleep(200);
						cnt--;
					}

					passwordTxtBoxFor_Canada().sendKeys(password);
					logInContinueSecondBtn();
					waitForLoad(getInstance().getDriver());
				}

				Reporter.log("Verifying Post-login Screen...");
				isPaypalLoginWindowExist = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='email']", 3);
				isglobalCreditCardLoginExist = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='cardNumber']", 3);

				if (isPaypalLoginWindowExist || isglobalCreditCardLoginExist) {
					// Reporter.log("SignIn Action is after checkout
					// successfully perfomred");
					System.out.println("User '" + userName + "' 'Logged In'Successfully");
					Reporter.log("User '" + userName + "' 'Logged In' Successfully");
				} else {
					Assert.assertTrue(false, " User 'Logged in' Successfully");
				}

			}

			else {
				System.out.print("User is already 'Logged IN' ");
				Reporter.log("User is already 'Logged IN' ");
			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void handling_Video_Frame() throws Throwable {
		System.out.println("Handling video screen if Exist... ");
		if (waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='vjs_video_3']", 1)) {

			Thread.sleep(1000);

			boolean isVideoFrameVisible = false;
			WebElement element = getInstance().getDriver().findElement(By.xpath("//*[@id='vjs_video_3']"));
			Point p = element.getLocation();
			int X_Point = Integer.valueOf(p.getX());
			int Y_Point = Integer.valueOf(p.getY());
			System.out.println("BEFORE MOVE X_Point=> " + X_Point / 3 + " Y_Point=> " + (Y_Point + Y_Point));
			int cntVideo = 5;
			do {
				Robot bot = new Robot();
				bot.mouseMove(Y_Point / 3, (Y_Point + Y_Point));
				System.out.println("AFTER MOVED X_Point=> " + X_Point / 3 + " Y_Point=> " + (Y_Point + Y_Point));

				// Thread.sleep(1000);
				// bot.mousePress(InputEvent.BUTTON1_MASK);
				// Thread.sleep(500);
				// bot.mouseRelease(InputEvent.BUTTON1_MASK);
				// Thread.sleep(500);

				if (getInstance().getDriver().findElement(By.xpath("//*[@id='search-input']")).isDisplayed()) {

					element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-input']"));
					JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
					((JavascriptExecutor) getInstance().getDriver()).executeScript("arguments[0].click()", element);

					Actions action = new Actions(getInstance().getDriver());
					element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-input']"));
					action.moveToElement(element).click().build().perform();
					action.moveToElement(element).click().build().perform();
					// sandy changes
					// isVideoFrameVisible = waitTillElementIsVisible(driver,
					// "xpath==//*[@id='vjs_video_3']", 5);
					isVideoFrameVisible = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='vjs_video_3']", 2);
					System.out.println("Element Clicked");

					if (isVideoFrameVisible)
						System.out.println("Video screen handled successfully");

				} else {
					System.out.println("Element Not Clicked");
				}

				// if (waitTillElementIsVisible(driver,
				// "xpath==//*[@id='vjs_video_3']", 5)) {
				// isVideoFrameVisible =
				// driver.findElement(By.xpath("//*[@id='vjs_video_3']")).isDisplayed();
				// }

				System.out.println("Counter=> " + cntVideo + " isVideoFrameVisible=> " + isVideoFrameVisible);
				// Reporter.log("Counter=> " + cntVideo + "
				// isVideoFrameVisible=> " + isVideoFrameVisible);

				cntVideo--;

			} while (isVideoFrameVisible && cntVideo > 0);

		}
		System.out.println("Video screen handled");
	}

	public static void LoginAndContinueClick_QAMS(String userName, String password) throws Throwable {
		try {

			getInstance().getDriver().findElement(By.xpath("//*[@id='page-container']/header/nav[1]/ul/li[2]/a[1]")).click();

			Thread.sleep(2000);

			if (!isuserLoggedIn()) {
				// Reporter.log("Login with Passed Parameters=> " + userName + "
				// / " + password);

				getInstance().getDriver().findElement(By.xpath("//*[@id='email-address-find']")).sendKeys(userName);
				// Reporter.log("The user name has been entered=> " + userName);

				getInstance().getDriver().findElement(By.xpath("//*[@id='sign-in']/form/button")).click();

				Thread.sleep(1000);

				getInstance().getDriver().findElement(By.xpath("//*[@id='pwd']")).sendKeys(password);
				// Reporter.log("The password has been entered=> " + passWord);

				Thread.sleep(1000);

				getInstance().getDriver().findElement(By.xpath("//*[@id='log-in-frm']/button")).click();
				// Reporter.log("The 'continue'/ 'Sign In' button is clicked");

				Thread.sleep(4000);

				// Assert.assertTrue(isuserLoggedIn(), "User is successfully
				// Logged In");

				// isLoginLogoutLinkAvailable(Constant2.lnk_Log_Out);

				// Set Logged in UserType
				ConstantMain.IS_BUSINESSUSER = isBusinessUser();
				Reporter.log("IS BUSINESSUSER => " + String.valueOf(ConstantMain.IS_BUSINESSUSER).toUpperCase());

				Thread.sleep(1000);

			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static WebElement accountTab() throws Throwable {
		int cnt = 10;

		handling_Video_Frame();
		boolean isLoignlinkVisible = false;
		do {
			System.out.println("cntCommon=> " + cnt);
			accountTabsMouseHover();
			System.out.println("Mouse hovered to Account tab");
			if (cnt > 5) {
				System.out.println("cnt thread Hit => " + cnt);
				Thread.sleep(200);
			}
			cnt--;

			isLoignlinkVisible = (waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[contains(@id,'page')]//*[contains(text(),'Log ')]", 1));

		} while (!(isLoignlinkVisible) && cnt > 0);

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='account-sign-in-out']"));
		System.out.println("'Account Tab' Link found... ");
		Reporter.log("'Account Tab' Link found... ");

		return element;
	}

	public static WebElement accountTabsMouseHover() throws Throwable {

		// Reporter.log("Hovering on 'Account Tab' Link...");
		System.out.println("Hovering on 'Account Tab' Link... ");

		Actions action = new Actions(getInstance().getDriver());
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='account-sign-in-out']"));
		action.moveToElement(element).build().perform();
		Log.info("The 'Account Tab' Link...  has been found");
		// Reporter.log("The on Account Tab Link... is found ");
		return element;
	}

	public static void accountTab(String strInputLink) throws Throwable {

		accountTab();
		Thread.sleep(1000);

		System.out.println("strInputLink=>" + strInputLink);
		switch (strInputLink) {
		case "My Orders":
			// element1 = driver
			// .findElement(By.xpath("// *[@class='account-other-links']
			// //*[contains(text(),'My Orders')]"));

			element1 = getInstance().getDriver().findElement(
					By.xpath("//*[@class='account-other-links'] //*[contains(text(),'" + strInputLink + "')]"));
			break;

		case "View My Lists":
			element1 = getInstance().getDriver().findElement(
					By.xpath("//*[@class='account-other-links'] //*[contains(text(),'" + strInputLink + "')]"));
			break;

		case "Write a Product Review":
			element1 = getInstance().getDriver().findElement(
					By.xpath("// *[@class='account-other-links'] //*[contains(text(),'" + strInputLink + "')]"));
			break;

		case "Help & Contact":
			element1 = getInstance().getDriver().findElement(
					By.xpath("// *[@class='account-other-links'] //*[contains(text(),'" + strInputLink + "')]"));
			break;
		}
		element1.click();
	}

	public static WebElement logInLink() throws Throwable {
		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[contains(@id,'page')]//*[contains(text(),'Log ')]", 3);

		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@id,'page')]//*[contains(text(),'Log ')]"));
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement logOutLink() throws Throwable {

		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='accounts-fly-out-menu']/div/a"))) {
			accountTab();
		}

		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='login-fly-menu-btn button']", 3);

		// element = driver.findElement(By.xpath("//a" +
		// "[@href='/account/logout']"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='login-fly-menu-btn button']"));
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement logInAtAccountToolLink() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[contains(@class,'menu')]/ul/li[3]/a");
		element = getInstance().getDriver().findElement(By.xpath(".//*[contains(@class,'menu')]/ul/li[3]/a"));
		return element;
	}

	public static WebElement LoginSuccessFulWelcomeLink() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div[1]"));
		Reporter.log("Verifying LoginSuccessfull and Welcome Link availability");
		return element;
	}

	public static void postCheckoutAction() throws Throwable {
		try {
			Reporter.log("Preparing for postCheckoutAction");
			LoginAndContinueClick();

			actionForCVV();

			// HomePage().click();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void postCheckoutAction(String userName, String password) throws Throwable {
		try {
			LoginAndContinueClick(userName, password);

			actionForCVV();

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void postCheckoutActionNew(String userName, String password) throws Throwable {
		try {
			LoginAndContinueClick(userName, password);

			actionForCVV();

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	// public static WebElement changeCarrierButton() {
	// element = driver.findElement(By.xpath("//*[@id='btn-carrier']"));
	// Log.info("the change Carrier Button is found");
	// return element;
	// }
	//
	// public static WebElement phoneText() {
	// element = driver.findElement(By.xpath("//*[@id='carrier-phone']"));
	// Log.info("the phone Textbox is found");
	// return element;
	// }
	//
	// public static WebElement extText() {
	// element = driver.findElement(By.xpath("//*[@id='carrier-ext']"));
	// Log.info("the ext Text is found");
	// return element;
	// }
	//
	// public static WebElement changeFreightCollect() {
	// element = driver.findElement(By.xpath("//*[@id='change-freight']"));
	// Log.info("the change Freight Collect link is found");
	// return element;
	// }
	//

	public static WebElement changePrepay() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='change-prepay']"));
		Log.info("the change Pay link is found");
		return element;
	}

	public static WebElement accountNo() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='carrier-account']"));
		Log.info("the Account No is found");
		return element;
	}

	public static void actionForCVV() throws Throwable {
		try {
			// sandy changes
			// waitTillElementIsVisible(LoginAtCheckoutPage.driver,
			// "xpath==//*[@class='order-total']", 5);
			waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='order-total']", 2);
			waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='complete-btn']", 3);
			boolean isCVVDisplayed = isCvvTextBoxElementDisplayed();
			boolean isAddPaymentBtnDisplayed = isAddPaymentBtnDisplayed();
			boolean isCarrierAccNoDisplayed = isCarrierAccNoDisplayed();

			if (isCVVDisplayed || isCarrierAccNoDisplayed || isAddPaymentBtnDisplayed) {

				Reporter.log("Verifying  whether selected 'Shipping method' is carrier-account");

				if (isCarrierAccNoDisplayed) {
					// System.out.println("Clicking on change-prepay link");
					// changePrepay().click();
				}

				if (isAddPaymentBtnDisplayed) {
					Reporter.log("CC not attached; Clicking on 'add payment' button");
					addPaymentMethodBtn().click();
					Thread.sleep(1000);

					String strZip = "41238";

					if (!ConstantMain.Is_CA_Locale) {
						strZip = "41238";
					} else {
						strZip = "A1B2C3";
					}

					billingZipCodeTxtBox(strZip);
					Reporter.log("The Billing ZipCode '" + strZip + "' has been entered");
					Thread.sleep(1000);

					cardNumberTxtBox("4112344112344113");
					Reporter.log("The card Number '4112344112344113' has been entered");
					Thread.sleep(500);
					expMonthDropDown("2");

					Reporter.log("The exp month has been selected from month drop down");
					expYearDropDown("12");
					Reporter.log("The exp year has been selected from year drop down");

					cardNameTxtBox("TestPg TestSany");
					Reporter.log("The Card Name 'TestPg TestSany' has been entered");
					Thread.sleep(500);

					if (!saveCardFlagCheckBox().isSelected()) {
						saveCardFlagCheckBox().click();
						Reporter.log("The saveCard Flag check box is checked");
					}

					billingAddLineTxtBox1("Tower1");

					cvcCode("123");

					Reporter.log("The Billing Address Line1 'Tower1' has been entered");
					Thread.sleep(500);

					billingAddLineTxtBox2("Area1");
					Reporter.log("The Billing Address Line2 'Area1' has been entered");
					Thread.sleep(500);

					Reporter.log("Clicking on the update payment button ");
					updatePaymentMethodBtn();
					Reporter.log("The update payment button on popup is clicked");
					Reporter.log("Waiting for CVV to load First time ");
					Thread.sleep(2000);
					EnterCvv();

					waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='complete-btn']", 2);
				} else if (isOpenCreditOptionDisplayed()) {

					Reporter.log("Processing with 'OpenCredit' method...");
					OpenCreditPOText().sendKeys("PO12345");
					// EnterCvv();

				} else {
					Reporter.log("Process ing with 'CC CVV' method...");
					EnterCvv();
					Reporter.log("The cvv number is entered in box");
				}

				Reporter.log("Clicking TruckShipmentTerms Check boxes & Complete Button");
			} else {
				System.out.println("CVV Texbox not found on complete-order Page");
				Reporter.log("CVV Texbox not found on complete-order Page");
			}
			ClickonTermsAndCompleteOrderButton();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void addCreditCard(String strCCNo, String strCCName, String numMM, String numYY, String strAddLine1,
			String strAddLine2, String strZip) throws Throwable {
		if (strCCNo == null) {
			strCCNo = "4112344112344113";
		}
		if (strCCName == null) {
			strCCName = "Pg CCName";
		}

		if (numMM == null) {
			numMM = "2";
		}
		if (numYY == null) {
			numYY = "12";
		}
		if (strAddLine1 == null) {
			strAddLine1 = "Tower1";
		}
		if (strAddLine2 == null) {
			strAddLine2 = "Area1";
		}
		if (strZip == null) {
			strZip = "41238";
		}

		cardNumberTxtBox(strCCNo);
		Reporter.log("The card Number " + strCCNo + " has been entered");

		cardNameTxtBox(strCCName);
		Reporter.log("The Card Name " + strCCName + "  has been entered");
		expMonthDropDown(numMM);
		Reporter.log("The exp month  " + numMM + " has been selected from month drop down");
		expYearDropDown(numYY);
		Reporter.log("The exp year  " + numYY + " has been selected from year drop down");

		saveCardFlagCheckBox().click();
		Reporter.log("The saveCard Flag check box is checked");

		billingAddLineTxtBox1(strAddLine1);
		Reporter.log("The Billing Address Line1 " + strAddLine1 + " has been entered");

		billingAddLineTxtBox2(strAddLine2);
		Reporter.log("The Billing Address Line2 " + strAddLine2 + " has been entered");

		billingZipCodeTxtBox(strZip);
		Reporter.log("The Billing ZipCode " + strZip + " has been entered");

		Thread.sleep(3000);

		Reporter.log("Clicking on the update payment button ");
		updatePaymentMethodBtn();
		Reporter.log("The update payment button on popup is clicked");

		Reporter.log("Waiting for CVV to load First time ");
		Thread.sleep(3000);
	}

	public static WebElement link(String strLink) {
		element = getInstance().getDriver().findElement(By.linkText(strLink));
		Log.info("the '" + strLink + "' is found");
		return element;
	}

	public static double numericShippingAndHandlingCharges() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-summary-json']/div[1]/p[2]/span[2]"));
		Log.info("the shippingAndHandlingCharges text is found");
		return getNumericDollerAmount(element.getText());
	}

	// public static WebElement changeAddress() throws ParseException {
	// element = driver.findElement(By.xpath("//*[@id='change-address']"));
	// Log.info("the change-address link is found");
	// return element;
	// }

	public static WebElement selectAddress() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='ship-address-list']/li[3]"));
		Log.info("the select-address link is found");
		return element;
	}

	public static WebElement changePaymentLink() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='change-payment']"));
		Log.info("the change-payment link is found");

		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement newAddressLink() throws ParseException {
		if (waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='add-new-address']/p[2]", 1)) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-new-address']/p[2]"));
			Log.info("the New Address link is found");
			element.isDisplayed();
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-address-btn']"));
			Log.info("the New Address Button is found");
		}
		return element;
	}

	public static WebElement AddnewAddressLink() throws ParseException {
		if (waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='add-new-address']/p[1]", 1)) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-new-address']/p[1]"));
			Log.info("the New Address link is found");
			element.isDisplayed();
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-address-btn']"));
			Log.info("the New Address Button is found");
		}
		return element;
	}

	public static boolean selectSuggestedPreciseAddress() throws ParseException {

		boolean SuggestedPreciseAddres = false;

		if (waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='shipping-address-cont-swiper']/div[1]/div/div[1]", 1)) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-address-cont-swiper']/div[1]/div/div[1]"));
			Log.info("the Precise Address is found");
			// element.isDisplayed();

			element.click();
			SuggestedPreciseAddres = true;

		} else {
			SuggestedPreciseAddres = false;
			Log.info("the Precise Address is not found");
		}
		return SuggestedPreciseAddres;
	}

	public static boolean selectSuggestedPreciseAddressNew() throws ParseException {

		boolean SuggestedPreciseAddres = false;

		if (waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='checkout-new-user']/div[2]/section[1]/div[2]/div[20]/div/div/div[2]", 1)) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@class='swiper-slide swiper-slide-active']/div[1]"));
			Log.info("the Precise Address is found");
			// element.isDisplayed();

			element.click();
			SuggestedPreciseAddres = true;

		} else {
			SuggestedPreciseAddres = false;
			Log.info("the Precise Address is not found");
		}
		return SuggestedPreciseAddres;
	}

	public static WebElement changeAddressLink() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='change-address']"));
		Log.info("the change-Address link is found");
		return element;
	}

	public static boolean isOpenCreditOptionDisplayed() throws ParseException {
		boolean flagOpenCredit = false;
		// element = driver.findElement(By.xpath("//*[@class='card-type
		// open-credit']"));
		// Log.info("the Open Credit Text is found");

		// if (element.getText().toLowerCase().contains("open credit")) {
		// flagOpenCredit = true;
		// } else {
		// flagOpenCredit = false;
		// }

		flagOpenCredit = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='card-type open-credit']", 1);
		return flagOpenCredit;
	}

	public static WebElement OpenCreditPOText() {
		boolean flagOpenCredit = false;
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='po-num']"));
		Log.info("the Open Credit Text is found");

		return element;
	}

	public static void ClickonTermsAndCompleteOrderButton() throws Throwable {
		// Thread.sleep(1000);
		if (waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='complete-btn']", 3)) {

			// element =
			// *[@class='complete-btn']"));
			// boolean isCompleteOrderButtonDisplayed = element.isDisplayed();
			//
			// System.out.println("element.isEnabled()=> " +
			// element.isEnabled());
			//
			// Wait<WebDriver> wait = new WebDriverWait(driver,
			// Duration.ofSeconds(30));
			// element =
			// *[@class='complete-btn']")));
			//
			// System.out.println("isCompleteOrderButtonDisplayed=> " +
			// isCompleteOrderButtonDisplayed + "element=> "
			// + element.isDisplayed());

			waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='truck-shipment-terms']", 1);
			Reporter.log("IF Exist ... clicking on TruckShipmentTerms Check box");
			System.out.println("IF Exist ... clicking on TruckShipmentTerms Check box");

			// Thread.sleep(1000);
			if (isTruckShipmentTermsVisible() && !truckShipmenttermsChkbox().isSelected()) {
				WebElement ele = truckShipmenttermsChkbox();
				ForciblyClickElement(getInstance().getDriver(), ele);
				// ele.click();
				Reporter.log("The truck shipment terms is checked");
			}

			// This is very important function to skip the Production orders
			// before
			// click on'completeOrderBtn'
			skipTestCaseIfProductionOrder();

			completeOrderBtn();
			Thread.sleep(1000);

			boolean isPhoneNumberTxtBoxdisplay = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='mobile-number']", 1);

			Reporter.log("After 'Complete Order' button click; verifying post 'CompleteOrder' Validation ");
			postCompleteOrderValidation();
		} else {
			// boolean isCompleteOrderButtonDisplayed = element.isDisplayed();
			// System.out.println("Else isCompleteOrderButtonDisplayed=> " +
			// isCompleteOrderButtonDisplayed);

			Assert.assertTrue(false, "Complete Order button is visible");
		}

	}

	public static void ltkPopupCloseButtonExist() throws Throwable {
		Reporter.log("Waiting for LtkPopupClose Button... ");
		boolean isltkPopupCloseButtonDisplay = waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@id='ltkpopup-close-button']", 2);
		if (isltkPopupCloseButtonDisplay) {
			System.out.println("Clicking on LtkPopupClose Button if exist");
			Reporter.log("Clicking on LtkPopupClose Button if exist");
			LtkPopupClose().click();
			Reporter.log(" LtkPopupClose Button clicked");
		}
	}

	public static WebElement LtkPopupClose() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='ltkpopup-close-button']"));
		Log.info("the LtkPopupClose is found");
		return element;
	}

	public static WebElement completeOrderBtn() throws Throwable {
		// sandy changes
		// waitTillElementIsVisible(driver, "xpath==//*[@class='complete-btn']",
		// 5);
		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='complete-btn']", 2);
		scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@class='complete-btn']"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='complete-btn']"));
		ForciblyClickElement(getInstance().getDriver(), element);

		System.out.println("For Code");
		// String script = "return
		// window.getComputedStyle(document.querySelector('#fld-msg-error-cardSecError'),':after').getPropertyValue('content')";
		// Thread.sleep(3000);
		// JavascriptExecutor js = (JavascriptExecutor) driver;
		// String content = (String) js.executeScript(script);
		// System.out.println("pg stError=> " + content);
		//
		// String stError = element.getText();
		// System.out.println("pg stError=> " + stError);

		Thread.sleep(500);
		// if (ConstantMain.Is_CA_Locale) {
		Reporter.log("Handling 'Based upon 'Stay at home' Window...");
		coronaRestrictionWindow("ReceiveProduct");
		// }

		boolean errorAtCompleteOrder = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='fld-msg-error is-visible']",
				1);
		boolean isErrorAtCompleteOrderVisible = isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@class='fld-msg-error is-visible']"));

		if (isErrorAtCompleteOrderVisible) {
			Reporter.log("Error prompted at 'Complete Order Page'");
			Reporter.log(" ");
			Reporter.log("Sending Error Mail...");

			String strCompleteOrderErrorReferNo = CompleteOrderPageErrorMsg().getAttribute("data-trace").toString()
					.trim();
			String RecepientTOEMailIDS = PropertyLoader.getInstance()
					.getProperty("RecepientTOEMailIDS_MSQA_CheckOutError");
			String strPage = "CompleteOrder_Page";

			sendMailIfErrorPrompts(strPage, strCompleteOrderErrorReferNo, RecepientTOEMailIDS);
			Reporter.log("Waiting for error appearance if any...");
			scrollWindowUntilElementVisible(getInstance().getDriver(), By.xpath("//*[@class='fld-msg-error is-visible']"));
			// waitTillElementIsVisible(driver,
			// "xpath==//*[@class='fld-msg-error is-visible']", 1);
			Thread.sleep(1000);
			Assert.assertTrue(!isErrorAtCompleteOrderVisible, "Error not prompted at 'Complete Order Page'");
		}

		Log.info("the complete order  btn is clicked");
		Reporter.log("CompleteOrder Button is clicked");
		return element;
	}

	public static WebElement completeOrderBtn_newCheckOut() throws Throwable {
		// sandy changes
		// waitTillElementIsVisible(driver, "xpath==//*[@class='complete-btn']",
		// 5);
		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='complete-btn']", 2);
		scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@class='complete-btn']"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='complete-btn']"));
		ForciblyClickElement(getInstance().getDriver(), element);

		System.out.println("For Code");
		// String script = "return
		// window.getComputedStyle(document.querySelector('#fld-msg-error-cardSecError'),':after').getPropertyValue('content')";
		// Thread.sleep(3000);
		// JavascriptExecutor js = (JavascriptExecutor) driver;
		// String content = (String) js.executeScript(script);
		// System.out.println("pg stError=> " + content);
		//
		// String stError = element.getText();
		// System.out.println("pg stError=> " + stError);

		Thread.sleep(500);
		// if (ConstantMain.Is_CA_Locale) {
		Reporter.log("Handling 'Based upon 'Stay at home' Window...");
		coronaRestrictionWindow("ReceiveProduct");
		// }

		boolean errorAtCompleteOrder = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='fld-msg-error is-visible']",
				1);
		boolean isErrorAtCompleteOrderVisible = isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@class='fld-msg-error is-visible']"));

		if (isErrorAtCompleteOrderVisible) {
			Reporter.log("Error prompted at 'Complete Order Page'");
			Reporter.log(" ");
			Reporter.log("Sending Error Mail...");

			String strCompleteOrderErrorReferNo = CompleteOrderPageErrorMsg().getAttribute("data-trace").toString()
					.trim();
			String RecepientTOEMailIDS = PropertyLoader.getInstance()
					.getProperty("RecepientTOEMailIDS_MSQA_CheckOutError");
			String strPage = "CompleteOrder_Page";

			sendMailIfErrorPrompts(strPage, strCompleteOrderErrorReferNo, RecepientTOEMailIDS);
			Reporter.log("Waiting for error appearance if any...");
			scrollWindowUntilElementVisible(getInstance().getDriver(), By.xpath("//*[@class='fld-msg-error is-visible']"));
			// waitTillElementIsVisible(driver,
			// "xpath==//*[@class='fld-msg-error is-visible']", 1);
			Thread.sleep(1000);
			Assert.assertTrue(!isErrorAtCompleteOrderVisible, "Error not prompted at 'Complete Order Page'");
		}

		Log.info("the complete order  btn is clicked");
		Reporter.log("CompleteOrder Button is clicked");
		return element;
	}

	// public ExpectedCondition<WebElement> elementToBeClickable(final
	// WebElement element) {
	// return new ExpectedCondition() {
	// public static WebElement apply(WebDriver driver) {
	// WebElement visibleElement = (WebElement)
	// ExpectedConditions.visibilityOf(element).apply(driver);
	//
	// try {
	// return visibleElement != null && visibleElement.isEnabled() ?
	// visibleElement : null;
	// } catch (StaleElementReferenceException arg3) {
	// return null;
	// }
	// }
	//
	// public String toString() {
	// return "element to be clickable: " + element;
	// }
	// };
	// }

	@SuppressWarnings("static-access")
	public static void sendMailIfErrorPrompts(String strPage, String strErrorReferNo, String RecepientTOEMailIDS)
			throws Throwable {

		String strFinalSubject = ConstantMain.URL + " :: ERROR_At";
		String strFinalReport = "";
		System.out.println("strErrorReferNo=> " + strErrorReferNo);

		String strPageReport = ConstantMain.URL + " :: " + strPage + "_Error_Observed :: Ref No:-" + strErrorReferNo;
		strFinalReport = strFinalReport + strPageReport;

		Reporter.log("strFinalReport  => " + strFinalReport);
		strFinalSubject = strFinalSubject + "_" + strPage;

		Reporter.log(" ");
		System.out.println("FINAL Error Report if exist=> " + strFinalReport);
		SystemaxEmailAccess objmail = new SystemaxEmailAccess();
		objmail.sendMail("" + strFinalSubject + "", strFinalReport, RecepientTOEMailIDS);
		Reporter.log("'Error Email' Sent");
	}

	public static void postCompleteOrderValidation() throws Throwable {
		Reporter.log("Waiting for OrderConfimationMessage...");
		// sandy changes
		// boolean isPhoneNumberTxtBoxDisplay = waitTillElementIsVisible(driver,
		// "xpath==//*[@id='mobile-number']", 5);
		boolean isPhoneNumberTxtBoxDisplay = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='mobile-number']", 2);
		if (isPhoneNumberTxtBoxDisplay) {
			System.out.println("Clicking on 'Send SMS' PhoneNumber TextBox if exist");
			Reporter.log("Clicking on 'Send SMS' PhoneNumber TextBox if exist");

			Reporter.log("Entering... Phone no for SMS");

			comfirmOrderSmsPhonenumber();
			Reporter.log("Clicking on Send SMS CheckBox");
			comfirmOrderCheckBox();
		}

		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='checkout-complete-body']/section[1]/h4/span", 2);

		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='checkout-complete-body']/section[1]/h4/span"))) {
			Reporter.log("Validating order details...");
			String strOrderConfimationMessage = OrderConfimationMessage().getText();
			String strOrderNo = OrderNo().getText();

			strOrderNumber = Integer.parseInt(strOrderNo);
			System.out.println(" strOrderNumber=> " + strOrderNumber);

			if (strOrderConfimationMessage.equalsIgnoreCase("ORDER CONFIRMATION") && !strOrderNo.toString().isEmpty()) {
				System.out.println("Order Confirmed Successfully with Order No=> " + strOrderNo);
				Reporter.log("Order Confirmed Successfully with Order No=> " + strOrderNo);
			} else {
				Assert.assertTrue(false, "Order confirmed successfully");
			}

		} else {
			Assert.assertTrue(false, "Order confirmed cuccessfully");
		}
	}

	public static void CompleteOrderValidationDeletepayment() throws Throwable {
		Reporter.log("Waiting for OrderConfimationMessage...");
		// sandy changes
		// boolean isPhoneNumberTxtBoxDisplay = waitTillElementIsVisible(driver,
		// "xpath==//*[@id='mobile-number']", 5);
		boolean isPhoneNumberTxtBoxDisplay = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='mobile-number']", 2);
		if (isPhoneNumberTxtBoxDisplay) {
			System.out.println("Clicking on 'Send SMS' PhoneNumber TextBox if exist");
			Reporter.log("Clicking on 'Send SMS' PhoneNumber TextBox if exist");

			Reporter.log("Entering... Phone no for SMS");

			comfirmOrderSmsPhonenumber();
			Reporter.log("Clicking on Send SMS CheckBox");
			comfirmOrderCheckBox();
		}

		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='checkout-complete-body']/section[1]/h4/span", 2);

		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='checkout-complete-body']/section[1]/h4/span"))) {
			Reporter.log("Validating order details...");
			String strOrderConfimationMessage = OrderConfimationMessage().getText();
			String strOrderNo = OrderNo().getText();

			strOrderNumber = Integer.parseInt(strOrderNo);
			System.out.println(" strOrderNumber=> " + strOrderNumber);

			if (strOrderConfimationMessage.equalsIgnoreCase("ORDER CONFIRMATION") && !strOrderNo.toString().isEmpty()) {
				System.out.println("Order Confirmed Successfully with Order No=> " + strOrderNo);
				Reporter.log("Order Confirmed Successfully with Order No=> " + strOrderNo);
			} else {
				Assert.assertTrue(false, "Order confirmed successfully");
			}

		} else {
			Assert.assertTrue(false, "Order confirmed cuccessfully");
		}
		Reporter.log("Clicking on home page logo");
		globalHomePageLogo().click();

		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='account-sign-in-out']"))) {

			// accountTab(Constant2.lnk_MyOrders);
			Thread.sleep(2000);
		}

		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='acct-settings']", 3);

		Reporter.log("Clicking on 'account Settings Button'");
		// ManageShippingAddressPage.accountSettingsButton().click();
		Thread.sleep(2000);

		// ManageShippingAddressPage.accountSettingsButton().click();

		String SeatchItem = "1 Salem Ln";
		WebElement searchedItem;
		// searchedItem =
		// ManageShippingAddressAction.searchItemInPaymentMethodsGrid("DeleteAll",
		// SeatchItem);

	}

	public static void coronaRestrictionWindow(String flagOption) throws Throwable {
		Reporter.log("Waiting for Corona Restriction Window....");

		if (ConstantMain.Is_CA_Locale) {
			boolean isCoronaRestrictionWindowDisplay = waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@id='essential-bus-slide'] //*[@class='icon']", 1);

			if (isCoronaRestrictionWindowDisplay) {
				switch (flagOption) {
				case "ReceiveProduct":
					System.out.println("addressType=>" + flagOption);
					System.out.println("Clicing on " + flagOption + " Radio Button");
					Reporter.log("Clicing on " + flagOption + " Radio Button");
					rdoReceiveProduct().click();
					break;

				case "NotReceiveProduct":
					System.out.println("addressType=>" + flagOption);
					System.out.println("Clicing on " + flagOption + " Radio Button");
					Reporter.log("Clicing on " + flagOption + " Radio Button");
					rdoNotReceiveProduct().click();
					break;

				case "NotReceivePostponeOrder":
					System.out.println("addressType=>" + flagOption);
					System.out.println("Clicing on " + flagOption + " Radio Button");
					Reporter.log("Clicing on " + flagOption + " Radio Button");
					rdoNotReceivePostponeOrder().click();
					break;
				}

				System.out.println("Clicking on 'Continue' Button");
				Reporter.log("Clicking on 'Continue' Button");
				continueWithOrderButton().click();
				Thread.sleep(2000);
			}
		}
	}

	public static WebElement rdoReceiveProduct() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='ship-now']"));
		Log.info("the ReceiveProduct Radio Button is found");
		return element;
	}

	public static WebElement rdoNotReceiveProduct() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='hold-order']"));
		Log.info("the ReceiveProduct Radio Button is found");
		return element;
	}

	public static WebElement rdoNotReceivePostponeOrder() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='other-time']"));
		Log.info("the NotReceivePostponeOrder Radio Button is found");
		return element;
	}

	public static WebElement continueWithOrderButton() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='btn-continue-with-order']"));
		Log.info("the 'CcontinueWithOrderButton' Button is found");
		return element;
	}

	public static void skipTestCaseIfProductionOrder() throws Throwable {
		try {
			if ((isProdutionURLAtCompleteOrderPage() || !ConstantMain.Is_QA_Environment) && IsCompleteOrderBtnExist()) {

				Reporter.log("Verifying whether order is Prodction order...");
				System.out.println("Verifying whether order is Prodction order...");
				Log.info("Verifying whether order is Prodction order...");

				System.out.println("ConstantMain.Is_QA_Environment=> " + ConstantMain.Is_QA_Environment);
				System.out.println("Is 'Complete Order' Button Exist=> " + IsCompleteOrderBtnExist());

				ConstantMain.Is_skipTestCaseIfProductionOrder = true;
				throw new SkipException("Skipping this 'TestCase' to avoid Order place at 'Production Environment' ");
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static boolean isProdutionURLAtCompleteOrderPage() throws Throwable {
		boolean isProdURL = false;
		String url = getInstance().getDriver().getCurrentUrl();

		Reporter.log("At CompleteOrderPage url=> " + url);
		System.out.println("At CompleteOrderPage url=> " + url);

		if (url.toLowerCase().contains("qa")) {
			System.out.println("url is QA URL => " + url);
			isProdURL = false;
		} else {
			System.out.println("url is PROD URL => " + url);
			isProdURL = true;
		}
		return isProdURL;
	}

	public static void skipTestCaseAs_USAOnly() throws Throwable {

		if (ConstantMain.Is_CA_Locale) {
			Reporter.log("Verifying whether Local is Canada  ");
			Log.info("ConstantMain.Is_CA_Locale=> " + ConstantMain.Is_CA_Locale);
			System.out.println("ConstantMain.Is_CA_Locale=> " + ConstantMain.Is_CA_Locale);
			Reporter.log("ConstantMain.Is_CA_Locale=> " + ConstantMain.Is_CA_Locale);

			ConstantMain.USAOnly = true;

			throw new SkipException("Skipping this 'TestCase' as it is applicable to USA only Scenarios ");
		}
	}

	public static void getSystemUsage() {
		OperatingSystemMXBean operatingSystemMXBean = ManagementFactory.getOperatingSystemMXBean();

		for (Method method : operatingSystemMXBean.getClass().getDeclaredMethods()) {
			method.setAccessible(true);
			if (method.getName().startsWith("get") && Modifier.isPublic(method.getModifiers())) {
				Object value;
				try {
					value = method.invoke(operatingSystemMXBean);
				} catch (Exception e) {
					value = e;
				}
				// System.out.println("ParagTest_Memory=> " + method.getName() +
				// "=" + value);

				long valueInMB = ((long) value) / (1024 * 1024);
				System.out.println(method.getName() + "==> " + valueInMB + " MB");
			}
		}
	}

	public static void skipTestCaseAs_QAOnly() throws Throwable {
		if (!ConstantMain.Is_QA_Environment) {
			Reporter.log("Verifying whether Environmet is QA");
			Log.info("ConstantMain.Is_QA_Environment=> " + ConstantMain.Is_QA_Environment);
			System.out.println("ConstantMain.Is_QA_Environment=> " + ConstantMain.Is_QA_Environment);
			Reporter.log("ConstantMain.Is_QA_Environment=> " + ConstantMain.Is_QA_Environment);
			Reporter.log(" Need to Skip this Test Case");
			ConstantMain.QAOnly = true;

			throw new SkipException("Skipping this 'TestCase' as it is RESTRICTED to 'Production Environment'");
		}
	}

	/**
	 * Lnk_ log out.
	 *
	 * @return the web element
	 * @throws Throwable
	 *             the exception
	 */
	public static WebElement logOut() throws Throwable {
		try {
			if (isElementPresentbyCount(getInstance().getDriver(),
					By.xpath("//*[contains(@class,'nav')]//*[contains(text(),'Log Out')]"))) {
				element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'nav')]//*[contains(text(),'Log Out')]"));
				element.click();
				Log.info("Log Out link is found on the Home Page");
			} else {
				Log.error("Log Out link is not found on the Home Page");
			}
		} catch (Throwable e) {
			Log.error("Log Out link is not found on the Home Page");
			throw (e);
		}
		return element;
	}

	public static void logoutToLogIn() throws Throwable {
		Reporter.log("This function lgoout and login the screen");
		logOut();

		Thread.sleep(1000);

		getInstance().getDriver().navigate().refresh();

		logInLink();
		Reporter.log("logInLink on Home page Clicked");
		Thread.sleep(1000);

	}

	public static void postCheckoutLogin(String userName, String password) throws Throwable {
		try {
			LoginAndContinueClick(userName, password);

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void postCheckoutLogin() throws Throwable {
		try {
			LoginAndContinueClick();

			actionForCVV();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void isCategoryBreakdownButtonExist() throws Throwable {
		if (isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(".//*[@id='midsec']//*[contains(@class, 'search-lnkbtn')]")) == true) {
			Thread.sleep(1000);
			System.out.println("Category Breakdown Button Exist ");
			getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']//*[contains(@class, 'search-lnkbtn')]")).click();
			Thread.sleep(1000);
		}
	}

	public static WebElement userNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='email']"));
		Log.info("the user name textbox is found");
		return element;
	}

	public static WebElement passwordTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@name='password']"));
		Log.info("the password textbox is found");
		return element;
	}

	public static WebElement userNameTxtBox_CA() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='email-address-find']"));
		Log.info("the user name textbox is found");
		return element;
	}

	public static WebElement passwordTxtBoxFor_Canada() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='sign-in is-visible'] //*[@name='password']"));
		Log.info("the password textbox is found");
		return element;
	}

	// public static WebElement passwordTxtBoxFor_AccountNotFound_Canada() {
	// element = driver.findElement(By.xpath("//*[@id='account-not-found']
	// //*[@name='password']"));
	// Log.info("the password textbox is found");
	// return element;
	// }

	public static WebElement loginButton() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='login-acct-btn']"));
		Log.info("the Login Button is found");
		return element;
	}

	public static WebElement globalHomePageLogo() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='page-container'] //*[contains(@class, 'logo')]"));
		Log.info("Global HomePage Logo is found");
		return element;
	}

	public static int getNumericValue(String strValue) throws ParseException {
		return Integer.valueOf(strValue.replaceAll("[^0-9]", ""));
	}

	public static int getNumericValue_NS24(String strValue) throws ParseException {
		return Integer.parseInt(strValue.replaceAll("[^0-9]", ""));
	}

	public static double getNumericDollerAmount(String strValue) throws ParseException {
		Number number;
		String finalString = strValue.replaceAll("[:,^a-z,^A-Z]", "").trim();
		System.out.println("finalString " + finalString);
		if (strValue.contains("$")) {
			Locale locale = Locale.US;
			number = NumberFormat.getCurrencyInstance(locale).parse(finalString);
		} else {
			number = Double.valueOf(finalString);
		}
		String NumericDollerValue = String.valueOf(number);
		System.out.println("NumericDollerValue " + NumericDollerValue);

		return Double.parseDouble(NumericDollerValue);
	}

	public static WebElement loginBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='login-acct-btn']"));
		Log.info("the signIn continue btn is found");
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement signInContinueFirstBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='sign-in'] //button[@class='continue']"));
		Log.info("the signIn continue btn is found");
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public void TryClick(By selector) {
		waitForLoad(getInstance().getDriver());
		WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
		wait.until(ExpectedConditions.presenceOfElementLocated(selector));

		WebElement element = (new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30)))
				.until(ExpectedConditions.presenceOfElementLocated(selector));

		element.click();

	}

	public static void waitForLoad(WebDriver driver) {
		Log.info("Wait for page Load...");
		new WebDriverWait(driver, Duration.ofSeconds(30))
				.until((ExpectedCondition<Boolean>) wd -> ((JavascriptExecutor) wd)
						.executeScript("return document.readyState").equals("complete"));
	}

	public static WebElement noAccountFoundText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='no-account-msg']"));
		Log.info("the accountFound Text is found");
		return element;
	}

	public static WebElement logInContinueSecondBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='log-in-frm']/button"));
		Log.info("the logIn continue btn is found");
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	// *[@id="create-acct-frm"]/button

	public static WebElement logInContinueSecondBtnFor_Canada() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='create-acct-frm']/button"));
		Log.info("the logIn continue btn is found");
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement continueBtn() throws InterruptedException {
		Thread.sleep(1000);
		if (isElementPresentbyWait(getInstance().getDriver(), By.xpath(".//*[@id='midsec']/div[2]/a"))) {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div[2]/a"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//input[@type='submit' and @class='btn signin']"));
		}
		Log.info("the continue btn is found");

		return element;
	}

	public static WebElement addPaymentMethodBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='add-payment-btn']"));
		Log.info("the add Payment method  btn is found");
		return element;
	}

	public static WebElement cardNumberTxtBox(String strElemet) throws Throwable {
		// scrollTo(element);
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='card-number']"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();

		return element;
	}

	public static WebElement cardNameTxtBox(String strElemet) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='card-name']"));
		Log.info("the cardName text box  is found");
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();
		Thread.sleep(1000);
		return element;
	}

	public static WebElement expMonthDropDown(String k) throws Throwable {
		element = getInstance().getDriver().findElement(By.id("exp-month-type-select"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();
		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='exp-month-type-select']/ul/li[" + k + "]"));
		element1.click();
		return element;
	}

	public static WebElement expYearDropDown(String k) {
		element = getInstance().getDriver().findElement(By.id("exp-year-type-select"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();
		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='exp-year-type-select']/ul/li[" + k + "]"));
		element1.click();
		return element;
	}

	public static WebElement saveCardFlagCheckBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='save-card']"));
		Log.info("The saveCardFlag checkbox is found");
		return element;
	}

	public static WebElement billingAddLineTxtBox1(String strElemet) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='address-1']"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		Thread.sleep(1000);
		actions.build().perform();
		Thread.sleep(1000);
		System.out.println("billingAddLineTxtBox1 value entered =" + strElemet);
		return element;
	}

	public static WebElement cvcCode(String strElemet) throws Throwable {

		scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[contains(@class,'cvc-code')]/input"));

		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'cvc-code')]/input"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		Thread.sleep(1000);
		actions.build().perform();
		Thread.sleep(1000);
		System.out.println("cvcCode value entered =" + strElemet);
		return element;
	}

	public static WebElement cvcCodeAtUserCreation(String strElemet) throws Throwable {

		// scrollWindowUntilElementVisibleUsingJavaScript(driver,
		// By.xpath("//*[contains(@class,'cvc-code')]/input"));

		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'cvc-code')]/input"));

		// ForciblySendKeys(driver, element);
		element.sendKeys(strElemet);
		System.out.println("cvcCode  value entered =" + strElemet);
		return element;
	}

	public static WebElement billingAddLineTxtBox2(String strElemet) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='address-2']"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		Thread.sleep(1000);
		actions.build().perform();
		Thread.sleep(1000);
		System.out.println("billingAddLineTxtBox2 value entered =" + strElemet);

		return element;
	}

	public static WebElement billingZipCodeTxtBox(String strElemet) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='bill-zip']"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		Thread.sleep(1000);
		actions.build().perform();
		Thread.sleep(1000);

		return element;
	}

	public static WebElement updatePaymentMethodBtn() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='btn-update-card']"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();

		Thread.sleep(3000);

		Reporter.log("The UpdatePaymentMethod Method button clicked n wait for 3 sec");
		Log.info("the update Payment method  btn is found");
		return element;
	}

	public static boolean isCvvTextBoxElementDisplayed() throws ParseException {
		boolean flagDisplay = false;
		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='cvc-code']", 1);
		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='cvc-code']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='cvc-code']"));
			System.out.println("isCvvTextBoxElementDisplayed=>" + element.isDisplayed());
			return flagDisplay = element.isDisplayed();
		}
		return flagDisplay;
	}

	public static WebElement CompleteOrderCCEndingNo() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='card-info']/div //*[@class='cc-num']"));
		Log.info("the tCompleteOrder CC EndingNo is found");
		return element;
	}

	public static boolean isCarrierAccNoDisplayed() throws InterruptedException, ParseException {
		boolean flagDisplay = false;
		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='carrier-account']", 1);
		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='carrier-account']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='carrier-account']"));
			System.out.println("isCarrierAccNoDisplayed=>" + element.isDisplayed());
			flagDisplay = element.isDisplayed();
		}
		return flagDisplay;
	}

	public static boolean isAddPaymentBtnDisplayed() throws ParseException {

		boolean flagDisplay = false;
		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='add-payment-btn']", 1);
		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='add-payment-btn']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-payment-btn']"));
			System.out.println("isCarrierAccNoDisplayed=>" + element.isDisplayed());
			flagDisplay = element.isDisplayed();
		}
		return flagDisplay;

	}

	public static boolean isTruckShipmentTermsVisible() {
		return isElementPresentbyWait(getInstance().getDriver(), By.xpath("//*[@id='truck-shipment-terms']"));
	}

	public static WebElement truckShipmenttermsChkbox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='truck-shipment-terms']"));
		// element.click();
		Log.info("the truck shipment terms check box is found");
		return element;
	}

	public static boolean isglobaltermsChkboxElementDisplayed() {
		return isElementPresentbyWait(getInstance().getDriver(), By.id("globalTerms"));
	}

	public static WebElement cvvTxtBox() throws Throwable {

		scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='cvc-code']"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cvc-code']"));
		return element;
	}
	//
	// public static WebElement cvvTxtBox(String strElemet) throws
	// InterruptedException {
	// element = driver.findElement(By.xpath("//*[@id='cvc-code']"));
	// Actions actions = new Actions(driver);
	// actions.moveToElement(element);
	// actions.click();
	// actions.sendKeys(strElemet);
	//
	// actions.sendKeys(Keys.TAB);
	//
	// actions.build().perform();
	//
	// return element;
	// }

	public static WebElement CardPaymentType() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='card-info']/div/p[2]"));
		return element;
	}

	public static WebElement completeOrderButton() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='complete-btn']"));
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement OrderConfimationMessage() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='checkout-complete-body']/section[1]/h4/span");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='checkout-complete-body']/section[1]/h4/span"));
		return element;
	}

	public static WebElement OrderNo() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='checkout-complete-body']/section[1]/div[1]/span");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='checkout-complete-body']/section[1]/div[1]/span"));
		return element;
	}

	public static WebElement QuoteNo() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='checkout-complete-body']/section[1]/div[1]/span");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='checkout-complete-body']/section[1]/div[1]/span"));
		return element;
	}

	public static WebElement QuoteConfimationMessage() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='checkout-complete-body']/section[1]/h4/span");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='checkout-complete-body']/section[1]/h4/span"));
		return element;
	}

	public static WebElement comfirmOrderCheckBox() throws ParseException {
		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='sms-checkbox']", 3);
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='sms-checkbox']"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();
		return element;
	}

	public static WebElement comfirmOrderSmsPhonenumber() throws InterruptedException, ParseException {
		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='mobile-number']", 3);
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='mobile-number']"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();
		actions.sendKeys("4465464465");
		// Thread.sleep(1000);
		actions.build().perform();
		Thread.sleep(1000);
		return element;
	}

	public static boolean IsCompleteOrderBtnExist() throws Throwable {
		Log.info("Verifying complete order  btn is found");
		return isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@class='complete-btn']"));
	}

	public static WebElement HomePage() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='logo']"));
		Log.info("the Home Page logo Image is found");
		return element;
	}

	public static WebElement AccountsToolsBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'menu')]/ul/li[3]/a"));
		Log.info("The update Btn is found");
		return element;
	}

	public static WebElement globaltermsChkbox() {
		element = getInstance().getDriver().findElement(By.id("globalTerms"));
		// element.click();
		Log.info("the global terms check box is found");
		return element;
	}

	public static void EnterCvv() throws Throwable {
		try {
			if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='cvc-code']"))) {

				Reporter.log("Entering CVV for Card if CVV textbox exist");
				// Thread.sleep(1000);
				// cvvTxtBox().clear();

				if (CardPaymentType().getText().contains("American")) {
					Reporter.log("CVV No is " + 1234);
					cvvTxtBox().sendKeys("1234");
				} else {
					Reporter.log("CVV No " + 123);
					cvvTxtBox().sendKeys((String.valueOf(123)));
				}
				cvvTxtBox().sendKeys(Keys.TAB);
			} else {
				Reporter.log(" CVV doesn't exist...");
			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void picGroup_ProductSearch_ShopCategories() throws Throwable {
		picGroup_ProductSearch_ShopCategories(1);
	}

	public static void picGroup_ProductSearch_ShopCategories(int prim_cat_product) throws Throwable {
		int temp_prim_cat_product = 1;

		if (prim_cat_product > 1) {
			temp_prim_cat_product = prim_cat_product;
		} else {
			temp_prim_cat_product = 1;
		}
		do {
			Thread.sleep(1000);

			shopCategoriesMouseOver();
			Reporter.log("The Mouse Over Shop Categories completed");
			Thread.sleep(1000);

			shopCategories();
			Reporter.log("The Mouse Over Shop Categories Clicked");

			Thread.sleep(1000);

			subCategories(temp_prim_cat_product);
			Reporter.log("The Sub Categories Clicked");
			Thread.sleep(1000);
			temp_prim_cat_product++;

		} while (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='prodInfo']")) && temp_prim_cat_product <= 3);

	}

	public static void picGroup_ProductSearch_AllShopCategories() throws Throwable {
		picGroup_ProductSearch_AllShopCategories(1);
	}

	public static void picGroup_ProductSearch_AllShopCategories(int prim_cat_product) throws Throwable {
		int temp_prim_cat_product = 1;

		if (prim_cat_product > 1) {
			temp_prim_cat_product = prim_cat_product;
		} else {
			temp_prim_cat_product = 1;
		}
		do {
			Thread.sleep(1000);

			shopAllCategoriesMouseOver();
			Reporter.log("The Mouse Over Shop Categories completed");
			Thread.sleep(1000);

			shopCategories();
			Reporter.log("The Mouse Over Shop Categories Clicked");

			Thread.sleep(1000);

			subCategories(temp_prim_cat_product);
			Reporter.log("The Sub Categories Clicked");
			Thread.sleep(1000);
			temp_prim_cat_product++;

		} while (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='prodInfo']")) && temp_prim_cat_product <= 3);

	}

	public static WebElement picGroup_FirstProduct() throws Throwable {
		Reporter.log("Searching for picGroup's FirstProduct");

		Reporter.log("Searching Element");
		Thread.sleep(1000);

		if (isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@class='search-results']/div[1]//*[contains(@class,'info')]/a"))) {
			Log.info("Item is available to click");

			scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
					By.xpath("//*[@class='search-results']/div[1]//*[contains(@class,'info')]/a"));
			Reporter.log("Searched Item=> "
					+ getInstance().getDriver().findElement(By.xpath("//*[@class='search-results']/div[1]//*[contains(@class,'info')]/a"))
							.getText());
			element = getInstance().getDriver().findElement(By.xpath("//*[@class='search-results']/div[1]//*[contains(@class,'info')]/a"));

		} else {
			Log.info("Item is available to click");

			Reporter.log("Item is available to click");

			scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
					By.xpath("//*[@class='search-results']/div[1]//*[contains(@class,'info')]/a"));
			Reporter.log("Searched Item=> "
					+ getInstance().getDriver().findElement(By.xpath("//*[@class='search-results']/div[1]//*[contains(@class,'info')]/a"))
							.getText());
			element = getInstance().getDriver().findElement(By.xpath("//*[@class='search-results']/div[1]//*[contains(@class,'info')]/a"));
		}

		// Thread.sleep(1000);
		Log.info("The first PicGroup Product found");
		Reporter.log("The first PicGroup Product is found ");

		Thread.sleep(1000);
		Reporter.log("Final element ==>  " + element.getText());

		ForciblyClickElement(getInstance().getDriver(), element);
		return element;

	}

	public static WebElement shopCategories() throws Throwable {
		Reporter.log("Searching for Electrical & Lighting ");

		if (!isElementPresentbyCount(getInstance().getDriver(), By.linkText("Lighting & Electrical"))) {
			Log.info("'shopCategories' are not available to click");
			Reporter.log("'shopCategories' are not available to click");
		}
		// Thread.sleep(1000);

		element = getInstance().getDriver().findElement(By.linkText("Lighting & Electrical"));
		element.click();
		Thread.sleep(1000);
		Log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");
		return element;
	}

	public static WebElement picGroup_ProductItem() throws InterruptedException {
		Reporter.log("Searching for picGroup FirstProduct");

		if (!isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='rowList_0']"))) {
			Log.info("Item is not available to click");
			Reporter.log("Item is not available to click");
		}
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='rowList_0']"));
		Thread.sleep(1000);

		Log.info("The first PicGroup Product found");
		Reporter.log("The first PicGroup Product is found ");

		Thread.sleep(1000);
		return element;
	}

	public static WebElement shopCategoriesMouseOver() {
		Actions action = new Actions(getInstance().getDriver());
		element = getInstance().getDriver().findElement(By.linkText("CATEGORIES"));
		action.moveToElement(element).build().perform();
		Log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");
		return element;
	}

	public static WebElement shopAllCategoriesMouseOver() throws ParseException {
		waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@class='MuiButtonBase-root MuiButton-root MuiButton-contained menuBtn MuiButton-containedPrimary']",
				2);

		Actions action = new Actions(getInstance().getDriver());
		element = getInstance().getDriver().findElement(By.xpath(
				"//*[@class='MuiButtonBase-root MuiButton-root MuiButton-contained menuBtn MuiButton-containedPrimary']"));
		action.moveToElement(element).build().perform();
		Log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");

		element = getInstance().getDriver().findElement(By.xpath("//*[@class='activeMenulist']"));
		action.moveToElement(element).build().perform();

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='nestedmenu-29']"));
		action.moveToElement(element).build().perform();

		return element;
	}

	public static WebElement shopSubCategoriesMouseOver() {
		Actions action = new Actions(getInstance().getDriver());
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='menu-7']/li/a/p"));
		action.moveToElement(element).build().perform();
		Log.info("The Sub Categories has been found");
		Reporter.log("The Sub categories is found ");
		return element;
	}

	public static WebElement shopSubCategoriesL2MouseOver() {
		Actions action = new Actions(getInstance().getDriver());
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='menu-76716']/li/a/p"));
		action.moveToElement(element).build().perform();
		Log.info("The Sub Categories L2 has been found");
		Reporter.log("The Sub categories L2 is found ");
		return element;
	}

	public static WebElement PrimaryCategoriesMouseOver(int i) {
		Actions action = new Actions(getInstance().getDriver());
		// element = driver.findElement(By.xpath("//*[@class='wrapperList']/ul["
		// + i + "]/li/a/p"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='wrapperList']/ul[" + i + "]"));
		action.moveToElement(element).build().perform();
		Log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");
		return element;
	}

	public static WebElement shopSubCategoriesL1MouseOver(int i) {
		// shopSubCategoriesMouseOver();
		Actions action = new Actions(getInstance().getDriver());
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='wrapperList']/ul/div/ul[" + i + "]/li/a/p"));
		action.moveToElement(element).build().perform();
		Log.info("The Sub Categories has been found");
		Reporter.log("The Sub categories is found ");
		return element;
	}

	public static WebElement shopCategoriesNew() throws Throwable {
		Reporter.log("Searching for Electrical & Lighting ");

		if (isElementPresentbyCount(getInstance().getDriver(), By.linkText("Electrical & Lighting"))) {
			Log.info("'shopCategories' available to click");
			Reporter.log("'shopCategories' available to click");
			element = getInstance().getDriver().findElement(By.linkText("Electrical & Lighting"));
			element.click();
		} else {
			Log.info("'shopCategories' available to click");
			Reporter.log("'shopCategories' available to click");// *[@id="menu-7"]/li/a/p
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='menu-7']/li/a/p"));
			element.click();
		}
		// Thread.sleep(1000);

		Thread.sleep(1000);
		Log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");
		return element;
	}

	public static WebElement shopCategories_L1() throws Throwable {
		Reporter.log("Searching for Electrical & Lighting ");

		if (!isElementPresentbyCount(getInstance().getDriver(), By.linkText("Electrical & Lighting"))) {
			Log.info("'shopCategories' are not available to click");
			Reporter.log("'shopCategories' are not available to click");

		}
		Thread.sleep(1000);
		element = getInstance().getDriver().findElement(By.linkText("Electrical & Lighting"));
		element.click();
		Thread.sleep(1000);
		Log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");
		return element;
	}

	public static WebElement subCategories(int prim_cat_product) throws Throwable {

		Reporter.log("Clicking on Subcategories ");

		// String str =
		// "//*[@id='tab-page-body']/div[2]/section[2]/div/section[1]/div/div[1]/ul/li["
		// + prim_cat_product
		// + "]/div/h3/a";

		// String str =
		// "//*[@id='tab-page-body']/div[2]/section[2]/div/section[1]/div/div[1]/ul/li["
		// + prim_cat_product
		// + "]/div/h3/a";
		// *[@id="left-nav"]/nav/ul/li[1]/h2/a

		// String str =
		// "//*[@id='tab-page-body']/div[2]/section/div/section[1]/div/div[1]/div["
		// + prim_cat_product
		// + "]/a/img";
		// *[@id="tab-page-body"]/div[2]/section[2]/div/section[1]/div/div[2]/div[1]/div[1]/a/img

		// *[@id="tab-page-body"]/div[2]/section[2]/div/section[1]/div/div[2]/div[2]/div[1]/a/img

		String str = "//*[@id='tab-page-body']/div[2]/section[2]/div/section[1]/div/div[2]/div[" + prim_cat_product
				+ "]/div[1]/a/img";

		if (isElementPresentbyWait(getInstance().getDriver(), By.xpath(str))) {
			scrollWindowUntilElementVisible(getInstance().getDriver(), By.xpath(str));
			element = getInstance().getDriver().findElement(By.xpath(str));
		}

		Log.info("The sub Categories has been found");
		ForciblyClickElement(getInstance().getDriver(), element);
		Reporter.log("The element sub categories is found ");

		Thread.sleep(500);
		if (isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='pgroup-list-body']/div[2]/section[2]/ul/li[1]/a/figure/img"))) {
			// driver.findElement(By.xpath("//*[@id='pgroup-list-body']/div[2]/section[2]/ul/li[1]/a/figure/img")).isDisplayed()

			getInstance().getDriver().findElement(By.xpath("//*[@id='pgroup-list-body']/div[2]/section[2]/ul/li[1]/a/figure/img")).click();
		} else {
			// driver.findElement(
			// By.xpath("//*[@id='category-page-body']/div[2]/section/div/section[2]/ul/li[1]/a/figure/img"))
			// .click();
			// *[@id='pgroup-list-body']/div[2]/section[2]/div[2]/a[1]/figure/img
			getInstance().getDriver().findElement(By.xpath("//*[@id='pgroup-search-body']/div[2]/section[1]/div[1]/div/div[1]/a/img"))
					.click();

		}
		Thread.sleep(500);

		// *[@id="pgroup-list-body"]/div[2]/section[2]/ul/li[1]/a/figure/img
		// *[@id="pgroup-list-body"]/div[2]/section[2]/ul/li[1]/a/figure/img
		// *[@id="category-page-body"]/div[2]/section/div/section[2]/ul/li[1]/a/figure/img

		return element;
	}

	public static void AddShopCategoriesItem(int tempProduct) throws Throwable {

		Reporter.log("Selecting Product from 'Shop Categories'");
		picGroup_ProductSearch_ShopCategories(tempProduct);

		// picGroup_ProductSearch_ShopCategories

		Thread.sleep(1000);

		picGroup_FirstProduct();
		Reporter.log("Item Clicked");

		// Thread.sleep(4000);
		boolean isPrintCartLinkExist = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='print-product']", 4);

	}

	public static void AddShopCategoriesItemBasedOnProductPrice(int tempProduct, boolean getAmtOverLimit, double amt)
			throws Throwable {
		boolean flagSearch = false;
		int temp = 1;
		do {
			Reporter.log("Selecting Product from 'Shop Categories'");
			picGroup_ProductSearch_ShopCategories(temp);

			// Assert.assertTrue(! isElementPresentbyCount(driver,
			// By.xpath("//*[@id='prodInfo']")),
			// "PicGroup Item page contains Data ");

			// itemCountOnGrid =
			// compareItemCountOnGridwithLinkCount(driver,
			// By.xpath(".//*[@id='pictureGridContainer']/table"),
			// By.xpath("//*[@id='copyright']"),
			// nItemCountOnLink);

			Thread.sleep(1000);
			double tempAmt = 0;

			int i = 0;

			do {

				if (isElementPresentbyCount(getInstance().getDriver(),
						By.xpath("//*[@id='rowList_" + i + "']/*[@class='price navigate ']"))) {
					tempAmt = getNumericDollerAmount(picGroup_ProductItem()
							.findElement(By.xpath("//*[@id='rowList_" + i + "']/*[@class='price navigate ']"))
							.getText());

					if (getAmtOverLimit) {
						if (Double.valueOf(tempAmt) > amt) {
							picGroup_ProductItem().findElement(By.xpath("//*[@id='rowList_" + i + "']/td[2]")).click();
							flagSearch = true;
							// break;
						}
					} else {
						if (Double.valueOf(tempAmt) < amt) {
							picGroup_ProductItem().findElement(By.xpath("//*[@id='rowList_" + i + "']/td[2]")).click();
							flagSearch = true;
							// break;
						}
					}
					i++;
				} else {
					Reporter.log(" 'Shop Categories' doesn't have items");
					System.out.println(" 'Shop Categories' doesn't have items");
					break;
				}
				System.out.println("i=> " + i);
			} while (!flagSearch || i > 200);

			temp++;
		} while (!flagSearch && temp <= 3);
		// isElementPresentbyCount(driver,
		// By.xpath("//*[@id='prodInfo']")) ||

		Thread.sleep(1000);

		// Reporter.log("Click on addToCart ");
		// addToCart().click();
		//
		// Reporter.log("Click on checkOutFromItems ");
		// checkOutFromItems().click();
	}

	public static void GetPriceBasedsItemFromSearchHeaderHomePageSearchShopCategories(int tempProduct,
			boolean isSeachAmtShouldOverLimitofAmt, double amt) throws Throwable {
		boolean itemFound = false;
		// Home page Search at Search Bar

		if (!itemFound) {
			itemFound = getItemFromSearchBarWithrespectToAmt(isSeachAmtShouldOverLimitofAmt, amt);
			System.out.println(" Search Bar::search Item Found for Amount=> " + amt);
			Reporter.log("Search Bar::search Item Found for Amount=> " + amt);

		}
		if (itemFound == false) {
			// Home page Grids Search
			itemFound = getItemFromHomePageGrid(By.xpath("//*[@id='midsec']//*[@class='topsell']/ul[1]"), "li", 0,
					isSeachAmtShouldOverLimitofAmt, amt);
			System.out.println(" Search Grid 1::search Item Found for Amount=> " + amt);
			Reporter.log("Search Grid 1::search Item Found for Amount=> " + amt);
		}
		if (itemFound == false) {
			Reporter.log("Grid Change");
			itemFound = getItemFromHomePageGrid(By.xpath("//*[@id='midsec']//*[@class='topsell']/ul[1]"), "li", 8,
					isSeachAmtShouldOverLimitofAmt, amt);
			System.out.println(" Search Grid 2::search Item Found for Amount=> " + amt);
			Reporter.log("Search Grid 2::search Item Found for Amount=> " + amt);
		}
		if (itemFound == false) {
			// Shop Categories Search
			itemFound = getItemFromShopCategories(tempProduct, isSeachAmtShouldOverLimitofAmt, amt);
			System.out.println("Shop Categories::search Item Found for Amount=> " + amt);
			Reporter.log("Shop Categories::search Item Found for Amount=> " + amt);
		}
	}

	@SuppressWarnings("null")
	public static boolean getItemFromSearchBarWithrespectToItemNo(String Item)
			throws InterruptedException, ParseException {
		String SearchElement = null;

		boolean tempItemFoundFlag = false;
		String[] arraySearchElements = {};

		// arraySearchElements[0] = Item;

		// String criteria = Item + "," +
		// PropertyLoader.getInstance().getProperty("INPUT-USA-QAPRODCommonSearchItemList");
		String criteria = Item + "," + PropertyLoader.getInstance().getProperty(getInputDataString());

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		looplbl: for (int k = 0; k < arraySearchElements.length; k++) {
			SearchElement = arraySearchElements[k];

			searchTxtBox().clear();
			searchTxtBox().sendKeys(SearchElement);
			Reporter.log(" Searching  for element " + SearchElement);

			searchBtn().click();
			Reporter.log("The Search Button Clicked");

			Thread.sleep(1000);

			if (isElementPresentbyCount(getInstance().getDriver(), By.cssSelector("div.lft-panel > a"))) {
				forLeftPanel().click();
			}
			Thread.sleep(1000);
			List<WebElement> qallItemResults = null;
			boolean resultGridFound = isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@class='grid']"));
			if (resultGridFound) {
				qallItemResults = getInstance().getDriver().findElement(By.xpath("//*[@class='grid']")).findElements(By.tagName("li"));

				String strForNItems = null;
				int i = 0;
				int nItemCount = -1;
				for (WebElement trElement : qallItemResults) {
					boolean itemName = isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[contains(@id,'index_" + i + "')]/div[2]/p[1]/a"));
					boolean itemLink = isElementPresentbyCount(getInstance().getDriver(),
							By.xpath(".//*[@id='index_" + i + "']/div[4]/a"));

					if (itemName && itemLink) {

						// strForNItems = SearchHomePage.NoOfItems(i).getText();
						nItemCount = Integer.valueOf(strForNItems.replaceAll("[^0-9]", ""));
						if ((nItemCount <= 15) && (nItemCount > 0)) {
							tempItemFoundFlag = true;
							break looplbl;
						}
					} else {
						Reporter.log(" SearchResults Doesn't Contains Items");
						System.out.println("SearchResults Doesn't Contains Items");
						tempItemFoundFlag = false;
						break;
					}
					i++;
				}

			} else {
				Reporter.log(" SearchResults Doesn't Contains Items");
				System.out.println("SearchResults Doesn't Contains Items");
			}
		}
		return tempItemFoundFlag;
	}

	public static boolean getItemFromSearchBarWithrespectToAmt(boolean isSeachAmtShouldOverLimitofAmt, double amt)
			throws InterruptedException, ParseException {
		String SearchElement = null;
		double tempAmt = 0;
		boolean tempItemFoundFlag = false;

		// String criteria =
		// PropertyLoader.getInstance().getProperty("INPUT-USA-QAPRODCommonSearchItemList");
		String criteria = PropertyLoader.getInstance().getProperty(getInputDataString());

		String[] arraySearchElements = {};
		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		looplbl: for (int k = 0; k < arraySearchElements.length; k++) {
			SearchElement = arraySearchElements[k];

			searchTxtBox().clear();
			searchTxtBox().sendKeys(SearchElement);
			Reporter.log(" Searching  for element " + SearchElement);

			searchBtn().click();
			Reporter.log("The Search Button Clicked");

			Thread.sleep(1000);

			if (isElementPresentbyCount(getInstance().getDriver(), By.cssSelector("div.lft-panel > a"))) {
				forLeftPanel().click();
			}
			Thread.sleep(1000);
			List<WebElement> qallItemResults = null;
			boolean resultGridFound = isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@class='grid']"));
			if (resultGridFound) {
				qallItemResults = getInstance().getDriver().findElement(By.xpath("//*[@class='grid']")).findElements(By.tagName("li"));
				int i = 0;
				for (WebElement trElement : qallItemResults) {
					if (isElementPresentbyCount(getInstance().getDriver(),
							By.xpath("//*[contains(@id,'index_" + i + "')]/div[2]/p[1]/a"))) {

						tempAmt = getNumericDollerAmount(
								trElement.findElement(By.xpath("//*[contains(@id,'index_" + i + "')]/div[3]/div/p[2]"))
										.getText());
						if (isSeachAmtShouldOverLimitofAmt && Double.valueOf(tempAmt) > amt) {

							trElement.findElement(By.xpath("//*[contains(@id,'index_" + i + "')]/div[2]/p[1]/a"))
									.click();

							System.out
									.println("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
							Reporter.log("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);

							tempItemFoundFlag = true;
							break looplbl;
						} else if (!isSeachAmtShouldOverLimitofAmt && Double.valueOf(tempAmt) < amt) {
							trElement.findElement(By.xpath("//*[contains(@id,'index_" + i + "')]/div[2]/p[1]/a"))
									.click();
							System.out
									.println("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
							Reporter.log("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
							tempItemFoundFlag = true;
							break looplbl;
						}

					} else {
						Reporter.log(" SearchResults Doesn't Contains Items");
						System.out.println("SearchResults Doesn't Contains Items");
						tempItemFoundFlag = false;
						break;
					}
					i++;
				}
			} else {
				Reporter.log(" SearchResults Doesn't Contains Items");
				System.out.println("SearchResults Doesn't Contains Items");
			}
		}
		return tempItemFoundFlag;
	}

	public String splitAndAppendString(String strInPutURL, String strAppendWord) {
		// String strInPutURL =
		// "https://oci-uatgecmsus.systemax.com/checkout/view?checkoutId=454a32ad-5696-4f18-bc30-00f6f7090331#no-back";
		// String strAppendWord = "checkout/v2/";
		System.out.println("strInPutURL => " + strInPutURL);
		String[] bits = strInPutURL.split("checkout/");
		String prePart = bits[bits.length - bits.length];
		String postPart = bits[bits.length - 1];
		String outPutURL = prePart + strAppendWord + postPart;
		System.out.println("outPutURL= " + outPutURL);

		return outPutURL;
	}

	public static WebElement getItemFromSearchBarTillFound(String ItemKeys)
			throws InterruptedException, ParseException {
		String SearchElement = null;
		double tempAmt = 0;
		boolean tempItemFoundFlag = false;
		WebElement SearchResultElement = null;

		// String criteria =
		// PropertyLoader.getInstance().getProperty("INPUT-USA-QAPRODCommonSearchItemList");
		String criteria = PropertyLoader.getInstance().getProperty(getInputDataString());

		criteria = ItemKeys + "," + criteria;

		String[] arraySearchElements = {};
		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		looplbl: for (int k = 0; k < arraySearchElements.length; k++) {
			SearchElement = arraySearchElements[k];

			searchTxtBox().clear();
			searchTxtBox().sendKeys(SearchElement);
			Reporter.log(" Searching  for element " + SearchElement);

			searchBtn().click();
			Reporter.log("The Search Button Clicked");

			Thread.sleep(1000);

			if (isElementPresentbyCount(getInstance().getDriver(), By.cssSelector("div.lft-panel > a"))) {
				forLeftPanel().click();
			}
			Thread.sleep(1000);

			List<WebElement> qallItemResults = getInstance().getDriver().findElement(By.xpath("//*[@class='grid']"))
					.findElements(By.tagName("li"));

			int i = 0;
			for (WebElement trElement : qallItemResults) {

				if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[contains(@id,'index_" + i + "')]/div[2]/p[1]/a"))) {

					SearchResultElement = trElement
							.findElement(By.xpath("//*[contains(@id,'index_" + i + "')]/div[2]/p[1]/a"));
					tempItemFoundFlag = true;
					// break looplbl;

					/*
					 * tempAmt = getNumericDollerAmount(trElement
					 * .findElement(By.xpath("//*[contains(@id,'index_" + i +
					 * "')]/div[3]/div/p[2]")).getText()); if
					 * (isSeachAmtShouldOverLimitofAmt &&
					 * Double.valueOf(tempAmt) > amt) {
					 * 
					 * trElement.findElement(By.xpath("//*[contains(@id,'index_"
					 * + i + "')]/div[2]/p[1]/a")).click();
					 * 
					 * System.out.println("search Item Found with Amount=> " +
					 * tempAmt + " Compared with=> " + amt); Reporter.log(
					 * "search Item Found with Amount=> " + tempAmt +
					 * " Compared with=> " + amt);
					 * 
					 * tempItemFoundFlag = true; break looplbl; } else if
					 * (!isSeachAmtShouldOverLimitofAmt &&
					 * Double.valueOf(tempAmt) < amt) {
					 * trElement.findElement(By.xpath("//*[contains(@id,'index_"
					 * + i + "')]/div[2]/p[1]/a")).click(); System.out.println(
					 * "search Item Found with Amount=> " + tempAmt +
					 * " Compared with=> " + amt); Reporter.log(
					 * "search Item Found with Amount=> " + tempAmt +
					 * " Compared with=> " + amt); tempItemFoundFlag = true;
					 * break looplbl; }
					 */

				} else {
					Reporter.log(" SearchResults Doesn't Contains Items");
					System.out.println("SearchResults Doesn't Contains Items");
					tempItemFoundFlag = false;
					break;
				}
				i++;
			}
		}
		return SearchResultElement;

	}

	public static boolean getItemFromHomePageGrid(By byGridId, String countType, int cnt,
			boolean isSeachAmtShouldOverLimitofAmt, double amt) throws ParseException, InterruptedException {
		double tempAmt = 0;
		boolean tempItemFoundFlag = false;

		HomePage().click();

		List<WebElement> qallItemResults = getInstance().getDriver().findElement(byGridId).findElements(By.tagName(countType));
		int i = cnt;
		for (WebElement trElement : qallItemResults) {

			if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[contains(@id,'index_" + i + "')]/div[3]/div/p[1]"))) {

				if (!trElement.findElement(By.xpath("//*[contains(@id,'index_" + i + "')]/div[3]/div/p[1]")).getText()
						.contains("Call")) {

					tempAmt = getNumericDollerAmount(trElement
							.findElement(By.xpath("//*[contains(@id,'index_" + i + "')]/div[3]/div/p[1]")).getText()); // *[@id="index_14"]/div[3]/div/p[1]

					if (isSeachAmtShouldOverLimitofAmt && Double.valueOf(tempAmt) > amt) {
						trElement.findElement(By.xpath("//*[contains(@id,'index_" + i + "')]/div[2]/p[1]/a")).click();
						System.out.println("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
						Reporter.log("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
						tempItemFoundFlag = true;
						break;

					} else if (!isSeachAmtShouldOverLimitofAmt && Double.valueOf(tempAmt) < amt) {
						trElement.findElement(By.xpath("//*[contains(@id,'index_" + i + "')]/div[2]/p[1]/a")).click();
						System.out.println("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
						Reporter.log("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
						tempItemFoundFlag = true;
						break;
					}

				} else {
					Reporter.log(" Item's contains Call");
					System.out.println(" Item's contains Call");
					tempItemFoundFlag = false;
					break;
				}
			}
			i++;
		}
		return tempItemFoundFlag;
	}

	public static boolean getItemFromShopCategories(int tempProduct, boolean isSeachAmtShouldOverLimitofAmt, double amt)
			throws Throwable {
		boolean tempItemFoundFlag = false;
		Reporter.log("Selecting Product from 'Shop Categories'");
		picGroup_ProductSearch_ShopCategories(tempProduct);
		// Assert.assertTrue(! isElementPresentbyCount(driver,
		// By.xpath("//*[@id='prodInfo']")),
		// "PicGroup Item page contains Data ");
		Thread.sleep(1000);
		double tempAmt = 0;
		boolean flagSearch = false;
		int i = 0;
		do {
			if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='rowList_" + i + "']/*[@class='price navigate ']"))) {
				tempAmt = getNumericDollerAmount(picGroup_ProductItem()
						.findElement(By.xpath("//*[@id='rowList_" + i + "']/*[@class='price navigate ']")).getText());

				if (isSeachAmtShouldOverLimitofAmt && Double.valueOf(tempAmt) > amt) {
					picGroup_ProductItem().findElement(By.xpath("//*[@id='rowList_" + i + "']/td[2]")).click();
					System.out.println("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
					Reporter.log("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
					flagSearch = true;
					break;

				} else if (!isSeachAmtShouldOverLimitofAmt && Double.valueOf(tempAmt) < amt) {
					picGroup_ProductItem().findElement(By.xpath("//*[@id='rowList_" + i + "']/td[2]")).click();
					System.out.println("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
					Reporter.log("search Item Found with Amount=> " + tempAmt + " Compared with=> " + amt);
					flagSearch = true;
					break;
				}
				i++;
			} else {
				Reporter.log(" 'Shop Categories' doesn't have items");
				System.out.println(" 'Shop Categories' doesn't have items");
				break;
			}
		} while (!flagSearch);

		return tempItemFoundFlag;
	}

	public static WebElement addToCart() throws Throwable {

		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='add-cart-main']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-cart-main']"));
			ForciblyClickElement(getInstance().getDriver(), element);
			Log.info("Add Item to Cart button is found");
		}

		return element;
	}

	public static WebElement checkOutBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='sticky-section']/section[2]/a"));
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement checkOutAtViewCartBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='checkout-btn']"));
		scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='checkout-btn']"));
		ForciblyClickElement(getInstance().getDriver(), element);

		boolean errorAtCheckOut = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='view-cart-body']/section[1]/p", 1);
		// boolean isErrorAtCheckOutVisible = isElementPresentbyCount(driver,
		// By.xpath("//*[@id='view-cart-body']/section[1]/p"));

		if (errorAtCheckOut) {
			Reporter.log("Error prompted at 'CheckOut Page'");
			Reporter.log(" ");
			Reporter.log("Sending Error Mail....");

			// String strCheckOutErrorReferNo =
			// CompleteOrderPageErrorMsg().getAttribute("data-trace").toString().trim();

			String strErrorMsg = checkOutErrorMsg().getText().trim();
			String[] bits = strErrorMsg.split("#");
			String strCheckOutErrorReferNo = bits[bits.length - 1].toString().trim();

			String RecepientTOEMailIDS = PropertyLoader.getInstance()
					.getProperty("RecepientTOEMailIDS_MSQA_CheckOutError");
			String strPage = "CheckOut_Page";

			sendMailIfErrorPrompts(strPage, strCheckOutErrorReferNo, RecepientTOEMailIDS);

			// sendMailIfErrorPrompts();
			Reporter.log("Waiting for error appearance if any...");
			scrollWindowUntilElementVisible(getInstance().getDriver(), By.xpath("//*[@id='view-cart-body']/section[1]/p"));

			Thread.sleep(1000);
			Assert.assertTrue(!errorAtCheckOut, "Error not prompted at 'CheckOut Page'");
		}

		// if
		// ( isElementPresentbyCount(driver,
		// By.xpath("//*[@id='view-cart-body']/section[1]/p"))) {
		//
		// String strErrorMsg = checkOutErrorMsg().getText();
		//
		// flagCheckOutError = strErrorMsg
		// .contains("We're sorry, there was an error during checkout. Please
		// try again or call");
		// String[] bits = strErrorMsg.split("#");
		// String strTempCheckOutReferNo = bits[bits.length -
		// 1].toString().trim();
		//
		// strReport = userName + " / " + passWord + " :: " + "Checkout_Err ::
		// Ref No:-" + strTempCheckOutReferNo;
		//
		// strFinalSubject = strFinalSubject + "_CHECKOUT_ERROR";
		// Reporter.log("strReport Checkout => " + strReport);
		// }

		return element;
	}

	public static  WebElement checkOutErrorMsg() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='view-cart-body']/section[1]/p");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='view-cart-body']/section[1]/p"));
		return element;
	}

	public static WebElement CompleteOrderPageErrorMsg() throws ParseException {
		
		boolean isElementPresent = waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + "//*[@id='checkout-view-frm'] //div[@data-trace]", 1);
		if (isElementPresent) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='checkout-view-frm'] //div[@data-trace]"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@class='alertInline error fill']"));
		}
		return element;
	}

	public static WebElement continueShoppingBtn() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='sticky-section']/section[2]/button");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='sticky-section']/section[2]/button"));
		return element;
	}

	public static WebElement getProductTitleFromDescription() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='item-desc']"));
		Log.info("Prodcut Title Found");
		return element;
	}

	public static WebElement getProductQtyFromDescription() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//input[@class='add-cart-qty number-only-input']"));
		Log.info("Prodcut Qty Found");
		return element;
	}

	public static WebElement getItemKey_MainFromDescription() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='legacy']"));
		Log.info("itemKey_Main  Found");
		return element;
	}

	public static WebElement getProductPFromDescription() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='legacy']"));
		Log.info("itemKey_Main  Found");
		return element;
	}

	public static WebElement getProductItemNoFromDescription() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='legacy']"));
		Log.info("Prodcut ItemNo Found");
		return element;
	}

	public static WebElement forLeftPanel() {
		element = getInstance().getDriver().findElement(By.cssSelector("div.lft-panel > a"));
		Log.info("The LeftPanel has been found");
		// element.click();
		Reporter.log("The The LeftPanel is found ");
		return element;
	}
	// public static WebElement getProductQtyFromShoppingCart(int ItemNo) throws
	// InterruptedException {
	// element = driver.findElement(By.xpath("// *[@id='qty_30151385_17897']"));
	// Log.info("Prodcut Qty Found");
	// return element;
	// }

	public static void deleteAllItemsInShoppingCart() throws Throwable {
		System.out.println("Deleteing 'Shopping Cart' Grid Content...");

		// if (isElementPresentbyCount(driver,
		// By.xpath("//*[contains(@id,'page')]//*[contains(text(),'View
		// cart')]"))) {
		// sandy changes
		// boolean isViewCartExist = waitTillElementIsVisible(driver,
		// "xpath==//*[@id='cart-btn']", 5);
		boolean isViewCartExist = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='cart-btn']", 2);
		if (isViewCartExist) {
			Reporter.log("Verifying & deleting existing 'View Cart' items... ");
			viewCart();

			waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='empty-btn']", 1);
			String strEmptyCartText = getInstance().getDriver().findElement(By.xpath("//*[@class='empty-text']")).getText();
			boolean isCartEmpty = strEmptyCartText.contains("Your Cart Is Empty");

			if (!isCartEmpty) {
				waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@class='empty-btn']", 1);

				List<WebElement> tr_collection_Review = getInstance().getDriver()
						.findElements(By.xpath("//*[@id='cart-items-container']/div"));

				int intshoppingListCount = tr_collection_Review.size();

				// for (WebElement element : allFeatureLinkElements) {
				// currentFeatureLinkOptions.add(element.getAttribute("productView-features"));
				// }

				Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART TO DELETE = " + intshoppingListCount);
				System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART TO DELETE= " + intshoppingListCount);

				int col_num;
				// row_num;
				// int row_num = 1;O
				for (int row_num = 1; row_num <= intshoppingListCount; row_num++) {
					String strXpath = "//*[@id='cart-item-" + row_num + "']//*[contains(@class,'delete-item')]";
					if (isElementPresentbyCount(getInstance().getDriver(), By.xpath(strXpath))) {
						scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath(strXpath));
						String itemKey = getInstance().getDriver()
								.findElement(By.xpath("//*[@id='cart-item-" + row_num + "']/div[2]/p[1]")).getText();
						System.out.println("Shopping Cart :- Deleteing the Item with itemkey=> " + itemKey);
						getInstance().getDriver().findElement(By.xpath(strXpath)).click();
						// Thread.sleep(1000);
					}
					// row_num++;
				}
				Reporter.log(intshoppingListCount + " item(s) in Shopping cart has been deleted");

			} else {
				Reporter.log("Shopping cart is already Empty");
			}
		}

	}

	public static void deleteAlItemsInKeepForLaterGrid() throws Throwable {
		System.out.println("Deleteing Keep For Later Grid Content... ");
		// sandy changes
		// boolean isKeepForLaterGridExist = waitTillElementIsVisible(driver,
		// "xpath==//*[@id='save-later-container']/div",
		// 5);
		boolean isKeepForLaterGridExist = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='save-later-container']/div",
				2);

		if (isKeepForLaterGridExist) {

			List<WebElement> tr_collection_Review = getInstance().getDriver()
					.findElements(By.xpath("//*[@id='save-later-container']/div"));

			int rowCnt = tr_collection_Review.size();
			System.out.println("NUMBER OF ROWS IN THIS 'KEEP FOR LATER GRID' TABLE => " + rowCnt);
			int row_num, col_num;
			row_num = rowCnt;
			WebElement retElement = null;

			for (WebElement trElement : tr_collection_Review) {

				waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='save-later-container']/div[" + row_num + "]/div[2]",
						3);

				if (isElementPresentbyCount(getInstance().getDriver(),
						By.xpath("//*[@id='save-later-container']/div[" + row_num + "]/div[2]"))) {

					scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
							By.xpath("//*[@id='save-later-container']/div[" + row_num + "]/div[2]"));

					String strItemKey = getInstance().getDriver()
							.findElement(By.xpath("//*[@id='save-later-container']/div[" + row_num + "]/div[2]"))
							.getText();

					System.out.println("Keep for Later:- Deleteing ItemKey => " + strItemKey);

					getInstance().getDriver().findElement(By.xpath("//*[@id='save-later-container']/div[" + row_num + "]/div/button[1]"))
							.click();
					System.out.println("Keep for Later:-  ItemKey=> " + strItemKey + " Deleted ");

					Thread.sleep(1000);
				}
				row_num--;
			}
			Reporter.log("All Items in 'Keep for Later' has been deleted");
			// return retElement;
		} else {
			Reporter.log("'Keep for Later' grid is already Empty");
		}

	}

	public static WebElement searchProductItemAtShoppingCartGrid(String itemKey_Cart) throws InterruptedException {

		Reporter.log("Searching Data At ShoppingCartGrid");
		Thread.sleep(1000);
		List<WebElement> tr_collection_Review = getInstance().getDriver()
				.findElements(By.xpath("//*[@id='cartUpdateForm']/table/tbody/tr"));

		Reporter.log("NUMBER OF ROWS IN THIS TABLE = " + tr_collection_Review.size());
		System.out.println("NUMBER OF ROWS IN THIS TABLE = " + tr_collection_Review.size());
		int row_num, col_num;
		row_num = 1;
		WebElement retElement = null;
		for (WebElement trElement : tr_collection_Review) {

			System.out.println("Item Found =>" + trElement.getText());

			if (trElement.getText().contains(itemKey_Cart)) {

				retElement = trElement;
				break;
			}
			row_num++;
		}
		return retElement;
	}

	public static WebElement viewCart() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cart-btn']"));
		Log.info("'View Cart' button is found");
		ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement getProductPriceFromDescription() throws InterruptedException {
		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@class='price main']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@class='price main']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@class='price-promo price']"));
		}

		Log.info("Prodcut Price Found");
		return element;
	}

	public static WebElement getSubtotalAtShoppingCart() throws InterruptedException, Throwable {
		waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='cart-total-price']", 1);
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cart-total-price']"));
		Log.info("Prodcut Price Found");
		return element;
	}

	public static WebElement checkOutFromItems() throws Throwable {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='addToCart_popUp']/div/div[3]/p/a[2]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addToCart_popUp']/div/div[3]/p/a[2]"));

		ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("Check Out button is found");

		return element;
	}

	public static WebElement printConfirmation() throws InterruptedException {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='order_confirm']/div[1]/a");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='order_confirm']/div[1]/a"));
		Log.info("Print order confirmation button is found");

		return element;
	}

	public static boolean IsprintConfirmationExist() {
		return isElementPresentbyWait(getInstance().getDriver(), By.xpath(".//*[@id='order_confirm']/div[1]/a"));
	}

	public static int compareItemCountOnGridwithLinkCount(WebDriver driver, By byGridId, By byElementToscrolled,
			int tempItemCountOnLink) throws Throwable {

		int tempItemCountOnGrid, FinaltemCountOnGrid = 0;
		int repaetCount = 0;
		int maxRepeatCount = 20;
		do {
			tempItemCountOnGrid = getItemsCountOnGrid(driver, byGridId, byElementToscrolled);
			FinaltemCountOnGrid = FinaltemCountOnGrid + tempItemCountOnGrid;
			System.out.println("tempItemCountOnLink=> " + tempItemCountOnLink + " tempItemCountOnGrid=> "
					+ tempItemCountOnGrid + " repaetCount=> " + repaetCount + " maxRepaetCount=> " + maxRepeatCount);
			repaetCount++;
		} while (tempItemCountOnLink != FinaltemCountOnGrid && repaetCount < maxRepeatCount);

		return FinaltemCountOnGrid;
	}

	public static int getItemsCountOnGrid(WebDriver driver, By byGridId, By byElementToscrolled) throws Throwable {

		scrollWindowUntilElementVisibleUsingJavaScript(driver, byElementToscrolled);

		// scrollWindowUntilElementVisible(driver,
		// byElementToscrolled);

		// Thread.sleep(1000);

		WebElement tbl = driver.findElement(byGridId);
		List<WebElement> qallItemResults = tbl.findElements(By.tagName("tr"));
		int intItemCount = qallItemResults.size();

		// System.out.println("qallItemResults.size()=> " +
		// qallItemResults.size());

		int i = 0;
		try {
			for (WebElement trElement : qallItemResults) {
				trElement.findElement(By.xpath("//*[@id='rowList_" + i + "']/td[2]")).getText().toString();// *[@id="rowList_14"]
				System.out.println(" i-=> " + i + " Item name=> "
						+ trElement.findElement(By.xpath("//*[@id='rowList_" + i + "']/td[2]")).getText().toString());// *[@id="addToCartPopup_itemKey"]
				i++;
			}
		} catch (Throwable e) {
			System.out.println(" i+=> " + i);
		}
		return i;
	}

	public int getItemsCountOnGrid(WebDriver driver, By byGridId, String countType) throws Throwable {

		// scrollWindowUntilElementVisibleUsingJavaScript(driver,
		// byElementToscrolled);

		// scrollWindowUntilElementVisible(driver,
		// byElementToscrolled);

		// Thread.sleep(1000);

		// WebElement tbl = driver.findElement(byGridId);
		List<WebElement> qallItemResults = driver.findElement(byGridId).findElements(By.tagName(countType));
		int intItemCount = qallItemResults.size();

		// System.out.println("qallItemResults.size()=> " +
		// qallItemResults.size());

		int i = 0;
		try {
			for (WebElement trElement : qallItemResults) {
				// trElement.findElement(By.xpath(" //*[contains(@id,'index_')]
				// ")).getText().toString();

				System.out.println("trElement=> " + trElement.getText().toString());
				// System.out.println("Price => " +
				// trElement.findElement(By.xpath("//*[@class='price']")).getText());
				// *[@id="index_0"]/div[3]/div/p[1]
				// //*[@id="index_1"]//*[@class='price']

				Assert.assertTrue(!trElement.getText().toString().contains("Call"), "Item Price is Perfect ");

				if (trElement.getText().toString().contains("Call")) {
					System.out.println("Item contains Call 1.888.645.0878  => " + trElement.getText().toString());

				}

				i++;
			}
		} catch (Throwable e) {
			System.out.println(" i=> " + i);
		}
		return i;
	}

	public static void postCheckoutActionResTrictedMethodForOtherTestCase(String userName, String password)
			throws Throwable {
		try {
			LoginAndContinueClick(userName, password);

			actionForCVVResTrictedMethodForOtherTestCase();

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void actionForCVVResTrictedMethodForOtherTestCase() throws Throwable {
		try {
			if (isAddPaymentBtnDisplayed() && !isOpenCreditOptionDisplayed()) {
				addPaymentMethodBtn().click();
				Reporter.log("The add payment button is clicked");
				Thread.sleep(2000);
				cardNameTxtBox("Pg Sany");
				Reporter.log("The Card Name has been entered");
				cardNumberTxtBox("5454545454545454");
				Reporter.log("The card Number has been entered");
				// expMonthDropDown(3);
				Reporter.log("The exp month has been selected from month drop down");
				expYearDropDown("2");
				Reporter.log("The exp year has been selected from year drop down");

				cvvTxtBox().sendKeys("1234");
				cvvTxtBox().sendKeys(Keys.TAB);
				Reporter.log("The cvv number is entered");

				saveCardFlagCheckBox().click();
				Reporter.log("The saveCard Flag check box is checked");

				updatePaymentMethodBtn().click();
				Reporter.log("The update payment button on popup is clicked");
			} else if (!isOpenCreditOptionDisplayed()) {
				EnterCvv();
				Reporter.log("The cvv number is entered in box");
			}

			Reporter.log("Clicking on globalterms  & TruckShipmentTerms Check boxes & Complete Button");
			ClickonTermsAndCompleteOrderButtonResTrictedMethodForOtherTestCase();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void ClickonTermsAndCompleteOrderButtonResTrictedMethodForOtherTestCase() throws Throwable {
		Reporter.log("Clicking on globalterms Check box");
		if (isglobaltermsChkboxElementDisplayed() && !globaltermsChkbox().isSelected()) {
			WebElement ele = globaltermsChkbox();
			ForciblyClickElement(getInstance().getDriver(), ele);
			Reporter.log("The global terms checkbox has Checked");
		}
		Reporter.log("Clicking on truckShipmentTerms Check box");
		if (isTruckShipmentTermsVisible() && !truckShipmenttermsChkbox().isSelected()) {
			WebElement ele = truckShipmenttermsChkbox();
			ForciblyClickElement(getInstance().getDriver(), ele);
			Reporter.log("The truck shipment terms is checked");
		}

		// This is very important function to skip the Production orders before
		// click on'completeOrderBtn'

		Thread.sleep(1000);
		completeOrderBtn();
		Thread.sleep(1000);
		Reporter.log("Complete Order button has been clicked");
	}

	public static void BypassCheckOutButton() throws Throwable {
		if (!isCvvTextBoxElementDisplayed()) {
			Thread.sleep(3000);

			Reporter.log(
					"Search Item has uexpected error which not allowing click on checkout button... Checking for default search item from property file");
			deleteAllItemsInShoppingCart();
			// getDataFromQuickOrder(PropertyLoader.getInstance().getProperty("INPUT-USA-QAPRODCommonSearchItemList_Single"),
			// "1");
			getDataFromQuickOrder(
					PropertyLoader.getInstance().getProperty("INPUT-USA-QAPRODCommonSearchItemList_Single"), "1");
			PropertyLoader.getInstance().getProperty(getInputDataString());
			// EmailOrderConfirmationPage.cartCheckOut().click();
		}

	}

	public String getErrorTextMessegesFromJavaScript(String path) throws Throwable {
		String beforeScript = "return window.getComputedStyle(document.querySelector('" + path
				+ "'),':before').getPropertyValue('content')";
		String afterScript = "return window.getComputedStyle(document.querySelector('" + path
				+ "'),':after').getPropertyValue('content')";
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
		String beforeContent = (String) js.executeScript(beforeScript);
		String afterContent = (String) js.executeScript(afterScript);
		System.out.println("pg stError=> " + beforeContent + afterContent);
		return beforeContent + afterContent;
	}

	public static WebElement getErrorAccountFromJavaScript() throws InterruptedException {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='carrrier-flds-cont']/div/label"));
		Log.info("account text is found");
		// System.out.println("Account no displayed =>" +element );
		return element;
	}

	public static WebElement getErrorPhoneFromJavaScript() throws InterruptedException {

		element = getInstance().getDriver().findElement(
				By.xpath("=//*[@id='carrrier-flds-cont']//label[contains(text(),'Your Phone #: (required)')]"));
		Log.info("account text is found");
		// System.out.println("Account no displayed =>" +element );
		return element;
	}

	public static WebElement getErrorPhoneNotValidFromJavaScript() throws InterruptedException {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cc-phone-not-valid']"));
		Log.info("account text is found");
		// System.out.println("Account no displayed =>" +element );
		return element;
	}

	public static WebElement getAddPaymentErrorText() throws InterruptedException {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='msgRef']/div[2]"));
		Log.info("account text is found");
		// System.out.println("Account no displayed =>" +element );
		return element;
	}

	public String getAddAddressAddPaymentFromJavaScript(String path) throws Throwable {
		String beforeScript = "return window.getComputedStyle(document.querySelector('" + path
				+ "'),':before').getPropertyValue('content')";
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
		String beforeContent = (String) js.executeScript(beforeScript);

		System.out.println("pg stError=> " + beforeContent);
		return beforeContent;
	}

	public static void handling_OfferActivation_Frame() throws Throwable {
		System.out.println("Handling Offer popup if Exist... ");
		boolean isOfferWindowPopupVisible = false;
		boolean isOfferWindowCloseButtonVisible = false;

		Thread.sleep(500);

		isOfferWindowPopupVisible = waitTillElementIsVisible(getInstance().getDriver(), "xpath==//*[@id='ltkpopup-content']/div[1]", 1);

		if (!isOfferWindowPopupVisible) {
			isOfferWindowCloseButtonVisible = waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@id='ltkpopup-close-button']/button", 1);
		}

		System.out.println(" isOfferWindowPopupVisible=> " + isOfferWindowPopupVisible
				+ " isOfferWindowCloseButtonVisible=> " + isOfferWindowCloseButtonVisible);

		if (isOfferWindowPopupVisible || isOfferWindowCloseButtonVisible) {
			int cntWindow = 1;
			do {
				if (getInstance().getDriver().findElement(By.xpath("//*[@id='ltkpopup-close-button']/button")).isDisplayed()) {

					isOfferWindowCloseButtonVisible = waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//*[@id='ltkpopup-close-button']/button", 1);

					Thread.sleep(500);
					System.out.println("Clicking at Close button... ");

					element = getInstance().getDriver().findElement(By.xpath("//*[@id='ltkpopup-close-button']/button"));
					JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
					((JavascriptExecutor) getInstance().getDriver()).executeScript("arguments[0].click()", element);

					System.out.println("Verifying whether Add Window is still opened...");
					isOfferWindowPopupVisible = waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//*[@id='ltkpopup-content']/div[1]", 1);

					System.out.println("Inside isOfferWindowPopupVisible=> " + isOfferWindowPopupVisible);
					System.out.println(
							"Counter=> " + cntWindow + " isOfferWindowPopupVisible=> " + isOfferWindowPopupVisible);

					cntWindow--;
				}
			} while (isOfferWindowPopupVisible && cntWindow > 0);

			if (isOfferWindowPopupVisible) {
				System.out.println("Offer window is not Handled by code");
			} else {
				System.out.println("Element Clicked");
				System.out.println("Offer window handled successfully");
			}
		} else {
			System.out.println("Offer window is not available OR Code not get excuted ");
		}
	}

	public static void handling_OfferActivation_Frame_MinimumLowTime() throws Throwable {
		System.out.println("Handling Offer popup if Exist... ");
		boolean isOfferWindowPopupVisible = false;
		boolean isOfferWindowCloseButtonVisible = false;
		getInstance().getDriver().navigate().refresh();
		// Thread.sleep(1000);

		WebDriverWait webDriverWait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(20));

		waitForPageLoaded(getInstance().getDriver());
		// isOfferWindowCloseButtonVisible =
		// waitTillElementIsVisible(driver,
		// "xpath==//*[@id='ltkpopup-close-button']/button", 1);
		// System.out.println("OutSide isOfferWindowCloseButtonVisible=> " +
		// isOfferWindowCloseButtonVisible);

		int cnt = 1;
		while (isOfferWindowCloseButtonVisible || cnt > 0) {

			isOfferWindowCloseButtonVisible = waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@id='ltkpopup-close-button']/button", 1);
			System.out.println(
					"cnt=> " + cnt + " Inside isOfferWindowCloseButtonVisible=> " + isOfferWindowCloseButtonVisible);

			if (isOfferWindowCloseButtonVisible) {
				// driver.navigate().refresh();
				System.out.println("Clicking at Close button... ");

				element = getInstance().getDriver().findElement(By.xpath("//*[@id='ltkpopup-close-button']/button"));
				JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
				((JavascriptExecutor) getInstance().getDriver()).executeScript("arguments[0].click()", element);

				System.out.println("Clicked at Close button using JavaScript... ");
				break;

			} else {
				System.out.println("Offer window is not available OR Code not get excuted yet");
			}
			cnt--;
		}

	}

	public static void handling_OfferActivation_Frame_lowTimeNew() throws Throwable {
		System.out.println("Handling Offer popup if Exist... ");
		boolean isOfferWindowPopupVisible = false;
		boolean isOfferWindowCloseButtonVisible = false;

		Thread.sleep(500);

		getInstance().getDriver().navigate().refresh();

		WebDriverWait webDriverWait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(5));

		waitForElementToBePresent(getInstance().getDriver(),
				By.xpath("//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button"), 1);

		if (ConstantMain.Is_CA_Locale) {
			// Thread.sleep(10000); blocked as Adv window disabled
			Thread.sleep(1000);
			isOfferWindowCloseButtonVisible = waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button", 5);
		} else {
			Thread.sleep(2000);
			isOfferWindowCloseButtonVisible = waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button", 1);
		}

		System.out.println(" isOfferWindowPopupVisible=> " + isOfferWindowPopupVisible
				+ " isOfferWindowCloseButtonVisible=> " + isOfferWindowCloseButtonVisible);

		boolean isOfferWindowDisplayed = false;
		if (isOfferWindowCloseButtonVisible) {
			int cntWindow = 1;
			do {
				isOfferWindowDisplayed = getInstance().getDriver()
						.findElement(By.xpath(
								"//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button"))
						.isDisplayed();

				System.out.println("isOfferWindowDisplayed=> " + isOfferWindowDisplayed);

				if (isOfferWindowDisplayed) {

					Thread.sleep(500);

					System.out.println("Clicking at Close button... ");

					element = getInstance().getDriver().findElement(By.xpath(
							"//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button"));
					JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
					((JavascriptExecutor) getInstance().getDriver()).executeScript("arguments[0].click()", element);

					System.out.println("Clicked at Close button using JavaScript... ");

					isOfferWindowCloseButtonVisible = false;

					System.out.println("Counter=> " + cntWindow + " After delete isOfferWindowCloseButtonVisible=> "
							+ isOfferWindowCloseButtonVisible);

					cntWindow--;
				}
			} while (isOfferWindowCloseButtonVisible && cntWindow > 0);

			if (isOfferWindowCloseButtonVisible) {
				System.out.println("Offer window is not Handled by code");
			} else {
				System.out.println("Element Clicked");
				System.out.println("Offer window handled successfully 1 low ");
			}

			// CommonMethods.handleSurveyPopup_New();

			// CommonMethods.handleFeedBackSurveyPopup_New();
		} else {
			System.out.println("Offer window is not available OR Code not get excuted ");

			// CommonMethods.handleSurveyPopup_New();
			// CommonMethods.handleFeedBackSurveyPopup_New();
		}
	}

	public static  void handleFeedBackSurveyPopup_New() throws ParseException, InterruptedException {
		// Thread.sleep(1000);
		System.out.println("Handling Survey Popup if Exist... ");
		boolean isSurveyPopupDisplayed = false;
		isSurveyPopupDisplayed = waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.SurveyPopup"), 20);
		if (isSurveyPopupDisplayed) {
			int cntWindow = 3;
			do {
				isSurveyPopupDisplayed = waitTillElementIsVisible(CommonMethods.getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.SurveyPopup"), 1);

				System.out.println("isSurveyPopupDisplayed=> " + isSurveyPopupDisplayed);

				if (isSurveyPopupDisplayed) {
					Thread.sleep(500);
					System.out.println("Clicking at Close button... ");
					click_SurveypopupCloseIcon();
					isSurveyPopupDisplayed = false;
					System.out.println(
							"Counter=> " + cntWindow + " After close of Survey Popup=> " + isSurveyPopupDisplayed);
					cntWindow--;
				}
			} while (isSurveyPopupDisplayed && cntWindow > 0);

			if (isSurveyPopupDisplayed) {
				System.out.println("Survey Popup is not Handled by code");
			} else {
				System.out.println("Survey Popup closed successfully");
			}
		} else {
			System.out.println("Survey Popup doesn't Appeared at page ");
		}
	}

	public static void click_SurveypopupCloseIcon() {
		scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SurveyPopup.closeButton")));

		methodeName = getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SurveyPopup.closeButton")),
				methodeName);

	}

	public static void handling_OfferActivation_Frame_lowTime() throws Throwable {
		System.out.println("Handling Offer popup if Exist... ");
		boolean isOfferWindowPopupVisible = false;
		boolean isOfferWindowCloseButtonVisible = false;

		Thread.sleep(500);

		getInstance().getDriver().navigate().refresh();

		WebDriverWait webDriverWait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(20));

		waitForElementToBePresent(getInstance().getDriver(), By.xpath("//*[@id='ltkpopup-close-button']/button"), 1);

		if (ConstantMain.Is_CA_Locale) {
			Thread.sleep(10000);
			isOfferWindowCloseButtonVisible = waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@id='ltkpopup-close-button']/button", 2);
		} else {
			Thread.sleep(1000);
			isOfferWindowCloseButtonVisible = waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==//*[@id='ltkpopup-close-button']/button", 2);
		}

		System.out.println(" isOfferWindowPopupVisible=> " + isOfferWindowPopupVisible
				+ " isOfferWindowCloseButtonVisible=> " + isOfferWindowCloseButtonVisible);

		boolean isOfferDisplay = false;
		if (isOfferWindowCloseButtonVisible) {
			int cntWindow = 1;
			do {
				isOfferDisplay = getInstance().getDriver().findElement(By.xpath("//*[@id='ltkpopup-close-button']/button"))
						.isDisplayed();

				System.out.println("isOfferDisplay=> " + isOfferDisplay);

				if (isOfferDisplay) {

					Thread.sleep(500);

					System.out.println("Clicking at Close button... ");

					element = getInstance().getDriver().findElement(By.xpath("//*[@id='ltkpopup-close-button']/button"));
					JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
					((JavascriptExecutor) getInstance().getDriver()).executeScript("arguments[0].click()", element);

					System.out.println("Clicked at Close button using JavaScript... ");

					isOfferWindowCloseButtonVisible = false;

					System.out.println("Counter=> " + cntWindow + " After delete isOfferWindowCloseButtonVisible=> "
							+ isOfferWindowCloseButtonVisible);

					cntWindow--;
				}
			} while (isOfferWindowCloseButtonVisible && cntWindow > 0);

			if (isOfferWindowCloseButtonVisible) {
				System.out.println("Offer window is not Handled by code");
			} else {
				System.out.println("Element Clicked");
				System.out.println("Offer window handled successfully 1 low ");
			}
		} else {
			System.out.println("Offer window is not available OR Code not get excuted ");
		}
	}

	// Parag From Here with New Code 29 June 2022

	public static void select_ItemFromList(String elementListBox, String preElementItem, String postElementItem,
			String selectItem) throws Throwable {
		try {

			// selectItem = String.format("%02d", Integer.valueOf(selectItem));

			System.out.println("Selecting '" + selectItem + "' at Listbox ...");
			Reporter.log("Selecting '" + selectItem + "' at Listbox ...");

			Thread.sleep(1000);

			scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(elementListBox));

			click_ListBox(elementListBox);
			Thread.sleep(2000);

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));

			int i = 1;
			for (WebElement trElement : allItemResults) {

				scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem));

				if (isElementPresentbyWait(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem))) {

					String strItem = trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem))
							.getText().toString();

					if (strItem.contains(selectItem)) {
						// trElement.findElement(By.xpath(preElementItem + "[" +
						// i + "]" + postElementItem)).click();
						clickElementWithJavaScript(getInstance().getDriver(),
								By.xpath(preElementItem + "[" + i + "]" + postElementItem), strItem);
						Thread.sleep(1000);
						break;
					}
				} else {
					System.out.println("Doesn't Contains expected Items");
					// Reporter.log("SearchResults Doesn't Contains expected
					// Items");
				}
				i++;
			}
		} catch (Exception e) { // logErrorToReporter();
			Assert.fail();
		}
	}

	public static void select_ItemFromListDynamicDuplicate(String elementListBox, String preElementItem,
			String postElementItem) throws Throwable {
		try {

			// selectItem = String.format("%02d", Integer.valueOf(selectItem));

			System.out.println("Selecting list item Dynamically at Listbox...");
			Reporter.log("Selecting list item Dynamically at Listbox...");

			Thread.sleep(1000);

			scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(elementListBox));

			click_ListBox(elementListBox);
			Thread.sleep(1000);

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));

			int i = 2;
			for (WebElement trElement : allItemResults) {

				scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem));

				if (isElementPresentbyWait(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem))) {

					String strItem = trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem))
							.getText().toString();

					if (strItem.equalsIgnoreCase("")) {
						// trElement.findElement(By.xpath(preElementItem + "[" +
						// i + "]" + postElementItem)).click();
						clickElementWithJavaScript(getInstance().getDriver(),
								By.xpath(preElementItem + "[" + i + "]" + postElementItem), "");
						Thread.sleep(1000);
						break;
					}
				} else {
					System.out.println("Doesn't Contains expected Items");
					// Reporter.log("SearchResults Doesn't Contains expected
					// Items");
				}
				i++;
			}
		} catch (Exception e) {
			// logErrorToReporter();
			Assert.fail();
		}
	}

	public static void select_ItemFromListDynamic(String elementListBox, String preElementItem,
			String postElementItem) {
		try {

			waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + elementListBox, 1);
			getInstance().getDriver().findElement(By.xpath(elementListBox)).click();

			System.out.println("Selecting list item Dynamically at Listbox wait for 10 sec...");
			Reporter.log("Selecting list item Dynamically at Listbox wait for 10 sec...");

			Thread.sleep(10000);

			waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + preElementItem, 5);

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));
			int totalItemCount = allItemResults.size();

			int randomSelectedItemIndex = getRandomInt(1, totalItemCount);

			System.out.println("Selecting list item Dynamically at Listbox with index " + randomSelectedItemIndex
					+ " ...  out of " + totalItemCount);
			Reporter.log("Selecting list item Dynamically at Listbox with index " + randomSelectedItemIndex
					+ " ...  out of " + totalItemCount);

			boolean isElementVisible = false;

			int i = 1;
			for (WebElement trElement : allItemResults) {

				scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem));

				if (isElementPresentbyWait(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem)))

					isElementVisible = waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + preElementItem + "[" + i + "]" + postElementItem, 1);

				if (isElementVisible) {
					String strItem = trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem))
							.getText().toString();

					// strItem = String.format("%02d",
					// Integer.valueOf(strItem));

					if (i == randomSelectedItemIndex) {

						System.out.println(
								"Selecting list item Dynamically at Listbox with item name=>   " + strItem + " ... ");
						Reporter.log(
								"Selecting list item Dynamically at Listbox with item name => " + strItem + " ... ");

						trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem)).click();
						Thread.sleep(1000);
						break;
					}
				} else {
					System.out.println("Doesn't Contains expected Items");
					Reporter.log("SearchResults Doesn't Contains expected Items");
				}
				i++;
			}
		} catch (Exception e) {
			// logErrorToReporter();
			Assert.fail();
		}
	}

	public static void select_ItemFromList(String elementListBox, String preElementItem, String postElementItem,
			int intSelectItem) throws Throwable {
		try {
			String strSelectItem = String.format("%02d", intSelectItem);

			System.out.println("Selecting '" + strSelectItem + "' at Listbox...");
			Reporter.log("Selecting '" + strSelectItem + "' at Listbox... ");

			waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + elementListBox, 1);
			scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(elementListBox));
			getInstance().getDriver().findElement(By.xpath(elementListBox)).click();

			Thread.sleep(1000);

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));

			boolean isElementVisible = false;

			int i = 1;
			for (WebElement trElement : allItemResults) {

				scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem));

				if (isElementPresentbyWait(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem)))

					isElementVisible = waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + preElementItem + "[" + i + "]" + postElementItem, 1);

				if (isElementVisible) {
					String strItem = trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem))
							.getText().toString();

					strItem = String.format("%02d", Integer.valueOf(strItem));

					if (strItem.equalsIgnoreCase(strSelectItem)) {
						try {
							trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem)).click();
						} catch (Exception e) {

							// CommonMethods.enterText(driver,
							// By.xpath("//*[@id='year-input']"), strSelectItem,
							// "");
							scrollWindowUntilElementVisible(getInstance().getDriver(),
									trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem)));
							ForciblyClickElement(getInstance().getDriver(),
									trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem)));
						}
						// CommonMethods.clickElementWithJavaScript(driver,
						// By.xpath(preElementItem + "[" + i + "]" +
						// postElementItem), "");
						Thread.sleep(1000);
						break;
					}
				} else {
					System.out.println("Doesn't Contains expected Items");
					// Reporter.log("SearchResults Doesn't Contains expected
					// Items");
				}
				i++;
			}
		} catch (Exception e) { // logErrorToReporter();
			Assert.fail(e.getMessage());
		}
	}

	public static void select_RadioOption(String elementListBox, String preElementItem, String postElementItem,
			String selectItem) {
		try {

			System.out.println("Selecting '" + selectItem + "' as Radio List...");
			Reporter.log("Selecting '" + selectItem + "'  as Radio List ...");

			// driver.findElement(By.xpath(elementListBox)).click();

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));
			int i = 1;
			for (WebElement trElement : allItemResults) {

				if (isElementPresent(getInstance().getDriver(), By.xpath(preElementItem + "[" + i + "]" + postElementItem))) {

					String strItem = trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem))
							.getText().toString();

					if (strItem.equalsIgnoreCase(selectItem)) {
						trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem)).click();
						break;
					}

				} else {
					System.out.println("Doesn't Exist");
					// Reporter.log("SearchResults Doesn't Contains expected
					// Items");
				}
				i++;
			}
		} catch (Exception e) { // logErrorToReporter();

			Assert.fail();

		}
	}

	public static List<WebElement> getAllElements(WebDriver driver, By elementLocation) {
		try {
			List<WebElement> allElements = driver.findElements(elementLocation);
			// System.out.println("AllElements=>" + allElements);

		} catch (Exception e) {
			// Log.error(elementLocation);
			// /logErrorToReporter();
			Reporter.log("Failure cause:- " + elementLocation);
			Assert.fail();
		}
		return driver.findElements(elementLocation);
	}

	public static void enterText(WebDriver driver, By elementLocation, String textToEnter, String txtBoxName) {
		try {
			WebElement searchElementLocation = driver.findElement(elementLocation);

			searchElementLocation.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
			searchElementLocation.sendKeys(textToEnter);
			System.out.println("Entered '" + textToEnter + "' into '" + txtBoxName + "' field ");
			Reporter.log("Entered '" + textToEnter + "' into '" + txtBoxName + "' field ");
		} catch (Exception e) {
			// log.error(elementLocation);
			// /logErrorToReporter();
			Reporter.log("Failure cause:- " + elementLocation);
			Assert.fail();
		}
	}

	@SuppressWarnings("static-access")
	public static void enterKeysAndCtrAInText(WebDriver driver, By elementLocation, Keys oKeys, String txtBoxName) {
		try {
			WebElement searchElementLocation = driver.findElement(elementLocation);

			searchElementLocation.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
			searchElementLocation.sendKeys(oKeys);

			System.out.println("Entered '" + oKeys.TAB + "' into '" + txtBoxName + "' field ");
			Reporter.log("Entered '" + oKeys.TAB + "' into '" + txtBoxName + "' field ");
		} catch (Exception e) {
			// log.error(elementLocation);
			// /logErrorToReporter();
			Reporter.log("Failure cause:- " + elementLocation);
			Assert.fail();
		}
	}

	@SuppressWarnings("static-access")
	public static void enterOnlyKeysInText(WebDriver driver, By elementLocation, Keys oKeys, String txtBoxName) {
		try {
			WebElement searchElementLocation = driver.findElement(elementLocation);

			// searchElementLocation.sendKeys(Keys.chord(Keys.CONTROL, "a",
			// Keys.DELETE));
			searchElementLocation.sendKeys(oKeys);

			System.out.println("Entered '" + oKeys.TAB + "' into '" + txtBoxName + "' field ");
			Reporter.log("Entered '" + oKeys.TAB + "' into '" + txtBoxName + "' field ");
		} catch (Exception e) {
			// log.error(elementLocation);
			// /logErrorToReporter();
			Reporter.log("Failure cause:- " + elementLocation);
			Assert.fail();
		}
	}

	public static void clickElement(WebDriver driver, By elementLocation, String btnName) {
		// System.out.println("===============================================================>>
		// Paggy Start");
		// System.out.println("driver => " + driver);
		// System.out.println("ConstantMain.IS_JENKIN => " +
		// ConstantMain.IS_JENKIN + " For Button " + btnName);
		// System.out.println("===============================================================>>
		// Paggy End");

		try {
			if (ConstantMain.IS_JENKIN) {

				driver.findElement(elementLocation).click();

				Reporter.log("Button '" + btnName + "' Clicked");

			} else {
				System.out.println("elementLocation => " + elementLocation);
				driver.findElement(elementLocation).click();
				Reporter.log("Button '" + btnName + "' Clicked");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void hoverElement(WebDriver driver, By elementLocation, String elementName) {
		try {
			Actions action = new Actions(driver);

			element = driver.findElement(elementLocation);

			action.moveToElement(element).build().perform();

			Reporter.log("Element '" + elementName + "' hovered...");

		} catch (

		Exception e) {
			e.printStackTrace();
		}
	}

	public static void clickElementWithJavaScript(WebDriver driver, By elementLocation, String btnName) {
		try {
			// System.out.println("PP1 Ash => " + "1000");
			Thread.sleep(500);

			System.out.println("elementLocation => " + elementLocation);

			WebElement element = driver.findElement(elementLocation);
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			executor.executeScript("arguments[0].click();", element);

			Reporter.log("Button '" + btnName + "' Clicked using javascript");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static WebElement getElement(WebDriver driver, By elementLocation, String btnName) {
		WebElement getElement = null;
		try {
			getElement = driver.findElement(elementLocation);

		} catch (Exception e) {
			Reporter.log("Element not present-----------> " + elementLocation);
			// Reporter.log("Failure cause :- " + e.getMessage());
			System.out.println("Failure cause :- " + e.getMessage());
			e.printStackTrace();
		}
		return getElement;
	}

	public static void selectCheckBoxElement(WebDriver driver, By elementLocation, String checkboxName) {
		try {

			WebElement searchElementLocation = driver.findElement(elementLocation);
			if (!searchElementLocation.isSelected()) {
				// ***Click interrupt issue
				// searchElementLocation.click();
				clickElementWithJavaScript(driver, elementLocation, checkboxName);
				Reporter.log("'" + checkboxName + "' checkBox / radioBox checked ");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static String getAttributeValue(WebDriver driver, By elementLocation, String attribute) {
		String expectedAttributeValue = "";
		try {
			WebElement searchElementLocation = driver.findElement(elementLocation);

			expectedAttributeValue = searchElementLocation.getAttribute(attribute);

		} catch (Throwable error) {
			Assert.assertFalse(false, "Timeout waiting for Request to complete.");
		}

		return expectedAttributeValue;
	}

	public static void typeInFieldByCharracter(WebDriver driver, WebElement element, String value)
			throws InterruptedException {
		String val = value;
		// WebElement element = driver.findElement(By.xpath(xp ath));
		element.clear();

		for (int i = 0; i < val.length(); i++) {

			Thread.sleep(100);

			char c = val.charAt(i);
			String s = new StringBuilder().append(c).toString();

			System.out.println("i =>> " + i + " s =>> " + s);
			Thread.sleep(200);
			element.sendKeys(s);
			Thread.sleep(200);
		}

		System.out.println("Done");
	}

	public static void ForciblyEnterValueIntoTextBox(WebDriver driver, WebElement element, String strValue)
			throws Throwable {
		try {
			Thread.sleep(100);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].value='" + strValue + "';", element);
			Thread.sleep(100);
		} catch (Exception ex) {
			throw new Exception("Couldn 't enter to the element");
		}
	}

	public static double getRoundOffNumber(double number) {
		// DecimalFormat dFormat = new DecimalFormat("#.###");
		BigDecimal bigDecimal = new BigDecimal(number);
		double roundOff = bigDecimal.setScale(2, RoundingMode.HALF_UP).doubleValue();
		// String roundOffNumber = dFormat.format(number);
		// double roundOff = Math.round(Double.valueOf(roundOffNumber) * 100.0)
		// / 100.0;
		return roundOff;

	}

	public static double getRoundOffNumberWithPrecision(double number) {
		// DecimalFormat dFormat = new DecimalFormat("#.###");
		BigDecimal bigDecimal = new BigDecimal(number);
		double roundOff = bigDecimal.setScale(3, RoundingMode.HALF_UP).doubleValue();
		String strSubstring = String.valueOf(roundOff).substring(String.valueOf(roundOff).indexOf('.') + 1);
		if (strSubstring.length() > 2) {
			String strRoundoffString = String.valueOf(roundOff);

			strRoundoffString = strRoundoffString.substring(strRoundoffString.indexOf('.') + 2);

			System.out.println("isEmpty--> " + strRoundoffString.isEmpty());
			if (strRoundoffString.isEmpty()) {
				strRoundoffString = "0";
			}

			if (Integer.parseInt(strRoundoffString) > 5) {
				roundOff = bigDecimal.setScale(2, RoundingMode.HALF_UP).doubleValue();
				roundOff = roundOff + 0.01;
			}
		}

		roundOff = bigDecimal.setScale(2, RoundingMode.HALF_UP).doubleValue();

		return roundOff;

	}

	public static void subTestCaseStatus(ArrayList<String> subTCList, ArrayList<Boolean> subTcStatusList) {
		Reporter.log("=======***========'SubTestCase Status Start'===============***=======");
		@SuppressWarnings({ "rawtypes", "unchecked" })
		Map<List<String>, List<Boolean>> map = new HashMap();
		map.put(subTCList, subTcStatusList);
		for (List<String> name : map.keySet()) {
			for (List<Boolean> status : map.values()) {
				for (int i = 0; i < name.size(); i++) {

					for (int j = i; j < status.size(); j++) {
						String testCaseName = name.get(i);
						Boolean testCaseStatus = status.get(j);

						Reporter.log((j + 1 + ")" + " SubTestCase=> " + testCaseName + " || SubTestCaseStatus=> "
								+ testCaseStatus));
						System.out.println((j + 1 + ")" + " SubTestCase=> " + testCaseName + " || SubTestCaseStatus=> "
								+ testCaseStatus));
						break;
					}
				}
			}
		}
		Reporter.log("=======***==========='SubTestCase Status End'================***=====");
	}

	public static void subTestCaseStatusPrint(ArrayList<String> subTCList) {
		Reporter.log("----------------------------------------------------------------------");
		Reporter.log(" ");
		Reporter.log("=======***========'SubTestCase Status Start'===============***========");

		for (int i = 0; i < subTCList.size(); i++) {
			String testCaseName = subTCList.get(i);
			String[] arr = testCaseName.split("=>");

			String StrRptLine = ("╠═  " + (i + 1) + ". " + " SubTestCase=> "
					+ testCaseName.replace(arr[arr.length - 1], arr[arr.length - 1].toUpperCase()));
			// π ╞ ╠ ╟ ═ ╚ ╔

			Reporter.log(StrRptLine);
			System.out.println(StrRptLine);
		}
		Reporter.log("=======***==========='SubTestCase Status End'================***=====");
		Reporter.log(" ");
		Reporter.log("----------------------------------------------------------------------");
	}

	public static WebElement rightArrow(String strXpath, String strRightArrowXpath) {
		WebElement element = null;
		scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + strRightArrowXpath));
		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath(strXpath + strRightArrowXpath))) {
			element = getInstance().getDriver().findElement(By.xpath(strXpath + strRightArrowXpath));
		} else {
			Reporter.log("Invalid Arrow");
		}
		return element;
	}

	public static WebElement leftArrow(String strXpath, String strLeftArrowXpath) {
		WebElement element = null;
		scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + strLeftArrowXpath));
		if (isElementPresentbyCount(getInstance().getDriver(), By.xpath(strLeftArrowXpath))) {
			element = getInstance().getDriver().findElement(By.xpath(strXpath + strLeftArrowXpath));
		} else {
			Reporter.log("Invalid Arrow");
		}
		return element;
	}

	public static void checkLeftRightNavigation(String strLeftRightNavigationGridXpath,
			String strLeftRightNavigationTileXpath, String strRightArrowXpath, String strLeftArrowXpath,
			String strPageName) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();
		ArrayList<Boolean> subTcStatusList = new ArrayList<Boolean>();
		SoftAssert objSA = new SoftAssert();

		int navigationGridItemCount = 0;
		boolean isLeftArrowVisible = false;
		boolean isRightArrowVisible = false;
		Thread.sleep(5000);
		waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + strLeftRightNavigationGridXpath, 10);
		scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strLeftRightNavigationGridXpath));
		// scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(strLeftRightNavigationGridXpath));

		boolean isLeftRightNavigationGridPresent = isElementPresent(getInstance().getDriver(),
				By.xpath(strLeftRightNavigationGridXpath));
		if (!isLeftRightNavigationGridPresent) {
			System.out.println(strPageName + "LeftRightNavigation Grid Not Present");
			Assert.assertTrue(isLeftRightNavigationGridPresent,
					strPageName + " LeftRightNavigation Grid Should Be Present");
		}
		Thread.sleep(2000);
		List<WebElement> navigationGridItemList = getInstance().getDriver()
				.findElements(By.xpath(strLeftRightNavigationGridXpath + strLeftRightNavigationTileXpath));
		navigationGridItemCount = navigationGridItemList.size();

		System.out.print("NavigationGrid Item Count => " + navigationGridItemCount);
		Reporter.log(" NavigationGrid Item Count=> " + navigationGridItemCount);
		isRightArrowVisible = waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strLeftRightNavigationGridXpath + strRightArrowXpath, 2);
		if (isRightArrowVisible) {
			if (navigationGridItemCount >= 3) {
				isRightArrowVisible = true;
				handling_CanadaOfferActivation_Frame_lowTimeNew();
				while (isRightArrowVisible) {
					Reporter.log("While Forward arrow navigation Right arrow available for click");
					Thread.sleep(1000);
					scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strLeftRightNavigationGridXpath + strRightArrowXpath));
					rightArrow(strLeftRightNavigationGridXpath, strRightArrowXpath).click();
					String strItemKeyXpath = strLeftRightNavigationGridXpath
							+ PropertyLoader.getInstance().getProperty("Home.LeftRightNavigationTile.ItemKey");
					List<WebElement> modelNumberList = getAllElements(getInstance().getDriver(),
							By.xpath(strItemKeyXpath));
					for (WebElement element : modelNumberList) {
						if (element.isDisplayed()) {
							Reporter.log("Carousel product model number ---> " + element.getText());
						}
					}
					boolean isRightArrowExist = isElementPresentbyCount(getInstance().getDriver(),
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
				leftArrow(strLeftRightNavigationGridXpath, strLeftArrowXpath).click();
				Thread.sleep(500);
				String strItemKeyXpath = strLeftRightNavigationGridXpath
						+ PropertyLoader.getInstance().getProperty("Home.LeftRightNavigationTile.ItemKey");
				List<WebElement> modelNumberList = getAllElements(getInstance().getDriver(),
						By.xpath(strItemKeyXpath));
				for (WebElement element : modelNumberList) {
					if (element.isDisplayed()) {
						Reporter.log("Carousel product model number ---> " + element.getText());
					}
				}
				boolean isLeftArrowExist = isElementPresentbyCount(getInstance().getDriver(),
						By.xpath(strLeftRightNavigationGridXpath + strLeftArrowXpath));

				if (isLeftArrowExist == false) {
					isLeftArrowVisible = false;
				}

			}

			Reporter.log("Click On One Item From LeftRightNavigationGrid/Carasouel");
			Thread.sleep(2000);
			navigationGridItemList = getInstance().getDriver()
					.findElements(By.xpath(strLeftRightNavigationGridXpath + strLeftRightNavigationTileXpath));
			String strItemNameAtNavigationTile = navigationGridItemList.get(1).getText();
			navigationGridItemList.get(1).click();
			String strPdpItemName = ProductDetailsPage.get_ItemNameElement().getText();
			boolean isItemNameSame = strItemNameAtNavigationTile.equals(strPdpItemName);

			objSA.assertEquals(strPdpItemName, strItemNameAtNavigationTile,
					"Compare's 'Product Name=> 'LeftRightNavigationTile'=> " + strItemNameAtNavigationTile
							+ "  'With PDP'=> " + strPdpItemName);
			subTCList.add("Carousle --> Clicking on product having name -->" + strPdpItemName
					+ " 'Product Detail's Page' Should Be Display => " + String.valueOf(isItemNameSame));
		}
		subTestCaseStatusPrint(subTCList);

		objSA.assertAll();

	}

	public static void click_ListBox(String QtyListBox) {
		methodeName = getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);
		hoverElement(getInstance().getDriver(), By.xpath(QtyListBox), methodeName);
		scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(QtyListBox));

		clickElement(getInstance().getDriver(), By.xpath((QtyListBox)), methodeName);
	}

	public static void waitTillElementClickable(WebDriver driver, By elementXpath, int maxTimeout) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxTimeout));

			wait.until(ExpectedConditions.elementToBeClickable((elementXpath)));
		} catch (Exception e) {
			System.out.println("Page not loaded/Element " + elementXpath + " not loaded within" + maxTimeout
					+ " Secounds for click");
			Reporter.log("Page not loaded/Element " + elementXpath + " not loaded within" + maxTimeout
					+ " Secounds for click");
		}

	}

	public static boolean pageLoadWaitTillElementAppears(WebDriver driver, By elementXpath, int maxTimeout) {
		boolean isElementPresent = true;
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxTimeout));
			wait.until(ExpectedConditions.visibilityOfElementLocated((elementXpath)));

		} catch (Exception e) {
			isElementPresent = false;
			System.out.println("Page not loaded/Element " + elementXpath + " not loaded/visible within" + maxTimeout
					+ " Secounds");
			Reporter.log("Page not loaded/Element " + elementXpath + " not loaded/visible within" + maxTimeout
					+ " Secounds");
		}
		return isElementPresent;
	}

	public static  void handling_CanadaOfferActivation_Frame_lowTimeNew() throws Throwable {
		System.out.println("Handling Offer popup if Exist... ");
		boolean isOfferWindowPopupVisible = false;
		boolean isOfferWindowCloseButtonVisible = false;
		waitTillElementClickable(getInstance().getDriver(),
				By.xpath("//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button"), 20);

		// if (ConstantMain.Is_CA_Locale) {

		isOfferWindowCloseButtonVisible = waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button", 5);
		// } else {
		// Thread.sleep(2000);
		// isOfferWindowCloseButtonVisible =
		// waitTillElementIsVisible(driver,
		// "xpath==//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button",
		// 5);
		// }

		System.out.println(" isOfferWindowPopupVisible=> " + isOfferWindowPopupVisible
				+ " isOfferWindowCloseButtonVisible=> " + isOfferWindowCloseButtonVisible);

		boolean isOfferWindowDisplayed = false;
		if (isOfferWindowCloseButtonVisible) {
			int cntWindow = 1;
			do {
				isOfferWindowDisplayed = getInstance().getDriver()
						.findElement(By.xpath(
								"//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button"))
						.isDisplayed();

				System.out.println("isOfferWindowDisplayed=> " + isOfferWindowDisplayed);

				if (isOfferWindowDisplayed) {

					Thread.sleep(500);

					System.out.println("Clicking at Close button... ");

					element = getInstance().getDriver().findElement(By.xpath(
							"//*[@class='ltkpopup-close-button']/button|//*[@id='ltkpopup-close-button']//button"));
					JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
					((JavascriptExecutor) getInstance().getDriver()).executeScript("arguments[0].click()", element);

					System.out.println("Clicked at Close button using JavaScript... ");

					isOfferWindowCloseButtonVisible = false;

					System.out.println("Counter=> " + cntWindow + " After delete isOfferWindowCloseButtonVisible=> "
							+ isOfferWindowCloseButtonVisible);

					cntWindow--;
				}
			} while (isOfferWindowCloseButtonVisible && cntWindow > 0);

			if (isOfferWindowCloseButtonVisible) {
				System.out.println("Offer window is not Handled by code");
			} else {
				System.out.println("Element Clicked");
				System.out.println("Offer window handled successfully 1 low ");
			}

		} else {
			System.out.println("Offer window is not available OR Code not get excuted ");

		}
	}

	public static ArrayList<Date> getDatesBetweenRange(String strStartDate, String strEndDate)
			throws NumberFormatException, ParseException {
		ArrayList<Date> dates = new ArrayList<Date>();
		List<String> dateList = new ArrayList<String>();

		DateFormat formatter;
		formatter = new SimpleDateFormat("MM/dd/yyyy");
		Date startDate = null;
		try {
			startDate = formatter.parse(strStartDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		Date endDate = null;
		try {
			endDate = formatter.parse(strEndDate);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		long interval = 24 * 1000 * 60 * 60;
		long endTime = endDate.getTime();
		long startTime = startDate.getTime();
		if (startTime <= endTime) {
			while (startTime <= endTime) {
				dates.add(new Date(startTime));
				startTime += interval;
			}
		} else {
			while (startTime >= endTime) {
				dates.add(new Date(endTime));
				endTime += interval;
			}
		}
		return dates;
	}

	public static boolean isBusinessUser() {
		boolean isBusinessUserflag = false;

		String pageSource = getInstance().getDriver().getPageSource();
		String contactKey = "";
		// contactKey = pageSource.substring(pageSource.indexOf("contact_key") +
		// 14, pageSource.indexOf("first_name") - 3);
		int first = pageSource.indexOf("contact_key") + 14;
		System.out.println("first contact key-->" + first);
		int secuond = pageSource.indexOf("first_name") - 3;

		System.out.println("secuond first name-->" + secuond);
		contactKey = pageSource.substring(
				pageSource.indexOf(PropertyLoader.getInstance().getProperty("account.ContactKeyStartIndexText"))
						+ Integer.valueOf(PropertyLoader.getInstance().getProperty("account.ContactKeyStartIndex")),
				pageSource.indexOf(PropertyLoader.getInstance().getProperty("account.ContactKeyEndIndexText"))
						- Integer.valueOf(PropertyLoader.getInstance().getProperty("account.ContactKeyEndIndex")));
		System.out.println("contactKey-> " + contactKey);

		if (String.valueOf(contactKey).equals(PropertyLoader.getInstance().getProperty("account.ContactKey"))) {
			System.out.println("Account is Individual consumer");

		} else {
			System.out.println("Business Account with contact key=> " + contactKey);
			Reporter.log("Business Account with contact key=> " + contactKey);
			isBusinessUserflag = true;
		}
		return isBusinessUserflag;
	}

	public static  void userSpecifiedScreenshot(WebDriver driver, String strFlag) throws Throwable {
		Utils.takeScreenshot(driver, "MDS_" +getCurrentDateTimeMMDDHHMMSS() + "_" + strFlag
				+ "_" + getPlaneRandomString(2));
	}

	public static double getDecimalFromFractional(String strString) {
		String numerator = "";
		String denominator = "";
		strString = getStringTrimmingSpaces(strString);
		String number = strString.substring(strString.indexOf(strString.charAt(0)),
				strString.indexOf(strString.charAt(1)) + 1);

		System.out.println(number);

		if (strString.contains("-")) {
			strString = strString.substring((strString.indexOf("-") + 1));

			strString = strString.replaceAll("[a-z]", "");

			numerator = strString.substring(strString.indexOf(strString.charAt(0)), strString.indexOf("-") + 2);
			denominator = strString.substring(strString.indexOf("/") + 1).trim();
			System.out.println(Double.parseDouble(numerator));
			System.out.println(Double.parseDouble(denominator));
			BigDecimal bigDecimal = new BigDecimal(Double.parseDouble(numerator) / Double.parseDouble(denominator));
			double roundOff = Double.valueOf(bigDecimal.setScale(2, RoundingMode.HALF_UP).toString());
			System.out.println(Double.valueOf(number) + roundOff);

			return Double.valueOf(number) + roundOff;
		} else {

			return Double.valueOf(number);
		}
	}

	public static String getDecimalFromFraction(String strString) {

		String numerator = "";
		String denominator = "";
		String strnewString = "";
		strString = getStringTrimmingSpaces(strString);

		String number = strString.replaceAll("[A-Z,a-z,³,²,-,/]", "").trim();

		System.out.println(number);

		if (strString.contains("-") || strString.contains("/")) {
			if (strString.contains("-")) {

				number = strString.substring(strString.indexOf(strString.charAt(0)), strString.indexOf("-"));

				System.out.println(number);
			}

			strnewString = strString.substring((strString.indexOf("-") + 1));

			strnewString = strnewString.replaceAll("[a-z]", "");

			numerator = strnewString.substring(strnewString.indexOf(strnewString.charAt(0)), strnewString.indexOf("/"));

			denominator = strnewString.substring(strnewString.indexOf("/") + 1).trim();

			BigDecimal bigDecimal = new BigDecimal(Double.parseDouble(numerator) / Double.parseDouble(denominator));
			double roundOff = Double.valueOf(bigDecimal.setScale(2, RoundingMode.HALF_UP).toString());
			if (strString.contains("-") && strString.contains("/")) {
				System.out.println(Double.valueOf(number) + roundOff);

				return String.valueOf((Double.valueOf(number) + roundOff));
			} else {
				System.out.println(Double.valueOf(roundOff));

				return String.valueOf(roundOff);
			}
		} else {
			return number;
		}
	}

	public static boolean isCheckboxChecked(WebDriver driver, By elementLocation) {
		boolean isCheckboxChecked = false;
		try {
			isCheckboxChecked = driver.findElement(elementLocation).isSelected();

		} catch (Exception e) {
			System.out.println("Element not found");
		}

		return isCheckboxChecked;
	}

	public static boolean  isCheckboxChecked(WebDriver driver, WebElement element) {
		boolean isCheckboxChecked = false;
		try {
			isCheckboxChecked = element.isSelected();

		} catch (Exception e) {
			System.out.println("Element not found");
		}

		return isCheckboxChecked;
	}

	public static boolean isElementDisplayed(WebDriver driver, WebElement element) {
		boolean isElementDisplayed = false;
		try {
			isElementDisplayed = element.isDisplayed();

			// if (deviceNotFound != null) {
			// flag = true;
			// }
		} catch (NoSuchElementException e) {
			isElementDisplayed = false;
		}
		return isElementDisplayed;
	}

	public static void addSingleItemAndNavigateToCheckoutPage() throws Throwable {
		String itemKeyList = getInputDataString();
		SearchResultAction.multipleItemsAddToCart_V1(itemKeyList, 1, 1);
		ViewCartPage.click_ViewShoppingCartCheckOutButton();

	}

	public static void completeSignInAndClearCart(boolean isTcContainsLoggedInUser, boolean isNeedEmptyCart,
			String Username, String Password) throws Throwable {

		if (isTcContainsLoggedInUser) {
			// CommonMethods.handleFeedBackSurveyPopup_New();
			// CommonMethods.handling_OfferActivation_Frame_lowTimeNew();
			Reporter.log("Browser Lanuch & Complete Sign In to Site...");
			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			waitForPageLoaded(getInstance().getDriver());

			LoginGecWebAction.enterUserCredentialsAndSignIn(Username, Password);

			// Reporter.log("Executed 'Log In' with Username => " + Username +
			// "/ Passwrod => " + Password);
		}
		if (isTcContainsLoggedInUser && isNeedEmptyCart) {
			ViewCartAction.deleteAllItemsInShoppingCart();
		}

	}

	public static boolean isStringContainsNumber(String strString) throws Throwable {
		return strString.matches(".*\\d.*");

	}

	public static String getZipOrPostalCodeFromState(String strStateShortName) {
		String strZipcodeList = "";
		switch (strStateShortName) {
		case "FL":

			strZipcodeList = PropertyLoader.getInstance().getProperty("FLStatePostalCodeList");

			break;

		case "QC":

			strZipcodeList = PropertyLoader.getInstance().getProperty("QCStatePostalCodeList");

			break;
		case "BC":

			strZipcodeList = PropertyLoader.getInstance().getProperty("BCStatePostalCodeList");

			break;
		case "MB":

			strZipcodeList = PropertyLoader.getInstance().getProperty("MBStatePostalCodeList");

			break;

		case "WA":

			strZipcodeList = PropertyLoader.getInstance().getProperty("WAStatePostalCodeList");

			break;

		case "VT":

			strZipcodeList = PropertyLoader.getInstance().getProperty("VTStatePostalCodeList");

			break;

		}

		return strZipcodeList;
	}

	public static boolean verifyDownloadedFileAtLocation(String strFileName, String strFileType)
			throws InterruptedException {

		boolean flagDownloadedFileFound = false;

		String strDownloadFilePath = "c:\\";

		// Get the user's home directory
		String userHome = System.getProperty("user.home");

		// Set the download directory path dynamically
		strDownloadFilePath = userHome + File.separator + "Downloads";

		// Verify the file in the download directory
		File folder = new File(strDownloadFilePath);
		// File[] listOfFiles = folder.listFiles();

		File[] listOfFiles = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(strFileType));

		System.out.println("All file accessed");

		// Adjust the pattern as needed
		if (listOfFiles == null || listOfFiles.length == 0) {
			System.out.println("No files found in the download directory.");
			flagDownloadedFileFound = false;
		}

		// Sort files by last modified date
		Arrays.sort(listOfFiles, Comparator.comparingLong(File::lastModified).reversed());

		// The most recently downloaded file
		File mostRecentFile = listOfFiles[0];

		System.out.println("Most recently downloaded file: " + mostRecentFile.getName());

		boolean found = false;
		File f = null;

		System.out.println(
				"Comparing most recent file " + mostRecentFile.getName() + " with Expected file: " + strFileName);

		if (mostRecentFile.isFile() && mostRecentFile.getName().toLowerCase().contains(strFileName.toLowerCase())) {
			flagDownloadedFileFound = true;
			f = mostRecentFile;
		}

		if (flagDownloadedFileFound) {
			Reporter.log("File downloaded  : " + f.getName() + "  Found at download folder");
			System.out.println("File downloaded  : " + f.getName() + "  Found at download folder");
		} else {
			System.out.println("File not found in the download directory.");

			Assert.assertTrue(flagDownloadedFileFound,
					"File downloaded : " + f.getName() + "  Found at download folder");
		}

		return flagDownloadedFileFound;
	}

	public static boolean verifyDownloadedFileAtLocation(ArrayList<String> list, String strFileType)
			throws InterruptedException {

		// boolean flagDownloadedFileFoundLi = false;
		ArrayList<Boolean> fileFoundFalgList = new ArrayList<Boolean>();
		String strDownloadFilePath = "c:\\";

		// Get the user's home directory
		String userHome = System.getProperty("user.home");

		// Set the download directory path dynamically
		strDownloadFilePath = userHome + File.separator + "Downloads";

		// Verify the file in the download directory
		File folder = new File(strDownloadFilePath);
		// File[] listOfFiles = folder.listFiles();

		File[] listOfFiles = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(strFileType));

		System.out.println("All file accessed");

		// Adjust the pattern as needed
		if (listOfFiles == null || listOfFiles.length == 0) {
			System.out.println("No files found in the download directory.");
			// flagDownloadedFileFound = false;
		}

		// Sort files by last modified date
		Arrays.sort(listOfFiles, Comparator.comparingLong(File::lastModified).reversed());

		// The most recently downloaded file
		File mostRecentFile = listOfFiles[0];

		System.out.println("Most recently downloaded file: " + mostRecentFile.getName());

		boolean found = false;
		File f = null;

		int listCount = list.size();
		for (int i = 1; i <= listCount; i++) {

			String strFileName = list.get(i - 1);
			System.out.println(
					"Comparing most recent file " + mostRecentFile.getName() + " with Expected file: " + strFileName);

			boolean isFilePresent = mostRecentFile.getName().toLowerCase().contains(strFileName.toLowerCase());
			fileFoundFalgList.add(isFilePresent);
			if (mostRecentFile.isFile() && isFilePresent) {
				// flagDownloadedFileFound = true;
				f = mostRecentFile;
			}
		}

		// if (flagDownloadedFileFound) {
		//
		// } else {
		System.out.println("File not found in the download directory.");

		Assert.assertFalse(fileFoundFalgList.contains(false),
				"File downloaded : " + f.getName() + "  not Found at download folder");
		Reporter.log("File downloaded  : " + f.getName() + "  Found at download folder");
		System.out.println("File downloaded  : " + f.getName() + "  Found at download folder");
		// }

		return fileFoundFalgList.contains(false);
	}

	public static double getDiscountedAmount(double strTotalAmount, double strPercentageDiscount) throws Throwable {
		double strDiscountedAmount = strTotalAmount * (strPercentageDiscount / 100);

		return getRoundOffNumberWithPrecision(strDiscountedAmount);
	}

	public ArrayList<String> TimeStampListFromCurrentEtTime(int requiredMinutes) {
		int maxSecounds = 59;
		int minSecounds = 0;
		ArrayList<String> timeList = new ArrayList<String>();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		// ZoneId istZoneId = ZoneId.of("Asia/Kolkata");
		ZoneId istZoneId = ZoneId.of("America/New_York");
		// ZoneId etZoneId = ZoneId.of("America/New_York");
		ZoneId etZoneId = ZoneId.of("Europe/Amsterdam");

		// Get current time in IST

		ZonedDateTime nowInIst = ZonedDateTime.now(istZoneId);
		// Convert IST to ET
		ZonedDateTime nowInEt = nowInIst.withZoneSameInstant(etZoneId);
		System.out.println("Current New york time ---> " + nowInIst.format(formatter));
		System.out.println("Current ET time ---> " + nowInEt.format(formatter));
		for (int i = minSecounds; i <= maxSecounds; i++) {
			timeList.add(String.valueOf(nowInEt.minusMinutes(1).withSecond(i).format(formatter)));
		}
		for (int i = 0; i <= requiredMinutes; i++) {
			// if (i == 0) {
			// minSecounds = nowInEt.getSecond();
			// }
			for (int j = minSecounds; j <= maxSecounds; j++) {

				timeList.add(String.valueOf(nowInEt.plusMinutes(i).withSecond(j).format(formatter)));

			}
			minSecounds = 0;

		}

		return timeList;
	}

	public static ArrayList<String> TimeStampListFromCurrentISTime(int requiredMinutes) {
		int maxMinutes = requiredMinutes;
		int minMinutes = 0;
		ArrayList<String> timeList = new ArrayList<String>();
		// DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd
		// HH:mm:ss");

		// DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy
		// hh:mm a");
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy h:mm a");
		ZoneId istZoneId = ZoneId.of("Asia/Kolkata");
		// ZoneId istZoneId = ZoneId.of("America/New_York");
		// ZoneId etZoneId = ZoneId.of("America/New_York");
		ZoneId etZoneId = ZoneId.of("Europe/Amsterdam");

		// Get current time in IST

		ZonedDateTime nowInIst = ZonedDateTime.now(istZoneId);

		System.out.println("Current India time ---> " + nowInIst.format(formatter));
		// Convert IST to ET
		// ZonedDateTime nowInEt = nowInIst.withZoneSameInstant(etZoneId);
		// System.out.println("Current ET time ---> " +
		// nowInEt.format(formatter));
		timeList.add(String.valueOf(nowInIst.minusMinutes(1).format(formatter)));
		for (int i = minMinutes; i <= maxMinutes; i++) {
			timeList.add(String.valueOf(nowInIst.plusMinutes(i).format(formatter)));
		}

		return timeList;
	}

	public ZonedDateTime TimeConverter() {
		// Define the IST and ET time zones
		ZoneId istZoneId = ZoneId.of("Asia/Kolkata");
		ZoneId etZoneId = ZoneId.of("America/New_York");

		// Get current time in IST
		ZonedDateTime nowInIst = ZonedDateTime.now(istZoneId);

		// Convert IST to ET
		ZonedDateTime nowInEt = nowInIst.withZoneSameInstant(etZoneId);
		// Next 1o minutes
		ZonedDateTime afterTenMinutesTime = nowInEt.plusMinutes(10);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		System.out.println("Current IST time ---> " + nowInIst.format(formatter));

		System.out.println("Current ET time ---> " + nowInEt.format(formatter));

		System.out.println("After 10 min time ---> " + afterTenMinutesTime.format(formatter));
		return nowInEt;
	}

	public static int updateProductQty(boolean isBulkQtyItemQtyUpdate, int minQtyForBulkOrder, String strQtyListBoxName,
			String strQtyTextFieldXpath, String strQtyListBoxOptionsXpath) {
		int randomIndex = 0;
		int randomQty = 0;
		List<WebElement> qty = getAllElements(getInstance().getDriver(), By.xpath(strQtyListBoxOptionsXpath));

		int qtyCount = qty.size();
		if (isBulkQtyItemQtyUpdate) {
			randomIndex = getRandomInt((minQtyForBulkOrder - 1), (qtyCount - 1));
		} else {
			randomIndex = getRandomInt(1, (qtyCount - 1));
		}

		scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strQtyListBoxOptionsXpath + "[" + randomIndex + "]"));

		WebElement strRandomListBoxQtyIndex = qty.get(randomIndex);

		String strRandomListBoxQty = strRandomListBoxQtyIndex.getText();
		if (strRandomListBoxQty.contains("+")) {
			randomIndex = Integer.valueOf(strRandomListBoxQty.replaceAll("[^0-9]", ""));
			strRandomListBoxQtyIndex.click();

			randomQty = getRandomInt(randomIndex, 200);

			// String strXpath =
			// PropertyLoader.getInstance().getProperty("Plp.ListView.QtyTf");
			WebElement QtytfElement = getElement(getInstance().getDriver(), By.xpath(strQtyTextFieldXpath),
					"QtyTf");
			QtytfElement.sendKeys(Keys.BACK_SPACE);
			QtytfElement.sendKeys(Keys.BACK_SPACE);
			QtytfElement.sendKeys(String.valueOf(randomQty));
			System.out.println("Selected random Index--> " + randomIndex);
			System.out.println("Selected random Qty--> " + randomQty);
			Reporter.log("Selected Qty--> " + randomQty);

		} else {

			randomQty = Integer.valueOf(strRandomListBoxQty);
			System.out.println("Selected random Index--> " + randomIndex);
			System.out.println("Selected random Qty--> " + randomQty);
			Reporter.log("Selected Qty--> " + randomQty);
			(strRandomListBoxQtyIndex).click();

		}

		return randomQty;
	}

	public static void handlingJavascriptPrintWindow() throws InterruptedException {
		try {
			System.out.println("<-----------------Check 1 --------------->");
			JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
			js.executeScript("setTimeout(function() { window.print(); }, 60000);");
			System.out.println("<-----------------Check 2 --------------->");
			Thread.sleep(4000);
			getInstance().getDriver().switchTo().window(getInstance().getDriver().getWindowHandles().stream()
					.filter(handle -> !handle.equals(getInstance().getDriver().getWindowHandle())).findAny().get());
			System.out.println("<-----------------Check 3 --------------->");
			Thread.sleep(4000);

			Reporter.log("Print preview ---> click 'cancel' button");
			System.out.println("Print preview ---> click 'cancel' button");
			js.executeScript(
					"document.querySelector('body>print-preview-app').shadowRoot.querySelector('#sidebar').shadowRoot.querySelector('print-preview-button-strip').shadowRoot.querySelector('cr-button.cancel-button').click();");
		} catch (Exception e) {
			System.out.println("Print window takes time to displayed ..");
			Assert.fail(e.getMessage());
		}

	}

	public static boolean waitTillElementIsVisibleByFluentWait(WebDriver driver, String strElement, int maxTime,
			int secPoollingPeriod) {
		boolean isElementLoad = true;
		try {
			FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(maxTime))
					.pollingEvery(Duration.ofSeconds(secPoollingPeriod)).ignoring(NoSuchElementException.class)
					.ignoring(StaleElementReferenceException.class).ignoring(TimeoutException.class)
					.withMessage("Element not loaded");
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(strElement)));
			// wait.until(fdriver -> fdriver.findElement(By.xpath(strElement)));
		} catch (Exception e) {
			isElementLoad = false;
			System.out.println("Element not loaded within " + maxTime + " sec time");
		}
		return isElementLoad;
	}

	public static boolean verifyDownloadedFileAtLocation_New(String strFileName, String strFileType, int maxTime,
			int secPoollingPeriod) throws InterruptedException {

		boolean flagDownloadedFileFound = false;
		try {
			String strDownloadFilePath = "c:\\";

			// Get the user's home directory
			String userHome = System.getProperty("user.home");

			// Set the download directory path dynamically
			strDownloadFilePath = userHome + File.separator + "Downloads";
			System.out.println("strDownloadFilePath ---> " + strDownloadFilePath);
			System.out.println("<----- check 1 ------>");
			// Verify the file in the download directory
			File folder = new File(strDownloadFilePath);
			// File[] listOfFiles = folder.listFiles();
			try {
				FluentWait<File> wait = new FluentWait<File>(folder).withTimeout(Duration.ofSeconds(maxTime))
						.pollingEvery(Duration.ofSeconds(secPoollingPeriod)).ignoring(Exception.class)
						.withMessage("file is not completely downloaded");

				boolean isFileDownloaded = wait.until(f -> f.exists() && f.canRead());
				if (isFileDownloaded) {
					System.out.println(" file is completely downloaded");
				}

			} catch (Exception e) {
				System.out.println(" file is not completely downloaded");
			}
			Thread.sleep(5000);
			System.out.println("<----- check 2 ------>");
			File[] listOfFiles = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(strFileType));

			System.out.println("All file accessed");
			System.out.println("listOfFiles ---> " + listOfFiles);
			// Adjust the pattern as needed
			if (listOfFiles == null || listOfFiles.length == 0) {
				System.out.println("No files found in the download directory.");
				flagDownloadedFileFound = false;
			}
			System.out.println("<----- check 3 ------>");
			// Sort files by last modified date
			Arrays.sort(listOfFiles, Comparator.comparingLong(File::lastModified).reversed());

			// The most recently downloaded file
			File mostRecentFile = listOfFiles[0];

			System.out.println("Most recently downloaded file: " + mostRecentFile.getName());

			boolean found = false;
			File f = null;

			System.out.println(
					"Comparing most recent file " + mostRecentFile.getName() + " with Expected file: " + strFileName);

			if (mostRecentFile.isFile() && mostRecentFile.getName().toLowerCase().contains(strFileName.toLowerCase())) {
				flagDownloadedFileFound = true;
				f = mostRecentFile;
			}
			System.out.println("<----- check 4 ------>");
			if (flagDownloadedFileFound) {
				Reporter.log("File downloaded : " + f.getName() + " Found at download folder");
				System.out.println("File downloaded : " + f.getName() + " Found at download folder");
			} else {
				System.out.println("File not found in the download directory.");

				Assert.assertTrue(flagDownloadedFileFound,
						"File downloaded : " + f.getName() + " Found at download folder");
			}
		} catch (Exception e) {
			System.out.println(
					"No files found in the download directory. or file not download completely..." + e.getMessage());
			if (!ConstantMain.IS_JENKIN) {
				Assert.fail("Failure cause :- " + e.getMessage());
			}
		}
		return flagDownloadedFileFound;
	}

	public static boolean verifyDownloadedFileAtLocation_New(ArrayList<String> list, String strFileType, int maxTime,
			int secPoollingPeriod) throws InterruptedException {

		// boolean flagDownloadedFileFoundLi = false;
		ArrayList<Boolean> fileFoundFalgList = new ArrayList<Boolean>();

		try {
			String strDownloadFilePath = "c:\\";

			// Get the user's home directory
			String userHome = System.getProperty("user.home");

			// Set the download directory path dynamically
			strDownloadFilePath = userHome + File.separator + "Downloads";
			System.out.println("strDownloadFilePath ------>" + strDownloadFilePath);
			// Verify the file in the download directory
			File folder = new File(strDownloadFilePath);
			// File[] listOfFiles = folder.listFiles();
			System.out.println("<----- check 1 ------>");
			try {
				FluentWait<File> wait = new FluentWait<File>(folder).withTimeout(Duration.ofSeconds(maxTime))
						.pollingEvery(Duration.ofSeconds(secPoollingPeriod)).ignoring(Exception.class)
						.withMessage("file is not completely downloaded");

				boolean isFileDownloaded = wait.until(f -> f.exists() && f.canRead());
				if (isFileDownloaded) {
					System.out.println(" file is completely downloaded");
				}

			} catch (Exception e) {
				System.out.println(" file is not completely downloaded");
			}
			System.out.println("<----- check 2 ------>");
			Thread.sleep(5000);
			File[] listOfFiles = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(strFileType));

			System.out.println("All file accessed");
			System.out.println("listOfFiles --> " + listOfFiles);
			// Adjust the pattern as needed
			if (listOfFiles == null || listOfFiles.length == 0) {
				System.out.println("No files found in the download directory.");
				// flagDownloadedFileFound = false;
			}
			System.out.println("<----- check 3 ------>");
			// Sort files by last modified date
			Arrays.sort(listOfFiles, Comparator.comparingLong(File::lastModified).reversed());

			// The most recently downloaded file
			File mostRecentFile = listOfFiles[0];

			System.out.println("Most recently downloaded file: " + mostRecentFile.getName());
			System.out.println("<----- check 4 ------>");
			boolean found = false;
			File f = null;

			int listCount = list.size();
			for (int i = 1; i <= listCount; i++) {

				String strFileName = list.get(i - 1);
				System.out.println("Comparing most recent file " + mostRecentFile.getName() + " with Expected file: "
						+ strFileName);

				boolean isFilePresent = mostRecentFile.getName().toLowerCase().contains(strFileName.toLowerCase());
				fileFoundFalgList.add(isFilePresent);
				if (mostRecentFile.isFile() && isFilePresent) {
					// flagDownloadedFileFound = true;
					f = mostRecentFile;
				}
			}
			System.out.println("<----- check 5 ------>");

			Assert.assertFalse(fileFoundFalgList.contains(false),
					"File downloaded : " + f.getName() + "  not Found at download folder");
			Reporter.log("File downloaded  : " + f.getName() + "  Found at download folder");
			System.out.println("File downloaded  : " + f.getName() + "  Found at download folder");
		} catch (Exception e) {
			System.out.println(
					"No files found in the download directory. or file not download completely..." + e.getMessage());
			if (!ConstantMain.IS_JENKIN) {
				Assert.fail("Failure cause :- " + e.getMessage());
			}

		}

		return fileFoundFalgList.contains(false);
	}

	// function to capitalize the first letter of each word
	public String capitalizeFirstLetterOfEachWord(String input) {
		// split the input string into an array of words
		String[] words = input.split("\\s");

		// StringBuilder to store the result
		StringBuilder result = new StringBuilder();

		// iterate through each word
		for (String word : words) {
			// capitalize the first letter, append the rest of the word, and add
			// a space
			result.append(Character.toTitleCase(word.charAt(0))).append(word.substring(1)).append(" ");
		}

		// convert StringBuilder to String and trim leading/trailing spaces
		return result.toString().trim();
	}

}

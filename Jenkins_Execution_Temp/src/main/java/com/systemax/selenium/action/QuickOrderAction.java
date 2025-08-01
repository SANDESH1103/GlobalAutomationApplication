package com.systemax.selenium.action;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

/**
 * @author Parag Sanyasi
 * To Demonstrate and test add GEC Web - Quick Order Page
 */

/*#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
 *///package ${groupId}.pages;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantCreateAccounts;
import com.systemax.selenium.constants.ConstantLoginAtCheckout;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantQuickOrderExcel;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.QuickOrderPage;
import com.systemax.selenium.page.ViewCartPage;

import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.ReadExcelTestData;

import com.systemax.selenium.utility.WebDrFactory;

import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;

public class QuickOrderAction extends BaseClass {

	/** The methodeName. */
	// private static String methodeName = "";
	
	// ReadExcelTestData
	static String projectPath = System.getProperty("user.dir");
	String filepath = projectPath + "\\src\\test\\resources\\testdata\\GECWeb2.0_TestData.xlsm";

	// String filepath =
	// projectPath+"\\src\\test\\resources\\testdata\\GECWeb2.0_TestData.xls";
	// String sheetname = "QuickOrder";
	static String valuefromExcel[][];

	private final static String QUICKORDERFooter_ID = "quick_order";
	private final static String QUICKORDERHeader_LinkText = "Quick Order";

	ArrayList<String> itemKeyQuickOrderStringList = new ArrayList<String>();
	ArrayList<String> itemKeyCartStringList = new ArrayList<String>();
	static int totalQuickOrderQuantity = 0;
	int totalViewCartQuantity = 0;

	/** The logger. */
	private static final Logger log = LogManager.getLogger(QuickOrderAction.class);

	/*
	 * private final String H1_TAG = "h1";
	 * 
	 * @FindBy(how = How.TAG_NAME, using = H1_TAG)
	 * 
	 * @CacheLookup private WebElement h1Element;
	 */

	// verify footer quick order
	@FindBy(how = How.ID, using = QUICKORDERFooter_ID)
	@CacheLookup
	private static WebElement quickorderfooterElement;

	@FindAll({ @FindBy(how = How.XPATH, using = ".//*[@class='account'] //*[@class='iconText']"),
			@FindBy(how = How.NAME, using = "password")

	})
	private static List<WebElement> eithercriterion;

	// verify header quick order
	@FindBy(how = How.PARTIAL_LINK_TEXT, using = QUICKORDERHeader_LinkText)
	@CacheLookup
	private static WebElement quickorderheaderElement;

	/*
	 * public QuickOrderPage(WebDriver webDriver) { super(webDriver); }
	 */

	/*
	 * public  static String getH1() { return h1Element.getText(); }
	 */

	public  static String getQuickOrderFooter() {
		System.out.println("U1");
		System.out.println("Using @FindAll, we found " + eithercriterion.size() + " element(s)");
		System.out.println("U2");
		Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderfooter"));
		return quickorderfooterElement.getText();
	}

	public  static String getQuickOrderHeader() {
		Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderheader"));
		return quickorderheaderElement.getText();
	}

	// verify Quick Order from header - Verify that quick order showing error
	// popup message for blank item key
	public  static String verifyFooterQuickOrderBlankItemValidation() throws Exception {
		String popupMessage = null;
		try {
			if (CommonMethods.isElementPresent(getInstance().getDriver(), By.id("quick_order"))) {
				/*
				 * Here we are not entering any item in Quick Order form. We are
				 * verifying for blank value validation
				 */

				// before adding item to cart, clear all cookies
				// Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.removeallitemfromcart"));
				// CommonMethods.clearCookies(driver);

				// Click on Add Item to Cart button
				Reporter.log(
						PropertyLoader.getInstance().getProperty("order.quickorder.clickfooterquickorderaddtocart"));
				getInstance().getDriver().findElement(By.className("popUpWindowLink")).click();

				// Wait for Quick Order popup form visible
				// (new WebDriverWait(driver, 30))
				// .until(ExpectedConditions.visibilityOfElementLocated(By.id("quickOrderDiv")));

				// get text from popup
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.getandverifypopupmessagetext"));
				popupMessage = getInstance().getDriver()
						.findElement(By.xpath(".//*[@id='quickOrderDiv']//div[@class='leftCol']/p")).getText();
				System.out.println(popupMessage);
				// Assert.assertEquals(popupMessage,
				// QUICKORDERFooter_ValidationMessage);

				// close popup message
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.closepopupmessagebox"));
				// driver.findElement(By.xpath(".//*[@id='bb_pop']//a[@class='closeBtn']")).click();
				getInstance().getDriver().findElement(By.xpath(".//*[@id='quickOrderDiv']//div[@class='closeBtn']/a")).click();

			} else {
				Reporter.log("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderfootererror"));
				log.error("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickordererror"));
				Assert.fail();
			}
		} catch (Exception e) {
			//logErrorToReporter();
			log.error("Error on verifyFooterQuickOrderBlankItemValidation()");
			Assert.fail();
		}
		return popupMessage;
	}

	// verify Quick Order from header - Verify that quick order showing error
	// popup message for blank item key
	public  static String verifyHeaderQuickOrderBlankItemValidation() throws Exception {
		String popupMessage = null;
		try {
			if (CommonMethods.isElementPresent(getInstance().getDriver(), By.linkText("Quick Order"))) {
				// before adding item to cart, clear all cookies
				// Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.removeallitemfromcart"));
				// CommonMethods.clearCookies(driver);

				// click on link Quick View
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.clickheaderquickorderlink"));
				getInstance().getDriver().findElement(By.linkText("Quick Order")).click();

				// Wait for Quick Order popup form visible
				// (new WebDriverWait(driver,
				// 30)).until(ExpectedConditions.visibilityOfElementLocated(
				// By.xpath(".//*[@id='quick_order']/div[@class='quickOrderBtn']/input")));

				/*
				 * Here we are not entering any item in Quick Order form. We are
				 * verifying for blank value validation
				 */

				// Click on Add Item to Cart button
				Reporter.log(
						PropertyLoader.getInstance().getProperty("order.quickorder.clickheaderquickorderaddtocart"));
				getInstance().getDriver().findElement(By.xpath(".//*[@id='quick_order']//input[@value='ADD ITEMS TO CART']"))
						.click();

				// Wait for Quick Order popup form visible
				// (new WebDriverWait(driver, 30))
				// .until(ExpectedConditions.visibilityOfElementLocated(By.id("bb_pop")));

				// get text from popup
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.getandverifypopupmessagetext"));
				popupMessage = getInstance().getDriver()
						.findElement(By.xpath(".//*[@id='bb_pop']//div[@class='contents msg']/p")).getText();
				// System.out.println(popupMessage);
				// Assert.assertEquals(popupMessage, "Please enter at least one
				// item.", "The popup message has not appeared");

				// close popup message
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.closepopupmessagebox"));
				// driver.findElement(By.xpath(".//*[@id='bb_pop']//a[@class='closeBtn']")).click();
				getInstance().getDriver().findElement(By.xpath("//div[@id='bb_pop']//div[@class='closeBtn']/a")).click();

				// close quick order popup form
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.closequickorderform"));
				getInstance().getDriver().findElement(By.xpath(".//*[@id='quickOrderDiv']//div[@class='closeBtn']/a")).click();
			} else {
				Reporter.log("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderfootererror"));
				log.error("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickordererror"));
				Assert.fail();
			}
		} catch (Exception e) {
			//logErrorToReporter();
			log.error("Error on verifyFooterQuickOrderBlankItemValidation()");
			Assert.fail();
		}
		return popupMessage;
	}

	// verify Quick Order from footer - Entered item and quantity will add to
	// cart and user will redirect to view cart page
	public static Map<String, Object> footerQuickOrderAddToCart(String totalQuickOrderQuantityString,
			List<String> itemKeyQuickOrderStringList, String filepath, String sheetname) throws Exception {
		totalQuickOrderQuantity = 0;
		Map<String, Object> testObjects = new HashMap<String, Object>();
		try {
			Thread.sleep(1000);
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			// click on view cart link and navigate to cart
			getInstance().getDriver().findElement(By.xpath("(//a[@href='/viewCart'])[1]")).click();
			// if cart have any items it will empty the cart before adding item
			// to cart, clear all cookies
			if (!CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(".//*[@id='shopcart']//div[@class='emptyText']"))) {
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.deletecookieforemptycart"));
			CommonMethods.clearCookies(getInstance().getDriver());
				// CommonMethodsFunctional.emptyCart(driver);
				//
				// (new WebDriverWait(driver,
				// 30)).until(ExpectedConditions
				// .visibilityOfElementLocated(By.xpath(".//*[@id='shopcart']//div[@class='emptyText']")));
				//
				// (new WebDriverWait(driver, 30))
				// .until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='emptyCart']")));

			}
			if (CommonMethods.isElementPresent(getInstance().getDriver(), By.id("quick_order"))) {
				try {
					// click on link Quick View
					Reporter.log(
							PropertyLoader.getInstance().getProperty("order.quickorder.clickheaderquickorderlink"));
					getInstance().getDriver().findElement(By.linkText("Quick Order")).click();

					// Wait for Quick Order popup form visible
					// (new WebDriverWait(driver,
					// 30)).until(ExpectedConditions.visibilityOfElementLocated(
					// By.xpath(".//*[@id='quick_order']/div[@class='quickOrderBtn']/input")));

					System.out.println("Filepath >>>>>>>>>>>>>>" + projectPath + filepath);
					System.out.println(sheetname);
					// Start reading test data from excel file
					ReadExcelTestData testdata = new ReadExcelTestData(projectPath + filepath, sheetname);
					valuefromExcel = testdata.getDatafromXL2(projectPath + filepath, sheetname);

					boolean exitvar = false;
					File inputWorkbook = new File(projectPath + filepath);
					Workbook w = null;
					w = Workbook.getWorkbook(inputWorkbook);
					Sheet sheet = w.getSheet(sheetname);
					int rowCount = sheet.getRows();

					// Create list of element for quantity field
					List<WebElement> elementsQuantity = getInstance().getDriver()
							.findElements(By.xpath(".//*[contains(@id,'quickOrderHeader_qty')]"));

					// Create list of element for Item # field
					List<WebElement> elementsItemNumber = getInstance().getDriver()
							.findElements(By.xpath(".//*[contains(@id,'quickOrderHeader_item')]"));

					int y = 1;

					for (int fieldCounter = 0; fieldCounter < elementsQuantity.size(); fieldCounter++) {
						while (y < rowCount) {
							Cell cell = sheet.getCell(0, y);
							if (cell.getContents().equalsIgnoreCase("END")) {
								exitvar = true;
								break;
							}
							if (exitvar) {
								break;
							}

							// Input item number
							Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.inputitemnumber")
									+ " : " + valuefromExcel[0][y]);
							elementsItemNumber.get(fieldCounter).clear();
							elementsItemNumber.get(fieldCounter).sendKeys(valuefromExcel[0][y]);
							// Input quantity
							Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.inputitemquantity")
									+ " : " + valuefromExcel[1][y]);
							elementsQuantity.get(fieldCounter).clear();
							elementsQuantity.get(fieldCounter).sendKeys(valuefromExcel[1][y]);

							// create list of item going to add to cart from
							// Quick Order form
							System.out.println(valuefromExcel[0][y]);
							itemKeyQuickOrderStringList.add(fieldCounter, valuefromExcel[0][y]);

							// Add number of items to int data
							totalQuickOrderQuantity = totalQuickOrderQuantity + Integer.parseInt(valuefromExcel[1][y]);

							y++;
							break;
						}

					}
					System.out.println("-------------------------");
					/*
					 * //Click on Add Item to Cart button
					 * //.//*[@id='quick_order']/input[contains(@class,
					 * 'addcart')]
					 * Reporter.log(PropertyLoader.getInstance().getProperty(
					 * "order.quickorder.clickfooterquickorderaddtocart"));
					 * driver.findElement(By.xpath(
					 * ".//*[@id='quick_order']/input[@type='submit']")).click()
					 * ;
					 * 
					 * //Wait for page load
					 * CommonMethods.waitForPageLoaded(SeleniumContext.
					 * getWebDriver());
					 * 
					 * //type cast int to string totalQuickOrderQuantityString =
					 * String.valueOf(totalQuickOrderQuantity);
					 * 
					 * //Add to object
					 * testObjects.put("totalQuickOrderQuantityString",
					 * totalQuickOrderQuantityString);
					 * testObjects.put("itemKeyQuickOrderStringList",
					 * itemKeyQuickOrderStringList);
					 */
				} catch (Exception e) {
					Reporter.log("Failed cause : "
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					log.error("Failed cause : "
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					Assert.fail();
				}

				// Click on Add Item to Cart button
				// Above code commented moved here
				// .//*[@id='quick_order']/input[contains(@class, 'addcart')]
				Reporter.log(
						PropertyLoader.getInstance().getProperty("order.quickorder.clickfooterquickorderaddtocart"));
				getInstance().getDriver().findElement(By.xpath(".//*[@id='quick_order']//input[@value='ADD ITEMS TO CART']"))
						.click();

				// Wait for page load
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				// type cast int to string
				totalQuickOrderQuantityString = String.valueOf(totalQuickOrderQuantity);

				// Add to object
				testObjects.put("totalQuickOrderQuantityString", totalQuickOrderQuantityString);
				testObjects.put("itemKeyQuickOrderStringList", itemKeyQuickOrderStringList);
			} else {
				Reporter.log("Failure cause : "
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderfootererror"));
				log.error("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderfootererror"));
				Assert.fail();
			}
		} catch (Exception e) {
			Reporter.log("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("order.quickorder.deletecookieforemptycarterror"));
			log.error("Failed cause : "
					+ PropertyLoader.getInstance().getProperty("order.quickorder.deletecookieforemptycarterror"));
			Assert.fail();
		}
		return testObjects;
	}

	@SuppressWarnings("unchecked")
	public static boolean footerQuickOrder_CompareAddedItemsInCart() throws InterruptedException {
		Boolean testResult = false;
		try {
			String totalQuickOrderQuantityString = null;
			List<String> itemKeyQuickOrderStringList = new ArrayList<String>();
			List<String> itemKeyCartStringList = new ArrayList<String>();

			System.out.println(
					"In Compare:" + PropertyLoader.getInstance().getProperty("order.checkoutviewpage.filepath"));
			System.out.println(
					"In Compare:" + PropertyLoader.getInstance().getProperty("order.checkoutviewpage.sheetname"));

			Map<String, Object> testObjectsList = footerQuickOrderAddToCart(totalQuickOrderQuantityString,
					itemKeyQuickOrderStringList,
					PropertyLoader.getInstance().getProperty("order.checkoutviewpage.filepath"),
					PropertyLoader.getInstance().getProperty("order.checkoutviewpage.sheetname"));

			if (testObjectsList != null) {
				totalQuickOrderQuantityString = (String) testObjectsList.get("totalQuickOrderQuantityString");
				itemKeyQuickOrderStringList = (List<String>) testObjectsList.get("itemKeyQuickOrderStringList");
			}

			// Assert.assertTrue(QuickOrderPage.verifyFooterQuickOrderBlankItemValidation()
			// != QUICKORDERFooter_ValidationMessage);

			// Get total items from view cart
			WebElement elementViewCartitems = getInstance().getDriver().findElement(By.id("floatcart_view"));
			String stringtotalViewCartQuantity = CommonMethods.getStringAfterSplitWith(elementViewCartitems.getText(),
					" ", 0);
			int totalViewCartQuantity = Integer.parseInt(stringtotalViewCartQuantity);

			/*
			 * //Verify total items are matched
			 * Reporter.log(PropertyLoader.getInstance().getProperty(
			 * "order.quickorder.verifytotalquantity")); int
			 * totalQuickOrderQuantity =
			 * Integer.parseInt(totalQuickOrderQuantityString);
			 * Assert.assertEquals(totalQuickOrderQuantity,
			 * totalViewCartQuantity, "Failed cause : " +
			 * PropertyLoader.getInstance().getProperty(
			 * "order.quickorder.order.quickorder.verifytotalquantityerror"));
			 */

			// Get Item Key from View Cart
			int i = 0;

			if (CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(".//*[@class='btns']//*[@class='keeplater']"))) {
				// Verify Shopping Cart with Added Item code, Create list of
				// button Add to List
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.verifyitemnumber"));
				List<WebElement> elementKeepForLaterLinks = getInstance().getDriver()
						.findElements(By.xpath(".//*[@class='btns']//*[@class='keeplater']"));

				for (; i < elementKeepForLaterLinks.size(); i++) {
					String idKeepForLaterForSlitting = CommonMethods
							.getStringAfterSplitWith(elementKeepForLaterLinks.get(i).getAttribute("id"), "_", 0);
					// String itemCodeSlittedFinal =
					// CommonMethods.getStringAfterSplitWith(hrefAddToListForSlitting,
					// "/", 4);
					System.out.println(idKeepForLaterForSlitting);
					itemKeyCartStringList.add(i, idKeepForLaterForSlitting.trim());
				}
			}
			// add invalid items to list
			if (CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(".//*[@id='shopcart']//div[@class='error']//span[text()]"))) {

				// Reporter.log("Failed cause :" +
				// PropertyLoader.getInstance().getProperty("order.quickorder.viewcarterror")
				// +" : "+
				// driver.findElement(By.xpath(".//*[@id='shopcart']//div[@class='error']//span[text()]")).getText());

				if (getInstance().getDriver().findElement(By.xpath(".//*[@id='shopcart']//div[@class='error']//span[text()]"))
						.getText().contains("Invalid item")) {
					try {
						List<WebElement> notaddedinvaliditems = getInstance().getDriver()
								.findElements(By.xpath(".//*[@id='shopcart']//div[@class='error']//span[text()]"));
						for (int j = 0; j < notaddedinvaliditems.size(); j++) {

							String invalitemkeyTextForSlitting = CommonMethods
									.getStringAfterSplitWith(notaddedinvaliditems.get(j).getText(), "\\.", 0);
							invalitemkeyTextForSlitting = CommonMethods
									.getStringAfterSplitWith(invalitemkeyTextForSlitting, " ", 2);

							// String itemCodeSlittedFinal =
							// CommonMethods.getStringAfterSplitWith(hrefAddToListForSlitting,
							// "/", 4);
							System.out.println(invalitemkeyTextForSlitting);
							itemKeyCartStringList.add(i + j, invalitemkeyTextForSlitting.trim());
						}
					} catch (Exception e) {
						//logErrorToReporter();
						e.printStackTrace();
					}
				} else {
					// Verify total items are matched
					Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.verifytotalquantity"));
					int totalQuickOrderQuantity = Integer.parseInt(totalQuickOrderQuantityString);
					Assert.assertEquals(totalQuickOrderQuantity, totalViewCartQuantity,
							"Failed cause : " + PropertyLoader.getInstance()
									.getProperty("order.quickorder.order.quickorder.verifytotalquantityerror"));
				}
			}

			// compare quick search list with cart item code list
			if (itemKeyQuickOrderStringList.size() == itemKeyCartStringList.size()) {
				testResult = true;
			} else {
				Reporter.log("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyitemincarterror"));
				testResult = false;
			}

		} catch (Exception e) {
			//logErrorToReporter();
			log.error("Failed in headerQuickOrder_CompareAddedItemsInCart()");
			Assert.fail();
		}

		return testResult;
	}

	// verify Quick Order from header - Entered item and quantity will add to
	// cart and user will redirect to view cart page
	public static Map<String, Object> headerQuickOrderAddToCart(String totalQuickOrderQuantityString,
			List<String> itemKeyQuickOrderStringList, String filepath, String sheetname) throws Exception {
		totalQuickOrderQuantity = 0;

		Map<String, Object> testObjects = new HashMap<String, Object>();
		// System.out.println("Entering : 2");
		try {
			// click on view cart link and navigate to cart
			getInstance().getDriver().findElement(By.xpath("(//a[@href='/viewCart'])[1]")).click();
			// System.out.println("Entering : 2.1");
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(1000);
			// System.out.println("Entering : 3");
			// if cart have any items it will empty the cart
			// before adding item to cart, clear all cookies
			if (!CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(".//*[@id='shopcart']//div[@class='emptyText']"))) {
				// System.out.println("Entering : 4");
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.deletecookieforemptycart"));
			CommonMethods.clearCookies(getInstance().getDriver());
				// Thread.sleep(1000);
				// CommonMethodsFunctional.emptyCart(driver);

				// Thread.sleep(1000);
				// click on view cart link and navigate to cart
				// driver.findElement(By.xpath(".//*[@id='logo']/a/img")).click();

				getInstance().getDriver().navigate().refresh();
				// System.out.println("Entering : 5");

				/*
				 * (new WebDriverWait(driver, 30))
				 * .until(ExpectedConditions.visibilityOfElementLocated(By.xpath
				 * (".//*[@id='shopcart']//div[@class='emptyText']")));
				 * 
				 * (new WebDriverWait(driver, 30))
				 * .until(ExpectedConditions.elementToBeClickable(By.xpath(
				 * ".//*[@id='emptyCart']")));
				 */

			}

			if (CommonMethods.isElementPresent(getInstance().getDriver(), By.linkText("Quick Order"))) {
				// System.out.println("Entering : 6");
				// click on link Quick View
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.clickheaderquickorderlink"));
				getInstance().getDriver().findElement(By.linkText("Quick Order")).click();

				// Wait for Quick Order popup form visible
				// (new WebDriverWait(driver,
				// 30)).until(ExpectedConditions.visibilityOfElementLocated(
				// By.xpath(".//*[@id='quick_order']/div[@class='quickOrderBtn']/input")));

				// System.out.println("Entering : 7");
				try {
					// Start reading test data from excel file
					ReadExcelTestData testdata = new ReadExcelTestData(projectPath + filepath, sheetname);
					valuefromExcel = testdata.getDatafromXL2(projectPath + filepath, sheetname);

					boolean exitvar = false;
					File inputWorkbook = new File(projectPath + filepath);
					Workbook w = null;
					w = Workbook.getWorkbook(inputWorkbook);
					Sheet sheet = w.getSheet(sheetname);
					int rowCount = sheet.getRows();

					// Create list of element for quantity field
					List<WebElement> elementsQuantity = getInstance().getDriver()
							.findElements(By.xpath(".//*[contains(@id,'quickOrderHeader_qty')]"));

					// Create list of element for Item # field
					List<WebElement> elementsItemNumber = getInstance().getDriver()
							.findElements(By.xpath(".//*[contains(@id,'quickOrderHeader_item')]"));

					int y = 1;

					for (int fieldCounter = 0; fieldCounter < elementsQuantity.size(); fieldCounter++) {
						while (y < rowCount) {
							Cell cell = sheet.getCell(0, y);
							if (cell.getContents().equalsIgnoreCase("END")) {
								exitvar = true;
								break;
							}
							if (exitvar) {
								break;
							}

							// Input item number
							Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.inputitemnumber")
									+ " : " + valuefromExcel[0][y]);
							elementsItemNumber.get(fieldCounter).clear();
							elementsItemNumber.get(fieldCounter).sendKeys(valuefromExcel[0][y]);
							// Input quantity
							Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.inputitemquantity")
									+ " : " + valuefromExcel[1][y]);
							elementsQuantity.get(fieldCounter).clear();
							elementsQuantity.get(fieldCounter).sendKeys(valuefromExcel[1][y]);

							// create list of item going to add to cart from
							// Quick Order form
							System.out.println(valuefromExcel[0][y]);
							itemKeyQuickOrderStringList.add(fieldCounter, valuefromExcel[0][y]);

							// Add number of items to int data
							totalQuickOrderQuantity = totalQuickOrderQuantity + Integer.parseInt(valuefromExcel[1][y]);

							y++;
							break;
						}

					}

					System.out.println("-------------------------");
					/*
					 * //Click on Add Item to Cart button
					 * Reporter.log(PropertyLoader.getInstance().getProperty(
					 * "order.quickorder.clickheaderquickorderaddtocart"));
					 * driver.findElement(By.xpath(
					 * ".//*[@id='quick_order']//input[@value='ADD ITEMS TO CART']"
					 * )).click();
					 * 
					 * //Wait for page load
					 * CommonMethods.waitForPageLoaded(SeleniumContext.
					 * getWebDriver());
					 * 
					 * //type cast int to string totalQuickOrderQuantityString =
					 * String.valueOf(totalQuickOrderQuantity);
					 * 
					 * //Add to object
					 * testObjects.put("totalQuickOrderQuantityString",
					 * totalQuickOrderQuantityString);
					 * testObjects.put("itemKeyQuickOrderStringList",
					 * itemKeyQuickOrderStringList);
					 */
				} catch (Exception e) {
					Reporter.log("Failed cause :"
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					log.error("Failed cause :"
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					Assert.fail();
				}

				// Click on Add Item to Cart button
				// above code commented and moved here
				Reporter.log(
						PropertyLoader.getInstance().getProperty("order.quickorder.clickheaderquickorderaddtocart"));
				getInstance().getDriver().findElement(By.xpath(".//*[@id='quick_order']//input[@value='ADD ITEMS TO CART']"))
						.click();

				// Wait for page load
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				// type cast int to string
				totalQuickOrderQuantityString = String.valueOf(totalQuickOrderQuantity);

				// Add to object
				testObjects.put("totalQuickOrderQuantityString", totalQuickOrderQuantityString);
				testObjects.put("itemKeyQuickOrderStringList", itemKeyQuickOrderStringList);

			} else {
				Reporter.log("Failed cause :"
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderheadererror"));
				log.error("Failed cause :"
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderheadererror"));
				Assert.fail();
			}
		} catch (Exception e) {
			Reporter.log("Failed cause :"
					+ PropertyLoader.getInstance().getProperty("order.quickorder.deletecookieforemptycarterror"));
			log.error("Failed cause :"
					+ PropertyLoader.getInstance().getProperty("order.quickorder.deletecookieforemptycarterror"));
			Assert.fail();
		}
		return testObjects;
	}

	@SuppressWarnings("unchecked")
	public static boolean headerQuickOrder_CompareAddedItemsInCart() throws InterruptedException {
		Boolean testResult = false;
		try {

			String totalQuickOrderQuantityString = null;
			List<String> itemKeyQuickOrderStringList = new ArrayList<String>();
			List<String> itemKeyCartStringList = new ArrayList<String>();

			System.out.println("Entering : 1");
			Map<String, Object> testObjectsList = headerQuickOrderAddToCart(totalQuickOrderQuantityString,
					itemKeyQuickOrderStringList,

					PropertyLoader.getInstance().getProperty("order.checkoutviewpage.filepath"),
					PropertyLoader.getInstance().getProperty("order.checkoutviewpage.sheetname"));

			if (testObjectsList != null) {
				totalQuickOrderQuantityString = (String) testObjectsList.get("totalQuickOrderQuantityString");
				itemKeyQuickOrderStringList = (List<String>) testObjectsList.get("itemKeyQuickOrderStringList");
			}

			// Assert.assertTrue(QuickOrderPage.verifyFooterQuickOrderBlankItemValidation()
			// != QUICKORDERFooter_ValidationMessage);

			// Get total items from view cart
			WebElement elementViewCartitems = getInstance().getDriver().findElement(By.id("floatcart_view"));
			String stringtotalViewCartQuantity = CommonMethods.getStringAfterSplitWith(elementViewCartitems.getText(),
					" ", 0);
			int totalViewCartQuantity = Integer.parseInt(stringtotalViewCartQuantity);

			/*
			 * //Verify total items are matched
			 * Reporter.log(PropertyLoader.getInstance().getProperty(
			 * "order.quickorder.verifytotalquantity")); int
			 * totalQuickOrderQuantity =
			 * Integer.parseInt(totalQuickOrderQuantityString);
			 * Assert.assertEquals(totalQuickOrderQuantity,
			 * totalViewCartQuantity, "Total number of items does not matched");
			 */

			// Get Item Key from View Cart
			int i = 0;

			if (CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(".//*[@class='btns']//*[@class='keeplater']"))) {
				// Verify Shopping Cart with Added Item code, Create list of
				// button Add to List
				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.verifyitemnumber"));
				List<WebElement> elementKeepForLaterLinks = getInstance().getDriver()
						.findElements(By.xpath(".//*[@class='btns']//*[@class='keeplater']"));

				for (; i < elementKeepForLaterLinks.size(); i++) {
					String idKeepForLaterForSlitting = CommonMethods
							.getStringAfterSplitWith(elementKeepForLaterLinks.get(i).getAttribute("id"), "_", 0);
					// String itemCodeSlittedFinal =
					// CommonMethods.getStringAfterSplitWith(hrefAddToListForSlitting,
					// "/", 4);
					System.out.println(idKeepForLaterForSlitting);
					itemKeyCartStringList.add(i, idKeepForLaterForSlitting.trim());
				}
			}

			// add invalid items to list
			if (CommonMethods.isElementPresent(getInstance().getDriver(),
					By.xpath(".//*[@id='shopcart']//div[@class='error']//span[text()]"))) {

				// Reporter.log("Failed cause :" +
				// PropertyLoader.getInstance().getProperty("order.quickorder.viewcarterror")
				// +" : "+
				// driver.findElement(By.xpath(".//*[@id='shopcart']//div[@class='error']//span[text()]")).getText());

				if (getInstance().getDriver().findElement(By.xpath(".//*[@id='shopcart']//div[@class='error']//span[text()]"))
						.getText().contains("Invalid item")) {
					try {
						List<WebElement> notaddedinvaliditems = getInstance().getDriver()
								.findElements(By.xpath(".//*[@id='shopcart']//div[@class='error']//span[text()]"));
						for (int j = 0; j < notaddedinvaliditems.size(); j++) {
							String invalitemkeyTextForSlitting = CommonMethods
									.getStringAfterSplitWith(notaddedinvaliditems.get(j).getText(), "\\.", 0);
							invalitemkeyTextForSlitting = CommonMethods
									.getStringAfterSplitWith(invalitemkeyTextForSlitting, " ", 2);

							// String itemCodeSlittedFinal =
							// CommonMethods.getStringAfterSplitWith(hrefAddToListForSlitting,
							// "/", 4);
							System.out.println(invalitemkeyTextForSlitting);
							itemKeyCartStringList.add(i + j, invalitemkeyTextForSlitting.trim());
						}
					} catch (Exception e) {
						//logErrorToReporter();
						e.printStackTrace();
					}
				} else {
					// Verify total items are matched
					Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.verifytotalquantity"));
					int totalQuickOrderQuantity = Integer.parseInt(totalQuickOrderQuantityString);
					Assert.assertEquals(totalQuickOrderQuantity, totalViewCartQuantity, "Failed cause : "
							+ PropertyLoader.getInstance().getProperty("order.quickorder.verifytotalquantityerror"));
				}

			}
			// compare quick search list with cart item code list
			// if (CommonMethods.isStringListEquals(itemKeyQuickOrderStringList,
			// itemKeyCartStringList))
			if (itemKeyQuickOrderStringList.size() == itemKeyCartStringList.size()) {
				testResult = true;
			} else {
				Reporter.log("Failed cause : "
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyitemincarterror"));
				testResult = false;
			}

		} catch (Exception e) {
			//logErrorToReporter();
			log.error("Failed in headerQuickOrder_CompareAddedItemsInCart()");
			Assert.fail();
		}

		return testResult;
	}

	public static void QuickOrderSubmission(String sTestCaseName) throws Throwable {

		try {
			/** The test case row. */
			int iTestCaseRow;
			// if user is log in then logout that user
			// CommonMethodsFunctional.userLogout(driver);

		CommonMethods.handling_OfferActivation_Frame();
			Reporter.log("Step 1: The Browser launched");

			// wait for page load
			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");
			log.debug("The File Path and name of the file is" + filePath);

			ExcelUtils.setExcelFile(filePath, "QuickOrderPlacement");
			iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantCreateAccounts.Col_TestCaseName);
			System.out.println("iTestCaseRow=> " + iTestCaseRow);

			@SuppressWarnings("unused")
			String strTestcaseType = "";
			String strTestCase = "";
			String strCustomerType = "";
			@SuppressWarnings("unused")
			String intQty = "";

			while (iTestCaseRow >= 1) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantCreateAccounts.Col_TestCaseName);
				strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_CustomerType);
				strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_TestCaseType);
				intQty = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_QTY);

				if (strTestCase.contains(sTestCaseName)) {
					System.out.println("CustomerType=> " + strCustomerType);
					Reporter.log("CustomerType=> " + strCustomerType);

					quickOrderWithCreditCard(iTestCaseRow);

				}
				iTestCaseRow--;
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();

			//logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}

	}

	public  static void quickOrderWithCreditCard(int iTestCaseRow) {

		String strTestCase;
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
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
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			// String strSearchKey = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantCreateAccounts.Col_SearchKey_QA);
			// String intQty = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantCreateAccounts.Col_QTY);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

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

				headerQuickOrder_CompareAddedItemsInCart(iTestCaseRow);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			Thread.sleep(1000);
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}

			Thread.sleep(1000);

			System.out.println("done");

		} catch (Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			// e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	public  static void quickOrderWithUploadDocCreditCard(int iTestCaseRow) {

		String strTestCase;
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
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
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			// String strSearchKey = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantCreateAccounts.Col_SearchKey_QA);
			// String intQty = ExcelUtils.getCellDataInt(iTestCaseRow,
			// ConstantCreateAccounts.Col_QTY);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());
			// String ItemKeyList = CommonMethods.getInputDataString();

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

				// =============================>
				// multipleItemsAddToCart(ItemKeyList, 1, 1);

				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Reporter.log("Login to Site...");
				// LoginGecWebPage.click_Login_MyAccount_CommonLink();
				// LoginGecWebPage.click_Popup_Login_button();

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

				// Reporter.log("Clicking on 'checkOutAtViewCart' Btn");
				// CommonMethods.checkOutAtViewCartBtn();

				// Reporter.log("Login to Site...");
				// CommonMethods.LoginAndContinueClick(userName, password);
			} else {

				// CommonMethods.deleteAllItemsInShoppingCart();
				// CommonMethods.Delete_CCFromManagePayment(paymentType);
				// Thread.sleep(2000);

				// CommonMethods.clickElement(driver,
				// By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));

				Reporter.log("Login to Site...");
				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				// ViewCartAction.deleteAllItemsInShoppingCart();

				// headerQuickOrder_CompareAddedItemsInCart_New22(iTestCaseRow);

				QuickOrderPage.click_QuickOrderLink();

				QuickOrderPage.click_QuickOrderAddMoreItemLink();

				QuickOrderPage.get_QuickOrderUploadFileLink()
						.sendKeys("C:\\AA_NewWebsiteMain\\MSWebSelenium1.0\\src\test\\resources\\Quick_Order_pg.xlsx");

				QuickOrderPage.get_QuickOrderUploadFileLink().click();

				ViewCartPage.click_ViewShoppingCartCheckOutButton();
			}

			CommonMethods.waitForPageLoaded(getInstance().getDriver());

			Thread.sleep(1000);
			Reporter.log("Verifying Address as " + addressType);
			CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

			Reporter.log("Verifying Payment Methods for " + paymentType);
			CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

			if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
				CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
			}

			Thread.sleep(1000);

			System.out.println("done");

		} catch (Throwable e) {
			// Assert.assertTrue(false, "Order placed succesfully");
			// e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failure cause : Unable to place Order");
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}
	}

	@SuppressWarnings("unchecked")
	public static  boolean headerQuickOrder_CompareAddedItemsInCart(int iTestCaseRow) throws Throwable {
		Boolean testResult = false;
		try {

			// CommonMethods.handling_OfferActivation_Frame();

			String totalQuickOrderQuantityString = "";
			List<String> itemKeyQuickOrderStringList = new ArrayList<String>();
			// List<String> itemKeyCartStringList = new ArrayList<String>();

			System.out.println("Entering : 1");
			Map<String, Object> testObjectsList = headerQuickOrderAddToCart(totalQuickOrderQuantityString,
					itemKeyQuickOrderStringList, iTestCaseRow);

			Thread.sleep(1000);
			boolean isItemExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartQuantityXpath"), 30);

			System.out.println("isItemExist=> " + isItemExist);

			if (isItemExist) {
				if (testObjectsList != null) {
					totalQuickOrderQuantityString = (String) testObjectsList.get("totalQuickOrderQuantityString");
					itemKeyQuickOrderStringList = (List<String>) testObjectsList.get("itemKeyQuickOrderStringList");
				}

				// Get total items from view cart
				WebElement elementViewCartQuantity = getInstance().getDriver().findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartQuantityXpath")));
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), elementViewCartQuantity);

				int totalViewCartQuantity = CommonMethods.getNumericValue(elementViewCartQuantity.getText());

				// Verify total items are matched

				System.out.println(PropertyLoader.getInstance().getProperty("order.quickorder.verifytotalquantity")
						+ " totalQuickOrderQuantity==> " + totalQuickOrderQuantity + "::: with "
						+ " totalQuickOrderQuantityString==> " + totalQuickOrderQuantityString);

				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.verifytotalquantity")
						+ " totalQuickOrderQuantity==> " + totalQuickOrderQuantity + "::: with "
						+ " totalQuickOrderQuantityString==> " + totalQuickOrderQuantityString);

				int totalQuickOrderQuantity = Integer.parseInt(totalQuickOrderQuantityString);
				Assert.assertEquals(totalQuickOrderQuantity, totalViewCartQuantity,
						"Total number of items does not matched");

			} else {
				Reporter.log("Item doesn't Exist at cart.");
			}

		} catch (Exception e) {
			// logErrorToReporter();
			log.error("Failed  in headerQuickOrder_CompareAddedItemsInCart()");
			Assert.fail();
		}

		return testResult;
	}

	// verify Quick Order from header - Entered item and quantity will add to
	// cart and user will redirect to view cart page
	public static  Map<String, Object> headerQuickOrderAddToCart(String totalQuickOrderQuantityString,
			List<String> itemKeyQuickOrderStringList, int iTestCaseRow) throws Throwable {
		Map<String, Object> testObjects = new HashMap<String, Object>();

		try {

			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			Thread.sleep(1000);

			if (!CommonMethods.waitForElementToBePresent(getInstance().getDriver(), By.xpath("//*[@class='itemRow '][3]"), 5)) {

				Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.clickheaderquickorderlink"));

				QuickOrderPage.click_QuickOrderLink();

				Thread.sleep(3000);
				// Wait for Quick Order popup form visible
				// (new WebDriverWait(driver, 20))
				// .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='itemRow
				// '][3]")));

				/** The test case row. */

				try {

					System.out.println("iTestCaseRow=> " + iTestCaseRow);

					@SuppressWarnings("unused")
					String strTestcaseType = "";
					@SuppressWarnings("unused")
					String strTestCase = "";
					@SuppressWarnings("unused")
					String strCustomerType = "";
					String strSearchKey = "";
					String intQty = "";
					int fieldCounter = 1;

					while (iTestCaseRow >= 1) {
						System.out.println("iTestCaseRow=> " + iTestCaseRow);

						strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantCreateAccounts.Col_TestCaseName);

						strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantCreateAccounts.Col_CustomerType);
						strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow,
								ConstantCreateAccounts.Col_TestCaseType);

						strSearchKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_SearchKey_QA);
						intQty = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_QTY);

						// Input item number
						Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.inputitemnumber")
								+ " : " + strSearchKey);

						WebElement itemNumberField = getInstance().getDriver().findElement(By
								.xpath("(//*[@class='MuiFormControl-root']//*[@class='autocompleteBox' or @class='MuiFormControl-root css-13sljp9']//input)["
										+ fieldCounter + "]"));

						WebElement qtyField = getInstance().getDriver().findElement(By
								.xpath("(//*[@class='MuiFormControl-root MuiTextField-root quantityInput' or @class='MuiFormControl-root MuiTextField-root quantityInput css-i44wyl']//input)["
										+ fieldCounter + "]"));

						itemNumberField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
						Thread.sleep(500);

					CommonMethods.typeInFieldByCharracter(getInstance().getDriver(), itemNumberField, strSearchKey);

						itemNumberField.sendKeys(Keys.ENTER);

						qtyField.sendKeys(Keys.TAB);

						Reporter.log(PropertyLoader.getInstance().getProperty("order.quickorder.inputitemquantity")
								+ " :  " + intQty);

						qtyField.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
						Thread.sleep(500);
					CommonMethods.ForciblyEnterValueIntoTextBox(getInstance().getDriver(), qtyField, intQty);

						Thread.sleep(500);

						qtyField.sendKeys(Keys.ENTER);
						Thread.sleep(500);
						// Quick Order form
						System.out.println(strSearchKey);
						itemKeyQuickOrderStringList.add(fieldCounter - 1, strSearchKey);

						// Add number of items to int data
						totalQuickOrderQuantity = totalQuickOrderQuantity + Integer.parseInt(intQty);

						iTestCaseRow--;
						fieldCounter++;

					}
				} catch (Throwable e) {
					e.printStackTrace();
					Assert.fail();
				}

				try {
					System.out.println("-------------------------");
				} catch (Exception e) {
					Reporter.log("Failed cause :"
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					log.error("Failed cause :"
							+ PropertyLoader.getInstance().getProperty("common.readExcelTestDataError"));
					Assert.fail();
				}

				// Click on Add Item to Cart button
				// above code commented and moved here
				Reporter.log(
						PropertyLoader.getInstance().getProperty("order.quickorder.clickheaderquickorderaddtocart"));

				QuickOrderPage.click_QuickOrderAddToCartButton();

				// Wait for page load
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				// type cast int to string
				totalQuickOrderQuantityString = String.valueOf(totalQuickOrderQuantity);

				// Add to object
				Thread.sleep(1000);
				testObjects.put("totalQuickOrderQuantityString", totalQuickOrderQuantityString);
				testObjects.put("itemKeyQuickOrderStringList", itemKeyQuickOrderStringList);

			} else {
				Reporter.log("Failed cause :"
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderheadererror"));
				log.error("Failed cause :"
						+ PropertyLoader.getInstance().getProperty("order.quickorder.verifyquickorderheadererror"));
				Assert.fail();
			}
		} catch (Exception e) {
			Reporter.log("Failed cause :"
					+ PropertyLoader.getInstance().getProperty("order.quickorder.deletecookieforemptycarterror"));

			log.error("Failed cause :"
					+ PropertyLoader.getInstance().getProperty("order.quickorder.deletecookieforemptycarterror"));
			Assert.fail();
		}
		return testObjects;
	}

	public  WebElement searchProductItemAtShoppingCartGrid(String itemKey_PD) throws InterruptedException {

		Thread.sleep(1000);

		List<WebElement> tr_collection_Review = getInstance().getDriver()
				.findElements(By.xpath("//*[@id='cart-items-container']/div"));

		int rowCnt = tr_collection_Review.size();
		System.out.println("NUMBER OF ROWS IN THIS TABLE => " + rowCnt);
		int row_num;
		row_num = 1;
		WebElement retElement = null;
		for (WebElement trElement : tr_collection_Review) {
			if (trElement
					.findElement(By.xpath("//*[@id='cart-item-" + row_num + "']//div[2] //*[(@class='item-number')]"))
					.getText().trim().equalsIgnoreCase(itemKey_PD.trim())) {

				retElement = trElement;
				break;
			}
			row_num++;
		}
		return retElement;
	}

	public  static void verifyItemsAtShoppingCart(List<String> tempItemKeyList, List<String> tempItemNameList,
			List<String> tempPriceList, List<String> tempQtyList) throws Throwable {

		Reporter.log("Verifying...Data at Shopping List");

		if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath("//*[@id='cart-btn']"))) {
			Reporter.log("Clicking on 'View Cart' button ");
			// viewCart();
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

			int row_num;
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
				double dblRowElementPrice = CommonMethods.getNumericDollerAmount(strRowElementPrice);
				strRowElementQty = trElement
						.findElement(By.xpath("//*[@id='cart-item-" + row_num + "'] //*[contains(@id,'qty-fld')]"))
						.getAttribute("value");
				int intRowElementQty = Integer.valueOf(strRowElementQty);
				if (intRowElementQty > 1) {
					System.out.println("Row Element Qty =>  " + intRowElementQty);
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

	// @Override
	// protected ArrayList<String> getPropertyFilesList() {
	// ArrayList<String> propertyFilesList = new ArrayList<String>();
	// // Here you can add property files as per your requirement.
	//
	// propertyFilesList.add("account.properties");
	// propertyFilesList.add("home.properties");
	//
	// propertyFilesList.add("order.properties");
	// propertyFilesList.add("products.properties");
	// propertyFilesList.add("search.properties");
	//
	// return propertyFilesList;
	// }

	public  static void quickOrderByUploadDocument(int iTestCaseRow) throws Throwable {

		String strTestCase;
		try {
			strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_TestCaseName);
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
			String paymentType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_PaymentType);
			String addressType = ExcelUtils.getCellData(iTestCaseRow, ConstantLoginAtCheckout.Col_AddressType);

			boolean isTestCaseContainCheckOut = strTestCase.toLowerCase().contains("CheckOut".toLowerCase());

			if (isTestCaseContainCheckOut) {
				Reporter.log("Adding item into cart and Clicking on CheckOut Button");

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

				verifyQuickorderDocumentUpload();
				ViewCartPage.click_ViewShoppingCartCheckOutButton();

				Thread.sleep(1000);
				Reporter.log("Verifying Address as " + addressType);
				CompleteOrderAction.SelectAddressType(iTestCaseRow, addressType);

				Reporter.log("Verifying Payment Methods for " + paymentType);
				CompleteOrderAction.PaymentMethod(iTestCaseRow, paymentType);

				if (!(paymentType.equalsIgnoreCase("PAYPAL"))) {
					CompleteOrderAction.ClickonTermsAndCompleteOrderButton();
				}

				System.out.println("done");

			}
		} catch (

		Throwable e) {

			Reporter.log("Failure cause : -> " + e);
			log.error("Failure cause : Unable to place Order");
			Assert.fail();
		}

	}

	public  static void verifyQuickorderDocumentUpload() throws Throwable {

		SoftAssert objSA = new SoftAssert();

		QuickOrderPage.click_QuickOrderLink();

		QuickOrderPage.click_UploadDocumentLink();

		if (ConstantMain.Is_CA_Locale) {
		CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
		}

		QuickOrderPage.click_UploadFileLink();

		Robot robot = new Robot();
		StringSelection filePath = new StringSelection(
				PropertyLoader.getInstance().getProperty("QuickOrderPage.DocumentPath"));

		// copy above path to clipboard
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, filePath);
		// press CTRL

		robot.keyPress(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		// press V
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		// Release V

		robot.keyRelease(KeyEvent.VK_V);
		// Release CTRL
		robot.keyRelease(KeyEvent.VK_CONTROL);
		// press Enter
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_ENTER);
		// Release Enter
		robot.keyRelease(KeyEvent.VK_ENTER);

		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		try {
			boolean isInvalidFileFormatmsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("QuickOrderPage.WrongDocFormatErrorMsg.Xpath"),
					1);
			String strInvalidFileFormatMsg = ViewCartPage.get_InvalidFileFormatMsgElement().getText();

			if (isInvalidFileFormatmsgPresent) {
				System.out.println(
						"Post validation=====> File format other than xls(x) and .cs is uploded and msg shown on web=> "
								+ strInvalidFileFormatMsg);

				Reporter.log(
						"Post validation=====> File format other than xls(x) and .cs is uploded and msg shown on web=> "
								+ strInvalidFileFormatMsg);
			}
		} catch (Exception e) {
			System.out.println("Invalid File Format message not Present");
		}
		Thread.sleep(7000);

		boolean isCartEmptyMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ViewCartPage.ViewCartEmptyCartMsg.Xpath"), 5);
		boolean isShoopingCartGridPresent = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

		if (!isCartEmptyMsgPresent && isShoopingCartGridPresent) {

			List<WebElement> tr_collection_ShoppingCart = getInstance().getDriver().findElements(
					By.xpath(PropertyLoader.getInstance().getProperty("ViewCartPage.ShoppingCartGridArray")));

			int intshoppingCartCount = tr_collection_ShoppingCart.size();

			Reporter.log("NUMBER OF ROWS IN THIS SHOPPING CART =>  " + intshoppingCartCount);
			System.out.println("NUMBER OF ROWS IN THIS SHOPPING CART => " + intshoppingCartCount);
			Thread.sleep(4000);
			ExcelUtils.setExcelFile(PropertyLoader.getInstance().getProperty("QuickOrderPage.DocumentPath"),
					"Template");

			int excelSheetRowCount = ExcelUtils.getRowContains("", ConstantQuickOrderExcel.Col_ItemNumber);

			String strItemKey_Excel = "";

			String itemKey_ShoppingCart = "";
			while (excelSheetRowCount >= 1) {
				System.out.println("iTestCaseRow=> " + excelSheetRowCount);
				strItemKey_Excel = ExcelUtils.getCellDataInt(excelSheetRowCount,
						ConstantQuickOrderExcel.Col_ItemNumber);
				boolean isItemFoundAtShoppingList = false;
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

						itemKey_ShoppingCart = ViewCartPage.get_ItemkeyElement(strShoppingCartGridXpath).getText();

						System.out.println("Product  Itemkey On  Shopping Cart => " + itemKey_ShoppingCart);

						if (strItemKey_Excel.contains(itemKey_ShoppingCart)) {
							System.out.println(
									"Post Validation=> 'Document's Itemkey' and 'ShoppingCart's ItemKey Matches => "
											+ itemKey_ShoppingCart);
							Reporter.log(
									"Post Validation=> 'Document's Itemkey' and 'ShoppingCart's ItemKey Matches  => "
											+ itemKey_ShoppingCart);
							isItemFoundAtShoppingList = true;
							break;

						} else {
							System.out.println("'Document's Itemkey'=> " + strItemKey_Excel
									+ " doesn't match with 'ShoppingCart's ItemKey'=> " + itemKey_ShoppingCart);
							isItemFoundAtShoppingList = false;
						}

					} else {
						System.out.println("Item doesn't find strShoppingCartGridXpath=> " + strShoppingCartGridXpath);
					}

				}

				objSA.assertTrue(isItemFoundAtShoppingList,
						"'Document's Itemkey'=> " + strItemKey_Excel + " Present at shopping cart");

				isItemFoundAtShoppingList = false;
				excelSheetRowCount--;
			}

		} else {
			System.out.println(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not  successfully added from document to cart");
			Reporter.log(
					"Post validation==> Shopping Cart :- Cart is empty And The Item not successfully added from document to cart ");
			Assert.fail("Post validation==> Cart is empty And Items not added from document to cart");
		}
		objSA.assertAll();
	}

}

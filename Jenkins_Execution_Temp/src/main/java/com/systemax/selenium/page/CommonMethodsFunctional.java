package com.systemax.selenium.page;

import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.Set;

import org.apache.commons.collections.CollectionUtils;
//import org.apache.commons.collections.CollectionUtils;
import org.apache.logging.log4j.LogManager;import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
//import com.systemax.web.selenium.pages.BaseWebPage;
//import com.systemax.web.selenium.util.SeleniumContext;
import com.systemax.selenium.utility.WebDrFactory;

public class CommonMethodsFunctional extends BaseClass {

	FirefoxProfile profile;
	String[] dialog;

	private static String mainWindowId;
	static String LogoutLinkText = null;
	private static String projectPath = System.getProperty("user.dir");
	@SuppressWarnings("unused")
	private static String filepath = projectPath + "\\testdata\\GECWeb2.0_TestData.xls";
	@SuppressWarnings("unused")
	private static String valuefromExcel[][];

	private static ResourceBundle _userProp = ResourceBundle.getBundle("lofgin");
	private static ResourceBundle _checkoutProp = ResourceBundle.getBundle("checkout");

	private static final Logger log = LogManager.getLogger(CommonMethodsFunctional.class);
	static int targetDay = 0, targetMonth = 0;
	static int targetYear = 0;
	static String inputTargetYear = null;
	static int currenttDate = 0, currenttMonth = 0, currenttYear = 0;
	static int jumMonthBy = 0;
	static int montfromYear = 0;
	static boolean increment = false;

	// GEC WEB 2.0 Verify item search result page
	public static void isRedirectedToPromptLoginPage(WebDriver driver) throws Throwable {
		// LOGGER.debug("");
		try {
			// verify header and login from
			if (CommonMethods.isElementPresent(driver, By.className("hdr"))
					&& CommonMethods.isElementPresent(driver, By.name("loginForm"))
					&& CommonMethods.isElementPresent(driver, By.partialLinkText("Forgot your password"))) {
				WebElement hdrElement = driver.findElement(By.className("hdr"));
				CommonMethods.isElementTextEquals(hdrElement, "Log In To Access Your Account Features");
				System.out.println("Redirected to log in page");
			} else {
				Assert.fail("Link not redirected to promptLogin");
			}
		} catch (Throwable e) {
			e.printStackTrace();
			Assert.fail();
		}

	}

	// GEC WEB 2.0 Verify item search result page
	public boolean verifyIsItemSearchedAndVerified(WebDriver driver) throws Throwable {
		// LOGGER.debug("");

		try {
			// verify search result is present in product details
			if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='midsec']//*[@id='details']"))) {
				System.out.println("Search result displaying in product details");
			}
			// verify search result is present in grid view
			if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='midsec']/div[@class='grid']"))) {
				System.out.println("Search result displaying in grid");
			    verifyGridListSearchedItem(driver);
			}
			// verify search result is present in list view
			else if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='midsec']/div[@class='list']"))) {
				System.out.println("Search result displaying in list");
				verifyGridListSearchedItem(driver);
			}

			// verify search result is present in category banner view
			else if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='midsec']/div[@class='catbnr_sec']"))) {
				System.out.println("Search result displaying in Category Banner");
				verifyCategoryBannerSearchedItem(driver);
			}

			// verify search result is present in picgroup in grid view
			else if (CommonMethods.isElementPresent(driver, By.id("pictureGroupMainContainer"))) {
				System.out.println("Search result displaying in Picture Group");
				verifyPictureGroupGridViewSearchedItem(driver);
			}
			// verify search result is present in picture group listing view --
			// Pending
			else if (CommonMethods.isElementPresent(driver,
					By.xpath(".//*[@id='midsec']/div[@class='picgroups_list']"))) {
				System.out.println("Search result displaying in Picture Group");
			    verifyPictureGroupListingSearchedItem(driver);
			}

			// verify search result is Failed
			else if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='midsec']/div[@class='searchFail']"))) {
				System.out.println(
						driver.findElement(By.xpath(".//*[@id='midsec']/div[@class='searchFail']/*[@class='hdr']"))
								.getText());
			}

			else {
				Assert.fail("Item Search Failed.");
				return false;
			}
		} catch (Throwable e) {
			e.printStackTrace();
			Assert.fail();
		}
		return true;
	}

	// GEC WEB 2.0 Verify item search result in Picture Group
	public static void verifyPictureGroupListingSearchedItem(WebDriver driver) throws Throwable {
		try {
			// Get items from slider view
			if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='pgroups_slider']//p"))) {
				List<WebElement> sliderViewItemsElement = driver
						.findElements(By.xpath(".//*[@id='pgroups_slider']//p"));
				List<WebElement> sliderViewImagesElement = driver
						.findElements(By.xpath(".//*[@id='pgroups_slider']//div[@class='prod_img']/img"));
				if (sliderViewItemsElement.size() == sliderViewImagesElement.size()) {
					for (int index = 0; index < sliderViewItemsElement.size(); index++) {
						String itemName = sliderViewItemsElement.get(index).getText();
						if (itemName == sliderViewImagesElement.get(index).getAttribute("alt")) {
							System.out.println("Item : " + itemName);
							System.out.println(
									"Image Source : " + sliderViewImagesElement.get(index).getAttribute("src"));
						} else {
							Assert.fail("Item ");
						}
					}
				}
				Assert.fail("Images not available against all items");
			} else {
				Assert.fail("PictureGroup slider does not displaying");
			}

			// Get picture groups available list
			if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='midsec']/div[@class='picgroups_list']"))) {
				// /////////////////////
				// ////Pending/////////
				// ///////////////////
			} else {
				Assert.fail("PictureGroup list does not displaying");
			}

		} catch (Throwable e) {
			e.printStackTrace();
			Assert.fail();
		}
	}

	// GEC WEB 2.0 Verify item search result in Picture Group
	public static void verifyMyAccountSettingListingSearchedItem(WebDriver driver) throws Throwable {
		try {
			// Get items from slider view
			if (CommonMethods.isElementPresent(driver, By.xpath(".//div[@class='arrows']//a"))) {
				List<WebElement> sliderViewItemsElement = driver.findElements(By.xpath(".//div[@class='arrows']//a"));
				List<WebElement> sliderViewImagesElement = driver
						.findElements(By.xpath(".//div[@class='arrows']//div[@class='prod_img']/img"));
				if (sliderViewItemsElement.size() == sliderViewImagesElement.size()) {
					for (int index = 0; index < sliderViewItemsElement.size(); index++) {
						String itemName = sliderViewItemsElement.get(index).getText();
						if (itemName == sliderViewImagesElement.get(index).getAttribute("alt")) {
							System.out.println("Item : " + itemName);
							System.out.println(
									"Image Source : " + sliderViewImagesElement.get(index).getAttribute("src"));
						} else {
							Assert.fail("Item ");
						}
					}
				}
				Assert.fail("Images not available against all items");
			} else {
				Assert.fail("PictureGroup slider does not displaying");
			}

			// Get picture groups available list
			if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='midsec']/div[@class='picgroups_list']"))) {
				// /////////////////////
				// ////Pending/////////
				// ///////////////////
			} else {
				Assert.fail("PictureGroup list does not displaying");
			}

		} catch (Throwable e) {
			e.printStackTrace();
			Assert.fail();
		}
	}

	// GEC WEB 2.0 Verify item search result in Picture Group
	public static void verifyPictureGroupGridViewSearchedItem(WebDriver driver) throws Throwable {
		try {
			// get title of item
			System.out.println("Picture Group Title :"
					+ driver.findElement(By.xpath(".//*[@id='midsec']//*[@class='title']")).getText());

			// verify number of items and compare button availbale
			List<WebElement> compareCheckboxElement = driver
					.findElements(By.xpath(".//*[@id='pictureGridContainer']//input[@class='checkbox']"));
			List<WebElement> itemsInPicgroupElement = driver.findElements(By.xpath(".//*[contains(@id,'rowList')]"));
			if (itemsInPicgroupElement.size() > 1) {
				// verify checkbox against each item row
				if (compareCheckboxElement.size() == itemsInPicgroupElement.size()) {
					System.out.println("Number of items in picture group :" + itemsInPicgroupElement.size());
					System.out.println(
							"Number of checkbox against picture group items  :" + compareCheckboxElement.size());
				} else {
					Assert.fail("Against each item checkbox not displayed");
				}

				// verify compare button with picture group grid
				if (CommonMethods.isElementPresent(driver, By.id("picGroupCompare"))) {
					List<WebElement> compareButtonElements = driver.findElements(By.id("picGroupCompare"));
					if (compareButtonElements.size() == 2) {
						System.out.println("Found 2 compare buttons on picture group");
					} else {
						Assert.fail("Separate compare button not displaying with picture group header and footer");
					}
				} else {
					Assert.fail("Compare button not displaying on picture group");
				}
			} else if (itemsInPicgroupElement.size() == 1) {
				System.out.println("Number of items in picture group :" + compareCheckboxElement.size());
				if (CommonMethods.isElementPresent(driver, By.id("picGroupCompare"))) {
					Assert.fail("Compare button not required for 1 item.");
				}
				if (CommonMethods.isElementPresent(driver,
						By.xpath(".//*[@id='pictureGridContainer']//input[@class='checkbox']"))) {
					Assert.fail("Compare checkbox not required for 1 item.");
				}
			} else {
				Assert.fail("No items in Picture Group Grid");
			}
		} catch (Throwable e) {
			e.printStackTrace();
			Assert.fail();
		}
	}

	// GEC WEB 2.0 Verify item search result in category banner
	public static void verifyCategoryBannerSearchedItem(WebDriver driver) throws Throwable {
		try {
			// get banner category item
			if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='midsec']//div[@class='catbnr']//h2/a"))) {
				List<WebElement> itemDescriptionElements = driver
						.findElements(By.xpath(".//*[@id='midsec']//div[@class='catbnr']//h2/a"));
				for (int index = 0; index < itemDescriptionElements.size(); index++) {
					System.out.println(itemDescriptionElements.get(index).getText());
				}
			} else {
				Assert.fail("banner category item not displayed");
			}

			// Get May We Recommended items
			if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='toptensell']/div[@class='hdr']/p"))) {
				if (driver.findElement(By.xpath(".//*[@id='toptensell']/div[@class='hdr']/p")).getText().trim()
						.equalsIgnoreCase("May We Recommend")) {
					List<WebElement> itemDescriptionaMayWeRecommendElements = driver
							.findElements(By.xpath(".//*[@id='toptensell']//div[@class='info']/p/a"));
					List<WebElement> itemPriceMayWeRecommendElements = driver
							.findElements(By.xpath(".//*[@id='toptensell']//p[@class='price']"));
					for (int index = 0; index < itemDescriptionaMayWeRecommendElements.size(); index++) {
						System.out.println("Item : " + itemDescriptionaMayWeRecommendElements.get(index).getText());
						System.out.println("Price : " + itemPriceMayWeRecommendElements.get(index).getText());
					}
				} else {
					Assert.fail("May We Recommend item not displayed");
				}
			} else {
				Assert.fail("Banner category item not displayed");
			}

			// Get Our Top Selling item
			if (CommonMethods.isElementPresent(driver, By.xpath(".//div[@class='topsell']/div[@class='hdr']"))) {
				if (driver.findElement(By.xpath(".//div[@class='topsell']/div[@class='hdr']")).getText()
						.contains("Our Top Selling")) {
					List<WebElement> itemDescriptionaTopSellingdElements = driver.findElements(
							By.xpath(".//div[@class='topsell']//div[@class='info']//*[@class='title']/a"));
					List<WebElement> itemPriceTopSellingElements = driver.findElements(
							By.xpath(".//div[@class='topsell']//div[@class='prices']//*[@class='price']"));
					List<WebElement> itemReviewElements = driver
							.findElements(By.xpath(".//*[@class='topsell']//*[@class='reviews']"));
					List<WebElement> itemSoldInPkgElements = driver.findElements(
							By.xpath(".//div[@class='topsell']//div[@class='prices']//*[@class='soldpkg']"));

					for (int index = 0; index < itemDescriptionaTopSellingdElements.size(); index++) {
						System.out.println("Item : " + itemDescriptionaTopSellingdElements.get(index).getText());
						System.out.println("Price : " + itemPriceTopSellingElements.get(index).getText());
						verifyEachItemIsReviewed(driver, itemReviewElements, index);
						System.out.println(itemSoldInPkgElements.get(index).getText());
					}
				} else {
					Assert.fail("Our Top Selling item not displayed");
				}
			} else {
				Assert.fail("banner category item not displayed");
			}
		} catch (Throwable e) {
			e.printStackTrace();
			Assert.fail();
		}
	}

	// GEC WEB 2.0 Verify item search result in Grid / List
	public static void verifyGridListSearchedItem(WebDriver driver) throws Throwable {
		try {
			// Item Description
			List<WebElement> itemDescriptionElements = driver
					.findElements(By.xpath(".//*[@id='midsec']//p/a[contains(@href,'/product/itemKey/')]"));
			// Item image
			List<WebElement> itemImageElements = driver
					.findElements(By.xpath(".//*[@id='midsec']//a[contains(@href,'/product/itemKey/')]/img"));
			// get item Price
			List<WebElement> itemPriceElements = driver.findElements(By.xpath(".//*[@id='midsec']//p[@class='price']"));
			// get item seller info
			List<WebElement> itemSellerInfoElements = driver
					.findElements(By.xpath(".//*[@id='midsec']//p[@class='soldby']"));
			// get item number
			List<WebElement> itemNumberElements = driver
					.findElements(By.xpath(".//*[@id='midsec']//p[@class='itemno']"));
			// get item review
			List<WebElement> itemReviewElements = driver
					.findElements(By.xpath(".//*[@id='midsec']//*[@class='reviews']"));
			// get item compare checkbox
			List<WebElement> itemCompareCheckElements = driver
					.findElements(By.xpath(".//*[@id='midsec']//div[@class='compsel']/input[@type='checkbox']"));
			List<WebElement> itemCompareLabelElements = driver
					.findElements(By.xpath(".//*[@id='midsec']//div[@class='compsel']/label"));

			// if item not displaying in search result then failed the test
			if (itemDescriptionElements.size() == 0) {
				Assert.fail("Item not displaying in search result");
			} else {
				// verify item image count
				if (itemDescriptionElements.size() == itemImageElements.size()) {
					System.out.println("Item Image count is matched.");
				} else {
					Assert.fail("Item Image count does not matched.");
					// Assert.assertEquals(itemDescriptionElements.size(),
					// itemImageElements.size());
				}

				// verify item price count
				if (itemDescriptionElements.size() == itemPriceElements.size()) {
					System.out.println("Item  Price count is matched.");
				} else {
					Assert.fail("Item Price count does not matched.");
					// Assert.assertEquals(itemDescriptionElements.size(),
					// itemPriceElements.size());
				}

				// verify item seller info count
				if (itemDescriptionElements.size() == itemSellerInfoElements.size()) {
					System.out.println("Item Seller Info count is matched.");
				} else {
					Assert.fail("Item Seller Info count does not matched.");
					// Assert.assertEquals(itemDescriptionElements.size(),
					// itemSellerInfoElements.size());
				}

				// verify item # count
				if (itemDescriptionElements.size() == itemNumberElements.size()) {
					System.out.println("Item Number count is matched.");
				} else {
					Assert.fail("Item Number count does not matched.");
					// Assert.assertEquals(itemDescriptionElements.size(),
					// itemNumberElements.size());
				}

				// verify item # count
				if (itemDescriptionElements.size() == itemReviewElements.size()) {
					System.out.println("Item Number count is matched.");
				} else {
					Assert.fail("Item Number count does not matched.");
					// Assert.assertEquals(itemDescriptionElements.size(),
					// itemReviewElements.size());
				}

				// verify item compare check box count
				if (itemDescriptionElements.size() == itemCompareCheckElements.size()) {
					System.out.println("Item compare check box count is matched.");
				} else {
					Assert.fail("Item compare check box count does not matched.");
					// Assert.assertEquals(itemDescriptionElements.size(),
					// itemCompareCheckElements.size());
				}

				// verify item compare label count
				if (itemDescriptionElements.size() == itemCompareLabelElements.size()) {
					System.out.println("Item compare label count is matched.");
				} else {
					Assert.fail("Item compare label count does not matched.");
					// Assert.assertEquals(itemDescriptionElements.size(),
					// itemCompareLabelElements.size());
				}

				// print Item Details on console
				for (int index = 0; index < itemDescriptionElements.size(); index++) {
					// reload list
					itemDescriptionElements = driver
							.findElements(By.xpath(".//*[@id='midsec']//p/a[contains(@href,'/product/itemKey/')]"));
					itemPriceElements = driver.findElements(By.xpath(".//*[@id='midsec']//p[@class='price']"));
					itemSellerInfoElements = driver.findElements(By.xpath(".//*[@id='midsec']//p[@class='soldby']"));
					itemNumberElements = driver.findElements(By.xpath(".//*[@id='midsec']//p[@class='itemno']"));
					itemReviewElements = driver.findElements(By.xpath(".//*[@id='midsec']//p[@class='reviews']"));
					itemCompareCheckElements = driver.findElements(
							By.xpath(".//*[@id='midsec']//div[@class='compsel']/input[@type='checkbox']"));
					itemCompareLabelElements = driver
							.findElements(By.xpath(".//*[@id='midsec']//div[@class='compsel']/label"));

					// get item description
					System.out.println(itemDescriptionElements.get(index).getText());

					// get item seller info
					if (CommonMethods.isElementPresent(driver,
							By.xpath(".//*[@id='midsec']//p[@class='soldby'][" + index + 1 + "]/a"))) {
						System.out.println("MarketPlace Item");
						System.out.println("Sold By: " + driver
								.findElement(By.xpath(".//*[@id='midsec']//p[@class='soldby'][" + index + 1 + "]/a"))
								.getText());
					} else {
						System.out.println("Global Item");
						System.out.println(itemSellerInfoElements.get(index).getText());
					}

					// get item number
					System.out.println(itemNumberElements.get(index).getText());

					// get each item reviews
				    verifyEachItemIsReviewed(driver, itemReviewElements, index);
					/*
					 * boolean elementPresent; try { WebElement
					 * itemReviewedElement =
					 * itemReviewElements.get(index).findElement
					 * (By.tagName("span"));
					 * System.out.println(itemReviewedElement.getClass());
					 * elementPresent = true; } catch (NoSuchElementException e)
					 * { elementPresent = false; }
					 * 
					 * //if item not having reviews if (!elementPresent)
					 * System.out
					 * .println(itemReviewElements.get(index).getText());
					 */

					// verify compare label
					if (itemCompareLabelElements.get(index).getText().equalsIgnoreCase("compare")) {
						System.out.println("Searched item having compare label");
					} else {
						Assert.fail();
					}
				}
			}
		} catch (Throwable e) {
			e.printStackTrace();
			Assert.fail();
		}
	}

	// verify that item is reviewed
	public static void verifyEachItemIsReviewed(WebDriver driver, List<WebElement> itemReviewElements, int index) {
		try {
			// get each item reviews
			String xpathReview = ".//*[contains(@class,'rating star')]";
			String numberOfReview = null;
			boolean elementPresent;
			try {
				WebElement itemReviewedElement = itemReviewElements.get(index).findElement(By.xpath(xpathReview));
				WebElement numberOfReviewsElement = itemReviewElements.get(index).findElement(By.xpath("/a"));
				numberOfReview = numberOfReviewsElement.getText().replaceAll("(", "");
				numberOfReview = numberOfReviewsElement.getText().replaceAll(")", "");

				System.out.println("Star Ratings : " + itemReviewedElement.getClass());
				System.out.println("Number of Reviews : " + numberOfReview);

				elementPresent = true;
			} catch (NoSuchElementException e) {
				elementPresent = false;
			}

			// if item not having reviews
			if (!elementPresent) {
				System.out.println(itemReviewElements.get(index).getText());
			}
		} catch (Throwable e) {
			e.printStackTrace();
			Assert.fail();
		}
	}

	// GEC WEB 2.0 - for user login
	public static void userLogIn(WebDriver driver) throws Throwable {
		try {
			// if user is log in then logout that user
			userLogout(driver);

			// Click on Log in button on home page
			Reporter.log(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginclick"));
			driver.findElement(By.linkText("Log In")).click();

			CommonMethods.waitForPageLoaded(driver);

			// Enter user mail or id
			new WebDriverWait(driver, Duration.ofSeconds(30))
					.until(ExpectedConditions.visibilityOfElementLocated(By.id("memberUsername")));
			Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterusername") + " : "
					+ _userProp.getString("userid"));
			driver.findElement(By.id("memberUsername")).clear();
			driver.findElement(By.id("memberUsername")).sendKeys(_userProp.getString("userid").toLowerCase());
			// Enter user password
			Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterpassword") + " : "
					+ _userProp.getString("password"));
			driver.findElement(By.id("memberPassword")).clear();
			driver.findElement(By.id("memberPassword")).sendKeys(_userProp.getString("password"));

			// click on sign in button
			Reporter.log(PropertyLoader.getInstance().getProperty("account.login.clicksigninbutton"));
			driver.findElement(By.xpath(".//*[@id='midsec']//input[contains(@class, 'signin')]")).click();
			// Verify if the error alert is present or not.
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
				wait.until(ExpectedConditions.alertIsPresent());
				Reporter.log("Clicking on the error alert");
				driver.switchTo().alert().accept();
			} catch (Throwable e) {
				System.out.println("Testing further.");
			}
			CommonMethods.waitForPageLoaded(driver);
		} catch (Throwable e) {
			log.error(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginerror"));
			//logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginerror"));
			Assert.fail();
		}
	}

	// GEC WEB 2.0 - for user login as per user type
	public static void userLogIn(WebDriver driver, String userType) throws Throwable {
		try {
			// if user is log in then logout that user
			userLogout(driver);

			// Click on Log in button on home page
			Reporter.log(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginclick"));
			// driver.findElement(By.linkText("Log In")).click();
			driver.findElement(By.xpath(PropertyLoader.getInstance().getProperty("account.login.xpath")))
					.click();

			CommonMethods.waitForPageLoaded(driver);
			if (userType != null) {
				// Click on Log in button on home page
				Reporter.log(
						PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginusertype") + userType);
				if (userType.equalsIgnoreCase("BusinessUser")) {
					// Enter user mail or id
					new WebDriverWait(driver, Duration.ofSeconds(30))
							.until(ExpectedConditions.visibilityOfElementLocated(By.id("memberUsername")));
					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterusername") + " : "
							+ _userProp.getString("businessuser_userid"));
					driver.findElement(By.id("memberUsername")).clear();
					driver.findElement(By.id("memberUsername"))
							.sendKeys(_userProp.getString("businessuser_userid").toLowerCase());
					// Enter user password
					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterpassword") + " : "
							+ _userProp.getString("businessuser_password"));
					driver.findElement(By.id("memberPassword")).clear();
					driver.findElement(By.id("memberPassword")).sendKeys(_userProp.getString("businessuser_password"));
				} else if (userType.equalsIgnoreCase("IndividualUser")) {
					// Enter user mail or id
					new WebDriverWait(driver, Duration.ofSeconds(30))
							.until(ExpectedConditions.visibilityOfElementLocated(By.id("memberUsername")));
					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterusername") + " : "
							+ _userProp.getString("individualuser_userid"));
					driver.findElement(By.id("memberUsername")).clear();
					driver.findElement(By.id("memberUsername"))
							.sendKeys(_userProp.getString("individualuser_userid").toLowerCase());
					// Enter user password
					Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterpassword") + " : "
							+ _userProp.getString("individualuser_password"));
					driver.findElement(By.id("memberPassword")).clear();
					driver.findElement(By.id("memberPassword"))
							.sendKeys(_userProp.getString("individualuser_password"));
				} else {
					log.error(PropertyLoader.getInstance()
							.getProperty("CommonMethodsfunctional.login.usertypenotmatcherror"));
					//logErrorToReporter();
					Reporter.log("Failure cause:- " + PropertyLoader.getInstance()
							.getProperty("CommonMethodsfunctional.login.usertypenotmatcherror"));
					Assert.fail();
				}

				// click on sign in button
				Reporter.log(PropertyLoader.getInstance().getProperty("account.login.clicksigninbutton"));
				driver.findElement(By.xpath(".//*[@id='midsec']//input[contains(@class, 'signin')]")).click();
				// Verify if the error alert is present or not.
				try {
					WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
					wait.until(ExpectedConditions.alertIsPresent());
					Reporter.log("Clicking on the error alert");
					driver.switchTo().alert().accept();
				} catch (Throwable e) {
					System.out.println("Testing further.");
				}
			} else
				userLogIn(driver);

			CommonMethods.waitForPageLoaded(driver);
		} catch (Throwable e) {
			log.error(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginerror"));
			//logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginerror"));
			Assert.fail();
		}
	}

	// GEC WEB 2.0 - for user logout

	public static void userLogout(WebDriver driver) throws Throwable {
		try {
			Reporter.log(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.logoutloggedinuser"));
			// if user is log in then logout that user
			// driver.navigate().refresh();
			driver
					.findElement(By.xpath(PropertyLoader.getInstance().getProperty("homepage_headerlogo_xpath")))
					.click();

			if (CommonMethods.isElementPresent(driver, By.linkText("Log Out"))) {
				driver.findElement(By.linkText("Log Out")).click();
				CommonMethods.waitForPageLoaded(driver);
			}
			// }
		} catch (Throwable e) {
			log.error(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.logouterror"));
			//logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.logouterror"));
			Assert.fail();
		}
	}

	public static void userDefinedLogin(WebDriver driver, String... userNameAndPassword) throws Throwable {
		try {

			if (userNameAndPassword.length == 0) {
				// if user is log in then logout that user
				userLogout(driver);

				// Click on Log in button on home page
				driver.findElement(By.linkText("Log In")).click();

				CommonMethods.waitForPageLoaded(driver);

				// Enter user mail or id
				Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterusername") + " : "
						+ _userProp.getString("userid"));
				driver.findElement(By.id("memberUsername")).clear();
				driver.findElement(By.id("memberUsername")).sendKeys(_userProp.getString("userid").toLowerCase());
				// Enter user password
				Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterpassword") + " : "
						+ _userProp.getString("password"));
				driver.findElement(By.id("memberPassword")).clear();
				driver.findElement(By.id("memberPassword")).sendKeys(_userProp.getString("password"));

			} else if (userNameAndPassword.length == 2) {
				// if user is log in then logout that user
				userLogout(driver);

				// Click on Log in button on home page
				driver.findElement(By.linkText("Log In")).click();

				CommonMethods.waitForPageLoaded(driver);

				// Enter user mail or id
				Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterusername")
						+ userNameAndPassword[0]);
				driver.findElement(
						By.id(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginpageusername.id")))
						.clear();
				driver.findElement(
						By.id(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginpageusername.id")))
						.sendKeys(userNameAndPassword[0]);

				// Enter user password
				Reporter.log(PropertyLoader.getInstance().getProperty("account.login.enterpassword")
						+ userNameAndPassword[1]);
				driver.findElement(
						By.id(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginpagepassword.id")))
						.clear();
				driver.findElement(
						By.id(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginpagepassword.id")))
						.sendKeys(userNameAndPassword[1]);
			} else if (userNameAndPassword.length == 1) {
				//logErrorToReporter();
				Reporter.log(PropertyLoader.getInstance().getProperty("account.login.usernamepassworderror"));
				Assert.fail();
			}
			// click on sign in button
			Reporter.log(PropertyLoader.getInstance().getProperty("account.login.clicksigninbutton"));
			driver.findElement(By.xpath(".//*[@id='midsec']//input[contains(@class, 'signin')]")).click();
			// Verify if the error alert is present or not.
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
				wait.until(ExpectedConditions.alertIsPresent());
				Reporter.log("Clicking on the error alert");
				driver.switchTo().alert().accept();
			} catch (Throwable e) {
				System.out.println("Testing further.");
			}
			CommonMethods.waitForPageLoaded(driver);
			clearCart(driver);
		} catch (Throwable e) {
			log.error(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginerror"));
			//logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loginerror"));
			Assert.fail();
		}
	}

	// GEC WEB 2.0 - Verify breadcrumbs text
	public static boolean isBreadcrumbsMatched(WebDriver driver, String expectedBreadcrumbsText) {
		// WebElement elementBreadcrumb =
		// driver.findElement(By.xpath(".//*[@id='tab_body']//div[@class='breadcrumbs']"));
		WebElement elementBreadcrumb = driver.findElement(By.className("breadcrumbs"));

		if (elementBreadcrumb.getText().contains(expectedBreadcrumbsText)) {
			return true;
		} else {
			return false;
		}
	}

	// Wait for image load
	public static void waitForImageLoaded(WebDriver driver, final WebElement imageElement) {
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver driver) {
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
		try {
			wait.until(expectation);
		} catch (Throwable error) {
			// Assert.assertFalse(false,"Timeout waiting for Page Load Request
			// to complete.");
		}
	}

	public boolean isImageLoaded(WebDriver driver, WebElement imageElement) {
		Boolean isImageLoaded = (Boolean) ((JavascriptExecutor) driver).executeScript(
				"return arguments[0].complete && typeof arguments[0].naturalWidth != \"undefined\" && arguments[0].naturalWidth > 0",
				imageElement);
		if (isImageLoaded) {
			log.info("Image is present");
		} else {
			log.error("Image is not present");
		}
		Assert.fail();
		return isImageLoaded;
	}

	// Wait for city combo load
	public static void waitForComboLoad(WebDriver driver, final String previousText, final WebElement selectElement) {
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver driver) {
				// return
				// ((JavascriptExecutor)driver).executeScript("return
				// document.readyState").equals("complete");
				List<WebElement> optioElement = selectElement.findElements(By.tagName("option"));
				String optionText = optioElement.get(1).getText();
				// System.out.println(updatedText);
				return !optionText.equals(previousText);
			}
		};
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			wait.until(expectation);
		} catch (Throwable error) {
			// Assert.assertFalse(false,"Timeout waiting for Combo Load Request
			// to complete.");
		}
	}

	public static void openUserAccountPage(WebDriver driver) {
		try {
			Actions action = new Actions(driver);
			WebElement elementAccountMenu = driver.findElement(By.id("accountMenuImage"));
			action.moveToElement(elementAccountMenu);
			action.perform();
			// Wait until user account page open
			WebElement elementMoveToAccountButton = (new WebDriverWait(driver, Duration.ofSeconds(30)))
					.until(ExpectedConditions.elementToBeClickable(
							By.xpath(".//*[@id='headerAccountMenu']//a/img[@alt='Go to your account']")));
			action.moveToElement(elementMoveToAccountButton);
			action.click();
			action.perform();
			CommonMethods.waitForPageLoaded(driver);
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}

	// // GEC Web 2.0 Item search and add to cart
	// public static void addtocart(WebDriver driver, String sheetname) {
	// try {
	// // Start reading test data from excel file
	// ReadExcelTestData testdata = new ReadExcelTestData(filepath, sheetname);
	//
	// valuefromExcel = testdata.getDatafromXL2(filepath, sheetname);
	//
	// boolean exitvar = false;
	// File inputWorkbook = new File(filepath);
	// Workbook w = null;
	// w = Workbook.getWorkbook(inputWorkbook);
	// Sheet sheet = w.getSheet(sheetname);
	// int rowCount = sheet.getRows();
	//
	// for (int y = 1; y < rowCount; y++) {
	//
	// Cell cell = sheet.getCell(0, y);
	// if (cell.getContents().equalsIgnoreCase("END")) {
	// exitvar = true;
	// break;
	// }
	// if (exitvar) {
	// break;
	// }
	//
	// try {
	// // Locate textbox to enter item code
	// final WebElement searchInputText = (new WebDriverWait(driver,
	// Duration.ofSeconds(30)))
	// .until(ExpectedConditions.visibilityOfElementLocated(By.id("searchInput")));
	//
	// searchInputText.clear();
	//
	// // Wait for search input not clear field
	// WebDriverWait clearFieldWait = new WebDriverWait(driver,
	// Duration.ofSeconds(30));
	// ExpectedCondition<Boolean> conditionToCheck = new
	// ExpectedCondition<Boolean>() {
	// @Override
	// public Boolean apply(WebDriver input) {
	// return (searchInputText.getText().length() == 0);
	// }
	// };
	// clearFieldWait.until(conditionToCheck);
	//
	// searchInputText.sendKeys(valuefromExcel[0][y]);
	//
	// /*
	// * //Press Enter key to search item Actions builder = new
	// * Actions(driver); builder.sendKeys( searchInputText,
	// * Keys.ENTER).sendKeys(Keys.RETURN); Action
	// * submitTheTransperentButton = builder.build();
	// * submitTheTransperentButton.perform();
	// */
	//
	// // Wait
	// CommonMethods.waitForPageLoaded(driver);
	//
	// /*
	// * //Locate SEARCH button and click WebElement
	// * searchBtnElement = (new WebDriverWait(driver,
	// Duration.ofSeconds(30)))
	// * .until(ExpectedConditions.elementToBeClickable(By.xpath(
	// * ".//*[@id='searchResult']//input[@title='Search']")));
	// * searchBtnElement.click();
	// */
	//
	// // click on Search button
	// driver.findElement(By.xpath(".//*[@id='searchForm']//input[contains(@class,'search_nav')]"))
	// .click();
	// // After search verify that items are found in search result
	// // and get the result
	// // System.out.println("Search item for :
	// // "+valuefromExcel[0][y]);
	//
	// // verify search result is present
	// if (CommonMethods.isElementPresent(driver,
	// By.xpath(".//*[@id='midsec']//*[@class='title']/a"))) {
	// List<WebElement> searchedItemTitle = driver
	// .findElements(By.xpath(".//*[@id='midsec']//*[@class='title']/a"));
	//
	// // click on searched item title
	// for (int i = 0; i < searchedItemTitle.size();) {
	// WebElement searchedItem = searchedItemTitle.get(i);
	// searchedItem.click();
	// // Product details
	// if (CommonMethods.isElementPresent(driver,
	// By.xpath(".//*[@id='midsec']//*[@id='details']"))) {
	// System.out.println("Search result displaying in product details");
	// driver.findElement(By.id("itemQty_disp")).clear();
	// driver.findElement(By.id("itemQty_disp")).sendKeys(valuefromExcel[1][y]);
	// driver.findElement(By.id("cartProdDetail")).click();
	// }
	// // picture group
	// else if (CommonMethods.isElementPresent(driver,
	// By.id("pictureGroupMainContainer"))) {
	// System.out.println("Search result displaying in Picture Group");
	//
	// // click on input quantity text field
	// Actions action = new Actions(driver);
	// List<WebElement> elementInputQuantity = driver
	// .findElements(By.xpath(".//*[contains(@id, 'quantityList_disp_')]"));
	// action.clickAndHold(elementInputQuantity.get(0));
	// action.sendKeys(valuefromExcel[1][y]);
	// action.perform();
	//
	// // Wait until picture group input quantity add
	// // on open
	// WebElement elementAddToCartPopup = (new WebDriverWait(driver,
	// Duration.ofSeconds(30))).until(
	// ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='addons_popup']")));
	// action.moveToElement(elementAddToCartPopup);
	// action.click();
	// action.perform();
	// CommonMethods.waitForPageLoaded(driver);
	//
	// } else {
	// System.out.println("------------------------------------");
	// // Assert.fail();
	// }
	// // Wait until Add to Cart Continue Shopping popup
	// // open
	// WebElement elementAddToCartPopup = (new WebDriverWait(driver,
	// Duration.ofSeconds(30)))
	// .until(ExpectedConditions.elementToBeClickable(By
	// .xpath(".//*[@id='addToCart_popUp']//*[contains(@class,'continueShop')]")));
	// elementAddToCartPopup.click();
	// }
	// }
	// } catch (Throwable e) {
	// e.printStackTrace();
	// // Assert.fail();
	// }
	// }
	// } catch (Throwable e) {
	// e.printStackTrace();
	// // Assert.fail();
	// }
	// }

	// GEC Web 2.0 forcely empty the cart
	public static void emptyCart(WebDriver driver) {
		// Click on Shopping Cart link
		driver.findElement(By.xpath(".//*[@id='global']//a[text()='View Cart']")).click();
		CommonMethods.waitForPageLoaded(driver);
		/*
		 * if cart is not empty below code will empty the cart, but for new
		 * session cart is always empty only
		 */
		// Check for Update Cart form is available
		if (CommonMethods.isElementPresent(driver, By.id("cartUpdateForm"))) {
			// Create a list of Delete button to remove all items
			List<WebElement> deleteViewCartLinks = driver.findElements(By.xpath(".//*[contains(@id,'cartDelete')]"));

			for (int index = 0; index < deleteViewCartLinks.size(); index++) {
				// reload list
				deleteViewCartLinks = driver.findElements(By.xpath(".//*[contains(@id,'cartDelete')]"));
				// click on delete link
				deleteViewCartLinks.get(index).click();
				// wait for invisibility of masking screen
				(new WebDriverWait(driver, Duration.ofSeconds(30)))
						.until(ExpectedConditions.invisibilityOfElementLocated(By.id("mask")));
			}

			/*
			 * //create a list of text input List<WebElement>
			 * inputQuantitiesViewCart = driver.findElements(By.xpath(
			 * ".//*[@id='cartUpdateForm']//input[@name='quantities']"));
			 * 
			 * for (int index = 0; index < inputQuantitiesViewCart.size();
			 * index++) { //reload list inputQuantitiesViewCart =
			 * driver.findElements
			 * (By.xpath(".//*[contains(@id,'cartDelete')]")); //click on delete
			 * link inputQuantitiesViewCart.get(index).clear();
			 * inputQuantitiesViewCart.get(index).sendKeys("0"); }
			 * 
			 * driver.findElement(By.id("cartUpd")).click();
			 * 
			 * //wait for invisibility of masking screen (new
			 * WebDriverWait(driver, 30))
			 * .until(ExpectedConditions.invisibilityOfElementLocated
			 * (By.id("mask")));
			 */
			if (CommonMethods.isElementPresent(driver, By.id("emptyCart"))) {
				System.out.println("All items deleted from cart");
			} else {
				Assert.fail("All items not deleted from cart");
				// System.out.println("All items not deleted from cart");
			}
		}
	}

	// GEC Web 2.0 check for any ForeSee dialog is present on page
	public boolean checkForForeSeeDialog(WebDriver driver) {
		if (CommonMethods.isElementPresent(driver, By.id("fsrOverlay"))) {
			driver.findElement(By.xpath(".//*[@id='fsrOverlay']//a[@class='fsrDeclineButton']")).click();
			Reporter.log("***Test failed due to FORESEE dialog : Click on \"No thanks\" button***");
			// wait till invisibility of FORESEE dialog
			WebDriverWait waitForDialogClose = new WebDriverWait(driver, Duration.ofSeconds(30));
			waitForDialogClose.until(ExpectedConditions.invisibilityOfElementLocated(By.id("fsrOverlay")));
			driver.navigate().refresh();
			CommonMethods.waitForPageLoaded(driver);
			/*
			 * try { waitForDialogClose.until(ExpectedConditions.
			 * invisibilityOfElementLocated(By.id("fsrOverlay"))); } catch
			 * (TimeoutException e) { e.printStackTrace(); }
			 */
			return true;
		}
		return false;
	}

	// public static void addtocartMPPItem(WebDriver driver, String sheetname) {
	// // Locate textbox to enter item code
	// driver.findElement(By.id("searchInput")).clear();
	// try {
	// // Start reading test data from excel file
	// ReadExcelTestData testdata = new ReadExcelTestData(filepath, sheetname);
	// valuefromExcel = testdata.getDatafromXL2(filepath, sheetname);
	//
	// boolean exitvar = false;
	// File inputWorkbook = new File(filepath);
	// Workbook w = null;
	// w = Workbook.getWorkbook(inputWorkbook);
	// Sheet sheet = w.getSheet(sheetname);
	// int rowCount = sheet.getRows();
	//
	// for (int y = 1; y < rowCount; y++) {
	//
	// Cell cell = sheet.getCell(0, y);
	// if (cell.getContents().equalsIgnoreCase("END")) {
	// exitvar = true;
	// break;
	// }
	// if (exitvar) {
	// break;
	// }
	//
	// try {
	// // Locate textbox to enter item code
	// WebElement searchInputText = (new WebDriverWait(driver,
	// Duration.ofSeconds(30)))
	// .until(ExpectedConditions.visibilityOfElementLocated(By.id("searchInput")));
	//
	// searchInputText.clear();
	// searchInputText.sendKeys(valuefromExcel[0][y]);
	//
	// // Press Enter key to search item
	// Actions builder = new Actions(driver);
	// builder.sendKeys(searchInputText, Keys.ENTER).sendKeys(Keys.RETURN);
	// Action submitTheTransperentButton = builder.build();
	// submitTheTransperentButton.perform();
	//
	// // Wait
	// CommonMethods.waitForPageLoaded(driver);
	//
	// /*
	// * //Locate SEARCH button and click WebElement
	// * searchBtnElement = (new WebDriverWait(driver,
	// Duration.ofSeconds(30)))
	// * .until(ExpectedConditions.elementToBeClickable(By.xpath(
	// * ".//*[@id='searchResult']//input[@title='Search']")));
	// * searchBtnElement.click();
	// */
	//
	// // After search verify that items are found in search result
	// // and get the result
	// System.out.println("Search item for : " + valuefromExcel[0][y]);
	// if (CommonMethods.isElementPresent(driver,
	// By.xpath(".//*[@id='globalContent']"))) {
	// if (CommonMethods.isElementPresent(driver,
	// By.xpath(".//*[@id='globalContent']//a[contains(@href,'/sellerListing')]")))
	// {
	// driver.findElement(
	// By.xpath(".//*[@id='globalContent']//a[contains(@href,'/sellerListing')]")).click();
	// // Create a list of sellers
	// List<WebElement> elementSellersNameList = driver
	// .findElements(By.xpath(".//*[@id='tilesContent']//*[@class='mpseller']"));
	// // Create a list of sellers - add to cart
	// List<WebElement> elementSellersAddToCartList = driver.findElements(
	// By.xpath(".//*[@id='tilesContent']//a/img[contains(@src,'img/btn_addcart.gif')]"));
	//
	// for (int index = 0; index < elementSellersNameList.size(); index++) {
	// // reload list to avoid
	// // StaleElementReferenceException
	// elementSellersNameList = driver
	// .findElements(By.xpath(".//*[@id='tilesContent']//*[@class='mpseller']"));
	// if
	// (!elementSellersNameList.get(index).getText().contains("globalindustrial.com"))
	// {
	// // reload list to avoid
	// // StaleElementReferenceException
	// elementSellersAddToCartList = driver.findElements(By.xpath(
	// ".//*[@id='tilesContent']//a/img[contains(@src,'img/btn_addcart.gif')]"));
	// System.out.println("Seller selected" +
	// elementSellersNameList.get(index).getText());
	// elementSellersAddToCartList.get(index).click();
	// break;
	// }
	// }
	// } else {
	// // String searchItemPrice = null;
	// // Input Quantity in first item from search result
	// List<WebElement> itemlistInputQuantity = driver.findElements(
	// By.xpath(".//*[@id='globalContent']//input[contains(@id,'quantityList')]"));
	// // store price of item
	// // List<WebElement> itemlistPrice =
	// //
	// driver.findElements(By.xpath(".//*[@id='globalContent']//*[@class='price_red']"));
	// // Click on Add to Cart button of first item from
	// // search result
	// List<WebElement> buttonlistAddCart = driver.findElements(
	// By.xpath(".//*[@id='globalContent']//a[contains(@href,'addItemToCart')]"));
	//
	// for (int i = 0; i < itemlistInputQuantity.size();) {
	// WebElement inputQuantitywithFirst = itemlistInputQuantity.get(i);
	// inputQuantitywithFirst.clear();
	// inputQuantitywithFirst.sendKeys(valuefromExcel[1][y]);
	//
	// // searchItemPrice =
	// // itemlistPrice.get(i).getText();
	// buttonlistAddCart.get(i).click();
	//
	// // wait
	// CommonMethods.waitForPageLoaded(driver);
	//
	// // Wait until floating shopping cart with
	// // checkout button not visible
	// WebDriverWait waitFloatingCartCheckout = new WebDriverWait(driver, 100);
	// try {
	// waitFloatingCartCheckout.until(ExpectedConditions.elementToBeClickable(By.xpath(
	// ".//*[@id='floatingCartForm']//a[contains(@href,'checkoutFloatingCart')]")));
	// } catch (TimeoutException e) {
	// e.printStackTrace();
	// }
	//
	// // close floating cart
	// if (CommonMethods.isElementPresent(driver, By.xpath(
	// ".//*[@id='floatingCartForm']//img[contains(@src,
	// '/img/float_cart_close.gif')]"))) {
	// driver.findElement(By
	// .xpath(".//*[@id='floatingCartForm']//img[contains(@src,
	// '/img/float_cart_close.gif')]"))
	// .click();
	//
	// // before search of next item wait till the
	// // floating cart not get closed
	// WebDriverWait waitfloatingCartFormClosed = new WebDriverWait(driver,
	// Duration.ofSeconds(30));
	// try {
	// // waitfloatingCartFormClosed.until(
	// //
	// ExpectedConditions.invisibilityOfElementLocated(By.xpath(".//*[@id='floatingCartBody']//*[@class='float_cart_hdr']")));
	// waitfloatingCartFormClosed
	// .until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(
	// ".//*[@id='floatingCartForm']//img[contains(@src,
	// '/img/float_cart_close.gif')]")));
	// } catch (TimeoutException e) {
	// driver.navigate().refresh();
	// CommonMethods.waitForPageLoaded(driver);
	// e.printStackTrace();
	// }
	// System.out.println("floating cart closed");
	// }
	//
	// break;
	// }
	// }
	// } else {
	// System.out.println(" : " + driver
	// .findElement(By.xpath(".//*[@id='tilesContent']//td[@class='filing_hdr']")).getText());
	//
	// }
	// } catch (Throwable e) {
	// e.printStackTrace();
	// // Assert.fail();
	// }
	// }
	// } catch (Throwable e) {
	// e.printStackTrace();
	// // Assert.fail();
	// }
	// }

	// GEC WEB 2.0
	// Navigate to view cart and checkout the items
	public static void checkout(WebDriver driver) {
		// Click on Shopping Cart link
		driver.findElement(By.partialLinkText("View Cart")).click();
		CommonMethods.waitForPageLoaded(driver);

		// Checkout button click
		if (CommonMethods.isElementPresent(driver, By.id("cartCheckout"))) {
			driver.findElement(By.id("cartCheckout")).click();

			CommonMethods.waitForPageLoaded(driver);

			if (CommonMethods.isElementPresent(driver, By.id("memberUsername"))) {
				// Enter user mail or id
				driver.findElement(By.id("memberUsername")).clear();
				driver.findElement(By.id("memberUsername")).sendKeys(_userProp.getString("userid").toLowerCase());
				// Enter user password
				driver.findElement(By.id("memberPassword")).clear();
				driver.findElement(By.id("memberPassword")).sendKeys(_userProp.getString("password").toLowerCase());

				driver.findElement(By.xpath(".//*[@id='midsec']//a[contains(@class, 'continue')]")).click();
				System.out.println("User login successfully");
			} else {
				System.out.println("User already login");
			}

			// verify "/checkout/member" is present
			if (CommonMethods.isElementPresent(driver, By.id("checkoutMemberForm"))) {
				System.out.println("/checkout/member");
		       newcardCheckoutMemberEnterFormDetails(driver);

				// wait for Choose This Address form with button
				WebElement chooseThisAddress = (new WebDriverWait(driver, Duration.ofSeconds(30)))
						.until(ExpectedConditions.visibilityOfElementLocated(
								By.xpath(".//*[@id='bboxContents']//a/img[@alt='Choose This Address']")));

				if (CommonMethods.isElementPresent(driver,
						By.xpath(".//*[@id='bboxContents']//a/img[@alt='Choose This Address']"))) {
					chooseThisAddress.click();
					System.out.println("Address selected");
				}
				// Wait for page load
				CommonMethods.waitForPageLoaded(driver);
				if (CommonMethods.isElementPresent(driver, By.id("checkoutViewForm"))) {
					driver.findElement(By.id("truckShipmentTerms")).click();
					driver.findElement(By.id("globalTerms")).click();
					driver.findElement(By.id("completeOrderEnabled")).click();
				}
			}
			// verify "/checkout/view" is present
			else if (CommonMethods.isElementPresent(driver, By.id("checkout_body"))) {
				System.out.println("/checkout/view");
				// Enter security ID or select payment method
				checkoutSelectPaymentMethod(driver);
				// .//*[@id='checkout_body']//*[@class='actinfo']/li[3]

				// wait for page load
				CommonMethods.waitForPageLoaded(driver);

				// wait until page not load with complete button
				(new WebDriverWait(driver, Duration.ofSeconds(30)))
						.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkoutViewForm")));

				// WebElement completeOrderButton =
				(new WebDriverWait(driver, Duration.ofSeconds(30))).until(ExpectedConditions
						.visibilityOfElementLocated(By.xpath(".//*[@id='completeOrderEnabled']/a/img")));

				// Select I Agree checkbox
				iAgreeCompleteOrder(driver);

				// Get order number
				if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@class='order_no']"))) {
					System.out.println("Order # :" + driver.findElement(By.xpath(".//*[@class='order_no']")).getText());
				}

				// verify any error message on checkout view
				else if (CommonMethods.isElementPresent(driver, By.xpath(".//*[@id='customErrMsg']/span"))) {
					Assert.fail(driver.findElement(By.xpath(".//*[@id='customErrMsg']/span")).getText());
				}
			}

		} else {
			Assert.fail("checkout button not found");
		}
	}

	// GEC Web 2.0 check I Agree check boxes
	public static void iAgreeCompleteOrder(WebDriver driver) {
		if (CommonMethods.isElementPresent(driver, By.id("truckShipmentTerms"))) {
			driver.findElement(By.id("truckShipmentTerms")).click();
		}

		driver.findElement(By.id("globalTerms")).click();

		CommonMethods.waitForPageLoaded(driver);
	}

	// GEC Web 2.0 verify is element is read only
	public static boolean isElemntDisabledAndReadOnly(WebElement element) {
		String isElemntReadOnly = element.getAttribute("readonly");
		String isElemntDisabled = element.getAttribute("disabled");
		if (isElemntReadOnly.equalsIgnoreCase("readonly") || isElemntDisabled.equalsIgnoreCase("disabled")) {
			return true;
		} else {
			return false;
		}
	}

	// GEC Web 2.0 select payment method on checkout/view form
	public static void checkoutSelectPaymentMethod(WebDriver driver) {
		try {
			if (CommonMethods.isElementPresent(driver, By.id("CCSIdOnReviewScreen"))) {
				driver.findElement(By.id("CCSIdOnReviewScreen")).sendKeys(_checkoutProp.getString("cardsecurityid"));

			} else if (driver.findElement(By.xpath(".//*[@id='checkout_body']//*[@class='actinfo']/li[3]")).getText()
					.contains("SELECT A PAYMENT METHOD")) {
				// Click edit button of Payment Method
				driver.findElement(By.id("editPaymentMethod")).click();
				// wait till payment method popup not opened
				(new WebDriverWait(driver, Duration.ofSeconds(30)))
						.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(
								".//*[@id='paymentMethodUpdateForm']//*[@id='applyChangeBtn']/input[contains(@class,'update')]")));
				// verify card fields are blank

				// verify selected / default value of "Saved Methods"
				Select selectSavedMethod = new Select(driver.findElement(By.id("accountPaymentKey")));
				if (selectSavedMethod.getFirstSelectedOption().getText().equalsIgnoreCase("Create New Card")) {
					System.out.println("not default card is selected");
				} else {
					Assert.fail("Unknown card is displayed");
				}

				// verify card holder name is blank
				WebElement elementCardholderName = driver.findElement(By.id("creditCardName"));
				if (isElemntDisabledAndReadOnly(elementCardholderName)) {
					System.out.println("Cardholder Name is disabled");
				} else {
					Assert.fail("Cardholder Name is not disabled");
				}

				// verify card type is blank
				WebElement elementCardType = driver.findElement(By.id("creditCardType"));
				if (isElemntDisabledAndReadOnly(elementCardType)) {
					System.out.println("Card Type Name is disabled");
				} else {
					Assert.fail("Card Type Name is not disabled");
				}

				// verify credit card number is blank
				WebElement elementCreditCardNumber = driver.findElement(By.id("creditCardType"));
				if (isElemntDisabledAndReadOnly(elementCreditCardNumber)) {
					System.out.println("Credit Card Number is disabled");
				} else {
					Assert.fail("Credit Card Number is not disabled");
				}

				// verify Credit Card Exp Month is blank
				WebElement elementCreditCardExpMonth = driver.findElement(By.id("creditCardExpMonth"));
				if (isElemntDisabledAndReadOnly(elementCreditCardExpMonth)) {
					System.out.println("Credit Card Exp Month is disabled");
				} else {
					Assert.fail("Credit Card Exp Month is not disabled");
				}

				// verify Credit Card Exp Year is blank
				WebElement elementCreditCardExpYear = driver.findElement(By.id("creditCardExpYear"));
				if (isElemntDisabledAndReadOnly(elementCreditCardExpYear)) {
					System.out.println("Credit Card Exp Year is disabled");
				} else {
					Assert.fail("Credit Card Exp Year is not disabled");
				}

				// verify Credit Card Exp Year is blank
				WebElement elementSaveCardFlag = driver.findElement(By.id("saveCardFlag"));
				if (isElemntDisabledAndReadOnly(elementSaveCardFlag)) {
					System.out.println("Save Card Flag is disabled");
				} else {
					Assert.fail("Save Card Flag is not disabled");
				}

				// select value form dropdown "Create New Card"
				Select selectCard = new Select(driver.findElement(By.id("accountPaymentKey")));
				selectCard.selectByVisibleText("Create New Card");
				// selectCreditCard(driver, "Create New Card");

				// Wait until credit card fields not visible
				WebDriverWait waitforVisibleCCFields = new WebDriverWait(driver, Duration.ofSeconds(30));
				try {
					waitforVisibleCCFields
							.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='creditCardName']")));
				} catch (TimeoutException e) {
					e.printStackTrace();
				}

				// Enter card holder name
				driver.findElement(By.xpath(".//*[@id='creditCardName']")).clear();
				driver.findElement(By.xpath(".//*[@id='creditCardName']"))
						.sendKeys(_checkoutProp.getString("cardholdername"));
				// select card type
				Select selectCardType = new Select(driver.findElement(By.xpath(".//*[@id='creditCardType']")));
				selectCardType.selectByVisibleText(_checkoutProp.getString("cardtype"));
				// Enter card number
				driver.findElement(By.xpath(".//*[@id='creditCardNumber']")).clear();
				driver.findElement(By.xpath(".//*[@id='creditCardNumber']"))
						.sendKeys(_checkoutProp.getString("cardnumber"));
				// Select expiry date - month
				// Select selectCardExpMonth = new
				// Select(driver.findElement(By.xpath(".//*[@id='creditCardExpMonth']")));
				selectCardType.selectByVisibleText(_checkoutProp.getString("expirydatemonth"));
				// Select expiry date - year
				// Select selectCardExpYear = new
				// Select(driver.findElement(By.xpath(".//*[@id='creditCardExpYear']")));
				selectCardType.selectByVisibleText(_checkoutProp.getString("expirydateyear"));
				// Enter card security id
				driver.findElement(By.xpath(".//*[@id='creditCardSecurityId']")).clear();
				driver.findElement(By.xpath(".//*[@id='creditCardSecurityId']"))
						.sendKeys(_checkoutProp.getString("cardsecurityid"));

				// Click on Update button of Edit payment method
				driver.findElement(By.xpath(".//*[@id='applyChangeBtn']/input[contains(@class,'update')]")).click();

			} else {
				Assert.fail();
			}
		} catch (Throwable e) {
			e.printStackTrace();
		}

	}

	// GEC Web 2.0 Verify Prepay on Complete Order on checkout/view form
	public static void verifyPrepayCheckoutCompleteOrder(WebDriver driver) {
		try {
			// truckShipmentTermsAlert
			// truckShipmentTerms
			if (CommonMethods.isElementPresent(driver, By.id("divPrepay"))) {
				// Verify shipping prices : Ground, Second Day, Next day Air
				List<WebElement> elemntShippingMethodLabels = driver
						.findElements(By.xpath(".//*[@id='divPrepay']//label[contains(@for, 'shippingMethod')]"));
				List<WebElement> elemntShippingMethodPrices = driver
						.findElements(By.xpath(".//*[@id='divPrepay']//*[contains(@id, 'shippingMethodPrice')]"));

				if (CollectionUtils.isNotEmpty(elemntShippingMethodLabels)
						&& CollectionUtils.isNotEmpty(elemntShippingMethodPrices)) {
					if (elemntShippingMethodLabels.size() == elemntShippingMethodPrices.size()) {
						final String shippingAndHandlingOrderSummary = 
								getShippingAndHandlingOrderSummary(driver);
						// verify default selected shipping value with order
						// summary shipping
						if (elemntShippingMethodPrices.get(0).getText().trim()
								.equals(shippingAndHandlingOrderSummary)) {
							System.out.println("Order summary displaying default selected shipping value");
						} else {
							Assert.fail("Order summary not displaying default selected shipping value");
						}

						// verify if shipping prices available more than one
						if (CommonMethods.isElementPresent(driver,
								By.xpath(".//*[@id='divPrepay']//input[@type= 'radio']"))) {
							List<WebElement> elemntShippingMethodRadios = driver
									.findElements(By.xpath(".//*[@id='divPrepay']//input[@type= 'radio']"));
							if (elemntShippingMethodRadios.size() == elemntShippingMethodPrices.size()) {
								elemntShippingMethodRadios.get((elemntShippingMethodRadios.size() - 1)).click();

								// Wait till text value change
								new WebDriverWait(driver, Duration.ofSeconds(30))
										.until(new ExpectedCondition<Boolean>() {
											@Override
											public Boolean apply(WebDriver driver) {
												String updatedShippingAndHandlingOrderSummary = 
														getShippingAndHandlingOrderSummary(driver);
												// driver.findElement(By.id("employeeName")).getText();
												return !updatedShippingAndHandlingOrderSummary
														.equals(shippingAndHandlingOrderSummary);
											}
										});

								System.out.println("Shipping method radio buttons available against label and prices");
							} else {
								Assert.fail("Shipping Prices count does not match with shipping method radio buttons.");
							}
						}

						else if (elemntShippingMethodLabels.size() == 1 && elemntShippingMethodPrices.size() == 1) {
							System.out.println("Shipping Price and label displaying = 1 hence no radio button");
						} else {
							Assert.fail();
						}

					} else {
						Assert.fail("Shipping Prices does not match with shipping method labels.");
					}
				} else {
					Assert.fail("Prepay shipping prices not found");
				}
			} else {
				Assert.fail("Prepay shipping methods not found");
			}
		} catch (Throwable e) {
			e.printStackTrace();
		}

	}

	// GEC Web 2.0 Verify Prepay Shipping & Handling with order summary -
	// Complete Order on checkout/view form
	public static String getShippingAndHandlingOrderSummary(WebDriver driver) {
		String shippingAndHandlingOrderSummary = null;
		try {

			if (CommonMethods.isElementPresent(driver,
					By.xpath(".//*[@id='checkoutPricesId']//*[@class='prices']/div[2]/span[2]"))) {
				shippingAndHandlingOrderSummary = driver
						.findElement(By.xpath(".//*[@id='checkoutPricesId']//*[@class='prices']/div[2]/span[2]"))
						.getText().trim();
			} else {
				Assert.fail("Freight collect shipping method not found");
			}
		} catch (Throwable e) {
			e.printStackTrace();
		}
		return shippingAndHandlingOrderSummary;

	}

	// GEC Web 2.0 Complete Order on checkout/view form
	public static void frieghtCollectCheckoutCompleteOrder(WebDriver driver) {

	}

	// GEC Web 2.0 Enter form details on checkout/member form
	public static void newcardCheckoutMemberEnterFormDetails(WebDriver driver) {
		try {
			// Verify first name
			String firstname = driver.findElement(By.xpath(".//*[@id='billing_firstName']")).getAttribute("value");
			if (firstname == "" || firstname == null) {
				driver.findElement(By.xpath(".//*[@id='billing_firstName']")).clear();
				driver.findElement(By.xpath(".//*[@id='billing_firstName']"))
						.sendKeys(_checkoutProp.getString("firstname"));
				driver.findElement(By.xpath(".//*[@id='billing_lastName']")).clear();
				driver.findElement(By.xpath(".//*[@id='billing_lastName']"))
						.sendKeys(_checkoutProp.getString("billlastname"));
				driver.findElement(By.xpath(".//*[@id='billing_company']")).clear();
				driver.findElement(By.xpath(".//*[@id='billing_company']"))
						.sendKeys(_checkoutProp.getString("billcompany"));
				driver.findElement(By.xpath(".//*[@id='billing_street1']")).clear();
				driver.findElement(By.xpath(".//*[@id='billing_street1']"))
						.sendKeys(_checkoutProp.getString("billaddressline1"));
				driver.findElement(By.xpath(".//*[@id='billing_zip']")).clear();
				driver.findElement(By.xpath(".//*[@id='billing_zip']")).sendKeys(_checkoutProp.getString("billzip"));
				driver.findElement(By.xpath(".//*[@id='billing_phone']")).clear();
				driver.findElement(By.xpath(".//*[@id='billing_phone']"))
						.sendKeys(_checkoutProp.getString("billphone"));
				driver.findElement(By.xpath(".//*[@id='billext']")).clear();
				driver.findElement(By.xpath(".//*[@id='billext']")).sendKeys(_checkoutProp.getString("billphone"));

				if (driver.findElement(By.xpath(".//*[@id='shippingSameAsBilling']")).getAttribute("value")
						.equalsIgnoreCase("flase")) {
					driver.findElement(By.xpath(".//*[@id='shippingSameAsBilling']")).click();
				}

				driver.findElement(By.id("paymentMethodKey_creditcard")).click();
				// select value form dropdown "Create New Card"
				Select selectCard = new Select(driver.findElement(By.id("accountPaymentKey")));
				selectCard.selectByVisibleText("Create New Card");
				// selectCreditCard(driver, "Create New Card");

				// Wait until credit card fields not visible
				WebDriverWait waitforVisibleCCFields = new WebDriverWait(driver, Duration.ofSeconds(30));
				try {
					waitforVisibleCCFields
							.until(ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='creditCardName']")));
				} catch (TimeoutException e) {
					e.printStackTrace();
				}

				// Enter card holder name
				driver.findElement(By.xpath(".//*[@id='creditCardName']")).clear();
				driver.findElement(By.xpath(".//*[@id='creditCardName']"))
						.sendKeys(_checkoutProp.getString("cardholdername"));
				// select card type
				Select selectCardType = new Select(driver.findElement(By.xpath(".//*[@id='creditCardType']")));
				selectCardType.selectByVisibleText(_checkoutProp.getString("cardtype"));
				// Enter card number
				driver.findElement(By.xpath(".//*[@id='creditCardNumber']")).clear();
				driver.findElement(By.xpath(".//*[@id='creditCardNumber']"))
						.sendKeys(_checkoutProp.getString("cardnumber"));
				// Select expiry date - month
				// Select selectCardExpMonth = new
				// Select(driver.findElement(By.xpath(".//*[@id='creditCardExpMonth']")));
				selectCardType.selectByVisibleText(_checkoutProp.getString("expirydatemonth"));
				// Select expiry date - year
				// Select selectCardExpYear = new
				// Select(driver.findElement(By.xpath(".//*[@id='creditCardExpYear']")));
				selectCardType.selectByVisibleText(_checkoutProp.getString("expirydateyear"));
				// Enter card security id
				driver.findElement(By.xpath(".//*[@id='creditCardSecurityId']")).clear();
				driver.findElement(By.xpath(".//*[@id='creditCardSecurityId']"))
						.sendKeys(_checkoutProp.getString("cardsecurityid"));

				// set save card flag true
				if (_checkoutProp.getString("cardsecurityid").equalsIgnoreCase("true")) {
					driver.findElement(By.xpath(".//*[@id='saveCardFlag']")).click();
				}
				// click on continue button
				driver.findElement(By.xpath(".//*[@id='upsShippingAddress']"));

			}
		} catch (Throwable e) {
			e.printStackTrace();
		}

	}

	public static void selectCreditCard(WebDriver driver, String someCardText) {
		WebElement cardSelectDropDown = driver.findElement(By.id("accountPaymentKey"));
		cardSelectDropDown.click();
		driver.findElement(
				By.xpath("//td[@id='countTd']/span.//*[@id='accountPaymentKey']/option[text()='" + someCardText + "']"))
				.click();
	}

	// any confirmation message displayed on screen if available click on OK
	public static void acceptCustomAlert(WebDriver driver) {
		WebDriverWait waitConfirmationMessage = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			waitConfirmationMessage.until(
					ExpectedConditions.elementToBeClickable(By.xpath(".//*[@id='bboxContents']//a/img[@alt='Okay']")));
			driver.findElement(By.xpath(".//*[@id='bboxContents']//a/img[@alt='Okay']")).click();
		} catch (TimeoutException e) {
			e.printStackTrace();
		}
	}

	public String selectStringValue() {
		String[] arr = { "MyListOne", "MyListTwo", "MyListThree" };
		Random random = new Random();

		// randomly selects an index from the arr
		int select = random.nextInt(arr.length);

		// prints out the value at the randomly selected index
		System.out.println("Random String selected: " + arr[select]);
		return arr[select];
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

	// private static final Random RANDOM = new Random();
	//
	// /**
	// * Pick n numbers between 0 (inclusive) and k (inclusive) While there are
	// * very deterministic ways to do this, for large k and small n, this could
	// * be easier than creating an large array and sorting, i.e. k = 10,000
	// */
	// public Set<Integer> pickRandom(int n, int k) {
	// final Set<Integer> picked = new HashSet<>();
	// while (picked.size() < n) {
	// picked.add(RANDOM.nextInt(k + 1));
	// }
	// return picked;
	// }

	// public String selectDropdownStringValue(String filepath, String
	// sheetname, int rowNumber) {
	// String selectedValue = null;
	// try {
	// // Start reading test data from excel file
	// ReadExcelTestData testdata = new ReadExcelTestData(filepath, sheetname);
	// valuefromExcel = testdata.getDatafromXL2(filepath, sheetname);
	//
	// selectedValue = valuefromExcel[2][rowNumber + 1];
	// if (selectedValue.isEmpty()) {
	// selectedValue = selectStringValue();
	// }
	//
	// } catch (Throwable e) {
	// e.printStackTrace();
	// }
	// // prints out the value at the randomly selected index
	// // System.out.println("Excel String selected: " + selectedValue);
	// return selectedValue;
	// }

	/*
	 * public static void checkForForeSeeDialog() { WebDriver driver =
	 * SeleniumBase.getDriver();
	 * 
	 * if(CommonMethods.isElementPresent(driver, By.id("fsrOverlay"))) {
	 * driver.findElement
	 * (By.xpath(".//*[@id='fsrOverlay']//a[@class='fsrDeclineButton']"
	 * )).click(); System.out.println(
	 * "Test failed due to FORESEE dialog : No thanks click" ); //wait till
	 * invisibility of FORESEE dialog WebDriverWait waitForDialogClose = new
	 * WebDriverWait(driver,30); try{ waitForDialogClose.until(
	 * ExpectedConditions.invisibilityOfElementLocated(By.id("fsrOverlay")));
	 * }catch (TimeoutException e) {e.printStackTrace(); } } }
	 */

	public static void VerifyRedirectedPageUrl(WebDriver driver, String ExpectedUrl) throws Throwable {
		try {
			String ActualUrl = driver.getCurrentUrl();
			Assert.assertEquals(ActualUrl, ExpectedUrl, "Not directed to the expected url");
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}

	public static void VerifyMultipleLinksOnPage(WebDriver driver, String ExpectedLinksOnPage[], By CommonLinkArea,
			By CommonLinkLocation) throws Throwable {
		try {
			WebElement LinkArea = driver.findElement(CommonLinkArea);
			// List<WebElement> AllLinks =
			// LinkArea.findElements(By.tagName("a"));
			List<WebElement> AllLinks = LinkArea.findElements(CommonLinkLocation);
			log.info("Total count of links in this particular area is " + AllLinks.size());
			for (int i = 0; i < AllLinks.size(); i++) {
				log.info("The text on the link number " + i + " is---> " + AllLinks.get(i).getText());
				// Assert.assertEquals(AllLinks.get(i).getText(),
				// ExpectedLinksOnPage[i],
				// "There is mismatch in the links on page and the expected
				// Links");
				if (AllLinks.get(i).getText().equalsIgnoreCase(ExpectedLinksOnPage[i])) {

					log.info("The links on the page are as per expected.");
				} else {
					log.error("There is mismatch in the actual links and the expected links on the page.");
					Reporter.log(
							"Fail Cause:- There is mismatch in the actual links and the expected links on the page.");
					Assert.fail();
				}
			}
		} catch (Throwable e) {
			//logErrorToReporter();
			Reporter.log("Failure cause:- There is some issue in locating the required links");
			Assert.fail();
		}
	}

	// Below is separate method created apart from existing UserLogin methods,
	// because there are multiple navigations for loging to
	// application (eg :- from AccoutTools Tab, Lists Tab, hence its needed to
	// check login functionality directly through these tabs apart from the
	// direct login link)
	public static void userLogInInputData(WebDriver driver) throws Throwable {
		try {

			// Enter user mail or id
			driver.findElement(By.id("memberUsername")).clear();
			driver.findElement(By.id("memberUsername")).sendKeys(_userProp.getString("userid").toLowerCase());
			log.info("The username entered is ---> " + _userProp.getString("userid"));
			// Enter user password
			driver.findElement(By.id("memberPassword")).clear();
			driver.findElement(By.id("memberPassword")).sendKeys(_userProp.getString("password").toLowerCase());
			log.info("The password entered is ---> " + _userProp.getString("password"));
			driver.findElement(By.xpath(".//*[@id='midsec']//input[contains(@class, 'signin')]")).click();

		} catch (Throwable e) {
			e.printStackTrace();
			Assert.fail();
		}
	}

	public String verifyElementText(WebDriver driver, By elementLocation, String expectedText) {
		try {
			WebElement ElementToCheck = driver.findElement(elementLocation);
			if (ElementToCheck.getText() != null) {
				String ElementText = ElementToCheck.getText();
				if (ElementText.equals(expectedText)) {
					log.info("The text found in the element is as per expected.");
				}
				log.error("The text found in the element is not as per expected.");
				Assert.fail();
			} else {
				log.error("There is no text present in the element.");
				Assert.fail();
			}

		} catch (Throwable e) {
			e.printStackTrace();
		}
		return null;
	}

	public String getElementText(WebDriver driver, By elementLocation) {
		try {
			WebElement ElementToCheck = driver.findElement(elementLocation);
			if (ElementToCheck.getText() != null) {
				String ElementText = ElementToCheck.getText();
				log.info("The text found in the element is ---->" + ElementText);
			} else {
				log.error("There is no text present in the element.");
				Assert.fail();
			}

		} catch (Throwable e) {
			log.error("Issue with the element.");
			Assert.fail();
		}
		return null;
	}

	public static void closeWindow(WebDriver driver, String CloseButton) {
		try {
			WebElement closeButton = driver.findElement(By.xpath(CloseButton));
			if (closeButton.isEnabled()) {
				closeButton.click();
			}
		} catch (Throwable e) {
			log.error("close button is not properly visible");
			Assert.fail();
		}

	}

	public static void enterText(WebDriver driver, By elementLocation, String textToEnter) {
		try {
			WebElement searchElementLocation = driver.findElement(elementLocation);
			// WebElement searchElementLocation =
			// driver.findElement(By.xpath("//form[@id='searchForm']/div[@class='search']/input[@id='searchInput']"));
			searchElementLocation.clear();
			searchElementLocation.sendKeys(textToEnter);
		} catch (Throwable e) {
			e.printStackTrace();

		}
	}

	public static void clickElement(WebDriver driver, By elementLocation) {
		try {
			WebElement searchElementLocation = driver.findElement(elementLocation);
			searchElementLocation.click();
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}

	public static void selectDropDownValue(WebDriver driver, By dropDownLocation, By dropDownValueLocation,
			String selectionText) {
		try {
			if (CommonMethods.isElementPresent(driver, dropDownLocation)) {
				WebElement dropDownListArea = driver.findElement(dropDownLocation);
				List<WebElement> dropDownListValues = dropDownListArea.findElements(dropDownValueLocation);
				if (!dropDownListValues.isEmpty()) {
					System.out.println("The values found in the list are as below:-");
					for (int i = 0; i < dropDownListValues.size(); i++) {
						System.out.println(dropDownListValues.get(i).getText());
						if (dropDownListValues.get(i).getText().equalsIgnoreCase(selectionText)) {
							driver.findElement(dropDownLocation).click();
							Select selectSavedMethod = new Select(driver.findElement(dropDownValueLocation));
							System.out.println("Value to select in dropdown is ----> " + selectionText);
							selectSavedMethod.selectByVisibleText(selectionText);

						}
						Assert.fail("The searched value is not found in the drop down list");
					}

				} else {
					System.out.println("There are no elements found in the drop down list.");
				}
			} else {
				System.out.println("The dropdown box you are searching is not found");
			}
		} catch (Throwable e) {
			e.printStackTrace();
		}
	}

	public boolean containsIgnoreCase(WebDriver driver, By searchElementLocation, String expectedText) {
		try {
			WebElement searchStringLocation = driver.findElement(searchElementLocation);
			String searchString = searchStringLocation.getText();
			log.info("The breadcrum text for the searched category is" + searchString);
			// the case-insensitive pattern we want to search for
			if (searchString.matches("(?i:.*" + expectedText + ".*)")) {
				log.info("The Actual text contains the searched text");
				return true;
			} else {
				log.error("The Actual text doesnot contain the searched text");
				Assert.fail();
				return false;
			}
		} catch (Throwable e) {
			log.error(
					"Failed In: ***METHODNAME :- containsIgnoreCase()   ***CLASSNAME :- CommonMethodsFunctional.java   ***ERROR ===> Nosuchelementexception for the breadcrum location..");
		}
		return false;
	}

	public String priceValidation(WebDriver driver, String priceLocationText) {
		String productPrice = null;
		try {
			Reporter.log("* Checking price validations");
			if (priceLocationText != null && priceLocationText
					.matches("\\$[1-9]\\,?[0-9]{0,3}\\,?[0-9]{0,3}\\,?[0-9]{0,3}(\\.[0-9]{2})?|\\$0?\\.[0-9][0-9]")) {
				// productPrice = priceLocation.getText();
				log.info("The Price of the Product is ======> " + priceLocationText);
				productPrice = priceLocationText;

			} else if (priceLocationText == null) {
				log.error("Ther is no price mentioned for the product.");
				// logErrorToReporter();
				Reporter.log("Failure cause:-  There is no price mentioned for the product.");
				Assert.fail();
			} else {
				log.error("The price is mentioned in incorrect pattern.");
				// logErrorToReporter();
				Reporter.log("Failure cause:-  There is issue with the price format displayed.");
				Assert.fail();
			}

		} catch (Throwable e) {
			e.printStackTrace();
		}
		return productPrice;

	}

	// public static void readPdf(WebDriver driver, String... checkValue) throws
	// IOException {
	// try {
	// String pdfWindowUrl = driver.getCurrentUrl();
	// URL url = new URL(pdfWindowUrl);
	// BufferedInputStream fileToParse = new
	// BufferedInputStream(url.openStream());
	// // parse() -- This will parse the stream and populate the
	// // COSDocument object.
	// PDFParser parser = new PDFParser(fileToParse);
	// parser.parse();
	// String output = new PDFTextStripper().getText(parser.getPDDocument());
	// // To print the content of the pdf file.
	// System.out.println(output);
	// int len = checkValue.length;
	// for (int i = 0; i <= (len - 1); i++) {
	// if (!(output.contains(checkValue[i]))) {
	// log.error(PropertyLoader.getInstance().getProperty("pdfContentMismatchError"));
	// logErrorToReporter();
	// Reporter.log(
	// "Failure cause:- " +
	// PropertyLoader.getInstance().getProperty("pdfContentMismatchError"));
	// Assert.fail();
	// }
	// }
	// parser.getPDDocument().close();
	// } catch (Exception ex) {
	// System.out.println("Test Failed");
	// }
	// }

	public static void switchToSinglePopupWindow(WebDriver driver) {
		mainWindowId = driver.getWindowHandle();
		Set<String> allNewWindowsIds = driver.getWindowHandles();
		System.out.println("Main window id while swithcing popup is " + mainWindowId);
		allNewWindowsIds.remove(mainWindowId);
		for (String eachNewWindowId : allNewWindowsIds) {
			System.out.println("eachnewwindowid in swithtopopup is" + eachNewWindowId);
			driver.switchTo().window(eachNewWindowId);
		}
	}

	public static void closeToSwitchedPopupWindow(WebDriver driver) {
		// Here precondition is we are already switched to the popup window.
		driver.close();
		// Switching back to the main window
		driver.switchTo().window(mainWindowId);
		String switchedMainWindowId = driver.getWindowHandle();
		System.out.println("MAin window id after Reswitch is " + switchedMainWindowId);
	}

	public static void clearCart(WebDriver driver) {
		try {
			Reporter.log("* " + PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.carttext"));
			String cartText = driver
					.findElement(By.xpath(
							PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.cartbutton.xpath")))
					.getText();
			if (cartText.startsWith("0 Items")) {
				Reporter.log("* " + PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.cartempty"));
				return;
			} else {
				Reporter.log("* " + PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.cartclick"));
				driver.findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.cartbutton.xpath")))
						.click();
				CommonMethods.waitForPageLoaded(driver);
				if (!driver.getCurrentUrl().endsWith("viewCart")) {
					log.error(
							PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.viewcartdirectionerror"));
					//logErrorToReporter();
					Reporter.log("Failure cause:- " + PropertyLoader.getInstance()
							.getProperty("CommonMethodsfunctional.viewcartdirectionerror"));
					Assert.fail();
				} else {
					try {
						Reporter.log("* "
								+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.warrantycheck"));
						if (CommonMethods.isElementPresent(driver, By.xpath(
								PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.wararnty.xpath")))) {
							List<WebElement> warrantyElements = driver.findElements(By.xpath(PropertyLoader
									.getInstance().getProperty("CommonMethodsfunctional.wararnty.xpath")));
							// for(WebElement warrantyElement :
							// warrantyElements){
							for (int i = 0; i < warrantyElements.size(); i++) {
								driver.findElement(By.xpath(PropertyLoader.getInstance()
										.getProperty("CommonMethodsfunctional.wararnty.xpath"))).click();
								new WebDriverWait(driver, Duration.ofSeconds(30))
										.until(ExpectedConditions.invisibilityOfElementLocated((By.xpath(PropertyLoader
												.getInstance().getProperty("products.loadingImage.xpath")))));
							}
						}
						Reporter.log("* " + PropertyLoader.getInstance()
								.getProperty("CommonMethodsfunctional.existingproductcheck"));
						if (CommonMethods.isElementPresent(driver, By.cssSelector(PropertyLoader.getInstance()
								.getProperty("CommonMethodsfunctional.existingelements.css")))) {
							List<WebElement> warrantyElements = driver.findElements(By.cssSelector(PropertyLoader
									.getInstance().getProperty("CommonMethodsfunctional.existingelements.css")));
							// for(WebElement warrantyElement :
							// warrantyElements){
							for (int i = 0; i < warrantyElements.size(); i++) {
								driver.findElement(By.cssSelector(PropertyLoader.getInstance()
										.getProperty("CommonMethodsfunctional.existingelements.css"))).click();
								new WebDriverWait(driver, Duration.ofSeconds(30))
										.until(ExpectedConditions.invisibilityOfElementLocated((By.xpath(PropertyLoader
												.getInstance().getProperty("products.loadingImage.xpath")))));
							}
							Reporter.log("* " + PropertyLoader.getInstance()
									.getProperty("CommonMethodsfunctional.accounttabnavigation"));
							driver.findElement(By.cssSelector(PropertyLoader.getInstance()
									.getProperty("CommonMethodsfunctional.accountstab.css"))).click();
							CommonMethods.waitForPageLoaded(driver);
						}
					} catch (Throwable e) {
						log.error(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.warrantyerror"));
						//logErrorToReporter();
						Reporter.log("Failure cause:- "
								+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.warrantyerror"));
						Assert.fail();
					}
				}
			}
		} catch (Throwable e) {
			log.error(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.carttexterror"));
			//logErrorToReporter();
			Reporter.log("Failure cause:- "
					+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.carttexterror"));
			Assert.fail();
		}
	}

	public String checkUserType(WebDriver driver) throws Throwable {
		// Examples of business user :- gsingh@globalindustrial.com / newuser1 ,
		// pbodke@globalindustrial.com/newuser1
		// Examples of individual user :- guneet.wraich@gmail.com / newuser1
		String userType = null;
		try {
			// Verify if we are on loggedin screen.
			log.info("* " + PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.verifyloggedinscreen"));
			Reporter.log(
					"* " + PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.verifyloggedinscreen"));
			String loginScreenUrl = driver.getCurrentUrl();
			if (!loginScreenUrl.endsWith("/account/home")) {
				log.error(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loggedinscreenerror"));
				//logErrorToReporter();
				Reporter.log("Failure cause:- "
						+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.loggedinscreenerror"));
				Assert.fail();
			} else {
				log.info("* " + PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.verifyusertype"));
				Reporter.log("* " + PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.verifyusertype"));
				log.info("* "
						+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.accountinformationcheck"));
				Reporter.log("* "
						+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.accountinformationcheck"));
				if (CommonMethods.isElementPresent(driver, By.xpath(PropertyLoader.getInstance()
						.getProperty("CommonMethodsfunctional.accoutinformation.xpath"))) == false) {
					log.error(PropertyLoader.getInstance()
							.getProperty("CommonMethodsfunctional.accountinformationerror"));
					//logErrorToReporter();
					Reporter.log("Failure cause:- " + PropertyLoader.getInstance()
							.getProperty("CommonMethodsfunctional.accountinformationerror"));
					Assert.fail();
				} else {

					List<WebElement> accountlefthandlinks = driver.findElements(By.xpath(PropertyLoader.getInstance()
							.getProperty("CommonMethodsfunctional.accoutlefthandlinks.xpath")));
					System.out.println("The size of lefthand links is " + accountlefthandlinks.size());
					// if(accountInformationdata.size()==5 &&
					// accountlefthandlinks.size() == 14)
					// if(accountInformationeachdata.length==5 &&
					// accountlefthandlinks.size() == 14)
					// VERIFYING THE USER TYPE ON THE BASIS OF THE COUNT OF THE
					// LINKS AND ON THE BASIS OF VISIBILITY OF THE LINK 'User
					// Roles & Spending Limits' IN LEFT HAND SIDE.
					if (accountlefthandlinks.size() == 14) {
						log.info("* "
								+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.leftmenulink"));
						Reporter.log("* "
								+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.leftmenulink"));
						boolean valueFoundFlag = false;
						for (WebElement eachLeftLink : accountlefthandlinks) {
							String usrRolesLinkText = eachLeftLink.getText().trim();
							if (usrRolesLinkText.equals("User Roles & Spending Limits") && eachLeftLink.isDisplayed()) {
								userType = "Business User";
								valueFoundFlag = true;
								break;
							}
						}
						if (valueFoundFlag == false) {
							log.error(PropertyLoader.getInstance()
									.getProperty("CommonMethodsfunctional.leftmenulinkerror"));
							//logErrorToReporter();
							Reporter.log("Failure cause:- " + PropertyLoader.getInstance()
									.getProperty("CommonMethodsfunctional.leftmenulinkerror"));
							Assert.fail();
						}
					} else if (accountlefthandlinks.size() == 12) {
						log.info("* "
								+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.leftmenulink"));
						Reporter.log("* "
								+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.leftmenulink"));
						boolean valueFoundFlag = false;
						for (WebElement eachLeftLink : accountlefthandlinks) {
							String usrRolesLinkText = eachLeftLink.getText().trim();
							if (eachLeftLink.isDisplayed()
									&& !usrRolesLinkText.equalsIgnoreCase("User Roles & Spending Limits")) {
								userType = "Individual User";
								valueFoundFlag = true;
								break;
							}
						}
						if (valueFoundFlag == false) {
							log.error(PropertyLoader.getInstance()
									.getProperty("CommonMethodsfunctional.leftmenuextralinkerror"));
							//logErrorToReporter();
							Reporter.log("Failure cause:- " + PropertyLoader.getInstance()
									.getProperty("CommonMethodsfunctional.leftmenuextralinkerror"));
							Assert.fail();
						}
					} else {
						log.error(PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.accounttypeerror"));
						//logErrorToReporter();
						Reporter.log("Failure cause:- "
								+ PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.accounttypeerror"));
						Assert.fail();
					}
				}
			}
		} catch (Throwable e) {
			log.error(
					PropertyLoader.getInstance().getProperty("CommonMethodsfunctional.accountinformationsectionerror"));
			//logErrorToReporter();
			Reporter.log("Failure cause:- " + PropertyLoader.getInstance()
					.getProperty("CommonMethodsfunctional.accountinformationsectionerror"));
			Assert.fail();
		}
		return userType;
	}

	// @Override
	// protected ArrayList<String> getPropertyFilesList() {
	// ArrayList<String> propertyFilesList = new ArrayList<String>();
	// // Here you can add property files as per your requirement.
	// propertyFilesList.add("home.properties");
	// return propertyFilesList;
	//
	// }

}

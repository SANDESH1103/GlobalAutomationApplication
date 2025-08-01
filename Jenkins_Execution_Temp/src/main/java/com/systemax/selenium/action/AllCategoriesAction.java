package com.systemax.selenium.action;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import com.systemax.selenium.page.AllCategoriesPage;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.PLPProductListingPage;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;


public class AllCategoriesAction  extends BaseClass{
	
	String projectPath = System.getProperty("user.dir");
	String filepath = projectPath + "\\src\\test\\resources\\testdata\\GECWeb2.0_TestData.xlsm";
	String sheetname = "AddAccount";

	String valuefromExcel[][];

	String textMessage = null;

	/** The logger. */
	private static final Logger log = LogManager.getLogger(AllCategoriesAction.class);

	
	/** The element. */
	private static WebElement element = null;

	/** The methodeName. */
	// private static String methodeName = "";

	public  static void selectElementInList(String selecrsearch, String ClickcustomerTypListBox, String selectElements)
			throws Throwable {
		String[] nameArray = { selecrsearch };
		if (!selecrsearch.isEmpty())

			if (nameArray.length > 0) {
				for (int i = 0; i < nameArray.length; i++) {
					String newselect = (nameArray[i]);

					Thread.sleep(1000);

					Reporter.log("selecting list => " + newselect);
					System.out.println("selecting list=> " + newselect);

					getInstance().getDriver().findElement(By.xpath(ClickcustomerTypListBox)).click();

					Thread.sleep(1000);

					if (nameArray[i].equalsIgnoreCase("Business")) {
						getInstance().getDriver().findElement(By.xpath(selectElements)).click();

					} else if (nameArray[i].equalsIgnoreCase("IndividualConsumer")) {
						getInstance().getDriver().findElement(By.xpath(selectElements)).click();
					}
				}
			}
	}

	// == Start

	public void picGroup_ProductSearch_ShopCategories() throws Throwable {
		picGroup_ProductSearch_ShopCategories(1);
	}

	public  static void picGroup_ProductSearch_ShopCategories(int prim_cat_product) throws Throwable {
		try {
			@SuppressWarnings("unused")
			int temp_prim_cat_product = 1;

			if (prim_cat_product > 1) {
				temp_prim_cat_product = prim_cat_product;
			} else {
				temp_prim_cat_product = 1;
			}
			// do {
			Thread.sleep(1000);

			shopCategoriesMouseOver();
			Reporter.log("The Mouse Over Shop Categories Clicked");

			Thread.sleep(1000);

			// shopCategories();
			// Reporter.log("The Mouse Over Shop Categories Clicked");
			//
			// Thread.sleep(1000);
			//
			// subCategories(temp_prim_cat_product);
			// Reporter.log("The Sub Categories Clicked");
			// Thread.sleep(1000);
			// temp_prim_cat_product++;
			//
			// } while
			// (CommonMethods.isElementPresent(driver,
			// By.xpath("//*[@id='prodInfo']"))
			// && temp_prim_cat_product <= 3);
		} catch (Exception e) {
			// logErrorToReporter();
			Assert.fail();
		}

	}

	public  static void mainCategory(int prim_cat_product) throws Throwable {
		try {
			@SuppressWarnings("unused")
			int temp_prim_cat_product = 1;

			if (prim_cat_product > 1) {
				temp_prim_cat_product = prim_cat_product;
			} else {
				temp_prim_cat_product = 1;
			}
			// do {
			Thread.sleep(1000);

			Actions action = new Actions(getInstance().getDriver());

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link")));

			Thread.sleep(1000);

			action.moveToElement(getInstance().getDriver().findElement(
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link"))))
					.build().perform();

			Thread.sleep(1000);

			log.info("The Shop Categories has been found");
			Reporter.log("The element shop categories is found");

			String primeCategory = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_Allcategories_PrimariesArray");

			String L1 = "";
			String L2 = "";
			// String selectItem = "";

			// select_CategoriesNavigateToL1(primeCategory, L1, L2, selectItem);

			// categoryNavigation(primeCategory, L1, L2, "Furniture & Decor",
			// "", "");
			//
			// categoryNavigation(primeCategory, L1, L2, "Furniture & Decor",
			// "Decor & Linens",
			// "");

			categoryNavigation(primeCategory, L1, L2, "Furniture & Decor", "Decor & Linens", "Blinds & Shades");
			/// categoryNavigation(primeCategory, L1, L2, "Building Supplies",
			/// "Flooring", "Carpet");

			Reporter.log("The Mouse Over Shop Categories Clicked");

			Thread.sleep(1000);

		} catch (Exception e) {
			// logErrorToReporter();
			Assert.fail();
		}
	}

	public  static void productSearchByCategories() throws Throwable {
		try {

			Actions action = new Actions(getInstance().getDriver());

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link")));

			Thread.sleep(1000);

			action.moveToElement(getInstance().getDriver().findElement(
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link"))))
					.build().perform();

			Thread.sleep(1000);

			log.info("The Shop Categories has been found");
			Reporter.log("The element shop categories is found");

			String primeCategory = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_Allcategories_PrimariesArray");

			String L1 = "";
			String L2 = "";
			// String selectItem = "";

			// select_CategoriesNavigateToL1(primeCategory, L1, L2, selectItem);

			// categoryNavigation(primeCategory, L1, L2, "Furniture & Decor",
			// "", "");
			//
			// categoryNavigation(primeCategory, L1, L2, "Furniture & Decor",
			// "Decor & Linens",
			// "");

			categoryNavigation(primeCategory, L1, L2, "Furniture & Decor", "Decor & Linens", "Blinds & Shades");

			Reporter.log("The Mouse Over Shop Categories Clicked");

			Thread.sleep(1000);

		} catch (Exception e) {
			// logErrorToReporter();
			Assert.fail();
		}
	}

	public  static void categoryNavigation(String primeCategory, String preElementItem, String postElementItem,
			String selectTab, String SelectL1, String SelectL2) throws Throwable {

		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link")));

		Thread.sleep(1000);
		Actions actionTop = new Actions(getInstance().getDriver());
		actionTop
				.moveToElement(getInstance().getDriver().findElement(
						By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link"))))
				.build().perform();

		Thread.sleep(2000);

		boolean searchComplete = false;

		System.out.println("Selecting '" + primeCategory + "' at Listbox ...");
		Reporter.log("Selecting '" + primeCategory + "' at Listbox ...");

		List<WebElement> allItemResultsTABS = getInstance().getDriver().findElements(By.xpath(primeCategory));
		Actions action = new Actions(getInstance().getDriver());

		for (WebElement trElementTABs : allItemResultsTABS) {
			Thread.sleep(700);

			String strLinkNameTABs = trElementTABs.getText();
			System.out.println("strLinkNameTABs=>  " + strLinkNameTABs);

			if (strLinkNameTABs.contains(selectTab)) {
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), trElementTABs);
				Thread.sleep(500);

				if (SelectL1 != "") {
					action.moveToElement(trElementTABs).build().perform();

					List<WebElement> allItemsL1 = trElementTABs.findElements(By.xpath("//*[@class='wrapper2']/ul/li"));

					Actions actionL1 = new Actions(getInstance().getDriver());

					for (WebElement trElementL1 : allItemsL1) {
						Thread.sleep(700);

						String strLinkNameL1 = trElementL1.getText();
						System.out.println("strLinkNameL1=>  " + strLinkNameL1);

						if (strLinkNameL1.contains(SelectL1)) {
							actionL1.moveToElement(trElementL1).build().perform();

							if (SelectL2 != "") {
								List<WebElement> allItemsL2 = trElementL1
										.findElements(By.xpath("//*[@class='wrapper3']/ul/li"));
								Actions actionL2 = new Actions(getInstance().getDriver());

								for (WebElement trElementL2 : allItemsL2) {
									Thread.sleep(700);
									String strLinkNameL2 = trElementL2.getText();
									System.out.println("strLinkNameL2=>  " + strLinkNameL2);
									if (strLinkNameL2.contains(SelectL2)) {
										actionL2.moveToElement(trElementL2).build().perform();
										Thread.sleep(500);
										actionL2.moveToElement(trElementL2).click(trElementL2).build().perform();
										System.out.println("Category L2 found at strLinkNameL2=>  " + strLinkNameL2);
										searchComplete = true;
										break;
									}
								}
								System.out.println("Break if Search done");
								if (searchComplete)
									break;

							} else {
								actionL1.moveToElement(trElementL1).click(trElementL1).build().perform();
								System.out.println(" Category L1 found at strLinkNameL1=>  " + strLinkNameL1);
								break;
							}

						}
						System.out.println(" Break if Search done");
						if (searchComplete)
							break;
					}
					System.out.println("Break if Search done");
					if (searchComplete)
						break;

				} else {
					action.moveToElement(trElementTABs).click(trElementTABs).build().perform();
					break;
				}
				System.out.println("Tab found at strLinkNameTABs =>  " + strLinkNameTABs);
			}
		}
	}

	public  static void ShopCategoriesNavigatetoL1(int prim_cat_product) throws Throwable {
		try {
			@SuppressWarnings("unused")
			int temp_prim_cat_product = 1;

			if (prim_cat_product > 1) {
				temp_prim_cat_product = prim_cat_product;
			} else {
				temp_prim_cat_product = 1;
			}
			// do {
			Thread.sleep(1000);

			Actions action = new Actions(getInstance().getDriver());

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link")));

			Thread.sleep(1000);

			action.moveToElement(getInstance().getDriver().findElement(
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link"))))
					.build().perform();

			log.info("The Shop Categories has been found");
			Reporter.log("The element shop categories is found");

			String primeCategory = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_Allcategories_PrimariesArray");

			String L1 = "";
			String L2 = "";
			String selectItem = "";

			// select_CategoriesNavigateToL1(primeCategory, L1, L2, selectItem);

			shopCategoriesNavigaToTab(primeCategory, L1, L2, selectItem);
			Reporter.log("The Mouse Over Shop Categories Clicked");

			Thread.sleep(1000);

			// shopCategories();
			// Reporter.log("The Mouse Over Shop Categories Clicked");
			//
			// Thread.sleep(1000);
			//
			// subCategories(temp_prim_cat_product);
			// Reporter.log("The Sub Categories Clicked");
			// Thread.sleep(1000);
			// temp_prim_cat_product++;
			//
			// } while
			// (CommonMethods.isElementPresent(driver,
			// By.xpath("//*[@id='prodInfo']"))
			// && temp_prim_cat_product <= 3);
		} catch (Exception e) {
			// logErrorToReporter();
			Assert.fail();
		}
	}

	public  static void shopCategoriesNavigaToTab(String primeCategory, String preElementItem, String postElementItem,
			String selectItem) throws Throwable {
		try {
			System.out.println("Selecting '" + primeCategory + "' at Listbox ...");
			Reporter.log("Selecting '" + primeCategory + "' at Listbox ...");

			List<WebElement> allItemResultsTABS = getInstance().getDriver().findElements(By.xpath(primeCategory));
			Actions action = new Actions(getInstance().getDriver());

			// List<WebElement> tempAllItemResults = allItemResultsTABS;

			// action.moveToElement(getInstance().getDriver().findElement(
			// By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link"))))
			// .build().perform();

			int i = 1;
			for (WebElement trElementTABs : allItemResultsTABS) {
				Thread.sleep(700);
				// trElementTABs =
				// driver.findElement(By.xpath(primeCategory + "[" + i
				// + "]"));
				String strLinkNameTABs = trElementTABs.getText();
				System.out.println("strLinkNameTABs=>  " + strLinkNameTABs);

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), trElementTABs);
				Thread.sleep(500);
				action.moveToElement(trElementTABs).build().perform();

				int categoryCountL1 = 0;
				List<WebElement> allItemsL1 = trElementTABs.findElements(By.xpath("//*[@class='wrapper2']/ul/li"));
				categoryCountL1 = allItemsL1.size();

				System.out.println("Primary TAB ======================> " + i + " " + strLinkNameTABs
						+ " has  L1 categoryCount=> " + categoryCountL1);
				Reporter.log("PPrimary TAB ======================> " + i + " " + strLinkNameTABs
						+ " has  L1 categoryCountL1=> " + categoryCountL1);

				System.out.println("categoryCount=> " + categoryCountL1);
				// action.moveToElement(trElement).click().perform();

				Thread.sleep(200);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				if (categoryCountL1 != 0) {
					// WebElement l1 = trElementTABs
					// .findElement(By.xpath("//*[@class='wrapperList']/ul[" + i
					// + "]/div/ul[" + i + "]"));
					hover_CategoriesL1(allItemsL1, "");
				}

				Thread.sleep(1000);
				if (i > 2) {
					System.out.println("For only 2 URLs");
					// break;
				}

				// VerifyBrokenLinksActionPage.Search_Verify_BrokenLinks_From_Page(strLinkName);
				// driver.navigate().back();

				i++;

			}
		} catch (

		Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void hover_CategoriesL1(List<WebElement> tempElementList, String tempCategory) {
		try {
			List<WebElement> allItemResults = tempElementList;

			int tempListCount = allItemResults.size();
			System.out.println("tempCount=>" + tempListCount);

			System.out.println("L1 Categories ==> ");
			Reporter.log("L1 Categories==> ");

			Actions action = new Actions(getInstance().getDriver());
			int tempCounter = 1;
			for (WebElement tempTrElement : allItemResults) {

				// System.out.println("Inside Hover Loop=> " +
				// tempTrElement.getText());
				System.out.println(tempTrElement.getText());
				Reporter.log(tempTrElement.getText());

				// if (tempTrElement.getText().toString().contains("Nails ")) {
				// System.out.println("Inside Stop");
				// }

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), tempTrElement);
				Thread.sleep(300);
				action.moveToElement(tempTrElement).build().perform();
				Thread.sleep(300);

				// ==================================

				int categoryCount = 0;

				// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
				// By.xpath(
				// PropertyLoader.getInstance().getProperty("account.createAccount.completeRegistrationButton")));

				// CommonMethods.scrollWindow_UntilElementVisible_Element(driver,
				// tempTrElement.findElements(By.xpath("//*[@class='submenuNavContent']/ul/div/ul")));

				// System.out.println("Inside");

				// boolean isArrowExist = tempTrElement
				// .findElement(By.xpath("//*[@class='submenuNavContent']/ul[" +
				// tempCounter + "]/div/ul"))
				// .isDisplayed();

				// boolean isArrowExist = CommonMethods.isElementPresent(driver,
				// By.xpath(".//*[@id='midsec']//*[@class='hdr']"));

				// *[@class='submenuNavContent']/ul[1]
				// //*[@class='MuiSvgIcon-root']

				List<WebElement> allElements = tempTrElement
						.findElements(By.xpath("//*[@class='submenuNavContent']/ul[" + tempCounter + "]/div/ul"));

				categoryCount = allElements.size();
				System.out.println("Inside L1 count od L2 ======================> " + categoryCount);

				// tempTrElement.findElement(By.xpath(
				// "//*[@class='submenuNavContent']/ul[" + tempCounter +
				// "]/div/ul[" + tempCounter + "]/li/p"))
				// .click();

				// boolean isL1CategoryExist = tempTrElement
				// .findElement(By.xpath("//*[@class='submenuNavContent']/ul/div/ul["
				// + tempCount + "]"))
				// .isDisplayed();

				if (categoryCount != 0) {
					hover_CategoriesL2(allElements, "");
				}

				tempCounter++;
			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void hover_CategoriesL2(List<WebElement> tempElementList, String tempCategory) {
		try {

			List<WebElement> allItemResults = tempElementList;
			// int tempListCount = allItemResults.size();
			// System.out.println("tempCount=>" + tempListCount);

			System.out.println("L2 Categories ==> ");
			Reporter.log("L2 Categories==> ");

			Actions action = new Actions(getInstance().getDriver());
			@SuppressWarnings("unused")
			int tempCounter = 1;
			for (WebElement tempTrElement : allItemResults) {

				// System.out.println("Inside Hover L2 Loop=> " +
				// tempTrElement.getText());
				System.out.println(tempTrElement.getText());
				Reporter.log(tempTrElement.getText());

				// if (tempTrElement.getText().toString().contains("Nails ")) {
				// System.out.println("Inside Stop");
				// }

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), tempTrElement);
				Thread.sleep(300);
				action.moveToElement(tempTrElement).build().perform();
				Thread.sleep(300);

				// ==================================

				// int categoryCount = 0;

				// tempTrElement.findElement(By.xpath(
				// "//*[@class='submenuNavContent']/ul[" + tempCounter +
				// "]/div/ul[" + tempCounter + "]/li/p"))
				// .click();

				tempCounter++;
			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void select_Categories(String primeCategory, String preElementItem, String postElementItem,
			String selectItem) throws Throwable {
		try {
			System.out.println("Selecting '" + primeCategory + "' at Listbox ...");
			Reporter.log("Selecting '" + primeCategory + "' at Listbox ...");

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(primeCategory));
			Actions action = new Actions(getInstance().getDriver());

			// List<WebElement> tempAllItemResults = allItemResults;

			action.moveToElement(getInstance().getDriver().findElement(
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link"))))
					.build().perform();

			int i = 1;
			for (WebElement trElement : allItemResults) {

				Thread.sleep(700);

				trElement = getInstance().getDriver().findElement(By.xpath(primeCategory + "[" + i + "]"));

				String strLinkName = trElement.getText();

				System.out.println("strLinkName=>  " + strLinkName);

				// if (trElement.getText().toString().contains("Office & Sch"))
				// {
				// System.out.println("First Stop");
				// }

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), trElement);
				Thread.sleep(500);
				action.moveToElement(trElement).build().perform();

				Thread.sleep(400);

				int l1CategoryCount = 0;
				List<WebElement> allItems = trElement.findElements(By.xpath("//*[@class='wrapper2']/ul/li"));

				// *[@class='wrapper2']/ul/li

				l1CategoryCount = allItems.size();

				//

				System.out.println("Primary ======================> " + i + " " + strLinkName + " l1CategoryCount=> "
						+ l1CategoryCount);
				Reporter.log("Primary ======================> " + i + " " + strLinkName + " l1CategoryCount=> "
						+ l1CategoryCount);

				System.out.println("l1CategoryCount=> " + l1CategoryCount);
				action.moveToElement(trElement).click().perform();
				Thread.sleep(200);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				//
				// boolean isL1CategoryExist = trElement
				// .findElement(By.xpath("//*[@class='wrapperList']/ul[" + i +
				// "]/div/ul[" + i + "]"))
				// .isDisplayed();

				// if (isL1CategoryExist && l1CategoryCount != 0) {

				if (l1CategoryCount != 0) {
					// WebElement l1 = trElement
					// .findElement(By.xpath("//*[@class='wrapperList']/ul[" + i
					// + "]/div/ul[" + i + "]"));

					// hover_L1Categories(allItems, "");

				}

				// action.moveToElement(
				// trElement.findElement(By.xpath("//
				// *[@class='wrapperList']/ul[" +
				// i + "]/div/ul[" + i + "]")))
				// .build().perform();
				//
				// action.moveToElement(trElement.findElement(
				// By.xpath("// *[@class='wrapperList']/ul[" + i + "]/div/ul[" +
				// i +
				// "]/div/ul[" + i + "]"))).build()
				// .perform();

				///// ===============================

				// if
				// (CommonMethods.isElementPresent(driver,
				// By.xpath(preElementItem + "[" + i + "]" + postElementItem)))
				// {
				//
				// String strItem =
				// trElement.findElement(By.xpath(preElementItem +
				// "[" + i + "]" + postElementItem))
				// .getText().toString();
				//
				// if (strItem.equalsIgnoreCase(selectItem)) {
				// trElement.findElement(By.xpath(preElementItem + "[" + i + "]"
				// +
				// postElementItem)).click();
				// break;
				// }
				//
				// } else {
				// System.out.println("SearchResults Doesn't Contains expected
				// Items");
				//
				// }

				Thread.sleep(1000);

				// if (i > 2) {
				//
				// System.out.println("For only 2 URLs");
				// break;
				// }

				VerifyBrokenLinksAction.Search_Verify_BrokenLinks_From_Page(strLinkName);

				System.out.println("For only 2 URLs strLinkName => " + strLinkName);

				// driver.navigate().back();

				i++;

			}
		} catch (

		Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static WebElement shopCategoriesMouseOver() {

		try {
			Actions action = new Actions(getInstance().getDriver());
			// element =
			// driver.findElement(By.linkText("All
			// Categories"));

			// CommonMethods.handling_OfferActivation_Frame();

			// CommonMethods.scrollWindowUntilElementVisible(driver,
			// By.xpath("//*[@class='subnav list all-categories']
			// //*[@class='menuLabel']"));
			//

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link")));

			Thread.sleep(500);

			action.moveToElement(getInstance().getDriver().findElement(
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link"))))
					.build().perform();

			log.info("The Shop Categories has been found");
			Reporter.log("The element shop categories is found");

			// String primeCategory = "//*[@class='wrapperList']/ul";
			String primeCategory = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_Allcategories_PrimariesArray");

			String L1 = "";
			String L2 = "";
			String selectItem = "";

			select_Categories(primeCategory, L1, L2, selectItem);

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return element;
	}

	public  static void select_CategoriesORI(String primeCategory, String preElementItem, String postElementItem,
			String selectItem) throws Throwable {
		try {
			System.out.println("Selecting '" + primeCategory + "' at Listbox ...");
			Reporter.log("Selecting '" + primeCategory + "' at Listbox ...");

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(primeCategory));
			Actions action = new Actions(getInstance().getDriver());

			// List<WebElement> tempAllItemResults = allItemResults;

			action.moveToElement(getInstance().getDriver().findElement(
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_Allcategories_Link"))))
					.build().perform();

			int i = 1;
			for (WebElement trElement : allItemResults) {

				Thread.sleep(700);

				Thread.sleep(400);

				trElement = getInstance().getDriver().findElement(By.xpath(primeCategory + "[" + i + "]"));

				String strLinkName = trElement.getText();

				System.out.println("strLinkName=>  " + strLinkName);

				// if (trElement.getText().toString().contains("Office & Sch"))
				// {
				// System.out.println("First Stop");
				// }

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), trElement);
				Thread.sleep(500);
				action.moveToElement(trElement).build().perform();

				Thread.sleep(400);

				int l1CategoryCount = 0;
				List<WebElement> allItems = trElement.findElements(By.xpath("//*[@class='wrapper2']/ul/li"));

				// *[@class='wrapper2']/ul/li

				l1CategoryCount = allItems.size();

				//

				System.out.println("Primary ======================> " + i + " " + strLinkName + " l1CategoryCount=> "
						+ l1CategoryCount);
				Reporter.log("Primary ======================> " + i + " " + strLinkName + " l1CategoryCount=> "
						+ l1CategoryCount);

				System.out.println("l1CategoryCount=> " + l1CategoryCount);
				action.moveToElement(trElement).click().perform();
				Thread.sleep(200);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				//
				// boolean isL1CategoryExist = trElement
				// .findElement(By.xpath("//*[@class='wrapperList']/ul[" + i +
				// "]/div/ul[" + i + "]"))
				// .isDisplayed();

				// if (isL1CategoryExist && l1CategoryCount != 0) {

				if (l1CategoryCount != 0) {
					// WebElement l1 = trElement
					// .findElement(By.xpath("//*[@class='wrapperList']/ul[" + i
					// + "]/div/ul[" + i + "]"));

					// hover_L1Categories(allItems, "");

				}

				// action.moveToElement(
				// trElement.findElement(By.xpath("//
				// *[@class='wrapperList']/ul[" +
				// i + "]/div/ul[" + i + "]")))
				// .build().perform();
				//
				// action.moveToElement(trElement.findElement(
				// By.xpath("// *[@class='wrapperList']/ul[" + i + "]/div/ul[" +
				// i +
				// "]/div/ul[" + i + "]"))).build()
				// .perform();

				///// ===============================

				// if
				// (CommonMethods.isElementPresent(driver,
				// By.xpath(preElementItem + "[" + i + "]" + postElementItem)))
				// {
				//
				// String strItem =
				// trElement.findElement(By.xpath(preElementItem +
				// "[" + i + "]" + postElementItem))
				// .getText().toString();
				//
				// if (strItem.equalsIgnoreCase(selectItem)) {
				// trElement.findElement(By.xpath(preElementItem + "[" + i + "]"
				// +
				// postElementItem)).click();
				// break;
				// }
				//
				// } else {
				// System.out.println("SearchResults Doesn't Contains expected
				// Items");
				//
				// }

				Thread.sleep(1000);

				if (i > 2) {

					System.out.println("For only 2 URLs");
					break;
				}

				VerifyBrokenLinksAction.Search_Verify_BrokenLinks_From_Page(strLinkName);

				// driver.navigate().back();

				i++;

			}
		} catch (

		Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void hover_L1Categories_ORI(List<WebElement> tempElementList, String tempCategory) {
		try {

			List<WebElement> allItemResults = tempElementList;
			int tempListCount = allItemResults.size();
			System.out.println("tempCount=>" + tempListCount);

			System.out.println("L1 Categories ==> ");
			Reporter.log("L1 Categories==> ");

			Actions action = new Actions(getInstance().getDriver());
			int tempCounter = 1;
			for (WebElement tempTrElement : allItemResults) {

				// System.out.println("Inside Hover Loop=> " +
				// tempTrElement.getText());
				System.out.println(tempTrElement.getText());
				Reporter.log(tempTrElement.getText());

				// if (tempTrElement.getText().toString().contains("Nails ")) {
				// System.out.println("Inside Stop");
				// }

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), tempTrElement);
				Thread.sleep(300);
				action.moveToElement(tempTrElement).build().perform();
				Thread.sleep(300);

				// ==================================

				int categoryCount = 0;

				// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
				// By.xpath(
				// PropertyLoader.getInstance().getProperty("account.createAccount.completeRegistrationButton")));

				// CommonMethods.scrollWindow_UntilElementVisible_Element(driver,
				// tempTrElement.findElements(By.xpath("//*[@class='submenuNavContent']/ul/div/ul")));

				// System.out.println("Inside");

				// boolean isArrowExist = tempTrElement
				// .findElement(By.xpath("//*[@class='submenuNavContent']/ul[" +
				// tempCounter + "]/div/ul"))
				// .isDisplayed();

				// boolean isArrowExist = CommonMethods.isElementPresent(driver,
				// By.xpath(".//*[@id='midsec']//*[@class='hdr']"));

				// *[@class='submenuNavContent']/ul[1]
				// //*[@class='MuiSvgIcon-root']

				List<WebElement> allElements = tempTrElement
						.findElements(By.xpath("//*[@class='submenuNavContent']/ul[" + tempCounter + "]/div/ul"));

				categoryCount = allElements.size();
				System.out.println("Inside L1 count od L2 ======================> " + categoryCount);

				// tempTrElement.findElement(By.xpath(
				// "//*[@class='submenuNavContent']/ul[" + tempCounter +
				// "]/div/ul[" + tempCounter + "]/li/p"))
				// .click();

				// boolean isL1CategoryExist = tempTrElement
				// .findElement(By.xpath("//*[@class='submenuNavContent']/ul/div/ul["
				// + tempCount + "]"))
				// .isDisplayed();

				if (categoryCount != 0) {
					hover_L2Categories(allElements, "");
				}

				tempCounter++;
			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void hover_L2Categories(List<WebElement> tempElementList, String tempCategory) {
		try {

			List<WebElement> allItemResults = tempElementList;
			// int tempListCount = allItemResults.size();
			// System.out.println("tempCount=>" + tempListCount);

			System.out.println("L2 Categories ==> ");
			Reporter.log("L2 Categories==> ");

			Actions action = new Actions(getInstance().getDriver());
			@SuppressWarnings("unused")
			int tempCounter = 1;
			for (WebElement tempTrElement : allItemResults) {

				// System.out.println("Inside Hover L2 Loop=> " +
				// tempTrElement.getText());
				System.out.println(tempTrElement.getText());
				Reporter.log(tempTrElement.getText());

				// if (tempTrElement.getText().toString().contains("Nails ")) {
				// System.out.println("Inside Stop");
				// }

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), tempTrElement);
				Thread.sleep(300);
				action.moveToElement(tempTrElement).build().perform();
				Thread.sleep(300);

				// ==================================

				// int categoryCount = 0;

				// tempTrElement.findElement(By.xpath(
				// "//*[@class='submenuNavContent']/ul[" + tempCounter +
				// "]/div/ul[" + tempCounter + "]/li/p"))
				// .click();

				tempCounter++;
			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public WebElement shopAllCategoriesMouseOver() {
		try {
			// CommonMethods.waitForElementToBePresent(driver, By.xpath(""), 2);

			Actions action = new Actions(getInstance().getDriver());
			element = getInstance().getDriver().findElement(By.xpath(
					"//*[@class='MuiButtonBase-root MuiButton-root MuiButton-contained menuBtn MuiButton-containedPrimary']"));

			action.moveToElement(element).build().perform();
			log.info("The Shop Categories has been found");

			Reporter.log("The element shop categories is found ");
			element = getInstance().getDriver().findElement(By.xpath("//*[@class='activeMenulist']"));
			action.moveToElement(element).build().perform();

			element = getInstance().getDriver().findElement(By.xpath("//*[@id='nestedmenu-29']"));
			action.moveToElement(element).build().perform();

			// return element;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

			//logErrorToReporter();
			Assert.fail();
		}
		return element;

	}

	public  WebElement shopCategories() throws Throwable {
		Reporter.log("Searching for Electrical & Lighting ");

		if (!CommonMethods.waitForElementToBePresent(getInstance().getDriver(), By.linkText("Lighting & Electrical"), 2)) {
			log.info("'shopCategories' are not available to click");
			Reporter.log("'shopCategories' are not available to click");
		}
		// Thread.sleep(1000);

		element = getInstance().getDriver().findElement(By.linkText("Lighting & Electrical"));
		element.click();
		Thread.sleep(1000);
		log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");
		return element;
	}

	public WebElement subCategories(int prim_cat_product) throws Throwable {
		Reporter.log("Clicking on Subcategories ");

		String str = "//*[@id='tab-page-body']/div[2]/section[2]/div/section[1]/div/div[2]/div[" + prim_cat_product
				+ "]/div[1]/a/img";

		if (CommonMethods.waitForElementToBePresent(getInstance().getDriver(), By.xpath(str), 2)) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(str));
			element = getInstance().getDriver().findElement(By.xpath(str));
		}

		log.info("The sub Categories has been found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Reporter.log("The element sub categories is found ");

		Thread.sleep(500);
		if (CommonMethods.waitForElementToBePresent(getInstance().getDriver(),
				By.xpath("//*[@id='pgroup-list-body']/div[2]/section[2]/ul/li[1]/a/figure/img"), 2)) {
			// getInstance().getDriver().findElement(By.xpath("//*[@id='pgroup-list-body']/div[2]/section[2]/ul/li[1]/a/figure/img")).isDisplayed()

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

	public void picGroup_ProductSearch_ShopCategories_OLD(int prim_cat_product) throws Throwable {
		try {

			String strURL = "https://www.globalindustrial.com";

			strURL = "https://qagecmsus.systemax.com";

			// strURL = "https://qagecmsus.systemax.com";
			getInstance().getDriver().get(strURL);

			@SuppressWarnings("unused")
			int temp_prim_cat_product = 1;

			if (prim_cat_product > 1) {
				temp_prim_cat_product = prim_cat_product;
			} else {
				temp_prim_cat_product = 1;
			}
			// do {
			Thread.sleep(1000);

			shopCategoriesMouseOver_OLD();
			Reporter.log("The Mouse Over Shop Categories Clicked");

			Thread.sleep(1000);

			// shopCategories();
			// Reporter.log("The Mouse Over Shop Categories Clicked");
			//
			// Thread.sleep(1000);
			//
			// subCategories(temp_prim_cat_product);
			// Reporter.log("The Sub Categories Clicked");
			// Thread.sleep(1000);
			// temp_prim_cat_product++;
			//
			// } while
			// (CommonMethods.isElementPresent(driver,
			// By.xpath("//*[@id='prodInfo']"))
			// && temp_prim_cat_product <= 3);
		} catch (Exception e) {
			//logErrorToReporter();
			Assert.fail();
		}

	}

	public WebElement shopCategoriesMouseOver_OLD() {

		try {
			Actions action = new Actions(getInstance().getDriver());

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), By.xpath("//*[@id='parent-menu']/nav/ul/li[1]/a"));
			Thread.sleep(500);

			action.moveToElement(getInstance().getDriver().findElement(By.xpath("//*[@id='parent-menu']/nav/ul/li[1]/a")))
					.build().perform();

			log.info("The Shop Categories has been found");
			Reporter.log("The element shop categories is found ");

			String primeCategory = "//*[@class='wrapperList']/ul";

			primeCategory = "//*[@id='categories-fly-out-menu']/section[1]/div/ul/li";
			String L1 = "";
			String L2 = "";
			String selectItem = "";

			select_Categories_OLD(primeCategory, L1, L2, selectItem);

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return element;
	}

	public  static void select_Categories_OLD(String primeCategory, String preElementItem, String postElementItem,
			String selectItem) throws Throwable {
		try {
			System.out.println("Selecting '" + primeCategory + "' at Listbox ...");
			Reporter.log("Selecting '" + primeCategory + "' at Listbox ...");

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(primeCategory));
			Actions action = new Actions(getInstance().getDriver());

			// List<WebElement> tempAllItemResults = allItemResults;

			int i = 1;
			for (WebElement trElement : allItemResults) {

				Thread.sleep(700);

				action.moveToElement(getInstance().getDriver().findElement(By.xpath("//*[@id='parent-menu']/nav/ul/li[1]/a")))
						.build().perform();

				Thread.sleep(400);

				trElement = getInstance().getDriver()
						.findElement(By.xpath("//*[@id='categories-fly-out-menu']/section[1]/div/ul/li[" + i + "]"));

				String strLinkName = trElement.getText();

				System.out.println("strLinkName=>  " + strLinkName);

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), trElement);
				Thread.sleep(500);
				action.moveToElement(trElement).build().perform();

				Thread.sleep(400);

				int l1CategoryCount = 0;
				List<WebElement> allItems = trElement
						.findElements(By.xpath("//*[@id='categories-fly-out-menu']/section[2]/div[" + i + "]/ul/li"));

				l1CategoryCount = allItems.size();

				System.out.println("Primary ======================> " + i + " " + strLinkName + " l1CategoryCount=> "
						+ l1CategoryCount);
				Reporter.log("Primary ======================> " + i + " " + strLinkName + " l1CategoryCount=> "
						+ l1CategoryCount);

				System.out.println("l1CategoryCount=> " + l1CategoryCount);

				action.moveToElement(trElement).click().perform();
				Thread.sleep(200);

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				if (l1CategoryCount != 0) {
					// WebElement l1 = trElement
					// .findElement(By.xpath("//*[@class='wrapperList']/ul[" + i
					// + "]/div/ul[" + i + "]"));

					// hover_L1Categories(allItems, "");

				}

				Thread.sleep(6000);

				VerifyBrokenLinksAction.Search_Verify_BrokenLinks_From_Page(strLinkName);

				// driver.navigate().back();

				i++;

			}
		} catch (

		Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void handleL2Categories(String l1CategoryName, ArrayList<String> linkNotworkingCategoryList)
			throws ParseException {

		VerifyCatGrid(l1CategoryName, "", "", "", linkNotworkingCategoryList);

		try {
			String leftNavigationL2CategoryXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_LeftNavigationL2CategoryList");
			String leftNavigationL2CategoryNameXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_LeftNavigationL2CategoryName");

			List<WebElement> leftNavigationL2CategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Homepage_Caregories_All_CATEGORIES_LeftNavigationL2CategoryList")));
			for (int i = 1; i <= leftNavigationL2CategoryList.size(); i++) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(leftNavigationL2CategoryXpath + "[" + i + "]" + leftNavigationL2CategoryNameXpath));

				String l2CategoryName = CommonMethods
						.getElement(getInstance().getDriver(), By.xpath(
								leftNavigationL2CategoryXpath + "[" + i + "]" + leftNavigationL2CategoryNameXpath), "")
						.getText();

				System.out.println("L2 category name----------------> " + l2CategoryName);
				Reporter.log("  ");
				Reporter.log("L2 category name------------------> " + l2CategoryName);

				boolean isSubCategoriesPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + leftNavigationL2CategoryXpath + "[" + i + "]"
										+ PropertyLoader.getInstance().getProperty(
												"Homepage_Caregories_All_CATEGORIES_LeftNavigationL2SubCategoryGrid"),
								3);

				if (isSubCategoriesPresent) {
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(leftNavigationL2CategoryXpath + "[" + i + "]"
							+ PropertyLoader.getInstance().getProperty(
									"Homepage_Caregories_All_CATEGORIES_LeftNavigationL2SubCategoryViewAllLink")),
							l2CategoryName + "ViewAllLink");

					boolean isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.OopsNoResultFoundMsgXpath"), 3);
					if (isOopsNoResultFoundMsgPresent) {
						linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
						Reporter.log("Oops no result found page url-> " + getInstance().getDriver().getCurrentUrl());
					}
				} else {

					System.out.println("L2 category don't have subcategories links----> " + l2CategoryName);

					Reporter.log("L2 category don't have subcategories links----> " + l2CategoryName);
					String beforeCatClickUrl = getInstance().getDriver().getCurrentUrl();

					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(leftNavigationL2CategoryXpath + "[" + i + "]"
									+ PropertyLoader.getInstance().getProperty(
											"Homepage_Caregories_All_CATEGORIES_LeftNavigationL2CategoryLink")),
							l2CategoryName + "Link");

					Thread.sleep(1000);

					String afterCatClickUrl = getInstance().getDriver().getCurrentUrl();

					boolean isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.OopsNoResultFoundMsgXpath"), 3);

					boolean isCategoryLinkNotWorking = beforeCatClickUrl.equalsIgnoreCase(afterCatClickUrl);

					if (isCategoryLinkNotWorking) {
						Reporter.log("L1CategoryName--> " + l1CategoryName
								+ " L2Category 'LINK NOT WORKING'-----------> " + l2CategoryName);

						linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
					}

					if (isOopsNoResultFoundMsgPresent) {
						linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
						Reporter.log("Oops no result found page url-> " + getInstance().getDriver().getCurrentUrl());
					}
				}

				verifyLeftNavigationSiblingsCategoryLinks(l2CategoryName, "", "", "", linkNotworkingCategoryList);

				VerifyCatGrid("", l2CategoryName, "", "", linkNotworkingCategoryList);

				getInstance().getDriver().navigate().back();

			}

		} catch (Exception e) {
			System.out.println("Left navigation L2 categories not present");

			getInstance().getDriver().navigate().back();
		}

	}

	public  static void verifyLeftNavigationSiblingsCategoryLinks(String l2CategoryName, String mainCatGridCategoryName,
			String subcatGridCategoryName, String siblingCatName, ArrayList<String> linkNotworkingCategoryList)
			throws ParseException, Exception {

		Multimap<String, String> l2CategorysiblingCategoryNameList = ArrayListMultimap.create();
		Multimap<String, String> mainCatGridsiblingCategoryNameList = ArrayListMultimap.create();
		Multimap<String, String> subCatGridsiblingCategoryNameList = ArrayListMultimap.create();
		Multimap<String, String> siblingCategorySubsiblingCategoryList = ArrayListMultimap.create();
		boolean isLeftNavigationBrowserGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid"), 2);

		if (isLeftNavigationBrowserGridPresent) {
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
							+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGridText")));
			String browseGridName = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
									+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGridText")),
							"")
					.getText();

			if (browseGridName
					.contains(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid.GridName"))) {

				String gridExapandedOrNotStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")),
						PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttribute"));
				if (gridExapandedOrNotStatus.equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttributeValue"))) {
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
									+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.Arrow")));
					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
									+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.Arrow")),
							"GridArrow");
				}
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
						.getInstance().getProperty("Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList"), 5);
				List<WebElement> siblingsCategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList")));

				for (int j = 1; j <= siblingsCategoryList.size(); j++) {
					Thread.sleep(2000);
					gridExapandedOrNotStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")),
							PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttribute"));
					if (gridExapandedOrNotStatus.equalsIgnoreCase(
							PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttributeValue"))) {

						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
										+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.Arrow")));
						CommonMethods.clickElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
										+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.Arrow")),
								"GridArrow");

					}

					String siblingCategoryName = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList") + "[" + j + "]"),
							"SiblingCategoryName").getText();

					siblingCategoryName = siblingCategoryName.replaceAll("[(),0-9]", "");

					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList") + "[" + j + "]"));

					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList") + "[" + j + "]"));

					CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList") + "[" + j + "]"),
							siblingCategoryName + " Link");

					boolean isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.OopsNoResultFoundMsgXpath"), 3);

					if (isOopsNoResultFoundMsgPresent) {
						linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
						Reporter.log("Oops no result found page url--------> " + getInstance().getDriver().getCurrentUrl());
					}

					verifyLeftNavigationSiblingsCategoryLinks("", "", "", siblingCategoryName,
							linkNotworkingCategoryList);

					VerifyCatGrid("", "", "", siblingCategoryName, linkNotworkingCategoryList);

					if (!l2CategoryName.isEmpty()) {
						l2CategorysiblingCategoryNameList.put(l2CategoryName, siblingCategoryName);
					} else if (!subcatGridCategoryName.isEmpty()) {
						subCatGridsiblingCategoryNameList.put(subcatGridCategoryName, siblingCategoryName);
					} else if (!mainCatGridCategoryName.isEmpty()) {
						mainCatGridsiblingCategoryNameList.put(mainCatGridCategoryName, siblingCategoryName);
					} else if (!siblingCatName.isEmpty()) {
						siblingCategorySubsiblingCategoryList.put(siblingCatName, siblingCategoryName);
					}

					getInstance().getDriver().navigate().back();

				}

			}
			if (l2CategorysiblingCategoryNameList.size() != 0) {
				System.out.println("L2 Category----> " + l2CategoryName + "----> Browse grid sibling categories---> "
						+ l2CategorysiblingCategoryNameList);
				Reporter.log("L2 Category----> " + l2CategoryName + "----> Browse grid sibling categories---> "
						+ l2CategorysiblingCategoryNameList);

			} else if (mainCatGridsiblingCategoryNameList.size() != 0) {
				System.out.println("Maincatgrid category----> " + mainCatGridCategoryName
						+ "----> Browse grid sibling categories---> " + mainCatGridsiblingCategoryNameList);
				Reporter.log("Maincatgrid category----> " + mainCatGridCategoryName
						+ "----> Browse grid sibling categories---> " + mainCatGridsiblingCategoryNameList);

			} else if (subCatGridsiblingCategoryNameList.size() != 0) {
				System.out.println("Subcatgrid category----> " + subcatGridCategoryName
						+ "----> Browse grid sibling categories---> " + subCatGridsiblingCategoryNameList);
				Reporter.log("Subcatgrid category----> " + subcatGridCategoryName
						+ "----> Browse grid sibling categories---> " + subCatGridsiblingCategoryNameList);
			} else if (siblingCategorySubsiblingCategoryList.size() != 0) {
				System.out.println("Sibling category----> " + siblingCatName
						+ "----> Browse grid subsibling categories---> " + siblingCategorySubsiblingCategoryList);
				Reporter.log("Sibling category----> " + siblingCatName + "----> Browse grid subsibling categories---> "
						+ siblingCategorySubsiblingCategoryList);
			}
			l2CategorysiblingCategoryNameList.clear();
			mainCatGridsiblingCategoryNameList.clear();
			subCatGridsiblingCategoryNameList.clear();
			siblingCategorySubsiblingCategoryList.clear();
		}
	}

	public  static void VerifyCatGrid(String l1CategoryName, String l2CategoryName, String siblingCategoryName,
			String subsiblingCategoryName, ArrayList<String> linkNotworkingCategoryList) throws ParseException {
		String mainCatGridCategoryName = "";
		ArrayList<String> CatGridCategoryNameList = new ArrayList<String>();
		Multimap<String, String> l1CategoryMainCatGridCategoryNameList = ArrayListMultimap.create();
		Multimap<String, String> l2CategoryCatGridCategoryNameList = ArrayListMultimap.create();
		Multimap<String, String> mainCatGridCategorySubCatGridCategoryNameList = ArrayListMultimap.create();
		Multimap<String, String> siblingCategoryCatGridCategoryNameList = ArrayListMultimap.create();
		Multimap<String, String> subSiblingCategoryCatGridCategoryNameList = ArrayListMultimap.create();
		try {
			boolean isCatGridPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath"), 5);
			boolean isPlpPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ItemViewContainerGrid"), 5);
			if (isCatGridPresent && !isPlpPagePresent) {

				List<WebElement> categoryCatGridList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath")));

				int count = 1;
				for (WebElement webElement : categoryCatGridList) {
					String catGridCategoryName = webElement
							.findElement(By.xpath(
									PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + count + "]"
											+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")))
							.getText();

					CatGridCategoryNameList.add(catGridCategoryName);
					count++;
				}

				for (int i = 1; i <= categoryCatGridList.size(); i++) {

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + i + "]"
									+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")));

					mainCatGridCategoryName = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + i + "]"
									+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")),
							"").getText();

					if (!l1CategoryName.isEmpty()) {
						l1CategoryMainCatGridCategoryNameList.put(l1CategoryName, mainCatGridCategoryName);
					} else if (!l2CategoryName.isEmpty()) {
						l2CategoryCatGridCategoryNameList.put(l2CategoryName, mainCatGridCategoryName);
					} else if (!siblingCategoryName.isEmpty()) {
						siblingCategoryCatGridCategoryNameList.put(siblingCategoryName, mainCatGridCategoryName);
					} else if (!subsiblingCategoryName.isEmpty()) {
						subSiblingCategoryCatGridCategoryNameList.put(subsiblingCategoryName, mainCatGridCategoryName);
					}
					System.out.println("Main cat grid category Name -------------------> " + mainCatGridCategoryName);
					Reporter.log("Main cat grid category Name -------------------> " + mainCatGridCategoryName);
					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + i + "]"
									+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")),
							mainCatGridCategoryName);

					boolean isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.OopsNoResultFoundMsgXpath"), 3);
					if (isOopsNoResultFoundMsgPresent) {
						linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
						Reporter.log("Oops no result found page url------> " + getInstance().getDriver().getCurrentUrl());
					}

					verifyLeftNavigationSiblingsCategoryLinks(l2CategoryName, mainCatGridCategoryName, "", "",
							linkNotworkingCategoryList);

					isCatGridPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath"), 2);
					isPlpPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ItemViewContainerGrid"), 2);
					if (isCatGridPresent && !isPlpPagePresent) {

						List<WebElement> subCategoryCatGridList = CommonMethods.getAllElements(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath")));

						for (int j = 1; j <= subCategoryCatGridList.size(); j++) {

							CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + j
											+ "]"
											+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")));

							String subcatGridCategoryName = CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(
													PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath")
															+ "[" + j + "]"
															+ PropertyLoader.getInstance()
																	.getProperty("Plp.Catgrid.CategoryLink")),
											"")
									.getText();

							boolean isRepeatedMainCatGridCategoryLinksPresent = CatGridCategoryNameList
									.contains(subcatGridCategoryName);

							if (!isRepeatedMainCatGridCategoryLinksPresent) {

								mainCatGridCategorySubCatGridCategoryNameList.put(mainCatGridCategoryName,
										subcatGridCategoryName);

								System.out.println("Main cat grid---> Sub cat grid category Name -------------------> "
										+ subcatGridCategoryName);

								Reporter.log("Main cat grid---> Sub cat grid category Name -------------------> "
										+ subcatGridCategoryName);

								CommonMethods.clickElement(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "["
												+ j + "]"
												+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")),
										subcatGridCategoryName);
								isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
										"xpath==" + PropertyLoader.getInstance()
												.getProperty("Plp.OopsNoResultFoundMsgXpath"),
										3);
								if (isOopsNoResultFoundMsgPresent) {
									linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
									Reporter.log("Oops no result found page url-------> "
											+ getInstance().getDriver().getCurrentUrl());
								}

								verifyLeftNavigationSiblingsCategoryLinks("", "", "", subcatGridCategoryName,
										linkNotworkingCategoryList);

								getInstance().getDriver().navigate().back();

							} else {
								System.out.println("Cat grid category 'LINK NOT WORKING'---> " + mainCatGridCategoryName
										+ "Path-> " + getInstance().getDriver().getCurrentUrl());
								Reporter.log("Cat grid category 'LINK NOT WORKING'---> " + mainCatGridCategoryName);

								linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());

								break;
							}

						}

					}
					getInstance().getDriver().navigate().back();

					Collection<String> maincattosubcatCategories = mainCatGridCategorySubCatGridCategoryNameList
							.get(mainCatGridCategoryName);

					if (maincattosubcatCategories.size() != 0) {
						System.out.println("maincattosubcatCategories---------> " + maincattosubcatCategories);
						Reporter.log("Main cat grid----> " + mainCatGridCategoryName
								+ "----> Sub Cat grid Categories-> " + maincattosubcatCategories);
					}

					maincattosubcatCategories.clear();
				}

				if (!l1CategoryName.isEmpty()) {
					Collection<String> l1toMainCatGrid = l1CategoryMainCatGridCategoryNameList.get(l1CategoryName);

					System.out.println("L1 to Main catCategories---------> " + l1toMainCatGrid);

					Reporter.log("L1 Category----> " + l1CategoryName + "----> Main cat grid categories-> "
							+ l1toMainCatGrid);

					l1CategoryMainCatGridCategoryNameList.clear();
				} else if (!l2CategoryName.isEmpty()) {
					Collection<String> L2toMainCatGrid = l2CategoryCatGridCategoryNameList.get(l2CategoryName);

					System.out.println("L2 to Main catCategories---------> " + L2toMainCatGrid);

					Reporter.log("L2 Category----> " + l2CategoryName + "----> Main cat grid categories-> "
							+ L2toMainCatGrid);

					l2CategoryCatGridCategoryNameList.clear();
				} else if (!siblingCategoryName.isEmpty()) {

					Collection<String> siblingCategorytoMainCategories = siblingCategoryCatGridCategoryNameList
							.get(siblingCategoryName);

					System.out.println("Browse grid sibling category---> '" + siblingCategoryName
							+ "' to Main catGridCategories---------> " + siblingCategorytoMainCategories);

					Reporter.log("Browse grid sibling category---> '" + siblingCategoryName
							+ "' to Main catGridCategories---------> " + siblingCategorytoMainCategories);

					siblingCategorytoMainCategories.clear();
				} else if (!subsiblingCategoryName.isEmpty()) {

					Collection<String> subSiblingCategorytoMainCategories = subSiblingCategoryCatGridCategoryNameList
							.get(subsiblingCategoryName);

					System.out.println("Browse grid subsibling category---> '" + subsiblingCategoryName
							+ "' to Main catGridCategories---------> " + subSiblingCategorytoMainCategories);

					Reporter.log("Browse grid subsibling category---> '" + subsiblingCategoryName
							+ "' to Main catGridCategories---------> " + subSiblingCategorytoMainCategories);

					subSiblingCategorytoMainCategories.clear();
				}

			}

		} catch (Exception e) {
			System.out.println("Catgrid not present");
		}
		Reporter.log("  ");
	}

	public  static void categoryNavigationNew() throws ParseException {

		SoftAssert objSA = new SoftAssert();
		ArrayList<String> linkNotworkingCategoryList = new ArrayList<String>();

		int primeCatCount = 1;
		int l1CatCount = 1;

		AllCategoriesPage.click_AllCategoriesLink();

		String primeCategoryListXpath = PropertyLoader.getInstance()
				.getProperty("Homepage_Caregories_All_CATEGORIES_PrimaryArrayList");

		List<WebElement> primeCategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(primeCategoryListXpath));

		while (primeCatCount != primeCategoryList.size() + 1) {
			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"));
			String primeCategoryname = CommonMethods
					.getElement(getInstance().getDriver(), By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"), "")
					.getText();

			Reporter.log(" ");

			System.out.println("Prime category name-------------> " + primeCategoryname);
			Reporter.log("Prime category name-------------> " + primeCategoryname);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"));

			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"),
					primeCategoryname + " Link");

			// String l1CategoryListPreXpath = PropertyLoader.getInstance()
			// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryPre");
			//
			// String l1CategoryListMidXpath = PropertyLoader.getInstance()
			// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryMid");
			// String l1CategoryListPostXpath = PropertyLoader.getInstance()
			// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryPost");

			String l1CategoryListXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryArrayList");

			String l1CategoryForwordArrowXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryArray.ForwordArrowXpath");

			String l2CategoryViewAllLinkXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_L2CategoryArray.ViewAllLink");

			boolean isHighlightedPrimeCatSameAsSelected = primeCategoryname
					.equalsIgnoreCase(AllCategoriesPage.get_SelectedPrimeCategory().getText());

			objSA.assertTrue(isHighlightedPrimeCatSameAsSelected,
					"Prime categorey=>'" + primeCategoryname + "' Selected and Highlited match");
			// String l1CategoryListXpath = l1CategoryListPreXpath +
			// primeCatCount + l1CategoryListMidXpath + primeCatCount
			// + l1CategoryListPostXpath;

			List<WebElement> l1CategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(l1CategoryListXpath));

			while (l1CatCount != l1CategoryList.size() + 1) {

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + l1CategoryListXpath + "[" + l1CatCount + "]", 20);

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"));
				String l1Categoryname = CommonMethods
						.getElement(getInstance().getDriver(), By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"), "")
						.getText();

				if (l1Categoryname.contains("View All ")) {
					// this space for find broken link for view all link

				} else {

					boolean isl1CategoryForwordArrowPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + l1CategoryListXpath + "[" + l1CatCount + "]" + l1CategoryForwordArrowXpath, 1);

					if (isl1CategoryForwordArrowPresent) {

						Reporter.log(" ");

						System.out.println("L1 category name----------------> " + l1Categoryname);

						Reporter.log("L1 category name------------------> " + l1Categoryname);

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"));

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + l1CategoryListXpath + "[" + l1CatCount + "]", 20);

						CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
								By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"), l1Categoryname + " Link");

						boolean isHighlightedL1CatSameAsSelected = l1Categoryname
								.equalsIgnoreCase(AllCategoriesPage.get_SelectedL1Category().getText());

						objSA.assertTrue(isHighlightedL1CatSameAsSelected,
								"L1 categorey=>'" + l1Categoryname + "' Selected and Highlited match");

						// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						// By.xpath(l1CategoryListXpath +
						// l2CategoryViewAllLinkXpath));
						//
						// CommonMethods.clickElementWithJavaScript(driver,
						// By.xpath(l1CategoryListXpath +
						// l2CategoryViewAllLinkXpath),
						// l1Categoryname + "View all Link");

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(l2CategoryViewAllLinkXpath));

						CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(l2CategoryViewAllLinkXpath),
								l1Categoryname + "View all Link");

					} else {
						// this space for find broken link for l1 category with
						// no l2 category

						Reporter.log(" ");
						System.out.println("L1 category name dont have forword arrow----> " + l1Categoryname);

						Reporter.log("L1 category dont have forword arrow----> " + l1Categoryname);

						CommonMethods.clickElement(getInstance().getDriver(),
								By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"), l1Categoryname + " Link");

						boolean isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty("Plp.OopsNoResultFoundMsgXpath"),
								3);
						if (isOopsNoResultFoundMsgPresent) {
							linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
							Reporter.log("Oops no result found page url-> " + getInstance().getDriver().getCurrentUrl());
						}

					}

					handleL2Categories(l1Categoryname, linkNotworkingCategoryList);
				}
				AllCategoriesPage.click_AllCategoriesLink();

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"), primeCategoryname + " Link");

				l1CatCount++;
			}

			l1CatCount = 1;

			primeCatCount++;

		}

		Reporter.log(" ");

		Iterator<String> linkList = linkNotworkingCategoryList.iterator();

		while (linkList.hasNext()) {
			Reporter.log("LINK NOT WORKING-> " + linkList.next());

		}

		objSA.assertAll();

	}

	public  static void categoryNavigationUptoPLP(boolean isStopOnPlpPage) throws Throwable {

		int primeCatCount = 1;
		int l1CatCount = 1;

		ArrayList<String> linkNotworkingCategoryList = new ArrayList<String>();
		AllCategoriesPage.click_AllCategoriesLink();

		String primeCategoryListXpath = PropertyLoader.getInstance()
				.getProperty("Homepage_Caregories_All_CATEGORIES_PrimaryArrayList");
		// if (ConstantMain.Is_CA_Locale) {
		// primeCategoryListXpath = PropertyLoader.getInstance()
		// .getProperty("Homepage_Caregories_All_CATEGORIES_PrimaryArrayListCA");
		//
		// }
		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + primeCategoryListXpath, 10);
		List<WebElement> primeCategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(primeCategoryListXpath));

		if (isStopOnPlpPage) {
			primeCatCount = CommonMethods.getRandomInt(1, primeCategoryList.size());
		}

		// for (int i = 1; i <= primeCategoryList.size(); i++) {
		while (primeCatCount != primeCategoryList.size() + 1) {

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"));
			String primeCategoryname = CommonMethods
					.getElement(getInstance().getDriver(), By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"), "")
					.getText();

			Reporter.log(" ");

			System.out.println("Prime category name-------------> " + primeCategoryname);
			Reporter.log("Prime category name-------------> " + primeCategoryname);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"));

			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"),
					primeCategoryname + " Link");

			// if (ConstantMain.Is_CA_Locale) {
			// CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
			// }
			// String l1CategoryListPreXpath = PropertyLoader.getInstance()
			// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryPre");
			//
			// String l1CategoryListMidXpath = PropertyLoader.getInstance()
			// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryMid");
			// String l1CategoryListPostXpath = PropertyLoader.getInstance()
			// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryPost");
			//
			// String l1CategoryForwordArrowXpath = PropertyLoader.getInstance()
			// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryArray.ForwordArrowXpath");
			//
			// String l2CategoryViewAllLinkXpath = PropertyLoader.getInstance()
			// .getProperty("Homepage_Caregories_All_CATEGORIES_L2CategoryArray.ViewAllLink");
			//
			// String l1CategoryListXpath = l1CategoryListPreXpath +
			// primeCatCount + l1CategoryListMidXpath + primeCatCount
			// + l1CategoryListPostXpath;

			String l1CategoryListXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryArrayList");

			String l1CategoryForwordArrowXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryArray.ForwordArrowXpath");

			String l2CategoryViewAllLinkXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_L2CategoryArray.ViewAllLink");

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + l1CategoryListXpath, 30);
			List<WebElement> l1CategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(l1CategoryListXpath));
			if (isStopOnPlpPage) {
				l1CatCount = CommonMethods.getRandomInt(2, l1CategoryList.size());
			}

			while (l1CatCount != l1CategoryList.size() + 1) {

				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + l1CategoryListXpath + "[" + l1CatCount + "]", 30);

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"));
				String l1Categoryname = CommonMethods
						.getElement(getInstance().getDriver(), By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"), "")
						.getText();

				// if (ConstantMain.Is_CA_Locale) {
				// CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
				// }

				if (l1Categoryname.contains("View All ")) {
					// this space for find broken link for view all link

				} else {

					boolean isl1CategoryForwordArrowPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + l1CategoryListXpath + "[" + l1CatCount + "]" + l1CategoryForwordArrowXpath, 1);

					if (isl1CategoryForwordArrowPresent) {

						Reporter.log(" ");

						System.out.println("L1 category name----------------> " + l1Categoryname);

						Reporter.log("L1 category name------------------> " + l1Categoryname);

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"));

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + l1CategoryListXpath + "[" + l1CatCount + "]", 30);

						CommonMethods.clickElement(getInstance().getDriver(),
								By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"), l1Categoryname + " Link");

						CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
								By.xpath(l2CategoryViewAllLinkXpath));
						// if (ConstantMain.Is_CA_Locale) {
						// CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
						// }

						CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + l2CategoryViewAllLinkXpath,
								10);
						CommonMethods.clickElement(getInstance().getDriver(), By.xpath(l2CategoryViewAllLinkXpath),
								l1Categoryname + "View all Link");

						boolean isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty("Plp.OopsNoResultFoundMsgXpath"),
								3);
						if (isOopsNoResultFoundMsgPresent) {
							linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
							Reporter.log("Oops no result found page url-> " + getInstance().getDriver().getCurrentUrl());
						}

					} else {
						// this space for find broken link for l1 category with
						// no l2 category

						Reporter.log(" ");
						System.out.println("L1 category name dont have forword arrow----> " + l1Categoryname);

						Reporter.log("L1 category don't have forword arrow----> " + l1Categoryname);

						CommonMethods.clickElement(getInstance().getDriver(),
								By.xpath(l1CategoryListXpath + "[" + l1CatCount + "]"), l1Categoryname + " Link");

						boolean isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + PropertyLoader.getInstance().getProperty("Plp.OopsNoResultFoundMsgXpath"),
								3);
						if (isOopsNoResultFoundMsgPresent) {
							linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
							Reporter.log("Oops no result found page url-> " + getInstance().getDriver().getCurrentUrl());
						}
						Reporter.log("L1 category don't have forword arrow---->Plp page URL---->  "
								+ getInstance().getDriver().getCurrentUrl());
					}

					handleL2CategoriesPLP(isStopOnPlpPage, l1Categoryname, linkNotworkingCategoryList);
				}

				if (isStopOnPlpPage) {

					break;
				} else {

					AllCategoriesPage.click_AllCategoriesLink();

					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(primeCategoryListXpath + "[" + primeCatCount + "]"), primeCategoryname + " Link");
					l1CatCount++;
				}
			}

			if (isStopOnPlpPage) {

				break;
			} else {
				l1CatCount = 1;
				primeCatCount++;
			}

		}

		Reporter.log(" ");
		Iterator<String> linkList = linkNotworkingCategoryList.iterator();

		while (linkList.hasNext()) {
			Reporter.log("LINK NOT WORKING-> " + linkList.next());

		}
	}

	public static  boolean VerifyCatGridPLP(boolean isStopOnPlpPage, ArrayList<String> linkNotworkingCategoryList,
			String l1CategoryName, String l2CategoryName, String siblingCategoryName, String subsiblingCategoryName)
			throws ParseException {

		ArrayList<String> CatGridCategoryNameList = new ArrayList<String>();
		String mainCatGridCategoryName = "";
		String subcatGridCategoryName = "";
		boolean isCatGridPresent = false;
		boolean isPlpPagePresent = true;
		boolean isLeftNavigationSiblingsCatPresent = true;
		try {
			isCatGridPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath"), 10);
			isPlpPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ItemViewContainerGrid"), 5);
			if (isCatGridPresent && !isPlpPagePresent) {

				List<WebElement> categoryCatGridList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath")));
				int count = 1;
				for (WebElement webElement : categoryCatGridList) {
					String catGridCategoryName = webElement
							.findElement(By.xpath(
									PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + count + "]"
											+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")))
							.getText();

					CatGridCategoryNameList.add(catGridCategoryName);
					count++;
				}

				for (int i = 1; i <= categoryCatGridList.size(); i++) {

					if (isStopOnPlpPage) {
						i = CommonMethods.getRandomInt(1, categoryCatGridList.size());
					}

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + i + "]"
									+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")));

					mainCatGridCategoryName = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + i + "]"
									+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")),
							"").getText();

					System.out.println("Main cat grid category Name -------------------> " + mainCatGridCategoryName);
					Reporter.log("Main cat grid category Name -------------------> " + mainCatGridCategoryName);
					CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + i + "]"
									+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")),
							mainCatGridCategoryName);

					isLeftNavigationSiblingsCatPresent = verifyLeftNavigationSiblingsCategoryLinksPLP(isStopOnPlpPage,
							linkNotworkingCategoryList, l2CategoryName, mainCatGridCategoryName, "", "");

					isCatGridPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath"), 2);
					isPlpPagePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ItemViewContainerGrid"), 2);

					if (!isLeftNavigationSiblingsCatPresent && !isCatGridPresent && isPlpPagePresent) {
						System.out.println("Plp page URL-------------> " + getInstance().getDriver().getCurrentUrl());

						if (isStopOnPlpPage) {
							break;
						}

					}

					if (isCatGridPresent && !isPlpPagePresent) {

						List<WebElement> subCategoryCatGridList = CommonMethods.getAllElements(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath")));

						for (int j = 1; j <= subCategoryCatGridList.size(); j++) {

							if (isStopOnPlpPage) {
								j = CommonMethods.getRandomInt(1, subCategoryCatGridList.size());
							}

							CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "[" + j
											+ "]"
											+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")));

							subcatGridCategoryName = CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(
													PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath")
															+ "[" + j + "]"
															+ PropertyLoader.getInstance()
																	.getProperty("Plp.Catgrid.CategoryLink")),
											"")
									.getText();

							// ** UAT cat grid new links not working to
							// avoid infinite loop

							boolean isRepeatedMainCatGridCategoryPresentLink = CatGridCategoryNameList
									.contains(subcatGridCategoryName);

							if (!isRepeatedMainCatGridCategoryPresentLink) {

								System.out.println("Main cat grid---> Sub cat grid category Name -------------------> "
										+ subcatGridCategoryName);

								Reporter.log("Main cat grid---> Sub cat grid category Name -------------------> "
										+ subcatGridCategoryName);

								CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance().getProperty("Plp.CatgridListXpath") + "["
												+ j + "]"
												+ PropertyLoader.getInstance().getProperty("Plp.Catgrid.CategoryLink")),
										subcatGridCategoryName);

								isLeftNavigationSiblingsCatPresent = verifyLeftNavigationSiblingsCategoryLinksPLP(
										isStopOnPlpPage, linkNotworkingCategoryList, "", "", "",
										subcatGridCategoryName);

								if (!isLeftNavigationSiblingsCatPresent) {
									System.out
											.println("Plp page URL-------------> " + getInstance().getDriver().getCurrentUrl());
									if (isStopOnPlpPage) {
										break;
									}
								}
								if (!isStopOnPlpPage) {
									getInstance().getDriver().navigate().back();
								}

							} else {
								System.out.println("Cat grid category link not working---> " + mainCatGridCategoryName
										+ "Path-> " + getInstance().getDriver().getCurrentUrl());
								Reporter.log("Cat grid category link not working---> " + mainCatGridCategoryName);

								linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());

								break;
							}
						}

					} else {

						System.out.println("Plp page URL------------->  " + getInstance().getDriver().getCurrentUrl());
						Reporter.log("Plp page URL------------->  " + getInstance().getDriver().getCurrentUrl());

						if (isStopOnPlpPage) {
							break;
						}

					}
					if (!isStopOnPlpPage) {
						getInstance().getDriver().navigate().back();
					}

				}

			}

			CatGridCategoryNameList.clear();

		} catch (Exception e) {
			System.out.println("Catgrid not present");

			return isPlpPagePresent;
		}
		Reporter.log("  ");
		return isPlpPagePresent;
	}

	public static  boolean verifyLeftNavigationSiblingsCategoryLinksPLP(boolean isStopOnPlpPage,
			ArrayList<String> linkNotworkingCategoryList, String l2CategoryName, String mainCatGridCategoryName,
			String subcatGridCategoryName, String siblingCatName) throws ParseException, Exception {

		boolean isLeftNavigationSiblingsCategoryPresent = false;

		boolean isLeftNavigationBrowserGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid"), 2);

		if (isLeftNavigationBrowserGridPresent) {
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
							+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGridText")));
			String browseGridName = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
									+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGridText")),
							"")
					.getText();

			if (browseGridName
					.contains(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid.GridName"))) {

				String gridExapandedOrNotStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")),
						PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttribute"));
				if (gridExapandedOrNotStatus.equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttributeValue"))) {
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
									+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.Arrow")));
					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
									+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.Arrow")),
							"GridArrow");
				}
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
						.getInstance().getProperty("Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList"), 5);
				List<WebElement> siblingsCategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList")));

				for (int j = 1; j <= siblingsCategoryList.size(); j++) {
					Thread.sleep(2000);

					if (isStopOnPlpPage) {
						j = CommonMethods.getRandomInt(1, siblingsCategoryList.size());
					}

					gridExapandedOrNotStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")),
							PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttribute"));
					if (gridExapandedOrNotStatus.equalsIgnoreCase(
							PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttributeValue"))) {

						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
										+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.Arrow")));
						CommonMethods.clickElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.BrowseGrid")
										+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.Arrow")),
								"GridArrow");

					}

					String siblingCategoryName = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList") + "[" + j + "]"),
							"SiblingCategoryName").getText();

					siblingCategoryName = siblingCategoryName.replaceAll("[(),0-9]", "");

					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList") + "[" + j + "]"));

					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList") + "[" + j + "]"));

					CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Plp.LeftFilters.BrowseGrid.siblingCategoryLinkList") + "[" + j + "]"),
							siblingCategoryName + " Link");

					isLeftNavigationSiblingsCategoryPresent = verifyLeftNavigationSiblingsCategoryLinksPLP(
							isStopOnPlpPage, linkNotworkingCategoryList, "", "", "", siblingCategoryName);

					if (isLeftNavigationSiblingsCategoryPresent) {
						VerifyCatGridPLP(isStopOnPlpPage, linkNotworkingCategoryList, "", "", "", siblingCategoryName);
					} else {

						System.out.println("Plp page URL------------->  " + getInstance().getDriver().getCurrentUrl());
						Reporter.log("Plp page URL------------->  " + getInstance().getDriver().getCurrentUrl());

						if (isStopOnPlpPage) {
							break;
						}
					}
					if (!isStopOnPlpPage) {
						getInstance().getDriver().navigate().back();
					}

				}

			}

		}
		return isLeftNavigationSiblingsCategoryPresent;
	}

	public  static void handleL2CategoriesPLP(boolean isStopOnPlpPage, String l1CategoryName,
			ArrayList<String> linkNotworkingCategoryList) throws ParseException {
		boolean isPLPPagePresent = false;
		VerifyCatGridPLP(isStopOnPlpPage, linkNotworkingCategoryList, l1CategoryName, "", "", "");

		try {
			String leftNavigationL2CategoryXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_LeftNavigationL2CategoryList");
			String leftNavigationL2CategoryNameXpath = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_LeftNavigationL2CategoryName");

			List<WebElement> leftNavigationL2CategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Homepage_Caregories_All_CATEGORIES_LeftNavigationL2CategoryList")));

			for (int i = 1; i <= leftNavigationL2CategoryList.size(); i++) {

				if (isStopOnPlpPage) {
					i = CommonMethods.getRandomInt(1, leftNavigationL2CategoryList.size());
				}
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(leftNavigationL2CategoryXpath + "[" + i + "]" + leftNavigationL2CategoryNameXpath));

				String l2CategoryName = CommonMethods
						.getElement(getInstance().getDriver(), By.xpath(
								leftNavigationL2CategoryXpath + "[" + i + "]" + leftNavigationL2CategoryNameXpath), "")
						.getText();

				System.out.println("L2 category name----------------> " + l2CategoryName);
				Reporter.log("  ");
				Reporter.log("L2 category name------------------> " + l2CategoryName);

				boolean isSubCategoriesPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + leftNavigationL2CategoryXpath + "[" + i + "]"
										+ PropertyLoader.getInstance().getProperty(
												"Homepage_Caregories_All_CATEGORIES_LeftNavigationL2SubCategoryGrid"),
								3);

				if (isSubCategoriesPresent) {
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(leftNavigationL2CategoryXpath + "[" + i + "]"
							+ PropertyLoader.getInstance().getProperty(
									"Homepage_Caregories_All_CATEGORIES_LeftNavigationL2SubCategoryViewAllLink")),
							l2CategoryName + "ViewAllLink");

					boolean isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.OopsNoResultFoundMsgXpath"), 3);

					if (isOopsNoResultFoundMsgPresent) {
						linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
						Reporter.log("Oops no result found page url-> " + getInstance().getDriver().getCurrentUrl());
					}
				} else {

					System.out.println("L2 category don't have subcategories links----> " + l2CategoryName);

					Reporter.log("L2 category don't have subcategories links----> " + l2CategoryName);
					String beforeCatClickUrl = getInstance().getDriver().getCurrentUrl();
					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(leftNavigationL2CategoryXpath + "[" + i + "]"
									+ PropertyLoader.getInstance().getProperty(
											"Homepage_Caregories_All_CATEGORIES_LeftNavigationL2CategoryLink")),
							l2CategoryName + "Link");

					Thread.sleep(1000);

					String afterCatClickUrl = getInstance().getDriver().getCurrentUrl();
					boolean isOopsNoResultFoundMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty("Plp.OopsNoResultFoundMsgXpath"), 3);
					boolean isCategoryLinkNotWorking = beforeCatClickUrl.equalsIgnoreCase(afterCatClickUrl);
					if (isOopsNoResultFoundMsgPresent) {
						linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());

						Reporter.log("Oops no result found page url-> " + getInstance().getDriver().getCurrentUrl());
					}
					if (isCategoryLinkNotWorking) {
						Reporter.log("L1CategoryName--> " + l1CategoryName
								+ " L2Category 'LINK NOT WORKING'-----------> " + l2CategoryName);

						linkNotworkingCategoryList.add(getInstance().getDriver().getCurrentUrl());
					}

				}

				verifyLeftNavigationSiblingsCategoryLinksPLP(isStopOnPlpPage, linkNotworkingCategoryList,
						l2CategoryName, "", "", "");

				isPLPPagePresent = VerifyCatGridPLP(isStopOnPlpPage, linkNotworkingCategoryList, "", l2CategoryName, "",
						"");
				if (isPLPPagePresent) {

					System.out.println("Plp page URL------------->  " + getInstance().getDriver().getCurrentUrl());

					Reporter.log("Plp page URL------------->  " + getInstance().getDriver().getCurrentUrl());
					break;
				}
				if (!isStopOnPlpPage) {
					getInstance().getDriver().navigate().back();

				}

			}

		} catch (Exception e) {
			System.out.println("Left navigation L2 categories not present");
			if (!isStopOnPlpPage) {
				getInstance().getDriver().navigate().back();
			}
		}

	}

	public  static void verifyBreadScrumNavigation() throws Throwable {
		boolean isNextButtonDisabled = false;
		int loopCount = 0;
		SoftAssert objSA = new SoftAssert();
		categoryNavigationUptoPLP(true);
		PLPProductListingAction.verifyBreadscrumNavigation(objSA);
		Thread.sleep(5000);
		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isListViewPresent)) {

			PLPProductListingPage.click_GridView();
		}

		Thread.sleep(3000);

		boolean isPaginationGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid"), 1);

		while (isPaginationGridPresent && !isNextButtonDisabled && loopCount <= 2) {

			PLPProductListingPage.click_PaginationNextButton();
			String strNextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
					PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
			isNextButtonDisabled = Boolean.valueOf(strNextButtonStatus);
			loopCount++;
		}

		Thread.sleep(5000);
		Reporter.log("<------ PLP --> Select any random product and navigate to PDP ------>");
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList");

		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductGridXpath));

		int randomIndex = CommonMethods.getRandomInt(1, productGridList.size());
		System.out.println("randomIndex--> " + randomIndex);
		PLPProductListingPage.get_SearchedItemName(randomIndex).click();
		Thread.sleep(5000);
		Reporter.log(" ");
		Reporter.log("<------ PDP --> Verify breadscrum navigation ------>");
		ProductDetailsAction.verifyBreadscrumNavigation(objSA);
		Reporter.log("  ");

		Reporter.log(
				"Mega menu --> click 'shop by all categories ---> select any category randomly --> click on view all --> verify user navigate to that perticuler prime category page or not");
		AllCategoriesPage.click_AllCategoriesLink();

		String primeCategoryListXpath = PropertyLoader.getInstance()
				.getProperty("Homepage_Caregories_All_CATEGORIES_PrimaryArrayList");

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + primeCategoryListXpath, 10);
		List<WebElement> primeCategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(primeCategoryListXpath));

		int randomPrimeCat = CommonMethods.getRandomInt(1, primeCategoryList.size());

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(primeCategoryListXpath + "[" + randomPrimeCat + "]"));
		String primeCategoryname = CommonMethods
				.getElement(getInstance().getDriver(), By.xpath(primeCategoryListXpath + "[" + randomPrimeCat + "]"), "")
				.getText();

		Reporter.log(" ");

		System.out.println("Prime category name-------------> " + primeCategoryname);
		Reporter.log("Prime category name-------------> " + primeCategoryname);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(primeCategoryListXpath + "[" + randomPrimeCat + "]"));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(primeCategoryListXpath + "[" + randomPrimeCat + "]"),
				primeCategoryname + " Link");
		Thread.sleep(1000);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryArrayList") + "[1]"),
				primeCategoryname + " ViewAllLink");
		Thread.sleep(4000);
		Reporter.log("<--- Verify user navigate to '" + primeCategoryname + "' Prime Category page or not ---> ");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PageTitle"), 30);
		String strPageTitle = CommonMethods
				.getElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("PageTitle")), "")
				.getText();
		Reporter.log("<--- Page Title ---> " + strPageTitle);
		objSA.assertTrue(strPageTitle.equals(primeCategoryname),
				"Shop all categories --> click on prime category --> '" + primeCategoryname
						+ "' view all --> User navigate to Prime '" + primeCategoryname + "' Category page");
		objSA.assertAll();

	}

	// @Override
	// protected ArrayList<String> getPropertyFilesList() {
	// ArrayList<String> propertyFilesList = new ArrayList<String>();
	// // Here you can add property files as per your requirement.
	// propertyFilesList.add("account.properties");
	// propertyFilesList.add("home.properties");
	// propertyFilesList.add("search.properties");
	//
	// return propertyFilesList;
	// }

	// == End

}
package com.systemax.selenium.action;

import java.util.List;

import org.apache.logging.log4j.LogManager;import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;

import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class AllCategoriesNavigationWTCatAction extends BaseClass  {
	
	String projectPath = System.getProperty("user.dir");
	String filepath = projectPath + "\\src\\test\\resources\\testdata\\GECWeb2.0_TestData.xlsm";
	String sheetname = "AddAccount";

	String valuefromExcel[][];

	String textMessage = null;


	/** The logger. */
	private static final Logger log = LogManager.getLogger(AllCategoriesNavigationWTCatAction.class);

	/** The element. */
	private static WebElement element = null;

	/** The methodeName. */
	// private static String methodeName = "";

	public  static WebElement  checkPrimaryCategroy() {

		try {
			// Actions action = new Actions(driver);

			log.info("The Shop Categories has been found");
			Reporter.log("The element shop categories is found");

			// String primeCategory = "//*[@class='wrapperList']/ul";
			String primeCategory = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_PrimaryArray");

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

	public static void select_Categories(String primeCategory, String preElementItem, String postElementItem,
			String selectItem) throws Throwable {
		primeCategory = PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_PrimaryArray");

		// String l1CategoryViewAllLinkPre = PropertyLoader.getInstance()
		// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryViewAllLinkPre");
		// String l1CategoryViewAllLinkPost = PropertyLoader.getInstance()
		// .getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryViewAllLinkPost");
		String l1CategoryViewAllLink = PropertyLoader.getInstance()
				.getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryViewAllLink");

		try {
			boolean isDone = false;

			System.out.println("Selecting '" + primeCategory + "' at Listbox ...");
			Reporter.log("Selecting '" + primeCategory + "' at Listbox ...");

			Thread.sleep(1000);

			// Actions action = new Actions(driver);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link")));

			// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
			// By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link")));

			// Thread.sleep(500);

			// action.moveToElement(driver.findElement(
			// By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link"))))
			// .build().perform();
			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath("//*[@class='megaContainer']//*[@id='all-categories']"), "AllCategorieslink");
			Thread.sleep(1000);
			boolean isPrimaryCategoryArrayExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + primeCategory, 1);

			System.out.println("isPrimaryCategoryArrayExist =>" + isPrimaryCategoryArrayExist);

			List<WebElement> allPrimeCategoriesList = getInstance().getDriver().findElements(By.xpath(primeCategory));
			// List<WebElement> tempAllPrimeCategoriesList =
			// allPrimeCategoriesList;

			// int i = 1;
			WebElement trPrimeCategoryElement;
			int primaryMaxCount = allPrimeCategoriesList.size();

			// for (WebElement trPrimeCategoryElement :
			// tempAllPrimeCategoriesList) {

			for (int i = 1; i <= primaryMaxCount; i++) {
				Thread.sleep(700);

				boolean isPrimeCategoryExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + primeCategory + "[" + i + "]", 3);

				if (isPrimeCategoryExist) {
					// Actions action1 = new Actions(getInstance().getDriver());
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link")));

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link")));

					// action.moveToElement(getInstance().getDriver().findElement(By.xpath(
					// PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link"))))
					// .build().perform();
				}

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(primeCategory + "[" + i + "]"));

				Thread.sleep(1000);

				trPrimeCategoryElement = getInstance().getDriver().findElement(By.xpath(primeCategory + "[" + i + "]"));

				String strPrimeCategoryLinkName = trPrimeCategoryElement.getText();

				System.out.println("StrPrimeCategoryLinkName =>  " + strPrimeCategoryLinkName);

				// if (i == 3)
				// System.out.println("i=> " + i);

				// action.moveToElement(trPrimeCategoryElement).build().perform();
				// action.moveToElement(trPrimeCategoryElement).build().perform();

				// action.click(trPrimeCategoryElement).build().perform();
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(primeCategory + "[" + i + "]"), "Prime Category");

				if (ConstantMain.Is_CA_Locale) {
					CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
				}
				// CommonMethods.waitTillElementIsVisible(driver,
				// "xpath==" + l1CategoryViewAllLinkPre + "[" + i + "]" +
				// l1CategoryViewAllLinkPost, 10);
				// CommonMethods.clickElement(driver,
				// By.xpath(l1CategoryViewAllLinkPre + "[" + i + "]" +
				// l1CategoryViewAllLinkPost),
				// "Prime CategoryViewAllLink");

				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(l1CategoryViewAllLink),
						"Prime CategoryViewAllLink");
				// VerifyPrimary();

				isDone = VerifyPrimaryRecersive();

				if (isDone) {
					break;
				}

				Thread.sleep(2000);
				//
				// CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
				// By.xpath("//*[@class='wrapper2']/ul/li"));
				//
				// int l1CategoryCount = 0;
				// List<WebElement> l1CategoryAllItemsArrayList =
				// driver
				// .findElements(By.xpath("//*[@class='wrapper2']/ul/li"));
				//
				// l1CategoryCount = l1CategoryAllItemsArrayList.size();
				//
				// String strPrimeCat = "PrimeCategoryLinkName
				// ======================> " + i + ". "
				// + strPrimeCategoryLinkName + "-> l1CategoryCount=> " +
				// l1CategoryCount;
				//
				// System.out.println(strPrimeCat);
				// Reporter.log(strPrimeCat);
				//
				// System.out.println("l1CategoryCount=> " + l1CategoryCount);
				// //
				// action.moveToElement(trPrimeCategoryElement).click().perform();
				// Thread.sleep(200);

				// CommonMethods.waitForPageLoaded(driver);

				// if (l1CategoryCount != 0) {
				// // hover_L1Categories(l1CategoryAllItemsArrayList, "");
				// }

				Thread.sleep(1000);
				// VerifyBrokenLinksAction.Search_Verify_BrokenLinks_From_Page(strPrimeCategoryLinkName);
				// driver.navigate().back();
				// i++;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void  select_Categories1(String primeCategory, String preElementItem, String postElementItem,
			String selectItem) throws Throwable {
		primeCategory = PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_PrimaryArrayList");

		try {
			// boolean isDone = false;

			System.out.println("Selecting '" + primeCategory + "' at Listbox ...");
			Reporter.log("Selecting '" + primeCategory + "' at Listbox ...");

			Thread.sleep(1000);

			// Actions action = new Actions(driver);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link")));

			// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
			// By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link")));

			// Thread.sleep(500);

			// action.moveToElement(driver.findElement(
			// By.xpath(PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link"))))
			// .build().perform();
			CommonMethods.clickElement(getInstance().getDriver(),
					By.xpath("//*[@class='megaContainer']//*[@id='all-categories']"), "AllCategorieslink");
			Thread.sleep(1000);
			boolean isPrimaryCategoryArrayExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + primeCategory, 1);

			System.out.println("isPrimaryCategoryArrayExist =>" + isPrimaryCategoryArrayExist);

			List<WebElement> allPrimeCategoriesList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(primeCategory));
			// List<WebElement> tempAllPrimeCategoriesList =
			// allPrimeCategoriesList;

			// int i = 1;
			WebElement trPrimeCategoryElement;
			int primaryMaxCount = allPrimeCategoriesList.size();

			for (int i = 1; i <= primaryMaxCount; i++) {

				Thread.sleep(700);

				boolean isPrimeCategoryExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + primeCategory + "[" + i + "]", 1);

				if (isPrimeCategoryExist) {
					// Actions action1 = new Actions(getInstance().getDriver());
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link")));

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link")));

					// action.moveToElement(driver.findElement(By.xpath(
					// PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_Link"))))
					// .build().perform();
				}

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(primeCategory + "[" + i + "]"));

				Thread.sleep(1000);

				trPrimeCategoryElement = getInstance().getDriver().findElement(By.xpath(primeCategory + "[" + i + "]"));

				String strPrimeCategoryLinkName = trPrimeCategoryElement.getText();

				System.out.println("StrPrimeCategoryLinkName =>  " + strPrimeCategoryLinkName);

				// if (i == 3)
				// System.out.println("i=> " + i);

				// action.moveToElement(trPrimeCategoryElement).build().perform();
				// action.moveToElement(trPrimeCategoryElement).build().perform();

				// action.click(trPrimeCategoryElement).build().perform();
				String primeCategoryForwordArrowListXpath = PropertyLoader.getInstance()
						.getProperty("Homepage_Caregories_All_CATEGORIES_PrimaryArray.ForwordArrowList");

				List<WebElement> primeCategoryForwordArrowList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(primeCategory + primeCategoryForwordArrowListXpath));
				for (int j = 0; j < primeCategoryForwordArrowList.size(); j++) {

					boolean isForwordArrowPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + primeCategory + "[" + i + "]" + primeCategoryForwordArrowListXpath, 1);

					if (isForwordArrowPresent) {
						// CommonMethods.clickElement(driver,
						// By.xpath(primeCategory + "[" + i + "]" +
						// primeCategoryForwordArrowListXpath),
						// "primecategoryforwordarrow");

						CommonMethods.clickElement(getInstance().getDriver(), By.xpath(primeCategory + "[" + i + "]"),
								"Prime Category");
						break;
					}
				}

				// isDone = VerifyPrimaryRecersive();
				//
				// if (isDone) {
				// break;
				// }

				Thread.sleep(2000);
				//
				// CommonMethods.scrollWindowUntilElementVisible(driver,
				// By.xpath("//*[@class='wrapper2']/ul/li"));
				//
				// int l1CategoryCount = 0;
				// List<WebElement> l1CategoryAllItemsArrayList =
				// driver
				// .findElements(By.xpath("//*[@class='wrapper2']/ul/li"));
				//
				// l1CategoryCount = l1CategoryAllItemsArrayList.size();
				//
				// String strPrimeCat = "PrimeCategoryLinkName
				// ======================> " + i + ". "
				// + strPrimeCategoryLinkName + "-> l1CategoryCount=> " +
				// l1CategoryCount;
				//
				// System.out.println(strPrimeCat);
				// Reporter.log(strPrimeCat);
				//
				// System.out.println("l1CategoryCount=> " + l1CategoryCount);
				// //
				// action.moveToElement(trPrimeCategoryElement).click().perform();
				Thread.sleep(200);

				// CommonMethods.waitForPageLoaded(driver);

				// if (l1CategoryCount != 0) {
				// // hover_L1Categories(l1CategoryAllItemsArrayList, "");
				// }

				Thread.sleep(1000);
				// VerifyBrokenLinksAction.Search_Verify_BrokenLinks_From_Page(strPrimeCategoryLinkName);
				// driver.navigate().back();
				// i++;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static  boolean VerifyPrimaryRecersive() throws Throwable {

		boolean bResult = false;

		// String l1CategoryBasePrentMenu = PropertyLoader.getInstance()
		// .getProperty("Caregories_All_CATEGORIESPrimaryParent");

		String baseParentMenuItems = PropertyLoader.getInstance()
				.getProperty("Caregories_All_CATEGORIES_baseParentMenuItems");

		String parentMenuItemItems = PropertyLoader.getInstance()
				.getProperty("Caregories_All_CATEGORIES_parentMenuItemItems");

		// String baseChildMenuItemItems = PropertyLoader.getInstance()
		// .getProperty("Caregories_All_CATEGORIES_childMenuItemItems");

		WebElement baseParentTrElement = null;

		List<WebElement> baseParentMenuItemsList = getInstance().getDriver().findElements(By.xpath(baseParentMenuItems));
		int baseParentMenuItemsCount = baseParentMenuItemsList.size();
		String strbaseParentLink = "";
		for (int baseParentMenuItemsCounter = 1; baseParentMenuItemsCounter <= baseParentMenuItemsCount; baseParentMenuItemsCounter++) {

			String strBaseParentViewAllLinksXpath = baseParentMenuItems + "[" + baseParentMenuItemsCounter + "]"
					+ parentMenuItemItems;

			boolean baseParentViewAllLinksExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strBaseParentViewAllLinksXpath, 10);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(strBaseParentViewAllLinksXpath));

			baseParentTrElement = getInstance().getDriver()
					.findElement(By.xpath(baseParentMenuItems + "[" + baseParentMenuItemsCounter + "]"));

			if (baseParentViewAllLinksExist) {
				baseParentTrElement = getInstance().getDriver().findElement(By.xpath(strBaseParentViewAllLinksXpath));
				strbaseParentLink = baseParentTrElement.getText();
				System.out.println(baseParentMenuItemsCounter + ". strbaseParentLink=> " + strbaseParentLink);
			} else {
				// baseParentTrElement =
				// baseParentTrElement.findElement(By.xpath("//*[@class='mainLeftItemLink']"));

				strbaseParentLink = baseParentTrElement.getText();
				System.out.println(baseParentMenuItemsCounter + ". As Menu=> '" + strbaseParentLink
						+ "' Doesn't containts SubLinks");
			}

			if (baseParentMenuItemsCounter == 8 || baseParentMenuItemsCounter == 2)
				System.out.println(" strba ");

			Thread.sleep(1000);
			// baseParentTrElement.click();

			if (baseParentMenuItemsCounter != 8) {

				baseParentTrElement.click();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				// VerifyBrokenLinksAction.Search_Verify_BrokenLinks_From_Page(strbaseParentLink);

				// Dontsdelete this

				boolean isproductCatgoriesExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==//*[contains(@class,'productCatgories')]", 5);

				System.out.println(" isproductCatgoriesExist=> " + isproductCatgoriesExist);

				if (isproductCatgoriesExist) {
					System.out.println(" Scrolling till productCatgories appears ");

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath("//*[contains(@class,'productCatgories')]/div[1]"));

					System.out.println(" Scrolling till productCatgories appears 2 ");

					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath("//*[contains(@class,'productCatgories')]/div[1]"));

					System.out.println(" Scrolling till productCatgories appears ");

					getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'productCatgories')]/div[1]")).click();
					bResult = true;
					break;

				} else {

					System.out.println(" Navigating back => ");
					getInstance().getDriver().navigate().back();
				}
			} else {

				// String strBaseChildlLinksXpath = baseChildMenuItemItems + "["
				// + baseParentMenuItemsCounter + "]/a";
				// System.out.println(" strBaseChildlLinksXpath => " +
				// strBaseChildlLinksXpath);
				//
				// baseParentTrElement =
				// driver.findElement(By.xpath(strBaseChildlLinksXpath));
				// baseParentTrElement.click();
				//
				// CommonMethods.waitForPageLoaded(driver);
				// System.out.println(" Navigating back => ");
				// driver.navigate().back();
			}
		}
		return bResult;

		// WebElement tempL1TrElement = null;
		// // int tempL1Counter = 2;
		// List<WebElement> allL1Elements =
		// driver.findElements(By.xpath(l1CategoryBasePrentMenu));
		// int l1CategoryCount = allL1Elements.size();
		//
		// List<WebElement> allL1Elements_parag = driver
		// .findElements(By.xpath("//ul[@class='parentMenuItem']/a"));
		//
		// for (int tempL1Counter = 1; tempL1Counter <= l1CategoryCount;
		// tempL1Counter++) {
		//
		// String strParentViewAllLinksXpath = l1CategoryBasePrentMenu + "[" +
		// tempL1Counter
		// + "] //ul[@class='parentMenuItem']/a";
		//
		// boolean PrimaryParentViewAllLinksExist =
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" + strParentViewAllLinksXpath, 2);
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(strParentViewAllLinksXpath));
		//
		// tempL1TrElement = driver
		// .findElement(By.xpath(l1CategoryBasePrentMenu + "[" + tempL1Counter +
		// "]"));
		//
		// String strPriLiniks = tempL1TrElement.getText();
		//
		// System.out.println("strPriLiniks=>" + strPriLiniks);
		//
		// boolean ViewAllLinkExist = false;
		// boolean subMenuLinkExist = false;
		// String strViewAllLinksMenu_Submenu1_ParentA = "";
		// String strViewAllLinksMenu_Submenu2_Childs = "";
		//
		// if (PrimaryParentViewAllLinksExist) {
		// tempL1TrElement =
		// tempL1TrElement.findElement(By.xpath(strParentViewAllLinksXpath));
		//
		// String strViewAllLinksMenu = tempL1TrElement.getText();
		//
		// System.out.println("Verifying Click at =>" + strViewAllLinksMenu);
		//
		// if (strViewAllLinksMenu.contains("View All ")) {
		// tempL1TrElement.click();
		// System.out.println("Clicked at =>" + strViewAllLinksMenu);
		//
		// Thread.sleep(1000);
		// ViewAllLinkExist =
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==//ul[@class='parentMenuItem']/a", 1);
		// subMenuLinkExist =
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==//li[@class='childMenuItem']", 1);
		//
		// if (ViewAllLinkExist && subMenuLinkExist) {
		// strViewAllLinksMenu_Submenu1_ParentA = driver
		// .findElement(By.xpath("//ul[@class='parentMenuItem']/a")).getText();
		// strViewAllLinksMenu_Submenu2_Childs = driver
		// .findElement(By.xpath("// li[@class='childMenuItem']")).getText();
		//
		// System.out.println(
		// "strViewAllLinksMenu_Submenu1_ParentA =>" +
		// strViewAllLinksMenu_Submenu1_ParentA);
		// System.out.println(
		// "strViewAllLinksMenu_Submenu2_Childs =>" +
		// strViewAllLinksMenu_Submenu2_Childs);
		//
		// } else {
		// System.out.println("Navigating back =>");
		// driver.navigate().back();
		// }
		//
		// }
		// }
		// }
	}

	public  static void  VerifyPrimary() {
		try {
			String l1CategoryBasePrentMenu = PropertyLoader.getInstance()
					.getProperty("Caregories_All_CATEGORIESPrimaryParent");

			WebElement tempL1TrElement = null; // int tempL1Counter = 2;
			List<WebElement> allL1Elements = getInstance().getDriver().findElements(By.xpath(l1CategoryBasePrentMenu));
			int l1CategoryCount = allL1Elements.size();

			for (int tempL1Counter = 1; tempL1Counter <= l1CategoryCount; tempL1Counter++) {

				String strParentViewAllLinksXpath = l1CategoryBasePrentMenu + "[" + tempL1Counter
						+ "] //ul[@class='parentMenuItem']/a";

				boolean PrimaryParentViewAllLinksExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strParentViewAllLinksXpath, 2);

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strParentViewAllLinksXpath));

				tempL1TrElement = getInstance().getDriver()
						.findElement(By.xpath(l1CategoryBasePrentMenu + "[" + tempL1Counter + "]"));

				String strPriLiniks = tempL1TrElement.getText();

				System.out.println("strPriLiniks=>" + strPriLiniks);

				boolean ViewAllLinkExist = false;
				boolean subMenuLinkExist = false;
				String strViewAllLinksMenu_Submenu1_ParentA = "";
				String strViewAllLinksMenu_Submenu2_Childs = "";

				if (PrimaryParentViewAllLinksExist) {
					tempL1TrElement = tempL1TrElement.findElement(By.xpath(strParentViewAllLinksXpath));

					String strViewAllLinksMenu = tempL1TrElement.getText();

					System.out.println("Verifying Click at =>" + strViewAllLinksMenu);

					if (strViewAllLinksMenu.contains("View All ")) {
						tempL1TrElement.click();
						System.out.println("Clicked at =>" + strViewAllLinksMenu);

						Thread.sleep(1000);
						ViewAllLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==//ul[@class='parentMenuItem']/a", 1);
						subMenuLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==//li[@class='childMenuItem']", 1);

						if (ViewAllLinkExist && subMenuLinkExist) {
							strViewAllLinksMenu_Submenu1_ParentA = getInstance().getDriver()
									.findElement(By.xpath("//ul[@class='parentMenuItem']/a")).getText();
							strViewAllLinksMenu_Submenu2_Childs = getInstance().getDriver()
									.findElement(By.xpath("// li[@class='childMenuItem']")).getText();

							System.out.println(
									"strViewAllLinksMenu_Submenu1_ParentA =>" + strViewAllLinksMenu_Submenu1_ParentA);
							System.out.println(
									"strViewAllLinksMenu_Submenu2_Childs =>" + strViewAllLinksMenu_Submenu2_Childs);

						} else {
							System.out.println("Navigating back =>");
							getInstance().getDriver().navigate().back();
						}
						// ul[@class='parentMenuItem']/a
						// li[@class='childMenuItem']
					}
				} else {
					System.out.println("As Menu => ' " + strPriLiniks + " '  Doesn't containts SubLinks");

					tempL1TrElement.click();
					System.out.println("Clicked at =>" + strPriLiniks);

					Thread.sleep(1000);
					ViewAllLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//ul[@class='parentMenuItem']/a", 1);
					subMenuLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//li[@class='childMenuItem']", 1);

					if (ViewAllLinkExist && subMenuLinkExist) {
						strViewAllLinksMenu_Submenu1_ParentA = getInstance().getDriver()
								.findElement(By.xpath("//ul[@class='parentMenuItem']/a")).getText();
						strViewAllLinksMenu_Submenu2_Childs = getInstance().getDriver()
								.findElement(By.xpath("// li[@class='childMenuItem']")).getText();

						System.out.println(
								"strViewAllLinksMenu_Submenu1_ParentA =>" + strViewAllLinksMenu_Submenu1_ParentA);
						System.out.println(
								"strViewAllLinksMenu_Submenu2_Childs =>" + strViewAllLinksMenu_Submenu2_Childs);

					} else {
						System.out.println("Navigating back =>");
						getInstance().getDriver().navigate().back();
					}
				}

			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void VerifyPrimary_ORI() {
		try {
			String l1CategoryBasePrentMenu = PropertyLoader.getInstance()
					.getProperty("Caregories_All_CATEGORIESPrimaryParent");

			WebElement tempL1TrElement = null; // int tempL1Counter = 2;
			// List<WebElement> tempL1ElementList = null;
			// List<WebElement> allL1ItemsList = tempL1ElementList;
			List<WebElement> allL1Elements = getInstance().getDriver().findElements(By.xpath(l1CategoryBasePrentMenu));
			int l1CategoryCount = allL1Elements.size();

			for (int tempL1Counter = 1; tempL1Counter <= l1CategoryCount; tempL1Counter++) {

				String strParentViewAllLinksXpath = l1CategoryBasePrentMenu + "[" + tempL1Counter
						+ "] //ul[@class='parentMenuItem']/a";

				boolean PrimaryParentViewAllLinksExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strParentViewAllLinksXpath, 2);

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(strParentViewAllLinksXpath));

				tempL1TrElement = getInstance().getDriver()
						.findElement(By.xpath(l1CategoryBasePrentMenu + "[" + tempL1Counter + "]"));

				String strPriLiniks = tempL1TrElement.getText();

				System.out.println("strPriLiniks=>" + strPriLiniks);

				boolean ViewAllLinkExist = false;
				boolean subMenuLinkExist = false;
				String strViewAllLinksMenu_Submenu1_ParentA = "";
				String strViewAllLinksMenu_Submenu2_Childs = "";

				if (PrimaryParentViewAllLinksExist) {
					tempL1TrElement = tempL1TrElement.findElement(By.xpath(strParentViewAllLinksXpath));

					String strViewAllLinksMenu = tempL1TrElement.getText();

					System.out.println("Verifying Click at =>" + strViewAllLinksMenu);

					if (strViewAllLinksMenu.contains("View All ")) {
						tempL1TrElement.click();
						System.out.println("Clicked at =>" + strViewAllLinksMenu);

						Thread.sleep(1000);
						ViewAllLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==//ul[@class='parentMenuItem']/a", 1);
						subMenuLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==//li[@class='childMenuItem']", 1);

						if (ViewAllLinkExist && subMenuLinkExist) {
							strViewAllLinksMenu_Submenu1_ParentA = getInstance().getDriver()
									.findElement(By.xpath("//ul[@class='parentMenuItem']/a")).getText();
							strViewAllLinksMenu_Submenu2_Childs = getInstance().getDriver()
									.findElement(By.xpath("// li[@class='childMenuItem']")).getText();

							System.out.println(
									"strViewAllLinksMenu_Submenu1_ParentA =>" + strViewAllLinksMenu_Submenu1_ParentA);
							System.out.println(
									"strViewAllLinksMenu_Submenu2_Childs =>" + strViewAllLinksMenu_Submenu2_Childs);

						} else {
							System.out.println("Navigating back =>");
							getInstance().getDriver().navigate().back();
						}
						// ul[@class='parentMenuItem']/a
						// li[@class='childMenuItem']
					}
				} else {
					System.out.println("As Menu => ' " + strPriLiniks + " '  Doesn't containts SubLinks");

					tempL1TrElement.click();
					System.out.println("Clicked at =>" + strPriLiniks);

					Thread.sleep(1000);
					ViewAllLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//ul[@class='parentMenuItem']/a", 1);
					subMenuLinkExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==//li[@class='childMenuItem']", 1);

					if (ViewAllLinkExist && subMenuLinkExist) {
						strViewAllLinksMenu_Submenu1_ParentA = getInstance().getDriver()
								.findElement(By.xpath("//ul[@class='parentMenuItem']/a")).getText();
						strViewAllLinksMenu_Submenu2_Childs = getInstance().getDriver()
								.findElement(By.xpath("// li[@class='childMenuItem']")).getText();

						System.out.println(
								"strViewAllLinksMenu_Submenu1_ParentA =>" + strViewAllLinksMenu_Submenu1_ParentA);
						System.out.println(
								"strViewAllLinksMenu_Submenu2_Childs =>" + strViewAllLinksMenu_Submenu2_Childs);

					} else {
						System.out.println("Navigating back =>");
						getInstance().getDriver().navigate().back();
					}
				}

			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void hover_L1Categories(List<WebElement> tempL1ElementList, String tempCategory) {
		try {

			String l1Category = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_L1CategoryArray");

			List<WebElement> allL1ItemsList = tempL1ElementList;
			int tempL1ListCount = allL1ItemsList.size();
			System.out.println("tempCount=>" + tempL1ListCount);

			System.out.println("L1 Categories ==> ");
			Reporter.log("L1 Categories==> ");

			Actions actionL1 = new Actions(getInstance().getDriver());
			// int tempL1Counter = 2;
			int l1MaxCount = allL1ItemsList.size();
			WebElement tempL1TrElement;
			// for (WebElement tempL1TrElement : allL1ItemsList) {
			for (int tempL1Counter = 2; tempL1Counter <= l1MaxCount; tempL1Counter++) {

				tempL1TrElement = getInstance().getDriver().findElement(By.xpath(l1Category + "[" + tempL1Counter + "]"));
				String strL1Name = tempL1TrElement.getText();
				String strL1 = "L1 => " + (tempL1Counter - 1) + ". " + strL1Name;

				System.out.println(strL1);
				Reporter.log(strL1);

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(l1Category + "[" + tempL1Counter + "]"));

				Thread.sleep(300);
				actionL1.moveToElement(tempL1TrElement).build().perform();
				Thread.sleep(300);

				int l2CategoryCount = 0;

				List<WebElement> allL2Elements = tempL1TrElement
						.findElements(By.xpath("//*[@class='wrapper3'] //*[@class='lvn lv4']/li"));
				l2CategoryCount = allL2Elements.size();

				System.out.println(
						"Inside L1 " + strL1Name + " count of L2 ======================> " + (l2CategoryCount - 1));
				Reporter.log(
						"Inside L1 " + strL1Name + " count of L2 ======================> " + (l2CategoryCount - 1));

				if (l2CategoryCount != 0) {
					hover_L2Categories(allL2Elements, "");
				}
				// tempL1Counter++;
			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  static void  hover_L2Categories(List<WebElement> tempL2ElementList, String tempCategory) {
		try {

			String l2Category = PropertyLoader.getInstance()
					.getProperty("Homepage_Caregories_All_CATEGORIES_L2CategoryArray");

			List<WebElement> allL2ItemResults = tempL2ElementList;
			// int tempListCount = allL2ItemResults.size();
			// System.out.println("tempCount=>" + tempListCount);

			System.out.println("L2 Categories ==> ");
			Reporter.log("L2 Categories==> ");

			Actions actionL2 = new Actions(getInstance().getDriver());
			// int tempL2Counter = 2;

			int l2MaxCount = allL2ItemResults.size();
			WebElement tempL2TrElement;
			for (int tempL2Counter = 2; tempL2Counter <= l2MaxCount; tempL2Counter++) {

				tempL2TrElement = getInstance().getDriver().findElement(By.xpath(l2Category + "[" + tempL2Counter + "]"));

				String strL2 = "L2 ==========> " + (tempL2Counter - 1) + ". " + tempL2TrElement.getText();
				System.out.println(strL2);
				Reporter.log(strL2);

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(l2Category + "[" + tempL2Counter + "]"));

				Thread.sleep(300);
				actionL2.moveToElement(tempL2TrElement).build().perform();
				actionL2.moveToElement(tempL2TrElement).build().perform();

				// actionL2.moveToElement(tempL2TrElement).click().perform();
				Thread.sleep(300);

				// ==================================

				// int categoryCount = 0;

				// VerifyBrokenLinksAction.Search_Verify_BrokenLinks_From_Page("Link");

				// tempL2Counter++;
			}

		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
package com.systemax.selenium.action;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantHomePage;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.NewArrivalsPage;
import com.systemax.selenium.page.PLPProductListingPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class NewArrivalsPageAction extends BaseClass{
	/** The methodeName. */
	// private static String methodeName = "";

	
	public  static void  verifyCategoryNavigationAtNewArrivals(int iTestCaseRow) throws Throwable {
		try {

			ArrayList<String> subTCList = new ArrayList<String>();
			SoftAssert objSA = new SoftAssert();

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage.Col_TestCaseName);

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA_CA);

			}

			boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase()
					.contains("UserLoggedIn".toLowerCase());
			CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, userName, password);
			NewArrivalsPage.click_NewArrivals();

			boolean isNewArrivalsPagePresent = getInstance().getDriver().getTitle()
					.equals(PropertyLoader.getInstance().getProperty("NewArrivlasPagePlpTitle"));
			subTCList.add("'New arrivals page' present Status =>" + isNewArrivalsPagePresent);
			objSA.assertTrue(isNewArrivalsPagePresent, "'New arrivals page' present");

			newArrivalsverifyCategoryNavigation(subTCList, objSA);

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  newArrivalsverifyCategoryNavigation(ArrayList<String> subTCList, SoftAssert objSA)
			throws Exception {

		int productCountInCategory = 0;
		String itemCount = "";
		ArrayList<Integer> primeCategoryLinkItemCountList = new ArrayList<Integer>();
		int productMaxCount = Integer.valueOf(
				PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryProductMaxCount"));
		int productMinCount = Integer.valueOf(
				PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryProductMinCount"));
		boolean isRecentlyAddedCarasouelPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("NewArrivlasPage.RecentlyAddedCarasole"), 15);
		subTCList.add("'Recently added' carasouel present Status=> " + isRecentlyAddedCarasouelPresent);
		objSA.assertTrue(isRecentlyAddedCarasouelPresent, "'Recently added' carasouel present");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.RecentlyAddedCarasole")));

		List<WebElement> allItemsCountAtrecentlyAddedCarasouel = CommonMethods.getAllElements(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.RecentlyAddedCarasole.ProductList")));

		subTCList.add("'Recently added' carasouel item present Status=> " + isRecentlyAddedCarasouelPresent);
		Reporter.log("'Recently added' carasouel product count=> " + allItemsCountAtrecentlyAddedCarasouel.size());
		objSA.assertTrue(isRecentlyAddedCarasouelPresent, "'Recently added' carasouel=> items present");

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole")));

		boolean isTrendingNowCarasouelPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole"), 15);

		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole")));

		List<WebElement> allItemsCountAttrendingNowCarasouel = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole.ProductList")));

		subTCList.add("'Trending now' carasouel present Status=> " + isTrendingNowCarasouelPresent);
		objSA.assertTrue(isTrendingNowCarasouelPresent, "'Recently added' carasouel present");
		subTCList.add("'Trending now' carasouel item present Status=> " + isTrendingNowCarasouelPresent);
		Reporter.log("'Trending now' carasouel product count=> " + allItemsCountAttrendingNowCarasouel.size());
		objSA.assertTrue(isTrendingNowCarasouelPresent, "'Trending now' carasouel=> item present");

		boolean isPrimeCategoreyLeftNavigationGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLinkGrid"),
				10);
		subTCList.add(
				"'Left navigation prime category' grid present Status=> " + isPrimeCategoreyLeftNavigationGridPresent);
		objSA.assertTrue(isPrimeCategoreyLeftNavigationGridPresent, "Left navigation prime category grid present");

		boolean isLeftNavigationCategoryLinksPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLinkList"),
				10);
		subTCList
				.add("'Left navigation prime category' links present Status=> " + isLeftNavigationCategoryLinksPresent);

		objSA.assertTrue(isLeftNavigationCategoryLinksPresent, "Left navigation prime category links present");

		NewArrivalsPage.click_ViewAllLink();

		List<WebElement> primeCatLinkItemCountList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.Browse.PrimeCategoryLinkList")));
		for (int i = 1; i <= primeCatLinkItemCountList.size(); i++) {

			itemCount = NewArrivalsPage.get_PrimeCategoryFilterCount(i).getText();

			primeCategoryLinkItemCountList.add(productCountInCategory = CommonMethods.getNumericValue(itemCount));

			if (productCountInCategory < productMaxCount && productCountInCategory > productMinCount) {
				String categoryName = CommonMethods
						.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance()
										.getProperty("NewArrivlasPage.Browse.PrimeCategoryLinkList") + "[" + i + "]"),
								"")
						.getText();

				System.out.println("categoryName-> " + categoryName);

				NewArrivalsPage.click_LeftNavigationCategoryLink(categoryName.replaceAll("[(,),0-9]", ""), i);

				break;
			}

		}
		Collections.sort(primeCategoryLinkItemCountList);

		if (primeCategoryLinkItemCountList.get(0) > productMaxCount
				&& primeCategoryLinkItemCountList.get(primeCategoryLinkItemCountList.size() - 1) > productMaxCount) {
			Assert.assertTrue(false, "Prime categories contains product count less than 50");
		}

		System.out.println("Number of product at left navigation category link=> " + productCountInCategory);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.AppliedFilterSection"), 20);
		// Pagination logic

		verifyNewArrivalsPLPPaginationNew(productCountInCategory, subTCList, objSA);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.ResultsText")));

		String resultsText = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.ResultsText")), "resultsText")
				.getText();
		int resultsNumber = CommonMethods.getNumericValue(resultsText);

		List<WebElement> productOnnewArrivlasPlp = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.ProductGridCount")));

		int productCountOnnewArrivlasPlp = productOnnewArrivlasPlp.size();

		System.out.println("Number of product On New Arrivals PLP=> " + productCountOnnewArrivlasPlp);

		System.out.println(" Comparing Product results number=> " + resultsNumber + " with "
				+ "product Count at Left navigation category Link=> " + productCountInCategory);

		Reporter.log(" Comparing Product results number=> " + resultsNumber + " with "
				+ "product Count at Left navigation category Link=> " + productCountInCategory);

		subTCList.add("'Compare=> 'Product Count at Left navigation category Link'-> " + productCountInCategory
				+ " & 'resultsNumber'-> " + resultsNumber + " Status=> "
				+ (String.valueOf(productCountInCategory).equals(String.valueOf(resultsNumber))));

		objSA.assertEquals(productCountInCategory, resultsNumber,
				"resultsNumber=> " + resultsNumber + " expected to equal with"
						+ "Product Count at Left navigation category Link=> " + productCountInCategory);

		// System.out.println(" Comparing productCountOnnewArrivlasPlp=> " +
		// productCountOnnewArrivlasPlp + " with "
		// + "product Count at Left navigation category Link=> " +
		// productCountInCategory);
		//
		// Reporter.log(" Comparing productCountOnnewArrivlasPlp=> " +
		// productCountOnnewArrivlasPlp + " with "
		// + "product Count at Left navigation category Link=> " +
		// productCountInCategory);
		// subTCList.add("'Compare=> 'productCountOnnewArrivalsPlp'-> " +
		// productCountOnnewArrivlasPlp
		// + " & 'product Count at Left navigation category Link'-> " +
		// productCountInCategory + " Status=> "
		// +
		// (String.valueOf(productCountOnnewArrivlasPlp).equals(String.valueOf(productCountInCategory))));
		//
		// objSA.assertEquals(productCountOnnewArrivlasPlp,
		// productCountInCategory,
		// "productCountOnnewArrivalsPlp=> " + productCountOnnewArrivlasPlp + "
		// expected to equal with"
		// + "product Count at Left navigation category Link=> " +
		// productCountInCategory);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public  static void  verifyNewArrivalsPLPPaginationOld(ArrayList<String> subTCList, SoftAssert objSA)
			throws ParseException, InterruptedException {
		boolean isShowMoreItemButtonExist = false;
		String strPaginatioPageCount = "";
		boolean isShowmoreButtonWorks = false;

		isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationShowMoreButton"), 2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationShowMoreButton")));

		int initialTotalItemCount = 0;
		int itemCounter = 0;

		String itemKey = "";

		List<WebElement> allItems = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));
		System.out.println("allItems Count => " + allItems.size());
		System.out.println("initialTotalItemCount => " + initialTotalItemCount);

		initialTotalItemCount = allItems.size();

		itemCounter = initialTotalItemCount;

		for (int i = 1; i <= initialTotalItemCount; i++) {
			String xpath = "// *[@class='productTileContainer']/div[" + i + "]";

			itemKey = ("i= " + i + "."
					+ getInstance().getDriver().findElement(By.xpath(xpath + "//*[@class='prod-itemkey-num']/a")).getText());
			System.out.println("itemKey=> " + itemKey);
			Reporter.log("itemKey=> " + itemKey);
		}

		if (!isShowMoreItemButtonExist) {
			Reporter.log("'Show more button present=> " + isShowMoreItemButtonExist);

		} else {

			while (isShowMoreItemButtonExist) {

				PLPProductListingPage.click_ShowMoreButton();

				strPaginatioPageCount = PLPProductListingPage.get_PaginationItemsTotalCount().getText();
				System.out.println("strPaginatioPageCount=> " + strPaginatioPageCount);

				allItems = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));
				System.out.println("allItems Count => " + allItems.size());

				int tempCnt = allItems.size();
				itemCounter = tempCnt - initialTotalItemCount;

				System.out.println("tempTotalItemCount => " + initialTotalItemCount);
				System.out.println("itemCounter => " + itemCounter);

				for (int i = initialTotalItemCount + 1; i <= tempCnt; i++) {
					String xpath = "// *[@class='productTileContainer']/div[" + i + "]";
					itemKey = ("i= " + i + "." + getInstance().getDriver()
							.findElement(By.xpath(xpath + "//*[@class='prod-itemkey-num']/a")).getText());
					System.out.println("itemKey=> " + itemKey);
					Reporter.log("itemKey=> " + itemKey);

					// if (itemKey.toString().contains(strElement)) {
					// getInstance().getDriver().findElement(By.xpath(xpath +
					// "//*[@class='ellipsis']")).click();
					// System.out.println("Item ' " + strElement + " ' selected
					// ");
					// break;
					// }
				}

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationShowMoreButton")));

				isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationShowMoreButton"),
						1);
			}
			isShowmoreButtonWorks = true;

			subTCList.add("'show more' button works at 'New arrivals PLP Status=> " + isShowmoreButtonWorks);
			objSA.assertTrue(isShowmoreButtonWorks, "'show more' button works at 'New arrivals PLP=> ");
		}

		strPaginatioPageCount = PLPProductListingPage.get_PaginationItemsTotalCount().getText();
		System.out.println("strPaginatioPageCount=> " + strPaginatioPageCount);

	}

	public  static void  verifyNewArrivalsPLPPaginationNew(int productCountInCategory, ArrayList<String> subTCList,
			SoftAssert objSA) throws ParseException, InterruptedException {

		String strPaginatioPageCount = "";
		int finalPaginationItemCount = 0;
		boolean isPaginationGridWorks = false;
		boolean isPaginationGridPresent = false;
		String nextButtonStatus = "";
		boolean isNextButtonDisabled = false;
		boolean isProductCountMatches = false;
		Thread.sleep(2000);
		isPaginationGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid"), 2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid")));

		int initialTotalItemCount = 0;
		int itemCounter = 0;

		String itemKey = "";

		List<WebElement> allItems = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));
		System.out.println("allItems Count => " + allItems.size());
		System.out.println("initialTotalItemCount => " + initialTotalItemCount);

		initialTotalItemCount = allItems.size();

		itemCounter = initialTotalItemCount;

		for (int i = 1; i <= initialTotalItemCount; i++) {

			itemKey = ("i= " + i + "." + PLPProductListingPage.get_ProductItemKey(i).getText());
			System.out.println("itemKey=> " + itemKey);
			// Reporter.log("itemKey=> " + itemKey);
		}

		if (!isPaginationGridPresent) {
			Reporter.log("Pagination grid present=> " + isPaginationGridPresent);
			isProductCountMatches = itemCounter == productCountInCategory;
			subTCList.add("'ProductCount' at PLP-> " + itemCounter
					+ " and 'Product Count at Left navigation category Link'-> " + productCountInCategory
					+ " match Status=> " + isProductCountMatches);
			objSA.assertTrue(isProductCountMatches,
					"'ProductCount' at PLP and 'Product Count at Left navigation category Link' match");
			objSA.assertEquals(itemCounter, productCountInCategory, " ProductCount at Left navigation category Link => "
					+ productCountInCategory + " expected to equal with 'Product Count at PLP' => " + itemCounter);

		} else {
			nextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
					PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
			isNextButtonDisabled = Boolean.valueOf(nextButtonStatus);

			while (!isNextButtonDisabled) {

				PLPProductListingPage.click_PaginationNextButton();

				strPaginatioPageCount = PLPProductListingPage.get_PaginationItemsTotalCount().getText();

				System.out.println("strPaginatioPageCount=> " + strPaginatioPageCount);

				allItems = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));
				System.out.println("allItems Count => " + allItems.size());

				int dynamicGridCount = allItems.size();

				if (dynamicGridCount > itemCounter) {
					itemCounter = dynamicGridCount;
				} else {
					itemCounter = itemCounter + dynamicGridCount;
				}

				System.out.println("tempTotalItemCount => " + initialTotalItemCount);
				System.out.println("itemCounter => " + itemCounter);

				for (int i = 1; i <= dynamicGridCount; i++) {

					itemKey = ("i= " + i + "." + PLPProductListingPage.get_ProductItemKey(i).getText());
					System.out.println("itemKey=> " + itemKey);
					// Reporter.log("itemKey=> " + itemKey);

				}

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid")));

				nextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
						PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
				isNextButtonDisabled = Boolean.valueOf(nextButtonStatus);

			}
			isPaginationGridWorks = true;

			subTCList.add("'Pagination'  works at 'New arrivals PLP Status=> " + isPaginationGridWorks);
			objSA.assertTrue(isPaginationGridWorks, "'Pagination'  works at 'New arrivals PLP");
			strPaginatioPageCount = PLPProductListingPage.get_PaginationItemsTotalCount().getText();
			finalPaginationItemCount = CommonMethods
					.getNumericValue(
							strPaginatioPageCount
									.substring(strPaginatioPageCount
											.indexOf(PropertyLoader.getInstance()
													.getProperty("Products.PLP.Pagination.ProductCountSubstringText"))
											+ 2));

			System.out.println("finalPaginationItemCount=> " + finalPaginationItemCount);
			isProductCountMatches = itemCounter == finalPaginationItemCount;
			subTCList.add("'ProductCount' at PLP-> " + itemCounter + " and Pagination final count-> "
					+ finalPaginationItemCount + " match Status=> " + isProductCountMatches);
			objSA.assertTrue(isProductCountMatches, "'ProductCount' at PLP and Pagination final count match");
			objSA.assertEquals(itemCounter, finalPaginationItemCount, "Final item count at 'pagination container'=> "
					+ finalPaginationItemCount + " expected to equal with 'ProductCount' at PLP => " + itemCounter);

		}

	}

	public  static void  verifyReditectionFrmNewArrivalsByCategorySectionToSelectedCategoreyPLP(int iTestCaseRow)
			throws Throwable {
		try {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage.Col_TestCaseName);

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password);

			if (!ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA);

			} else {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA_CA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA_CA);

			}

			boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase()
					.contains("UserLoggedIn".toLowerCase());

			CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, userName, password);

			NewArrivalsPage.click_NewArrivals();

			boolean isNewArrivlasByCategorySectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("NewArrivalsPage.NewArrivalsByCategorySection"),
					10);

			Assert.assertTrue(isNewArrivlasByCategorySectionPresent,
					"'New arrivals page'-> 'New arrivals by category'section present");
			List<WebElement> newArrivalsByCategoryList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("NewArrivalsPage.NewArrivalsByCategorySection.CategoryList")));

			int randomCategoryIndex = CommonMethods.getRandomInt(0, (newArrivalsByCategoryList.size() - 1));

			System.out.println("randomCategoryIndex--> " + randomCategoryIndex);

			String selectedCategoryName = CommonMethods
					.getStringTrimmingSpaces(newArrivalsByCategoryList.get(randomCategoryIndex).getText());

			System.out.println("selectedCategoryName-> " + selectedCategoryName);
			Reporter.log("New arrivals by category--> select '" + selectedCategoryName + "' category");

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					newArrivalsByCategoryList.get(randomCategoryIndex));
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					newArrivalsByCategoryList.get(randomCategoryIndex));
			newArrivalsByCategoryList.get(randomCategoryIndex).click();

			Reporter.log("Verify selected category page displayed or not.");
			Thread.sleep(1000);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("NewArrivalsPage.SelectedCategory.AppliedFilterName"),
					30);
			String strAppliedFilterName = CommonMethods
					.getStringTrimmingSpaces(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("NewArrivalsPage.SelectedCategory.AppliedFilterName")),
									"")
							.getText());
			boolean isSelectedCategoryNewArrivalsPageParesent = strAppliedFilterName
					.equalsIgnoreCase(selectedCategoryName);

			Assert.assertTrue(isSelectedCategoryNewArrivalsPageParesent,
					"'New arrivals page'->At 'New arrivals by category'section -> Randomley selected category-> '"
							+ selectedCategoryName + "' page displayed.");

		} catch (Throwable e) {
			e.printStackTrace();

			// logErrorToReporter();
			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();
		}
	}

	public  static void  verifyAddToCartFromTrendingNowSection(int iTestCaseRow) throws Throwable {

		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage.Col_TestCaseName);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA_CA);

		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());

		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, true, userName, password);

		NewArrivalsPage.click_NewArrivals();

		// boolean isRecentlyAddedCarasouelPresent =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("NewArrivlasPage.RecentlyAddedCarasole"),
		// 15);
		//
		//
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.RecentlyAddedCarasole")));
		//
		// List<WebElement> allItemsCountAtrecentlyAddedCarasouel =
		// CommonMethods.getAllElements(getInstance().getDriver(), By
		// .xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.RecentlyAddedCarasole.ProductList")));
		//
		//
		// Reporter.log("'Recently added' carasouel product count=> " +
		// allItemsCountAtrecentlyAddedCarasouel.size());

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole")));

		boolean isTrendingNowCaresouelPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole"), 10);
		Assert.assertTrue(isTrendingNowCaresouelPresent, "New Arrivals page'-> 'Trending now' caresouel present");

		Reporter.log("Added one item to cart from 'Trending now' carasouel");
		String strTrendingNowCarasouelTileXpath = PropertyLoader.getInstance()
				.getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTileList") + "[" + 2 + "]";

		String strCarasouleSeletcedProductName = NewArrivalsPage
				.get_TrendingNowTileProductName(strTrendingNowCarasouelTileXpath).getText();

		strCarasouleSeletcedProductName = CommonMethods.getStringTrimmingSpaces(strCarasouleSeletcedProductName);
		System.out.println("strCarasouleSeletcedProductName--> " + strCarasouleSeletcedProductName);

		String strCarasouleSeletcedProductKey = NewArrivalsPage
				.get_TrendingNowTileProductKey(strTrendingNowCarasouelTileXpath).getText();
		strCarasouleSeletcedProductKey = strCarasouleSeletcedProductKey
				.substring(strCarasouleSeletcedProductKey.indexOf(":") + 1).trim();

		System.out.println("strCarasouleSeletcedProductKey--> " + strCarasouleSeletcedProductKey);

		strCarasouleSeletcedProductName = CommonMethods.getStringTrimmingSpaces(strCarasouleSeletcedProductName);

		NewArrivalsPage.click_TrendingNowTileAddToCart(strTrendingNowCarasouelTileXpath);

		Reporter.log("Verify Product details match or not at 'Mini cart'");
		String strMiniCartProductName = ProductDetailsPage.get_MiniCartProductName().getText();
		strMiniCartProductName = CommonMethods.getStringTrimmingSpaces(strMiniCartProductName);
		boolean isProductNameMatch = strCarasouleSeletcedProductName.equals(strMiniCartProductName);
		System.out.println("isProductNameMatch--> " + isProductNameMatch);

		objSA.assertTrue(isProductNameMatch, "Product name--> 'Trending now carasoule'-> "
				+ strCarasouleSeletcedProductName + " 'Mini cart'-> " + strMiniCartProductName + " match");
		String strMiniCartProductKey = ProductDetailsPage.get_MiniCartProductKey().getText();
		strMiniCartProductKey = strMiniCartProductKey.substring(strMiniCartProductKey.indexOf("#") + 1).trim();
		boolean isProductKeyMatch = strCarasouleSeletcedProductKey.equals(strMiniCartProductKey);
		System.out.println("isProductKeyMatch--> " + isProductKeyMatch);
		objSA.assertTrue(isProductKeyMatch, "Product key--> 'Trending now carasoule'-> "
				+ strCarasouleSeletcedProductKey + " 'Mini cart'-> " + strMiniCartProductKey + " match");

		objSA.assertAll();
	}

	public  static void  verifyPDPRedirectionFromTrendingNowSection(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantHomePage.Col_TestCaseName);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantHomePage.Col_Password_QA_CA);

		}

		boolean isTestCaseNameContainsUserLoggedIn = strTestCase.toLowerCase().contains("UserLoggedIn".toLowerCase());

		CommonMethods.completeSignInAndClearCart(isTestCaseNameContainsUserLoggedIn, false, userName, password);

		NewArrivalsPage.click_NewArrivals();

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole")));
		boolean isTrendingNowCaresouelPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("NewArrivlasPage.TrendingNowCarasole"), 10);
		Assert.assertTrue(isTrendingNowCaresouelPresent, "New Arrivals page'-> 'Trending now' caresouel present");
		Reporter.log("Click on product name at 'Trending now' carasouel");

		String strTrendingNowCarasouelTileXpath = PropertyLoader.getInstance()
				.getProperty("NewArrivlasPage.TrendingNowCarasole.ProductTileList") + "[" + 2 + "]";

		String strCarasouleSeletcedProductName = NewArrivalsPage
				.get_TrendingNowTileProductName(strTrendingNowCarasouelTileXpath).getText();

		strCarasouleSeletcedProductName = CommonMethods.getStringTrimmingSpaces(strCarasouleSeletcedProductName);
		System.out.println("strCarasouleSeletcedProductName--> " + strCarasouleSeletcedProductName);

		String strCarasouleSeletcedProductKey = NewArrivalsPage
				.get_TrendingNowTileProductKey(strTrendingNowCarasouelTileXpath).getText();
		strCarasouleSeletcedProductKey = strCarasouleSeletcedProductKey
				.substring(strCarasouleSeletcedProductKey.indexOf(":") + 1).trim();

		System.out.println("strCarasouleSeletcedProductKey--> " + strCarasouleSeletcedProductKey);

		NewArrivalsPage.get_TrendingNowTileProductName(strTrendingNowCarasouelTileXpath).click();

		Reporter.log("Verify Product details match or not at 'PDP'");
		String strPDPProductName = ProductDetailsPage.get_ItemNameElement().getText();
		strPDPProductName = CommonMethods.getStringTrimmingSpaces(strPDPProductName);
		boolean isProductNameMatch = strCarasouleSeletcedProductName.equals(strPDPProductName);
		System.out.println("isProductNameMatch--> " + isProductNameMatch);
		objSA.assertTrue(isProductNameMatch, "Product name--> 'Trending now carasoule'-> "
				+ strCarasouleSeletcedProductName + " 'PDP'-> " + strPDPProductName + " match");
		String strPDPProductKey = ProductDetailsPage.get_ItemKeyElement().getText().trim();
		strPDPProductKey = strPDPProductKey.substring(strPDPProductKey.indexOf(":") + 1).trim();
		boolean isProductKeyMatch = strCarasouleSeletcedProductKey.equals(strPDPProductKey);
		System.out.println("isProductKeyMatch--> " + isProductKeyMatch);
		objSA.assertTrue(isProductKeyMatch, "Product key--> 'Trending now carasoule'-> "
				+ strCarasouleSeletcedProductKey + " 'PDP'-> " + strPDPProductKey + " match");

		objSA.assertAll();

	}

}

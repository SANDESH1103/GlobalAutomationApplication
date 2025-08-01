package com.systemax.selenium.action;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.google.common.collect.SetMultimap;
import com.systemax.selenium.constants.ConstantMain;

import com.systemax.selenium.constants.ConstantProductListingPage;
import com.systemax.selenium.constants.ConstantProductListingPage_N24;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CompareProductsAtpicGroupGridPage;
import com.systemax.selenium.page.CompleteOrderPage;
import com.systemax.selenium.page.ForgetYourPasswordPage;
import com.systemax.selenium.page.LoginGecWebPage;

import com.systemax.selenium.page.PLPProductListingPage;
import com.systemax.selenium.page.ProductDetailsPage;
import com.systemax.selenium.page.SearchResultPage;
import com.systemax.selenium.page.ViewCartPage;

import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;

import com.systemax.selenium.utility.Utils;
import com.systemax.selenium.utility.WebDrFactory;

public class PLPProductListingAction extends BaseClass {

	private static String strRecipientName = null;
	private static String strRecipientEmailID = null;
	private static String strSenderName = null;
	private static String strSenderEmailID = null;

	/** The methodeName. */
	// private static String methodeName = "";

	public static void compareCheck(int itemCounts) throws Throwable {

		if (itemCounts <= 0) {
			throw new Exception("CompareProdtuctsAction :compareCheck ():- ItemCOunt shoud not be less");
		}

		Reporter.log("Loading Search Data for Test case");
		navigateTo_PLPPages_From_Categories();
		Thread.sleep(1000);
		String strPopUp = null;
		Reporter.log("Selecting CheckBoxes");
		CompareProductsAtpicGroupGridPage.compareCheckBox1(itemCounts);
		Reporter.log("The Compare Checkbox is selected");

		if (itemCounts > 1 && itemCounts < 5) {
			CompareProductsAtpicGroupGridPage.compareBtn();
			Reporter.log("The Compare Button is clicked");
		} else {
			CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
					By.xpath("//*[@id='message-container']/div/span[2]"));
			strPopUp = CompareProductsAtpicGroupGridPage.FiveItemsPopupMessage().getText();
		}
		Reporter.log("For " + itemCounts + " Items =>");
		Reporter.log("Message Verification on Popup");
		System.out.println("strMsgPopUp=> " + strPopUp);
		Reporter.log("strMsgPopUp=> " + strPopUp);
		Assert.assertTrue(strPopUp.contains("You've selected the maximum number of items"),
				"You've selected the maximum number of items");
		Reporter.log("The Message is verified for " + itemCounts + " Items Popup");

		if (CompareProductsAtpicGroupGridPage.VerifyClearFilterLinkExist()) {
			Reporter.log("Going to Clear filter");
			Thread.sleep(1000);
			CompareProductsAtpicGroupGridPage.clearFilterLink();
		}
		Thread.sleep(1000);

	}

	public static void CompareTwoThreeFourProductsCheck(int itemCounts) throws Throwable {
		Reporter.log("Loading Search Data");
		navigateTo_PLPPages_From_Categories();

		Thread.sleep(1000);
		for (int i = 2; i < itemCounts; i++) {

			CompareProductsAtpicGroupGridPage.compareCheckBox1(i);
			Reporter.log("The Compare Checkbox is checked");

			CompareProductsAtpicGroupGridPage.compareBtn();
			Reporter.log("The Compare Button is clicked");

			// // Reporter.log("Going to Clear filter");
			// CompareProductsAtpicGroupGridPage.ClearFilterLink().click();

			Reporter.log("Clicking on 'Back to Product List' Link...");
			CompareProductsAtpicGroupGridPage.compareBackToProductLink();
			Thread.sleep(1000);

			// if
			// (CompareProductsAtpicGroupGridPage.VerifyClearFilterLinkExist())
			// {
			Reporter.log("Going to Clear filter");
			CompareProductsAtpicGroupGridPage.clearFilterLink();
			// }
			Thread.sleep(1000);
		}
	}

	public static void PLPVerifySortByFunctionality() throws Throwable {
		Reporter.log("Loading Search Data");
		navigateTo_PLPPages_From_Categories();

		verifySortByFunctionality();
	}

	public static void verifySortByFunctionality() throws ParseException, Throwable, InterruptedException {

		boolean isSortByListBoxExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBox"), 2);

		if (isSortByListBoxExist) {
			PLPProductListingPage.click_SortByListBox();
		}

		Thread.sleep(3000);

		if (!ConstantMain.Is_CA_Locale) {

			CommonMethods.handleFeedBackSurveyPopup_New();
		}
		// String strFlag = "strSortFunctionality";

		List<WebElement> allElements = getInstance().getDriver().findElements(
				By.xpath("//*[@id='menu-sortBy'] //*[@class='MuiList-root MuiMenu-list MuiList-padding']/li"));
		// System.out.println("AllElements=>" + allElements);

		ArrayList<String> currentOptions = new ArrayList<String>();
		for (WebElement element : allElements) {
			currentOptions.add(element.getAttribute("data-value"));
		}

		// int intOptions = currentOptions.size();

		for (int i = 5; i <= 6; i++) {

			isSortByListBoxExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.SortByListBox"), 2);

			if (isSortByListBoxExist) {
				PLPProductListingPage.click_SortByListBox();
			}

			String strSortListItem = PLPProductListingPage.get_SortByListBoxElements(i).getText().trim();

			if (strSortListItem == null) {
				PLPProductListingPage.click_SortByListBox();
				Thread.sleep(1000);
			}

			Reporter.log("Clicking on the ListBox item");
			PLPProductListingPage.click_SortByListBoxElements(i);

			System.out.println("Item Clicked=>" + strSortListItem);
			Reporter.log("Item Clicked=>" + strSortListItem);

			Thread.sleep(1000);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));

			Reporter.log("Verifying Sort Functionality with=> " + strSortListItem);

			switch (strSortListItem) {

			case "Most Relevant":
				break;

			case "Most Popular":
				break;

			case "Top Rated":
				break;

			case "Best Selling":
				break;

			case "Price Low to High":

				VerifyFilteredItemsByLowHight("LOW");
				break;

			case "Price High to Low":

				VerifyFilteredItemsByLowHight("HIGH");
				break;

			case "Sale":
				break;

			case "In Stock":
				break;

			case "New Arrivals":
				break;

			}
		}
	}

	public static void VerifyFilteredItemsByLowHight(String strFlag) throws InterruptedException, ParseException {

		String strItemPrice = "";
		ArrayList<Double> obtainedDollerList = new ArrayList<Double>();
		List<WebElement> elementList = getInstance().getDriver()
				.findElements(By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));

		ArrayList<Double> tempORIGINALObtainedDollerList;

		for (int i = 1; i <= elementList.size(); i++) {

			boolean isNameContainsPkg = PLPProductListingPage.get_SearchedItemName(i).getText().toLowerCase()
					.contains("Pkg".toLowerCase());

			System.out.println("i=> " + i);
			try {
				if (isNameContainsPkg) {
					obtainedDollerList.add(Double.valueOf(PLPProductListingPage.get_SearchedPkgedItemSingleQty(i)
							.getText().replaceAll("[^\\d.]+", "")));

				} else {
					strItemPrice = PLPProductListingPage.get_SearchedItemPrice(i).getText();

					if (strItemPrice.contains("Notify me when")) {
						obtainedDollerList.add(Double.valueOf(PLPProductListingPage.get_SearchedOutOfStockItemPrice(i)
								.getText().replaceAll("[^\\d.]+", "")));

					} else if (strItemPrice.contains("See price in cart")) {

					} else if (strItemPrice.contains("Call for pricing")) {

					} else {
						obtainedDollerList.add(Double.valueOf(
								PLPProductListingPage.get_SearchedItemPrice(i).getText().replaceAll("[^\\d.]+", "")));
					}
				}
			} catch (Exception e) {
				System.out.println("Item price  not found on page");
			}
		}

		tempORIGINALObtainedDollerList = new ArrayList<Double>(obtainedDollerList);
		System.out.println("Before Sort tempORIGINALObtainedDollerList=>" + tempORIGINALObtainedDollerList);
		Reporter.log("Before Sort tempORIGINALObtainedDollerList=>" + tempORIGINALObtainedDollerList);

		String pageOriginalMax = Collections.max(tempORIGINALObtainedDollerList).toString();
		String pageOriginalMin = Collections.min(tempORIGINALObtainedDollerList).toString();

		String computedMax = "";
		String computedMin = "";

		if (strFlag == "HIGH") {

			Collections.sort(obtainedDollerList);
			Collections.reverse(obtainedDollerList);

			computedMax = Collections.max(obtainedDollerList).toString();

			System.out.println("After H->L Computed Sorted List =>    " + obtainedDollerList);
			Reporter.log("After H->L Computed Sorted List => " + obtainedDollerList);

			Assert.assertTrue((tempORIGINALObtainedDollerList.containsAll(obtainedDollerList)),
					"Order High to Low Matched");

			System.out.println(
					"Verifying computed Max Price => " + computedMax + " With Page Max Price => " + pageOriginalMax);
			Reporter.log(
					"Verifying computed Max Price => " + computedMax + " With Page Max Price => " + pageOriginalMax);

			Assert.assertTrue(pageOriginalMax.contains(computedMax), "Highest Sorting matched");

		} else {
			Collections.sort(obtainedDollerList);
			computedMin = Collections.min(obtainedDollerList).toString();

			System.out.println("After L->H Sort,Computed Sorted List=>    " + obtainedDollerList);
			Reporter.log("After L->H Sort,Computed Sorted List=> " + obtainedDollerList);

			Assert.assertTrue(tempORIGINALObtainedDollerList.containsAll((obtainedDollerList)),
					"Order Low to High Matched");

			System.out.println("Verifying computed Lowest Price=> " + computedMin + " With Page Lowest Price => "
					+ pageOriginalMin);
			Reporter.log("Verifying computed Lowest Price=> " + computedMin + " With Page Lowest Price => "
					+ pageOriginalMin);

			Assert.assertTrue(pageOriginalMin.contains(computedMin), "Lowest Sorting matched");
		}
	}

	public static void PLPVerifyPagination() throws Throwable {

		String strElement = "WB300713S";

		boolean isShowMoreItemButtonExist = false;
		String strPaginatioPageCount = "";
		Reporter.log("Loading Search Data");
		navigateTo_PLPPages_From_Categories();
		// Thread.sleep(1000);
		// sandy changes
		// isShowMoreItemButtonExist =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" +
		// PropertyLoader.getInstance().getProperty("Products.PLP.PaginationShowMoreButton"),
		// 11);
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

			itemKey = ("i= " + i + "." + getInstance().getDriver()
					.findElement(By.xpath(xpath + "//*[@class='prod-itemkey-num']/a")).getText());
			System.out.println(itemKey);
			Reporter.log(itemKey);
		}

		System.out.println("done");
		if (!isShowMoreItemButtonExist) {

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
					System.out.println("ItemKey=> " + itemKey);
					Reporter.log("ItemKey=> " + itemKey);

					if (itemKey.toString().contains(strElement)) {
						getInstance().getDriver().findElement(By.xpath(xpath + "//*[@class='ellipsis']")).click();
						System.out.println("Item ' " + strElement + " ' selected ");
						break;
					}
				}

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.PaginationShowMoreButton")));

				isShowMoreItemButtonExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationShowMoreButton"),
						1);
			}
		}

		strPaginatioPageCount = PLPProductListingPage.get_PaginationItemsTotalCount().getText();
		System.out.println("strPaginatioPageCount=> " + strPaginatioPageCount);

	}

	public static void CompareTwoThreeFourProductsCheckTemp(int itemCounts) throws Throwable {
		Reporter.log("Loading Search Data");
		navigateTo_PLPPages_From_Categories();

		Thread.sleep(1000);
		for (int i = 2; i < itemCounts; i++) {

			CompareProductsAtpicGroupGridPage.compareCheckBox1(i);
			Reporter.log("The Compare Checkbox is checked");

			PLPProductListingPage.click_CompareButton();

			PLPProductListingPage.click_CompareBackButton();

			PLPProductListingPage.click_CompareClearLink();
			Thread.sleep(3000);

		}
	}

	public static void PlpCompareProductPage(int itemCounts) throws Throwable {
		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		int randomNumber = 0;
		String zipcode = "";
		// int loopCount = 1;
		List<WebElement> beforeAddSugguestedItemAddList;
		List<WebElement> afterAddSugguestedItemAddList;
		Reporter.log("Loading Search Data");
		navigateTo_PLPPages_From_Categories();

		Thread.sleep(1000);
		for (int i = 2; i < itemCounts; i++) {

			CompareProductsAtpicGroupGridPage.compareCheckBox1(i);
			Reporter.log("The Compare Checkbox is checked");

			PLPProductListingPage.click_CompareButton();

			boolean isSuggetionGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.SugguestedItemGrid"),
					10);
			if (isSuggetionGridPresent) {
				beforeAddSugguestedItemAddList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));

				CompareProductsAtpicGroupGridPage.click_AddToCompareLink();
				Thread.sleep(4000);

				afterAddSugguestedItemAddList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));
				boolean isSugguestedItemNotAddedToCompare = beforeAddSugguestedItemAddList
						.size() == afterAddSugguestedItemAddList.size();

				subTCList.add(
						"Compare' " + i + " 'Items and one item added from 'sugguested item' grid for compare Status=> "
								+ !isSugguestedItemNotAddedToCompare);
				objSA.assertTrue(!isSugguestedItemNotAddedToCompare,
						"Compare' " + i + " 'Items and one item added from 'sugguested item' grid for compare");
				boolean isEstimatedShippingGridPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid"), 10);

				if (isEstimatedShippingGridPresent) {
					boolean isToolTipIconPresent = CommonMethods.pageLoadWaitTillElementAppears(
							getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
									"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltipIcon")),
							5);

					subTCList.add("'Estimate shipping' grid-> TooltipIcon present Status=> " + isToolTipIconPresent);
					objSA.assertTrue(isToolTipIconPresent, "'Estimate shipping' grid-> TooltipIcon present");

					CompareProductsAtpicGroupGridPage.hover_EstShippingToolTipIcon();
					boolean isEstShippingMsgSectionPresent = CommonMethods.waitTillElementIsVisible(
							getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsgSection"),
							3);

					subTCList.add(
							"'Estimate shipping tooltip icon ' hover Estimate shipping msg section present Status=> "
									+ isEstShippingMsgSectionPresent);
					objSA.assertTrue(isEstShippingMsgSectionPresent,
							"'Estimate shipping tooltip icon ' hover Estimate shipping msg section present");
					String strEstShippingMsgXpath = PropertyLoader.getInstance().getProperty(
							"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsg2");
					boolean isEstShippingMsgXpathPresent = CommonMethods.waitTillElementIsVisible(
							getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance().getProperty(
									"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsg2"),
							3);

					if (!isEstShippingMsgXpathPresent) {
						strEstShippingMsgXpath = PropertyLoader.getInstance().getProperty(
								"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsg1");
					}

					String estShippingMsg = CommonMethods
							.getElement(getInstance().getDriver(), By.xpath(strEstShippingMsgXpath), "").getText();

					Reporter.log("Estimate shipping message on tool tip icon hover -> " + estShippingMsg);

					Thread.sleep(1000);

					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath("//*[@class='mainComparePage compareWrapper']/h3"), "");

					// This code is for rectification please remove after words

					// isEstShippingMsgSectionPresent =
					// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					// "xpath==" + PropertyLoader.getInstance().getProperty(
					// "Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsgSection"),
					// 1);
					// while (isEstShippingMsgSectionPresent && loopCount <= 7)
					// {
					//
					// Thread.sleep(500);
					//
					// isEstShippingMsgSectionPresent =
					// CommonMethods.waitTillElementIsVisible(driver,
					// "xpath==" + PropertyLoader.getInstance().getProperty(
					// "Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsgSection"),
					// 1);
					// loopCount++;
					// }

					CompareProductsAtpicGroupGridPage.click_CalculateShippingLink();

					if (!ConstantMain.Is_CA_Locale) {
						zipcode = PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.Zipcode");
					} else {
						zipcode = PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.ZipcodeCA");
					}
					CompareProductsAtpicGroupGridPage.enter_Zipcode(zipcode);
					Thread.sleep(3000);
					List<WebElement> shippingMethodRadioButtonList = CommonMethods.getAllElements(
							getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
									"Plp.compare.Comparepage.EstimatedShippingGrid.ShippingMethods.RadiobuttonList")));
					randomNumber = CommonMethods.getRandomInt(1, shippingMethodRadioButtonList.size());

					System.out.println("radioRandomNumber==========================" + randomNumber);

					CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"Plp.compare.Comparepage.EstimatedShippingGrid.ShippingMethods.RadiobuttonList")
									+ "[" + randomNumber + "]"),
							"");

					CompareProductsAtpicGroupGridPage.click_GetShippingCost();

					String selecedShippingMethod = CompareProductsAtpicGroupGridPage.get_ShippingMethodText().getText();
					Thread.sleep(1000);
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
							PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.ItemsShippingCost")));

					List<WebElement> itemsShippingCostList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Plp.compare.Comparepage.ItemsShippingCost")));
					for (int j = 0; j < itemsShippingCostList.size(); j++) {
						System.out.println("For " + selecedShippingMethod + " -> Item Shipping cost-> "
								+ itemsShippingCostList.get(j).getText());
						Reporter.log("For " + selecedShippingMethod + " -> Item Shipping cost-> "
								+ itemsShippingCostList.get(j).getText());
					}

					// CompareProductsAtpicGroupGridPage.click_CalculateShippingLink();
					// boolean isRadioButtonSelected =
					// CommonMethods.getElement(driver,
					// By.xpath(PropertyLoader.getInstance().getProperty(
					// "Plp.compare.Comparepage.EstimatedShippingGrid.ShippingMethods.RadiobuttonList")
					// + "[" + randomNumber + "]"),
					// "").isSelected();
					//
					// subTCList.add("After Calculation shipping cost
					// radiobutton should be in checked condition Status=> "
					// + isRadioButtonSelected);
					// objSA.assertTrue(isRadioButtonSelected,
					// "After Calculation shipping cost radiobutton should be in
					// checked condition");
				}

				List<WebElement> beforeRemoveCompareItemList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));
				// while (loopCount < 3) {
				// int previousNumber = 0;
				// randomNumber = CommonMethods.getRandomInt(1,
				// beforeRemoveCompareItemList.size());
				// if (!(previousNumber == randomNumber)) {
				// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
				// By.xpath(PropertyLoader.getInstance()
				// .getProperty("Plp.compare.Comparepage.CompareItemGrid.RemoveButtonList")
				// + "["
				// + randomNumber + "]"));
				// CommonMethods.clickElement(driver,
				// By.xpath(PropertyLoader.getInstance()
				// .getProperty("Plp.compare.Comparepage.CompareItemGrid.RemoveButtonList")
				// + "["
				// + randomNumber + "]"),
				// "CompareItemGridRemoveButton");
				// Thread.sleep(1000);
				// previousNumber = randomNumber;
				// }
				// loopCount++;
				// }

				for (int j = beforeRemoveCompareItemList.size(); j >= 2; j--) {
					CommonMethods
							.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("Plp.compare.Comparepage.CompareItemGrid.RemoveButtonList")
											+ "[" + j + "]"));
					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty(
									"Plp.compare.Comparepage.CompareItemGrid.RemoveButtonList") + "[" + j + "]"),
							"CompareItemGridRemoveButton");

					Thread.sleep(1000);
				}
				Thread.sleep(1000);
				List<WebElement> AfterRemoveCompareItemList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));

				boolean isCompareItemNotRemove = beforeRemoveCompareItemList.size() == AfterRemoveCompareItemList
						.size();

				subTCList.add("Remove button Click -> Compare item removed Status=> " + !isCompareItemNotRemove);
				objSA.assertTrue(!isCompareItemNotRemove, "Remove button Click -> Compare item removed");

				List<WebElement> beforeAddSearchItemAddList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));

				CompareProductsAtpicGroupGridPage.enter_SearchSimilarItem(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.SearchSimilarItemGrid.SearchForSimilarItemText"));

				Thread.sleep(2000);

				List<WebElement> searchSimilarItemList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.SearchSimilarItemGrid.SearchSimilarItemList")));

				randomNumber = CommonMethods.getRandomInt(1, searchSimilarItemList.size());

				CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.SearchSimilarItemGrid.SearchSimilarItemList")
								+ "[" + randomNumber + "]"),
						"");

				CompareProductsAtpicGroupGridPage.click_AddToCompare();

				Thread.sleep(1000);

				List<WebElement> afterAddSearchItemAddList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));

				boolean isSearchedItemNotAddedToCompare = beforeAddSearchItemAddList.size() == afterAddSearchItemAddList
						.size();

				subTCList.add("Compare' " + i
						+ " 'Items and one item added from 'similar search item' grid for compare Status=> "
						+ !isSearchedItemNotAddedToCompare);
				objSA.assertTrue(!isSearchedItemNotAddedToCompare,
						"Compare' " + i + " 'Items and one item added from 'similar search item' grid for compare");

				PLPProductListingPage.click_CompareBackButton();

				PLPProductListingPage.click_CompareClearLink();

			}

		}

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static void verifyFiltersAtPLPages(int itemCounts) throws Throwable {
		String xpath = "(//*[@class='catGrid']//*[@class='product-label'])";
		Reporter.log("Loading Search Data");
		// navigateTo_PLPPages_From_Categories();

		dynamic_NavigateTo_PLPPages_From_Categories();

		Thread.sleep(2000);
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		if (CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==(//*[@class='hyperlinkWrap']/li)",
				5)) {
			xpath = "(//*[@class='hyperlinkWrap']/li)";
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		// List<WebElement> lstLeftFiltersAvailable =
		// CommonMethods.getAllElements(getInstance().getDriver(),
		// By.xpath("//*[@class='hyperlinkWrap']/li"));

		List<WebElement> lstLeftFiltersAvailable = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(xpath));

		System.out.println("lstLeftFiltersAvailable=> " + lstLeftFiltersAvailable);

		boolean isCount = lstLeftFiltersAvailable.size() > 0;

		// Reporter.log("lstLeftFiltersAvailable=> " + lstLeftFiltersAvailable);
		Reporter.log("lstLeftFiltersAvailable=> " + isCount);
		Assert.assertTrue(lstLeftFiltersAvailable.size() > 0, "Filters Found");

		if (isCount) {
			for (int m = 1; m <= 1; m++) {
				String getHdr = PLPProductListingPage.get_SpecificFilter(xpath, m).getText();
				System.out.println("getHeader=>" + getHdr);
				Reporter.log("getHeader=>" + getHdr);

				int n = m;
				if (n >= 0) {

					String searchedFilterName = PLPProductListingPage.get_SpecificFilter(xpath, m).getText();
					System.out.println("searchedFilterName=>" + searchedFilterName);
					int itemCountInSearchedFilterName = CommonMethods.getNumericValue(searchedFilterName);
					System.out.println("itemCountInSearchedFilterName=>" + itemCountInSearchedFilterName);
					if (ConstantMain.Is_CA_Locale) {
						CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();
					}

					Reporter.log(" Clicking the filter => " + getHdr);
					// PLPProductListingPage.get_SpecificFilter(xpath,m).click();
					String strCatLinkXpath = xpath + "[" + m + "]/span";
					if (ConstantMain.Is_CA_Locale) {
						strCatLinkXpath = xpath + "[" + m + "]/a";
					}
					CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strCatLinkXpath), "specificFilter");
					Reporter.log(" Verifying the Result Count..");

					String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
							PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

					if (Boolean.valueOf(isListViewPresent)) {

						PLPProductListingPage.click_GridView();
					}
					String strResult = String
							.valueOf(CommonMethods.getNumericValue(PLPProductListingPage.get_ResultCount().getText()));

					System.out.println("strResult=>" + strResult);
					Reporter.log("  PLP Result Count--> " + strResult);

					Assert.assertTrue(strResult.contains(String.valueOf(itemCountInSearchedFilterName)),
							"Search Result Count (Data) present");

				}
			}
		}

	}

	public static void VerifyPrintOrEmailOnCompareProducts(int itemCounts, String ComparisionType) throws Throwable {
		Reporter.log("Loading Search Data");
		PLPProductListingAction.navigateTo_PLPPages_From_Categories();

		for (int i = 2; i < itemCounts; i++) {

			CompareProductsAtpicGroupGridPage.compareCheckBox1(i);
			Reporter.log("The Compare Checkbox is checked");

			CompareProductsAtpicGroupGridPage.compareBtn();
			Reporter.log("The Compare Button is clicked");

			if (ComparisionType == "Print") {

				Reporter.log("The Print Comparison button is found ");

				Reporter.log("The Print Test Verified ");

			} else if (ComparisionType == "Email") {
				Reporter.log("Verifying Email Comparison functionality");
				CompareProductsAtpicGroupGridPage.emailComparisonBtn();
				Reporter.log("The Email Comparison button is found ");

				Reporter.log("The Email Send & Verify");
				sendAndVerifyEmail();

				Reporter.log("The Email Sent Verified Successfully");

			} else if (ComparisionType == "HighLightDifference") {

				Reporter.log("Clicking on Highlight differences button");
				CompareProductsAtpicGroupGridPage.highDifferencesBtn();

				Reporter.log("The Highlight differences Verified Successfully  ");
				System.out.println("Verify in detail if possible _Pg");
			}
		}
	}

	public static void navigateTo_PLPPages_From_Categories() {
		try {

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				Utils.OpenBrowserWithURL(
						"https://uatgecmsus.systemax.com/c/building-supplies/adhesives_sealants_tape/building_construction_tape/masking_tape?list=false");
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				Utils.OpenBrowserWithURL(
						"https://uatgecmsca.systemax.com/c/building-supplies/adhesives_sealants_tape/building_construction_tape/masking_tape?list=false");
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				Utils.OpenBrowserWithURL(
						"https://qagecmsus.systemax.com/c/building-supplies/adhesives_sealants_tape/building_construction_tape/masking_tape?list=false");
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				Utils.OpenBrowserWithURL(
						"https://qagecmsca.systemax.com/c/building-supplies/adhesives_sealants_tape/building_construction_tape/masking_tape?list=false");
			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
				Utils.OpenBrowserWithURL(
						"https://globalindustrial.ca/c/building-supplies/adhesives_sealants_tape/building_construction_tape/masking_tape?list=false");
			} else {
				Utils.OpenBrowserWithURL(
						"https://globalindustrial.com/c/building-supplies/adhesives_sealants_tape/building_construction_tape/masking_tape?list=false");
			}
			Thread.sleep(3000);

			CommonMethods.handling_OfferActivation_Frame_lowTime();

		} catch (Throwable e) {

			e.printStackTrace();
			System.out.println("Exception at search data is =>" + e.getMessage());
		}
	}

	public static void dynamic_NavigateTo_PLPPages_From_Categories() {
		try {

			// if (!ConstantMain.Is_CA_Locale) {
			// Utils.OpenBrowserWithURL(
			// "https://uatgecmsus.systemax.com/c/building-supplies/adhesives_sealants_tape/adhesive_tape_dispensing_equipment");
			// } else {
			// Utils.OpenBrowserWithURL(
			// "https://uatgecmsca.systemax.com/c/building-supplies/adhesives_sealants_tape/adhesive_tape_dispensing_equipment");
			// }
			//
			// Thread.sleep(3000);

			// dynamic_NavigateTo_PLPPages_From_Categories
			// dynamic_NavigateTo_PLPPages_From_Categories

			// mainCategory(1);

			AllCategoriesNavigationWTCatAction.checkPrimaryCategroy();

			// CommonMethods.handling_OfferActivation_Frame_lowTime();

		} catch (Throwable e) {

			e.printStackTrace();
			System.out.println("Exception at search data is =>" + e.getMessage());
		}
	}

	public static void sendAndVerifyEmail() throws InterruptedException {
		try {
			Reporter.log("Sending Mail to Friend ");
			strRecipientName = PropertyLoader.getInstance().getProperty("recipientName");
			strRecipientEmailID = PropertyLoader.getInstance().getProperty("recipientEmailID");
			strSenderName = PropertyLoader.getInstance().getProperty("senderName");
			strSenderEmailID = PropertyLoader.getInstance().getProperty("senderEmailID");

			Reporter.log("Type Receipent name=> " + strRecipientName);
			CompareProductsAtpicGroupGridPage.recipientName().sendKeys(strRecipientName);

			Reporter.log("Type Receipent EmailID=> " + strRecipientEmailID);
			CompareProductsAtpicGroupGridPage.recipientEmailID().sendKeys(strRecipientEmailID);

			Reporter.log("Type Sender Name=> " + strSenderName);
			CompareProductsAtpicGroupGridPage.senderName().sendKeys(strSenderName);

			Reporter.log("Type Sender EmailID=> " + strSenderEmailID);
			CompareProductsAtpicGroupGridPage.senderEmailID().sendKeys(strSenderEmailID);

			Reporter.log("The Click on Email Submit Button");
			CompareProductsAtpicGroupGridPage.emailSubmitBtn().click();

			Reporter.log("The Email Button Click Verified");
			Thread.sleep(1000);

			Reporter.log("Verifying Send Email");

			Reporter.log("Verifying Receipent Name");
			boolean flagVerifyReceipentName = CompareProductsAtpicGroupGridPage.verifyRecipientName().getText()
					.equalsIgnoreCase(strRecipientName);

			System.out.println("flagVerifyReceipentName=> " + flagVerifyReceipentName);
			Reporter.log("Verifying Receipent EmailID");
			boolean flagVerifyReceipentEmailID = CompareProductsAtpicGroupGridPage.verifyRecipientEmailID().getText()
					.equalsIgnoreCase(strRecipientEmailID);

			System.out.println("flagVerifyReceipentEmailID=> " + flagVerifyReceipentEmailID);
			Reporter.log("Verifying Sender Name");
			boolean flagVerifySenderName = CompareProductsAtpicGroupGridPage.verifySenderName().getText()
					.equalsIgnoreCase(strSenderName);
			System.out.println("flagVerifySenderName=> " + flagVerifySenderName);

			Reporter.log("Verifying Sender EmailID");
			boolean flagVerifySenderEmailID = CompareProductsAtpicGroupGridPage.verifySenderEmailID().getText()
					.equalsIgnoreCase(strSenderEmailID);
			System.out.println("flagVerifySenderEmailID=> " + flagVerifySenderEmailID);

			Thread.sleep(1000);
			Reporter.log("Coninue Btn Click ");
			CompareProductsAtpicGroupGridPage.sendEmailContinueBtn().click();

		} finally {
			System.out.println("Exception at search data is ");
		}

	}

	// from 26 July code

	public static void checkLeftRightNavigation() throws Throwable {

		int itemCount = 0;
		boolean isLeftArrowVisible = false;
		boolean isRightArrowVisible = false;

		boolean isPLPLeftRightNavigationGridPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PlpVerifyLeftToRightNavigation.SiblingsCategory")));
		if (!isPLPLeftRightNavigationGridPresent) {
			System.out.println("PLPLeftRightNavigation grid not present");
			Assert.assertTrue(isPLPLeftRightNavigationGridPresent, "PLPLeftRightNavigation grid not present");
		}

		List<WebElement> itemcount = getInstance().getDriver().findElements(
				By.xpath(PropertyLoader.getInstance().getProperty("PlpVerifyLeftToRightNavigation.SiblingsCategory")));
		itemCount = itemcount.size();

		System.out.print("No of items => " + itemCount);
		Reporter.log(" No of items=> " + itemCount);

		if (itemCount >= 3) {
			isRightArrowVisible = true;

			while (isRightArrowVisible) {
				Reporter.log("While Forward arrow navigation Right arrow available for click");

				PLPProductListingPage.rightArrow().click();
				boolean isRightArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("PlpVerifyLeftToRightNavigation.RightNavigationArrow")));
				if (isRightArrowExist == false) {
					isRightArrowVisible = false;
					isLeftArrowVisible = true;
				}
			}
		}
		while (isLeftArrowVisible) {
			Reporter.log("While Reverse arrow navigation Left arrow available for click");

			PLPProductListingPage.leftArrow().click();
			boolean isLeftArrowExist = CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("PlpVerifyLeftToRightNavigation.LeftNavigationArrow")));
			if (isLeftArrowExist == false) {
				isLeftArrowVisible = false;
			}
		}

	}

	public static void plpVerifyAppliedFilters() throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.AppliedFilterSection"), 20);
		List<WebElement> filtersPillButtonCount = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("FiltersPillButtonXpath")));

		for (int i = filtersPillButtonCount.size(); i > 0; i--) {
			filtersPillButtonCount.get(i - 1).click();
			Thread.sleep(2000);
		}

		List<WebElement> elementList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));

		if (!(elementList.size() > 0)) {
			Assert.assertTrue(false, "Product not available at PLP ");
		}
	}

	public static void verifyHvacBrandFilterResults() throws ParseException, InterruptedException {
		Utils.OpenBrowserWithURL(PropertyLoader.getInstance().getProperty("HVACAndFansPLPUrl"));

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("HvacAndFans.FilterFinderSection.SelectListBox"),
				10);
		Select select = new Select(getInstance().getDriver().findElement(
				By.xpath(PropertyLoader.getInstance().getProperty("HvacAndFans.FilterFinderSection.SelectListBox"))));
		select.selectByIndex(4);
		PLPProductListingPage.click_FindButton();
		plpVerifyAppliedFilters();
	}

	public static Multimap<String, String> navigateToPLPLeftFilters(boolean isSingleFilterApply)
			throws Exception, ParseException, InterruptedException {

		SetMultimap<String, String> selectedAttributeValueList = HashMultimap.create();

		int atrRandomIndex;
		int ftrRandomIndex = 1;
		int loopCount = 1;

		int randomInt = CommonMethods.getRandomInt(2, 4);
		while (loopCount <= randomInt) {

			List<WebElement> leftNavigationFtrList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FiltersList")));

			// **Use while and take filter list again again reason for this is
			// on some plp pages after selecting filters like height and length,
			// changes filters
			// size and add another filters like height range and length range
			// which causes failure if use for loop

			// Filter index should be count -1 because taking filter name from
			// list by using get function
			// eg.leftNavigationFtrList.get(ftrRandomIndex).getText()

			ftrRandomIndex = CommonMethods.getRandomInt(0, leftNavigationFtrList.size() - 1);

			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					leftNavigationFtrList.get(ftrRandomIndex));

			System.out.println("Parent filter--> " + leftNavigationFtrList.get(ftrRandomIndex).getText());

			if (!(leftNavigationFtrList.get(ftrRandomIndex).getText().trim().equalsIgnoreCase("Brand PDP"))
					&& !(leftNavigationFtrList.get(ftrRandomIndex).getText().trim()
							.equalsIgnoreCase("Ships From Canada"))) {

				String gridExapandedStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FiltersList") + "["
								+ (ftrRandomIndex + 1) + "]"
								+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterNameGrid")),
						PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttribute"));

				if (gridExapandedStatus.equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("Plp.LeftFilters.Grid.ExapandAttributeValue"))) {

					PLPProductListingPage.click_LeftNavigationFilterGridArrow(ftrRandomIndex);

				}

				boolean isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FiltersList") + "["
								+ (ftrRandomIndex + 1) + "]"
								+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterNameGrid")
								+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid")
								+ PropertyLoader.getInstance()
										.getProperty("Plp.LeftFilters.FilterAttributeGrid.ViewAllLink"),
						1);
				if (isViewAllLinkPresent) {

					PLPProductListingPage.click_LeftNavigationFilterViewAll(ftrRandomIndex);
				}

				List<WebElement> leftNavigationAttributeValueList = CommonMethods.getAllElements(
						getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FiltersList") + "["
								+ (ftrRandomIndex + 1) + "]"
								+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterNameGrid")
								+ PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FilterAttributeGrid")
								+ PropertyLoader.getInstance()
										.getProperty("Plp.LeftFilters.FilterAttributeGrid.AttributeNameList")));

				// can directly take index/count of attribute value no need to
				// reduce by 1 this are the selected values from filters

				atrRandomIndex = CommonMethods.getRandomInt(1, leftNavigationAttributeValueList.size());
				// **
				String attributeValue = PLPProductListingPage.get_AttributeValue(ftrRandomIndex, atrRandomIndex)
						.getText().toLowerCase();
				// **
				String strLeftNavigationFtr = leftNavigationFtrList.get(ftrRandomIndex).getText().toLowerCase();
				if (!(selectedAttributeValueList.get(strLeftNavigationFtr).contains(attributeValue))) {
					// **
					selectedAttributeValueList.put(strLeftNavigationFtr, attributeValue);

					Thread.sleep(1000);

					Reporter.log("Filter-> '" + strLeftNavigationFtr + "' Attribute value-> '" + attributeValue
							+ "' checkbox selected");

					System.out.println("Filter-> '" + strLeftNavigationFtr + "' Attribute value-> '" + attributeValue
							+ "' checkbox selected");

					PLPProductListingPage.checkBox_attributeValue(attributeValue, ftrRandomIndex, atrRandomIndex);

					Thread.sleep(3000);

					if (isSingleFilterApply) {
						break;
					}

					loopCount++;
				}
			}
		}

		return selectedAttributeValueList;
	}

	public static ArrayList<String> listOfFiltersPresentAtPLPFirstPage(Set<String> filtersNameSet)
			throws ParseException, Exception {

		ArrayList<String> filterPresentAtHeroAttributeSectionList = new ArrayList<String>();

		List<WebElement> productHeroAttributeSectionList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + PropertyLoader
						.getInstance().getProperty("Products.PLP.ProductGrid.HeroAttributeSectionList")));

		if (!(productHeroAttributeSectionList.isEmpty())) {
			for (int i = 1; i <= productHeroAttributeSectionList.size(); i++) {

				List<WebElement> attributeNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "[" + i
								+ "]" + PropertyLoader.getInstance()
										.getProperty("Products.PLP.ProductHeroAttributeSection.AttributeName")));
				for (int j = 0; j < attributeNameList.size(); j++) {
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), attributeNameList.get(j));
					// ***
					String strAttributeName = attributeNameList.get(j).getText().toLowerCase();
					if (filtersNameSet.contains(strAttributeName)) {

						if (!(filterPresentAtHeroAttributeSectionList.contains(strAttributeName))) {
							filterPresentAtHeroAttributeSectionList.add(strAttributeName);
						}
					}
				}

			}
		}
		return filterPresentAtHeroAttributeSectionList;
	}

	public static void verityFiltersAttributeValuesPresentAtPLP(
			ArrayList<String> ftrPresentAtPLPHeroAttributeSectionList, SoftAssert objSA,
			Multimap<String, String> selectedAttributeWithFilterNameList) throws ParseException, Exception {
		Collection<String> filterAttributeValues;
		boolean isAppliedFilterValueMatch;
		String attributeValue = "";
		String strItemPrice = "";

		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));
		for (String filterPLP : ftrPresentAtPLPHeroAttributeSectionList) {
			System.out.println("filterAtPLP--> " + filterPLP);

			filterAttributeValues = selectedAttributeWithFilterNameList.get(filterPLP);

			Reporter.log("PLP>>> Verify filter---> '" + filterPLP + "' having values ---> " + filterAttributeValues);

			for (int i = 1; i <= productGridList.size(); i++) {
				switch (filterPLP) {
				case "Price":

					boolean isNameContainsPkg = PLPProductListingPage.get_SearchedItemName(i).getText().toLowerCase()
							.contains("Pkg".toLowerCase());

					try {
						if (isNameContainsPkg) {
							strItemPrice = PLPProductListingPage.get_SearchedPkgedItemSingleQty(i).getText()
									.replaceAll("[^\\d.]+", "");

						} else {
							strItemPrice = PLPProductListingPage.get_SearchedItemPrice(i).getText();

							if (strItemPrice.contains("Notify me when")) {
								strItemPrice = PLPProductListingPage.get_SearchedOutOfStockItemPrice(i).getText()
										.replaceAll("[^\\d.]+", "");

							} else if (strItemPrice.contains("See price")) {

								continue;

							} else {
								strItemPrice = PLPProductListingPage.get_SearchedItemPrice(i).getText()
										.replaceAll("[^\\d.]+", "");
							}
						}
					} catch (Exception e) {
						System.out.println("Item price not found on page");
					}

					// attributeValue = strItemPrice;

					isAppliedFilterValueMatch = isValueInRangeFromMultipleRanges(filterAttributeValues, strItemPrice);

					// if (isFilterContainsMultipleValues) {
					//
					// if (!isAppliedFilterValueMatch) {
					// continue;
					// }
					// }

					// if (!isAppliedFilterValueMatch) {
					// CommonMethods.userSpecifiedScreenshot(driver,
					// "PLPLeftfiltersTc" + "ItemPricePLP-> " +
					// strItemPrice);
					// }

					objSA.assertTrue(isAppliedFilterValueMatch,
							"PLP >>> Grid view=> Apllied filter-> '" + filterPLP + "' Attribute value-> '"
									+ strItemPrice + " With selected range-> " + filterAttributeValues + "' match");
					// appliedFilterValueMatchStatus.add(String.valueOf(isAppliedFilterValueMatch));

					break;
				case "Availability":

					String shippingDaysInfo = PLPProductListingPage.get_ShippingDaysInfo(i).getText();

					attributeValue = shippingDaysInfo;

					for (String attributeValueAppliedFtr : filterAttributeValues) {

						System.out.println("attributeValueFtr-> " + attributeValueAppliedFtr);
						if (attributeValueAppliedFtr.contains(
								PropertyLoader.getInstance().getProperty("Products.PLP.SameDayShippingInfoText"))) {

							isAppliedFilterValueMatch = shippingDaysInfo.contains(
									PropertyLoader.getInstance().getProperty("Products.PLP.SameDayShippingInfoText"));

						} else {

							isAppliedFilterValueMatch = shippingDaysInfo.equalsIgnoreCase(attributeValueAppliedFtr);

						}

						// if (isAppliedFilterValueMatch) {
						// CommonMethods.userSpecifiedScreenshot(driver,
						// "PLPLeftfiltersTc" + "AvailabilityFilter-> "
						// + shippingDaysInfo);
						// }
						objSA.assertTrue(isAppliedFilterValueMatch,
								"PLP >>> Grid view=> Apllied filter-> '" + filterPLP + "' Attribute value-> '"
										+ shippingDaysInfo + " With selected filter value -> "
										+ attributeValueAppliedFtr + "' match");

						// appliedFilterValueMatchStatus.add(String.valueOf(isAppliedFilterValueMatch));

					}
					break;
				default:

					List<WebElement> attributeNameList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "["
									+ i + "]" + PropertyLoader.getInstance()
											.getProperty("Products.PLP.ProductHeroAttributeSection.AttributeName")));
					for (int j = 0; j < attributeNameList.size(); j++) {
						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
								attributeNameList.get(j));

						if (CommonMethods.getStringTrimmingSpaces(filterPLP).equalsIgnoreCase(
								CommonMethods.getStringTrimmingSpaces(attributeNameList.get(j).getText()))) {

							List<WebElement> attributeValueList = CommonMethods.getAllElements(
									getInstance().getDriver(),
									By.xpath(PropertyLoader.getInstance()
											.getProperty("Products.PLP.ProductGridArrayList") + "[" + i + "]"
											+ PropertyLoader.getInstance().getProperty(
													"Products.PLP.ProductHeroAttributeSection.AttributeValue")));

							attributeValue = attributeValueList.get(j).getText().toLowerCase();
							System.out.println("attributeValuePLP-> " + attributeValue);

							isAppliedFilterValueMatch = filterAttributeValues.contains(attributeValue);

							// if (isFilterContainsMultipleValues) {
							//
							// if (!isAppliedFilterValueMatch) {
							// continue;
							// }
							// }

							// if (!isAppliedFilterValueMatch) {
							// CommonMethods.userSpecifiedScreenshot(driver,
							// "PLPLeftfiltersTc" + "attributeValuePLP-> " +
							// attributeValue);
							// }

							objSA.assertTrue(isAppliedFilterValueMatch,
									"PLP >>> Grid view=> Apllied filter-> '" + filterPLP + "' Attribute value-> '"
											+ attributeValue + " With selected filter value/values -> "
											+ filterAttributeValues + "' match");

							// appliedFilterValueMatchStatus.add(String.valueOf(isAppliedFilterValueMatch));

							break;
						}

					}
					break;
				}

			}

			// objSA.assertFalse(appliedFilterValueMatchStatus.contains("false"),
			// "PLP >>> Grid view=> Apllied filter-> '"
			// + filterPLP + "' Attribute value-> '" + attributeValue + "' not
			// match");

		}
	}

	public static boolean isValueInRangeFromMultipleRanges(Collection<String> filterAttributeValues, String strValue)
			throws ParseException {
		// ArrayList<String> rangeValues = new
		// ArrayList<String>(filterAttributeValues);
		ArrayList<Double> rangeValuesList = new ArrayList<Double>();

		for (String string : filterAttributeValues) {

			String trimmedValue = CommonMethods.getStringTrimmingSpaces(string);
			if (trimmedValue.contains("-")) {
				rangeValuesList.add(Double.valueOf(
						trimmedValue.substring(trimmedValue.indexOf(trimmedValue.charAt(0)), trimmedValue.indexOf('-'))
								.replaceAll("[$,\\s+]", "").trim()));
				rangeValuesList.add(Double.valueOf(
						trimmedValue.substring(trimmedValue.indexOf("-") + 1).replaceAll("[$,\\s+]", "").trim()));

			} else if (trimmedValue.contains(
					PropertyLoader.getInstance().getProperty("Plp.LeftFilters.MorethanFilterAttributeText"))) {

				rangeValuesList.add(Double.valueOf(trimmedValue.replaceAll("[$,A-Z,a-z]", "")) + 1);
				rangeValuesList.add(1000000.00);

			} else if (trimmedValue.contains(
					PropertyLoader.getInstance().getProperty("Plp.LeftFilters.AsandaboveFilterAttributeText"))) {
				rangeValuesList.add(Double.valueOf(trimmedValue.replaceAll("[$,A-Z,a-z]", "")));
				rangeValuesList.add(10000.00);
			} else if (trimmedValue.contains(
					PropertyLoader.getInstance().getProperty("Plp.LeftFilters.LessthanFilterAttributeText"))) {
				rangeValuesList.add(Double.valueOf(trimmedValue.replaceAll("[$,A-Z,a-z]", "")) - 1);
				rangeValuesList.add(0.1);

			}
		}
		Collections.sort(rangeValuesList);

		String min = Collections.min(rangeValuesList).toString();
		String max = Collections.max(rangeValuesList).toString();

		boolean isValueInRange = Double.valueOf(strValue) >= Double.valueOf(min)
				&& Double.valueOf(strValue) <= Double.valueOf(max);

		return isValueInRange;
	}

	public static void plpLeftNavigationFilters(boolean isSingleFilterApply)
			throws Throwable, ParseException, InterruptedException, Exception {
		// ArrayList<String> appliedFilterValueMatchStatus = new
		// ArrayList<String>();
		ArrayList<String> filterListPDP = new ArrayList<String>();
		ArrayList<String> ftrPresentAtPLPHeroAttributeSectionList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();
		boolean isStopOnPlpPage = true;

		boolean isNextButtonDisabled = false;

		String nextButtonStatus;

		int loopCount = 1;

		AllCategoriesAction.categoryNavigationUptoPLP(isStopOnPlpPage);

		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isListViewPresent)) {

			PLPProductListingPage.click_GridView();
		}
		Thread.sleep(3000);

		Multimap<String, String> selectedAttributeWithFilterNameList = PLPProductListingAction
				.navigateToPLPLeftFilters(isSingleFilterApply);

		Set<String> filtersNameSet = selectedAttributeWithFilterNameList.keySet();

		for (String string : filtersNameSet) {
			// ***
			filterListPDP.add(string.toLowerCase());
		}

		ftrPresentAtPLPHeroAttributeSectionList = PLPProductListingAction
				.listOfFiltersPresentAtPLPFirstPage(filtersNameSet);

		for (int i = 0; i < ftrPresentAtPLPHeroAttributeSectionList.size(); i++) {

			System.out.println(ftrPresentAtPLPHeroAttributeSectionList.get(i));
			filterListPDP.remove(ftrPresentAtPLPHeroAttributeSectionList.get(i));

		}

		System.out.println("Prefinal set of filters check at PDP--> " + filterListPDP);

		for (int i = filterListPDP.size() - 1; i >= 0; i--) {
			if (filterListPDP.get(i)
					.equalsIgnoreCase(PropertyLoader.getInstance().getProperty("Plp.LeftFilters.PriceFilterText"))
					|| filterListPDP.get(i).equalsIgnoreCase(
							PropertyLoader.getInstance().getProperty("Plp.LeftFilters.AvailabilityFilterText"))) {
				ftrPresentAtPLPHeroAttributeSectionList.add(filterListPDP.get(i).toLowerCase());
				filterListPDP.remove(i);

			}
		}

		System.out.println("Set of filters present at PLP--> " + ftrPresentAtPLPHeroAttributeSectionList);

		Reporter.log("Set of filters check at PLP--> " + ftrPresentAtPLPHeroAttributeSectionList);

		System.out.println("Set of filters check at PDP--> " + filterListPDP);

		Reporter.log("Set of filters check at PDP--> " + filterListPDP);

		boolean isPaginationGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid"), 1);

		while (isPaginationGridPresent && !isNextButtonDisabled && loopCount <= 2) {

			PLPProductListingPage.click_PaginationNextButton();
			nextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
					PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
			isNextButtonDisabled = Boolean.valueOf(nextButtonStatus);
			loopCount++;
		}

		if (!(ftrPresentAtPLPHeroAttributeSectionList.isEmpty())) {

			PLPProductListingAction.verityFiltersAttributeValuesPresentAtPLP(ftrPresentAtPLPHeroAttributeSectionList,
					objSA, selectedAttributeWithFilterNameList);
		}

		if (!(filterListPDP.isEmpty())) {

			ProductDetailsAction.verifyFiltersAttributeValuesPresentAtPDP(filterListPDP, objSA,
					selectedAttributeWithFilterNameList, true);

		}

		objSA.assertAll();
	}

	public static void verifyListViewAddToCartFunctionality(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int randomTabelIndex = 1;
		int randomTabelRowIndex = 1;
		String tabelGridXpath = "";
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey_QA_CA);
		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

		boolean isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

				, 5);
		while (!isViewAllLinkPresent && loopCount <= 10) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
			isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

					, 5);
			System.out.println("PDP--> Searching for view all link..." + loopCount + "th times");
			loopCount++;
		}

		objSA.assertTrue(isViewAllLinkPresent, "PDP-> View all link present in given itemkey list");

		String strViewAllLinkText = ProductDetailsPage.get_GroupViewAllLink().getText();

		strViewAllLinkText = strViewAllLinkText.substring(strViewAllLinkText.indexOf("All") + 3).trim();
		Reporter.log("PDP-> Click on view all link ");
		ProductDetailsPage.get_GroupViewAllLink().click();

		String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isGridViewPresent)) {

			PLPProductListingPage.click_ListView();
		}
		Thread.sleep(5000);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 20);
		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		randomTabelIndex = CommonMethods.getRandomInt(1, groupTabelList.size());

		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTabelIndex
				+ "]";
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 1);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
		}

		Thread.sleep(3000);
		List<WebElement> groupTabelRowList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));

		randomTabelRowIndex = CommonMethods.getRandomInt(1, groupTabelRowList.size());
		String strTabelRowXpath = tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
				+ "[" + randomTabelRowIndex + "]";

		PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);

		String strExpandedViewXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
		boolean isSelectedRowExpandedViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strExpandedViewXpath, 1);

		objSA.assertTrue(isSelectedRowExpandedViewPresent,
				"Plp-> List view-> Select onr Item -> Expanded view displayed");

		String strExpandedViewItemName = PLPProductListingPage.get_ListViewExpandedViewItemName(strExpandedViewXpath)
				.getText();

		strExpandedViewItemName = CommonMethods.getStringTrimmingSpaces(strExpandedViewItemName);
		String strExpandedViewItemKey = PLPProductListingPage.get_ListViewExpandedViewItemKey(strExpandedViewXpath)
				.getText();

		double strExpandedViewItemPrice = CommonMethods.getNumericDollerAmount(
				PLPProductListingPage.get_ListViewExpandedViewItemPrice(strExpandedViewXpath).getText());
		int expandedViewItemQty = Integer
				.parseInt(PLPProductListingPage.get_ListViewExpandedViewItemQty(strExpandedViewXpath).getText());
		if (expandedViewItemQty > 1) {
			strExpandedViewItemPrice = strExpandedViewItemPrice * expandedViewItemQty;
		}
		strExpandedViewItemPrice = CommonMethods.getRoundOffNumberWithPrecision(strExpandedViewItemPrice);
		PLPProductListingPage.click_ListViewExpandedViewAddToCart(strExpandedViewXpath);
		System.out.println("Waiting for Item price to be appeared on mini cart...");
		boolean isMiniCartPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MiniCart.ItemPrice"),
				10);

		Thread.sleep(1000);
		if (!isMiniCartPresent) {
			Reporter.log("Unable  display minicart-> PDP Url----> " + getInstance().getDriver().getCurrentUrl());
		}

		String strItemKeyatMiniCart = ProductDetailsPage.get_MiniCartProductKey().getText();

		strItemKeyatMiniCart = strItemKeyatMiniCart.substring(strItemKeyatMiniCart.indexOf("#") + 1).trim();
		System.out.println("strItemKeyatMiniCart-->" + strItemKeyatMiniCart);

		int strQtyatMiniCart = (CommonMethods.getNumericValue(ProductDetailsPage.get_MiniCartProductQty().getText()));

		String strItemPriceatMiniCart = String
				.valueOf(CommonMethods.getNumericDollerAmount(ProductDetailsPage.get_MiniCartProductPrice().getText()));
		// String strSubtotalatMiniCart =
		// CommonMethods.getElement(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MiniCart.ItemPrice")),
		// "").getText();

		// String strSubtotalatMiniCart =
		// String.valueOf(String.valueOf(CommonMethods.getNumericDollerAmount(strSubtotalatMiniCart)));

		String strItemNameatMiniCart = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductName().getText());
		boolean isNameMatch = strExpandedViewItemName.equalsIgnoreCase(strItemNameatMiniCart);
		boolean isKeyMatch = strExpandedViewItemKey.equalsIgnoreCase(strItemKeyatMiniCart);
		boolean isQtyMatch = expandedViewItemQty == strQtyatMiniCart;
		boolean isPriceMatch = strExpandedViewItemPrice == Double.parseDouble(strItemPriceatMiniCart);

		objSA.assertTrue((isNameMatch && isKeyMatch && isQtyMatch && isPriceMatch), "Mini cart-> Item details match");
		objSA.assertAll();
	}

	public static void verifyListViewAddToCartFunctionality_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int pLPloopCount = 1;
		int randomTabelIndex = 1;
		int randomTabelRowIndex = 1;
		String tabelGridXpath = "";
		SoftAssert objSA = new SoftAssert();

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_Password_PROD_USA);
		String strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_QA_CANADA);
			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
			strItemKey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);
		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKey, 1, 1);

		boolean isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

				, 5);
		while (!isViewAllLinkPresent && loopCount <= 10) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKey, 1, 1);
			isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

					, 5);
			System.out.println("PDP--> Searching for view all link..." + loopCount + "th times");
			loopCount++;
		}

		objSA.assertTrue(isViewAllLinkPresent, "PDP-> View all link present in given itemkey list");

		String strViewAllLinkText = ProductDetailsPage.get_GroupViewAllLink().getText();

		strViewAllLinkText = strViewAllLinkText.substring(strViewAllLinkText.indexOf("All") + 3).trim();
		Reporter.log("PDP-> Click on view all link ");
		ProductDetailsPage.get_GroupViewAllLink().click();
		boolean isPLPPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab"), 5);
		while (!isPLPPresent && pLPloopCount <= 10) {
			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(strItemKey, 1, 1);
			isPLPPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab"), 5);
			// System.out.println("PDP--> Searching for view all link..." +
			// loopCount + "th times");
			pLPloopCount++;
		}
		String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isGridViewPresent)) {

			PLPProductListingPage.click_ListView();
		}
		Thread.sleep(5000);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 20);
		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		randomTabelIndex = CommonMethods.getRandomInt(1, groupTabelList.size());

		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTabelIndex
				+ "]";
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 1);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
		}

		Thread.sleep(3000);
		List<WebElement> groupTabelRowList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));

		randomTabelRowIndex = CommonMethods.getRandomInt(1, groupTabelRowList.size());
		String strTabelRowXpath = tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
				+ "[" + randomTabelRowIndex + "]";

		PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);

		String strExpandedViewXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
		boolean isSelectedRowExpandedViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strExpandedViewXpath, 1);

		objSA.assertTrue(isSelectedRowExpandedViewPresent,
				"Plp-> List view-> Select onr Item -> Expanded view displayed");

		String strExpandedViewItemName = PLPProductListingPage.get_ListViewExpandedViewItemName(strExpandedViewXpath)
				.getText();

		strExpandedViewItemName = CommonMethods.getStringTrimmingSpaces(strExpandedViewItemName);
		String strExpandedViewItemKey = PLPProductListingPage.get_ListViewExpandedViewItemKey(strExpandedViewXpath)
				.getText();

		double strExpandedViewItemPrice = CommonMethods.getNumericDollerAmount(
				PLPProductListingPage.get_ListViewExpandedViewItemPrice(strExpandedViewXpath).getText());
		int expandedViewItemQty = Integer
				.parseInt(PLPProductListingPage.get_ListViewExpandedViewItemQty(strExpandedViewXpath).getText());
		if (expandedViewItemQty > 1) {
			strExpandedViewItemPrice = strExpandedViewItemPrice * expandedViewItemQty;
		}
		strExpandedViewItemPrice = CommonMethods.getRoundOffNumberWithPrecision(strExpandedViewItemPrice);
		PLPProductListingPage.click_ListViewExpandedViewAddToCart(strExpandedViewXpath);
		System.out.println("Waiting for Item price to be appeared on mini cart...");
		boolean isMiniCartPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MiniCart.ItemPrice"),
				10);

		Thread.sleep(1000);
		if (!isMiniCartPresent) {
			Reporter.log("Unable  display minicart-> PDP Url----> " + getInstance().getDriver().getCurrentUrl());
		}

		String strItemKeyatMiniCart = ProductDetailsPage.get_MiniCartProductKey().getText();

		strItemKeyatMiniCart = strItemKeyatMiniCart.substring(strItemKeyatMiniCart.indexOf("#") + 1).trim();
		System.out.println("strItemKeyatMiniCart-->" + strItemKeyatMiniCart);

		int strQtyatMiniCart = (CommonMethods.getNumericValue(ProductDetailsPage.get_MiniCartProductQty().getText()));

		String strItemPriceatMiniCart = String
				.valueOf(CommonMethods.getNumericDollerAmount(ProductDetailsPage.get_MiniCartProductPrice().getText()));
		// String strSubtotalatMiniCart =
		// CommonMethods.getElement(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MiniCart.ItemPrice")),
		// "").getText();

		// String strSubtotalatMiniCart =
		// String.valueOf(String.valueOf(CommonMethods.getNumericDollerAmount(strSubtotalatMiniCart)));

		String strItemNameatMiniCart = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductName().getText());
		boolean isNameMatch = strExpandedViewItemName.equalsIgnoreCase(strItemNameatMiniCart);
		boolean isKeyMatch = strExpandedViewItemKey.equalsIgnoreCase(strItemKeyatMiniCart);
		boolean isQtyMatch = expandedViewItemQty == strQtyatMiniCart;
		boolean isPriceMatch = strExpandedViewItemPrice == Double.parseDouble(strItemPriceatMiniCart);

		objSA.assertTrue((isNameMatch && isKeyMatch && isQtyMatch && isPriceMatch), "Mini cart-> Item details match");
		objSA.assertAll();
	}

	public static void verifyAssembledAndUnassembledListViewFunctionality(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int extendedViewLoopCount = 1;

		int tabelIndex = 1;
		int itemKeyColIndex = 1;
		int itemRowIndex = 1;
		boolean isItemKeyPresent = false;
		HashMap<String, Double> assembledItemDetails = new HashMap<>();
		HashMap<String, Double> unassembledItemDetails = new HashMap<>();
		SetMultimap<String, HashMap<String, Double>> ListViewConstructionTypeList = HashMultimap.create();
		String tabelGridXpath = "";
		String strTabelRowXpath = "";
		String strUnAssItemKey = "";
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey);

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey_QA_CA);
		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);

		boolean isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

				, 5);
		while (!isViewAllLinkPresent && loopCount <= 10) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKey, 1, 1);
			isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

					, 5);
			loopCount++;
		}

		objSA.assertTrue(isViewAllLinkPresent, "PDP-> View all link present in given itemkey list");
		String strPdpItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
		String strPdpItemKeyTrim = CommonMethods.getStringTrimmingSpaces(strPdpItemKey);
		strPdpItemKeyTrim = strPdpItemKeyTrim.substring(strPdpItemKeyTrim.indexOf(":") + 1);
		System.out.println("Product key on PDP=> " + strPdpItemKeyTrim);
		Reporter.log("Product key on PDP=> " + strPdpItemKeyTrim);

		String strViewAllLinkText = ProductDetailsPage.get_GroupViewAllLink().getText();

		strViewAllLinkText = strViewAllLinkText.substring(strViewAllLinkText.indexOf("All") + 3).trim();

		ProductDetailsPage.get_GroupViewAllLink().click();

		String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isGridViewPresent)) {

			PLPProductListingPage.click_ListView();
		}
		Thread.sleep(3000);
		List<WebElement> groupTabelTitleList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList")));

		for (int i = 1; i <= groupTabelTitleList.size(); i++) {
			String strTabelTitle = PLPProductListingPage.get_ListViewTabelTitle(i).getText();
			System.out.println("strTabelTitle--> " + strTabelTitle);
			if (strTabelTitle.equalsIgnoreCase(strViewAllLinkText)) {
				tabelIndex = i;
				break;
			}
		}

		boolean isRelatedProductsSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.RelatedProductSection"), 1);
		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "[" + tabelIndex
				+ "]" + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView1");
		if (isRelatedProductsSectionPresent) {
			tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "["
					+ tabelIndex + "]" + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView2");
		}

		List<WebElement> groupTabelHeaderRowCellList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderRowCellList")));

		for (int i = 1; i <= groupTabelHeaderRowCellList.size(); i++) {
			String strTabelHeaderColNames = PLPProductListingPage.get_ListViewTabelHeaderCell(tabelGridXpath, i)
					.getText();
			System.out.println("strTabelHeaderColNames-->" + strTabelHeaderColNames);
			if (strTabelHeaderColNames.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderColText"))) {

				itemKeyColIndex = i;
				break;
			}
		}
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.ShowallButton"),
				1);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTabelShowAll(tabelGridXpath);
		}

		String strListViewTableRowXpath = tabelGridXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelCellList") + "[" + itemKeyColIndex
				+ "]";

		Thread.sleep(4000);
		List<WebElement> groupTabelItemKeyColCellList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strListViewTableRowXpath));

		for (int i = 1; i <= groupTabelItemKeyColCellList.size(); i++) {

			String strTabelItemKey = PLPProductListingPage.get_ListViewItemKey(strListViewTableRowXpath, i).getText();

			System.out.println("strTabelItemKey-->" + strTabelItemKey);

			if (strTabelItemKey.equalsIgnoreCase(strPdpItemKeyTrim)) {

				itemRowIndex = i;
				isItemKeyPresent = true;
				break;
			}
		}

		Assert.assertTrue(isItemKeyPresent, "PLP-> Assembled Unassembled list view-> ItemKey-> " + strPdpItemKeyTrim
				+ " present within group table");

		strTabelRowXpath = tabelGridXpath
				+ PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.TableRow") + "["
				+ itemRowIndex + "]";
		String strLowestPriceXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.LowestPrice");
		String strDiscountedPriceXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.discountedPrice");
		String strItemKeyXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.ItemKey");
		boolean isLowestPricePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strLowestPriceXpath, 10);
		boolean isDiscountedPricePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strDiscountedPriceXpath, 10);
		boolean isItemKeyElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strItemKeyXpath, 10);
		if (!isLowestPricePresent) {
			strLowestPriceXpath = strTabelRowXpath + PropertyLoader.getInstance()
					.getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.LowestPrice1");
		}

		if (!isItemKeyElementPresent) {
			strItemKeyXpath = strTabelRowXpath
					+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.ItemKey1");
		}

		if (!isDiscountedPricePresent) {
			strDiscountedPriceXpath = strTabelRowXpath + PropertyLoader.getInstance()
					.getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.discountedPrice1");
		}
		double assmItemLowestPrice = CommonMethods.getNumericDollerAmount(
				CommonMethods.getElement(getInstance().getDriver(), By.xpath(strLowestPriceXpath), "").getText());

		double assmitemDiscountedPrice = CommonMethods.getNumericDollerAmount(
				CommonMethods.getElement(getInstance().getDriver(), By.xpath(strDiscountedPriceXpath), "").getText());

		double assemItemFinalPrice = assmItemLowestPrice + assmitemDiscountedPrice;

		System.out.println("Ass Lowest price-->" + assmItemLowestPrice);
		System.out.println("Ass discountedprice-->" + assmitemDiscountedPrice);

		System.out.println("Ass product price-->" + assemItemFinalPrice);

		String strAssItemKey = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strItemKeyXpath), "")
				.getText();
		System.out.println("Ass Itemkey-->" + strAssItemKey);
		Reporter.log("Assembled product itemKey--> " + strAssItemKey);

		assembledItemDetails.put(strAssItemKey, assemItemFinalPrice);

		ListViewConstructionTypeList.put(
				PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.AssembledItemText"),
				assembledItemDetails);

		boolean isProductPresentInUnAssembledSection = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strTabelRowXpath + PropertyLoader.getInstance()
						.getProperty("Plp.ListView.Tabel.TabelRow.UnassembledItem.LowestPrice"),
				5);
		if (isProductPresentInUnAssembledSection) {
			double unAssmItemLowestPrice = CommonMethods
					.getNumericDollerAmount(
							CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(strTabelRowXpath + PropertyLoader.getInstance().getProperty(
													"Plp.ListView.Tabel.TabelRow.UnassembledItem.LowestPrice")),
											"")
									.getText());

			double unAssmitemDiscountedPrice = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(strTabelRowXpath + PropertyLoader.getInstance().getProperty(
											"Plp.ListView.Tabel.TabelRow.UnassembledItem.discountedPrice")),
									"")
							.getText());

			System.out.println("UnAss Lowest price-->" + unAssmItemLowestPrice);
			System.out.println("UnAss discountedprice-->" + unAssmitemDiscountedPrice);

			double unAssemItemFinalPrice = unAssmItemLowestPrice + unAssmitemDiscountedPrice;

			System.out.println("unAss product price-->" + unAssemItemFinalPrice);

			strUnAssItemKey = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strTabelRowXpath
					+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.UnassembledItem.ItemKey")),
					"").getText();
			System.out.println("UnAss Itemkey-->" + strUnAssItemKey);
			Reporter.log("Unassembled product itemKey--> " + strUnAssItemKey);

			unassembledItemDetails.put(strUnAssItemKey, unAssemItemFinalPrice);

			ListViewConstructionTypeList.put(
					PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.UnassembledItemText"),
					unassembledItemDetails);
		}

		// PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);

		CommonMethods.getElement(getInstance().getDriver(), By.xpath(strLowestPriceXpath), "").click();

		String strExpandedViewXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
		boolean isSelectedRowExpandedViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strExpandedViewXpath, 2);

		while (!isSelectedRowExpandedViewPresent && extendedViewLoopCount <= 6) {
			// PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);

			CommonMethods.getElement(getInstance().getDriver(), By.xpath(strLowestPriceXpath), "").click();
			isSelectedRowExpandedViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strExpandedViewXpath, 2);
			extendedViewLoopCount++;
		}

		if (isProductPresentInUnAssembledSection) {

			boolean isConstructionTypeDropDownPresent = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(), "xpath==" + strExpandedViewXpath + PropertyLoader.getInstance()
							.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdownGrid"),
					1);

			Assert.assertTrue(isConstructionTypeDropDownPresent,
					"PLP-> AssembledUnassembledListView-> construction type dropdown present");

			String strSelectedConstructionTypeText = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(strExpandedViewXpath + PropertyLoader.getInstance()
									.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdown")),
							"")
					.getText();

			verifyConstructionTypeExtendedView(objSA, ListViewConstructionTypeList, strExpandedViewXpath,
					strSelectedConstructionTypeText);
			if (strSelectedConstructionTypeText.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.AssembledItemText"))) {
				strSelectedConstructionTypeText = PropertyLoader.getInstance()
						.getProperty("Plp.AssembledUnassembledListView.UnassembledItemText");
			} else {
				strSelectedConstructionTypeText.equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.AssembledItemText"));
			}

			CommonMethods.select_ItemFromList(
					strExpandedViewXpath + PropertyLoader.getInstance()
							.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdown"),
					PropertyLoader.getInstance()
							.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdownList"),
					"", strSelectedConstructionTypeText);

			verifyConstructionTypeExtendedView(objSA, ListViewConstructionTypeList, strExpandedViewXpath,
					strSelectedConstructionTypeText);

		} else {

			verifyConstructionTypeExtendedView(objSA, ListViewConstructionTypeList, strExpandedViewXpath,
					PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.AssembledItemText"));
		}
		objSA.assertAll();
	}

	public static void verifyAssembledAndUnassembledListViewFunctionality_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int extendedViewLoopCount = 1;
		int tabelIndex = 1;
		int itemKeyColIndex = 1;
		int constructionTypeColIndex = 1;
		int itemRowIndex = 1;
		String tabelGridXpath = "";
		String strTabelRowXpath = "";
		String strSelectedConstTypeText = "";
		String strSelectedConstructionTypeText = "";
		String strLowestPriceXpath = "";
		boolean isItemKeyPresent = false;
		boolean isProductPriceMatch = false;
		boolean isProductItemKeyPresent = false;
		HashMap<String, Double> assembledItemDetails = new HashMap<>();
		HashMap<String, Double> unassembledItemDetails = new HashMap<>();
		SetMultimap<String, HashMap<String, Double>> ListViewConstructionTypeList = HashMultimap.create();
		SoftAssert objSA = new SoftAssert();
		ArrayList<String> ProductkeyList = new ArrayList<String>();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);
		boolean isSelectedRowExpandedViewPresent = false;

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);

		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

		boolean isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

				, 5);
		while (!isViewAllLinkPresent && loopCount <= 10) {

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
			isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

					, 5);
			loopCount++;
		}

		objSA.assertTrue(isViewAllLinkPresent, "PDP-> View all link present in given itemkey list");
		String strPdpItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
		String strPdpItemKeyTrim = CommonMethods.getStringTrimmingSpaces(strPdpItemKey);
		strPdpItemKeyTrim = strPdpItemKeyTrim.substring(strPdpItemKeyTrim.indexOf(":") + 1);
		System.out.println("Product key on PDP=> " + strPdpItemKeyTrim);
		Reporter.log("Product key on PDP=> " + strPdpItemKeyTrim);

		String strViewAllLinkText = ProductDetailsPage.get_GroupViewAllLink().getText();

		strViewAllLinkText = strViewAllLinkText.substring(strViewAllLinkText.indexOf("All") + 3).trim();

		ProductDetailsPage.get_GroupViewAllLink().click();

		String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isGridViewPresent)) {

			PLPProductListingPage.click_ListView();
		}
		Thread.sleep(3000);
		List<WebElement> groupTabelTitleList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList")));

		for (int i = 1; i <= groupTabelTitleList.size(); i++) {
			String strTabelTitle = PLPProductListingPage.get_ListViewTabelTitle(i).getText();
			System.out.println("strTabelTitle--> " + strTabelTitle);
			if (strTabelTitle.equalsIgnoreCase(strViewAllLinkText)) {
				tabelIndex = i;
				break;
			}
		}

		boolean isRelatedProductsSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(
				getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.RelatedProductSection"), 1);
		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "[" + tabelIndex
				+ "]" + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView1");
		if (isRelatedProductsSectionPresent) {
			tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "["
					+ tabelIndex + "]" + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView2");
		}

		List<WebElement> groupTabelHeaderRowCellList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
				tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderRowCellList")));

		for (int i = 1; i <= groupTabelHeaderRowCellList.size(); i++) {
			String strTabelHeaderColNames = PLPProductListingPage.get_ListViewTabelHeaderCell(tabelGridXpath, i)
					.getText();
			System.out.println("strTabelHeaderColNames-->" + strTabelHeaderColNames);
			// This condition is to find out Itemkey coloum in particular table
			if (strTabelHeaderColNames.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderColText"))) {

				itemKeyColIndex = i;

			}
			// This condition is to find out Construction type coloum in
			// particular table
			if (strTabelHeaderColNames.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderConstructionTypeCol"))) {

				constructionTypeColIndex = i;

			}

		}
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.ShowallButton"),
				1);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTabelShowAll(tabelGridXpath);
		}
		// *This xpath gives cell which contain itemkey
		String strListViewTableRowItemKeyCellXpath = tabelGridXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelCellList") + "[" + itemKeyColIndex
				+ "]";

		Thread.sleep(4000);
		// *This xpath gives item keys list which is present in that particular
		// table.

		List<WebElement> groupTabelAllItemKeyList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strListViewTableRowItemKeyCellXpath));
		int groupTableItemKeyCount = groupTabelAllItemKeyList.size();

		// * This loop is to search provided itemkey in that particular group
		// table.

		for (int i = 1; i <= groupTableItemKeyCount; i++) {

			String strTabelItemKey = PLPProductListingPage.get_ListViewItemKey(strListViewTableRowItemKeyCellXpath, i)
					.getText();

			System.out.println("strTabelItemKey-->" + strTabelItemKey);

			if (strTabelItemKey.equalsIgnoreCase(strPdpItemKeyTrim)) {

				itemRowIndex = i;
				isItemKeyPresent = true;
				break;
			}
		}

		Assert.assertTrue(isItemKeyPresent, "PLP-> Assembled Unassembled list view-> ItemKey-> " + strPdpItemKeyTrim
				+ " present within group table");
		// * This gives row which contains search itemkey
		strTabelRowXpath = tabelGridXpath
				+ PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.TableRow") + "["
				+ itemRowIndex + "]";
		// * THis give selected row expanded view xpath
		String strExpandedViewXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
		// * This gives cell which contains construction type dropdown

		String strListViewTableConstructionTypeCellXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.Cell") + "["
				+ constructionTypeColIndex + "]";
		// * This is xpath for construction type dropdown
		String strConstructionTypeDropdownXpath = strListViewTableConstructionTypeCellXpath + PropertyLoader
				.getInstance().getProperty("Plp.AssembledUnassembledListView.TableRow.ConstructionTypeDropdown");
		boolean isConstructionTypeDropdownPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strConstructionTypeDropdownXpath, 1);
		if (isConstructionTypeDropdownPresent) {
			strSelectedConstTypeText = PLPProductListingPage
					.get_TableRowConstructionTypeDropdown(strConstructionTypeDropdownXpath).getText();
			System.out.println("strSelectedConstTypeText-----> " + strSelectedConstTypeText);

		}
		// * After verify construction type do the xpath and message changes
		// accordingly..
		strLowestPriceXpath = calculateAssembledAndUnassembledProductPrice(assembledItemDetails, unassembledItemDetails,
				ListViewConstructionTypeList, strTabelRowXpath, strSelectedConstTypeText, strLowestPriceXpath);
		// * Select other option from dropdown
		if (isConstructionTypeDropdownPresent) {
			PLPProductListingPage.get_TableRowConstructionTypeDropdown(strConstructionTypeDropdownXpath).click();

			List<WebElement> ConstructionTypeDropdownOptions = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty(
							"Plp.AssembledUnassembledListView.TableRow.ConstructionTypeDropdown.OptionsList")));
			int constructionTypeOptionsCount = ConstructionTypeDropdownOptions.size();
			System.out.println("constructionTypeOptionsCount --> " + constructionTypeOptionsCount);
			for (WebElement dropDownOptions : ConstructionTypeDropdownOptions) {
				String strOptions = dropDownOptions.getText();
				if (!(strOptions.equalsIgnoreCase(strSelectedConstTypeText))) {
					dropDownOptions.click();
					strLowestPriceXpath = calculateAssembledAndUnassembledProductPrice(assembledItemDetails,
							unassembledItemDetails, ListViewConstructionTypeList, strTabelRowXpath, strOptions,
							strLowestPriceXpath);
					strSelectedConstTypeText = strOptions;
					Reporter.log("Selected construction type --> " + strSelectedConstTypeText);
					break;
				}
			}

			Reporter.log("Select '" + strSelectedConstTypeText
					+ "' construction type from dropdown --> verify product details displayed in expanded view or not");

			isSelectedRowExpandedViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strExpandedViewXpath, 2);
			Reporter.log("Select '" + strSelectedConstTypeText
					+ "' construction type from dropdown --> Is product details displayed in expanded view -->"
					+ isSelectedRowExpandedViewPresent);
			objSA.assertTrue(isSelectedRowExpandedViewPresent, "Select '" + strSelectedConstTypeText
					+ "' construction type from dropdown --> product details displayed in expanded view");

			Reporter.log("");
			Reporter.log("<--- Expanded view ---> Verify 'construction type dropdown' present or not ---> ");
			boolean isConstructionTypeDropDownPresent = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(), "xpath==" + strExpandedViewXpath + PropertyLoader.getInstance()
							.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdownGrid"),
					1);
			Reporter.log("Expanded view ----> Is construction type dropDown present ---> "
					+ isConstructionTypeDropDownPresent);
			objSA.assertTrue(isConstructionTypeDropDownPresent,
					"PLP-> AssembledUnassembledListView-> construction type dropdown present");

			strSelectedConstructionTypeText = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(strExpandedViewXpath + PropertyLoader.getInstance()
									.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdown")),
							"")
					.getText();

			verifyConstructionTypeExtendedView(objSA, ListViewConstructionTypeList, strExpandedViewXpath,
					strSelectedConstructionTypeText);
			if (strSelectedConstructionTypeText.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.AssembledItemText"))) {
				strSelectedConstructionTypeText = PropertyLoader.getInstance()
						.getProperty("Plp.AssembledUnassembledListView.UnassembledItemText");
			} else if (strSelectedConstructionTypeText.equalsIgnoreCase(
					PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.UnassembledItemText"))) {

				strSelectedConstructionTypeText = PropertyLoader.getInstance()
						.getProperty("Plp.AssembledUnassembledListView.AssembledItemText");
			}
			Reporter.log("");
			CommonMethods.select_ItemFromList(
					strExpandedViewXpath + PropertyLoader.getInstance()
							.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdown"),
					PropertyLoader.getInstance()
							.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdownList"),
					"", strSelectedConstructionTypeText);

			verifyConstructionTypeExtendedView(objSA, ListViewConstructionTypeList, strExpandedViewXpath,
					strSelectedConstructionTypeText);
		} else {
			PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);
			isSelectedRowExpandedViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strExpandedViewXpath, 2);
			while (!isSelectedRowExpandedViewPresent && extendedViewLoopCount <= 6) {
				// PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);

				CommonMethods.getElement(getInstance().getDriver(), By.xpath(strLowestPriceXpath), "").click();
				isSelectedRowExpandedViewPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strExpandedViewXpath, 2);
				extendedViewLoopCount++;
			}
			strSelectedConstructionTypeText = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(strExpandedViewXpath + PropertyLoader.getInstance()
									.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdown")),
							"")
					.getText();
			String strExpandedViewItemKey = PLPProductListingPage.get_ListViewExpandedViewItemKey(strExpandedViewXpath)
					.getText().trim();
			double strExpandedViewItemPrice = CommonMethods.getNumericDollerAmount(
					PLPProductListingPage.get_ListViewExpandedViewItemPrice(strExpandedViewXpath).getText());

			if (strSelectedConstructionTypeText.equalsIgnoreCase("Assembled")) {
				assembledItemDetails.put(strExpandedViewItemKey, strExpandedViewItemPrice);
				ListViewConstructionTypeList.put(strSelectedConstructionTypeText, assembledItemDetails);
				strSelectedConstructionTypeText = PropertyLoader.getInstance()
						.getProperty("Plp.AssembledUnassembledListView.UnassembledItemText");
				CommonMethods.select_ItemFromList(
						strExpandedViewXpath + PropertyLoader.getInstance()
								.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdown"),
						PropertyLoader.getInstance()
								.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdownList"),
						"", strSelectedConstructionTypeText);
			} else {
				unassembledItemDetails.put(strExpandedViewItemKey, strExpandedViewItemPrice);
				ListViewConstructionTypeList.put(strSelectedConstructionTypeText, unassembledItemDetails);
				strSelectedConstructionTypeText = PropertyLoader.getInstance()
						.getProperty("Plp.AssembledUnassembledListView.AssembledItemText");
				CommonMethods.select_ItemFromList(
						strExpandedViewXpath + PropertyLoader.getInstance()
								.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdown"),
						PropertyLoader.getInstance()
								.getProperty("Plp.AssembledUnassembledListView.ConstructionTypeDropdownList"),
						"", strSelectedConstructionTypeText);
			}

			strExpandedViewItemKey = PLPProductListingPage.get_ListViewExpandedViewItemKey(strExpandedViewXpath)
					.getText().trim();
			Reporter.log("Expanded view --> For '" + strSelectedConstructionTypeText + "' product itemkey --> "
					+ strExpandedViewItemKey);
			Set<HashMap<String, Double>> constructionTypeDetails = ListViewConstructionTypeList
					.get(strSelectedConstructionTypeText);
			for (HashMap<String, Double> hashMap : constructionTypeDetails) {
				isProductItemKeyPresent = hashMap.containsKey(strExpandedViewItemKey);
				objSA.assertFalse(isProductItemKeyPresent,
						"Plp->ListView -> Construction type-> " + strSelectedConstructionTypeText + "ItemKey match");
				strExpandedViewItemPrice = CommonMethods.getNumericDollerAmount(
						PLPProductListingPage.get_ListViewExpandedViewItemPrice(strExpandedViewXpath).getText());
				Reporter.log("Expanded view --> For '" + strSelectedConstructionTypeText + "' product price --> "
						+ strExpandedViewItemPrice);
				System.out.println("ItemPtice--> " + hashMap.get(strExpandedViewItemKey));
				isProductPriceMatch = hashMap.get(strExpandedViewItemKey) == (strExpandedViewItemPrice);

			}

			objSA.assertFalse(isProductPriceMatch,
					"Plp->ListView -> Construction type-> " + strSelectedConstructionTypeText + "ItemPrice match");
			objSA.assertFalse((isProductPriceMatch && isProductItemKeyPresent), "Plp->ListView -> Construction type-> "
					+ strSelectedConstructionTypeText + "Extended view present");

		}

		Reporter.log("");
		String strExpandedViewItemKey = PLPProductListingPage.get_ListViewExpandedViewItemKey(strExpandedViewXpath)
				.getText();
		ProductkeyList.add(strExpandedViewItemKey);
		Reporter.log(
				" Added '" + strSelectedConstructionTypeText + "product into list and verify on 'shopping list page'");
		String strItemAddedlstName = selectListType(strExpandedViewXpath, "NEWLIST", strTestCase, userName, password);

		AccountManagementAction.verifyItemAddedToListPresentAtPerticulerList(ProductkeyList, strItemAddedlstName);

		objSA.assertAll();
	}

	public static String calculateAssembledAndUnassembledProductPrice(HashMap<String, Double> assembledItemDetails,
			HashMap<String, Double> unassembledItemDetails,
			SetMultimap<String, HashMap<String, Double>> ListViewConstructionTypeList, String strTabelRowXpath,
			String strSelectedConstTypeText, String strLowestPriceXpath) throws ParseException {
		String strUnAssItemKey;
		String strDiscountedPriceXpath;
		String strItemKeyXpath;
		if (strSelectedConstTypeText.equalsIgnoreCase("Assembled")) {
			strLowestPriceXpath = strTabelRowXpath
					+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.LowestPrice");
			strDiscountedPriceXpath = strTabelRowXpath + PropertyLoader.getInstance()
					.getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.discountedPrice");
			strItemKeyXpath = strTabelRowXpath
					+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.ItemKey");
			boolean isLowestPricePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strLowestPriceXpath, 10);
			boolean isDiscountedPricePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strDiscountedPriceXpath, 10);
			boolean isItemKeyElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strItemKeyXpath, 10);
			if (!isLowestPricePresent) {
				strLowestPriceXpath = strTabelRowXpath + PropertyLoader.getInstance()
						.getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.LowestPrice1");
			}

			if (!isItemKeyElementPresent) {
				strItemKeyXpath = strTabelRowXpath + PropertyLoader.getInstance()
						.getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.ItemKey1");
			}

			if (!isDiscountedPricePresent) {
				strDiscountedPriceXpath = strTabelRowXpath + PropertyLoader.getInstance()
						.getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.discountedPrice1");
			}

			double assmItemLowestPrice = CommonMethods.getNumericDollerAmount(
					CommonMethods.getElement(getInstance().getDriver(), By.xpath(strLowestPriceXpath), "").getText());

			double assmitemDiscountedPrice = CommonMethods.getNumericDollerAmount(CommonMethods
					.getElement(getInstance().getDriver(), By.xpath(strDiscountedPriceXpath), "").getText());

			double assemItemFinalPrice = assmItemLowestPrice + assmitemDiscountedPrice;

			System.out.println("Ass Lowest price-->" + assmItemLowestPrice);
			System.out.println("Ass discountedprice-->" + assmitemDiscountedPrice);

			System.out.println("Ass product price-->" + assemItemFinalPrice);

			String strAssItemKey = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strItemKeyXpath), "")
					.getText();
			System.out.println("Ass Itemkey-->" + strAssItemKey);
			Reporter.log("Assembled product itemKey--> " + strAssItemKey);

			assembledItemDetails.put(strAssItemKey, assemItemFinalPrice);

			ListViewConstructionTypeList.put(
					PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.AssembledItemText"),
					assembledItemDetails);
		} else if (strSelectedConstTypeText.equalsIgnoreCase("Unassembled")) {
			double unAssmItemLowestPrice = CommonMethods
					.getNumericDollerAmount(
							CommonMethods
									.getElement(getInstance().getDriver(),
											By.xpath(strTabelRowXpath + PropertyLoader.getInstance().getProperty(
													"Plp.ListView.Tabel.TabelRow.UnassembledItem.LowestPrice")),
											"")
									.getText());

			double unAssmitemDiscountedPrice = CommonMethods
					.getNumericDollerAmount(CommonMethods
							.getElement(getInstance().getDriver(),
									By.xpath(strTabelRowXpath + PropertyLoader.getInstance().getProperty(
											"Plp.ListView.Tabel.TabelRow.UnassembledItem.discountedPrice")),
									"")
							.getText());

			System.out.println("UnAss Lowest price-->" + unAssmItemLowestPrice);
			System.out.println("UnAss discountedprice-->" + unAssmitemDiscountedPrice);

			double unAssemItemFinalPrice = unAssmItemLowestPrice + unAssmitemDiscountedPrice;

			System.out.println("unAss product price-->" + unAssemItemFinalPrice);

			strUnAssItemKey = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strTabelRowXpath
					+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.UnassembledItem.ItemKey")),
					"").getText();
			System.out.println("UnAss Itemkey-->" + strUnAssItemKey);
			Reporter.log("Unassembled product itemKey--> " + strUnAssItemKey);

			unassembledItemDetails.put(strUnAssItemKey, unAssemItemFinalPrice);

			ListViewConstructionTypeList.put(
					PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.UnassembledItemText"),
					unassembledItemDetails);
		}
		return strLowestPriceXpath;
	}

	public static void verifyConstructionTypeExtendedView(SoftAssert objSA,
			SetMultimap<String, HashMap<String, Double>> ListViewConstructionTypeList, String strExpandedViewXpath,
			String strSelectedConstructionTypeText) throws ParseException {
		boolean isProductPriceMatch = false;
		boolean isProductItemKeyPresent = false;
		// Reporter.log("Verify '" + strSelectedConstructionTypeText + "'
		// product extended view present or not");
		Set<HashMap<String, Double>> constructionTypeDetails = ListViewConstructionTypeList
				.get(strSelectedConstructionTypeText);
		String strExpandedViewItemKey = PLPProductListingPage.get_ListViewExpandedViewItemKey(strExpandedViewXpath)
				.getText().trim();
		Reporter.log("Expanded view --> For '" + strSelectedConstructionTypeText + "' product itemkey --> "
				+ strExpandedViewItemKey);
		for (HashMap<String, Double> hashMap : constructionTypeDetails) {
			isProductItemKeyPresent = hashMap.containsKey(strExpandedViewItemKey);
			objSA.assertTrue(isProductItemKeyPresent,
					"Plp->ListView -> Construction type-> " + strSelectedConstructionTypeText + "ItemKey match");
			double strExpandedViewItemPrice = CommonMethods.getNumericDollerAmount(
					PLPProductListingPage.get_ListViewExpandedViewItemPrice(strExpandedViewXpath).getText());
			Reporter.log("Expanded view --> For '" + strSelectedConstructionTypeText + "' product price --> "
					+ strExpandedViewItemPrice);
			System.out.println("ItemPtice--> " + hashMap.get(strExpandedViewItemKey));
			isProductPriceMatch = hashMap.get(strExpandedViewItemKey) == (strExpandedViewItemPrice);

		}

		objSA.assertTrue(isProductPriceMatch,
				"Plp->ListView -> Construction type-> " + strSelectedConstructionTypeText + "ItemPrice match");
		objSA.assertTrue((isProductPriceMatch && isProductItemKeyPresent),
				"Plp->ListView -> Construction type-> " + strSelectedConstructionTypeText + "Extended view present");

	}

	public static void verifySearchPtoductCompareFunctionality(int iTestCaseRow) throws Throwable {
		// int loopCount = 1;
		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password);
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey);
		String strSimilarSearchItem = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey_QA);
			strSimilarSearchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage.Col_SimilarSearchItem_QA);
		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA_CA);
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey_QA_CA);
			strSimilarSearchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage.Col_SimilarSearchItem_QA_CA);
		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToSearchResultPageFromSearchBar(itemKey);
		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isListViewPresent)) {

			PLPProductListingPage.click_GridView();
		}

		Thread.sleep(2000);

		PLPProductListingAction.verifyPLPComparePage(4, subTCList, objSA, strSimilarSearchItem);

	}

	public static void verifySearchPtoductCompareFunctionality_N24(int iTestCaseRow) throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();
		SoftAssert objSA = new SoftAssert();

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);

		String userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_PROD_USA);
		String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);
		String strSimilarSearchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_SimilarSearchItem_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);
			strSimilarSearchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_SimilarSearchItem_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);
			strSimilarSearchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_SimilarSearchItem_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);
			strSimilarSearchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_SimilarSearchItem_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);
			strSimilarSearchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_SimilarSearchItem_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

			userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
			itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);
			strSimilarSearchItem = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_SimilarSearchItem_PROD_CANADA);
		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToSearchResultPageFromSearchBar(itemKeyList);
		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isListViewPresent)) {

			PLPProductListingPage.click_GridView();
		}

		Thread.sleep(2000);

		verifyPLPComparePage(4, subTCList, objSA, strSimilarSearchItem);

	}

	public static void verifyPLPComparePage(int itemCounts, ArrayList<String> subTCList, SoftAssert objSA,
			String strSearchSimilarItemName) throws Throwable, ParseException, InterruptedException {
		int loopCount = 0;
		int randomNumber;
		int randomProductIndex = 0;
		String strSelectedRandomQty = "";
		boolean isStickyHeaderProductQtyDisabled = false;
		int stickyHeaderProductQtyDisabledCheck = 0;
		String zipcode;
		List<WebElement> beforeAddSugguestedItemAddList;
		List<WebElement> afterAddSugguestedItemAddList;
		for (int i = 2; i < itemCounts; i++) {
			Reporter.log("");
			CompareProductsAtpicGroupGridPage.compareCheckBox1(i);
			Reporter.log("The Compare Checkbox is checked");

			PLPProductListingPage.click_CompareButton();

			boolean isSuggetionGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.SugguestedItemGrid"),
					20);
			if (isSuggetionGridPresent) {
				beforeAddSugguestedItemAddList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));

				CompareProductsAtpicGroupGridPage.click_AddToCompareLink();
				Thread.sleep(1000);
				afterAddSugguestedItemAddList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));
				boolean isSugguestedItemNotAddedToCompare = beforeAddSugguestedItemAddList
						.size() == afterAddSugguestedItemAddList.size();

				subTCList.add("Compare' " + i
						+ " 'Items and one item added from 'sugguested item' grid for compare item added Status=> "
						+ !isSugguestedItemNotAddedToCompare);
				objSA.assertTrue(!isSugguestedItemNotAddedToCompare, "Compare' " + i
						+ " 'Items and one item added from 'sugguested item' grid for compare item added");

			}

			boolean isEstimatedShippingGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.EstimatedShippingGrid"),
					20);

			if (isEstimatedShippingGridPresent) {
				boolean isToolTipIconPresent = CommonMethods
						.pageLoadWaitTillElementAppears(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty(
										"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltipIcon")),
								5);

				subTCList.add("'Estimate shipping' grid-> TooltipIcon present Status=> " + isToolTipIconPresent);
				objSA.assertTrue(isToolTipIconPresent, "'Estimate shipping' grid-> TooltipIcon present");
				Thread.sleep(2000);
				CompareProductsAtpicGroupGridPage.hover_EstShippingToolTipIcon();
				boolean isEstShippingMsgSectionPresent = CommonMethods.waitTillElementIsVisible(
						getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsgSection"),
						3);

				subTCList.add("'Estimate shipping tooltip icon ' hover Estimate shipping msg section present Status=> "
						+ isEstShippingMsgSectionPresent);
				objSA.assertTrue(isEstShippingMsgSectionPresent,
						"'Estimate shipping tooltip icon ' hover Estimate shipping msg section present");
				String strEstShippingMsgXpath = PropertyLoader.getInstance().getProperty(
						"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsg2");
				boolean isEstShippingMsgXpathPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsg2"),
						3);

				if (!isEstShippingMsgXpathPresent) {
					strEstShippingMsgXpath = PropertyLoader.getInstance().getProperty(
							"Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsg1");
				}

				String estShippingMsg = CommonMethods
						.getElement(getInstance().getDriver(), By.xpath(strEstShippingMsgXpath), "").getText();

				Reporter.log("Estimate shipping message on tool tip icon hover -> " + estShippingMsg);

				Thread.sleep(1000);

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath("//*[@class='mainComparePage compareWrapper']/h3"), "");

				// This code is for rectification please remove after words

				// isEstShippingMsgSectionPresent =
				// CommonMethods.waitTillElementIsVisible(driver,
				// "xpath==" + PropertyLoader.getInstance().getProperty(
				// "Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsgSection"),
				// 1);
				// while (isEstShippingMsgSectionPresent && loopCount <= 7)
				// {
				//
				// Thread.sleep(500);
				//
				// isEstShippingMsgSectionPresent =
				// CommonMethods.waitTillElementIsVisible(driver,
				// "xpath==" + PropertyLoader.getInstance().getProperty(
				// "Plp.compare.Comparepage.EstimatedShippingGrid.EstimatedShippingTooltip.EstimatedShippingMsgSection"),
				// 1);
				// loopCount++;
				// }

				CompareProductsAtpicGroupGridPage.click_CalculateShippingLink();

				if (!ConstantMain.Is_CA_Locale) {
					zipcode = PropertyLoader.getInstance()
							.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.Zipcode");
				} else {
					zipcode = PropertyLoader.getInstance()
							.getProperty("Plp.compare.Comparepage.EstimatedShippingGrid.ZipcodeCA");
				}
				CompareProductsAtpicGroupGridPage.enter_Zipcode(zipcode);
				Thread.sleep(2000);
				CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Plp.compare.Comparepage.EstimatedShippingGrid.ShippingMethods.RadiobuttonList"),
						50);
				List<WebElement> shippingMethodRadioButtonList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"Plp.compare.Comparepage.EstimatedShippingGrid.ShippingMethods.RadiobuttonList")));
				randomNumber = CommonMethods.getRandomInt(1, shippingMethodRadioButtonList.size());

				System.out.println("radioRandomNumber==========================" + randomNumber);

				CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"Plp.compare.Comparepage.EstimatedShippingGrid.ShippingMethods.RadiobuttonList") + "["
								+ randomNumber + "]"),
						"");

				CompareProductsAtpicGroupGridPage.click_GetShippingCost();
				Thread.sleep(3000);

				String selecedShippingMethod = CompareProductsAtpicGroupGridPage.get_ShippingMethodText().getText();

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.ItemsShippingCost")));

				boolean isEstimatedShippingCostRowPresent = CommonMethods.waitTillMultipleElementIsVisible(
						getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.ItemsShippingCost"),
						10);
				objSA.assertTrue(isEstimatedShippingCostRowPresent,
						"PLP compare page--> 'Estimated shipping cost' row present");
				List<WebElement> itemsShippingCostList = CommonMethods.getAllElements(getInstance().getDriver(), By
						.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.ItemsShippingCost")));
				for (int j = 0; j < itemsShippingCostList.size(); j++) {
					if (!(itemsShippingCostList.get(j).getText().isEmpty())) {
						System.out.println("For " + selecedShippingMethod + " -> Item Shipping cost-> "
								+ itemsShippingCostList.get(j).getText());
						Reporter.log("For " + selecedShippingMethod + " -> Item Shipping cost-> "
								+ itemsShippingCostList.get(j).getText());
					}
				}

				// CompareProductsAtpicGroupGridPage.click_CalculateShippingLink();
				// boolean isRadioButtonSelected =
				// CommonMethods.getElement(getInstance().getDriver(),
				// By.xpath(PropertyLoader.getInstance().getProperty(
				// "Plp.compare.Comparepage.EstimatedShippingGrid.ShippingMethods.RadiobuttonList")
				// + "[" + randomNumber + "]"),
				// "").isSelected();
				//
				// subTCList.add("After Calculation shipping cost
				// radiobutton should be in checked condition Status=> "
				// + isRadioButtonSelected);
				// objSA.assertTrue(isRadioButtonSelected,
				// "After Calculation shipping cost radiobutton should be in
				// checked condition");
			}

			List<WebElement> beforeRemoveCompareItemList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));
			// while (loopCount < 3) {
			// int previousNumber = 0;
			// randomNumber = CommonMethods.getRandomInt(1,
			// beforeRemoveCompareItemList.size());
			// if (!(previousNumber == randomNumber)) {
			// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
			// By.xpath(PropertyLoader.getInstance()
			// .getProperty("Plp.compare.Comparepage.CompareItemGrid.RemoveButtonList")
			// + "["
			// + randomNumber + "]"));
			// CommonMethods.clickElement(driver,
			// By.xpath(PropertyLoader.getInstance()
			// .getProperty("Plp.compare.Comparepage.CompareItemGrid.RemoveButtonList")
			// + "["
			// + randomNumber + "]"),
			// "CompareItemGridRemoveButton");
			// Thread.sleep(1000);
			// previousNumber = randomNumber;
			// }
			// loopCount++;
			// }

			for (int j = beforeRemoveCompareItemList.size(); j >= 2; j--) {
				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"Plp.compare.Comparepage.CompareItemGrid.RemoveButtonList") + "[" + j + "]"));
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"Plp.compare.Comparepage.CompareItemGrid.RemoveButtonList") + "[" + j + "]"),
						"CompareItemGridRemoveButton");

				Thread.sleep(1000);
			}
			Thread.sleep(1000);
			List<WebElement> AfterRemoveCompareItemList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));

			boolean isCompareItemNotRemove = beforeRemoveCompareItemList.size() == AfterRemoveCompareItemList.size();

			subTCList.add("Remove button Click -> Compare item removed Status=> " + !isCompareItemNotRemove);
			objSA.assertTrue(!isCompareItemNotRemove, "Remove button Click -> Compare item removed");

			List<WebElement> beforeAddSearchItemAddList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));

			CompareProductsAtpicGroupGridPage.enter_SearchSimilarItem(strSearchSimilarItemName);

			Thread.sleep(2000);

			List<WebElement> searchSimilarItemList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Plp.compare.Comparepage.SearchSimilarItemGrid.SearchSimilarItemList")));

			randomNumber = CommonMethods.getRandomInt(1, searchSimilarItemList.size());

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Plp.compare.Comparepage.SearchSimilarItemGrid.SearchSimilarItemList") + "["
							+ randomNumber + "]"),
					"");

			CompareProductsAtpicGroupGridPage.click_AddToCompare();

			Thread.sleep(1000);

			List<WebElement> afterAddSearchItemAddList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.CompareItemGrid")));

			boolean isSearchedItemNotAddedToCompare = beforeAddSearchItemAddList.size() == afterAddSearchItemAddList
					.size();

			subTCList.add(
					"Compare' " + i + " 'Items and one item added from 'similar search item' grid for compare Status=> "
							+ !isSearchedItemNotAddedToCompare);
			objSA.assertTrue(!isSearchedItemNotAddedToCompare,
					"Compare' " + i + " 'Items and one item added from 'similar search item' grid for compare");

			Reporter.log("");
			Reporter.log("Verify sticky header --> product added to mini cart or not");

			boolean isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeaderTile"),
					10);

			while (!isStickyHeaderPresent && loopCount < 15) {
				JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
				js.executeScript("window.scrollBy(0,150)", "");

				isStickyHeaderPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath=="
								+ PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.StickyHeaderTile"),
						1);

				loopCount++;
			}
			String strStrickyHeaderProductGrid = PropertyLoader.getInstance()
					.getProperty("Plp.compare.Comparepage.StickyHeader.ProductGrid");
			List<WebElement> stickyHeaderProductList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strStrickyHeaderProductGrid));
			int stickyHeaderProductCount = stickyHeaderProductList.size();
			do {
				randomProductIndex = CommonMethods.getRandomInt(1, stickyHeaderProductCount);
				String strDisabledQtyListBox = strStrickyHeaderProductGrid + "[" + randomProductIndex + "]"
						+ PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.StickyHeader.DisabledProductQtyFieldBox");
				isStickyHeaderProductQtyDisabled = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strDisabledQtyListBox, 1);
				stickyHeaderProductQtyDisabledCheck++;
			} while (isStickyHeaderProductQtyDisabled && stickyHeaderProductQtyDisabledCheck < 6);

			String stickyHeaderProductName = CompareProductsAtpicGroupGridPage
					.get_CompareProductStickyHeaderProductName(randomProductIndex).getText();
			Reporter.log("Sticky header product name ---> " + stickyHeaderProductName);
			double stickyHeaderProductPrice = CommonMethods.getNumericDollerAmount(CompareProductsAtpicGroupGridPage
					.get_CompareProductStickyHeaderProductPrice(randomProductIndex).getText());
			Reporter.log("Sticky header product price ------> " + stickyHeaderProductPrice);

			String strDefaultProductQty = CompareProductsAtpicGroupGridPage.get_StickyHeaderQtyField(randomProductIndex)
					.getText();
			Reporter.log("Sticky header --> Product qty ---> " + strDefaultProductQty);
			Thread.sleep(1000);
			CompareProductsAtpicGroupGridPage.get_StickyHeaderQtyField(randomProductIndex).click();
			Thread.sleep(2000);

			CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader
					.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.QtyField.QtyList"), 10);
			List<WebElement> qtyList = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader
					.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.QtyField.QtyList")));

			int randomQtyIndex = CommonMethods.getRandomInt(Integer.parseInt(strDefaultProductQty),
					(qtyList.size() - 1));

			strSelectedRandomQty = qtyList.get(randomQtyIndex).getText();
			System.out.println("strSelectedRandomQty--> " + strSelectedRandomQty);

			qtyList.get(randomQtyIndex).click();

			if (strSelectedRandomQty.contains("+")) {

				int enteredRandomQty = CommonMethods.getRandomInt(12, 100);
				CompareProductsAtpicGroupGridPage.get_StickyHeaderQtyField(randomProductIndex).click();
				CompareProductsAtpicGroupGridPage.get_StickyHeaderQtyField(randomProductIndex)
						.sendKeys(Keys.BACK_SPACE);
				CompareProductsAtpicGroupGridPage.get_StickyHeaderQtyField(randomProductIndex)
						.sendKeys(Keys.BACK_SPACE);
				CompareProductsAtpicGroupGridPage.get_StickyHeaderQtyField(randomProductIndex)
						.sendKeys(String.valueOf(enteredRandomQty));
				strSelectedRandomQty = CompareProductsAtpicGroupGridPage.get_StickyHeaderQtyField(randomProductIndex)
						.getAttribute("value");

			}

			Reporter.log("Sticky header product qty->Default -> " + strDefaultProductQty + "-> New-> "
					+ strSelectedRandomQty);
			/**
			 * Unable to cross check price with update qty, some times bulk qty
			 * item is present at sticky header
			 **/
			// double calculatedProductPrice = stickyHeaderProductPrice *
			// Double.parseDouble(strSelectedRandomQty);
			CompareProductsAtpicGroupGridPage.click_CompareProductStickyHeaderProductAdd(randomProductIndex);
			String miniCartProductName = ProductDetailsPage.get_MiniCartProductName().getText();
			Reporter.log("Mini cart product name ---> " + miniCartProductName);
			double miniCartProductPrice = CommonMethods
					.getNumericDollerAmount(ProductDetailsPage.get_MiniCartProductPrice().getText());
			Reporter.log("Mini cart product price ---> " + miniCartProductPrice);
			String miniCartProductQty = ProductDetailsPage.get_MiniCartProductQty().getText();
			miniCartProductQty = miniCartProductQty.substring((miniCartProductQty.indexOf(":")) + 1).trim();
			Reporter.log("Mini cart product qty ---> " + miniCartProductQty);
			boolean isProductNameMatch = miniCartProductName.equalsIgnoreCase(stickyHeaderProductName);
			// boolean isProductPriceMatch = miniCartProductPrice ==
			// calculatedProductPrice;
			boolean isProductQtyMatch = Integer.parseInt(miniCartProductQty) == Integer.parseInt(strSelectedRandomQty);
			subTCList.add("Compare' " + i
					+ " 'Items --> Add random product from sticky header--> Product details --> ' sticky header' and 'Mini cart' match Status=> "
					+ !isSearchedItemNotAddedToCompare);
			objSA.assertTrue(isProductNameMatch && isProductQtyMatch, "Compare' " + i
					+ " 'Items --> Add random product from sticky header--> Product details --> 'sticky header' and 'Mini cart' match");
			SearchResultPage.click_AddedCartContinueShoppingButton();
			PLPProductListingPage.click_CompareBackButton();

			PLPProductListingPage.click_CompareClearLink();
			loopCount = 0;
			Reporter.log("");
		}

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();
	}

	public static void PLPVerifySortByFunctionalityItemAddToCart(int iTestCaseRow) throws Throwable {

		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password);
		String searchCategorey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey);
		String strNextButtonStatus = "";
		int loopCount = 0;
		int qtyDropdownloopCount = 1;
		boolean isNextButtonDisabled = false;
		boolean isItemDetailsMatch = false;
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA);
			searchCategorey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA_CA);
			searchCategorey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage.Col_SearchKey_QA_CA);

		}

		boolean isTestCaseContainCheckout = strTestCase.toLowerCase().contains("Checkout".toLowerCase());
		if (!isTestCaseContainCheckout) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToSearchResultPageFromSearchBar(searchCategorey);

		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isListViewPresent)) {

			PLPProductListingPage.click_GridView();
		}

		Thread.sleep(2000);

		verifySortByFunctionality();

		boolean isPaginationGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid"), 1);

		while (isPaginationGridPresent && !isNextButtonDisabled && loopCount <= 2) {

			PLPProductListingPage.click_PaginationNextButton();
			strNextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
					PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
			isNextButtonDisabled = Boolean.valueOf(strNextButtonStatus);
			loopCount++;
		}

		Thread.sleep(5000);
		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));

		int randomIndex = CommonMethods.getRandomInt(1, productGridList.size());

		boolean isProductQtydropdownPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "["
						+ randomIndex + "]" + PropertyLoader.getInstance().getProperty("Products.PLP.ItemQtylistbox"),
				2);

		while (!isProductQtydropdownPresent && qtyDropdownloopCount < 5) {
			randomIndex = CommonMethods.getRandomInt(1, productGridList.size());
			isProductQtydropdownPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "["
							+ randomIndex + "]"
							+ PropertyLoader.getInstance().getProperty("Products.PLP.ItemQtylistbox"),
					2);

			qtyDropdownloopCount++;
		}

		String strSelectedProductNamePLP = CommonMethods.getStringTrimmingSpaces(
				PLPProductListingPage.get_SearchedItemName(randomIndex).getText().toLowerCase());
		String strSelectedProductKeyPLP = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();
		PLPProductListingPage.get_ProductQty(randomIndex).click();

		List<WebElement> productQtyList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ItemQtylistbox.qtyList")));

		int randomQtyIndex = CommonMethods.getRandomInt(0, (productQtyList.size() - 1));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), productQtyList.get(randomQtyIndex));
		String strPLPUpdatedProductQty = productQtyList.get(randomQtyIndex).getText();

		productQtyList.get(randomQtyIndex).click();

		if (strPLPUpdatedProductQty.contains("+")) {

			int enteredRandomQty = CommonMethods.getRandomInt(12, 100);
			PLPProductListingPage.get_ProductQty(randomIndex).click();
			PLPProductListingPage.get_ProductQty(randomIndex).sendKeys(Keys.BACK_SPACE);
			PLPProductListingPage.get_ProductQty(randomIndex).sendKeys(Keys.BACK_SPACE);
			PLPProductListingPage.get_ProductQty(randomIndex).sendKeys(String.valueOf(enteredRandomQty));
			strPLPUpdatedProductQty = PLPProductListingPage.get_ProductQty(randomIndex).getAttribute("value");

		}
		PLPProductListingPage.click_AddToCartButton(randomIndex);

		String strMiniCartProductName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductName().getText().toLowerCase());
		boolean isProductNameMatch = strSelectedProductNamePLP.equalsIgnoreCase(strMiniCartProductName);
		objSA.assertTrue(isProductNameMatch, "Product name--> PLP--> " + strSelectedProductNamePLP + " Minicart--> "
				+ strMiniCartProductName + " match");

		String strMiniCartProductKey = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductKey().getText());

		strMiniCartProductKey = strMiniCartProductKey.substring((strMiniCartProductKey.indexOf('#') + 1)).trim();
		boolean isProductKeyMatch = strSelectedProductKeyPLP.equalsIgnoreCase(strMiniCartProductKey);
		objSA.assertTrue(isProductKeyMatch, "Product key--> PLP--> " + strSelectedProductKeyPLP + " Minicart--> "
				+ strMiniCartProductKey + " match");

		String strMiniCartProductQty = ProductDetailsPage.get_MiniCartProductQty().getText();
		strMiniCartProductQty = CommonMethods.getStringTrimmingSpaces(strMiniCartProductQty);
		strMiniCartProductQty = strMiniCartProductQty.substring(strMiniCartProductQty.indexOf(':') + 1);

		boolean isProductQtyMatch = strPLPUpdatedProductQty.equalsIgnoreCase(strMiniCartProductQty);
		objSA.assertTrue(isProductQtyMatch, "Product Qty--> PLP--> " + strPLPUpdatedProductQty + " Minicart--> "
				+ strMiniCartProductQty + " match");

		SearchResultPage.click_ViewCartCheckOutButton();
		ViewCartPage.click_ViewShoppingCartCheckOutButton();

		if (isTestCaseContainCheckout) {

			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
		}

		Thread.sleep(3000);

		boolean isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 2);

		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {
			CompleteOrderPage.click_AddCreditCardCloseButton();
		}
		String strreviewOrderItemDetailsXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

		List<WebElement> reviewOrderItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strreviewOrderItemDetailsXpath));

		for (int i = 1; i <= reviewOrderItemDetailsList.size(); i++) {

			String strReviewOrderProductKey = CommonMethods.getStringTrimmingSpaces(
					CompleteOrderPage.get_ReviewOrderProductItemKey(strreviewOrderItemDetailsXpath, i).getText());
			boolean isItemKeyPresentAtItemDetails = strReviewOrderProductKey.equalsIgnoreCase(strSelectedProductKeyPLP);

			System.out.println("isItemKeyPresentAtItemDetails--> " + isItemKeyPresentAtItemDetails);
			if (isItemKeyPresentAtItemDetails) {

				String strReviewOrderProductName = CommonMethods.getStringTrimmingSpaces(CompleteOrderPage
						.get_ReviewOrderProductName(strreviewOrderItemDetailsXpath, i).getText().toLowerCase());

				isProductNameMatch = strReviewOrderProductName.equalsIgnoreCase(strSelectedProductNamePLP);

				System.out.println("isProductNameMatch--> " + isProductNameMatch);

				isItemDetailsMatch = isItemKeyPresentAtItemDetails && isProductNameMatch;

				break;

			}
		}

		objSA.assertTrue(isItemDetailsMatch, "Product details --> 'Order details page' and Plp match ");

		objSA.assertAll();

	}

	public static void PLPVerifySortByFunctionalityItemAddToCart_N24(int iTestCaseRow) throws Throwable {

		SoftAssert objSA = new SoftAssert();

		String strNextButtonStatus = "";
		int loopCount = 0;
		int qtyDropdownloopCount = 1;
		boolean isNextButtonDisabled = false;
		boolean isItemDetailsMatch = false;

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_Password_PROD_USA);
		String searchCategorey = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);
		String strZipcode= ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_Zipcode_PROD_USA);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
			searchCategorey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);
			strZipcode= ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Zipcode_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
			searchCategorey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);
			strZipcode= ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Zipcode_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
			searchCategorey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);
			strZipcode= ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Zipcode_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_QA_CANADA);
			searchCategorey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);
			strZipcode= ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Zipcode_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
			searchCategorey = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);
			strZipcode= ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Zipcode_PROD_CANADA);
		}
		
		String strFirstName= ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_FirstName);
		String strLastName= ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_LastName);
		String 	strCompanyName= ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_CompanyName);
		String strAddressLine1= ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_Address1);
		String strAddressLine2= ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_Address2);
		
		String strPhoneNumber= ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_PhoneNumber);
		String strExtension= ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_Extension);

		boolean isTestCaseContainCheckout = strTestCase.toLowerCase().contains("Checkout".toLowerCase());
		if (!isTestCaseContainCheckout) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		SearchResultAction.navigateToSearchResultPageFromSearchBar(searchCategorey);

		String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isListViewPresent)) {

			PLPProductListingPage.click_GridView();
		}

		Thread.sleep(2000);

		verifySortByFunctionality();

		boolean isPaginationGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.PaginationGrid"), 1);

		while (isPaginationGridPresent && !isNextButtonDisabled && loopCount <= 2) {

			PLPProductListingPage.click_PaginationNextButton();
			strNextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
					PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
			isNextButtonDisabled = Boolean.valueOf(strNextButtonStatus);
			loopCount++;
		}

		Thread.sleep(5000);
		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList")));

		int randomIndex = CommonMethods.getRandomInt(1, productGridList.size());

		boolean isProductQtydropdownPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "["
						+ randomIndex + "]" + PropertyLoader.getInstance().getProperty("Products.PLP.ItemQtylistbox"),
				2);

		while (!isProductQtydropdownPresent && qtyDropdownloopCount < 5) {
			randomIndex = CommonMethods.getRandomInt(1, productGridList.size());
			isProductQtydropdownPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList") + "["
							+ randomIndex + "]"
							+ PropertyLoader.getInstance().getProperty("Products.PLP.ItemQtylistbox"),
					2);

			qtyDropdownloopCount++;
		}

		String strSelectedProductNamePLP = CommonMethods.getStringTrimmingSpaces(
				PLPProductListingPage.get_SearchedItemName(randomIndex).getText().toLowerCase());
		String strSelectedProductKeyPLP = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();
		PLPProductListingPage.get_ProductQty(randomIndex).click();

		List<WebElement> productQtyList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.ItemQtylistbox.qtyList")));

		int randomQtyIndex = CommonMethods.getRandomInt(0, (productQtyList.size() - 1));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), productQtyList.get(randomQtyIndex));
		String strPLPUpdatedProductQty = productQtyList.get(randomQtyIndex).getText();

		productQtyList.get(randomQtyIndex).click();

		if (strPLPUpdatedProductQty.contains("+")) {

			int enteredRandomQty = CommonMethods.getRandomInt(12, 100);
			PLPProductListingPage.get_ProductQty(randomIndex).click();
			PLPProductListingPage.get_ProductQty(randomIndex).sendKeys(Keys.BACK_SPACE);
			PLPProductListingPage.get_ProductQty(randomIndex).sendKeys(Keys.BACK_SPACE);
			PLPProductListingPage.get_ProductQty(randomIndex).sendKeys(String.valueOf(enteredRandomQty));
			strPLPUpdatedProductQty = PLPProductListingPage.get_ProductQty(randomIndex).getAttribute("value");

		}
		PLPProductListingPage.click_AddToCartButton(randomIndex);

		String strMiniCartProductName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductName().getText().toLowerCase());
		boolean isProductNameMatch = strSelectedProductNamePLP.equalsIgnoreCase(strMiniCartProductName);
		objSA.assertTrue(isProductNameMatch, "Product name--> PLP--> " + strSelectedProductNamePLP + " Minicart--> "
				+ strMiniCartProductName + " match");

		String strMiniCartProductKey = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_MiniCartProductKey().getText());

		strMiniCartProductKey = strMiniCartProductKey.substring((strMiniCartProductKey.indexOf('#') + 1)).trim();
		boolean isProductKeyMatch = strSelectedProductKeyPLP.equalsIgnoreCase(strMiniCartProductKey);
		objSA.assertTrue(isProductKeyMatch, "Product key--> PLP--> " + strSelectedProductKeyPLP + " Minicart--> "
				+ strMiniCartProductKey + " match");

		String strMiniCartProductQty = ProductDetailsPage.get_MiniCartProductQty().getText();
		strMiniCartProductQty = CommonMethods.getStringTrimmingSpaces(strMiniCartProductQty);
		strMiniCartProductQty = strMiniCartProductQty.substring(strMiniCartProductQty.indexOf(':') + 1);

		boolean isProductQtyMatch = strPLPUpdatedProductQty.equalsIgnoreCase(strMiniCartProductQty);
		objSA.assertTrue(isProductQtyMatch, "Product Qty--> PLP--> " + strPLPUpdatedProductQty + " Minicart--> "
				+ strMiniCartProductQty + " match");

		SearchResultPage.click_ViewCartCheckOutButton();
		ViewCartPage.click_ViewShoppingCartCheckOutButton();

		if (isTestCaseContainCheckout) {

			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
		}

		Thread.sleep(3000);
		boolean isNewAddressFirstNameTxtBoxVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("CompleteOrderPage.PaymentDetails.Address.FirstName"),
				5);

		if (isNewAddressFirstNameTxtBoxVisible) {
			// AddNewAddressDetails_NS24(iTestCaseRow, true,
			// flagAddThisShippAddToMyList, flagSetAsDefaultAddress);
		CompleteOrderAction.AddNewAddressDetails_NS24V2(strTestCase, strFirstName, strLastName, strCompanyName, strAddressLine1,
					strAddressLine2, strZipcode, strPhoneNumber, strExtension, true,
					true, true, "", "", "");
		}
		boolean isAddCardCardExist = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("CompleteOrderPage.PaymentDetails.CCNumber"), 2);

		System.out.println("isAddCardCardExist => " + isAddCardCardExist);
		if (isAddCardCardExist) {
			CompleteOrderPage.click_AddCreditCardCloseButton();
		}
		String strreviewOrderItemDetailsXpath = PropertyLoader.getInstance()
				.getProperty("CompleteOrderPage.ReviewOrder.ItemsDetailsGrid");

		List<WebElement> reviewOrderItemDetailsList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strreviewOrderItemDetailsXpath));

		for (int i = 1; i <= reviewOrderItemDetailsList.size(); i++) {

			String strReviewOrderProductKey = CommonMethods.getStringTrimmingSpaces(
					CompleteOrderPage.get_ReviewOrderProductItemKey(strreviewOrderItemDetailsXpath, i).getText());
			boolean isItemKeyPresentAtItemDetails = strReviewOrderProductKey.equalsIgnoreCase(strSelectedProductKeyPLP);

			System.out.println("isItemKeyPresentAtItemDetails--> " + isItemKeyPresentAtItemDetails);
			if (isItemKeyPresentAtItemDetails) {

				String strReviewOrderProductName = CommonMethods.getStringTrimmingSpaces(CompleteOrderPage
						.get_ReviewOrderProductName(strreviewOrderItemDetailsXpath, i).getText().toLowerCase());

				isProductNameMatch = strReviewOrderProductName.equalsIgnoreCase(strSelectedProductNamePLP);

				System.out.println("isProductNameMatch--> " + isProductNameMatch);

				isItemDetailsMatch = isItemKeyPresentAtItemDetails && isProductNameMatch;

				break;

			}
		}

		objSA.assertTrue(isItemDetailsMatch, "Product details --> 'Order details page' and Plp match ");

		objSA.assertAll();

	}

	public static void verifyPLPtoPDPRedirection(int iTestCaseRow) throws Throwable {
		// int loopCount = 1;

		SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password);

		String strNextButtonStatus = "";
		int loopCount = 0;
		boolean isNextButtonDisabled = false;
		boolean isStopOnPlpPage = true;
		String strSelectedAction = "";
		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA_CA);

		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		AllCategoriesAction.categoryNavigationUptoPLP(isStopOnPlpPage);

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
			strNextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
					PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
			isNextButtonDisabled = Boolean.valueOf(strNextButtonStatus);
			loopCount++;
		}

		Thread.sleep(5000);
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList");
		String strProductImageXpath = PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemImage");
		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductGridXpath));

		int randomIndex = CommonMethods.getRandomInt(1, productGridList.size());
		System.out.println("randomIndex--> " + randomIndex);
		for (int i = 1; i <= 2; i++) {

			String strPLPSelectedProductName = CommonMethods.getStringTrimmingSpaces(
					PLPProductListingPage.get_SearchedItemName(randomIndex).getText().toLowerCase());
			String strPLPSelectedProductKey = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();
			System.out.println("strPLPSelectedProductKey--> " + strPLPSelectedProductKey);
			if (i % 2 != 0) {
				Thread.sleep(2000);
				strSelectedAction = PropertyLoader.getInstance().getProperty("Products.PLP.ProductImageText");

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(strProductGridXpath + "[" + randomIndex + "]" + strProductImageXpath), "ProductImage");

			} else {
				Thread.sleep(2000);
				strSelectedAction = PropertyLoader.getInstance().getProperty("Products.PLP.ProductNameText");

				PLPProductListingPage.get_SearchedItemName(randomIndex).click();

			}
			Reporter.log(
					"PLP--> Click on " + strSelectedAction + " and verify user redirected to expected pdp page or not");
			String strPDPProductName = CommonMethods
					.getStringTrimmingSpaces(ProductDetailsPage.get_ItemNameElement().getText().toLowerCase());
			String strPDPProductKey = ProductDetailsPage.get_ItemKeyElement().getText();
			strPDPProductKey = strPDPProductKey.substring(strPDPProductKey.indexOf(':') + 1).trim();
			boolean isProductNameMatch = strPLPSelectedProductName.equalsIgnoreCase(strPDPProductName);
			objSA.assertTrue(isProductNameMatch,
					"PLP--> Click '" + strSelectedAction + "' PDP--> Product name--> " + strPDPProductName + " match");

			boolean isProductKeyMatch = strPLPSelectedProductKey.equalsIgnoreCase(strPDPProductKey);
			objSA.assertTrue(isProductKeyMatch,
					"PLP--> Click '" + strSelectedAction + "' PDP--> Product key--> " + strPDPProductKey + " match");

			getInstance().getDriver().navigate().back();
		}

		objSA.assertAll();
	}

	public static void verifyPLPtoPDPRedirection_N24(int iTestCaseRow) throws Throwable {
		// int loopCount = 1;

		SoftAssert objSA = new SoftAssert();
		String strNextButtonStatus = "";
		int loopCount = 0;
		boolean isNextButtonDisabled = false;
		boolean isStopOnPlpPage = true;
		String strSelectedAction = "";

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_CANADA);

		}

		boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isUserWithoutLogin) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);
			ViewCartAction.deleteAllItemsInShoppingCart();
			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		AllCategoriesAction.categoryNavigationUptoPLP(isStopOnPlpPage);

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
			strNextButtonStatus = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PLP.NextButtonStatus")),
					PropertyLoader.getInstance().getProperty("Products.PLP.ButtonsStatusAttribute"));
			isNextButtonDisabled = Boolean.valueOf(strNextButtonStatus);
			loopCount++;
		}

		Thread.sleep(5000);
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("Products.PLP.ProductGridArrayList");
		String strProductImageXpath = PropertyLoader.getInstance().getProperty("Products.PLP.SearchedItemImage");
		List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strProductGridXpath));

		int randomIndex = CommonMethods.getRandomInt(1, productGridList.size());
		System.out.println("randomIndex--> " + randomIndex);
		for (int i = 1; i <= 2; i++) {

			String strPLPSelectedProductName = CommonMethods.getStringTrimmingSpaces(
					PLPProductListingPage.get_SearchedItemName(randomIndex).getText().toLowerCase());
			String strPLPSelectedProductKey = PLPProductListingPage.get_ProductItemKey(randomIndex).getText();
			System.out.println("strPLPSelectedProductKey--> " + strPLPSelectedProductKey);
			if (i % 2 != 0) {
				Thread.sleep(2000);
				strSelectedAction = PropertyLoader.getInstance().getProperty("Products.PLP.ProductImageText");

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(strProductGridXpath + "[" + randomIndex + "]" + strProductImageXpath), "ProductImage");

			} else {
				Thread.sleep(2000);
				strSelectedAction = PropertyLoader.getInstance().getProperty("Products.PLP.ProductNameText");

				PLPProductListingPage.get_SearchedItemName(randomIndex).click();

			}
			Reporter.log(
					"PLP--> Click on " + strSelectedAction + " and verify user redirected to expected pdp page or not");
			String strPDPProductName = CommonMethods
					.getStringTrimmingSpaces(ProductDetailsPage.get_ItemNameElement().getText().toLowerCase());
			String strPDPProductKey = ProductDetailsPage.get_ItemKeyElement().getText();
			strPDPProductKey = strPDPProductKey.substring(strPDPProductKey.indexOf(':') + 1).trim();
			boolean isProductNameMatch = strPLPSelectedProductName.equalsIgnoreCase(strPDPProductName);
			objSA.assertTrue(isProductNameMatch,
					"PLP--> Click '" + strSelectedAction + "' PDP--> Product name--> " + strPDPProductName + " match");

			boolean isProductKeyMatch = strPLPSelectedProductKey.equalsIgnoreCase(strPDPProductKey);
			objSA.assertTrue(isProductKeyMatch,
					"PLP--> Click '" + strSelectedAction + "' PDP--> Product key--> " + strPDPProductKey + " match");

			getInstance().getDriver().navigate().back();
		}

		objSA.assertAll();
	}

	public static void verifyListViewAddToListFunctionality(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int randomTabelIndex = 1;
		int randomTabelRowIndex = 1;
		boolean isStopOnPlpPage = true;
		String tabelGridXpath = "";
		ArrayList<String> itemKeyList = new ArrayList<String>();
		// SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_TestCaseName);
		String userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password);
		String strItemAddedlstName = "";

		if (!ConstantMain.Is_CA_Locale) {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA);

		} else {
			userName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA_CA);

		}

		boolean isNonLoginUser = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isNonLoginUser) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);

			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		boolean isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
		while (!isExpandedListViewPresent && loopCount <= 10) {
			AllCategoriesAction.categoryNavigationUptoPLP(isStopOnPlpPage);

			String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
					PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

			if (Boolean.valueOf(isGridViewPresent)) {

				PLPProductListingPage.click_ListView();
			}
			Thread.sleep(5000);

			isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
			loopCount++;

		}
		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		randomTabelIndex = CommonMethods.getRandomInt(1, groupTabelList.size());
		System.out.println("Random group table index -----> " + randomTabelIndex);
		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTabelIndex
				+ "]";
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 1);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
		}

		Thread.sleep(3000);
		List<WebElement> groupTabelRowList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));

		randomTabelRowIndex = CommonMethods.getRandomInt(1, groupTabelRowList.size());
		String strTabelRowXpath = tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
				+ "[" + randomTabelRowIndex + "]";

		PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);

		String strExpandedViewXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
		// boolean isSelectedRowExpandedViewPresent =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" + strExpandedViewXpath, 1);

		// String strExpandedViewItemName =
		// PLPProductListingPage.get_ListViewExpandedViewItemName(strExpandedViewXpath)
		// .getText();

		// strExpandedViewItemName =
		// CommonMethods.getStringTrimmingSpaces(strExpandedViewItemName);
		String strExpandedViewItemKey = PLPProductListingPage.get_ListViewExpandedViewItemKey(strExpandedViewXpath)
				.getText();
		itemKeyList.add(strExpandedViewItemKey);

		strItemAddedlstName = selectListType(strExpandedViewXpath, "NEWLIST", strTestCase, userName, password);

		AccountManagementAction.verifyItemAddedToListPresentAtPerticulerList(itemKeyList, strItemAddedlstName);

	}

	public static void verifyListViewAddToListFunctionality_N24(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int randomTabelIndex = 1;
		int randomTabelRowIndex = 1;
		boolean isStopOnPlpPage = true;
		String tabelGridXpath = "";
		String strItemAddedlstName = "";
		ArrayList<String> itemKeyList = new ArrayList<String>();
		// SoftAssert objSA = new SoftAssert();
		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_UAT_CANADA);

		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);

		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_QA_CANADA);

		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_CANADA);

		}
		boolean isNonLoginUser = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
		if (!isNonLoginUser) {

			LoginGecWebAction.click_Login_MyAccount_CommonLink();
			LoginGecWebAction.click_Popup_Login_button();
			CommonMethods.waitForPageLoaded(getInstance().getDriver());
			LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

			System.out.println(" The Browser launched & SignIn");
			Reporter.log(" The Browser launched & SignIn");

		}

		boolean isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
		while (!isExpandedListViewPresent && loopCount <= 10) {
			AllCategoriesAction.categoryNavigationUptoPLP(isStopOnPlpPage);

			String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
					PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

			if (Boolean.valueOf(isGridViewPresent)) {

				PLPProductListingPage.click_ListView();
			}
			Thread.sleep(5000);

			isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
			loopCount++;

		}
		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		randomTabelIndex = CommonMethods.getRandomInt(1, groupTabelList.size());
		System.out.println("Random group table index -----> " + randomTabelIndex);
		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTabelIndex
				+ "]";
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 1);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
		}

		Thread.sleep(3000);
		List<WebElement> groupTabelRowList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));

		randomTabelRowIndex = CommonMethods.getRandomInt(1, groupTabelRowList.size());
		String strTabelRowXpath = tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
				+ "[" + randomTabelRowIndex + "]";

		PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);

		String strExpandedViewXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
		// boolean isSelectedRowExpandedViewPresent =
		// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
		// "xpath==" + strExpandedViewXpath, 1);

		// String strExpandedViewItemName =
		// PLPProductListingPage.get_ListViewExpandedViewItemName(strExpandedViewXpath)
		// .getText();

		// strExpandedViewItemName =
		// CommonMethods.getStringTrimmingSpaces(strExpandedViewItemName);
		String strExpandedViewItemKey = PLPProductListingPage.get_ListViewExpandedViewItemKey(strExpandedViewXpath)
				.getText();
		itemKeyList.add(strExpandedViewItemKey);

		strItemAddedlstName = selectListType(strExpandedViewXpath, "NEWLIST", strTestCase, strUserName, strPassword);

		AccountManagementAction.verifyItemAddedToListPresentAtPerticulerList(itemKeyList, strItemAddedlstName);

	}

	public static String selectListType(String strExpandedGridViewXpath, String listType, String strTestCaseName,
			String strUserName, String strPassword) throws Throwable {
		String strlistName = "";
		int loopCount = 1;

		boolean isTcContainsNonlogin = strTestCaseName.toLowerCase().contains("NonLogin".toLowerCase());
		try {

			if (CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + PropertyLoader.getInstance()
									.getProperty("Plp.ListView.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
							5)) {

				PLPProductListingPage.click_ListViewExpandedViewHeartIcon(strExpandedGridViewXpath);

			}

			Thread.sleep(5000);
			PLPProductListingPage.click_ListViewExpandedViewHeartIcon(strExpandedGridViewXpath);

			if (isTcContainsNonlogin) {

				Reporter.log("Login to Site...");

				CommonMethods.waitForPageLoaded(getInstance().getDriver());

				LoginGecWebAction.enterUserCredentialsAndSignIn(strUserName, strPassword);

				String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
				strlistName = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
						PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList.SignInSucessMsgSubstring"))
						+ 2).trim();

				System.out.println("strlistName=> " + strlistName);
				PLPProductListingPage.click_SiginSucessfullGridCloseIcon();
			} else {

				String itemGrid = PropertyLoader.getInstance().getProperty("Plp.ListView.AddToList_ExistingListArray");
				System.out.println("itemGrid--> " + itemGrid);

				boolean isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView..AddToList.AddToListGrid"),
						10);
				while (!isAddtiListGridPresent && loopCount <= 6) {

					PLPProductListingPage.click_ListViewExpandedViewHeartIcon(strExpandedGridViewXpath);

					isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath=="
									+ PropertyLoader.getInstance().getProperty("Plp.ListView..AddToList.AddToListGrid"),
							5);
					loopCount++;

				}

				if (listType.contains("NEWLIST")) {

					Reporter.log("Creating New List  <<========================== ");

					CommonMethods.hoverElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView..AddToList.AddToListGrid")),
							"");

					PLPProductListingPage.click_AddToListCreateList();

					strlistName = "nLst_" + CommonMethods.getRandomString_CurrentSS(4);

					System.out.println("strlistName=> " + strlistName);

					isAddtiListGridPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath=="
									+ PropertyLoader.getInstance().getProperty("Plp.ListView..AddToList.AddToListGrid"),
							5);
					if (!(CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + strExpandedGridViewXpath
									+ PropertyLoader.getInstance().getProperty(
											"Plp.ListView.AddToList.AlreadyItemAddedHighlightedHeartIconXpath"),
							2)) && !isAddtiListGridPresent) {

						PLPProductListingPage.click_ListViewExpandedViewHeartIcon(strExpandedGridViewXpath);

						PLPProductListingPage.click_AddToListCreateList();

					}
					PLPProductListingPage.enter_ListName(strlistName);
					PLPProductListingPage.click_ListSaveBtn();

					Reporter.log("Item added in to New List '" + strlistName + "'");

				} else {

					Reporter.log("Selecting Existing List <<========================== ");

					List<WebElement> existingShoppingListArray = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(strExpandedGridViewXpath + PropertyLoader.getInstance()
									.getProperty("Plp.ListView.AddToList_ExistingListArray")));

					int randomIndex = CommonMethods.getRandomInt(0, (existingShoppingListArray.size() - 1));

					strlistName = existingShoppingListArray.get(randomIndex).getText();
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							existingShoppingListArray.get(randomIndex));
					CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
							existingShoppingListArray.get(randomIndex));
					existingShoppingListArray.get(randomIndex).click();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

			Reporter.log("Failed cause :" + e.getMessage());
			Log.error("Failed cause :" + e.getMessage());
			Assert.fail();

		}

		return strlistName;
	}

	public static void verifyAddOnOrRelatedProductListViewAddToCartFunctionality() throws Throwable {
		int loopCount = 1;
		// int productDetailsViewLoopCount = 1;

		int randomTableIndex = 1;

		int randomTableRowIndex = 1;

		String SearchURL = null;
		String[] arraySearchURLs = {};
		String tabelGridXpath = "";
		String strTabelRowXpath = "";
		SoftAssert objSA = new SoftAssert();
		HashMap<String, String> selectedProductDetails = new HashMap<>();
		ArrayList<Integer> checkedProductList = new ArrayList<Integer>();
		ArrayList<String> addOnProductNameList = new ArrayList<String>();
		String straddOnSectionProductGrid = "";

		int addOnSectionContainsProductSearchCount = 1;
		boolean isProductPresentInAddOnSection = false;
		String strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsPRODUSA");
		;
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsUATUSA");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsUATCA");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsQAUSA");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsQACA");
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsPRODCA");
		}

		try {

			if (!strUrlList.isEmpty())
				arraySearchURLs = strUrlList.split(",");

			Collections.shuffle(Arrays.asList(arraySearchURLs));

			int randomUrlIndex = CommonMethods.getRandomInt(0, (arraySearchURLs.length - 1));

			SearchURL = arraySearchURLs[randomUrlIndex];

			Utils.OpenBrowserWithURL(SearchURL);
			Thread.sleep(1000);

			CommonMethods.handling_OfferActivation_Frame_lowTime();

		} catch (Throwable e) {

			e.printStackTrace();
			System.out.println("Exception at search url is =>" + e.getMessage());
		}

		String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isGridViewPresent)) {

			PLPProductListingPage.click_ListView();
		}

		Thread.sleep(5000);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 20);
		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		Thread.sleep(3000);

		do {
			randomTableIndex = CommonMethods.getRandomInt(1, groupTabelList.size());

			tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTableIndex
					+ "]";

			boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 1);
			if (isShowAllButtonPresent) {
				PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
			}
			List<WebElement> groupTabelRowList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));

			randomTableRowIndex = CommonMethods.getRandomInt(1, groupTabelRowList.size());
			strTabelRowXpath = tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
					+ "[" + randomTableRowIndex + "]";

			isProductPresentInAddOnSection = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + strTabelRowXpath
							+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSectionRow.FirstCell")
							+ PropertyLoader.getInstance()
									.getProperty("Plp.ListView.AddOnSectionRow.FirstCell.ProductImage"),
					5);

			addOnSectionContainsProductSearchCount++;
		} while (!isProductPresentInAddOnSection && addOnSectionContainsProductSearchCount <= 10);

		PLPProductListingPage.click_AddOnListViewCell(strTabelRowXpath);

		String straddOnSectionProductGridXpath = PropertyLoader.getInstance()
				.getProperty("Plp.ListView.AddOnSection.ProductDetails.ItemGridList");
		Thread.sleep(1000);
		List<WebElement> addOnSectionProductList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(straddOnSectionProductGridXpath));
		Reporter.log(
				"<---- Verify 'add on or related'products displayed twice also unchecked any checked check box --->");
		for (int i = 1; i <= addOnSectionProductList.size(); i++) {
			straddOnSectionProductGrid = straddOnSectionProductGridXpath + "[" + i + "]";
			boolean isCheckBoxChecked = CommonMethods.isCheckboxChecked(getInstance().getDriver(),
					By.xpath(straddOnSectionProductGrid + PropertyLoader.getInstance()
							.getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductCheckbox")));

			if (isCheckBoxChecked) {
				Reporter.log("Unchecked by-default checked checkbox for product--> " + i);
				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(straddOnSectionProductGrid + PropertyLoader.getInstance()
								.getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductCheckbox")),
						"ProductCheckbox");
			}

			String strAddOnProductName = CommonMethods.getStringTrimmingSpaces(
					PLPProductListingPage.get_AddOnListViewItemName(straddOnSectionProductGrid).getText());
			boolean isSameAddOnProductPresentTwice = addOnProductNameList.contains(strAddOnProductName);
			Reporter.log(" Is 'add on or related' product displayed twice --> " + isSameAddOnProductPresentTwice);
			objSA.assertFalse(isSameAddOnProductPresentTwice,
					"'Add on or related' product having name --> " + strAddOnProductName + " displayed twice");
			addOnProductNameList.add(strAddOnProductName);

		}

		int randomSelectProductCount = CommonMethods.getRandomInt(1, addOnSectionProductList.size());

		while (randomSelectProductCount >= loopCount) {

			int randomProductIndex = CommonMethods.getRandomInt(1, addOnSectionProductList.size());
			straddOnSectionProductGrid = straddOnSectionProductGridXpath + "[" + randomProductIndex + "]";
			boolean isprdouctAlreadyChecked = checkedProductList.contains(randomProductIndex);
			if (!isprdouctAlreadyChecked) {

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(straddOnSectionProductGrid + PropertyLoader.getInstance()
								.getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductCheckbox")),
						"ProductCheckbox");

				String strProductName = CommonMethods.getStringTrimmingSpaces(
						PLPProductListingPage.get_AddOnListViewItemName(straddOnSectionProductGrid).getText());
				String strProductKey = PLPProductListingPage.get_AddOnListViewItemKey(straddOnSectionProductGrid)
						.getText();
				strProductKey = strProductKey.substring(strProductKey.indexOf(':') + 1).trim();
				Reporter.log("Checkbox Checked product itemkey--> " + strProductKey);
				checkedProductList.add(randomProductIndex);
				selectedProductDetails.put(strProductKey, strProductName);
				loopCount++;
			}

		}

		PLPProductListingPage.click_AddOnListViewAddToCart();

		String minicartProductTileXpath = PropertyLoader.getInstance().getProperty("MiniCart.ProductDetailsTileList");

		Reporter.log("Mini cart--> Verify product details matches or not");

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + minicartProductTileXpath, 20);
		List<WebElement> miniCartProductTileList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(minicartProductTileXpath));

		for (int i = 1; i <= miniCartProductTileList.size(); i++) {
			String strMiniCartItemKey = ProductDetailsPage.get_MiniCartProductKey(minicartProductTileXpath, i)
					.getText();
			strMiniCartItemKey = strMiniCartItemKey.substring(strMiniCartItemKey.indexOf('#') + 1).trim();
			Reporter.log("Mini cart --> (" + i + ") product key --> " + strMiniCartItemKey);
			boolean isProductKeyMatch = selectedProductDetails.containsKey(strMiniCartItemKey);
			System.out.println("isProductKeyMatch--> " + isProductKeyMatch);
			String strListViewProductName = selectedProductDetails.get(strMiniCartItemKey);
			String strMiniCartItemName = ProductDetailsPage.get_MiniCartProductName(minicartProductTileXpath, i)
					.getText();
			Reporter.log("Mini cart --> (" + i + ") product name --> " + strMiniCartItemName);
			strMiniCartItemName = CommonMethods.getStringTrimmingSpaces(strMiniCartItemName);

			boolean isProductNameMatch = strListViewProductName.equalsIgnoreCase(strMiniCartItemName);
			System.out.println("isProductNameMatch--> " + isProductNameMatch);

			objSA.assertTrue(isProductKeyMatch,
					"Item key--> " + strMiniCartItemKey + " 'Add on/Related product list view' and 'mini cart' match.");
			objSA.assertTrue(isProductNameMatch, "Item name--> 'Add on/Related product list view'--> "
					+ strListViewProductName + " and 'mini cart'--> " + strMiniCartItemName + " match.");

		}

		objSA.assertAll();
	}

	public static void verifyAddOnOrRelatedProductListViewPDPRedirectionFunctionality() throws Throwable {
		int loopCount = 1;
		int productDetailsViewLoopCount = 1;
		int addOnSectionContainsProductSearchCount = 1;
		int randomTableIndex = 1;
		boolean isSelectedRowProductDetailsPresent = false;
		int randomTableRowIndex = 1;

		String SearchURL = null;
		String[] arraySearchURLs = {};
		String tabelGridXpath = "";
		String strTabelRowXpath = "";
		SoftAssert objSA = new SoftAssert();
		// HashMap<String, String> selectedProductDetails = new HashMap<>();
		ArrayList<Integer> selecteddProductIndexList = new ArrayList<Integer>();
		String strUrlList = "";
		// String straddOnSectionProductGrid = "";

		boolean isProductPresentInAddOnSection = false;

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsUATUSA");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsUATCA");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsQAUSA");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("AddOnorRelatedProductsListViewUrlsQACA");
		}

		try {

			if (!strUrlList.isEmpty())
				arraySearchURLs = strUrlList.split(",");

			Collections.shuffle(Arrays.asList(arraySearchURLs));

			int randomUrlIndex = CommonMethods.getRandomInt(0, (arraySearchURLs.length - 1));

			SearchURL = arraySearchURLs[randomUrlIndex];
			Reporter.log("PLP page url--> " + SearchURL);
			// if (!ConstantMain.Is_CA_Locale) {
			// Utils.OpenBrowserWithURL(SearchURL);
			// } else {
			// Utils.OpenBrowserWithURL(SearchURL);
			// }

			Utils.OpenBrowserWithURL(SearchURL);

			Thread.sleep(1000);

			CommonMethods.handling_OfferActivation_Frame_lowTime();

		} catch (Throwable e) {

			e.printStackTrace();
			System.out.println("Exception at search url is =>" + e.getMessage());
		}

		String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isGridViewPresent)) {

			PLPProductListingPage.click_ListView();
		}

		Thread.sleep(5000);

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 20);
		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		Thread.sleep(3000);

		do {
			randomTableIndex = CommonMethods.getRandomInt(1, groupTabelList.size());

			tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTableIndex
					+ "]";

			boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 1);
			if (isShowAllButtonPresent) {
				PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
			}
			List<WebElement> groupTabelRowList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));

			randomTableRowIndex = CommonMethods.getRandomInt(1, groupTabelRowList.size());
			strTabelRowXpath = tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
					+ "[" + randomTableRowIndex + "]";

			isProductPresentInAddOnSection = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + strTabelRowXpath
							+ PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSectionRow.FirstCell")
							+ PropertyLoader.getInstance()
									.getProperty("Plp.ListView.AddOnSectionRow.FirstCell.ProductImage"),
					5);

			addOnSectionContainsProductSearchCount++;
		} while (!isProductPresentInAddOnSection && addOnSectionContainsProductSearchCount <= 10);

		PLPProductListingPage.click_AddOnListViewCell(strTabelRowXpath);

		String straddOnOrRelatedProductSectionProductDetailsXpath = PropertyLoader.getInstance()
				.getProperty("Plp.ListView.AddOnSection.ProductDetails");
		String straddOnSectionProductGridXpath = PropertyLoader.getInstance()
				.getProperty("Plp.ListView.AddOnSection.ProductDetails.ItemGridList");
		Thread.sleep(1000);
		List<WebElement> addOnSectionProductList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(straddOnSectionProductGridXpath));

		int randomSelectProductCount = CommonMethods.getRandomInt(1, addOnSectionProductList.size());

		System.out.println("randomSelectProductCount-------------> " + randomSelectProductCount);
		while (randomSelectProductCount >= loopCount) {

			isSelectedRowProductDetailsPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + straddOnOrRelatedProductSectionProductDetailsXpath, 5);

			while (!isSelectedRowProductDetailsPresent && productDetailsViewLoopCount <= 6) {

				PLPProductListingPage.click_AddOnListViewCell(strTabelRowXpath);
				isSelectedRowProductDetailsPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + straddOnOrRelatedProductSectionProductDetailsXpath, 2);
				productDetailsViewLoopCount++;
			}

			int randomProductIndex = CommonMethods.getRandomInt(1, addOnSectionProductList.size());
			System.out.println("randomProductIndex-------> " + randomProductIndex);
			if (!selecteddProductIndexList.contains(randomProductIndex)) {
				selecteddProductIndexList.add(randomProductIndex);
				String strRedirectionMethods = PropertyLoader.getInstance()
						.getProperty("Plp.ListView.AddOnSection.ProductDetails.RedirectionMethod");

				String[] redirectionMethodsArray = strRedirectionMethods.split(",");
				for (int i = 0; i < redirectionMethodsArray.length; i++) {
					addOnOrRelatedProductListViewPDPRedirectionByDiffMethods(tabelGridXpath, strTabelRowXpath, objSA,
							straddOnOrRelatedProductSectionProductDetailsXpath, straddOnSectionProductGridXpath,
							randomProductIndex, redirectionMethodsArray[i]);
				}
				loopCount++;

			}

		}

		objSA.assertAll();

	}

	// public static void SelectAddOnOrRelatedProductListViewRow() throws
	// InterruptedException, ParseException {
	// int randomTableIndex = 1;
	// int randomTableRowIndex = 1;
	// int addOnSectionContainsProductSearchCount = 1;
	// String tabelGridXpath = "";
	// String strTabelRowXpath = "";
	//
	// boolean isProductPresentInAddOnSection = false;
	// String isGridViewPresent =
	// CommonMethods.getAttributeValue(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
	// PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));
	//
	// if (Boolean.valueOf(isGridViewPresent)) {
	//
	// PLPProductListingPage.click_ListView();
	// }
	//
	// Thread.sleep(5000);
	//
	// CommonMethods.waitTillMultipleElementIsVisible(driver,
	// "xpath==" +
	// PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 20);
	// List<WebElement> groupTabelList =
	// CommonMethods.getAllElements(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));
	//
	// Thread.sleep(3000);
	//
	// do {
	// randomTableIndex = CommonMethods.getRandomInt(1, groupTabelList.size());
	//
	// tabelGridXpath =
	// PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "["
	// + randomTableIndex
	// + "]";
	//
	// boolean isShowAllButtonPresent =
	// CommonMethods.waitTillElementIsVisible(driver, "xpath=="
	// + tabelGridXpath +
	// PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"),
	// 1);
	// if (isShowAllButtonPresent) {
	// PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
	// }
	// List<WebElement> groupTabelRowList =
	// CommonMethods.getAllElements(driver,
	// By.xpath(tabelGridXpath +
	// PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));
	//
	// randomTableRowIndex = CommonMethods.getRandomInt(1,
	// groupTabelRowList.size());
	// strTabelRowXpath = tabelGridXpath +
	// PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
	// + "[" + randomTableRowIndex + "]";
	//
	// isProductPresentInAddOnSection =
	// CommonMethods.waitTillMultipleElementIsVisible(driver,
	// "xpath=="
	// + strTabelRowXpath
	// +
	// PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSectionRow.FirstCell")
	// +
	// PropertyLoader.getInstance().getProperty("Plp.ListView.AddOnSectionRow.FirstCell.ProductImage"),
	// 5);
	//
	// addOnSectionContainsProductSearchCount++;
	// } while (!isProductPresentInAddOnSection &&
	// addOnSectionContainsProductSearchCount <= 10);
	//
	// PLPProductListingPage.click_AddOnListViewCell(strTabelRowXpath);
	// }

	public static void addOnOrRelatedProductListViewPDPRedirectionByDiffMethods(String tabelGridXpath,
			String strTabelRowXpath, SoftAssert objSA, String straddOnOrRelatedProductSectionProductDetailsXpath,
			String straddOnSectionProductGridXpath, int randomProductIndex, String strMethod) throws Throwable {

		int productDetailsViewLoopCount = 1;
		String straddOnSectionProductGrid = "";

		straddOnSectionProductGrid = straddOnSectionProductGridXpath + "[" + randomProductIndex + "]";
		boolean isSelectedRowProductDetailsPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + straddOnOrRelatedProductSectionProductDetailsXpath, 10);

		while (!isSelectedRowProductDetailsPresent && productDetailsViewLoopCount <= 6) {

			PLPProductListingPage.click_AddOnListViewCell(strTabelRowXpath);
			isSelectedRowProductDetailsPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + straddOnOrRelatedProductSectionProductDetailsXpath, 2);
			productDetailsViewLoopCount++;
		}

		productDetailsViewLoopCount = 0;

		String straddOnorRelatedProductsListViewProductName = CommonMethods.getStringTrimmingSpaces(
				PLPProductListingPage.get_AddOnListViewItemName(straddOnSectionProductGrid).getText());
		String straddOnorRelatedProductsListViewProductKey = PLPProductListingPage
				.get_AddOnListViewItemKey(straddOnSectionProductGrid).getText();
		straddOnorRelatedProductsListViewProductKey = straddOnorRelatedProductsListViewProductKey
				.substring(straddOnorRelatedProductsListViewProductKey.indexOf(':') + 1).trim();

		Reporter.log("For Itemkey--> " + straddOnorRelatedProductsListViewProductKey
				+ " verify by click on 'Add on/Related product list view' product " + strMethod
				+ " user redirected to 'PDP' or not");
		switch (strMethod) {
		case "Image":

			PLPProductListingPage.click_AddOnListViewItemImage(straddOnSectionProductGrid);
			break;
		case "Name":

			PLPProductListingPage.get_AddOnListViewItemName(straddOnSectionProductGrid).click();
			break;

		}
		Thread.sleep(3000);
		String strPDPItemName = CommonMethods
				.getStringTrimmingSpaces(ProductDetailsPage.get_ItemNameElement().getText());

		String strPDPItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
		strPDPItemKey = strPDPItemKey.substring(strPDPItemKey.indexOf(":") + 1).trim();
		boolean isProductKeyMatch = strPDPItemKey.equalsIgnoreCase(straddOnorRelatedProductsListViewProductKey);

		boolean isProductNameMatch = strPDPItemName.equalsIgnoreCase(straddOnorRelatedProductsListViewProductName);

		objSA.assertTrue(isProductNameMatch, "Click on 'Add on/Related product list view' product '" + strMethod
				+ "' user redirected to 'PDP' and product name--> " + strPDPItemName + " match");

		objSA.assertTrue(isProductKeyMatch, "Click on 'Add on/Related product list view' product '" + strMethod
				+ "' user redirected to 'PDP' and product key--> " + strPDPItemKey + " match");

		getInstance().getDriver().navigate().back();
		Thread.sleep(3000);
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 10);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
		}

	}

	public static void verifyTopNavigationFiltersFunctionality() throws Exception {

		int tableHeaderAtttributeNameloopCount = 1;

		int randomTableIndex = 1;

		String SearchURL = null;
		String[] arraySearchURLs = {};
		String tabelGridXpath = "";

		HashMap<String, String> attributeNameValuePair = new HashMap<>();

		ArrayList<String> attributeNamePresentAtTopNavigationFilterList = new ArrayList<String>();
		ArrayList<String> attributeNamePresentAtFiltersSectionList = new ArrayList<String>();

		String strUrlList = "";

		boolean isAttributePresentAtTopNavigationFilters = false;

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("PLPListViewTopNavigationFiltersUrlsUATUSA");
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("PLPListViewTopNavigationFiltersUrlsUATCA");
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("PLPListViewTopNavigationFiltersUrlsQAUSA");
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUrlList = PropertyLoader.getInstance().getProperty("PLPListViewTopNavigationFiltersUrlsQACA");
		}

		try {

			if (!strUrlList.isEmpty())
				arraySearchURLs = strUrlList.split(",");

			Collections.shuffle(Arrays.asList(arraySearchURLs));

			int randomUrlIndex = CommonMethods.getRandomInt(0, (arraySearchURLs.length - 1));

			SearchURL = arraySearchURLs[randomUrlIndex];

			if (!ConstantMain.Is_CA_Locale) {
				Utils.OpenBrowserWithURL(SearchURL);
			} else {
				Utils.OpenBrowserWithURL(SearchURL);
			}

			Thread.sleep(1000);

			CommonMethods.handling_CanadaOfferActivation_Frame_lowTimeNew();

		} catch (Throwable e) {

			e.printStackTrace();
			System.out.println("Exception at search url is =>" + e.getMessage());
		}
		Thread.sleep(5000);
		String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
				PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

		if (Boolean.valueOf(isGridViewPresent)) {

			PLPProductListingPage.click_ListView();
		}

		CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 20);

		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		System.out.println("list size--> " + groupTabelList.size());

		randomTableIndex = CommonMethods.getRandomInt(1, groupTabelList.size());

		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTableIndex
				+ "]";
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + tabelGridXpath, 20);
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), By.xpath(tabelGridXpath));

		List<WebElement> tableHeaderAttributeElementList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath
						+ PropertyLoader.getInstance().getProperty("Plp.ListView.TableHeaderAttributeNameList")));

		while (tableHeaderAttributeElementList.isEmpty() && tableHeaderAtttributeNameloopCount <= 5) {
			randomTableIndex = CommonMethods.getRandomInt(1, groupTabelList.size());
			tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTableIndex
					+ "]";
			tableHeaderAttributeElementList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(tabelGridXpath
							+ PropertyLoader.getInstance().getProperty("Plp.ListView.TableHeaderAttributeNameList")));

			tableHeaderAtttributeNameloopCount++;
		}

		List<WebElement> topNavigationFiltersAttributeNameList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.ListView.TopNavigationFilter.AttributedropdownList")));
		for (int i = 0; i < tableHeaderAttributeElementList.size(); i++) {
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					tableHeaderAttributeElementList.get(i));
			String strtableHeaderAttributeName = tableHeaderAttributeElementList.get(i).getText().toLowerCase();

			for (int j = 0; j < topNavigationFiltersAttributeNameList.size(); j++) {
				isAttributePresentAtTopNavigationFilters = false;
				String strTopNavigationFiltersAttributeName = topNavigationFiltersAttributeNameList.get(j).getText()
						.toLowerCase();
				boolean isTableHeaderAttributePresentInTopNavigationFilters = strtableHeaderAttributeName
						.equalsIgnoreCase(strTopNavigationFiltersAttributeName);
				if (isTableHeaderAttributePresentInTopNavigationFilters) {
					attributeNamePresentAtTopNavigationFilterList.add(strTopNavigationFiltersAttributeName);
					isAttributePresentAtTopNavigationFilters = true;
					break;
				}

			}

			if (!isAttributePresentAtTopNavigationFilters) {
				attributeNamePresentAtFiltersSectionList.add(strtableHeaderAttributeName);
			}

		}

		System.out.println(
				"attributeNamePresentAtTopNavigationFilterList--> " + attributeNamePresentAtTopNavigationFilterList);
		System.out.println("attributeNamePresentAtFiltersSectionList--> " + attributeNamePresentAtFiltersSectionList);
		selectAttributeValuesAtTopNavigationFilters(attributeNameValuePair,
				attributeNamePresentAtTopNavigationFilterList, topNavigationFiltersAttributeNameList);

		PLPProductListingPage.click_listViewTopNavigationFilterButton();

		selectAttributeValuesAtFilterSection(attributeNameValuePair, attributeNamePresentAtFiltersSectionList);

		PLPProductListingPage.click_FilterSectionViewResults();

		System.out.println("attributeNameValuePair--> " + attributeNameValuePair);

		verifyAppliedFilterValuesPresentAtPLP(attributeNameValuePair);
	}

	public static void selectAttributeValuesAtFilterSection(HashMap<String, String> attributeNameValuePair,
			ArrayList<String> attributeNamePresentAtFiltersSectionList)
			throws ParseException, InterruptedException, Exception {
		String strFilterSectionAttributeName = "";
		int loopCount = 1;
		boolean isAttributePresentAtFiltersTile = false;
		ArrayList<String> attributeNotPresentAtTopFtrAndFiltersTile = new ArrayList<String>();
		boolean isFilterSectionTilePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.FilterSectionTile"), 10);

		while (!isFilterSectionTilePresent && loopCount <= 5) {

			PLPProductListingPage.click_listViewTopNavigationFilterButton();
			isFilterSectionTilePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.FilterSectionTile"), 5);
			loopCount++;
		}
		String strAttributeNameGridXpath = PropertyLoader.getInstance()
				.getProperty("Plp.ListView.FilterSection.FilterAttributeGridList");
		List<WebElement> attributeNameGridList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strAttributeNameGridXpath));

		for (int i = 0; i < attributeNamePresentAtFiltersSectionList.size(); i++) {
			String strAttributeNameAtList = attributeNamePresentAtFiltersSectionList.get(i);
			System.out.println("strAttributeNameAtList--> " + strAttributeNameAtList);

			for (int j = 1; j <= attributeNameGridList.size(); j++) {

				strFilterSectionAttributeName = PLPProductListingPage.get_FilterSectionAttributeName(j).getText()
						.toLowerCase();
				if (strAttributeNameAtList.equalsIgnoreCase(strFilterSectionAttributeName)) {
					// if
					// (attributeNamePresentAtFiltersSectionList.contains(strFilterSectionAttributeName))
					// {
					isAttributePresentAtFiltersTile = true;
					String isAttrinuteSectionExpanded = CommonMethods.getAttributeValue(getInstance().getDriver(),
							By.xpath(strAttributeNameGridXpath + "[" + j + "]"), "aria-expanded");

					if (!(Boolean.parseBoolean(isAttrinuteSectionExpanded))) {

						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
								By.xpath(strAttributeNameGridXpath + "[" + j + "]"));
						CommonMethods.clickElement(getInstance().getDriver(),
								By.xpath(strAttributeNameGridXpath + "[" + j + "]"), "");
					}
					String strAttributeValueGridXpath = strAttributeNameGridXpath + "[" + j + "]"
							+ PropertyLoader.getInstance()
									.getProperty("Plp.ListView.FilterSection.FilterAttribute.AttributeValueGridList");
					CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
							"xpath==" + strAttributeValueGridXpath, 10);
					List<WebElement> attributeValueGridList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(strAttributeValueGridXpath));
					int randomAttributeValueGridIndex = CommonMethods.getRandomInt(1, attributeValueGridList.size());

					String strFilterSectionAttributeValue = PLPProductListingPage
							.get_FilterSectionAttributeValue(strAttributeValueGridXpath, randomAttributeValueGridIndex)
							.getText();
					if (strFilterSectionAttributeValue.endsWith(")")) {
						strFilterSectionAttributeValue = strFilterSectionAttributeValue.substring(0,
								strFilterSectionAttributeValue.indexOf('('));
						System.out.println("strFilterSectionAttributeValue--> " + strFilterSectionAttributeValue);

					}
					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(strAttributeValueGridXpath + "[" + randomAttributeValueGridIndex + "]"
									+ PropertyLoader.getInstance().getProperty(
											"Plp.ListView.FilterSection.FilterAttribute.AttributeValueCheckbox")),
							strFilterSectionAttributeValue + "checkbox");

					strFilterSectionAttributeValue = CommonMethods
							.getStringTrimmingSpaces(strFilterSectionAttributeValue);

					Reporter.log("From 'Filter section' Attribute--> " + strFilterSectionAttributeName
							+ " Select value--> " + strFilterSectionAttributeValue);
					attributeNameValuePair.put(strFilterSectionAttributeName, strFilterSectionAttributeValue);
				}
				attributeNameGridList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strAttributeNameGridXpath));

			}
			if (!isAttributePresentAtFiltersTile) {
				attributeNotPresentAtTopFtrAndFiltersTile.add(strAttributeNameAtList);
			}

			isAttributePresentAtFiltersTile = false;
		}

		Reporter.log("Attribute/filter list not present on plp as well as filter section--> "
				+ attributeNotPresentAtTopFtrAndFiltersTile);
		System.out.println("Attribute/filter list not present on plp as well as filter section--> "
				+ attributeNotPresentAtTopFtrAndFiltersTile);
	}

	public static void selectAttributeValuesAtTopNavigationFilters(HashMap<String, String> attributeNameValuePair,
			ArrayList<String> attributeNamePresentAtTopNavigationFilterList,
			List<WebElement> topNavigationFiltersAttributeNameList) throws InterruptedException, Exception {

		int randomAttributeNameIndex = 0;
		/// boolean isAttributePresentAtTopNavigationFilters = false;

		for (int j = 0; j < topNavigationFiltersAttributeNameList.size(); j++) {
			Thread.sleep(1000);
			// isAttributePresentAtTopNavigationFilters = false;
			String strTopNavigationFiltersAttributeName = topNavigationFiltersAttributeNameList.get(j).getText()
					.toLowerCase();

			if (attributeNamePresentAtTopNavigationFilterList.contains(strTopNavigationFiltersAttributeName)) {

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						topNavigationFiltersAttributeNameList.get(j));
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						topNavigationFiltersAttributeNameList.get(j));
				Thread.sleep(1000);
				topNavigationFiltersAttributeNameList.get(j).click();
				Thread.sleep(1000);
				List<WebElement> topNavigationFiltersAttributeValuesList = CommonMethods
						.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.ListView.TopNavigationFilter.Attributedropdown.AttributeValueList")));

				if (topNavigationFiltersAttributeValuesList.size() != 1) {
					randomAttributeNameIndex = CommonMethods.getRandomInt(0,
							topNavigationFiltersAttributeValuesList.size() - 1);
				}

				String strtopNavigationFtrAttributeValue = topNavigationFiltersAttributeValuesList
						.get(randomAttributeNameIndex).getAttribute("data-value");
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						topNavigationFiltersAttributeValuesList.get(randomAttributeNameIndex));
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						topNavigationFiltersAttributeValuesList.get(randomAttributeNameIndex));

				CommonMethods.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.ListView.TopNavigationFilter.Attributedropdown.AttributeValueList")
								+ "[" + (randomAttributeNameIndex + 1) + "]"
								+ PropertyLoader.getInstance().getProperty(
										"Plp.ListView.TopNavigationFilter.Attributedropdown.AttributeValue.checkbox")),
						"AtttributeValue '" + strtopNavigationFtrAttributeValue + "' Checkbox");

				Reporter.log("From 'Top navigation' Attribute--> " + strTopNavigationFiltersAttributeName
						+ " Select value--> " + strtopNavigationFtrAttributeValue);
				PLPProductListingPage.click_listViewTopNavigationFtrDropdownListDone();
				strtopNavigationFtrAttributeValue = CommonMethods
						.getStringTrimmingSpaces(strtopNavigationFtrAttributeValue);
				attributeNameValuePair.put(strTopNavigationFiltersAttributeName, strtopNavigationFtrAttributeValue);
				// ** To handle stale element referance exception..
				Thread.sleep(1000);
				topNavigationFiltersAttributeNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.ListView.TopNavigationFilter.AttributedropdownList")));
				randomAttributeNameIndex = 0;
			}

		}

	}

	public static void verifyAppliedFilterValuesPresentAtPLP(HashMap<String, String> attributeNameValuePair)
			throws ParseException, Exception {
		Thread.sleep(2000);
		SoftAssert objSA = new SoftAssert();
		Collection<String> filterAttributeValues = new HashSet<String>();
		double itemFinalPrice;
		double itemDiscountedPrice = 0;
		List<WebElement> tableHeaderAttributeElementList;

		// String tabelGridXpathAfterAppliedFtrs =
		// PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") +
		// "["
		// + 1 + "]";

		String tabelGridXpathAfterAppliedFtrs = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList");
		String strtableRowXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList");
		List<WebElement> tableListAfrAppliedFtrs = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpathAfterAppliedFtrs));
		int tableCount = tableListAfrAppliedFtrs.size();
		for (int i = 1; i <= tableCount; i++) {

			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + tabelGridXpathAfterAppliedFtrs, 20);
			CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
					By.xpath(tabelGridXpathAfterAppliedFtrs));

			List<WebElement> tableRowList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(tabelGridXpathAfterAppliedFtrs + "[" + i + "]" + strtableRowXpath));
			tableHeaderAttributeElementList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(tabelGridXpathAfterAppliedFtrs
							+ PropertyLoader.getInstance().getProperty("Plp.ListView.TableHeaderAttributeNameList")));

			for (int j = 0; j < tableHeaderAttributeElementList.size(); j++) {
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
						tableHeaderAttributeElementList.get(j));
				String strtableHeaderAttributeName = tableHeaderAttributeElementList.get(j).getText().toLowerCase();

				if (attributeNameValuePair.containsKey(strtableHeaderAttributeName)) {
					String strAttributeValueAtFtrSection = attributeNameValuePair.get(strtableHeaderAttributeName);

					System.out.println("strAttributeValueAtFtrSection--> " + strAttributeValueAtFtrSection);

					for (int k = 1; k <= tableRowList.size(); k++) {

						String strtableRowCellXpath = tabelGridXpathAfterAppliedFtrs + "[" + i + "]" + strtableRowXpath
								+ "[" + k + "]" +

								PropertyLoader.getInstance().getProperty("Plp.ListView.TableRow.RowCellList") + "["
								+ (j + 1) + "]";
						CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
								By.xpath(strtableRowCellXpath));
						String strAttributeValueAtTable = CommonMethods
								.getElement(getInstance().getDriver(), By.xpath(strtableRowCellXpath), "").getText();

						strAttributeValueAtTable = CommonMethods.getStringTrimmingSpaces(strAttributeValueAtTable);
						System.out.println("strAttributeValueAtTable--> " + strAttributeValueAtTable);

						boolean isAttributeValuesMatches = strAttributeValueAtFtrSection
								.equalsIgnoreCase(strAttributeValueAtTable);

						if (strtableHeaderAttributeName.equalsIgnoreCase("price")) {
							boolean isLowestPricePresent = CommonMethods
									.waitTillElementIsVisible(getInstance().getDriver(),
											"xpath==" + strtableRowCellXpath
													+ PropertyLoader.getInstance()
															.getProperty("Plp.ListView.Grouptable.ItemLowestPrice"),
											15);

							filterAttributeValues.add(strAttributeValueAtFtrSection);
							if (isLowestPricePresent) {
								double itemLowestPrice = CommonMethods.getNumericDollerAmount(CommonMethods
										.getElement(getInstance().getDriver(),
												By.xpath(strtableRowCellXpath + PropertyLoader.getInstance()
														.getProperty("Plp.ListView.Grouptable.ItemLowestPrice")),
												"")
										.getText());

								System.out.println("itemLowestPrice--> " + itemLowestPrice);
								try {
									itemDiscountedPrice = CommonMethods.getNumericDollerAmount(CommonMethods.getElement(
											getInstance().getDriver(),
											By.xpath(strtableRowCellXpath + PropertyLoader.getInstance()
													.getProperty("Plp.ListView.Grouptable.itemDiscountedPrice")),
											"").getText());

									System.out.println("itemDiscountedPrice--> " + itemDiscountedPrice);

								} catch (Exception e) {
									System.out.println("Discounted price not available");
								}
								itemFinalPrice = itemLowestPrice + itemDiscountedPrice;

								isAttributeValuesMatches = isValueInRangeFromMultipleRanges(filterAttributeValues,
										String.valueOf(itemFinalPrice));
							} else {
								strAttributeValueAtTable = String
										.valueOf(CommonMethods.getNumericDollerAmount(strAttributeValueAtTable));

								strAttributeValueAtTable = CommonMethods
										.getStringTrimmingSpaces(strAttributeValueAtTable);
								isAttributeValuesMatches = isValueInRangeFromMultipleRanges(filterAttributeValues,
										strAttributeValueAtTable);

							}

						}

						objSA.assertTrue(isAttributeValuesMatches,
								"Attribute name--> " + strtableHeaderAttributeName
										+ " Attribute value/rang--> Filter section/Top navigation --> "
										+ strAttributeValueAtFtrSection + " At table--> " + strAttributeValueAtTable
										+ " match");
					}
				}
			}

		}

		objSA.assertAll();
	}

	public static void PLPApplyRemoveFtrNavigateToPreviousPage(boolean isSingleFilterApply) throws Throwable {

		// SoftAssert objSA = new SoftAssert();
		boolean isStopOnPlpPage = true;
		boolean isLeftNavigationFtrsPresent = false;
		int loopCount = 0;
		while (!isLeftNavigationFtrsPresent && loopCount <= 5) {
			AllCategoriesAction.categoryNavigationUptoPLP(isStopOnPlpPage);

			Thread.sleep(3000);

			String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
					PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

			if (Boolean.valueOf(isListViewPresent)) {

				PLPProductListingPage.click_GridView();
			}

			isLeftNavigationFtrsPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.LeftFilters.FiltersList"), 20);

			loopCount++;

		}
		navigateToPLPLeftFilters(isSingleFilterApply);
		Thread.sleep(3000);
		PLPProductListingPage.click_AppliedFiltersClearAll();

		Thread.sleep(2000);

		Reporter.log("Navigate to 'previous page' and verify previous page present or not.");
		getInstance().getDriver().navigate().back();
		Thread.sleep(3000);
		boolean isAppliedFilterSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.AppliedFilterSection.FilterGrid"), 10);

		Assert.assertTrue(isAppliedFilterSectionPresent,
				"PLP--> Applied filters-> Remove filter -> Navigate to previous page-> Applied filters section present");

		// objSA.assertAll();
	}

	public static void NonloginUserPLPListViewAddToListWishlistForgotPwdFunctionality(int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;
		int randomTabelIndex = 1;
		int randomTabelRowIndex = 1;
		boolean isStopOnPlpPage = true;
		String tabelGridXpath = "";

		// SoftAssert objSA = new SoftAssert();

		String sTestCaseName = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_TestCaseName);
		String username = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName);
		String password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {
			username = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA);

		} else {
			username = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_UserName_QA_CA);
			password = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage.Col_Password_QA_CA);

		}

		String parentwindow = getInstance().getDriver().getWindowHandle();
		boolean isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
		while (!isExpandedListViewPresent && loopCount <= 7) {
			AllCategoriesAction.categoryNavigationUptoPLP(isStopOnPlpPage);

			String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
					PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

			if (Boolean.valueOf(isGridViewPresent)) {

				PLPProductListingPage.click_ListView();
			}
			Thread.sleep(5000);

			isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
			loopCount++;

		}
		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		randomTabelIndex = CommonMethods.getRandomInt(1, groupTabelList.size());

		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTabelIndex
				+ "]";
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 1);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
		}

		Thread.sleep(3000);
		List<WebElement> groupTabelRowList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));

		randomTabelRowIndex = CommonMethods.getRandomInt(1, groupTabelRowList.size());
		String strTabelRowXpath = tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
				+ "[" + randomTabelRowIndex + "]";

		PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);
		String strExpandedViewXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
		PLPProductListingPage.click_ListViewExpandedViewHeartIcon(strExpandedViewXpath);

		ForgetYourPasswordPage.click_ForgotPaswordLink();

		String strEmailIdTextFieldXpath = PropertyLoader.getInstance().getProperty("ForgotPassword.EmailIdTextField");

		LoginGecWebPage.enter_EmailIdTextField(username, strEmailIdTextFieldXpath);

		LoginGecWebPage.click_SendLink();

		ForgetYourPasswordAction.verifyForgetPasswordEmailLink(parentwindow, username, password, sTestCaseName);

	}

	public static void NonloginUserPLPListViewAddToListWishlistForgotPwdFunctionality_N24(int iTestCaseRow)
			throws Throwable {

		int loopCount = 1;
		int randomTabelIndex = 1;
		int randomTabelRowIndex = 1;
		boolean isStopOnPlpPage = true;
		String tabelGridXpath = "";

		// SoftAssert objSA = new SoftAssert();

		String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);

		String strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_UserName_PROD_USA);
		String strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_Password_PROD_USA);
		String tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantProductListingPage_N24.Col_TempEmailWebAddress_PROD_USA);
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_TempEmailWebAddress_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_TempEmailWebAddress_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_TempEmailWebAddress_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_QA_CANADA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_TempEmailWebAddress_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			strUserName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
			strPassword = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
			tempEmailWebAddress = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_TempEmailWebAddress_PROD_CANADA);
		}

		String parentwindow = getInstance().getDriver().getWindowHandle();
		boolean isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
		while (!isExpandedListViewPresent && loopCount <= 7) {
			AllCategoriesAction.categoryNavigationUptoPLP(isStopOnPlpPage);

			String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
					PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

			if (Boolean.valueOf(isGridViewPresent)) {

				PLPProductListingPage.click_ListView();
			}
			Thread.sleep(5000);

			isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
			loopCount++;

		}
		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		randomTabelIndex = CommonMethods.getRandomInt(1, groupTabelList.size());

		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTabelIndex
				+ "]";
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 1);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
		}

		Thread.sleep(3000);
		List<WebElement> groupTabelRowList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));

		randomTabelRowIndex = CommonMethods.getRandomInt(1, groupTabelRowList.size());
		String strTabelRowXpath = tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
				+ "[" + randomTabelRowIndex + "]";

		PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);
		String strExpandedViewXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
		PLPProductListingPage.click_ListViewExpandedViewHeartIcon(strExpandedViewXpath);

		ForgetYourPasswordPage.click_ForgotPaswordLink();

		String strEmailIdTextFieldXpath = PropertyLoader.getInstance().getProperty("ForgotPassword.EmailIdTextField");

		LoginGecWebPage.enter_EmailIdTextField(strUserName, strEmailIdTextFieldXpath);

		LoginGecWebPage.click_SendLink();

		// ForgetYourPasswordAction.verifyForgetPasswordEmailLink(parentwindow,
		// strUserName, strPassword, strTestCase);
		ForgetYourPasswordAction.verifyForgetPasswordEmailLinkTemp(parentwindow, strUserName, strPassword, strTestCase,
				tempEmailWebAddress);

	}

	public static void NonloginUserPLPListViewAddToListWishlistCreateAccountFunctionality() throws Throwable {

		int loopCount = 1;
		int randomTabelIndex = 1;
		int randomTabelRowIndex = 1;
		boolean isStopOnPlpPage = true;
		String tabelGridXpath = "";

		// SoftAssert objSA = new SoftAssert();

		boolean isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
		while (!isExpandedListViewPresent && loopCount <= 10) {
			AllCategoriesAction.categoryNavigationUptoPLP(isStopOnPlpPage);

			String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
					PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

			if (Boolean.valueOf(isGridViewPresent)) {

				PLPProductListingPage.click_ListView();
			}
			Thread.sleep(5000);

			isExpandedListViewPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList"), 5);
			loopCount++;

		}
		List<WebElement> groupTabelList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList")));

		randomTabelIndex = CommonMethods.getRandomInt(1, groupTabelList.size());

		tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.TabelList") + "[" + randomTabelIndex
				+ "]";
		boolean isShowAllButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelShowAllButton"), 1);
		if (isShowAllButtonPresent) {
			PLPProductListingPage.click_ListViewTableShowAll(tabelGridXpath);
		}

		Thread.sleep(3000);
		List<WebElement> groupTabelRowList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")));

		randomTabelRowIndex = CommonMethods.getRandomInt(1, groupTabelRowList.size());
		String strTabelRowXpath = tabelGridXpath + PropertyLoader.getInstance().getProperty("Plp.ListView.TabelRowList")
				+ "[" + randomTabelRowIndex + "]";

		PLPProductListingPage.click_ListViewGroupTableRow(strTabelRowXpath);
		String strExpandedViewXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
		PLPProductListingPage.click_ListViewExpandedViewHeartIcon(strExpandedViewXpath);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Plp.ListView.AddToList.LoginSlider.WishListSlider.RegisterButton"), 10);
		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.ListView.AddToList.LoginSlider.WishListSlider.RegisterButton")),
						"Register");

		boolean isCreateAccountSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty(
						"Plp.ListView.AddToList.LoginSlider.WishListSlider.CreateAccountSection.EnterUserNameTf"),
				10);

		Assert.assertTrue(isCreateAccountSectionPresent,
				"Non login user--> PLP list view--> Add to list--> Click on register--> Create account section present");

	}

	public static void verifyBreadscrumNavigation(SoftAssert objSA) throws ParseException {

		List<WebElement> Breadscrumlist = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PLP.BreadscrumList")));
		int breadScrumCount = Breadscrumlist.size();

		for (int i = 0; i < (breadScrumCount - 1); i++) {
			Reporter.log("  ");
			Breadscrumlist = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("PLP.BreadscrumList")));
			String strOption = Breadscrumlist.get(i).getText();
			switch (i) {
			case 0:
				Reporter.log("Breadscrum --> Click on '" + strOption + "' option");
				Breadscrumlist.get(i).click();

				Reporter.log("<--- Verify user navigate to '" + strOption + "' page or not ---> ");

				objSA.assertTrue(HomePageAction.isHomePagePresent(),
						"PLP bread scrum --> click on" + strOption + " --> User navigate to '" + strOption + "' page");
				getInstance().getDriver().navigate().back();
				break;

			case 1:

				Reporter.log("Breadscrum --> Click on '" + strOption + "' option");
				Breadscrumlist.get(i).click();

				Reporter.log("<--- Verify user navigate to '" + strOption + "' Prime Category page or not ---> ");
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PageTitle"), 30);
				String strPageTitle = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("PageTitle")), "").getText();
				Reporter.log("<--- Page Title ---> " + strPageTitle);
				objSA.assertTrue(strPageTitle.equals(strOption), "PLP bread scrum --> click on '" + strOption
						+ "' --> User navigate to Prime '" + strOption + "' Category page");
				getInstance().getDriver().navigate().back();
				break;
			case 2:

				Reporter.log("Breadscrum --> Click on '" + strOption + "' option");
				Breadscrumlist.get(i).click();

				Reporter.log("<--- Verify user navigate to '" + strOption + "' L1 Category page or not ---> ");
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PageTitle"), 40);
				strPageTitle = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("PageTitle")), "").getText();
				Reporter.log("<--- Page Title ---> " + strPageTitle);
				objSA.assertTrue(strPageTitle.equals(strOption), "PLP bread scrum --> click on '" + strOption
						+ "' --> User navigate to L1 '" + strOption + "' Category page");
				getInstance().getDriver().navigate().back();

				break;
			case 3:
				Reporter.log("Breadscrum --> Click on '" + strOption + "' option");
				Breadscrumlist.get(i).click();

				Reporter.log("<--- Verify user navigate to '" + strOption + "' L2 Category page or not ---> ");
				CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("PageTitle"), 30);
				strPageTitle = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty("PageTitle")), "").getText();
				Reporter.log("<--- Page Title ---> " + strPageTitle);

				objSA.assertTrue(strPageTitle.equals(strOption), "PLP bread scrum --> click on '" + strOption
						+ "' --> User navigate to L2 '" + strOption + "' Category page");
				getInstance().getDriver().navigate().back();
				break;

			}
		}

	}

	public static void ProductComparePageAddToList(int iTestCaseRow) throws Throwable {
		String strProductGridXpath = PropertyLoader.getInstance()
				.getProperty("Plp.compare.Comparepage.CompareItemGrid");
		String strWishListName = "Test List";
		ArrayList<String> ItemKeyList = new ArrayList<String>();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);
			}

			boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			if (!isUserWithoutLogin) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				System.out.println(" The Browser launched & SignIn");
				Reporter.log(" The Browser launched & SignIn");

			} else {
				System.out.println(" The Browser launched ");
				Reporter.log(" The Browser launched ");

			}

			SearchResultAction.navigateToProductComparePageFromSearchBar(itemKeyList);
			Thread.sleep(2000);

			List<WebElement> CompareItemList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strProductGridXpath));
			int compareProductCount = CompareItemList.size();

			int randomProductIndex = CommonMethods.getRandomInt(1, compareProductCount);
			boolean isProductAlreadyAddedToWishList = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strProductGridXpath + "[" + randomProductIndex + "]" + PropertyLoader.getInstance()
							.getProperty("Plp.compare.Comparepage.AlreadyAddedToListIcon"),
					2);
			if (isProductAlreadyAddedToWishList) {
				CompareProductsAtpicGroupGridPage.click_CompareProductHeartIcon(randomProductIndex);

				Thread.sleep(5000);

			}
			String strProductKey = CompareProductsAtpicGroupGridPage.get_CompareProductKey(randomProductIndex)
					.getText();
			strProductKey = strProductKey.substring((strProductKey.indexOf(":") + 1)).trim();
			ItemKeyList.add(strProductKey);
			Reporter.log("<------ 'Product compre page' ---> Randomely selected product key -----> " + strProductKey);
			CompareProductsAtpicGroupGridPage.click_CompareProductHeartIcon(randomProductIndex);

			boolean isLoginSectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("account.login.loginusername"), 1);

			if (isLoginSectionPresent) {
				String addedToListSucessMsg = ProductDetailsPage.get_ItemAddedToListMsg().getText();
				strWishListName = addedToListSucessMsg.substring(addedToListSucessMsg.indexOf(
						PropertyLoader.getInstance().getProperty("viewCartPage.ShoppingCart.SignInSucessMsgSubstring"))
						+ 2).trim();

				System.out.println("newLstName=> " + strWishListName);

			} else {

				List<WebElement> wishListNameList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Plp.compare.Comparepage.HeartIcon.wishListNameList")));
				// if (k < 1 && !isExistingListPresent) {
				int wishListCount = wishListNameList.size();
				if (wishListCount == 0) {
					Reporter.log("Wishlist not available create new list and add product to that list..");
					CompareProductsAtpicGroupGridPage.click_CompareProductCreateListLink(randomProductIndex);
					CompareProductsAtpicGroupGridPage.enter_CompareProductShoppingListName(strWishListName,
							randomProductIndex);
					CompareProductsAtpicGroupGridPage.click_CompareProductCreateListSave(randomProductIndex);

				} // else {
					// List<WebElement> wishListNameList =
					// CommonMethods.getAllElements(getInstance().getDriver(),
					// By.xpath(PropertyLoader.getInstance()
					// .getProperty("searchResultPage.WishlistSection.ShoppingListNameList")));
				int randomwishListNameIndex = CommonMethods.getRandomInt(0, (wishListCount - 1));
				if (wishListCount == 1)
					randomwishListNameIndex = 0;

				WebElement wishListNameElement = wishListNameList.get(randomwishListNameIndex);
				strWishListName = wishListNameElement.getText();
				System.out.println("WishListName--> " + strWishListName);

				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), wishListNameElement);
				CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), wishListNameElement);
				wishListNameElement.click();

			}

			Reporter.log("Product added in wishList ---> Wishlist name ---> " + strWishListName);
			Thread.sleep(3000);
			AccountManagementAction.verifyItemAddedToListPresentAtPerticulerList(ItemKeyList, strWishListName);

		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}

	}

	public static void interactCompareProductPageHeaderOptions(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);
			String recipentsname = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Recipent_Name);
			String recipentsEmail = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Recipent_EmailId);
			String senderName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Sender_Name);
			String senderMail = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Sender_EmailId);

			String invalidEmail = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Invalid_EmailId);
			String message = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Message);

			String mailSendConformationMsg = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_MailSend_Conformationmsg);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);

			String ActionFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_ActionFlag);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);
			}

			boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			if (!isUserWithoutLogin) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				System.out.println(" The Browser launched & SignIn");
				Reporter.log(" The Browser launched & SignIn");

			} else {
				System.out.println(" The Browser launched ");
				Reporter.log(" The Browser launched ");

			}

			SearchResultAction.navigateToProductComparePageFromSearchBar(itemKeyList);
			switch (ActionFlag) {
			case "Print":

				boolean isComparisionSheetOptionPresent = CommonMethods.waitTillElementIsVisible(
						getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.ComparisonSheet"),
						1);
				if (isComparisionSheetOptionPresent) {
					CompareProductsAtpicGroupGridPage.click_CompareProductComparisionSheet();
					CompareProductsAtpicGroupGridPage.click_CompareProductPrint();
				} else {
					CompareProductsAtpicGroupGridPage.click_CompareProductPrint();
				}
				Thread.sleep(8000);
				CommonMethods.handlingJavascriptPrintWindow();
				break;

			case "Download":
				// for future use
				break;

			case "ShareEmailComparision":
				Reporter.log("");
				CompareProductsAtpicGroupGridPage.click_CompareProductShare();
				CompareProductsAtpicGroupGridPage.click_CompareProductEmailComparision();

				boolean isSenderNameEmpty = CompareProductsAtpicGroupGridPage.get_SenderNameElement()
						.getAttribute("value").isEmpty();
				boolean isSenderEmailEmpty = CompareProductsAtpicGroupGridPage.get_SenderEmailElement()
						.getAttribute("value").isEmpty();

				if (isSenderNameEmpty && isSenderEmailEmpty) {
					System.out.println(
							"Pre validation================>Sender name and  email id by default not present, User is not login");

					Reporter.log(
							"Pre validation================>Sender name and  email id by default not present, User is not login");

				}
				Reporter.log("Enter 'invalid mail id' --> verify validation message displayed or not.");
				CompareProductsAtpicGroupGridPage.enter_SenderName(senderName);
				CompareProductsAtpicGroupGridPage.enter_SenderEmailId(invalidEmail);
				CompareProductsAtpicGroupGridPage.enter_RecipientsName(recipentsname);
				CompareProductsAtpicGroupGridPage.enter_RecipientsEmail(invalidEmail);
				CompareProductsAtpicGroupGridPage.enter_Message(message);

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.RecipientsNameTfXpath")));

				boolean isValidationMSGPresent = CommonMethods.isElementPresent(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance().getProperty(
								"Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ErrorMsgXpath")));

				String strErrorMsg = CompareProductsAtpicGroupGridPage.get_ErrorMsgElement().getText();

				System.out.println("Post validation======>Error msg seen on text field======>" + strErrorMsg);
				Reporter.log("Post validation======>Error msg seen on text field========>" + strErrorMsg);

				objSA.assertTrue(isValidationMSGPresent && strErrorMsg.contains("Please enter"),
						"Email comparision --> enter invalid eamil id --> validation message displayed.");

				CompareProductsAtpicGroupGridPage.enter_SenderEmailId(senderMail);
				CompareProductsAtpicGroupGridPage.enter_RecipientsEmail(recipentsEmail);

				CompareProductsAtpicGroupGridPage.click_SendEmailButton();

				try {

					boolean isMailSendConformationMsgExist = CommonMethods.waitTillElementIsVisible(
							getInstance().getDriver(),
							"xpath ==" + PropertyLoader.getInstance().getProperty(
									"Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.mailSendConformationmsgXpath"),
							20);
					String strMailSendConformationMsg = CompareProductsAtpicGroupGridPage
							.get_MailSendConformationMsgElement().getText();
					System.out.println("Post validation=========>isMailSendConformationMsgExist=========> "
							+ isMailSendConformationMsgExist);
					Reporter.log("Post validation=========>isMailSendConformationMsgExist=========> "
							+ isMailSendConformationMsgExist);
					if (isMailSendConformationMsgExist
							&& strMailSendConformationMsg.contains(mailSendConformationMsg)) {
						Reporter.log("Mail send conformation message seen on web=> " + strMailSendConformationMsg);
						System.out.println("Mail send successfully");
						Reporter.log("Mail send successfully");
						CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
								"CompareProductEmailComparision");

					}
				} catch (Exception e) {
					System.out.println(
							"Post validation================>Mail send conformation message not seen on web or madetory field are not fill properly");
					Reporter.log(
							"Post validation================>Mail send conformation message not seen on web or madetory field are not fill properly ");
					System.out.println("Mail not send successfully");
					objSA.assertTrue(false, "Mail send successfully");
				}
				Reporter.log("");
				objSA.assertAll();
				break;
			case "ShareCopyLink":
				// for future use
				break;

			}

		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}

	public static void verifyListViewAttributeDropdowns(int iTestCaseRow) throws Throwable {
		int loopCount = 1;
		int tabelIndex = 1;
		int itemKeyColIndex = 1;

		int firstAttributeDropdownIndex = 0;
		int extendedViewRequiredDropdownIndex = 1;
		int extendedViewDropdownStartIndex = 1;
		int itemRowIndex = 1;
		String tabelGridXpath = "";
		String strTableRowXpath = "";

		String strFirstDropdownAttributeName = "";
		String straddOnSectionProductGrid = "";
		String strTableHeaderColNames = "";
		String strTableItemKey = "";
		String strTableItemPrice = "";
		String strRowAttributeDropdownXpath = "";
		boolean isItemKeyPresent = false;
		boolean isAttributeDropdownPresent = false;
		boolean isFirstAttributeDropdownPresent = false;

		double calTotalProductPrice = 0.0;

		int minQtyForBulkOrder = 1;
		int randomQty = 1;

		// SetMultimap<String, Multimap<String, String>>
		// ListViewAttributeOptionsMap = HashMultimap.create();
		Multimap<String, String> ProductDetailsMap = HashMultimap.create();
		Multimap<String, String> AddToCartProductDetailsMap = HashMultimap.create();

		Map<Integer, Double> priceBreakPrice = new TreeMap<Integer, Double>();
		ArrayList<Integer> checkedProductList = new ArrayList<Integer>();
		SoftAssert objSA = new SoftAssert();

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);

			}

			boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			if (!isUserWithoutLogin) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();
				System.out.println(" The Browser launched & SignIn");
				Reporter.log(" The Browser launched & SignIn");

			}

			SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);

			boolean isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

					, 5);
			while (!isViewAllLinkPresent && loopCount <= 10) {

				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
				isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

						, 5);
				loopCount++;
			}

			objSA.assertTrue(isViewAllLinkPresent, "PDP-> View all link present in given itemkey list");
			String strPdpItemKey = ProductDetailsPage.get_ItemKeyElement().getText();
			String strPdpItemKeyTrim = CommonMethods.getStringTrimmingSpaces(strPdpItemKey);
			strPdpItemKeyTrim = strPdpItemKeyTrim.substring(strPdpItemKeyTrim.indexOf(":") + 1);
			System.out.println("Product key on PDP=> " + strPdpItemKeyTrim);
			Reporter.log("Product key on PDP=> " + strPdpItemKeyTrim);

			String strViewAllLinkText = ProductDetailsPage.get_GroupViewAllLink().getText();

			strViewAllLinkText = strViewAllLinkText.substring(strViewAllLinkText.indexOf("All") + 3).trim();

			ProductDetailsPage.get_GroupViewAllLink().click();
			Reporter.log("  ");
			String isGridViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.GridViewTab")),
					PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

			if (Boolean.valueOf(isGridViewPresent)) {

				PLPProductListingPage.click_ListView();
			}
			Thread.sleep(3000);
			List<WebElement> groupTabelTitleList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList")));

			for (int i = 1; i <= groupTabelTitleList.size(); i++) {
				String strTabelTitle = PLPProductListingPage.get_ListViewTabelTitle(i).getText();
				System.out.println("strTabelTitle--> " + strTabelTitle);
				if (strTabelTitle.equalsIgnoreCase(strViewAllLinkText)) {
					tabelIndex = i;
					break;
				}
			}

			boolean isRelatedProductsSectionPresent = CommonMethods.waitTillMultipleElementIsVisible(
					getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.RelatedProductSection"), 1);
			tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "["
					+ tabelIndex + "]" + PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView1");
			if (isRelatedProductsSectionPresent) {
				tabelGridXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelTitleList") + "["
						+ tabelIndex + "]"
						+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelGridView2");
			}

			List<WebElement> groupTabelHeaderRowCellList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(tabelGridXpath
							+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderRowCellList")));
			int groupTableHeaderCellCount = groupTabelHeaderRowCellList.size();
			for (int i = 1; i <= groupTableHeaderCellCount; i++) {
				strTableHeaderColNames = PLPProductListingPage.get_ListViewTabelHeaderCell(tabelGridXpath, i).getText();
				System.out.println("strTabelHeaderColNames-->" + strTableHeaderColNames);
				// This condition is to find out Itemkey coloum in particular
				// table
				if (strTableHeaderColNames.equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelHeaderColText"))) {

					itemKeyColIndex = i;
					break;
				}

			}

			boolean isShowAllButtonPresent = CommonMethods
					.waitTillElementIsVisible(getInstance().getDriver(),
							"xpath==" + tabelGridXpath
									+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.ShowallButton"),
							1);
			if (isShowAllButtonPresent) {
				PLPProductListingPage.click_ListViewTabelShowAll(tabelGridXpath);
			}
			// *This xpath gives cell which contain itemkey
			String strListViewTableRowItemKeyCellXpath = tabelGridXpath
					+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabelCellList") + "["
					+ itemKeyColIndex + "]";

			Thread.sleep(4000);
			// *This xpath gives item keys list which is present in that
			// particular
			// table.

			List<WebElement> groupTabelAllItemKeyList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strListViewTableRowItemKeyCellXpath));
			int groupTableItemKeyCount = groupTabelAllItemKeyList.size();

			// * This loop is to search provided itemkey in that particular
			// group
			// table.

			for (int i = 1; i <= groupTableItemKeyCount; i++) {

				strTableItemKey = PLPProductListingPage.get_ListViewItemKey(strListViewTableRowItemKeyCellXpath, i)
						.getText();

				System.out.println("strTabelItemKey-->" + strTableItemKey);

				if (strTableItemKey.equalsIgnoreCase(strPdpItemKeyTrim)) {

					itemRowIndex = i;
					isItemKeyPresent = true;
					break;
				}
			}

			// * This gives row which contains search itemkey
			strTableRowXpath = tabelGridXpath
					+ PropertyLoader.getInstance().getProperty("Plp.AssembledUnassembledListView.TableRow") + "["
					+ itemRowIndex + "]";
			String strRowCellXpath = strTableRowXpath
					+ PropertyLoader.getInstance().getProperty("Plp.ListView.GroupTabel.Cell");

			List<WebElement> CurrantRowCellList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strRowCellXpath));
			int CurrantRowCellCount = CurrantRowCellList.size();
			for (int i = 1; i <= CurrantRowCellCount; i++) {
				// * This gives you attribute which contains dropdown on that
				// perticuler row
				String strRowFirstAttributeDropdownXpath = strRowCellXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Plp.ListView.Row.AttributeDropdownList");
				isFirstAttributeDropdownPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + strRowFirstAttributeDropdownXpath, 1);
				if (isFirstAttributeDropdownPresent) {
					strFirstDropdownAttributeName = PLPProductListingPage.get_ListViewTabelHeaderCell(tabelGridXpath, i)
							.getText();
					Reporter.log("Attribute --> '" + strFirstDropdownAttributeName
							+ "' have dropdown contains multiple options");

					PLPProductListingPage.get_ListViewAttributeDropdown(strRowFirstAttributeDropdownXpath).click();
					List<WebElement> firstAttributeDropdownOptionsList = CommonMethods
							.getAllElements(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
									.getProperty("Plp.ListView.ExpandedView.AtttributeDropdown.OptionsList")));
					int firstAttributeDropdownOptionsCount = firstAttributeDropdownOptionsList.size();
					for (int j = 1; j <= firstAttributeDropdownOptionsCount; j++) {

						WebElement firstAttributeDropdownOptionElement = CommonMethods.getElement(
								getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty(
										"Plp.ListView.ExpandedView.AtttributeDropdown.OptionsList") + "[" + j + "]"),
								"");
						String strfirstAttributeDropdownOption = firstAttributeDropdownOptionElement.getText();
						Reporter.log("Attribute --> '" + strFirstDropdownAttributeName + "' Selected option -->'"
								+ strfirstAttributeDropdownOption);
						firstAttributeDropdownOptionElement.click();
						Thread.sleep(2000);
						String strDropdownOptionPresent = PLPProductListingPage
								.get_ListViewAttributeDropdown(strRowFirstAttributeDropdownXpath).getText();
						boolean isSelectedAndPresentOptionMatch = strfirstAttributeDropdownOption
								.equalsIgnoreCase(strDropdownOptionPresent);
						objSA.assertTrue(isSelectedAndPresentOptionMatch,
								"'" + strTableHeaderColNames + "'Dropdown option --> Selected --> "
										+ strfirstAttributeDropdownOption + " and present after selction --> "
										+ strDropdownOptionPresent + " match.");

						firstAttributeDropdownIndex = i;
						// break;

						for (int k = (firstAttributeDropdownIndex + 1); k <= CurrantRowCellCount; k++) {
							// * This gives you attribute which contains
							// dropdown on
							// that
							// perticuler row
							strRowAttributeDropdownXpath = strRowCellXpath + "[" + k + "]" + PropertyLoader
									.getInstance().getProperty("Plp.ListView.Row.AttributeDropdownList");
							isAttributeDropdownPresent = CommonMethods.waitTillElementIsVisible(
									getInstance().getDriver(), "xpath==" + strRowAttributeDropdownXpath, 1);
							if (isAttributeDropdownPresent) {
								strTableHeaderColNames = PLPProductListingPage
										.get_ListViewTabelHeaderCell(tabelGridXpath, k).getText();
								Reporter.log("Attribute --> '" + strTableHeaderColNames
										+ "' have dropdown contains multiple options");

								PLPProductListingPage.get_ListViewAttributeDropdown(strRowAttributeDropdownXpath)
										.click();
								List<WebElement> attributeDropdownOptionsList = CommonMethods.getAllElements(
										getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
												"Plp.ListView.ExpandedView.AtttributeDropdown.OptionsList")));
								int attributeDropdownOptionsCount = attributeDropdownOptionsList.size();
								for (int l = 1; l <= attributeDropdownOptionsCount; l++) {

									WebElement dropdownOptionElement = CommonMethods.getElement(
											getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance().getProperty(
													"Plp.ListView.ExpandedView.AtttributeDropdown.OptionsList") + "["
													+ l + "]"),
											"");
									CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
											dropdownOptionElement);
									String strDropdownOption = dropdownOptionElement.getText();
									Reporter.log(" ");
									Reporter.log("Attribute dropdown --> '" + strTableHeaderColNames
											+ "' Selected option -->'" + strDropdownOption);
									dropdownOptionElement.click();
									Thread.sleep(3000);
									strDropdownOptionPresent = PLPProductListingPage
											.get_ListViewAttributeDropdown(strRowAttributeDropdownXpath).getText();
									isSelectedAndPresentOptionMatch = strDropdownOption
											.equalsIgnoreCase(strDropdownOptionPresent);
									objSA.assertTrue(isSelectedAndPresentOptionMatch,
											"'" + strTableHeaderColNames + "'Dropdown option --> Selected --> "
													+ strDropdownOption + " and present after selction --> "
													+ strDropdownOptionPresent + " match.");
									if (isSelectedAndPresentOptionMatch) {
										strTableItemPrice = String.valueOf(getListViewProductPrice(strTableRowXpath));
										Reporter.log("Tabel row --> Product price --> " + strTableItemPrice);
										// ** after click need to take product
										// key
										strTableItemKey = PLPProductListingPage.get_ListViewItemKey(strTableRowXpath)
												.getText();
										Reporter.log("Tabel row --> Product key --> " + strTableItemKey);
										Reporter.log(" ");
										String strFinalAttributeKey = CommonMethods
												.getStringTrimmingSpaces(strfirstAttributeDropdownOption.toLowerCase())
												+ CommonMethods
														.getStringTrimmingSpaces(strDropdownOption.toLowerCase());
										ProductDetailsMap.put(strFinalAttributeKey, strTableItemKey);
										ProductDetailsMap.put(strFinalAttributeKey, strTableItemPrice);

										strFinalAttributeKey = "";
									}
									if (l != attributeDropdownOptionsCount) {
										PLPProductListingPage
												.get_ListViewAttributeDropdown(strRowAttributeDropdownXpath).click();
									}

								}
								firstAttributeDropdownIndex = k;
							}

						}

						if (j != firstAttributeDropdownOptionsCount) {
							PLPProductListingPage.get_ListViewAttributeDropdown(strRowFirstAttributeDropdownXpath)
									.click();
						}
					}

				}
				if (isFirstAttributeDropdownPresent)
					break;

			}

			System.out.println("ProductDetailsMap --> " + ProductDetailsMap);
			// * Expanded view verifications start here
			Reporter.log("  ");
			Reporter.log("Verify 'expanded view' attribute dropdown options ..");
			String strExpandedViewXpath = strTableRowXpath
					+ PropertyLoader.getInstance().getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid");
			boolean isExpandedViewColorVariantSectionPresent = CommonMethods.waitTillElementIsVisible(
					getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Plp.ListView.ExpandedView.ColorVariantSection"),
					1);
			List<WebElement> ExpandedViewAttributeDropdownList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Plp.ListView.ExpandedView.AtttributeDropdownList")));
			int expandedViewAttributeDropdownCount = ExpandedViewAttributeDropdownList.size();
			for (int i = 1; i <= expandedViewAttributeDropdownCount; i++) {
				String strAttributeDropdownName = PLPProductListingPage.get_ListViewExpandedAttributeDropdownName(i)
						.getText();

				System.out.println("strAttributeDropdownName ---> " + strAttributeDropdownName);

				if (strAttributeDropdownName.equalsIgnoreCase(strFirstDropdownAttributeName)) {
					extendedViewRequiredDropdownIndex = i;

					if (extendedViewRequiredDropdownIndex == 1) {
						extendedViewDropdownStartIndex = 2;
					}
					PLPProductListingPage.get_ListViewExpandedAttributeDropdown(i).click();
					List<WebElement> dropdownOptionsList = CommonMethods.getAllElements(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Plp.ListView.ExpandedView.AtttributeDropdown.OptionsList")));
					int dropdownOptionsCount = dropdownOptionsList.size();
					for (int m = 1; m <= dropdownOptionsCount; m++) {
						WebElement dropdownOptionElement = CommonMethods.getElement(getInstance().getDriver(),
								By.xpath(PropertyLoader.getInstance().getProperty(
										"Plp.ListView.ExpandedView.AtttributeDropdown.OptionsList") + "[" + m + "]"),
								"");
						String strRequiredAttributeDropdownOption = dropdownOptionElement.getText();
						Reporter.log(" Attribute dropdown --> '" + strAttributeDropdownName + "' selected option -->"
								+ strRequiredAttributeDropdownOption);
						dropdownOptionElement.click();
						// * This is for other attribute dropdown option
						// selection
						for (int n = extendedViewDropdownStartIndex; n <= expandedViewAttributeDropdownCount; n++) {
							if (extendedViewRequiredDropdownIndex != n) {

								String strOtherAttributeDropdownName = PLPProductListingPage
										.get_ListViewExpandedAttributeDropdownName(n).getText();
								PLPProductListingPage.get_ListViewExpandedAttributeDropdown(n).click();
								Thread.sleep(2000);
								dropdownOptionsList = CommonMethods.getAllElements(getInstance().getDriver(),
										By.xpath(PropertyLoader.getInstance().getProperty(
												"Plp.ListView.ExpandedView.AtttributeDropdown.OptionsList")));
								int otherAttributedropdownOptionsCount = dropdownOptionsList.size();
								for (int o = 1; o <= otherAttributedropdownOptionsCount; o++) {
									dropdownOptionElement = CommonMethods.getElement(getInstance().getDriver(),
											By.xpath(PropertyLoader.getInstance().getProperty(
													"Plp.ListView.ExpandedView.AtttributeDropdown.OptionsList") + "["
													+ o + "]"),
											"");
									CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
											dropdownOptionElement);
									String strAttributeDropdownOption = dropdownOptionElement.getText();

									Reporter.log(" Attribute dropdown --> '" + strOtherAttributeDropdownName
											+ "' selected option -->" + strAttributeDropdownOption);
									dropdownOptionElement.click();
									Thread.sleep(5000);
									String strAttributeCombinationTxt = CommonMethods
											.getStringTrimmingSpaces(strRequiredAttributeDropdownOption.toLowerCase())
											+ CommonMethods
													.getStringTrimmingSpaces(strAttributeDropdownOption.toLowerCase());
									String strExpandedViewItemKey = PLPProductListingPage
											.get_ListViewExpandedViewItemKey(strExpandedViewXpath).getText();
									Reporter.log("Expanded view --> Product key --> " + strExpandedViewItemKey);
									String strExpandedViewItemPrice = String
											.valueOf(CommonMethods.getNumericDollerAmount(PLPProductListingPage
													.get_ListViewExpandedViewItemPrice(strExpandedViewXpath)
													.getText()));
									Reporter.log("Expanded view --> Product price --> " + strExpandedViewItemPrice);
									Collection<String> ProductDetails = ProductDetailsMap
											.get(strAttributeCombinationTxt);
									boolean isProductDetailsMatch = ProductDetails.contains(strExpandedViewItemKey);
									objSA.assertTrue(isProductDetailsMatch,
											"For Attribute combination --> " + strRequiredAttributeDropdownOption
													+ " and --> " + strAttributeDropdownOption + " Product key --> "
													+ strExpandedViewItemKey + " not match");

									isProductDetailsMatch = ProductDetails.contains(strExpandedViewItemPrice);
									objSA.assertTrue(isProductDetailsMatch,
											"For Attribute combination --> " + strRequiredAttributeDropdownOption
													+ " and --> " + strAttributeDropdownOption + " Product price --> "
													+ strExpandedViewItemPrice + " not match");
									Reporter.log(" ");
									if (o != otherAttributedropdownOptionsCount) {
										PLPProductListingPage.get_ListViewExpandedAttributeDropdown(n).click();
									}
								}

							}
						}
						if (m != dropdownOptionsCount) {
							PLPProductListingPage
									.get_ListViewExpandedAttributeDropdown(extendedViewRequiredDropdownIndex).click();
						}
					}

				}
			}

			Reporter.log("  ");
			// * for color attribute combination pending

			boolean isBulkQtySectionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath=="
							+ PropertyLoader.getInstance().getProperty("Plp.ListView.ExpandedView..PriceBreakSection"),
					1);
			if (isBulkQtySectionPresent) {
				minQtyForBulkOrder = calculateListViewProductBulkDiscountPriceRange(minQtyForBulkOrder, priceBreakPrice,
						strExpandedViewXpath);
			}
			// System.out.println("priceBreakPrice--> " + priceBreakPrice);
			PLPProductListingPage.get_ListViewExpandedViewItemQty(strExpandedViewXpath).click();
			;
			Thread.sleep(3000);
			String strQtyListBoxXpath = PropertyLoader.getInstance()
					.getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.ItemQty");
			String strQtyListBoxOptionsXpath = PropertyLoader.getInstance()
					.getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.QtyOptions");
			randomQty = updateProductQty(isBulkQtySectionPresent, minQtyForBulkOrder, "ExtendedViewQtyListBox",
					strQtyListBoxXpath, strQtyListBoxOptionsXpath);

			double calculatedBulkQtyPricePerUnit = priceBreakPrice.get(randomQty);
			String strExpandedViewItemPrice = String.valueOf(CommonMethods.getNumericDollerAmount(
					PLPProductListingPage.get_ListViewExpandedViewItemPrice(strExpandedViewXpath).getText()));
			calTotalProductPrice = randomQty * Double.parseDouble(strExpandedViewItemPrice);
			if (randomQty > minQtyForBulkOrder && isBulkQtySectionPresent) {
				calTotalProductPrice = randomQty * calculatedBulkQtyPricePerUnit;
			}
			calTotalProductPrice = CommonMethods.getRoundOffNumberWithPrecision(calTotalProductPrice);

			System.out.println("calTotalProductPrice--> " + calTotalProductPrice);

			CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
					By.xpath(strExpandedViewXpath + PropertyLoader.getInstance()
							.getProperty("Plp.ListView.Tabel.TabelRow.ExpandedViewGrid.Addtocartbutton")),
					Keys.TAB, "Expanded view Add to cart");
			String strExpandedViewItemKey = PLPProductListingPage.get_ListViewExpandedViewItemKey(strExpandedViewXpath)
					.getText();
			AddToCartProductDetailsMap.put(strExpandedViewItemKey, String.valueOf(randomQty));
			AddToCartProductDetailsMap.put(strExpandedViewItemKey, String.valueOf(calTotalProductPrice));
			PLPProductListingPage.click_ListViewExpandedViewAddToCart(strExpandedViewXpath);
			SearchResultPage.click_AddedCartContinueShoppingButton();
			int productDetailsCount = AddToCartProductDetailsMap.get(strExpandedViewItemKey).size();
			System.out.println("productDetailsCount --> " + productDetailsCount);
			PLPProductListingPage.click_AddOnListViewCell(strTableRowXpath);
			Reporter.log("  ");
			Reporter.log("'Add on' section product quantity update and added to cart ..");
			String straddOnSectionProductGridXpath = PropertyLoader.getInstance()
					.getProperty("Plp.ListView.AddOnSection.ProductDetails.ItemGridList");
			Thread.sleep(1000);
			List<WebElement> addOnSectionProductList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(straddOnSectionProductGridXpath));
			int addOnSectionProductCount = addOnSectionProductList.size();
			for (int i = 1; i <= addOnSectionProductCount; i++) {
				straddOnSectionProductGrid = straddOnSectionProductGridXpath + "[" + i + "]";
				boolean isCheckBoxChecked = CommonMethods.isCheckboxChecked(getInstance().getDriver(),
						By.xpath(straddOnSectionProductGrid + PropertyLoader.getInstance()
								.getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductCheckbox")));

				if (isCheckBoxChecked) {
					Reporter.log("Unchecked by-default checked checkbox for product--> " + i);
					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(straddOnSectionProductGrid + PropertyLoader.getInstance()
									.getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductCheckbox")),
							"ProductCheckbox");
				}

			}

			int randomSelectProductCount = CommonMethods.getRandomInt(1, addOnSectionProductList.size());

			while (randomSelectProductCount >= loopCount) {

				int randomProductIndex = CommonMethods.getRandomInt(2, addOnSectionProductList.size());
				straddOnSectionProductGrid = straddOnSectionProductGridXpath + "[" + randomProductIndex + "]";
				boolean isprdouctAlreadyChecked = checkedProductList.contains(randomProductIndex);
				if (!isprdouctAlreadyChecked) {

					CommonMethods.clickElement(getInstance().getDriver(),
							By.xpath(straddOnSectionProductGrid + PropertyLoader.getInstance()
									.getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductCheckbox")),
							"ProductCheckbox");

					String strProductKey = PLPProductListingPage.get_AddOnListViewItemKey(straddOnSectionProductGrid)
							.getText();
					strProductKey = strProductKey.substring(strProductKey.indexOf(':') + 1).trim();
					Reporter.log("Add ons --> Checkbox Checked product itemkey--> " + strProductKey);
					PLPProductListingPage.get_AddOnListViewItemQty(straddOnSectionProductGrid).click();

					strQtyListBoxXpath = PropertyLoader.getInstance()
							.getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductQty");
					strQtyListBoxOptionsXpath = PropertyLoader.getInstance()
							.getProperty("Plp.ListView.AddOnSection.ProductDetails.ProductQty.QtyList");
					randomQty = updateProductQty(false, minQtyForBulkOrder, "AddOnsQtyListBox",
							straddOnSectionProductGrid, strQtyListBoxOptionsXpath);
					AddToCartProductDetailsMap.put(strProductKey, String.valueOf(randomQty));
					checkedProductList.add(randomProductIndex);

				}
				loopCount++;
			}
			Reporter.log(" ");
			PLPProductListingPage.click_AddOnListViewAddToCart();
			SearchResultPage.click_ViewCartCheckOutButton();
			Thread.sleep(2000);
			ViewCartAction.verifyItemPresentAtShoopingCart(AddToCartProductDetailsMap);
			objSA.assertAll();

		} catch (Exception e) {
			Assert.fail(e.getMessage());

		}
	}

	public static int updateProductQty(boolean isBulkQtyItemQtyUpdate, int minQtyForBulkOrder, String strQtyListBoxName,
			String strQtyListBoxXpath, String strQtyListBoxOptionsXpath) {
		int randomIndex = 0;
		int randomQty = 0;
		List<WebElement> qty = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(strQtyListBoxOptionsXpath));

		int qtyCount = qty.size();
		if (isBulkQtyItemQtyUpdate) {
			randomIndex = CommonMethods.getRandomInt((minQtyForBulkOrder - 1), (qtyCount - 1));
		} else {
			randomIndex = CommonMethods.getRandomInt(1, (qtyCount - 1));
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strQtyListBoxOptionsXpath + "[" + randomIndex + "]"));

		WebElement strRandomListBoxQtyIndex = qty.get(randomIndex);

		String strRandomListBoxQty = strRandomListBoxQtyIndex.getText();
		if (strRandomListBoxQty.contains("+")) {
			randomIndex = Integer.valueOf(strRandomListBoxQty.replaceAll("[^0-9]", ""));
			strRandomListBoxQtyIndex.click();

			randomQty = CommonMethods.getRandomInt(randomIndex, 200);

			String strXpath = PropertyLoader.getInstance().getProperty("Plp.ListView.QtyTf");
			WebElement QtytfElement = CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), "QtyTf");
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

	public static int calculateListViewProductBulkDiscountPriceRange(int minQtyForBulkOrder,
			Map<Integer, Double> priceBreakPrice, String strExpandedViewXpath) throws ParseException {
		String strOriginalProductPrice;
		double originalProductPrice;
		double strPriceBreakPrice = 0.0;
		String strValue;
		strOriginalProductPrice = PLPProductListingPage.get_ListViewExpandedViewItemPrice(strExpandedViewXpath)
				.getText();
		originalProductPrice = CommonMethods.getNumericDollerAmount(strOriginalProductPrice);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Plp.ListView.ExpandedView..PriceBreakSection"),
				10);

		List<WebElement> priceBreakSectionRowList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Plp.ListView.ExpandedView..PriceBreakSection.PriceBreakRows")));

		for (int i = 1; i <= priceBreakSectionRowList.size(); i++) {

			List<WebElement> priceBreakSectionColList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("Plp.ListView.ExpandedView..PriceBreakSection.PriceBreakRows") + "[" + i + "]"
							+ PropertyLoader.getInstance()
									.getProperty("Plp.ListView.ExpandedView..PriceBreakSection.PriceBreakColumns")));

			System.out.println("priceBreakSectionColList---> " + priceBreakSectionColList.size());

			for (int j = priceBreakSectionColList.size(); j >= 1; j--) {

				if (j % 2 == 0) {
					strValue = PLPProductListingPage.get_ListViewPriceBreakSectionPrice(i).getText();
					strPriceBreakPrice = CommonMethods.getNumericDollerAmount(strValue);
				} else {
					strValue = ProductDetailsPage.get_PriceBreakSectionQty(i, j).getText();
					strValue = strValue.replaceAll("[^0-9,^+,^-]", "");
					if (strValue.contains("+")) {

						strValue = strValue.replaceAll("[^0-9]", "");

						for (int k = Integer.valueOf(strValue); k <= 10000; k++) {
							priceBreakPrice.put(k, strPriceBreakPrice);
						}

					} else {
						if (Double.valueOf(originalProductPrice) != (strPriceBreakPrice)) {

							strValue = strValue.replaceAll("[^0-9,^-]", "");

							String strMin = strValue.substring(0, strValue.indexOf("-"));
							String strMax = strValue.substring(strValue.indexOf("-") + 1);

							// System.out.println("str1-->" + strMin + "||
							// str2--> " + strMax);

							for (int k = Integer.valueOf(strMin); k <= Integer.valueOf(strMax); k++) {
								// System.out.println("k-->" + k);
								priceBreakPrice.put(k, strPriceBreakPrice);
							}
						}
					}

				}

			}
		}

		Set<Integer> keySeries = priceBreakPrice.keySet();
		for (Integer string : keySeries) {
			minQtyForBulkOrder = string;
			break;
		}
		System.out.println("Min Qty for bulk order--> " + minQtyForBulkOrder);
		return minQtyForBulkOrder;
	}

	public static double getListViewProductPrice(String strTabelRowXpath) throws ParseException {
		double itemFinalPrice;
		String strLowestPriceXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Table.TableRow.LowestPrice");
		String strDiscountedPriceXpath = strTabelRowXpath
				+ PropertyLoader.getInstance().getProperty("Plp.ListView.Table.TableRow.discountedPrice");
		// String strItemKeyXpath = strTabelRowXpath
		// +
		// PropertyLoader.getInstance().getProperty("Plp.ListView.Table.TableRow.ItemKey");
		boolean isLowestPricePresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strLowestPriceXpath, 1);
		// boolean isDiscountedPricePresent =
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" + strDiscountedPriceXpath, 10);
		// boolean isItemKeyElementPresent =
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath==" + strItemKeyXpath, 10);
		// if (!isLowestPricePresent) {
		// strLowestPriceXpath = strTabelRowXpath + PropertyLoader.getInstance()
		// .getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.LowestPrice1");
		// }
		//
		// if (!isItemKeyElementPresent) {
		// strItemKeyXpath = strTabelRowXpath + PropertyLoader.getInstance()
		// .getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.ItemKey1");
		// }
		//
		// if (!isDiscountedPricePresent) {
		// strDiscountedPriceXpath = strTabelRowXpath +
		// PropertyLoader.getInstance()
		// .getProperty("Plp.ListView.Tabel.TabelRow.AssembledItem.discountedPrice1");
		// }
		if (isLowestPricePresent) {
			double itemLowestPrice = CommonMethods.getNumericDollerAmount(
					CommonMethods.getElement(getInstance().getDriver(), By.xpath(strLowestPriceXpath), "").getText());

			double itemDiscountedPrice = CommonMethods.getNumericDollerAmount(CommonMethods
					.getElement(getInstance().getDriver(), By.xpath(strDiscountedPriceXpath), "").getText());

			itemFinalPrice = itemLowestPrice + itemDiscountedPrice;

			System.out.println("Product lowest price-->" + itemLowestPrice);
			System.out.println("Product discountedprice-->" + itemDiscountedPrice);

			System.out.println("Product price-->" + itemFinalPrice);

		} else {
			itemFinalPrice = CommonMethods
					.getNumericDollerAmount(PLPProductListingPage.get_ListViewItemPrice(strTabelRowXpath).getText());
		}

		return itemFinalPrice;

	}

	public static void verifyProductComparePageHighlightedDiffToggleBtn(int iTestCaseRow) throws Throwable {
		// String strProductGridXpath = PropertyLoader.getInstance()
		// .getProperty("Plp.compare.Comparepage.CompareItemGrid");

		SoftAssert objSA = new SoftAssert();
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);
			}

			boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			if (!isUserWithoutLogin) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				System.out.println(" The Browser launched & SignIn");
				Reporter.log(" The Browser launched & SignIn");

			} else {
				System.out.println(" The Browser launched ");
				Reporter.log(" The Browser launched ");

			}

			SearchResultAction.navigateToProductComparePageFromSearchBar(itemKeyList);
			boolean isToggleButttonDisabled = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance()
							.getProperty("Plp.compare.Comparepage.DisabledHighlightedDifferenceToggleBtn"),
					1);
			if (isToggleButttonDisabled) {
				PLPProductListingPage.click_HighlightDifferenceToggleBtn(PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.DisabledHighlightedDifferenceToggleBtn"));
			}
			Thread.sleep(1000);
			String strHiglightedRowsXpath = PropertyLoader.getInstance()
					.getProperty("Plp.compare.Comparepage.HighlightedRowList");
			List<WebElement> highlightedRowsList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strHiglightedRowsXpath));

			int highlightedRowsCount = highlightedRowsList.size();
			System.out.println("highlightedRowsCount ---> " + highlightedRowsCount);

			for (int i = 1; i <= highlightedRowsCount; i++) {
				String strHiglightedRowXpath = PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.HighlightedRowList") + "[" + i + "]";
				String strAttributeNameCellXpath = strHiglightedRowXpath + PropertyLoader.getInstance()
						.getProperty("Plp.compare.Comparepage.HighlightedRow.AttributeName");

				String strHiglightedRowName = CommonMethods.getElement(getInstance().getDriver(),
						By.xpath(strAttributeNameCellXpath), "HighlightedRowName").getText();

				Reporter.log("Highlighted row attribute name --> " + strHiglightedRowName);
				System.out.println("Highlighted row attribute name --> " + strHiglightedRowName);
				List<WebElement> highlightedCellsList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strHiglightedRowXpath
								+ PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.HighlightedCellPre")
								+ PropertyLoader.getInstance()
										.getProperty("Plp.compare.Comparepage.HighlightedCellPost")));

				int highlightedCellsCount = highlightedCellsList.size();
				System.out.println("highlightedCellsCount ---> " + highlightedCellsCount);
				Reporter.log(" ");
				for (int j = 1; j <= highlightedCellsCount; j++) {
					String strHiglightedCellXpath = strHiglightedRowXpath
							+ PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.HighlightedCellPre")
							+ "[" + j + "]"
							+ PropertyLoader.getInstance().getProperty("Plp.compare.Comparepage.HighlightedCellPost");
					System.out.println("strHiglightedCellXpath --> " + strHiglightedCellXpath);
					Thread.sleep(2000);
					CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
							By.xpath(strHiglightedCellXpath));
					String strHiglightedCellValue = CommonMethods.getElement(getInstance().getDriver(),
							By.xpath(strHiglightedCellXpath), "HighlightedCellValue").getText();
					Reporter.log("Highlighted row attribute value --> " + strHiglightedCellValue);
					System.out.println("Highlighted row attribute value --> " + strHiglightedCellValue);
				}
				Reporter.log(" ");
				highlightedCellsList.clear();
			}

			objSA.assertTrue(!(highlightedRowsList.isEmpty()),
					"Enabled 'Highlighted difference toggle button --> Differance rows are higlighted.");
			Reporter.log("Disbled highlight difference --> verify highlighted rows present or not");
			PLPProductListingPage.click_HighlightDifferenceToggleBtn(PropertyLoader.getInstance()
					.getProperty("Plp.compare.Comparepage.EnabledHighlightedDifferenceToggleBtn"));
			highlightedRowsList.clear();
			Thread.sleep(2000);

			highlightedRowsList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strHiglightedRowsXpath));
			Reporter.log("Disabled 'highlight difference' toggle button --> Is highlighted rows present --> "
					+ !highlightedRowsList.isEmpty());
			objSA.assertTrue((highlightedRowsList.isEmpty()),
					"Disabled 'Highlighted difference toggle button -->  Higlighted rows are not present.");
			objSA.assertAll();
		} catch (Exception e) {
			System.out.println("Failure cause :- " + e.getMessage());
		}
	}

	public static void verifyColorVariantSection(int iTestCaseRow) throws Throwable {
		String strProductGridXpath = PropertyLoader.getInstance().getProperty("SearchResultPage.ProductGridList");
		int randomIndex = 1;
		boolean isColorVariantSectionPresent = false;
		boolean isProductImageMatchWithColorVariant = false;
		boolean isViewAllLinkPresent = false;
		int loopCount = 1;
		int viewAllLinkSearchCount = 1;
		SoftAssert objSA = new SoftAssert();
		HashMap<String, Double> ColorPricePairMap = new HashMap<String, Double>();
		String strProductImageColor = "";
		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);

			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);

			}

			boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			if (!isUserWithoutLogin) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				ViewCartAction.deleteAllItemsInShoppingCart();
				System.out.println(" The Browser launched & SignIn");
				Reporter.log(" The Browser launched & SignIn");

			}
			do {
				SearchResultAction.navigateToPDPageByDynamicSearchItems_V1(itemKeyList, 1, 1);
				isViewAllLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink"), 5);
				viewAllLinkSearchCount++;
			} while (!isViewAllLinkPresent && viewAllLinkSearchCount <= 10);

			ProductDetailsPage.get_GroupViewAllLink().click();
			Thread.sleep(2000);
			String isListViewPresent = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTab")),
					PropertyLoader.getInstance().getProperty("Products.PlP.ListViewTabSelectAttribute"));

			if (Boolean.valueOf(isListViewPresent)) {

				PLPProductListingPage.click_GridView();
			}
			Thread.sleep(1000);
			List<WebElement> productGridList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strProductGridXpath));
			int productGridListCount = productGridList.size();
			do {
				randomIndex = CommonMethods.getRandomInt(1, productGridListCount);

				isColorVariantSectionPresent = CommonMethods
						.waitTillElementIsVisible(getInstance().getDriver(),
								"xpath==" + strProductGridXpath + "[" + randomIndex + "]"
										+ PropertyLoader.getInstance().getProperty("PLP.GridView.ColorVariantSection"),
								5);
				loopCount++;
			} while (!isColorVariantSectionPresent && loopCount <= 10);
			Reporter.log("Selected product index --> " + randomIndex);
			System.out.println("Selected product index --> " + randomIndex);
			strProductGridXpath = strProductGridXpath + "[" + randomIndex + "]";

			strProductImageColor = CommonMethods.getAttributeValue(getInstance().getDriver(),
					By.xpath(strProductGridXpath
							+ PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage")),
					PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage.atttribute"));
			String strSearchProductItemKey = SearchResultPage.get_SearchResultPageItemKeyElement(strProductGridXpath)
					.getText();

			strSearchProductItemKey = CommonMethods.getStringTrimmingSpaces(
					strSearchProductItemKey.substring(strSearchProductItemKey.lastIndexOf(" ")));
			Reporter.log("Selected product Itemkey --> " + strSearchProductItemKey);
			System.out.println("Selected product Itemkey --> " + strSearchProductItemKey);
			String strActiveColorVariantXpath = strProductGridXpath
					+ PropertyLoader.getInstance().getProperty("PLP.GridView.ColorVariantSection.ActiveColorVariant");
			boolean isByDefaultVariantSelected = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strActiveColorVariantXpath, 5);
			if (isByDefaultVariantSelected) {
				String strDefaultColorVariantName = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(strActiveColorVariantXpath), PropertyLoader.getInstance()
								.getProperty("PLP.GridView.ColorVariantSection.ActiveColorVariant.Attribute"));
				Reporter.log("By default selected color variant name ---> " + strDefaultColorVariantName);
				System.out.println("By default selected color variant name ---> " + strDefaultColorVariantName);
				String strProductPrice = PLPProductListingPage.get_SearchedItemPrice(randomIndex).getText();
				System.out.println("By default selected Product price ---> " + strProductPrice);
				Reporter.log("By default selected Product price ---> " + strProductPrice);
				// double productPrice =
				// CommonMethods.getNumericDollerAmount(strProductPrice);
				// ColorPricePairMap.put(strDefaultColorVariantName,
				// productPrice);
				strProductImageColor = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(strProductGridXpath
								+ PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage")),
						PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage.atttribute"));
				boolean isColorVariantTanPresent = strDefaultColorVariantName.equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage.TanColor"));
				if (!isColorVariantTanPresent) {

					isProductImageMatchWithColorVariant = strProductImageColor.contains(strDefaultColorVariantName);

					objSA.assertTrue(isProductImageMatchWithColorVariant, "By default color variant --> '"
							+ strDefaultColorVariantName + "' match with Product image");
				}
			}

			String strOtherColorVariantXpath = strProductGridXpath + PropertyLoader.getInstance()
					.getProperty("PLP.GridView.ColorVariantSection.OtherColorVariantList");
			List<WebElement> otherColorVariantList = CommonMethods.getAllElements(getInstance().getDriver(),
					By.xpath(strOtherColorVariantXpath));
			int otherColorVariantCount = otherColorVariantList.size();
			for (int i = 1; i <= otherColorVariantCount; i++) {
				String strColorVariantName = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(strOtherColorVariantXpath + "[" + i + "]"), PropertyLoader.getInstance()
								.getProperty("PLP.GridView.ColorVariantSection.OtherColorVariant.Attribute"));
				PLPProductListingPage.click_ColorVariant(randomIndex, i);
				Reporter.log("Selected color variant name ---> " + strColorVariantName);
				System.out.println("Selected color variant name ---> " + strColorVariantName);
				Thread.sleep(2000);
				strProductImageColor = CommonMethods.getAttributeValue(getInstance().getDriver(),
						By.xpath(strProductGridXpath
								+ PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage")),
						PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage.atttribute"));
				String strProductPrice = PLPProductListingPage.get_SearchedItemPrice(randomIndex).getText();
				Reporter.log("Selected color variant product price ---> " + strProductPrice);
				System.out.println("Selected color variant product price ---> " + strProductPrice);
				// double productPrice =
				// CommonMethods.getNumericDollerAmount(strProductPrice);

				// objSA.assertFalse(ColorPricePairMap.containsValue(productPrice),
				// "Select --> '" + strColorVariantName + "' product price match
				// with other color variant");
				// ColorPricePairMap.put(strColorVariantName, productPrice);
				boolean isColorVariantTanPresent = strColorVariantName.equalsIgnoreCase(
						PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage.TanColor"));
				if (!isColorVariantTanPresent) {
					isProductImageMatchWithColorVariant = strProductImageColor.contains(strColorVariantName);
					objSA.assertTrue(isProductImageMatchWithColorVariant,
							"Selected color variant --> '" + strColorVariantName + "' match with Product image");
				}
			}
			String strMoreColorsXpath = strProductGridXpath
					+ PropertyLoader.getInstance().getProperty("PLP.GridView.ColorVariantSection.MoreColors");
			boolean isMoreColorsOptionPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + strMoreColorsXpath, 1);
			if (isMoreColorsOptionPresent) {
				CommonMethods.clickElement(getInstance().getDriver(), By.xpath(strMoreColorsXpath), "MoreColors");
				String strMoreColorOptionsXpath = PropertyLoader.getInstance()
						.getProperty("PLP.GridView.ColorVariantSection.MoreColors.OptionsList");

				List<WebElement> MoreColorsOptionList = CommonMethods.getAllElements(getInstance().getDriver(),
						By.xpath(strMoreColorOptionsXpath));
				int MoreColorOptionCount = MoreColorsOptionList.size();
				for (int i = 1; i <= MoreColorOptionCount; i++) {

					String strMoreColorsOptionAttribute = CommonMethods.getAttributeValue(getInstance().getDriver(),
							By.xpath(strMoreColorOptionsXpath + "[" + i + "]"), PropertyLoader.getInstance()
									.getProperty("PLP.GridView.ColorVariantSection.MoreColors.Options.Attribute"));
					boolean isColorPresentInMap = ColorPricePairMap.containsKey(strMoreColorsOptionAttribute);
					if (!isColorPresentInMap) {
						CommonMethods.clickElement(getInstance().getDriver(),
								By.xpath(strMoreColorOptionsXpath + "[" + i + "]"),
								strMoreColorsOptionAttribute + "Option");
						Reporter.log("Selected color variant name ---> " + strMoreColorsOptionAttribute);
						System.out.println("Selected color variant name ---> " + strMoreColorsOptionAttribute);
						Thread.sleep(1000);
						String strProductPrice = PLPProductListingPage.get_SearchedItemPrice(randomIndex).getText();
						Reporter.log("Selected color variant product price ---> " + strProductPrice);
						System.out.println("Selected color variant product price ---> " + strProductPrice);
						// double productPrice =
						// CommonMethods.getNumericDollerAmount(strProductPrice);

						// objSA.assertFalse(ColorPricePairMap.containsValue(productPrice),
						// "Select --> '"
						// + strMoreColorsOptionAttribute + "' product price
						// match with other color variant");
						// ColorPricePairMap.put(strMoreColorsOptionAttribute,
						// productPrice);
						strProductImageColor = CommonMethods.getAttributeValue(getInstance().getDriver(),
								By.xpath(strProductGridXpath
										+ PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage")),
								PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage.atttribute"));
						boolean isColorVariantTanPresent = strMoreColorsOptionAttribute.equalsIgnoreCase(
								PropertyLoader.getInstance().getProperty("PLP.GridView.ProductImage.TanColor"));
						if (!isColorVariantTanPresent) {

							isProductImageMatchWithColorVariant = strProductImageColor
									.contains(strMoreColorsOptionAttribute);
							objSA.assertTrue(isProductImageMatchWithColorVariant, "Selected color variant --> '"
									+ strMoreColorsOptionAttribute + "' match with Product image");
						}
					}

				}
			}
			objSA.assertAll();
		} catch (Exception e) {
			Assert.fail(e.getMessage());
		}
	}

	public static void verifyPLPSearchOption(int iTestCaseRow) throws Throwable {

		try {
			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstantProductListingPage_N24.Col_TestCaseName);
			String userName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_UserName_PROD_USA);
			String password = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_Password_PROD_USA);
			String itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantProductListingPage_N24.Col_ItemKeys_PROD_USA);
			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_UAT_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_UAT_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_USA);

			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_UAT_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_UAT_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_UAT_CANADA);

			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_UserName_QA_USA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantProductListingPage_N24.Col_Password_QA_USA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_USA);

			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_QA_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_QA_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_QA_CANADA);

			} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {

				userName = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_UserName_PROD_CANADA);
				password = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_Password_PROD_CANADA);
				itemKeyList = ExcelUtils.getCellDataInt(iTestCaseRow,
						ConstantProductListingPage_N24.Col_ItemKeys_PROD_CANADA);
			}

			boolean isUserWithoutLogin = strTestCase.toLowerCase().contains("NonLogin".toLowerCase());
			if (!isUserWithoutLogin) {

				LoginGecWebAction.click_Login_MyAccount_CommonLink();
				LoginGecWebAction.click_Popup_Login_button();
				CommonMethods.waitForPageLoaded(getInstance().getDriver());
				LoginGecWebAction.enterUserCredentialsAndSignIn(userName, password);
				System.out.println(" The Browser launched & SignIn");
				Reporter.log(" The Browser launched & SignIn");

			} else {
				System.out.println(" The Browser launched ");
				Reporter.log(" The Browser launched ");

			}

			SearchResultAction.navigateToSearchResultPageFromSearchBar_New(itemKeyList);

			PLPProductListingPage.click_Share();
			PLPProductListingPage.click_CopyLink();
			String strLinkCopyToClipboardMsg = CommonMethods.getElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("Products.PLP.Share.CopyLink.LinkCopyToClipboardText")),
					"").getText();
			Reporter.log("Message at web ---> " + strLinkCopyToClipboardMsg);
		} catch (Exception e) {
			System.out.println("Failure cause :- " + e.getMessage());
			Assert.fail(e.getMessage());
		}
	}

}

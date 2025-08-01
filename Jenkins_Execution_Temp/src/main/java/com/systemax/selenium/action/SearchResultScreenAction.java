package com.systemax.selenium.action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.Reporter;

import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.SearchResultScreenPage;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class SearchResultScreenAction extends BaseClass {

	
	public  void SearchData() {
		try {

			// getInstance().getDriver().navigate().refresh();
			String criteria = PropertyLoader.getInstance().getProperty("QAPRODSearchData");

			SearchResultScreenPage.searchCriteriaTextBox().clear();

			SearchResultScreenPage.searchCriteriaTextBox().sendKeys(criteria);

			SearchResultScreenPage.SearchBtn().click();
			Reporter.log("Searching for " + criteria);
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public  void SearchResults() throws Throwable {

		CommonMethods.SearchData();

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		String srtItemId = SearchResultScreenPage.searchElement(1).getAttribute("id").toString();
		System.out.println("srtItemId=> " + srtItemId);

		SearchResultScreenPage.searchElement(1).click();

		System.out.println("SearchResultScreenPage.itemList().getAttribute "
				+ SearchResultScreenPage.itemList().getAttribute("data-item").toString());

		boolean flagVerifyItemId = srtItemId
				.contains(SearchResultScreenPage.itemList().getAttribute("data-item").toString());

		Assert.assertTrue(flagVerifyItemId, "Product search Verified");

		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		Reporter.log("Clicking on 'AddToCart' Btn");
		SearchResultScreenPage.addToCartBtn();
		Reporter.log("Verified search result screen");
		Thread.sleep(2000);
	}

	public  void CompareProductsSelectDeselect(String strFlag) throws Throwable {

		CommonMethods.SearchData();

		if (SearchResultScreenPage.isLeftPaneExist()) {
			SearchResultScreenPage.forLeftPanel().click();
		}
		Thread.sleep(1000);
		String textForItemNoOne = "";

		boolean correctItems = true;
		for (int j = 1; j <= 4; j++) {
			String textForItemNo = SearchResultScreenPage.forCompareItemNo(j - 1).getAttribute("ga_eecomid").toString();
			if (!(SearchResultScreenPage.forCheckBoxToCompare(textForItemNo)).isSelected()) {
				Thread.sleep(1000);
				SearchResultScreenPage.forCheckBoxToCompare(textForItemNo).click();
				Thread.sleep(1000);
				String imgItemNo = SearchResultScreenPage.forImageItemLoaded(textForItemNo).getAttribute("name")
						.toString();
				Reporter.log("Selecting " + textForItemNo + " Product for Comparison");
				if (!(imgItemNo.trim().equalsIgnoreCase(textForItemNo.trim()))) {
					correctItems = false;
				}
				textForItemNoOne = textForItemNoOne + "+" + textForItemNo;
			}
		}

		if (correctItems == true) {
			Reporter.log("Correct Items are loaded in the compare menu");
			System.out.println("Correct Items are loaded in the compare menu");
		} else {
			Reporter.log("InCorrect Items are loaded in the compare menu");
			System.out.println("InCorrect Items are loaded in the compare menu");
		}
		Thread.sleep(1000);
		Reporter.log("Deselecting Products");
		for (int j = 4; j > 3; j--) {
			String textForItemNo = SearchResultScreenPage.forCompareItemNo(j - 1).getAttribute("ga_eecomid").toString();
			if ((SearchResultScreenPage.forCheckBoxToCompare(textForItemNo)).isSelected()) {
				Thread.sleep(1000);
				SearchResultScreenPage.forCheckBoxToCompare(textForItemNo).click();
				Thread.sleep(1000);
			}
		}
		Reporter.log("After Deselection compare Button Click");
		SearchResultScreenPage.clickCompare();

		String finalItemsOne = "";
		for (int l = 1; l <= 3; l++) {
			String getAttName = SearchResultScreenPage.getNameAfterCompare(l).getAttribute("onclick").toString();
			String getAttNameCrop = getAttName.substring(19, 27).toString();
			finalItemsOne = finalItemsOne + "+" + getAttNameCrop;

			if (strFlag.toLowerCase().contains("selectdelect") && l == 3) {
				SearchResultScreenPage.getNameAfterCompare(l).click();
			}
		}
		System.out.println(finalItemsOne + "," + textForItemNoOne);

		// if (finalItemsOne.equalsIgnoreCase(textForItemNoOne)) {
		// Reporter.log("Comparing selected items and compare is looking good");
		// System.out.println("Comparing selected items and compare is looking
		// good");
		// } else {
		// Reporter.log("Comparing selected items and compare failed");
		// System.out.println("Comparing selected items and compare failed");
		// }
		Thread.sleep(1000);
		SearchResultScreenPage.compareBackToProductLink().click();
	}

	public  void SearchResultForLetTheRepHelpYou() throws Throwable {
		getInstance().getDriver().navigate().refresh();

		String criteria = "drum";
		SearchResultScreenPage.searchCriteriaTextBox().sendKeys(criteria);
		SearchResultScreenPage.SearchBtn().click();

		Reporter.log("Try to Click on Let The Rep Help You Link");
		SearchResultScreenPage.letTheRepHelpYouImage().click();
		Thread.sleep(2000);

		Reporter.log("Try to Verify Chat Elements");
		verifyChatElements();
	}

	public  void verifyChatElements() {
		try {
			CommonMethods.getHandleToWindow(getInstance().getDriver());

			Reporter.log("Try to Verify letTheRepHelpYouName");
			SearchResultScreenPage.letTheRepHelpYouName().sendKeys("parag");

			Reporter.log("Try to Verify letTheRepHelpYouEmail");
			SearchResultScreenPage.letTheRepHelpYouEmail().sendKeys("parag@yahoo.com");

			Reporter.log("Try to Verify letTheRepHelpYouQues");
			SearchResultScreenPage.letTheRepHelpYouQues().sendKeys("I have lot of Questions");

			Reporter.log("Try to Verify letTheRepHelpYouAfterOrder");
			SearchResultScreenPage.letTheRepHelpYouAfterOrder().click();

			Thread.sleep(1000);

			Reporter.log("Try to Verify letTheRepHelpYouSalaesandProduct");
			SearchResultScreenPage.letTheRepHelpYouSalaesandProduct().click();

			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public  void VerifyCompareonSearchResultsTemp(int itemCounts) throws Throwable {
		CommonMethods.SearchData();

		String textForItemNoOne = "";
		@SuppressWarnings("unused")
		boolean correctItems = true;

		for (int k = 2; k <= 5; k++) {

			// for (int j = 1; j <= itemCounts; j++) {
			int j = 1;
			while (j <= k) {
				String textForItemNo = SearchResultScreenPage.forCompareItemNo(j).getAttribute("id").toString()
						.replaceAll("[^0-9]", "");

				CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
						By.xpath("//*[@id='search-compare-" + textForItemNo + "']"));

				boolean isItemSelected = SearchResultScreenPage.forCheckBoxToCompare(textForItemNo).isSelected();

				if (!isItemSelected) {
					SearchResultScreenPage.forCheckBoxToCompareForClick(textForItemNo);
					Thread.sleep(2000);
					if (j != 5) {
						String imgItemNo = SearchResultScreenPage.forImageItemLoaded(textForItemNo)
								.getAttribute("data-itemkey").toString();
						// Reporter.log("Selecting Products For Comparison");
						if (!(imgItemNo.trim().equalsIgnoreCase(textForItemNo.trim()))) {
							correctItems = false;
						}
						textForItemNoOne = textForItemNoOne + "+" + textForItemNo;
					} else {
						Reporter.log("For " + j + " Items 'Compare button' click =>");
						String strPopUp = SearchResultScreenPage.FiveItemsPopupMessage().getText();
						System.out.println("strMsgPopUp=> " + strPopUp);
						Reporter.log("strMsgPopUp=> " + strPopUp);
						Assert.assertTrue(strPopUp.contains("You've selected the maximum number of items"),
								"You've selected the maximum number of items '" + j + "'");
						Reporter.log("The Message is verified for " + j + " Items Popup");
					}
				}
				boolean correctItemsonPopup = true;
				if (j > 1 && j < 5) {
					Reporter.log("====================================================");
					Reporter.log("  For " + j + " Items => After Selection of " + j
							+ "  Items; 'Compare Button' has been Click<br>");
					SearchResultScreenPage.clickCompare();
					Thread.sleep(1000);

					correctItemsonPopup = true;
					String finalItemsOne = "";
					for (int l = 1; l <= j; l++) {

						String getAttName = SearchResultScreenPage.forCompareItemNoonPopup(l).getAttribute("value")
								.toString().trim();
						String getAttNameCrop = getAttName.trim();
						finalItemsOne = finalItemsOne + "+" + getAttNameCrop;
					}
					if (!(finalItemsOne.trim().equalsIgnoreCase(textForItemNoOne.trim()))) {
						correctItemsonPopup = false;
					}

					System.out.println("Items before 'Compare button' click=> " + finalItemsOne
							+ "\nItems after 'Compare button' click=> " + textForItemNoOne);
					Reporter.log("Items before 'Compare button' click=> " + finalItemsOne
							+ "<br> Items after  'Compare button' click=> " + textForItemNoOne);

					if (correctItemsonPopup) {
						Reporter.log(
								"Verified that Correct Items were loaded in the compare menu for '" + j + "' Items");
						System.out.println("Correct Items are loaded in the compare  PopUp menu");
					} else {
						Reporter.log("InCorrect Items are loaded in the 'compare menu'");
						System.out.println("InCorrect Items are loaded in the 'compare PopUp menu'");
					}

					Reporter.log("<br>Clicking on 'Back to Product List'					 Link...");
					Reporter.log("====================================================");
					SearchResultScreenPage.compareBackToProductLink().click();
					j = 1;
					Assert.assertTrue(correctItemsonPopup, "InCorrect Items are loaded in the compare PopUp menu");
					Reporter.log(" ");
				} else {
					Reporter.log("<br> fofo");
				}

			}

		}

	}

	public static  void VerifyCompareonSearchResults(int itemCounts) throws Throwable {
		CommonMethods.SearchData();

		boolean correctItemsonPopup = true;

		for (int k = 2; k <= 5; k++) {
			String strSelectedItemsAtSearchResults = selectItemsAtSearchResults(k);

			if (k > 1 && k < 5) {
				Reporter.log("====================================================");
				Reporter.log("  For " + k + " Items => After Selection of " + k
						+ "  Items; 'Compare Button' has been Click<br>");
				SearchResultScreenPage.clickCompare();
				Thread.sleep(1000);

				correctItemsonPopup = true;
				String finalItemsOne = "";
				for (int l = 1; l <= k; l++) {

					String getAttName = SearchResultScreenPage.forCompareItemNoonPopup(l).getAttribute("value")
							.toString().trim();
					String getAttNameCrop = getAttName.trim();
					finalItemsOne = finalItemsOne + "+" + getAttNameCrop;
				}
				if (!(finalItemsOne.trim().equalsIgnoreCase(strSelectedItemsAtSearchResults.trim()))) {
					correctItemsonPopup = false;
				}

				System.out.println("Items before 'Compare button' click=> " + finalItemsOne
						+ "\nItems after 'Compare button' click=> " + strSelectedItemsAtSearchResults);
				Reporter.log("Items before 'Compare button' click=> " + finalItemsOne
						+ "<br> Items after  'Compare button' click=> " + strSelectedItemsAtSearchResults);

				if (correctItemsonPopup) {
					Reporter.log("Verified that Correct Items were loaded in the compare menu for '" + k + "' Items");
					System.out.println("Correct Items are loaded in the compare  PopUp menu");
				} else {
					Reporter.log("InCorrect Items are loaded in the 'compare menu'");
					System.out.println("InCorrect Items are loaded in the 'compare PopUp menu'");
				}

				Reporter.log("<br>Clicking on 'Back to Product List'					 Link...");
				Reporter.log("====================================================");
				SearchResultScreenPage.compareBackToProductLink().click();

				Assert.assertTrue(correctItemsonPopup, "InCorrect Items are loaded in the compare PopUp menu");
				Reporter.log(" ");

			} else {
				Reporter.log("<br> fofo");
			}
			SearchResultScreenPage.clearAll();
		}
	}

	public  static String selectItemsAtSearchResults(int k) throws Throwable {
		String strItemNoList = "";
		@SuppressWarnings("unused")
		boolean correctItems = true;

		for (int j = 1; j <= k; j++) {
			String textForItemNo = SearchResultScreenPage.forCompareItemNo(j).getAttribute("id").toString()
					.replaceAll("[^0-9]", "");

			CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
					By.xpath("//*[@id='search-compare-" + textForItemNo + "']"));

			boolean isItemSelected = SearchResultScreenPage.forCheckBoxToCompare(textForItemNo).isSelected();

			if (!isItemSelected) {
				SearchResultScreenPage.forCheckBoxToCompareForClick(textForItemNo);
				Thread.sleep(1000);
				if (j != 5) {
					String imgItemNo = SearchResultScreenPage.forImageItemLoaded(textForItemNo)
							.getAttribute("data-itemkey").toString();
					// Reporter.log("Selecting Products For Comparison");
					if (!(imgItemNo.trim().equalsIgnoreCase(textForItemNo.trim()))) {
						correctItems = false;
					}
					strItemNoList = strItemNoList + "+" + textForItemNo;
				} else {
					Reporter.log("For " + j + " Items 'Compare button' click =>");
					String strPopUp = SearchResultScreenPage.FiveItemsPopupMessage().getText();
					System.out.println("strMsgPopUp=> " + strPopUp);
					Reporter.log("strMsgPopUp=> " + strPopUp);
					Assert.assertTrue(strPopUp.contains("You've selected the maximum number of items"),
							"You've selected the maximum number of items '" + j + "'");
					Reporter.log("The Message is verified for " + j + " Items Popup");
				}

			}
		}
		return strItemNoList;

	}

	public  void VerifyCompareonSearchResultsByDselecting(int itemCounts) throws Throwable {
		CommonMethods.SearchData();

		boolean correctItemsonPopup = true;

		for (int k = 2; k <= 5; k++) {
			String strSelectedItemsAtSearchResults = selectItemsAtSearchResults(k);

			if (k > 1 && k < 5) {
				Reporter.log("====================================================");
				Reporter.log("  For " + k + " Items => After Selection of " + k
						+ "  Items; 'Compare Button' has been Click<br>");
				SearchResultScreenPage.clickCompare();
				Thread.sleep(1000);

				correctItemsonPopup = true;
				String finalItemsOne = "";
				for (int l = 1; l <= k; l++) {

					String getAttName = SearchResultScreenPage.forCompareItemNoonPopup(l).getAttribute("value")
							.toString().trim();
					String getAttNameCrop = getAttName.trim();
					finalItemsOne = finalItemsOne + "+" + getAttNameCrop;
				}
				if (!(finalItemsOne.trim().equalsIgnoreCase(strSelectedItemsAtSearchResults.trim()))) {
					correctItemsonPopup = false;
				}

				System.out.println("Items before 'Compare button' click=> " + finalItemsOne
						+ "\nItems after 'Compare button' click=> " + strSelectedItemsAtSearchResults);
				Reporter.log("Items before 'Compare button' click=> " + finalItemsOne
						+ "<br> Items after  'Compare button' click=> " + strSelectedItemsAtSearchResults);

				if (correctItemsonPopup) {
					Reporter.log("Verified that Correct Items were loaded in the compare menu for '" + k + "' Items");
					System.out.println("Correct Items are loaded in the compare  PopUp menu");
				} else {
					Reporter.log("InCorrect Items are loaded in the 'compare menu'");
					System.out.println("InCorrect Items are loaded in the 'compare PopUp menu'");
				}

				Reporter.log("<br>Clicking on 'Back to Product List'					 Link...");
				Reporter.log("====================================================");
				SearchResultScreenPage.compareBackToProductLink().click();

				Assert.assertTrue(correctItemsonPopup, "InCorrect Items are loaded in the compare PopUp menu");
				Reporter.log(" ");

				// String strSelectedItemsAtSearchResultsdeselect =
				// selectAndDeselectItemsAtSearchResults(k);

			} else {
				Reporter.log("<br> fofo");
			}

		}
	}

	public  static String selectAndDeselectItemsAtSearchResults(int k) throws Throwable {
		String strItemNoList = "";
		@SuppressWarnings("unused")
		boolean correctItems = true;

		for (int j = 1; j <= k; j++) {
			String textForItemNo = SearchResultScreenPage.forCompareItemNo(j).getAttribute("id").toString()
					.replaceAll("[^0-9]", "");

			CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
					By.xpath("//*[@id='search-compare-" + textForItemNo + "']"));

			boolean isItemSelected = SearchResultScreenPage.forCheckBoxToCompare(textForItemNo).isSelected();

			if (isItemSelected) {

				SearchResultScreenPage.forCheckBoxToCompareForClick(textForItemNo);
				Thread.sleep(1000);
				if (j != 5) {
					strItemNoList = strItemNoList + "+" + textForItemNo;
				} else {
					Reporter.log("For " + j + " Items 'Compare button' click =>");
					String strPopUp = SearchResultScreenPage.FiveItemsPopupMessage().getText();
					System.out.println("strMsgPopUp=> " + strPopUp);
					Reporter.log("strMsgPopUp=> " + strPopUp);
					Assert.assertTrue(strPopUp.contains("You've selected the maximum number of items"),
							"You've selected the maximum number of items '" + j + "'");
					Reporter.log("The Message is verified for " + j + " Items Popup");
				}

			}
		}
		return strItemNoList;

	}
}

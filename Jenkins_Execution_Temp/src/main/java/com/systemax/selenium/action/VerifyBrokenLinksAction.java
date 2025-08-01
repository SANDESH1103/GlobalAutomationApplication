package com.systemax.selenium.action;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import com.systemax.selenium.constants.ConstanVerifyBrokenLinks;
import com.systemax.selenium.constants.ConstantCreateAccounts;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.ExcelUtilsVendorData;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SystemaxEmailAccess;
import com.systemax.selenium.utility.WebDrFactory;

public class VerifyBrokenLinksAction extends BaseClass {
	

	public static void VerifyGoogleAdLinks(String sTestCaseName) throws Throwable {

		/** The test case row. */
		int iTestCaseRow = 0;
		// if user is log in then logout that user
		// commonMethodsFunctional.userLogout(driver);

		Reporter.log("Step 1: The Browser launched");

		// wait for page load
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath");

		// filePath = "src/test/resources/testdata/GECWeb2.0_TestData.xlsm";

		// log.debug("The File Path and name of the file is" + filePath);

		ExcelUtils.setExcelFile(filePath, "LoginAtCheckout");
		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantCreateAccounts.Col_TestCaseName);
		System.out.println("iTestCaseRow=> " + iTestCaseRow);

		// String strTestcaseType = "";
		String strTestCase = "";
		// String strCustomerType = "";

		String strReport = "";
		String strTempReport = "";
		boolean googleLinkFlag = true;

		while (iTestCaseRow >= 1) {
			System.out.println("iTestCaseRow=>" + iTestCaseRow);
			// String strTestCase = ExcelUtils.getCellData(iTestCaseRow,
			// ConstanVerifyGoogleAdLinks.Col_TestCaseName);
			System.out.println("The TestCaseName is " + strTestCase);

			if (strTestCase.contains("PROD")) {
				Reporter.log(strTestCase + "::==> ");
				Reporter.log(" ");

				String environmenturl = ExcelUtils.getCellData(iTestCaseRow,
						ConstanVerifyBrokenLinks.Col_EnvironmentURL);

				System.out.println("The Environment URL is " + environmenturl);

				String googleLinks = ExcelUtils.getCellData(iTestCaseRow, ConstanVerifyBrokenLinks.Col_GoogleLinks);

				// String userName = ExcelUtils.getCellData(iTestCaseRow,
				// ConstanVerifyGoogleAdLinks.Col_UserName);
				// String password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstanVerifyGoogleAdLinks.Col_Password);

				// LoginActionPage.driver =
				// Utils.OpenBrowserWithURL(environmenturl);
				// Reporter.log("Step 1:the browser launched With Environment=>
				// " + strTestCase);
				// new BaseClass(driver);

				// commonMethods.logInLink().click();
				// commonMethods.LoginAndContinueClick(userName, password);

				Thread.sleep(1000);

				// List<String> allImages = findAllLinksFromProperty();
				String[] allLinks = {};
				// List<String> finalList = new ArrayList();

				// finalList = new ArrayList();

				String searchCriteria = environmenturl + "," + googleLinks;

				if (!searchCriteria.isEmpty())
					allLinks = searchCriteria.split(",");

				// for (String element : allLinks) {
				// if (element != null) {
				// System.out.println("element=> " + element);
				// finalList.add(element);
				// }

				System.out.println("Total number of links found " + allLinks.length);
				int k = 1;
				String strRespose = null;
				String strFullRespose = null;
				for (String element : allLinks) {
					try {
						strRespose = isLinkBroken(new URL(element));
						strFullRespose = String.valueOf(k) + " : " + strRespose + "      _     URL: " + element;

						System.out.println(strFullRespose);
						Reporter.log(strFullRespose);

						Thread.sleep(500);
						if (!(isLinkBroken(new URL(element)).toString().contains("200"))) {
							strTempReport = strTempReport + strTestCase + "; ";

							System.out.println("Chk=> " + strRespose);

							strReport = " Google_Ad_Links_Broken_At=> " + strTempReport;
							System.out.println("BROKENLINKFOUND");

							googleLinkFlag = false;
						} else {
							// strReport = " GoogleLink_OK_at " + strTempReport;
							System.out.println("NOTFOUNDBROKENLINK");
						}
						k++;
					} catch (Exception exp) {
						System.out.println("At " + element + " Exception occured; " + exp.getMessage());
					}
				}
			}
			Reporter.log(" ");
			iTestCaseRow--;
		}

		Reporter.log(" ");
		System.out.println("Google Ad Broken Links Report=> " + strReport);
		Reporter.log("Google Ad Broken Links  Report=> " + strReport);

		// Send this to email Text
		// String RecepientTOEMailIDS =
		// PropertyLoader.getInstance().getProperty("RecepientTOEMailIDS_GoogleAd");

		if (!googleLinkFlag) {
			// SystemaxEmailAccess objmail = new SystemaxEmailAccess();
			// objmail.sendMail("Urgent_QA_Notification :- Google Ad Broken
			// Links ", strReport, RecepientTOEMailIDS);
		}
		// Assert.assertTrue(googleLinkFlag, "Google Ad Broken Links verified
		// for :: = " + strReport);
	}

	@SuppressWarnings({ "static-access", "unused" })
	public static  void VerifyAllLinksFromPage(String sTestCaseName) throws Throwable {

		/** The test case row. */
		int iTestCaseRow = 0;
		// if user is log in then logout that user
		// commonMethodsFunctional.userLogout(driver);

		Reporter.log("Step 1: The Browser launched");

		// wait for page load
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		String filePath = PropertyLoader.getInstance().getProperty("InputDataFilePath_BROKENURLS");

		// C:\\MSWebSeleniumCoreCucumber\\ms-web-core-selenium-Cucumber\\src\\test\\resources\\testdata\\BrokenURLs.xlsx

		// filePath = "src/test/resources/testdata/GECWeb2.0_TestData.xlsm";

		ExcelUtils.setExcelFile(filePath, "BrokenLinks_MSQA");
		iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName, ConstantCreateAccounts.Col_TestCaseName);
		System.out.println("iTestCaseRow=> " + iTestCaseRow);

		String strReport = "";
		String strTempReport = "";
		String strSubject = "";
		boolean isBrokenLinkFound = false;
		ArrayList<String> brokenResponses = new ArrayList<String>();
		ArrayList<String> brokenURLS = new ArrayList<String>();
		// List<WebElement> BrokenURLS = new ArrayList();
		// List<WebElement> NormalURLS = new ArrayList();
		List<String> WorkingURLS = new ArrayList<String>();

		while (iTestCaseRow >= 1) {

			String strTestCase = ExcelUtils.getCellData(iTestCaseRow, ConstanVerifyBrokenLinks.Col_TestCaseName);

			if (strTestCase.contains("USA_MSQA")) {
				System.out.println("iTestCaseRow=>" + iTestCaseRow);
				System.out.println("The TestCaseName is " + strTestCase);

				Reporter.log(" ");

				String environmenturl = ExcelUtils.getCellData(iTestCaseRow,
						ConstanVerifyBrokenLinks.Col_EnvironmentURL);

				// environmenturl = "https://uatgecmsus.systemax.com/sdfsdf";
				System.out.println("The Environment URL is " + environmenturl);

				getInstance().getDriver().get(environmenturl);

				// String brokenLinks = ExcelUtils.getCellData(iTestCaseRow,
				// ConstanVerifyGoogleAdLinks.Col_GoogleLinks);

				// String userName = ExcelUtils.getCellData(iTestCaseRow,
				// ConstanVerifyBrokenLinks.Col_UserName);
				// String password = ExcelUtils.getCellData(iTestCaseRow,
				// ConstanVerifyBrokenLinks.Col_Password);

				// Reporter.log("Login to Site...");
				// accessVendorData2.click_Login_MyAccount_CommonLink();
				//
				// accessVendorData2.click_Popup_Login_button();
				//
				// // wait for page load
				// commonMethods.waitForPageLoaded(SeleniumContext.getWebdriver());
				//
				// accessVendorData2.enterUserCredentialsAndSignIn(userName,
				// password);

				Thread.sleep(1000);
				String linksCount = "0";
				List<WebElement> allLinksOnPage = findAllLinks();
				linksCount = "Total number of links =  " + allLinksOnPage.size();

				int k = 1;
				String strResponse = null;
				String strFullResponse = null;
				// List BrokenURLS = new ArrayList();
				// List NormalURLS = new ArrayList();
				for (WebElement element : allLinksOnPage) {
					try {
						strResponse = isLinkBroken(new URL(element.getAttribute("href")));

						Thread.sleep(200);
						// String.valueOf(k) + " : " +
						strFullResponse = strResponse;
						// + " _ URL:=> " + element.getAttribute("href");

						// System.out.println(strFullResponse);
						// Reporter.log(strFullResponse);

						// String strResponse2 = isLinkBodyContains_404(new
						// URL(element.getAttribute("href")));
						// System.out.println("strResponse2=> " + strResponse2);

						Thread.sleep(200);

						if (strFullResponse.toString().contains("ERROR404")) {
							System.out.println(" ERROR404 => " + strFullResponse);
							Reporter.log(" ERROR404=> " + strFullResponse);
						}
						if (strFullResponse.toString().contains("404")) {
							System.out.println(" 404 => " + strFullResponse);
							Reporter.log(" 404=> " + strFullResponse);
						}
						if (strFullResponse.toString().contains("Oops! Sorry")) {
							System.out.println("Oops! Sorry! => " + strFullResponse);
							Reporter.log("Oops! Sorry!=> " + strFullResponse);
						}

						if (strFullResponse.toString().contains("200")
								&& !strFullResponse.toString().contains("STATIC_FOUND")) {

							// strReport = " Link_OK_at " + strTempReport;
							// System.out.println("NOTFOUNDBROKENLINK");

							WorkingURLS.add(strFullResponse);

							// System.out.println("Good URL's Response=> " +
							// strFullRespose);
							// Reporter.log("Good URL's Response=> " +
							// strFullRespose);

						} else {

							System.out.println("BROKEN_LINK_FOUND");
							strTempReport = strTempReport + strTestCase + "; ";
							// System.out.println("BrokenURL's Response=> " +
							// strFullRespose);
							// Reporter.log("BrokenURL's Response=> " +
							// strFullRespose);
							// strReport = " Links_Broken_At=> " +
							// strTempReport;
							brokenResponses.add("BROKENRESPONSES╧" + strFullResponse);
							brokenURLS.add("BROKENLINK╧" + element.getAttribute("href"));

							// All(index, c)
							// .add(
							// ).add(strFullRespose);
							strSubject = strTestCase;
							isBrokenLinkFound = true;
						}

						k++;
					} catch (Exception exp) {
						System.out.println("Counter k" + k + " At " + element.getAttribute("href")
								+ " Exception occured; " + exp.getMessage());
					}
				}
				Reporter.log(" ");
				System.out.println(linksCount);
				Reporter.log(linksCount);
				Reporter.log("Page Link=> " + environmenturl);
				Reporter.log(" ");
				int a = 1;
				Reporter.log("Broken URL's=> ");
				for (String element : brokenResponses) {
					System.out.println(String.valueOf(a) + " : " + element);
					Reporter.log(String.valueOf(a) + " : " + element);
					a++;
				}
				Reporter.log(" ");
				int b = 1;
				// Reporter.log("Working URL's=> ");
				for (String element : WorkingURLS) {
					// System.out.println(String.valueOf(b) + " : " + element);
					// Reporter.log(String.valueOf(b) + " : " + element);
					b++;
				}

				// AccessVendorDataAction.SearchBrokenLinks(1,
				// "NEWURL_environment", brokenLinksList);

				System.out.println("WorkingURLS.size() =>  + " + WorkingURLS.size());
				SearchBrokenLinks(b, environmenturl, brokenResponses, brokenURLS);

				brokenResponses.clear();
				WorkingURLS.clear();
			}

			Reporter.log(" ");
			iTestCaseRow--;
		}

		Reporter.log(" ");
		System.out.println("Broken Links Report=> " + strReport);
		// Reporter.log("Broken Links Report=> " + strReport);

		// Send this to email Text
		String RecepientTOEMailIDS = PropertyLoader.getInstance().getProperty("RecepientTOEMailIDS_MSQA");

		if (isBrokenLinkFound) {
			SystemaxEmailAccess objmail = new SystemaxEmailAccess();
			objmail.sendMail("Broken Links @ " + strSubject + "", strTempReport, RecepientTOEMailIDS);
		}
	}

	public static  String isLinkBroken(URL url) throws Exception {
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		System.out.println("timestamp=> " + timestamp);
		String response = "";

		String response_IsError_Exist = "";
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		try {
			connection.connect();
			response = connection.getResponseMessage();

			int responseCode = connection.getResponseCode();
			InputStream inputStream;

			if (200 <= responseCode && responseCode <= 299) {
				inputStream = connection.getInputStream();
			} else {
				inputStream = connection.getErrorStream();
			}

			BufferedReader in = new BufferedReader(new InputStreamReader(inputStream));

			StringBuilder responseNew = new StringBuilder();
			String currentLine;

			while ((currentLine = in.readLine()) != null) {
				// System.out.println(currentLine);
				responseNew.append(currentLine);
			}

			in.close();

			if (responseNew.toString().contains("ERROR404")) {
				response_IsError_Exist = "STATIC_FOUND";
			} else

			// if (responseNew.toString().contains("404")) {
			// response_IsError_Exist = "404_FOUND";
			// } else

			if (responseNew.toString().contains("Oops! Sorry")) {
				response_IsError_Exist = "PAGE_NOT_FOUND";
			} else {
				response_IsError_Exist = "STATICPAGE_NOT_FOUND";
			}

			inputStream.close();
			connection.disconnect();

			// if (responseNew.toString().contains("404") ||
			// responseNew.toString().contains("ERROR404")
			// || responseNew.toString().contains("Oops! Sorry! Page Cannot Be
			// Found")) {

			return response + " " + String.valueOf(connection.getResponseCode()) + " " + timestamp + " "
					+ response_IsError_Exist;
		} catch (

		Exception exp) {
			return exp.getMessage();
		}
	}

	public  String isLinkBodyContains_404(URL url) throws Exception {
		String response_Of_404_Exist = "";
		// InputStream inputStream;
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		try {
			connection.connect();

			int responseCode = connection.getResponseCode();
			InputStream inputStream;

			if (200 <= responseCode && responseCode <= 299) {
				inputStream = connection.getInputStream();
			} else {
				inputStream = connection.getErrorStream();
			}

			BufferedReader in = new BufferedReader(new InputStreamReader(inputStream));

			StringBuilder responseNew = new StringBuilder();
			String currentLine;

			while ((currentLine = in.readLine()) != null)
				responseNew.append(currentLine);

			in.close();

			if (responseNew.toString().contains("404")) {

				response_Of_404_Exist = "404_FOUND";

			} else {
				response_Of_404_Exist = "404_NOT_FOUND";
			}

			connection.disconnect();
			return response_Of_404_Exist.toString();

			// return response + " " +
			// String.valueOf(connection.getResponseCode()) + " " + timestamp +
			// " ";
		} catch (Exception exp) {
			return exp.getMessage();
		}
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static  List<WebElement> findAllLinks() {
		List<WebElement> elementList = new ArrayList();
		// List<WebElement> elementList2 = new ArrayList();
		// List<WebElement> elementList3 = new ArrayList();
		// List<WebElement> elementList4 = new ArrayList();
		//
		// List<WebElement> finalListx = new ArrayList();

		ArrayList finalList = new ArrayList();
		// ArrayList finalList2 = new ArrayList();

		try {

			elementList = getInstance().getDriver().findElements(By.tagName("a"));

			@SuppressWarnings("unused")
			int a = 0;
			for (WebElement element : elementList) {
				// if (element.getText().equalsIgnoreCase("Contact Us")) {
				// System.out.println(a + " getText=> " + element.getText());
				// }

				if (element.getAttribute("href") != null) {
					// System.out.println("element=> " + a + " " +
					// element.getAttribute("href"));

					String strLink = element.getAttribute("href").toString().trim();

					if (!strLink.isEmpty()) {
						finalList.add(element);
					}
				}
				a++;
			}
			System.out.println("finalList=> " + finalList.size());

			// System.out.println("finalList=> " + finalListx.size());

		} catch (

		Exception exp) {
			// return exp.getMessage();
			System.out.println(exp.getMessage());
		}
		// return finalListx;
		return finalList;

	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public  ArrayList findAllLinksFromProperty() {

		ArrayList finalList = new ArrayList();
		try {
			finalList = new ArrayList();
			String[] allLinks = {};

			String searchCriteria = "https://www.globalindustrial.com" + ","
					+ PropertyLoader.getInstance().getProperty("PRODGoogleAdErrorLinks");

			if (!searchCriteria.isEmpty())
				allLinks = searchCriteria.split(",");

			for (String element : allLinks) {
				if (element != null) {
					System.out.println("element=> " + element);
					finalList.add(element);
				}
			}
		} catch (Exception exp) {

			System.out.println(exp.getMessage());
		}
		return finalList;
	}

	@SuppressWarnings("unused")
	public static  void Search_Verify_BrokenLinks_From_Page(String URL_Link) throws Throwable {

		// String strReport = "";
		String strTempReport = "";
		String strSubject = "";
		boolean isBrokenLinkFound = false;
		ArrayList<String> brokenResponses = new ArrayList<String>();
		ArrayList<String> brokenURLS = new ArrayList<String>();
		// List<WebElement> BrokenURLS = new ArrayList();
		// List<WebElement> NormalURLS = new ArrayList();
		List<String> WorkingURLS = new ArrayList<String>();

		// while (iTestCaseRow >= 1) {

		String strTestCase = URL_Link;
		String environmenturl = URL_Link;

		// environmenturl = "https://uatgecmsus.systemax.com/sdfsdf";
		System.out.println("The Environment URL/Link is " + environmenturl);

		Thread.sleep(1000);
		String linksCount = "0";
		List<WebElement> allLinksOnPage = findAllLinks();
		linksCount = "Total number of links =  " + allLinksOnPage.size();

		int k = 1;
		String strResponse = null;
		String strFullResponse = null;
		// List BrokenURLS = new ArrayList();
		// List NormalURLS = new ArrayList();
		for (WebElement element : allLinksOnPage) {
			try {
				strResponse = isLinkBroken(new URL(element.getAttribute("href")));

				Thread.sleep(200);
				// String.valueOf(k) + " : " +
				strFullResponse = strResponse + "      _     URL:=> " + element.getAttribute("href");

				// System.out.println(strFullResponse);
				// Reporter.log(strFullResponse);

				// String strResponse2 = isLinkBodyContains_404(new
				// URL(element.getAttribute("href")));
				// System.out.println("strResponse2=> " + strResponse2);

				Thread.sleep(400);

				// if (strFullResponse.toString().contains("ERROR404")) {

				if (strFullResponse.toString().contains("ERROR404")) {

					System.out.println("ERROR404 ' => " + strFullResponse);
					Reporter.log(" ERROR404 '=> " + strFullResponse);
				}

				if (strFullResponse.toString().contains("pagenotfound")) {

					System.out.println(" Found'pagenotfound' => " + strFullResponse);
					Reporter.log(" Found'pagenotfound'=> " + strFullResponse);
				}
				if (strFullResponse.toString().contains("404 Not Found")) {
					System.out.println(" 404 Not Found => " + strFullResponse);
					Reporter.log(" 404 Not Found=> " + strFullResponse);
				}
				if (strFullResponse.toString().contains("Oops! Sorry!")) {
					System.out.println("Oops! Sorry! => " + strFullResponse);
					Reporter.log("Oops! Sorry!=> " + strFullResponse);
				}

				if (strFullResponse.toString().contains("200")
						&& !strFullResponse.toString().contains("STATIC_FOUND")) {

					// strReport = " Link_OK_at " + strTempReport;
					// System.out.println("NOTFOUNDBROKENLINK");

					WorkingURLS.add(strFullResponse);

					// System.out.println("Good URL's Response=> " +
					// strFullRespose);
					// Reporter.log("Good URL's Response=> " +
					// strFullRespose);

				} else {

					System.out.println("BROKEN_LINK_FOUND");
					strTempReport = strTempReport + strTestCase + "; ";
					// System.out.println("BrokenURL's Response=> " +
					// strFullRespose);
					// Reporter.log("BrokenURL's Response=> " +
					// strFullRespose);
					// strReport = " Links_Broken_At=> " +
					// strTempReport;
					brokenResponses.add("BROKENRESPONSES╧" + strFullResponse);
					brokenURLS.add("BROKENLINK╧" + element.getAttribute("href"));

					// All(index, c)
					// .add(
					// ).add(strFullRespose);
					strSubject = strTestCase;
					isBrokenLinkFound = true;
				}
				k++;
			} catch (Exception exp) {
				System.out.println("Counter k" + k + " At " + element.getAttribute("href") + " Exception occured; "
						+ exp.getMessage());
			}
		}
		Reporter.log(" ");
		System.out.println(linksCount);
		Reporter.log(linksCount);
		Reporter.log("Page Link=> " + environmenturl);
		Reporter.log(" ");
		int a = 1;
		Reporter.log("Broken URL's=> ");
		for (String element : brokenResponses) {
			System.out.println(String.valueOf(a) + " : " + element);
			Reporter.log(String.valueOf(a) + " : " + element);
			a++;
		}
		Reporter.log(" ");
		int b = 1;
		// Reporter.log("Working URL's=> ");
		for (String element : WorkingURLS) {
			// System.out.println(String.valueOf(b) + " : " + element);
			// Reporter.log(String.valueOf(b) + " : " + element);
			b++;
		}

		// AccessVendorDataAction.SearchBrokenLinks(1, "NEWURL_environment",
		// brokenLinksList);

		System.out.println("WorkingURLS.size() =>  + " + WorkingURLS.size());
		SearchBrokenLinks(b, environmenturl, brokenResponses, brokenURLS);

		brokenResponses.clear();
		WorkingURLS.clear();
		// }

		Reporter.log(" ");
		// iTestCaseRow--;
	}

	public static  void SearchBrokenLinks(int iTestCaseRow, String tempLink, ArrayList<String> tempResponses,
			ArrayList<String> tempBrokenlinks) throws Throwable {

		ArrayList<String> productIdList = new ArrayList<String>();
		ArrayList<String> remarkList = new ArrayList<String>();
		// ArrayList<String> productTitleList = new ArrayList<String>();
		// ArrayList<String> featureLinkList = new ArrayList<String>();

		String[] arraySearchElements = {};
		String criteria = null;
		String SearchElement = null;
		// String pre = "\n";
		int intListLength = 0;
		int Count = 1;
		@SuppressWarnings("unused")
		String MailURL = "";
		@SuppressWarnings("unused")
		String strRemark = " ";
		// String strProductIdLink = "";
		// remarkList

		MailURL = "https://uatgecmsus.systemax.com";

		criteria = "5101A10";
		criteria = "788531,7451A5,7531";
		criteria = "7451A1";
		criteria = "5306A10";
		criteria = "7507S";

		criteria = "https://uatgecmsus.systemax.com,https://uatgecmsus.systemax.com/t/building-supplies";

		criteria = tempLink;

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			productIdList.add("WEBLINK╧" + SearchElement);

			Reporter.log(k + ". Searching for Broken links in WEBLINK  ..." + SearchElement);
			// String finalURL = MailURL.concat(SearchElement);

			// String finalURL = SearchElement;

			//
			// if (SeleniumContext.getWebdriver() == null) {
			// // Utils.OpenBrowserWithURL(finalURL);
			//
			// SeleniumContext.getWebdriver().get(finalURL);
			//
			// // commonMethods.openUniqueBrowser(finalURL);
			// System.out.println("Website Launched successfully");
			// } else {
			// SeleniumContext.getWebdriver().get(finalURL);
			// System.out.println(finalURL + " URL Launched successfully");
			// }

			boolean isPageNotFoundError = false;

			// commonMethods.waitTillElementIsVisible(AccessVendorDataPage.driver,
			// "xpath==//*[@class='productView-product-sku']", 1);
			Reporter.log(" ");

			if (isPageNotFoundError) {
				// *[@class='page-heading']
				// 404 Error - Page not found
				strRemark = "404-PNF";
				// break breakError;

				// scrollTo
			} else {
				// ================================= Data Collection Start
				// =======########==== Data Collection ProductId Start 1
				// *[@class='productView-product-sku']
				// strProductIdLink =
				// AccessVendorDataPage.productIdSKULink().getText().toString();

				// System.out.println(k + ". " + "ProductId => " +
				// strProductIdLink);
				// Reporter.log(k + ". " + "ProductId => " + strProductIdLink);

				// productIdList.add("PART NUMBER╧" + strProductIdLink);
				// =======########==== Data Collection ProductId End 1
			}

			remarkList.add("REMARK╧" + "pg_Remark");

			// if (SearchElement.equalsIgnoreCase(SearchElement)) {
			//
			// Reporter.log("Broken Links are ...");
			//
			// // =======########==== Data Collection ProductTitle Start 1
			// // String strProductDescValue =
			// // AccessVendorDataPage.productIdTitle().getText().toString();
			//
			// String strProductDescValue = "";
			// String strPrintProductDesc = k + ". " + "ProductDesc=> " +
			// strProductDescValue;
			//
			// System.out.println(strPrintProductDesc);
			// Reporter.log(strPrintProductDesc);
			//
			// productTitleList.add("Broken link is ╧" + strProductDescValue);
			//
			// }

			@SuppressWarnings({ "rawtypes", "unchecked" })
			Map<Integer, List<String>> mapLists = new HashMap();
			mapLists.put(1, productIdList);
			mapLists.put(2, remarkList);
			mapLists.put(3, tempResponses);
			mapLists.put(4, tempBrokenlinks);
			// mapLists.put(4, featureLinkList);

			ExcelUtilsVendorData.setCellDataToFinalForBrokenLinks(mapLists);

			// ExcelUtilsVendorData.setCellDataToFinal(productIdList,
			// mateSpecLinkList);

			// ExcelUtilsVendorData.setCellData("Fail", iTestCaseRow, 3);

			productIdList.clear();
			remarkList.clear();
			// productTitleList.clear();
			// featureLinkList.clear();

			strRemark = "";

			Count = Count + k;
			System.out.println("Data Extraction Item No=>  " + k);
			System.out.println("Total no of verified Item(s) =>  " + k + " /Out of " + intListLength);
			Reporter.log("Data Extraction Item No=>  " + k);
			Reporter.log("Total no of verified Item(s) =>  " + k + " /Out of " + intListLength);

			// AccessVendorDataPage.driver.navigate().back();
		}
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
}

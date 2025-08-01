package com.systemax.selenium.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import com.systemax.selenium.utility.ExcelUtilsVendorData;
import com.systemax.selenium.utility.WebDrFactory;

public class AccessVendorDataAction  {

	/** The i test case row. */
	// private int iTestCaseRow;

	public AccessVendorDataAction() {
	

	}

	static boolean SearchTitle = false;
	// static boolean SearchTitleSavedForLater = false;
	static String getItem = null;
	public static String cartLst = null;

	public static void accessVendorData2(int iTestCaseRow) throws Throwable {

		ArrayList<String> productIdList = new ArrayList<String>();
		ArrayList<String> remarkList = new ArrayList<String>();
		ArrayList<String> productTitleList = new ArrayList<String>();
		// ArrayList<String> featureLinkList = new ArrayList<String>();

		String[] arraySearchElements = {};
		String criteria = null;
		String SearchElement = null;
		// String pre = "\n";
		int intListLength = 0;
		int Count = 1;
		@SuppressWarnings("unused")
		String MailURL = "";
		String strRemark = " ";
		// String strProductIdLink = "";
		// remarkList

		MailURL = "https://uatgecmsus.systemax.com";

		// criteria = PropertyLoader.getInstance().getProperty(ItemList);
		// criteria = "7538,7533,7534,7535,7536";
		// criteria = "7538,7533 ";
		// criteria = "7538,7533,7534";
		// criteria = "7451AC,7536,7538,7534";
		criteria = "7531,7538,7533,7534,7535,7536,7712,7440,7440S,7441,7442,7425,7436,7448,7472,7496,7448L,7472L,744850,7448L50,7451A,7451C,7451AC,7452AC,7451A1,7451A5,7451A10,7451C1,7451C5,7451C10,7393,7393S,7393W,7393P,7393S1,7435H,7414P,7414SS,7402,7403,74942,74946,749485,84202D3,84202D4,84202D8FT,84202D10,84202DC3,84202DC4,8438C23,84202DC,84202DC8,7427,742808,742810,742712,74373FT,7437,7438,743808,743810,743820,7410M,7444,744410,7493A,7493B1,7432,7434S,7429SS,7429SSK,7395C,7395E,8021FN3X,8026,8026X/2X,8031S,8031M,8031L,8031XL,8035S,8035M,8035L,8035XL,8042,8039S,8039M,8039L,8039XL,7094XS,7094S,7094M,7094L,7094XL,70942X,70943X,70944X,7095XS,7095S,7095M,7095L,7095XL,7095XX,70953X,70954X,5306A10,5101A10,5102A10,5302A10,5310A1,5310A5,5309A10,5303A10,5104A5,5106A5,5027F,5027F15,5105A5,5107A5,5307A1,5307A10,5308A1,5308A10,5331A1,5331A5,5029B,5029B10,5030A,5030A10,5029C,5031A,5027E,5032A,5027B,5027B10,5329A5,5329A25,5330A5,5330A25,7505,7500,7504,7510,7505S,7500S,7504S,7507S,7508S,7509S,7275,7291A,7286B,7421,8208,7275LC,6050128,6050228W,6050328R,6050428WR,605047,6500128,6500244,6500728,6500844,6500321,6500433,6500545,6500657,6501528,6501644,651101U,651102,651104,651106,6512028VH,65135VH,65101DU,65102DR,65105D,65106M,65105DP5,65012F,650124MH,65020BFZ,65020BFS,65030CFZ,65030CFS,65040CMZ,65040CMS,65050CRZ,65050CRS,65060FMZ,65060FMS,65070WMZ,65070WMS,65080SCZ,65080SCS,7281,7281S,7281SS,7281DG,7281DS,7297S,7298,7298S,7293M,7295M,83909SP1,83909SP3,83909SP5,83909SP6,83909TP1,83909TP3,83909TP5,83909TP6,72706SA3,72706SA5,72706SA6,72706SB2,72706SB4,72706SB5,72706SB6,72706SG6,72706TB2,72706TB3F,72706TB4,72706TH1,72706TH3,72706TH5,82706SA1,82706SA2,82706SA3,82706SA4,82706SB2,82706SB3,82706SB4,82706SB5,82706SB6,82706SG6,82706TB1,82706TB2,82706TB3F,82706TB4,82706TB6,74709SA8,74709SG8,82709SA1,82709SA3,82709SA4,82709SA5,82709TB1,82709TB3,82709TB4,82709TB5,72906SC1,72906SC3,72906SC5,72906SC6,72906TB1,72906TB3,72906TB5,72906TB6,60230A,60260A,60280A,602100A,620020,620030,620040,620050,620060,620070,620080,620090,620100,620110,620120,620130,620140,620150,620160,620170,620180,620190,620200,620210,620220,620230,620240,620250,620260,620270,620280,620290,620300,620310,620320,620330,6033012,6033018,6033024,6036012,6036018,6036024,6038012,6038018,6038024,60310012,60310018,60310024,62100A,62101B,62102C,62103D,62111A,62201EA,62202S,62203C,62204D,62205T,603012K,603018K,603024K,630042P,8592A,8595RA,8596A,9103JK";
		criteria = "5101A10,5102A10,5302A10,5310A1,5310A5,5309A10,5303A10,5104A5,5106A5,5027F,5027F15,5105A5,5107A5,5307A1,5307A10,5308A1,5308A10,5331A1,5331A5,5029B,5029B10,5030A,5030A10,5029C,5031A,5027E,5032A,5027B,5027B10,5329A5,5329A25,5330A5,5330A25,7505,7500,7504,7510,7505S,7500S,7504S,7507S,7508S,7509S,7275,7291A,7286B,7421,8208,7275LC,6050128,6050228W,6050328R,6050428WR,605047,6500128,6500244,6500728,6500844,6500321,6500433,6500545,6500657,6501528,6501644,651101U,651102,651104,651106,6512028VH,65135VH,65101DU,65102DR,65105D,65106M,65105DP5,65012F,650124MH,65020BFZ,65020BFS,65030CFZ,65030CFS,65040CMZ,65040CMS,65050CRZ,65050CRS,65060FMZ,65060FMS,65070WMZ,65070WMS,65080SCZ,65080SCS,7281,7281S,7281SS,7281DG,7281DS,7297S,7298,7298S,7293M,7295M,83909SP1,83909SP3,83909SP5,83909SP6,83909TP1,83909TP3,83909TP5,83909TP6,72706SA3,72706SA5,72706SA6,72706SB2,72706SB4,72706SB5,72706SB6,72706SG6,72706TB2,72706TB3F,72706TB4,72706TH1,72706TH3,72706TH5,82706SA1,82706SA2,82706SA3,82706SA4,82706SB2,82706SB3,82706SB4,82706SB5,82706SB6,82706SG6,82706TB1,82706TB2,82706TB3F,82706TB4,82706TB6,74709SA8,74709SG8,82709SA1,82709SA3,82709SA4,82709SA5,82709TB1,82709TB3,82709TB4,82709TB5,72906SC1,72906SC3,72906SC5,72906SC6,72906TB1,72906TB3,72906TB5,72906TB6,60230A,60260A,60280A,602100A,620020,620030,620040,620050,620060,620070,620080,620090,620100,620110,620120,620130,620140,620150,620160,620170,620180,620190,620200,620210,620220,620230,620240,620250,620260,620270,620280,620290,620300,620310,620320,620330,6033012,6033018,6033024,6036012,6036018,6036024,6038012,6038018,6038024,60310012,60310018,60310024,62100A,62101B,62102C,62103D,62111A,62201EA,62202S,62203C,62204D,62205T,603012K,603018K,603024K,630042P,8592A,8595RA,8596A,9103JK";

		criteria = "5101A10";
		criteria = "788531,7451A5,7531";
		criteria = "7451A1";
		criteria = "5306A10";
		criteria = "7507S";

		criteria = "https://uatgecmsus.systemax.com,https://uatgecmsus.systemax.com/t/building-supplies";

		if (!criteria.isEmpty())
			arraySearchElements = criteria.split(",");

		intListLength = arraySearchElements.length;

		for (int k = 0; k < intListLength; k++) {
			SearchElement = arraySearchElements[k];

			productIdList.add("WEBLINK╧" + SearchElement);

			Reporter.log(k + ". Searching for Broken links in WEBLINK  ..." + SearchElement);
			// String finalURL = MailURL.concat(SearchElement);

			String finalURL = SearchElement;

//			if (BaseClass.driver == null) {
//				// Utils.OpenBrowserWithURL(finalURL);
//
//				BaseClass.driver.get(finalURL);
//
//				// CommonMethods.openUniqueBrowser(finalURL);
//				System.out.println("Website Launched successfully");
//			} else {
//				BaseClass.driver.get(finalURL);
//				System.out.println(finalURL + " URL Launched successfully");
//			}

			// Thread.sleep(500);

			// boolean isPageNotFoundError =
			// CommonMethods.waitTillElementIsVisible(BaseClass.driver,
			// "xpath==//*[@class='page'] //*[@class='page-heading']", 1);

			boolean isPageNotFoundError = false;

			// CommonMethods.waitTillElementIsVisible(AccessVendorDataPage.driver,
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

			remarkList.add("REMARK╧" + strRemark);

			if (SearchElement.equalsIgnoreCase(SearchElement)) {

				Reporter.log("Broken Links are ...");

				// =======########==== Data Collection ProductTitle Start 1
				// String strProductDescValue =
				// AccessVendorDataPage.productIdTitle().getText().toString();

				String strProductDescValue = "";
				String strPrintProductDesc = k + ". " + "ProductDesc=> " + strProductDescValue;

				System.out.println(strPrintProductDesc);
				Reporter.log(strPrintProductDesc);

				productTitleList.add("Broken link is ╧" + strProductDescValue);

			}

			@SuppressWarnings({ "rawtypes", "unchecked" })
			Map<Integer, List<String>> mapLists = new HashMap();
			mapLists.put(1, productIdList);
			mapLists.put(2, remarkList);
			mapLists.put(3, productTitleList);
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

	public static void SearchBrokenLinks(int iTestCaseRow, String tempLink, ArrayList<String> tempResponses,
			ArrayList<String> tempBrokenlinks) throws Throwable {

		ArrayList<String> productIdList = new ArrayList<String>();
		ArrayList<String> remarkList = new ArrayList<String>();
		// ArrayList<String> productTitleList = new ArrayList<String>();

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
			// if (BaseClass.driver == null) {
			// // Utils.OpenBrowserWithURL(finalURL);
			//
			// BaseClass.driver.get(finalURL);
			//
			// // CommonMethods.openUniqueBrowser(finalURL);
			// System.out.println("Website Launched successfully");
			// } else {
			// BaseClass.driver.get(finalURL);
			// System.out.println(finalURL + " URL Launched successfully");
			// }

			boolean isPageNotFoundError = false;

			// CommonMethods.waitTillElementIsVisible(AccessVendorDataPage.driver,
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

}

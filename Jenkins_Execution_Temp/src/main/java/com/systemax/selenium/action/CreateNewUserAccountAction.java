package com.systemax.selenium.action;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantCreateAccounts;
import com.systemax.selenium.constants.ConstantCreateAccounts_N24;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.CreateNewUserAccountPage;
import com.systemax.selenium.page.LoginGecWebPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;

import com.systemax.selenium.utility.WebDrFactory;

public class CreateNewUserAccountAction  extends BaseClass{

	/** The methodeName. */
	private static String methodeName = "";

	// public static void CreateAccountWithValidInputs(String sTestCaseName) throws
	// Throwable {
	// try {
	// /** The test case row. */
	// int iTestCaseRow;
	// // if user is log in then logout that user
	// // CommonMethodsFunctional.userLogout(getInstance().getDriver());
	//
	// Reporter.log("The Browser launched");
	//
	// // wait for page load
	// CommonMethods.waitForPageLoaded(getInstance().getDriver());
	//
	// String filePath =
	// PropertyLoader.getInstance().getProperty("InputDataFilePath");
	// Log.debug("The File Path and name of the file is" + filePath);
	//
	// // try {
	// ExcelUtils.setExcelFile(filePath, "CreateAccounts");
	// iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName,
	// ConstantCreateAccounts.Col_TestCaseName);
	// System.out.println("iTestCaseRow=> " + iTestCaseRow);
	//
	// String strTestcaseType = ExcelUtils.getCellDataInt(iTestCaseRow,
	// ConstantCreateAccounts.Col_TestCaseType);
	// String strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow,
	// ConstantCreateAccounts.Col_CustomerType);
	//
	// iTestCaseRow = ExcelUtils.getRowContains(sTestCaseName,
	// ConstantCreateAccounts.Col_TestCaseName);
	// Log.debug(("iTesrCaseRow1=" + iTestCaseRow));
	//
	// CreateAccountWithValidInputs(iTestCaseRow, strCustomerType,
	// strTestcaseType);
	//
	// // } catch (Throwable e) {
	// // // TODO Auto-generated catch block
	// // e.printStackTrace();
	// // }
	//
	// } catch (Exception e) {
	// // TODO Auto-generated catch block
	// // e.printStackTrace();
	//
	// logErrorToReporter();
	// Reporter.log("Failure cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.createAccount.verifyHeaderAndURLError"));
	// Log.error("Failure cause : "
	// +
	// PropertyLoader.getInstance().getProperty("account.createAccount.verifyHeaderAndURLError"));
	// Assert.fail();
	// }
	// }

	public static void CreateMultipleAccounts_WithValidInputs_Sample(String sTestCaseName, String Bro) {

		Reporter.log("Pg testNG Brower is in page  Normal;  => " + Bro + "getInstance().getDriver()=> " + getInstance().getDriver());

		getInstance().getDriver().findElement(By.xpath(
				"//*[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-formControl MuiInputBase-adornedEnd MuiOutlinedInput-adornedEnd']/input"))
				.sendKeys("air");

		getInstance().getDriver().findElement(By.xpath(
				"//*[@class='MuiInputBase-input MuiOutlinedInput-input MuiInputBase-inputAdornedEnd MuiOutlinedInput-inputAdornedEnd']/../button"))
				.click();

	}

	public static HashMap<String, String> CreateAccountWithValidInputs(int iTestCaseRow, String strCustomerType,
			String strTestcaseType) throws Throwable {

		@SuppressWarnings("unused")
		String itemKey;
		String strIndustryClass = "";
		// try {
		itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_SearchKey);
		HashMap<String, String> accountDetails = new HashMap<>();
		String emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_EmailID);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Password);
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Zip);

		if (!ConstantMain.Is_CA_Locale) {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_SearchKey_QA);
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_EmailID_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Password_QA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Zip_QA);
		} else {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_SearchKey_QA_CA);
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_EmailID_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Password_QA_CA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Zip_QA_CA);
		}

		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_LastName);
		String selectCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_CustomerType);
		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_CompanyName);
		String phoneNo = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_PhoneNumber);
		String Extention = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Extension);
		// String streetAddress1 = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantCreateAccounts.Col_Street1);
		String streetAddress2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Street2);

		CommonMethods.handling_OfferActivation_Frame_lowTimeNew();

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		LoginGecWebAction.click_Popup_CreateAccount_Button();

		// wait for page load
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		String strRandom = CommonMethods.getPlaneRandomString(4);
		firstName = firstName + "" + strRandom;
		accountDetails.put("firstname", firstName);
		String strRandomstring = "TestAuto" + strRandom + CommonMethods.getCurrentDateTimeMMDDHHMMSS() + "MS" + "";
		emailId = strRandomstring + emailId;
		accountDetails.put("emailid", emailId);
		CreateNewUserAccountPage.enter_FirstName(firstName);
		CreateNewUserAccountPage.enter_LastName(lastName);
		CreateNewUserAccountPage.enter_EmailID(emailId);
		CreateNewUserAccountPage.enter_Password(password);
		CreateNewUserAccountPage.enter_confirmedPassword(password);

		CreateNewUserAccountPage.click_ProceedButton();

		boolean IsCustomerTypeListBoxExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.selectCustomerTypeLisbox")));

		Assert.assertTrue(IsCustomerTypeListBoxExist, "At UserCreation page, CustomerTypeListBox Found on page ");

		String customerTypeListBox = PropertyLoader.getInstance()
				.getProperty("account.createAccount.selectCustomerTypeLisbox");

		String customerTypePreElementItem = PropertyLoader.getInstance()
				.getProperty("account.createAccount.selectedCustomerType.preElementItem");
		String customerTypePostElementItem = PropertyLoader.getInstance()
				.getProperty("account.createAccount.selectedCustomerType.postElementItem");

		Select_CustomerType(customerTypeListBox, customerTypePreElementItem, customerTypePostElementItem,
				selectCustomerType);

		if (selectCustomerType.equalsIgnoreCase("Business")) {

			// String selectIndustryType = "Apparel";
			String industryListBox = "";
			String industryPreElementItem = "";
			String industryPostElementItem = "";
			// if (!ConstantMain.Is_CA_Locale) {
			industryListBox = PropertyLoader.getInstance()
					.getProperty("account.createAccount.selectIndustryTypeLisbox");

			industryPreElementItem = PropertyLoader.getInstance()
					.getProperty("account.createAccount.selectIndustry.preElementItem");
			industryPostElementItem = PropertyLoader.getInstance()
					.getProperty("account.createAccount.selectIndustry.postElementItem");
			// } else {
			// industryListBox = PropertyLoader.getInstance()
			// .getProperty("account.createAccount.selectIndustryTypeLisboxCa");
			//
			// industryPreElementItem = PropertyLoader.getInstance()
			// .getProperty("account.createAccount.selectIndustry.preElementItemCa");
			// industryPostElementItem = PropertyLoader.getInstance()
			// .getProperty("account.createAccount.selectIndustry.postElementItemCa");
			// }
			strIndustryClass = Select_IndustryType(industryListBox, industryPreElementItem, industryPostElementItem);
			accountDetails.put("industryclass", strIndustryClass);
			CreateNewUserAccountPage.enter_CompanyName(companyName);

		} else {

			System.out.println("chk");

			CreateNewUserAccountPage.checkBox_ConsumerBillingAddressRadio("Home");

		}

		CreateNewUserAccountPage.enter_PhoneNumber(phoneNo);
		CreateNewUserAccountPage.enter_Extension(Extention);
		CreateNewUserAccountPage.enter_Streetline(streetAddress2);
		CreateNewUserAccountPage.enter_Secondary(streetAddress2);
		CreateNewUserAccountPage.enter_Zipcode(zipcode);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.completeRegistrationButton")));

		CreateNewUserAccountPage.checkBox_SameAsShipping();

		CreateNewUserAccountPage.click_CompleteRegistrationButton();

		Thread.sleep(4000);

		boolean isHomePageVisible = HomePageAction.isHomePagePresent();
		Assert.assertTrue(isHomePageVisible, "'Create account'=>Home page visible");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();

		LoginGecWebAction.completeSignIn(emailId, password);

		isHomePageVisible = HomePageAction.isHomePagePresent();
		Assert.assertTrue(isHomePageVisible,
				"'Create account'--> Logout --> Login with same credentials--> Home page visible");

		return accountDetails;

	}

	public static HashMap<String, String> CreateAccountWithValidInputs_N24(int iTestCaseRow, String strCustomerType,
			String strTestcaseType) throws Throwable {

		String strIndustryClass = "";
		// try {
		HashMap<String, String> accountDetails = new HashMap<>();
		@SuppressWarnings("unused")
		String itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ItemKeys_PROD_USA);

		String emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_PROD_USA);
		String zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ZipCode_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ItemKeys_PROD_USA);

			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_PROD_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_PROD_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ZipCode_PROD_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ItemKeys_UAT_USA);
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_UAT_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ZipCode_UAT_USA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ItemKeys_QA_USA);
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_QA_USA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ZipCode_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ItemKeys_QA_CANADA);
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_QA_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ZipCode_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			itemKey = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ItemKeys_PROD_USA);
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_PROD_CANADA);
			zipcode = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_ZipCode_PROD_CANADA);
		}

		String firstName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_FirstName);
		String lastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_LastName);
		String selectCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow,
				ConstantCreateAccounts_N24.Col_CustomerType);
		String companyName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_CompanyName);
		String phoneNo = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_PhoneNumber);
		String Extention = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Extension);
		// String streetAddress1 = ExcelUtils.getCellDataInt(iTestCaseRow,
		// ConstantCreateAccounts.Col_Street1);
		String streetAddress2 = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Street2);

		CommonMethods.handling_OfferActivation_Frame_lowTimeNew();

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		LoginGecWebAction.click_Popup_CreateAccount_Button();

		// wait for page load
		CommonMethods.waitForPageLoaded(getInstance().getDriver());

		String strRandom = CommonMethods.getPlaneRandomString(4);
		firstName = firstName + "" + strRandom;
		accountDetails.put("firstname", firstName);
		String strRandomstring = "TestAuto" + strRandom + CommonMethods.getCurrentDateTimeMMDDHHMMSS() + "MS" + "";
		emailId = strRandomstring + emailId;
		accountDetails.put("emailid", emailId);
		CreateNewUserAccountPage.enter_FirstName(firstName);
		CreateNewUserAccountPage.enter_LastName(lastName);
		CreateNewUserAccountPage.enter_EmailID(emailId);
		CreateNewUserAccountPage.enter_Password(password);
		CreateNewUserAccountPage.enter_confirmedPassword(password);

		CreateNewUserAccountPage.click_ProceedButton();

		boolean IsCustomerTypeListBoxExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.selectCustomerTypeLisbox")));

		Assert.assertTrue(IsCustomerTypeListBoxExist, "At UserCreation page, CustomerTypeListBox Found on page ");

		String customerTypeListBox = PropertyLoader.getInstance()
				.getProperty("account.createAccount.selectCustomerTypeLisbox");

		String customerTypePreElementItem = PropertyLoader.getInstance()
				.getProperty("account.createAccount.selectedCustomerType.preElementItem");
		String customerTypePostElementItem = PropertyLoader.getInstance()
				.getProperty("account.createAccount.selectedCustomerType.postElementItem");

		Select_CustomerType(customerTypeListBox, customerTypePreElementItem, customerTypePostElementItem,
				selectCustomerType);

		if (selectCustomerType.equalsIgnoreCase("Business")) {

			// String selectIndustryType = "Apparel";
			String industryListBox = "";
			String industryPreElementItem = "";
			String industryPostElementItem = "";
			// if (!ConstantMain.Is_CA_Locale) {
			industryListBox = PropertyLoader.getInstance()
					.getProperty("account.createAccount.selectIndustryTypeLisbox");

			industryPreElementItem = PropertyLoader.getInstance()
					.getProperty("account.createAccount.selectIndustry.preElementItem");
			industryPostElementItem = PropertyLoader.getInstance()
					.getProperty("account.createAccount.selectIndustry.postElementItem");
			// } else {
			// industryListBox = PropertyLoader.getInstance()
			// .getProperty("account.createAccount.selectIndustryTypeLisboxCa");
			//
			// industryPreElementItem = PropertyLoader.getInstance()
			// .getProperty("account.createAccount.selectIndustry.preElementItemCa");
			// industryPostElementItem = PropertyLoader.getInstance()
			// .getProperty("account.createAccount.selectIndustry.postElementItemCa");
			// }
			strIndustryClass = Select_IndustryType(industryListBox, industryPreElementItem, industryPostElementItem);
			accountDetails.put("industryclass", strIndustryClass);
			CreateNewUserAccountPage.enter_CompanyName(companyName);

		} else {

			System.out.println("chk");

			CreateNewUserAccountPage.checkBox_ConsumerBillingAddressRadio("Home");

		}

		CreateNewUserAccountPage.enter_PhoneNumber(phoneNo);
		CreateNewUserAccountPage.enter_Extension(Extention);
		CreateNewUserAccountPage.enter_Streetline(streetAddress2);
		CreateNewUserAccountPage.enter_Secondary(streetAddress2);
		CreateNewUserAccountPage.enter_Zipcode(zipcode);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.completeRegistrationButton")));

		CreateNewUserAccountPage.checkBox_SameAsShipping();

		CreateNewUserAccountPage.click_CompleteRegistrationButton();

		Thread.sleep(4000);

		boolean isHomePageVisible = HomePageAction.isHomePagePresent();
		Assert.assertTrue(isHomePageVisible, "'Create account'=>Home page visible");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.login.signin.myaccount.commonlink")));
		LoginGecWebPage.hover_LoginMyAccountCommonButton();

		LoginGecWebPage.click_SignoutButton();

		LoginGecWebAction.completeSignIn(emailId, password);

		isHomePageVisible = HomePageAction.isHomePagePresent();
		Assert.assertTrue(isHomePageVisible,
				"'Create account'--> Logout --> Login with same credentials--> Home page visible");

		return accountDetails;

	}

	// New Functionality 2022 Start

	public static void Select_CustomerType(String elementListBox, String preElementItem, String postElementItem,
			String selectItem) throws Throwable {
		CommonMethods.select_ItemFromList(elementListBox, preElementItem, postElementItem, selectItem);
	}

	public static String Select_IndustryType(String elementListBox, String preElementItem, String postElementItem)
			throws Throwable {
		String strRandomIndustryName = "";
		try {

			Thread.sleep(1000);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(elementListBox));

			CommonMethods.click_ListBox(elementListBox);
			Thread.sleep(1000);

			List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));
			int getRandomNumber = CommonMethods.getRandomInt(2, allItemResults.size());

			String strIndustryNameXpath = preElementItem + "[" + getRandomNumber + "]" + postElementItem;

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strIndustryNameXpath));
			Thread.sleep(1000);
			strRandomIndustryName = CreateNewUserAccountPage.get_ElementName(strIndustryNameXpath).getText();

			System.out.println("Selecting '" + strRandomIndustryName + "' at Listbox ...");
			Reporter.log("Selecting '" + strRandomIndustryName + "' at Listbox ...");
			int i = 2;
			for (WebElement trElement : allItemResults) {

				CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem));

				if (CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
						By.xpath(preElementItem + "[" + i + "]" + postElementItem))) {

					String strItem = trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem))
							.getText().toString();

					if (strItem.equalsIgnoreCase(strRandomIndustryName)) {

						CommonMethods.clickElement(getInstance().getDriver(),
								By.xpath(preElementItem + "[" + i + "]" + postElementItem), "");
						Thread.sleep(1000);
						break;
					}
				} else {
					System.out.println("Doesn't Contains expected Items");

				}
				i++;
			}
		} catch (Exception e) {
			Assert.fail();
		}

		return strRandomIndustryName;
	}

	public static void select_ItemFromList123(String elementListBox, String preElementItem, String postElementItem,
			String selectItem) {

		System.out.println("selecting Listbox... ");
		Reporter.log("selecting Listbox... ");

		getInstance().getDriver().findElement(By.xpath(elementListBox)).click();

		List<WebElement> allItemResults = getInstance().getDriver().findElements(By.xpath(preElementItem));
		int i = 1;
		for (WebElement trElement : allItemResults) {

			if (CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(preElementItem + "[" + i + "]" + postElementItem))) {

				String strItem = trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem))
						.getText().toString();

				if (strItem.equalsIgnoreCase(selectItem)) {
					trElement.findElement(By.xpath(preElementItem + "[" + i + "]" + postElementItem)).click();
					break;
				}

			} else {
				System.out.println("SearchResults Doesn't Contains expected Items");
				Reporter.log("SearchResults Doesn't Contains expected Items");
			}
			i++;
		}

	}

	public static void selectElementInList(String selecrsearch, String ClickcustomerTypListBox, String selectElements)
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

	public static void CreateAccountValidations(int iTestCaseRow) throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		// try {
		String strRegisteredUserEmailID = "";
		String strValidationMsgXpath = PropertyLoader.getInstance()
				.getProperty("account.createAccount.ExistingEmailIdOrPasswordNotMeetRequirementValidationMsgXpath");
		String emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_EmailID);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Password);

		if (!ConstantMain.Is_CA_Locale) {

			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_EmailID_QA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Password_QA);

		} else {

			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_EmailID_QA_CA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_Password_QA_CA);

		}

		CommonMethods.handling_OfferActivation_Frame_lowTimeNew();

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		LoginGecWebAction.click_Popup_CreateAccount_Button();

		// wait for page load
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Reporter.log(
				"<----Verify that user is not able to proceed to next screen without completing all the Requirements---->");
		CreateNewUserAccountPage.click_ProceedButton();

		boolean IsCustomerTypeListBoxExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.selectCustomerTypeLisbox")));

		Assert.assertFalse(IsCustomerTypeListBoxExist,
				"Without input data--> Click on Proceed CTA--> 'Select customer type' listbox displayed");

		boolean isValidationMsgPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.createAccount.ValidationsList"), 10);
		subTCList.add(
				"'Create account page'--> Without entering required data--> Click on Proceed CTA-->User unable to proceed next step => "
						+ isValidationMsgPresent);
		objSA.assertTrue(isValidationMsgPresent,
				"'Create account page'--> Without entering required data--> Click on Proceed CTA-->User unable to proceed next step");

		List<WebElement> validationMsgList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.ValidationsList")));

		for (int i = 0; i < validationMsgList.size(); i++) {
			String strValidationMsg = validationMsgList.get(i).getText();
			Reporter.log(
					"Without input data-> Click on Procced CTA-> Validation messages at web-> " + strValidationMsg);
		}

		strRegisteredUserEmailID = "TestAutoMS" + emailId;
		Reporter.log(
				"<----Verify validation message displayed or not if already registered user try to create account---->");
		CreateNewUserAccountPage.enter_EmailID(strRegisteredUserEmailID);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.emailAddressEntered")),
				Keys.TAB, "");
		boolean isEmailIdAlreadyRegisteredValidationMsgPresent = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strValidationMsgXpath, 5);

		subTCList.add(
				"'Create account page'--> Already registered email id enter into email id text field validation message displayed=> "
						+ isEmailIdAlreadyRegisteredValidationMsgPresent);
		objSA.assertTrue(isEmailIdAlreadyRegisteredValidationMsgPresent,
				"'Create account page'--> Already registered email id enter into email id text field validation message displayed");

		String strAlreadyRegUserMsg = CreateNewUserAccountPage.get_ElementName(strValidationMsgXpath).getText();
		System.out.println("strPasswordNotMeetReqMsg--> " + strAlreadyRegUserMsg);
		Reporter.log(
				"'Create account page'-->  Already registered email id enter into email id text field validation message at web--> "
						+ strAlreadyRegUserMsg);
		String strRandom = CommonMethods.getPlaneRandomString(4);
		String strRandomstring = "TestAuto" + strRandom + CommonMethods.getCurrentDateTimeMMDDHHMMSS() + "MS";
		emailId = strRandomstring + emailId;

		CreateNewUserAccountPage.enter_EmailID(emailId);
		Reporter.log(
				"<----Verify validation message displayed or not if user enter password which is not as per requirement---->");
		CreateNewUserAccountPage.enter_Password(password);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.passwordEntered")), Keys.TAB,
				"");

		boolean isPasswordNotMeetReqValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strValidationMsgXpath, 5);

		subTCList.add(
				"'Create account page'--> Incomplete password enter into password text field validation message displayed=> "
						+ isPasswordNotMeetReqValidationMsgPresent);
		objSA.assertTrue(isPasswordNotMeetReqValidationMsgPresent,
				"'Create account page'--> Imcomplete password enter into password text field validation message displayed=> ");
		String strPasswordNotMeetReqMsg = CreateNewUserAccountPage.get_ElementName(strValidationMsgXpath).getText();
		System.out.println("strPasswordNotMeetReqMsg--> " + strPasswordNotMeetReqMsg);
		Reporter.log(
				"'Create account page'--> Incomplete password enter into password text field validation message at web--> "
						+ strPasswordNotMeetReqMsg);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static void CreateAccountValidations_N24(int iTestCaseRow) throws Throwable {

		ArrayList<String> subTCList = new ArrayList<String>();

		SoftAssert objSA = new SoftAssert();

		// try {
		String strRegisteredUserEmailID = "";
		String strValidationMsgXpath = PropertyLoader.getInstance()
				.getProperty("account.createAccount.ExistingEmailIdOrPasswordNotMeetRequirementValidationMsgXpath");

		String emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_PROD_USA);
		String password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_UAT_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_UAT_USA);

		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_UAT_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_QA_USA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_QA_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			emailId = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_EmailID_PROD_CANADA);
			password = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts_N24.Col_Password_PROD_CANADA);
		}
		CommonMethods.handling_OfferActivation_Frame_lowTimeNew();

		LoginGecWebAction.click_Login_MyAccount_CommonLink();

		LoginGecWebAction.click_Popup_CreateAccount_Button();

		// wait for page load
		CommonMethods.waitForPageLoaded(getInstance().getDriver());
		Reporter.log(
				"<----Verify that user is not able to proceed to next screen without completing all the Requirements---->");
		CreateNewUserAccountPage.click_ProceedButton();

		boolean IsCustomerTypeListBoxExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.selectCustomerTypeLisbox")));

		Assert.assertFalse(IsCustomerTypeListBoxExist,
				"Without input data--> Click on Proceed CTA--> 'Select customer type' listbox displayed");

		boolean isValidationMsgPresent = CommonMethods.waitTillMultipleElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("account.createAccount.ValidationsList"), 10);
		subTCList.add(
				"'Create account page'--> Without entering required data--> Click on Proceed CTA-->User unable to proceed next step => "
						+ isValidationMsgPresent);
		objSA.assertTrue(isValidationMsgPresent,
				"'Create account page'--> Without entering required data--> Click on Proceed CTA-->User unable to proceed next step");

		List<WebElement> validationMsgList = CommonMethods.getAllElements(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.ValidationsList")));

		for (int i = 0; i < validationMsgList.size(); i++) {
			String strValidationMsg = validationMsgList.get(i).getText();
			Reporter.log(
					"Without input data-> Click on Procced CTA-> Validation messages at web-> " + strValidationMsg);
		}

		strRegisteredUserEmailID = "TestAutoMS" + emailId;
		Reporter.log(" ");
		Reporter.log(
				"<----Verify validation message displayed or not if already registered user try to create account---->");
		CreateNewUserAccountPage.enter_EmailID(strRegisteredUserEmailID);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.emailAddressEntered")),
				Keys.TAB, "");
		Thread.sleep(3000);
		boolean isEmailIdAlreadyRegisteredValidationMsgPresent = CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strValidationMsgXpath, 5);

		subTCList.add(
				"'Create account page'--> Already registered email id enter into email id text field validation message displayed=> "
						+ isEmailIdAlreadyRegisteredValidationMsgPresent);
		objSA.assertTrue(isEmailIdAlreadyRegisteredValidationMsgPresent,
				"'Create account page'--> Already registered email id enter into email id text field validation message displayed");

		String strAlreadyRegUserMsg = CreateNewUserAccountPage.get_ElementName(strValidationMsgXpath).getText();
		System.out.println("strPasswordNotMeetReqMsg--> " + strAlreadyRegUserMsg);
		Reporter.log(
				"'Create account page'-->  Already registered email id enter into email id text field validation message at web--> "
						+ strAlreadyRegUserMsg);
		String strRandom = CommonMethods.getPlaneRandomString(4);
		String strRandomstring = "TestAuto" + strRandom + CommonMethods.getCurrentDateTimeMMDDHHMMSS() + "MS";
		emailId = strRandomstring + emailId;

		CreateNewUserAccountPage.enter_EmailID(emailId);
		Reporter.log(" ");
		Reporter.log(
				"<----Verify validation message displayed or not if user enter password which is not as per requirement---->");
		CreateNewUserAccountPage.enter_Password(password);
		CommonMethods.enterOnlyKeysInText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("account.createAccount.passwordEntered")), Keys.TAB,
				"");
		Thread.sleep(3000);
		boolean isPasswordNotMeetReqValidationMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strValidationMsgXpath, 5);

		subTCList.add(
				"'Create account page'--> Incomplete password enter into password text field validation message displayed=> "
						+ isPasswordNotMeetReqValidationMsgPresent);
		objSA.assertTrue(isPasswordNotMeetReqValidationMsgPresent,
				"'Create account page'--> Imcomplete password enter into password text field validation message displayed=> ");
		String strPasswordNotMeetReqMsg = CreateNewUserAccountPage.get_ElementName(strValidationMsgXpath).getText();
		System.out.println("strPasswordNotMeetReqMsg--> " + strPasswordNotMeetReqMsg);
		Reporter.log(
				"'Create account page'--> Incomplete password enter into password text field validation message at web--> "
						+ strPasswordNotMeetReqMsg);

		CommonMethods.subTestCaseStatusPrint(subTCList);
		objSA.assertAll();

	}

	public static void CreateAccountAndVerifyAtAccountDetailsPage(int iTestCaseRow) throws Throwable {
		SoftAssert objSA = new SoftAssert();
		String strCreatedAccountLastName = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_LastName);
		String strCustomerType = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantCreateAccounts.Col_CustomerType);
		HashMap<String, String> accountDetails = CreateAccountWithValidInputs(iTestCaseRow, strCustomerType, "");
		String strCreatedAccountFirstName = accountDetails.get("firstname");
		String strCreatedAccountEmailId = accountDetails.get("emailid");
		String strCreatedAccountIndustryClass = accountDetails.get("industryclass");
		AccountManagementAction.NavigateToLeftSideManuAccountAdminPages("ACCOUNT_DETAILS");

		Reporter.log("<-- Newly created account--> verify account details at 'Account details page'");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("AccountManagemantPage.AccountDetails.FirstName"),
				30);

		String strAccountDetailsFirstName = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.AccountDetails.FirstName")),
				"value");

		boolean isFirstNameMatch = strCreatedAccountFirstName.equalsIgnoreCase(strAccountDetailsFirstName);

		objSA.assertTrue(isFirstNameMatch, "User first name--> 'Create account page' " + strCreatedAccountFirstName
				+ " and 'AccountDetailspage' " + strAccountDetailsFirstName + " match");

		String strAccountDetailsLastName = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("AccountManagemantPage.AccountDetails.LastName")),
				"value");

		boolean isLastNameMatch = strCreatedAccountLastName.equalsIgnoreCase(strAccountDetailsLastName);

		objSA.assertTrue(isLastNameMatch, "User last name--> 'Create account page' " + strCreatedAccountLastName
				+ " and 'AccountDetailspage' " + strAccountDetailsLastName + " match");

		String strAccountDetailsPrimaryEmailId = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("AccountManagemantPage.AccountDetails.PrimaryMailId")),
				"value");

		boolean isPrimaryEmailIdMatch = strCreatedAccountEmailId.equalsIgnoreCase(strAccountDetailsPrimaryEmailId);

		objSA.assertTrue(isPrimaryEmailIdMatch, "User last name--> 'Create account page' " + strCreatedAccountEmailId
				+ " and 'AccountDetailspage' " + strAccountDetailsPrimaryEmailId + " match");
		if (strCustomerType.contains("Business")) {
			String strAccountDetailsIndustryClass = CommonMethods
					.getElement(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("AccountManagemantPage.AccountDetails.IndustryClassListBox")),
							"")
					.getText();

			boolean isIndustryClassMatch = strCreatedAccountIndustryClass
					.equalsIgnoreCase(strAccountDetailsIndustryClass);

			objSA.assertTrue(isIndustryClassMatch,
					"User Industry class--> 'Create account page' " + strCreatedAccountIndustryClass
							+ " and 'AccountDetailspage' " + strAccountDetailsIndustryClass + " match");
		}

		objSA.assertAll();
	}

}
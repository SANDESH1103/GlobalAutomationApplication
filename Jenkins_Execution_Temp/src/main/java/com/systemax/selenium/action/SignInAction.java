package com.systemax.selenium.action;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.constants.ConstantMain_N24;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.WebDrFactory;

// TODO: Auto-generated Javadoc
/**
 * The Class SignInAction.
 */
public class SignInAction extends BaseClass{

//	public SignInAction(WebDriver driver) {
//		super(driver);
//		
//	}
	
//LoginGecWebAction LoginGecWebAction=new LoginGecWebAction(driver);
	
	//LoginGecWebAction LoginGecWebAction=new LoginGecWebAction();
	/**
	 * Execute.
	 *
	 * @param iTestCaseRow
	 *            the i test case row
	 * @throws Throwable
	 *             the exception
	 */

public  static void Signin(int iTestCaseRow) throws Throwable {

		String sUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantMain.Col_UserName_QA);
		String sPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantMain.Col_Password_QA);
		if (!ConstantMain.Is_CA_Locale) {
			sUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantMain.Col_UserName_QA);
			sPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantMain.Col_Password_QA);

		} else {
			sUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantMain.Col_UserName_QA_CA);
			sPassword = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantMain.Col_Password_QA_CA);

		}
		Reporter.log("Login to Site...");

		// CommonMethods.LoginAndContinueClick(sUserName, sPassword);

		LoginGecWebAction.completeSignIn(sUserName, sPassword);

	}

public  static void Signin_N24(int iTestCaseRow) throws Throwable {

		String sUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_UserName_PROD_USA);
		String sPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_Password_PROD_USA);

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			sUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_UserName_UAT_USA);
			sPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_Password_UAT_USA);
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			sUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_UserName_UAT_CANADA);
			sPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_Password_UAT_CANADA);
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			sUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_UserName_QA_USA);
			sPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_Password_QA_USA);
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			sUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_UserName_QA_CANADA);
			sPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_Password_QA_CANADA);
		} else if (ConstantMain.Is_PROD_Environment && ConstantMain.Is_CA_Locale) {
			sUserName = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_UserName_PROD_CANADA);
			sPassword = ExcelUtils.getCellData(iTestCaseRow, ConstantMain_N24.Col_Password_PROD_CANADA);
		}
		Reporter.log("Login to Site...");

		// CommonMethods.LoginAndContinueClick(sUserName, sPassword);

		LoginGecWebAction.completeSignIn(sUserName, sPassword);

	}

}

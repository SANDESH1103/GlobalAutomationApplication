package com.systemax.selenium.constants;

import org.openqa.selenium.WebDriver;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.WebDrFactory;

public class ConstantMain_N24 {
//
//	public ConstantMain_N24(WebDriver driver) {
//		super(driver);
//		
//	}
	//static CommonMethods commonMethods=new CommonMethods(getInstance().getDriver());
	/** The Constant URL. */
	public static String URL = PropertyLoader.getInstance().getProperty("URL");

	/** The Constant ENVIRONMENT. */
	public static String ENVIRONMENT = PropertyLoader.getInstance().getProperty("FlagEnvironment");

	/** The Constant EmailParam. */
	public static String MAILPARAM = PropertyLoader.getInstance().getProperty("FlagMailParam");

	/** The Constant LOCALE. */
	public static String LOCALE = PropertyLoader.getInstance().getProperty("FlagLocale");

	/** The Constant BROWSER. */
	public static String BROWSER = PropertyLoader.getInstance().getProperty("SetBrowser");

	/** The Constant IS_BUSINESSUSER. */
	public static boolean IS_BUSINESSUSER = false;

	/** The Constant Is_UAT_Environment. */
	public static boolean Is_UAT_Environment = false;

	/** The Constant Is_QA_Environment. */
	public static boolean Is_QA_Environment = false;

	/** The Constant Is_PROD_Environment. */
	public static boolean Is_PROD_Environment = false;

	/** The Constant Placed Order Number */
	public static String PlacedOrderNumber = "";

	/** The Constant Is_CA_Locale. */
	public static boolean Is_CA_Locale = false;

	/** The Constant Is_skipTestCaseIfProductionOrder. */
	public static boolean Is_skipTestCaseIfProductionOrder = false;

	/** The Constant USAOnly. */
	public static boolean USAOnly = false;

	/** The Constant QAOnly. */
	public static boolean QAOnly = false;

	/** The Constant Col_TestCaseName. */
	public static final int Col_TestCaseName = 0;
	public static final int Col_URL = 1;
	public static final int Col_UserName_UAT_USA = 2;
	public static final int Col_Password_UAT_USA = 3;
	public static final int Col_FUTURE_USE1_UAT_USA = 4;
	public static final int Col_FUTURE_USE2_UAT_USA = 5;
	public static final int Col_UserName_UAT_CANADA = 6;
	public static final int Col_Password_UAT_CANADA = 7;
	public static final int Col_FUTURE_USE1_UAT_CANADA = 8;
	public static final int Col_FUTURE_USE2_UAT_CANADA = 9;
	public static final int Col_UserName_QA_USA = 10;
	public static final int Col_Password_QA_USA = 11;
	public static final int Col_FUTURE_USE1_QA_USA = 12;
	public static final int Col_FUTURE_USE2_QA_USA = 13;
	public static final int Col_UserName_QA_CANADA = 14;
	public static final int Col_Password_QA_CANADA = 15;
	public static final int Col_FUTURE_USE1_QA_CANADA = 16;
	public static final int Col_FUTURE_USE2_QA_CANADA = 17;
	public static final int Col_UserName_PROD_USA = 18;
	public static final int Col_Password_PROD_USA = 19;
	public static final int Col_FUTURE_USE1_PROD_USA = 20;
	public static final int Col_FUTURE_USE2_PROD_USA = 21;
	public static final int Col_UserName_PROD_CANADA = 22;
	public static final int Col_Password_PROD_CANADA = 23;
	public static final int Col_FUTURE_USE1_PROD_CANADA = 24;
	public static final int Col_FUTURE_USE2_PROD_CANADA = 25;
	public static final int Col_Browser = 26;
	public static final int Col_Result = 27;

	/** The Constant IS_BUSINESSUSER. */
	public static boolean IS_JENKIN = false;

	/** The Constant Path_ScreenShot. */
	// public static final String Path_ScreenShot =
	// "C:\\eclipse\\demo\\syxDemo\\src\\Screenshots\\";

	/** The Constant Path_ScreenShot. */
	public static String Root_Path_ScreenShot = "C:\\Screenshots\\";

	/** The Folder_Path_Of_ScreenShot. */
	public static String TimeStamp_MMDDYYYY = CommonMethods.getCurrentDateMMDDYYYY().toString().trim();

	/** The TimeStamp_MMYYYY . */
	public static String TimeStamp_MMYYYY = CommonMethods.getCurrentDateMMYYYY().toString().trim();

	/** The Folder_Path_Of_TimeStamp_ScreenShots */
	public static String TimeStamp_ScreenShots = "\\Screenshots\\";
}

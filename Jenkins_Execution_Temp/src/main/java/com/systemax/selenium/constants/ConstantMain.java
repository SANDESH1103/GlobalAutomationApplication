package com.systemax.selenium.constants;

import org.openqa.selenium.WebDriver;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.WebDrFactory;

/**
 * The Class ConstantMain.
 */
public class ConstantMain {
	

	//static CommonMethods commonMethods=new CommonMethods();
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

	/** The Constant Col_URl. */
	public static final int Col_URl = 1;

	/** The Constant Col_UserName. */
	public static final int Col_UserName_QA = 2;

	/** The Constant Col_Password. */
	public static final int Col_Password_QA = 3;

	public static final int Col_UserName_QA_CA = 4;

	/** The Constant Col_Password. */
	public static final int Col_Password_QA_CA = 5;

	/** The Constant Col_Browser. */
	public static final int Col_Browser = 6;

	/** The Constant Col_Result. */
	public static final int Col_Result = 7;

	/** The Constant IS_BUSINESSUSER. */
	public static boolean IS_JENKIN = false;

	/** The Constant Path_ScreenShot. */
	// public static final String Path_ScreenShot =
	// "C:\\eclipse\\demo\\syxDemo\\src\\Screenshots\\";

	/** The Constant Path_ScreenShot. */
	//public static String Root_Path_ScreenShot = "C:\\Screenshots\\";
	public static String Root_Path_ScreenShot = "";

	/** The Folder_Path_Of_ScreenShot. */
	public static String TimeStamp_MMDDYYYY = CommonMethods.getCurrentDateMMDDYYYY().toString().trim();
	//public static String TimeStamp_MMDDYYYY ="";
	/** The TimeStamp_MMYYYY . */
	public static String TimeStamp_MMYYYY = CommonMethods.getCurrentDateMMYYYY().toString().trim();
	//public static String TimeStamp_MMYYYY = "";
	/** The Folder_Path_Of_TimeStamp_ScreenShots */
	public static String TimeStamp_ScreenShots = "\\Screenshots\\";
}

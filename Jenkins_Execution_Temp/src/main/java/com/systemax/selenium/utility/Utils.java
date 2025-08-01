package com.systemax.selenium.utility;

import java.io.File;
import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.TemporaryFilesystem;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.SessionId;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.action.GlobalVariables;

import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;

// TODO: Auto-generated Javadoc
/**
 * The Class Utils.
 * 
 *
 */


public class Utils extends BaseClass{
	//public class Utils{
		
		//WebDriver driver;
//	public Utils(WebDriver driver) {
//		super(driver);
//	
//	}

	//private static Utils utils =new Utils();
	
	
//	private static Utils utils =new Utils();
//public static Utils getInstance() {
//	return utils;
//}
//public WebDriver getDriver() {
//	return driver;
//}
// @Autowired
//	WebDriverFactory webdriverFactory;

// @AutoConfigureOrder
//	Utils utils;
 	
 //String  strSessionID=(String) SessionUtils.getSessionAttribute("sessionid");
// String  strSessionID=SessionUtils.getID();
//WebDriver driver =WebDrFactory.getInstance().getDriver();

	/** The driver. */
      // WebDriver driver=null;
	/* Browsers constants */
	/** The Constant CHROME. */
	public static final String CHROME = "chrome";

	/** The Constant FIREFOX. */
	public static final String FIREFOX = "firefox";

	/** The Constant OPERA. */
	public static final String OPERA = "opera";

	/** The Constant INTERNET_EXPLORER. */
	public static final String INTERNET_EXPLORER = "ie";

	/** The Constant SAFARI. */
	public static final String SAFARI = "safari";

	/** The Constant HTML_UNIT. */
	public static final String HTML_UNIT = "htmlunit";

	/** The Constant IPHONE. */
	public static final String IPHONE = "iphone";

	/* Platform constants */
	/** The Constant WINDOWS. */
	public static final String WINDOWS = "windows";

	/** The Constant ANDROID. */
	public static final String ANDROID = "android";

	/** The Constant XP. */
	public static final String XP = "xp";

	/** The Constant VISTA. */
	public static final String VISTA = "vista";

	/** The Constant MAC. */
	public static final String MAC = "mac";

	/** The Constant LINUX. */
	public static final String LINUX = "linux";

	public static String Final_Root_Path_ScreenShot = "c:\\";
	//public static String Final_WebDriversPath = "c:\\SeleniumWebDrivers";

	public static String ProjectFolderName = "c:\\AppSelenium";
	public static String FlagModule = "";

	public static String ScreenShotsFolderName = "C:\\A_New-WebMain\\SCREENSHOTS";
	public static String APPURL = PropertyLoader.getInstance().getProperty("APPURL");

	/** The Constant Path_ScreenShot. */
	public static String Root_Path_ScreenShot = "C:\\Screenshots\\";

	public static URL URL1 = null;
	public static SessionId SESSIONID1 = null;

	public static URL APP_URL2 = null;
	public static SessionId APP_SESSIONID2 = null;

	static Properties prop;

	/**
	 * Open browser.
	 *
	 * @param iTestCaseRow
	 *            the i test case row
	 * @return 
	 * @return the web driver
	 * @throws Throwable
	 *             the exception
	 */
	//Utils utils=new Utils(webdriverFactory.getDriver(null));
//	public Utils(WebDriver driver) {
//		//super();
//		this.driver = driver;
//	}
	
public static  void OpenBrowser(int iTestCaseRow) throws Throwable {

		
		try {
			String sBrowserName;

			// Reporter.log("Setting ProjectEnvironment");
			setProjectEnvironment();

			sBrowserName = ConstantMain.BROWSER;
			System.out.print("Opening '" + sBrowserName + "' Browser...");
			Reporter.log("Opening '" + sBrowserName + "'  Browser...");

			//CommonMethods.getCurrentDateTimeMMDDYYYYHHMMSS();
			// CommonMethods.getCurrentDateTimeMMDDYYYYHHMMSS();

			System.out.print("Setting Project Folder Path");
			setProjectFolderPath();

			tearDownTempFiles();

			System.out.println(" System.getProperty(FlagURLJenKin)=> " + System.getProperty("FlagURLJenKin"));
			System.out.println(" ConstantMain.IS_JENKIN=> " + ConstantMain.IS_JENKIN);

			ChromeOptions options = new ChromeOptions();
			if (sBrowserName.equalsIgnoreCase("Chrome")) {

//				System.out.print("new Pathpp" + Final_WebDriversPath.concat("chromedriver.exe"));
//				System.setProperty("webdriver.chrome.driver", Final_WebDriversPath.concat("chromedriver.exe"));
//
//			
//				System.setProperty("webdriver.chrome.whitelistedIps", "");

				

				// options.addArguments("--incognito");
				options.setCapability("webSocketUrl", true);
				options.addArguments("--disable-features=VizDisplayCompositor");
				options.addArguments("--enable-precise-memory-info");
				options.addArguments("enable-automation");
				// options.addArguments("--no-sandbox");
				options.addArguments("--disable-extensions");
				options.addArguments("--dns-prefetch-disable");
				options.addArguments("--disable-gpu");
				options.addArguments("--start-maximized");
				options.addArguments("--window-size=1920,1080");
				
				options.addArguments("--remote-allow-origins=*");
				options.addArguments("--disable-dev-shm-usage");
                

				// how to open browser with headless using jenkins

				if (ConstantMain.IS_JENKIN) {
					options.addArguments("--headless=new");
					//options.addArguments("--headless");
					options.addArguments("--disable-notifications");
					options.addArguments("disable-infobars");
					options.addArguments("force-device-scale-factor=0.60");
					//options.addArguments("force-device-scale-factor=1");
					options.addArguments("high-dpi-support=0.60");
					//options.addArguments("--remote-debugging-port=9222");
					options.addArguments("--disable-background-networking");
					options.addArguments("--disable-background-timer-throttling");
					options.addArguments("--disable-backgrounding-occluded-windows");
					options.addArguments("--disable-client-side-phishing-detection");

				}

				options.setCapability(ChromeOptions.CAPABILITY, options);

				// driver = new ChromeDriver(capabilities);
				// sandesh recification for no session found session id null
				// _ by Sandesh on 18 July 23

				// driver = new ChromeDriver(options);
				//BaseClass.driver = new ChromeDriver(options);

				//new BaseClass(WebDriverFactory.getDriver(options));
				BaseClass.getInstance().setUp(options);
				//WebDrFactory.createWebdriverAcordingTosession(options);
				//driver=WebDrFactory.getInstance().getDriver(strSessionID);
				//BaseClass.getInstance().setDriver(driver);
				Log.info("New driver instantiated");
				System.out.println("ConstantMain.URL=> " + ConstantMain.URL);
				//driver =WebDrFactory.getInstance().getDriver();
			   // driver.get(ConstantMain.URL);
				//driver.manage().window().maximize();

				Log.info("Browser successfully launched");
				System.out.println("Browser successfully launched");
				Reporter.log("Browser successfully launched");

			} else if (sBrowserName.equalsIgnoreCase("IE")) {
				// System.setProperty("webdriver.ie.driver",
				// Final_WebDriversPath.concat("IEDriverServer.exe"));
				// DesiredCapabilities capabilities =
				// DesiredCapabilities.internetExplorer();
				// capabilities.setCapability(InternetExplorerDriver.IE_ENSURE_CLEAN_SESSION,
				// true);
				// driver = new InternetExplorerDriver(capabilities);
				// Log.info("New driver instantiated");
				// TimeUnit.SECONDS);
				// Log.info("Implicit wait applied on the driver for 10
				// seconds");
				// driver.get(ConstantMain.URL);
				// Log.info("Web application launched successfully");
				// driver.manage().window().maximize();
			} else if (sBrowserName.equalsIgnoreCase("firefox")) {
				//System.setProperty("webdriver.gecko.driver", Final_WebDriversPath.concat("geckodriver.exe"));
				//driver = new FirefoxDriver();

				Log.info("New driver instantiated");
				Log.info("Implicit wait applied on the driver for 20 seconds");
				//driver.get(ConstantMain.URL);
				Log.info("Web application launched successfully");
		      //  driver.manage().window().maximize();
			} else {
				//System.setProperty("webdriver.chrome.driver", Final_WebDriversPath.concat("chromedriver.exe"));
				//BaseClass.driver = new ChromeDriver();
				//BaseClass.driver = WebDriverFactory.getDriver();
				
				//driver =BaseClass.getInstance().setUp(options);
				//driver=WebDrFactory.getInstance().getDriver(strSessionID);
				
				//BaseClass.getInstance().setDriver(driver);
				BaseClass.getInstance().setUp(options);
				Log.info("New driver instantiated");
				Log.info("Implicit wait applied on the driver for 10 seconds");
				System.out.println("ConstantMain.URL=> " + ConstantMain.URL);
				//driver =WebDrFactory.getInstance().getDriver();
			   // driver.get(ConstantMain.URL);
				Log.info("Web application launched successfully");

			}
			// driver.get(ConstantMain.URL);

			// new BaseClass(driver);
			// CommonMethods.ltkPopupCloseButtonExist();

		} catch (Throwable e) {
			Log.error("Class Utils | Method OpenBrowser | Exception desc : " + e.getMessage());
		}
		// sandesh recification for no session found session id null
		// _ by Sandesh on 18 July 23

		 //return driver;
		//return BaseClass.driver;

	}


	public  static void OpenBrowser(boolean viewInIncognito) throws IOException, InterruptedException {
		try {
			String sBrowserNameWithURL;
			Reporter.log("Setting ProjectEnvironment");
			setProjectEnvironment();

			sBrowserNameWithURL = "CHROME";
			System.out.print("Opening '" + sBrowserNameWithURL + "' Browser at Incognito Mode...");
			Reporter.log("Opening '" + sBrowserNameWithURL + "' Browser at Incognito Mode...");

			CommonMethods.getCurrentDateTimeMMDDYYYYHHMMSS();

			Reporter.log("Setting Project Folder Path");
			setProjectFolderPath();

			tearDownTempFiles();

			Log.info("Constant => " + sBrowserNameWithURL);
			if (sBrowserNameWithURL.equalsIgnoreCase("Chrome")) {

				//System.setProperty("webdriver.chrome.driver", Final_WebDriversPath.concat("chromedriver.exe"));

				ChromeOptions options = new ChromeOptions();
				options.addArguments("--incognito");
				// options.addArguments("--no-sandbox");

				options.setCapability(ChromeOptions.CAPABILITY, options);
				
				//driver = new ChromeDriver();
				BaseClass.getInstance().setUp(options);
				//driver=WebDrFactory.getInstance().getDriver(strSessionID);
				//driver =WebDrFactory.getInstance().getDriver();
				Log.info("New driver instantiated with incognito Mode");

				Log.info("Implicit wait applied on the driver for 10 seconds");
			   // driver.get(ConstantMain.URL);

				Log.info("Web application launched successfully");
			   // driver.manage().window().maximize();

				// new BaseClass(driver);
				// CommonMethods.ltkPopupCloseButtonExist();
			}
			// else if (sBrowserNameWithURL.equalsIgnoreCase("IE")) {
			// System.setProperty("webdriver.ie.driver",
			// Final_WebDriversPath.concat("IEDriverServer.exe"));
			//
			// DesiredCapabilities ieCapabilities =
			// DesiredCapabilities.internetExplorer();
			// ieCapabilities.setCapability("requireWindowFocus", false);
			//
			// driver = new InternetExplorerDriver(ieCapabilities);
			//
			// Log.info("New driver instantiated");
			// Log.info("Implicit wait applied on the driver for 10 seconds");
			// driver.get(ConstantMain.URL);
			// Log.info("Web application launched successfully");
			// driver.manage().window().maximize();
			// } else if (sBrowserNameWithURL.equalsIgnoreCase("firefox")) {
			// System.setProperty("webdriver.gecko.driver",
			// Final_WebDriversPath.concat("geckodriver.exe"));
			// driver = new FirefoxDriver();
			//
			// Log.info("New driver instantiated");
			// Log.info("Implicit wait applied on the driver for 20 seconds");
			// driver.get(ConstantMain.URL);
			// Log.info("Web application launched successfully");
			// driver.manage().window().maximize();
			// } else {
			// System.setProperty("webdriver.chrome.driver",
			// Final_WebDriversPath.concat("chromedriver.exe"));
			// driver = new ChromeDriver();
			//
			// Log.info("New driver instantiated");
			// Log.info("Implicit wait applied on the driver for 10 seconds");
			// System.out.println("ConstantMain.URL=> " + ConstantMain.URL);
			// driver.get(ConstantMain.URL);
			// Log.info("Web application launched successfully");
			// driver.manage().window().maximize();
			// }
		} catch (Throwable e) {
			Log.error("Class Utils | Method OpenBrowser | Exception desc : " + e.getMessage());
		}
		//return driver;
	}

	public static  void OpenBrowserWithURL(String url) {
		try {
			String sBrowserNameWithURL;
			// Reporter.log("Setting ProjectEnvironment");
			setProjectEnvironment();

			sBrowserNameWithURL = ConstantMain.BROWSER;
			System.out.print("Opening '" + sBrowserNameWithURL + "' Browser...");
			Reporter.log("Opening '" + sBrowserNameWithURL + "' Browser...");
			CommonMethods.getCurrentDateTimeMMDDYYYYHHMMSS();
			// Reporter.log("Setting Project Folder Path");
			setProjectFolderPath();

			//System.out.print("new Pathpp" + Final_WebDriversPath.concat("chromedriver.exe"));
			//System.setProperty("webdriver.chrome.driver", Final_WebDriversPath.concat("chromedriver.exe"));

			// sBrowserNameWithURL = "firefox";

			Reporter.log("Page URL=> " + url);
			if (sBrowserNameWithURL.equalsIgnoreCase("Chrome")) {

				ChromeOptions options = new ChromeOptions();
				// options.addArguments("--incognito");
				options.setCapability("webSocketUrl", true);
				options.addArguments("--disable-features=VizDisplayCompositor");
				options.addArguments("--enable-precise-memory-info");

				options.addArguments("enable-automation");
				// options.addArguments("--no-sandbox");
				options.addArguments("--disable-extensions");
				options.addArguments("--dns-prefetch-disable");
				options.addArguments("--disable-gpu");

				options.addArguments("--start-maximized");
//				options.addArguments("--window-size=1920,1080");

				options.addArguments("--remote-allow-origins=*");
				options.addArguments("--window-size=1920x1080");
				options.addArguments("--disable-dev-shm-usage");
				if (ConstantMain.IS_JENKIN) {
					options.addArguments("--headless=new");
					//options.addArguments("--headless");
					options.addArguments("--disable-notifications");
					options.addArguments("disable-infobars");
					options.addArguments("force-device-scale-factor=0.60");
					//options.addArguments("force-device-scale-factor=1");
					options.addArguments("high-dpi-support=0.60");
					//options.addArguments("--remote-debugging-port=9222");
					options.addArguments("--disable-background-networking");
					options.addArguments("--disable-background-timer-throttling");
					options.addArguments("--disable-backgrounding-occluded-windows");
					options.addArguments("--disable-client-side-phishing-detection");

				}

				// options.addArguments("--incognito");
				// options.addArguments("--disable-blink-features");
				// options.addArguments("--disable-blink-features=AutomationControlled");
				//
				// options.setExperimentalOption("excludeSwitches",
				// Collections.singletonList("enable-automation"));
				// options.setExperimentalOption("useAutomationExtension",
				// false);

				// System.out.println(((Object) driver).execute_script("return
				// navigator.userAgent;"))

				// WebDriver driver = new ChromeDriver(options);

				options.setCapability(ChromeOptions.CAPABILITY, options);

				// driver = new ChromeDriver(capabilities);
				ConstantMain.URL=url;
			    BaseClass.getInstance().setUp(options);
				
				//driver =BaseClass.getInstance().setUp(options);
				//driver =WebDrFactory.getInstance().getDriver();
				//driver=WebDrFactory.getInstance().getDriver(strSessionID);

				Log.info("New driver instantiated");
				System.out.println("url=> " + url);

				//driver.get(url);
				//driver.manage().window().maximize();

				Log.info("Browser successfully launched");
				System.out.println("Browser successfully launched");
				Reporter.log("Browser successfully launched");

			} else if (sBrowserNameWithURL.equalsIgnoreCase("IE")) {
				// System.setProperty("webdriver.ie.driver",
				// Final_WebDriversPath.concat("IEDriverServer.exe"));
				// DesiredCapabilities capabilities =
				// DesiredCapabilities.internetExplorer();
				// capabilities.setCapability(InternetExplorerDriver.IE_ENSURE_CLEAN_SESSION,
				// true);
				// driver = new InternetExplorerDriver(capabilities);
				// Log.info("New driver instantiated");
				// TimeUnit.SECONDS);
				// Log.info("Implicit wait applied on the driver for 10
				// seconds");
				// driver.get(url);
				// Log.info("Web application launched successfully");
				//driver.manage().window().maximize();
			} else if (sBrowserNameWithURL.equalsIgnoreCase("firefox")) {
				//System.setProperty("webdriver.gecko.driver", Final_WebDriversPath.concat("geckodriver.exe"));
				//driver = new FirefoxDriver();
				Log.info("New driver instantiated");
				Log.info("Implicit wait applied on the driver for 20 seconds");
				//driver.get(url);
				Log.info("Web application launched successfully");
				//driver.manage().window().maximize();
			} else {
				//System.setProperty("webdriver.chrome.driver", Final_WebDriversPath.concat("chromedriver.exe"));
				//driver = new ChromeDriver();
				//driver =BaseClass.getInstance().setUp(null);
				BaseClass.getInstance().setUp(null);
				//driver =WebDrFactory.getInstance().getDriver();
				Log.info("New driver instantiated");
				Log.info("Implicit wait applied on the driver for 10 seconds");
				System.out.println("ConstantMain.URL=> " + ConstantMain.URL);
				//driver.get(url);
				Log.info("Web application launched successfully");
				//driver.manage().window().maximize();
			}

			// new BaseClass(driver);
			// CommonMethods.ltkPopupCloseButtonExist();

		} catch (Throwable e) {
			Log.error("Class Utils | Method OpenBrowser | Exception desc : " + e.getMessage());
		}
		//return driver;
	}
	public static void OpenBrowserWithURL_Vendor(String url) {
		try {
			String sBrowserNameWithURL;
			// Reporter.log("Setting ProjectEnvironment");
			setProjectEnvironment();

			sBrowserNameWithURL = ConstantMain.BROWSER;
			System.out.print("Opening '" + sBrowserNameWithURL + "' Browser...");
			Reporter.log("Opening '" + sBrowserNameWithURL + "' Browser...");
			CommonMethods.getCurrentDateTimeMMDDYYYYHHMMSS();
			// Reporter.log("Setting Project Folder Path");
			setProjectFolderPath();

			//System.out.print("new Pathpp" + Final_WebDriversPath.concat("chromedriver.exe"));
			//System.setProperty("webdriver.chrome.driver", Final_WebDriversPath.concat("chromedriver.exe"));

			// sBrowserNameWithURL = "firefox";

			if (sBrowserNameWithURL.equalsIgnoreCase("Chrome")) {

				ChromeOptions options = new ChromeOptions();
				// options.addArguments("--incognito");

				// options.addArguments("--disable-features=VizDisplayCompositor");
				// options.addArguments("--enable-precise-memory-info");
				//
				// options.addArguments("enable-automation");
				// options.addArguments("--no-sandbox");
				// options.addArguments("--disable-extensions");
				// options.addArguments("--dns-prefetch-disable");
				// options.addArguments("--disable-gpu");
				//
				// options.addArguments("--start-maximized");
				// options.addArguments("--window-size=1920,1080");

				options.addArguments("--remote-allow-origins=*");

				if (ConstantMain.IS_JENKIN) {
					options.addArguments("--headless");

					options.addArguments("--disable-notifications");
					options.addArguments("disable-infobars");
					options.addArguments("force-device-scale-factor=0.85");
					options.addArguments("high-dpi-support=0.85");

				}

				options.addArguments("--incognito");
				options.addArguments("--disable-blink-features");
				options.addArguments("--disable-blink-features=AutomationControlled");

				options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
				options.setExperimentalOption("useAutomationExtension", false);

				// System.out.println(((Object) driver).execute_script("return
				// navigator.userAgent;"))

				// WebDriver driver = new ChromeDriver(options);

				options.setCapability(ChromeOptions.CAPABILITY, options);

				// driver = new ChromeDriver(capabilities);
				 BaseClass.getInstance().setUp(options);
				//WebDrFactory.createWebdriverAcordingTosession(options);
				//driver=WebDrFactory.getInstance().getDriver(strSessionID);
				Log.info("New driver instantiated");
				System.out.println("url=> " + url);

				getInstance().getDriver().get(url);
				getInstance().getDriver().manage().window().maximize();

				Log.info("Browser successfully launched");
				System.out.println("Browser successfully launched");
				Reporter.log("Browser successfully launched");

			} else if (sBrowserNameWithURL.equalsIgnoreCase("IE")) {
				// System.setProperty("webdriver.ie.driver",
				// Final_WebDriversPath.concat("IEDriverServer.exe"));
				// DesiredCapabilities capabilities =
				// DesiredCapabilities.internetExplorer();
				// capabilities.setCapability(InternetExplorerDriver.IE_ENSURE_CLEAN_SESSION,
				// true);
				// driver = new InternetExplorerDriver(capabilities);
				// Log.info("New driver instantiated");
				// TimeUnit.SECONDS);
				// Log.info("Implicit wait applied on the driver for 10
				// seconds");
				// driver.get(url);
				// Log.info("Web application launched successfully");
				getInstance().getDriver().manage().window().maximize();
			} else if (sBrowserNameWithURL.equalsIgnoreCase("firefox")) {
				//System.setProperty("webdriver.gecko.driver", Final_WebDriversPath.concat("geckodriver.exe"));
				//driver = new FirefoxDriver();
				Log.info("New driver instantiated");
				Log.info("Implicit wait applied on the driver for 20 seconds");
				getInstance().getDriver().get(url);
				Log.info("Web application launched successfully");
				getInstance().getDriver().manage().window().maximize();
			} else {
				//System.setProperty("webdriver.chrome.driver", Final_WebDriversPath.concat("chromedriver.exe"));
				BaseClass.getInstance().setUp(null);
				//WebDrFactory.createWebdriverAcordingTosession(null);
				//driver=WebDrFactory.getInstance().getDriver(strSessionID);

				Log.info("New driver instantiated");
				Log.info("Implicit wait applied on the driver for 10 seconds");
				System.out.println("ConstantMain.URL=> " + ConstantMain.URL);
				getInstance().getDriver().get(url);
				Log.info("Web application launched successfully");
				getInstance().getDriver().manage().window().maximize();
			}

			//new BaseClass(driver);
			// CommonMethods.ltkPopupCloseButtonExist();

		} catch (Throwable e) {
			Log.error("Class Utils | Method OpenBrowser | Exception desc : " + e.getMessage());
		}
		//return driver;
	}

	public static void setProjectFolderPath() throws IOException {
		String ProjectFolderPath = System.getProperty("user.dir");
		String[] bits = ProjectFolderPath.split("\\\\");
		String DriveLetter = bits[bits.length - bits.length] + File.separator;

		if (!PropertyLoader.getInstance().getProperty("ProjectFolder").equalsIgnoreCase(bits[bits.length - 1])) {
			ProjectFolderName = PropertyLoader.getInstance().getProperty("ProjectFolder");
		} else {
			ProjectFolderName = bits[bits.length - 1];
		}
		// System.out.println("Drive Letter " + DriveLetter + " Project Folder
		// Name : " + ProjectFolderName);

		Final_Root_Path_ScreenShot = DriveLetter + ProjectFolderName;

		Final_Root_Path_ScreenShot = ProjectFolderPath;

		// System.out.println("Final_Root_Path_ScreenShot " +
		// Final_Root_Path_ScreenShot);
		ConstantMain.Root_Path_ScreenShot = Final_Root_Path_ScreenShot;
		Log.info("Root_Path_ScreenShot => " + ConstantMain.Root_Path_ScreenShot);

		//Final_WebDriversPath = DriveLetter + PropertyLoader.getInstance().getProperty("WebDeriversFolderName") + "\\";
		ScreenShotsFolderName = PropertyLoader.getInstance().getProperty("ScreenShotsFolderName");

	}

	public static void deleteFolders() throws IOException {
		// Delete the ScreenShotFolder And test-output folder before start
		// Execution
		CommonMethods.deleteDir(new File(ConstantMain.Root_Path_ScreenShot + "\\" + ScreenShotsFolderName));
		System.out.print(ScreenShotsFolderName + " folder deleted if found");
		CommonMethods.deleteDir(new File(ConstantMain.Root_Path_ScreenShot + "\\test-output"));
		System.out.print("test-output folder deleted if found");

	}

	public static void setProjectEnvironment() {

		System.setProperty("JAVA_OPTIONS", "-Doracle.jdbc.fanEnabled=false");

		System.setProperty("-Doracle.jdbc.fanEnabled", "false");
		System.out.print("-Doracle.jdbc.fanEnabled==> " + System.getProperty("-Doracle.jdbc.fanEnabled"));
		System.out.print("${JAVA_OPTIONS}==> " + System.getProperty("JAVA_OPTIONS"));

		Log.info("FlagURLJenKin => " + System.getProperty("FlagURLJenKin"));
		Log.info("FlagModuleJenKin => " + System.getProperty("FlagModuleJenKin"));
		Log.info("suiteFileJenKin => " + System.getProperty("suiteFileJenKin"));
		Log.info("FlagMailParamJenKin => " + System.getProperty("FlagMailParamJenKin"));
		Log.info("FlagBrowserJenKin => " + System.getProperty("FlagBrowserJenKin"));

		System.out.print(" \n FlagURLJenKin => " + System.getProperty("FlagURLJenKin"));
		System.out.print(" \n FlagModuleJenKin => " + System.getProperty("FlagModuleJenKin"));
		System.out.print(" \n suiteFileJenKin => " + System.getProperty("suiteFileJenKin"));
		System.out.print(" \n FlagBrowserJenKin => " + System.getProperty("FlagBrowserJenKin"));
		System.out.print(" \n FlagMailParamJenKin => " + System.getProperty("FlagMailParamJenKin"));
		System.out.print(" \n PropertyLoader => " + PropertyLoader.getInstance().getProperty("URL"));
		System.out.print(" \n System.getProperty => " + System.getProperty("FlagURLJenKin"));

		System.out.print(" \n Compare First => " + (System.getProperty("FlagURLJenKin") != null));
		System.out.print(" \n ");

		//if (!(System.getProperty("FlagURLJenKin").isEmpty())) {
			if ((System.getProperty("FlagURLJenKin")!=null)) {
			Log.info("FlagURLJenKin => " + System.getProperty("FlagURLJenKin"));
			System.out.print(" \n System.getProperty(FlagURLJenKin)  => " + System.getProperty("FlagURLJenKin"));
			ConstantMain.URL = System.getProperty("FlagURLJenKin");
			System.out.print(" \n ConstantMain.URL  => " + ConstantMain.URL);

			Reporter.log("FlagURLJenKin => " + System.getProperty("FlagURLJenKin"));

			if (System.getProperty("FlagURLJenKin").toLowerCase().contains("uat")) {
				ConstantMain.ENVIRONMENT = "UAT";
			} else if (System.getProperty("FlagURLJenKin").toLowerCase().contains("qa")) {
				ConstantMain.ENVIRONMENT = "QA";
			} else if (System.getProperty("FlagURLJenKin").toLowerCase().contains("globalindustrial.")) {
				ConstantMain.ENVIRONMENT = "PROD";
			}

			if (System.getProperty("FlagURLJenKin").toLowerCase().contains("ca")) {
				ConstantMain.LOCALE = "CA";
			} else {
				ConstantMain.LOCALE = "US";
			}

			ConstantMain.BROWSER = System.getProperty("FlagBrowserJenKin");

			// for temp Till set env variable from Jenkins

			ConstantMain.IS_JENKIN = true;

		} else {
			// Means here everything is for Local execution and taking from
			// Local Property file

			ConstantMain.URL = PropertyLoader.getInstance().getProperty("URL");

			if (!(PropertyLoader.getInstance().getProperty("FlagMailParam").trim().isEmpty())) {
				ConstantMain.MAILPARAM = PropertyLoader.getInstance().getProperty("FlagMailParam").trim();
			} else {
				ConstantMain.MAILPARAM = "1";
			}

			if (PropertyLoader.getInstance().getProperty("URL").toLowerCase().contains("uat")) {
				ConstantMain.ENVIRONMENT = "UAT";
			} else if (PropertyLoader.getInstance().getProperty("URL").toLowerCase().contains("qa")) {
				ConstantMain.ENVIRONMENT = "QA";
			} else if (PropertyLoader.getInstance().getProperty("URL").toLowerCase().contains("globalindustrial.")) {
				ConstantMain.ENVIRONMENT = "PROD";
			}

			if (PropertyLoader.getInstance().getProperty("URL").toLowerCase().contains("ca")) {
				ConstantMain.LOCALE = "CA";
			} else {
				ConstantMain.LOCALE = "US";
			}

			ConstantMain.BROWSER = PropertyLoader.getInstance().getProperty("SetBrowser");

			System.out.print(" if Property URL  PropertyLoader.getInstance().getProperty URL  "
					+ PropertyLoader.getInstance().getProperty("URL"));

			ConstantMain.IS_JENKIN = false;

			System.out.println(
					"GlobalVariables.environmentFromController=> " + GlobalVariables.environmentFromController);
			System.out.println(
					"GlobalVariables.urlEnvironmentFromController=> " + GlobalVariables.urlEnvironmentFromController);

			if (GlobalVariables.environmentFromController != null
					|| GlobalVariables.urlEnvironmentFromController != null) {

				if (GlobalVariables.environmentFromController.toLowerCase().contains("uat")) {
					ConstantMain.ENVIRONMENT = "UAT";
				} else if (GlobalVariables.environmentFromController.toLowerCase().contains("qa")) {
					ConstantMain.ENVIRONMENT = "QA";
				} else if (GlobalVariables.environmentFromController.toLowerCase().contains("globalindustrial.")) {
					ConstantMain.ENVIRONMENT = "PROD";
				}

				if (GlobalVariables.urlEnvironmentFromController.toLowerCase().contains("canada")) {
					ConstantMain.LOCALE = "CA";

					if (GlobalVariables.urlEnvironmentFromController.toLowerCase().contains("qa")) {
						ConstantMain.URL = "https://qagecmsca.systemax.com";
					} else {
						ConstantMain.URL = "https://uatgecmsca.systemax.com";
					}

				} else {
					ConstantMain.LOCALE = "US";

					if (GlobalVariables.urlEnvironmentFromController.toLowerCase().contains("qa")) {
						ConstantMain.URL = "https://qagecmsus.systemax.com";
					} else {
						ConstantMain.URL = "https://uatgecmsus.systemax.com";
					}
				}
			}
			Reporter.log("FlagEnvironment URL => " + ConstantMain.URL);
			Log.info("FlagEnvironment URL => " + ConstantMain.URL);
		}

		Log.info("ConstantMain.ENVIRONMENT => " + ConstantMain.ENVIRONMENT);
		Log.info("ConstantMain.MAILPARAM => " + ConstantMain.MAILPARAM);
		Log.info("ConstantMain.BROWSER => " + ConstantMain.BROWSER);

		if (ConstantMain.ENVIRONMENT.equalsIgnoreCase("UAT")) {
			ConstantMain.Is_UAT_Environment = true;
		} else {
			ConstantMain.Is_UAT_Environment = false;
		}

		if (ConstantMain.ENVIRONMENT.equalsIgnoreCase("QA")) {
			ConstantMain.Is_QA_Environment = true;
		} else {
			ConstantMain.Is_QA_Environment = false;
		}
		if (ConstantMain.ENVIRONMENT.equalsIgnoreCase("PROD")) {
			ConstantMain.Is_PROD_Environment = true;
		} else {
			ConstantMain.Is_PROD_Environment = false;
		}

		if (ConstantMain.LOCALE.equalsIgnoreCase("CA")) {
			ConstantMain.Is_CA_Locale = true;
		} else {
			ConstantMain.Is_CA_Locale = false;
		}
		System.out.println("ConstantMain.Is_QA_Environment => " + ConstantMain.Is_QA_Environment);
		Log.info("ConstantMain.Is_QA_Environment => " + ConstantMain.Is_QA_Environment);
		// Reporter.log("ConstantMain.Is_QA_Environment => " +
		// ConstantMain.Is_QA_Environment);
		System.out.println("ConstantMain.MAILPARAM => " + ConstantMain.MAILPARAM);

		if (System.getProperty("FlagModuleJenKin") != null) {
			// FlagModule = "-JENKIN" ;
			FlagModule = "-" + System.getProperty("FlagModuleJenKin");
		} else {
			FlagModule = "-LOCALEXECUTION";
		}
	}

	/**
	 * Gets the test case name.
	 *
	 * @param sTestCase
	 *            the s test case
	 * @return the test case name
	 * @throws Throwable
	 *             the exception
	 */
	public static String getTestCaseName(String sTestCase) throws Throwable {
		String value = sTestCase;
		try {
			int posi = value.indexOf("@");
			value = value.substring(0, posi);
			posi = value.lastIndexOf(".");
			value = value.substring(posi + 1);

			System.out.println("<<==================================================================>>");
			Reporter.log("TestCase Name is => " + value);
			Log.info("TestCase Name is => " + value);
			System.out.println("TestCase Name is => " + value);
			System.out.println("<<==================================================================>>");
			return value;

		} catch (Throwable e) {
			Log.error("Class Utils | Method getTestCaseName | Exception desc : " + e.getMessage());
			Log.error("message");
			throw (e);
		}
	}

	/**
	 * Wait for element.
	 *
	 * @param element
	 *            the element
	 */
	
	public  static void waitForElement(WebElement element,WebDriver driver) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(element));

	}

	@SuppressWarnings("unused")
	public static void getSystemUsage() {
		OperatingSystemMXBean operatingSystemMXBean = ManagementFactory.getOperatingSystemMXBean();

		for (Method method : operatingSystemMXBean.getClass().getDeclaredMethods()) {
			method.setAccessible(true);
			if (method.getName().startsWith("get") && Modifier.isPublic(method.getModifiers())) {
				Object value = null;
				long value1 = 0;
				try {
					value = method.invoke(operatingSystemMXBean);
					// value1 = (long) method.invoke(operatingSystemMXBean);
				} catch (Exception e) {

					System.out.println("ParagException " + e.getMessage());
					// value = e;
					// value1 = e;
				}

				// System.out.println("ParagTest_Memory=> " + method.getName() +
				// "=" + value);

				System.out.println("value as object=> " + value);

				String strValue = String.valueOf(value);
				System.out.println("strValue as string => " + strValue);

				int intValue = Integer.parseInt(strValue);
				System.out.println("intValue as int => " + intValue);

				if (intValue > 1) {

					// long longValue = Long.valueOf(intValue);
					long longValue = Long.parseLong(strValue);
					System.out.println("longValue as long => " + longValue);

					long valueInMB = longValue / (1024 * 1024);

					// long valueInMB = ((long) value) / (1024 * 1024);

					System.out.println(method.getName() + "==> " + valueInMB + " MB");
					Reporter.log(method.getName() + "==> " + valueInMB + " MB");
				}
			}
		}
	}

	/**
	 * Take screenshot.
	 * 
	 * @param driver
	 *            the driver
	 * @param sTestCaseName
	 *            the s test case name
	 * @throws Throwable
	 *             the exception
	 */
	public static void takeScreenshot(WebDriver driver, String sTestCaseName) throws Throwable {
		String strScreenshootFolderPath="";
		try {
			// sTestCaseName = sTestCaseName + "_" +
			// CommonMethods.getCurrentDateTimeDDHHMMSS();
			System.out.println(" TakeScreenshot timestamp=> " + sTestCaseName);

			if (!ConstantMain.Is_skipTestCaseIfProductionOrder) {
				if (sTestCaseName == null) {
					sTestCaseName = "TakeScreenshotForNullvalue_" + CommonMethods.getCurrentDateTime().toString();
					Reporter.log("TakeScreenshotForNullvalueWith timestamp=> " + sTestCaseName);
				}
				System.out.println(
						"TakeScreenshot timestamp=> " + sTestCaseName + " TakeScreenshot FlagModule=> " + FlagModule);

				File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

				Thread.sleep(1000);
				
//				ConstantMain.TimeStamp_ScreenShots =(String) SessionUtils.getSessionAttribute("ScreenshotPath");
//				strScreenshootFolderPath=	ConstantMain.TimeStamp_ScreenShots+"\\";
				strScreenshootFolderPath =(String) SessionUtils.getSessionAttribute("ScreenshotPath");
				//strScreenshootFolderPath=	ConstantMain.TimeStamp_ScreenShots+"\\";
				
				System.out.println("strScreenshootFolderPath --> "+strScreenshootFolderPath);
				if(strScreenshootFolderPath==null) {
				ConstantMain.TimeStamp_ScreenShots = ScreenShotsFolderName + "\\" + ConstantMain.TimeStamp_MMYYYY + "\\"
						+ ConstantMain.TimeStamp_MMDDYYYY + "\\" + ConstantMain.TimeStamp_MMDDYYYY + FlagModule + "\\";
				strScreenshootFolderPath=ConstantMain.Root_Path_ScreenShot + "\\"
						+ ConstantMain.TimeStamp_ScreenShots;
				}else {
					strScreenshootFolderPath=strScreenshootFolderPath+"\\";
				}
				System.out.println("strScreenshootFolderPath => " +strScreenshootFolderPath);

				// Here copying screenshots to home directory then Jenkin can
				// collect those from WorkDirectory.It will swipe out after
				// Build execution

				FileUtils.copyFile(scrFile, new File(strScreenshootFolderPath + sTestCaseName + ".jpg"));
				Thread.sleep(1000);

				// Here copying screenshots to analysis purpose
//				FileUtils.copyFile(scrFile, new File(ConstantMain.Root_Path_ScreenShot + "-"
//						+ ConstantMain.TimeStamp_ScreenShots + sTestCaseName + ".jpg"));
				// + ConstantMain.TimeStamp_MMDDYYYY_Of_ScreenShotFolder
				System.out.println("Current page URL-> " + driver.getCurrentUrl());
				Reporter.log("Current Page URL-> " + driver.getCurrentUrl());
			}
		} catch (Throwable e) {
			Log.error("Class Utils | Method takeScreenshot | Exception occured while capturing ScreenShot : "
					+ e.getMessage());
			Reporter.log("Screen shot Exception => " + e.getMessage());
			throw e;
		}
	}
	
	

	/**
	 * Sets the version and platform.
	 *
	 * @param capability
	 *            the capability
	 * @param platform1
	 *            the platform1
	 * @param version1
	 *            the version1
	 * @return the desired capabilities
	 */
	public static DesiredCapabilities setVersionAndPlatform(DesiredCapabilities capability, int platform1,
			int version1) {
		String platform = "";
		String version = "";
		if (MAC.equalsIgnoreCase(platform)) {
			capability.setPlatform(Platform.MAC);
		} else if (LINUX.equalsIgnoreCase(platform)) {
			capability.setPlatform(Platform.LINUX);
		} else if (XP.equalsIgnoreCase(platform)) {
			capability.setPlatform(Platform.XP);
		} else if (VISTA.equalsIgnoreCase(platform)) {
			capability.setPlatform(Platform.VISTA);
		} else if (WINDOWS.equalsIgnoreCase(platform)) {
			capability.setPlatform(Platform.WINDOWS);
		} else if (ANDROID.equalsIgnoreCase(platform)) {
			capability.setPlatform(Platform.ANDROID);
		} else {
			capability.setPlatform(Platform.ANY);
		}

		if (version != null) {
			capability.setVersion(version);
		}
		return capability;
	}

	/**
	 * Checks if is supported platform.
	 *
	 * @param browser
	 *            the browser
	 */
	@SuppressWarnings("unused")
	private static void isSupportedPlatform(String browser) {
		boolean is_supported = true;
		Platform current = Platform.getCurrent();
		if (INTERNET_EXPLORER.equals(browser)) {
			is_supported = Platform.WINDOWS.is(current);
		} else if (SAFARI.equals(browser)) {
			is_supported = Platform.MAC.is(current) || Platform.WINDOWS.is(current);
		}
		assert is_supported : "Platform is not supported by " + browser.toUpperCase() + " browser";
	}

	/**
	 * Gets the file path.
	 *
	 * @return the file path
	 */
	public static String getFileName() {
		return PropertyLoader.getInstance().getProperty("FilePath")
				+ PropertyLoader.getInstance().getProperty("FileName");

	}

	// public static void teardown_()
	// { // quit driver
	// if (driver != null)
	// driver.quit();
	//
	// // delete all "scoped_dir" temp folders
	//
	// String tempfolder = System.IO.Path.GetTempPath();
	//
	//
	// String[] tempfiles = Directory.GetDirectories(tempfolder, "scoped_dir*",
	// SearchOption.AllDirectories);
	// foreach (String tempfile in tempfiles)
	// {
	// try
	// {
	// System.IO.DirectoryInfo directory = new
	// System.IO.DirectoryInfo(tempfolder);
	// foreach (System.IO.DirectoryInfo subDirectory in
	// directory.GetDirectories()) subDirectory.Delete(true);
	// }
	// catch (Exception ex)
	// {
	// writeEx("File '" + tempfile + "' could not be deleted:\r\n" +
	// "Exception: " + ex.Message + ".");
	// }
	// }
	// }

	public static void tearDownTempFiles() throws Exception {
		TemporaryFilesystem tempFS = TemporaryFilesystem.getDefaultTmpFS();

		tempFS.deleteTemporaryFiles();

		// tempFS.getDefaultTmpFS();
		// tempFS.deleteTempDir(file);
		// Path tmp = Files.createTempDirectory(null);
		// tmp.toFile().deleteOnExit();
		// driver.quit();
	}

}

package com.systemax.selenium.utility;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

//import com.opera.core.systems.OperaDriver;
//import com.systemax.web.selenium.util.Browser;

/*
 * Factory to instantiate a WebDriver object. It returns an instance of the driver (local invocation) or an instance of RemoteWebDriver
 * 
 * @author Sebastiano Armeli-Battana
 */
public class WebDriverFactory {

	/* Browsers constants */
	public static final String CHROME = "chrome";
	public static final String FIREFOX = "firefox";
	public static final String OPERA = "opera";
	public static final String INTERNET_EXPLORER = "ie";
	public static final String SAFARI = "safari";
	public static final String HTML_UNIT = "htmlunit";
	public static final String IPHONE = "iphone";

	/* Platform constants */
	public static final String WINDOWS = "windows";
	public static final String ANDROID = "android";
	public static final String XP = "xp";
	public static final String VISTA = "vista";
	public static final String MAC = "mac";
	public static final String LINUX = "linux";

	private WebDriverFactory() {
	}

	/*
	 * Factory method to return a RemoteWebDriver instance given the url of the
	 * Grid hub and a Browser instance.
	 * 
	 * @param gridHubUrl : grid hub URI
	 * 
	 * @param browser : Browser object containing info around the browser to hit
	 * 
	 * @param username : username for BASIC authentication on the page to test
	 * 
	 * @param password : password for BASIC authentication on the page to test
	 * 
	 * @return RemoteWebDriver
	 */

	// @SuppressWarnings("deprecation")
	// public static WebDriver getInstance(String gridHubUrl, Browser browser,
	// String username, String password) {
	//
	// WebDriver webDriver = null;
	//
	// DesiredCapabilities capability = new DesiredCapabilities();
	// String browserName = browser.getName();
	// capability.setJavascriptEnabled(true);
	//
	// // In case there is no Hub
	// if (gridHubUrl == null || gridHubUrl.length() == 0) {
	// return getInstance(browserName, username, password);
	// }
	//
	// if (CHROME.equals(browserName)) {
	// capability = DesiredCapabilities.chrome();
	//
	// /*
	// * START : Added by Prasad B with reference to below chrome driver
	// * issue https://code.google.com/p/chromedriver/issues/detail?id=799
	// */
	// ChromeOptions options = new ChromeOptions();
	// options.addArguments("--test-type");
	// options.addArguments("--allow-running-insecure-content");
	// options.addArguments("--ignore-certificate-errors");
	// capability.setCapability(ChromeOptions.CAPABILITY, options);
	// /*
	// * END
	// */
	// } else if (FIREFOX.equals(browserName)) {
	// capability = DesiredCapabilities.firefox();
	//
	// FirefoxProfile ffProfile = new FirefoxProfile();
	//
	// // Authenication Hack for Firefox
	// if (username != null && password != null) {
	// ffProfile.setPreference("network.http.phishy-userpass-length", 255);
	// capability.setCapability(FirefoxDriver.PROFILE, ffProfile);
	// }
	//
	// capability.setCapability(CapabilityType.TAKES_SCREENSHOT, true);
	// } else if (INTERNET_EXPLORER.equals(browserName)) {
	//
	// capability = DesiredCapabilities.internetExplorer();
	// capability.setCapability(InternetExplorerDriver.INTRODUCE_FLAKINESS_BY_IGNORING_SECURITY_DOMAINS,
	// true);
	// } else if (OPERA.equals(browserName)) {
	// capability = DesiredCapabilities.opera();
	// } else if (SAFARI.equals(browserName)) {
	// capability = DesiredCapabilities.safari();
	// } else if (ANDROID.equals(browserName)) {
	//
	// // Map<String, String> mobileEmulation = new HashMap<String,
	// // String>();
	// // mobileEmulation.put("deviceName", "Nexus 5");
	// //
	// // // here creating the second map with key mobileEmulation
	// // Map<String, Object> chromeOptions = new HashMap<String,
	// // Object>();
	// // chromeOptions.put("mobileEmulation", mobileEmulation);
	// // // setting DesiredCapabilities for chrome
	// // DesiredCapabilities capabilities = DesiredCapabilities.chrome();
	// // capabilities.setCapability(ChromeOptions.CAPABILITY,
	// // chromeOptions);
	//
	// // // capability = DesiredCapabilities.android();
	//
	// } else if (IPHONE.equals(browserName)) {
	// capability = DesiredCapabilities.iphone();
	// } else {
	//
	// capability = DesiredCapabilities.htmlUnit();
	// // HTMLunit Check
	// if (username != null && password != null) {
	// webDriver = (HtmlUnitDriver) AuthenticatedHtmlUnitDriver.create(username,
	// password);
	// } else {
	// webDriver = new HtmlUnitDriver(true);
	// }
	//
	// return webDriver;
	// }
	//
	// capability = setVersionAndPlatform(capability, browser.getVersion(),
	// browser.getPlatform());
	//
	// // Create Remote WebDriver
	// try {
	// webDriver = new RemoteWebDriver(new URL(gridHubUrl), capability);
	// } catch (MalformedURLException e) {
	// e.printStackTrace();
	// }
	//
	// return webDriver;
	// }
	//
	// /*
	// * Factory method to return a WebDriver instance given the browser to hit
	// *
	// * @param browser : String representing the local browser to hit
	// *
	// * @param username : username for BASIC authentication on the page to test
	// *
	// * @param password : password for BASIC authentication on the page to test
	// *
	// * @return WebDriver instance
	// */
	// public static WebDriver getInstance(String browser, String username,
	// String password) {
	//
	// WebDriver webDriver = null;
	//
	// if (CHROME.equals(browser)) {
	// setChromeDriver();
	//
	// webDriver = new ChromeDriver();
	// } else if (FIREFOX.equals(browser)) {
	//
	// // FirefoxProfile ffProfile = new FirefoxProfile();
	// //
	// // // Authenication Hack for Firefox
	// //
	// // if (username != null && password != null) {
	// // ffProfile.setPreference("network.http.phishy-userpass-length",
	// // 255);
	// // }
	// // webDriver = new FirefoxDriver(ffProfile);
	//
	// webDriver = setFirefoxDriver();
	//
	// // webDriver = new FirefoxDriver();
	//
	// } else if (INTERNET_EXPLORER.equals(browser)) {
	// isSupportedPlatform(browser);
	// webDriver = new InternetExplorerDriver();
	//
	// } else if (OPERA.equals(browser)) {
	// // webDriver = new OperaDriver();
	//
	// } else if (SAFARI.equals(browser)) {
	// isSupportedPlatform(browser);
	// webDriver = new SafariDriver();
	//
	// } else if (IPHONE.equals(browser)) {
	// try {
	// // webDriver = new IPhoneDriver();
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	//
	// } else if (ANDROID.equals(browser)) {
	// webDriver = setAndroidDrver();
	//
	// // webDriver = new AndroidDriver();
	//
	// } else {
	//
	// // HTMLunit Check
	// if (username != null && password != null) {
	// webDriver = (HtmlUnitDriver) AuthenticatedHtmlUnitDriver.create(username,
	// password);
	// } else {
	// webDriver = new HtmlUnitDriver(true);
	// }
	// }
	//
	// return webDriver;
	// }

	/*
	 * Helper method to set version and platform for a specific browser
	 * 
	 * @param capability : DesiredCapabilities object coming from the selected
	 * browser
	 * 
	 * @param version : browser version
	 * 
	 * @param platform : browser platform
	 * 
	 * @return DesiredCapabilities
	 */
	@SuppressWarnings("unused")
	private static DesiredCapabilities setVersionAndPlatform(DesiredCapabilities capability, String version,
			String platform) {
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

	/*
	 * Helper method to set ChromeDriver location into the right ststem property
	 */
	@SuppressWarnings("unused")
	private static void setChromeDriver() {
		String os = System.getProperty("os.name").toLowerCase().substring(0, 3);
		String chromeBinary = "C://SeleniumWebDrivers//chromedriver" + (os.equals("win") ? ".exe" : "");
		System.setProperty("webdriver.chrome.driver", chromeBinary);
	}

	@SuppressWarnings("unused")
	private static WebDriver setFirefoxDriver() {

		String os = System.getProperty("os.name").toLowerCase().substring(0, 3);
		String firefoxBinary = "C://SeleniumWebDrivers//geckodriver" + (os.equals("win") ? ".exe" : "");
		System.setProperty("webdriver.gecko.driver", firefoxBinary);
		WebDriver driver = new FirefoxDriver();

		// System.setProperty("webdriver.gecko.driver",
		// "C://SeleniumWebDrivers//geckodriver.exe");
		// driver = new FirefoxDriver();

		// driver.get("https://qagecmsus19.systemax.com");
		// driver.findElement(By
		// .xpath("//*[@class='MuiInputBase-root MuiOutlinedInput-root
		// MuiInputBase-formControl MuiInputBase-adornedEnd
		// MuiOutlinedInput-adornedEnd']/input"))
		// .sendKeys("air");
		//
		// driver.findElement(By
		// .xpath("//*[@class='MuiInputBase-input MuiOutlinedInput-input
		// MuiInputBase-inputAdornedEnd
		// MuiOutlinedInput-inputAdornedEnd']/../button"))
		// .click();

		return driver;
	}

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

	// private static WebDriver setAndroidDrver() {
	//
	// String os = System.getProperty("os.name").toLowerCase().substring(0, 3);
	// String chromeBinary = "C://SeleniumWebDrivers//chromedriver" +
	// (os.equals("win") ? ".exe" : "");
	// System.setProperty("webdriver.chrome.driver", chromeBinary);
	//
	// Map<String, String> mobileEmulation = new HashMap<String, String>();
	// mobileEmulation.put("deviceName", "Nexus 5");
	//
	// // here creating the second map with key mobileEmulation
	// Map<String, Object> chromeOptions = new HashMap<String, Object>();
	// chromeOptions.put("mobileEmulation", mobileEmulation);
	// // setting DesiredCapabilities for chrome
	// DesiredCapabilities capabilities = DesiredCapabilities.chrome();
	// capabilities.setCapability(ChromeOptions.CAPABILITY, chromeOptions);
	//
	// WebDriver driver = new ChromeDriver(capabilities);
	// // driver.manage().window().maximize();
	//
	// return driver;
	//
	// }
}

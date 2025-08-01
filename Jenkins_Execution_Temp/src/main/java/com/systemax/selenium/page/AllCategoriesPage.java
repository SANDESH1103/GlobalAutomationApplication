package com.systemax.selenium.page;

import java.text.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class AllCategoriesPage extends BaseClass{

	
	 Actions action = new Actions(getInstance().getDriver());
	//static WebdriverWait wait = new WebdriverWait(driver, Duration.ofSeconds(30));
	public static  WebElement element;

	/** The methodeName. */
	private static String methodeName = "";

	public static  WebElement SubcribeBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='myInput text-ellipsis']"));
		Log.info("The subcribe button is found");
		return element;
	}

	public static void click_AllCategoriesLink() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Homepage_MegaMenu_AllCategoreiesLink"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage_MegaMenu_AllCategoreiesLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Homepage_MegaMenu_AllCategoreiesLink")),
				methodeName);

	}

	public static  WebElement get_SelectedPrimeCategory() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_SelectedPrimeCategorey"),
				20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_SelectedPrimeCategorey")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Homepage_Caregories_All_CATEGORIES_SelectedPrimeCategorey")),
						methodeName);
	}

	public static  WebElement get_SelectedL1Category() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_SelectedL1Categorey"),
				20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_SelectedL1Categorey")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Homepage_Caregories_All_CATEGORIES_SelectedL1Categorey")),
				methodeName);
	}

}

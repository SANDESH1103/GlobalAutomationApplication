package com.systemax.selenium.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class TrackOrdersOfExistingUserPage extends BaseClass {

	private static WebElement element;

	public static WebElement   logInLink() {
		// ElementPresent.ElementPresentCheck(driver,
		// "//*[contains(@class,'nav')]//*[contains(text(),'Log In')]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[contains(@class,'nav')]//*[contains(text(),'Log In')]"));

		return element;
	}

	public static WebElement   userName() {
		// ElementPresent.ElementPresentCheck(getInstance().getDriver(),
		// ".//*[@id='memberUsername']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='memberUsername']"));

		return element;
	}

	public static WebElement   passWord() {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='memberPassword']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='memberPassword']"));

		return element;
	}

	public static WebElement   rememberMe() {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='automaticLogin']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='automaticLogin']"));

		return element;
	}

	public static WebElement   clickLogIn() {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='midsec']/div[2]/div[1]/div/div/form/input[6]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div[2]/div[1]/div/div/form/input[6]"));

		return element;
	}

	public static WebElement   clickTrackOrder() {
		// ElementPresent.ElementPresentCheck(driver,
		// "//*[contains(@class,'nav')]/li[4]/a");
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'nav')]/li[4]/a"));

		return element;
	}

	public static WebElement   clickOnPage(int i) {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='actinfo_orders']/div[2]/div[1]/div[2]/div/span/a[" + i +
		// "]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/div[2]/div[1]/div[2]/div/span/a[" + i + "]"));

		return element;
	}

	public static WebElement   checkExportMethods(int j) throws Throwable {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='actinfo_orders']/div[3]/a[" + j + "]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/div[3]/a[" + j + "]"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);

		return element;
	}

	public static WebElement   clickOnOrderNo() {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[1]/a");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/div[2]/table/tbody/tr[1]/td[1]/a"));
		return element;
	}

	public static WebElement   clickReorder() {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='actinfo_orders']/a[3]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/a[3]"));

		return element;
	}

	public static WebElement   amountOnReorder() {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='totals']/div[1]/span");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='totals']/div[1]/span"));

		return element;
	}

	public static WebElement   amountAfterReorder() {
		// ElementPresent.ElementPresentCheck(getInstance().getDriver(),
		// ".//*[@id='checkoutPricesId']/div[2]/div[1]/span[2]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='checkoutPricesId']/div[2]/div[1]/span[2]"));

		return element;
	}

	public static WebElement   clickPrintOrderDetails() {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='actinfo_orders']/a[2]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/a[2]"));

		return element;
	}

	public static WebElement   newTabOrderNo() {
		// ElementPresent.ElementPresentCheck(driver,
		// ".//*[@id='actinfo_orders']/ul/li[2]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='actinfo_orders']/ul/li[2]"));

		return element;
	}
}

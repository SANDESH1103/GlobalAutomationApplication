package com.systemax.selenium.page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class AllSample  extends BaseClass{
	

	 Actions action = new Actions(getInstance().getDriver());
	 WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	public static WebElement element;

	/** The methodeName. */
	// private static String methodeName = "";

	public  WebElement SubcribeBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='myInput text-ellipsis']"));
		Log.info("The subcribe button is found");
		return element;
	}
}

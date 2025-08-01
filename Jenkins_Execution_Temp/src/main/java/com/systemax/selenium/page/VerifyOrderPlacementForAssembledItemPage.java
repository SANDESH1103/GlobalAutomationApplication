package com.systemax.selenium.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class VerifyOrderPlacementForAssembledItemPage  extends BaseClass{

	public static WebElement  element;

	public static WebElement  searchTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("VerifyOrderPlacementForAssembledItem.searchTxtBox.xpath")));
		element.click();
		Log.info("search textbox is found");
		return element;
	}

	public static WebElement  purchaseOrderNo() {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("VerifyOrderPlacementForAssembledItem.purchaseOrderNo.xpath")));
		element.click();
		Log.info("purchaseOrderNo textbox is found");
		return element;
	}

	public static WebElement  changeToPrepay() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("VerifyOrderPlacementForAssembledItem.changeToPrepay.xpath")));
		element.click();
		Log.info("The changeToPrepay is found");
		return element;
	}

	public static WebElement  selectCarrierBtn() {
		element = getInstance().getDriver().findElement(By.xpath(PropertyLoader.getInstance()
				.getProperty("VerifyOrderPlacementForAssembledItem.selectCarrierBtn.xpath")));

		Log.info("The select CarrierBtn is found");
		return element;

	}

	public static WebElement addOnsAddLogo() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("VerifyOrderPlacementForAssembledItem.addOnsBtn.xpath")));

		Log.info("The addOnsBtn is found");
		return element;
	}

	public static WebElement  addOnsAddBtn1() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("VerifyOrderPlacementForAssembledItem.addOnsAddBtn1.xpath")));

		Log.info("The addOnsBtn is found");
		return element;
	}

	public static WebElement  addOnsAddBtn2() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("VerifyOrderPlacementForAssembledItem.addOnsAddBtn2.xpath")));

		Log.info("The addOnsBtn1 is found");
		return element;
	}

	public static WebElement applyBtn() {
		element = getInstance().getDriver().findElement(By.xpath(
				PropertyLoader.getInstance().getProperty("VerifyOrderPlacementForAssembledItem.applyBtn.xpath")));

		Log.info("The Apply Btn is found");
		return element;
	}
}

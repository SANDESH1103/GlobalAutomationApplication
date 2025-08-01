package com.systemax.selenium.page;

import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class OrderAwaitingApprovalPage extends BaseClass{
	/** The methodeName. */
	private static String methodeName = "";


	public static void click_AwaitingApproval() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.AwaitingApproval"),
						20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.AwaitingApproval")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.AwaitingApproval")),
				methodeName);

	}

	public static void click_ApprovedOrders() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.ApprovedOrders"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.ApprovedOrders")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.ApprovedOrders")),
				methodeName);

	}

	public static void click_DeniedOrders() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.DeniedOrders"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.DeniedOrders")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.DeniedOrders")),
						methodeName);

	}

	public static void enter_SearchTextField(String strSearchContent) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.SearchTf"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.SearchTf")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.SearchTf")),
				strSearchContent, methodeName);
	}

	public static void click_SearchIcon() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.SearchIcon"), 20);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.SearchIcon")));

		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.SearchIcon")),
						methodeName);

	}

	public static WebElement get_TableOrderNumber(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.TableRow") + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.OrderAwaitingApproval.TableRow.OrderNumberCell")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageOrders.OrderAwaitingApproval.TableRow")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.OrderAwaitingApproval.TableRow.OrderNumberCell")),
				methodeName);
	}

	public static void click_AwaitingApprovalDeny(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable") + "[" + i + "]";
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.DenyButton"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.DenyButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageOrders.OrderAwaitingApprovals.OrdersApprovalTable.DenyButton")),
				methodeName);

	}

}

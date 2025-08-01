package com.systemax.selenium.page;

import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class UserRoleVetificationPage extends BaseClass {


	 Actions action = new Actions(getInstance().getDriver());
	// static WebDriverWait wait = new WebDriverWait(driver, 50);
	public static WebElement   element;
	private static WebElement element1;

	/** The methodeName. */
	private static String methodeName = "";

	public static WebElement   AccountSetting() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='acct-settings']"));
		Log.info("Account setting found");
		return element;
	}

	public static WebElement   UserRolesAndSpendingLimitsLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='acct-settings-body']/div[1]/nav/ul/li[5]/a")); // *[@id="acct-settings-body"]/div[1]/nav/ul/li[5]/a
		Log.info("User Roles & spending limits found");
		return element;
	}

	public static WebElement   AddUserBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-user-btn']"));
		Log.info("Add User Btn found");
		return element;
	}

	public static WebElement   FirstnameTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='first-name']"));
		Log.info("First Name text box found");
		return element;
	}

	public static WebElement   LastnameTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='last-name']"));
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement   PhoneNumberTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='phone-number']"));
		Log.info("Phone number text box found");
		return element;
	}

	public static WebElement   EmailTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='email']"));
		Log.info("Email text box found");
		return element;
	}

	public static WebElement   SpendingLimitsTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='spend-limit']"));
		Log.info("Spending Limits text box found");
		return element;
	}

	public static WebElement   SubmitBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='user-roles-frm']/div[2]/button[1]"));
		Log.info("Spubmit Btn found");
		return element;
	}

	public static WebElement   UserRolePasswordTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='new-pwd']"));
		Log.info("User role password textboxfound");
		return element;
	}

	public static WebElement   UserRole() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='sort']//*[@class='select-box']"));
		Log.info("The user role  drop down is found");
		return element;
	}

	public static WebElement   AssignAdministrator() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='contact-select-role']"));
		Log.info("The user role administrator drop down is found");
		return element;
	}

	public static WebElement   SearchTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='view-extranet-users']/div/input"));
		Log.info("The search text box is found");
		return element;
	}

	public static WebElement   SearchButn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='search-icon']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("The search Button is found");
		return element;
	}

	public static WebElement   SelectCheckbox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='select-user']/input"));
		Log.info("The search Button is found");
		return element;
	}

	public static WebElement   DeleteBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='user-delete']"));
		Log.info("The delete Button is found");
		return element;
	}

	public static WebElement   SelectDisableDropDown() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='disable-enable-1']"));

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();
		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='disable-enable-1']/ul/li"));
		CommonMethods.ForciblygetText(getInstance().getDriver(), element1);
		return element;
	}

	public static WebElement   LogOutBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='page-container']/div[4]/header/nav/ul/li[2]/a[2]"));
		return element;
	}

	public static WebElement   LogOutBtn_CA() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='page-container']/header/nav[1]/ul/li[2]/a[1]"));
		return element;
	}

	public static boolean isLeftArrow2Displayed(String k) {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()" + k + "1]"));
	}

	public static boolean isRightArrow2Displayed(String k) {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(),
				By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()" + k + "2]"));
	}

	public static WebElement   rightArrow(String k) {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()" + k + "2]"))) {
			element = getInstance().getDriver().findElement(
					By.xpath("//*[@id='paging']//button[@class='prev-next'][@data-page=position()" + k + "2]"));
		} else {
			Reporter.log("No page is available");
		}
		return element;
	}

	public static void click_AddNewUserLink() throws ParseException, InterruptedException {
		Thread.sleep(2000);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath ==" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddNewUser"),
						2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddNewUser")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddNewUser")),
				methodeName);
	}

	public static void enter_FirstName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.FirstName")),
				element, methodeName);
	}

	public static void enter_LastName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.LastName")),
				element, methodeName);
	}

	public static void enter_PhoneNumber(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.PhoneNumber")),
				element, methodeName);
	}

	public static void enter_Extension(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.Extension")),
				element, methodeName);
	}

	public static void enter_EmailId(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EmailId")),
				element, methodeName);
	}

	public static void Select_AssignRole(String selectItem) throws Throwable {
		boolean IsAssignRoleLisBoxExist = CommonMethods.isElementPresent(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignRoleListBox")));
		Assert.assertTrue(IsAssignRoleLisBoxExist, "At Role Mgmt Add user page Role_Mgmt List Found");
		String assignRoleListBox = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignRoleListBox");

		String assignRolePreElementItem = PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.selectedUserRoles.preElementItem");
		String assignRolePostElementItem = PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.selectedUserRoles.postElementItem");
		if (IsAssignRoleLisBoxExist) {
			CommonMethods.select_ItemFromList(assignRoleListBox, assignRolePreElementItem, assignRolePostElementItem,
					selectItem);
		}
	}

	public static void Select_AssignSubRoleDynamic() throws Throwable {

		boolean IsAssignRoleLisBoxExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignSubBuyerAdminListBox")));
		Assert.assertTrue(IsAssignRoleLisBoxExist, "At SubRole Mgmt Add user page Role_Mgmt List Found");

		String assignRoleListBox = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignSubBuyerAdminListBox");

		String isAssignRoleListBoxDisabled = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(assignRoleListBox), "aria-disabled");
		if (!Boolean.valueOf(isAssignRoleListBoxDisabled)) {
			String assignRolePreElementItem = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.selectedSubBuyerAdmin.preElementItem");
			String assignRolePostElementItem = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.selectedSubBuyerAdmin.postElementItem");
			if (IsAssignRoleLisBoxExist) {

				CommonMethods.select_ItemFromListDynamic(assignRoleListBox, assignRolePreElementItem,
						assignRolePostElementItem);
			}
		} else {
			System.out.println("<-----Assign role either Admin or buyer selected------>");

		}

	}

	public static void Select_AssignedBuyerOrAdmin(boolean IsExistingUserAssignAsAdmin, String strAccountHolderName)
			throws Throwable {

		boolean IsAssignRoleLisBoxExist = CommonMethods.isElementPresent(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignSubBuyerAdminListBox")));
		Assert.assertTrue(IsAssignRoleLisBoxExist, "At SubRole Mgmt Add user page Role_Mgmt List Found");

		String assignRoleListBox = PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignSubBuyerAdminListBox");

		String isAssignRoleListBoxDisabled = CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(assignRoleListBox), "aria-disabled");
		if (!Boolean.valueOf(isAssignRoleListBoxDisabled)) {
			String assignRolePreElementItem = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.selectedSubBuyerAdmin.preElementItem");
			String assignRolePostElementItem = PropertyLoader.getInstance().getProperty(
					"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.selectedSubBuyerAdmin.postElementItem");
			if (IsAssignRoleLisBoxExist) {
				if (!IsExistingUserAssignAsAdmin) {
					CommonMethods.select_ItemFromListDynamic(assignRoleListBox, assignRolePreElementItem,
							assignRolePostElementItem);
				} else {
					CommonMethods.select_ItemFromList(assignRoleListBox, assignRolePreElementItem,
							assignRolePostElementItem, strAccountHolderName);

				}
			}
		} else {
			System.out.println("<-----Assign role either Admin or buyer selected------>");

		}

	}

	public static void enter_SpendingLimit(String element) {

		boolean isSpendingLimitTextBoxFieldEnabled = CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SpendingLimit")),
				"SpendingLimit").isEnabled();
		if (isSpendingLimitTextBoxFieldEnabled) {

			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);
			CommonMethods.enterText(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SpendingLimit")),
					element, methodeName);
		} else {
			System.out.println("<------Assign role either Admin or buyer selected------->");
		}
	}

	public static void click_AddUserButton() throws Throwable {
		int loopCount = 1;
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		// try {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath ==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddUserButton"), 2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddUserButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddUserButton")),
				methodeName);

		// CommonMethods.userSpecifiedScreenshot(getInstance().getDriver(),
		// "Createuserroleafterfillnecessarydetails");

		boolean isAddUserButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath ==" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddUserButton"),
				2);
		while (isAddUserButtonPresent && loopCount <= 5) {

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddUserButton")),
					methodeName);

			isAddUserButtonPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath ==" + PropertyLoader.getInstance()
							.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddUserButton"),
					2);

			loopCount++;
		}

		// loopCount = 0;
		// } catch (ElementClickInterceptedException e) {
		// boolean isAddUserButtonPresent =
		// CommonMethods.waitTillElementIsVisible(driver,
		// "xpath ==" + PropertyLoader.getInstance()
		// .getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddUserButton"),
		// 2);
		// while (isAddUserButtonPresent && loopCount <= 5) {
		//
		// CommonMethods.clickElement(driver,
		// By.xpath(PropertyLoader.getInstance().getProperty(
		// "AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddUserButton")),
		// methodeName);
		//
		// isAddUserButtonPresent = CommonMethods
		// .waitTillElementIsVisible(driver,
		// "xpath ==" + PropertyLoader.getInstance().getProperty(
		// "AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AddUserButton"),
		// 2);
		//
		// loopCount++;
		// }
		// }
	}

	public static void click_ShowMoreButton() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath ==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton"), 2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.ShowMoreButton")),
				methodeName);
	}

	public static WebElement   get_PaginationItemsTotalCount() throws ParseException, InterruptedException {
		Thread.sleep(1000);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.PaginationCountText"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.PaginationCountText")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty(
				"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.PaginationCountText")),
				methodeName);
	}

	public static void enter_SearchBox(String element) throws ParseException {
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchBox"),
						15);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchBox")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchBox")),
				element, methodeName);
	}

	public static void click_SearchButton() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath ==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchButton"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.SearchButton")),
				methodeName);
	}

	public static void click_DeleteIcon(String createdUserName, int i) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath =="
				+ PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList")
				+ "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.DeleteIcon"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.DeleteIcon")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]"
				+ PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.DeleteIcon")),
				createdUserName + " DeleteIcon");

	}

	public static WebElement   get_CreatedUserName(int i) throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.UserName"),
				5);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.UserName")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]"
				+ PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.UserName")),
				methodeName);
	}

	public static void click_EditIcon(String createdUserName, int i) throws ParseException {

		// methodeName =
		// CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
		// "_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath =="
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.EditIcon"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.EditIcon")));

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]"
				+ PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.EditIcon")),
				createdUserName + " EditIcon");

	}

	public static WebElement   get_contactName() throws ParseException, InterruptedException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EditUserRole.ContactName"),
						1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EditUserRole.ContactName")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EditUserRole.ContactName")),
				methodeName);
	}

	public static WebElement   get_assignRoleName() throws ParseException, InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignRoleListBox"),
				1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignRoleListBox")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignRoleListBox")),
				methodeName);
	}

	public static WebElement   get_assignBuyerorAdminName() throws ParseException, InterruptedException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignSubBuyerAdminListBox"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignSubBuyerAdminListBox")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.AssignSubBuyerAdminListBox")),
				methodeName);

	}

	public static String get_speendingLimit(String attribute) throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EditUserRole.SpeendingLimit"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EditUserRole.SpeendingLimit")));

		return CommonMethods.getAttributeValue(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.EditUserRole.SpeendingLimit")),
				attribute);
	}

	public static String get_ToggleButton(String attribute, int i) throws ParseException, InterruptedException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList")
				+ "[" + i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.ToggleButton"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.ToggleButton")));

		return CommonMethods.getAttributeValue(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]"
				+ PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.ToggleButton")),
				attribute);
	}

	public static void click_ToggleIcon(String createdUserName, int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath =="
				+ PropertyLoader.getInstance()
						.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList")
				+ "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.StatusToggleButton"),
				2);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]" + PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.StatusToggleButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGridList") + "["
				+ i + "]"
				+ PropertyLoader.getInstance().getProperty(
						"AccountsHomePage.ManageAccount.UserRoles&SpendingLimitsLink.CreatedUserGrid.StatusToggleButton")),
				createdUserName + methodeName);

	}

}

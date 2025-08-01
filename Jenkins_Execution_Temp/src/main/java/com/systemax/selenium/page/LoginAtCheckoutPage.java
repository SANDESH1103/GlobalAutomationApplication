package com.systemax.selenium.page;

import java.text.ParseException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.ElementPresent;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class LoginAtCheckoutPage extends BaseClass  {

	static String methodeName = "";

	
 static Actions action = new Actions(getInstance().getDriver());
	 WebDriverWait wait = new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30));
	public static WebElement element;

	public static String shippingAddressTxt;
	private static WebElement element1;

	public static WebElement quickOrder1() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'nav')]//*[contains(text(),'Quick')]")); // *[contains(@class,'nav')]//*[contains(text(),'Quick')]
		element.click();
		Log.info("quick order link is found");
		return element;

	}

	public static WebElement quickOrderAfterCheckout() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'nav')]//*[contains(text(),'Quick')]"));
		action.click(element).build().perform();
		Log.info("quick order link is found");
		return element;
	}

	public static WebElement itemNumberTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='quickOrderHeader_item1']"));
		Log.info("the item number textbox is found");
		return element;
	}

	public static WebElement changeCarrierButton() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='btn-carrier']"));
		Log.info("the change Carrier Button is found");
		return element;
	}

	public static WebElement selectCarrierButtonNew(String strElemet) {
		// element =
		// getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-collect-cont']/div[1]/div"));
		// Log.info("the change Carrier Button is found");
		// return element;

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-collect-cont']/div[1]/div"));
		Log.info("the cardNumber Textbox is found");

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();

		return element;
	}

	public static WebElement carrierAccountNo() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-account-num']"));
		Log.info("the carrier Account No is found");
		return element;
	}

	public static WebElement carrierPhoneText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-phone-num']"));
		Log.info("the carrier phone Textbox is found");
		return element;
	}

	public static WebElement carrierExtText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='carrier-ext']"));
		Log.info("the carrier ext Text is found");
		return element;
	}

	public static WebElement carrierExtTextNew() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-phone-ext']"));
		Log.info("the carrier ext Text is found");
		return element;
	}

	public static WebElement InvalidcarrierErrorText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-collect-cont']/div[1]/div/p"));
		Log.info("the carrier ext Text is found");
		return element;
	}

	public static WebElement InvalidAccountErrorText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-collect-cont']/div[3]/p"));
		Log.info("the carrier ext Text is found");
		return element;
	}

	public static WebElement InvalidPhoneErrorText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-collect-cont']/div[4]/p"));
		Log.info("the carrier ext Text is found");
		return element;
	}

	public static WebElement changeFreightCollectLink() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='freight-collect-btn']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the change Freight Collect link is found");
		return element;
	}

	public static WebElement changeFreightCollectCustNote() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='cust-note']"));
		Log.info("the change Freight Collect link is found");
		return element;
	}

	public static WebElement addNewCard() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='create-new-card']"));
		Log.info("the addNewCard Link is found");
		return element;
	}

	public static WebElement addNewCardSign() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='add-new-cont plus-center']/p"));
		Log.info("the addNewCard Link is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement carrierList(int k) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='freight-list']/li[" + k + "]"));
		return element;
	}

	public static WebElement carrierListNew(int k) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='select-carrier-list']/option[" + k + "]"));
		return element;
	}

	public static WebElement changePrepay() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='change-prepay']"));
		Log.info("the change Pay link is found");
		return element;
	}

	public static WebElement quantityTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='quickOrderHeader_qty1']"));
		element.clear();
		Log.info("the quantity text box  is found");
		return element;
	}

	public static WebElement addItemsToCartbtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='quick_order']/div/input"));
		Log.info("the Add items to cart button is found");
		return element;
	}

	public static WebElement addToCart() throws InterruptedException {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='cartProdDetail']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartProdDetail']"));
		Log.info("Add Item to Cart button is found");

		return element;
	}

	public static WebElement configurationNeededItem() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='ajaxEror']/div/div[2]/span[2]/a"));
		Log.info("the configurationNeededItem is found");
		return element;
	}

	public static WebElement ContainerBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='config_1']/span[1]"));
		Log.info("the ContainerBox is found");
		return element;
	}

	public static WebElement ContainerItem() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='config_1']/ul/li[1]/p"));
		Log.info("the ContainerItem is found");
		return element;
	}

	public static WebElement addToCartbtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartProdDetail']"));
		Log.info("the addToCartbtn button is found");
		return element;
	}

	public static WebElement checkOutFromItems() throws InterruptedException {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='addToCart_popUp']/div/div[3]/p/a[2]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addToCart_popUp']/div/div[3]/p/a[2]"));
		Log.info("Check Out button is found");

		return element;
	}

	public static WebElement CheckOutbtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartCheckout']"));
		Log.info("the Checkout  button is found");
		return element;
	}

	public static WebElement customErrMsg() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='customErrMsg']/span"));
		Log.info("the customErrMsg is found");
		return element;
	}

	// *[@id="input-grp-card-number"]/label/span[1]
	// *[@id="input-grp-card-holder"]/label/span[1]

	// *[@id="exp-month-type-select"]/p
	// *[@id="exp-year-type-select"]/p

	// *[@id="payment-frm"]/fieldset[2]/div[1]/label
	// *[@id="bill-address-line-2"]/label/span

	// *[@id="bill-zip-grp"]/label
	// *[@id="payment-frm"]/div[3]/button[1]

	public static WebElement cardNumberTextBox(String strElemet) {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='input-grp-card-number']"));
		Log.info("the cardNumber Textbox is found");

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();

		return element;
	}

	public static WebElement cardNumberTextBoxNew(String strElemet) throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='card-number']"));
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='card-number']"));
		Log.info("the cardNumber Textbox is found");

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();

		return element;
	}

	public static WebElement ClearcardNumberTextBox(String strElemet) {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='card-number']"));
		Log.info("the cardNumber Textbox is found");

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		// actions.sendKeys(strElemet);

		actions.build().perform();

		return element;
	}

	public static WebElement cardHolderNameTextBox(String strElemet) {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='input-grp-card-holder']"));
		Log.info("the cardHolder Name Textbox is found");

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();
		return element;
	}

	public static WebElement cardHolderNameTextBoxNew(String strElemet) throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cardHolderName']"));
		Log.info("the cardHolder Name Textbox is found");

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='cardHolderName']"));

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();
		return element;
	}

	public static WebElement expMonthDropDownNew(int k) throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='exp-month-type-select']"));
		Log.info("the Exp month listbox is found");
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();

		Thread.sleep(1000);

		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='exp-month-type-select']/ul/li[" + k + "]"));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
				By.xpath("//*[@id='exp-month-type-select']/ul/li[" + k + "]"));

		element1.click();
		return element;
	}

	public static WebElement expMonthDropDownNewAddCard(int k) throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='expirationMon']"));

		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='expirationMon']"));
		// element.sendKeys(k);

		Log.info("the Exp month listbox is found");
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();

		Thread.sleep(1000);

		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='expirationMon']/option[" + k + "]"));
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='expirationMon']/option[" + k + "]"));

		element1.click();

		return element;
	}

	public static WebElement expYearDropDownNew(int k) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='exp-year-type-select']"));

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();

		Thread.sleep(1000);

		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='exp-year-type-select']/ul/li[" + k + "]"));
		element1.click();
		return element;
	}

	public static WebElement expYearDropDownNewAddCard(int k) throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='expirationYear']"));
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='expirationYear']"));

		// element.sendKeys(k);

		// element.sendKeys("[" + k "]");

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);

		// actions.sendKeys("2024");
		actions.click();
		actions.build().perform();

		Thread.sleep(1000);

		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='expirationYear']/option[" + k + "]"));
		element1.click();

		return element;
	}

	public static WebElement addressLine1TextBox(String strElemet) {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='payment-frm'] //*[contains(@for,'address-1')]/span[1]"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();

		Log.info("the addressLine1TextBox is found");
		return element;
	}

	public static WebElement addressLine2TextBox(String strElemet) {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='payment-frm'] //*[contains(@for,'address-2')]/span[1]"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();

		Log.info("the AddressLine2 Text is found");
		return element;
	}

	public static WebElement zipCodeTextBox(String strElemet) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='payment-frm'] //*[contains(@for,'bill-zip')]/span[1]"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();
		// element.sendKeys(strElemet);
		Thread.sleep(1000);
		Log.info("the zipCode Textbox is found");
		return element;
	}

	public static WebElement cvcTextBox(String strElemet) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='security-code']"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();
		Thread.sleep(1000);

		// Reporter.log("Entering CVV for Card if CVV textbox exist");
		// Thread.sleep(1000);
		// cvvTxtBox().sendKeys("1234");
		// if (CardPaymentType().getText().contains("American")) {
		// Reporter.log("CVV No is " + 1234);
		// cvvTxtBox().sendKeys("1234");
		// } else {
		// Reporter.log("CVV No " + 123);
		// cvvTxtBox().sendKeys((String.valueOf(123)));
		// }
		// cvvTxtBox().sendKeys(Keys.TAB);
		// Log.info("the cvcCode Text is found");

		return element;
	}

	public static WebElement cvcTextBoxNew(String strElemet) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cvv']"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElemet);
		actions.build().perform();
		Thread.sleep(1000);

		return element;
	}

	public static WebElement saveCCChkBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='save-card-checkbox']"));
		Log.info("The Save CC 'check box' is found");
		return element;
	}

	public static WebElement saveCCChkBoxNew() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='setSaveCard']"));
		Log.info("The Save CC 'check box' is found");
		return element;
	}

	public static WebElement setAsDefaultChkBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='default-checkbox']"));
		Log.info("The se tAs Default 'check box' is found");
		return element;
	}

	public static WebElement billingAddSameAsChkBox() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='billingShippingSame']"));
		Log.info("The se tAs Default 'check box' is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement setAsDefaultChkBoxNew() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='setPayDefault']"));
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath("//*[@id='setPayDefault']"));
		Log.info("The se tAs Default 'check box' is found");
		return element;
	}

	// *[@id="save-card-checkbox"]

	// *[@id="security-code"]
	// *[@id="payment-frm"]/fieldset[1]/div[1]/div[3]/div[3]/label/span[1]

	public static WebElement addPaymentButton() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='payment-frm'] //*[contains(@class,'continue-btn')]"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();
		Log.info("the addPayment Button is found");
		return element;
	}

	public static WebElement saveCardNew() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='buttons']/button"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		// Actions actions = new Actions(getInstance().getDriver());
		// actions.moveToElement(element);
		// actions.click();
		// actions.build().perform();
		Log.info("the addPayment Button is found");
		return element;
	}

	public static WebElement CreateAccsaveCardNew() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='payment-option-one']/div[5]/button[1]"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();
		Log.info("the addPayment Button is found");
		return element;
	}

	public static WebElement creditCardAlreadyExistError() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='payment-frm'] //*[@class='header-msg error']"));
		Log.info("the credit Card Already ExistError text is found");
		return element;
	}

	public static WebElement CardHolderNameEmptyError() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='invalid-name']"));
		Log.info("the credit Card holder name is not valid  text is found");
		return element;
	}

	public static WebElement lengthTxtBoxBox() {
		element = getInstance().getDriver()
				.findElement(By.xpath(".//*[@id='cartUpdateForm']/table/tbody/tr[1]/td[1]/div[2]/div/div[2]/input"));
		Log.info("the length text box  is found");
		return element;
	}

	public static WebElement CheckOutbtn1() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartCheckout']"));
		Log.info("the Checkout1  button is found");
		return element;
	}

	public static WebElement userNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='memberUsername']"));
		Log.info("the user name textbox is found");
		return element;
	}

	public static WebElement passwordTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='memberPassword']"));
		Log.info("the password textbox is found");
		return element;
	}

	public static WebElement continueBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div[2]/a"));
		Log.info("the continue btn is found");
		return element;
	}

	public static WebElement checkOut3Btn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartCheckout']"));
		Log.info("the Checkout3  btn is found");
		return element;
	}

	public static WebElement globaltermsChkbox() {
		element = getInstance().getDriver().findElement(By.id("globalTerms"));
		Reporter.log("Globalterms Chkeck box element accessed");
		// element.click();
		Log.info("the global terms check box is found");
		Reporter.log("Globalterms Chkeck box element returned");
		return element;
	}

	public static WebElement truckShipmenttermsChkbox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='truckShipmentTerms']"));
		Reporter.log("truckShipmentterms  Chkeck box element accessed");
		// element.click();
		Log.info("the truck shipment terms check box is found");
		Reporter.log("truckShipmentterms Chkeck box element returned");
		return element;
	}

	public static WebElement addPaymentMethodBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='editPaymentMethod']"));
		Log.info("the add Payment method  btn is found");
		return element;
	}

	public static WebElement cardNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='creditCardName']"));
		Log.info("the cardName text box  is found");
		return element;
	}

	public static WebElement cardNumberTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='creditCardNumberTemp']"));
		Log.info("the cardNumber text box  is found");
		return element;
	}

	public static WebElement expMonthDropDown(String k) throws Throwable {
		element = getInstance().getDriver().findElement(By.id("exp-month-type-select"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();
		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='exp-month-type-select']/ul/li[" + k + "]"));
		element1.click();
		return element;
	}

	public static WebElement expMonthDropDown(int k) {
		element = getInstance().getDriver().findElement(By.id("creditCardExpMonth"));

		// action.click(element).build().perform();

		new Select(getInstance().getDriver().findElement(By.id("creditCardExpMonth"))).selectByIndex(k);
		return element;
	}

	public static WebElement expYearDropDown(int k) {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='creditCardExpYear']"));

		// action.click(element).build().perform();

		new Select(getInstance().getDriver().findElement(By.xpath(".//*[@id='creditCardExpYear']"))).selectByIndex(k);
		return element;
	}

	public static WebElement cvvTxtBox() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='security-code']"));
		return element;
	}

	public static WebElement CardPaymentType() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='midsec']/ul/li[3]/div[3]/span[2]"));
		return element;
	}

	public static WebElement updatePaymentMethodBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='applyChangeBtn']/input"));
		Log.info("the update Payment method  btn is found");
		return element;
	}

	public static WebElement completeOrderBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='completeOrderEnabled']"));
		Log.info("the complete order  btn is found");
		return element;
	}

	public static WebElement homePage() {
		element = getInstance().getDriver().findElement(By.cssSelector("#logo > a > img"));
		Log.info("the Home Page logo Image is found");
		return element;
	}

	public boolean editPaymentMethod() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='logo']/a/img"));
		Log.info("the edit payment method  btn is found");
		if (element.isSelected()) {
			return true;
		} else {
			return false;
		}
	}

	/** checkout with paypal **/

	public static WebElement payPalRadioBtn() {
		element = getInstance().getDriver().findElement(By.xpath("html/body/div[3]/form/div[2]/div[2]/div[2]/div[2]/div[2]/div/input"));
		Log.info("the paypal radio btn is found");
		element.click();
		return element;
	}

	public static WebElement payPalRadioBtnNew() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='creditcards_paypal']"));
		Log.info("the paypal radio btn is found");
		// element.click();
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement payPalRadioBtnImg() {
		element = getInstance().getDriver().findElement(By.xpath("html/body/div[3]/form/div[2]/div[2]/div[2]/div[3]/div[2]/a/img"));
		Log.info("the paypal radio img is found");
		element.click();
		return element;
	}

	public static WebElement payPalRadioBtnImgNew() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='paypal-express-btn']/p/a/img"));
		Log.info("the paypal radio img is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		// element.click();
		return element;
	}

	public static WebElement payPalEmailId() throws InterruptedException {
		List<WebElement> frameList = getInstance().getDriver().findElements(By.tagName("iframe"));
		System.out.println("The n of frames are :" + frameList.size());

		getInstance().getDriver().switchTo().frame(1);
		element = getInstance().getDriver().findElement(By.name("login_email"));

		element.sendKeys("sm@systemax.com");
		return element;
	}

	public static WebElement payPalPassword() {
		element = getInstance().getDriver().findElement(By.id("password"));
		Log.info("the paypal password  is found");
		// element.clear();
		return element;
	}

	public static WebElement payPalLoginBtn() {
		element = getInstance().getDriver().findElement(By.xpath("html/body/div[1]/section/div/div/form/div[3]/button"));
		Log.info("the paypal radio img is found");
		element.click();
		return element;

	}

	public static WebElement editPaymentMethodPaypal() {

		element = getInstance().getDriver().findElement(By.id("editPaymentMethod"));
		Log.info("the edit payment method  btn is found");
		element.click();
		return element;

	}

	public static WebElement payPalContinuewBtn() throws InterruptedException {

		// JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
		element = getInstance().getDriver().findElement(By.id("button"));
		// element = getInstance().getDriver().findElement(By.id("confirmButtonTop"));
		Log.info("the paypal after logged in continue btn is found");

		// js.executeScript("argument[0].click()", element);

		element.click();
		return element;

	}

	public static WebElement amexRadioBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='paymentMethodKey_amexPay']"));

		CommonMethods.isElementPresentbyCountAndAssert(getInstance().getDriver(), By.xpath("//*[@id='paymentMethodKey_amexPay']"),
				new Object() {
				}.getClass().getEnclosingMethod().getName());

		element.click();
		return element;

	}

	public static WebElement amexRadioBtnImg() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='amex-express-checkout']/img"));

		element.click();
		return element;

	}

	public static WebElement amexUserId() {

		// element = getInstance().getDriver().findElement(
		// By.xpath(".//input[@type='text'and@class='form-control input-lg
		// username' and@placeholder='User ID']")); //
		// *[@id="container"]/div/div/form/div[1]/input

		element = getInstance().getDriver().findElement(By.xpath(".//input[contains(@placeholder,'User ID')]"));

		element.clear();
		return element;

	}

	public static WebElement amexPassword() {
		// element = getInstance().getDriver().findElement(By.xpath(
		// ".//input[@type='password'and@class='form-control input-lg'
		// and@title='Enter your Password' and@placeholder='Password']"));

		element = getInstance().getDriver().findElement(By.xpath(".//input[contains(@placeholder,'Password')]"));

		element.clear();
		return element;

	}

	public static WebElement amexNextBtn() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='loginNextBtn']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='loginNextBtn']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='payChoosecard']"));
		}

		element.click();
		return element;
	}

	public static WebElement closeButtonOnPaymentMethodUpdateForm() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='paymentMethodUpdateForm']/div[1]/a"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='paymentMethodUpdateForm']/div[1]/a"));

			element.click();
		}
		return element;
	}

	public static WebElement amexReturnTopurchaseBtn() {
		element = getInstance().getDriver().findElement(By.xpath("html/body/div/form[2]/div/div[2]/div[1]/div[4]/div[2]/div"));

		element.click();
		return element;

	}

	public static WebElement editShippingAddressBtn() {
		element = getInstance().getDriver().findElement(By.xpath("html/body/div[1]/div/ul/li[2]/div[2]/a"));

		element.click();
		return element;

	}

	public static WebElement selectShippingAddressBtn(int index) {

		Select se = new Select(getInstance().getDriver().findElement(By.id("savedAddresses")));
		List<WebElement> dropDownValues = se.getOptions();
		int count = dropDownValues.size();
		System.out.println("The size of the drop down is " + count);
		se.selectByIndex(index);
		return element;

	}

	public static WebElement updateShippingAddressBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//input[@type='submit'and@class='btn update' and@value='Update']"));
		// element.click();

		return element;

	}

	public static WebElement shippingAddressVerifyTxt() {
		element = getInstance().getDriver().findElement(By.xpath("html/body/div[1]/div/ul/li[2]"));
		shippingAddressTxt = element.getText();
		return element;

	}

	public static WebElement changeQuantitytn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='orderLineNumber_1']"));
		Log.info("The Change quantity btn is found");
		return element;

	}

	public static WebElement changeQuantitTxtBox() {

		// element =
		// getInstance().getDriver().findElement(By.xpath(".//*[@id='qty_30051141_4815']"));
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='qty_']"));
		element.clear();
		// JavascriptExecutor js = ((JavascriptExecutor) getInstance().getDriver());
		// js.executeScript("document.getElementById('qty_30051141_4815').value='12'");
		// js.executeScript("document.getElementById('qty_30051141_4815').setAttribute('value',
		// '12')");

		Log.info("The Change quantity Txt Box is found");
		return element;

	}

	public static WebElement applyChnageBtn() {

		element = getInstance().getDriver().findElement(By.className("btn_apply_change"));

		Log.info("The apply change btn is found");
		return element;

	}

	public static WebElement quantityTxtOrder() {
		element = getInstance().getDriver().findElement(
				By.xpath(".//*[@id='checkoutViewForm']/div/div[1]/table/tbody/tr/td[1]/div[2]/div[2]/div/span[2]"));
		Log.info("The quantity txt  is found");
		return element;

	}

	/** page Objects for Add New Reciepients **/

	public static WebElement mulitpleShippingMsg() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='shipping-method']"));
		Log.info("The mulitpleShipping Msg is found");
		return element;

	}

	public static WebElement mulitpleShippingAddressBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='prepay-btn']"));
		Log.info("The mulitple shipping address button is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement logInLink() {
		Log.info("Verifying 'Log in' Link ");
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'header')] //*[contains(text(),'Log ')]"));
		Log.info("the Log in Link is found");
		return element;
	}

	public static WebElement addNewDestinationBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='multi_cart_id2']/div[2]/div[3]/div[1]/div/div[1]"));
		Log.info("The add new destination button is found");
		return element;
	}

	public static WebElement shipAdditionalAddresBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='address-grp-1'] //*[contains(@class, 'btn-additional')]"));
		Log.info("The add new destination button is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement addNewDestinationBtn(int k) {
		element = getInstance().getDriver()
				.findElement(By.xpath("//*[@id='address-grp-" + k + "'] //*[contains(@class, 'btn-new-dest')]"));
		Log.info("The add new destination button is found");
		return element;
	}

	public static WebElement shipAdditionalAddresBtn(int k) throws Throwable {
		element = getInstance().getDriver()
				.findElement(By.xpath("//*[@id='address-grp-" + k + "'] //*[contains(@class, 'btn-additional')]"));
		Log.info("The add new destination button is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement shipToAddressList2(int k) {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='multiship-address-sel-" + k + "']"));
		Log.info("The shipToAddress List2 is found");
		return element;
	}

	public static WebElement shipToAddressList2Item2(int listBoxIndex) throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='multiship-address-box-" + listBoxIndex + "']/ul/li[2]"));
		Log.info("The shipToAddressList2 Item2 is found");

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement shipToAddressListSelection(int k) throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='multiship-address-sel-" + k + "']"));
		Log.info("The shipToAddress List2 is found");
		// element.getText();
		System.out.println("Selected Address is => " + element.getText());
		// CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement shipToAddressRandomItemSelection(int listBoxIndex, int itemIndex) throws Throwable {
		element = getInstance().getDriver().findElement(
				By.xpath("//*[@id='multiship-address-box-" + listBoxIndex + "']/ul/li[" + itemIndex + "]"));
		Log.info("The shipToAddressList2 Item2 is found");
		System.out.println("ADDRESS  TO BE SELECTED IS => " + element.getText());
		// CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static void shipToAddressRandomListAndItemSelction(int listBoxIndex, int itemIndex) throws Throwable {
		System.out.println(
				"Selecting Listbox with listBoxIndex=> " + listBoxIndex + " & itemIndex=> " + itemIndex + "...");

		shipToAddressListSelection(listBoxIndex).click();

		Thread.sleep(1000);
		System.out.println("Selecting itemIndex...");
		shipToAddressRandomItemSelection(listBoxIndex, itemIndex).click();

	}

	public static WebElement addNewReciepientsBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='newRecipientAddress']"));
		Log.info("The add new destination button is found");
		return element;
	}

	public static WebElement addNewReciepientsFirstNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='first-name']"));
		Log.info("The first name text box is found");
		return element;

	}

	public static WebElement addNewReciepientsLastNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='last-name']"));
		Log.info("The last name text box is found");
		return element;

	}

	public static WebElement addNewReciepientsCompanyNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='companyName']"));
		Log.info("The company  name text box is found");
		return element;

	}

	public static WebElement addNewReciepientsFirstAddressTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='ship-address-1']"));
		Log.info("The address one  text box is found");
		return element;

	}

	public static WebElement addNewReciepientsSecondAddressTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='ship-address-2']"));
		Log.info("The address second text box is found");
		return element;

	}

	public static WebElement addNewReciepientsZipTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='ship-zip']"));
		Log.info("The zip text box is found");
		return element;

	}

	public static WebElement addNewReciepientsPhoneTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='phone-number']"));
		Log.info("The Phone Number text box is found");
		return element;
	}

	public static WebElement addNewReciepientsExtTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='phone-ext']"));
		Log.info("The Extension text box is found");
		return element;
	}

	public static WebElement addNewReciepientsSaveShippingAddressCheckBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='save-address-checkbox']"));
		Log.info("The Save shipping address checkbox is found");
		return element;
	}

	public static WebElement addNewReciepientsSubmitBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='continue-btn']"));
		Log.info("The submit button is found");
		return element;
	}

	public static WebElement KeepThisAddAsItIs() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='as-entered-btn']"));
		Log.info("The KeepAddAsItIs  Button is found");
		return element;
	}

	public static WebElement saveChangesBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='multi-shipping']/button[2]"));
		Log.info("The submit button is found");
		return element;
	}

	public static WebElement addNewReciepientsCancelBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='submitFields']/a"));
		Log.info("The cancel button is found");
		return element;

	}

	public static WebElement addNewReciepientsContinueBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div[2]/a"));
		Log.info("The continue button is found");
		return element;

	}

	public int addNewReciepientsAddressDropDown() throws InterruptedException {
		Thread.sleep(3000);
		List<WebElement> addressDropDownList = getInstance().getDriver()
				.findElements(By.xpath("//*[@class='myInput text-ellipsis']"));

		int addressDropDownListCount = addressDropDownList.size();
		System.out.println("The no of addresses in the drop down are" + addressDropDownListCount);
		return addressDropDownListCount;
	}

	public static WebElement AddressDropDown() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='myInput text-ellipsis']"));
		Log.info("The continue button is found");
		return element;
	}

	public static WebElement editFirstShippingAddressTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='edit-ship-address-1']"));
		Log.info("The edit address one  text box is found");
		return element;

	}

	public static WebElement editSecondShippingAddressTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='edit-ship-address-2']"));
		Log.info("The edit address one  text box is found");
		return element;

	}

	public static WebElement addNewReciepientsCallPriorToDeliveryCheckBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@id,'3_accessoryCharge...')]"));
		Log.info("The call prior to delivery checkbox is found");
		return element;
	}

	/** Billing information after login at checkout **/

	public static WebElement addressBookDropDown() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='savedAddresses']"));
		Log.info("The address book drop down is found");
		return element;

	}

	public static WebElement billingFirstNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='billing_firstName']"));
		Log.info("The first name text box is found");
		return element;

	}

	public static WebElement billingLastNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='billing_lastName']"));
		Log.info("The billing last name textbox is  found");
		return element;

	}

	public static WebElement billingCompanyTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='billing_company']"));
		Log.info("The billing Company name text box is found");
		return element;

	}

	public static WebElement billingStreetOneTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='billing_street1']"));
		Log.info("The billing street address one is found");
		return element;

	}

	public static WebElement billingStreetSecondTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='billing_street2']"));
		Log.info("The billing street address second is found");
		return element;

	}

	public static WebElement billingZipCodeTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='billing_zip']"));
		Log.info("The billing zip code txt box is found");
		return element;

	}

	public static WebElement billingPhoneTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='billing_phone']"));
		Log.info("The billing phone txt box is found");
		return element;

	}

	public static WebElement billingExtensionTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='billing_phoneExt']"));
		Log.info("The billing phone txt box is found");
		return element;

	}

	public static WebElement billingSameAsShippingChkBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='billingShippingSame']"));
		Log.info("The billing same as shipping check box is found");
		return element;
	}

	public static WebElement shippingFirstNameTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shipping_firstName']"));
		Log.info("The shipping first name text box is found");
		return element;
	}

	public static WebElement shippingLastNameTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shipping_lastName']"));
		Log.info("The shipping last name text box is found");
		return element;
	}

	public static WebElement shippingCompanyNameTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shipping_company']"));
		Log.info("The shipping company name text box is found");
		return element;
	}

	public static WebElement shippingStreetOneTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shipping_street1']"));
		Log.info("The shipping street one address text box is found");
		return element;
	}

	public static WebElement shippingStreetSecondTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shipping_street2']"));
		Log.info("The shipping street second address text box is found");
		return element;

	}

	public static WebElement shippingZipCodeTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shipping_zip']"));
		Log.info("The shipping zip code text box is found");
		return element;

	}

	public static WebElement shippingPhoneTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shipping_phone']"));
		Log.info("The shipping phone text box is found");
		return element;

	}

	public static WebElement shippingPhoneExtensionTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shipping_phoneExt']"));
		Log.info("The shipping phone extension text box is found");
		return element;

	}

	public static WebElement shippingSaveThisShippingAddresCheckbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='saveShippingAddressFlag']"));
		Log.info("The shipping save this shipping address check box is found");
		return element;

	}

	/** Payment method open card **/

	public static WebElement paymentMethodOpenCreditRadioBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='paymentMethodKey_opencredit']"));
		Log.info("The payment method open credit radio btn is found");
		return element;

	}

	public static WebElement OpenCreditRadioBtnNew() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='creditcards_opencredit']"));
		Log.info("The payment method open credit radio btn is found");
		// element.click();
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;

	}

	public static WebElement paymentMethodOpenCreditPOTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='purchaseOrderNumber']"));
		Log.info("The payment method open credit PO text box is found");
		return element;

	}

	public static WebElement paymentMethodOpenCreditContinueBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='signinContinueCheckout']/a[1]"));
		Log.info("The payment method open credit continue btn is found");
		return element;

	}

	public static WebElement saveCardFlagCheckBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='saveCardFlag']"));
		Log.info("The saveCardFlag checkbox is found");
		return element;
	}

	public static WebElement customeError() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='customErrMsg']/span"));
		Log.info("The saveCardFlag checkbox is found");
		return element;
	}

	public boolean isCvvTextBoxElementDisplayed() {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.name("Ecom_Payment_Card_Verification"));
	}

	public boolean istruckShipmentTermsElementDisplayed() {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.xpath("//*[@id='truckShipmentTerms']")); // *[@id="truckShipmentTerms"]
	}

	public boolean isglobaltermsChkboxElementDisplayed() {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.id("globalTerms"));
	}

	public static WebElement otherPaymentMethodsTab() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='other-pay-tab']/h4"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the otherPaymentMethods Tab is found");
		return element;
	}

	public static WebElement savedCCsTab() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='saved-cards-tab']/h4"));
		Log.info("the savedCCs Tab is found");
		return element;
	}

	public static WebElement selectSavedCCRadioBtn(String strCCType) {

		String strElement = "//*[@id='saved-cards'] //*[contains(@class,'payment-container')] //*[contains(@class,'card-type "
				+ strCCType + "')]";

		strElement = "//*[@id='saved-cards'] //*[contains(@class,'card-type " + strCCType + "')]";

		System.out.println("strElement => " + strElement);
		element = getInstance().getDriver().findElement(By.xpath(strElement));

		Log.info("the savedCCs of type " + strCCType + " is found");
		return element;
	}

	public static WebElement OpenCreditPurchaseOrderNoTextBox() {
		element = getInstance().getDriver().findElement(
				By.xpath("//*[@id='other-methods'] //div[@class='open-credit-payment'] //*[@id='purchase-number']"));
		Log.info("the OpenCreditPurchaseOrderNo TextBox is found");
		return element;
	}

	public static WebElement OpenCreditPurchaseOrderNoTextBoxNew() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='purchaseOrderNo']"));
		Log.info("the OpenCreditPurchaseOrderNo TextBox is found");
		return element;
	}

	public static WebElement OpenCreditApplyBtn() {
		element = getInstance().getDriver().findElement(
				By.xpath(" //*[@id='other-methods'] //div[@class='open-credit-payment'] //*[@id='btn-apply']"));
		Log.info("the OpenCreditApply Button is found");
		return element;
	}

	public static WebElement payWithPayPalBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='other-methods'] //div[@class='paypal-payment ']/p[2]/a/img"));
		Log.info("the payWithPalBtn is found");
		return element;
	}

	public static WebElement payWithAmexExpressBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='amex-express-checkout']/button"));
		Log.info("the amexExpress Btn is found");
		return element;
	}

	public static WebElement completeOrderButton() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='complete-btn']"));
		return element;
	}

	public static WebElement itemFromAddList(int k) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='ship-address-list']/li[" + k + "]"));
		return element;
	}

	public static WebElement changeAddList(int k) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@id,'swiper-wrapper-')]/div[" + k
				+ "]/div//*[@class='card-address-cont address-slider']"));
		return element;
	}

	public static WebElement calculateShippingLink() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='calculate-shipping-btn']"));
		return element;
	}

	public static WebElement calculateShippingZipTextBox() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='change-zip']"));
		return element;
	}

	public static WebElement estimateButton() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='btn-estimate']"));
		return element;
	}

	public static WebElement clikHereforCanadaLink() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='btn-estimate']"));
		return element;
	}

	public static WebElement getEstimateTaxAmt() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-summary']/p[2]/span/span"));
		return element;
	}

	public static WebElement CityTextBox() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='city']"));
		return element;
	}

	public static WebElement ZipCodeTextBox() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='zip']"));
		return element;
	}

	public static WebElement LookUpRateBtn() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='lookupBtn']"));
		return element;
	}

	public static WebElement getExtimateTax() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='summary']/b"));
		return element;
	}

	public static WebElement AcceptBtn() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("/html/body/div[3]/div[2]/a"));
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.build().perform();
		return element;
	}

	public static WebElement selectCityDropDown(int k) throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='select2-country-container']"));
		Log.info("the Select city listbox is found");

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();

		actions.build().perform();
		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='exp-month-type-select']/ul/li[" + k + "]"));
		CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(),
				By.xpath("//*[@id='exp-month-type-select']/ul/li[" + k + "]"));

		element1.click();
		return element;
	}

	public static WebElement ChangeFreightCollectLink() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='change-freight']"));
		Log.info("the change Freight collect link is found");
		return element;
	}

	public static WebElement ChangePrepayAndAddToInvoiceLink() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='change-prepay']"));
		Log.info("the change to Prepay and add to invoice link is found");
		return element;
	}

	public static WebElement InventoryClearanceLink() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='services'] //*[contains(text(),'Inventory Clearance')]"));
		Log.info("the Inventory Clearance link is found");
		return element;
	}

	public static WebElement InventoryClearanceItem() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='clearance-page-body']/div[4]/section[1]/ul/li[1]/div[2]/p/a"));
		Log.info("the Inventory Clearance item is found");
		return element;
	}

	public static WebElement InventoryClearanceItem_CA() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='clearance-page-body']/div[4]/section[2]/div[2]/div[1]/a/p"));
		Log.info("the Inventory Clearance item is found");
		return element;
	}

	public static WebElement AddToCartBtn() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-cart-main']"));
		Log.info("the Add to Cart is found");
		return element;
	}

	public static WebElement ClearancePrice() throws ParseException {
		element = getInstance().getDriver()
				.findElement(By.xpath("//*[@id='product-detail-body']" + "/section[1]/div[2]/div[1]/p[2]/text()"));
		Log.info("the Clearance price is found");
		return element;
	}

	public static WebElement OriginalPrice() throws ParseException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='product-detail-body']/section[1]/div[2]/div[1]/p[1]/span"));
		Log.info("the Original price is found");
		return element;
	}

	public static WebElement CheckoutBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='slide-cart-buttons']/a"));
		Log.info("the Clearance price is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement getCVVLengthErrorText() {
		element = getInstance().getDriver().findElement(By.id("fld-msg-error-cardSecError"));
		Log.info("the CVV invalid length error text is found");

		return element;
	}

	public static WebElement getSelectCarrierErrorText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='fld-msg-error-cardSecError']"));
		Log.info("the select carrier error text is found");

		return element;
	}

	public static WebElement getAccountRequiredErrorText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='input-grp error']/label"));
		Log.info("the select Account no error text is found");

		return element;
	}

	public static WebElement getPhoneRequiredErrorText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cc-phone-not-valid']"));
		Log.info("the select phone no error text is found");

		return element;
	}

	public static WebElement changeQtyBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='btn-change']"));
		Log.info("the Qty change btn is found");

		return element;
	}

	public static WebElement changeQtyTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='change-qty']"));
		Log.info("the Qty change text box is found");

		return element;
	}

	public static WebElement changeQtyNewTextBox() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='qtyInput1']"));
		CommonMethods.ForciblygetText(getInstance().getDriver(), element);
		Log.info("the Qty change text box is found");

		return element;
	}

	public static WebElement UpdateQtyBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='btn-update']"));
		Log.info("the update qty btn is found");

		return element;
	}

	public static WebElement UpdateQtyBtnNew() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='update']/a"));
		Log.info("the update qty btn is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement RemoveItemBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='btn-remove']"));
		Log.info("the update qty btn is found");

		return element;
	}

	public static WebElement RemoveItemBtnNew() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='remove']/a"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the update qty btn is found");

		return element;
	}

	public static WebElement ShoppingCartText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='left-container']/p"));
		Log.info("the update qty btn is found");

		return element;
	}

	public static WebElement getQty() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='product-ordered']/div/div[2]/div[4]"));
		Log.info("the update qty btn is found");

		return element;
	}

	public static WebElement addAddressButton() throws Throwable {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-address-btn']"));
		Log.info("Add address is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		// System.out.println("Account no displayed =>" +element );
		return element;
	}

	public static WebElement AddPaymentButton() throws Throwable {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-payment-btn']"));
		Log.info("Add payment is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		// System.out.println("Account no displayed =>" +element );
		return element;
	}

	public static WebElement CardNumberTextBox(String strElement) {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='card-number']"));
		Log.info("Add address is found");
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElement);
		actions.build().perform();
		return element;
	}

	public static WebElement CardNameTextBox(String strElement) {

		element = getInstance().getDriver().findElement(By.xpath("//*[@class='input-grp']//*[contains(@for,'card-name')]/span[1]"));
		Log.info("Add address is found");
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElement);
		actions.build().perform();
		return element;
	}

	public static WebElement ZipCodeTextBox(String strElement) {

		element = getInstance().getDriver().findElement(By.xpath("//*[@class='input-grp']//*[contains(@for,'bill-zip')]/span[1]"));
		Log.info("Add address is found");
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElement);
		actions.build().perform();
		return element;
	}

	public static WebElement CvcTextBox(String strElement) {

		element = getInstance().getDriver()
				.findElement(By.xpath("//*[@class='input-grp cvc-code']//*[contains(@for,'sec-code')]/span[1]"));
		Log.info("Add address is found");
		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElement);
		actions.build().perform();
		return element;
	}

	public static WebElement addressTextBox(String strElement) throws InterruptedException {

		element = getInstance().getDriver().findElement(By.xpath("//*[@class='input-grp']//*[contains(@for,'address-1')]/span[1]"));
		Log.info("Add address is found");

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElement);
		actions.build().perform();
		return element;
	}

	public static WebElement address2TextBox(String strElement) throws InterruptedException {

		element = getInstance().getDriver().findElement(By.xpath("//*[@class='input-grp']//*[contains(@for,'address-2')]/span[1]"));
		Log.info("Add address is found");

		Actions actions = new Actions(getInstance().getDriver());
		actions.moveToElement(element);
		actions.click();
		actions.sendKeys(strElement);
		actions.build().perform();
		return element;
	}

	public static WebElement PaymentUpdateBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='btn-update']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("The billing Company name text box is found");
		return element;

	}

	public static WebElement SaveCCChkBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='save-card']"));
		Log.info("The Save CC 'check box' is found");
		return element;
	}

	public static WebElement SaveAddressChkBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='save-address-checkbox']"));
		Log.info("The Save CC 'check box' is found");
		return element;
	}

	public static WebElement HomePageItemProductLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='fp-wrapper']/div[5]/a/div[1]"));
		Log.info("The home page item is found");
		return element;
	}

	public static WebElement ProductDetailsLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='info']/a"));
		Log.info("User Roles & spending limits found");
		return element;
	}

	public static WebElement SeeAllProductinProductFamilyLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='pgroup-list-body']/div[2]/section[2]/div[2]/a[2]"));

		return element;
	}

	public static WebElement subCategories() throws Throwable {
		Reporter.log("Searching for Electrical & Lighting ");

		if (!CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='left-nav']/nav[1]/ul/li[1]/h2/a"))) {
			Log.info("'shopCategories' are not available to click");
			Reporter.log("'shopCategories' are not available to click");
		}
		// Thread.sleep(1000);

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='left-nav']/nav[1]/ul/li[1]/h2/a"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Thread.sleep(1000);
		Log.info("The Shop Categories has been found");
		Reporter.log("The element shop categories is found ");
		return element;
	}

	public static WebElement PayWithGlobalCreditCardBtnAtShoppingCart() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='globalPayBtn']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("GICC CVV card number text box is found");
		return element;
	}

	public static WebElement GlobalCreditCardBtnAtCompleteOrderPage() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='other-methods']//*[@class='btn-global-cc']/a/img"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("GICC CVV card number text box is found");
		return element;
	}

	public static WebElement UseGlobalCreditCardBtn() throws Throwable {
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='prepay-btn']-use this card"));
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='prepay-btn']-use this card"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("GICC CVV card number text box is found");
		return element;
	}

	public static WebElement GlobalCreditCardRadioBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='creditcards_gc']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("GICC CVV card number text box is found");
		return element;
	}

	public static WebElement GICCcardNumberTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cardNumber']"));
		Log.info("GICC card number text box is found");
		return element;
	}

	public static WebElement GICCCVVNumberTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cvv']"));
		Log.info("GICC CVV card number text box is found");
		return element;
	}

	public static WebElement GICCContinueButton() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='submitAnl1Id']"));
		Log.info("GICC continue button is found");
		return element;
	}

	public static WebElement GICCConfirmContinueButton() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='continueButton']"));
		Log.info("GICC continue button is found");
		return element;
	}

	public static WebElement GICCConfirmationMsgText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='confirmId']/div/div/p"));
		Log.info("GICC continue button is found");
		return element;
	}

	public static WebElement GICCInvalidCardErrorMsg() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='dbCvv1']"));
		Log.info("GICC continue button is found");
		return element;
	}

	public static WebElement GICCInvalidCvvErrorMsg() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='view-cart-body']/section[1]/p"));
		Log.info("GICC continue button is found");
		return element;
	}

	public static WebElement GICCInvalidCardDigitsErrorMsg() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cardNumberError']"));
		Log.info("GICC continue button is found");
		return element;
	}

	public static WebElement GICCInvalidCvvDigitsErrorMsg() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cvvError']"));
		Log.info("GICC continue button is found");
		return element;
	}

	public static WebElement CloseGICCWindowBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='close ensightenevent syfClose']"));
		Log.info("GICC continue button is found");
		return element;
	}

	public static WebElement PayWithPayPalBtnAtShoppingCart() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='right-cont']/p[2]/a/img"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("GICC continue button is found");
		return element;
	}

	public String AddNewAddressFromJavaScript(String path) throws Throwable {
		// String beforeScript = "return
		// window.getComputedStyle(document.querySelector('" + path
		// + "'),':before').getPropertyValue('content')";
		String afterScript = "return window.getComputedStyle(document.querySelector('" + path
				+ "'),':after').getPropertyValue('content')";
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
		// String beforeContent = (String) js.executeScript(beforeScript);
		String afterContent = (String) js.executeScript(afterScript);
		// System.out.println("Add new=> " + beforeContent + afterContent);
		return afterContent;
	}

	public static void enter_GustUserEmailId(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("NewguestUser.EmailidField"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewguestUser.EmailidField")));

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewguestUser.EmailidField")),
				"NewguestUser.EmailidField");
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewguestUser.EmailidField")), element, methodeName);
	}

	public static void click_ContinueAsGuestButton() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewguestUser.ContinueAsGuestButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("NewguestUser.ContinueAsGuestButton")), methodeName);

	}

	public static void click_NothanksContinueToGuestCheckoutButton() throws ParseException {
		int loopCount = 0;
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("NewguestUser.NothanksContinueToGuestCheckoutButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("NewguestUser.NothanksContinueToGuestCheckoutButton")),
				methodeName);

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("NewguestUser.NothanksContinueToGuestCheckoutButton"), 1);
		while (isElementPresent && loopCount != 5) {

			CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
					PropertyLoader.getInstance().getProperty("NewguestUser.NothanksContinueToGuestCheckoutButton")),
					methodeName);
			isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
					+ PropertyLoader.getInstance().getProperty("NewguestUser.NothanksContinueToGuestCheckoutButton"),
					1);

			loopCount++;
			System.out.println("loopCount ------> " + loopCount);
		}

	}

	public static void click_WantPasswordFreeLoginLink() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("WantPasswordFreeLoginLink"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("WantPasswordFreeLoginLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("WantPasswordFreeLoginLink")), methodeName);

	}

	public static WebElement get_RepeatGuestUserLoginValidationMsg() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Checkout.ForgotPassword.CreateAccountValidationMsg"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Checkout.ForgotPassword.CreateAccountValidationMsg")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Checkout.ForgotPassword.CreateAccountValidationMsg")),
				methodeName);
	}

	public static void enter_QuoteConformationPageEmailIdTextBox(String strMailId) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.EmailAddressField"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.EmailAddressField")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.EmailAddressField")),
				strMailId, methodeName);
	}

	public static void click_QuoteConformationPageSendButton() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.SendButton"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.SendButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("QuoteConfirmationPage.SendButton")), methodeName);

	}
}

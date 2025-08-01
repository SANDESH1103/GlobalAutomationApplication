package com.systemax.selenium.page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.ElementPresent;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class AddToCartFunctionalityPage  extends BaseClass{
	// global variables
	private static WebElement element;
	public static WebElement  elementCart;
	private static WebElement element1;
	
	public static WebElement  logInLink() throws Throwable {
		Log.info("Verifying 'Log in' Link ");
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'header')] //*[contains(text(),'Log ')]"));
		Log.info("the Log in Link is found");
		return element;
	}

	public static WebElement  userName() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='memberUsername']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='memberUsername']"));
		return element;
	}

	public static WebElement  passWord() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='memberPassword']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='memberPassword']"));

		return element;
	}

	public static WebElement  rememberMe() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='automaticLogin']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='automaticLogin']"));

		return element;
	}

	public static WebElement  clickLogIn() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='midsec']/div[2]/div[1]/div/div/form/input[6]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div[2]/div[1]/div/div/form/input[6]"));

		return element;
	}

	public static WebElement  goToShopCategories() throws InterruptedException {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[contains(@class,'menu')]/ul/li[1]/a");
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'menu')]/ul/li[1]/a"));

		return element;
	}

	public static WebElement  goToSpecificCategories() throws InterruptedException {

		element = getInstance().getDriver().findElement(By.xpath(".//*[contains(@class,'menu')]/ul/li[1]/div[2]/nav[1]/ul/li[2]/a"));
		Log.info("Randomly one Category link is found.");

		return element;
	}

	public static WebElement  itemCategories() throws InterruptedException {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='midsec']/div/ul/li[1]/div/a/img");

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div/ul/li[1]/div/a/img"));
		Log.info("Item Categories is found in Category link");

		return element;
	}

	public boolean itemCategoriesExist() throws InterruptedException {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.xpath(".//*[@id='midsec']/div/ul/li[1]/div/a/img"));
	}

	public static WebElement  itemImage() throws InterruptedException {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='index_0']/div[1]/div/a/img");

		// element =
		// getInstance().getDriver().findElement(By.xpath(".//*[@id='cat_body']/div[4]/ul/li[1]/div[1]/div/a/img"));
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='index_0']/div[1]/div/a/img"));
		Log.info("Item image is found");

		return element;
	}

	public boolean itemImageExist() throws InterruptedException {
		return CommonMethods.isElementPresentbyWait(getInstance().getDriver(), By.xpath(".//*[@id='index_0']/div[1]/div/a/img"));
	}

	public static WebElement  addToCart() throws InterruptedException {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='cartProdDetail']");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartProdDetail']"));
		Log.info("Add Item to Cart button is found");

		return element;
	}

	public static WebElement  checkOutFromItems() throws InterruptedException {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='addToCart_popUp']/div/div[3]/p/a[2]");

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addToCart_popUp']/div/div[3]/p/a[2]"));
		Log.info("Check Out button is found");

		return element;
	}

	public static WebElement  paymentType() throws InterruptedException {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='midsec']/ul/li[3]/div[3]/span[2]");

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/ul/li[3]/div[3]/span[2]"));
		// Log.info("Check Out button is found");

		return element;
	}

	public static WebElement  cartAmount() throws InterruptedException {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='cartUpdateForm']/div/div[2]/div");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartUpdateForm']/div/div[2]/div"));

		return element;
	}

	public static WebElement  cartCheckOut() throws InterruptedException {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='cartCheckout']");

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartCheckout']"));
		Log.info("Check Out button is found");

		return element;
	}

	public static WebElement  securityID() throws InterruptedException {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='CCSIdOnReviewScreen']");

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='CCSIdOnReviewScreen']"));
		Log.info("Security ID is found");

		return element;
	}

	public static WebElement  globalTerms() throws InterruptedException {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='globalTerms']");

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='globalTerms']"));
		// Log.info("Security ID is found");

		return element;
	}

	public static WebElement  completeOrder() throws InterruptedException {

		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='completeOrderEnabled']");

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='completeOrderEnabled']"));
		Log.info("Print order confirmation check out button is found");

		return element;
	}

	public static WebElement  orderAmount() throws InterruptedException {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='checkoutPricesId']/div[2]/div[1]/span[2]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='checkoutPricesId']/div[2]/div[1]/span[2]"));
		return element;
	}

	public static WebElement  printConfirmation() throws InterruptedException {
		// ElementPresent.ElementPresentCheck(getInstance().getDriver(),
		// ".//*[@id='order_confirm']/div[1]/a");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='order_confirm']/div[1]/a"));
		Log.info("Print order confirmation button is found");
		return element;
	}

	public static WebElement viewCart() throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cart-btn']"));
		Log.info("'View Cart' button is found");
		return element;
	}

	public static WebElement  searchTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='searchInput']"));

		Log.info("the search  text box is found");
		// element.clear();
		return element;
	}

	public static WebElement  homeLink() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='logo']/a/img"));

		Log.info("the home link is found");
		// element.clear();
		return element;
	}

	public static WebElement  warrantyBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='index_0']/div[2]/p[1]/a"));
		Log.info("the Warranty  btn is found");
		element.click();
		return element;
	}

	public static WebElement  addToCartBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartProdDetail']"));
		Log.info("the Add To Cart  btn is found");
		element.click();
		return element;
	}

	public static WebElement  searchBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@class,'search')]/input[2]"));

		Log.info("the searchBtn  btn is found");
		element.click();
		return element;
	}

	public static WebElement  FirstItemFound() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='index_0']/div[2]/p[1]/a"));// *[@id="index_0"]/div[2]/p[1]/a
		Log.info("FirstitemFound");
		return element;

	}

	public static WebElement  addOnBtnContinueBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='suggest_1_pop']/div/div[2]/div[3]/p/a"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the add On Continue btn is found");
		// element.click();
		return element;
	}

	public static WebElement  keepForLaterBtn() {
		// elementCart = getInstance().getDriver().findElement(By.xpath(".//*[@id='31373386']"));
		elementCart = getInstance().getDriver().findElement(By.className("keeplater"));

		Log.info("the keep for later btn is found");
		elementCart.click();
		return element;
	}

	public static WebElement  addOnBtnCheckouteBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='addToCart_popUp']/div/div[3]/p/a[2]"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the add On Continue btn is found");
		// element.click();
		return element;
	}

	public static WebElement  saveCartBtn() {
		JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
		js.executeScript("window.scrollBy(0,-250)", "");

		elementCart = getInstance().getDriver().findElement(By.xpath(".//*[@id='cart_savecart']"));

		Log.info("the delete btn is found");
		elementCart.click();
		return element;
	}

	public static WebElement  saveCartTxt() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartName']"));
		element.clear();
		Log.info("the save to cart text box is found");
		return element;
	}

	public static WebElement  saveCartSubmitBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='saveCartSubmit']"));
		element.click();
		Log.info("the save to cart submit btn is found");
		return element;
	}

	public static WebElement  loadCartBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shopcart']/div[1]/span/span/a")); // *[@id='shopcart']/div[1]/span/a
		element.click();
		Log.info("theloadCartBtn is found");
		return element;
	}

	public static WebElement  loadFirstSavedCartLink() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='save_later']/table/tbody/tr[1]/td[2]/a"));
		element.click();
		Log.info("the loadFirstSavedCartLinkbtn is found");
		return element;
	}

	public static WebElement  AddressDeletePopupYes() {
		Reporter.log("Verifying delete pop up");

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='yes']/a")); // *[@id="yes"]/a
		// JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();

		((JavascriptExecutor) getInstance().getDriver()).executeScript("arguments[0].click()", element);

		Reporter.log("The yes button on delete pop up is found");
		return element;

	}

	public static WebElement  SaveedCartloadedMessage() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='ajaxEror']/div/p"));
		Log.info("the SaveedCartloadedMessage found");
		return element;
	}

	public static WebElement  PrintCartLink() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='print-cart']"));
		Log.info("the PrintCart Link found");
		return element;
	}

	public static WebElement  EmailCartLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='email-cart']"));
		Log.info("the EmailCart Link found");
		return element;
	}

	public static WebElement  RecipientsNameTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='friends-name']"));
		Log.info("the Recipients Name Textbox found");
		return element;
	}

	public static WebElement  RecipientsEmailTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='friends-email']"));
		Log.info("the Recipients Email Textbox found");
		return element;
	}

	public static WebElement  YourNameTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='your-name']"));
		Log.info("the Your Name Textbox found");
		return element;
	}

	public static WebElement  YourEmailTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='your-email']"));
		Log.info("the Your's Email Textbox found");
		return element;
	}

	public static WebElement  SubmitButton() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='slide-btn-submit']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the Submit Button found");
		return element;
	}

	public static WebElement  ThankYouMessage() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='thank-you']/p"));
		Log.info("the ThankYou Message found");
		return element;
	}

	public static WebElement  ContineButton() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='slide-btn-close']"));
		Log.info("the Contine Button found");
		return element;
	}

	public static WebElement  SearchTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-input']"));
		Log.info("Account setting found");
		return element;
	}

	public static WebElement  SearchBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-btn']"));
		Log.info("User Roles & spending limits found");
		return element;
	}

	public static WebElement  ProductDetailsLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='info']/a"));
		Log.info("User Roles & spending limits found");
		return element;
	}

	public static WebElement  AddToCartBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-cart-main']"));
		Log.info("Add User Btn found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement  AddToCart() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-cart']"));
		Log.info("Add User Btn found");
		return element;
	}

	public static WebElement  AddToCartCustomizeBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-customize']"));
		Log.info("Add User Btn found");
		return element;
	}

	public static WebElement  CheckoutBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='sticky-section']/section[2]/a"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("First Name text box found");
		return element;
	}

	public static WebElement  CheckoutAtViewCartBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='checkout-btn']"));
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement  qtyTextBocAtProductDetails() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='add-cart-qty number-only-input']"));
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement  getDiscountedPrice() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='qty-discount']/ul/li[2]/span[2]/strong"));
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement  AddToListBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='add-to-list']"));
		Log.info("Last Name text box found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement  NewShoppingListRadioBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='new-list']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement  NewShoppingListTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='new-desc']"));
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement  CreateNewListBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='create-list-btn']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement  UpdateBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='update-list-btn']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement  SuccessMsgText() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='success']"));
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement  ListName() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='success'] //*[@id='list-name']"));
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement  CloseBtn() {
		element = getInstance().getDriver()
				.findElement(By.xpath("//*[@id='add-list-slide']  //*[@class='top']   //*[@class='close-slide'] "));
		Log.info("CloseBtn found");
		return element;
	}

	public static WebElement  SavedListRadioBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='saved-list']"));
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement  SavedShoppinglistDropDwn(int k) throws InterruptedException {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='selected-list']"));
		element.click();

		Thread.sleep(1000);

		element1 = getInstance().getDriver().findElement(By.xpath("//*[@id='wish-list-grp']/li[" + k + "]"));
		element1.click();
		return element;
	}

	public static WebElement  FirstProductCustomerViewed() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='viewed-swiper']/div/div[1]/a/p"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("Last Name text box found");
		return element;
	}

	public static WebElement  orderMgmtTileLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-mgmt']"));
		Log.info("Order Mgmt Button found ");
		return element;
	}

	public static WebElement  ordersAwaitingMyApprovalLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-mgmt-body']/div[1]/nav/ul/li[3]/a"));
		Log.info("Order Awaiting my approval found ");
		return element;
	}

	public static WebElement  AutoReorderBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='order-mgmt-body']/div[1]/nav/ul/li[7]/a"));
		Log.info("Order Autoreorder btn found ");
		return element;
	}

	public static WebElement  getAutoReorderInfo() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='nr-benefits']/h3"));
		Log.info("Order Autoreorder btn found ");
		return element;
	}
}

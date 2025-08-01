package com.systemax.selenium.page;

import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

import com.systemax.selenium.action.BaseClass;
import com.systemax.selenium.utility.ElementPresent;
import com.systemax.selenium.utility.Log;
import com.systemax.selenium.utility.PropertyLoader;
import com.systemax.selenium.utility.SessionUtils;
import com.systemax.selenium.utility.WebDrFactory;

public class ProductDetailsPage extends BaseClass {

	
    Actions action = new Actions(getInstance().getDriver());
	public static WebElement   elementCart;
	/** The wait. */
	//static WebdriverWait wait = new WebdriverWait(driver, Duration.ofSeconds(30));

	public static WebElement   element;

	/** The methodeName. */
	private static String methodeName = "";

	public static WebElement   searchBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-btn']"));
		Log.info("the searchBtn  btn is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement   searchTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='search-input']"));
		Log.info("the search  text box is found");
		element.clear();
		return element;
	}

	public static WebElement   ProductDescLink() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='grid']//*[@count=1]/div[2]/a"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the ProductDescLink  is found");
		return element;
	}

	public static WebElement   warrantyTab() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='tabs']/div[5]"));
		Log.info("Warranty Tab is found");
		return element;
	}

	public static WebElement   QuantityChangeTxtBox() {
		JavascriptExecutor jse = (JavascriptExecutor) getInstance().getDriver();
		jse.executeScript("window.scrollBy(0,-250)", "");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='itemQty_disp']"));

		Log.info("the   quantity change textbox is found");

		return element;
	}

	public static WebElement   AddItemsToCartBtn() throws Throwable {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='customizedProductCheckout']"))) {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='customizedProductCheckout']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath(" //*[@id='addToCart_popUp']/div/div[3]/p/a[2]"));
		}
		// CommonMethods.scrollWindowUntilElementVisible(getInstance().getDriver(), element);
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Reporter.log("the AddItemsToCartBtn is found");

		return element;
	}

	public static WebElement   addToCartForFrequntlyPurchased() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='index_0']/div[3]/div[2]/form/input[2]"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Reporter.log("the AddToCartForFrequntlyPurchased btn is found");

		return element;
	}

	public static WebElement   FirstItemFound() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='index_0']/div[2]/p[1]/a"));// *[@id="index_0"]/div[2]/p[1]/a
		Log.info("FirstitemFound");
		return element;
	}

	public static WebElement   flowCartBtn() {
		elementCart = getInstance().getDriver().findElement(By.xpath(".//*[@id='floatcart_view']"));
		Log.info("the flow cart btn is found");
		elementCart.click();
		return elementCart;
	}

	public static WebElement   ymalAddToCartBtn(String strItem) {
		element = getInstance().getDriver()
				.findElement(By.xpath(".//*[@id='index_0']/div[3]/div[2]/form/input[3][@itemkey='" + strItem + "']"));
		Log.info("You Might Also Like add to cart is found");

		return element;
	}

	public static WebElement   ymalQuantityTxtBox(String strItem) {

		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@id,'qty_" + strItem + "')][@class='qty']"));
		Log.info("You Might Also Like quantity text is found");
		return element;
	}

	public static WebElement   FrequntlyPurchasedImage() throws Throwable {
		element = getInstance().getDriver().findElement(
				By.xpath(".//*[@id='index_0'][contains(@class, 'jcarousel-item')]//*[@class='prod_img']/a/img"));

		Reporter.log("the FrequntlyPurchasedImage  is found");
		return element;
	}

	public static WebElement   FrequntlyPurchasedTitle() throws Throwable {
		element = getInstance().getDriver()
				.findElement(By.xpath(".//*[@id='index_0'][contains(@class, 'jcarousel-item')]//*[@class='title']/a"));

		Reporter.log("the FrequntlyPurchased Title is found");
		return element;
	}

	public static WebElement   FrequntlyPurchasedReviewLink() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='index_0']/div[2]/p[3]/a"));

		return element;
	}

	public static WebElement   ProductDetailsTitle() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='details']//*[@class='title']"));

		return element;
	}

	public static WebElement   ProductDetailsReviewCount() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='custReview_txt']/div[1]/div/p[1]"));

		return element;
	}

	public static WebElement   Fre_PurchasedItemName() throws Throwable {
		element = getInstance().getDriver()
				.findElement(By.xpath(".//*[@id='index_0'][contains(@class, 'jcarousel-item')]//*[@class='title']/a"));

		Reporter.log("the Fre_PurchasedItemName is found");

		return element;
	}

	public static WebElement   ProductDetailsItemName() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='index_0']/div[2]/p[1]/a"));
		Reporter.log("the Fre_PurchasedItemName is found");
		return element;
	}

	public static WebElement   prodcutDetailsEmailLink() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='email-product']"));
		Reporter.log("the prodcutDetails Email Link is found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement   prodcutDetailsPrintLink() throws Throwable {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='print-product']"));
		Reporter.log("the prodcutDetails Print Link is found");

		return element;
	}

	public static WebElement   ShoppingCartPrintButton() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='cartUpdateForm']/div/div[1]/a[1]"));

		Reporter.log("the ShoppingCartPrintButton is found");

		return element;
	}

	public static WebElement   ShoppingCartEmailButton() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='email_cart']"));
		Reporter.log("the ShoppingCartEmailButton is found");

		return element;
	}

	public static WebElement   recipientName() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='friendName']"));
		Log.info("The recipientName TextBox has been found");

		Reporter.log("The recipientName TextBox is found ");
		return element;
	}

	public static WebElement   recipientEmailID() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='friend-email']"));
		Log.info("The recipientEmailID TextBox has been found");

		Reporter.log("The recipientEmailID TextBox is found ");
		return element;
	}

	public static WebElement   senderName() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='name']"));
		Log.info("The senderName TextBox has been found");

		Reporter.log("The senderName TextBox is found ");
		return element;
	}

	public static WebElement   senderEmailID() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='email']"));
		Log.info("The senderEmailID TextBox has been found");

		Reporter.log("The senderEmailID TextBox is found ");
		return element;
	}

	public static WebElement   capchaTextBox() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@name='captchaResponse']"));
		Log.info("The Captcha textbox has been found");

		Reporter.log("The Captcha textbox has been found ");
		return element;
	}

	public static WebElement   VerificationErrorMsg() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='customErrMsg']/span"));
		Log.info("The custom ErrMsg has been found");

		Reporter.log("The custom ErrMsg has been found ");
		return element;
	}

	public static WebElement   emailSubmitBtn() throws Throwable {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@class='continue-btn']"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@class='continue-btn']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='emailCartSubmit']"));
		}

		Log.info("The emailSubmitBtn TextBox has been found");
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Reporter.log("The emailSubmitBtn TextBox is found ");
		return element;
	}

	public static WebElement   verifyRecipientName() {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='popup']//*[@class='form_2col']/span[2"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='popup']//*[@class='form_2col']/span[2"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='popup']/div/span[1]"));
		}

		Log.info("The sentRecipientName Text has been found");

		Reporter.log("The sentRecipientName Text is found ");
		return element;
	}

	public static WebElement   verifyRecipientEmailID() {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='popup']//*[@class='form_2col']/span[3]"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='popup']//*[@class='form_2col']/span[3]"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='popup']/div/span[2]"));
		}

		Log.info("The sentRecipientEmailID Text has been found");

		Reporter.log("The sentRecipientEmailID Text is found ");
		return element;
	}

	public static WebElement   verifySenderName() {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='popup']//*[@class='form_2col']/span[4]"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='popup']//*[@class='form_2col']/span[4]"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='popup']/div/span[3]"));
		}

		Log.info("The verifysenderName Text has been found");

		Reporter.log("The verifysenderName Text is found ");
		return element;
	}

	public static WebElement   verifySenderEmailID() {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(),
				By.xpath("//*[@id='popup']//*[@class='form_2col']/span[5]"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='popup']//*[@class='form_2col']/span[5]"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='popup']/div/span[4]"));
		}
		Log.info("The verifysenderEmailID Text has been found");

		Reporter.log("The verifysenderEmailID Text is found ");
		return element;
	}

	public static WebElement   emailCloseBtn() {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='emailCartPopup']/div[1]/a"))) {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='emailCartPopup']/div[1]/a"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath("//*[@id='emailCartPopup']/div/div[1]/a"));
		}

		Log.info("The emailSubmitBtn TextBox has been found");

		Reporter.log("The emailSubmitBtn TextBox is found ");
		return element;
	}

	public static WebElement   calculateBtnSellers() {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath("//*[@id='calculateShipping']"))) {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='calculateShipping']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartCalShip']"));
		}
		Log.info("the Calculate btn is found");

		return element;
	}

	public static WebElement   postalCodeTxtSellers() {
		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='postalCode']"))) {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='postalCode']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='shippingCostZip']"));
		}
		Log.info("the postal code is found");
		element.clear();
		return element;
	}

	public static WebElement   calculateShippingBtnSellers() {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='calculateBtn']"))) {
			element = getInstance().getDriver().findElement(By.xpath("..//*[@id='postalCode']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='calculateBtn_cart']"));
		}
		Log.info("the calculate shipping btn  is found");

		return element;
	}

	public static WebElement   calculatedShippingAmt() {

		if (CommonMethods.isElementPresentbyCount(getInstance().getDriver(), By.xpath(".//*[@id='details']//*[@class='shipprice']"))) {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='details']//*[@class='shipprice']"));
		} else {
			element = getInstance().getDriver().findElement(By.xpath(".//*[@id='totalOnCartPage']"));
		}
		Log.info("the calculatedShippingAmt is found");

		return element;
	}

	public static WebElement   leftArrow() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='popularAddOnsSlider']/div[2]/div[2]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='popularAddOnsSlider']/div[2]/div[2]"));

		return element;
	}

	public static WebElement   rightArrow() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), "//*[@id='popularAddOnsSlider']/div[2]/div[3]");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='popularAddOnsSlider']/div[2]/div[3]"));

		return element;
	}

	public static WebElement   AddToListBtn() {
		JavascriptExecutor jse = (JavascriptExecutor) getInstance().getDriver();
		jse.executeScript("window.scrollBy(0,-250)", "");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addlist1']"));

		Log.info("the   add to list btn is found");

		return element;
	}

	public static WebElement   AddToListBtnSecond() {

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addlist1']"));
		element.click();
		Log.info("the   add to list btn is found");

		return element;
	}

	public static WebElement   NewShoppingListNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='listName']"));

		Log.info("the   new shopping list name textbox is found");

		return element;
	}

	public static WebElement   NewShoppingListRadioBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addlistconform']/div[1]/input[2]"));

		Log.info("the   new shopping list radio btn is found");

		return element;
	}

	public static WebElement   NewShoppingListUpdateBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addToNewProductListForm']/div[2]/input"));

		Log.info("the   new shopping list update btn is found");

		return element;
	}

	public static WebElement   NewShoppingListCloseBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addlist1_pop']/div/div[1]/a"));

		Log.info("the   new shopping list close btn is found");

		return element;
	}

	public static WebElement   WriteReviewBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='writereviewmain']")); // *[@id="writereviewmain"]

		Log.info("the   write review btn is found");

		return element;
	}

	public static WebElement   WriteReviewNickNameTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='name']"));

		Log.info("the   write review NickName text box is found");

		return element;
	}

	public static WebElement   WriteReviewEmailTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='reviewEmail']"));

		Log.info("the   write review email text box is found");

		return element;
	}

	public static WebElement   WriteReviewLocationTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='location']"));

		Log.info("the   write review location text box is found");

		return element;
	}

	public static WebElement   WriteReviewTitleTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='reviewTitle']"));

		Log.info("the   write review title text box is found");

		return element;
	}

	public static WebElement   WriteReviewWriteReviewTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='reviewText']"));

		Log.info("the   write review write review text box is found");

		return element;
	}

	public static WebElement   WriteReviewProsTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='reviewProsText']"));

		Log.info("the   write review pros text box is found");

		return element;
	}

	public static WebElement   WriteReviewConsTxtbox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='reviewConsText']"));

		Log.info("the   write review cons text box is found");

		return element;
	}

	public static WebElement   WriteReviewRatingDropDown(int raingNumber) {
		Select rating = new Select(getInstance().getDriver().findElement(By.xpath(".//*[@id='ratingSelect']")));

		rating.selectByIndex(raingNumber);
		Log.info("the   write review rating drop down is found");

		return element;
	}

	public static WebElement   WriteReviewSubmitBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='saveReview']"));

		Log.info("the   write review submit btn is found");

		return element;
	}

	public static WebElement   WriteReviewSubmitCloseBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='writeReviewPop']/div[1]/a"));
		Log.info("the   write review submit close btn is found");
		return element;
	}

	public static WebElement   WriteReviewCancelBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='writeReviewPop']/div[2]/form/div[2]/div[6]/a"));
		Log.info("the   write review cancel btn is found");
		return element;
	}

	public static WebElement   addOnBtnContinueBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='suggest_1_pop']/div/div[2]/div[3]/p/a"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the add On Continue btn is found");

		return element;
	}

	public static WebElement   saveCartBtn() {
		JavascriptExecutor js = (JavascriptExecutor) getInstance().getDriver();
		js.executeScript("window.scrollBy(0,-250)", "");

		elementCart = getInstance().getDriver().findElement(By.xpath(".//*[@id='cart_savecart']"));

		Log.info("the delete btn is found");
		elementCart.click();
		return element;
	}

	public static WebElement   ViewReviewBtn() {
		Reporter.log("Searching  ViewReviewBtn Button");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='details']/div[4]/div[1]/div[2]/div[1]/p/a[1]"));

		Log.info("the   view review btn is found");
		Reporter.log(" ViewReviewBtn Button Found");
		return element;
	}

	public static WebElement   addOnBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='suggest_1']"));

		Log.info("the add On btn is found");
		element.click();
		return element;
	}

	public static WebElement   PhotoBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='photos']"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the   photo btn is found");
		return element;
	}

	public static WebElement   ProductInfoBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='prodInfo']"));
		CommonMethods.scrollWindowUntilElementVisibleUsingJavaScript(getInstance().getDriver(), By.xpath(".//*[@id='prodInfo']"));

		Log.info("the product info btn is found");

		return element;
	}

	public static WebElement   ltlPhotoBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='photos']"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the photo btn is found");
		return element;
	}

	public static WebElement   firstPhotoOfGallery() throws Throwable {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='smImgs']/ul/li[1]/a/img"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the photo btn is found");
		return element;
	}

	public static WebElement   firstPhotoAddToCartBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='addToCartEnlargeImage']/img"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the PhotoButton Addto cart Exist is found");
		return element;
	}

	public static WebElement   videoInGallery() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='video']/img"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the videoInGallery Exist is found");
		return element;
	}

	public static WebElement   VideoPopup() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='video_pop']/div[1]"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the VideoPopup btn is found");

		return element;
	}

	public static WebElement   VideoPopupClose() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='video_pop']/div[1]/a"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the VideoPopupClose btn is found");

		return element;
	}

	public static WebElement   ImagePopupClose() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='popupBoxClose']/img"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the VideoPopupClose btn is found");

		return element;
	}

	public static WebElement   ImagePopup() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='clsbtn"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the VideoPopupClose btn is found");

		return element;
	}

	public static WebElement   WarrantyBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='warranty']"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the   warranty btn is found");

		return element;
	}

	public static WebElement   ltlWarrantyBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='warranty']"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the LTL warranty btn is found");

		return element;
	}

	public static WebElement   CustomerReviewBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='custReview']"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the   customer review btn is found");
		return element;
	}

	public static WebElement   ProductQnABtn() throws Throwable {
		Reporter.log("Searching the   product QnA btn");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='prodQA']"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Reporter.log("the   product QnA btn is found");
		return element;
	}

	public static WebElement   askQuestionLnk() throws Throwable {
		Reporter.log("Searching the   product QnA btn");
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@id,'askQuestionUrl1')]/img"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Reporter.log("the askQuestionLnkbtn is found");
		return element;
	}

	public static WebElement   questionTxtbox() throws Throwable {
		Reporter.log("Searching thequestionTxtbox");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='question']"));
		element.clear();
		Reporter.log("the aquestionTxtbox found");
		return element;
	}

	public static WebElement   locationTxtbox() throws Throwable {
		Reporter.log("Searching locationTxtbox");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='saveQuestionForm']/div[2]/input[2]"));
		element.clear();
		Reporter.log("the locationTxtbox found");
		return element;
	}

	public static WebElement   chkEmailOnPosted() throws Throwable {
		Reporter.log("Searching emailOnPosted checkbox");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='saveQuestionForm']/div[2]/input[4]"));
		Reporter.log("the emailOnPosted checkbox found");
		return element;
	}

	public static WebElement   chkEmailOnAnswered() throws Throwable {
		Reporter.log("Searching chkEmailOnAnswered checkbox");
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='saveQuestionForm']/div[2]/input[5]"));
		Reporter.log("the chkEmailOnAnswered checkbox found");
		return element;
	}

	public static WebElement   QuestionSubmitBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='submitQtn']"));
		Log.info("the submitQtn btn is found");
		return element;
	}

	public static WebElement   QuestionSubmitPopupCloseBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[contains(@id,'askQuestionUrl1')]/div/div[1]/a"));
		Log.info("the QuestionSubmitPopupClose Btn is found");
		return element;
	}

	public static WebElement   AccessoriesBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='accessories']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the accessories btn is found");
		return element;
	}

	public static WebElement   writereviewLnk() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='writereview']"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the   writereview Lnk  is found");

		return element;
	}

	public static WebElement   AddItemsToCart() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='customizedProductCheckout']"));

		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("AddItemsToCart btn is found");

		return element;
	}

	public static WebElement   CalculateShippingBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='calculateShipping']"));

		Log.info("the   calculate shipping btn is found");

		return element;
	}

	public static WebElement   PostalCodeTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='postalCode']"));

		Log.info("the   postal code text box is found");

		return element;
	}

	public static WebElement   CalculateShippingPopUpBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='calculateBtn']"));

		Log.info("the   calculate shipping pop up btn is found");

		return element;
	}

	public static WebElement   CustomerWhoViewedBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div[1]/div[2]/div[2]/ul/li[1]/a"));

		Log.info("the   customer who viewed this btn is found");

		return element;
	}

	public static WebElement   FrequentlyPurchasedBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addOnSlider']/li[1]/div[2]/p[1]/a"));

		Log.info("the   frequently purchased item btn is found");

		return element;
	}

	public static WebElement   CheckOutPopUpBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addToCart_popUp']/div/div[3]/p/a[2]"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);

		Log.info("The   checkout popup btn is found");

		return element;
	}

	public static WebElement   AddToCartContinueShopingBtn() throws Throwable {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='addToCart_popUp']/div/div[3]/p/a[1]"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);

		Log.info("The AddToCartContinue Btn is found");

		return element;
	}

	public static WebElement   CheckOutBtn() throws Throwable {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==.//*[@id='cartCheckout']", 1);
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='cartCheckout']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		Log.info("the   checkout btn is found");

		return element;
	}

	public static WebElement   forNItemsforAllProductFamily() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='index_0']/div[4]/a");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='index_0']/div[4]/a"));

		return element;
	}

	public static WebElement   rateCustomerReviewLink() {
		ElementPresent.ElementPresentCheck(getInstance().getDriver(), ".//*[@id='index_0']/div[2]/p[5]/a");
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='index_0']/div[2]/p[5]/a"));

		return element;
	}

	public static WebElement   userNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='memberUsername']"));
		Log.info("the user name textbox is found");
		return element;
	}

	public static WebElement   passwordTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='memberPassword']"));
		Log.info("the password textbox is found");
		return element;
	}

	public static WebElement   continueBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='midsec']/div[2]/a"));
		Log.info("the continue btn is found");

		return element;
	}

	public boolean addPaymentMethodBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='editPaymentMethod']"));
		Log.info("the add Payment method  btn is found");
		if (element.isSelected())
			return true;
		else
			return false;

	}

	public static WebElement   cardNameTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='creditCardName']"));
		Log.info("the cardName text box  is found");
		return element;
	}

	public static WebElement   cardNumberTxtBox() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='creditCardNumberTemp']"));
		Log.info("the cardNumber text box  is found");
		return element;
	}

	public static WebElement   expMonthDropDown() {
		element = getInstance().getDriver().findElement(By.id("creditCardExpMonth"));

		new Select(getInstance().getDriver().findElement(By.id("creditCardExpMonth"))).selectByIndex(3);
		return element;
	}

	public static WebElement   expYearDropDown() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='creditCardExpYear']"));

		new Select(getInstance().getDriver().findElement(By.xpath(".//*[@id='creditCardExpYear']"))).selectByIndex(4);
		return element;
	}

	public static WebElement   cvvTxtBox() throws InterruptedException {

		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='CCSIdOnReviewScreen']"));

		return element;
	}

	public static WebElement   updatePaymentMethodBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='applyChangeBtn']/input"));
		Log.info("the update Payment method  btn is found");
		element.click();
		return element;
	}

	public static WebElement   completeOrderBtn() {
		element = getInstance().getDriver().findElement(By.xpath(".//*[@id='completeOrderEnabled']"));
		Log.info("the complete order  btn is found");

		return element;
	}

	public static WebElement   globaltermsChkbox() {

		element = getInstance().getDriver().findElement(By.id("globalTerms"));

		Log.info("the global terms check box is found");
		return element;
	}

	public static WebElement   truckShipmenttermsChkbox() {

		element = getInstance().getDriver().findElement(By.id("truckShipmentTerms"));

		Log.info("the global terms check box is found");
		return element;
	}

	public static WebElement   productDiscriptionLink() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@class='info']/a"));
		Log.info("ProductDiscription Link is found");
		return element;
	}

	public static WebElement   accessoriesTab() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='tabs']//*[contains(@data-tab,'the-accessories')]"));
		Log.info("Accessories Tab is found");
		return element;
	}

	public static WebElement   firstElementAddBtn() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='the-accessories']/div[2]/div[3]/button"));
		return element;
	}

	public static WebElement   firstListElement() {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='the-accessories']/div[2]/div[1]/a/p[1]"));

		return element;
	}

	public static WebElement   qtyTextBox(int k) {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='the-accessories']/div[" + k + "]/div[3]/input"));
		return element;

	}

	public static WebElement   addBtn(int k) {
		element = getInstance().getDriver().findElement(By.xpath("//*[@id='the-accessories']/div[" + k + "]/div[3]/button"));

		return element;

	}

	public static WebElement   checkOutBtn() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='sticky-section']/section[2]/a"));
		return element;
	}

	public static WebElement   ProductQandATab() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='tabs']//*[contains(@data-tab,'the-qa')]"));
		return element;
	}

	public static WebElement   AskQuestionTab() throws Throwable {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='ask-question-btn']"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement   WriteQuestion() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='your-question']"));
		return element;
	}

	public static WebElement   QuestionPostedEmailCheckBox() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='question-posted']"));
		return element;
	}

	public static WebElement   AnswerPostedEmailCheckBox() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='question-answered']"));
		return element;
	}

	public static WebElement   SubmitBtn() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@class='continue-btn']"));
		return element;
	}

	public static WebElement   AnswerThisQuestionTab() throws Throwable {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='qa-details']/li[1]/div[1]/p"));
		CommonMethods.ForciblyClickElement(getInstance().getDriver(), element);
		return element;
	}

	public static WebElement   FirstQuestionText() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='qa-details']/li[1]/p[1]"));
		return element;
	}

	public static WebElement   WriteAnswerTab() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='your-answer']"));
		return element;
	}

	public static WebElement   AnswerPostedEmailMeCheckBox() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='answer-posted']"));
		return element;
	}

	public static WebElement   EmailTextBox() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='email']"));
		return element;
	}

	public static WebElement   PostLoginAskQuestionPopUp() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@id='ask-question-frm']/h5"));
		return element;
	}

	public static WebElement   EmailErrorTextBox() {

		element = getInstance().getDriver().findElement(By.xpath("//*[@class='input-grp error']/label"));
		return element;
	}

	public static void click_AddToListBtn() throws ParseException {

		// CommonMethods.waitTillElementClickable(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToListLink")),
		// 15);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToListLink"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToListLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToListLink")),
				methodeName);

	}

	public static void click_AddToListCreateList() throws ParseException {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList_CreateListLink")), 10);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList_CreateListLink"), 5);
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
		// By.xpath(
		// PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList_CreateListLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList_CreateListLink")),
				methodeName);
	}

	public static void enter_ListName(String element) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AddToList_NewList_TextBox")),
						element, methodeName);
	}

	public static void click_ListSaveBtn() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList_SaveButton")),
				methodeName);

	}

	public static void click_AddOrChangeZipCodeLink() {
		CommonMethods.hoverElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToListLink")),
				methodeName);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddOrChangeZipCodeLink")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddOrChangeZipCodeLink")),
				methodeName);
	}

	public static void click_AddNewZipCodeSymbol() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddNewZipCodeSymol")),
				methodeName);
	}

	public static void click_ApplyZipCodeLink() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ApplyZipCodeLink")),
				methodeName);
	}

	public static void click_ZipCodeSave() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ThreeColView.EnterZipCode.SaveButton")),
				methodeName);
	}

	public static void click_ChangeZipCodeLink() {
		try {
			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);

			CommonMethods
					.clickElementWithJavaScript(getInstance().getDriver(),
							By.xpath(PropertyLoader.getInstance()
									.getProperty("Products.ProducutDetailsPage.ThreeColView.ChangeZipCodeLink")),
							methodeName);
		} catch (Exception e) {
			System.out.println("Element not present");
		}
	}

	public static void enter_ZipCodeTextBox(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ThreeColView.EnterZipCodeTf")),
				element, methodeName);
	}

	public static void enter_ZipCodeTextBoxes(String element, int k) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ZipCodeTextBoxesPre") + k
								+ PropertyLoader.getInstance()
										.getProperty("Products.ProducutDetailsPage.ZipCodeTextBoxesPost")),
				element, methodeName);
	}

	public static WebElement   get_ZipCodeSymbol() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddNewZipCodeSymol")),
				methodeName);
	}

	public static WebElement   get_ZipCodeEstimationMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"Products.ProducutDetailsPage.ThreeColView.EnterZipCode.EstimatedShippingDetailsMsg"),
						10);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Products.ProducutDetailsPage.ThreeColView.EnterZipCode.EstimatedShippingDetailsMsg")),
				methodeName);
	}

	public static WebElement   get_ZipCodeEstimation(int k) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.EstimatedDetailsPre")
						+ k
						+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.EstimatedDetailsPost"),
				15);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(
						PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.EstimatedDetailsPre") + k
								+ PropertyLoader.getInstance()
										.getProperty("Products.ProducutDetailsPage.EstimatedDetailsPost")),
				methodeName);
	}

	public static WebElement   get_ItemQty() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPageQtyListBox")),
				methodeName);
	}

	public static WebElement   get_ItemPrice() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ItemPrice")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ItemPrice")),
				methodeName);

	}

	public static void Select_QuantityAtProdcutDetails(String elementListBox, String preElementItem,
			String postElementItem, String selectItem) throws Throwable {
		CommonMethods.select_ItemFromList(elementListBox, preElementItem, postElementItem, selectItem);
	}

	public static void click_() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance().getProperty("ack")),
				methodeName);
	}

	public static void click_MenuBarShareTab() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ShareTabXpath")), 15);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ShareTabXpath")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ShareTabXpath")),
				methodeName);

	}

	public static void click_MenuBarSpecSheetTab() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SpecSheet")), 15);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SpecSheet")));
		CommonMethods.hoverElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SpecSheet")),
				methodeName);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SpecSheet")),
				methodeName);

	}

	public static void click_SpecSheetPrint() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SpecSheet.Print")), 15);

		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SpecSheet.Print")));
		CommonMethods.hoverElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SpecSheet.Print")),
				methodeName);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.SpecSheet.Print")),
				methodeName);

	}

	public static void click_EmailSpecifications() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecificationsXpath"), 20);
		// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
		// By.xpath(PropertyLoader
		// .getInstance().getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecificationsXpath")));
		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecificationsXpath")),
						methodeName);

	}

	public static void click_CancelButton() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.CancelButtonXpath")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.CancelButtonXpath")),
				methodeName);

	}

	public static void click_CrossIcon() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.CancelIconXpath")),
				methodeName);
	}

	public static void enter_SenderName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.SenderNameTfXpath")),
				element, methodeName);
	}

	public static void enter_SenderEmailId(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.SenderEmailTfXpath")),
				element, methodeName);
	}

	public static void enter_RecipientsName(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.RecipientsNameTfXpath")),
				element, methodeName);
	}

	public static void enter_RecipientsEmail(String element) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.RecipientsEmailTfXpath")),
				element, methodeName);
	}

	public static void enter_Message(String element) throws InterruptedException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Thread.sleep(1000);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.MessageTextfieldXpath")),
				element, methodeName);
	}

	public static void click_EmailSendButton() throws InterruptedException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Thread.sleep(1000);
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.SendEmailButtonXpath")),
				methodeName);

	}

	public static WebElement   get_MailSendConformationMsgElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.mailSendConformationmsgXpath")),
				methodeName);
	}

	public static WebElement   get_EmailProductNameElement() throws ParseException {
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ItemNameXpath"),
						5);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ItemNameXpath")),
				methodeName);
	}

	public static WebElement   get_EmailProductKeyElement() throws ParseException {
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ItemKeyXpath"),
						5);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ItemKeyXpath")),
				methodeName);
	}

	public static WebElement   get_EmailProductPriceElement() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ItemPriceXpath"),
						25);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ItemPriceXpath")),
				methodeName);
	}

	public static WebElement   get_SenderNameElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.SenderNameTfXpath")),
				methodeName);
	}

	public static WebElement   get_SenderEmailElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.SenderEmailTfXpath")),
				methodeName);
	}

	public static WebElement   get_RecipientNameElement() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.RecipientsNameTfXpath")),
				methodeName);
	}

	public static WebElement   get_RecipientEmailElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.RecipientsEmailTfXpath")),
				methodeName);
	}

	public static WebElement get_ItemNameElement() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductNamexpath"),
				30);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductNamexpath")),
				methodeName);
	}

	public static WebElement   get_ItemKeyElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductKeyxpath")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ProductKeyxpath")),
				methodeName);
	}

	public static WebElement   get_ShareItWithMemborsElement() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.ShareItWithMemberOptionsXpath")),
				methodeName);
	}

	public static WebElement   get_ErrorMsgElement() {

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ErrorMsgXpath")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.ErrorMsgXpath")),
				methodeName);
	}

	public static void click_SendEmailButton() {
		CommonMethods.waitTillElementClickable(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.SendEmailButtonXpath")),
				15);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ProductDetailsPage.AutoReorderModel.CreateSubcribtionButton")));
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.ShareTab.EmailSpecifictions.SendEmailButtonXpath")),
				methodeName);

	}

	public static WebElement   get_PDPItemQtyElement() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyXpath")), methodeName);
	}

	public static WebElement   get_PDPItemQtyListElement(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ItemQtyListXpath") + "[" + i + "]"),
				methodeName);
	}

	public static void click_AutoReorderButton() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton")));
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderButton")),
				methodeName);

	}

	public static void click_FrequencyField() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderModel.FrequencyTextField")),
				methodeName);

	}

	public static void click_CreateSubsription() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ProductDetailsPage.AutoReorderModel.CreateSubcribtionButton")));
		CommonMethods
				.clickElementWithJavaScript(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.AutoReorderModel.CreateSubcribtionButton")),
						methodeName);

	}

	public static void click_AutoReorderModelCloseIcon() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderModel.CrossIcon")));
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.AutoReorderModel.CrossIcon")),
				methodeName);

	}

	public static void click_SurveypopupCloseIcon() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SurveyPopup.closeButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SurveyPopup.closeButton")),
				methodeName);
	}

	public static void click_WriteProductReviewButton() throws ParseException, InterruptedException {
		String xpath = "";
		Reporter.log("Verify Review Write FirstButton exist... ");

		CommonMethods.scrollWindow_Dynamic_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath("//*[@id='footer_subscription_emailid']"));

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				"//*[@id='__next']/div/main/div/section/section/section/div[1]/div/section/section/section[2]/strong"));
		Thread.sleep(2000);
		Boolean isReviewWriteFirstButtonVisible = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewWriteFirstButton"), 6);

		System.out.println(" ReviewWrite First Button Visible=> " + isReviewWriteFirstButtonVisible);
		Reporter.log(" ReviewWrite First Button Visible=> " + isReviewWriteFirstButtonVisible);

		if (isReviewWriteFirstButtonVisible) {
			xpath = PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewWriteFirstButton");

		} else {
			xpath = PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewWriteButton");
		}

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewWriteFirstButton"), 2);

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(xpath), methodeName);

	}

	public static void click_ReviewRatingImage(String strRaingNumer) throws ParseException {
		String xpath = PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewRatingPre")
				+ strRaingNumer
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewRatingPost");
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + xpath, 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(xpath));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(), By.xpath(xpath), methodeName);
	}

	public static void enter_ReviewTitle(String element) throws InterruptedException, ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewTitle"), 20);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Thread.sleep(1000);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewTitle")), element,
				methodeName);
	}

	public static void enter_ReviewDetails(String element) throws InterruptedException, ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewDetails"), 10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Thread.sleep(1000);
		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewDetails")),
				element, methodeName);
	}

	public static void click_ReviewSubmitButton() {
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewSubmit")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewSubmit")),
				methodeName);
	}

	public static WebElement   get_ReviewSubmitButton() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewSubmit")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.ReviewSubmit")),
				methodeName);
	}

	public static WebElement   get_AttributeName(int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.SpecificationTab.TableRow.AttributeName"),
				1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.SpecificationTab.TableRow.AttributeName")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.SpecificationTab.TableRow.AttributeName")),
				methodeName);
	}

	public static WebElement   get_AttributeValue(int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.SpecificationTab.TableRow.AttributeValue"),
				1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.SpecificationTab.TableRow.AttributeValue")));
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.SpecificationTab.TableRow.AttributeValue"),
				5);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab.TableRowList")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.SpecificationTab.TableRow.AttributeValue")),
				methodeName);
	}

	public static void click_SpecificationsTab() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecificationTab")), methodeName);
	}

	public static WebElement   get_SpecialPriceText() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecialPriceSection.SpecialPriceText"),
				10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecialPriceSection.SpecialPriceText")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecialPriceSection.SpecialPriceText")),
				methodeName);
	}

	public static WebElement   get_freeShippingText() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.FreeShippingSection.FreeShippingText"),
				2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.FreeShippingSection.FreeShippingText")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.FreeShippingSection.FreeShippingText")),
				methodeName);
	}

	public static WebElement   get_DiscountedSavingPrice() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("ProductDetailsPage.SpecialPriceSection.DiscountedPriceXpath"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ProductDetailsPage.SpecialPriceSection.DiscountedPriceXpath")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.SpecialPriceSection.DiscountedPriceXpath")),
						methodeName);
	}

	public static WebElement   get_PriceBreakSectionQty(int i, int j) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakRows") + "[" + i
				+ "]" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakColumns")
				+ "[" + j + "]", 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakRows")
						+ "[" + i + "]" + PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakColumns")
						+ "[" + j + "]"));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakRows")
						+ "[" + i + "]"
						+ PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakColumns")
						+ "[" + j + "]"),
				methodeName);
	}

	public static WebElement   get_PriceBreakSectionPrice(int i) throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakRows") + "[" + i
				+ "]" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakColumns")
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakPrice"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakRows") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakColumns")
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakPrice")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakRows") + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakColumns")
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.PriceBreakGrid.PriceBreakPrice")),
				methodeName);
	}

	public static void enter_ItemQty(String element) throws InterruptedException, ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.UpdateItemQtyTextBox"),
				10);
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		Thread.sleep(1000);
		CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.UpdateItemQtyTextBox")),
				"").click();

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.UpdateItemQtyTextBox")),
				element, methodeName);

	}

	public static WebElement   get_OutOfStockButton() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.OutOfStockButton")));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.OutOfStockButton")),
				methodeName);
	}

	public static WebElement   get_ReStockMsg() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.RestockText")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.RestockText")),
				methodeName);
	}

	public static WebElement   get_NotificationMsg() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.NotificationMsg")));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.NotificationMsg")),
				methodeName);
	}

	public static void enter_OutOfStockEmailId(String element) throws InterruptedException, ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.EmailIdTextField"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.EmailIdTextField")));

		CommonMethods.enterText(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.OutOfStockSection.EmailIdTextField")),
						element, methodeName);

	}

	public static void click_OutOfStockSubmit() throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.SubmitButton"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.SubmitButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.SubmitButton")),
				methodeName);
	}

	public static WebElement   get_RestockNotificationMsg() {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ProductDetailsPage.OutOfStockSection.ReStockNotificationMsg")));
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.OutOfStockSection.ReStockNotificationMsg")),
						methodeName);
	}

	public static void click_Compare(int i) throws ParseException {

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList") + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareButton"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList") + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareButton")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList") + "[" + i
						+ "]" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareButton")),
				methodeName);
	}

	public static WebElement   get_CompareProductName(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList") + "[" + i
						+ "]"
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSection.ProductName")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList") + "[" + i
						+ "]"
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSection.ProductName")),
				methodeName);
	}

	public static WebElement   get_CompareProductPrice(int i) {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList") + "[" + i
						+ "]"
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSection.ProductPrice")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSectionList") + "[" + i
						+ "]"
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.CompareSection.ProductPrice")),
				methodeName);
	}

	public static WebElement   get_MiniCartCartIconSubtotal() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.CartsubTotal")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.CartsubTotal")), methodeName);

	}

	public static WebElement   get_MiniCartCartIconProductCount() {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.Cart.ProductCount")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.Cart.ProductCount")), methodeName);

	}

	public static void click_CustomizeRecommWidgetRightArrow() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance().getProperty(
								"ProductDetailsPage.MiniCart.CustomizeItemSection.RecommendedWidgetGrid.RightArrow"),
						5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"ProductDetailsPage.MiniCart.CustomizeItemSection.RecommendedWidgetGrid.RightArrow")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty(
						"ProductDetailsPage.MiniCart.CustomizeItemSection.RecommendedWidgetGrid.RightArrow")),
				methodeName);

	}

	public static WebElement   get_CustomizeCartProductName(String strXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath

				+ PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemName"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + PropertyLoader
				.getInstance().getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemName")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemName")),
				methodeName);
	}

	public static WebElement   get_CustomizeCartProductPrice(String strXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath

				+ PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemPrice"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemPrice")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ItemPrice")),
				methodeName);
	}

	public static void click_CustomizeCartProductAutoReorderCheckbox(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath + PropertyLoader.getInstance().getProperty(
						"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.AutoreorderSection.checkbox"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty(
						"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.AutoreorderSection.checkbox")));
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty(
						"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.AutoreorderSection.checkbox")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty(
						"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.AutoreorderSection.checkbox")),
				methodeName);

	}

	public static void click_CustomizeCartProductAdd(String strXpath) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strXpath + PropertyLoader.getInstance()
						.getProperty("ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ProductAddButton"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty(
						"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ProductAddButton")));

		CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
				By.xpath(strXpath + PropertyLoader.getInstance().getProperty(
						"ProductDetailsPage.MiniCart.CustomizeItemSection.CustomizeCart.ProductAddButton")),
				methodeName);

	}

	public static WebElement   get_MiniCartCustomizeProductName(String strXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath

				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.ItemGrid.ItemName"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.ItemGrid.ItemName")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.ItemGrid.ItemName")),
				methodeName);
	}

	public static WebElement   get_MiniCartCustomizeProductPrice(String strXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath

				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.ItemGrid.ItemPrice"), 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				strXpath + PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.ItemGrid.ItemPrice")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.MiniCart.ItemGrid.ItemPrice")),
				methodeName);
	}

	// public static void click_GroupViewAllLink() throws ParseException {
	// methodeName =
	// CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
	// "_", 1);
	// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
	// "xpath==" +
	// PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink"),
	// 20);
	// CommonMethods.scrollWindow_UntilElementVisible_JavaScript(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")));
	//
	// CommonMethods.clickElement(driver,
	// By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")),
	// methodeName);
	//
	// }

	public static WebElement   get_GroupViewAllLink() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")

				, 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.GroupViewAllLink")), methodeName);
	}

	public static WebElement   get_MPNNumber() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("")

				, 5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MPNNumber")),
				methodeName);
	}

	public static void click_SiginSucessfullGridCloseIcon() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.AddToList.SignInSucessMsgGridCloseIcon"), 2);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.AddToList.SignInSucessMsgGridCloseIcon")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.AddToList.SignInSucessMsgGridCloseIcon")),
				methodeName);

	}

	public static WebElement   get_ItemAddedToListMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AddToList.ItemAddedToListMsg"),
				10);

		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.AddToList.ItemAddedToListMsg")),
						methodeName);
	}

	public static void click_ProductDetailsAddToCartButton() {
		try {

			WebElement elementProductDetailsAddToCartButton = (new WebDriverWait(getInstance().getDriver(), Duration.ofSeconds(30)))
					.until(ExpectedConditions.elementToBeClickable(By.xpath(
							PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"))));

			boolean isProductDetailsAddToCartButton = elementProductDetailsAddToCartButton.isDisplayed();

			System.out.println("isProductDetailsAddToCartButton=> " + isProductDetailsAddToCartButton);
			// sandy changes
			// CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
			// "xpath==" +
			// PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"),
			// 10);
			CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
					"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath"), 2);

			CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath")));

			methodeName = CommonMethods
					.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(), "_", 1);

			System.out.println("Before Waiting for 1 sec" + methodeName);
			Thread.sleep(1000);

			CommonMethods.hoverElement(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath")),
					methodeName);

			CommonMethods.clickElementWithJavaScript(getInstance().getDriver(),
					By.xpath(PropertyLoader.getInstance().getProperty("productdetialsPage_AddCart_button_Xpath")),
					methodeName);

		} catch (Throwable e) {

			e.printStackTrace();
		}

	}

	public static WebElement   get_MiniCartProductName() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductName"), 40);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.ProductName")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.ProductName")), methodeName);
	}

	public static WebElement   get_MiniCartProductKey() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductKey"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.ProductKey")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.ProductKey")), methodeName);
	}

	public static WebElement   get_MiniCartProductPrice() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductPrice"), 20);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.ProductPrice")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.ProductPrice")), methodeName);
	}

	public static WebElement   get_MiniCartProductQty() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductQty"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.ProductQty")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("MiniCart.ProductQty")), methodeName);
	}

	public static WebElement   get_MiniCartSubtotal() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("SearchResultPage.MiniCart.SubTotal")), methodeName);
	}

	public static void click_1ClickReorderLink() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.1clickreorderlink"),
				30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.1clickreorderlink")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.1clickreorderlink")),
				methodeName);
	}

	public static void click_ProductColor() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.xpathproductColorSelectionList"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.xpathproductColorSelectionList")));
		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.xpathproductColorSelectionList")),
						methodeName);
	}

	public static WebElement   get_ProductColorElement(int n) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.xpathproductColorSelectionList") + "[" + n + "]",
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.xpathproductColorSelectionList")
						+ "[" + n + "]"));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.xpathproductColorSelectionList") + "[" + n + "]"),
				methodeName);
	}

	public static WebElement   get_ProductDetailsTitle() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.xpathproductdetailsTitle"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.xpathproductdetailsTitle")));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.xpathproductdetailsTitle")),
				methodeName);
	}

	public static WebElement   get_StickyHeaderQtyField() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.StickyHeader.QtyFieldListBox");

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 1);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance()
					.getProperty("Products.ProducutDetailsPage.StickyHeader.QtyFieldtextBox");
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static void click_StickyHeaderAddToCart() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.AddToCartButton"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.AddToCartButton")));
		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.StickyHeader.AddToCartButton")),
						methodeName);

	}

	public static WebElement   get_StickyHeaderProductPrice() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.ProductPrice"),
				10);

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.ProductPrice")),
				methodeName);
	}

	public static WebElement   get_StickyHeaderProductName() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.ProductName"),
				10);

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.StickyHeader.ProductName")),
				methodeName);
	}

	public static void click_LockerLockListBox() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.ListBox"),
				10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.ListBox")));
		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.ListBox")),
						methodeName);

	}

	public static void enter_MasterLockKeyNumber(String strKeyNumber) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.KeyNumberTextBox"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.KeyNumberTextBox")));

		CommonMethods.enterText(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.KeyNumberTextBox")),
				strKeyNumber, methodeName);
	}

	public static void click_LockerLockUpdateSelection() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods
				.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.UpdateSelectionLink"),
						10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.UpdateSelectionLink")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.MasterlockLockerLock.UpdateSelectionLink")),
				methodeName);

	}

	public static void click_SelectLengthUparrow() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.SelectLength.LengthtextBox.Uparrow"), 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.SelectLength.LengthtextBox.Uparrow")));
		CommonMethods
				.clickElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("Products.ProducutDetailsPage.SelectLength.LengthtextBox.Uparrow")),
						methodeName);

	}

	public static void click_SelectLengthDownarrow() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("Products.ProducutDetailsPage.SelectLength.LengthtextBox.Downarrow"), 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("Products.ProducutDetailsPage.SelectLength.LengthtextBox.Downarrow")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance()
						.getProperty("Products.ProducutDetailsPage.SelectLength.LengthtextBox.Downarrow")),
				methodeName);

	}

	public static WebElement   get_AttributeLabelName(String strXpath, int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AttributeName"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AttributeName")));

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("Products.ProducutDetailsPage.AttributeName")),
				methodeName);
	}

	public static WebElement   get_AttributeValueListbox(String strXpath, int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + "[" + i + "]", 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]"));

		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]"), methodeName);
	}

	public static WebElement   get_MiniCartProductName(String strXpath, int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("MiniCart.ProductDetailsTile.ProductName"), 30);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("MiniCart.ProductDetailsTile.ProductName")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("MiniCart.ProductDetailsTile.ProductName")),
				methodeName);
	}

	public static WebElement   get_MiniCartProductKey(String strXpath, int i) throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("MiniCart.ProductDetailsTile.ProductKey"), 10);

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath + "[" + i + "]"
				+ PropertyLoader.getInstance().getProperty("MiniCart.ProductDetailsTile.ProductKey")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(strXpath + "[" + i + "]"
						+ PropertyLoader.getInstance().getProperty("MiniCart.ProductDetailsTile.ProductKey")),
				methodeName);
	}

	public static void click_QuantityListBox() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.QuantityListBox"), 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.QuantityListBox")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.QuantityListBox")), methodeName);

	}

	public static void click_ProductDescription() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.ProductDescriptionTab"), 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ProductDescriptionTab")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ProductDescriptionTab")),
				methodeName);

	}

	public static void click_FrequentlyPurchasedTogether() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath=="
						+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.FrequentlyPurchasedTogetherTab"),
				1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.FrequentlyPurchasedTogetherTab")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.FrequentlyPurchasedTogetherTab")),
				methodeName);

	}

	public static void click_RelatedProductsAndAccessories() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.RelatedProductsAndAccessoriesTab"), 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.RelatedProductsAndAccessoriesTab")));
		CommonMethods.clickElement(getInstance().getDriver(), By
				.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.RelatedProductsAndAccessoriesTab")),
				methodeName);

	}

	public static void click_Reviews() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.ReviewsTab"), 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ReviewsTab")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.ReviewsTab")), methodeName);

	}

	public static void click_QuestionsAndAnswers() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProductDetailsPage.QuestionAndAnswersTab"), 1);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.QuestionAndAnswersTab")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProductDetailsPage.QuestionAndAnswersTab")),
				methodeName);

	}

	public static WebElement   get_CustomizeItemQtyField() throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = PropertyLoader.getInstance().getProperty("CustomizeItemPage.MainProductQty");

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 1);
		if (!isElementPresent) {
			strXpath = PropertyLoader.getInstance().getProperty("CustomizeItemPage.MainProductQtyTf");
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement   get_CustomizeItemAddOnsQtyField(String strRowXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = strRowXpath
				+ PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnTable.Row.Qty");

		boolean isElementPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + strXpath, 1);
		if (!isElementPresent) {
			strXpath = strRowXpath + PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnTable.Row.QtyTf");
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement   get_CustomizeItemAddOnsModelNum(String strRowXpath, int modelAttributeIndex)
			throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = strRowXpath
				+ PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnTable.Row.Cell") + "["
				+ modelAttributeIndex + "]";

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement   get_CustomizeItemAddOnsAdd(String strRowXpath) throws ParseException {

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);

		String strXpath = strRowXpath
				+ PropertyLoader.getInstance().getProperty("CustomizeItemPage.AddOnTable.Row.Add");

		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strXpath));
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(strXpath), methodeName);

	}

	public static WebElement   get_FinalDiscountedPrice() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath==" + PropertyLoader.getInstance()
				.getProperty("ProductDetailsPage.SpecialPriceSection.FinalDiscountedPriceXpath"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(PropertyLoader
				.getInstance().getProperty("ProductDetailsPage.SpecialPriceSection.FinalDiscountedPriceXpath")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods
				.getElement(getInstance().getDriver(),
						By.xpath(PropertyLoader.getInstance()
								.getProperty("ProductDetailsPage.SpecialPriceSection.FinalDiscountedPriceXpath")),
						methodeName);
	}

	public static WebElement   get_OlddPrice() throws ParseException {
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(), "xpath=="
				+ PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecialPriceSection.OldPriceXpath"), 30);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecialPriceSection.OldPriceXpath")));

		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		return CommonMethods.getElement(getInstance().getDriver(), By.xpath(
				PropertyLoader.getInstance().getProperty("ProductDetailsPage.SpecialPriceSection.OldPriceXpath")),
				methodeName);
	}

	public static WebElement   get_AdvantageRewardLableElement() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("PDP_Advantage_PriceLable"), 5);

		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("PDP_Advantage_PriceLable")), methodeName);
	}

	public static WebElement   get_BestDiscountAppliedMsg() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("ProducutDetailsPage.BestPriceValidationMessage"),
				5);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProducutDetailsPage.BestPriceValidationMessage")));
		return CommonMethods.getElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("ProducutDetailsPage.BestPriceValidationMessage")),
				methodeName);
	}

	public static void click_SeeMoreDetailsLink() throws Throwable {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		String strSeeMoreDetailsLink = PropertyLoader.getInstance()
				.getProperty("productdetialsPage.ThreeColView.SeeMoreDetailsLink");
		boolean isThreeColSeeMoreDetailsLinkPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + strSeeMoreDetailsLink, 10);
		if (!isThreeColSeeMoreDetailsLinkPresent) {
			strSeeMoreDetailsLink = PropertyLoader.getInstance().getProperty("productdetialsPage.SeeMoreDetailsLink");
		}
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(), By.xpath(strSeeMoreDetailsLink));
		// CommonMethods.hoverElement(getInstance().getDriver(),
		// By.xpath(strSeeMoreDetailsLink), methodeName);

		CommonMethods.ForciblyClickElement(getInstance().getDriver(),
				CommonMethods.getElement(getInstance().getDriver(), By.xpath(strSeeMoreDetailsLink), methodeName));
	}

	public static void click_ReadReturnPolicyLink() throws ParseException {
		methodeName = CommonMethods.getStringAfterSplitWith(Thread.currentThread().getStackTrace()[1].getMethodName(),
				"_", 1);
		CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
				"xpath==" + PropertyLoader.getInstance().getProperty("productdetialsPage.ReadReturnPolicyLink"), 10);
		CommonMethods.scrollWindow_UntilElementVisible_JavaScript(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("productdetialsPage.ReadReturnPolicyLink")));
		CommonMethods.clickElement(getInstance().getDriver(),
				By.xpath(PropertyLoader.getInstance().getProperty("productdetialsPage.ReadReturnPolicyLink")),
				methodeName);
	}

}

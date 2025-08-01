package com.systemax.selenium.utility;

import java.util.Date;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailAccess {

	// Replace sender@example.com with your "From" address.
	// This address must be verified.
	static final String FROM = "psi@globalindustrial.com";
	static final String FROMNAME = "QATEAM";

	// Replace recipient@example.com with a "To" address. If your account
	// is still in the sandbox, this address must be verified.
	static final String TO = "parag.sanyasi@gmail.com";

	// Replace smtp_username with your Amazon SES SMTP user name.
	// static final String SMTP_USERNAME = "ps@globalindustrial.com";
	static final String SMTP_USERNAME = "ps@globalindustrial.comm";

	// Replace smtp_password with your Amazon SES SMTP password.
	static final String SMTP_PASSWORD = "miraj22@@";

	// The name of the Configuration Set to use for this message.
	// If you comment out or remove this variable, you will also need to
	// comment out or remove the header below.
	static final String CONFIGSET = "ConfigSet";

	// Amazon SES SMTP host name. This example uses the US West (Oregon) Region.
	// static final String HOST = "email-smtp.us-west-2.amazonaws.com";
	// static final String HOST = "smtp.office365.com";
	static final String HOST = "10.10.200.62";

	// The port you will connect to on the Amazon SES SMTP endpoint.
	static final int PORT = 25;

	static final String SUBJECT = "Amazon SES test (SMTP interface accessed using Java)";

	static final String BODY = String.join(System.getProperty("line.separator"), "<h1>Amazon SES SMTP Email Test</h1>",
			"<p>This email was sent with Amazon SES using the ",
			"<a href='https://github.com/javaee/javamail'>Javamail Package</a>",
			" for <a href='https://www.java.com'>Java</a>.");

	// Name: Mail
	// JNDI Name: Mail
	// JavaMaail Properties: (Paste below Lines)
	// mail.store.protocol=pop3
	// mail.smtp.port=25
	// mail.user=nobody
	// mail.host=10.10.200.62
	// mail.transport.protocol=smtp

	public static void main(String[] args) throws Exception {

		// // EmailAccess test = new EmailAccess();
		// // test.doTest();
		//
		// Email email = new SimpleEmail();
		// email.setHostName("10.10.200.62");
		//
		//
		//
		// // email.setHostName("outlook.office365.com");
		//
		// email.setSmtpPort(25);
		// email.setAuthenticator(new
		// DefaultAuthenticator("ps@globalindustrial.com", "****"));
		// email.setStartTLSEnabled(true);
		// try {
		// email.setFrom("psglobalindustrial.com");
		// email.setSubject("Job Failure");
		// email.setDebug(true);
		// email.setMsg("This is a test mail ... :-)");
		// email.addTo("psi@globalindustrial.com");
		// email.send();
		// } catch (EmailException e) {
		// e.printStackTrace();
		// }

		// Create a Properties object to contain connection configuration
		// information.
		Properties props = System.getProperties();
		props.put("mail.transport.protocol", "smtp");
		props.put("mail.smtp.port", PORT);
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.auth", "false");

		// Create a Session object to represent a mail session with the
		// specified properties.
		Session session = Session.getDefaultInstance(props);

		// Create a message with the specified information.
		MimeMessage msg = new MimeMessage(session);
		msg.setFrom(new InternetAddress(FROM, FROMNAME));
		msg.setRecipient(Message.RecipientType.TO, new InternetAddress(TO));
		msg.setSubject(SUBJECT);
		msg.setContent(BODY, "text/html");

		// Add a configuration set header. Comment or delete the
		// next line if you are not using a configuration set
		msg.setHeader("X-SES-CONFIGURATION-SET", CONFIGSET);

		// Create a transport.
		Transport transport = session.getTransport();

		// Send the message.
		try {
			System.out.println("Sending...");

			// Connect to Amazon SES using the SMTP username and password you
			// specified above.
			transport.connect(HOST, SMTP_USERNAME, SMTP_PASSWORD);

			// Send the email.
			transport.sendMessage(msg, msg.getAllRecipients());
			System.out.println("Email sent!");
		} catch (Exception ex) {
			System.out.println("The email was not sent.");
			System.out.println("Error message: " + ex.getMessage());
		} finally {
			// Close and terminate the connection.
			transport.close();
		}
	}

	@SuppressWarnings("unused")
	private void doTest() throws AddressException, javax.mail.MessagingException {

		final String username = "psanyasi@office365.com";
		final String passwd = "miraj22@@";
		final String from = "psanyasi@office365.com";
		Properties props = new Properties();
		props.put("mail.smtp.host", "smtp.office365.com");
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.port", "587");
		props.put("mail.smtp.starttls.enable", "true");

		Session session = Session.getInstance(props, new Authenticator() {
			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, passwd);
			}
		});

		MimeMessage msg = new MimeMessage(session);
		msg.setFrom(new InternetAddress(from));
		msg.setRecipients(Message.RecipientType.TO, "psanyasi@office365.com");
		msg.setSubject("Testing SMTP using [" + from + "]");
		msg.setSentDate(new Date());
		msg.setText("Hey, this is a test from [" + from + "]");
		Transport.send(msg);
		System.out.println("Sent Ok");
	}

}

// ====================================================================================================================================================
/// Leo work

// public EmailAccess() {
// // System.out.println(" Pre Pg Signin=>" +
// // GlobalVariables.oDriver.getTitle().toString());
// // if (GlobalVariables.oDriver.getTitle().equals("Immortalize")) {
// // throw new IllegalStateException(
// // "This is Email Access page, current page is: " +
// // GlobalVariables.oDriver.getCurrentUrl());
// // }
// // System.out.println(" Pre Pg Signin=>");
// }
//
// public void execute(String reportFileName) throws Throwable {
// try {
//
// System.out.println("Send Mail Start Here=>");
//
// final String username = "@globalindustrial.com";//
// GlobalVariables.testData.get("SendReportEmailID");
// // //
// // "testimmo17@gmail.com";
// final String password = "password"; //
// GlobalVariables.testData.get("SendReportEmailPassword");
// // //"leoleo_123";
// final String RecepientTOEMailIDS = " @globalindustrial.com"; //
// GlobalVariables.testData.get("RecepientTOEMailIDS");
// final String RecepientCCEMailIDS = "Parag.Sanyasi@gmail.com"; //
// GlobalVariables.testData.get("RecepientCCEMailIDS");
// final String RecepientBCCEMailIDS = "ParagSanyashi@gmail.com"; //
// GlobalVariables.testData.get("RecepientBCCEMailIDS");
//
// String[] to = { RecepientTOEMailIDS };
// String[] cc = { RecepientCCEMailIDS };
// String[] bcc = { RecepientBCCEMailIDS };
//
// Properties props = new Properties();
// props.put("mail.smtp.starttls.enable", "true");
// props.put("mail.smtp.auth", "true");
// props.put("mail.smtp.host", "10.10.200.62");
// props.put("mail.smtp.port", "25");
//
// props.put("mail.smtp.connectiontimeout", "1000");
// props.put("mail.smtp.timeout", "1000");
//
// Session session = Session.getInstance(props, new
// javax.mail.Authenticator() {
// protected PasswordAuthentication getPasswordAuthentication() {
// return new PasswordAuthentication(username, password);
// }
// });
//
// Message message = new MimeMessage(session);
// message.setFrom(new InternetAddress(username));
// // message.setRecipients(Message.RecipientType.TO,
// // InternetAddress.parse(RecepientTOEMailIDS));
// // message.setRecipients(Message.RecipientType.CC,
// // InternetAddress.parse(RecepientCCEMailIDS));
// // message.setRecipients(Message.RecipientType.BCC,
// // InternetAddress.parse(RecepientBCCEMailIDS));
//
// for (int i = 0; i < to.length; i++) {
// message.addRecipient(Message.RecipientType.TO, new
// InternetAddress(to[i]));
// }
//
// for (int i = 0; i < cc.length; i++) {
// message.addRecipient(Message.RecipientType.CC, new
// InternetAddress(cc[i]));
// }
//
// for (int i = 0; i < bcc.length; i++) {
// message.addRecipient(Message.RecipientType.BCC, new
// InternetAddress(bcc[i]));
// }
//
// message.setSubject("WebSelenium Automation Test Execution Reports !");
// message.setText("Dear Mail Crawler," + "No spam to my email, please!");
// message.setContent("<h1>Hello Plz Review 'Test Repor'</h1>",
// "text/html");
//
// MimeBodyPart messageBodyPart = new MimeBodyPart();
//
// Multipart multipart = new MimeMultipart();
//
// messageBodyPart = new MimeBodyPart();
//
// String file = System.getProperty("user.dir") + "\\test-output\\";
// System.out.println("Dir path=>" + file.toString());
//
// String fileName = reportFileName;
// DataSource source = new FileDataSource(file + fileName);
// messageBodyPart.setDataHandler(new DataHandler(source));
// messageBodyPart.setFileName(fileName);
// multipart.addBodyPart(messageBodyPart);
//
// message.setContent(multipart);
// System.out.println("Sending");
// Transport.send(message);
// System.out.println("Done");
// } catch (MessagingException e) {
// System.out.println("Exception ==>=>" + e.toString());
// throw new RuntimeException(e);
// }
//
// }
//
// //
// // public void ActivateAccountInGamilByLink(String email, String
// // gmailpassword) {
// // try
// // {
// // System.out.println("Verify Gmail :" );
// // //Verify Gmail Home Page
// // VerifyGmailHomePage();
// //
// // Assert.assertTrue(isUserLoggedInSuccessfully(email,gmailpassword),
// "User
// // failed to login");
// //
// // //Click Optional Aactions Button
// // ClickOnOptionalAactionsToreachGmail();
// // Thread.sleep(3000);
// //
// // //Read & Verify Unread Gmail Messages
// // ReadVerifyUnreadGmailMessages();
// //
// // }
// // catch (Throwable e) {
// // // TODO: handle exception
// // System.out.println("Excep in Account Activate :" +
// // e.getMessage().toString());
// // }
// // }
// //
// // public void VerifyGmailHomePage() {
// //
// //
// GlobalVariables.oDriver.get("https://accounts.google.com/ServiceLogin?");
// // GlobalVariables.oDriver.manage().window().maximize();
// // System.out.println("Tile=>" +
// // GlobalVariables.oDriver.getTitle().toString());
// // Assert.assertEquals("Sign in - Google Accounts",
// // GlobalVariables.oDriver.getTitle());
// // }
// //
// //
// // public void EnterGEmail(String parameter,String email)
// // {
// // //System.out.println("email" + email.toString());
// // GlobalVariables.oDriver.findElement(By.id("Email")).sendKeys(email);
// // }
// // public void ClickNextButton()
// // {
// // GlobalVariables.oDriver.findElement(By.id("next")).click();
// // }
// //
// // public void EnterGEmailPassword(String parameter,String gmailpassword)
// // {
// // WebDriverWait wait = new WebDriverWait(GlobalVariables.oDriver, 10);
// // WebElement element = wait.until(
// // ExpectedConditions.visibilityOfElementLocated(By.id("Passwd")));
// //
// GlobalVariables.oDriver.findElement(By.id("Passwd")).sendKeys(gmailpassword);
// // }
// //
// // public boolean isUserLoggedInSuccessfully(String email, String
// // gmailpassword)
// // {
// // boolean returnflag=false;
// // try
// // {
// //
// // //Enter email
// // EnterGEmail("id", email);
// //
// // //Click Next Button
// // ClickNextButton();
// //
// // //Enter Password
// // EnterGEmailPassword("id", gmailpassword);
// //
// // //Click SignIn Button
// // ClickSignInButton();
// //
// // if (GlobalVariables.oDriver.findElement(By.xpath("//*[@title='Google
// // apps']")).isDisplayed() ) {
// // returnflag= true; }
// // else { returnflag= false; }
// // }
// // catch (Throwable e) {
// // // TODO: handle exception
// // }
// // return returnflag;
// // }
// //
// //
// // public void ClickSignInButton()
// // {
// // GlobalVariables.oDriver.findElement(By.id("signIn")).click();
// // }
// //
// // public void ClickOnOptionalAactionsToreachGmail()
// // {
// // // some optional actions for reaching gmail inbox
// // GlobalVariables.oDriver.findElement(By.xpath("//*[@title='Google
// // apps']")).click();
// // GlobalVariables.oDriver.findElement(By.id("gb23")).click();
// // }
// //
// // public void ReadVerifyUnreadGmailMessages()
// // {
// // try
// // {
// // Thread.sleep(5000);
// // // now talking un-read email form inbox into a list
// // List<WebElement> unreademail =
// //
// GlobalVariables.oDriver.findElements(By.cssSelector("div.xT>div.y6>span>b"));
// //
// // int tempUnreadmailcount = unreademail.size();
// // System.out.println(" unreademail.size() " + unreademail.size());
// // Thread.sleep(5000);
// //// WebDriverWait wait1 = new WebDriverWait(oDriver, 10);
// //// WebElement element1 = wait.until(
// //
// ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='zF']")));
// //
// // // Mailer name for which i want to check do i have an email in my
// inbox
// // String MyMailerSubject = "Immortalize - Account activation required";
// // boolean isActivationmailExist= false;
// // long endTime = System.nanoTime() + TimeUnit.NANOSECONDS.convert(5L,
// // TimeUnit.MINUTES);
// // do
// // {
// // // real logic starts here
// // for(int i=0;i<unreademail.size();i++){
// // if(unreademail.get(i).isDisplayed()==true){
// // System.out.println("unreademail=> " +
// // unreademail.get(i).getText().toString() + " Mailer=> " +
// // MyMailerSubject);
// // // now verify if you have got mail form a specific mailer (Note
// Un-read
// // mails)
// // // for read mails xpath loactor will change but logic will remain same
// // if(unreademail.get(i).getText().contains(MyMailerSubject)){
// // System.out.println("Yes we have got mail form " + MyMailerSubject);
// // // also you can perform more actions here
// // // like if you want to open email form the mailer
// // unreademail.get(i).click();
// // isActivationmailExist=true;
// // break;
// // }else{
// // System.out.println("No mail found of Subject " + MyMailerSubject);
// // }
// // }
// // }
// // Thread.sleep(5000);
// //
// //// WebDriverWait wait = new WebDriverWait(GlobalVariables.oDriver,60);
// //// //WebElement element = wait.until(
// // ExpectedConditions.(By.cssSelector("div.xT>div.y6>span>b"))); //
// // visibilityOfElementLocated(By.xpath("//*[@id='thisismeprivacy']")));
// //// WebElement element =
// //
// wait.until(ExpectedConditions.textToBePresentInElement(By.cssSelector("div.xT>div.y6>span>b"),
// // MyMailerSubject));
// //
// // //element.click();
// //
// //
// // unreademail =
// //
// GlobalVariables.oDriver.findElements(By.cssSelector("div.xT>div.y6>span>b"));
// // System.out.println(" In WHILE LOOP unreademail.size()=> " +
// // unreademail.size() + " AND tempUnreadmailcount => " +
// tempUnreadmailcount
// // );
// // }
// // while(System.nanoTime() < endTime && !isActivationmailExist) ;
// // //while(unreademail.size() >= tempUnreadmailcount &&
// // !isActivationmailExist) ;
// //
// // Assert.assertTrue(isActivationmailExist,"False : Activation Email Not
// // Received in Inbox");
// //
// // String url1=null;
// // String url=null;
// // List<WebElement> links =
// // GlobalVariables.oDriver.findElements(By.tagName("a")); //This will
// store
// // all the link WebElements into a list
// // Thread.sleep(2000);
// // for(WebElement ele: links) // This way you can take the Url of each
// link
// // {
// // url = ele.getAttribute("href"); //To get the link you can use
// // getAttribute() method with "href" as an argument
// // System.out.println("TT Parth ==>=>" + url);
// //
// // if (url!=null && url.contains("immortalize.com/index/verifysignup"))
// // {
// // // immortalize:!mm0rt@l2016@
// // url1 = url;
// // System.out.println("Final ==>=>" + url);
// // //ele.click();
// // }
// // else if(url!=null && url.contains("index/verifysignup"))
// // {
// // url1 = url;
// // System.out.println("URl contains index only Final ==>=>" + url1);
// // }
// // }
// // System.out.println("Final url1 contains ==>=>" + url1);
// // // url1=
// //
// "http://beta.immortalize.com/index/verifysignup/cGFyYWdzQGxlb3RlY2hub3NvZnQubmV0";
// // String NewUrl=null;
// // String[] parts = url1.split("://");
// // if
// //
// (GlobalVariables.ServerAuthenticationParameters=="immortalize:!mm0rt@l2016@")
// // {
// // if (parts[0].equals("http")){
// // NewUrl= parts[0]+"://" +
// GlobalVariables.ServerAuthenticationParameters +
// // parts[1];
// // }else{
// // NewUrl= parts[0]+"s://" +
// GlobalVariables.ServerAuthenticationParameters
// // + parts[1];
// // }
// // }
// // else
// // {
// // NewUrl=url1;
// // }
// //
// //
// // Assert.assertTrue((url1!=null &&
// // url1.contains("index/verifysignup")),"Test case Fail :- Not valid
// URL");
// // System.out.println("Final Url for Verification=> " + NewUrl );
// // GlobalVariables.oDriver.get(NewUrl);
// //
// // }
// // catch (Throwable e) {
// // System.out.println("Exception ==>=>" + e.toString());
// // }
// // }
//
// // public class SendTestReportEmail {
//
// public static void execute2(String reportFileName) throws Throwable
//
// {
//
// final String EmailIDUserName = "testimmo17@gmail.com"; //
// "testimmo17@gmail.com";
// final String EmailIDpassword = "leoleo_123"; //
// GlobalVariables.testData.get("SendReportEmailPassword");
// // //"leoleo_123";
// final String RecepientTOEMailIDS = "@globalindustrial.com"; //
// GlobalVariables.testData.get("RecepientTOEMailIDS");
// final String RecepientCCEMailIDS = "Parag.Sanyasi@gmail.com"; //
// GlobalVariables.testData.get("RecepientCCEMailIDS");
// final String RecepientBCCEMailIDS = "Parag.Sanyasi@gmail.com";//
// GlobalVariables.testData.get("RecepientBCCEMailIDS");
//
// // props.put("mail.smtp.starttls.enable", "true");
// // props.put("mail.smtp.auth", "true");
// // props.put("mail.smtp.host", "smtp.gmail.com");
// // props.put("mail.smtp.port", "587");
// String file = System.getProperty("user.dir") + "\\test-output\\";
// System.out.println("Dir path=>" + file.toString());
//
// String path = file.toString();
//
// String[] to = { RecepientTOEMailIDS };
// String[] cc = { RecepientCCEMailIDS };
// String[] bcc = { RecepientBCCEMailIDS };
//
// EmailAccess.sendMail(EmailIDUserName, EmailIDpassword, "smtp.gmail.com",
// "587", "true", "true", true,
// "javax.net.ssl.SSLSocketFactory", "false", to, cc, bcc,
// "<Immortalize Automation Test Execution Reports !>", "<Hello Plz Review
// 'Test
// Repor>", path,
// reportFileName);
// }

// ====================================================================================================================================================

// public static boolean sendMail(String userName, String passWord, String
// host, String port, String starttls,
// String auth, boolean debug, String socketFactoryClass, String fallback,
// String[] to, String[] cc,
// String[] bcc, String subject, String text, String attachmentPath, String
// attachmentName) {
//
// // Object Instantiation of a properties file.
// Properties props = new Properties();
//
// props.put("mail.smtp.user", userName);
// props.put("mail.smtp.host", host);
//
// if (!"".equals(port)) {
// props.put("mail.smtp.port", port);
// }
//
// if (!"".equals(starttls)) {
// props.put("mail.smtp.starttls.enable", starttls);
// props.put("mail.smtp.auth", auth);
// }
//
// try {
//
// Session session = Session.getDefaultInstance(props, null);
// session.setDebug(debug);
// MimeMessage msg = new MimeMessage(session);
// msg.setText(text);
// msg.setSubject(subject);
// Multipart multipart = new MimeMultipart();
// MimeBodyPart messageBodyPart = new MimeBodyPart();
// DataSource source = new FileDataSource(attachmentPath);
// messageBodyPart.setDataHandler(new DataHandler(source));
// messageBodyPart.setFileName(attachmentName);
// multipart.addBodyPart(messageBodyPart);
//
// msg.setContent(multipart);
// msg.setFrom(new InternetAddress(userName));
//
// for (int i = 0; i < to.length; i++) {
// msg.addRecipient(Message.RecipientType.TO, new InternetAddress(to[i]));
// }
//
// for (int i = 0; i < cc.length; i++) {
// msg.addRecipient(Message.RecipientType.CC, new InternetAddress(cc[i]));
// }
//
// for (int i = 0; i < bcc.length; i++) {
// msg.addRecipient(Message.RecipientType.BCC, new InternetAddress(bcc[i]));
// }
//
// msg.saveChanges();
// Transport transport = session.getTransport("smtp");
// transport.connect(host, userName, passWord);
// transport.sendMessage(msg, msg.getAllRecipients());
// transport.close();
// return true;
//
// } catch (Exception mex) {
// System.out.println("Excep in loginValidUser :" +
// mex.getMessage().toString());
// mex.printStackTrace();
// return false;
// }
// }

// }

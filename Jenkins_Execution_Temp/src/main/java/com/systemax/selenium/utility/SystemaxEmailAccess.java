package com.systemax.selenium.utility;

import java.util.Properties;

import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class SystemaxEmailAccess {

	public static void main(String[] args) throws Throwable {

		// System.out.println(" Pre Pg Signin=>");
		// execute("Urgent_QA_Notification", "emailable-report.html");

	}

	public static void sendMail(String subject, String messageBody, String sendToList) throws Throwable {
		try {
			System.out.println("Send Mail Start Here=>");

			final String username = "GlobalAutomationTestTeam@globalindustrial.com";
			final String password = "password";

			final String RecepientTOEMailIDS = PropertyLoader.getInstance().getProperty("RecepientTOEMailIDS");
			// "pG@globalindustrial.com";
			// '3059058741@txt.att.net'

			final String RecepientCCEMailIDS = PropertyLoader.getInstance().getProperty("RecepientCCEMailIDS");
			final String RecepientBCCEMailIDS = PropertyLoader.getInstance().getProperty("RecepientBCCEMailIDS");

			String[] to = {};
			String[] cc = {};
			String[] bcc = {};

			if (!sendToList.isEmpty()) {
				to = sendToList.split(",");
			} else {
				to = RecepientTOEMailIDS.split(",");
			}

			if (!RecepientCCEMailIDS.isEmpty())
				cc = RecepientCCEMailIDS.split(",");

			if (!RecepientBCCEMailIDS.isEmpty())
				bcc = RecepientBCCEMailIDS.split(",");

			Properties props = new Properties();
			props.put("mail.smtp.starttls.enable", "true");
			props.put("mail.smtp.auth", "true");
			props.put("mail.smtp.host", "10.10.200.62");
			props.put("mail.smtp.port", "25");

			props.put("mail.smtp.connectiontimeout", "1000");
			props.put("mail.smtp.timeout", "1000");

			Session session = Session.getInstance(props, new javax.mail.Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(username, password);
				}
			});

			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(username));
			// message.setRecipients(Message.RecipientType.TO,
			// InternetAddress.parse(RecepientTOEMailIDS));
			// message.setRecipients(Message.RecipientType.CC,
			// InternetAddress.parse(RecepientCCEMailIDS));
			// message.setRecipients(Message.RecipientType.BCC,
			// InternetAddress.parse(RecepientBCCEMailIDS));
			if (to.length > 0) {
				for (int i = 0; i < to.length; i++) {
					message.addRecipient(Message.RecipientType.TO, new InternetAddress(to[i]));
				}
			}

			if (cc.length > 0) {
				for (int i = 0; i < cc.length; i++) {
					message.addRecipient(Message.RecipientType.CC, new InternetAddress(cc[i]));
				}
			}

			if (bcc.length > 0) {
				for (int i = 0; i < bcc.length; i++) {
					message.addRecipient(Message.RecipientType.BCC, new InternetAddress(bcc[i]));
				}
			}

			message.setSubject(subject);
			// message.setText("Dear Mail Crawler," + "No spam to my email,
			// please!");
			// message.setContent("<h1>Hello Plz Review 'Test Repor'</h1>",
			// "text/html");

			message.setContent(messageBody, "text/html");

			// MimeMultipart messageBodyPart = new MimeMultipart();
			// Multipart multipart = new MimeMultipart();
			// messageBodyPart = new MimeMultipart();
			//
			// Thread.sleep(1000);
			// String file = System.getProperty("user.dir") + "\\test-output\\";
			// System.out.println("Dir path=>" + file.toString());
			//
			// String fileName = reportFileName;
			// DataSource source = new FileDataSource(file + fileName);
			// messageBodyPart.setDataHandler(new DataHandler(source));
			// messageBodyPart.setFileName(fileName);
			//
			// multipart.addBodyPart(messageBodyPart);
			// message.setContent(multipart);

			System.out.println("Sending Email ");
			Transport.send(message);
			System.out.println("Done");

		} catch (Exception e) {
			System.out.println("Exception ==>=>" + e.toString());
			throw new RuntimeException(e);
		}

	}
}
// public class SystemaxEmailAccess {
//
// public static void main(String[] args) throws Exception {
//
// Email email = new SimpleEmail();
// email.setHostName("10.10.200.62");
// // email.setHostName("outlook.office365.com");
//
// email.setSmtpPort(25);
// email.setAuthenticator(new
// DefaultAuthenticator("pG@globalindustrial.com", "****"));
// email.setStartTLSEnabled(true);
// try {
// email.setFrom("pG@globalindustrial.com");
// email.setSubject("Job Failure");
// email.setDebug(true);
// email.setMsg("This is a test mail ... :-)");
// email.addTo("pG@globalindustrial.com");
// email.send();
// } catch (EmailException e) {
// e.printStackTrace();
// }
// }
//
// }

// ====================================================================================================================================================
// Leo work
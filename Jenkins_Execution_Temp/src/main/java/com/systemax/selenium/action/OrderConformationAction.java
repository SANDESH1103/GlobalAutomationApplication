package com.systemax.selenium.action;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

import com.systemax.selenium.constants.ConstantLoginAtCheckout_N24;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.page.OrderConformationPage;
import com.systemax.selenium.utility.ExcelUtils;
import com.systemax.selenium.utility.PropertyLoader;

import com.systemax.selenium.utility.WebDrFactory;

public class OrderConformationAction extends BaseClass {

	public static  String validateGuestUserCreatePasswordReqValidations(int iTestCaseRow, String strTestCaseName,
			SoftAssert objSA) throws Throwable, ParseException {

		ArrayList<Boolean> activeValidationMsgStatus = new ArrayList<Boolean>();
		String strActiveValidationMsg;
		int activeValidationCount;
		List<WebElement> activeValidationlist = null;
		String strInputString = "";
		while (iTestCaseRow >= 1) {
			String exceltestcaseName = ExcelUtils.getCellDataInt(iTestCaseRow,
					ConstantLoginAtCheckout_N24.Col_TestCaseName);
			String actionFlag = ExcelUtils.getCellDataInt(iTestCaseRow, ConstantLoginAtCheckout_N24.Col_ActionFlag);
			if (!(exceltestcaseName.toLowerCase().contains(strTestCaseName.toLowerCase()))) {
				break;
			}

			Reporter.log("Check validation for '" + actionFlag + "'");
			switch (actionFlag) {
			case "ATLEASTONEUPPERCASE":
				Reporter.log(" ");
				strInputString = CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 6)).toUpperCase();
				OrderConformationPage.enter_guestuserPassword(strInputString);
				OrderConformationPage.enter_guestuserReEnterPassword(strInputString);
				strActiveValidationMsg = OrderConformationPage.get_ActiveValidationMsg(1).getText();
				Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);
				strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				boolean isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
				objSA.assertTrue(isActivationMsgPresent,
						"Enter --> " + strInputString + "In 'new password' field --> pwd contains at least one "
								+ actionFlag.toLowerCase() + " must be tick");
				String strPwdNotMeetReqMsg = OrderConformationPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				boolean isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "ATLEASTONELOWERCASE":
				Reporter.log(" ");
				strInputString = CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 6)).toLowerCase();
				OrderConformationPage.enter_guestuserPassword(strInputString);
				OrderConformationPage.enter_guestuserReEnterPassword(strInputString);
				strActiveValidationMsg = OrderConformationPage.get_ActiveValidationMsg(1).getText();
				Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);
				strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
				objSA.assertTrue(isActivationMsgPresent,
						"Enter --> " + strInputString + "In 'new password' field --> pwd contains at least one "
								+ actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = OrderConformationPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "ATLEASTONENUMBER":
				Reporter.log(" ");
				strInputString = CommonMethods.getPlaneRandomNumber(CommonMethods.getRandomInt(2, 6));
				OrderConformationPage.enter_guestuserPassword(strInputString);
				OrderConformationPage.enter_guestuserReEnterPassword(strInputString);
				strActiveValidationMsg = OrderConformationPage.get_ActiveValidationMsg(1).getText();
				Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);
				strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
				objSA.assertTrue(isActivationMsgPresent,
						"Enter --> " + strInputString + "In 'new password' field --> pwd contains at least one "
								+ actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = OrderConformationPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "ATLEASTONESPECIALCHARACTER":
				// strInputString =
				Reporter.log(" ");

				OrderConformationPage.enter_guestuserPassword("@$%@$@&*");
				OrderConformationPage.enter_guestuserReEnterPassword("@$%@$@&*");
				strActiveValidationMsg = OrderConformationPage.get_ActiveValidationMsg(1).getText();
				Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);
				strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
				objSA.assertTrue(isActivationMsgPresent,
						"Enter --> " + strInputString + "In 'new password' field --> pwd contains at least one "
								+ actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = OrderConformationPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "ATLEAST8CHARACTERS":
				activeValidationlist.clear();
				activeValidationMsgStatus.clear();
				activeValidationCount = 0;
				int charecterCount = CommonMethods.getNumericValue(String.valueOf(CommonMethods.getRandomInt(1, 7)));
				Reporter.log(" ");
				Reporter.log(
						"<-- Enter characters less than 8 verify 'Atlest 8 charaters' validation message tick activated or not -->");

				strInputString = CommonMethods.getPlaneRandomString(charecterCount);
				OrderConformationPage.enter_guestuserPassword(strInputString);
				OrderConformationPage.enter_guestuserReEnterPassword(strInputString);
				activeValidationlist = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.ActiveValidationMsg")));
				activeValidationCount = activeValidationlist.size();
				for (int i = 1; i <= activeValidationCount; i++) {

					strActiveValidationMsg = OrderConformationPage.get_ActiveValidationMsg(i).getText();
					Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);

					strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
					isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
					activeValidationMsgStatus.add(isActivationMsgPresent);
				}

				objSA.assertFalse(activeValidationMsgStatus.contains(true), "Enter --> " + strInputString
						+ "In 'new password' field --> pwd contains " + actionFlag.toLowerCase() + " must not be tick");
				Reporter.log(" ");
				activeValidationlist.clear();
				activeValidationMsgStatus.clear();
				Reporter.log(
						"<--- Enter characters grater than 8 verify 'Atlest 8 charaters' validation message tick activated or not -->");
				charecterCount = CommonMethods.getNumericValue(actionFlag);
				strInputString = CommonMethods.getPlaneRandomString(charecterCount);
				OrderConformationPage.enter_guestuserPassword(strInputString);
				OrderConformationPage.enter_guestuserReEnterPassword(strInputString);
				activeValidationlist = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.ActiveValidationMsg")));
				activeValidationCount = activeValidationlist.size();
				for (int i = 1; i <= activeValidationCount; i++) {

					strActiveValidationMsg = OrderConformationPage.get_ActiveValidationMsg(i).getText();
					Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);

					strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
					isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
					activeValidationMsgStatus.add(isActivationMsgPresent);
				}

				objSA.assertTrue(activeValidationMsgStatus.contains(true), "Enter --> " + strInputString
						+ "In 'new password' field --> pwd contains " + actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = OrderConformationPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;
			case "NOTEXCEED20CHARACTERS":
				// charecterCount =
				// CommonMethods.getNumericValue(String.valueOf(CommonMethods.getRandomInt(21,
				// 23)));
				// Reporter.log(" ");
				// Reporter.log(
				// "<-- Enter characters grater than 20 verify 'should not
				// exceed 20 characters' validation msg tick activated or
				// not -->");
				//
				// strInputString =
				// CommonMethods.getPlaneRandomString(charecterCount);
				// LoginGecWebPage.enter_NewPassword(strInputString);
				// LoginGecWebPage.enter_ReEnterNewPassword(strInputString);
				// activeValidationlist =
				// CommonMethods.getAllElements(driver,
				// By.xpath(PropertyLoader
				// .getInstance().getProperty("ForgotPassword.ResetPassword.ActiveValidationMsg")));
				// activeValidationCount = activeValidationlist.size();
				// for (int i = 1; i <= activeValidationCount; i++) {
				//
				// strActiveValidationMsg =
				// ForgetYourPasswordPage.get_ActiveValidationMsg(i).getText();
				// Reporter.log("Validation message tick at web ---> " +
				// strActiveValidationMsg);
				//
				// strActiveValidationMsg =
				// CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
				// isActivationMsgPresent =
				// strActiveValidationMsg.contains(actionFlag.toLowerCase());
				// activeValidationMsgStatus.add(isActivationMsgPresent);
				// }
				//
				// objSA.assertFalse(activeValidationMsgStatus.contains(true),
				// "Enter --> " + strInputString + "In 'new password' field
				// --> pwd contains "
				// + actionFlag.toLowerCase() + " must not be tick");

				Reporter.log(" ");

				Reporter.log(
						"<--- Enter characters less than 20 verify 'should not exceed 20 characters' validation message tick activated or not -->");
				charecterCount = CommonMethods.getNumericValue(actionFlag);
				strInputString = CommonMethods.getPlaneRandomString(charecterCount);
				OrderConformationPage.enter_guestuserPassword(strInputString);
				OrderConformationPage.enter_guestuserReEnterPassword(strInputString);
				activeValidationlist = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.ActiveValidationMsg")));
				activeValidationCount = activeValidationlist.size();
				for (int i = 1; i <= activeValidationCount; i++) {

					strActiveValidationMsg = OrderConformationPage.get_ActiveValidationMsg(i).getText();
					Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);

					strActiveValidationMsg = CommonMethods.getStringTrimmingSpaces(strActiveValidationMsg);
					isActivationMsgPresent = strActiveValidationMsg.contains(actionFlag.toLowerCase());
					activeValidationMsgStatus.add(isActivationMsgPresent);
				}

				objSA.assertTrue(activeValidationMsgStatus.contains(true), "Enter --> " + strInputString
						+ "In 'new password' field --> pwd contains " + actionFlag.toLowerCase() + " must be tick");
				strPwdNotMeetReqMsg = OrderConformationPage.get_PasswordNotMeetReqMsg().getText();
				Reporter.log("Password validation messsage at Web-> " + strPwdNotMeetReqMsg);
				isPasswordNotMeetReqMsgPresent = strPwdNotMeetReqMsg.contains(PropertyLoader.getInstance()
						.getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsgText"));
				objSA.assertTrue(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> Password not meet requirement validation message present");
				Reporter.log(" ");
				break;

			case "VALIDCOMBINATION":
				Reporter.log(" ");
				activeValidationlist.clear();
				activeValidationMsgStatus.clear();
				activeValidationCount = 0;
				Reporter.log(
						"<-- Enter password as per requirement verify all validation messages are tick or not -->");

				strInputString = CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 5)).toUpperCase()
						+ CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 4)).toLowerCase() + "@"
						+ String.valueOf(CommonMethods.getPlaneRandomNumber(CommonMethods.getRandomInt(2, 6))
								+ CommonMethods.getPlaneRandomString(CommonMethods.getRandomInt(3, 6)));
				OrderConformationPage.enter_guestuserPassword(strInputString);
				OrderConformationPage.enter_guestuserReEnterPassword(strInputString);
				activeValidationlist = CommonMethods.getAllElements(getInstance().getDriver(), By.xpath(
						PropertyLoader.getInstance().getProperty("GuestUser.CreatePassword.ActiveValidationMsg")));
				activeValidationCount = activeValidationlist.size();
				for (int i = 1; i <= activeValidationCount; i++) {

					strActiveValidationMsg = OrderConformationPage.get_ActiveValidationMsg(i).getText();
					Reporter.log("Validation message tick at web ---> " + strActiveValidationMsg);

				}
				objSA.assertTrue(activeValidationCount == 6,
						"Password enter as per requirement and all required validation are tick");
				isPasswordNotMeetReqMsgPresent = CommonMethods.waitTillElementIsVisible(getInstance().getDriver(),
						"xpath==" + PropertyLoader.getInstance()
								.getProperty("GuestUser.CreatePassword.PasswordNotMeetRequirementValidationMsg"),
						10);

				objSA.assertFalse(isPasswordNotMeetReqMsgPresent, "Enter --> " + strInputString
						+ "In 'new password' field --> 'Password not meet requirement' validation message present");

				Reporter.log(" ");

				break;
			}
			iTestCaseRow--;
		}
		return strInputString;
	}
}

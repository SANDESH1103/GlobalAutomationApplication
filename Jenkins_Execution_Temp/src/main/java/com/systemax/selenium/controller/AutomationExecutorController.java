package com.systemax.selenium.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;



import jakarta.servlet.http.HttpServletResponse;
//import javax.xml.parsers.ParserConfigurationException;

//import jdk.internal.org.xml.sax.SAXException;

import org.apache.commons.io.FileUtils;
//import org.apache.logging.log4j.core.util.FileUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;
import org.testng.TestNG;
import org.testng.xml.XmlClass;
import org.testng.xml.XmlInclude;
import org.testng.xml.XmlSuite;
import org.testng.xml.XmlTest;


import com.systemax.selenium.action.GlobalVariables;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.service.TestNGService;
import com.systemax.selenium.utility.SessionUtils;

@Controller
public class AutomationExecutorController {

	@Value("${testng.config.path}")
	private String testngConfigPath;

	@Autowired
	private TestNGService testNGService;

	@Controller
	public class TestController {

		@RequestMapping(value = "/testClasses", method = RequestMethod.GET)
		public ModelAndView getTestClasses() throws  ClassNotFoundException,
				InstantiationException, IllegalAccessException, IOException {
			List<String> testClasses = testNGService.getTestNames();

			ModelAndView model = new ModelAndView("testClasses");
			model.addObject("testClasses", testClasses);
			return model;
		}

		@RequestMapping(value = "/testMethods", method = RequestMethod.POST)
		public ModelAndView getTestMethods(@RequestParam("testClass") String testClass)
			 {
			System.out.println("testClass => " + testClass);
			List<String> testMethods = testNGService.getClassesForTest(testClass);

			ModelAndView model = new ModelAndView("testMethods");

			String[] testMethodsTemp = new String[testMethods.size()];
			for (int i = 0; i < testMethods.size(); i++) {
				String methodName = testMethods.get(i);
				int dotIndex = methodName.lastIndexOf(".");
				if (dotIndex != -1 && dotIndex < methodName.length() - 1) {
					testMethodsTemp[i] = methodName.substring(dotIndex + 1);
				} else {
					testMethodsTemp[i] = methodName;
				}
			}

			model.addObject("testClass", testClass);
			model.addObject("testMethods", testMethods);
			model.addObject("loading", false);

			model.addObject("testMethods", testMethodsTemp);

			return model;
		}

		// @SuppressWarnings({ "deprecation", "unused" })
		@RequestMapping(value = "/executeTest")
		public ModelAndView executeTest(@RequestParam("testClass") String testClassp,
				@RequestParam("testMethod") String[] testMethods) throws ClassNotFoundException {

			String strTestcaseRelativePath = "com.systemax.selenium.testcases.";
			System.out.println("testClassp => " + testClassp);
			System.out.println("testMethods => " + testMethods);

			ModelAndView model = new ModelAndView("testResult");
			model.addObject("testClassp", testClassp);
			model.addObject("testMethods", testMethods);

			// Deleting Folder
			String folderName = "SCREENSHOTS";
			String ScreenShotsFolderPath = GlobalVariables.projectFolderPath + File.separator + folderName;

			deleteFolderPath(ScreenShotsFolderPath);

			WebDriver driver;
			System.setProperty("webdriver.chrome.driver", "c:\\SeleniumWebDrivers\\".concat("chromedriver.exe"));

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--incognito");

			// DesiredCapabilities desiredCapabilities = DesiredCapabilities.chrome();
			// desiredCapabilities.setCapability(ChromeOptions.CAPABILITY, options);

			// options.setCapability(ChromeOptions.CAPABILITY, options);

			TestListenerAdapter listener = new TestListenerAdapter();
			TestNG testNG = new TestNG();

			////////////////////

			// String[] testMethods = testMethod;

			Class<?>[] testClasses = new Class<?>[testMethods.length];

			for (int i = 0; i < testMethods.length; i++) {
				if (!testMethods[i].toString().contains(strTestcaseRelativePath)) {
					testClasses[i] = Class.forName(strTestcaseRelativePath + testMethods[i]);
				} else {
					testClasses[i] = Class.forName(testMethods[i]);
				}
			}

			// com.systemax.selenium.testcases

			testNG.setTestClasses(testClasses);
			// testNG.setTestClasses(new Class[] { Class.forName(testMethod) });

			///////////////

			testNG.addListener(listener);
			testNG.run();

			List<ITestResult> results = listener.getPassedTests();
			results.addAll(listener.getFailedTests());
			results.addAll(listener.getSkippedTests());

			// Convert the results to a string
			String executionDetails = convertResultsToString(results);

			// Add the execution details to the model
			model.addObject("executionDetails", executionDetails);

			model.addObject("loading", true);
			model.addObject("CustomizedExecution", false);

			if (!executionDetails.toLowerCase().contains("failed")) {
				model.addObject("success", true);
			} else {
				model.addObject("success", true);
			}

			return model;
		}

		@SuppressWarnings("deprecation")
		@RequestMapping(value = "/executeTest123")
		public ModelAndView executeTest123(@RequestParam("testClass") String testClassp,
				@RequestParam("testMethod") String[] testMethods) throws ClassNotFoundException {

			String strTestcaseRelativePath = "com.systemax.selenium.testcases.";
			System.out.println("testClassp => " + testClassp);
			System.out.println("testMethods => " + testMethods);

			ModelAndView model = new ModelAndView("testResult");
			model.addObject("testClassp", testClassp);
			model.addObject("testMethods", testMethods);

			// Deleting Folder
			String folderName = "SCREENSHOTS";
			String ScreenShotsFolderPath = GlobalVariables.projectFolderPath + File.separator + folderName;

			deleteFolderPath(ScreenShotsFolderPath);

			WebDriver driver;
			System.setProperty("webdriver.chrome.driver", "c:\\SeleniumWebDrivers\\".concat("chromedriver.exe"));

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--incognito");
			// DesiredCapabilities desiredCapabilities = DesiredCapabilities.chrome();
			// desiredCapabilities.setCapability(ChromeOptions.CAPABILITY, options);

			// options.setCapability(ChromeOptions.CAPABILITY, options);

			////////////////// new Multiple instance Start
			// TestListenerAdapter listener = new TestListenerAdapter();
			// TestNG testNG = new TestNG();
			//
			// // Set parallel execution mode and thread count
			// testNG.setParallel("methods");
			// testNG.setThreadCount(5);
			//
			// // Set test classes to be executed in parallel
			// String[] testMethods = testMethod;
			// Class<?>[] testClasses = new Class<?>[testMethods.length];
			// for (int i = 0; i < testMethods.length; i++) {
			// testClasses[i] = Class.forName(testMethods[i]);
			// }
			// testNG.setTestClasses(testClasses);
			//
			// testNG.addListener(listener);
			// testNG.run();
			////////////////// new Multiple instance Start

			TestListenerAdapter listener = new TestListenerAdapter();
			TestNG testNG = new TestNG();

			testNG.setParallel("methods");
			testNG.setThreadCount(5);

			////////////////////

			// String[] testMethods = testMethod;

			Class<?>[] testClasses = new Class<?>[testMethods.length];

			for (int i = 0; i < testMethods.length; i++) {
				if (!testMethods[i].toString().contains(strTestcaseRelativePath)) {
					testClasses[i] = Class.forName(strTestcaseRelativePath + testMethods[i]);
				} else {
					testClasses[i] = Class.forName(testMethods[i]);
				}
			}

			// com.systemax.selenium.testcases

			testNG.setTestClasses(testClasses);
			// testNG.setTestClasses(new Class[] { Class.forName(testMethod) });

			///////////////

			testNG.addListener(listener);
			testNG.run();

			List<ITestResult> results = listener.getPassedTests();
			results.addAll(listener.getFailedTests());
			results.addAll(listener.getSkippedTests());

			// Convert the results to a string
			String executionDetails = convertResultsToString(results);

			// Add the execution details to the model
			model.addObject("executionDetails", executionDetails);

			model.addObject("loading", true);

			if (!executionDetails.toLowerCase().contains("failed")) {
				model.addObject("success", true);
			} else {
				model.addObject("success", true);
			}

			return model;
		}

		@RestController
		public class FolderPathController {
			@GetMapping("/checkFolderPath")
			public ResponseEntity<Void> checkFolderPath() {
//				String folderPath = "/path/to/folder";
//				// Replace with the actual folder path to check
//				folderPath = GlobalVariables.projectFolderPath + "\\SCREENSHOTS\\" + ConstantMain.TimeStamp_MMYYYY
//						+ "\\" + ConstantMain.TimeStamp_MMDDYYYY + "\\" + ConstantMain.TimeStamp_MMDDYYYY
//						+ "-LOCALEXECUTION";
				//String folderPath =ConstantMain.TimeStamp_ScreenShots;
				String folderPath =(String) SessionUtils.getSessionAttribute("ScreenshotPath");
				File folder = new File(folderPath);
				if (folder.exists() && folder.isDirectory()) {
					return ResponseEntity.ok().build();
					// Return 200 if the folder path exists
				} else {
					return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
					// Return 404 if the folder path does not exist
				}
			}

		}

		@GetMapping("/downloadReportScreenShotsFolder")
		public String downloadReportScreenShotsFolders(HttpServletResponse response) throws IOException, InterruptedException {

			// Replace Folder containing JPEG files to be downloaded
			// String folderPath = GlobalVariables.projectFolderPath
			// + "//SCREENSHOTS//062023//06082023//06082023-LOCALEXECUTION";
			Thread.sleep(3000);
			ModelAndView model = new ModelAndView("testResult");
			System.out.println(" ConstantMain.TimeStamp_ScreenShots => " + ConstantMain.TimeStamp_ScreenShots);

			//String folderPath =ConstantMain.TimeStamp_ScreenShots;
			String folderPath ="";

//			folderPath = GlobalVariables.projectFolderPath + "\\SCREENSHOTS\\" + ConstantMain.TimeStamp_MMYYYY + "\\"
//					+ ConstantMain.TimeStamp_MMDDYYYY + "\\" + ConstantMain.TimeStamp_MMDDYYYY + "-LOCALEXECUTION";
			folderPath =(String) SessionUtils.getSessionAttribute("ScreenshotPath");
		
					//folderPath.lastIndexOf("\")
           System.out.println("folderPath ---> "+folderPath);
			// Name for the downloaded zip file

			// Iterate through the files in the folder and add them to the zip
			// file
			File folder = new File(folderPath);
		

			if (!folder.exists() || !folder.isDirectory()) {
				// Set the error message in the model attribute
				model.addObject("errorMessage", true);

				// Return the JSP page to display the error message
				return "redirect:/testResult";
			} else {

				String zipFileName = "Downloaded_Report_folder_" + CommonMethods.getCurrentDateTimeMMDDHHMMSS()
						+ ".zip";

				// Create a temporary zip file
				Path tempFile = Files.createTempFile(zipFileName, ".tmp");
				ZipOutputStream zipOut = new ZipOutputStream(Files.newOutputStream(tempFile));

				for (File file : folder.listFiles()) {
					if (file.getName().endsWith(".jpg") || file.getName().endsWith(".jpeg")) {
						ZipEntry zipEntry = new ZipEntry(file.getName());
						zipOut.putNextEntry(zipEntry);

						FileInputStream fileIn = new FileInputStream(file);
						byte[] buffer = new byte[1024];
						int bytesRead;
						while ((bytesRead = fileIn.read(buffer)) > 0) {
							zipOut.write(buffer, 0, bytesRead);
						}

						fileIn.close();
						zipOut.closeEntry();
					}
				}

				zipOut.close();

				// Set the response headers for file download
				response.setContentType("application/zip");
				response.setHeader("Content-Disposition", "attachment; filename=\"" + zipFileName + "\"");

				// Write the zip file to the response output stream
				OutputStream outputStream = response.getOutputStream();
				Files.copy(tempFile, outputStream);
				outputStream.close();

				// Delete the temporary zip file
				Files.delete(tempFile);

			}
			return "testResult";
		}

		public void deleteFolderPath(String srtPath) {
			// Create a File object with the folder path
			File folder = new File(srtPath);

			try {
				// Check if the folder exists and is a directory
				if (folder.exists() && folder.isDirectory()) {
					// Delete the folder using Apache Commons IO
					FileUtils.deleteDirectory(folder);
					System.out.println("Folder '" + folder + "' deleted successfully.");
				} else {
					System.out.println("Folder '" + folder + "' does not exist.");
				}
			} catch (IOException e) {
				System.out.println("An error occurred while deleting the folder: " + e.getMessage());
			}
		}

		@GetMapping("/downloadReportScreenShotsFoldersdfsdf")
		public ModelAndView downloadReportScreenShotsFoldersdfsd(jakarta.servlet.http.HttpServletResponse response,
				RedirectAttributes redirectAttributes) throws IOException {

			// Replace Folder containing JPEG files to be downloaded
			// String folderPath = GlobalVariables.projectFolderPath
			// + "//SCREENSHOTS//062023//06082023//06082023-LOCALEXECUTION";

			ModelAndView model = new ModelAndView("testResult");
			System.out.println("Parag ConstantMain.TimeStamp_ScreenShots => " + ConstantMain.TimeStamp_ScreenShots);

			String folderPath = ConstantMain.TimeStamp_ScreenShots;

			folderPath = GlobalVariables.projectFolderPath + "\\SCREENSHOTS\\" + ConstantMain.TimeStamp_MMYYYY + "\\"
					+ ConstantMain.TimeStamp_MMDDYYYY + "\\" + ConstantMain.TimeStamp_MMDDYYYY + "-LOCALEXECUTION"
					+ "\\";

			// Name for the downloaded zip file
			String zipFileName = "Downloaded_Report_folder_" + CommonMethods.getCurrentDateTimeMMDDHHMMSS() + ".zip";

			// Check if the folder path exists
			File folder = new File(folderPath);
			if (!folder.exists() || !folder.isDirectory()) {
				model.addObject("errorMessage", "Folder does not exist or is not a directory.");
				return model;

			} else {
				Path tempFile = Files.createTempFile(zipFileName, ".tmp");
				ZipOutputStream zipOut = new ZipOutputStream(Files.newOutputStream(tempFile));

				for (File file : folder.listFiles()) {
					if (file.getName().endsWith(".jpg") || file.getName().endsWith(".jpeg")) {
						ZipEntry zipEntry = new ZipEntry(file.getName());
						zipOut.putNextEntry(zipEntry);

						FileInputStream fileIn = new FileInputStream(file);
						byte[] buffer = new byte[1024];
						int bytesRead;
						while ((bytesRead = fileIn.read(buffer)) > 0) {
							zipOut.write(buffer, 0, bytesRead);
						}

						fileIn.close();
						zipOut.closeEntry();
					}
				}

				zipOut.close();

				// Set the response headers for file download
				response.setContentType("application/zip");
				response.setHeader("Content-Disposition", "attachment; filename=\"" + zipFileName + "\"");

				// Write the zip file to the response output stream
				OutputStream outputStream = response.getOutputStream();
				Files.copy(tempFile, outputStream);
				outputStream.close();

				// Delete the temporary zip file
				Files.delete(tempFile);
			}
			// return "testResult";
			return model;
		}

		private String convertResultsToString(List<ITestResult> results) {
			// Convert the results to a string
			StringBuilder sb = new StringBuilder();

			for (ITestResult result : results) {
				sb.append(" ").append(result.getName()).append(":::::").append("|>> <B>  Result:==> ")
						.append(result.isSuccess() ? "PASSED" : "FAILED").append("<B> <br>");
				if (!result.isSuccess()) {
					sb.append("<p>Failure message: ").append(result.getThrowable().getMessage()).append("</p>");
				}
			}
			return sb.toString();
		}

		@RequestMapping(value = "/executeTestMethod", method = RequestMethod.GET)
		public @ResponseBody String executeTestMethod(@RequestParam("testMethod") String testMethod) {

			TestListenerAdapter tla = new TestListenerAdapter();
			TestNG testNG = new TestNG();
			XmlSuite suite = new XmlSuite();
			suite.setName("TempSuite");
			XmlTest test = new XmlTest(suite);
			test.setName("TempTest");
			List<XmlClass> classes = new ArrayList<>();
			XmlClass testClass = new XmlClass("com.example.TestClass");
			classes.add(testClass);
			List<XmlInclude> methodsToRun = new ArrayList<>();
			methodsToRun.add(new XmlInclude(testMethod));
			testClass.setIncludedMethods(methodsToRun);
			test.setXmlClasses(classes);
			testNG.setXmlSuites(Collections.singletonList(suite));
			testNG.addListener(tla);
			testNG.run();
			return tla.getFailedTests().toString();
		}

		@RequestMapping(value = "/listBoxChangeModel", method = RequestMethod.GET)
		public ModelAndView home2() throws  ClassNotFoundException,
				InstantiationException, IllegalAccessException, IOException {

			List<String> testClasses = testNGService.getTestNames();

			ModelAndView model = new ModelAndView("testcaesWithListBoxChanges");
			model.addObject("testClasses", testClasses);
			model.addObject("selectedOption", "");

			model.addObject("showButton", false);
			model.addObject("loading", false);

			model.addObject("ShowTestMethods", false);
			model.addObject("selectedItems", false);

			return model;
		}

		@SuppressWarnings("null")
		@PostMapping("/updateTestCasesWithClassChange")
		public ModelAndView updateTestCasesWithClassChange(@RequestParam("list1Selection") String list1Selection,
				Model model) throws  ClassNotFoundException,
				InstantiationException, IllegalAccessException, IOException {
			// Retrieve the corresponding list2 based on list1 selection
			// List<String> updatedList2 = getList2ForList1Selection("Option1");

			// @RequestParam("selectedEnv") String selectedEnv,
			// System.out.println("selectedEnv " + selectedEnv);

			ModelAndView model1 = new ModelAndView("testcaesWithListBoxChanges");
			List<String> testClasses = testNGService.getTestNames();
			List<String> testMethods = testNGService.getClassesForTest(list1Selection);

			model1.addObject("list1Selection", list1Selection);
			model1.addObject("testClasses", testClasses);
			model1.addObject("selectedOption", list1Selection);

			// com.systemax.selenium.testcases

			// String[] testMethodsTemp = null;
			// for (int i = 0; i < testMethods.size(); i++) {
			// testMethodsTemp[i] = testMethods.get(i);
			// }

			String[] testMethodsTemp = new String[testMethods.size()];
			for (int i = 0; i < testMethods.size(); i++) {
				String methodName = testMethods.get(i);
				int dotIndex = methodName.lastIndexOf(".");
				if (dotIndex != -1 && dotIndex < methodName.length() - 1) {
					testMethodsTemp[i] = methodName.substring(dotIndex + 1);
				} else {
					testMethodsTemp[i] = methodName;
				}
			}

			model1.addObject("testMethods", testMethods);

			model1.addObject("testMethods", testMethodsTemp);

			// model1.addObject("list1", list1);

			model1.addObject("loading", false);
			model1.addObject("ShowTestMethods", true);

			model1.addObject("selectedItems", testMethods);

			// model1.addObject("loading", false);

			return model1;
		}

	}
}

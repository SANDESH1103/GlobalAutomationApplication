package com.systemax.selenium.controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import jakarta.servlet.http.HttpServletResponse;


import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import com.systemax.selenium.action.GlobalVariables;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;
import com.systemax.selenium.utility.SessionUtils;

@Controller
public class AutomationExecutorFileUploadAndDownloadController {

	// private static final String FILE_PATH_DOWNLOAD =
	// "C://A__Download//MSWEBTestData.xlsm";
	// private static final String FILE_PATH_UPLOAD =
	// "C://A__Uploads//MSWEBTestData.xlsm";
	private static final String FILE_PATH_DOWNLOAD_UAT = GlobalVariables.projectFolderPath
			+ "//src//test//resources//MSWEBTestData.xlsm";
	private static final String FILE_PATH_DOWNLOAD_QA = GlobalVariables.projectFolderPath
			+ "//src//test//resources//MSWEBTestData_QA.xlsm";

	// private static final String FILE_PATH_UPLOAD =
	// GlobalVariables.projectFolderPath
	// + "//src//test//resources//Temp//MSWEBTestData.xlsm";

	private static final String FILE_PATH_UPLOAD = GlobalVariables.projectFolderPath
			+ "//src//test//resources//MSWEBTestData.xlsm";
	private static final String FILE_PATH_UPLOAD_UAT = GlobalVariables.projectFolderPath
			+ "//src//test//resources//MSWEBTestData.xlsm";
	private static final String FILE_PATH_UPLOAD_QA = GlobalVariables.projectFolderPath
			+ "//src//test//resources//MSWEBTestData_QA.xlsm";

	@RequestMapping(value = "/ExcelUploadDownload", method = RequestMethod.GET)
	public ModelAndView homexyz() throws ClassNotFoundException,
			InstantiationException, IllegalAccessException, IOException {

		// RedirectAttributes redirectAttributes
		// redirectAttributes.addFlashAttribute("success", false);

		ModelAndView model = new ModelAndView("automationExecutorUploadDownload");

		// model.addAttribute("success", false);

		model.addObject("successUpload", false);

		// return "automationExecutorUploadDownload";

		return model;

		// return "redirect:/ExcelUploadDownload";
	}

	@GetMapping("/downloadInputExcelFile_UAT")
	public ResponseEntity<InputStreamResource> downloadInputExcelFile_UAT(HttpServletResponse response)
			throws IOException {

		String strSourceFilePath = GlobalVariables.projectFolderPath + "//src//test//resources//MSWEBTestData.xlsm";
		System.out.println("strSourceFilePath=> " + strSourceFilePath);

		File file = new File(FILE_PATH_DOWNLOAD_UAT);
		InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
				.contentType(MediaType.APPLICATION_OCTET_STREAM).contentLength(file.length()).body(resource);
	}

	@GetMapping("/downloadInputExcelFile_QA")
	public ResponseEntity<InputStreamResource> downloadInputExcelFile_QA(HttpServletResponse response)
			throws IOException {

		String strSourceFilePath = GlobalVariables.projectFolderPath + "//src//test//resources//MSWEBTestData_QA.xlsm";
		System.out.println("strSourceFilePath=> " + strSourceFilePath);

		File file = new File(FILE_PATH_DOWNLOAD_QA);
		InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + file.getName() + "\"")
				.contentType(MediaType.APPLICATION_OCTET_STREAM).contentLength(file.length()).body(resource);
	}

	@GetMapping("/downloadHTMLReportFile")
	public void downloadHTMLFile(HttpServletResponse response) throws IOException, InterruptedException {

		// String strProjectFolderPath = GlobalVariables.projectFolderPath;

		//String filePath = GlobalVariables.projectFolderPath + "//test-output//emailable-report.html";
		
		//String filePath = SessionUtils.changeReportPath();
		
		String filePath=(String)SessionUtils.getSessionAttribute("ReportsPath")+File.separator+"emailable-report.html";
		// Replace

		// Set the content type and attachment header
		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment; filename=emailable-report.html");

		// Read the file and write it to the response output stream
		try (InputStream inputStream = new BufferedInputStream(new FileInputStream(filePath))) {
			int readBytes;
			byte[] buffer = new byte[4096];
			while ((readBytes = inputStream.read(buffer)) != -1) {
				response.getOutputStream().write(buffer, 0, readBytes);
			}
		}
	}

	@GetMapping("/downloadReportScreenShotsFolder123asdas")
	public String downloadReportScreenShotsFolder123asd(HttpServletResponse response, Model model) throws IOException {

		// Replace Folder containing JPEG files to be downloaded
		// String folderPath = GlobalVariables.projectFolderPath
		// + "//SCREENSHOTS//062023//06082023//06082023-LOCALEXECUTION";

		// ModelAndView model = new ModelAndView("testResult");
		System.out.println(" ConstantMain.TimeStamp_ScreenShots => " + ConstantMain.TimeStamp_ScreenShots);

		String folderPath = ConstantMain.TimeStamp_ScreenShots;

		// Name for the downloaded zip file
		String zipFileName = "Downloaded_Report_folder_" + CommonMethods.getCurrentDateTimeMMDDHHMMSS() + ".zip";

		// Create a temporary zip file
		Path tempFile = Files.createTempFile(zipFileName, ".tmp");
		ZipOutputStream zipOut = new ZipOutputStream(Files.newOutputStream(tempFile));

		// Iterate through the files in the folder and add them to the zip file
		File folder = new File(folderPath);

		if (!folder.exists() || !folder.isDirectory()) {
			// Set the error message in the model attribute
			model.addAttribute("errorMessage", "Folder does not exist or is not a directory.");

			// Return the JSP page to display the error message
			return "redirect:/testResult";
		} else {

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

	@PostMapping("/upload")
	public ModelAndView uploadExcelFile(@RequestParam("file") MultipartFile file, RedirectAttributes redirectAttributes)
			throws IOException {

		ModelAndView model = new ModelAndView("automationExecutorUploadDownload");
		File newFile;

		if (!file.isEmpty()) {
			String strUploadedFileName = file.getOriginalFilename();

			System.out.println("strUploadedFileName=>" + strUploadedFileName);

			byte[] bytes = file.getBytes();

			if (strUploadedFileName.contains("QA")) {
				newFile = new File(FILE_PATH_UPLOAD_QA);
			} else if (strUploadedFileName.contains("UAT")) {
				newFile = new File(FILE_PATH_UPLOAD);
			} else {
				newFile = new File(FILE_PATH_UPLOAD);
			}

			// File newFile = new File(FILE_PATH_UPLOAD);

			BufferedOutputStream outputStream = new BufferedOutputStream(new FileOutputStream(newFile));
			FileCopyUtils.copy(bytes, outputStream);
			outputStream.close();
			redirectAttributes.addFlashAttribute("success", true);
			model.addObject("successUpload", true);
			model.addObject("successUploadMsg", true);
		}
		// return "automationExecutorUploadDownload";
		return model;
	}

	@GetMapping("/openHTMLReportFileInTab")
	public void openHtmlInTab(HttpServletResponse response) throws IOException, InterruptedException {

		//String filePath = GlobalVariables.projectFolderPath + "//test-output//emailable-report.html";
		//String filePath = SessionUtils.changeReportPath();
		String filePath=(String)SessionUtils.getSessionAttribute("ReportsPath")+File.separator+"emailable-report.html";
	

		// Set the content type header
		response.setContentType("text/html");

		// Read the HTML file and write it to the response output stream
		try (InputStream inputStream = new BufferedInputStream(new FileInputStream(filePath))) {
			int readBytes;
			byte[] buffer = new byte[4096];
			while ((readBytes = inputStream.read(buffer)) != -1) {
				response.getOutputStream().write(buffer, 0, readBytes);
			}
		}
	}
}

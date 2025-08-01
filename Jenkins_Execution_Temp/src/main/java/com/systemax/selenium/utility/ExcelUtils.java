package com.systemax.selenium.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.Reporter;
import com.systemax.selenium.action.GlobalVariables;
import com.systemax.selenium.constants.ConstantChangePassword;
import com.systemax.selenium.constants.ConstantMain;
import com.systemax.selenium.page.CommonMethods;


// TODO: Auto-generated Javadoc
/**
 * The Class ExcelUtils.
 */
public class ExcelUtils {

	/** The Excel w sheet. */
	private static XSSFSheet ExcelWSheet;

	/** The Excel w book. */
	private static XSSFWorkbook ExcelWBook;

	/** The Cell. */
	public static XSSFCell Cell;
	public static XSSFCell Cell1;
	/** The Row. */
	private static XSSFRow Row;
	public static int rowCount;

	/**
	 * Sets the excel file.
	 *
	 * @param Path
	 *            the Path
	 * @param SheetName
	 *            the Sheet name
	 * @throws Throwable
	 *             the exception
	 */
	// public static void setExcelFile(String Path, String SheetName) throws
	// Throwable {
	// try {
	// // Open the Excel file
	// System.out.println("Path=> " + Path);
	//
	// if (GlobalVariables.environmentFromController != null
	// || GlobalVariables.urlEnvironmentFromController != null) {
	//
	// if (!Path.contains("ChangePasswordTC")) {
	//
	// if (ConstantMain.ENVIRONMENT.equalsIgnoreCase("UAT")
	// ||
	// GlobalVariables.urlEnvironmentFromController.toLowerCase().contains("uat"))
	// {
	// Path = PropertyLoader.getInstance().getProperty("FileName");
	// } else {
	// Path = PropertyLoader.getInstance().getProperty("FileName_QA");
	// }
	// } else {
	// Path = PropertyLoader.getInstance().getProperty("NewPasswordExcel");
	// }
	// }
	//
	// FileInputStream ExcelFile = new FileInputStream(Path);
	// // Access the required test data sheet
	// setExcelWBook(new XSSFWorkbook(ExcelFile));
	// setExcelWSheet(getExcelWBook().getSheet(SheetName));
	// Log.info("Excel sheet opened");
	// } catch (Throwable e) {
	// throw (e);
	// }
	// }

	// public static void setExcelFile(String Path, String SheetName) throws
	// Throwable {
	// try {
	// // Open the Excel file
	//
	// if (GlobalVariables.userName != null) {
	// Path = GlobalVariables.MainDataExcelPath;
	// } else {
	// Path = PropertyLoader.getInstance().getProperty("FileName");
	// }
	// System.out.println("Path=> " + Path);
	//
	// FileInputStream ExcelFile = new FileInputStream(Path);
	// // Access the required test data sheet
	// setExcelWBook(new XSSFWorkbook(ExcelFile));
	// setExcelWSheet(getExcelWBook().getSheet(SheetName));
	// Log.info("Excel sheet opened");
	// } catch (Throwable e) {
	// throw (e);
	// }
	// }

	public static void setExcelFile(String Path, String SheetName) throws Throwable {

		try {
			// Open the Excel file

			Object strExcelPath = SessionUtils.getSessionAttribute("ExcelPath");
			if (strExcelPath != null) {
				Path = (String) strExcelPath;
			} else {
				Path = PropertyLoader.getInstance().getProperty("FileName");
			}
			// if (GlobalVariables.userName != null) {
			// Path = GlobalVariables.MainDataExcelPath;
			// } else {
			// Path = PropertyLoader.getInstance().getProperty("FileName");
			// }
			System.out.println("Path=> " + Path);

			FileInputStream ExcelFile = new FileInputStream(Path);
			// Access the required test data sheet
			setExcelWBook(new XSSFWorkbook(ExcelFile));
			setExcelWSheet(getExcelWBook().getSheet(SheetName));
			Log.info("Excel sheet opened");
		} catch (Throwable e) {
			throw (e);
		}
	}

	/**
	 * Sets the excel file for ChangePasswordTCs.
	 *
	 * @param Path
	 *            the Path of ChangePasswordTCs
	 * @param SheetName
	 *            the Sheet name
	 * @throws Throwable
	 *             the exception
	 */
	public static void setExcelFileForChangePasswordTC(String Path, String SheetName) throws Throwable {
		try {
			// Open the Excel file
			System.out.println("Path=> " + Path);

			if (GlobalVariables.environmentFromController != null
					|| GlobalVariables.urlEnvironmentFromController != null) {

				if (!Path.contains("ChangePasswordTC")) {

					if (ConstantMain.ENVIRONMENT.equalsIgnoreCase("UAT")
							|| GlobalVariables.urlEnvironmentFromController.toLowerCase().contains("uat")) {
						Path = PropertyLoader.getInstance().getProperty("FileName");
					} else {
						Path = PropertyLoader.getInstance().getProperty("FileName_QA");
					}
				} else {
					Path = PropertyLoader.getInstance().getProperty("NewPasswordExcel");
				}
			}

			FileInputStream ExcelFile = new FileInputStream(Path);
			// Access the required test data sheet
			setExcelWBook(new XSSFWorkbook(ExcelFile));
			setExcelWSheet(getExcelWBook().getSheet(SheetName));
			Log.info("Excel sheet opened");
		} catch (Throwable e) {
			throw (e);
		}
	}

	// public static void setExcelFileForChangePasswordTC_New(String Path,
	// String SheetName) throws Throwable {
	// try {
	// // Open the Excel file
	// System.out.println("Path=> " + Path);
	//
	// if (GlobalVariables.userName != null) {
	//
	// if (GlobalVariables.userName.contains("Sandesh")) {
	// Path =
	// PropertyLoader.getInstance().getProperty("NewPasswordExcel_Sandesh");
	// }else if (GlobalVariables.userName.contains("Sayali")) {
	// Path =
	// PropertyLoader.getInstance().getProperty("NewPasswordExcel_Sayali");
	// }else if (GlobalVariables.userName.contains("Rohit")) {
	// Path =
	// PropertyLoader.getInstance().getProperty("NewPasswordExcel_Rohit");
	// } else if (GlobalVariables.userName.contains("Abhishek")) {
	// Path =
	// PropertyLoader.getInstance().getProperty("NewPasswordExcel_Abhishek");
	// } else if (GlobalVariables.userName.contains("BrijeshR")) {
	// Path =
	// PropertyLoader.getInstance().getProperty("NewPasswordExcel_BrijeshR");
	// } else if (GlobalVariables.userName.contains("BrijeshC")) {
	// Path =
	// PropertyLoader.getInstance().getProperty("NewPasswordExcel_BrijeshC");
	// } else if (GlobalVariables.userName.contains("Renju")) {
	// Path =
	// PropertyLoader.getInstance().getProperty("NewPasswordExcel_Renju");
	// } else if (GlobalVariables.userName.contains("Ulfat")) {
	// Path =
	// PropertyLoader.getInstance().getProperty("NewPasswordExcel_Ulfat");
	// } else if (GlobalVariables.userName.contains("Zeshan")) {
	// Path =
	// PropertyLoader.getInstance().getProperty("NewPasswordExcel_Zeshan");
	// }
	//
	// } else {
	// Path = PropertyLoader.getInstance().getProperty("NewPasswordExcel");
	// }
	//
	// FileInputStream ExcelFile = new FileInputStream(Path);
	// // Access the required test data sheet
	// setExcelWBook(new XSSFWorkbook(ExcelFile));
	// setExcelWSheet(getExcelWBook().getSheet(SheetName));
	// Log.info("Excel sheet opened");
	// } catch (Throwable e) {
	// throw (e);
	// }
	// }

	public static void setExcelFileForChangePasswordTC_New(String Path, String SheetName) throws Throwable {
		try {
			// Open the Excel file

			Object strExcelPath = SessionUtils.getSessionAttribute("ChgPwdExcelPath");
			if (strExcelPath != null) {
				Path = (String) strExcelPath;
			} else {
				Path = PropertyLoader.getInstance().getProperty("NewPasswordExcel_Sandesh");
			}

			System.out.println("Path=> " + Path);
			FileInputStream ExcelFile = new FileInputStream(Path);
			// Access the required test data sheet
			setExcelWBook(new XSSFWorkbook(ExcelFile));
			setExcelWSheet(getExcelWBook().getSheet(SheetName));
			Log.info("Excel sheet opened");
		} catch (Throwable e) {
			throw (e);
		}
	}

	// This method is to read the test data from the Excel cell, in this we are
	// passing parameters as Row num and Col num
	/**
	 * Gets the cell data.
	 *
	 * @param RowNum
	 *            the Row num
	 * @param ColNum
	 *            the Col num
	 * @return the cell data
	 * @throws Throwable
	 *             the exception
	 */
	public static String getCellData(int RowNum, int ColNum) throws Throwable {
		try {
			Cell = getExcelWSheet().getRow(RowNum).getCell(ColNum);
			String CellData = Cell.getStringCellValue();
			// Log.info("The data is there in the excel");
			// System.out.println("the Excel data is " + CellData);
			return CellData;
		} catch (Throwable e) {
			return "";
		}

	}

	public static String getCellDataInt(int RowNum, int ColNum) throws Throwable {
		// try {

		DataFormatter formatter = new DataFormatter();
		XSSFCell cell1 = getExcelWSheet().getRow(RowNum).getCell(ColNum);

		String CellData1 = formatter.formatCellValue(cell1);

		return CellData1;

		// } catch (Throwable e) {

		// }
	}

	/**
	 * Gets the cell data1.
	 *
	 * @param RowNum
	 *            the Row num
	 * @param ColNum
	 *            the Col num
	 * @return the cell data1
	 * @throws Throwable
	 *             the exception
	 */
	@SuppressWarnings("unused")
	public static long getCellDataLong(int RowNum, int ColNum) throws Throwable {

		DataFormatter formatter = new DataFormatter();
		XSSFCell cell1 = getExcelWSheet().getRow(RowNum).getCell(ColNum);

		long CellData1 = (long) Cell1.getNumericCellValue();

		return CellData1;

		/**
		 * Cell1 = ExcelWSheet.getRow(RowNum).getCell(ColNum); long CellData1 =
		 * (long) Cell1.getNumericCellValue();
		 * 
		 * Log.info("The data is there in the excel"); System.out.println("the
		 * Excel data is " + CellData1); return CellData1; } catch (Throwable e)
		 * { return (Long) null; }
		 **/

	}

	// This method is to write in the Excel cell, Row num and Col num are the
	// parameters
	/**
	 * Sets the cell data.
	 *
	 * @param Result
	 *            the Result
	 * @param RowNum
	 *            the Row num
	 * @param ColNum
	 *            the Col num
	 * @throws Throwable
	 *             the exception
	 */
	@SuppressWarnings({ "static-access" })
	public static void setCellData(String Result, int RowNum, int ColNum) throws Throwable {
		try {
			setRow(getExcelWSheet().getRow(RowNum));
			// Cell = getRow().getCell(ColNum, getRow().RETURN_BLANK_AS_NULL);

			Cell = getRow().getCell(ColNum, org.apache.poi.ss.usermodel.Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
			if (Cell == null) {
				Cell = getRow().createCell(ColNum);
				Cell.setCellValue(Result);
			} else {
				Cell.setCellValue(Result);
			}
			// Constant variables Test Data path and Test Data file name
			if (PropertyLoader.getInstance().getProperty("FileName") == "TestData2.xlsx") {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FileName"));
				getExcelWBook().write(fileOut);
				fileOut.flush();
				fileOut.close();
			}

			else if (PropertyLoader.getInstance().getProperty("FileName1") == "CreditCard.xlsx") {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName1"));
				getExcelWBook().write(fileOut);

				fileOut.flush();
				fileOut.close();
			}
			if (PropertyLoader.getInstance().getProperty("FileName2") == "MainExcel.xlsx") {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName2"));
				getExcelWBook().write(fileOut);
				fileOut.flush();
				fileOut.close();
			}

		} catch (Throwable e) {
			throw (e);
		}
	}

	@SuppressWarnings({})
	public static void setRowData(String Result, int RowNum, int ColNum, Object[][] bookData) throws Throwable {
		try {
			setRow(getExcelWSheet().getRow(RowNum));

			// Cell = Row.getCell(ColNum, Row.RETURN_BLANK_AS_NULL);
			// if (Cell == null) {
			// Cell = Row.createCell(ColNum);
			// Cell.setCellValue(Result);
			// } else {
			// Cell.setCellValue(Result);
			// }

			int rowCount = getRow().getRowNum(); // sheet.getLastRowNum();

			for (Object[] aBook : bookData) {
				// Row = ExcelWSheet.createRow(++rowCount);

				int columnCount = 6;

				Cell = getRow().createCell(columnCount);
				Cell.setCellValue(rowCount);

				for (Object field : aBook) {
					Cell = getRow().createCell(++columnCount);
					if (field instanceof String) {
						Cell.setCellValue((String) field);
					} else if (field instanceof Integer) {
						Cell.setCellValue((Integer) field);
					}
				}

			}

			// Constant variables Test Data path and Test Data file name

			if (PropertyLoader.getInstance().getProperty("FileNameETH").contains("ETH.xlsx")) {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileNameETH"));

				getExcelWBook().write(fileOut);

				fileOut.flush();
				fileOut.close();

			}

			if (PropertyLoader.getInstance().getProperty("FileName") == "TestData2.xlsx") {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FileName"));
				getExcelWBook().write(fileOut);
				fileOut.flush();
				fileOut.close();
			}

			else if (PropertyLoader.getInstance().getProperty("FileName1") == "CreditCard.xlsx") {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName1"));
				getExcelWBook().write(fileOut);

				fileOut.flush();
				fileOut.close();
			}

			if (PropertyLoader.getInstance().getProperty("FileName2") == "MainExcel.xlsx") {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName2"));
				getExcelWBook().write(fileOut);
				fileOut.flush();
				fileOut.close();
			}

		} catch (Throwable e) {
			throw (e);
		}
	}

	/**
	 * Gets the row contains.
	 *
	 * @param sTestCaseName
	 *            the s test case name
	 * @param colNum
	 *            the col num
	 * @return the row contains
	 * @throws Throwable
	 *             the exception
	 */
	public static int getRowContains(String sTestCaseName, int colNum) throws Throwable {
		int i;
		try {
			rowCount = ExcelUtils.getRowUsed();
			for (i = 0; i < rowCount; i++) {
				if (ExcelUtils.getCellData(i, colNum).equalsIgnoreCase(sTestCaseName)) {
					//Log.info("The first row in the excel is " + ExcelUtils.getCellData(i, colNum));
					// break;
				}
			}
			return i;
		} catch (Throwable e) {
			Log.error("Class ExcelUtil | Method getRowContains | Exception desc : " + e.getMessage());
			throw (e);
		}
	}

	/**
	 * Gets the row used.
	 *
	 * @return the row used
	 * @throws Throwable
	 *             the exception
	 */
	public static int getRowUsed() throws Throwable {
		try {
			int RowCount = getExcelWSheet().getLastRowNum();
			Log.info("Total number of Row used return as < " + RowCount + " >.");
			return RowCount;
		} catch (Throwable e) {
			Log.error("Class ExcelUtil | Method getRowUsed | Exception desc : " + e.getMessage());
			System.out.println(e.getMessage());
			throw (e);
		}

	}

	/**
	 * Gets the column used.
	 *
	 * @return the column used
	 * @throws Throwable
	 *             the exception
	 */
	public static int getLastUsedColumn() throws Throwable {
		try {
			int ColumnCount = 0;

			int RowCount = getExcelWSheet().getLastRowNum();

			setRow(getExcelWSheet().getRow(RowCount));

			ColumnCount = getRow().getLastCellNum();

			return ColumnCount;
		} catch (Throwable e) {
			Log.error("Class ExcelUtil | Method getRowUsed | Exception desc : " + e.getMessage());
			System.out.println(e.getMessage());
			throw (e);
		}
	}

	public static int getfirstUsedColumn() throws Throwable {
		try {
			int ColumnCount = 0;

			int RowCount = getExcelWSheet().getFirstRowNum();

			setRow(getExcelWSheet().getRow(RowCount));

			ColumnCount = getRow().getFirstCellNum();

			return ColumnCount;
		} catch (Throwable e) {
			Log.error("Class ExcelUtil | Method getRowUsed | Exception desc : " + e.getMessage());
			System.out.println(e.getMessage());
			throw (e);
		}
	}

	public static void addNewPasswordInExcel(String strNewPassword, int iTestCaseRow)
			throws Throwable, FileNotFoundException, IOException {

		ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook().getSheet("ChangePassword"));

		int colNum = 0;

		if (!ConstantMain.Is_CA_Locale) {

			colNum = ConstantChangePassword.Col_Password_QA;

		} else if (ConstantMain.Is_CA_Locale) {

			colNum = ConstantChangePassword.Col_Password_QA_CA;

		}

		ExcelUtils.setRow(ExcelUtils.getExcelWSheet().getRow(iTestCaseRow));

		ExcelUtils.Cell = ExcelUtils.getRow().getCell(colNum);

		ExcelUtils.Cell.setCellValue(strNewPassword);

		FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("NewPasswordExcel"));
		ExcelUtils.getExcelWBook().write(fileOut);
		fileOut.flush();
		fileOut.close();

	}

	public static void updateSingleColumnAllRowsDataInExcel_N24(String strWorkbookName, String strSheetName,
			int colNumber, int rowNumber, String strNewPassword) throws Throwable, FileNotFoundException, IOException {
		try {

			ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook().getSheet(strSheetName));

			for (int i = rowNumber; i >= 1; i--) {

				ExcelUtils.setRow(ExcelUtils.getExcelWSheet().getRow(i));

				ExcelUtils.Cell = ExcelUtils.getRow().getCell(colNumber);

				ExcelUtils.Cell.setCellValue(strNewPassword);

			}

			FileOutputStream fileOut = new FileOutputStream(strWorkbookName);
			ExcelUtils.getExcelWBook().write(fileOut);

			fileOut.flush();
			fileOut.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static ArrayList<String> getOrderNumberFromExcel(String paymentType)
			throws Throwable, FileNotFoundException, IOException {

		ArrayList<String> openCreditOrderNumberList = new ArrayList<String>();
		int orderNumberCol = 0;
		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);

		// ExcelUtils.setExcelFile(FileName, "OrderNumber");

		if (!ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelFile(FileName,
					PropertyLoader.getInstance().getProperty("OrderNumber_UAT_USA_SheetName"));

		} else {
			ExcelUtils.setExcelFile(FileName, PropertyLoader.getInstance().getProperty("OrderNumber_UAT_CA_SheetName"));

		}
		int lastUsedCol = ExcelUtils.getLastUsedColumn();
		System.out.println("lastUsedCol----> " + lastUsedCol);
		int lastUsedRowNum = ExcelUtils.getRowUsed();
		System.out.println("lastUsedRowNum----> " + lastUsedRowNum);

		for (int colNum = 0; colNum < lastUsedCol; colNum++) {

			if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("OrderNumber")) {

				orderNumberCol = colNum;
				break;
			}

		}

		for (int colNum = 0; colNum < lastUsedCol; colNum++) {
			if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("PaymentType")) {

				for (int j = 1; j <= lastUsedRowNum; j++) {
					// System.out.println("paynment method----> " +
					// ExcelUtils.getCellData(j, colNum));
					System.out.println("Payment type--> " + ExcelUtils.getCellData(j, colNum));
					if (ExcelUtils.getCellData(j, colNum).equalsIgnoreCase(paymentType)) {

						// System.out.println("Order Number----> " +
						// ExcelUtils.getCellData(j, orderNumberCol));
						openCreditOrderNumberList.add(ExcelUtils.getCellData(j, orderNumberCol));

					}
				}
				break;
			}

		}

		System.out.println("Before desending order-> " + openCreditOrderNumberList);

		Collections.sort(openCreditOrderNumberList, Collections.reverseOrder());

		System.out.println("After desending order-> " + openCreditOrderNumberList);
		return openCreditOrderNumberList;
	}

	public static ArrayList<String> getOrderNumberFromExcel_N24(String paymentType)
			throws Throwable, FileNotFoundException, IOException {

		ArrayList<String> openCreditOrderNumberList = new ArrayList<String>();
		int orderNumberCol = 0;
		String FileName = PropertyLoader.getInstance().getProperty("FileName");

		Log.debug("The File Path and name of the file is" + FileName);

		// ExcelUtils.setExcelFile(FileName, "OrderNumber");

		// if (!ConstantMain.Is_CA_Locale) {
		// ExcelUtils.setExcelFile(FileName,
		// PropertyLoader.getInstance().getProperty("OrderNumber_USASheetName"));
		//
		// } else if (ConstantMain.Is_UAT_Environment &&
		// ConstantMain.Is_CA_Locale){
		// ExcelUtils.setExcelFile(FileName,
		// PropertyLoader.getInstance().getProperty("OrderNumber_CASheetName"));
		//
		// }else if (ConstantMain.Is_QA_Environment &&
		// !ConstantMain.Is_CA_Locale) {
		//
		// }

		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelFile(FileName,
					PropertyLoader.getInstance().getProperty("OrderNumber_UAT_USA_SheetName"));
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelFile(FileName, PropertyLoader.getInstance().getProperty("OrderNumber_UAT_CA_SheetName"));
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelFile(FileName, PropertyLoader.getInstance().getProperty("OrderNumber_QA_USA_SheetName"));
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelFile(FileName, PropertyLoader.getInstance().getProperty("OrderNumber_QA_CA_SheetName"));
		}
		int lastUsedCol = ExcelUtils.getLastUsedColumn();
		System.out.println("lastUsedCol----> " + lastUsedCol);
		int lastUsedRowNum = ExcelUtils.getRowUsed();
		System.out.println("lastUsedRowNum----> " + lastUsedRowNum);

		for (int colNum = 0; colNum < lastUsedCol; colNum++) {

			if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("OrderNumber")) {

				orderNumberCol = colNum;
				break;
			}

		}

		for (int colNum = 0; colNum < lastUsedCol; colNum++) {
			if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("PaymentType")) {

				for (int j = 1; j <= lastUsedRowNum; j++) {
					// System.out.println("paynment method----> " +
					// ExcelUtils.getCellData(j, colNum));
					System.out.println("Payment type--> " + ExcelUtils.getCellData(j, colNum));
					if (ExcelUtils.getCellData(j, colNum).equalsIgnoreCase(paymentType)) {

						// System.out.println("Order Number----> " +
						// ExcelUtils.getCellData(j, orderNumberCol));
						openCreditOrderNumberList.add(ExcelUtils.getCellData(j, orderNumberCol));

					}
				}
				break;
			}

		}

		System.out.println("Before desending order-> " + openCreditOrderNumberList);

		Collections.sort(openCreditOrderNumberList, Collections.reverseOrder());

		System.out.println("After desending order-> " + openCreditOrderNumberList);
		return openCreditOrderNumberList;
	}

	public static void addOrderNumberInExcel(ArrayList<String> orderNumberList, String strTestCaseName,
			String paymentType) throws Throwable, FileNotFoundException, IOException {

		if (paymentType.equalsIgnoreCase("OPENCREDIT")) {

			String inputData = "";
			int loopCount = 0;
			// ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook().getSheet("OrderNumber"));

			if (!ConstantMain.Is_CA_Locale) {
				// ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook().getSheet("OrderNumber_USA"));

				ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
						.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_UAT_USA_SheetName")));

			} else {
				ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
						.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_UAT_CA_SheetName")));
				// ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook().getSheet("OrderNumber_CA"));
			}

			int lastUsedCol = ExcelUtils.getLastUsedColumn();
			// System.out.println("lastUsedCol----> " + lastUsedCol);
			int rowNum = ExcelUtils.getRowUsed();

			for (int startRowNum = (rowNum + 1); startRowNum < (rowNum + 1) + orderNumberList.size(); startRowNum++) {

				ExcelUtils.getExcelWSheet().createRow(startRowNum);

				for (int colNum = 0; colNum < lastUsedCol; colNum++) {

					if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("Date(MM/DD/YYYY)")) {
						inputData = CommonMethods.getCurrentDate().toString();

					} else if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("TestCaseName")) {
						inputData = strTestCaseName.toString();
					} else if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("PaymentType")) {
						inputData = paymentType;
					} else if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("OrderNumber")) {

						inputData = orderNumberList.get(loopCount);
					}

					// System.out.println("Row-----> " +
					// ExcelUtils.getExcelWSheet().getRow(rowNum));

					ExcelUtils.setRow(ExcelUtils.getExcelWSheet().getRow(startRowNum));

					// short fCell = ExcelUtils.getRow().getFirstCellNum();
					// System.out.println("fCell----> " + fCell);

					ExcelUtils.Cell = ExcelUtils.getRow().createCell(colNum);

					ExcelUtils.Cell.setCellValue(inputData);

				}

				loopCount++;
			}

			FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FileName"));
			ExcelUtils.getExcelWBook().write(fileOut);
			fileOut.flush();
			fileOut.close();

		}

	}

	public static void addOrderNumberInExcel_N24(ArrayList<String> orderNumberList, String strTestCaseName,
			String paymentType) throws Throwable, FileNotFoundException, IOException {

		if (paymentType.equalsIgnoreCase("OPENCREDIT")) {

			String inputData = "";
			int loopCount = 0;
			// ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook().getSheet("OrderNumber"));

			// if (!ConstantMain.Is_CA_Locale) {
			// //
			// ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook().getSheet("OrderNumber_USA"));
			//
			// ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
			// .getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_UAT_USA_SheetName")));
			//
			// } else {
			// ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
			// .getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_UAT_CA_SheetName")));
			// //
			// ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook().getSheet("OrderNumber_CA"));
			// }

			if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
				ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
						.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_UAT_USA_SheetName")));
			} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
				ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
						.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_UAT_CA_SheetName")));
			} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
				ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
						.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_QA_USA_SheetName")));
			} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
				ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
						.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_QA_CA_SheetName")));
			}

			int lastUsedCol = ExcelUtils.getLastUsedColumn();
			// System.out.println("lastUsedCol----> " + lastUsedCol);
			int rowNum = ExcelUtils.getRowUsed();

			for (int startRowNum = (rowNum + 1); startRowNum < (rowNum + 1) + orderNumberList.size(); startRowNum++) {

				ExcelUtils.getExcelWSheet().createRow(startRowNum);

				for (int colNum = 0; colNum < lastUsedCol; colNum++) {

					if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("Date(MM/DD/YYYY)")) {
						inputData = CommonMethods.getCurrentDate().toString();

					} else if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("TestCaseName")) {
						inputData = strTestCaseName.toString();
					} else if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("PaymentType")) {
						inputData = paymentType;
					} else if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("OrderNumber")) {

						inputData = orderNumberList.get(loopCount);
					}

					// System.out.println("Row-----> " +
					// ExcelUtils.getExcelWSheet().getRow(rowNum));

					ExcelUtils.setRow(ExcelUtils.getExcelWSheet().getRow(startRowNum));

					// short fCell = ExcelUtils.getRow().getFirstCellNum();
					// System.out.println("fCell----> " + fCell);

					ExcelUtils.Cell = ExcelUtils.getRow().createCell(colNum);

					ExcelUtils.Cell.setCellValue(inputData);

				}

				loopCount++;
			}

			FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FileName"));
			ExcelUtils.getExcelWBook().write(fileOut);
			fileOut.flush();
			fileOut.close();

		}

	}

	public static void deletePreviousDateDataFromExcel() throws Throwable, FileNotFoundException, IOException {

		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);

		// ExcelUtils.setExcelFile(FileName, "OrderNumber");
		if (!ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelFile(FileName, PropertyLoader.getInstance().getProperty("OrderNumber_USASheetName"));

		} else {
			ExcelUtils.setExcelFile(FileName, PropertyLoader.getInstance().getProperty("OrderNumber_CASheetName"));

		}

		Reporter.log("Open excel sheet and start verify date row by row");
		int lastUsedCol = ExcelUtils.getLastUsedColumn();
		System.out.println("lastUsedCol----> " + lastUsedCol);
		int lastUsedRowNum = ExcelUtils.getRowUsed();

		for (int colNum = 0; colNum < lastUsedCol; colNum++) {
			if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("Date(MM/DD/YYYY)")) {
				for (int rowNum = lastUsedRowNum; rowNum > 0; rowNum--) {
					String date = ExcelUtils.getCellDataInt(rowNum, colNum);
					// System.out.println("Date----> " + date);

					if (!(date.equalsIgnoreCase(CommonMethods.getCurrentDate().toString())) && !(date.isEmpty())) {

						ExcelUtils.setRow(ExcelUtils.getExcelWSheet().getRow(rowNum));

						ExcelUtils.getExcelWSheet().removeRow(ExcelUtils.getRow());
						ExcelUtils.getExcelWSheet().shiftRows(rowNum, lastUsedRowNum, -1);

						// ExcelUtils.getExcelWSheet().shiftRows(rowNum,
						// (lastUsedRowNum + 2), -1);

					}

				}

				break;
			}

		}

		Reporter.log("Row deleted successfully now save changes.");

		FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FileName"));
		ExcelUtils.getExcelWBook().write(fileOut);
		fileOut.flush();
		fileOut.close();

		Reporter.log("Save changes and close excel");

	}

	public static void deletePreviousDateDataFromExcel_New() throws Throwable, FileNotFoundException, IOException {

		String FileName = PropertyLoader.getInstance().getProperty("FileName");
		Log.debug("The File Path and name of the file is" + FileName);

		// ExcelUtils.setExcelFile(FileName, "OrderNumber");
		if (ConstantMain.Is_UAT_Environment && !ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
					.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_UAT_USA_SheetName")));
		} else if (ConstantMain.Is_UAT_Environment && ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
					.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_UAT_CA_SheetName")));
		} else if (ConstantMain.Is_QA_Environment && !ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
					.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_QA_USA_SheetName")));
		} else if (ConstantMain.Is_QA_Environment && ConstantMain.Is_CA_Locale) {
			ExcelUtils.setExcelWSheet(ExcelUtils.getExcelWBook()
					.getSheet(PropertyLoader.getInstance().getProperty("OrderNumber_QA_CA_SheetName")));
		}

		Reporter.log("Open excel sheet and start verify date row by row");
		int lastUsedCol = ExcelUtils.getLastUsedColumn();
		System.out.println("lastUsedCol----> " + lastUsedCol);
		int lastUsedRowNum = ExcelUtils.getRowUsed();

		for (int colNum = 0; colNum < lastUsedCol; colNum++) {
			if (ExcelUtils.getCellData(0, colNum).equalsIgnoreCase("Date(MM/DD/YYYY)")) {
				for (int rowNum = lastUsedRowNum; rowNum > 0; rowNum--) {
					String date = ExcelUtils.getCellDataInt(rowNum, colNum);
					// System.out.println("Date----> " + date);

					if (!(date.equalsIgnoreCase(CommonMethods.getCurrentDate().toString())) && !(date.isEmpty())) {

						ExcelUtils.setRow(ExcelUtils.getExcelWSheet().getRow(rowNum));

						ExcelUtils.getExcelWSheet().removeRow(ExcelUtils.getRow());
						//ExcelUtils.getExcelWSheet().shiftRows(rowNum, lastUsedRowNum, -1);

						// ExcelUtils.getExcelWSheet().shiftRows(rowNum,
						// (lastUsedRowNum + 2), -1);

					}

				}

				break;
			}

		}
		lastUsedRowNum = ExcelUtils.getRowUsed();

		for (int i = 0; i <= lastUsedRowNum; i++) {
			if (ExcelUtils.getExcelWSheet().getRow(i) == null) {
				ExcelUtils.getExcelWSheet().shiftRows(i + 1, lastUsedRowNum, -1);
			}
		}

		Reporter.log("Row deleted successfully now save changes.");

		FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FileName"));
		ExcelUtils.getExcelWBook().write(fileOut);
		fileOut.flush();
		fileOut.close();

		Reporter.log("Save changes and close excel");

	}

	public static XSSFWorkbook getExcelWBook() {
		return ExcelWBook;
	}

	public static void setExcelWBook(XSSFWorkbook excelWBook) {
		ExcelWBook = excelWBook;
	}

	public static XSSFSheet getExcelWSheet() {
		return ExcelWSheet;
	}

	public static void setExcelWSheet(XSSFSheet excelWSheet) {
		ExcelWSheet = excelWSheet;
	}

	public static XSSFRow getRow() {
		return Row;
	}

	public static void setRow(XSSFRow row) {
		Row = row;
	}
}

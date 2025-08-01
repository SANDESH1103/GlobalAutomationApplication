package com.systemax.selenium.utility;

/*
*This class is written for Excel Test Data
*Get Method reads data from Excel Spreadsheet
*
*/
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class ReadExcelTestData {
	// static String fileLocation = "F:/Mindgate Projects/MOM/Test
	// Cases/TestData/TestInput.xls";
	// static String sheetName = "B2BOnboard";
	private int testMethodCount;
	private int paramCount;
	private static String testDataFilePath;
	private static String testsheetname;

	@SuppressWarnings("rawtypes")
	private Vector paramData = new Vector();
	@SuppressWarnings("rawtypes")
	private Vector testMethod = new Vector();

	public ReadExcelTestData(String filepath, String sheetname) {
		testsheetname = sheetname;
		testDataFilePath = filepath;
		testMethodCount = 0;
		paramCount = 0;
	}

	@SuppressWarnings("unchecked")
	public Map<String, List<String>> getDatafromXL(String testDataFilePath, String sheetname) throws IOException {
		Map<String, List<String>> cellContentObject = new HashMap<String, List<String>>();

		// ArrayList b = null;
		// int startrow = 0;
		boolean exitvar = false;
		File inputWorkbook = new File(testDataFilePath);
		XSSFWorkbook excelWBook = null;
		/** The Cell. */
		// XSSFCell Cell;
		// XSSFCell Cell1;
		/** The Row. */
		XSSFRow Row;
		int rowCount;

		try {
			FileInputStream ExcelFile = new FileInputStream(inputWorkbook);
			// excelWBook = Workbook.getWorkbook(inputWorkbook);
			excelWBook = new XSSFWorkbook(ExcelFile);

		} catch (Exception e) {
			e.printStackTrace();
		}

		List<String> cellcont = new ArrayList<String>();
		// Get the first sheet
		XSSFSheet excelWSheet = excelWBook.getSheet(sheetname);

		rowCount = excelWSheet.getLastRowNum();

		Row = excelWSheet.getRow(rowCount);

		int columnCount = Row.getLastCellNum();

		// int columnCount = excelWSheet. getColumns();

		// String[] a = new String[columnCount];
		@SuppressWarnings("rawtypes")
		ArrayList arrayListCol = new ArrayList();
		@SuppressWarnings("rawtypes")
		ArrayList arrayListRow = new ArrayList();

		for (int i = 0; i < columnCount; i++) // cols i
		{
			arrayListCol.add(i);
			System.out.println("Col : " + i);
			for (int j = 0; j < rowCount; j++) // row j
			{
				// Row = excelWSheet.getRow(RowNum);
				DataFormatter formatter = new DataFormatter();
				XSSFCell cell1 = excelWSheet.getRow(j).getCell(i);

				// String cellContents = excelWSheet.getCell(j,
				// i).getContents();

				// String cellContents = excelWSheet.getRow(j).getCell(i);

				String cellContents = formatter.formatCellValue(cell1);

				System.out.println("Row : " + j + " : " + cellContents);
				arrayListRow.add(cellContents);

				// Cell cell=sheet.getCell(j,i); // previous code

				// newly added Prasad
				// System.out.println(i+" and "+j+" "+cell.getContents());
				//
				// String cellcontentvalue = cell.getContents(); // previous
				// code
				cellcont.add(cellContents);

				if (cellContents.equalsIgnoreCase("END")) {
					exitvar = true;
					break;
				}
				if (j == 0) {
					this.testMethod.add(cellContents);
					testMethodCount++;
				} else {
					if ((cellContents.equalsIgnoreCase("##")) || (cellContents.equalsIgnoreCase("#")))
						break;
					this.paramData.add(cellContents);
					paramCount++;
				}
			} // end for j loop
			arrayListCol.add(arrayListRow);
			cellContentObject.put("" + i, cellcont);
			if (exitvar)
				break;
		} // end for i loop
		return cellContentObject;
	}// End parseXLTestCase

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public void getDatafromXL3(String testDataFilePath, String sheetname) throws IOException, BiffException {
		// ArrayList b = null;
		// int startrow = 1;
		// boolean exitvar = false;
		File inputWorkbook = new File(testDataFilePath);
		Workbook w = null;
		;

		try {
			w = Workbook.getWorkbook(inputWorkbook);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// Get the first sheet
		Sheet sheet = w.getSheet(sheetname);

		// int rowCount = sheet.getRows();
		// int columnCount = sheet.getColumns();

		// String[] a = new String[columnCount];
		ArrayList arrayListCol = new ArrayList();
		ArrayList arrayListRow = new ArrayList();

		for (int i = 0; i < sheet.getColumns(); i++)// cols i
		{
			arrayListCol.add(i);
			System.out.println("Col : " + i);
			for (int j = 0; j < sheet.getRows(); j++)// row j
			{
				// System.out.println(j+" and "+i+" "+sheet.getCell(j,
				// i).getContents());

				String cellContents = sheet.getCell(i, j).getContents();

				System.out.println("Row : " + j + " : " + cellContents);

				arrayListRow.add(cellContents);

				// String[][] cellcontentvalue = cell.getContents();
				// cellcont.add(cellcontentvalue);

				/*
				 * if (cell.getContents().equalsIgnoreCase("END")) {
				 * exitvar=true; break; } if (j==0) {
				 * this.testMethod.add(cell.getContents()); testMethodCount++; }
				 * else { if
				 * ((cell.getContents().equalsIgnoreCase("##"))||(cell.
				 * getContents().equalsIgnoreCase("#")))break;
				 * this.paramData.add(cell.getContents()); paramCount++; }
				 */

			} // end for j loop
			arrayListCol.add(arrayListRow);
		} // end for i loop
	}// End parseXLTestCase

	public int getTestMethodCount() {
		return testMethodCount;
	}

	public int getParamCount() {
		return paramCount;
	}

	@SuppressWarnings("unchecked")
	public Vector<String> getParamData() {
		return paramData;
	}

	@SuppressWarnings("unchecked")
	public Vector<String> getTestMethods() {
		return testMethod;
	}

	public static void main(String args[]) throws IOException, BiffException {
		ReadExcelTestData ref = new ReadExcelTestData(testDataFilePath, testsheetname);
		ref.getDatafromXL3(testDataFilePath, testsheetname);
		// ref.getDatafromXL3(fileLocation,sheetName);
	}

	@SuppressWarnings("unchecked")
	public String[][] getDatafromXL2(String testDataFilePath, String sheetname) throws IOException, BiffException {
		// int startrow = 1;
		boolean exitvar = false;
		// File inputWorkbook = new File(testDataFilePath);
		// Workbook w = null;
		File inputWorkbook = new File(testDataFilePath);
		XSSFWorkbook excelWBook = null;
		/** The Cell. */
		@SuppressWarnings("unused")
		XSSFCell Cell;
		@SuppressWarnings("unused")
		XSSFCell Cell1;
		/** The Row. */
		XSSFRow Row;
		int rowCount;
		try {
			FileInputStream ExcelFile = new FileInputStream(inputWorkbook);
			// excelWBook = Workbook.getWorkbook(inputWorkbook);
			excelWBook = new XSSFWorkbook(ExcelFile);
		} catch (Exception e) {
			e.printStackTrace();
		} // Get the first sheet
			// Sheet sheet = w.getSheet(sheetname);

		XSSFSheet excelWSheet = excelWBook.getSheet(sheetname);
		rowCount = excelWSheet.getLastRowNum();
		Row = excelWSheet.getRow(rowCount);

		int columnCount = Row.getLastCellNum();

		// columnCount = 4;

		String a[][] = new String[rowCount][columnCount];

		for (int i = 0; i < rowCount; i++)// rows i
		{
			for (int j = 0; j < columnCount; j++)// columns j
			{
				// temparary commented
				// System.out.println(j+" and "+i+" "+sheet.getCell(j,
				// i).getContents());
				DataFormatter formatter = new DataFormatter();

				// a[j][i] = sheet.getCell(j, i).getContents();

				// Cell cell = sheet.getCell(j, i);
				XSSFCell cell1 = excelWSheet.getRow(i).getCell(j);

				// String[][] cellcontentvalue = cell.getContents();
				// cellcont.add(cellcontentvalue);
				String CellData1 = formatter.formatCellValue(cell1);
				a[i][j] = CellData1;

				if (CellData1.toString().equalsIgnoreCase("END")) {
					exitvar = true;
					break;
				}
				if (j == 0) {
					this.testMethod.add(CellData1.toString());
					testMethodCount++;
				} else {
					if ((CellData1.toString().equalsIgnoreCase("##")) || (CellData1.toString().equalsIgnoreCase("#")))
						break;
					this.paramData.add(CellData1.toString());
					paramCount++;
				}

			} // end for j loop

			if (exitvar)
				break;
		} // end for i loop
		return a;
	}// End parseXLTestCase
}
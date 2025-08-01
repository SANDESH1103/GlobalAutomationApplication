package com.systemax.selenium.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

// TODO: Auto-generated Javadoc
/**
 * The Class ExcelUtilsVendorData.
 */
public class ExcelUtilsVendorData {

	/** The Excel w sheet. */
	private static XSSFSheet ExcelWSheet;

	/** The Excel w book. */
	private static XSSFWorkbook ExcelWBook;
	private static XSSFWorkbook ExcelWBookNew;

	/** The Cell. */
	public static org.apache.poi.ss.usermodel.Cell Cell;
	public static org.apache.poi.ss.usermodel.Cell Cell2;
	public static XSSFCell Cell1;
	/** The Row. */
	private static XSSFRow Row;
	private static XSSFRow Row2;
	public static int rowCount;

	// private static final Logger log =
	// LogManager.getLogger(CreateNewUserAccountPage.class);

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
	public static void setExcelFile(String Path, String SheetName) throws Throwable {
		try {
			// Open the Excel file
			FileInputStream ExcelFile = new FileInputStream(Path);
			// Access the required test data sheet
			ExcelWBook = new XSSFWorkbook(ExcelFile);
			ExcelWSheet = ExcelWBook.getSheet(SheetName);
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
			Cell = ExcelWSheet.getRow(RowNum).getCell(ColNum);
			String CellData = Cell.getStringCellValue();
			Log.info("The data is there in the excel");
			// System.out.println("the Excel data is " + CellData);
			return CellData;
		} catch (Throwable e) {
			return "";
		}

	}

	public static String getCellDataInt(int RowNum, int ColNum) throws Throwable {
		// try {

		DataFormatter formatter = new DataFormatter();
		XSSFCell cell1 = ExcelWSheet.getRow(RowNum).getCell(ColNum);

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
		XSSFCell cell1 = ExcelWSheet.getRow(RowNum).getCell(ColNum);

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
	@SuppressWarnings({ "static-access", "unused", "unchecked" })
	public static void setCellData(String Result, int RowNum, int ColNum) throws Throwable {
		try {
			// ArrayList<String> mateSpecLinkList, ArrayList<String>
			// perfSpecLinkList
			System.out.println("Adding in Excel");

			// create an empty Vector vec with an initial capacity of 4
			Vector<Integer> vec = new Vector<Integer>(4);

			// use add() method to add elements in the vector
			vec.add(4);
			vec.add(3);
			vec.add(2);
			vec.add(1);

			// set 16 at 2nd index position
			vec.setElementAt(22, 2);

			// let us print all the elements available in vector
			System.out.println("Added numbers are :- ");

			for (Integer number : vec) {
				System.out.println("Number = " + number);
			}

			// Workbook workbook = WorkbookFactory.create(new
			// FileInputStream("ExcelFile.xlsx"));
			// Sheet sheet = workbook.getSheetAt(0);

			// ExcelWSheet = ExcelWBook.getSheetAt(0);

			// Sheet sheet = ((Workbook) ExcelWSheet).getSheetAt(0);

			ExcelTableModel excelTableModel = new ExcelTableModel(ExcelWSheet);

			ArrayList<String> currentDownloadLinkOptions = new ArrayList<String>();
			List<String> allColumnNames = excelTableModel.getColumnNames();
			for (String element : allColumnNames) {
				// currentDownloadLinkOptions.add(element.getAttribute("attribute-item"));
				System.out.println("element =>" + element.toString());
			}
			// for (String str : excelTableModel.getColumnNames()) {
			// System.out.println("str =>" + str);
			// }

			System.out.println("getColumnCount=> " + excelTableModel.getColumnCount());
			System.out.println("getRowCount=> " + excelTableModel.getRowCount());

			System.out.println("getColumnNames=> " + excelTableModel.getColumnNames());
			System.out.println("getData=> " + excelTableModel.getData());

			System.out.println("getColumnName(0)=> " + excelTableModel.getColumnName(0));
			System.out.println("getValueAt(2, 1)=> " + excelTableModel.getValueAt(2, 1));

			excelTableModel.setCellValueAt("PARAG", 2, 1);

			int lastRowCnt = ExcelWSheet.getLastRowNum();
			if (lastRowCnt == 0) {
				RowNum = 0;
				// rownum++;
			} else {
				RowNum = lastRowCnt;
			}

			Row = ExcelWSheet.getRow(RowNum);
			// Cell = Row.getCell(ColNum, Row.RETURN_BLANK_AS_NULL);
			Cell = Row.getCell(ColNum, org.apache.poi.ss.usermodel.Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
			if (Cell == null) {
				Cell = Row.createCell(ColNum);
				Cell.setCellValue("Anchoring Plate");
			} else {
				Cell.setCellValue("Anchoring Plate");
			}

			// Row2 = ExcelWSheet.getRow(RowNum + 2);
			Row2 = ExcelWSheet.createRow(RowNum + 1);
			// Cell2 = Row2.getCell(ColNum, Row2.RETURN_BLANK_AS_NULL);

			Cell2 = Row2.getCell(ColNum, org.apache.poi.ss.usermodel.Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
			if (Cell2 == null) {
				Cell2 = Row2.createCell(ColNum);
				Cell2.setCellValue("Plated stainless steel");
			} else {
				Cell2.setCellValue("Plated stainless steel");
			}

			List<ArrayList<String>> myListqq = new ArrayList<ArrayList<String>>();

			// This data needs to be written (Object[])
			// Map<String, Object[]> pgVendorData = new TreeMap<String,
			// Object[]>();
			//
			// StringBuilder sb = new StringBuilder();
			// String pre = "\n";
			// sb.append(pre).append(" XYZ ");
			// sb.append(pre).append(" ABC ");
			//
			// pgVendorData.put("1", new Object[] { "Sr NO ", "PART NO ",
			// "FEATURES", "MATERIAL SPEC" });
			// pgVendorData.put("2", new Object[] { 1, "7531", sb.toString(),
			// "D-ringPlated alloy'" });
			// pgVendorData.put("3", new Object[] { 2, "7538", sb.toString(),
			// "CrossbarAluminum alloy" });
			//
			// // data.put("4", new Object[] { 3, "John", "Adwards" });
			// // data.put("5", new Object[] { 4, "Brian", "Schultz" });
			// // data.put("6", new Object[] { 5, "rr", "rr" });
			//
			// // Iterate over data and write to sheet
			// Set<String> keyset = pgVendorData.keySet();
			//
			// int rownum = 0;
			// for (String key : keyset) {
			// // create a row of excelsheet
			// // Row row = sheet.createRow(rownum++);
			// // Row = ExcelWSheet.createRow((short) 0);
			// Row row = ExcelWSheet.createRow(rownum++);
			//
			// // get object array of prerticuler key
			// Object[] objArr = pgVendorData.get(key);
			//
			// int cellnum = 1;
			//
			// for (Object obj : objArr) {
			// Cell = row.createCell(cellnum++);
			// if (obj instanceof String) {
			//
			// Cell.setCellValue((String) obj);
			// } else if (obj instanceof Integer) {
			//
			// Cell.setCellValue((Integer) obj);
			// }
			// }
			// }

			if (PropertyLoader.getInstance().getProperty("FileName_Vendor").contains("MSWEBTestData.xlsm")) {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName_Vendor"));
				ExcelWBook.write(fileOut);
				fileOut.flush();
				fileOut.close();
			}

		} catch (

		Throwable e) {
			throw (e);
		}
	}

	@SuppressWarnings("unused")
	public static void setCellDataToFinalForBrokenLinks(Map<Integer, List<String>> mapGetArrays) throws Throwable {

		try {

			System.out.println("Adding in Excel");
			// int lastRowCnt = ExcelWSheet.getLastRowNum();

			StringBuilder sb = new StringBuilder();
			String pre = "\n";

			File workbookFile = new File(
					"C:\\MSWebSeleniumCoreCucumber\\ms-web-core-selenium-Cucumber\\src\\test\\resources\\testdata\\BrokenURLs.xlsx");

			FileInputStream file = new FileInputStream(workbookFile);
			ExcelWBookNew = new XSSFWorkbook(file);
			Sheet sheet = ExcelWBookNew.getSheetAt(0);

			ExcelTableModel excelTableModel = new ExcelTableModel(sheet);

			// excelTableModel.RowWriter(mapGetArray

			excelTableModel.RowWriter(mapGetArrays);

			FileOutputStream fileOutNew = new FileOutputStream(
					"C:\\MSWebSeleniumCoreCucumber\\ms-web-core-selenium-Cucumber\\src\\test\\resources\\testdata\\BrokenURLs.xlsx");

			ExcelWBookNew.write(fileOutNew);
			fileOutNew.flush();
			fileOutNew.close();
			// }

		} catch (Throwable e) {
			System.out.println("e => " + e);
			throw (e);
		}
	}

	@SuppressWarnings("unused")
	public static void setCellDataToFinal(Map<Integer, List<String>> mapGetArrays) throws Throwable {

		try {
			// public static void setCellDataToFinal(ArrayList<String>
			// productIdList, ArrayList<String> mateSpecLinkList)
			// throws Throwable {
			//

			// Map<String, List<String>> mapGetArrays
			System.out.println("Adding in Excel");
			// int lastRowCnt = ExcelWSheet.getLastRowNum();

			StringBuilder sb = new StringBuilder();
			String pre = "\n";

			// StringBuilder sbProductId = new StringBuilder();
			// if (productIdList.size() > 0) {
			// for (int i = 0; i < productIdList.size() - 1; i++) {
			// sbProductId.append(pre).append(productIdList.get(i));
			//
			// }
			// sbProductId.append(pre).append(productIdList.get(productIdList.size()
			// - 1));
			// }
			//
			// StringBuilder sbMateSpecLink = new StringBuilder();
			// if (mateSpecLinkList.size() > 0) {
			// for (int i = 0; i < mateSpecLinkList.size() - 1; i++) {
			// sbMateSpecLink.append(pre).append(mateSpecLinkList.get(i));
			// }
			// sbMateSpecLink.append(pre).append(mateSpecLinkList.get(mateSpecLinkList.size()
			// - 1));
			// }

			// ==============================
			// // Open the Excel file
			// FileInputStream ExcelFile = new FileInputStream(Path);
			// // Access the required test data sheet
			// ExcelWBook = new XSSFWorkbook(ExcelFile);
			// ExcelWSheet = ExcelWBook.getSheet(SheetName);
			// ==============================

			File workbookFile = new File(
					"C:\\MSWebSeleniumCoreCucumber\\ms-web-core-selenium-Cucumber\\src\\test\\resources\\testdata\\BrokenURLs.xlsx");

			FileInputStream file = new FileInputStream(workbookFile);
			ExcelWBookNew = new XSSFWorkbook(file);
			Sheet sheet = ExcelWBookNew.getSheetAt(0);

			// ExcelWSheetNew = ExcelWBookNew.getSheet(0);
			//
			// FileInputStream file = new FileInputStream(workbookFile);
			// file.get
			// Sheet sheet = workbookFile.getSheetAt(0);

			// Sheet sheet = ((Workbook) workbookFile).getSheetAt(0);
			// FileInputStream file = new FileInputStream(workbookFile);
			ExcelTableModel excelTableModel = new ExcelTableModel(sheet);

			// ExcelTableModel excelTableModel = new
			// ExcelTableModel(ExcelWSheet);

			// System.out.println("getColumnCount=> " +
			// excelTableModel.getColumnCount());
			// System.out.println("getRowCount=> " +
			// excelTableModel.getRowCount());
			//
			// System.out.println("getColumnNames=> " +
			// excelTableModel.getColumnNames());
			// System.out.println("getData=> " + excelTableModel.getData());

			// System.out.println("getColumnName(0)=> " +
			// excelTableModel.getColumnName(0));
			// System.out.println("getValueAt(2, 1)=> " +
			// excelTableModel.getValueAt(2, 1));
			// mapGetArrays.get("itemNameList"),

			// excelTableModel.RowWriter(mapGetArrays.get("productIdList"),
			// mapGetArrays.get("mateSpecLinkList"));

			excelTableModel.RowWriter(mapGetArrays);

			// if
			// (PropertyLoader.getInstance().getProperty("FileName_Vendor").contains("MSWEBTestData.xlsm"))
			// {

			// FileOutputStream fileOut = new
			// FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
			// + PropertyLoader.getInstance().getProperty("FileName_Vendor"));

			// FileOutputStream fileOutNew = new FileOutputStream(
			// "C:\\A_New-Web\\MSWebSelenium\\src\\test\\resources\\zVendorDataExtration.xlsx");

			FileOutputStream fileOutNew = new FileOutputStream(
					"C:\\MSWebSeleniumCoreCucumber\\ms-web-core-selenium-Cucumber\\src\\test\\resources\\testdata\\BrokenURLs.xlsx");

			ExcelWBookNew.write(fileOutNew);
			fileOutNew.flush();
			fileOutNew.close();
			// }

		} catch (Throwable e) {
			System.out.println("e => " + e);
			throw (e);
		}
	}

	@SuppressWarnings({ "static-access", "unused" })
	public static void setCellDataToFinal3333377(String Result, int RowNum, int ColNum, ArrayList<String> productIdList,
			ArrayList<String> mateSpecLinkList) throws Throwable {
		try {

			System.out.println("Adding in Excel");
			int lastRowCnt = ExcelWSheet.getLastRowNum();

			StringBuilder sb = new StringBuilder();
			String pre = "\n";

			StringBuilder sbProductId = new StringBuilder();
			if (productIdList.size() > 0) {
				for (int i = 0; i < productIdList.size() - 1; i++) {
					sbProductId.append(pre).append(productIdList.get(i));

				}
				sbProductId.append(pre).append(productIdList.get(productIdList.size() - 1));
			}

			StringBuilder sbMateSpecLink = new StringBuilder();
			if (mateSpecLinkList.size() > 0) {
				for (int i = 0; i < mateSpecLinkList.size() - 1; i++) {
					sbMateSpecLink.append(pre).append(mateSpecLinkList.get(i));
				}
				sbMateSpecLink.append(pre).append(mateSpecLinkList.get(mateSpecLinkList.size() - 1));
			}

			// // create an empty Vector vec with an initial capacity of 4
			// Vector<Integer> vec = new Vector<Integer>(4);
			//
			// // use add() method to add elements in the vector
			// vec.add(4);
			// vec.add(3);
			// vec.add(2);
			// vec.add(1);
			//
			// // set 16 at 2nd index position
			// vec.setElementAt(22, 2);
			//
			// // let us print all the elements available in vector
			// System.out.println("Added numbers are :- ");
			//
			// for (Integer number : vec) {
			// System.out.println("Number = " + number);
			// }

			// Workbook workbook = WorkbookFactory.create(new
			// FileInputStream("ExcelFile.xlsx"));
			// Sheet sheet = workbook.getSheetAt(0)
			// ExcelWSheet = ExcelWBook.getSheetAt(0);
			// Sheet sheet = ((Workbook) ExcelWSheet).getSheetAt(0);

			ExcelTableModel excelTableModel = new ExcelTableModel(ExcelWSheet);

			System.out.println("getColumnCount=> " + excelTableModel.getColumnCount());
			System.out.println("getRowCount=> " + excelTableModel.getRowCount());

			System.out.println("getColumnNames=> " + excelTableModel.getColumnNames());
			System.out.println("getData=> " + excelTableModel.getData());

			System.out.println("getColumnName(0)=> " + excelTableModel.getColumnName(0));
			System.out.println("getValueAt(2, 1)=> " + excelTableModel.getValueAt(2, 1));

			// excelTableModel.setCellValueAt("PARAG", 2, 1);

			// ============================excelTableModel.RowWriter(productIdList,
			// mateSpecLinkList);

			// int lastRowCnt = ExcelWSheet.getLastRowNum();
			if (lastRowCnt == 0) {
				RowNum = 0;
				// rownum++;
			} else {
				RowNum = lastRowCnt;
			}

			Row = ExcelWSheet.getRow(RowNum);
			// Cell = Row.getCell(ColNum, Row.RETURN_BLANK_AS_NULL);
			Cell = Row.getCell(ColNum, org.apache.poi.ss.usermodel.Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
			if (Cell == null) {
				Cell = Row.createCell(ColNum);
				Cell.setCellValue("Anchoring Plate");
			} else {
				Cell.setCellValue("Anchoring Plate");
			}

			// Row2 = ExcelWSheet.getRow(RowNum + 2);
			Row2 = ExcelWSheet.createRow(RowNum + 1);
			// Cell2 = Row2.getCell(ColNum, Row2.RETURN_BLANK_AS_NULL);
			Cell2 = Row2.getCell(ColNum, org.apache.poi.ss.usermodel.Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
			if (Cell2 == null) {
				Cell2 = Row2.createCell(ColNum);
				Cell2.setCellValue("Plated stainless steel");
			} else {
				Cell2.setCellValue("Plated stainless steel");
			}

			List<ArrayList<String>> myListqq = new ArrayList<ArrayList<String>>();

			// This data needs to be written (Object[])
			// Map<String, Object[]> pgVendorData = new TreeMap<String,
			// Object[]>();
			//
			// StringBuilder sb = new StringBuilder();
			// String pre = "\n";
			// sb.append(pre).append(" XYZ ");
			// sb.append(pre).append(" ABC ");
			//
			// pgVendorData.put("1", new Object[] { "Sr NO ", "PART NO ",
			// "FEATURES", "MATERIAL SPEC" });
			// pgVendorData.put("2", new Object[] { 1, "7531", sb.toString(),
			// "D-ringPlated alloy'" });
			// pgVendorData.put("3", new Object[] { 2, "7538", sb.toString(),
			// "CrossbarAluminum alloy" });
			//
			// // data.put("4", new Object[] { 3, "John", "Adwards" });
			// // data.put("5", new Object[] { 4, "Brian", "Schultz" });
			// // data.put("6", new Object[] { 5, "rr", "rr" });
			//
			// // Iterate over data and write to sheet
			// Set<String> keyset = pgVendorData.keySet();
			//
			// int rownum = 0;
			// for (String key : keyset) {
			// // create a row of excelsheet
			// // Row row = sheet.createRow(rownum++);
			// // Row = ExcelWSheet.createRow((short) 0);
			// Row row = ExcelWSheet.createRow(rownum++);
			//
			// // get object array of prerticuler key
			// Object[] objArr = pgVendorData.get(key);
			//
			// int cellnum = 1;
			//
			// for (Object obj : objArr) {
			// Cell = row.createCell(cellnum++);
			// if (obj instanceof String) {
			//
			// Cell.setCellValue((String) obj);
			// } else if (obj instanceof Integer) {
			//
			// Cell.setCellValue((Integer) obj);
			// }
			// }
			// }

			if (PropertyLoader.getInstance().getProperty("FileName_Vendor").contains("MSWEBTestData.xlsm")) {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName_Vendor"));
				ExcelWBook.write(fileOut);
				fileOut.flush();
				fileOut.close();
			}

		} catch (

		Throwable e) {
			throw (e);
		}
	}

	@SuppressWarnings("unused")
	public static void setCellDataPgdd(ArrayList<String> productIdList, ArrayList<String> productTitleList,
			ArrayList<String> featureLinkList, ArrayList<String> mateSpecLinkList, ArrayList<String> perfSpecLinkList,
			ArrayList<String> downloadLinkList) throws Throwable {
		try {
			System.out.println("Adding in Excel");
			int lastRowCnt = ExcelWSheet.getLastRowNum();

			StringBuilder sb = new StringBuilder();
			String pre = "\n";

			StringBuilder sbProductId = new StringBuilder();
			if (productIdList.size() > 0) {
				for (int i = 0; i < productIdList.size() - 1; i++) {
					sbProductId.append(pre).append(productIdList.get(i));

				}
				sbProductId.append(pre).append(productIdList.get(productIdList.size() - 1));
			}

			StringBuilder sbProductTitle = new StringBuilder();
			if (productTitleList.size() > 0) {
				for (int i = 0; i < productTitleList.size() - 1; i++) {
					sbProductTitle.append(pre).append(productTitleList.get(i));
				}
				sbProductTitle.append(pre).append(productTitleList.get(productTitleList.size() - 1));
			}

			StringBuilder sbFeatureLink = new StringBuilder();
			if (featureLinkList.size() > 0) {
				for (int i = 0; i < featureLinkList.size() - 1; i++) {
					sbFeatureLink.append(pre).append(featureLinkList.get(i));
				}
				sbFeatureLink.append(pre).append(featureLinkList.get(featureLinkList.size() - 1));
			}

			StringBuilder sbMateSpecLink = new StringBuilder();
			if (mateSpecLinkList.size() > 0) {
				for (int i = 0; i < mateSpecLinkList.size() - 1; i++) {
					sbMateSpecLink.append(pre).append(mateSpecLinkList.get(i));
				}
				sbMateSpecLink.append(pre).append(mateSpecLinkList.get(mateSpecLinkList.size() - 1));
			}
			StringBuilder sbPerfSpecLink = new StringBuilder();
			if (perfSpecLinkList.size() > 0) {
				for (int i = 0; i < perfSpecLinkList.size() - 1; i++) {
					sbPerfSpecLink.append(pre).append(perfSpecLinkList.get(i));
				}
				sbPerfSpecLink.append(pre).append(perfSpecLinkList.get(perfSpecLinkList.size() - 1));
			}

			StringBuilder sbDownloadLink = new StringBuilder();
			if (downloadLinkList.size() > 0) {
				for (int i = 0; i < downloadLinkList.size() - 1; i++) {
					sbDownloadLink.append(pre).append(downloadLinkList.get(i));
				}
				sbDownloadLink.append(pre).append(downloadLinkList.get(downloadLinkList.size() - 1));
			}

			// This data needs to be written (Object[])
			Map<String, Object[]> pgVendorData = new TreeMap<String, Object[]>();
			// boolean isNewColumn = false;|| isNewColumn

			int RowNum = 0;

			if (lastRowCnt == 0) {
				RowNum = 0;
				pgVendorData.put("1", new Object[] { "PART NO ", " TITLE ", "FEATURES ", "MATERIAL SPEC ",
						"PERFORMANCE SPEC ", "DOWNLOADS " });
				// rownum++;
			} else {
				RowNum = lastRowCnt + 1;
			}

			System.out.println("pgRow=> " + lastRowCnt);
			pgVendorData.put("4",
					new Object[] { sbProductId.toString(), productTitleList.toString(), sbFeatureLink.toString(),
							sbMateSpecLink.toString(), sbPerfSpecLink.toString(), sbDownloadLink.toString() });

			// Iterate over data and write to sheet
			Set<String> keyset = pgVendorData.keySet();
			for (String key : keyset) {
				// create a row of excelsheet
				// Row row = sheet.createRow(rownum++);
				// Row = ExcelWSheet.createRow((short) 0);
				Row row = ExcelWSheet.createRow(RowNum++);
				// get object array of prerticuler key
				Object[] objArr = pgVendorData.get(key);
				int cellnum = 1;
				for (Object obj : objArr) {
					Cell = row.createCell(cellnum++);
					if (obj instanceof String) {
						Cell.setCellValue((String) obj);
					} else if (obj instanceof Integer) {
						Cell.setCellValue((Integer) obj);
					}
				}
			}

			if (PropertyLoader.getInstance().getProperty("FileName_Vendor").contains("MSWEBTestData.xlsm")) {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName_Vendor"));
				ExcelWBook.write(fileOut);
				fileOut.flush();
				fileOut.close();

				// pgVendorData.clear();
				sbProductId.setLength(0);
				sbProductTitle.setLength(0);
				sbFeatureLink.setLength(0);
				sbMateSpecLink.setLength(0);
				sbPerfSpecLink.setLength(0);
				sbDownloadLink.setLength(0);
			}

		} catch (Throwable e) {
			throw (e);
		}
	}

	@SuppressWarnings({ "unused" })
	public static void setRowData(String Result, int RowNum, int ColNum, Object[][] bookData) throws Throwable {
		try {
			Row = ExcelWSheet.getRow(RowNum);

			// Cell = Row.getCell(ColNum, Row.RETURN_BLANK_AS_NULL);
			// if (Cell == null) {
			// Cell = Row.createCell(ColNum);
			// Cell.setCellValue(Result);
			// } else {
			// Cell.setCellValue(Result);
			// }

			Map<String, Object[]> pgVendorData = new TreeMap<String, Object[]>();

			pgVendorData.put("1", new Object[] { "Sr NO ", "PART NO ", "FEATURES", "MATERIAL SPEC" });
			pgVendorData.put("2", new Object[] { 1, "7531", "Fits beam flanges", "D-ringPlated alloy'" });
			pgVendorData.put("3", new Object[] { 2, "7538", "Fits beam flanges", "CrossbarAluminum alloy" });

			// data.put("4", new Object[] { 3, "John", "Adwards" });
			// data.put("5", new Object[] { 4, "Brian", "Schultz" });
			// data.put("6", new Object[] { 5, "rr", "rr" });

			// Iterate over data and write to sheet
			Set<String> keyset = pgVendorData.keySet();

			int rowCount = Row.getRowNum(); // sheet.getLastRowNum();

			for (Object[] aBook : bookData) {
				// Row = ExcelWSheet.createRow(++rowCount);

				int columnCount = 6;

				Cell = Row.createCell(columnCount);
				Cell.setCellValue(rowCount);

				for (Object field : aBook) {
					Cell = Row.createCell(++columnCount);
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

				ExcelWBook.write(fileOut);

				fileOut.flush();
				fileOut.close();

			}

			if (PropertyLoader.getInstance().getProperty("FileName") == "TestData2.xlsx") {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FileName"));
				ExcelWBook.write(fileOut);
				fileOut.flush();
				fileOut.close();
			}

			else if (PropertyLoader.getInstance().getProperty("FileName1") == "CreditCard.xlsx") {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName1"));
				ExcelWBook.write(fileOut);

				fileOut.flush();
				fileOut.close();
			}

			if (PropertyLoader.getInstance().getProperty("FileName2") == "MainExcel.xlsx") {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName2"));
				ExcelWBook.write(fileOut);
				fileOut.flush();
				fileOut.close();
			}
			if (PropertyLoader.getInstance().getProperty("FileName_Vendor").contains("MSWEBTestData.xlsm")) {
				FileOutputStream fileOut = new FileOutputStream(PropertyLoader.getInstance().getProperty("FilePath")
						+ PropertyLoader.getInstance().getProperty("FileName_Vendor"));
				ExcelWBook.write(fileOut);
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
			rowCount = ExcelUtilsVendorData.getRowUsed();
			for (i = 0; i < rowCount; i++) {
				if (ExcelUtilsVendorData.getCellData(i, colNum).equalsIgnoreCase(sTestCaseName)) {
					Log.info("The first row in the excel is " + ExcelUtilsVendorData.getCellData(i, colNum));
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
			int RowCount = ExcelWSheet.getLastRowNum();
			Log.info("Total number of Row used return as < " + RowCount + " >.");
			return RowCount;
		} catch (Throwable e) {
			Log.error("Class ExcelUtil | Method getRowUsed | Exception desc : " + e.getMessage());
			System.out.println(e.getMessage());
			throw (e);
		}

	}
}

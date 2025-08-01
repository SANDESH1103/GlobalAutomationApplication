package com.systemax.selenium.utility;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Vector;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFSheet;

public class ExcelTableModel {

	/** The Excel w sheet. */
	private static XSSFSheet ExcelWSheet;

	/** The Excel w book. */
	// private static XSSFWorkbook ExcelWBook;

	private Vector<String> columnNames;
	private Vector<String> rowNames;
	private Vector<Vector<String>> data;

	// private Vector<ArrayList<String>> productIdList;

	// ArrayList<String> productIdList
	private DataFormatter dataFormatter = new DataFormatter();
	public static int firstRow = 0;
	public static int firstCol = 0;
	public static int lastColP1 = 0;
	public static int lastRow = 0;
	public static int temp_LastRow = 0;
	public static int temp_NewCounterRow = 0;
	public static int fixed_LastRow = 0;

	boolean isValueInserted = false;
	boolean isSameRow = false;
	Row colNamesRow;

	// CreationHelper helper;
	// XSSFCellStyle linkStyle;

	public ExcelTableModel(Sheet sheet) {

		ExcelWSheet = (XSSFSheet) sheet;

		// helper = ((Workbook) ExcelWSheet).getCreationHelper();
		// linkStyle = (XSSFCellStyle) ((Workbook)
		// ExcelWSheet).createCellStyle();

		this.columnNames = new Vector<String>();
		this.rowNames = new Vector<String>();
		this.data = new Vector<Vector<String>>();

		firstRow = ExcelWSheet.getFirstRowNum();
		lastRow = ExcelWSheet.getLastRowNum();

		colNamesRow = ExcelWSheet.getRow(firstRow);
		if (colNamesRow != null) {
			firstCol = colNamesRow.getFirstCellNum();
			lastColP1 = colNamesRow.getLastCellNum();
		}
		if (firstRow == 0 && lastColP1 == 0) {
			// setCellValueAt("PART NUMBER", 0, 1);
			// setCellValueAt("7533", 1, 1);

			// setCellValueAt("PART NUMBER", 0, 0);
			// setCellValueAt("7533", 1, 0);
		}

		for (int c = firstCol; c < lastColP1; c++) {
			Cell cell = colNamesRow.getCell(c);
			String columnName = dataFormatter.formatCellValue(cell);
			this.columnNames.add(columnName);
		}

		for (int r = firstRow + 1; r < lastRow + 1; r++) {
			Vector<String> cells = new Vector<String>();
			Row row = ExcelWSheet.getRow(r);
			if (row == null) {
				row = ExcelWSheet.createRow(r);
			}
			for (int c = firstCol; c < lastColP1; c++) {
				Cell cell = row.getCell(c);
				String cellValue = dataFormatter.formatCellValue(cell);
				cells.add(cellValue);

				if (c == 0) {
					// row = sheet.createRow(r);
					// String columnName = dataFormatter.formatCellValue(cell);

					String rowName = dataFormatter.formatCellValue(cell);
					this.rowNames.add(rowName);
				}
			}
			this.data.add(cells);
		}
	}

	public void setCellValueAt(String str, int rowIndex, int columnIndex) {
		System.out.println("Writeing  '" + str + "'  to  Cell[" + rowIndex + " , " + columnIndex + "]");
		// this.setElementAt(str, this.data.get(rowIndex).get(columnIndex));

		Row row = ExcelWSheet.getRow(rowIndex);
		if (row == null)
			row = ExcelWSheet.createRow(rowIndex);

		// Row = sheet.getRow(rowIndex);
		// Cell Cell = row.getCell(columnIndex, Row.RETURN_BLANK_AS_NULL);
		Cell Cell = row.getCell(columnIndex, org.apache.poi.ss.usermodel.Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
		if (Cell == null) {
			Cell = row.createCell(columnIndex);
			Cell.setCellValue(str);

			// XSSFCellStyle linkStyle = myWorkbook.createCellStyle();

			// XSSFHyperlink link = (XSSFHyperlink)
			// helper.createHyperlink(Hyperlink.LINK_URL);
			// link.setAddress("http://www.geeksforgeeks.com/");
			// Cell.setHyperlink((XSSFHyperlink) link);
			// Cell.setCellStyle(linkStyle);

			// XSSFWorkbook wb = new XSSFWorkbook();
			// XSSFHyperlink link =
			// wb.getCreationHelper().createHyperlink(HyperlinkType.URL);
			// XSSFCellStyle hlinkstyle = wb.createCellStyle();
			// XSSFFont hlinkfont = wb.createFont();
			// hlinkfont.setUnderline(XSSFFont.U_SINGLE);
			// hlinkfont.setColor(IndexedColors.BLUE.index);
			// hlinkstyle.setFont(hlinkfont);
			// link.setAddress("http://www.google.de/");
			//
			// Cell.setHyperlink(link);
			// Cell.setCellStyle(hlinkstyle); // <-- make it look like link
			// Cell.setCellValue(link.getAddress()); // <-- important

			// Cell.setCellStyle(HyperLinkType.Url);

		} else {
			Cell.setCellValue(str);
		}
	}

	public void RowWriter(Map<Integer, List<String>> mapGetArrays) {

		for (Entry<Integer, List<String>> entry : mapGetArrays.entrySet()) {
			// Integer key = entry.getKey();
			List<String> genericItemList = entry.getValue();

			RowSubWriter(genericItemList);

			// for (String item : genericItemList) {
			// System.out.println("key = " + key + " and item = " + item);
			// }
		}
	}

	@SuppressWarnings("unused")
	public void RowSubWriter(List<String> tempArrayList) {
		String pre = "\n";
		StringBuilder sbTempArrayList = new StringBuilder();
		int numTempArrayList = tempArrayList.size();
		if (numTempArrayList > 0) {

			for (int i = 0; i < numTempArrayList; i++) {

				sbTempArrayList.append(pre).append(tempArrayList.get(i));

				String[] bits = tempArrayList.get(i).split("╧");
				String tempTitle = bits[0];
				String tempValue = bits[bits.length - 1];

				if (tempTitle.contains("BROKENLIN")) {
					System.out.println("New Value => " + tempValue);
				}

				firstRow = ExcelWSheet.getFirstRowNum();
				lastRow = ExcelWSheet.getLastRowNum();
				System.out.println("Start isValueInserted=> " + isValueInserted);
				if (i == 0 && !isSameRow) {
					isSameRow = true;
					temp_LastRow = lastRow;
				}

				if (i < numTempArrayList && i < 1) {

					fixed_LastRow = temp_LastRow;
					// temp_NewCounterRow = temp_LastRow;

				} else if (i >= 1 && i < numTempArrayList) {
					fixed_LastRow = temp_NewCounterRow;
				}

				colNamesRow = ExcelWSheet.getRow(firstRow);
				if (colNamesRow != null) {
					firstCol = colNamesRow.getFirstCellNum();
					lastColP1 = colNamesRow.getLastCellNum();
				}

				boolean isColumnNameMatched = false;
				int l = 0;

				for (int c = firstCol; c < lastColP1; c++) {
					Cell cell = colNamesRow.getCell(c);
					// l = c;
					String columnName = dataFormatter.formatCellValue(cell);
					if (columnName.equalsIgnoreCase(tempTitle)) {
						isColumnNameMatched = true;
						l = c;
					}
				}

				for (int r = fixed_LastRow + 1; r <= fixed_LastRow + numTempArrayList; r++) {
					Vector<String> cells = new Vector<String>();
					Row row = ExcelWSheet.getRow(r);
					if (row == null) {
						row = ExcelWSheet.createRow(r);
					}

					if (firstRow == 0 && lastColP1 == 0) {
						setCellValueAt(tempTitle, 0, lastColP1);
						setCellValueAt(tempValue, r, lastColP1);
						break;
					}

					for (int c = firstCol; c < firstCol + 1; c++) {
						Cell cell = row.getCell(c);
						String cellValue = dataFormatter.formatCellValue(cell);
						cells.add(cellValue);
						if (c == 0) {
							String rowName = dataFormatter.formatCellValue(cell);
							this.rowNames.add(rowName);
						}

						if (isColumnNameMatched) {
							// && cell != null

							// r++;
							setCellValueAt(tempValue, r, l);
							isValueInserted = true;

							temp_NewCounterRow = r++;

							// fixed_LastRow = r++;
							break;
						} else {
							setCellValueAt(tempTitle, 0, lastColP1);
							setCellValueAt(tempValue, r, lastColP1);
							break;
						}
					}
					this.data.add(cells);
					break;
				}
			}
		}

		// sbMateSpecLink.append(pre).append(mapGetArrays.get("mateSpecLinkList").get(numTempArrayList
		// - 1));
	}

	public int getColumnCount() {
		return this.columnNames.size();
	}

	public int getRowCount() {
		return this.data.size();
	}

	public String getColumnName(int columnIndex) {
		return this.columnNames.get(columnIndex);
	}

	public String getValueAt(int rowIndex, int columnIndex) {
		return this.data.get(rowIndex).get(columnIndex);
	}

	@SuppressWarnings("rawtypes")
	public Vector getColumnNames() {
		return this.columnNames;
	}

	@SuppressWarnings("rawtypes")
	public Vector getRowNames() {
		return this.rowNames;
	}

	@SuppressWarnings("rawtypes")
	public Vector getData() {
		return this.data;
	}

	// More getters and setters...

}
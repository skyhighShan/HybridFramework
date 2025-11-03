package Utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.google.common.collect.Table.Cell;

public class ExcelUtils {
	private Workbook workbook;
	private org.apache.poi.ss.usermodel.Sheet sheet;

	public ExcelUtils(String excelPath, String sheetName) throws IOException {
		FileInputStream fis = new FileInputStream(excelPath);
		workbook = new XSSFWorkbook(fis);
		sheet = workbook.getSheet(sheetName);
	}

	public int getRowCount() {
		return sheet.getLastRowNum();
	}

	public int getColumnCount() {
		return sheet.getRow(0).getLastCellNum();
	}

	public String getCellData(int rowNum, int colNum) {
		org.apache.poi.ss.usermodel.Cell cell = sheet.getRow(rowNum).getCell(colNum);
		DataFormatter formatter = new DataFormatter(); // handles numeric & string
		return formatter.formatCellValue(cell);
	}

	public Object[][] getSheetData() {
		int rowCount = getRowCount();
		int colCount = getColumnCount();

		Object[][] data = new Object[rowCount][colCount];

		for (int i = 1; i <= rowCount; i++) {
			for (int j = 0; j < colCount; j++) {
				data[i - 1][j] = getCellData(i, j);
			}
		}
		return data;
	}

	public void close() throws IOException {
		workbook.close();

	}
}
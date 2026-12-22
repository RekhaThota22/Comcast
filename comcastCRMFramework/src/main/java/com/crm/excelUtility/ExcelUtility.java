package com.crm.excelUtility;

import java.io.FileInputStream;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcelFile(String sheetNum, int rowNum, int cellNum) throws Exception {
		FileInputStream fi = new FileInputStream("./testData/TestDataAlongWithProdsAndVendors.xlsx");
		String cellData = "";
		Workbook wb = WorkbookFactory.create(fi);
		Sheet sh = wb.getSheet(sheetNum);
		Row row = sh.getRow(rowNum);
		cellData = row.getCell(cellNum).toString();
		return cellData;

	}
}

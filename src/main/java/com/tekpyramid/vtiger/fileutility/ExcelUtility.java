package com.tekpyramid.vtiger.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	// To Read the data from excel
	String path = "./TestData/ReadDataBasedOnCondition.xlsx";
	public String getDataFromExcel(String sheetname, int rownum, int cellnum) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Cell cel = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum);
		String data = cel.toString();
		wb.close();
		return data;
	}
	
	// To write the data back to excel
	public void WriteDataBackToExcel(String sheetname, int rownum, int cellnum ,String data) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		Cell cel = wb.getSheet(sheetname).getRow(rownum).createCell(cellnum);
		cel.setCellType(CellType.STRING);
		cel.setCellValue(data);
		FileOutputStream fos = new FileOutputStream(path);
		wb.write(fos);
		wb.close();
}
	public int getRowNum(String sheetname) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		int rowcount = wb.getSheet(sheetname).getLastRowNum();
		return rowcount;
	}
}

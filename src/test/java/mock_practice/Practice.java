package mock_practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Practice {

	public void properties() throws IOException {
		// Properties Files
		FileInputStream fis = new FileInputStream("./TestData/Commendata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		System.out.println(BROWSER);
	}
	
	// Excel File
	public void excel() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./TestData/ReadDataBasedOnCondition.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
	 	String data = wb.getSheet("Sheet1").getRow(1).getCell(1).toString();
	 	System.out.println(data);	
	}
	
	// To Read multiple data from excel
	public void readMultipleData() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./TestData/ReadDataBasedOnCondition.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh =  sh = wb.getSheet("Sheet1");
	 	int rowcount = sh.getLastRowNum();
	 	
	 	for(int i=0;i<rowcount;i++) {
	 		Cell zerocell = sh.getRow(i).getCell(0);
	 		Cell firstcell = sh.getRow(i).getCell(1);
	 		Cell secondcell = sh.getRow(i).getCell(2);
	 		Cell thirdcell = sh.getRow(i).getCell(3);
	 		
	 		System.out.print(zerocell+" "+firstcell+" "+secondcell+" "+thirdcell);
	 	}
	}
	
	
	
	
	
	
	
	
	
	
}

package practisedatadriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadnumricDatatest {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		
		 FileInputStream fi = new FileInputStream("src/test/resources/selenium resource (5).xlsx");
				 
				Workbook wb = WorkbookFactory.create(fi);
		                Sheet sh = wb.getSheet("Sheet1");
		               Cell cel = sh.getRow(1).getCell(2);
		                DataFormatter format = new DataFormatter();
		                  String value = format.formatCellValue(cel);
		                  
		                  System.out.println(value);

	}

}

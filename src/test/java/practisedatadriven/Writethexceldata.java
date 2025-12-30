package practisedatadriven;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Writethexceldata {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		      FileInputStream fi = new FileInputStream("./src/test/resources/selenium resource (4).xlsx");
		    		Workbook wb = WorkbookFactory.create(fi);
		                Sheet sh = wb.getSheet("Sheet1");
		              Row row = sh.getRow(1);
		                Cell cel = row.createCell(1);
		                cel.setCellValue("20");
//		                    sh.getRow(0);
//		                    row.createCell(1);
//		                    cel.setCellValue("20");
		                FileOutputStream fos = new FileOutputStream("./src/test/resources/selenium resource (4).xlsx");
		                wb.write(fos);
		                wb.close();
		                		
		                		

	}

}

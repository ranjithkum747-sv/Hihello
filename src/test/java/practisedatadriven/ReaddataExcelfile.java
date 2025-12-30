package practisedatadriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReaddataExcelfile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fi = new FileInputStream("./src/test/resources/selenium resource.xlsx");
		
		Workbook f=WorkbookFactory.create(fi);
		     Sheet sh = f.getSheet("Sheet1");
		         Row row = sh.getRow(0);
		             Cell cd = row.getCell(0);
		           String mr = cd.getStringCellValue();
		           String mg = row.getCell(1).getStringCellValue();
		           
		           System.out.println(mr+" "+mg);


	}

}

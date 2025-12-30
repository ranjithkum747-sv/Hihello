package practisedatadriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReaddataExcelmulrow {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		        FileInputStream fi = new FileInputStream("src/test/resources/selenium resource (2).xlsx");
                        Workbook wb = WorkbookFactory.create(fi);
                         Sheet sh = wb.getSheet("Sheet1");
                        //get total no of rows
                        
                        int lastrow = sh.getLastRowNum();
                        
                       // apply for  loop to read all data
                        
                        for(int i =0; i<lastrow; i++) {
                        	String name = sh.getRow(i).getCell(0).getStringCellValue();
                        	String location = sh.getRow(i).getCell(1).getStringCellValue();
                        	
                        	System.out.print(name+"  ");
                        	System.out.println(location);
                        }
	}

}

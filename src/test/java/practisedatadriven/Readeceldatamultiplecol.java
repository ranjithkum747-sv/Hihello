package practisedatadriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Readeceldatamultiplecol {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fi = new FileInputStream("./src/test/resources/selenium resource (3).xlsx");

		Workbook wb = WorkbookFactory.create(fi);
		Sheet sh = wb.getSheet("Sheet1");

		int lastrow = sh.getLastRowNum();
		int lastcell = sh.getRow(0).getLastCellNum();

		//apply for loop to read all the data

		for(int i=0; i<=lastrow; i++) {

			for(int j=0; j<lastcell; j++) {

				String value = sh.getRow(i).getCell(j).getStringCellValue();
				System.out.print(value+" ");
			}
			System.out.println();
		}

	}

}

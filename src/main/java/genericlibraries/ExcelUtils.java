package genericlibraries;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {
	
	
	public String readDataFromExcel(String sheetName,int rowNo,int celNO ) throws EncryptedDocumentException, IOException {
		
		FileInputStream fi = new  FileInputStream(IPathConstants.excelPath);
		 
		     Workbook wb = WorkbookFactory.create(fi);
		     
		    Sheet sh = wb.getSheet(sheetName);
		      String value = sh.getRow(rowNo).getCell(celNO).getStringCellValue();
			  return value;
		 
	}
	public  ArrayList<String> readMultipleDataFromExcel(String sheetName) throws EncryptedDocumentException, IOException
	{
		FileInputStream fi = new  FileInputStream(IPathConstants.excelPath);
		 
	     Workbook wb = WorkbookFactory.create(fi);
	     
	    Sheet sh = wb.getSheet(sheetName);
	    int rowCount= sh.getLastRowNum();
	    int celCount =sh.getRow(0).getLastCellNum();
	    
	       ArrayList<String> list = new ArrayList<String>();
	       
	       for(int i=0; i<=rowCount; i++) {
	    	   
	    	   
	    	   for(int j=0; j<celCount; j++) {
	    		   
	    		  String value = sh.getRow(i).getCell(j).getStringCellValue();
	    		  
	    		  list.add(value);
	    	   }
	       }
	       
	    
	    return list;
	    		
	}
	    public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException
	    {
	    	FileInputStream fi = new  FileInputStream(IPathConstants.excelPath);
			 
		     Workbook wb = WorkbookFactory.create(fi);
		     
		    Sheet sh = wb.getSheet(sheetName);
		    
		    int rowCount = sh.getLastRowNum();
		    return rowCount;
	    }
	    public int getCellCount(String sheetName) throws EncryptedDocumentException, IOException
	    {
	    	FileInputStream fi = new  FileInputStream(IPathConstants.excelPath);
			 
		     Workbook wb = WorkbookFactory.create(fi);
		     
		    Sheet sh = wb.getSheet(sheetName);
		    
		    int rowCount = sh.getLastRowNum();
		    return rowCount;
	    }
		
	public void  writeDataIntoExcel(String sheetName, String value) throws EncryptedDocumentException, IOException {
		
		FileInputStream fi = new  FileInputStream(IPathConstants.excelPath);
		 
	     Workbook wb = WorkbookFactory.create(fi);
	     
	    Sheet sh = wb.getSheet(sheetName);
	     Row row = sh.getRow(0);
	   Cell cel = row.createCell(0);
	   
	   cel.setCellType(CellType.STRING);
	   cel.setCellValue(value);
	       FileOutputStream fos = new FileOutputStream(IPathConstants.excelPath);
	       
	       wb.write(fos);
	       wb.close();
	}
		
	

}

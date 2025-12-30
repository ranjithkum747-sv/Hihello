package genericlibraries;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtils {
	
	/**
	 * this method is used to read data from property  file
	 * @author Anbuit002
	 * @param key
	 * @return
	 * @throws IOException
	 */
	
	
	public String readDataFromPropretyFile(String key) throws IOException
	
	{
		
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\common.properties");
		
		Properties pojec = new Properties();
		
		    pojec.load(fis);
		    
		    String value = pojec.getProperty(key);
		    
		    return value;

		    		
		
		
		
	}

}

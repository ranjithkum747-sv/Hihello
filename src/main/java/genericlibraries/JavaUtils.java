package genericlibraries;


import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.Date;
import java.util.Random;

public class JavaUtils {
	
	
	public int getRandomNo()
	
	{
		Random  ran = new Random();
		
		int random = ran .nextInt(1000);
		
		return random;
		
	}
	
	public  String  systemDate()
	{
		
		LocalDate date =LocalDate.now();
		   DateTimeFormatter    d = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		      
		String systemDate = d.format(date);
		
		return systemDate;
	}
	
	public  String sysDate() 
	{
		Date date = new Date();
		
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyy HH-mm-ss");
		
		String  systemDateInFormate= sim.format(date);
		return systemDateInFormate;
	}
		
		public String futureDateIntermsofMonths(long futureMon)
		{
			LocalDate date = LocalDate.now();
			LocalDate future = date.plusMonths(futureMon);
		
			DateTimeFormatter d =DateTimeFormatter.ofPattern("dd-MM-yyyy");
			String futuremonth = d.format(future);
			return futuremonth;
		}
		
	
}

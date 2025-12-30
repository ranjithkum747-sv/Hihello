package PracticeTestng;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReaddatafromXmlTest {
	
	@Test
	
         public void readXmlfile(XmlTest test) {
		
		System.out.println(test.getParameter("browser"));
		System.out.println(test.getParameter("url"));
		System.out.println(test.getParameter("username"));
		System.out.println(test.getParameter("password"));
	}
}

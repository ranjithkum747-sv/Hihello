package genericlibraries;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryImplementionClass implements IRetryAnalyzer{
	
	int intialCount=0;
	int reytryLimit=4;

	@Override
	public boolean retry(ITestResult result) {
		
		if(intialCount<reytryLimit)
		{b 
			intialCount++;
			return true;
		}
		
		
		return false;
	}

}

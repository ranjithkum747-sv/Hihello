package genericlibraries;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListnerImplementingClass implements ITestListener{
	
	ExtentReports report;
	ExtentTest test;
	//parrel execution
	public static ThreadLocal<ExtentTest> extentTest=new ThreadLocal<ExtentTest>();
	@Override
	public void onTestStart(ITestResult result) 
	{
		       String methodname = result.getMethod().getMethodName();
		       test= report.createTest(methodname);
		       extentTest.set(test);
		       extentTest.get().log(Status.INFO,"<b>"+methodname+"----->Execution satrts</b>");
		       
	}
	@Override
	public void onTestSuccess(ITestResult result)
	{
	String methodName = result.getMethod().getMethodName();
	extentTest.get().log(Status.PASS,"<b>"+methodName+"--->PASSED</b>");
	}

	@Override
	public void onTestFailure(ITestResult result)
	{
	String methodName = result.getMethod().getMethodName();
	String fileName = methodName+new JavaUtils().sysDate();
	try
	{
	String filepath = ".\\Screenshot\\"+fileName+".png";
	TakesScreenshot ts=(TakesScreenshot) BaseClass.sdriver;
	File src = ts.getScreenshotAs(OutputType.FILE);
	File dst = new File(filepath);


    FileUtils.copyFile(src, dst);
	String path = dst.getAbsolutePath();
	extentTest.get().addScreenCaptureFromPath(path);//attaching failed SS into the the extent Report
	}
	catch(IOException e)
	{
	e.printStackTrace();
	}

	extentTest.get().log(Status.FAIL, result.getThrowable());
	extentTest.get().log(Status.FAIL,"<i>"+methodName+"--->FAILED</i>");
	}

	@Override
	public void onTestSkipped(ITestResult result)
	{
	String methodName = result.getMethod().getMethodName();
	extentTest.get().log(Status.SKIP,"<b>"+methodName+"--->SKIPPED</b>");
	}

	@Override
	public void onStart(ITestContext context)
	{
	ExtentSparkReporter htmlreport = new ExtentSparkReporter(".\\ExtentReport\\Report"+new JavaUtils().sysDate()+".html");
	htmlreport.config().setDocumentTitle("TestReport");
	htmlreport.config().setTheme(Theme.STANDARD);
	htmlreport.config().setReportName("VTiger");

	report=new ExtentReports();
	report.attachReporter(htmlreport);
	report.setSystemInfo("base_browser", "chrome");
	report.setSystemInfo("base_platform", "windows");
	report.setSystemInfo("base_url", "http://localhost:8888");
	report.setSystemInfo("ReporterName", "Ranjith");
	}

	@Override
	public void onFinish(ITestContext context)
	{
	report.flush();
	}

	
	
	
	
	
	
	

}

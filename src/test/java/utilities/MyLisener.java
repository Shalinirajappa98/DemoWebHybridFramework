package utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import baseclass.Baseclass;



public class MyLisener implements ISuiteListener,ITestListener{
	ExtentReports extend;
	ExtentTest test;
	@Override
    public void onStart(ISuite suite)
    {
    	 ExtentSparkReporter spark=new  ExtentSparkReporter("./AdvancedReport/demo.html");
    	extend=new ExtentReports();
    	extend.attachReporter(spark);
    	Reporter.log(suite.getName()+"has started execution",true);
    	 
    }
	@Override
    public void onTestStart(ITestResult result) {
    	Reporter.log(result.getName()+"has started execution",true);
    	test=extend.createTest(result.getName());
    }
	@Override
     public void onTestSuccess(ITestResult result) {
		  test.log(Status.PASS, result.getName()+"started");
    }
	@Override
     public void onTestSkipped(ITestResult result) {
		  test.log(Status.SKIP,result.getName() +"Test skipped");
     }
	@Override
     public void onTestFailure(ITestResult result) {
		  test.log(Status.FAIL,result.getName() +"Test failed");
		  TakesScreenshot ts=(TakesScreenshot)Baseclass.sdriver;
		  File path=ts.getScreenshotAs(OutputType.FILE);
		  File ss=new File("./screenshot/demo.png");
		  try {
			FileHandler.copy(path, ss);
			test.addScreenCaptureFromPath(ss.getAbsolutePath());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
     }
	@Override
     public void onFinish(ISuite suite) {
     	extend.flush();
     	Reporter.log(suite.getName()+"has completed execution",true);
     }
     
}

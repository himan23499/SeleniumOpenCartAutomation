package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.mail.DataSourceResolver;
import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener{

	ExtentSparkReporter reporter;
	ExtentReports extents;
	ExtentTest test;
	String repname;
	public void onStart(ITestContext context) {
		String sd=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repname="Test-Report-"+sd+".html";
	    reporter =new ExtentSparkReporter(".\\reports\\"+repname);
	    
	    reporter.config().setDocumentTitle("Opencart Automation Report");
	    reporter.config().setReportName("Opencart Functional Testing");
	    reporter.config().setTheme(Theme.DARK);
	    
	    extents=new ExtentReports();
	    extents.attachReporter(reporter);
	    
	    extents.setSystemInfo("Application","Opencart");
	    extents.setSystemInfo("Module","Admin");
	    extents.setSystemInfo("Sub Module","Customers");
	    extents.setSystemInfo("User",System.getProperty("user.name"));
	    extents.setSystemInfo("Environment","QA");
	    
	    String browser=context.getCurrentXmlTest().getParameter("browser");
	    extents.setSystemInfo("browser", browser);
	    
	    String os=context.getCurrentXmlTest().getParameter("os");
	    extents.setSystemInfo("os", os);
	    
	    List<String> groups=context.getCurrentXmlTest().getIncludedGroups();
	    if(!groups.isEmpty()) {
	    	extents.setSystemInfo("groups", groups.toString());
	    }
	  }
	
//	public void onTestStart(ITestResult result) {
//	    test=extents.createTest(result.getName());
//	    test.log(Status.INFO, "Test Execution Started");
//	  }
	
	public void onTestSuccess(ITestResult result) {
		test=extents.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
	    test.log(Status.PASS, "Test Execution Successful"+result.getName());
	  }
	
	public void onTestFailure(ITestResult result) {
		test=extents.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
	    test.log(Status.FAIL, "Test Execution Failed"+result.getName());
	    test.log(Status.INFO,"Test Execution Failed Due to-: "+result.getThrowable().getMessage() );
	    try {
	    	
	    	String path=new BaseClass().capturScreenshot(result.getName());
	    	test.addScreenCaptureFromPath(path);
	    }catch(Exception e1) {
	    	e1.printStackTrace();
	    }
		  }
	 public void onTestSkipped(ITestResult result) {
		 test=extents.createTest(result.getTestClass().getName());
		 test.assignCategory(result.getMethod().getGroups());
		    test.log(Status.SKIP, "Test Execution Skipped"+result.getName());
		    test.log(Status.INFO,"Test Execution Failed Due to-: "+result.getThrowable().getMessage() );
		  }
	 public void onFinish(ITestContext context) {
		    extents.flush();
		    String extentReportPath=System.getProperty("user.dir")+"\\reports\\"+repname;
		    
		    File reportPath=new File(extentReportPath);
		    
		    try {
		    	Desktop.getDesktop().browse(reportPath.toURI());
		    }catch(IOException e) {
		    	e.printStackTrace();
		    }
		    
		    try {
		    	  File file = new File(extentReportPath);
		    	    URL url = file.toURI().toURL();

		    	ImageHtmlEmail email=new ImageHtmlEmail();
		    	email.setDataSourceResolver(new DataSourceUrlResolver(url));
		    	email.setHostName("smtp.googlemail.com");
		    	email.setSmtpPort(465);
		    	email.setAuthenticator(new DefaultAuthenticator("himanshupatil517@gmail.com","HIdipa499"));
		    	email.setSSLOnConnect(true);
		    	email.setFrom("himanshupatil517@gmail.com");
		    	email.setSubject("Test Report...");
		    	email.setMsg("PFA Test Reports.....");
		    	email.addTo("himanshupatil23499@gmail.com");
		    	email.attach(url,"Extent reports","Pls Check Report");
		    	email.send();
		    }catch(Exception e) {
		    	e.printStackTrace();
		    }
		  }
}

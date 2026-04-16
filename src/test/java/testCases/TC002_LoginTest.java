package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{

	@Test(groups= {"regression","master"})
	public void verify_Login() {
		try {
		logger.info("****** Starting TC002_LoginTest ********");
		HomePage homepage=new HomePage(driver);
		homepage.clckMyAccount();
		homepage.clckLogin();
		
		LoginPage login=new LoginPage(driver);
		login.setEmail(p.getProperty("username"));
		login.setPassword(p.getProperty("password"));
		login.clickLogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.verifyLoginSuccessful();
		Assert.assertEquals(targetPage, true,"Test Failed");
		}catch(Exception e) {
			logger.error("Test Failed");
			logger.debug("Test Debug Logs");
			Assert.fail();
		}
		
		logger.info("******** TC002_LoginTest Execution Finished *********");
	}
}

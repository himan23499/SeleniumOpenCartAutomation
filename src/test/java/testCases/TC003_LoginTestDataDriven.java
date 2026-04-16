package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginTestDataDriven extends BaseClass {

	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="DataDriven")
	public void verify_loginDDT(String username,String password,String result) {
		try {
			logger.info("****** Starting TC003_LoginTestDataDriven ********");
			HomePage homepage=new HomePage(driver);
			homepage.clckMyAccount();
			homepage.clckLogin();
			
			LoginPage login=new LoginPage(driver);
			login.setEmail(username);
			login.setPassword(password);
			login.clickLogin();
			
			MyAccountPage macc=new MyAccountPage(driver);
			boolean targetPage=macc.verifyLoginSuccessful();
			if(result.equalsIgnoreCase("valid")) {
				if(targetPage==true) {
					macc.clickLogout();
					Assert.assertTrue(true);
				}else {
					Assert.assertTrue(false);
				}
			}
			
			if(result.equalsIgnoreCase("invalid")) {
				if(targetPage==true) {
					macc.clickLogout();
					Assert.assertTrue(false);
				}else {
					Assert.assertTrue(true);
				}
			}
			}catch(Exception e) {
				logger.error("Test Failed");
				logger.debug("Test Debug Logs");
				Assert.fail();
			}
			
			logger.info("******** TC003_LoginTestDataDriven Execution Finished *********");
	}
}

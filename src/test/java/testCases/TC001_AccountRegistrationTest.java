package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{

	
	
	@Test(groups= {"sanity","master"})
	public void verify_account_registration() throws InterruptedException {
		logger.info("******** Starting TC001_AccountRegirstrationPage *********");
		try {
		HomePage home=new HomePage(driver);
		home.clckMyAccount();
		logger.info("Clicked On My Account");
		home.clckRegister();
		logger.info("Clicked On Register");
		AccountRegistrationPage regPage=new AccountRegistrationPage(driver);
		
		logger.info("Providing Customer Details....");
		regPage.setFirstName(randomString());
		regPage.setLastName(randomString());
		regPage.setEmail(randomString()+"@gmail.com");
		regPage.setTelephone("8593858273");
		String password=randomAlphaNumeric();
		regPage.setPassword(password);
		regPage.setConfirmPassword(password);
		regPage.setPrivacyPolicy();
		regPage.clickContinue();
		logger.info("Validating Registration Confirmation Message");
		String confirmMsg=regPage.getConfirmationMessage();
		if(confirmMsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}else {
			logger.error("Test Failed");
			logger.debug("Debug logs");
		}
		Assert.assertEquals(confirmMsg,"Your Account Has Been Created!");
		}catch(Exception e) {
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.fail();
		}
		
		logger.info("******* Finished TC001_AccountRegirstrationPage *********");
	}
	
		
}

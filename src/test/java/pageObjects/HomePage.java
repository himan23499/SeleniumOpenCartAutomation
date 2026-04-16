package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	WebDriver driver;
	public HomePage(WebDriver driver){
		super(driver);
	}
	
	@FindBy(xpath="//*[@id='top']//div[2]/ul/li[2]")
	WebElement lnkMyAccount;
	
	@FindBy(xpath="//*[@id='top']//div[2]/ul/li[2]/ul/li[1]")
	WebElement lnkRegister;
	
	@FindBy(xpath="//*[@id='top']//div[2]//li[2]/ul/li[2]")
	WebElement lnkLogin;
	
	public void clckMyAccount() {
		lnkMyAccount.click();
	}
	
	public void clckRegister() {
		lnkRegister.click();
	}
	
	public void clckLogin() {
		lnkLogin.click();
	}
}

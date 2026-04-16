package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
	
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//*[@id='input-firstname']")
	WebElement txtFirstName;
	
	@FindBy(xpath="//*[@id='input-lastname']")
	WebElement txtLastName;
	
	@FindBy(xpath="//*[@id='input-email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//*[@id='input-password']")
	WebElement txtPassword;
	
	@FindBy(xpath="//*[@id='content']/form/div/div/input[1]")
	WebElement chkPolicy;
	
	@FindBy(xpath="//*[@id='content']/form/div/div/input[2]")
	WebElement btnContinue;
	
	@FindBy(xpath="//*[@id='common-success']//h1")
	WebElement msgConfirmation;
	
	@FindBy(xpath="//*[@id='input-telephone']")
	WebElement txtTelephone;
	
	@FindBy(xpath="//*[@id='input-confirm']")
	WebElement txtConfirmPassword;
	public void setFirstName(String fname) {
		txtFirstName.sendKeys(fname);
	}
	public void setLastName(String lname) {
		txtLastName.sendKeys(lname);
	}
	
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}
	public void setTelephone(String number) {
		txtTelephone.sendKeys(number);
	}
	public void setPassword(String password) {
		txtPassword.sendKeys(password);
	}
	public void setConfirmPassword(String cnfmPass) {
		txtConfirmPassword.sendKeys(cnfmPass);
	}
	
	public void setPrivacyPolicy() {
		chkPolicy.click();
	}
	
	public void clickContinue() {
		btnContinue.click();
	}
	
	public String getConfirmationMessage() {
	
		try {
			if(waitForElements(msgConfirmation)) {
				System.out.println(msgConfirmation.getText());
				return msgConfirmation.getText();
			}
			return msgConfirmation.getText();
		}catch(Exception e) {
			return e.getMessage();
		}
	}
}


package pajeObjects;

import org.openqa.selenium.support.FindBy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	
	@FindBy(xpath = "//span[normalize-space()='My Account']")
	WebElement lnkMyAccount;
	
	@FindBy(xpath = "//a[normalize-space()='Login']")
	WebElement login;
	
	
	@FindBy(xpath = "//a[normalize-space()='Register']")
	WebElement lnkRegister;
	
	
	
	public void clickMyAccount() {
		
		lnkMyAccount.click();
	}
	
	
	public void clickRegister() {
		
		lnkRegister.click();
		
	}
	
    public void clickLogin() {
		
		login.click();
		
	}
	
	
	
	
	

}

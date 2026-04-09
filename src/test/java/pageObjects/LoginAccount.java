package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginAccount extends BasePage {
	
	public LoginAccount(WebDriver driver) {
		super(driver);
	}
	
@FindBy(xpath="//input[@id='input-email']")
WebElement emailLink;

@FindBy(xpath="//input[@id='input-password']")
WebElement passwordLink;

@FindBy(xpath="//input[@value='Login']")
WebElement loginLink;

public void clickEmail(String Address) {
	emailLink.sendKeys(Address);
}

public void clickPassword(String pwd) {
	passwordLink.sendKeys(pwd);
}

public void clickLogin() {
	loginLink.click();
}



}

package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount extends BasePage {
	
	public MyAccount(WebDriver driver) {
		super(driver);
		
	}
	
@FindBy(xpath="//span[normalize-space()='My Account']")
WebElement accountLink;

@FindBy(xpath="//a[normalize-space()='Register']")
WebElement registerLink;

@FindBy(xpath="//a[normalize-space()='Login']")
WebElement loginLink;

public void clickMyAccount() {
	accountLink.click();
}

public void clickRegister() {
	registerLink.click();
}

public void ClickLogin() {
	loginLink.click();
}
	
	
	
	
	
	
	

}

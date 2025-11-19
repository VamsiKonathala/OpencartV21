package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
    public HomePage(WebDriver driver) {
    	super(driver);
    }
    
@FindBy(xpath = "//span[normalize-space()='My Account']")
WebElement InkMyAccount;

@FindBy(xpath = "//a[normalize-space()='Register']")
WebElement InkMyRegister;

@FindBy(xpath = "//a[normalize-space()='Login']")
WebElement loginLink;

public void clickMyRegister() {
	InkMyRegister.click();
}
public void clickMyAccount() {
	InkMyAccount.click();
	
}
public void clickLogin() {
	loginLink.click();
}

}

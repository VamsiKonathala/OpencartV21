package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
     public LoginPage(WebDriver driver) {
    	 super(driver);
     }
     
 @FindBy(xpath = "//input[@id='input-email']")
 WebElement emailTextField;
 
 @FindBy(xpath = "//input[@id='input-password']")
 WebElement passwordTextField;
 
 @FindBy(xpath = "//input[@value='Login']")
 WebElement loginBtn;
 
 public void setEmail(String email) {
	 emailTextField.sendKeys(email);
 }
 public void setPassword(String pwd) {
	 passwordTextField.sendKeys(pwd);
 }
 public void clickLogin() {
	 loginBtn.click();
 }
}

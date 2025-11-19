package pageObjects;

//import java.time.Duration;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountRegistrationPage extends BasePage {
  public AccountRegistrationPage(WebDriver driver) {
	  super(driver);
  }
  
@FindBy(xpath = "//input[@id='input-firstname']")
WebElement firstName;

@FindBy(xpath = "//input[@id='input-lastname']")
WebElement lastName;

@FindBy(xpath = "//input[@id='input-email']")
WebElement Email;

@FindBy(xpath = "//input[@id='input-telephone']")
WebElement telePhone;

@FindBy(xpath = "//input[@id='input-password']")
WebElement password;

@FindBy(xpath = "//input[@id='input-confirm']")
WebElement confirmPassword;

@FindBy(xpath = "//input[@name='agree']")
WebElement policyCheckBox;

@FindBy(xpath = "//input[@value='Continue']")
WebElement continueBtn;

@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
WebElement msgConfirmation;

public void setFirstName(String fname) {
	firstName.sendKeys(fname);
}

public void setLastName(String lname) {
	lastName.sendKeys(lname);
}

public void setEmail(String email) {
	Email.sendKeys(email);
}

public void setTelePhone(String tel) {
	telePhone.sendKeys(tel);
}

public void setPassword(String pwd) {
	password.sendKeys(pwd);
}

public void setConfirmPassword(String cpwd) {
	confirmPassword.sendKeys(cpwd);
}

public void setPolicyCheckBox() {
	policyCheckBox.click();
}

public void setContinueBtn() {
	continueBtn.click();
	
	//continueBtn.submit();
	
	/*Actions act= new Actions(driver);
	act.moveToElement(continueBtn).click().perform();
	

	//continueBtn.sendKeys(Keys.RETURN);
	
	JavascriptExecutor js=(JavascriptExecutor) driver;
	js.executeScript("arguments[0].click();",continueBtn);
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
	*/
}
public String getConfirmationMsg() {
	try {
		return msgConfirmation.getText();
		}
	catch (Exception e) {
		return e.getMessage();
	}
}


}

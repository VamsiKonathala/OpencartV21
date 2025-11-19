package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
public MyAccountPage(WebDriver driver) {
	super(driver);     
}
@FindBy(xpath = "//h2[normalize-space()='My Account']")
WebElement myAccPageHeading;

@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
WebElement logoutMyAcc;

public boolean isMyAccountPageExist() {
	try {
		return myAccPageHeading.isDisplayed();
	}
	catch (Exception e) {
		return false;
	}
}
public void clickOnLogout() {
	logoutMyAcc.click();
}

}

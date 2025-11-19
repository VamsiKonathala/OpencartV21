package testCases;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import org.testng.Assert;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;
public class AccountRegistrationTest extends BaseClass {

    
    @Test(groups= {"Regression","Master"})
	public void verify_account_registration() {
    try {
    logger.info("**** Starting AccountRegistrationTest ****");
    HomePage hp=new HomePage(driver);
    hp.clickMyAccount();
    logger.info("Clicked MyAccount");
    hp.clickMyRegister();
    logger.info("Clicked on MyRegistration");
    
    AccountRegistrationPage regPage=new AccountRegistrationPage(driver);
    logger.info("Providing Customer details");
    regPage.setFirstName(randomString().toUpperCase());
    regPage.setLastName(randomString().toUpperCase());
    regPage.setEmail(randomString()+"@gmail.com");
    regPage.setTelePhone(randomNumber());
    
    String Password=randomPass();
    regPage.setPassword(Password);
    regPage.setConfirmPassword(Password);
    
    regPage.setPolicyCheckBox();
    regPage.setContinueBtn();
    
    logger.info("Validating confirmation message");
    String confMsg=regPage.getConfirmationMsg();
    if(confMsg.equals("Your Account Has Been Created!")) {
    Assert.assertTrue(true);
	}
    else{
    	logger.error("Test Failed");
    	logger.debug("Debug logs..");
    	Assert.assertTrue(false);
    }
    }
    catch(Exception e){
    	
    	Assert.fail();
    }
    logger.info("Finished AccountRegistrationTest");
    }
    
}

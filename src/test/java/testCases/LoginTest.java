package testCases;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

import testBase.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class LoginTest extends BaseClass{
	
	@Test(groups= {"Sanity","Master"})
	public void verify_Login_Page() {
		
		logger.info("**** Starting Login Test ****");
		try {
		//Home Page
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		//Login Page
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(prop.getProperty("email"));
		lp.setPassword(prop.getProperty("password"));
		lp.clickLogin();
		//My Account Page
		MyAccountPage macc=new MyAccountPage(driver);
	    boolean targetPage=macc.isMyAccountPageExist();
	    Assert.assertTrue(targetPage);
	    //Assert.assertEquals(targetPage,"target not found");
		}
		catch(Exception e){
			Assert.fail();
		}
		logger.info("**** Login Test Executed Successfully ****");
	}
}
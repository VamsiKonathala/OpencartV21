package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class LoginDDT extends BaseClass{
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups="DataDriven")
	public void verify_loginDDT(String email,String pwd,String exp) {
		    logger.info("**** Starting LoginDDT *****");
		    try {
	        //Home Page
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			//Login Page
			LoginPage lp=new LoginPage(driver);
			lp.setEmail(email);
			lp.setPassword(pwd);
			lp.clickLogin();
			//My Account Page
			MyAccountPage macc=new MyAccountPage(driver);
		    boolean targetPage=macc.isMyAccountPageExist();
		    
		    if(exp.equalsIgnoreCase("Valid")) {
		    	if(targetPage==true) {
		    		macc.clickOnLogout();
		    		Assert.assertTrue(true);
		    	}
		    	else {
		    		Assert.assertTrue(false);
		    	}
		    }
		    else {
		    	 if(targetPage==true) {
		    		 macc.clickOnLogout();
		    		 Assert.assertTrue(false);
		    	 }
		    	 else {
		    		 Assert.assertTrue(true);
		    	 }
		    }
		    }
		    catch(Exception e) {
		    	Assert.fail();
		    }
		    logger.info("**** LoginDDT Executed Succesfully ****");
	}
}

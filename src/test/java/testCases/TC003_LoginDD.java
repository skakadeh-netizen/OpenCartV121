package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pajeObjects.HomePage;
import pajeObjects.LoginPage;
import pajeObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginDD extends BaseClass{
	
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class,groups="DataDriven") //getting dataprovider from different class 
	public void verify_loginDD(String email,String pass,String exp) {
		logger.info("**************Starting TC003_LoginDD ********** ");
		
		try {
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		
		lp.setEmail(email);
		lp.setPwd(pass);
		lp.clickLogin();
		
		//MyAccount
		MyAccountPage ac=new MyAccountPage(driver);
		boolean targetPage=	ac.isMyAccountExists();
		
		if(exp.equalsIgnoreCase("valid")) {
			if(targetPage==true) {
				ac.clickLogout();
				Assert.assertTrue(true);
				
			}
			else {
				Assert.assertTrue(false);
			}		
			
		}
		
		if(exp.equalsIgnoreCase("invalid")) {
			if(targetPage==true) {
				
				ac.clickLogout();
				Assert.assertTrue(false);
				
			}
			else {
				
				Assert.assertTrue(true);
			}		
			
		}
		}
		catch (Exception e) {
			Assert.fail();
		}
		logger.info("**************Finished TC003_LoginDD ********** ");
		
		
	}

}

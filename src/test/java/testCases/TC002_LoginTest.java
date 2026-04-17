package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pajeObjects.HomePage;
import pajeObjects.LoginPage;
import pajeObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups={"Sanity","Master"})
	public void verify_login() {
		logger.info("**************Starting TC002_LoginTest ********** ");
		
		try {
		//HomePage
		HomePage hp=new HomePage(driver);
		
		
		hp.clickMyAccount();
		hp.clickLogin();
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		
		lp.setEmail(p.getProperty("email"));
		lp.setPwd(p.getProperty("pass"));
		lp.clickLogin();
		
		//MyAccount
		MyAccountPage ac=new MyAccountPage(driver);
		
		
		boolean targetPage=	ac.isMyAccountExists();
		
		Assert.assertEquals(targetPage,true,"Login Failed ");
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("**************Finished  TC002_LoginTest ********** ");
	}
	
	
	

}

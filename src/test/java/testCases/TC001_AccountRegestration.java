package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import pajeObjects.AccountRegestrationPage;
import pajeObjects.HomePage;

public class TC001_AccountRegestration extends BaseClass {
	
	

	@Test(groups={"Regression","Master"})
	public void verify_account_regestration() {
		
		logger.info("*********Starting TC001_AccountRegestration ***********");
		
		try {
		HomePage hp = new HomePage(driver);
		
		hp.clickMyAccount();
		hp.clickRegister();
		logger.info("Clicked on Register link ");
		
		AccountRegestrationPage regpage = new AccountRegestrationPage(driver);
		logger.info("Provided Register details  ");
		
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString().toUpperCase()+"@gmail.com");
		String Pass=randomAlphaNumber();
		regpage.setPassword(Pass);
		regpage.setConfirmPassword(Pass);
		regpage.setTelephone(randomNumber());	
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		logger.info("Inserted All Details ");
		
		
		String confmsg= regpage.getConfirmationMsg();
		if (confmsg.equals("Your Account Has Been Created!")) {
			
			Assert.assertTrue(true);
		}
		else {
			
		
			logger.error("Test Failed .....");
			logger.debug("Debug  .....");
			Assert.assertTrue(false);
			
		}
		
		//Assert.assertEquals(confmsg, "Your Account Has Been Created!!!");
		}
		catch (Exception e ) {
			
			Assert.fail();
		}
		logger.info("*********Finished  TC001_AccountRegestration ***********");
	}
		
	

}

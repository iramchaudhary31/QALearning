package Tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import Utils.DataUtil;

public class LoginTest extends BaseTest {
	
	 @Test(dataProvider = "loginData")
	 public void loginTest(String user, String pass) {

	        LoginPage lp = new LoginPage(driver);

	        lp.login(user, pass);

	        System.out.println("Login Successful");
	    }
	 
	   @DataProvider(name = "loginData")
	    public Object[][] testData() throws Exception {

	        return DataUtil.getData();
	    }

}

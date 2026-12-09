package authentication;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import authenticationPage.loginPage;
import baseTest.baseTest;

public class loginTest extends baseTest {

	loginPage lg ;
	@BeforeMethod
	public void setUplg() {
		lg = new loginPage(getDriver(), getWait()); 
	}
	
	@Test(priority = 2)
	public void loginSuccess() throws FileNotFoundException, IOException {
		lg.login(props.getProperty("userLogin"), props.getProperty("passwordLogin"));
		getSoftAssert().assertEquals(lg.lblWc(), "Welcome " + props.getProperty("userLogin"));
		getSoftAssert().assertAll();
		
	}
	@DataProvider(name = "duLieuDangNhap")
	public Object[][] cungCapDuLieu() throws FileNotFoundException, IOException {
		props = new Properties();
		props.load(new FileInputStream("src/test/resources/config.properties"));
	    return new Object[][] {
	        {props.getProperty("userLogin"),  "Admin@1234232",  "Wrong password."  },
	        { "wron43243g@test.com",  "123234",    "User does not exist." },
	        { "",   "User@456",   "Please fill out Username and Password."  },
	        { props.getProperty("userLogin"),   "",   "Please fill out Username and Password."  }
	    };
	}


	
	@Test(priority = 1, dataProvider = "duLieuDangNhap", groups = "abc", enabled=false)
	public void loginNegative(String user, String pass, String expectedMsg) throws FileNotFoundException, IOException {
		lg.login(user, pass);
		getSoftAssert().assertEquals(lg.getTextAlert(), expectedMsg);
		getSoftAssert().assertAll();
	}

}

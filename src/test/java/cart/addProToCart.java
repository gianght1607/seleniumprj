package cart;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import authenticationPage.loginPage;
import baseTest.baseTest;

public class addProToCart extends baseTest {

	loginPage lg;

	@BeforeMethod
	public void setUplg() {
		lg = new loginPage(getDriver(), getWait());
	}

	@Test()
	public void addProToCart() throws FileNotFoundException, IOException {
		lg.login(props.getProperty("userLogin"), props.getProperty("passwordLogin"));

		for (int i = 0; i < 3; i++) {
			try {
				getWait()
						.until(ExpectedConditions
								.elementToBeClickable(By.xpath("//div[@id='tbodyid']/div[1]//h4[@class='card-title']")))
						.click();
				break; // Click thành công thì thoát vòng lặp
			} catch (StaleElementReferenceException e) {
				System.out.println("Stale element, thử lại lần " + (i + 1));
			}
		}

		getWait().until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Add to cart']"))).click();

		String alertMsg = getWait().until(ExpectedConditions.alertIsPresent()).getText();
		getSoftAssert().assertEquals(alertMsg, "Product added.");
		getSoftAssert().assertAll();

	}

}

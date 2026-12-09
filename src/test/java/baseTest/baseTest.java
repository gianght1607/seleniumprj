package baseTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

public class baseTest {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static ThreadLocal<WebDriverWait> wait = new ThreadLocal<>();
	private static ThreadLocal<SoftAssert> softAssert = new ThreadLocal<>();
	protected Properties props;

	public WebDriver getDriver() {
		return driver.get();
	}

	public WebDriverWait getWait() {
		return wait.get();
	}

	public SoftAssert getSoftAssert() {
		return softAssert.get();
	}

	@BeforeMethod()
	public void setUp() throws FileNotFoundException, IOException {
		props = new Properties();
		props.load(new FileInputStream("src/test/resources/config.properties"));

		// Ưu tiên tham số dòng lệnh (-Dbrowser=...), không có thì lấy từ config.properties
		String browser = System.getProperty("browser", props.getProperty("browser"));
		boolean headless = Boolean.parseBoolean(System.getProperty("headless", props.getProperty("headless")));

		switch (browser.toLowerCase()) {
		case "firefox":
			FirefoxOptions ffOptions = new FirefoxOptions();
			if (headless)
				ffOptions.addArguments("--headless");
			driver.set(new FirefoxDriver(ffOptions));
			break;
		case "edge":
			driver.set(new EdgeDriver());
			break;
		case "chrome":
		default:
			ChromeOptions options = new ChromeOptions();
			if (headless) {
				options.addArguments("--headless");
				options.addArguments("--window-size=1920,1080");
			}
			driver.set(new ChromeDriver(options));
			break;
		}

		driver.get().manage().window().maximize();
		wait.set(new WebDriverWait(driver.get(), Duration.ofSeconds(10)));

		softAssert.set(new SoftAssert());
		getDriver().get(props.getProperty("baseUrl"));

	}

	@AfterMethod
	public void tearDown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			// ✅ Đóng alert trước nếu có
			try {
				getDriver().switchTo().alert().dismiss();
			} catch (Exception ignored) {
				// Không có alert thì bỏ qua
			}
			takeScreenshot(result.getName());
		}
		if (getDriver() != null)
			getDriver().quit();
	}

	private void takeScreenshot(String testName) {
		new File("screenshots").mkdirs();
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String filePath = "screenshots/" + testName + "_" + timestamp + ".png";
		System.out.println(">>> Đang lưu vào: " + new File(filePath).getAbsolutePath());
		try {
			// Kiểm tra driver còn sống không
			System.out.println(">>> Driver null? " + (getDriver() == null));

			File src = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
			System.out.println(">>> Chụp xong, đang copy...");

			FileUtils.copyFile(src, new File(filePath));
			System.out.println("📸 Saved: " + filePath);
		} catch (Exception e) {
			System.out.println("❌ Lỗi: " + e.getMessage());
			e.printStackTrace(); // in full stack trace
		}
	}

}
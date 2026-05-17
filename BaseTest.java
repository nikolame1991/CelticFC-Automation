package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public WebDriver driver;

	// Setup method executed before every individual test method
	@BeforeMethod
	public void setUp() {
		// Automatically manages and sets up the correct ChromeDriver binary version
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

		// Setting an implicit wait timeout to allow elements time to poll in the DOM
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();

		// Navigating to the target application under test
		driver.get("https://www.celticfc.com/");
	}

	// Teardown method executed after every individual test method completes
	@AfterMethod
	public void tearDown() {
		// Safely terminates the browser process instance if the driver is initialized
		if (driver != null) {
			driver.quit();
		}
	}
}

package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CelticHomePage {
	WebDriver driver;

	// UI Locators for basic navigation
	By acceptCookies = By.cssSelector(".button.popup__button.popup__button--accept.button--primary-dark.button--small");
	By clickHamburg = By.cssSelector(
			"#__layout > div > div > section.header-container.header-container--transparent-dark.header-container--sticky.header-container--use-global-nav.header-animate-trigger > section > div.primary-nav__wrapper > nav > div.primary-nav__link-right > button.icon-button.icon-button--open.header-menu-button.primary-nav__burger > svg");
	By clickNews = By.cssSelector("#__layout > div > div > nav > div > div > ul.main-nav.blurb > li:nth-child(2) > a");
	By clickFirstTeam = By.cssSelector("#__layout > div > div > main > section > nav > a:nth-child(3)");
	By firstTeamTitle = By.cssSelector("#__layout > div > div > main > section > section > section > h1");
	By logoClickToBack = By.cssSelector(".primary-nav__logo-wrapper a");

	// UI Locators for registration entry paths
	By clickButtonSign = By
			.cssSelector("#__layout > div > nav > div > div.profile-button.global-nav__profile-button > button");
	By displayShowRegisterNow = By
			.cssSelector("#__layout > div > div > section.account-header.account-container > section > div");
	By clickButtonRegister = By.linkText("REGISTER NOW");

	// UI Locators for text input elements
	By checkInputFieldFirstName = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(1) > div:nth-child(1) > div > div > div.v-input__slot > div > input[type=text]");
	By checkInputFieldLastName = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(1) > div:nth-child(2) > div > div > div.v-input__slot > div > input[type=text]");
	By checkInputFieldEmail = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(2) > div > div > div > div.v-input__slot > div > input[type=email]");

	// UI Locators for date component dropdown fields and list values
	By dropDownDay = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(3) > div:nth-child(2) > div > div > div.v-input__slot > div.v-select__slot > div.v-select__selections > input[type=text]");
	By clickDay = By.cssSelector(
			"#app > div.v-menu__content.theme--light.menuable__content__active > div > div > div:nth-child(1)");
	By dropDownMonth = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(3) > div:nth-child(3) > div > div > div.v-input__slot > div.v-select__slot > div.v-select__selections");
	By clickMonth = By.cssSelector(
			"#app > div.v-menu__content.theme--light.menuable__content__active > div > div > div:nth-child(1)");
	By dropDownYear = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(3) > div.flex.xs12.sm4 > div > div > div.v-input__slot > div.v-select__slot > div.v-select__selections");
	By clickYear = By.xpath("//*[@id=\"app\"]/div[1]/div/div/div[20]");

	// UI Locators for password and execution steps
	By inputFieldPassword = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(7) > div:nth-child(1) > div > div > div.v-input__slot > div > input[type=password]");
	By inputFieldConfirmPassword = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(7) > div:nth-child(2) > div > div > div.v-input__slot > div > input[type=password]");
	By clickRegisterAccount = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(15) > button");
	By activationMessage = By.xpath("//*[@id=\"app\"]/div/main/div/main/section/h2");

	// UI Locators for form error state handling
	By clickFirsNameInputField = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(1) > div:nth-child(1) > div > div > div.v-input__slot > div > input[type=text]");
	By clickLastNameInputField = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(1) > div:nth-child(2) > div > div > div.v-input__slot > div > input[type=text]");
	By errorMessageFirstName = By.cssSelector(
			"#app > div.application--wrap > main > div > main > div > div.layout.row.wrap > div > div > form > div:nth-child(1) > div:nth-child(1) > div > div > div.v-text-field__details > div > div > div");

	// Constructor passing driver reference
	public CelticHomePage(WebDriver driver) {
		this.driver = driver;
	}

	public void clickOnCookies() {
		driver.findElement(acceptCookies).click();
	}

	public void hamburgClick() {
		driver.findElement(clickHamburg).click();
	}

	public void newsClick() {
		driver.findElement(clickNews).click();
	}

	public void firstTeam() {
		driver.findElement(clickFirstTeam).click();
	}

	public String getTextTitle() {
		return driver.findElement(firstTeamTitle).getText();
	}

	public void logoClick() {
		driver.findElement(logoClickToBack).click();
	}

	public void buttonSign() {
		driver.findElement(clickButtonSign).click();
	}

	public boolean displayRegister() {
		return driver
				.findElement(By.cssSelector(
						"#__layout > div > div > section.account-header.account-container > section > div"))
				.isDisplayed();
	}

	public void buttonRegister() {
		driver.findElement(clickButtonRegister).click();
	}

	// Action method to clear and populate primary registration input fields
	public void fullLoginForum(String firstName, String lastName, String email) {
		driver.findElement(checkInputFieldFirstName).clear();
		driver.findElement(checkInputFieldFirstName).sendKeys(firstName);

		driver.findElement(checkInputFieldLastName).clear();
		driver.findElement(checkInputFieldLastName).sendKeys(lastName);

		driver.findElement(checkInputFieldEmail).clear();
		driver.findElement(checkInputFieldEmail).sendKeys(email);
	}

	// Opens the 'Day' dropdown using an Explicit Wait and Actions class for
	// stability
	public void openDropDownDay() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(dropDownDay));

		Actions actions = new Actions(driver);
		actions.moveToElement(element).click().perform();
		System.out.println("Clicked on 'Day' dropdown menu");
	}

	// Confirms selection from the 'Day' list component
	public void selectedDayFromList(String day) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(clickDay)).click();
		System.out.println("Selected day option from list: " + day);
	}

	// Opens the 'Month' dropdown menu safely
	public void openDropDownMonth() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement elementMonth = wait.until(ExpectedConditions.elementToBeClickable(dropDownMonth));

		Actions actions = new Actions(driver);
		actions.moveToElement(elementMonth).click().perform();
		System.out.println("Clicked on 'Month' dropdown menu");
	}

	// Confirms selection from the 'Month' list component
	public void selectMonthFromList(String month) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(clickMonth)).click();
		System.out.println("Selected month option from list: " + month);
	}

	// Opens the 'Year' dropdown menu safely
	public void openDropDownYear() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement elementYear = wait.until(ExpectedConditions.elementToBeClickable(dropDownYear));

		Actions actions = new Actions(driver);
		actions.moveToElement(elementYear).click().perform();
		System.out.println("Clicked on 'Year' dropdown menu");
	}

	// Confirms selection from the 'Year' list component using auto-scrolling
	public void selectYearFromList(String year) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(clickYear));

		Actions actions = new Actions(driver);
		actions.moveToElement(element).click().perform();
		System.out.println("Selected year option from list: " + year);
	}

	// Enters password credentials into both respective fields
	public void fullPassword(String loginPassword, String loginPasswordComfird) {
		driver.findElement(inputFieldPassword).clear();
		driver.findElement(inputFieldPassword).sendKeys(loginPassword);

		driver.findElement(inputFieldConfirmPassword).clear();
		driver.findElement(inputFieldConfirmPassword).sendKeys(loginPasswordComfird);
	}

	public void clickRegisterButton() {
		driver.findElement(clickRegisterAccount).click();
		System.out.println("Clicked the final registration submit button");
	}

	// Explicitly waits for the final post-registration success message UI header
	public String getTextMessageActivation() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(activationMessage));
		return element.getText();
	}

	// Selects the first name input field to focus the browser's attention on it
	public void clickFirstNameFieldError() {
		driver.findElement(clickFirsNameInputField).click();
	}

	// Selects the last name input field to force a focus-out (blur event) on the
	// first name field
	public void clickLastNameFieldError() {
		driver.findElement(clickLastNameInputField).click();
	}

	// Explicitly waits for the validation error element to render and returns its
	// text content
	public String getErrorMessageText() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageFirstName));
		return errorElement.getText();
	}

}

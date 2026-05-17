package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CelticHomePage;

public class FirstTest extends BaseTest {

	@Test
	public void openSite() {
		CelticHomePage home = new CelticHomePage(driver);
		home.clickOnCookies();
		System.out.println("Site is open and cookies are resolved");

		home.hamburgClick();
		home.newsClick();
		home.firstTeam();

		String actualTitle = home.getTextTitle();
		String expectedTitle = "FIRST TEAM";

		Assert.assertEquals(actualTitle, expectedTitle, "The title doesn't match!");
		System.out.println("Test successful: Title found -> " + actualTitle);

		home.logoClick();
	}

	@Test
	public void signSite() {
		CelticHomePage home = new CelticHomePage(driver);
		home.clickOnCookies();
		System.out.println("Site is open and cookies are resolved");

		home.buttonSign();

		// Verification feedback for the registration modal visibility state
		if (home.displayRegister()) {
			System.out.println("CONFIRMED: Registration window is visible on screen!");
		} else {
			System.out.println("ERROR: Registration window did not open, check locator!");
		}

		home.buttonRegister();

		// Step 1: Input basic user credentials into the registration form
		home.fullLoginForum("Nikola", "Medan", "nikolamedan1991@gmail.com");

		// Step 2: Interact with dropdowns to select date of birth
		home.openDropDownDay();
		home.selectedDayFromList("1");

		home.openDropDownMonth();
		home.selectMonthFromList("Jan");

		home.openDropDownYear();
		home.selectYearFromList("2008");

		// Step 3: Input and confirm the secure account password
		home.fullPassword("N!k0L@91", "N!k0L@91");

		home.clickRegisterButton();

		/*
		 * String actualMessage = home.getTextMessageActivation(); String
		 * expectedMessage = "Activate Your Digital Account"; *
		 * Assert.assertEquals(actualMessage, expectedMessage,
		 * "Account activation message does not match!");
		 * System.out.println("Success! Activation message found: " + actualMessage);
		 */
	}

	@Test
	public void signSiteError() {
		CelticHomePage home = new CelticHomePage(driver);
		home.clickOnCookies();
		home.buttonSign();
		home.buttonRegister();

		// Simulate Blur / Focus-Out: Click inside the field, then shift focus to
		// trigger validation
		home.clickFirstNameFieldError();
		System.out.println("Click inside First Name input field");

		home.clickLastNameFieldError();
		System.out.println("Click inside Last Name input field to trigger the focus-out event");

		// Fetch the dynamic validation error message from the UI and verify it
		String actualError = home.getErrorMessageText();
		String expectedError = "First name is required";

		Assert.assertEquals(actualError, expectedError, "The red error message for empty first name does not match!");
		System.out.println("Success! Captured UI error validation text: " + actualError);
	}
}

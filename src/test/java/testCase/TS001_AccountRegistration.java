package testCase;

import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TS001_AccountRegistration extends BaseClass {
	public static String registeredEmail; // shared variable
	 public static String registeredPassword;

	@Test(priority = 1)
	public void registrationTest() {
		try {
			HomePage hp = new HomePage(driver);
			hp.selectRegister();
			AccountRegistrationPage regPage = new AccountRegistrationPage(driver);

			// Instead of using excel, generate random test data
			String gender = "Male"; // or "Female"
			String firstName = randomString(); // e.g. "Abcde"
			String lastName = randomString(); // e.g. "Xyzab"
			String email = randomString() + "@gmail.com"; // e.g. "Tuvwz@gmail.com"
			String companyName = randomString() + " Pvt Ltd";
			String password = alphaNumeric(); // e.g. "Abc@123"

			regPage.selectGender(gender);
			regPage.setFirstName(firstName);
			regPage.setLastName(lastName);
			regPage.setEmail(email);
			regPage.setCompanyName(companyName);
			regPage.setPassword(password);
			regPage.setConfirmPassword(password);
			regPage.clickSubmit();

			Assert.assertTrue(regPage.isRegistrationSuccessMessageDisplayed(), "Registration failed with random data");
			TS001_AccountRegistration.registeredEmail = email;
			TS001_AccountRegistration.registeredPassword = password;
			System.out.println("Saved registered credentials -> email: " + email + " password: " + password);
			hp.selectLogout();
		} catch (Exception e) {
			Assert.fail("Exception occurred: " + e.getMessage());
		}
	}


}
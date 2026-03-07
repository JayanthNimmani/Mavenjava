package Demo.Mavenjava;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.DropdownPage;
import pages.DynamicContentPage;
import pages.FileUploadPage;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import utils.RetryFailedTests;
import utils.ScreenshotUtil;

public class UITests extends BaseTest {

	@Test(dataProvider = "loginData", retryAnalyzer = RetryFailedTests.class)
	public void loginTest(String user, String pass) {
		LoginPage login = new LoginPage(driver);
		test.info("username is " + user);
		test.info("password is " + pass);
		login.login(user, pass);
		Assert.assertTrue(login.getSuccessMessage().contains("You logged"));
		ScreenshotUtil.capture(driver, "You logged");
	}

	@DataProvider(name = "loginData")
	public Object[][] data() {
		return new Object[][] { { "tomsmith", "SuperSecretPassword!" } };
	}

	/*
	 * @DataProvider(name = "loginFailure") //public Object[][] data1() { return new
	 * Object[][] { { "abcd", "dog" } }; }
	 */

	@Test(priority = 2)
	public void forgotPasswordTest() {

		ForgotPasswordPage fp = new ForgotPasswordPage(driver);
		// driver.get("https://the-internet.herokuapp.com/forgot_password");
		fp.submitEmail("test@test.com");

		// driver.findElement(By.id("email")).sendKeys("test@test.com");
		// driver.findElement(By.id("form_submit")).click();
		try {
			Assert.assertTrue(driver.findElement(By.tagName("h1")).getText().contains("Internal Server Error"));
			test.info("Forgot Password Response  : " + driver.findElement(By.tagName("h1")).getText());
			// test.addScreenCaptureFromPath(((TakesScreenshot)
			// driver).getScreenshotAs(OutputType.FILE).getPath());
			ScreenshotUtil.capture(driver, "Internal Server Error");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test(priority = 3)
	public void dropdownTest() {
		// driver.get("https://the-internet.herokuapp.com/dropdown");
		DropdownPage dp = new DropdownPage(driver);
		dp.selectOption("Option 2");

		Assert.assertEquals(dp.getSelectedOption(), "Option 2");
		test.info("Dropdown selection  : " + dp.getSelectedOption());
		ScreenshotUtil.capture(driver, "Option selected from dropdown");
	}

	@Test(priority = 4)
	public void fileUploadTest() {
		// driver.get("https://the-internet.herokuapp.com/upload");

		FileUploadPage upload = new FileUploadPage(driver);
		upload.uploadFile(System.getProperty("user.dir") + "/Uploads/file1.txt");

		Assert.assertEquals(upload.getUploadMessage(), "File Uploaded!");
		test.info("file Uploaded :" + upload.getUploadMessage());
		ScreenshotUtil.capture(driver, "File Uploaded");
	}

	@Test(priority = 5)
	public void dynamicContentTest() {
		// driver.get("https://the-internet.herokuapp.com/dynamic_content");

		DynamicContentPage page = new DynamicContentPage(driver);
		page.openDynamicPage();
		String firstText = page.getContentText();

		driver.navigate().refresh();
		String secondText = page.getContentText();

		Assert.assertNotEquals(firstText, secondText);
		test.info("dynamic content first Response  :" + firstText);
		test.info("dynamic content second Response  :" + secondText);
		ScreenshotUtil.capture(driver, "Dynamic content Page");
	}

}

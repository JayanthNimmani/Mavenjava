package Demo.Mavenjava;

import Demo.Mavenjava.BaseTest;
import pages.DropdownPage;
import pages.DynamicContentPage;
import pages.FileUploadPage;
import pages.LoginPage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.*;

public class UITests extends BaseTest {
	ExtentReports extent;
	ExtentTest test;

	@Test(dataProvider = "loginData", retryAnalyzer = RetryFailedTests.class)
	public void loginTest(String user, String pass) {
		extent = ExtentManager.getInstance();
		// driver.get("https://the-internet.herokuapp.com/login");
		test = extent.createTest("abcd");
		LoginPage login = new LoginPage(driver);
		test.info("username is " + user);
		test.info("password is " + pass);
		login.login(user, pass);
		extent.flush();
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
		driver.get("https://the-internet.herokuapp.com/forgot_password");

		driver.findElement(By.id("email")).sendKeys("test@test.com");
		driver.findElement(By.id("form_submit")).click();
		try {
			// Assert.assertEquals(driver.findElement(By.tagName("h1")).getText(),"Internal
			// Server Error");
			Assert.assertTrue(driver.findElement(By.tagName("h1")).getText().contains("Internal Server Error"));
			ScreenshotUtil.capture(driver, "Internal Server Error");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Test(priority = 3)
	public void dropdownTest() {
		driver.get("https://the-internet.herokuapp.com/dropdown");

		DropdownPage dp = new DropdownPage(driver);
		dp.selectOption("Option 2");

		Assert.assertEquals(dp.getSelectedOption(), "Option 2");
		ScreenshotUtil.capture(driver, "Option selected from dropdown");
	}

	@Test(priority = 4)
	public void fileUploadTest() {
		driver.get("https://the-internet.herokuapp.com/upload");

		FileUploadPage upload = new FileUploadPage(driver);
		upload.uploadFile(System.getProperty("user.dir") + "/Uploads/file1.txt");

		Assert.assertEquals(upload.getUploadMessage(), "File Uploaded!");
		ScreenshotUtil.capture(driver, "File Uploaded");
	}

	@Test(priority = 5)
	public void dynamicContentTest() {
		driver.get("https://the-internet.herokuapp.com/dynamic_content");

		DynamicContentPage page = new DynamicContentPage(driver);
		String firstText = page.getContentText();

		driver.navigate().refresh();
		String secondText = page.getContentText();

		Assert.assertNotEquals(firstText, secondText);
		ScreenshotUtil.capture(driver, "Dynamic content Page");
	}

}

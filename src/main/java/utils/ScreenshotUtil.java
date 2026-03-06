package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtil {

	public static void capture(WebDriver driver, String name) {

		try {

			String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

			FileUtils.copyFile(src, new File(System.getProperty("user.dir") + "/screenshots/" + name + "_" + timeStamp + ".png"));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

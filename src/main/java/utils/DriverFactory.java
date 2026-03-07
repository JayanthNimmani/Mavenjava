package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    public static WebDriver drivers;

    public static WebDriver initDriver() {
        WebDriverManager.chromedriver().setup();
        drivers = new ChromeDriver();
        drivers.manage().window().maximize();      
        return drivers;
    }
}

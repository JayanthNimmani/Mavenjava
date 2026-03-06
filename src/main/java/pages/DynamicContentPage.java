package pages;

import org.openqa.selenium.*;

public class DynamicContentPage {

    WebDriver driver;
    By content = By.cssSelector(".large-10");

    public DynamicContentPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getContentText() {
        return driver.findElement(content).getText();
    }
}

package pages;

import org.openqa.selenium.*;

public class FileUploadPage {

    WebDriver driver;

    By uploadInput = By.id("file-upload");
    By uploadBtn = By.id("file-submit");
    By uploadedText = By.tagName("h3");

    public FileUploadPage(WebDriver driver) {
        this.driver = driver;
    }

    public void uploadFile(String path) {
        driver.findElement(uploadInput).sendKeys(path);
        driver.findElement(uploadBtn).click();
    }

    public String getUploadMessage() {
        return driver.findElement(uploadedText).getText();
    }
}

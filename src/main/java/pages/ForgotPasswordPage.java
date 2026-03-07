package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage {

    WebDriver driver;

    By email = By.id("email");
    By submit = By.id("form_submit");
    private By fplink=By.linkText("Forgot Password");

    public ForgotPasswordPage(WebDriver driver){
        this.driver = driver;
    }

    public void submitEmail(String mail){
    	driver.findElement(fplink).click();
        driver.findElement(email).sendKeys(mail);
        driver.findElement(submit).click();
    }
}
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage {

    WebDriver driver;
    By dropdown = By.id("dropdown");
    private By dropdownlink=By.linkText("Dropdown");


    public DropdownPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectOption(String value) {
    	driver.findElement(dropdownlink).click();
        Select select = new Select(driver.findElement(dropdown));
        select.selectByVisibleText(value);
    }

    public String getSelectedOption() {
        Select select = new Select(driver.findElement(dropdown));
        return select.getFirstSelectedOption().getText();
    }
}
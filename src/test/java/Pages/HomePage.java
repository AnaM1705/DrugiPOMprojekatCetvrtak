package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    public WebDriver driver;

    public WebElement elementsMeny;


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }


    public WebElement getElementsMenu() {
        return driver.findElement(By.cssSelector("a[href='/elements']"));
    }

//----------metode
    public void clickElementsMenu(){
        getElementsMenu().click();
    }

}

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementsPage {

    WebDriver driver;
    WebElement webTablesBtn;

    public ElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getWebTablesBtn() {
        return driver.findElement(By.cssSelector("a[href='/webtables']"));
    }

//------------metode
    public void clickWebTablesBtn(){
        getWebTablesBtn().click();
    }
}

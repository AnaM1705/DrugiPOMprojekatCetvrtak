package Test;

import Base.BaseTest;
import Pages.ElementsPage;
import Pages.HomePage;
import Pages.WebTablesPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

public class InsertTableRowTest extends BaseTest {

    String firstName = "Ana";
    String lastName = "Milovanovic";
    String email = "email2@email.com";
    String age = "30";
    String department = "Production";
    String salary = "80000";

    @BeforeClass
            public void setUp(){
        driver = new ChromeDriver();
    }

 @BeforeMethod
 public void pageSetUp(){

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
driver.manage().window().maximize();
driver.navigate().to("https://demoqa.com/");

homePage = new HomePage(driver);
elementsPage = new ElementsPage(driver);
webTablesPage = new WebTablesPage(driver);
 }
 @Test
public void userCanInputTableData() throws InterruptedException {
        Assert.assertTrue(homePage.getElementsMenu().isDisplayed());
        homePage.clickElementsMenu();

        elementsPage.clickWebTablesBtn();
        Assert.assertTrue(elementsPage.getWebTablesBtn().isDisplayed());
        webTablesPage.clickAddBtn();
        webTablesPage.inputFirstName(firstName);
        webTablesPage.inputLasttName(lastName);
        webTablesPage.inputEmailField(email);
        webTablesPage.inputAgeField(age);
        webTablesPage.inputSalaryField(salary);
        webTablesPage.inputDepartmentField(department);
        webTablesPage.getSubmitBtn().isDisplayed();
        webTablesPage.clickSubmitBtn();

        Thread.sleep(3000);

        //asertacije
     Assert.assertTrue(webTablesPage.getWebTablesWrapper().getText().contains(firstName));
     Assert.assertTrue(webTablesPage.getWebTablesWrapper().getText().contains(lastName));
     Assert.assertTrue(webTablesPage.getWebTablesWrapper().getText().contains(email));
     Assert.assertTrue(webTablesPage.getWebTablesWrapper().getText().contains(age));
     Assert.assertTrue(webTablesPage.getWebTablesWrapper().getText().contains(salary));
     Assert.assertTrue(webTablesPage.getWebTablesWrapper().getText().contains(department));


     List<WebElement> listaElemenata = webTablesPage.getWebTablesWrapper().findElements(By.xpath("//*[@id=\"root\"]/div/div/div/div[2]/div[1]/div[2]/table/tbody/tr[1]"));
     System.out.println(listaElemenata);

 }

 @AfterClass
public void tearDown(){
      //  driver.manage().deleteAllCookies();
      //  driver.quit();
 }
}

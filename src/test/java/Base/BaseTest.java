package Base;

import Pages.ElementsPage;
import Pages.HomePage;
import Pages.WebTablesPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
  public WebDriver driver;
  public HomePage homePage;
  public ElementsPage elementsPage;
  public WebTablesPage webTablesPage;

  @BeforeMethod
    public void setUp(){
      WebDriverManager.chromedriver().setup();
  }

}

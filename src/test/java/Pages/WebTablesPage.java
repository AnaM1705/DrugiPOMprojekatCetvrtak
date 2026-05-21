package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WebTablesPage {

    WebDriver driver;
    WebElement addBtn;
    WebElement firstNameField;
    WebElement lastNameField;
    WebElement emailField;
    WebElement ageField;
    WebElement salaryField;
    WebElement departmentField;



    WebElement webTablesWrapper;



    WebElement submitBtn;

    public WebTablesPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getAddBtn() {
        return driver.findElement(By.id("addNewRecordButton"));
    }

    public WebElement getFirstNameField() {
        return driver.findElement(By.id("firstName"));
    }

    public WebElement getLastNameField() {
        return driver.findElement(By.id("lastName"));
    }

    public WebElement getEmailField() {
        return driver.findElement(By.id("userEmail"));
    }

    public WebElement getAgeField() {
        return driver.findElement(By.id("age"));
    }

    public WebElement getSalaryField() {
        return driver.findElement(By.id("salary"));
    }

    public WebElement getDepartmentField() {
        return driver.findElement(By.id("department"));
    }

    public WebElement getSubmitBtn() {
        return driver.findElement(By.id("submit"));
    }

    public WebElement getWebTablesWrapper() {
        return driver.findElement(By.className("web-tables-wrapper"));
    }


    //-----------metode

    public void clickAddBtn(){
        getAddBtn().click();
    }

    public void inputFirstName(String firstname){
        getFirstNameField().clear();
        getFirstNameField().sendKeys(firstname);

    }

    public void inputLasttName(String lastname){
        getLastNameField().clear();
        getLastNameField().sendKeys(lastname);

    }

    public void inputEmailField(String email){
        getEmailField().clear();
        getEmailField().sendKeys(email);
    }
    //age

    public void inputAgeField(String age){
        getAgeField().clear();
        getAgeField().sendKeys(age);
    }

    //salary
    public void inputSalaryField(String salary){
        getSalaryField().clear();
        getSalaryField().sendKeys(salary);
    }

    //department

    public void inputDepartmentField(String department){
        getDepartmentField().clear();
        getDepartmentField().sendKeys(department);
    }

    public void clickSubmitBtn(){
        getSubmitBtn().click();
    }

}

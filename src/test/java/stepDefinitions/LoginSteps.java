package stepDefinitions;
import Utilites.ExcelReader;
import Utilites.LoggerUtil;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.By;
import pageObjects.Loginpage;
import static Utilites.ConfigReader.prop;

public class LoginSteps
{
    Loginpage objlogin = new Loginpage(Hooks.driver);


    @When("User hit the URL")
    public void user_hit_the_url()
    {
        Hooks.driver.get(prop.getProperty("URL"));
        LoggerUtil.info("User hit the URL");
    }

    @Then("Login page should be displayed")
    public void login_page_should_be_displayed() throws InterruptedException
    {
        Thread.sleep(5000);
        Assert.assertEquals(prop.getProperty("Signinpagetitle"), Hooks.driver.getTitle());
        LoggerUtil.info("Login page is displayed");
    }

    @Then("User enters the credentials")
    public void user_enters_the_credentials()
    {
        objlogin.setUsernamefield(prop.getProperty("Username"));
        objlogin.setPasswordfield(prop.getProperty("Password"));
        LoggerUtil.info("Enter the credentials");
    }

    @Then("User hit the Login button")
    public void user_hit_the_login_button() throws InterruptedException {
        objlogin.clicklogin();
        Thread.sleep(5000);
        LoggerUtil.info("Click on Login button");

    }

    @Then("User should be logged into the Website and Home screen should be displayed")
    public void user_should_be_logged_into_the_website_and_home_screen_should_be_displayed()
    {
        Assert.assertEquals(prop.getProperty("DashboardPageTitle"), Hooks.driver.getTitle());
        LoggerUtil.info("Dashboard screen is showing");
    }

    @Given("User enters login data from excel")
    public void user_enters_login_data_from_excel()
    {
        LoggerUtil.info("User is taking data from excel");
        ExcelReader excel = new ExcelReader("F://Selenium-BDD//src//test//resources//TestData//Selenium-Testfile.xlsx", "Sheet1");

        String username = excel.getCellData(1, 0);  // row 1, col 0
        String password = excel.getCellData(1, 1);  // row 1, col 1

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        // Use it in your Selenium code:
        Hooks.driver.findElement(By.id("username")).sendKeys(username);
        Hooks.driver.findElement(By.id("password")).sendKeys(password);
    }

    @When("User clicks on login button")
    public void userClicksOnLoginButton()
    {
        objlogin.clicklogin();
        LoggerUtil.info("Click Login after entering data from excel");
    }

    @Then("User should be logged in")
    public void userShouldBeLoggedIn()
    {
        Assert.assertEquals(prop.getProperty("DashboardPageTitle"), Hooks.driver.getTitle());
        LoggerUtil.info("Dashoboard is showing after login");
    }
}
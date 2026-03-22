package pageObjects;

import Utilites.WaitHelper;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import stepDefinitions.Hooks;

import static Utilites.ConfigReader.prop;

public class Dashboard extends Hooks {

    WebDriver driver;

    public Dashboard(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Dashboard page locators

    @FindBy(xpath = "//div[@class='modal-header flex']//*[name()='svg']")
    private WebElement Closedialog;
    @FindBy(id = "toggle-user")
    private WebElement Usericon;
    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement Logoutoption;

    // Action methods

    public void closedialog() throws InterruptedException {
        Closedialog.click();

    }

    public void clickusericon() throws InterruptedException {
        WaitHelper.explicitwaitbyelementToBeClickable(Usericon, 10).click();

    }
    public void clicklogout() throws InterruptedException {
        WaitHelper.explicitwaitbyelementToBeClickable(Logoutoption, 10).click();

    }
    public void verifyLoginpagetitile() throws InterruptedException {

        Thread.sleep(2000);
        Assert.assertEquals(prop.getProperty("Signinpagetitle"), Hooks.driver.getTitle());
    }

}

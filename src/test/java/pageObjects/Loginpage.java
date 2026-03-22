package pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
    WebDriver driver;

    public Loginpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locators of Login page using Pagefactory
    @FindBy(css = "svg.logo")
    private WebElement LoginpageLogo;
    @FindBy(css = "input#loginform-username")
    private WebElement usernamefield;
    @FindBy(xpath = "//input[@type = 'password']")
    private WebElement passwordfield;
    @FindBy(xpath = "//button[@name = 'login-button']")
    private WebElement signinbutton;
    @FindBy(xpath = "//p[normalize-space()='Incorrect username or password']")
    private WebElement invalidLoginError;
    @FindBy(xpath = "//a[@href='https://www.bluetriangle.com/contact-us']")
    private WebElement createUseraccount;
    @FindBy(xpath = "//small[normalize-space()='Forgot Password?']")
    private WebElement ForgotPasswordlink;
    @FindBy(xpath = "//label[normalize-space()='Stay Logged In']")
    private WebElement StayLoggedIncheckbox;
    @FindBy(xpath = "//div[@class='abcRioButtonContentWrapper']")
    private WebElement GoogleSignInbutton;
    @FindBy(xpath = "//div[@class='pull-left']")
    private WebElement DirectSignOntoggle;
    @FindBy(xpath = "//span[@class='lever']")
    private WebElement DirectSignOnlever;

    //Action methods

    public boolean verifylogo() {
        return LoginpageLogo.isDisplayed();
    }

    public boolean verifyusernamefield() {
        return usernamefield.isDisplayed();
    }

    public boolean verifypasswordfield() {
        return passwordfield.isDisplayed();

    }

    public void setUsernamefield(String username) {
        usernamefield.sendKeys(username);
    }

    public void setPasswordfield(String password) {
        passwordfield.sendKeys(password);
    }

    public void clicklogin() {
        signinbutton.click();
    }
}

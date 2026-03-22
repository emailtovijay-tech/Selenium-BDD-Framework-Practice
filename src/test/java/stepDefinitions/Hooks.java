package stepDefinitions;
import Utilites.ConfigReader;
import Utilites.DriverFactory;
import Utilites.ScreenshotUtils;
import Utilites.WaitHelper;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.IOException;
import static Utilites.ConfigReader.prop;

public class Hooks
{

  public static WebDriver driver;

    @Before
    public void setup() throws IOException
    {
        ConfigReader.loadConfig();
        DriverFactory.browsersetup(prop.getProperty("Browser"));
        driver.manage().window().maximize();
        WaitHelper.implicitwait(10);

    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }

        driver.quit();
    }
}

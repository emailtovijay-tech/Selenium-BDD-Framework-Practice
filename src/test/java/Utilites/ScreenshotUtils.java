package Utilites;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import stepDefinitions.Hooks;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils
{
    public static String takeScreenshot (WebDriver driver, String screnshotname) throws IOException
    {

       String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
       String filename = screnshotname + "_" + timestamp + ".png";

       String screenshotPath = System.getProperty("user.dir") + "/screenshots/" + filename;

        TakesScreenshot ts = (TakesScreenshot) Hooks.driver;
        File source= ts.getScreenshotAs(OutputType.FILE);

        File finaldest = new File(screenshotPath);
        FileUtils.copyFile(source, finaldest);

        System.out.println("Screenshot captured: " + screenshotPath);

        return screenshotPath;


    }


}

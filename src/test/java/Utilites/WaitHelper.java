package Utilites;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import stepDefinitions.Hooks;

import java.time.Duration;

public class WaitHelper {
    static WebDriverWait wait;

    public static void implicitwait(int timeout)
    {
        Hooks.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
    }

    public static WebElement explicitwaitbyvisibilityOfElement(WebElement element, int timeout)
    {
        wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(timeout));
       return wait.until(ExpectedConditions.visibilityOf(element));

    }

    public static WebElement explicitwaitbyelementToBeClickable(WebElement element, int timeout)
    {
        wait = new WebDriverWait(Hooks.driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}


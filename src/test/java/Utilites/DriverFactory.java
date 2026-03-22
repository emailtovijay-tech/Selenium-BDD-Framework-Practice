package Utilites;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import stepDefinitions.Hooks;

public class DriverFactory
{
    public static void browsersetup(String Br)
    {

        if(Br.equals("Chrome"))
        {
            Hooks.driver = new ChromeDriver();
        }
        else if (Br.equalsIgnoreCase("Firefox"))
        {
            Hooks.driver = new FirefoxDriver();
        }
        else if (Br.equalsIgnoreCase("Edge"))
        {
            Hooks.driver = new EdgeDriver();
        }



    }
}

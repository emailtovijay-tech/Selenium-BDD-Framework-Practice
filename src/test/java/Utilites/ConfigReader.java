package Utilites;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader
{
    public static Properties prop;

    public static void loadConfig() throws IOException
    {
        prop = new Properties();
        FileInputStream fl = new FileInputStream("F://Selenium-BDD//src//test//resources//Config.Properties");
        prop.load(fl);
    }

}

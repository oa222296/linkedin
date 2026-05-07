package testc.linkedin_login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class OpenBrowser{

    public static WebDriver open() throws Exception{
    	
        String url = ConfigReader.getValue("url");

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get(url);
        
        driver.manage().window().maximize();

        return driver;
    }
}
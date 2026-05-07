package testc.linkedin_login;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class LogoutTest {

    @Test
    public void logoutTest() throws Exception {

        String email = ConfigReader.getValue("username");
        
        String password = ConfigReader.getValue("password");

        WebDriver driver = OpenBrowser.open();

        LoginPage loginPage = new LoginPage(driver);
        
        loginPage.login(email, password);
        
        Thread.sleep(5000); 

        LogoutPage logoutPage = new LogoutPage(driver);
        
        logoutPage.logout();
        
        String currentUrl = driver.getCurrentUrl();
        assert currentUrl.contains("logout");

        driver.quit();
        
    }
}
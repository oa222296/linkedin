package testc.linkedin_login;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void loginTest() throws Exception {

        String email = ConfigReader.getValue("username");
        
        String password = ConfigReader.getValue("password");

        WebDriver driver = OpenBrowser.open();

        LoginPage loginPage = new LoginPage(driver);
        
        loginPage.login(email, password);
        
        String currentUrl = driver.getCurrentUrl();
        
        assert currentUrl.contains("feed");

    }
}
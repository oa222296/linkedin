package testc.linkedin_login;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest {

    @Test
    public void searchTest() throws Exception {

        String email = ConfigReader.getValue("username");
        String password = ConfigReader.getValue("password");
        String searchName = ConfigReader.getValue("searchName");

        WebDriver driver = OpenBrowser.open();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        Thread.sleep(5000);

        SearchPage searchPage = new SearchPage(driver);

        searchPage.search(searchName);

        boolean found = searchPage.isUserDisplayed(searchName);

        Assert.assertTrue(found);

        Thread.sleep(3000);

        driver.quit();
    }
}
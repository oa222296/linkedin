package testc.linkedin_login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage {

    WebDriver driver;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void search(String name) throws Exception {

        driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]"))
                .sendKeys(name);

        Thread.sleep(3000);

        driver.findElement(By.xpath("//a[contains(.,'See all results')]"))
                .click();

        Thread.sleep(4000);

        driver.findElement(By.xpath("//*[contains(text(),'People')]"))
                .click();
        Thread.sleep(4000);
    }

    public boolean isUserDisplayed(String expectedName) {

        return driver.findElements(
                By.xpath("//a[contains(text(),'" + expectedName + "')]")
        ).size() > 0;
    }
}
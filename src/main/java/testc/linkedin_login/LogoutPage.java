package testc.linkedin_login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage{

    WebDriver driver;

    public LogoutPage(WebDriver driver){
        this.driver = driver;
    }

    public void logout() throws Exception{

        driver.findElement(By.xpath("//span[text()='Me']")).click();


        driver.findElement(By.xpath("//a[contains(@href,'logout')]")).click();
    }
}
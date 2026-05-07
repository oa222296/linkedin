package testc.linkedin_login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage{

    WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void login(String email, String password) {
        driver.findElement(By.id("username")).sendKeys(email);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
}
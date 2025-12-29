package selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class uploadsfilesautomationtestingpractice {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        //single file upload
        driver.findElement(By.id("singleFileInput")).sendKeys("C:\\Users\\VRUSHALI\\OneDrive\\Pictures\\pictures");

        //2/multiple files upload
        driver.findElement(By.id("multipleFilesInput")).sendKeys("C:\\Users\\VRUSHALI\\OneDrive\\Pictures\\pictures");

    }
}

package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverConfig {

    public static WebDriver driver;

    public void loadWebDriver(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
}

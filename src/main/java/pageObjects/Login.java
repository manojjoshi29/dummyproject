package pageObjects;

import factory.BrowserConfigFactory;
import factory.DriverConfig;
import factory.WebElementFactory;
import org.openqa.selenium.WebDriver;
import service.ElementActionHelper;
import service.LocatorHelper;


public class Login extends LocatorHelper {

    WebDriver driver;
    LocatorHelper locatorHelper;
    ElementActionHelper elementActionHelper;
    public Login(){
        this.driver = DriverConfig.driver;
        this.locatorHelper = new LocatorHelper();
        this.elementActionHelper = new ElementActionHelper();
    }
    public void executeLogin(){
        driver.get(BrowserConfigFactory.browserConfig.get("siteURL"));
        this.elementActionHelper.enterText(this.locatorHelper.findElementByXPath(driver,WebElementFactory.xPaths.get("LOGIN_USERNAME").toString()),"student");
        this.elementActionHelper.enterText(this.locatorHelper.findElementByXPath(driver,WebElementFactory.xPaths.get("LOGIN_PASSWORD").toString()),"Password123");
        this.elementActionHelper.clickOnElement(this.locatorHelper.findElementByXPath(driver,WebElementFactory.xPaths.get("LOGIN_BTN").toString()));
        this.elementActionHelper.waitForSeconds();

    }
}

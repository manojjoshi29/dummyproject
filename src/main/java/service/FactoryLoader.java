package service;

import factory.BrowserConfigFactory;
import factory.DriverConfig;
import factory.WebElementFactory;

public class FactoryLoader {

    public void load(){
        WebElementFactory webElementFactory = new WebElementFactory();
        webElementFactory.loadWebElements();
        DriverConfig driverConfig = new DriverConfig();
        driverConfig.loadWebDriver();
        BrowserConfigFactory browserConfigFactory = new BrowserConfigFactory();
        browserConfigFactory.loadBrowserConfig();
    }
}

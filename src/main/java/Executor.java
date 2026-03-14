import factory.DriverConfig;
import pageObjects.Login;
import service.FactoryLoader;

public class Executor {

    public static void main(String[] args) {

        try{
            FactoryLoader factoryLoader = new FactoryLoader();
            factoryLoader.load();
            new Login().executeLogin();
        }
        finally {
            DriverConfig.driver.quit();
        }


    }
}

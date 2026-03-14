package factory;

import com.google.gson.Gson;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

public class WebElementFactory {

    public static HashMap<Object, Object> xPaths = new HashMap<>();


    public void loadWebElements(){
        Gson gson = new Gson();
        try{
            xPaths = gson.fromJson(new FileReader("setup/webelement.json"), HashMap.class);
        }
        catch (FileNotFoundException e){
            e.printStackTrace();
        }
    }
}

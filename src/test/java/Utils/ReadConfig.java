package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {

    private static String  filepath="D:\\Eclipse-Workspace\\Playwright_Project_Code\\src\\test\\resources\\playwright.properties";
    private static Properties properties;

    static{
        try{
            properties=new Properties();
            /*FileInputStream fis=new FileInputStream(filepath);
            properties.load(fis);*/
            properties.load(new FileInputStream(filepath));
        }
        catch(IOException e){
            e.printStackTrace();
            throw new RuntimeException("Failed to load config file");
        }
    }

    public static String getProperty(String key){
        return properties.getProperty(key);
    }
}

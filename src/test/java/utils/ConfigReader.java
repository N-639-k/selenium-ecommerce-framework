package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    Properties prop;

    public ConfigReader() {
        try {
            FileInputStream fis =
                    new FileInputStream("src/test/resources/config/config.properties");

            prop = new Properties();
            prop.load(fis);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getBrowser() {
        return prop.getProperty("browser");
    }

    public String getURL() {
        return prop.getProperty("url");
    }

    public int getImplicitWait() {
        return Integer.parseInt(prop.getProperty("implicitWait"));
    }
}
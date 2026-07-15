package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private Properties prop;

    public ConfigReader() {

        try {

            FileInputStream fis =
                    new FileInputStream("resources/config.properties");

            prop = new Properties();

            prop.load(fis);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public String getData(String key) {

        return prop.getProperty(key);
    }
}
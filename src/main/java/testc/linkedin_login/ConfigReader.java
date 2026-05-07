package testc.linkedin_login;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    public static String getValue(String key) throws Exception {
        Properties prop = new Properties();

        try (FileInputStream file = new FileInputStream("src/main/resources/config.properties")) {
            prop.load(file);
        }

        String value = prop.getProperty(key);

        return value;
    }
}
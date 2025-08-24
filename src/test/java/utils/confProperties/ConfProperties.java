package utils.confProperties;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfProperties {
    public static FileInputStream FILE_INPUT_STREAM;
    public static Properties PROPERTIES;
    static {
        try {
            //указание пути до файла с настройками
            FILE_INPUT_STREAM = new FileInputStream("src/test/resources/test-data/conf.properties");
            PROPERTIES = new Properties();
            PROPERTIES.load(FILE_INPUT_STREAM);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (FILE_INPUT_STREAM != null)
                try {
                    FILE_INPUT_STREAM.close();
                } catch (IOException e) {
                    e.printStackTrace(); } } }

    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
}


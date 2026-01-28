package Config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    public static Properties getProperties() {
        if (prop == null) {
            try {
                prop = new Properties();

                InputStream input = ConfigReader.class
                        .getClassLoader()
                        .getResourceAsStream("config/config.properties");

                if (input == null) {
                    throw new RuntimeException("❌ config.properties not found in src/test/resources/config/");
                }

                prop.load(input);
                System.out.println("✅ Loaded Config => " + prop);

            } catch (Exception e) {
                throw new RuntimeException("Failed to load config.properties", e);
            }
        }
        return prop;
    }

    public static String getProperty(String key) {
        return getProperties().getProperty(key);
    }
}

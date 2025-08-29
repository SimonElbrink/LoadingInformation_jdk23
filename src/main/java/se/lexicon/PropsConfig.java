package se.lexicon;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class PropsConfig {
    private static final Properties props = new Properties();

    static {
        try (InputStream input = PropsConfig.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new RuntimeException("❌ db.properties not found in resources!");
            }
            props.load(input);
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to load db.properties", e);
        }
    }

    ///
    /// # Properties helper
    ///
    /// Small utility for reading values from the bundled `db.properties` file.
    ///
    /// Location
    /// - Place `db.properties` under `src/main/resources` so it is available on the runtime classpath. ✓
    ///
    /// **typical properties**
    /// - DB_URL
    /// - DB_USER
    /// - DB_PASSWORD
    ///
    /// Usage
    /// ```java
    /// String url = PropsConfig.get("DB_URL");
    /// String user = PropsConfig.get("DB_USER", "root");
    ///```
    ///
    /// Notes
    /// - Throws a RuntimeException at startup if `db.properties` is missing or cannot be loaded.
    /// - `get(key, default)` returns the default when the key is absent; `get(key)` returns null.
    ///
    public static String get(String key, String defaultValue) {
        return props.getProperty(key, defaultValue);
    }


    /**
     * Get a property or null if not found.
     *
     * @see #get(String, String)
     *
     * */
    public static String get(String key) {
        return props.getProperty(key);
    }

    /**
     * Print all available properties (for debugging only).
     */
    public static void printAll() {
        props.forEach((k, v) -> System.out.println(k + " = " + v));
    }
}

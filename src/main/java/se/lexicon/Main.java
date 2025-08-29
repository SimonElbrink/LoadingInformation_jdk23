package se.lexicon;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Main {

    public static void main(String[] args) {
        environmentVariable();

        propertiesFile_Basic();

        propertiesFile_WithUtilClass();
    }

    /// # Setting Environment Variables in IntelliJ IDEA
    ///
    /// If you want to pass custom env vars to your program when running in IntelliJ:
    ///
    /// 1. Open Run/Debug Configurations — Top right → dropdown menu (next to the Run button) → Edit Configurations…
    /// 2. Choose your application run config.
    /// 3. In the right-hand pane, look for <b>Environment variables</b>.
    /// 4. Enter, for example: <code>DB_URL=jdbc:mysql://localhost:3306/mydb;DB_USER=root;DB_PASSWORD=1234</code>
    /// 5. Apply. Now calling <code>System.getenv("DB_USER")</code> will return the username.
    private static void environmentVariable() {
        System.out.println("Environment Variables:");
        String url = System.getenv().get("DB_URL");
        String user = System.getenv().get("DB_USER");
        String password = System.getenv().get("DB_PASSWORD");

        System.out.printf("""
                db_url = %s
                db_user = %s
                db_password = %s
                """, url, user, password);
    }

    /// # Reading application properties with a small utility
    ///
    /// This example demonstrates how to read database settings from a properties file
    /// using the helper class `PropsConfig`.
    ///
    /// Prerequisites
    /// 1. Ensure a file named `db.properties` exists under `src/main/resources` so it ends up on the classpath. ✓
    /// 2. Fill it with keys used by the code, e.g.:
    ///    - DB_URL=jdbc:mysql://localhost:3306/mydb
    ///    - DB_USER=root
    ///    - DB_PASSWORD=1234
    /// 3. Use `PropsConfig.get("<KEY>")` or `PropsConfig.get("<KEY>", "default")` to read values at runtime. ✓
    ///
    /// Example
    /// ```java
    /// String url = PropsConfig.get("DB_URL");
    /// String user = PropsConfig.get("DB_USER", "root");
    /// String pw   = PropsConfig.get("DB_PASSWORD");
    /// System.out.println(url + ", " + user + ", " + pw);
    /// ```
    ///
    /// Notes
    /// - If `db.properties` is missing, the app will throw a runtime error at startup (see PropsConfig static block).
    /// - You can call `PropsConfig.printAll()` to list all loaded keys for debugging only.
    private static void propertiesFile_WithUtilClass() {
        System.out.println("\nRead Properties file with Util Class");
        String url = PropsConfig.get("DB_URL");
        String db_user = PropsConfig.get("DB_USER");
        String db_password = PropsConfig.get("DB_PASSWORD");

        System.out.printf("""
                url = %s
                db_user = %s
                db_password = %s
                """, url, db_user, db_password);
    }

    /// # Reading application properties file directly
    ///
    /// This example shows how to read values directly from `db.properties`
    /// using plain Java `Properties` and the classpath resource stream.
    ///
    /// Prerequisites
    /// 1. Ensure `db.properties` is located under `src/main/resources`. ✓
    /// 2. Keys used: DB_URL, DB_USER, DB_PASSWORD. ✓
    ///
    /// Example
    /// ```java
    /// try (InputStream in = Main.class.getClassLoader().getResourceAsStream("db.properties")) {
    ///     Properties p = new Properties();
    ///     p.load(in);
    ///     System.out.println(p.getProperty("DB_URL"));
    /// }
    /// ```
    ///
    /// Notes
    /// - Gracefully handles a missing file by printing a clear message instead of throwing.
    /// - This approach avoids the existing `PropsConfig` helper entirely.
    private static void propertiesFile_Basic() {
        System.out.println("\nRead Properties file - BASIC");
        Properties properties = new Properties();
        try (InputStream input = Main.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                System.out.println("db.properties not found on classpath");
                return;
            }
            properties.load(input);
            String url = properties.getProperty("DB_URL");
            String db_user = properties.getProperty("DB_USER");
            String db_password = properties.getProperty("DB_PASSWORD");

            System.out.printf("""
                    url = %s
                    db_user = %s
                    db_password = %s
                    """, url, db_user, db_password);
        } catch (IOException e) {
            System.out.println("Failed to load db.properties: " + e.getMessage());
        }
    }
}
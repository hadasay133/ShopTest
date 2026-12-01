package driverManager;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Properties;

public class RemoteDriverConfig {

    private static final String DEFAULT_REMOTE_URL = "http://localhost:4444/wd/hub";
    private static final Properties PROPS = loadProperties();

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = RemoteDriverConfig.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException ignored) {
        }
        return properties;
    }

    public static boolean isRemoteExecution() {
        String mode = getProperty("execution.mode", "local");
        return "remote".equalsIgnoreCase(mode.trim());
    }

    public static boolean isHeadless() {
        String headless = getProperty("headless", "false");
        return Boolean.parseBoolean(headless.trim());
    }

    public static URL getGridUrl() {
        String rawUrl = getProperty("remote.url", DEFAULT_REMOTE_URL).trim();
        try {
            return URI.create(rawUrl).toURL();
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new IllegalStateException("Invalid remote WebDriver URL: " + rawUrl, e);
        }
    }

    private static String getProperty(String key, String defaultValue) {
        String sysProp = System.getProperty(key);
        if (sysProp != null && !sysProp.isBlank()) {
            return sysProp;
        }
        String envVar = System.getenv(key.toUpperCase().replace('.', '_'));
        if (envVar != null && !envVar.isBlank()) {
            return envVar;
        }
        return PROPS.getProperty(key, defaultValue);
    }
}

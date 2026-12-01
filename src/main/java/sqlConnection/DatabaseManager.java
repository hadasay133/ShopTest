package sqlConnection;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Optional;
import java.util.Properties;
import java.util.function.Function;

public class DatabaseManager {
    private static final Properties PROPS = loadProperties();

    private DatabaseManager() {
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = DatabaseManager.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException ignored) {
        }
        return properties;
    }

    public static Connection getConnection() throws SQLException {
        String host = requireConfig("db.host");
        String instance = optionalConfig("db.instance");
        String port = optionalConfig("db.port");
        String dbName = requireConfig("db.name");
        String encrypt = getConfigOrDefault("db.encrypt", "true");
        String trustCert = getConfigOrDefault("db.trustServerCertificate", "true");
        boolean integratedSecurity = Boolean.parseBoolean(
                getConfigOrDefault("db.integratedSecurity", "true")
        );

        StringBuilder url = new StringBuilder("jdbc:sqlserver://").append(host);

        if (!port.isBlank()) {
            url.append(":").append(port);
        } else if (!instance.isBlank()) {
            url.append("\\").append(instance);
        }

        url.append(";databaseName=").append(dbName)
                .append(";encrypt=").append(encrypt)
                .append(";trustServerCertificate=").append(trustCert);

        if (integratedSecurity) {
            url.append(";integratedSecurity=true");
        }

        String dbUrl = url.toString();
        return DriverManager.getConnection(dbUrl);
    }

    private static String requireConfig(String key) {
        String value = getConfig(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required database configuration: " + key);
        }
        return value.trim();
    }

    private static String optionalConfig(String key) {
        String value = getConfig(key);
        return value == null ? "" : value.trim();
    }

    private static String getConfigOrDefault(String key, String defaultValue) {
        String value = getConfig(key);
        return (value == null || value.isBlank()) ? defaultValue : value.trim();
    }
    public static <T> Optional<T> querySingleObject(
            String sql,
            Function<ResultSet, T> mapper,
            Object... params) {

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            bindParameters(stmt, params);

            try (ResultSet rs = stmt.executeQuery()) {

                if (!rs.next()) {
                    return Optional.empty();
                }

                T result = mapper.apply(rs);

                return Optional.ofNullable(result);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed executing SQL query: " + sql, e
            );
        }
    }

    public static Optional<String> querySingleString(String sql, Object... params) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            bindParameters(stmt, params);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.ofNullable(rs.getString(1));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed executing SQL query: " + sql, e);
        }
    }

    public static int executeUpdate(String sql, Object... params) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            bindParameters(stmt, params);
            return stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed executing SQL update: " + sql, e);
        }
    }

    private static void bindParameters(PreparedStatement stmt, Object... params) throws SQLException {
        if (params == null) {
            return;
        }
        for (int i = 0; i < params.length; i++) {
            stmt.setObject(i + 1, params[i]);
        }
    }

    private static String getConfig(String key) {
        String sysProp = System.getProperty(key);
        if (sysProp != null && !sysProp.isBlank()) {
            return sysProp.trim();
        }
        String envVar = System.getenv(key.toUpperCase().replace('.', '_'));
        if (envVar != null && !envVar.isBlank()) {
            return envVar.trim();
        }
        return PROPS.getProperty(key).trim();
    }
}

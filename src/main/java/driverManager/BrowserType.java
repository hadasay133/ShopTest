package driverManager;

public enum BrowserType {
    CHROME,
    FIREFOX;

    public static BrowserType fromString(String value) {
        if (value == null || value.isBlank()) {
            return CHROME;
        }
        return BrowserType.valueOf(value.trim().toUpperCase());
    }
}

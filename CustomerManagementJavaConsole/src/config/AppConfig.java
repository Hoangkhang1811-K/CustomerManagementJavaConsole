package config;

public final class AppConfig {
    // Static property (hằng số cấu hình)
    public static final String DATA_FOLDER = "data";
    public static final String DATA_FILE = DATA_FOLDER + "/customers.db";
    public static final String DELIMITER = "|";

    private AppConfig() {
        // Prevent instantiation
    }
}

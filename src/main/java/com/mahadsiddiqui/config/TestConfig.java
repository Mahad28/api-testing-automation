package com.mahadsiddiqui.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Configuration management class for API testing framework
 * Handles environment-specific configurations and test data
 */
public class TestConfig {
    
    private static Properties properties;
    private static final String CONFIG_FILE = "src/main/resources/config.properties";
    
    static {
        loadProperties();
    }
    
    /**
     * Load properties from configuration file
     */
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = new FileInputStream(CONFIG_FILE)) {
            properties.load(input);
        } catch (IOException e) {
            System.err.println("Error loading configuration file: " + e.getMessage());
            // Set default values
            setDefaultProperties();
        }
    }
    
    /**
     * Set default properties if config file is not found
     */
    private static void setDefaultProperties() {
        properties.setProperty("api.base.url", "https://jsonplaceholder.typicode.com");
        properties.setProperty("api.auth.url", "https://reqres.in/api");
        properties.setProperty("test.data.path", "src/test/resources/data/");
        properties.setProperty("report.path", "reports/");
        properties.setProperty("timeout", "30");
        properties.setProperty("retry.count", "3");
    }
    
    /**
     * Get property value by key
     * @param key Property key
     * @return Property value
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    /**
     * Get property value with default
     * @param key Property key
     * @param defaultValue Default value if key not found
     * @return Property value or default
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    /**
     * Get integer property value
     * @param key Property key
     * @return Integer value
     */
    public static int getIntProperty(String key) {
        return Integer.parseInt(getProperty(key, "0"));
    }
    
    /**
     * Get boolean property value
     * @param key Property key
     * @return Boolean value
     */
    public static boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(getProperty(key, "false"));
    }
    
    // API URLs
    public static String getBaseUrl() {
        return getProperty("api.base.url");
    }
    
    public static String getAuthUrl() {
        return getProperty("api.auth.url");
    }
    
    // Test Configuration
    public static int getTimeout() {
        return getIntProperty("timeout");
    }
    
    public static int getRetryCount() {
        return getIntProperty("retry.count");
    }
    
    // Paths
    public static String getTestDataPath() {
        return getProperty("test.data.path");
    }
    
    public static String getReportPath() {
        return getProperty("report.path");
    }
}

package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private  Properties properties;
    private String configFilePath = "C:\\Users\\swath\\OneDrive\\Desktop\\SeleniumAutomation1\\config.properties";  // Update path if needed

    public ConfigReader() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(configFilePath)) {
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to get a property by key
    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    // Method to get an integer property
    public int getIntProperty(String key) {
        return Integer.parseInt(properties.getProperty(key));
    }

    // Method to get a boolean property
    public boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(properties.getProperty(key));
    }
}

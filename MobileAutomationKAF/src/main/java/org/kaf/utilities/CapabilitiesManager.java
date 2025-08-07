package org.kaf.utilities;

import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class CapabilitiesManager {
    private static Properties properties;

    /**
     * Loads Appium capabilities from the specified properties file.
     *
     * @param filePath Path to the capabilities properties file.
     */
    private static void loadProperties(String filePath) {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(filePath)) {
            properties.load(fis);
        } catch (IOException e) {
            System.err.println("Error loading capabilities from " + filePath + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Gets DesiredCapabilities from the loaded properties.
     *
     * @param capabilitiesFilePath Path to the capabilities properties file.
     * @return DesiredCapabilities object.
     */
    public static DesiredCapabilities getDesiredCapabilities(String capabilitiesFilePath) {
        loadProperties(capabilitiesFilePath);
        DesiredCapabilities capabilities = new DesiredCapabilities();
        if (properties != null) {
            for (String key : properties.stringPropertyNames()) {
                capabilities.setCapability(key, properties.getProperty(key));
            }
        }
        return capabilities;
    }
}


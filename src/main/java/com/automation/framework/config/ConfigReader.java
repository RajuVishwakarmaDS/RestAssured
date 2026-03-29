package com.automation.framework.config;

import com.automation.framework.enums.CommonExceptionType;
import com.automation.framework.exceptions.CommonException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class to read configuration properties from endpoints.properties.
 */
public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream fs = ConfigReader.class.getClassLoader().getResourceAsStream("config/endpoint/endpoints.properties")) {
            if (fs == null) {
                throw new CommonException(CommonExceptionType.ENDPOINT_PROPERTY_NOT_FOUND.get());
            }
            properties.load(fs);
        } catch (IOException e) {
            throw new RuntimeException(CommonExceptionType.FAILED_LOAD_CONFIG.get());
        }
    }

    /**
     * Returns the property value for the given key.
     *
     * @param key the property key
     * @return the property value, or null if key not found
     */
    public static String get(String key) {
        return properties.getProperty(key);
    }
}
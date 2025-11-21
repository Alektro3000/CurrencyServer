package com.github.alektro3000.CurrencyServer;

import java.io.IOException;
import java.util.Properties;

public final class PropertiesUtil {
    private static final Properties PROPERTIES = new Properties();
    static {
        loadProperties();
    }
    public static String getProperty(String key) {
        return PROPERTIES.getProperty(key);
    }
    private static void loadProperties() {
        try(var stream =
                    PropertiesUtil.class.getClassLoader().getResourceAsStream("application.properties");)
        {
            PROPERTIES.load(stream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


}

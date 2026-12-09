package com.satish.api.config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPS = new Properties();
    static {
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream("config/config.properties")) {
            if (in == null) throw new IllegalStateException("config/config.properties not found");
            PROPS.load(in);
        } catch (Exception e) { throw new ExceptionInInitializerError(e); }
    }
    private ConfigReader() {}
    public static String get(String key) {
        String override = System.getProperty(key);
        return override != null ? override : PROPS.getProperty(key);
    }
}

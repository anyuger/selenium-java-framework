package com.anton.qa.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

/**
 * Reads framework settings from config.properties on the test classpath.
 * The file is loaded once, the first time any setting is requested.
 * Each setting has its own method, so setting names are written only once
 * and a typo in a name is a compile error rather than a runtime failure.
 */
public final class ConfigReader
{
    private static final String CONFIG_FILE = "config.properties";
    private static final Properties PROPERTIES = load();

    private ConfigReader()
    {
    }

    /**
     * Returns the base URL of the application under test.
     *
     * @return base URL, e.g. {@code https://www.saucedemo.com}
     *
     * @throws IllegalStateException if the setting is missing
     */
    public static String baseUrl()
    {
        return get("base.url");
    }

    /**
     * Returns the base URL of the API under test.
     *
     * @return API base URL, e.g. {@code https://jsonplaceholder.typicode.com}
     * @throws IllegalStateException if the setting is missing
     */
    public static String apiBaseUrl()
    {
        return get("api.base.url");
    }

    /**
     * Returns the maximum time to wait for an element before failing.
     *
     * @return timeout in seconds
     *
     * @throws IllegalStateException if the setting is missing or not a number
     */
    public static int timeoutSeconds()
    {
        return getInt("timeout.seconds");
    }

    /**
     * Returns the username of the standard test account.
     *
     * @return username of the standard user
     *
     * @throws IllegalStateException if the setting is missing
     */
    public static String standardUsername()
    {
        return get("standard.username");
    }

    /**
     * Returns the password of the standard test account.
     *
     * @return password of the standard user
     *
     * @throws IllegalStateException if the setting is missing
     */
    public static String standardPassword()
    {
        return get("standard.password");
    }

    /*
     * Returns the value of a setting.
     * Throws IllegalStateException if the key is missing from the config file,
     * so a misconfigured run stops with a clear message.
     */
    private static String get(final String key)
    {
        final String value = PROPERTIES.getProperty(key);
        if (value == null)
        {
            throw new IllegalStateException("Missing setting '" + key + "' in " + CONFIG_FILE);
        }
        return value;
    }

    /*
     * Returns the value of a numeric setting.
     * Throws IllegalStateException if the key is missing or the value is not a number.
     */
    private static int getInt(final String key)
    {
        final String value = get(key);
        try
        {
            return Integer.parseInt(value);
        }
        catch (NumberFormatException e)
        {
            throw new IllegalStateException("Setting '" + key + "' is not a number: " + value, e);
        }
    }

    /*
     * Loads config.properties from the classpath.
     * Fails immediately if the file is missing, so a misconfigured run stops
     * before any browser starts.
     */
    private static Properties load()
    {
        final Properties properties = new Properties();
        try (InputStream in = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE))
        {
            if (in == null)
            {
                throw new IllegalStateException("Config file not found: " + CONFIG_FILE);
            }
            properties.load(in);
        }
        catch (IOException e)
        {
            throw new UncheckedIOException("Cannot read config file: " + CONFIG_FILE, e);
        }
        return properties;
    }
}
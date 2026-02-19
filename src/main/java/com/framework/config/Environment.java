package com.framework.config;

import org.aeonbits.owner.ConfigFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Environment {
    
    private static final Logger log = LoggerFactory.getLogger(Environment.class);
    private static volatile ConfigReader config;
    private static final Object LOCK = new Object();

    private Environment() {}

    public static ConfigReader getConfig() {
        if (config == null) {
            synchronized (LOCK) {
                if (config == null) {
                    String env = System.getProperty("env", "dev");
                    System.setProperty("env", env);
                    config = ConfigFactory.create(ConfigReader.class);
                    log.info("Configuration loaded for environment: {}", env);
                }
            }
        }
        return config;
    }

    public static String getUiBaseUrl() { return getConfig().uiBaseUrl(); }
    public static String getApiBaseUrl() { return getConfig().apiBaseUrl(); }
    public static String getBrowser() { return getConfig().browser(); }
    public static boolean isHeadless() { return getConfig().headless(); }
    public static int getImplicitWait() { return getConfig().implicitWait(); }
    public static int getExplicitWait() { return getConfig().explicitWait(); }
    public static int getPageLoadTimeout() { return getConfig().pageLoadTimeout(); }
    public static boolean useGrid() { return getConfig().useGrid(); }
    public static String getGridUrl() { return getConfig().gridUrl(); }
    public static boolean screenshotOnFailure() { return getConfig().screenshotOnFailure(); }
    public static boolean logApiRequests() { return getConfig().logApiRequests(); }
}

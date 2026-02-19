package com.framework.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.LoadPolicy;
import org.aeonbits.owner.Config.LoadType;
import org.aeonbits.owner.Config.Sources;

@LoadPolicy(LoadType.MERGE)
@Sources({
    "system:properties",
    "system:env",
    "classpath:config/${env}.properties",
    "classpath:config/default.properties"
})
public interface ConfigReader extends Config {

    @Key("env")
    @DefaultValue("dev")
    String environment();

    @Key("ui.base.url")
    @DefaultValue("https://the-internet.herokuapp.com")
    String uiBaseUrl();

    @Key("browser")
    @DefaultValue("chrome")
    String browser();

    @Key("headless")
    @DefaultValue("false")
    boolean headless();

    @Key("implicit.wait")
    @DefaultValue("10")
    int implicitWait();

    @Key("explicit.wait")
    @DefaultValue("15")
    int explicitWait();

    @Key("page.load.timeout")
    @DefaultValue("30")
    int pageLoadTimeout();

    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();

    @Key("api.base.url")
    @DefaultValue("https://reqres.in")
    String apiBaseUrl();

    @Key("api.timeout")
    @DefaultValue("30000")
    int apiTimeout();

    @Key("use.grid")
    @DefaultValue("false")
    boolean useGrid();

    @Key("grid.url")
    @DefaultValue("http://localhost:4444/wd/hub")
    String gridUrl();

    @Key("log.api.requests")
    @DefaultValue("true")
    boolean logApiRequests();
}

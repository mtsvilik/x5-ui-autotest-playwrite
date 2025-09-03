package ru.alfabank.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({"system:properties", "classpath:config.properties", "classpath:allure.properties"})
public interface Configuration extends Config {

    @Key("allure.results.directory")
    String allureResultsDir();

    @Key("base.url")
    String baseUrl();

    @Key("base.test.video.path")
    String baseTestVideoPath();

    String browser();

    boolean headless();

    @Key("slow.motion")
    int slowMotion();

    int timeout();

    boolean video();

    @Key("device.type")
    @DefaultValue("DESKTOP")
    String deviceType();

    @Key("desktop.viewport.width")
    int desktopViewportWidth();

    @Key("desktop.viewport.height")
    int desktopViewportHeight();

    @Key("mobile.viewport.width")
    int mobileViewportWidth();

    @Key("mobile.viewport.height")
    int mobileViewportHeight();

    @Key("desktop.device.scale.factor")
    double desktopDeviceScaleFactor();

    @Key("mobile.device.scale.factor")
    double mobileDeviceScaleFactor();

    @Key("desktop.user.agent")
    String desktopUserAgent();

    @Key("iphone.user.agent")
    String iphoneUserAgent();

    @Key("android.user.agent")
    String androidUserAgent();

    @Key("apelsin.user.agent")
    String apelsinUserAgent();

    @Key("local.debug")
    boolean localDebug();
}

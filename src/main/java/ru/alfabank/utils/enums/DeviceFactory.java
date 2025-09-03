package ru.alfabank.utils.enums;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;

import static ru.alfabank.config.ConfigurationManager.config;

public enum DeviceFactory {

    DESKTOP {
        @Override
        public BrowserContext createContext(Browser browser, NewContextOptions baseOptions) {
            return browser.newContext(
                    baseOptions
                            .setViewportSize(config().desktopViewportWidth(), config().desktopViewportHeight())
                            .setDeviceScaleFactor(config().desktopDeviceScaleFactor())
                            .setIsMobile(false)
                            .setUserAgent(config().desktopUserAgent())
            );
        }
    },
    IPHONE {
        @Override
        public BrowserContext createContext(Browser browser, NewContextOptions baseOptions) {
            return browser.newContext(
                    baseOptions
                            .setViewportSize(config().mobileViewportWidth(), config().mobileViewportHeight())
                            .setDeviceScaleFactor(config().mobileDeviceScaleFactor())
                            .setIsMobile(true)
                            .setUserAgent(config().iphoneUserAgent())
            );
        }
    },
    ANDROID {
        @Override
        public BrowserContext createContext(Browser browser, NewContextOptions baseOptions) {
            return browser.newContext(
                    baseOptions
                            .setViewportSize(config().mobileViewportWidth(), config().mobileViewportHeight())
                            .setDeviceScaleFactor(config().mobileDeviceScaleFactor())
                            .setIsMobile(true)
                            .setUserAgent(config().androidUserAgent())
            );
        }
    },
    CUSTOM {
        @Override
        public BrowserContext createContext(Browser browser, NewContextOptions baseOptions) {
            return browser.newContext(
                    baseOptions
                            .setViewportSize(config().desktopViewportWidth(), config().desktopViewportHeight())
                            .setDeviceScaleFactor(config().desktopDeviceScaleFactor())
                            .setIsMobile(false)
                            .setUserAgent(config().apelsinUserAgent())
            );
        }
    };

    public abstract BrowserContext createContext(Browser browser, NewContextOptions baseOptions);

    public static DeviceFactory fromConfig() {
        return DeviceFactory.valueOf(config().deviceType().toUpperCase());
    }
}

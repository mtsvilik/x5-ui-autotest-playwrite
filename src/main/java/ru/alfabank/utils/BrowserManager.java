package ru.alfabank.utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;

import ru.alfabank.utils.enums.BrowserFactory;

import static ru.alfabank.config.ConfigurationManager.config;

public class BrowserManager {
    public static Browser getBrowser(final Playwright playwright) {
        return BrowserFactory.valueOf(config().browser()).createInstance(playwright);
    }
}

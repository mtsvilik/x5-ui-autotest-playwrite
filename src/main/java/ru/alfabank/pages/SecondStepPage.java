package ru.alfabank.pages;

import com.microsoft.playwright.Locator;
import io.qameta.allure.Step;

public class SecondStepPage extends BasePage {

    @Step("Get Second Step page title")
    public Locator getTitle() {
        return page.locator("h2");
    }
}

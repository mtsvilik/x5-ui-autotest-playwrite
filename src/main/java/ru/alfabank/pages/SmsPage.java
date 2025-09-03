package ru.alfabank.pages;

import com.microsoft.playwright.Locator;
import io.qameta.allure.Step;
import ru.alfabank.utils.BasePageFactory;

public class SmsPage extends BasePage {

    @Step("Get SMS page title")
    public Locator getTitle() {
        return page.locator("//form//h3");
    }

    @Step("inputSmsCode")
    public SecondStepPage inputSmsCode(final String smsCode) {
        page.fill("//*[@data-test-id='sms-confirmation-modal']//input", smsCode);
        page.waitForTimeout(10000);
        return BasePageFactory.createInstance(page, SecondStepPage.class);
    }
}

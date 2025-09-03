package ru.alfabank.pages;

import io.qameta.allure.Step;
import ru.alfabank.utils.BasePageFactory;

import static ru.alfabank.config.ConfigurationManager.config;

public class FirstStepPage extends BasePage {

    private String inputFullName = "//*[@data-test-id='fullName']//input";
    private String inputBirthDate = "//*[@data-test-id='passportBirthDate']";
    private String inputMobilePhone = "//*[@data-test-id='phone']//input";
    private String buttonSubmitStep1 = "//*[@data-test-id='step-1_submit']";
    private String chipsMaleGender = "//*[@data-test-id='male-gender-button']";

    @Step("Navigate to the FirstStep page")
    public FirstStepPage open() {
        page.navigate(config().baseUrl());
        return this;
    }

    @Step("Type <userFullName> into 'userFullName' textbox")
    public FirstStepPage inputFullName(final String userFullName) {
        page.fill(inputFullName, userFullName);
        return this;
    }

    @Step("Type <passportBirthDate> into 'passportBirthDate' textbox")
    public FirstStepPage inputBirthDate(final String passportBirthDate) {
        page.fill(inputBirthDate, passportBirthDate);
        return this;
    }

    @Step("Type <mobilePhone> into 'mobilePhone' textbox")
    public FirstStepPage inputMobilePhone(final String mobilePhone) {
        page.fill(inputMobilePhone, "+7" + mobilePhone);
        return this;
    }

    @Step("Click on the 'Submit' button")
    public SmsPage clickSubmitButton() {
        page.click(buttonSubmitStep1);
        return BasePageFactory.createInstance(page, SmsPage.class);
    }

    @Step("Click on the 'chipsMaleGender' button")
    public FirstStepPage clickChipsMaleGender() {
        page.click(chipsMaleGender);
        return this;
    }

    @Step("Login attempt to N2B")
    public SmsPage loginAs(final String userFullName, final String passportBirthDate, final String mobilePhone) {
        open();
        inputFullName(userFullName);
        inputBirthDate(passportBirthDate);
        inputMobilePhone(mobilePhone);
        page.waitForTimeout(2000);
        return clickSubmitButton();
    }
}

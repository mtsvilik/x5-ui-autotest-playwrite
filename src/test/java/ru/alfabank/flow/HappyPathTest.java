package ru.alfabank.flow;

import org.junit.jupiter.api.Test;
import ru.alfabank.BaseTest;
import ru.alfabank.pages.SecondStepPage;
import ru.alfabank.pages.SmsPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HappyPathTest extends BaseTest {

    @Test
    public void n2b() {
        SmsPage smsPage = firstStepPage.loginAs("Петрова Раиса Сергеевна", "19.09.1089", "9656727330");
        assertThat(smsPage.getTitle()).hasText("Введите код из сообщения");
        SecondStepPage secondStepPage = smsPage.inputSmsCode("48151");
        assertThat(secondStepPage.getTitle()).hasText("Осталось заказать доставку карты");
    }
}

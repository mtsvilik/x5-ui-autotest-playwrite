package ru.alfabank;

import com.google.common.collect.ImmutableMap;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Browser.NewContextOptions;
import io.qameta.allure.Attachment;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Optional;
import lombok.SneakyThrows;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.RegisterExtension;

import ru.alfabank.pages.BasePage;
import ru.alfabank.pages.FirstStepPage;
import ru.alfabank.utils.BasePageFactory;
import ru.alfabank.utils.BrowserManager;
import ru.alfabank.utils.enums.DeviceFactory;

import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;

import static ru.alfabank.config.ConfigurationManager.config;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext browserContext;
    protected Page page;
    protected FirstStepPage firstStepPage;
    private boolean needVideo;

    @RegisterExtension
    AfterTestExecutionCallback callback =
            context -> {
                Optional<Throwable> exception = context.getExecutionException();
                if (exception.isPresent()) {
                    captureScreenshotOnFailure();
                    needVideo = true;
                }
            };

    @Attachment(value = "Failed Test Case Screenshot", type = "image/png")
    private byte[] captureScreenshotOnFailure() {
        return page.screenshot(new Page.ScreenshotOptions()
                .setFullPage(true));
    }

    @Attachment(value = "Test Video", type = "video/webm")
    @SneakyThrows
    private byte[] captureVideo() {
        return Files.readAllBytes(page.video().path());
    }

    @BeforeAll
    public void initBrowser() {
        playwright = Playwright.create();
        browser = BrowserManager.getBrowser(playwright);
        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("Platform", System.getProperty("os.name"))
                        .put("Version", System.getProperty("os.version"))
                        .put("Browser", config().browser().toUpperCase())
                        .put("Device", config().deviceType())
                        .put("Context URL", config().baseUrl())
                        .build(),
                config().allureResultsDir() + "/");
    }

    @AfterEach
    public void attach() {
        browserContext.close();
        if (config().video() && needVideo) {
            captureVideo();
        }
        needVideo = false;
    }

    @BeforeEach
    public void createContext() {
        NewContextOptions options = new NewContextOptions().setIgnoreHTTPSErrors(true);
        if (config().video()) {
            options.setRecordVideoDir(Paths.get(config().baseTestVideoPath()));
        }
        browserContext = DeviceFactory.fromConfig().createContext(browser, options);
        page = browserContext.newPage();
        firstStepPage = createInstance(FirstStepPage.class);
    }

    protected <T extends BasePage> T createInstance(Class<T> basePage) {
        return BasePageFactory.createInstance(page, basePage);
    }

    @AfterAll
    public void close() {
        browser.close();
        playwright.close();
    }
}

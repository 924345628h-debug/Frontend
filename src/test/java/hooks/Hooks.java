package hooks;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Hooks {

    public static Playwright playwright;
    public static Browser browser;
    public static Page page;

    @Before
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                Path screenshotsDir = Paths.get("target", "screenshots");
                Files.createDirectories(screenshotsDir);

                String safeScenarioName = scenario.getName().replaceAll("[^a-zA-Z0-9.-]", "_");
                String fileName = safeScenarioName + "_" + System.currentTimeMillis() + ".png";
                Path screenshotPath = screenshotsDir.resolve(fileName);

                byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
                Files.write(screenshotPath, screenshot);
                scenario.attach(screenshot, "image/png", fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        browser.close();
        playwright.close();
    }
}

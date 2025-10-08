package com.example.tests;

import com.example.pages.XMPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.assertj.core.api.Assertions.assertThat;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class XMLandingTest {

    private WebDriver driver;
    private XMPage xm;

    @BeforeAll
    void setup() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        xm = new XMPage(driver);
    }

    @Test
    void openXMpage() throws InterruptedException {
        xm.open();
        xm.acceptCookies();
        assertThat(xm.getHeaderText())
                .containsIgnoringCase("Access Global Financial Markets and Start Trading | XM");
    }

    @AfterAll
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

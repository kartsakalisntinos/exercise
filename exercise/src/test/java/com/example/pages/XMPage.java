package com.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class XMPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final String url = "https://www.xm.com/";
    private final By acceptAllButton = By.xpath("//button[normalize-space()='Accept All']");

    public XMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(url);

    }

    public String getHeaderText() {
        return driver.getTitle();
    }

    public void acceptCookies() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {
            WebElement button = wait
                    .until(ExpectedConditions.presenceOfElementLocated(acceptAllButton));
            if (button.isDisplayed() && button.isEnabled()) {
                button.click();
            }
        } catch (TimeoutException e) {}
    }
}

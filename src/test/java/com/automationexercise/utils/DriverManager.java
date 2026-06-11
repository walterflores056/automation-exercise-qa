package com.automationexercise.utils;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DriverManager {

    private static WebDriver driver;

    private DriverManager() {
    }

    public static void initializeDriver() {
        if (driver == null) {
            ChromeOptions options = new ChromeOptions();

            options.setPageLoadStrategy(PageLoadStrategy.EAGER);
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-gpu");
            options.addArguments("--disable-infobars");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--remote-allow-origins=*");

            ChromeDriver chromeDriver = new ChromeDriver(options);

            blockAdvertisementRequests(chromeDriver);

            driver = chromeDriver;
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
            driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(30));
        }
    }

    private static void blockAdvertisementRequests(ChromeDriver chromeDriver) {
        chromeDriver.executeCdpCommand("Network.enable", new HashMap<>());

        Map<String, Object> blockedUrls = new HashMap<>();
        blockedUrls.put("urls", List.of(
                "*://*.googlesyndication.com/*",
                "*://*.doubleclick.net/*",
                "*://*.googleadservices.com/*",
                "*://*.google-analytics.com/*",
                "*://*.googletagmanager.com/*",
                "*://*.googletagservices.com/*",
                "*://*.adservice.google.com/*",
                "*://*.adsafeprotected.com/*",
                "*://pagead2.googlesyndication.com/*",
                "*://tpc.googlesyndication.com/*",
                "*://googleads.g.doubleclick.net/*"
        ));

        chromeDriver.executeCdpCommand("Network.setBlockedURLs", blockedUrls);
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            initializeDriver();
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
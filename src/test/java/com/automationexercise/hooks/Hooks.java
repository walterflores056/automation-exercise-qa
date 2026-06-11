package com.automationexercise.hooks;

import com.automationexercise.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @Before
    public void setUp() {
        DriverManager.initializeDriver();
    }

    @AfterStep
    public void takeScreenshotAfterEachStep(Scenario scenario) {
        try {
            WebDriver driver = DriverManager.getDriver();

            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Screenshot - " + scenario.getName());
            }
        } catch (Exception e) {
            System.out.println("No se pudo adjuntar captura al reporte: " + e.getMessage());
        }
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
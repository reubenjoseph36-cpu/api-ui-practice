package com.reuben.practice;

import com.microsoft.playwright.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import org.junit.jupiter.api.BeforeEach;

public class FirstUiTest {
    Playwright playwright;
    Browser browser;
    Page page;
    @BeforeEach
    void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
        page = browser.newPage();
        page.navigate("https://the-internet.herokuapp.com/login");
    }
    @Test
    void openLoginPage() {
            assertThat(page.locator("h2")).hasText("Login Page");
            page.locator("#username").fill("tomsmith");
            page.locator("#password").fill("SuperSecretPassword!");
            page.locator("button").click();
            System.out.println(page.locator("#flash").textContent());
            assertThat(page.locator("#flash")).containsText(" You logged into a secure area!");
            assertThat(page.locator("h4")).hasText("Welcome to the Secure Area. When you are done click logout below.");
            page.locator("a[href='/logout']").click();
            assertThat(page.locator("#flash")).containsText(" You logged out of the secure area!");
        }
    
    @Test
    void openLoginwithbadcredentials() {
       

            assertThat(page.locator("h2")).hasText("Login Page");
            page.locator("#username").fill("tomsmith");
            page.locator("#password").fill("SuperSecretPassword");
            page.locator("button").click();
            System.out.println(page.locator("#flash").textContent());
            assertThat(page.locator("#flash")).containsText(" Your password is invalid!");
        }
    
    @Test
    void selectDropdown(){
        page.locator("a[href='/']").click();
        page.locator("a[href='/dropdown']").click();
        assertThat(page.locator("h3")).hasText("Dropdown List");
        page.locator("select").selectOption("1");
        assertThat(page.locator("select")).hasValue("1");
        page.locator("select").selectOption("2");
        assertThat(page.locator("select")).hasValue("2");
        page.locator("a[href='/']").click();
        assertThat(page.locator("h1")).hasText("Welcome to the-internet");
    }
    @Test
    void selectCheckbox(){
        page.locator("a[href='/']").click();
        page.locator("a[href='/checkboxes']").click();
        assertThat(page.locator("h3")).hasText("Checkboxes");
        Locator boxes = page.locator("input[type='checkbox']");
        for (Locator box : boxes.all()) {
        box.uncheck();
        }
        for (Locator box : boxes.all()) {
        assertThat(box).not().isChecked();
        }
        boxes.nth(0).check();
        boxes.nth(1).check();
        assertThat(boxes.nth(0)).isChecked();
        assertThat(boxes.nth(1)).isChecked();
    }
    @AfterEach
void tearDown() {
    browser.close();
    playwright.close();
}
}



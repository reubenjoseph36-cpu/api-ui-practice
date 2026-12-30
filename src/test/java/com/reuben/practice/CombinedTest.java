package com.reuben.practice;

import com.microsoft.playwright.*;
import static io.restassured.RestAssured.given;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import org.junit.jupiter.api.BeforeEach;

public class CombinedTest {
    Playwright playwright;
    Browser browser;
    Page page;
    @BeforeEach
    void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
        page = browser.newPage();
        page.navigate("https://automationintesting.online/admin");
    }
    @Test
    void showsInAdmin(){
        String subject = "Reuben test " + System.currentTimeMillis();
        given()
        .baseUri("https://automationintesting.online")
        .contentType("application/json")
        .body("{\"name\":\"test\",\"email\":\"test@test.com\",\"phone\":\"88888888888\",\"subject\":\"" + subject + "\",\"description\":\"testtttttttttttttttttesssttttttttttttttt\"}")        .when()
        .post("/ui-api/message")
        .then()
        .statusCode(200);
        page.locator("#username").fill("admin");
        page.locator("#password").fill("password");
        page.locator("#doLogin").click();
        page.locator("a[href='/admin/message']").click();
        assertThat(page.getByText(subject)).isVisible();
    }    
     @AfterEach
void tearDown() {
    browser.close();
    playwright.close();
}
}

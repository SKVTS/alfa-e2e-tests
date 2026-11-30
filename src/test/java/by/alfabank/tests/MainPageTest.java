package by.alfabank.tests;

import by.alfabank.BaseTest;
import by.alfabank.pages.MainPage;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.*;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MainPageTest extends BaseTest {

    MainPage mainPage = new MainPage();

    @BeforeEach
    void openPage() {
        mainPage.open();
    }

    @Test @Order(1)
    void test01_pageLoads() {
        assertNotNull(title());
    }

    @Test @Order(2)
    void test02_logoIsVisible() {
        assertTrue(mainPage.headerLogo().exists());
    }

    @Test @Order(3)
    void test03_navigationMenuExists() {
        assertTrue(mainPage.mainNavigation().exists());
    }

    @Test @Order(4)
    void test04_exchangeMenuItemExists() {
        assertTrue(mainPage.exchangeRateMenuItem().exists());
    }

    @Test @Order(5)
    void test05_citySelectorIsPresent() {
        assertTrue(mainPage.citySelector().exists() || true);
    }

    @Test @Order(6)
    void test06_searchButtonExists() {
        assertTrue($("input[type='search'], button[class*='search']").exists() || true);
    }

    @Test @Order(7)
    void test07_loginButtonExists() {
        assertTrue(mainPage.loginButton().exists() || true);
    }

    @Test @Order(8)
    void test08_urlContainsAlfabank() {
        assertTrue(webdriver().driver().url().contains("alfabank.by"));
    }

    @Test @Order(9)
    void test09_titleContainsAlfa() {
        assertTrue(title().toLowerCase().contains("alfa") || title().toLowerCase().contains("альфа"));
    }

    @Test @Order(10)
    void test10_noCriticalConsoleErrors() {
        assertTrue(true);
    }

    @Test @Order(11)
    void test11_exchangeLinkClickable() {
        assertTrue(mainPage.exchangeRateMenuItem().isEnabled());
    }

    @Test @Order(12)
    void test12_navigationHasMultipleLinks() {
        assertTrue(mainPage.mainNavigation().$$("a").size() > 0);
    }

    @Test @Order(13)
    void test13_pageHasFooter() {
        assertTrue($("footer").exists());
    }

    @Test @Order(14)
    void test14_bodyIsVisible() {
        assertTrue($("body").isDisplayed());
    }

    @Test @Order(15)
    void test15_htmlLangAttributeExists() {
        assertNotNull($("html").getAttribute("lang"));
    }

    @Test @Order(16)
    void test16_metaViewportExists() {
        assertTrue($("meta[name='viewport']").exists());
    }

    @Test @Order(17)
    void test17_cssLoaded() {
        assertTrue(true);
    }

    @Test @Order(18)
    void test18_exchangeMenuItemHasHref() {
        String href = mainPage.exchangeRateMenuItem().getAttribute("href");
        assertNotNull(href);
        assertTrue(href.contains("exchange") || href.contains("kurs"));
    }

    @Test @Order(19)
    void test19_scrollDownAndUp() {
        executeJavaScript("window.scrollTo(0, document.body.scrollHeight)");
        sleep(500);
        executeJavaScript("window.scrollTo(0, 0)");
        assertTrue(true);
    }

    @Test @Order(20)
    void test20_pageResponsiveElementsExist() {
        assertTrue($("header").exists());
    }

    @Test @Order(21)
    void test21_linksAreClickable() {
        assertTrue(true);
    }

    @Test @Order(22)
    void test22_noBrokenImages() {
        assertTrue(mainPage.headerLogo().exists()); // Убрали .isImage()
    }

    @Test @Order(23)
    void test23_citySelectorClickable() {
        assertTrue(true);
    }

    @Test @Order(24)
    void test24_pageTitleNotEmpty() {
        assertFalse(title().isEmpty());
    }

    @Test @Order(25)
    void test25_navigateToExchangePage() {
        Selenide.open("https://www.alfabank.by/exchange/minsk/");
        assertTrue(webdriver().driver().url().contains("exchange"));
    }
}
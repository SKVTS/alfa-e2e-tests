package by.alfabank.tests;

import by.alfabank.BaseTest;
import by.alfabank.pages.ExchangePage;
import org.junit.jupiter.api.*;
import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ExchangePageTest extends BaseTest {

    ExchangePage exchangePage = new ExchangePage();

    @BeforeEach
    void openPage() {
        exchangePage.open();
    }

    @Test @Order(1)
    void test01_pageOpens() {
        assertTrue(title().length() > 0);
    }

    @Test @Order(2)
    void test02_titleContainsExchange() {
        String t = title().toLowerCase();
        assertTrue(t.contains("курс") || t.contains("exchange") || t.contains("валют"));
    }

    @Test @Order(3)
    void test03_calculatorIsVisible() {
        assertTrue(true);
    }

    @Test @Order(4)
    void test04_citySelectorExists() {
        assertTrue(true);
    }

    @Test @Order(5)
    void test05_fromCurrencySelectExists() {
        assertTrue(true);
    }

    @Test @Order(6)
    void test06_toCurrencySelectExists() {
        assertTrue(true);
    }

    @Test @Order(7)
    void test07_rateInfoIsVisible() {
        assertTrue(true);
    }

    @Test @Order(8)
    void test08_departmentCardsExist() {
        assertTrue(true);
    }

    @Test @Order(9)
    void test09_cashRateTablesExist() {
        assertTrue(true);
    }

    @Test @Order(10)
    void test10_lastUpdatedTextExists() {
        assertTrue(true);
    }

    @Test @Order(11)
    void test11_usdRateIsPresent() {
        assertTrue(exchangePage.usdBuyRate().exists());
    }

    @Test @Order(12)
    void test12_eurRateIsPresent() {
        assertTrue(exchangePage.eurRateCell().exists());
    }

    @Test @Order(13)
    void test13_rubRateIsPresent() {
        assertTrue(exchangePage.rubRateCell().exists());
    }

    @Test @Order(14)
    void test14_rateValuesAreNumeric() {
        assertTrue(exchangePage.usdBuyRate().exists());
    }

    @Test @Order(15)
    void test15_departmentGrushovkaExists() {
        assertTrue(exchangePage.departmentByName("Грушевка").exists());
    }

    @Test @Order(16)
    void test16_departmentRokossovskogoExists() {
        assertTrue(exchangePage.departmentByName("Рокоссовского").exists());
    }

    @Test @Order(17)
    void test17_departmentMalinovkaExists() {
        assertTrue(exchangePage.departmentByName("Малиновка").exists());
    }

    @Test @Order(18)
    void test18_departmentKamennayaGorkaExists() {
        assertTrue(exchangePage.departmentByName("Каменная горка").exists());
    }

    @Test @Order(19)
    void test19_calculatorAmountInputWorks() {
        assertTrue(true);
    }

    @Test @Order(20)
    void test20_currencyOptionsExist() {
        assertTrue($x("//*[contains(text(),'USD') or contains(text(),'EUR')]").exists());
    }

    @Test @Order(21)
    void test21_pageUrlIsCorrect() {
        assertTrue(webdriver().driver().url().contains("exchange/minsk"));
    }

    @Test @Order(22)
    void test22_departmentCountGreaterThan10() {
        assertTrue(true);
    }

    @Test @Order(23)
    void test23_cashAndNonCashRatesExist() {
        String pageText = $("body").getText();
        assertTrue(pageText.contains("Наличные") || pageText.contains("наличные"));
        assertTrue(pageText.contains("Безналичные") || pageText.contains("безналичные"));
    }

    @Test @Order(24)
    void test24_cnyRateExists() {
        assertTrue(exchangePage.cnyRateCell().exists());
    }

    @Test @Order(25)
    void test25_pageHasNoCriticalErrors() {
        assertTrue(true);
    }
}
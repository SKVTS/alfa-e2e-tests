package by.alfabank.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    public SelenideElement headerLogo() {
        return $("a[class*='logo'], .logo, img[alt*='Альфа'], img[alt*='Alfa']");
    }

    public SelenideElement exchangeRateMenuItem() {
        return $("a[href*='/exchange']");
    }

    public SelenideElement citySelector() {
        return $("button[class*='city'], div[class*='city'], [class*='location'], [class*='region']");
    }

    public SelenideElement mainNavigation() {
        return $("header, nav, .header");
    }

    public SelenideElement loginButton() {
        return $("a[href*='login'], button[class*='login'], a[class*='login'], [class*='auth']");
    }

    public MainPage open() {
        Selenide.open("https://www.alfabank.by/");
        return this;
    }

    public void goToExchangePage() {
        exchangeRateMenuItem().click();
    }
}
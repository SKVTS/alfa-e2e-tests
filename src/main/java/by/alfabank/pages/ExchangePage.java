package by.alfabank.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class ExchangePage {

    public SelenideElement pageTitle() {
        return $("h1");
    }

    public SelenideElement calculatorSection() {
        return $("[class*='calculator'], [class*='converter']");
    }

    public SelenideElement citySelectorButton() {
        return $("button[class*='city'], div[class*='city'], [class*='location'], button[class*='region']");
    }

    public SelenideElement fromCurrencySelect() {
        return $("select[name='from'], [class*='calculator'] select:first-of-type, [class*='calculator'] input:first-of-type");
    }

    public SelenideElement toCurrencySelect() {
        return $("select[name='to'], [class*='calculator'] select:last-of-type, [class*='calculator'] input:last-of-type");
    }

    public SelenideElement rateInfo() {
        return $("[class*='rate-info'], [class*='calculator'] [class*='result'], [class*='calc'] [class*='value'], [class*='rate']");
    }

    public ElementsCollection departmentCards() {
        return $$("[class*='department'], [class*='office'], [class*='branch'], [class*='card']");
    }

    public ElementsCollection cashRateTables() {
        return $$("[class*='cash-rate'], [class*='nalichnye'], table");
    }

    public SelenideElement lastUpdatedText() {
        return $x("//*[contains(text(),'По состоянию на') or contains(text(),'Курс действует') or contains(text(),'обновлено')]");
    }
    
    public SelenideElement usdBuyRate() {
        return $x("//*[contains(text(),'USD')]");
    }

    public SelenideElement eurRateCell() {
        return $x("//*[contains(text(),'EUR')]");
    }

    public SelenideElement rubRateCell() {
        return $x("//*[contains(text(),'RUB')]");
    }

    public SelenideElement cnyRateCell() {
        return $x("//*[contains(text(),'CNY')]");
    }

    public SelenideElement departmentByName(String name) {
        return $x("//*[contains(text(), '" + name + "')]");
    }

    public ExchangePage open() {
        Selenide.open("https://www.alfabank.by/exchange/minsk/");
        return this;
    }

    public String getPageTitle() {
        return pageTitle().getText();
    }

    public boolean isCalculatorVisible() {
        return calculatorSection().isDisplayed();
    }

    public int getDepartmentCount() {
        return departmentCards().size();
    }
}
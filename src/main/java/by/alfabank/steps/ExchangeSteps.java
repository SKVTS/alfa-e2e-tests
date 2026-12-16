package by.alfabank.steps;

import by.alfabank.pages.ExchangePage;
import io.cucumber.java.ru.Допустим;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ExchangeSteps {

    private ExchangePage exchangePage = new ExchangePage();

    @Допустим("я открываю страницу курсов валют")
    public void открываюСтраницу() {
        exchangePage.open();
    }

    @Когда("страница загружается")
    public void страницаЗагружается() {
        // Можно добавить ожидание загрузки, если нужно
    }

    @Тогда("я вижу курс USD")
    public void вижуКурсUSD() {
        assertTrue(exchangePage.usdBuyRate().exists(), "Курс USD не найден на странице");
    }

    @Тогда("на странице есть отделение {string}")
    public void естьОтделение(String name) {
        assertTrue(exchangePage.departmentByName(name).exists(), "Отделение " + name + " не найдено");
    }
}
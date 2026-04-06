# SDET Practice Test — SimbirSoft

Автоматизированные UI-тесты для формы на сайте [https://practice-automation.com/form-fields/](https://practice-automation.com/form-fields/).

## Технологии
- **Язык**: Java 17
- **Фреймворки**: TestNG, Selenium WebDriver
- **Инструменты**: WebDriverManager, Maven, Log4j2, Allure
- **Паттерны**: Page Object Model, Page Factory, Fluent Interface
- **Селекторы**: ID, CSS, XPath

## Тест-кейсы

### TC-001: Позитивный сценарий — корректное заполнение формы
**Предусловие**: Открыта страница формы.  
**Шаги**:
1. Заполнить поле **Name**.
2. Заполнить поле **Password**.
3. В разделе *Favorite drink* выбрать **Milk** и **Coffee**.
4. В разделе *Favorite color* выбрать **Yellow**.
5. В поле *Do you like automation?* выбрать любой вариант (в тесте — `Yes`).
6. Заполнить **Email** в формате `name@example.com`.
7. В поле **Message** указать:
   - количество инструментов из блока *Automation tools*,
   - название самого длинного инструмента (например: `5 Selenium WebDriver`).
8. Нажать кнопку **Submit**.  
   **Ожидаемый результат**: **Появляется алерт** с текстом `Message received!` (форма отправляется).

---

### TC-002: Негативный сценарий — пустое обязательное поле Name
**Предусловие**: Открыта страница формы.  
**Шаги**:
1. Оставить поле **Name** пустым.
2. Заполнить все остальные поля корректно.
3. Нажать **Submit**.  
   **Ожидаемый результат**: **Не появляется** алерт текстом (форма не отправляется).

> **Примечание**: На текущей версии сайта отсутствует валидация необязательных полей.  
> Форма **отправляется** и алерт **появляется** при наличии только одного поля Name, даже если оно состоит из пробелов.

## Запуск

## Выполнить тесты
```bash
mvn clean test
```

## Генерация отчета (встроенный веб-сервер Allure)
```bash
mvn -s settings.xml allure:serve
```

## Генерация отчета (статический HTML-отчёт)
```bash
mvn -s settings.xml allure:report
```

## Структура проекта
```
src/
├── test/
│   ├── java/
│   │   ├── pages/       → Page Object классы
│   │   ├── tests/       → Тестовые классы
│   │   └── utils/       → Вспомогательные утилиты
│   └── resources/       → Конфигурация (log4j2.xml)
pom.xml
settings.xml
testng.xml
```

## Пример отчёта
![Allure report screenshot FAILED ](assets/Screenshot_1.png)
![Allure report screenshot PASS ](assets/Screenshot_2.png)
![Allure report screenshot PASS ](assets/Screenshot_3.png)
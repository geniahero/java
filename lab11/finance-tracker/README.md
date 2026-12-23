# Личные финансы (Finance Tracker)

Настольное приложение на **Java 17 + Swing** для учета доходов и расходов.
Данные хранятся в CSV-файле и сохраняются между запусками.

## Возможности

- Главное окно: таблица операций, фильтр «Все / Доходы / Расходы», поиск по тексту,
  итоги (баланс, доходы, расходы) внизу. Двойной щелчок по строке открывает редактирование,
  клавиша Delete удаляет выбранную операцию.
- Диалог «Новая операция / Редактирование»: проверка ввода, ошибки показываются красной строкой.
- Диалог «Отчеты»: общий итог, расходы по категориям, баланс по месяцам.
- Ошибки пользователю показываются понятным текстом, трассировка стека только в логе.

## Архитектура (MVC)

```
view        MainFrame, TransactionDialog, ReportDialog, TransactionTableModel   (Swing, без логики)
controller  FinanceController, TransactionInputParser, TransactionForm          (разбор ввода, вызов сервиса)
service     FinanceService, TransactionListener                                 (бизнес-логика, Observer)
model       Transaction (abstract) -> Income, Expense; enums; factory; report   (сущности, правила проверки)
repository  TransactionRepository (interface), CsvTransactionRepository, CsvCodec (хранение)
exception   FinanceException -> ValidationException, StorageException
```

## Соответствие требованиям

| Требование | Где в коде |
|---|---|
| 1. GUI, главное окно + 2 диалога, валидация | `view/MainFrame`, `TransactionDialog`, `ReportDialog`; проверка в `Transaction.validate()` и `TransactionInputParser` |
| 2. Хранение в файле | `CsvTransactionRepository` (`data/transactions.csv`), запись через временный файл |
| 3. ООП | абстрактный `Transaction`, наследники `Income`/`Expense` (полиморфизм: `getSignedAmount`, `getDetails`), интерфейсы `Validatable`, `CsvSerializable`, `ReportStrategy`, `TransactionRepository`; enum `TransactionType`, `Category`, `PaymentMethod`; поля закрыты (`private`) |
| 4. Слои | пакеты `view`, `controller`, `service`, `model`, `repository`; GUI ничего не считает |
| 5. Паттерны GoF | **Factory Method** (`TransactionFactory`), **Strategy** (`ReportStrategy`), **Observer** (`TransactionListener`) |
| 6. Логирование | Log4j2, `log4j2.xml`: цветная консоль + файл `logs/finance.log` (3 архива). DEBUG: добавление/изменение/удаление, INFO: загрузка и запуск, WARN: отклоненный ввод и пропущенные строки CSV, ERROR: ошибки файла |
| 7. Тесты | 76 тестов JUnit 4: проверки, `assertThrows`, параметризованный `AmountParameterizedTest`, моки `TransactionRepository` через Mockito |
| 8. Сборка | Maven, Java 17, этот README |

## Запуск

Нужны JDK 17+ и Maven.

```
mvn test                  # тесты
mvn compile exec:java     # запуск из Maven
```

Или сборка jar:

```
mvn package
java -jar target/finance-tracker-1.0.0.jar
```

(рядом с jar должна лежать папка `target/lib`, Maven создает ее сам).

Файл данных по умолчанию `data/transactions.csv` (относительно папки запуска). Свой путь:
`java -Dfinance.data=C:\path\my.csv -jar target/finance-tracker-1.0.0.jar`.

## Формат CSV

```
type,id,date,amount,category,description,extra
INCOME,1,2026-10-05,2500.00,SALARY,Зарплата за сентябрь,Работодатель
EXPENSE,2,2026-10-06,320.40,FOOD,Продукты на неделю,CARD
```

`extra`: источник дохода или способ оплаты (`CASH`, `CARD`, `TRANSFER`). Поврежденные строки
пропускаются и попадают в лог как WARN.

# Лабораторная работа № 5. Шаблоны проектирования

Прач Ксения, вариант 6.  
Шаблоны для диаграммы: Observer, Strategy.  
Класс для правки: `StationDescriber`.  
Добавлено: тип `PORT` — «портовая станция, перевалка грузов».

## 2. Найденные шаблоны

### Singleton — класс `Config`

```java
private Config() {
}

public static Config getInstance() {
    if (instance == null) {
        instance = new Config();
    }
    return instance;
}
```

Признак: закрытый конструктор и статический метод `getInstance()`, который возвращает один и тот же объект.  
Зачем: название отделения и прочие настройки должны быть общими для всей программы, а не создаваться заново в каждом классе.

### Factory — класс `StationFactory`

```java
public static Station create(StationType type, String name) {
    switch (type) {
        case PASSENGER:
            return new Station(name, type, 4);
        case FREIGHT:
            return new Station(name, type, 8);
```

Признак: метод `create(...)` по параметру `StationType` сам выбирает, какую станцию построить.  
Зачем: вызывающий код передаёт только тип и название. Число путей (4, 8, 20, 12) спрятано внутри фабрики.

### Observer — классы `StationRegistry` и `StationListener`

```java
public void subscribe(StationListener listener) {
    listeners.add(listener);
}
// в add:
for (StationListener listener : listeners) {
    listener.stationAdded(station);
}
```

Признак: список подписчиков, метод `subscribe()` и цикл оповещения.  
Зачем: реестр сообщает о новой станции всем, кто подписался, и не знает, что подписчик сделает с этим сообщением. В `Main` подписчик только печатает имя.

Издатель — `StationRegistry`, подписчик — `StationListener`.

### Strategy — `TariffStrategy`, `StandardTariff`, `DiscountTariff`, `TariffCalculator`

```java
public interface TariffStrategy {
    double cost(int wagons);
}
// в калькуляторе:
return strategy.cost(wagons);
```

Признак: интерфейс с одним методом и несколько реализаций (`StandardTariff` — 10 за вагон, `DiscountTariff` — скидка 20 % при партии больше 10).  
Зачем: способ расчёта можно подменить через `setStrategy`, не меняя `TariffCalculator`.

## 3. Диаграмма

Диаграммы Observer и Strategy с ролями «Издатель», «Подписчик», «Стратегия», «Контекст» лежат в `docs/observer-strategy.md`.

## 4. Правка `StationDescriber`

Цепочка `if` по `StationType` заменена на таблицу `Map<StationType, String>`. Метод `describe` больше не выбирает ветку: он берёт текст из карты и дописывает имя станции. Для неизвестного типа по-прежнему выбрасывается `IllegalArgumentException`.

Тексты пассажирской, грузовой и сортировочной станций не менялись, поэтому старые тесты `StationDescriberTest` остаются зелёными без правок.

## 5. Новый тип PORT

В `StationType` добавлено значение `PORT`. Описание «портовая станция, перевалка грузов» добавлено одной новой записью в карту `StationDescriber`, без правки уже существующих строк. Фабрика создаёт такую станцию с 12 путями (`Гомель-Порт`). Тест: `PortStationTest`.

## Вывод

Таблица описаний делает то же, что делала цепочка `if`, но новый тип добавляется одной записью в `Map`, а не новой веткой в общем методе. Старые описания при этом не открываются и не переписываются, поэтому уже проверенное поведение не ломается — это и подтверждают прежние тесты. Цепочка `if` заставляет при каждом типе править один и тот же метод и легко задеть соседнюю ветку. Шаблон (здесь — выбор поведения по таблице, тот же приём, что у Strategy) оставляет вызывающий код прежним: `describe` по-прежнему возвращает строку, меняется только способ найти текст.

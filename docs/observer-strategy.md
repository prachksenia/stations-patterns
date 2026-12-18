# Диаграммы классов. Вариант 6: Observer и Strategy

## Observer

`StationRegistry` — издатель: хранит подписчиков и в `add` рассылает событие «станция добавлена».
`StationListener` — подписчик: получает уведомление и сам решает, что с ним делать.

```mermaid
classDiagram
    direction LR

    class StationRegistry["StationRegistry\n«Издатель»"] {
        -List~Station~ stations
        -List~StationListener~ listeners
        +subscribe(StationListener listener)
        +add(Station station)
        +getStations() List~Station~
    }

    class StationListener["StationListener\n«Подписчик»"] {
        <<interface>>
        +stationAdded(Station station)
    }

    class Station {
        -String name
        -StationType type
        -int tracks
    }

    StationRegistry o--> "подписчики" StationListener : оповещает
    StationRegistry o--> "станции" Station
    StationListener ..> Station : stationAdded
```

## Strategy

`TariffStrategy` — стратегия: один метод `cost`. `StandardTariff` и `DiscountTariff` — конкретные стратегии.
`TariffCalculator` — контекст: держит выбранную стратегию и не знает формулу тарифа.

```mermaid
classDiagram
    direction LR

    class TariffCalculator["TariffCalculator\n«Контекст»"] {
        -TariffStrategy strategy
        +TariffCalculator(TariffStrategy strategy)
        +setStrategy(TariffStrategy strategy)
        +calculate(int wagons) double
    }

    class TariffStrategy["TariffStrategy\n«Стратегия»"] {
        <<interface>>
        +cost(int wagons) double
    }

    class StandardTariff["StandardTariff\n«Конкретная стратегия»"] {
        +cost(int wagons) double
    }

    class DiscountTariff["DiscountTariff\n«Конкретная стратегия»"] {
        +cost(int wagons) double
    }

    TariffCalculator --> TariffStrategy : использует
    TariffStrategy <|.. StandardTariff
    TariffStrategy <|.. DiscountTariff
```

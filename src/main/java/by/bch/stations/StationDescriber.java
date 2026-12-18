package by.bch.stations;

import java.util.Map;

/** Выдаёт короткое описание станции. Текст выбирается по типу из таблицы, без цепочки if. */
public class StationDescriber {

    private static final Map<StationType, String> DESCRIPTIONS = Map.of(
            StationType.PASSENGER, "пассажирская станция, посадка и высадка",
            StationType.FREIGHT, "грузовая станция, погрузка и выгрузка",
            StationType.SORTING, "сортировочная станция, формирование составов",
            StationType.PORT, "портовая станция, перевалка грузов"
    );

    public String describe(Station station) {
        String description = DESCRIPTIONS.get(station.getType());
        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип");
        }
        return station.getName() + ": " + description;
    }
}

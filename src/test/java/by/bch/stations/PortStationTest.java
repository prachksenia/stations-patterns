package by.bch.stations;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Новый тип PORT: описание берётся из таблицы StationDescriber, старые типы не правятся. */
class PortStationTest {

    @Test
    void portStationDescribesCargoTransshipment() {
        Station station = StationFactory.create(StationType.PORT, "Гомель-Порт");
        assertEquals("Гомель-Порт: портовая станция, перевалка грузов",
                new StationDescriber().describe(station));
    }
}

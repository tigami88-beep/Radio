import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RadioTest {

    @Test
    void testSetStationValid() {
        Radio radio = new Radio();
        radio.setStation(5);
        assertEquals(5, radio.getStation());
    }

    @Test
    void testSetStationInvalid() {
        Radio radio = new Radio();
        radio.setStation(10); // Невалидная станция
        assertEquals(0, radio.getStation()); // Должна остаться старая (0)

        radio.setStation(-1); // Невалидная станция
        assertEquals(0, radio.getStation());
    }

    @Test
    void testNextStation() {
        Radio radio = new Radio();
        radio.setStation(8);
        radio.next();
        assertEquals(9, radio.getStation());

        radio.next(); // Переход с 9 на 0
        assertEquals(0, radio.getStation());
    }

    @Test
    void testPrevStation() {
        Radio radio = new Radio();
        radio.setStation(1);
        radio.prev();
        assertEquals(0, radio.getStation());

        radio.prev(); // Переход с 0 на 9
        assertEquals(9, radio.getStation());
    }

    @Test
    void testIncreaseVolume() {
        Radio radio = new Radio();
        radio.increaseVolume();
        assertEquals(1, radio.getVolume());

        // Тест на границу 100
        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        assertEquals(100, radio.getVolume());

        radio.increaseVolume(); // Попытка превысить 100
        assertEquals(100, radio.getVolume());
    }

    @Test
    void testDecreaseVolume() {
        Radio radio = new Radio();
        // Установим громкость побольше
        for (int i = 0; i < 50; i++) {
            radio.increaseVolume();
        }

        radio.decreaseVolume();
        assertEquals(49, radio.getVolume());

        // Тест на границу 0
        for (int i = 0; i < 50; i++) {
            radio.decreaseVolume();
        }
        assertEquals(0, radio.getVolume());

        radio.decreaseVolume(); // Попытка уйти в минус
        assertEquals(0, radio.getVolume());
    }
}
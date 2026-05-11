public class Radio {
    private int currentStation;
    private int volume;

    // Конструктор по умолчанию
    public Radio() {
        this.currentStation = 0;
        this.volume = 0;
    }

    // Метод для прямого установки станции (с проверкой)
    public void setStation(int station) {
        if (station >= 0 && station <= 9) {
            this.currentStation = station;
        }
    }

    public int getStation() {
        return currentStation;
    }

    // Метод переключения на следующую станцию
    public void next() {
        if (currentStation == 9) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    // Метод переключения на предыдущую станtern
    public void prev() {
        if (currentStation == 0) {
            currentStation = 9;
        } else {
            currentStation--;
        }
    }

    // Метод увеличения громкости
    public void increaseVolume() {
        if (volume < 100) {
            volume++;
        }
    }

    // Метод уменьшения громкости
    public void decreaseVolume() {
        if (volume > 0) {
            volume--;
        }
    }

    public int getVolume() {
        return volume;
    }
}

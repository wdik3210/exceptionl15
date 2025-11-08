public class Main{
    public static void main(String[] args) {
        try {
            FootballPlayer player1 = new FootballPlayer("Лев Яшин", "Вратарь");
            System.out.println(player1);

            FootballPlayer player2 = new FootballPlayer("Игорь Акинфеев", "Тренер"); // Некорректная позиция
        } catch (PlayerPositionException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}

class PlayerPositionException extends Exception {
    public PlayerPositionException(String message) {
        super(message);
    }
}

// Класс для представления игрока
class FootballPlayer {
    private String name;
    private String position;

    // Допустимые позиции
    private static final String[] VALID_POSITIONS = {"Вратарь", "Защитник", "Полузащитник", "Нападающий"};

    public FootballPlayer(String name, String position) throws PlayerPositionException {
        this.name = name;
        if (!isValidPosition(position)) {
            throw new PlayerPositionException("Некорректная позиция игрока: " + position);
        }
        this.position = position;
    }

    private boolean isValidPosition(String position) {
        for (String valid : VALID_POSITIONS) {
            if (valid.equalsIgnoreCase(position)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Игрок: " + name + ", Позиция: " + position;
    }
}

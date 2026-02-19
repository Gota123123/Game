import java.util.*;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }
}

class Game {

    private final Deck deck = new Deck();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {

        int totalScore = 0;

        // две стартовые карты
        totalScore += drawAndShowCard();
        totalScore += drawAndShowCard();

        while (true) {

            System.out.println("Очков = " + totalScore);

            if (totalScore == 21) {
                System.out.println("Вы выиграли!");
                return;
            }

            if (totalScore > 21) {
                System.out.println("Вы проиграли!");
                return;
            }

            System.out.print("Ещё? (y/n): ");
            String answer = scanner.nextLine();

            if (!answer.equalsIgnoreCase("y")) {
                System.out.println("Игра завершена. Ваш результат: " + totalScore);
                return;
            }

            totalScore += drawAndShowCard();
        }
    }

    private int drawAndShowCard() {

        Card card = deck.draw();

        if (card == null) {
            System.out.println("Карты закончились!");
            return 0;
        }

        System.out.println("Выпала карта: " + card);
        return card.getValue();
    }
}

class Deck {

    private final List<Card> cards = new ArrayList<>();

    public Deck() {
        initialize();
        shuffle();
    }

    private void initialize() {

        String[] suits = {"крести", "треф", "буби", "пики"};
        String[] ranks = {"6", "7", "8", "9", "10", "король", "дама", "валет", "туз"};
        int[] values = {6, 7, 8, 9, 10, 4, 3, 2, 1};

        for (String suit : suits) {
            for (int i = 0; i < ranks.length; i++) {
                cards.add(new Card(
                        values[i] + " очков, " + ranks[i] + ", " + suit,
                        values[i]
                ));
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card draw() {
        if (cards.isEmpty()) {
            return null;
        }
        return cards.remove(0);
    }
}

class Card {

    private final String name;
    private final int value;

    public Card(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return name;
    }
}

import java.util.*;

public class Game {

    private Board board;
    private Queue<Player> players;
    private Dice dice;
    private Scanner sc;

    public Game(int size, List<String> names, String level) {

        board = new Board(size);
        dice = new Dice();
        players = new LinkedList<>();
        sc = new Scanner(System.in);

        for(String name : names) {
            players.add(new Player(name));
        }

        DifficultyStrategy strategy =
                level.equalsIgnoreCase("easy") ? new EasyStrategy() : new HardStrategy();

        strategy.setupBoard(board, size);
    }

    public void startGame() {

        int target = board.getSize() * board.getSize();

        while(players.size() > 1) {

            Player current = players.poll();

            // 🎮 PLAYER INTERACTION
            System.out.println("\n" + current.getName() + "'s turn. Press ENTER to roll dice...");
            sc.nextLine();

            int diceValue = dice.roll();
            System.out.println(current.getName() + " rolled: " + diceValue);

            int newPos = move(current, diceValue);

            int oldPos = newPos;
            newPos = board.applyEntities(newPos);

            // extra clarity
            if(oldPos != newPos) {
                System.out.println("Position changed from " + oldPos + " to " + newPos);
            }

            current.setPosition(newPos);

            System.out.println(current.getName() + " moved to: " + newPos);

            if(newPos == target) {
                current.win();
            } else {
                players.add(current);
            }
        }
    }

    private int move(Player player, int diceValue) {

        int newPos = player.getPosition() + diceValue;
        int limit = board.getSize() * board.getSize();

        if(newPos > limit) {
            System.out.println("Move exceeds board. Staying at same position.");
            return player.getPosition();
        }

        return newPos;
    }
}
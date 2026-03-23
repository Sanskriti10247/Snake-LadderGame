
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter board size (n): ");
        int size = sc.nextInt();

        System.out.print("Enter number of players: ");
        int numPlayers = sc.nextInt();
        sc.nextLine();

        List<String> names = new ArrayList<>();

        for(int i = 0; i < numPlayers; i++) {
            System.out.print("Enter player " + (i+1) + " name: ");
            names.add(sc.nextLine());
        }

        System.out.print("Enter difficulty (easy/hard): ");
        String level = sc.nextLine();

        Game game = new Game(size, names, level);
        game.startGame();
    }
}
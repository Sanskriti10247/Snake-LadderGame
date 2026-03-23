import java.util.*;

public class EasyStrategy implements DifficultyStrategy {

    public void setupBoard(Board board, int size) {

        Random rand = new Random();
        int count = size / 2;
        int limit = size * size;

        while(count > 0) {

            int head = rand.nextInt(limit - 1) + 2;
            int tail = rand.nextInt(head - 1) + 1;

            board.addEntity(new Snake(head, tail));

            int start = rand.nextInt(limit - 1) + 1;
            int end = rand.nextInt(limit - start) + start + 1;

            board.addEntity(new Ladder(start, end));

            count--;
        }
    }
}
import java.util.*;

public class Board {

    private int size;
    private List<BoardEntity> entities;

    public Board(int size) {
        this.size = size;
        entities = new ArrayList<>();
    }

    public int getSize() {
        return size;
    }

    public void addEntity(BoardEntity entity) {
        entities.add(entity);
    }

    public int applyEntities(int position) {
        for(BoardEntity entity : entities) {
            position = entity.apply(position);
        }
        return position;
    }
}
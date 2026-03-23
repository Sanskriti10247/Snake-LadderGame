public class Snake extends BoardEntity {

    public Snake(int head, int tail) {
        super(head, tail);
    }

    @Override
    public int apply(int position) {
        if(position == start) {
            System.out.println("Snake bite " + start + " -> " + end);
            return end;
        }
        return position;
    }
}
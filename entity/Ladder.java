public class Ladder extends BoardEntity {

    public Ladder(int start, int end) {
        super(start, end);
    }

    @Override
    public int apply(int position) {
        if(position == start) {
            System.out.println("Climb ladder " + start + " -> " + end);
            return end;
        }
        return position;
    }
}
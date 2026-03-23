public abstract class BoardEntity {

    protected int start;
    protected int end;

    public BoardEntity(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public abstract int apply(int position);
}
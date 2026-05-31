package entity;

public class LadderEntity extends BaseEntity {
    private final GameEntity game;
    private final int head;
    private final int tail;

    public LadderEntity(GameEntity game, int head, int tail) {
        this.game = game;
        this.head = head;
        this.tail = tail;
    }

    public GameEntity getGame() {
        return game;
    }

    public int getHead() {
        return head;
    }

    public int getTail() {
        return tail;
    }

    @Override
    public String toString() {
        return "LadderEntity{" +
                "game=" + game +
                ", head=" + head +
                ", tail=" + tail +
                '}';
    }
}

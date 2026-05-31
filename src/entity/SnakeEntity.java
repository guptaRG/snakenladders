package entity;

public class SnakeEntity extends BaseEntity {
    private final GameEntity game;
    private final int head;
    private final int tail;

    public SnakeEntity(GameEntity game, int head, int tail) {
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
        return "SnakeEntity{" +
                "game=" + game +
                ", head=" + head +
                ", tail=" + tail +
                '}';
    }
}

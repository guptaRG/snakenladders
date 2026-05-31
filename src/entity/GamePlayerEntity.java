package entity;

public class GamePlayerEntity extends BaseEntity {
    private final GameEntity game;
    private final PlayerEntity player;
    private int currentPosition;
    private boolean turn;
    private String color;
    private int rank;
    private GamePlayerEntity nextTurnPlayer;

    public GamePlayerEntity(GameEntity game, PlayerEntity player, boolean turn, String color,
                            GamePlayerEntity nextTurnPlayer) {
        super();
        this.game = game;
        this.player = player;
        this.turn = turn;
        this.color = color;
        this.nextTurnPlayer = nextTurnPlayer;
        this.currentPosition = 0;
        this.rank = 0;
    }

    public GameEntity getGame() {
        return game;
    }

    public PlayerEntity getPlayer() {
        return player;
    }

    public boolean hasCompletedGame() {
        return currentPosition == game.getLastPosition();
    }

    public int getCurrentPosition() {
        return currentPosition;
    }

    public void setCurrentPosition(int currentPosition) {
        this.currentPosition = currentPosition;
    }

    public boolean isTurn() {
        return turn;
    }

    public void setTurn(boolean turn) {
        this.turn = turn;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public GamePlayerEntity getNextTurnPlayer() {
        return nextTurnPlayer;
    }

    public void setNextTurnPlayer(GamePlayerEntity nextTurnPlayer) {
        this.nextTurnPlayer = nextTurnPlayer;
    }

    @Override
    public String toString() {
        return "GamePlayerEntity{" +
                "player=" + player +
                ", currentPosition=" + currentPosition +
                ", turn=" + turn +
                ", color='" + color + '\'' +
                ", rank=" + rank +
                ", nextTurnPlayer=" + nextTurnPlayer +
                '}';
    }
}

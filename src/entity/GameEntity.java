package entity;

import model.enums.GameType;
import service.game.dice.Dice;

public class GameEntity extends BaseEntity {
    private final Dice dice;
    private final int lastPosition;
    private final GameType type;
    private GamePlayerEntity firstTurnPlayer;

    public GameEntity(Dice dice, int lastPosition, GameType type) {
        super();
        this.dice = dice;
        this.lastPosition = lastPosition;
        this.type = type;
    }

    public Dice getDice() {
        return dice;
    }

    public int getLastPosition() {
        return lastPosition;
    }

    public GameType getType() {
        return type;
    }

    public GamePlayerEntity getFirstTurnPlayer() {
        return firstTurnPlayer;
    }

    public void setFirstTurnPlayer(GamePlayerEntity firstTurnPlayer) {
        this.firstTurnPlayer = firstTurnPlayer;
    }

    @Override
    public String toString() {
        return "GameEntity{" +
                "dice=" + dice +
                ", lastPosition=" + lastPosition +
                ", type=" + type +
                ", firstTurnPlayer=" + firstTurnPlayer +
                '}';
    }
}

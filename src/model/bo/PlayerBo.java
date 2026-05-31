package model.bo;

import entity.PlayerEntity;

public class PlayerBo {
    private PlayerEntity player;
    private String playerColor;

    public PlayerBo(PlayerEntity player, String playerColor) {
        this.player = player;
        this.playerColor = playerColor;
    }

    public PlayerEntity getPlayer() {
        return player;
    }

    public void setPlayer(PlayerEntity player) {
        this.player = player;
    }

    public String getPlayerColor() {
        return playerColor;
    }

    public void setPlayerColor(String playerColor) {
        this.playerColor = playerColor;
    }
}

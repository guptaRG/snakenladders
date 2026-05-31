package service.game;

import entity.GameEntity;
import entity.GamePlayerEntity;

import java.util.List;

public interface GamePlayerService {
    List<GamePlayerEntity> getPlayersPlayingGame(GameEntity game);
}

package service.game;

import entity.GameEntity;
import model.request.CreateGameRequest;

public interface GameService {
    GameEntity create(CreateGameRequest request);
    void simulate(GameEntity gameEntity);
}

package service.game;

import entity.GameEntity;
import entity.GamePlayerEntity;
import exception.InsufficientPlayersException;
import repository.inmemory.GamePlayerRepository;

import java.util.List;
import java.util.Objects;

public class GamePlayerServiceImplV1 implements GamePlayerService {
    private final GamePlayerRepository gamePlayerRepository;

    public GamePlayerServiceImplV1(GamePlayerRepository gamePlayerRepository) {
        this.gamePlayerRepository = gamePlayerRepository;
    }

    @Override
    public List<GamePlayerEntity> getPlayersPlayingGame(GameEntity game) {
        List<GamePlayerEntity> allPlayers = gamePlayerRepository.getAllByGame(game);
        if (Objects.isNull(allPlayers) || allPlayers.size() <= 1) {
            throw new InsufficientPlayersException();
        }
        return allPlayers;
    }
}

package repository.inmemory;

import entity.GameEntity;
import entity.GamePlayerEntity;
import exception.EntityNotFoundException;
import exception.InvalidRankException;

import java.util.*;

public class GamePlayerRepository extends AbstractInMemoryRepository<GamePlayerEntity> {
    private final Map<GameEntity, Map<Integer, GamePlayerEntity>> ranksByGame;
    private final Map<GameEntity, List<GamePlayerEntity>> playersByGame;

    public GamePlayerRepository() {
        super();
        this.ranksByGame = new HashMap<>();
        this.playersByGame = new HashMap<>();
    }

    @Override
    public GamePlayerEntity save(GamePlayerEntity gamePlayerEntity) {
        gamePlayerEntity = super.save(gamePlayerEntity);
        playersByGame.put(gamePlayerEntity.getGame(), playersByGame.getOrDefault(gamePlayerEntity.getGame(),
                new ArrayList<>()));
        playersByGame.get(gamePlayerEntity.getGame()).add(gamePlayerEntity);
        return gamePlayerEntity;
    }

    @Override
    public GamePlayerEntity update(GamePlayerEntity gamePlayerEntity) {
        gamePlayerEntity = super.update(gamePlayerEntity);
        if (gamePlayerEntity.getRank() > 0) {
            ranksByGame.putIfAbsent(gamePlayerEntity.getGame(), new HashMap<>());
            ranksByGame.get(gamePlayerEntity.getGame()).put(gamePlayerEntity.getRank(), gamePlayerEntity);
        }
        return gamePlayerEntity;
    }

    public List<GamePlayerEntity> getAllByGame(GameEntity gameEntity) {
        if (playersByGame.containsKey(gameEntity)) {
            return playersByGame.get(gameEntity).stream().filter(GamePlayerEntity::isActive).toList();
        }
        throw new EntityNotFoundException(GamePlayerEntity.class);
    }

    public Map<Integer, GamePlayerEntity> getAllRanksByGame(GameEntity gameEntity) {
        return ranksByGame.getOrDefault(gameEntity, new HashMap<>());
    }
}

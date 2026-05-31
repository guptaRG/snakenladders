package repository.inmemory;

import entity.GameEntity;
import entity.LadderEntity;
import entity.SnakeEntity;
import exception.EntityNotFoundException;
import exception.InvalidRequestException;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class LadderRepository extends AbstractInMemoryRepository<LadderEntity> {
    private final Map<GameEntity, Map<Integer, LadderEntity>> tailByGameIdx;

    public LadderRepository() {
        super();
        this.tailByGameIdx = new HashMap<>();
    }

    @Override
    public LadderEntity save(LadderEntity entity) {
        super.save(entity);
        tailByGameIdx.putIfAbsent(entity.getGame(), new HashMap<>());
        if (tailByGameIdx.get(entity.getGame()).containsKey(entity.getTail())) {
            throw new InvalidRequestException("A ladder with this tail already exists");
        }
        tailByGameIdx.get(entity.getGame()).put(entity.getTail(), entity);
        return entity;
    }

    @Override
    public LadderEntity delete(LadderEntity entity) {
        entity = super.delete(entity);
        tailByGameIdx.getOrDefault(entity.getGame(), new HashMap<>()).remove(entity.getTail());
        return entity;
    }

    public Optional<LadderEntity> getByGameTail(GameEntity game, int tail) {
        if (!tailByGameIdx.containsKey(game)) {
            throw new EntityNotFoundException(GameEntity.class);
        }
        if (tailByGameIdx.get(game).containsKey(tail)) {
            return Optional.of(tailByGameIdx.get(game).get(tail));
        }
        return Optional.empty();
    }
}

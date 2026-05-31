package repository.inmemory;

import entity.GameEntity;
import entity.SnakeEntity;
import exception.EntityNotFoundException;
import exception.InvalidRequestException;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SnakeRepository extends AbstractInMemoryRepository<SnakeEntity> {
    private final Map<GameEntity, Map<Integer, SnakeEntity>> headByGameIdx;

    public SnakeRepository() {
        super();
        headByGameIdx = new HashMap<>();
    }

    @Override
    public SnakeEntity save(SnakeEntity entity) {
        super.save(entity);
        headByGameIdx.putIfAbsent(entity.getGame(), new HashMap<>());
        if (headByGameIdx.get(entity.getGame()).containsKey(entity.getHead())) {
            throw new InvalidRequestException("A snake with this head already exists");
        }
        headByGameIdx.get(entity.getGame()).put(entity.getHead(), entity);
        return entity;
    }

    @Override
    public SnakeEntity delete(SnakeEntity entity) {
         entity = super.delete(entity);
        headByGameIdx.getOrDefault(entity.getGame(), new HashMap<>()).remove(entity.getHead());
        return entity;
    }

    public Optional<SnakeEntity> getByGameHead(GameEntity game, int head) {
        if (!headByGameIdx.containsKey(game)) {
            throw new EntityNotFoundException(GameEntity.class);
        }
        if (headByGameIdx.get(game).containsKey(head)) {
            return Optional.of(headByGameIdx.get(game).get(head));
        }
        return Optional.empty();
    }
}

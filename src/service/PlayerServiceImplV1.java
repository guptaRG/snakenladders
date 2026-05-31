package service;

import entity.PlayerEntity;
import model.request.CreatePlayerRequest;
import repository.inmemory.PlayerRepository;

public class PlayerServiceImplV1 implements PlayerService {
    private final PlayerRepository playerRepository;

    public PlayerServiceImplV1(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public PlayerEntity create(CreatePlayerRequest request) {
        return playerRepository.save(new PlayerEntity(request.playerName()));
    }
}

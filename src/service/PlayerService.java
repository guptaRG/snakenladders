package service;

import entity.PlayerEntity;
import model.request.CreatePlayerRequest;

public interface PlayerService {
    PlayerEntity create(CreatePlayerRequest request);
}

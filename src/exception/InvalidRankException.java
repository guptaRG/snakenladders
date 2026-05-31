package exception;

import entity.PlayerEntity;

public class InvalidRankException extends RuntimeException {

    public InvalidRankException(int rank, PlayerEntity playerEntity) {
        super(String.format("Invalid rank %d assigned to %s", rank, playerEntity.getName()));
    }
}

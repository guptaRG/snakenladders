package exception;

public class InsufficientPlayersException extends RuntimeException {

    public InsufficientPlayersException() {
        super("Insufficient players to start the game");
    }
}

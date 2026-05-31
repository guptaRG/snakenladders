package exception;

public class SimulationException extends RuntimeException {

    public SimulationException(String reason) {
        super(String.format("Simulation failed with the reason %s", reason));
    }
}

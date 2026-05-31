package service.game.dice;

import java.util.Random;

public class SixFaceSimpleDice implements Dice {

    @Override
    public int getNumber() {
        return 1 + new Random().nextInt(6);
    }
}

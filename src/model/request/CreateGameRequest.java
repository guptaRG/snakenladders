package model.request;

import model.bo.PlayerBo;
import model.enums.GameType;
import service.game.dice.Dice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public record CreateGameRequest(int totalCells, List<PlayerBo> players, Dice dice, GameType gameType,
                                List<CreateSnakeRequest> snakes, List<CreateLadderRequest> ladders) {

    public boolean isValid() {
        return (totalCells & 1) == 0 &&
                arePlayersValid() &&
                Objects.nonNull(snakes) &&
                Objects.nonNull(ladders) &&
                snakes.stream()
                        .noneMatch(snake -> snake.head() == totalCells || snake.head() <= snake.tail()) &&
                ladders.stream().noneMatch(ladder -> ladder.head() <= ladder.tail()) &&
                !areConflictingHeadTails();
    }

    private boolean areConflictingHeadTails() {
        Map<Integer, Integer> snakeHeadsFrequency = new HashMap<>();
        snakes.forEach(snake -> snakeHeadsFrequency.put(snake.head(),
                snakeHeadsFrequency.getOrDefault(snake.head(), 0) + 1));
        if (snakeHeadsFrequency.values().stream().anyMatch(value -> value > 1)) {
            return true;
        }
        Map<Integer, Integer> ladderTailsFrequency = new HashMap<>();
        ladders.forEach(ladder -> ladderTailsFrequency.put(ladder.tail(),
                ladderTailsFrequency.getOrDefault(ladder.tail(), 0) + 1));
        if (ladderTailsFrequency.values().stream().anyMatch(value -> value > 1)) {
            return true;
        }
        return ladders.stream().anyMatch(ladder -> snakeHeadsFrequency.containsKey(ladder.tail()));
    }

    private boolean arePlayersValid() {
        if (Objects.nonNull(players) &&
                players.size() > 1 &&
                players.stream().map(PlayerBo::getPlayer).distinct().count() == players.size()) {
            Map<String, Integer> colorFrequency = new HashMap<>();
            players.forEach(player -> colorFrequency.put(player.getPlayerColor(),
                    colorFrequency.getOrDefault(player.getPlayerColor(), 0) + 1));
            return colorFrequency.values().stream().allMatch(value -> value == 1);
        }
        return false;
    }
}

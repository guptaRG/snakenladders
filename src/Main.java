import entity.GameEntity;
import entity.PlayerEntity;
import model.bo.PlayerBo;
import model.enums.GameType;
import model.request.CreateGameRequest;
import model.request.CreateLadderRequest;
import model.request.CreatePlayerRequest;
import model.request.CreateSnakeRequest;
import repository.inmemory.*;
import service.PlayerService;
import service.PlayerServiceImplV1;
import service.game.GamePlayerService;
import service.game.GamePlayerServiceImplV1;
import service.game.GameService;
import service.game.GameServiceImplV1;
import service.game.dice.SixFaceSimpleDice;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Repository init
            GameRepository gameRepository = new GameRepository();
            GamePlayerRepository gamePlayerRepository = new GamePlayerRepository();
            PlayerRepository playerRepository = new PlayerRepository();
            SnakeRepository snakeRepository = new SnakeRepository();
            LadderRepository ladderRepository = new LadderRepository();

            // Service init
            GamePlayerService gamePlayerService = new GamePlayerServiceImplV1(gamePlayerRepository);
            GameService gameService = new GameServiceImplV1(gameRepository, gamePlayerRepository, gamePlayerService,
                    snakeRepository, ladderRepository);
            PlayerService playerService = new PlayerServiceImplV1(playerRepository);

            // Entity init
            PlayerEntity player1 = playerService.create(new CreatePlayerRequest("Gaurav"));
            PlayerEntity player2 = playerService.create(new CreatePlayerRequest("Sagar"));
            List<CreateSnakeRequest> snakes = List.of(new CreateSnakeRequest(62, 5),
                    new CreateSnakeRequest(33, 6),
                    new CreateSnakeRequest(49, 9),
                    new CreateSnakeRequest(88, 16),
                    new CreateSnakeRequest(41, 20),
                    new CreateSnakeRequest(56, 53),
                    new CreateSnakeRequest(98, 64),
                    new CreateSnakeRequest(93, 73),
                    new CreateSnakeRequest(95, 75));
            List<CreateLadderRequest> ladders = List.of(new CreateLadderRequest(37, 2),
                    new CreateLadderRequest(46, 27),
                    new CreateLadderRequest(32, 10),
                    new CreateLadderRequest(68, 51),
                    new CreateLadderRequest(79, 61),
                    new CreateLadderRequest(84, 65),
                    new CreateLadderRequest(91, 71),
                    new CreateLadderRequest(100, 81));

            GameEntity gameEntity = gameService.create(new CreateGameRequest(100,
                    List.of(new PlayerBo(player1, "green"), new PlayerBo(player2, "blue")),
                    new SixFaceSimpleDice(), GameType.FIND_THE_WINNER, snakes, ladders));
            System.out.println();
            gameService.simulate(gameEntity);
            System.out.println();
            System.out.println("Player ranks: " + gamePlayerRepository.getAllRanksByGame(gameEntity));
        } catch (Exception e) {
            System.out.printf("Failed: %s\n", e.getMessage());
        }
    }
}

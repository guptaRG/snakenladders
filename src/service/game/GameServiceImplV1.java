package service.game;

import constants.IntegerConstants;
import constants.StringConstants;
import entity.*;
import exception.EntityNotFoundException;
import exception.InvalidRequestException;
import exception.SimulationException;
import model.enums.GameType;
import model.request.CreateGameRequest;
import repository.inmemory.GamePlayerRepository;
import repository.inmemory.GameRepository;
import repository.inmemory.LadderRepository;
import repository.inmemory.SnakeRepository;

import java.util.*;

public class GameServiceImplV1 implements GameService{
    private final GameRepository gameRepository;
    private final GamePlayerRepository gamePlayerRepository;
    private final GamePlayerService gamePlayerService;
    private final SnakeRepository snakeRepository;
    private final LadderRepository ladderRepository;

    public GameServiceImplV1(GameRepository gameRepository, GamePlayerRepository gamePlayerRepository,
                             GamePlayerService gamePlayerService, SnakeRepository snakeRepository,
                             LadderRepository ladderRepository) {
        this.gameRepository = gameRepository;
        this.gamePlayerRepository = gamePlayerRepository;
        this.gamePlayerService = gamePlayerService;
        this.snakeRepository = snakeRepository;
        this.ladderRepository = ladderRepository;
    }

    @Override
    public GameEntity create(CreateGameRequest request) {
        if (!request.isValid()) {
            throw new InvalidRequestException("Invalid create game request");
        }
        GameEntity game = gameRepository.save(new GameEntity(request.dice(), request.totalCells(), request.gameType()));
        List<GamePlayerEntity> gamePlayers = new ArrayList<>();
        int gamePlayersSize = request.players().size();
        GamePlayerEntity nextTurnPlayer = null;
        for (int i = gamePlayersSize - 1; i >= 0; i--) {
            GamePlayerEntity newGamePlayer = new GamePlayerEntity(game, request.players().get(i).getPlayer(), i == 0,
                    request.players().get(i).getPlayerColor(), nextTurnPlayer);
            gamePlayers.add(newGamePlayer);
            nextTurnPlayer = newGamePlayer;
        }
        game.setFirstTurnPlayer(gamePlayers.get(gamePlayersSize - 1));
        gameRepository.update(game);
        gamePlayers.get(0).setNextTurnPlayer(nextTurnPlayer);
        gamePlayerRepository.saveAll(gamePlayers);
        snakeRepository.saveAll(request
                .snakes()
                .stream()
                .map(snake -> new SnakeEntity(game, snake.head(), snake.tail()))
                .toList());
        ladderRepository.saveAll(request
                .ladders()
                .stream()
                .map(ladder -> new LadderEntity(game, ladder.head(), ladder.tail()))
                .toList());
        return game;
    }

    @Override
    public void simulate(GameEntity gameEntity) {
        List<GamePlayerEntity> allPlayers;
        Map<Integer, GamePlayerEntity> rankedGamePlayers;
        do {
            int diceNumber = gameEntity.getDice().getNumber();
            allPlayers = gamePlayerService.getPlayersPlayingGame(gameEntity);
            Optional<GamePlayerEntity> optionalCurrentPlayer = allPlayers.stream()
                    .filter(GamePlayerEntity::isTurn)
                    .findFirst();
            if (optionalCurrentPlayer.isEmpty()) {
                throw new SimulationException("no player with turn");
            }
            int oldPosition = optionalCurrentPlayer.get().getCurrentPosition();
            GamePlayerEntity currentPlayer = handleNewPlayerPosition(optionalCurrentPlayer.get(),
                    oldPosition + diceNumber);
            GamePlayerEntity nextTurnPlayer = currentPlayer.getNextTurnPlayer();
            if (currentPlayer.getCurrentPosition() == gameEntity.getLastPosition()) {
                currentPlayer.setRank(getNextRank(allPlayers));
                currentPlayer = removePlayerTurn(allPlayers, currentPlayer);
            }
            // Change turn
            currentPlayer.setTurn(false);
            nextTurnPlayer.setTurn(true);
            gamePlayerRepository.update(currentPlayer);
            gamePlayerRepository.update(nextTurnPlayer);
            printTurn(oldPosition, currentPlayer.getPlayer(), diceNumber, currentPlayer.getCurrentPosition());
            rankedGamePlayers = gamePlayerRepository.getAllRanksByGame(gameEntity);
        } while (!hasGameEnded(gameEntity, allPlayers, rankedGamePlayers));
    }

    public GamePlayerEntity removePlayerTurn(List<GamePlayerEntity> allPlayers, GamePlayerEntity player) {
        GamePlayerEntity head = player.getGame().getFirstTurnPlayer();
        GamePlayerEntity prev = null;
        while (head != null) {
            if (head == player) {
                if (prev == null) {
                    player.getGame().setFirstTurnPlayer(head.getNextTurnPlayer());
                    gameRepository.update(player.getGame());
                } else {
                    prev.setNextTurnPlayer(head.getNextTurnPlayer());
                    gamePlayerRepository.update(prev);
                }
                head.setNextTurnPlayer(null);
                return gamePlayerRepository.update(head);
            }
            prev = head;
            head = head.getNextTurnPlayer();
        }
        throw new EntityNotFoundException(GamePlayerEntity.class);
    }

    private boolean hasGameEnded(GameEntity gameEntity, List<GamePlayerEntity> allPlayers,
                                 Map<Integer, GamePlayerEntity> rankedGamePlayers) {

        boolean findLoserGameEnd = gameEntity.getType() == GameType.FIND_THE_LOSER &&
                rankedGamePlayers.containsKey(allPlayers.size());
        boolean findWinnerGameEnd = gameEntity.getType() == GameType.FIND_THE_WINNER &&
                rankedGamePlayers.containsKey(IntegerConstants.RANK_1);
        return findLoserGameEnd || findWinnerGameEnd;
    }

    private GamePlayerEntity handleNewPlayerPosition(GamePlayerEntity player, int newPosition) {
        if (newPosition > player.getGame().getLastPosition()) {
            return player;
        }
        Optional<SnakeEntity> snake = Optional.empty();
        Optional<LadderEntity> ladder = Optional.empty();
        do {
            if (snake.isPresent()) {
                newPosition = snake.get().getTail();
            } else if (ladder.isPresent()) {
                newPosition = ladder.get().getHead();
            }
            player.setCurrentPosition(newPosition);
            snake = snakeRepository.getByGameHead(player.getGame(), newPosition);
            ladder = ladderRepository.getByGameTail(player.getGame(), newPosition);
        } while (newPosition < player.getGame().getLastPosition() && (snake.isPresent() || ladder.isPresent()));
        return gamePlayerRepository.update(player);
    }

    private int getNextRank(List<GamePlayerEntity> allPlayers) {
        Optional<GamePlayerEntity> optionalMaxRankPlayer = allPlayers.stream()
                .max(Comparator.comparingInt(GamePlayerEntity::getRank));
        if (optionalMaxRankPlayer.isPresent()) {
            return optionalMaxRankPlayer.get().getRank() + 1;
        }
        throw new EntityNotFoundException(GamePlayerEntity.class);
    }

    private void printTurn(int oldPosition, PlayerEntity player, int diceNumber, int newPosition) {
        System.out.println(String.format(StringConstants.TURN_PRINT_FORMAT, player.getName(), diceNumber, oldPosition,
                newPosition));
    }
}

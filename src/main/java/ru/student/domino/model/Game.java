package ru.student.domino.model;

import ru.student.domino.exception.InvalidMoveException;
import java.util.ArrayList;
import java.util.List;

/** Управляет раздачей, ходами и состоянием партии. */
public class Game {
    private final Player human = new Player("Игрок");
    private final Player computer = new Player("Компьютер");
    private final GameBoard board = new GameBoard();
    private final List<DominoTile> boneyard;
    private GameStatus status = GameStatus.IN_PROGRESS;
    private boolean humanTurn = true;
    private int consecutivePasses;

    /** Создаёт новую партию и раздаёт каждому игроку по семь костяшек. */
    public Game() {
        List<DominoTile> tiles = new DominoSet().shuffledTiles();
        for (int i = 0; i < 7; i++) human.addTile(tiles.get(i));
        for (int i = 7; i < 14; i++) computer.addTile(tiles.get(i));
        boneyard = new ArrayList<>(tiles.subList(14, tiles.size()));
    }

    /** Возвращает игрока. */
    public Player getHuman() { return human; }
    /** Возвращает компьютерного соперника. */
    public Player getComputer() { return computer; }
    /** Возвращает игровое поле. */
    public GameBoard getBoard() { return board; }
    /** Возвращает состояние партии. */
    public GameStatus getStatus() { return status; }
    /** Проверяет, чей сейчас ход. */
    public boolean isHumanTurn() { return humanTurn; }
    /** Возвращает количество костяшек в базаре. */
    public int boneyardSize() { return boneyard.size(); }

    /** Берёт одну костяшку из базара для текущего игрока. */
    public boolean drawForCurrentPlayer() {
        if (status != GameStatus.IN_PROGRESS || boneyard.isEmpty()) return false;
        currentPlayer().addTile(boneyard.remove(0));
        return true;
    }

    /** Размещает костяшку текущего игрока на поле. */
    public void playCurrentTile(int index, BoardSide side) throws InvalidMoveException {
        if (status != GameStatus.IN_PROGRESS) throw new InvalidMoveException("Партия уже завершена");
        Player player = currentPlayer();
        DominoTile tile;
        try { tile = player.getHand().get(index); }
        catch (IndexOutOfBoundsException e) { throw new InvalidMoveException("Неверный номер костяшки"); }
        board.place(tile, side);
        player.removeTile(index);
        consecutivePasses = 0;
        updateAfterMove();
        humanTurn = !humanTurn;
    }

    /** Передаёт ход, если у игрока нет допустимого хода и базар пуст. */
    public void pass() {
        if (status != GameStatus.IN_PROGRESS) return;
        consecutivePasses++;
        if (consecutivePasses >= 2) finishBlockedGame();
        humanTurn = !humanTurn;
    }

    /** Проверяет, может ли текущий игрок сделать ход. */
    public boolean currentPlayerCanPlay() {
        if (board.isEmpty()) return !currentPlayer().getHand().isEmpty();
        return currentPlayer().canPlayOn(board.leftValue()) || currentPlayer().canPlayOn(board.rightValue());
    }

    private Player currentPlayer() { return humanTurn ? human : computer; }

    private void updateAfterMove() {
        if (human.handSize() == 0) status = GameStatus.PLAYER_WON;
        else if (computer.handSize() == 0) status = GameStatus.COMPUTER_WON;
    }

    private void finishBlockedGame() {
        int humanPoints = human.getHand().stream().mapToInt(DominoTile::points).sum();
        int computerPoints = computer.getHand().stream().mapToInt(DominoTile::points).sum();
        if (humanPoints < computerPoints) status = GameStatus.PLAYER_WON;
        else if (computerPoints < humanPoints) status = GameStatus.COMPUTER_WON;
        else status = GameStatus.DRAW;
    }
}

package ru.student.domino.model;

import org.junit.jupiter.api.Test;
import ru.student.domino.exception.InvalidMoveException;
import static org.junit.jupiter.api.Assertions.*;

class GameBoardTest {
    @Test void placesFirstTile() throws Exception {
        GameBoard board = new GameBoard();
        board.place(new DominoTile(2, 5), BoardSide.RIGHT);
        assertEquals(2, board.leftValue());
        assertEquals(5, board.rightValue());
    }
    @Test void attachesTileToRightAndOrientsIt() throws Exception {
        GameBoard board = new GameBoard();
        board.place(new DominoTile(2, 5), BoardSide.RIGHT);
        board.place(new DominoTile(1, 5), BoardSide.RIGHT);
        assertEquals(1, board.rightValue());
    }
    @Test void attachesTileToLeft() throws Exception {
        GameBoard board = new GameBoard();
        board.place(new DominoTile(2, 5), BoardSide.RIGHT);
        board.place(new DominoTile(2, 4), BoardSide.LEFT);
        assertEquals(4, board.leftValue());
    }
    @Test void rejectsInvalidPlacement() throws Exception {
        GameBoard board = new GameBoard();
        board.place(new DominoTile(1, 2), BoardSide.RIGHT);
        assertThrows(InvalidMoveException.class, () -> board.place(new DominoTile(4, 5), BoardSide.RIGHT));
    }
}

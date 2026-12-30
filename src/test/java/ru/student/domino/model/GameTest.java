package ru.student.domino.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    @Test void dealsSevenTilesToEachPlayer() {
        Game game = new Game();
        assertEquals(7, game.getHuman().handSize());
        assertEquals(7, game.getComputer().handSize());
        assertEquals(14, game.boneyardSize());
    }
    @Test void startsWithHumanTurn() { assertTrue(new Game().isHumanTurn()); }
    @Test void drawingAddsOneTile() {
        Game game = new Game();
        int before = game.getHuman().handSize();
        assertTrue(game.drawForCurrentPlayer());
        assertEquals(before + 1, game.getHuman().handSize());
    }
    @Test void drawingFromEmptyBoneyardReturnsFalse() {
        Game game = new Game();
        for (int i = 0; i < 14; i++) game.drawForCurrentPlayer();
        assertFalse(game.drawForCurrentPlayer());
    }
}

package ru.student.domino.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DominoTileTest {
    @Test void acceptsBoundaryValues() { assertDoesNotThrow(() -> new DominoTile(0, 6)); }
    @Test void rejectsNegativeValue() { assertThrows(IllegalArgumentException.class, () -> new DominoTile(-1, 2)); }
    @Test void rejectsValueAboveSix() { assertThrows(IllegalArgumentException.class, () -> new DominoTile(2, 7)); }
    @Test void normalizesOrder() { assertEquals(new DominoTile(1, 5), new DominoTile(5, 1)); }
    @Test void equalTilesHaveSameHashCode() {
        assertEquals(new DominoTile(2, 4), new DominoTile(4, 2));
        assertEquals(new DominoTile(2, 4).hashCode(), new DominoTile(4, 2).hashCode());
    }
    @Test void calculatesPoints() { assertEquals(9, new DominoTile(4, 5).points()); }
}

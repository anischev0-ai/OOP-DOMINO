package ru.student.domino.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DominoSetTest {
    @Test void containsTwentyEightTiles() { assertEquals(28, new DominoSet().size()); }
    @Test void allTilesAreUnique() {
        var tiles = new DominoSet().getTiles();
        assertEquals(28, tiles.stream().distinct().count());
    }
    @Test void returnedListCannotBeChanged() {
        assertThrows(UnsupportedOperationException.class, () -> new DominoSet().getTiles().clear());
    }
}

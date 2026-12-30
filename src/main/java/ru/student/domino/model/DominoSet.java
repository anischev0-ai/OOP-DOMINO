package ru.student.domino.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Полный набор из 28 костяшек домино. */
public class DominoSet {
    private final List<DominoTile> tiles;

    /** Создаёт полный набор всех пар от 0 до 6 включительно. */
    public DominoSet() {
        tiles = new ArrayList<>();
        for (int first = 0; first <= 6; first++) {
            for (int second = first; second <= 6; second++) {
                tiles.add(new DominoTile(first, second));
            }
        }
    }

    /** Возвращает неизменяемую копию набора. */
    public List<DominoTile> getTiles() {
        return List.copyOf(tiles);
    }

    /** Возвращает перемешанную копию набора. */
    public List<DominoTile> shuffledTiles() {
        List<DominoTile> result = new ArrayList<>(tiles);
        Collections.shuffle(result);
        return result;
    }

    /** Возвращает количество костяшек в наборе. */
    public int size() {
        return tiles.size();
    }
}

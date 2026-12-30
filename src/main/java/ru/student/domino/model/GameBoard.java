package ru.student.domino.model;

import ru.student.domino.exception.InvalidMoveException;
import java.util.ArrayList;
import java.util.List;

/** Цепочка выложенных костяшек. */
public class GameBoard {
    private final List<PlacedTile> chain = new ArrayList<>();

    /** Возвращает неизменяемую копию цепочки. */
    public List<PlacedTile> getChain() { return List.copyOf(chain); }

    /** Проверяет, пуста ли цепочка. */
    public boolean isEmpty() { return chain.isEmpty(); }

    /** Возвращает значение на левом конце цепочки. */
    public int leftValue() {
        if (isEmpty()) throw new IllegalStateException("Цепочка пуста");
        return chain.get(0).leftValue();
    }

    /** Возвращает значение на правом конце цепочки. */
    public int rightValue() {
        if (isEmpty()) throw new IllegalStateException("Цепочка пуста");
        return chain.get(chain.size() - 1).rightValue();
    }

    /** Размещает костяшку на выбранной стороне цепочки. */
    public void place(DominoTile tile, BoardSide side) throws InvalidMoveException {
        if (tile == null || side == null) throw new InvalidMoveException("Не задана костяшка или сторона");
        if (chain.isEmpty()) {
            chain.add(new PlacedTile(tile, tile.first(), tile.second()));
            return;
        }
        if (side == BoardSide.LEFT) {
            int open = leftValue();
            if (tile.second() == open) chain.add(0, new PlacedTile(tile, tile.first(), tile.second()));
            else if (tile.first() == open) chain.add(0, new PlacedTile(tile, tile.second(), tile.first()));
            else throw new InvalidMoveException("Костяшка не подходит к левому краю");
        } else {
            int open = rightValue();
            if (tile.first() == open) chain.add(new PlacedTile(tile, tile.first(), tile.second()));
            else if (tile.second() == open) chain.add(new PlacedTile(tile, tile.second(), tile.first()));
            else throw new InvalidMoveException("Костяшка не подходит к правому краю");
        }
    }
}

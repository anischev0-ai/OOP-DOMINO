package ru.student.domino.model;

/** Костяшка в цепочке с учётом её фактической ориентации. */
public record PlacedTile(DominoTile tile, int leftValue, int rightValue) {
    /** Создаёт размещённую костяшку. */
    public PlacedTile {
        if (tile == null) throw new IllegalArgumentException("Костяшка не может быть null");
        if (leftValue < 0 || leftValue > 6 || rightValue < 0 || rightValue > 6)
            throw new IllegalArgumentException("Значения должны быть от 0 до 6");
        if (!((tile.first() == leftValue && tile.second() == rightValue)
                || (tile.first() == rightValue && tile.second() == leftValue)))
            throw new IllegalArgumentException("Ориентация не соответствует костяшке");
    }
}

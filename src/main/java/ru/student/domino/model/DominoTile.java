package ru.student.domino.model;

/**
 * Неизменяемая костяшка домино.
 *
 * @param first первое значение
 * @param second второе значение
 */
public record DominoTile(int first, int second) {
    /**
     * Проверяет значения и приводит пару к каноническому порядку.
     */
    public DominoTile {
        if (first < 0 || first > 6 || second < 0 || second > 6) {
            throw new IllegalArgumentException("Значения костяшки должны быть от 0 до 6");
        }
        if (first > second) {
            int temp = first;
            first = second;
            second = temp;
        }
    }

    /** Возвращает сумму очков костяшки. */
    public int points() {
        return first + second;
    }

    @Override
    public String toString() {
        return "[" + first + "|" + second + "]";
    }
}

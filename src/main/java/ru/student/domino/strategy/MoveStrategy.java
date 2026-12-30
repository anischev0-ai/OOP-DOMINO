package ru.student.domino.strategy;

import ru.student.domino.model.*;

/** Стратегия выбора хода игроком. */
public interface MoveStrategy {
    /** Выбирает индекс костяшки и сторону выкладки; возвращает null, если хода нет. */
    Move chooseMove(Player player, GameBoard board);
}

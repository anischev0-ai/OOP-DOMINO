package ru.student.domino.strategy;

import ru.student.domino.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Простая стратегия компьютера: выбирает случайный допустимый ход. */
public class RandomStrategy implements MoveStrategy {
    private final Random random = new Random();

    @Override
    public Move chooseMove(Player player, GameBoard board) {
        List<Move> moves = new ArrayList<>();
        for (int i = 0; i < player.getHand().size(); i++) {
            DominoTile tile = player.getHand().get(i);
            if (board.isEmpty()) moves.add(new Move(i, BoardSide.RIGHT));
            else {
                if (tile.first() == board.leftValue() || tile.second() == board.leftValue())
                    moves.add(new Move(i, BoardSide.LEFT));
                if (tile.first() == board.rightValue() || tile.second() == board.rightValue())
                    moves.add(new Move(i, BoardSide.RIGHT));
            }
        }
        return moves.isEmpty() ? null : moves.get(random.nextInt(moves.size()));
    }
}

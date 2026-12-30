package ru.student.domino.strategy;

import ru.student.domino.model.*;
import java.util.Scanner;

/** Стратегия, получающая ход человека из консоли. */
public class HumanStrategy implements MoveStrategy {
    private final Scanner scanner;

    /** Создаёт стратегию с указанным источником ввода. */
    public HumanStrategy(Scanner scanner) { this.scanner = scanner; }

    @Override
    public Move chooseMove(Player player, GameBoard board) {
        while (true) {
            System.out.println("Ваши костяшки:");
            for (int i = 0; i < player.getHand().size(); i++)
                System.out.println(i + ": " + player.getHand().get(i));
            System.out.print("Номер костяшки (или -1, чтобы взять из базара): ");
            int index;
            try { index = Integer.parseInt(scanner.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Введите число."); continue; }
            if (index == -1) return null;
            if (index < 0 || index >= player.handSize()) {
                System.out.println("Нет костяшки с таким номером."); continue;
            }
            if (board.isEmpty()) return new Move(index, BoardSide.RIGHT);
            System.out.print("Сторона (L - левая, R - правая): ");
            String side = scanner.nextLine().trim().toUpperCase();
            if (side.equals("L")) return new Move(index, BoardSide.LEFT);
            if (side.equals("R")) return new Move(index, BoardSide.RIGHT);
            System.out.println("Введите L или R.");
        }
    }
}

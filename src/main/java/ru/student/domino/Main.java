package ru.student.domino;

import ru.student.domino.exception.InvalidMoveException;
import ru.student.domino.model.*;
import ru.student.domino.strategy.*;
import java.util.Scanner;

/** Точка входа в консольную игру. */
public class Main {
    /** Запускает партию человека против компьютера. */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Game game = new Game();
        MoveStrategy humanStrategy = new HumanStrategy(scanner);
        MoveStrategy computerStrategy = new RandomStrategy();

        System.out.println("=== ДОМИНО ===");
        while (game.getStatus() == GameStatus.IN_PROGRESS) {
            System.out.println("\nЦепочка: " + game.getBoard().getChain());
            System.out.println("Базар: " + game.boneyardSize() + " костяшек");
            if (game.isHumanTurn()) {
                System.out.println("\nВаш ход.");
                Move move = humanStrategy.chooseMove(game.getHuman(), game.getBoard());
                if (move == null) {
                    if (game.drawForCurrentPlayer()) {
                        System.out.println("Вы взяли костяшку из базара.");
                        continue;
                    }
                    System.out.println("Ходить нечем. Пропуск.");
                    game.pass();
                } else {
                    try { game.playCurrentTile(move.tileIndex(), move.side()); }
                    catch (InvalidMoveException e) { System.out.println(e.getMessage()); }
                }
            } else {
                System.out.println("\nХод компьютера.");
                Move move = computerStrategy.chooseMove(game.getComputer(), game.getBoard());
                if (move == null) {
                    if (game.drawForCurrentPlayer()) {
                        System.out.println("Компьютер взял костяшку.");
                        continue;
                    }
                    System.out.println("Компьютер пропускает ход.");
                    game.pass();
                } else {
                    try {
                        DominoTile tile = game.getComputer().getHand().get(move.tileIndex());
                        game.playCurrentTile(move.tileIndex(), move.side());
                        System.out.println("Компьютер выложил " + tile);
                    } catch (InvalidMoveException e) { System.out.println(e.getMessage()); }
                }
            }
        }
        System.out.println("\n=== ИГРА ОКОНЧЕНА ===");
        System.out.println(switch (game.getStatus()) {
            case PLAYER_WON -> "Вы победили!";
            case COMPUTER_WON -> "Победил компьютер.";
            case DRAW -> "Ничья.";
            default -> "Партия завершена.";
        });
    }
}

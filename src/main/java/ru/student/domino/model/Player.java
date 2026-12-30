package ru.student.domino.model;

import java.util.ArrayList;
import java.util.List;

/** Игрок и принадлежащие ему костяшки. */
public class Player {
    private final String name;
    private final List<DominoTile> hand = new ArrayList<>();

    /** Создаёт игрока с заданным именем. */
    public Player(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Имя игрока не задано");
        this.name = name;
    }

    /** Возвращает имя игрока. */
    public String getName() { return name; }

    /** Возвращает неизменяемое представление руки. */
    public List<DominoTile> getHand() { return List.copyOf(hand); }

    /** Возвращает число костяшек на руках. */
    public int handSize() { return hand.size(); }

    /** Добавляет костяшку игроку. */
    public void addTile(DominoTile tile) {
        if (tile == null) throw new IllegalArgumentException("Костяшка не может быть null");
        hand.add(tile);
    }

    /** Удаляет костяшку по индексу и возвращает её. */
    public DominoTile removeTile(int index) { return hand.remove(index); }

    /** Проверяет, есть ли у игрока ход для заданных открытых значений. */
    public boolean canPlay(int left, int right) {
        return hand.stream().anyMatch(t -> t.first() == left || t.second() == left
                || t.first() == right || t.second() == right);
    }

    /** Проверяет, есть ли костяшка, подходящая к указанному значению. */
    public boolean canPlayOn(int value) {
        return hand.stream().anyMatch(t -> t.first() == value || t.second() == value);
    }
}

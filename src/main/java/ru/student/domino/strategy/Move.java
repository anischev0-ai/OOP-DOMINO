package ru.student.domino.strategy;

import ru.student.domino.model.BoardSide;

/** Выбранный ход. */
public record Move(int tileIndex, BoardSide side) { }

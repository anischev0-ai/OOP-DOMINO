package ru.student.domino.exception;

/** Возникает, если костяшку нельзя разместить на выбранной стороне цепочки. */
public class InvalidMoveException extends Exception {
    /** Создаёт исключение с пояснением причины. */
    public InvalidMoveException(String message) {
        super(message);
    }
}

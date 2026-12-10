package ch.m223.auktionshaus.exception;

// Eine Eingabe ist gültig geformt, passt aber nicht zu den Daten, zum Beispiel ein zu tiefes Gebot
public class InvalidInputException extends RuntimeException {

    private final String field;

    public InvalidInputException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}

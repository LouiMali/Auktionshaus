package ch.m223.auktionshaus.exception;

public class ItemInUseException extends RuntimeException {

    public ItemInUseException(Long id) {
        super("Item " + id + " wurde schon versteigert und bleibt darum im Katalog.");
    }
}

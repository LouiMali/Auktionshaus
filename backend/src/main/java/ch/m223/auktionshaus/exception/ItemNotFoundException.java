package ch.m223.auktionshaus.exception;

public class ItemNotFoundException extends RuntimeException {

    public ItemNotFoundException(Long id) {
        super("Item " + id + " gibt es nicht.");
    }
}

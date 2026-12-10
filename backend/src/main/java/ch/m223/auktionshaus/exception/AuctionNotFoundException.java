package ch.m223.auktionshaus.exception;

public class AuctionNotFoundException extends RuntimeException {

    public AuctionNotFoundException(Long id) {
        super("Auktion " + id + " gibt es nicht.");
    }
}

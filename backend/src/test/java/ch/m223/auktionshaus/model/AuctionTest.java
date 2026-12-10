package ch.m223.auktionshaus.model;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AuctionTest {

    private final Item ring = new Item(new Category("Schatz"), "Silberner Ring", "",
            "💍", Rarity.SELTEN, 60);

    @Test
    void firstBidIsTheStartPrice() {
        Auction auction = new Auction(ring, 50, Instant.now().plus(Duration.ofMinutes(5)));

        assertEquals(50, auction.getMinimumBid());
    }

    @Test
    void nextBidIsFivePercentHigher() {
        Auction auction = new Auction(ring, 50, Instant.now().plus(Duration.ofMinutes(5)));
        auction.setCurrentBid(100L);

        assertEquals(105, auction.getMinimumBid());
    }

    @Test
    void nextBidIsAtLeastOneGoldHigher() {
        Auction auction = new Auction(ring, 5, Instant.now().plus(Duration.ofMinutes(5)));
        auction.setCurrentBid(10L);

        assertEquals(11, auction.getMinimumBid());
    }

    @Test
    void auctionClosesAtItsEnd() {
        Auction running = new Auction(ring, 50, Instant.now().plus(Duration.ofMinutes(5)));
        Auction over = new Auction(ring, 50, Instant.now().minus(Duration.ofSeconds(1)));

        assertTrue(running.isOpen());
        assertFalse(over.isOpen());
    }
}

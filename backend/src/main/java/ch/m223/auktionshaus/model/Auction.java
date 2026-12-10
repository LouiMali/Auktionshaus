package ch.m223.auktionshaus.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "auctions")
public class Auction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Item item;

    private long startPrice;

    private Long currentBid;

    private int bidCount;

    private Instant endsAt;

    public Auction() {
    }

    public Auction(Item item, long startPrice, Instant endsAt) {
        this.item = item;
        this.startPrice = startPrice;
        this.endsAt = endsAt;
    }

    public boolean isOpen() {
        return Instant.now().isBefore(endsAt);
    }

    // Das erste Gebot ist mindestens der Startpreis, danach mindestens 5 Prozent mehr, aber immer mindestens 1 Gold
    public long getMinimumBid() {
        if (currentBid == null) {
            return startPrice;
        }
        long step = Math.max(1, (currentBid + 19) / 20);
        return currentBid + step;
    }

    public Long getId() {
        return id;
    }

    public Item getItem() {
        return item;
    }

    public long getStartPrice() {
        return startPrice;
    }

    public Long getCurrentBid() {
        return currentBid;
    }

    public int getBidCount() {
        return bidCount;
    }

    public Instant getEndsAt() {
        return endsAt;
    }

    public void setCurrentBid(Long currentBid) {
        this.currentBid = currentBid;
    }

    public void setBidCount(int bidCount) {
        this.bidCount = bidCount;
    }
}

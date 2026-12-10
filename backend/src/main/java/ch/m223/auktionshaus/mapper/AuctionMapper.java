package ch.m223.auktionshaus.mapper;

import ch.m223.auktionshaus.dto.AuctionDTO;
import ch.m223.auktionshaus.model.Auction;
import ch.m223.auktionshaus.model.Item;

public class AuctionMapper {

    private AuctionMapper() {
    }

    public static AuctionDTO toDTO(Auction auction) {
        Item item = auction.getItem();
        return new AuctionDTO(
                auction.getId(),
                item.getId(),
                item.getName(),
                item.getIcon(),
                item.getDescription(),
                item.getRarity().name(),
                item.getCategory().getName(),
                auction.getStartPrice(),
                auction.getCurrentBid(),
                auction.getMinimumBid(),
                auction.getBidCount(),
                auction.getEndsAt().toString(),
                auction.isOpen());
    }
}

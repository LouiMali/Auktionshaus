package ch.m223.auktionshaus.dto;

public record AuctionDTO(Long id, Long itemId, String itemName, String itemIcon,
                         String itemDescription, String rarity, String category, long startPrice, Long currentBid,
                         long minimumBid, int bidCount, String endsAt, boolean open) {
}

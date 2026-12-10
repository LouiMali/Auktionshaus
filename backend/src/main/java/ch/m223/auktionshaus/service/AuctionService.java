package ch.m223.auktionshaus.service;

import ch.m223.auktionshaus.dto.AuctionDTO;
import ch.m223.auktionshaus.dto.AuctionFormDTO;
import ch.m223.auktionshaus.dto.BidFormDTO;
import ch.m223.auktionshaus.exception.AuctionNotFoundException;
import ch.m223.auktionshaus.exception.InvalidInputException;
import ch.m223.auktionshaus.mapper.AuctionMapper;
import ch.m223.auktionshaus.model.Auction;
import ch.m223.auktionshaus.model.Item;
import ch.m223.auktionshaus.repository.AuctionRepository;
import ch.m223.auktionshaus.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class AuctionService {

    private final AuctionRepository auctionRepository;
    private final ItemRepository itemRepository;

    public AuctionService(AuctionRepository auctionRepository, ItemRepository itemRepository) {
        this.auctionRepository = auctionRepository;
        this.itemRepository = itemRepository;
    }

    public List<AuctionDTO> getAllAuctions(boolean onlyOpen) {
        List<Auction> auctions;
        if (onlyOpen) {
            auctions = auctionRepository.findByEndsAtAfterOrderByEndsAtAsc(Instant.now());
        } else {
            auctions = auctionRepository.findAllByOrderByEndsAtAsc();
        }
        return auctions.stream()
                .map(AuctionMapper::toDTO)
                .toList();
    }

    public AuctionDTO getAuctionById(Long id) {
        Auction auction = findAuction(id);
        return AuctionMapper.toDTO(auction);
    }

    public AuctionDTO createAuction(AuctionFormDTO form) {
        Optional<Item> item = itemRepository.findById(form.itemId());
        Item found = item.orElseThrow(() -> new InvalidInputException("itemId",
                "Das Item " + form.itemId() + " gibt es nicht."));
        Instant endsAt = Instant.now().plus(Duration.ofMinutes(form.durationMinutes()));
        Auction auction = new Auction(found, form.startPrice(), endsAt);
        Auction saved = auctionRepository.save(auction);
        return AuctionMapper.toDTO(saved);
    }

    // Noch ohne Benutzer, ohne Gold und ohne Schutz vor gleichzeitigen Geboten, siehe docs/aufgaben.md
    public AuctionDTO placeBid(Long id, BidFormDTO form) {
        Auction auction = findAuction(id);
        if (!auction.isOpen()) {
            throw new InvalidInputException("amount", "Diese Auktion ist schon vorbei.");
        }
        long minimum = auction.getMinimumBid();
        if (form.amount() < minimum) {
            throw new InvalidInputException("amount", "Biete mindestens " + minimum + " Gold.");
        }
        auction.setCurrentBid(form.amount());
        auction.setBidCount(auction.getBidCount() + 1);
        Auction saved = auctionRepository.save(auction);
        return AuctionMapper.toDTO(saved);
    }

    private Auction findAuction(Long id) {
        Optional<Auction> auction = auctionRepository.findById(id);
        return auction.orElseThrow(() -> new AuctionNotFoundException(id));
    }
}

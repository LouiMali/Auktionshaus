package ch.m223.auktionshaus.repository;

import ch.m223.auktionshaus.model.Auction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface AuctionRepository extends JpaRepository<Auction, Long> {

    List<Auction> findAllByOrderByEndsAtAsc();

    List<Auction> findByEndsAtAfterOrderByEndsAtAsc(Instant now);

    boolean existsByItemId(Long itemId);
}

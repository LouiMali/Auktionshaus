package ch.m223.auktionshaus.controller;

import ch.m223.auktionshaus.dto.AuctionDTO;
import ch.m223.auktionshaus.dto.AuctionFormDTO;
import ch.m223.auktionshaus.dto.BidFormDTO;
import ch.m223.auktionshaus.service.AuctionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/auctions")
public class AuctionController {

    private final AuctionService auctionService;

    public AuctionController(AuctionService auctionService) {
        this.auctionService = auctionService;
    }

    @GetMapping
    public List<AuctionDTO> getAllAuctions(@RequestParam(defaultValue = "false") boolean open) {
        return auctionService.getAllAuctions(open);
    }

    @GetMapping("/{id}")
    public AuctionDTO getAuctionById(@PathVariable Long id) {
        return auctionService.getAuctionById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AuctionDTO createAuction(@Valid @RequestBody AuctionFormDTO form) {
        return auctionService.createAuction(form);
    }

    @PostMapping("/{id}/bids")
    public AuctionDTO placeBid(@PathVariable Long id, @Valid @RequestBody BidFormDTO form) {
        return auctionService.placeBid(id, form);
    }
}

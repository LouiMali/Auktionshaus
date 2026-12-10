package ch.m223.auktionshaus.config;

import ch.m223.auktionshaus.model.Auction;
import ch.m223.auktionshaus.model.Category;
import ch.m223.auktionshaus.model.Item;
import ch.m223.auktionshaus.model.Rarity;
import ch.m223.auktionshaus.repository.AuctionRepository;
import ch.m223.auktionshaus.repository.CategoryRepository;
import ch.m223.auktionshaus.repository.ItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ItemRepository itemRepository;
    private final AuctionRepository auctionRepository;

    public DataSeeder(CategoryRepository categoryRepository, ItemRepository itemRepository,
                      AuctionRepository auctionRepository) {
        this.categoryRepository = categoryRepository;
        this.itemRepository = itemRepository;
        this.auctionRepository = auctionRepository;
    }

    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            Category waffe = categoryRepository.save(new Category("Waffe"));
            Category ruestung = categoryRepository.save(new Category("Rüstung"));
            Category trank = categoryRepository.save(new Category("Trank"));
            Category schatz = categoryRepository.save(new Category("Schatz"));

            List<Item> items = itemRepository.saveAll(List.of(
                    new Item(waffe, "Rostiges Kurzschwert", "Hat schon bessere Tage gesehen.",
                            "🗡️", Rarity.GEWOEHNLICH, 20),
                    new Item(waffe, "Langbogen aus Eibe", "Leicht, leise und erstaunlich genau.",
                            "🏹", Rarity.SELTEN, 90),
                    new Item(waffe, "Sonnenklinge", "Leuchtet, sobald die Sonne aufgeht.",
                            "⚔️", Rarity.EPISCH, 250),
                    new Item(ruestung, "Holzschild", "Hält einen Pfeil auf, vielleicht auch zwei.",
                            "🛡️", Rarity.GEWOEHNLICH, 18),
                    new Item(ruestung, "Umhang der Schatten", "Wer ihn trägt, wird gern übersehen.",
                            "🧥", Rarity.EPISCH, 200),
                    new Item(trank, "Heiltrank", "Schmeckt nach Kräutern und ein wenig nach Erde.",
                            "🧪", Rarity.GEWOEHNLICH, 10),
                    new Item(schatz, "Silberner Ring", "Innen steht ein Name, den niemand lesen kann.",
                            "💍", Rarity.SELTEN, 60),
                    new Item(schatz, "Krone des ersten Königs", "Es gibt sie nur ein einziges Mal.",
                            "👑", Rarity.LEGENDAER, 1000)));

            Instant now = Instant.now();
            auctionRepository.saveAll(List.of(
                    new Auction(items.get(2), 200, now.plus(Duration.ofMinutes(30))),
                    new Auction(items.get(6), 50, now.plus(Duration.ofMinutes(10))),
                    new Auction(items.get(7), 800, now.plus(Duration.ofHours(2)))));
        }
    }
}

package ch.m223.auktionshaus.service;

import ch.m223.auktionshaus.dto.ItemDTO;
import ch.m223.auktionshaus.dto.ItemFormDTO;
import ch.m223.auktionshaus.exception.InvalidInputException;
import ch.m223.auktionshaus.exception.ItemInUseException;
import ch.m223.auktionshaus.exception.ItemNotFoundException;
import ch.m223.auktionshaus.mapper.ItemMapper;
import ch.m223.auktionshaus.model.Category;
import ch.m223.auktionshaus.model.Item;
import ch.m223.auktionshaus.model.Rarity;
import ch.m223.auktionshaus.repository.AuctionRepository;
import ch.m223.auktionshaus.repository.CategoryRepository;
import ch.m223.auktionshaus.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final CategoryRepository categoryRepository;
    private final AuctionRepository auctionRepository;

    public ItemService(ItemRepository itemRepository, CategoryRepository categoryRepository,
                       AuctionRepository auctionRepository) {
        this.itemRepository = itemRepository;
        this.categoryRepository = categoryRepository;
        this.auctionRepository = auctionRepository;
    }

    public List<ItemDTO> getAllItems(String category) {
        List<Item> items;
        if (category == null) {
            items = itemRepository.findAll();
        } else {
            items = itemRepository.findByCategoryName(category);
        }
        return items.stream()
                .map(ItemMapper::toDTO)
                .toList();
    }

    public ItemDTO getItemById(Long id) {
        Item item = findItem(id);
        return ItemMapper.toDTO(item);
    }

    public ItemDTO createItem(ItemFormDTO form) {
        Category category = findCategory(form.category());
        Rarity rarity = parseRarity(form.rarity());
        Item item = ItemMapper.toEntity(form, category, rarity);
        Item saved = itemRepository.save(item);
        return ItemMapper.toDTO(saved);
    }

    public ItemDTO updateItem(Long id, ItemFormDTO form) {
        Category category = findCategory(form.category());
        Rarity rarity = parseRarity(form.rarity());
        Item item = findItem(id);
        item.setCategory(category);
        item.setName(form.name());
        item.setDescription(form.description());
        item.setIcon(form.icon());
        item.setRarity(rarity);
        item.setBaseValue(form.baseValue());
        Item saved = itemRepository.save(item);
        return ItemMapper.toDTO(saved);
    }

    public void deleteItem(Long id) {
        Item item = findItem(id);
        if (auctionRepository.existsByItemId(id)) {
            throw new ItemInUseException(id);
        }
        itemRepository.delete(item);
    }

    private Item findItem(Long id) {
        Optional<Item> item = itemRepository.findById(id);
        return item.orElseThrow(() -> new ItemNotFoundException(id));
    }

    private Category findCategory(String name) {
        Optional<Category> category = categoryRepository.findByName(name);
        return category.orElseThrow(() -> new InvalidInputException("category",
                "Die Kategorie " + name + " gibt es nicht."));
    }

    private Rarity parseRarity(String rarity) {
        try {
            return Rarity.valueOf(rarity);
        } catch (IllegalArgumentException exception) {
            throw new InvalidInputException("rarity",
                    "Die Seltenheit " + rarity + " gibt es nicht.");
        }
    }
}

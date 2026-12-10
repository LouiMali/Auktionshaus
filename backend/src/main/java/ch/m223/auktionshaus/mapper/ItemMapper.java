package ch.m223.auktionshaus.mapper;

import ch.m223.auktionshaus.dto.ItemDTO;
import ch.m223.auktionshaus.dto.ItemFormDTO;
import ch.m223.auktionshaus.model.Category;
import ch.m223.auktionshaus.model.Item;
import ch.m223.auktionshaus.model.Rarity;

public class ItemMapper {

    private ItemMapper() {
    }

    public static ItemDTO toDTO(Item item) {
        return new ItemDTO(
                item.getId(),
                item.getCategory().getName(),
                item.getName(),
                item.getDescription(),
                item.getIcon(),
                item.getRarity().name(),
                item.getBaseValue());
    }

    public static Item toEntity(ItemFormDTO form, Category category, Rarity rarity) {
        return new Item(category, form.name(), form.description(), form.icon(), rarity, form.baseValue());
    }
}

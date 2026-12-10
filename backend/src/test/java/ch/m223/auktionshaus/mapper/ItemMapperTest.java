package ch.m223.auktionshaus.mapper;

import ch.m223.auktionshaus.dto.ItemDTO;
import ch.m223.auktionshaus.model.Category;
import ch.m223.auktionshaus.model.Item;
import ch.m223.auktionshaus.model.Rarity;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ItemMapperTest {

    @Test
    void toDTOCopiesAllFields() {
        Category category = new Category("Waffe");
        Item item = new Item(category, "Sonnenklinge", "Leuchtet, sobald die Sonne aufgeht.",
                "⚔️", Rarity.EPISCH, 250);
        ReflectionTestUtils.setField(item, "id", 1L);

        ItemDTO dto = ItemMapper.toDTO(item);

        assertEquals(1L, dto.id());
        assertEquals("Waffe", dto.category());
        assertEquals("Sonnenklinge", dto.name());
        assertEquals("Leuchtet, sobald die Sonne aufgeht.", dto.description());
        assertEquals("⚔️", dto.icon());
        assertEquals("EPISCH", dto.rarity());
        assertEquals(250, dto.baseValue());
    }
}

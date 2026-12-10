package ch.m223.auktionshaus.repository;

import ch.m223.auktionshaus.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByCategoryName(String name);
}

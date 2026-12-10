package ch.m223.auktionshaus.service;

import ch.m223.auktionshaus.dto.CategoryDTO;
import ch.m223.auktionshaus.model.Category;
import ch.m223.auktionshaus.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryDTO> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(category -> new CategoryDTO(category.getId(), category.getName()))
                .toList();
    }
}

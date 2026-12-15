package kh.edu.istad.ecommerce.service.impl;

import kh.edu.istad.ecommerce.dto.CategoryAddDto;
import kh.edu.istad.ecommerce.dto.CategoryDto;
import kh.edu.istad.ecommerce.dto.CategoryUpdateDto;
import kh.edu.istad.ecommerce.mapper.CategoryMapper;
import kh.edu.istad.ecommerce.model.Category;
import kh.edu.istad.ecommerce.repository.CategoryRepository;
import kh.edu.istad.ecommerce.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryDto addNew(CategoryAddDto categoryAddDto) {
        if (categoryRepository.existsById(categoryAddDto.id())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category id already exists"
            );
        }

        if (categoryRepository.existsByName(categoryAddDto.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category name already exists"
            );
        }

        Category category = categoryMapper.categoryAddDtoToCategory(categoryAddDto);
        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.categoryToCategoryDto(savedCategory);
    }

    @Override
    public List<CategoryDto> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::categoryToCategoryDto)
                .toList();
    }

    @Override
    public CategoryDto getById(Integer id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::categoryToCategoryDto)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category has not found"
                ));
    }

    @Override
    public CategoryDto updateById(Integer id, CategoryUpdateDto categoryUpdateDto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category has not found"
                ));

        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(categoryUpdateDto.name(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category name already exists"
            );
        }

        category.setName(categoryUpdateDto.name());
        category.setIcon(categoryUpdateDto.icon());

        Category updatedCategory = categoryRepository.save(category);
        return categoryMapper.categoryToCategoryDto(updatedCategory);
    }

    @Override
    public void deleteById(Integer id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Category has not found"
            );
        }

        categoryRepository.deleteById(id);
    }
}
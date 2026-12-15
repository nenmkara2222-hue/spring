package kh.edu.istad.ecommerce.service;

import kh.edu.istad.ecommerce.dto.CategoryAddDto;
import kh.edu.istad.ecommerce.dto.CategoryDto;
import kh.edu.istad.ecommerce.dto.CategoryUpdateDto;

import java.util.List;

public interface CategoryService {

    CategoryDto addNew(CategoryAddDto categoryAddDto);

    List<CategoryDto> getAll();

    CategoryDto getById(Integer id);

    CategoryDto updateById(Integer id, CategoryUpdateDto categoryUpdateDto);

    void deleteById(Integer id);
}
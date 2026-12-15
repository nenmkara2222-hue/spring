package kh.edu.istad.ecommerce.mapper;

import kh.edu.istad.ecommerce.dto.CategoryAddDto;
import kh.edu.istad.ecommerce.dto.CategoryDto;
import kh.edu.istad.ecommerce.dto.CategoryUpdateDto;
import kh.edu.istad.ecommerce.model.Category;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category categoryAddDtoToCategory(CategoryAddDto categoryAddDto);

    Category categoryUpdateDtoToCategory(CategoryUpdateDto categoryUpdateDto);

    CategoryDto categoryToCategoryDto(Category category);

    List<CategoryDto> toCategoryDtoList(List<Category> categories);
}
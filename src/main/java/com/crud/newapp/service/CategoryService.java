package com.crud.newapp.service;

import com.crud.newapp.dto.CategoryDTO;
import com.crud.newapp.entity.Category;
import com.crud.newapp.mapper.CategoryMapper;
import com.crud.newapp.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

@Service
@AllArgsConstructor
public class CategoryService {

    private CategoryRepository categoryRepository;

    @PostMapping
    public CategoryDTO createCategory(CategoryDTO categoryDTO){
        Category category = CategoryMapper.toCategoryEntity(categoryDTO);
        category=categoryRepository.save(category);
        return CategoryMapper.toCategoryDTO(category);

    }
}
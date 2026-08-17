package com.akhilesh.expenseflow.service;

import com.akhilesh.expenseflow.dto.CategoryRequestDTO;
import com.akhilesh.expenseflow.entity.Category;
import com.akhilesh.expenseflow.exception.CategoryAlreadyExistsException;
import com.akhilesh.expenseflow.exception.CategoryNotFoundException;
import com.akhilesh.expenseflow.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category createCategory(CategoryRequestDTO request) {

        if (categoryRepository.existsByName(request.getName())) {
            throw new CategoryAlreadyExistsException(
                    "Category already exists"
            );
        }

        Category category = new Category();
        category.setName(request.getName());

        return categoryRepository.save(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category updateCategory(
            Long id,
            CategoryRequestDTO request) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException(
                                "Category not found"));

        category.setName(request.getName());

        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException(
                                "Category not found"));

        categoryRepository.delete(category);
    }
}
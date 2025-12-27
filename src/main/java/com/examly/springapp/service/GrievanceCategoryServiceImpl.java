package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    private final GrievanceCategoryRepository repository;

    public GrievanceCategoryServiceImpl(GrievanceCategoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public GrievanceCategory addCategory(GrievanceCategory category) {
        return repository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllCategories() {
        return repository.findAll();
    }

    @Override
    public GrievanceCategory getCategoryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public GrievanceCategory updateCategory(Long id, GrievanceCategory category) {
        GrievanceCategory existing = repository.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setCategoryName(category.getCategoryName());
        existing.setDescription(category.getDescription());
        if (category.getDepartment() != null) existing.setDepartment(category.getDepartment());
        return repository.save(existing);
    }

    @Override
    public List<GrievanceCategory> search(String keyword) {
        return repository.findByCategoryNameContainingIgnoreCase(keyword);
    }
}

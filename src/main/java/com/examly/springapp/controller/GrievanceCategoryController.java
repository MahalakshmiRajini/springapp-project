package com.examly.springapp.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    private final GrievanceCategoryService service;

    public GrievanceCategoryController(GrievanceCategoryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<GrievanceCategory> addCategory(@RequestBody GrievanceCategory category) {
        GrievanceCategory saved = service.addCategory(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
        return ResponseEntity.ok(service.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getById(@PathVariable Long id) {
        GrievanceCategory cat = service.getCategoryById(id);
        if (cat == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(cat);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> update(@PathVariable Long id, @RequestBody GrievanceCategory category) {
        GrievanceCategory updated = service.updateCategory(id, category);
        if (updated == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> search(@PathVariable String keyword) {
        return ResponseEntity.ok(service.search(keyword));
    }
}

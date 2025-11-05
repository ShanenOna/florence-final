package com.gabriel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.gabriel.entity.CategoryData;
import com.gabriel.repository.CategoryRepository;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryRepository categoryRepo;

    @GetMapping
    public List<CategoryData> getAll() {
        return categoryRepo.findAll();
    }
}

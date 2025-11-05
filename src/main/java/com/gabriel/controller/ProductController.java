package com.gabriel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.gabriel.entity.*;
import com.gabriel.repository.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductRepository productRepo;
    @Autowired
    private CategoryRepository categoryRepo;

    @GetMapping
    public List<ProductData> getAll(@RequestParam(required = false) String category) {
        if (category == null) return productRepo.findAll();
        CategoryData cat = categoryRepo.findBySlug(category);
        if (cat == null) return productRepo.findAll();
        return productRepo.findByCategory(cat);
    }
}

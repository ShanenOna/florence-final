package com.gabriel.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gabriel.repository.*;
import com.gabriel.entity.*;
import com.gabriel.service.ProductService;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepo;
    @Autowired
    private CategoryRepository categoryRepo;

    @Override
    public List<ProductData> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public List<ProductData> getProductsByCategory(String slug) {
        CategoryData cat = categoryRepo.findBySlug(slug);
        return (cat != null) ? productRepo.findByCategory(cat) : productRepo.findAll();
    }
}

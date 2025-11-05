package com.gabriel.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gabriel.repository.CategoryRepository;
import com.gabriel.entity.CategoryData;
import com.gabriel.service.CategoryService;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepo;

    @Override
    public List<CategoryData> getAllCategories() {
        return categoryRepo.findAll();
    }
}

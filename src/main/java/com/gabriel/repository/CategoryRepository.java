package com.gabriel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gabriel.entity.CategoryData;

public interface CategoryRepository extends JpaRepository<CategoryData, Integer> {
    CategoryData findBySlug(String slug);
}

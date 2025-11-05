package com.gabriel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gabriel.entity.ProductData;
import com.gabriel.entity.CategoryData;
import java.util.List;

public interface ProductRepository extends JpaRepository<ProductData, Integer> {
    List<ProductData> findByCategory(CategoryData category);
}

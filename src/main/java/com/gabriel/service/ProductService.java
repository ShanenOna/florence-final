package com.gabriel.service;

import com.gabriel.entity.ProductData;
import java.util.List;

public interface ProductService {
    List<ProductData> getAllProducts();

    List<ProductData> getProductsByCategory(String slug);
}

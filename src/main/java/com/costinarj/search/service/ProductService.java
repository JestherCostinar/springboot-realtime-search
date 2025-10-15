package com.costinarj.search.service;

import com.costinarj.search.domain.Product;

import java.util.List;

public interface ProductService {
    List<Product> searchProducts(String query);

    Product createProduct(Product product);
}

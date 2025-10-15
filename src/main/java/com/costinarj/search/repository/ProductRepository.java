package com.costinarj.search.repository;

import com.costinarj.search.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {

    // JPL Query
    @Query("SELECT p FROM Product p WHERE " +
        "p.name LIKE CONCAT('%', :query, '%')" +
        "OR p.description LIKE CONCAT('%', :query, '%')")
    List<Product> searchProduct(String query);


    // Native Query
    @Query(value = "SELECT * FROM products p WHERE " +
            "p.name LIKE CONCAT('%', :query, '%')" +
            "OR p.description LIKE CONCAT('%', :query, '%')", nativeQuery = true)
    List<Product> searchProductsSQL(String query);
}

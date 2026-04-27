package org.example.ex_04.repository;

import org.example.ex_04.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p 
        SET p.price = p.price - (p.price * :discount / 100)
        WHERE p.category = :categoryName AND p.status = 'ACTIVE'
    """)
    int updatePriceByCategory(String categoryName, double discount);
}


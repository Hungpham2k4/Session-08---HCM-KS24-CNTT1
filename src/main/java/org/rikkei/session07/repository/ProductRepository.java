package org.rikkei.session07.repository;

import org.rikkei.session07.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Modifying
    @Query("""
            UPDATE Product p
            SET p.quantity = p.quantity + :quantity
            WHERE p.sku = :sku
            """)
    int stockIn(
            @Param("sku") String sku,
            @Param("quantity") Integer quantity
    );

    @Modifying
    @Query("""
            UPDATE Product p
            SET p.quantity = p.quantity - :quantity
            WHERE p.sku = :sku
            """)
    int stockOut(
            @Param("sku") String sku,
            @Param("quantity") Integer quantity
    );
}
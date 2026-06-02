package org.rikkei.session07.service;

import jakarta.transaction.Transactional;
import org.rikkei.session07.dto.response.InventorySummaryResponse;

public interface ProductService {
    @Transactional
    void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role);

    @Transactional
    void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role);

    @Transactional
    void deleteProduct(
            Long id,
            String username,
            String role);

    InventorySummaryResponse inspectInventory(
            String username,
            String role);
}

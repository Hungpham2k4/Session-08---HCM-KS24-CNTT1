package org.rikkei.session07.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.rikkei.session07.dto.response.InventorySummaryResponse;
import org.rikkei.session07.entity.Product;
import org.rikkei.session07.repository.ProductRepository;
import org.rikkei.session07.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Transactional
    @Override
    public void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role) {

        int updated =
                productRepository.stockIn(
                        sku,
                        quantity);

        if (updated == 0) {
            throw new RuntimeException(
                    "Product not found");
        }
    }

    @Transactional
    @Override
    public void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role) {

        Product product =
                productRepository.findBySku(sku)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Product not found"));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException(
                    "Insufficient stock");
        }

        productRepository.stockOut(
                sku,
                quantity);
    }

    @Transactional
    @Override
    public void deleteProduct(
            Long id,
            String username,
            String role) {

        productRepository.deleteById(id);
    }

    @Override
    public InventorySummaryResponse inspectInventory(
            String username,
            String role) {

        List<Product> products =
                productRepository.findAll();

        int totalQuantity =
                products.stream()
                        .mapToInt(Product::getQuantity)
                        .sum();

        double totalValue =
                products.stream()
                        .mapToDouble(
                                p -> p.getPrice()
                                        * p.getQuantity())
                        .sum();

        return new InventorySummaryResponse(
                totalQuantity,
                totalValue
        );
    }
}
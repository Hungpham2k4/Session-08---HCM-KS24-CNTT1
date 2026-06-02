package org.rikkei.session07.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.rikkei.session07.dto.request.StockRequest;
import org.rikkei.session07.dto.response.InventorySummaryResponse;
import org.rikkei.session07.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @Valid @RequestBody StockRequest request,

            @RequestHeader("X-User")
            String username,

            @RequestHeader("X-Role")
            String role) {

        productService.stockIn(
                request.getSku(),
                request.getQuantity(),
                username,
                role);

        return ResponseEntity.ok(
                "Stock in success");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @Valid @RequestBody StockRequest request,

            @RequestHeader("X-User")
            String username,

            @RequestHeader("X-Role")
            String role) {

        productService.stockOut(
                request.getSku(),
                request.getQuantity(),
                username,
                role);

        return ResponseEntity.ok(
                "Stock out success");
    }

    @GetMapping("/inspect")
    public ResponseEntity<InventorySummaryResponse>
    inspectInventory(

            @RequestHeader("X-User")
            String username,

            @RequestHeader("X-Role")
            String role) {

        return ResponseEntity.ok(
                productService.inspectInventory(
                        username,
                        role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(

            @PathVariable Long id,

            @RequestHeader("X-User")
            String username,

            @RequestHeader("X-Role")
            String role) {

        productService.deleteProduct(
                id,
                username,
                role);

        return ResponseEntity.ok(
                "Deleted successfully");
    }
}
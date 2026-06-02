package org.rikkei.session07.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.rikkei.session07.entity.InventoryLog;
import org.rikkei.session07.repository.InventoryLogRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository logRepository;

    @AfterReturning("""
            execution(
            * org.rikkei.session07.service.impl.ProductServiceImpl.stockIn(..))
            &&
            args(sku,quantity,username,role)
            """)
    public void logStockIn(
            String sku,
            Integer quantity,
            String username,
            String role) {

        InventoryLog log =
                InventoryLog.builder()
                        .timestamp(LocalDateTime.now())
                        .username(username)
                        .action("STOCK_IN")
                        .detail(
                                "User: "
                                        + username
                                        + " performed STOCK_IN successfully. Quantity changed: "
                                        + quantity)
                        .build();
        logRepository.save(log);
    }

    @AfterReturning("""
            execution(
            * org.rikkei.session07.service.impl.ProductServiceImpl.stockOut(..))
            &&
            args(sku,quantity,username,role)
            """)
    public void logStockOut(
            String sku,
            Integer quantity,
            String username,
            String role) {

        InventoryLog log =
                InventoryLog.builder()
                        .timestamp(LocalDateTime.now())
                        .username(username)
                        .action("STOCK_OUT")
                        .detail(
                                "User: "
                                        + username
                                        + " performed STOCK_OUT successfully. Quantity changed: "
                                        + quantity)
                        .build();

        logRepository.save(log);
    }
}
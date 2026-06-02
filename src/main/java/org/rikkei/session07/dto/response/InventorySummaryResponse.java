package org.rikkei.session07.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InventorySummaryResponse {

    private Integer totalQuantity;

    private Double totalValue;
}
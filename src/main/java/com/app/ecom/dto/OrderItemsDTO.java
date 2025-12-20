package com.app.ecom.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class OrderItemsDTO {
    private Integer id;
    private Integer productId;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal subTotal;
}

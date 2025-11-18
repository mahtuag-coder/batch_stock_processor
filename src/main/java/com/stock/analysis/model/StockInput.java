package com.stock.analysis.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockInput {
    private String stock;
    private Double startingPrice;
    private Double endingPrice;
}

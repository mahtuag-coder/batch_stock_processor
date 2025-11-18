package com.stock.analysis.model;

import lombok.Data;

@Data
public class StockOutput {
    private final String stock;
    private final Double returns;
    private final String result;
}

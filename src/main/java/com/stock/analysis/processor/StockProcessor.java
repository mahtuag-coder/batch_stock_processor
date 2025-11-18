package com.stock.analysis.processor;

import com.stock.analysis.model.StockInput;
import com.stock.analysis.model.StockOutput;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StockProcessor implements ItemProcessor<StockInput, StockOutput> {
    @Override
    public StockOutput process(StockInput item) throws Exception {
        // Format to 2 decimals
        double returnPrice = Math.round((item.getEndingPrice() - item.getStartingPrice()) * 100.0) / 100.0;
        String result = returnPrice > 0.0 ? "Profit" : "Loss";

        return new StockOutput(item.getStock(), returnPrice, result);
    }
}

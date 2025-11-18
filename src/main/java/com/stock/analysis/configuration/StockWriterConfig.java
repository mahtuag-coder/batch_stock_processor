package com.stock.analysis.configuration;

import com.stock.analysis.model.StockOutput;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

@Configuration
public class StockWriterConfig {

    @Bean
    public FlatFileItemWriter<StockOutput> stockItemWriter() {
        return new FlatFileItemWriterBuilder<StockOutput>()
                .name("stockItemWriter")
                .resource(new FileSystemResource("src/main/resources/output/stocks-output.csv"))
                .delimited()
                .delimiter("|")
                .names("stock", "returns", "result")
                .headerCallback(writer -> writer.write("Stock,Returns,Result"))
                .build();
    }
}

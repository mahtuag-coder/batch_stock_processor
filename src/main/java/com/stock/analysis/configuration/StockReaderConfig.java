package com.stock.analysis.configuration;

import com.stock.analysis.model.StockInput;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class StockReaderConfig {

    @Bean
    public BeanWrapperFieldSetMapper<StockInput> stockInputFieldSetMapper() {
        BeanWrapperFieldSetMapper<StockInput> mapper = new BeanWrapperFieldSetMapper<>();
        mapper.setTargetType(StockInput.class);
        return mapper;
    }

    @Bean
    public FlatFileItemReader<StockInput> stockItemReader() {
        return new FlatFileItemReaderBuilder<StockInput>()
                .name("stockItemReader")
                .resource(new ClassPathResource("input/stocks-input.csv"))
                .delimited()
                .delimiter(",")
                .names("stock","startingPrice","endingPrice")
                .linesToSkip(1)
                .fieldSetMapper(stockInputFieldSetMapper())
                .build();
    }
}

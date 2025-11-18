package com.stock.analysis.configuration;

import com.stock.analysis.model.StockInput;
import com.stock.analysis.model.StockOutput;
import com.stock.analysis.processor.StockProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;


@Configuration
@RequiredArgsConstructor
public class StockJobConfiguration {

    private final FlatFileItemReader<StockInput> stockItemReader;
    private final FlatFileItemWriter<StockOutput> stockItemWriter;

    @Bean
    public Step stockProcessingStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("stockProcessingStep", jobRepository)
                .<StockInput, StockOutput>chunk(5, transactionManager)
                .reader(stockItemReader)
                .processor(new StockProcessor())
                .writer(stockItemWriter)
                .build();
    }

    @Bean
    public Job stockJob(JobRepository jobRepository, Step stockProcessingStep) {
        return new JobBuilder("stockJob", jobRepository)
                .start(stockProcessingStep)
                .build();
    }
}

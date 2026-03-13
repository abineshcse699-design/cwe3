package com.batch.example.demo.Config;

//package com.batch.example.demo.listener;

import com.batch.example.demo.model.Product;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.SkipListener;
import org.springframework.stereotype.Component;

@Component
public class StepSkipListener implements SkipListener<Product, Product> {

    Logger logger = LoggerFactory.getLogger(StepSkipListener.class);

    // reader error
    @Override
    public void onSkipInRead(Throwable throwable) {
        logger.info("Error while reading item : {}", throwable.getMessage());
    }

    // writer error
    @Override
    public void onSkipInWrite(Product item, Throwable throwable) {
        logger.info("Error while writing item : {} , error : {}", item, throwable.getMessage());
    }

    // processor error
    @SneakyThrows
    @Override
    public void onSkipInProcess(Product item, Throwable throwable) {
        logger.info("Item skipped in processing : {} , error : {}",
                new ObjectMapper().writeValueAsString(item),
                throwable.getMessage());
    }
}
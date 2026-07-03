package com.example.learn.config;

import org.apache.spark.sql.SparkSession;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootConfiguration
public class SparkSessionConfig {
    @Bean
    public SparkSession get(){
        return SparkSession.builder().appName("basic example").config("spark.some.config.option", "some value").getOrCreate();
    }

}

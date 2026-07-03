package com.example.learn;

import com.alibaba.fastjson.JSON;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LearnApplicationTests {

    @Autowired
    private com.example.learn.entity.Test test;

    @Test
    void contextLoads() {
        System.out.println(JSON.toJSON(test));
    }

}

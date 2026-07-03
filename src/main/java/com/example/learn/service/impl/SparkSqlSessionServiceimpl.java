package com.example.learn.service.impl;

import com.alibaba.fastjson.JSON;
import com.example.learn.service.SparkSqlSessionService;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Encoders;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class SparkSqlSessionServiceimpl implements SparkSqlSessionService {

    @Autowired
    private SparkSession spark;

    @Override
    public void processData() {
        Dataset<Row> json = spark.read().json("D:\\data\\json\\people.json");
        List<String> data = json.select("name").as(Encoders.STRING()).collectAsList();
        data.forEach(System.out::println);
    }
}

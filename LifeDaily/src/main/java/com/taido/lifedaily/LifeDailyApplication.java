package com.taido.lifedaily;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LifeDailyApplication {
    public static void main(String[] args) {
        System.out.println("App đang chạy...");
        SpringApplication.run(LifeDailyApplication.class, args);
    }
}
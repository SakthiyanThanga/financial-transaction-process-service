package com.stackly.ftps;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@SpringBootApplication
@EnableScheduling
public class FinancialtransactionprocessingserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinancialtransactionprocessingserviceApplication.class, args);
    }

}

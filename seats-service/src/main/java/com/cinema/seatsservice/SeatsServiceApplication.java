package com.cinema.seatsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.cinema.seatsservice.hallsClient")
public class SeatsServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SeatsServiceApplication.class, args);
    }

}

package com.cinema.bookingseatsservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class BookingSeatsServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookingSeatsServiceApplication.class, args);
    }

}

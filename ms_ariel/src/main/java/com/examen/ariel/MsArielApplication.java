package com.examen.ariel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsArielApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsArielApplication.class, args);
    }
}

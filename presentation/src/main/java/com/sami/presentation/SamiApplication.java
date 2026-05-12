package com.sami.presentation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.sami"})
public class SamiApplication {
    public static void main(String[] args) {
        SpringApplication.run(SamiApplication.class, args);
    }
}

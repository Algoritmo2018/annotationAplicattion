package com.example;

import org.learnquest.Laptop;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.example.model.Book;

@Configuration
@ComponentScan("com.example")
@ComponentScan("org.learnquest")
public class AppConfig {

    @Bean
    public Book book() {
        return new Book();
    }

    @Bean 
    public Laptop getComputer(){
        return new Laptop();
    }
}

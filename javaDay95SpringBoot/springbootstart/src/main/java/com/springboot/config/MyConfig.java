package com.springboot.config;


import com.springboot.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyConfig {
    @Bean
    public Employee employee(){
        return new Employee();
    }
}

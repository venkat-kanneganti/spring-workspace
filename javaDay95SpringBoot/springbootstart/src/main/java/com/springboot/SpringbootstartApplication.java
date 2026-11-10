package com.springboot;

import com.springboot.model.Employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class SpringbootstartApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootstartApplication.class, args);
    }

    @Bean
    public Employee employee(){
        return  new Employee();
    }

}

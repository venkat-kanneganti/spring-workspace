package com.springboot.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Jdbc {
    //so here i need to define values of the  properties here
    @Value("${driver}")
    private String driver;
    //to verify values driver,username is present or not and values are inserted from jdbc.properties or not
    @Value("${user}")
    private String username;
    @Value("${spring.application.name}")
    private String appname;

    //read the property file we have to add a annotation in main class which will available to application
}

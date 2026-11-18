package com.springboot;

import com.springboot.model.Jdbc;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringbootpropertiesApplicationTests {

    @Autowired
    private Jdbc jdbc;


    @Test
    void testJdbc() {
        System.out.println("Driver: "+jdbc.getDriver());
        System.out.println("User Name: "+jdbc.getUsername());
        System.out.println("application properties spring app name: "+jdbc.getAppname());
    }

}

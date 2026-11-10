package com.springboot.springbootstart;

import com.springboot.model.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringbootstartApplicationTests {

    @Autowired
    private Employee employee;
    // this is called  junit testing
    @Test
    void checkWheteherObjectorNull() {
        System.out.println(employee);
    }

}

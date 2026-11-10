package com.springboot.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@NoArgsConstructor
@AllArgsConstructor
//@Component use this for creating bean or use myconfig.java
public class Employee {
    private Long id;
    private String  name;
    private String address;
    private Double salary;
}

package com.hibernate.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private Long id;
    private String name;
    private String address;
    private Double salary;

    // Now  we have java class and database table to combine both we need to create new xml(employee.hbm.xml)
}

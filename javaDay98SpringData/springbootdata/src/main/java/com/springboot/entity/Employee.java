package com.springboot.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="springbootemployee")
public class  Employee {
    //@Id is a primary key in database
    @Id
    //to autoincrement we use
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //if column names are  different only and employee.java is different  to reference to database we use @Column
    //@Column(name = "emp_id")
    private Long id;
    //here n db varachar(45) is set thats why same length given here
    //@Column(name = "emp_name", length = 45)
    private String name;
    //@Column(name="emp_address", length=45)
    private String address;
    //@Column(name="emp_salary")
    private Double salary;

    public Employee(String name, String address, Double salary) {
        this.name = name;
        this.address = address;
        this.salary = salary;
    }
}

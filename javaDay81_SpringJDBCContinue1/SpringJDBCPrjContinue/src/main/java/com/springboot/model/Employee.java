package com.springboot.model;

public class Employee {
    private Long id;
    private String name;
    private String address;
    private Double salary;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Employee(Long id, String name, String address, Double salary) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.salary = salary;
    }
    public Employee(String name, String address, Double salary) {
        this.name = name;
        this.address = address;
        this.salary = salary;
    }
    public Employee(Long id) {
        this.id = id;
    }

    public Employee() {
    }

    @Override
    public String toString() {
        return "Employee[id=" + id + ", name=" + name +  "address='" + address  + "salary=" + salary+ "]";
    }
}

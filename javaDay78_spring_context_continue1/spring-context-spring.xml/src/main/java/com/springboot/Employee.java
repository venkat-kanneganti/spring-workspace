package com.springboot;

public class Employee {
    //creating with object wrappers
    private Long id;
    private String name;
    public String address;
    private Double salary;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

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

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Employee() {
    }

    public Employee(Long id, String name, String address, Double salary) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.salary = salary;
    }
    public Employee(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setVenkat(Employee emp){
        this.id = emp.getId();
        this.name = emp.getName();
        this.salary = emp.getSalary();

    }
    public Employee(Long id) {
        this.id = id;
    }
    public void setABC(Employee emp){
        this.id = emp.getId();
        this.name = emp.getName();
        this.address = emp.getAddress();
        this.salary = emp.getSalary();
    }

    public void setDEF(String str){

    }

    public void setGHI(String str){

    }

    public void setJKL(Employee emp){

    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name +   ", salary=" + salary + "]";
    }
}

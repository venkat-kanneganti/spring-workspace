package com.springboot;

public class Student {
    //creating with primitive data types
    private long id;
    private String name;
    private double marks;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public Student(long id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public Student() {
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name='" + name +   ", marks=" + marks + "]";
    }
}

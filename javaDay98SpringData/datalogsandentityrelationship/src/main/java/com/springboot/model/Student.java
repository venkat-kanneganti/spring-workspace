package com.springboot.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Slf4j
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String mobile;

    public Student(String name, String mobile) {
        this.name = name;
        this.mobile = mobile;
    }
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name="student_id")
    List<Address> addressList = new ArrayList<>();

    public void addAddress(Address address){
        addressList.add(address);
    }


}

package com.springboot.datalogsandentityrelationship;

import com.springboot.model.Address;
import com.springboot.model.Student;
import com.springboot.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
class DatalogsandentityrelationshipApplicationTests {

    @Autowired
    private StudentRepository studentRepository;
    @Test
    void testSaveStudent() {
        log.debug("Created object for student model currently at student() object");
        Student student = new Student("Raju", "9112345678");
        Student student1 = new Student("srujan", "8112345678");
        Address address = new Address("Gachibowli","Telangana", "DLF");
        Address address1 = new Address("Madhapur","Telangana", "chandana brothers");
        Address address2 = new Address("Miyapur","Telangana", "Miyapur busstand");
        student.addAddress(address);
        student.addAddress(address1);
        student1.addAddress(address2);
        //student.getAddressList().add(address1);
        //student.getAddressList().add(address);
        //student.getAddressList().add(address2);
        student = studentRepository.save(student);
        student1 = studentRepository.save(student1);
        System.out.println(student);
        System.out.println(student1);


    }

}

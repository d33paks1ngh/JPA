package com.example.HospitalManagementSystem;

import com.example.HospitalManagementSystem.entity.Patient;
import com.example.HospitalManagementSystem.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTests {
    @Autowired
    PatientRepository patientrepository;

//    @Test
//    public void testPatientRepository(){
//        List<Patient> patientList=patientrepository.findAll();
//        System.out.println(patientList);
//    }

    @Test
    public void TestPatientRepository(){
        Patient patient =patientrepository.findByname("Amit Sharma");
        System.out.println(patient);
    }

}

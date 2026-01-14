package com.example.HospitalManagementSystem.entity;

import jakarta.persistence.*;
import lombok.ToString;

import java.time.LocalDate;
@Entity
@Table(name="Patient")
@ToString
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    @Column(name="birth_date")
    private LocalDate birthDate;
    private String email;
    private String gender;
    @Column(name="blood_group")
    private String bloodGroup;
}

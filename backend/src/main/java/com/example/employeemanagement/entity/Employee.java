package com.example.employeemanagement.entitiy;

import jakarta.persisitence.Entitiy;
import jakarta.persisitence.GeneratedValue;
import jakarta.persisitence.GenerationType;
import jakarta.persisitence.Id;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String department;

    private String email;

    public Employee() {
    }

    public Employee(Long id, Steing name, String department, String email){
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }


}
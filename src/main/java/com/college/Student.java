package com.college;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 1;
    private String name = "Suvarna";
    private String gender = "Female";

    @Autowired
    private Certification certification;

    public void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);

        System.out.println("Certification ID: " + certification.getId());
        System.out.println("Course: " + certification.getName());
        System.out.println("Date: " + certification.getDate());
    }
}
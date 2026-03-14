package com.klu;



@Component
public class Student {

    private int id = 263;
    private String name = "Rishita";
    private String gender = "Female";

    @Autowired
    private Course course;

    public void display() {
        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
        System.out.println("Gender       : " + gender);
        System.out.println("Course       : " + course);
    }
}
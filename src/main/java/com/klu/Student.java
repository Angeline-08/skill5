package com.klu;




import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 1;
    private String name = "Angie";
    private String gender = "Female";

    private Certification certification;
    
   
    public Student(Certification certification) {
        this.certification = certification;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Certification Details: " + certification);
    }
}

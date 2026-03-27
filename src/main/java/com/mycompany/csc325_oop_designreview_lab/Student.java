/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.csc325_oop_designreview_lab;

/**
 *
 * @author MoaathAlrajab
 */
public class Student extends Human {

    private double GPA;
    private String address;

    //constructor setting name and age
    public Student(String name, int age) {
        super(name, (short) age);
    }

    //gpa getter method
    public double getGPA() {
        return GPA;
    }

    //gpa setter method
    public void setGPA(double GPA) {
        this.GPA = GPA;
    }

    @Override
    public String getAddress() {
        return "";
    }

    @Override
    public void setAddress(String address) {

    }

    //toString method describing student
    @Override
    public String toString() {
        return "Student{" +
                "Name: " + getName() + ", " +
                "Age: " + getAge() + ", " +
                "GPA: " + getGPA() +
                '}';
    }
}

package com.mycompany.csc325_oop_designreview_lab;

public class Senior extends Student {

    private int credits;

    //constructor that throws an exception if not senior status via credit amount
    public Senior(String name, int age, int credits) {
        super(name, age);
        if (credits < 85) {
            throw new IllegalArgumentException("Credit amount must be greater than or equal to 85");
        }
        this.credits = credits;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    //toString method describing senior
    @Override
    public String toString() {
        return "Senior{" +
                "Name: " + getName() + ", " +
                "Age: " + getAge() + ", " +
                "Credits: " + credits + ", " +
                "GPA: " + getGPA() +
                '}';
    }
}

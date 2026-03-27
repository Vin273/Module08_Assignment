package com.mycompany.csc325_oop_designreview_lab;

public class Freshman extends Student {
    private int credits;

    //constructor calling superclass and assigning credits
    public Freshman(String name, int age, int credits) {
        super(name, age);
        this.credits = credits;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    //toString method describing freshman
    @Override
    public String toString() {
        return "Freshman{" +
                "Name: " + getName() + ", " +
                "Age: " + getAge() + ", " +
                "Credits: " + credits + ", " +
                "GPA: " + getGPA() +
                '}';
    }
}

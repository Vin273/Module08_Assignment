/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.csc325_oop_designreview_lab;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class MainClass {

    public static void main(String[] args) {
        //scanner object to take input
        Scanner input = new Scanner(System.in);

        Student std1 = new Student("James", 20);

        Student std2 = new Freshman("James", 20, 12); // name, age, credits

        Student std3 = new Senior("John", 30, 90);

        //takes input to set freshman gpa
        System.out.print("Enter freshman GPA: ");
        std2.setGPA(input.nextDouble());
        //takes input to set senior gpa
        System.out.print("Enter senior GPA: ");
        std3.setGPA(input.nextDouble());

        System.out.println(std1);

        System.out.println(std2);

        System.out.println(std3);

        input.close();

    }

}


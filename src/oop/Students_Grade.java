/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

import java.util.Scanner;

/**
 *
 * @author Agalo
 */
public class Students_Grade {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the marks in ICT, Math, Java: ");
        int ict = scan.nextInt();
        int math = scan.nextInt();
        int java = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter Student name :");
        String name = scan.nextLine();
        double average = ict+math+java/3;
        double total = ict+math+java;
        System.out.println("Ict: "+ict);
        System.out.println("Math: "+math);
        System.out.println("Java: "+java);
        System.out.println("Average Marks: " +average);
        System.out.println("Total Marks: " +total);
        System.out.println("Name: "+name);
    }
}

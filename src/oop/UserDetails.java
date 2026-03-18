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
public class UserDetails {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Please Enter your name:");
        String name = scan.nextLine();
        System.out.println("Please Enter Your age: ");
        int age = scan.nextInt();
        System.out.println("Hello, my name is "+name+ " and your " +age+ " Years old!.");
    }
    
}

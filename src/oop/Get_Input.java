/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

import java.time.LocalDateTime;
import java.util.Scanner;

/**
 *
 * @author Agalo
 */
public class Get_Input {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter name, age: ");
        String name = scan.nextLine();
        int age = scan.nextInt();
       double salary = scan.nextDouble();
        LocalDateTime myObj = LocalDateTime.now();
        
        System.out.println("======= Your Details =======");
        System.out.println("Username: " + name);
        System.out.println("Your age: " + age);
        System.out.println("Your salry: " + salary);
        System.out.println(myObj);
    }
}

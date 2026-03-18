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
public class Area {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the radius: ");
        int radius = scan.nextInt();
        double pi = scan.nextDouble();
        double Area = radius * radius*pi;
         double Cir = 2 * radius*pi;
        
         System.out.println("Area: "+Area);
         System.out.println("Circ: "+Cir);
        

    }
}

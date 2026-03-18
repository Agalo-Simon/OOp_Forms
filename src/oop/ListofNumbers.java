/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Agalo
 */
public class ListofNumbers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        try {
            System.out.println("Enter fuel cost:");
            int a = scan.nextInt();
            System.out.println("Number of trips:");
            int b = scan.nextInt();
            int average = a / b;
            System.out.println("" + average);
        } catch (InputMismatchException e) {
            System.out.println("" + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("" + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("" + e.getMessage());
        } finally {
            System.out.println("Process finished");
        }
    }
}

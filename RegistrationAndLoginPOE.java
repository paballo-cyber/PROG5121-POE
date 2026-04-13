/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationandloginpoe;

/**
 *
 * @author Student
 */

import java.util.Scanner;
public class RegistrationAndLoginPOE {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
   
        AuthSystem authSystem = new AuthSystem();
        
      System.out.print("Enter first name: ");
        String firstName = input.nextLine();
      
        System.out.print("Enter Last name: ");
        String lastName = input.nextLine();
        
        System.out.print("Enter username: ");
        String username = input.nextLine();
        
        System.out.print("Enter password: ");
        String password = input.nextLine();
        
        System.out.print("Enter cell phone number (+27...): ");
        String phoneNumber = input.nextLine();
        
        String regStatus = authSystem.registerUser(
                username, password, phoneNumber, firstName, lastName);
        
        System.out.println(regStatus);
        
        if       (regStatus.contains("successful")) {
        System.out.println("\n---- Login ----");
        
        System.out.print("Enter username: ");
        String loginUsername = input.nextLine();
        
        System.out.print("Enter password: ");
        String loginPassword = input.nextLine();        
        
        boolean success = authSystem.loginUser(loginUsername, loginPassword );
        System.out.println(authSystem.returnLoginStatus(success));
        }
    }
}   
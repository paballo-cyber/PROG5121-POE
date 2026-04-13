/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationandloginpoe;

/**
 *
 * @author Student
 */
public class AuthSystem {
  
    private String storedUsername;
    private String storedPassword;
    private String storedPhone;
    private String firstName;
    private String lastName;
    
    // ============== 
    // USERNAME VALIDATION
    //===============
    Public boolean checkUserName(String username) {
    return username.contains("_") && username.length() <= 5;
    }
    
    // ==================
    // PASSWORD VALIDATION 
    // ==================
    public boolean checkPasswordComplexity(String password) {
    boolean hasUpper = false;
    boolean hasNumber = false;
    boolean hasSpecial = false;
    
    for (char ch : password.toCharArray()) {
     if (Character.isUpperCase(ch)) {
         hasUpper = true;
    } else if (Character.isDigit(ch)) {
        hasNumber = true;
    } else if (!Character.isDigit(ch)) {
        hasSpecial = true;
        
    }    
    }
    
    return password.length() >= 8 && hasUpper && hasNumber && hasSpecial;
 }

// ==============
// PHONE VALIDATION
// ==============
public boolean checkCellPhoneNumber(String phone) {
return phone.startsWith("+27") && phone.length() == 12;
}

// ================
// REGISTER VALIDATION
// ================
public String registerUser(String username, String password, String phone, String firstName, String lastName) {

if (!checkUserName(username)) {
return "Username is not correctly formatted, please ensure it contains an underscore and is no more than 5 characters long.";
}

if (!checkPasswordComplexity(password)) {
    return "Password is not correctly formated, please ensure that ti has at least 8 characters , a capital letter, a number and a special character.";
}

if (!checkCellPhoneNumber(phone)) {
    return "Cell phone number incorrectly formated. Must start with +27and be 12 digits long.";
}
    
this.storedUsername = username;
this.storedPassword = password;
this.storedPhone = phone;
this.firstName = firstName;
this.lastName = lastName;

return "User registered successfully!";
}

// =============
// LOGIL USER
// =============
public boolean loginUser(String username, String password) {
    return username.equals(storedUsername) && password.equals(storedPassword);
}

// ====================
// LOGIN STATUS MESSAGE
// ====================
public String returnLoginStatus(boolean success) {
    if (success) {
        return "Welcome " + this.firstName + " " + this.lastName + ", it is great to see you again.";
    } else {
        return "Username or password incorrect, please try again.";
     }
  }
}
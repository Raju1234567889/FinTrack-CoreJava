package com.rt.FinTrack.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import com.rt.FinTrack.Model.User;

/*

* UserService
*
* Responsible for all user-related file operations.
* Such as saving users, loading users, and updating user data.
  */
  public class UserService {

  // =========================
  // USER FILE OPERATIONS
  // =========================

  /*

  * Save a new user into user.txt file.
  * Called when a user registers.
    */
    public static void saveUser(User user) {

    try (FileWriter fw = new FileWriter("user.txt", true)) {

    
     fw.write("Name=" + user.getName() + "\n");
     fw.write("Username=" + user.getUsername() + "\n");
     fw.write("Password=" + user.getPassword() + "\n");
     fw.write("Email=" + user.getEmail() + "\n");
     fw.write("--------------------\n");
    

    } catch (IOException e) {

    
     System.out.println("Error saving user.");
   

    }
    }

  /*

  * Load all users from user.txt file into ArrayList.
  * Called when the application starts.
    */
    public static void loadUsers(ArrayList<User> users) {

    try (BufferedReader br = new BufferedReader(new FileReader("user.txt"))) {

   
     String nameLine;

     while ((nameLine = br.readLine()) != null) {

         String userNameLine = br.readLine();
         String passwordLine = br.readLine();
         String emailLine = br.readLine();

         String name = nameLine.split("=")[1];
         String userName = userNameLine.split("=")[1];
         String password = passwordLine.split("=")[1];
         String email = emailLine.split("=")[1];

         User user = new User(name, userName, password, email);

         users.add(user);

         // Skip separator line
         br.readLine();
     }
   

    } catch (IOException e) {

   
     System.out.println("Error loading users.");
    

    }
    }

  /*

  * Rewrite the entire user.txt file.
  * Used after updating password or deleting account.
    */
    public static void rewriteUserFile(ArrayList<User> users) {

    try (FileWriter fw = new FileWriter("user.txt")) {

    
     for (User user : users) {

         fw.write("Name=" + user.getName() + "\n");
         fw.write("Username=" + user.getUsername() + "\n");
         fw.write("Password=" + user.getPassword() + "\n");
         fw.write("Email=" + user.getEmail() + "\n");
         fw.write("--------------------\n");
     }
   

    } catch (IOException e) {

    
     System.out.println("Error updating user file.");
    

    }
    }
    }

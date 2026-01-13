package com.bank.main;
import com.bank.entity.User;
import com.bank.service.UserService;

import java.util.Scanner;

public class Main {

    private static Scanner scn = new Scanner(System.in);
    static Main main = new Main(); //  to call non-static memebers
    static UserService userService = new UserService();

    public static void main(String[] args){


        while(true){

            System.out.println("Enter your username");
            String username = scn.nextLine();
            System.out.println("Enter your password");
            String password = scn.nextLine();

            User user = userService.login(username,password);
            if(user != null){
                if(user.getRole().equals("admin")){
                    main.initAdmin();
                }
                else if(user.getRole().equals("user")){
                    main.initUser();
                }
                else System.out.println("Invalid role!");
            }
            else{
                System.out.println("User Not Found!");
            }

        }

    }

    private void initAdmin(){
        System.out.println("1. Exit/Logout");
        System.out.println("2. Create a customer account");

        boolean flag = true;

        while(flag){
            int selectedOption = scn.nextInt();

            switch (selectedOption){
                case 1:
                    flag = false;
                    System.out.println("Exited/Logged out...!");
                    break;
                case 2:
                    addNewCustomer();
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

    }
    private void initUser(){
        boolean flag = true;
        while(flag){
            System.out.println("1. Exit/Logout");
            int selectedOption = scn.nextInt();

            switch (selectedOption){
                case 1:
                    flag = false;
                    System.out.println("Exited/Logged out...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
        }
        System.out.println("You are a customer");
    }
    private void addNewCustomer(){
        // collect new users information
        System.out.println("------------ Enter New User Details--------------");
        System.out.println("Username:");
        String username = scn.nextLine();
        System.out.println("Password:");
        String password = scn.nextLine();
        System.out.println("Contact Number:");
        String contactNumber = scn.next();
        System.out.println("Role:");
        String role = scn.next();
        System.out.println("Account Balance:");
        double balance = scn.nextDouble();
        // add user to the collection
        boolean result = userService.addNewCustomer(username, password, contactNumber, role, balance);
        // show status
        if(result){
            System.out.println("Customer account is created...");
        }
        else{
            System.out.println("Duplicate Entry, Customer account creation failed...");
        }
    }
}

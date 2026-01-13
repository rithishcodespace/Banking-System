package com.bank.main;
import com.bank.entity.User;
import com.bank.service.UserService;

import java.util.Scanner;

public class Main {

    private static Scanner scn = new Scanner(System.in);

    public static void main(String[] args){

        UserService userService = new UserService();

        System.out.println("Enter your username");
        String username = scn.nextLine();
        System.out.println("Enter your password");
        String password = scn.nextLine();

        User user = userService.login(username,password);
        if(user != null){
            System.out.println("You are loggedIn successfully!");
        }
        else{
            System.out.println("User Not Found!");
        }
    }
}

package com.bank.main;
import com.bank.entity.Transaction;
import com.bank.entity.Account;
import com.bank.service.UserService;

import java.util.HashMap;
import java.util.List;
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

            Account account = userService.login(username,password);
            if(account != null){
                if(account.getRole().equals("admin")){
                    main.initAdmin();
                }
                else if(account.getRole().equals("user")){
                    main.initUser(account);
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
        System.out.println("3. See all transactions of a user");
        System.out.println("4. See Account Balance of a user");
        System.out.println("5. Approve Chequeue book request");

        boolean flag = true;
        String username;

        while(flag){
            int selectedOption = scn.nextInt();
            scn.nextLine(); // clean left over line of nextInt

            switch (selectedOption){
                case 1:
                    flag = false;
                    System.out.println("Exited/Logged out...!");
                    break;
                case 2:
                    addNewCustomer();
                    break;
                case 3:
                    System.out.println("Enter the Account username");
                    username = scn.nextLine();
                    showTransactions(username);
                    break;
                case 4:
                    System.out.println("Enter the Account username");
                    username = scn.nextLine();
                    Double balance = main.fetchBankBalance(username);
                    System.out.println("Account Balance of "+username+ " is: "+balance);
                case 5:
                    List<String> userNames = main.getUserNamesForCheckBookRequests();
                    System.out.println("Please select the userName from the below");
                    System.out.println(userNames);

                    String AccoutChoosen = scn.nextLine();
                    main.approveChequeBookRequest(AccoutChoosen);
                    System.out.println("Cheque book request approved for "+AccoutChoosen);

                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }

    }
    private void initUser(Account account){
        boolean flag = true;
        while(flag){
            System.out.println("1. Exit/Logout");
            System.out.println("2. Check bank balance");
            System.out.println("3. Fund Transfer");
            System.out.println("4. See all transactions");
            System.out.println("5. Raise Cheque Book Request");
            int selectedOption = scn.nextInt();
            scn.nextLine(); // clean left over line of nextInt

            switch (selectedOption){
                case 1:
                    flag = false;
                    System.out.println("Exited/Logged out...");
                    break;
                case 2:
                    Double balance = main.fetchBankBalance(account.getUserName());
                    if(balance == null){
                        System.out.println("Your bank balance is:"+0.0);
                    }
                    else{
                        System.out.println("Your bank balance is:"+balance);
                    }
                    break;
                case 3:
                    main.fundTransfer(account);
                    break;
                case 4:
                    main.showTransactions(account.getUserName());
                    break;
                case 5:
                    HashMap<String,Boolean> chequeBookRequests = main.getAllChequeBookRequest();
                    if(chequeBookRequests.containsKey(account.getUserName()) && chequeBookRequests.get(account.getUserName())){
                        System.out.println("You have already raised a request, and it is approved");
                    }
                    else if(chequeBookRequests.containsKey(account.getUserName()) && !chequeBookRequests.get(account.getUserName())){
                        System.out.println("You have already raised a request, and it is pending for approval");
                    }
                    else main.raiseChequeBookRequest(account.getUserName());
                    break;
                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
        }
        System.out.println("You are a customer");
    }

    private void raiseChequeBookRequest(String username){
        userService.raiseChequeBookRequest(username);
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

    private Double fetchBankBalance(String username){
        return userService.fetchBankBalance(username);
    }

    private Account getUser(String username){
        return userService.getUser(username);
    }

    private void fundTransfer(Account account){
        System.out.println("Enter payee user id");
        String payeeUserName = scn.nextLine();
        // find the account
        Account payeeAccount = getUser(payeeUserName);
        if(payeeAccount == null){
            System.out.println("Payee account not found!!");
            return;
        }
        System.out.println("Enter the amount to be transferred");
        Double amount = scn.nextDouble();
        if(amount <= fetchBankBalance(account.getUserName())){
            if(userService.transferAmount(account.getUserName(), payeeUserName, amount)){
                System.out.println("Amount of $"+amount+" is transferred from "+account.getUserName()+" to "+payeeUserName);
            }
            else System.out.println("Amount transaction failed!!");
        }
        else{
            System.out.println("Your bank balance is insufficient!!");
        }
    }

    private void showTransactions(String username){
        List<Transaction> transactions = userService.showTransactions(username);
        System.out.println("Date \t User Id \t Amout \t Type \t Initial Balance \t Final Balance");
        System.out.println("-----------------------------------------------------------------------------------------");
        for(Transaction t : transactions){
            System.out.printf(
                    "%-12s %-15s %-12.2f %-10s %-14.2f %-14.2f%n",
                    t.getTransactionDate(),
                    t.getTransactionUserName(),
                    t.getTransactionAmount(),
                    t.getTransactionType(),
                    t.getInitialBalance(),
                    t.getFinalBalance()
            );
        }
        System.out.println("----------------------------------------------------------------------------------------");
    }

    private HashMap<String,Boolean> getAllChequeBookRequest(){
        return userService.getAllChequeBookRequest();
    }

    private List<String> getUserNamesForCheckBookRequests(){
        return userService.getUserNamesForCheckBookRequests();
    }

    private void approveChequeBookRequest(String userName){
        userService.approveChequeBookRequest(userName);
    }
}

package com.bank.repository;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import com.bank.entity.Transaction;
import com.bank.entity.Account;

public class UserRepository {

    // store users
    private static Set<Account>  users = new HashSet<>();
    // store transactions
    private static List<Transaction> transactions = new ArrayList<>();
    // store checkque book requests
    HashMap<String, Boolean> chequeBookRequest = new HashMap<>();
    static{
        Account user1 = new Account("Saravanan", "s", "9865433001", "admin", 0.0);
        Account user2 = new Account("Rithish", "r", "9952252304", "user", 1000.0);
        Account user3 = new Account("Saroja", "s", "9788008181", "user", 2000.0);
        Account user4 = new Account("Nandhini", "n", "8012288898", "user", 3000.0);

        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);
    }

    public void printUsers(){
        System.out.println(users);
    }

    public Account login(String username, String password){
         List<Account> finalList = users.stream()
                 .filter(user -> user.getUserName().equals(username) && user.getPassword().equals(password))
                 .collect(Collectors.toList());

         if(!finalList.isEmpty()){
             return finalList.get(0);
         }
         else{
             return null;
         }
    }

    public boolean addNewCustomer(String username, String password, String contactNumber, String role, double accountBalance){
        Account newUser = new Account(username, password, contactNumber, role, accountBalance);
        return users.add(newUser);
    }

    public Double fetchBankBalance(String username){
        List<Account> result = users.stream()
                .filter((user) -> user.getUserName().equals(username))
                .collect(Collectors.toList());

        if(result.isEmpty()){
            return null;
        }
        else{
            return result.get(0).getAccountBalance();
        }
    }

    public Account getUser(String username){
        List<Account> result = users.stream()
                .filter((user) -> user.getUserName().equals(username))
                .collect(Collectors.toList());

        if(result.isEmpty()){
            return null;
        }
        else{
            return result.get(0);
        }
    }

    public boolean transferAmount(String LoggedIdUserName, String payeeUserName, Double Amount){
        boolean isDebit = Debit(LoggedIdUserName, Amount, payeeUserName);
        boolean isCredit = Credit(payeeUserName, Amount, LoggedIdUserName);

        return isDebit && isCredit;
    }

    private boolean Debit(String userName, Double amount, String payeeUserName){
        Account LoggedInUser = getUser(userName);
        Double accountBalance = LoggedInUser.getAccountBalance();

        // set won't allow data manipulation so remove - update -add
        users.remove(LoggedInUser);

        Double finalBalance = accountBalance - amount;
        LoggedInUser.setAccountBalance(finalBalance);

        Transaction transaction = new Transaction(
                "Debit",
                amount,
                payeeUserName,
                LocalDate.now(),
                accountBalance,
                finalBalance,
                LoggedInUser.getUserName()
        );

        transactions.add(transaction);
        return users.add(LoggedInUser);
    }

    private boolean Credit(String payeeUserName, Double amount, String loggedInUserName){
        Account payeeAccount = getUser(payeeUserName);
        Double accountBalance = payeeAccount.getAccountBalance();

        // set won't allow data manipulation so remove - update -add
        users.remove(payeeAccount);

        Double finalBalance = accountBalance + amount;
        payeeAccount.setAccountBalance(finalBalance);

        Transaction transaction = new Transaction(
                "Credit",
                amount,
                loggedInUserName,
                LocalDate.now(),
                accountBalance,
                finalBalance,
                payeeUserName
        );

        transactions.add(transaction);
        return users.add(payeeAccount);
    }

    public List<Transaction> showTransactions(String username){
        List<Transaction> filteredTransactions = transactions.stream()
                .filter((t) -> t.getTransactionPerformedBy().equals(username))
                .collect(Collectors.toList());

        return filteredTransactions;
    }

    public void raiseChequeBookRequest(String userName){
        chequeBookRequest.put(userName,false); // request raised, pending for approval by the admin
    }

    public HashMap<String,Boolean> getAllChequeBookRequest(){
        return chequeBookRequest;
    }

    public List<String> getUserNamesForCheckBookRequests(){
       List<String> userNames = new ArrayList<>();
       for(String key : chequeBookRequest.keySet()){
           if(!chequeBookRequest.get(key)){
               userNames.add(key);
           }
       }
       return userNames;
    }

    public void approveChequeBookRequest(String userName){
        if(chequeBookRequest.containsKey(userName)){
            chequeBookRequest.put(userName,true);
        }
    }
}

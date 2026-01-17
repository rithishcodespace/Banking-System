package com.bank.service;

import com.bank.entity.Transaction;
import com.bank.entity.Account;
import com.bank.repository.UserRepository;

import java.util.HashMap;
import java.util.List;

public class UserService {

    private UserRepository userRepository = new UserRepository();

    public void printUsers(){
        userRepository.printUsers();
    }

    public Account login(String username, String password){
        return userRepository.login(username,password);
    }

    public boolean addNewCustomer(String username, String password, String contactNumber, String role, double accountBalance){
         return userRepository.addNewCustomer(username, password, contactNumber, role, accountBalance);
    }

    public Double fetchBankBalance(String username){
        return userRepository.fetchBankBalance(username);
    }

    public Account getUser(String username){
       return userRepository.getUser(username);
    }

    public boolean transferAmount(String LoggedIdUserName, String payeeUserName, Double Amount){
        return userRepository.transferAmount(LoggedIdUserName,payeeUserName,Amount);
    }

    public List<Transaction> showTransactions(String username){
        return userRepository.showTransactions(username);
    }

    public void raiseChequeBookRequest(String userName){
        userRepository.raiseChequeBookRequest(userName);
    }

    public HashMap<String,Boolean> getAllChequeBookRequest(){
        return userRepository.getAllChequeBookRequest();
    }

    public List<String> getUserNamesForCheckBookRequests(){
        return userRepository.getUserNamesForCheckBookRequests();
    }

    public void approveChequeBookRequest(String userName){
        userRepository.approveChequeBookRequest(userName);
    }
}

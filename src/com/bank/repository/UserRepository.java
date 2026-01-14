package com.bank.repository;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

import com.bank.entity.User;

public class UserRepository {

    private static Set<User>  users = new HashSet<>();

    static{
        User user1 = new User("Saravanan", "s", "9865433001", "admin", 0.0);
        User user2 = new User("Rithish", "r", "9952252304", "user", 1000.0);
        User user3 = new User("Saroja", "s", "9788008181", "user", 2000.0);
        User user4 = new User("Nandhini", "n", "8012288898", "user", 3000.0);

        users.add(user1);
        users.add(user2);
        users.add(user3);
        users.add(user4);
    }

    public void printUsers(){
        System.out.println(users);
    }

    public User login(String username, String password){
         List<User> finalList = users.stream()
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
        User newUser = new User(username, password, contactNumber, role, accountBalance);
        return users.add(newUser);
    }

    public Double fetchBankBalance(String username){
        List<User> result = users.stream()
                .filter((user) -> user.getUserName().equals(username))
                .collect(Collectors.toList());

        if(result.isEmpty()){
            return null;
        }
        else{
            return result.get(0).getAccountBalance();
        }
    }
}

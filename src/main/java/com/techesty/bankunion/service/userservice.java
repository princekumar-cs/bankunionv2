package com.techesty.bankunion.service;


import com.techesty.bankunion.UserRepo;
import com.techesty.bankunion.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service

public class userservice {
    @Autowired
    UserRepo repo;

    public List<User> getUser(){ return repo.findAll(); }
    public User addacc(User u){ return repo.save(u);}
    public String deposit(int id,int bal){
        User u = repo.findById(id).orElse(null);
        if(u == null){ return " !User Not found"; }
        u.setBalance(u.getBalance()+bal);
        repo.save(u);
        return "Balance Updated to "+u.getBalance();
    }

    public String withdraw(int id ,int bal){
        User u = repo.findById(id).orElse(null);
        if( u == null){ return "! User Not Found"; }
        if(u.getBalance() < bal){ return "! Insufficient Balance..."; }
        u.setBalance(u.getBalance() - bal);
        repo.save(u);
        return "Remaining Balance"+u.getBalance();
    }

    public String tansfer(int from ,int to ,int bal) {
        User u1 = repo.findById(from).orElse(null);
        User u2 = repo.findById(to).orElse(null);
        if (u1 == null) {return "Sender Not Found";}
        if (u2 == null) {return "Receiver Not Found";}
        if(u1.getBalance()<bal){return "Insufficient Balance";}
        u1.setBalance(u1.getBalance()-bal);
        u2.setBalance(u2.getBalance()+bal);
        repo.save(u1);
        repo.save(u2);
        return "Transfer Success of "+ bal + "in "+ to+" from"+from;
    }

    public User userbyid(int id){
        return repo.findById(id).orElse(null);
    }
}

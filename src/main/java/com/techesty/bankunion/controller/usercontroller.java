package com.techesty.bankunion.controller;

import com.techesty.bankunion.model.User;
import com.techesty.bankunion.service.userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class usercontroller {

    @Autowired
    userservice service;


    @GetMapping("/")
    public String Welcome(){
        return "Welcome To Bank Union";
    }

    @GetMapping("/user")
    public List<User> user(){return service.getUser();}
    @GetMapping("/user/{id}")
    public User userbyid(@PathVariable int id){return service.userbyid(id);}
    @GetMapping("/transfer/{from}/{to}/{bal}")
    public String transfer(@PathVariable int from,@PathVariable int to,@PathVariable int bal){return service.tansfer(from,to,bal);}
    @GetMapping("/deposit/{id}/{bal}")
    public String deposit(@PathVariable int id ,@PathVariable int bal){return service.deposit(id,bal);}
    @GetMapping("/withdraw/{id}/{bal}")
    public String withdraw(@PathVariable int id,@PathVariable int bal){ return service.withdraw(id,bal);}

    @PostMapping("add")
    public User addacc(@RequestBody User u){return service.addacc(u);}
}

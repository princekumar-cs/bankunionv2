package com.techesty.bankunion.model;

import jakarta.persistence.*;



@Entity
@Table(name = "users")
public class User{
    @Id
    private int uid;
    private String name;
    @Column(unique = true)
    private long phone;
    private int balance;
    private String accounttype;

    public User(){}
    public User(int accountno,String name,long phone,int balance,String accounttype){
        this.uid = accountno;
        this.name = name;
        this.phone = phone;
        this.balance = balance;
        this.accounttype = accounttype;
    }

    //getters
    public int getBalance() {
        return balance;
    }
    public int getAccountno() {
        return uid;
    }
    public long getPhone(){ return phone;}
    public String getName() {return name;}
    public String getStatus() { return accounttype; }
    //setter
    public void setBalance(int val){
        balance = val;
    }
    public void setName(String name){ this.name = name; }
    public void setPhone(long phone){ this.phone = phone; }

}

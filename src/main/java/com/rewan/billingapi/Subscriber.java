package com.rewan.billingapi;

public class Subscriber {
    private Long id =0L;
    private String name;
    private String phoneNumber;
    private double balance;
 Subscriber(){

 }
 Subscriber(Long id , String name,  String phoneNumber , double balance){
    this.id = id;
    this.name = name;
    this.balance = balance;
    this.phoneNumber = phoneNumber;

 }
public void setId(long id){
    this.id = id;

}
public long getId(){
    return id ; 
    
}
public void setName(String name){
    this.name = name;

}
public String getName(){
    return name ; 

}


public void setBalance(double balance){
    this.balance = balance;

}
public double getBalance(){
    return balance ; 

}
public void setPhoneNumber(String phoneNumber){
    this.phoneNumber = phoneNumber;

}
public String getPhoneNumber(){
    return phoneNumber ; 

}
}



// virtual method

import java.io.*;
class Employees{
int price = 100000;
//Default
public void salary(int price){
this.price = price ;
System.out.println("The calculated salary is " +price);
}
}

class Fulltime extends Employees{
@Override
public void salary(int amount){
System.out.println("The calculated salary for full time is " +amount);
}
}

class Parttime extends Fulltime{
@Override
public void salary(int price){
System.out.println("The calculated salary for half time is SS"+price);
}
}

class DayAssign13{
public static void main(String[] args){
Employees e1 = new Fulltime();
Employees e2 = new Parttime();
e1.salary(100000);
e2.salary(200000);
}
}

// Abstract method

import java.io.*;
abstract class Bank{
abstract public void Interestcalculator(int Balance);
}

class SavingsAccount extends Bank{
int interest;
int balance;
int amount ;
@Override
public void Interestcalculator(int Balance){
balance = Balance;
interest = (balance)*5/100;
amount = (balance+interest);
System.out.println("The intersest for SavingsAccount is "+interest+" the amount for the account is "+amount);
}
}
class CurrentAccount extends SavingsAccount{
int newbalance;
@Override
public void Interestcalculator(int Balance){
newbalance = Balance ;
interest = (newbalance)*10/100;
amount = (newbalance+interest);
System.out.println("The interest for CurrentAccount is "+interest +"The amount for the account is " +amount );
}
}

class DayAssign13{
public static void main(String[] args){
Bank b1 = new SavingsAccount();
Bank b2 = new CurrentAccount();
b1.Interestcalculator(5000);
b2.Interestcalculator(10000);
}
}


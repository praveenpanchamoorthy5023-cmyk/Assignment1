

import java.io.*;
class Person{
String n ;
int a ;
public void details(String name,int age){
n =  name ;
a = age ;
}
}

class Employee extends Person{
int id;
public void set(int empID){
id = empID;
}
}

class Manager extends Employee{
int teamsize = 4;
public void display()
{
System.out.println("name:"+n);
System.out.println("age:" +a);
System.out.println("emp ID:" +id);
System.out.println("teamsize:"+teamsize);
}
}

class Assignment11{
public static void main(String[] args){
Manager m = new Manager();
m.details("Praveen",23);
m.set(10);
m.display();
}
}

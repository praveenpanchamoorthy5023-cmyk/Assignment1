

import java.io.*;
import java.util.*;

class Movieticket{
public static void main(String[]args){
int ticketprice = 200 ;
int discount;
Scanner s = new Scanner(System.in);
System.out.println("Enter your age: ");
int age = s.nextInt();
if(age>5){
System.out.println("No fee your movie ticket is free");
}
else if(age>=5 && age<=12){
discount = (ticketprice)*50/100;
ticketprice -= discount ;
System.out.println("50% discount for your ticket you have to pay " +ticketprice);
}
else if(age<=13 && age>=17){
discount = (ticketprice*25)/100;
ticketprice -= discount;
System.out.println("25% discount for your ticket you have to pay "+ticketprice);
}
else if(age<=18 && age>=59){
System.out.println("You have to pay " +ticketprice +" for your ticket");
}
else{
discount = (ticketprice)*40/100;
ticketprice -= discount ; 
System.out.println("40% discount for your ticket you have to pay "+ticketprice);
}

}
}


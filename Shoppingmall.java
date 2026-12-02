
import java.io.*;
import java.util.*;
class Shoppingmall{
public static void main(String[] args){
int balance = 5000;
int bill = 0;
while(bill<=5000){
Scanner s = new Scanner(System.in);
System.out.println("Enter the Product name");
String name = s.nextLine();
System.out.println("Enter the price");
int price = s.nextInt(); 
if(balance>0){
System.out.println("The balance is low check your balance " +balance);
break;
}
else{
balance -= price;
System.out.println("you can purchase the product" +bill);
bill += price ;
}
}
}
}
import java.io.*;
import java.util.*;
class Laptop{
private String brand;
private int modelno ;
private String processor ;


public void getdetails(){
Scanner s = new Scanner(System.in);
System.out.println("Enter the brand & modelno & processor");
brand = s.nextLine();
modelno = s.nextInt();
s.nextLine();
processor = s.nextLine();
}
public void displaydetails(){
System.out.println(brand);
System.out.println(modelno);
System.out.println(processor);
}

}

class Assignment9{
public static void main(String[] args){
Laptop one = new Laptop();
Laptop two = new Laptop();
one.getdetails();
two.getdetails();
one.displaydetails();
two.displaydetails();
}
}
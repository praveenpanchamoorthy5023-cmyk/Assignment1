// implement static data and static methods using custom requirement




import java.io.*;
class Counter{
static int count=10;

public static void decrement(){
count--;
System.out.println("The count is " +count);
}
}

class DayAssign14{
public static void main(String[] args){
Counter.decrement();
Counter.decrement();
Counter.decrement();
}
}
import java.io.*;
class add{
int x,y,c;
public void addition(int a,int b){
x = a;
y = b;
c = x+y;
System.out.println(c);
}
}
class subtract extends add{
public void subtraction(){
c = x-y ;
System.out.println(c);
}
}


class Multiply extends subtract{
public void multiplication(){
c = x*y ;
System.out.println(c);
}
}

class DayAssign11{
public static void main(String[] args){
Multiply one = new Multiply();
one.addition(10,5);
one.subtraction();
one.multiplication();

}
}


import java.io.*;
// no para no return
class Addoreven{
public void check(){
int num = 10;
if(num%2==0){
System.out.println("This is a even number " +num);
}
else{
System.out.println("This is a odd number "+num);
}
}
}
class Assignment8{
public static void main(String[] args){
Addoreven a = new Addoreven();
a.check();
}
}

//2.
import java.io.*;
// with para no return 
class Addoreven{
public void check(int num){
if(num%2==0){
System.out.println("This is a odd number "+num);
}
else{System.out.println("This is a odd number "+num);
}
}
}
class Assignment9{
public static void main(String[] args){
Addoreven a = new Addoreven();
a.check(15);
}
}

//3.
import java.io.*;
// With para with return
class Addoreven{
public String check(int num){
if(num%2==0){
return "This is a even number";
}
else{
return "This is a odd num";
}
} 
}

class Assignment9{
public static void main(String[] args){
Addoreven a  = new Addoreven();
int num = 20;
String result = a.check(num);
System.out.println(result +num);
}
}

//4.
import java.io.*;
// no para with return
class Addoreven{
int num = 17 ;
public String check(){
if(num%2==0){
return "This is a even number ";
}
else{
return "This is a odd num ";
}
} 
}

class Assignment9{
public static void main(String[] args){
Addoreven a  = new Addoreven();
String result = a.check();
System.out.println(result +a.num);
}
}
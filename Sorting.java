import java.io.*;
class Sorting{
public static void main(String[]args){
int []num = {20,10,30,50,40};
int helper;
for(int i=0;i<num.length;i++){
for (int j=i+1;j<num.length;j++){
if(num[i]>num[j]){
helper = num[i];
num[i] = num[j];
num[j] = helper ;
}
}
}
for(int i=0;i<num.length;i++){
System.out.println(num[i]);
}
}
}
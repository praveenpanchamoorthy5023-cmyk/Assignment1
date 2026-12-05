
import java.io.*;
class Armstrong{
public static void main(String[]args)
{
int temp;
for(int i=100;i<=999;i++){
temp = i ;
int armstrongnum = 0 ;
while(temp>0){
int one  = temp%10 ;
armstrongnum += (one*one*one);
temp = temp / 10 ;
}
if(i == armstrongnum){
System.out.println(i);
}
}
}
}
import java.util.*;
import java.io.*;
class student{
public static void main(String []args){
student obj = new student();

obj.oddeven();                       //no para no return


int a =8;                           //with para and with return
String result1 = obj.oddeven1(a);
System.out.println(result1);


int b=3;                           //with para no return
obj.oddeven2(b);
  
                                  //no para with return
String result2 = obj.oddeven3();
System.out.println(result2);
}

//no para no return
public void oddeven(){
int a = 6;
if(a%2==0){
System.out.println("even no");
}else{
System.out.println("odd no");
}
}


//with para and with return
public String oddeven1(int a){
if(a%2==0){
return "even no";
} else{
return "odd no";
}
}


//with para no return
public void oddeven2(int b){
if(b%2==0){
System.out.println("evenno");
} else{
System.out.println("oddno");
}

}

//no para with return
public String oddeven3(){
int a = 15;
if(a%2==0){
return "evenno";
} else{
return "oddno";
}

}


}
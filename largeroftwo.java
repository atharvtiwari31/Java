import java.util.*;
public class largeroftwo{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
     System.out.println("Enter your Frist number :- ");
     int a = sc.nextInt();
     System.out.println("Enter your Second number :- ");
     int b = sc.nextInt();
     
     if(a>b){

          System.out.println("Your 1 st Number "+a+" is larger ");
     }
     else{
        System.out.println("Enter your Second Number "+b+" is larger ");
     }
     if(a==b){
        System.out.println(" Both Numer are equal ");
     }
    };
}
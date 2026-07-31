import java.util.*;
public class Condition{
    public static void main(String args[]){
        System.out.println("Write your age (in Years) :- ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt() ;
        int b = 18 - a ; 
        if (a >= 18){
            System.out.println("You can apply for voter Id. ");
        }
        else{
            System.out.println("Wait for "+ b +" more years to apply for voter Id. ");
        }
        System.out.println(" Thank You ");
    };
    
}

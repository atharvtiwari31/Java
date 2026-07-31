import java.util.*;
public class SumOfTwoNumbers{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Type your first number :- ");
        Integer a = sc.nextInt();
        System.out.println("Type Your Second number");
        Integer b = sc.nextInt();
        Integer c = a+b;
        System.out.println("The Sum of 2 number is :" +c);
    }
}
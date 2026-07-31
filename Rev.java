import java.util.*;
public class Rev {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number :- ");
        int a = sc.nextInt();
        while(a>0){
            System.out.print(a%10);
            a=a/10;
        }
    }
    
}

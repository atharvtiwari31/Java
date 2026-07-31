import java.util.*;
public class result {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your marks :- ");
        float a = sc.nextFloat();

        String b = (a < 33) ? "Fail ! T.T": "Pass ! ;)" ;
        System.out.println("Your marks " +a+" indicates that you " +b);
    } 
    
}

import java.util.*;
public class posneg {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Number");
        float a = sc.nextFloat();
        String b = a < 0 ? "Negative" : "Positive" ;
        System.out.println("Your number " +a+ "is" +b );
    }
    
}

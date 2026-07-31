import java.util.*;
public class tax{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Anual Income (In Rupees) :- ");
        double a = sc.nextDouble();
        double b = 500000;
        double c= 1000000;
        double d =a*(0.2);
        double e = a*(0.3);    
     if(a <= b ){
        System.out.println("No Income Tax .");
     }
     else if(a>b && a<c){
        System.out.println("You will have to pay 20% of Your Income as tax i.e. "+d);

     }
     else{
        System.out.println("You will have to pay 30% of Your Income as tax i.e. "+e);
     }  
    System.out.println("Thank you for Paying Income Tax .");
    }
}
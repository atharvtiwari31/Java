import java.util.*;
public class Areaofacircle{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        Double p = 3.14;
        System.out.println("Enter the Radius of Cirlce :- ");
        Double r = sc.nextDouble();
        Double j = r*r;
        Double Area = p*j;
        System.out.println("The Area of the Cicle is :- " + Area);
    }
}
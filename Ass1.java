import java.util.*;
public class Ass1 {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Type 1 st no. :- ");
        double a = sc.nextDouble();
        System.out.println("Type 2 nd no. :- ");
        double b = sc.nextDouble();
        System.out.println("Type 3 rd no. :- ");
        double c = sc.nextDouble();

        int d = (int)(a+b+c)/3 ;
        System.out.println(" Average of the above 3 no. is :- "+d);

    }
    
}

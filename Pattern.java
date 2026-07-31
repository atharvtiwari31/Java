import java.util.*;
public class Pattern{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
         System.out.println("Enter the No. of Rows :- ");
        int a = sc.nextInt();
        System.out.println("Enter the no. of Stars each Rows should have :-  ");
        int b = sc.nextInt();
       

        for (int c = 1; c<=a; c++){
            for(int d = 1; d<=b;d++){
                System.out.print(" * ");
            }
            System.out.println("");
        }
    }
}
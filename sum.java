import java.util.*;
public class sum {
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number you want to add till :- ");
        int a = sc.nextInt();

        // int b = 0;
        int c = 0;

    //     while (b<=a){
    //         c= c+b;
    //         b++;
    //     }
    //     System.out.println("The sum of "+a+" is "+c);
    // }
    
    for(int b=0 ;b<=a;b++){

    c=c+b;
    }
    System.out.println(c);
}
}

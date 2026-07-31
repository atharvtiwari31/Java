import java.util.*;
public class calculator {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your 1 st number :- ");
        float a = sc.nextFloat();
        System.out.println("Enter Your 2nd number :- ");
        float b = sc.nextFloat();

        System.out.println("Enter The operator You want(+,-,*,/,%) :- ");
        char c = sc.next().charAt(0);

        switch(c){
            case '+': System.out.print(a+b);
            break;
            case '-': System.out.print(a-b);
            break;
            case '*': System.out.print(a*b);
            break;
            case '/': System.out.print(a/b);
            break;
            case '%': System.out.print(a%b);
            break;
            default : System.out.println("Choose the operator from the above bracket only . :( ");
            break;
        }
    }
    
}

//switch statement: 

import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        // Simple calculator to take input and perform addition, subtraction, multiplication, and division 
        Scanner sc = new Scanner (System. in);
        int a = 10;
        int b = 5; 
        char operator = sc.next(). charAt (0);

        switch (operator) {
            case '+': System.out.println(a+b);
                        break;
            case '-' : System.out.println(a-b);
                        break;
            case '*' : System.out.println(a*b);
                        break;
            case '/' : System.out.println(a/b);
                        break;
            case '%' : System.out.println(a%b);
                        break; 
            default: System.out.println("wrong operator");                       
                        
            
        }
        sc.close();
        
    } 
}

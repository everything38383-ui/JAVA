
// Program to find the largest of two numbers using if-else statement
import java.util.*;
public class ifelse3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("Largest number is: " + a);
        } else {
            System.out.println("Largest number is: " + b);
        }
        sc.close();
    }
}
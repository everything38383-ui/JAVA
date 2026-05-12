import java.util.Scanner;

public class tax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble(); // Example income
        double tax;

        // Using if-else-if ladder to calculate INCOME tax
        if (income <= 500000) {
            tax = 0;
        } else if (income >= 500000 && income < 1000000) {
            tax = income * 0.2;
        } else {
            tax = income * 0.3;
        }
        System.out.println("The income tax is " + tax);


        sc.close();
 
    }

}


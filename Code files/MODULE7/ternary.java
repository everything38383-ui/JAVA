//ternary operator : variable = condition? statement1: statement2;
// if condition true then statement 1 executes and if statement 2 

public class ternary {
    public static void main(String[] args) {
        int age = 14;

        // Using ternary operator to check if the person is an adult, teenager, child, toddler or baby.
        String category = (age >= 18) ? "The person is an adult." :
                          (age >= 13) ? "The person is a teenager." :
                          (age >= 4)  ? "The person is a child." :
                          (age >= 1)  ? "The person is a toddler." :
                                        "A BABY";

        System.out.println(category);
    }
}

public class elseif {
    public static void main(String[] args) {
        int age = 1;

        // Using if-else-if ladder to check if the person is a adult, teenager, child, toddler or baby.
        if (age >= 18) {
            System.out.println("The person is an adult.");
        } else if (age >= 13) {
            System.out.println("The person is a teenager.");
        } else if (age >= 4) {
            System.out.println("The person is a child.");
        } else if (age >= 1) {
            System.out.println("The person is a toddler.");
        } else {
            System.out.println("A BABY");
        }
    }
}

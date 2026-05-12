public class ifelse2 {
    public static void main(String[] args) {
        int age= 1;

        // Using if-else statement to check if the person is a adult, teenager, child, toddler or baby.
        if (age>=18) {
            System.out.println("The person is an adult.");
        }

        if (age>=13 && age<18) {
            System.out.println("The person is a teenager.");
        } 
        
        if (age>=4 && age<13) {
            System.out.println("The person is a child.");
        }

        if (age>=1 && age<4) {
            System.out.println("The person is a toddler.");
        }

        else {
            System.out.println("A BABY");
        }
    }
}

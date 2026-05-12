import java.util.*;

public class inputques {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("TAKING INPUT FROM USER");
        //input two numbers (a,b) and a radius(r) of circle
        int a = sc.nextInt();
        int b = sc.nextInt();
        float r = sc.nextFloat();
        System.out.println("------------------------------");

        System.out.println("Printing SUM");
        // sum of two numbers
        int sum = a + b;
        System.out.println("Sum is " + sum);
        System.out.println("------------------------------");

        System.out.println("Printing PRODUCT");
        // product of two numbers
        int product = a * b;
        System.out.println("Product is " + product);
        System.out.println("------------------------------");

        System.out.println("Printing AREA of circle");
        // area of circle
        float area = 3.14f * r * r;
        System.out.println("Area of circle is " + area);



        sc.close();
    }
}

/*
```output
TAKING INPUT FROM USER
32
2
2.3
------------------------------
Printing SUM
Sum is 34
------------------------------
Printing PRODUCT
Product is 64
------------------------------
Printing AREA of circle
Area of circle is 16.6106
```
*/

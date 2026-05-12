/*
---
input 
- next
- nextLine
- nextInt
- nextByte
- nextFloat
- nextDouble
- nextBoolean
- nextShort
- nextLong
*/

import java.util.*;

public class input {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in); 
        //String input = sc.next();
        //System.out.println(input);
        
        System.out.println("TAKING INPUT FROM USER");
        String name= sc.nextLine();
        int age = sc.nextInt();
        float height = sc.nextFloat();
        System.out.print("------------------------------");

        System.out.println("GIVING OUTPUT");
        System.out.println("Hello " + name);
        System.out.println("You are " + age + " years old");
        System.out.println("Your height is " + height + " cm");
    
        sc.close();
    }
}
/*
```output
TAKING INPUT FROM USER:
Tony Stark
23
195.2 
------------------------------
GIVING OUTPUT:
Hello Tony Stark
You are 23 years old
Your height is 195.2 cm
```
*/
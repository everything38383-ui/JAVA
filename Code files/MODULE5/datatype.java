/*
**2025-12-30**

#variables 
when a variable is defined, the variable value is stored in a block inside a memory.
#datatypes
a. primitive data type
- int - 4 byte
- float - 4 byte
- char - 2 byte
- boolean - 1 byte
- byte - 1 byte(8bits)
- short - 2 byte
- long - 8 byte
- double - 8 byte
b. non-primitive data type
- string
- array
- class
- object
- interface
*/

public class datatype {
    public static void main(String args[]) {
        int myNum = 5;               // Integer (whole number)
        float myFloatNum = 5.99f;   // Floating point number
        char myLetter = 'D';        // Character
        boolean myBool = true;      // Boolean
        byte myByte = 127;        // Byte
        short myShort = 32767;   // Short
        long myLong = 15000000000L; // Long
        double myDouble = 19.99d;   // Double 

        String myText = "Hello";    // String
        
        

        System.out.println("Integer: " + myNum);
        System.out.println("Float: " + myFloatNum);
        System.out.println("Character: " + myLetter);
        System.out.println("Boolean: " + myBool);
        System.out.println("Byte: " + myByte);
        System.out.println("Short: " + myShort);
        System.out.println("Long: " + myLong);
        System.out.println("Double: " + myDouble);
        
        System.out.println("String: " + myText);
    }
}

/*
```output
Integer: 5
Float: 5.99
Character: D
Boolean: true
Byte: 127
Short: 32767
Long: 15000000000
Double: 19.99
String: Hello
```
----------------------------------------------------
----------------------------------------------------


**VARIABLES & DATA TYPES QUESTIONS**

**Question 1 : In a program, input 3 numbers : A, B and C. You have to output the average of
these 3 numbers.**

(Hint : Average of N numbers is sum of those numbers divided by N)
Answer :
```java
import java.util.*;
public class Solution {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        int average = (A + B + C) / 3;
        System.out.println("average is : " + average);
    }
}
```

---
**Question 2: In a program, input the side of a square. You have to output the area of the square.**

(Hint : area of a square is (side x side))
Answer :
```java 
import java.util.*;
public class Solution {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int side = sc.nextInt();
        int area = side * side;
        System.out.println("area of the square is : " + area);
    }
}
```


---
**Question 3: Enter cost of 3 items from the user (using float data type) - a pencil, a pen and
an eraser. You have to output the total cost of the items back to the user as their bill.**

(Add on : You can also try adding 18% gst tax to the items in the bill as an advanced problem)
Answer :
```java
import java.util.*;
public class Solution {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        float pencil = sc.nextFloat();
        float pen = sc.nextFloat();
        float eraser = sc.nextFloat();
        float total = pencil + pen + eraser;
        System.out.println("Bill is : " + total);
        // Add on - with 18% tax
        float newTotal = total + (0.18f * total);
        System.out.println("Bill with 18% tax : " + newTotal);
    }
}
```

---

**Question 4: What will be the type of result in the following Java code?**

```java
byte b = 4;
char c = 'a';
short s = 512;
int i = 1000;
float f = 3.14f;
double d = 99.9954;

double result = (f * b) + (i % c) - (d * s);
```
(Hint : Look at the largest data type among these)
Answer :
_In the mentioned code, the result variable will be of double type because of type conversion._

---
**Question 5: (Advanced) Will the following statement give any error in Java?**
 int $ = 24;
Answer :
_No, the statement will not give any error.

Names of variables are called identifiers in Java. Identifier rule says, identifiers can start with any alphabet or underscore (“_”) or dollar (“$”).
According to the rule the given variable name is a valid identifier._
*/

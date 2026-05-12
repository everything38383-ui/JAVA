/*
---
 
***Type Conversion***

also known as implicit conversion or widening conversion...
Happens when :-
a. Type compatible
b. Destination type > Source type

byte --> short --> int --> float --> long --> double 

---
***Type Casting***

also known as explicit conversion or narrowing conversion... 

when conversion takes place inspite of data loss...

---
***Type Promotion in Expressions***

1. Java automatically promotes each byte, short, or char operand to int when evaluating an expression.
2. If one operand is long, float or double the whole expression is promoted to long, float, or double respectively.

---
*/
/* 
public class typeconversion {
    public static void main(String[] args) {
        System.out.println("Type Conversion");
        int q = 344;
        float w = q ;
        System.out.println(w);

        System.out.println("Type Casting");
        float A=25.12f;
        int B = (int) A;
        System.out.println(B);

        char ch='a';
        int num = ch;
        System.out.println(num);

        System.out.println("Type Promoting in Expression ");
        char a = 'a';
        char b = 'b';
        System.out.print("INT of a :");
        System.out.println((int)a);
        System.out.print("INT of b :");
        System.out.println((int)b);
        System.out.print("b-a:");
        System.out.println(b-a);
    }
    
}

*/
/*
```output
Type Conversion
344.0
Type Casting
25
97
Type Promoting in Expression 
INT of a :97
INT of b :98
b-a:1
```


```java
// wrong 
byte b = 5 ; 
b = (b*2); 
// right 
byte b = 5 ; 
b = (byte) (b*2); 
```
*/
public class typeconversion {
    public static void main(String[] args) {
        System.out.println("Type Promoting in Expression ");
        char a = 'a';
        char b = 'b';
        System.out.println("INT of a :" + (int)a);
        System.out.println("INT of b :" + (int)b);
    }
}
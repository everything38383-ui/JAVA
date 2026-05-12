/*
---
***Operators are symbols that tell compiler to perform some operation: 
sum = a + b
~ here 'a' and 'b' = operands, + = operation expression***
_Types of Operators_ :
- Arithmetic Operators (Binary/Unary)
- Relational Operators
- Logical Operators
- Bitwise Operators
- Assignment Operators

---

**Arithmetic Operators (Binary Unary) :**

| Binary | Unary |
| ------ | ----- |
| +      | ++    |
| -      | --    |
| *      |       |
| /      |       |
| %      |       |

| unary......               |                            |
| ------------------------- | -------------------------- |
| pre increment / decrement | post increment / decrement |
| ++a / a++                 | --a / a--                  |
| steps:                    | steps:                     |
| 1. value change           | 1. value use               |
| 2. value use              | 2. value change            |

---

**Relational operators :** 

|     |                       |
| --- | --------------------- |
| ==  | equal to              |
| !=  | not equal to          |
| >   | greater than          |
| <   | lesser than           |
| >=  | greater than equal to |
| <=  | lesser than equal to  |



---

**Assignment Operators**

|     |            |
| --- | ---------- |
| =   | equal to   |
| +=  | add 1      |
| -=  | sub 1      |
| *=  | multiply 1 |
| /=  | divide 1   |

---

**Logical Operators**


|      |             |
| ---- | ----------- |
| &&   | Logical AND |
| \|\| | Logical OR  |
| !    | Logical NOT |


| Logical AND     |     | OUTPUT |
| --------------- | --- | ------ |
| T               | T   | T      |
| T               | F   | F      |
| F               | T   | F      |
| F               | F   | F      |
| --------------- | --- | ------ |
| **Logical OR**  |     |        |
| --------------- | --- | ------ |
| T               | T   | T      |
| T               | F   | T      |
| F               | T   | T      |
| F               | F   | F      |
| --------------- | --- | ------ |
| **Logical NOT** |     |        |
| --------------- | --- | ------ |
| T               |     | F      |
| F               |     | T      |

---
*/


public class operators {
    public static void main(String[] args) {
        System.out.println("Operators in Java");
        System.out.println("-----------------");
        System.out.println("Arithmetic Operators");

        System.out.print("BINARY OPERATORS \n");
        int a = 10;
        int b = 5;
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));  
        System.out.println("a % b = " + (a % b));

        System.out.print("UNARY OPERATORS \n");
        int c = 10;
        System.out.println("c = " + c);
        System.out.println("++c = " + (++c));
        System.out.println("--c = " + (--c));
        System.out.println("c++ = " + (c++));
        System.out.println("c-- = " + (c--));

        System.out.println("\nRelational Operators");
        int x = 10;
        int y = 5;
        System.out.println("x > y: " + (x > y));
        System.out.println("x < y: " + (x < y));
        System.out.println("x >= y: " + (x >= y));
        System.out.println("x <= y: " + (x <= y));
        System.out.println("x == y: " + (x == y));
        System.out.println("x != y: " + (x != y));

        System.out.println("\nLogical Operators");
        boolean p = true;
        boolean q = false;
        System.out.println("p && q: " + (p && q));
        System.out.println("p || q: " + (p || q));
        System.out.println("!p: " + (!p));

        System.out.println("\nAssignment Operators");
        int m = 10;
        System.out.println("m = " + m);
        m += 5;
        System.out.println("m += 5: " + m);
        m -= 3;
        System.out.println("m -= 3: " + m);
        m *= 2;
        System.out.println("m *= 2: " + m);
        m /= 4;
        System.out.println("m /= 4: " + m);
        m %= 3;
        System.out.println("m %= 3: " + m);

    }

    @Override
    public String toString() {
        return "operators []";
    }
}


/*
```output
Operators in Java
-----------------
Arithmetic Operators
BINARY OPERATORS 
a + b = 15
a - b = 5
a * b = 50
a / b = 2
a % b = 0
UNARY OPERATORS 
c = 10
++c = 11
--c = 10
c++ = 10
c-- = 11

Relational Operators
x > y: true
x < y: false
x >= y: true
x <= y: false
x == y: false
x != y: true

Logical Operators
p && q: false
p || q: true
!p: false

Assignment Operators
m = 10
m += 5: 15
m -= 3: 12
m *= 2: 24
m /= 4: 6
m %= 3: 0
```

---

**OPERATORS QUESTIONS :**
Question : What will be the output of the following programs :
(i) 
```java
public class Test { 
	public static void main(String[] args){ 
		int x = 2, y = 5; 
		int exp1 = (x * y / x);
		int exp2 = (x * (y / x));
		System.out.print(exp1 + “ , ”);
		System.out.print(exp2);
	} 
}
```
```output
Output is : 5 , 4
```

(ii)
```java
public class Test {
    public static void main(String[] args) {
        int x = 200, y = 50, z = 100;
        if (x > y && y > z) {
            System.out.println("Hello");
        }
        if (z > y && z < x) {
            System.out.println("Java");
        }
        if ((y + 200) < x && (y + 150) < z) {
            System.out.println("Hello Java");
        }
    }
}

```
```output
Output is : Java
```

(iii)
```java
public class Test {
    public static void main(String[] args) {
        int x, y, z;
        x = y = z = 2;
        x += y;
        y -= z;
        z /= (x + y);
        System.out.println(x + " " + y + " " + z);
    }
}

```
```output
Output is : 4, 0, 0
```

(iv)
```java
public class Test {
    public static void main(String[] args) {
        int x = 9, y = 12;
        int a = 2, b = 4, c = 6;
        int exp = 4 / 3 * (x + 34)
                + 9 * (a + b * c)
                + (3 + y * (2 + a)) / (a + b * y);
        System.out.println(exp);
    }
}

```
```output
Output is : 278
```

(v)
```java
public class Test {
    public static void main(String[] args) {
        int x = 10, y = 5;
        int exp1 = (y * (x / y + x / y));
        int exp2 = (y * x / y + y * x / y);
        System.out.println(exp1);
        System.out.println(exp2);
    }
}

```
```output
Output is : 20, 20
```

---


# **Operator Precedence**

Operator precedence determines the order in which the operators in an expression are evaluated.

**For eg –**

`int x = 3 * 4 - 1;`

In the above example, the value of **x will be 11, not 9**. This happens because the precedence of `*` operator is higher than `-` operator. That is why the expression is evaluated as **(3 * 4) - 1** and not **3 * (4 - 1)**.

---
**Operator Precedence Table**

|Operators|Precedence|
|---|---|
|postfix increment and decrement|`++` `--`|
|prefix increment and decrement, and unary|`++` `--` `+` `-` `~` `!`|
|multiplicative|`*` `/` `%`|
|additive|`+` `-`|
|shift|`<<` `>>` `>>>`|
|relational|`<` `>` `<=` `>=` `instanceof`|
|equality|`==` `!=`|
|bitwise AND|`&`|
|bitwise exclusive OR|`^`|
|bitwise inclusive OR|`|
|logical AND|`&&`|
|logical OR|`|
|ternary|`?:`|
|assignment|`=` `+=` `-=` `*=` `/=` `%=` `&=` `^=` `|
# **Associativity of Operators**

If an expression has two operators with similar precedence, the expression is evaluated according to its **associativity** (either left to right, or right to left).

| Operators                                 | Precedence                               | Associativity   |
| ----------------------------------------- | ---------------------------------------- | --------------- |
| postfix increment and decrement           | `++` `--`                                | left to right   |
| prefix increment and decrement, and unary | `++` `--` `+` `-` `~` `!`                | right to left   |
| multiplicative                            | `*` `/` `%`                              | left to right   |
| additive                                  | `+` `-`                                  | left to right   |
| shift                                     | `<<` `>>` `>>>`                          | left to right   |
| relational                                | `<` `>` `<=` `>=` `instanceof`           | left to right   |
| equality                                  | `==` `!=`                                | left to right   |
| bitwise AND                               | `&`                                      | left to right   |
| bitwise exclusive OR                      | `^`                                      | left to right   |
| bitwise inclusive OR                      | `                                        | `               |
| logical AND                               | `&&`                                     | left to right   |
| logical OR                                | `                                        |                 |
| ternary                                   | `?:`                                     | right to left   |
| assignment                                | `=` `+=` `-=` `*=` `/=` `%=` `&=` `^=` ` | = <<= >>= >>>=` |

---

**Note –** These notes are just for a quick glance. We don’t have to memorize them all at once. Most of these rules are very logical and we have been following them in a lot of instances already.

---
*/
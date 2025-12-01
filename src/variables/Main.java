package src.variables;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        
        // a variable is a named memory location that stores a value
        int age = 21;
        System.out.println(age);
        // age is a variable
        // 21 is a value
        // = is an assignment operator

        // primitive types -> simple values stored in memory (stack)
        // primitive types hold the actual value in the stack
        // byte, short, int, long, float, double, char, boolean, void

        // non-primitive types (reference types) -> complex values stored in memory (heap)
        // reference types hold a memory address that points to the actual value in the heap
        // String, Array, Object

        // stored in stack vs stored in heap
        // stack is faster than heap, but it has a limited size
        // heap is slower than stack, but it has an unlimited size

        // example of stack location: int age = 21; in memory location 0x12345678
        // example of heap location: String name = "Vlad"; in memory location 0x87654321

        // in programming, variables should be descriptive
        
        // variable naming conventions
        // 1. must start with a letter or _
        // 2. must consist of letters, digits, or _
        // 3. should be as descriptive as possible
        // 4. should be camelCase (first letter of each word is uppercase, except for the first word)
        // 5. avoid using numbers as the first character
        // 6. avoid using keywords as variable names
        // 7. avoid using mixed case, it can be confusing
        
        // this style is the most common in the professional world
        // one variable per line and initialized on the same line
        int myAge = 21;
        // if you write it as 19, it will show 19.0
        double price = 19.99;
        double temperature = -12.5;
        String name = "Vlad";
        boolean isActive = true;

        // BigDecimal is a non-primitive type, it is an object
        // BigDecimal is a class that represents a decimal number
        // BigDecimal is used when precision is important
        // BigDecimal is immutable
        // Note the use of quotes around the value
        // It is done to avoid precision loss from floating point numbers
        // BigDecimal is created using the constructor
        // We also need to import java.math.BigDecimal
        BigDecimal bigDecimal = new BigDecimal("19.99");
        BigDecimal bigDecimal2 = new BigDecimal("10.99");
        BigDecimal total = bigDecimal.add(bigDecimal2);

        System.out.println("The age is " + myAge + ".");
        System.out.println("The price is $" + price + ".");
        System.out.println("The temperature is " + temperature + "°C.");
        System.out.println("The name is " + name + ".");
        System.out.println("The is active is " + isActive + ".");
        System.out.println("The big decimal is " + bigDecimal + ".");
        System.out.println("The total is " + total + ".");

        // char is a primitive type that holds a single character
        // we use single quotes for char
        char currency = '$';
        System.out.println("The currency is " + currency + ".");
        System.out.println("The price is " + currency + price + ".");

        // boolean is a primitive type that holds a true or false value
        // they're often used internally in control flow
        boolean isRaining = false;

        if (isRaining) {
            System.out.println("Bring an umbrella. The temperature is " + temperature + "°C.");
        } else {
            System.out.println("No umbrella needed.");
        }

        // a string is a non-primitive type that holds a sequence of characters
        // strings are immutable (cannot be changed, but can be re-assigned)
        // we use double quotes for strings
        String email = "myemail123@gmail.com";
        email = "fake_email123@gmail.com";
        // this practice is called string concatenation
        // it is a way to combine strings
        System.out.println("The email is " + email + ".");

        String color = "red";
        String flower = "rose";

        // note the added space between the variables
        System.out.println("The flower is a " + color + " " + flower + ".");
    }    
}

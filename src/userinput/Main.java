package src.userinput;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // we use the Scanner class to read input from the user
        // we need to import the Scanner class from the java.util package
        // we create a new Scanner object

        // System.in is the standard input stream
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");

        // we use the nextLine() method to read a line of text from the user
        // the next() method doesn't read any whitespace characters (spaces, tabs, newlines)
        String name = scanner.nextLine();
        System.out.println("Hello, " + name + "!");

        System.out.print("Enter your age: ");

        // we use the nextInt() method to read an integer from the user
        int age = scanner.nextInt();
        System.out.println("You are " + age + " years old.");

        System.out.print("What is your GPA? ");

        // we use the nextDouble() method to read a double from the user
        double gpa = scanner.nextDouble();
        System.out.println("Your GPA is " + gpa);

        System.out.print("Are you a student? (true/false): ");

        // we use the nextBoolean() method to read a boolean from the user
        boolean isStudent = scanner.nextBoolean();
        
        if (isStudent) {
            System.out.println("You are a student.");
        } else {
            System.out.println("You are not a student.");
        }

        // if you accept an integer or double, then a string, you need to call nextLine() again
        // to consume the newline character left by the previous input
        // otherwise, the \n from the previous input will be read as the first character of the 
        // string, which can cause unexpected behavior

        System.out.print("Enter your age: ");
        int newAge = scanner.nextInt();

        // a solution is to call nextLine() after reading the integer
        // to consume the newline character left by nextInt()
        scanner.nextLine();

        System.out.print("Enter your favorite color: ");
        String favoriteColor = scanner.nextLine();

        System.out.println("Your age is " + newAge);
        System.out.println("Your favorite color is " + favoriteColor);

        // we close the scanner to free up resources
        scanner.close();
        
    }
    
}
